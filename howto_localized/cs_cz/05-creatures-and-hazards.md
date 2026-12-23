[Obsah](../../HOWTO.md#čeština) · [← Předchozí](04-crafting-loot-and-trade.md) · [Další →](06-the-world-1.md)

# Tvorové a nebezpečí

## Varianty entit

*tvorové a nebezpečí*

`<namespace>/entities/*.json`

Cesta k souboru je registrační název varianty, takže `mypack/entities/angry_cow.json` zaregistruje `mypack:angry_cow`, na což odkazují `becomes`, spawnovací vejce i uložení světa.

Soubor v této složce vytvoří novou entitu z entity, která už existuje. Je to skutečná entita sama o sobě, s vlastním registračním názvem, vlastním názvem ve světě, vlastním spawnovacím vejcem a vlastní tabulkou kořisti, pokud jí ji dáš, postavená na chování jiné entity, a nikoli její náhrada. Na entitě, kterou kopíruje, se nic nemění.

Zobrazeny jsou všechny klíče najednou. Skutečný soubor obsahuje jen ty, které potřebuje.

```json
{
  "entity": "minecraft:cow",
  "name": "Angry Cow",
  "showName": false,
  "texture": "mypack:textures/entity/angry_cow.png",
  "lootTable": "mypack:entities/angry_cow",
  "profession": "mypack:jeweller",
  "baby": 0.05,
  "keepsBaseBaby": false,
  "becomes": [
    { "variant": "mypack:angry_cow", "weight": 95 },
    { "variant": "mypack:little_angry_cow", "weight": 5 }
  ],
  "sounds": { "ambient": "entity.cow.ambient", "hurt": "entity.cow.hurt", "death": "entity.cow.death", "target": "mypack:scream", "targetVaries": 3, "explode": "mypack:boom", "throw": "mypack:whoosh" },
  "soundVolume": 1.0,
  "soundPitch": 1.0,
  "immuneTo": ["fall", "drown", "explosion", "magic", "cactus", "lava", "wither", "starve", "in_wall"],
  "jumpMultiplier": 1.0,
  "fallDamage": 1.0,
  "maxFallHeight": 3,
  "stepHeight": 0.6,
  "climbs": false,
  "teleports": true,
  "walks": false,
  "breathesUnderwater": false,
  "swims": false,
  "amphibious": false,
  "waterSlowdown": 0.8,
  "absorption": 0,
  "hurtResistance": 20,
  "ignoresEffects": ["minecraft:poison"],
  "experience": 3,
  "creatureAttribute": "undefined",
  "effects": [ { "potion": "minecraft:strength", "amplifier": 1 } ],
  "despawns": true,
  "despawnAfter": 600,
  "leash": "delete",
  "noAI": false,
  "leftHanded": false,
  "fireproof": false,
  "invulnerable": false,
  "glowing": false,
  "invisible": false,
  "dropChance": 0.085,
  "scale": 1.0,
  "angryScale": 1.2,
  "leashable": true,
  "steerable": false,
  "width": 0.9,
  "height": 1.4,
  "bright": false,
  "pathPriorities": { "WATER": 0.0, "LAVA": -1.0, "DANGER_FIRE": 8.0, "DOOR_WOOD_CLOSED": 0.0 },
  "egg": { "primary": "AABBCC", "secondary": "112233" },
  "attributes": {
    "maxHealth": 20,
    "movementSpeed": 0.32,
    "attackDamage": 4,
    "knockbackResistance": 0.0,
    "followRange": 32,
    "armor": 4
  },
  "hostile": true,
  "targets": ["minecraft:player"],
  "passive": false,
  "attackReach": 3.0,
  "knockback": 0.4,
  "hitEffects": true,
  "hitFire": true,
  "threatLeast": 1,
  "threatHostile": 2,
  "persistent": false,
  "silent": false,
  "picksUpLoot": false,
  "collectsExperience": false,
  "hideArmor": false,
  "hideHeld": false,
  "tint": "C0304A",
  "tintParts": ["body", "armor", "held"],
  "ignoresSpawnRules": false,
  "throws": true,
  "throwAmmo": 8,
  "throwReload": 3,
  "throwRetreat": 3,
  "throwPower": 1.0,
  "throwArc": 0.35,
  "explodes": false,
  "explosionPower": 3.0,
  "explosionFuse": 30,
  "explosionFire": false,
  "digs": false,
  "throwReturns": false,
  "charges": false,
  "pounces": false,
  "sniffs": 0,
  "fleesWhenHurt": 0.0,
  "sleepsByDay": false,
  "home": 0,
  "patrols": false,
  "swoops": false,
  "gusts": false,
  "gustPower": 1.5,
  "equipment": {
    "mainhand": "minecraft:tnt",
    "offhand": "minecraft:shield",
    "head": "minecraft:iron_helmet",
    "chest": "minecraft:iron_chestplate",
    "legs": "minecraft:iron_leggings",
    "feet": "minecraft:iron_boots"
  },
  "spawns": [
    { "creatureType": "creature", "weight": 4, "min": 1, "max": 2 }
  ],
  "biomes": ["minecraft:plains"],
  "biomeTypes": ["plains"],
  "trackingRange": 80,
  "trackVelocity": true,
  "trackingFrequency": 3,
  "tasks": [ "-wander", { "task": "watchClosest", "priority": 6, "entity": "minecraft:player", "distance": 8 } ],
  "requires": ["mypack"]
}
```

### Identita

*varianty entit*

| Klíč              | Povinné | Hodnota                               | Výchozí                 | Co dělá                                                                                                                                                                                                |
| ----------------- | ------- | ------------------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `entity`          | ano     | `namespace:name`                      | žádný                   | Entita, na které se staví. Libovolná z jakéhokoli módu, pokud přijímá obyčejný konstruktor světa                                                                                                       |
| `name`            | ne      | řetězec                               | žádný                   | Jméno, které nese ve světě, ve zprávách o smrti a na svém vejci                                                                                                                                        |
| `showName`        | ne      | boolean                               | `false`                 | `true`: zobrazit jméno, aniž by se na ni hráč díval. `false`: jméno se nezobrazí                                                                                                                       |
| `profession`      | ne      | `namespace:name`                      | náhodné                 | U vesničana obchod, který provozuje                                                                                                                                                                    |
| `dialog`          | ne      | řetězec                               | žádný                   | Dialog jako `namespace:name`, který pravý klik na entitu otevře. [Dialogy](08-game-modes.md#dialogy)                                                                                                   |
| `baby`            | ne      | boolean nebo 0.0 až 1.0               | `false`                 | Jak často se zrodí mladá a zůstane taková. `true` je vždy, číslo je takový podíl z nich. `false`: žádná se nezrodí mladá                                                                               |
| `becomes`         | ne      | seznam                                | žádný                   | Jiné varianty, na které se tato může při zrození proměnit, podle váhy. Viz níže                                                                                                                        |
| `egg`             | ne      | boolean nebo objekt                   | `true`                  | `true`: spawnovací vejce, obarvené jako vejce entity, kterou kopíruje. `{ "primary": "AABBCC", "secondary": "112233" }` zvolí vlastní barvy, `false`: vejce se vynechá                                 |
| `egg.primary`     | ne      | řetězec                               | barva kopírované entity | Hexadecimální barva základu vejce, například `AABBCC`. Pokud chybí, vejce si ponechá barvu základu entity, kterou varianta kopíruje                                                                    |
| `egg.secondary`   | ne      | řetězec                               | barva kopírované entity | Hexadecimální barva skvrn vejce, například `112233`. Pokud chybí, vejce si ponechá barvu skvrn entity, kterou varianta kopíruje                                                                        |
| `creativeTab`     | ne      | název tabu                            | `spawn_eggs`            | Tab, ve kterém je vejce vypsané                                                                                                                                                                        |
| `becomes.variant` | ano     | řetězec                               | žádný                   | V položce `becomes` zapsané jako objekt varianta, na kterou se změní, podle jejího registračního názvu. Položka může být i jen tento název. Ta, která nepojmenuje žádnou variantu, se přeskočí         |
| `keepsBaseBaby`   | ne      | boolean                               | `false`                 | `true`: spustí se i vlastní losování mláděte u základu. `false`: bez něj se varianta založená na zombie zrodí mladá, jen jak říká `baby`, bez dítěte z vlastního losování zombie a bez kuřecího jezdce |
| `requires`        | ne      | seznam id módů nebo namespaců balíčků | žádný                   | Varianta se vynechá, pokud nejsou přítomny všechny                                                                                                                                                     |

Varianta je samostatná třída, takže svět, který nějakou obsahuje, závisí na balíčku, který ji vytvořil, stejně jako závisí na módu. Odeber soubor a tvorové v tom světě zmizí s ním.

**Jedno vejce nebo líheň dávající směs.** Varianta je samostatná třída, takže sama o sobě se vždy spawnuje přesně tak, jak říká. `becomes` je způsob, jak to balíček prolomí: seznam variant, na které se tato může při spawnu změnit, každá s váhou, rozhodnuto pro každého tvora zvlášť.

```json
{
  "becomes": [
    { "variant": "mypack:walker", "weight": 95 },
    { "variant": "mypack:little_walker", "weight": 5 }
  ]
}
```

Položka je buď samotný název varianty, který váží `1`, nebo objekt s `variant` (povinné) a `weight` (`1`, nejméně `1`). Pojmenování sebe sama je způsob, jak zůstane, jaká je, a váhy jsou šance. Dej to na `mypack:walker` a jedno vejce a jedna položka spawnu dají většinou chodce a občas malého, tak jako zombie vejce dá tu a tam dítě. Stane se to ve chvíli, kdy tvor vstoupí do světa, takže to platí pro vejce, `/summon` i přirozený spawn, a tvor, který dorazí, je skutečný tvor zvolené varianty se vším, co ta varianta říká. Líheň je přísnější: losuje jen mezi variantami na stejném základním mobovi a ve stejném týmu jako varianta, na kterou je nastaven, takže líheň zombie dává zombie toho týmu a jejich mláďata, nikdy tvora jiného druhu nebo jiného týmu, tak jako vanilla líheň zombie zůstává líhní zombie. Mezi různými typy entit musí být příbuzní také stejného typu, nebo sdílet jeho `modelBase`. Varianta získaná tímto způsobem se znovu neproměňuje, takže dvě varianty se mohou navzájem uvádět, aniž by se točily dokola.

**Kam patří `baby`.** Hra nemá vlastní zombie mládě: existuje jedna zombie, která při spawnu losuje, zda je dítě. `baby` říká jak často, takže `"baby": 0.05` je zvyk vanilly a `"baby": true` je vždy. Varianta nepřevezme navíc losování samotné zombie, takže se neobjeví žádné dítě ani kuřecí jezdec, o které `baby` nežádalo; `keepsBaseBaby` toto losování vrací. Jsou to dva způsoby, jak dosáhnout téhož, a co zvolit, záleží na rozdílu, který chceš: samotné `baby` dává jednu variantu, která je někdy mladá, `becomes` dává několik variant, které se liší čímkoli, a směs obou je v pořádku.

### Vzhled

*varianty entit*

| Klíč         | Povinný | Hodnota                                | Výchozí        | Co dělá                                                                                                                                                                              |
| ------------ | ------- | -------------------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `texture`    | ne      | `namespace:textures/entity/<file>.png` | žádný          | Vlastní skin, rozložený stejně jako u entity, kterou kopíruje                                                                                                                        |
| `leftHanded` | ne      | boolean                                | `false`        | `true`: drží zbraň v druhé ruce. `false`: drží zbraň jako obvykle                                                                                                                    |
| `glowing`    | ne      | boolean                                | `false`        | `true`: obrys vidět skrz zdi. `false`: obrys se nevykresluje                                                                                                                         |
| `invisible`  | ne      | boolean                                | `false`        | `true`: nevykresluje se, ačkoli její výbava ano. `false`: vykresluje se jako obvykle                                                                                                 |
| `scale`      | ne      | desetinné číslo                        | `1.0`          | Jak velká se vykresluje a jak velký je její hitbox                                                                                                                                   |
| `angryScale` | ne      | desetinné číslo                        | `scale`        | Velikost, na kterou se nafoukne, dokud má koho napadnout, a tři sekundy poté, co o cíl přijde                                                                                        |
| `width`      | ne      | desetinné číslo                        | jako u základu | Šířka jejího hitboxu před použitím `scale`                                                                                                                                           |
| `height`     | ne      | desetinné číslo                        | jako u základu | Výška jejího hitboxu před použitím `scale`                                                                                                                                           |
| `bright`     | ne      | boolean                                | `false`        | `true`: vykresluje se na plné světlo, ať stojí kdekoli, jako v poledním slunci, takže ji nikdy nezatemní noc, stín ani jeskyně. `false`: zatemní ji noc, stín a jeskyně jako obvykle |
| `hideArmor`  | ne      | boolean                                | `false`        | `true`: nosí brnění, aniž by se vykreslovalo. `false`: brnění se vykresluje                                                                                                          |
| `hideHeld`   | ne      | boolean                                | `false`        | `true`: totéž pro to, co drží. `false`: vykresluje se                                                                                                                                |
| `tint`       | ne      | hexadecimální barva                    | žádný          | Obarví entitu při vykreslení                                                                                                                                                         |
| `tintParts`  | ne      | seznam `body`, `armor`, `held`         | `["body"]`     | Kterých částí se odstín týká                                                                                                                                                         |

`scale` mění model i hitbox na obou stranách, takže co vidíš, to můžeš trefit. Tvor, který si mění velikost sám, rostoucí zvíře nebo zombie, která je dítě, se škáluje kolem velikosti, kterou si zvolil, takže se oba nepotírají. `angryScale` ji nafoukne, dokud má cíl, a vrátí na `scale`, když o něj přijde. Protože se klientovi nikdy neřekne, co tvor loví, nese tuto zprávu příznak sprintu; nastavuje se u varianty, která používá `angryScale`, a u ničeho jiného, takže mód čtoucí sprint u tvých variant uvidí, že se mění. Růst pod nízkým stropem je možný, stejně jako u rostoucího slizounu, proto rozdíl drž mírný.

`texture` se naváže místo té, kterou by entita normálně používala, ať dědí jakýkoli renderer, takže funguje pro entity z módů stejně jako pro entity vanilly. Musí odpovídat modelu, na který se kreslí, protože model je modelem základní entity: je to skin, ne nový tvar. Vrstvy si ponechávají vlastní textury, takže brnění stále vypadá jako brnění i na zombie s novým skinem.

Brnění se vykresluje jen na entitě, jejíž renderer má vrstvu brnění, tedy na humanoidních mobech a vesničanech. Varianta krávy nebo pavouka může nést brnění a dostane jeho ochranu, ale nic ho nevykreslí, takže `armor` pod `attributes` je obvykle uspořádanější způsob, jak takového tvora zpevnit. `hideArmor` je pro opačný případ: humanoid, který má mít brnění ve svých slotech, kvůli ochraně nebo kvůli módu, který je čte, aniž by bylo vidět.

### Jeho zvuky

*varianty entit*

| Klíč          | Povinné | Hodnota | Výchozí        | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------- | ------- | ------- | -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `sounds`      | ne      | objekt  | jako u základu | `ambient`, `hurt` a `death`, každý zaregistrovaná zvuková událost, přičemž název z 1.12.2 se stále čte, viz [názvy zvuků](11-reference.md#seznamy-hodnot). Tři další, pro které nemá základní zvuk: `target` se přehraje jednou pokaždé, když si vezme cíl, a `explode` je to, jak zní jeho výbuch, ať už se vyhodí do vzduchu pomocí `explodes`, nebo hází TNT pomocí `throws`. `throw` se přehraje, když cokoli hází pomocí `throws`, místo hodu sněhovou koulí nebo syčení doutnáku u TNT. `targetVaries` posune každé přehrání `target` nahoru nebo dolů o náhodnou hodnotu v rozsahu tolika půltónů, takže `3` se vychyluje o čtvrt oktávy na obě strany; `0` ho přehraje tak, jak je. V této verzi hra přehrává i svůj vlastní zvuk výbuchu, protože klient 1.20.1 si zvuk výbuchu vybírá sám; v 1.21.1 ho `explode` nahradí |
| `soundVolume` | ne      | číslo   | `1.0`          | Jak hlasité ty zvuky jsou                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `soundPitch`  | ne      | číslo   | `1.0`          | Jak vysoko se přehrávají. Pod 1 je hlubší, nad 1 pisklavější                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `silent`      | ne      | boolean | `false`        | `true`: nevydává žádný zvuk. `false`: vydává své obvyklé zvuky                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |

### Zdraví, poškození a efekty

*varianty entit*

| Klíč                | Povinné | Hodnota                                           | Výchozí        | Co dělá                                                                                                                                                                                                                                                                            |
| ------------------- | ------- | ------------------------------------------------- | -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `immuneTo`          | ne      | seznam typů poškození                             | žádný          | Poškození, které odmítá, podle názvů z 1.12.2, `fall`, `drown`, `explosion`, `explosion.player`, `magic`, `indirectMagic`, `mob`, `player`, `inWall` a dalších, nebo podle id typu poškození. Viz [typy poškození](11-reference.md#seznamy-hodnot)                                 |
| `fallDamage`        | ne      | desetinné číslo                                   | `1.0`          | Násobí poškození, které způsobí pád. `0` poškození pádem odebere                                                                                                                                                                                                                   |
| `absorption`        | ne      | desetinné číslo                                   | `0`            | Srdce navíc nad její zdraví                                                                                                                                                                                                                                                        |
| `creatureAttribute` | ne      | `undefined`, `undead`, `arthropod` nebo `illager` | jako u základu | Za co se počítá, takže Smite a léčivé lektvary s ní zacházejí odpovídajícím způsobem                                                                                                                                                                                               |
| `effects`           | ne      | seznam objektů                                    | žádný          | Efekty, které má vždy: `{ "potion": "minecraft:strength", "amplifier": 1 }`                                                                                                                                                                                                        |
| `fireproof`         | ne      | boolean                                           | `false`        | `true`: nikdy nechytí oheň, takže ji oheň ani láva nikdy nezraní a na denním světle nehoří. `false`: může chytit oheň jako obvykle                                                                                                                                                 |
| `invulnerable`      | ne      | boolean                                           | `false`        | `true`: nedostává poškození od ničeho kromě prázdnoty a kreativního režimu. `false`: dostává poškození jako obvykle                                                                                                                                                                |
| `attributes`        | ne      | objekt                                            | žádný          | `maxHealth`, `movementSpeed`, `attackDamage`, `attackSpeed`, `knockbackResistance`, `followRange`, `armor`. Atribut, který entita normálně nemá, jí je dán. `attackSpeed` je počet úderů za sekundu u bojovníka na blízko, `1` tak, jak ho má hra, takže `2` udeří dvakrát častěji |
| `hurtResistance`    | ne      | celé číslo, ticky                                 | `20` ze hry    | Jak dlouho po zásahu ji nelze znovu zranit. Údery rychlejší než polovina této hodnoty se ztrácejí, takže rychlý útočník chce cíl s menší hodnotou                                                                                                                                  |
| `ignoresEffects`    | ne      | seznam názvů efektů                               | žádný          | Efekty, které se na ni nikdy neuchytí, ať je uplatní kdokoli nebo cokoli: zásah, výbuch lektvaru, maják, šíp, `/effect`. `all` odmítne každý efekt, takže varianta začíná s čistým štítem. Její vlastní `effects` se na ni stále nasadí                                            |

### Pohyb

*varianty entit*

| Klíč             | Povinné | Hodnota                | Výchozí        | Co dělá                                                                                                                                                                                                                                                                                         |
| ---------------- | ------- | ---------------------- | -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `jumpMultiplier` | ne      | desetinné číslo        | `1.0`          | Násobí rychlost jeho skoku. Výška roste rychleji než hodnota, takže `2.0` skáče zhruba třiapůlkrát výš než entita, kterou kopíruje, a `0.5` zhruba třetinu té výšky                                                                                                                             |
| `maxFallHeight`  | ne      | celé číslo             | jako u základu | Jak hluboko je ochotna sestoupit při hledání cesty                                                                                                                                                                                                                                              |
| `noAI`           | ne      | boolean                | `false`        | `true`: stojí tam, kam je postavena, a nedělá nic. `false`: jedná jako obvykle                                                                                                                                                                                                                  |
| `leashable`      | ne      | boolean                | `false`        | `true`: lze ji vést na vodítku, i když to entita, kterou kopíruje, nikdy neuměla. `false`: lze ji vést, jen pokud to uměla entita, kterou kopíruje                                                                                                                                              |
| `steerable`      | ne      | boolean                | `false`        | `true`: lze ji řídit, když se na ní jede. `false`: řídit ji nelze                                                                                                                                                                                                                               |
| `pathPriorities` | ne      | objekt                 | žádný          | Čím bude procházet, jako `WATER`, `LAVA`, `DANGER_FIRE`, `DOOR_WOOD_CLOSED` a ostatní herní typy cest, každý číslo, kde záporné znamená nikdy. `DANGER_CACTUS` a `DAMAGE_CACTUS` z 1.12.2 se čtou jako `DANGER_OTHER` a `DAMAGE_OTHER`, kam tato verze řadí kaktus spolu s keři sladkých bobulí |
| `stepHeight`     | ne      | desetinné číslo, bloky | jako u základu | Jak vysoký schod vyjde bez skoku                                                                                                                                                                                                                                                                |
| `climbs`         | ne      | boolean                | jako u základu | `true`: leze po každé zdi, do které narazí, jako pavouk, ať je její základ jakýkoli. `false`: neleze po ničem, ani po žebříku, a pavouk zůstane na zemi                                                                                                                                         |
| `teleports`      | ne      | boolean                | `true`         | Zda se enderman nebo shulker smí teleportovat: `true` mu to dovolí, `false` ho nechá stát, kde stojí, i na denním světle a ve vodě                                                                                                                                                              |
| `walks`          | ne      | boolean                | `false`        | `true`: králík chodí jako ostatní zvířata místo pohybu po skocích. `false`: pohybuje se po skocích. Čte to jen králík                                                                                                                                                                           |

### Voda

*varianty entit*

| Klíč                 | Povinný | Hodnota         | Výchozí | Co dělá                                                                                                                                                                                                                                                                                            |
| -------------------- | ------- | --------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breathesUnderwater` | ne      | boolean         | `false` | `true`: nikdy se neutopí a klesne ke dnu, kde chodí, místo aby plaval k hladině. Na zemi se stále orientuje, takže hluboká voda, ze které nevyjde, ho udrží. `false`: utopí se jako obvykle a ke dnu nechodí                                                                                       |
| `swims`              | ne      | boolean         | `false` | `true`: pohybuje se vodou jako chobotnice nebo strážce a nikdy se neutopí. Cestu hledá vodou, ne po zemi, takže patří do vody a mimo ni uvízne. `false`: takto neplave                                                                                                                             |
| `amphibious`         | ne      | boolean         | `false` | `true`: chodí po souši a ve vodě plave správně, přičemž při vstupu do vody a výstupu z ní mění způsob hledání cesty. Nikdy se neutopí. Cokoli pronásledoval, zapomene na okraji vody, takže pokaždé, když ho překročí, na chvíli zaváhá. `false`: nemění způsob pohybu při vstupu do vody ani z ní |
| `waterSlowdown`      | ne      | desetinné číslo | `0.8`   | Jak moc ji voda zpomaluje. Vyšší je rychlejší                                                                                                                                                                                                                                                      |

### Boj

*varianty entit*

| Klíč            | Povinné | Hodnota                | Výchozí              | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| --------------- | ------- | ---------------------- | -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hostile`       | ne      | boolean                | `false`              | `true`: útočí na to, k čemu dosáhne, a brání se, když je zraněna. Nepřátelská varianta se pro hru počítá za monstrum, ať je její základ jakýkoli, takže ji drží limit monster. Mírná obtížnost ji odstraní, jen když je její základ monstrum; jakýkoli jiný základ zůstane, ale nemůže tam hráče zranit. Zahodí úkoly zvířat, se kterými základ přišel: rozmnožování, lákání, následování rodiče, majitele nebo vlastního druhu, sezení. `false`: zachovává chování a úkoly svého základu |
| `targets`       | ne      | seznam názvů entit     | hráč                 | Co hledá, dokud je nepřátelská. `minecraft:player` se chápe, i když hráč není zaregistrovaná entita                                                                                                                                                                                                                                                                                                                                                                                       |
| `attackReach`   | ne      | desetinné číslo, bloky | podle její velikosti | Jak daleko sahá úder na blízko. Hra sahá dvojnásobek šířky, a proto zvětšený tvor zasáhne z větší dálky; toto to nastaví přímo                                                                                                                                                                                                                                                                                                                                                            |
| `knockback`     | ne      | desetinné číslo        | `0.4` u základu      | Jak silně její údery odhazují. `0` neodhazuje vůbec                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `hitEffects`    | ne      | boolean                | `true`               | Zda na to, co zasáhne, nasadí efekt, který nasazuje entita, kterou kopíruje: wither u wither kostlivce, jed u jeskynního pavouka, hlad u husku (`true`). `false`: zasahuje jen poškozením                                                                                                                                                                                                                                                                                                 |
| `hitFire`       | ne      | boolean                | `true`               | Zda zapálí to, co zasáhne, když by to udělala entita, kterou kopíruje: hořící zombie, ohnivá koule blaze (`true`). `false`: nic, co udělá, nezačne oheň na jejím cíli                                                                                                                                                                                                                                                                                                                     |
| `passive`       | ne      | boolean                | `false`              | `true`: zastaví ji v útoku na cokoli, ať se normálně chová jakkoli. `false`: útočí jako obvykle                                                                                                                                                                                                                                                                                                                                                                                           |
| `threatLeast`   | ne      | celé číslo             | `0`                  | Nejnižší pásmo hrozby, ve kterém musí stát hráč nebo jiný nositel do 128 bloků, než se varianta spawnuje přirozeně. `0` se spawnuje jako obvykle                                                                                                                                                                                                                                                                                                                                          |
| `threatHostile` | ne      | celé číslo             | `0`                  | Nejnižší pásmo hrozby, ve kterém musí hráč stát, než za ním varianta vyrazí sama. Pod ním je varianta k tomuto hráči mírná, ačkoli se stále brání, když ji udeří. `0` útočí jako obvykle                                                                                                                                                                                                                                                                                                  |

`hostile` také odebere chování, které tvora nutilo utíkat: zvíře, které se hráčům vyhýbalo nebo panikařilo při zranění, nedělá ani jedno, jakmile je nepřátelské, protože jinak by utíkalo před tím, na co má útočit. Vyžaduje entitu, která chodí po zemi, protože používá stejné chování útoku, jaké vanilla dává svým vlastním mobům. Létající nebo plavající základ se zaloguje a nechá být. `passive` působí šířeji, ale zasahuje jen chování postavené tak, jak ho staví vanilla; mód, jehož nepřátelství je zapsáno v jeho vlastním ticku nebo kódu poškození, není něco, co by balíček mohl vymluvit.

### Výbava, dropy a zkušenosti

*varianty entit*

| Klíč                 | Povinné | Hodnota                     | Výchozí        | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| -------------------- | ------- | --------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `lootTable`          | ne      | `namespace:entities/<name>` | jako u základu | Co z ní padá. Bez toho padá to, co padá z entity, kterou kopíruje                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `experience`         | ne      | celé číslo                  | jako u základu | Kolik zkušeností z ní padá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `collectsExperience` | ne      | boolean                     | `false`        | `true`: sbírá zkušenosti jako hráč: koule do osmi bloků k ní plují a berou se dotykem, Oprava na její výbavě se uplatní jako první a body se skládají do úrovní na hráčově vlastní křivce, zachované na mobovi přes uložení. To, co zabije, dropne své zkušenosti, jako by zabití provedl hráč, blok, který rozbije její úkol `digs`, dropne vlastní zkušenosti bloku a losování zkušeností z `block_drops` připadne i jí. Při smrti dropne sedm za úroveň až do sta, ledaže je `keepInventory` nastaveno na `true`. Cíle s kritériem `xp` nebo `level` nesou její celkovou hodnotu a úroveň na řádku pojmenovaném jejím UUID, takže je funkce čte pomocí `execute if score` nebo selektoru `scores={<objective>=N..}`. Své úrovně utrácí za práci s kovadlinou jako hráč, viz [Práce s kovadlinou](04-crafting-loot-and-trade.md#práce-s-kovadlinou). `false`: nesbírá žádné zkušenosti a na práci s kovadlinou žádné neutrácí |
| `dropChance`         | ne      | 0 až 1                      | `0`            | Jak pravděpodobné je, že každý kus výbavy dropne                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `picksUpLoot`        | ne      | boolean                     | `false`        | `true`: sbírá to, přes co přejde. `false`: nesbírá nic                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `equipment`          | ne      | objekt                      | žádný          | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, každý název předmětu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |

Varianta dropuje to, co dropuje entita, kterou kopíruje, protože tabulka kořisti je pevně v kódu té entity a nehledá se podle názvu. `lootTable` ji nasměruje na tvou vlastní tabulku, kterou pak dodáš v `loot_tables/entities/<name>.json` jako každou jinou.

### Zvláštní chování

*varianty entit*

| Klíč               | Povinný | Hodnota             | Výchozí                 | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------ | ------- | ------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `digs`             | ne      | boolean             | `false`                 | `true`: prokope se vším, co stojí mezi ním a jeho cílem, nástrojem v ruce: lopatou hlínou, pískem a štěrkem, krumpáčem kamenem, sekerou dřevem, a jen tím, co materiál toho nástroje dokáže rozbít, takže dřevěný krumpáč nikdy neotevře železnou rudu a obsidián neotevře nic kromě diamantu. Blok trvá tak dlouho, jak by trval hráči s tím nástrojem, dropne, co by dropnul, a nástroj se opotřebuje. Nástroj mu dej pomocí `equipment`; holýma rukama nekope nic a nekope nic tam, kde je `mobGriefing` na `false`. Nikdy nehledá cestu kolem: s cílem jde přímo na něj a prokope, co mu stojí v cestě, a kde nástroj blok neotevře, stojí a tlačí. Vyžaduje `hostile`. Své cíle bere, aniž by je musel vidět, protože to, k čemu se prokopává, je ze své podstaty za něčím. `false`: nekope vůbec |
| `fleesLight`       | ne      | 0 až 15             | `0`                     | Uteče na tmavší místo, kdykoli je světlo tam, kde stojí, na této úrovni nebo výše, včetně denního světla. Pochodeň dává 14 vedle sebe a o jeden méně na každý blok. `0` nikdy neutíká před světlem. Není-li v dosahu tmavší místo, zůstane stát na místě                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `followsPlayers`   | ne      | celé číslo, bloky   | `0`                     | Jde za nejbližším hráčem v režimu přežití nebo dobrodružství v rámci svého dosahu sledování a zastaví se o tolik bloků dál, přitom ho sleduje. S `fleesLight` čeká na okraji světla, místo aby do něj vešel. Jakmile má cíl k boji, přestane sledovat. `0` nikdy nesleduje                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `teleportsWhenHit` | ne      | celé číslo, bloky   | `0`                     | Nelze mu ublížit: každý zásah, oheň, pád nebo jiná újma nic neudělá. Když ho někdo udeří, teleportuje se až o tolik bloků daleko. Odstranit ho jde jen `/kill` a prázdnota. Funguje bez ohledu na `teleports`. `0` vypíná                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `pulls`            | ne      | boolean             | `false`                 | `true`: hodí ruku po hráči, který je od něj 4 bloky až do svého dosahu sledování a kterého vidí. Ruka, která hráče zasáhne, ho k němu přitáhne a nezpůsobí žádné poškození; ruka, která trefí blok, zmizí. Míří na svůj cíl, a když žádný nemá, na hráče, za kterým jde, proto potřebuje `hostile` nebo `followsPlayers`. `false`: ruku neháže                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `pullReload`       | ne      | celé číslo, sekundy | `5`                     | Čas mezi hody rukou                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `pullPower`        | ne      | desetinné číslo     | `1.0`                   | Jak silně ruka táhne. Při `1.0` hráč deset bloků daleko přistane zhruba u jeho nohou; přitažení nikdy nezpůsobí poškození pádem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `pullItem`         | ne      | název předmětu      | `minecraft:ender_pearl` | Předmět, který představuje letící ruku. Dejte balíčku předmět s texturou ruky a pojmenujte ho zde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `throws`           | ne      | boolean             | `false`                 | `true`: háže to, co drží, na svůj cíl z dálky, a je-li to TNT, zapálí ho a ustoupí. Vyžaduje `hostile`. `false`: to, co drží, neháže                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `throwAmmo`        | ne      | celé číslo          | žádný                   | Kolik toho má k hození. Vynecháno, nikdy mu nedojde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `throwReload`      | ne      | celé číslo, sekundy | `explosionFuse` ticků   | Jak dlouho zůstává jeho ruka prázdná, než sáhne po dalším, v sekundách. Bez zadání čeká tolik ticků, kolik je `explosionFuse` (30 ticků, tedy 1,5 sekundy, pokud není nastaveno)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `throwRetreat`     | ne      | celé číslo, sekundy | `explosionFuse` ticků   | Jak dlouho se po hodu drží stranou, než se vrátí, v sekundách. Bez zadání se drží stranou tolik ticků, kolik je `explosionFuse` (30 ticků, tedy 1,5 sekundy, pokud není nastaveno)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `throwPower`       | ne      | desetinné číslo     | `1.0`                   | Jak silně hází. Zdvojnásobení zhruba zdvojnásobí dosah                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `throwArc`         | ne      | desetinné číslo     | `0.35`                  | Jak vysoko vrhá. Vyšší visí déle, blízko nuly je plochý hod, pod nulou hází dolů                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `throwReturns`     | ne      | boolean             | `false`                 | `true`: to, co hodí, letí jako trojzubec: zasáhne za `attackDamage` varianty, nebo za 8 u základu bez něj, a pak se vrátí zpět do jeho ruky, jako ho Věrnost vrací trojzubci. Nikdy se nespotřebuje a míří se na cíl tak, jak míří kostlivec, rychleji s `throwPower` a s menším rozptylem na vyšších obtížnostech, a vrhač během letu stojí na místě, takže se na něj `throwAmmo`, `throwReload`, `throwRetreat` a `throwArc` nevztahují. TNT se hází jako vždy. `false`: to, co hodí, se nevrací                                                                                                                                                                                                                                                                                                     |
| `explodes`         | ne      | boolean             | `false`                 | `true`: vyhodí se do vzduchu vedle svého cíle jako creeper. Vyžaduje `hostile`. `false`: nevyhazuje se do vzduchu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `explosionPower`   | ne      | číslo               | `3.0`                   | Jak velký je výbuch. Creeper má 3, TNT má 4. Na základu creepera nebo ghasta zápis tohoto klíče nebo `explosionFuse` nastaví i vlastní výbuch základu bez `explodes`: velikost výbuchu a doutnák creepera, ohnivou kouli ghasta, každé v celých číslech, takže ghast, kterému je dáno jen `explosionFuse`, vybuchuje na 3 místo svého vlastního 1                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `explosionFuse`    | ne      | celé číslo, ticky   | `30`                    | Jak dlouho syčí, než vybuchne, a vlastní doutnák základu creepera                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `explosionFire`    | ne      | boolean             | `false`                 | `true`: zanechává požáry. `false`: nezanechává žádné                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `charges`          | ne      | boolean             | `false`                 | `true`: řítí se na svůj cíl z dálky a při dotyku zasáhne silným odhozením, jako pustošič, pak odpočívá před dalším náběhem. Vyžaduje `hostile`. `false`: neřítí se                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `pounces`          | ne      | boolean             | `false`                 | `true`: skrčí se a pak skočí na svůj cíl obloukem a při dopadu udeří, jako liška. Vyžaduje `hostile`. `false`: neskáče                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `sniffs`           | ne      | celé číslo, bloky   | `0`                     | Slyší hráče pohybující se v tomto okruhu bloků, ať jsou za zdí nebo ne, a jde tam, kde je slyšel; plížícího se nebo stojícího hráče neslyší a toho, koho pak uvidí, se stane jeho cílem. `0` neposlouchá. Vyžaduje `hostile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `fleesWhenHurt`    | ne      | 0.0 až 1.0          | `0`                     | Přeruší boj a uteče před tím, s kým bojuje, dokud je jeho zdraví pod tímto zlomkem, a vrátí se, jakmile je nad ním. `0` nikdy neuteče. Vyžaduje `hostile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `sleepsByDay`      | ne      | boolean             | `false`                 | `true`: ve dne najde stín a stojí tam do noci nebo dokud na něj něco nezaútočí. Dokud odpočívá, leží na boku. `false`: ve dne neodpočívá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `home`             | ne      | celé číslo, bloky   | `0`                     | Drží se v tomto počtu bloků kolem místa, kde poprvé stál, bloumá uvnitř a vrací se, když zabloudí. `0` se toulá volně                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `patrols`          | ne      | boolean             | `false`                 | `true`: prochází krajinu v dlouhých etapách s ostatními svého druhu, kteří následují vůdce, jako hlídka pillagerů. Skupina, která se spawnuje společně, si zvolí jednoho vůdce; ostatní se drží několik bloků od něj, a když vůdce zvolí cíl, zvolí ho všichni. Následovník, který o vůdce přijde, se ujme vedení sám. Vyžaduje `hostile`. `false`: nehlídkuje                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `swoops`           | ne      | boolean             | `false`                 | `true`: krouží nad svým cílem a střemhlav se jím prožene, přičemž při průletu udeří, jako fantom. Varianta dostane létajícího pomocníka, takže při lovu létá a v klidu přistane na zemi; potřebuje základ, který je tvor, například papoušek, ale netopýr ne. Vyžaduje `hostile`. `false`: nepikíruje                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `gusts`            | ne      | boolean             | `false`                 | `true`: navine se a vypustí na svůj cíl z dálky poryv větru, který vše poblíž cíle odhodí zpět a nahoru, jako větrná střela breeze. Vyžaduje `hostile`. `false`: nevypouští poryv větru                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `gustPower`        | ne      | desetinné číslo     | `1.5`                   | Jak silně poryv odhazuje. Zásah od moba má 0.4, silné kouzlo odhození asi 1                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

**Stín.** Všechny čtyři klíče dohromady dělají tvora tmy: drží se neosvětlené země, pronásleduje nejbližšího hráče z několika bloků, při každém zásahu uklouzne a hráče, který se zatoulá ke světlu, vtáhne zpět do tmy. Žádný z nich nevyžaduje `hostile`; přidejte ho a `attackDamage`, pokud chcete, aby ještě kousal. Zvuk `throw` z `sounds` se přehraje s každou rukou.

```json
{
  "base": "minecraft:zombie",
  "name": "Shadow",
  "texture": "examplepack:textures/entity/shadow.png",
  "attributes": { "movementSpeed": 0.3, "followRange": 24.0 },
  "fleesLight": 8,
  "followsPlayers": 6,
  "teleportsWhenHit": 12,
  "pulls": true,
  "pullReload": 6,
  "pullPower": 1.0,
  "pullItem": "examplepack:shadow_hand",
  "sounds": { "throw": "minecraft:entity.ender_dragon.flap" }
}
```

**Házení místo útoku.** `explodes` pošle tvora dovnitř, aby se vyhodil do vzduchu. `throws` je opačný temperament: drží si odstup, hází, co má v hlavní ruce, na to, s čím bojuje, a je-li to náhodou TNT, zapálí ho, hodí a ustoupí, zatímco hoří.

```json
{
  "hostile": true,
  "throws": true,
  "explosionFuse": 50,
  "equipment": { "mainhand": "minecraft:tnt" }
}
```

Házením se jeho ruka vyprázdní, protože to hodil. Pak se drží stranou po dobu `throwRetreat`, po `throwReload` sáhne po dalším a obrátí se zpět na svůj cíl: smyčka hodit, ustoupit, přebít, přiblížit se. Dej mu `throwAmmo` a ta smyčka skončí, když počet dojde, přičemž jeho ruka zůstane navždy prázdná a převezme jeho obyčejný útok. Vynech `throwAmmo` a nikdy mu nedojde.

Počet je zapsán do tvora, takže se nedoplní jen proto, že se chunk vyložil a znovu načetl. Cokoli, co není TNT, letí jako předmět a dopadne, takže sapér hážící kameny nebo shnilé maso je stejně snadný jako ten, co hází výbušniny.

`explosionFuse` zůstává rozbuškou hozeného TNT a zastupuje kterýkoli časovač, který vynecháš, takže varianta napsaná před těmito klíči se chová přesně jako dřív.

Jak samotný hod letí, určují `throwPower` a `throwArc`. První je násobitel odhozu, a protože odhoz už s vzdáleností roste, jeho zvýšení prodlouží dosah, aniž by se změnilo, jak dlouho hod visí ve vzduchu. Druhý je zvednutí a mění tvar: vysoké a hod přeletí zeď a nespěchá, blízko nuly se hází naplocho a dopadne téměř hned, pod nulou se hází dolů na něco pod sebou. Obojí nechává rozbušku na pokoji, takže vržená nálož a plochá vybuchnou stejný počet sekund po opuštění ruky, což rozhoduje, zda praskne nad hlavou, nebo dopadne první a čeká. Odkud bude házet, určuje jeho `followRange`, a jako obvykle se přiblíží, jakmile jsi blíž než tři bloky, takže je nebezpečný na dálku a v tvé tváři obyčejný.

#### Stínová ruka

`shadowHand` dává ruce vlastní hodiny a pravidla: tvor nepotřebuje cíl ani hráče, za kterým jde, stačí hráč stojící ve světle poblíž něj. Tady hází zhruba dvakrát častěji než výchozí nastavení a na dvě sekundy zakryje obrazovku texturou ruky.

```json
{
  "entity": "minecraft:zombie",
  "name": "Lurker",
  "texture": "examplepack:textures/entity/lurker.png",
  "fleesLight": 8,
  "pullItem": "examplepack:shadow_hand",
  "shadowHand": { "reload": 100, "overlay": "examplepack:textures/gui/shadow_hand.png", "overlayTicks": 40 }
}
```

| Klíč                                 | Povinný | Hodnota                        | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------------------------------ | ------- | ------------------------------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `shadowHand`                         | ne      | objekt                         | žádný   | Druhý druh házející ruky. Jakmile skončí její nabíjení, má `chance`, že hodí na hráče, který není v kreativním režimu, do `search` bloků, který stojí ve světle o síle alespoň `light`, je dál než `minRange` a blíž než `maxRange` bloků a je vidět. Ruka za letu klesá a zasaženého hráče stáhne k házejícímu. Nepotřebuje ani `hostile`, ani `followsPlayers`. `{}` převezme každou výchozí hodnotu níže |
| `shadowHand.reloadSpread`            | ne      | celé číslo, ticky              | `32`    | Náhodné zpoždění až o tolik ticků, přidané ke každému `reload`, aby dva tvorové spolu neházeli. `0` nepřidá nic                                                                                                                                                                                                                                                                                             |
| `shadowHand.search`                  | ne      | desetinné číslo, bloky         | `16`    | Jak daleko od tvora sahá hledání hráče, jako krabice kolem něj. Nikdy méně než 1                                                                                                                                                                                                                                                                                                                            |
| `shadowHand.minRange`                | ne      | desetinné číslo, bloky         | `3`     | Hráč blíž než tohle se nikdy netrefí                                                                                                                                                                                                                                                                                                                                                                        |
| `shadowHand.maxRange`                | ne      | desetinné číslo, bloky         | `10`    | Hází jen na hráče blíž než tohle. Nikdy méně než `minRange`; za `search` je limitem hledací krabice                                                                                                                                                                                                                                                                                                         |
| `shadowHand.inaccuracy`              | ne      | desetinné číslo                | `14`    | Jak daleko ruka uhýbá od svého cíle. Nikdy méně než 0                                                                                                                                                                                                                                                                                                                                                       |
| `shadowHand.inaccuracyPerDifficulty` | ne      | desetinné číslo                | `4`     | Odečte se od `inaccuracy` za každý stupeň obtížnosti (Snadná 1, Normální 2, Těžká 3), nikdy méně než 0                                                                                                                                                                                                                                                                                                      |
| `shadowHand.pull`                    | ne      | desetinné číslo, 0 nebo více   | `0.31`  | Jak silně zásah stáhne hráče k házejícímu. Škáluje boční a dopředný tlak                                                                                                                                                                                                                                                                                                                                    |
| `shadowHand.overlay`                 | ne      | `namespace:textures/...png`    | žádný   | Textura ruky vykreslená přes obrazovku zasaženého hráče. Prázdná nevykreslí nic                                                                                                                                                                                                                                                                                                                             |
| `shadowHand.overlayTicks`            | ne      | celé číslo, ticky, 1 nebo více | `60`    | Jak dlouho `overlay` zůstává na obrazovce                                                                                                                                                                                                                                                                                                                                                                   |

Textura `overlay` se vykresluje na klientovi, takže balíček, který ji chce na straně serveru, potřebuje, aby ji měl klient jako soubor.

### Úkoly

*varianty entit*

| Klíč    | Povinné | Hodnota | Výchozí | Co dělá                                                                                                                                         |
| ------- | ------- | ------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `tasks` | ne      | seznam  | žádný   | Jakýkoli úkol, který hra má, přidaný k variantě podle jména s prioritou dle tvé volby, nebo odebraný z toho, co měla její základna. Seznam níže |

**Jakýkoli úkol, který hra má.** Klíče výše jsou vlastní chování RDPL. `tasks` sahá za ně ke každému úkolu, který samotná vanilla používá, na jakémkoli základu: položka je objekt, který uvádí `task` a jeho `priority`, plus cokoli, co úkol čte; název za `-` odebere všechny úkoly daného druhu, které základ měl. Priority běží od 0 první a vanilla si drží své mezi 1 a 8, takže úkol s prioritou 0 přebije vše, co základ dělá, a úkol s prioritou 9 běží jen tehdy, když nic jiného nechce.

```json
{
  "entity": "minecraft:cow",
  "tasks": [
    "-wander",
    { "task": "avoidEntity", "priority": 3, "entity": "minecraft:player", "distance": 8, "speed": 1.0, "nearSpeed": 1.4 },
    { "task": "watchClosest", "priority": 6, "entity": "minecraft:wolf", "distance": 12 },
    { "task": "wanderAvoidWater", "priority": 7, "speed": 0.8 },
    { "task": "wander", "priority": 8, "speed": 1.0, "chance": 120 },
    { "task": "follow", "priority": 5, "speed": 1.0, "near": 3, "distance": 10 },
    { "task": "leapAtTarget", "priority": 1, "leap": 0.5 },
    { "task": "tempt", "priority": 4, "items": ["minecraft:wheat"], "speed": 1.2, "scared": false },
    { "task": "attackMelee", "priority": 2, "speed": 1.2, "memory": true },
    { "task": "openDoor", "priority": 6, "close": true },
    { "task": "moveThroughVillage", "priority": 5, "speed": 1.0, "nocturnal": true },
    { "task": "nearestAttackableTarget", "priority": 2, "entity": "minecraft:zombie", "sight": true, "nearby": false },
    { "task": "hurtByTarget", "priority": 1, "help": true }
  ]
}
```

Seznam se uplatní poté, co `hostile`, `passive` a výše uvedená chování odvedly svou práci, takže má poslední slovo. Úkoly, které hýbou tělem, se navzájem vylučují: jeden běží, jen když tvorem nehýbe nic, co je před ním v prioritě, a útok, se kterým monstrum přichází, sedí na 2, takže skok nebo útěk u zombie potřebuje prioritu 1, jinak se na něj nikdy nedostane; pavouk a vlk mají z téhož důvodu skok před útokem. Úkol, který základ už provozuje, se přidá podruhé a nenahradí se; nejdřív ten starý zahoď. Některé úkoly dávají smysl jen na základu, který má to, co ovládají: souboj s lukem potřebuje základ, který střílí, sezení potřebuje základ, který lze ochočit, a obchodování potřebuje vesničana. Požádáš-li o některý na základu, který ho nenese, log řekne, jaký základ potřebuje, a varianta se bez něj obejde. Běžné živé bytosti berou úkoly také. Vesničan v této verzi běží na herním mozku, ne na úkolech, takže řádky o vesničanech níže se pod `tasks` odmítnou; každý ukazuje na chování mozku, které dělá tutéž práci (viz Mozky níže).

```json
{
  "entity": "minecraft:witch",
  "tasks": [
    { "task": "attackRanged", "priority": 2, "speed": 1.0, "cooldown": 30, "distance": 12 }
  ]
}
```

| Klíč          | Typ                   | Výchozí               | Co dělá                                                                                                                                                                                                                                                         |
| ------------- | --------------------- | --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `priority`    | int                   | povinné               | Kde leží mezi úkoly základu. Nižší běží první                                                                                                                                                                                                                   |
| `speed`       | číslo                 | obvyklá hodnota úkolu | Jak rychle se pohybuje, když úkol běží, jako násobek rychlosti chůze                                                                                                                                                                                            |
| `nearSpeed`   | číslo                 | `1.2`                 | `avoidEntity`: násobek, jakmile je věc, které se vyhýbá, blízko                                                                                                                                                                                                 |
| `distance`    | číslo, bloky          | obvyklá hodnota úkolu | Jak daleko se dívá, sleduje, střílí nebo se drží stranou                                                                                                                                                                                                        |
| `near`        | číslo, bloky          | obvyklá hodnota úkolu | `follow`, `followOwner`, `followOwnerFlying`: jak blízko se přiblíží, než se zastaví                                                                                                                                                                            |
| `chance`      | číslo                 | obvyklá hodnota úkolu | `wander`: jeden hod za tolik ticků; `wanderAvoidWater`: šance, 0 až 1, že krok toulání po souši ignoruje pravidlo vody a může vybrat místo ve vodě (`0.001`, pokud není nastaveno); `watchClosest`, `watchClosest2`: šance, 0 až 1, že se v každém ticku podívá |
| `leap`        | číslo                 | `0.4`                 | `leapAtTarget`: jak vysoko skok sahá                                                                                                                                                                                                                            |
| `cooldown`    | int, ticky            | `20`                  | `attackRanged`, `attackRangedBow`: ticky mezi výstřely                                                                                                                                                                                                          |
| `entity`      | název entity          | žádný                 | Kterou entitu úkol hledá, obchází, sleduje nebo se s ní páří. `minecraft:player` je rozpoznáno                                                                                                                                                                  |
| `items`       | seznam názvů předmětů | žádný                 | `tempt`: co hráč nabízí                                                                                                                                                                                                                                         |
| `sight`       | boolean               | `true`                | `true`: `nearestAttackableTarget`, `targetNonTamed`: jen to, co vidí. `false`: vybírá i cíle, které nevidí                                                                                                                                                      |
| `nearby`      | boolean               | `false`               | `nearestAttackableTarget`: `true`: jen to, co je v jeho vlastním dosahu sledování. `false`: dosah sledování výběr neomezuje                                                                                                                                     |
| `help`        | boolean               | `false`               | `true`: `hurtByTarget`: přidají se ostatní jeho druhu poblíž. `false`: nikdo se nepřidá                                                                                                                                                                         |
| `memory`      | boolean               | `false`               | `true`: `attackMelee`, `zombieAttack`: pokračuje za cílem, který ztratil z dohledu. `false`: cíl, který ztratí z dohledu, pustí                                                                                                                                 |
| `close`       | boolean               | `false`               | `true`: `openDoor`: zavře za sebou dveře. `false`: nechá dveře otevřené                                                                                                                                                                                         |
| `nocturnal`   | boolean               | `false`               | `true`: `moveThroughVillage`: jen v noci. `false`: kdykoli                                                                                                                                                                                                      |
| `scared`      | boolean               | `false`               | `true`: `tempt`: hráč, který se hýbe příliš rychle, kouzlo přeruší. `false`: nepřeruší                                                                                                                                                                          |
| `shoots`      | objekt                | žádný                 | Výstřel, který `attackRanged` vystřelí. Bez klíče `attackRanged` střílí to, co střílí jeho základ; s klíčem a bez úkolu `attackRanged` to log řekne a nic nevystřelí                                                                                            |
| `chargeTicks` | int, ticky            | `0`                   | Ticky, po které stojí a nabíjí před každým výstřelem, s `particles` u očí. `0`: střílí hned                                                                                                                                                                     |

Sloupec `List` říká, kde úkol žije. `tasks` je to, co tvor dělá; `targets` je to, jak si vybírá, po čem jít, a cílový úkol bez odpovídajícího útoku sám o sobě nedělá nic. `refused` označuje úkol, který `tasks` na této verzi nebere.

| Úkol                      | Potřebuje                  | List      | Čte                                        | Co dělá                                                                                                                         |
| ------------------------- | -------------------------- | --------- | ------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------- |
| `attackMelee`             | chodící tvor               | `tasks`   | `speed`, `memory`                          | Dojde ke svému cíli a udeří ho                                                                                                  |
| `attackRanged`            | základ, který střílí       | `tasks`   | `speed`, `cooldown`, `distance`            | Udržuje odstup a střílí to, co střílí jeho základ                                                                               |
| `attackRangedBow`         | monstrum, které střílí     | `tasks`   | `speed`, `cooldown`, `distance`            | Lukostřelecký souboj kostlivce: uskakuje do stran, natahuje a pouští šíp                                                        |
| `avoidEntity`             | chodící tvor               | `tasks`   | `entity`, `distance`, `speed`, `nearSpeed` | Uteče před jmenovanou entitou, když se přiblíží na `distance`                                                                   |
| `beg`                     | vlk                        | `tasks`   | `distance`                                 | Žebrá u hráče, který drží jídlo                                                                                                 |
| `breakDoor`               | jakýkoli základ            | `tasks`   |                                            | Rozbíjí dřevěné dveře na své cestě, na těžké obtížnosti                                                                         |
| `breathAir`               | tvor hledající cestu       | `tasks`   |                                            | Hledá vzduch, když mu dochází dech                                                                                              |
| `climbOnPowderedSnow`     | jakýkoli základ            | `tasks`   |                                            | Vyleze na práškový sníh, místo aby se do něj propadl                                                                            |
| `creeperSwell`            | creeper                    | `tasks`   |                                            | Zasyčí a vybuchne vedle svého cíle                                                                                              |
| `defendVillage`           | železný golem              | `targets` |                                            | Jde po tom, kdo napadl vesničana                                                                                                |
| `eatGrass`                | jakýkoli základ            | `tasks`   |                                            | Jí trávu, jako ovce                                                                                                             |
| `findEntityNearest`       | jakýkoli základ            | `targets` | `entity`                                   | Cílí na nejbližší jmenovanou entitu, jako slizy nebo ghasti                                                                     |
| `findEntityNearestPlayer` | jakýkoli základ            | `targets` |                                            | Cílí na nejbližšího hráče, do kterého dosáhne                                                                                   |
| `fleeSun`                 | chodící tvor               | `tasks`   | `speed`                                    | Hledá stín, když na něj svítí slunce                                                                                            |
| `follow`                  | jakýkoli základ            | `tasks`   | `speed`, `near`, `distance`                | Následuje ostatní svého druhu                                                                                                   |
| `followBoat`              | tvor hledající cestu       | `tasks`   |                                            | Následuje loď, která pluje poblíž                                                                                               |
| `followOwner`             | ochočitelný základ         | `tasks`   | `speed`, `near`, `distance`                | Následuje svého majitele a když zaostane daleko, teleportuje se za ním                                                          |
| `followOwnerFlying`       | ochočitelný základ         | `tasks`   | `speed`, `near`, `distance`                | Totéž, ale létá                                                                                                                 |
| `followParent`            | zvíře                      | `tasks`   | `speed`                                    | Mládě se drží blízko dospělého svého druhu                                                                                      |
| `harvestFarmland`         | vesničana                  | refused   |                                            | Vesničané se řídí mozkem: použij chování mozku `harvestFarmland`, aktivita `work`, jen farmáři                                  |
| `hurtByTarget`            | chodící tvor               | `targets` | `help`                                     | Brání se tomu, co ho zasáhlo                                                                                                    |
| `landOnOwnersShoulder`    | papoušek                   | `tasks`   |                                            | Sedí na rameni svého majitele                                                                                                   |
| `leapAtTarget`            | jakýkoli základ            | `tasks`   | `leap`                                     | Skočí na svůj cíl zblízka                                                                                                       |
| `llamaFollowCaravan`      | lama                       | `tasks`   | `speed`                                    | Zařadí se za vedenou lamu                                                                                                       |
| `lookAtTradePlayer`       | vesničan                   | `tasks`   |                                            | Otočí se k hráči, se kterým obchoduje                                                                                           |
| `lookAtVillager`          | železný golem              | `tasks`   |                                            | Čas od času vesničanovi nabídne mák a dívá se na něj                                                                            |
| `lookIdle`                | jakýkoli základ            | `tasks`   |                                            | Čas od času se rozhlíží                                                                                                         |
| `mate`                    | zvíře                      | `tasks`   | `speed`, `entity`                          | Páří se, když je zamilované, se svým druhem nebo s pojmenovanou `entity`                                                        |
| `moveBackToVillage`       | jakýkoli základ            | `tasks`   | `speed`                                    | Když zabloudí ze vsi, vrátí se do ní                                                                                            |
| `moveIndoors`             | vesničana                  | refused   |                                            | Vesničané se řídí mozkem: použij chování mozku `setClosestHomeAsWalkTarget` (alias `moveIndoors`)                               |
| `moveThroughVillage`      | chodící tvor               | `tasks`   | `speed`, `nocturnal`                       | Prochází vesnickými cestami od dveří ke dveřím                                                                                  |
| `moveTowardsRestriction`  | chodící tvor               | `tasks`   | `speed`                                    | Když zabloudí, vrací se k místu svého domova                                                                                    |
| `moveTowardsTarget`       | chodící tvor               | `tasks`   | `speed`, `distance`                        | Přibližuje se k cíli, který je daleko                                                                                           |
| `nearestAttackableTarget` | chodící tvor               | `targets` | `entity`, `sight`, `nearby`                | Cílí na nejbližší jmenovanou entitu                                                                                             |
| `ocelotAttack`            | jakýkoli základ            | `tasks`   |                                            | Kočičí číhání a skok                                                                                                            |
| `ocelotSit`               | kočka                      | `tasks`   | `speed`                                    | Sedí na truhlách, postelích a rozsvícených pecích. Ochočení ocelotové se stali kočkami, takže tento úkol potřebuje základ kočky |
| `openDoor`                | jakýkoli základ            | `tasks`   | `close`                                    | Otevírá dřevěné dveře, kterými projde                                                                                           |
| `ownerHurtByTarget`       | ochočitelný základ         | `targets` |                                            | Jde po tom, co zasáhlo jeho majitele                                                                                            |
| `ownerHurtTarget`         | ochočitelný základ         | `targets` |                                            | Jde po tom, koho zasáhl jeho majitel                                                                                            |
| `panic`                   | chodící tvor               | `tasks`   | `speed`                                    | Uteče, když je zraněn nebo hoří                                                                                                 |
| `play`                    | vesničana                  | refused   |                                            | Vesničané se řídí mozkem: použij chování mozku `playTagWithOtherKids` (alias `play`)                                            |
| `randomSwimming`          | jakýkoli základ            | `tasks`   | `speed`, `chance`                          | Plave na náhodné místo ve vodě; `chance` je interval                                                                            |
| `removeBlock`             | jakýkoli základ            | `tasks`   | `speed`, `distance`                        | Rozbíjí blízká želví vejce; `distance` je svislý rozsah hledání                                                                 |
| `resetUniversalAnger`     | neutrální mob              | `targets` | `help`                                     | Cílí na to, co ho rozzuřilo; `help` upozorní ostatní stejného druhu                                                             |
| `restrictSun`             | chodící tvor               | `tasks`   |                                            | Ve dne se drží ve stínu                                                                                                         |
| `runAroundLikeCrazy`      | kůň, osel, mezek nebo lama | `tasks`   | `speed`                                    | Shodí jezdce, kterému ještě nevěří                                                                                              |
| `sit`                     | ochočitelný základ         | `tasks`   |                                            | Sedne, když dostane pokyn                                                                                                       |
| `skeletonRiders`          | kostlivý kůň               | `tasks`   |                                            | Přivolá kostlivé jezdce, když se přiblíží hráč; je to past-kůň                                                                  |
| `strollThroughVillage`    | jakýkoli základ            | `tasks`   | `speed`                                    | Prochází se po vesnických cestách                                                                                               |
| `swimming`                | jakýkoli základ            | `tasks`   |                                            | Drží hlavu nad vodou                                                                                                            |
| `targetNonTamed`          | ochočitelný základ         | `targets` | `entity`, `sight`                          | Cílí na jmenovanou entitu, dokud není ochočena                                                                                  |
| `tempt`                   | chodící tvor               | `tasks`   | `items`, `speed`, `scared`                 | Následuje hráče, který nabízí jeden z `items`                                                                                   |
| `tradePlayer`             | vesničan                   | `tasks`   |                                            | Při obchodování stojí na místě                                                                                                  |
| `tryFindWater`            | tvor hledající cestu       | `tasks`   |                                            | Hledá vodu, do které se vrátí                                                                                                   |
| `useItem`                 | jakýkoli základ            | `tasks`   | `items`, `nocturnal`                       | Použije první z `items`, v noci, když je `nocturnal` true, jinak ve dne                                                         |
| `villagerInteract`        | vesničana                  | refused   |                                            | Vesničané se řídí mozkem: použij chování mozku `tradeWithVillager` (alias `villagerInteract`)                                   |
| `villagerMate`            | vesničana                  | refused   |                                            | Vesničané se řídí mozkem: použij chování mozku `villagerMakeLove` (alias `villagerMate`)                                        |
| `wander`                  | chodící tvor               | `tasks`   | `speed`, `chance`                          | Toulá se kolem                                                                                                                  |
| `wanderAvoidWater`        | chodící tvor               | `tasks`   | `speed`, `chance`                          | Toulá se a drží se mimo vodu                                                                                                    |
| `wanderAvoidWaterFlying`  | chodící tvor               | `tasks`   | `speed`                                    | Toulá se vzduchem a usedá na stromy                                                                                             |
| `watchClosest`            | jakýkoli základ            | `tasks`   | `entity`, `distance`, `chance`             | Dívá se na nejbližší jmenovanou entitu, nebo na hráče, když žádná není pojmenována                                              |
| `watchClosest2`           | jakýkoli základ            | `tasks`   | `entity`, `distance`, `chance`             | Totéž, udržované, zatímco běží jiný úkol                                                                                        |
| `zombieAttack`            | zombie                     | `tasks`   | `speed`, `memory`                          | Útok zombie se zdviženýma rukama                                                                                                |

### Mozky

*varianty entit*

Vesničané, piglini, axolotlové, žáby a několik dalších mobů se řídí herním mozkem místo cílů. Klíč `brain` postaví mozek pro nový typ nebo upraví mozek, který mob už má, ve variantě nebo v přepsání entity. Příklad:

```json
{
  "entity": "minecraft:villager",
  "brain": {
    "memories": ["minecraft:mobs"],
    "sensors": ["minecraft:nearest_living_entities"],
    "activities": {
      "work": [
        "-harvestFarmland",
        { "task": "randomStroll", "priority": 5, "speed": 0.6 }
      ],
      "idle": [
        "-*",
        { "task": "setEntityLookTarget", "priority": 2, "entity": "minecraft:player", "distance": 6 },
        { "task": "villageBoundRandomStroll", "priority": 4, "speed": 0.5 }
      ]
    }
  }
}
```

Nový typ, který se řídí mozkem, nastaví `ai`:

```json
{
  "kind": "mob", "ai": "brain", "hostile": true,
  "brain": {
    "sensors": ["minecraft:nearest_living_entities"],
    "activities": {
      "core": [
        { "task": "swim", "priority": 0 },
        { "task": "lookAtTargetSink", "priority": 1 },
        { "task": "moveToTargetSink", "priority": 2 }
      ],
      "idle": [
        { "task": "startAttacking", "priority": 0 },
        { "task": "randomStroll", "priority": 1, "speed": 0.8 }
      ],
      "fight": [
        { "task": "stopAttackingIfTargetInvalid", "priority": 0 },
        { "task": "setWalkTargetFromAttackTargetIfTargetOutOfReach", "priority": 1, "speed": 1.2 },
        { "task": "meleeAttack", "priority": 2, "cooldown": 20 }
      ]
    }
  }
}
```

| Klíč                          | Kde                            | Hodnota              | Co dělá                                                                                                                                        |
| ----------------------------- | ------------------------------ | -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `ai`                          | typ entity                     | `tasks` nebo `brain` | Jakou AI se nový typ řídí. Výchozí je `tasks`                                                                                                  |
| `brain`                       | typ entity, varianta, přepsání | objekt               | Mozek, který se postaví pro nový typ, nebo který se upraví u moba, jenž ho už má. Přepsání bere objekt tak, jak je, bez obalu `add` a `remove` |
| `brain.memories`              | totéž                          | seznam id pamětí     | Paměti, které mozek drží, přidané k těm, které potřebují jeho chování a senzory                                                                |
| `brain.sensors`               | totéž                          | seznam id senzorů    | Senzory, které každý tick plní paměti                                                                                                          |
| `brain.activities`            | totéž                          | objekt seznamů       | Id aktivity a chování, která provozuje. Každá položka má tvar položky úkolu. U existujícího moba `"-name"` a `"-*"` odebírají (viz níže)       |
| `brain.activities.<a>[].task` | totéž                          | název chování        | Název z tabulky chování níže                                                                                                                   |
| `brain.activities.<a>[].runs` | totéž                          | název skriptu        | S `"task": "script"`: rezervováno. Na této verzi se odmítne, protože pro to zatím není API enginu; log uvede rezervovaný název a jeho `runs`   |

Id a názvy bez jmenného prostoru se berou jako `minecraft:`. Položka přijímá klíče položky úkolu: `task` a `priority`, obojí povinné, a dále `speed`, `distance`, `near`, `chance`, `cooldown`, `entity` a `items`, plus `runs`. Každé chování čte jen některé z nich, jak ukazuje tabulka níže; ostatní se ignorují. Název, který v tabulce není, je chyba a položka se zahodí.

**Paměti a senzory.** Id paměti je id registru a několik se liší od toho, co naznačují herní názvy: paměť nejbližších živých entit je `minecraft:mobs` a ta, která drží jen ty, které vidí, je `minecraft:visible_mobs`. Sloupec Paměti níže používá tatáž id bez `minecraft:`. Chování, které potřebuje paměť, kterou žádný senzor neplní, nedělá nic, takže uveď senzor, který ji plní. Paměť, kterou čte chování v seznamech, se přidá sama.

**Nový typ.** Celý mozek se skládá ze seznamů. `core` je základní aktivita a `idle` výchozí. Při každém výběru aktivity se vezme první z nich, která může běžet: `fight`, dokud je zapamatován cíl útoku, pak `rest` v noci, pak `idle`. Nový typ bere jen `core`, `idle`, `fight` a `rest`; jakákoli jiná aktivita je chyba. Typ bez klíče `ai` zůstává na `tasks` a `brain` na něm se ignoruje.

**Varianta nebo přepsání.** Aktivita může být jakékoli zaregistrované id aktivity: `work`, `play`, `meet`, `panic`, `rest` a tak dále. Nemá-li mozek moba pro aktivitu žádné požadavky, RDPL ji přidá s varováním, protože do ní mob nikdy nevstoupí. RDPL upravuje živý mozek na místě a nikdy ho nestaví znovu. Své úpravy použije znovu pokaždé, když hra mozek nahradí: při načtení moba, když vyroste nebo změní povolání.

**Odebírání.** `"-name"` odebere to, co RDPL sám přidal pod tímto jménem, a hlavní chování hry té třídy. K chování vnořenému do skupiny, kterou hra u většiny vesničanů používá, se dostaneš jen přes `"-*"`: ten aktivitu vyčistí a potom se přidají položky uvedené spolu s ním. Odebrání, které nic nenajde, zapíše do logu varování.

**Cíle u moba s mozkem.** Cíl pod `tasks` u moba s mozkem stále běží, s varováním jednou pro každý typ moba a úkol. Cíl, který jen skáče, dívá se nebo nastavuje cíl, funguje. Cíl, který moba pohybuje, koliduje s vlastní chůzí mozku, takže místo něj použij chování z tabulky.

| Chování                                           | Vyžaduje                | Čte                                                              | Paměti                                                                                             | Co dělá                                                                                                                                                                               |
| ------------------------------------------------- | ----------------------- | ---------------------------------------------------------------- | -------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swim`                                            | libovolného moba        | `chance` (`0.8`)                                                 |                                                                                                    | Ve vodě nebo lávě každý tick skočí s touto pravděpodobností                                                                                                                           |
| `lookAtTargetSink`                                | libovolného moba        |                                                                  | `look_target`                                                                                      | Otočí hlavu k cíli pohledu na 45 až 90 ticků a cíl zahodí, jakmile ho už nevidí                                                                                                       |
| `moveToTargetSink`                                | libovolného moba        |                                                                  | `walk_target`, `cant_reach_walk_target_since`, `path`                                              | Najde cestu k cíli chůze a jde po ní; cíl, na který nedosáhne, vzdá. Bez něj v mozku nic jiného mobem nepohybuje                                                                      |
| `interactWithDoor`                                | libovolného moba        |                                                                  | `path`, `doors_to_close`, `mobs`                                                                   | Při chůzi po cestě otevře dveře na ní a po průchodu je zase zavře                                                                                                                     |
| `wakeUp`                                          | libovolného moba        |                                                                  |                                                                                                    | Vyprostí spícího moba z postele, když jeho mozek není v aktivitě odpočinku                                                                                                            |
| `updateActivityFromSchedule`                      | libovolného moba        |                                                                  |                                                                                                    | Přepne aktivitu podle rozvrhu moba pro denní dobu                                                                                                                                     |
| `animalPanic`                                     | tvora chodícího po zemi | `speed` (`2.0`)                                                  | `is_panicking`, `hurt_by`, `walk_target`                                                           | Běží 100 až 120 ticků po zranění, které způsobí paniku, nebo když hoří, a míří k vodě, pokud nějakou najde                                                                            |
| `stopBeingAngryIfTargetDead`                      | libovolného moba        |                                                                  | `angry_at`                                                                                         | Hned zapomene na toho, na koho byl naštvaný, jakmile je mrtvý (mrtvého hráče jen tehdy, když je zapnuté herní pravidlo odpuštění mrtvých hráčů)                                       |
| `randomStroll`                                    | tvora chodícího po zemi | `speed` (`1.0`)                                                  | `walk_target`                                                                                      | Bez cíle chůze se toulá k náhodnému místu až 10 bloků do šířky a 7 nahoru nebo dolů                                                                                                   |
| `flyingRandomStroll`                              | tvora chodícího po zemi | `speed` (`1.0`)                                                  | `walk_target`                                                                                      | Bez cíle chůze se toulá k náhodnému místu před sebou ve vzduchu nebo ve vodě, až 10 bloků do šířky a 7 nahoru nebo dolů                                                               |
| `randomSwim`                                      | tvora chodícího po zemi | `speed` (`1.0`)                                                  | `walk_target`                                                                                      | Plave k náhodnému místu, jen když je ve vodě                                                                                                                                          |
| `villageBoundRandomStroll`                        | tvora chodícího po zemi | `speed` (`0.5`)                                                  | `walk_target`                                                                                      | Toulá se až 10 bloků do šířky a 7 nahoru nebo dolů; mimo vesnici se kloní k nejbližší                                                                                                 |
| `insideBrownianWalk`                              | tvora chodícího po zemi | `speed` (`0.5`)                                                  | `walk_target`                                                                                      | Přesouvá se na sousední blok, dokud nevidí oblohu                                                                                                                                     |
| `tryFindWater`                                    | tvora chodícího po zemi | `distance` (`8`), `speed` (`1.0`)                                | `attack_target`, `walk_target`, `look_target`                                                      | Když je mimo vodu bez cíle útoku nebo chůze, jde k vodě do `distance`, jako to dělá axolotl                                                                                           |
| `moveToSkySeeingSpot`                             | tvora chodícího po zemi | `speed` (`0.5`)                                                  | `walk_target`                                                                                      | Dokud nevidí oblohu, jde na náhodné místo do 10 bloků, které ji vidí                                                                                                                  |
| `setEntityLookTarget`                             | libovolného moba        | `entity` (hráč), `distance` (`8`)                                | `look_target`, `visible_mobs`                                                                      | Dívá se na nejbližší viditelnou entitu tohoto typu do `distance`                                                                                                                      |
| `setWalkTargetFromLookTarget`                     | libovolného moba        | `speed` (`0.5`), `near` (`2`)                                    | `walk_target`, `look_target`                                                                       | Jde k tomu, na co se dívá, až na vzdálenost `near`                                                                                                                                    |
| `doNothing`                                       | libovolného moba        |                                                                  |                                                                                                    | Nedělá nic 30 až 60 ticků                                                                                                                                                             |
| `jumpOnBed`                                       | libovolného moba        | `speed` (`0.5`)                                                  | `nearest_bed`, `walk_target`                                                                       | Dítě dojde k nejbližší posteli a skočí na ni 3 až 6krát                                                                                                                               |
| `babyFollowAdult`                                 | moba, který dospívá     | `speed` (`1.25`)                                                 | `nearest_visible_adult`, `look_target`, `walk_target`                                              | Dítě více než 5 bloků od nejbližšího viditelného dospělého, a do 17 bloků od něj, dojde k němu                                                                                        |
| `animalMakeLove`                                  | zvíře                   | `entity` (vlastní typ), `speed` (`1.0`)                          | `breed_target`, `visible_mobs`, `walk_target`, `look_target`, `is_panicking`                       | Když je zamilované a partner jeho typu také, dojde k němu a o 60 až 110 ticků později se rozmnoží                                                                                     |
| `goToWantedItem`                                  | libovolného moba        | `speed` (`1.0`), `distance` (`9`)                                | `look_target`, `walk_target`, `nearest_visible_wanted_item`, `item_pickup_cooldown_ticks`          | Jde k žádanému předmětu na zemi, který vidí do `distance`                                                                                                                             |
| `startAttacking`                                  | libovolného moba        | `entity` (hráči)                                                 | `attack_target`, `cant_reach_walk_target_since`, `visible_mobs`                                    | Bez cíle útoku vybere jako cíl útoku nejbližší viditelnou entitu tohoto druhu, na kterou může zaútočit                                                                                |
| `stopAttackingIfTargetInvalid`                    | libovolného moba        |                                                                  | `attack_target`, `cant_reach_walk_target_since`                                                    | Zahodí cíl, který je mrtvý, v jiné dimenzi, už není napadnutelný, nebo je nedosažitelný déle než 200 ticků                                                                            |
| `setWalkTargetFromAttackTargetIfTargetOutOfReach` | libovolného moba        | `speed` (`1.0`)                                                  | `walk_target`, `look_target`, `attack_target`, `visible_mobs`                                      | Dívá se na cíl útoku a jde k němu; cíl chůze smaže, jakmile je cíl vidět a v dosahu útoku                                                                                             |
| `meleeAttack`                                     | libovolného moba        | `cooldown` (`20`)                                                | `look_target`, `attack_target`, `attack_cooling_down`, `visible_mobs`                              | Udeří viditelný cíl útoku na blízko, pokud nedrží použitelný luk nebo kuš; pak čeká `cooldown` ticků                                                                                  |
| `backUpIfTooClose`                                | libovolného moba        | `distance` (`5`), `speed` (`0.75`)                               | `walk_target`, `look_target`, `attack_target`, `visible_mobs`                                      | Bez cíle chůze couvá, když je viditelný cíl útoku blíž než `distance`                                                                                                                 |
| `sleepInBed`                                      | libovolného moba        |                                                                  | `home`, `last_woken`, `doors_to_close`, `mobs`                                                     | Spí v posteli, kterou jmenuje jeho paměť `home`, jakmile je do 2 bloků od ní a postel je volná; nedojde tam a drží se, dokud je mob v aktivitě odpočinku                              |
| `setClosestHomeAsWalkTarget`                      | tvora chodícího po zemi | `speed` (`0.5`)                                                  | `walk_target`, `home`                                                                              | Bez cíle chůze a bez paměti `home` jde k nejbližšímu domovskému bodu zájmu do 48 bloků. Alias `moveIndoors`                                                                           |
| `locateHidingPlace`                               | libovolného moba        | `distance` (`24`), `speed` (`0.7`), `near` (`1`)                 | `walk_target`, `home`, `hiding_place`, `path`, `look_target`, `breed_target`, `interaction_target` | Vybere domovský bod poblíž nebo do `distance`, nebo svůj `home`, jako úkryt a jde tam; zahodí svou cestu a ostatní cíle                                                               |
| `interactWith`                                    | libovolného moba        | `entity` (hráč), `distance` (`8`), `speed` (`0.5`), `near` (`2`) | `interaction_target`, `visible_mobs`, `look_target`, `walk_target`                                 | Bez cíle chůze udělá z nejbližší viditelné entity tohoto typu do `distance` cíl interakce, dívá se na ni a jde k ní až na vzdálenost `near`                                           |
| `setLookAndInteract`                              | libovolného moba        | `entity` (hráč), `distance` (`4`)                                | `look_target`, `interaction_target`, `visible_mobs`                                                | Dívá se na entitu tohoto typu do `distance` a udělá z ní cíl interakce                                                                                                                |
| `harvestFarmland`                                 | vesničana               |                                                                  | `look_target`, `walk_target`, `secondary_job_site`                                                 | Farmář, když je dovoleno ničení od moba, rozbije zralou plodinu do jednoho bloku a zasadí semínka na holé pole. Aktivita `work`, jen farmáři                                          |
| `useBonemeal`                                     | vesničana               |                                                                  | `look_target`, `walk_target`                                                                       | Má-li kostní moučku ve výbavě, použije ji na nezralou plodinu do jednoho bloku                                                                                                        |
| `showTradesToPlayer`                              | vesničana               |                                                                  | `interaction_target`, `look_target`                                                                | Dospělý drží nahoru to, co prodává, a je přitom otočen k hráči, který je jeho cílem interakce                                                                                         |
| `playTagWithOtherKids`                            | tvora chodícího po zemi |                                                                  | `visible_villager_babies`, `walk_target`, `look_target`, `interaction_target`                      | Bez cíle chůze dítě honí jiné viditelné vesnické dítě, nebo utíká před tím, které ho honí, uvnitř vesnice. Alias `play`                                                               |
| `tradeWithVillager`                               | vesničana               |                                                                  | `interaction_target`, `visible_mobs`                                                               | Je otočen k jinému vesničanovi, který je jeho cílem interakce, sdílí s ním drby a hodí mu nadbytečné jídlo, pšenici nebo předměty, které jeho povolání žádá. Alias `villagerInteract` |
| `villagerMakeLove`                                | vesničana               |                                                                  | `breed_target`, `visible_mobs`, `home`                                                             | Dívá se na svůj cíl rozmnožování asi 275 až 325 ticků, pak má dítě, pokud může obsadit volnou postel. Alias `villagerMate`                                                            |
| `script`                                          | libovolného moba        | `runs`                                                           |                                                                                                    | Rezervováno. Na této verzi se odmítne: log uvede rezervovaný název a jeho `runs` a položka se zahodí                                                                                  |

Chování uvedené u moba, který neodpovídá sloupci Vyžaduje, se přeskočí a log zapíše chybu ve tvaru "asks for the behavior X, which needs a villager; minecraft:cow is not one". Zbytek aktivity se použije dál.

### Spawnování a mizení

*varianty entit*

| Klíč                | Povinné | Hodnota              | Výchozí    | Co dělá                                                                                                                                                                                                                                                                                                              |
| ------------------- | ------- | -------------------- | ---------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `despawns`          | ne      | boolean              | `true`     | `true`: zmizí, jak by normálně zmizel. `false`: zůstane, i když by jinak byl odstraněn                                                                                                                                                                                                                               |
| `despawnAfter`      | ne      | int, sekundy         | žádný      | Tiše zmizí, jakmile je tak dlouho ve světě, bez ohledu na to, jak daleko je kdokoli                                                                                                                                                                                                                                  |
| `leash`             | ne      | `drop` nebo `delete` | `drop`     | Co se stane s vodítkem na tvorovi, kterého `despawnAfter` odebere. `drop`: vodítko vypadne jako předmět. `delete`: vodítko zmizí spolu s ním, bez předmětu                                                                                                                                                           |
| `persistent`        | ne      | boolean              | `false`    | `true`: nikdy nezmizí. `false`: zmizí obvyklým způsobem                                                                                                                                                                                                                                                              |
| `ignoresSpawnRules` | ne      | boolean              | `false`    | `true`: vznikne, kam je umístěn, bez ohledu na zděděná pravidla. `false`: drží se zděděných pravidel                                                                                                                                                                                                                 |
| `spawns`            | ne      | seznam objektů       | žádný      | `creatureType`, `weight`, `min` a `max`, stejný tvar, jaký používá biom; `weight` je výchozí 8, `min` 1 a `max` 4. `creatureType` je jeden z [typů tvorů](11-reference.md#seznamy-hodnot), při vynechání `creature`, a určuje seznam spawnu, do kterého položka patří; položka s typem, který hra nezná, nepřidá nic |
| `biomes`            | ne      | seznam názvů biomů   | každý biom | Kam se tyto spawny přidají, podle id biomu nebo podle názvu, pod kterým ho 1.12.2 ukazovala u vanilla biomu, například `Extreme Hills`. Bez tohoto i bez `biomeTypes` je dostanou všechny biomy, včetně Netheru a Endu, a biom, na který sedí oba seznamy, dostane každý spawn jen jednou                            |
| `biomeTypes`        | ne      | seznam typů biomů    | žádný      | Totéž, podle slova typu                                                                                                                                                                                                                                                                                              |

**Tvor s omezenou dobou pobytu.** `despawnAfter` počítá v sekundách od chvíle, kdy tvor poprvé vstoupí do světa, a když čas vyprší, tiše ho odstraní: bez smrti, bez dropů, bez zvuku, přesně jako by odešel pryč a byl uklizen. Hodiny jsou zapsané přímo v tvorovi, takže běží i přes uložení a načtení a nezačínají znovu pokaždé, když se chunk vrátí.

Je to samostatná věc, ne pobídka k pravidlům, kterými řídí `despawns` a `persistent`. Ty dvě rozhodují, zda hra smí tvora odstranit za to, že je daleko od kohokoli; tohle je slib, že odejde v určený čas bez ohledu na cokoli. Tvor může být `persistent` a přesto mít omezenou dobu pobytu, což je přesně to, co chcete u něčeho přivolaného na souboj nebo na událost, která by neměla přežít svůj konec.

Hodiny běží na čase světa, takže se zastaví, když nikdo nehraje, a nepočítají minuty, které chunk strávil vyložený.

### Podmínky spawnu

*varianty entit*

```json
{
  "dimensions": ["minecraft:the_nether"],
  "structures": ["minecraft:fortress"],
  "radius": 32,
  "timeFrom": 13000,
  "timeTo": 23000,
  "dayAtLeast": 3,
  "advancement": "minecraft:story/mine_stone",
  "team": "miners",
  "objective": "kills",
  "scoreAtLeast": 5
}
```

| Klíč                        | Povinné | Hodnota              | Výchozí       | Co dělá                                                                                                                                                                                                                                                                                                                       |
| --------------------------- | ------- | -------------------- | ------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimensions`                | ne      | seznam id dimenzí    | každá dimenze | Dimenze, ve kterých se smí samo spawnovat, například `minecraft:the_nether`; id bez namespace se čte jako `minecraft:`                                                                                                                                                                                                        |
| `structures`                | ne      | seznam               | žádný         | Kde se smí samo spawnovat: id struktur, například `minecraft:fortress`, nebo `#tag` pro tag struktury, například `#minecraft:village`, který platí, dokud je bod spawnu uvnitř některého jejího kusu; nebo název struktury, kterou balík umisťuje přes `structures`, a ta platí v okruhu `radius` od místa, kde byla umístěna |
| `radius`                    | ne      | int                  | `32`          | Jak blízko se počítá jako uvnitř vlastní struktury balíku                                                                                                                                                                                                                                                                     |
| `timeFrom`, `timeTo`        | ne      | int, ticky           | žádný         | Okno denních hodin, ve kterém se smí spawnovat; smí přesáhnout půlnoc, například `13000` až `1000`. Potřeba jsou obě hodnoty                                                                                                                                                                                                  |
| `dayAtLeast`                | ne      | int                  | žádný         | Číslo dne, od kterého se smí spawnovat                                                                                                                                                                                                                                                                                        |
| `moonPhases`                | ne      | seznam int, 0 až 7   | žádný         | Spawnuje se jen v těchto fázích měsíce, čtených podle času světa. `0` je úplněk a `4` nov, jak ho vrací `rdpl.level.getMoonPhase()`                                                                                                                                                                                           |
| `advancement`               | ne      | `namespace:path`     | žádný         | Spawnuje se jen tehdy, když má hráč do 128 bloků tento postup                                                                                                                                                                                                                                                                 |
| `notTeam`                   | ne      | text nebo seznam     | žádný         | Spawnuje se jen tehdy, když hráč není v žádném z těchto týmů scoreboardu                                                                                                                                                                                                                                                      |
| `anyTeam`                   | ne      | boolean              | `false`       | `true`: spawnuje se jen tehdy, když je hráč v nějakém týmu scoreboardu                                                                                                                                                                                                                                                        |
| `team`                      | ne      | text                 | žádný         | Spawnuje se jen tehdy, když je hráč do 128 bloků v tomto týmu scoreboardu                                                                                                                                                                                                                                                     |
| `scoreOf`                   | ne      | `player` nebo `team` | `player`      | Čí řádek čte `objective`: hráčův vlastní, nebo řádek hráčova týmu                                                                                                                                                                                                                                                             |
| `objective`, `scoreAtLeast` | ne      | text, int            | žádný         | Spawnuje se jen tehdy, když má hráč do 128 bloků v cíli alespoň toto skóre. Potřeba jsou obě hodnoty                                                                                                                                                                                                                          |

Varianta, která nenastavuje žádnou z těchto podmínek, spawnuje jako dřív, a varianta, která nastavuje několik, spawnuje jen tam a tehdy, kdy všechny platí. Drží zpět přirozené spawny, včetně těch, které chunk vytvoří při generování; vejce, `/summon`, spawner a `becomes` zpět nedrží. `advancement`, `team`, `objective` a `scoreAtLeast` se posuzují společně pro každého hráče do 128 bloků od bodu spawnu, diváci se nepočítají, takže jeden hráč musí splnit všechny; a když nikdo není tak blízko, varianta, která nastavuje kteroukoli z nich, nespawnuje.

### Zámky spawnu

*varianty entit*

`<namespace>/spawn_locks/*.json`

Název souboru si volíte sami, čte se jen složka a více souborů se skládá. Drží zpět přirozené spawny jmenovaných mobů, dokud neplatí stejný druh podmínek, jaký používají varianty, takže lze zamknout jakéhokoli moba bez souboru varianty.

```json
{
  "entities": ["minecraft:blaze", "mymod:thing"],
  "dimensions": ["minecraft:the_nether"],
  "structures": ["minecraft:fortress"],
  "radius": 32,
  "timeFrom": 13000,
  "timeTo": 23000,
  "dayAtLeast": 3,
  "objective": "kills",
  "scoreAtLeast": 5,
  "advancement": "minecraft:story/enter_the_nether"
}
```

| Klíč                                                                                                                         | Povinné | Hodnota                      | Výchozí | Co dělá                                                                                                                                                                              |
| ---------------------------------------------------------------------------------------------------------------------------- | ------- | ---------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `entities`                                                                                                                   | ano     | seznam jmen nebo druhů entit | žádný   | Moby, které se drží zpět: id, například `minecraft:blaze`, nebo druh, `#monster`, `#creature`, `#ambient` nebo `#water_creature`. Soubor bez tohoto klíče se přeskočí a log to řekne |
| `dimensions`, `structures`, `radius`, `timeFrom`, `timeTo`, `dayAtLeast`, `advancement`, `team`, `objective`, `scoreAtLeast` | ne      | jako u Spawn conditions      | žádný   | Stejné klíče se stejným významem jako u Spawn conditions. Soubor, který žádný z nich nenastavuje, se přeskočí a log to řekne                                                         |

Mob jmenovaný ve více souborech, nebo i ve variantě, spawnuje jen tam a tehdy, kdy všechny platí. Přirozené spawny a ty, které chunk vytvoří při generování, se drží zpět; vejce, `/summon` a spawner ne.

### Výměny spawnu

*varianty entit*

`<namespace>/spawn_swaps/*.json`

Název souboru si volíte sami, čte se jen složka a více souborů se skládá; rozhoduje první soubor, který na spawn sedí. Přemění přirozený spawn jmenovaných mobů v jiného moba nebo přidá další moby na tom místě. Příklad jsou dva soubory, které dávají pravidla Hell z Wither Skeleton Tweaks: první mění netherové kostlivce a stray na variantu wither kostlivce `mypack:wither_skeleton_bow` se třemi dalšími vedle něj a totéž dělá u 15 % spawnů kostlivců ve tmě v noci kdekoli jinde; druhý přidá tři wither kostlivce ke každému wither kostlivci, který se spawne v Netheru. `mypack/spawn_swaps/skeletons.json`:

```json
{
  "entities": ["minecraft:skeleton", "minecraft:stray"],
  "becomes": [ { "entity": "mypack:wither_skeleton_bow", "weight": 1 } ],
  "biomeTypes": ["NETHER"],
  "blocks": ["minecraft:nether_bricks"],
  "extra": 3,
  "elsewhere": { "chance": 0.15, "lightBelow": 9, "night": true },
  "fromSpawners": false
}
```

`mypack/spawn_swaps/fortress_extras.json`:

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "becomes": ["minecraft:wither_skeleton"],
  "biomeTypes": ["NETHER"],
  "extra": 3
}
```

Soubor s `runs` a bez `becomes` jen spustí funkci, když se entita objeví; funguje to i u věcí, které nejsou moby:

```json
{
  "entities": ["minecraft:eye_of_ender"],
  "runs": "mypack:eye_spawned"
}
```

Soubor se skriptem ho spustí, když se do světa připojí kostlivec, s vlastními argumenty:

```json
{
  "entities": ["minecraft:skeleton"],
  "biomeTypes": ["NETHER"],
  "scriptFile": "scripts/nether_bones.js",
  "args": { "tier": 2 },
  "include": ["scripts/nether_common.js"]
}
```

| Klíč                                                                                                                         | Povinné | Hodnota                                                     | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------------------------------------------------------------------------------------------------------------------- | ------- | ----------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                                                                                                                   | ano     | seznam jmen nebo druhů entit                                | žádný   | Moby, které se nahradí: id, například `minecraft:skeleton`, nebo druh, `#monster`, `#creature`, `#ambient` nebo `#water_creature`. Soubor bez tohoto klíče se přeskočí a log to řekne                                                                                                                                                                                           |
| `becomes`                                                                                                                    | ne      | seznam id nebo `{ "entity": id, "weight": int }`            | žádný   | Co zaujme jeho místo, vybráno podle váhy (váha `1`, když se vynechá); id entit nebo id variant entit. Soubor, který nemá ani tohle, ani `runs`, se přeskočí a log to řekne. Když je volba stejného druhu jako původní mob, zůstane a přidají se jen další kopie                                                                                                                 |
| `biomes`, `biomeTypes`                                                                                                       | ne      | seznamy, jako u varianty entity                             | žádný   | Biomy, kde výměna platí                                                                                                                                                                                                                                                                                                                                                         |
| `blocks`                                                                                                                     | ne      | seznam názvů bloků nebo `{ "block", "properties" }`         | žádný   | Výměna platí, když blok pod místem spawnu sedí, například netherové cihly                                                                                                                                                                                                                                                                                                       |
| `requireAll`                                                                                                                 | ne      | boolean                                                     | `false` | Při `false` stačí kterékoli z `biomes`, `biomeTypes` a `blocks`; při `true` musí sedět každé zadané. Když nejsou zadané žádné z těch tří, výměna platí všude, kde platí její ostatní podmínky                                                                                                                                                                                   |
| `dimensions`, `structures`, `radius`, `timeFrom`, `timeTo`, `dayAtLeast`, `advancement`, `team`, `objective`, `scoreAtLeast` | ne      | jako u Spawn conditions                                     | žádný   | Stejné klíče se stejným významem jako u Spawn conditions; všechny musí platit, i pro `elsewhere`                                                                                                                                                                                                                                                                                |
| `elsewhere`                                                                                                                  | ne      | objekt                                                      | vypnuto | Tam, kde neplatí biomy a bloky výše, se přesto mění, s `chance`                                                                                                                                                                                                                                                                                                                 |
| `elsewhere.chance`                                                                                                           | ne      | float, 0 až 1                                               | `1.0`   | Podíl spawnů, které se tam vymění; `0.15` je zhruba 1 ze 7                                                                                                                                                                                                                                                                                                                      |
| `elsewhere.lightBelow`                                                                                                       | ne      | int, 1 až 16                                                | žádný   | Jen tam, kde je světlo na místě pod touto hodnotou                                                                                                                                                                                                                                                                                                                              |
| `elsewhere.night`                                                                                                            | ne      | boolean                                                     | `false` | `true`: jen během nočního okna, ticky `13000` až `23000` denních hodin. `false`: kdykoli během dne                                                                                                                                                                                                                                                                              |
| `extra`                                                                                                                      | ne      | int, 0 až 16                                                | `0`     | Kolik dalších mobů se přidá na místo; každý se losuje z `becomes` sám za sebe a sám se nikdy nevymění. Počítají se do limitu mobů a ten, který se v prostoru nevejde, se přeskočí                                                                                                                                                                                               |
| `runs`                                                                                                                       | ne      | id funkce                                                   | žádný   | Spustí tuto funkci, když se odpovídající entita připojí ke světu, jako a u dané entity, pro jakýkoli druh entity (včetně `minecraft:eye_of_ender`), jednou na entitu: načtení chunku ji znovu nespustí. Bez `becomes` soubor jen spustí funkci a nic nevymění. Nespustí se u spawnu, který soubor vymění pryč. Id, které žádný balík neposkytuje, se zaloguje a nic se nespustí |
| `fromSpawners`                                                                                                               | ne      | boolean                                                     | `false` | `false`: vymění se přirozené spawny, moby pevnosti a ty, které chunk vytvoří při generování; při `true` i moby ze spawnerů. Vejce, `/summon` a mob umístěný strukturou se nikdy nevymění                                                                                                                                                                                        |
| `script`                                                                                                                     | ne      | text, kód skriptu                                           | žádný   | Běží jako mob s `runs`, když se odpovídající mob připojí ke světu, po funkci. Skript, který selže, nic nezmění; jeho logování je v kapitole Ovládání. Použij `script` nebo `scriptFile`, ne obojí. Celý kontrakt viz [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici)                                                                               |
| `scriptFile`                                                                                                                 | ne      | cesta pod `scripts/`, končí na `.js`                        | žádný   | Stejné jako `script`, jen čteno ze souboru. Cesta nesmí obsahovat `..`                                                                                                                                                                                                                                                                                                          |
| `args`                                                                                                                       | ne      | objekt                                                      | žádný   | Dostane se ke skriptu jako `args`. Cokoli jiného než objekt se zaloguje a ignoruje                                                                                                                                                                                                                                                                                              |
| `include`                                                                                                                    | ne      | cesta nebo seznam cest pod `scripts/`, každá končí na `.js` | žádný   | Soubory `.js` běží jako první, ve stejném rozsahu jako skript. Špatná cesta se zaloguje a skript se zahodí                                                                                                                                                                                                                                                                      |

Bez souboru se nic nemění. Na rozdíl od `becomes` varianty se výměna týká jakéhokoli moba a nový mob se spawnuje jako čerstvý spawn, takže platí vybavení a statistiky jeho varianty. Mob, který je souborem vyměněn nebo přidán, se nevymění znovu.

### Pravidla zranění

*varianty entit*

`<namespace>/hurt_rules/*.json`

Název souboru si volíte sami, čte se jen složka a více souborů se skládá. Ruší nebo řeší situaci, kdy jeden mob zraní jiného, například když stráže balíku nikdy nezraní jeho vlastní vesničany. Hráči se vynechávají: pro ně použijte triggery karet `player_hurt_entity` a `entity_hurt_player`.

```json
{
  "attacker": ["minecraft:skeleton", "#monster", "#mypack:guards"],
  "victim": "minecraft:zombie",
  "cancel": true,
  "runs": "mypack:hurt"
}
```

Soubor pro ochočeného mazlíčka, kterého jeho majitel nemůže zranit, pokud se neplíží:

```json
{
  "owner": true,
  "unlessSneaking": true,
  "victim": ["minecraft:wolf", "minecraft:cat"],
  "cancel": true
}
```

Soubor, jehož skript rozhoduje o každém zásahu. Skript vrátí `"cancel"`, aby ho zrušil:

```json
{
  "attacker": "minecraft:villager",
  "victim": "minecraft:iron_golem",
  "scriptFile": "scripts/golem_guard.js",
  "args": { "radius": 16 },
  "include": ["scripts/guard_common.js"]
}
```

| Klíč             | Povinné                 | Hodnota                                                       | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                     |
| ---------------- | ----------------------- | ------------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`       | ano, pokud není `owner` | jméno entity nebo seznam jmen, druhů nebo tagů entit          | žádný   | Moby, které zasadí zásah: id, druh (`#monster`, `#creature`, `#ambient`, `#water_creature`) nebo tag entity, například `#mypack:guards`. Výstřel se počítá tomu, kdo ho vypálil. Soubor bez tohoto klíče se přeskočí a log to řekne                                                                                                         |
| `victim`         | ano                     | jméno entity nebo seznam jmen, druhů nebo tagů entit          | žádný   | Moby, které jsou zasaženy, zapsané stejným způsobem. Soubor bez tohoto klíče se přeskočí a log to řekne                                                                                                                                                                                                                                     |
| `owner`          | ne                      | boolean                                                       | `false` | `true`: pravidlo se týká hráče, který zasáhne ochočené zvíře nebo koně, který mu patří (vlci, kočky, papoušci, koně, lamy), rukou, výstřelem nebo TNT, které zapálil. `attacker` se pak nepoužije a soubor, který dává obojí, se přeskočí a log to řekne. `runs` pro oběť běží dál                                                          |
| `unlessSneaking` | ne                      | boolean                                                       | `false` | `true`: pravidlo neplatí, dokud se majitel plíží, takže plížící se majitel může mazlíčka zranit a stojící ne (pro ten zásah se přeskočí `cancel` i `runs`). Potřebuje `owner`: soubor, který klíč dává bez `owner`, se přeskočí a log to řekne                                                                                              |
| `cancel`         | ne                      | boolean                                                       | `false` | `true`: zásah nedělá nic                                                                                                                                                                                                                                                                                                                    |
| `runs`           | ne                      | id funkce                                                     | žádný   | Spustí tuto funkci jako a u oběti pokaždé, když se zásah zkusí, před jakýmkoli poškozením, takže ji spustí i zásah, který dopadne během nezranitelnosti oběti. Soubor, který nemá ani `cancel`, ani `runs`, se přeskočí a log to řekne                                                                                                      |
| `script`         | ne                      | text, kód skriptu                                             | žádný   | Běží jako oběť pokaždé, když se zásah zkusí, po `runs` a před jakýmkoli poškozením. Vrácení `"cancel"` zruší poškození. Skript, který selže, nic nezmění; jeho logování je v kapitole Ovládání. Použij `script` nebo `scriptFile`, ne obojí. Celý kontrakt viz [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici) |
| `scriptFile`     | ne                      | cesta pod `scripts/`, končící na `.js`                        | žádný   | Stejné jako `script`, čte se ze souboru. Cesta nesmí obsahovat `..`                                                                                                                                                                                                                                                                         |
| `args`           | ne                      | objekt                                                        | žádný   | Dostane se ke skriptu jako `args`. Cokoli jiného než objekt se zaloguje a ignoruje                                                                                                                                                                                                                                                          |
| `include`        | ne                      | cesta nebo seznam cest pod `scripts/`, každá končící na `.js` | žádný   | Soubory `.js` se spustí jako první, ve stejném rozsahu jako skript. Špatná cesta se zaloguje a skript se zahodí                                                                                                                                                                                                                             |

### Časovače

`<namespace>/schedules/*.json`

Název souboru si volíte sami, čte se jen složka a více souborů se skládá. Spouští funkci podle časovače, jednou nebo pořád dokola, jako server. Nic se neukládá: každý plán začne počítat znovu při startu serveru a při spuštění `/rdplserver reload`.

```json
{
  "id": "mypack:airdrop",
  "after": 1200,
  "every": 6000,
  "runs": "mypack:airdrop"
}
```

Časovač, který jen spustí skript, každých deset minut:

```json
{
  "id": "mypack:well_check",
  "after": 1200,
  "every": 12000,
  "dimensions": ["minecraft:the_nether"],
  "scriptFile": "scripts/check_wells.js",
  "args": { "radius": 64 }
}
```

| Klíč                                                                        | Povinné                | Hodnota                                                     | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                               |
| --------------------------------------------------------------------------- | ---------------------- | ----------------------------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`                                                                        | ne                     | text                                                        | žádný   | Název pro vaši vlastní orientaci, mod ho nečte                                                                                                                                                                                                                                                                        |
| `at`                                                                        | ne                     | celé tiky                                                   | žádný   | Tik denních hodin nadsvětí, `0` až `23999`: běží jednou denně, jakmile se tento tik dosáhne, místo `after` a `every`, které mod kvůli tomu ignoruje. Časovač, který začne až po tomto tiku, počká na další den                                                                                                        |
| `dimensions`, `timeFrom`, `timeTo`, `dayAtLeast`, `seasons`, `data`, `gate` | ne                     | jako v Podmínkách spawnu                                    | žádný   | Běh se děje jen tehdy, když všechny tyto podmínky platí alespoň v jedné načtené dimenzi, čteny jako u Pravidel zranění. Běh, který přijde na řadu, když neplatí, se přeskočí a další se počítá jako obvykle                                                                                                           |
| `after`                                                                     | ne                     | int ticky                                                   | `0`     | Ticky po startu serveru nebo po načtení, před prvním během. `0` spustí při prvním ticku                                                                                                                                                                                                                               |
| `every`                                                                     | ne                     | int ticky                                                   | `0`     | Ticky mezi běhy po prvním. `0` nebo vynechání znamená jeden běh                                                                                                                                                                                                                                                       |
| `runs`                                                                      | ano, pokud není skript | id funkce                                                   | žádný   | Funkce, která se spustí jako server. Soubor bez `runs` i bez skriptu se přeskočí a log to řekne. Funkce, kterou žádný balík neposkytuje, se zaloguje pokaždé, když přijde na řadu                                                                                                                                     |
| `script`                                                                    | ne                     | text, kód skriptu                                           | žádný   | Běží jako server podle plánu, po `runs`, když jsou zadány oba. Plán může dát skript místo `runs`. Skript, který selže, nic nezmění; jeho logování je v kapitole Ovládání. Použij `script` nebo `scriptFile`, ne obojí. Celý kontrakt viz [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici) |
| `scriptFile`                                                                | ne                     | cesta pod `scripts/`, končí na `.js`                        | žádný   | Stejné jako `script`, jen čteno ze souboru. Cesta nesmí obsahovat `..`                                                                                                                                                                                                                                                |
| `args`                                                                      | ne                     | objekt                                                      | žádný   | Dostane se ke skriptu jako `args`. Cokoli jiného než objekt se zaloguje a ignoruje                                                                                                                                                                                                                                    |
| `include`                                                                   | ne                     | cesta nebo seznam cest pod `scripts/`, každá končí na `.js` | žádný   | Soubory `.js` běží jako první, ve stejném rozsahu jako skript. Špatná cesta se zaloguje a skript se zahodí                                                                                                                                                                                                            |

Při načtení souborů log vypíše `Loaded N schedule(s)`.

### Synchronizovaná data

`<namespace>/syncdata/*.json`

Název souboru si volíte sami, čte se jen složka a více souborů se skládá. Synchronizovaná data jsou úložiště pojmenovaných hodnot, každá text, číslo, nebo true či false, uložených na serveru zvlášť pro každého hráče a pro celý svět. Karta, odpověď v dialogu, příkaz nebo skript hodnotu nastaví a karty, dialogy, brány a tooltipy ji testují nebo ukazují ve svém textu. Hodnota soubor nepotřebuje: nastavit jde jakékoli platné jméno. Soubor jméno deklaruje, aby zafixoval jeho typ, nastavil výchozí hodnotu, omezil délku nebo ho vyřadil z uložení. Jméno má 1 až 64 znaků z `a` až `z`, `0` až `9`, `_`, `.`, `:`, `/` a `-`, bez velkých písmen a mezer.

```json
{
  "values": [
    { "name": "quest.stage", "type": "number", "default": 0 },
    { "name": "quest.title", "type": "text", "max": 40, "default": "Newcomer" },
    { "name": "quest.met_smith", "type": "bool" },
    { "name": "event.banner", "type": "text", "persist": false }
  ]
}
```

| Klíč     | Povinné | Hodnota        | Výchozí | Co dělá                                                           |
| -------- | ------- | -------------- | ------- | ----------------------------------------------------------------- |
| `values` | ano     | seznam objektů | žádný   | Deklarace. Položka, která není objekt, se přeskočí a log to řekne |

Každá deklarace přijímá tyto klíče.

| Klíč      | Povinné | Hodnota                     | Výchozí | Co dělá                                                                                                                                                                  |
| --------- | ------- | --------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`    | ano     | text                        | žádný   | Jméno hodnoty. Položka s neplatným jménem se přeskočí a log to řekne. Jméno, které už je deklarované v dřívějším souboru, si drží první deklaraci a log uvede ten soubor |
| `type`    | ne      | `text`, `number`, `bool`    | `text`  | Co hodnota drží. Cokoli jiného se zaloguje a položka se přeskočí                                                                                                         |
| `default` | ne      | text, číslo nebo true/false | žádný   | Co čtení vrátí, dokud nic nenastaveno, pro hráče nebo svět. Při kontrole se počítá jako nastavené. Výchozí hodnota špatného typu se zaloguje a hodnota žádnou nemá       |
| `max`     | ne      | int, 1 až 256               | `256`   | Nejdelší možná délka textové hodnoty. Hodnota mimo 1 až 256 se zaloguje a použije se `256`                                                                               |
| `persist` | ne      | boolean                     | `true`  | `true`: hodnota se uloží se světem. `false`: nikdy se neukládá, takže hodnota světa po restartu zmizí a hodnota hráče zmizí, když se ten hráč odhlásí                    |

Hráč má vlastní hodnoty a svět své: každé drží nejvýš 64. Hráč nejdřív čte svou hodnotu, pak světovou, pak výchozí. Zápis, který poruší limit, se odmítne a zaloguje a nic nezmění: jméno, které není platné, typ, který se liší od deklarace, text delší než `max` (nebo 256 pro jméno bez souboru), hodnota, která není text, číslo ani true či false, nebo plné úložiště. Nastavení hodnoty na to, čím už je, nic nedělá. Po načtení se uložená hodnota, která se už do své deklarace nevejde, odstraní a log to řekne.

#### Kontroly

Kontrola testuje jednu hodnotu. `data` přijímá jednu kontrolu nebo jejich seznam a každá kontrola musí platit. Čte se v `when` karty, v `when` odpovědi v dialogu, v `when` položky tooltipu a v `unlock` brány.

```json
{
  "when": {
    "data": [
      { "name": "quest.stage", "atLeast": 2, "atMost": 4 },
      { "name": "quest.title", "isNot": "Newcomer" },
      { "name": "quest.met_smith", "is": true },
      { "name": "event.banner", "set": false }
    ]
  }
}
```

| Klíč      | Povinné | Hodnota                     | Výchozí | Co dělá                                                                                                                                                              |
| --------- | ------- | --------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`    | ano     | text                        | žádný   | Hodnota k otestování. Kontrola bez jména se přeskočí a log to řekne                                                                                                  |
| `is`      | ne      | text, číslo nebo true/false | žádný   | Hodnota se musí rovnat této. Text se porovnává přesně, včetně velkých písmen. Hodnota jiného typu se nikdy nerovná                                                   |
| `isNot`   | ne      | text, číslo nebo true/false | žádný   | Hodnota se této nesmí rovnat                                                                                                                                         |
| `atLeast` | ne      | číslo                       | žádný   | Hodnota musí být číslo a alespoň tato. Hodnota, která není číslo, neprojde                                                                                           |
| `atMost`  | ne      | číslo                       | žádný   | Hodnota musí být číslo a nejvýš tato                                                                                                                                 |
| `set`     | ne      | boolean                     | `true`  | `true`: hodnota musí být nastavená, i výchozí, a ostatní klíče ji pak testují. `false`: kontrola platí jen dokud hodnota není nastavená a ostatní klíče se nepoužijí |

Tooltip testuje hodnoty, které drží klient, viz níže. Karta, dialog nebo brána testuje hodnoty serveru pro hráče, pro kterého je.

#### Nastavování hodnot

Karta, odpověď v dialogu, příkaz a skript nastavují hodnoty. V souboru karty a v odpovědi drží `sets` hodnoty pro hráče a `worldSets` hodnoty pro celý svět, ve tvaru `name: value`.

```json
{
  "trigger": "command",
  "lines": ["Stage {data:quest.stage|0}, {data:quest.title|nobody}"],
  "sets": { "quest.stage": 1, "quest.title": "Apprentice" },
  "worldSets": { "event.banner": "A stranger arrived" }
}
```

| Klíč        | Povinné | Hodnota | Výchozí | Co dělá                                                                                                                                 |
| ----------- | ------- | ------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------- |
| `sets`      | ne      | objekt  | žádný   | Hodnoty nastavené pro hráče. Hodnota, která není text, číslo nebo true/false, se zaloguje a přeskočí, zbytek platí dál                  |
| `teamSets`  | ne      | objekt  | žádný   | Hodnoty nastavené pro tým, ve kterém je hráč, když pravidlo zabere, ve stejném tvaru. Hráč bez týmu nenastaví nic a ladicí log to řekne |
| `worldSets` | ne      | objekt  | žádný   | Hodnoty nastavené pro svět, ve stejném tvaru                                                                                            |

Tyto klíče čtou jen soubory karet a odpovědi dialogů. Nastavení, které pravidla odmítnou, se zaloguje a ostatní se provedou.

#### Zobrazení hodnot v textu

`{data:name|fallback}` v textu se nahradí hodnotou. Bez hodnoty se použije text za `|`, a když `|` chybí, nic. Záložní text končí prvním `}`, takže ho sám nemůže obsahovat. Název se ořízne a prázdný název se zaloguje do tooltipu, text zůstane tak, jak je napsán. Číslo se ukáže bez `.0` a true nebo false se ukáže jako to slovo. Funguje v `title` a `lines` karty, v `title` dialogu, v `title` a `lines` uzlu, v `text` odpovědi a v `lines` tooltipu. Karta nebo dialog ukáže hodnotu serveru pro hráče, kterému se zobrazuje.

#### Co se ukládá

Hodnoty se ukládají do uložení světa, hráčovy pod jeho id, kromě těch, které mají `persist` nastavené na `false`. Odhlášení si hodnoty hráče ponechá, až na tyto. Klient s modem při připojení dostane hodnoty světa, vlastní hodnoty hráče a všechny výchozí, po novém načtení totéž a každou změnu hned, jak nastane. Při odpojení je zapomene. Podle nich čte tooltip. Textová hodnota dojde ke klientovi bez formátovacích kódů. Klient bez modu nebo jakýkoli klient, když je zapnuto `vanillaClients`, nedostane nic, takže tooltip s `when` nebo `{data:}` tam použije záložní variantu; karty, dialogy a brány běží na serveru a na tom nezávisí.

`/rdplserver data` čte a nastavuje hodnoty, viz [Příkazy synchronizovaných dat](11-reference.md#příkazy-synchronizovaných-dat), a skript se k nim dostane přes `sync` a `synced`, viz [Objekt rdpl](09-control-1.md#objekt-rdpl).

Prvek HUD se zobrazí nebo skryje podle synchronizované hodnoty přes klíč `synced` v jeho bloku `show`, viz [Soubory HUD](09-control-1.md#soubory-hud).

### Síť

*varianty entit*

| Klíč                | Povinné | Hodnota    | Výchozí | Co dělá                                                                                            |
| ------------------- | ------- | ---------- | ------- | -------------------------------------------------------------------------------------------------- |
| `trackingRange`     | ne      | celé číslo | `80`    | Z jaké vzdálenosti se klient o něm dozví                                                           |
| `trackVelocity`     | ne      | ano/ne     | `true`  | `true`: posílá i jeho rychlost, ne jen pozici. `false` šetří provoz u věcí, které se skoro nehýbou |
| `trackingFrequency` | ne      | celé číslo | `3`     | Jak často, v tickách                                                                               |

### Ukazatel bosse

*varianty entit*

```json
{
  "entity": "minecraft:zombie",
  "name": "Bar Brute",
  "bossBar": {
    "name": "Bar Brute",
    "color": "red",
    "style": "notched_10",
    "background": { "texture": "mymod:textures/gui/boss_back.png", "width": 182, "height": 19, "x": 0, "y": 0 }
  }
}
```

| Klíč                 | Povinné | Hodnota | Výchozí     | Co dělá                                                                                                                                                                                                       |
| -------------------- | ------- | ------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bossBar`            | ne      | objekt  | žádný       | Ukazuje hráčům poblíž tvora boss lištu, dokud tvor žije                                                                                                                                                       |
| `bossBar.name`       | ne      | text    | jméno tvora | Název na liště                                                                                                                                                                                                |
| `bossBar.color`      | ne      | text    | `purple`    | `pink`, `blue`, `red`, `green`, `yellow`, `purple` nebo `white`                                                                                                                                               |
| `bossBar.style`      | ne      | text    | `progress`  | `progress`, `notched_6`, `notched_10`, `notched_12` nebo `notched_20`                                                                                                                                         |
| `bossBar.background` | ne      | objekt  | žádný       | Textura vykreslená za lištou a jejím názvem: `texture` (`namespace:path.png`, povinné), `width` a `height` (výchozí 182 a výška řádku lišty), `x` a `y` (posun od levého horního rohu řádku názvu, výchozí 0) |

Každý tvor má svou vlastní lištu, zobrazenou každému hráči v dosahu `trackingRange`. Lišta sleduje zdraví tvora, takže se vyprazdňuje, jak je tvor zraněn, a zmizí, když tvor zemře, je odstraněn nebo se jeho chunk uvolní. Diváci ji nevidí. Neznámá `color` nebo `style` se zaloguje a použije se výchozí. Bez `bossBar` se nic nemění.

### Fáze

*varianty entit*

```json
{
  "entity": "minecraft:zombie",
  "hostile": true,
  "attributes": { "maxHealth": 200, "movementSpeed": 0.23, "attackDamage": 6 },
  "bossBar": { "name": "Warden", "color": "purple" },
  "phases": [
    {
      "below": 0.66,
      "attributes": { "movementSpeed": 0.30, "attackDamage": 9 },
      "charges": true,
      "tasks": [ { "task": "leapAtTarget", "priority": 3, "leap": 0.5 }, "-wanderAvoidWater" ],
      "bossBar": { "name": "Warden Enraged", "color": "red", "style": "notched_6" }
    },
    {
      "below": 0.33,
      "attributes": { "movementSpeed": 0.36, "attackDamage": 12 },
      "pounces": true,
      "gusts": true,
      "gustPower": 2.0
    }
  ]
}
```

Fáze, která při každém vstupu tvora do ní nebo odchodu z ní spustí skript:

```json
{
  "entity": "minecraft:zombie",
  "hostile": true,
  "phases": [
    {
      "below": 0.5,
      "scriptFile": "scripts/enrage.js",
      "args": { "speed": 1.4 },
      "include": ["scripts/enrage_common.js"]
    }
  ]
}
```

| Klíč                                                                           | Povinné | Hodnota                                                     | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------------------------------------------------------------------ | ------- | ----------------------------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `phases`                                                                       | ne      | seznam                                                      | žádný   | Stupně zdraví tvora. Jsou seřazeny podle `below` a tvor je ve fázi, dokud je jeho podíl zdraví pod `below` té fáze                                                                                                                                                                                                                                                                                                                      |
| `phases[].below`                                                               | ano     | číslo větší než 0 a menší než 1                             | žádný   | Podíl zdraví, pod kterým je fáze zapnutá. Zásah, který překročí víc prahů, vstoupí jen do nejhlubšího. Dvě fáze se stejným `below`: pozdější se zaloguje a zahodí                                                                                                                                                                                                                                                                       |
| `phases[].attributes`                                                          | ne      | objekt                                                      | žádný   | Stejné názvy jako `attributes`. Ve fázi hodnota nahradí vlastní hodnotu tvora. `maxHealth` se odmítne s logovanou chybou, protože by posunula samotný práh                                                                                                                                                                                                                                                                              |
| `phases[].tasks`                                                               | ne      | seznam                                                      | žádný   | Stejná syntaxe jako `tasks`. Přidá se při vstupu do fáze; co fáze přidala nebo odebrala, se při odchodu vrátí                                                                                                                                                                                                                                                                                                                           |
| `phases[].leaveRuns`                                                           | ne      | id funkce                                                   | žádný   | Funkce spuštěná nad tvorem, když přejde z této fáze do jiné, například když ho léčení vrátí nad `below` fáze                                                                                                                                                                                                                                                                                                                            |
| `phases[].charges`, `phases[].pounces`, `phases[].gusts`, `phases[].gustPower` | ne      | jako mimo `phases`                                          | vypnuto | Útočné chování, zapnuté jen ve fázi. Tvor potřebuje `hostile`, jako u stejných klíčů mimo `phases`. Chování, které tvor už má sám, se nepřidá podruhé                                                                                                                                                                                                                                                                                   |
| `phases[].bossBar`                                                             | ne      | objekt, jako `bossBar`                                      | tvorova | Nahradí název, barvu, styl a pozadí lišty ve fázi. Potřebuje `bossBar` na samotném tvorovi, jinak se zaloguje a zahodí                                                                                                                                                                                                                                                                                                                  |
| `phases[].when`                                                                | ne      | objekt, jako `when` karty                                   | žádný   | Fáze je zapnutá jen tehdy, když podmínky platí u tvora, navíc k `below`. Zde se čtou: `biomes`, `environments`, `season`, `dimensionIs`, `structures`, `radius`, `caveRegions`, `timeFrom`, `timeTo`, `dayAtLeast`, `tag`, `noTag` a `data`. Klíče o hráči se ignorují                                                                                                                                                                  |
| `phases[].script`                                                              | ne      | text, kód skriptu                                           | žádný   | Běží jako tvor, když vstoupí do fáze a když z ní odejde, po `runs` nebo `leaveRuns`. Jeden skript slouží oběma a vidí `entering`: `true`, když tvor vstupuje do fáze, `false`, když z ní odchází. Skript, který selže, nic nezmění; jeho logování je v kapitole Ovládání. Použij `phases[].script` nebo `phases[].scriptFile`, ne obojí. Celý kontrakt viz [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici) |
| `phases[].scriptFile`                                                          | ne      | cesta pod `scripts/`, končí na `.js`                        | žádný   | Stejné jako `phases[].script`, jen čteno ze souboru. Cesta nesmí obsahovat `..`                                                                                                                                                                                                                                                                                                                                                         |
| `phases[].args`                                                                | ne      | objekt                                                      | žádný   | Dostane se ke skriptu jako `args`. Cokoli jiného než objekt se zaloguje a ignoruje                                                                                                                                                                                                                                                                                                                                                      |
| `phases[].include`                                                             | ne      | cesta nebo seznam cest pod `scripts/`, každá končí na `.js` | žádný   | Soubory `.js` běží jako první, ve stejném rozsahu jako skript. Špatná cesta se zaloguje a skript se zahodí                                                                                                                                                                                                                                                                                                                              |

Fáze sledují zdraví oběma směry: boss, který se vyléčí nad práh, se vrátí do dřívější fáze, nebo do základní. Každá fáze stojí sama za sebou. Přechod z jedné fáze do druhé vrátí tu předchozí, takže v příkladu druhá fáze nemá ani náboj, ani přidaný úkol z první. Do uložení se nic nezapisuje; fáze se při načtení tvora spočítá znovu ze zdraví. Jiný klíč ve fázi, například `swoops`, `digs` nebo `throws` (ty potřebují nastavení udělané při objevení tvora), se zaloguje a ignoruje.

### Úložiště

*varianty entit*

```json
{
  "entity": "minecraft:pig",
  "name": "Pack Pig",
  "storage": {
    "items": {
      "filter": [
        { "item": "minecraft:coal", "max": 128 },
        { "tag": "forge:ingots/iron" }
      ]
    },
    "fluid": {
      "capacity": 16000,
      "buckets": true,
      "use": 5,
      "filter": [
        { "fluid": "minecraft:water", "max": 8000 }
      ]
    },
    "energy": { "capacity": 100000, "transfer": 1000, "use": 20 },
    "runsDry": "stops",
    "dropsOnDeath": true
  }
}
```

`storage` dává variantě jakékoli entity sloty na předměty, nádrž na tekutinu a zásobník energie, každé jen tehdy, když je jeho objekt zapsán. Každé se nabízí jako schopnost entity pro předměty, tekutinu nebo energii, takže cokoli, co do entity přesouvá předměty, tekutinu nebo energii, se k ní dostane. Tam, kde na tuto schopnost odpovídá sama základní entita, jako mob za své ruce a brnění nebo kůň či vozík s truhlou za svůj inventář, odpovídá místo ní úložiště balíčku, ze všech stran. Hráč otevře obrazovku plížením a pravým kliknutím na entitu. Obsah se ukládá spolu s entitou.

| Klíč           | Povinné | Hodnota                       | Výchozí  | Co dělá                                                                                                                                                                                                                                                                                                                        |
| -------------- | ------- | ----------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `items`        | ne      | objekt                        | žádný    | Dává entitě sloty na předměty. Plocha má tři řady po devíti: každá tekutinová nebo energetická lišta zabere jednu řadu a sloty zbytek, takže 1x9 s oběma lištami, 2x9 s jednou a 3x9 bez žádné. Bez `items` se ukážou jen lišty                                                                                                |
| `fluid`        | ne      | objekt                        | žádný    | Jedna nádrž na tekutinu                                                                                                                                                                                                                                                                                                        |
| `energy`       | ne      | objekt                        | žádný    | Jeden zásobník Forge Energy                                                                                                                                                                                                                                                                                                    |
| `openedBy`     | ne      | `anyone` nebo `owner`         | `anyone` | `owner` dovolí otevřít úložiště jen hráči, ke kterému je entita připoutaná, stejným poutem, které jí dává příkazy; každý jiný uvidí zprávu na liště akcí                                                                                                                                                                       |
| `nesting`      | ne      | ano/ne                        | `true`   | `false` odmítne kontejnerové předměty, takže měšec nejde uložit do slotů entity                                                                                                                                                                                                                                                |
| `dropsOnDeath` | ne      | ano/ne                        | `true`   | `true`: uložené předměty vypadnou jako volné položky tam, kde entita umře. `false` je ztratí. Tekutina a energie se ztratí tak či tak                                                                                                                                                                                          |
| `runsDry`      | ne      | `stops`, `slows` nebo `hurts` | `stops`  | Co se stane, když nemůže zaplatit celou sekundu `use`. `stops`: přestane přemýšlet a stojí, kde je; úkoly, cíle a chování jsou nečinné, dokud se nedoplní, i když stále padá a dá se postrčit. `slows`: jde poloviční rychlostí. `hurts`: každou sekundu bere 1 zranění, jako hladovění, takže ho `immuneTo` s `starve` ušetří |

**Chod z toho, co nese.** Hodnota `use` na nádrži nebo zásobníku je provozní náklad: jednou za sekundu z něj entita odebere tolik, a to nad `transfer`, `buckets` i filtry stejně. Když kterýkoli z nich obsahuje méně než celou sekundu `use`, entita vyschla: nic dalšího se neodebere, `runsDry` rozhodne, co se stane, a jakmile se naplní, je zase v pořádku. Utrácí jen tvor; na základně, která není živá, například na vozíku, `use` nic nedělá.

`items`:

| Klíč     | Povinné | Hodnota               | Výchozí | Co dělá                                  |
| -------- | ------- | --------------------- | ------- | ---------------------------------------- |
| `filter` | ne      | seznam položek filtru | žádný   | Co sloty přijmou. Bez něj přijmou cokoli |

`fluid`:

| Klíč       | Povinné | Hodnota                   | Výchozí | Co dělá                                                                                                                                                                                                                     |
| ---------- | ------- | ------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `capacity` | ano     | celé číslo, mB            | žádný   | Kolik nádrž pojme                                                                                                                                                                                                           |
| `filter`   | ne      | seznam položek filtru     | žádný   | Které tekutiny nádrž přijme. Bez něj přijme cokoli                                                                                                                                                                          |
| `buckets`  | ne      | ano/ne                    | `false` | `true`: pravé kliknutí kbelíkem nebo jinou nádobou na tekutinu, bez plížení, ji vyprázdní do nádrže nebo z ní naplní. Kliknutí, které žádnou tekutinu nepřesune, dostane entita. `false`: pravé kliknutí se nádrže nedotkne |
| `use`      | ne      | celé číslo, mB za sekundu | `0`     | Kolik entita z nádrže spotřebuje každou sekundu, kdy žije. `0` nic nestojí                                                                                                                                                  |

`energy`:

| Klíč       | Povinné | Hodnota                   | Výchozí    | Co dělá                                                            |
| ---------- | ------- | ------------------------- | ---------- | ------------------------------------------------------------------ |
| `capacity` | ano     | celé číslo, FE            | žádný      | Kolik energie pojme                                                |
| `transfer` | ne      | celé číslo, FE            | bez limitu | Nejvíc energie přesunuté dovnitř nebo ven v jedné operaci          |
| `use`      | ne      | celé číslo, FE za sekundu | `0`        | Kolik energie spotřebuje každou sekundu, kdy žije. `0` nic nestojí |

Položka filtru. Rozhoduje první položka, která sedí, a cokoli, na co žádná nesedí, se odmítne:

| Klíč    | Povinné      | Hodnota          | Výchozí | Co dělá                                                                                                |
| ------- | ------------ | ---------------- | ------- | ------------------------------------------------------------------------------------------------------ |
| `item`  | jedno ze tří | id předmětu      | žádný   | Předmět jako `namespace:name`                                                                          |
| `tag`   | jedno ze tří | id tagu předmětu | žádný   | Každý předmět pod tím tagem, například `forge:ingots/iron`                                             |
| `fluid` | jedno ze tří | id tekutiny      | žádný   | Tekutina podle svého id, například `minecraft:water`. Čte ji jen filtr tekutin                         |
| `max`   | ne           | celé číslo       | `0`     | Nejvíc toho drženo najednou, počítáno přes všechny sloty, nebo v mB u tekutiny. `0` znamená bez limitu |

### Rakety Ad Astra

*varianty entit*

Varianta rakety Ad Astra může změnit svou úroveň, palivovou nádrž, náklad a užitečné zatížení. K tomu je potřeba nainstalovaný Ad Astra a bez něj to nic nedělá: objekt `adastra` se ignoruje a předmět typu `rocket` se vynechá, a log to řekne. `RDPLExampleAdAstra.zip` (namespace `rdplplanets`) obsahuje funkční balíček.

```json
{
  "entity": "ad_astra:tier_1_rocket",
  "name": "Supply Rocket",
  "adastra": {
    "tier": 2,
    "fuelTank": 6000,
    "cargo": [
      { "item": "minecraft:iron_ingot", "max": 128 },
      { "tag": "forge:ingots/copper" }
    ],
    "requiredPayload": [
      { "item": "minecraft:iron_ingot", "count": 64 }
    ],
    "payload": [
      { "item": "minecraft:iron_ingot", "count": 64 }
    ]
  }
}
```

Předmět, který ji postaví, je v `<namespace>/items/supply_rocket.json`. Jeho `rocket` pojmenuje variantu:

```json
{
  "type": "rocket",
  "rocket": "mypack:supply_rocket"
}
```

Raketu lze postavit na `ad_astra:tier_1_rocket`, `ad_astra:tier_2_rocket`, `ad_astra:tier_3_rocket` nebo `ad_astra:tier_4_rocket`, případně na jakoukoli raketu, kterou jiný mod přidá do tabulky raket Ad Astra. Na jiné entitě se objekt ignoruje a log to řekne. Předmět rakety ji položí stejně jako vlastní předměty raket Ad Astra, skládá se po 1 a nehoří. Její palivová nádrž pojme `fuelTank`.

Dejte předmětu model, jehož rodičem je model základního předmětu rakety, v `assets/<namespace>/models/item/supply_rocket.json`. Pak raketu v ruce i v inventáři ukáže stejně jako vlastní předměty raket Ad Astra. Bez něj ukáže chybějící model.

```json
{
  "parent": "ad_astra:item/tier_1_rocket"
}
```

| Klíč              | Povinné | Hodnota               | Výchozí                 | Co dělá                                                                                                                                                                                     |
| ----------------- | ------- | --------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tier`            | ne      | celé číslo            | hodnota základní rakety | Úroveň rakety, která určuje planety, kam doletí                                                                                                                                             |
| `fuelTank`        | ne      | celé číslo, mB        | hodnota základní rakety | Velikost palivové nádrže                                                                                                                                                                    |
| `cargoSlots`      | ne      | celé číslo            | žádný                   | Ignoruje se. Nabídka rakety Ad Astra má pevných 2x4 nákladové sloty na každé úrovni, takže varianta, která ho nastaví, dostane v logu jedno varování                                        |
| `cargo`           | ne      | seznam položek filtru | žádný                   | Co nákladové sloty přijmou. Bez něj přijmou cokoli. Položky jsou ty z [`storage`](#úložiště) s `item` nebo `tag` a `max`; položka `oreDict` se přeskočí s varováním, proto pojmenujte tag   |
| `requiredPayload` | ne      | seznam                | žádný                   | Co musí být v nákladu, než raketa odstartuje. Každá položka je `item` nebo `tag` a `count`, výchozí `1`. Dokud tam není, raketa zůstává na zemi a jezdec dostane zprávu, co chybí           |
| `payload`         | ne      | seznam                | žádný                   | Co nově vyrobený předmět rakety nese; nakládá se do nákladu, když je poprvé položen. Každá položka je `item` a `count`, výchozí `1`. Raketa zvednutá a položená znovu se už znovu nenakládá |

## Úprava existujícího moba

*tvorové a nebezpečí*

Přepsání entity mění moby, které už má hra nebo jiný mód, aniž by z nich dělalo variantu. Je to soubor na cestě `data/<namespace>/entity_overrides/<name>.json` a `entities` říká, na které moby se použije. Příklad:

```json
{
  "entities": ["minecraft:zombie", "@somemod", "/minecraft:.*skeleton/"],
  "includesPackTypes": true,
  "attributes": { "max_health": 30 },
  "tasks": {
    "remove": ["breakDoor"],
    "add": [ { "task": "avoidEntity", "priority": 3, "entity": "minecraft:wolf", "distance": 8 } ]
  },
  "sounds": { "ambient": "minecraft:entity.cat.ambient" },
  "silent": false,
  "spawns": {
    "add": [ { "biomeTypes": ["FOREST"], "creatureType": "monster", "weight": 20, "min": 1, "max": 3 } ],
    "remove": ["minecraft:desert"]
  }
}
```

| Klíč                                                                                                                                                                                                                                                                                                                                                                                                    | Povinný | Hodnota                               | Co dělá                                                                                                                                                                                                                                                                                                   |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------- | ------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                                                                                                                                                                                                                                                                                                                                                                                              | ano     | seznam id                             | Moby, na které se přepsání použije. Každá položka je úplné id, holé jméno brané jako `minecraft:`, `@modid` pro každý mob módu, nebo `/regex/` porovnaný s úplným id. Seznam může tyto tvary míchat. Selektory týmu, tagu a druhu se nepřijímají                                                          |
| `includesPackTypes`                                                                                                                                                                                                                                                                                                                                                                                     | ne      | logická hodnota                       | `true`: přepsání dosáhne i na entity z balíčku, které `entities` zachytí podle jejich vlastního id. `false`, výchozí: nedosáhne                                                                                                                                                                           |
| `requires`                                                                                                                                                                                                                                                                                                                                                                                              | ne      | seznam id módů nebo namespace balíčků | Přepsání se vynechá, pokud nejsou přítomny všechny                                                                                                                                                                                                                                                        |
| `attributes`                                                                                                                                                                                                                                                                                                                                                                                            | ne      | objekt                                | Klíče varianty, které nastavují atributy moba, například `max_health`. Fungují `max_health`, `maxHealth` i `generic.maxHealth`                                                                                                                                                                            |
| `brain`                                                                                                                                                                                                                                                                                                                                                                                                 | ne      | objekt                                | Upravuje mozek moba, který ho má, například vesničana nebo piglina, na místě: `memories`, `sensors` a `activities`, s `"-name"` a `"-*"` pro odebrání uvnitř aktivity. Bere objekt tak, jak je, bez obalu `add` a `remove`. Viz Mozky v Úkolech                                                           |
| `tasks`                                                                                                                                                                                                                                                                                                                                                                                                 | ne      | objekt                                | `remove`: seznam názvů úkolů, kde `*` nejdřív smaže všechny úkoly a cílové úkoly. `add`: seznam objektů úkolů, jako v tabulce úkolů varianty entity                                                                                                                                                       |
| `sounds`                                                                                                                                                                                                                                                                                                                                                                                                | ne      | objekt                                | Zvuky podle události, jako pod `sounds` varianty entity                                                                                                                                                                                                                                                   |
| `silent`, `glowing`, `invisible`, `fireproof`, `invulnerable`, `noAI`, `leftHanded`, `persistent`, `name`, `showName`, `scale`, `immuneTo`, `ignoresEffects`, `jumpMultiplier`, `fallDamage`, `hitFire`, `teleports`, `leashable`, `steerable`, `effects`, `equipment`, `absorption`, `hurtResistance`, `stepHeight`, `knockback`, `climbs`, `pathPriorities`, `despawns`, `despawnAfter`, `experience` | ne      | stejné jako u varianty                | Každý má stejný význam jako u varianty entity                                                                                                                                                                                                                                                             |
| `spawns.add`                                                                                                                                                                                                                                                                                                                                                                                            | ne      | seznam spawn položek                  | Přidá se ke spawnům moba. Položka přijímá klíče spawn položky plus `biomes` a `biomeTypes`. `#tag` v `biomes` pojmenovává tag biomu, a tady je platný. Přidávání spawnů vyžaduje přesná id entit. `seasons` a `dimensions` se nepodporují: položka s kterýmkoli z nich zapíše chybu do logu a přeskočí se |
| `spawns.remove`                                                                                                                                                                                                                                                                                                                                                                                         | ne      | seznam id nebo názvů biomů            | Spawny v těchto biomech se odeberou, dřív než se použije jakýkoli `add`                                                                                                                                                                                                                                   |

Ostatní klíče varianty, jako `becomes`, `phases`, `baby`, `texture`, `lootTable` a `picksUpLoot`, skončí chybou a soubor se nepoužije.

Několik souborů, které jmenují jednoho moba, se použije v pořadí podle názvu souboru. Pozdější atributy a příznaky vyhrávají, úkoly běží v pořadí, v jakém jsou uvedeny, a spawny ze všech souborů se sčítají. Vlastní varianty balíčku přepsání entity bez `includesPackTypes` nikdy nemění; změň soubor samotné varianty. Konfigurační přepínač, který vypíná přepsání bloků a předmětů, vypíná i přepsání entit.

Po `/rdplserver reload` si moby, které už jsou ve světě, drží to, co dostaly, dokud se příště nenačtou. Přidání a odebrání spawnů se po `/rdplserver reload` nemění: projeví se až po restartu serveru, ostatní klíče se načtou jako obvykle.

## Typy entit

*tvorové a nebezpečí*

Typ entity je nový mob, projektil nebo věc, kterou žádný mód nemá. Je to běžný soubor v `<namespace>/entities/` s `kind` a bez `entity`. Příklad:

```json
{ "kind": "mob", "width": 0.8, "height": 1.2, "hostile": true,
  "modelBase": "minecraft:zombie", "texture": "mypack:textures/entity/gnaw.png",
  "attributes": { "max_health": 30, "attack_damage": 4, "mypack:charm": 2 },
  "tasks": [ { "task": "swimming", "priority": 0 }, { "task": "wander", "priority": 6 } ],
  "sounds": { "step": "minecraft:entity.zombie.step" }, "spawnPlacement": "ground", "minLight": 0, "maxLight": 7,
  "spawns": [ { "biomeTypes": ["FOREST"], "weight": 20, "min": 1, "max": 3 } ] }
```

| Klíč                                                                           | Povinný | Hodnota                                                           | Výchozí               | Co dělá                                                                                                                                                                                                       |
| ------------------------------------------------------------------------------ | ------- | ----------------------------------------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`                                                                         | ano     | `living`, `mob`, `animal`, `projectile`, `arrow` nebo `nonliving` | žádný                 | Čím entita je. Soubor s `kind` a bez `entity` vytvoří nový typ. `living` nemá vlastní AI; chování mu dají jen `tasks`                                                                                         |
| `modelBase`                                                                    | ne      | id entity                                                         | základní model bipeda | Mob, jehož model se půjčí, když `model` není nastaven. Jen pro druhy living, mob a animal. Několik vanilla modelů čte data svého moba a nepůjčují se; log říká, které.                                        |
| `model`                                                                        | ne      | umístění souboru `.geo.json`                                      | žádný                 | Blockbench model vykreslený místo `modelBase`. Jen pro druhy living, mob a animal. Viz Modely a animace z Blockbench níže                                                                                     |
| `animations`                                                                   | ne      | umístění souboru `.animation.json`                                | žádný                 | Animace pro `model`. Vyžaduje `model`                                                                                                                                                                         |
| `animationStates`                                                              | ne      | objekt                                                            | žádný                 | Která animace hraje kdy: `idle`, `walk`, `attack`, `hurt` a `death`, každá celým jménem animace v souboru. Vyžaduje `animations`                                                                              |
| `heldBone`                                                                     | ne      | název kosti                                                       | žádný                 | Kost `model`, která nese držený předmět. Potřebuje `model`                                                                                                                                                    |
| `headBone`                                                                     | ne      | název kosti                                                       | žádný                 | Kost `model`, která nese předmět hlavy. Vyžaduje `model`                                                                                                                                                      |
| `babyScale`                                                                    | ne      | desetinné číslo, nejméně `0.05`                                   | `1.0`                 | Měřítko mláďat. Vyžaduje `model`                                                                                                                                                                              |
| `creatureType`                                                                 | ne      | `monster`, `creature`, `ambient` nebo `water`                     | nenastaveno           | Který druh spawnu entita počítá. Pokud není nastaveno, rozhodne druh: `mob` se počítá jako `monster`, `animal` jako `creature` a `living` nepatří do žádné z těchto čtyř. Jen pro druhy living, mob a animal  |
| `ai`                                                                           | ne      | `tasks` nebo `brain`                                              | `tasks`               | Jakou AI se nový typ řídí. `brain` postaví celý mozek z klíče `brain`; viz Mozky v Úkolech. Druhy mob a animal                                                                                                |
| `width`, `height`                                                              | ne      | desetinné číslo                                                   | podle druhu           | Velikost hitboxu                                                                                                                                                                                              |
| `lifespan`                                                                     | ne      | sekundy                                                           | `0`                   | Projektily, šípy a neživé druhy po této době zmizí                                                                                                                                                            |
| `damage`                                                                       | ne      | desetinné číslo                                                   | `2`                   | Poškození projektilu a šípu                                                                                                                                                                                   |
| `gravity`                                                                      | ne      | desetinné číslo                                                   | podle druhu           | Jak rychle projektil za tik padá. Jen pro druh projectile                                                                                                                                                     |
| `item`                                                                         | ne      | předmět                                                           | `arrowItem`           | Předmět, jehož obrázkem se projektil vykresluje                                                                                                                                                               |
| `arrowItem`                                                                    | ne      | předmět                                                           | žádný                 | Co šíp vrátí při sebrání                                                                                                                                                                                      |
| `pickup`                                                                       | ne      | logická hodnota                                                   | `false`               | Zda hráč šíp může sebrat                                                                                                                                                                                      |
| `spawnPlacement`                                                               | ne      | `ground`, `water`, `air`, `lava` nebo `anywhere`                  | podle druhu           | Kde se smí objevit                                                                                                                                                                                            |
| `minLight`, `maxLight`                                                         | ne      | celé číslo                                                        | nenastaveno           | Rozsah osvětlení, ve kterém se smí objevit                                                                                                                                                                    |
| `noGravity`                                                                    | ne      | logická hodnota                                                   | `false`               | `true`: entita levituje. Funguje u typu i u varianty, ne u přepsání                                                                                                                                           |
| `pushable`, `collidable`, `pushedByWater`                                      | ne      | logická hodnota                                                   | `true`                | Jen u typů                                                                                                                                                                                                    |
| `sounds.step`, `sounds.swim`, `sounds.splash`, `sounds.fall`, `sounds.bigFall` | ne      | zvuk                                                              | žádný                 | Jen u typů. Ostatní zvukové sloty fungují jako u varianty                                                                                                                                                     |
| `breeding`                                                                     | ne      | objekt                                                            | žádný                 | `items`, čím se rozmnožuje, a `child`, id entity potomka, výchozí je ona sama. Druh animal                                                                                                                    |
| `taming`                                                                       | ne      | objekt                                                            | žádný                 | `items` a `chance`. Dělá zvíře ochočitelným                                                                                                                                                                   |
| `launchers`                                                                    | ne      | seznam                                                            | žádný                 | Libovolný předmět z libovolného módu nebo vanilly, který entitu vystřeluje kliknutím pravým tlačítkem: `item`, `velocity`, `inaccuracy`, `cooldown` v sekundách, `consume`, `sound`. Druhy projectile a arrow |
| `attributes`                                                                   | ne      | objekt                                                            | žádný                 | Libovolný vanilla název, nebo název s dvojtečkou pro vlastní atribut, který začíná na 0. Funguje i u varianty                                                                                                 |

Typ je soubor v `entities/` jako varianta, takže `tasks`, `spawns`, `storage` a ostatní klíče varianty fungují i na něm. Klíče, které má jen typ, například `modelBase`, `model`, `heldBone` a `creatureType`, se u varianty ignorují a varianta dostane varování. Čluny a tridenty nejsou druhy. Na 26.x se brnění a předměty v ruce na dětském humanoidním typu kreslí v dospělé podobě.

RDPL typu nedává jméno. Hra hledá `entity.<namespace>.<path>`, takže tento řádek přidej do vlastního `assets/<namespace>/lang/en_us.json` balíčku; bez něj spawnovací vejce a jmenovka ukazují surový klíč.

Pokud se balíček odebere, entity jeho typů se při načtení svého chunku přeskočí a jejich data se ztratí; log uvádí „Skipping Entity with id ...“.

### Modely a animace z Blockbench

*tvorové a nebezpečí*

Živý tvor, mob nebo zvíře může být vykreslen modelem vytvořeným v Blockbench. Vytvoř ho jako Bedrock Entity, model exportuj přes File > Export > Export Bedrock Geometry a animace ulož z karty Animate pomocí Export Animations. RDPL oba soubory načte sám; žádný jiný mód není potřeba.

```json
{
  "kind": "mob",
  "texture": "mypack:textures/entity/walker.png",
  "model": "mypack:models/entity/walker.geo.json",
  "animations": "mypack:animations/walker.animation.json",
  "animationStates": {
    "idle": "animation.walker.idle",
    "walk": "animation.walker.walk",
    "attack": "animation.walker.attack",
    "hurt": "animation.walker.hurt",
    "death": "animation.walker.death"
  }
}
```

| Soubor  | Kam patří v balíčku                                   |
| ------- | ----------------------------------------------------- |
| Model   | `assets/<namespace>/models/entity/<name>.geo.json`    |
| Animace | `assets/<namespace>/animations/<name>.animation.json` |
| Skin    | `assets/<namespace>/textures/entity/<name>.png`       |

Klíče pojmenovávají každý soubor celý, včetně přípony, stejně jako to dělá `texture`. Skin je PNG, které Blockbench uložil vedle modelu; jeho velikost musí odpovídat `texture_width` a `texture_height` modelu.

**Co se vykreslí.** Kosti s pivotem, rotací, rodičem a `mirror`; kostky s box uv nebo uv po stěnách, vlastním pivotem a rotací a `inflate`. Soubor s více geometriemi použije první, log jmenuje ostatní. Kosti `poly_mesh`, locatory a další klíče se načtou a ignorují, s jedním řádkem v logu. Geometrie starší než formát 1.12.0 se odmítne; exportuj ji znovu.

**Která animace hraje.** Hraje vždy jeden stav, a to první, který platí v tomto pořadí:

| Stav     | Hraje, dokud                | Jeho čas                           |
| -------- | --------------------------- | ---------------------------------- |
| `death`  | mob umírá                   | natažen přes sekundu před zmizením |
| `hurt`   | mob po zásahu bliká červeně | natažen přes záblesk               |
| `attack` | mob máchá                   | natažen přes švih                  |
| `walk`   | mob se pohybuje             | reálný čas, smyčka podle souboru   |
| `idle`   | jinak                       | reálný čas, smyčka podle souboru   |

Stav, který vynecháš, spadne na další níže; když žádný nezbyde, model stojí v klidové pozici. `death`, `hurt` a `attack` se vždy řídí časováním hry, ať je délka animace jakákoli. `loop` může být `true`, `false` nebo `"hold_on_last_frame"`. Klíčové snímky mohou být lineární nebo `catmullrom`; jiný `lerp_mode` se přehraje jako lineární a log to řekne. Hlava moba sama nesleduje pohled: k tomu použij v animaci stavu `query.head_x_rotation` a `query.head_y_rotation`.

**Molang.** Hodnota klíčového snímku může být výraz Molang z této podmnožiny:

| Část    | Co se čte                                                                                                                                                           |
| ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Math    | čísla, `+ - * /`, závorky, `math.pi`, `math.sin`, `math.cos` (ve stupních), `math.abs`, `math.min`, `math.max`, `math.clamp`, `math.lerp`, `math.floor`, `math.mod` |
| Queries | `query.anim_time`, `query.life_time`, `query.ground_speed`, `query.head_x_rotation`, `query.head_y_rotation`; `q.` funguje i pro `query.`                           |

Cokoli jiného, například `variable.`, `math.random`, porovnání nebo `?:`, vyřadí tu jednu animaci; log jmenuje animaci, kost a výraz. Dělení nulou dá 0.

**Když je soubor vadný.** Model, který nejde použít (dvě kosti se stejným jménem, rodič, který chybí nebo tvoří smyčku, kostka bez velikosti), se odmítne celý, log to jednou vysvětlí a mob si ponechá `modelBase` nebo model bipeda. Vadná animace se zahodí sama a ostatní hrají dál. Animace, která pohybuje kostí, jakou model nemá, tu kost přeskočí. F3+T načte každý model a animaci znovu, takže balíček lze upravit za běhu hry.

## Hodnosti mobů

*tvorové a nebezpečí*

`<namespace>/ranks/*.json`

Cesta souboru je název hodnosti a více souborů se kombinuje. Hodnost je jedna z možných úrovní pro moby, kteří se objeví. Když mob poprvé vstoupí do světa, hra vybere jednu hodnost ze všech, které ho uvádějí, podle `weight` a použije ji natrvalo: hodnost se uloží s mobem a už se nikdy znovu nelosuje. Hodnost jen s `entities` a `weight` je obyčejná úroveň, takže pomocí ní určíte, jak časté zůstávají běžné moby. Hodnosti fungují na jakémkoli mobovi, včetně vanilla mobů a variant entit, a varianta si ponechá své jméno. Hodnost se kombinuje s blokem `mobs` prostředí: obojí násobí vlastnosti moba.

```json
{
  "entities": ["minecraft:zombie", "#monster"],
  "dimensions": ["minecraft:the_nether"],
  "weight": 10,
  "name": "Brute %s",
  "health": 2.0,
  "damage": 1.5,
  "effects": [{"potion": "minecraft:strength", "amplifier": 1}],
  "loot": 2.0,
  "equipment": {"head": "minecraft:iron_helmet"},
  "dropChance": 0.0,
  "picksUpLoot": true,
  "digs": true,
  "digItem": "minecraft:diamond_pickaxe",
  "digOffhand": true,
  "hostileChance": 0.2,
  "hostileVillagers": true,
  "breaksDoors": true,
  "steals": true,
  "random": {"armor": 0.1, "armorPiece": 0.3, "weapon": 0.05, "offhand": 0.05, "enchant": 0.2, "exclude": ["conarm"]},
  "scaling": {"difficulty": 0.5, "daysPerStep": 10, "distancePerStep": 500, "health": 0.1, "damage": 0.05, "armor": 0.02, "weapon": 0.02, "enchant": 0.02}
}
```

Hodnost, jejíž skript běží jako každý mob, který ji dostane:

```json
{
  "weight": 3,
  "entities": ["#monster"],
  "scriptFile": "scripts/brute_rank.js",
  "args": { "tier": 2 },
  "include": ["scripts/rank_common.js"]
}
```

| Klíč                      | Povinný | Hodnota                                                     | Výchozí         | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------------- | ------- | ----------------------------------------------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                | ne      | seznam id entit nebo druhů                                  | `["#monster"]`  | Moby, na kterých může hodnost padnout: id jako `minecraft:zombie`, nebo `#monster`, `#creature`, `#ambient`, `#water_creature`. Varianta entity se uvádí vlastním id                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `weight`                  | ne      | celé číslo, 1 nebo více                                     | `1`             | Jak pravděpodobná je hodnost mezi ostatními, které uvádějí stejného moba: její váha dělená součtem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `name`                    | ne      | text                                                        | žádný           | Jméno zobrazené nad mobem. `%s` se změní na vlastní jméno moba. Mob, který už vlastní jméno má, si ho ponechá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `health`                  | ne      | číslo větší než 0                                           | `1`             | Násobí maximální zdraví moba. Mob se objeví s plným zdravím                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `damage`                  | ne      | číslo, 0 nebo více                                          | `1`             | Násobí poškození moba při útoku zblízka                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `effects`                 | ne      | seznam                                                      | žádný           | Trvalé efekty, každý je objekt s id `potion` a `amplifier`, výchozí `0`. Jejich částice jsou skryté                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `loot`                    | ne      | číslo, 1 nebo více                                          | `1`             | Násobí každý stohovatelný předmět, který mob upustí. Zlomek je šance na jeden další předmět na stoh                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `dimensions`              | ne      | seznam id nebo názvů                                        | všechny dimenze | Dimenze, ve kterých může hodnost padnout, podle id nebo názvu, například `minecraft:the_nether` nebo `the_nether`. Prázdné znamená jakoukoli dimenzi                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `equipment`               | ne      | slovník slotu na id předmětu                                | žádný           | Pevná výbava pro sloty `mainhand`, `offhand`, `head`, `chest`, `legs` a `feet`. Id předmětu, které hra nezná, hodnost přeskočí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `dropChance`              | ne      | číslo 0 až 1                                                | `0.0`           | Šance na pád pro každý kus, který hodnost dá (pevný, `digItem` i náhodný), stejný výchozí jako u varianty entity                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `picksUpLoot`             | ne      | true nebo false                                             | žádný           | `true`: nastavuje `canPickUpLoot` na `true` a mob sbírá kořist. `false`: nastavuje ho na `false` a mob žádnou nesbírá. Když chybí, mob zůstane beze změny                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `digs`                    | ne      | true nebo false                                             | `false`         | `true`: kopání jako u varianty entity: cíl kopání a hráč vybraný bez výhledu. `false`: žádný cíl kopání                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `digItem`                 | ne      | id předmětu                                                 | žádný           | Dostane ho hlavní ruka, když je po pevné a náhodné výbavě prázdná. Čte se jen s `digs`. Id předmětu, které hra nezná, hodnost přeskočí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `layer`                   | ne      | true nebo false                                             | `false`         | `true`: hodnost se přidá nad tu, kterou mob hodí, a platí pro každého moba, který ji jmenuje. Vrstva nemá `weight`, takže když ji dáte, soubor se přeskočí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `digBlocks`               | ne      | seznam textů                                                | prázdný         | Bloky, které může kopající mob rozbít; čte se jen s `digs`. Položka je id bloku (holé jméno znamená `minecraft:`), tag bloku zapsaný s `#`, například `#minecraft:mineable/pickaxe`, nebo jméno třídy bloku začínající velkým písmenem, například `DoorBlock` (sedí i na každou podtřídu). `!` na začátku vylučuje: `!minecraft:iron_door` vyřadí železné dveře z `DoorBlock`. Vyloučení má přednost. Prázdné: vše, co drženým nástrojem jde sklidit. Jméno, které není blok, tag ani třída, hodnost přeskočí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `digTileEntities`         | ne      | true nebo false                                             | `true`          | `false`: bloky s block entity, jako truhly a pece, se nikdy nekopou. Čte se jen s `digs`. Dokud je `digRepair` nad 0, je to vždy `false`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `digWhenBlocked`          | ne      | true nebo false                                             | `false`         | `true`: mob kope jen tehdy, když k jeho cíli nevede žádná pozemní cesta, jinak jde normální cestou. Čte se jen s `digs`. Cíl se pořád najde i bez přímé viditelnosti, jako u `digs`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `digRepair`               | ne      | celé ticky, 0 nebo více                                     | `0` (vypnuto)   | Počet ticků, po kterých se blok, který mob rozbil, vrátí do stavu, v jakém byl. Čte se jen s `digs`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `uses`                    | ne      | seznam objektů                                              | žádný           | Předměty, které mob používá proti svému cíli. Každý mob si při prvním spawnu hodí jednu položku podle `weight` a drží ji ve vedlejší ruce (luk v hlavní, když je prázdná). Obsazený slot si ponechá, co má. Každá položka: `item` (povinné, id předmětu), `nbt` (text v NBT tvaru, například typ lektvaru), `weight` (celé číslo, `1`), `count` (použití v balíku, `1`), `cooldown` (ticky mezi použitími, `60`), `lifetime` (ticky, po které položená láva zůstane, `200`). Použití se řídí předmětem: vrhací a zdlouhavé lektvary se hází na 4 až 14 bloků; TNT se hází zapálené až na 16 bloků, nebo se položí zapálené u nohou cíle do 4,5 bloku; perla ender se hází na 8 až 32 bloků a odnese moba tam, kam dopadne; kbelík lávy dá lávu u nohou cíle do 5 bloků a po `lifetime` zmizí; sněhová koule se hází na 3 až 16 bloků; luk střílí šípy na 4 až 20 bloků zadarmo (ne u mobů, které už střílejí, jako kostlivci); křesadlo zapálí cíl na 8 sekund až ze 3 bloků, pokud cíl nehoří, a každé použití ubere jeden bod odolnosti; očarovaná kniha se přečte na jakoukoli vzdálenost, jakmile má mob cíl: její uložená očarování se přidají předmětu v hlavní ruce moba, nebo při prázdné ruce jeho prvnímu nošenému kusu zbroje (mají-li oba stejné očarování, platí vyšší úroveň), a kniha se spotřebuje. Přímá viditelnost je potřeba u všeho kromě lávy a knihy. Položené TNT a láva potřebují herní pravidlo `mobGriefing`. Předmět, který se do žádného z těchto nehodí, hodnost přeskočí |
| `digOffhand`              | ne      | true nebo false                                             | `false`         | `true`: mob kope nástrojem v levé ruce a `digItem` dostane do levé ruky, když je prázdná, takže hlavní ruka zůstane volná pro zbraň (`equipment` nebo `random.weapon`, kterou už `digs` neblokuje). Předmět z `uses` pak jde do levé ruky, jen když není dán `digItem`. Čte se jen s `digs`. `false`: nástroj je v hlavní ruce                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `hostileVillagers`        | ne      | true nebo false                                             | `false`         | `true`: mob, kterému padla `hostileChance`, útočí kromě hráčů i na nejbližšího vesničana, kterého vidí. `false`: útočí jen na hráče. Bez `hostileChance` nedělá nic. Úkol `targetVillagers` platí dál pro celou hodnost, nejen pro tyto moby                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `hostileChance`           | ne      | číslo 0 až 1                                                | `0`             | Šance, hozená jednou při prvním spawnu moba, že zaútočí na nejbližšího hráče, kterého vidí, bez ohledu na vlastní náladu: enderman nebo zombie pigman, kteří by zůstali klidní. Mob si ostatní chování ponechá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `breaksDoors`             | ne      | true nebo false                                             | `false`         | `true`: úkol `breakDoor`. `false`: mob nerozbíjí dveře                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `random.armor`            | ne      | číslo 0 až 1                                                | `0`             | Šance, že mob dostane brnění, nejdřív helmu, když je prázdná                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `random.armorPiece`       | ne      | číslo 0 až 1                                                | `0`             | Šance, že se doplní každý další prázdný slot brnění, poté co uspěl `armor`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `random.weapon`           | ne      | číslo 0 až 1                                                | `0`             | Šance na zbraň v hlavní ruce, jen když je prázdná, ne u střelců, ne když je nastaveno `digs`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `random.offhand`          | ne      | číslo 0 až 1                                                | `0`             | Šance na štít, jen když je vedlejší ruka prázdná                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `random.enchant`          | ne      | číslo 0 až 1                                                | `0`             | Šance, že každý předmět, který hodnost v losování dostala, bude začarován na úroveň z `random.enchantLevel`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `random.enchantLevel`     | ne      | celé číslo 1 až 100, nebo seznam dvou, menší první          | `[5, 29]`       | Úroveň, kterou začarovaný předmět dostane: jedno číslo pro pevnou úroveň, nebo seznam dvou pro rozsah. Čte se s `random.enchant`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `random.exclude`          | ne      | seznam id předmětů nebo id modů                             | prázdný         | Vyřadí předměty nebo celé mody z losování. Id předmětu, které hra nezná, hodnost přeskočí. Holé id modu (bez `:`) je v pořádku, když mod chybí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `steals`                  | ne      | true nebo false                                             | `false`         | `true`: mob dojde ke kontejneru, který hráč otevřel, a upustí jeden předmět u svých nohou, viz níže. `false`: nekrade                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `scaling.difficulty`      | ne      | číslo 0 nebo více                                           | `0`             | Kroky na úroveň obtížnosti světa (mírná 0, snadná 1, normální 2, těžká 3)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `scaling.daysPerStep`     | ne      | číslo 0 nebo více                                           | `0` (vypnuto)   | Jeden celý krok na tolik dnů světových hodin                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `scaling.distancePerStep` | ne      | číslo 0 nebo více                                           | `0` (vypnuto)   | Jeden celý krok na tolik bloků od spawnu světa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `scaling.health`          | ne      | číslo 0 nebo více                                           | `0`             | Přidá se za krok k násobiteli zdraví, který nikdy neklesne pod 0,1                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `scaling.damage`          | ne      | číslo 0 nebo více                                           | `0`             | Přidá se za krok k násobiteli poškození                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `scaling.armor`           | ne      | číslo 0 nebo více                                           | `0`             | Přidá se za krok k `random.armor` a `random.armorPiece`, nejvýše 1                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `scaling.weapon`          | ne      | číslo 0 nebo více                                           | `0`             | Přidá se za krok k `random.weapon` a `random.offhand`, nejvýše 1                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `scaling.enchant`         | ne      | číslo 0 nebo více                                           | `0`             | Přidá se za krok k `random.enchant`, nejvýše 1                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `script`                  | ne      | text, kód skriptu                                           | žádný           | Běží jako mob, když se na něj hodnost použije, poprvé, když mob vstoupí do světa. Skript, který selže, nic nezmění; jeho logování je v kapitole Ovládání. Použij `script` nebo `scriptFile`, ne obojí. Celý kontrakt viz [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `scriptFile`              | ne      | cesta pod `scripts/`, končí na `.js`                        | žádný           | Stejné jako `script`, jen čteno ze souboru. Cesta nesmí obsahovat `..`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `args`                    | ne      | objekt                                                      | žádný           | Dostane se ke skriptu jako `args`. Cokoli jiného než objekt se zaloguje a ignoruje                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `include`                 | ne      | cesta nebo seznam cest pod `scripts/`, každá končí na `.js` | žádný           | Soubory `.js` běží jako první, ve stejném rozsahu jako skript. Špatná cesta se zaloguje a skript se zahodí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |

Nástroje, brnění a výbava, kterou mob nesl, se neznásobují a moby s inventářem, například soumaři, se přeskočí. Chyba v souboru hodnosti, například neznámý klíč, neexistující id entity nebo hodnota mimo rozsah, se zapíše do logu a celý soubor se přeskočí. Smazání souboru hodnosti nechá moby, kteří ji už získali, jak jsou, a mob, kterého žádná hodnost neuvádí, zůstane beze změny. Hodnosti čte jen server, takže se mohou připojit i vanilla klienti.

Škálování určuje, jak moc hodnost s časem a vzdáleností sílí. Při každém spawnu se určí počet kroků: obtížnost světa krát `scaling.difficulty`, plus jeden krok za každých `daysPerStep` celých dnů světových hodin (Overworldu), plus jeden krok za každých `distancePerStep` celých bloků od spawnu světa. Každý krok přidá svou hodnotu `scaling` k odpovídajícímu násobiteli nebo šanci. Kroky se určí jednou, při spawnu, a uloží se s mobem, takže si mob sílu ponechá, i když hodiny běží dál. Počítají se jen celé kroky a hodnota nula danou složku vypne.

Kradoucí mob dojde ke kontejneru, který hráč otevřel, vezme z něj jeden předmět a upustí ho u svých nohou, takže ho hráč najde na zemi. Počítají se jen kontejnery, které hráč otevřel, takže truhla, které se nikdo nedotkl, nebude nikdy vykradena. Herní pravidlo `mobGriefing` nastavené na false krádeže zastaví.

Nové klíče hodnosti fungují stejně jako stejný klíč u varianty entity. Proto `digs` potřebuje drženou nástroj a existuje `digItem`: bez něj by kopající mob s prázdnou rukou neměl čím kopat. Kopající mob rozbije každý blok, pro který je jeho držený nástroj správným nástrojem, a nikdy ne takový, který nejde rozbít. Úkol `breakDoor` funguje u každého pozemního moba, který má `breaksDoors`, nejen u zombií. Chcete-li dát mobovi více vlastností v jednom losování, uveďte je všechny na jedné hodnosti: každá hodnost losuje s vlastní šancí.

## Odměny za maximální zdraví

*tvorové a nebezpečí*

`<namespace>/hearts/*.json`

Soubor tady umožní hráčům získat navíc maximální zdraví ze zdrojů, které určíš: z pokroku, pestrého jídelníčku podle [Pestrost jídla](04-crafting-loot-and-trade.md#pestrost-jídla), seznamu snědených jídel nebo skóre týmu. Co hráč získal, se ukládá u hráče. Bez souboru se nic nemění.

Název souboru si zvolíš sám, čte se jen složka. `rewards` ze všech souborů se používají dohromady. U každého klíče nejvyšší úrovně platí první soubor, který ho nastaví, ostatní se zapíšou do logu a ignorují.

```json
{
  "startHearts": 10,
  "cap": 20,
  "keepOnDeath": true,
  "style": "bar",
  "sound": "minecraft:entity.player.levelup",
  "particle": "heart",
  "heartColors": ["#E8C33A", "#3AA8E8", "#5FD35F", "#B05FE8"],
  "rewards": [
    { "id": "nether", "advancement": "minecraft:nether/root", "hearts": 1 },
    { "id": "varied", "diet": 4, "hearts": 1, "repeat": "always", "times": 3 },
    { "id": "taster5", "diet": 5, "dietCount": "lifetime", "hearts": 1 },
    { "id": "fish", "foods": ["minecraft:cod", "minecraft:cooked_cod", "#forge:raw_fishes", "minecraft:bread"], "count": 3, "hearts": 1 },
    { "id": "champ", "team": "red", "objective": "wins", "scoreAtLeast": 5, "hearts": 2, "requires": ["somepack"], "message": "mypack.hearts.champ" }
  ]
}
```

| Klíč          | Povinný | Hodnota                              | Výchozí                                        | Co dělá                                                                                                                          |
| ------------- | ------- | ------------------------------------ | ---------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `startHearts` | ne      | číslo, 0,5 nebo více, po krocích 0,5 | `10`                                           | Kolik srdcí hráč má, než nějaká získá; `10` je vanilla                                                                           |
| `cap`         | ne      | číslo, `startHearts` nebo více       | žádné                                          | Nejvíce srdcí celkem, včetně počátečních                                                                                         |
| `keepOnDeath` | ne      | true nebo false                      | `true`                                         | `true`: získané počty se přes smrt zachovají. `false`: smrt vrátí každý získaný počet na 0                                       |
| `keepOnRound` | ne      | true nebo false                      | `true`                                         | `true`: získané počty se zachovají při resetu kola i při jeho startu. `false`: obojí vynuluje získaný počet každého online hráče |
| `style`       | ne      | `bar` nebo `chat`                    | `bar`                                          | Kde se zobrazí zpráva o odměně: v liště akcí nebo v chatu                                                                        |
| `sound`       | ne      | ID zvuku nebo `""`                   | `""`                                           | Přehraje se u hráče při odměně                                                                                                   |
| `particle`    | ne      | název částice nebo `""`              | `""`                                           | Vytvoří se u hráče při odměně; jen jednoduché částice                                                                            |
| `heartColors` | ne      | seznam `"#RRGGBB"`                   | `["#E8C33A", "#3AA8E8", "#5FD35F", "#B05FE8"]` | Odstín 2., 3. a dalších vrstev srdcí, poslední barva se opakuje (viz Na obrazovce)                                               |
| `rewards`     | ne      | seznam objektů                       | žádné                                          | Odměny s klíči níže                                                                                                              |

Každá položka `rewards`:

| Klíč                        | Povinný | Hodnota                                               | Výchozí                   | Co dělá                                                                                                                                                                                                                                             |
| --------------------------- | ------- | ----------------------------------------------------- | ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`                        | ano     | text, v souboru jedinečný                             | žádné                     | Pojmenuje odměnu v uložených datech, proto ho při úpravě odměny zachovej                                                                                                                                                                            |
| `advancement`               | ne      | ID pokroku                                            | žádné                     | Spouštěč: pokrok je získán                                                                                                                                                                                                                          |
| `diet`                      | ne      | int                                                   | žádné                     | Spouštěč: jídlo zvedne hráče na tento počet `distinct` některého stupně `variety` z [Pestrost jídla](04-crafting-loot-and-trade.md#pestrost-jídla); s `dietCount` `lifetime` je to počet různých jídel, která hráč kdy snědl, a stupeň není potřeba |
| `foods`                     | ne      | seznam ID předmětů nebo značek předmětů s úvodním `#` | žádné                     | Spouštěč: jídla k snědení. Každá položka se počítá jednou, při prvním snězení jakéhokoli jídla, které jí odpovídá; položka se značkou je jeden druh jídla                                                                                           |
| `count`                     | ne      | int, od 1 do délky `foods`                            | délka `foods`             | S `foods`: kolik položek musí být snědeno                                                                                                                                                                                                           |
| `notTeam`                   | ne      | text nebo seznam                                      | žádné                     | Spouštěč: hráč není v žádném z těchto týmů                                                                                                                                                                                                          |
| `anyTeam`                   | ne      | ano/ne                                                | `false`                   | Spouštěč: `true` vyžaduje, aby byl hráč v nějakém týmu                                                                                                                                                                                              |
| `team`                      | ne      | název týmu                                            | žádné                     | Spouštěč: hráč je v tomto týmu                                                                                                                                                                                                                      |
| `scoreOf`                   | ne      | `player` nebo `team`                                  | `player`                  | Spouštěč: čí řádek `objective` se čte, hráčův vlastní, nebo řádek týmu hráče                                                                                                                                                                        |
| `objective`, `scoreAtLeast` | ne      | text, int                                             | žádné                     | Spouštěč: skóre hráče v cíli je alespoň tolik. Potřeba jsou oba; s `team` musí platit obě podmínky                                                                                                                                                  |
| `dietAtLeast`               | ne      | int                                                   | žádné                     | Spouštěč: zapamatovaná jídla hráče obsahují alespoň tolik různých jídel (viz Pestrost jídla), nebo s `dietCount` `lifetime` každé jídlo, které hráč kdy snědl. Potřebný je soubor Pestrost jídla; s `team` musí platit obě podmínky                 |
| `dietCount`                 | ne      | `memory` nebo `lifetime`                              | `memory`                  | S `diet` nebo `dietAtLeast`: počítat zapamatovaná jídla, nebo každé různé jídlo, které hráč kdy snědl                                                                                                                                               |
| `hearts`                    | ano     | číslo nad 0, po krocích 0,5                           | žádné                     | Kolik srdcí dá jedna odměna                                                                                                                                                                                                                         |
| `repeat`                    | ne      | `once_per_player` nebo `always`                       | `once_per_player`         | `always`: každý nový spouštěč odměnu udělí znovu                                                                                                                                                                                                    |
| `times`                     | ne      | int, 1 nebo více                                      | `1`, s `always` neomezeně | Nejvíce odměn, které z ní jeden hráč dostane                                                                                                                                                                                                        |
| `requires`                  | ne      | seznam ID modů nebo jmenných prostorů balíčků         | žádné                     | Odměna se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                                                   |
| `message`                   | ne      | lang klíč nebo `""`                                   | `rdpl.hearts.gained`      | Zobrazí se při odměně; `""` nezobrazí nic                                                                                                                                                                                                           |

**Jeden spouštěč na odměnu.** Nastav právě jeden z klíčů `advancement`, `diet`, `foods` nebo klíče podmínky `team`, `objective`, `scoreAtLeast` a `dietAtLeast`. Jinak log uvede soubor a `id` a odměna se přeskočí. `advancement` odměnu udělí, když je pokrok získán. `diet` ji udělí, když jídlo zvedne hráče z hodnoty pod tímto počtem `distinct` na něj nebo výš; potřebuje soubor Pestrost jídla se stupněm `variety` s tímto `distinct` a bez něj neudělí nic. S `dietCount` `lifetime` potřebuje soubor Pestrost jídla, ale ne stupeň: udělí se, když počet různých jídel, která hráč kdy snědl, dosáhne `diet`. `foods` udělí jednou, když počet snědených položek dosáhne `count`; `repeat` a `times` se na něj nevztahují. Podmínka týmu, skóre nebo pestrosti jídla se udělí, když se změní z nepravdy na pravdu, kontroluje se každých 5 sekund, dokud taková odměna existuje.

**Uloženo u hráče.** Udělené odměny se počítají po odměnách v ukládaných datech samotného hráče, takže získaná srdce přežijí smrt, odhlášení i změnu dimenze. Přidané maximální zdraví se ukládá u hráče také, takže hráč s maximem 24, který se odhlásí se zdravím 23, se vrátí s 23. Maximum je `startHearts` plus srdce ze všech odměn, nikdy ne víc než `cap`; deset srdcí z vanilly je `startHearts: 10`.

**Zdraví.** Když maximum stoupne, aktuální zdraví stoupne ve stejném poměru. Když klesne, zdraví se sníží na nové maximum. Znovuzrození po smrti zdraví doplní.

**Smrt.** S `keepOnDeath` `true` získaná srdce zůstanou. S `false` smrt nastaví každý počet na 0 a zapomene snědená jídla a odměnu znovu získá až nový spouštěč.

**Dohnání.** Při přihlášení a po `/rdpl reload` se srdce každého hráče online znovu spočítají z uložených počtů a aktuálních pravidel. Odměna, pro kterou hráč ještě nemá počet a jejíž podmínka už platí (pokrok je splněn, stupeň jídelníčku dosažen, snědená jídla dosahují `count`, podmínka týmu nebo skóre platí), se pak udělí, bez zprávy. Odměna vynulovaná smrtí se nedožene znovu. Odměna odebraná ze souborů si v uložených datech ponechá počet, ale dokud chybí, nic nedává, a po návratu se počítá znovu.

**Na obrazovce.** Zdraví nad 20 nevytváří nové řady srdcí. Každých dalších 10 srdcí je vrstva vykreslená přes stejnou první řadu: druhá vrstva první barvou z `heartColors`, třetí druhou a tak dál. Vrstva ve stavu (jed, wither, zmrznutí) ukazuje tento vanilkový vzhled bez odstínu a absorpce je nad řadou jako ve vanille. Barvy posílá server při přihlášení a po reloadu; klient, který je nedostal, použije výchozí seznam.

### Odebírání srdcí

Soubor se srdci může maximální zdraví také odebírat. Bez `losses` se nikdy nic neodebere a `floor`, `floorDebt`, `floorKills`, `lossHealth`, `lossSound` a `lossParticle` nedělají nic.

```json
{
  "startHearts": 10,
  "floor": 3,
  "floorDebt": false,
  "lossHealth": "keep",
  "lossSound": "minecraft:entity.player.hurt",
  "lossParticle": "smoke",
  "losses": [
    { "id": "death", "death": true, "hearts": 1, "times": 5 },
    { "id": "pvp", "death": true, "deathBy": "player", "hearts": 1 },
    { "id": "pact", "advancement": "minecraft:nether/root", "hearts": 2 },
    { "id": "rot", "foods": ["minecraft:rotten_flesh"], "count": 1, "hearts": 0.5, "repeat": "always", "clearOnDeath": true },
    { "id": "traitor", "team": "exiles", "hearts": 3, "repeat": "while_met" },
    { "id": "hungry", "dietAtLeast": 4, "invert": true, "hearts": 1, "repeat": "while_met" },
    { "id": "debt", "objective": "debts", "scoreAtLeast": 1, "hearts": 1, "repeat": "always", "requires": ["somepack"], "message": "mypack.hearts.debt" }
  ]
}
```

| Klíč           | Povinný | Hodnota                              | Výchozí | Co dělá                                                                                                                                                                                      |
| -------------- | ------- | ------------------------------------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `floor`        | ne      | číslo, 0,5 nebo více, po krocích 0,5 | `0.5`   | Nejméně srdcí, která ztráta může nechat. Nikdy nezvedne hráče, který jich má na začátku méně. Nad `cap` se zapíše do logu a použije se `0.5`                                                 |
| `floorDebt`    | ne      | true nebo false                      | `false` | `true`: ztráta na spodní hranici se přesto počítá a pozdější zisky ji splácejí jako první. `false`: ztráta na spodní hranici se nepočítá                                                     |
| `floorKills`   | ne      | true nebo false                      | `false` | `true`: ztráta, která by hráče srazila pod spodní hranici, ho místo toho zabije a on se oživí na hranici. `false`: ztráta se zastaví na spodní hranici. Ne u ztrát s `death` ani `while_met` |
| `lossHealth`   | ne      | `keep` nebo `scale`                  | `keep`  | `keep`: zdraví zůstane, jaké je, a sníží se na nové maximum. `scale`: zdraví klesne ve stejném poměru                                                                                        |
| `lossSound`    | ne      | ID zvuku nebo `""`                   | `""`    | Přehraje se u hráče při ztrátě                                                                                                                                                               |
| `lossParticle` | ne      | název částice nebo `""`              | `""`    | Vyvolá se u hráče při ztrátě; jen jednoduché částice                                                                                                                                         |
| `losses`       | ne      | seznam objektů                       | žádné   | Způsoby, jak o srdce přijít, s klíči níže                                                                                                                                                    |

Každá položka `losses`:

| Klíč                                                            | Povinný | Hodnota                                       | Výchozí                                     | Co dělá                                                                                                                                                                                                                                                                          |
| --------------------------------------------------------------- | ------- | --------------------------------------------- | ------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`                                                            | ano     | text, mezi ztrátami souboru jedinečný         | žádné                                       | Pojmenuje ztrátu v uložených datech, proto ho při úpravě položky zachovej                                                                                                                                                                                                        |
| `advancement`                                                   | ne      | ID pokroku                                    | žádné                                       | Spouštěč: pokrok je získán                                                                                                                                                                                                                                                       |
| `foods`, `count`                                                | ne      | jako u odměny                                 | žádné                                       | Spouštěč: jídla jsou snědena. S `repeat: always` začíná seznam po každé ztrátě znovu                                                                                                                                                                                             |
| `team`, `objective`, `scoreAtLeast`, `dietAtLeast`, `dietCount` | ne      | jako u odměny                                 | žádné                                       | Spouštěč: podmínka se změní z nepravdy na pravdu, kontroluje se každých 5 sekund                                                                                                                                                                                                 |
| `invert`                                                        | ne      | true nebo false                               | `false`                                     | `true`: s podmínkou čte se obráceně, takže spouštěčem je změna podmínky z pravdy na nepravdu. `false`: spouštěčem je změna z nepravdy na pravdu. Trest za špatný jídelníček se píše jako `dietAtLeast` s `invert`; potřebuje soubor Pestrost jídla a ztráta nemůže použít `diet` |
| `death`                                                         | ne      | true nebo false                               | `false`                                     | `true`: spouštěč je, když hráč zemře. Totem nebo zrušená smrt nic neodebere. `false`: smrt není spouštěč                                                                                                                                                                         |
| `deathBy`                                                       | ne      | `any`, `player`, `mob` nebo `world`           | `any`                                       | S `death`: kdo ji musel způsobit. `world` je žádný původce nebo vlastní zásah hráče                                                                                                                                                                                              |
| `hearts`                                                        | ano     | číslo nad 0, po krocích 0,5                   | žádné                                       | Kolik srdcí jedna ztráta odebere                                                                                                                                                                                                                                                 |
| `repeat`                                                        | ne      | `once_per_player`, `always` nebo `while_met`  | s `death` `always`, jinak `once_per_player` | `always`: každý nový spouštěč odebere znovu. `while_met`: s podmínkou jsou srdce pryč, jen dokud platí, a nic se neukládá                                                                                                                                                        |
| `times`                                                         | ne      | int, 1 nebo více                              | `1`, s `always` neomezeně                   | Nejvíce ztrát, které z položky jeden hráč dostane; `while_met` ji ignoruje                                                                                                                                                                                                       |
| `clearFoodsOnDeath`                                             | ne      | true nebo false                               | `false`                                     | `true`: smrt smaže dosud snědená jídla, ale už ztracená srdce zůstanou ztracená. Jen s `foods`. `false`: snědená jídla zůstanou započtena i přes smrt                                                                                                                            |
| `clearOnDeath`                                                  | ne      | true nebo false                               | `false`                                     | `true`: smrt vrátí, co tato položka odebrala. `false`: smrt to nechá odebrané. Ne s `death` ani `while_met`                                                                                                                                                                      |
| `requires`                                                      | ne      | seznam ID modů nebo jmenných prostorů balíčků | žádné                                       | Položka se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                                                                               |
| `message`                                                       | ne      | lang klíč nebo `""`                           | `rdpl.hearts.lost`                          | Zobrazí se při ztrátě; `""` nezobrazí nic                                                                                                                                                                                                                                        |

**Jak se součet počítá.** Odměny se přičtou k `startHearts` a omezí se na `cap`, pak se odečtou ztráty a výsledek se omezí na `floor`. Protože ztráta přichází po `cap`, vždy se projeví, ale srdce získaná nad `cap` ztracené srdce nevrátí. Získaná srdce a ztráty se počítají zvlášť, takže `keepOnDeath: false` žádné ztracené srdce nevrátí; to dokáže jen `clearOnDeath`.

**Na spodní hranici.** Ztráta na spodní hranici nic neodebere a nic neukáže a pozdější odměna se počítá celá. Větší ztráta, která zčásti přesáhne spodní hranici, se počítá celá.

**Podmínky a noví hráči.** Pravidlo s `invert` potřebuje skutečný pád: nový hráč, který podmínku nikdy nesplnil, nic neztratí, dokud ji nesplní a pak nepřestane. `while_met` s `invert` platí hned, pokud existují všechny týmy a cíle, které jmenuje; chybí-li některý, nic neodebere. Hráč, který v existujícím cíli ještě nemá skóre, se počítá jako ten, kdo podmínku nesplňuje, takže mu `invert` srdce odebere. Pravidlo s `invert` nastaveným na `true` na `dietAtLeast` potřebuje soubor Pestrost jídla, jinak se položka přeskočí.

**Zdraví.** Když ztráta s `while_met` přestane platit, srdce se vrátí, ale zdraví zůstane, jaké je, takže zapínání a vypínání nikdy neléčí.

**Jiné mody.** Srdce tady jsou vlastní počet RDPL. Nošený předmět nebo modifikátor jiného modu zdraví navíc stále mění.

**Na obrazovce.** Zdraví nad 20 nevytváří nové řady srdcí. Každých dalších 10 srdcí je vrstva vykreslená přes stejnou první řadu: druhá vrstva první barvou z `heartColors`, třetí druhou a tak dál. Vrstva ve stavu (jed, wither, zmrznutí) ukazuje tento vanilkový vzhled bez odstínu a absorpce je nad řadou jako ve vanille. Barvy posílá server při přihlášení a po reloadu; klient, který je nedostal, použije výchozí seznam.

## Zakázky

*tvorové a nebezpečí*

`<namespace>/orders/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá. Soubor obsahuje seznam `orders` a vedle něj tři nastavení pro celý balíček; rozhoduje poslední přečtený soubor, který některé nastavuje, a balíček s nejvyšší prioritou se čte jako poslední.

Zakázka je práce, kterou pro hráče vykonávají varianty entit uvedené jako její přijímatelé: kopou bloky, které uvádí, v její oblasti, nebo přenášejí její předměty z jiných truhel a nosí, co získají, do její truhly. Každý způsob zahájení funguje z klienta vanilly:

- **Cedule.** Polož ceduli na truhlu nebo vedle ní a na první řádek napiš slovo `sign` zakázky. Zakázka se otevře u té truhly a druhý řádek cedule ukazuje, kolik předmětů je stále žádáno. Rozbití cedule nebo truhly ji zruší.
- **Nástroj.** Klikni pravým tlačítkem na pracovníka, bez plížení, nástrojem druhu `tool` dané zakázky. Pracovník nástroj vezme, jakýkoli nástroj, který držel, se vrátí tobě a zakázku vykonává u nejbližší truhly v její oblasti.
- **Zásobní truhla.** Pojmenuj truhlu `stockName` na kovadlině a polož ji. Každý předmět v jejím prvním řádku se udržuje doplněný na plný stack: pracovníci ho nosí z jiných truhel v oblasti první zakázky `haul` balíčku, pod přijímateli, prioritou a oblastí té zakázky.
- **Vesnický pozemek.** Pozemek, který uvádí `orderSign`, postaví ceduli sám. Truhla musí být přímo pod cedulí nebo vedle ní a šablona pozemku ji musí obsahovat. Zakázku smí vykonávat jakýkoli volný pracovník, kterého zakázka uvádí v `takers` (takový, kterého nikdo nenajal a který není v žádném týmu), a jako každá zakázka vytváří volné pracovníky. Neplatí žádné body, kořist ani funkci, protože ji neotevřel žádný hráč, proto jí dej `standing`, aby zůstala otevřená. Cedule se slovem, které nemá žádná zakázka, zapíše při načtení svého chunku chybu. Na otočeném pozemku se strukturní mapou se cedule řídí půdorysem celé mapy, takže u dílu menšího než jeho buňka je posunutá o velikost buňky minus šířku dílu.

```json
{
  "stockName": "Stock",
  "hire": "minecraft:emerald",
  "spawnCap": 1,
  "orders": [
    {
      "job": "mine",
      "blocks": "forge:ores/iron",
      "sign": "Mine",
      "tool": "pickaxe",
      "areaByTier": [8, 16, 24, 32],
      "limit": 64,
      "workers": 2,
      "priority": 1,
      "speed": 1.5,
      "wins": "mypack:ore_done",
      "points": 5,
      "loot": "mypack:miner_reward",
      "takers": ["mypack:miner", "team:Red", "tag:digger"]
    },
    {
      "job": "farm",
      "blocks": "forge:crops/wheat",
      "sign": "Farm",
      "tool": "hoe",
      "standing": 64,
      "area": 16,
      "takers": ["mypack:farmer"]
    },
    {
      "job": "haul",
      "blocks": "minecraft:logs",
      "sign": "Haul",
      "deliver": "chest",
      "takers": ["mypack:porter"]
    }
  ]
}
```

Nastavení vedle `orders`:

| Klíč        | Povinné | Hodnota        | Výchozí | Co dělá                                                                                                                                                                    |
| ----------- | ------- | -------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stockName` | ne      | řetězec        | `Stock` | Název, který z umístěné truhly dělá zásobní truhlu, porovnává se bez ohledu na velikost písmen. Prázdný zásobní truhly vypne                                               |
| `hire`      | ne      | název předmětu | žádný   | Najme volného pracovníka: klikni na něj pravým tlačítkem s tímto předmětem, bez plížení, a je tvůj a předmět se spotřebuje. Volný pracovník nepatří žádnému hráči ani týmu |
| `spawnCap`  | ne      | celé číslo     | `1`     | Kolik pracovníků smí jedna zakázka spawnovat u své truhly, když k ní žádný nepřijde. `0` nespawnuje žádného                                                                |

Klíče zakázky:

```json
{
  "job": "gather",
  "blocks": "forge:ores/iron",
  "wins": {
    "runs": "mypack:ore_done",
    "scriptFile": "scripts/ore_done.js",
    "args": { "bonus": 2 },
    "include": [ "scripts/lib/common.js" ]
  }
}
```

| Klíč         | Povinné           | Hodnota                              | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                              |
| ------------ | ----------------- | ------------------------------------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `job`        | ano               | `gather`, `mine`, `farm` nebo `haul` |         | `gather` a `mine` kopou bloky, které uvádí `blocks`, jako samotný blok nebo jako to, co dropne, všude, kde je jedna strana otevřená do vzduchu nebo k bloku, který není plná krychle. `farm` sklízí plně vyrostlé plodiny a každou znovu zasadí z jejích vlastních semen. `haul` nosí předměty, které uvádí `blocks`, z jiných truhel a kontejnerů do truhly zakázky |
| `blocks`     | ano, kromě `farm` | id tagu předmětů                     | žádný   | Co zakázka chce, jako tag předmětů, například `forge:ores/iron`, `minecraft:logs` nebo `forge:crops/wheat`. U zakázky `mine` se počítá i to, co dropne blok v tagu, takže `forge:ores/iron` se plní surovým železem. U zakázky `farm` omezuje sklízené plodiny na ty, které to dropují                                                                               |
| `area`       | ne                | celé číslo                           | `16`    | Jak daleko od truhly práce sahá, v blocích po každé ose                                                                                                                                                                                                                                                                                                              |
| `areaByTier` | ne                | seznam celých čísel                  | žádný   | Dosah podle úrovně sklizně nástroje pracovníka: první položka pro žádný nástroj nebo úroveň 0, pak jedna položka na úroveň a poslední položka pro každou úroveň za koncem. Přepíše `area`                                                                                                                                                                            |
| `deliver`    | ne                | `chest` nebo `self`                  | `chest` | `chest` přináší nasbírané do truhly zakázky. `self` to drží ve vlastním úložišti pracovníka a zakázka to počítá, jak se sbírá                                                                                                                                                                                                                                        |
| `limit`      | ne                | celé číslo                           | `64`    | Kolik předmětů zakázka chce, než se uzavře                                                                                                                                                                                                                                                                                                                           |
| `standing`   | ne                | celé číslo                           | `0`     | Nad `0` se zakázka nikdy neuzavře: drží v truhle tolik svých předmětů a pracuje, kdykoli jich je méně. `limit` se pak nečte                                                                                                                                                                                                                                          |
| `wins`       | ne                | id funkce nebo objekt                | žádný   | Spustí se jako každý hráč, kterého zakázka odměňuje, když se splní: hráč, který ji otevřel, nebo každý online člen týmu, pro který byla otevřena. Bere id funkce nebo objekt z tvaru výše nad touto tabulkou, viz [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici) v kapitole Ovládání                                                   |
| `points`     | ne                | celé číslo                           | `0`     | Body, které se připíšou každému odměněnému hráči, když je zakázka splněna, v každém cíli, který má `points.order` nastaveno na `true`. Zakázka, která se nikdy nesplní, nic neplatí                                                                                                                                                                                  |
| `loot`       | ne                | tabulka kořisti                      | žádná   | Tabulka kořisti, která se vylosuje jednou pro každého odměněného hráče, když je zakázka splněna. Předměty přijdou do jeho inventáře, nebo mu spadnou k nohám, když je plný                                                                                                                                                                                           |
| `workers`    | ne                | celé číslo                           | `1`     | Nejvíce pracovníků na zakázce najednou                                                                                                                                                                                                                                                                                                                               |
| `priority`   | ne                | celé číslo                           | `0`     | Nečinný pracovník vezme nejdřív otevřenou zakázku s nejvyšší prioritou, pak nejbližší                                                                                                                                                                                                                                                                                |
| `takers`     | ano               | seznam                               |         | Kdo na ní smí pracovat: název varianty, `team:<team>` pro kteréhokoli člena týmu skóre, nebo `tag:<tag>` pro kteroukoli entitu s tímto tagem                                                                                                                                                                                                                         |
| `sign`       | ne                | řetězec                              | žádný   | Slovo na prvním řádku cedule, které zakázku otevře, porovnává se bez ohledu na velikost písmen                                                                                                                                                                                                                                                                       |
| `speed`      | ne                | číslo                                | `1`     | Násobí rychlost kopání pracovníka. `2` kope dvakrát rychleji než hráč se stejným nástrojem                                                                                                                                                                                                                                                                           |
| `tool`       | ne                | druh nástroje                        | žádný   | Druh nástroje, například `pickaxe`, `axe`, `shovel` nebo `hoe`, který pravým kliknutím dá pracovníkovi tuto zakázku. Pracovník, jehož nástroj blok sklidit nedokáže, se vrátí k truhle pro nástroj tohoto druhu                                                                                                                                                      |

**Jak pracovník pracuje.** Varianta, kterou uvádí příjemce, nebo každá varianta, je-li některý příjemce tým nebo tag, hledá práci jednou za sekundu, dokud je nečinná. Vezme nejlepší otevřenou zakázku, jejíž truhla je v její oblasti plus 32 bloků, rezervuje si ji; rezervace zanikne, když přestane pracovat, a vydrží přes uložení a znovunačtení. Kopání trvá stejně dlouho jako hráči s nástrojem pracovníka, včetně Účinnosti, a Štěstěna a Hedvábný dotyk se počítají k dropům. To, co vykope, jde do jeho položek `storage`, má-li je varianta, jinak do vedlejší ruky, nikdy na zem. Když už nic neunese, dojde k truhle a vloží vše dovnitř. Každý blok nástroj opotřebuje a pracovník, jehož nástroj se rozbije, se vrátí k truhle pro další stejného druhu, nebo si na minutu odpočine, není-li žádný. Pracovník při smrti dropne svůj nástroj a to, co má v rukou, a jeho úložiště se rozsype jednou, jak to úložiště dělá vždy. `mobGriefing` ho nezastaví, protože o práci požádal hráč.

**Kdo pracuje pro koho.** Když je hráč, který zakázku otevře, v týmu skóre, berou ji jen pracovníci toho týmu. Jinak zakázka patří tomu hráči a pracovník patří prvnímu hráči, který mu dá práci, nástrojem, pomocí `hire` nebo převzetím zakázky toho hráče; od té chvíle pracuje jen na zakázkách tohoto hráče. Volný pracovník, kterého najme nebo mu dá nástroj hráč v týmu, se k tomu týmu přidá.

**Spawn u truhly.** Zakázka, která deset sekund neměla pracovníka, spawnuje jednoho ze svých příjemců mezi variantami vedle své truhly, nejvýše do `spawnCap` pro tu zakázku. Pracovník, kterého spawnuje, patří týmu nebo hráči zakázky.

## Expozice

*tvorové a nebezpečí*

`<namespace>/exposures/*.json`

Cesta k souboru je název nebezpečí a jeho zpráva o smrti pochází z klíče lang `death.attack.rdpl.<file name>`. Expozice se načítají, jen když je `load` nastaveno na `true` a `vanillaClients` na `false`.

Nebezpečí definované balíčkem: pojmenované bloky, předměty, dimenze, biomy, struktury, oblasti jeskyní a výšky vystavují hráče, kteří stojí poblíž těch bloků, nosí ty předměty nebo se zdržují v těch dimenzích, po úrovních, přičemž každá úroveň uplatňuje efekty a pravidelné poškození. Nebezpečí lze také chytit od okolních mobů a hráčů, nebo padat s deštěm ([Nákaza a počasí](#nákaza-a-počasí)). Jeden soubor definuje jedno nebezpečí; několik jich běží vedle sebe.

```json
{
  "blocks": [ "mypack:nuclear_waste=2", "mypack:uranium_ore" ],
  "items": [ "mypack:nuclear_waste" ],
  "dimensions": [ "minecraft:the_nether" ],
  "biomes": [ "minecraft:desert=2", "#minecraft:is_badlands" ],
  "structures": [ "minecraft:mansion", "#minecraft:village", "mypack:ruin=2" ],
  "caveRegions": [ "mypack:glowcave=2" ],
  "heights": [ "-64:0=2", "200:=1" ],
  "immunity": "mypack:antirad",
  "immuneItems": [ "mypack:hazmat_helmet", "mypack:hazmat_chest" ],
  "immuneTeams": [ "scientists" ],
  "onClear": "mypack:rad/clear",
  "scanInterval": 20,
  "range": 10,
  "sourcesForNextLevel": 4,
  "skipsCreative": true,
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": "mypack:rad/low", "damage": 4.0, "damageInterval": 160,
      "effects": [ { "potion": "minecraft:nausea", "duration": 0, "amplifier": 0, "ambient": false, "showParticles": false },
                   { "potion": "minecraft:hunger" } ] },
    { "effect": "mypack:radiation_2", "onEnter": "mypack:rad/high", "damage": 8.0, "damageInterval": 120,
      "effects": [ { "potion": "minecraft:nausea", "amplifier": 1 }, { "potion": "minecraft:hunger", "amplifier": 1 } ] }
  ]
}
```

`onClear` a `onEnter` každé úrovně berou také objektovou podobu, ukázanou tady s oběma:

```json
{
  "onClear": {
    "runs": "mypack:rad/clear",
    "scriptFile": "scripts/rad_clear.js",
    "args": { "sound": "mypack:geiger_off" }
  },
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": { "include": [ "scripts/lib/rad.js" ], "scriptFile": "scripts/rad_low.js" } }
  ]
}
```

| Klíč                  | Povinné        | Hodnota                                       | Výchozí               | Co dělá                                                                                                                                                                                                                                                            |
| --------------------- | -------------- | --------------------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blocks`              | jeden z deseti | seznam `block` nebo `block=level`             |                       | Bloky, které vystavují hráče stojícího poblíž. Bez úrovně znamená 1                                                                                                                                                                                                |
| `items`               | jeden z deseti | seznam `item` nebo `item=level`               |                       | Předměty, které vystavují hráče, jenž je nese nebo nosí                                                                                                                                                                                                            |
| `dimensions`          | jeden z deseti | seznam `dim` nebo `dim=level`                 |                       | Id dimenzí, které vystavují každého hráče v nich                                                                                                                                                                                                                   |
| `biomes`              | jeden z deseti | seznam `biome` nebo `biome=level`             |                       | Biomy, které vystavují každého hráče, jenž v nich stojí. `#` označuje značku biomu                                                                                                                                                                                 |
| `environments`        | jeden z deseti | seznam `environment` nebo `environment=level` |                       | Prostředí, která vystavují každého hráče v dimenzi, dokud jsou zapnutá, pojmenovaná tak, jak je pojmenuje soubor dimenze. Počítá se i `default`. Bez úrovně se bere 1                                                                                              |
| `structures`          | jeden z deseti | seznam `structure` nebo `structure=level`     |                       | Struktury, které vystavují hráče uvnitř nich. `#` označuje značku struktury. Struktura z balíčku platí do vzdálenosti `range` bloků                                                                                                                                |
| `caveRegions`         | jeden z deseti | seznam `region` nebo `region=level`           |                       | Oblasti jeskyní, které vystavují hráče v nich. Holý název převezme jmenný prostor tohoto souboru                                                                                                                                                                   |
| `heights`             | jeden z deseti | seznam `from:to=level`                        |                       | Pásma výšky Y, která vystavují hráče v nich. Nechte jednu stranu prázdnou, aby neměla žádný limit                                                                                                                                                                  |
| `levels`              | ano            | seznam úrovní                                 |                       | Žebříček závažnosti, první položka je úroveň 1. Hráč dostane nejvyšší úroveň, které kterýkoli zdroj dosáhne                                                                                                                                                        |
| `seasonDimension`     | ne             | id dimenze nebo `namespace:name`              | vlastní dimenze hráče | Dimenze, jejíž cyklus ročních období čte `seasons`. Když to vynecháte, čte se dimenze, ve které hráč je                                                                                                                                                            |
| `immunity`            | ne             | název lektvaru                                | žádný                 | Efekt, jehož nositel není vystaven vůbec                                                                                                                                                                                                                           |
| `immuneItems`         | ne             | seznam názvů předmětů                         | žádný                 | Subjekt, který nosí nebo drží kterýkoli z těchto předmětů (slot brnění i obě ruce), není vystaven vůbec, stejně jako u `immunity`. Uveďte jeden kus na každou část obleku; stačí jakýkoli jeden kus. Neznámý název předmětu se zaznamená jako chyba a ignoruje se. |
| `immuneTeams`         | ne             | seznam názvů týmů scoreboardu                 | žádný                 | Členové těchto týmů (soubory týmů balíčku nebo `/scoreboard teams`) nejsou vystaveni. Neznámý název týmu se nikdy neshoduje.                                                                                                                                       |
| `onClear`             | ne             | id funkce nebo objekt                         | žádný                 | Spustí se jako hráč, když jeho úroveň klesne na 0, včetně přepnutí do kreativního režimu. Bere id funkce nebo tvar objektu nad touto tabulkou, viz [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici) v kapitole Ovládání.               |
| `scanInterval`        | ne             | ticky                                         | `20`                  | Jak často se kontroluje okolí a inventář                                                                                                                                                                                                                           |
| `range`               | ne             | bloky                                         | `10`                  | Jak daleko sahá expozice bloku, jako koule                                                                                                                                                                                                                         |
| `sourcesForNextLevel` | ne             | celé číslo                                    | `0`                   | Tolik blízkých zdrojů jedné úrovně ji posune o úroveň dál. `0` to vypne                                                                                                                                                                                            |
| `skipsCreative`       | ne             | boolean                                       | `true`                | `true`: hráči v kreativním režimu a v režimu pozorovatele zůstanou nedotčeni. `false`: zasahuje je to také                                                                                                                                                         |

### Úrovně

*expozice*

| Klíč             | Povinné | Hodnota               | Výchozí | Co dělá                                                                                                                                                                                                                                            |
| ---------------- | ------- | --------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `effect`         | ano     | název lektvaru        |         | Efekt, který úroveň na hráči označuje. Jeho přítomnost spouští poškození, takže by měl být takový, který balíček pro toto nebezpečí definuje                                                                                                       |
| `damage`         | ne      | půlsrdce              | `0`     | Poškození uštědřené každých `damageInterval` ticků, dokud úroveň platí. Ignoruje zbroj                                                                                                                                                             |
| `damageInterval` | ne      | ticky                 | `160`   | Jak často poškození dopadne                                                                                                                                                                                                                        |
| `effects`        | ne      | seznam efektů         | žádný   | Další efekty uplatněné současně, ve stejném tvaru jako u typů lektvarů. Bez `duration` se řídí oknem skenování                                                                                                                                     |
| `onEnter`        | ne      | id funkce nebo objekt | žádný   | Spustí se jako hráč pokaždé, když se úroveň změní na tuto, nahoru nebo dolů. Bere id funkce nebo tvar objektu uvedený nad tabulkou expozice, viz [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici) v kapitole Ovládání. |

Imunita má tři podoby a každá z nich nechá nositele nevystaveného: lektvar `immunity`, jeden z předmětů `immuneItems` nošených nebo držených, nebo členství v jednom z týmů `immuneTeams`. Změna úrovně spustí `onEnter` nové úrovně (id funkce, nebo objektová podoba), nebo `onClear`, klesne-li úroveň na 0. Funkce běží s oprávněním úrovně 2 a @s je hráč, až poté, co se použije značkový efekt úrovně. První kontrola po připojení nastaví počáteční úroveň bez spuštění, takže hráč, který se přihlásí už vystaven, nespustí nic, dokud se úroveň nezmění, a respawn úroveň zachová. Stejná změna také spouští spouštěč karty `exposure_level`.

Efekty úrovně trvají o něco déle než do dalšího skenování, takže když hráč odejde, vyprchají samy. Zpráva o smrti způsobené poškozením z expozice se čte z `death.attack.rdpl.<file name>`, což zajišťují lang soubory balíčku.

Zdroj, který platí u hráčových nohou, se ověřuje při každé kontrole, takže přestane působit, jakmile hráč místo opustí.

### Nákaza a počasí

*expozice*

Dva další zdroje, zapsané ve stejném souboru. Nositelé a vystavení nositelé předávají nebezpečí okolním příjemcům a déšť nebo bouřka vystavují hráče, na které padají.

```json
{
  "carriers": [ "minecraft:zombie_villager=2" ],
  "contagious": true,
  "catchers": [ "minecraft:player", "minecraft:villager" ],
  "contagionRange": 4,
  "contagionChance": 0.1,
  "contagionDuration": 1200,
  "weather": [ "rain", "thunder=2" ],
  "weatherDimensions": [ "minecraft:overworld" ],
  "levels": [ { "effect": "mypack:sickness_1", "damage": 1.0 }, { "effect": "mypack:sickness_2", "damage": 2.0, "damageInterval": 80 } ]
}
```

| Klíč                | Povinné        | Hodnota                             | Výchozí            | Co dělá                                                                                                                    |
| ------------------- | -------------- | ----------------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------- |
| `carriers`          | jeden z deseti | seznam `entity` nebo `entity=level` |                    | Moby, nebo `minecraft:player`, které nebezpečí vždy předávají na dané úrovni. Bez úrovně platí 1                           |
| `contagious`        | ne             | boolean                             | `false`            | `true`: každý vystavený předává nebezpečí na úrovni, kterou drží. `false`: nešíří se                                       |
| `catchers`          | ne             | seznam názvů entit                  | `minecraft:player` | Kdo se může nakazit. Mob se nakazí jen od nositelů, nikdy z bloků, předmětů ani počasí                                     |
| `contagionRange`    | ne             | bloky                               | `4`                | Jak daleko nositel dosáhne, jako koule                                                                                     |
| `contagionChance`   | ne             | `0` až `1`                          | `0.1`              | Šance, že se při každém skenování nositele nakazí každý příjemce v dosahu                                                  |
| `contagionDuration` | ne             | ticky                               | `1200`             | Jak dlouho nakažené nebezpečí drží získanou úroveň. Nová nákaza spustí čas znovu                                           |
| `weather`           | jeden z deseti | seznam `kind` nebo `kind=level`     |                    | `rain` vystavuje hráče, na kterého prší: otevřená obloha nad hlavou v biomu, kde prší. `thunder` platí během bouře         |
| `weatherDimensions` | ne             | seznam `dim`                        | každá dimenze      | Id dimenzí, kde počasí vystavuje                                                                                           |
| `inDimensions`      | ne             | seznam `dim`                        | každá dimenze      | Id dimenzí nebo `namespace:name` souboru dimenze z balíčku. Když je nastaveno, soubor ukazuje hráče jen v těchto dimenzích |

Nakažené nebezpečí se ve skenování počítá jako další zdroj, vyhrává nejvyšší úroveň jako u každého jiného, a chrání proti němu i `immunity`. Nic se nešíří, dokud jsou `contagionRange` a `contagionChance` nad `0` a soubor nepojmenuje `carriers` nebo nenastaví `contagious`; moby se sledují jen tehdy, když to nějaký soubor požaduje.

---

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](04-crafting-loot-and-trade.md) · [Další →](06-the-world-1.md)
