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
  "fleesLight": 0,
  "followsPlayers": 0,
  "teleportsWhenHit": 0,
  "pulls": false,
  "pullReload": 5,
  "pullPower": 1.0,
  "pullItem": "minecraft:ender_pearl",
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

| Klíč              | Povinné | Hodnota                               | Výchozí                 | Co dělá                                                                                                                                                                                        |
| ----------------- | ------- | ------------------------------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entity`          | ano     | `namespace:name`                      | žádný                   | Entita, na které se staví. Libovolná z jakéhokoli módu, pokud přijímá obyčejný konstruktor světa                                                                                               |
| `name`            | ne      | řetězec                               | žádný                   | Jméno, které nese ve světě, ve zprávách o smrti a na svém vejci                                                                                                                                |
| `showName`        | ne      | boolean                               | `false`                 | `true`: zobrazit jméno, aniž by se na ni hráč díval. `false`: jméno se nezobrazí                                                                                                               |
| `profession`      | ne      | `namespace:name`                      | náhodné                 | U vesničana obchod, který provozuje                                                                                                                                                            |
| `dialog`          | ne      | řetězec                               | žádný                   | Dialog jako `namespace:name`, který pravý klik na entitu otevře. [Dialogy](08-game-modes.md#dialogy)                                                                                           |
| `baby`            | ne      | boolean nebo 0.0 až 1.0               | `false`                 | Jak často se zrodí mladá a zůstane taková. `true` je vždy, číslo je takový podíl z nich. `false`: žádná se nezrodí mladá                                                                       |
| `becomes`         | ne      | seznam                                | žádný                   | Jiné varianty, na které se tato může při zrození proměnit, podle váhy. Viz níže                                                                                                                |
| `egg`             | ne      | boolean nebo objekt                   | `true`                  | `true`: spawnovací vejce, obarvené jako vejce entity, kterou kopíruje. `{ "primary": "AABBCC", "secondary": "112233" }` zvolí vlastní barvy, `false`: vejce se vynechá                         |
| `egg.primary`     | ne      | řetězec                               | barva kopírované entity | Hexadecimální barva základu vejce, například `AABBCC`. Pokud chybí, vejce si ponechá barvu základu entity, kterou varianta kopíruje                                                            |
| `egg.secondary`   | ne      | řetězec                               | barva kopírované entity | Hexadecimální barva skvrn vejce, například `112233`. Pokud chybí, vejce si ponechá barvu skvrn entity, kterou varianta kopíruje                                                                |
| `creativeTab`     | ne      | název tabu                            | `spawn_eggs`            | Tab, ve kterém je vejce vypsané                                                                                                                                                                |
| `becomes.variant` | ano     | řetězec                               | žádný                   | V položce `becomes` zapsané jako objekt varianta, na kterou se změní, podle jejího registračního názvu. Položka může být i jen tento název. Ta, která nepojmenuje žádnou variantu, se přeskočí |
| `keepsBaseBaby`   | ne      | boolean                               | `false`                 | `true`: spustí se i vlastní losování mláděte u základu. `false`: varianta založená na zombie se zrodí mladá, jen jak říká `baby`, bez dítěte z vlastního losování zombie a bez kuřecího jezdce |
| `requires`        | ne      | seznam id módů nebo namespaců balíčků | žádný                   | Varianta se vynechá, pokud nejsou přítomny všechny                                                                                                                                             |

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

| Klíč         | Povinný | Hodnota                                | Výchozí        | Co dělá                                                                                                                                                          |
| ------------ | ------- | -------------------------------------- | -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `texture`    | ne      | `namespace:textures/entity/<file>.png` | žádný          | Vlastní skin, rozložený stejně jako u entity, kterou kopíruje                                                                                                    |
| `leftHanded` | ne      | boolean                                | `false`        | `true`: drží zbraň v druhé ruce. `false`: ne                                                                                                                     |
| `glowing`    | ne      | boolean                                | `false`        | `true`: obrys vidět skrz zdi. `false`: ne                                                                                                                        |
| `invisible`  | ne      | boolean                                | `false`        | `true`: nevykresluje se, ačkoli její výbava ano. `false`: vykresluje se                                                                                          |
| `scale`      | ne      | desetinné číslo                        | `1.0`          | Jak velká se vykresluje a jak velký je její hitbox                                                                                                               |
| `angryScale` | ne      | desetinné číslo                        | `scale`        | Velikost, na kterou se nafoukne, dokud má koho napadnout, a tři sekundy poté, co o cíl přijde                                                                    |
| `width`      | ne      | desetinné číslo                        | jako u základu | Šířka jejího hitboxu před použitím `scale`                                                                                                                       |
| `height`     | ne      | desetinné číslo                        | jako u základu | Výška jejího hitboxu před použitím `scale`                                                                                                                       |
| `bright`     | ne      | boolean                                | `false`        | `true`: vykresluje se na plné světlo, ať stojí kdekoli, jako v poledním slunci, takže ji nikdy nezatemní noc, stín ani jeskyně. `false`: osvětlí se jako obvykle |
| `hideArmor`  | ne      | boolean                                | `false`        | `true`: nosí brnění, aniž by se vykreslovalo. `false`: brnění se vykresluje                                                                                      |
| `hideHeld`   | ne      | boolean                                | `false`        | `true`: totéž pro to, co drží. `false`: vykresluje se                                                                                                            |
| `tint`       | ne      | hexadecimální barva                    | žádný          | Obarví entitu při vykreslení                                                                                                                                     |
| `tintParts`  | ne      | seznam `body`, `armor`, `held`         | `["body"]`     | Kterých částí se odstín týká                                                                                                                                     |

`scale` mění model i hitbox na obou stranách, takže co vidíš, to můžeš trefit. Tvor, který si mění velikost sám, rostoucí zvíře nebo zombie, která je dítě, se škáluje kolem velikosti, kterou si zvolil, takže se oba nepotírají. `angryScale` ji nafoukne, dokud má cíl, a vrátí na `scale`, když o něj přijde. Protože se klientovi nikdy neřekne, co tvor loví, nese tuto zprávu příznak sprintu; nastavuje se u varianty, která používá `angryScale`, a u ničeho jiného, takže mód čtoucí sprint u tvých variant uvidí, že se mění. Růst pod nízkým stropem je možný, stejně jako u rostoucího slizounu, proto rozdíl drž mírný.

`texture` se naváže místo té, kterou by entita normálně používala, ať dědí jakýkoli renderer, takže funguje pro entity z módů stejně jako pro entity vanilly. Musí odpovídat modelu, na který se kreslí, protože model je modelem základní entity: je to skin, ne nový tvar. Vrstvy si ponechávají vlastní textury, takže brnění stále vypadá jako brnění i na zombie s novým skinem.

Brnění se vykresluje jen na entitě, jejíž renderer má vrstvu brnění, tedy na humanoidních mobech a vesničanech. Varianta krávy nebo pavouka může nést brnění a dostane jeho ochranu, ale nic ho nevykreslí, takže `armor` pod `attributes` je obvykle uspořádanější způsob, jak takového tvora zpevnit. `hideArmor` je pro opačný případ: humanoid, který má mít brnění ve svých slotech, kvůli ochraně nebo kvůli módu, který je čte, aniž by bylo vidět.

### Jeho zvuky

*varianty entit*

| Klíč          | Povinné | Hodnota | Výchozí        | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------- | ------- | ------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `sounds`      | ne      | objekt  | jako u základu | `ambient`, `hurt` a `death`, každý zaregistrovaná zvuková událost, přičemž název z 1.12.2 se stále čte, viz [názvy zvuků](11-reference.md#seznamy-hodnot). Tři další, pro které nemá základní zvuk: `target` se přehraje jednou pokaždé, když si vezme cíl, a `explode` je to, jak zní jeho výbuch, ať už se vyhodí do vzduchu pomocí `explodes`, nebo hází TNT pomocí `throws`. `throw` se přehraje, když cokoli hází pomocí `throws`, místo hodu sněhovou koulí nebo syčení doutnáku u TNT. `targetVaries` posune každé přehrání `target` nahoru nebo dolů o náhodnou hodnotu v rozsahu tolika půltónů, takže `3` se vychyluje o čtvrt oktávy na obě strany; `0` ho přehraje tak, jak je. Zvuk výbuchu se ozve místo vlastního zvuku hry |
| `soundVolume` | ne      | číslo   | `1.0`          | Jak hlasité ty zvuky jsou                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `soundPitch`  | ne      | číslo   | `1.0`          | Jak vysoko se přehrávají. Pod 1 je hlubší, nad 1 pisklavější                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `silent`      | ne      | boolean | `false`        | `true`: nevydává žádný zvuk. `false`: vydává obvyklé zvuky                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

### Zdraví, poškození a efekty

*varianty entit*

| Klíč                | Povinné | Hodnota                                           | Výchozí        | Co dělá                                                                                                                                                                                                                                                                            |
| ------------------- | ------- | ------------------------------------------------- | -------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `immuneTo`          | ne      | seznam typů poškození                             | žádný          | Poškození, které odmítá, podle názvů z 1.12.2, `fall`, `drown`, `explosion`, `explosion.player`, `magic`, `indirectMagic`, `mob`, `player`, `inWall` a dalších, nebo podle id typu poškození. Viz [typy poškození](11-reference.md#seznamy-hodnot)                                 |
| `fallDamage`        | ne      | desetinné číslo                                   | `1.0`          | Násobí poškození, které způsobí pád. `0` poškození pádem odebere                                                                                                                                                                                                                   |
| `absorption`        | ne      | desetinné číslo                                   | `0`            | Srdce navíc nad její zdraví                                                                                                                                                                                                                                                        |
| `creatureAttribute` | ne      | `undefined`, `undead`, `arthropod` nebo `illager` | jako u základu | Za co se počítá, takže Smite a léčivé lektvary s ní zacházejí odpovídajícím způsobem                                                                                                                                                                                               |
| `effects`           | ne      | seznam objektů                                    | žádný          | Efekty, které má vždy: `{ "potion": "minecraft:strength", "amplifier": 1 }`                                                                                                                                                                                                        |
| `fireproof`         | ne      | boolean                                           | `false`        | `true`: nikdy nechytí oheň, takže ji oheň ani láva nikdy nezraní a na denním světle nehoří. `false`: může chytit oheň                                                                                                                                                              |
| `invulnerable`      | ne      | boolean                                           | `false`        | `true`: nedostává poškození od ničeho kromě prázdnoty a kreativního režimu. `false`: poškození dostává jako obvykle                                                                                                                                                                |
| `attributes`        | ne      | objekt                                            | žádný          | `maxHealth`, `movementSpeed`, `attackDamage`, `attackSpeed`, `knockbackResistance`, `followRange`, `armor`. Atribut, který entita normálně nemá, jí je dán. `attackSpeed` je počet úderů za sekundu u bojovníka na blízko, `1` tak, jak ho má hra, takže `2` udeří dvakrát častěji |
| `hurtResistance`    | ne      | celé číslo, ticky                                 | `20` ze hry    | Jak dlouho po zásahu ji nelze znovu zranit. Údery rychlejší než polovina této hodnoty se ztrácejí, takže rychlý útočník chce cíl s menší hodnotou                                                                                                                                  |
| `ignoresEffects`    | ne      | seznam názvů efektů                               | žádný          | Efekty, které se na ni nikdy neuchytí, ať je uplatní kdokoli nebo cokoli: zásah, výbuch lektvaru, maják, šíp, `/effect`. `all` odmítne každý efekt, takže varianta začíná s čistým štítem. Její vlastní `effects` se na ni stále nasadí                                            |

### Pohyb

*varianty entit*

| Klíč             | Povinné | Hodnota                | Výchozí        | Co dělá                                                                                                                                                                                                                                                                                         |
| ---------------- | ------- | ---------------------- | -------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `jumpMultiplier` | ne      | desetinné číslo        | `1.0`          | Násobí rychlost jejího skoku. Výška roste rychleji než hodnota, takže `2.0` skočí zhruba třiapůlkrát výš než entita, kterou kopíruje, a `0.5` zhruba na třetinu její výšky                                                                                                                      |
| `maxFallHeight`  | ne      | celé číslo             | jako u základu | Jak hluboko je ochotna sestoupit při hledání cesty                                                                                                                                                                                                                                              |
| `noAI`           | ne      | boolean                | `false`        | `true`: stojí tam, kam je postavena, a nedělá nic. `false`: chová se jako obvykle                                                                                                                                                                                                               |
| `leashable`      | ne      | boolean                | `false`        | `true`: lze ji vést na vodítku, i když to entita, kterou kopíruje, nikdy neuměla. `false`: vést ji lze jen tak, jak to umí entita, kterou kopíruje                                                                                                                                              |
| `steerable`      | ne      | boolean                | `false`        | `true`: lze ji řídit, když se na ní jede. `false`: řídit ji nelze                                                                                                                                                                                                                               |
| `pathPriorities` | ne      | objekt                 | žádný          | Čím bude procházet, jako `WATER`, `LAVA`, `DANGER_FIRE`, `DOOR_WOOD_CLOSED` a ostatní herní typy cest, každý číslo, kde záporné znamená nikdy. `DANGER_CACTUS` a `DAMAGE_CACTUS` z 1.12.2 se čtou jako `DANGER_OTHER` a `DAMAGE_OTHER`, kam tato verze řadí kaktus spolu s keři sladkých bobulí |
| `stepHeight`     | ne      | desetinné číslo, bloky | jako u základu | Jak vysoký schod vyjde bez skoku                                                                                                                                                                                                                                                                |
| `climbs`         | ne      | boolean                | jako u základu | `true`: leze po každé zdi, do které narazí, jako pavouk, ať je její základ jakýkoli. `false`: neleze po ničem, ani po žebříku, a pavouk zůstane na zemi                                                                                                                                         |
| `teleports`      | ne      | boolean                | `true`         | Zda se enderman nebo shulker smí teleportovat. `true`: smí. `false`: zůstává, kde stojí, i na denním světle a ve vodě                                                                                                                                                                           |
| `walks`          | ne      | boolean                | `false`        | `true`: králík chodí jako ostatní zvířata místo pohybu po skocích. `false`: pohybuje se po skocích. Čte to jen králík                                                                                                                                                                           |

### Voda

*varianty entit*

| Klíč                 | Povinný | Hodnota         | Výchozí | Co dělá                                                                                                                                                                                                                                                              |
| -------------------- | ------- | --------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breathesUnderwater` | ne      | boolean         | `false` | `true`: nikdy se neutopí a klesne ke dnu, kde chodí, místo aby plaval k hladině. Na zemi se stále orientuje, takže hluboká voda, ze které nevyjde, ho udrží. `false`: nic z toho neplatí                                                                             |
| `swims`              | ne      | boolean         | `false` | `true`: pohybuje se vodou jako chobotnice nebo strážce a nikdy se neutopí. Cestu hledá vodou, ne po zemi, takže patří do vody a mimo ni uvízne. `false`: nic z toho neplatí                                                                                          |
| `amphibious`         | ne      | boolean         | `false` | `true`: chodí po souši a ve vodě plave správně, přičemž při vstupu do vody a výstupu z ní mění způsob hledání cesty. Nikdy se neutopí. Cokoli pronásledoval, zapomene na okraji vody, takže pokaždé, když ho překročí, na chvíli zaváhá. `false`: nic z toho neplatí |
| `waterSlowdown`      | ne      | desetinné číslo | `0.8`   | Jak moc ji voda zpomaluje. Vyšší je rychlejší                                                                                                                                                                                                                        |

### Boj

*varianty entit*

