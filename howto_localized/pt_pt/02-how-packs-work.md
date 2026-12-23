[Índice](../../HOWTO.md#português-portugal) · [← Anterior](01-getting-started.md) · [Seguinte →](03-blocks-and-items-1.md)

# Como funcionam os pacotes

## Como funcionam as definições

*como funcionam os pacotes*

Além das pastas que substituem ficheiros, há pastas que descrevem coisas novas. Um ficheiro de definição agrupa uma ou mais coisas de um tipo sob `variants`, e cada chave dentro de `variants` é um nome de registo: `data/mypack/blocks/ore.json` com uma variante chamada `ruby_ore` regista `mypack:ruby_ore`. O nome do próprio ficheiro é apenas um agrupamento; um ficheiro pode conter um bloco ou uma dúzia que partilham as suas definições.

O registo acontece na prioridade mais baixa que o loader oferece, por isso, se um mod a sério registar o mesmo nome, o mod ganha e o teu ficheiro é ignorado. Nada aqui pode substituir um mod.

Quando dois pacotes definem o mesmo id, vence o último pacote na ordem de carregamento, e o log indica qual foi substituído. Os nomes de equipas e de objetivos de pontuação são a exceção: mantém-se o primeiro e o log regista o posterior como erro.

**Onde está o limite.** Tudo o que precise de uma entidade de bloco própria, de um ecrã, de um inventário ou de lógica própria por tick precisa de um mod a sério, com uma exceção: o tipo [contentor](03-blocks-and-items-1.md#contentores), que traz um inventário e um ecrã próprios. Tudo o que fique aquém disso é permitido.

### O teu namespace é o teu mod

*como funcionam as definições*

O namespace que escolhes é, para todos os efeitos práticos, um id de mod. Nada é carregado como mod e nunca aparece na lista de mods, mas tudo o que lê um id de mod lê o teu:

- Os nomes de registo são `mypack:ruby_ore`, exatamente como os de um mod, e ficam escritos em todos os mundos guardados que os contêm.
- As listas de permissão de minérios, biomas e receitas nas `settings` de um modelo de mundo correspondem-lhe, por isso `"oreWhitelist": ["mypack"]` mantém o teu minério e bloqueia o de todos os outros.
- O `/rdpl which`, o `/rdplserver oregen` e os relatórios agrupam todos por ele.
- O JEI, as tags e as pesquisas de outros mods veem-no da mesma forma.

Por isso escolhe um nome no início e nunca o mudes. Renomear um namespace deixa órfão tudo o que já foi colocado num mundo, tal como um mod que muda de id, e é para reparar isso que existe o `registry_remap`.

Isto funciona nos dois sentidos: `requires` aceita um namespace de pacote tão bem como o id de um mod instalado, por isso um pacote pode depender de outro e ser ignorado quando este não está instalado.

Um mod ou um pacote indicado em `requires` que não esteja instalado faz com que a definição seja ignorada: uma linha vai para `logs/rdpl.log` a nomear o que faltava, e o jogo continua. Se um bloco que esperavas não está no separador criativo, essa linha do registo é o primeiro sítio onde olhar.

`requires` aceita apenas ids simples. Não há sintaxe de intervalo de versões, por isso pode dizer que um mod tem de estar presente, mas não qual a versão.

O id do próprio mod, `resourcedatapackloader`, é reservado. Definir conteúdo sob ele é ignorado e registado, porque reivindicaria a posse de coisas que este mod regista. Substituir os recursos do próprio mod continua a ser permitido, só registar conteúdo lá não.

Todas as tabelas abaixo seguem as convenções de [Ler as tabelas](01-getting-started.md#ler-as-tabelas).

A maioria das definições aceita também `requires`, uma lista de ids de mods ou namespaces de pacotes que têm de estar presentes, sem o que o ficheiro é ignorado.

### Opções de pacotes

*como funcionam as definições*

Todas as chaves que um ficheiro de opções aceita:

```json
{
  "hide": false,
  "enableTestingContent": true,
  "enableLoserBlocks": {
    "default": false,
    "hide": true,
    "description": "Registers the loser blocks"
  },
  "stages": {
    "provider": "tags"
  }
}
```

| Chave                      | Obrigatório | Valor                  | Predefinição                 | O que faz                                                                                                                                                                                                       |
| -------------------------- | ----------- | ---------------------- | ---------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| um nome de opção           | sim         | booleano, ou um objeto |                              | `true` ou `false` é a predefinição da opção: com `true` começa em `true`, com `false` começa em `false`. Um objeto contém as três chaves abaixo                                                                 |
| `hide` ao nível superior   | não         | booleano               | `false`                      | `true`: Mantém as opções deste pacote fora do ecrã de opções e do ficheiro gerado, enquanto continuam a condicionar o conteúdo com as suas predefinições. `false`: Mostra-as no ecrã de opções, como de costume |
| `default`                  | sim         | booleano               |                              | O valor da opção até o utilizador o alterar: com `true` começa em `true`, com `false` começa em `false`. Um objeto sem um `default` booleano é ignorado, com um aviso                                           |
| `hide` dentro de uma opção | não         | booleano               | `false`                      | `true`: Oculta essa opção, que assim não pode ser alterada e fica na sua predefinição. `false`: Mostra-a no ecrã de opções, onde pode ser alterada                                                              |
| `description`              | não         | texto                  | nenhum                       | Mostrada por baixo do nome da opção no ecrã de opções                                                                                                                                                           |
| `stages` ao nível superior | não         | objeto                 | `{"provider": "gamestages"}` | Não é uma opção: define onde ficam as fases. `provider` é `gamestages` ou `tags`; ver o parágrafo abaixo                                                                                                        |

Um pacote pode trazer uma pasta `config` ao lado de `assets` e `data`, com ficheiros JSON de opções verdadeiro/falso e as suas predefinições:

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

Um ficheiro com `"hide": true` ao nível superior mantém as opções desse pacote fora do ecrã de opções e do ficheiro gerado, enquanto as opções continuam a condicionar o conteúdo com as suas predefinições. Duas situações pedem isto: conteúdo que ainda não está pronto para publicar e pacotes-modelo, onde as opções são mecanismo que mantém as definições unidas e não uma escolha que alguém deva fazer. Remove a chave para os publicar. O mesmo funciona por opção: `"hide": true` dentro do objeto de uma opção oculta apenas essa, de modo que um pacote concluído pode ter um interruptor para conteúdo inacabado, ou uma barreira de modelo, sem que nenhum deles apareça:

    { "enablePackB": { "default": false, "hide": true } }

Como uma opção oculta não pode ser alterada, uma oculta com a predefinição `true` fica efetivamente forçada a `true`, para conteúdo que tem de continuar ligado através do mecanismo de opções mas não é uma escolha.

Uma opção também pode ser um objeto com uma descrição, mostrada por baixo do seu nome no ecrã de opções:

    { "enableTestingContent": { "default": true, "description": "Regista os blocos e itens de teste" } }

O objeto `stages` ao nível superior não é lido como opção. Define o que são as fases com que `hasStage`, `addStage`, `removeStage` e as condições de fase funcionam. `gamestages`, a predefinição, faz delas fases do GameStages quando este está instalado, para que os comandos do próprio GameStages e as verificações de fase de outros mods também as vejam. `tags`, ou um jogo sem GameStages, faz delas tags no jogador. O primeiro pacote que define `provider` é que decide: um pacote posterior que indique outro é registado e ignorado, tal como um valor desconhecido. O pacote-raiz não é lido para este efeito.

No arranque, os ficheiros de opções do pacote tornam-se um verdadeiro ficheiro de config que pertence ao utilizador, com o nome do pacote, `rdploader/config/PackA.json`, criado com as predefinições do pacote e fundido nas atualizações do pacote, para que as opções novas cheguem sem tocar no que o utilizador já definiu. As alterações aplicam-se no arranque seguinte do jogo, exceto uma opção que só as [entradas de idioma condicionais](04-crafting-loot-and-trade.md#entradas-de-idioma-condicionais) leem, que se aplica ao clicar em Concluído, e o botão Opções do pacote nos ecrãs de seleção de mundo e de criação de mundo é onde um jogador as altera. As opções pertencem apenas a pacotes com nome, isto é, a zips, já que o ficheiro gerado tem o nome do pacote; os ficheiros soltos em `rdploader/assets` e `rdploader/data` não têm nome de pacote e não trazem opções, por isso comprime o conteúdo solto num pacote com nome se precisar de um interruptor.

Se um destes ficheiros não for JSON válido, é reescrito com as predefinições do pacote e o ficheiro antigo fica guardado ao lado como `<pack>.json.bak`, e o registo di-lo.

A lista `requires` de qualquer definição pode então nomear uma opção com uma entrada `config:`: `"requires": ["config:enableTestingContent"]` regista esse conteúdo apenas enquanto a opção for true, exatamente como um mod em falta o ignoraria. Um nome simples verifica o ficheiro de todos os pacotes e todos os pacotes que o definem têm de estar de acordo; `"config:PackA:enableTestingContent"` nomeia um só pacote. Uma opção que nenhum pacote define conta como false e é avisada uma só vez.

Uma opção que condiciona algo com que um mundo foi criado é lembrada por esse mundo, registada de novo sempre que o mundo é guardado. Altera-a e abre o mundo outra vez, e quando a alteração deixa conteúdo que o mundo contém por registar, é feita primeiro uma cópia de segurança do mundo, para a pasta `backups` do próprio jogo, exatamente como o ecrã Editar mundo faz; se essa cópia falhar, o mundo não é aberto. O primeiro jogador na Superfície é informado de quais as opções que mudaram e de que a cópia foi feita, quando foi.

Uma entrada `file:` condiciona a existência de um ficheiro ou pasta na pasta do jogo, para ligar conteúdo a algo fora dos pacotes do próprio RDPL, como o pacote de recursos de outro mod: `"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` regista o conteúdo apenas enquanto esse ficheiro exato estiver instalado. O caminho é relativo à pasta do jogo, escrito sempre com barras normais, e não pode conter `..`.

### Herdar definições

*como funcionam as definições*

Uma definição de bloco ou de item pode partir de outra do mesmo tipo com `"inherits"`, indicando o nome de registo de qualquer variante, e depois substituir o que difere:

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "hardness": 4.0 } } }

O filho copia todos os valores do ficheiro do pai e da variante indicada, a ordem dos ficheiros nunca importa, as cadeias resolvem-se começando pelo pai, e um ciclo ou um pai em falta é registado e deixa o filho como foi escrito. Os campos que o filho escreve substituem o valor herdado; as propriedades de variante aninhadas substituem-se uma a uma, mas listas como `requires` substituem-se por inteiro, por isso escreve a lista completa que pretendes. Os blocos herdam apenas de blocos e os itens apenas de itens.

Um ficheiro de dimensão ou de bioma também pode herdar: nomeia outro ficheiro do mesmo tipo como `namespace:caminho`, ou só pelo caminho se estiver no próprio namespace. As dimensões herdam apenas de dimensões e os biomas apenas de biomas:

    { "inherits": "mypack:ruby_overworld",
      "sky": { "fogColor": "112233" } }

O filho mantém tudo o que o ficheiro do pai escreve e sobrescreve só o que ele próprio escreve. Um valor simples ou uma lista substitui o herdado por inteiro, enquanto um objeto de nível superior, como `sky`, `terrain` ou `weather`, é fundido um nível abaixo: as chaves que o filho escreve vencem, as que omite ficam as do pai, e tudo o que está aninhado mais fundo é substituído por inteiro. `requires` é herdado como qualquer outra lista, por isso o filho de um modelo desativado escreve `"requires": []`. Cadeias, círculos e um pai em falta tratam-se como nos blocos, e o pai é a cópia desse ficheiro do pacote que vence o nome do ficheiro. Uma dimensão ou um bioma do vanilla sem ficheiro teu não pode ser pai; um bioma vai buscar as definições do vanilla com `baseBiome`.

### Modelos de blocos e itens

*como funcionam as definições*

Um pai pode ser um modelo puro que nunca entra no jogo, já que a herança lê os próprios ficheiros de definição e não o que foi registado. Condiciona o modelo a uma opção oculta que está forçada a `false`, e ele não regista nada enquanto os seus valores continuam herdáveis:

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`data/jacksmod/blocks/ore_template.json`

```json
{
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "creativeTab": "jacksmod:tab",
  "expDrop": { "min": 2, "max": 5 },
  "requires": ["config:templates"],
  "variants": {
    "ore_template": { "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`data/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "hardness": 4.0 }
  }
}
```

O modelo nunca é registado, enquanto `jacks_ore` é registado com o material, o som, a ferramenta, o separador, os itens de experiência largados e a resistência do modelo, substituindo apenas a dureza. O filho tem de escrever o seu próprio `requires`, aqui limpo para uma lista vazia, porque de outro modo herdaria o do pai e desapareceria com ele.

O pai de uma dimensão ou de um bioma pode ser um modelo do mesmo modo, protegido pela mesma opção forçada a `false`.

## O que podes substituir

*como funcionam os pacotes*

- **Tudo o que está na pasta de recursos de um mod**, texturas, modelos, blockstates, ficheiros de idioma, sons, tipos de letra, textos de splash, livros-guia, manuais
- **Progressos, tabelas de saque, tags e funções**, do lado do servidor, por isso funcionam também em servidores dedicados
- **Receitas**, substitui a receita de um mod ou adiciona a tua
- **Modelos de estrutura**, os ficheiros `.nbt` que os mods usam para edifícios gerados, em `<namespace>/structures/`
- **Renomeações de registo**, mantêm os mundos antigos a funcionar quando um mod renomeia um bloco ou item
- **Remoção de receitas**, elimina uma receita de fabrico por nome, namespace ou resultado
- **Trocas de receitas**, troca um item por outro em cada receita de fabrico e de cozedura que o use, ver [Trocas de receitas](04-crafting-loot-and-trade.md#trocas-de-receitas)
- **Blocos e itens desativados**, retira qualquer bloco ou item de jogo, ver [Blocos e itens desativados](04-crafting-loot-and-trade.md#blocos-e-itens-desativados)
- **Injeções de saque**, acrescentam um grupo a uma tabela de saque em vez de substituir tudo
- **Remoções de saque**, tiram uma entrada ou um item de uma tabela de saque, ou esvaziam-na, sem substituir tudo
- **Itens largados por blocos**, acrescentam ou substituem o que qualquer bloco larga quando é partido, experiência incluída
- **Saque de jogadores**, lança uma tabela de saque quando um jogador morre, além do que transportava ou em vez disso
- **Itens vinculados à alma**, mantenha os itens marcados após a morte e o renascimento
- **Propriedades de blocos, itens e poções existentes**, dureza, luz, tamanhos de pilha, comida em qualquer coisa, os efeitos de uma poção, ver [Substituições de propriedades](03-blocks-and-items-2.md#substituições-de-propriedades)
- **Mobs existentes**, atributos, tarefas, cérebros, sons, marcas e spawns de um mob que o jogo ou um mod já tem, ver [Alterar um mob existente](05-creatures-and-hazards.md#alterar-um-mob-existente)
- **Receitas de fornalha, tempos de queima de combustíveis, separadores criativos e eventos de som**

O que um bloco larga é a sua tabela de saque nesta versão: para alterar o que a pedra larga, inclui `data/minecraft/loot_tables/blocks/stone.json` e, para acrescentar sem substituir, uma injeção de saque ou uma regra de [itens largados por blocos](04-crafting-loot-and-trade.md#itens-largados-por-blocos), que também pode dar experiência.

O RDPL serve bem para substituir uma ou duas receitas, e as receitas do teu próprio conteúdo devem ser acrescentadas no pacote a seu lado. Para um controlo total das receitas num modpack, o KubeJS e o CraftTweaker são melhores opções, e um ficheiro aqui continua a substituir o original por completo, por isso, para alterar um ingrediente ou retirar uma entrada de saque, usa essas ferramentas.

## Pacotes do lado do servidor

*como funcionam os pacotes*

Um pacote pode viver só no servidor, com jogadores em clientes vanilla simples, sob uma restrição: **nada nele pode registar coisa alguma**. O mod aceita qualquer remoto; o pacote decide. Um cliente vanilla joga com os registos com que veio, por isso um pacote que lhes acrescenta algo tem de estar nos dois lados.

| Basta o servidor                                                                                                                                                                                                                                                                            | Precisa do pacote também no cliente                                                                                                           |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldgen`, `worldtemplates`, `gamerules`, `structures`, `structuremaps`, `citymaps`, `villages`, `for_each` (os seus geradores só de assets, e qualquer um que escreva `items`, `blocks` ou `entities` também precisa do cliente), `pathintersects`, `caveregions`, `biomes`, `dimensions` | `blocks`, `items`, `fluids`, `materials`, `containers`                                                                                        |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `brewing`, `anvils`, `affixes`, `gems`, `enchanting`, `tags`, `disabled`                                                                                                                                   | `potions`, `potion_types`, `enchantments`, `sounds`, `tabs`, `exposures`, `tooltips`                                                          |
| `loot_tables`, `loot_injections`, `loot_removals`, `mob_drops`, `player_loot`, `soulbound`, `advancements`, `functions`, `veins`, `weights`, `spawn_swaps`                                                                                                                                  | `entities`, `villagers`, `portalframes`, `curioslots`                                                                                         |
| `gates`, `cards`, `trades`, `registry_remap`, `teams`, `scoring`, `ranks`, `starting_items`, `raids`, `hardness`, `blastplaster`                                                                                                                                                            | `models`, `blockstates`, `textures`, `lang`, `worldintro`, `overrides`, `entity_overrides` (pastas do cliente: sem cliente, deixa-as de fora) |
| toda a camada de controlo, as definições e a pré-geração                                                                                                                                                                                                                                    |                                                                                                                                               |

