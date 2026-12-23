[Obsah](../../HOWTO.md#čeština) · [← Předchozí](03-blocks-and-items-1.md) · [Další →](04-crafting-loot-and-trade.md)

## Tekutiny

*bloky a předměty*

`<namespace>/fluids/*.json`

Cesta souboru je název bloku tekutiny v registru. `name` pojmenovává samotnou tekutinu, její kbelík a její jazykové klíče a je cestou souboru, pokud ho soubor nenastaví.

```json
{
  "name": "molten_ruby",
  "still": "mypack:block/molten_ruby_still",
  "flow": "mypack:block/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:block/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "requires": ["mypack"],
  "block": {
    "material": "lava",
    "flammability": 0,
    "fireSpread": 0,
    "quantaPerBlock": 8,
    "potions": ["minecraft:wither,200,0"]
  }
}
```

| Klíč          | Povinné | Hodnota                               | Výchozí              | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------- | ------- | ------------------------------------- | -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | ne      | řetězec                               | název souboru        | Název tekutiny a jejího kbelíku (`<name>_bucket`) v registru; blok si ponechá cestu souboru                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `still`       | ne      | cesta k textuře                       | vanilla klidná voda  | Textura pro stojící tekutinu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `flow`        | ne      | cesta k textuře                       | vanilla tekoucí voda | Textura pro tekoucí tekutinu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `color`       | ne      | hexadecimální barva                   | žádný                | Odstín aplikovaný na tyto textury. Na výchozích texturách vody se násobí modrou vody z 1.12.2, takže barva vybraná pro 1.12.2 vypadá tady stejně                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `bucket`      | ne      | boolean                               | `true`               | `true`: zaregistruje pro ni kbelík. `false`: kbelík nezaregistruje                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `luminosity`  | ne      | 0 až 15                               | `0`                  | Vyzařované světlo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `density`     | ne      | celé číslo                            | `1000`               | Záporná hodnota plave nahoru, jako plyn                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `temperature` | ne      | celé číslo, kelviny                   | `300`                | Voda má 300, láva 1300                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `viscosity`   | ne      | celé číslo                            | `1000`               | Jak pomalu teče: tekutina se posune jednou za viskozita / 200 ticků. Voda má 1000, láva 6000                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `gaseous`     | ne      | boolean                               | `false`              | `true`: zachází se s ní jako s plynem. `false`: nezachází                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `creativeTab` | ne      | název karty                           | žádný                | Karta, na které se objeví kbelík                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `rarity`      | ne      | `common`, `uncommon`, `rare`, `epic`  | `common`             | Vzácnost tekutiny. Barva chatu se tu nebere: zaloguje „Unknown rarity“ a použije se `common`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `overlay`     | ne      | cesta k textuře                       | žádná                | Textura nakreslená na straně tekutiny, která přiléhá k pevné ploše, například ke sklu. RDPL pro ni nepřidává položku atlasu: nechte ji pod `textures/block/`, nebo ji přidejte do atlasu bloků v balíčku                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `fillSound`   | ne      | název zvuku                           | zvuk plnění kbelíku  | Přehraje se, když se tekutina nabere. Zvuk, který neexistuje, se zaloguje a použije se výchozí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `emptySound`  | ne      | název zvuku                           | zvuk vylití kbelíku  | Přehraje se, když se tekutina vylije, se stejným záložním postupem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `isFinite`    | ne      | boolean                               | žádná                | Na této verzi nic nedělá a zaloguje varování                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `block`       | ne      | objekt                                |                      | Blok tekutiny. `material` (`water`): `water` lze plavat a utonout v ní, nese lodě, hasí hořící tvory, udržuje ornici vlhkou a vypaří se při vylití v Netheru; `lava` zapálí cokoli, co v ní stojí, nelze v ní plavat ani se utopit a používá zvuky lávového kbelíku; jakýkoli jiný materiál nedělá nic z toho. `flammability` (`0`) a `fireSpread` (`0`): jak ochotně oheň blok spaluje a šíří se z něj. `quantaPerBlock` (`0`, čteno jako 8): jak daleko teče od zdroje, o jeden blok méně, než je číslo, jako v 1.12.2; tekutiny zde dosahují 1, 2, 3 nebo 7 bloků, takže 4 a 5 tečou 3 bloky a 6 a víc teče 7 bloků. `potions` (žádný, seznam efektů dávaných všemu, co v ní stojí, každý zapsaný jako `potion,duration,amplifier` s volitelnou čtvrtou částí `true` pro ambientní) |
| `requires`    | ne      | seznam id módů nebo namespace balíčků | žádný                | Soubor se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

### Tok

Klíče toku sedí v `block`, vedle `material`. Klíč, který chybí, si ponechá vlastní hodnotu tekutiny, takže tekutina bez nich teče jako dosud.

```json
{
  "name": "acid",
  "block": {
    "material": "lava",
    "flowTicks": 10,
    "spread": 5,
    "infinite": false,
    "byDimension": [
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true }
    ]
  }
}
```

| Klíč          | Povinné | Hodnota                 | Výchozí            | Co dělá                                                                                                                                                                           |
| ------------- | ------- | ----------------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | ne      | celé číslo, 1 nebo více | z `viscosity`      | Ticky mezi kroky toku. Přebíjí `viscosity` jen pro tok                                                                                                                            |
| `spread`      | ne      | celé číslo, 1 až 15     | z `quantaPerBlock` | Bloky, které zdroj dosáhne do stran. Přebíjí `quantaPerBlock`. Moderní verze se zastaví na 7 a zaloguje varování                                                                  |
| `infinite`    | ne      | boolean                 | `false`            | `true`: dva zdroje vedle tekoucího bloku, s pevným blokem nebo zdrojem za ním, vytvoří nový zdroj. `false`: nic takového nenastává                                                |
| `infiniteIn`  | ne      | objekt                  | žádný              | `biomes` a/nebo `dimensions`: kde dva zdroje vedle tekoucího bloku vytvoří nový zdroj, i když je `infinite` na `false`. Přidává se k `infinite`, nikdy ho neruší                  |
| `byDimension` | ne      | seznam řádků            | žádný              | Platí první řádek, jehož `dimensions` sedí. Každý řádek potřebuje `dimensions` a může nastavit `flowTicks`, `spread` a `infinite`. Klíč, který chybí, se vrátí k hodnotě tekutiny |

### Tvorové

Klíče tvorů sedí v `block.creatures` a platí pro živé bytosti v tekutině. Klíč, který chybí, ponechá, co materiál tekutiny dělá dnes.

```json
{
  "block": {
    "creatures": { "damage": 2.0, "damageEvery": 20, "damageType": "magic", "fireSeconds": 0, "drown": true, "swim": true, "push": 0.007, "drag": 0.6 }
  }
}
```

| Klíč          | Povinné | Hodnota                      | Výchozí                           | Co dělá                                                                                                                                                                                                                                           |
| ------------- | ------- | ---------------------------- | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `damage`      | ne      | desetinné číslo              | žádný, na lávě 4                  | Poškození při každém tiku `damageEvery`. Na lávovém materiálu zadání `damage` nebo `fireSeconds` vypne vestavěné pálení lávou, takže rozhodují jen tyto klíče                                                                                     |
| `damageEvery` | ne      | celé číslo, 1 nebo více      | `20`                              | Ticky mezi zásahy, počítané podle vlastního počtu ticků bytosti                                                                                                                                                                                   |
| `damageType`  | ne      | řetězec                      | `generic`                         | `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor` nebo `generic`. Na 1.12.2 každý jiný název vytvoří zdroj poškození se stejným názvem. Moderní verze berou id typu poškození a neznámé id zaloguje chybu a použije `generic` |
| `fireSeconds` | ne      | celé číslo, 0 nebo více      | `0`, na lávě 15                   | Zapálí bytost na tolik sekund. Bytosti odolné ohni to přeskočí                                                                                                                                                                                    |
| `drown`       | ne      | boolean                      | `true` na vodě, jinak `false`     | `true`: vzduch dochází, když je hlava v tekutině, a ukazuje se lišta vzduchu. `false`: nedochází                                                                                                                                                  |
| `swim`        | ne      | boolean                      | `true` na vodě, jinak `false`     | `true`: pohyb plavání. Také uhasí oheň a vynuluje pád, jako voda. `false`: nic z toho                                                                                                                                                             |
| `push`        | ne      | desetinné číslo, 0 nebo více | proud vody na vodě, jinak vypnuto | Tlačí bytost podél toku touto měrou. `0` je vypnuto                                                                                                                                                                                               |
| `drag`        | ne      | desetinné číslo, 0 až 1      | žádný                             | Násobí pohyb bytosti každý tik. `0.6` dá pomalost jako na lávě na každé verzi                                                                                                                                                                     |

### Padající předměty

Klíče předmětů sedí v `block.items` a platí pro padající předměty ležící v tekutině. Klíč, který chybí, ponechá, co materiál tekutiny dělá dnes.

```json
{
  "block": {
    "items": { "burn": false, "dissolve": 0.02, "immune": ["minecraft:gold_ingot"], "drift": 0.02, "buoyancy": 0.05 }
  }
}
```

| Klíč       | Povinné | Hodnota                 | Výchozí                       | Co dělá                                                                                      |
| ---------- | ------- | ----------------------- | ----------------------------- | -------------------------------------------------------------------------------------------- |
| `burn`     | ne      | boolean                 | `true` na lávě, jinak `false` | `true`: poškození ohněm, dokud předmět nezanikne. `false`: žádné poškození ohněm             |
| `dissolve` | ne      | desetinné číslo, 0 až 1 | `0`                           | Šance při každé kontrole, že předmět zanikne. Jedna kontrola každý tik, kdy se předmět pohne |
| `immune`   | ne      | seznam id předmětů      | žádný                         | Předměty, na které oheň a rozpouštění nesahají. Snos a vztlak je pořád hýbou                 |
| `drift`    | ne      | desetinné číslo         | žádný                         | Přídavný tah podél toku. Tekutina bez toku nemá proud, takže tam drift nedělá nic            |
| `buoyancy` | ne      | desetinné číslo         | žádný                         | Přičítá se ke pohybu nahoru každý tik. `0.05` přemůže gravitaci                              |

Na 26.1.2 předmět v tekutině klesá, když není nastaven žádný klíč. Viz Poznámky k verzím.

### Reakce

Reakce sedí v `block.reactions` jako seznam pravidel. Pravidlo hledá blok nebo tekutinu, která se tekutiny dotýká, a když ji najde, něco změní. Pravidla se zkoušejí v pořadí seznamu a při každé kontrole se spustí nejvýš jedno. Pravidlo, které mine svou `chance`, nechá zkusit další pravidlo.

```json
{
  "block": {
    "reactions": [
      { "touching": "minecraft:water", "source": "minecraft:obsidian", "flowing": "minecraft:cobblestone", "sound": "minecraft:block.lava.extinguish", "particles": "minecraft:large_smoke" },
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt" },
      { "touching": "minecraft:tnt", "explosion": { "power": 4, "fire": false, "grief": true, "at": "touching" }, "source": "minecraft:air", "flowing": "minecraft:air" },
      { "touching": ["#minecraft:logs", "minecraft:hay_block"], "becomes": "minecraft:air", "chance": 0.1, "interval": 200, "drops": false }
    ]
  }
}
```

Id bloků v těchto příkladech jsou moderní názvy.

```json
{
  "touching": "minecraft:water",
  "becomes": "minecraft:cobblestone",
  "function": {
    "runs": "mypack:steam_puff",
    "scriptFile": "scripts/steam.js",
    "args": { "volume": 0.4 }
  }
}
```

| Klíč           | Povinné | Hodnota                                               | Výchozí    | Co dělá                                                                                                                                                                                                                                                                                                                                                                           |
| -------------- | ------- | ----------------------------------------------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `touching`     | ano     | id bloku, id tekutiny, `#tag`, nebo seznam těchto     | žádný      | Blok nebo tekutina, které pravidlo hledá. Id tekutiny sedí na její zdroj i tekoucí bloky. Položka, která nic neoznačí, zaloguje jednu chybu a pravidlo bez použitelné položky se zahodí                                                                                                                                                                                           |
| `faces`        | ne      | seznam `down`, `up`, `north`, `south`, `west`, `east` | všech šest | Které strany tekutiny se počítají. Použije se první shoda v tomto pořadí                                                                                                                                                                                                                                                                                                          |
| `chance`       | ne      | desetinné číslo, 0 až 1                               | `1`        | Losuje se při každé kontrole. Minutí dá další pravidlo šanci                                                                                                                                                                                                                                                                                                                      |
| `interval`     | ne      | celé číslo, 20 nebo více                              | vypnuto    | Kontroluje stojící kontakt každých tolik ticků. Bez něj stojící tekutina nereaguje vůbec; viz poznámky níže                                                                                                                                                                                                                                                                       |
| `becomes`      | ne      | stav bloku                                            | žádný      | Na co se dotčený blok změní                                                                                                                                                                                                                                                                                                                                                       |
| `drops`        | ne      | boolean                                               | `false`    | `true`: dotčený blok vyhodí své předměty, když ho `becomes` nahradí. `false`: nevyhodí nic                                                                                                                                                                                                                                                                                        |
| `source`       | ne      | stav bloku                                            | žádný      | Na co se toto místo změní, když je zdroj. `minecraft:air` tekutinu spotřebuje                                                                                                                                                                                                                                                                                                     |
| `flowing`      | ne      | stav bloku                                            | žádný      | Na co se toto místo změní, když teče                                                                                                                                                                                                                                                                                                                                              |
| `explosion`    | ne      | objekt                                                | žádný      | Výbuch. `power` (desetinné číslo nad 0, povinné), `fire` (`false`), `grief` (`true`), `at` (`touching` nebo `self`, výchozí `touching`). Při `grief` nastaveném na `false` zraňuje bytosti a bloky nechává                                                                                                                                                                        |
| `sound`        | ne      | id zvuku                                              | žádný      | Přehraje se na místě                                                                                                                                                                                                                                                                                                                                                              |
| `particles`    | ne      | název částice                                         | žádný      | Server ji pošle na místo                                                                                                                                                                                                                                                                                                                                                          |
| `function`     | ne      | id funkce nebo objekt                                 | žádný      | Spustí se na místě, v jeho dimenzi, na úrovni oprávnění 2, bez výstupu. Objektová forma bere `runs`, `script` nebo `scriptFile`, `args` a `include`, vše nepovinné. Nejdřív běží funkce, potom skript, s navázaným `pos` a `state`, jak je uvedeno v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici). Skript, který selže, se zaloguje a nic nezmění |
| `dimensions`   | ne      | seznam názvů dimenzí                                  | libovolné  | Pravidlo se zkouší jen v těchto dimenzích. Stejné názvy jako u `byDimension`                                                                                                                                                                                                                                                                                                      |
| `environments` | ne      | seznam názvů prostředí                                | libovolné  | Pravidlo se zkouší jen tam, kde je u tekutiny aktivní jedno z těchto prostředí. Když je nastaveno i `dimensions`, musí sedět obojí                                                                                                                                                                                                                                                |