| Klíč            | Povinné | Hodnota                | Výchozí              | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| --------------- | ------- | ---------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hostile`       | ne      | boolean                | `false`              | `true`: útočí na to, k čemu dosáhne, a brání se, když je zraněna. Nepřátelská varianta se pro hru počítá za monstrum, ať je její základ jakýkoli, takže ji drží limit monster. Mírná obtížnost ji odstraní, jen když je její základ monstrum; jakýkoli jiný základ zůstane, ale nemůže tam hráče zranit. Zahodí úkoly zvířat, se kterými základ přišel: rozmnožování, lákání, následování rodiče, majitele nebo vlastního druhu, sezení. `false`: neútočí na to, k čemu dosáhne |
| `targets`       | ne      | seznam názvů entit     | hráč                 | Co hledá, dokud je nepřátelská. `minecraft:player` se chápe, i když hráč není zaregistrovaná entita                                                                                                                                                                                                                                                                                                                                                                             |
| `attackReach`   | ne      | desetinné číslo, bloky | podle její velikosti | Jak daleko sahá úder na blízko. Hra sahá dvojnásobek šířky, a proto zvětšený tvor zasáhne z větší dálky; toto to nastaví přímo                                                                                                                                                                                                                                                                                                                                                  |
| `knockback`     | ne      | desetinné číslo        | `0.4` u základu      | Jak silně její údery odhazují. `0` neodhazuje vůbec                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `hitEffects`    | ne      | boolean                | `true`               | Zda na to, co zasáhne, nasadí efekt, který nasazuje entita, kterou kopíruje: wither u wither kostlivce, jed u jeskynního pavouka, hlad u husku. `true`: nasadí. `false`: zasahuje jen poškozením                                                                                                                                                                                                                                                                                |
| `hitFire`       | ne      | boolean                | `true`               | Zda zapálí to, co zasáhne, když by to udělala entita, kterou kopíruje: hořící zombie, ohnivá koule blaze. `true`: zapálí. `false`: nic, co udělá, nezačne oheň na jejím cíli                                                                                                                                                                                                                                                                                                    |
| `passive`       | ne      | boolean                | `false`              | `true`: zastaví ji v útoku na cokoli, ať se normálně chová jakkoli. `false`: útočí jako obvykle                                                                                                                                                                                                                                                                                                                                                                                 |
| `threatLeast`   | ne      | celé číslo             | `0`                  | Nejnižší pásmo hrozby, ve kterém musí stát hráč nebo jiný nositel do 128 bloků, než se varianta spawnuje přirozeně. `0` se spawnuje jako obvykle                                                                                                                                                                                                                                                                                                                                |
| `threatHostile` | ne      | celé číslo             | `0`                  | Nejnižší pásmo hrozby, ve kterém musí hráč stát, než za ním varianta vyrazí sama. Pod ním je varianta k tomuto hráči mírná, ačkoli se stále brání, když ji udeří. `0` útočí jako obvykle                                                                                                                                                                                                                                                                                        |

`hostile` také odebere chování, které tvora nutilo utíkat: zvíře, které se hráčům vyhýbalo nebo panikařilo při zranění, nedělá ani jedno, jakmile je nepřátelské, protože jinak by utíkalo před tím, na co má útočit. Vyžaduje entitu, která chodí po zemi, protože používá stejné chování útoku, jaké vanilla dává svým vlastním mobům. Létající nebo plavající základ se zaloguje a nechá být. `passive` působí šířeji, ale zasahuje jen chování postavené tak, jak ho staví vanilla; mód, jehož nepřátelství je zapsáno v jeho vlastním ticku nebo kódu poškození, není něco, co by balíček mohl vymluvit.

### Výbava, dropy a zkušenosti

*varianty entit*

| Klíč                 | Povinné | Hodnota                     | Výchozí        | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| -------------------- | ------- | --------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `lootTable`          | ne      | `namespace:entities/<name>` | jako u základu | Co z ní padá. Bez toho padá to, co padá z entity, kterou kopíruje                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `experience`         | ne      | celé číslo                  | jako u základu | Kolik zkušeností z ní padá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `collectsExperience` | ne      | boolean                     | `false`        | `true`: sbírá zkušenosti jako hráč: koule do osmi bloků k ní plují a berou se dotykem, Oprava na její výbavě se uplatní jako první a body se skládají do úrovní na hráčově vlastní křivce, zachované na mobovi přes uložení. To, co zabije, dropne své zkušenosti, jako by zabití provedl hráč, blok, který rozbije její úkol `digs`, dropne vlastní zkušenosti bloku a losování zkušeností z `block_drops` připadne i jí. Při smrti dropne sedm za úroveň až do sta, ledaže je `keepInventory` na `true`. Cíle s kritériem `xp` nebo `level` nesou její celkovou hodnotu a úroveň na řádku pojmenovaném jejím UUID, takže je funkce čte pomocí `execute if score` nebo selektoru `scores={<objective>=N..}`. Své úrovně utrácí za práci s kovadlinou jako hráč, viz [Práce s kovadlinou](04-crafting-loot-and-trade.md#práce-s-kovadlinou). `false`: nesbírá zkušenosti |
| `dropChance`         | ne      | 0 až 1                      | `0`            | Jak pravděpodobné je, že každý kus výbavy dropne                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `picksUpLoot`        | ne      | boolean                     | `false`        | `true`: sbírá to, přes co přejde. `false`: nesbírá nic                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `equipment`          | ne      | objekt                      | žádný          | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, každý název předmětu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |

Varianta dropuje to, co dropuje entita, kterou kopíruje, protože tabulka kořisti je pevně v kódu té entity a nehledá se podle názvu. `lootTable` ji nasměruje na tvou vlastní tabulku, kterou pak dodáš v `loot_tables/entities/<name>.json` jako každou jinou.

### Zvláštní chování

*varianty entit*

| Klíč               | Povinný | Hodnota             | Výchozí                 | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------------ | ------- | ------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `digs`             | ne      | boolean             | `false`                 | `true`: prokope se vším, co stojí mezi ním a jeho cílem, nástrojem v ruce: lopatou hlínou, pískem a štěrkem, krumpáčem kamenem, sekerou dřevem, a jen tím, co materiál toho nástroje dokáže rozbít, takže dřevěný krumpáč nikdy neotevře železnou rudu a obsidián neotevře nic kromě diamantu. Blok trvá tak dlouho, jak by trval hráči s tím nástrojem, dropne, co by dropnul, a nástroj se opotřebuje. Nástroj mu dej pomocí `equipment`; holýma rukama nekope nic a nekope nic tam, kde je `mobGriefing` na `false`. Nikdy nehledá cestu kolem: s cílem jde přímo na něj a prokope, co mu stojí v cestě, a kde nástroj blok neotevře, stojí a tlačí. Vyžaduje `hostile`. Své cíle bere, aniž by je musel vidět, protože to, k čemu se prokopává, je ze své podstaty za něčím. `false`: nekope |
| `fleesLight`       | ne      | 0 až 15             | `0`                     | Uteče na tmavší místo, kdykoli je světlo tam, kde stojí, na této úrovni nebo výše, včetně denního světla. Pochodeň dává 14 vedle sebe a o jeden méně na každý blok. `0` nikdy neutíká před světlem. Není-li v dosahu tmavší místo, zůstane stát na místě                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `followsPlayers`   | ne      | celé číslo, bloky   | `0`                     | Jde za nejbližším hráčem v režimu přežití nebo dobrodružství v rámci svého dosahu sledování a zastaví se o tolik bloků dál, přitom ho sleduje. S `fleesLight` čeká na okraji světla, místo aby do něj vešel. Jakmile má cíl k boji, přestane sledovat. `0` nikdy nesleduje                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `teleportsWhenHit` | ne      | celé číslo, bloky   | `0`                     | Nelze mu ublížit: každý zásah, oheň, pád nebo jiná újma nic neudělá. Když ho někdo udeří, teleportuje se až o tolik bloků daleko. Odstranit ho jde jen `/kill` a prázdnota. Funguje bez ohledu na `teleports`. `0` vypíná                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `pulls`            | ne      | boolean             | `false`                 | `true`: hodí ruku po hráči, který je od něj 4 bloky až do svého dosahu sledování a kterého vidí. Ruka, která hráče zasáhne, ho k němu přitáhne a nezpůsobí žádné poškození; ruka, která trefí blok, zmizí. Míří na svůj cíl, a když žádný nemá, na hráče, za kterým jde, proto potřebuje `hostile` nebo `followsPlayers`. `false`: ruku nehází                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `pullReload`       | ne      | celé číslo, sekundy | `5`                     | Čas mezi hody rukou                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `pullPower`        | ne      | desetinné číslo     | `1.0`                   | Jak silně ruka táhne. Při `1.0` hráč deset bloků daleko přistane zhruba u jeho nohou; přitažení nikdy nezpůsobí poškození pádem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `pullItem`         | ne      | název předmětu      | `minecraft:ender_pearl` | Předmět, který představuje letící ruku. Dejte balíčku předmět s texturou ruky a pojmenujte ho zde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `throws`           | ne      | boolean             | `false`                 | `true`: háže to, co drží, na svůj cíl z dálky, a je-li to TNT, zapálí ho a ustoupí. Vyžaduje `hostile`. `false`: nic nehází                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `throwAmmo`        | ne      | celé číslo          | žádný                   | Kolik toho má k hození. Vynecháno, nikdy mu nedojde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `throwReload`      | ne      | celé číslo, sekundy | ticky `explosionFuse`   | Jak dlouho zůstává jeho ruka prázdná, než sáhne po dalším, v sekundách. Bez nastavení čeká tolik ticků jako `explosionFuse` (30 ticků, 1,5 sekundy, pokud není `explosionFuse` nastaveno)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `throwRetreat`     | ne      | celé číslo, sekundy | ticky `explosionFuse`   | Jak dlouho se po hodu drží stranou, než se vrátí, v sekundách. Bez nastavení se drží stranou tolik ticků jako `explosionFuse` (30 ticků, 1,5 sekundy, pokud není `explosionFuse` nastaveno)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `throwPower`       | ne      | desetinné číslo     | `1.0`                   | Jak silně hází. Zdvojnásobení zhruba zdvojnásobí dosah                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `throwArc`         | ne      | desetinné číslo     | `0.35`                  | Jak vysoko vrhá. Vyšší visí déle, blízko nuly je plochý hod, pod nulou hází dolů                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `throwReturns`     | ne      | boolean             | `false`                 | `true`: to, co hodí, letí jako trojzubec: zasáhne za `attackDamage` varianty, nebo za 8 u základu bez něj, a pak se vrátí zpět do jeho ruky, jako ho Věrnost vrací trojzubci. Nikdy se nespotřebuje a míří se na cíl tak, jak míří kostlivec, rychleji s `throwPower` a s menším rozptylem na vyšších obtížnostech, a vrhač během letu stojí na místě, takže se na něj `throwAmmo`, `throwReload`, `throwRetreat` a `throwArc` nevztahují. TNT se hází jako vždy. `false`: hozená věc se nevrací                                                                                                                                                                                                                                                                                                 |
| `explodes`         | ne      | boolean             | `false`                 | `true`: vyhodí se do vzduchu vedle svého cíle jako creeper. Vyžaduje `hostile`. `false`: nevyhodí se                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `explosionPower`   | ne      | číslo               | `3.0`                   | Jak velký je výbuch. Creeper má 3, TNT má 4. Na základu creepera nebo ghasta zápis tohoto klíče nebo `explosionFuse` nastaví i vlastní výbuch základu bez `explodes`: velikost výbuchu a doutnák creepera, ohnivou kouli ghasta, každé v celých číslech, takže ghast, kterému je dáno jen `explosionFuse`, vybuchuje na 3 místo svého vlastního 1                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `explosionFuse`    | ne      | celé číslo, ticky   | `30`                    | Jak dlouho syčí, než vybuchne, a vlastní doutnák základu creepera                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `explosionFire`    | ne      | boolean             | `false`                 | `true`: zanechává požáry. `false`: nezanechává                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `charges`          | ne      | boolean             | `false`                 | `true`: řítí se na svůj cíl z dálky a při dotyku zasáhne silným odhozením, jako pustošič, pak odpočívá před dalším náběhem. Vyžaduje `hostile`. `false`: neřítí se                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `pounces`          | ne      | boolean             | `false`                 | `true`: skrčí se a pak skočí na svůj cíl obloukem a při dopadu udeří, jako liška. Vyžaduje `hostile`. `false`: neskáče                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `sniffs`           | ne      | celé číslo, bloky   | `0`                     | Slyší hráče pohybující se v tomto okruhu bloků, ať jsou za zdí nebo ne, a jde tam, kde je slyšel; plížícího se nebo stojícího hráče neslyší a toho, koho pak uvidí, se stane jeho cílem. `0` neposlouchá. Vyžaduje `hostile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `fleesWhenHurt`    | ne      | 0.0 až 1.0          | `0`                     | Přeruší boj a uteče před tím, s kým bojuje, dokud je jeho zdraví pod tímto zlomkem, a vrátí se, jakmile je nad ním. `0` nikdy neuteče. Vyžaduje `hostile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `sleepsByDay`      | ne      | boolean             | `false`                 | `true`: ve dne najde stín a stojí tam do noci nebo dokud na něj něco nezaútočí. Dokud odpočívá, leží na boku. `false`: ve dne neodpočívá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `home`             | ne      | celé číslo, bloky   | `0`                     | Drží se v tomto počtu bloků kolem místa, kde poprvé stál, bloumá uvnitř a vrací se, když zabloudí. `0` se toulá volně                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `patrols`          | ne      | boolean             | `false`                 | `true`: prochází krajinu v dlouhých etapách s ostatními svého druhu, kteří následují vůdce, jako hlídka pillagerů. Skupina, která se spawnuje společně, si zvolí jednoho vůdce; ostatní se drží několik bloků od něj, a když vůdce zvolí cíl, zvolí ho všichni. Následovník, který o vůdce přijde, se ujme vedení sám. Vyžaduje `hostile`. `false`: nehlídkuje                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `swoops`           | ne      | boolean             | `false`                 | `true`: krouží nad svým cílem a střemhlav se jím prožene, přičemž při průletu udeří, jako fantom. Varianta dostane létajícího pomocníka, takže při lovu létá a v klidu přistane na zemi; potřebuje základ, který je tvor, například papoušek, ale netopýr ne. Vyžaduje `hostile`. `false`: nepikíruje                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `gusts`            | ne      | boolean             | `false`                 | `true`: navine se a vypustí na svůj cíl z dálky poryv větru, který vše poblíž cíle odhodí zpět a nahoru, jako větrná střela breeze. Vyžaduje `hostile`. `false`: nevypouští poryv větru                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `gustPower`        | ne      | desetinné číslo     | `1.5`                   | Jak silně poryv odhazuje. Zásah od moba má 0.4, silné kouzlo odhození asi 1                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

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
  "sounds": { "throw": "minecraft:entity.ender_dragon.flap" },
  "spawns": [ { "creatureType": "monster", "weight": 20, "min": 1, "max": 1 } ],
  "biomes": [ "minecraft:plains" ]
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

## Úkoly

*varianty entit*

| Klíč    | Povinný | Hodnota | Výchozí | Co dělá                                                                                                                                         |
| ------- | ------- | ------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `tasks` | ne      | seznam  | žádný   | Jakýkoli úkol, který hra má, přidaný k variantě podle jména s prioritou dle tvé volby, nebo odebraný z toho, co měla její základna. Seznam níže |

**Jakýkoli úkol, který hra má.** Klíče výše jsou vlastní chování RDPL. `tasks` sahá za ně ke všem úkolům, které používá sama vanilla, na jakémkoli základu: položka je objekt, který uvádí `task` a jeho `priority` plus cokoli, co ten úkol čte; název za `-` zahodí každý úkol toho druhu, který základ měl. Priority běží od 0 jako první a vanilla si ponechává své mezi 1 a 8, takže úkol na 0 vyhraje nad vším, co základ dělá, a úkol na 9 běží, jen když nic jiného nechce.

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

| Klíč          | Typ                   | Výchozí          | Co dělá                                                                                                                                                                                                                                                                                    |
| ------------- | --------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `priority`    | celé číslo            | povinné          | Kam se řadí mezi úkoly základu. Nižší běží první                                                                                                                                                                                                                                           |
| `speed`       | číslo                 | obvyklé pro úkol | Jak rychle se pohybuje, dokud úkol běží, jako násobitel rychlosti chůze                                                                                                                                                                                                                    |
| `nearSpeed`   | číslo                 | `1.2`            | `avoidEntity`: násobitel, jakmile je to, čemu se vyhýbá, blízko                                                                                                                                                                                                                            |
| `distance`    | číslo, bloky          | obvyklé pro úkol | Jak daleko hledá, následuje, střílí nebo se drží stranou                                                                                                                                                                                                                                   |
| `near`        | číslo, bloky          | obvyklé pro úkol | `follow`, `followOwner`, `followOwnerFlying`: jak blízko přijde, než se zastaví                                                                                                                                                                                                            |
| `chance`      | číslo                 | obvyklé pro úkol | `wander`: jedno losování za tolik ticků; `wanderAvoidWater`: pravděpodobnost, 0 až 1, že krok toulání po souši ignoruje pravidlo o vodě a může zvolit místo ve vodě (`0.001`, pokud není nastaveno); `watchClosest`, `watchClosest2`: pravděpodobnost, 0 až 1, že se v každém ticku podívá |
| `leap`        | číslo                 | `0.4`            | `leapAtTarget`: jak vysoko skok sahá                                                                                                                                                                                                                                                       |
| `cooldown`    | celé číslo, ticky     | `20`             | `attackRanged`, `attackRangedBow`: ticky mezi výstřely                                                                                                                                                                                                                                     |
| `entity`      | název entity          | žádný            | Kterou entitu úkol hledá, které se vyhýbá, kterou sleduje nebo s kterou se množí. `minecraft:player` se chápe                                                                                                                                                                              |
| `items`       | seznam názvů předmětů | žádný            | `tempt`: co hráč nabízí                                                                                                                                                                                                                                                                    |
| `sight`       | boolean               | `true`           | `true`: `nearestAttackableTarget`, `targetNonTamed`: jen to, co vidí. `false`: může cílit i na to, co nevidí                                                                                                                                                                               |
| `nearby`      | boolean               | `false`          | `true`: `nearestAttackableTarget`: jen to, co je v jeho vlastním dosahu sledování. `false`: vzdálenost ho neomezuje                                                                                                                                                                        |
| `help`        | boolean               | `false`          | `true`: `hurtByTarget`: ostatní jeho druhu poblíž se přidají. `false`: ostatní se nepřidají                                                                                                                                                                                                |
| `memory`      | boolean               | `false`          | `true`: `attackMelee`, `zombieAttack`: pronásleduje cíl, který ztratil z dohledu. `false`: nepronásleduje ho                                                                                                                                                                               |
| `close`       | boolean               | `false`          | `true`: `openDoor`: zavře za sebou dveře. `false`: nezavírá je                                                                                                                                                                                                                             |
| `nocturnal`   | boolean               | `false`          | `true`: `moveThroughVillage`: jen v noci. `false`: není omezen na noc                                                                                                                                                                                                                      |
| `scared`      | boolean               | `false`          | `true`: `tempt`: hráč, který se pohybuje příliš rychle, kouzlo zruší. `false`: kouzlo nezruší                                                                                                                                                                                              |
| `shoots`      | objekt                | žádný            | Výstřel, který `attackRanged` vystřelí. Bez klíče `attackRanged` střílí to, co střílí jeho základ; s klíčem a bez úkolu `attackRanged` to log řekne a nic nevystřelí                                                                                                                       |
| `chargeTicks` | int, ticky            | `0`              | Ticky, po které stojí a nabíjí před každým výstřelem, s `particles` u očí. `0`: střílí hned                                                                                                                                                                                                |

Sloupec `List` říká, kde úkol žije. `tasks` je to, co tvor dělá; `targets` je to, jak si vybírá, na co zaútočí, a cílový úkol bez odpovídajícího útoku sám o sobě nedělá nic. `refused` označuje úkol, který `tasks` na této verzi nebere.

| Úkol                      | Vyžaduje                   | Seznam    | Čte                                        | Co dělá                                                                                                              |
| ------------------------- | -------------------------- | --------- | ------------------------------------------ | -------------------------------------------------------------------------------------------------------------------- |
| `attackMelee`             | tvora chodícího po zemi    | `tasks`   | `speed`, `memory`                          | Dojde k cíli a udeří ho                                                                                              |
| `attackRanged`            | základ, který střílí       | `tasks`   | `speed`, `cooldown`, `distance`            | Drží si odstup a střílí to, co střílí její základ                                                                    |
| `attackRangedBow`         | monstrum, které střílí     | `tasks`   | `speed`, `cooldown`, `distance`            | Souboj kostlivce s lukem: kličkuje, natahuje a vystřeluje                                                            |
| `avoidEntity`             | tvora chodícího po zemi    | `tasks`   | `entity`, `distance`, `speed`, `nearSpeed` | Uteče před pojmenovanou entitou, když se přiblíží do `distance`                                                      |
| `beg`                     | vlka                       | `tasks`   | `distance`                                 | Žebrá u hráče, který nabízí jídlo                                                                                    |
| `breakDoor`               | libovolný základ           | `tasks`   |                                            | Rozbíjí dřevěné dveře v cestě, na těžkou obtížnost                                                                   |
| `breathAir`               | tvora hledajícího cestu    | `tasks`   |                                            | Hledá vzduch, když mu dochází dech                                                                                   |
| `climbOnPowderedSnow`     | libovolný základ           | `tasks`   |                                            | Vyleze na práškový sníh, místo aby se do něj propadl                                                                 |
| `creeperSwell`            | creepera                   | `tasks`   |                                            | Syčí a vybuchne u svého cíle                                                                                         |
| `defendVillage`           | železného golema           | `targets` |                                            | Jde po tom, kdo napadl vesničana                                                                                     |
| `eatGrass`                | libovolný základ           | `tasks`   |                                            | Žere trávu, jako ovce                                                                                                |
| `findEntityNearest`       | libovolný základ           | `targets` | `entity`                                   | Zaměří nejbližší pojmenovanou entitu, jako slizoun nebo ghast                                                        |
| `findEntityNearestPlayer` | libovolný základ           | `targets` |                                            | Zaměří nejbližšího hráče, ke kterému dosáhne                                                                         |
| `fleeSun`                 | tvora chodícího po zemi    | `tasks`   | `speed`                                    | Hledá stín, když na něj svítí slunce                                                                                 |
| `follow`                  | libovolný základ           | `tasks`   | `speed`, `near`, `distance`                | Následuje ostatní svého druhu                                                                                        |
| `followBoat`              | tvora hledajícího cestu    | `tasks`   |                                            | Plave za lodí, která pluje poblíž                                                                                    |
| `followOwner`             | ochočitelný základ         | `tasks`   | `speed`, `near`, `distance`                | Následuje svého majitele a teleportuje se za ním, když zůstane daleko pozadu                                         |
| `followOwnerFlying`       | ochočitelný základ         | `tasks`   | `speed`, `near`, `distance`                | Totéž, za letu                                                                                                       |
| `followParent`            | zvíře                      | `tasks`   | `speed`                                    | Mládě se drží blízko dospělého svého druhu                                                                           |
| `harvestFarmland`         | vesničana                  | refused   |                                            | Vesničané myslí mozkem: použij chování mozku `harvestFarmland`, aktivita `work`, jen farmáři                         |
| `hurtByTarget`            | tvora chodícího po zemi    | `targets` | `help`                                     | Brání se tomu, co ho zasáhlo                                                                                         |
| `landOnOwnersShoulder`    | papouška                   | `tasks`   |                                            | Sedí na rameni svého majitele                                                                                        |
| `leapAtTarget`            | libovolný základ           | `tasks`   | `leap`                                     | Skočí na svůj cíl zblízka                                                                                            |
| `llamaFollowCaravan`      | lamu                       | `tasks`   | `speed`                                    | Zařadí se za vedenou lamu                                                                                            |
| `lookAtTradePlayer`       | vesničana                  | `tasks`   |                                            | Je otočen k hráči, se kterým obchoduje                                                                               |
| `lookAtVillager`          | železného golema           | `tasks`   |                                            | Tu a tam nabídne vesničanovi mák a podívá se na něj                                                                  |
| `lookIdle`                | libovolný základ           | `tasks`   |                                            | Tu a tam se rozhlédne                                                                                                |
| `mate`                    | zvíře                      | `tasks`   | `speed`, `entity`                          | Rozmnožuje se, když je zamilované, s vlastním druhem nebo s pojmenovanou `entity`                                    |
| `moveBackToVillage`       | libovolný základ           | `tasks`   | `speed`                                    | Když se vzdálí od vesnice, vrátí se do ní                                                                            |
| `moveIndoors`             | vesničana                  | refused   |                                            | Vesničané myslí mozkem: použij chování mozku `setClosestHomeAsWalkTarget` (alias `moveIndoors`)                      |
| `moveThroughVillage`      | tvora chodícího po zemi    | `tasks`   | `speed`, `nocturnal`                       | Prochází vesnické cesty od dveří ke dveřím                                                                           |
| `moveTowardsRestriction`  | tvora chodícího po zemi    | `tasks`   | `speed`                                    | Vrací se k svému domovskému místu, když zabloudí                                                                     |
| `moveTowardsTarget`       | tvora chodícího po zemi    | `tasks`   | `speed`, `distance`                        | Přibližuje se k vzdálenému cíli                                                                                      |
| `nearestAttackableTarget` | tvora chodícího po zemi    | `targets` | `entity`, `sight`, `nearby`                | Zaměří nejbližší pojmenovanou entitu                                                                                 |
| `ocelotAttack`            | libovolný základ           | `tasks`   |                                            | Číhání a skok kočky                                                                                                  |
| `ocelotSit`               | kočku                      | `tasks`   | `speed`                                    | Sedí na truhlách, postelích a rozsvícených pecích. Ochočení ocelotové se staly kočkami, takže toto bere základ kočky |
| `openDoor`                | libovolný základ           | `tasks`   | `close`                                    | Otevírá dřevěné dveře, kterými prochází                                                                              |
| `ownerHurtByTarget`       | ochočitelný základ         | `targets` |                                            | Jde po tom, co zasáhlo jeho majitele                                                                                 |
| `ownerHurtTarget`         | ochočitelný základ         | `targets` |                                            | Jde po tom, co zasáhl jeho majitel                                                                                   |
| `panic`                   | tvora chodícího po zemi    | `tasks`   | `speed`                                    | Utíká, když je zraněn nebo hoří                                                                                      |
| `play`                    | vesničana                  | refused   |                                            | Vesničané myslí mozkem: použij chování mozku `playTagWithOtherKids` (alias `play`)                                   |
| `randomSwimming`          | libovolný základ           | `tasks`   | `speed`, `chance`                          | Plave na náhodné místo ve vodě; `chance` je interval                                                                 |
| `removeBlock`             | libovolný základ           | `tasks`   | `speed`, `distance`                        | Rozbíjí blízká želví vejce; `distance` je svislý dosah hledání                                                       |
| `resetUniversalAnger`     | neutrálního moba           | `targets` | `help`                                     | Cílí na to, co ho rozzuřilo; `help` upozorní ostatní stejného druhu                                                  |
| `restrictSun`             | tvora chodícího po zemi    | `tasks`   |                                            | Ve dne se drží stínu                                                                                                 |
| `runAroundLikeCrazy`      | koně, osla, mulu nebo lamu | `tasks`   | `speed`                                    | Shazuje jezdce, kterému ještě nedůvěřuje                                                                             |
| `sit`                     | ochočitelný základ         | `tasks`   |                                            | Sedí, když mu to je řečeno                                                                                           |
| `skeletonRiders`          | kostlivčího koně           | `tasks`   |                                            | Přivolá kostlivčí jezdce, když se přiblíží hráč, past s koněm                                                        |
| `strollThroughVillage`    | libovolný základ           | `tasks`   | `speed`                                    | Prochází se po vesnických cestách                                                                                    |
| `swimming`                | libovolný základ           | `tasks`   |                                            | Drží hlavu nad vodou                                                                                                 |
| `targetNonTamed`          | ochočitelný základ         | `targets` | `entity`, `sight`                          | Zaměří pojmenovanou entitu, dokud ještě není ochočen                                                                 |
| `tempt`                   | tvora chodícího po zemi    | `tasks`   | `items`, `speed`, `scared`                 | Následuje hráče, který nabízí jeden z `items`                                                                        |
| `tradePlayer`             | vesničana                  | `tasks`   |                                            | Stojí na místě, dokud obchoduje                                                                                      |
| `tryFindWater`            | tvora hledajícího cestu    | `tasks`   |                                            | Hledá vodu, do které se vrátí                                                                                        |
| `useItem`                 | libovolný základ           | `tasks`   | `items`, `nocturnal`                       | Použije první z `items`; v noci, když je `nocturnal` `true`, jinak ve dne                                            |
| `villagerInteract`        | vesničana                  | refused   |                                            | Vesničané myslí mozkem: použij chování mozku `tradeWithVillager` (alias `villagerInteract`)                          |
| `villagerMate`            | vesničana                  | refused   |                                            | Vesničané myslí mozkem: použij chování mozku `villagerMakeLove` (alias `villagerMate`)                               |
| `wander`                  | tvora chodícího po zemi    | `tasks`   | `speed`, `chance`                          | Bloumá                                                                                                               |
| `wanderAvoidWater`        | tvora chodícího po zemi    | `tasks`   | `speed`, `chance`                          | Bloumá a vyhýbá se vodě                                                                                              |
| `wanderAvoidWaterFlying`  | tvora chodícího po zemi    | `tasks`   | `speed`                                    | Bloumá vzduchem a posedává na stromech                                                                               |
| `watchClosest`            | libovolný základ           | `tasks`   | `entity`, `distance`, `chance`             | Dívá se na nejbližší pojmenovanou entitu, na hráče, pokud žádná není pojmenována                                     |
| `watchClosest2`           | libovolný základ           | `tasks`   | `entity`, `distance`, `chance`             | Totéž, udržované, dokud běží jiný úkol                                                                               |
| `zombieAttack`            | zombie                     | `tasks`   | `speed`, `memory`                          | Útok zombie se zvednutýma rukama                                                                                     |

### Mozky

*varianty entit*

Vesničané, piglini, axolotlové, žáby a několik dalších mobů myslí herním mozkem místo cílů. Klíč `brain` postaví mozek pro nový typ nebo upraví mozek, který mob už má, ve variantě nebo v přepsání entity. Příklad:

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

Nový typ, který myslí mozkem, nastaví `ai`:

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
| `ai`                          | typ entity                     | `tasks` nebo `brain` | Kterým AI nový typ myslí. `tasks` je výchozí                                                                                                   |
| `brain`                       | typ entity, varianta, přepsání | objekt               | Mozek, který se postaví pro nový typ, nebo který se upraví u moba, jenž ho už má. Přepsání bere objekt tak, jak je, bez obalu `add` a `remove` |
| `brain.memories`              | totéž                          | seznam id pamětí     | Paměti, které mozek drží, přidané k těm, které potřebují jeho chování a senzory                                                                |
| `brain.sensors`               | totéž                          | seznam id senzorů    | Senzory, které každý tick plní paměti                                                                                                          |
| `brain.activities`            | totéž                          | objekt seznamů       | Id aktivity a chování, která provozuje. Každá položka má tvar položky úkolu. U existujícího moba `"-name"` a `"-*"` odebírají (viz níže)       |
| `brain.activities.<a>[].task` | totéž                          | název chování        | Název z tabulky chování níže                                                                                                                   |
| `brain.activities.<a>[].runs` | totéž                          | název skriptu        | S `"task": "script"`: rezervováno. Na této verzi se odmítne, protože pro to zatím není API enginu; log uvede rezervovaný název a jeho `runs`   |

Id a názvy bez jmenného prostoru se berou jako `minecraft:`. Položka přijímá klíče položky úkolu: `task` a `priority`, obojí povinné, a dále `speed`, `distance`, `near`, `chance`, `cooldown`, `entity` a `items`, plus `runs`. Každé chování čte jen některé z nich, jak ukazuje tabulka níže; ostatní se ignorují. Název, který v tabulce není, je chyba a položka se zahodí.

**Paměti a senzory.** Id paměti je id registru a několik se liší od toho, co naznačují herní názvy: paměť nejbližších živých entit je `minecraft:mobs` a ta, která drží jen ty, které vidí, je `minecraft:visible_mobs`. Sloupec Paměti níže používá tatáž id bez `minecraft:`. Chování, které potřebuje paměť, kterou žádný senzor neplní, nedělá nic, takže uveď senzor, který ji plní. Paměť, kterou čte chování v seznamech, se přidá sama.

**Nový typ.** Celý mozek se skládá ze seznamů. `core` je základní aktivita a `idle` výchozí. Pokaždé, když vybere aktivitu, vezme první z těchto, která může běžet: `fight`, dokud je zapamatován cíl útoku, pak `rest` v noci, pak `idle`. Nový typ bere jen `core`, `idle`, `fight` a `rest`; jakákoli jiná aktivita je chyba. Typ bez klíče `ai` zůstává na `tasks` a `brain` na něm se ignoruje.

**Varianta nebo přepsání.** Aktivita může být jakékoli zaregistrované id aktivity: `work`, `play`, `meet`, `panic`, `rest` a tak dále. Nemá-li mozek moba pro aktivitu žádné požadavky, RDPL ji přidá s varováním, protože do ní mob nikdy nevstoupí. RDPL upravuje živý mozek na místě a nikdy ho nestaví znovu. Své úpravy použije znovu pokaždé, když hra mozek nahradí: při načtení moba, když vyroste nebo změní povolání.

**Odebírání.** `"-name"` odebere to, co RDPL sám přidal pod tímto jménem, a hlavní chování hry té třídy. Chování vnořené do skupiny, kterou hra u většiny vesničanů používá, odebereš jen přes `"-*"`: ten aktivitu vyčistí a poté se přidají položky uvedené spolu s ním. Odebrání, které nic nenajde, zapíše do logu varování.

**Cíle u moba s mozkem.** Cíl pod `tasks` u moba s mozkem stále běží, s varováním jednou pro každý typ moba a úkol. Cíl, který jen skáče, dívá se nebo nastavuje cíl, funguje. Cíl, který moba hýbe, se pere s vlastní chůzí mozku, takže místo něj použij chování z tabulky.

| Chování                                           | Vyžaduje                | Čte                                                              | Paměti                                                                                             | Co dělá                                                                                                                                                                               |
| ------------------------------------------------- | ----------------------- | ---------------------------------------------------------------- | -------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swim`                                            | libovolného moba        | `chance` (`0.8`)                                                 |                                                                                                    | Ve vodě nebo lávě každý tick skočí s touto pravděpodobností                                                                                                                           |
| `lookAtTargetSink`                                | libovolného moba        |                                                                  | `look_target`                                                                                      | Otočí hlavu k cíli pohledu na 45 až 90 ticků a cíl zahodí, jakmile ho už nevidí                                                                                                       |
| `moveToTargetSink`                                | libovolného moba        |                                                                  | `walk_target`, `cant_reach_walk_target_since`, `path`                                              | Najde cestu k cíli chůze a jde po ní; cíl, na který nedosáhne, vzdá. Bez něj v mozku nic moba nehýbe                                                                                  |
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
| `harvestFarmland`                                 | vesničana               |                                                                  | `look_target`, `walk_target`, `secondary_job_site`                                                 | Farmář, když hra mobům dovoluje ničit bloky, rozbije zralou plodinu do jednoho bloku a zasadí semínka na holé pole. Aktivita `work`, jen farmáři                                      |
| `useBonemeal`                                     | vesničana               |                                                                  | `look_target`, `walk_target`                                                                       | Má-li kostní moučku ve výbavě, použije ji na nezralou plodinu do jednoho bloku                                                                                                        |
| `showTradesToPlayer`                              | vesničana               |                                                                  | `interaction_target`, `look_target`                                                                | Dospělý drží nahoru to, co prodává, a je přitom otočen k hráči, který je jeho cílem interakce                                                                                         |
| `playTagWithOtherKids`                            | tvora chodícího po zemi |                                                                  | `visible_villager_babies`, `walk_target`, `look_target`, `interaction_target`                      | Bez cíle chůze dítě honí jiné viditelné vesnické dítě, nebo utíká před tím, které ho honí, uvnitř vesnice. Alias `play`                                                               |
| `tradeWithVillager`                               | vesničana               |                                                                  | `interaction_target`, `visible_mobs`                                                               | Je otočen k jinému vesničanovi, který je jeho cílem interakce, sdílí s ním drby a hodí mu nadbytečné jídlo, pšenici nebo předměty, které jeho povolání žádá. Alias `villagerInteract` |
| `villagerMakeLove`                                | vesničana               |                                                                  | `breed_target`, `visible_mobs`, `home`                                                             | Dívá se na svůj cíl rozmnožování asi 275 až 325 ticků, pak má dítě, pokud může obsadit volnou postel. Alias `villagerMate`                                                            |
| `script`                                          | libovolného moba        | `runs`                                                           |                                                                                                    | Rezervováno. Na této verzi se odmítne: log uvede rezervovaný název a jeho `runs` a položka se zahodí                                                                                  |