A coluna da direita é um limite intransponível: blocos, itens, tipos de entidade, sons e efeitos de poção que um cliente vanilla não tem não lhe podem ser descritos, e o portal próprio de uma dimensão é um dos blocos do pacote; as exposições só carregam junto com esse conteúdo. A coluna da esquerda funciona porque tudo o que lá está ou corre inteiramente no servidor, ou chega ao cliente como entradas de pacote de dados que o vanilla já lê (biomas, regiões de cavernas, tipos de dimensão), ou chega através de pacotes de rede que o vanilla já fala (ranhura de resultado de fabrico preenchida pelo servidor, pacotes de progressos normais, recusas de passagem por mensagem de estado, e uma retenção de pré-geração feita de pacotes vanilla de modo de jogo, título e teletransporte).

Fica no servidor, e só o cliente próprio do mod o desenha: o `background` de uma barra de chefe, `heartColors` num ficheiro de corações, `tooExpensive` num ficheiro de bigorna, `enchantCosts` e `lapisCosts` num ficheiro de encantamento, os nomes dos afixos e dos encaixes de gemas, a dica de vinculado à alma, o `tooltip` de um bloqueio de receita, `hideInViewer`, `hide` e `tooltip` de uma regra de fabrico, o `rarity` de uma substituição, as chaves `sky` de uma dimensão que não sejam as definidas uma única vez ao carregar o mundo, o `ambience` dela e o clima `rain` e `wind`, e toda a alteração de `sky` e `ambience` que um ambiente faça, incluindo os tons da estação. Com `vanillaClients` definido como `true`, cada um destes valores que um pacote define é indicado no registo, e o resto do ficheiro continua a aplicar-se. A dica de vinculado à alma não é registada, já que todo o ficheiro de vinculado à alma tem uma.

