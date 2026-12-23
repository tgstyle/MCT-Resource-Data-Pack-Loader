[Índice](../../HOWTO.md#português-portugal) · [← Anterior](01-getting-started.md) · [Seguinte →](03-blocks-and-items-1.md)

# Como funcionam os pacotes

## Como funcionam as definições

*como funcionam os pacotes*

As pastas de um pacote fazem duas coisas: algumas descrevem coisas novas e as restantes substituem ficheiros que o jogo ou um mod já tem, o que é tratado em [O que podes substituir](#o-que-podes-substituir). No primeiro caso, o caminho é a identidade: um ficheiro em `assets/mypack/blocks/ruby_ore.json` regista um bloco chamado `mypack:ruby_ore`.

O registo acontece com a prioridade mais baixa que o Forge oferece, por isso, se um mod verdadeiro registar o mesmo nome, ganha o mod e o teu ficheiro é ignorado. Nada aqui pode substituir um mod.

Quando dois pacotes definem o mesmo id, vence o último pacote na ordem de carregamento, e o log indica qual foi substituído. Os nomes de equipas e de objetivos de pontuação são a exceção: mantém-se o primeiro e o log regista o posterior como erro.

**Onde fica o limite.** Tudo o que precise de uma entidade de bloco, de uma GUI, de um inventário ou de lógica própria por tick precisa de um mod a sério. Tudo o que fique aquém disso é permitido.

### O teu namespace é o teu mod

*como funcionam as definições*

O namespace que escolhes é, para todos os efeitos práticos, um id de mod. Nada é carregado como mod e nunca aparece na lista de mods, mas tudo o que lê um id de mod lê o teu:

- Os nomes de registo são `mypack:ruby_ore`, exatamente como os de um mod, e ficam escritos em todos os mundos guardados que os contêm.
- As listas de permissão de minérios, biomas, geradores e receitas nos `settings` de um [modelo de mundo](06-the-world-1.md#modelos-de-mundo) correspondem a ele, por isso `"oreWhitelist": ["mypack"]` mantém o teu minério e os blocos de todos os outros.
- O `/rdpl which`, o `/rdplserver oregen` e os relatórios agrupam todos por ele.
- O JEI, o dicionário de minérios e as consultas de outros mods veem-no da mesma maneira.

Por isso escolhe um nome no início e nunca o mudes. Renomear um namespace deixa órfão tudo o que já foi colocado num mundo, tal como um mod que muda de id, e é para reparar isso que existe o `registry_remap`.

Isto funciona nos dois sentidos: `requires` aceita um namespace de pacote tão bem como o id de um mod instalado, por isso um pacote pode depender de outro e ser ignorado quando este não está instalado.

**Um mod em falta pára o jogo, tal como acontece com a dependência de um mod.** Cada id de mod nomeado por um `requires` em qualquer parte dos teus pacotes é entregue ao Forge como dependência deste mod, antes de qualquer coisa carregar. Se algum não estiver instalado, aparece o ecrã normal de Mods em Falta a indicar o que é necessário, num cliente ou num servidor dedicado, e entretanto nada é gerado nem registado.

Um *pacote* em falta é diferente. Os namespaces de pacotes não são mods, por isso nunca chegam a essa verificação: a definição é ignorada, é escrita uma linha em `logs/rdpl.log` com o que faltava e o jogo continua. Se um bloco que esperavas não está no separador criativo, essa linha do registo é o primeiro sítio onde olhar.

`requires` aceita apenas ids simples. Não há sintaxe de intervalo de versões, por isso pode dizer que um mod tem de estar presente, mas não qual a versão.

Os dois ids do próprio mod, `resourcedatapackloader` e `resourcedatapackloader_mixin`, são reservados. Definir conteúdo sob eles é ignorado e registado, porque reivindicaria a propriedade de coisas que este mod regista. Substituir os recursos do próprio mod continua a ser permitido; só registar conteúdo ali não é.

Todas as tabelas abaixo seguem as convenções de [Ler as tabelas](01-getting-started.md#ler-as-tabelas).

A maioria das definições aceita também `requires`, uma lista de ids de mods ou namespaces de pacotes que têm de estar presentes, sem o que o ficheiro é ignorado.

### Opções de pacotes

*como funcionam as definições*

Um pacote pode ter uma pasta `config` ao lado de `assets`, com ficheiros JSON de opções verdadeiro/falso e as respetivas predefinições:

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

Um ficheiro com `"hide": true` ao nível superior mantém as opções desse pacote fora do ecrã de opções e do ficheiro gerado, enquanto as opções continuam a condicionar o conteúdo com as suas predefinições. Duas situações pedem isto: conteúdo que ainda não está pronto para publicar e pacotes-modelo, onde as opções são mecanismo que mantém as definições unidas e não uma escolha que alguém deva fazer. Remove a chave para os publicar. O mesmo funciona por opção: `"hide": true` dentro do objeto de uma opção oculta apenas essa, de modo que um pacote concluído pode ter um interruptor para conteúdo inacabado, ou uma barreira de modelo, sem que nenhum deles apareça:

    { "enablePackB": { "default": false, "hide": true } }

Como uma opção oculta não pode ser alterada, uma oculta com a predefinição true fica efetivamente forçada a `true`, para conteúdo que tem de continuar ligado através do mecanismo de opções mas não é uma escolha.

Uma opção também pode ser um objeto com uma descrição, mostrada por baixo do seu nome no ecrã de opções:

    { "enableTestingContent": { "default": true, "description": "Regista os blocos e itens de teste" } }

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

| Chave                      | Obrigatório | Valor                  | Predefinição                 | O que faz                                                                                                                                                                                                                                 |
| -------------------------- | ----------- | ---------------------- | ---------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| um nome de opção           | sim         | booleano, ou um objeto |                              | `true`: a opção começa como `true` e o seu conteúdo entra desde o início. `false`: começa como `false` e o seu conteúdo fica de fora até o utilizador a alterar. Um objeto contém as três chaves abaixo                                   |
| `hide` ao nível superior   | não         | booleano               | `false`                      | `true`: mantém as opções deste pacote fora do ecrã de opções e do ficheiro gerado, enquanto continuam a condicionar o conteúdo com as suas predefinições. `false`: as opções aparecem no ecrã de opções e são escritas no ficheiro gerado |
| `default`                  | sim         | booleano               |                              | O valor da opção até o utilizador o alterar. Um objeto sem um `default` booleano é ignorado, com um aviso                                                                                                                                 |
| `hide` dentro de uma opção | não         | booleano               | `false`                      | `true`: oculta essa opção, que assim não pode ser alterada e fica na sua predefinição. `false`: mostra-a no ecrã de opções, onde pode ser alterada                                                                                        |
| `description`              | não         | texto                  | nenhum                       | Mostrada por baixo do nome da opção no ecrã de opções                                                                                                                                                                                     |
| `stages` ao nível superior | não         | objeto                 | `{"provider": "gamestages"}` | Não é uma opção: define onde ficam as fases. `provider` é `gamestages` ou `tags`; ver o parágrafo abaixo                                                                                                                                  |

O objeto `stages` ao nível superior não é lido como opção. Define o que são as fases em que `hasStage`, `addStage`, `removeStage` e as condições de fase atuam. `gamestages`, a predefinição, faz delas fases do GameStages quando este está instalado, para que os comandos do próprio GameStages e as verificações de fase de outros mods também as vejam. `tags`, ou um jogo sem GameStages, faz delas tags no jogador. Decide o primeiro pacote que define `provider`; um pacote posterior que indique outro é registado e ignorado, tal como um valor desconhecido. O pacote-raiz não é lido para este efeito.

No arranque, os ficheiros de opções do pacote tornam-se um único ficheiro de config verdadeiro, que pertence ao utilizador e tem o nome do pacote, `rdploader/config/PackA.json`, criado com as predefinições do pacote e fundido nas atualizações do pacote, de modo que as novas opções chegam sem tocar no que o utilizador já definiu. As alterações aplicam-se no próximo arranque do jogo, exceto numa opção que só uma [passagem de idioma](04-crafting-loot-and-trade.md#passagens-de-idioma) lê, que se aplica assim que carregas em Concluído. As opções pertencem apenas a pacotes com nome, isto é, zips, uma vez que o ficheiro gerado tem o nome do pacote; os ficheiros soltos em `rdploader/assets` não têm nome de pacote e não têm opções, por isso comprime o conteúdo solto num pacote com nome se precisar de um interruptor.

Se um destes ficheiros não for JSON válido, é reescrito com as predefinições do pacote e o ficheiro antigo fica ao lado como `<pack>.json.bak`, e o log di-lo. O ficheiro de configuração do próprio mod também é copiado como cópia de segurança antes de as chaves que o mod já não tem serem removidas dele: a primeira cópia termina em `.bak`, e as seguintes levam no nome a data e a hora, para que a primeira não seja substituída.

A lista `requires` de qualquer definição pode então nomear uma opção com uma entrada `config:`: `"requires": ["config:enableTestingContent"]` regista esse conteúdo apenas enquanto a opção for true, exatamente como um mod em falta o ignoraria. Um nome simples verifica o ficheiro de todos os pacotes e todos os pacotes que o definem têm de estar de acordo; `"config:PackA:enableTestingContent"` nomeia um só pacote. Uma opção que nenhum pacote define conta como false e é avisada uma só vez.

Uma entrada `file:` condiciona a existência de um ficheiro ou pasta na pasta do jogo, para ligar conteúdo a algo fora dos pacotes do próprio RDPL, como o pacote de recursos de outro mod: `"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` regista o conteúdo apenas enquanto esse ficheiro exato estiver instalado. O caminho é relativo à pasta do jogo, escrito sempre com barras normais, e não pode conter `..`.

Uma entrada `class:` condiciona a presença de uma classe Java, pelo nome completo: `"requires": ["ic2", "class:ic2.core.recipe.MachineRecipeHelper"]` regista o conteúdo apenas enquanto essa classe for encontrada. Serve para distinguir dois mods que partilham o mesmo id de mod, como o IC2 e o IC2 Classic, por uma classe que só um deles tem. A classe é procurada sem ser executada, e a resposta fica guardada durante a sessão.

### Herdar definições

*como funcionam as definições*

Uma definição de bloco ou de item pode partir de outra do mesmo tipo com `"inherits"`, indicando o nome de registo de qualquer variante, e depois substituir o que difere:

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "meta": 0, "hardness": 4.0 } } }

O filho copia todos os valores do ficheiro do pai e da variante indicada, a ordem dos ficheiros nunca importa, as cadeias resolvem-se começando pelo pai, e um ciclo ou um pai em falta é registado e deixa o filho como foi escrito. Os campos que o filho escreve substituem o valor herdado; as propriedades de variante aninhadas substituem-se uma a uma, mas listas como `requires` substituem-se por inteiro, por isso escreve a lista completa que pretendes. Os blocos herdam apenas de blocos e os itens apenas de itens.

Os ficheiros de dimensão e de bioma herdam da mesma forma, mas por ficheiro e não por variante. `"inherits"` nomeia outro ficheiro do mesmo tipo, como `namespace:caminho` ou apenas o caminho no mesmo namespace, e o filho começa de uma cópia dele:

    { "inherits": "mypack:ruby_overworld",
      "id": 13,
      "sky": { "fogColor": "112233" } }

As chaves que o filho escreve substituem o valor herdado, exceto que um objeto de nível superior como `terrain`, `biomes`, `sky` ou `placement` é fundido um nível abaixo: as chaves do filho vencem e as outras do pai ficam. Tudo o que está dentro dessas chaves, e cada lista, é substituído por inteiro. `id` e `suffix` nunca são herdados, por isso um filho de dimensão continua a precisar do seu próprio `id`. `requires` é herdado como qualquer lista, pelo que se escreve `"requires": []` para o esvaziar. As cadeias resolvem-se a partir do pai, a ordem dos ficheiros nunca importa, e um ciclo ou um pai em falta fica registado em `rdpl.log` e deixa o filho como foi escrito. Quando dois packs têm o mesmo nome de ficheiro, o pack que o vence fornece o pai. Um bioma que parte de um bioma do vanilla usa `baseBiome`; `inherits` nomeia apenas ficheiros de bioma do RDPL.

### Modelos de blocos e itens

*como funcionam as definições*

Um pai pode ser um modelo puro que nunca entra no jogo, já que a herança lê os próprios ficheiros de definição e não o que foi registado. Condiciona o modelo a uma opção oculta que está forçada a `false`, e ele não regista nada enquanto os seus valores continuam herdáveis:

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`assets/jacksmod/blocks/ore_template.json`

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
    "ore_template": { "meta": 0, "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`assets/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "meta": 0, "hardness": 4.0 }
  }
}
```

O modelo nunca é registado, enquanto `jacks_ore` é registado com o material, o som, a ferramenta, o separador, os itens de experiência largados e a resistência do modelo, substituindo apenas a dureza. O filho tem de escrever o seu próprio `requires`, aqui limpo para uma lista vazia, porque de outro modo herdaria o do pai e desapareceria com ele. Um pai de dimensão ou de bioma pode ser um modelo da mesma forma, bloqueado pela mesma opção forçada a `false`; uma dimensão modelo continua a precisar de um `id`, por isso dá-lhe um que nenhuma dimensão use.

## O que podes substituir

*como funcionam os pacotes*

- **Tudo o que está na pasta de recursos de um mod**, texturas, modelos, blockstates, ficheiros de idioma, sons, tipos de letra, textos de splash, livros-guia, manuais
- **Progressos e tabelas de saque**, do lado do servidor, pelo que funcionam também em servidores dedicados
- **Receitas**, substitui a receita de um mod ou adiciona a tua
- **Modelos de estrutura**, os ficheiros `.nbt` que os mods usam para edifícios gerados, em `<namespace>/structures/`
- **Funções**, os ficheiros `.mcfunction` em `<namespace>/functions/`
- **Renomeações de registo**, mantêm os mundos antigos a funcionar quando um mod renomeia um bloco ou item
- **Remoção de receitas**, elimina uma receita de fabrico por nome, namespace ou resultado
- **Trocas de receitas**, troca um item por outro em cada receita de fabrico e de cozedura que o use, ver [Trocas de receitas](04-crafting-loot-and-trade.md#trocas-de-receitas)
- **Blocos e itens desativados**, retira qualquer bloco ou item de jogo, ver [Blocos e itens desativados](04-crafting-loot-and-trade.md#blocos-e-itens-desativados)
- **Injeções de saque**, acrescentam um grupo a uma tabela de saque em vez de substituir tudo; um ficheiro pode trazer `requires`, uma lista de ids de mods, namespaces de pacotes ou opções `config:` que tenham de estar presentes, e é ignorado caso contrário
- **Remoções de saque**, retira uma entrada ou um item de uma tabela de saque, ou esvazia-a, sem substituir a tabela
- **Saque de jogadores**, lança uma tabela de saque quando um jogador morre, além do que transportava ou em vez disso
- **Itens vinculados à alma**, mantêm os itens marcados após a morte e o renascimento
- **Itens largados por blocos**, acrescentam ou substituem o que qualquer bloco larga quando um jogador o parte
- **Alimentos de reprodução**, acrescentam alimentos com que um animal se reproduz e, em alguns animais, os que ele segue, ver [Alimentos de reprodução](04-crafting-loot-and-trade.md#alimentos-de-reprodução)
- **Propriedades de blocos, itens e poções existentes**, dureza, luz, tamanhos de pilha, comida em qualquer item, os efeitos de uma poção, ver [Substituições de propriedades](03-blocks-and-items-2.md#substituições-de-propriedades)
- **Mobs existentes**, atributos, tarefas, sons, marcas e spawns de um mob que o jogo ou um mod já tem, ver [Alterar um mob existente](05-creatures-and-hazards-1.md#alterar-um-mob-existente)
- **Nomes do dicionário de minérios, receitas de fornalha, tempos de queima de combustível, separadores criativos e eventos de som**

Cada uma destas pastas tem também um interruptor na config, para que um modpack possa pôr uma como `false` sem tocar nos pacotes:

| Opção              | Categoria  | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------------ | ---------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `load`             | `content`  | `true`       | `true`: regista os blocos e itens de `blocks/*.json` e `items/*.json`. `false`: não são registados, e os mundos que os contêm ficam com blocos em falta, e requer um reinício                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `oreDictionary`    | `content`  | `true`       | `true`: aplica `oredict/*.json`. `false`: esses ficheiros não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `removals`         | `recipes`  | `true`       | `true`: aplica `recipe_removals/*.json`. `false`: esses ficheiros não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `swaps`            | `recipes`  | `true`       | `true`: aplica `recipe_swaps/*.json` e `craft_rules/*.json`. `false`: esses ficheiros não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `disableOverrides` | `recipes`  | `false`      | `true`: este mod não substitui nem adiciona receitas. Só é preciso se outro coremod entrar em conflito no carregamento de receitas. `false`: substitui e adiciona receitas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `lootInjections`   | `data`     | `true`       | `true`: aplica `loot_injections/*.json`. `false`: esses ficheiros não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `lootRemovals`     | `data`     | `true`       | `true`: aplica `loot_removals/*.json`. `false`: esses ficheiros não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `enchanting`       | `data`     | `true`       | `true`: aplica `enchanting/*.json`. `false`: esses ficheiros não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `breeding`         | `data`     | `true`       | `true`: aplica `breeding/*.json`. `false`: esses ficheiros não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `affixes`          | `data`     | `true`       | `true`: aplica `affixes/*.json` e `gems/*.json`. `false`: esses ficheiros não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `blockDrops`       | `data`     | `true`       | `true`: aplica `block_drops/*.json`. `false`: esses ficheiros não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `mobDrops`         | `data`     | `true`       | `true`: aplica `mob_drops/*.json`. `false`: esses ficheiros não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `registryRemaps`   | `data`     | `true`       | `true`: aplica os ficheiros `registry_remap`, para que os mundos guardados antes de uma renomeação mantenham os seus blocos e itens em vez de os perderem. `false`: esses ficheiros não são aplicados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `foldersOff`       | `content`  | vazio        | Nomes de pastas, um por linha, cujos ficheiros não são lidos: `blastplaster`, `burn_conversions`, `carries`, `caveregions`, `citymaps`, `columns`, `command_guards`, `commands`, `dice`, `diets`, `dispenser_behaviors`, `dungeons`, `dungeonthemes`, `explosion_conversions`, `exposures`, `flower_spreads`, `for_each`, `gamerules`, `games`, `grass_seeds`, `harvests`, `hearts`, `hurt_rules`, `infusion_types`, `item_in_fluid`, `leaf_decay`, `machine_recipes`, `orders`, `packlist`, `paired_doors`, `pathintersects`, `piston_conversions`, `portalframes`, `raids`, `ranks`, `recipe_bridges`, `recipe_locks`, `schedules`, `scoring`, `scripts`, `sleeping`, `spawn_locks`, `spawn_swaps`, `starting_items`, `structuremaps`, `tabs`, `teams`, `tinker_materials`, `tree_growth`, `veins` e `zones`. São as pastas sem interruptor próprio. Um nome que não esteja nesta lista é registado no log e não faz nada. Vazio lê todas as pastas; cada pasta listada que um pacote preencha é registada no log |
| `load`             | `worldgen` | `true`       | `true`: gera os filões de minério de `worldgen/*.json` em chunks novos. Os chunks existentes não são alterados. `false`: não são gerados filões                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |

O RDPL serve para substituir uma ou duas receitas, e as receitas do teu próprio conteúdo devem ser adicionadas no pacote ao lado. Para um controlo total das receitas num modpack, o CraftTweaker e o GroovyScript são melhores opções, e um ficheiro aqui continua a substituir o original por completo, por isso, para alterar um ingrediente ou retirar uma entrada de saque, usa essas ferramentas.

## Pacotes do lado do servidor

*como funcionam os pacotes*

Um pacote pode viver só no servidor, com jogadores em clientes vanilla puros, sob uma única restrição: **nada nele pode registar coisa alguma**. Os dois ids de mod aceitam qualquer remoto; é o pacote que decide. Um cliente vanilla joga com os registos com que veio, por isso um pacote que lhes acrescente algo tem de estar nos dois lados.

| Basta o servidor                                                                                                                                                                                       | Precisa do pacote também no cliente                                                                                                           |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldgen`, `worldtemplates`, `gamerules`, `structures`, `caveregions`                                                                                                                                 | `blocks`, `items`, `fluids`, `materials`                                                                                                      |
| `for_each` (os seus geradores só de assets também precisam do cliente), `villages`, `pathintersects`, `structuremaps`, `citymaps`                                                                      | `potions`, `potion_types`, `enchantments`, `sounds`, `tabs`, `tooltips` (linhas de dica de itens e encantamentos, nomes de afixos e encaixes) |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `breeding`, `brewing`, `oredict`, `disabled`, `spawn_swaps`, `soulbound`                                              | `biomes`, `dimensions` que acrescentam uma dimensão nova, `portalframes`                                                                      |
| `loot_tables`, `loot_injections`, `loot_removals`, `block_drops`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `player_loot`, `advancements`, `functions`, `veins`, `weights`, `item_locks` | `villagers`                                                                                                                                   |
| `gates`, `cards`, `registry_remap`, `exposures`, `hardness`, `trades` (para profissões que o cliente conhece: as do vanilla ou as de um mod de ambos os lados)                                         | `entities`, `celestial`, `overrides`, `worldintro`, `texts` (a introdução nunca é exibida a um cliente vanilla)                               |
| `teams`, `scoring`, `ranks`, `starting_items`, `grass_seeds`, `dispenser_behaviors`, `piston_conversions`, `item_in_fluid`, `burn_conversions`, `explosion_conversions`                                | `models`, `blockstates`, `textures`, `lang` (pastas do cliente; sem cliente, deixa-as de fora)                                                |
| toda a camada de controlo, as definições e a pré-geração                                                                                                                                               |                                                                                                                                               |

A coluna da direita é um limite rígido: um cliente vanilla enviado para uma dimensão desconhecida é desligado, e não é possível descrever-lhe blocos desconhecidos. A coluna da esquerda funciona porque tudo o que lá está ou corre inteiramente do lado do servidor ou chega ao cliente através de pacotes que o vanilla já entende (ranhura de resultado de fabrico preenchida pelo servidor, pacotes de progressos normais, recusas de passagem em mensagens de estado e uma retenção de pré-geração feita de pacotes vanilla de modo de jogo, título e teletransporte).

Ficam no servidor e só o cliente do próprio mod os desenha: o `background` de uma barra de chefe, `heartColors` num ficheiro de corações, `tooExpensive` num ficheiro de bigorna, `enchantCosts` e `lapisCosts` num ficheiro de encantamento, os nomes de afixos e de encaixes de gemas, e a dica de vinculado à alma. O mesmo acontece com `hideOnly` num ficheiro `disabled`, o `tooltip` de um bloqueio de receita, o `hideInViewer`, o `hide` e o `tooltip` de uma regra de fabrico, o `rarity` de uma substituição e as chaves de céu de um ficheiro de dimensão. Com `vanillaClients` a `true`, cada um destes valores que um pacote define é indicado no registo, e o resto do ficheiro continua a aplicar-se. A dica de vinculado à alma não é indicada no registo, já que todos os ficheiros soulbound têm uma.

Os ficheiros de dimensão também são lidos. Um cujo `id` seja uma [dimensão existente](06-the-world-1.md#dimensões-existentes) aplica as suas chaves do servidor, como `keepLoaded`, `physics`, `weather`, `darkDamage`, `skyEvents`, `gameRules`, `environments` e `seasons`. Um ficheiro que acrescentasse um novo id de dimensão não é registado, e um corpo de Galacticraft é ignorado, cada um com um aviso no log.

`worldtemplates` funciona do lado do servidor, com uma exceção: **`rubicWorld` não pode ser usado com `vanillaClients`**. Um mundo rubic é feito de cubos, e não é possível enviá-los a um cliente sem o mod, que seria recusado no início de sessão ou não veria nada. Com ambos definidos, os mundos novos são criados normais em vez de rubic e o registo diz porquê, em vez de deixar um servidor que recusa todos os jogadores. Pôr `vanillaClients` a `true` num mundo que *já* foi criado como mundo rubic é o único caso que pára o jogo por completo: carregar essa gravação como um mundo normal arruiná-la-ia, por isso é deixada intacta para decidires.

Configuração:

1. Ativa `vanillaClients` na config (categoria `content`, requer um reinício). Impõe a coluna da direita: essas pastas são ignoradas no carregamento e cada ficheiro ignorado é nomeado no registo, de modo que um ficheiro de bloco esquecido se torna uma linha de registo em vez de uma ligação recusada.
2. Mantém as definições fora das pastas da direita de qualquer forma; os ficheiros ignorados são peso morto. Quando o pacote referencia itens (o `hold` de uma passagem, `killedDrops`, resultados de receitas, trocas), nomeia apenas itens fornecidos pelo vanilla ou pelos outros mods do servidor presentes nos dois lados.
3. Deixa as variantes de entidades de fora. Cada uma é registada como uma entidade própria, que um cliente vanilla não tem forma de fazer aparecer, por isso `vanillaClients` ignora-as como ignora os blocos e nomeia-as no registo; o `standIn` de um lado ou um spawn que nomeie uma fica então sem nada para criar.
4. Instala no servidor como habitualmente. Nada vai para as máquinas dos jogadores; o `/rdpl` não existirá para eles, por isso usam as formas `/rdplserver`: `/rdplserver team join`, `/rdplserver round start`, `round reset`, `round vote yes`. `opens.leaderSays` e `reset.voteSays` nomeiam o `/rdpl` por predefinição, por isso redige-os com `/rdplserver` num pacote servido a clientes vanilla.
5. Testa com uma entrada limpa de um cliente vanilla da mesma versão. As falhas são ruidosas: a ligação é recusada à porta, não fica silenciosamente avariada mais tarde.
6. Limitações aceites:
   - As receitas adicionadas pelo servidor fabricam, mas não aparecem no livro de receitas.
   - A introdução do mundo não é mostrada. Também não se espera por um cliente vanilla: é recebido logo, libertado de uma retenção de pré-geração com todos os outros e nunca atrasa o `/rdpl round start`.
   - Tudo o que este mod mostra como carta, como resultados, o aviso de liderança ou as linhas de `saysCard`, chega como linhas de chat, e as notas a meio do ecrã, como as do lobby, chegam como títulos.
   - A conversa de um aldeão chega como linhas de chat, com cada resposta numa linha numerada onde se clica, que executa `/rdplserver talk <number>`.
   - Um grupo de dureza define quanto tempo o servidor demora a partir um bloco, mas a animação de fissuras do cliente decorre ao ritmo habitual do bloco. Uma substituição de um número que o cliente também lê, como o tamanho da pilha, a durabilidade, a dureza ou a luz, continua a mostrar ali o valor antigo.
   - A mineração em `adventure` de um grupo de dureza não funciona: um cliente vanilla em modo aventura nunca começa a escavar, a menos que o item na mão nomeie o bloco na sua própria etiqueta `CanDestroy`.
   - Um bloco ou item desativado continua a aparecer nos separadores criativos de um cliente vanilla, que o próprio cliente constrói; tudo o resto sobre a desativação funciona a partir do servidor.

## Renomeações de registo

*como funcionam os pacotes*

`<namespace>/registry_remap/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Quando um mod renomeia um dos seus blocos ou itens, os mundos guardados antes da renomeação perdem-nos. Coloca aqui um ficheiro para mapear o nome antigo para o novo:

```json
{
  "registry": "minecraft:items",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| Chave      | Obrigatório | Valor           | Predefinição | O que faz                                                                                     |
| ---------- | ----------- | --------------- | ------------ | --------------------------------------------------------------------------------------------- |
| `registry` | sim         | nome de registo |              | O registo a que as entradas pertencem, normalmente `minecraft:items` ou `minecraft:blocks`    |
| `mapping`  | sim         | objeto          |              | Nomes antigos para novos, um par `"oldmod:old_name": "newmod:new_name"` por entrada renomeada |

As renomeações encadeiam-se, por isso mapear A para B e depois B para C envia A diretamente para C. Um nome de item que um pacote escreve e que já não está registado segue também as renomeações de `minecraft:items`.

## API de mods

*como funcionam os pacotes*

Um mod pode incluir conteúdo RDPL no seu próprio jar, sem precisar de um pacote separado. Coloca uma pasta chamada `rdploader` na raiz do jar e organiza-a exatamente como um pacote:

```
thatmod.jar
  mcmod.info
  rdploader/assets/thatmod/blocks/ruby_ore.json
```

O que um mod inclui é um valor predefinido, não uma substituição. Carrega abaixo de todos os pacotes da pasta de pacotes, por isso tudo o que o autor de um pacote escrever ganha, e um mod só pode fornecer ficheiros sob um namespace que declare no seu próprio `mcmod.info`, que é uma simples lista de mods ou um objeto com uma lista `modList`, cada entrada com um `modid`. Os ficheiros sob qualquer outro namespace são ignorados com um aviso, tal como uma pasta `rdploader` aninhada dentro de um namespace, de modo que um mod não consegue redefinir discretamente o conteúdo de outro mod ou de um autor de pacotes.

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
| `enabled`  | `true` ou `false` | `true`       | `true`: O conteúdo desse mod é usado. `false`: Fica com o valor `false`, tal como `.disabled` desliga um pacote                                                                         |
| `priority` | `-1` ou um número | `-1`         | `-1` mantém o mod por baixo de todos os pacotes; qualquer outro número coloca-o na ordem de [prioridade](01-getting-started.md#organizar-pacotes) normal, ao lado dos pacotes numerados |

Um pacote de mod nunca entra no nível de substituição dos pacotes de recursos, seja qual for o valor de `overrideResourcePacks`, uma vez que só um autor de pacote o pode pedir com a letra `O`. O registo assinala os pacotes de mods e lista os pacotes do mais baixo para o mais alto, para que nada carregue sem ser visto.

## Pacotes escritos para 1.20.1, 1.21.1 e 26.x

*como funcionam os pacotes*

Um pacote feito para a linha 1.20.1, 1.21.1 ou 26.x deste mod também carrega aqui. O carregador reconhece-o por um formato de `pack.mcmeta` superior a 3, por uma pasta `data/` ao lado de `assets/`, ou por ficheiros de idioma `.json` e `textures/block/` sem equivalente na 1.12.2, e converte-o para trás da mesma forma, seja qual for a linha para a qual foi escrito. Um zip é convertido uma só vez, dentro de si próprio: todos os ficheiros que a 1.12.2 lê de forma diferente são escritos na pasta `versions/1.12.2/` do zip, e os ficheiros modernos na raiz mantêm-se como estavam, de modo que o mesmo zip continua a carregar na 1.20.1, 1.21.1 e 26.x, como descreve [um zip para todas as versões](01-getting-started.md#organizar-pacotes). A conversão marca a pasta que escreve com um ficheiro `port.stamp` com a versão do RDPL. Um zip que já tenha uma pasta `versions/1.12.2/` é lido através dela; quando o seu `port.stamp` nomeia outra versão do RDPL, a conversão escreve a pasta de novo, substituindo todos os ficheiros nela e nomeando cada um no registo, e uma pasta sem `port.stamp`, como uma que o autor do pacote tenha escrito, nunca é convertida outra vez. Dos ficheiros da raiz, só continuam a ser lidos aqueles que a conversão deixa passar inalterados, como os sons e as texturas fora de `textures/block/` e `textures/item/`. O zip é escrito primeiro num ficheiro temporário e só substitui o original quando está completo. Os ficheiros soltos em `rdploader/assets` e `rdploader/data` não são reescritos; são lidos através da mesma conversão sempre que a pasta é analisada. Os ficheiros de idioma, de modelos, de estados de bloco e de mapas de pixels que um gerador cria para esse pacote são convertidos como os próprios ficheiros do pacote; o restante JSON gerado é escrito como ficheiros 1.12.2.

Um ficheiro de bloco moderno regressa com um `meta` para cada variante, pela ordem em que as variantes estão escritas, e as suas tags como nomes do dicionário de minérios. Os blocos de parte de uma planta alta são portados como a base: cada um recebe o seu blockstate e os seus modelos da mesma maneira.

```json
{
  "type": "ore",
  "creativeTab": "rdpltest",
  "variants": {
    "cluster": { "meta": 0, "hardness": 3.0 },
    "worm": { "meta": 1, "hardness": 3.0, "oreDict": ["oreTestium"] }
  }
}
```

| Ficheiro moderno                                                             | Ficheiro 1.12.2                                                                               |
| ---------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------- |
| `data/<ns>/<folder>/` para todas as pastas de definições                     | `assets/<ns>/<folder>/`                                                                       |
| `recipe/`, `loot_table/`, `advancement/`, `function/`, `structure/` (1.21.1) | `recipes/`, `loot_tables/`, `advancements/`, `functions/`, `structures/`                      |
| `data/*/tags/items/` (1.21.1: `tags/item/`)                                  | `assets/<ns>/oredict/converted_tags.json`                                                     |
| `data/minecraft/tags/functions/tick.json`                                    | `assets/<ns>/gamerules/converted_tick.json`, o `gameLoopFunction` da Superfície               |
| receitas `minecraft:smelting`                                                | `assets/<ns>/furnace/converted_smelting.json`                                                 |
| `assets/<ns>/lang/<lang>.json`                                               | `assets/<ns>/lang/<lang>.lang`                                                                |
| `assets/<ns>/langgates/<name>/<lang>.json`                                   | `assets/<ns>/langgates/<name>/<lang>.lang`, e o `gate.json` fica como está                    |
| `textures/block/`, `textures/item/`                                          | `textures/blocks/`, `textures/items/`                                                         |
| `models/item/<variant>.json`                                                 | `models/item/<file>/<variant>.json`                                                           |
| sem blockstate (gerado na linha moderna)                                     | um blockstate do Forge gerado por ficheiro de bloco, com os modelos de que o seu tipo precisa |

- Todos os ids vanilla modernos são convertidos para trás através de uma tabela de achatamento incluída no jar, construída a partir dos próprios data fixers do jogo, de modo que saem como o bloco ou item da 1.12.2 com os seus metadados: `minecraft:red_wool` passa a `minecraft:wool:14`, `minecraft:oak_log` com `axis=x` passa a `minecraft:log:4`. Onde uma chave guarda um bloco e um meta em separado, como `block` no worldgen e `modelBlock`, o meta vai para `meta` ou `modelMeta`; um `soil` mantém o bloco completo. Os ids do próprio pacote resolvem-se através dos seus próprios ficheiros: `mypack:worm` passa a `mypack:test_ore:1`. Os nomes de entidades, biomas, tabelas de saque, sons, partículas e atributos são convertidos para trás da mesma forma, e uma dimensão com nome passa a número: as do próprio pacote usam o seu `id` ou, sem ele, um número estável a partir de 1000 que o registo nomeia.
- Um nome só é trazido de volta sob uma chave que o conversor sabe conter um bloco, um item ou uma entidade: entre elas `item`, `output`, `repairWith`, `pullItem`, `digItem`, `keep`, `foods`, `worn`, `inputs` e `match` para itens, `block`, `fillBlock`, `spreadsOnto` e `ignitedByFluid` para blocos, e `entity`, `catchers` e `victim` para entidades. Um nome vanilla sob qualquer outra chave fica como está escrito, e o registo diz a chave sempre que a 1.12.2 chama esse nome de outra coisa.
- As tags tornam-se nomes do dicionário de minérios através do inverso do mapeamento de convenções: `forge:gems/testium` e `c:gems/testium` passam a `gemTestium`, `minecraft:logs` passa a `logWood`. A `tag` de um ingrediente de receita passa a um ingrediente `forge:ore_dict` e a receita a `forge:ore_shaped` ou `forge:ore_shapeless`; a `tag` de um combustível passa a `oreDict`. Cada item de receita recebe um `data`, uma vez que a 1.12.2 recusa um item com subtipos sem ele.
- O `block.mypack.worm` de um ficheiro de idioma passa a `tile.mypack:test_ore.worm.name`, `item.` da mesma forma em `item.`, `itemGroup.mypack.tab` passa a `itemGroup.tab` e `fluid.mypack.x` passa a ambas as chaves de fluido da 1.12.2.
- As tabelas de saque perdem o que a 1.12.2 não consegue ler: a variante de um item passa a `set_data`, os fornecedores de números passam a `min` e `max`, os grupos recebem um `name`, as entradas `alternatives` e `group` são achatadas, e uma função, condição ou tipo de entrada que a 1.12.2 não tem é deixado de fora com uma linha no registo. O `items` de um progresso passa a `item` e `data`, e uma `tag` passa a `forge:ore_dict`.
- As funções são reescritas linha a linha para a sintaxe da 1.12.2: `execute as ... at @s run` passa a `execute <entity> ~ ~ ~`, `execute if block` passa a `detect`, `tag` e `team` passam a `scoreboard players tag` e `scoreboard teams`, `data merge` passa a `blockdata` e `entitydata`, e os seletores trocam `distance`, `scores`, `limit` e `gamemode` por `r`, `score_X_min`, `c` e `m`. O `SpawnData` de um gerador de criaturas perde o seu invólucro `entity`. Uma linha que a conversão não consegue transportar, como `bossbar` ou uma linha de macro, é transformada em comentário e o registo nomeia o ficheiro, a linha e o motivo, para que a função continue a carregar.
- Um `.nbt` de estrutura acima da versão de dados 1343 tem a sua paleta, os seus geradores de criaturas, as suas pilhas de itens e os seus ids de entidades convertidos para trás; um bloco sem equivalente na 1.12.2 é deixado como foi escrito e coloca ar.
- O chão de um mundo plano moderno fica no fundo do mundo, e a 1.12.2 constrói um mundo plano a partir do y 0, por isso a conversão sobe as alturas em 64 (pelo `worldMinHeight` do modelo, quando o nomeia): o `worldSpawn` e o `resetSendsTo` de um modelo plano, as alturas de spawn de uma equipa, o `groundLevel` de uma dimensão plana e todos os y absolutos nas funções quando a Superfície do pacote é plana.
- Deixados de fora, cada um com uma linha no registo: o worldgen vanilla orientado a dados, os tipos de dimensão, os tipos de dano, os encantamentos e outros registos que a 1.12.2 não tem; as tags de blocos, entidades e fluidos; as tags de funções que não sejam `tick`; o corte em pedra, a forja e outros tipos de receita que a 1.12.2 não tem; os componentes de itens; as chaves de estrutura que só os mundos modernos geram; um nome `behavesAs` que não seja `till`, `path`, `bush` e `animals`; `jobSite`, e uma profissão sem `careers` recebe uma com o nome do seu ficheiro.

O registo inclui uma linha de resumo por pacote convertido e uma linha por cada ficheiro que moveu, converteu, deixou de fora ou não conseguiu transportar, e cada chave que a 1.12.2 não lê continua a ser nomeada pelo analisador que a encontra. A conversão é um melhor esforço, não um pacote acabado: lê essas linhas e termina à mão o que elas nomeiam, começando por qualquer blockstate gerado cujas texturas não foram encontradas. Faz essas correções na raiz do pacote ou num zip separado, nunca na pasta `versions/1.12.2/` que a conversão escreveu: outra versão do RDPL escreve essa pasta de novo.

---

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](01-getting-started.md) · [Seguinte →](03-blocks-and-items-1.md)