Chování, které se žádá u moba, jenž není tím, co říká sloupec Vyžaduje, se v logu přeskočí s chybou ve tvaru „asks for the behavior X, which needs a villager; minecraft:cow is not one“. Zbytek aktivity se použije dál.

### Spawnování a mizení

*varianty entit*

| Klíč                | Povinné | Hodnota              | Výchozí    | Co dělá                                                                                                                                                                                                                                                                                                                           |
| ------------------- | ------- | -------------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `despawns`          | ne      | boolean              | `true`     | `true`: odklidí se jako obvykle. `false`: zůstane, i když by se normálně odklidila                                                                                                                                                                                                                                                |
| `despawnAfter`      | ne      | celé číslo, sekundy  | žádný      | Tiše odejde, jakmile je ve světě tak dlouho, ať je kdokoli jakkoli daleko                                                                                                                                                                                                                                                         |
| `leash`             | ne      | `drop` nebo `delete` | `drop`     | Co se stane s vodítkem na tvorovi, kterého `despawnAfter` odebere. `drop`: vodítko vypadne jako předmět. `delete`: vodítko zmizí spolu s tvorem, bez předmětu                                                                                                                                                                     |
| `persistent`        | ne      | boolean              | `false`    | `true`: nikdy nezmizí. `false`: zmizí jako obvykle                                                                                                                                                                                                                                                                                |
| `ignoresSpawnRules` | ne      | boolean              | `false`    | `true`: spawnuje se, kamkoli je postavena, a ignoruje zděděná pravidla. `false`: řídí se zděděnými pravidly                                                                                                                                                                                                                       |
| `spawns`            | ne      | seznam objektů       | žádný      | `creatureType`, `weight`, `min` a `max`, stejný tvar jako používá biom; `weight` je ve výchozím stavu 8, `min` 1 a `max` 4. `creatureType` je jeden z [typů tvorů](11-reference.md#seznamy-hodnot), `creature`, pokud chybí, a vybírá seznam spawnů, ke kterému se položka připojí; položka s typem, který hra nezná, nepřidá nic |
| `biomes`            | ne      | seznam názvů biomů   | každý biom | Kam se tyto spawny přidají, podle id biomu nebo podle názvu, který 1.12.2 ukazovala u vanilla biomu, například `Extreme Hills`. Bez tohoto i `biomeTypes` je přijme každý biom, včetně Netheru a Endu, a biom, kterému odpovídají oba seznamy, vezme každý spawn jednou                                                           |
| `biomeTypes`        | ne      | seznam typů biomů    | žádný      | Totéž, podle slova typu                                                                                                                                                                                                                                                                                                           |

**Tvor s výdrží.** `despawnAfter` počítá v sekundách od okamžiku, kdy tvor poprvé vstoupí do světa, a po uplynutí času ho tiše odebere: žádná smrt, žádné dropy, žádný zvuk, přesně jako by odešel pryč a byl odklizen. Hodiny jsou zapsány do samotného tvora, takže běží dál přes uložení a znovunačtení a nezačínají znovu pokaždé, když se chunk vrátí.

Je to samostatná věc, ne postrčení pravidel, která řídí `despawns` a `persistent`. Ty dva rozhodují, zda hra smí tvora odklidit, protože je daleko od kohokoli; tohle je slib, že zmizí v daný čas bez ohledu na to. Tvor může být `persistent` a přesto mít výdrž, což chceš u něčeho přivolaného do boje nebo na událost, co by ji nemělo přežít.

Hodiny běží na světovém čase, takže se zastaví, když nikdo nehraje, a nepočítají minuty, které chunk strávil vyložený.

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

| Klíč                        | Povinný | Hodnota            | Výchozí         | Co dělá                                                                                                                                                                                                                                                                                                     |
| --------------------------- | ------- | ------------------ | --------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimensions`                | ne      | seznam id dimenzí  | všechny dimenze | Dimenze, ve kterých se může objevit sama, například `minecraft:the_nether`; id bez namespace se čte jako `minecraft:`                                                                                                                                                                                       |
| `structures`                | ne      | seznam             | žádné           | Kde se může objevit sama: id struktur jako `minecraft:fortress`, nebo `#tag` pro štítek struktur jako `#minecraft:village`, které platí, dokud je místo spawnu uvnitř některého jejich dílu; nebo název struktury, kterou balíček umístí přes `structures`, která platí v okruhu `radius` od místa umístění |
| `radius`                    | ne      | celé číslo         | `32`            | Jak daleko ještě platí jako uvnitř struktury z balíčku                                                                                                                                                                                                                                                      |
| `timeFrom`, `timeTo`        | ne      | celé číslo, ticky  | žádné           | Úsek denních hodin, ve kterém se může objevit; může přesahovat půlnoc, třeba od `13000` do `1000`. Nutné jsou obě                                                                                                                                                                                           |
| `dayAtLeast`                | ne      | celé číslo         | žádné           | Číslo dne, od kterého se může objevit                                                                                                                                                                                                                                                                       |
| `moonPhases`                | ne      | seznam int, 0 až 7 | žádný           | Spawnuje se jen v těchto fázích měsíce, čtených podle času světa. `0` je úplněk a `4` nov, jak ho vrací `rdpl.level.getMoonPhase()`                                                                                                                                                                         |
| `advancement`               | ne      | `namespace:path`   | žádné           | Objeví se, jen když má tento postup hráč do 128 bloků                                                                                                                                                                                                                                                       |
| `notTeam`                   | ne      | text nebo seznam   | žádný           | Spawnuje se jen tehdy, když hráč není v žádném z těchto týmů scoreboardu                                                                                                                                                                                                                                    |
| `anyTeam`                   | ne      | boolean            | `false`         | `true`: spawnuje se jen tehdy, když je hráč v nějakém týmu scoreboardu                                                                                                                                                                                                                                      |
| `team`                      | ne      | text               | žádný           | Objeví se jen tehdy, když je hráč do 128 bloků v tomto týmu výsledkové tabule                                                                                                                                                                                                                               |
| `scoreOf`                   | no      | `player` or `team` | `player`        | Jehož řádek `objective` se čte: vlastní řádek hráče, nebo řádek týmu hráče                                                                                                                                                                                                                                  |
| `objective`, `scoreAtLeast` | ne      | text, celé číslo   | žádné           | Objeví se, jen když má hráč do 128 bloků v tomto cíli alespoň toto skóre. Nutné jsou obě                                                                                                                                                                                                                    |

Varianta, která žádnou z těchto podmínek nenastaví, se objevuje jako dřív, a varianta s více podmínkami se objeví jen tam a tehdy, kdy platí všechny. Omezují přirozený spawn, včetně toho, který provádí chunk při generování; vejce, `/summon`, spawner a `becomes` omezené nejsou. `advancement`, `team`, `objective` a `scoreAtLeast` se posuzují společně pro každého hráče do 128 bloků od místa spawnu, bez pozorovatelů: všechny musí splnit tentýž hráč, a když nikdo takhle blízko není, varianta, která některou z nich nastaví, se neobjeví.

### Zámky spawnu

*varianty entit*

`<namespace>/spawn_locks/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Zadrží přirozený spawn uvedených mobů, dokud neplatí stejný druh podmínek jako u variant, takže lze zamknout libovolného moba i bez souboru varianty.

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

| Klíč                                                                                                                         | Povinný | Hodnota                       | Výchozí | Co dělá                                                                                                                                                          |
| ---------------------------------------------------------------------------------------------------------------------------- | ------- | ----------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                                                                                                                   | ano     | seznam názvů entit nebo druhů | žádný   | Moby, které se zadrží: id jako `minecraft:blaze`, nebo druh, `#monster`, `#creature`, `#ambient` či `#water_creature`. Soubor bez něj se přeskočí a log to uvede |
| `dimensions`, `structures`, `radius`, `timeFrom`, `timeTo`, `dayAtLeast`, `advancement`, `team`, `objective`, `scoreAtLeast` | ne      | jako v Podmínkách spawnu      | žádný   | Stejné klíče se stejným významem jako v Podmínkách spawnu. Soubor, který nenastaví žádný z nich, se přeskočí a log to uvede                                      |

Mob uvedený ve více souborech nebo i ve variantě se objeví jen tam a tehdy, kdy platí všechny podmínky. Zadržují se přirozené spawny, i ty, které chunk vytvoří při generování; vejce, `/summon` a spawner ne.

### Výměna spawnu

*varianty entit*

`<namespace>/spawn_swaps/*.json`

Názvy souborů si volíte sami, čte se jen složka, a několik souborů se skládá. Nahradí mob v okamžiku, kdy se objeví, jiným, vybraným podle váhy, a vedle něj může přidat další. Jde jen o čerstvý spawn: mob načtený z uložené hry, vylíhnutý z vejce, přivolaný nebo umístěný strukturou se nikdy nevymění. Rozhoduje první soubor, jehož podmínky platí, a náhrada i přidané moby se už nevyměňují.

Tento pár souborů mění netherní kostlivce a stray na lučištníky wither kostlivce s třemi dalšími vedle každého, stejně udělá s kostlivci ve tmě v noci všude jinde s 15procentní šancí a ke každému wither kostlivci, který se objeví v Netheru, přidá tři wither kostlivce. `mypack:wither_skeleton_bow` je varianta vlastní balíčku.

`mypack/spawn_swaps/skeletons.json`

```json
{
  "entities": ["minecraft:skeleton", "minecraft:stray"],
  "becomes": [{ "entity": "mypack:wither_skeleton_bow", "weight": 1 }],
  "biomeTypes": ["NETHER"],
  "blocks": ["minecraft:nether_bricks"],
  "extra": 3,
  "elsewhere": { "chance": 0.15, "lightBelow": 9, "night": true },
  "fromSpawners": false
}
```

`mypack/spawn_swaps/fortress_extras.json`

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "becomes": ["minecraft:wither_skeleton"],
  "biomeTypes": ["NETHER"],
  "extra": 3
}
```

Soubor s `runs` a bez `becomes` jen spustí funkci, když se entita objeví, což funguje i pro věci, které nejsou moby:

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

| Klíč                                                                                                                         | Povinné | Hodnota                                                     | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                    |
| ---------------------------------------------------------------------------------------------------------------------------- | ------- | ----------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `entities`                                                                                                                   | ano     | seznam názvů entit nebo druhů                               | žádný   | Moby nahrazené, jako u Zámků spawnu. Soubor bez něj se přeskočí a log to řekne                                                                                                                                                                                                                                                                                                             |
| `becomes`                                                                                                                    | ne      | seznam ID, nebo objekty s `entity` a `weight`               | žádný   | Co je nahradí, vybráno podle váhy (`1`, když se vynechá). ID může být vanilla mob, mob z jiného modu nebo varianta balíčku. Soubor bez něj ani bez `runs` se přeskočí a log to řekne                                                                                                                                                                                                       |
| `biomes`, `biomeTypes`                                                                                                       | ne      | jako u varianty                                             | žádný   | Biomy, kde výměna platí                                                                                                                                                                                                                                                                                                                                                                    |
| `blocks`                                                                                                                     | ne      | seznam názvů bloků, jako u Těžby žil                        | žádný   | Výměna platí, když blok pod místem spawnu odpovídá                                                                                                                                                                                                                                                                                                                                         |
| `requireAll`                                                                                                                 | ne      | boolean                                                     | `false` | Při `false` stačí jedno z `biomes`, `biomeTypes` a `blocks`; při `true` musí platit všechna zadaná. Soubor, který žádné z nich neuvádí, platí všude, kde platí jeho ostatní podmínky                                                                                                                                                                                                       |
| `dimensions`, `structures`, `radius`, `timeFrom`, `timeTo`, `dayAtLeast`, `advancement`, `team`, `objective`, `scoreAtLeast` | ne      | jako u Podmínek spawnu                                      | žádný   | Stejné klíče se stejným významem jako u Podmínek spawnu. Všechny musí platit, včetně `elsewhere`                                                                                                                                                                                                                                                                                           |
| `elsewhere`                                                                                                                  | ne      | objekt                                                      | vypnuto | Tam, kde neplatí `biomes`, `biomeTypes` a `blocks`, se výměna přesto provede, s šancí a podmínkami níže                                                                                                                                                                                                                                                                                    |
| `elsewhere.chance`                                                                                                           | ne      | desetinné číslo, `0` až `1`                                 | `1.0`   | Šance výměny tam; `0.15` je zhruba jedna ze sedmi                                                                                                                                                                                                                                                                                                                                          |
| `elsewhere.lightBelow`                                                                                                       | ne      | celé číslo, `1` až `16`                                     | žádný   | Jen tam, kde je světlo v místě spawnu pod touto hodnotou                                                                                                                                                                                                                                                                                                                                   |
| `elsewhere.night`                                                                                                            | ne      | boolean                                                     | `false` | `true`: jen od ticku `13000` do `23000` dne. `false`: bez časového omezení                                                                                                                                                                                                                                                                                                                 |
| `extra`                                                                                                                      | ne      | celé číslo, `0` až `16`                                     | `0`     | Kolik dalších mobů se objeví na místě. Každý má vlastní losování `becomes`, dostane výbavu jako každý spawn a přeskočí se, když se nevejde do prostoru. Počítají se do limitu mobů od dalšího průchodu spawnu                                                                                                                                                                              |
| `fromSpawners`                                                                                                               | ne      | boolean                                                     | `false` | `true`: přidá bloky spawnerů, jejichž data obsahují jen ID mobu. Přirozené spawny, mobové pevnosti a ti, které chunk vytvoří při generování, se vymění. `false`: žádné bloky spawnerů se nepřidají                                                                                                                                                                                         |
| `runs`                                                                                                                       | ne      | ID funkce                                                   | žádný   | Spustí tuto funkci, když se do světa připojí odpovídající entita, jako a u této entity, pro každý druh entity (včetně `minecraft:eye_of_ender`), jednou pro každou entitu: přenačtení chunku ji znovu nespustí. Bez `becomes` soubor jen spustí funkci a nic nevymění. Nespustí se u spawnu, který soubor vymění. ID, které žádný balíček neposkytuje, se zapíše do logu a nic se nespustí |
| `script`                                                                                                                     | ne      | text, kód skriptu                                           | žádný   | Běží jako mob s `runs`, když se odpovídající mob připojí ke světu, po funkci. Skript, který selže, nic nezmění; jeho logování je v kapitole Ovládání. Použij `script` nebo `scriptFile`, ne obojí. Celý kontrakt viz [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici)                                                                                          |
| `scriptFile`                                                                                                                 | ne      | cesta pod `scripts/`, končí na `.js`                        | žádný   | Stejné jako `script`, jen se čte ze souboru. Cesta nesmí obsahovat `..`                                                                                                                                                                                                                                                                                                                    |
| `args`                                                                                                                       | ne      | objekt                                                      | žádný   | Předá se skriptu jako `args`. Cokoli jiného než objekt se zapíše do logu a ignoruje                                                                                                                                                                                                                                                                                                        |
| `include`                                                                                                                    | ne      | cesta nebo seznam cest pod `scripts/`, každá končí na `.js` | žádný   | Soubory `.js` se spustí jako první, ve stejném rozsahu jako skript. Špatná cesta se zapíše do logu a skript se zahodí                                                                                                                                                                                                                                                                      |

Balíček bez souboru tady se spawnuje jako dřív a vlastní `becomes` varianty se nemění. Náhradou je mob, který pak dostane statistiky a výbavu varianty, takže výměna do varianty funguje.

### Pravidla zranění

*varianty entit*

`<namespace>/hurt_rules/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá. Zruší nebo nechá reagovat na to, když jeden mob zraní jiného, například aby stráže balíčku nikdy neubližovaly jeho vlastním vesničanům. Hráči jsou vynecháni: pro ně použij spouštěče karet `player_hurt_entity` a `entity_hurt_player`.

