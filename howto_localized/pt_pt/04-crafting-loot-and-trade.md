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
  "untag": ["minecraft:stick"],
  "withPlacedForm": true,
  "bridges": true
}
```

| Chave            | Obrigatório | Valor                                    | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ---------------- | ----------- | ---------------------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | não         | lista de nomes de blocos e itens         | nenhum       | O que é desativado. Os metadados como terceira parte, `"thermalfoundation:material:128"`, desativam apenas esse item, e `:*` todos os metadados. Um nome terminado em `*` corresponde a todos os nomes que começam pelo resto. `"@tab:buildingBlocks"` corresponde a todos os itens desse separador do modo criativo, escrito com o nome do separador como texto sensível a maiúsculas depois de `@tab:`; um nome de separador desconhecido regista um erro no log, com a lista dos nomes conhecidos, e não corresponde a nada. `"*"` sozinho significa tudo                                                                |
| `namespaces`     | não         | lista de ids de mods                     | nenhum       | Todos os blocos e itens do mod                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `oreDict`        | não         | lista de nomes do dicionário de minérios | nenhum       | Todos os itens registados sob esse nome, que fica vazio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `hideOnly`       | não         | `true` ou `false`                        | `false`      | Com `true`, o ficheiro esconde o que lista apenas no JEI e no HEI. Esses blocos e itens continuam fabricáveis, colocáveis e utilizáveis                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `untag`          | não         | lista de nomes de blocos e itens         | nenhum       | Retira os itens listados de todos os nomes do dicionário de minérios em simultâneo. Continuam no jogo, ao contrário dos desativados. Os nomes escrevem-se como em `names`                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `hideCategories` | não         | lista de ids de categorias do JEI        | nenhum       | Categorias de receitas do JEI a esconder, pelo id que o JEI dá à categoria, como `minecraft.smelting` para receitas de fornalha. Cada categoria listada desaparece do JEI e do HEI, com as suas receitas. É lida em todos os ficheiros, seja o que for que `hideOnly` diga, e não altera o próprio jogo. Um id que nenhum plugin carregado regista é registado no log como erro, e a categoria continua a ser mostrada como antes. Não faz nada sem o JEI ou o HEI. Um pacote que esconde categorias sem um ficheiro desativado faz isso num [ficheiro de visualizador](10-other-mods.md#ficheiros-de-visualizador-do-jei). |
| `fluids`         | não         | lista de nomes de fluidos                | nenhum       | Cada item que contém um destes fluidos, como um balde cheio, um item de tanque ou um bidão, fica desativado como um item listado, por isso não pode ser usado, colocado nem apanhado, nem o fluido pode ser despejado a partir dele. Os nomes são nomes de fluidos do 1.12.2, como `lava`; um que não seja um fluido registado é assinalado como erro no registo                                                                                                                                                                                                                                                            |
| `dimensions`     | não         | lista de dimensões                       | nenhum       | Limita o que o ficheiro desativa para uso, colocação, recolha e remoção a estas dimensões, por id como `-1` ou por nome como `the_nether`. Receitas, saques e trocas continuam desativados em todo o lado. Um ficheiro sem isto desativa em todo o lado                                                                                                                                                                                                                                                                                                                                                                     |
| `requires`       | não         | lista de ids de mods                     | nenhum       | O ficheiro é ignorado, a menos que todos estejam carregados. As entradas `config:` e `file:` funcionam como em todos os outros sítios                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `withPlacedForm` | não         | `true` ou `false`                        | `false`      | `true` também desativa, para cada item que este ficheiro seleciona, o item em que é colocado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `bridges`        | não         | `true` ou `false`                        | `false`      | `true` também remove as entradas desativadas das máquinas alcançadas por uma [ponte de receitas](#receitas-de-máquinas). Um ficheiro que o defina para `true` liga-o para todos os ficheiros de desativação                                                                                                                                                                                                                                                                                                                                                                                                                 |

Um bloco ou item desativado:

- desaparece de todos os separadores do modo criativo e do separador de pesquisa, e fica oculto no JEI e no HEI
- não tem receita que o produza ou use: desaparece toda a receita de criação que o tem como resultado, e também toda a receita de criação com uma ranhura que só ele pode preencher, tal como toda a receita de fornalha que o funde ou que o tem como resultado. Uma ranhura que também aceita outra coisa mantém a sua receita, e uma ranhura de dicionário de minérios limita-se a perdê-la juntamente com o nome
- é retirado de todos os nomes do dicionário de minérios
- é removido de todos os sorteios de saque, sejam baús, mobs ou pesca, dos itens largados por blocos e das trocas de aldeões, e uma pilha dele largada no chão desaparece
- não pode ser colocado, usado, brandido nem apanhado, e a pilha na mão é apagada quando um jogador tenta
- é apagado onde quer que apareça uma pilha dele: do inventário e do baú do Ender de um jogador ao iniciar sessão e a cada segundo depois, de qualquer contentor quando um jogador o abre, de baús e outros inventários quando o seu chunk carrega, e de um armazém de Ender do pacote ao iniciar sessão e sempre que é aberto ou alcançado por automação. A remoção abrange também o que os mobs e as entidades guardam, verificado à medida que entram no mundo ou o seu chunk carrega: molduras de itens, equipamento de suportes de armadura e de mobs, baús de carrinhos de minas, inventários de cavalos e de aldeões e o armazenamento de entidades do pacote, que também recusa uma pilha desativada vinda de automação
- é removido do mundo onde está colocado: cada bloco seu transforma-se em ar, juntamente com a sua entidade de bloco, à medida que o seu chunk carrega e de novo quando o chunk e os seus vizinhos estão populados, por isso um bloco que a geração do mundo decora também é removido
- nunca é colocado por uma reação de fluidos nem por uma troca `becomes` de dureza: uma reação ou troca que colocaria um bloco desativado não coloca nada, e o registo indica-o no arranque

Para trocar blocos colocados por outra coisa em vez de os remover, dá-lhes uma linha `blockReplacements`, como `thermalfoundation:ore=minecraft:stone`, no modelo de mundo, vê [Substituições](09-control-2.md#substituições). Um bloco que o processo de substituição troque fica entregue a esse processo. As receitas que outro mod mantém dentro das suas próprias máquinas pertencem a esse mod e não são alcançadas, exceto as que uma ponte de receitas alcança quando `bridges` é `true`. Os ficheiros são lidos uma vez no arranque, e `content.disabled` na config desativa a pasta, o que exige um reinício.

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
  "tooltip": "Reserved for the miners team",
  "message": "Only the miners team can craft this",
  "withPlacedForm": true
}
```

| Chave                                                                                                   | Obrigatório | Valor                                    | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                           |
| ------------------------------------------------------------------------------------------------------- | ----------- | ---------------------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | não         | `namespace:path`                         | nenhum       | O progresso que um jogador precisa de ter obtido antes de estes itens lhe aparecerem. Um ficheiro sem isto nem uma das chaves de condição abaixo continua bloqueado para todos, tal como um que nomeie um progresso que nenhum pacote define; o registo avisa no arranque do servidor                                                                                               |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como num bloqueio de receita             | nenhum       | A posição que um jogador precisa de ter, verificada como num bloqueio de receita. Com `advancement` definido, o jogador precisa de ambos                                                                                                                                                                                                                                            |
| `data`                                                                                                  | não         | objeto ou lista de objetos               | nenhum       | Verificações de dados sincronizados que o jogador tem de cumprir, escritas como o `data` de um portão de spawn. Todas as verificações têm de se cumprir                                                                                                                                                                                                                             |
| `worn`                                                                                                  | não         | nome de item                             | nenhum       | Um item que o jogador tem de vestir numa ranhura de armadura, ou numa ranhura de Baubles quando Baubles está instalado                                                                                                                                                                                                                                                              |
| `gate`                                                                                                  | não         | id de portão                             | nenhum       | Um [portão](06-the-world-2.md#passagens) que o jogador tem de ter desbloqueado. Um portão que nada define nunca abre                                                                                                                                                                                                                                                                |
| `names`                                                                                                 | não         | lista de nomes de itens                  | nenhum       | O que é bloqueado. Os metadados como terceira parte, `"thermalfoundation:material:128"`, bloqueiam apenas esse item, e `:*` todos os metadados. Um nome terminado em `*` corresponde a todos os nomes que começam pelo resto. `"@tab:buildingBlocks"` corresponde a todos os itens desse separador do modo criativo, como num ficheiro de desativação. `"*"` sozinho significa tudo |
| `namespaces`                                                                                            | não         | lista de ids de mods                     | nenhum       | Todos os itens do mod                                                                                                                                                                                                                                                                                                                                                               |
| `oreDict`                                                                                               | não         | lista de nomes do dicionário de minérios | nenhum       | Todos os itens registados sob o nome                                                                                                                                                                                                                                                                                                                                                |
| `fluids`                                                                                                | não         | lista de nomes de fluidos                | nenhum       | Cada item que contém um destes fluidos, como um balde cheio ou um item de tanque. Os nomes são nomes de fluidos do 1.12.2, como `lava`                                                                                                                                                                                                                                              |
| `recipes`                                                                                               | não         | `true` ou `false`                        | `false`      | `true` também impede a criação: uma receita de criação cujo resultado é um destes itens mostra uma ranhura de resultado vazia enquanto o bloqueio está fechado para esse jogador, tal como faz um [bloqueio de receita](#bloqueios-de-receitas). Um jogador que cumpriu o bloqueio cria normalmente                                                                                 |
| `tooltip`                                                                                               | não         | texto                                    | nenhum       | Uma linha acrescentada à descrição de um item bloqueado enquanto a condição de `team`, `notTeam`, `anyTeam` ou de pontuação do jogador falha. O cliente vê sempre as equipas, e a pontuação só quando a tabela de pontuações enviou esse objetivo, por isso um bloqueio que espera por `tag`, `dietAtLeast`, `data`, `worn`, `gate` ou um progresso não mostra nenhuma linha        |
| `requires`                                                                                              | não         | lista de ids de mods                     | nenhum       | O ficheiro é ignorado, a menos que todos estejam carregados. As entradas `config:` e `file:` funcionam como em todos os outros sítios                                                                                                                                                                                                                                               |
| `message`                                                                                               | não         | texto ou `card:<id>`                     | nenhum       | Texto simples, não uma chave de idioma, mostrado a vermelho com as marcas de texto habituais (negrito, itálico, código) acima da barra de atalhos quando o bloqueio impede um fabrico, por isso só com `recipes` definido como `true`, no máximo uma vez a cada 2 segundos. `card:<id>` mostra esse cartão em vez disso                                                             |
| `withPlacedForm`                                                                                        | não         | `true` ou `false`                        | `false`      | `true` também bloqueia, para cada item que este ficheiro seleciona, o item em que é colocado                                                                                                                                                                                                                                                                                        |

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
    { "input": "mypack:ruby_ore", "output": "mypack:ruby", "count": 2, "experience": 1.0, "time": 100 }
  ],
  "fuel_conversions": [
    { "smelted": "minecraft:sponge:1", "fuel": "minecraft:bucket", "leaves": "minecraft:water_bucket" }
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
| `time`       | não         | int, ticks     | `200`        | Duração de uma cozedura, no mínimo 1                                                                                       |

Uma adição cujo ingrediente já é cozido noutra coisa é ignorada, e o log indica para o que esse ingrediente passa a cozer agora; remove essa receita no mesmo ficheiro para a substituir. A exceção é uma adição com o mesmo ingrediente e o mesmo resultado de uma receita existente e um `time` diferente de 200, que só define o tempo dessa receita.

As entradas em `remove` são ou um nome de item simples, que remove todas as receitas que o produzem, ou um objeto com `input`, `result` ou ambos para restringir. Um `input` que começa por `#` é um nome de dicionário de minérios e remove as receitas de todos os itens sob ele. Uma remoção que não indique nenhum dos dois é ignorada e o registo avisa.

`fuel_conversions` é uma lista de regras para a ranhura de combustível: quando uma fornalha termina de cozer um `smelted` com `fuel` nessa ranhura, todo o conteúdo da ranhura é substituído por um item `leaves`, tal como uma esponja molhada com um balde vazio deixa um balde de água. Vence a regra posterior.

| Chave     | Obrigatório | Valor                         | Predefinição | O que faz                                           |
| --------- | ----------- | ----------------------------- | ------------ | --------------------------------------------------- |
| `smelted` | sim         | nome de item, nome `#` ou `*` | nenhum       | O que tem de ser cozido                             |
| `fuel`    | sim         | nome de item, nome `#` ou `*` | nenhum       | O que tem de estar na ranhura de combustível        |
| `leaves`  | sim         | nome de item                  | nenhum       | O que a ranhura de combustível fica a conter depois |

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

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Apaga receitas de fabrico, e outros tipos de receita, como os descritos por `types` e pelas chaves abaixo. Uma receita sai quando um seletor lhe corresponde, ou, com `match` a `all`, quando lhe correspondem todas as chaves que o ficheiro lista.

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

`outputNbt` escolhe uma receita pelo NBT do seu resultado, e `grid` pela disposição em que é fabricada. Este ficheiro remove a receita de tocha com forma:

```json
{
  "grid": { "pattern": ["C", "S"], "key": { "C": "minecraft:coal", "S": "#stickWood" } }
}
```

Este remove as receitas cujo resultado tem a tag:

```json
{
  "outputNbt": "{display:{Name:\"Old Blade\"}}"
}
```

| Chave             | Obrigatório | Valor                  | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------------- | ----------- | ---------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | não         | lista de textos        | nenhum       | Ids de mods, namespaces de packs ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                                                                                                                         |
| `includeScripted` | não         | booleano               | `false`      | `true`: este ficheiro também remove as receitas poupadas indicadas abaixo; `false`: ficam                                                                                                                                                                                                                                                                                                                                                                                                           |
| `names`           | não         | lista                  | nenhum       | Nomes de receitas a remover. Um `*` no fim corresponde a todos os nomes que começam por esse texto                                                                                                                                                                                                                                                                                                                                                                                                  |
| `namespaces`      | não         | lista                  | nenhum       | Todas as receitas destes namespaces                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `outputs`         | não         | lista de nomes de item | nenhum       | Todas as receitas que fabricam um destes itens. Um nome que começa por `#` é um nome de dicionário de minérios e corresponde a toda a receita cujo resultado nele está                                                                                                                                                                                                                                                                                                                              |
| `inputs`          | não         | lista de nomes de item | nenhum       | Todas as receitas com um ingrediente em que encaixe um destes itens. Um nome que começa por `#` é um nome de dicionário de minérios                                                                                                                                                                                                                                                                                                                                                                 |
| `regex`           | não         | lista de texto         | nenhum       | Uma expressão regular Java que corresponde a qualquer parte do nome da receita (encontrada, não uma correspondência inteira; ancore-a com `^` e `$`), como `minecraft:oak_.*`                                                                                                                                                                                                                                                                                                                       |
| `types`           | não         | lista                  | nenhum       | No 1.12.2 nomeia tipos de receita: `minecraft:crafting` (com forma e sem forma), `minecraft:smelting`, `minecraft:brewing` (receitas de preparação do Forge e as misturas vanilla), `minecraft:anvil` (trabalho de bigorna do pacote), um id de ponte como `ie:crusher`, ou um padrão como `ie:*`. `*` e `minecraft:*` nunca chegam a cozedura, preparação ou bigorna, por isso nomeie-as. Com `match` a `any`, seleciona tipos inteiros; com `all`, restringe as outras chaves aos tipos indicados |
| `paths`           | não         | lista                  | nenhum       | Não disponível no 1.12.2, que lê os ingredientes do objeto da receita. O registo indica-o uma vez por ficheiro e a chave é ignorada                                                                                                                                                                                                                                                                                                                                                                 |
| `groups`          | não         | lista de texto         | nenhum       | Todas as receitas cujo texto `group` seja um destes                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `match`           | não         | `any` ou `all`         | `any`        | `any`: a receita é selecionada quando qualquer chave indicada lhe corresponde. `all`: só quando lhe correspondem todas as chaves indicadas; dentro de uma chave basta qualquer um dos seus valores. Qualquer outro valor regista uma linha e não seleciona nada. Cada ficheiro mantém o seu `match`                                                                                                                                                                                                 |
| `outputNbt`       | não         | texto SNBT             | nenhum       | Receitas cujo resultado tem este NBT. Correspondência parcial, por isso o resultado pode ter mais. Funciona sozinho; com outras chaves ao lado, todas têm de se verificar                                                                                                                                                                                                                                                                                                                           |
| `grid`            | não         | objeto ou lista        | nenhum       | Receitas fabricadas deste modo. Um objeto com `pattern` e `key` é uma disposição com forma do mesmo tamanho, aceitando-se também a forma espelhada, sendo um espaço uma ranhura vazia. Uma lista é uma disposição sem forma com a mesma contagem. Cada célula é `mod:item`, `mod:item:meta` ou `#ore` e tem de ser igual ao que a ranhura aceita. Nunca corresponde a entradas de fornalha, preparação, bigorna ou ponte. Funciona sozinho; com outras chaves ao lado, todas têm de se verificar    |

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
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle", "slot": 2 },
    { "ingredient": "minecraft:shears", "mode": "damage", "damage": 2 }
  ]
}
```

| Chave       | Obrigatório                                                                                             | Valor                | Predefinição | O que faz                                                                                                                                                                                                                                                                        |
| ----------- | ------------------------------------------------------------------------------------------------------- | -------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | não                                                                                                     | lista de ids de mods | nenhum       | O ficheiro só é lido quando todos estes mods estão carregados                                                                                                                                                                                                                    |
| `swaps`     | sim, a menos que o ficheiro tenha `remainder`, `transfer`, `template`, `edit`, `script` ou `scriptFile` | lista                | nenhum       | As trocas, aplicadas por ordem                                                                                                                                                                                                                                                   |
| `transfer`  | não                                                                                                     | objeto               | nenhum       | Um ficheiro com `transfer` e um objeto `recipes`, e sem `swaps`, faz com que as receitas de fabrico indicadas levem dados da grelha para o resultado, como descrito em Transferência abaixo                                                                                      |
| `remainder` | não                                                                                                     | lista                | nenhum       | Um ficheiro com `remainder` e um objeto `recipes`, e sem `swaps`, define o que as receitas de fabrico indicadas deixam na grelha, em vez do que deixavam antes; as entradas são descritas abaixo. `recipes` aceita os seletores de [Remoções de receitas](#remoções-de-receitas) |

Entradas em `remainder`:

| Chave        | Obrigatório     | Valor                                           | Predefinição      | O que faz                                                                                                                                  |
| ------------ | --------------- | ----------------------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `ingredient` | sim             | nome de item ou nome `#`                        | nenhum            | O ingrediente consumido a que a entrada se aplica                                                                                          |
| `returns`    | no modo `fixed` | nome de item, `"self"`, `"none"` ou objeto      | nenhum            | O que deixa. `"self"` é o mesmo que `reuse` e `"none"` o mesmo que `none`; ambos, e a forma de objeto, só contam no modo `fixed`           |
| `slot`       | não             | int                                             | todas as ranhuras | O índice da ranhura da grelha a partir de 0, como em Regras de fabrico                                                                     |
| `mode`       | não             | `fixed`, `reuse`, `damage`, `none` ou `destroy` | `fixed`           | `fixed` deixa `returns`; `reuse` deixa o próprio ingrediente; `damage` deixa-o danificado; `none` e `destroy` deixam ambos a ranhura vazia |
| `amount`     | não             | int                                             | `1`               | Quantos são devolvidos, nos modos `fixed`, `reuse` e `damage`. No modo `fixed` sem ele, vale a contagem escrita em `returns`               |
| `damage`     | não             | int                                             | `1`               | Dano acrescentado no modo `damage`. Um item que passe o máximo parte-se, e um sem durabilidade fica igual                                  |
| `nbt`        | não             | texto SNBT                                      | nenhum            | Fundido no que é devolvido                                                                                                                 |

Entradas em `swaps`:

