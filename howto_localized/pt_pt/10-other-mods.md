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

## Materiais do Tinkers' Construct

*outros mods*

`<namespace>/tinker_materials/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Um ficheiro acrescenta materiais ao Tinkers' Construct, ou à sua build Antique, e é lido no arranque antes de o Tinkers acabar de carregar, por isso as fundições de peças e as receitas de fundição que o Tinkers constrói a partir do fluido de um material já o incluem. Os ficheiros com um `requires` que não se cumpre são saltados.

```json
{
  "requires": ["tconstruct"],
  "removeMaterials": ["paper"],
  "materials": [
    {
      "id": "rubymetal",
      "color": "#E0115F",
      "displayName": "Ruby Metal",
      "craftable": true,
      "ore": "ingotRuby",
      "repair": [{ "ore": "ingotRuby", "needed": 1, "matched": 1 }],
      "shard": { "item": "minecraft:quartz" },
      "head": { "durability": 400, "speed": 5.0, "attack": 4.0, "level": 2 },
      "handle": { "modifier": 1.2, "durability": 30 },
      "extra": { "durability": 60 },
      "bowString": { "modifier": 1.3 },
      "arrowShaft": { "modifier": 0.8, "bonusAmmo": 5 },
      "fletching": { "accuracy": 0.9, "modifier": 1.1 },
      "traits": ["dense"]
    }
  ],
  "edits": [
    { "id": "flint", "head": { "durability": 999 } },
    { "id": "stone", "removeTraits": ["cheap"] }
  ]
}
```

Chaves de nível superior:

| Chave             | O que significa                                                                                                                                     |
| ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | Ids de mods que têm de estar carregados, como em todos os ficheiros de conteúdo                                                                     |
| `removeMaterials` | Ids de materiais a remover do Tinkers. Corre primeiro no ficheiro, por isso um ficheiro pode remover um material e acrescentar outro com o mesmo id |
| `materials`       | Novos materiais, abaixo. Um id que já existe é saltado com um erro; use `edits` para esse caso                                                      |
| `edits`           | Alterações a materiais que já existem, abaixo. Corre depois de `materials`                                                                          |

Chaves de uma entrada de `materials`:

| Chave               | O que significa                                                                                                                                                                                  |
| ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `id`                | Em minúsculas, sem espaços. Obrigatório                                                                                                                                                          |
| `color`             | Cor como `#RRGGBB`. Predefinição branco                                                                                                                                                          |
| `displayName`       | Nome mostrado no jogo. Sem ele, o Tinkers procura `material.<id>.name` num ficheiro de idioma                                                                                                    |
| `craftable`         | `true` permite fazer o material na bancada de peças a partir dos seus itens. Predefinição `false`                                                                                                |
| `fluid`             | Nome de fluido registado; o material torna-se fundível. Um fluido desconhecido salta o material                                                                                                  |
| `ore`               | Nome do dicionário de minérios do lingote; é também o item representativo                                                                                                                        |
| `repair`            | Lista de itens de reparação. Cada um tem `ore` ou `item` (com `meta` opcional), `needed` (itens consumidos, predefinição 1) e `matched` (lingotes de valor de reparação que dão, predefinição 1) |
| `shard`             | `{"item": "mod:name", "meta": 0}`, o item devolvido como fragmento (vale metade de um lingote)                                                                                                   |
| `traits`            | Ids de traços existentes, acrescentados como traços por predefinição                                                                                                                             |
| Blocos de atributos | Indicados abaixo                                                                                                                                                                                 |

Os blocos de atributos usam-se em `materials` e em `edits`. Numa alteração, um campo que fica de fora mantém o valor atual do material; num material novo, toma a predefinição.

| Chave                    | Campos (predefinição)                                                                                                                                                                                                                              |
| ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `head`                   | `durability` (100), `speed` (1.0), `attack` (1.0), `level` (0)                                                                                                                                                                                     |
| `handle`                 | `modifier` (1.0), `durability` (0)                                                                                                                                                                                                                 |
| `extra`                  | `durability` (0)                                                                                                                                                                                                                                   |
| `bow`                    | `drawSpeed` (1.0), `range` (1.0), `damage` (0.0)                                                                                                                                                                                                   |
| `bowString`              | `modifier` (1.0)                                                                                                                                                                                                                                   |
| `projectile`             | `{}`; marca o material como utilizável para pontas de projétil. Um atributo de cabeça acrescenta-o por si                                                                                                                                          |
| `arrowShaft`             | `modifier` (1.0), `bonusAmmo` (0)                                                                                                                                                                                                                  |
| `fletching`              | `accuracy` (1.0), `modifier` (1.0)                                                                                                                                                                                                                 |
| `core`, `plates`, `trim` | Atributos do Construct's Armory: `core` `durability` (1.0) e `defense` (0.0); `plates` `modifier` (1.0), `durability` (0.0), `toughness` (0.0); `trim` `durability` (0.0). São saltados com um erro quando o Construct's Armory não está carregado |

Chaves de uma entrada de `edits`:

| Chave               | O que significa                                                                                                   |
| ------------------- | ----------------------------------------------------------------------------------------------------------------- |
| `id`                | Um material existente. Um id desconhecido salta a entrada. Obrigatório                                            |
| Blocos de atributos | Substituem esse bloco; os campos que ficam de fora mantêm-se. Um atributo que o material não tinha é acrescentado |
| `traits`            | Ids de traços existentes a acrescentar como traços por predefinição                                               |
| `removeTraits`      | Ids de traços a remover do material, de todas as listas de atributos                                              |

As alterações correm quando o RDPL inicializa. O Construct's Armory acrescenta os seus traços de armadura aos materiais vanilla na sua própria inicialização, por isso remover um deles pode não ficar; os atributos de armadura não são afetados.

O RDPL não acrescenta nenhuma receita de fusão para o lingote; o Tinkers constrói a fundição da peça a partir do próprio fluido. Com `vanillaClients` definido como `true` nada daqui é registado, como acontece com qualquer outro conteúdo que acrescenta ao jogo.

Linhas de registo:

- `Loaded N Tinkers material(s)`, `Loaded N Tinkers material edit(s)` e `Loaded N Tinkers material removal(s)` quando todos os ficheiros estiverem lidos.
- `Tinkers material <id> in <file> cannot be removed, since it does not exist`
- `Tinkers edit in <file> names the material '<id>', which does not exist, skipping it`
- `Tinkers material <id> in <file> has no trait <trait> to remove`
- `Tinkers material <id> in <file> names the unknown trait <trait>, skipping the trait`
- `Tinkers material <id> in <file> has a repair item with no ore and no registered item '<item>', skipping it`
- `Tinkers material <id> in <file> names the shard item '<item>', which is not registered, skipping the shard`
- `Tinkers material <id> in <file> has armor stats, which need Construct's Armory, skipping them`

Deixado de fora:

| Item                               | Porquê                                                                                                                                      |
| ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| Definir um traço novo              | Um traço do Tinkers é código Java (uma subclasse de `ModifierTrait`), por isso não pode ser dados. Um material usa os traços que já existem |
| Materiais ocultos                  | O Tinkers retira os materiais ocultos no fim do post-init, a não ser que uma integração do Tinkers os mostre, e uma integração é código     |
| Função de localizador              | Uma função de script; `displayName` cobre um nome fixo                                                                                      |
| Remover um traço de todo o registo | Só a remoção de um material é dados                                                                                                         |

## Tipos de infusão do Mekanism

*outros mods*

`<namespace>/infusion_types/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Um ficheiro acrescenta tipos de infusão ao Mekanism, os tipos que o Metallurgic Infuser aceita, e pode tornar itens numa fonte de um deles. Os tipos são registados no arranque, antes de as texturas dos blocos serem montadas, por isso o ícone é apanhado do pack sem nenhum outro passo. As pontes de receitas do próprio mod chegam ao novo tipo pelo nome, como `mekanism:metallurgic_infuser` faz através de `infuse`.

```json
{
  "requires": ["mekanism"],
  "remove": ["fungi"],
  "types": [
    {
      "name": "sapphire",
      "texture": "mypack:blocks/infuse/sapphire",
      "items": [ { "item": "mypack:sapphire_dust", "amount": 10 } ]
    }
  ]
}
```

| Chave      | Obrigatório | Valor                  | Predefinição | O que faz                                                                                                                                                                                             |
| ---------- | ----------- | ---------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | não         | lista de textos        | nenhum       | Ids de mods, namespaces de packs ou opções `config:` que têm de estar presentes                                                                                                                       |
| `remove`   | não         | lista de textos        | nenhum       | Nomes de tipos de infusão existentes a remover, escritos exatamente como o Mekanism os nomeia. Corre antes de `types`, por isso um ficheiro pode remover um tipo e acrescentar outro com o mesmo nome |
| `name`     | sim         | texto                  | nenhum       | O nome do tipo. Um nome que o Mekanism já tem é registado e saltado                                                                                                                                   |
| `texture`  | sim         | localização de recurso | nenhum       | O ícone, como o caminho sob `textures/`. `mypack:blocks/infuse/sapphire` é `assets/mypack/textures/blocks/infuse/sapphire.png`, uma imagem de 16 por 16. Só o cliente precisa dela                    |
| `items`    | não         | lista de objetos       | nenhum       | Itens que contam como esta infusão. Cada um tem um `item`, escrito como nas outras pastas do pack, e um `amount` de 1 ou mais. Um item ou quantidade errados são registados e esse item é saltado     |

O nome do tipo no jogo é a chave de lang `infuse.<name>`, que o ficheiro de idioma do pack dá. Um servidor precisa do ficheiro também, já que uma máquina ou um item guardado nomeia o seu tipo e o Mekanism procura esse nome ao carregar. Um erro num tipo é registado e não para os outros. Um nome em `remove` que o Mekanism não tem é registado como `Mekanism infusion type {name} in {key} cannot be removed because no such type exists, skipping it`, e uma remoção que falha como `Mekanism infusion type {name} in {key}: could not remove it: {cause}`.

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
  "catalysts": [ { "category": "minecraft.smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft.smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft.crafting", "minecraft.smelting"],
  "add_fluids": ["water"],
  "hide_ingredients": [ { "type": "mekanism.client.jei.MekanismJEI.TYPE_GAS", "entries": ["tritium"] } ]
}
```