```json
{
  "attacker": ["minecraft:skeleton", "#monster", "#minecraft:skeletons"],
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

| Klíč             | Povinné                 | Hodnota                                                     | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                     |
| ---------------- | ----------------------- | ----------------------------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `attacker`       | ano, pokud není `owner` | jméno entity nebo seznam jmen, druhů nebo tagů entit        | žádný   | Moby, které zasadí zásah: id, druh (`#monster`, `#creature`, `#ambient`, `#water_creature`) nebo tag entity, například `#mypack:guards`. Výstřel se počítá tomu, kdo ho vypálil. Soubor bez tohoto klíče se přeskočí a log to řekne                                                                                                         |
| `victim`         | ano                     | název entity nebo seznam názvů, druhů či tagů               | žádný   | Moby, které jsou zasaženy, zapsané stejně. Soubor bez něj se přeskočí a log to uvede                                                                                                                                                                                                                                                        |
| `owner`          | ne                      | boolean                                                     | `false` | `true`: pravidlo se týká hráče, který zasáhne ochočené zvíře nebo koně, který mu patří (vlci, kočky, papoušci, koně, lamy), rukou, výstřelem nebo TNT, které zapálil. `attacker` se pak nepoužije a soubor, který dává obojí, se přeskočí a log to řekne. `runs` pro oběť běží dál                                                          |
| `unlessSneaking` | ne                      | boolean                                                     | `false` | `true`: pravidlo neplatí, dokud se majitel plíží, takže plížící se majitel může mazlíčka zranit a stojící ne (pro ten zásah se přeskočí `cancel` i `runs`). Potřebuje `owner`: soubor, který klíč dává bez `owner`, se přeskočí a log to řekne                                                                                              |
| `cancel`         | ne                      | logická hodnota                                             | `false` | `true`: zásah nedělá nic                                                                                                                                                                                                                                                                                                                    |
| `runs`           | ne                      | ID funkce                                                   | žádný   | Spustí tuto funkci jako a u oběti pokaždé, když se zásah pokusí, před jakýmkoli poškozením, takže ji spustí i zásah, který dopadne během nezranitelnosti oběti. Soubor bez `cancel` i bez `runs` se přeskočí a log to uvede                                                                                                                 |
| `script`         | ne                      | text, kód skriptu                                           | žádný   | Běží jako oběť pokaždé, když se zásah zkusí, po `runs` a před jakýmkoli poškozením. Vrácení `"cancel"` zruší poškození. Skript, který selže, nic nezmění; jeho logování je v kapitole Ovládání. Použij `script` nebo `scriptFile`, ne obojí. Celý kontrakt viz [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici) |
| `scriptFile`     | ne                      | cesta pod `scripts/`, končí na `.js`                        | žádný   | Stejné jako `script`, jen se čte ze souboru. Cesta nesmí obsahovat `..`                                                                                                                                                                                                                                                                     |
| `args`           | ne                      | objekt                                                      | žádný   | Předá se skriptu jako `args`. Cokoli jiného než objekt se zapíše do logu a ignoruje                                                                                                                                                                                                                                                         |
| `include`        | ne                      | cesta nebo seznam cest pod `scripts/`, každá končí na `.js` | žádný   | Soubory `.js` se spustí jako první, ve stejném rozsahu jako skript. Špatná cesta se zapíše do logu a skript se zahodí                                                                                                                                                                                                                       |