| Chave      | Obrigatório | Valor        | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                        |
| ---------- | ----------- | ------------ | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | sim         | objeto       | nenhum       | O que é substituído: `names` (com um valor de metadados como terceira parte, `:*` para todos, ou um `*` no fim), `namespaces` e `oreDict`, as chaves de [Blocos e itens desativados](#blocos-e-itens-desativados)                                                                                                                |
| `to`       | sim         | nome de item | nenhum       | O que ocupa o lugar, com um valor de metadados opcional, como `thermalfoundation:material:128`. Um curinga ou item desconhecido salta a entrada e o registo indica-o                                                                                                                                                             |
| `output`   | não         | booleano     | `false`      | `true`: substitui também `from` quando é o que uma receita produz. A quantidade mantém-se. `false`: os resultados ficam como estão                                                                                                                                                                                               |
| `recipes`  | não         | objeto       | cada receita | Limita a troca às receitas de fabrico que o seletor escolhe, com as mesmas chaves e o mesmo `match` de [Remoções de receitas](#remoções-de-receitas). Uma entrada com `recipes` deixa as receitas de fornalha em paz, já que não têm nome. A preparação e o trabalho de bigorna só são trocados quando `recipes.types` os nomeia |
| `types`    | não         | lista        | nenhum       | Não é lido diretamente numa entrada de troca no 1.12.2; nomeie os tipos em `recipes.types`. A entrada continua a funcionar para receitas de fabrico e de fornalha, e o log diz `A swap in <file> has types, which 1.12.2 does not read, ignoring it`                                                                             |
| `except`   | não         | objeto       | nenhum       | Deixa de fora as receitas que seleciona: as chaves de `recipes` e ainda `outputs`, os nomes de itens ou nomes com `#` do que uma receita faz                                                                                                                                                                                     |
| `to` + NBT | não         | texto        | nenhum       | `to` pode levar NBT a seguir ao nome, como `mod:sword{Tier:2}`. Um espaço trocado aceita então apenas itens com esse NBT, e um resultado trocado leva-o. O 1.12.2 não mexe nas entradas de fornalha com ele. No 1.21.1 e no 26.x cada componente tem de ser exatamente igual                                                     |
| `paths`    | não         | lista        | nenhum       | Não é lido no 1.12.2. A entrada continua a funcionar para receitas de fabrico e de fornalha, e o log diz `A swap in <file> has paths, which 1.12.2 does not read, ignoring it`                                                                                                                                                   |

Um slot que aceita só itens `from` passa a `to`. Um slot que aceita também outros itens mantém-nos e aceita `to` também, mas perde a ligação ao dicionário de minérios, por isso um item acrescentado mais tarde a esse nome não é apanhado ali. Um item escondido nas abas criativas também sai desse slot.

No 1.12.2, um `to` que começa por `#` é um nome do dicionário de minérios, por isso um espaço trocado aceita qualquer item sob esse nome. Não altera entradas de fornalha, e `output` é registado no log e ignorado com elas. Também não consegue substituir um resultado de poção, nem um reagente de poção que não seja um item.

A preparação e o trabalho de bigorna só são tocados quando `recipes.types` nomeia `minecraft:brewing` ou `minecraft:anvil`, e `output` troca então também os seus resultados. As misturas de poções ficam como estão.

Um `to` que o próprio `from` também inclui é mantido: os outros itens de `from` são trocados, e um slot que só contém `to` fica como está. Um ingrediente de cozedura não é trocado quando `to` já cozinha noutra coisa, e o registo nomeia essa receita.

As trocas correm quando o carregamento termina, depois de a remoção e o bloqueio de receitas terem escolhido as suas receitas, por isso ainda julgam uma receita pelo que fazia antes da troca. [Blocos e itens desativados](#blocos-e-itens-desativados) e os [bloqueios de receitas](#bloqueios-de-receitas) veem a receita já trocada.

São reescritas as receitas de fabrico com forma e sem forma, do vanilla e do Forge, além da fornalha, das máquinas com ponte, e da preparação e da bigorna quando nomeadas. Uma receita de outro mod, de tipo próprio, que cite um item trocado fica como está, e o log indica o seu tipo uma vez, com uma receita de exemplo. O log resume depois: `Replaced N ingredient(s) and N result(s) in N crafting and N furnace recipe(s)`, e `Left N recipe(s) of N type(s) alone` quando alguma ficou.

As trocas também reescrevem as receitas de máquina de uma ponte ([Receitas de máquinas](#receitas-de-máquinas)). Uma troca com âmbito, isto é, com `recipes`, só chega a uma ponte quando o seu `recipes.types` indica o id dessa ponte, e uma troca sem âmbito chega a todas as pontes. Os nomes de minério ficam como estão e são registados: uma entrada que nomeia um deles é saltada, e o registo diz `Left <n> entry(ies) of bridge <id> alone, they name a replaced item where RDPL cannot rewrite it`. Fluidos e gases nunca são reescritos e não são registados. O resumo conta o que foi alterado como `Replaced <n> item(s) in <n> entry(ies) of bridge <id>`.

Uma reescrita de receitas pode também alterar as entradas de máquina de uma ponte, apenas com `edit`. Cada `path` é um membro da entrada de máquina; um número, texto ou booleano existente pode ser definido ou substituído por outro do mesmo tipo, nada é acrescentado, e `multiply` também escala as contagens das pilhas. Um `template` ou `script` apontado a uma ponte regista um erro e é ignorado.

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

| Chave      | Obrigatório | Valor            | Predefinição | O que faz                                                                                                                                                                                                                                       |
| ---------- | ----------- | ---------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bridge`   | sim         | id da ponte      | nenhum       | O id da ponte de receitas, como `ie:crusher`. Um ficheiro sem um é registado e ignorado                                                                                                                                                         |
| `add`      | não         | lista de objetos | nenhum       | Uma receita por objeto. Cada chave é o nome de um argumento da chamada `add` da ponte, como `output`, `input` e `energy` para `ie:crusher`. Um argumento opcional pode ficar de fora                                                            |
| `remove`   | não         | lista de objetos | nenhum       | Entradas retiradas da lista da máquina. Cada objeto nomeia `input`, `output`, ou ambos, com `shape` (`shaped` ou `shapeless`) e `exact` ao lado, ou é `{ "all": true }`, que esvazia a lista. Um objeto sem nenhum destes é registado e saltado |
| `requires` | não         | lista de textos  | nenhum       | Ids de mods, namespaces de packs ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                     |

Uma `remove` não precisa de nenhum método do mod: as entradas que correspondem são retiradas da lista. `{ "all": true }` esvazia a lista inteira antes das outras remoções do ficheiro e antes de qualquer `add`, por isso um ficheiro pode limpar uma máquina e acrescentar só as suas receitas. Um recarregamento repõe todas as entradas removidas. `{ "all": true }` esvazia também uma ponte que usa um adaptador, como a tabela de máquina do Thermal Expansion. Um ficheiro que nomeia uma ponte cujo mod falta é saltado com uma linha de informação.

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

Uma entrada `remove` pode nomear vários textos para `input` ou `output`, e `exact` torna a correspondência completa. Este exemplo tira só as receitas da botica cujos ingredientes são exatamente essas duas pétalas:

```json
{
  "bridge": "botania:apothecary",
  "remove": [
    { "input": ["#petalYellow", "#petalBrown"], "exact": true }
  ]
}
```

Em `input` e `output`, aceita-se um texto ou uma lista de textos, e cada texto de uma lista tem de corresponder à receita. Com `exact: true` ao lado, cada seletor tem de acertar numa ranhura e cada ranhura da receita tem de ser acertada por um seletor. `shape` limita a correspondência a receitas dessa forma. Um gás corresponde como `#gas:<name>` ou pelo nome simples, um fluido pelo nome simples, e uma classe de entidade pelo id de registo da entidade, como `minecraft:zombie`. Os tokens de papel `#<role>:<id>[:meta]`, como `#catalyst:`, `#additive:` ou `#no_additive`, e os tokens de nome `#<name>` correspondem onde uma ponte os expõe; a secção de cada mod nomeia os seus tokens. `exact` falha numa ponte cujas entradas expõem tokens de nome ou de papel, já que um token ocupa uma ranhura que nenhum seletor de item acerta, por isso usa aí a forma de lista.

Algumas pontes do Immersive Engineering aceitam argumentos extra ou respondem a um `remove` de uma forma que vale a pena explicar. Este ficheiro acrescenta uma receita de forno de arco do tipo Alloying, uma receita de prensa de metal que precisa de 2 itens de entrada, e um mineral da escavadora que só funciona no Overworld e no Nether:

```json
{
  "bridge": "ie:arc_furnace",
  "add": [
    { "output": "minecraft:iron_ingot", "input": "minecraft:iron_ore", "time": 200, "energy": 512, "additives": [], "specialRecipeType": "Alloying" }
  ]
}
```

```json
{
  "bridge": "ie:metal_press",
  "remove": [{ "input": "immersiveengineering:mold:4" }],
  "add": [
    { "output": "minecraft:stick 0*4", "input": "minecraft:planks", "mold": "immersiveengineering:mold:2", "energy": 2400, "inputSize": 2 }
  ]
}
```

```json
{
  "bridge": "ie:excavator",
  "add": [
    { "name": "mypack_gold", "weight": 20, "failChance": 0.1, "ores": ["oreGold"], "chances": [1.0], "whitelist": [0, -1] }
  ]
}
```

`specialRecipeType` é o texto que o manual e os scripts do Immersive Engineering usam para o separador do forno de arco: `Alloying`, `Ores` ou `Recycling`. `inputSize` é o número de itens que a prensa tira da entrada. Em `ie:excavator`, `whitelist` lista os ids das dimensões onde o mineral pode gerar, e `blacklist` as que não pode; sem nenhum dos dois, aplica-se a lista negra predefinida do mod. Um `remove` em `ie:metal_press` que nomeia um item de molde tira todas as receitas feitas com esse molde, e um `remove` em `ie:blueprint` cujo `input` é um nome de categoria, como `components`, tira todas as receitas desse blueprint. Os combustíveis do gerador a diesel, os da broca e as fontes termoelétricas são pontes separadas:

```json
{
  "bridge": "ie:diesel_fuel",
  "remove": [{ "input": "biodiesel" }],
  "add": [{ "fuel": "lava", "burnTime": 100 }]
}
```

```json
{
  "bridge": "ie:thermoelectric",
  "add": [{ "source": "blockGold", "kelvin": 900 }]
}
```

`ie:diesel_fuel` leva o nome do fluido e o tempo de combustão para 1000 mB, `ie:drill_fuel` só `fuel`, `ie:thermoelectric` um nome de dicionário de minério e uma temperatura em Kelvin, e `ie:thermoelectric_item` escreve a fonte como um objeto, como `{ "item": "minecraft:magma" }`. Um `remove` nomeia o fluido, o nome do minério ou o item da mesma forma.

O Immersive Petroleum e o Immersive Technology têm algumas pontes a mais que são só um fluido e um ou dois números. Este ficheiro acrescenta um reservatório que só se forma no Nether e fora dos biomas frios, um combustível de gerador portátil, um lubrificante, um combustível de barco a motor, e um fluido que os tubos do Immersive Technology tratam como pressurizado por natureza:

```json
{
  "bridge": "immersivepetroleum:reservoir",
  "add": [
    { "name": "mypack_lava", "fluid": "lava", "minSize": 1000, "maxSize": 5000, "replenishRate": 100, "weight": 20, "dimensionWhitelist": [-1], "biomeBlacklist": ["cold"] }
  ]
}
```

```json
{
  "bridge": "immersivepetroleum:portable_generator_fuel",
  "add": [{ "fuel": "lava", "fluxPerTick": 150, "mbPerTick": 2 }]
}
```

```json
{
  "bridge": "immersivetech:pressurized_fluid",
  "remove": [{ "input": "fluegas" }],
  "add": [{ "fluid": "lava" }]
}
```

Em `immersivepetroleum:reservoir`, `dimensionWhitelist` e `dimensionBlacklist` são listas de ids de dimensão, e `biomeWhitelist` e `biomeBlacklist` listas de nomes de tipo de bioma, como `cold` ou `hot`; uma lista de permissões ganha à lista negra do seu tipo, e sem nenhuma delas o reservatório forma-se em todo o lado. `immersivepetroleum:portable_generator_fuel` leva o fluido, o fluxo produzido por tick e os mB usados por tick, `immersivepetroleum:motorboat_fuel` o fluido (`fuel`) e `mbPerTick`, e `immersivepetroleum:lubricant` o fluido (`lubricant`) e a sua `amount`, o número que o Immersive Petroleum guarda para ele. `immersivetech:pressurized_fluid` leva só `fluid`. Um `remove` nestes quatro nomeia o fluido em `input`; num combustível de gerador portátil tira o combustível da lista de combustíveis válidos.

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

Uma ponte com `inherit` pode criar uma receita correspondente noutra máquina depois de uma receita do pacote ser adicionada, tal como o próprio mod faz quando a sua receita é adicionada com herança. A ponte de bigorna Pyrotech incluída tem esta chave:

```json
{
  "inherit": [
    {
      "when": "inherit",
      "into": "pyrotech:anvil",
      "from": "add",
      "transform": {
        "class": "com.codetaylor.mc.pyrotech.modules.tech.basic.init.recipe.AnvilIroncladRecipesAdd",
        "field": "INHERIT_TRANSFORMER"
      },
      "prefix": "granite_anvil",
      "if": { "tier": ["granite"] }
    }
  ]
}
```

| Chave          | Obrigatório   | Valor                      | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| -------------- | ------------- | -------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`           | sim           | texto `mod:name`           | nenhum       | O id que os ficheiros `machine_recipes` nomeiam. Dois packs não podem definir o mesmo id; um ficheiro de pack com o id de uma ponte enviada com o RDPL substitui a enviada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `requires`     | não           | lista de textos            | nenhum       | Ids de mods, namespaces de packs ou opções `config:` que têm de estar presentes. A ponte é saltada se não estiverem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `class`        | sim           | nome de classe             | nenhum       | A classe que tem o campo da lista e a chamada de acrescentar, pelo nome completo. Uma classe em falta, ou que não pode ser usada deste lado, é registada e a ponte é saltada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `add`          | não           | objeto                     | nenhum       | A chamada que acrescenta uma receita. Tem `method` (um método de `class`) ou `new` (um construtor), exatamente um, mais `args`, a lista de argumentos, e `then`, chamadas feitas sobre o objeto que a chamada devolve. Cada chamada de `then` tem um `method` e os seus próprios `args`, ou um `set` que nomeia um campo público desse objeto e leva exatamente um argumento, escrito no campo. Uma chamada de `then` cujos argumentos opcionais ficam todos de fora é saltada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `list`         | sim           | objeto                     | nenhum       | Onde estão as receitas. `field` é um campo estático de `class`. `get` é um método sem argumentos chamado nesse campo quando a lista está mais um passo adiante. `input` e `output` nomeiam os campos de cada entrada que guardam as suas entradas e saídas, como texto ou lista de textos. `key` é `input` ou `field:<name>` e é a chave de um armazenamento de mapa, obrigatória com `new`. `roles` dá tokens de papel, como `{ "<role>": ["<path>", ...] }`: cada caminho lê-se como `input`, e cada valor que alcança torna-se um token de entrada `<role>:<id>`, que um `remove` seleciona como `#<role>:<id>[:meta]`, para que uma ponte JSON possa expor peças que não têm ranhura própria. `by`, `kind` e `sort` são descritos abaixo desta tabela                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `refresh`      | não           | objeto ou lista de objetos | nenhum       | Uma chamada com `method` ou `new` e `args`, feita depois de a ponte mudar a sua lista, ou uma lista destas chamadas feitas por ordem. Uma falha é registada e a chamada seguinte corre na mesma. Uma chamada pode ter também `each`, descrita abaixo desta tabela                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `refresh_with` | não           | objeto                     | nenhum       | Valores para os argumentos da chamada `refresh`, com os nomes de uma entrada de `machine_recipes`. Precisa de `refresh`; sem ela a chave é registada e ignorada. `{ "refresh": { "method": "recalculateChances", "args": ["mute:boolean"] }, "refresh_with": { "mute": false } }` é a forma de uma ponte dar um booleano à sua chamada de refresh                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `adapter`      | não           | texto                      | nenhum       | Um adaptador incorporado pelo nome, usado em vez de `class`, `add`, `list` e `refresh`. Os adaptadores são `enderio_xml` (ver Máquinas do Ender IO abaixo), `thermalexpansion_native` (máquinas do Thermal Expansion), `chisel_native`, `draconicevolution_native` e `industrialforegoing_native` (as três secções depois do Thermal Expansion), e `appliedenergistics2_native` (máquinas do Applied Energistics 2), `ic2classic_native` (máquinas do IndustrialCraft 2 Classic) `extrautils2_native` (máquinas do Extra Utilities 2), `botania_native` (máquinas do Botania), `astralsorcery_native` (máquinas do Astral Sorcery), `armorplus_native` (bancadas do ArmorPlus), `avaritia_native` (Mesa de Criação Extrema do Avaritia), `extendedcrafting_native` (mesa do Extended Crafting e Ender Crafter), `betterwithmods_native` (bigorna do Better With Mods), `pyrotech_native` (configurações do Pyrotech), `quarryplus_native` (Quarry Plus), `advancedmortars_native` (Advanced Mortars), `advancedrocketry_native` (Advanced Rocketry) e `alchemistry_native` (eletrolisador do Alchemistry); um nome desconhecido, ou cujo mod não esteja carregado, é registado e a ponte é saltada |
| `machine`      | com `adapter` | texto                      | nenhum       | A máquina que o adaptador alimenta. Para `enderio_xml` é `alloying`, `sagmilling`, `enchanting`, `slicing`, `fermenting`, `grinding`, `soulbinding`, `tanking`, `fuel` ou `coolant`; os outros adaptadores indicam as suas na própria secção                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

`inherit` é mais uma chave de ponte: uma lista de passos. Não serve para pontes de adaptador.

| Chave       | Obrigatório              | Valor                        | Predefinição | O que faz                                                                                                                                                    |
| ----------- | ------------------------ | ---------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `when`      | sim                      | nome de membro               | nenhum       | Um membro `true` ou `false` da entrada de receita do pacote. Quando é `false` ou falta, o passo é saltado                                                    |
| `into`      | sim                      | id de ponte                  | nenhum       | A ponte que recebe a cópia                                                                                                                                   |
| `from`      | não                      | `add` ou `previous`          | `add`        | De onde o passo parte: a receita acabada de adicionar, ou o que o último passo executado fez                                                                 |
| `transform` | um destes ou `native`    | objeto com `class` e `field` | nenhum       | Um `Function` estático no código do mod que recebe a receita de origem e devolve a nova                                                                      |
| `prefix`    | com `transform`          | texto                        | nenhum       | A cópia é registada como `<namespace>:<prefix>/<path>` da origem, por isso a origem precisa de um nome de registo                                            |
| `native`    | um destes ou `transform` | nome                         | nenhum       | Um passo incorporado no RDPL, sem `prefix`. Serve as pontes que o RDPL traz; um pacote normalmente usa `transform`                                           |
| `if`        | não                      | objeto                       | nenhum       | Mais membros da entrada, cada um com um valor ou uma lista de valores permitidos, sem distinguir maiúsculas. Todos têm de corresponder, ou o passo é saltado |

Quando a máquina para onde um passo vai não está carregada, ou um passo não produz nada, os passos seguintes não correm.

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

Cada entrada de `args` é `name:kind`, como `output:stack`. Um `?` depois do tipo, como em `energy:int?`, marca um argumento opcional; fica de fora quando a entrada de `machine_recipes` não o nomeia. Um `?=<literal>` depois do tipo, como em `chance:int?=0`, dá o valor a usar quando a entrada não o nomeia. Um valor predefinido de lista é um array JSON, como em `output:list:stack?=[]`. Um valor predefinido de mapa segue o tipo do valor depois de um `=`, como em `products:map:stack:float=1.0`, e aplica-se a uma chave cujo valor é `null` ou fica de fora. Um intervalo vai no fim, depois de qualquer predefinição, como em `chance:int?=0@0..100`; é inclusivo, qualquer extremo pode ficar de fora (`int@1..`), e só é verificado em argumentos `int`, `long` e `float`. Um valor fora dele é registado como `<name> is X, which is outside the range a..b, skipping it`, e essa entrada é saltada. Um argumento opcional escrito como `null` numa entrada de `machine_recipes` passa `null` à chamada, para um mod que não aceita valor nenhum ali; um argumento de lista não aceita `null`. Quando os construtores de um mod só aceitam a forma curta ou a completa, os argumentos opcionais são dados todos juntos ou nenhum: `chops` e `quantities` de `pyrotech:chopping_block` são ambos nomeados ou ambos omitidos.

```json
{
  "add": { "method": "addRecipe", "args": ["output:list:stack?=[]", "products:map:stack:float=1.0", "chance:int?=0@0..100", "energy:int@1.."] }
}
```

| Tipo               | Aceita                                                                                                                                                                                                                                                                                                                                                                                                             | Exemplo                                                                                                      |
| ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------ |
| `stack`            | Um nome de item, com metadados e quantidade opcionais depois de um espaço: `4*2` são metadados 4 e quantidade 2. Um nome de dicionário de minérios escrito `#ore`, que se expande como descrito abaixo da tabela. Chavetas depois da quantidade guardam SNBT que a pilha mantém, como em `minecraft:stick 0*1 {Unbreakable:1b}`. O texto `empty` dá uma pilha vazia                                                | `minecraft:dye 4*2`                                                                                          |
| `ingredient`       | Um item como em `stack`, um nome de dicionário de minérios, ou vários itens separados por `\|`, que encaixam como um só ingrediente. Onde o construtor recebe o Ingredient do Minecraft, um nome de minério faz um ingrediente de minério e itens unidos com `\|` fazem um que aceita qualquer um deles                                                                                                            | `#ingotIron` ou `minecraft:coal\|minecraft:charcoal`                                                         |
| `fluid`            | Um nome de fluido, com uma quantidade opcional em milibalde depois de um espaço. A quantidade é 1000 quando fica de fora                                                                                                                                                                                                                                                                                           | `water 250`                                                                                                  |
| `int`              | Um número inteiro. Também preenche um parâmetro de byte ou de short, e um valor fora desse intervalo é um erro                                                                                                                                                                                                                                                                                                     | `6400`                                                                                                       |
| `long`             | Um número inteiro até ao intervalo de um long. Também preenche um parâmetro int, que é verificado quanto ao intervalo. Um valor que não seja um long é registado e a entrada é saltada                                                                                                                                                                                                                             | `9000000000`                                                                                                 |
| `float`            | Um número, com decimais                                                                                                                                                                                                                                                                                                                                                                                            | `0.5`                                                                                                        |
| `block`            | Um nome de bloco. O argumento é o bloco, não um estado; dê os metadados como um argumento `int` separado                                                                                                                                                                                                                                                                                                           | `minecraft:log`                                                                                              |
| `registry`         | Um nome procurado no registo do Forge que contém a classe, escrito `registry:<class>`; a classe é o tipo de entrada do registo. Um nome desconhecido é registado e a entrada é ignorada. A receita tem de ser acrescentada antes, por isso uma ponte que nomeie entradas de outra ponte tem de ordenar-se depois dela                                                                                              | `"name:registry:<class>"`                                                                                    |
| `crafting`         | Uma receita de criação vanilla para uma grelha 3 x 3, escrita como objeto no formato de tabela partilhado: `pattern` e `key` para uma receita com forma, ou `ingredients` para uma sem forma, mais `output` (`mod:item meta*count`). O argumento é a receita, para um parâmetro que recebe `IRecipe`                                                                                                               | `{ "pattern": ["XX", "XX"], "key": { "X": "minecraft:cobblestone" }, "output": "minecraft:stonebrick 0*4" }` |
| `string`           | Um texto. Um parâmetro que recebe um ResourceLocation recebe o texto lido como um                                                                                                                                                                                                                                                                                                                                  | `"metal"`                                                                                                    |
| `boolean`          | `true` ou `false`                                                                                                                                                                                                                                                                                                                                                                                                  | `true`                                                                                                       |
| `enum`             | O nome de uma constante do tipo enum do parâmetro, em qualquer maiúscula ou minúscula                                                                                                                                                                                                                                                                                                                              | `"HIGH"`                                                                                                     |
| `list`             | Uma lista JSON cujas entradas têm o tipo depois dos dois pontos, escrito `list:<kind>`. Um valor predefinido é um array JSON, como em `?=[]`                                                                                                                                                                                                                                                                       | `"additives:list:ingredient"`                                                                                |
| `lookup`           | Um texto passado a um método estático público, escrito `lookup:<class>.<method>`, que recebe um texto. O objeto que devolve é o argumento. Um resultado `null` é registado e a entrada é saltada                                                                                                                                                                                                                   | `"gas:lookup:<class>.<method>"`                                                                              |
| `field:<Class>`    | O nome de um campo estático público da classe, escrito `field:<fully.qualified.Class>`. O valor do campo é o argumento e tem de caber no parâmetro. Um valor predefinido é um nome entre aspas. Um nome sem esse campo é registado e a entrada é saltada                                                                                                                                                           | `"lensDefaultConversion"`                                                                                    |
| `pattern`          | Uma grelha com forma para um parâmetro que recebe `Object[]` na forma vanilla de receita com forma. Um objeto com `rows`, uma lista de textos, uma por linha da grelha, e `key`, um objeto que associa cada símbolo de um caráter usado nas linhas a um `ingredient` (um item ou um nome de dicionário de minérios). Um espaço numa linha não precisa de chave e é um espaço vazio                                 | `{ "rows": ["II", "I "], "key": { "I": "minecraft:iron_ingot" } }`                                           |
| `map`              | Um objeto JSON ou uma lista de pares, escrito `map:<key kind>:<value kind>`. O tipo da chave é um tipo simples, como `stack`; o tipo do valor é qualquer tipo, por isso `map:stack:float` associa itens a números. Como objeto, as chaves são os textos das chaves; como lista de pares, cada entrada é `[key, value]`. Um valor predefinido segue o tipo do valor depois de um `=`, como em `map:stack:float=1.0` | `"products:map:stack:float"` com `{ "minecraft:string": 0.5 }` ou `[["minecraft:string", 0.5]]`              |
| `entity`           | Um id de entidade, que se torna a classe da entidade. Um id desconhecido é registado e a entrada é saltada. O parâmetro tem de aceitar uma classe                                                                                                                                                                                                                                                                  | `minecraft:zombie`                                                                                           |
| `entity_predicate` | Um id de entidade, que a receita toma como um teste que aceita esse tipo de entidade. Um id desconhecido é registado e a entrada é saltada                                                                                                                                                                                                                                                                         | `minecraft:zombie`                                                                                           |
| `predicate`        | Um texto de ingrediente, como o aceita `ingredient`, construído como um predicado sobre pilhas de itens que aceita qualquer item que o ingrediente aceite                                                                                                                                                                                                                                                          | `minecraft:nether_star`                                                                                      |
| `object`           | Escrito como objeto, não como texto: `name`, `kind` com o valor `object`, `class` e `args`. O argumento é construído pelo construtor de `class` a partir dos seus próprios `args`, e `optional` pode ser definido                                                                                                                                                                                                  | `{ "name": "left", "kind": "object", "class": "<class>", "args": [] }`                                       |
| `objects`          | Escrito como objeto, como `object`, com `kind` com o valor `objects`. O valor de `machine_recipes` é uma lista JSON de objetos, e cada um é construído pelo construtor de `class` a partir de `args`. O argumento é uma lista quando a chamada recebe um List, e um array dessa classe quando a chamada recebe varargs; quando as duas servem, é escolhida a List.                                                 | `{ "name": "outputs", "kind": "objects", "class": "<class>", "args": ["name:string", "amount:int"] }`        |

Um nome `#ore` dado como pilha expande-se numa receita por cada item sob esse nome de dicionário, e a pilha mantém o SNBT escrito depois da quantidade. A expansão chega também a uma `list` de pilhas, e às pilhas dentro dos argumentos `object` e `objects` e nas listas destes, com uma receita por combinação.

As pontes Mekanism enviadas usam `lookup` para os argumentos de tipo de gás e de infusão.

```json
{
  "bridge": "mekanism:osmium_compressor",
  "add": [
    { "input": "minecraft:glowstone_dust", "output": "minecraft:glowstone" }
  ]
}
```

Algumas pontes do Mekanism e do Tinkers' Construct aceitam chaves que as outras pontes do mesmo mod não aceitam. As listas completas de chaves estão na [referência](11-reference.md).

| Ponte                                                        | Notas                                                                                                                                                                                                                                                                       |
| ------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mekanism:smelter`                                           | A Fundidora Energizada. `input` e `output` são pilhas; `add` e `remove` funcionam ambas.                                                                                                                                                                                    |
| `mekanism:osmium_compressor`, `mekanism:purification`        | `gas` é opcional. Sem ele, a receita usa o gás predefinido da máquina.                                                                                                                                                                                                      |
| `mekanism:gas_conversion`                                    | Faz com que um nome de item ou de minério conte como um gás. `item` ou `ore`, um deles; `gas`, um nome de gás; `amount`, um número inteiro. Um `remove` tira a entrada do mapa de conversão, mas deixa-a na lista de visualização própria do Mekanism (`gasToIngredients`). |
| `tconstruct:melting`, `tconstruct:melting_ore`               | `temperature` é opcional e é a temperatura bruta do Tinkers. Sem ela, a receita toma a predefinição do Tinkers.                                                                                                                                                             |
| `tconstruct:entity_melting`, `tconstruct:entity_melting_key` | Ambas acrescentam a mesma receita. Um `remove` em `entity_melting` corresponde pelo `fluid`; um `remove` em `entity_melting_key` corresponde pelo id da `entity`.                                                                                                           |
| `tconstruct:casting_table`, `tconstruct:casting_basin`       | Uma entrada `remove` corresponde pelo `cast`.                                                                                                                                                                                                                               |

### Máquinas do Ender IO

O Ender IO lê as suas receitas de XML, por isso as suas pontes enviadas usam o adaptador `enderio_xml` em vez de `class`, `add` e `list`. O RDPL escreve cada entrada de `add` como XML de receita do Ender IO e entrega-a ao carregador do próprio Ender IO, e tira uma entrada `remove` da lista em funcionamento da máquina.

```json
{
  "bridge": "enderio:alloysmelter",
  "remove": [
    { "output": "enderio:item_alloy_ingot 3" }
  ],
  "add": [
    { "input": ["minecraft:iron_ingot", "#dustRedstone"], "output": "mypack:red_iron", "energy": 3000, "exp": 0.2, "level": "advanced" }
  ]
}
```

| Ponte                      | Máquina           | Chaves da entrada                                                                                                                                                                                                                                                                                                                                      |
| -------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `enderio:alloysmelter`     | Alloy Smelter     | `input`, de um a três itens; `output`, um item; `energy`, opcional, predefinição 5000 (um valor abaixo de 1 usa 5000); `exp`, opcional, predefinição 0, passa a 0 quando abaixo de 0 e mantém-se quando acima de 1; `level`, opcional, `any`, `simple`, `normal` ou `advanced`, o nível do Alloy Smelter que pode correr a receita, predefinição `any` |
| `enderio:sagmill`          | SAG Mill          | `input`, um item; `output`, de um a quatro itens; `energy`, opcional, predefinição 5000 (um valor abaixo de 1 usa 5000); `chance`, um número de 0 a 1, ou uma lista deles, um por saída pela ordem, predefinição 1; `bonus`, `none`, `multiply_output` ou `chance_only`, predefinição `none`; `level`, opcional, `simple`, `normal` ou `advanced`      |
| `enderio:sagmill_grinding` | SAG Mill (moagem) | `input`, um item sem quantidade; `duration`, número inteiro acima de 0; `chance`, `power` e `grinding`, multiplicadores acima de 0, cada um opcional com predefinição 1; valores acima de 5 são limitados a 5                                                                                                                                          |
| `enderio:enchanter`        | Enchanter         | `input`, um item, cuja contagem é a quantidade por nível; `enchantment`, um id de encantamento; `cost` acima de 0, predefinição 1, o multiplicador de custo                                                                                                                                                                                            |
| `enderio:slicensplice`     | Slice'n'Splice    | `input`, de um a seis itens; `output`, um item; `energy`, opcional, predefinição 5000 (um valor abaixo de 1 usa 5000); `xp`, opcional, a experiência que a saída dá, predefinição 0 (um valor abaixo de 0 usa 0)                                                                                                                                       |
| `enderio:soulbinder`       | Soul Binder       | `input`, um item; `output`, um item; `entity`, um id de entidade ou uma lista deles, as almas que a receita aceita (um id desconhecido salta a entrada); `energy`, opcional, predefinição 5000; `levels`, opcional, de 1 a 100, predefinição 2, os níveis de experiência que a receita custa                                                           |
| `enderio:tank`             | Tank              | `type`, `fill` ou `empty`; `input`, um item; `fluid`, texto como `"water 500"`, quantidade predefinida 1000; `output`, opcional, um item                                                                                                                                                                                                               |
| `enderio:fuel`             | Fuel              | `fluid`, um nome de fluido; `perTick`, número inteiro acima de 0, a quantidade queimada a cada tick; `ticks`, número inteiro acima de 0, durante quanto tempo uma porção arde                                                                                                                                                                          |
| `enderio:coolant`          | Coolant           | `fluid`, um nome de fluido; `amount`, um número acima de 0, o valor de arrefecimento do fluido                                                                                                                                                                                                                                                         |
| `enderio:vat`              | Vat               | `input`, um ou dois itens, um por slot, contagem 1 cada; `inputFluid` e `outputFluid`, texto como `"water 500"`, ambas as quantidades acima de 0; `energy`, opcional, predefinição 5000                                                                                                                                                                |

Um item escreve-se como em `stack`, ou como um nome de dicionário de minérios que começa por `#`. Uma entrada com uma contagem errada, um item ou encantamento desconhecido, ou um nome de minério sem itens é registada e saltada antes de o Ender IO a ver, porque o Ender IO interrompe o jogo perante uma receita que não consegue ler a esta altura. O Enchanter identifica uma receita pela sua entrada, por isso uma receita acrescentada cuja entrada já é usada por uma receita do Ender IO substitui essa receita; um recarregamento repõe-na.

`enderio:sagmill_grinding` recebe um item como `input` sem quantidade, e uma entrada `remove` faz correspondência por `input`.

```json
{
  "bridge": "enderio:soulbinder",
  "remove": [
    { "input": "enderio:item_soul_vial", "output": "enderio:item_soul_vial" }
  ],
  "add": [
    { "input": "minecraft:emerald", "output": "mypack:soul_gem", "entity": ["minecraft:villager", "minecraft:witch"], "energy": 20000, "levels": 4 }
  ]
}
```

A entrada `remove` do Soul Binder corresponde às pilhas de item de `input` e de `output`. A entrada `remove` do Tank corresponde ao item junto com o fluido, que fica em `input` numa receita `fill` e em `output` numa receita `empty`. `enderio:fuel` e `enderio:coolant` removem com `{ "input": "<nome do fluido>" }`. A entrada `remove` do Vat lista em `input` um item por slot e o fluido de entrada, e em `output` apenas o fluido de saída; as receitas de Vat que o Ender IO traz leem o fluido de entrada como 1000 seja qual for o multiplicador do item, por isso indique o fluido sem quantidade.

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

Uma entrada de mob em `thermalexpansion:centrifuge_mobs` nomeia uma entidade, e uma ponte de conjunto como `thermalexpansion:food` aceita só um `input`.

```json
{
  "bridge": "thermalexpansion:centrifuge_mobs",
  "remove": [
    { "input": "minecraft:zombie" }
  ],
  "add": [
    { "entity": "minecraft:cow", "xp": 100, "output": ["minecraft:leather", "minecraft:beef"], "chance": [50, 25] }
  ]
}
```

```json
{
  "bridge": "thermalexpansion:fossil_fuel",
  "add": [
    { "input": "creosote" }
  ]
}
```

| Ponte                                       | Máquina                      | Chaves da entrada                                                                                                                                                                                                                                                                                                        |
| ------------------------------------------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `thermalexpansion:pulverizer`               | Pulverizer                   | `energy`, inteiro, opcional, predefinição 4000; `input`, um item; `output`, um item; `secondary`, um item, opcional, predefinição `empty`; `chance`, inteiro, opcional, predefinição 0                                                                                                                                   |
| `thermalexpansion:sawmill`                  | Sawmill                      | `energy`, inteiro, opcional, predefinição 2000; `input`, um item; `output`, um item; `secondary`, um item, opcional, predefinição `empty`; `chance`, inteiro, opcional, predefinição 0                                                                                                                                   |
| `thermalexpansion:furnace`                  | Redstone Furnace             | `energy`, inteiro, opcional, predefinição 2000; `input`, um item; `output`, um item                                                                                                                                                                                                                                      |
| `thermalexpansion:furnace_pyrolysis`        | Pyrolyzer                    | `energy`, inteiro, opcional, predefinição 2000; `input`, um item; `output`, um item; `creosote`, inteiro, opcional, predefinição 0                                                                                                                                                                                       |
| `thermalexpansion:charger`                  | Charger                      | `energy`, inteiro, opcional, predefinição 8000; `input`, um item; `output`, um item                                                                                                                                                                                                                                      |
| `thermalexpansion:smelter`                  | Induction Smelter            | `energy`, inteiro, opcional, predefinição 4000; `primaryInput`, um item; `secondaryInput`, um item; `primaryOutput`, um item; `secondaryOutput`, um item, opcional, predefinição `empty`; `secondaryChance`, inteiro, opcional, predefinição 0                                                                           |
| `thermalexpansion:insolator`                | Phytogenic Insolator         | `energy`, inteiro, opcional, predefinição 4800; `primary`, um item; `secondary`, um item; `output`, um item; `water`, inteiro, opcional, predefinição 0; `byproduct`, um item, opcional, predefinição `empty`; `chance`, inteiro, opcional, predefinição 0, no mínimo 0; `type`, enum, opcional, predefinição `STANDARD` |
| `thermalexpansion:crucible`                 | Magma Crucible               | `energy`, inteiro, opcional, predefinição 8000; `input`, um item; `output`, um fluido                                                                                                                                                                                                                                    |
| `thermalexpansion:brewer`                   | Alchemical Imbuer            | `energy`, inteiro, opcional, predefinição 4800; `input`, um item; `inputFluid`, um fluido; `outputFluid`, um fluido                                                                                                                                                                                                      |
| `thermalexpansion:compactor_plate`          | Compactor (plate)            | `energy`, inteiro, opcional, predefinição 4000; `input`, um item; `output`, um item; `mode`, enum, opcional, predefinição o modo próprio do ficheiro (PLATE)                                                                                                                                                             |
| `thermalexpansion:compactor_coin`           | Compactor (coin)             | `energy`, inteiro, opcional, predefinição 4000; `input`, um item; `output`, um item; `mode`, enum, opcional, predefinição o modo próprio do ficheiro (COIN)                                                                                                                                                              |
| `thermalexpansion:compactor_gear`           | Compactor (gear)             | `energy`, inteiro, opcional, predefinição 4000; `input`, um item; `output`, um item; `mode`, enum, opcional, predefinição o modo próprio do ficheiro (GEAR)                                                                                                                                                              |
| `thermalexpansion:transposer_fill`          | Fluid Transposer (fill)      | `energy`, inteiro, opcional, predefinição 400; `input`, um item; `output`, um item, opcional, predefinição `empty`; `fluid`, um fluido; `chance`, inteiro, opcional, predefinição 0, de 0 a 100; `reversible`, booleano, opcional, predefinição `false`                                                                  |
| `thermalexpansion:transposer_extract`       | Fluid Transposer (extract)   | `energy`, inteiro, opcional, predefinição 400; `input`, um item; `output`, um item, opcional, predefinição `empty`; `fluid`, um fluido; `chance`, inteiro, opcional, predefinição 0, de 0 a 100; `reversible`, booleano, opcional, predefinição `false`                                                                  |
| `thermalexpansion:centrifuge`               | Centrifuge                   | `energy`, inteiro, opcional, predefinição 2000; `input`, um item; `output`, uma lista de itens; `chance`, uma lista de inteiros de 0 a 100, opcional, predefinição 100 para cada saída; `fluid`, um fluido, opcional                                                                                                     |
| `thermalexpansion:centrifuge_mobs`          | Centrifuge (mobs)            | Com `energy`, inteiro, opcional, predefinição 2000; `input`, um item; `output`, uma lista de itens; `chance`, uma lista de inteiros, obrigatória; `fluid`, um fluido, opcional. Ou, com uma chave `entity`, uma receita de morb como na tabela abaixo                                                                    |
| `thermalexpansion:compactor_all`            | Compactor (all modes)        | `energy`, inteiro, opcional, predefinição 4000; `input`, um item; `output`, um item; `mode`, enum, opcional, predefinição o modo próprio do ficheiro (ALL)                                                                                                                                                               |
| `thermalexpansion:fossil_fuel`              | Fractionating Still (fossil) | `input`, um fluido                                                                                                                                                                                                                                                                                                       |
| `thermalexpansion:bio_fuel`                 | Fractionating Still (bio)    | `input`, um fluido                                                                                                                                                                                                                                                                                                       |
| `thermalexpansion:food`                     | Redstone Furnace (food)      | `input`, um item                                                                                                                                                                                                                                                                                                         |
| `thermalexpansion:fertilizer`               | Phytogenic Insolator (lock)  | `input`, um item                                                                                                                                                                                                                                                                                                         |
| `thermalexpansion:flux`                     | Induction Smelter (lock)     | `input`, um item                                                                                                                                                                                                                                                                                                         |
| `thermalexpansion:arcana`                   | Arcane Ensorcellator (lock)  | `input`, um item                                                                                                                                                                                                                                                                                                         |
| `thermalexpansion:reactant_fluid_elemental` | Reactant Dynamo (fluids)     | `input`, um fluido                                                                                                                                                                                                                                                                                                       |
| `thermalexpansion:refinery`                 | Fractionating Still          | `energy`, inteiro, opcional, predefinição 5000; `input`, um fluido; `output`, um fluido; `item`, um item, opcional, predefinição `empty`; `chance`, inteiro, opcional, predefinição 0                                                                                                                                    |
| `thermalexpansion:refinery_potion`          | Fractionating Still (potion) | `energy`, inteiro, opcional, predefinição 5000; `input`, um fluido; `output`, um fluido; `item`, um item, opcional, predefinição `empty`; `chance`, inteiro, opcional, predefinição 0, de 0 a 100                                                                                                                        |
| `thermalexpansion:enchanter`                | Arcane Ensorcellator         | `energy`, inteiro, opcional, predefinição 4000; `primaryInput`, um item; `secondaryInput`, um item; `output`, um item; `experience`, inteiro, opcional, predefinição 500; `type`, enum, opcional, predefinição `STANDARD`                                                                                                |
| `thermalexpansion:factorizer`               | Pneumatic Servo              | `input`, um item; `output`, um item; `reverse`, booleano, opcional, predefinição `false`                                                                                                                                                                                                                                 |
| `thermalexpansion:factorizer_reverse`       | Pneumatic Servo (reverse)    | `input`, um item; `output`, um item; `reverse`, booleano, opcional, predefinição `true`                                                                                                                                                                                                                                  |
| `thermalexpansion:reactant`                 | Reactant Dynamo              | `reactant`, um item; `fluid`, um fluido; `energy`, inteiro, opcional, predefinição 100000, de 10000 a 200000000                                                                                                                                                                                                          |
| `thermalexpansion:reactant_elemental`       | Reactant Dynamo (elemental)  | `reactant`, um item; `fluid`, um fluido; `energy`, inteiro, de 10000 a 200000000, obrigatório                                                                                                                                                                                                                            |

Uma entrada `remove` corresponde por `input` e `output`, e as pontes Reactant removem só por `input` (`reactant`). As chaves marcadas como opcionais podem ficar de fora; todas as outras são obrigatórias. Uma entrada mob em `centrifuge_mobs` recebe `entity`, um id de entidade que o Thermal Expansion aceita como morb; `xp`, inteiro, opcional, predefinição 0; `energy`, inteiro, opcional, predefinição 4000; `output`, uma lista de itens; `chance`, uma lista de inteiros, um por cada saída; e `fluid`, um fluido, opcional. Quando `fluid` fica de fora e `xp` é superior a 0, o fluido é experiência a `xp` vezes 20. Acrescenta tanto a receita morb normal como a reutilizável, e uma entrada `remove` em `centrifuge_mobs` pode nomear o id da entidade como o seu `input` para retirar as duas. As sete pontes de conjunto (`fossil_fuel`, `bio_fuel`, `food`, `fertilizer`, `flux`, `arcana`, `reactant_fluid_elemental`) acrescentam ou retiram um `input` nas listas próprias do Thermal Expansion de fluidos válidos e itens bloqueados, e um fluido escreve-se pelo nome. `{ "all": true }` esvazia qualquer destas tabelas. As pontes `transposer_fill`, `insolator` e `refinery_potion` substituem uma receita que tenha a mesma chave em vez de recusar a adição. As chaves `chance` de `transposer_extract`, `transposer_fill` e `refinery_potion` aceitam de 0 a 100, e o `chance` de `insolator` aceita 0 ou mais.

A ponte `thermalexpansion_native` chega a uma máquina do Thermal Expansion pelo nome e não por uma classe, por isso a ponte nomeia uma `machine` em vez de `class`, `add` e `list`. As 21 pontes que recebem uma receita pelos argumentos do seu próprio método ou que editam uma das listas do Thermal Expansion, `compactor_plate`, `compactor_coin`, `compactor_gear`, `compactor_all`, `factorizer`, `factorizer_reverse`, `transposer_fill`, `transposer_extract`, `insolator`, `refinery_potion`, `reactant`, `reactant_elemental`, `reactant_fluid_elemental`, `centrifuge`, `centrifuge_mobs`, `fossil_fuel`, `bio_fuel`, `food`, `fertilizer`, `flux` e `arcana`, usam também este adaptador. O ficheiro de ponte do Magmatic Dynamo define `"id": "thermalexpansion:magmatic"`, `"requires": ["thermalexpansion"]`, `"adapter": "thermalexpansion_native"` e `"machine": "magmatic"`; o seu ficheiro machine_recipes lê-se assim.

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

O adaptador `chisel_native` edita os grupos de entalhe do Chisel, os conjuntos de blocos que o Chisel transforma uns nos outros. A ponte `chisel:carving` só carrega quando o Chisel está instalado. As suas entradas são de três tipos: uma por grupo, que tem um nome e nenhuma saída, uma por variante, que tem uma saída e nenhum nome, e uma por som do grupo, que tem um nome e nenhuma saída. Uma entrada `remove` nomeia, portanto, um grupo, uma variante ou, através do nome do grupo, o seu som. O Chisel guarda os grupos em vários índices ligados, por isso o RDPL só os altera através das chamadas do próprio Chisel.

```json
{
  "bridge": "chisel:carving",
  "remove": [
    { "input": "#cobblestone" },
    { "output": "minecraft:stonebrick:1" }
  ],
  "add": [
    { "group": "mypack_marble", "output": "minecraft:stone:3" },
    { "group": "cobblestone", "output": "minecraft:glass", "order": 40 },
    { "group": "cobblestone", "sound": "minecraft:block.glass.break" }
  ]
}
```

| Chave da entrada | Onde   | Valor                                    | O que faz                                                                                                                                                          |
| ---------------- | ------ | ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `input`          | remove | `#<nome do grupo>`                       | Remove o grupo inteiro com as suas variantes                                                                                                                       |
| `output`         | remove | item                                     | Remove essa variante de todos os grupos que a têm. Com `input` definido como `#<nome do grupo>` na mesma entrada, remove a variante só desse grupo                 |
| `group`          | add    | texto, obrigatório                       | O nome do grupo. Um grupo que não existe é criado                                                                                                                  |
| `output`         | add    | item, opcional                           | A variante a pôr no grupo. Se ficar de fora, a entrada só cria um grupo vazio                                                                                      |
| `order`          | add    | número inteiro, opcional                 | Onde a variante fica na ordenação do grupo. A predefinição é a ordem mais alta do grupo mais 1                                                                     |
| `sound`          | add    | identificador de evento sonoro, opcional | O som que o entalhador reproduz para o grupo. Sem `output`, define o som de um grupo existente, ou cria primeiro o grupo. Um evento sonoro desconhecido é recusado |

Uma adição é recusada e registada quando o grupo já existe e não se dá `output` nem `sound`, ou quando o grupo já tem esse item. O Chisel não retira variantes de um grupo criado a partir de um nome do dicionário de minérios, por isso remover de um desses grupos regista a recusa do próprio Chisel. Um recarregamento desfaz cada adição e cada remoção, e repõe o som de um grupo alterado no que tinha.

### Fusão do Draconic Evolution

O adaptador `draconicevolution_native` edita as receitas de Fusion Crafting. A ponte `draconicevolution:fusion` só carrega quando o Draconic Evolution está instalado. Cada receita de fusão é uma entrada: as suas entradas são o catalisador e os ingredientes, e a sua saída é o resultado. A estrutura do Energy Core não faz parte dela: os seus blocos têm a sua própria ponte, `draconicevolution:energy_core`, na secção seguinte.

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

### Bioreactor e Protein Reactor do Industrial Foregoing

O adaptador `industrialforegoing_native` edita os itens que o Bioreactor e o Protein Reactor aceitam. As pontes `industrialforegoing:bioreactor` e `industrialforegoing:protein_reactor` só carregam quando o Industrial Foregoing está instalado. Cada entrada é um item aceite e não tem saída.

```json
{
  "bridge": "industrialforegoing:bioreactor",
  "remove": [
    { "input": "minecraft:carrot" }
  ],
  "add": [
    { "input": "minecraft:apple" },
    { "input": "minecraft:golden_apple", "nbt": { "Foo": 1 } }
  ]
}
```

| Chave da entrada | Onde   | Valor                            | O que faz                                                                                                                                                                                                          |
| ---------------- | ------ | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `input`          | remove | item ou `#<nome de minério>`     | Remove a entrada que aceita esse item                                                                                                                                                                              |
| `input`          | add    | item, obrigatório                | O item que a máquina aceita                                                                                                                                                                                        |
| `nbt`            | add    | compound ou texto SNBT, opcional | Uma stack com NBT só é aceite quando a sua tag tem todas as chaves e valores dados aqui. Uma stack sem NBT é sempre aceite. Se ficar de fora, o NBT nunca é verificado. Um compound que não se lê recusa a entrada |

Um recarregamento larga as entradas acrescentadas e repõe as removidas no seu lugar.

### Núcleo de energia do Draconic Evolution

O adaptador `draconicevolution_native` também edita a estrutura do Energy Core. A ponte `draconicevolution:energy_core` só carrega quando o Draconic Evolution está instalado. Cada entrada define o bloco que substitui uma camada de um nível de núcleo, a exterior ou a interior, em cada núcleo de energia desse nível. As camadas são as de origem: a camada exterior tem blocos de draconium nos níveis 2 a 7 e blocos draconic no nível 8, e a camada interior tem blocos de redstone nos níveis 4 a 7 e blocos de draconium no nível 8.

```json
{
  "bridge": "draconicevolution:energy_core",
  "add": [
    { "tier": 5, "inner": "minecraft:gold_block", "outer": "minecraft:iron_block" }
  ]
}
```

| Chave da entrada | Onde | Valor                                | O que faz                                                                          |
| ---------------- | ---- | ------------------------------------ | ---------------------------------------------------------------------------------- |
| `tier`           | add  | número inteiro de 1 a 8, obrigatório | O nível do núcleo a editar                                                         |
| `inner`          | add  | nome de bloco registado, opcional    | Substitui a camada interior desse nível. Os níveis 1 a 3 não têm blocos interiores |
| `outer`          | add  | nome de bloco registado, opcional    | Substitui a camada exterior desse nível. O nível 1 não tem blocos exteriores       |

Dê `inner`, `outer` ou ambos. Um nome que não é um bloco registado, ou uma camada que o nível não tem, recusa a entrada inteira e regista o motivo, e a outra chave dessa entrada também não é aplicada. Um recarregamento desfaz cada alteração e repõe os blocos de origem.

### Laser drill do Industrial Foregoing

O adaptador `industrialforegoing_native` edita o que o Laser Drill extrai. A ponte `industrialforegoing:laser_drill` só carrega quando o Industrial Foregoing está instalado. Cada entrada é uma raridade de um minério: a saída é o minério, e não há entradas. Depois de cada alteração o RDPL reconstrói as tabelas por nível da broca da mesma forma que o Industrial Foregoing.

```json
{
  "bridge": "industrialforegoing:laser_drill",
  "remove": [
    { "output": "minecraft:coal_ore" },
    { "lens": 4, "output": "minecraft:glowstone" },
    { "whitelist": "minecraft:mesa" }
  ],
  "add": [
    { "output": "minecraft:diamond_ore", "lens": 3, "weight": 4, "minY": 5, "maxY": 40, "whitelist": ["minecraft:plains"] }
  ]
}
```

| Chave da entrada | Onde   | Valor                                     | O que faz                                                                                                                                  |
| ---------------- | ------ | ----------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `output`         | remove | item ou `#<nome de minério>`              | Remove todas as raridades desse minério                                                                                                    |
| `lens`           | remove | número inteiro de 0 a 32767               | Remove as raridades de todos os minérios extraídos com essa lente, pelo seu valor de metadados                                             |
| `whitelist`      | remove | id de bioma ou lista de ids de bioma      | Remove as raridades cuja whitelist tenha algum desses biomas. Um id de bioma que não existe não remove nada                                |
| `blacklist`      | remove | id de bioma ou lista de ids de bioma      | Remove as raridades cuja blacklist tenha algum desses biomas. Um id de bioma que não existe não remove nada                                |
| `output`         | add    | item ou `#<nome de minério>`, obrigatório | O minério. Um nome do dicionário de minérios usa a sua primeira entrada                                                                    |
| `lens`           | add    | número inteiro de 0 a 32767, obrigatório  | A lente, pelo seu valor de metadados, que o extrai. Se o minério já tiver uma entrada, o Industrial Foregoing mantém a lente dessa entrada |
| `weight`         | add    | número inteiro, 1 ou mais, obrigatório    | A probabilidade face aos outros minérios à mesma altura                                                                                    |
| `minY`           | add    | número inteiro de 0 a 255, obrigatório    | A altura mais baixa a que se encontra                                                                                                      |
| `maxY`           | add    | número inteiro de 0 a 255, obrigatório    | A altura mais alta. `minY` não pode estar acima dela                                                                                       |
| `whitelist`      | add    | lista de ids de bioma, opcional           | Os biomas em que se encontra. Se ficar de fora, qualquer bioma                                                                             |
| `blacklist`      | add    | lista de ids de bioma, opcional           | Os biomas em que não se encontra. Um id de bioma que não existe recusa a entrada                                                           |

Uma entrada de remoção pode ter `output`, `input`, `lens`, `whitelist` e `blacklist` em conjunto, e remove só as raridades que coincidem com todas as chaves que nomeia. Uma entrada só com `lens`, `whitelist` ou `blacklist` é válida. Um minério que fique sem nenhuma raridade é retirado da broca.

Um recarregamento repõe as raridades removidas no seu lugar e larga as acrescentadas.

### Máquinas do Applied Energistics 2

As pontes do Applied Energistics 2 só carregam quando o Applied Energistics 2 está instalado. `appliedenergistics2:charger` é uma ponte simples. O Grinder, o Inscriber, o Attunement, o Matter Cannon e o Spatial passam pelo adaptador `appliedenergistics2_native`, por isso os seus ficheiros de ponte nomeiam uma `machine` (`grinder`, `inscriber`, `attunement`, `cannon` ou `spatial`) em vez de `class`, `add` e `list`.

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

| Ponte                            | Máquina                                | Chaves da entrada                                                                                                                                                                                                                                                                                                                                       |
| -------------------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `appliedenergistics2:charger`    | Charger                                | `item`, um item; `rate`, um número, que o Applied Energistics 2 limita a 16000                                                                                                                                                                                                                                                                          |
| `appliedenergistics2:grinder`    | Grinder                                | `input`, um item; `output`, um item; `turns`, número inteiro, predefinição 8; `optional`, um item, opcional; `optional_chance`, um número, opcional, predefinição 1.0; `second_optional`, um item, opcional; `second_chance`, um número, opcional, predefinição 1.0                                                                                     |
| `appliedenergistics2:inscriber`  | Inscriber                              | `type`, `inscribe` ou `press`, opcional, predefinição `press`; `input`, uma lista de itens ou nomes de minérios; `output`, um item; `top`, um item; `bottom`, um item                                                                                                                                                                                   |
| `appliedenergistics2:attunement` | Attunement (túneis P2P)                | exatamente um de `item` (um item ou um nome de minério que começa por `#`), `mod` (um identificador de mod) ou `capability` (o nome da classe da interface de capacidade, como `net.minecraftforge.energy.IEnergyStorage`); `tunnel`, um de `ME`, `IC2_POWER`, `FE_POWER`, `REDSTONE`, `FLUID`, `ITEM`, `LIGHT`, `BUNDLED_REDSTONE`, `COMPUTER_MESSAGE` |
| `appliedenergistics2:cannon`     | Munição do Matter Cannon               | `item`, um item (o seu tamanho é ignorado); `weight`, um número de zero ou mais                                                                                                                                                                                                                                                                         |
| `appliedenergistics2:spatial`    | Lista branca do armazenamento espacial | `class`, o nome da classe de uma entidade de bloco que o armazenamento espacial pode mover                                                                                                                                                                                                                                                              |

Uma entrada `remove` do Charger usa `input`, o item, e mais nada, já que o carregador só guarda uma taxa para cada item. Acrescentar um item que já tem taxa muda a taxa, e um recarregamento não repõe a taxa antiga. O Grinder e o Inscriber fazem corresponder uma entrada `remove` por `input` e `output`, e o `input` do Inscriber também aceita um nome de minério que começa por `#`. Um `add` do Inscriber precisa de pelo menos um de `top` e `bottom`. O Grinder regista `already has a recipe` quando a entrada já está ocupada. Um `optional_chance` ou `second_chance` dado sem o seu item é recusado. Uma entrada `remove` do Attunement usa `input`, o item, o identificador do mod ou o nome da classe da capacidade. Uma entrada `remove` do Matter Cannon usa `input`, o item. Uma entrada `remove` do Spatial usa `input`, o nome da classe. Acrescentar um item que o Attunement ou o Matter Cannon já têm substitui o valor antigo. O Spatial recusa uma classe que não é uma entidade de bloco, o próprio `TileEntity` e uma classe que já está na lista.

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

As entradas de abelhas e de carvão vegetal indicam as espécies pelo uid e os blocos pelo nome:

```json
{
  "bridge": "forestry:bee_mutation",
  "remove": [
    { "input": "forestry.speciesWintry", "output": "forestry.speciesCommon" }
  ],
  "add": [
    {
      "output": "forestry.speciesDiligent",
      "first": "forestry.speciesForest",
      "second": "forestry.speciesValiant",
      "chance": 0.2,
      "temperature": "ICY",
      "maxTemperature": "COLD",
      "time": "night"
    }
  ]
}
```

| Ponte                          | Máquina                                     | Chaves da entrada                                                                                                                                                                                             |
| ------------------------------ | ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `forestry:carpenter`           | Carpenter                                   | `packagingTime`, int, opcional, predefinição 20; `liquid`, um fluido, opcional; `box`, um item, opcional, predefinição `empty`; `product`, um item; `materials`, um `pattern`                                 |
| `forestry:centrifuge`          | Centrifuge                                  | `timePerItem`, int, opcional, predefinição 20; `resource`, um item; `products`, um `map:stack:float` de itens para probabilidades; uma probabilidade omitida é 1.0                                            |
| `forestry:fabricator`          | Thermionic Fabricator                       | `plan`, um item, opcional, predefinição `empty`; `molten`, um fluido; `result`, um item; `pattern`, um `pattern`                                                                                              |
| `forestry:fabricator_smelting` | Thermionic Fabricator (fusão)               | `resource`, um item; `molten`, um fluido; `meltingPoint`, int                                                                                                                                                 |
| `forestry:fermenter`           | Fermenter                                   | `resource`, um item; `fermentationValue`, int, opcional, predefinição 100; `modifier`, float, opcional, predefinição 1.0; `output`, um fluido; `liquid`, um fluido, opcional                                  |
| `forestry:fermenter_ore`       | Fermenter (ore)                             | `resource`, um nome de dicionário de minérios; `fermentationValue`, int, opcional, predefinição 100; `modifier`, float, opcional, predefinição 1.0; `output`, um fluido; `liquid`, um fluido, opcional        |
| `forestry:moistener`           | Moistener                                   | `resource`, um item; `product`, um item; `timePerItem`, int, opcional, predefinição 20                                                                                                                        |
| `forestry:squeezer`            | Squeezer                                    | `timePerItem`, int, opcional, predefinição 20; `resources`, uma lista de um a nove itens; `liquid`, um fluido; `remnants`, um item, opcional, predefinição `empty`; `chance`, int, opcional, predefinição 100 |
| `forestry:still`               | Still                                       | `timePerUnit`, int, opcional, predefinição 100; `input`, um fluido; `output`, um fluido                                                                                                                       |
| `forestry:hygroregulator`      | Hygroregulator                              | `resource`, um fluido; `transferTime`, int; `tempChange`, float; `humidChange`, float                                                                                                                         |
| `forestry:squeezer_container`  | Squeezer (contentores)                      | `container`, um item; `time`, int; `remnants`, um item; `chance`, float                                                                                                                                       |
| `forestry:fermenter_fuel`      | Combustível do Fermenter                    | `item`, um item; `fermentPerCycle`, int; `burnDuration`, int                                                                                                                                                  |
| `forestry:moistener_resource`  | Recursos do Moistener                       | `item`, um item; `product`, um item; `stage`, int; `moistenerValue`, int                                                                                                                                      |
| `forestry:rain_substrate`      | Substratos do Rainmaker                     | `item`, um item; `duration`, int, opcional; `speed`, float                                                                                                                                                    |
| `forestry:bronze_engine_fuel`  | Combustível do Bronze Engine                | `fluid`, um nome de fluido; `powerPerCycle`, int; `burnDuration`, int; `dissipationMultiplier`, int                                                                                                           |
| `forestry:copper_engine_fuel`  | Combustível do Copper Engine                | `fuel`, um item; `powerPerCycle`, int; `burnDuration`, int                                                                                                                                                    |
| `forestry:generator_fuel`      | Combustível do Electrical Engine            | `fuel`, um fluido; `eu`, int; `rate`, int                                                                                                                                                                     |
| `forestry:bee_product`         | Produtos de abelhas                         | `species`, uid de uma espécie de abelha como `forestry.speciesForest`; `output`, um item; `chance`, um número acima de 0 e até 1. Um `remove` dá o uid da espécie como `input` e o item como `output`         |
| `forestry:bee_specialty`       | Produtos especiais de abelhas               | `species`, um uid de espécie de abelha; `output`, um item; `chance`, um número acima de 0 e até 1. Um `remove` dá o uid da espécie como `input` e o item como `output`                                        |
| `forestry:bee_mutation`        | Mutações de abelhas                         | `output`, `first` e `second`, uids de espécies de abelhas; `chance`, um número acima de 0 e até 1; condições opcionais `secret`, `temperature`, `maxTemperature`, `humidity`, `maxHumidity` e `time`          |
| `forestry:charcoal_wall`       | Paredes da pilha de carvão vegetal          | `block`, um bloco; `amount`, int                                                                                                                                                                              |
| `forestry:charcoal_wall_state` | Paredes da pilha de carvão vegetal (estado) | `state`, um estado de bloco; `amount`, int                                                                                                                                                                    |

O Carpenter e o Fabricator recebem a sua grelha como `pattern`. Os padrões não aceitam flag de espelhamento, e o Forestry rejeita um ingrediente alternativo com `|`, por isso cada alternativa se escreve como nome de dicionário de minérios. No Carpenter, `liquid` pode ficar de fora. O `resources` do Squeezer é uma lista, escrita como `["minecraft:sugar"]`; uma string solta já não funciona. O `remnants` e o `chance` do Squeezer vão juntos: dá-os os dois ou nenhum. Uma entrada `rain_substrate` sem `duration` é um substrato reverso que o Rainmaker usa como carga de dissipação predefinida. Em `bronze_engine_fuel` o fluido escreve-se só pelo nome, como `water`, e uma entrada `remove` nomeia-o da mesma forma. As entradas predefinidas de `generator_fuel` usam uma pilha de 1 mB, por isso um pack escreve `"bio.ethanol 1"` para o seu combustível.

O Hygroregulator e as pontes de combustível que não têm produto não têm `output` para fazer correspondência, por isso uma entrada `remove` para elas dá só `input`.

`forestry:fermenter_ore` recebe o seu `resource` como um nome de dicionário de minérios sem `#`, como `treeSapling`, e de resto tem as chaves, predefinições e a lista de receitas de `forestry:fermenter`.

As pontes de abelhas nomeiam uma espécie pelo seu uid, como `forestry.speciesForest`, e uma espécie que não está registada salta a entrada. `bee_product` acrescenta um produto que uma abelha dessa espécie faz no apiário, e `bee_specialty` acrescenta uma especialidade, que uma abelha só faz enquanto está jubilante, contente com o que a rodeia; cada uma aceita um `chance` acima de 0 e até 1. Um `remove` para qualquer das duas dá o uid da espécie como `input` e o item como `output`. A correspondência é feita pelo item, por isso o `chance` da entrada não é comparado, e a remoção leva o produto seja qual for a sua probabilidade.

`forestry:bee_mutation` acrescenta uma mutação de duas espécies progenitoras num resultado. `chance` é uma fração, e o Forestry guarda-a como percentagem inteira, arredondada, por isso `0.2` são 20 por cento. `secret` é verdadeiro ou falso e marca a mutação como secreta, como o Forestry faz nas suas próprias. `temperature` e `humidity` são nomes como `ICY`, `COLD`, `NORMAL`, `WARM`, `HOT`, `HELLISH` (e `NONE`) e `ARID`, `NORMAL`, `DAMP`; com uma chave `max` ao lado dão um intervalo, e uma chave `max` sozinha é recusada. `time` é `day` ou `night`. Uma mutação não pode receber um tipo de bioma, um intervalo de datas ou um requisito de bloco. Um `remove` aceita qualquer dos uids progenitores como `input` e o uid do resultado como `output`; `output` sozinho remove todas as mutações que fazem essa espécie.

As duas pontes de carvão vegetal acrescentam uma parede à pilha de carvão. `forestry:charcoal_wall` aceita um bloco inteiro de qualquer estado, e `forestry:charcoal_wall_state` um estado de bloco, escrito como `minecraft:stone[variant=granite]`. `amount` é a quantidade de carvão que a parede acrescenta, de -7 a 54 com a quantidade predefinida de carvão do Forestry. O Forestry recusa qualquer outro valor, e o RDPL regista essa entrada como falhada. Um `remove` em qualquer das pontes dá o nome do bloco como `input` e retira todas as paredes que correspondem, seja qual for a ponte que as acrescentou, ao passo que a remoção própria do Forestry tira só a primeira.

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

Os `outputs` do Electrolyzer são objetos com `fluidName`, `fluidAmount` e `tankDirection`, um nome de lado; é o tipo `objects` da tabela de tipos de argumentos em [Receitas de máquinas](#receitas-de-máquinas). Uma entrada `remove` faz correspondência por `input` e `output` quando a lista da máquina tem os dois. O Fermenter e o Electrolyzer fazem correspondência numa entrada `remove` pelo nome do fluido de saída. Os combustíveis de fluido, o heat exchanger e as listas do Recycler não têm output para fazer correspondência, por isso as suas entradas `remove` dão só `input`, e os amplificadores do Mass Fabricator funcionam da mesma forma. Os drops da Scrap Box fazem correspondência por `output`, o item. As máquinas que guardam uma cache de receitas, desde o Macerator até às listas do Recycler, são atualizadas depois de uma alteração, como se mostra em `refresh` acima, por isso uma receita removida deixa de funcionar logo. Dê as chaves de metadados que a tabela lista: uma receita do Blast Furnace com `{}` tem `fluid` e `duration` a 0 e nunca corre.

O IndustrialCraft 2 não tem armazenamento que uma ponte possa alterar para quatro coisas, por isso estas não têm ponte: as receitas do Recycler em si (use as duas listas acima), as máquinas que esvaziam e enchem recipientes de fluido, a fornalha (lê as receitas de fornalha do vanilla, ver [Receitas de fornalha e combustíveis](#receitas-de-fornalha-e-combustíveis)), e as receitas avançadas de crafting, que são receitas da mesa de crafting.

O Fermenter e o Electrolyzer também passam pelo adaptador `ic2_native`, com as máquinas `fermenter` e `electrolyzer`, por isso uma entrada `remove` para qualquer um deles faz correspondência pelo nome do fluido de saída, e as chaves de `add` são as da tabela. Os drops da Scrap Box passam pelo mesmo adaptador, com a máquina `scrapbox`. Depois de qualquer alteração, uma remoção, uma adição ou uma reposição, a ponte refaz os limites acumulados de chance dos drops, por isso os drops restantes repartem a chance pelos seus pesos.

### Máquinas do IndustrialCraft 2 Classic

As pontes do Classic só carregam sob o IndustrialCraft 2 Classic, que reconhecem pela entrada `class:` do seu `requires`. Cada entrada de `add` precisa de um `id`, um nome à sua escolha para a receita; um duplicado recebe um sufixo. A máquina de enlatar, o seu combustível e as suas receitas de reparação passam pelo adaptador `ic2classic_native`, por isso os seus ficheiros de ponte nomeiam um `machine` no lugar de `class`, `add` e `list`.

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

| Ponte                               | Máquina                          | Chaves da entrada                                                                                                                                                                                                                  |
| ----------------------------------- | -------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ic2classic:macerator`              | Macerator                        | `id`; `input`, um objeto com `stack` e `amount`; `output`, um item; `xp`, número, opcional, predefinição 0                                                                                                                         |
| `ic2classic:compressor`             | Compressor                       | `id`, `input`, `output`, `xp`, número, opcional, predefinição 0                                                                                                                                                                    |
| `ic2classic:extractor`              | Extractor                        | `id`, `input`, `output`, `xp`, número, opcional, predefinição 0                                                                                                                                                                    |
| `ic2classic:sawmill`                | Sawmill                          | `id`, `input`, `output`, `xp`, número, opcional, predefinição 0                                                                                                                                                                    |
| `ic2classic:massfab_amplifier`      | Mass Fabricator amplifiers       | `input`, um item; `amplification`, inteiro; `id`, opcional; a saída de matéria UU é acrescentada pelo IC2 Classic                                                                                                                  |
| `ic2classic:recycler`               | Recycler                         | `id`, `input`, `output`                                                                                                                                                                                                            |
| `ic2classic:electrolyzer_charge`    | Electrolyzer (charging)          | `id`; `input`, um item; `output`, um item; `energy`, inteiro                                                                                                                                                                       |
| `ic2classic:electrolyzer_both`      | Electrolyzer (nos dois sentidos) | `id`, `input`, `output`, `energy`; uma receita que carrega e descarrega                                                                                                                                                            |
| `ic2classic:electrolyzer_discharge` | Electrolyzer (discharging)       | `id`, `input`, `output`, `energy`                                                                                                                                                                                                  |
| `ic2classic:fluid_generator`        | Fluid Generator                  | `fluid`, um nome de fluido; `burnTicks`, inteiro; `euPerTick`, um número                                                                                                                                                           |
| `ic2classic:rare_earth`             | Rare Earth Extractor             | `value`, um número; `items`, uma lista de itens                                                                                                                                                                                    |
| `ic2classic:scrapbox`               | Scrap Box drops                  | `drop`, um item; `chance`, um número                                                                                                                                                                                               |
| `ic2classic:canner`                 | Canning Machine                  | `container`, um item; `input`, um item ou um nome de minério que começa por `#`; `output`, um item; `amount`, opcional                                                                                                             |
| `ic2classic:canner_effect`          | Canning Machine (efeito)         | `item`, um item; `effect`, número inteiro de 1 a 1023                                                                                                                                                                              |
| `ic2classic:canner_fuel`            | Canning Machine fuel             | `item`, um item; `amount`, obrigatório, de 1 a 1000000; `multiplier`, opcional, predefinição 0                                                                                                                                     |
| `ic2classic:canner_repair`          | Canning Machine (reparação)      | `item`, um item de IC2 Classic com dano; `meta`, número inteiro de 0 a 32767, opcional, predefinição 32767; `input`, um item ou um nome de minério que começa por `#`; `amount`, opcional; `effect`, número inteiro de 1 a 1000000 |

Nas pontes de máquinas, uma entrada `remove` faz correspondência por `input` e `output`. O Fluid Generator e o Rare Earth Extractor dão só `input`, e a Scrap Box dá `output`. Um `remove` do Recycler não pode impedir um item de ser reciclado, porque os itens sem receita caem para sucata na própria máquina. Uma receita do Electrolyzer que funciona nos dois sentidos é uma só entrada em `ic2classic:electrolyzer_both`; removê-la aí tira os dois sentidos, enquanto uma remoção na ponte de carga ou na de descarga deixa o outro sentido. Se um `id` já estiver em uso, a ponte tenta-o como `id_2`, `id_3` e assim por diante, até 99, antes de desistir. Depois de uma alteração da Scrap Box, a ponte recalcula ela própria as chances dos drops.

`ic2classic:canner_repair` lista as receitas de reparação da Canning Machine, por isso uma entrada `remove` faz correspondência por `input`, e um `all` no nível do ficheiro as limpa.

`ic2classic:canner_effect` define o id de efeito que a Canning Machine dá a um item. Um `add` dá ao item um id de efeito, e uma entrada `remove` nomeia o `item` e tira-lhe o id de efeito. O efeito em si, o que o id faz quando o item é enlatado, é código do IC2 Classic, por isso um pack só pode ligar a um item um id de efeito que já existe; um efeito novo está em Deixado de fora na [referência](11-reference.md).

O IndustrialCraft 2 Classic não tem ponte para a fornalha (lê as receitas de fornalha do vanilla), para as receitas avançadas de crafting (são receitas da mesa de crafting), para o registo de valores de scanner de minérios nem para o registo de teletransportadores, e nenhum deles é uma lista de receitas de máquinas.

### Máquinas do Extra Utilities 2

As pontes do Extra Utilities 2 só carregam quando o Extra Utilities 2 está instalado. A fornalha, o triturador, o encantador, o ressonador e os dez geradores passam todos pelo adaptador `extrautils2_native`, e cada ficheiro de ponte nomeia a máquina ou o gerador como o seu `machine`.

```json
{
  "bridge": "extrautils2:crusher",
  "remove": [
    { "input": "minecraft:blaze_rod" }
  ],
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:gold_nugget 0*9", "secondary": "minecraft:gravel", "chance": 0.25, "energy": 6000, "time": 100 }
  ]
}
```

```json
{
  "bridge": "extrautils2:resonator",
  "add": [
    { "input": "minecraft:diamond", "output": "minecraft:emerald", "energy": 4000, "ownerTag": false, "rainbow": true, "requirementText": "Requer um arco-íris" }
  ]
}
```

| Ponte                              | Máquina               | Chaves da entrada                                                                                                                           |
| ---------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `extrautils2:furnace`              | Furnace               | `input`, um item; `output`, um item; `energy`, opcional, predefinição 2000; `time`, opcional, predefinição 200                              |
| `extrautils2:crusher`              | Crusher               | `input`, `output`; `secondary` e `chance` juntos, opcionais; `energy`, opcional, predefinição 4000; `time`, opcional, predefinição 200      |
| `extrautils2:enchanter`            | Enchanter             | `input`, `output`; `lapis`, inteiro; `gem`, um nome de minério; `energy`, obrigatório; `time`, opcional                                     |
| `extrautils2:resonator`            | Resonator             | `input`, `output`; `energy`, inteiro; `ownerTag`, `true` ou `false`; `requirementText`, opcional; `rainbow`, opcional, predefinição `false` |
| `extrautils2:generator_tnt`        | TNT Generator         | `input`, um item; `energy`, RF total; `rate`, RF por tick, obrigatório                                                                      |
| `extrautils2:generator_pink`       | Pink Generator        | `input`, `energy`, `rate`, obrigatório                                                                                                      |
| `extrautils2:generator_netherstar` | Nether Star Generator | `input`, `energy`, `rate`, obrigatório                                                                                                      |
| `extrautils2:generator_ender`      | Ender Generator       | `input`, `energy`, `rate`, obrigatório                                                                                                      |
| `extrautils2:generator_dragon`     | Dragon Generator      | `input`, `energy`, `rate`, obrigatório                                                                                                      |
| `extrautils2:generator_ice`        | Ice Generator         | `input`, `energy`, `rate`, obrigatório                                                                                                      |
| `extrautils2:generator_death`      | Death Generator       | `input`, `energy`, `rate`, obrigatório                                                                                                      |
| `extrautils2:generator_lava`       | Lava Generator        | `energy`, `rate`; `fluid`, um nome de fluido; `amount`, em milibaldes                                                                       |
| `extrautils2:generator_redstone`   | Redstone Generator    | `energy`, `rate`; `item`, um item ou um nome de minério; `count`; `fluid`; `amount`                                                         |
| `extrautils2:generator_slime`      | Slime Generator       | `energy`, `rate`; `item`; `count`; `item2`, um item com a sua contagem                                                                      |

Para a Furnace, o Crusher e o Enchanter, `energy` é o total de RF que uma receita consome e `time` é o tempo de processamento em ticks (1 a 1000000). O Enchanter exige `energy`; sem `time` usa a taxa do Enchanter, 40 RF por tick. As chaves `secondary` e `chance` do Crusher têm de ser dadas ambas ou ficar ambas de fora. No Resonator, `rainbow` com `true` faz a receita avançar só enquanto um Rainbow Generator na mesma frequência fornece energia, e define o texto do requisito como "[Requer um Rainbow Generator ativo]", a não ser que `requirementText` dê outro texto. Sem `rainbow`, `requirementText` só muda o texto mostrado. Um closure `shouldProgress` do ressonador (uma função Groovy) não tem forma de dados, por isso um pacote não o pode definir; `rainbow` cobre o caso normal.

O primeiro grupo de geradores aceita um item queimável. O seu tempo de combustão é `energy` dividido por `rate`, e `rate` é obrigatório. O Ice Generator aceita também neve, pois a neve é um dos seus combustíveis. Os últimos três geradores levam uma receita com as entradas mostradas, e uma chave que a máquina não tem é recusada. Uma entrada `remove` corresponde ao item, ou, no Crusher, a `input` e `output`. As receitas integradas da Furnace espelham a fundição do vanilla, por isso um `remove` em `extrautils2:furnace` nunca as corresponde: remova essas através da fundição do vanilla (ver [Receitas de fornalha e combustíveis](#receitas-de-fornalha-e-combustíveis)), e use a ponte só para acrescentar receitas exclusivas da fornalha. A receita por defeito do Pink Generator não tem entradas listadas, por isso um `remove` nunca a retira. A ponte do Enchanter só abre depois de o Extra Utilities 2 ter preparado as suas máquinas, e os geradores e as outras máquinas repõem uma receita removida no seu lugar antigo num recarregamento.

Seis geradores não têm ponte. Os geradores de fornalha, de sobrevivência e de sobrecarga usam os tempos de combustão do vanilla, que mudam através de um handler de combustível do Forge. Os geradores de poção, de encantamento e culinário calculam a sua saída a partir da stack, por isso não existe lista de receitas para eles.

A ponte de Grid Power (`extrautils2:grid_power`) define o multiplicador de energia, a escala e a energia base de um gerador passivo. Cada entrada nomeia um `generator`, um dos tipos de gerador passivo do Extra Utilities 2, comparado sem distinguir maiúsculas. Dê um `multiplier`, um `scaling`, um `basePower` ou vários deles juntos. `basePower` é a energia base do gerador em GP, o número que o Extra Utilities 2 mostra como "Base Power Given": a saída do gerador é multiplicada pelo seu valor a dividir pelo original, por isso o Solar Panel com `basePower` 3 dá três vezes a saída normal, e um valor igual ao original não muda nada. A descrição do item continua a mostrar o número original. O nível de energia de fecho não pode ser alterado. Esta ponte não tem `remove`: retire a entrada do ficheiro, ou o pacote inteiro, e recarregue, e os valores do gerador voltam exatamente como estavam.

```json
{
  "bridge": "extrautils2:grid_power",
  "add": [
    { "generator": "dragon", "multiplier": "solar" },
    { "generator": "netherstar", "scaling": [80, 0.66, 160, 0.5] },
    { "generator": "wind", "basePower": 3 }
  ]
}
```

| Chave        | Obrigatório                                  | Valor            | Predefinição            | O que faz                                                                                                                          |
| ------------ | -------------------------------------------- | ---------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `generator`  | Sim                                          | Texto            | nenhum                  | O tipo de gerador passivo. O erro lista os nomes aceites.                                                                          |
| `multiplier` | Um de `multiplier`, `scaling` ou `basePower` | Número ou texto  | O valor antes do pacote | Um número de 0 a 1000000, ou um de `constant`, `solar`, `lunar` ou `wind`.                                                         |
| `scaling`    | Um de `multiplier`, `scaling` ou `basePower` | Array de números | O valor antes do pacote | Pares de um limiar de energia (GP, de 0 a 1000000000, crescente) e um fator (de 0 a 1), como `[80, 0.66, 160, 0.5]`.               |
| `basePower`  | Um de `multiplier`, `scaling` ou `basePower` | Número           | O valor antes do pacote | Um número de 0 a 1000000, a energia base do gerador em GP. A saída é escalada por este valor a dividir pela energia base original. |

### Botania

As pontes do Botania só carregam quando o Botania está instalado. A maioria são pontes simples que declaram as suas chaves no ficheiro de ponte. As flores especiais, os tipos de poção, as entradas do Lexicon, as páginas do Lexicon e os mapeamentos de receitas do Lexicon passam pelo adaptador `botania_native`, por isso os seus ficheiros de ponte nomeiam uma `machine` no lugar de `class`, `add` e `list`. O construtor de aglomeração do Botania Tweaks e as páginas de aglomeração passam pelo mesmo adaptador (ver Botania Tweaks abaixo). Estes são os limites conhecidos:

- Remover por um `output` de item remove também as receitas do dicionário de minérios que fazem esse item.
- Remover um `output` de flor especial (Petal Apothecary) remove todas as receitas do Petal Apothecary para uma flor especial, porque os outputs correspondem sem NBT.
- Uma receita removida continua a aparecer na sua página do Lexicon.
- A infusão de mana, a alquimia e a conjuração partilham uma lista de receitas, por isso uma remoção por `output` numa ponte também remove as receitas correspondentes das outras duas.
- Uma receita cujo input é um recipiente de fluido nunca corresponde a um seletor de nome de fluido.
- Uma flor colocada cuja chave foi removida fica no mundo e não faz nada.
- As páginas de receita do Lexicon (crafting, infusão, runa, pétala, elfo) tomam a primeira receita cujo output corresponde ao item e meta da entrada, sem NBT; uma página de crafting toma um `recipe` com o id ou uma lista de ids; uma página de poção toma `brew` e `bottom` como texto. Um `remove` em `botania:lexicon_entry` com `input` definido como `#<nome da categoria>` remove todas as entradas dessa categoria, e em `botania:lexicon_page` com `input` definido como `#<nome da entrada>` remove as páginas dessa entrada.
- Um mapeamento de receita do Lexicon decide que entrada e página o Lexicon abre para um item. Uma remoção só larga o mapeamento; a página fica.
- Um `remove` em `botania:mana_infusion` com `input` definido como `#catalyst:<bloco>` ou `#catalyst:<bloco>:<meta>` remove as receitas da lista partilhada que usam esse bloco catalisador, como `#catalyst:botania:alchemycatalyst`; uma receita sem catalisador nunca lhe corresponde. Só a infusão de mana tem o papel de catalisador.
- Uma flor acrescentada com `mini` é removida junto com a sua mini flor quando o pacote recarrega; remover uma flor do próprio Botania não remove a sua Chibi flor, que fica com a sua própria chave.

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

```json
{
  "bridge": "botania:mana_infusion",
  "remove": [
    { "input": "#catalyst:botania:conjurationcatalyst" }
  ],
  "add": [
    { "output": "minecraft:emerald", "input": "minecraft:bone", "mana": 700, "catalyst": "botania:alchemycatalyst" }
  ]
}
```

```json
{
  "bridge": "botania:brew",
  "add": [
    {
      "brew": {
        "key": "mypack_quick",
        "name": "mypack.quick",
        "cost": 1200,
        "incense": false,
        "bloodPendant": false,
        "effects": [{ "potion": "minecraft:speed", "duration": 200, "amplifier": 0 }]
      }
    }
  ]
}
```

| Ponte                      | Máquina                                        | Chaves da entrada                                                                                                                                                                                                                                                                                                                                                                                         |
| -------------------------- | ---------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `botania:apothecary`       | Petal Apothecary                               | `output`, um item; `inputs`, uma lista de ingredientes                                                                                                                                                                                                                                                                                                                                                    |
| `botania:brew`             | Tipos de poção                                 | `brew`, um objeto com `key`, `name`, `color`, `cost`, `effects`, `incense` e `bloodPendant`; `color` é opcional, predefinição 16777215 (0xFFFFFF); cada efeito tem `potion`, `duration` e `amplifier`; `incense` e `bloodPendant` são opcionais, `true` ou `false`, predefinição `true`, e `false` mantém a poção fora dos incensos ou do pendente de sangue. Um remove usa a `key` da poção como `input` |
| `botania:brew_recipe`      | Receitas de poção                              | `brew`, a chave de um tipo de poção; `inputs`, uma lista de ingredientes                                                                                                                                                                                                                                                                                                                                  |
| `botania:elven_trade`      | Elven Trade                                    | `outputs`, uma lista de itens; `inputs`, uma lista de ingredientes                                                                                                                                                                                                                                                                                                                                        |
| `botania:flower_menu`      | Menu de flores criativo                        | `key`, a chave de uma flor especial                                                                                                                                                                                                                                                                                                                                                                       |
| `botania:flowers`          | Flores especiais (adaptador)                   | `key`; `class`, a classe da flor; `mod`, opcional, predefinição `botania`; `mini`, opcional, a classe de uma mini flor, registada como `<key>Chibi` com a sua assinatura, a sua entrada na tabela de mini flores e a receita de infusão de mana que a transforma nela                                                                                                                                     |
| `botania:knowledge`        | Tipos de conhecimento do Lexicon               | `id`; `color`, um nome de cor, opcional, predefinição `RESET`; `autoUnlock`, `true` ou `false`, opcional, predefinição `false`                                                                                                                                                                                                                                                                            |
| `botania:lexicon_category` | Categorias do Lexicon                          | `name`; `icon`, um objeto com `path`; `priority`, um inteiro, opcional, predefinição 5                                                                                                                                                                                                                                                                                                                    |
| `botania:lexicon_entry`    | Entradas do Lexicon (adaptador)                | `name`; `category`; `icon`, opcional; `priority`, opcional, `true` ou `false`; `knowledge`, opcional, um id de tipo de conhecimento; `extra`, um item ou uma lista, opcional                                                                                                                                                                                                                              |
| `botania:lexicon_page`     | Páginas do Lexicon (adaptador)                 | `entry`, o nome da entrada do Lexicon; `type`; `name`; `index`, opcional; `resource` para uma imagem; `entity` e `size` para uma página de entidade, `size` um número inteiro a partir de 1; `recipe` para uma página de crafting, um id ou uma lista; `output` para uma página de pétala, runa, infusão ou elfo, um item ou uma lista; `brew` e `bottom` para uma página de poção                        |
| `botania:lexicon_mapping`  | Mapeamentos de receitas do Lexicon (adaptador) | `stack`, um item; `entry`, o nome da entrada do Lexicon; `page`, um inteiro de 0 até à última página da entrada. Um add é recusado quando a stack já tem um mapeamento, a entrada é desconhecida ou a página está fora do intervalo. Um remove usa o item mapeado como `input`, ou `#<nome da entrada>` para todos os mapeamentos de uma entrada                                                          |
| `botania:magnet_block`     | Lista negra do íman de mana (blocos)           | `block`, um nome de bloco; `meta`, um inteiro                                                                                                                                                                                                                                                                                                                                                             |
| `botania:magnet_item`      | Lista negra do íman de mana (itens)            | `item`, um item                                                                                                                                                                                                                                                                                                                                                                                           |
| `botania:mana_alchemy`     | Alquimia de mana                               | `output`, um item; `input`, um ingrediente; `mana`, um inteiro, opcional, predefinição 100                                                                                                                                                                                                                                                                                                                |
| `botania:mana_conjuration` | Conjuração de mana                             | `output`, um item; `input`, um ingrediente; `mana`, um inteiro, opcional, predefinição 100                                                                                                                                                                                                                                                                                                                |
| `botania:mana_infusion`    | Infusão de mana                                | `output`, um item; `input`, um ingrediente; `mana`, um inteiro, opcional, predefinição 100; `catalyst`, um estado de bloco, opcional, como `botania:alchemycatalyst`                                                                                                                                                                                                                                      |
| `botania:orechid`          | Orechid                                        | `ore`, um nome de minério; `weight`, um inteiro                                                                                                                                                                                                                                                                                                                                                           |
| `botania:orechid_ignem`    | Orechid Ignem                                  | `ore`, um nome de minério; `weight`, um inteiro                                                                                                                                                                                                                                                                                                                                                           |
| `botania:pure_daisy`       | Pure Daisy                                     | `input`, um estado de bloco; `output`, um estado de bloco; `time`, opcional, um inteiro                                                                                                                                                                                                                                                                                                                   |
| `botania:rune_altar`       | Altar de runas                                 | `output`, um item; `mana`, um inteiro; `inputs`, uma lista de ingredientes                                                                                                                                                                                                                                                                                                                                |

Um `remove` por `input` tira as receitas que têm todas as entradas dadas; com `exact: true` as entradas da receita têm de ser exatamente o conjunto dado.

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

A mesa de trabalho do Pyrotech usa o mesmo formato de receita em `recipe` e um `name`, com uma ferramenta opcional: `tool` é um item ou `#<nome de minério>` que o jogador tem de segurar, e `toolDamage` é o dano que cada criação causa a essa ferramenta. As pontes `pyrotech:worktable_blacklist` e `pyrotech:worktable_whitelist` acrescentam um id de receita vanilla (`recipe`) às listas da mesa de trabalho; um caminho `*` leva um mod inteiro, como em `minecraft:*`. `stages`, opcional, é a árvore de estágios que o jogador precisa para usar essa receita, como na secção do Pyrotech abaixo.

```json
{
  "bridge": "pyrotech:worktable",
  "add": [
    { "name": "mypack:iron_plate", "recipe": { "ingredients": ["minecraft:iron_ingot", "minecraft:iron_ingot"], "output": "minecraft:iron_block" }, "tool": "pyrotech:iron_hammer", "toolDamage": 3 }
  ]
}
```

| Chave         | Onde   | Valor                                                             | O que faz                                                                                                                                                                                                                                                                                                                         |
| ------------- | ------ | ----------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`       | remove | item ou `#<nome de minério>`                                      | Aceita qualquer ingrediente                                                                                                                                                                                                                                                                                                       |
| `output`      | remove | item                                                              | Aceita o resultado                                                                                                                                                                                                                                                                                                                |
| `output`      | add    | item como `mod:item meta*count`, obrigatório                      | O resultado e a sua quantidade                                                                                                                                                                                                                                                                                                    |
| `pattern`     | add    | lista de linhas                                                   | A grelha com forma, uma string por linha, um espaço para uma ranhura vazia; todas as linhas do mesmo comprimento e dentro do tamanho da mesa                                                                                                                                                                                      |
| `key`         | add    | objeto de nomes de um carácter para itens ou `#<nome de minério>` | O que cada carácter da grelha quer dizer; cada chave tem de ser usada. Um nome de minério sem itens é recusado                                                                                                                                                                                                                    |
| `ingredients` | add    | lista de itens ou `#<nome de minério>`                            | As entradas sem forma, no máximo tantas como ranhuras tem a mesa                                                                                                                                                                                                                                                                  |
| `mirrored`    | add    | `true` ou `false`, opcional                                       | Se o padrão espelhado também encaixa; predefinição `false` na Mesa de Criação Extrema do Avaritia, nas mesas do Extended Crafting, na bigorna do Better With Mods, na mesa de trabalho do Pyrotech e no infusor do Better With Addons, e `true` nos restantes. O ArmorPlus encaixa nos dois sentidos seja o que for que isto diga |
| `tier`        | add    | número inteiro de 0 a 4, opcional                                 | Só Extended Crafting: `1` Básica, `2` Avançada, `3` Elite, `4` Ultimate; `0`, a predefinição, encaixa em qualquer mesa grande o suficiente                                                                                                                                                                                        |
| `shape`       | remove | `shaped` ou `shapeless`, opcional                                 | Limita o remove a receitas com forma ou sem forma; sozinho remove todas as receitas dessa forma. As mesas do Extended Crafting não distinguem as duas, por isso aí registam um erro e não removem nada                                                                                                                            |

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

`extendedcrafting:compression` (Compressor) aceita `inputCount` itens por criação, e `catalyst` fica na ranhura do catalisador e é opcional: por predefinição é `extendedcrafting:material 11`, e a configuração `default_catalyst` do mod não é lida. `consumeCatalyst` tem por predefinição false. `powerCost` é o total de RF e `powerRate` o RF por tick, a predefinição da configuração quando fica de fora. Um remove por `input` também elimina as receitas que usam esse item como catalisador.

```json
{
  "bridge": "extendedcrafting:combination",
  "add": [
    { "input": "minecraft:iron_block", "pedestals": ["minecraft:redstone", "minecraft:gold_ingot"], "output": "minecraft:diamond", "cost": 10000, "perTick": 100 }
  ]
}
```

`extendedcrafting:combination` (Crafting Core) aceita `input` no núcleo e `pedestals`, uma lista de itens ou `#ore`. `cost` é o total de RF e `perTick` o RF por tick, a predefinição da configuração quando fica de fora. `cost` é um número inteiro de 0 até 9223372036854775807.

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

`avaritia:compressor` (Compressor de Neutrónio) aceita `cost`, a quantidade de itens necessária, e `ingredients`, uma lista de itens ou `#ore` de que um é necessário. `cost`, a quantidade de itens necessária, é opcional, com predefinição 300. `absolute: true` salta o fator de equilíbrio do Avaritia, e `name` é o nome da receita.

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

As pontes de máquina do Pyrotech indicam cada uma uma máquina e usam a receita dessa máquina. Só carregam quando o Pyrotech está instalado, e cada entrada aceita `name`, o nome de registo da receita.

```json
{
  "bridge": "pyrotech:stone_sawmill",
  "add": [
    { "name": "mypack:planks_sawing", "output": "minecraft:stick 0*4", "input": "minecraft:planks", "time": 100, "woodChips": 2, "tiers": true }
  ]
}
```

Com `tiers` verdadeiro e sem `blade`, a entrada é a receita da lâmina de pedra de nível 0, e os níveis 1 a 3 (as lâminas de sílex e osso, de ferro e de diamante) são acrescentados como `<name>_tier_1` a `<name>_tier_3`, cada um com o seu próprio tempo e saída. A serra de tijolo aceita as mesmas chaves e a mesma lâmina por omissão. Uma receita da serra de pedra com `inherit` vai também para a serra de tijolo, e quando `tiers` é verdadeiro só entra a sua receita de nível 0.

| Ponte                                                    | Chaves obrigatórias                                                              | Chaves opcionais, com predefinições                                                                                                                          |
| -------------------------------------------------------- | -------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `pyrotech:stone_sawmill`, `pyrotech:brick_sawmill`       | `name`, `output`, `input`, `time`, `woodChips`                                   | `blade` (um ingrediente, `pyrotech:sawmill_blade_stone:*` por omissão), `tiers` (verdadeiro ou falso), `inherit` (só na serra de pedra, verdadeiro ou falso) |
| `pyrotech:bloomery`, `pyrotech:wither_forge`             | `name`, `output`, `input`, `slagCount`, `slagItem`, `failureItems`, `anvilTiers` | `burnTimeTicks` 21600, `experience` 0, `failureChance` 0.25, `bloomYieldMin` 12, `bloomYieldMax` 15, `langKey` (um texto)                                    |
| `pyrotech:bloomery_anvil`, `pyrotech:wither_forge_anvil` | `name`, `output`, `input`, `tiers`                                               | `hits` 8, `type` `hammer`                                                                                                                                    |
| `pyrotech:soaking_pot`                                   | `name`, `output`, `input`, `fluid`, `time`                                       | `campfire` falso                                                                                                                                             |
| `pyrotech:mechanical_compacting_bin`                     | `name`, `output`, `input`, `amount`                                              | `toolUses` `[4,3,2,1]`                                                                                                                                       |

`failureItems` é uma lista de objetos, cada um com `itemStack` e `weight`. Os valores por omissão de `hits`, 8, na bigorna, e de `toolUses`, `[4,3,2,1]`, no compacting bin, são as predefinições de configuração do Pyrotech, escritas na ponte. Uma configuração alterada não é seguida, por isso defina o valor na entrada quando um pack precisar de outro.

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

`types` lista os almofarizes que recebem a receita: `wood`, `stone`, `iron`, `diamond`, `gold`, `obsidian` ou `emerald`. `output` é um item e `duration` um número inteiro, 1 ou mais. `secondaryOutput` é um segundo item opcional e `secondaryChance` a sua probabilidade, de 0 a 1, por omissão 1.0. `inputs` é de um a oito itens ou nomes `#ore`. Um `remove` por `input` ou `output` tira a receita de todos os tipos de almofariz que a têm; `output` também coincide com a saída secundária.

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

`time` é 1 ou mais e `power` 1 ou mais, nas unidades próprias do mod. `inputs` é uma lista de itens ou nomes `#ore`, `fluidInputs` uma lista de fluidos com uma quantidade opcional em milibaldes (1000 quando omitida). `outputs` é uma lista cujas entradas são um item ou um objeto com `item` e `chance` (0 a 1, por omissão 1), e `fluidOutputs` uma lista de fluidos. Uma entrada precisa de pelo menos um input de qualquer tipo e de pelo menos um output de qualquer tipo. `outputSize` é opcional, 0 ou mais, e limita o número de outputs; 0 ou ausente não define limite. Um `remove` por `input` ou `output` funciona; `{ "all": true }` não, pois estas pontes usam um adaptador. Cada máquina verifica as suas próprias contagens de entradas e saídas, como o GroovyScript faz: o arc furnace aceita 11 escotilhas e o precision assembler 6, e a plate press aceita apenas blocos como entradas.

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

`reversible` é falso por omissão. `outputs` de um dissolver é um objeto escrito como na tabela de tipos acima: `groups`, uma lista de objetos com `items` (uma lista de itens) e `probability` (por omissão 1.0), mais `relativeProbability` (por omissão false) e `rolls` (por omissão 1). Um dissolver só se remove por `input`.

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

`arcanearchives:gem_cutting_table` só carrega quando o Arcane Archives está instalado e usa o adaptador `arcanearchives_native`.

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

A entrada tem uma só chave, `recipe`, um objeto com `name` (um texto), `result` (um item) e `ingredients`, uma lista de objetos que têm cada um um `stack`: um item ou um nome `#ore`, com um `* quantidade` opcional, como `"#gemDiamond * 2"`. O `refresh` da ponte remove uma receita pelo seu `name` antes de o RDPL repor a lista na recarga. Um `name` sem dois-pontos usa o espaço de nomes `arcanearchives`, e um `name` com espaço de nomes próprio mantém o seu; um nome repetido é recusado. Um `remove` vai por `input`, que coincide com as stacks dos ingredientes, ou por `output`.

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

Um `remove` vai por `input`, que coincide com os ingredientes do ritual, e `arcaneworld:ritual_create_item` aceita também `output`. `arcaneworld:ritual_command` só acrescenta. Um ritual acrescentado é retirado de novo na recarga.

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

| Ponte                     | Chaves                                                              |
| ------------------------- | ------------------------------------------------------------------- |
| `atum:kiln`               | `name`, `input`, `output`, `experience?` (um número, 0 por omissão) |
| `atum:kiln_ore`           | `name`, `input` (um nome de minério), `output`, `experience?`       |
| `atum:quern`              | `name`, `input`, `output`, `rotations` (um número inteiro)          |
| `atum:quern_ore`          | `name`, `input` (um nome de minério), `output`, `rotations`         |
| `atum:spinning_wheel`     | `name`, `input`, `output`, `rotations`                              |
| `atum:spinning_wheel_ore` | `name`, `input` (um nome de minério), `output`, `rotations`         |

As pontes `_ore` aceitam como texto de `input` um nome do dicionário de minérios, como `ingotIron`, e partilham a lista da sua ponte simples; ambos os tipos são lidos e removidos por `input` e `output`.

### The Aurorian

As pontes do The Aurorian só carregam quando The Aurorian está instalado.

```json
{
  "bridge": "theaurorian:moonlight_forge",
  "add": [
    { "input1": "minecraft:iron_ingot", "input2": "minecraft:coal", "output": "minecraft:diamond" }
  ]
}
```

| Ponte                         | Chaves                       |
| ----------------------------- | ---------------------------- |
| `theaurorian:moonlight_forge` | `input1`, `input2`, `output` |
| `theaurorian:scrapper`        | `input`, `output`            |

Cada uma de `input1`, `input2` e `input` é um item ou um nome de minério `#` e tem de coincidir com pelo menos um item. `output` é um item. Todas as chaves são obrigatórias, e nenhuma chave é opcional em nenhuma das duas pontes.

`theaurorian:moonlight_forge` acrescenta uma receita por cada par de stacks coincidentes com `input1` e `input2`. `theaurorian:scrapper` acrescenta uma receita por cada stack coincidente com `input`.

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

| Ponte                                  | Chaves                                    |
| -------------------------------------- | ----------------------------------------- |
| `betterwithaddons:drying_box`          | `input`, `output`                         |
| `betterwithaddons:soaking_box`         | `input`, `output`                         |
| `betterwithaddons:tatara`              | `input`, `output`                         |
| `betterwithaddons:fire_net`            | `outputs`, `input`, `sand?`               |
| `betterwithaddons:sand_net`            | `outputs`, `input`, `sand?`               |
| `betterwithaddons:water_net`           | `outputs`, `input`, `sand?`               |
| `betterwithaddons:infuser`             | `recipe`, `spirits`                       |
| `betterwithaddons:transmutation`       | `input`, `spirits`, `output`              |
| `betterwithaddons:packing`             | `output`, `jeiOutput?`, `input`           |
| `betterwithaddons:spindle`             | `outputs`, `input`, `consumesSpindle`     |
| `betterwithaddons:lure_tree`           | `stack`, `amount`                         |
| `betterwithaddons:lure_tree_blacklist` | `entity` (um nome de registo de entidade) |
| `betterwithaddons:rotting`             | `match`, `time?`, `baseName?`, `rotted?`  |

`input` é um item, um nome `#ore` ou itens unidos por `|`. `outputs` é uma lista de itens. `spirits`, `sand`, `amount` e `time` são números inteiros, e `consumesSpindle` é true ou false. `recipe` do infuser é uma receita de criação no formato partilhado do tipo `crafting`. `output` de `betterwithaddons:packing` é um estado de bloco, um nome de bloco com propriedades opcionais como em `minecraft:stone[variant=granite]`, e `jeiOutput` é um item mostrado no JEI. `betterwithaddons:lure_tree` não tem output, por isso um `remove` nomeia a comida como `input`. `betterwithaddons:rotting` aceita `match` como o item que apodrece, `baseName` como um nome para a fase de apodrecimento e `rotted` como o item em que se transforma. Se forem omitidos, `time` é o valor predefinido da configuração, 72000, que uma configuração alterada não segue, `baseName` é `food` e `rotted` é `betterwithaddons:rotten_food`. `betterwithaddons:lure_tree_blacklist` acrescenta uma entidade à lista negra da árvore isca, e um `remove` nomeia a entidade como `input` pelo nome da sua classe.

### Better With Mods

As pontes do Better With Mods só carregam quando o Better With Mods está instalado.

```json
{
  "bridge": "betterwithmods:cauldron",
  "add": [
    { "input": ["#ingotIron*2", "minecraft:gunpowder"], "output": ["mypack:red_mash"], "heat": 2, "priority": 2 }
  ]
}
```

| Ponte                           | Chaves                                                                                                                                                     |
| ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `betterwithmods:cauldron`       | `input` (lista de ingredientes contados), `output` (lista de itens), `heat?` (número inteiro), `ignoreHeat?` (true ou false), `priority?` (número inteiro) |
| `betterwithmods:crucible`       | `input` (lista de ingredientes contados), `output` (lista de itens), `heat?` (número inteiro), `ignoreHeat?` (true ou false), `priority?` (número inteiro) |
| `betterwithmods:heat`           | `input` (ingrediente de bloco), `heat` (número inteiro)                                                                                                    |
| `betterwithmods:hopper`         | `name` (texto), `input` (ingrediente contado), `output?` (lista de itens), `inWorldItemOutput?` (lista de itens)                                           |
| `betterwithmods:hopper_filters` | `name` (texto), `filter` (ingrediente), `filtered?` (lista de ingredientes)                                                                                |
| `betterwithmods:kiln`           | `input` (ingrediente de bloco), `output` (lista de itens), `heat?` (número inteiro), `ignoreHeat?` (true ou false)                                         |
| `betterwithmods:mill`           | `input` (lista de ingredientes contados), `output` (lista de itens), `sound?` (texto), `ticks?` (número inteiro), `priority?` (número inteiro)             |
| `betterwithmods:saw`            | `input` (ingrediente de bloco), `output` (lista de itens)                                                                                                  |
| `betterwithmods:turntable`      | `input` (ingrediente de bloco), `output?` (lista de itens), `outputBlock?` (estado de bloco), `rotations?` (número inteiro)                                |

Um ingrediente de bloco é um objeto com a chave `ingredient`, `{ "ingredient": "#ore" }` ou `{ "ingredient": "mod:item meta" }`. O kiln, o saw, o turntable e o heat aceitam-no. Um nome de minério num ingrediente de bloco é lido para as suas pilhas quando a ponte é construída.

Um ingrediente contado é `#ore*N` ou `mod:item meta*N`. O número depois de `*` é 1 quando é omitido. O cauldron, o crucible, o mill e o hopper aceitam-no.

`heat` tem 1 por predefinição, `ignoreHeat` é false e `priority` é 1 no cauldron e no crucible. O `heat` e o `ignoreHeat` do kiln têm as mesmas predefinições. No mill, `ticks` e `priority` são 1 por predefinição, e `sound` só se aplica quando é dado. O `outputBlock` do turntable é `minecraft:air` e `rotations` é 1. O `output` do turntable, e o `output` e o `inWorldItemOutput` do hopper, são por predefinição uma lista vazia, tal como a lista `filtered` de um filtro de hopper. O `name` de um filtro de hopper não tem predefinição e continua obrigatório.

Uma entrada `remove` aceita `input`, `output` ou `all`, como nas outras pontes. O heat e o filtro de hopper aceitam só `input` e `all`. No hopper, `input` corresponde às entradas e `output` corresponde à inserção e às saídas no mundo. No filtro de hopper, `input` corresponde ao nome, ao filtro ou aos itens filtrados. Remover do kiln, do saw ou do turntable limpa também a cache de receitas dessa máquina.

A bigorna do Better With Mods (`betterwithmods:anvil`) está documentada em Mesas de criação.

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

| Ponte                                   | Chaves                                                                                                |
| --------------------------------------- | ----------------------------------------------------------------------------------------------------- |
| `thebetweenlands:animator`              | `input`, `fuel`, `life`, `result?`, `lootTable?`, `entity?`, `render?`                                |
| `thebetweenlands:compost`               | `amount`, `time`, `input`                                                                             |
| `thebetweenlands:crab_pot_bubbler`      | `output`, `input`                                                                                     |
| `thebetweenlands:crab_pot_silt`         | `output`, `input`                                                                                     |
| `thebetweenlands:druid_altar`           | `input1`, `input2`, `input3`, `input4`, `output`                                                      |
| `thebetweenlands:pestle_mortar`         | `output`, `input`                                                                                     |
| `thebetweenlands:purifier`              | `output`, `input`                                                                                     |
| `thebetweenlands:smoking_rack`          | `output`, `time?`, `input`                                                                            |
| `thebetweenlands:steeping_pot`          | `output`, `fluid`, `input`, uma lista de itens                                                        |
| `thebetweenlands:steeping_pot_fluid`    | `fluidOutput`, `fluid`, `input` (uma lista de itens), `meta?` (um número inteiro, 0 por predefinição) |
| `thebetweenlands:steeping_pot_accepted` | `stack` (um item que o pote aceita)                                                                   |

Todos os itens se escrevem como `stack`; `fluid` é um fluido com uma quantidade opcional. `amount`, `fuel`, `life` e `time` são números inteiros. O `time` do smoking rack é opcional, 1 por predefinição, e o animator aceita um de `result`, `lootTable` ou `entity`. O animator remove-se por `input` ou `result`, ou por `output` como `#<id da tabela de saque>` para a sua tabela de saque, ou como `#<id de registo da entidade>`, como `#minecraft:zombie`, para a sua entidade. A ponte de compost remove-se só por `input`, e as outras por `input` ou `output`.

A ponte `thebetweenlands:steeping_pot` deixa escapar os itens que aceita ao recarregar. `thebetweenlands:steeping_pot_accepted` e `thebetweenlands:steeping_pot_fluid` substituem essa parte: a primeira acrescenta os itens aceites, uma `stack` por entrada, e a segunda acrescenta a receita de fluido. Uma entrada `remove` de `steeping_pot_accepted` corresponde por `stack`, e `all` ao nível do ficheiro limpa todos os itens aceites.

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
- O `constellation` da transmutação de luz, também na ponte de bloco, aceita só constelações maiores.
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

| Ponte                                       | Máquina                                           | Chaves da entrada                                                                                                                                                                                                                                                                    |
| ------------------------------------------- | ------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `astralsorcery:altar`                       | Altar de luz estelar (adaptador)                  | `tier`, um de `discovery`, `attunement`, `constellation` ou `trait`; `id`; `output`; `rows`; `key`; `outer`, opcional; `starlight`, opcional, 1 por predefinição e limitado ao máximo do nível; `constellation`, opcional; `attunement_slots`, `constellation_slots` e `trait_slots` |
| `astralsorcery:chalice_interaction`         | Interação de líquidos do cálice                   | `probability`, opcional, um número inteiro, 1 por predefinição; `fluid1` e `fluid2`, nomes de fluido; `action`, um objeto com `chance1` e `chance2`, ambos opcionais, 1.0 por predefinição, e `result`                                                                               |
| `astralsorcery:fountain`                    | Fonte                                             | `fluid`, um nome de fluido; `rarity`, um inteiro; `guaranteedAmount`, um inteiro; `additionalRandomAmount`, um inteiro                                                                                                                                                               |
| `astralsorcery:grindstone`                  | Mó                                                | `recipe`, um objeto com `input`, um item, ou `inputOre`, um objeto com `ore`, um nome do dicionário de minérios; `output`, um item; `chance`, um inteiro; `doubleChance`, um número                                                                                                  |
| `astralsorcery:infusion`                    | Infusão de luz estelar                            | `output`, um item; `input`, um item; `consumptionChance`, opcional, um número, 0.05 por predefinição; `chalices`, opcional, `true` ou `false`, `true` por predefinição                                                                                                               |
| `astralsorcery:infusion_low`                | Infusão de baixo consumo                          | `output`, um item; `input`, um item; `consumptionChance`, opcional, um número, 0.05 por predefinição; `chalices`, opcional, `true` ou `false`, `true` por predefinição                                                                                                               |
| `astralsorcery:light_transmutation`         | Transmutação de luz                               | `transmutation`, um objeto com `input`, um estado de bloco; `output`, um estado de bloco; `cost`, um número; `constellation`, opcional, o nome de uma constelação maior                                                                                                              |
| `astralsorcery:light_transmutation_block`   | Transmutação de luz, entrada de bloco             | `input`, um bloco; `output`, um estado de bloco; `inputDisplay`, uma stack; `outputDisplay?`, uma stack, `empty` por predefinição; `cost`, um número; `constellation?`, o nome de uma constelação maior                                                                              |
| `astralsorcery:lightwell`                   | Poço de luz                                       | `catalyst`, um item; `fluid`, um nome de fluido; `productionMultiplier` e `shatterMultiplier`, números; `color`, um objeto com `rgb`                                                                                                                                                 |
| `astralsorcery:lightwell_nocolor`           | Poço de luz sem cor                               | As chaves de `astralsorcery:lightwell`, sem `color`                                                                                                                                                                                                                                  |
| `astralsorcery:constellation_map_effect`    | Efeito do mapa de constelações (adaptador)        | `constellation`; `enchantments`, uma lista de `enchantment`, `min`, `max` e `ignoreCompatibility`, opcional; `potions`, uma lista de `potion`, `min` e `max`                                                                                                                         |
| `astralsorcery:aevitas_ore_perk`            | Perk de minério do Aevitas (adaptador)            | `ore`; `weight`, um inteiro                                                                                                                                                                                                                                                          |
| `astralsorcery:mineralis_ritual`            | Ritual do Mineralis (adaptador)                   | `ore`; `weight`, um inteiro                                                                                                                                                                                                                                                          |
| `astralsorcery:treasure_shrine`             | Santuário do tesouro (adaptador)                  | `ore`; `weight`, um inteiro                                                                                                                                                                                                                                                          |
| `astralsorcery:perk_void_trash_replacement` | Perk de substituição do lixo do vazio (adaptador) | `ore`; `weight`, um inteiro                                                                                                                                                                                                                                                          |
| `astralsorcery:research`                    | Nós de investigação (adaptador)                   | ver Investigação do Astral Sorcery                                                                                                                                                                                                                                                   |
| `astralsorcery:constellation`               | Constelações e itens de assinatura (adaptador)    | ver Constelações do Astral Sorcery                                                                                                                                                                                                                                                   |
| `astralsorcery:perk_tree`                   | Árvore de perks (adaptador)                       | ver Árvore de perks do Astral Sorcery                                                                                                                                                                                                                                                |
| `astralsorcery:stage_level_cap`             | Limite de nível de perk por fase de jogo          | `stage`, o nome de uma fase de jogo; `levelCap`, um inteiro de 1 a 100                                                                                                                                                                                                               |
| `astralsorcery:stage_constellation`         | Descoberta de constelação por fase de jogo        | `stage`, o nome de uma fase de jogo; `constellation`, o nome completo da constelação, por exemplo `astralsorcery.constellation.discidia`                                                                                                                                             |

O grindstone aceita `input` ou `inputOre` no seu `recipe`; com `inputOre` cada item dessa entrada do dicionário de minérios é moído. `astralsorcery:stage_level_cap` e `astralsorcery:stage_constellation` precisam do Astral Sorcery, do CraftTweaker e do Game Stages em conjunto, porque o mod só os lê nesse caso. Um limite de nível restringe o nível de perk de um jogador enquanto ele tem a fase. Uma constelação com pelo menos uma fase listada só pode ser descoberta por um jogador que tenha uma das suas fases, e uma sem nenhuma fica aberta a todos.

`astralsorcery:light_transmutation_block` é a transmutação de luz para uma entrada de bloco. `inputDisplay` é obrigatório, porque o mod falha numa entrada de bloco com um display vazio. `astralsorcery:lightwell_nocolor` aceita as chaves do poço de luz sem `color` e não regista cor, tal como o GroovyScript. Tal como em `astralsorcery:light_transmutation`, `constellation` aceita só constelações maiores.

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

### Bewitchment

As pontes do Bewitchment só carregam quando o Bewitchment está instalado. O forno recebe um stack como entrada, e não um nome de minério.

```json
{
  "bridge": "bewitchment:oven",
  "add": [
    { "name": "mypack:bone_oven", "input": "minecraft:bone", "output": "minecraft:stick", "byproduct": "minecraft:flint", "chance": 0.5, "requiresJar": false }
  ]
}
```

| Ponte                        | Chaves                                                                                                                                                                                                                                                              |
| ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bewitchment:altar_upgrade`  | `type`, `state` ou `item`, `gain?`, `multiplier?`                                                                                                                                                                                                                   |
| `bewitchment:athame_loot`    | `entity` (um predicado de entidade), `loot` (uma lista de stacks)                                                                                                                                                                                                   |
| `bewitchment:brew`           | `name`, `input` (um ingrediente), `output?` (um stack), `effect` (um objeto: `potion`, `duration`, `amplifier`), `outputCheck?` (um ingrediente, que precisa de `output`)                                                                                           |
| `bewitchment:cauldron`       | `name`, `input` (uma lista de ingredientes), `output` (uma lista de stacks)                                                                                                                                                                                         |
| `bewitchment:curse`          | (só remoção)                                                                                                                                                                                                                                                        |
| `bewitchment:distillery`     | `name`, `input` (uma lista de ingredientes), `output` (uma lista de stacks)                                                                                                                                                                                         |
| `bewitchment:fortune`        | (só remoção)                                                                                                                                                                                                                                                        |
| `bewitchment:frostfire`      | `name`, `input` (um ingrediente), `output` (um stack)                                                                                                                                                                                                               |
| `bewitchment:incense`        | `name`, `input` (uma lista de ingredientes), `effects` (uma lista de poções), `time` (um número inteiro acima de 0)                                                                                                                                                 |
| `bewitchment:oven`           | `name`, `input` (um stack), `output` (um stack), `byproduct?` (um stack, `empty` por predefinição), `chance?` (um número), `requiresJar?` (true ou false, false por predefinição)                                                                                   |
| `bewitchment:pet`            | `entity` (um nome de registo de entidade)                                                                                                                                                                                                                           |
| `bewitchment:ritual`         | `name`, `input` (uma lista de ingredientes), `sacrifice?` (um predicado de entidade), `output` (uma lista de stacks), `remote?` (true ou false), `time`, `startingPower`, `runningPower`, `small` (números inteiros acima de 0), `medium`, `big` (números inteiros) |
| `bewitchment:sigil`          | `name`, `input` (uma lista de ingredientes), `output` (um stack)                                                                                                                                                                                                    |
| `bewitchment:spinning_wheel` | `name`, `input` (uma lista de ingredientes), `output` (uma lista de stacks)                                                                                                                                                                                         |

A ponte `altar_upgrade` é uma ponte de adaptador. `type` é `cup`, `pentacle`, `sword` ou `wand`, e cada entrada toma exatamente um de `state`, um estado de bloco, ou `item`, um item ou nome de minério. `gain` é um número inteiro e `multiplier` um número qualquer, com decimais e negativos incluídos; ambos são 0 quando ficam de fora. Um `remove` por `output` nomeia o tipo de melhoria, como `cup`, e retira todas as melhorias desse tipo. `curse` e `fortune` só removem o que a lista já tem.

Um brew remove-se por `input`, que também corresponde ao nome de registo da poção, como `minecraft:strength`. Um incenso remove-se por `input` como `#potion:<nome da poção>`, como `#potion:minecraft:haste`. Um ritual sem output escreve-se com `"output": []`, uma lista vazia.

### Blood Arsenal

As pontes do Blood Arsenal só carregam quando o Blood Arsenal está instalado.

```json
{
  "bridge": "bloodarsenal:sanguine_infusion",
  "add": [
    { "output": "mypack:ruby_dust", "cost": 500, "infuse": "minecraft:redstone", "inputs": [{ "left": "minecraft:gold_ingot", "right": 2 }] }
  ]
}
```

| Ponte                             | Chaves                                                                                                                                                            |
| --------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bloodarsenal:sanguine_blacklist` | `class` (um nome de classe)                                                                                                                                       |
| `bloodarsenal:sanguine_infusion`  | `output` (um stack), `cost?` (um número inteiro, 0 por predefinição), `infuse` (um stack), `inputs` (uma lista de pares)                                          |
| `bloodarsenal:sanguine_modifier`  | `cost?` (um número inteiro, 0 por predefinição), `modifier` (um texto), `levelMultiplier?` (um número inteiro, 0 por predefinição), `inputs` (uma lista de pares) |

Cada par em `inputs` é um objeto com `left`, um ingrediente, e `right`, um número inteiro. `left` pode também ser um nome de minério com `#`, itens unidos por `|` (conta o primeiro), ou `filter:<item, a|b ou #ore>`, que toma `right` 0. A `class` da lista negra é um nome de classe completo, procurado pelo nome.

### Blood Magic

As pontes do Blood Magic só carregam quando o Blood Magic está instalado.

```json
{
  "bridge": "bloodmagic:blood_altar",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "mypack:blood_gold", "minimumTier": 1, "syphon": 500, "consumeRate": 10, "drainRate": 5 }
  ]
}
```

| Ponte                               | Chaves                                                                                                                                                                                                                                        |
| ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bloodmagic:alchemy_array`          | `input` (um ingrediente), `catalyst` (um ingrediente), `output` (um stack), `texture?` (um texto)                                                                                                                                             |
| `bloodmagic:alchemy_array_catalyst` | (só remoção)                                                                                                                                                                                                                                  |
| `bloodmagic:alchemy_table`          | `inputs` (uma lista de ingredientes), `output` (um stack), `syphon?`, `ticks`, `minimumTier?` (números inteiros; syphon e minimumTier 0 por predefinição)                                                                                     |
| `bloodmagic:blood_altar`            | `input` (um ingrediente), `output` (um stack), `minimumTier?`, `syphon?`, `consumeRate?`, `drainRate?` (números inteiros, 0 por predefinição)                                                                                                 |
| `bloodmagic:meteor`                 | `catalyst` (um stack), `components` (uma lista de objetos), `explosionStrength?` (um número, 0 por predefinição), `radius` (um número inteiro), `cost?` (um número inteiro, definido depois de o meteoro ser feito, 1000000 por predefinição) |
| `bloodmagic:sacrificial`            | `entity` (um texto), `value` (um número inteiro)                                                                                                                                                                                              |
| `bloodmagic:tartaric_forge`         | `inputs` (uma lista de ingredientes), `output` (um stack), `minimumSouls?`, `soulDrain?` (números, 0 por predefinição)                                                                                                                        |
| `bloodmagic:tranquility_block`      | `block` (um bloco), `tranquility` (um objeto: `type`, um nome de tipo de tranquilidade, e `value`, um número)                                                                                                                                 |
| `bloodmagic:tranquility`            | `state` (um estado de bloco), `type` (um texto), `value` (um número)                                                                                                                                                                          |

Cada entrada de `components` num meteoro é um objeto com `weight`, um número inteiro, e `oreName`, um nome do dicionário de minérios. O `cost` do meteoro não faz parte do seu construtor; o RDPL define-o no meteoro depois de este ser construído. A chave `entity` de `sacrificial` é o nome da entidade sem o seu namespace. Uma remoção de sacrificial por input toma a entidade como `#minecraft:villager`; um nome simples já não corresponde. `alchemy_array` remove só por input, `alchemy_array_catalyst` remove pelo seu catalisador, e `tranquility_block` acrescenta o valor a todos os estados do bloco.

`bloodmagic:alchemy_array_catalyst` não tem entradas de acréscimo. Uma entrada `remove` corresponde ao catalisador por `input`. `bloodmagic:tranquility_block` define o valor de tranquilidade de todos os estados de `block`.

### Botania Tweaks

As pontes do Botania Tweaks só carregam quando o Botania Tweaks está instalado. O construtor de aglomeração e as páginas de aglomeração passam pelo adaptador `botania_native`, por isso os seus ficheiros de ponte nomeiam uma `machine`.

```json
{
  "bridge": "botaniatweaks:agglomeration",
  "add": [
    { "inputs": ["minecraft:diamond", "#gemEmerald"], "output": "mypack:agglomerated_gem", "mana": 5000, "colorStart": 0, "colorEnd": 16777215, "center": "minecraft:diamond_block", "edge": "minecraft:emerald_block", "corner": "minecraft:lapis_block" }
  ]
}
```

```json
{
  "bridge": "botaniatweaks:agglomeration_multiblock",
  "add": [
    { "inputs": ["minecraft:flint"], "output": "minecraft:diamond", "mana": 4242, "checker": { "five": "minecraft:stone", "four": "minecraft:cobblestone" }, "allReplacement": "minecraft:air" }
  ]
}
```

```json
{
  "bridge": "botaniatweaks:agglomeration_page",
  "add": [
    { "entry": "botania.entry.terrasteel", "name": "mypack.page", "inputs": ["minecraft:flint"], "output": "minecraft:prismarine_shard" }
  ]
}
```

| Ponte                                    | Chaves                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `botaniatweaks:agglomeration_multiblock` | `inputs` (itens ou nomes `#ore`), `output` (um item), `mana?`, `colorStart?`, `colorEnd?` (mana 500000 e pelo menos 1, cores 255 e 65280 por predefinição); o multibloco como `center`, `edge`, `corner`, ou `all`, ou `checker` (um objeto com `five` para o centro e os cantos e `four` para as arestas), numa das três formas, que fica de fora para livingrock no centro, bloco de lápis-lazúli nas arestas e livingrock nos cantos; o substituto como `centerReplacement`, `edgeReplacement`, `cornerReplacement` (os que ficam de fora), ou `allReplacement`, ou `checkerReplacement`. Um bloco é `<mod>:<bloco>` com um `:<meta>` opcional |
| `botaniatweaks:agglomeration_page`       | `entry`, o nome da entrada do Lexicon; `name`; `index?` (predefinição depois da última página); e as mesmas chaves de receita de `botaniatweaks:agglomeration_multiblock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `botaniatweaks:agglomeration`            | `inputs` (uma lista de ingredientes), `output` (um stack), `mana?`, `colorStart?`, `colorEnd?` (números inteiros; mana 500000 por predefinição e pelo menos 1, as cores 0), `center`, `edge`, `corner` (estados de bloco), `centerReplacement?`, `edgeReplacement?`, `cornerReplacement?` (estados de bloco)                                                                                                                                                                                                                                                                                                                                      |

As três chaves `Replacement` são estados de bloco que ficam de fora por predefinição. Uma remoção por input toma `#center:<bloco>`, `#edge:<bloco>` ou `#corner:<bloco>`, cada um com um `:<meta>` opcional. `inputs` aceita itens ou nomes de minério, como o tipo `ingredient` faz. Uma remoção em `botaniatweaks:agglomeration` também toma `#mana:<quantidade>` e `#centerReplacement:<bloco>`, `#edgeReplacement:<bloco>` e `#cornerReplacement:<bloco>`, e com `"exact": true` corresponde à receita inteira, como a remoção do CraftTweaker, que ignora as cores. Para consumir um bloco quando a receita termina (`consumeCenter` do CraftTweaker), dê ao substituto `minecraft:air`. As pontes `agglomeration_multiblock` e `agglomeration_page` removem pelos seus itens de input e output; uma remoção na ponte de páginas toma `#<nome da entrada>` ou o nome da página, e também retira o mapeamento do Lexicon desse item.

### Botanic Additions

As pontes do Botanic Additions só carregam quando o Botanic Additions está instalado.

```json
{
  "bridge": "botanicadds:gaia_plate",
  "add": [
    { "output": "minecraft:diamond", "mana": 10000, "inputs": ["minecraft:emerald", "#gemLapis"] }
  ]
}
```

| Ponte                    | Chaves                                                                                                                |
| ------------------------ | --------------------------------------------------------------------------------------------------------------------- |
| `botanicadds:gaia_plate` | `output` (um stack), `mana?` (um número inteiro acima de 0, 1 por predefinição), `inputs` (uma lista de ingredientes) |

A lista `inputs` aceita itens ou nomes de minério, como o tipo `ingredient` faz.

### Calculator

As pontes do Calculator só carregam quando o Calculator está instalado. Cada máquina recebe as chaves do seu próprio tipo, e cada ponte nomeia a sua máquina através do adaptador.

```json
{
  "bridge": "calculator:calculator",
  "add": [
    { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:iron_alloy"] }
  ]
}
```

| Ponte                              | Chaves                                                                                 |
| ---------------------------------- | -------------------------------------------------------------------------------------- |
| `calculator:algorithm_separator`   | `inputs` (1 item ou nome de minério), `outputs` (2 itens)                              |
| `calculator:analysing_chamber`     | `slot`, `location` (números inteiros), `output` (um stack)                             |
| `calculator:atomic_calculator`     | `inputs` (3 itens ou nomes de minério), `outputs` (1 item)                             |
| `calculator:calculator`            | `inputs` (2 itens ou nomes de minério), `outputs` (1 item)                             |
| `calculator:conductor_mast`        | `input` (um item ou nome de minério), `value` (um número inteiro), `output` (um stack) |
| `calculator:extraction_chamber`    | `input` (um item ou nome de minério), `output` (um stack), `damaged?` (true ou false)  |
| `calculator:fabrication_chamber`   | `inputs` (uma lista de placas de circuito), `output` (um stack)                        |
| `calculator:flawless_calculator`   | `inputs` (4 itens ou nomes de minério), `outputs` (1 item)                             |
| `calculator:glowstone_extractor`   | `input` (um item ou nome de minério), `value` (um número inteiro)                      |
| `calculator:health_processor`      | `input` (um item ou nome de minério), `value` (um número inteiro)                      |
| `calculator:precision_chamber`     | `inputs` (1 item ou nome de minério), `outputs` (2 itens)                              |
| `calculator:processing_chamber`    | `inputs` (1 item ou nome de minério), `outputs` (1 item)                               |
| `calculator:reassembly_chamber`    | `inputs` (1 item ou nome de minério), `outputs` (1 item)                               |
| `calculator:redstone_extractor`    | `input` (um item ou nome de minério), `value` (um número inteiro)                      |
| `calculator:restoration_chamber`   | `inputs` (1 item ou nome de minério), `outputs` (1 item)                               |
| `calculator:scientific_calculator` | `inputs` (2 itens ou nomes de minério), `outputs` (1 item)                             |
| `calculator:starch_extractor`      | `input` (um item ou nome de minério), `value` (um número inteiro)                      |
| `calculator:stone_separator`       | `inputs` (1 item ou nome de minério), `outputs` (2 itens)                              |

As listas `inputs` e `outputs` escrevem-se como texto: um nome de item, ou um nome de minério com um `#` à frente para uma entrada. Uma entrada de item pode terminar em SNBT, como em `calculator:circuitboard:8 {Stable:0,Analysed:1}`. `damaged` na câmara de extração é um valor verdadeiro ou falso, e os outros números inteiros lêem-se como estão escritos.

### Compact Machines

A ponte do Compact Machines só carrega quando o Compact Machines está instalado. Acrescenta às receitas de miniaturização.

```json
{
  "bridge": "compactmachines3:miniaturization",
  "add": [
    { "name": "mypack:stone_cell", "input": "minecraft:stone", "output": "mypack:miniature_stone", "shape": [["XX", "X "]], "keys": { "X": { "state": "minecraft:stone" } } }
  ]
}
```

| Ponte                              | Chaves                                                                                                                                                                                                   |
| ---------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `compactmachines3:miniaturization` | `name?`, `input` (um item), `output` (um item), `symmetrical?` (um marcador), `ticks?` (um número inteiro, 100 por predefinição), `shape` (uma lista de camadas), `keys` (um objeto de objetos de chave) |

Cada camada de `shape` é uma lista de linhas de texto, e cada carácter de uma linha é uma posição. Um espaço ou `_` é ar. Cada letra em `keys` é um objeto com `state`, um bloco como `modid:name` ou `modid:name:meta`, e os opcionais `ignoreMeta`, `nbt` (NBT escrito como texto) e `reference` (um item). Uma receita sem nome recebe `rdpl:autogenerated_<n>`, o primeiro número livre. O nome tem de ser único entre as receitas de miniaturização.

### Cyclic

As pontes do Cyclic só carregam quando o Cyclic está instalado.

```json
{
  "bridge": "cyclic:packager",
  "add": [
    { "output": "mypack:packed_coal", "inputs": ["minecraft:coal", "minecraft:coal"] }
  ]
}
```

| Ponte               | Chaves                                                                                                                                        |
| ------------------- | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `cyclic:dehydrator` | `input` (um stack), `output` (um stack), `time?` (um número inteiro, 10 por predefinição), `water?` (um número inteiro, 100 por predefinição) |
| `cyclic:hydrator`   | `inputs` (uma lista de stacks), `output` (um stack), `water?` (um número inteiro, 25 por predefinição)                                        |
| `cyclic:melter`     | `inputs` (uma lista de stacks), `fluidName` (um texto), `amount` (um número inteiro)                                                          |
| `cyclic:packager`   | `output` (um stack), `inputs` (uma lista de stacks)                                                                                           |
| `cyclic:solidifier` | `inputs` (uma lista de stacks), `output` (um stack), `fluidName` (um texto), `amount` (um número inteiro)                                     |

A chave `fluidName` é um nome de fluido, e `amount` é o fluido em milibaldes. Um nome de fluido desconhecido salta a entrada e regista um erro. As chaves `water` e `time` ficam de fora por predefinição, por isso aplicam-se os valores da tabela.

### Erebus

As pontes do Erebus só carregam quando o Erebus está instalado. A ponte de material do composteiro é uma ponte de adaptador.

```json
{
  "bridge": "erebus:offering_altar",
  "add": [
    { "output": "mypack:cursed_gem", "inputs": ["minecraft:bone", "#gemEmerald"] }
  ]
}
```

| Ponte                        | Chaves                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `erebus:composter_blacklist` | `item` (um stack)                                                                                                                                                                                                                                                                                                                                                                   |
| `erebus:composter_material`  | `material` (um de `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`) |
| `erebus:composter_registry`  | `item` (um stack)                                                                                                                                                                                                                                                                                                                                                                   |
| `erebus:offering_altar`      | `output` (um stack), `inputs` (uma lista de ingredientes)                                                                                                                                                                                                                                                                                                                           |
| `erebus:smoothie`            | `output` (um stack), `container` (um stack), `fluids` (uma lista de fluidos), `inputs` (uma lista de ingredientes)                                                                                                                                                                                                                                                                  |

A chave `material` de `composter_material` nomeia um material vanilla, um dos nomes acima, que o composteiro acrescenta à sua lista. Um material que a lista já tem não é acrescentado duas vezes. Uma remoção de smoothie por input usa `#container:<item>` para corresponder ao recipiente.

### EssentialCraft

As pontes do EssentialCraft só carregam quando o EssentialCraft está instalado. As pontes de troca com demónios, de runa do vento, de mesa do mágico e de câmara radiante são pontes de adaptador.

```json
{
  "bridge": "essentialcraft:magician_table",
  "add": [
    { "inputs": ["minecraft:diamond", "minecraft:gold_ingot"], "output": "mypack:arcane_ingot", "mru": 2000 }
  ]
}
```

| Ponte                               | Chaves                                                                                                                                                                                                              |
| ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `essentialcraft:demon_trade`        | `item` (um stack) ou `entity` (um nome de registo), exatamente um dos dois                                                                                                                                          |
| `essentialcraft:magician_table`     | `inputs` (uma lista de ingredientes), `output` (um stack), `mru` (um número inteiro)                                                                                                                                |
| `essentialcraft:magmatic_smeltery`  | `ore` (um texto), `output` (um texto), `color`, `amount?` (números inteiros, amount 1 por predefinição)                                                                                                             |
| `essentialcraft:mithriline_furnace` | `input` (um ingrediente), `output` (um stack), `espe` (um número), `count?` (um número inteiro, 1 por predefinição)                                                                                                 |
| `essentialcraft:radiating_chamber`  | `inputs` (uma lista de ingredientes), `output` (um stack), `mru` (um número inteiro), `upper?`, `lower?` (números de 0 a 2, 2.0 e 0.0 por predefinição), `modifier?` (um número, 1.0 ou mais, 1.0 por predefinição) |
| `essentialcraft:wind_rune`          | `input` (um item ou nome de minério), `output` (um stack), `espe` (um número inteiro, 1 ou mais)                                                                                                                    |

Uma troca com demónio é encontrada e removida pelo id da entidade, como `minecraft:zombie`. O `input` de uma runa do vento é um item ou um nome de minério com um `#` à frente, e o seu `espe` é um número inteiro de 1 ou mais. A mesa do mágico aceita de 1 a 5 entradas e a câmara radiante 1 ou 2; qualquer outra contagem é recusada.

### EvilCraft

As pontes do EvilCraft só carregam quando o EvilCraft está instalado. As duas pontes são pontes de adaptador.

```json
{
  "bridge": "evilcraft:environmental_accumulator",
  "add": [
    { "input": "minecraft:sand", "output": "minecraft:glass", "input_weather": "rain", "output_weather": "clear", "duration": 100, "cooldown": 20, "speed": 1.5 }
  ]
}
```

| Ponte                                 | Chaves                                                                                                                                                                                                         |
| ------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `evilcraft:blood_infuser`             | `input` (um item ou nome de minério), `output` (um stack), `fluid` (um nome de fluido), `amount` (um número inteiro), `tier?` (um número inteiro de 0 a 3), `duration?` (um número inteiro), `xp?` (um número) |
| `evilcraft:environmental_accumulator` | `input` (um item ou nome de minério), `output` (um stack), `input_weather`, `output_weather` (any, clear, rain ou lightning), `duration?`, `cooldown?` (números inteiros), `speed?` (um número, 0 ou mais)     |

A `duration` e a `speed` do acumulador podem ser 0. As chaves de clima são obrigatórias e tomam um de `any`, `clear`, `rain` ou `lightning`. Um `duration`, `cooldown` ou `speed` não definido toma o valor predefinido da configuração do EvilCraft. No infusor de sangue, um `tier`, `duration` ou `xp` não definido é 0.

### ExtraBotany

As pontes do ExtraBotany só carregam quando o ExtraBotany está instalado.

```json
{
  "bridge": "extrabotany:pedestal",
  "add": [
    { "output": "minecraft:diamond", "input": "minecraft:coal" }
  ]
}
```

| Ponte                  | Chaves                                  |
| ---------------------- | --------------------------------------- |
| `extrabotany:pedestal` | `output` (um stack), `input` (um stack) |

As duas chaves tomam um stack inteiro, sem lista e sem nome de minério, e a ponte do pedestal é a única do mod.

### Factory Tech

As pontes do Factory Tech só carregam quando o Factory Tech está instalado. As pontes da centrifugadora, da centrifugadora magnética, da broca profunda, da grelha do rio e do desmontador são pontes de adaptador.

```json
{
  "bridge": "factorytech:compressor",
  "add": [
    { "input": "minecraft:cobblestone", "fluidIn": "water", "output": "minecraft:gravel" }
  ]
}
```

| Ponte                           | Chaves                                                                                                                            |
| ------------------------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `factorytech:agitator`          | `input?` (um stack ou um nome `#ore`), `output?` (um stack), `fluidOut?` (um fluido), `fluidA` (um fluido), `fluidB?` (um fluido) |
| `factorytech:centrifuge`        | `input` (um stack ou um nome `#ore`), `outputs` (uma lista de stacks), `bad?` (true ou false)                                     |
| `factorytech:compressor`        | `input` (um stack ou um nome `#ore`), `fluidIn?` (um fluido), `output` (um stack)                                                 |
| `factorytech:crucible`          | `input` (um stack ou um nome `#ore`), `output` (um fluido)                                                                        |
| `factorytech:deep_drill`        | `output` (um stack), `weight?` (um número, 0 por predefinição)                                                                    |
| `factorytech:disassembler`      | `entity` (um nome de registo de uma entidade viva), `outputs` (uma lista de stacks)                                               |
| `factorytech:electroplater`     | `input` (um stack ou um nome `#ore`), `output` (um stack), `bad?` (true ou false)                                                 |
| `factorytech:grindstone`        | `input` (um stack ou um nome `#ore`), `output` (um stack), `bad?` (true ou false)                                                 |
| `factorytech:hightechfurnace`   | `input` (um stack ou um nome `#ore`), `output` (um stack), `bad?` (true ou false)                                                 |
| `factorytech:magnet_centrifuge` | `input` (um stack ou um nome `#ore`), `outputs` (uma lista de stacks), `bad?` (true ou false)                                     |
| `factorytech:magnetizer`        | `input` (um stack ou um nome `#ore`), `output` (um stack), `bad?` (true ou false)                                                 |
| `factorytech:metalcutter`       | `input` (um stack ou um nome `#ore`), `output` (um stack), `bad?` (true ou false)                                                 |
| `factorytech:oredrill`          | `input` (um stack ou um nome `#ore`), `output` (um stack), `bad?` (true ou false)                                                 |
| `factorytech:reclaimer`         | `input` (um stack ou um nome `#ore`), `output` (um stack), `bad?` (true ou false)                                                 |
| `factorytech:refrigerator`      | `input` (um fluido), `output` (um stack)                                                                                          |
| `factorytech:river_grate`       | `weight?` (um número, 0 por predefinição), `output` (um stack), `bad?` (true ou false)                                            |
| `factorytech:saw`               | `input` (um stack ou um nome `#ore`), `output` (um stack), `bad?` (true ou false)                                                 |
| `factorytech:temperer`          | `input` (um stack ou um nome `#ore`), `output` (um stack), `time?` (um número inteiro, 5 por predefinição)                        |

Um marcador `bad?` é falso quando fica de fora, em todas as máquinas que o aceitam, as centrífugas incluídas. Os valores `weight` da broca e da grelha do rio são números a partir de 0, 0 por predefinição. Uma entrada do desmontador é encontrada e removida pelo id da entidade, como `minecraft:zombie`, e o seu `entity` tem de ser uma entidade viva.

### FutureMC

As pontes do FutureMC só carregam quando o FutureMC está instalado.

```json
{
  "bridge": "futuremc:smoker",
  "add": [
    { "input": "minecraft:kelp", "output": "minecraft:dried_kelp" }
  ]
}
```

| Ponte                    | Chaves                                                                        |
| ------------------------ | ----------------------------------------------------------------------------- |
| `futuremc:blast_furnace` | `input` (um ingrediente), `output` (um stack)                                 |
| `futuremc:campfire`      | `input` (um ingrediente), `output` (um stack), `duration` (um número inteiro) |
| `futuremc:composter`     | `input` (um ingrediente), `chance` (um número inteiro de 0 a 100)             |
| `futuremc:smithing`      | `input` (um ingrediente), `material` (um ingrediente), `output` (um stack)    |
| `futuremc:smoker`        | `input` (um ingrediente), `output` (um stack)                                 |
| `futuremc:stonecutter`   | `input` (um ingrediente), `output` (um stack)                                 |

Cada `input` e `material` aceita um item ou um nome de minério, como o tipo `ingredient` faz. A ponte `composter` não tem saída: acrescenta o seu `input` aos itens válidos do composteiro com um `chance` de número inteiro. A ponte `smithing` recebe dois ingredientes, `input` e `material`.

### HorsePower

As pontes do HorsePower só carregam quando o HorsePower está instalado.

```json
{
  "bridge": "horsepower:grindstone",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel", "secondary": "minecraft:flint", "chance": 25, "time": 200, "hand": false }
  ]
}
```

| Ponte                              | Chaves                                                                                                                                                      |
| ---------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `horsepower:chopping_block`        | `input`, `output`, `secondary?` (stacks, nenhum por predefinição), `chance?`, `time` (números inteiros, chance 0 por predefinição), `hand?` (true ou false) |
| `horsepower:grindstone`            | `input`, `output`, `secondary?` (stacks, nenhum por predefinição), `chance?`, `time` (números inteiros, chance 0 por predefinição), `hand?` (true ou false) |
| `horsepower:manual_chopping_block` | `input`, `output`, `secondary?` (stacks, nenhum por predefinição), `chance?`, `time` (números inteiros, chance 0 por predefinição), `hand?` (true ou false) |
| `horsepower:manual_grindstone`     | `input`, `output`, `secondary?` (stacks, nenhum por predefinição), `chance?`, `time` (números inteiros, chance 0 por predefinição), `hand?` (true ou false) |
| `horsepower:press`                 | `input` (um stack), `output` (um stack)                                                                                                                     |
| `horsepower:press_fluid`           | `input` (um stack), `fluidOutput` (um fluido)                                                                                                               |

O marcador `hand` é falso por predefinição nas pontes das máquinas e verdadeiro nas manuais. O bloco de corte manual também larga `secondary`. As pontes do HorsePower são aplicadas de novo sempre que o HorsePower recarrega as suas próprias receitas, por isso o recarregamento mantém as alterações do pack. Com a configuração predefinida do HorsePower, a pedra de amolar manual e o bloco de corte manual partilham a lista da máquina principal.

### Ice and Fire

As pontes do Ice and Fire só carregam quando o Ice and Fire está instalado.

```json
{
  "bridge": "iceandfire:ice_forge",
  "add": [
    { "input": "minecraft:packed_ice", "blood": "minecraft:redstone", "output": "mypack:frost_ingot" }
  ]
}
```

| Ponte                   | Chaves                              |
| ----------------------- | ----------------------------------- |
| `iceandfire:fire_forge` | `input`, `blood`, `output` (stacks) |
| `iceandfire:ice_forge`  | `input`, `blood`, `output` (stacks) |

Cada forja recebe os mesmos três stacks, `input`, `blood` e `output`, como as suas chaves mostram. Cada forja tem a sua própria lista, por isso a forja de fogo e a forja de gelo não partilham receitas.

### Inspirations

As pontes do Inspirations só carregam quando o Inspirations está instalado.

```json
{
  "bridge": "inspirations:cauldron_standard",
  "add": [
    { "input": { "stacks": ["minecraft:gold_ingot"] }, "fluidInput": "water", "output": "minecraft:gold_nugget", "levels": 1, "sound": "minecraft:block.anvil.land" }
  ]
}
```

| Ponte                                | Chaves                                                         |
| ------------------------------------ | -------------------------------------------------------------- |
| `inspirations:anvil_breaking`        | (só remoção)                                                   |
| `inspirations:anvil_smashing`        | `input`, `output`                                              |
| `inspirations:anvil_smashing_blocks` | `input`, `output`                                              |
| `inspirations:cauldron_brewing`      | `inputPotion`, `input`, `outputPotion`                         |
| `inspirations:cauldron_dye`          | `input`, `dye`, `output`, `levels`                             |
| `inspirations:cauldron_fill`         | `input`, `fluidInput`, `amount`, `output`, `boiling?`, `sound` |
| `inspirations:cauldron_mix`          | `fluidInput`, `secondFluidInput`, `output`                     |
| `inspirations:cauldron_potion`       | `input`, `inputPotion`, `output`, `levels`, `boiling?`         |
| `inspirations:cauldron_standard`     | `input`, `fluidInput`, `output`, `boiling?`, `levels`, `sound` |
| `inspirations:cauldron_transform`    | `input`, `fluidInput`, `fluidOutput`, `boiling?`, `levels`     |

As pontes do caldeirão não têm classe adaptadora. As suas chaves vêm do JSON da ponte. Nas pontes do caldeirão, `input` é um objeto com `stacks`, uma lista de itens (obrigatória), `needed` (predefinição 1) e `matched` (predefinição 1).

`boiling` é opcional e a predefinição é null, o que quer dizer qualquer dos estados de fervura. `levels` é obrigatório e é um número inteiro acima de 0, até ao máximo do caldeirão. `dye` é um nome de enumeração, em qualquer capitalização. `inputPotion` e `outputPotion` são nomes de registo de tipos de poção. `sound` é um id de evento sonoro. `amount` no `cauldron_fill` é um número inteiro.

Na ponte de esmagamento da bigorna, `input` e `output` são estados de bloco. Na ponte de esmagamento de blocos da bigorna, `input` é um id de bloco e `output` é um estado de bloco. As duas chaves são obrigatórias. Um nome em falta ou desconhecido é recusado.

`inspirations:anvil_breaking` não tem `add`. É removida por `input`, que corresponde a qualquer bloco do material. Remover por um dos seus blocos remove o material inteiro.

Os seletores de remoção são `input` e `output`. Nas pontes de esmagamento da bigorna correspondem ao par de entrada e saída. `cauldron_mix` e `cauldron_brewing` não têm seletor que as alcance.

### Integrated Dynamics

As pontes do Integrated Dynamics só carregam quando o Integrated Dynamics está instalado.

```json
{
  "bridge": "integrateddynamics:mechanical_squeezer",
  "add": [
    { "input": "minecraft:cobblestone", "outputs": [ { "item": "minecraft:gravel", "chance": 0.5 }, { "item": "minecraft:flint" } ], "fluid": "water", "amount": 250, "duration": 20 }
  ]
}
```

| Ponte                                        | Chaves                                                                                               |
| -------------------------------------------- | ---------------------------------------------------------------------------------------------------- |
| `integrateddynamics:drying_basin`            | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?` |
| `integrateddynamics:mechanical_drying_basin` | `input?`, `input_fluid?`, `input_amount?`, `output?`, `output_fluid?`, `output_amount?`, `duration?` |
| `integrateddynamics:mechanical_squeezer`     | `input`, `outputs?`, `fluid?`, `amount?`, `duration?`                                                |
| `integrateddynamics:squeezer`                | `input`, `outputs?`, `fluid?`, `amount?`                                                             |

Nos squeezers, `input` é um item ou um nome de minério com `#` à frente. Nas drying basins, `input` é só um item.

Cada drying basin precisa de `input` ou `input_fluid`, e de `output` ou `output_fluid`. `input_amount` é obrigatório com `input_fluid`, e `output_amount` com `output_fluid`. Cada quantidade é um número inteiro a partir de 1.

`outputs` num squeezer aceita até 3 objetos. Cada um tem um `item` obrigatório e um `chance` opcional, predefinição 1, de 0 a 1. Um squeezer precisa de `outputs`, de `fluid`, ou de ambos. `fluid` é o fluido de saída, e `amount` é obrigatório com ele, como número inteiro a partir de 1.

`duration` é um número inteiro a partir de 0, predefinição 10, no mechanical squeezer e em ambas as drying basins. O squeezer básico não tem chave `duration`, e as suas receitas guardam uma duração de 0.

Cada entrada recusada é registada com o motivo e saltada.

Os seletores de remoção são `input` e `output`, e correspondem só a itens. A saída de um squeezer corresponde aos seus itens de saída. A saída de uma drying basin corresponde ao seu primeiro item de saída. Os lados de fluido não são lidos, por isso nenhum seletor de remoção corresponde a um fluido.

### LazyAE2

As pontes do LazyAE2 só carregam quando o mod `threng` está instalado.

```json
{
  "bridge": "lazyae2:energizer",
  "add": [
    { "input": "minecraft:iron_ingot", "energy": 1000, "output": "minecraft:gold_ingot" }
  ]
}
```

| Ponte                | Chaves                               |
| -------------------- | ------------------------------------ |
| `lazyae2:aggregator` | `inputs`, `output`                   |
| `lazyae2:centrifuge` | `input`, `output`                    |
| `lazyae2:energizer`  | `input`, `output`, `energy`          |
| `lazyae2:etcher`     | `input`, `top?`, `bottom?`, `output` |

No aggregator, `inputs` aceita de uma a três entradas, cada uma um item ou um nome `#oredict`, e qualquer outra contagem é recusada. No etcher, `input` é o slot do meio. `top` e `bottom` são opcionais, e um slot ausente só corresponde a um slot vazio. No energizer, `energy` é obrigatório e aceita um número inteiro de 1 a 2147483647.

Um nome `#` sem itens no dicionário de minérios é recusado. Remover por `input` ou `output` corresponde à entrada da receita. Restaurar acrescenta a entrada de volta no fim da lista de receitas, não no seu lugar antigo.

### LightningCraft

As pontes do LightningCraft só carregam quando o LightningCraft está instalado.

```json
{
  "bridge": "lightningcraft:infusion",
  "add": [
    { "center": "minecraft:diamond", "inputs": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "output": "minecraft:emerald", "le": 500, "nbt_sensitive": false }
  ]
}
```

| Ponte                           | Chaves                                                 |
| ------------------------------- | ------------------------------------------------------ |
| `lightningcraft:crusher`        | `input`, `output`                                      |
| `lightningcraft:infusion`       | `center`, `inputs?`, `output`, `le?`, `nbt_sensitive?` |
| `lightningcraft:transformation` | `inputs`, `output`                                     |

No crusher, `input` aceita um item ou um nome `#ore`, e cada stack que corresponde entra numa só receita.

Na transformation, `inputs` aceita uma ou mais entradas, cada uma um item ou um nome `#ore`. Cada combinação das escolhas faz uma receita. Uma lista vazia é recusada.

Na infusion, `center` aceita um item ou um nome `#ore`, e cada stack que corresponde faz uma receita. Cada stack do centro tem de ter tamanho 1, ou a entrada inteira é recusada. `inputs` é opcional e aceita até quatro entradas, cada uma um item ou um nome `#ore`. Cada combinação faz uma receita, e uma quinta entrada é recusada. Se for omitido, a receita não tem entradas. `le` tem predefinição 0 e aceita um número inteiro de 0 a 2147483647. `nbt_sensitive` aceita true ou false. Se for omitido, a receita é sensível a NBT quando o centro ou qualquer stack de entrada tem dados NBT.

Remover por `input` no crusher e na infusion corresponde às stacks de entrada, e na infusion isso inclui o centro. Na transformation, remover por `input` corresponde a cada stack da lista de entradas da receita.

### Magneticraft

As pontes do Magneticraft só carregam quando o Magneticraft está instalado.

```json
{
  "bridge": "magneticraft:grinder",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel", "secondary": "minecraft:flint", "chance": 0.25, "ticks": 200 }
  ]
}
```

| Ponte                            | Chaves                                                                    |
| -------------------------------- | ------------------------------------------------------------------------- |
| `magneticraft:crushing_table`    | `input`, `output`                                                         |
| `magneticraft:gasification_unit` | `input`, `output?`, `fluidOutput?`, `duration`, `minTemperature?`         |
| `magneticraft:grinder`           | `input`, `output`, `secondary?`, `chance?`, `ticks`                       |
| `magneticraft:hydraulic_press`   | `input`, `output`, `ticks`, `mode?`                                       |
| `magneticraft:oil_heater`        | `fluidInput`, `fluidOutput`, `duration`, `minTemperature?`                |
| `magneticraft:refinery`          | `fluidInput`, `fluidOutput`, `fluidOutput2?`, `fluidOutput3?`, `duration` |
| `magneticraft:sieve`             | `input`, `outputs`, `duration`                                            |
| `magneticraft:sluice_box`        | `input`, `outputs`                                                        |
| `magneticraft:thermopile`        | `state`, `temperature?`, `conductivity?`                                  |

`input` nas máquinas de itens é um item, ou um nome de minério com `#` à frente. Um nome de minério usa só o primeiro item que o dicionário de minérios lista para ele, e um nome de minério sem itens é recusado. O thermopile não tem `input`; lê `state`.

`duration` e `ticks` são obrigatórios, acima de 0 e até 1.0E9. `minTemperature`, `temperature` e `conductivity` são opcionais, com predefinição 0, e aceitam qualquer valor de -1.0E9 a 1.0E9.

`chance` na grinder é opcional, com predefinição 0, de 0 a 1. Um `chance` numa saída de sieve ou de sluice box é opcional, com predefinição 1.0, acima de 0 e até 1.

`mode` na prensa hidráulica é opcional, predefinição `light`. Aceita `light`, `medium` ou `heavy`, em qualquer capitalização. Qualquer outro texto é recusado.

`state` no thermopile é um bloco como `modid:name` ou `modid:name:meta`.

As chaves de fluido aceitam um nome de fluido registado, seguido opcionalmente de um espaço e de uma quantidade. A quantidade tem predefinição 1000. Um nome com prefixo `modid:` recorre ao nome depois dos dois pontos quando o nome completo não é um fluido.

`outputs` no sieve aceita de 1 a 3 entradas, cada uma com um `item` e um `chance` opcional. Na sluice box aceita uma ou mais entradas. Uma gasification unit precisa de `output`, de `fluidOutput`, ou de ambos.

Cada entrada recusada é registada com o motivo e saltada. Os metadados com wildcard não são expandidos.

Os seletores de remoção são `input` e `output`, lidos dos getters da própria máquina. A prensa hidráulica aceita também `#mode:light`, `#mode:medium` ou `#mode:heavy` em `input`. Remover uma entrada do thermopile pelo texto do seu estado de bloco ainda não foi testado.

### Mystical Agriculture

A ponte do Mystical Agriculture só carrega quando o Mystical Agriculture está instalado.

```json
{
  "bridge": "mysticalagriculture:reprocessor",
  "add": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel" }
  ]
}
```

| Ponte                             | Chaves            |
| --------------------------------- | ----------------- |
| `mysticalagriculture:reprocessor` | `output`, `input` |

`output` é um item e `input` é um item ou um nome de minério com `#`. `input` tem de corresponder a pelo menos um item. É acrescentada uma receita por cada stack que corresponde, cada uma com uma contagem de entrada de 1. Um `input` em falta, ilegível ou vazio é registado, e a entrada não é acrescentada.

### Nature's Aura

As pontes do Nature's Aura só carregam quando o Nature's Aura está instalado.

```json
{
  "bridge": "naturesaura:altar",
  "add": [
    { "name": "mypack:cobble_altar", "input": "minecraft:cobblestone", "output": "minecraft:stone", "catalyst": "minecraft:gold_ingot", "aura": 500, "time": 100 }
  ]
}
```

| Ponte                  | Chaves                                                                                                                                                         |
| ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `naturesaura:altar`    | `name?` (texto), `input` (item ou #ore), `output` (item), `catalyst?` (item ou #ore), `aura` (número inteiro, 1 ou mais), `time` (número inteiro, 1 ou mais)   |
| `naturesaura:offering` | `name?` (texto), `input` (item ou #ore), `catalyst` (item ou #ore), `output` (item)                                                                            |
| `naturesaura:ritual`   | `name?` (texto), `sapling` (item ou #ore), `output` (item), `time` (número inteiro, 1 ou mais), `input` (lista de 1 a 8 itens ou #ore)                         |
| `naturesaura:spawning` | `name?` (texto), `entity` (id de entidade), `aura` (número inteiro, 1 ou mais), `time` (número inteiro, 1 ou mais), `input` (lista de 1 ou mais itens ou #ore) |

A chave `name` é texto opcional. Quando está ausente ou em branco, o adaptador escreve `rdpl:<machine>_<hex>`, contando a partir de `ffff`, e usa o primeiro id que não está no mapa de receitas em funcionamento. Um nome dado vai para a receita tal como está escrito, e o adaptador não acrescenta espaço de nomes, por isso escreva o espaço de nomes por si.

`altar` e `offering` recebem um ingrediente em `input`. `altar` não tem catalisador quando `catalyst` está ausente. `offering` exige `catalyst`. `ritual` recebe o seu sapling em `sapling` e os seus ingredientes na lista `input`, até 8. `spawning` aceita a sua lista `input` sem limite superior, e `entity` tem de ser um id de entidade registado.

Os números inteiros vão de 1 a 2147483647 em `aura` e `time`. Um valor que não é inteiro, ou que está fora desse intervalo, é recusado. Outras recusas: uma chave obrigatória em falta ou que não é texto, uma lista `input` vazia, um item ou uma entidade desconhecidos, e um nome de minério sem itens. Uma chave desconhecida é registada como aviso e ignorada.

Uma entrada de remoção seleciona a receita pela sua saída ou por `#naturesaura:<name>`. A saída é a saída da receita, e `spawning` expõe o seu id de entidade em vez dela. `altar` e `offering` expõem também o seu catalisador como `#catalyst:<id>` ou `#catalyst:<id>:<meta>`, omitindo o meta numa correspondência com wildcard. `ritual` expõe o seu sapling da mesma forma, como `#sapling:<id>` ou `#sapling:<id>:<meta>`, e os seus ingredientes como uma lista de entradas. O catalisador e o sapling não são entradas de itens, por isso só os seus tokens os selecionam. Os tokens vêm das stacks que o ingrediente corresponde.

Cada recarregamento desfaz as alterações da ponte e aplica o pack outra vez.

### PneumaticCraft

As pontes do PneumaticCraft só carregam quando o PneumaticCraft está instalado.

```json
{
  "bridge": "pneumaticcraft:thermopneumatic",
  "add": [
    { "input": "minecraft:iron_ingot", "fluid_input": "water 1000", "fluid_output": "lava 1000", "pressure": 2.5, "required_temperature": -20 }
  ]
}
```

| Ponte                                                              | Chaves                                                                                                        |
| ------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------- |
| `pneumaticcraft:amadron_periodic`, `pneumaticcraft:amadron_static` | `input?`, `fluid_input?`, `output?`, `fluid_output?`                                                          |
| `pneumaticcraft:assembly_drill`, `pneumaticcraft:assembly_laser`   | `input`, `output`                                                                                             |
| `pneumaticcraft:explosion`                                         | `input`, `output`, `loss_rate?`                                                                               |
| `pneumaticcraft:heat_frame_cooling`                                | `input`, `output`                                                                                             |
| `pneumaticcraft:liquid_fuel`                                       | `fluid_input`, `pressure`                                                                                     |
| `pneumaticcraft:plastic_mixer`                                     | `fluid_input`, `output`, `meta?`, `required_temperature?`, `allow_melting?`, `allow_solidifying?`, `use_dye?` |
| `pneumaticcraft:pressure_chamber`                                  | `inputs`, `pressure`, `outputs`                                                                               |
| `pneumaticcraft:refinery`                                          | `temperature?`, `input`, `outputs`                                                                            |
| `pneumaticcraft:thermopneumatic`                                   | `input?`, `fluid_input`, `fluid_output`, `pressure?`, `required_temperature?`                                 |
| `pneumaticcraft:xp_fluid`                                          | `fluid_input`, `ratio`                                                                                        |

Uma chave de fluido aceita um nome do registo, seguido opcionalmente de um espaço e de uma quantidade. Sem quantidade o fluido é 1000. Um nome desconhecido, uma quantidade que não é um número inteiro, ou mais de duas partes é recusado. O `fluid_input` de `liquid_fuel` e de `xp_fluid` aceita só o nome, por isso uma quantidade aí é recusada.

Nas pontes do Amadron, `input` aceita um item ou um nome `#ore`, e `fluid_input` aceita um fluido. `output` aceita um item, e `fluid_output` aceita um fluido. Se forem dados `input` e `fluid_input`, usa-se `input`. Se forem dados `output` e `fluid_output`, usa-se `fluid_output`. Cada stack que corresponde a uma entrada `#ore` acrescenta uma oferta. Uma oferta periódica que já está na lista não é acrescentada outra vez. As ofertas que uma ponte acrescenta são escritas nos ficheiros de configuração do Amadron do PneumaticCraft quando o servidor para, e podem sobreviver a um recarregamento, tal como acontece com o GroovyScript.

Na ponte thermopneumatic, `input` é opcional. Sem ele a receita tem uma entrada de item vazia. `input` aceita um item ou um nome `#ore`, e cada stack que corresponde acrescenta uma receita. `pressure` e `required_temperature` têm predefinição 0 e aceitam valores negativos.

O `pressure` da pressure chamber é obrigatório e aceita valores negativos. O `required_temperature` do plastic mixer tem predefinição 0, aceita qualquer número inteiro e aceita valores negativos. Valores que não são números, ou que são NaN ou infinitos, são recusados.

No plastic mixer, `meta` tem predefinição 0 e aceita um número inteiro de -1 a 32767. `allow_melting` e `allow_solidifying` têm predefinição false, e pelo menos um deles tem de ser true ou a entrada é recusada. `use_dye` tem predefinição false.

Na ponte de explosão, `loss_rate` tem predefinição 0 e aceita um número inteiro de 0 a 2147483647. `input` aceita um item ou um nome `#ore`, e cada stack que corresponde acrescenta uma receita.

Nas pontes de montagem, cada stack que corresponde a uma entrada `#ore` acrescenta uma receita. O programa é fixo pela máquina, por isso o drill e o laser têm cada um a sua lista. A cadeia de montagem é recalculada depois de cada alteração.

Nas pontes de arrefecimento do heat frame e da pressure chamber, um ingrediente é um item, um nome `#ore`, ou um objeto com `ore` e `amount`. `amount` tem predefinição 1 e aceita um número inteiro de 1 ou mais. Um nome de minério que o dicionário de minérios não conhece é recusado. Na pressure chamber, `inputs` precisa de um ou mais ingredientes, e `outputs` precisa de um ou mais itens.

Na ponte de combustível líquido, `pressure` é obrigatório e aceita um número inteiro de 1 a 2147483647. Na ponte de xp fluid, `ratio` aceita o mesmo intervalo e é obrigatório. Um fluido que já está na tabela tem o seu valor substituído.

Na ponte de refinery, `temperature` tem predefinição 373. `outputs` tem de ter dois a quatro fluidos, e um ou cinco ou mais falha o acrescento. `input` e cada um dos `outputs` é um nome de fluido com uma quantidade opcional em millibuckets, depois de um espaço, como `oil 10`.

Os seletores de remoção são as correspondências simples de `input` e `output`. Restaurar devolve uma oferta do Amadron removida ao seu índice antigo.

### Primal Tech

As pontes do Primal Tech só carregam quando o Primal Tech está instalado.

```json
{
  "bridge": "primaltech:wooden_basin",
  "add": [
    { "inputs": ["minecraft:dirt", "minecraft:sand"], "fluid": "water", "amount": 500, "output": "minecraft:clay_ball" }
  ]
}
```

| Ponte                     | Chaves                                                                                                                              |
| ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `primaltech:clay_kiln`    | `input` (item ou #ore), `output` (item), `cookTime?` (número inteiro, 0 a 1000000)                                                  |
| `primaltech:stone_anvil`  | `input` (item ou #ore), `output` (item)                                                                                             |
| `primaltech:water_saw`    | `input` (item ou #ore), `output` (item), `choppingTime?` (número inteiro, 0 a 1000000)                                              |
| `primaltech:wooden_basin` | `inputs` (lista de 1 a 4 itens ou #ore), `fluid` (nome de fluido registado), `amount?` (número inteiro, 1 ou mais), `output` (item) |

Estas pontes não aceitam `name`, e as suas receitas não levam nome.

`cookTime` em `clay_kiln` e `choppingTime` em `water_saw` têm predefinição 0 quando ausentes. `stone_anvil` não tem chave de tempo, por isso um `cookTime` aí é uma chave desconhecida, registada e ignorada. Cada uma destas três pontes regista uma receita por cada stack que a sua entrada corresponde, por isso um nome de minério regista uma receita por cada stack desse minério.

Em `wooden_basin`, `amount` tem predefinição 1 e vai de 1 a 2147483647. Cada slot de `inputs` tem um item ou um nome de minério. Um slot de item expande-se para cada stack que corresponde, e um nome de minério fica um nome por slot. Os slots combinam-se como um produto, por isso a ponte regista uma receita por cada combinação.

Recusas: uma chave obrigatória em falta ou que não é texto, um item desconhecido, um nome de minério sem itens, um tempo ou quantidade fora do intervalo ou que não é inteiro, um `fluid` em falta ou não registado, uma lista `inputs` fora de 1 a 4 itens, e uma saída desconhecida. Uma chave desconhecida é registada como aviso e ignorada.

Uma entrada de remoção seleciona pela entrada e pela saída da receita. Em `wooden_basin` expõem-se também as stacks de entrada e o fluido. Uma receita removida volta ao seu lugar antigo na lista quando a ponte a restaura.

Cada recarregamento desfaz as alterações da ponte e aplica o pack outra vez.

### ProdigyTech

As pontes do ProdigyTech só carregam quando o ProdigyTech está instalado.

```json
{
  "bridge": "prodigytech:solderer",
  "add": [
    { "pattern": "minecraft:iron_ingot", "input": "minecraft:gold_ingot", "output": "minecraft:gold_nugget", "gold": 2, "time": 100 }
  ]
}
```

| Ponte                                                            | Chaves                                                       |
| ---------------------------------------------------------------- | ------------------------------------------------------------ |
| `prodigytech:atomic_reshaper`                                    | `input`, `outputs`, `weights?`, `time?`, `primordium`        |
| `prodigytech:dampener`, `prodigytech:explosive`                  | `input`, `power`                                             |
| `prodigytech:explosion_furnace`                                  | `input`, `reagent?`, `output`, `power`, `craft_per_reagent?` |
| `prodigytech:heat_sawmill`, `prodigytech:ore_refinery`           | `input`, `output`, `time?`, `secondary?`, `chance?`          |
| `prodigytech:magnetic_reassembler`, `prodigytech:rotary_grinder` | `input`, `output`, `time?`                                   |
| `prodigytech:primordialis_reactor`                               | `input`                                                      |
| `prodigytech:solderer`                                           | `pattern`, `input?`, `output`, `gold`, `time?`               |
| `prodigytech:zorra_bow`, `prodigytech:zorra_sword`               | `enchantment`, `level`                                       |

As chaves `input`, `pattern` e `reagent` aceitam um item como `mod:item`, um nome `#ore`, `ore:name`, ou um nome de minério sem prefixo. Um nome sem prefixo conta como nome de minério só quando não tem dois pontos e o dicionário de minérios o tem. Cada stack que corresponde a um nome de minério acrescenta uma receita.

Em `explosive`, `dampener` e `primordialis_reactor`, um `input` de item tem de ter tamanho de stack 1. Um texto de item com contagem acima de 1 é recusado. Um nome de minério não leva contagem.

Nas máquinas simples, `time` tem predefinição o valor da configuração do ProdigyTech para essa máquina, e aceita um número inteiro de 1 ou mais. Na heat sawmill e na ore refinery, `secondary` é um item e a predefinição é nenhum, e `chance` tem predefinição 1 e tem de ser um número de 0 a 1. Essas duas chaves são recusadas nas outras máquinas simples.

Na atomic reshaper, `outputs` precisa de um ou mais itens. `weights` é opcional e, quando é dado, tem de ter um número inteiro de 1 ou mais por cada saída. Sem `weights` cada saída pesa 1. `primordium` é obrigatório e aceita um número inteiro de 1 a 100 vezes o máximo da atomic reshaper na configuração do ProdigyTech. `time` tem predefinição o valor da configuração.

Na explosion furnace, `power` é obrigatório e aceita um número inteiro de 1 ou mais. `craft_per_reagent` tem predefinição 1 e aceita um número inteiro de 1 ou mais. A chave antiga `craftPerReagent` é recusada. Sem `reagent`, cada entrada acrescenta uma receita sem reagente. Com `reagent`, cada reagente acrescenta a sua própria receita.

Em `explosive` e `dampener`, `power` é obrigatório e aceita qualquer número inteiro. Cada fonte de `input` é acrescentada como aditivo.

No solderer, `pattern` aceita um item ou um nome de minério, e cada stack que corresponde é um padrão. `input` é opcional e aceita um item ou um nome de minério. Cada stack que corresponde é um aditivo. Sem `input` a receita não tem aditivo. `gold` é obrigatório e aceita um número inteiro de 1 até ao máximo de ouro do solderer na configuração do ProdigyTech. `time` tem predefinição o valor da configuração. O solderer e a explosion furnace não verificam o tamanho da stack.

No solderer, os seletores de remoção em `input` são `#additive:<modid:item>` e `#additive:<modid:item>:<meta>`, que correspondem às receitas pela sua stack de aditivo, e `#no_additive`, que corresponde às receitas sem aditivo. A stack de padrão e a de aditivo continuam a corresponder como antes.

Nas pontes Zorra, `enchantment` é um nome de registo como `minecraft:sharpness`, e um nome não registado é recusado. `level` é obrigatório e aceita um número inteiro de 1 a 32767. Remover por `input` corresponde ao nome de registo do encantamento.

Para além de `input` e `output` simples, os únicos seletores de remoção são os tokens do solderer acima.

### ProjectE

As pontes do ProjectE só carregam quando o ProjectE está instalado.

```json
{
  "bridge": "projecte:entity_randomizer_mobs",
  "add": [
    { "entity": "minecraft:zombie" }
  ]
}
```

| Ponte                                                                     | Chaves                    |
| ------------------------------------------------------------------------- | ------------------------- |
| `projecte:entity_randomizer_mobs`, `projecte:entity_randomizer_peacefuls` | `entity`                  |
| `projecte:world_transmutation`                                            | `input`, `output`, `alt?` |

As pontes de mobs acrescentam à lista de mobs do randomizador, e a de pacíficos acrescenta à sua lista de pacíficos. Cada uma aceita um `entity`, um id de entidade como `minecraft:zombie`; um id desconhecido é registado e a entrada é saltada.

A ponte de transmutação do mundo aceita estados de bloco para `input`, `output` e `alt`, escritos como um nome de bloco com propriedades opcionais entre parênteses retos, como em `minecraft:stone[variant=granite]`. `output` é o que faz um uso normal, e `alt`, que pode ser omitido, é o que faz um uso em agachamento.

Uma entrada do randomizador é removida pelo seu id de registo de entidade, escrito com `#` à frente, como `"input": "#minecraft:zombie"` na ponte de mobs ou `"input": "#minecraft:pig"` na ponte de pacíficos.

### Random Things

As pontes do Random Things só carregam quando o Random Things está instalado.

```json
{
  "bridge": "randomthings:anvil",
  "add": [
    { "first": "minecraft:iron_ingot", "second": "minecraft:redstone", "output": "minecraft:dirt", "cost": 5 }
  ]
}
```

| Ponte                  | Chaves                              |
| ---------------------- | ----------------------------------- |
| `randomthings:anvil`   | `first`, `second`, `output`, `cost` |
| `randomthings:imbuing` | `main`, `inputs`, `output`          |

`randomthings:anvil` aceita `first` e `second` como itens ou nomes de minério, e `output` como um item. `cost` é obrigatório e é um número inteiro a partir de 1. É acrescentada uma receita por cada par de stacks correspondido por `first` e `second`.

`randomthings:imbuing` aceita `main` como um item ou nome de minério, `inputs` como uma lista de exatamente 3 itens ou nomes de minério distintos, e `output` como um item. Uma lista que não tem exatamente 3 entradas distintas é recusada. É acrescentada uma receita por cada combinação das stacks correspondidas de `main` e das três entradas.

### Roots

As pontes do Roots só carregam quando o Roots está instalado.

```json
{
  "bridge": "roots:mortar",
  "add": [
    { "name": "grit", "output": "minecraft:sand", "inputs": ["minecraft:gravel"], "red1": 0.5, "generate": true }
  ]
}
```

| Ponte                       | Chaves                                                                                                                                                                                                                                                |
| --------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `roots:animal_harvest`      | `name?` (texto), `entity` (id de entidade viva)                                                                                                                                                                                                       |
| `roots:animal_harvest_fish` | `name?` (texto), `output` (item), `weight` (número inteiro, 1 ou mais)                                                                                                                                                                                |
| `roots:bark_carving`        | `name?` (texto), `input` (item de bloco), `output` (item)                                                                                                                                                                                             |
| `roots:chrysopoeia`         | `name?` (texto), `input` (item), `output` (item)                                                                                                                                                                                                      |
| `roots:fey_crafter`         | `name?` (texto), `output` (item), `xp?` (número inteiro, 0 ou mais), `inputs` (exatamente 5 itens ou #ore)                                                                                                                                            |
| `roots:flower_generation`   | `name?` (texto), `flower` (estado de bloco), `allowedSoils?` (de 0 a 64 itens ou #ore)                                                                                                                                                                |
| `roots:life_essence`        | `entity` (id de entidade viva)                                                                                                                                                                                                                        |
| `roots:modifiers`           | `modifier?` (id do modificador), `spell?` (nome do feitiço), `disable_all?` (true ou false); exatamente um dos três                                                                                                                                   |
| `roots:mortar`              | `name?` (texto), `output` (item), `inputs` (de 1 a 5 itens ou #ore), `red1?`, `green1?`, `blue1?`, `red2?`, `green2?`, `blue2?` (decimal, de 0 a 1), `generate?` (true ou false)                                                                      |
| `roots:moss`                | `input` (item de bloco), `output` (item de bloco)                                                                                                                                                                                                     |
| `roots:pacifist`            | `name?` (texto), `entity` (id de entidade)                                                                                                                                                                                                            |
| `roots:pyre`                | `name?` (texto), `output` (item), `xp?` (número inteiro, 0 ou mais), `inputs` (exatamente 5 itens ou #ore), `burnTime?` (número inteiro, 0 ou mais)                                                                                                   |
| `roots:rituals`             | `ritual?` (nome do ritual), `recipe?` (exatamente 5 itens ou #ore), `disabled?` (true ou false), `properties?` (objeto), `disable_all?` (true ou false); `disable_all` fica sozinho                                                                   |
| `roots:runic_shear_block`   | `name?` (texto), `state` (estado de bloco), `replacement` (estado de bloco), `output` (item), `display?` (item)                                                                                                                                       |
| `roots:runic_shear_entity`  | `name?` (texto), `entity` (id de entidade viva), `output` (item), `cooldown?` (número inteiro, 0 ou mais)                                                                                                                                             |
| `roots:spells`              | `spell?` (nome do feitiço), `recipe?` (de 1 a 5 itens ou #ore), `disabled?` (true ou false), `properties?` (objeto), `sound?` (objeto), `costs?` (objeto), `clear_costs?` (true ou false), `disable_all?` (true ou false); `disable_all` fica sozinho |
| `roots:summon_creature`     | `name?` (texto), `entity` (id de entidade viva), `inputs` (de 1 a 10 itens ou #ore)                                                                                                                                                                   |
| `roots:transmutation`       | `name?` (texto), `start` (estado de bloco), `state?` (estado de bloco), `output?` (item); exatamente um de `state` e `output`                                                                                                                         |

Cada ponte aceita `name` como texto. Um nome sem dois pontos vai para o espaço de nomes `roots`, por isso `grit` é `roots:grit`. Um nome com dois pontos é usado tal como está escrito. Sem `name`, o adaptador escreve `roots:rdpl_<machine>_<N>`, onde N é o primeiro número a partir de 1 cujo id não está no mapa de receitas em funcionamento. Um nome vazio ou que não é texto é recusado. As pontes `modifiers`, `life_essence`, `moss`, `rituals` e `spells` não têm chave `name`.

As chaves opcionais têm as predefinições seguintes. `xp` é 0. `allowedSoils` é uma lista vazia. As cores do mortar, de `red1` a `blue2`, são 1.0. `generate` é true. `burnTime` é 200. `cooldown` é 0. Em `sound`, `enabled` é true e `volume` é 1.0. As outras chaves opcionais não têm predefinição: quando uma está ausente, nada muda.

Intervalos: `weight` vai de 1 a 2147483647. `xp`, `burnTime` e `cooldown` vão de 0 a 2147483647. As cores do mortar vão de 0 a 1. `allowedSoils` tem de 0 a 64 itens. `inputs` tem de 1 a 10 em `summon_creature`, de 1 a 5 em `mortar`, e exatamente 5 em `fey_crafter` e `pyre`. `recipe` tem de 1 a 5 em `spells` e exatamente 5 em `rituals`. Um valor que devia ser inteiro e não o é é recusado.

Com `generate` true e uma entrada, `mortar` regista cinco receitas, `<name>_1` a `<name>_5`, cada uma com tantas cópias da entrada quanto esse número, e com a contagem de saída vezes esse número. Qualquer outra contagem de entradas, ou `generate` false, regista uma receita sob `name`. Remover o nome base remove as cinco. O nome gerado considera um base ocupado quando `<name>_1` existe.

Uma entrada é recusada, registada e saltada quando uma chave obrigatória está em falta ou é de tipo errado, um número está fora do intervalo ou não é inteiro, um item, estado de bloco, entidade, modificador, feitiço ou erva é desconhecido, uma entidade não é viva onde a tabela diz que tem de ser, uma lista tem a contagem errada, `disable_all` ou `clear_costs` não é true ou false, `generate` não é true ou false, `sound` não é um objeto, `costs` não é um objeto ou nomeia uma erva desconhecida, `modifiers` não tem exatamente uma das suas chaves, `transmutation` tem ambas ou nenhuma de `state` e `output`, ou um `runic_shear_block` não tem `display` e nenhum item corresponde ao seu estado. O Roots recusa um nome, classe ou conjunto de ingredientes duplicado de summon creature como um acrescento falhado. Uma chave desconhecida é registada como aviso e ignorada.

Um id de modificador sem dois pontos é lido como `roots:<id>`. Um nome de feitiço sem dois pontos é lido como `roots:spell_<name>`, a não ser que já comece por `spell_`. `spell` em `modifiers` desativa todos os modificadores que o feitiço lista. `disable_all` com true em `modifiers` desativa todos os modificadores registados. Em `spells`, `disable_all` com true desativa todos os feitiços, e em `rituals` todos os rituais, que também ficam com uma receita vazia. Com false, não faz nada. Em `spells`, `clear_costs` com true esvazia a tabela de custos antes de `costs` ser aplicada, e `costs` associa um nome de erva a uma quantidade, tirando o `roots:` inicial do nome. `properties` é um objeto de nome de propriedade para valor; uma propriedade desconhecida ou um valor que não cabe é registado e saltado. Os custos dos modificadores não têm forma em JSON.

Uma entrada de remoção corresponde ao que cada ponte expõe. O nome da receita é uma dessas coisas em todas as pontes exceto `life_essence`, `moss`, `modifiers`, `spells` e `rituals`. `mortar` expõe também o seu nome base, o nome sem `_1` a `_5`. `runic_shear_block`, `runic_shear_entity` e `transmutation` removem por nome como `#<name>`. Os outros valores expostos são o nome da classe e o id da entidade em `animal_harvest` e `pacifist`, o id da entidade em `life_essence` e `runic_shear_entity`, as listas de ingredientes em `fey_crafter`, `pyre`, `mortar` e `summon_creature`, o id do modificador em `modifiers`, as stacks de entrada e saída em `moss`, os solos e o nome do bloco da flor em `flower_generation`, e o item de display e os itens correspondentes em `runic_shear_block`. `spells` e `rituals` não expõem entrada nem saída, por isso uma entrada de remoção não consegue selecionar nenhum deles.

Cada recarregamento desfaz as alterações da ponte e aplica o pack outra vez. `pacifist` e `summon_creature` reconstroem os seus mapas de classes do Roots depois de cada alteração, `moss` reconstrói os seus mapas de blocos, `runic_shear_entity` limpa as receitas de entidade geradas pelo Roots, e `animal_harvest` atualiza a cache do Roots.

### Rustic

As pontes do Rustic só carregam quando o Rustic está instalado.

```json
{
  "bridge": "rustic:alchemy",
  "add": [
    { "inputs": ["minecraft:gold_ingot"], "output": "minecraft:gold_nugget", "fluid": "water", "amount": 125, "time": 400, "advanced": false }
  ]
}
```

| Ponte                      | Chaves                                                                                            |
| -------------------------- | ------------------------------------------------------------------------------------------------- |
| `rustic:alchemy`           | `inputs`, `output?`, `effect?`, `fluid?`, `amount?`, `time?`, `advanced?`, `modifier?`, `bottle?` |
| `rustic:brewing_barrel`    | `output`, `input`                                                                                 |
| `rustic:crushing_tub`      | `input`, `fluid`, `amount`, `byproduct?`                                                          |
| `rustic:evaporating_basin` | `fluid`, `amount`, `output`, `time?`                                                              |

`rustic:alchemy` aceita `inputs` como uma lista de um ou mais itens ou nomes de minério, com no máximo 2 entradas quando `advanced` é false e no máximo 3 quando é true. Exatamente um de `output` e `effect` é obrigatório. Um objeto `effect` tem `id` (um id de poção registado), `duration` e `amplifier`, e o resultado é um elixir do Rustic com esse efeito. Um `modifier` precisa de `advanced` a true, e um `modifier` ou `bottle` que não seja um item nem um nome de minério é recusado. `fluid` tem predefinição `water`; `amount` tem predefinição 125 e tem de ser um número inteiro a partir de 1. `time` tem predefinição 400 e tem de ser um número inteiro a partir de 1. A quantidade de cada entrada que a receita consome vem da contagem dessa entrada, por isso `minecraft:gold_ingot 0*2` consome duas; um nome de minério consome uma. `advanced` tem predefinição false.

`rustic:crushing_tub` aceita `input` como um item ou nome de minério, e `fluid` é obrigatório e não tem predefinição. `amount` é obrigatório, um número inteiro a partir de 1. `byproduct` é um item opcional. É acrescentada uma receita por cada stack que a entrada corresponde.

`rustic:evaporating_basin` aceita `fluid` (o fluido de entrada, obrigatório) e `amount` (obrigatório, um número inteiro a partir de 1). `output` é um item. `time` é um número inteiro a partir de 1 e tem como predefinição o `amount` do fluido.

`rustic:brewing_barrel` é lida pela ponte de classe genérica, e não por um adaptador, por isso as suas predefinições e recusas não são indicadas aqui.

### Silent's Gems

A ponte do Silent's Gems só carrega quando o Silent's Gems está instalado.

```json
{
  "bridge": "silentgems:chaos_altar",
  "add": [
    { "input": "minecraft:diamond", "output": "minecraft:emerald", "cost": 10, "catalyst": "minecraft:nether_star" }
  ]
}
```

| Ponte                    | Chaves                                 |
| ------------------------ | -------------------------------------- |
| `silentgems:chaos_altar` | `output`, `cost`, `catalyst?`, `input` |

`output` é um item. `cost` é obrigatório e um número inteiro a partir de 1. `catalyst` é um item opcional. `input` é um item ou nome de minério, e é acrescentada uma receita por cada stack que corresponde. Um `input` em falta, ilegível ou vazio é registado, e a entrada não é acrescentada.

Uma receita com catalisador responde também aos seletores de remoção `#catalyst:<id>` e `#catalyst:<id>:<meta>`, onde `<id>` é o nome de registo do item catalisador e `<meta>` o seu valor de metadados.

### Tech Reborn

As pontes do Tech Reborn só carregam quando o Tech Reborn está instalado.

```json
{
  "bridge": "techreborn:alloy_smelter",
  "add": [
    { "input": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "output": ["minecraft:dirt"], "time": 200, "perTick": 20 }
  ]
}
```

| Ponte                                                                                                                                                                                                                                                                                      | Chaves                                                                                                         |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------- |
| `techreborn:alloy_smelter`, `techreborn:assembling_machine`, `techreborn:centrifuge`, `techreborn:chemical_reactor`, `techreborn:compressor`, `techreborn:extractor`, `techreborn:grinder`, `techreborn:plate_bending_machine`, `techreborn:solid_canning_machine`, `techreborn:wire_mill` | `input`, `output`, `time`, `perTick` (números inteiros)                                                        |
| `techreborn:implosion_compressor`, `techreborn:vacuum_freezer`                                                                                                                                                                                                                             | `input`, `output`, `time?`, `perTick?`                                                                         |
| `techreborn:blast_furnace`                                                                                                                                                                                                                                                                 | `input`, `output`, `time?`, `perTick?`, `neededHeat?`                                                          |
| `techreborn:distillation_tower`, `techreborn:industrial_electrolyzer`                                                                                                                                                                                                                      | `input`, `output`, `time?`, `perTick?`, `oreDict?`                                                             |
| `techreborn:industrial_grinder`, `techreborn:industrial_sawmill`                                                                                                                                                                                                                           | `input`, `output`, `fluidInput`, `time?`, `perTick?`, `oreDict?`                                               |
| `techreborn:scrapbox`                                                                                                                                                                                                                                                                      | `output`, `time?`, `perTick?`                                                                                  |
| `techreborn:fluid_replicator`                                                                                                                                                                                                                                                              | `fluidOutput`, `matter?`, `time?`, `perTick?`                                                                  |
| `techreborn:fusion_reactor`                                                                                                                                                                                                                                                                | `input`, `output`, `start?`, `time?`, `perTick?`, `size?`                                                      |
| `techreborn:fuel_diesel_generator`, `techreborn:fuel_gas_turbine`, `techreborn:fuel_plasma_generator`, `techreborn:fuel_semi_fluid_generator`, `techreborn:fuel_thermal_generator`                                                                                                         | `fluidInput`, `energy`, `perTick` (números acima de zero)                                                      |
| `techreborn:rolling_machine`                                                                                                                                                                                                                                                               | `pattern` e `key`, ou `ingredients` (uma grelha de criação), `output` (uma stack), `mirrored?` (true ou false) |

As listas de `input` e `output` têm estas contagens. Em alloy_smelter, assembling_machine, chemical_reactor e solid_canning_machine, `input` tem exatamente 2 entradas e `output` 1. Em centrifuge, `input` tem de 1 a 2 entradas e `output` de 1 a 4. Em compressor, extractor, grinder, plate_bending_machine e wire_mill, ambos têm 1 entrada (`output` 1). Nas máquinas do estilo antigo, `input` tem de 1 a 2 entradas em blast_furnace, distillation_tower, implosion_compressor e industrial_electrolyzer, e 1 entrada em industrial_grinder, industrial_sawmill e vacuum_freezer; scrapbox não tem `input`. `output` tem de 1 a 2 entradas em blast_furnace e implosion_compressor, de 1 a 4 em distillation_tower, industrial_electrolyzer e industrial_grinder, de 1 a 3 em industrial_sawmill, e 1 em vacuum_freezer e scrapbox. Uma lista fora da sua contagem é recusada.

Os itens em `input` e `output` são lidos como textos de item. No primeiro grupo, um texto de `input` pode também começar por `fluid:`, o que faz uma entrada de fluido; um texto com `#` é um nome de minério com um `*count` opcional, e a contagem tem de ser acima de zero. Um nome de minério sem itens é recusado. Um texto de fluido é um nome de fluido registado com um `*amount` opcional, e um fluido desconhecido é recusado. Quando um nome de fluido sem prefixo não resolve, tenta-se outra vez no espaço de nomes `techreborn:`, em todas as chaves que aceitam um texto de fluido.

`time` e `perTick` no primeiro grupo são números inteiros obrigatórios a partir de 1. Nas máquinas do estilo antigo, `time` tem predefinição 0 e `perTick` também 0, exceto na blast_furnace, onde `perTick` tem predefinição 128. `neededHeat` tem predefinição 0. `oreDict` é um booleano e tem predefinição false. `fluidInput` é obrigatório em industrial_grinder e industrial_sawmill; um texto de fluido sem `*amount` toma 1000.

`fluidOutput` em fluid_replicator é obrigatório e aceita o mesmo texto de fluido, com 1000 como quantidade quando não é dada nenhuma. `matter`, `time` e `perTick` têm predefinição 0 e são números inteiros a partir de 0.

Em fusion_reactor, `input` tem exatamente 2 entradas (topo e base), e `output` é um item. `start`, `time` e `perTick` têm predefinição 0, e `size` tem predefinição 0 com intervalo de 0 a 50. É acrescentada uma receita por cada par de stacks correspondentes de topo e base.

Os geradores a combustível aceitam `fluidInput` (obrigatório, com 1000 como quantidade quando não é dado nenhum `*amount`), `energy` e `perTick`. Os dois números são obrigatórios, podem ser decimais, e têm de ser acima de zero. Não têm `output` nem entradas de item.

Uma chave que o adaptador não lê é recusada.

A rolling machine aceita as chaves partilhadas de mesa de criação: `pattern` e `key` para uma receita com forma, ou `ingredients` para uma sem forma, além de `output` e `mirrored`. A receita não tem níveis, e `mirrored` tem predefinição false. Cada receita é colocada como `rdpl:rolling_<n>`, onde `n` começa no número de receitas já existentes na máquina e sobe além de qualquer nome em uso. Remova uma receita de rolling pelo nome com uma entrada de remoção `#<name>`, por exemplo `#rdpl:rolling_0`. Uma receita removida sem nome guardado é acrescentada de novo como receita nova quando a ponte é restaurada.

### Thaumcraft

As pontes do Thaumcraft só carregam quando o Thaumcraft está instalado.

```json
{
  "bridge": "thaumcraft:arcane_shaped",
  "add": [
    { "output": "minecraft:diamond", "pattern": ["AB", "BA"], "key": { "A": "minecraft:iron_ingot", "B": "minecraft:stick" }, "vis": 10, "crystals": { "ignis": 5 }, "research": "EXAMPLE", "name": "example_recipe" }
  ]
}
```

| Ponte                           | Chaves                                                                                                  |
| ------------------------------- | ------------------------------------------------------------------------------------------------------- |
| `thaumcraft:arcane_shaped`      | `output`, `pattern`, `mirrored?`, `key?`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`         |
| `thaumcraft:arcane_shapeless`   | `output`, `inputs`, `vis?`, `crystals?`, `research?`, `name?`, `replace?`                               |
| `thaumcraft:aspect`             | `tag`, `chatColor?`, `blend?`, `components?`, `image?`                                                  |
| `thaumcraft:crucible`           | `output`, `catalyst`, `aspects`, `research?`, `name?`                                                   |
| `thaumcraft:dust_trigger_block` | `research`, `block`, `output`                                                                           |
| `thaumcraft:dust_trigger_ore`   | `research`, `ore`, `output`                                                                             |
| `thaumcraft:entity_aspects`     | `entity`, `strip?`, `aspects?`                                                                          |
| `thaumcraft:infusion`           | `output`, `instability?`, `aspects?`, `main`, `inputs`, `research?`, `name?`                            |
| `thaumcraft:loot_bag_common`    | `item`, `weight`                                                                                        |
| `thaumcraft:loot_bag_rare`      | `item`, `weight`                                                                                        |
| `thaumcraft:loot_bag_uncommon`  | `item`, `weight`                                                                                        |
| `thaumcraft:object_aspects`     | `object`, `strip?`, `aspects?`                                                                          |
| `thaumcraft:research_category`  | `key`, `researchKey?`, `formula?`, `icon`, `background`, `background2?`, `location?`                    |
| `thaumcraft:scannable`          | `item?`, `block?`, `entity?`, `material?`, `enchantment?`, `potion?`, `inherited?`, `nbt?`, `research?` |
| `thaumcraft:smelting_bonus`     | `input`, `output`, `chance?`                                                                            |
| `thaumcraft:warp`               | `item`, `amount`                                                                                        |

As quantidades de aspeto em `aspects`, `crystals` e `formula` são objetos de nome de aspeto para número inteiro. As quantidades de cristal e de infusão são pelo menos 1. Em `entity_aspects` e `object_aspects`, uma quantidade de 0 remove esse aspeto.

Nas pontes arcanas, `vis` é um número inteiro de zero ou mais e tem predefinição 0. `crystals` é opcional. `research` tem predefinição uma chave de investigação vazia. `mirrored` tem predefinição false em `arcane_shaped`; `arcane_shapeless` não tem chave `mirrored`.

`replace` é opcional nas pontes arcanas. Um valor de `output` remove cada receita do mesmo tipo de ponte com o mesmo item de saída, por isso shaped substitui apenas shaped, e um valor de `name` remove a receita com o `name` dado. Qualquer outro valor é recusado, e `name` como valor exige um `name` na entrada. Um `name` dado que já está registado é recusado. Um nome sem dois pontos vai para o espaço de nomes `rdpl`. Sem nome, a receita é `rdpl:arcane_shaped_<namespace>_<path>` ou `rdpl:arcane_shapeless_<namespace>_<path>` do item de saída, com `_2`, `_3` e assim por diante acrescentados enquanto o nome estiver ocupado. A remoção também corresponde ao nome de registo de uma receita, escrito como `#<registry name>`.

Um texto de item pode levar SNBT depois do seu meta, como `mod:item meta {snbt}`. Isto funciona nas entradas de `key` e em `inputs`. Um nome de minério (que começa por `#`) não pode levar SNBT e é recusado.

Em `aspect`, `tag` é o nome do aspeto, em minúsculas, e não pode já estar registado. `chatColor` é um número inteiro de 0 a 16777215 (0xFFFFFF) e tem predefinição 0. `blend` é um número inteiro de zero ou mais e tem predefinição 1. `components` nomeia exatamente dois aspetos ou é omitido. `image` é um caminho de recurso. Um tipo de aspeto novo sobrevive a um recarregamento.

Em `crucible`, `catalyst` é um item ou um nome de minério. `aspects` é obrigatório e tem de ser um objeto não vazio de quantidades de aspeto. `research` tem predefinição vazia. `name` é opcional. Sem nome, a receita toma como chave o nome de apresentação do seu item de saída, sem espaço de nomes `rdpl`, por isso duas receitas de crucible com o mesmo nome de saída sobrescrevem-se uma à outra. Um nome já ocupado por uma receita de outro tipo é recusado.

Nas pontes de dust trigger, `research`, `block` ou `ore` e `output` são obrigatórios. `ore` aceita um nome de minério. A remoção lê só a saída.

Nas pontes dos sacos de saque, `item` e `weight` são obrigatórios. `weight` é um número inteiro. Cada saco tem a sua própria lista, e a remoção lê só o item.

Em `entity_aspects`, `entity` é obrigatório e tem de ser um id de entidade registado. `strip` tem predefinição false; quando é true, os aspetos existentes da entidade são limpos antes de `aspects` ser aplicado. `aspects` pode ser omitido só com `strip`, porque o ficheiro recusa uma entrada com nenhum dos dois. Dar a uma entidade que não foi analisada uma quantidade de 0 acrescenta uma etiqueta com quantidade 0. A remoção aceita o nome da entidade ou o seu id de registo.

Em `object_aspects`, `object` é um item ou um nome de minério que corresponde a pelo menos um item, e os aspetos aplicam-se a cada item que corresponde. Um objeto que não corresponde a nenhum item é recusado. `strip` e `aspects` funcionam como em `entity_aspects`.

Em `infusion`, `output`, `main` e `inputs` são obrigatórios. `main` é um item ou um nome de minério, e `inputs` é uma lista não vazia de itens ou nomes de minério. `instability` é um número inteiro com predefinição 0; um valor negativo passa a 0. `aspects` é opcional. `research` tem predefinição vazia. Um `name` dado recebe o espaço de nomes `rdpl` quando não tem dois pontos; sem um, a receita é `rdpl:<namespace>_<path>` da saída, com `_2` e assim por diante enquanto o nome estiver ocupado. Um nome ocupado por uma receita de outro tipo é recusado. A remoção pode indicar o item principal ou qualquer das entradas listadas.

`research_category` aceita uma categoria ou um `location`. Uma categoria precisa de `key`, `icon` e `background`, e pode ter `researchKey` (predefinição vazia), `formula` (quantidades de aspeto) e `background2` como sobreposição. Um `location` é um caminho de recurso que fica sozinho, sem outra chave na entrada; regista um local de investigação e volta a ler a investigação. Um local de investigação sobrevive a um recarregamento.

`scannable` aceita exatamente um de `item`, `block`, `entity`, `material`, `enchantment` ou `potion`. `item` é uma stack de item. `block`, `entity`, `enchantment` e `potion` são ids registados, e `material` é um nome de material; um nome de material desconhecido é recusado. `entity` e `material` precisam de uma chave `research`. `enchantment` e `potion` recusam uma chave `research`, porque a sua investigação vem dos seus nomes. `item` aceita um `research` opcional, e também `block`, em que um valor em branco usa o nome de registo do bloco. `inherited` e `nbt` são só para `entity`; `inherited` tem predefinição false, e `nbt` é um objeto de nome de tag para texto, `true` ou `false`, ou um número inteiro. Um `true` ou `false` corresponde a uma tag byte, e um número inteiro a uma tag int, por isso tags de outros tipos nunca correspondem. A remoção corresponde a um item pela sua stack e a uma entidade pelo seu id de registo.

Em `smelting_bonus`, `input` é um item ou um nome de minério (que começa por `#`) que tem itens; uma lista separada por `|` é recusada. `output` é um item. `chance` é um número com predefinição 0.33; um número negativo passa a 0.33. A remoção corresponde `input` à entrada e `output` à saída.

Em `warp`, `item` é uma stack de item e `amount` é um número inteiro de zero ou mais; o warp é acrescentado a esse item e aos seus metadados. A remoção corresponde ao item e aos seus metadados.

### Tinkers' Complement

As pontes do Tinkers' Complement só carregam quando o Tinkers' Complement está instalado.

```json
{
  "bridge": "tcomplement:high_oven_mixing",
  "add": [
    { "input": "water", "input_amount": 500, "output": "iron", "output_amount": 500, "time": 100, "oxidizer": "minecraft:coal", "oxidizer_chance": 10 }
  ]
}
```

| Ponte                           | Chaves                                                                                                                                                                       |
| ------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tcomplement:high_oven`         | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                         |
| `tcomplement:high_oven_fuel`    | `input`, `time?`, `rate?`                                                                                                                                                    |
| `tcomplement:high_oven_heating` | `input`, `output`, `temperature?`, `time?`                                                                                                                                   |
| `tcomplement:high_oven_mixing`  | `input`, `input_amount`, `output`, `output_amount`, `temperature?`, `time?`, `oxidizer?`, `oxidizer_chance?`, `reducer?`, `reducer_chance?`, `purifier?`, `purifier_chance?` |
| `tcomplement:melter`            | `input`, `output`, `amount`, `temperature?`, `time?`                                                                                                                         |
| `tcomplement:melter_blacklist`  | `input`                                                                                                                                                                      |

`input` no melter, no high oven e na blacklist é um item ou um nome de minério com `#` à frente. Um nome de minério corresponde a cada item que o dicionário de minérios lista para ele. `input` na ponte de combustível é o mesmo tipo de item ou nome de minério.

`amount` no melter e no high oven é um número inteiro a partir de 1 e é obrigatório. `output` aí é um nome de fluido.

Na ponte de aquecimento, `input` e `output` são textos de fluido, um nome com uma quantidade opcional. A quantidade tem predefinição 1000.

`temperature` é opcional, com predefinição 0, que é guardada como 300. Um valor dado é guardado como o valor mais 300, por isso aceita -299 e acima. No melter e no high oven, um resultado guardado abaixo de 1 é recusado.

`time` é opcional, um número inteiro a partir de 1. Quando é dado, `time` decide a temperatura, calculada a partir da temperatura do fluido de saída, e `temperature` não é lida. Na ponte de mistura, a temperatura calculada usa a mais quente das temperaturas dos fluidos de entrada e de saída. O adaptador não aplica verificação de abaixo de 1 nas pontes de aquecimento ou de mistura.

`time` e `rate` na ponte de combustível são números inteiros a partir de 1, cada um com predefinição 1.

`input_amount` e `output_amount` na ponte de mistura são números inteiros a partir de 1 e são obrigatórios. `input` e `output` aí são nomes de fluido.

A ponte de mistura precisa de pelo menos um de `oxidizer`, `reducer` ou `purifier`. Cada um aceita um item ou um nome de minério. A sua chave `_chance` é um número inteiro de 0 a 100, com predefinição 0.

Cada entrada recusada é registada com o motivo e saltada.

Os seletores de remoção são `input` e `output`. O melter e o high oven correspondem aos seus itens de entrada e ao nome do fluido de saída. A ponte de aquecimento corresponde aos seus nomes de fluido. As pontes de combustível e de blacklist correspondem só a `input`. A ponte de mistura corresponde ao seu fluido de entrada, aos seus itens aditivos e ao seu fluido de saída.

A ponte de mistura aceita também `#oxidizer:<modid:item>[:meta]`, `#reducer:<modid:item>[:meta]` e `#purifier:<modid:item>[:meta]` em `input`. A parte `:meta` é omitida para metadados com wildcard.

Remover ou restaurar uma receita de mistura que esta ponte acrescentou também tira as suas correspondências aditivas da reserva global de aditivos, ou volta a pô-las lá. Uma remoção de pack de uma receita de mistura base deixa a reserva em paz.

### Woot

As pontes do Woot só carregam quando o Woot está instalado.

```json
{
  "bridge": "woot:anvil",
  "add": [
    { "inputs": ["minecraft:iron_ingot"], "base": "minecraft:anvil", "output": "minecraft:diamond", "preserveBase": false }
  ]
}
```

Uma definição global em `woot:mob_config` não tem `name` nem `tag`, e a receita de geração predefinida em `woot:spawning` é marcada com `default`:

```json
{ "bridge": "woot:mob_config", "add": [ { "key": "spawn_ticks", "value": 100 } ] }
```

```json
{ "bridge": "woot:spawning", "add": [ { "default": true, "items": ["minecraft:gold_ingot"], "fluids": ["water 1000"] } ] }
```

| Ponte             | Chaves                                           |
| ----------------- | ------------------------------------------------ |
| `woot:anvil`      | `output`, `base`, `inputs`, `preserveBase?`      |
| `woot:drops`      | `name`, `tag?`, `output`, `chance`, `size`       |
| `woot:mob_config` | `name?`, `tag?`, `value`, `key`                  |
| `woot:policy`     | `list`, `value`, `tag?`                          |
| `woot:spawning`   | `default?`, `name?`, `tag?`, `items?`, `fluids?` |

`preserveBase` tem predefinição false. `inputs` é uma lista de um ou mais itens ou nomes de minério; usa-se a primeira stack que corresponde de cada um. `base` tem de ter tamanho de stack 1. A remoção corresponde ao item base. Os ingredientes não são removíveis pela sua entrada.

`name` é um nome de registo de entidade e é obrigatório em `drops`. `tag` é opcional. Em `drops`, `chance` e `size` são cada um uma lista de exatamente quatro números inteiros de zero ou mais, e qualquer outra forma é recusada. A remoção corresponde ao nome do mob.

Em `mob_config`, `key` é o nome de uma chave de configuração do Woot em qualquer capitalização; é comparado em maiúsculas e tem de ser uma chave de configuração do Woot conhecida, ou a entrada é recusada. `value` é um número inteiro. Com um `name`, a entrada define o valor desse mob, e `name` passa a ser obrigatório. Sem `name` nem `tag`, define o valor global da chave. A entrada tem como chaves a sua chave completa guardada e, quando essa chave tem dois pontos, a parte antes do último dois pontos e a parte depois dele. Se tirar uma definição global do pack e recarregar, volta o valor próprio do Woot, ou a chave é eliminada se o mod não tinha nenhum. Quando duas entradas definem a mesma chave, o original só volta quando as duas tiverem saído.

`list` em `policy` tem de ser um de `entity_mod_blacklist`, `entity_blacklist`, `item_mod_blacklist`, `item_blacklist`, `entity_whitelist` ou `generate_only_list`; qualquer outro nome é recusado, e a recusa lista os seis nomes. `value` é obrigatório. Nas duas blacklists de mods é um id de mod, em `item_blacklist` é um item, e nas listas de entidades e em `generate_only_list` é um nome de entidade, com `tag` opcional. A remoção corresponde ao valor, e `output` indica a lista, por isso uma saída limita a remoção a uma lista.

`items` aceita até 6 itens ou nomes de minério e `fluids` aceita até 6 fluidos, e cada lista é recusada acima de 6. Um fluido escreve-se como o seu nome com uma quantidade opcional; a quantidade tem predefinição 1000 e tem de ser um número. Um fluido desconhecido é recusado, e um texto de item que não corresponde a nenhum item é recusado. Uma receita por mob precisa de `name`, com `tag` opcional. Com `default` a true, `name` e `tag` são recusados, e os itens e fluidos são acrescentados à receita de geração predefinida do Woot. Tire essa entrada e recarregue, e a receita predefinida volta ao que tinha antes; o Woot envia-a vazia. A remoção de uma receita por mob corresponde ao nome do mob, a qualquer stack de item da receita, ou a qualquer um dos seus fluidos.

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
| `names`                     | não         | lista                  | nenhum       | Nomes de receitas a reter. Um `*` no fim corresponde a todos os nomes que começam por esse texto, como `thermalfoundation:*`. Um `*` sozinho corresponde a todas as receitas                                                                                                                                                                                                                                                                                                                  |
| `namespaces`                | não         | lista                  | nenhum       | Todas as receitas destes namespaces.                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `outputs`                   | não         | lista de nomes de item | nenhum       | Todas as receitas que fabricam um destes itens. Um nome que começa por `#` é um nome de dicionário de minérios e corresponde a todas as receitas cujo resultado esteja nele.                                                                                                                                                                                                                                                                                                                  |
| `inputs`                    | não         | lista de nomes de item | nenhum       | Todas as receitas com um ingrediente em que encaixe um destes itens. Um nome que começa por `#` é um nome de dicionário de minérios.                                                                                                                                                                                                                                                                                                                                                          |
| `groups`                    | não         | lista de texto         | nenhum       | Todas as receitas cujo texto `group` seja um destes.                                                                                                                                                                                                                                                                                                                                                                                                                                          |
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
| `message`                   | não         | texto ou `card:<id>`   | nenhum       | Mostrado acima da barra de atalhos a um jogador cujo fabrico este bloqueio impede. `card:<id>` mostra esse cartão em vez disso. No máximo uma vez a cada 2 segundos por jogador e ficheiro. Um bloqueio sem ele impede em silêncio, como antes                                                                                                                                                                                                                                                |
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

| Chave             | Obrigatório | Valor                                  | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ----------------- | ----------- | -------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | não         | lista de textos                        | nenhum       | Ids de mods, namespaces de packs ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `recipes`         | sim         | objeto                                 | nenhum       | As receitas de fabrico abrangidas pela regra, com as mesmas chaves e o mesmo `match` de [Remoções de receitas](#remoções-de-receitas). Um ficheiro que não seleciona receita nenhuma é ignorado e o registo diz isso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `when`            | não         | objeto                                 | nenhum       | O que o fabricador tem de cumprir, todas as chaves indicadas: as mesmas condições de jogador de [Bloqueios de receitas](#bloqueios-de-receitas) (`tag`, `objective` com `scoreAtLeast`, `gate` e as restantes), mais `advancement` e `dimensions` (um nome como `minecraft:the_nether`, ou uma lista, em que basta um)                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `includeScripted` | não         | booleano                               | `false`      | `true`: este ficheiro também alcança receitas que os scripts acrescentam tarde. `false`: deixa-as em paz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `result`          | não         | objeto                                 | nenhum       | Alterações ao resultado: `count` (1 ou mais, nunca acima do limite da pilha), `copy` (uma lista de `damage`, `enchantments`, `name`, `nbt`) com `from` (o ingrediente de onde vêm: `armor`, `tool`, `weapon`, `book`, um item ou um nome `#` do dicionário de minérios, como na transferência), e `set` (NBT em texto, fundido no resultado)                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `remainders`      | não         | objeto                                 | nenhum       | O que um ingrediente deixa na grelha. Ou um objeto, com cada chave a ser um nome de item ou um nome `#` do dicionário de minérios e cada valor o item que fica para trás, ou uma lista de entradas com um `ingredient`, um item `returns` e, opcionalmente, `slot`, `mode`, `amount`, `damage` e `nbt`, como descreve a tabela a seguir às regras. `slot` é o índice da ranhura da grelha a partir de 0, linha a linha, o próprio índice de ranhura do inventário de fabrico: 0 a 8 na mesa de fabrico e 0 a 3 na grelha 2x2 do inventário, por isso a ranhura 5 não existe aí. A entrada aplica-se então só a essa ranhura. Sem `slot`, aplica-se a todas. Uma ranhura fora da grelha em que se fabrica regista no log uma linha com o nome da regra e a ranhura, e essa entrada é ignorada |
| `ingredients`     | não         | lista de objetos                       | nenhum       | O que a grelha tem de conter para a receita corresponder. Cada entrada precisa de pelo menos uma pilha que corresponda, e todas têm de se verificar. Caso contrário, a receita não corresponde a ninguém, automação incluída, e não aparece nenhum texto de `deny`. As chaves de cada entrada estão na tabela a seguir às regras                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `hideInViewer`    | não         | booleano                               | `false`      | `true`: as receitas que este ficheiro abrange ficam ocultas no JEI e no HEI para um jogador cujo `when` falha, e voltam assim que for cumprido. `false`: continuam listadas. Um `script` em `when` não pode ser avaliado antes de um fabrico, por isso não oculta nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `hide`            | não         | booleano                               | `false`      | `true`: o mesmo, e os itens que essas receitas produzem também ficam ocultos, no JEI, no HEI e nos separadores do modo criativo. `false`: os itens continuam listados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `tooltip`         | não         | texto                                  | nenhum       | Uma linha acrescentada à descrição de um item que este ficheiro seleciona através de `outputs`, enquanto o jogador está fora de `dimensions` ou não cumpre a equipa ou uma pontuação que o cliente conhece. As outras chaves de `when` não mostram nenhuma linha                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `deny`            | não         | texto                                  | nenhum       | Mostrado acima da barra de atalhos a um jogador cujo `when` falha, no máximo uma vez a cada 2 segundos por jogador e ficheiro. `card:<id>` mostra essa carta em vez disso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `script`          | não         | texto                                  | nenhum       | Texto de script em linha, no lugar de `scriptFile`, nunca os dois. Corre e devolve da mesma forma que `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `args`            | não         | objeto                                 | nenhum       | Os valores que o script lê como `args`. Um valor que não seja um objeto é registado e ignorado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `include`         | não         | `scripts/<nome>.js` ou uma lista deles | nenhum       | Ficheiros de script que correm primeiro, no mesmo âmbito que o script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `scriptFile`      | não         | `scripts/<nome>.js`                    | nenhum       | Um script executado para um jogador que cumpre `when`. Vê `rdpl`, `player`, `result` (uma cópia da pilha do resultado) e `inputs` (as pilhas da grelha, uma lista de cópias). Devolver uma pilha de itens faz dela o resultado, devolver `"cancel"` deixa a ranhura de resultado vazia, e qualquer outra coisa mantém o resultado e regista um erro                                                                                                                                                                                                                                                                                                                                                                                                                                          |

Uma regra pode ter um script sozinha, ao lado de `recipes`, sem outra chave. Um `when` também aceita um membro `script`, e uma regra de fabrico cujo script devolve `"cancel"` recusa o fabrico. A lista completa do contrato de script está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

Um jogador que falha `when` vê vazia a ranhura de resultado de uma receita que corresponda, na mesa de fabrico e na grelha 2x2 do inventário, e aparece `deny`; quem cumpre fabrica como de costume. A receita fica envolvida, por isso um clique normal e um shift-clique dão o mesmo resultado, e um cliente vanilla vê-o pela atualização da ranhura. Uma receita que nenhuma regra seleciona fica como está. Quando várias regras selecionam uma receita, aplicam-se por ordem de ficheiro, e a primeira cujo `when` falha termina a verificação. O fabrico através da grelha de outro mod, do JEI e da automação recebe o resultado e os restos alterados, mas não `when`, `deny` nem o script. Uma mesa de fabrico de outro mod que não usa a atualização da grelha vanilla também salta `when`, `deny` e o script, por isso fabrica a receita para toda a gente. As regras são lidas enquanto o jogo constrói as receitas no arranque. Uma regra editada aplica-se com `/rdplserver reload` às receitas que já tinham uma regra quando o jogo carregou. Uma receita que não tinha nenhuma precisa da opção de configuração `reload.recipes` ou de um reinício, e `config` `recipes.swaps` a `false` desliga a pasta. O registo resume: `Gave N crafting recipe(s) a craft rule`.

Cada entrada da lista `remainders` aceita estas chaves.

```json
{
  "remainders": [
    { "ingredient": "minecraft:iron_sword", "returns": "self", "mode": "damage", "damage": 2 },
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal", "mode": "fixed", "amount": 1 },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1, "nbt": "{Tag:1b}" }
  ]
}
```

| Chave        | Obrigatório     | Valor                                              | Predefinição | O que faz                                                                                                                                                                                                                                                                          |
| ------------ | --------------- | -------------------------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | sim             | nome de item ou nome `#` do dicionário de minérios | nenhum       | O ingrediente a que a entrada se aplica                                                                                                                                                                                                                                            |
| `returns`    | no modo `fixed` | nome de item, `self` ou `none`                     | nenhum       | O que fica na grelha: um item, `self` para reutilizar o ingrediente, ou `none` para nada                                                                                                                                                                                           |
| `slot`       | não             | int, 0 ou mais                                     | nenhum       | A ranhura da grelha, como na linha `remainders` da tabela de regras. Sem ele, todas as ranhuras                                                                                                                                                                                    |
| `mode`       | não             | `fixed`, `reuse`, `damage`, `none` ou `destroy`    | `fixed`      | `fixed` deixa `returns` como está. `reuse` devolve o ingrediente. `damage` devolve-o com `damage` retirado à sua durabilidade, e o item parte-se depois da última utilização. `none` e `destroy` não deixam nada. Um modo desconhecido regista um erro no log e conta como `fixed` |
| `amount`     | não             | int, 1 ou mais                                     | `1`          | Quantos ficam                                                                                                                                                                                                                                                                      |
| `damage`     | não             | int, 0 ou mais                                     | `1`          | Quanta durabilidade gasta cada fabrico, no modo `damage`                                                                                                                                                                                                                           |
| `nbt`        | não             | texto SNBT                                         | nenhum       | Fundido no que fica                                                                                                                                                                                                                                                                |

Cada entrada de `ingredients` aceita estas chaves.

```json
{
  "ingredients": [
    { "ingredient": "mypack:rune_blade", "slot": 4, "damaged": false, "tag": "{RuneMark:1b}", "count": 1 },
    { "ingredient": "minecraft:water_bucket", "slot": 1, "contains": "water" },
    { "ingredient": "minecraft:coal", "count": 2, "consume": 2 }
  ]
}
```

| Chave        | Obrigatório | Valor                                                   | Predefinição | O que faz                                                                           |
| ------------ | ----------- | ------------------------------------------------------- | ------------ | ----------------------------------------------------------------------------------- |
| `ingredient` | sim         | nome de item, nome `#` do dicionário de minérios ou `*` | nenhum       | O item que a ranhura da grelha tem de ter, `*` para qualquer item                   |
| `slot`       | não         | int, 0 ou mais                                          | nenhum       | A ranhura da grelha, como em `remainders`                                           |
| `damaged`    | não         | booleano                                                | `false`      | `true`: só conta um item danificado                                                 |
| `anyDamage`  | não         | booleano                                                | `false`      | `true`: o dano do item não importa                                                  |
| `tag`        | não         | texto SNBT                                              | nenhum       | NBT que o item tem de ter                                                           |
| `contains`   | não         | nome de fluido                                          | nenhum       | Um fluido que o item tem de conter                                                  |
| `count`      | não         | int, 0 ou mais                                          | `0`          | A menor quantidade de pilha que conta                                               |
| `consume`    | não         | int, 1 ou mais                                          | `1`          | Quantos são consumidos pelo fabrico                                                 |
| `nbtMatch`   | não         | `subset` ou `exact`                                     | `subset`     | Como `tag` é comparado com o NBT do item, como subconjunto ou correspondência exata |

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

Um gerador também pode construir os seus ficheiros com um script, em vez de um modelo. O script corre uma vez por correspondência e lê-o como `match`, com as chaves que os marcadores usam, pelo que `{ingot.name}` é `match.name`. Devolve os caminhos e o seu JSON, e `args` e `include` funcionam como em qualquer definição. Um gerador só com script escreve apenas pastas de assets, e `files` pode ser omitido:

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

| Chave         | Obrigatório                         | Valor                 | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ------------- | ----------------------------------- | --------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | sim, a menos que `food` seja `true` | nome de item          | nenhum       | O item, ou o item de um bloco. `:meta` depois do nome escolhe uma variante, `:*` escolhe todas, `#nome` corresponde a todos os itens com esse nome de dicionário de minérios e `*` corresponde a todos os itens. Só uma entrada em `items` o aceita, e uma entrada mais exata nunca esconde uma geral: cada entrada que corresponde acrescenta as suas linhas                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `food`        | não                                 | booleano              | `false`      | `true`: a entrada corresponde a todos os itens de comida, e `item` pode então ser omitido. `false`: só `item` escolhe os itens                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `potion`      | não                                 | nome de tipo de poção | nenhum       | Só uma entrada de `items`: as linhas mostram-se só numa pilha deste tipo de poção, como `minecraft:strong_healing` ou `minecraft:water`, para que uma garrafa, poção de arremesso ou poção de permanência possa levar linhas por tipo. Se for omitido, a entrada corresponde ao que o seu `item` corresponder. Um nome que não é um tipo de poção ignora a entrada e regista-o                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `enchantment` | sim                                 | nome de encantamento  | nenhum       | O encantamento que recebe as linhas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `lines`       | sim                                 | lista de textos       | nenhum       | Chaves de idioma ou texto simples, por ordem. Uma entrada de `items` com `clear` ou `regex` pode omitir esta chave                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `shift`       | não                                 | booleano              | `false`      | `true`: as linhas só aparecem enquanto o jogador segura Shift, para que um item possa levar uma dica curta e o resto a pedido. `false`: aparecem sempre                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `position`    | não                                 | inteiro, 0 ou mais    | nenhum       | Onde vão as linhas. `0` põe-nas logo abaixo do nome do item, ou logo abaixo do nome do encantamento numa entrada de encantamento; `1` põe-nas uma linha mais abaixo. Um número para além do fim da dica acrescenta-as no fim. Sem ele, as linhas de item vão por último e as de encantamento logo a seguir ao nome. Um número negativo é registado no log e a entrada é ignorada                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `replace`     | não                                 | booleano              | `false`      | `true`: a primeira das linhas da entrada ocupa o lugar da linha que já está em `position`, e as seguintes são acrescentadas depois dela. `false`: as linhas são acrescentadas sem remover nada. Precisa de `position`: sem ele o log diz isso e as linhas são acrescentadas no fim. Nada é substituído quando `position` está para além do fim da dica                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `when`        | não                                 | objeto                | nenhum       | Mostra as linhas só enquanto as verificações se cumprirem. `tag`: tags de fase, como em [Bloqueios de receitas](#bloqueios-de-receitas). `data`: uma verificação ou uma lista, como em [Dados sincronizados](05-creatures-and-hazards-1.md#dados-sincronizados). `worn`: um item que quem olha veste numa ranhura de armadura ou, com Baubles, numa ranhura de bauble. `holds`: um item em qualquer das mãos, e um nome de item sozinho também funciona. `advancement`: um id de progresso que o jogador completou. Também `biomes`, `dimension`, as chaves de relógio, `season`, `environments`, `gameMode`, `team`, `notTeam`, `anyTeam` e `dietAtLeast`. Cada chave dada tem de se cumprir, e um item de `worn` ou `holds` aceita `:meta` e `:*` como `item`. Qualquer outra chave é registada no log e a entrada é ignorada |
| `clear`       | não                                 | booleano              | `false`      | Só uma entrada de `items`. `true`: cada linha da dica, exceto o nome do item, é retirada primeiro, e depois as linhas da entrada são acrescentadas como de costume                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `regex`       | não                                 | texto                 | nenhum       | Só uma entrada de `items`. Uma expressão regular (sintaxe Java). Cada linha em que encontra correspondência é retirada, nunca o nome do item. Com `replace` a `true`, as linhas da entrada tomam antes o lugar da primeira linha que corresponde, e nada é acrescentado quando nenhuma linha corresponde. `position` não é necessário com `regex`. Um padrão inválido regista no log o ficheiro, o item e o padrão, e a chave é ignorada                                                                                                                                                                                                                                                                                                                                                                                        |

**Condições que o cliente não consegue testar.** Um `when` que tenha `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, `objective` com `scoreAtLeast`, `luckAtLeast` ou `luckAtMost` não é testável no cliente, por isso essa entrada é saltada com um erro.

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

- O nome do ficheiro é o código do idioma, por isso `de_de.lang` só muda o alemão. Uma pasta com ficheiros de idioma e sem `gate.json` é ignorada, com um aviso. Uma chave de `gate.json` que não seja `requires` é registada no log como aviso, e o log lista os gates que estão ativos no arranque.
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

Decide o que um dispensador faz com um item. Um ficheiro tem um objeto ou uma lista de objetos.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:sapling:1" },
  { "item": ["mypack:dust", "#dustIron"], "action": "none", "requires": ["mypack"] },
  { "food": true, "when": { "dimensionIs": "overworld" }, "scriptFile": "scripts/feed.js" }
]
```

| Chave                                     | Tipo            | Predefinição            | O que faz                                                                                                                                                                                                                                                                                                                                   |
| ----------------------------------------- | --------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | texto ou lista  | nenhum                  | Os itens que o dispensador trata. Cada um é `namespace:name` (todos os metadados), `namespace:name:meta` ou `#` e um nome de dicionário de minérios. `*` não é aceite. Um item desconhecido regista uma linha no log.                                                                                                                       |
| `food`                                    | booleano        | `false`                 | `true`: só correspondem os itens de comida, e sem `item` corresponde cada item de comida.                                                                                                                                                                                                                                                   |
| `action`                                  | texto           | nenhum                  | Uma das ações abaixo. Uma desconhecida regista uma linha no log com o nome do ficheiro e ignora a entrada. Pode ser omitida quando há um script.                                                                                                                                                                                            |
| `when`                                    | objeto          | nenhum                  | As chaves de [Quando](08-game-modes.md#quando) de um cartão, verificadas no dispensador. Quando falha, tenta-se a regra seguinte para o item e depois o comportamento que o item tinha antes.                                                                                                                                               |
| `script`, `scriptFile`, `args`, `include` | como de costume | nenhum                  | [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). O script vê `world`, `pos`, `facing` (um nome), `stack` e `rdpl`. Um valor verdadeiro significa que tratou o item e tem de reduzir a pilha ele próprio. `false` ou `null` executa `action`. Um script que falha não altera nada e regista uma linha no log. |
| `block`                                   | id de bloco     | o bloco próprio do item | Só `place`. O bloco colocado à frente do dispensador, como `namespace:name` ou `namespace:name:meta`. Um bloco desconhecido ignora a entrada.                                                                                                                                                                                               |
| `entity`                                  | id de entidade  | nenhuma                 | Só `shoot`, obrigatória. A entidade criada à frente do dispensador. Um id desconhecido, ou nenhum, ignora a entrada.                                                                                                                                                                                                                        |
| `speed`                                   | número          | `1.1`                   | Só `shoot`. A velocidade a que a entidade sai do dispensador.                                                                                                                                                                                                                                                                               |
| `inaccuracy`                              | número          | `6.0`                   | Só `shoot`. Quanto o disparo se pode desviar da frente. `0` voa em linha reta.                                                                                                                                                                                                                                                              |
| `requires`                                | lista           | nenhuma                 | Ids de pacotes que têm de estar todos carregados para a entrada se aplicar.                                                                                                                                                                                                                                                                 |

| Ação    | O que o dispensador faz                                                                                                                                       |
| ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Cospe um item, como o vanilla faz para um item que não tem comportamento.                                                                                     |
| `place` | Coloca o bloco à sua frente se esse sítio for substituível, como o ar, e gasta um item. Caso contrário, larga o item.                                         |
| `shoot` | Cria a entidade à sua frente, a deslocar-se na direção para onde o dispensador está virado, e gasta um item.                                                  |
| `fluid` | Coloca à sua frente o fluido que o item tem, como um balde cheio, e deixa o recipiente vazio na ranhura. Sem fluido, ou sem sítio substituível, larga o item. |
| `none`  | Não faz nada e mantém a pilha. O dispensador toca o seu clique de falha.                                                                                      |

A entrada substitui qualquer comportamento que o item tivesse, incluindo o do próprio item do pacote. Quando duas entradas correspondem à mesma pilha, tenta-se primeiro a lida por último. Uma regra cujo script devolve `false` ou `null` e não tem `action` passa à regra seguinte e, depois, ao comportamento que o item tinha antes. Cada reload repõe primeiro os comportamentos do jogo, por isso retirar um ficheiro restaura-os.

## Conversões de pistão

*fabrico, saque e comércio*

`<namespace>/piston_conversions/*.json`

O caminho do ficheiro dá-lhe nome no log e mais nada o lê, por isso vários ficheiros se acumulam.

Transforma um bloco noutro quando um pistão o empurra: o bloco move-se um passo e assenta como o novo bloco. Uma entrada também pode transformar um item largado noutro quando um bloco empurrado se move para o seu espaço. Um ficheiro tem um objeto ou uma lista de objetos, cada um com um `block` ou um `item`.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2", "minHarvestLevel": 0, "maxPerPush": 1 },
  { "item": "minecraft:reeds", "becomes": { "item": "minecraft:paper" }, "requires": ["mypack"] }
]
```

| Chave                                     | Tipo                  | Predefinição | O que faz                                                                                                                                                                                                                                  |
| ----------------------------------------- | --------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `block`                                   | id de bloco           | nenhuma      | O bloco que um empurrão converte. `namespace:name` abrange todos os tipos desse bloco; `namespace:name:meta` abrange só esse meta. Um bloco desconhecido regista uma linha e ignora a entrada. Indica-se `block` ou `item`, nunca os dois. |
| `item`                                    | id de item            | nenhuma      | O item largado que um empurrão converte, como `namespace:name`, `namespace:name:meta` ou `namespace:name:*` para todos os metadados.                                                                                                       |
| `becomes`                                 | id de bloco ou objeto | nenhuma      | Obrigatório. Para um `block`, em que bloco assenta, como `namespace:name` ou `namespace:name:meta`. Para um `item`, um objeto com as chaves `item` e `count` de [Conversões de explosões](#conversões-de-explosões).                       |
| `minHarvestLevel`                         | número                | nenhuma      | Só entradas de `block`. O bloco empurrado tem de exigir pelo menos este nível de colheita.                                                                                                                                                 |
| `maxPerPush`                              | número                | `0`          | O máximo de conversões que esta entrada faz num empurrão. `0` é sem limite.                                                                                                                                                                |
| `when`                                    | objeto                | nenhuma      | As chaves de [Quando](08-game-modes.md#quando) de um cartão, verificadas onde o bloco empurrado assenta.                                                                                                                                   |
| `script`, `scriptFile`, `args`, `include` | como de costume       | nenhuma      | [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). Um valor verdadeiro converte; `false` ou uma falha deixa as coisas como estão, e uma falha regista uma linha no log.                                       |
| `requires`                                | lista                 | nenhuma      | Ids de pacotes que têm de estar todos carregados para a entrada se aplicar.                                                                                                                                                                |

As entradas de `item` e as que têm `maxPerPush`, `when` ou um script correm só no servidor, por isso um cliente vê o bloco antigo a mover-se e o novo quando assenta.

Só um empurrão converte: um pistão pegajoso que puxa um bloco de volta deixa-o como está. Uma regra com meta vence uma regra para o bloco inteiro, e quando duas entradas indicam o mesmo bloco, vence a lida por último. Os blocos que o pistão parte em vez de mover, como as flores, não são convertidos, e um item largado só converte através de uma entrada `item`. O bloco mostra o seu novo aspeto enquanto se move, e um mundo gravado a meio de um empurrão guarda o novo bloco. Num servidor cujos jogadores não têm o pacote, estes veem o bloco antigo a mover-se e o novo quando assenta. Cada reload começa sem regras, por isso retirar um ficheiro faz parar a conversão. Um carregamento regista `Loaded N piston conversion(s)`.

## Conversões de itens no mundo

*fabrico, saque e comércio*

`<namespace>/item_in_fluid/*.json`, `<namespace>/burn_conversions/*.json`

O caminho do ficheiro dá-lhe nome no log e mais nada o lê, por isso vários ficheiros se acumulam.

Um item largado transforma-se noutro item, depois de ficar algum tempo num fluido ou quando o fogo lhe causa dano. Cada ficheiro tem uma conversão.

Um ficheiro `item_in_fluid`:

```json
{ "item": "minecraft:sand", "fluid": "water", "becomes": { "item": "minecraft:clay_ball", "count": 2 }, "ticks": 40 }
```

Um ficheiro `item_in_fluid` com várias entradas:

```json
{
  "inputs": [
    { "item": "minecraft:sand", "count": 4 },
    { "item": "minecraft:bucket", "consume": false }
  ],
  "fluid": "lava",
  "fluidConsume": true,
  "ticks": 1,
  "becomes": { "block": "minecraft:glass" }
}
```

Um ficheiro `burn_conversions`:

```json
{ "item": "minecraft:log:*", "becomes": { "item": "minecraft:coal:1" }, "ticks": 40, "requires": ["mypack"] }
```

| Chave                                     | Tipo            | Predefinição | O que faz                                                                                                                                                                                                                                                                   |
| ----------------------------------------- | --------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | id de item      | nenhuma      | O item largado que se converte, como `namespace:name`, `namespace:name:meta` ou `namespace:name:*` para todos os metadados. Um item desconhecido regista uma linha com o nome do ficheiro e o id, e o ficheiro é ignorado. Obrigatório, a menos que `inputs` seja indicado. |
| `inputs`                                  | lista           | nenhuma      | Só `item_in_fluid`, em vez de `item`. Objetos com `item`, `count` (`1`) e `consume` (`true`: os itens são gastos; `false`: só têm de estar lá). Todos têm de estar no mesmo espaço de bloco.                                                                                |
| `fluid`                                   | nome de fluido  | nenhum       | Só `item_in_fluid`, obrigatória. O fluido em que o item tem de estar: `water`, `lava`, o nome de um fluido do Forge ou o id do seu bloco. Fluido parado e a correr contam ambos. Um nome que não corresponde a nenhum fluido colocável ignora o ficheiro.                   |
| `fluidConsume`                            | booleano        | `false`      | Só `item_in_fluid`. `true`: o bloco de fluido é removido pela conversão.                                                                                                                                                                                                    |
| `ticks`                                   | número          | `20` / `0`   | Em `item_in_fluid`, quantos ticks do jogo (20 por segundo) o item tem de permanecer no fluido; sair dele recomeça a contagem. Em `burn_conversions`, quanto tempo o item tem de sofrer dano de fogo antes de se converter, `0` de imediato; entretanto fica ileso.          |
| `becomes`                                 | objeto          | nenhum       | Obrigatório. Em que o item se transforma, com as chaves abaixo.                                                                                                                                                                                                             |
| `when`                                    | objeto          | nenhuma      | As chaves de [Quando](08-game-modes.md#quando) de um cartão, verificadas onde o item está.                                                                                                                                                                                  |
| `script`, `scriptFile`, `args`, `include` | como de costume | nenhuma      | [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). O script vê o item largado como `entity`. Um valor verdadeiro converte; `false` ou uma falha deixa-o como está, e uma falha regista uma linha no log.                                       |
| `requires`                                | lista           | nenhuma      | Ids de pacotes que têm de estar todos carregados para o ficheiro se aplicar.                                                                                                                                                                                                |

| Chave de `becomes` | Tipo        | Predefinição | O que faz                                                                                                                                    |
| ------------------ | ----------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`             | id de item  | nenhuma      | O resultado, como `namespace:name` ou `namespace:name:meta`, com NBT entre chavetas depois, se for preciso. Opcional com `block` ou `fluid`. |
| `count`            | número      | `1`          | Quantos resultados dá cada item de entrada, ou cada conjunto de `inputs`.                                                                    |
| `block`            | id de bloco | nenhuma      | Só `item_in_fluid`. O bloco que toma o lugar do fluido. Não junto com `fluid`.                                                               |
| `fluid`            | fluido      | nenhuma      | Só `item_in_fluid`. O fluido que toma o lugar do original. Não junto com `block`.                                                            |

Com `block`, `fluid` ou `fluidConsume`, uma conversão de cada vez acontece e gasta um de cada entrada, ou `count` de cada uma em `inputs`.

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

| Chave                                     | Tipo               | Predefinição | O que faz                                                                                                                                                                                                                                                     |
| ----------------------------------------- | ------------------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id de bloco        | nenhuma      | Um bloco que a explosão partiria. `namespace:name` abrange todos os tipos desse bloco; `namespace:name:meta` abrange só esse meta. Um bloco desconhecido regista uma linha e ignora a entrada. Usar `block` ou `item`, nunca os dois.                         |
| `item`                                    | id de item         | nenhuma      | Um item largado que a explosão apanha, como `namespace:name`, `namespace:name:meta` ou `namespace:name:*` para todos os metas. Um item desconhecido regista uma linha e ignora a entrada.                                                                     |
| `becomes`                                 | id de bloco/objeto | nenhuma      | Obrigatório. Para um `block`, o bloco que fica no seu lugar, como `namespace:name` ou `namespace:name:meta`. Para um `item`, um objeto com as chaves abaixo.                                                                                                  |
| `chance`                                  | número             | `1.0`        | De 0 a 1. A probabilidade de cada bloco apanhado ou pilha largada se converter.                                                                                                                                                                               |
| `when`                                    | objeto             | nenhuma      | As chaves de [Quando](08-game-modes.md#quando) de um cartão, verificadas no bloco ou item.                                                                                                                                                                    |
| `script`, `scriptFile`, `args`, `include` | como de costume    | nenhuma      | [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). Um valor verdadeiro converte; `false` ou uma falha deixa as coisas como estão, e uma falha regista uma linha no log. O script de uma entrada de item vê o item como `entity`. |
| `requires`                                | lista              | nenhuma      | Ids de pacotes que têm de estar todos carregados para a entrada se aplicar.                                                                                                                                                                                   |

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

Qualquer tabela de saque pode também usar a condição de script e a função de script próprias do RDPL, num conjunto injetado ou em qualquer outro sítio.

A condição `rdpl:script` recebe as chaves de [Quando](08-game-modes.md#quando) de um cartão e as chaves de script, escritas diretamente na condição. O jogador é quem matou, senão avalia-se o mob saqueado, senão a posição. Um erro conta como falso.

```json
{ "condition": "rdpl:script", "tag": "guard", "scriptFile": "scripts/rare_drop.js" }
```

A função `rdpl:script` executa um script sobre a pilha largada. Vê `item`, `entity` (o mob saqueado), `player` (quem matou), `pos` e `rdpl`. Uma pilha de itens que devolva substitui o item largado; `false`, `null` ou uma falha mantêm-no. Precisa de `script` ou `scriptFile`.

```json
{ "function": "rdpl:script", "scriptFile": "scripts/polish.js", "args": { "value": 5 } }
```

Ambas recebem [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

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

| Chave                                                                                                          | Obrigatória              | Valor                                                                        | Padrão   | O que faz                                                                                                                                                                                                                                                                                              |
| -------------------------------------------------------------------------------------------------------------- | ------------------------ | ---------------------------------------------------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`                                                                                                     | não                      | lista de textos                                                              | nenhum   | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                          |
| `entities`                                                                                                     | sim                      | lista de nomes, tipos, equipas ou tags de entidades                          | nenhum   | Os mobs a que o ficheiro se aplica, do vanilla ou de qualquer mod: ids, um tipo (`#monster`, `#creature`, `#ambient`, `#water_creature`, ou `#skeleton` para todos os tipos de esqueleto), `team:<team>` para membros de uma equipa da scoreboard, `tag:<tag>` para entidades com essa tag de comando. |
| `includeVariants`                                                                                              | não                      | booleano                                                                     | `false`  | `true`: uma variante de entidade também conta como a entidade em que se baseia, por isso uma variante de `minecraft:zombie` segue a regra listada para o zombie. `false`: só conta o id exato                                                                                                          |
| `strip`                                                                                                        | não                      | lista de ids de item (`id:meta`), ou `#` e um nome do dicionário de minérios | nenhum   | Retirados dos drops desses mobs                                                                                                                                                                                                                                                                        |
| `stripTagged`                                                                                                  | não                      | booleano                                                                     | `false`  | `true`: uma pilha com NBT além do dano (encantada, com nome) é retirada dos drops, como faz `strip`. `false`: é mantida                                                                                                                                                                                |
| `replace`                                                                                                      | não                      | objeto, item para item                                                       | nenhum   | Cada drop do primeiro item (`id` ou `id:meta`; sem meta, qualquer meta corresponde) passa a ser o segundo item, mantendo a quantidade. Quando o novo item tem subtipos, o meta do drop também é mantido. Corre depois de `strip` e antes de `adds`. Um ficheiro só com `replace` é válido              |
| `except`                                                                                                       | não                      | lista de nomes, tipos, equipas ou tags de entidades                          | nenhum   | Mobs que o ficheiro deixa de fora mesmo que `entities` os indique, nas mesmas formas                                                                                                                                                                                                                   |
| `adds`                                                                                                         | não                      | lista de objetos                                                             | nenhum   | Pilhas acrescentadas aos drops, por ordem                                                                                                                                                                                                                                                              |
| `adds[].item`                                                                                                  | sim, exceto `experience` | id de item, `id:meta`                                                        | nenhum   | O que é acrescentado                                                                                                                                                                                                                                                                                   |
| `adds[].count`                                                                                                 | não                      | int, ou `{min, max}`                                                         | `1`      | O tamanho da pilha                                                                                                                                                                                                                                                                                     |
| `adds[].chance`                                                                                                | não                      | float de 0 a 1                                                               | `1.0`    | Sorteado uma vez por morte                                                                                                                                                                                                                                                                             |
| `adds[].killerHolds`                                                                                           | não                      | lista de ids de item ou nomes `#` do dicionário de minérios                  | nenhum   | A mão principal do matador segura um destes                                                                                                                                                                                                                                                            |
| `adds[].damageTypes`                                                                                           | não                      | lista de nomes de fonte de dano                                              | nenhum   | O dano que matou o mob é um destes. O dano de fogo de artifício é `fireworks`, e o dano instantâneo e a vida instantânea em mortos-vivos são `magic`                                                                                                                                                   |
| `adds[].requireAll`                                                                                            | não                      | booleano                                                                     | `false`  | Com `false`, basta `killerHolds` ou `damageTypes`; com `true`, são precisos os dois. Sem nenhum dos dois, a adição vale sempre                                                                                                                                                                         |
| `adds[].unlessDropped`                                                                                         | não                      | lista de ids de item (`id:meta`; sem meta, qualquer meta vale)               | nenhum   | A adição é ignorada quando os drops, incluindo as adições anteriores, já trazem um destes                                                                                                                                                                                                              |
| `adds[].ifDropped`                                                                                             | não                      | lista de ids de item (`id:meta`; sem meta, qualquer meta corresponde)        | nenhum   | O acréscimo só se aplica quando os drops, incluindo as adições anteriores, trazem pelo menos um destes                                                                                                                                                                                                 |
| `adds[].experience`                                                                                            | não                      | número ou `baixo-alto`                                                       | nenhum   | Orbes de experiência geradas no mob quando o acréscimo se aplica, sorteadas uniformemente dentro do intervalo. Sem `item`, o acréscimo dá só a experiência. `chance`, as condições de abate e `runs` aplicam-se como num item. `count` e `looting` alteram só o item                                   |
| `when`                                                                                                         | não                      | objeto                                                                       | nenhum   | Julga o mob onde está: as chaves de mundo como em `where`, mais `script`, que vê o mob como `entity`. Chaves que precisam de um jogador, como `advancement` ou um estatuto, não são verificadas para um mob. Um mob que a falha é saltado pelo ficheiro                                                |
| `ranks`                                                                                                        | não                      | lista de nomes de patentes                                                   | qualquer | O ficheiro aplica-se só a um mob de uma destas [patentes](05-creatures-and-hazards-1.md#níveis-de-mobs). Ausente significa todos os mobs, com ou sem patente                                                                                                                                           |
| `where`                                                                                                        | não                      | objeto                                                                       | nenhum   | `dimensions`, `environments`, `seasons`, `biomes` e `structures`, verificados no mob. Ausente significa em todo o lado. Também permitido num acréscimo                                                                                                                                                 |
| `adds[].killerWears`                                                                                           | não                      | lista de ids de itens ou nomes de dicionário de minérios com `#`             | nenhum   | O assassino, um jogador, usa um destes numa ranhura de armadura ou numa ranhura do Baubles. Somado a `killerHolds`: ambos têm de se verificar                                                                                                                                                          |
| `adds[].advancement`                                                                                           | não                      | `namespace:path`                                                             | nenhum   | O acréscimo só se aplica quando um jogador matou o mob e tem este avanço                                                                                                                                                                                                                               |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não                      | como num bloqueio de receita                                                 | nenhum   | O estatuto que o jogador assassino precisa, verificado como num bloqueio de receita. Um abate feito por algo que não seja um jogador nunca cumpre nenhum                                                                                                                                               |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | não                      | número decimal                                                               | nenhum   | A Sorte do jogador que fez o abate tem de ser pelo menos, ou no máximo, este valor. Um abate por algo que não seja um jogador nunca cumpre nenhum                                                                                                                                                      |
| `adds[].runs`                                                                                                  | não                      | id de função                                                                 | nenhum   | Uma função executada sempre que o acréscimo se aplica, como o jogador assassino, ou no mob quando nenhum jogador o matou                                                                                                                                                                               |
| `script`, `scriptFile`, `args`, `include`                                                                      | não                      | como de costume                                                              | nenhum   | Um script para o ficheiro inteiro, executado depois das remoções e das adições: [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição)                                                                                                                                         |
| `adds[].script`                                                                                                | não                      | texto                                                                        | nenhum   | Texto de script em linha, no lugar de `adds[].scriptFile`, nunca os dois. Vê `entity`, o mob, com `drops` ao lado. Devolver `"cancel"` limpa as quedas do mob                                                                                                                                          |
| `adds[].scriptFile`                                                                                            | não                      | `scripts/<nome>.js`                                                          | nenhum   | Um ficheiro de script executado da mesma forma que `adds[].script`, no lugar dele                                                                                                                                                                                                                      |
| `adds[].args`                                                                                                  | não                      | objeto                                                                       | nenhum   | Os valores que o script lê como `args`. Um valor que não seja um objeto é registado e ignorado                                                                                                                                                                                                         |
| `adds[].include`                                                                                               | não                      | `scripts/<nome>.js` ou uma lista deles                                       | nenhum   | Ficheiros de script que correm primeiro, no mesmo âmbito que o script                                                                                                                                                                                                                                  |
| `adds[].looting`                                                                                               | não                      | int                                                                          | `0`      | Itens extra acrescentados por cada nível de Pilhagem na arma do assassino                                                                                                                                                                                                                              |
| `adds[].playerOnly`                                                                                            | não                      | booleano                                                                     | `false`  | `true`: o acréscimo só se aplica quando um jogador matou o mob, por isso um abate por `/kill`, fogo ou outro mob não acrescenta nada                                                                                                                                                                   |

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