Configuração:

1. Põe `vanillaClients` a `true` na config (categoria `content`, requer um reinício). Impõe a coluna da direita: essas pastas são ignoradas no carregamento e cada ficheiro ignorado é nomeado no registo, de modo que um ficheiro de bloco esquecido se torna uma linha de registo em vez de uma ligação recusada.
2. Mantém na mesma as definições fora das pastas da direita; os ficheiros ignorados são peso morto. Onde o pacote referencia itens (o `hold` de uma passagem, `killedDrops`, resultados de receitas, trocas), indica apenas itens que o vanilla ou os outros mods de dois lados do servidor fornecem. Um bioma que indica os blocos de solo do próprio pacote mantém o solo do bioma base, e uma dimensão aberta pelo seu próprio portal precisa desse bloco de portal, por isso envia os jogadores para lá por comando.
3. As variantes de entidades são tipos de entidade próprios nesta versão, por isso pertencem à coluna da direita: com `vanillaClients` definido como `true` são ignoradas, juntamente com os seus spawns, e o registo nomeia-as.
4. Instala no servidor como habitualmente, com o Blast Plaster, que o mod exige e que também não regista nada. Nada vai para as máquinas dos jogadores; o `/rdpl` não existirá para eles.
5. Testa com uma entrada limpa de um cliente vanilla da mesma versão. As falhas são ruidosas: a ligação é recusada à porta, não quebrada em silêncio mais tarde.
6. Três lacunas cosméticas aceites: as receitas acrescentadas pelo servidor fabricam-se mas não aparecem no livro de receitas; a retenção enquanto o terreno é criado é uma retenção de espectador simples com o progresso na barra de ação, sem o nevoeiro e o logótipo que o cliente do próprio mod desenha; e o diálogo de um aldeão chega como linhas de chat, com cada resposta como uma linha numerada para clicar, que executa `/rdplserver talk <number>`.

