[Índice](../../HOWTO.md#português-portugal) · [← Anterior](09-control-2.md) · [Seguinte →](11-reference.md)

# Outros mods

## Integração com o Blast Plaster

*outros mods*

`<namespace>/blastplaster/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

O Blast Plaster trata do comportamento pós-explosão: reparação de crateras bloco a bloco, abate de árvores inteiras, controlo de itens largados. Por si só lê uma config global. Quando conduzido por um pacote, responde **por dimensão**, e o pacote traz a decisão em vez de pedir aos jogadores que editem uma config. Sem ficheiros de pacote, ou sem o Blast Plaster instalado, nada aqui faz nada, e a pasta é ignorada com uma linha no registo.

As chaves escritas no topo do ficheiro aplicam-se em todo o lado; um bloco `dimensions` substitui-as para uma dimensão pelo id. Tudo o que um pacote nunca indica mantém o que a própria config do Blast Plaster diz, de modo que um pacote define as poucas que lhe interessam e deixa as restantes em paz.

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa.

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

`explosionMode` é o interruptor principal: `HEAL` restaura a cratera ao longo do tempo, `EJECT_DROPS` deixa o buraco e larga cerca de um terço dos blocos (comportamento do vanilla), `VISUAL_TOSS` deixa o buraco e não larga nada. Quando conduzido por um pacote, a predefinição é `EJECT_DROPS` (não o `HEAL` do Blast Plaster), pelo que uma instalação sem configuração se comporta como o vanilla.

| Chave                                                                                                       | Valor                                | O que faz                                                                                                                                                                                                                                                                                                       |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | O que acontece depois do estrondo                                                                                                                                                                                                                                                                               |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | true ou false                        | `true`: essas explosões são tratadas. `false`: são deixadas em paz                                                                                                                                                                                                                                              |
| `processPlayerIgnitedTNT`                                                                                   | true ou false                        | `true`: o TNT que um jogador acendeu é tratado com os restantes. `false`: fica de fora                                                                                                                                                                                                                          |
| `customEntitiesToHeal`                                                                                      | lista de nomes de entidades          | Explosões de outros mods, indicadas como `modid:entity`                                                                                                                                                                                                                                                         |
| `healFullTrees`                                                                                             | true ou false                        | `true`: uma árvore cortada por uma explosão é levada ou restaurada por inteiro. `false`: é cortada a direito                                                                                                                                                                                                    |
| `maxTreeSize`                                                                                               | número                               | O máximo de blocos que uma árvore pode reclamar antes de ser deixada em paz                                                                                                                                                                                                                                     |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | números                              | Quanto tempo antes de a reparação começar, e quão irregular é o seu ritmo                                                                                                                                                                                                                                       |
| `overrideBlocks`                                                                                            | true ou false                        | `true`: a reparação sobrescreve o que entretanto foi construído no buraco. `false`: a reparação deixa isso em paz                                                                                                                                                                                               |
| `enableFakeTossedBlocks`                                                                                    | true ou false                        | `true`: os destroços voam da explosão. `false`: não voa destroço nenhum                                                                                                                                                                                                                                         |
| `enableExplosionFlash`                                                                                      | true ou false                        | `true`: o clarão brilhante no momento da explosão. `false`: sem clarão                                                                                                                                                                                                                                          |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | números                              | Quanto tempo dura o clarão, quão intensamente arde, quantas partículas lança e quantas vezes pulsa                                                                                                                                                                                                              |
| `enableExplosionSmoke`                                                                                      | true ou false                        | `true`: a coluna de fumo que se segue. `false`: sem fumo                                                                                                                                                                                                                                                        |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | números                              | Quanto tempo o fumo persiste e quão espesso se ergue                                                                                                                                                                                                                                                            |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true ou false                        | `playerTNTAlwaysDrops` `true`: o TNT de um jogador deixa sempre itens reais e remove os blocos, seja qual for o modo de explosão; `false`: segue o modo. `playerTNTDropFullBlocks` `true`: os itens largados são os blocos inteiros, como com toque de seda; `false`: os itens normais do bloco                 |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true ou false                        | `enableDropSuppression` `true`: nos modos de reparação e de lançamento nenhum item solto (sementes, paus, trepadeiras) nasce de uma explosão; `false`: podem nascer. `dtSpecialDrops` `true`: os blocos do Dynamic Trees largam o tronco simples da árvore e paus; `false`: os itens completos do Dynamic Trees |
| `preventMobDrops`                                                                                           | true ou false                        | `true`: os mobs mortos por uma explosão não largam nada. `false`: largam na mesma                                                                                                                                                                                                                               |
| `blockConversions`                                                                                          | lista de regras                      | Em que um bloco explodido se transforma em vez de voltar como era, de modo que uma construção se desgasta um passo por explosão                                                                                                                                                                                 |

`blockConversions` decide em que se transforma um bloco explodido em vez de voltar como era. Uma regra lê-se `<source>=<result>[@chance]`: a origem é um id de bloco, ou uma tag de bloco com um `#` à frente; o resultado é um id de bloco, ou `nothing` para deixar o espaço vazio; a probabilidade vai de 0.0 a 1.0 e é 1.0 por predefinição. Ganha a primeira regra que coincidir, pelo que as regras específicas vão acima das gerais, e um bloco que já é o resultado de alguma regra nunca é convertido outra vez: uma parede perde um passo por explosão em vez de se desgastar até nada.

**Aspeto totalmente vanilla:** `EJECT_DROPS` mais `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` e `playerTNTAlwaysDrops`, todos `false`. Cada chave pode ser definida por dimensão.

**Os clientes vanilla** não veem nada de invulgar. O clarão é a única funcionalidade que coloca um bloco, pelo que com `vanillaClients` definido como `true` é forçado a `false`; tudo o resto são partículas e itens que um cliente simples entende.

Não são chaves de pacote: o registo de depuração do Blast Plaster e o seu emparelhamento de tronco para folhas (a identificação de árvores tem de ser uma única resposta em todo o jogo). Ambos ficam na config do próprio Blast Plaster.

---

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](09-control-2.md) · [Seguinte →](11-reference.md)
