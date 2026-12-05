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

| Klíč                                                                                                        | Hodnota                              | Co dělá                                                                                                                                                                                                                                                                          |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | Co se stane po výbuchu                                                                                                                                                                                                                                                           |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | true nebo false                      | `true`: tyto výbuchy se vůbec řeší. `false`: ponechají se vlastnímu výbuchu hry                                                                                                                                                                                                  |
| `processPlayerIgnitedTNT`                                                                                   | true nebo false                      | `true`: TNT zapálené hráčem se řeší spolu s ostatními. `false`: ponechá se vlastnímu výbuchu hry                                                                                                                                                                                 |
| `customEntitiesToHeal`                                                                                      | seznam názvů entit                   | Výbuchy z jiných módů, zapsané jako `modid:entity`                                                                                                                                                                                                                               |
| `healFullTrees`                                                                                             | true nebo false                      | `true`: strom zasažený výbuchem se odebere nebo obnoví celý, místo aby se prostřihl. `false`: zasažený strom se prostřihne                                                                                                                                                       |
| `maxTreeSize`                                                                                               | číslo                                | Nejvíc bloků, které si jeden strom smí nárokovat, než se nechá na pokoji                                                                                                                                                                                                         |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | čísla                                | Jak dlouho před začátkem hojení a jak nerovnoměrné je jeho tempo                                                                                                                                                                                                                 |
| `overrideBlocks`                                                                                            | true nebo false                      | `true`: hojení přepíše to, co bylo mezitím v díře postaveno. `false`: hojení ponechá to, co v díře bylo mezitím postaveno                                                                                                                                                        |
| `enableFakeTossedBlocks`                                                                                    | true nebo false                      | `true`: trosky, které z výbuchu létají. `false`: žádné trosky nelétají                                                                                                                                                                                                           |
| `enableExplosionFlash`                                                                                      | true nebo false                      | `true`: jasný záblesk v okamžiku výbuchu. `false`: žádný záblesk                                                                                                                                                                                                                 |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | čísla                                | Jak dlouho záblesk trvá, jak jasně hoří, kolik částic vyšle a kolikrát pulzuje                                                                                                                                                                                                   |
| `enableExplosionSmoke`                                                                                      | true nebo false                      | `true`: sloup kouře potom. `false`: žádný kouř                                                                                                                                                                                                                                   |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | čísla                                | Jak dlouho kouř setrvává a jak hustý je                                                                                                                                                                                                                                          |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true nebo false                      | `playerTNTAlwaysDrops` `true`: hráčovo vlastní TNT vždy odhodí skutečné předměty a odstraní bloky, bez ohledu na režim výbuchu. `false`: řídí se režimem. `playerTNTDropFullBlocks` `true`: ty dropy jsou celé bloky, jako s hedvábným dotykem. `false`: běžné dropy bloků       |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true nebo false                      | `enableDropSuppression` `true`: v režimech hojení a odhazování z výbuchu nevznikne žádný náhodný předmět (semena, klacky, liány). `false`: může vzniknout. `dtSpecialDrops` `true`: bloky Dynamic Trees odhodí prostý kmen stromu a klacky. `false`: plné předměty Dynamic Trees |
| `preventMobDrops`                                                                                           | true nebo false                      | `true`: moby zabité výbuchem nedropují. `false`: dropují dál jako ve vanille                                                                                                                                                                                                     |
| `blockConversions`                                                                                          | seznam pravidel                      | Na co se vybuchlý blok změní, místo aby se vrátil, jaký byl, takže stavba se s každým výbuchem opotřebuje o jeden krok                                                                                                                                                           |

`blockConversions` rozhoduje, na co se vybuchlý blok změní, místo aby se vrátil, jaký byl. Pravidlo se čte `<source>=<result>[@chance]`: zdrojem je id bloku nebo tag bloku s úvodním `#`; výsledkem je id bloku, nebo `nothing`, aby prostor zůstal prázdný; šance se pohybuje od 0.0 do 1.0 a výchozí je 1.0. Vyhrává první odpovídající pravidlo, takže konkrétní pravidla patří nad široká, a blok, který už je výsledkem nějakého pravidla, se už nikdy nepřevádí: zeď přijde s každým výbuchem o jeden krok, místo aby se rozpadla na nic.

**Zcela vanilkový vzhled:** `EJECT_DROPS` plus `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` a `playerTNTAlwaysDrops`, vše nastaveno na `false`. Každý klíč lze nastavit pro jednotlivou dimenzi.

**Vanilkoví klienti** neuvidí nic neobvyklého. Záblesk je jediná funkce, která umisťuje blok, takže s `vanillaClients` nastaveným na `true` se vynutí jeho vypnutí; vše ostatní jsou částice a předměty, kterým obyčejný klient rozumí.

Nejsou to klíče balíčku: ladicí logování Blast Plasteru a jeho párování kmenů s listím (určení stromu musí být jedna odpověď pro celou hru). Obojí zůstává ve vlastní konfiguraci Blast Plasteru.

---

[Obsah](../../HOWTO.md#čeština) · [← Předchozí](09-control-2.md) · [Další →](11-reference.md)
