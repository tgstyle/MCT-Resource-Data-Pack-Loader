[Obsah](../../HOWTO.md#čeština) · [← Předchozí](03-blocks-and-items-1.md) · [Další →](04-crafting-loot-and-trade.md)

## Předměty

*bloky a předměty*

`<namespace>/items/*.json`

Cesta souboru je registrační název předmětu, takže `mypack/items/ruby.json` registruje `mypack:ruby`. Klíče uvnitř `variants` pojmenovávají hodnoty metadat tohoto jednoho předmětu a model každé z nich patří do `models/item/ruby/<key>.json`.

Zobrazeny jsou všechny klíče najednou. Skutečný soubor obsahuje jen ty, které potřebuje. Klíč označený pro jeden typ čte jen tento typ.

```json
{
  "inherits": "mypack:food_template",
  "type": "food",
  "creativeTab": "mypack:tab",
  "material": "mypack:ruby",
  "toolClass": "pickaxe",
  "slot": "head",
  "eat": true,
  "alwaysEdible": false,
  "useDuration": 32,
  "attackSpeed": -2.4,
  "cooldown": 40,
  "rolls": "d6",
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "rocket": "mypack:supply_rocket",
  "attackReach": 5.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": { "window": 40, "steps": [{ "damage": 1.0 }, { "damage": 1.5 }] },
  "fireSeconds": 10,
  "finisher": { "targets": ["minecraft:skeleton"], "health": 1.0, "damage": 150.0, "damageType": "fireworks", "push": { "horizontal": 2.0, "vertical": 4.0 } },
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" },
  "fallImmune": true,
  "explosionResistance": 0.1,
  "knockbackResistance": 0.6,
  "attractItems": { "radius": 6.0, "strength": 0.004 },
  "heldSound": "mypack:beam_hum",
  "onHit": [{ "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }],
  "unbreakable": false,
  "noBlockBreak": false,
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "bauble": "ring",
  "wornEffects": [{ "potion": "minecraft:night_vision", "amplifier": 0, "ambient": false, "showParticles": false }],
  "wornAttributes": [{ "attribute": "generic.maxHealth", "amount": 2.0, "operation": 0 }],
  "needs": { "advancement": "mypack:story/ruby", "team": "miners" },
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "meta": 0,
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "oreDict": ["foodRuby"],
      "potion": "minecraft:speed,600,1",
      "potions": [{ "potion": "minecraft:regeneration", "duration": 100, "amplifier": 0, "chance": 50 }]
    },
    "dried_ruby_apple": { "meta": 1, "healAmount": 3, "saturation": 0.4 }
  }
}
```

### Typy předmětů

*předměty*

| Typ                 | Co dostaneš                                                                                                                                 |
| ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`             | Obyčejný předmět. Používá se, když `type` chybí                                                                                             |
| `food`              | Jí se, se hladem a nasycením                                                                                                                |
| `drink`             | Pije se místo jedení a vrací prázdný kontejner                                                                                              |
| `tool`              | Krumpáč, sekera, lopata nebo meč z materiálu                                                                                                |
| `armor`             | Helma, náprsník, kalhoty nebo boty z materiálu                                                                                              |
| `seed`              | Zasadí jednu z tvých plodin                                                                                                                 |
| `potion`            | Při použití aplikuje tvé efekty lektvaru                                                                                                    |
| `portway`           | Cestuje k průchodu: otevře nabídku všech zastávek, nebo jde k tomu, na který je navázaný. Viz [Průchody](03-blocks-and-items-1.md#průchody) |
| `potion_bottle`     | Drží tvé typy lektvarů a zobrazuje je na kartě kreativního režimu                                                                           |
| `container_upgrade` | Promění umístěný kontejner ve větší a zachová jeho obsah. Viz [Vylepšení kontejneru](03-blocks-and-items-1.md#vylepšení-kontejneru)         |
| `rocket`            | Umístí jednu z tvých variant rakety Galacticraftu na startovací rampu                                                                       |
| `record`            | Hudební deska, kterou přehrává džuboks. Její klíče `jukebox` jsou popsány níže                                                              |
| `bow`               | Luk s vlastní výdrží, předmětem na opravu, poškozením šípu, rychlostí šípu, dobou tažení a rozptylem. Jeho klíče jsou popsány níže          |

`potion_bottle` uvádí, co může obsahovat, pomocí `potionTypes`, pole názvů typů lektvarů, například `["mypack:ruby_tonic"]`. Ten s prázdným seznamem nic nezaregistruje a log to oznámí.

```json
{
  "type": "potion_bottle",
  "potionTypes": ["mypack:ruby_tonic"],
  "splash": "mypack:splash_bottle",
  "lingering": "mypack:lingering_bottle"
}
```

| Klíč        | Význam                                                                                                                                                    |
| ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `splash`    | Název předmětu, například jiný `potion_bottle` nebo `minecraft:splash_potion`. Střelný prach ve varném stojanu promění tuto lahvičku v něj. Výchozí žádný |
| `lingering` | Název předmětu, na který dech draka promění podobu `splash`, takže potřebuje `splash`. Výchozí žádný                                                      |

`rocket` uvádí variantu entity, kterou umisťuje, pomocí `rocket`. Potřebuje Galacticraft, a bez něj nebo bez `rocket` nic nezaregistruje a log to oznámí. Viz rakety Galacticraftu v části Varianty entit.

`record` je hudební deska. Její objekt `jukebox` pojmenovává píseň a určuje, jak se chová v džuboksu.

```json
{
  "type": "record",
  "jukebox": {
    "sound": "mypack:song_one",
    "ticks": 2400,
    "comparator": 7
  }
}
```

| Klíč                 | Povinný | Hodnota                | Výchozí                     | Co dělá                                                                                                                                                                                    |
| -------------------- | ------- | ---------------------- | --------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `jukebox.sound`      | ano     | id zvuku               | žádný                       | Píseň, kterou džuboks přehrává. Bez ní se zapíše chyba do logu a předmět se nezaregistruje                                                                                                 |
| `jukebox.ticks`      | ne      | celé číslo, 1 nebo víc | písnička nikdy sama nekončí | Délka písně v tickách. 1.12.2 ji ignoruje, protože džuboks na 1.12.2 píseň nikdy neukončí                                                                                                  |
| `jukebox.comparator` | ne      | 0 až 15                | viz níže                    | Úroveň, kterou komparátor čte z džuboksu s deskou. Když chybí, 1.12.2 zachová vanilkovou úroveň a 1.20.1 a novější dají 1. Hodnota mimo 0 až 15 se zapíše do logu a bere se jako chybějící |

`bow` je tvůj vlastní luk. Každý klíč je nepovinný a luk bez nich je vanilla luk.

```json
{
  "type": "bow",
  "durability": 2500,
  "repair": "mypack:tektite_gem_cluster",
  "damage": 1.35,
  "velocity": 1.5,
  "drawTime": 0.3,
  "inaccuracy": 0.5,
  "ammo": ["minecraft:arrow"]
}
```

| Klíč         | Povinné | Hodnota                            | Výchozí      | Co dělá                                                                                                                                       |
| ------------ | ------- | ---------------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `durability` | ne      | celé číslo, 0 a více               | `384`        | Počet výstřelů, než se rozbije. `0` se nikdy neopotřebuje                                                                                     |
| `repair`     | ne      | id předmětu, nebo `#` a název rudy | žádný        | Co ho opraví na kovadlině. Název rudy, jako `#gemRuby`, přijme jakýkoli předmět s tímto názvem ve slovníku rud                                |
| `damage`     | ne      | desetinné číslo, 0 a více          | `1.0`        | Násobí základní poškození šípu. Síla se připočítává navrch, jako ve vanille                                                                   |
| `velocity`   | ne      | desetinné číslo, 0 a více          | `1.0`        | Násobí rychlost šípu. Rychlejší šíp také víc zraní, jako ve vanille                                                                           |
| `drawTime`   | ne      | desetinné číslo, 0.05 a více       | `1.0`        | Mění 20 ticků, které trvá plné natažení. `0.5` natáhne za 10 ticků. Animace tažení to sleduje, takže hodnoty `pull` modelu dál běží od 0 do 1 |
| `inaccuracy` | ne      | desetinné číslo, 0 a více          | `1.0`        | Jak daleko šípy uhýbají. `0` letí rovně                                                                                                       |
| `ammo`       | ne      | seznam id předmětů                 | jakýkoli šíp | Jen tyto předměty luk nabijí. Předmět, který není šípem, vystřelí obyčejný šíp a sebere se jako obyčejný šíp                                  |

Klíče luku na předmětu jiného typu se zapíší do logu a ignorují se. Model je váš: dejte mu obvyklá přepsání `pull` a `pulling`, jako to dělá model vanilla luku.

Prostý předmět s `locates` je lokátorový kompas. Pravé kliknutí vyhledá nejbližší místo tohoto jména a namíří na ně předmět, přičemž držitel se dozví, kde se střelka usadila. Název je vanilla struktura jako `Village`, id biomu jako `minecraft:river` nebo název zaregistrovaný přes `locateAs`. Předmět se skládá po 1 a `cooldown` určuje, jak dlouho odmítá další hledání.

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "cooldown": 100,
  "variants": {
    "seeker": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

Cíl je uložen přímo v předmětu, takže předmět na něj ukazuje až do dalšího pravého kliknutí a v jiné dimenzi se točí. Střelku kreslí vlastní model předmětu, který přebírá stejné přepsání `angle` jako vanilla kompas, po jednom záznamu na snímek:

`assets/mypack/models/item/seeker/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:items/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

Obyčejný předmět s `sleepingBag` je spacák. Pravým kliknutím na horní stranu pevného bloku se držitel v noci položí na blok nad ním. Platí stejné podmínky jako u postele: noc, dimenze, která spánek povoluje, a žádné nepřátelské stvoření do osmi bloků. Noc se přeskočí, když spí všichni hráči, stejně jako u postelí. Probuzení nezmění bod oživení a spacák zůstane v inventáři. `cooldown` brání tomu, aby se dal hned znovu použít.

### Klíče souboru předmětu

*předměty*

`<namespace>/items/*.json`

```json
{
  "runs": "mypack:ping",
  "cooldown": 100,
  "glint": true,
  "full3d": true,
  "rarity": "gold",
  "rarityWhen": [
    { "nbt": "{charged:1b}", "rarity": "epic" },
    { "damage": 2, "rarity": "dark_purple" }
  ]
}
```

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.endereye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

Název `locates` začínající `#` je tag, který tato verze pro struktury nemá: předmět se zaregistruje bez `locates` a log to řekne.

| Klíč                  | Povinné           | Hodnota                                                      | Výchozí              | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| --------------------- | ----------------- | ------------------------------------------------------------ | -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | ano               | objekt s názvem varianty a variantou                         |                      | Jedna položka na hodnotu metadat. Klíč pojmenovává tuto hodnotu v blockstate, v cestě k modelu a v klíči lang. Registrační název pochází z cesty souboru                                                                                                                                                                                                                                                                                                                                                                                        |
| `type`                | ne                | jeden z typů výše                                            | `basic`              | Jaký typ předmět nabývá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `creativeTab`         | ne                | název karty                                                  | žádný                | Karta, na které se objeví                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `material`            | tool, armor       | název materiálu                                              | žádný                | Z kterého z tvých materiálů je vyroben                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `toolClass`           | nástroj           | `pickaxe`, `axe`, `shovel`, `sword`, `hoe`                   | žádný                | Který nástroj to je. `hoe` je vanilková motyka z materiálu: orá jako motyka ve hře a `attackSpeed` se na ni nevztahuje                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `durability`          | luk               | celé číslo, 0 nebo více                                      | `384`                | Výstřelů, než se luk rozbije. Viz [Typy předmětů](#typy-předmětů)                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `repair`              | luk               | id předmětu nebo název rudy `#`                              | žádný                | Čím se luk opraví. Viz [Typy předmětů](#typy-předmětů)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `damage`              | luk               | desetinné číslo                                              | `1.0`                | Násobí poškození šípu. Viz [Typy předmětů](#typy-předmětů)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `velocity`            | luk               | desetinné číslo                                              | `1.0`                | Násobí rychlost šípu. Viz [Typy předmětů](#typy-předmětů)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `drawTime`            | luk               | desetinné číslo                                              | `1.0`                | Mění plnou dobu natažení. Viz [Typy předmětů](#typy-předmětů)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `inaccuracy`          | luk               | desetinné číslo                                              | `1.0`                | Jak daleko šípy uhýbají. Viz [Typy předmětů](#typy-předmětů)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `ammo`                | luk               | seznam id předmětů                                           | jakýkoli šíp         | Čím se luk nabíjí. Viz [Typy předmětů](#typy-předmětů)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `slot`                | armor             | `head`, `chest`, `legs`, `feet`                              | žádný                | Kde se nosí. Fungují i `helmet`, `chestplate`, `leggings` a `boots`                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `eat`                 | food              | boolean                                                      | `false`              | `true`: používá animaci jedení. `false`: nepoužívá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `alwaysEdible`        | food              | boolean                                                      | `false`              | `true`: lze sníst i při plné liště hladu. `false`: jen když má hráč hlad, jako ve vanille                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `useDuration`         | drink, potion     | celé číslo, ticky                                            | `32`                 | Pro `drink` a `potion`: jak dlouho trvá pití, v ticích (20 ticků = 1 sekunda). Ostatní typy ji ignorují                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `attackReach`         | ne                | desetinné číslo, bloky                                       | `3.0`                | Jak daleko sahá úder s předmětem v hlavní ruce. Platí i pro pravé kliknutí na tvory. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `sweep`               | ne                | objekt                                                       | žádný                | Zraní i další tvory kolem úderu v plné síle. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `combo`               | ne                | objekt                                                       | žádný                | Údery do `window` ticků po sobě procházejí `steps`. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `fireSeconds`         | ne                | celé číslo, 0 nebo více                                      | `0`                  | Zasažení zapálí cíl na tolik sekund. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `fireSkips`           | ne                | seznam id nebo druhů entit                                   | žádný                | Moby, kterým zasažený úder nikdy nezapálí, například ty, které už řeší `finisher`. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `finisher`            | ne                | objekt                                                       | žádný                | Dokončovací úder proti vyjmenovaným mobům, udělený po úderu na konci ticku. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `chargeLeap`          | ne                | objekt                                                       | žádný                | Podržení použití a puštění vystřelí hráče vpřed. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `landingSlam`         | ne                | objekt                                                       | žádný                | Dopad po dostatečném čase ve vzduchu ublíží a zasáhne všechno v okolí. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `fallImmune`          | ne                | boolean                                                      | `false`              | Jen brnění. `true` u kusu `feet`: kdo ho nosí, nedostane žádné poškození pádem. Jiný slot nebo jiný typ zapíše do logu chybu a klíč se ignoruje                                                                                                                                                                                                                                                                                                                                                                                                 |
| `explosionResistance` | ne                | desetinné číslo, 0 až 1                                      | `0`                  | Jen brnění. Podíl poškození od výbuchu, který se odečte; `0.1` je deset procent. Sčítá se přes nošené kusy a omezuje se na `1`. Odečítá se dřív, než se počítají body brnění                                                                                                                                                                                                                                                                                                                                                                    |
| `knockbackResistance` | ne                | desetinné číslo, 0 až 1                                      | `0`                  | Jen brnění. Odolnost proti odhození, kterou kus přidává, dokud je nošen ve svém slotu. `0.6` je šedesát procent, `1` odhození zcela zruší. Přičítá se ke generické odolnosti nositele proti odhození a po sundání kusu zmizí                                                                                                                                                                                                                                                                                                                    |
| `attractItems`        | ne                | objekt                                                       | žádný                | Přitahuje upuštěné předměty k držiteli každý tick: u zbroje, dokud je nošena, u jiného předmětu, dokud je v hlavní ruce. Viz níže                                                                                                                                                                                                                                                                                                                                                                                                               |
| `heldSound`           | ne                | název zvuku                                                  | žádný                | Zvuk, který se ve smyčce přehrává hráči držícímu předmět v kterékoli ruce, třeba bzučení světelného meče, a skončí, jakmile předmět vymění nebo odloží. Slyší ho jen držitel, v plné hlasitosti a bez směru. Zvuk nepotřebuje jiný záznam v `sounds.json` než ten, který jmenuje soubor                                                                                                                                                                                                                                                         |
| `onHit`               | ne                | pole objektů                                                 | žádný                | Každá položka použije účinek lektvaru a/nebo plošné poškození, když zásah dopadne. Viz [Zbraně](#zbraně)                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `unbreakable`         | ne                | `true` nebo `false`                                          | `false`              | Předmět se neopotřebuje a neukazuje lištu poškození                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `noBlockBreak`        | ne                | `true` nebo `false`                                          | `false`              | Mávnutí s předmětem v hlavní ruce nerozbije žádný blok, jako to dělá kreativní meč                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `attackSpeed`         | ne                | desetinné číslo                                              | podle třídy nástroje | U `tool` atribut rychlosti útoku, tak jako je u meče `-2.4`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `cooldown`            | ne                | celé číslo, ticky                                            | `0`                  | U `food`, `drink` a `potion` jak dlouho předmět po spotřebování odmítá další použití, a `runs` a `script` se po ní spustí; u předmětu, který `rolls`, jak dlouho mezi hody; u předmětu, který `runs`, jak dlouho do dalšího pravého kliknutí, ukazuje se jako vanilkové zametání cooldownu                                                                                                                                                                                                                                                      |
| `container`           | jídlo, nápoj      | název předmětu                                               | žádný                | Co zbude, například láhev nebo miska, a vrátí se, když se spotřebuje poslední předmět ze stacku                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `crop`                | seed              | název bloku                                                  | žádný                | Plodina, kterou zasadí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `soil`                | seed              | název bloku                                                  | `minecraft:farmland` | Na co lze zasadit                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `portway`             | portway           | objekt                                                       | žádný                | Nastavení cestovního předmětu: [klíče průchodu](03-blocks-and-items-1.md#průchody), které platí pro cestu, plus `consume` a `bind`. Viz [Cestovní předměty](03-blocks-and-items-1.md#cestovní-předměty)                                                                                                                                                                                                                                                                                                                                         |
| `upgrade`             | container_upgrade | objekt                                                       | žádný                | Nastavení vylepšovacího předmětu pro kontejnery: `paths`, `consume` a `unopenedLoot`. Viz [Vylepšení kontejneru](03-blocks-and-items-1.md#vylepšení-kontejneru)                                                                                                                                                                                                                                                                                                                                                                                 |
| `rocket`              | rocket            | `namespace:name`                                             | žádný                | Varianta entity, kterou umístí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `rolls`               | ne                | `coin`, `d6`, `2d6+1`, kostka nebo balíček karet             | žádný                | U obyčejného předmětu pravé kliknutí hodí, jako by to udělal `/rdplserver game`, a oznámí to výchozímu publiku balíčku. Viz [Kostky a balíčky karet](08-game-modes.md#kostky-a-balíčky-karet)                                                                                                                                                                                                                                                                                                                                                   |
| `rollStore`           | ne                | název cíle skóre                                             | žádný                | Pro předmět s `rolls`: cíl skóre, do kterého se při každém použití uloží součet hodu jako skóre držitele. Neexistující cíl hod odmítne řádkem v chatu                                                                                                                                                                                                                                                                                                                                                                                           |
| `bauble`              | ne                | `amulet`, `ring`, `belt`, `trinket`, `head`, `body`, `charm` | žádný                | Slot Baubles, do kterého lze předmět nasadit, u předmětu libovolného typu. Bez nainstalovaného Baubles se ignoruje                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `wornEffects`         | ne                | seznam efektů                                                | žádný                | Efekty lektvaru držené na nositeli, dokud je předmět ve svém slotu Baubles, jako `potion`, `amplifier`, `ambient` a `showParticles`                                                                                                                                                                                                                                                                                                                                                                                                             |
| `wornAttributes`      | ne                | seznam změn atributů                                         | žádný                | Změny atributů držené na nositeli, dokud je předmět ve svém slotu Baubles, jako `attribute`, `amount` a `operation`                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `locates`             | ne                | `Village`, `minecraft:river`                                 | žádný                | U prostého předmětu najde pravé kliknutí nejbližší místo tohoto jména a namíří na ně předmět jako kompas. Název je vanilla struktura nebo biom, případně název zaregistrovaný přes `locateAs`. Předmět se skládá po 1. Viz odstavec o lokátorovém kompasu výše                                                                                                                                                                                                                                                                                  |
| `locatesEye`          | ne                | boolean                                                      | `false`              | `true`: u předmětu, který `locates`, pravé kliknutí, které místo najde, také hodí od držitele k němu očko enderu, které letí jako vanilla očko enderu                                                                                                                                                                                                                                                                                                                                                                                           |
| `locatesSound`        | ne                | id zvukové události                                          | žádný                | U předmětu, který `locates`, zvuk přehraný držiteli při každém pravém kliknutí, například `minecraft:entity.endereye.launch`                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `locatesRange`        | ne                | celé číslo, bloky                                            | `0`                  | U předmětu, který `locates`, jak daleko smí být místo, měřeno vodorovně od držitele. Místo dál se počítá jako nenalezené. `0` nenastaví žádný limit                                                                                                                                                                                                                                                                                                                                                                                             |
| `passesTurn`          | ne                | logická hodnota                                              | `false`              | `true`: u obyčejného předmětu pravé kliknutí předá tah držitele, jako to dělá `/rdplserver game pass`. `false`: nepředá. Viz [Střídání tahů](08-game-modes.md#střídání-tahů)                                                                                                                                                                                                                                                                                                                                                                    |
| `sleepingBag`         | ne                | boolean                                                      | `false`              | `true`: u prostého předmětu pravé kliknutí na horní stranu bloku položí držitele ke spánku, takže přeskočí noc jako postel. Nikdy nenastaví bod odrození a předmět se nespotřebuje. Funguje jen tam, kde je spánek povolen. S `locates`, `rolls` nebo `passesTurn` se ignoruje. `false`: pravé kliknutí držitele ke spánku neuloží                                                                                                                                                                                                              |
| `firework`            | ne                | objekt                                                       | žádný                | Pravé kliknutí odpálí nebo spustí ohňostroj, u předmětu jakéhokoli typu. Viz [Ohňostroje](#ohňostroje)                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `runs`                | ne                | id funkce                                                    | žádný                | Pravé kliknutí, ve vzduchu nebo na bloku, spustí funkci jako držitel a u držitele, na serveru. Funguje u obyčejných předmětů a běží až po pevném použití `rolls`, `locates`, `passesTurn` nebo `sleepingBag`, pokud je předmět má; nástroje, zbroj a nádoby si zachovají své pravé kliknutí. Jídlo, nápoj nebo lektvar ji spustí, jakmile se předmět spotřebuje, a skript, který vrátí `"cancel"`, přeskočí cooldown. Funkce, kterou žádný balíček neposkytuje, se zapíše do logu a nic se nespustí. Bez ní pravé kliknutí dělá, co dělalo dřív |
| `script`              | ne                | text                                                         | žádný                | Skript spuštěný při pravém kliknutí, viz [Skriptování](09-control-1.md#skriptování). Lze nastavit spolu s `runs`. Skript, jehož výsledek je `"cancel"`, přeskočí cooldown předmětu                                                                                                                                                                                                                                                                                                                                                              |
| `needs`               | ne                | objekt                                                       | žádný                | Co musí hráč splňovat, aby předmět vůbec mohl použít. Hráč, který to nesplňuje, nemůže předmětem kliknout pravým tlačítkem ani ho použít k úderu a je mu řečeno, že ho zatím nemůže použít. Klíče jsou `advancement` a stálé klíče `unlock` brány: `team`, `notTeam`, `anyTeam`, `tag`, `objective` s `scoreAtLeast` a `scoreOf`. Viz příklad výše                                                                                                                                                                                              |
| `scriptFile`          | ne                | cesta                                                        | žádný                | Totéž jako cesta pod `scripts/` končící na `.js`, viz [Skriptování](09-control-1.md#skriptování)                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `requires`            | ne                | seznam id módů nebo namespace balíčků                        | žádný                | Soubor se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `weight`              | ne                | číslo od 0                                                   | žádný                | Nesená váha jednoho tohoto předmětu (u bloku jeho předmětu) v jednotce souborů vah. Přebíjí všechny záznamy souborů vah. Viz [Váha předmětů](04-crafting-loot-and-trade.md#váha-předmětů)                                                                                                                                                                                                                                                                                                                                                       |
| `fireResistant`       | ne                | `true` nebo `false`                                          | `false`              | `true`: upuštěný předmět nehoří v ohni ani v lávě                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `rarity`              | ne                | `common`, `uncommon`, `rare`, `epic` nebo barva chatu        | `common`             | Nastaví vzácnost předmětu, podle které se obarví jeho název. Funguje i barva jako `gold` nebo `dark_purple`. Přebíjí `rarity` každé varianty. Neznámé jméno zaloguje chybu a předmět se stane `common`                                                                                                                                                                                                                                                                                                                                          |
| `rarityWhen`          | ne                | seznam objektů                                               | žádná                | Vzácnost závislá na svazku. Každá položka má `rarity`, zapsanou jako výše, a `nbt` (SNBT, které data svazku musí obsahovat), `damage` (metadata svazku), nebo obojí. První položka, která sedí, vyhraje nad `rarity`                                                                                                                                                                                                                                                                                                                            |
| `glint`               | ne                | boolean                                                      | beze změny           | `true`: předmět vždy ukazuje lesk kouzla. `false`: nikdy, ani když je začarovaný                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `enchantability`      | ne                | int, 0 nebo více                                             | beze změny           | Jak dobrá kouzla dá předmětu zaklínací stůl, u jakéhokoli druhu předmětu. Zlato je 22                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `full3d`              | ne                | boolean                                                      | beze změny           | `true`: drží se jako nástroj nebo meč. `false`: drží se jako obyčejný předmět                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `attributes`          | ne                | objekt                                                       | žádný                | Modifikátory atributů přidané k vlastním atributům předmětu, například `{"generic.attackDamage": 4}`. Dlouhý tvar `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}` nastaví navíc `operation` (`0` až `2`) a `slot`: `mainhand`, `offhand`, `feet`, `legs`, `chest` nebo `head`. Bez slotu se použije přirozený slot předmětu: slot brnění u brnění, offhand u štítu, jinak mainhand. Modifikátory se přičítají k vlastním, takže železný meč s `+4` poškozením ukáže `1 + 5 + 4 = 10`                                      |
| `repair`              | ne                | `false`, nebo id předmětu, `ns:id:meta`, `#ore` nebo `*`     | žádný                | `false` odmítne opravu na kovadlině, dvě stejné věci se ale dál spojí. Řetězec je to, co předmět opraví, za vanilla cenu. `true` nebo prázdný řetězec zaloguje chybu a opravu nechá být. Vlastní `repair` předmětu má přednost před pravidlem z jakéhokoli souboru kovadlin a funguje i při vypnutých kovadlinách. U `bow` řetězec zůstává vlastním materiálem opravy luku, jako dřív                                                                                                                                                           |

`attractItems` přijímá `radius`, v blocích (`4.0`, 0.5 až 32), a `strength`, jak silně každý tick tlačí předmět k tobě, v blocích za tick na druhou (`0.004`, 0.0001 až 0.2; gravitace je 0.04). Předměty, které se zatím nedají sebrat, se nechají být. Dva kusy s `attractItems` táhnou každý zvlášť, takže se sčítají. Klíč nastavený na hodnotu mimo jeho rozsah zapíše chybu do logu a použije výchozí hodnotu.

### Ohňostroje

*předměty*

Objekt `firework` na jakémkoli předmětu, ať je jeho `type` jakýkoli, způsobí, že pravé kliknutí vypustí raketu. Raketa je vanilla, takže její let, vanilla výbuch i poškození fungují jako obvykle a vlastní částicové výbuchy předmětu přijdou navíc.

```json
{
  "type": "basic",
  "cooldown": 20,
  "firework": {
    "mode": "launch",
    "on": "both",
    "flight": 2,
    "consume": true,
    "explosions": [
      { "shape": "large_ball", "colors": ["FFD060", "FFFFFF"], "fade": ["806040"], "trail": false, "twinkle": true }
    ],
    "dispense": true,
    "detonate": "mypack:popcorn_burst",
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework.blast" },
      { "texture": "mypack:particle/popcorn", "count": 20, "pattern": "sphere" },
      { "particle": "mypack:kernel", "speed": 0.3, "delay": 4, "pattern": "points", "points": [[0, 1, 0], [0.7, 0.7, 0], [-0.7, 0.7, 0]] }
    ]
  }
}
```

```json
{
  "firework": {
    "mode": "launch",
    "explosions": [],
    "detonate": {
      "runs": "mypack:popcorn_burst",
      "scriptFile": "scripts/popcorn.js",
      "args": { "kernels": 12 },
      "include": ["scripts/lib/popcorn.js"]
    }
  }
}
```

| Klíč         | Povinný | Hodnota                    | Výchozí  | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------ | ------- | -------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `firework`   | ne      | objekt                     | žádný    | Pravé kliknutí předmětem vypustí nebo odpálí ohňostroj                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `replaceUse` | ne      | boolean                    | `false`  | `false`: předmět s vlastním pravým kliknutím (jídlo, pití, nástroj, `rolls`, `locates` a podobně) si ho ponechá a ohňostroj vystřelí jen při plížení. Předmět bez vlastního použití vystřelí obyčejným kliknutím. `true`: obyčejné kliknutí vždy vystřelí a vlastní použití předmětu se ztratí                                                                                                                                                                                                             |
| `mode`       | ne      | `launch` nebo `burst`      | `launch` | `launch`: raketa stoupá po dobu `flight` a pak vybuchne. `burst`: raketa vybuchne hned na cíli                                                                                                                                                                                                                                                                                                                                                                                                             |
| `on`         | ne      | `block`, `air` nebo `both` | `block`  | `block`: pravý klik na blok a raketa stojí na kliknuté straně jako ta vanilla. `air`: pravý klik do vzduchu a začne 2 bloky ve směru pohledu. `both`: obojí                                                                                                                                                                                                                                                                                                                                                |
| `flight`     | ne      | int `0` až `3`             | `1`      | Doba letu jako ve vanille, kde `1` je asi sekunda                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `consume`    | ne      | boolean                    | `true`   | `true`: při každém vypuštění se spotřebuje jeden předmět. V kreativu se nespotřebuje nikdy. `false`: žádný předmět se nespotřebuje                                                                                                                                                                                                                                                                                                                                                                         |
| `dispense`   | ne      | boolean                    | `true`   | `true`: dávkovač vystřelí předmět jako raketu: `launch` ze strany, kam míří, `burst` na blok před sebou. `false`: dávkovač předmět vyhodí jako bez `firework`                                                                                                                                                                                                                                                                                                                                              |
| `explosions` | ne      | seznam                     | žádný    | Vanilla výbuchy, každý s klíči níže. Prázdný seznam znamená žádný vanilla výbuch a žádné vanilla poškození                                                                                                                                                                                                                                                                                                                                                                                                 |
| `detonate`   | ne      | id funkce nebo objekt      | žádný    | Funkce spuštěná na pozici rakety při každé detonaci, na serveru. Ve stejný okamžik se spustí událost skriptu `firework_burst`. Funkce, kterou žádný balíček nedodává, se zapíše do logu a nic se nespustí. Objektová forma bere `runs`, `script` nebo `scriptFile`, `args` a `include`, vše nepovinné, jak je uvedeno v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici). Nejdřív běží funkce, potom skript, s navázaným `pos`. Skript, který selže, se zaloguje a nic nezmění |
| `burst`      | ne      | objekt nebo seznam objektů | žádný    | Vlastní výbuchy předmětu: částice předmětu vymrštěné z místa rakety při detonaci. Jeden objekt se počítá jako seznam o jednom prvku                                                                                                                                                                                                                                                                                                                                                                        |

**Klíče záznamu `explosions`**

| Klíč               | Povinný | Hodnota                                                    | Výchozí                     | Co dělá                                                       |
| ------------------ | ------- | ---------------------------------------------------------- | --------------------------- | ------------------------------------------------------------- |
| `shape`            | ne      | `small_ball`, `large_ball`, `star`, `creeper` nebo `burst` | `small_ball`                | Vanilla tvar toho výbuchu                                     |
| `colors`, `fade`   | ne      | seznam hex barev                                           | `colors` bílá, `fade` žádná | Barvy a barvy, do kterých přechází, jako vanilla barviva      |
| `trail`, `twinkle` | ne      | boolean                                                    | `false`                     | `true`: vanilla stopa a třpyt. `false`: nic z toho se nepřidá |

**Klíče záznamu `burst`**

| Klíč       | Povinný                   | Hodnota                                    | Výchozí                                           | Co dělá                                                                                                                                                                                                                                                                       |
| ---------- | ------------------------- | ------------------------------------------ | ------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | ano, pokud není `texture` | název předmětu                             | žádný                                             | Předmět, jehož ikonu částice ukazují. Povinné, pokud není nastaveno `texture`, jinak se záznam vynechá s chybou v logu                                                                                                                                                        |
| `texture`  | ne                        | cesta k textuře                            | žádný                                             | Částice nakreslená z textury místo předmětu: `mypack:particle/popcorn` je `assets/mypack/textures/particle/popcorn.png`. Potřebuje RDPL na klientovi; klient bez něj u tohoto záznamu žádnou částici nevidí. Když jsou nastaveny `particle` i `texture`, použije se `texture` |
| `count`    | ne                        | int `1` až `200`                           | `40`                                              | Kolik částic                                                                                                                                                                                                                                                                  |
| `speed`    | ne                        | float                                      | `0.3`                                             | Rychlost částic v blocích za tick                                                                                                                                                                                                                                             |
| `pattern`  | ne                        | `sphere`, `ring`, `fountain` nebo `points` | `sphere`                                          | `sphere`: všemi směry. `ring`: plochý vodorovný kruh. `fountain`: kužel nahoru. `points`: seznam `points`                                                                                                                                                                     |
| `points`   | s `pattern: points`       | seznam `[x, y, z]`                         | žádný                                             | Jedna částice na bod, vymrštěná tím směrem a přepočtená na `speed`. `count` se ignoruje. Bez použitelného bodu se záznam vynechá                                                                                                                                              |
| `spread`   | ne                        | float `0` až `1`                           | `0`                                               | Náhodný rozptyl přidaný ke každému směru                                                                                                                                                                                                                                      |
| `delay`    | ne                        | int `0` až `40`                            | `0`                                               | Ticky po detonaci, kdy se záznam spustí, z místa, kde raketa vybuchla                                                                                                                                                                                                         |
| `sound`    | ne                        | název zvuku                                | výbuch, když je `explosions` prázdné, jinak žádný | Zvuk, který server přehraje při detonaci. Vanilla výbuch přehraje svůj vlastní                                                                                                                                                                                                |

**Libovolný tvar jsou data.** Vzor `points` bere směry, které napíšeš, takže srdce, písmeno nebo prstenec zrníček nepotřebuje žádný kód. Dej mu tolik záznamů, kolik tvar potřebuje, a pomocí `delay` kresli jeden po druhém.

```json
{
  "type": "basic",
  "firework": {
    "mode": "launch",
    "on": "block",
    "explosions": [],
    "burst": [
      { "particle": "mypack:kernel", "count": 30, "speed": 0.25, "pattern": "sphere" },
      {
        "particle": "mypack:corn_cob",
        "speed": 0.3,
        "delay": 10,
        "pattern": "points",
        "points": [[0, 0.6, 0], [0.35, 0.95, 0], [0.7, 0.85, 0], [0.85, 0.5, 0], [0.6, 0.05, 0], [0.3, -0.3, 0], [0, -0.6, 0], [-0.3, -0.3, 0], [-0.6, 0.05, 0], [-0.85, 0.5, 0], [-0.7, 0.85, 0], [-0.35, 0.95, 0]]
      }
    ]
  }
}
```

**Výroba ohňostroje**

Balíček může vyrobit raketu a hvězdu jako vlastní recepty. Recepty jsou dynamické, takže ani jeden není v knize receptů ani v JEI. Vyrobená raketa vzlétne s letem a vanilkovými výbuchy z mřížky, ne s `flight` a `explosions` objektu `firework` předmětu, a její vlastní položky `burst` stále pocházejí z tohoto objektu. Vyrobená raketa bez hvězdy nemá žádné vanilkové výbuchy a `explosions` se nepřidají, jako ve vanille.

```json
{
  "type": "resourcedatapackloader:firework_rocket",
  "result": { "item": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "item": "mypack:popcorn_star" },
  "powder": { "item": "minecraft:gunpowder" },
  "shapes": [
    { "ingredient": { "item": "mypack:kernel" }, "shape": "large_ball" },
    { "ingredient": { "item": "mypack:corn_cob" }, "shape": "star" }
  ],
  "flicker": { "item": "minecraft:glowstone_dust" },
  "trail": { "item": "minecraft:diamond" }
}
```

**Klíče receptu ohňostrojové rakety**

| Klíč        | Povinný | Hodnota                                  | Výchozí                          | Co dělá                                                                                                                   |
| ----------- | ------- | ---------------------------------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------- |
| `type`      | ano     | `resourcedatapackloader:firework_rocket` | žádný                            | Typ receptu                                                                                                               |
| `result`    | ne      | objekt předmětu s `item` a `count`       | `minecraft:fireworks`, počet `3` | Vyrobená raketa                                                                                                           |
| `paper`     | ne      | objekt předmětu                          | `minecraft:paper`                | Jeden papír, který mřížka přijme                                                                                          |
| `powder`    | ne      | objekt předmětu                          | `minecraft:gunpowder`            | Let: počet prachu v mřížce, od `1` do `maxPowder`                                                                         |
| `star`      | ne      | objekt předmětu                          | `minecraft:firework_charge`      | Každá hvězda v mřížce přidá svůj vanilkový výbuch z jejího `Explosion`. Hvězda bez něj nepřidá nic. Libovolný počet hvězd |
| `maxPowder` | ne      | celé číslo `1` až `3`                    | `3`                              | Nejvíc prachu, který mřížka přijme                                                                                        |

**Klíče receptu ohňostrojové hvězdy**

| Klíč                  | Povinný | Hodnota                                                    | Výchozí                                                                                 | Co dělá                                                                                                                                              |
| --------------------- | ------- | ---------------------------------------------------------- | --------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`                | ano     | `resourcedatapackloader:firework_star`                     | žádný                                                                                   | Typ receptu                                                                                                                                          |
| `result`              | ne      | objekt předmětu s `item` a `count`                         | `minecraft:firework_charge`, počet `1`                                                  | Vyrobená hvězda                                                                                                                                      |
| `powder`              | ne      | objekt předmětu                                            | `minecraft:gunpowder`                                                                   | Přesně jeden v mřížce vytvoří novou hvězdu. Bez něj mřížka vytvoří přechod jedné hvězdy výsledného předmětu: její barviva se stanou barvami přechodu |
| `shapes`              | ne      | seznam objektů s `ingredient` a `shape`                    | ohnivý náboj `large_ball`, zlatý oblázek `star`, hlava kreepera `creeper`, pero `burst` | Tvary. Uvedené `shapes` nahradí vanilkový seznam. V mřížce nejvýš jeden předmět tvaru                                                                |
| `shapes[].ingredient` | ano     | objekt předmětu                                            | žádný                                                                                   | Předmět, který dává tvar                                                                                                                             |
| `shapes[].shape`      | ano     | `small_ball`, `large_ball`, `star`, `creeper` nebo `burst` | žádný                                                                                   | Vanilkový tvar, který dává                                                                                                                           |
| `flicker`             | ne      | objekt předmětu                                            | `minecraft:glowstone_dust`                                                              | Přidá vanilkové blikání. V mřížce nejvýš jeden                                                                                                       |
| `trail`               | ne      | objekt předmětu                                            | `minecraft:diamond`                                                                     | Přidá vanilkovou stopu. V mřížce nejvýš jeden                                                                                                        |

Barviva v mřížce dávají barvy jako ve vanille. Hvězdový předmět z balíčku ukazuje stejné barvy a tooltip tvaru jako vanilková hvězda. Ingredience, která odpovídá dvěma klíčům, například prach, který je zároveň hvězdou, odpovídá prvnímu zkontrolovanému klíči, takže překrývající se ingredience prachu a hvězdy se nepodporují.

**Spouštěčem je pravé kliknutí.** Házení a úder spouštěčem nejsou, protože je žádný klíč předmětu nemodeluje. `cooldown` je obyčejný klíč předmětu a použije se po vypuštění. Raketa s `explosions` zraní okolní tvory přesně jako vanilková raketa a s prázdným seznamem nezpůsobí žádné poškození. Zrychlení elytrou není pokryto.

### Odvozené předměty

*předměty*

`<namespace>/items/*.json`

Odvozený předmět je samostatný předmět s vlastním názvem, který funguje podle chování jiného předmětu. Základ uvedeš klíčem `item`, stejně jako varianta entity uvádí svou `entity`, a soubor dostane kopii třídy a polí toho předmětu pod svým registračním názvem. Základní předmět zůstane beze změny. Odtud měň pole pomocí `set`, nech metody vracet pevné hodnoty pomocí `returns` a přidej předmět do seznamu modu pomocí `addTo`. Funguje jen pro předměty: blokový předmět jako základ se zaloguje a vynechá; zkopíruj jeho blok pomocí odvozeného bloku, viz níže. Předmět získá model z `assets/<ns>/models/item/<name>.json` jako každý jiný předmět.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "set": {
    "maxDamage": 2000,
    "efficiency": 9.0,
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true,
    "getRarity": "EPIC"
  }
}
```

| Klíč          | Povinné | Hodnota                                  | Výchozí | Co dělá                                                                                                                                |
| ------------- | ------- | ---------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | ano     | `<mod>:<item>`                           |         | Předmět ke zkopírování. Musí být zaregistrován, když se odvozený předmět načítá, takže pro modu, která ho poskytuje, použij `requires` |
| `set`         | ne      | objekt cesty k poli s tečkami a hodnotou | žádný   | Zapisuje pole kopie. Viz `set` níže                                                                                                    |
| `returns`     | ne      | objekt názvu metody a konstanty          | žádný   | Nechá metody kopie vracet konstantu. Viz `returns` níže                                                                                |
| `calls`       | ne      | objekt názvu metody a skriptu            | žádný   | Spustí skript, když hra zavolá metodu. Viz `calls` níže                                                                                |
| `addTo`       | ne      | `<fully.qualified.Class>.<member>`       | žádný   | Přidá nový předmět do statické kolekce jiné třídy. Viz `addTo` níže                                                                    |
| `name`        | ne      | text                                     | žádný   | Zobrazovaný název, jako u variant entit. Položka `returns` pro `getItemStackDisplayName` má přednost a log to hlásí                    |
| `creativeTab` | ne      | název záložky                            | žádný   | Záložka, ve které se předmět objeví                                                                                                    |
| `requires`    | ne      | seznam ID modů                           | žádný   | Vynechá předmět, když uvedená mod není načtena                                                                                         |
| `inherits`    | ne      | soubor rodičovského předmětu             | žádný   | Převezme klíče rodiče. `set` potomka nahradí celý `set` rodiče, neslučuje se                                                           |

Tyto klíče si na odvozeném předmětu zachovávají svůj obvyklý význam: `bauble`, `wornEffects`, `wornAttributes`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile` a `needs`. Odvozený předmět s `cooldown`, `firework`, `runs`, `script`, `scriptFile` nebo `needs` je spustí při pravém kliknutí, ve vzduchu nebo na bloku, po vlastním použití základního předmětu, a skript, který vrátí `"cancel"`, přeskočí cooldown.

Tyto klíče na odvozeném předmětu nedělají nic, protože patří do třídy předmětů RDPL, kterou kopie nemá. Každý přítomný klíč se jednou zaloguje a ignoruje: `type`, `variants`, `rolls`, `rollStore`, `locates`, `sleepingBag`, `container`, `containerItem`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `rocket` a `passesTurn`. Jejich účinek, pokud nějaký je, už je v základním předmětu, nebo ho napíšeš pomocí `set` a `returns`.

#### Pojmenování polí a metod

Pole a metody se píší čitelnými vanilla názvy, ne obfuskovanými: `maxDamage`, `efficiency`, `getRarity`. Název se hledá nejdřív ve třídě základního předmětu, pak v každé nadtřídě nad ní, a použije se první shoda.

Metoda, která existuje s více seznamy parametrů, se musí pojmenovat s typy parametrů v závorkách, s jednoduchými názvy tříd a bez mezer: `getItemStackDisplayName(ItemStack)`, nebo `name(type,type)` pro dva parametry. Prostý název stačí, když ho má jen jedna metoda. Je-li název nejednoznačný, log vypíše možnosti. Název, který neodpovídá ničemu, se zaloguje a tato položka se přeskočí.

#### `set`

`set` je objekt s tečkovými cestami k polím a hodnotami. `"maxDamage": 2000` zapíše pole `maxDamage` na kopii. `"toolMaterial.enchantability": 30` vstoupí do objektu, který drží `toolMaterial`, a zapíše tam. Statická pole se nikdy nezapisují, protože by každý předmět sdílel tu změnu.

| Hodnota JSON       | Typ pole                                          | Poznámky                                                                           |
| ------------------ | ------------------------------------------------- | ---------------------------------------------------------------------------------- |
| číslo              | `int`, `long`, `short`, `byte`, `float`, `double` | Celá čísla jen pro celočíselné typy, a hodnota se musí vejít do typu               |
| `true`, `false`    | `boolean`                                         |                                                                                    |
| text               | `String`, `char`                                  | `char` přijímá text o jednom znaku                                                 |
| text               | výčet                                             | Název konstanty, velkými nebo malými písmeny                                       |
| text               | `ResourceLocation`                                | `mod:name`                                                                         |
| text               | `ItemStack`                                       | Stack zapsaný tak, jak ho packy zapisují jinde. Nesmí vyjít prázdný                |
| text               | položka registru jako `Item`, `Block`, `Potion`   | Název v registru. Musí být zaregistrován                                           |
| pole               | pole, nebo `List`, `Set` či `Collection`          | Každý prvek sleduje tuto tabulku. Pole kolekce se nahradí celé, nikdy se nepřidává |
| objekt             | jakýkoli jiný objekt                              | Vnořený objekt, viz níže                                                           |
| text `<ns>:<item>` | jakýkoli jiný objekt                              | Znovupoužije objekt, který odvozený předmět postavil na stejné cestě, viz níže     |

**Vnořené objekty.** Objekt JSON pod `set` má stejné tři klíče jako soubor: `set`, `returns` a `addTo`. Mění kopii objektu, který pole drží, takže základní předmět a vše ostatní, co ten objekt sdílí, si zachová původní. Je to kopie při zápisu: kopírují se jen objekty podél cesty, kterou zapisuješ, a každé jiné pole ukazuje na stejný objekt jako základ.

Materiál nástroje nebo brnění se kopíruje jako nová konstanta výčtu, s ponechaným opravným předmětem. Jakýkoli jiný výčet jako vnořený objekt je odmítnut, stejně jako objekt z balíčku `java.`. Pole a kolekce se neprocházejí: cesta jimi nemůže vést a pole kolekce se nahrazuje celé z pole JSON.

Text `"<ns>:<item>"` místo objektu znovupoužije objekt toho odvozeného předmětu na stejné cestě. Dva odvozené předměty tak mohou sdílet jeden materiál a ten jmenovaný se postaví první.

**Co už zkopírovaly konstruktory.** `ItemTool`, `ItemSword` a `ItemArmor` přečtou materiál jednou v konstruktoru a čísla si drží ve vlastních polích. Změna vnořeného materiálu je nezmění. Nastav je na předmětu: `maxDamage`, `efficiency`, `attackDamage`, `damageReduceAmount`, `toughness` a úroveň těžby uvnitř `toolClasses`. Vnořený materiál mění jen to, co se z něj čte později: zakouzlitelnost, opravný předmět a název materiálu nástroje.

#### `returns`

`returns` je objekt s názvem metody a konstantou, kterou metoda nyní vrací. Kopie metodu přepíše a vrátí tuto hodnotu. Čísla, booleany a texty se zapisují přímo. Výčet bere název konstanty, stack předmětů nebo položka registru bere svůj název jako text, a hledají se až po registraci všech předmětů, takže mohou jmenovat předmět, který se načte později. Název, který na konci stále není zaregistrován, se zaloguje a základní chování zůstane.

Metoda je odmítnuta a položka vynechána, když je statická, final, private, package-private mimo balíček základu, nebo nemá návratovou hodnotu. Konstanta špatného typu je rovněž odmítnuta. Vnořený objekt pod `returns` funguje jen pro metody bez argumentů: je to kopie toho, co metoda vrací, upravená jako vnořený objekt `set`, a kopie je to, co metoda vrací.

#### `calls`

`calls` spustí skript, když hra zavolá metodu, místo aby vrátila konstantu. Klíče pojmenují metody stejně jako u `returns`, s typy parametrů, když je název přetížený. Každá hodnota je skript napsaný jako každý jiný skript RDPL: `script` pro vložený kód nebo `scriptFile` pro soubor pod `scripts/`.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "onItemRightClick": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,IBlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| Název  | Co skript dostane                                                                                                |
| ------ | ---------------------------------------------------------------------------------------------------------------- |
| `self` | Předmět sám                                                                                                      |
| `args` | Pole JavaScriptu s argumenty metody v pořadí                                                                     |
| `rdpl` | Skriptové API. Jeho svět je svět mezi argumenty, pokud nějaký je, jinak overworld, a jeho hráč je hráč mezi nimi |

Hodnota, kterou skript vrátí, se stane výsledkem metody, převedená na návratový typ: číslo pro číselný typ, `true` nebo `false` pro booleany, objekt správné třídy, nebo text pro stack předmětů, výčet či položku registru, stejně jako je čte `returns`. Skript, který nevrátí žádnou hodnotu (`undefined`), selže nebo vrátí hodnotu špatného typu, nechá běžet základní metodu a log to hlásí jednou pro každou metodu. Metoda bez návratové hodnoty je zde povolena: skript běží na jejím místě a základní metoda běží jen tehdy, když skript selže.

Skript běží jen na logickém serveru. Tam, kde se metoda volá na klientu, běží základní metoda. Metoda je odmítnuta a položka vynechána, když je statická, final, private, nebo package-private mimo balíček základu. Když je jedna metoda pojmenována v `returns` i v `calls`, `calls` vyhrává a log to řekne.

#### `addTo`

`addTo` je `<fully.qualified.Class>.<member>`. Členem je statické pole `Collection`, nebo statický getter bez argumentů zapsaný s prázdnými závorkami, například `com.example.Registry.items()`. Jakmile se vše zaregistruje, nový předmět se přidá do té kolekce, pokud v ní ještě není, a jen když typ prvků kolekce předmět přijímá. Použij to pro modu, která vede vlastní seznam předmětů, aby se s kopií zacházelo jako s originálem.

#### Co kopie nedostane

Kopie je samostatný objekt se zkopírovanými poli základu, takže tyto věci se nepřenesou:

- Kontroly identity jako `== ModItems.X` a porovnání `getClass`. Kód, který testuje základní předmět, kopii nepozná.
- Registrace vázané na základní předmět: jeho model, jeho color handler, jeho položky ore dictionary, jeho podtypy pro JEI a jeho recepty. Kopii dej vlastní.
- Vedlejší účinky konstruktoru, například registrace, kterou udělal konstruktor základu.
- Pole, která nejsou uvedena v `set`. Měnitelná zůstávají sdílená se základem, takže seznam nebo mapa v jednom je stejný seznam nebo mapa v druhém.

Základ s podtypy si je ponechá, s jedním modelem u metadat 0. Je-li kopie jediný předmět, nastav v `set` `"hasSubtypes": false`.

#### Pořadí a requires

Odvozený předmět, jehož základ je jiný odvozený předmět, nebo který znovupoužívá cizí objekt, se staví až po něm. Závisí-li odvozené předměty na sobě v cyklu, všechny se zalogují a vynechají. Odvozený předmět, jehož `requires` není splněno, se přeskočí, takže základ z jiné mody potřebuje stejné `requires`. Název předmětu, který je už zaregistrován, se přeskočí.

Tři věci vynechají celý předmět: chybí základ, základ je blokový předmět (k tomu použij odvozený blok), nebo je třída základu final. Vynechána je i třída načtená z class loaderu, který RDPL nevidí.

#### Příklad: předmět z modu, který drží své hodnoty v polích

Některé mody drží čísla předmětu v obyčejných polích nebo v materiálu, který předmět nese. Odvozený předmět zkopíruje předmět s těmito poli, takže varianta nepotřebuje žádný kód. Zkopíruj předmět a pomocí `set` nastav pole, která chceš. Názvy níže jsou příklad: `othermod`, `power_blade` a názvy polí zastupují skutečné názvy z modu.

`data/mypack/items/power_blade_plus.json`

```json
{
  "item": "othermod:power_blade",
  "requires": ["othermod"],
  "name": "Power Blade+",
  "set": {
    "maxDamage": 3000,
    "attackDamage": 9.0,
    "toolMaterial": "DIAMOND",
    "repairStack": "othermod:steel_ingot:0"
  }
}
```

| Položka        | Co mění                                                                    |
| -------------- | -------------------------------------------------------------------------- |
| `maxDamage`    | Celočíselné pole                                                           |
| `attackDamage` | Desetinné pole                                                             |
| `toolMaterial` | Pole, které drží materiál nástroje. Enum, takže řetězec je název konstanty |
| `repairStack`  | Pole `ItemStack`, zapsané jako `mod:item` nebo `mod:item:meta`             |

Základní předmět si nechá svá vlastní čísla. Ikonu kopie dej do `assets/mypack/textures/items/power_blade_plus.png` a její model do `assets/mypack/models/item/power_blade_plus.json`. Kopie nedostane recepty ani položky ore dictionary základu, takže jí dej vlastní.

#### Odvozené bloky

`<namespace>/blocks/*.json`

Odvozený blok je samostatný blok s vlastním názvem, který funguje podle chování jiného bloku. Funguje jako odvozený předmět, jen místo `item` je tu `block`: soubor dostane kopii třídy a polí základního bloku pod svým registračním názvem a základní blok zůstane beze změny. Soubor v `blocks/` s klíčem `block` se čte jako odvozený blok. Blok se vykresluje podle blockstate a modelů základního bloku a předmět odvozeného bloku je kopie blokového předmětu základu pod stejným registračním názvem a ukazuje model předmětu základu. Základ bez předmětu dá odvozený blok bez předmětu.

```json
{
  "block": "minecraft:stone",
  "name": "Hard Stone",
  "set": { "blockHardness": 12.0, "blockResistance": 60.0, "lightValue": 4 }
}
```

| Klíč          | Povinné | Hodnota                                  | Výchozí | Co dělá                                                                                                                        |
| ------------- | ------- | ---------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `block`       | ano     | `<mod>:<block>`                          |         | Blok ke kopírování. Musí být zaregistrován, když se odvozený blok načítá, takže pro mod, který ho poskytuje, použij `requires` |
| `set`         | ne      | objekt cesty k poli s tečkami a hodnotou | žádný   | Zapisuje pole kopie, psáno jako `set` u odvozeného předmětu                                                                    |
| `returns`     | ne      | objekt názvu metody a konstanty          | žádný   | Nechá metody kopie vracet konstantu, psáno jako `returns` u odvozeného předmětu                                                |
| `calls`       | ne      | objekt názvu metody a skriptu            | žádný   | Spustí skript, když hra zavolá metodu kopie, psáno jako `calls` u odvozeného předmětu                                          |
| `addTo`       | ne      | `<fully.qualified.Class>.<member>`       | žádný   | Přidá nový blok do statické kolekce jiné třídy, psáno jako `addTo` u odvozeného předmětu                                       |
| `name`        | ne      | text                                     | žádný   | Zobrazovaný název. Položka `returns` pro `getLocalizedName()` má přednost před ním                                             |
| `creativeTab` | ne      | název záložky                            | žádný   | Záložka, ve které se objeví                                                                                                    |
| `requires`    | ne      | pole id modů                             | žádný   | Vynechá blok, když některý uvedený mod není načten                                                                             |
| `inherits`    | ne      | soubor rodičovského bloku                | žádný   | Převezme klíče rodiče. `set` dítěte nahradí celý `set` rodiče, neslučuje se                                                    |

Názvy polí a metod, vnořené objekty a pravidla pro to, co kopie nedostane, jsou stejné jako u odvozeného předmětu výše. Název bloku, který je už zaregistrován, se přeskočí. Odvozený blok nepotřebuje vlastní soubory modelů a receptura ani záznam ore dictionary základu se nekopíruje.

Kopie bloku `container` nebo detektoru z balíčku se chová jako jeho základ, ale propojení kontejneru se nepřenáší: zůstávají u základu. Kopie detektoru spouští pod názvem základu. Log varuje u obojího.

`calls` u odvozeného bloku pojmenovává metody třídy bloku jejich názvy za běhu, s typy parametrů, když je název přetížený, a každá hodnota je skript, přesně jako u odvozeného předmětu. Blok níže odpoví na pravé kliknutí a nastaví si tvrdost ze skriptu.

```json
{
  "block": "minecraft:stone",
  "name": "Script Stone",
  "calls": {
    "onBlockActivated": { "script": "rdpl.actionbar('Clicked'); true" },
    "getBlockHardness(IBlockState,World,BlockPos)": { "script": "4.5" }
  }
}
```

| Název  | Co skript dostane                                                                                                                                                |
| ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | Odvozený blok                                                                                                                                                    |
| `args` | Pole JavaScriptu s argumenty metody v pořadí                                                                                                                     |
| `rdpl` | Skriptové API. Jeho svět je svět mezi argumenty (`World`, nebo `IBlockAccess`, který je světem), pokud nějaký je, jinak overworld, a jeho hráč je hráč mezi nimi |

Výsledek se převede na návratový typ metody a skript, který vrátí `undefined`, selže nebo vrátí hodnotu špatného typu, nechá běžet základní metodu, jako u odvozeného předmětu. Skript běží jen na logickém serveru; volání na klientu spustí základní metodu.

#### Zprávy logu

`{}` znamená název nebo hodnotu, kterou log doplní. U odvozeného bloku řádky, které mluví o `Derived item {}`, čtou místo toho `Derived block {}`.

| Zpráva                                                                                                                    | Co to znamená                                                                             |
| ------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` chybí nebo není názvem předmětu                                                    |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set` nebo `returns` není objekt                                                          |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | Klíč z výše uvedeného seznamu je u odvozeného předmětu                                    |
| `An item named {} is already registered, skipping the pack definition`                                                    | Registrační název je už obsazen                                                           |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | Základní předmět neexistuje, přidej `requires` pro jeho modu                              |
| `Derived item {} is based on {}, a block item; make a derived block from its block instead, leaving it out`               | Základ je blokový předmět                                                                 |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | Třída základu je final                                                                    |
| `Derived item {} is based on {}, which is loaded by a class loader that cannot see RDPL, so it cannot be copied`          | Třída základu pochází z loaderu, ke kterému RDPL nemá přístup                             |
| `Could not make a class for derived item {}`                                                                              | Třídu kopie se nepodařilo definovat, následuje stack trace                                |
| `Derived item {} could not be made, leaving it out`                                                                       | Jiná chyba předmět zastavila, následuje stack trace                                       |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | Cyklus přes základy nebo znovupoužité objekty, každý předmět v cyklu se vynechá           |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name` i položka `getItemStackDisplayName` v `returns` jsou nastaveny                     |
| `{} has no field named {}`                                                                                                | Cesta v `set` nepojmenovává žádné pole                                                    |
| `{} has no method named {}`                                                                                               | Název v `returns` nebo `calls` neodpovídá žádné metodě                                    |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | Přetížená metoda vyžaduje `name(type,type)`                                               |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | Dva klíče `returns` pojmenovávají tutéž metodu                                            |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | Metoda je odmítnuta: je statická, final, private, package-private, nebo nic nevrací       |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | Konstanta je pro metodu špatného typu                                                     |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | Zásobník nebo položka registru v `returns` pojmenovává něco, co se nikdy nezaregistrovalo |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | Vnořený objekt u metody s parametry                                                       |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | Není zdrojový objekt, ze kterého by se kopírovalo                                         |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | Metoda je odmítnuta: je statická, final, private nebo package-private                     |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | Hodnota `calls` není objekt s jedním `script` nebo `scriptFile`                           |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | Jedna metoda je v obou klíčích a běží jen skript                                          |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | Dva klíče `calls` pojmenují tutéž metodu                                                  |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | Skript se nezkompiloval nebo vyhodil chybu, zapsáno jednou pro každou metodu              |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | Hodnotu nelze převést na návratový typ metody, zapsáno jednou pro každou metodu           |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | Metoda na základu vrátila null                                                            |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | Volání metody na základu selhalo                                                          |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | Zápis do pole selhal, následuje příčina                                                   |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | Cesta vede přes pole, které je null                                                       |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | Cesta končí na statickém poli                                                             |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | Vnořený objekt u pole, které je null                                                      |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | Hodnota se nevejde do typu pole, viz tabulka hodnot                                       |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | Znovupoužitý objekt na této cestě neexistuje                                              |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | Cesta nebo vnořený objekt vede do pole nebo kolekce                                       |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | Výčet jiný než materiál, nebo objekt `java.`, jako vnořený objekt                         |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | Vnořený objekt má klíč jiný než `set`, `returns` a `addTo`                                |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | Vnořený `set` nebo `returns` není objekt                                                  |
| `Could not make a material named {} for derived item {}`                                                                  | Kopie materiálu nástroje nebo brnění selhala                                              |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` nemá třídu a člen                                                                 |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | Člen nebyl nalezen                                                                        |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | Člen není kolekce                                                                         |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | Typ prvků kolekce předmět nepřijímá                                                       |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` selhalo, například třída neexistuje                                               |
| `Registered {} derived item(s) from packs`                                                                                | Souhrnný řádek s počtem vytvořených předmětů                                              |
| `Derived block {} is based on {}, which nothing registers, leaving it out`                                                | Základní blok neexistuje, přidej `requires` pro jeho mod                                  |
| `A block named {} is already registered, skipping the pack definition`                                                    | Registrační název bloku je obsazen                                                        |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | Registrační název odvozeného bloku je obsazen předmětem                                   |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | Základní blok nemá blokový předmět, takže odvozený blok žádný nedostane                   |
| `Registered {} derived block(s) from packs`                                                                               | Souhrnný řádek s počtem vytvořených bloků                                                 |

### Klíče variant předmětů

*předměty*

| Klíč         | Povinné      | Hodnota                              | Výchozí  | Co dělá                                                                                                                                                                                                              |
| ------------ | ------------ | ------------------------------------ | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`       | ano          | 0 až 15                              |          | Hodnota metadat, kterou tato varianta zabírá                                                                                                                                                                         |
| `maxSize`    | ne           | 1 až 64                              | `64`     | Velikost stacku                                                                                                                                                                                                      |
| `rarity`     | ne           | `common`, `uncommon`, `rare`, `epic` | `common` | Barva názvu v popisku                                                                                                                                                                                                |
| `healAmount` | jídlo, nápoj | celé číslo, půlky kuřecích stehen    | `0`      | Obnovený hlad                                                                                                                                                                                                        |
| `saturation` | jídlo, nápoj | desetinné číslo                      | `0.0`    | Obnovené nasycení                                                                                                                                                                                                    |
| `oreDict`    | ne           | seznam názvů ze slovníku rud         | žádný    | Názvy ze slovníku rud, pod kterými je tato varianta registrována                                                                                                                                                     |
| `potion`     | food, drink  | `potion,duration,amplifier`          | žádný    | Efekt aplikovaný, když se varianta sní nebo vypije. Čtvrtá část, `true`, z něj udělá ambientní. Prospěšný efekt je uveden v popisku                                                                                  |
| `potions`    | jídlo, nápoj | seznam objektů                       | žádný    | Několik efektů, které se použijí, když se varianta sní nebo vypije, každý s `potion` (název efektu), `duration` (ticky, `200`), `amplifier` (`0`) a `chance` (procenta, `100`; každá položka se losuje sama za sebe) |

### Zbraně

*předměty*

Předmět může dosáhnout dál než výchozích `3.0` bloků, zranit tvory kolem svého cíle nebo procházet řetězec úderů. Klíče patří do souboru předmětu vedle `attackSpeed`. Příklad ostatní klíče vynechává.

```json
{
  "attackReach": 8.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": {
    "window": 40,
    "steps": [
      { "damage": 1.0 },
      { "damage": 1.5 },
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 6.0, "width": 1.5 } }
    ]
  }
}
```

`attackReach` je dosah úderu s předmětem v hlavní ruce v blocích, nad `0` a nejvýše `64`. Platí i pro pravé kliknutí na tvory. Kreativní režim si ponechává svůj bonus dosahu navíc a k bloku se dosáhne jen tak daleko, jak hra dovolí.

`sweep` zraní další tvory kolem cíle, když úder dopadne v plné síle, tedy nad 90 % obnovy útoku. Má tyto klíče:

| Klíč     | Povinné | Hodnota                        | Výchozí | Co dělá                                         |
| -------- | ------- | ------------------------------ | ------- | ----------------------------------------------- |
| `shape`  | ne      | `box`, `arc`, `line`, `circle` | `box`   | Tvar, který vybírá tvory. Viz níže              |
| `reach`  | ne      | desetinné číslo, 0.1 až 64     | `3.0`   | Jak daleko tvar sahá, v blocích                 |
| `angle`  | ne      | desetinné číslo, 1 až 360      | `90.0`  | U `arc` šířka výseče ve stupních                |
| `width`  | ne      | desetinné číslo, 0.1 až 64     | `1.0`   | U `line` šířka pruhu v blocích                  |
| `damage` | ne      | desetinné číslo, 0 až 10       | `0.5`   | Podíl poškození úderu, který každý tvor dostane |

- `box` je vlastní vlna hry: tvory vedle cíle, nejvýše `attackReach` předmětu od hráče (bez něj `3.0`). Ostatní klíče se ignorují.
- `arc` je výseč před hráčem široká `angle` stupňů a dlouhá `reach` bloků, pro tvory zhruba ve výšce hráče.
- `line` je pruh široký `width` bloků podél hráčova pohledu, dlouhý `reach` bloků.
- `circle` jsou všichni tvorové do `reach` bloků od hráče, zhruba ve výšce hráče, před ním i za ním.

`combo` způsobí, že údery zasazené do `window` ticků po sobě procházejí `steps`, jeden krok na úder, a po posledním začínají znovu:

| Klíč     | Povinné | Hodnota                      | Výchozí | Co dělá                                                      |
| -------- | ------- | ---------------------------- | ------- | ------------------------------------------------------------ |
| `window` | ne      | celé číslo, ticky, nejméně 1 | `30`    | Nejdelší odstup dvou úderů, který se ještě počítá do řetězce |
| `steps`  | ano     | seznam kroků                 |         | Jeden krok na úder. Alespoň jeden                            |

Každý krok má tyto klíče:

| Klíč     | Povinné | Hodnota                   | Výchozí          | Co dělá                                                              |
| -------- | ------- | ------------------------- | ---------------- | -------------------------------------------------------------------- |
| `damage` | ne      | desetinné číslo, 0 až 100 | `1.0`            | Násobí poškození úderu před brněním                                  |
| `sweep`  | ne      | objekt                    | `sweep` předmětu | Nahradí `sweep` předmětu pro tento úder, se stejnými klíči jako výše |

Kombo se posouvá a vlna se spouští jen úderem v plné síle. Slabší úder kombo vynuluje a nedostane ani poškození kroku, ani vlnu. Postup se drží u každého hráče v paměti a nikdy se neukládá. Odhlášení, přepnutí na jiný předmět nebo vypršení `window` ho vynuluje. Vlna nikdy nezraní hráče, cíl, spojence, pozorovatele ani značkovací stojany na zbroj a každý tvor dostane `damage` násobek úderu po násobiči kroku. Úder, jehož základní poškození není vyšší než poslední poškození cíle, zahodí odolnost proti zranění dříve, než se použije násobič kroku, takže ho krok nemůže zvýšit; týká se to jen rychlosti útoku 2 a více.

`fireSeconds` nastaví cíl na oheň na tolik sekund při každém úderu předmětu, který zasáhne, v celých sekundách, `0` nebo více. `fireSkips` vypisuje moby, které nikdy nepodpálí, podle id nebo druhu (`"fireSkips": ["#skeleton"]` s finisherem na kostlivcích), zapisuje se jako `finisher.targets`; bez `fireSeconds` nedělá nic a log to řekne.

```json
{
  "onHit": [
    { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
  ]
}
```

`onHit` vyjmenuje efekty, které se losují při každém zasaženém úderu. Každý záznam losuje svou vlastní `chance` jednou za úder. Lektvar jde na cíl; s `radius` nad 0 jde i na každého tvora do tolika bloků od cíle, nikdy na hráče, spoluhráče, diváky ani neviditelné stojany brnění. `extraDamage` se přidá k úderu na cíli a způsobí se zvlášť každému z těch tvorů, takže cíl nikdy nedostane zásah dvakrát. Poškození v oblasti předmět znovu nespustí. `swept` dá lektvar také každému tvorovi, kterému `sweep` ublížil.

| Klíč          | Povinné | Hodnoty                     | Výchozí | Význam                                                                                                              |
| ------------- | ------- | --------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------- |
| `potion`      | ne      | id lektvaru                 | žádný   | Efekt, který se použije. Vynechejte ho, jde-li jen o poškození; záznam bez `potion` i bez `extraDamage` se přeskočí |
| `duration`    | ne      | celé číslo, ticky, 1 a více | `100`   | Jak dlouho efekt trvá                                                                                               |
| `amplifier`   | ne      | celé číslo, 0 a více        | `0`     | Úroveň efektu minus jedna                                                                                           |
| `chance`      | ne      | desetinné číslo, 0 až 1     | `1.0`   | Šance při každém zasaženém úderu                                                                                    |
| `radius`      | ne      | desetinné číslo, 0 až 16    | `0`     | `0` znamená jen cíl                                                                                                 |
| `extraDamage` | ne      | desetinné číslo, 0 až 100   | `0`     | Přidá se k úderu a způsobí se každému tvorovi v okruhu                                                              |
| `swept`       | ne      | `true` nebo `false`         | `false` | Lektvar dá i tvorům, kterým `sweep` ublížil                                                                         |
| `particles`   | ne      | název částice               | žádný   | Částice na každém zasaženém tvorovi, vidí je každý klient                                                           |
| `sound`       | ne      | id zvuku                    | žádný   | Přehraje se jednou na cíli                                                                                          |

`unbreakable` odebere předmětu trvanlivost, takže se nikdy neopotřebuje a nezobrazuje lištu. `noBlockBreak` zabrání rozbití bloku, zatímco je předmět v hlavní ruce, v přežití i v kreativním režimu. Obojí funguje u předmětů RDPL i u odvozených předmětů.

`finisher` přidá dokončovací úder poté, co dopadne úder samotné hry. Úder hry zůstane celý: jeho odhození, vlna i opotřebení odolnosti, a zabití dál připisuje hráči, takže zkušenosti a dropy za zabití hráčem přijdou obvyklým způsobem. Na konci serverového ticku má každý cíl, který je ještě živý, vynulovaný hurt cooldown, dostane zdraví a poškození z finisheru a je odhozen. Cíl, který do té doby zemřel, vypadl z načteného světa nebo byl odstraněn, se přeskočí.

```json
{
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| Klíč         | Povinné | Hodnota                                  | Výchozí   | Co dělá                                                                                                                                                         |
| ------------ | ------- | ---------------------------------------- | --------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | ano     | seznam id entit                          |           | Moby, které dostanou dokončovací úder. Každého kostlivce uveď podle id; druhy `#monster`, `#creature`, `#ambient`, `#water_creature` a `#skeleton` fungují také |
| `health`     | ne      | desetinné číslo nad 0                    | žádný     | Nejdřív nastaví zdraví cíle na tuto hodnotu                                                                                                                     |
| `damage`     | ne      | desetinné číslo nad 0                    | žádný     | Potom způsobí tohle pevné poškození bez útočníka                                                                                                                |
| `damageType` | ne      | název zdroje poškození                   | `generic` | Zdroj tohoto poškození: `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor`, `generic`, `fireworks`, nebo jakýkoli jiný název                 |
| `push`       | ne      | `{ "horizontal": 0.0, "vertical": 0.0 }` | `0`, `0`  | Náhodný boční impuls až do `horizontal` na obě strany a vzhůru impuls až do `vertical`, každý od 0 do 64                                                        |

```json
{
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` funguje na předmětech `tool`. Podržení použití nabíjí a puštění vystřelí hráče směrem, kam se dívá, podle toho, jak dlouho držel (nejvýše `maxTicks`); puštění před `minTicks` nic neudělá. Nabíjení zpomaluje chůzi, stejně jako tažení luku. `landingSlam` funguje na libovolném předmětu s klíči zbraně: dokud předmět drží v hlavní ruce, počítá se čas strávený ve vzduchu a při dopadu po aspoň `minAirTicks` je každý tvor do `radius` bloků od hráče, kromě hráče, spoluhráčů, diváků a neviditelných stojanů brnění, zraněn za `damage` násobené poměrem času ve vzduchu k `fullAirTicks` (nejvýše 1), dostane lektvar, je odhozen pryč a nadzvednut. Obyčejný skok má kolem 12 ticků ve vzduchu, takže `minAirTicks` nastavte výš, pokud nemá každý skok dopadat úderem. Oba klíče jsou nezávislé.

| Klíč                       | Povinné | Hodnoty                        | Výchozí | Význam                                                                |
| -------------------------- | ------- | ------------------------------ | ------- | --------------------------------------------------------------------- |
| `chargeLeap.minTicks`      | ne      | celé číslo, 0 a více           | `10`    | Ticky držení, než puštění vystřelí                                    |
| `chargeLeap.maxTicks`      | ne      | celé číslo, 1 a více           | `40`    | Ticky držení pro plný výstřel; pod `minTicks` se zvedne na `minTicks` |
| `chargeLeap.upward`        | ne      | desetinné číslo, 0 až 8        | `1.25`  | Rychlost nahoru při plném nabití                                      |
| `chargeLeap.forward`       | ne      | desetinné číslo, 0 až 8        | `1.0`   | Rychlost vpřed při plném nabití                                       |
| `chargeLeap.cooldown`      | ne      | celé číslo v tiktech, 0 a více | `0`     | Ochlazení předmětu po výstřelu                                        |
| `chargeLeap.onGround`      | ne      | `true` nebo `false`            | `true`  | Nabíjení začne a výstřel se provede jen ve stání na zemi              |
| `landingSlam.radius`       | ne      | desetinné číslo, 0.5 až 32     | `6`     | Bloky kolem hráče                                                     |
| `landingSlam.damage`       | ne      | desetinné číslo, 0 až 1000     | `0`     | Poškození při plném čase ve vzduchu                                   |
| `landingSlam.minAirTicks`  | ne      | celé číslo, 1 a více           | `5`     | Čas ve vzduchu potřebný pro dopad                                     |
| `landingSlam.fullAirTicks` | ne      | celé číslo, 1 a více           | `35`    | Čas ve vzduchu pro plné poškození; pod `minAirTicks` se zvedne na něj |
| `landingSlam.potion`       | ne      | id lektvaru                    | žádný   | Efekt dostane každý zasažený tvor                                     |
| `landingSlam.duration`     | ne      | celé číslo v tiktech, 1 a více | `100`   | Délka efektu                                                          |
| `landingSlam.amplifier`    | ne      | celé číslo, 0 a více           | `0`     | Úroveň efektu minus jedna                                             |
| `landingSlam.knockback`    | ne      | desetinné číslo, 0 až 16       | `0`     | Odhození od hráče; odolnost vůči odhození ho zmenšuje                 |
| `landingSlam.lift`         | ne      | desetinné číslo, 0 až 4        | `0`     | Vzhůru tlak na každého tvora                                          |
| `landingSlam.particles`    | ne      | název částice                  | žádný   | Částice u nohou hráče, vidí je každý klient                           |
| `landingSlam.sound`        | ne      | id zvuku                       | žádný   | Přehraje se jednou u nohou hráče                                      |

## Tekutiny

*bloky a předměty*

`<namespace>/fluids/*.json`

Cesta souboru je registrační název tekutiny, pokud ho `name` nepřepíše.

```json
{
  "name": "molten_ruby",
  "still": "mypack:blocks/molten_ruby_still",
  "flow": "mypack:blocks/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:blocks/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "isFinite": false,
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

| Klíč          | Povinné | Hodnota                               | Výchozí              | Co dělá                                                                                                                                                                                                                                                                                                                                            |
| ------------- | ------- | ------------------------------------- | -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | ne      | řetězec                               | název souboru        | Registrační název tekutiny                                                                                                                                                                                                                                                                                                                         |
| `still`       | ne      | cesta k textuře                       | vanilla klidná voda  | Textura klidné tekutiny                                                                                                                                                                                                                                                                                                                            |
| `flow`        | ne      | cesta k textuře                       | vanilla tekoucí voda | Textura tekoucí tekutiny                                                                                                                                                                                                                                                                                                                           |
| `color`       | ne      | hexadecimální barva                   | žádný                | Odstín aplikovaný na tyto textury                                                                                                                                                                                                                                                                                                                  |
| `bucket`      | ne      | boolean                               | `true`               | `true`: zaregistruje pro ni kbelík. `false`: kbelík se nezaregistruje                                                                                                                                                                                                                                                                              |
| `luminosity`  | ne      | 0 až 15                               | `0`                  | Vyzařované světlo                                                                                                                                                                                                                                                                                                                                  |
| `density`     | ne      | celé číslo                            | `1000`               | Záporná hodnota stoupá vzhůru, jako plyn                                                                                                                                                                                                                                                                                                           |
| `temperature` | ne      | celé číslo, kelviny                   | `300`                | Voda má 300, láva 1300                                                                                                                                                                                                                                                                                                                             |
| `viscosity`   | ne      | celé číslo                            | `1000`               | Jak pomalu teče. Voda má 1000, láva 6000                                                                                                                                                                                                                                                                                                           |
| `gaseous`     | ne      | boolean                               | `false`              | `true`: považuje se za plyn. `false`: nepovažuje se                                                                                                                                                                                                                                                                                                |
| `creativeTab` | ne      | název karty                           | žádný                | Karta, na které se objeví kbelík. Blok tekutiny jde na stejnou kartu; karta zde pojmenovaná, kterou žádný soubor nedefinuje, se vytvoří                                                                                                                                                                                                            |
| `rarity`      | ne      | `common`, `uncommon`, `rare`, `epic`  | `common`             | Vzácnost tekutiny                                                                                                                                                                                                                                                                                                                                  |
| `overlay`     | ne      | cesta k textuře                       | žádná                | Textura nakreslená na straně tekutiny, která přiléhá k pevné ploše, například ke sklu                                                                                                                                                                                                                                                              |
| `fillSound`   | ne      | název zvuku                           | zvuk plnění kbelíku  | Přehraje se, když se tekutina nabere. Zvuk, který neexistuje, se zaloguje a použije se výchozí                                                                                                                                                                                                                                                     |
| `emptySound`  | ne      | název zvuku                           | zvuk vylití kbelíku  | Přehraje se, když se tekutina vylije, se stejným záložním postupem                                                                                                                                                                                                                                                                                 |
| `isFinite`    | ne      | boolean                               | `false`              | `true`: tekutina ve světě má pevné množství, které se rozlévá a ředí, místo aby tekla ze zdroje. Z nastavení `block` platí `potions`, `quantaPerBlock` a rychlost toku, ale na ni nedosahují ostatní pravidla v sekcích [Tok](#tok), [Bytosti](#tvorové), [Vypuštěné předměty](#padající-předměty) a [Reakce](#reakce). `false`: obyčejná tekutina |
| `block`       | ne      | objekt nebo `false`                   |                      | `false`: tekutina nemá v světě žádný blok, viz níže. Objekt: blok tekutiny. `material` (`water`), `flammability` (`0`), `fireSpread` (`0`), `quantaPerBlock` (`0`), `potions` (žádný, seznam efektů dávaných tomu, kdo v ní stojí, každý zapsaný jako `potion,duration,amplifier` s volitelnou čtvrtou částí `true` pro ambientní)                 |
| `requires`    | ne      | seznam id módů nebo namespace balíčků | žádný                | Soubor se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                                                                                                                                                  |

Tekutina s `"block": false` nemá v světě žádný blok. Slouží pro nádrže, recepty a kbelíky, a její kbelík nejde vylít. Vynechání `block` nebo zápis objektu se chová jako dřív.

```json
{
  "name": "mist",
  "block": false,
  "still": "mypack:blocks/mist_still",
  "flow": "mypack:blocks/mist_flow"
}
```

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
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true },
      { "dimensions": ["overworld"], "environments": ["storm"], "flowTicks": 20 }
    ]
  }
}
```

| Klíč          | Povinné | Hodnota                 | Výchozí            | Co dělá                                                                                                                                                                                                                                                                                                                                             |
| ------------- | ------- | ----------------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | ne      | celé číslo, 1 nebo více | z `viscosity`      | Ticky mezi kroky toku. Přebíjí `viscosity` jen pro tok                                                                                                                                                                                                                                                                                              |
| `spread`      | ne      | celé číslo, 1 až 15     | z `quantaPerBlock` | Bloky, které zdroj dosáhne do stran. Přebíjí `quantaPerBlock`. Moderní verze se zastaví na 7 a zaloguje varování                                                                                                                                                                                                                                    |
| `infinite`    | ne      | boolean                 | `false`            | `true`: dva zdroje vedle tekoucího bloku, s pevným blokem nebo zdrojem za ním, vytvoří nový zdroj. `false`: nikdy nevytvoří                                                                                                                                                                                                                         |
| `byDimension` | ne      | seznam řádků            | žádný              | Vyhrává první řádek, jehož `dimensions` sedí a jehož `environments` sedí, pokud je nastaví. Každý řádek potřebuje `dimensions` a může nastavit `environments`, `flowTicks`, `spread` a `infinite`. Klíč, který chybí, se vrátí k hodnotě tekutiny                                                                                                   |
| `rain`        | ne      | objekt                  | žádný (vypnuto)    | Promění proudoucí blok této tekutiny ve zdroj, když na něj prší, pod otevřenou oblohou, v biomu, kde prší. Stejné členy jako `rain` v souboru pravidel tekutiny (`biomes`, `dimensions`, `chance`, `maxLevel`, `minHeight`, `maxHeight`, `seaLevel`, `inClaims`), `maxLevel` až do 15. Funguje u tekutin, jejichž `material` je `water` nebo `lava` |
| `infiniteIn`  | ne      | objekt                  | žádný              | `biomes` a/nebo `dimensions`: kde dva zdroje vedle tekoucího bloku vytvoří nový zdroj, i když je `infinite` na `false`. Přidává se k `infinite`, nikdy ho neruší                                                                                                                                                                                    |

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
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt", "dimensions": ["the_nether"], "environments": ["storm"] },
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

| Klíč             | Povinné | Hodnota                                               | Výchozí    | Co dělá                                                                                                                                                                                                                                                                                                                                                                           |
| ---------------- | ------- | ----------------------------------------------------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `touching`       | ano     | id bloku, id tekutiny, `#tag`, nebo seznam těchto     | žádný      | Blok nebo tekutina, které pravidlo hledá. Id tekutiny sedí na její zdroj i tekoucí bloky. Položka, která nic neoznačí, zaloguje jednu chybu a pravidlo bez použitelné položky se zahodí                                                                                                                                                                                           |
| `faces`          | ne      | seznam `down`, `up`, `north`, `south`, `west`, `east` | všech šest | Které strany tekutiny se počítají. Použije se první shoda v tomto pořadí                                                                                                                                                                                                                                                                                                          |
| `chance`         | ne      | desetinné číslo, 0 až 1                               | `1`        | Losuje se při každé kontrole. Minutí dá další pravidlo šanci                                                                                                                                                                                                                                                                                                                      |
| `interval`       | ne      | celé číslo, 20 nebo více                              | vypnuto    | Kontroluje stojící kontakt každých tolik ticků. Bez něj stojící tekutina nereaguje vůbec; viz poznámky níže                                                                                                                                                                                                                                                                       |
| `becomes`        | ne      | stav bloku                                            | žádný      | Na co se dotčený blok změní                                                                                                                                                                                                                                                                                                                                                       |
| `drops`          | ne      | boolean                                               | `false`    | `true`: dotčený blok vyhodí své předměty, když ho `becomes` nahradí. `false`: nevyhodí nic                                                                                                                                                                                                                                                                                        |
| `source`         | ne      | stav bloku                                            | žádný      | Na co se toto místo změní, když je zdroj. `minecraft:air` tekutinu spotřebuje                                                                                                                                                                                                                                                                                                     |
| `flowing`        | ne      | stav bloku                                            | žádný      | Na co se toto místo změní, když teče                                                                                                                                                                                                                                                                                                                                              |
| `explosion`      | ne      | objekt                                                | žádný      | Výbuch. `power` (desetinné číslo nad 0, povinné), `fire` (`false`), `grief` (`true`), `at` (`touching` nebo `self`, výchozí `touching`). Při `grief` nastaveném na `false` zraňuje bytosti a bloky nechává                                                                                                                                                                        |
| `sound`          | ne      | id zvuku                                              | žádný      | Přehraje se na místě                                                                                                                                                                                                                                                                                                                                                              |
| `particles`      | ne      | název částice                                         | žádný      | Server ji pošle na místo                                                                                                                                                                                                                                                                                                                                                          |
| `function`       | ne      | id funkce nebo objekt                                 | žádný      | Spustí se na místě, v jeho dimenzi, na úrovni oprávnění 2, bez výstupu. Objektová forma bere `runs`, `script` nebo `scriptFile`, `args` a `include`, vše nepovinné. Nejdřív běží funkce, potom skript, s navázaným `pos` a `state`, jak je uvedeno v [Skripty v libovolné definici](09-control-1.md#skripty-v-libovolné-definici). Skript, který selže, se zaloguje a nic nezmění |
| `dimensions`     | ne      | seznam názvů dimenzí                                  | libovolné  | Pravidlo se zkouší jen v těchto dimenzích. Stejné názvy jako u `byDimension`                                                                                                                                                                                                                                                                                                      |
| `environments`   | ne      | seznam názvů prostředí                                | libovolné  | Pravidlo se zkouší jen tam, kde je u tekutiny aktivní jedno z těchto prostředí. Když je nastaveno i `dimensions`, musí sedět obojí                                                                                                                                                                                                                                                |
| `respectsClaims` | ne      | boolean                                               | `false`    | `true`: reakce nic neumístí do chunku s claimem                                                                                                                                                                                                                                                                                                                                   |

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
    "biomes": ["minecraft:ocean", "#RIVER"],
    "dimensions": ["overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#RIVER"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

Tekutina z balíčku tento soubor pro své vlastní kontakty nepotřebuje. Její vlastní `reactions` už pojmenovávají vanilla tekutinu, kterou potkává.

S `rain` déšť mění mělkou vodu na zdroje. Pokaždé, když vanilla vybere sloupec pro sníh nebo kotel v načteném chunku poblíž hráče a prší tam, může se tekoucí voda na vrcholu tohoto sloupce pod otevřeným nebem změnit ve zdroj. Když několik souborů obsahuje `rain`, rozhodne první, který se sloupcem odpovídá.

Tato pravidla fungují s `vanillaClients`. Jsou jen serverový stav, takže obyčejný klient od balíčku nic nepotřebuje. Pravidlo, které pojmenuje blok, jejž server neregistruje, se zahodí se svou chybou.

| Klíč                  | Povinné | Hodnota                 | Výchozí          | Co dělá                                                                                                                                                                                                 |
| --------------------- | ------- | ----------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `infinite`            | ne      | objekt                  | žádný (vanilla)  | `fluid` musí být `minecraft:water`. Dva zdroje vedle tekoucího bloku vytvoří třetí jen na uvedených místech; jinde nikdy. Klíč vynechán: vanilla pravidlo všude. Soubory pro lávu ho ignorují s chybou. |
| `infinite.biomes`     | ne      | seznam textů            | jakýkoli biom    | ID biomů, nebo `#` a typ BiomeDictionary, například `#OCEAN`.                                                                                                                                           |
| `infinite.dimensions` | ne      | seznam textů            | jakákoli dimenze | Stejné názvy jako `byDimension`. Jsou-li dány oba seznamy, místo musí odpovídat oběma.                                                                                                                  |
| `rain`                | ne      | objekt                  | žádný (vypnuto)  | `fluid` musí být `minecraft:water`. Mění tekoucí vodu na zdroj, když na ni prší, jak je popsáno výše. Soubory pro lávu ho ignorují s chybou a neznámý klíč uvnitř něj vyřadí záznam s chybou.           |
| `rain.biomes`         | ne      | seznam textů            | jakýkoli biom    | Stejné jako `infinite.biomes`.                                                                                                                                                                          |
| `rain.dimensions`     | ne      | seznam textů            | jakákoli dimenze | Stejné jako `infinite.dimensions`.                                                                                                                                                                      |
| `rain.chance`         | ne      | celé číslo, 1 nebo více | 160              | Jeden z tohoto počtu vybraných sloupců se přemění. Nižší je rychlejší; 1 přemění každý vybraný sloupec.                                                                                                 |
| `rain.maxLevel`       | ne      | celé číslo, 1 až 7      | 4                | Tekoucí voda úrovně 1 až do této úrovně se přemění. Úroveň 1 sousedí se zdrojem a 7 je nejtenčí okraj. Padající voda se nikdy nepřemění.                                                                |
| `rain.minHeight`      | ne      | celé číslo              | žádná            | Nejnižší Y, na kterém smí být vodní blok.                                                                                                                                                               |
| `rain.maxHeight`      | ne      | celé číslo              | žádná            | Nejvyšší Y, na kterém smí být vodní blok.                                                                                                                                                               |
| `rain.seaLevel`       | ne      | true nebo false         | `false`          | `true`: mění se jen voda na hladině moře světa nebo pod ní. `false`: voda se mění v libovolné výšce.                                                                                                    |
| `rain.inClaims`       | ne      | true nebo false         | `true`           | `true`: voda uvnitř claimu se mění. `false`: voda uvnitř claimu se nikdy nemění.                                                                                                                        |

### Poznámky k verzím

- **Dosah.** 1.12.2 přijme `spread` až 15. Moderní verze se zastaví na 7 a zaloguje jedno varování, protože jejich úroveň tekutiny drží jen 8 hodnot.
- **Předměty v lávě.** Na 1.12.2 padající předmět v tekutině s lávovým materiálem hoří a odskakuje se zvukem hoření. Na moderních verzích neodskakuje.
- **Klesající předměty.** Na 1.12.2 a 26.1.2 předmět v tekutině klesá, když nejsou nastaveny žádné klíče. Na 1.20.1, 1.21.1 a 26.2 pomalu pluje. `buoyancy` udělá všechny verze stejné.
- **Klíče pohybu.** `drag`, `drift` a `buoyancy` aplikuje mód na každé verzi, ne vlastní kód tekutin hry. `push` také na 1.12.2 a na moderních verzích nastaví proud tekutiny. Klient s jiným balíčkem cuká, jako by cuknul u jakéhokoli nesouladného obsahu.
- **Lávové tekutiny a pohyb.** Na 1.12.2 lávová tekutina pohybuje bytosti fyzikou lávy, nebo jako na souši, jakmile má klíč `creatures` nebo `items`, který nahradí její hoření. Na moderních verzích bytosti procházejí každou tekutinou, která není voda, fyzikou vody.
- **Pohled v tekutině.** S hlavou v tekutině lávový materiál zamlží pohled zhruba na blok a jiný materiál zhruba na 20. Podvodní overlay se vykreslí, když je `drown` `true`, nebo na vodním materiálu, když `drown` chybí.

## Materiály, karty, zvuky, slovník rud

*bloky a předměty*

`<namespace>/materials/*.json`

Cesta souboru je název materiálu, který pak uvádí předmět nástroje nebo zbroje v `material`.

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

| Klíč             | Povinné | Hodnota                         | Výchozí                 | Co dělá                                                                                                                                     |
| ---------------- | ------- | ------------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | ne      | celé číslo, 0 nebo více         | `1`                     | Úroveň nástroje. 0 dřevo, 1 kámen, 2 železo, 3 diamant; vyšší úrovně těží bloky z modů nebo bloky balíčku, které si žádají víc              |
| `durability`     | ne      | celé číslo                      | `250`                   | Počet použití, než se rozbije                                                                                                               |
| `efficiency`     | ne      | desetinné číslo                 | `6.0`                   | Rychlost těžby. Diamant má 8                                                                                                                |
| `damage`         | ne      | desetinné číslo                 | `2.0`                   | Bonus k poškození útokem                                                                                                                    |
| `enchantability` | ne      | celé číslo                      | `14`                    | Jak dobrá jsou kouzla. Zlato má 22                                                                                                          |
| `repairItem`     | ne      | název předmětu, nebo `#oreName` | žádný                   | Čím se opravuje na kovadlině. Hodnota začínající `#` je jméno ze slovníku rud, takže opraví cokoli zaregistrovaného pod ním (`#netherStar`) |
| `reduction`      | ne      | seznam čtyř celých čísel        |                         | Body zbroje v pořadí boty, kalhoty, náprsník, helma                                                                                         |
| `toughness`      | ne      | desetinné číslo                 | `0.0`                   | Pevnost zbroje, jako má diamant                                                                                                             |
| `equipSound`     | ne      | název zvuku                     | `item.armor.equip_iron` | Zvuk při nasazení zbroje                                                                                                                    |
| `armorTexture`   | ne      | předpona textury                | název souboru           | Textura nošené zbroje                                                                                                                       |
| `requires`       | ne      | seznam řetězců                  | žádný                   | Id modů, jmenné prostory balíčku nebo možnosti `config:`, které musí být všechny přítomny, jinak se soubor přeskočí                         |

### Karty kreativního režimu

*materiály, karty, zvuky, slovník rud*

`<namespace>/tabs/*.json`

Cesta souboru je název karty, pokud ho `label` nepřepíše, a bloky, předměty a tekutiny ji uvádějí v `creativeTab`.

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| Klíč       | Povinné | Hodnota        | Výchozí       | Co dělá                                                                                                                      |
| ---------- | ------- | -------------- | ------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `label`    | ne      | řetězec        | název souboru | Id karty: bloky a předměty ji uvádějí v `creativeTab` a zobrazený název pochází z `itemGroup.<label>` v jazykových souborech |
| `icon`     | ne      | název předmětu | žádný         | Předmět zobrazený na kartě                                                                                                   |
| `requires` | ne      | seznam řetězců | žádný         | Id modů, jmenné prostory balíčku nebo možnosti `config:`, které musí být všechny přítomny, jinak se soubor přeskočí          |

Karty se čtou jednou při startu serveru, takže změna vyžaduje restart. Ani `/rdpl reload`, ani `/rdplserver reload` je znovu nečtou.

### Zvuky

*materiály, karty, zvuky, slovník rud*

`<namespace>/sounds/*.json`

Název souboru je na tobě, čte se jen složka a více souborů se skládá dohromady.

Soubor v této složce registruje zvukovou událost pojmenovanou podle souboru a jeho obsah se nečte. Zvuk pochází z vlastního `assets/<namespace>/sounds.json` balíčku ve formátu vanilla, takže dodej obojí.

Zvuky se čtou jednou při startu serveru, takže změna vyžaduje restart. Ani `/rdpl reload`, ani `/rdplserver reload` je znovu nečtou.

### Slovník rud

*materiály, karty, zvuky, slovník rud*

`<namespace>/oredict/*.json`

Název souboru je na tobě, čte se jen složka a více souborů se skládá dohromady.

Přidává názvy ze slovníku rud k předmětům, které už existují. Každý klíč je název ze slovníku rud a jeho hodnota jsou předměty zaregistrované pod ním, takže soubor nemá žádné pevné klíče. Bloky a předměty samotného balíčku uvádějí své názvy místo toho v `oreDict` varianty.

Klíč začínající na `-` naopak odebírá: `"-ingotCopper": ["thermalfoundation:material:128"]` sundá ten předmět z názvu a `["*"]` název vyprázdní. Recepty, které název používaly, přestanou předmět okamžitě rozpoznávat, což je smysl věci. Název, který nic neregistruje, je odmítnut s chybou, stejně jako předmět, který název nenese. Položka registrovaná pro každá metadata, tak jak vanilla registruje `plankWood`, se odebere celá, ať uvedeš jakákoli metadata, a log to oznámí; uveď ji s `:*`, abys to řekl srozumitelně.

**Kopírování podle vzoru.** Soubor s klíčem `tag` nevypisuje jména. Přidá každý předmět, jehož název v registru odpovídá vzoru, pod jeden název slovníku rud, takže balíček může název naplnit, aniž by vypsal každého člena. Ostatní klíče souboru se nečtou jako názvy slovníku rud.

```json
{
  "tag": "logWoodAll",
  "matches": "^minecraft:log2?$",
  "from": "logWood"
}
```

| Klíč       | Povinný | Hodnota            | Výchozí | Co dělá                                                                                                                                                                                                                                                                    |
| ---------- | ------- | ------------------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`      | ano     | název slovníku rud |         | Název, který dostane předměty. Název s dvojtečkou, například `forge:ingots/copper`, se převede na svůj název slovníku rud, kde existuje. Jinak log říká, že na této verzi nemá název slovníku rud, a soubor se ignoruje                                                    |
| `matches`  | ano     | regulární výraz    |         | Vzor v Javě, testovaný hledáním proti názvu každého předmětu zapsanému `namespace:path`, takže odpovídá kdekoli v názvu, pokud nezačíná `^` nebo nekončí `$`. Soubor bez vzoru nebo s neplatným výrazem se ignoruje a log to řekne                                         |
| `from`     | ne      | název slovníku rud | žádný   | Kopíruje jen z předmětů už zaregistrovaných pod tímto názvem, s metadaty, která tam nesou. Když chybí, otestuje se každý předmět ve hře a každý shodný se připojí k `tag` pro každá metadata. Název `from`, který nemá žádné členy, zapíše do logu chybu a nezkopíruje nic |
| `requires` | ne      | seznam řetězců     | žádný   | Id modů, jmenné prostory balíčku nebo možnosti `config:`, které musí být všechny přítomny, jinak se soubor přeskočí                                                                                                                                                        |

Kopírování proběhne jednou, až se zaregistrují předměty všech módů a až se použijí obyčejné soubory výše. Vzor, který nic nenajde, se zapíše do logu jako varování a soubor nedělá nic. `content.oreDictionary` v konfiguraci vypne celou složku.

```json
{
  "_note": "ekvivalenty rubínu",
  "gemRuby": ["mypack:ruby", "mypack:polished_ruby:1"],
  "oreRuby": ["mypack:ruby_ore", "minecraft:redstone_ore"]
}
```

| Klíč                    | Povinné | Hodnota               | Výchozí | Co dělá                                                                      |
| ----------------------- | ------- | --------------------- | ------- | ---------------------------------------------------------------------------- |
| název ze slovníku rud   | ano     | seznam názvů předmětů |         | Předměty zaregistrované pod ním. Metadata jako třetí část, `"mypack:ruby:1"` |
| název začínající na `_` | ne      | cokoli                |         | Přeskočí se, takže soubor může nést poznámku sám sobě                        |

Slovník rud se čte jednou při startu serveru, takže změna vyžaduje restart. Ani `/rdpl reload`, ani `/rdplserver reload` jej znovu nečte.

## Přepsání vlastností

*bloky a předměty*

`<namespace>/overrides/<target>/<name>.json`

Cesta uvádí cíl: vše za `overrides/` je namespace a název bloku, předmětu nebo typu lektvaru, který se mění.

Jinde balíček soubor nahrazuje nebo přidává. Přepsání neudělá ani jedno: mění vlastnosti bloku, předmětu nebo typu lektvaru, který už existuje, vanilla nebo z módu, aniž by se dotklo kteréhokoli z jeho souborů. Cesta uvádí cíl, takže `overrides/minecraft/stone.json` mění `minecraft:stone` a `overrides/tconstruct/<name>.json` mění stejným způsobem blok z toho módu.

Soubor přepsání může místo cesty mít výběr: `"items": [...]`, `"blocks": [...]` nebo `"fluids": [...]`. S výběrem cesta už cíl neurčuje, jen pojmenovává soubor. Klíče předmětu pak dosáhnou na každý vybraný předmět, klíče bloku na každý vybraný blok a [klíče tekutin](#vlastnosti-tekutin) na každou vybranou tekutinu. Položky předmětů a bloků používají tvary výběru předmětů: id, `ns:*`, `ns:id:meta`, `#ore` a `@tab:<name>`. `effects` zůstává jen u cesty a v souboru s výběrem se ignoruje s chybou. `weight` se váže na id každého předmětu, takže funguje i s výběry.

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
  "blocksSpawns": { "radius": 48, "mobs": "hostile" },
  "blocksWeather": { "radius": 32 },
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "full3d": true,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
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

| Klíč            | Hodnota                         | Co dělá                                                                                                                                                                                                                                                           |
| --------------- | ------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`      | desetinné číslo                 | Doba těžby, stejné číslo, jaké přijímá definice bloku                                                                                                                                                                                                             |
| `resistance`    | desetinné číslo                 | Odolnost proti výbuchu                                                                                                                                                                                                                                            |
| `slipperiness`  | desetinné číslo                 | `0.6` je obyčejná zem, `0.98` je led                                                                                                                                                                                                                              |
| `light`         | `0` až `15`                     | Vyzařované světlo                                                                                                                                                                                                                                                 |
| `lightOpacity`  | `0` až `255`                    | Kolik světla blok zastaví                                                                                                                                                                                                                                         |
| `soundType`     | jeden z typů zvuku              | Zvuky kroků, umístění a rozbití                                                                                                                                                                                                                                   |
| `harvestTool`   | třída nástroje                  | Čím se těží; `harvestToolLevel`, výchozí `0`, nastavuje úroveň                                                                                                                                                                                                    |
| `flammability`  | celé číslo                      | Jak snadno shoří; `fireSpread`, výchozí `5`, jak snadno se k němu dostane oheň                                                                                                                                                                                    |
| `blocksSpawns`  | objekt                          | Způsobí, že blok zastaví přirozené spawnování kolem sebe, se stejným `radius`, `mobs` a `entities` jako [štít proti spawnu](03-blocks-and-items-1.md#štíty-proti-spawnu-a-počasí) v definici bloku. Štít, který nastaví vlastní definice bloku, je nahrazen tímto |
| `blocksWeather` | objekt                          | Způsobí, že blok zadrží déšť a sníh kolem sebe, se stejným `radius` jako [štít proti počasí](03-blocks-and-items-1.md#štíty-proti-spawnu-a-počasí) v definici bloku. Štít, který nastaví vlastní definice bloku, je nahrazen tímto                                |
| `randomTick`    | objekt                          | Blok se na svém náhodném tiku promění v jiný blok, se stejnými `becomes`, `chance` a `sound` jako [`randomTick`](03-blocks-and-items-1.md#klíče-souboru) v definici bloku. Vlastní náhodný tik bloku, pokud nějaký má, běží první                                 |
| `collision`     | `false` nebo šest čísel, 0 až 1 | Nahradí, do čeho entity narážejí, zapisuje se jako [`collision`](03-blocks-and-items-1.md#klíče-souboru) v definici bloku. `false` je nechá projít. Funguje u bloků, které si staví vlastní boxy, jako jsou ploty, schody a skleněné tabulky                      |
| `speedFactor`   | číslo, 0 nebo více              | Každým tikem, který entita stráví na bloku, se její rychlost násobí tímto číslem, jako [`speedFactor`](03-blocks-and-items-1.md#klíče-souboru) v definici bloku                                                                                                   |
| `jumpFactor`    | číslo, 0 nebo více              | Násobí skok moba nebo hráče, který skáče z bloku, jako [`jumpFactor`](03-blocks-and-items-1.md#klíče-souboru) v definici bloku                                                                                                                                    |
| `creativeTab`   | název záložky                   | Přesune blok na tuto záložku                                                                                                                                                                                                                                      |

### Vlastnosti předmětů

*přepsání vlastností*

A tyto, když je cílem předmět:

| Klíč             | Hodnota                                                  | Co dělá                                                                                                                                                                                                                                                                                                      |
| ---------------- | -------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `maxStackSize`   | `1` až `64`                                              | Velikost stacku                                                                                                                                                                                                                                                                                              |
| `maxDamage`      | celé číslo                                               | Odolnost                                                                                                                                                                                                                                                                                                     |
| `containerItem`  | název předmětu                                           | Zůstane v mřížce výroby, tak jako kbelík                                                                                                                                                                                                                                                                     |
| `food`           | objekt                                                   | Udělá z předmětu poživatelný, viz níže                                                                                                                                                                                                                                                                       |
| `weight`         | číslo od 0                                               | Nesená váha jednoho tohoto předmětu (u bloku jeho předmětu) v jednotce souborů vah. Přebíjí všechny záznamy souborů vah. Viz [Váha předmětů](04-crafting-loot-and-trade.md#váha-předmětů)                                                                                                                    |
| `fireResistant`  | `true` nebo `false`                                      | Upuštěný předmět nehoří v ohni ani v lávě. Nahrazuje hodnotu předmětu z balíčku jen pro tento klíč                                                                                                                                                                                                           |
| `rarity`         | `common`, `uncommon`, `rare`, `epic` nebo barva chatu    | Nahrazuje `rarity` předmětu z balíčku jen pro tento klíč. Přebíjí vlastní `rarity` každé varianty. Neznámá hodnota zaloguje chybu a předmět se stane `common`                                                                                                                                                |
| `rarityWhen`     | seznam objektů                                           | Vzácnost podle dat nebo metadat svazku, zapsaná jako u [souboru předmětu](#klíče-souboru-předmětu). Tyto položky se zkoušejí dřív než vlastní položky předmětu z balíčku                                                                                                                                     |
| `glint`          | `true` nebo `false`                                      | Vynutí lesk kouzla zapnutý nebo vypnutý                                                                                                                                                                                                                                                                      |
| `full3d`         | `true` nebo `false`                                      | Drží se jako nástroj (`true`) nebo jako obyčejný předmět (`false`)                                                                                                                                                                                                                                           |
| `enchantability` | int, 0 nebo více                                         | Jak dobrá kouzla dá zaklínací stůl, u jakéhokoli předmětu. Zlato je 22                                                                                                                                                                                                                                       |
| `creativeTab`    | název záložky                                            | Přesune předmět na tuto záložku                                                                                                                                                                                                                                                                              |
| `harvestLevels`  | objekt z třídy nástroje na úroveň                        | Nastaví úroveň sklizně předmětu pro každou třídu nástroje, kterou uvede, například `pickaxe`                                                                                                                                                                                                                 |
| `attributes`     | objekt                                                   | Nahrazuje `attributes` předmětu z balíčku jen pro tento klíč. Má stejné tvary jako soubor předmětu: `{"generic.attackDamage": 4}`, nebo dlouhý tvar s `amount`, `operation` (`0` až `2`) a `slot` (`mainhand`, `offhand`, `feet`, `legs`, `chest` nebo `head`). Bez slotu se použije přirozený slot předmětu |
| `repair`         | `false`, nebo id předmětu, `ns:id:meta`, `#ore` nebo `*` | Nahrazuje `repair` předmětu z balíčku jen pro tento klíč. `false` odmítne opravu na kovadlině. `true` nebo prázdný řetězec zaloguje chybu a opravu nechá být                                                                                                                                                 |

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

V `overrides/minecraft/planks.json` to způsobí, že se prkna rozbíjejí zhruba stejně rychle jako hlína a lze je jíst. `food` přijímá `heal` (`1`), `saturation` (`0.6`), `alwaysEdible` (`false`; `true` dovolí jíst při plné liště hladu) a `effects`, jejichž položky se zapisují přesně jako u typu lektvaru. Předmět, který už je jídlo, přijímá nové `heal`, `saturation` a `alwaysEdible`; `effects` u takového se nepodporují a log to oznámí. Když poživatelný předmět umisťuje blok, zamiř na oblohu, abys ho snědl, protože zamíření na blok ho umístí: to je pořadí použití ve vanille, ne chyba.

### Vlastnosti tekutin

*přepsání vlastností*

Soubor se seznamem `fluids` mění tekutiny, které už existují. Seznam drží názvy tekutin, nebo `*` pro každou tekutinu, a tyto klíče platí jen v takovém souboru:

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

| Klíč              | Hodnota                                  | Co dělá                                                                      |
| ----------------- | ---------------------------------------- | ---------------------------------------------------------------------------- |
| `temperature`     | int, kelviny                             | Teplota tekutiny                                                             |
| `density`         | int                                      | Záporná hodnota plave nahoru                                                 |
| `viscosity`       | int                                      | Jak pomalu teče                                                              |
| `luminosity`      | `0` až `15`                              | Vyzářené světlo                                                              |
| `gaseous`         | `true` nebo `false`                      | Zda se s ní zachází jako s plynem                                            |
| `color`           | hexadecimální barva                      | Barevný odstín tekutiny                                                      |
| `rarity`          | `common`, `uncommon`, `rare` nebo `epic` | Vzácnost tekutiny                                                            |
| `unlocalizedName` | text                                     | Název, kterým se tekutina zobrazuje, čtený z jazykového klíče `fluid.<text>` |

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

Přepsání jsou živá. Původní hodnoty se zapamatují před první změnou, takže vypnutí balíčku a `/rdpl reload` vrátí všechno do původního stavu bez restartu; totéž se stane při každém vstupu do světa. Jeden soubor na cíl: když dva balíčky přepisují tutéž věc, soubor pozdějšího balíčku nahradí ten dřívější celý a log to oznámí.

Týká se to i `randomTick`: pravidlo přidané nebo odebrané znovunačtením začne platit hned, v chunkách, které už jsou načtené, stejně jako v nových.

Dvě omezení, která stojí za to znát. Blok nebo předmět, jehož vlastní kód vlastnost počítá, ignoruje pole za ní, takže se přepsání použije, ale nic nezmění; vanilla to dělá jen u odolnosti schodů proti výbuchu, ale módy to mohou dělat kdekoli. A předměty udělané poživatelnými fungují jen u předmětů bez vlastního chování pravého kliknutí: předmět, který už při použití něco dělá, to dělat nepřestane.

Přepsání potřebují balíček i na klientovi, nejen na serveru, protože rychlost těžby, světlo i jedení se dějí na obrazovce hráče, takže nejsou pro balíčky na straně serveru. `overrides` v kategorii konfigurace `content` vypíná složku úplně.

**Co znovu načte `/rdplserver reload`.** Tyto složky se v běžícím světě čtou znovu: `anvils`, `affixes`, `enchanting`, `sleeping`, `hardness` (skupiny, ne průchod generátoru světa, který prohazuje bloky), `raids`, `ranks`, `fluids` (vanilková pravidla tekutin), `orders`, `disabled` (které předměty a bloky jsou skryté nebo zablokované, ne recepty, které už byly odstraněny), `dungeons`, `dungeonthemes`, `structuremaps`, `exposures`, `gates`, `intro`, `weights` a dropy moblů. Handler, jehož podmínka se stane pravdivou až změnou balíčku, se zaregistruje na konci znovunačtení. Vyprázdnění `weights` vymaže zobrazení vah na každém klientovi najednou.

**Co pořád vyžaduje restart.** `materials`, `tabs`, `sounds`, `oredict`, soubory bloků a předmětů kontejneru, portway a upgrade, `entities` (varianty entit), data obchodních bran, záměny bloků tvrdosti při generování světa, recepty, které už odstranily vypnuté soubory, a naplněný generátor, vše pod `worldgen`, a soubory `celestial`, `dimensions` a stanic. Změna některého z nich a znovunačtení nic neudělají, dokud se server znovu nespustí.

## Skupiny tvrdosti

*bloky a předměty*

`<namespace>/hardness/*.json`

Cesta souboru uvádí skupinu v logu a nic jiného ji nečte, takže se více souborů skládá dohromady.

Dává skupině bloků násobitel doby těžby, losovaný pro každou pozici bloku. Samotný blok se nikdy nemění: nic se neregistruje, nic se nezapisuje do světa a svět otevřený bez balíčku je obyčejná vanilla.

```json
{
  "blocks": ["minecraft:stone:0"],
  "except": [{ "block": "minecraft:stone", "properties": { "variant": "andesite" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": 0,
  "maxHeight": 255,
  "unbreakable": false,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "team": "red",
  "dimensions": ["overworld"], "dimensionsAreBlacklist": false,
  "environments": ["storm"],
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### Těžba a odstřely

*skupiny tvrdosti*

| Klíč              | Povinné | Hodnota                               | Výchozí  | Co dělá                                                                                                                                                                                                                                                       |
| ----------------- | ------- | ------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | ano     | seznam názvů bloků nebo objektů       |          | Skupina. Stejné tři podoby jako u `replace` ve worldgenu                                                                                                                                                                                                      |
| `except`          | ne      | seznam názvů bloků nebo objektů       | žádný    | Vyňato ze skupiny, ať `blocks` říká cokoli                                                                                                                                                                                                                    |
| `miningTime`      | ne      | číslo, nebo objekt s `min` a `max`    | `1.0`    | Kolikrát déle blok trvá rozbít, pro hráče i pro mob s úkolem `digs`                                                                                                                                                                                           |
| `blastResistance` | ne      | číslo, nebo objekt s `min` a `max`    | `1.0`    | Násobí odolnost bloku proti výbuchu                                                                                                                                                                                                                           |
| `buckets`         | ne      | 1 až 256                              | `10`     | Na kolik kroků se rozsah dělí                                                                                                                                                                                                                                 |
| `minHeight`       | ne      | celé číslo                            | `0`      | Pod touto hodnotou je losování nejtvrdším krokem                                                                                                                                                                                                              |
| `maxHeight`       | ne      | celé číslo                            | `255`    | Nad touto hodnotou je losování nejtvrdším krokem                                                                                                                                                                                                              |
| `unbreakable`     | ne      | logická hodnota                       | `false`  | `true`: žádný hráč v přežití nebo dobrodružství a žádný mob s `digs` nemůže rozbít bloky skupiny, bez ohledu na `miningTime`. Kreativní režim je pořád rozbije a odstřely se řídí `blastResistance`. `false`: rozbíjejí se tempem, které nastaví `miningTime` |
| `field`           | ne      | objekt                                | viz níže | Tvar, do kterého se losování shlukuje                                                                                                                                                                                                                         |
| `requires`        | ne      | seznam id módů nebo namespace balíčků | žádný    | Soubor se přeskočí, pokud nejsou přítomny všechny                                                                                                                                                                                                             |

Jediné číslo dá každému bloku ve skupině stejný násobitel a nic se nelosuje. Dvojice `min` a `max` losuje pro každou pozici: `max` tam, kde je pole prázdné, `min` uprostřed shluku a kroky mezi nimi určuje `buckets`.

### Těžba v dobrodružném režimu a odemykání

*skupiny tvrdosti*

| Klíč          | Povinné | Hodnota          | Výchozí | Co dělá                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------- | ------- | ---------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | ne      | logická hodnota  | `false` | `true`: blok zůstane na místě, když je vytěžen: dropy, zkušenosti, opotřebení nástroje i zvuk rozbití se stanou a blok je pořád tam, aby se dal těžit znovu, takže skupina je nekonečná žíla v tempu, které nastaví `miningTime`. Událost skriptu `block_break` se spustí první, před jakýmkoli dropem, a skript, který ji zruší, zastaví těžbu bez čehokoli v dropu. Kreativní režim ho odstraní jako vždy. `false`: blok se po vytěžení odstraní obvykle |
| `adventure`   | ne      | objekt           | žádný   | Kdo smí skupinu rozbíjet v dobrodružném režimu, kde se jinak nic nerozbíjí. `tools` uvádí předměty, z nichž jeden musí být v ruce, prázdný seznam znamená cokoli v ruce; `teams`, `players` a `entities` říkají kdo, tým jeho názvem, hráč jménem, mob id entity pro úkol `digs`, a všechny tři prázdné znamená kohokoli s nástrojem. Přežití a kreativní režim zůstávají nedotčeny                                                                        |
| `advancement` | ne      | `namespace:path` | žádný   | Skupina se hráči počítá, až když má tento pokrok. Dvě skupiny mohou uvádět tentýž blok, jedna s pokrokem a jedna bez, a vyhrává ta odemčená; hráč bez něj dostane obyčejnou skupinu, nebo vanillu, pokud žádná není. Moby nemají žádné pokroky, takže skupina s podmínkou se nikdy nedostane k úkolu `digs`, a odolnost proti výbuchu a losování textury, které nepatří žádnému hráči, pocházejí z obyčejné skupiny                                        |
| `becomes`     | ne      | objekt           | žádný   | Bloky skupiny se změní v jiný blok, napříč celým světem, ve chvíli, kdy kterýkoli hráč získá `advancement`: `{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`. Každý načtený chunk se projde hned, chunk načtený později se projde při příchodu a chunk vytvořený později se projde hned po umístění rudy, takže starý blok je pryč nadobro. Dej novému bloku vlastní skupinu, abys změnil, jak se těží                                 |

### Kdo a kde

*skupiny tvrdosti*

| Klíč                                                                                                    | Povinný | Hodnota                      | Výchozí   | Co dělá                                                                                                                                                                                                                                                                                      |
| ------------------------------------------------------------------------------------------------------- | ------- | ---------------------------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | ne      | jako u zámku receptu         | žádný     | Postavení, které hráč potřebuje, aby skupina pro něj počítala; kontroluje se jako u zámku receptu a společně s `advancement`, když jsou nastaveny obě. Moby žádné postavení nemají, takže taková skupina nikdy nedosáhne úkolu `digs`                                                        |
| `dimensions`                                                                                            | ne      | seznam ID nebo názvů dimenzí | libovolné | Skupina se počítá jen v těchto dimenzích, nebo všude kromě nich, když je `dimensionsAreBlacklist` na `true`. Stejné názvy jako u `byDimension` tekutiny, fungují i číselná ID. Rychlost těžby, odolnost proti odstřelu i losování textury se podle ní řídí a jinde `becomes` nechá bloky být |
| `dimensionsAreBlacklist`                                                                                | ne      | logická hodnota              | `false`   | `true`: `dimensions` jmenuje dimenze, které se přeskočí. `false`: jmenuje jediné dimenze, ve kterých se počítá                                                                                                                                                                               |
| `environments`                                                                                          | ne      | seznam názvů prostředí       | libovolné | Skupina se počítá jen tam, kde je na bloku aktivní některé z těchto prostředí. Když je nastaveno i `dimensions`, musí sedět obojí. Podle něj se řídí rychlost těžby, odolnost proti výbuchu i náhodný výběr textury                                                                          |

Odolnost proti výbuchu a náhodný výběr textury nepatří žádnému hráči, takže je skupina s nějakým postavením nikdy nedává.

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

Seznam se čte od nejměkčího, takže poslední položka je nejměkčí krok a první je o jeden nad nejtvrdším. Čísla výše dávají dohromady 190 promile, takže asi osm bloků z deseti nelosuje žádný vlastní krok a začíná jako nejtvrdší krok. `spread` pak některé z nich zvedne, takže na nejtvrdším kroku zůstane o něco víc než sedm z deseti a zbytek je rozptýlen mezi měkčími.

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
    "normal": [
      { "model": "mypack:stone_step0", "weight": 1 },
      { "model": "mypack:stone_step1", "weight": 1 }
    ]
  }
}
```

Minecraft už vybírá variantu podle pozice bloku a skupina tvrdosti mu místo toho předává bucket, takže textura a násobitel vždy souhlasí.

Tři věci musí být správně a žádná z nich se při chybě sama neohlásí.

**Přesně `buckets` položek, všechny se stejnou váhou.** Bucket se používá jako místo v seznamu, takže seznam jiné délky, nebo takový, kde se váhy liší, tiše ukazuje na špatnou texturu.

**Název modelu bez `block/` na začátku.** Blockstate si `block/` přidává sám, takže `"model": "mypack:step_stone"` čte soubor v `models/block/step_stone.json`. Zápis `mypack:block/step_stone` hledá `models/block/block/step_stone.json`, který tam není, a položka se beze slova zahodí.

**Stejný klíč, na jaký se hra ptá.** Ne každý blok je klíčován tak, jak se čtou jeho vlastnosti. Vanilla kámen klíčuje všechno pod `normal`, ne `variant=stone`, takže přepsání, které zapíše jen `variant=stone`, se sloučí, ale hra se na něj pak nikdy nepodívá. Zapsat oba klíče je bezpečné, protože sloučení probíhá po klíčích a balíček má přednost před tím, co přišlo předtím.

Nastav `worldgenDebug` na `true` a každá skupina tvrdosti se při vstupu do světa zkontroluje proti svému upečenému modelu, přičemž se uvede blockstate, kolik variant přežilo, jakou texturu má každá z nich nakonec a které balíčky hra sloučila, aby se tam dostala. To je nejrychlejší způsob, jak najít kteroukoli ze tří věcí výše, a také varuje, když přepsání sdíleného blockstate změnilo stav, který skupina nikdy nepojmenovala.

### Co nezasáhne

*skupiny tvrdosti*

Mění se jen vlastní těžba hráče. Stroje, které bloky rozbíjejí, čtou tvrdost bloku přímo a nejsou dotčeny. Bloky, které hráč umístí, se losují stejně jako jakékoli jiné, protože losování patří místu, ne bloku, a blok přenesený jinam přebírá to, co říká jeho nové místo.

## Semínka z trávy

*bloky a předměty*

`<namespace>/grass_seeds/*.json`

Název souboru se objeví jen v logu a nic jiného ho nečte, takže více souborů se skládá.

Mění semínka, která mohou vypadnout při rozbití vysoké trávy. Balíček může do seznamu přidat vlastní semínko nebo z něj vyjmout vanilla semínko.

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| Klíč           | Typ                | Výchozí | Co dělá                                                                                                                                      |
| -------------- | ------------------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | seznam             | žádný   | Semínka k přidání. Každá položka je objekt s klíči níže.                                                                                     |
| `add[].item`   | id předmětu        | žádný   | Semínko, jako `namespace:name` nebo `namespace:name:meta`. Neznámý předmět zaloguje jeden řádek s názvem souboru a id a položka se přeskočí. |
| `add[].weight` | číslo              | `10`    | Jak často padne proti ostatním semínkům v seznamu. Vanilla pšeničná semínka váží 10. Nikdy méně než 1.                                       |
| `remove`       | seznam id předmětů | žádný   | Semínka, která se ze seznamu vyjmou, včetně vanilla. `remove`, které se neshoduje s žádnou položkou, zaloguje, že nic nenašlo.               |
| `requires`     | seznam             | žádný   | Id balíčků, které musí být všechny načtené, aby soubor platil.                                                                               |

Nejdřív se provedou všechna odebrání ze všech souborů, potom všechna přidání, takže semínko odebrané v jednom souboru a přidané v jiném zůstane. Seznam se před každým znovunačtením vrátí do stavu hry, takže vyjmutí balíčku obnoví pšeničná semínka.

---

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](03-blocks-and-items-1.md) · [Další →](04-crafting-loot-and-trade.md)
