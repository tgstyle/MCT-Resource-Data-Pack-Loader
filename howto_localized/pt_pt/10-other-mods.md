[Índice](../../HOWTO.md#português-portugal) · [← Anterior](09-control-2.md) · [Seguinte →](11-reference.md)

# Outros mods

## Universal Tweaks

*outros mods*

O Universal Tweaks sobrepõe-se a vários dos ajustes do vanilla deste mod. Onde se sobrepõem, este mod retira-se (registado de cada vez, indicando o que foi ignorado) em vez de ter dois mods a editar o mesmo método.

| O que se sobrepõe            | Quando este mod se retira                        |
| ---------------------------- | ------------------------------------------------ |
| `promptLeafDecay`            | O Universal Tweaks tem `Fast Leaf Decay` ativado |
| `lenientPaths`               | O Universal Tweaks tem `Lenient Paths` ativado   |
| `cactusMaxHeight`            | O Universal Tweaks está instalado                |
| `caneMaxHeight`              | O Universal Tweaks está instalado                |
| Regresso ao portal do Nether | O Universal Tweaks está instalado                |

Os dois primeiros leem os interruptores do próprio Universal Tweaks em `config/Universal Tweaks - Tweaks.cfg`, pelo que desativar um aí devolve esse trabalho a este mod. O par das alturas não tem esse interruptor para ler, apenas `Cactus Size` e `Sugar Cane Size`, por isso este mod retira-se sempre que o Universal Tweaks está presente e defines a altura lá.

**Regresso ao portal do Nether**: este mod regista onde entraste no Nether e devolve-te lá, em vez da pesquisa do portal mais próximo do vanilla. O Universal Tweaks tem o seu próprio tratamento, por isso isto é ignorado por completo quando ele está instalado.

**Nada disto toca num pacote.** Tudo o que está acima diz respeito ao cato, à cana, às folhas, aos caminhos e aos portais do próprio Minecraft. Os blocos que o teu pacote define trazem o seu próprio comportamento, e os portais de pacote em `portals/*.json` são um sistema à parte que o Universal Tweaks nunca vê.

## Mo' Villages

*outros mods*

O Mo' Villages acrescenta biomas de aldeia e troca materiais de aldeia, duas coisas que os pacotes também podem definir. Ao contrário das sobreposições com o Universal Tweaks, aqui o pacote fica com a última palavra.

| O que se sobrepõe               | O que acontece                                                                                                                                                                                             |
| ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing` para aldeias | O Mo' Villages define o seu próprio espaçamento a partir de `villageDistance` depois de este mod o ter pedido. Se um pacote indicou um espaçamento, este mod repõe o seu número e di-lo uma vez no registo |
| `villageBlocks`                 | O Mo' Villages troca os materiais da aldeia por bioma e marca a troca como final. O mapa de um pacote é aplicado depois disso, pelo que o pacote ganha                                                     |
| `structureBiomes` para aldeias  | O Mo' Villages acrescenta os seus biomas à lista do próprio jogo. A whitelist de um pacote continua a decidir o que sobrevive                                                                              |

Nada aqui precisa de ser ativado. Se um pacote não indicar espaçamento nem mapa de blocos, o Mo' Villages é deixado a fazer como quiser.

Duas coisas que vale a pena saber quando ambos estão instalados. O Mo' Villages também define `minTownSeparation`, o que não faz absolutamente nada na 1.12: o campo é escrito uma vez e nunca lido, nem pelo jogo nem por este mod. E os blocos de uma aldeia são decididos por bioma pelo Mo' Villages antes de `villageBlocks` correr, pelo que mapear tanto o bloco original como o bloco para que o Mo' Villages o trocou apanha uma aldeia nos dois casos, `minecraft:cobblestone=...` e `minecraft:brick_block=...` em conjunto.

## CoFH World

*outros mods*

Os mods que exigem o CoFH World carregam sem ele, sendo a exigência removida automaticamente, exceto os mods que chamam realmente a sua API e falhariam.

A sua geração própria não acontece então, porque o CoFH World é que lê os seus `assets/<modid>/world/*.json`. Espera-se que um pacote a cubra.

Na falta disso, `readCofhWorldFiles` lê esses ficheiros diretamente dos jars dos mods e gera-os através deste mod. Está a `false` por predefinição e retira-se quando o verdadeiro CoFH World está instalado, que então gera normalmente. Todos os geradores e distribuições do CoFH que produzem alguma coisa são convertidos, mapeados nas formas e dispersões acima. As formas são a geometria própria deste mod, por isso um lago ou uma espiral não ficarão idênticos. As listas de estruturas ponderadas, as tabelas de rotação e espelho, as listas de blocos ignorados e o afunilamento das estalagmites passam todos. O afunilamento é correspondido pela forma e não pela fórmula, por isso o contorno de uma espiral fica próximo mas não idêntico.

Traduzir os ficheiros para um pacote é o caminho suportado, e a única forma de alterar o que geram.

## Lost Cities

*outros mods*

O Lost Cities substitui o gerador da Superfície por um seu, pelo que tudo o que estivesse ligado ao gerador normal deixaria de funcionar nos seus mundos. A compatibilidade que só carrega quando o Lost Cities está instalado transporta três coisas:

- `generatorOptions` molda o terreno entre as cidades e por baixo delas. O Lost Cities lê apenas as definições de ruído, pelo que o nível do solo, o nível da água, as cavernas, os lagos e os interruptores de estruturas vêm dos seus próprios perfis, e `seaLevel` não faz nada nos seus mundos; o resumo no registo di-lo. `terrainWorldTypes` condiciona-o como qualquer outro tipo, correspondido como `lostcities`.
- Um mundo vazio funciona, incluindo o que uma lista de biomas totalmente bloqueada provoca. As cidades e o terreno desaparecem, e a plataforma e o spawn comportam-se como em qualquer lado.
- O `stoneBlock` de um bioma de pacote substitui a pedra que lhe fica por baixo, em todos os tipos de paisagem que o Lost Cities tem, normal, flutuante, espacial e de caverna.

As cidades em si não cabem a este mod mudar. O seu tamanho e frequência, de que são feitos os edifícios, o nível do solo e da água, tudo isso vive nos ficheiros de perfil do próprio Lost Cities em `config/lostcities`, e o seu JSON de edifícios passa pela sua própria definição `assets` no mesmo sítio. Um pacote que inclui um mundo do Lost Cities inclui esses ficheiros com ele, da mesma forma que inclui a config de qualquer outro mod.

`worldType` definido como `lostcities` faz de todos os mundos novos um mundo do Lost Cities, da mesma forma que faz um `biomesop` ou `realistic`. Impor um tipo descarta as definições que o mundo traria, pelo que o mundo fica no perfil predefinido do Lost Cities, e `defaultProfile` em `config/lostcities/general.cfg` indica qual é. No sentido inverso, um pacote que impõe um tipo diferente tira o Lost Cities a um jogador que o escolheu, por isso um pacote que pretende deixar essa escolha em aberto acrescenta `lostcities` a `worldTypeExceptions`.

Tudo o resto nunca passou pelo gerador e funciona como em qualquer lado: a worldgen do pacote, o bloqueio de minérios e biomas, o espaçamento de estruturas e os geradores de criaturas, a rocha-mãe plana, o retrogen, a pré-geração, e as suas duas tabelas de saque de baús substituem e injetam como quaisquer outras.

## Integração com o Blast Plaster

*outros mods*

`<namespace>/blastplaster/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

O Blast Plaster (uma dependência deste mod) trata do comportamento pós-explosão: reparar crateras bloco a bloco, abate de árvores consciente da árvore, controlo dos itens largados. Sozinho, lê uma única config global. Conduzido por um pacote, responde **por dimensão**, e o pacote fornece a decisão em vez de pedir aos jogadores que editem uma config. O abate de árvores nas aldeias também reutiliza a sua geometria de árvores, razão pela qual uma árvore sobre uma estrada nova cai por inteiro. Sem ficheiros de pacote, o Blast Plaster comporta-se exatamente como se estivesse instalado sozinho.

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
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#logWood=minecraft:log:0@0.5"],
  "dimensions": {
    "-1": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "1": { "enableExplosionSmoke": false }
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
| `overrideBlocks`                                                                                            | true ou false                        | `true`: a reparação sobrescreve o que entretanto foi construído no buraco. `false`: a reparação deixa no sítio o que foi construído ali                                                                                                                                                                         |
| `enableFakeTossedBlocks`                                                                                    | true ou false                        | `true`: os destroços que voam da explosão. `false`: não voa destroço nenhum                                                                                                                                                                                                                                     |
| `enableExplosionFlash`                                                                                      | true ou false                        | `true`: o clarão brilhante no momento da explosão. `false`: sem clarão                                                                                                                                                                                                                                          |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | números                              | Quanto tempo dura o clarão, quão intensamente arde, quantas partículas lança e quantas vezes pulsa                                                                                                                                                                                                              |
| `enableExplosionSmoke`                                                                                      | true ou false                        | `true`: a coluna de fumo que se segue. `false`: sem fumo                                                                                                                                                                                                                                                        |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | números                              | Quanto tempo o fumo persiste e quão espesso se ergue                                                                                                                                                                                                                                                            |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | true ou false                        | `playerTNTAlwaysDrops` `true`: o TNT de um jogador deixa sempre itens reais e remove os blocos, seja qual for o modo de explosão; `false`: segue o modo. `playerTNTDropFullBlocks` `true`: os itens largados são os blocos inteiros, como com toque de seda; `false`: os itens normais do bloco                 |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | true ou false                        | `enableDropSuppression` `true`: nos modos de reparação e de lançamento nenhum item solto (sementes, paus, trepadeiras) nasce de uma explosão; `false`: podem nascer. `dtSpecialDrops` `true`: os blocos do Dynamic Trees largam o tronco simples da árvore e paus; `false`: os itens completos do Dynamic Trees |
| `preventMobDrops`                                                                                           | true ou false                        | `true`: os mobs mortos por uma explosão não largam itens. `false`: continuam a largar itens                                                                                                                                                                                                                     |
| `blockConversions`                                                                                          | lista de regras                      | Em que um bloco explodido se transforma em vez de voltar como era, de modo que uma construção se desgasta um passo por explosão                                                                                                                                                                                 |

`blockConversions` decide em que um bloco explodido se transforma em vez de voltar como era. Uma regra lê-se `<source>=<result>[@chance]`: a origem é um id de bloco, um id de bloco com um meta (`minecraft:log:1`), ou um nome do dicionário de minérios com um `#` à frente; o resultado é um id de bloco, um id de bloco com um meta, ou `nothing` para deixar o espaço vazio; a probabilidade vai de 0.0 a 1.0 e é 1.0 por predefinição. Vence a primeira regra que corresponder, por isso as regras específicas ficam acima das genéricas, e um bloco que já é o resultado de alguma regra nunca é convertido outra vez: uma parede cede um passo por explosão em vez de se desgastar até nada.

**Aspeto totalmente vanilla:** `EJECT_DROPS` mais `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` e `playerTNTAlwaysDrops`, todos desativados. Cada chave pode ser definida por dimensão.

**Os clientes vanilla** não veem nada de invulgar. O clarão é a única funcionalidade que coloca um bloco, pelo que com `vanillaClients` definido como `true` é forçado a desligado; tudo o resto são partículas e itens que um cliente simples entende.

Não são chaves de pacote: o registo de depuração do Blast Plaster e o seu emparelhamento de tronco para folhas (a identificação de árvores tem de ser uma única resposta em todo o jogo). Ambos ficam na config do próprio Blast Plaster.

## Mods de túmulos

*outros mods*

Não é preciso configuração. Os itens de `player_loot` juntam-se aos itens largados normais na morte antes de qualquer mod de túmulos os ler, pelo que acabam no túmulo com o inventário: funciona com o Gravestone, o GraveStone Mod, o Corail Tombstone e qualquer outro que leia a lista de itens largados na morte. Por entrada, `dropLoose` contorna a lista de itens largados, de modo que os itens ficam no chão para quem matou em vez de irem para o túmulo. Chaves e a ressalva de `dropLoose`: [Saque de jogadores](04-crafting-loot-and-trade.md#saque-de-jogadores).

## Ficheiros de visualizador do JEI

*outros mods*

`<namespace>/viewer/*.json` (cliente RDPL)

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Um ficheiro de visualizador altera o que o JEI apresenta, sem mexer no jogo: acrescenta páginas de descrição, esconde itens, fluidos, receitas e categorias inteiras, acrescenta pilhas de itens, distingue variantes de um item e indica catalisadores. Não faz nada sem o JEI; o Had Enough Items aceita plugins do JEI, por isso lê os ficheiros também.

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#ingotCopper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft.smelting", "items": ["mypack:forge"] } ]
}
```

| Chave          | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`     | Mods, namespaces ou opções `config:` que têm de estar presentes, como em todos os ficheiros de pacote                                                                                                                                                                                                                                                                                                                                                                                               |
| `info`         | Cada entrada lista `items` e um `text`. O texto é uma chave de idioma, traduzida a partir de `assets/<namespace>/lang` do pacote quando a página é apresentada. Um item escrito como `#nome` representa todos os itens com esse nome do dicionário de minérios                                                                                                                                                                                                                                      |
| `hide_recipes` | As chaves de um seletor de receitas (`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `match`) escondem receitas de fabrico pelo id; o JEI só fornece o id das receitas de fabrico, por isso as outras receitas são escondidas pela sua categoria. `types` lista ids de categorias do JEI, como `minecraft.fuel`, nesta linha, e esconde cada uma com as suas receitas. Um id que nenhum plugin carregado regista é registado no log e a categoria continua a ser mostrada como antes |
| `add_items`    | Pilhas de itens acrescentadas à lista de itens, escritas como um id de item com um `{nbt}` opcional, como `minecraft:diamond_sword{tier:2}`. O JEI mostra uma entrada por item, por isso uma pilha que difere do item simples apenas pelo seu NBT só aparece quando `subtypes` indica as chaves NBT desse item. Um item desconhecido é registado no log e ignorado                                                                                                                                  |
| `hide_items`   | Itens escondidos da lista de itens. Os nomes escrevem-se como no `names` de um ficheiro desativado, e `#nome` aceita um nome do dicionário de minérios. Os itens continuam no jogo                                                                                                                                                                                                                                                                                                                  |
| `hide_fluids`  | Fluidos escondidos do JEI, pelo nome do fluido, como `lava`. Um nome que não é um fluido registado é registado no log e ignorado                                                                                                                                                                                                                                                                                                                                                                    |
| `subtypes`     | Um objeto que vai do id do item para uma lista de chaves NBT de topo. As pilhas desse item cujos valores listados diferem ficam com as suas próprias entradas e consultas de receitas no JEI                                                                                                                                                                                                                                                                                                        |
| `catalysts`    | Cada entrada indica um id de `category` do JEI e os `items` mostrados como catalisadores, para que a página de receitas dessa categoria os mostre e uma pesquisa sobre eles encontre a categoria                                                                                                                                                                                                                                                                                                    |
| `groups`       | O JEI não tem API para grupos de itens, por isso um ficheiro que os lista é registado no log uma vez e os grupos não são mostrados                                                                                                                                                                                                                                                                                                                                                                  |

`/rdpl reload` volta a ler os ficheiros, porque o JEI se reinicia sempre que os recursos recarregam; F3+T faz o mesmo.

---

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](09-control-2.md) · [Seguinte →](11-reference.md)
