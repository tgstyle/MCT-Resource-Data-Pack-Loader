[Índice](../../HOWTO.md#português-portugal) · [← Anterior](03-blocks-and-items-2.md) · [Seguinte →](05-creatures-and-hazards-1.md)

# Fabrico, saque e comércio

## Blocos e itens desativados

*fabrico, saque e comércio*

`<namespace>/disabled/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Retira blocos e itens do jogo sem os desregistar, pelo que os mundos mantêm os seus ids e apagar o ficheiro traz tudo de volta. O conteúdo vanilla, de mods e de pacotes é tratado de igual forma, incluindo os blocos e itens do próprio pacote, e um bloco desativado desativa o seu item tal como um item desativado desativa o seu bloco.

```json
{
  "requires": ["thermalfoundation"],
  "names": ["thermalfoundation:ore", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "dimensions": ["the_nether"],
  "hideOnly": false,
  "untag": ["minecraft:stick"]
}
```

| Chave            | Obrigatório | Valor                                    | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ---------------- | ----------- | ---------------------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | não         | lista de nomes de blocos e itens         | nenhum       | O que é desativado. Os metadados como terceira parte, `"thermalfoundation:material:128"`, desativam apenas esse item, e `:*` todos os metadados. Um nome terminado em `*` corresponde a todos os nomes que começam pelo resto. `"@tab:buildingBlocks"` corresponde a todos os itens desse separador do modo criativo, escrito com o nome do separador como texto sensível a maiúsculas depois de `@tab:`; um nome de separador desconhecido regista um erro no log, com a lista dos nomes conhecidos, e não corresponde a nada                                                                                              |
| `namespaces`     | não         | lista de ids de mods                     | nenhum       | Todos os blocos e itens do mod                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `oreDict`        | não         | lista de nomes do dicionário de minérios | nenhum       | Todos os itens registados sob esse nome, que fica vazio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `hideOnly`       | não         | `true` ou `false`                        | `false`      | Com `true`, o ficheiro esconde o que lista apenas no JEI e no HEI. Esses blocos e itens continuam fabricáveis, colocáveis e utilizáveis                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `untag`          | não         | lista de nomes de blocos e itens         | nenhum       | Retira os itens listados de todos os nomes do dicionário de minérios em simultâneo. Continuam no jogo, ao contrário dos desativados. Os nomes escrevem-se como em `names`                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `hideCategories` | não         | lista de ids de categorias do JEI        | nenhum       | Categorias de receitas do JEI a esconder, pelo id que o JEI dá à categoria, como `minecraft.smelting` para receitas de fornalha. Cada categoria listada desaparece do JEI e do HEI, com as suas receitas. É lida em todos os ficheiros, seja o que for que `hideOnly` diga, e não altera o próprio jogo. Um id que nenhum plugin carregado regista é registado no log como erro, e a categoria continua a ser mostrada como antes. Não faz nada sem o JEI ou o HEI. Um pacote que esconde categorias sem um ficheiro desativado faz isso num [ficheiro de visualizador](10-other-mods.md#ficheiros-de-visualizador-do-jei). |
| `fluids`         | não         | lista de nomes de fluidos                | nenhum       | Cada item que contém um destes fluidos, como um balde cheio, um item de tanque ou um bidão, fica desativado como um item listado, por isso não pode ser usado, colocado nem apanhado, nem o fluido pode ser despejado a partir dele. Os nomes são nomes de fluidos do 1.12.2, como `lava`; um que não seja um fluido registado é assinalado como erro no registo                                                                                                                                                                                                                                                            |
| `dimensions`     | não         | lista de dimensões                       | nenhum       | Limita o que o ficheiro desativa para uso, colocação, recolha e remoção a estas dimensões, por id como `-1` ou por nome como `the_nether`. Receitas, saques e trocas continuam desativados em todo o lado. Um ficheiro sem isto desativa em todo o lado                                                                                                                                                                                                                                                                                                                                                                     |
| `requires`       | não         | lista de ids de mods                     | nenhum       | O ficheiro é ignorado, a menos que todos estejam carregados. As entradas `config:` e `file:` funcionam como em todos os outros sítios                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

Um bloco ou item desativado:

- desaparece de todos os separadores do modo criativo e do separador de pesquisa, e fica oculto no JEI e no HEI
- não tem receita que o produza ou use: desaparece toda a receita de criação que o tem como resultado, e também toda a receita de criação com uma ranhura que só ele pode preencher, tal como toda a receita de fornalha que o funde ou que o tem como resultado. Uma ranhura que também aceita outra coisa mantém a sua receita, e uma ranhura de dicionário de minérios limita-se a perdê-la juntamente com o nome
- é retirado de todos os nomes do dicionário de minérios
- é removido de todos os sorteios de saque, sejam baús, mobs ou pesca, dos itens largados por blocos e das trocas de aldeões, e uma pilha dele largada no chão desaparece
- não pode ser colocado, usado, brandido nem apanhado, e a pilha na mão é apagada quando um jogador tenta
- é apagado onde quer que apareça uma pilha dele: do inventário e do baú do Ender de um jogador ao iniciar sessão e a cada segundo depois, de qualquer contentor quando um jogador o abre, de baús e outros inventários quando o seu chunk carrega, e de um armazém de Ender do pacote ao iniciar sessão e sempre que é aberto ou alcançado por automação. A remoção abrange também o que os mobs e as entidades guardam, verificado à medida que entram no mundo ou o seu chunk carrega: molduras de itens, equipamento de suportes de armadura e de mobs, baús de carrinhos de minas, inventários de cavalos e de aldeões e o armazenamento de entidades do pacote, que também recusa uma pilha desativada vinda de automação
- é removido do mundo onde está colocado: cada bloco seu transforma-se em ar, juntamente com a sua entidade de bloco, à medida que o seu chunk carrega e de novo quando o chunk e os seus vizinhos estão populados, por isso um bloco que a geração do mundo decora também é removido
- nunca é colocado por uma reação de fluidos nem por uma troca `becomes` de dureza: uma reação ou troca que colocaria um bloco desativado não coloca nada, e o registo indica-o no arranque

Para trocar blocos colocados por outra coisa em vez de os remover, dá-lhes uma linha `blockReplacements`, como `thermalfoundation:ore=minecraft:stone`, no modelo de mundo, vê [Substituições](09-control-2.md#substituições). Um bloco que o processo de substituição troque fica entregue a esse processo. As receitas que outro mod mantém dentro das suas próprias máquinas pertencem a esse mod e não são alcançadas. Os ficheiros são lidos uma vez no arranque, e `content.disabled` na config desativa a pasta, o que exige um reinício.

Para esvaziar um nome do dicionário de minérios mantendo os seus itens em jogo, usa antes `"-name": ["*"]` num ficheiro de [dicionário de minérios](03-blocks-and-items-2.md#dicionário-de-minérios).

## Bloqueios de itens

*fabrico, saque e comércio*

`<namespace>/item_locks/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Oculta itens dos separadores do modo criativo, da pesquisa criativa e do JEI de um jogador até ele obter um progresso.

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "recipes": true,
  "tooltip": "Reserved for the miners team"
}
```

| Chave                                                                                                   | Obrigatório | Valor                                    | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                    |
| ------------------------------------------------------------------------------------------------------- | ----------- | ---------------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | não         | `namespace:path`                         | nenhum       | O progresso que um jogador precisa de ter obtido antes de estes itens lhe aparecerem. Um ficheiro sem isto nem uma das chaves de condição abaixo continua bloqueado para todos, tal como um que nomeie um progresso que nenhum pacote define; o registo avisa no arranque do servidor                                                                                        |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como num bloqueio de receita             | nenhum       | A posição que um jogador precisa de ter, verificada como num bloqueio de receita. Com `advancement` definido, o jogador precisa de ambos                                                                                                                                                                                                                                     |
| `data`                                                                                                  | não         | objeto ou lista de objetos               | nenhum       | Verificações de dados sincronizados que o jogador tem de cumprir, escritas como o `data` de um portão de spawn. Todas as verificações têm de se cumprir                                                                                                                                                                                                                      |
| `worn`                                                                                                  | não         | nome de item                             | nenhum       | Um item que o jogador tem de vestir numa ranhura de armadura, ou numa ranhura de Baubles quando Baubles está instalado                                                                                                                                                                                                                                                       |
| `gate`                                                                                                  | não         | id de portão                             | nenhum       | Um [portão](06-the-world-2.md#passagens) que o jogador tem de ter desbloqueado. Um portão que nada define nunca abre                                                                                                                                                                                                                                                         |
| `names`                                                                                                 | não         | lista de nomes de itens                  | nenhum       | O que é bloqueado. Os metadados como terceira parte, `"thermalfoundation:material:128"`, bloqueiam apenas esse item, e `:*` todos os metadados. Um nome terminado em `*` corresponde a todos os nomes que começam pelo resto. `"@tab:buildingBlocks"` corresponde a todos os itens desse separador do modo criativo, como num ficheiro de desativação                        |
| `namespaces`                                                                                            | não         | lista de ids de mods                     | nenhum       | Todos os itens do mod                                                                                                                                                                                                                                                                                                                                                        |
| `oreDict`                                                                                               | não         | lista de nomes do dicionário de minérios | nenhum       | Todos os itens registados sob o nome                                                                                                                                                                                                                                                                                                                                         |
| `fluids`                                                                                                | não         | lista de nomes de fluidos                | nenhum       | Cada item que contém um destes fluidos, como um balde cheio ou um item de tanque. Os nomes são nomes de fluidos do 1.12.2, como `lava`                                                                                                                                                                                                                                       |
| `recipes`                                                                                               | não         | `true` ou `false`                        | `false`      | `true` também impede a criação: uma receita de criação cujo resultado é um destes itens mostra uma ranhura de resultado vazia enquanto o bloqueio está fechado para esse jogador, tal como faz um [bloqueio de receita](#bloqueios-de-receitas). Um jogador que cumpriu o bloqueio cria normalmente                                                                          |
| `tooltip`                                                                                               | não         | texto                                    | nenhum       | Uma linha acrescentada à descrição de um item bloqueado enquanto a condição de `team`, `notTeam`, `anyTeam` ou de pontuação do jogador falha. O cliente vê sempre as equipas, e a pontuação só quando a tabela de pontuações enviou esse objetivo, por isso um bloqueio que espera por `tag`, `dietAtLeast`, `data`, `worn`, `gate` ou um progresso não mostra nenhuma linha |
| `requires`                                                                                              | não         | lista de ids de mods                     | nenhum       | O ficheiro é ignorado, a menos que todos estejam carregados. As entradas `config:` e `file:` funcionam como em todos os outros sítios                                                                                                                                                                                                                                        |

Um item bloqueado fica oculto nos separadores do modo criativo, na pesquisa criativa e no JEI de um jogador até ele obter o progresso e cumprir todas as condições que o ficheiro define. Um ficheiro com condições e sem progresso abre assim que elas se cumprem. Funciona por jogador, e o servidor indica a cada cliente quais os bloqueios abertos para esse jogador. Uma lista aberta do JEI atualiza-se na mudança de ecrã seguinte. Um bloqueio altera apenas o que as listas mostram: a utilização é retida pelos [Bloqueios de receitas](#bloqueios-de-receitas) e por `anvils`, e os [Blocos e itens desativados](#blocos-e-itens-desativados) tiram esse item de jogo para todos. Vários ficheiros acumulam-se, e um item que corresponde a dois ficheiros exige ambos os progressos. Um ficheiro que não seleciona nenhum item é ignorado, e o registo diz isso. `content.itemLocks` na config desativa a pasta. A descrição mostra onde o item está visível, como o inventário de um jogador; um item fechado continua oculto nos separadores criativos, na pesquisa e no JEI.

## Pesos de itens

*fabrico, saque e comércio*

`<namespace>/weights/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros se acumulam. Dá aos itens um peso transportado e um limite de carga, e torna o jogador mais lento por escalões à medida que a carga ultrapassa esse limite. A funcionalidade fica desligada enquanto não houver pesos carregados, e definir `content.weights` como `false` na configuração também a desliga.

```json
{
  "requires": ["thermalfoundation"],
  "unit": "kg",
  "default": 0.5,
  "limit": 120,
  "hardLimit": 1.25,
  "stackBudget": 64,
  "bonuses": [
    { "advancement": "mypack:pack_mule", "add": 40 },
    { "worn": ["mypack:strap_belt", "mypack:pack_frame:*", "#itemBelt"], "add": 25 },
    { "team": "porters", "data": { "name": "quest.stage", "atLeast": 2 }, "add": 10 }
  ],
  "tiers": [
    { "above": 0.75, "speed": -0.10, "color": "FFFF00" },
    { "above": 1.0, "speed": -0.25, "sprint": false, "exhaustion": 0.01, "message": "mypack.weight.heavy",
      "effects": [ { "potion": "minecraft:mining_fatigue", "amplifier": 0 } ] },
    { "above": 1.25, "speed": -0.60, "sprint": false, "jump": false }
  ],
  "containerFactor": 1.0,
  "countContents": "rdpl",
  "wornFactor": 1.0,
  "creative": false,
  "tooltip": true,
  "hud": { "show": "tiers", "inventory": true, "anchor": "hotbar", "x": 0, "y": 0, "actionBar": false },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone:*"], "weight": 1.5 },
    { "oreDict": ["blockIron"], "weight": 8 },
    { "namespaces": ["mypack"], "weight": 1 },
    { "names": ["minecraft:feather"], "weight": 0 }
  ]
}
```

| Chave             | Obrigatório | Valor                        | Predefinição | O que faz                                                                                                                            |
| ----------------- | ----------- | ---------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`        | não         | lista de ids de mods         | nenhum       | O ficheiro é ignorado a menos que todos estejam carregados. As entradas `config:` e `file:` funcionam como em todos os outros sítios |
| `unit`            | não         | texto                        | `""`         | Rótulo dos números, como `kg`. Ganha o último ficheiro a defini-lo                                                                   |
| `default`         | não         | número a partir de 0         | `0`          | Peso de qualquer item que nenhuma entrada nomeie. `0` deixa livres os itens sem nome                                                 |
| `limit`           | não         | número acima de 0            | nenhum       | O limite de carga. Sem ele, os pesos são contados, mas nada é aplicado                                                               |
| `hardLimit`       | não         | número acima de 0            | nenhum       | Um teto rígido como múltiplo de `limit` (`1.1` quer dizer 110 por cento). Acima dele, é recusado o que `hardLimitMode` indicar       |
| `hardLimitMode`   | não         | `pickup`, `take` ou `both`   | `both`       | Que forma de obter itens o teto rígido recusa, ver abaixo                                                                            |
| `stackBudget`     | não         | número acima de 0            | nenhum       | Reduz o tamanho máximo da pilha de cada item com peso para este valor dividido pelo peso do item, ver abaixo                         |
| `stackBudgetMin`  | não         | número inteiro de 1 a 64     | `1`          | O menor tamanho máximo da pilha que `stackBudget` define                                                                             |
| `bonuses`         | não         | lista de entradas de bónus   | nenhum       | Cada uma soma ao limite enquanto a condição se verifica, ver abaixo                                                                  |
| `tiers`           | não         | lista de entradas de escalão | nenhum       | Escalões de sobrecarga, ver abaixo                                                                                                   |
| `containerFactor` | não         | número a partir de 0         | `1.0`        | Parte do conteúdo de um contentor transportado que conta. O peso do próprio contentor conta sempre por inteiro                       |
| `countContents`   | não         | `none`, `rdpl` ou `all`      | `rdpl`       | Que contentores transportados contam o seu conteúdo, ver abaixo                                                                      |
| `wornFactor`      | não         | número a partir de 0         | `1.0`        | Parte dos slots de armadura e Baubles que conta                                                                                      |
| `creative`        | não         | booleano                     | `false`      | Se os jogadores em modo criativo ficam sobrecarregados: `true` ficam, `false` não ficam. Os espectadores nunca                       |
| `tooltip`         | não         | booleano                     | `true`       | Se as descrições dos itens mostram os pesos, ver abaixo: `true` mostram, `false` não mostram                                         |
| `hud`             | não         | objeto                       | ver abaixo   | A barra de peso e a linha do inventário, ver abaixo                                                                                  |
| `items`           | não         | lista de entradas de item    | nenhum       | O peso de cada item ou grupo, ver abaixo                                                                                             |

`items` é uma lista de entradas. Cada uma recebe `weight` (um número a partir de 0, obrigatório; uma entrada sem ele é ignorada e fica uma linha no registo) e pelo menos uma forma de escolher os itens: `names` (as mesmas formas que no resto: `namespace:name`, `namespace:name:meta`, `namespace:name:*` para todos os metadados, e um `*` final para todo o nome que começa pelo restante; um nome de bloco pesa o seu item), `namespaces` (todos os itens do mod) ou `oreDict` (todos os itens registados sob esse nome). Quando mais de uma regra corresponde a um item, ganha a mais específica, por esta ordem: a chave `weight` no ficheiro do item, do bloco ou de um override; uma entrada `names` com metadados; uma entrada `names`; `oreDict`; `namespaces` ou um prefixo `*` final; e `default`.

`bonuses` é uma lista de entradas, cada uma somando `add` ao limite enquanto uma condição se verifica. `add` é um número, obrigatório, e pode ser negativo. `advancement` (`namespace:path`) vale depois de o jogador o ter obtido, e `worn` (uma lista de nomes de itens) vale enquanto um deles estiver vestido numa ranhura de armadura, na mão secundária ou numa ranhura de Baubles, e aceita as mesmas formas que `names` em `items`: `namespace:name:meta`, `namespace:name:*`, um `*` final, e `#oreName` para um nome do dicionário de minérios. Uma entrada que define `advancement` e `worn` conta quando qualquer um deles se verifica. `data` (verificações de dados sincronizados, escritas como o `data` de um portão de spawn) e as chaves de posição `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast` e `dietCount` (como num bloqueio de receita) também têm de se cumprir, e uma entrada que define apenas estas conta enquanto se cumprem. Uma entrada sem nenhuma destas condições é ignorada, e o registo diz isso. Um `advancement` que nenhum pacote define é indicado no registo ao arrancar o servidor e após um refield, e esse bónus nunca se aplica.

`tiers` é uma lista de escalões, ordenada por `above`, que é um múltiplo de `limit` (`0.75` quer dizer 75 por cento). Vale o escalão mais alto atingido, e os escalões não se acumulam. Cada escalão recebe `above` (um número acima de 0, obrigatório), `speed` (de -1 a 0, predefinição `0`, a alteração da velocidade de movimento, por isso `-0.25` é 25 por cento mais lento), `sprint` (booleano, predefinição `true`, `false` impede de correr), `jump` (booleano, predefinição `true`, `false` impede de saltar), `exhaustion` (um número a partir de 0, predefinição `0`, exaustão extra de fome por segundo), `effects` (uma lista dos mesmos objetos que os efeitos de comida aceitam, mantida enquanto o jogador está no escalão e renovada a cada 2 segundos, com partículas ocultas) `color` (uma cor hexadecimal, como `FF8800`, predefinição `FFFFFF`, a cor da barra de peso enquanto o jogador está no escalão), e `message` (texto ou uma chave de idioma, mostrado na barra de ação quando o jogador entra no escalão).

O que o jogador vê: com `tooltip` a `true`, a descrição de um item termina com uma linha cinzenta com o peso, mais o peso da pilha inteira quando há mais do que um, e um contentor transportado acrescenta uma linha com o peso do seu conteúdo. `hud` aceita `show` (`never`, `tiers` ou `always`, predefinição `tiers`, que só mostra a barra quando o primeiro escalão é atingido) e `inventory` (booleano, predefinição `true`, uma linha com o total e o limite por baixo da janela do inventário). `anchor` escolhe onde fica a barra: `hotbar` (a predefinição, à direita da barra de atalhos), `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` ou `bottom_right`. `x` e `y` (números inteiros, predefinição `0`) deslocam-na em píxeis da GUI, `x` para a direita e `y` para baixo; nada é limitado, por isso uma barra movida para fora do ecrã deixa de se ver. Fica cheia em `limit` vezes `hardLimit` (em `limit` sem `hardLimit`) e toma a `color` do escalão atual. Nada disto é desenhado enquanto a opção de configuração `vanillaClients` estiver a `true`. `actionBar` (booleano, predefinição `false`) é a única chave de `hud` que os clientes vanilla veem: com `true`, o servidor põe uma linha na barra de ação sempre que o escalão do jogador muda, como `Steve carries 62.500 of 50.000, tier 2, speed 0.0750`, que é a linha que `/rdplserver weight` imprime.

`hardLimit` recusa itens que levariam o jogador para além de `limit` vezes `hardLimit`. Com `pickup` ou `both`, o jogador apanha de uma pilha largada apenas o que cabe, o resto fica no chão, e a barra de ação indica que está pesado de mais. Com `take` ou `both`, um clique que levasse o jogador além do teto é recusado e nada se move: tirar de um baú ou de outro contentor, a saída de uma mesa de criação ou de uma fornalha, ou um contentor transportado aberto (na proporção de `containerFactor`, por isso nunca com `1`). Um clique esquerdo ou shift-clique pesa a pilha inteira, um clique direito metade dela arredondada por excesso, e a barra de ação indica que está demasiado pesado. Não verificado: um shift-clique na saída de uma mesa de criação pesa só a primeira criação, e um slot de outro mod que substitui `canTakeStack` sem chamar o original, como o `SlotItemHandler` do Forge usado por muitos blocos de armazenamento modificados, ou um slot do Baubles. `stackBudget` define o tamanho máximo da pilha de cada item como `stackBudget` dividido pelo peso dele, arredondado para baixo, nunca abaixo de `stackBudgetMin` e nunca acima do tamanho máximo próprio do item. Um item com vários pesos de metadados usa o mais pesado; itens com durabilidade, itens que já empilham de 1 em 1 e itens de peso 0 mantêm o tamanho máximo da pilha. Os comandos `/give` e outros recusam então uma quantidade acima do novo tamanho máximo da pilha.

O que conta como transportado: o inventário principal e a barra de atalhos, a mão secundária, a pilha no cursor, os slots de armadura e Baubles (vezes `wornFactor`), um bloco transportado com a funcionalidade de transporte do RDPL, e os contentores transportados conforme `countContents` permite. Um baú aberto, o baú do End e os itens no chão não contam. `countContents` aceita `none` (só o próprio item contentor), `rdpl` (bolsas e itens contentores do RDPL) ou `all` (também qualquer outro item transportado que tenha itens dentro, como uma shulker box ou a mochila de outro mod, através de um item handler ou de um `BlockEntityTag` com uma lista `Items`, aninhado até 3 níveis). `containerFactor` define a parte do conteúdo de um contentor que conta.

Os valores são guardados em milésimos. O total é atualizado ao apanhar, deitar fora, criar, fundir, usar, colocar, abrir e fechar um contentor, ao entrar, ao renascer, ao mudar de dimensão e nos progressos, e é verificado também a cada meio segundo. Um valor inválido regista um erro que nomeia o ficheiro e é ignorado. Os operadores podem ler o total de um jogador com `/rdplserver weight [player]`. A velocidade é um modificador de atributo e não precisa de mod no cliente, por isso os pesos funcionam com clientes vanilla.

## Receitas de fornalha e combustíveis

*fabrico, saque e comércio*

`<namespace>/furnace/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Adiciona e remove receitas de fundição.

```json
{
  "remove": [
    "minecraft:iron_ingot",
    { "input": "minecraft:gold_ore" },
    { "input": "minecraft:iron_ore", "result": "minecraft:iron_ingot" }
  ],
  "add": [
    { "input": "mypack:ruby_ore", "output": "mypack:ruby", "count": 2, "experience": 1.0 }
  ]
}
```

Um ficheiro pode trazer `requires`, uma lista de ids de mods, namespaces de packs ou opções `config:` que têm de estar presentes; caso contrário, o ficheiro é ignorado.

Entradas em `add`:

| Chave        | Obrigatório | Valor          | Predefinição | O que faz                                                                                                                  |
| ------------ | ----------- | -------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------- |
| `input`      | sim         | nome de item   | nenhum       | O que entra. Um nome que começa por `#` é um nome de dicionário de minérios e acrescenta uma receita por cada item sob ele |
| `output`     | sim         | nome de item   | nenhum       | O que sai                                                                                                                  |
| `count`      | não         | número inteiro | `1`          | Quantos saem                                                                                                               |
| `experience` | não         | número         | `0.0`        | Experiência por fundição. O minério de ferro dá 0.7                                                                        |

Uma adição cuja entrada já é fundida por alguma receita é ignorada, e o registo indica em que é que essa entrada se funde agora; remove essa receita no mesmo ficheiro para a substituir.

As entradas em `remove` são ou um nome de item simples, que remove todas as receitas que o produzem, ou um objeto com `input`, `result` ou ambos para restringir. Um `input` que começa por `#` é um nome de dicionário de minérios e remove as receitas de todos os itens sob ele. Uma remoção que não indique nenhum dos dois é ignorada e o registo avisa.

`<namespace>/fuels/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "oreDict": "gemRuby", "burnTime": 800 }
  ]
}
```

| Chave      | Obrigatório | Valor                          | Predefinição | O que faz                             |
| ---------- | ----------- | ------------------------------ | ------------ | ------------------------------------- |
| `item`     | um dos dois | nome de item                   | nenhum       | O item que arde                       |
| `oreDict`  | um dos dois | nome do dicionário de minérios | nenhum       | Tudo o que estiver sob esse nome arde |
| `burnTime` | sim         | número inteiro, ticks          | `0`          | O carvão vale 1600, uma tábua 300     |

## Remoções de receitas

*fabrico, saque e comércio*

`<namespace>/recipe_removals/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Apaga receitas de fabrico. Uma receita sai quando qualquer um dos seletores lhe corresponde, ou, com `match` a `all`, quando lhe correspondem todas as chaves que o ficheiro indica.

```json
{
  "names": ["minecraft:bow", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "inputs": ["minecraft:string", "#plankWood"],
  "regex": ["^minecraft:.*_slab$"],
  "includeScripted": true
}
```

Com `match` a `all`, um ficheiro remove só as receitas que cumprem todas as chaves que indica. Este remove os arcos que levam fio:

```json
{
  "match": "all",
  "outputs": ["minecraft:bow"],
  "inputs": ["minecraft:string"]
}
```

Um nome de item em `inputs` pode também ser `@tab:` seguido de um nome de separador do modo criativo, e representa todos os itens desse separador (`outputs` não aceita). Este remove todas as receitas que usam um item de blocos de construção:

```json
{
  "inputs": ["@tab:buildingBlocks"]
}
```

| Chave             | Obrigatório | Valor                  | Predefinição | O que faz                                                                                                                                                                                                                                                                                           |
| ----------------- | ----------- | ---------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | não         | lista de textos        | nenhum       | Ids de mods, namespaces de packs ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                         |
| `includeScripted` | não         | booleano               | `false`      | `true`: este ficheiro também remove as receitas poupadas indicadas abaixo; `false`: ficam                                                                                                                                                                                                           |
| `names`           | não         | lista                  | nenhum       | Nomes de receitas a remover. Um `*` no fim corresponde a todos os nomes que começam por esse texto                                                                                                                                                                                                  |
| `namespaces`      | não         | lista                  | nenhum       | Todas as receitas destes namespaces                                                                                                                                                                                                                                                                 |
| `outputs`         | não         | lista de nomes de item | nenhum       | Todas as receitas que fabricam um destes itens. Um nome que começa por `#` é um nome de dicionário de minérios e corresponde a toda a receita cujo resultado nele está                                                                                                                              |
| `inputs`          | não         | lista de nomes de item | nenhum       | Todas as receitas com um ingrediente em que encaixe um destes itens. Um nome que começa por `#` é um nome de dicionário de minérios                                                                                                                                                                 |
| `regex`           | não         | lista de texto         | nenhum       | Uma expressão regular Java que corresponde a qualquer parte do nome da receita (encontrada, não uma correspondência inteira; ancore-a com `^` e `$`), como `minecraft:oak_.*`                                                                                                                       |
| `types`           | não         | lista                  | nenhum       | No 1.12.2 nomeia tipos de receita: `minecraft:crafting` (com forma e sem forma), `minecraft:smelting`, um id de ponte como `ie:crusher`, ou um padrão como `ie:*`. Com `match` a `any`, seleciona tipos inteiros; com `all`, restringe as outras chaves aos tipos indicados                         |
| `paths`           | não         | lista                  | nenhum       | Não disponível no 1.12.2, que lê os ingredientes do objeto da receita. O registo indica-o uma vez por ficheiro e a chave é ignorada                                                                                                                                                                 |
| `groups`          | não         | lista de texto         | nenhum       | Todas as receitas cujo texto `group` seja um destes                                                                                                                                                                                                                                                 |
| `match`           | não         | `any` ou `all`         | `any`        | `any`: a receita é selecionada quando qualquer chave indicada lhe corresponde. `all`: só quando lhe correspondem todas as chaves indicadas; dentro de uma chave basta qualquer um dos seus valores. Qualquer outro valor regista uma linha e não seleciona nada. Cada ficheiro mantém o seu `match` |

Um seletor que só tem `types` funciona em `recipe_removals`, no âmbito de uma troca, nas reescritas de receitas e nas dicas dos bloqueios de receitas. Um pacote que indicava `types` antes, no 1.12.2, tinha a chave ignorada; agora seleciona tipos inteiros com `any` e restringe com `all`. Numa ponte de máquina, um texto de entrada ou de saída sem `:` é o nome de um fluido, e `gas:<nome>` nomeia um gás do Mekanism. Um bloco numa receita, como a entrada da Pure Daisy, corresponde como o seu item ou pelo nome do fluido quando é um fluido, como a água. Um seletor que nomeia um id de ponte em `types` também remove as receitas de máquina dessa ponte, e o resumo conta-as à parte das receitas de fabrico.

As receitas registadas por outro mod depois do próprio, e as de CraftTweaker, KubeJS e GroovyScript, ficam poupadas à remoção e ao bloqueio de receitas. Um ficheiro com `includeScripted` a `true` remove-as também; o bloqueio de receitas continua a poupá-las. Uma receita que o seletor não consegue ler, como a de outro mod que falha ao ser lida, é saltada com uma linha no registo e não é selecionada.

## Trocas de receitas

*fabrico, saque e comércio*

`<namespace>/recipe_swaps/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Troca um item por outro nas receitas de fabrico e de cozedura, sem reescrever cada receita à mão.

```json
{
  "requires": ["thermalfoundation"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermalfoundation:material:128"], "oreDict": ["ingotTin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermalfoundation:material:801",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermalfoundation:*"], "namespaces": ["tconstruct"], "regex": ["^minecraft:.*_bow$"], "inputs": ["#plankWood"] }
    }
  ]
}
```

Um ficheiro que define restos em vez de trocas:

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle", "slot": 2 }
  ]
}
```

| Chave       | Obrigatório                                                                                             | Valor                | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ----------- | ------------------------------------------------------------------------------------------------------- | -------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`  | não                                                                                                     | lista de ids de mods | nenhum       | O ficheiro só é lido quando todos estes mods estão carregados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `swaps`     | sim, a menos que o ficheiro tenha `remainder`, `transfer`, `template`, `edit`, `script` ou `scriptFile` | lista                | nenhum       | As trocas, aplicadas por ordem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `transfer`  | não                                                                                                     | objeto               | nenhum       | Um ficheiro com `transfer` e um objeto `recipes`, e sem `swaps`, faz com que as receitas de fabrico indicadas levem dados da grelha para o resultado, como descrito em Transferência abaixo                                                                                                                                                                                                                                                                                                                                                      |
| `remainder` | não                                                                                                     | lista                | nenhum       | Um ficheiro com `remainder` e um objeto `recipes`, e sem `swaps`, define o que as receitas de fabrico indicadas deixam na grelha: cada entrada tem um `ingredient` (nome de item ou nome de dicionário com `#`) e um item `returns`, e, se quiseres, um `slot` (o índice da ranhura da grelha a partir de 0, como em Regras de fabrico; sem ele, a entrada vale para todas as ranhuras). Cada `ingredient` consumido deixa `returns` em vez do que deixava antes. `recipes` aceita os seletores de [Remoções de receitas](#remoções-de-receitas) |

Entradas em `swaps`:

| Chave      | Obrigatório | Valor        | Predefinição | O que faz                                                                                                                                                                                                                                                                    |
| ---------- | ----------- | ------------ | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | sim         | objeto       | nenhum       | O que é substituído: `names` (com um valor de metadados como terceira parte, `:*` para todos, ou um `*` no fim), `namespaces` e `oreDict`, as chaves de [Blocos e itens desativados](#blocos-e-itens-desativados)                                                            |
| `to`       | sim         | nome de item | nenhum       | O que ocupa o lugar, com um valor de metadados opcional, como `thermalfoundation:material:128`. Um curinga ou item desconhecido salta a entrada e o registo indica-o                                                                                                         |
| `output`   | não         | booleano     | `false`      | `true`: substitui também `from` quando é o que uma receita produz. A quantidade mantém-se. `false`: os resultados ficam como estão                                                                                                                                           |
| `recipes`  | não         | objeto       | cada receita | Limita a troca às receitas de fabrico que o seletor escolhe, com as mesmas chaves e o mesmo `match` de [Remoções de receitas](#remoções-de-receitas). Uma entrada com `recipes` deixa as receitas de cozedura em paz, já que não têm nome                                    |
| `types`    | não         | lista        | nenhum       | Não é lido no 1.12.2, que não tem tipos de receita. A entrada continua a funcionar para receitas de fabrico e de fornalha, e o log diz `A swap in <file> has types, which 1.12.2 does not read, ignoring it`                                                                 |
| `except`   | não         | objeto       | nenhum       | Deixa de fora as receitas que seleciona: as chaves de `recipes` e ainda `outputs`, os nomes de itens ou nomes com `#` do que uma receita faz                                                                                                                                 |
| `to` + NBT | não         | texto        | nenhum       | `to` pode levar NBT a seguir ao nome, como `mod:sword{Tier:2}`. Um espaço trocado aceita então apenas itens com esse NBT, e um resultado trocado leva-o. O 1.12.2 não mexe nas entradas de fornalha com ele. No 1.21.1 e no 26.x cada componente tem de ser exatamente igual |
| `paths`    | não         | lista        | nenhum       | Não é lido no 1.12.2. A entrada continua a funcionar para receitas de fabrico e de fornalha, e o log diz `A swap in <file> has paths, which 1.12.2 does not read, ignoring it`                                                                                               |

Um slot que aceita só itens `from` passa a `to`. Um slot que aceita também outros itens mantém-nos e aceita `to` também, mas perde a ligação ao dicionário de minérios, por isso um item acrescentado mais tarde a esse nome não é apanhado ali. Um item escondido nas abas criativas também sai desse slot.

No 1.12.2, um `to` que começa por `#` é um nome do dicionário de minérios, por isso um espaço trocado aceita qualquer item sob ele. As entradas de fornalha ficam como estão, e `output` é registado no log e ignorado com ele. O 1.12.2 chega só às receitas de fabrico e de fornalha. Não há tipos de receita, por isso nada fora delas é reescrito.

Um `to` que o próprio `from` também inclui é mantido: os outros itens de `from` são trocados, e um slot que só contém `to` fica como está. Um ingrediente de cozedura não é trocado quando `to` já cozinha noutra coisa, e o registo nomeia essa receita.

As trocas correm quando o carregamento termina, depois de a remoção e o bloqueio de receitas terem escolhido as suas receitas, por isso ainda julgam uma receita pelo que fazia antes da troca. [Blocos e itens desativados](#blocos-e-itens-desativados) e os [bloqueios de receitas](#bloqueios-de-receitas) veem a receita já trocada.

São reescritas as receitas de fabrico com forma e sem forma, do vanilla e do Forge, além da fornalha. Uma receita de outro mod com tipo próprio que cite um item trocado fica como está, e o registo indica o tipo uma vez com um exemplo. O registo resume: `Replaced N ingredient(s) and N result(s) in N crafting and N furnace recipe(s)`, e `Left N recipe(s) of N type(s) alone` quando alguma ficou.

As trocas também reescrevem as receitas de máquina de uma ponte ([Receitas de máquinas](#receitas-de-máquinas)). Uma troca com âmbito, isto é, com `recipes`, só chega a uma ponte quando o seu `recipes.types` indica o id dessa ponte, e uma troca sem âmbito chega a todas as pontes. Os nomes de minério ficam como estão e são registados: uma entrada que nomeia um deles é saltada, e o registo diz `Left <n> entry(ies) of bridge <id> alone, they name a replaced item where RDPL cannot rewrite it`. Fluidos e gases nunca são reescritos e não são registados. O resumo conta o que foi alterado como `Replaced <n> item(s) in <n> entry(ies) of bridge <id>`.

Transferência: um ficheiro que faz o resultado manter os dados de um ingrediente e tirar partes de outro:

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| Chave    | Obrigatória | Valor                                         | Padrão | O que faz                                                                                                                                                                                                                                                                                                                        |
| -------- | ----------- | --------------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`   | sim         | `armor`, `tool`, `weapon`, item ou `#minério` | nenhum | O ingrediente cujos dados o resultado mantém inteiros, incluindo o dano. `armor`, `tool` e `weapon` correspondem pelo tipo de item; um nome de item ou um nome `#` do dicionário de minérios corresponde a esse                                                                                                                  |
| `source` | sim         | `book`, item ou `#minério`                    | nenhum | O ingrediente de onde vêm as partes de `take`. `book` é um livro encantado, cujos encantamentos guardados contam como os seus encantamentos                                                                                                                                                                                      |
| `take`   | sim         | lista                                         | nenhum | As partes tiradas de `source`: `enchantments` juntam-se ao resultado, ganhando o nível mais alto, e um encantamento que o resultado não aceita ou que colide com um que ele já tem fica de fora, como numa bigorna; `name` define o nome personalizado; `damage` define o dano; `nbt` junta o resto da tag, sem os encantamentos |

Para cada uma usa-se o primeiro ingrediente correspondente na grelha, e os dois têm de ser ranhuras diferentes. A receita fica embrulhada, por isso a pré-visualização da ranhura de resultado, um clique normal e um shift-clique dão todos o mesmo resultado, e um cliente vanilla vê-o através da atualização da ranhura. O log resume: `Gave N crafting recipe(s) a transfer`.

Reescritas de receitas: um ficheiro em `recipe_swaps` que tem `template`, `edit`, `script` ou qualquer um deles juntos, e não precisa de `swaps`, muda as receitas pelo seu JSON. Abrange as receitas que o seu limite `recipes` e a sua lista `types` nomeiam, e quando se dão os dois uma receita tem de casar com ambos. No 1.12.2, uma reescrita chega às receitas de fabrico que vêm de um ficheiro de receitas: as do vanilla, os ficheiros `assets/<mod>/recipes` de um mod e a pasta `recipes` do próprio pack. O JSON é o JSON de receita do 1.12.2, por isso um resultado é `result.item`, `result.data` e `result.count`, e uma ranhura de dicionário de minérios é `{ "type": "forge:ore_dict", "ore": "ingotIron" }`. Um item com subtipos, como a tinta, precisa de `data` em cada item que um template escreve, como `"data": 0`; sem isso, a forma reescrita não é lida e a receita fica intacta.

Edição: um ficheiro que duplica a quantidade do resultado de cada receita de tábuas e define o seu grupo.

```json
{
  "types": ["minecraft:crafting_shaped", "minecraft:crafting_shapeless"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_planks$"] },
  "edit": [
    { "op": "multiply", "path": "result.count", "by": 2 },
    { "op": "set", "path": "group", "value": "boards" }
  ]
}
```

Modelo: um ficheiro que substitui cada receita indicada por uma receita sem forma que mantém a quantidade do resultado.

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.item}" }],
    "result": { "item": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

Script: um ficheiro que faz cada receita de pau indicada render 8.

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| Chave        | Obrigatório          | Valor         | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------ | -------------------- | ------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não                  | lista de mods | nenhum       | O ficheiro só é lido quando todos estes mods estão carregados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `recipes`    | um deste e `types`   | objeto        | nenhum       | Quais receitas, com as mesmas chaves e `match` de [Remoções de receitas](#remoções-de-receitas): `names` (um `*` no fim apanha todo o nome que começa por esse texto), `namespaces`, `regex`, uma lista de expressões testadas contra o id completo da receita, como `minecraft:iron_ingot`, em que conta uma correspondência em qualquer ponto dele, e também `outputs`, `inputs`, `groups` e `types`. No 1.12.2, `inputs`, `outputs` e `groups` leem a receita registada, e `types` funciona como em [Remoções de receitas](#remoções-de-receitas). Um `regex` que não é válido é registado e o ficheiro é saltado |
| `types`      | um deste e `recipes` | lista         | nenhum       | A string `type` do JSON da receita, com um `*` no fim para um prefixo, como em `types` de uma troca. Um tipo escrito sem `namespace`, como o vanilla faz, conta no `namespace` da própria receita, por isso `crafting_shaped` num ficheiro vanilla é `minecraft:crafting_shaped`                                                                                                                                                                                                                                                                                                                                     |
| `template`   | não                  | objeto        | nenhum       | A receita passa a ser este objeto. Em cada texto, `{path}` é substituído pelo que a receita antiga tem nesse caminho com pontos, como `{result.item}` ou `{ingredients.0.item}`. Um texto que é só um marcador toma o valor tal como está, seja um número, texto, objeto ou lista. Um marcador dentro de um texto mais longo precisa de um único valor, senão a receita fica como está e o log diz porquê. Um caminho que a receita antiga não tem deixa a receita como está. Um `template` que não é um objeto é registado e ignorado. As condições da receita mantêm-se quando o template não tem nenhuma          |
| `edit`       | não                  | lista         | nenhum       | Alterações feitas à receita, por ordem. Ver abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `script`     | não                  | texto         | nenhum       | JavaScript que altera cada receita correspondente, ver abaixo. Não junto com `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `scriptFile` | não                  | caminho       | nenhum       | O mesmo, como caminho sob `scripts/` no mesmo `namespace`, terminado em `.js`, ver [Scripts](09-control-1.md#scripts)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

| Chave de `edit` | Obrigatório            | Valor              | Predefinição | O que faz                                                                                                                                                                                                                      |
| --------------- | ---------------------- | ------------------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `op`            | sim                    | texto              | nenhum       | `set` põe `value` em `path`, acrescentando-o quando falta, desde que a parte acima dele exista. `replace` põe `value` em `path` e precisa de o caminho existir. `multiply` multiplica o número em `path` por `by`              |
| `path`          | sim                    | caminho com pontos | nenhum       | Onde no JSON da receita, como `cookingtime`, `result.count` ou `ingredients.0.item`. Um caminho com uma parte vazia é registado e a alteração é saltada                                                                        |
| `value`         | para `set` e `replace` | qualquer JSON      | nenhum       | O que pôr ali. Um `value` em falta é registado e a alteração é saltada                                                                                                                                                         |
| `by`            | para `multiply`        | número             | nenhum       | O fator. Um `by` em falta ou que não é numérico é registado e a alteração é saltada                                                                                                                                            |
| `round`         | não                    | texto              | `nearest`    | Para `multiply` num número inteiro: `nearest`, `down` ou `up`. Um número positivo nunca arredonda para 0, passa a 1. Um número escrito com ponto decimal continua decimal. Qualquer outro valor é registado e usa-se `nearest` |

Um script de reescrita corre uma vez por cada receita correspondente, depois da lista `edit` e do `template` do ficheiro. O script tem de avaliar para uma função, por isso envolve-o em parênteses como no exemplo. A função recebe o JSON da receita como texto, mais nada, e devolve texto JSON ou um objeto, que passa a ser a receita. Uma receita mantém-se como estava antes do script quando a função devolve null ou nada, devolve algo que não é um objeto JSON, devolve uma receita que não é interpretada, ou falha. Um script que falha ou demora mais de 50 ms não é chamado outra vez até ao próximo reload, por isso as outras receitas desse ficheiro ficam como estavam. O log regista cada caso uma vez por ficheiro e por reload: `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, com `<why>` a ser `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` ou `returned a recipe that does not parse`. Um ficheiro com `script` e `scriptFile` juntos é registado como `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both`; a sua lista `edit` e o `template` continuam a aplicar-se.

Uma alteração que não pode aplicar-se, porque o caminho falta para `replace` ou `multiply` ou o número não é um número, deixa essa receita como está, e o log diz qual. Uma receita cuja forma reescrita não é interpretada fica como estava, e o log diz `Left <recipe> alone, its rewritten form from <file> does not parse`. Uma alteração com um `op` diferente destes três, ou sem `path`, é registada e saltada. O log resume com `Edited N recipe(s) and rewrote N recipe(s) from a template`. Um ficheiro em `recipe_swaps` que não tem `swaps`, `template`, `edit`, `remainder` nem `transfer` é registado como sem lista de trocas. Pôr `swaps` a `false` na configuração `recipes` desliga as reescritas junto com as trocas. Uma receita que nenhum ficheiro de receitas fez, como uma receita que um mod regista a partir de código, a receita de um mod de scripts ou uma das receitas especiais do vanilla (tingimento de armaduras, fogo de artifício, clonagem de mapas e livros, estandartes, decoração de escudos, flechas com poção, reparação, pintura de caixas shulker), fica como está, e o log diz `Left <recipe> alone, no recipe file made it` para cada uma que um limite `recipes` tenha nomeado. As reescritas correm antes das trocas e antes das remoções quando as receitas são registadas, e cada ficheiro de reescrita corre uma vez no arranque, por isso `before_swaps` não é lido.

## Receitas de máquinas

*fabrico, saque e comércio*

Uma ponte de receitas diz ao RDPL como chegar à lista de receitas da máquina de outro mod. É um ficheiro JSON em `<namespace>/recipe_bridges/`: o RDPL lê a lista e chama o método de acrescentar do mod por reflexão. Um ficheiro `machine_recipes` acrescenta e remove entradas através de uma ponte, indicada pelo seu id.

`<namespace>/machine_recipes/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. As entradas vão para a lista própria da máquina, por isso é assim que um pacote muda as receitas de máquina de um mod, como o triturador do Immersive Engineering.

```json
{
  "bridge": "ie:crusher",
  "remove": [
    { "input": "minecraft:iron_ore" }
  ],
  "add": [
    { "output": "mypack:ruby_dust", "input": "mypack:ruby_ore", "energy": 6400 }
  ]
}
```

| Chave      | Obrigatório | Valor            | Predefinição | O que faz                                                                                                                                                                              |
| ---------- | ----------- | ---------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bridge`   | sim         | id da ponte      | nenhum       | O id da ponte de receitas, como `ie:crusher`. Um ficheiro sem um é registado e ignorado                                                                                                |
| `add`      | não         | lista de objetos | nenhum       | Uma receita por objeto. Cada chave é o nome de um argumento da chamada `add` da ponte, como `output`, `input` e `energy` para `ie:crusher`. Um argumento opcional pode ficar de fora   |
| `remove`   | não         | lista de objetos | nenhum       | Entradas retiradas da lista da máquina. Cada objeto nomeia `input`, `output`, ou ambos, ou é `{ "all": true }`, que esvazia a lista. Um objeto sem nenhum destes é registado e saltado |
| `requires` | não         | lista de textos  | nenhum       | Ids de mods, namespaces de packs ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                            |

Uma `remove` não precisa de nenhum método do mod: as entradas que correspondem são retiradas da lista. `{ "all": true }` esvazia a lista inteira antes das outras remoções do ficheiro e antes de qualquer `add`, por isso um ficheiro pode limpar uma máquina e acrescentar só as suas receitas. Um recarregamento repõe todas as entradas removidas. Não funciona numa ponte que usa um adaptador, onde é registado e ignorado; as remoções simples funcionam. Um ficheiro que nomeia uma ponte cujo mod falta é saltado com uma linha de informação.

```json
{
  "bridge": "mekanism:sawmill",
  "remove": [
    { "all": true }
  ],
  "add": [
    { "input": "minecraft:log", "primary": "minecraft:planks 0*6" }
  ]
}
```

A própria ponte é um ficheiro JSON. Este exemplo inventado chega à lista de receitas de um mod de moinhos:

```json
{
  "id": "mypack:mill",
  "requires": ["mypack"],
  "class": "com.example.mill.MillRecipes",
  "list": { "field": "RECIPES", "input": "input", "output": "output" },
  "add": { "method": "addRecipe", "args": ["output:stack", "input:ingredient", "energy:int?"] }
}
```

| Chave          | Obrigatório   | Valor                      | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| -------------- | ------------- | -------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`           | sim           | texto `mod:name`           | nenhum       | O id que os ficheiros `machine_recipes` nomeiam. Dois packs não podem definir o mesmo id; um ficheiro de pack com o id de uma ponte enviada com o RDPL substitui a enviada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `requires`     | não           | lista de textos            | nenhum       | Ids de mods, namespaces de packs ou opções `config:` que têm de estar presentes. A ponte é saltada se não estiverem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `class`        | sim           | nome de classe             | nenhum       | A classe que tem o campo da lista e a chamada de acrescentar, pelo nome completo. Uma classe em falta, ou que não pode ser usada deste lado, é registada e a ponte é saltada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `add`          | sim           | objeto                     | nenhum       | A chamada que acrescenta uma receita. Tem `method` (um método de `class`) ou `new` (um construtor), exatamente um, mais `args`, a lista de argumentos, e `then`, chamadas feitas sobre o objeto que a chamada devolve. Cada chamada de `then` tem um `method` e os seus próprios `args`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `list`         | sim           | objeto                     | nenhum       | Onde estão as receitas. `field` é um campo estático de `class`. `get` é um método sem argumentos chamado nesse campo quando a lista está mais um passo adiante. `input` e `output` nomeiam os campos de cada entrada que guardam as suas entradas e saídas, como texto ou lista de textos. `key` é `input` ou `field:<name>` e é a chave de um armazenamento de mapa, obrigatória com `new`. `by`, `kind` e `sort` são descritos abaixo desta tabela                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `refresh`      | não           | objeto ou lista de objetos | nenhum       | Uma chamada com `method` ou `new` e `args`, feita depois de a ponte mudar a sua lista, ou uma lista destas chamadas feitas por ordem. Uma falha é registada e a chamada seguinte corre na mesma. Uma chamada pode ter também `each`, descrita abaixo desta tabela                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `refresh_with` | não           | objeto                     | nenhum       | Valores para os argumentos da chamada `refresh`, com os nomes de uma entrada de `machine_recipes`. Precisa de `refresh`; sem ela a chave é registada e ignorada. `{ "refresh": { "method": "recalculateChances", "args": ["mute:boolean"] }, "refresh_with": { "mute": false } }` é a forma de uma ponte dar um booleano à sua chamada de refresh                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `adapter`      | não           | texto                      | nenhum       | Um adaptador incorporado pelo nome, usado em vez de `class`, `add`, `list` e `refresh`. Os adaptadores são `enderio_xml` (ver Máquinas do Ender IO abaixo), `thermalexpansion_native` (máquinas do Thermal Expansion), `chisel_native`, `draconicevolution_native` e `industrialforegoing_native` (as três secções depois do Thermal Expansion), e `appliedenergistics2_native` (máquinas do Applied Energistics 2), `ic2classic_native` (máquinas do IndustrialCraft 2 Classic) `extrautils2_native` (máquinas do Extra Utilities 2), `botania_native` (máquinas do Botania), `astralsorcery_native` (máquinas do Astral Sorcery), `armorplus_native` (bancadas do ArmorPlus), `avaritia_native` (Mesa de Criação Extrema do Avaritia), `extendedcrafting_native` (mesa do Extended Crafting e Ender Crafter), `betterwithmods_native` (bigorna do Better With Mods), `pyrotech_native` (configurações do Pyrotech), `quarryplus_native` (Quarry Plus), `advancedmortars_native` (Advanced Mortars), `advancedrocketry_native` (Advanced Rocketry) e `alchemistry_native` (eletrolisador do Alchemistry); um nome desconhecido, ou cujo mod não esteja carregado, é registado e a ponte é saltada |
| `machine`      | com `adapter` | texto                      | nenhum       | A máquina que o adaptador alimenta. Para `enderio_xml` é `alloying`, `sagmilling`, `enchanting` ou `slicing`; os outros adaptadores indicam as suas na própria secção                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |

Um mod que mantém uma cache de pesquisa ao lado da sua lista de receitas precisa que a cache seja reconstruída depois de o RDPL editar a lista, senão uma receita removida continua a funcionar. Uma lista `refresh` pode fazer isso. Uma chamada com `each` nomeia um caminho, escrito como se escreve um campo de `list`, que dá uma coleção, e o seu `method` corre uma vez por cada elemento dela. Cada argumento de uma chamada destas é `name:each`, que entrega o próprio elemento, e `then` não é permitido nela. As pontes de máquinas do IC2 enviadas limpam as duas caches do gestor e voltam a adicionar cada receita restante:

```json
{
  "refresh": [
    { "method": "macerator.recipeCache#clear" },
    { "method": "macerator.uncacheableRecipes#clear" },
    { "each": "macerator.recipes.values()", "method": "macerator#addToCache", "args": ["recipe:each"] }
  ]
}
```

Quatro chaves de `list` mudam a forma como o armazenamento é lido. Vão ao lado de `field`, e o `field`, o `input` e o `output` da própria lista continuam a nomear o armazenamento e as entradas.

```json
{
  "id": "mypack:reservoir",
  "requires": ["mypack"],
  "class": "com.example.oil.Reservoirs",
  "list": { "field": "reservoirList", "by": "key", "input": ["name"], "output": ["fluid"] },
  "add": { "method": "addReservoir", "args": ["name:string", "fluid:string", "weight:int"] }
}
```

| Chave     | Valor                                      | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| --------- | ------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `by`      | `key`                                      | O armazenamento é um mapa cujas chaves são as receitas e cujos valores são só um peso ou uma quantidade. As entradas são lidas, encontradas e removidas pela chave, e um par removido é reposto inteiro num recarregamento. Um acrescentar tem de passar por `method`, e esse método tem de pôr o par ele próprio; `new` para um mapa desses não é suportado. Um campo que não é um mapa é registado e a chave ignorada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `entries` | nome da classe                             | Só são lidas, encontradas e removidas as entradas desta classe; qualquer outra entrada do armazenamento fica como está. Usa-se quando um mod guarda vários tipos de receita numa só lista. Uma classe que não é encontrada é registada e todas as entradas são lidas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `kind`    | `forge_registry`                           | `field` é um registo estático do Forge. O RDPL desbloqueia-o, regista cada objeto acrescentado e remove editando as tabelas do próprio registo, depois volta a bloqueá-lo se estava bloqueado. O objeto acrescentado precisa de um nome de registo, por isso o seu `add` define-o com uma chamada `then` a `setRegistryName`. Um recarregamento repõe as entradas removidas e larga as acrescentadas. O nome é um texto `namespace:name` completo, e um acrescentar cujo nome já esteja registado é registado e ignorado. As variantes que um mod deriva sozinho, como as cópias de tijolo e mecânicas do Pyrotech, são acrescentos separados. Um registo que é guardado com o mundo e sincronizado com os jogadores mantém as entradas acrescentadas: cada cliente precisa do mesmo pacote, e retirar o pacote de um mundo existente faz o Forge perguntar pelas entradas em falta. Não se pode definir com `by` |
| `sort`    | caminho, com `-` à frente para descendente | Um caminho, escrito como em `input` e `output`, para um número em cada entrada de um armazenamento de lista. Depois dos acrescentos a lista é ordenada por ele, mantendo a ordem das entradas iguais. Um caminho que não dá número é registado e a ordem fica. Um recarregamento desfaz a ordenação antes de repor as outras entradas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |

Num caminho de `input` ou `output`, um segmento pode dar vários nomes separados por `|`, como `getMatchingStacks|func_193365_a()`. O RDPL tenta-os por ordem na entrada e usa o primeiro que existe, como campo ou como método, o que deixa um ficheiro de ponte funcionar tanto numa cópia de desenvolvimento como numa versão lançada de um mod. O `()` no fim marca o segmento inteiro como chamada de método. O mesmo vale para um tipo `lookup`, escrito `lookup:<class>.<name>|<name>`, que usa o primeiro método estático público desse nome que recebe um texto. Nada é registado a não ser que nenhum nome exista.

Os tipos `pattern` e `map` recebem estruturas JSON. Esta entrada de `machine_recipes` para as pontes `forestry:carpenter` e `forestry:centrifuge` enviadas escreve uma grelha com forma e um mapa de saídas para probabilidades:

```json
{
  "bridge": "forestry:carpenter",
  "add": [
    {
      "packagingTime": 50,
      "box": "minecraft:paper",
      "product": "minecraft:book",
      "materials": { "rows": ["PP", "P "], "key": { "P": "#paper" } }
    }
  ]
}
```

```json
{
  "bridge": "forestry:centrifuge",
  "add": [
    {
      "timePerItem": 20,
      "resource": "minecraft:string",
      "products": { "minecraft:wool 0": 0.5, "minecraft:feather": 0.25 }
    }
  ]
}
```

Cada entrada de `args` é `name:kind`, como `output:stack`. Um `?` depois do tipo, como em `energy:int?`, marca um argumento opcional; fica de fora quando a entrada de `machine_recipes` não o nomeia. Um argumento opcional escrito como `null` numa entrada de `machine_recipes` passa `null` à chamada, para um mod que não aceita valor nenhum ali; um argumento de lista não aceita `null`. Quando os construtores de um mod só aceitam a forma curta ou a completa, os argumentos opcionais são dados todos juntos ou nenhum: `chops` e `quantities` de `pyrotech:chopping_block` são ambos nomeados ou ambos omitidos.

| Tipo         | Aceita                                                                                                                                                                                                                                                                                                                                                                             | Exemplo                                                                                                      |
| ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------ |
| `stack`      | Um nome de item, com metadados e quantidade opcionais depois de um espaço: `4*2` são metadados 4 e quantidade 2. Um nome de dicionário de minérios, que dá o primeiro item sob ele                                                                                                                                                                                                 | `minecraft:dye 4*2`                                                                                          |
| `ingredient` | Um item como em `stack`, um nome de dicionário de minérios, ou vários itens separados por `\|`, que encaixam como um só ingrediente. Onde o construtor recebe o Ingredient do Minecraft, um nome de minério faz um ingrediente de minério e itens unidos com `\|` fazem um que aceita qualquer um deles                                                                            | `#ingotIron` ou `minecraft:coal\|minecraft:charcoal`                                                         |
| `fluid`      | Um nome de fluido, com uma quantidade opcional em milibalde depois de um espaço. A quantidade é 1000 quando fica de fora                                                                                                                                                                                                                                                           | `water 250`                                                                                                  |
| `int`        | Um número inteiro                                                                                                                                                                                                                                                                                                                                                                  | `6400`                                                                                                       |
| `float`      | Um número, com decimais                                                                                                                                                                                                                                                                                                                                                            | `0.5`                                                                                                        |
| `block`      | Um nome de bloco. O argumento é o bloco, não um estado; dê os metadados como um argumento `int` separado                                                                                                                                                                                                                                                                           | `minecraft:log`                                                                                              |
| `registry`   | Um nome procurado no registo do Forge que contém a classe, escrito `registry:<class>`; a classe é o tipo de entrada do registo. Um nome desconhecido é registado e a entrada é ignorada. A receita tem de ser acrescentada antes, por isso uma ponte que nomeie entradas de outra ponte tem de ordenar-se depois dela                                                              | `"name:registry:<class>"`                                                                                    |
| `crafting`   | Uma receita de criação vanilla para uma grelha 3 x 3, escrita como objeto no formato de tabela partilhado: `pattern` e `key` para uma receita com forma, ou `ingredients` para uma sem forma, mais `output` (`mod:item meta*count`). O argumento é a receita, para um parâmetro que recebe `IRecipe`                                                                               | `{ "pattern": ["XX", "XX"], "key": { "X": "minecraft:cobblestone" }, "output": "minecraft:stonebrick 0*4" }` |
| `string`     | Um texto. Um parâmetro que recebe um ResourceLocation recebe o texto lido como um                                                                                                                                                                                                                                                                                                  | `"metal"`                                                                                                    |
| `boolean`    | `true` ou `false`                                                                                                                                                                                                                                                                                                                                                                  | `true`                                                                                                       |
| `enum`       | O nome de uma constante do tipo enum do parâmetro, em qualquer maiúscula ou minúscula                                                                                                                                                                                                                                                                                              | `"HIGH"`                                                                                                     |
| `list`       | Uma lista JSON cujas entradas têm o tipo depois dos dois pontos, escrito `list:<kind>`                                                                                                                                                                                                                                                                                             | `"additives:list:ingredient"`                                                                                |
| `lookup`     | Um texto passado a um método estático público, escrito `lookup:<class>.<method>`, que recebe um texto. O objeto que devolve é o argumento. Um resultado `null` é registado e a entrada é saltada                                                                                                                                                                                   | `"gas:lookup:<class>.<method>"`                                                                              |
| `pattern`    | Uma grelha com forma para um parâmetro que recebe `Object[]` na forma vanilla de receita com forma. Um objeto com `rows`, uma lista de textos, uma por linha da grelha, e `key`, um objeto que associa cada símbolo de um caráter usado nas linhas a um `ingredient` (um item ou um nome de dicionário de minérios). Um espaço numa linha não precisa de chave e é um espaço vazio | `{ "rows": ["II", "I "], "key": { "I": "minecraft:iron_ingot" } }`                                           |
| `map`        | Um objeto JSON ou uma lista de pares, escrito `map:<key kind>:<value kind>`. O tipo da chave é um tipo simples, como `stack`; o tipo do valor é qualquer tipo, por isso `map:stack:float` associa itens a números. Como objeto, as chaves são os textos das chaves; como lista de pares, cada entrada é `[key, value]`                                                             | `"products:map:stack:float"` com `{ "minecraft:string": 0.5 }` ou `[["minecraft:string", 0.5]]`              |
| `entity`     | Um id de entidade, que se torna a classe da entidade. Um id desconhecido é registado e a entrada é saltada. O parâmetro tem de aceitar uma classe                                                                                                                                                                                                                                  | `minecraft:zombie`                                                                                           |
| `object`     | Escrito como objeto, não como texto: `name`, `kind` com o valor `object`, `class` e `args`. O argumento é construído pelo construtor de `class` a partir dos seus próprios `args`, e `optional` pode ser definido                                                                                                                                                                  | `{ "name": "left", "kind": "object", "class": "<class>", "args": [] }`                                       |
| `objects`    | Escrito como objeto, como `object`, com `kind` com o valor `objects`. O valor de `machine_recipes` é uma lista JSON de objetos, e cada um é construído pelo construtor de `class` a partir de `args`. O argumento é uma lista quando a chamada recebe um List, e um array dessa classe quando a chamada recebe varargs; quando as duas servem, é escolhida a List.                 | `{ "name": "outputs", "kind": "objects", "class": "<class>", "args": ["name:string", "amount:int"] }`        |

As pontes Mekanism enviadas usam `lookup` para os argumentos de tipo de gás e de infusão.

### Máquinas do Ender IO

O Ender IO lê as suas receitas de XML, por isso as suas pontes enviadas usam o adaptador `enderio_xml` em vez de `class`, `add` e `list`. O RDPL escreve cada entrada de `add` como XML de receita do Ender IO e entrega-a ao carregador do próprio Ender IO, e tira uma entrada `remove` da lista em funcionamento da máquina.

```json
{
  "bridge": "enderio:alloysmelter",
  "remove": [
    { "output": "enderio:item_alloy_ingot 3" }
  ],
  "add": [
    { "input": ["minecraft:iron_ingot", "#dustRedstone"], "output": "mypack:red_iron", "energy": 3000, "exp": 0.2 }
  ]
}
```

| Ponte                  | Máquina        | Chaves da entrada                                                                                                                                                                                                                                 |
| ---------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enderio:alloysmelter` | Alloy Smelter  | `input`, de um a três itens; `output`, um item; `energy` acima de 0; `exp` de 0 a 1, predefinição 0                                                                                                                                               |
| `enderio:sagmill`      | SAG Mill       | `input`, um item; `output`, um ou mais itens; `energy` acima de 0; `chance`, um número de 0 a 1, ou uma lista deles, um por saída pela ordem, predefinição 1; `bonus`, `none`, `multiply_output` ou `chance_only`, predefinição `multiply_output` |
| `enderio:enchanter`    | Enchanter      | `input`, um item; `enchantment`, um id de encantamento; `cost` acima de 0, predefinição 1                                                                                                                                                         |
| `enderio:slicensplice` | Slice'n'Splice | `input`, seis itens; `output`, um item; `energy` acima de 0                                                                                                                                                                                       |

Um item escreve-se como em `stack`, ou como um nome de dicionário de minérios que começa por `#`. Uma entrada com uma contagem errada, um item ou encantamento desconhecido, ou um nome de minério sem itens é registada e saltada antes de o Ender IO a ver, porque o Ender IO interrompe o jogo perante uma receita que não consegue ler a esta altura. O Enchanter identifica uma receita pela sua entrada, por isso uma receita acrescentada cuja entrada já é usada por uma receita do Ender IO substitui essa receita; um recarregamento repõe-na.

### Máquinas do Thermal Expansion

As pontes do Thermal Expansion só carregam quando o Thermal Expansion está instalado. As suas entradas `add` nomeiam como chaves os argumentos do método de receita da própria máquina, e uma entrada `remove` tira uma receita do mapa ativo da máquina.

```json
{
  "bridge": "thermalexpansion:pulverizer",
  "remove": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel" }
  ],
  "add": [
    { "energy": 4000, "input": "minecraft:iron_ore", "output": "mypack:iron_dust", "secondary": "minecraft:gravel", "chance": 10 }
  ]
}
```

| Ponte                                 | Máquina                      | Chaves da entrada                                                                                                                                                                               |
| ------------------------------------- | ---------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `thermalexpansion:pulverizer`         | Pulverizer                   | `energy`, inteiro; `input`, um item; `output`, um item; `secondary`, um item, opcional; `chance`, inteiro, opcional                                                                             |
| `thermalexpansion:sawmill`            | Sawmill                      | `energy`, inteiro; `input`, um item; `output`, um item; `secondary`, um item, opcional; `chance`, inteiro, opcional                                                                             |
| `thermalexpansion:furnace`            | Redstone Furnace             | `energy`, inteiro; `input`, um item; `output`, um item                                                                                                                                          |
| `thermalexpansion:furnace_pyrolysis`  | Pyrolyzer                    | `energy`, inteiro; `input`, um item; `output`, um item; `creosote`, inteiro                                                                                                                     |
| `thermalexpansion:charger`            | Charger                      | `energy`, inteiro; `input`, um item; `output`, um item                                                                                                                                          |
| `thermalexpansion:smelter`            | Induction Smelter            | `energy`, inteiro; `primaryInput`, um item; `secondaryInput`, um item; `primaryOutput`, um item; `secondaryOutput`, um item, opcional; `secondaryChance`, inteiro, opcional                     |
| `thermalexpansion:insolator`          | Phytogenic Insolator         | `energy`, inteiro; `primary`, um item; `secondary`, um item; `output`, um item; `water`, inteiro, opcional; `byproduct`, um item, opcional; `chance`, inteiro, opcional; `type`, enum, opcional |
| `thermalexpansion:crucible`           | Magma Crucible               | `energy`, inteiro; `input`, um item; `output`, um fluido                                                                                                                                        |
| `thermalexpansion:brewer`             | Alchemical Imbuer            | `energy`, inteiro; `input`, um item; `inputFluid`, um fluido; `outputFluid`, um fluido                                                                                                          |
| `thermalexpansion:compactor_plate`    | Compactor (plate)            | `energy`, inteiro; `input`, um item; `output`, um item; `mode`, enum                                                                                                                            |
| `thermalexpansion:compactor_coin`     | Compactor (coin)             | `energy`, inteiro; `input`, um item; `output`, um item; `mode`, enum                                                                                                                            |
| `thermalexpansion:compactor_gear`     | Compactor (gear)             | `energy`, inteiro; `input`, um item; `output`, um item; `mode`, enum                                                                                                                            |
| `thermalexpansion:transposer_fill`    | Fluid Transposer (fill)      | `energy`, inteiro; `input`, um item; `output`, um item; `fluid`, um fluido; `reversible`, booleano                                                                                              |
| `thermalexpansion:transposer_extract` | Fluid Transposer (extract)   | `energy`, inteiro; `input`, um item; `output`, um item; `fluid`, um fluido; `chance`, inteiro; `reversible`, booleano                                                                           |
| `thermalexpansion:centrifuge`         | Centrifuge                   | `energy`, inteiro; `input`, um item; `output`, uma lista de itens; `chance`, uma lista de inteiros, opcional; `fluid`, um fluido                                                                |
| `thermalexpansion:centrifuge_mobs`    | Centrifuge (mobs)            | `energy`, inteiro; `input`, um item; `output`, uma lista de itens; `chance`, uma lista de inteiros; `fluid`, um fluido                                                                          |
| `thermalexpansion:refinery`           | Fractionating Still          | `energy`, inteiro; `input`, um fluido; `output`, um fluido; `item`, um item, opcional; `chance`, inteiro, opcional                                                                              |
| `thermalexpansion:refinery_potion`    | Fractionating Still (potion) | `energy`, inteiro; `input`, um fluido; `output`, um fluido                                                                                                                                      |
| `thermalexpansion:enchanter`          | Arcane Ensorcellator         | `energy`, inteiro; `primaryInput`, um item; `secondaryInput`, um item; `output`, um item; `experience`, inteiro; `type`, enum                                                                   |
| `thermalexpansion:factorizer`         | Pneumatic Servo              | `input`, um item; `output`, um item; `reverse`, booleano                                                                                                                                        |
| `thermalexpansion:factorizer_reverse` | Pneumatic Servo (reverse)    | `input`, um item; `output`, um item; `reverse`, booleano                                                                                                                                        |
| `thermalexpansion:reactant`           | Reactant Dynamo              | `reactant`, um item; `fluid`, um fluido; `energy`, inteiro                                                                                                                                      |
| `thermalexpansion:reactant_elemental` | Reactant Dynamo (elemental)  | `reactant`, um item; `fluid`, um fluido; `energy`, inteiro                                                                                                                                      |

Uma entrada `remove` corresponde por `input` e `output`, e as pontes Reactant removem só por `input` (`reactant`). As chaves marcadas como opcionais podem ficar de fora; todas as outras são obrigatórias.

A ponte `thermalexpansion_native` chega a uma máquina do Thermal Expansion pelo nome e não por uma classe, por isso a ponte nomeia uma `machine` em vez de `class`, `add` e `list`. O ficheiro de ponte do Magmatic Dynamo define `"id": "thermalexpansion:magmatic"`, `"requires": ["thermalexpansion"]`, `"adapter": "thermalexpansion_native"` e `"machine": "magmatic"`; o seu ficheiro machine_recipes lê-se assim.

```json
{
  "bridge": "thermalexpansion:magmatic",
  "remove": [
    { "input": "lava" }
  ],
  "add": [
    { "input": "creosote", "energy": 120000 }
  ]
}
```

| Máquina                | O que contém                                                         | Chaves de adição                                                |
| ---------------------- | -------------------------------------------------------------------- | --------------------------------------------------------------- |
| `extruder_igneous`     | Receitas do Igneous Extruder                                         | `energy`, `output`, `hot`, `cold`                               |
| `extruder_sedimentary` | Receitas do Sedimentary Extruder                                     | `energy`, `output`, `hot`, `cold`                               |
| `precipitator`         | Receitas do Precipitator                                             | `energy`, `output`, `input`                                     |
| `fisher`               | Saídas de pesca do Fisher, com peso                                  | `output`, `weight`                                              |
| `steam`                | Combustíveis de item para o Steam Dynamo                             | `input`, `energy`                                               |
| `enervation`           | Combustíveis de item para o Enervation Dynamo                        | `input`, `energy`                                               |
| `numismatic`           | Combustíveis de item para o Numismatic Dynamo                        | `input`, `energy`                                               |
| `lapidary`             | Combustíveis de gema para o Lapidary Dynamo                          | `input`, `energy`                                               |
| `gourmand`             | Combustíveis de comida para o Gourmand Dynamo                        | `input`, `energy`                                               |
| `magmatic`             | Combustíveis de fluido para o Magmatic Dynamo                        | `input`, `energy`                                               |
| `compression`          | Combustíveis de fluido para o Compression Dynamo                     | `input`, `energy`                                               |
| `coolant`              | Refrigerantes, cada um com um valor de RF e um fator                 | `input`, `rf`, `factor`                                         |
| `fisher_bait`          | Iscos para o Fisher, cada um com um multiplicador                    | `input`, `multiplier`                                           |
| `tapper_fertilizer`    | Fertilizantes para o Tapper, cada um com um multiplicador            | `input`, `multiplier`                                           |
| `xp_collector`         | Catalisadores para o XP Collector, cada um com XP e um fator         | `input`, `xp`, `factor`                                         |
| `diffuser`             | Reagentes para o Diffuser, cada um com um amplificador e uma duração | `input`, `amplifier`, `duration`                                |
| `tapper_item`          | Saída de fluido para um item de entrada                              | `input`, `output` (um fluido)                                   |
| `tapper_block`         | Saída de fluido para um bloco de entrada                             | `input`, `output` (um fluido)                                   |
| `tapper_tree`          | Blocos de tronco e de folha que o Tapper lê de uma árvore            | `log`, `leaf` (um bloco como `modid:name` ou `modid:name:meta`) |

Uma entrada `remove` corresponde por `input` (`output` para `fisher`, `log` para `tapper_tree`). Um recarregamento repõe os valores originais. A última entrada de `fisher` e a última entrada de `tapper_tree` não podem ser retiradas, porque o Thermal Expansion interromperia o jogo; o RDPL regista-o e mantém essa entrada.

### Entalhe do Chisel

O adaptador `chisel_native` edita os grupos de entalhe do Chisel, os conjuntos de blocos que o Chisel transforma uns nos outros. A ponte `chisel:carving` só carrega quando o Chisel está instalado. As suas entradas são de dois tipos: uma por grupo, que tem um nome e nenhuma saída, e uma por variante, que tem uma saída e nenhum nome. Uma entrada `remove` nomeia, portanto, um grupo ou uma variante. O Chisel guarda os grupos em vários índices ligados, por isso o RDPL só os altera através das chamadas do próprio Chisel.

```json
{
  "bridge": "chisel:carving",
  "remove": [
    { "input": "#cobblestone" },
    { "output": "minecraft:stonebrick:1" }
  ],
  "add": [
    { "group": "mypack_marble", "output": "minecraft:stone:3" },
    { "group": "cobblestone", "output": "minecraft:glass", "order": 40 }
  ]
}
```

| Chave da entrada | Onde   | Valor                    | O que faz                                                                                      |
| ---------------- | ------ | ------------------------ | ---------------------------------------------------------------------------------------------- |
| `input`          | remove | `#<nome do grupo>`       | Remove o grupo inteiro com as suas variantes                                                   |
| `output`         | remove | item                     | Remove essa variante de todos os grupos que a têm                                              |
| `group`          | add    | texto, obrigatório       | O nome do grupo. Um grupo que não existe é criado                                              |
| `output`         | add    | item, opcional           | A variante a pôr no grupo. Se ficar de fora, a entrada só cria um grupo vazio                  |
| `order`          | add    | número inteiro, opcional | Onde a variante fica na ordenação do grupo. A predefinição é a ordem mais alta do grupo mais 1 |

Uma adição é recusada e registada quando o grupo já existe e não se dá `output`, ou quando o grupo já tem esse item. O Chisel não retira variantes de um grupo criado a partir de um nome do dicionário de minérios, por isso remover de um desses grupos regista a recusa do próprio Chisel. Um recarregamento desfaz cada adição e cada remoção.

### Fusão do Draconic Evolution

O adaptador `draconicevolution_native` edita as receitas de Fusion Crafting. A ponte `draconicevolution:fusion` só carrega quando o Draconic Evolution está instalado. Cada receita de fusão é uma entrada: as suas entradas são o catalisador e os ingredientes, e a sua saída é o resultado. A estrutura do Energy Core não faz parte dela.

```json
{
  "bridge": "draconicevolution:fusion",
  "remove": [
    { "output": "draconicevolution:draconic_core" }
  ],
  "add": [
    { "output": "minecraft:diamond 2", "catalyst": "minecraft:diamond", "ingredients": ["#gemEmerald", "minecraft:gold_ingot"], "energy": 20000, "tier": 1 }
  ]
}
```

| Chave da entrada | Onde   | Valor                                  | O que faz                                                                              |
| ---------------- | ------ | -------------------------------------- | -------------------------------------------------------------------------------------- |
| `input`          | remove | item ou `#<nome de minério>`           | Encontra o catalisador ou qualquer ingrediente                                         |
| `output`         | remove | item                                   | Encontra o resultado. Dê as duas chaves para encontrar ambos                           |
| `output`         | add    | item, obrigatório                      | O resultado                                                                            |
| `catalyst`       | add    | item, obrigatório                      | O item do injetor central                                                              |
| `ingredients`    | add    | lista de itens ou `#<nome de minério>` | Um ou mais itens para os injetores exteriores. Um nome de minério sem itens é recusado |
| `energy`         | add    | número inteiro, 0 ou mais              | A energia que cada ingrediente custa                                                   |
| `tier`           | add    | número inteiro de 0 a 3, opcional      | `0` é básico e `3` é caótico. A predefinição é `0`                                     |

O próprio teste do Draconic Evolution ainda pode recusar uma receita, por exemplo quando tem ingredientes a mais, e a recusa fica registada. Um recarregamento repõe o que foi removido e larga o que foi acrescentado.

### Laser drill do Industrial Foregoing

O adaptador `industrialforegoing_native` edita o que o Laser Drill extrai. A ponte `industrialforegoing:laser_drill` só carrega quando o Industrial Foregoing está instalado. Cada entrada é uma raridade de um minério: a saída é o minério, e não há entradas. Depois de cada alteração o RDPL reconstrói as tabelas por nível da broca da mesma forma que o Industrial Foregoing.

```json
{
  "bridge": "industrialforegoing:laser_drill",
  "remove": [
    { "output": "minecraft:coal_ore" }
  ],
  "add": [
    { "output": "minecraft:diamond_ore", "lens": 3, "weight": 4, "minY": 5, "maxY": 40, "whitelist": ["minecraft:plains"] }
  ]
}
```

| Chave da entrada | Onde   | Valor                                     | O que faz                                                                                                                                  |
| ---------------- | ------ | ----------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `output`         | remove | item ou `#<nome de minério>`              | Remove todas as raridades desse minério                                                                                                    |
| `output`         | add    | item ou `#<nome de minério>`, obrigatório | O minério. Um nome do dicionário de minérios usa a sua primeira entrada                                                                    |
| `lens`           | add    | número inteiro de 0 a 32767, obrigatório  | A lente, pelo seu valor de metadados, que o extrai. Se o minério já tiver uma entrada, o Industrial Foregoing mantém a lente dessa entrada |
| `weight`         | add    | número inteiro, 1 ou mais, obrigatório    | A probabilidade face aos outros minérios à mesma altura                                                                                    |
| `minY`           | add    | número inteiro de 0 a 255, obrigatório    | A altura mais baixa a que se encontra                                                                                                      |
| `maxY`           | add    | número inteiro de 0 a 255, obrigatório    | A altura mais alta. `minY` não pode estar acima dela                                                                                       |
| `whitelist`      | add    | lista de ids de bioma, opcional           | Os biomas em que se encontra. Se ficar de fora, qualquer bioma                                                                             |
| `blacklist`      | add    | lista de ids de bioma, opcional           | Os biomas em que não se encontra. Um id de bioma que não existe recusa a entrada                                                           |

Um recarregamento repõe as raridades removidas no seu lugar e larga as acrescentadas.

### Máquinas do Applied Energistics 2

As pontes do Applied Energistics 2 só carregam quando o Applied Energistics 2 está instalado. `appliedenergistics2:charger` é uma ponte simples. O Grinder e o Inscriber passam pelo adaptador `appliedenergistics2_native`, por isso os seus ficheiros de ponte nomeiam uma `machine` (`grinder` ou `inscriber`) em vez de `class`, `add` e `list`.

```json
{
  "bridge": "appliedenergistics2:grinder",
  "remove": [
    { "input": "minecraft:gravel" }
  ],
  "add": [
    { "input": "minecraft:stick", "output": "minecraft:planks 0*2", "turns": 4, "optional": "minecraft:gravel", "optional_chance": 0.3 }
  ]
}
```

| Ponte                           | Máquina   | Chaves da entrada                                                                                                                                                                     |
| ------------------------------- | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `appliedenergistics2:charger`   | Charger   | `item`, um item; `rate`, um número, que o Applied Energistics 2 limita a 16000                                                                                                        |
| `appliedenergistics2:grinder`   | Grinder   | `input`, um item; `output`, um item; `turns`, número inteiro, predefinição 8; `optional`, um item, opcional; `optional_chance`; `second_optional`, um item, opcional; `second_chance` |
| `appliedenergistics2:inscriber` | Inscriber | `type`, `inscribe` ou `press`; `input`, uma lista de itens ou nomes de minérios; `output`, um item; `top`, um item; `bottom`, um item                                                 |

Uma entrada `remove` do Charger usa `input`, o item, e mais nada, já que o carregador só guarda uma taxa para cada item. Acrescentar um item que já tem taxa muda a taxa, e um recarregamento não repõe a taxa antiga. O Grinder e o Inscriber fazem corresponder uma entrada `remove` por `input` e `output`, e o `input` do Inscriber também aceita um nome de minério que começa por `#`. Um `add` do Inscriber precisa de pelo menos um de `top` e `bottom`. O Grinder regista `already has a recipe` quando a entrada já está ocupada.

Uma receita do Inscriber removida continua nas listas de entradas aceites e de itens opcionais do Applied Energistics 2, porque a sua API não as consegue limpar. A própria receita deixa de correr.

### Máquinas do Forestry

As pontes do Forestry só carregam quando o Forestry está instalado. A maioria recebe a receita ou o combustível de uma máquina como argumentos da sua própria chamada `add`, por isso uma entrada nomeia esses argumentos como chaves. Uma entrada `remove` faz correspondência pela entrada e pela saída de uma receita, e `{ "all": true }` limpa a máquina.

```json
{
  "bridge": "forestry:carpenter",
  "remove": [
    { "output": "minecraft:paper" }
  ],
  "add": [
    {
      "packagingTime": 50,
      "liquid": "water 250",
      "box": "minecraft:paper",
      "product": "minecraft:book",
      "materials": { "rows": ["PP", "P "], "key": { "P": "#paper" } }
    }
  ]
}
```

| Ponte                          | Máquina                          | Chaves da entrada                                                                                                     |
| ------------------------------ | -------------------------------- | --------------------------------------------------------------------------------------------------------------------- |
| `forestry:carpenter`           | Carpenter                        | `packagingTime`, int; `liquid`, um fluido, opcional; `box`, um item; `product`, um item; `materials`, um `pattern`    |
| `forestry:centrifuge`          | Centrifuge                       | `timePerItem`, int; `resource`, um item; `products`, um `map:stack:float` de itens para probabilidades                |
| `forestry:fabricator`          | Thermionic Fabricator            | `plan`, um item; `molten`, um fluido; `result`, um item; `pattern`, um `pattern`                                      |
| `forestry:fabricator_smelting` | Thermionic Fabricator (fusão)    | `resource`, um item; `molten`, um fluido; `meltingPoint`, int                                                         |
| `forestry:fermenter`           | Fermenter                        | `resource`, um item; `fermentationValue`, int; `modifier`, float; `output`, um fluido; `liquid`, um fluido, opcional  |
| `forestry:moistener`           | Moistener                        | `resource`, um item; `product`, um item; `timePerItem`, int                                                           |
| `forestry:squeezer`            | Squeezer                         | `timePerItem`, int; `resources`, um item; `liquid`, um fluido; `remnants`, um item, opcional; `chance`, int, opcional |
| `forestry:still`               | Still                            | `timePerUnit`, int; `input`, um fluido; `output`, um fluido                                                           |
| `forestry:hygroregulator`      | Hygroregulator                   | `resource`, um fluido; `transferTime`, int; `tempChange`, float; `humidChange`, float                                 |
| `forestry:squeezer_container`  | Squeezer (contentores)           | `container`, um item; `time`, int; `remnants`, um item; `chance`, float                                               |
| `forestry:fermenter_fuel`      | Combustível do Fermenter         | `item`, um item; `fermentPerCycle`, int; `burnDuration`, int                                                          |
| `forestry:moistener_resource`  | Recursos do Moistener            | `item`, um item; `product`, um item; `stage`, int; `moistenerValue`, int                                              |
| `forestry:rain_substrate`      | Substratos do Rainmaker          | `item`, um item; `duration`, int, opcional; `speed`, float                                                            |
| `forestry:bronze_engine_fuel`  | Combustível do Bronze Engine     | `fluid`, um nome de fluido; `powerPerCycle`, int; `burnDuration`, int; `dissipationMultiplier`, int                   |
| `forestry:copper_engine_fuel`  | Combustível do Copper Engine     | `fuel`, um item; `powerPerCycle`, int; `burnDuration`, int                                                            |
| `forestry:generator_fuel`      | Combustível do Electrical Engine | `fuel`, um fluido; `eu`, int; `rate`, int                                                                             |

O Carpenter e o Fabricator recebem a sua grelha como `pattern`. Os padrões não aceitam flag de espelhamento, e o Forestry rejeita um ingrediente alternativo com `|`, por isso cada alternativa se escreve como nome de dicionário de minérios. No Carpenter, `liquid` pode ficar de fora. O `remnants` e o `chance` do Squeezer vão juntos: dá-os os dois ou nenhum. Uma entrada `rain_substrate` sem `duration` é um substrato reverso que o Rainmaker usa como carga de dissipação predefinida. Em `bronze_engine_fuel` o fluido escreve-se só pelo nome, como `water`, e uma entrada `remove` nomeia-o da mesma forma. As entradas predefinidas de `generator_fuel` usam uma pilha de 1 mB, por isso um pack escreve `"bio.ethanol 1"` para o seu combustível.

O Hygroregulator e as pontes de combustível que não têm produto não têm `output` para fazer correspondência, por isso uma entrada `remove` para elas dá só `input`.

Um `remove` salta a remoção própria do Forestry, por isso o Still e o Fermenter guardam o fluido de uma receita removida nas suas listas de fluidos aceites, e o tanque continua a aceitá-lo. Uma máquina que a configuração do Forestry desativa não tem lista de receitas, e a sua ponte regista que não a consegue encontrar. As listas de combustível são preenchidas durante a pré-inicialização do Forestry, por isso uma ponte só as altera depois disso.

### Máquinas do IndustrialCraft 2

O IndustrialCraft 2 existe em duas versões que partilham o id de mod `ic2`, a experimental e o IndustrialCraft 2 Classic, e o código das suas máquinas é diferente. As pontes da versão experimental descritas aqui levam a entrada `class:` de [Opções de pacotes](02-how-packs-work.md#opções-de-pacotes) no seu `requires`, por isso ficam inativas sob o Classic. As pontes do Classic estão na secção seguinte.

```json
{
  "bridge": "ic2:macerator",
  "remove": [
    { "input": "minecraft:iron_ore" }
  ],
  "add": [
    {
      "input": "minecraft:cobblestone*2",
      "metadata": "{}",
      "replace": false,
      "outputs": ["minecraft:gravel"]
    }
  ]
}
```

Um `input` escreve-se como `modid:item@meta*quantidade`, `OreDict:nome*quantidade` ou, para um fluido, `Fluid:nome*quantidade`. Deixar de fora `@meta` quer dizer metadados 0, e `@*` corresponde a qualquer metadado. O `metadata` é um texto na forma de um compound NBT, como `{minHeat:1000}`, e `{}` quando a máquina não precisa de nenhum. Com `replace` a `true`, uma receita existente para o mesmo `input` é substituída. Um item desconhecido é registado e a entrada é saltada.

| Ponte                        | Máquina                         | Chaves da entrada                                                                                      |
| ---------------------------- | ------------------------------- | ------------------------------------------------------------------------------------------------------ |
| `ic2:macerator`              | Macerator                       | `input`, `metadata`, `replace`, `outputs`, uma lista de itens                                          |
| `ic2:extractor`              | Extractor                       | `input`, `metadata`, `replace`, `outputs`                                                              |
| `ic2:compressor`             | Compressor                      | `input`, `metadata`, `replace`, `outputs`                                                              |
| `ic2:centrifuge`             | Thermal Centrifuge              | `input`, `metadata` com `minHeat`, `replace`, `outputs`                                                |
| `ic2:block_cutter`           | Block Cutter                    | `input`, `metadata` com `hardness`, `replace`, `outputs`                                               |
| `ic2:blast_furnace`          | Blast Furnace                   | `input`, `metadata` com `fluid` e `duration`, `replace`, `outputs`                                     |
| `ic2:metal_former_extruding` | Metal Former (extruding)        | `input`, `metadata`, `replace`, `outputs`                                                              |
| `ic2:metal_former_cutting`   | Metal Former (cutting)          | `input`, `metadata`, `replace`, `outputs`                                                              |
| `ic2:metal_former_rolling`   | Metal Former (rolling)          | `input`, `metadata`, `replace`, `outputs`                                                              |
| `ic2:ore_washing`            | Ore Washing Plant               | `input`, `metadata` com `amount`, `replace`, `outputs`                                                 |
| `ic2:canner_bottle`          | Canning Machine (filling)       | `container`, `fill`, ambos escritos como um `input`; `output`, um item                                 |
| `ic2:canner_enrich`          | Canning Machine (enriching)     | `fluid`, um fluido; `additive`, escrito como um `input`; `output`, um fluido                           |
| `ic2:fermenter`              | Fermenter                       | `input`, um nome de fluido; `inputAmount`; `heat`; `output`, um nome de fluido; `outputAmount`         |
| `ic2:electrolyzer`           | Electrolyzer                    | `input`, um nome de fluido; `inputAmount`; `euPerTick`; `ticksNeeded`; `outputs`, uma lista de objetos |
| `ic2:semi_fluid_generator`   | Semifluid Generator             | `fluidName`; `energyPerMb`; `energyPerTick`                                                            |
| `ic2:fluid_heat_generator`   | Liquid Fuel Firebox             | `fluidName`; `amount`; `heat`                                                                          |
| `ic2:liquid_heatup`          | Liquid Heat Exchanger (heating) | `fluidName`, o fluido frio; `fluidOutput`; `huPerMB`                                                   |
| `ic2:liquid_cooldown`        | Liquid Heat Exchanger (cooling) | `fluidName`, o fluido quente; `fluidOutput`; `huPerMB`                                                 |
| `ic2:matter_amplifier`       | Mass Fabricator amplifiers      | `input`, `amplification`, `metadata`, `replace`                                                        |
| `ic2:recycler_blacklist`     | Recycler blacklist              | `input`                                                                                                |
| `ic2:recycler_whitelist`     | Recycler whitelist              | `input`                                                                                                |
| `ic2:scrapbox_drops`         | Scrap Box drops                 | `drop`, um item; `weight`, um número relativo aos outros itens largados                                |

Os `outputs` do Electrolyzer são objetos com `fluidName`, `fluidAmount` e `tankDirection`, um nome de lado; é o tipo `objects` da tabela de tipos de argumentos em [Receitas de máquinas](#receitas-de-máquinas). Uma entrada `remove` faz correspondência por `input` e `output` quando a lista da máquina tem os dois. O Fermenter, o Electrolyzer, os combustíveis de fluido, o heat exchanger e as listas do Recycler não têm output para fazer correspondência, por isso as suas entradas `remove` dão só `input`, e os amplificadores do Mass Fabricator funcionam da mesma forma. Os drops da Scrap Box fazem correspondência por `output`, o item. As máquinas que guardam uma cache de receitas, desde o Macerator até às listas do Recycler, são atualizadas depois de uma alteração, como se mostra em `refresh` acima, por isso uma receita removida deixa de funcionar logo. Dê as chaves de metadados que a tabela lista: uma receita do Blast Furnace com `{}` tem `fluid` e `duration` a 0 e nunca corre.

O IndustrialCraft 2 não tem armazenamento que uma ponte possa alterar para quatro coisas, por isso estas não têm ponte: as receitas do Recycler em si (use as duas listas acima), as máquinas que esvaziam e enchem recipientes de fluido, a fornalha (lê as receitas de fornalha do vanilla, ver [Receitas de fornalha e combustíveis](#receitas-de-fornalha-e-combustíveis)), e as receitas avançadas de crafting, que são receitas da mesa de crafting.

Os drops da Scrap Box não têm refresh. Depois de uma remoção, os drops restantes mantêm os limites de chance que tinham, por isso o drop seguinte fica com a parte de chance do drop removido.

### Máquinas do IndustrialCraft 2 Classic

As pontes do Classic só carregam sob o IndustrialCraft 2 Classic, que reconhecem pela entrada `class:` do seu `requires`. Cada entrada de `add` precisa de um `id`, um nome à sua escolha para a receita; um duplicado recebe um sufixo. A máquina de enlatar e o seu combustível passam pelo adaptador `ic2classic_native`, por isso os seus ficheiros de ponte nomeiam um `machine` no lugar de `class`, `add` e `list`.

```json
{
  "bridge": "ic2classic:macerator",
  "remove": [
    { "input": "minecraft:redstone_ore" }
  ],
  "add": [
    {
      "id": "pack_gravel",
      "input": { "stack": "minecraft:cobblestone", "amount": 2 },
      "output": "minecraft:gravel"
    }
  ]
}
```

| Ponte                               | Máquina                    | Chaves da entrada                                                                                                      |
| ----------------------------------- | -------------------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `ic2classic:macerator`              | Macerator                  | `id`; `input`, um objeto com `stack` e `amount`; `output`, um item                                                     |
| `ic2classic:compressor`             | Compressor                 | `id`, `input`, `output`                                                                                                |
| `ic2classic:extractor`              | Extractor                  | `id`, `input`, `output`                                                                                                |
| `ic2classic:sawmill`                | Sawmill                    | `id`, `input`, `output`                                                                                                |
| `ic2classic:massfab_amplifier`      | Mass Fabricator amplifiers | `input`, um item; `amplification`, inteiro; `id`, opcional; a saída de matéria UU é acrescentada pelo IC2 Classic      |
| `ic2classic:recycler`               | Recycler                   | `id`, `input`, `output`                                                                                                |
| `ic2classic:electrolyzer_charge`    | Electrolyzer (charging)    | `id`; `input`, um item; `output`, um item; `energy`, inteiro                                                           |
| `ic2classic:electrolyzer_discharge` | Electrolyzer (discharging) | `id`, `input`, `output`, `energy`                                                                                      |
| `ic2classic:fluid_generator`        | Fluid Generator            | `fluid`, um nome de fluido; `burnTicks`, inteiro; `euPerTick`, um número                                               |
| `ic2classic:rare_earth`             | Rare Earth Extractor       | `value`, um número; `items`, uma lista de itens                                                                        |
| `ic2classic:scrapbox`               | Scrap Box drops            | `drop`, um item; `chance`, um número                                                                                   |
| `ic2classic:canner`                 | Canning Machine            | `container`, um item; `input`, um item ou um nome de minério que começa por `#`; `output`, um item; `amount`, opcional |
| `ic2classic:canner_fuel`            | Canning Machine fuel       | `item`, um item; `amount`, bónus opcional, predefinição 0; `multiplier`, opcional, predefinição 0                      |

Nas pontes de máquinas, uma entrada `remove` faz correspondência por `input` e `output`. O Fluid Generator e o Rare Earth Extractor dão só `input`, e a Scrap Box dá `output`. Um `remove` do Recycler não pode impedir um item de ser reciclado, porque os itens sem receita caem para sucata na própria máquina. Uma receita do Electrolyzer que funciona nos dois sentidos fica nas duas pontes como uma só entrada, por isso removê-la de uma ponte deixa o outro sentido. Depois de uma alteração da Scrap Box, a ponte recalcula ela própria as chances dos drops.

O IndustrialCraft 2 Classic não tem ponte para a fornalha (lê as receitas de fornalha do vanilla), para as receitas avançadas de crafting (são receitas da mesa de crafting), para o registo de valores de scanner de minérios nem para o registo de teletransportadores, e nenhum deles é uma lista de receitas de máquinas.

### Máquinas do Extra Utilities 2

As pontes do Extra Utilities 2 só carregam quando o Extra Utilities 2 está instalado. A fornalha, o triturador, o encantador e o ressonador são pontes simples. Os dez geradores passam pelo adaptador `extrautils2_native`, e cada ficheiro de ponte nomeia o gerador como o seu `machine`.

```json
{
  "bridge": "extrautils2:crusher",
  "remove": [
    { "input": "minecraft:blaze_rod" }
  ],
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:gold_nugget 0*9", "secondary": "minecraft:gravel", "chance": 0.25 }
  ]
}
```

| Ponte                              | Máquina               | Chaves da entrada                                                                                      |
| ---------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------ |
| `extrautils2:furnace`              | Furnace               | `input`, um item; `output`, um item                                                                    |
| `extrautils2:crusher`              | Crusher               | `input`, `output`; `secondary`, um item, opcional; `chance`, opcional, deixado de fora com `secondary` |
| `extrautils2:enchanter`            | Enchanter             | `input`, `output`; `lapis`, inteiro; `energy`, inteiro; `gem`, um nome de minério                      |
| `extrautils2:resonator`            | Resonator             | `input`, `output`; `energy`, inteiro; `ownerTag`, `true` ou `false`                                    |
| `extrautils2:generator_tnt`        | TNT Generator         | `input`, um item; `energy`, RF total; `rate`, RF por tick, opcional                                    |
| `extrautils2:generator_pink`       | Pink Generator        | `input`, `energy`, `rate?`                                                                             |
| `extrautils2:generator_netherstar` | Nether Star Generator | `input`, `energy`, `rate?`                                                                             |
| `extrautils2:generator_ender`      | Ender Generator       | `input`, `energy`, `rate?`                                                                             |
| `extrautils2:generator_dragon`     | Dragon Generator      | `input`, `energy`, `rate?`                                                                             |
| `extrautils2:generator_ice`        | Ice Generator         | `input`, `energy`, `rate?`                                                                             |
| `extrautils2:generator_death`      | Death Generator       | `input`, `energy`, `rate?`                                                                             |
| `extrautils2:generator_lava`       | Lava Generator        | `energy`, `rate`; `fluid`, um nome de fluido; `amount`, em milibaldes                                  |
| `extrautils2:generator_redstone`   | Redstone Generator    | `energy`, `rate`; `item`, um item ou um nome de minério; `count`; `fluid`; `amount`                    |
| `extrautils2:generator_slime`      | Slime Generator       | `energy`, `rate`; `item`; `count`; `item2`, um item com a sua contagem                                 |

O primeiro grupo de geradores aceita um item queimável. O seu tempo de combustão é `energy` dividido por `rate`, e um `rate` deixado de fora é a energia dividida por 400, com um mínimo de 1. O Ice Generator aceita também neve, pois a neve é um dos seus combustíveis. Os últimos três geradores levam uma receita com as entradas mostradas, e uma chave que a máquina não tem é recusada. Uma entrada `remove` corresponde ao item, ou, no Crusher, a `input` e `output`. As receitas integradas da Furnace espelham a fundição do vanilla, por isso um `remove` em `extrautils2:furnace` nunca as corresponde: remova essas através da fundição do vanilla (ver [Receitas de fornalha e combustíveis](#receitas-de-fornalha-e-combustíveis)), e use a ponte só para acrescentar receitas exclusivas da fornalha. A receita por defeito do Pink Generator não tem entradas listadas, por isso um `remove` nunca a retira. A ponte do Enchanter só abre depois de o Extra Utilities 2 ter preparado as suas máquinas, e os geradores e as outras máquinas repõem uma receita removida no seu lugar antigo num recarregamento.

Seis geradores não têm ponte. Os geradores de fornalha, de sobrevivência e de sobrecarga usam os tempos de combustão do vanilla, que mudam através de um handler de combustível do Forge. Os geradores de poção, de encantamento e culinário calculam a sua saída a partir da stack, por isso não existe lista de receitas para eles.

A ponte de Grid Power (`extrautils2:grid_power`) define o multiplicador de energia e a escala de um gerador passivo. Cada entrada nomeia um `generator`, um dos tipos de gerador passivo do Extra Utilities 2, comparado sem distinguir maiúsculas. Dê um `multiplier`, um `scaling` ou os dois. A energia base e o nível de energia de fecho não podem ser alterados. Esta ponte não tem `remove`: retire a entrada do ficheiro, ou o pacote inteiro, e recarregue, e os valores do gerador voltam exatamente como estavam.

```json
{
  "bridge": "extrautils2:grid_power",
  "add": [
    { "generator": "dragon", "multiplier": "solar" },
    { "generator": "netherstar", "scaling": [80, 0.66, 160, 0.5] }
  ]
}
```

| Chave        | Obrigatório                     | Valor            | Predefinição            | O que faz                                                                                                            |
| ------------ | ------------------------------- | ---------------- | ----------------------- | -------------------------------------------------------------------------------------------------------------------- |
| `generator`  | Sim                             | Texto            | nenhum                  | O tipo de gerador passivo. O erro lista os nomes aceites.                                                            |
| `multiplier` | Um de `multiplier` ou `scaling` | Número ou texto  | O valor antes do pacote | Um número de 0 a 1000000, ou um de `constant`, `solar`, `lunar` ou `wind`.                                           |
| `scaling`    | Um de `multiplier` ou `scaling` | Array de números | O valor antes do pacote | Pares de um limiar de energia (GP, de 0 a 1000000000, crescente) e um fator (de 0 a 1), como `[80, 0.66, 160, 0.5]`. |

### Botania

As pontes do Botania só carregam quando o Botania está instalado. A maioria são pontes simples que declaram as suas chaves no ficheiro de ponte. As flores especiais, as entradas do Lexicon e as páginas do Lexicon passam pelo adaptador `botania_native`, por isso os seus ficheiros de ponte nomeiam uma `machine` no lugar de `class`, `add` e `list`. Estes são os limites conhecidos:

- Remover por um `output` de item remove também as receitas do dicionário de minérios que fazem esse item.
- Remover um `output` de flor especial (Petal Apothecary) remove todas as receitas do Petal Apothecary para uma flor especial, porque os outputs correspondem sem NBT.
- Uma receita removida continua a aparecer na sua página do Lexicon.
- A infusão de mana, a alquimia e a conjuração partilham uma lista de receitas, por isso uma remoção por `output` numa ponte também remove as receitas correspondentes das outras duas.
- Uma receita cujo input é um recipiente de fluido nunca corresponde a um seletor de nome de fluido.
- Uma flor colocada cuja chave foi removida fica no mundo e não faz nada.
- As páginas de receita do Lexicon (crafting, infusão, runa, pétala, elfo) tomam a primeira receita cujo output corresponde ao item e meta da entrada, sem NBT; uma página de crafting toma um `recipe` com o id; uma página de poção toma `brew` e `bottom` como texto.

```json
{
  "bridge": "botania:apothecary",
  "remove": [
    { "output": "botania:petal 0" }
  ],
  "add": [
    { "output": "mypack:mossy_petal", "inputs": ["minecraft:cobblestone", "minecraft:vine"] }
  ]
}
```

| Ponte                      | Máquina                              | Chaves da entrada                                                                                                                                                                                                                                 |
| -------------------------- | ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `botania:apothecary`       | Petal Apothecary                     | `output`, um item; `inputs`, uma lista de ingredientes                                                                                                                                                                                            |
| `botania:brew`             | Tipos de poção                       | `brew`, um objeto com `key`, `name`, `color`, `cost` e `effects`; cada efeito tem `potion`, `duration` e `amplifier`                                                                                                                              |
| `botania:brew_recipe`      | Receitas de poção                    | `brew`, a chave de um tipo de poção; `inputs`, uma lista de ingredientes                                                                                                                                                                          |
| `botania:elven_trade`      | Elven Trade                          | `outputs`, uma lista de itens; `inputs`, uma lista de ingredientes                                                                                                                                                                                |
| `botania:flower_menu`      | Menu de flores criativo              | `key`, a chave de uma flor especial                                                                                                                                                                                                               |
| `botania:flowers`          | Flores especiais (adaptador)         | `key`; `class`, a classe da flor; `mod`, opcional, predefinição `botania`                                                                                                                                                                         |
| `botania:knowledge`        | Tipos de conhecimento do Lexicon     | `id`; `color`, um nome de cor; `autoUnlock`, `true` ou `false`                                                                                                                                                                                    |
| `botania:lexicon_category` | Categorias do Lexicon                | `name`; `icon`, um objeto com `path`; `priority`, um inteiro                                                                                                                                                                                      |
| `botania:lexicon_entry`    | Entradas do Lexicon (adaptador)      | `name`; `category`; `icon`, opcional; `priority`, opcional, `true` ou `false`; `knowledge`, opcional, um id de tipo de conhecimento                                                                                                               |
| `botania:lexicon_page`     | Páginas do Lexicon (adaptador)       | `entry`, o nome da entrada do Lexicon; `type`; `name`; `index`, opcional; `resource` para uma imagem; `recipe` para uma página de crafting; `output` para uma página de pétala, runa, infusão ou elfo; `brew` e `bottom` para uma página de poção |
| `botania:magnet_block`     | Lista negra do íman de mana (blocos) | `block`, um nome de bloco; `meta`, um inteiro                                                                                                                                                                                                     |
| `botania:magnet_item`      | Lista negra do íman de mana (itens)  | `item`, um item                                                                                                                                                                                                                                   |
| `botania:mana_alchemy`     | Alquimia de mana                     | `output`, um item; `input`, um ingrediente; `mana`, um inteiro                                                                                                                                                                                    |
| `botania:mana_conjuration` | Conjuração de mana                   | `output`, um item; `input`, um ingrediente; `mana`, um inteiro                                                                                                                                                                                    |
| `botania:mana_infusion`    | Infusão de mana                      | `output`, um item; `input`, um ingrediente; `mana`, um inteiro                                                                                                                                                                                    |
| `botania:orechid`          | Orechid                              | `ore`, um nome de minério; `weight`, um inteiro                                                                                                                                                                                                   |
| `botania:orechid_ignem`    | Orechid Ignem                        | `ore`, um nome de minério; `weight`, um inteiro                                                                                                                                                                                                   |
| `botania:pure_daisy`       | Pure Daisy                           | `input`, um estado de bloco; `output`, um estado de bloco; `time`, opcional, um inteiro                                                                                                                                                           |
| `botania:rune_altar`       | Altar de runas                       | `output`, um item; `mana`, um inteiro; `inputs`, uma lista de ingredientes                                                                                                                                                                        |

### Mesas de criação

As bancadas do ArmorPlus, a Mesa de Criação Extrema do Avaritia, a mesa do Extended Crafting e a bigorna do Better With Mods partilham um formato de receita. Cada ponte só carrega quando o seu mod está instalado. Uma receita é com forma (`pattern` e `key`) ou sem forma (`ingredients`), nunca as duas. Uma entrada `remove` tira receitas por `output` ou `input`; `{ "all": true }` não é permitido nestas pontes. Um recarregamento repõe o que foi removido e larga o que foi acrescentado.

```json
{
  "bridge": "avaritia:extreme_crafting",
  "remove": [
    { "output": "avaritia:resource" }
  ],
  "add": [
    { "pattern": ["XXX", "X X", "XXX"], "key": { "X": "minecraft:gold_ingot" }, "output": "minecraft:gold_block 0*2" },
    { "ingredients": ["minecraft:stone", "#ingotIron"], "output": "minecraft:diamond" }
  ]
}
```

| Chave         | Onde   | Valor                                                             | O que faz                                                                                                                                                                                              |
| ------------- | ------ | ----------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `input`       | remove | item ou `#<nome de minério>`                                      | Aceita qualquer ingrediente                                                                                                                                                                            |
| `output`      | remove | item                                                              | Aceita o resultado                                                                                                                                                                                     |
| `output`      | add    | item como `mod:item meta*count`, obrigatório                      | O resultado e a sua quantidade                                                                                                                                                                         |
| `pattern`     | add    | lista de linhas                                                   | A grelha com forma, uma string por linha, um espaço para uma ranhura vazia; todas as linhas do mesmo comprimento e dentro do tamanho da mesa                                                           |
| `key`         | add    | objeto de nomes de um carácter para itens ou `#<nome de minério>` | O que cada carácter da grelha quer dizer; cada chave tem de ser usada. Um nome de minério sem itens é recusado                                                                                         |
| `ingredients` | add    | lista de itens ou `#<nome de minério>`                            | As entradas sem forma, no máximo tantas como ranhuras tem a mesa                                                                                                                                       |
| `mirrored`    | add    | `true` ou `false`, opcional                                       | Se o padrão espelhado também encaixa; predefinição `true`. O ArmorPlus encaixa nos dois sentidos seja o que for que isto diga                                                                          |
| `tier`        | add    | número inteiro de 0 a 4, opcional                                 | Só Extended Crafting: `1` Básica, `2` Avançada, `3` Elite, `4` Ultimate; `0`, a predefinição, encaixa em qualquer mesa grande o suficiente                                                             |
| `shape`       | remove | `shaped` ou `shapeless`, opcional                                 | Limita o remove a receitas com forma ou sem forma; sozinho remove todas as receitas dessa forma. As mesas do Extended Crafting não distinguem as duas, por isso aí registam um erro e não removem nada |

A mesa de trabalho do Pyrotech usa o mesmo formato de receita em `recipe` e um `name`, com uma ferramenta opcional: `tool` é um item ou `#<nome de minério>` que o jogador tem de segurar, e `toolDamage` é o dano que cada criação causa a essa ferramenta. As pontes `pyrotech:worktable_blacklist` e `pyrotech:worktable_whitelist` acrescentam um id de receita vanilla (`recipe`) às listas da mesa de trabalho; um caminho `*` leva um mod inteiro, como em `minecraft:*`. `stages`, opcional, é a árvore de estágios que o jogador precisa para usar essa receita, como na secção do Pyrotech abaixo.

```json
{
  "bridge": "pyrotech:worktable",
  "add": [
    { "name": "mypack:iron_plate", "recipe": { "ingredients": ["minecraft:iron_ingot", "minecraft:iron_ingot"], "output": "minecraft:iron_block" }, "tool": "pyrotech:iron_hammer", "toolDamage": 3 }
  ]
}
```

| Ponte                       | Mesa                                          | Grelha        |
| --------------------------- | --------------------------------------------- | ------------- |
| `armorplus:workbench`       | Bancada do ArmorPlus                          | 3 x 3         |
| `armorplus:high_tech_bench` | Bancada de Alta Tecnologia do ArmorPlus       | 5 x 5         |
| `armorplus:ulti_tech_bench` | Bancada Ulti-Tech do ArmorPlus                | 7 x 7         |
| `armorplus:champion_bench`  | Bancada Campeã do ArmorPlus                   | 9 x 9         |
| `avaritia:extreme_crafting` | Mesa de Criação Extrema do Avaritia           | 9 x 9         |
| `extendedcrafting:table`    | Mesas do Extended Crafting                    | 3 x 3 a 9 x 9 |
| `betterwithmods:anvil`      | Bigorna de Aço Soulforged do Better With Mods | 4 x 4         |

Limites: a bigorna do Better With Mods também cria cada receita vanilla que caiba, e um `remove` só chega à lista própria da bigorna. A mesa de trabalho do Pyrotech também cria receitas vanilla, a não ser que a sua lista negra as esconda, e um `remove` chega só à sua própria lista. "Bloquear tudo" não é oferecido; liste as receitas vanilla ou `mod:*` em vez disso.

```json
{
  "bridge": "extendedcrafting:ender",
  "remove": [
    { "input": "minecraft:redstone_block" }
  ],
  "add": [
    { "pattern": ["XXX", "X X", "XXX"], "key": { "X": "minecraft:iron_ingot" }, "output": "minecraft:iron_block", "time": 10 }
  ]
}
```

`extendedcrafting:ender` (Ender Crafter) aceita as chaves de ponte de mesa acima, exceto `tier`, numa grelha 3 x 3. `time` é o tempo de criação em segundos inteiros, 1 ou mais; quando fica de fora, a configuração do mod define-o. Um `remove` tira receitas por `output` ou `input`.

```json
{
  "bridge": "extendedcrafting:compression",
  "add": [
    { "output": "minecraft:gold_ingot 0*7", "input": "minecraft:clay_ball", "inputCount": 100, "catalyst": "minecraft:diamond", "consumeCatalyst": true, "powerCost": 10000, "powerRate": 1000 }
  ],
  "remove": [
    { "output": "extendedcrafting:singularity:6" }
  ]
}
```

`extendedcrafting:compression` (Compressor) aceita `inputCount` itens por criação, e `catalyst` fica na ranhura do catalisador. `consumeCatalyst` tem por predefinição false. `powerCost` é o total de RF e `powerRate` o RF por tick, a predefinição da configuração quando fica de fora. Um remove por `input` também elimina as receitas que usam esse item como catalisador.

```json
{
  "bridge": "extendedcrafting:combination",
  "add": [
    { "input": "minecraft:iron_block", "pedestals": ["minecraft:redstone", "minecraft:gold_ingot"], "output": "minecraft:diamond", "cost": 10000, "perTick": 100 }
  ]
}
```

`extendedcrafting:combination` (Crafting Core) aceita `input` no núcleo e `pedestals`, uma lista de itens ou `#ore`. `cost` é o total de RF e `perTick` o RF por tick, a predefinição da configuração quando fica de fora.

```json
{
  "bridge": "avaritia:compressor",
  "add": [
    { "name": "mypack:iron_compressed", "output": "minecraft:iron_block", "cost": 9, "absolute": true, "ingredients": ["#ingotIron"] }
  ],
  "remove": [
    { "output": "avaritia:singularity" }
  ]
}
```

`avaritia:compressor` (Compressor de Neutrónio) aceita `cost`, a quantidade de itens necessária, e `ingredients`, uma lista de itens ou `#ore` de que um é necessário. `absolute: true` salta o fator de equilíbrio do Avaritia, e `name` é o nome da receita.

```json
{
  "bridge": "armorplus:lava_infuser",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:clay_ball 0*2", "xp": 5.0 }
  ],
  "remove": [
    { "output": "armorplus:lava_infused_obsidian" }
  ]
}
```

`armorplus:lava_infuser` aceita os itens `input` e `output` e um `xp` opcional (predefinição 0). Um `remove` por `input` ou `output` também para a máquina e esconde a receita do JEI.

### Pyrotech

As pontes do Pyrotech só carregam quando o Pyrotech está instalado; `pyrotech:stages` também precisa do Game Stages. Quatro delas não acrescentam receitas: mudam as definições do Pyrotech à maneira do CraftTweaker, e cada entrada nomeia o que muda com `target`. Um ficheiro de máquina pode misturar targets. Um `remove` por `input` chega só a `pyrotech:lists` e `pyrotech:fuel_modifier`, em todos os seus targets; para desfazer os outros, apague a entrada e recarregue, e a definição volta ao que era.

```json
{
  "bridge": "pyrotech:stages",
  "add": [
    { "target": "drying_rack", "stages": { "and": ["chapter_1", { "not": "cursed" }] } },
    { "target": "crate", "stages": "chapter_2" }
  ]
}
```

```json
{
  "bridge": "pyrotech:lists",
  "add": [
    { "target": "campfire_fuel_whitelist", "item": "minecraft:coal_block" }
  ]
}
```

```json
{
  "bridge": "pyrotech:biome_speed",
  "add": [
    { "target": "drying_rack", "biome": "minecraft:desert", "speed": 2.0 }
  ]
}
```

```json
{
  "bridge": "pyrotech:fuel_modifier",
  "add": [
    { "target": "bloomery", "fuel": "minecraft:coal_block", "value": 1.5 }
  ]
}
```

| Nó             | O que faz                            |
| -------------- | ------------------------------------ |
| `<stage name>` | Um jogador precisa desse estágio.    |
| `and`          | Todos os nós de uma lista não vazia. |
| `or`           | Qualquer nó de uma lista não vazia.  |
| `not`          | O nó não pode estar satisfeito.      |

Os targets de `pyrotech:stages`, uma linha por módulo. Um target tem o nome do campo de configuração do Pyrotech, em minúsculas, e `drying_rack_crude` aparece como `crude_drying_rack`.

| Módulo          | Targets                                                                                                                                                                                                                                     |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `storage`       | `durable_rock_bag`, `simple_rock_bag`, `brick_tank`, `stone_tank`, `wood_rack`, `crate`, `durable_crate`, `shelf`, `durable_shelf`, `stash`, `durable_stash`, `faucet_stone`, `faucet_brick`                                                |
| `hunting`       | `carcass`, `butchers_block`                                                                                                                                                                                                                 |
| `ignition`      | `oil_lamp`                                                                                                                                                                                                                                  |
| `tech.basic`    | `worktable`, `worktable_stone`, `soaking_pot`, `pit_kiln`, `crude_drying_rack`, `drying_rack`, `compacting_bin`, `compost_bin`, `chopping_block`, `campfire`, `anvil_ironclad`, `anvil_granite`, `anvil_obsidian`, `barrel`, `tanning_rack` |
| `tech.bloomery` | `bloom`, `bloomery`, `wither_forge`                                                                                                                                                                                                         |
| `tech.machine`  | `brick_crucible`, `brick_kiln`, `brick_oven`, `brick_sawmill`, `stone_crucible`, `stone_kiln`, `stone_oven`, `stone_sawmill`, `mechanical_hopper`, `mechanical_mulcher`, `trip_hammer`, `bellows`, `mechanical_bellows`                     |

Nos targets de `pyrotech:lists`, `item` é um item, `#<nome de minério>` ou itens unidos por `|`.

| Target                          | O que faz                                                       |
| ------------------------------- | --------------------------------------------------------------- |
| `campfire_smelting_blacklist`   | Itens que a fogueira não pode fundir.                           |
| `campfire_smelting_whitelist`   | Itens que a fogueira pode fundir.                               |
| `stone_oven_smelting_blacklist` | Itens que o forno de pedra não pode fundir.                     |
| `stone_oven_smelting_whitelist` | Itens que o forno de pedra pode fundir.                         |
| `brick_oven_smelting_blacklist` | Itens que o forno de tijolo não pode fundir.                    |
| `brick_oven_smelting_whitelist` | Itens que o forno de tijolo pode fundir.                        |
| `campfire_fuel_whitelist`       | Itens que a fogueira pode queimar.                              |
| `campfire_fuel_blacklist`       | Itens que a fogueira não pode queimar; a lista negra prevalece. |

`speed` em `pyrotech:biome_speed` é um número, 1.0 normal. Um bioma desconhecido regista um erro.

`value` em `pyrotech:fuel_modifier` multiplica a queima. As entradas são verificadas por ordem e conta a primeira que coincida.

"Bloquear tudo" não tem ponte.

### Advanced Mortars

A ponte `advancedmortars:mortar` só carrega quando o Advanced Mortars está instalado e usa o adaptador `advancedmortars_native`.

```json
{
  "bridge": "advancedmortars:mortar",
  "add": [
    { "types": ["stone", "iron"], "output": "minecraft:blaze_powder 0*2", "duration": 3, "secondaryOutput": "minecraft:gunpowder", "secondaryChance": 0.25, "inputs": ["minecraft:blaze_rod"] }
  ]
}
```

`types` lista os almofarizes que recebem a receita: `wood`, `stone`, `iron`, `diamond`, `gold`, `obsidian` ou `emerald`. `output` é um item e `duration` um número inteiro, 1 ou mais. `secondaryOutput` é um segundo item opcional e `secondaryChance` a sua probabilidade, de 0 a 1, por omissão 0. `inputs` é de um a oito itens ou nomes `#ore`. Um `remove` por `input` ou `output` tira a receita de todos os tipos de almofariz que a têm; `output` também coincide com a saída secundária.

### Advanced Rocketry

As pontes do Advanced Rocketry só carregam quando o Advanced Rocketry e o LibVulpes estão instalados e usam o adaptador `advancedrocketry_native`. Há uma ponte por máquina, nomeada na sua chave `machine`: `advancedrocketry:arc_furnace`, `centrifuge`, `chemical_reactor`, `crystallizer`, `cutting_machine`, `electrolyser`, `laser_etcher`, `lathe`, `plate_press`, `precision_assembler` e `rolling_machine`.

```json
{
  "bridge": "advancedrocketry:crystallizer",
  "add": [
    { "inputs": ["minecraft:quartz 0*2"], "fluidInputs": ["water 500"], "outputs": ["minecraft:quartz_block", { "item": "minecraft:diamond", "chance": 0.1 }], "time": 100, "power": 40 }
  ]
}
```

`time` é 1 ou mais e `power` 0 ou mais, nas unidades próprias do mod. `inputs` é uma lista de itens ou nomes `#ore`, `fluidInputs` uma lista de fluidos com uma quantidade opcional em milibaldes (1000 quando omitida). `outputs` é uma lista cujas entradas são um item ou um objeto com `item` e `chance` (0 a 1, por omissão 1), e `fluidOutputs` uma lista de fluidos. Uma entrada precisa de pelo menos um input de qualquer tipo e de pelo menos um output de qualquer tipo. `outputSize` é opcional, 0 ou mais, e limita o número de outputs; 0 ou ausente não define limite. Um `remove` por `input` ou `output` funciona; `{ "all": true }` não, pois estas pontes usam um adaptador.

### Aether

As pontes do Aether só carregam quando o Aether (legacy) está instalado. Acrescentam aos registos do próprio Aether, por isso um `remove` tira uma entrada do registo e uma recarga volta a pô-la.

```json
{
  "bridge": "aether:enchanter",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:gold_block", "time": 1000 }
  ]
}
```

| Ponte                   | Chaves                                        |
| ----------------------- | --------------------------------------------- |
| `aether:enchanter`      | `input`, `output`, `time` (um número inteiro) |
| `aether:enchanter_fuel` | `fuel`, `time`                                |
| `aether:freezer`        | `input`, `output`, `time`                     |
| `aether:freezer_fuel`   | `fuel`, `time`                                |
| `aether:accessory`      | `item`, `type`                                |

`type` de `aether:accessory` é o nome de um dos tipos de acessório do Aether, em maiúsculas ou minúsculas. As duas pontes de combustível e a ponte de acessórios não têm output, por isso um `remove` nomeia `input` (o combustível ou o item).

### Alchemistry

As pontes do Alchemistry só carregam quando o Alchemistry está instalado. Cinco são pontes simples e `alchemistry:electrolyzer` usa o adaptador `alchemistry_native`.

```json
{
  "bridge": "alchemistry:combiner",
  "add": [
    { "output": "minecraft:diamond", "inputs": ["minecraft:coal 0*4", "minecraft:coal_block"] }
  ]
}
```

| Ponte                      | Chaves                                                         |
| -------------------------- | -------------------------------------------------------------- |
| `alchemistry:atomizer`     | `reversible?`, `input` (um fluido), `output`                   |
| `alchemistry:combiner`     | `output`, `inputs`, `gamestage?`                               |
| `alchemistry:dissolver`    | `input`, `reversible?`, `outputs`                              |
| `alchemistry:evaporator`   | `input` (um fluido), `output`                                  |
| `alchemistry:liquifier`    | `input`, `output` (um fluido)                                  |
| `alchemistry:electrolyzer` | `input`, `electrolyte?`, `consumption?`, `outputs`, `chances?` |

`reversible` é falso por omissão. `outputs` de um dissolver é um objeto escrito como na tabela de tipos acima: `groups`, uma lista de objetos com `items` (uma lista de itens) e `probability` (por omissão 1.0), mais `relativeProbability` (por omissão true) e `rolls` (por omissão 1). Um dissolver só se remove por `input`.

```json
{
  "bridge": "alchemistry:electrolyzer",
  "add": [
    { "input": "water 1000", "electrolyte": "minecraft:redstone", "consumption": 10, "outputs": ["minecraft:redstone", "minecraft:glowstone_dust"], "chances": [50] }
  ]
}
```

No eletrolisador, `input` é um fluido com uma quantidade opcional (1000 quando omitida) e `electrolyte` um item ou nome `#ore` opcional. `consumption` é um número inteiro de 0 a 100, por omissão 0. `outputs` é de um a quatro itens, e `chances` até dois números inteiros de 0 a 100, para o terceiro e o quarto output por ordem; uma probabilidade omitida é 50.

### Arcane Archives

`arcanearchives:gem_cutting_table` só carrega quando o Arcane Archives está instalado.

```json
{
  "bridge": "arcanearchives:gem_cutting_table",
  "add": [
    {
      "recipe": {
        "name": "mypack:cut_diamond",
        "result": "minecraft:diamond 0*2",
        "ingredients": [ { "stack": "minecraft:diamond_ore" } ]
      }
    }
  ]
}
```

A entrada tem uma só chave, `recipe`, um objeto com `name` (um texto), `result` (um item) e `ingredients`, uma lista de objetos que têm cada um um `stack` (um item). O `refresh` da ponte remove uma receita pelo seu `name` antes de o RDPL repor a lista na recarga. Um `remove` vai por `output`.

### Arcane World

As pontes de rituais do Arcane World só carregam quando o Arcane World está instalado. Cada uma acrescenta um tipo de ritual ao registo de rituais, por isso toda a entrada leva `name` (o nome no registo, `mod:name`), `key` (a chave de tradução) e `ingredients` (uma lista de itens ou nomes `#ore`), mais as chaves da tabela.

```json
{
  "bridge": "arcaneworld:ritual_time",
  "add": [
    { "name": "mypack:ritual_midnight", "key": "mypack.ritual.midnight", "time": 18000, "ingredients": ["minecraft:clock", "minecraft:ender_pearl"] }
  ]
}
```

| Ponte                              | Chaves extra                                               |
| ---------------------------------- | ---------------------------------------------------------- |
| `arcaneworld:ritual_arena`         | `entity`, um id de entidade                                |
| `arcaneworld:ritual_command`       | `commands`, uma lista de textos                            |
| `arcaneworld:ritual_create_item`   | `result`, um item                                          |
| `arcaneworld:ritual_dragon_breath` | nenhuma                                                    |
| `arcaneworld:ritual_dungeon`       | nenhuma                                                    |
| `arcaneworld:ritual_summon`        | `entity`, um id de entidade                                |
| `arcaneworld:ritual_time`          | `time`, um número inteiro                                  |
| `arcaneworld:ritual_weather`       | `weather`, o nome de um clima, em maiúsculas ou minúsculas |

Um `remove` vai por `input`, que coincide com os ingredientes do ritual. `arcaneworld:ritual_command` só acrescenta. Um ritual acrescentado é retirado de novo na recarga.

### Atum

As pontes do Atum só carregam quando o Atum está instalado. Cada uma acrescenta às listas de receitas do próprio Atum, por isso toda a entrada leva um `name`, o nome da receita no registo.

```json
{
  "bridge": "atum:quern",
  "add": [
    { "name": "mypack:flint_dust", "input": "minecraft:flint", "output": "minecraft:gunpowder", "rotations": 3 }
  ]
}
```

| Ponte                     | Chaves                                                       |
| ------------------------- | ------------------------------------------------------------ |
| `atum:kiln`               | `name`, `input`, `output`, `experience` (um número)          |
| `atum:kiln_ore`           | `name`, `input` (um nome de minério), `output`, `experience` |
| `atum:quern`              | `name`, `input`, `output`, `rotations` (um número inteiro)   |
| `atum:quern_ore`          | `name`, `input` (um nome de minério), `output`, `rotations`  |
| `atum:spinning_wheel`     | `name`, `input`, `output`, `rotations`                       |
| `atum:spinning_wheel_ore` | `name`, `input` (um nome de minério), `output`, `rotations`  |

As pontes `_ore` aceitam como texto de `input` um nome do dicionário de minérios, como `ingotIron`, e partilham a lista da sua ponte simples; ambos os tipos são lidos e removidos por `input` e `output`.

### Better With Addons

As pontes do Better With Addons só carregam quando o Better With Addons está instalado. Duas delas precisam também de um módulo do Better With Mods: `betterwithaddons:packing` e `betterwithaddons:spindle` precisam do módulo CondensedOutputs do Better With Mods, e uma ponte cuja classe falte é registada e saltada.

```json
{
  "bridge": "betterwithaddons:sand_net",
  "add": [
    { "outputs": ["minecraft:gold_nugget", "minecraft:flint"], "input": "minecraft:gravel", "sand": 2 }
  ]
}
```

| Ponte                            | Chaves                                |
| -------------------------------- | ------------------------------------- |
| `betterwithaddons:drying_box`    | `input`, `output`                     |
| `betterwithaddons:soaking_box`   | `input`, `output`                     |
| `betterwithaddons:tatara`        | `input`, `output`                     |
| `betterwithaddons:fire_net`      | `outputs`, `input`, `sand?`           |
| `betterwithaddons:sand_net`      | `outputs`, `input`, `sand?`           |
| `betterwithaddons:water_net`     | `outputs`, `input`, `sand?`           |
| `betterwithaddons:infuser`       | `recipe`, `spirits`                   |
| `betterwithaddons:transmutation` | `input`, `spirits`, `output`          |
| `betterwithaddons:packing`       | `output`, `jeiOutput?`, `input`       |
| `betterwithaddons:spindle`       | `outputs`, `input`, `consumesSpindle` |
| `betterwithaddons:lure_tree`     | `stack`, `amount`                     |
| `betterwithaddons:rotting`       | `match`, `time`, `baseName`, `rotted` |

`input` é um item, um nome `#ore` ou itens unidos por `|`. `outputs` é uma lista de itens. `spirits`, `sand`, `amount` e `time` são números inteiros, e `consumesSpindle` é true ou false. `recipe` do infuser é uma receita de criação no formato partilhado do tipo `crafting`. `output` de `betterwithaddons:packing` é um estado de bloco, um nome de bloco com propriedades opcionais como em `minecraft:stone[variant=granite]`, e `jeiOutput` é um item mostrado no JEI. `betterwithaddons:lure_tree` não tem output, por isso um `remove` nomeia a comida como `input`. `betterwithaddons:rotting` aceita `match` como o item que apodrece, `baseName` como um nome para a fase de apodrecimento e `rotted` como o item em que se transforma.

### The Betweenlands

As pontes do The Betweenlands só carregam quando o The Betweenlands está instalado. Os seus ids usam o id de mod `thebetweenlands`.

```json
{
  "bridge": "thebetweenlands:purifier",
  "add": [
    { "output": "minecraft:iron_ingot", "input": "minecraft:iron_ore" }
  ]
}
```

| Ponte                              | Chaves                                           |
| ---------------------------------- | ------------------------------------------------ |
| `thebetweenlands:animator`         | `input`, `fuel`, `life`, `result`                |
| `thebetweenlands:compost`          | `amount`, `time`, `input`                        |
| `thebetweenlands:crab_pot_bubbler` | `output`, `input`                                |
| `thebetweenlands:crab_pot_silt`    | `output`, `input`                                |
| `thebetweenlands:druid_altar`      | `input1`, `input2`, `input3`, `input4`, `output` |
| `thebetweenlands:pestle_mortar`    | `output`, `input`                                |
| `thebetweenlands:purifier`         | `output`, `input`                                |
| `thebetweenlands:smoking_rack`     | `output`, `time`, `input`                        |
| `thebetweenlands:steeping_pot`     | `output`, `fluid`, `input`, uma lista de itens   |

Todos os itens escrevem-se como `stack`; `fluid` é um fluido com uma quantidade opcional. `amount`, `fuel`, `life` e `time` são números inteiros. O animator remove-se por `input` ou `result`, a ponte de compost só por `input`, e as outras por `input` ou `output`.

### Quarry Plus

`quarryplus:workbench` só carrega quando o Quarry Plus está instalado e usa o adaptador `quarryplus_native`.

```json
{
  "bridge": "quarryplus:workbench",
  "add": [
    { "name": "mypack:iron_block_craft", "output": "minecraft:iron_block", "energy": 4000, "inputs": ["minecraft:iron_ingot 0*9"] }
  ]
}
```

`name` é o nome da receita; sem `:` fica no espaço de nomes `rdpl`. `output` é um item e `energy` um número acima de 0. `inputs` é uma lista de um ou mais itens ou nomes `#ore`, um por ranhura. Um item leva a sua quantidade como `minecraft:iron_ingot 0*9`, um nome de minério como `#ingotIron*9`; uma quantidade omitida é 1. Um `remove` por `input` ou `output` funciona.

### Astral Sorcery

As pontes do Astral Sorcery só carregam quando o Astral Sorcery está instalado. A maioria são pontes simples que declaram as suas chaves no ficheiro de ponte. O altar, as constelações, o efeito do mapa de constelações, a árvore de perks, as quatro pontes de chance de minérios e a ponte de investigação passam pelo adaptador `astralsorcery_native`, por isso os seus ficheiros de ponte nomeiam uma `machine` no lugar de `class`, `add` e `list`. Estes são os limites conhecidos:

- Cada alteração do Astral também tem de estar no pacote no cliente: o diário, o JEI e os ids de receita vêm do registo do próprio cliente, e nenhum pacote os sincroniza.
- As alterações de infusão reatribuem os ids de receita guardados nos altares de infusão colocados.
- A infusão não consegue definir "consume multiple".
- O `constellation` da transmutação de luz aceita só constelações maiores.
- Os acréscimos ao altar não conseguem definir um tempo de crafting, e as alterações do altar não são passadas ao JEI.
- As alterações de investigação só funcionam num cliente; um servidor dedicado regista uma linha e salta-as.
- `/rdpl reload` num servidor dedicado não chega aos clientes. Depois de uma alteração de constelações ou da árvore de perks, reinicie o servidor e os clientes.

```json
{
  "bridge": "astralsorcery:infusion",
  "remove": [
    { "output": "minecraft:emerald" }
  ],
  "add": [
    { "output": "mypack:star_crystal", "input": "minecraft:quartz", "consumptionChance": 0.5 }
  ]
}
```

| Ponte                                       | Máquina                                           | Chaves da entrada                                                                                                                                                                                                                  |
| ------------------------------------------- | ------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `astralsorcery:altar`                       | Altar de luz estelar (adaptador)                  | `tier`, um de `discovery`, `attunement`, `constellation` ou `trait`; `id`; `output`; `rows`; `key`; `outer`, opcional; `starlight`, opcional; `constellation`, opcional; `attunement_slots`, `constellation_slots` e `trait_slots` |
| `astralsorcery:chalice_interaction`         | Interação de líquidos do cálice                   | `probability`, um inteiro; `fluid1` e `fluid2`, nomes de fluido; `action`, um objeto com `chance1`, `chance2` e `result`                                                                                                           |
| `astralsorcery:fountain`                    | Fonte                                             | `fluid`, um nome de fluido; `rarity`, um inteiro; `guaranteedAmount`, um inteiro; `additionalRandomAmount`, um inteiro                                                                                                             |
| `astralsorcery:grindstone`                  | Mó                                                | `recipe`, um objeto com `input`, um item; `output`, um item; `chance`, um inteiro; `doubleChance`, um número                                                                                                                       |
| `astralsorcery:infusion`                    | Infusão de luz estelar                            | `output`, um item; `input`, um item; `consumptionChance`, opcional, um número; `chalices`, opcional, `true` ou `false`                                                                                                             |
| `astralsorcery:infusion_low`                | Infusão de baixo consumo                          | `output`, um item; `input`, um item; `consumptionChance`, opcional, um número; `chalices`, opcional, `true` ou `false`                                                                                                             |
| `astralsorcery:light_transmutation`         | Transmutação de luz                               | `transmutation`, um objeto com `input`, um estado de bloco; `output`, um estado de bloco; `cost`, um número; `constellation`, opcional, o nome de uma constelação maior                                                            |
| `astralsorcery:lightwell`                   | Poço de luz                                       | `catalyst`, um item; `fluid`, um nome de fluido; `productionMultiplier` e `shatterMultiplier`, números; `color`, um objeto com `rgb`                                                                                               |
| `astralsorcery:constellation_map_effect`    | Efeito do mapa de constelações (adaptador)        | `constellation`; `enchantments`, uma lista de `enchantment`, `min`, `max` e `ignoreCompatibility`, opcional; `potions`, uma lista de `potion`, `min` e `max`                                                                       |
| `astralsorcery:aevitas_ore_perk`            | Perk de minério do Aevitas (adaptador)            | `ore`; `weight`, um inteiro                                                                                                                                                                                                        |
| `astralsorcery:mineralis_ritual`            | Ritual do Mineralis (adaptador)                   | `ore`; `weight`, um inteiro                                                                                                                                                                                                        |
| `astralsorcery:treasure_shrine`             | Santuário do tesouro (adaptador)                  | `ore`; `weight`, um inteiro                                                                                                                                                                                                        |
| `astralsorcery:perk_void_trash_replacement` | Perk de substituição do lixo do vazio (adaptador) | `ore`; `weight`, um inteiro                                                                                                                                                                                                        |
| `astralsorcery:research`                    | Nós de investigação (adaptador)                   | ver Investigação do Astral Sorcery                                                                                                                                                                                                 |
| `astralsorcery:constellation`               | Constelações e itens de assinatura (adaptador)    | ver Constelações do Astral Sorcery                                                                                                                                                                                                 |
| `astralsorcery:perk_tree`                   | Árvore de perks (adaptador)                       | ver Árvore de perks do Astral Sorcery                                                                                                                                                                                              |

### Constelações do Astral Sorcery

`astralsorcery:constellation` adiciona e remove constelações inteiras e os seus itens de assinatura, os itens que entram no papel de constelação e na capa.

```json
{
  "bridge": "astralsorcery:constellation",
  "remove": [
    { "input": "astralsorcery.constellation.bootes" },
    { "input": "astralsorcery.constellation.discidia.signature" }
  ],
  "add": [
    {
      "type": "major",
      "name": "square",
      "color": "0xE01903",
      "connections": [[12, 2, 2, 2], [12, 12, 12, 2], [2, 12, 12, 12], [2, 2, 2, 12]],
      "signature": ["minecraft:diamond", "#gemEmerald"]
    },
    {
      "type": "minor",
      "name": "slow",
      "connections": [[10, 5, 5, 5], [5, 10, 5, 5]],
      "phases": ["FULL", "NEW"]
    },
    { "constellation": "astralsorcery.constellation.discidia", "signature": ["minecraft:gold_ingot"] }
  ]
}
```

Uma entrada de acréscimo com `type` cria uma constelação. Uma entrada de acréscimo com `constellation` dá itens de assinatura a uma que já existe.

| Chave           | Valor                                                                                                                                        |
| --------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`          | `major`, `weak` ou `minor`                                                                                                                   |
| `name`          | Letras minúsculas, dígitos e sublinhados. O nome completo passa a ser `astralsorcery.constellation.<name>`                                   |
| `connections`   | As linhas, cada uma `[x1, y1, x2, y2]` com números inteiros de 0 a 29. Cada extremo é uma estrela, e uma linha liga duas estrelas diferentes |
| `stars`         | Opcional. Mais estrelas, cada uma `[x, y]` de 0 a 29                                                                                         |
| `color`         | Opcional. Um número inteiro, ou texto como `0xE01903` ou `#E01903`                                                                           |
| `phases`        | Só `minor`, e obrigatório aí. Uma lista de `FULL`, `WANING3_4`, `WANING1_2`, `WANING1_4`, `NEW`, `WAXING1_4`, `WAXING1_2` e `WAXING3_4`      |
| `signature`     | Uma lista de itens: `modid:item`, `modid:item:meta`, `#oreName` ou `~fluid`. Opcional numa constelação nova                                  |
| `constellation` | O nome completo da constelação que recebe os itens de assinatura                                                                             |

Em `remove`, o `input` é um nome completo de constelação, um nome completo com `.signature` depois, que remove todos os seus itens de assinatura, ou um item, que remove os itens de assinatura que o aceitam.

Dê a uma constelação nova estas chaves de lang: `astralsorcery.constellation.<name>` para o seu nome e `astralsorcery.constellation.<name>.info` para a linha do seu tema. O diário também mostra `.effect`, `.enchantments`, `.capeeffect`, `.ritual` e `.trait` depois do mesmo nome quando existem.

Estes são os limites:

- Uma constelação `weak` ou `major` nova pode ser descoberta e sintonizada, mas não tem ritual, efeito de capa nem perk raiz. Um pedestal de ritual com o seu cristal não faz nada.
- Acrescentar ou remover uma constelação muda em que noites aparece cada constelação, também nos mundos existentes.
- Remover uma constelação dessintoniza para sempre os jogadores sintonizados a ela. Os seus cristais de colecionador desaparecem sem largar nada, e os papéis dela transformam-se noutra constelação. O que os jogadores descobriram é mantido e volta se a constelação for acrescentada de novo.
- Nunca acrescente de volta um nome removido como o outro tipo, `minor` em vez de `weak` ou `major`, ou o inverso: os cristais dele fazem o jogo falhar.
- Nunca remova todas as constelações `weak` e `major`: o melhoramento de cristais precisa de pelo menos uma.
- Uma alteração de assinatura reescreve as receitas do papel de constelação e da capa e o diário. As outras receitas do altar mantêm os seus itens.
- Depois de um reload, um mundo com `doDaylightCycle` desligado não tem nenhuma constelação no céu até a regra voltar a estar ligada.

### Árvore de perks do Astral Sorcery

`astralsorcery:perk_tree` remove perks, e as suas entradas de acréscimo fazem cada uma uma operação, indicada por `op`.

```json
{
  "bridge": "astralsorcery:perk_tree",
  "remove": [
    { "input": "astralsorcery.mec_inc_ms_2" }
  ],
  "add": [
    { "op": "disable", "perk": "astralsorcery:key_reach" },
    { "op": "modify", "perk": "astralsorcery:med_inc_ms", "multiplier": 2.0 },
    { "op": "move", "perk": "astralsorcery:magnet_ats_reach", "x": 30, "y": 30 },
    { "op": "connect", "perk": "astralsorcery:med_inc_ms", "to": "astralsorcery:magnet_ats_reach" },
    { "op": "disconnect", "perk": "astralsorcery:med_inc_ms", "to": "astralsorcery:not_vic_dodge_ms" },
    {
      "op": "add",
      "perk": "mypack:swift",
      "x": 40,
      "y": 12,
      "connect": ["astralsorcery:med_inc_ms"],
      "modifiers": [{ "type": "astralsorcery.movespeed", "mode": "added_multiply", "value": 0.1 }]
    },
    { "op": "levels", "cap": 5, "xp": [200, 250, 300, 350, 400] }
  ]
}
```

| `op`                      | Chaves                                                                                                                                                                                                                                                              |
| ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disable`                 | `perk`. O perk fica na árvore e os seus bónus de atributo param                                                                                                                                                                                                     |
| `modify`                  | `perk`; `multiplier`, de 0.001 a 1000, multiplica o que o perk dá                                                                                                                                                                                                   |
| `move`                    | `perk`; `x` e `y`, números inteiros de -1000 a 1000, um ponto que nenhum outro perk ocupa                                                                                                                                                                           |
| `connect` ou `disconnect` | `perk` e `to`, os dois perks                                                                                                                                                                                                                                        |
| `add`                     | `perk`, o id novo com o seu namespace; `x` e `y`; `connect`, uma lista de pelo menos um perk; `modifiers`, uma lista de `type`, um atributo como `astralsorcery.movespeed`; `mode`, um de `addition`, `added_multiply` ou `stacking_multiply`; e `value`, um número |
| `levels`                  | `cap`, o nível de perk mais alto, de 1 a 100; `xp`, a experiência que cada nível custa, um número inteiro por nível. Qualquer um dos dois pode ser deixado de fora                                                                                                  |

Em `remove`, escreva o id do perk com um ponto no lugar dos dois pontos, `astralsorcery.mec_inc_ms_2`, porque texto com dois pontos é lido como um item. Um `output` de `base`, `root`, `major`, `key`, `epiphany` ou `focus` remove todos os perks desse tipo.

Dê a um perk novo as chaves de lang `perk.<namespace>.<path>.name` e `perk.<namespace>.<path>.desc`.

Estes são os limites:

- `disable` não para o efeito especial de um perk-chave ou de um perk raiz. Remova o perk para parar também esse.
- Um perk removido sai do progresso de um jogador quando o servidor ou o mundo arranca de novo, e o seu ponto volta. Não é devolvido se o perk regressar. Os pontos livres de um perk de epifania removido são mantidos.
- Os jogadores sintonizados a uma constelação cujo perk raiz é removido não têm ponto de partida na árvore.
- Um limite de nível mais baixo não tira perks, mas um jogador acima dele não pode gastar pontos até os pontos voltarem a ficar acima de zero.
- Depois de um reload, os jogadores no mundo voltam a entrar para ver a alteração. Em single player, volte a entrar antes de desbloquear outro perk. Um jogador que já tem um perk criado por `add` mantém os seus valores antigos até o servidor ou o mundo arrancar de novo.

### Investigação do Astral Sorcery

`astralsorcery:research` remove, acrescenta, move e liga os nós do diário. Em `remove`, o `input` é o nome de um nó.

```json
{
  "bridge": "astralsorcery:research",
  "remove": [
    { "input": "CPAPER" }
  ],
  "add": [
    {
      "name": "MY_NODE",
      "tab": "discovery",
      "x": 3,
      "z": 4,
      "icon": "minecraft:pumpkin",
      "pages": [
        { "type": "text", "key": "mypack.journal.my_node.1" },
        { "type": "empty" },
        { "type": "discovery", "output": "astralsorcery:blockaltar 1" }
      ],
      "connections": ["ALTAR1"]
    },
    { "op": "move", "name": "SOOTYMARBLE", "x": 5, "z": 4 },
    { "op": "connect", "from": "MY_NODE", "to": "SOOTYMARBLE" },
    { "op": "disconnect", "from": "SHRINES", "to": "WAND" }
  ]
}
```

| `op`                      | Chaves                                                                                                                                                                                                                                                                                     |
| ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `node`, ou sem `op`       | `name`, novo e único; `tab`, um de `discovery`, `exploration`, `attunement`, `constellation`, `radiance` ou `brilliance`; `x` e `z`, números inteiros de -100 a 100, um lugar que nenhum outro nó ocupa; `icon`, um item, ou `texture`; `pages`; `connections`, opcional, uma lista de nós |
| `move`                    | `name`, `x` e `z`                                                                                                                                                                                                                                                                          |
| `connect` ou `disconnect` | `from` e `to`, os dois nós                                                                                                                                                                                                                                                                 |

Uma `texture` é um objeto com `location`, um de `items`, `blocks`, `gui`, `misc`, `models`, `effect` ou `environment`, e `name`, um ficheiro em `assets/astralsorcery/textures/<location>/` sem `.png`. `rows` e `columns`, dados em conjunto, leem o ficheiro como folha de sprites.

| Página `type`                                         | Mostra                                                                   |
| ----------------------------------------------------- | ------------------------------------------------------------------------ |
| `text`                                                | O texto da chave de lang em `key`. `<NL>` no texto começa uma nova linha |
| `empty`                                               | Nada                                                                     |
| `discovery`, `attunement`, `constellation` ou `trait` | A receita do altar desse nível que faz `output`, um item                 |

O título de um nó novo é a chave de lang `research.<NAME>.name`. Para substituir um nó, remova-o e acrescente um com o mesmo nome no mesmo ficheiro. Depois de um reload, abra o separador outra vez para ver a alteração.

## Bloqueios de receitas

*fabrico, saque e comércio*

`<namespace>/recipe_locks/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Mantém as receitas de fabrico fechadas para um jogador até ele obter um progresso.

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "objective": "kills",
  "scoreAtLeast": 5,
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "regex": ["^tconstruct:.*_pickaxe$"],
  "message": "Join the miners team to craft this",
  "tooltip": "Reserved for the miners team"
}
```

| Chave                       | Obrigatório | Valor                  | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| --------------------------- | ----------- | ---------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                  | não         | lista de textos        | nenhum       | Ids de mods, namespaces de packs ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                                                                                                                   |
| `advancement`               | não         | `namespace:path`       | nenhum       | O progresso de que o jogador precisa para que estas receitas funcionem. Um bloqueio precisa dele ou de uma condição de equipa ou pontuação (`team`, ou `objective` com `scoreAtLeast`); com ambos definidos, o jogador precisa de ambos. Um ficheiro com nenhum deles é ignorado e o registo avisa                                                                                                                                                                                            |
| `names`                     | não         | lista                  | nenhum       | Nomes de receitas a reter. Um `*` no fim corresponde a todos os nomes que começam por esse texto, como `thermalfoundation:*`                                                                                                                                                                                                                                                                                                                                                                  |
| `namespaces`                | não         | lista                  | nenhum       | Todas as receitas destes namespaces                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `outputs`                   | não         | lista de nomes de item | nenhum       | Todas as receitas que fabricam um destes itens. Um nome que começa por `#` é um nome de dicionário de minérios e corresponde a toda a receita cujo resultado nele está                                                                                                                                                                                                                                                                                                                        |
| `inputs`                    | não         | lista de nomes de item | nenhum       | Todas as receitas com um ingrediente em que encaixe um destes itens. Um nome que começa por `#` é um nome de dicionário de minérios                                                                                                                                                                                                                                                                                                                                                           |
| `groups`                    | não         | lista de texto         | nenhum       | Todas as receitas cujo texto `group` seja um destes                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `regex`                     | não         | lista de texto         | nenhum       | Uma expressão regular Java que corresponde a qualquer parte do nome da receita (encontrada, não uma correspondência inteira; ancora-a com `^` e `$`).                                                                                                                                                                                                                                                                                                                                         |
| `match`                     | não         | `any` ou `all`         | `any`        | `any`: uma receita fica bloqueada quando qualquer chave indicada lhe corresponde. `all`: só quando lhe correspondem todas as chaves indicadas; dentro de uma chave basta qualquer um dos seus valores. Qualquer outro valor regista uma linha e não seleciona nada, pelo que o ficheiro é ignorado                                                                                                                                                                                            |
| `types`                     | não         | lista                  | nenhum       | No 1.12.2 nomeia tipos de receita: `minecraft:crafting` (com forma e sem forma), `minecraft:smelting`, um id de ponte como `ie:crusher`, ou um padrão como `ie:*`. Com `match` a `any`, seleciona tipos inteiros; com `all`, restringe as outras chaves aos tipos indicados                                                                                                                                                                                                                   |
| `paths`                     | não         | lista                  | nenhum       | Não disponível no 1.12.2, que lê os ingredientes do objeto da receita. O registo indica-o uma vez por ficheiro e a chave é ignorada                                                                                                                                                                                                                                                                                                                                                           |
| `team`, `notTeam`           | não         | texto ou lista         | nenhum       | A equipa do quadro de pontuação em que o jogador tem de estar (uma delas, numa lista), ou em que não pode estar. `anyTeam` (`true`) exige que o jogador esteja numa equipa qualquer, e `tag` exige todas as etiquetas do quadro dadas, definidas com `/tag`, para que uma fase de `RdplApi` possa abrir o bloqueio                                                                                                                                                                            |
| `scoreOf`                   | não         | `player` ou `team`     | `player`     | De quem é a linha que `objective` lê: a do próprio jogador, ou a linha da equipa do jogador, que é onde os ficheiros de pontuação escrevem os totais das equipas                                                                                                                                                                                                                                                                                                                              |
| `anyTeam`, `tag`            | não         | booleano, lista        | nenhum       | Ver a linha de `team`                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `objective`, `scoreAtLeast` | não         | texto, número inteiro  | nenhum       | A pontuação do jogador no objetivo tem de ser pelo menos esta. São precisos os dois                                                                                                                                                                                                                                                                                                                                                                                                           |
| `dietAtLeast`               | não         | inteiro, 1 ou mais     | nenhum       | As refeições memorizadas do jogador têm pelo menos este número de alimentos diferentes, ou, com `dietCount` `lifetime`, todos os alimentos que o jogador alguma vez comeu. Precisa de um ficheiro Food variety, ou nunca é cumprido                                                                                                                                                                                                                                                           |
| `dietCount`                 | não         | `memory`, `lifetime`   | `memory`     | O que `dietAtLeast` conta: as refeições memorizadas, ou cada alimento diferente que o jogador alguma vez comeu                                                                                                                                                                                                                                                                                                                                                                                |
| `data`                      | não         | objeto ou lista        | nenhum       | Verificações de dados sincronizados que o jogador tem de cumprir, escritas como o `data` de um portal de geração. Todas as verificações têm de se cumprir. Qualquer um de `data`, `worn` e `gate` também conta como uma condição para um bloqueio sem `advancement`                                                                                                                                                                                                                           |
| `worn`                      | não         | nome de item           | nenhum       | Um item que o jogador tem de vestir numa ranhura de armadura, ou numa ranhura de Baubles quando o Baubles está instalado                                                                                                                                                                                                                                                                                                                                                                      |
| `gate`                      | não         | id de portão           | nenhum       | Um [portão](06-the-world-2.md#passagens) que o jogador tem de ter desbloqueado. Um portão que nada define nunca abre                                                                                                                                                                                                                                                                                                                                                                          |
| `message`                   | não         | texto                  | nenhum       | Mostrado acima da barra de atalhos a um jogador cujo fabrico este bloqueio impede. No máximo uma vez a cada 2 segundos por jogador e ficheiro. Um bloqueio sem ele impede em silêncio, como antes                                                                                                                                                                                                                                                                                             |
| `tooltip`                   | não         | texto                  | nenhum       | Uma linha acrescentada à dica de ferramenta de um item que este ficheiro seleciona através de `outputs`, enquanto a equipa do jogador, ou uma pontuação que o cliente tem, fizer falhar o bloqueio. Os bloqueios que selecionam por `names`, `namespaces`, `regex`, `inputs` ou `groups` não mostram dica, já que uma dica conhece o item, não a receita. Com `match` a `all`, um bloqueio que indica `outputs` com outra chave também não mostra nenhuma, embora o fabrico continue impedido |

Um jogador sem o progresso vê vazia a casa de resultado de uma receita correspondente, na mesa de trabalho, na grelha 2x2 do inventário e quando o livro de receitas preenche a grelha; quem o tem fabrica como de costume. Os fornos, as bigornas e os fabricadores automáticos não são retidos. Vários ficheiros acumulam-se, e uma receita que corresponde a dois ficheiros exige os dois progressos. Um ficheiro que não seleciona nenhuma receita é ignorado e o registo avisa. Um ficheiro que nomeia um progresso que nenhum pack define bloqueia toda a gente, e o registo avisa disso no arranque do servidor e após um refield. O JEI esconde ao jogador que não pode fabricar as receitas que um bloqueio impede, e volta a mostrá-las quando o bloqueio abre; o servidor diz a um cliente com mod quais as receitas impedidas, e a um cliente vanilla não se diz nada. Um ficheiro com `message` também indica ao jogador o motivo.

## Regras de fabrico

*fabrico, saque e comércio*

`<namespace>/craft_rules/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Altera o que certas receitas de fabrico com nome fabricam, o que deixam na grelha e quem as pode fabricar, por jogador.

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": [
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal" },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1 }
  ],
  "deny": "Only smiths can craft this",
  "scriptFile": "scripts/rune_craft.js"
}
```

Uma regra pode correr um script sozinha, e `when` também pode ter um. Aqui o script de `when` recebe um argumento `rank`, e o script do resultado inclui primeiro um ficheiro partilhado:

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "scriptFile": "scripts/smith_only.js", "args": { "rank": 2 } },
  "scriptFile": "scripts/rune_craft.js",
  "include": ["scripts/rune_common.js"]
}
```

| Chave        | Obrigatório | Valor                                  | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------ | ----------- | -------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não         | lista de textos                        | nenhum       | Ids de mods, namespaces de packs ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `recipes`    | sim         | objeto                                 | nenhum       | As receitas de fabrico abrangidas pela regra, com as mesmas chaves e o mesmo `match` de [Remoções de receitas](#remoções-de-receitas). Um ficheiro que não seleciona receita nenhuma é ignorado e o registo diz isso                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `when`       | não         | objeto                                 | nenhum       | O que o fabricador tem de cumprir, todas as chaves indicadas: as mesmas condições de jogador de [Bloqueios de receitas](#bloqueios-de-receitas) (`tag`, `objective` com `scoreAtLeast`, `gate` e as restantes), mais `advancement` e `dimensions` (um nome como `minecraft:the_nether`, ou uma lista, em que basta um)                                                                                                                                                                                                                                                                                                                                                                      |
| `result`     | não         | objeto                                 | nenhum       | Alterações ao resultado: `count` (1 ou mais, nunca acima do limite da pilha), `copy` (uma lista de `damage`, `enchantments`, `name`, `nbt`) com `from` (o ingrediente de onde vêm: `armor`, `tool`, `weapon`, `book`, um item ou um nome `#` do dicionário de minérios, como na transferência), e `set` (NBT em texto, fundido no resultado)                                                                                                                                                                                                                                                                                                                                                |
| `remainders` | não         | objeto                                 | nenhum       | O que um ingrediente deixa na grelha. Ou um objeto, com cada chave a ser um nome de item ou um nome `#` do dicionário de minérios e cada valor o item que fica para trás, ou uma lista de entradas com um `ingredient`, um item `returns` e um `slot` opcional. `slot` é o índice da ranhura da grelha a partir de 0, linha a linha, o mesmo do próprio inventário de fabrico: 0 a 8 na mesa de fabrico e 0 a 3 na grelha 2x2 do inventário, por isso a ranhura 5 não existe aí. Com `slot`, a entrada aplica-se só a essa ranhura; sem ele, aplica-se a todas. Uma ranhura que a grelha em uso não tem regista no log uma linha com o nome da regra e a ranhura, e essa entrada é ignorada |
| `deny`       | não         | texto                                  | nenhum       | Mostrado acima da barra de atalhos a um jogador cujo `when` falha, no máximo uma vez a cada 2 segundos por jogador e ficheiro. `card:<id>` mostra essa carta em vez disso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `script`     | não         | texto                                  | nenhum       | Texto de script em linha, no lugar de `scriptFile`, nunca os dois. Corre e devolve da mesma forma que `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `args`       | não         | objeto                                 | nenhum       | Os valores que o script lê como `args`. Um valor que não seja um objeto é registado e ignorado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `include`    | não         | `scripts/<nome>.js` ou uma lista deles | nenhum       | Ficheiros de script que correm primeiro, no mesmo âmbito que o script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `scriptFile` | não         | `scripts/<nome>.js`                    | nenhum       | Um script executado para um jogador que cumpre `when`. Vê `rdpl`, `player`, `result` (uma cópia da pilha do resultado) e `inputs` (as pilhas da grelha, uma lista de cópias). Devolver uma pilha de itens faz dela o resultado, devolver `"cancel"` deixa a ranhura de resultado vazia, e qualquer outra coisa mantém o resultado e regista um erro                                                                                                                                                                                                                                                                                                                                         |

Uma regra pode ter um script sozinha, ao lado de `recipes`, sem outra chave. Um `when` também aceita um membro `script`, e uma regra de fabrico cujo script devolve `"cancel"` recusa o fabrico. A lista completa do contrato de script está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

Um jogador que falha `when` vê vazia a ranhura de resultado de uma receita abrangida, na mesa de fabrico e na grelha 2x2 do inventário, e aparece o `deny`; quem cumpre fabrica como de costume. A receita é intercetada, por isso um clique normal e um shift-clique dão o mesmo resultado, e um cliente vanilla vê-o através da atualização da ranhura. Uma receita que nenhuma regra seleciona fica como está. Quando várias regras selecionam uma receita, aplicam-se por ordem de ficheiro, e a primeira cujo `when` falha termina a verificação. O fabrico através da grelha de outro mod, do JEI e da automação recebe o resultado e os restos alterados, mas não `when`, `deny` nem o script. Uma mesa de fabrico de outro mod que não usa a atualização da grelha vanilla também salta `when`, `deny` e o script, por isso fabrica a receita para toda a gente. As regras são lidas enquanto o jogo constrói as receitas no arranque, por isso uma alteração precisa de um reinício, e `config` `recipes.swaps` a `false` desliga a pasta. O registo resume: `Gave N crafting recipe(s) a craft rule`.

## Geradores

*fabrico, saque e comércio*

`<namespace>/for_each/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Um gerador escreve ficheiros do pack a partir de um modelo, uma vez por cada item, bloco, entidade, valor ou receita que corresponda, pelo que uma família de lingotes precisa de um ficheiro em vez de uma dúzia. O primeiro exemplo cria um item de pó, a sua receita e o seu modelo para dois lingotes. O segundo cria uma receita a partir de cada receita que o seletor encontra.

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "assets/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": { "meta": 0 } }
    },
    "assets/mypack/recipes/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [{ "item": "{ingot.id}", "data": 0 }],
      "result": { "item": "mypack:{ingot.path}_dust", "data": 0 }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "item/generated",
      "textures": { "layer0": "{ingot.id}" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_block"] }, "as": "r" },
  "files": {
    "assets/mypack/recipes/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [
        { "item": "{r.result.id}", "data": 0 },
        { "item": "{r.result.id}", "data": 0 }
      ],
      "result": { "item": "minecraft:diamond", "data": 0 }
    }
  }
}
```

Um gerador também pode construir os seus ficheiros com um script, em vez de um modelo. O script corre uma vez por correspondência e lê-o como `match`, com as chaves que os marcadores usam, pelo que `{ingot.name}` é `match.name`. Devolve os caminhos e o seu JSON, e `args` e `include` funcionam como em qualquer definição:

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "scriptFile": "scripts/ingot_files.js",
  "args": { "prefix": "mypack" },
  "include": ["scripts/names.js"]
}
```

| Chave                                    | Obrigatório        | Valor                                  | Predefinição | O que faz                                                                                                                                                                                                  |
| ---------------------------------------- | ------------------ | -------------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                               | não                | lista de textos                        | nenhum       | Ids de mods, namespaces de packs ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                |
| `for_each`                               | sim                | objeto                                 | nenhum       | O que percorrer, com exatamente um de `items`, `blocks`, `entities`, `values` ou `recipes`, e `as`, o prefixo dos marcadores                                                                               |
| `for_each.items`, `.blocks`, `.entities` | não                | lista de textos                        | nenhum       | Os ids a corresponder. Cada entrada é um id, uma forma `id@meta`, uma expressão regular, `namespace:*` ou `#` seguido de um nome de dicionário de minérios                                                 |
| `for_each.values`                        | não                | lista de objetos                       | nenhum       | Uma correspondência por objeto. `{as.<chave>}` lê essa chave do objeto, com pontos para as chaves aninhadas                                                                                                |
| `for_each.recipes`                       | não                | seletor de receitas                    | nenhum       | Seleciona receitas com as mesmas chaves das [remoções de receitas](#remoções-de-receitas) e dos [bloqueios de receitas](#bloqueios-de-receitas). Um seletor nunca seleciona uma receita que um gerador fez |
| `for_each.as`                            | sim                | texto                                  | nenhum       | O prefixo dos marcadores, `ingot` em `{ingot.id}`                                                                                                                                                          |
| `files`                                  | não, com um script | objeto                                 | nenhum       | Cada chave é um caminho completo do pack, `assets/<namespace>/<pasta>/<nome>.json`, e cada valor é o modelo JSON escrito nesse caminho                                                                     |
| `script`                                 | não                | texto                                  | nenhum       | Texto de script em linha, no lugar de `scriptFile`, nunca os dois. Devolve um objeto de caminho de saída para JSON, como no exemplo acima                                                                  |
| `args`                                   | não                | objeto                                 | nenhum       | Os valores que o script lê como `args`. Um valor que não seja um objeto é registado e ignorado                                                                                                             |
| `include`                                | não                | `scripts/<nome>.js` ou uma lista deles | nenhum       | Ficheiros de script que correm primeiro, no mesmo âmbito que o script                                                                                                                                      |
| `scriptFile`                             | não                | caminho                                | nenhum       | Um ficheiro de script, executado da mesma forma que `script`, no lugar dele, nunca os dois. Devolve um objeto de caminho de saída para JSON, como no exemplo acima                                         |

Os marcadores são preenchidos em cada valor de texto e em cada chave de objeto, pelo que funcionam em caminhos de ficheiros e em nomes dentro de um modelo.

| Marcador                                                       | Disponível para          | O que contém                                                                                                                                                     |
| -------------------------------------------------------------- | ------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `{as.id}`                                                      | itens, blocos, entidades | O id completo, `minecraft:iron_ingot`                                                                                                                            |
| `{as.namespace}`, `{as.path}`                                  | itens, blocos, entidades | As duas metades do id                                                                                                                                            |
| `{as.name}`                                                    | itens, blocos, entidades | A parte do nome do id                                                                                                                                            |
| `{as.meta}`                                                    | itens, blocos            | O meta de uma entrada `id@meta`                                                                                                                                  |
| `{as.<key>}`                                                   | valores                  | Essa chave do objeto, com pontos para as chaves aninhadas                                                                                                        |
| `{r.name}`, `{r.id}`, `{r.namespace}`, `{r.path}`, `{r.group}` | receitas                 | O nome da receita, o id, as duas metades do id e o seu grupo. Aqui `r` representa o teu `as`                                                                     |
| `{r.result.id}`, `{r.result.meta}`, `{r.result.count}`         | receitas                 | O resultado da receita                                                                                                                                           |
| `{r.ingredient}`, `{r.ingredients.N}`                          | receitas                 | O primeiro ingrediente, e o ingrediente número `N`. Um ingrediente aparece como `ns:item@meta`, ou como `#oreName` para um ingrediente de dicionário de minérios |

Um marcador desconhecido salta essa correspondência com um erro no registo que o indica; as outras correspondências são escritas na mesma. Uma receita cujo ingrediente é um conjunto de itens sem relação deixa esse campo de fora, pelo que um modelo que o usa salta essa receita.

Os geradores correm em quatro passagens, por esta ordem:

| Passagem | O que corre                                                                                                                                          |
| -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| registry | Geradores que correspondem por id, expressão regular ou `values`. É a única passagem que pode escrever ficheiros de `items/` ou `blocks/`            |
| tags     | Geradores com qualquer seletor `#`. Veem o dicionário de minérios tal como está no evento de receitas, com os ficheiros `oredict/` do pack incluídos |
| recipes  | Geradores com `for_each.recipes`                                                                                                                     |
| assets   | Geradores cujos ficheiros são todos modelos, texturas, blockstates, lang ou sons. Correm só no cliente                                               |

Um gerador de tags ou de receitas que escreva ficheiros de `items/` ou `blocks/` é rejeitado por inteiro. Na 1.12.2, uma expressão regular ou `namespace:*` num gerador que cria itens ou blocos só vê ids vanilla, porque as definições de itens carregam antes de os outros mods registarem os seus, pelo que deves nomear os ids de outro mod numa lista. Um gerador só de assets vê os ids de todos os mods.

Os ficheiros de receita na 1.12.2 podem ser só de fabrico (`minecraft:crafting_shaped`, `minecraft:crafting_shapeless`, `forge:ore_shaped` ou `forge:ore_shapeless`) ou um ficheiro `furnace/`. Qualquer outro tipo é registado como precisando de uma ponte e ignorado.

Os ficheiros gerados atuam como ficheiros de pack comuns para remoções, trocas, bloqueios e o resto. Um ficheiro que o pack traz à mão no mesmo caminho ganha, e o registo diz isso. `/rdplserver dump generated` escreve cada ficheiro gerado para `rdpl_generated/` na pasta do servidor, que é a forma mais rápida de verificar um modelo.

Um caminho de script que a passagem não consegue escrever, por não estar em `assets/<namespace>/<pasta>/<nome>.json` ou por a sua pasta não ser lida nessa passagem, é registado e só esse caminho é saltado; os outros caminhos continuam a ser escritos.

`/rdplserver reload` volta a correr os geradores. Uma alteração ao resultado em `items/`, `blocks/`, `recipes/`, `furnace/` ou `oredict/` precisa de um reinício, e a linha do registo `Generators reload: <n> file(s) differ from startup, restart needed` diz quantos ficheiros são. Os outros dados e os assets recarregam ao vivo. Duas linhas em `logs/rdpl.log` mostram o que correu: `Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped` e `Generators <file id>: for_each.recipes matched <n>`.

## Dicas de ferramenta

*itens, blocos e encantamentos*

`<namespace>/tooltips/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Cada linha é uma chave de idioma quando os ficheiros de idioma carregados a têm, e texto simples caso contrário. As linhas de um item entram no fim, a cinzento; as de um encantamento ficam logo abaixo do nome, tanto num livro encantado como num item encantado. `content.tooltips` na configuração desliga a pasta.

```json
{
  "items": [
    { "item": "mypack:ruby:1", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } },
    { "item": "mypack:ruby_ring", "lines": ["Hums while you wear the crown."], "when": { "worn": "mypack:crown", "holds": "minecraft:diamond", "advancement": "mypack:quest/ring" } },
    { "item": "#gemRuby", "lines": ["A cut ruby of any mod."] },
    { "item": "minecraft:potion", "potion": "minecraft:healing", "lines": ["Smells of copper and honey."] },
    { "item": "mypack:relic", "clear": true, "lines": ["Nothing is known about it."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Cuts anything."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" }
  ],
  "enchantments": [
    { "enchantment": "minecraft:sharpness", "lines": ["Extra damage to every mob."] }
  ]
}
```

| Chave          | Obrigatório | Valor            | Predefinição | O que faz                                            |
| -------------- | ----------- | ---------------- | ------------ | ---------------------------------------------------- |
| `items`        | não         | lista de objetos | nenhum       | Linhas adicionadas a itens e blocos                  |
| `enchantments` | não         | lista de objetos | nenhum       | Linhas adicionadas abaixo do nome de um encantamento |

Uma entrada de `items` ou `enchantments` aceita estas chaves.

| Chave         | Obrigatório | Valor                 | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------- | ----------- | --------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | sim         | nome de item          | nenhum       | O item, ou o item de um bloco. `:meta` a seguir ao nome escolhe uma variante, `:*` escolhe todas, `#nome` apanha todos os itens com esse nome de dicionário de minérios e `*` apanha todos os itens. Só uma entrada em `items` o leva, e uma entrada mais exata nunca esconde uma geral: cada entrada que corresponde acrescenta as suas linhas                                                                                                                                                                                                                |
| `potion`      | não         | nome de tipo de poção | nenhum       | Só uma entrada de `items`: as linhas mostram-se só numa pilha deste tipo de poção, como `minecraft:strong_healing` ou `minecraft:water`, para que uma garrafa, poção de arremesso ou poção de permanência possa levar linhas por tipo. Se for omitido, a entrada corresponde ao que o seu `item` corresponder. Um nome que não é um tipo de poção ignora a entrada e regista-o                                                                                                                                                                                 |
| `enchantment` | sim         | nome de encantamento  | nenhum       | O encantamento que recebe as linhas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `lines`       | sim         | lista de textos       | nenhum       | Chaves de idioma ou texto simples, por ordem. Uma entrada de `items` com `clear` ou `regex` pode omitir esta chave                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `shift`       | não         | booleano              | `false`      | `true`: as linhas só aparecem enquanto o jogador segura Shift, para que um item possa levar uma dica curta e o resto a pedido. `false`: aparecem sempre                                                                                                                                                                                                                                                                                                                                                                                                        |
| `position`    | não         | inteiro, 0 ou mais    | nenhum       | Onde vão as linhas. `0` põe-nas logo abaixo do nome do item, ou logo abaixo do nome do encantamento numa entrada de encantamento; `1` põe-nas uma linha mais abaixo. Um número para além do fim da dica acrescenta-as no fim. Sem ele, as linhas de item vão por último e as de encantamento logo a seguir ao nome. Um número negativo é registado no log e a entrada é ignorada                                                                                                                                                                               |
| `replace`     | não         | booleano              | `false`      | `true`: a primeira das linhas da entrada ocupa o lugar da linha que já está em `position`, e as seguintes são acrescentadas depois dela. `false`: as linhas são acrescentadas sem remover nada. Precisa de `position`: sem ele o log diz isso e as linhas são acrescentadas no fim. Nada é substituído quando `position` está para além do fim da dica                                                                                                                                                                                                         |
| `when`        | não         | objeto                | nenhum       | Mostra as linhas só enquanto as verificações se cumprirem. `data`: uma verificação ou uma lista, como em [Dados sincronizados](05-creatures-and-hazards-1.md#dados-sincronizados). `worn`: um item que quem olha veste numa ranhura de armadura ou, com Baubles, numa ranhura de bauble. `holds`: um item em qualquer das mãos. `advancement`: um id de progresso que o jogador completou. Cada chave dada tem de se cumprir, e um item de `worn` ou `holds` aceita `:meta` e `:*` como `item`. Qualquer outra chave é registada no log e a entrada é ignorada |
| `clear`       | não         | booleano              | `false`      | Só uma entrada de `items`. `true`: cada linha da dica, exceto o nome do item, é retirada primeiro, e depois as linhas da entrada são acrescentadas como de costume                                                                                                                                                                                                                                                                                                                                                                                             |
| `regex`       | não         | texto                 | nenhum       | Só uma entrada de `items`. Uma expressão regular (sintaxe Java). Cada linha em que encontra correspondência é retirada, nunca o nome do item. Com `replace` a `true`, as linhas da entrada tomam antes o lugar da primeira linha que corresponde, e nada é acrescentado quando nenhuma linha corresponde. `position` não é necessário com `regex`. Um padrão inválido regista no log o ficheiro, o item e o padrão, e a chave é ignorada                                                                                                                       |

**Limpar e corresponder.** `lines` pode ser omitido de uma entrada de `items` que tenha `clear` ou `regex`. As linhas existentes são comparadas sem os códigos de formatação, por isso `regex` vê `Attack Damage`, nunca `§9+7 Attack Damage`, e o padrão pode corresponder em qualquer ponto da linha. Uma entrada com `clear` ou `regex` corre depois de todos os outros manipuladores do cliente com prioridade normal ou superior, por isso também retira linhas que outros mods acrescentem dessa forma, e as linhas do próprio pacote: linhas de peso, dieta, bloqueio, afixo e engaste, e as linhas de outras entradas para o mesmo item. As linhas da entrada são acrescentadas depois da remoção. As outras entradas mantêm o seu lugar como antes. Um mod que acrescente as suas linhas com a prioridade mais baixa pode correr depois disto, e essas linhas ficam. `clear` e `regex` só funcionam num cliente que tenha o pacote, e não com `vanillaClients` ligado.

**Valores do item.** Uma linha pode mostrar um valor guardado no item que está a ser visto. `{nbt:path}` é substituído pelo valor encontrado nesse caminho na tag do próprio item, e `{item:path}` faz o mesmo no 1.12.2. O caminho escreve-se como nomes separados por pontos, e uma parte que é um número inteiro escolhe esse lugar de uma lista, contando a partir de 0. Funciona em chaves de idioma e em texto simples.

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

Um número aparece como inteiro quando não tem fração, e um valor de texto aparece sem os seus códigos de cor. Algo que não está lá, um lugar para além do fim de uma lista, ou uma parte que contém mais valores em vez de um número ou texto, não mostra nada. Um `{nbt:}` sem caminho, e um `{nbt:` aberto que nunca é fechado com `}`, ficam na linha como estão escritos, e o vazio é registado no log.

Uma linha pode mostrar um valor sincronizado com `{data:name|fallback}`. O cliente lê os valores sincronizados que o servidor lhe enviou, por isso um cliente sem o mod, ou um servidor com `vanillaClients` ligado, nunca mostra uma entrada com `when`, e mostra a alternativa numa linha. As verificações de `worn`, `holds` e `advancement` leem o que o cliente do próprio jogador conhece, por isso precisam do pack também no cliente, e um `advancement` só aparece depois de o servidor ter dito ao cliente que o progresso está feito.

## Passagens de idioma

*entradas de idioma que dependem de uma condição*

`<namespace>/langgates/<name>/gate.json`

Uma passagem de idioma é um conjunto de entradas de idioma que um pacote só carrega enquanto o seu `requires` se cumpre, por isso um pacote pode trazer nomes alternativos por trás de uma opção do pacote, de um mod instalado ou de um ficheiro. As entradas ficam em `<namespace>/langgates/<name>/<lang>.lang`, escritas como os ficheiros de `lang/`, mas só com as entradas que mudam, e o `gate.json`, na mesma pasta, diz quando se aplicam. O nome da pasta é escolha tua.

Imagina que um pacote tem a opção `stupidNames` e quer que `Block A` apareça como `Stupid Block!` enquanto estiver a `true`:

    mypack/langgates/stupid_names/gate.json
    mypack/langgates/stupid_names/en_us.lang

```json
{
  "requires": ["config:stupidNames"]
}
```

e o `en_us.lang`, nessa pasta, traz a entrada alterada:

    tile.mypack:block_a.name=Stupid Block!

| Chave      | Obrigatório | Valor           | Predefinição     | O que faz                                                                                                                                                                   |
| ---------- | ----------- | --------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | não         | lista de textos | aplica-se sempre | Todas as entradas têm de se cumprir para a passagem se aplicar. As mesmas entradas de qualquer definição: um id de mod ou um espaço de nomes de pacote, `config:` e `file:` |

- O nome do ficheiro é o código do idioma, por isso `de_de.lang` só muda o alemão. Uma pasta com ficheiros de idioma e sem `gate.json` é ignorada, com um aviso.
- Enquanto a passagem se cumpre, as suas entradas são postas sobre o `lang/<lang>.lang` do mesmo espaço de nomes, e uma entrada da passagem vence a mesma chave aí. Uma passagem para um idioma de que o pacote não tem ficheiro acrescenta as entradas desse idioma enquanto se cumpre. Quando não se cumpre, o ficheiro base é lido como está.
- Todas as entradas do `requires` de uma passagem têm de se cumprir. Para um «ou», escreve duas pastas.
- As passagens aplicam-se pela ordem dos pacotes, depois pelo nome da pasta, e a posterior vence a chave. Uma passagem altera o ficheiro base seja qual for o pacote que o tenha, mas um ficheiro de idioma de um pacote que sobrepõe continua a vencer uma passagem de um pacote normal, vê [Pacotes de recursos: quem ganha](01-getting-started.md#pacotes-de-recursos-quem-ganha).
- As chaves do vanilla ou de outro mod vão numa passagem sob esse espaço de nomes, por exemplo `minecraft/langgates/<name>/en_us.lang`. Fica acima do ficheiro do próprio mod, por isso muda também os nomes do mod.
- Um id de mod em `requires` é aqui uma dependência obrigatória, como em todo o lado. Para um texto que só deve aparecer quando algo está instalado, usa antes uma entrada `file:` ou um espaço de nomes de pacote.
- Os ficheiros de idioma são lidos quando os recursos carregam, por isso uma passagem que depende de um mod ou de um ficheiro é decidida nessa altura, e F3+T lê-a de novo. Com uma opção `config:`, carregar em Concluído no ecrã de opções do pacote recarrega logo os ficheiros de idioma, sem o aviso de reinício.
- O idioma só é lido no cliente, por isso um servidor dedicado ignora a pasta. Um `<lang>.json` num pacote escrito para 1.20.1, 1.21.1 ou 26.x volta a `.lang` como os ficheiros de `lang/`; um pacote escrito para 1.12.2 usa só `.lang`.

## Poções, tipos de poção e preparação

*fabrico, saque e comércio*

`<namespace>/potions/*.json`

O caminho do ficheiro é o nome de registo do efeito, pelo que `mypack/potions/ruby_sight.json` regista `mypack:ruby_sight`, que um tipo de poção passa então a indicar.

```json
{
  "name": "effect.mypack.ruby_sight",
  "color": "C0304A",
  "badEffect": false,
  "beneficial": true,
  "instant": false,
  "effectiveness": 0.5,
  "icon": { "x": 0, "y": 0 },
  "iconTexture": "mypack:textures/gui/effects.png",
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40 },
  "breakSpeed": 0.8,
  "attributes": [
    { "attribute": "generic.movementSpeed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

| Chave           | Obrigatório | Valor                | Predefinição                                                    | O que faz                                                                                                          |
| --------------- | ----------- | -------------------- | --------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------ |
| `name`          | não         | chave de tradução    | `effect.<namespace>.<name>`                                     | O que o jogador vê                                                                                                 |
| `color`         | não         | cor hexadecimal      | `FFFFFF`                                                        | Cor das partículas                                                                                                 |
| `badEffect`     | não         | booleano             | `false`                                                         | `true`: conta como prejudicial, pelo que um olho de aranha fermentado o inverte. `false`: não conta                |
| `beneficial`    | não         | booleano             | `false`                                                         | `true`: apresentado como um efeito bom. `false`: não é                                                             |
| `instant`       | não         | booleano             | `false`                                                         | `true`: aplica-se uma vez em vez de ao longo do tempo. `false`: aplica-se ao longo do tempo                        |
| `effectiveness` | não         | número decimal       | `0.5`                                                           | Aceite e guardado, mas não faz nada: o vanilla nunca o lê                                                          |
| `icon`          | não         | objeto com `x` e `y` | `0`, `0`                                                        | Onde o ícone se situa na folha                                                                                     |
| `iconTexture`   | não         | caminho de textura   | o ícone do RDPL, ou a folha vanilla quando `icon` está definido | O teu próprio ícone de 18 por 18                                                                                   |
| `attributes`    | não         | lista de objetos     | nenhum                                                          | `attribute`, `uuid`, `amount` (`0.0`), `operation` (`0`)                                                           |
| `tickDamage`    | não         | objeto               | nenhum                                                          | Fere a entidade a uma taxa fixa enquanto o efeito durar. Ver [Comportamento das poções](#comportamento-das-poções) |
| `breakSpeed`    | não         | decimal, 0 a 16      | `1.0`                                                           | Multiplicador da velocidade de extração por nível                                                                  |
| `jump`          | não         | decimal, 0 a 16      | `1.0`                                                           | Multiplicador da força do salto por nível                                                                          |
| `blocksSprint`  | não         | booleano             | `false`                                                         | `true`: um jogador com o efeito não pode correr                                                                    |
| `noAI`          | não         | booleano             | `false`                                                         | `true`: uma criatura com o efeito tem a IA desligada até o efeito acabar                                           |

### Comportamento das poções

```json
{
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40, "halvesPerAmplifier": true,
                  "damageType": "magic", "fireImmuneMultiplier": 2.0, "ignoresHurtTime": false },
  "breakSpeed": 0.8,
  "jump": 0.75,
  "blocksSprint": true,
  "noAI": true
}
```

Estas chaves dão a um efeito de poção um comportamento próprio; um efeito sem elas funciona como antes.

`tickDamage` fere a entidade a cada `every` ticks, contados pelo tempo que resta ao efeito, como fazem o Veneno e o Definhamento. Cada golpe é `amount` mais `perAmplifier` por cada nível acima do primeiro, multiplicado por `fireImmuneMultiplier` numa entidade que o fogo não pode ferir (blazes, cubos de magma, porcos-zombis). Com `halvesPerAmplifier`, cada nível acima do primeiro reduz `every` para metade, como o Veneno acelera. Uma criatura que acabou de ser ferida ignora golpes menores durante meio segundo, por isso um `every` abaixo de 10 perde golpes, a menos que `ignoresHurtTime` seja `true`. Ao contrário do Veneno, este dano pode matar. Um tipo de dano de fogo (`lava`, `in_fire`, `on_fire`, `hot_floor`) nunca fere uma entidade que o fogo não pode ferir, por isso `fireImmuneMultiplier` precisa de outro tipo.

`breakSpeed` e `jump` multiplicam-se uma vez por nível: `0.8` no nível II é 0.8 × 0.8 = 0.64. `jump` escala o salto inteiro, incluindo o Impulso, para jogadores e criaturas. Vários destes efeitos multiplicam-se entre si. `blocksSprint` interrompe a corrida de um jogador a cada tick, como uma carga pesada com `sprint` desligado faz.

`noAI` desliga a IA de uma criatura, como faz a etiqueta `NoAI`, enquanto o efeito durar; os jogadores não são afetados. Quando o efeito passa ou é limpo, a IA volta, a menos que outro efeito `noAI` ainda esteja na criatura. Uma criatura que já tinha `NoAI` mantém-na. Enquanto está imobilizada, a criatura tem a etiqueta de quadro de pontuação `rdpl_potion_noai`, que o RDPL usa para saber o que alterou; não dês essa etiqueta tu mesmo.

Os saltos e a corrida do jogador são calculados no computador do próprio jogador, por isso estas chaves precisam do RDPL no cliente, como já precisam os efeitos de pack.

| Chave                             | Obrigatório | Valor                     | Predefinição | O que faz                                                                                                                                                                                    |
| --------------------------------- | ----------- | ------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tickDamage.amount`               | não         | decimal, 0 a 1000         | `1.0`        | Dano de cada golpe no nível I                                                                                                                                                                |
| `tickDamage.perAmplifier`         | não         | decimal, 0 a 1000         | `0.0`        | Dano acrescentado por cada nível acima do I                                                                                                                                                  |
| `tickDamage.every`                | não         | ticks inteiros, 1 a 72000 | `20`         | Ticks entre golpes                                                                                                                                                                           |
| `tickDamage.halvesPerAmplifier`   | não         | booleano                  | `false`      | `true`: cada nível acima do I reduz `every` para metade; em 0 golpeia a cada tick                                                                                                            |
| `tickDamage.damageType`           | não         | nome de dano              | `magic`      | `magic`, `wither`, `generic`, `lava`, `in_fire`, `on_fire`, `hot_floor`, `drown`, `fireworks`, ou qualquer outro nome para um dano próprio (a sua mensagem de morte é `death.attack.<name>`) |
| `tickDamage.fireImmuneMultiplier` | não         | decimal, 0 a 100          | `1.0`        | Multiplicador de dano em entidades que o fogo não pode ferir                                                                                                                                 |
| `tickDamage.ignoresHurtTime`      | não         | booleano                  | `false`      | `true`: cada golpe acerta por inteiro, mesmo logo após outro                                                                                                                                 |
| `breakSpeed`                      | não         | decimal, 0 a 16           | `1.0`        | Multiplicador da velocidade de extração por nível; `0` impede a extração                                                                                                                     |
| `jump`                            | não         | decimal, 0 a 16           | `1.0`        | Multiplicador da força do salto por nível; `0` impede o salto                                                                                                                                |
| `blocksSprint`                    | não         | booleano                  | `false`      | `true`: um jogador com o efeito não pode correr                                                                                                                                              |
| `noAI`                            | não         | booleano                  | `false`      | `true`: uma criatura com o efeito fica parada, com a IA desligada                                                                                                                            |

Um número fora do seu intervalo é registado no log e usa-se a predefinição.

### Tipos de poção

*poções, tipos de poção e preparação*

`<namespace>/potion_types/*.json`

O caminho do ficheiro é o nome de registo do tipo de poção, que um item `potion_bottle` passa então a indicar em `potionTypes`.

```json
{
  "baseName": "ruby_sight",
  "effects": [
    { "potion": "mypack:ruby_sight", "duration": 3600, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

| Chave      | Obrigatório | Valor            | Predefinição         | O que faz                                     |
| ---------- | ----------- | ---------------- | -------------------- | --------------------------------------------- |
| `baseName` | não         | texto            | o namespace e o nome | O nome a partir do qual o frasco é construído |
| `effects`  | sim         | lista de objetos |                      | Ver abaixo                                    |

Cada efeito aceita `potion` (obrigatório), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) e `showParticles` (`true`).

### Preparação de poções

*poções, tipos de poção e preparação*

`<namespace>/brewing/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" },
    { "from": "minecraft:awkward", "ingredient": "#gemRuby", "to": "minecraft:strong_healing" },
    { "from": "minecraft:awkward", "ingredient": "minecraft:ghast_tear", "to": "minecraft:regeneration", "remove": true }
  ]
}
```

Cada entrada é ou `input`, `ingredient` e `output`, que prepara um item a partir de outro, ou `from`, `ingredient` e `to`, que transforma um tipo de poção noutro. `ingredient` é obrigatório nos dois casos.

| Chave        | Significado                                                                                                                                                                                |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `input`      | O item colocado nas ranhuras de garrafa, com `output`                                                                                                                                      |
| `output`     | O item que sai, com `input`                                                                                                                                                                |
| `from`       | O tipo de poção colocado, com `to`                                                                                                                                                         |
| `to`         | O tipo de poção que sai, com `from`                                                                                                                                                        |
| `ingredient` | O item que vai na ranhura de cima. `#name` aceita qualquer item dessa entrada do dicionário de minérios                                                                                    |
| `requires`   | Mods ou packs que têm de estar presentes, para que uma receita possa ser ignorada sem que o ficheiro o seja                                                                                |
| `remove`     | `true` remove a receita que `from`, `ingredient` e `to`, ou `input`, `ingredient` e `output`, descrevem, em vez de acrescentar uma, incluindo as misturas do vanilla. Predefinição `false` |

Os ficheiros de preparação são lidos sempre que `content.brewing` está ligado, com ou sem `content.potions` e com clientes vanilla permitidos. Uma receita cuja entrada, ingrediente ou saída seja um item desativado é ignorada. Após `/rdpl reload`, as receitas que um pack acrescentou são retiradas e acrescentadas de novo a partir dos ficheiros como estão agora, e as que removeu voltam primeiro. Uma remoção só atinge misturas e receitas do tipo de poção ou da forma de item que indica, por isso uma garrafa alterada por `splash` ou `lingering` não é uma receita de preparação que possa remover.

## Encantamentos

*fabrico, saque e comércio*

`<namespace>/enchantments/*.json`

O caminho do ficheiro é o nome de registo do encantamento, pelo que `mypack/enchantments/venom_edge.json` regista `mypack:venom_edge`. Aplica-se aos itens da sua `category` e a cada item indicado em `items`; a mesa de encantamentos oferece-o, o saque transporta-o e os aldeões negoceiam-no como qualquer outro.

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "incompatible": ["mypack:solar_edge"],
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 }, "when": "night" },
    { "type": "attract_items", "radius": 6, "amount": { "base": 0.004, "perLevel": 0.002 } }
  ],
  "requires": ["mypack"]
}
```

| Chave          | Obrigatório | Valor                                                                                                                                      | Predefinição                                     | O que faz                                                                                                                                    |
| -------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | não         | chave de tradução                                                                                                                          | `enchantment.<namespace>.<name>`                 | O que o jogador vê                                                                                                                           |
| `maxLevel`     | não         | número inteiro de 1 a 255                                                                                                                  | `1`                                              | O nível mais alto. Um valor fora do intervalo é limitado, com uma linha de erro                                                              |
| `rarity`       | não         | `common`, `uncommon`, `rare`, `very_rare`                                                                                                  | `common`                                         | Com que frequência a mesa de encantamentos e o saque o escolhem: peso 10, 5, 2 ou 1                                                          |
| `slots`        | não         | lista de `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn`                                                                    | `["mainhand"]`                                   | Onde o item tem de estar na mão ou vestido para o encantamento valer. `worn` é uma ranhura de Baubles                                        |
| `category`     | não         | `all`, `armor`, `armor_head`, `armor_chest`, `armor_legs`, `armor_feet`, `weapon`, `digger`, `fishing_rod`, `breakable`, `bow`, `wearable` | nenhuma                                          | Os tipos de item que o aceitam. `weapon` são as espadas e `digger` são machados, picaretas e pás. `all` é qualquer item                      |
| `items`        | não         | lista de ids de itens, ou nomes de dicionário de minérios com `#`                                                                          | nenhum                                           | Outros itens que o aceitam também, ou os únicos quando não há `category`. `#ingotGold` nomeia todos os itens desse nome de minério           |
| `treasure`     | não         | booleano                                                                                                                                   | `false`                                          | `true`: só se encontra no saque ou em trocas, a mesa de encantamentos nunca o oferece. `false`: a mesa de encantamentos pode oferecê-lo      |
| `minCost`      | não         | objeto com `base` e `perLevel`                                                                                                             | `11` e `10`                                      | O poder de encantamento que o nível exige                                                                                                    |
| `maxCost`      | não         | objeto com `base` e `perLevel`                                                                                                             | o `base` de `minCost` mais 5, e o seu `perLevel` | O maior poder de encantamento em que o nível ainda aparece                                                                                   |
| `effects`      | não         | lista de objetos                                                                                                                           | nenhum                                           | O que o encantamento faz, ver abaixo                                                                                                         |
| `incompatible` | não         | lista de ids de encantamento                                                                                                               | nenhum                                           | Encantamentos que não podem partilhar um item com este, na mesa de encantamentos, na bigorna e no `/enchant`. Basta listá-lo de um dos lados |
| `requires`     | não         | lista de ids de mods                                                                                                                       | nenhum                                           | Ignora o ficheiro quando falta um desses mods                                                                                                |

Um ficheiro sem `category` e sem `items` é ignorado com uma linha de erro no registo, tal como um sem ranhura utilizável. Um id em `items` que nenhum mod instalado fornece não causa problema. Os custos seguem `base + perLevel * (level - 1)`.

Cada entrada de `effects` tem um `type`:

| Tipo            | Chaves                                  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                     |
| --------------- | --------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `protection`    | `from`, `amount`, `mode`                | Conta como pontos de proteção na armadura vestida, como fazem os encantamentos de proteção do vanilla. `from` lista `all`, `fire`, `fall`, `explosion` e `projectile` (`all` quando se omite, o que deixa de fora o dano que ignora a proteção). Com `mode` `fraction`, o `amount` é uma parte do dano retirado (0.01 é um por cento), somada nas peças vestidas e limitada a 1, em vez de pontos de proteção |
| `damage`        | `mob`, `amount`                         | Dano extra com a arma, contra mobs `any` (predefinição), `undead`, `arthropod` ou `illager`                                                                                                                                                                                                                                                                                                                   |
| `attract_items` | `radius`, `amount`                      | Puxa os itens largados na direção do portador ou de quem veste a cada tick. `radius` é em blocos (`4`, de 0.5 a 32), `amount` é a força com que cada tick empurra, em blocos por tick ao quadrado (a gravidade é 0.04). Os itens que ainda não podem ser apanhados ficam em paz                                                                                                                               |
| `apply_effect`  | `on`, `potion`, `duration`, `amplifier` | Dá um efeito de poção. `on` é `attack` (o mob atingido recebe-o, predefinição) ou `hurt` (o atacante recebe-o quando quem o usa é atingido). `potion` é obrigatório, `duration` é em ticks (`100`) e `amplifier` vai de 0 a 255 (`0`)                                                                                                                                                                         |

Uma ranhura `worn` tem efeito num item numa ranhura de Baubles, quando quem o veste acerta ou é ferido: `protection` reduz o dano que quem veste recebe (os pontos de todos os encantamentos vestidos somam-se até 20 no máximo, cada ponto 4 por cento, como no vanilla), `damage` acrescenta ao dano que causa em combate corpo a corpo, e `apply_effect` dá a sua poção em `attack` ou `hurt`. Sem Baubles não faz nada. Um anel vestido que protege do fogo e se usa em qualquer item:

```json
{
  "name": "enchantment.mypack.ember_ward",
  "maxLevel": 2,
  "slots": ["worn"],
  "category": "all",
  "items": ["#ingotGold"],
  "effects": [
    { "type": "protection", "from": ["fire"], "amount": { "base": 4, "perLevel": 2 } }
  ]
}
```

`amount` e `duration` usam o mesmo par `base` e `perLevel` dos custos, e `protection` arredonda ambos para baixo, para pontos inteiros, a menos que `mode` seja `fraction`. Um efeito `protection` numa ranhura que não é de armadura, e um `apply_effect` que indica uma poção desconhecida, são ignorados com uma linha de erro.

Todos os efeitos também aceitam `when`: `always` (a predefinição), `day` (hora do mundo de 0 a 12000) ou `night` (de 13000 a 23000), lido pelo relógio do mundo em que está o portador ou quem veste. O dia são as 24000 ticks do próprio mundo, não a duração de dia personalizada de um pack. Um efeito `damage` com `when` destina-se aos ataques de jogadores: uma criatura que empunhe o item pode ou não o receber. `mode` é lido só por `protection`, `radius` só por `attract_items`, e um valor fora das listas é registado no log e usa-se a predefinição.

O registo de encantamentos é guardado com o mundo, como as poções personalizadas. Remover o pack leva o servidor ao aviso do Forge sobre entradas em falta, que pede uma confirmação e antes faz uma cópia de segurança do mundo; um servidor dedicado espera por ela, a não ser que arranque com `-Dfml.queryResult=confirm`. O id continua reservado para que nenhum outro encantamento o assuma, os itens guardam-no na sua tag, o vanilla ignora-o enquanto o pack falta, e ele volta quando o pack volta.

Um ficheiro [vinculado à alma](#itens-vinculados-à-alma) também pode indicar um encantamento, para que cada pilha que o tenha fique com o jogador depois da morte.

## Trabalho na bigorna

*fabrico, saque e comércio*

`<namespace>/anvils/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Cada ficheiro é um trabalho.

Coloca o item indicado na ranhura esquerda de uma bigorna e o seu item `with` na direita, e a bigorna devolve o da esquerda com os encantamentos listados, ou o seu `result`, pelos níveis indicados; gasta-se um de cada, a menos que uma quantidade peça mais, e o resto de cada pilha fica na bigorna. Retirar o resultado também pode render um progresso, e o item pode ficar impedido de ser usado até esse progresso ser obtido: uma espada que só golpeia depois de trabalhada.

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "result": { "item": "minecraft:diamond_sword", "count": 1 },
  "advancement": "mypack:sword_rite",
  "grants": "mypack:sword_rite",
  "locks": true
}
```

Qualquer nome de dicionário de minérios ou `*` também funciona para os itens da esquerda e da direita, por isso isto aceita qualquer tábua e qualquer vara, e bloqueia as tesouras até o trabalho ser retirado:

```json
{
  "item": "#plankWood",
  "with": "#stickWood",
  "levels": 1,
  "enchantments": { "minecraft:unbreaking": 1 },
  "grants": "mypack:plank_rite",
  "locks": true
}
```

| Chave                                                                       | Obrigatório | Valor                                     | Predefinição       | O que faz                                                                                                                                                                                                                                                                                                                                                                                            |
| --------------------------------------------------------------------------- | ----------- | ----------------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                                                      | sim         | nome de item, ou `{ "item", "count" }`    |                    | O que vai na ranhura esquerda e quantos dele um trabalho consome, um por predefinição; o resto da pilha fica para o seguinte. `{ "item": "minecraft:coal", "count": 8 }` com um `result` de diamante são oito carvões para um diamante. Metadados como `minecraft:dye:4`. Pode também ser `#oreName` para qualquer item registado com esse nome de dicionário de minérios, ou `*` para qualquer item |
| `with`                                                                      | sim         | nome de item, ou `{ "item", "count" }`    |                    | O que vai na ranhura direita e quantos dele se gastam, um por predefinição: `{ "item": "minecraft:coal", "count": 10 }` exige uma pilha de pelo menos dez e consome dez. A bigorna nunca se manifesta perante um item isolado, por isso cada trabalho é um par. Aceita as mesmas formas de `#oreName`, `*` e metadados que `item`                                                                    |
| `result`                                                                    | não         | nome de item, ou `{ "item", "count" }`    | o item da esquerda | O que sai no lugar do item da esquerda, e quantos, um por predefinição, mantendo as tags do item da esquerda, pelo que uma picareta de ferro inquebrável e dez carvões podem voltar como uma picareta de diamante inquebrável. Os encantamentos vão para o que sair                                                                                                                                  |
| `levels`                                                                    | não         | número inteiro                            | `1`                | Os níveis de experiência que o trabalho custa, no mínimo 1                                                                                                                                                                                                                                                                                                                                           |
| `enchantments`                                                              | não         | objeto de nome de encantamento para nível | nenhum             | Com que o item volta. Um nível que ele já tenha nessa altura ou acima é deixado como está e, não havendo nada a subir, a bigorna não oferece nada, a menos que `grants` esteja definido                                                                                                                                                                                                              |
| `grants`                                                                    | não         | `namespace:path`                          | nenhum             | Um progresso obtido quando o trabalho é retirado. Inclui-a em `advancements/` com um critério `impossible`, para que mais nada a conceda                                                                                                                                                                                                                                                             |
| `locks`                                                                     | não         | booleano                                  | `false`            | `true`: enquanto o jogador não tiver `grants`, o item não pode ser brandido, usado num bloco ou numa entidade, nem servir para escavar; é-lhe dito o que aguarda quando lhe chega à mão. Colocá-lo na bigorna continua permitido, e é assim que se desbloqueia. `false`: nada fica bloqueado                                                                                                         |
| `advancement`                                                               | não         | `namespace:path`                          | nenhum             | Um avanço que o jogador tem de ter antes de o trabalho ser oferecido, pelo que sem ele o espaço de resultado fica vazio. Ao contrário de `grants`, que o trabalho ganha, este é exigido ao trabalho                                                                                                                                                                                                  |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | não         | como as chaves `needs` de um item         | nenhum             | As chaves de estatuto, iguais às `needs` de um item: o trabalho só é oferecido a um jogador que as cumpra                                                                                                                                                                                                                                                                                            |
| `requires`                                                                  | não         | lista de textos                           | nenhum             | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar todas presentes, ou o ficheiro é ignorado                                                                                                                                                                                                                                                                                    |

O trabalho de bigorna de um mob ignora `advancement` e as chaves de estatuto, já que um mob não tem avanços nem estatuto de equipa.

As reparações e combinações próprias da bigorna ficam intactas: isto só responde quando a esquerda contém um item indicado e a direita contém o seu `with`.

Um mob com `collectsExperience` também gasta aqui os seus níveis. Enquanto tem `item` na mão principal e `with` na mão secundária e tem `levels` para pagar, caminha até uma bigorna a até 16 blocos e trabalha-a quando está a até 3 blocos: os níveis saem dos seus como saem dos de um jogador, `with` é consumido, a bigorna desgasta-se como sob um jogador, e o resultado do trabalho fica na sua mão principal. Ao passar por cima de um item largado que algum trabalho de bigorna indique em `with`, apanha-o para a mão secundária. `grants` e `locks` só dizem respeito a jogadores, pelo que um mob não obtém nada de `grants` e nenhum bloqueio o impede.

### Demasiado caro

Um ficheiro com `tooExpensive` muda o ponto em que a bigorna desiste. Um trabalho que custe esse número de níveis ou mais mostra «Demasiado caro!» e não pode ser retirado, exceto no modo criativo, e uma simples mudança de nome continua a custar no máximo menos um nível. A chave pode estar num ficheiro próprio ou ao lado de um trabalho, e vale o ficheiro carregado em último lugar.

```json
{
  "tooExpensive": 60
}
```

| Chave          | Obrigatório | Valor                        | Predefinição | O que faz                                                                     |
| -------------- | ----------- | ---------------------------- | ------------ | ----------------------------------------------------------------------------- |
| `tooExpensive` | sim         | número inteiro, de 1 a 32767 | `40`         | O custo em níveis a partir do qual um trabalho na bigorna fica demasiado caro |

### Regras da bigorna

Um ficheiro com `match` muda a forma como a bigorna repara e combina o item que indica. Uma chave que fica de fora mantém a maneira do vanilla, por isso um ficheiro só com `match` funciona exatamente como o vanilla. A mudança de nome nunca é tocada: o seu nível e o custo de trabalho anterior que os itens levam continuam a somar-se a qualquer custo definido aqui. O JEI lista cada trabalho de bigorna da pasta `anvils` numa categoria Anvil Work, com a entrada esquerda, a entrada direita, o resultado e o custo em níveis.

```json
{
  "match": "minecraft:iron_sword",
  "advancement": "mypack:sword_rite",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| Chave                                                                       | Obrigatório | Valor                                                         | Predefinição                            | O que faz                                                                                                                                                                            |
| --------------------------------------------------------------------------- | ----------- | ------------------------------------------------------------- | --------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `match`                                                                     | sim         | nome de item, `#` e um nome do dicionário de minérios, ou `*` |                                         | O item da ranhura esquerda a que a regra se aplica. Um nome de item vence um nome do dicionário e este vence `*`; entre dois do mesmo tipo vale o ficheiro carregado em último lugar |
| `advancement`                                                               | não         | `namespace:path`                                              |                                         | Um avanço que o jogador tem de ter antes de a regra se aplicar. Sem o cumprir, a bigorna responde como o vanilla                                                                     |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | não         | como as chaves `needs` de um item                             |                                         | As chaves de estatuto, iguais às `needs` de um item. Sem o cumprir, a bigorna responde como o vanilla                                                                                |
| `repairWith`                                                                | não         | nome de item, `#` e um nome do dicionário de minérios, ou `*` | o material de reparação do próprio item | O que o repara a partir da ranhura direita                                                                                                                                           |
| `repairPerUnit`                                                             | não         | número acima de 0 até 1                                       | `0.25`                                  | A parte da durabilidade total que cada item de reparação devolve                                                                                                                     |
| `repairCost`                                                                | não         | número inteiro de 1 a 32767, ou `{ "multiplier": n }`         | vanilla                                 | Os níveis que custa uma reparação. Um número substitui o preço vanilla, e um multiplicador acima de 0 até 100 ajusta-o, arredondado e no mínimo 1                                    |
| `combineCost`                                                               | não         | como `repairCost`                                             | vanilla                                 | O mesmo para juntar dois desse item                                                                                                                                                  |
| `bookCost`                                                                  | não         | como `repairCost`                                             | vanilla                                 | O mesmo para um livro encantado na ranhura direita                                                                                                                                   |
| `penalty`                                                                   | não         | `"vanilla"`, `"none"` ou `{ "factor": n }`                    | `"vanilla"`                             | Como o custo de trabalho anterior cresce a cada uso. O vanilla duplica-o e soma um, `none` deixa-o onde está, e um fator de 0 a 16 multiplica-o e soma um                            |
| `repair`                                                                    | não         | booleano                                                      | `true`                                  | `true`: a bigorna repara-o. `false`: a bigorna não o repara                                                                                                                          |
| `combine`                                                                   | não         | booleano                                                      | `true`                                  | `true`: a bigorna junta dois deles. `false`: a bigorna não junta dois deles; os livros encantados continuam a aplicar-se                                                             |
| `requires`                                                                  | não         | lista de textos                                               | nenhum                                  | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar todas presentes, ou o ficheiro é ignorado                                                                    |

## Afixos e engastes

*fabrico, saque e comércio*

`<namespace>/affixes/*.json`, `<namespace>/gems/*.json`

Os nomes dos ficheiros são à tua escolha, só as pastas são lidas, e vários ficheiros acumulam-se. Um ficheiro de afixos nomeia um item e os bónus que ele pode sortear, e um ficheiro de gema nomeia um item que encaixa num engaste.

Um item correspondente é sorteado uma vez, na primeira vez que um jogador o segura, e mantém o que sorteou. Com o Baubles instalado, um item numa ranhura do Baubles também é sorteado, e um afixo ou gema com `"slot": "worn"` altera o atributo de quem o usa enquanto o item estiver numa ranhura do Baubles, saindo o bónus quando é retirado. Nunca conta em mais nenhum lado. As gemas entram nos seus engastes numa bigorna pelos níveis da gema. O item não pode empilhar. Um pacote removido deixa os valores sorteados na pilha.

Com um item já sorteado que tem um engaste vazio na ranhura esquerda de uma bigorna e uma gema na direita, a bigorna devolve o item com a gema no primeiro engaste vazio e o bónus da gema somado, e gasta uma gema. Um item sem engaste vazio não recebe oferta nenhuma, e uma gema nunca é retirada. A dica do item mostra cada afixo pelo seu `name`, depois cada engaste, vazio ou com a sua gema.

```json
{
  "item": "minecraft:diamond_sword",
  "rolls": { "min": 1, "max": 2 },
  "sockets": { "min": 0, "max": 3 },
  "affixes": [
    { "name": "Keen", "attribute": "generic.attackDamage", "min": 1.0, "max": 3.0, "operation": 0, "slot": "mainhand", "weight": 3 }
  ]
}
```

| Chave     | Obrigatório | Valor                      | Predefinição | O que faz                                                                                          |
| --------- | ----------- | -------------------------- | ------------ | -------------------------------------------------------------------------------------------------- |
| `item`    | sim         | nome do item, ou `id:meta` |              | O item que sorteia. Não pode empilhar: um item empilhável é um erro e o ficheiro é ignorado        |
| `rolls`   | não         | `{ "min", "max" }`         | `1`          | Quantos afixos diferentes ele sorteia                                                              |
| `sockets` | não         | `{ "min", "max" }`         | `0`          | Quantos engastes de gema ele sorteia                                                               |
| `affixes` | sim         | lista de objetos           |              | O que ele pode sortear, cada entrada como abaixo. Uma entrada com atributo desconhecido é ignorada |

Um anel que sorteia um bónus de uso:

```json
{
  "item": "mypack:lucky_ring",
  "rolls": { "min": 1, "max": 1 },
  "affixes": [
    { "name": "Hardy", "attribute": "generic.maxHealth", "min": 2.0, "max": 4.0, "operation": 0, "slot": "worn" }
  ]
}
```

Uma gema com o mesmo `slot` funciona através de um engaste da mesma forma. O item não pode empilhar.

Cada entrada de `affixes` aceita:

| Chave       | Obrigatório | Valor                                                                   | Predefinição | O que faz                                                                                                                 |
| ----------- | ----------- | ----------------------------------------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------- |
| `name`      | não         | texto, ou uma chave de idioma                                           | nenhum       | A linha que a dica do item mostra para ele                                                                                |
| `attribute` | sim         | nome do atributo                                                        |              | O que ele muda, como `generic.attackDamage` ou `generic.maxHealth`                                                        |
| `min`       | não         | número                                                                  | `0`          | O mínimo que ele soma                                                                                                     |
| `max`       | não         | número                                                                  | `min`        | O máximo que ele soma. Valores iguais dão um bónus exato, senão sorteia-se entre os dois                                  |
| `operation` | não         | `0`, `1` ou `2`                                                         | `0`          | `0` soma ao atributo, `1` multiplica a base, `2` multiplica o total                                                       |
| `slot`      | não         | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn` ou `any` | `any`        | A ranhura em que o item tem de estar para o bónus contar. `worn` só conta enquanto o item estiver numa ranhura do Baubles |
| `weight`    | não         | número inteiro                                                          | `1`          | Quão provável ele é ao lado dos outros. Os afixos de um item são diferentes entre si, escolhidos pelo peso                |

```json
{
  "item": "minecraft:emerald",
  "name": "Emerald",
  "attribute": "generic.maxHealth",
  "amount": 2.0,
  "operation": 0,
  "slot": "any",
  "levels": 1
}
```

| Chave       | Obrigatório | Valor                                                                   | Predefinição           | O que faz                                                                                                                                        |
| ----------- | ----------- | ----------------------------------------------------------------------- | ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`      | sim         | nome do item, ou `id:meta`                                              |                        | A gema, que vai na ranhura direita da bigorna                                                                                                    |
| `name`      | não         | texto, ou uma chave de idioma                                           | o nome da própria gema | O que a dica mostra quando a gema está num engaste. Se ficar de fora, a dica mostra o nome de exibição do próprio item gema no idioma do jogador |
| `attribute` | sim         | nome do atributo                                                        |                        | O que a gema muda                                                                                                                                |
| `amount`    | não         | número                                                                  | `0`                    | O que ela soma                                                                                                                                   |
| `operation` | não         | `0`, `1` ou `2`                                                         | `0`                    | Como num afixo                                                                                                                                   |
| `slot`      | não         | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn` ou `any` | `any`                  | Como num afixo, incluindo `worn`                                                                                                                 |
| `levels`    | não         | número inteiro                                                          | `1`                    | Os níveis de experiência que encaixar a gema custa, no mínimo 1 e sempre abaixo do ponto de caro demais da bigorna                               |

## Mesa de encantamentos

*fabrico, saque e comércio*

`<namespace>/enchanting/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros somam-se. Um ficheiro com `enchantment` molda um encantamento, um com `match` molda um item, e qualquer outro ajusta a mesa no seu todo. Uma chave omitida mantém a forma vanilla, por isso um ficheiro só com `enchantment` ou `match` não muda nada. A opção `enchanting` na categoria `data` da configuração desliga a pasta inteira.

### Cada encantamento

```json
{
  "enchantment": "minecraft:sharpness",
  "weight": 30,
  "minLevel": 2,
  "maxLevel": 4
}
```

| Chave         | Obrigatório | Valor                     | Predefinição | O que faz                                                                                                                |
| ------------- | ----------- | ------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------ |
| `enchantment` | sim         | nome de encantamento      |              | O encantamento a que o ficheiro se refere                                                                                |
| `off`         | não         | booleano                  | `false`      | `true`: a mesa nunca o oferece; o saque, o comércio e as bigornas ainda podem. `false`: a mesa oferece-o como de costume |
| `weight`      | não         | número inteiro, 1 ou mais | o seu        | Com que frequência sai face aos outros; no vanilla vai de 1 para os mais raros a 10                                      |
| `minLevel`    | não         | número inteiro, 1 ou mais | o seu        | O nível mais baixo que a mesa oferece                                                                                    |
| `maxLevel`    | não         | número inteiro, 1 ou mais | o seu        | O nível mais alto que a mesa oferece, que pode passar do máximo do próprio encantamento                                  |
| `requires`    | não         | lista de textos           | nenhum       | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar todas presentes, ou o ficheiro é ignorado        |

### Cada item

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| Chave            | Obrigatório | Valor                                                         | Predefinição        | O que faz                                                                                                                                                         |
| ---------------- | ----------- | ------------------------------------------------------------- | ------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`          | sim         | nome de item, `#` e um nome do dicionário de minérios, ou `*` |                     | O item na mesa. Um nome de item vence um nome do dicionário e este vence `*`; entre dois do mesmo tipo vale o ficheiro carregado em último lugar                  |
| `enchantable`    | não         | booleano                                                      | vanilla             | `true` deixa a mesa aceitar um item que o vanilla recusa, e `false` recusa um que ela aceitaria                                                                   |
| `enchantability` | não         | número inteiro, 1 ou mais                                     | o do próprio item   | Quão bem aceita encantamentos: quanto mais alto, mais fortes e numerosos os sorteios. No vanilla vai de 1 a 25; as ferramentas de diamante têm 10 e as de ouro 22 |
| `enchantments`   | não         | lista de nomes de encantamento                                | o que serve ao item | Os únicos encantamentos que a mesa pode sortear para ele, sirvam-lhe ou não de outra forma                                                                        |
| `requires`       | não         | lista de textos                                               | nenhum              | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar todas presentes, ou o ficheiro é ignorado                                                 |

Um item tornado encantável sem encantabilidade própria precisa também de `enchantability`, senão nunca sai nada para ele.

### A mesa inteira

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "advancement": "mypack:enchanter_rite",
  "keepLapis": true
}
```

| Chave                                                                       | Obrigatório | Valor                                          | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                              |
| --------------------------------------------------------------------------- | ----------- | ---------------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantLevels`                                                             | não         | lista de 3 números inteiros, cada um 1 ou mais | sorteado     | O nível que cada ranhura, de cima para baixo, pede em vez do sorteado; os seus encantamentos são também sorteados a esse nível                                                                                                                                                                                                         |
| `enchantCosts`                                                              | não         | lista de 3 números inteiros, cada um 0 ou mais | `[1, 2, 3]`  | Os níveis que cada ranhura tira quando é escolhida                                                                                                                                                                                                                                                                                     |
| `lapisCosts`                                                                | não         | lista de 3 números inteiros, cada um 1 ou mais | `[1, 2, 3]`  | O lápis-lazúli que cada ranhura tira quando é escolhida, que tem de estar na mesa                                                                                                                                                                                                                                                      |
| `shelfCap`                                                                  | não         | número inteiro, 0 ou mais                      | `15`         | Quantas estantes contam no máximo                                                                                                                                                                                                                                                                                                      |
| `shelfPower`                                                                | não         | número de 0 a 16                               | `1`          | Quanto conta cada estante, arredondado sobre o total                                                                                                                                                                                                                                                                                   |
| `keepLapis`                                                                 | não         | booleano                                       | `false`      | `true` faz o lápis-lazúli colocado na mesa ficar lá quando o ecrã fecha, aparecer ao jogador seguinte que a abrir e cair quando a mesa é partida. Um segundo jogador que abra a mesa enquanto outro a tem aberta encontra a ranhura vazia. `false`: a mesa não o guarda, pelo que o lápis-lazúli volta ao jogador quando o ecrã fecha. |
| `advancement`                                                               | não         | `namespace:path`                               | nenhum       | Um avanço que o jogador tem de ter para usar a mesa de todo. Sem o cumprir, o clique de encantar não faz nada                                                                                                                                                                                                                          |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | não         | como as chaves `needs` de um item              | nenhum       | As chaves de estatuto, iguais às `needs` de um item. Sem o cumprir, o clique de encantar não faz nada                                                                                                                                                                                                                                  |
| `requires`                                                                  | não         | lista de textos                                | nenhum       | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar todas presentes, ou o ficheiro é ignorado                                                                                                                                                                                                                      |

Com o Quark's Matrix Enchanting ativo, a mesa do próprio Quark mantém o seu lápis-lazúli e `keepLapis` não se aplica.

O ecrã continua a mostrar o um, dois e três do vanilla ao lado das ranhuras e nas suas descrições; o que a mesa verifica e tira segue o ficheiro.

## Dormir

`<namespace>/sleeping/*.json` define como funcionam as camas e o salto da noite em todo o servidor. O nome do ficheiro é escolhido pelo pack; vários ficheiros acumulam-se, uma chave definida por um ficheiro posterior prevalece, e uma chave omitida mantém o vanilla.

```json
{
  "bedSetsSpawn": false,
  "bedSpawnByDay": true,
  "sleepShare": 50,
  "sleepLeavesOutBelow": 54,
  "sleepSays": "rdpl.sleep.asleep",
  "wakeSays": "rdpl.sleep.awake",
  "morningSays": "rdpl.sleep.morning",
  "sleepSaysIn": "chat"
}
```

| Chave                 | Obrigatória | Valor                    | Predefinição | O que faz                                                                                                                                                                                                                                                  |
| --------------------- | ----------- | ------------------------ | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bedSetsSpawn`        | não         | booleano                 | `true`       | `true`: dormir numa cama move o ponto de spawn. `false`: dormir numa cama deixa de mover um ponto de spawn que o jogador já tem; o ecrã da cama recebe em vez disso um botão Definir spawn. Um jogador sem ponto de spawn válido continua a receber a cama |
| `bedSpawnByDay`       | não         | booleano                 | `false`      | `true` e usar uma cama de dia define aí o ponto de spawn, a menos que o jogador se agache. `false`: uma cama usada de dia não define aí ponto de spawn. Lido só quando `bedSetsSpawn` é `false`                                                            |
| `sleepShare`          | não         | inteiro de 0 a 100       | `100`        | Percentagem dos jogadores contados que têm de estar a dormir para saltar a noite; `0` significa que basta um a dormir                                                                                                                                      |
| `sleepLeavesOutBelow` | não         | inteiro (Y)              | nenhum       | Os jogadores acordados que estejam abaixo deste Y ficam fora da contagem                                                                                                                                                                                   |
| `sleepSays`           | não         | chave de idioma ou texto | nenhum       | Linha para os jogadores dessa dimensão quando alguém adormece                                                                                                                                                                                              |
| `wakeSays`            | não         | chave de idioma ou texto | nenhum       | Linha quando alguém sai da cama enquanto ainda é noite                                                                                                                                                                                                     |
| `morningSays`         | não         | chave de idioma ou texto | nenhum       | Linha quando dormir salta a noite                                                                                                                                                                                                                          |
| `sleepSaysIn`         | não         | `chat` ou `bar`          | `chat`       | Onde aparecem as três linhas: no chat ou na barra de ação                                                                                                                                                                                                  |

As linhas recebem `%1$s` o nome do jogador, `%2$s` os jogadores a dormir, `%3$s` os jogadores contados e `%4$s` os jogadores deixados de fora; a linha da manhã nomeia um dos últimos jogadores a dormir. Um valor é uma das chaves prontas do RDPL (`rdpl.sleep.asleep`, `rdpl.sleep.awake`, `rdpl.sleep.morning`), uma chave do ficheiro de idioma do pack ou texto simples, mostrado tal como está escrito.

Com `bedSetsSpawn` a `false`, o ecrã da cama mostra o botão Definir spawn quando a cama não é o ponto de spawn do jogador, uma linha azul quando é, uma linha vermelha quando o jogador ainda não tem ponto de spawn e esta cama passa a ser, e uma linha verde depois de o botão a ter movido. Um ponto de spawn definido com `/spawnpoint` conta como um que o jogador tem. Com `bedSpawnByDay`, uma linha no chat diz que o ponto de spawn foi definido. Um jogador sem RDPL no cliente não recebe o botão, e o ponto de spawn fica onde estava.

Um `rules.sleep` definido como `false` num ambiente impede a dimensão de dormir por completo ([Ambientes](06-the-world-1.md#ambientes)).

## Itens largados por blocos

*fabrico, saque e comércio*

`<namespace>/block_drops/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Os blocos do vanilla 1.12 não têm tabelas de saque, pelo que um pacote podia acrescentar ao que os seus próprios blocos largam, mas não mexer na pedra, num minério ou no bloco de outro mod. Isto consegue: uma regra indica um bloco e o que um jogador que o colha larga além dos itens habituais, ou em vez deles.

```json
{
  "block": "minecraft:stone",
  "meta": 0,
  "replace": false,
  "advancement": "mypack:deep_miner",
  "luckAtLeast": 1,
  "drops": [
    { "item": "minecraft:diamond", "count": "1-2", "chance": 0.05, "fortune": 1, "silkTouch": "never" },
    { "item": "minecraft:emerald", "silkTouch": "only" },
    { "experience": "2-4", "chance": 0.5 }
  ]
}
```

Uma regra pode correr um script no lugar das suas quedas, ou ao lado delas. Esta corre um ficheiro de script com um argumento e um `include` partilhado, e não larga nada por si:

```json
{
  "block": "minecraft:stone",
  "scriptFile": "scripts/deep_stone.js",
  "args": { "tier": 2 },
  "include": ["scripts/common.js"]
}
```

| Chave                                                                                                   | Obrigatório        | Valor                                  | Predefinição | O que faz                                                                                                                                                                                                                              |
| ------------------------------------------------------------------------------------------------------- | ------------------ | -------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | não                | lista de textos                        | nenhum       | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                          |
| `block`                                                                                                 | sim                | id de bloco                            |              | O bloco que a regra observa                                                                                                                                                                                                            |
| `meta`                                                                                                  | não                | número inteiro                         | `-1`         | Apenas estes metadados do bloco; `-1` são todos os estados                                                                                                                                                                             |
| `replace`                                                                                               | não                | booleano                               | `false`      | Se os itens habituais são descartados antes de estes serem sorteados: `true` são, `false` são mantidos juntamente com estes                                                                                                            |
| `advancement`                                                                                           | não                | `namespace:path`                       | nenhum       | A regra só conta para um jogador que tenha esse progresso, pelo que o mesmo bloco pode largar uma coisa antes e outra depois                                                                                                           |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não                | como num bloqueio de receita           | nenhum       | O estatuto que o jogador que parte o bloco precisa, verificado como num bloqueio de receita. Uma quebra sem jogador nunca cumpre nenhum                                                                                                |
| `luckAtLeast`, `luckAtMost`                                                                             | não                | número decimal                         | nenhum       | A Sorte do jogador tem de ser pelo menos, ou no máximo, este valor. Uma quebra sem jogador nunca cumpre nenhum                                                                                                                         |
| `once`                                                                                                  | não                | objeto                                 | nenhum       | Faz a regra disparar uma vez por cada jogador. `per` tem de ser `player` e `grant` o id de um progresso. A regra aplica-se a um jogador que ainda não tem esse progresso, e o progresso é-lhe dado logo que a regra correu. Ver abaixo |
| `runs`                                                                                                  | não                | id de função                           | nenhum       | Uma função executada cada vez que a regra se aplica, como o jogador que partiu o bloco, ou no bloco quando nenhum jogador o fez. Uma função que nenhum pacote fornece é registada no log                                               |
| `where`                                                                                                 | não                | objeto                                 | nenhum       | `dimensions`, `environments`, `seasons`, `biomes` e `structures`, verificados no bloco. Ausente significa em todo o lado                                                                                                               |
| `when`                                                                                                  | não                | objeto                                 | nenhuma      | Avalia o bloco partido pelas mesmas chaves que o `when` de uma carta. Sem ele, não há verificação                                                                                                                                      |
| `script`                                                                                                | não                | texto                                  | nenhuma      | Texto de script em linha, no lugar de `scriptFile`, nunca os dois. Vê `pos`, a posição do bloco, com `drops` e `state` ao lado. Devolver `"cancel"` limpa as quedas                                                                    |
| `scriptFile`                                                                                            | não                | `scripts/<nome>.js`                    | nenhum       | Um ficheiro de script executado da mesma forma que `script`, no lugar dele                                                                                                                                                             |
| `args`                                                                                                  | não                | objeto                                 | nenhum       | Os valores que o script lê como `args`. Um valor que não seja um objeto é registado e ignorado                                                                                                                                         |
| `include`                                                                                               | não                | `scripts/<nome>.js` ou uma lista deles | nenhum       | Ficheiros de script que correm primeiro, no mesmo âmbito que o script                                                                                                                                                                  |
| `drops`                                                                                                 | não, com um script | lista de itens largados                |              | Cada um sorteado por si quando um jogador parte o bloco                                                                                                                                                                                |

Cada item largado:

| Chave        | Obrigatório                  | Valor                       | Predefinição | O que faz                                                                                                                                                   |
| ------------ | ---------------------------- | --------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | sim, exceto com `experience` | id de item                  |              | O que é largado, com metadados como `minecraft:dye:4`                                                                                                       |
| `experience` | não                          | número ou `low-high`        |              | Em vez de um item, essa quantidade de experiência em orbes, sorteada de forma uniforme dentro do intervalo. `chance` e `silkTouch` aplicam-se como num item |
| `count`      | não                          | número ou `low-high`        | `1`          | Quantos, sorteados de forma uniforme dentro do intervalo                                                                                                    |
| `chance`     | não                          | número decimal              | `1.0`        | A probabilidade de o item ser largado, sendo `0.05` uma em cada vinte quebras                                                                               |
| `fortune`    | não                          | número inteiro              | `0`          | Até esta quantidade extra por nível de Fortuna na ferramenta                                                                                                |
| `silkTouch`  | não                          | `either`, `only` ou `never` | `either`     | Se o item largado exige uma ferramenta com Toque de Seda, a recusa, ou é indiferente                                                                        |

As regras só vêem a colheita de um jogador; explosões, êmbolos e a destruição causada por mobs não sorteiam nada. Várias regras para o mesmo bloco aplicam-se todas, e um `replace` em qualquer uma delas limpa primeiro os itens habituais.

Um `when` também aceita um membro `script`. Uma regra com um script e sem quedas é válida. O script corre depois da função `runs`, e um script que devolve `"cancel"` limpa as quedas dessa quebra. O contrato completo do script está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

**Uma tag em `block`.** Escreve o nome de um nome do dicionário de minérios com um `#` à frente, como `"#oreIron"`, e a regra aplica-se a cada bloco que tenha um item com esse nome no dicionário de minérios. Um nome com dois pontos, como `"#forge:ores/iron"`, é convertido no seu nome do dicionário de minérios quando existe um. Um nome que não tem nome do dicionário de minérios nesta versão, ou um sem membros, é registado no log e o ficheiro é ignorado. `meta` continua a aplicar-se aos blocos que correspondem. Os membros são calculados na primeira vez que a regra é precisa, e outra vez depois de um recarregamento.

**Uma vez por jogador.** `once` dá uma recompensa uma só vez a cada jogador, usando um progresso para lembrar quem já a recebeu. `per` (que tem de ser `player`) e `grant` são obrigatórios, e o ficheiro é ignorado com uma linha no log quando algum falta ou quando `once` não é um objeto. A regra só conta para um jogador real num servidor, nunca para uma explosão, uma máquina ou um jogador falso, e só enquanto esse jogador não tiver o progresso `grant`. Depois de a regra largar os seus itens e executar a sua função, o jogador recebe o progresso, por isso a quebra seguinte não faz nada. Se nenhum pacote fornecer o progresso, o log diz que a regra é ignorada, e ela nunca se aplica. `once` pode ser combinado com `advancement`, que também tem de se cumprir.

```json
{
  "block": "minecraft:dirt",
  "replace": true,
  "once": { "per": "player", "grant": "mypack:first_dirt" },
  "runs": "mypack:first_dirt",
  "drops": [ { "item": "minecraft:diamond" } ]
}
```

## Colheita com o botão direito

*fabrico, saque e comércio*

`<namespace>/harvests/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Clicar com o botão direito numa cultura madura normalmente não faz nada. Um ficheiro aqui faz com que as culturas indicadas sejam colhidas quando um jogador clica nelas com o botão direito já maduras: a cultura larga os seus drops habituais e é replantada no local com idade 0, de modo que um clique faz o trabalho de a partir e de plantar uma semente. Sem ficheiro nada muda, e um pack que queira deixar a escolha ao jogador põe uma entrada `config:` em `requires`, como descrito em Opções de pack.

```json
{
  "requires": ["config:enableRightClickHarvest"],
  "crops": ["minecraft:wheat", "minecraft:carrots", "minecraft:potatoes", "minecraft:beetroots", "minecraft:nether_wart"],
  "replant": true,
  "age": 7,
  "advancement": "mypack:farmer"
}
```

| Chave                                                                                                   | Obrigatório | Valor                        | Predefinição                     | O que faz                                                                                                                                  |
| ------------------------------------------------------------------------------------------------------- | ----------- | ---------------------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `crops`                                                                                                 | sim         | lista de ids de bloco        |                                  | Os blocos de cultura colhidos com o botão direito, do vanilla ou de um pack. Um bloco que nada regista é ignorado com uma linha no registo |
| `age`                                                                                                   | não         | int                          | o maior `age` que o bloco admite | A idade a partir da qual uma cultura conta como madura, para todas as culturas do ficheiro                                                 |
| `replant`                                                                                               | não         | boolean                      | `true`                           | Se a cultura volta à idade 0 onde está (`true`), ou é removida depois de largar os drops (`false`)                                         |
| `advancement`                                                                                           | não         | texto                        | nenhum                           | Um avanço que o jogador tem de ter para este ficheiro funcionar para ele. Sem ele, o ficheiro aplica-se a todos                            |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como num bloqueio de receita | nenhum                           | O estatuto que o jogador precisa para este ficheiro funcionar para ele, verificado como num bloqueio de receita                            |
| `requires`                                                                                              | não         | lista de strings             | nenhum                           | Ids de mod, espaços de nomes de pack ou opções `config:` que têm de estar presentes, como em qualquer definição                            |

Qualquer bloco com uma propriedade inteira `age` pode ser indicado. Uma cultura que não está madura, um jogador agachado, um espectador e um jogador que não tenha o `advancement` ou o estatuto ficam com o clique direito habitual. A colheita pede primeiro o evento de quebra de bloco, para que claims, zonas e scripts a possam recusar, e conta a estatística do bloco e custa a exaustão de partir um bloco. Os drops são os que partir a cultura daria, com a Fortuna da ferramenta na mão e todas as regras de Itens largados por blocos a aplicarem-se, e o replantio tira-lhes um item de semente da cultura, quando o tiverem. A tarefa `harvestFarmland` do aldeão é separada e não muda.

## Mineração de filões

*fabrico, saque e comércio*

`<namespace>/veins/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Partir um minério com uma picareta normalmente parte só esse bloco. Um ficheiro aqui indica um grupo de blocos e as ferramentas que o mineram de uma vez: quando um jogador em sobrevivência parte um bloco do grupo com uma dessas ferramentas na mão principal, os blocos do mesmo tipo que lhe tocam também são partidos, os mais próximos primeiro, até um limite. Sem ficheiro nada muda, e um pack que queira deixar a escolha ao jogador põe uma entrada `config:` em `requires`, como descrito em Opções de pack.

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:log", "meta": 0 }],
  "tools": ["minecraft:iron_pickaxe", "minecraft:diamond_pickaxe"],
  "limit": 16,
  "hunger": 0.5,
  "advancement": "mypack:found_ore"
}
```

| Chave                                                                                                   | Obrigatório | Valor                                                                                                      | Predefinição | O que faz                                                                                                                                                      |
| ------------------------------------------------------------------------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`                                                                                                | sim         | lista de ids de bloco, com `meta` (1.12.2) ou `properties` (1.20.1 e posteriores) como num grupo de dureza |              | O grupo. Só blocos do mesmo tipo formam um filão, nunca dois blocos diferentes do grupo                                                                        |
| `tools`                                                                                                 | sim         | lista de ids de item, `modid:item:meta` na 1.12.2                                                          |              | Seguro na mão principal quando o primeiro bloco parte. Um item que não existe é ignorado com uma linha no registo                                              |
| `limit`                                                                                                 | não         | int, de 1 a 256                                                                                            | `16`         | Máximo de blocos partidos além do primeiro                                                                                                                     |
| `hunger`                                                                                                | não         | float, 0 ou mais                                                                                           | `0.1`        | Pontos de fome por bloco extra. 1 ponto equivale a 4 de exaustão. O primeiro bloco custa o valor habitual do vanilla                                           |
| `advancement`                                                                                           | não         | texto                                                                                                      | nenhum       | Uma conquista que o jogador tem de ter para o grupo valer para ele. Sem ela, vale para todos                                                                   |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como num bloqueio de receita                                                                               | nenhum       | O estatuto que o jogador precisa para este grupo funcionar para ele, verificado como num bloqueio de receita. Um jogador falso nunca faz a mineração de filões |
| `requires`                                                                                              | não         | lista de strings                                                                                           | nenhum       | Ids de mod, espaços de nomes de pack ou opções `config:` que têm de estar presentes, como em qualquer definição                                                |

Tocar significa partilhar uma face, uma aresta ou um canto, por isso cada bloco tem 26 vizinhos. Só em sobrevivência: jogadores em criativo e espectadores partem um bloco só, como sempre. Para quando a ferramenta parte ou a barra de comida do jogador chega a 0. Cada bloco extra larga os seus drops habituais, com a Fortuna da ferramenta na mão e todas as regras de Itens largados por blocos, e gasta um uso da ferramenta. Não atua sobre um bloco que um grupo de dureza mantém. São dados de pack só de servidor e não precisam de nada no cliente. Um ficheiro sem blocos ou ferramentas válidos é ignorado com uma linha de erro.

## Colunas que caem

*fabrico, saque e comércio*

`<namespace>/columns/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Quando um jogador parte um bloco, a sequência de blocos que caem listados mesmo acima dele parte também, até um limite. Cada bloco dispara o seu próprio evento de quebra, pelo que as proteções podem impedi-lo, e a coluna não gasta a ferramenta nem usa Fortuna, Toque de Seda, fundição ou fome, seja o que for que esteja na mão.

```json
{
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand", "meta": 0}],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1},
  "dropRules": true,
  "advancement": "mypack:found_gravel"
}
```

| Chave                                                                                                   | Obrigatório | Valor                                                                                                      | Predefinição | O que faz                                                                                                                                                                                                        |
| ------------------------------------------------------------------------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | não         | lista de strings                                                                                           | nenhum       | Ids de mod que têm de estar carregados, como em toda a parte.                                                                                                                                                    |
| `blocks`                                                                                                | sim         | lista de ids de bloco, com `meta` (1.12.2) ou `properties` (1.20.1 e posteriores) como num grupo de dureza |              | Correspondências de bloco, na mesma forma de `blocks` na mineração de filões.                                                                                                                                    |
| `limit`                                                                                                 | não         | int, de 1 a 256                                                                                            | `256`        | Máximo de blocos removidos acima do partido.                                                                                                                                                                     |
| `includeSelf`                                                                                           | não         | bool                                                                                                       | `false`      | Quando `true`, partir um bloco da lista também remove os blocos da lista acima dele. `false`: remove apenas o bloco partido.                                                                                     |
| `unlessSneaking`                                                                                        | não         | bool                                                                                                       | `false`      | Quando `true`, um jogador agachado parte apenas esse bloco. `false`: agachar-se não faz diferença.                                                                                                               |
| `alternate`                                                                                             | não         | objeto com `item` e `chance` (0 a 1)                                                                       | nenhum       | Cada bloco da coluna deixa cair `item` numa jogada bem-sucedida, ou o item do próprio bloco numa falha. Sem ele, cada bloco deixa cair os seus itens normais com Fortuna 0.                                      |
| `dropRules`                                                                                             | não         | bool                                                                                                       | `false`      | Quando `true`, os itens largados por cada bloco de coluna passam por todas as regras de Itens largados por blocos, como uma colheita de plantação. `false`: essas regras não veem os itens largados por colunas. |
| `advancement`                                                                                           | não         | texto                                                                                                      | nenhum       | Um avanço que o jogador tem de ter para este ficheiro funcionar para ele. Sem ele, o ficheiro aplica-se a todos.                                                                                                 |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como num bloqueio de receita                                                                               | nenhum       | O estatuto que o jogador precisa para este ficheiro funcionar para ele, verificado como num bloqueio de receita.                                                                                                 |

Jogadores falsos nunca a ativam, e os jogadores em criativo não recebem itens largados. Os ficheiros acumulam-se; usa-se o primeiro cujos blocos contêm o bloco acima do partido. Ao carregar, o registo mostra `Loaded N falling column group(s)`, e um ficheiro que nomeie um bloco não registado ou um `alternate` inválido regista um erro.

## Decomposição das folhas

*fabrico, saque e comércio*

`<namespace>/leaf_decay/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, cada ficheiro traz uma regra e vários ficheiros acumulam-se.

Quando um tronco ou outro bloco que sustenta folhas é removido, as folhas abrangidas num raio de 4 blocos ficam marcadas para se decomporem e é agendado um tick de decomposição após um atraso aleatório entre `minTicks` e `maxTicks`, em vez de esperar pelos ticks aleatórios do vanilla. Depois, é a própria decomposição do vanilla que decide se cada folha cai mesmo: as folhas ainda ligadas a um tronco ficam, e as folhas colocadas por um jogador nunca são tocadas.

```json
{
  "blocks": ["minecraft:leaves", "minecraft:leaves2"],
  "tag": ["#treeLeaves"],
  "except": {"blocks": [{"block": "minecraft:leaves2", "meta": 1}]},
  "dimensions": ["overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| Chave        | Obrigatório | Valor                                                                                                      | Predefinição       | O que faz                                                                                                                                           |
| ------------ | ----------- | ---------------------------------------------------------------------------------------------------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não         | lista de strings                                                                                           | nenhum             | Ids de mod que têm de estar carregados, como em toda a parte.                                                                                       |
| `blocks`     | um dos três | lista de ids de bloco, com `meta` (1.12.2) ou `properties` (1.20.1 e posteriores) como num grupo de dureza |                    | Blocos de folhas que a regra abrange, na mesma forma de `blocks` nas colunas que caem.                                                              |
| `tag`        | um dos três | lista de strings                                                                                           |                    | Nomes do dicionário de minérios com um `#` à frente, como `#treeLeaves`. Um id de bloco também é aceite. Os nomes são lidos na primeira utilização. |
| `all`        | um dos três | bool                                                                                                       | `false`            | `true`: todo o bloco de folhas que se possa decompor é abrangido. `false`: não os abrange.                                                          |
| `except`     | não         | objeto com `blocks` e `tag`                                                                                | nenhum             | Folhas que a regra não abrange mesmo que as chaves acima as nomeiem, nas mesmas formas.                                                             |
| `dimensions` | não         | lista de ids ou nomes de dimensões                                                                         | todas as dimensões | As dimensões em que a regra vale, por id ou por nome, como `-1` ou `the_nether`.                                                                    |
| `minTicks`   | não         | int, de 1 a 1200                                                                                           | `10`               | Menor atraso antes do tick de decomposição de uma folha.                                                                                            |
| `maxTicks`   | não         | int, de 1 a 1200                                                                                           | `60`               | Maior atraso. Não pode ser menor que `minTicks`.                                                                                                    |

Uma regra precisa de pelo menos uma entre `blocks`, `tag` e `all`; um ficheiro sem nenhuma é ignorado com uma linha de erro, tal como um cujo `maxTicks` seja menor que `minTicks`. A primeira regra, pela ordem dos ficheiros, que abrange a folha e a dimensão e não a exclui define o atraso. Só são abrangidas as folhas que o vanilla deixa decompor, e apenas em chunks carregados. Um bloco de folhas de um mod que substitua `updateTick` recebe um tick extra por cada disparo, e as folhas do Dynamic Trees nunca são tocadas, mesmo que um ficheiro as liste. São dados de pacote do servidor e não exigem nada no cliente; sem ficheiro não há trabalho extra e as folhas comportam-se como até agora. Ao carregar, o registo mostra `Loaded N leaf decay rule(s)`, e um ficheiro que não nomeie nenhum bloco registado nem etiqueta regista `Leaf decay <key> names no registered blocks, ignoring it`.

## Regras de crescimento das árvores

*fabrico, saque e comércio*

`<namespace>/tree_growth/*.json`

Uma regra dá árvores em crescimento a rebentos que não são teus: os rebentos vanilla ou os de outro mod. Tem as mesmas chaves de crescimento do bloco `sapling` em [Rebentos](03-blocks-and-items-1.md#rebentos), e não regista nada. O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

```json
{
  "saplings": ["minecraft:sapling:0", { "block": "minecraft:sapling", "meta": 2 }, "#treeSapling"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:sapling:2", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| Chave                               | Obrigatório | Valor                 | Predefinição                                      | O que faz                                                                                                                                                                                                                                                                                                                                                          |
| ----------------------------------- | ----------- | --------------------- | ------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `saplings`                          | sim         | um alvo ou uma lista  |                                                   | Os estados de rebento que a regra toma. Um alvo é `"minecraft:sapling:0"` (bloco, depois meta), `{ "block": "minecraft:sapling", "meta": 2 }`, ou `"#treeSapling"`, um nome do dicionário de minérios comparado pelo item do bloco e pela sua meta largada. Quando duas regras correspondem ao mesmo estado, ganha a primeira carregada e a outra regista um aviso |
| `chance`                            | não         | número de `0` a `1`   | nenhuma: o tick aleatório do próprio bloco decide | Probabilidade de um tick aleatório ou de crescimento contar, `0.2` para um em cada cinco. Quando indicada, o RDPL decide o tick aleatório do rebento em vez do bloco                                                                                                                                                                                               |
| `light`                             | não         | int, como em Rebentos | nenhuma: o tick aleatório do próprio bloco decide | Quando indicada, o RDPL decide o tick aleatório do rebento em vez do bloco                                                                                                                                                                                                                                                                                         |
| qualquer outra chave de crescimento | não         | como em Rebentos      | como em Rebentos                                  | `trees`, `steps`, `blocked`, `growBy`, `stepTicks`, `catchUp`, `catchUpLimit`, `bonemeal`, `bonemealTicks`, `bonemealChecks`, `biomes`, `needsSky`, `needsWater` e `waterRange` funcionam aqui do mesmo modo                                                                                                                                                       |

Sem `trees`, uma regra só muda o que as suas outras chaves mudam. Uma regra sem nenhuma chave além de `saplings` regista um aviso e não faz nada.

Uma regra nunca lê `stages`, `soil`, `log`, `leaves`, `height`, `structure` ou `structures`: a fase do próprio bloco, o seu teste de sobrevivência e a sua própria árvore decidem isso. Uma regra que nomeia um dos teus blocos `sapling` do RDPL é ignorada com um aviso, porque o JSON desse bloco é a sua regra. Um bloco correspondente que não pode receber farinha de ossos e não recebe ticks aleatórios é ignorado com um aviso, já que o RDPL não tem maneira de o pôr a crescer.

Os rebentos do Dynamic Trees ficam sempre entregues ao Dynamic Trees. Uma regra que nomeie um é ignorada e o registo diz isso.

O crescimento por probabilidade e por tick aleatório precisa de randomTickSpeed acima de 0; com 0 nenhum desses cresce. Um rebento que o worldgen ou uma estrutura colocou sob uma regra `time` só começa a partir de um tick aleatório, pelo que com randomTickSpeed 0 espera, enquanto um rebento que um jogador plantou cresce.

## Propagação de flores

*fabrico, saque e comércio*

`<namespace>/flower_spreads/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Pó de osso na relva faz crescer relva alta e as flores próprias do bioma. Um ficheiro aqui acrescenta flores à escolha do autor à volta do bloco, de qualquer mod, quer um jogador ou um distribuidor use o pó de osso. O crescimento vanilla continua a correr, pelo que estas flores vêm por cima dele. Uma flor nunca é colocada num sítio onde quem usou o pó de osso não a poderia colocar: uma claim que recusa a colocação dele, ou uma zona cuja lista `places` recusa essa flor, salta o sítio. Sem ficheiro nada muda; um pacote que quer que a escolha seja do jogador põe uma entrada `config:` em `requires`, como descrito em Opções de pacotes.

```json
{
  "on": ["minecraft:grass"],
  "flowers": ["minecraft:red_flower:1", {"block": "minecraft:yellow_flower"}],
  "oreDict": ["flowerCustom"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| Chave      | Obrigatório | Valor                                                                                                      | Predefinição                                                               | O que faz                                                                                                                                                                                     |
| ---------- | ----------- | ---------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | não         | lista de strings                                                                                           | nenhum                                                                     | Ids de mod que têm de estar carregados, ou opções `config:`, como em toda a parte.                                                                                                            |
| `on`       | não         | lista de ids de bloco, com `meta` (1.12.2) ou `properties` (1.20.1 e posteriores) como num grupo de dureza | `minecraft:grass` (1.12.2), `minecraft:grass_block` (1.20.1 e posteriores) | Blocos sobre os quais se usa o pó de osso. Serve qualquer bloco que o pó de osso consiga fazer crescer, como uma cultura.                                                                     |
| `flowers`  | não         | lista de ids de bloco, com `meta` ou `properties`                                                          | nenhum                                                                     | Flores a colocar. Um bloco sem `meta` ou `properties` coloca qualquer um dos seus estados.                                                                                                    |
| `oreDict`  | não         | lista de nomes de minério (apenas 1.12.2)                                                                  | nenhum                                                                     | Cada bloco registado com estes nomes de minério é acrescentado às flores.                                                                                                                     |
| `tag`      | não         | lista de tags de bloco (1.20.1 e posteriores)                                                              | nenhum                                                                     | Cada bloco nestas tags é acrescentado às flores.                                                                                                                                              |
| `everyMod` | não         | bool                                                                                                       | `false`                                                                    | `true`: acrescenta-se cada flor de cada mod: no 1.12.2 cada bloco de flor, no 1.20.1 e posteriores a tag `minecraft:small_flowers` sem a rosa murcha. `false`: isto não acrescenta cada flor. |
| `radius`   | não         | int, de 1 a 8                                                                                              | `3`                                                                        | Até onde do bloco, em círculo, podem ir as flores.                                                                                                                                            |
| `count`    | não         | int, de 1 a 64                                                                                             | `4`                                                                        | Máximo de flores colocadas por cada uso do pó de osso.                                                                                                                                        |

Uma flor só vai para o ar, um bloco acima do nível do chão do bloco usado ou um bloco para cima ou para baixo, e só onde essa flor poderia ficar, nunca no bloco diretamente acima do usado. A lista de flores é lida a cada uso, por isso as tags e os nomes de minério que outros mods preenchem tarde também contam. Os ficheiros acumulam-se; usa-se o primeiro cujo `on` contém o bloco. Um ficheiro precisa de pelo menos um de `flowers`, `oreDict`, `tag` ou `everyMod`. Ao carregar, o registo mostra `Loaded N flower spread rule(s)`, e um ficheiro sem bloco `on` registado ou sem fonte de flores regista um erro e é ignorado. No 1.20.1 e posteriores, um ficheiro que usa `oreDict` regista um aviso para usar `tag`. São dados do servidor e não precisam de nada no cliente.

## Transportar

*fabrico, saque e comércio*

`<namespace>/carries/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Um jogador que se agacha e clica com o botão direito com a mão principal vazia apanha um bloco ou mob da lista, e agachado com o botão direito num bloco volta a pousá-lo na face clicada. Um bloco transportado mantém os dados da sua entidade de bloco e um mob transportado mantém todos os dados da sua entidade. Quem transporta move-se a metade da velocidade, uma linha da barra de ação diz o que leva, e a carga fica nos dados do jogador ao voltar a entrar no servidor e depois da morte, a menos que `onDeath` diga o contrário. As linhas da barra de ação são enviadas como texto final, por isso um cliente sem o mod também as lê.

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "mypack:crate", "meta": 2 }],
  "mobs": ["minecraft:cow", "minecraft:sheep"],
  "advancement": "mypack:strong_back",
  "onDeath": "drop",
  "includeVariants": true
}
```

| Chave                                                                                                   | Obrigatório | Valor                                               | Predefinição | O que faz                                                                                                                                                                                                                                                                                 |
| ------------------------------------------------------------------------------------------------------- | ----------- | --------------------------------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | não         | texto                                               | nenhum       | Um avanço que o jogador tem de ter para apanhar o que este ficheiro lista. Sem ele, o ficheiro aplica-se a todos                                                                                                                                                                          |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como num bloqueio de receita                        | nenhum       | O estatuto que o jogador precisa para apanhar o que este ficheiro lista, verificado como num bloqueio de receita. Quem não o tiver recebe a linha de recusa habitual                                                                                                                      |
| `onDeath`                                                                                               | não         | `keep`, `drop`, `release`                           | `keep`       | O que acontece ao que é transportado quando o transportador morre. `keep`: continua nos dados do jogador. `drop`: um bloco cai como item, e um mob é libertado. `release`: um bloco é pousado onde o jogador morreu, ou cai como item se esse sítio estiver ocupado, e um mob é libertado |
| `blocks`                                                                                                | não         | lista de ids de bloco ou objetos de correspondência | nenhum       | Os blocos que podem ser transportados, do vanilla ou de um pack. Cada entrada escreve-se como uma entrada `blocks` da Mineração de filões: um id, `modid:block:meta` ou um objeto com `block` e `meta`. Um bloco que nada regista é ignorado com uma linha no registo                     |
| `mobs`                                                                                                  | não         | lista de ids de entidade                            | nenhum       | Os mobs que podem ser transportados, por id de entidade, do vanilla ou de um pack. Um id que nada regista é ignorado com uma linha de registo                                                                                                                                             |
| `includeVariants`                                                                                       | não         | booleano                                            | `false`      | `true`: os mobs listados neste ficheiro também cobrem as variantes de entidade baseadas neles. `false`: só são transportados os ids exatos                                                                                                                                                |
| `requires`                                                                                              | não         | lista de strings                                    | nenhum       | Ids de mod, espaços de nomes de pack ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                           |

Só ids, sem etiquetas. As estruturas de dois blocos, como portas, plantas altas e camas, não podem ser transportadas, nem os blocos protegidos ou com dureza abaixo de 0. Os passageiros de um mob são largados quando ele é apanhado, a trela não tem tratamento especial e nada é desenhado em quem transporta. Os dados transportados não passam pelo data fixer ao atualizar o jogo, e uma carga cujo bloco ou mob já não se resolve é apagada com uma linha de erro no registo. Um mob de pack agachado com interface de armazenamento é apanhado em vez de a abrir.

## Portas emparelhadas

*fabrico, saque e comércio*

`<namespace>/paired_doors/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Uma porta que fica ao lado de outra, com as dobradiças espelhadas, move-se com ela. Quando um jogador usa uma, um sinal de redstone a muda, ou um mob a abre ou fecha, a outra abre ou fecha da mesma forma, por isso uma porta dupla comporta-se como uma só. Sem ficheiro nada muda; um pack que queira que o emparelhamento seja escolha do jogador põe uma entrada `config:` em `requires`, como descrito em Opções de pacotes.

```json
{
  "requires": [],
  "blocks": ["minecraft:wooden_door", {"block": "mypack:gate_door"}],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| Chave            | Obrigatório | Valor                                        | Predefinição | O que faz                                                                                                                                                                                                                                                 |
| ---------------- | ----------- | -------------------------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | não         | lista de strings                             | nenhuma      | Ids de mod, espaços de nomes de pack ou opções `config:` que têm de estar presentes, como nos restantes.                                                                                                                                                  |
| `blocks`         | não         | lista de ids de bloco ou objetos com `block` | nenhuma      | As portas que esta regra abrange. Escreve apenas ids: o meta de uma porta guarda a orientação e o estado aberto, não o tipo, por isso não isola uma porta. Uma regra precisa de `blocks` ou `all`, caso contrário regista uma linha de erro e é ignorada. |
| `all`            | não         | booleano                                     | `false`      | `true`: conta cada porta de qualquer mod, sem lista. `false`: só contam as portas da lista.                                                                                                                                                               |
| `unlessSneaking` | não         | booleano                                     | `true`       | Se `true`, um jogador agachado move apenas a porta que usou. `false`: agachar-se não faz diferença.                                                                                                                                                       |
| `mobs`           | não         | booleano                                     | `false`      | Se `true`, uma porta alterada por um mob, um comando ou código de outro mod move também o seu par. `false`: o comportamento atual, pelo que essa porta se move sozinha.                                                                                   |

Duas portas formam par quando a porta parceira fica mesmo ao lado da porta, tem a dobradiça espelhada e a mesma orientação, está abrangida pela mesma regra, está no mesmo estado aberto em que a porta estava antes da alteração, e pode ser aberta à mão da mesma maneira. As portas de ferro formam par com portas de ferro e seguem o redstone e os mobs, mas um clique com a mão nunca move uma. Um sinal de redstone em qualquer das duas move ambas, e uma parceira que o redstone mantém alimentada nunca é fechada pelo par. Tudo o que não é um clique de jogador nem redstone conta como alteração de mob no 1.12.2, e a parceira só a segue se `mobs` for verdadeiro. Um clique move a parceira apenas se o jogador puder usar as duas portas segundo as regras de claim, e uma alteração de redstone ou de mob só a move se as duas portas tiverem o mesmo dono de claim. Uma parceira que esteja numa zona cuja lista `opens` recusa essa porta não é movida, seja quem for que alterou a primeira porta. Uma parceira que seja movida primeiro dispara o evento de script `block_interact` para a sua posição, e um script que o cancele mantém a parceira como está. Jogadores falsos nunca movem um par, e alçapões e portões de vedação não estão incluídos. Um carregamento regista `Loaded N paired door rule(s)`, e um ficheiro que não nomeia nenhum bloco registado regista uma linha de erro e é ignorado. No 1.12.2 não existe a chave `tag`; as tags são da 1.20.1 em diante.

## Comportamentos do dispensador

*fabrico, saque e comércio*

`<namespace>/dispenser_behaviors/*.json`

O caminho do ficheiro dá-lhe nome no log e mais nada o lê, por isso vários ficheiros se acumulam.

Decide o que um dispensador faz com um item. Um ficheiro tem um objeto ou uma lista de objetos, um por item.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:sapling:1" },
  { "item": "mypack:dust", "action": "none", "requires": ["mypack"] }
]
```

| Chave        | Tipo           | Predefinição            | O que faz                                                                                                                                                   |
| ------------ | -------------- | ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | id de item     | nenhuma                 | O item que o dispensador trata, como `namespace:name`. Um item desconhecido regista uma linha no log com o nome do ficheiro e o id, e a entrada é ignorada. |
| `action`     | texto          | nenhuma                 | Uma das ações abaixo. Uma desconhecida regista uma linha com o nome do ficheiro e ignora a entrada.                                                         |
| `block`      | id de bloco    | o bloco próprio do item | Só `place`. O bloco colocado à frente do dispensador, como `namespace:name` ou `namespace:name:meta`. Um bloco desconhecido ignora a entrada.               |
| `entity`     | id de entidade | nenhuma                 | Só `shoot`, obrigatória. A entidade criada à frente do dispensador. Um id desconhecido, ou nenhum, ignora a entrada.                                        |
| `speed`      | número         | `1.1`                   | Só `shoot`. A velocidade a que a entidade sai do dispensador.                                                                                               |
| `inaccuracy` | número         | `6.0`                   | Só `shoot`. Quanto o disparo se pode desviar da frente. `0` voa em linha reta.                                                                              |
| `requires`   | lista          | nenhuma                 | Ids de pacotes que têm de estar todos carregados para a entrada se aplicar.                                                                                 |

| Ação    | O que o dispensador faz                                                                                                                                       |
| ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Cospe um item, como o vanilla faz para um item que não tem comportamento.                                                                                     |
| `place` | Coloca o bloco à sua frente se esse sítio for substituível, como o ar, e gasta um item. Caso contrário, larga o item.                                         |
| `shoot` | Cria a entidade à sua frente, a deslocar-se na direção para onde o dispensador está virado, e gasta um item.                                                  |
| `fluid` | Coloca à sua frente o fluido que o item tem, como um balde cheio, e deixa o recipiente vazio na ranhura. Sem fluido, ou sem sítio substituível, larga o item. |
| `none`  | Não faz nada e mantém a pilha. O dispensador toca o seu clique de falha.                                                                                      |

A entrada substitui qualquer comportamento que o item tivesse, incluindo o do próprio item do pacote. Cada reload repõe primeiro os comportamentos do jogo, por isso retirar um ficheiro restaura-os.

## Conversões de pistão

*fabrico, saque e comércio*

`<namespace>/piston_conversions/*.json`

O caminho do ficheiro dá-lhe nome no log e mais nada o lê, por isso vários ficheiros se acumulam.

Transforma um bloco noutro quando um pistão o empurra: o bloco move-se um passo e assenta como o novo bloco. Um ficheiro tem um objeto ou uma lista de objetos, um por bloco.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2" },
  { "block": "mypack:raw_clay", "becomes": "mypack:pressed_clay", "requires": ["mypack"] }
]
```

| Chave      | Tipo        | Predefinição | O que faz                                                                                                                                                                                      |
| ---------- | ----------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`    | id de bloco | nenhuma      | O bloco que um empurrão converte. `namespace:name` abrange todos os tipos desse bloco; `namespace:name:meta` abrange só esse meta. Um bloco desconhecido regista uma linha e ignora a entrada. |
| `becomes`  | id de bloco | nenhuma      | Em que o bloco assenta, como `namespace:name` ou `namespace:name:meta`. Obrigatória; um bloco desconhecido, ou nenhum, regista uma linha e ignora a entrada.                                   |
| `requires` | lista       | nenhuma      | Ids de pacotes que têm de estar todos carregados para a entrada se aplicar.                                                                                                                    |

Só um empurrão converte: um pistão pegajoso que puxa um bloco de volta deixa-o como está. Uma regra com meta vence uma regra para o bloco inteiro, e quando duas entradas indicam o mesmo bloco, vence a lida por último. Os blocos que o pistão parte em vez de mover, como as flores, e os itens que empurra não são convertidos. O bloco mostra o seu novo aspeto enquanto se move, e um mundo gravado a meio de um empurrão guarda o novo bloco. Num servidor cujos jogadores não têm o pacote, estes veem o bloco antigo a mover-se e o novo quando assenta. Cada reload começa sem regras, por isso retirar um ficheiro faz parar a conversão. Um carregamento regista `Loaded N piston conversion(s)`.

## Conversões de itens no mundo

*fabrico, saque e comércio*

`<namespace>/item_in_fluid/*.json`, `<namespace>/burn_conversions/*.json`

O caminho do ficheiro dá-lhe nome no log e mais nada o lê, por isso vários ficheiros se acumulam.

Um item largado transforma-se noutro item, ou depois de ficar algum tempo num fluido ou no momento em que apanha fogo. Cada ficheiro tem uma conversão.

Um ficheiro `item_in_fluid`:

```json
{ "item": "minecraft:sand", "fluid": "water", "becomes": { "item": "minecraft:clay_ball", "count": 2 }, "ticks": 40 }
```

Um ficheiro `burn_conversions`:

```json
{ "item": "minecraft:log:*", "becomes": { "item": "minecraft:coal:1" }, "requires": ["mypack"] }
```

| Chave      | Tipo           | Predefinição | O que faz                                                                                                                                                                                                                                                 |
| ---------- | -------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`     | id de item     | nenhuma      | O item largado que se converte, como `namespace:name`, `namespace:name:meta`, ou `namespace:name:*` para todos os metas. Um item desconhecido regista uma linha com o nome do ficheiro e o id, e o ficheiro é ignorado.                                   |
| `fluid`    | nome de fluido | nenhum       | Só `item_in_fluid`, obrigatória. O fluido em que o item tem de estar: `water`, `lava`, o nome de um fluido do Forge ou o id do seu bloco. Fluido parado e a correr contam ambos. Um nome que não corresponde a nenhum fluido colocável ignora o ficheiro. |
| `ticks`    | número         | `20`         | Só `item_in_fluid`. Quantos ticks do jogo (20 por segundo) o item tem de passar no fluido. Sair do fluido recomeça a contagem.                                                                                                                            |
| `becomes`  | objeto         | nenhum       | Obrigatório. Em que o item se transforma, com as chaves abaixo.                                                                                                                                                                                           |
| `requires` | lista          | nenhuma      | Ids de pacotes que têm de estar todos carregados para o ficheiro se aplicar.                                                                                                                                                                              |

| Chave de `becomes` | Tipo       | Predefinição | O que faz                                                                                                   |
| ------------------ | ---------- | ------------ | ----------------------------------------------------------------------------------------------------------- |
| `item`             | id de item | nenhuma      | O resultado, como `namespace:name` ou `namespace:name:meta`, com NBT entre chavetas depois, se for preciso. |
| `count`            | número     | `1`          | Quantos resultados dá cada item de entrada.                                                                 |

Cada item de uma pilha largada é convertido: 16 de areia com `count` 2 dão 32 bolas de argila. O resultado toma o lugar do item largado, e o que não cabe numa pilha cai ao lado em mais pilhas. Quando dois ficheiros convertem o mesmo item (no mesmo fluido), vence o primeiro lido.

Uma conversão por fogo acontece com qualquer dano de fogo: lava, um bloco de fogo, um fluido a arder, ou um item já em chamas. O resultado não arde. Fica na lava ou no fogo sem dano até ser apanhado ou desaparecer, ou até o seu chunk descarregar; depois disso arde como qualquer outro item. Um item que o fogo não consegue danificar (um com `fireResistant`) só é convertido num bloco de fogo, já que a lava nunca lhe causa dano.

A lava destrói um item em dois ticks, por isso um ficheiro `item_in_fluid` para `lava` precisa de `ticks` 1, de uma entrada com `fireResistant`, ou de uma conversão por fogo.

O tempo passado num fluido não é guardado: um item cujo chunk descarrega antes de converter começa a contar de novo. As duas pastas são lidas de novo em cada reload.

## Conversões de explosões

*fabrico, saque e comércio*

`<namespace>/explosion_conversions/*.json`

O caminho do ficheiro dá-lhe nome no log e mais nada o lê, por isso vários ficheiros se acumulam.

Transforma um bloco ou um item largado noutro quando uma explosão o apanha. Um ficheiro tem um objeto ou uma lista de objetos, cada um com um `block` ou um `item`.

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2" },
  { "item": "minecraft:iron_ore", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| Chave      | Tipo               | Predefinição | O que faz                                                                                                                                                                                                                             |
| ---------- | ------------------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`    | id de bloco        | nenhuma      | Um bloco que a explosão partiria. `namespace:name` abrange todos os tipos desse bloco; `namespace:name:meta` abrange só esse meta. Um bloco desconhecido regista uma linha e ignora a entrada. Usar `block` ou `item`, nunca os dois. |
| `item`     | id de item         | nenhuma      | Um item largado que a explosão apanha, como `namespace:name`, `namespace:name:meta` ou `namespace:name:*` para todos os metas. Um item desconhecido regista uma linha e ignora a entrada.                                             |
| `becomes`  | id de bloco/objeto | nenhuma      | Obrigatório. Para um `block`, o bloco que fica no seu lugar, como `namespace:name` ou `namespace:name:meta`. Para um `item`, um objeto com as chaves abaixo.                                                                          |
| `requires` | lista              | nenhuma      | Ids de pacotes que têm de estar todos carregados para a entrada se aplicar.                                                                                                                                                           |

| Chave de `becomes` | Tipo       | Predefinição | O que faz                                                                                                   |
| ------------------ | ---------- | ------------ | ----------------------------------------------------------------------------------------------------------- |
| `item`             | id de item | nenhuma      | O resultado, como `namespace:name` ou `namespace:name:meta`, com NBT entre chavetas depois, se for preciso. |
| `count`            | número     | `1`          | Quantos resultados dá cada item de entrada.                                                                 |

Um bloco convertido não é partido e não deixa nada cair: passa a ser o novo bloco no sítio onde estava. Uma regra com meta vence uma regra para o bloco inteiro, e quando duas entradas indicam o mesmo bloco, vence a lida por último. Um item convertido toma o lugar do item largado e a explosão não lhe faz mal. Cada item de uma pilha é convertido, e o que não cabe numa pilha cai ao lado em mais pilhas. Quando duas entradas indicam o mesmo item, vence a primeira lida. Só as explosões no servidor convertem. Cada reload começa sem regras, por isso retirar um ficheiro faz parar a conversão. Um carregamento regista `Loaded N explosion conversion(s)`.

---

## Injeções de saque

*fabrico, saque e comércio*

`<namespace>/loot_injections/*.json`

Um ficheiro aqui acrescenta grupos a tabelas de saque que já existem, do vanilla ou de um mod, sem as substituir como faz um ficheiro em `loot_tables/`. O nome do ficheiro escolhes tu, só a pasta é lida, e vários ficheiros se acumulam. Um grupo injetado é acrescentado depois de correrem as remoções de [Remoções de saque](#remoções-de-saque), por isso uma remoção nunca o tira.

```json
{
  "target": ["minecraft:chests/simple_dungeon", "@mymod", "/minecraft:chests/village/.*/"],
  "targetType": "chest",
  "where": { "dimensions": ["overworld"] },
  "pools": [
    {
      "name": "mypack_extra",
      "rolls": 1,
      "entries": [
        { "type": "item", "name": "mypack:turnip", "weight": 3 }
      ]
    }
  ]
}
```

| Chave        | Obrigatória                             | Valor                              | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                    |
| ------------ | --------------------------------------- | ---------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não                                     | lista de textos                    | nenhum       | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                                                |
| `target`     | sim, a menos que `targetType` seja dado | texto ou lista de textos           | nenhum       | As tabelas a que o ficheiro acrescenta. Cada palavra é um id de tabela (um nome simples recebe `minecraft:`), `@namespace` para todas as tabelas desse namespace, ou `/regex/`, que tem de corresponder ao `namespace:path` inteiro                                                                                          |
| `targetType` | sim, a menos que `target` seja dado     | texto                              | nenhum       | Restringe as tabelas por tipo: `chest` (`chests/`), `block` (`blocks/`), `entity` (`entities/`) ou `fishing` (`gameplay/fishing`). Com `target` também, têm de corresponder ambos. `gift`, `barter` e `archaeology` são aceites e não correspondem a nada nesta versão, com um aviso. Qualquer outro valor ignora o ficheiro |
| `pools`      | sim                                     | lista de objetos de grupo de saque | nenhum       | Grupos de tabela de saque normais, escritos como num ficheiro em `loot_tables/`. Cada um é acrescentado a todas as tabelas que o ficheiro visa. Dá a cada grupo injetado o seu próprio `name`, já que um grupo cujo nome já existe na tabela é registado no log e ignorado                                                   |
| `where`      | não                                     | objeto                             | nenhum       | `dimensions`, `environments`, `seasons`, `biomes` e `structures`. Acrescentado como condição a todos os grupos do ficheiro, para que o grupo só saia nesse sítio. Ausente significa em todo o lado                                                                                                                           |

- Põe `lootInjections` a `false` na configuração para desligar a pasta. As tabelas de saque são dados do servidor, por isso o servidor sozinho basta.
- As chaves `target` e `targetType` funcionam da mesma forma em [Remoções de saque](#remoções-de-saque).

## Remoções de saque

*fabrico, saque e comércio*

`<namespace>/loot_removals/*.json`

Um ficheiro aqui edita uma tabela de saque que já existe, seja do vanilla ou de um mod: tira entradas, muda-lhes o peso, a quantidade ou o item, ajusta um grupo, ou esvazia a tabela, sem substituir a tabela como faz um ficheiro em `loot_tables/`. Um ficheiro pode indicar várias tabelas com `target` e `targetType` (as mesmas chaves de [Injeções de saque](#injeções-de-saque)), e vários ficheiros para a mesma tabela aplicam-se todos.

```json
{
  "target": "minecraft:chests/simple_dungeon",
  "entries": [
    { "pool": "main", "entry": "minecraft:saddle" },
    { "pool": "main", "item": "minecraft:golden_apple", "set": { "weight": 1, "quality": 0, "count": { "min": 1, "max": 2 } } }
  ],
  "items": [
    "minecraft:golden_apple",
    { "id": "minecraft:diamond_sword", "enchanted": true, "not": { "nbt": { "display": { "Name": "Keepsake" } } } }
  ],
  "pools": [
    { "pool": "main", "rolls": { "min": 1, "max": 3 }, "bonusRolls": 0, "conditions": [], "functions": [] }
  ],
  "replace": { "minecraft:saddle": "minecraft:lead" }
}
```

```json
{ "targetType": "entity", "target": "@nyx", "clear": true }
```

| Chave        | Tipo                                                     | O que significa                                                                                                                                                                                                                                    |
| ------------ | -------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | lista de textos                                          | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                      |
| `target`     | texto ou lista de textos                                 | As tabelas que o ficheiro edita: um id de tabela (um nome simples recebe `minecraft:`), `@namespace` para todas as tabelas desse namespace, ou `/regex/` comparado com o `namespace:path` inteiro. Obrigatório, a menos que `targetType` seja dado |
| `targetType` | texto                                                    | `chest`, `block`, `entity` ou `fishing`: só tabelas desse tipo. Com `target` também, têm de corresponder ambos. `gift`, `barter` e `archaeology` não correspondem a nada nesta versão. Outro valor ignora o ficheiro                               |
| `clear`      | booleano, predefinição `false`                           | `true`: remove todos os grupos. A tabela fica vazia, e todas as outras chaves são ignoradas. `false`: os grupos são mantidos como estão escritos.                                                                                                  |
| `entries`    | lista de `{pool, entry}` ou `{pool, item ou entry, set}` | `{pool, entry}` remove a entrada `entry` do grupo `pool`. Um objeto com `set` edita entradas em vez disso, ver abaixo                                                                                                                              |
| `items`      | lista de ids de item ou objetos de item                  | Remove todas as entradas desse item, em todos os grupos. Um objeto testa o item com mais detalhe, ver abaixo.                                                                                                                                      |
| `pools`      | lista de objetos                                         | Altera um grupo no lugar, ver abaixo.                                                                                                                                                                                                              |
| `replace`    | objeto, id de item para id de item                       | Cada entrada de item do primeiro item, em todos os grupos, passa a dar o segundo. Peso, qualidade, funções, condições e nome da entrada mantêm-se.                                                                                                 |

Um objeto de `items` aceita estas chaves, e uma entrada que não testa nenhuma delas é ignorada:

| Chave                  | Valor                             | O que testa                                                                                                |
| ---------------------- | --------------------------------- | ---------------------------------------------------------------------------------------------------------- |
| `id`                   | id de item                        | O item é este                                                                                              |
| `enchanted`, `damaged` | booleano                          | A pilha está, ou não está, encantada ou danificada                                                         |
| `nbt` ou `component`   | objeto ou texto NBT               | A pilha tem estas tags. Ambas as chaves significam o mesmo nesta versão, e dar as duas ignora a entrada    |
| `allOf`, `anyOf`       | lista não vazia de formas de item | Todas, ou pelo menos uma, das formas correspondem. Uma forma é um id de item ou um objeto com estas chaves |
| `not`                  | uma forma de item                 | A forma não corresponde                                                                                    |

Um objeto de `entries` com `set` altera as entradas que encontra e não remove nada. Precisa de exatamente um de `item` (todas as entradas de item desse item) ou `entry` (a entrada com esse nome), e `pool` é opcional, omitido significa todos os grupos:

| Chave (dentro de `set`) | Valor                                 | O que faz                                                                                                                       |
| ----------------------- | ------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `weight`                | número inteiro, de 0 a 1000000        | O peso da entrada                                                                                                               |
| `quality`               | número inteiro, de -1000000 a 1000000 | A qualidade da entrada                                                                                                          |
| `count`                 | número ou `{min, max}`                | Uma função `set_count` acrescentada depois das funções da própria entrada. Uma entrada que não é de item ignora-a, com um aviso |

Um objeto de `pools` precisa de `pool` e de pelo menos uma das outras chaves:

| Chave        | Valor                       | O que faz                                                                |
| ------------ | --------------------------- | ------------------------------------------------------------------------ |
| `pool`       | nome do grupo               | O grupo a alterar, encontrado da mesma forma que `entries` o encontra    |
| `rolls`      | número ou `{min, max}`      | Substitui as jogadas do grupo                                            |
| `bonusRolls` | número ou `{min, max}`      | Substitui as jogadas de bónus do grupo                                   |
| `conditions` | lista de condições de saque | Substitui todas as condições do grupo, por isso `[]` deixa-o sem nenhuma |
| `functions`  | lista de funções de saque   | Acrescentada depois das funções de cada entrada de item do grupo         |

- `pool` corresponde primeiro ao nome de um grupo. Quando nenhum grupo tem esse nome, `main` é o primeiro grupo e `pool<N>` o grupo no índice N, contando desde 0.
- `entry` é o nome da entrada, que é o id do item, a menos que a tabela defina um `entryName`.
- Um id simples em `items` ignora as funções de uma entrada, por isso remove a entrada seja qual for a quantidade, o dano ou o NBT que daria. Um objeto de `items` que testa `enchanted`, `damaged` ou `nbt` só pode ser julgado na pilha que a tabela sorteia, por isso remove as pilhas que correspondem do que a tabela dá, em vez de remover a entrada.
- Num ficheiro, a ordem é: remoções de `entries`, `items`, `replace`, `entries` com `set`, e depois `pools`.
- As remoções correm antes de `loot_injections`, por isso um grupo injetado nunca é removido. Um mod que acrescenta à tabela depois do RDPL mantém o que acrescentou.
- Um grupo, entrada ou item que não corresponda a nada gera um aviso no `rdpl.log`, para que o pacote continue a funcionar depois de um mod ser retirado.
- `lootRemovals` na configuração desliga-as. As tabelas de saque são dados do servidor, por isso o servidor sozinho basta.
- Para tirar um item dos drops de um mob pelo que ele vestia ou segurava, usa [Itens largados por mobs](#itens-largados-por-mobs): o equipamento cai fora da tabela de saque, por isso `items` aqui não o consegue alcançar.

## Nomes modernos de tabelas de saque

*fabrico, saque e comércio*

Tabelas de saque escritas para versões mais recentes do Minecraft usam nomes que o 1.12.2 não tem. O RDPL regista nove deles, por isso uma tabela assim, ou um grupo num ficheiro `loot_tables/`, `loot_injections/` ou `loot_removals/`, lê-se como está escrito. Os nomes são usados da forma como a versão mais recente os usa: condições por `condition`, entradas por `type`, funções por `function`, e propriedades de entidade dentro de `entity_properties`.

```json
{
  "pools": [
    {
      "name": "mypack_rain_only",
      "rolls": 1,
      "conditions": [
        { "condition": "any_of", "terms": [
          { "condition": "weather_check", "raining": true },
          { "condition": "inverted", "term": { "condition": "time_check", "value": { "min": 0, "max": 12000 }, "period": 24000 } }
        ] },
        { "condition": "location_check", "offsetY": 1, "predicate": { "light": { "light": { "min": 0, "max": 7 } } } },
        { "condition": "entity_properties", "entity": "this", "properties": { "distance": { "horizontal": { "min": 0, "max": 20 } }, "slots": { "weapon.mainhand": { "item": "minecraft:bow" } } } }
      ],
      "entries": [
        { "type": "minecraft:alternatives", "children": [
          { "type": "item", "name": "mypack:rain_drop", "conditions": [ { "condition": "weather_check", "thundering": true } ] },
          { "type": "item", "name": "mypack:turnip",
            "functions": [ { "function": "toggle_tooltips", "toggles": { "minecraft:enchantments": false } } ] }
        ] }
      ]
    }
  ]
}
```

Condições:

| Nome             | Chave                                        | Valor                                      | O que faz                                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------- | -------------------------------------------- | ------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `any_of`         | `terms`                                      | lista de condições                         | Cumprida quando pelo menos um termo é cumprido                                                                                                                                                                                                                                                                                                                                                            |
| `all_of`         | `terms`                                      | lista de condições                         | Cumprida quando todos os termos são cumpridos                                                                                                                                                                                                                                                                                                                                                             |
| `inverted`       | `term`                                       | uma condição                               | Cumprida quando o termo não é                                                                                                                                                                                                                                                                                                                                                                             |
| `weather_check`  | `raining`, `thundering`                      | booleano cada, ambos opcionais             | Cumprida quando a chuva e a trovoada do mundo são como indicado. Uma chave omitida não é verificada                                                                                                                                                                                                                                                                                                       |
| `time_check`     | `value`, `period`                            | número ou `{min, max}`; número inteiro     | Cumprida quando a hora do mundo está em `value`. Com um `period` acima de 0 a hora é primeiro reduzida módulo esse período, por isso `24000` dá a hora do dia                                                                                                                                                                                                                                             |
| `location_check` | `offsetX`, `offsetY`, `offsetZ`, `predicate` | números inteiros, predefinição `0`; objeto | Verifica o bloco na posição da entidade saqueada, ou na do matador quando não há nenhuma, deslocado pelos offsets. Nunca cumprida quando não há nenhuma das duas. `predicate.light.light` é um número ou `{min, max}` em que o nível de luz tem de estar, e `predicate.fluid.fluids` uma lista de nomes de fluidos, um dos quais o bloco tem de ter. Outro membro de `predicate` é ignorado, com um aviso |

Propriedades de entidade, escritas dentro de `properties` de uma condição `entity_properties`:

| Nome       | Valor                                              | O que faz                                                                                                                                                                                |
| ---------- | -------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `distance` | objeto com `x`, `y`, `z`, `horizontal`, `absolute` | Cumprida quando a distância da entidade saqueada até à entidade testada se encaixa. Nunca cumprida quando a tabela não tem entidade saqueada                                             |
| `slots`    | objeto de nome de ranhura para predicado de item   | Cumprida quando, para cada nome indicado, pelo menos uma ranhura com esse nome tem um item que corresponde ao predicado. Um nome de ranhura desconhecido faz a tabela falhar ao ser lida |

Os nomes de ranhura são `weapon` (o mesmo que `weapon.mainhand`), `weapon.mainhand`, `weapon.offhand`, `weapon.*`, `armor.head`, `armor.chest`, `armor.legs`, `armor.feet`, `armor.*`, `hotbar.0` a `hotbar.8`, `inventory.0` a `inventory.26`, `enderchest.0` a `enderchest.26`, `villager.0` a `villager.7`, `horse.saddle` e `horse.0` a `horse.14`. Um `*` no fim de um nome (`hotbar.*`, `inventory.*`, `enderchest.*`, `villager.*`, `horse.*`) significa qualquer ranhura desse grupo.

Entradas, escritas como `type` com ou sem `minecraft:`:

| Nome           | Chaves                                                     | O que faz                                                                      |
| -------------- | ---------------------------------------------------------- | ------------------------------------------------------------------------------ |
| `alternatives` | `children`, `conditions`, `weight`, `quality`, `entryName` | Oferece o primeiro filho cujas condições são cumpridas, e nenhum depois dele   |
| `sequence`     | `children`, `conditions`, `weight`, `quality`, `entryName` | Oferece os filhos por ordem, até ao primeiro cujas condições não são cumpridas |
| `group`        | `children`, `conditions`, `weight`, `quality`, `entryName` | Oferece todos os filhos cujas condições são cumpridas                          |

O que uma entrada composta oferece é sorteado pelo grupo como as outras entradas: uma escolha por jogada, pelo peso, entre tudo o que é oferecido. `weight` tem a predefinição `1` e `quality` `0`. As `conditions` da própria entrada têm de ser cumpridas primeiro, e os filhos também podem ser entradas compostas.

Função:

| Nome              | Chave     | Valor                              | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ----------------- | --------- | ---------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `toggle_tooltips` | `toggles` | objeto de id de dica para booleano | `true` mostra essa parte da dica do item, `false` esconde-a, alterando as `HideFlags` do item. Os ids são `minecraft:enchantments`, `minecraft:attribute_modifiers`, `minecraft:unbreakable`, `minecraft:can_destroy`, `minecraft:can_place_on`, e `minecraft:stored_enchantments`, `minecraft:dyed_color`, `minecraft:potion_contents`, `minecraft:jukebox_playable`, que partilham uma flag. Outro id é ignorado, com um aviso |

## Alimentos de reprodução

*animais*

`<namespace>/breeding/*.json`

O nome do ficheiro é à sua escolha, só a pasta é lida, e vários ficheiros somam-se.

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye:0"], "temptSpeed": 1.2 }
  ]
}
```

| Chave        | Obrigatório | Valor                       | Predefinição | O que faz                                                                   |
| ------------ | ----------- | --------------------------- | ------------ | --------------------------------------------------------------------------- |
| `entity`     | sim         | nome de registo da entidade | nenhum       | O animal, pelo nome de registo exato. Subclasses não são reconhecidas       |
| `items`      | sim         | lista de nomes de itens     | nenhum       | Os alimentos. Um nome de item pode terminar em `:meta`                      |
| `temptSpeed` | não         | número                      | `1.0`        | A velocidade a que o animal segue um jogador que tem um destes itens na mão |

Estes são acrescentados ao que o animal já aceita. Alimentam o animal da mesma forma que o seu próprio alimento: o clique direito põe um adulto apaixonado e acelera um bebé. Cavalos, burros, mulas e lhamas têm de estar domesticados e crescidos, como com uma cenoura dourada, e o alimento não cura nem faz crescer um potro. Um animal que já segue o seu próprio alimento (porco, galinha, vaca, ovelha, mooshroom, coelho, jaguatirica) também segue um jogador que tenha estes itens na mão, à velocidade `temptSpeed`; os outros não começam a seguir. Um animal de mod funciona pelo seu id, a menos que a sua própria classe decida ela mesma o alimento.

## Itens largados por mobs

*fabrico, saque e comércio*

`<namespace>/mob_drops/*.json`

O nome do ficheiro escolhes tu, só a pasta é lida, e vários ficheiros se acumulam. Um ficheiro tira itens com nome do que os mobs listados largam quando morrem, seja qual for a origem do drop (uma tabela de saque ou um equipamento vestido e segurado), e acrescenta pilhas a ele. Uma regra pode depender do que o matador segura, do tipo de dano que matou o mob e de o mob já ter largado um item. Sem um ficheiro, nada é tirado nem acrescentado.

```json
{
  "entities": ["minecraft:skeleton", "minecraft:stray", "#water_creature", "team:Red", "tag:boss"],
  "includeVariants": false,
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:skull:0", "count": 1, "chance": 1.0, "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"] }
  ]
}
```

Um acréscimo também pode depender do jogador que matou e escalar com a Pilhagem:

```json
{
  "entities": ["minecraft:zombie"],
  "ranks": ["mypack:elite"],
  "where": { "dimensions": ["overworld"] },
  "adds": [
    { "item": "mypack:coin", "count": 1, "looting": 1, "playerOnly": true, "advancement": "mypack:knight", "tag": "guard", "killerWears": ["mypack:helm"], "runs": "mypack:paid" }
  ]
}
```

Um segundo ficheiro dá a um esqueleto wither a sua própria cabeça, a não ser que ele já tenha largado uma:

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "adds": [
    { "item": "minecraft:skull:1", "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:skull:1"] },
    { "item": "mypack:fragment", "chance": 1.0, "unlessDropped": ["minecraft:skull:1"] }
  ]
}
```

Um ficheiro pode trocar um drop por outro, e um acréscimo pode depender de um drop que já lá está, dar experiência, ou pedir a Sorte do matador:

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow:0": "mypack:flint_arrow" },
  "adds": [
    { "item": "mypack:marrow", "ifDropped": ["mypack:old_bone"], "luckAtLeast": 1 },
    { "experience": "3-6", "playerOnly": true, "luckAtMost": 0 }
  ]
}
```

Um mob pode ser julgado por um script `when` no seu ficheiro, e um acréscimo pode correr um script próprio com um argumento:

```json
{
  "entities": ["minecraft:zombie"],
  "when": { "dimensions": ["overworld"], "scriptFile": "scripts/night_only.js" },
  "adds": [
    { "item": "mypack:coin", "count": 1, "scriptFile": "scripts/coin.js", "args": { "value": 5 }, "include": ["scripts/common.js"] }
  ]
}
```

| Chave                                                                                                          | Obrigatória | Valor                                                                        | Padrão   | O que faz                                                                                                                                                                                                                                                                                              |
| -------------------------------------------------------------------------------------------------------------- | ----------- | ---------------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`                                                                                                     | não         | lista de textos                                                              | nenhum   | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                          |
| `entities`                                                                                                     | sim         | lista de nomes, tipos, equipas ou tags de entidades                          | nenhum   | Os mobs a que o ficheiro se aplica, do vanilla ou de qualquer mod: ids, um tipo (`#monster`, `#creature`, `#ambient`, `#water_creature`, ou `#skeleton` para todos os tipos de esqueleto), `team:<team>` para membros de uma equipa da scoreboard, `tag:<tag>` para entidades com essa tag de comando. |
| `includeVariants`                                                                                              | não         | booleano                                                                     | `false`  | `true`: uma variante de entidade também conta como a entidade em que se baseia, por isso uma variante de `minecraft:zombie` segue a regra listada para o zombie. `false`: só conta o id exato                                                                                                          |
| `strip`                                                                                                        | não         | lista de ids de item (`id:meta`), ou `#` e um nome do dicionário de minérios | nenhum   | Retirados dos drops desses mobs                                                                                                                                                                                                                                                                        |
| `stripTagged`                                                                                                  | não         | booleano                                                                     | `false`  | `true`: uma pilha com NBT além do dano (encantada, com nome) é retirada dos drops, como faz `strip`. `false`: é mantida                                                                                                                                                                                |
| `replace`                                                                                                      | não         | objeto, item para item                                                       | nenhum   | Cada drop do primeiro item (`id` ou `id:meta`; sem meta, qualquer meta corresponde) passa a ser o segundo item, mantendo a quantidade. Quando o novo item tem subtipos, o meta do drop também é mantido. Corre depois de `strip` e antes de `adds`. Um ficheiro só com `replace` é válido              |
| `except`                                                                                                       | não         | lista de nomes, tipos, equipas ou tags de entidades                          | nenhum   | Mobs que o ficheiro deixa de fora mesmo que `entities` os indique, nas mesmas formas                                                                                                                                                                                                                   |
| `adds`                                                                                                         | não         | lista de objetos                                                             | nenhum   | Pilhas acrescentadas aos drops, por ordem                                                                                                                                                                                                                                                              |
| `adds[].item`                                                                                                  | sim         | id de item, `id:meta`                                                        | nenhum   | O que é acrescentado                                                                                                                                                                                                                                                                                   |
| `adds[].count`                                                                                                 | não         | int, ou `{min, max}`                                                         | `1`      | O tamanho da pilha                                                                                                                                                                                                                                                                                     |
| `adds[].chance`                                                                                                | não         | float de 0 a 1                                                               | `1.0`    | Sorteado uma vez por morte                                                                                                                                                                                                                                                                             |
| `adds[].killerHolds`                                                                                           | não         | lista de ids de item ou nomes `#` do dicionário de minérios                  | nenhum   | A mão principal do matador segura um destes                                                                                                                                                                                                                                                            |
| `adds[].damageTypes`                                                                                           | não         | lista de nomes de fonte de dano                                              | nenhum   | O dano que matou o mob é um destes. O dano de fogo de artifício é `fireworks`, e o dano instantâneo e a vida instantânea em mortos-vivos são `magic`                                                                                                                                                   |
| `adds[].requireAll`                                                                                            | não         | booleano                                                                     | `false`  | Com `false`, basta `killerHolds` ou `damageTypes`; com `true`, são precisos os dois. Sem nenhum dos dois, a adição vale sempre                                                                                                                                                                         |
| `adds[].unlessDropped`                                                                                         | não         | lista de ids de item (`id:meta`; sem meta, qualquer meta vale)               | nenhum   | A adição é ignorada quando os drops, incluindo as adições anteriores, já trazem um destes                                                                                                                                                                                                              |
| `adds[].ifDropped`                                                                                             | não         | lista de ids de item (`id:meta`; sem meta, qualquer meta corresponde)        | nenhum   | O acréscimo só se aplica quando os drops, incluindo as adições anteriores, trazem pelo menos um destes                                                                                                                                                                                                 |
| `adds[].experience`                                                                                            | não         | número ou `baixo-alto`                                                       | nenhum   | Orbes de experiência geradas no mob quando o acréscimo se aplica, sorteadas uniformemente dentro do intervalo. Sem `item`, o acréscimo dá só a experiência. `chance`, as condições de abate e `runs` aplicam-se como num item. `count` e `looting` alteram só o item                                   |
| `when`                                                                                                         | não         | objeto                                                                       | nenhum   | Julga o mob onde está: as chaves de mundo como em `where`, mais `script`, que vê o mob como `entity`. Chaves que precisam de um jogador, como `advancement` ou um estatuto, não são verificadas para um mob. Um mob que a falha é saltado pelo ficheiro                                                |
| `ranks`                                                                                                        | não         | lista de nomes de patentes                                                   | qualquer | O ficheiro aplica-se só a um mob de uma destas [patentes](05-creatures-and-hazards-1.md#níveis-de-mobs). Ausente significa todos os mobs, com ou sem patente                                                                                                                                           |
| `where`                                                                                                        | não         | objeto                                                                       | nenhum   | `dimensions`, `environments`, `seasons`, `biomes` e `structures`, verificados no mob. Ausente significa em todo o lado. Também permitido num acréscimo                                                                                                                                                 |
| `adds[].killerWears`                                                                                           | não         | lista de ids de itens ou nomes de dicionário de minérios com `#`             | nenhum   | O assassino, um jogador, usa um destes numa ranhura de armadura ou numa ranhura do Baubles. Somado a `killerHolds`: ambos têm de se verificar                                                                                                                                                          |
| `adds[].advancement`                                                                                           | não         | `namespace:path`                                                             | nenhum   | O acréscimo só se aplica quando um jogador matou o mob e tem este avanço                                                                                                                                                                                                                               |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como num bloqueio de receita                                                 | nenhum   | O estatuto que o jogador assassino precisa, verificado como num bloqueio de receita. Um abate feito por algo que não seja um jogador nunca cumpre nenhum                                                                                                                                               |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | não         | número decimal                                                               | nenhum   | A Sorte do jogador que fez o abate tem de ser pelo menos, ou no máximo, este valor. Um abate por algo que não seja um jogador nunca cumpre nenhum                                                                                                                                                      |
| `adds[].runs`                                                                                                  | não         | id de função                                                                 | nenhum   | Uma função executada sempre que o acréscimo se aplica, como o jogador assassino, ou no mob quando nenhum jogador o matou                                                                                                                                                                               |
| `adds[].script`                                                                                                | não         | texto                                                                        | nenhum   | Texto de script em linha, no lugar de `adds[].scriptFile`, nunca os dois. Vê `entity`, o mob, com `drops` ao lado. Devolver `"cancel"` limpa as quedas do mob                                                                                                                                          |
| `adds[].scriptFile`                                                                                            | não         | `scripts/<nome>.js`                                                          | nenhum   | Um ficheiro de script executado da mesma forma que `adds[].script`, no lugar dele                                                                                                                                                                                                                      |
| `adds[].args`                                                                                                  | não         | objeto                                                                       | nenhum   | Os valores que o script lê como `args`. Um valor que não seja um objeto é registado e ignorado                                                                                                                                                                                                         |
| `adds[].include`                                                                                               | não         | `scripts/<nome>.js` ou uma lista deles                                       | nenhum   | Ficheiros de script que correm primeiro, no mesmo âmbito que o script                                                                                                                                                                                                                                  |
| `adds[].looting`                                                                                               | não         | int                                                                          | `0`      | Itens extra acrescentados por cada nível de Pilhagem na arma do assassino                                                                                                                                                                                                                              |
| `adds[].playerOnly`                                                                                            | não         | booleano                                                                     | `false`  | `true`: o acréscimo só se aplica quando um jogador matou o mob, por isso um abate por `/kill`, fogo ou outro mob não acrescenta nada                                                                                                                                                                   |

- O equipamento só cai quando um jogador matou o mob, ou quando a chance de drop do slot está acima de 1, por isso um pack que tira a espada de um esqueleto também só a vê desaparecer nesse caso.
- As remoções correm primeiro, depois as adições por ordem, depois dos drops do próprio mob e dos drops de ranks.
- Um ficheiro pode também ter um `script` ou `scriptFile` próprio, que corre depois das remoções e dos acréscimos. Um script que devolve `"cancel"` limpa todas as quedas desse mob. O contrato completo do script está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).
- `mobDrops` na configuração desliga a pasta. Os drops são dados do servidor, por isso o servidor sozinho basta.

## Saque de jogadores

*fabrico, saque e comércio*

`<namespace>/player_loot/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

O vanilla 1.12 não dá tabela de saque aos jogadores: a morte larga apenas o inventário, e não existe nome de tabela que um pacote possa substituir. O RDPL adiciona uma, sorteada quando um jogador morre:

```json
{
  "table": "mypack:entities/player",
  "mode": "add",
  "rollOnKeepInventory": false,
  "dropLoose": false
}
```

Uma entrada pode ser só um script, sem tabela, e recebe os seus argumentos e includes como qualquer outro script:

```json
{
  "scriptFile": "scripts/death_toll.js",
  "args": { "toll": 5 },
  "include": ["scripts/common.js"]
}
```

| Chave                 | Obrigatório        | Valor                                  | Predefinição | O que faz                                                                                                                                                                     |
| --------------------- | ------------------ | -------------------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`            | não                | lista de textos                        | nenhum       | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                 |
| `table`               | não, com um script | nome de tabela                         |              | A tabela de saque sorteada quando um jogador morre                                                                                                                            |
| `mode`                | não                | `add` ou `replace`                     | `add`        | Se os itens da tabela se juntam ao inventário ou tomam o lugar dele                                                                                                           |
| `rollOnKeepInventory` | não                | booleano                               | `false`      | Se a tabela chega sequer a ser sorteada numa morte que manteve o inventário: `true` é sorteada, `false` não é                                                                 |
| `script`              | não                | texto                                  | nenhum       | Texto de script em linha, no lugar de `scriptFile`, nunca os dois. Vê o jogador que morre como `entity`, com `drops` ao lado. Devolver `"cancel"` limpa as quedas dessa morte |
| `scriptFile`          | não                | `scripts/<nome>.js`                    | nenhum       | Um ficheiro de script executado da mesma forma que `script`, no lugar dele                                                                                                    |
| `args`                | não                | objeto                                 | nenhum       | Os valores que o script lê como `args`. Um valor que não seja um objeto é registado e ignorado                                                                                |
| `include`             | não                | `scripts/<nome>.js` ou uma lista deles | nenhum       | Ficheiros de script que correm primeiro, no mesmo âmbito que o script                                                                                                         |
| `when`                | não                | objeto                                 | nenhum       | Julga o jogador que morre: as mesmas chaves do `when` de uma carta, mais `script`, que vê o jogador que morre como `player`. Retém a entrada quando falha                     |
| `dropLoose`           | não                | booleano                               | `false`      | Se os itens são postos diretamente no chão em vez de se juntarem aos itens largados na morte: `true` são postos aí, `false` juntam-se aos itens largados na morte             |
| `where`               | não                | objeto                                 | nenhum       | `dimensions`, `environments`, `seasons`, `biomes` e `structures`, como na condição `rdpl:where` abaixo, verificados onde o jogador morreu. Ausente significa em todo o lado   |

`add` larga os itens da tabela juntamente com o inventário; usa-o para recompensas por abate. `replace` descarta o inventário e larga apenas o que a tabela sortear. Uma entrada `replace` nunca descarta um item [vinculado à alma](#itens-vinculados-à-alma).

Com `rollOnKeepInventory` definido como `false`, as mortes sob `keepInventory` (e as mortes em modo espectador, que mantêm sempre o inventário) não sorteiam nada. Ativá-lo mantém as mortes dispendiosas em mundos com keep-inventory.

Vários ficheiros acumulam-se, cada um avaliado à sua maneira. Se alguma entrada aplicável for `replace`, o inventário é limpo uma única vez antes do sorteio, pelo que uma entrada `add` a seu lado continua a ser entregue.

A tabela é uma tabela de saque comum, procurada por nome: pode estar no pacote em `loot_tables/entities/player.json`, ser qualquer tabela do vanilla ou de um mod, e ser alcançada por `loot_injections`. Contexto de saque: o jogador que morre é a entidade saqueada, o assassino (se existir) é o jogador que matou, e a fonte de dano está definida; `killed_by_player`, `entity_properties`, `random_chance_with_looting`, `looting_enchant` e `quality` comportam-se todos normalmente.

Uma função de saque é própria do RDPL, utilizável em qualquer tabela com uma entidade saqueada: `rdpl:killed_name` dá ao item largado o nome da vítima. `format` molda o nome apresentado (`%s` é a vítima, por predefinição apenas o nome), e `tag` escreve antes o nome simples numa chave de texto NBT, para itens que o leem por si próprios.

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "Caveira de %s" } ] }
```

Duas condições de saque são próprias do RDPL, utilizáveis em qualquer pool ou entrada de qualquer tabela:

```json
{ "item": "mypack:crest", "weight": 1,
  "conditions": [
    { "condition": "rdpl:standing", "advancement": "mypack:knight", "tag": "guard", "notTeam": "red" },
    { "condition": "rdpl:where", "dimensions": ["overworld"], "biomes": ["minecraft:plains"] }
  ] }
```

Um ficheiro `loot_injections`, um ficheiro `block_drops`, um ficheiro `mob_drops` e um ficheiro `player_loot` também aceitam um objeto `where` com as mesmas chaves, para que o pool injetado ou a regra só se aplique nesse lugar; sem `where` aplica-se em todo o lado, como antes.

| Condição        | Chaves                                                                                                                 | O que faz                                                                                                                                                                                                                                                                |
| --------------- | ---------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `rdpl:standing` | `advancement`, `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | Verifica-se quando o jogador do contexto de saque cumpre o estatuto, verificado como num bloqueio de receita: o assassino quando um jogador matou a entidade saqueada, caso contrário o jogador para quem a tabela é sorteada, como quem abre um baú. Sem jogador, falha |
| `rdpl:where`    | `dimensions`, `environments`, `seasons`, `biomes`, `structures`                                                        | Verifica-se quando o lugar do contexto de saque está dentro de cada chave indicada. O lugar é a entidade saqueada, caso contrário o jogador; sem nenhum, uma chave que precisa de posição falha, e `dimensions` e `seasons` continuam a ser verificados                  |

Uma entrada com script corre depois da sua tabela, se tiver uma, e um script que devolve `"cancel"` limpa as quedas dessa morte, tal como numa queda de mob. O contrato completo do script está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

**Mods de sepulturas.** Os itens sorteados juntam-se aos itens habituais largados na morte antes de qualquer mod de sepulturas os ler, pelo que acabam na sepultura juntamente com tudo o resto (`replace` põe na sepultura o conteúdo da tabela em vez do inventário). Aplica-se a Gravestone, GraveStone Mod, Corail Tombstone e a qualquer outro que trabalhe a partir da lista de itens largados da morte. Não é necessária qualquer configuração.

`dropLoose` ignora por completo a lista de itens largados: os itens são colocados diretamente no mundo, pelo que os mods de sepulturas nunca os veem; o inventário vai para a sepultura, os itens da tabela ficam no chão para o assassino. Usa-o para despojos que pertencem ao assassino e não à sepultura da vítima. Sem um mod de sepulturas, pouco muda. Ressalva: os itens passam a existir antes de qualquer coisa a jusante poder cancelar os itens largados, pelo que as entradas que não devem sobreviver a uma morte cancelada devem deixá-lo desativado.

Define `playerLoot` na categoria `data` da config como `false` para desativar a pasta por completo.

## Itens vinculados à alma

*fabrico, saque e comércio*

`<namespace>/soulbound/*.json`

O nome do ficheiro é escolhido por si; apenas a pasta é lida, e vários ficheiros acumulam-se. Cada ficheiro faz uma marca, por um encantamento, uma lista de itens ou um booleano na própria tag da pilha, por isso exatamente um de `enchantment`, `items` e `nbt` vai em cada ficheiro. Um ficheiro sem nenhum deles, ou com mais de um, é registado no registo e ignorado.

```json
{
  "enchantment": "mypack:binding_soul",
  "loseChance": 0.25,
  "rollOnKeepInventory": false,
  "graves": "player",
  "loseFirst": false,
  "keepVanishing": false,
  "tooltip": "Soulbound"
}
```

```json
{ "items": ["minecraft:elytra", "mypack:ruby_blade"], "tooltip": "mypack.tooltip.bound" }
```

```json
{ "nbt": "mypack_soulbound", "loseChance": 0.1 }
```

| Chave                                                                       | Obrigatório | Valor                            | Predefinição                                     | O que faz                                                                                                                                                                                                                                                                                                |
| --------------------------------------------------------------------------- | ----------- | -------------------------------- | ------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                  | não         | lista de textos                  | nenhum                                           | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                            |
| `enchantment`                                                               | um de três  | id de encantamento               |                                                  | Qualquer encantamento registado: um do pacote, do vanilla ou de outro mod. Uma pilha de nível 1 ou superior fica marcada. Um id desconhecido é registado uma vez e o ficheiro ignorado no momento da utilização                                                                                          |
| `items`                                                                     | um de três  | lista de ids de itens            |                                                  | Marcados sejam quais forem as tags. Na 1.12.2, `:meta` e `:*` funcionam depois do id, como em `tooltips`                                                                                                                                                                                                 |
| `nbt`                                                                       | um de três  | nome de tag                      |                                                  | Marcado quando a tag raiz da própria pilha tem esse booleano como verdadeiro                                                                                                                                                                                                                             |
| `loseChance`                                                                | não         | 0 a 1                            | `0`                                              | Probabilidade por morte de a marca desaparecer: um nível para `enchantment` (o último nível remove o encantamento), a flag para `nbt`. As marcas de `items` não podem ser perdidas, por isso a chave é ignorada aí com uma linha no registo. 0 nunca, 1 sempre, valores intermédios não são arredondados |
| `rollOnKeepInventory`                                                       | não         | booleano                         | `false`                                          | Se a probabilidade é sorteada numa morte que manteve o inventário (regra keepInventory ou espectador): `true` sorteia, `false` ignora. Mesmo nome e predefinição de `player_loot`                                                                                                                        |
| `graves`                                                                    | não         | `player` ou `grave`              | `player`                                         | `player`: o item nunca chega à lista de itens largados, por isso nenhum mod de túmulos o vê. `grave`: ele segue com os itens largados; um mod de túmulos que o tome ou remova mantém-no, senão regressa ao jogador                                                                                       |
| `loseFirst`                                                                 | não         | booleano                         | `false`                                          | `false`: o item regressa nesta morte e volta sem a marca perdida. `true`: o sorteio vem primeiro, e um item que perdeu toda a marca cai como qualquer outro item                                                                                                                                         |
| `keepVanishing`                                                             | não         | booleano                         | `false`                                          | `false`: um item com a Maldição do Desaparecimento continua a desaparecer, como no vanilla. `true`: a marca prevalece                                                                                                                                                                                    |
| `tooltip`                                                                   | não         | chave de idioma ou texto simples | `rdpl.tooltip.soulbound` (lê "Vinculado à alma") | A linha mostrada. Uma cadeia vazia não mostra nenhuma. Uma chave de idioma quando um ficheiro de idioma carregado a tem, texto simples caso contrário, como faz `tooltips`                                                                                                                               |
| `advancement`                                                               | não         | `namespace:path`                 | nenhum                                           | O avanço que o jogador que morre precisa para esta marca manter alguma coisa. Sem ele, a marca não se aplica a esse jogador                                                                                                                                                                              |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | não         | como num bloqueio de receita     | nenhum                                           | O estatuto que o jogador que morre precisa para esta marca manter alguma coisa, verificado como num bloqueio de receita. `tag` aceita um nome ou uma lista. Uma marca que não se aplica ao jogador não marca nada nessa morte                                                                            |
| `baubles`                                                                   | não         | booleano                         | `false`                                          | `true`: um item marcado usado numa ranhura do Baubles também é mantido, e volta à mesma ranhura ao renascer, se estiver livre. Precisa do Baubles; sem ele, a chave não faz nada                                                                                                                         |

Várias marcas numa pilha: fica marcada se qualquer entrada corresponder. `graves` é `player` se alguma entrada correspondente o disser. Cada entrada correspondente de `enchantment` ou `nbt` sorteia a sua própria probabilidade. Aparece uma linha de dica por cada `tooltip` não vazio e distinto das entradas correspondentes.

**Na morte.** Com `graves` em `player`, a predefinição, um item marcado sai do inventário no início da morte, antes que qualquer mod de túmulos ou a lista de itens largados o veja, e regressa ao jogador no renascimento. Se outro mod cancelar a morte, como faz um efeito tipo totem, os itens voltam ao inventário.

**Perder a marca.** Com `loseFirst` a `false`, uma marca perdida mantém ainda assim o item nessa morte, e o item regressa sem a marca. Com `loseFirst` a `true`, o sorteio vem primeiro, e um item que perde toda a marca cai como qualquer outro item.

**Túmulos.** Com `graves` em `grave`, os itens marcados juntam-se aos itens largados com tudo o resto. Os que um mod de túmulos tomar ficam com ele, e os restantes regressam ao jogador no renascimento.

**keepInventory e espectadores.** O vanilla mantém tudo numa morte com keepInventory e numa morte de espectador, por isso nada é movido. Uma marca só é sorteada nessas mortes quando `rollOnKeepInventory` é verdadeiro.

**Substituir.** Uma entrada `replace` em [Saque de jogadores](#saque-de-jogadores) nunca descarta um item vinculado à alma.

**Maldição do Desaparecimento.** O vanilla destrói um item amaldiçoado quando o jogador morre, antes de existirem itens largados. Por isso um item com essa maldição segue sempre o modo jogador quando `keepVanishing` é verdadeiro, qualquer que seja o `graves`. Com `keepVanishing` falso, desaparece como no vanilla.

**Condições.** Uma marca com `advancement` ou uma chave de estatuto é verificada contra o jogador que morre em cada passo da morte. A dica verifica o jogador que segura a pilha, e verifica o avanço e as linhas da scoreboard como o cliente as conhece. As tags da scoreboard não são enviadas ao cliente, por isso uma marca condicionada por `tag` não mostra nenhuma linha de dica aí, embora o servidor continue a guardar o item.

**O que não alcança.** Itens fora do inventário vanilla só são alcançados em ranhuras do Baubles, e só por uma marca com `baubles` a `true`.

**Config.** Define `soulbound` na categoria `data` da config como `false` para desligar a pasta: nenhum ficheiro é lido, nada é mantido e nenhuma dica aparece. A dica fica também desligada quando `vanillaClients` é `true`, e precisa do mod no cliente. A marcação funciona só com o servidor e clientes vanilla.

## Variedade alimentar

*fabrico, saque e comércio*

`<namespace>/diets/*.json`

O nome do ficheiro é livre, só a pasta é lida e só um ficheiro vale. Se houver vários, o primeiro carregado é usado e os restantes são registados no log e ignorados.

Normalmente um alimento sacia o mesmo, por muitas vezes que seja comido. Com um ficheiro aqui, um alimento que já está entre as refeições recentes do jogador sacia menos, e uma dieta variada sacia mais. Sem o ficheiro nada muda e nada é registado.

```json
{
  "requires": [],
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#listAllmeatraw"],
  "variety": [ { "distinct": 4, "multiplier": 1.25, "effects": [ { "potion": "minecraft:regeneration", "duration": 200 } ] },
               { "distinct": 7, "multiplier": 1.5, "effects": [ { "potion": "minecraft:resistance" } ], "runs": "mypack:diet/well_fed" } ],
  "keepOnDeath": { "hunger": [4, 20], "saturation": [0, 20] }
}
```

| Chave         | Obrigatório | Valor                                  | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------- | ----------- | -------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `memory`      | não         | int ≥ 1                                | `10`         | Quantas refeições cada jogador recorda; a mais antiga é esquecida primeiro                                                                                                                                                                                                                                                                                                                                                                         |
| `repeat`      | não         | lista de float ≥ 0                     | `[1.0]`      | O multiplicador para a 1.ª, 2.ª, 3.ª vez que o mesmo alimento aparece entre as refeições recordadas; a última entrada repete-se                                                                                                                                                                                                                                                                                                                    |
| `variety`     | não         | lista de objetos                       | nenhum       | Cada objeto tem `distinct` (int ≥ 1) e `multiplier` (float ≥ 0): quando as refeições recordadas reúnem essa quantidade de alimentos diferentes, o ganho é multiplicado por `multiplier`                                                                                                                                                                                                                                                            |
| `groups`      | não         | lista de textos                        | nenhum       | IDs de itens ou nomes `#ore`; um alimento que corresponde conta como essa entrada, por isso um nome de minério é um só alimento; vale a primeira correspondência                                                                                                                                                                                                                                                                                   |
| `exempt`      | não         | lista de texto                         | nenhum       | Ids de item ou nomes `#ore`; uma comida que corresponde a uma entrada é deixada em paz: não é lembrada nem contada, e o seu ganho nunca muda. Tem prioridade sobre `groups`                                                                                                                                                                                                                                                                        |
| `effects`     | não         | lista de objetos                       | nenhum       | Dentro de um objeto `variety`: efeitos de poção dados depois de cada refeição enquanto esse escalão for o mais alto que o jogador alcançou. Cada um tem `potion`, `duration` em ticks (predefinição `1200`), `amplifier`, `ambient` e `showParticles` (predefinição `false`)                                                                                                                                                                       |
| `runs`        | não         | id de função                           | nenhum       | Dentro de um objeto `variety`: uma função executada como o jogador na refeição que o leva a esse escalão vindo de baixo, uma vez por travessia                                                                                                                                                                                                                                                                                                     |
| `script`      | não         | texto                                  | nenhum       | Dentro de um objeto `variety`: texto de script em linha, executado com `runs` na mesma refeição, uma vez por cada subida de escalão. Nunca com `scriptFile` no mesmo escalão                                                                                                                                                                                                                                                                       |
| `scriptFile`  | não         | `scripts/<nome>.js`                    | nenhum       | Dentro de um objeto `variety`: um ficheiro de script executado da mesma forma que `script`                                                                                                                                                                                                                                                                                                                                                         |
| `args`        | não         | objeto                                 | nenhum       | Dentro de um objeto `variety`: os valores que o script lê como `args`. Um valor que não seja um objeto é registado e ignorado                                                                                                                                                                                                                                                                                                                      |
| `include`     | não         | `scripts/<nome>.js` ou uma lista deles | nenhum       | Dentro de um objeto `variety`: ficheiros de script que correm primeiro, no mesmo âmbito que o script                                                                                                                                                                                                                                                                                                                                               |
| `keepOnDeath` | não         | objeto                                 | nenhum       | Ao reaparecer depois de morrer, o novo jogador recebe a fome e a saturação do anterior, cada uma limitada ao intervalo `hunger` ou `saturation`, um par `[min, max]` entre 0 e 20 que por predefinição é `[0, 20]`. Sem a chave, a reposição do vanilla mantém-se. Um ficheiro que contém apenas esta chave não é um ficheiro de dieta: não define a dieta e não conta como o único ficheiro de dieta. Vale o primeiro ficheiro que define a chave |
| `tooltip`     | não         | true ou false                          | `false`      | `true`: cada item alimentar ganha mais uma linha na descrição, mostrando se o jogador já comeu esse alimento, se nunca o comeu ou se não conta. `false`: as descrições dos alimentos ficam como estão. Precisa do pack também no cliente                                                                                                                                                                                                           |
| `messages`    | não         | objeto                                 | —            | Linha na barra de ação depois de comer: `repeat` se o multiplicador de repetição for inferior a 1, `variety` se superior; texto, chave de idioma ou `""`; predefinição `rdpl.diet.*`                                                                                                                                                                                                                                                               |
| `requires`    | não         | lista de strings                       | nenhum       | Ids de mod, espaços de nomes de pack ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                                                                    |

Um valor inválido regista um erro no log com o nome do ficheiro e esse ficheiro é ignorado. Uma poção que não existe é ignorada ao dar o efeito. `runs` dispara outra vez se refeições saírem da memória, o jogador descer abaixo do escalão e voltar a subir até ele. Uma entrada de `exempt` que não corresponde a nada regista um aviso no log com o nome do ficheiro e da entrada, e só ela é ignorada; o resto do ficheiro é carregado.

Onde quer que uma condição de equipa ou de pontuação seja lida, como o `when` de uma carta, uma passagem ou uma recompensa de corações ganhos, `dietAtLeast` (int ≥ 1) funciona ao lado dela: vale enquanto as refeições lembradas do jogador tiverem pelo menos esse número de comidas diferentes, com `groups` aplicados. Com `"dietCount": "lifetime"` ao lado, conta todos os alimentos diferentes que o jogador já comeu, em vez de só as refeições recordadas; `"dietCount": "memory"` é o valor por defeito e o comportamento antigo. Sem um ficheiro de Variedade alimentar, nunca é cumprida e o log regista um erro.

Quando um jogador acaba de comer, o que o alimento realmente restaurou de fome e saturação (depois dos limites do próprio jogo) é multiplicado por um único fator. O fator é a entrada de `repeat` correspondente ao número de vezes que esse alimento já está entre as refeições recordadas (a 1.ª entrada se não está nenhuma vez), vezes o escalão de `variety` com o maior `distinct` atingido, qualquer que seja a posição dele no ficheiro. `distinct` é o número de alimentos diferentes entre as refeições recordadas, contando a atual, depois de cortar a lista em `memory`. O ganho de fome é arredondado a um ponto inteiro de fome e a nova fome fica entre 0 e 20. A saturação muda pelo mesmo fator, sem passar da nova fome. No exemplo acima, a segunda maçã seguida restaura metade, e o quarto alimento diferente recordado restaura 1,25 vez.

Conta todo o alimento, do vanilla, de um mod ou de um pacote, incluindo os definidos por `overrides`. Um alimento que dá 1 ou mais pontos de fome é sempre registado, mesmo quando o jogador já está com a fome cheia e nada é reposto, por isso uma maçã dourada comida com a fome cheia também conta. Um alimento que não dá pontos de fome só conta quando a refeição aumenta a fome ou a saturação; poções e leite nunca contam. O bolo também conta, uma fatia por refeição, como o alimento `minecraft:cake`, e também um bloco de bolo de um mod que estende o do vanilla; `groups` e `exempt` aplicam-se-lhe pelo seu item. Um item que não é alimento, bolo nem alimento feito por override nunca conta, seja o que for que reponha. A linha `tooltip` segue a mesma regra, por isso aparece no bolo e nos alimentos feitos por override e em mais nenhum. As refeições são guardadas por jogador e mantêm-se depois da morte e dos reinícios.

Além das refeições recordadas, cada jogador tem uma lista vitalícia: cada alimento diferente que já comeu, com `groups` e `exempt` aplicados, nunca cortada por `memory`. Mantém-se depois da morte e de reiniciar. Um jogador cujo save é anterior à lista recebe o preenchimento uma vez, a partir das refeições recordadas. A lista só é lida onde um pack pede `dietCount` `lifetime`, numa recompensa ou perda de corações e em qualquer `dietAtLeast`; `repeat` e `variety` usam sempre as refeições recordadas.

As variantes de um alimento, como a maçã dourada, contam como alimentos diferentes.

## Aldeões e trocas

*fabrico, saque e comércio*

`<namespace>/villagers/*.json`

O caminho do ficheiro é o nome de registo da profissão, pelo que `mypack/villagers/jeweller.json` regista `mypack:jeweller`, que uma troca passa então a indicar em `profession`.

```json
{
  "careers": ["gem_cutter", "appraiser"],
  "texture": "mypack:textures/entity/villager/jeweller.png",
  "zombieTexture": "mypack:textures/entity/zombie_villager/jeweller.png"
}
```

| Chave           | Obrigatório | Valor              | Predefinição               | O que faz                                                                     |
| --------------- | ----------- | ------------------ | -------------------------- | ----------------------------------------------------------------------------- |
| `careers`       | sim         | lista de nomes     | nenhum                     | As carreiras que esta profissão oferece. Uma profissão sem nenhuma é recusada |
| `texture`       | não         | caminho de textura | o aldeão do vanilla        | O aspeto do aldeão                                                            |
| `zombieTexture` | não         | caminho de textura | o aldeão zombie do vanilla | O aspeto depois de zombificado                                                |

### Trocas

*aldeões e trocas*

`<namespace>/trades/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "career": "gem_cutter",
      "level": 1,
      "maxUses": 12,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:gold_nugget", "min": 1, "max": 2 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| Chave          | Obrigatório | Valor             | Predefinição | O que faz                                  |
| -------------- | ----------- | ----------------- | ------------ | ------------------------------------------ |
| `profession`   | sim         | nome da profissão |              | De quem é esta troca                       |
| `career`       | sim         | nome da carreira  |              | Que carreira dentro dela                   |
| `level`        | não         | número inteiro    | `1`          | Em que nível de troca aparece              |
| `maxUses`      | não         | número inteiro    | `12`         | Vezes que pode ser usada antes de bloquear |
| `buy`          | sim         | pilha             |              | O que o aldeão pede                        |
| `buySecondary` | não         | pilha             | nenhum       | Um segundo item pedido além de `buy`       |
| `sell`         | sim         | pilha             |              | O que o aldeão dá em troca                 |

Uma pilha é `item` com `min` (`1`) e `max` (`min`), pelo que um preço fixo é apenas `min`. Acrescente `nbt` para pedir ou entregar uma pilha com dados NBT:

```json
{ "item": "minecraft:potion", "min": 1, "nbt": "{Potion:\"minecraft:healing\"}" }
```

| Chave  | Obrigatório | Valor               | Predefinido | O que faz                                                                                                            |
| ------ | ----------- | ------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------- |
| `item` | sim         | nome do item        |             | O item, como `mod:item` ou `mod:item:meta`                                                                           |
| `min`  | não         | int                 | `1`         | A quantidade, ou a quantidade mínima                                                                                 |
| `max`  | não         | int                 | `min`       | A quantidade máxima                                                                                                  |
| `nbt`  | não         | texto NBT (`{...}`) | nenhum      | A tag da pilha. O mesmo texto pode vir a seguir ao nome do item, como `minecraft:potion{Potion:"minecraft:healing"}` |

Sempre que um nome é lido como pilha, um `{...}` a seguir define a tag da pilha, e um portão, combustível ou outra verificação que compare pilhas aceita qualquer pilha com pelo menos essas tags, por isso uma pilha simples do item não conta. Um nome numa pilha que já não existe também é procurado nas renomeações do registo.

Um array `clear` ao lado de `trades` remove as trocas que uma carreira já tem. Um ficheiro pode ter `clear` sem `trades`.

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "farmer", "level": 1 },
    { "profession": "minecraft:librarian", "requires": ["mypack:library"] },
    { "profession": "minecraft:farmer", "career": "farmer", "sells": "minecraft:bread" },
    { "profession": "minecraft:farmer", "buys": ["minecraft:wheat", "#cropPumpkin"] }
  ]
}
```

| Chave                | Obrigatório | Valor             | Predefinição | O que faz                                                                                                                          |
| -------------------- | ----------- | ----------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------- |
| `clear`              | não         | array             | nenhum       | As carreiras a esvaziar, cada uma como objeto                                                                                      |
| `clear[].profession` | sim         | nome da profissão |              | De quem remover as trocas                                                                                                          |
| `clear[].career`     | não         | nome da carreira  | todas        | Que carreira dentro dela; se omitida, todas as carreiras da profissão                                                              |
| `clear[].level`      | não         | `1` a `5`         | todos        | Que nível de troca esvaziar; se omitido, todos os níveis                                                                           |
| `clear[].requires`   | não         | lista de mods     | nenhum       | A entrada só se aplica quando estes mods estão carregados, como `requires` noutros sítios                                          |
| `clear[].sells`      | não         | seletores de item | nenhum       | Remove só as trocas cujo item de resultado corresponde; as outras trocas da carreira ficam                                         |
| `clear[].buys`       | não         | seletores de item | nenhum       | Remove só as trocas com um item de preço a corresponder em qualquer das duas ranhuras de preço; as outras trocas da carreira ficam |

`sells` e `buys` aceitam um nome ou uma lista deles: `mod:item`, `mod:item:meta`, `mod:*` para um mod inteiro, `#nomedicionario` e `@tab:Label`. Com os dois, uma troca tem de corresponder aos dois para sair. Um `clear` com `sells` ou `buys` remove as trocas correspondentes das listas que a carreira já tem, dentro do `level` e da `career` indicados, e deixa o resto. Um seletor que não corresponde a nenhum item regista uma linha no log com o nome do ficheiro e o seletor, e essa entrada não remove nada.

Esvaziar remove as trocas que o vanilla e outros mods deram à carreira, depois de cada mod ter adicionado as suas e antes de qualquer troca do teu pacote ser adicionada. As trocas que um mod adiciona mais tarde, no arranque do servidor, não são removidas. Os aldeões que já têm trocas mantêm-nas. Esvaziar o nível 1 sem adicionar nada deixa um aldeão que não consegue trocar. As trocas do pacote passam agora a vir depois das trocas dos outros mods no mesmo nível.

Uma troca também pode depender do jogador que abre a janela. Quem não cumpre uma condição não vê a troca, e os outros jogadores não são afetados. Todas as condições têm de se verificar ao mesmo tempo, e são avaliadas sempre que a janela é aberta.

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
      "career": "farmer",
      "level": 1,
      "advancement": "mypack:ready",
      "team": "red",
      "objective": "rep",
      "scoreAtLeast": 5,
      "priceScale": { "objective": "rep", "perPoint": -0.1, "min": 0.5, "max": 2.0 },
      "buy": { "item": "minecraft:clay_ball", "min": 10 },
      "sell": { "item": "minecraft:emerald" }
    }
  ]
}
```

| Chave                                  | Obrigatório | Valor                             | Predefinição | O que faz                                                                                                                                                                                                                                                                 |
| -------------------------------------- | ----------- | --------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                          | não         | `namespace:path`                  | nenhuma      | Só um jogador com este progresso vê a troca                                                                                                                                                                                                                               |
| `team`                                 | não         | nome da equipa                    | nenhuma      | Só um membro desta equipa do marcador vê a troca                                                                                                                                                                                                                          |
| `objective`, `scoreAtLeast`            | não         | texto, inteiro                    | nenhuma      | Só um jogador cuja pontuação no objetivo seja pelo menos este valor vê a troca. São precisos os dois, e um jogador sem pontuação não passa                                                                                                                                |
| `notTeam`, `anyTeam`, `tag`, `scoreOf` | não         | como numa trava de receita        | nenhum       | `team` também aceita uma lista. `notTeam` esconde a troca a um membro destas equipas, `anyTeam` (`true`) exige que o jogador esteja em alguma equipa, `tag` exige todas as tags de scoreboard indicadas, e `scoreOf` definido como `team` lê a linha da equipa do jogador |
| `dimensions`                           | não         | lista de ids ou nomes de dimensão | nenhum       | Só é oferecida enquanto o aldeão está numa destas dimensões, pelo id ou nome, como `-1` ou `the_nether`                                                                                                                                                                   |
| `environments`                         | não         | lista de nomes de ambiente        | nenhum       | Só é oferecida enquanto um destes ambientes está ativo na posição do aldeão. Isto é uma condição da troca; a lista `trades` de um ambiente é outra forma de dar outras trocas a um aldeão                                                                                 |
| `seasons`                              | não         | lista de nomes de estação         | nenhum       | Só é oferecida enquanto a dimensão do aldeão está numa destas estações                                                                                                                                                                                                    |
| `priceScale`                           | não         | objeto                            | nenhuma      | Multiplica a quantidade de `buy` por `clamp(1 + score * perPoint, min, max)`, arredondada, no mínimo 1 e no máximo o tamanho da pilha. `objective` e `perPoint` são obrigatórios, `min` é `0.0` por predefinição e `max` `10.0`, e um jogador sem pontuação conta como 0  |

`priceScale` altera só `buy`, nunca `buySecondary`. O jogo distingue uma troca condicional das outras trocas do aldeão pela profissão e pelos itens (`buy`, `buySecondary` e `sell`, com os seus metadados), por isso dá-lhe itens que nenhuma outra troca dessa profissão use. Duas trocas do pack com os mesmos itens: a segunda é ignorada e registada no log. O mesmo vale para trocas condicionais dentro de `trades` de um ambiente, que são comparadas só dentro desse ambiente, por isso dois ambientes podem cada um ter uma troca com os mesmos itens. Os aldeões cujas trocas já foram geradas mantêm-nas.

---

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](03-blocks-and-items-2.md) · [Seguinte →](05-creatures-and-hazards-1.md)