### Časovače

`<namespace>/schedules/*.json`

Název souboru si volíš sám, čte se jen složka a více souborů se skládá. Spouští funkci na časovači, jednou nebo pořád dokola, jako server. Nic se neukládá: každý časovač začne počítat znovu při startu serveru a při `/rdplserver reload`.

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
  "after": 1200,
  "every": 12000,
  "scriptFile": "scripts/check_wells.js",
  "args": { "radius": 64 },
  "dimensions": ["minecraft:the_nether"]
}
```

| Klíč                                                                        | Povinné                   | Hodnota                                                     | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                               |
| --------------------------------------------------------------------------- | ------------------------- | ----------------------------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`                                                                        | ne                        | text                                                        | žádný   | Jméno pro tvou vlastní potřebu, mod ho nečte                                                                                                                                                                                                                                                                          |
| `at`                                                                        | ne                        | celé tiky                                                   | žádný   | Tik denních hodin nadsvětí, `0` až `23999`: běží jednou denně, jakmile se tento tik dosáhne, místo `after` a `every`, které mod kvůli tomu ignoruje. Časovač, který začne až po tomto tiku, počká na další den                                                                                                        |
| `dimensions`, `timeFrom`, `timeTo`, `dayAtLeast`, `seasons`, `data`, `gate` | ne                        | jako v Podmínkách spawnu                                    | žádný   | Běh se děje jen tehdy, když všechny tyto podmínky platí alespoň v jedné načtené dimenzi, čteny jako u Pravidel zranění. Běh, který přijde na řadu, když neplatí, se přeskočí a další se počítá jako obvykle                                                                                                           |
| `after`                                                                     | ne                        | celé číslo, ticky                                           | `0`     | Ticky od startu serveru nebo od přenačtení, než proběhne první spuštění. `0` spustí při prvním ticku                                                                                                                                                                                                                  |
| `every`                                                                     | ne                        | celé číslo, ticky                                           | `0`     | Ticky mezi spuštěními po prvním. `0` nebo vynecháno spustí jednou                                                                                                                                                                                                                                                     |
| `runs`                                                                      | ne, pokud je zadán skript | ID funkce                                                   | žádný   | Funkce, která se spustí jako server. Funkce, kterou žádný balíček neposkytuje, se zapíše do logu pokaždé, když je na řadě. Soubor, který nemá ani `runs`, ani skript, se přeskočí a log to uvede                                                                                                                      |
| `script`                                                                    | ne                        | text, kód skriptu                                           | žádný   | Běží jako server podle plánu, po `runs`, když jsou zadány oba. Plán může dát skript místo `runs`. Skript, který selže, nic nezmění; jeho logování je v kapitole Ovládání. Použij `script` nebo `scriptFile`, ne obojí. Celý kontrakt viz [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici) |
| `scriptFile`                                                                | ne                        | cesta pod `scripts/`, končí na `.js`                        | žádný   | Stejné jako `script`, jen se čte ze souboru. Cesta nesmí obsahovat `..`                                                                                                                                                                                                                                               |
| `args`                                                                      | ne                        | objekt                                                      | žádný   | Předá se skriptu jako `args`. Cokoli jiného než objekt se zapíše do logu a ignoruje                                                                                                                                                                                                                                   |
| `include`                                                                   | ne                        | cesta nebo seznam cest pod `scripts/`, každá končí na `.js` | žádný   | Soubory `.js` se spustí jako první, ve stejném rozsahu jako skript. Špatná cesta se zapíše do logu a skript se zahodí                                                                                                                                                                                                 |

Log vypíše `Loaded N schedule(s)`, když se soubory načtou.

### Synchronizovaná data

`<namespace>/syncdata/*.json`

Název souboru si zvolíš sám, čte se jen složka a více souborů se sčítá. Synchronizovaná data jsou úložiště pojmenovaných hodnot, každá text, číslo, nebo true či false, uložená na serveru pro každého hráče a pro celý svět. Karta, odpověď v dialogu, příkaz nebo skript hodnotu nastaví, a karty, dialogy, brány a popisky ji testují nebo ukazují ve svém textu. Hodnota nepotřebuje soubor: nastavit jde jakékoli platné jméno. Soubor jméno deklaruje, aby určil jeho typ, dal mu výchozí hodnotu, omezil jeho délku nebo ho vyřadil z uložení. Jméno má 1 až 64 znaků `a` až `z`, `0` až `9`, `_`, `.`, `:`, `/` a `-`, bez velkých písmen a mezer.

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

| Klíč      | Povinné | Hodnota                     | Výchozí | Co dělá                                                                                                                                                                           |
| --------- | ------- | --------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`    | ano     | text                        | žádný   | Jméno hodnoty. Položka s neplatným jménem se přeskočí a log to řekne. Jméno, které už bylo deklarováno v dřívějším souboru, si drží první deklaraci a log uvede ten soubor        |
| `type`    | ne      | `text`, `number`, `bool`    | `text`  | Co hodnota drží. Cokoli jiného se zapíše do logu a položka se přeskočí                                                                                                            |
| `default` | ne      | text, číslo nebo true/false | žádný   | Co čtení dá, dokud nic není nastaveno, pro hráče nebo svět. Počítá se jako nastavené, když se ptá kontrola. Výchozí hodnota špatného typu se zapíše do logu a hodnota žádnou nemá |
| `max`     | ne      | celé číslo, 1 až 256        | `256`   | Nejdelší délka textové hodnoty. Hodnota mimo 1 až 256 se zapíše do logu a použije se `256`                                                                                        |
| `persist` | ne      | logická hodnota             | `true`  | `true`: hodnota se ukládá se světem. `false`: nikdy se neukládá, takže hodnota světa po restartu zmizí a hodnota hráče zmizí, když se odhlásí                                     |

Hráč má vlastní hodnoty a svět má své: každé drží nejvýš 64. Hráč nejdřív čte svou vlastní hodnotu, potom světovou a nakonec výchozí. Nastavení, které poruší limit, se odmítne a zapíše do logu a nic nezmění: neplatné jméno, typ, který se liší od deklarace, text delší než `max` (nebo 256 pro jméno bez souboru), hodnota, která není text, číslo ani true či false, nebo plné úložiště. Nastavení hodnoty na to, co už je, nedělá nic. Po přenačtení se uložená hodnota, která už neodpovídá své deklaraci, odstraní a log to řekne.

#### Kontroly

Kontrola testuje jednu hodnotu. `data` přijímá jednu kontrolu nebo seznam a musí platit každá. Čte se v `when` karty, v `when` odpovědi v dialogu, v `when` položky popisku a v `unlock` brány.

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

| Klíč      | Povinné | Hodnota                     | Výchozí | Co dělá                                                                                                                                                                        |
| --------- | ------- | --------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`    | ano     | text                        | žádný   | Hodnota, která se testuje. Kontrola bez jména se přeskočí a log to řekne                                                                                                       |
| `is`      | ne      | text, číslo nebo true/false | žádný   | Hodnota se musí rovnat tomuto. Text se porovnává přesně, včetně velkých písmen. Hodnota jiného typu se mu nikdy nerovná                                                        |
| `isNot`   | ne      | text, číslo nebo true/false | žádný   | Hodnota se tomuto nesmí rovnat                                                                                                                                                 |
| `atLeast` | ne      | číslo                       | žádný   | Hodnota musí být číslo a alespoň tolik. Hodnota, která není číslo, neprojde                                                                                                    |
| `atMost`  | ne      | číslo                       | žádný   | Hodnota musí být číslo a nejvýš tolik                                                                                                                                          |
| `set`     | ne      | logická hodnota             | `true`  | `true`: hodnota musí být nastavená, i výchozí hodnotou, a ostatní klíče ji pak testují. `false`: kontrola platí jen dokud hodnota nastavená není, a ostatní klíče se nepoužijí |

Položka popisku testuje hodnoty, které klient drží, viz níže. Karta, dialog nebo brána testuje serverové hodnoty pro hráče, pro kterého je.

#### Nastavování hodnot

Karta, odpověď v dialogu, příkaz a skript nastavují hodnoty. V souboru karty a v odpovědi drží `sets` hodnoty pro hráče a `worldSets` hodnoty pro celý svět, jako `name: value`.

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
| `sets`      | ne      | objekt  | žádný   | Hodnoty nastavené pro hráče. Hodnota, která není text, číslo nebo true/false, se zapíše do logu a přeskočí, a ostatní se použijí        |
| `teamSets`  | ne      | objekt  | žádný   | Hodnoty nastavené pro tým, ve kterém je hráč, když pravidlo zabere, ve stejném tvaru. Hráč bez týmu nenastaví nic a ladicí log to řekne |
| `worldSets` | ne      | objekt  | žádný   | Hodnoty nastavené pro svět, ve stejném tvaru                                                                                            |

Jen soubory karet a odpovědi v dialogu čtou tyto klíče. Nastavení, které pravidla odmítnou, se zapíše do logu a ostatní pokračují.

#### Zobrazení hodnot v textu

`{data:name|fallback}` v textu se nahradí hodnotou. Bez hodnoty se použije text za `|`, nebo nic, když `|` chybí. Záložní text končí prvním `}`, takže žádný nemůže obsahovat. Jméno se ořízne a prázdné jméno se v popisku zapíše do logu a text se nechá tak, jak je napsán. Číslo se ukáže bez `.0` a true nebo false se ukáže jako to slovo. Funguje v `title` a `lines` karty, v `title` dialogu, v `title` a `lines` uzlu, v `text` odpovědi a v `lines` popisku. Karta nebo dialog ukáže serverovou hodnotu pro hráče, kterému se ukazuje.

#### Co se ukládá