## Renomeações de registo

*como funcionam os pacotes*

`<namespace>/registry_remap/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Quando um mod renomeia um dos seus blocos ou itens, os mundos guardados antes da renomeação perdem-nos. Coloca aqui um ficheiro para mapear o nome antigo para o novo:

```json
{
  "registry": "minecraft:item",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| Chave      | Obrigatório | Valor                                | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                     |
| ---------- | ----------- | ------------------------------------ | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `registry` | sim         | nome de registo                      | nenhum       | O registo a que os nomes pertencem. Os nomes da 1.12.2 `minecraft:blocks`, `minecraft:items`, `minecraft:biomes`, `minecraft:enchantments`, `minecraft:potions`, `minecraft:potiontypes`, `minecraft:soundevents`, `minecraft:entities` e `minecraft:villagerprofessions` são lidos como os registos modernos correspondentes |
| `mapping`  | sim         | objeto de nome antigo para nome novo | nenhum       | Cada nome antigo e o nome que passou a ter                                                                                                                                                                                                                                                                                    |

O registo é aquele a que a entrada pertence, com o nome que o jogo lhe dá: `minecraft:item`, `minecraft:block`, `minecraft:entity_type` e assim por diante. As renomeações encadeiam-se, por isso mapear A para B e depois B para C envia A diretamente para C.

## API de mods

*como funcionam os pacotes*

Um mod pode incluir conteúdo RDPL no seu próprio jar, sem precisar de um pacote separado. Coloca uma pasta chamada `rdploader` na raiz do jar e organiza-a exatamente como um pacote:

```
thatmod.jar
  META-INF/mods.toml                (1.21.1: META-INF/neoforge.mods.toml)
  rdploader/data/thatmod/blocks/ruby_ore.json
  rdploader/assets/thatmod/textures/block/ruby_ore.png
```

O que um mod inclui é uma predefinição, não uma substituição. Carrega por baixo de todos os pacotes da pasta de pacotes, por isso tudo o que o autor de um pacote escrever ganha sobre isso, e um mod só pode fornecer ficheiros sob um namespace que declare no seu próprio ficheiro de mods. Os ficheiros sob qualquer outro namespace são ignorados com um aviso, e o mesmo acontece com uma pasta `rdploader` aninhada dentro de um namespace, para que um mod não possa redefinir em silêncio o conteúdo de outro mod ou de um autor de pacotes.

Cada mod que inclua uma recebe uma entrada em `rdploader/config/mods.json` na primeira vez que é visto:

```json
{
  "thatmod": {
    "enabled": true,
    "priority": -1
  }
}
```

| Campo      | Valores           | Predefinição | O que faz                                                                                                                                                                               |
| ---------- | ----------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enabled`  | `true` ou `false` | `true`       | `true`: O conteúdo desse mod é usado. `false`: Desliga o conteúdo desse mod, tal como `.disabled` desliga um pacote                                                                     |
| `priority` | `-1` ou um número | `-1`         | `-1` mantém o mod por baixo de todos os pacotes; qualquer outro número coloca-o na ordem de [prioridade](01-getting-started.md#organizar-pacotes) normal, ao lado dos pacotes numerados |

Um pacote de mod nunca entra no nível de substituição dos pacotes de recursos, seja qual for o valor de `overrideResourcePacks`, uma vez que só um autor de pacote o pode pedir com a letra `O`. O registo assinala os pacotes de mods e lista os pacotes do mais baixo para o mais alto, para que nada carregue sem ser visto.

## Pacotes escritos para 1.12.2

*como funcionam os pacotes*

Um pacote feito para a linha 1.12.2 carrega tal como está. O loader reconhece-o pelo formato do seu `pack.mcmeta`, por pastas de definições em `assets/` sem `data/` ao lado, ou por um ficheiro `.lang`, e leva-o para a frente. Um zip é convertido uma só vez, dentro de si próprio: todos os ficheiros que esta versão lê de forma diferente são escritos na pasta `versions/1.20.1/` do zip (1.21.1: `versions/1.21.1/`) com tudo o que se segue já feito, e os ficheiros da 1.12.2 na raiz ficam como estavam, por isso o mesmo zip continua a carregar na 1.12.2, como descreve [um zip para todas as versões](01-getting-started.md#organizar-pacotes). A conversão marca a pasta que escreve com um ficheiro `port.stamp` com a versão do RDPL. Um zip que já tem a pasta desta versão é lido através dela; quando o seu `port.stamp` indica outra versão do RDPL, a conversão escreve a pasta de novo, substituindo todos os ficheiros nela e nomeando cada um no registo, e uma pasta sem `port.stamp`, como uma escrita pelo autor do pacote, nunca é convertida outra vez. Os ficheiros da 1.12.2 na raiz que a conversão substituiu, como as definições em `assets/`, os ficheiros `.lang`, os blockstates e modelos da 1.12.2 e as texturas em `textures/blocks/` e `textures/items/`, não são lidos nesta versão; só os ficheiros da raiz que a conversão deixa passar sem alteração, como os sons, continuam a ser. O zip é escrito primeiro num ficheiro temporário e só substitui o original quando está completo. Os ficheiros soltos em `rdploader/assets` não são reescritos; são lidos através da mesma conversão sempre que a pasta é analisada. Os ficheiros que um gerador cria para um pacote destes são convertidos como os próprios ficheiros do pacote, e um que não tenha forma nesta versão, como um ficheiro de dicionário de minérios, é descartado com um aviso.

- As pastas de definições passam de `assets/<namespace>/` para `data/<namespace>/`, e as pastas de dados do vanilla com elas: receitas, tabelas de saque, injeções de saque, progressos, funções e estruturas.
- `textures/blocks/` e `textures/items/` são servidas como `textures/block/` e `textures/item/`, nos modelos, nos mapas de píxeis e nos próprios ficheiros. Um modelo de item em `models/item/<file>/<variant>.json` é servido como `models/item/<variant>.json`.
- Todos os ids com metadados, `minecraft:wool:14` ou `minecraft:dye:4`, passam pelos corretores de dados do próprio jogo, o mesmo código que atualiza um mundo da 1.12.2, por isso saem como o bloco ou item em que se tornaram: `minecraft:red_wool`, `minecraft:lapis_lazuli`. Um estado de bloco que sobreviveu à simplificação como propriedade, `minecraft:log:1` para `minecraft:oak_log` com `axis=y`, sai como um objeto `properties`. Os ids do próprio pacote resolvem-se através das suas próprias definições: `mypack:materials:5` torna-se a variante cujo `meta` era 5, e `mypack:ruby_ore` a primeira variante do ficheiro, já que cada variante é aqui um bloco por si só. Os nomes de entidades e biomas são corrigidos da mesma forma, e os números de dimensão tornam-se ids.
- As `variants` mantêm as suas chaves; o `meta` é descartado e o `oreDict` torna-se `tags` através do mapeamento do dicionário de minérios para as tags de convenção. Um ficheiro `oredict/*.json` torna-se um ficheiro de tag de itens por cada nome a que acrescenta ou de que remove: uma remoção `-name` cai na lista `remove` da tag, e remover `*` substitui a tag. Um `creativeTab` simples toma o namespace do pacote, e uma etiqueta de separador do vanilla da 1.12.2 como `misc` torna-se o separador vanilla mais próximo.
- Um ficheiro `.lang` é servido como o `.json` que o jogo lê, com `tile.mypack:file.variant.name` como `block.mypack.variant`, `item.` da mesma forma, `itemGroup.x` como `itemGroup.mypack.x`, `fluid.x` como as duas chaves de fluido, e tudo o resto como está escrito.
- Um ficheiro `.lang` numa pasta `langgates/<name>/` é servido da mesma forma, por isso uma pasta de condição escrita para a 1.12.2 não precisa de nenhuma alteração.
- Um blockstate da 1.12.2 não é servido de todo. Em vez disso, as suas texturas são lidas e servidas com os nomes que o gerador procura, `textures/block/<variant>.png` com `_top` e `_bottom` onde o blockstate tinha `end`, `top` ou `bottom`, por isso o blockstate e os modelos são gerados para cada variante como seriam para um pacote escrito aqui.
- As receitas perdem o seu `data` e ganham ids simplificados, `forge:ore_shaped` torna-se `minecraft:crafting_shaped` com ingredientes `ore` como `tag`, as tabelas de saque perdem o `set_data` da mesma forma, e o `item` com `data` de um progresso torna-se `items`. O `background` de um progresso passa de `textures/blocks/` para `textures/block/`.
- O vocabulário Forge da 1.12.2 de uma receita também é levado: um tipo de ingrediente `forge:ore_dict` ou `minecraft:item` é descartado, um ingrediente `minecraft:item_nbt` torna-se `forge:nbt` (1.21.1: `neoforge:components`) com o seu nbt passado pelos corretores de dados, `minecraft:item_exists` torna-se `forge:item_exists` (1.21.1: todas as condições tomam o seu nome `neoforge`, sob `neoforge:conditions`), um item sem namespace toma o da receita, e `data` 32767 torna-se uma lista de todas as variantes. Uma `#CONSTANT` de um `_constants.json` de um mod não pode acompanhar, e o registo nomeia-a. Onde quer que uma lista nomeie itens, `name:*` torna-se todas as variantes que o item tinha, e um valor único toma a primeira; isto chega aos resultados de `recipe_removals` e às remoções de `furnace`, que também são levados como itens. O `item` ou `with` de uma bigorna escrito como `name:*` torna-se uma lista de todas as variantes, e qualquer uma delas serve.
- As tabelas de saque renomeadas desde a 1.12.2 são renomeadas onde quer que um pacote nomeie uma: o alvo de um `loot_injections`, o alvo de um `loot_removals` e os seus IDs de item, uma tabela de `player_loot` e uma entrada `loot_table` (1.21.1: o seu `value`), por isso `minecraft:entities/zombie_pigman` torna-se `minecraft:entities/zombified_piglin`. `killed_by_player` com `inverse` torna-se uma condição `inverted`, `entity_properties` com `on_fire` torna-se um predicado `flags`, e os nomes de `set_attributes` como `generic.maxHealth` tornam-se `generic.max_health` (1.21.1: a operação toma o seu novo nome, e o `name` do modificador torna-se o seu `id`).
- Uma substituição de um bloco da 1.12.2 que a simplificação dividiu, como `overrides/minecraft/wool.json`, é lida como uma substituição de todos os blocos em que se tornou, todas as dezasseis lãs, já que a 1.12.2 alterava todas as variantes de uma vez.
- O `gameLoopFunction` de um ficheiro de regras do jogo torna-se a tag de funções `#minecraft:tick`, escrita como `data/minecraft/tags/functions/tick.json`, já que a regra do jogo deixou de existir. Os números de dimensão do próprio pacote são lidos através dos seus ficheiros `dimensions`, por isso `"id": 7` em `dimensions/verdant.json` faz de 7 `mypack:verdant` onde quer que o pacote o nomeie. Os dois lados de um par `villageBlocks` são corrigidos, a probabilidade mantida, e um ficheiro `registry_remap` pode manter os plurais da 1.12.2 `minecraft:blocks` e `minecraft:items`.
- Um modelo de mundo que desliga todas as estruturas que a 1.12.2 tinha numa dimensão desliga também as estruturas que só esta versão tem lá: `ancient_cities`, `buried_treasures`, `ocean_ruins`, `pillager_outposts`, `ruined_portals`, `shipwrecks` e `trail_ruins` na Superfície e `nether_fossils` no Nether. Deixa um dos nomes da 1.12.2 ligado e elas ficam como estão. As chaves de controlo de geradores, `blockWorldGenerators` e as suas companheiras, são deixadas de fora de um modelo convertido com uma linha no registo, já que nada aqui as lê. As camadas de `generatorOptions` de um modelo plano têm os nomes de blocos corrigidos da mesma forma, por isso `minecraft:grass` torna-se `minecraft:grass_block`.
- As funções são reescritas linha a linha para a sintaxe de comandos desta versão. Os ids com valores de dados passam pelos mesmos corretores de dados, por isso `give @p minecraft:wool 1 14` torna-se `give @p minecraft:red_wool 1` e `give @p mypack:materials 1 5` dá a variante cujo `meta` era 5, e o nbt de itens, entidades e blocos é corrigido como o de um mundo seria (1.21.1: o nbt de um item torna-se os seus componentes). `testforblock`, `testfor` e `scoreboard players test` tornam-se `execute if`, `execute <entity> <x> <y> <z> [detect ...]` torna-se `execute as ... at @s [positioned ...] [if block ...] run`, `effect` toma `give` e `clear`, `blockdata`, `entitydata` e `replaceitem` tornam-se `data merge` e `item replace`, e `scoreboard teams` e `scoreboard players tag` tornam-se `team` e `tag`. Os seletores trocam `score_X_min` e `score_X` por `scores`, `r` e `rm` por `distance`, `l` e `lm` por `level`, `m` por `gamemode`, `c` por `limit` e `sort`, e `rx` e `ry` por `x_rotation` e `y_rotation`. Os números de encantamentos e efeitos, os nomes de partículas e sons, os números de modo de jogo e dificuldade, uma duração de `weather` em segundos e um `tp` relativo de outra entidade também são levados. Uma linha que a conversão não consegue levar é transformada num comentário (um `# ` à frente da linha) e o registo nomeia o ficheiro, a linha e o motivo; a função continua a carregar, sem essa linha, até ser restaurada à mão. O `block_drops` é levado tal como está, com o seu `meta` incorporado no nome do bloco ou nas suas `properties`.
- O piso de um mundo plano da 1.12.2 ficava em y 0, e esta versão traça um mundo plano a partir do seu fundo em y -64, por isso a conversão desce as alturas com ele. Onde o `worldType` de um modelo de mundo é `flat` ou `superflat`, o seu `worldSpawn` e `resetSendsTo` descem 64 (até ao seu `worldMinHeight` quando este é indicado), e o mesmo acontece com as alturas de `spawn`, `standIn` `at` e `spawnBox` de uma equipa e com o `opens.lobby` de um ficheiro de pontuação quando todos os modelos de mundo que o pacote inclui são planos. Uma dimensão do pacote com terreno `flat` desce o seu `groundLevel`, e qualquer posição que nomeie essa dimensão, da mesma forma (pelo seu `minHeight` quando o tem). As funções não dizem onde correm, por isso, quando a Superfície do pacote é plana, todos os y absolutos nas suas funções descem 64, incluindo o `y` de um seletor, e o registo di-lo uma só vez; as alturas `~` e `^` ficam como estão. Um mundo com terreno normal mantém todas as coordenadas, já que a sua superfície fica ao nível do mar.
- Um item derivado nomeia campos e métodos com os nomes Mojang nesta versão, pelo que `toolMaterial` passa a `tier`, `efficiency` passa a `speed`, `hasEffect` passa a `isFoil` e `getItemStackDisplayName` passa a `getName`. Veja [Itens derivados](03-blocks-and-items-1.md#itens-derivados).
- Ficheiros `soulbound`: `items` recebe o id simples nesta versão, já que as formas `:meta` e `:*` existem apenas na 1.12.2. A chave `nbt` lê a tag raiz da própria pilha, que é o dado personalizado a partir da 1.21.

O registo traz uma linha de resumo por pacote convertido e uma linha por cada ficheiro que moveu, deixou de fora ou não conseguiu levar, e cada chave que esta versão já não lê continua a ser nomeada pelo analisador que a encontra. A conversão é um melhor esforço, não um pacote acabado: lê essas linhas e termina à mão o que elas nomeiam, começando por qualquer linha de comando que transformou num comentário e qualquer textura para a qual não encontrou nome. Faz essas correções na raiz do pacote ou num zip à parte, nunca na pasta `versions/` que a conversão escreveu: outra versão do RDPL escreve essa pasta de novo.

---

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](01-getting-started.md) · [Seguinte →](03-blocks-and-items-1.md)