Pravidlo bez žádného z `becomes`, `source`, `flowing`, `explosion`, `sound`, `particles` nebo `function` se zahodí s chybou.

Stojící louže nereaguje, pokud pravidlo nenastaví `interval`. Bez něj se pravidlo kontroluje, když tekutina teče, je položena nebo se sousedovi změní blok, což stačí pro blok přiložený k louži. S `interval` server stojící kontakty najde náhodným tikem a drží je na seznamu pod dohledem, kontroluje každý každých `interval` ticků, dokud kontakt nezmizí. Kontakt, který už stál při načtení světa, se najde zhruba po 1365 tickách (68 sekundách) v průměru. Náhodné ticky potřebují hráče poblíž a `randomTickSpeed` 0 zastaví hledání. Seznam pod dohledem se neukládá, takže hledání po restartu začíná znovu.

Reakce čerpají z rozpočtu, který se každý tik obnoví: výchozích 16 bodů na chunk a 256 na dimenzi, obojí nastavitelné v configu. Změna bloku stojí 1, funkce 4 a výbuch 16. Kontrola nad rozpočtem se zkusí znovu při dalším ticku. Reakce, jejíž cena je vyšší než celý rozpočet, běží sama v chunku, který zatím nic neutratil. Když je seznam pod dohledem plný, jeho výchozích 4096 na dimenzi, kontrola se zahodí a jedno varování se zaloguje na relaci. Config může tyto limity zvýšit i snížit.