Hodnoty se ukládají do uložení světa, hráčovy pod jeho id, kromě těch deklarovaných s `persist` nastaveným na `false`. Odhlášení si hráčovy hodnoty ponechá, kromě těchto. Klient s módem dostane při připojení hodnoty světa, hráčovy vlastní a všechny výchozí, totéž znovu po přenačtení a každou změnu hned, jak nastane. Při odpojení je zapomene. Právě je čte popisek. Textová hodnota přijde klientovi bez formátovacích kódů. Klient bez módu, nebo jakýkoli klient při zapnutém `vanillaClients`, nedostane nic, takže popisek s `when` nebo `{data:}` tam spadne na záložní text; karty, dialogy a brány běží na serveru a na tom nezávisí.

`/rdplserver data` čte a nastavuje hodnoty, viz [Příkazy synchronizovaných dat](11-reference.md#příkazy-synchronizovaných-dat), a skript se k nim dostane přes `sync` a `synced`, viz [Objekt rdpl](09-control-1.md#objekt-rdpl).

Prvek HUD se zobrazí nebo skryje podle synchronizované hodnoty přes klíč `synced` v jeho bloku `show`, viz [Soubory HUD](09-control-1.md#soubory-hud).

### Síť

*varianty entit*

| Klíč                | Povinný | Hodnota    | Výchozí | Co dělá                                                                                                                    |
| ------------------- | ------- | ---------- | ------- | -------------------------------------------------------------------------------------------------------------------------- |
| `trackingRange`     | ne      | celé číslo | `80`    | Jak daleko se klientovi o ní říká                                                                                          |
| `trackVelocity`     | ne      | boolean    | `true`  | `true`: posílá i její rychlost, nejen polohu. `false`: posílá se jen poloha, což šetří provoz u věcí, které se sotva hýbou |
| `trackingFrequency` | ne      | celé číslo | `3`     | Jak často, v ticích                                                                                                        |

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

| Klíč                 | Povinný | Hodnota | Výchozí     | Co dělá                                                                                                                                                                                                                  |
| -------------------- | ------- | ------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `bossBar`            | ne      | objekt  | žádný       | Ukazuje hráčům poblíž ukazatel bosse, dokud tvor žije                                                                                                                                                                    |
| `bossBar.name`       | ne      | text    | jméno tvora | Název na ukazateli                                                                                                                                                                                                       |
| `bossBar.color`      | ne      | text    | `purple`    | `pink`, `blue`, `red`, `green`, `yellow`, `purple` nebo `white`                                                                                                                                                          |
| `bossBar.style`      | ne      | text    | `progress`  | `progress`, `notched_6`, `notched_10`, `notched_12` nebo `notched_20`                                                                                                                                                    |
| `bossBar.background` | ne      | objekt  | žádný       | Textura vykreslená za ukazatelem a jeho názvem: `texture` (`namespace:cesta.png`, povinná), `width` a `height` (výchozí 182 a výška řádku ukazatele), `x` a `y` (posun od levého horního rohu řádku s názvem, výchozí 0) |

Každý tvor má vlastní ukazatel, který vidí všichni hráči v dosahu jeho `trackingRange`. Ukazatel sleduje zdraví tvora, takže se při zranění vyprazdňuje, a zmizí, když tvor zemře, je odstraněn nebo se uvolní jeho chunk. Pozorovatelé (spectator) ho nevidí. Neznámá hodnota `color` nebo `style` se zapíše do logu a použije se výchozí. Bez `bossBar` se nic nemění.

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

| Klíč                                                                           | Povinný | Hodnota                                                     | Výchozí        | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------------------------------------------------------------------ | ------- | ----------------------------------------------------------- | -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `phases`                                                                       | ne      | seznam                                                      | žádný          | Fáze zdraví tvora. Řadí se podle `below` a tvor je ve fázi, dokud je jeho podíl zdraví pod `below` této fáze                                                                                                                                                                                                                                                                                                                            |
| `phases[].below`                                                               | ano     | číslo, nad 0 a pod 1                                        | žádný          | Podíl zdraví, pod kterým fáze platí. Zásah, který překročí několik prahů, vstoupí jen do nejhlubší fáze. Dvě fáze se stejným `below`: pozdější se zapíše do logu a zahodí                                                                                                                                                                                                                                                               |
| `phases[].attributes`                                                          | ne      | objekt                                                      | žádný          | Stejné názvy jako `attributes`. Ve fázi hodnota nahradí vlastní hodnotu tvora. `maxHealth` se odmítne chybou v logu, protože by posunul samotný práh                                                                                                                                                                                                                                                                                    |
| `phases[].tasks`                                                               | ne      | seznam                                                      | žádný          | Stejná syntaxe jako `tasks`. Přidají se při vstupu do fáze; co fáze přidala nebo odebrala, se při odchodu vrátí zpět                                                                                                                                                                                                                                                                                                                    |
| `phases[].leaveRuns`                                                           | ne      | id funkce                                                   | žádný          | Funkce spuštěná nad tvorem, když přejde z této fáze do jiné, například když ho léčení vrátí nad `below` fáze                                                                                                                                                                                                                                                                                                                            |
| `phases[].charges`, `phases[].pounces`, `phases[].gusts`, `phases[].gustPower` | ne      | jako mimo `phases`                                          | vypnuto        | Útočné chování, které je zapnuté jen ve fázi. Tvor potřebuje `hostile`, stejně jako u týchž klíčů mimo `phases`. Chování, které tvor už má sám, se nepřidá podruhé                                                                                                                                                                                                                                                                      |
| `phases[].bossBar`                                                             | ne      | objekt, jako `bossBar`                                      | ukazatel tvora | Ve fázi nahradí název, barvu, styl a pozadí ukazatele. Vyžaduje `bossBar` u samotného tvora, jinak se zapíše do logu a zahodí                                                                                                                                                                                                                                                                                                           |
| `phases[].when`                                                                | ne      | objekt, jako `when` karty                                   | žádný          | Fáze je zapnutá jen tehdy, když podmínky platí u tvora, navíc k `below`. Zde se čtou: `biomes`, `environments`, `season`, `dimensionIs`, `structures`, `radius`, `caveRegions`, `timeFrom`, `timeTo`, `dayAtLeast`, `tag`, `noTag` a `data`. Klíče o hráči se ignorují                                                                                                                                                                  |
| `phases[].script`                                                              | ne      | text, kód skriptu                                           | žádný          | Běží jako tvor, když vstoupí do fáze a když z ní odejde, po `runs` nebo `leaveRuns`. Jeden skript slouží oběma a vidí `entering`: `true`, když tvor vstupuje do fáze, `false`, když z ní odchází. Skript, který selže, nic nezmění; jeho logování je v kapitole Ovládání. Použij `phases[].script` nebo `phases[].scriptFile`, ne obojí. Celý kontrakt viz [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici) |
| `phases[].scriptFile`                                                          | ne      | cesta pod `scripts/`, končí na `.js`                        | žádný          | Stejné jako `phases[].script`, jen čteno ze souboru. Cesta nesmí obsahovat `..`                                                                                                                                                                                                                                                                                                                                                         |
| `phases[].args`                                                                | ne      | objekt                                                      | žádný          | Dostane se ke skriptu jako `args`. Cokoli jiného než objekt se zaloguje a ignoruje                                                                                                                                                                                                                                                                                                                                                      |
| `phases[].include`                                                             | ne      | cesta nebo seznam cest pod `scripts/`, každá končí na `.js` | žádný          | Soubory `.js` běží jako první, ve stejném rozsahu jako skript. Špatná cesta se zaloguje a skript se zahodí                                                                                                                                                                                                                                                                                                                              |

Fáze sledují zdraví oběma směry: boss, který se vyléčí nad práh, se vrátí do předchozí fáze, nebo do základu. Každá fáze stojí sama za sebe. Přechod z jedné fáze do druhé nejdřív vrátí první, takže ve příkladu druhá fáze nemá ani výpad, ani úkol navíc z první. Do uložené hry se nic nezapisuje; fáze se při načtení tvora znovu určí ze zdraví. Jakýkoli jiný klíč ve fázi, například `swoops`, `digs` nebo `throws` (potřebují přípravu při vzniku tvora), se zapíše do logu a ignoruje.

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
        { "tag": "c:ingots/iron" }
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

`storage` dává variantě jakékoli entity sloty na předměty, nádrž na tekutinu a zásobník energie, každý jen tehdy, když je napsán jeho objekt. Každý se nabízí jako schopnost entity pro předměty, tekutiny nebo energii, takže se k němu dostane vše, co do entity přesouvá předměty, tekutinu nebo energii. Kde základní entita tuto schopnost sama obsluhuje, jako to dělá mob pro své ruce a brnění a kůň nebo vozík s truhlou pro svůj inventář, odpovídá úložiště balíčku místo ní, na každé straně. Hráč otevře obrazovku plížením a kliknutím pravým tlačítkem na entitu. Obsah se ukládá spolu s entitou.

| Klíč           | Povinný | Hodnota                       | Výchozí  | Co dělá                                                                                                                                                                                                                                                                                                                                            |
| -------------- | ------- | ----------------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `items`        | ne      | objekt                        | žádný    | Dává entitě pole na předměty. Plocha jsou tři řady po 9: každý ukazatel tekutiny nebo energie zabere jednu řadu a pole zbytek, takže 1x9 s oběma ukazateli, 2x9 s jedním a 3x9 se žádným. Bez `items` se zobrazí jen ukazatele                                                                                                                     |
| `fluid`        | ne      | objekt                        | žádný    | Jedna nádrž na tekutinu                                                                                                                                                                                                                                                                                                                            |
| `energy`       | ne      | objekt                        | žádný    | Jeden zásobník Forge Energy                                                                                                                                                                                                                                                                                                                        |
| `openedBy`     | ne      | `anyone` nebo `owner`         | `anyone` | `owner` dovolí otevřít úložiště jen hráči, ke kterému je entita připoutaná, stejným poutem, které jí dává příkazy; každý jiný uvidí zprávu na liště akcí                                                                                                                                                                                           |
| `nesting`      | ne      | ano/ne                        | `true`   | `false` odmítne kontejnerové předměty, takže měšec nejde uložit do slotů entity                                                                                                                                                                                                                                                                    |
| `dropsOnDeath` | ne      | boolean                       | `true`   | `true`: uložené předměty se rozsypou jako volné předměty tam, kde entita zemře. `false`: ztratí se. Tekutina a energie se ztratí tak jako tak                                                                                                                                                                                                      |
| `runsDry`      | ne      | `stops`, `slows` nebo `hurts` | `stops`  | Co se stane, dokud nemůže zaplatit plnou sekundu `use`. `stops`: přestane myslet a stojí, kde je, její úkoly, cíle a chování všechno ustanou, dokud se nedoplní, ačkoli stále padá a lze ji strkat. `slows`: pohybuje se poloviční rychlostí. `hurts`: každou sekundu utrží 1 poškození, jako při hladovění, takže ji `immuneTo` s `starve` ušetří |

**Chod na to, co nese.** `use` na nádrži nebo zásobníku je provozní náklad: jednou za sekundu z něj entita tolik odebere, mimo `transfer`, `buckets` i filtry. Když některé z nich drží méně než plnou sekundu `use`, entita došla: nic dalšího se neodebírá, `runsDry` rozhodne, co se stane, a hned po doplnění se vrátí k normálu. Utrácí jen živý tvor; na základu, který není živý, jako vozík, `use` nedělá nic.

`items`:

| Klíč     | Povinný | Hodnota               | Výchozí | Co dělá                                     |
| -------- | ------- | --------------------- | ------- | ------------------------------------------- |
| `filter` | ne      | seznam položek filtru | žádný   | Co pole přijímají. Bez něj přijímají cokoli |

`fluid`:

| Klíč       | Povinný | Hodnota                   | Výchozí | Co dělá                                                                                                                                                                                                             |
| ---------- | ------- | ------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `capacity` | ano     | celé číslo, mB            | žádný   | Kolik nádrž pojme                                                                                                                                                                                                   |
| `filter`   | ne      | seznam položek filtru     | žádný   | Které tekutiny nádrž přijímá. Bez něj přijímá cokoli                                                                                                                                                                |
| `buckets`  | ne      | boolean                   | `false` | `true`: kliknutí pravým tlačítkem kbelíkem nebo jinou nádobou na tekutinu, bez plížení, ji vyprázdní do nádrže nebo naplní z nádrže. Kliknutí, které nepřesune žádnou tekutinu, se nechá entitě. `false`: nedělá to |
| `use`      | ne      | celé číslo, mB za sekundu | `0`     | Kolik z nádrže entita spotřebuje každou sekundu, co žije. `0` nestojí nic                                                                                                                                           |

`energy`:

| Klíč       | Povinný | Hodnota                   | Výchozí     | Co dělá                                                           |
| ---------- | ------- | ------------------------- | ----------- | ----------------------------------------------------------------- |
| `capacity` | ano     | celé číslo, FE            | žádný       | Kolik energie pojme                                               |
| `transfer` | ne      | celé číslo, FE            | bez omezení | Nejvíce energie přesunuté dovnitř nebo ven jednou operací         |
| `use`      | ne      | celé číslo, FE za sekundu | `0`         | Kolik energie spotřebuje každou sekundu, co žije. `0` nestojí nic |

Položka filtru. Rozhoduje první položka, která odpovídá, a cokoli, čemu žádná položka neodpovídá, se odmítne:

| Klíč    | Povinné      | Hodnota          | Výchozí | Co dělá                                                                                                    |
| ------- | ------------ | ---------------- | ------- | ---------------------------------------------------------------------------------------------------------- |
| `item`  | jedno ze tří | id předmětu      | žádný   | Předmět jako `namespace:name`                                                                              |
| `tag`   | jedno ze tří | id tagu předmětů | žádný   | Každý předmět pod tímto tagem, například `c:ingots/iron`                                                   |
| `fluid` | jedno ze tří | id tekutiny      | žádný   | Tekutina podle svého id, například `minecraft:water`. Čte ji jen filtr tekutin                             |
| `max`   | ne           | celé číslo       | `0`     | Nejvíce, co se z toho drží najednou, počítáno přes všechny sloty, nebo v mB u tekutiny. `0` je bez omezení |

### Rakety Ad Astra

*varianty entit*

Varianta rakety Ad Astra může změnit její úroveň, palivovou nádrž, náklad a užitečné zatížení. Potřebuje nainstalovaný Ad Astra a bez něj nedělá nic: objekt `adastra` se ignoruje, předmět typu `rocket` se vynechá a o tom to píše do logu. `RDPLExampleAdAstra.zip` (namespace `rdplplanets`) obsahuje funkční balíček.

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

Předmět, který ji položí, leží v `<namespace>/items/supply_rocket.json`. Jeho `rocket` jmenuje variantu:

```json
{
  "type": "rocket",
  "rocket": "mypack:supply_rocket"
}
```

Raketu lze postavit na `ad_astra:tier_1_rocket`, `ad_astra:tier_2_rocket`, `ad_astra:tier_3_rocket` nebo `ad_astra:tier_4_rocket`, nebo na libovolné rakete, kterou jiný mód přidá do tabulky raket Ad Astry. U jiné entity se objekt ignoruje a o tom log píše. Předmět položí raketu stejně jako vlastní raketové předměty Ad Astry, skládá se jen po jednom kuse a nehoří. Její palivová nádrž pojme `fuelTank`.

Dejte předmětu model, jehož rodičem je model základního předmětu rakety, v souboru `assets/<namespace>/models/item/supply_rocket.json`. Pak se raketa v ruce i v inventáři zobrazí stejně jako vlastní raketové předměty Ad Astry. Bez něj předmět ukáže chybějící model.

```json
{
  "parent": "ad_astra:item/tier_1_rocket"
}
```

| Klíč              | Povinné | Hodnota               | Výchozí         | Co dělá                                                                                                                                                                                  |
| ----------------- | ------- | --------------------- | --------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tier`            | ne      | int                   | základní rakety | Úroveň rakety, která určuje, kam doletí                                                                                                                                                  |
| `fuelTank`        | ne      | int, mB               | základní rakety | Velikost palivové nádrže                                                                                                                                                                 |
| `cargoSlots`      | ne      | int                   | žádný           | Ignoruje se. Menu rakety Ad Astra má na každé úrovni pevných 2x4 nákladní sloty, takže varianta, která ho nastaví, dostane jedno varování v logu                                         |
| `cargo`           | ne      | seznam položek filtru | žádný           | Co nákladní sloty přijmou. Bez něj přijmou cokoli. Položky jsou jako u [`storage`](#úložiště) s `item` nebo `tag` a `max`; položka `oreDict` se přeskočí s varováním, takže pojmenuj tag |
| `requiredPayload` | ne      | seznam                | žádný           | Co musí být v nákladu, než raketa odstartuje. Každá položka je `item` nebo `tag` a `count`, výchozí `1`. Dokud tam není, raketa zůstává na zemi a cestující dostane zprávu, co chybí     |
| `payload`         | ne      | seznam                | žádný           | Co nese nově vyrobený předmět rakety, naložené do nákladu při prvním položení. Každá položka je `item` a `count`, výchozí `1`. Raketa vzatá a položená znovu se nenaloží znovu           |

## Krmiva k rozmnožování

*tvorové a nebezpečí*

`<namespace>/breeding/*.json`

Název souboru si zvolíte sami, čte se jen složka a více souborů se skládá.

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye"], "temptSpeed": 1.2 }
  ]
}
```

| Klíč         | Povinné | Hodnota            | Výchozí | Co dělá                                                              |
| ------------ | ------- | ------------------ | ------- | -------------------------------------------------------------------- |
| `entity`     | ano     | id entity          | žádný   | Zvíře podle přesného id. Podtřídy se nepárují                        |
| `items`      | ano     | seznam id předmětů | žádný   | Krmiva                                                               |
| `temptSpeed` | ne      | číslo              | `1.0`   | Jak rychle zvíře jde za hráčem, který drží některý z těchto předmětů |

Tato krmiva se přidají k tomu, co zvíře už přijímá. Krmí ho stejně jako jeho vlastní potrava: pravý klik dá dospělé zvíře do lásky a urychlí mládě. Koně, osli, muly a lamy musí být ochočení a dospělí, jako u zlaté mrkve, a krmivo hříbě neléčí ani neroste. Zvíře, které už následuje svou vlastní potravu, následuje i hráče, který drží tyto předměty, a to rychlostí `temptSpeed`; ostatní nezačnou následovat. Modované zvíře funguje podle svého id, pokud jeho vlastní třída sama rozhoduje o své potravě.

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

| Klíč                                                                                                                                                                                                                                                                                                                                                                                                    | Povinný | Hodnota                                       | Co dělá                                                                                                                                                                                                                                                                                                   |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------- | --------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                                                                                                                                                                                                                                                                                                                                                                                              | ano     | seznam id                                     | Moby, na které se přepsání použije. Každá položka je úplné id, holé jméno brané jako `minecraft:`, `@modid` pro každý mob módu, nebo `/regex/` porovnaný s úplným id. Seznam může tyto tvary míchat. Výběry podle týmu, tagu a druhu se nepřijímají                                                       |
| `includesPackTypes`                                                                                                                                                                                                                                                                                                                                                                                     | ne      | logická hodnota                               | `true`: přepsání dosáhne i na entity z balíčku, které `entities` zachytí podle jejich vlastního id. `false`, výchozí: nedosáhne                                                                                                                                                                           |
| `requires`                                                                                                                                                                                                                                                                                                                                                                                              | ne      | seznam id módů nebo jmenných prostorů balíčků | Přepsání se vynechá, pokud nejsou přítomny všechny                                                                                                                                                                                                                                                        |
| `attributes`                                                                                                                                                                                                                                                                                                                                                                                            | ne      | objekt                                        | Klíče varianty, které nastavují atributy moba, například `max_health`. Fungují `max_health`, `maxHealth` i `generic.maxHealth`                                                                                                                                                                            |
| `brain`                                                                                                                                                                                                                                                                                                                                                                                                 | ne      | objekt                                        | Upravuje mozek moba, který ho má, například vesničana nebo piglina, na místě: `memories`, `sensors` a `activities`, s `"-name"` a `"-*"` pro odebrání uvnitř aktivity. Bere objekt tak, jak je, bez obalu `add` a `remove`. Viz Mozky v Úkolech                                                           |
| `tasks`                                                                                                                                                                                                                                                                                                                                                                                                 | ne      | objekt                                        | `remove`: seznam názvů úkolů, kde `*` nejdřív smaže všechny úkoly a cílové úkoly. `add`: seznam objektů úkolů, jako v tabulce úkolů varianty entity                                                                                                                                                       |
| `sounds`                                                                                                                                                                                                                                                                                                                                                                                                | ne      | objekt                                        | Zvuky podle události, jako pod `sounds` varianty entity                                                                                                                                                                                                                                                   |
| `silent`, `glowing`, `invisible`, `fireproof`, `invulnerable`, `noAI`, `leftHanded`, `persistent`, `name`, `showName`, `scale`, `immuneTo`, `ignoresEffects`, `jumpMultiplier`, `fallDamage`, `hitFire`, `teleports`, `leashable`, `steerable`, `effects`, `equipment`, `absorption`, `hurtResistance`, `stepHeight`, `knockback`, `climbs`, `pathPriorities`, `despawns`, `despawnAfter`, `experience` | ne      | stejné jako u varianty                        | Každý má stejný význam jako u varianty entity                                                                                                                                                                                                                                                             |
| `spawns.add`                                                                                                                                                                                                                                                                                                                                                                                            | ne      | seznam spawn položek                          | Přidá se ke spawnům moba. Položka přijímá klíče spawn položky plus `biomes` a `biomeTypes`. `#tag` v `biomes` pojmenovává tag biomu, a tady je platný. Přidávání spawnů vyžaduje přesná id entit. `seasons` a `dimensions` se nepodporují: položka s kterýmkoli z nich zapíše chybu do logu a přeskočí se |
| `spawns.remove`                                                                                                                                                                                                                                                                                                                                                                                         | ne      | seznam id nebo názvů biomů                    | Spawny v těchto biomech se odeberou, dřív než se použije jakýkoli `add`                                                                                                                                                                                                                                   |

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
| `modelBase`                                                                    | ne      | id entity                                                         | základní model bipeda | Mob, jehož model si entita půjčí, když `model` není nastaven. Jen pro druhy living, mob a animal. Několik vanilkových modelů čte vlastního moba a nepůjčují se; log říká, které                               |
| `model`                                                                        | ne      | umístění souboru `.geo.json`                                      | žádný                 | Model z Blockbenche, který se vykreslí místo `modelBase`. Jen pro druhy living, mob a animal. Viz Modely a animace z Blockbench níže                                                                          |
| `animations`                                                                   | ne      | umístění souboru `.animation.json`                                | žádný                 | Animace pro `model`. Vyžaduje `model`                                                                                                                                                                         |
| `animationStates`                                                              | ne      | objekt                                                            | žádný                 | Která animace hraje kdy: `idle`, `walk`, `attack`, `hurt` a `death`, každá celým jménem animace v souboru. Vyžaduje `animations`                                                                              |
| `heldBone`                                                                     | ne      | název kosti                                                       | žádný                 | Kost `model`, která nese držený předmět. Potřebuje `model`                                                                                                                                                    |
| `headBone`                                                                     | ne      | název kosti                                                       | žádný                 | Kost `model`, která nese předmět hlavy. Vyžaduje `model`                                                                                                                                                      |
| `babyScale`                                                                    | ne      | desetinné číslo, nejméně `0.05`                                   | `1.0`                 | Měřítko mláďat. Vyžaduje `model`                                                                                                                                                                              |
| `creatureType`                                                                 | ne      | `monster`, `creature`, `ambient` nebo `water`                     | nenastaveno           | Který druh spawnu entita počítá. Pokud není nastaveno, rozhodne druh: `mob` se počítá jako `monster`, `animal` jako `creature` a `living` nepatří do žádné z těchto čtyř. Jen pro druhy living, mob a animal  |
| `ai`                                                                           | ne      | `tasks` nebo `brain`                                              | `tasks`               | Kterým AI nový typ myslí. `brain` postaví celý mozek z `brain`; viz Mozky v Úkolech. Druhy mob a animal                                                                                                       |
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
| `breeding`                                                                     | ne      | objekt                                                            | žádný                 | `items`, na čem se rozmnožuje, a `child`, id entity, výchozí je sama. Druh animal                                                                                                                             |
| `taming`                                                                       | ne      | objekt                                                            | žádný                 | `items` a `chance`. Dělá zvíře ochočitelným                                                                                                                                                                   |
| `launchers`                                                                    | ne      | seznam                                                            | žádný                 | Libovolný předmět z libovolného módu nebo vanilly, který entitu vystřeluje kliknutím pravým tlačítkem: `item`, `velocity`, `inaccuracy`, `cooldown` v sekundách, `consume`, `sound`. Druhy projectile a arrow |
| `attributes`                                                                   | ne      | objekt                                                            | žádný                 | Libovolný vanilkový název, nebo název s dvojtečkou pro vlastní atribut, který začíná na 0. Funguje i u varianty                                                                                               |

Typ je soubor v `entities/` jako varianta, takže `tasks`, `spawns`, `storage` a ostatní klíče varianty fungují i na něm. Klíče, které má jen typ, jako `modelBase`, `model`, `heldBone` a `creatureType`, se na variantě ignorují a varianta dostane varování. Čluny a tridenty nejsou druhy.

RDPL typu nedává jméno. Hra hledá `entity.<namespace>.<path>`, takže tento řádek přidej do vlastního `assets/<namespace>/lang/en_us.json` balíčku; bez něj ukazují vejce na vyvolání a jmenovka syrový klíč.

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

Stav, který vynecháš, spadne na další níže; když žádný nezbyde, model stojí v klidové pozici. `death`, `hurt` a `attack` vždy sedí na časování hry, ať je délka animace jakákoli. `loop` může být `true`, `false` nebo `"hold_on_last_frame"`. Klíčové snímky mohou být lineární nebo `catmullrom`; jiný `lerp_mode` se přehraje jako lineární a log to řekne. Hlava moba sama nesleduje pohled: k tomu použij v animaci stavu `query.head_x_rotation` a `query.head_y_rotation`.

**Molang.** Hodnota klíčového snímku může být výraz Molang z této podmnožiny:

| Část       | Co se čte                                                                                                                                                           |
| ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Matematika | čísla, `+ - * /`, závorky, `math.pi`, `math.sin`, `math.cos` (ve stupních), `math.abs`, `math.min`, `math.max`, `math.clamp`, `math.lerp`, `math.floor`, `math.mod` |
| Dotazy     | `query.anim_time`, `query.life_time`, `query.ground_speed`, `query.head_x_rotation`, `query.head_y_rotation`; `q.` funguje i pro `query.`                           |

Cokoli jiného, například `variable.`, `math.random`, porovnání nebo `?:`, vyřadí tu jednu animaci; log jmenuje animaci, kost a výraz. Dělení nulou dá 0.

**Když je soubor vadný.** Model, který nejde použít (dvě kosti se stejným jménem, rodič, který chybí nebo tvoří smyčku, kostka bez velikosti), se odmítne celý, log to jednou vysvětlí a mob si ponechá `modelBase` nebo model bipeda. Vadná animace se zahodí sama a ostatní hrají dál. Animace, která hýbe kostí, jakou model nemá, tu kost přeskočí. F3+T načte každý model a animaci znovu, takže balíček lze upravit za běhu hry.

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
  "entities": ["#monster"],
  "weight": 3,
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
| `picksUpLoot`             | ne      | true nebo false                                             | žádný           | Nastavuje `canPickUpLoot`: `true` nechá mob sbírat upuštěné předměty, `false` mu to zakáže. Když chybí, mob zůstane beze změny                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `digs`                    | ne      | true nebo false                                             | `false`         | `true`: kopání jako u varianty entity: cíl kopání a hráč vybraný bez výhledu. `false`: mob nekopá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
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
| `breaksDoors`             | ne      | true nebo false                                             | `false`         | `true`: mob má úkol `breakDoor`. `false`: mob dveře nerozbíjí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `random.armor`            | ne      | číslo 0 až 1                                                | `0`             | Šance, že mob dostane brnění, nejdřív helmu, když je prázdná                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `random.armorPiece`       | ne      | číslo 0 až 1                                                | `0`             | Šance, že se doplní každý další prázdný slot brnění, poté co uspěl `armor`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `random.weapon`           | ne      | číslo 0 až 1                                                | `0`             | Šance na zbraň v hlavní ruce, jen když je prázdná, ne u střelců, ne když je nastaveno `digs`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `random.offhand`          | ne      | číslo 0 až 1                                                | `0`             | Šance na štít, jen když je vedlejší ruka prázdná                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `random.enchant`          | ne      | číslo 0 až 1                                                | `0`             | Šance, že každý předmět, který hodnost v losování dostala, bude začarován na úrovni podle `random.enchantLevel`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `random.enchantLevel`     | ne      | celé číslo 1 až 100, nebo seznam dvou, menší první          | `[5, 29]`       | Úroveň, kterou začarovaný předmět dostane: jedno číslo pro pevnou úroveň, nebo seznam dvou pro rozsah. Čte se s `random.enchant`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `random.exclude`          | ne      | seznam id předmětů nebo id modů                             | prázdný         | Vyřadí předměty nebo celé mody z losování. Id předmětu, které hra nezná, hodnost přeskočí. Holé id modu (bez `:`) je v pořádku, když mod chybí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `steals`                  | ne      | true nebo false                                             | `false`         | `true`: mob dojde ke kontejneru, který hráč otevřel, a upustí jeden předmět u svých nohou, viz níže. `false`: mob nekrade                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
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

Škálování určuje, jak moc hodnost s časem a vzdáleností sílí. Při každém spawnu se určí počet kroků: obtížnost světa krát `scaling.difficulty`, plus jeden krok za každých `daysPerStep` celých dnů světových hodin (hodin hlavního světa), plus jeden krok za každých `distancePerStep` celých bloků od spawnu světa. Každý krok přidá svou hodnotu `scaling` k odpovídajícímu násobiteli nebo šanci. Kroky se určí jednou, při spawnu, a uloží se s mobem, takže si mob sílu ponechá, i když hodiny běží dál. Počítají se jen celé kroky a hodnota nula danou složku vypne.

Kradoucí mob dojde ke kontejneru, který hráč otevřel, vezme z něj jeden předmět a upustí ho u svých nohou, takže ho hráč najde na zemi. Počítají se jen kontejnery, které hráč otevřel, takže truhla, které se nikdo nedotkl, nebude nikdy vykradena. Herní pravidlo `mobGriefing` nastavené na false krádeže zastaví.

Nové klíče hodnosti fungují stejně jako stejný klíč u varianty entity. Proto `digs` potřebuje drženou nástroj a existuje `digItem`: bez něj by kopající mob s prázdnou rukou neměl čím kopat. Kopající mob rozbije každý blok, pro který je jeho držený nástroj správným nástrojem, a nikdy ne blok nerozbitný. Úkol `breakDoor` funguje u každého pozemního moba, který má `breaksDoors`, nejen u zombií. Chcete-li dát mobovi více vlastností v jednom losování, uveďte je všechny na jedné hodnosti: každá hodnost losuje s vlastní šancí.

## Odměny za maximální zdraví

*tvorové a nebezpečí*

`<namespace>/hearts/*.json`

Soubor zde umožní hráčům získat navíc maximální zdraví ze zdrojů, které pojmenujete: pokroku, pestré stravy z [Pestrosti jídla](04-crafting-loot-and-trade.md#pestrost-jídla), seznamu snědených jídel nebo skóre týmu. Co hráč získal, se ukládá u hráče. Bez souboru se nic nemění.

Název souboru si zvolíte sami, čte se jen složka. `rewards` ze všech souborů se používají společně. U každého klíče nejvyšší úrovně platí první soubor, který ho nastaví, ostatní se zapíší do logu a ignorují.

```json
{
  "startHearts": 10,
  "cap": 20,
  "keepOnDeath": true,
  "style": "bar",
  "sound": "minecraft:entity.player.levelup",
  "particle": "minecraft:heart",
  "heartColors": ["#E8C33A", "#3AA8E8", "#5FD35F", "#B05FE8"],
  "rewards": [
    { "id": "nether", "advancement": "minecraft:nether/root", "hearts": 1 },
    { "id": "varied", "diet": 4, "hearts": 1, "repeat": "always", "times": 3 },
    { "id": "taster5", "diet": 5, "dietCount": "lifetime", "hearts": 1 },
    { "id": "fish", "foods": ["minecraft:cod", "minecraft:cooked_cod", "#c:foods/raw_fish", "minecraft:bread"], "count": 3, "hearts": 1 },
    { "id": "champ", "team": "red", "objective": "wins", "scoreAtLeast": 5, "hearts": 2, "requires": ["somepack"], "message": "mypack.hearts.champ" }
  ]
}
```

| Klíč          | Povinný | Hodnota                              | Výchozí                                        | Co dělá                                                                                                                          |
| ------------- | ------- | ------------------------------------ | ---------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------- |
| `startHearts` | ne      | číslo, 0,5 nebo více, po krocích 0,5 | `10`                                           | Srdce, která hráč má, než nějaká získá; `10` je vanilla                                                                          |
| `cap`         | ne      | číslo, `startHearts` nebo více       | žádný                                          | Nejvyšší celkový počet srdcí včetně počátečních                                                                                  |
| `keepOnDeath` | ne      | true nebo false                      | `true`                                         | `true`: získané počty se přes smrt zachovají. `false`: smrt vrátí každý získaný počet na 0                                       |
| `keepOnRound` | ne      | true nebo false                      | `true`                                         | `true`: získané počty se zachovají při resetu kola i při jeho startu. `false`: obojí vynuluje získaný počet každého online hráče |
| `style`       | ne      | `bar` nebo `chat`                    | `bar`                                          | Kde se zobrazí zpráva o udělení: na action baru, nebo v chatu                                                                    |
| `sound`       | ne      | ID zvuku nebo `""`                   | `""`                                           | Přehraje se u hráče při udělení                                                                                                  |
| `particle`    | ne      | ID částice nebo `""`                 | `""`                                           | Vytvoří se u hráče při udělení; jen jednoduché částice                                                                           |
| `heartColors` | ne      | seznam `"#RRGGBB"`                   | `["#E8C33A", "#3AA8E8", "#5FD35F", "#B05FE8"]` | Odstín 2., 3. a dalších vrstev srdcí, přičemž se poslední barva opakuje (viz Na obrazovce)                                       |
| `rewards`     | ne      | seznam objektů                       | žádné                                          | Odměny s klíči níže                                                                                                              |

Každá položka `rewards`:

| Klíč                        | Povinný | Hodnota                                     | Výchozí                   | Co dělá                                                                                                                                                                                                                                    |
| --------------------------- | ------- | ------------------------------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `id`                        | ano     | text, v souboru jedinečný                   | žádné                     | Pojmenuje odměnu v uložené hře, takže ho při úpravě odměny zachovejte                                                                                                                                                                      |
| `advancement`               | ne      | ID pokroku                                  | žádné                     | Spouštěč: pokrok je získán                                                                                                                                                                                                                 |
| `diet`                      | ne      | int                                         | žádné                     | Spouštěč: jídlo zvedne hráče na tento počet `distinct` stupně `variety` v [Pestrosti jídla](04-crafting-loot-and-trade.md#pestrost-jídla); s `dietCount` `lifetime` je to počet různých jídel, která hráč kdy snědl, a stupeň není potřeba |
| `foods`                     | ne      | seznam ID předmětů nebo názvů `#tag`        | žádné                     | Spouštěč: jídla k snědení. Každá položka se počítá jednou, při prvním snědení jídla, které jí odpovídá; položka `#tag` je jeden druh jídla                                                                                                 |
| `count`                     | ne      | int, od 1 do délky `foods`                  | délka `foods`             | S `foods`: kolik položek musí být snědeno                                                                                                                                                                                                  |
| `notTeam`                   | ne      | text nebo seznam                            | žádné                     | Spouštěč: hráč není v žádném z těchto týmů                                                                                                                                                                                                 |
| `anyTeam`                   | ne      | ano/ne                                      | `false`                   | Spouštěč: `true` vyžaduje, aby byl hráč v nějakém týmu                                                                                                                                                                                     |
| `team`                      | ne      | název týmu                                  | žádné                     | Spouštěč: hráč je v tomto týmu                                                                                                                                                                                                             |
| `scoreOf`                   | ne      | `player` nebo `team`                        | `player`                  | Spouštěč: čí řádek `objective` se čte, hráčův vlastní, nebo řádek týmu hráče                                                                                                                                                               |
| `objective`, `scoreAtLeast` | ne      | text, int                                   | žádné                     | Spouštěč: skóre hráče v cíli je alespoň toto. Potřeba jsou obě; s `team` musí platit obě                                                                                                                                                   |
| `dietAtLeast`               | ne      | int                                         | žádné                     | Spouštěč: zapamatovaná jídla hráče obsahují alespoň tolik různých jídel (viz Pestrost jídla), nebo s `dietCount` `lifetime` každé jídlo, které hráč kdy snědl. Vyžaduje soubor Pestrosti jídla; s `team` musí platit obě                   |
| `dietCount`                 | ne      | `memory` nebo `lifetime`                    | `memory`                  | S `diet` nebo `dietAtLeast`: počítat zapamatovaná jídla, nebo každé různé jídlo, které hráč kdy snědl                                                                                                                                      |
| `hearts`                    | ano     | číslo větší než 0, po krocích 0,5           | žádné                     | Srdce, která dá jedno udělení                                                                                                                                                                                                              |
| `repeat`                    | ne      | `once_per_player` nebo `always`             | `once_per_player`         | `always`: každý nový spouštěč uděluje znovu                                                                                                                                                                                                |
| `times`                     | ne      | int, 1 nebo více                            | `1`, s `always` neomezeně | Nejvyšší počet udělení, která může jeden hráč z odměny získat                                                                                                                                                                              |
| `requires`                  | ne      | seznam ID módů nebo jmenných prostorů packu | žádné                     | Odměna se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                                          |
| `message`                   | ne      | klíč jazyka nebo `""`                       | `rdpl.hearts.gained`      | Zobrazí se při udělení; `""` nezobrazí nic                                                                                                                                                                                                 |

**Jeden spouštěč na odměnu.** Nastavte přesně jeden z klíčů `advancement`, `diet`, `foods` nebo klíčů podmínky `team`, `objective`, `scoreAtLeast` a `dietAtLeast`. Jinak log uvede soubor a `id` a odměna se přeskočí. `advancement` uděluje, když je pokrok získán. `diet` uděluje, když jídlo zvedne hráče z hodnoty pod tímto počtem `distinct` na něj nebo výš; vyžaduje soubor Pestrosti jídla se stupněm `variety` s tímto `distinct` a bez něj neuděluje nikdy. S `dietCount` `lifetime` potřebuje soubor Pestrosti jídla, ale ne stupeň: uděluje, když počet různých jídel, která hráč kdy snědl, dosáhne `diet`. `foods` uděluje jednou, když snědené položky dosáhnou `count`; `repeat` a `times` se na ně nevztahují. Podmínka týmu, skóre nebo stravy uděluje, když se změní z nepravdy na pravdu, a kontroluje se každých 5 sekund, dokud taková odměna existuje.

**Ukládá se u hráče.** Udělení se počítají po odměnách ve vlastních uložených datech hráče, takže získaná srdce přežijí smrt, odhlášení i změnu dimenze. Maximální zdraví navíc se ukládá u hráče také, takže hráč s maximálním zdravím 24, který se odhlásí na 23, se vrátí s 23. Maximum je `startHearts` plus srdce z každého udělení, nikdy nad `cap`; deset srdcí vanilly odpovídá `startHearts: 10`.

**Zdraví.** Když maximum vzroste, aktuální zdraví vzroste ve stejném poměru. Když klesne, zdraví se sníží na nové maximum. Znovuzrození po smrti zdraví zcela doplní.

**Smrt.** S `keepOnDeath` nastaveným na `true` získaná srdce zůstanou. S `false` smrt vrátí každý počet na 0 a zapomene snědená jídla a odměnu znovu získá až nový spouštěč.

**Dohnání.** Při přihlášení a po `/rdpl reload` se srdce každého přihlášeného hráče přepočítají z uložených počtů a aktuálních pravidel. Odměna, pro kterou hráč ještě nemá počet a jejíž podmínka už platí (pokrok je splněn, stupeň stravy dosažen, snědená jídla dosahují `count`, podmínka týmu nebo skóre platí), se tehdy udělí, bez zprávy. Odměna nastavená smrtí na 0 se znovu nedožene. Odměna odebraná ze souborů si ponechá svůj počet v uložené hře, ale dokud chybí, nic nedává, a počítá se znovu, když se vrátí.

**Na obrazovce.** Zdraví nad 20 nevytváří nové řady srdcí. Každých dalších 10 srdcí je vrstva nakreslená přes stejnou první řadu: druhá vrstva v první barvě z `heartColors`, třetí ve druhé a tak dále. Vrstva ve stavovém vzhledu (jed, wither, mrazení) ukazuje tento vanillový vzhled bez odstínu a absorpce leží nad řadou jako ve vanille. Barvy přicházejí ze serveru, posílají se při přihlášení a po opětovném načtení; klient, který je nedostal, použije výchozí seznam.

### Odebírání srdcí

Soubor se srdci může maximální zdraví také odebírat. Bez `losses` se nikdy nic neodebere a `floor`, `floorDebt`, `floorKills`, `lossHealth`, `lossSound` a `lossParticle` nedělají nic.

```json
{
  "startHearts": 10,
  "floor": 3,
  "floorDebt": false,
  "lossHealth": "keep",
  "lossSound": "minecraft:entity.player.hurt",
  "lossParticle": "minecraft:smoke",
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

| Klíč           | Povinný | Hodnota                              | Výchozí | Co dělá                                                                                                                                                                                                  |
| -------------- | ------- | ------------------------------------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `floor`        | ne      | číslo, 0,5 nebo více, po krocích 0,5 | `0.5`   | Nejméně srdcí, která ztráta může nechat. Nikdy nezvedne hráče, který jich má na začátku méně. Nad `cap` se zapíše do logu a použije se `0.5`                                                             |
| `floorDebt`    | ne      | true nebo false                      | `false` | `true`: ztráta na spodní hranici se přesto počítá a pozdější zisky ji splácejí jako první. `false`: ztráta se na spodní hranici zastaví a nic se nedluží                                                 |
| `floorKills`   | ne      | true nebo false                      | `false` | `true`: ztráta, která by hráče srazila pod spodní hranici, ho místo toho zabije a on se oživí na hranici. `false`: ztráta se zastaví na spodní hranici a hráč žije. Ne u ztrát s `death` ani `while_met` |
| `lossHealth`   | ne      | `keep` nebo `scale`                  | `keep`  | `keep`: zdraví zůstane, jaké je, a sníží se na nové maximum. `scale`: zdraví klesne ve stejném poměru                                                                                                    |
| `lossSound`    | ne      | ID zvuku nebo `""`                   | `""`    | Přehraje se u hráče při ztrátě                                                                                                                                                                           |
| `lossParticle` | ne      | název částice nebo `""`              | `""`    | Vyvolá se u hráče při ztrátě; jen jednoduché částice                                                                                                                                                     |
| `losses`       | ne      | seznam objektů                       | žádné   | Způsoby, jak o srdce přijít, s klíči níže                                                                                                                                                                |

Každá položka `losses`:

| Klíč                                                            | Povinný | Hodnota                                       | Výchozí                                     | Co dělá                                                                                                                                                                                                                                                                          |
| --------------------------------------------------------------- | ------- | --------------------------------------------- | ------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`                                                            | ano     | text, mezi ztrátami souboru jedinečný         | žádné                                       | Pojmenuje ztrátu v uložených datech, proto ho při úpravě položky zachovej                                                                                                                                                                                                        |
| `advancement`                                                   | ne      | ID pokroku                                    | žádné                                       | Spouštěč: pokrok je získán                                                                                                                                                                                                                                                       |
| `foods`, `count`                                                | ne      | jako u odměny                                 | žádné                                       | Spouštěč: jídla jsou snědena. S `repeat: always` začíná seznam po každé ztrátě znovu                                                                                                                                                                                             |
| `team`, `objective`, `scoreAtLeast`, `dietAtLeast`, `dietCount` | ne      | jako u odměny                                 | žádné                                       | Spouštěč: podmínka se změní z nepravdy na pravdu, kontroluje se každých 5 sekund                                                                                                                                                                                                 |
| `invert`                                                        | ne      | true nebo false                               | `false`                                     | `true`: s podmínkou se čte obráceně, takže spouštěčem je změna podmínky z pravdy na nepravdu. `false`: spouštěčem je změna z nepravdy na pravdu. Trest za špatný jídelníček se píše jako `dietAtLeast` s `invert`; potřebuje soubor Pestrost jídla a ztráta nemůže použít `diet` |
| `death`                                                         | ne      | true nebo false                               | `false`                                     | `true`: spouštěč je, když hráč zemře. Totem nebo zrušená smrt nic neodebere. `false`: smrt není spouštěč                                                                                                                                                                         |
| `deathBy`                                                       | ne      | `any`, `player`, `mob` nebo `world`           | `any`                                       | S `death`: kdo ji musel způsobit. `world` je žádný původce nebo vlastní zásah hráče                                                                                                                                                                                              |
| `hearts`                                                        | ano     | číslo nad 0, po krocích 0,5                   | žádné                                       | Kolik srdcí jedna ztráta odebere                                                                                                                                                                                                                                                 |
| `repeat`                                                        | ne      | `once_per_player`, `always` nebo `while_met`  | s `death` `always`, jinak `once_per_player` | `always`: každý nový spouštěč odebere znovu. `while_met`: s podmínkou jsou srdce pryč, jen dokud platí, a nic se neukládá                                                                                                                                                        |
| `times`                                                         | ne      | int, 1 nebo více                              | `1`, s `always` neomezeně                   | Nejvíce ztrát, které z položky jeden hráč dostane; `while_met` ji ignoruje                                                                                                                                                                                                       |
| `clearFoodsOnDeath`                                             | ne      | true nebo false                               | `false`                                     | `true`: smrt smaže dosud snědená jídla, ale už ztracená srdce zůstanou ztracená. `false`: snědená jídla zůstanou započítaná i po smrti. Jen s `foods`                                                                                                                            |
| `clearOnDeath`                                                  | ne      | true nebo false                               | `false`                                     | `true`: smrt vrátí, co tato položka odebrala. `false`: co položka odebrala, zůstane odebráno. Ne s `death` ani `while_met`                                                                                                                                                       |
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
      "blocks": "c:ores/iron",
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
      "blocks": "c:crops/wheat",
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
  "blocks": "oreIron",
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
| `blocks`     | ano, kromě `farm` | id tagu předmětů                     | žádný   | Co zakázka chce, jako tag předmětů, například `c:ores/iron`, `minecraft:logs` nebo `c:crops/wheat`. U zakázky `mine` se počítá i to, co dropne blok v tagu, takže `c:ores/iron` se plní surovým železem. U zakázky `farm` omezuje sklízené plodiny na ty, které to dropují                                                                                           |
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
| `skipsCreative`       | ne             | boolean                                       | `true`                | `true`: hráči v kreativním režimu a v režimu pozorovatele zůstanou nedotčeni. `false`: i ti jsou zasaženi                                                                                                                                                          |

### Úrovně

*expozice*

| Klíč             | Povinné | Hodnota        | Výchozí | Co dělá                                                                                                                                                                                                                                                 |
| ---------------- | ------- | -------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `effect`         | ano     | název lektvaru |         | Efekt, který úroveň na hráči označuje. Jeho přítomnost spouští poškození, takže by měl být takový, který balíček pro toto nebezpečí definuje                                                                                                            |
| `damage`         | ne      | půlsrdce       | `0`     | Poškození uštědřené každých `damageInterval` ticků, dokud úroveň platí. Ignoruje zbroj                                                                                                                                                                  |
| `damageInterval` | ne      | ticky          | `160`   | Jak často poškození dopadne                                                                                                                                                                                                                             |
| `effects`        | ne      | seznam efektů  | žádný   | Další efekty uplatněné současně, ve stejném tvaru jako u typů lektvarů. Bez `duration` se řídí oknem skenování                                                                                                                                          |
| `onEnter`        | ne      | název funkce   | žádný   | Spustí se jako hráč pokaždé, když se úroveň změní na tuto, nahoru nebo dolů. Přijímá ID funkce nebo objekt ve tvaru uvedeném nad tabulkou úrovní, viz [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici) v kapitole Ovládání. |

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
| `contagious`        | ne             | boolean                             | `false`            | `true`: každý vystavený předává nebezpečí na úrovni, kterou drží. `false`: vystavení nebezpečí dál nepředává               |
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