| Chave              | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | Mods, namespaces ou opções `config:` que têm de estar presentes, como em todos os ficheiros de pacote                                                                                                                                                                                                                                                                                                                                                                                               |
| `info`             | Cada entrada lista `items` e um `text`. O texto é uma chave de idioma, traduzida a partir de `assets/<namespace>/lang` do pacote quando a página é apresentada. Um item escrito como `#nome` representa todos os itens com esse nome do dicionário de minérios                                                                                                                                                                                                                                      |
| `hide_recipes`     | As chaves de um seletor de receitas (`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `match`) escondem receitas de fabrico pelo id; o JEI só fornece o id das receitas de fabrico, por isso as outras receitas são escondidas pela sua categoria. `types` lista ids de categorias do JEI, como `minecraft.fuel`, nesta linha, e esconde cada uma com as suas receitas. Um id que nenhum plugin carregado regista é registado no log e a categoria continua a ser mostrada como antes |
| `add_items`        | Pilhas de itens acrescentadas à lista de itens, escritas como um id de item com um `{nbt}` opcional, como `minecraft:diamond_sword{tier:2}`. O JEI mostra uma entrada por item, por isso uma pilha que difere do item simples apenas pelo seu NBT só aparece quando `subtypes` indica as chaves NBT desse item. Um item desconhecido é registado no log e ignorado                                                                                                                                  |
| `hide_items`       | Itens escondidos da lista de itens. Os nomes escrevem-se como no `names` de um ficheiro desativado, e `#nome` aceita um nome do dicionário de minérios. Os itens continuam no jogo                                                                                                                                                                                                                                                                                                                  |
| `hide_fluids`      | Fluidos escondidos do JEI, pelo nome do fluido, como `lava`. Um nome que não é um fluido registado é registado no log e ignorado                                                                                                                                                                                                                                                                                                                                                                    |
| `subtypes`         | Um objeto que vai do id do item para uma lista de chaves NBT de topo. As pilhas desse item cujos valores listados diferem ficam com as suas próprias entradas e consultas de receitas no JEI                                                                                                                                                                                                                                                                                                        |
| `catalysts`        | Cada entrada indica um id de `category` do JEI e os `items` mostrados como catalisadores, para que a página de receitas dessa categoria os mostre e uma pesquisa sobre eles encontre a categoria                                                                                                                                                                                                                                                                                                    |
| `remove_catalysts` | Cada entrada indica um id de `category` do JEI e os `items` retirados dos seus catalisadores, sejam quais forem os mods que os acrescentaram; a categoria mantém-se. Os nomes escrevem-se como em `hide_items`. Um id que nenhum plugin regista não corresponde a nada                                                                                                                                                                                                                              |
| `hide_info`        | Itens escritos como em `hide_items`. Cada página de descrição na categoria `jei.information` do JEI que liste um deles fica escondida, seja qual for o mod que a acrescentou                                                                                                                                                                                                                                                                                                                        |
| `category_order`   | Ids de categorias do JEI. As categorias indicadas vêm primeiro, nessa ordem, e as restantes seguem na sua ordem habitual. Os ficheiros acumulam-se por ordem de carregamento                                                                                                                                                                                                                                                                                                                        |
| `add_fluids`       | Fluidos acrescentados à lista de ingredientes do JEI, pelo nome do fluido, 1000 mB cada. Um nome que não é um fluido registado é registado no log e ignorado                                                                                                                                                                                                                                                                                                                                        |
| `add_ingredients`  | Para tipos de ingrediente que não são itens nem fluidos. Cada entrada tem um `type`, o campo estático de um `IIngredientType` do mod escrito `package.Classe.CAMPO` (por exemplo `mezz.jei.api.ingredients.VanillaTypes.ENCHANT`), e `entries`, os ids únicos do JEI dos ingredientes, com um `*` final para um prefixo. Traz de volta ingredientes registados que estavam escondidos; não cria os que o JEI nunca registou. Um tipo ou entrada que não é encontrado é registado no log e ignorado  |
| `hide_ingredients` | Mesmas entradas que `add_ingredients`; os ingredientes correspondentes ficam escondidos do JEI. Os ingredientes continuam no jogo. Oculta também fluidos, com o tipo `mezz.jei.api.ingredients.VanillaTypes.FLUID` e o id JEI de cada fluido, `fluid:` seguido do nome, como `fluid:lava`                                                                                                                                                                                                           |
| `groups`           | O JEI não tem API para grupos de itens, por isso um ficheiro que os lista é registado no log uma vez e os grupos não são mostrados                                                                                                                                                                                                                                                                                                                                                                  |

`/rdpl reload` volta a ler os ficheiros, porque o JEI se reinicia sempre que os recursos recarregam; F3+T faz o mesmo.

---

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](09-control-2.md) · [Seguinte →](11-reference.md)