Názvy začínající `#` jsou tagy. Na moderních verzích odpovídají tagu bloku, například `#minecraft:logs`. 1.12.2 tagy bloků nemá, takže tam `#` čte místo toho název ore dictionary, a malá tabulka mapuje vanilla tagy, které ho mají, například `#minecraft:logs` na `logWood`. Neznámé `#` zaloguje chybu a neodpovídá ničemu.

### Pravidla pro vodu a lávu

`<namespace>/fluid_rules/*.json`

Soubor zde připojuje reakce k vanilla vodě nebo lávě, bez mixinu. Jeho klíč `fluid` pojmenovává tekutinu, `minecraft:water` nebo `minecraft:lava`, a `reactions` bere stejný seznam jako tabulka Reakce výše. Pravidlo na vanilla tekutině nemá `interval`, protože RDPL na těchto tekutinách nemá časovač, který by mohl použít. Pravidlo se spustí, když kontakt vznikne nebo se změní, a vanilla vlastní směs vody a lávy běží první, což balíček nemůže zastavit.

```json
{
  "fluid": "minecraft:water",
  "reactions": [
    { "touching": "mypack:iron_grate", "becomes": "mypack:rusty_grate", "chance": 0.25 }
  ],
  "infinite": {
    "biomes": ["minecraft:river", "#minecraft:is_ocean"],
    "dimensions": ["minecraft:overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#minecraft:is_river"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

Tekutina z balíčku tento soubor pro své vlastní kontakty nepotřebuje. Její vlastní `reactions` už pojmenovávají vanilla tekutinu, kterou potkává.

S `rain` mění déšť mělkou vodu na zdroje. Pokaždé, když vanilla vybere sloupec pro sníh nebo kotel v načteném chunku poblíž hráče a je tam déšť, tekoucí voda na vrcholu tohoto sloupce pod otevřeným nebem se může změnit na zdroj. Když několik souborů obsahuje `rain`, rozhodne první, který sloupci odpovídá.

Tato pravidla fungují s `vanillaClients`. Jsou jen serverový stav, takže obyčejný klient od balíčku nic nepotřebuje. Pravidlo, které pojmenuje blok, jejž server neregistruje, se zahodí se svou chybou.

| Klíč                  | Povinné | Hodnota                 | Výchozí          | Co dělá                                                                                                                                                                                                |
| --------------------- | ------- | ----------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `infinite`            | ne      | objekt                  | žádný (vanilla)  | `fluid` musí být `minecraft:water`. Dva zdroje vedle tekoucího bloku udělají třetí jen na uvedených místech; jinde nikdy. Klíč vynechán: vanilla pravidlo všude. Soubory s lávou ho ignorují s chybou. |
| `infinite.biomes`     | ne      | seznam textů            | jakýkoli biom    | ID biomů, nebo `#` následované tagem biomu.                                                                                                                                                            |
| `infinite.dimensions` | ne      | seznam textů            | jakákoli dimenze | Stejné názvy jako `byDimension`. Když jsou dané oba seznamy, místo musí odpovídat oběma.                                                                                                               |
| `rain`                | ne      | objekt                  | žádný (vypnuto)  | `fluid` musí být `minecraft:water`. Mění tekoucí vodu na zdroj, když na ni prší, jak je popsáno výše. Soubory s lávou ho ignorují s chybou a neznámý klíč uvnitř něj zahodí položku s chybou.          |
| `rain.biomes`         | ne      | seznam textů            | jakýkoli biom    | Stejné jako `infinite.biomes`.                                                                                                                                                                         |
| `rain.dimensions`     | ne      | seznam textů            | jakákoli dimenze | Stejné jako `infinite.dimensions`.                                                                                                                                                                     |
| `rain.chance`         | ne      | celé číslo, 1 nebo více | 160              | Jeden z tolika vybraných sloupců se změní. Nižší je rychlejší; 1 změní každý vybraný sloupec.                                                                                                          |
| `rain.maxLevel`       | ne      | celé číslo, 1 až 7      | 4                | Tekoucí voda od úrovně 1 až do této úrovně se změní. Úroveň 1 sedí vedle zdroje a 7 je nejtenčí okraj. Padající voda se nikdy nemění.                                                                  |
| `rain.minHeight`      | ne      | celé číslo              | žádný            | Nejnižší Y, na kterém smí být vodní blok.                                                                                                                                                              |
| `rain.maxHeight`      | ne      | celé číslo              | žádný            | Nejvyšší Y, na kterém smí být vodní blok.                                                                                                                                                              |
| `rain.seaLevel`       | ne      | true nebo false         | false            | `true`: změní se jen voda na hladině moře světa nebo pod ní.                                                                                                                                           |
| `rain.inClaims`       | ne      | true nebo false         | true             | `false`: voda uvnitř claimu se nikdy nemění.                                                                                                                                                           |

Herní pravidlo `water_source_conversion` stále platí tam, kde to seznam dovoluje. Místo se testuje u každého sousedního zdroje.

### Poznámky k verzím

