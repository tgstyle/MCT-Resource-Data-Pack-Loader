[Índice](../../HOWTO.md#português-brasil) · [← Anterior](09-control-2.md) · [Próximo →](11-reference.md)

# Outros mods

## Integração com Blast Plaster

*outros mods*

`<namespace>/blastplaster/*.json`

O nome do arquivo é de sua escolha, apenas a pasta é lida, e vários arquivos se acumulam.

O Blast Plaster cuida do comportamento pós-explosão: cura de crateras bloco a bloco, derrubada de árvores consciente da árvore inteira, controle de drops. Sozinho, ele lê uma única config global. Conduzido por um pacote, responde **por dimensão**, e o pacote entrega a decisão em vez de pedir aos jogadores que editem uma config. Sem arquivos de pacote, ou sem o Blast Plaster instalado, nada aqui faz coisa alguma, e a pasta é ignorada com uma linha no log.

As chaves escritas no topo do arquivo valem em toda parte; um bloco `dimensions` as substitui para uma dimensão, por id. Tudo que um pacote nunca nomeia mantém o que a própria config do Blast Plaster diz, então um pacote define o punhado que lhe importa e deixa o resto em paz.

Todas as chaves, mostradas de uma vez. Um arquivo de verdade escreve só as de que precisa.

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

`explosionMode` é a chave principal: `HEAL` restaura a cratera com o tempo, `EJECT_DROPS` deixa o buraco e solta cerca de um terço dos blocos (comportamento vanilla), `VISUAL_TOSS` deixa o buraco e não solta nada. Quando conduzido por um pacote, o padrão é `EJECT_DROPS` (não o `HEAL` do Blast Plaster), de modo que uma instalação sem configuração se comporta como o vanilla.

| Chave                                                                                                       | Valor                                | O que faz                                                                                                                                                                                                                                                                                                                    |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | O que acontece depois do estrondo                                                                                                                                                                                                                                                                                            |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | true ou false                        | `true`: essas explosões são tratadas. `false`: são deixadas de lado                                                                                                                                                                                                                                                          |
| `processPlayerIgnitedTNT`                                                                                   | true ou false                        | `true`: o TNT que um jogador acendeu é tratado junto com o resto. `false`: ele é deixado de lado                                                                                                                                                                                                                             |
| `customEntitiesToHeal`                                                                                      | lista de nomes de entidades          | Explosões de outros mods, nomeadas como `modid:entity`                                                                                                                                                                                                                                                                       |
| `healFullTrees`                                                                                             | true ou false                        | `true`: uma árvore atingida por uma explosão é levada ou restaurada inteira. `false`: ela é cortada no meio                                                                                                                                                                                                                  |
| `maxTreeSize`                                                                                               | número                               | O máximo de blocos que uma árvore pode reivindicar antes de ser deixada em paz                                                                                                                                                                                                                                               |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | números                              | Quanto tempo antes de a restauração começar, e quão irregular é o seu ritmo                                                                                                                                                                                                                                                  |
| `overrideBlocks`                                                                                            | true ou false                        | `true`: a restauração sobrescreve o que foi construído no buraco desde então. `false`: a restauração deixa isso como está                                                                                                                                                                                                    |
| `enableFakeTossedBlocks`                                                                                    | true ou false                        | `true`: os destroços voam da explosão. `false`: nenhum destroço voa para fora                                                                                                                                                                                                                                                |
| `enableExplosionFlash`                                                                                      | true ou false                        | `true`: o clarão forte no instante da explosão. `false`: sem clarão                                                                                                                                                                                                                                                          |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | números                              | Quanto o clarão dura, quão forte ele brilha, quantas partículas lança e quantas vezes pulsa                                                                                                                                                                                                                                  |
| `enableExplosionSmoke`                                                                                      | true ou false                        | `true`: a coluna de fumaça depois. `false`: sem fumaça                                                                                                                                                                                                                                                                       |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | números                              | Quanto a fumaça permanece e quão densa ela fica                                                                                                                                                                                                                                                                              |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true ou false                        | `playerTNTAlwaysDrops` `true`: o TNT de um jogador sempre larga itens reais e remove os blocos, qualquer que seja o modo da explosão; `false`: ele segue o modo. `playerTNTDropFullBlocks` `true`: esses drops são os blocos inteiros, como com toque de seda; `false`: os drops normais dos blocos                          |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true ou false                        | `enableDropSuppression` `true`: nos modos de cura e de lançamento nenhum item perdido (sementes, gravetos, trepadeiras) nasce de uma explosão; `false`: eles podem nascer. `dtSpecialDrops` `true`: os blocos do Dynamic Trees largam o tronco e os gravetos simples da árvore; `false`: os itens completos do Dynamic Trees |
| `preventMobDrops`                                                                                           | true ou false                        | `true`: mobs mortos por uma explosão não largam nada. `false`: eles ainda largam itens                                                                                                                                                                                                                                       |
| `blockConversions`                                                                                          | lista de regras                      | Em que um bloco atingido se transforma em vez de voltar como era, de modo que uma construção se desgasta um passo por explosão                                                                                                                                                                                               |

`blockConversions` decide em que um bloco atingido se transforma em vez de voltar como era. Uma regra se lê `<source>=<result>[@chance]`: a origem é um id de bloco, ou uma tag de bloco com um `#` na frente; o resultado é um id de bloco, ou `nothing` para deixar o espaço vazio; a chance vai de 0.0 a 1.0 e o padrão é 1.0. A primeira regra que coincide vence, então as regras específicas vão acima das amplas, e um bloco que já é o resultado de alguma regra nunca é convertido de novo — uma parede cede um passo por explosão em vez de se desgastar até sumir.

**Aparência totalmente vanilla:** `EJECT_DROPS` mais `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` e `playerTNTAlwaysDrops`, todos `false`. Cada chave pode ser definida por dimensão.

**Clientes vanilla** não veem nada de incomum. O clarão é o único recurso que coloca um bloco, então com `vanillaClients` definido como `true` ele é forçado a desligar; todo o resto são partículas e itens que um cliente puro entende.

Não são chaves de pacote: o log de depuração do Blast Plaster e o seu pareamento tronco-folhas (a identificação de árvores deve ter uma resposta só no jogo todo). Ambos ficam na config do próprio Blast Plaster.

---

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](09-control-2.md) · [Próximo →](11-reference.md)