- **Dosah.** 1.12.2 přijme `spread` až 15. Moderní verze se zastaví na 7 a zaloguje jedno varování, protože jejich úroveň tekutiny drží jen 8 hodnot.
- **Předměty v lávě.** Na 1.12.2 padající předmět v tekutině s lávovým materiálem hoří a odskakuje se zvukem hoření. Na moderních verzích neodskakuje.
- **Klesající předměty.** Na 1.12.2 a 26.1.2 předmět v tekutině klesá, když nejsou nastaveny žádné klíče. Na 1.20.1, 1.21.1 a 26.2 pomalu pluje. `buoyancy` udělá všechny verze stejné.
- **Klíče pohybu.** `drag`, `drift` a `buoyancy` aplikuje mód na každé verzi, ne vlastní kód tekutin hry. `push` také na 1.12.2 a na moderních verzích nastaví proud tekutiny. Klient s jiným balíčkem cuká, jako by cuknul u jakéhokoli nesouladného obsahu.
- **Lávové tekutiny a pohyb.** Na 1.12.2 lávová tekutina pohybuje bytosti fyzikou lávy, nebo jako na souši, jakmile má klíč `creatures` nebo `items`, který nahradí její hoření. Na moderních verzích bytosti procházejí každou tekutinou, která není voda, fyzikou vody.
- **Pohled v tekutině.** S hlavou v tekutině lávový materiál zamlží pohled zhruba na blok a jiný materiál zhruba na 20. Podvodní overlay se vykreslí, když je `drown` `true`, nebo na vodním materiálu, když `drown` chybí.
- **Hodnoty tekutin na 26.4.1.** Tekutina tam nemá hodnoty teploty, hustoty, viskozity ani plynu. V souboru tekutiny `temperature` nebo `density` jiné než výchozí zaloguje varování a zachová se jen znaménko `density`, zatímco `viscosity` dál nastavuje rychlost toku. V [přepsání](#vlastnosti-tekutin) všechny čtyři nedělají nic a zaloguje se varování.

## Materiály, karty, zvuky, tagy

*bloky a předměty*

`<namespace>/materials/*.json`

Cesta souboru je název materiálu, který pak uvádí předmět nástroje nebo zbroje v `material`.

Na 26.x si hodnoty existujícího materiálu brnění půjčí jen materiál s názvem `minecraft:leather`, `minecraft:chainmail`, `minecraft:iron`, `minecraft:gold`, `minecraft:diamond`, `minecraft:turtle`, `minecraft:netherite` nebo `minecraft:armadillo`; jakýkoli jiný název, včetně toho, který odpovídá vlastnímu materiálu jiného módu, z tohoto souboru místo toho sestaví vlastní materiál.

```json
{
  "harvestLevel": 3,
  "durability": 1200,
  "efficiency": 9.0,
  "damage": 3.5,
  "enchantability": 18,
  "repairItem": "mypack:ruby",
  "reduction": [3, 6, 8, 3],
  "toughness": 2.0,
  "equipSound": "item.armor.equip_diamond",
  "armorTexture": "mypack:ruby"
}
```

| Klíč             | Povinné | Hodnota                    | Výchozí                 | Co dělá                                                                                                                                                                 |
| ---------------- | ------- | -------------------------- | ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | ne      | 0 až 4                     | `1`                     | Úroveň nástroje. 0 dřevo, 1 kámen, 2 železo, 3 diamant, 4 netherit                                                                                                      |
| `durability`     | ne      | celé číslo                 | `250`                   | Počet použití, než se rozbije                                                                                                                                           |
| `efficiency`     | ne      | desetinné číslo            | `6.0`                   | Rychlost těžby. Diamant má 8                                                                                                                                            |
| `damage`         | ne      | desetinné číslo            | `2.0`                   | Bonus k poškození útokem                                                                                                                                                |
| `enchantability` | ne      | celé číslo                 | `14`                    | Jak dobrá jsou kouzla. Zlato má 22                                                                                                                                      |
| `repairItem`     | ne      | název předmětu nebo `#tag` | žádný                   | Čím se v kovadlině opravuje z něj vyrobený nástroj. Hodnota s `#` je tag předmětu, například `#c:nether_stars`. Zbroj z něj vyrobená se takto neopravuje, jako v 1.12.2 |
| `reduction`      | ne      | seznam čtyř celých čísel   | `[2, 5, 6, 2]`          | Body zbroje, v pořadí boty, kalhoty, hrudní plát, hlava                                                                                                                 |
| `toughness`      | ne      | desetinné číslo            | `0.0`                   | Houževnatost zbroje, jakou má diamant                                                                                                                                   |
| `equipSound`     | ne      | název zvuku                | `item.armor.equip_iron` | Zvuk při nasazení zbroje                                                                                                                                                |
| `armorTexture`   | ne      | předpona textury           | název souboru           | Textura nošené zbroje, čtená z `textures/models/armor/<name>_layer_1.png` a `_layer_2.png` pod tím namespace                                                            |

### Karty kreativního režimu

*materiály, karty, zvuky, tagy*

`<namespace>/tabs/*.json`

Bloky, předměty a kbelíky jmenují svou kartu v `creativeTab`. Plné id, například `mypack:rubypack` nebo `minecraft:combat`, se použije tak, jak je napsáno. Holý název se čte tak, jak 1.12.2 četlo štítek karty: `buildingBlocks` jde do `minecraft:building_blocks`, `decorations` do `minecraft:functional_blocks`, `redstone` do `minecraft:redstone_blocks`, `transportation` a `tools` do `minecraft:tools_and_utilities`, `misc` a `materials` do `minecraft:ingredients`, `food` a `brewing` do `minecraft:food_and_drinks` a `combat` do `minecraft:combat` a jakýkoli jiný holý název je karta `<namespace>:<name>` v namespace souboru, který ji jmenuje. Karta, kterou nedeklaruje žádný soubor, se vytvoří za tebe, s názvem z `itemGroup.<namespace>.<name>` a ukazující první předmět v ní. Cesta souboru karty je název karty, pokud ji `label` nepřepíše.

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| Klíč       | Povinné | Hodnota        | Výchozí       | Co dělá                                                                                                                                  |
| ---------- | ------- | -------------- | ------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `label`    | ne      | řetězec        | název souboru | Id karty: bloky a předměty ji jmenují v `creativeTab` a zobrazený název pochází z `itemGroup.<namespace>.<label>` v jazykových souborech |
| `icon`     | ne      | název předmětu | žádný         | Předmět zobrazený na kartě                                                                                                               |
| `requires` | ne      | seznam řetězců | žádný         | Id modů, jmenné prostory balíčku nebo možnosti `config:`, které musí být všechny přítomny, jinak se soubor přeskočí                      |

### Zvuky

*materiály, karty, zvuky, tagy*

`<namespace>/sounds/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá.

Soubor v této složce registruje zvukovou událost pojmenovanou podle souboru a jeho obsah se nečte. Zvuk pochází z vlastního `assets/<namespace>/sounds.json` balíčku ve formátu vanilla, takže dodej obojí, index pod `assets` a události pod `data`.

### Tagy

*materiály, karty, zvuky, tagy*

`<namespace>/tags/<kind>/*.json`

Tagy jsou formát samotné hry ve složce samotné hry a balíček je dodává tak, jak by je dodal datový balíček: `tags/items/ores/ruby.json` (1.21.1: `tags/item/`) obsahující `{ "values": ["mypack:ruby_ore"] }` zařadí rudu do `mypack:ores/ruby` a soubor pod `data/forge/tags/items/ores/ruby.json` (1.21.1: `data/c/...`) přidává do sdíleného konvenčního tagu, který čte každý mód. Vlastní bloky a předměty balíčku jmenují své tagy místo toho v `tags` varianty a soubory se zapíšou za tebe; `harvestTool` a `harvestToolLevel` stejným způsobem zapíšou tagy `mineable` a `needs_*_tool`.

Slovník rud z 1.12.2 je to, co nahradily tagy. Jeho názvy se mapují na konvenční tagy: `oreRuby` je `forge:ores/ruby` na 1.20.1 a `c:ores/ruby` na 1.21.1, `ingotCopper` je `ingots/copper`, `gemRuby` je `gems/ruby`, `dustX` je `dusts/x`, `nuggetX` je `nuggets/x`, `blockX` je `storage_blocks/x` a `logWood`, `plankWood` a `stickWood` jsou `minecraft:logs` a `minecraft:planks` samotné hry a konvenční `rods/wooden`. `"remove": [...]` souboru tagu vyjme z tagu jednotlivé záznamy a `"replace": true` s prázdným `"values": []` ho vyprázdní, takže tag z nižšího balíčku nebo z módu lze zkrátit nebo vyčistit. Chceš-li vyjmout předměty ze všech tagů najednou a ze hry, použij [Zakázané bloky a předměty](04-crafting-loot-and-trade.md#zakázané-bloky-a-předměty).

**Kopírování podle vzoru.** Soubor v `<namespace>/tag_copies/item/*.json` pro tagy předmětů nebo `<namespace>/tag_copies/block/*.json` pro tagy bloků (soubor kdekoli jinde v `tag_copies` se přeskočí s řádkem v logu a název souboru si zvolíš sám) neuvádí názvy. Přidá do jednoho tagu každý předmět nebo blok, jehož id odpovídá vzoru, takže balíček může tag naplnit, aniž by vypisoval každý prvek. `tag` a `from` jsou id tagů, `#` na začátku je povolené (`#mypack:rubies`) a `from`, které není platné id, se zaloguje a soubor se přeskočí. Log píše „Tag copy“.

```json
{
  "tag": "mypack:all_logs",
  "matches": "^minecraft:(oak|birch)_log$",
  "from": "minecraft:logs"
}
```

| Klíč      | Povinné | Hodnota         | Výchozí | Co dělá                                                                                                                                                                                                                                    |
| --------- | ------- | --------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `tag`     | ano     | id tagu         |         | Tag, který dostane předměty nebo bloky                                                                                                                                                                                                     |
| `matches` | ano     | regulární výraz |         | Java vzor, který se hledá v id každého předmětu nebo bloku, zapsaném jako `namespace:path`, takže se shoduje kdekoli v id, pokud nezačíná na `^` nebo nekončí na `$`. Soubor bez vzoru nebo s neplatným výrazem se ignoruje a log to řekne |
| `from`    | ne      | id tagu         | žádný   | Kopíruje jen z členů, které už jsou v tomto tagu. Když se vynechá, otestuje se každý předmět nebo blok ve hře a každá shoda se přidá do `tag`. Tag `from` bez členů zaloguje chybu a nezkopíruje nic                                       |

Kopie proběhne jednou, až každý mód zaregistruje své předměty a až budou aplikovány prosté soubory výše. Vzor, který se neshoduje s ničím, se zaloguje jako varování a soubor nic neudělá.

## Přepsání vlastností

*bloky a předměty*

`<namespace>/overrides/<target>/<name>.json`

Cesta uvádí cíl: vše za `overrides/` je namespace a název bloku, předmětu nebo typu lektvaru, který se mění.

Jinde balíček soubor nahrazuje nebo přidává. Přepsání neudělá ani jedno: mění vlastnosti bloku, předmětu nebo typu lektvaru, který už existuje, vanilla nebo z módu, aniž by se dotklo kteréhokoli z jeho souborů. Cesta uvádí cíl, takže `overrides/minecraft/stone.json` mění `minecraft:stone` a `overrides/tconstruct/<name>.json` mění stejným způsobem blok z toho módu.

Soubor přepsání může místo cesty obsahovat selektor, a to `"items": [...]`, `"blocks": [...]` nebo `"fluids": [...]`. Se selektorem cíl už neurčuje cesta, jen pojmenovává soubor. Klíče předmětu se pak použijí na každý vybraný předmět, klíče bloku na každý vybraný blok a [klíče tekutin](#vlastnosti-tekutin) na každou vybranou tekutinu. Položky `items` a `blocks` jsou názvy předmětů nebo bloků, `ns:*`, `#tag` a `@tab:<name>`; položky `fluids` jsou id tekutin, cesty nebo `*`. `effects` funguje jen s cestou a v souboru se selektorem se ignoruje a zaloguje chybu. `weight` se váže na id každého předmětu, takže funguje i se selektory.

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

Zobrazeny jsou všechny klíče najednou. Skutečný soubor obsahuje jen ty, které potřebuje.

```json
{
  "requires": ["tconstruct"],
  "hardness": 0.1,
  "resistance": 3.0,
  "slipperiness": 0.98,
  "light": 10,
  "lightOpacity": 0,
  "soundType": "glass",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "flammability": 5,
  "fireSpread": 5,
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "enchantability": 22,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1, "ambient": false, "showParticles": true }
    ]
  },
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

### Vlastnosti bloků

*přepsání vlastností*

Každý klíč je volitelný a soubor mění jen to, co uvádí, takže soubor v `overrides/minecraft/stone.json` s pouhými `hardness`, `light` a `soundType` způsobí, že se kámen těží téměř okamžitě, září a zní jako sklo. Jeden soubor nese klíče bloku, předmětu i lektvaru dohromady. Tyto platí, když je cílem blok:

| Klíč           | Hodnota                                        | Co dělá                                                                                                                                                                                                                                                         |
| -------------- | ---------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`     | desetinné číslo                                | Doba těžby, stejné číslo, jaké bere definice bloku. Bez `resistance` zvedne také odolnost proti výbuchu aspoň na stejnou hodnotu, jak to dělá 1.12.2                                                                                                            |
| `resistance`   | desetinné číslo                                | Odolnost proti výbuchu tak, jak ji čte 1.12.2: blok si ponechá tři pětiny hodnoty, takže `10` dá kameni jeho `6`                                                                                                                                                |
| `slipperiness` | desetinné číslo                                | `0.6` je obyčejná zem, `0.98` je led                                                                                                                                                                                                                            |
| `light`        | `0` až `15`                                    | Vyzařované světlo                                                                                                                                                                                                                                               |
| `lightOpacity` | `0` až `15`                                    | Kolik světla blok zastaví                                                                                                                                                                                                                                       |
| `soundType`    | jeden z typů zvuku                             | Zvuky kroků, pokládání a rozbití                                                                                                                                                                                                                                |
| `harvestTool`  | `pickaxe`, `axe`, `shovel`, `hoe` nebo `sword` | Co ho těží rychle, zapsáno do tagů nástrojů; `harvestToolLevel`, výchozí `0`, nastavuje úroveň: 1 kámen, 2 železo, 3 diamant, 4 a víc netherit. Zda blok dropne bez správného nástroje, zůstává, jak ho blok má                                                 |
| `flammability` | celé číslo                                     | Jak ochotně shoří; `fireSpread`, výchozí `5`, jak ochotně se k němu oheň dostane                                                                                                                                                                                |
| `randomTick`   | objekt                                         | Blok se při náhodném ticku promění v jiný blok. Klíče `becomes`, `chance` a `sound` jsou stejné jako u [`randomTick`](03-blocks-and-items-1.md#klíče-souboru) v definici bloku. Vlastní náhodný tick bloku, pokud ho má, proběhne jako první                    |
| `collision`    | `false`, nebo šest čísel, 0 až 1               | Nahrazuje kolizní tvar, o který entity narážejí. Zapisuje se stejně jako [`collision`](03-blocks-and-items-1.md#klíče-souboru) v definici bloku. `false` entity nechá projít. Funguje u bloků, které si staví vlastní kolizní boxy, jako ploty, schody a tabule |
| `speedFactor`  | číslo, 0 nebo více                             | Za každý tick, který entita na bloku stráví, se její rychlost vynásobí tímto číslem, stejně jako u [`speedFactor`](03-blocks-and-items-1.md#klíče-souboru) v definici bloku. Nahrazuje vlastní hodnotu bloku, například hodnotu písku duší                      |
| `jumpFactor`   | číslo, 0 nebo více                             | Násobí výšku skoku moba nebo hráče, který se odráží z bloku, stejně jako u [`jumpFactor`](03-blocks-and-items-1.md#klíče-souboru) v definici bloku. Nahrazuje vlastní hodnotu bloku                                                                             |
| `creativeTab`  | název karty                                    | Přesune blok na tuto kartu, pojmenovanou jako v [Karty kreativního režimu](#karty-kreativního-režimu)                                                                                                                                                           |

### Vlastnosti předmětů

*přepsání vlastností*

Předmět může dostat pravidlo nástroje klíčem `tool`, takže `overrides/minecraft/iron_pickaxe.json` s následujícím obsahem dá železnému krumpáči také těžit vše pod tagem krumpáčů rychlostí 6 a dropnout, co vytěží, a to navíc k tomu, co už těžil:

```json
{
  "tool": { "speed": 6.0, "minesWith": "#minecraft:mineable/pickaxe" }
}
```

| Klíč             | Hodnota                                                                 | Co dělá                                                                                                                                                                                                                                                                                                                                               |
| ---------------- | ----------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tool`           | objekt                                                                  | Přidá pravidlo nástroje před existující pravidla předmětu: těží bloky pod tagem bloků `minesWith` rychlostí `speed` a počítá se jako správný nástroj pro jejich kořist. Co předmět těžil dřív, zůstává stejné, stejně tak ostatní nastavení nástroje (poškození na blok, výchozí rychlost). Oba klíče jsou potřeba a tag musí existovat               |
| `maxStackSize`   | `1` až `64`                                                             | Velikost stacku                                                                                                                                                                                                                                                                                                                                       |
| `maxDamage`      | celé číslo                                                              | Odolnost                                                                                                                                                                                                                                                                                                                                              |
| `containerItem`  | název předmětu                                                          | Zůstane v mřížce výroby, tak jako kbelík                                                                                                                                                                                                                                                                                                              |
| `food`           | objekt                                                                  | Udělá z předmětu poživatelný, viz níže                                                                                                                                                                                                                                                                                                                |
| `weight`         | číslo od 0                                                              | Nesená váha jednoho tohoto předmětu (u bloku jeho předmětu) v jednotce souborů vah. Přebíjí všechny záznamy souborů vah. Viz [Váha předmětů](04-crafting-loot-and-trade.md#váha-předmětů)                                                                                                                                                             |
| `fireResistant`  | `true` nebo `false`                                                     | Upuštěný předmět nehoří v ohni ani v lávě. `false` odolnost vůči ohni odebere. Nahrazuje hodnotu předmětu jen pro tento klíč                                                                                                                                                                                                                          |
| `rarity`         | `common`, `uncommon`, `rare`, `epic` nebo barva chatu, například `gold` | Nahrazuje vzácnost předmětu jen pro tento klíč. Přebíjí `rarity` každé varianty. Barva chatu se také ukáže nad obarveným `item_name`, který předmět má. Neznámý název zaloguje chybu a předmět bude `common`                                                                                                                                          |
| `rarityWhen`     | seznam objektů                                                          | Vzácnost podle dat nebo poškození svazku. Každá položka potřebuje `rarity` (stejné hodnoty) a `nbt` (SNBT, které `custom_data` svazku musí obsahovat), `damage` (přesné poškození), nebo obojí. První shoda vyhraje a tyto položky se zkoušejí před vlastními položkami předmětu z balíčku. Svazek s vlastní komponentou vzácnosti zůstane beze změny |
| `glint`          | `true` nebo `false`                                                     | Vynutí lesk kouzla zapnutý nebo vypnutý                                                                                                                                                                                                                                                                                                               |
| `full3d`         | `true` nebo `false`                                                     | Nic nedělá v přepsání a zaloguje varování. V souboru předmětu jen vybírá rodiče vygenerovaného modelu, když balíček pro předmět nemá vlastní model                                                                                                                                                                                                    |
| `enchantability` | int, 0 nebo více                                                        | Jak dobrá kouzla dá zaklínací stůl předmětu, u jakéhokoli předmětu. Zlato je 22. `0` ji odstraní                                                                                                                                                                                                                                                      |
| `creativeTab`    | název karty                                                             | Přesune předmět na tuto kartu, pojmenovanou jako v [Karty kreativního režimu](#karty-kreativního-režimu)                                                                                                                                                                                                                                              |
| `harvestLevels`  | objekt z nástroje na úroveň                                             | Úroveň sklizně předmětu pro každý nástroj, který uvede: `pickaxe`, `axe`, `shovel`, `hoe` nebo `sword`. Úrovně se počítají jako u `harvestToolLevel`                                                                                                                                                                                                  |
| `attributes`     | objekt                                                                  | Nahrazuje `attributes` předmětu z balíčku jen pro tento klíč. Zapisuje se stejně jako v souboru předmětu: `{"attackDamage": 4}`, nebo dlouhým tvarem s `amount`, `operation` (`0` až `2`) a `slot` (`mainhand`, `offhand`, `feet`, `legs`, `chest` nebo `head`). Bez slotu se použije výchozí slot předmětu                                           |
| `repair`         | `false`, nebo id předmětu, `#tag` nebo `*`                              | Nahrazuje `repair` předmětu z balíčku jen pro tento klíč. `false` odebere komponentu opravitelnosti, takže kovadlina opravu odmítne. Jakékoli jiné id předmětu, `#tag` nebo `*` ji nastaví. `true` nebo prázdný řetězec zaloguje chybu a oprava zůstane beze změny                                                                                    |
| `components`     | objekt                                                                  | Komponenty předmětu podle id, zapisují se stejně jako `components` odvozeného předmětu, například `{"minecraft:max_stack_size": 16}`. Hodnota `null` komponentu odebere. Použijí se až po ostatních klíčích předmětu, takže je přebijí. Komponenta, která neexistuje nebo ji nelze dekódovat, zaloguje chybu a přeskočí se                            |

Název, který je zároveň blok i předmět, a to je každý umístitelný blok, přebírá obě skupiny z jednoho souboru:

```json
{
  "hardness": 0.2,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1 }
    ]
  }
}
```

Na `overrides/minecraft/oak_planks.json` to způsobí, že se prkna rozbíjejí zhruba tak rychle jako hlína, a umožní je jíst. `food` bere `heal` (`1`), `saturation` (`0.6`), `alwaysEdible` (`false`; `true` dovolí jíst při plné liště hladu) a `effects`, jejichž záznamy se píší přesně jako u typu lektvaru. Předmět, který už je jídlo, bere nové `heal`, `saturation` a `alwaysEdible`; `effects` u takového není podporováno a log to řekne. Když poživatelný předmět umisťuje blok, miř pro jedení na oblohu, protože míření na blok ho umístí: to je pořadí použití vanilly, ne chyba.

### Vlastnosti tekutin

*přepsání vlastností*

Soubor se seznamem `fluids` mění tekutiny, které už existují. Seznam drží id tekutin, cesty nebo `*` pro každou tekutinu, a tyto klíče platí jen v takovém souboru:

```json
{
  "fluids": ["water", "lava"],
  "temperature": 400,
  "density": 1200,
  "viscosity": 2000,
  "luminosity": 5,
  "gaseous": false,
  "color": "3366FF",
  "rarity": "uncommon",
  "unlocalizedName": "mypack.brine"
}
```

| Klíč              | Hodnota                              | Co dělá                                                                                                                                                                                                                               |
| ----------------- | ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `temperature`     | int, kelvin                          | Teplota tekutiny. Na 26.4.1 nic nedělá a zaloguje varování                                                                                                                                                                            |
| `density`         | int                                  | Hustota tekutiny, záporná pro plyn. Nepřevrací tok nahoru. Na 26.4.1 nic nedělá a zaloguje varování                                                                                                                                   |
| `viscosity`       | int                                  | Jak pomalu teče. Rychlost toku se mění jen u tekutiny jiného modu, a to jednou za viscosity / 200 ticků; u tekutiny z balíčku, vody nebo lávy se mění jen hodnota, kterou čtou ostatní mody. Na 26.4.1 nic nedělá a zaloguje varování |
| `luminosity`      | 0 až 15                              | Vyzářené světlo. Bloky vanilla vody a lávy si drží vlastní světlo                                                                                                                                                                     |
| `gaseous`         | `true` nebo `false`                  | Nastaví znaménko hustoty, záporné pro `true`. Na 26.4.1 nic nedělá a zaloguje varování                                                                                                                                                |
| `color`           | hexadecimální barva                  | Barevný odstín tekutiny. Nikdy nepřebarví vodu ani lávu ve světě                                                                                                                                                                      |
| `rarity`          | `common`, `uncommon`, `rare`, `epic` | Vzácnost tekutiny. Barva chatu zaloguje „Unknown rarity“ a použije se `common`                                                                                                                                                        |
| `unlocalizedName` | text                                 | Zobrazené jméno, čtené z jazykového klíče `fluid.<text>`                                                                                                                                                                              |

### Efekty typů lektvarů

*přepsání vlastností*

`effects` na nejvyšší úrovni souboru přepíše seznam efektů typu lektvaru úplně:

```json
{
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0 }
  ]
}
```

V `overrides/minecraft/swiftness.json` dává Lektvar rychlosti nově Levitaci. Každá položka přijímá `potion` (povinné), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) a `showParticles` (`true`), stejně jako v `potion_types/`, a seznam nesmí být prázdný.

### Další módy, znovunačtení a omezení

*přepsání vlastností*

Cíl, který vlastní jiný mód, by měl nést tento mód v `requires`, aby se soubor tiše přeskočil, když mód není nainstalován, místo aby se ohlásil jako chybějící cíl:

```json
{
  "requires": ["tconstruct"],
  "hardness": 1.0
}
```

Přepsání jsou živá. Původní hodnoty se zapamatují před první změnou, takže vypnutí balíčku a spuštění `/rdplserver reload` vrátí všechno na původní stav, bez restartu; totéž se stane při každém vstupu do světa. Jeden soubor na cíl: když dva balíčky přepisují tutéž věc, soubor pozdějšího balíčku nahradí dřívější celý a log to řekne.

Totéž platí pro `randomTick`: pravidlo přidané nebo odebrané přenačtením se projeví hned, v už načtených i v nových chuncích.

Dvě omezení, která stojí za to znát. Blok nebo předmět, jehož vlastní kód vlastnost počítá, ignoruje pole za ní, takže se přepsání použije, ale nic nezmění; vanilla to dělá jen u odolnosti schodů proti výbuchu, ale módy to mohou dělat kdekoli. A předměty udělané poživatelnými fungují jen u předmětů bez vlastního chování pravého kliknutí: předmět, který už při použití něco dělá, to dělat nepřestane.

Přepsání potřebují balíček i na klientovi, nejen na serveru, protože rychlost těžby, světlo i jedení se dějí na obrazovce hráče, takže nejsou pro balíčky na straně serveru. `overrides` v kategorii konfigurace `content` vypíná složku úplně.

## Skupiny tvrdosti

*bloky a předměty*

`<namespace>/hardness/*.json`

Cesta souboru uvádí skupinu v logu a nic jiného ji nečte, takže se více souborů skládá dohromady.

Dává skupině bloků násobitel doby těžby, losovaný pro každou pozici bloku. Samotný blok se nikdy nemění: nic se neregistruje, nic se nezapisuje do světa a svět otevřený bez balíčku je obyčejná vanilla.

```json
{
  "blocks": ["minecraft:stone"],
  "except": [{ "block": "minecraft:oak_log", "properties": { "axis": "y" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": -64,
  "maxHeight": 319,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### Těžba a odstřely

*skupiny tvrdosti*

| Klíč              | Povinné | Hodnota                               | Výchozí    | Co dělá                                                                                                                                                                                                                                                       |
| ----------------- | ------- | ------------------------------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | ano     | seznam názvů bloků nebo objektů       |            | Skupina. Stejné tvary jako `replace` worldgenu                                                                                                                                                                                                                |
| `except`          | ne      | seznam názvů bloků nebo objektů       | žádný      | Vyjmuto ze skupiny, ať říká `blocks` cokoli                                                                                                                                                                                                                   |
| `miningTime`      | ne      | číslo, nebo objekt s `min` a `max`    | `1.0`      | Kolikrát déle se blok rozbíjí, pro hráče i pro mob s `digs` stejně                                                                                                                                                                                            |
| `blastResistance` | ne      | číslo, nebo objekt s `min` a `max`    | `1.0`      | Násobí odolnost bloku proti výbuchu                                                                                                                                                                                                                           |
| `buckets`         | ne      | 1 až 256                              | `10`       | Na kolik kroků se rozsah dělí                                                                                                                                                                                                                                 |
| `minHeight`       | ne      | celé číslo                            | dno světa  | Pod touto výškou je los nejtvrdším krokem                                                                                                                                                                                                                     |
| `maxHeight`       | ne      | celé číslo                            | vrch světa | Nad touto výškou je los nejtvrdším krokem                                                                                                                                                                                                                     |
| `unbreakable`     | ne      | logická hodnota                       | `false`    | `true`: žádný hráč v přežití nebo dobrodružství a žádný mob s `digs` nemůže rozbít bloky skupiny, bez ohledu na `miningTime`. Kreativní režim je pořád rozbije a odstřely se řídí `blastResistance`. `false`: rozbíjejí se tempem, které nastaví `miningTime` |
| `field`           | ne      | objekt                                | viz níže   | Tvar, do kterého se los shlukuje                                                                                                                                                                                                                              |
| `requires`        | ne      | seznam id módů nebo namespace balíčků | žádný      | Soubor se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                                                             |

Jediné číslo dá každému bloku ve skupině stejný násobitel a nic se nelosuje. Dvojice `min` a `max` losuje pro každou pozici: `max` tam, kde je pole prázdné, `min` uprostřed shluku a kroky mezi nimi určuje `buckets`.

### Těžba v dobrodružném režimu a odemykání

*skupiny tvrdosti*

| Klíč          | Povinné | Hodnota          | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------- | ------- | ---------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | ne      | boolean          | `false` | `true`: blok zůstane na místě, když je vytěžen: dropy, zkušenosti, opotřebení nástroje i zvuk rozbití se stanou a blok tam stále je a lze ho těžit znovu, takže skupina je nekonečná žíla v tempu, které nastaví `miningTime`. Kreativní režim ho odstraní jako vždy. `false`: blok se po vytěžení odstraní jako obvykle                                                                                            |
| `adventure`   | ne      | objekt           | žádný   | Kdo smí skupinu rozbíjet v dobrodružném režimu, kde se jinak nic nerozbíjí. `tools` uvádí předměty, z nichž jeden musí být v ruce, prázdný seznam znamená cokoli v ruce; `teams`, `players` a `entities` říkají kdo, tým jeho názvem, hráč jménem, mob id entity pro úkol `digs`, a všechny tři prázdné znamená kohokoli s nástrojem. Přežití a kreativní režim zůstávají nedotčeny                                 |
| `advancement` | ne      | `namespace:path` | žádný   | Skupina se hráči počítá, až když má tento pokrok. Dvě skupiny mohou uvádět tentýž blok, jedna s pokrokem a jedna bez, a vyhrává ta odemčená; hráč bez něj dostane obyčejnou skupinu, nebo vanillu, pokud žádná není. Moby nemají žádné pokroky, takže skupina s podmínkou se nikdy nedostane k úkolu `digs`, a odolnost proti výbuchu a losování textury, které nepatří žádnému hráči, pocházejí z obyčejné skupiny |
| `becomes`     | ne      | objekt           | žádný   | Bloky skupiny se promění v jiný blok, v celém světě, v okamžiku, kdy kterýkoli hráč získá `advancement`: `{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`. Hned se projde každý načtený chunk a chunk načtený nebo vytvořený později se projde při příchodu, takže starý blok je pryč nadobro. Dej novému bloku vlastní skupinu, abys změnil, jak se těží                                       |

### Toto pole

*skupiny tvrdosti*

Losování se neprovádí pro každý blok úplně samostatně, jinak by tvrdé a měkké bylo čistý šum bez jakéhokoli tvaru. `field` určuje, jaký tvar nabude, a `type` volí mezi dvěma způsoby, jak se tam dostat.

```json
{
  "field": { "type": "speckle" }
}
```

| Klíč   | Povinné | Hodnota                 | Výchozí   | Co dělá                      |
| ------ | ------- | ----------------------- | --------- | ---------------------------- |
| `type` | ne      | `speckle` nebo `seeded` | `speckle` | Který z obou níže se použije |

#### speckle

*toto pole*

Každý blok losuje svůj vlastní krok a blok o jednu stěnu vedle může na něj předat slabší krok. Vznikají husté jemnozrnné tečky, většinou jednoblokové, tu a tam s větší skvrnou tam, kde se potkají. Z obou je blíž tomu, jaká je těžba v módu, od něhož si to půjčuje.

```json
{
  "field": {
    "type": "speckle",
    "chances": [30, 30, 20, 20, 10, 10, 10, 10, 50],
    "spread": 0.15
  }
}
```

| Klíč      | Povinné | Hodnota                        | Výchozí                                | Co dělá                                                                                   |
| --------- | ------- | ------------------------------ | -------------------------------------- | ----------------------------------------------------------------------------------------- |
| `chances` | ne      | seznam celých čísel, v promile | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | Jak často blok začíná na každém kroku, nejměkčí poslední. Cokoli zbyde, je nejtvrdší krok |
| `spread`  | ne      | 0.0 až 1.0                     | `0.15`                                 | Jak často se krok přenáší na sousední blok, o jeden krok slabší nebo o tři                |

Seznam se čte od nejtvrdšího po nejměkčí, takže poslední položka je nejměkčí krok a první je o jeden krok nad nejtvrdším. Výchozí šance dávají dohromady 190 promile, takže asi osm bloků z deseti padne samo na nejtvrdší krok a `spread` některé z nich zjemní, takže na nejtvrdším kroku zůstanou asi sedm z deseti a zbytek je mezi nimi rozptýlen.

#### seeded

*toto pole*

Zárodky leží na mřížce vypočítané ze světa a pozice a krok bloku vychází z toho, jak blízko je k nejbližšímu z nich. Vznikají méně, větší, kulatější skvrny, které se vzájemně prolínají, a mohou vyrůstat do ramen.

```json
{
  "field": {
    "type": "seeded",
    "cell": 8,
    "seeds": 1,
    "reach": 3.0,
    "arms": 0,
    "armReach": 0.0
  }
}
```

| Klíč       | Povinné | Hodnota                | Výchozí | Co dělá                             |
| ---------- | ------- | ---------------------- | ------- | ----------------------------------- |
| `cell`     | ne      | celé číslo, bloky      | `8`     | Jak daleko jsou zárodky od sebe     |
| `seeds`    | ne      | 1 až 4                 | `1`     | Zárodky v každé buňce               |
| `reach`    | ne      | desetinné číslo, bloky | `3.0`   | Jak daleko sahá vliv zárodku        |
| `arms`     | ne      | 0 až 6                 | `0`     | Ramena vyzařující z každého zárodku |
| `armReach` | ne      | desetinné číslo, bloky | `0.0`   | Jak daleko ramena sahají            |

Když se `arms` vynechá, skvrny jsou kulaté. Dát zárodku ramena z něj udělá uzel s úponky a ramena ze sousedních uzlů se k sobě natahují, což je žíla spíš než kulatá skvrna. Drž `reach` nad polovinou `cell`, jinak se skvrny nemohou dotknout a dostaneš oddělené koule s ničím mezi nimi.

### Zobrazení

*skupiny tvrdosti*

Násobitel sám o sobě není vidět. Aby hráč viděl, které bloky jsou tuhé, dej bloku blockstate s jednou variantou na každý bucket, všechny se stejnou váhou, vypsané od nejtvrdšího:

```json
{
  "variants": {
    "": [
      { "model": "mypack:block/stone_step0", "weight": 1 },
      { "model": "mypack:block/stone_step1", "weight": 1 }
    ]
  }
}
```

Minecraft už vybírá variantu podle pozice bloku a skupina tvrdosti mu místo toho předá bucket, takže se textura a násobitel vždy shodují. Ukázkový balíček dělá přesně toto pro svůj rubínový kámen.

Tři věci musí být správně a žádná z nich se při chybě sama neohlásí.

**Přesně `buckets` položek, všechny se stejnou váhou.** Bucket se používá jako místo v seznamu, takže seznam jiné délky, nebo takový, kde se váhy liší, tiše ukazuje na špatnou texturu.

**Název modelu s `block/` na začátku.** Blockstate v této verzi uvádí soubor modelu celý, takže `"model": "mypack:block/stone_step0"` čte `models/block/stone_step0.json`; holé `mypack:stone_step0` hledá `models/stone_step0.json`, který tam není, a položka se beze slova zahodí.

**Stejný klíč, na který se hra ptá.** Blok s jediným stavem má klíč `""` a vanilla kámen je jeden z nich. Blok s vlastnostmi má klíč ze všech vlastností, takže přepsání pro kmen chce `axis=x`, `axis=y` a `axis=z`, každé s vlastním seznamem.

Zapni `worldgenDebug` a každá skupina tvrdosti se při vstupu do světa zkontroluje proti svému upečenému modelu, přičemž se uvede blockstate, kolik variant přežilo, jakou texturu má každá z nich nakonec a které balíčky hra sloučila, aby se tam dostala. To je nejrychlejší způsob, jak najít kteroukoli ze tří věcí výše, a také varuje, když přepsání sdíleného blockstate změnilo stav, který skupina nikdy nepojmenovala.

### Co nezasáhne

*skupiny tvrdosti*

Mění se jen vlastní těžba hráče. Stroje, které bloky rozbíjejí, čtou tvrdost bloku přímo a nejsou dotčeny. Bloky, které hráč umístí, se losují stejně jako jakékoli jiné, protože losování patří místu, ne bloku, a blok přenesený jinam přebírá to, co říká jeho nové místo.

## Kompostovatelné

*bloky a předměty*

`<namespace>/compostables/*.json`

Název souboru se objeví jen v logu a nic jiného ho nečte, takže více souborů se skládá.

Mění, které předměty kompostér přijme a s jakou pravděpodobností každý z nich zvýší úroveň. Balíček může přidat vlastní předměty nebo vyjmout vanilkové. Načítač zapíše výsledek jako datovou mapu `neoforge:compostables`, takže ji kompostér i vesničané čtou stejně jako každou jinou datovou mapu.

```json
{
  "add": [
    { "item": "mypack:husk", "chance": 0.65 },
    { "item": "#minecraft:flowers", "chance": 0.65 }
  ],
  "remove": ["minecraft:poisonous_potato"],
  "requires": ["mypack"]
}
```

| Klíč           | Typ                  | Výchozí | Co dělá                                                                                                                                                    |
| -------------- | -------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | seznam               | žádný   | Předměty, které půjdou kompostovat. Každá položka je objekt s klíči níže.                                                                                  |
| `add[].item`   | id předmětu nebo tag | žádný   | Předmět jako `namespace:name`, nebo tag předmětů jako `#namespace:name`. Neznámý předmět zaloguje jeden řádek s názvem souboru a id a položka se přeskočí. |
| `add[].chance` | číslo                | žádný   | Šance od 0 do 1, že jeden předmět zvýší úroveň kompostéru. Položka bez šance nebo se šancí mimo rozsah 0 až 1 zaloguje řádek a přeskočí se.                |
| `remove`       | seznam předmětů      | žádný   | Předměty nebo `#` tagy, které se z tabulky vyjmou, včetně vanilla. Neznámý předmět zaloguje řádek a přeskočí se.                                           |
| `requires`     | seznam               | žádný   | Id balíčků, které musí být všechny načtené, aby soubor platil.                                                                                             |

Když dvě položky uvádějí stejný předmět, platí ta, která se načte jako poslední. Načtení zaloguje `Loaded N compostable(s) and M compostable removal(s)`. Odebráním souboru zmizí jeho položky při dalším načtení balíčků.

## Semínka z trávy

*bloky a předměty*

`<namespace>/grass_seeds/*.json`

Název souboru se objeví jen v logu a nic jiného ho nečte, takže více souborů se skládá.

Mění semínka, která mohou vypadnout při rozbití trávy. Balíček může do seznamu přidat vlastní semínko nebo vyjmout některé vanilkové. Načítač upraví tabulky kořisti `minecraft:blocks/short_grass` a `minecraft:blocks/tall_grass`: kde tabulka dává pšeničná semínka, vybere se nově jedno semínko z váženého seznamu, přičemž šance tabulky, bonus štěstí i pravidla výbuchu se na výběr dál uplatní.

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| Klíč           | Typ                | Výchozí | Co dělá                                                                                                                                                        |
| -------------- | ------------------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | seznam             | žádný   | Semínka, která se přidají. Každá položka je objekt s klíči níže.                                                                                               |
| `add[].item`   | id předmětu        | žádný   | Semínko jako `namespace:name`. Neznámý předmět zaloguje jeden řádek s názvem souboru a id a položka se přeskočí.                                               |
| `add[].weight` | číslo              | `10`    | Jak často padne proti ostatním semínkům v seznamu. Vanilla pšeničná semínka váží 10. Nikdy méně než 1.                                                         |
| `remove`       | seznam id předmětů | žádný   | Semínka, která se ze seznamu vyjmou. Na začátku jsou v seznamu jen pšeničná semínka. `remove`, které se neshoduje s žádnou položkou, zaloguje, že nic nenašlo. |
| `requires`     | seznam             | žádný   | Id balíčků, které musí být všechny načtené, aby soubor platil.                                                                                                 |

Nejdřív se provedou všechna odebrání ze všech souborů, potom všechna přidání, takže semínko odebrané v jednom souboru a přidané v jiném zůstane. Před každým načtením se tabulky znovu vytvoří z herních, takže vyjmutí balíčku obnoví pšeničná semínka. Načtení zaloguje `Loaded N grass seed(s)`.

---

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](03-blocks-and-items-1.md) · [Další →](04-crafting-loot-and-trade.md)
