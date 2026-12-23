[Índice](../../HOWTO.md#português-brasil) · [← Anterior](03-blocks-and-items-2.md) · [Próximo →](05-creatures-and-hazards.md)

# Criação, saque e comércio

## Blocos e itens desativados

*criação, saque e comércio*

`<namespace>/disabled/*.json`

O nome do arquivo é de sua escolha, só a pasta é lida, e vários arquivos se acumulam.

Tira blocos e itens de jogo sem removê-los do registro, então os mundos mantêm seus ids e apagar o arquivo traz tudo de volta. Conteúdo do vanilla, de mods e de pacotes é tratado igualmente, incluindo os blocos e itens do próprio pacote, e um bloco desativado desativa o seu item assim como um item desativado desativa o seu bloco.

```json
{
  "requires": ["thermal"],
  "names": ["thermal:tin_ore", "thermal:deepslate_tin_ore", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "tags": ["forge:ores/tin"],
  "hideOnly": false,
  "untag": ["minecraft:stick"],
  "fluids": ["minecraft:water"],
  "withPlacedForm": true,
  "bridges": true
}
```

| Chave            | Obrigatória | Valor                                   | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ---------------- | ----------- | --------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | não         | lista de nomes de blocos e itens        | nenhum  | O que é desativado. Um nome terminado em `*` corresponde a todo nome que começa com o restante. `"@tab:building_blocks"` corresponde a todo item dessa aba criativa, escrita com o id da aba após `@tab:` (sem namespace vale `minecraft`); uma aba desconhecida registra um erro que lista as abas conhecidas e não corresponde a nada. `"*"` sozinho significa tudo                                                                                                                                                                                                                                                                                                                    |
| `namespaces`     | não         | lista de ids de mods                    | nenhum  | Todos os blocos e itens do mod                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `tags`           | não         | lista de nomes de tags                  | nenhum  | Todo item da tag de itens e todo bloco da tag de blocos com esse nome, e ambas as tags ficam vazias. Um `#` no início é permitido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `hideOnly`       | não         | `true` ou `false`                       | `false` | `true` faz este arquivo esconder o que lista só no JEI. Esses blocos e itens continuam podendo ser fabricados, colocados e usados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `untag`          | não         | lista de nomes de blocos e itens        | nenhum  | Tira os itens listados de todas as tags de itens ao carregar. Eles continuam em jogo, ao contrário dos desativados. Os nomes se escrevem como em `names`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `hideCategories` | não         | lista de ids de tipos de receita do JEI | nenhum  | Categorias de receita do JEI a esconder, pelo id que o JEI dá à categoria, como `minecraft:smelting` para receitas de fornalha. Toda categoria listada some do JEI e do HEI, junto com as suas receitas. É lida de todo arquivo, qualquer que seja o valor de `hideOnly`, e não muda nada para o próprio jogo. Um id que não é válido, ou que nenhum plugin carregado registra, é registrado no log como erro ("Disabled file hides JEI category") e a categoria continua aparecendo como antes. Não faz nada sem JEI ou HEI. Um pacote que esconde categorias sem um arquivo desativado faz isso em um [arquivo de visualização](10-other-mods.md#arquivos-de-visualizador-de-receitas) |
| `fluids`         | não         | lista de nomes de fluidos               | nenhum  | Tira os fluidos listados de todas as tags de fluidos ao carregar. Eles continuam em jogo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `requires`       | não         | lista de ids de mods                    | nenhum  | O arquivo é ignorado a menos que todos estejam carregados. Entradas `config:` e `file:` funcionam como em todo o resto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `withPlacedForm` | não         | `true` ou `false`                       | `false` | `true` também desativa, para cada item que este arquivo seleciona, o item em que ele é colocado. Um bloco colocado escolhido apenas por uma tag de item não entra na tag de blocos desativados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `bridges`        | não         | `true` ou `false`                       | `false` | `true` também remove qualquer receita cujos dados nomeiem um item desativado como saída, ou apenas itens desativados em um slot, o que alcança os tipos de receita de outros mods. Um arquivo que define essa chave como `true` a ativa para todo arquivo desativado                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `dimensions`     | não         | lista de dimensões                      | nenhum  | Limita o que o arquivo desativa para uso, colocação, coleta e varredura a estas dimensões, por nome como `the_nether` ou por id completo como `minecraft:the_nether`. Receitas, saques e trocas continuam desativados em todos os lugares. Um arquivo sem este campo desativa em todos os lugares                                                                                                                                                                                                                                                                                                                                                                                        |

Um bloco ou item desativado:

- some de todas as abas criativas e da aba de busca, e fica oculto no JEI
- não tem receita que o produza ou o use: toda receita de qualquer tipo que o tenha como resultado some, seja de criação, cozimento, cortapedra ou ferraria, e o mesmo vale para toda receita com um slot que só ele pode preencher. Um slot que também aceita outra coisa mantém a sua receita, e um slot de tag simplesmente a perde junto com a tag
- é retirado de toda tag de itens e de blocos, e passa a constar em `resourcedatapackloader:disabled`
- é removido de todo sorteio de saque, seja de baús, mobs ou pesca, dos drops de blocos e das trocas de aldeões e do comerciante andarilho, e uma pilha dele que cai some
- não pode ser colocado, usado, brandido nem coletado, e a pilha na mão é apagada quando o jogador tenta
- é apagado onde quer que uma pilha dele apareça: do inventário e do baú do End de um jogador ao entrar e a cada segundo depois, de qualquer contêiner quando um jogador o abre, e de baús e outros inventários quando o seu chunk carrega
- é removido do mundo onde estiver colocado: cada bloco dele vira ar, junto com a sua entidade de bloco, quando o seu chunk carrega

Para trocar blocos colocados por outra coisa em vez de removê-los, dê a eles uma linha `blockReplacements` como `thermal:tin_ore=minecraft:stone` no modelo de mundo, veja [Substituições](09-control-1.md#substituições). Um bloco que o processo de substituição troca fica a cargo dele. As receitas que outro mod mantém dentro de suas próprias máquinas pertencem a esse mod e não são alcançadas. Ocultar das abas criativas e do JEI acontece no cliente, então um cliente vanilla ainda lista o item. `content.disabled` na config desliga a pasta.

Para esvaziar uma tag mantendo os seus itens em jogo, use um arquivo de tag com `"replace": true` e um `"values": []` vazio, veja [Tags](03-blocks-and-items-2.md#tags).

## Bloqueios de itens

*criação, saque e comércio*

`<namespace>/item_locks/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam. Oculta itens das abas criativas, da busca criativa e do JEI de um jogador até que ele conquiste um avanço.

```json
{
  "advancement": "mypack:deep_miner",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "tags": ["forge:ingots/tin"],
  "recipes": true,
  "message": "Only the miners team can craft this",
  "withPlacedForm": true
}
```

| Chave                                                                                                   | Obrigatória | Valor                          | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                           |
| ------------------------------------------------------------------------------------------------------- | ----------- | ------------------------------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | sim         | `namespace:path`               | nenhum  | O avanço que o jogador precisa ter conquistado para que esses itens apareçam para ele. Um arquivo sem avanço continua bloqueado para todos, assim como um que cita um avanço que nenhum pack define; o registro avisa ao iniciar o servidor                                                                                         |
| `names`                                                                                                 | não         | lista de nomes de itens        | nenhum  | O que é bloqueado. Um nome terminado em `*` casa com todo nome que começa com o restante. `"@tab:building_blocks"` casa com todo item dessa aba criativa, como em um arquivo de desativação. `"*"` sozinho significa tudo                                                                                                           |
| `namespaces`                                                                                            | não         | lista de ids de mods           | nenhum  | Todo item do mod                                                                                                                                                                                                                                                                                                                    |
| `tags`                                                                                                  | não         | lista de tags de itens         | nenhum  | Todo item na tag                                                                                                                                                                                                                                                                                                                    |
| `requires`                                                                                              | não         | lista de ids de mods           | nenhum  | O arquivo é ignorado a menos que todos estejam carregados. Entradas `config:` e `file:` funcionam como em todo o resto                                                                                                                                                                                                              |
| `recipes`                                                                                               | não         | `true` ou `false`              | `false` | `true` também barra a criação: uma receita de criação cujo resultado é um destes itens mostra um espaço de resultado vazio enquanto o bloqueio está fechado para aquele jogador, do mesmo jeito que um [bloqueio de receita](#bloqueios-de-receitas) faz. Um jogador que cumpriu o bloqueio cria normalmente                        |
| `message`                                                                                               | não         | texto ou `card:<id>`           | nenhum  | Texto simples, não uma chave de idioma, mostrado em vermelho com as marcações de texto usuais (negrito, itálico, código) acima da barra de atalhos quando o bloqueio impede uma criação, então só com `recipes` definido como `true`, no máximo uma vez a cada 2 segundos. `card:<id>` mostra esse cartão no lugar                  |
| `withPlacedForm`                                                                                        | não         | `true` ou `false`              | `false` | `true` também bloqueia, para cada item que este arquivo seleciona, o item em que ele é colocado                                                                                                                                                                                                                                     |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como em um bloqueio de receita | nenhum  | A posição que um jogador precisa ter, verificada como em um bloqueio de receita. Com `advancement` definido, o jogador precisa dos dois                                                                                                                                                                                             |
| `data`                                                                                                  | não         | objeto ou lista de objetos     | nenhum  | Verificações de dados sincronizados que o jogador precisa atender, escritas como o `data` de um portão de spawn. Todas as verificações precisam valer                                                                                                                                                                               |
| `worn`                                                                                                  | não         | nome de item                   | nenhum  | Um item que o jogador precisa vestir em um slot de armadura, ou em um slot de Curios quando Curios está instalado                                                                                                                                                                                                                   |
| `gate`                                                                                                  | não         | id de portão                   | nenhum  | Um [portão](06-the-world-1.md#passagens) que o jogador precisa ter desbloqueado. Um portão que nada define nunca abre                                                                                                                                                                                                               |
| `fluids`                                                                                                | não         | lista de nomes de fluido       | nenhum  | Todo item que contém um destes fluidos, como um balde cheio ou um item de tanque. Os nomes são ids de fluido completos, como `minecraft:lava`                                                                                                                                                                                       |
| `tooltip`                                                                                               | não         | texto                          | nenhum  | Uma linha acrescentada à dica de um item bloqueado enquanto a condição de `team`, `notTeam`, `anyTeam` ou de placar do jogador falha. O cliente vê os times sempre e um placar só quando o placar enviou esse objetivo, então um bloqueio que espera por `tag`, `dietAtLeast`, `data`, `worn`, `gate` ou um avanço não mostra linha |

Um item bloqueado fica oculto nas abas criativas, na busca criativa e no JEI de um jogador até que ele conquiste o avanço. Isso vale para cada jogador, e o servidor informa a cada cliente quais bloqueios estão abertos para aquele jogador.  Um bloqueio muda apenas o que as listas mostram: o uso é segurado pelos [Bloqueios de receitas](#bloqueios-de-receitas) e por `anvils`, e [Blocos e itens desativados](#blocos-e-itens-desativados) retira um item de jogo para todos. Vários arquivos se acumulam, e um item que corresponde a dois arquivos exige os dois avanços. Um arquivo que não seleciona nenhum item é ignorado e o registro avisa. `content.itemLocks` na config desativa a pasta.

## Pesos de itens

*criação, saque e comércio*

`<namespace>/weights/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam. Dá aos itens um peso carregado e um limite de carga, e deixa o jogador mais lento em degraus conforme a carga passa desse limite. Nada é pesado enquanto nenhum peso estiver carregado. `content.weights` na config: `true` pesa o que os pacotes carregam; `false` não pesa nada, seja o que for que os pacotes carreguem.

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
    { "worn": ["mypack:strap_belt"], "add": 25 }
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
  "hud": { "show": "tiers", "anchor": "hotbar", "x": 0, "y": 0, "inventory": true },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone*"], "weight": 1.5 },
    { "tags": ["forge:storage_blocks/iron"], "weight": 8 },
    { "namespaces": ["mypack"], "weight": 1 },
    { "names": ["minecraft:feather"], "weight": 0 }
  ]
}
```

| Chave             | Obrigatória | Valor                      | Padrão      | O que faz                                                                                                                      |
| ----------------- | ----------- | -------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `requires`        | não         | lista de ids de mods       | nenhum      | O arquivo é ignorado a menos que todos estejam carregados. As entradas `config:` e `file:` funcionam como em todo o resto      |
| `unit`            | não         | texto                      | `""`        | Rótulo dos números, como `kg`. O último arquivo a definir vence                                                                |
| `default`         | não         | número a partir de 0       | `0`         | Peso de qualquer item que nenhuma entrada nomeie. `0` deixa livres os itens sem nome                                           |
| `limit`           | não         | número acima de 0          | nenhum      | O limite de carga. Sem ele, os pesos são contados, mas nada é aplicado                                                         |
| `hardLimit`       | não         | número acima de 0          | nenhum      | Um teto rígido como múltiplo de `limit` (`1.1` quer dizer 110 por cento). Acima dele, é recusado o que `hardLimitMode` indicar |
| `hardLimitMode`   | não         | `pickup`, `take` ou `both` | `both`      | Qual forma de ganhar itens o teto rígido recusa, veja abaixo                                                                   |
| `stackBudget`     | não         | número acima de 0          | nenhum      | Reduz o tamanho máximo de pilha de cada item com peso para este valor dividido pelo peso do item, veja abaixo                  |
| `stackBudgetMin`  | não         | número inteiro de 1 a 64   | `1`         | O menor tamanho máximo de pilha que `stackBudget` define                                                                       |
| `bonuses`         | não         | lista de entradas de bônus | nenhum      | Cada uma soma ao limite enquanto a condição vale, veja abaixo                                                                  |
| `tiers`           | não         | lista de entradas de nível | nenhum      | Degraus de sobrecarga, veja abaixo                                                                                             |
| `containerFactor` | não         | número a partir de 0       | `1.0`       | Parcela do conteúdo de um contêiner carregado que conta. O peso do próprio contêiner sempre conta por inteiro                  |
| `countContents`   | não         | `none`, `rdpl` ou `all`    | `rdpl`      | Quais contêineres carregados contam o conteúdo, veja abaixo                                                                    |
| `wornFactor`      | não         | número a partir de 0       | `1.0`       | Parcela dos slots de armadura e Curios que conta                                                                               |
| `creative`        | não         | booleano                   | `false`     | `true`: jogadores no modo criativo ficam sobrecarregados. `false`: não ficam. Espectadores nunca ficam                         |
| `tooltip`         | não         | booleano                   | `true`      | `true`: as dicas dos itens mostram os pesos, veja abaixo. `false`: não mostram                                                 |
| `hud`             | não         | objeto                     | veja abaixo | A barra de peso e a linha do inventário, veja abaixo                                                                           |
| `items`           | não         | lista de entradas de item  | nenhum      | O peso de cada item ou grupo, veja abaixo                                                                                      |

`items` é uma lista de entradas. Cada uma recebe `weight` (um número a partir de 0, obrigatório; uma entrada sem ele é ignorada, com uma linha no registro) e pelo menos uma forma de escolher os itens: `names` (as mesmas formas do resto: `namespace:name`, e um `*` final para todo nome que começa com o restante; um nome de bloco pesa o seu item), `namespaces` (todo item do mod) ou `tags` (todo item na tag de itens, escrito como `namespace:path` sem `#`). Quando mais de uma regra casa com um item, vence a mais específica, nesta ordem: a chave `weight` no arquivo do item, do bloco ou de um override; uma entrada `names`; `tags`; `namespaces` ou um prefixo `*` final; e `default`. Uma chave `oreDict` não é lida nesta linha e registra um aviso.

`bonuses` é uma lista de entradas que cada uma soma `add` ao limite enquanto uma condição vale. `add` é um número, obrigatório, e pode ser negativo. `advancement` (`namespace:path`) vale depois que o jogador o conquistou, e `worn` (uma lista de nomes de itens) vale enquanto um deles estiver vestido em um slot de armadura, na mão secundária ou em Curios. Uma entrada sem nenhuma das duas condições é ignorada, e o registro informa.

`tiers` é uma lista de degraus, ordenada por `above`, que é um múltiplo de `limit` (`0.75` quer dizer 75 por cento). Vale o nível mais alto atingido, e os níveis não se acumulam. Cada degrau recebe `above` (um número acima de 0, obrigatório), `speed` (de -1 a 0, padrão `0`, a mudança na velocidade de movimento, então `-0.25` é 25 por cento mais lento), `sprint` (booleano, padrão `true`, `false` impede de correr), `jump` (booleano, padrão `true`, `false` impede de pular), `exhaustion` (um número a partir de 0, padrão `0`, exaustão extra de fome por segundo), `effects` (uma lista dos mesmos objetos que os efeitos de comida recebem, mantida enquanto o jogador está no nível e renovada a cada 2 segundos, com partículas ocultas) `color` (uma cor hexadecimal, como `FF8800`, padrão `FFFFFF`, a cor da barra de peso enquanto o jogador está no nível), e `message` (texto ou uma chave de idioma, mostrado na barra de ação quando o jogador entra no nível).

O que o jogador vê: com `tooltip` definido como `true`, a dica de um item termina em uma linha cinza com o peso dele, mais o peso da pilha inteira quando há mais de uma, e um contêiner carregado acrescenta uma linha com o peso do conteúdo. `hud` aceita `show` (`never`, `tiers` ou `always`, padrão `tiers`, que mostra a barra só quando o primeiro nível é atingido) e `inventory` (booleano, padrão `true`, uma linha com o total e o limite sob a janela do inventário). `anchor` escolhe onde a barra fica: `hotbar` (padrão, à direita da barra de atalhos), `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` ou `bottom_right`. `x` e `y` (números inteiros, padrão `0`) a deslocam depois em pixels da GUI, `x` para a direita e `y` para baixo; nada é limitado, então uma barra movida para fora da tela não aparece. A barra fica cheia em `limit` vezes `hardLimit` (em `limit` sem `hardLimit`) e assume a `color` do nível atual. Nada disso é desenhado enquanto a opção de config `vanillaClients` estiver `true`.

| Chave           | Tipo     | Padrão  | O que faz                                                                                                                                    |
| --------------- | -------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `hud.actionBar` | booleano | `false` | `true`: cada vez que o jogador passa para um novo degrau, a barra de ação mostra o peso dele, o limite, o degrau e a velocidade de movimento |

`hardLimit` recusa itens que levariam o jogador além de `limit` vezes `hardLimit`. Com `pickup` ou `both`, o jogador pega de uma pilha largada apenas o que cabe, o resto fica no chão, e a barra de ação avisa que está pesado demais. Com `take` ou `both`, um clique que levaria o jogador além do teto é recusado e nada se move: tirar de um baú ou outro contêiner, a saída de uma mesa de criação ou de uma fornalha, ou um contêiner carregado aberto (na proporção de `containerFactor`, então nunca com `1`). Um clique esquerdo ou shift-clique pesa a pilha inteira, um clique direito a metade dela arredondada para cima, e a barra de ação avisa que está pesado demais. Não verificado: um shift-clique na saída de uma mesa de criação pesa só a primeira fabricação, e um slot de outro mod que sobrescreve `mayPickup` sem chamar o original, como o `SlotItemHandler` do Forge usado por muitos blocos de armazenamento modificados. `stackBudget` define o tamanho máximo de pilha de cada item como `stackBudget` dividido pelo peso dele, arredondado para baixo, nunca abaixo de `stackBudgetMin` e nunca acima do tamanho máximo próprio do item. Um item com vários pesos de metadados usa o mais pesado; itens com durabilidade, itens que já empilham de 1 em 1 e itens de peso 0 mantêm o tamanho máximo de pilha. `/give` e outros comandos então recusam uma quantidade acima do novo tamanho máximo de pilha.

O que conta como carregado: o inventário principal e a barra de atalhos, a mão secundária, a pilha no cursor, os slots de armadura e Curios (vezes `wornFactor`), um bloco carregado com o recurso de transporte do RDPL, e os contêineres carregados conforme `countContents` permite. Um baú aberto, o baú do End e os itens no chão não contam. `countContents` aceita `none` (só o próprio item contêiner), `rdpl` (bolsas e itens contêiner do RDPL) ou `all` (também qualquer outro item carregado que tenha itens dentro, como uma shulker box ou a mochila de outro mod, por meio de um item handler ou dos dados de entidade de bloco do item com uma lista `Items`, aninhado até 3 níveis). `containerFactor` define a parcela do conteúdo de um contêiner que conta.

Os valores são guardados em milésimos. O total é atualizado ao pegar, jogar fora, criar, fundir, usar, colocar, abrir e fechar um contêiner, ao entrar, ao renascer, ao trocar de dimensão e nos avanços, e também é verificado a cada meio segundo. Um valor inválido registra um erro que nomeia o arquivo e é ignorado. Operadores podem ler o total de um jogador com `/rdplserver weight [player]`. A velocidade é um modificador de atributo e não precisa de mod no cliente, então os pesos funcionam com clientes vanilla.

## Receitas de fornalha e combustíveis

*criação, saque e comércio*

`<namespace>/furnace/*.json`

O nome do arquivo é de sua escolha, só a pasta é lida, e vários arquivos se acumulam.

Adiciona e remove receitas de fornalha. Uma remoção também elimina as receitas correspondentes de alto-forno, defumador e fogueira, já que a 1.12.2 mantinha todas as receitas de cozimento em uma única lista de fornalha; uma adição é apenas uma receita de fornalha.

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
    { "smelted": "minecraft:wet_sponge", "fuel": "minecraft:bucket", "leaves": "minecraft:water_bucket" }
  ]
}
```

Entradas em `add`:

| Chave        | Obrigatória | Valor        | Padrão | O que faz                                                                                                                                        |
| ------------ | ----------- | ------------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `input`      | sim         | nome de item | nenhum | O que entra                                                                                                                                      |
| `output`     | sim         | nome de item | nenhum | O que sai                                                                                                                                        |
| `count`      | não         | int          | `1`    | Quantos saem                                                                                                                                     |
| `experience` | não         | número       | `0.0`  | Experiência por item fundido, no máximo uma: 1.0 ou mais dá um ponto por item retirado, então um `count` de 2 dá dois. O minério de ferro dá 0.7 |
| `time`       | não         | int, ticks   | `200`  | Quanto tempo leva uma fundição, no mínimo 1                                                                                                      |

Uma adição cuja entrada algo já funde é ignorada e o log nomeia a receita que está no caminho, como a 1.12.2 faz; remova essa receita no mesmo arquivo ou em um anterior para substituí-la. A exceção é uma adição com a mesma entrada e saída de uma receita existente e um `time` diferente de 200, que apenas define o tempo dessa receita. Visualizadores de receitas e fornalhas de mods que leem o tempo próprio de uma receita ainda veem o tempo antigo.

As entradas em `remove` são um nome de item simples, que remove toda receita que o produz, ou um objeto com `input`, `result` ou ambos para restringir. Uma remoção que não nomeia nenhum dos dois é ignorada e o log avisa.

`fuel_conversions` é uma lista de regras para o slot de combustível: quando uma fornalha termina de fundir um `smelted` com `fuel` nesse slot, todo o conteúdo do slot é trocado por um item `leaves`, do mesmo jeito que uma esponja molhada com um balde vazio deixa um balde de água. Vence a regra posterior. Altos-fornos e defumadores fazem o mesmo.

| Chave     | Obrigatório | Valor                         | Padrão | O que faz                                                                                                                              |
| --------- | ----------- | ----------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------- |
| `smelted` | sim         | nome de item, nome `#` ou `*` | nenhum | O que precisa ser fundido                                                                                                              |
| `fuel`    | sim         | nome de item, nome `#` ou `*` | nenhum | O que precisa estar no espaço de combustível                                                                                           |
| `leaves`  | sim         | nome do item                  | nenhum | O que o slot de combustível guarda depois. NBT entre chaves pode seguir o nome; NBT que não pode ser lido é registrado a cada fundição |

Os arquivos se aplicam na ordem de carregamento, as remoções de cada arquivo antes das suas adições. Uma remoção em um arquivo posterior, portanto, também elimina uma adição feita por um arquivo anterior, mas nunca alcança uma adição que vem depois dela. Uma adição conta como receita de fornalha do mod ao qual o seu resultado pertence, então `blockFurnaceRecipes` e `blockedFurnaceMods` a bloqueiam como qualquer outra.

`<namespace>/fuels/*.json`

O nome do arquivo é de sua escolha, só a pasta é lida, e vários arquivos se acumulam.

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "tag": "forge:gems/ruby", "burnTime": 800 }
  ]
}
```

| Chave      | Obrigatória | Valor        | Padrão | O que faz                        |
| ---------- | ----------- | ------------ | ------ | -------------------------------- |
| `item`     | um dos dois | nome de item | nenhum | O item que queima                |
| `tag`      | um dos dois | id de tag    | nenhum | Tudo o que está nessa tag queima |
| `burnTime` | sim         | int, ticks   | `0`    | O carvão é 1600, uma tábua 300   |

## Remoções de receitas

*criação, saque e comércio*

`<namespace>/recipe_removals/*.json`

O nome do arquivo é de sua escolha, só a pasta é lida, e vários arquivos se acumulam. Apaga receitas. Uma receita sai quando qualquer um dos seletores casa com ela, ou, com `match` definido como `all`, quando todas as chaves que o arquivo lista casam com ela.

```json
{
  "names": ["minecraft:bow", "thermal:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#forge:ingots/copper"],
  "inputs": ["minecraft:string", "#minecraft:planks"],
  "regex": ["^minecraft:.*_slab$"],
  "types": ["minecraft:smelting", "create:milling"],
  "includeScripted": true
}
```

Com `match` definido como `all`, um arquivo remove só as receitas que atendem a todas as chaves que ele lista. Este remove os arcos que levam fio:

```json
{
  "match": "all",
  "outputs": ["minecraft:bow"],
  "inputs": ["minecraft:string"]
}
```

Com `match` definido como `all`, os `types` listados são os tipos pelos quais as outras chaves são julgadas. Esta remove as receitas nomeadas de todos os tipos:

```json
{
  "match": "all",
  "types": ["*"],
  "names": ["minecraft:iron_ingot_from_blasting_iron_ore", "minecraft:iron_ingot_from_smelting_iron_ore"]
}
```

`outputNbt` escolhe uma receita pelo NBT do seu resultado, e `grid` pelo layout em que ela é criada. Este arquivo remove a receita de tocha em formato:

```json
{
  "grid": { "pattern": ["C", "S"], "key": { "C": "#minecraft:coals", "S": "#forge:rods/wooden" } }
}
```

Este remove receitas cujo resultado carrega a tag:

```json
{
  "outputNbt": "{display:{Name:\"Old Blade\"}}"
}
```

| Chave             | Obrigatória | Valor                  | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------------- | ----------- | ---------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | não         | lista de strings       | nenhum  | Ids de mods, namespaces de pacote ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `includeScripted` | não         | booleano               | `false` | `true`: este arquivo também remove as receitas poupadas citadas abaixo, e julga toda chave em todo tipo de receita; `false`: elas ficam                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `names`           | não         | lista                  | nenhum  | Nomes de receitas a remover. Um `*` no fim casa com todo nome que começa com aquele texto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `namespaces`      | não         | lista                  | nenhum  | Toda receita desses namespaces                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `outputs`         | não         | lista de nomes de item | nenhum  | Toda receita que cria um desses itens. Um nome que começa com `#` é uma tag de item e casa com toda receita cujo resultado está nela                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `inputs`          | não         | lista de nomes de item | nenhum  | Toda receita com um ingrediente em que encaixa um desses itens. Um nome que começa com `#` é uma tag de item. `"@tab:building_blocks"` vale para todo item dessa aba criativa (`outputs` não aceita)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `regex`           | não         | lista de texto         | nenhum  | Uma expressão regular Java que casa com qualquer parte do nome da receita (encontrada, não uma correspondência inteira; ancore com `^` e `$`), como `minecraft:oak_.*`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `types`           | não         | lista                  | nenhum  | Ids de tipo de receita, como `minecraft:smelting`, nunca um id de serializador, como `minecraft:crafting_shaped`. Toda receita desses tipos sai, qualquer que seja o mod que registrou o tipo. Um `*` no final casa com todo tipo cujo nome começa com o texto antes dele, então `create:*` são todos os tipos do Create e `*` sozinho são todos os tipos. Com `match` definido como `all`, os `types` listados são os tipos pelos quais as outras chaves são julgadas. `minecraft:brewing` (receitas de poção e as misturas vanilla) e `minecraft:anvil` (trabalhos de bigorna do pacote) também contam como tipos; `*` e `minecraft:*` nunca alcançam brewing ou anvil, então informe esses nomes |
| `groups`          | não         | lista de texto         | nenhum  | Toda receita cujo texto `group` está entre estes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `paths`           | não         | lista de caminhos      | nenhum  | Para um tipo de receita cujos ingredientes ou resultados ficam sob chaves JSON incomuns. Cada caminho é contado com pontos a partir do topo do JSON da receita, como `ingredients.0.item` ou `results.0.id`, e é lido por `inputs` e `outputs` quando a receita não tem outra coisa para ler. Um caminho que não existe numa receita é pulado em silêncio. Um caminho com alguma parte vazia é registrado no log e pulado                                                                                                                                                                                                                                                                           |
| `match`           | não         | `any` ou `all`         | `any`   | `any`: uma receita é selecionada quando qualquer chave listada casa com ela. `all`: só quando todas as chaves listadas casam com ela; dentro de uma chave, qualquer um dos valores basta. Qualquer outro valor registra um erro no log e não seleciona nada. Cada arquivo mantém o seu próprio `match`                                                                                                                                                                                                                                                                                                                                                                                              |
| `outputNbt`       | não         | texto SNBT             | nenhum  | Receitas cujo resultado contém este NBT. Correspondência parcial, então o resultado pode ter mais. Funciona sozinho, em receitas de criação; com outras chaves ao lado, todas devem valer                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `grid`            | não         | objeto ou lista        | nenhum  | Receitas criadas desta forma. Um objeto com `pattern` e `key` é um layout com formato do mesmo tamanho, a forma espelhada aceita, um espaço sendo um slot vazio. Uma lista é um layout sem formato, com a mesma contagem. Cada célula é um nome de item ou uma tag de item `#` e deve ser igual ao que o slot aceita. Nunca corresponde a entradas de cozimento, poção ou bigorna. Funciona sozinho; com outras chaves ao lado, todas devem valer                                                                                                                                                                                                                                                   |

`names`, `namespaces`, `regex`, `outputs`, `inputs`, `groups` e `paths` julgam só receitas de criação. `types` julga todo tipo de receita, pelo id do tipo de receita. Um arquivo com `includeScripted` julga toda chave em todo tipo. `outputNbt` e `grid` também são julgados quando as tags são carregadas. Uma receita que o seletor não consegue ler, como a de outro mod que lança erro ao ser lida, é pulada com uma linha de log e não é selecionada. Quando um tipo de receita não tem item, tag ou id que o seletor consiga ler, o log diz uma vez `Recipe type {} has no item, tag or id a recipe selector can read, so a recipe of it is not selected by inputs or outputs; list paths in the selector to read it`. `inputs` e um seletor que nomeia uma tag de item são julgados quando as tags são carregadas, um pouco depois das receitas, então essas remoções aparecem na segunda linha do log, `Removed N more recipe(s) by an item tag or an input, once the tags were bound`. Receitas que um script como o KubeJS cria ficam poupadas, a menos que o arquivo defina `includeScripted`.

## Trocas de receitas

*criação, saque e comércio*

`<namespace>/recipe_swaps/*.json`

O nome do arquivo é de sua escolha, só a pasta é lida, e vários arquivos se acumulam. Troca um item por outro em receitas de criação e de cozimento, sem reescrever cada receita à mão.

```json
{
  "requires": ["thermal"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermal:tin_ingot"], "tags": ["forge:ingots/tin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermal:cured_rubber",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermal:*"], "namespaces": ["tconstruct"] }
    }
  ]
}
```

Um arquivo que define restos em vez de trocas:

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle" },
    { "ingredient": "minecraft:shears", "mode": "damage", "damage": 2 }
  ]
}
```

| Chave       | Obrigatória                                                                                            | Valor                | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                                          |
| ----------- | ------------------------------------------------------------------------------------------------------ | -------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | não                                                                                                    | lista de ids de mods | nenhum | O arquivo só é lido quando todos esses mods estão carregados                                                                                                                                                                                                                                                                                                                       |
| `swaps`     | sim, a menos que o arquivo tenha `remainder`, `transfer`, `template`, `edit`, `script` ou `scriptFile` | lista                | nenhum | As trocas, aplicadas em ordem                                                                                                                                                                                                                                                                                                                                                      |
| `transfer`  | não                                                                                                    | objeto               | nenhum | Um arquivo com `transfer` e um objeto `recipes`, e sem `swaps`, faz as receitas de criação indicadas levarem dados da grade para o resultado, como descrito em Transferência abaixo                                                                                                                                                                                                |
| `remainder` | não                                                                                                    | lista                | nenhum | Um arquivo com `remainder` e um objeto `recipes`, e sem `swaps`, define o que as receitas de criação indicadas deixam na grade, no lugar do que deixavam antes; as entradas são descritas abaixo. `recipes` aceita os seletores de [Remoções de receitas](#remoções-de-receitas). Receitas que um script cria só são tocadas quando o arquivo define `includeScripted` como `true` |

Entradas em `remainder`:

| Chave        | Obrigatório     | Valor                                           | Padrão         | O que faz                                                                                                                             |
| ------------ | --------------- | ----------------------------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | sim             | nome de item ou nome `#`                        | nenhum         | O ingrediente consumido ao qual a entrada se aplica                                                                                   |
| `returns`    | no modo `fixed` | nome do item, `"self"` ou `"none"`              | nenhum         | O que ele deixa. `"self"` é o mesmo que `reuse` e `"none"` o mesmo que `none`; ambos contam só no modo `fixed`                        |
| `slot`       | não             | int                                             | todos os slots | O índice da grade, começando em 0, como em Regras de criação                                                                          |
| `mode`       | não             | `fixed`, `reuse`, `damage`, `none` ou `destroy` | `fixed`        | `fixed` deixa `returns`; `reuse` deixa o próprio ingrediente; `damage` deixa ele danificado; `none` e `destroy` deixam o espaço vazio |
| `amount`     | não             | int                                             | `1`            | Quantos são devolvidos, nos modos `fixed`, `reuse` e `damage`                                                                         |
| `damage`     | não             | int                                             | `1`            | Dano somado no modo `damage`. Um item que passa do máximo quebra, e um sem durabilidade não muda                                      |
| `nbt`        | não             | texto SNBT                                      | nenhum         | Mesclado ao NBT do que é retornado                                                                                                    |

Entradas em `swaps`:

| Chave      | Obrigatória | Valor                     | Padrão       | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ---------- | ----------- | ------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | sim         | objeto                    | nenhum       | O que é substituído: `names` (um `*` no final casa com todo nome que começa com esse texto), `namespaces` e `tags`, as chaves de [Blocos e itens desativados](#blocos-e-itens-desativados)                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `to`       | sim         | nome de item ou `#tag`    | nenhum       | O que ocupa o lugar, como `minecraft:iron_ingot`, ou uma tag de item escrita com `#`, como `#c:ingots/iron`. Com uma tag, cada slot de uma receita que tem um item trocado vira essa tag, então qualquer membro é aceito. Uma tag não pode ser o que uma receita faz: quando `output` ou um caminho de resultado trocaria um resultado pela tag, o resultado fica como está e o log avisa. Um `to` que não é um nome válido de item ou tag pula a entrada, e também pula uma tag que não existe                                                                                                                                                                     |
| `output`   | não         | booleano                  | `false`      | `true`: também substitui `from` onde ele é o que uma receita produz. `false`: só substitui `from` onde ele é um ingrediente. A quantidade fica, e o NBT do resultado antigo é descartado                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `recipes`  | não         | objeto                    | cada receita | Limita a troca às receitas que o seletor escolhe, com as mesmas chaves e o mesmo `match` de [Remoções de receitas](#remoções-de-receitas). `recipes.types` é o id do tipo de receita, como `minecraft:smelting`. Um escopo que lista `types` também alcança receitas desses tipos, pesquisadas pelo seu JSON. Uma entrada com `recipes` deixa as receitas de cozimento em paz, a não ser que o seu escopo liste o tipo delas. Trabalhos de poção e de bigorna só são trocados quando `recipes.types` os nomeia                                                                                                                                                      |
| `types`    | não         | lista de tipos de receita | nenhum       | Tipos de receita que a troca também alcança, pela string `type` do JSON da receita, como `minecraft:smoking` ou o tipo próprio de um mod. Um `*` no final casa com todo tipo que começa com o texto antes dele, então `create:*` são todos os tipos do Create e `*` sozinho são todos os tipos. Um `*` em qualquer outro lugar, ou um nome que não é válido, é registrado no log e pulado. Uma receita de um tipo listado é pesquisada pelo seu JSON, e não interpretada pelo tipo                                                                                                                                                                                  |
| `except`   | não         | objeto                    | nenhum       | Deixa de fora as receitas que seleciona. Aceita as mesmas chaves e o mesmo `match` de `recipes`, incluindo `types`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `to` + NBT | não         | texto                     | nenhum       | `to` pode levar NBT depois do nome, como `mod:sword{Tier:2}`. Um espaço trocado então aceita apenas itens com esse NBT, e um resultado trocado o carrega. A 1.12.2 não mexe nas entradas de fornalha com ele. Na 1.21.1 e na 26.x cada componente deve ser exatamente igual                                                                                                                                                                                                                                                                                                                                                                                         |
| `paths`    | não         | lista de caminhos         | nenhum       | Precisa de `types`. Limita a busca nas receitas desses tipos a estes lugares, cada um um caminho com pontos a partir do topo do JSON da receita, como `ingredients.0.item` ou `results.0.id`. Um caminho que falta numa receita é pulado em silêncio. Um caminho com uma parte vazia é registrado no log e pulado. Caminhos sem `types` são registrados como `has paths but no types, ignoring its paths`. Um caminho que tem `result` ou `output` em alguma das suas partes é tratado como resultado e é substituído mesmo quando `output` é `false`. Omitido, toda parte da receita é pesquisada, e as partes cuja chave tem `result` ou `output` seguem `output` |

Uma receita cuja forma trocada não é mais válida fica como estava, e o log diz `Left <recipe> alone, its swapped form does not parse`. O limite `recipes` e o `except` de uma troca leem todas as chaves de [Remoções de receitas](#remoções-de-receitas). Atenção aos dois níveis de `types`: dentro de `recipes` ou `except` é o id do tipo de receita, como `minecraft:smelting`, enquanto os `types` de uma entrada de troca, e o `types` do nível do arquivo de uma reescrita, são comparados com a string `type` do JSON da receita, como `minecraft:crafting_shaped`.

Um slot que aceita só itens `from` vira `to`. Um slot que também aceita outros itens mantém esses e passa a aceitar `to` também, mas perde a tag, então um item adicionado depois a essa tag não é pego ali. Um item `from` alcança um slot escrito como tag que o contém, e uma tag `from` alcança um slot que nomeia um dos seus itens.

Um `to` escrito como `#tag` é uma troca de tag, não de item. Cada slot que recebia um item substituído passa a receber a tag no lugar, e um slot que também recebia outros itens mantém esses e ganha a tag. Um slot que é escrito ele mesmo como tag fica como está, e o log diz isso.

Trabalhos de fermentação e bigorna só são tocados quando `recipes.types` nomeia `minecraft:brewing` ou `minecraft:anvil`, e então `output` troca os resultados deles também. Misturas de poção ficam como estão.

Um `to` que o próprio `from` também inclui é mantido: os outros itens de `from` são trocados, e um slot que só contém `to` fica como está. Um ingrediente de cozimento não é trocado quando `to` já é o ingrediente de outra receita do mesmo tipo (fundição, alto-forno, defumador ou fogueira), e o log indica essa receita.

As trocas reescrevem os arquivos de receitas ao carregar, então rodam de novo a cada `/reload`. Remoções e bloqueios de receitas julgam uma receita pelo que ela produzia antes da troca, como no 1.12.2; [Blocos e itens desativados](#blocos-e-itens-desativados), os [arquivos de fornalha](#receitas-de-fornalha-e-combustíveis) e os [bloqueios de receitas](#bloqueios-de-receitas) enxergam a receita já trocada.

As receitas de criação e de cozimento, e toda receita de um tipo nomeado em `types`, são reescritas, assim como os trabalhos de poção e de bigorna quando nomeados. Uma receita de outro tipo que cite um item substituído fica como está, e o log nomeia o tipo uma vez, com um exemplo de receita. O log então resume: `Replaced N ingredient(s) and N result(s) in N recipe(s)`, e `Left N recipe(s) alone` quando alguma sobrou. Receitas feitas por um mod de script não são reescritas, e o log avisa disso.

Transferência: um arquivo que faz o resultado manter os dados de um ingrediente e pegar partes de outro:

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| Chave    | Obrigatória | Valor                                     | Padrão | O que faz                                                                                                                                                                                                                                                                                                         |
| -------- | ----------- | ----------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`   | sim         | `armor`, `tool`, `weapon`, item ou `#tag` | nenhum | O ingrediente cujos dados o resultado mantém inteiros, o dano incluído. `armor`, `tool` e `weapon` casam pelo tipo do item; um nome de item ou uma tag de item com `#` casa com ele                                                                                                                               |
| `source` | sim         | `book`, item ou `#tag`                    | nenhum | O ingrediente de onde vêm as partes de `take`. `book` é um livro encantado, cujos encantamentos guardados contam como os encantamentos dele                                                                                                                                                                       |
| `take`   | sim         | lista                                     | nenhum | As partes tiradas de `source`: `enchantments` se somam ao resultado, valendo o nível maior, e um encantamento que o resultado não aceita, ou que conflita com um que ele já tem, é pulado, como na bigorna; `name` define o nome personalizado; `damage` define o dano; `nbt` mescla as tags NBT da raiz da pilha |

Para cada um, é usado o primeiro ingrediente que casa na grade, e os dois precisam estar em slots diferentes. Só uma receita de criação comum, com formato ou sem, aceita uma transferência; qualquer outro tipo de receita é pulado, e o log avisa. A prévia do slot de resultado, um clique normal e um clique com shift dão o mesmo resultado, e um cliente vanilla vê isso pela atualização do slot. O log resume: `Gave N crafting recipe(s) a transfer`.

Reescritas de receitas: um arquivo em `recipe_swaps` que tem `template`, `edit`, `script` ou qualquer um deles juntos, e não precisa de `swaps`, muda receitas pelo seu JSON. Ele cobre as receitas que o limite `recipes` e a lista `types` nomeiam, e quando os dois são dados, a receita precisa casar com ambos.

```json
{
  "types": ["minecraft:smelting", "minecraft:blasting"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_ore$"] },
  "edit": [
    { "op": "multiply", "path": "cookingtime", "by": 0.5, "round": "down" },
    { "op": "set", "path": "experience", "value": 1.0 }
  ]
}
```

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.id}" }],
    "result": { "id": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| Chave          | Obrigatório                | Valor         | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| -------------- | -------------------------- | ------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`     | não                        | lista de mods | nenhum  | O arquivo só é lido quando todos esses mods estão carregados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `recipes`      | um de `recipes` ou `types` | objeto        | nenhum  | Quais receitas, com as mesmas chaves e o mesmo `match` de [Remoções de receitas](#remoções-de-receitas): `names` (um `*` no final casa com todo nome que começa com esse texto), `namespaces`, `regex`, `outputs`, `inputs`, `groups`, `types` e `paths`. `types` aqui é o id do tipo de receita, enquanto o `types` do nível do arquivo, abaixo, é o `type` do JSON da receita. Um `regex` que não é válido é registrado no log e o arquivo é pulado                                                                                                                                                       |
| `types`        | um de `recipes` ou `types` | lista         | nenhum  | O `type` do JSON das receitas, com um `*` no final para um prefixo, como em `types` de uma troca                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `template`     | não                        | objeto        | nenhum  | A receita vira este objeto. Em toda string, `{path}` é trocado pelo que a receita antiga tem naquele caminho com pontos, como `{result.id}` ou `{ingredients.0.item}`. Uma string que é só um marcador recebe o valor como ele é, seja número, texto, objeto ou lista. Um marcador dentro de um texto maior precisa de um valor único; do contrário a receita fica como está e o log diz por quê. Um caminho que a receita antiga não tem deixa a receita como está. Um template que não é um objeto é registrado no log e ignorado. As condições da receita são mantidas quando o template não tem nenhuma |
| `edit`         | não                        | lista         | nenhum  | Alterações feitas na receita, em ordem. Veja abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `script`       | não                        | texto         | nenhum  | JavaScript que altera cada receita casada, veja abaixo. Não junto com `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `scriptFile`   | não                        | caminho       | nenhum  | O mesmo, como um caminho em `scripts/` no mesmo namespace, terminando em `.js`, veja [Scripts](09-control-1.md#scripts)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `before_swaps` | não                        | booleano      | `false` | `true`: a reescrita roda antes das trocas de itens. `false`: depois delas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |

| Chave de `edit` | Obrigatória            | Valor              | Padrão    | O que faz                                                                                                                                                                                                                            |
| --------------- | ---------------------- | ------------------ | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `op`            | sim                    | texto              | nenhum    | `set` coloca `value` em `path`, criando-o quando falta, desde que a parte acima dele exista. `replace` coloca `value` em `path` e exige que o caminho exista. `multiply` multiplica o número em `path` por `by`                      |
| `path`          | sim                    | caminho com pontos | nenhum    | Onde no JSON da receita, como `cookingtime`, `result.count` ou `ingredients.0.item`. Um caminho com uma parte vazia é registrado no log e a alteração é pulada                                                                       |
| `value`         | para `set` e `replace` | qualquer JSON      | nenhum    | O que colocar ali. Um `value` faltando é registrado no log e a alteração é pulada                                                                                                                                                    |
| `by`            | para `multiply`        | número             | nenhum    | O fator. Um `by` faltando ou não numérico é registrado no log e a alteração é pulada                                                                                                                                                 |
| `round`         | não                    | texto              | `nearest` | Para `multiply` num número inteiro: `nearest`, `down` ou `up`. Um número positivo nunca arredonda para 0, vira 1. Um número escrito com ponto decimal continua decimal. Qualquer outro valor é registrado no log e `nearest` é usado |

Um script de reescrita roda uma vez para cada receita casada, depois da lista `edit` e do `template` do arquivo. O script precisa avaliar para uma função, então envolva-o em parênteses como no exemplo. A função recebe o JSON da receita como texto, nada mais, e devolve texto JSON ou um objeto, que vira a receita. Uma receita fica como estava antes do script quando a função devolve null ou nada, devolve algo que não é um objeto JSON, devolve uma receita que não é válida, ou falha. Um script que falha ou passa de 50 ms não é chamado de novo até o próximo recarregamento, então as outras receitas desse arquivo continuam como estavam. O log registra cada caso uma vez por arquivo a cada recarregamento: `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, com `<why>` sendo `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` ou `returned a recipe that does not parse`. Um arquivo com `script` e `scriptFile` ao mesmo tempo é registrado como `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both`; a lista `edit` e o `template` dele continuam valendo.

Uma alteração que não pode ser aplicada, porque o caminho falta para `replace` ou `multiply` ou o número não é um número, deixa aquela receita como está, e o log diz qual. Uma receita cuja forma reescrita não é válida fica como estava, e o log diz `Left <recipe> alone, its rewritten form from <file> does not parse`. Uma alteração com um `op` diferente desses três, ou sem `path`, é registrada no log e pulada. O log resume com `Edited N recipe(s) and rewrote N recipe(s) from a template`. Um arquivo em `recipe_swaps` que não tem `swaps`, `template`, `edit`, `remainder` nem `transfer` é registrado no log como sem array de trocas. Definir `swaps` como `false` na config `recipes` desliga as reescritas junto com as trocas. Receitas feitas por um mod de script não são reescritas, e o log diz isso.

## Bloqueios de receitas

*criação, saque e comércio*

`<namespace>/recipe_locks/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam. Mantém as receitas de criação fechadas para um jogador até que ele conquiste um avanço.

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "objective": "kills",
  "scoreAtLeast": 5,
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#forge:ingots/copper"],
  "regex": ["^tconstruct:.*_pickaxe$"]
}
```

| Chave                       | Obrigatória | Valor                  | Padrão   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                              |
| --------------------------- | ----------- | ---------------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`               | não         | `namespace:path`       | nenhum   | O avanço de que o jogador precisa para que essas receitas funcionem. Um bloqueio precisa deste ou de uma condição de equipe ou pontuação (`team`, ou `objective` com `scoreAtLeast`); se os dois forem definidos, o jogador precisa dos dois. Um arquivo com nenhum dos dois é ignorado e o registro avisa                                                                                                                             |
| `team`, `notTeam`           | não         | texto ou lista         | nenhum   | A equipe do placar em que o jogador precisa estar (uma delas, para uma lista), ou em que ele não pode estar. `anyTeam` (`true`) exige que o jogador esteja em alguma equipe, e `tag` exige todas as tags de placar dadas, como definidas com `/tag`, para que um estágio do `RdplApi` possa abrir a trava                                                                                                                              |
| `scoreOf`                   | não         | `player` ou `team`     | `player` | De quem é a linha que `objective` lê: a do próprio jogador, ou a linha da equipe do jogador, que é onde os arquivos de pontuação gravam os totais das equipes                                                                                                                                                                                                                                                                          |
| `anyTeam`, `tag`            | não         | booleano, lista        | nenhum   | Veja a linha de `team`                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `objective`, `scoreAtLeast` | não         | texto, int             | nenhum   | A pontuação do jogador no objetivo precisa ser pelo menos esta. Os dois são necessários                                                                                                                                                                                                                                                                                                                                                |
| `dietAtLeast`               | não         | int, 1 ou mais         | nenhum   | As refeições lembradas do jogador têm pelo menos esta quantidade de alimentos diferentes, ou, com `dietCount` `lifetime`, todo alimento que o jogador já comeu. Precisa de um arquivo de variedade de alimentos, ou nunca é atendido                                                                                                                                                                                                   |
| `dietCount`                 | não         | `memory`, `lifetime`   | `memory` | O que `dietAtLeast` conta: as refeições lembradas, ou cada alimento diferente que o jogador já comeu                                                                                                                                                                                                                                                                                                                                   |
| `data`                      | não         | objeto ou lista        | nenhum   | Verificações de dados sincronizados que o jogador precisa atender, escritas como o `data` de um gate de spawn é. Todas as verificações precisam valer. Qualquer um de `data`, `worn` e `gate` também conta como uma condição para uma trava sem `advancement`                                                                                                                                                                          |
| `worn`                      | não         | nome de item           | nenhum   | Um item que o jogador precisa vestir em um slot de armadura, ou em um slot do Curios quando o Curios está instalado                                                                                                                                                                                                                                                                                                                    |
| `gate`                      | não         | id de gate             | nenhum   | Um [gate](06-the-world-1.md#passagens) que o jogador precisa ter desbloqueado. Um gate que nada define nunca abre                                                                                                                                                                                                                                                                                                                      |
| `names`                     | não         | lista                  | nenhum   | Nomes de receitas a segurar. Um `*` no fim corresponde a todo nome que começa com aquele texto, como `thermalfoundation:*`. `*` sozinho casa com toda receita                                                                                                                                                                                                                                                                          |
| `namespaces`                | não         | lista                  | nenhum   | Toda receita desses namespaces                                                                                                                                                                                                                                                                                                                                                                                                         |
| `outputs`                   | não         | lista de nomes de item | nenhum   | Toda receita que cria um desses itens. Um nome que começa com `#` é uma tag de item e casa com toda receita cujo resultado está nela                                                                                                                                                                                                                                                                                                   |
| `inputs`                    | não         | lista de nomes de item | nenhum   | Toda receita com um ingrediente em que um desses itens encaixa. Um nome que começa com `#` é uma tag de item. `"@tab:building_blocks"` representa todos os itens dessa aba criativa. `*` casa com toda receita                                                                                                                                                                                                                         |
| `groups`                    | não         | lista de texto         | nenhum   | Toda receita cujo texto `group` está entre estes                                                                                                                                                                                                                                                                                                                                                                                       |
| `regex`                     | não         | lista de texto         | nenhum   | Uma expressão regular Java que casa com qualquer parte do nome da receita (encontrada, não uma correspondência inteira; ancore com `^` e `$`)                                                                                                                                                                                                                                                                                          |
| `types`                     | não         | lista                  | nenhum   | Ids de tipo de receita, como `minecraft:smelting`, com um `*` no final para um prefixo, como em [Remoções de receitas](#remoções-de-receitas)                                                                                                                                                                                                                                                                                          |
| `paths`                     | não         | lista de caminhos      | nenhum   | Para um tipo de receita cujos ingredientes ou resultados ficam sob chaves JSON incomuns, como em [Remoções de receitas](#remoções-de-receitas)                                                                                                                                                                                                                                                                                         |
| `match`                     | não         | `any` ou `all`         | `any`    | `any`: uma receita fica bloqueada quando qualquer chave listada casa com ela. `all`: só quando todas as chaves listadas casam com ela; dentro de uma chave, qualquer um dos valores basta. Qualquer outro valor registra um erro no log e não seleciona nada                                                                                                                                                                           |
| `message`                   | não         | texto ou `card:<id>`   | nenhum   | Mostrado acima da barra de atalhos a um jogador cuja criação esta trava bloqueia. `card:<id>` mostra esse cartão no lugar. No máximo uma vez a cada 2 segundos por jogador e arquivo. Uma trava sem ele bloqueia em silêncio, como antes                                                                                                                                                                                               |
| `tooltip`                   | não         | texto                  | nenhum   | Uma linha acrescentada à dica de um item que este arquivo seleciona por `outputs`, enquanto o jogador não passa pelo bloqueio. Bloqueios que selecionam por `names`, `namespaces`, `regex`, `types`, `inputs` ou `groups` não mostram dica, já que a dica conhece o item, não a receita. Com `match` definido como `all`, um bloqueio que lista `outputs` com outra chave também não mostra nenhuma, embora a criação continue barrada |

Um jogador sem o avanço vê o espaço de resultado vazio numa receita correspondente, na bancada de trabalho, na grade 2x2 do inventário e quando o livro de receitas preenche a grade; quem o tem cria como de costume. Fornalhas, bigornas e criadores automáticos não são segurados. Vários arquivos se acumulam, e uma receita que corresponde a dois arquivos exige os dois avanços. Um arquivo que não seleciona nenhuma receita é ignorado e o registro avisa.

## Regras de criação

*criação, saque e comércio*

`<namespace>/craft_rules/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam. Altera o que as receitas de criação indicadas produzem, o que deixam na grade e quem pode criá-las, por jogador.

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": { "minecraft:stick": "minecraft:coal" },
  "deny": "Only smiths can craft this",
  "scriptFile": "scripts/rune_craft.js"
}
```

Uma regra pode rodar um script sozinha, e `when` também pode ter um. Aqui o script de `when` recebe um argumento `rank`, e o script do resultado inclui antes um arquivo compartilhado:

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "scriptFile": "scripts/smith_only.js", "args": { "rank": 2 } },
  "scriptFile": "scripts/rune_craft.js",
  "include": ["scripts/rune_common.js"]
}
```

| Chave             | Obrigatória | Valor                                  | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ----------------- | ----------- | -------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | não         | lista de strings                       | nenhum  | Ids de mods, namespaces de pacote ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `recipes`         | sim         | objeto                                 | nenhum  | As receitas de criação que a regra cobre, com as mesmas chaves e `match` de [Remoções de receitas](#remoções-de-receitas). Um arquivo que não seleciona receita nenhuma é ignorado e o log avisa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `when`            | não         | objeto                                 | nenhum  | O que quem cria precisa atender, com todas as chaves listadas: as mesmas condições de jogador de [Bloqueios de receitas](#bloqueios-de-receitas) (`tag`, `objective` com `scoreAtLeast`, `gate` e as demais), mais `advancement` e `dimensions` (um nome como `minecraft:the_nether`, ou uma lista; basta um deles)                                                                                                                                                                                                                                                                                                                                                                                                        |
| `includeScripted` | não         | booleano                               | `false` | `true`: este arquivo também alcança receitas que scripts adicionam tarde. `false`: deixa elas de lado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `result`          | não         | objeto                                 | nenhum  | Alterações no resultado: `count` (1 ou mais, nunca acima do limite da pilha), `copy` (uma lista de `damage`, `enchantments`, `name`, `nbt`) com `from` (o ingrediente de onde vêm: `armor`, `tool`, `weapon`, `book`, um item ou uma tag de item `#`, como `transfer` em [Trocas de receitas](#trocas-de-receitas)), e `set` (NBT em texto mesclado ao resultado)                                                                                                                                                                                                                                                                                                                                                          |
| `remainders`      | não         | objeto                                 | nenhum  | O que um ingrediente deixa na grade: um objeto, cada chave um nome de item ou tag de item `#` e cada valor o item deixado para trás, ou uma lista de entradas, cada uma com um `ingredient`, um item `returns` e `slot`, `mode`, `amount`, `damage` e `nbt` opcionais, como descreve a tabela depois das regras. `slot` é o índice da grade a partir de 0, linha por linha, o próprio índice de slot do inventário de criação: 0 a 8 em uma mesa de criação e 0 a 3 na grade 2x2 do inventário, então o slot 5 não existe ali. A entrada então vale só para esse slot. Sem `slot`, ela vale para todo slot. Um slot fora da grade em que se cria registra uma linha no log com a regra e o slot, e essa entrada é ignorada |
| `ingredients`     | não         | lista de objetos                       | nenhum  | O que a grade precisa ter para a receita casar. Cada entrada precisa de pelo menos uma pilha que case, e todas devem valer. Caso contrário a receita não casa para ninguém, inclusive automação, e nenhum texto de `deny` aparece. As chaves de cada entrada estão na tabela depois das regras                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `hideInViewer`    | não         | booleano                               | `false` | `true`: as receitas que este arquivo cobre ficam ocultas no JEI de um jogador cujo `when` falha, e voltam assim que a condição é atendida. `false`: elas continuam listadas. Um `script` em `when` não pode ser avaliado antes de uma criação, então não oculta nada                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `hide`            | não         | booleano                               | `false` | `true`: o mesmo, e os itens que essas receitas fazem também ficam ocultos, no JEI e nas abas criativas. `false`: os itens continuam listados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `tooltip`         | não         | texto                                  | nenhum  | Uma linha acrescentada à dica de um item que este arquivo seleciona por `outputs`, enquanto o jogador está fora de `dimensions` ou não atende ao time ou a um placar que o cliente conhece. As outras chaves de `when` não mostram nenhuma linha                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `deny`            | não         | texto                                  | nenhum  | Mostrado acima da barra de atalhos a um jogador cujo `when` falha, no máximo uma vez a cada 2 segundos por jogador e arquivo. `card:<id>` mostra essa carta no lugar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `script`          | não         | texto                                  | nenhum  | Texto de script inline no lugar de `scriptFile`, nunca os dois. É executado e devolve do mesmo jeito que `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `args`            | não         | objeto                                 | nenhum  | Os valores que o script lê como `args`. Um valor que não é um objeto é registrado no log e ignorado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `include`         | não         | `scripts/<nome>.js` ou uma lista deles | nenhum  | Arquivos de script que rodam antes, no mesmo escopo do script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `scriptFile`      | não         | `scripts/<nome>.js`                    | nenhum  | Um script executado para um jogador que atende a `when`. Ele vê `rdpl`, `player`, `result` (uma cópia da pilha de resultado) e `inputs` (as pilhas da grade, uma lista de cópias). Devolver uma pilha de itens a torna o resultado, devolver `"cancel"` deixa o espaço de resultado vazio, e qualquer outra coisa mantém o resultado e registra um erro                                                                                                                                                                                                                                                                                                                                                                    |

Uma regra pode ter só um script ao lado de `recipes`, sem nenhuma outra chave. Um `when` aceita as mesmas chaves de script, e um script de regra de criação que devolve `"cancel"` recusa a criação. O contrato completo do script está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

Um jogador que não atende a `when` vê o espaço de resultado vazio numa receita correspondente, na bancada de trabalho, na grade 2x2 do inventário e quando o livro de receitas preenche a grade, e `deny` aparece; quem atende cria como de costume. Um clique normal e um clique com shift dão o mesmo resultado, e um cliente vanilla vê isso pela atualização do slot. Uma receita que nenhuma regra seleciona fica intacta. `result` funciona só numa receita de criação comum, com formato ou sem; em qualquer outro tipo de receita, o log a nomeia e o resultado fica intacto, enquanto `when`, `deny`, `remainders` e o script continuam valendo. Quando várias regras selecionam uma receita, elas se aplicam na ordem dos arquivos, e a primeira cujo `when` falha encerra a verificação. Criar pela grade própria de outro mod, pelo JEI e por automação recebe o resultado e os restos alterados, mas não `when`, `deny` nem o script. Uma mesa de criação modded que não usa a atualização de grade vanilla também pula `when`, `deny` e o script, então ela cria a receita para qualquer um. As regras são lidas toda vez que o servidor carrega seus dados, na inicialização, em `/reload` e em `/rdplserver reload`, e `config` `recipes.swaps` definido como `false` desliga a pasta. O log resume isso: `Gave N crafting recipe(s) a craft rule`.

Cada entrada da lista `remainders` recebe estas chaves.

```json
{
  "remainders": [
    { "ingredient": "minecraft:iron_sword", "returns": "self", "mode": "damage", "damage": 2 },
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal", "mode": "fixed", "amount": 1 },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1, "nbt": "{Tag:1b}" }
  ]
}
```

| Chave        | Obrigatória     | Valor                                           | Padrão  | O que faz                                                                                                                                                                                                                                                                  |
| ------------ | --------------- | ----------------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | sim             | nome de item ou tag de item `#`                 | nenhum  | O ingrediente ao qual a entrada se aplica                                                                                                                                                                                                                                  |
| `returns`    | no modo `fixed` | nome de item, `self` ou `none`                  | nenhum  | O que fica na grade: um item, `self` para reusar o ingrediente, ou `none` para nada                                                                                                                                                                                        |
| `slot`       | não             | int, 0 ou mais                                  | nenhum  | O slot da grade, como na linha `remainders` da tabela de regras. Sem ele, todo slot                                                                                                                                                                                        |
| `mode`       | não             | `fixed`, `reuse`, `damage`, `none` ou `destroy` | `fixed` | `fixed` deixa `returns` como está. `reuse` devolve o ingrediente. `damage` devolve ele com `damage` descontado da durabilidade, e o item quebra depois do último uso. `none` e `destroy` não deixam nada. Um modo desconhecido registra um erro no log e vale como `fixed` |
| `amount`     | não             | int, 1 ou mais                                  | `1`     | Quantos ficam                                                                                                                                                                                                                                                              |
| `damage`     | não             | int, 0 ou mais                                  | `1`     | Quanta durabilidade cada criação gasta, no modo `damage`                                                                                                                                                                                                                   |
| `nbt`        | não             | texto SNBT                                      | nenhum  | Mesclado ao que fica                                                                                                                                                                                                                                                       |

Cada entrada de `ingredients` recebe estas chaves.

```json
{
  "ingredients": [
    { "ingredient": "mypack:rune_blade", "slot": 4, "damaged": false, "tag": "{RuneMark:1b}", "count": 1 },
    { "ingredient": "minecraft:water_bucket", "slot": 1, "contains": "water" },
    { "ingredient": "minecraft:coal", "count": 2, "consume": 2 }
  ]
}
```

| Chave        | Obrigatória | Valor                                | Padrão   | O que faz                                                                     |
| ------------ | ----------- | ------------------------------------ | -------- | ----------------------------------------------------------------------------- |
| `ingredient` | sim         | nome de item, tag de item `#` ou `*` | nenhum   | O item que o slot da grade precisa ter, `*` para qualquer item                |
| `slot`       | não         | int, 0 ou mais                       | nenhum   | O slot da grade, como em `remainders`                                         |
| `damaged`    | não         | booleano                             | `false`  | `true`: só um item danificado conta                                           |
| `tag`        | não         | texto SNBT                           | nenhum   | NBT que o item precisa ter                                                    |
| `contains`   | não         | nome de fluido                       | nenhum   | Um fluido que o item precisa conter                                           |
| `count`      | não         | int, 0 ou mais                       | `0`      | O menor tamanho de pilha que conta                                            |
| `consume`    | não         | int, 1 ou mais                       | `1`      | Quantos são consumidos pela criação                                           |
| `nbtMatch`   | não         | `subset` ou `exact`                  | `subset` | Como `tag` é comparado com o NBT do item, como subconjunto ou casamento exato |

## Geradores

*criação, saque e comércio*

`<namespace>/for_each/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam. Um gerador escreve arquivos do pacote a partir de um molde, uma vez para cada item, bloco, entidade, valor ou receita que ele casa, então uma família de lingotes precisa de um arquivo em vez de uma dúzia. O primeiro exemplo cria um item de pó, a receita dele e o modelo para dois lingotes. O segundo cria uma receita a partir de cada receita que o seletor encontra.

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "data/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": {} }
    },
    "data/mypack/recipes/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [{ "item": "{ingot.id}" }, { "item": "minecraft:redstone" }],
      "result": { "item": "mypack:{ingot.path}_dust" }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "minecraft:item/generated",
      "textures": { "layer0": "{ingot.namespace}:item/{ingot.path}" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_iron_block"] }, "as": "r" },
  "files": {
    "data/mypack/recipes/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [
        { "item": "{r.result.id}" },
        { "item": "{r.result.id}" }
      ],
      "result": { "item": "minecraft:diamond" }
    }
  }
}
```

Um gerador pode montar os seus arquivos com um script em vez de um molde. O script roda uma vez por correspondência e lê como `match`, com as chaves que os marcadores usam, então `{ingot.name}` é `match.name`. Ele devolve os caminhos e o JSON deles, e `args` e `include` funcionam como em qualquer definição. Um gerador só de script, sem seletor `#` e sem `recipes`, grava apenas pastas de assets, e `files` pode ser omitido:

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "scriptFile": "scripts/ingot_files.js",
  "args": { "prefix": "mypack" },
  "include": ["scripts/names.js"]
}
```

| Chave                                    | Obrigatória     | Valor                                  | Padrão | O que faz                                                                                                                                                                                                                                                                        |
| ---------------------------------------- | --------------- | -------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                               | não             | lista de strings                       | nenhum | Ids de mods, namespaces de pacote ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                   |
| `for_each`                               | sim             | objeto                                 | nenhum | O que percorrer, com exatamente um de `items`, `blocks`, `entities`, `values` ou `recipes`, e `as`, o prefixo dos marcadores                                                                                                                                                     |
| `for_each.items`, `.blocks`, `.entities` | não             | lista de texto                         | nenhum | Os ids a corresponder. Cada entrada é um id, uma expressão regular, `namespace:*` ou, só para `items`, `#namespace:tag` para uma tag de item. Uma entrada `#` em `blocks` ou `entities` registra um erro e é ignorada                                                            |
| `for_each.values`                        | não             | lista de objetos                       | nenhum | Uma correspondência por objeto. `{as.<key>}` lê aquela chave do objeto, com pontos para chaves aninhadas                                                                                                                                                                         |
| `for_each.recipes`                       | não             | seletor de receitas                    | nenhum | Seleciona receitas com as mesmas chaves de [Remoções de receitas](#remoções-de-receitas) e [Bloqueios de receitas](#bloqueios-de-receitas). Um seletor nunca seleciona uma receita que um gerador criou                                                                          |
| `for_each.as`                            | sim             | texto                                  | nenhum | O prefixo dos marcadores, `ingot` em `{ingot.id}`                                                                                                                                                                                                                                |
| `files`                                  | não, com script | objeto                                 | nenhum | Cada chave é um caminho completo no pacote e cada valor é o modelo JSON gravado ali. Uma chave que começa com `data/` é dado do servidor, `data/<namespace>/<pasta>/<nome>.json`; uma chave que começa com `assets/` é dado do cliente, `assets/<namespace>/<pasta>/<nome>.json` |
| `script`                                 | não             | texto                                  | nenhum | Texto de script inline no lugar de `scriptFile`, nunca os dois. Devolve um objeto de caminho de saída para JSON, como no exemplo acima                                                                                                                                           |
| `args`                                   | não             | objeto                                 | nenhum | Os valores que o script lê como `args`. Um valor que não é um objeto é registrado no log e ignorado                                                                                                                                                                              |
| `include`                                | não             | `scripts/<nome>.js` ou uma lista deles | nenhum | Arquivos de script que rodam antes, no mesmo escopo do script                                                                                                                                                                                                                    |
| `scriptFile`                             | não             | caminho                                | nenhum | Um arquivo de script, executado do mesmo jeito que `script`, no lugar dele, nunca os dois. Devolve um objeto de caminho de saída para JSON, como no exemplo acima                                                                                                                |

Os marcadores são preenchidos em todo valor de texto e em toda chave de objeto, então funcionam em caminhos de arquivo e em nomes dentro de um molde.

| Marcador                                                       | Disponível para          | O que contém                                                                                                                                     |
| -------------------------------------------------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `{as.id}`                                                      | itens, blocos, entidades | O id completo, `minecraft:iron_ingot`                                                                                                            |
| `{as.namespace}`, `{as.path}`                                  | itens, blocos, entidades | As duas metades do id                                                                                                                            |
| `{as.name}`                                                    | itens, blocos, entidades | A parte do nome do id                                                                                                                            |
| `{as.<key>}`                                                   | `values`                 | Aquela chave do objeto, com pontos para chaves aninhadas                                                                                         |
| `{r.name}`, `{r.id}`, `{r.namespace}`, `{r.path}`, `{r.group}` | receitas                 | O nome da receita, o id dela, as duas metades do id e o grupo. Aqui `r` representa o seu `as`                                                    |
| `{r.result.id}`, `{r.result.count}`                            | receitas                 | O resultado da receita                                                                                                                           |
| `{r.ingredient}`, `{r.ingredients.N}`                          | receitas                 | O primeiro ingrediente, e o ingrediente número `N`. Um ingrediente aparece como `namespace:item`, ou `#namespace:tag` para um ingrediente de tag |

Um marcador desconhecido pula aquela correspondência com um erro no log que o nomeia; as outras correspondências são escritas. Uma receita cujo ingrediente é um conjunto de itens não relacionados deixa esse campo de fora, então um molde que o usa pula aquela receita.

Os geradores rodam em quatro etapas:

| Passe    | Quando roda                                                                             | O que roda                                                                                                                                         |
| -------- | --------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| registro | Quando o mod é construído                                                               | Geradores que correspondem por id, expressão regular ou `values`. É a única etapa que pode gravar definições em `items/`, `blocks/` ou `entities/` |
| tags     | A cada recarregamento de dados, quando as receitas carregam, antes da etapa de receitas | Geradores com qualquer seletor `#`. Eles veem as tags de itens daquele recarregamento, com os arquivos `tags/` do pacote incluídos                 |
| receitas | A cada recarregamento de dados, quando as receitas carregam, depois da etapa de tags    | Geradores com `for_each.recipes`                                                                                                                   |
| assets   | Quando os recursos carregam, só no cliente                                              | Geradores cujos arquivos são todos modelos, texturas, blockstates, idioma ou sons. Eles rodam de novo a cada recarregamento do cliente             |

Um gerador de tags ou receitas que grava em `items/`, `blocks/` ou `entities/` é rejeitado inteiro: o log nomeia o arquivo e diz que definições de itens só existem antes dos eventos de registro. Um gerador de registro é o único que pode criar um item, bloco ou entidade novo. Na 1.20.1, uma expressão regular ou `namespace:*` em um gerador de registro vê só os ids vanilla, porque a etapa de registro roda quando o mod é construído, antes que os outros mods registrem os deles; então cite os ids de outro mod em uma lista. Um gerador só de assets vê os ids de todos os mods.

Todo tipo de receita é JSON nesta versão, então um gerador pode gravar uma receita de qualquer tipo que o jogo conheça, inclusive de outro mod. Um tipo que nada registrou falha quando o jogo carrega a receita, e o jogo a registra no log como qualquer outra receita que não consegue ler.

As receitas das etapas de tags e de receitas estão no mesmo recarregamento de dados que as cria, então remoções, trocas e bloqueios de receitas as veem como receitas comuns do pacote. Os outros arquivos que essas duas etapas gravam, um modelo ou uma tabela de saque por exemplo, valem a partir do próximo recarregamento. Arquivos gerados agem como arquivos comuns do pacote para remoções, trocas, bloqueios e o resto. Um arquivo que o pacote traz à mão no mesmo caminho prevalece, e o log diz isso. `/rdplserver dump generated` grava cada arquivo gerado em `rdpl_generated/` na pasta do servidor, que é a forma mais rápida de conferir um modelo.

Um caminho de script que a etapa não consegue gravar, porque não fica em `data/<namespace>/<folder>/<name>.json` ou `assets/<namespace>/<folder>/<name>.json`, ou porque a pasta dele não é lida nessa etapa, é registrado no log e só esse caminho é pulado; os outros caminhos continuam sendo gravados.

`/reload` e `/rdplserver reload` rodam os geradores de novo, logo depois da leitura dos pacotes, e um recarregamento do cliente roda a etapa de assets de novo. Uma mudança na saída em `items/`, `blocks/` ou `entities/` precisa de reinício, e a linha do log `Generators reload: <n> file(s) differ from startup, restart needed` diz quantos arquivos; quando nenhum deles mudou, a linha é `Generators reload: <n> file(s) differ from startup`. Mais duas linhas em `logs/rdpl.log` mostram o que rodou: `Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped` e `Generators <file id>: for_each.recipes matched <n>`.

## Dicas de ferramenta

*itens, blocos e encantamentos*

`<namespace>/tooltips/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam. Cada linha é uma chave de idioma quando os arquivos de idioma carregados a têm, e texto simples caso contrário. As linhas de um item entram por último, em cinza; as de um encantamento ficam logo abaixo do nome, tanto em um livro encantado quanto em um item encantado. `content.tooltips` na configuração desliga a pasta.

```json
{
  "items": [
    { "item": "mypack:relic", "clear": true, "lines": ["Nothing is known about it."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Cuts anything."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" },
    { "item": "mypack:ruby", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } }
  ],
  "enchantments": [
    { "enchantment": "minecraft:sharpness", "lines": ["Extra damage to every mob."] }
  ]
}
```

| Chave          | Obrigatória | Valor            | Padrão | O que faz                                            |
| -------------- | ----------- | ---------------- | ------ | ---------------------------------------------------- |
| `items`        | não         | lista de objetos | nenhum | Linhas adicionadas a itens e blocos                  |
| `enchantments` | não         | lista de objetos | nenhum | Linhas adicionadas abaixo do nome de um encantamento |

Uma entrada de `items` ou `enchantments` aceita estas chaves.

| Chave         | Obrigatória                         | Valor                 | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------- | ----------------------------------- | --------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`        | sim, a menos que `food` seja `true` | nome de item          | nenhum  | O item, ou o item de um bloco. `#name` casa com todo item dessa tag de item e `*` casa com todo item. Só uma entrada de `items` aceita isso, e uma entrada mais exata nunca oculta uma mais geral: toda entrada que casar adiciona as suas linhas                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `food`        | não                                 | booleano              | `false` | Só uma entrada de `items`. `true`: a entrada casa só com itens de comida, e `item` pode então ser omitido para casar com toda comida. `false`: `item` sozinho escolhe os itens                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `potion`      | não                                 | nome de tipo de poção | nenhum  | Só uma entrada de `items`: as linhas aparecem só em uma pilha deste tipo de poção, como `minecraft:strong_healing` ou `minecraft:water`, então um frasco, uma poção de respingo ou uma poção persistente podem trazer linhas por tipo. Omitido, a entrada casa com o que o `item` casar. Um nome que não é um tipo de poção pula a entrada e o registra no log                                                                                                                                                                                                                                                                                                                                                     |
| `enchantment` | sim                                 | nome de encantamento  | nenhum  | O encantamento que recebe as linhas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `lines`       | sim                                 | lista de textos       | nenhum  | Chaves de idioma ou texto simples, em ordem. Uma entrada de `items` com `clear` ou `regex` pode omitir isso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `shift`       | não                                 | booleano              | `false` | `true`: as linhas só aparecem enquanto o jogador segura Shift, então um item pode trazer uma dica curta e o resto sob demanda. `false`: elas sempre aparecem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `position`    | não                                 | int, 0 ou mais        | nenhum  | Onde as linhas vão. `0` as põe logo abaixo do nome do item, ou logo abaixo do nome do encantamento numa entrada de encantamento; `1` as põe uma linha mais abaixo. Um número além do fim da dica adiciona as linhas no fim. Omitido, as linhas de item vão por último e as de encantamento vão logo depois do nome. Um número negativo é registrado no log e a entrada é pulada                                                                                                                                                                                                                                                                                                                                    |
| `replace`     | não                                 | booleano              | `false` | `true`: a primeira linha da entrada toma o lugar da linha que já está em `position`, e as linhas seguintes são adicionadas depois dela. `false`: as linhas são adicionadas sem remover nada. Precisa de `position`: sem ele o log avisa e as linhas são adicionadas no fim. Nada é substituído quando `position` está além do fim da dica                                                                                                                                                                                                                                                                                                                                                                          |
| `when`        | não                                 | objeto                | nenhum  | Mostra as linhas só enquanto as verificações valerem. `tag` e `noTag`: tags de estágio, como em [Bloqueios de receitas](#bloqueios-de-receitas). `data`: uma verificação ou uma lista, como em [Dados sincronizados](05-creatures-and-hazards.md#dados-sincronizados). `worn`: um nome de item que o jogador que olha usa em um slot de armadura ou, com o Curios, em um slot do Curios. `holds`: um item em qualquer das mãos, um nome de item sozinho ou com texto NBT `{...}`. `advancement`: um id de conquista que o jogador completou. Também `biomes`, `dimension`, as chaves de relógio, `season`, `environments`, `gameMode`, `team`, `notTeam`, `anyTeam` e `dietAtLeast`. Toda chave dada precisa valer |
| `clear`       | não                                 | booleano              | `false` | Só uma entrada de `items`. `true`: toda linha da dica, menos o nome do item, é descartada antes, e depois as linhas da entrada são adicionadas como de costume                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `regex`       | não                                 | texto                 | nenhum  | Só uma entrada de `items`. Uma expressão regular (sintaxe Java). Toda linha em que ela acha uma correspondência é descartada, nunca o nome do item. Com `replace` em `true`, as linhas da entrada tomam o lugar da primeira linha que casa, e nada é adicionado quando nenhuma linha casa. `position` não é necessário com `regex`. Um padrão inválido é registrado no log com o arquivo, o item e o padrão, e a chave é ignorada                                                                                                                                                                                                                                                                                  |

**Condições que o cliente não consegue testar.** Um `when` que traz `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, `objective` com `scoreAtLeast`, `luckAtLeast` ou `luckAtMost` não é testável no cliente, então essa entrada é pulada com um erro.

**Limpar e casar.** `lines` pode ser omitido de uma entrada de `items` que tem `clear` ou `regex`. As linhas existentes são casadas com os códigos de formatação removidos, então `regex` enxerga `Attack Damage`, nunca `+7 Attack Damage` com a cor, e o padrão pode casar em qualquer ponto da linha. A lista traz todas as linhas, inclusive as de atributo e de encantamento. Uma entrada com `clear` ou `regex` roda depois de todo outro handler do cliente que rodou em prioridade normal ou maior, então também remove as linhas que outros mods adicionam desse jeito, e as linhas do próprio pacote: as de peso, dieta, bloqueio, afixo e encaixe, e as linhas de outras entradas para o mesmo item. As linhas da própria entrada são adicionadas depois da remoção. As outras entradas mantêm o lugar de antes. Um mod que adiciona suas linhas na prioridade mais baixa pode rodar depois disso, e as linhas dele ficam. `clear` e `regex` só funcionam em um cliente que tem o pacote, e não com `vanillaClients` ligado.

Uma linha pode mostrar um valor sincronizado com `{data:name|fallback}`. O cliente lê os valores sincronizados que o servidor lhe enviou, então um cliente sem o mod, ou um servidor com `vanillaClients` ligado, nunca mostra uma entrada com `when`, e mostra a reserva numa linha.

**Valores do item.** Uma linha pode mostrar um valor guardado no item que está sendo olhado. `{nbt:path}` é trocado pelo valor encontrado naquele caminho na tag própria do item, e `{item:path}` faz o mesmo. O caminho é escrito como nomes separados por pontos, e uma parte que é um número inteiro escolhe aquela posição de uma lista, contando a partir de 0. Isso funciona tanto em chaves de lang quanto em texto simples.

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

Um número aparece como inteiro quando não tem fração, e um valor de texto aparece sem seus códigos de cor. Algo que não existe, uma posição além do fim de uma lista, ou uma parte que traz mais de um valor em vez de um número ou texto não mostra nada. Um `{nbt:}` sem caminho, e um `{nbt:` aberto que nunca é fechado com `}`, ficam na linha como escritos, e o vazio é registrado no log.

## Entradas de idioma condicionais

*entradas de idioma que dependem de uma condição*

`<namespace>/langgates/<name>/*.json`

Uma pasta de condição reúne entradas de idioma que um pacote só carrega enquanto suas condições valem, por exemplo uma opção do pacote em `true`. Você escolhe o nome da pasta. O `gate.json` lista as condições, e cada `<code>.json` ao lado, nomeado como um arquivo de `lang/`, como `en_us.json`, guarda apenas as entradas que a pasta altera.

`assets/mypack/langgates/stupid_names/gate.json` liga a pasta por meio de uma opção do pacote.

```json
{
  "requires": ["config:stupidNames"]
}
```

`assets/mypack/langgates/stupid_names/en_us.json` guarda as entradas que ela altera.

```json
{
  "block.mypack.block_a": "Stupid Block!"
}
```

| Chave      | Obrigatória | Valor           | Padrão           | O que faz                                                                                                                                                           |
| ---------- | ----------- | --------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | não         | lista de textos | sempre se aplica | O que o `requires` de qualquer definição aceita: ids de mods, namespaces de pacotes, opções `config:` e caminhos `file:`. A pasta só vale enquanto todos se cumprem |

As entradas de uma pasta substituem a mesma chave do arquivo de idioma e acrescentam as que ele não tem, até uma chave que nenhum arquivo de idioma tem. Enquanto nenhuma pasta vale, o arquivo de idioma é usado como está.

As pastas de condição são lidas toda vez que o idioma carrega, então F3+T aplica uma edição nos arquivos. Alternar uma opção `config:` que uma pasta usa recarrega os idiomas ao clicar em Concluído em Opções do pacote, sem reiniciar.

Várias pastas se acumulam. Valem na ordem dos pacotes, do mais baixo para o mais alto, e dentro de um pacote pelo nome da pasta, sem diferenciar maiúsculas de minúsculas; vence a última que define uma chave. Todos os `requires` de uma pasta precisam valer, então duas pastas com condições diferentes funcionam como um «ou». Uma pasta vale por cima do arquivo de idioma, qualquer que seja o pacote que tenha um ou outro, mas um arquivo `lang/` em um pacote do nível que sobrescreve ([Pacotes de recursos: quem vence](01-getting-started.md#pacotes-de-recursos-quem-vence)) ainda vence uma pasta em um pacote que não é desse nível.

Uma pasta para chaves do vanilla ou de outro mod fica sob o namespace dele, `assets/minecraft/langgates/<name>/`, e se empilha acima do jar do próprio mod. Para uma pasta que só deve valer quando um mod está instalado, use uma entrada `file:` ou um namespace de pacote: um id de mod em `requires` que não esteja instalado interrompe o jogo e lista os mods de que os pacotes precisam. Um pacote escrito para a 1.12.2 coloca arquivos `<code>.lang` nas mesmas pastas ([Pacotes escritos para 1.12.2](02-how-packs-work.md#pacotes-escritos-para-1122)).

## Poções, tipos de poção e fermentação

*criação, saque e comércio*

`<namespace>/potions/*.json`

O caminho do arquivo é o nome de registro do efeito, então `mypack/potions/ruby_sight.json` registra `mypack:ruby_sight`, que um tipo de poção então nomeia.

```json
{
  "name": "effect.mypack.ruby_sight",
  "color": "C0304A",
  "badEffect": false,
  "beneficial": true,
  "instant": false,
  "effectiveness": 0.5,
  "iconTexture": "mypack:textures/effect/ruby_sight.png",
  "attributes": [
    { "attribute": "minecraft:generic.movement_speed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

`<namespace>/potions/*.json`

```json
{
  "color": "C0304A",
  "icon": { "x": 2, "y": 1 }
}
```

| Chave           | Obrigatória | Valor              | Padrão                                              | O que faz                                                                                                                   |
| --------------- | ----------- | ------------------ | --------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------- |
| `name`          | não         | chave de tradução  | `effect.<namespace>.<name>`                         | O que o jogador vê                                                                                                          |
| `color`         | não         | cor hex            | `FFFFFF`                                            | Cor da partícula                                                                                                            |
| `badEffect`     | não         | booleano           | `false`                                             | `true`: conta como prejudicial, então um olho de aranha fermentado o inverte. `false`: não conta                            |
| `beneficial`    | não         | booleano           | `false`                                             | `true`: exibido como um efeito bom. `false`: não é exibido como efeito bom                                                  |
| `instant`       | não         | booleano           | `false`                                             | `true`: aplica-se uma vez em vez de ao longo do tempo. `false`: aplica-se ao longo do tempo                                 |
| `effectiveness` | não         | float              | `0.5`                                               | Aceito para que um arquivo do 1.12.2 carregue, e não faz nada em nenhuma linha: o vanilla do 1.12.2 também nunca o lê       |
| `attributes`    | não         | lista de objetos   | nenhum                                              | `attribute` (o id do jogo, como `minecraft:generic.movement_speed`), `uuid`, `amount` (`0.0`), `operation` (`0`)            |
| `icon`          | não         | objeto             | nenhum                                              | `x` e `y`, a coluna e a linha do ícone na folha de status da 1.12.2, cada uma `0` se omitida. Lido apenas sem `iconTexture` |
| `iconTexture`   | não         | caminho de textura | o ícone do RDPL, ou nenhum quando `icon` é definido | Uma imagem que um pacote fornece, como `mypack:textures/effect/rage.png`, desenhada inteira como o ícone                    |
| `noAI`          | não         | booleano           | `false`                                             | `true`: um mob com o efeito tem a IA desligada até o efeito acabar                                                          |

O ícone do efeito é a textura `assets/<namespace>/textures/mob_effect/<name>.png`, de 18 por 18 como as do próprio jogo, e um pacote que a fornece ali sempre vence. Caso contrário, `iconTexture` nomeia uma imagem que um pacote fornece, que é copiada para lá inteira; `icon` sozinho escolhe o ícone de um efeito do vanilla pela sua posição na folha de status da 1.12.2, `x` na horizontal e `y` na vertical a partir de 0, como `{ "x": 2, "y": 1 }` para o super pulo; e um efeito que não nomeia nenhum dos dois mostra o ícone do RDPL.

### Comportamento de poções

*poções*

| Configuração                      | Tipo               | Padrão  | O que faz                                                                                                                                             |
| --------------------------------- | ------------------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breakSpeed`                      | float, de 0 a 16   | `1.0`   | Multiplicador de velocidade de mineração por nível; `0` para a mineração                                                                              |
| `jump`                            | float, de 0 a 16   | `1.0`   | Multiplicador da força de salto por nível; `0` para os saltos                                                                                         |
| `blocksSprint`                    | booleano           | `false` | `true`: um jogador com o efeito não pode correr                                                                                                       |
| `noAI`                            | booleano           | `false` | `true`: um mob com o efeito fica parado com a IA desligada                                                                                            |
| `tickDamage`                      | objeto             | nenhum  | Fere a entidade em um ritmo fixo enquanto o efeito durar, com `amount` (`1.0`), `every` (`20` ticks) e `damageType` (`magic`), além das chaves abaixo |
| `tickDamage.perAmplifier`         | float, de 0 a 1000 | `0.0`   | Dano somado para cada nível acima do I                                                                                                                |
| `tickDamage.halvesPerAmplifier`   | booleano           | `false` | `true`: cada nível acima do I reduz `every` à metade; em 0 ele fere a cada tick                                                                       |
| `tickDamage.fireImmuneMultiplier` | float, de 0 a 100  | `1.0`   | Multiplicador de dano em entidades que o fogo não pode ferir                                                                                          |
| `tickDamage.ignoresHurtTime`      | booleano           | `false` | `true`: cada golpe acerta por inteiro, mesmo logo depois de outro                                                                                     |

### Tipos de poção

*poções, tipos de poção e fermentação*

`<namespace>/potion_types/*.json`

O caminho do arquivo é o nome de registro do tipo de poção, que um item `potion_bottle` então nomeia em `potionTypes`.

```json
{
  "baseName": "ruby_sight",
  "effects": [
    { "potion": "mypack:ruby_sight", "duration": 3600, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

| Chave      | Obrigatória | Valor            | Padrão               | O que faz                                                                                                                                                                                                                                                                                                           |
| ---------- | ----------- | ---------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `baseName` | não         | texto            | o namespace e o nome | Nomeia a poção: a chave de lang `item.minecraft.potion.effect.<baseName>`, com `splash_potion`, `lingering_potion` ou `tipped_arrow` no lugar de `potion` para as outras formas. Um `potion_bottle` que a contém mostra o mesmo nome, e as chaves `potion.effect.<baseName>` de um pacote da 1.12.2 são convertidas |
| `effects`  | sim         | lista de objetos |                      | Veja abaixo                                                                                                                                                                                                                                                                                                         |

Cada efeito aceita `potion` (obrigatório), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) e `showParticles` (`true`).

### Fermentação

*poções, tipos de poção e fermentação*

`<namespace>/brewing/*.json`

O nome do arquivo é de sua escolha, só a pasta é lida, e vários arquivos se acumulam.

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" }
  ]
}
```

Cada entrada é `input`, `ingredient` e `output`, que fermenta um item em outro, ou `from`, `ingredient` e `to`, que transforma um tipo de poção em outro. `ingredient` é obrigatório nos dois casos, e uma entrada também aceita `requires`, de modo que uma receita possa ser ignorada sem que o arquivo seja. `remove` (padrão `false`) tira a receita descrita em vez de adicioná-la, inclusive as receitas do próprio jogo.

## Encantamentos

*criação, saque e comércio*

`<namespace>/enchantments/*.json`

O caminho do arquivo é o nome de registro do encantamento, então `mypack/enchantments/venom_edge.json` registra `mypack:venom_edge`. Ele vai nos itens da sua `category` e em cada item citado em `items`; a mesa de encantamento o oferece, o saque o carrega e os aldeões o negociam como qualquer outro. Um arquivo de [itens vinculados à alma](#itens-vinculados-à-alma) também pode fazer de um encantamento uma marca.

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 } }
  ],
  "requires": ["mypack"]
}
```

| Chave          | Obrigatória | Valor                                                                                                                               | Padrão                                           | O que faz                                                                                                                             |
| -------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | não         | chave de tradução                                                                                                                   | `enchantment.<namespace>.<nome>`                 | O que o jogador vê                                                                                                                    |
| `maxLevel`     | não         | número inteiro de 1 a 255                                                                                                           | `1`                                              | O nível mais alto. Um valor fora do intervalo é limitado, com uma linha de erro                                                       |
| `rarity`       | não         | `common`, `uncommon`, `rare`, `very_rare`                                                                                           | `common`                                         | Com que frequência a mesa de encantamento e o saque o escolhem: peso 10, 5, 2 ou 1                                                    |
| `slots`        | não         | lista de `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`                                                                     | `["mainhand"]`                                   | Onde o item precisa estar na mão ou vestido para o encantamento valer                                                                 |
| `category`     | não         | `armor`, `armor_head`, `armor_chest`, `armor_legs`, `armor_feet`, `weapon`, `digger`, `fishing_rod`, `breakable`, `bow`, `wearable` | nenhuma                                          | Os tipos de item que o aceitam. `weapon` são as espadas e `digger` são machados, picaretas e pás                                      |
| `items`        | não         | lista de ids de itens                                                                                                               | nenhum                                           | Outros itens que o aceitam, ou os únicos quando não há `category`                                                                     |
| `treasure`     | não         | booleano                                                                                                                            | `false`                                          | `true`: só aparece no saque ou em trocas, a mesa de encantamento nunca o oferece. `false`: a mesa de encantamento pode oferecê-lo     |
| `minCost`      | não         | objeto com `base` e `perLevel`                                                                                                      | `11` e `10`                                      | O poder de encantamento que o nível exige                                                                                             |
| `maxCost`      | não         | objeto com `base` e `perLevel`                                                                                                      | o `base` de `minCost` mais 5, e o seu `perLevel` | O maior poder de encantamento em que o nível ainda aparece                                                                            |
| `incompatible` | não         | lista de ids de encantamento                                                                                                        | nenhum                                           | Encantamentos que se recusam a dividir um item com este, na mesa de encantamento, na bigorna e em `/enchant`. Listar de um lado basta |
| `effects`      | não         | lista de objetos                                                                                                                    | nenhum                                           | O que o encantamento faz, veja abaixo                                                                                                 |
| `requires`     | não         | lista de ids de mods                                                                                                                | nenhum                                           | Ignora o arquivo quando um desses mods está ausente                                                                                   |

Um arquivo sem `category` e sem `items` é ignorado com uma linha de erro no log, assim como um sem slot utilizável. Um id em `items` que nenhum mod instalado fornece não causa problema. Os custos seguem `base + perLevel * (level - 1)`.

Cada entrada de `effects` tem um `type`:

| Tipo           | Chaves                                  | O que faz                                                                                                                                                                                                                        |
| -------------- | --------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `protection`   | `from`, `amount`                        | Conta como pontos de proteção na armadura vestida, como os encantamentos de proteção do vanilla. `from` lista `all`, `fire`, `fall`, `explosion` e `projectile` (sem ele vale `all`, que não cobre o dano que ignora a proteção) |
| `damage`       | `mob`, `amount`                         | Dano extra com a arma, contra mobs `any` (padrão), `undead`, `arthropod` ou `illager`                                                                                                                                            |
| `apply_effect` | `on`, `potion`, `duration`, `amplifier` | Dá um efeito de poção. `on` é `attack` (o mob atingido o recebe, padrão) ou `hurt` (o atacante o recebe quando quem o usa é atingido). `potion` é obrigatório, `duration` é em ticks (`100`) e `amplifier` vai de 0 a 255 (`0`)  |

`amount` e `duration` usam o mesmo par `base` e `perLevel` dos custos, e `protection` arredonda os dois para baixo, para pontos inteiros. Um efeito `protection` em um slot que não é de armadura, e um `apply_effect` que cita uma poção desconhecida, são ignorados com uma linha de erro.

O registro de encantamentos é salvo com o mundo, como as poções personalizadas. Remover o pack leva o servidor ao aviso do Forge sobre entradas ausentes, que pede uma confirmação e antes faz um backup do mundo; um servidor dedicado espera por ela, a menos que seja iniciado com `-Dfml.queryResult=confirm`. O id continua reservado para que nenhum outro encantamento o assuma, os itens o guardam na sua tag como id de texto, o vanilla o ignora enquanto o pack está ausente, e ele volta quando o pack volta.

## Trabalho na bigorna

*criação, saque e comércio*

`<namespace>/anvils/*.json`

O nome do arquivo é de sua escolha, só a pasta é lida, e vários arquivos se acumulam. Cada arquivo é um trabalho.

Coloque o item nomeado no slot esquerdo de uma bigorna e o item `with` no direito, e a bigorna devolve o item da esquerda com os encantamentos listados, ou o seu `result`, pelos níveis indicados; um de cada é gasto, a menos que uma quantidade peça mais, e o resto de cada pilha permanece na bigorna. Retirar o resultado também pode render um avanço, e o item pode ficar impedido de uso até que esse avanço seja obtido: uma espada que só golpeia depois de trabalhada.

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "result": "minecraft:golden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "grants": "mypack:sword_rite",
  "locks": true
}
```

| Chave                                                                       | Obrigatória | Valor                                                  | Padrão             | O que faz                                                                                                                                                                                                                                                                       |
| --------------------------------------------------------------------------- | ----------- | ------------------------------------------------------ | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                                                      | sim         | nome de item, uma lista deles ou `{ "item", "count" }` |                    | O que vai no slot esquerdo, qualquer item de uma lista, e quantos dele um trabalho consome, um por padrão; o resto da pilha fica para o próximo. `{ "item": "minecraft:coal", "count": 8 }` com um `result` de diamante são oito carvões por um diamante                        |
| `with`                                                                      | sim         | nome de item, uma lista deles ou `{ "item", "count" }` |                    | O que vai no slot direito, qualquer item de uma lista, e quantos dele são gastos, um por padrão: `{ "item": "minecraft:coal", "count": 10 }` pede uma pilha de pelo menos dez e consome dez. Uma bigorna nunca se manifesta por um item solitário, então todo trabalho é um par |
| `result`                                                                    | não         | nome de item, ou `{ "item", "count" }`                 | o item da esquerda | O que sai no lugar do item da esquerda, e quantos, um por padrão, mantendo as tags do item da esquerda, de modo que uma picareta de ferro inquebrável e dez carvões podem voltar como uma de diamante inquebrável. Os encantamentos vão para o que sair                         |
| `levels`                                                                    | não         | int                                                    | `1`                | Os níveis de experiência que o trabalho custa, no mínimo 1                                                                                                                                                                                                                      |
| `enchantments`                                                              | não         | objeto de nome de encantamento para nível              | nenhum             | Com o que o item volta. Um nível que ele já tem naquele valor ou acima é deixado como está, e sem nada a elevar a bigorna não oferece nada, a menos que `grants` esteja definido                                                                                                |
| `grants`                                                                    | não         | `namespace:path`                                       | nenhum             | Um avanço obtido quando o trabalho é retirado. Forneça-a em `advancements/` com um critério `impossible`, para que nada mais a conceda                                                                                                                                          |
| `locks`                                                                     | não         | booleano                                               | `false`            | `true`: até que o jogador tenha `grants`, o item não pode golpear nada, ser usado nem cavar; ele é informado do que o item aguarda quando o pega na mão. Colocá-lo na bigorna continua permitido, e é assim que ele é desbloqueado. `false`: o item nunca fica bloqueado        |
| `advancement`                                                               | não         | `namespace:path`                                       | nenhum             | Uma conquista que o jogador precisa ter antes de o trabalho ser oferecido, então sem ela o slot de resultado fica vazio. Diferente de `grants`, que o trabalho concede, esta é exigida dele                                                                                     |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | não         | como as chaves `needs` de um item                      | nenhum             | As chaves de posição, iguais às `needs` de um item: o trabalho só é oferecido a um jogador que as cumpre                                                                                                                                                                        |

Os reparos e combinações da própria bigorna não são alterados: isto só responde quando a esquerda contém um item nomeado e a direita contém o seu `with`.

Um mob com `collectsExperience` também gasta seus níveis aqui. Enquanto segura `item` na mão principal e `with` na mão secundária e tem `levels` para pagar, ele caminha até uma bigorna, bigorna lascada ou bigorna danificada a até 16 blocos na horizontal e 4 para cima ou para baixo, e a opera quando está a 3 blocos dela: os níveis saem dos seus como saem dos de um jogador, `with` é consumido, a bigorna se desgasta como sob um jogador, e o trabalho termina na sua mão principal. Ao passar por um item caído que algum trabalho de bigorna nomeia em `with`, ele o pega para a mão secundária. `grants` e `locks` só dizem respeito a jogadores, então um mob não obtém nada de `grants` e nenhum bloqueio o detém.

O trabalho de bigorna de um mob ignora `advancement` e as chaves de posição, já que um mob não tem conquista nem posição de time.

### Caro demais

Um arquivo com `tooExpensive` move o ponto em que a bigorna desiste. Um trabalho que custa esse tanto de níveis ou mais mostra "Caro demais!" e não pode ser retirado, exceto no modo criativo, e uma simples renomeação continua custando no máximo um nível a menos. A chave pode ficar no próprio arquivo ou ao lado de um trabalho, e vale o arquivo carregado por último.

```json
{
  "tooExpensive": 60
}
```

| Chave          | Obrigatória | Valor             | Padrão | O que faz                                                                  |
| -------------- | ----------- | ----------------- | ------ | -------------------------------------------------------------------------- |
| `tooExpensive` | sim         | int, de 1 a 32767 | `40`   | O custo em níveis a partir do qual um trabalho na bigorna fica caro demais |

### Regras da bigorna

Um arquivo com `match` muda como a bigorna conserta e combina o item que ele nomeia. Uma chave omitida mantém o jeito vanilla, então um arquivo só com `match` funciona exatamente como o vanilla. A renomeação nunca é tocada: o nível dela e o custo de trabalho anterior que os itens carregam continuam somando a qualquer custo definido aqui.

```json
{
  "match": "minecraft:iron_sword",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| Chave                                                                       | Obrigatória | Valor                                      | Padrão                                 | O que faz                                                                                                                                                        |
| --------------------------------------------------------------------------- | ----------- | ------------------------------------------ | -------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`                                                                     | sim         | nome de item, `#tag` ou `*`                |                                        | O item do slot esquerdo a que a regra se aplica. Um nome de item vence uma tag e uma tag vence `*`; entre dois do mesmo tipo vale o arquivo carregado por último |
| `advancement`                                                               | não         | `namespace:path`                           |                                        | Uma conquista que o jogador precisa ter antes de a regra se aplicar. Não cumprida, a bigorna responde como o vanilla                                             |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | não         | como as chaves `needs` de um item          |                                        | As chaves de posição, iguais às `needs` de um item. Não cumpridas, a bigorna responde como o vanilla                                                             |
| `repairWith`                                                                | não         | nome de item, `#tag` ou `*`                | o material de conserto do próprio item | O que o conserta a partir do slot direito                                                                                                                        |
| `repairPerUnit`                                                             | não         | número acima de 0 até 1                    | `0.25`                                 | A fração da durabilidade total que cada item de conserto devolve                                                                                                 |
| `repairCost`                                                                | não         | int de 1 a 32767, ou `{ "multiplier": n }` | vanilla                                | Os níveis que um conserto custa. Um número substitui o preço vanilla, e um multiplicador acima de 0 até 100 o ajusta, arredondado e no mínimo 1                  |
| `combineCost`                                                               | não         | como `repairCost`                          | vanilla                                | O mesmo para juntar dois desse item                                                                                                                              |
| `bookCost`                                                                  | não         | como `repairCost`                          | vanilla                                | O mesmo para um livro encantado no slot direito                                                                                                                  |
| `penalty`                                                                   | não         | `"vanilla"`, `"none"` ou `{ "factor": n }` | `"vanilla"`                            | Como o custo de trabalho anterior cresce a cada uso. O vanilla o dobra e soma um, `none` o deixa onde está, e um fator de 0 a 16 o multiplica e soma um          |
| `repair`                                                                    | não         | booleano                                   | `true`                                 | `true`: a bigorna o conserta. `false`: a bigorna não o conserta                                                                                                  |
| `combine`                                                                   | não         | booleano                                   | `true`                                 | `true`: a bigorna junta dois dele. `false`: a bigorna não junta dois dele; livros encantados continuam valendo                                                   |

## Afixos e engastes

*criação, saque e comércio*

`<namespace>/affixes/*.json`, `<namespace>/gems/*.json`

Você escolhe os nomes dos arquivos; apenas as pastas são lidas, e vários arquivos se acumulam. Um arquivo de afixos nomeia um item e os bônus que ele pode sortear, e um arquivo de gema nomeia um item que se encaixa em um engaste.

Um item correspondente é sorteado uma vez, na primeira vez que um jogador o segura, e mantém o que sorteou. As gemas entram nos engastes em uma bigorna pelos níveis da gema. O item não pode empilhar. Um pacote removido deixa os valores sorteados na pilha.

Com um item já sorteado que tem um engaste vazio no espaço esquerdo de uma bigorna e uma gema no direito, a bigorna devolve o item com a gema no primeiro engaste vazio e o bônus da gema somado, e gasta uma gema. Um item sem engaste vazio não recebe oferta nenhuma, e uma gema nunca é retirada. A dica do item mostra cada afixo pelo seu `name`, depois cada engaste, vazio ou com a sua gema.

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

| Chave     | Obrigatória | Valor              | Padrão | O que faz                                                                                          |
| --------- | ----------- | ------------------ | ------ | -------------------------------------------------------------------------------------------------- |
| `item`    | sim         | nome do item       |        | O item que sorteia. Não pode empilhar: um item empilhável é um erro e o arquivo é ignorado         |
| `rolls`   | não         | `{ "min", "max" }` | `1`    | Quantos afixos diferentes ele sorteia                                                              |
| `sockets` | não         | `{ "min", "max" }` | `0`    | Quantos engastes de gema ele sorteia                                                               |
| `affixes` | sim         | lista de objetos   |        | O que ele pode sortear, cada entrada como abaixo. Uma entrada com atributo desconhecido é ignorada |

Cada entrada de `affixes` aceita:

| Chave       | Obrigatória | Valor                                                           | Padrão | O que faz                                                                                                  |
| ----------- | ----------- | --------------------------------------------------------------- | ------ | ---------------------------------------------------------------------------------------------------------- |
| `name`      | não         | texto, ou uma chave de idioma                                   | nenhum | A linha que a dica do item mostra para ele                                                                 |
| `attribute` | sim         | nome do atributo                                                |        | O que ele muda, como `generic.attackDamage` ou `generic.maxHealth`                                         |
| `min`       | não         | número                                                          | `0`    | O mínimo que ele soma                                                                                      |
| `max`       | não         | número                                                          | `min`  | O máximo que ele soma. Valores iguais dão um bônus exato, senão sorteia-se entre os dois                   |
| `operation` | não         | `0`, `1` ou `2`                                                 | `0`    | `0` soma ao atributo, `1` multiplica a base, `2` multiplica o total                                        |
| `slot`      | não         | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet` ou `any` | `any`  | O espaço em que o item precisa estar para o bônus valer                                                    |
| `weight`    | não         | int                                                             | `1`    | Quão provável ele é ao lado dos outros. Os afixos de um item são diferentes entre si, escolhidos pelo peso |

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

| Chave       | Obrigatória | Valor                                                           | Padrão | O que faz                                                                                                          |
| ----------- | ----------- | --------------------------------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------ |
| `item`      | sim         | nome do item                                                    |        | A gema, que vai no espaço direito da bigorna                                                                       |
| `name`      | não         | texto, ou uma chave de idioma                                   | o item | O que a dica mostra quando a gema está em um engaste                                                               |
| `attribute` | sim         | nome do atributo                                                |        | O que a gema muda                                                                                                  |
| `amount`    | não         | número                                                          | `0`    | O que ela soma                                                                                                     |
| `operation` | não         | `0`, `1` ou `2`                                                 | `0`    | Como em um afixo                                                                                                   |
| `slot`      | não         | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet` ou `any` | `any`  | Como em um afixo                                                                                                   |
| `levels`    | não         | int                                                             | `1`    | Os níveis de experiência que encaixar a gema custa, no mínimo 1 e sempre abaixo do ponto de caro demais da bigorna |

## Mesa de encantamento

*criação, saque e comércio*

`<namespace>/enchanting/*.json`

O nome do arquivo é você quem escolhe, só a pasta é lida, e vários arquivos se somam. Um arquivo com `enchantment` molda um encantamento, um com `match` molda um item, e qualquer outro ajusta a mesa como um todo. Uma chave omitida mantém o jeito vanilla, então um arquivo só com `enchantment` ou `match` não muda nada. A opção `enchanting` na categoria `data` da configuração desliga a pasta inteira.

### Cada encantamento

```json
{
  "enchantment": "minecraft:sharpness",
  "weight": 30,
  "minLevel": 2,
  "maxLevel": 4
}
```

| Chave         | Obrigatória | Valor                | Padrão  | O que faz                                                                                               |
| ------------- | ----------- | -------------------- | ------- | ------------------------------------------------------------------------------------------------------- |
| `enchantment` | sim         | nome de encantamento |         | A qual encantamento o arquivo se refere                                                                 |
| `off`         | não         | booleano             | `false` | `true`: a mesa nunca o oferece; saque, comércio e bigornas ainda podem. `false`: a mesa pode oferecê-lo |
| `weight`      | não         | int, 1 ou mais       | o dele  | Com que frequência ele sai em relação aos outros; no vanilla vai de 1 para os mais raros a 10           |
| `minLevel`    | não         | int, 1 ou mais       | o dele  | O nível mais baixo que a mesa oferece                                                                   |
| `maxLevel`    | não         | int, 1 ou mais       | o dele  | O nível mais alto que a mesa oferece, que pode passar do máximo do próprio encantamento                 |

### Cada item

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| Chave            | Obrigatória | Valor                          | Padrão                   | O que faz                                                                                                                                                      |
| ---------------- | ----------- | ------------------------------ | ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`          | sim         | nome de item, `#tag` ou `*`    |                          | O item na mesa. Um nome de item vence uma tag e uma tag vence `*`; entre dois do mesmo tipo vale o arquivo carregado por último                                |
| `enchantable`    | não         | booleano                       | vanilla                  | `true` deixa a mesa aceitar um item que o vanilla recusa, e `false` recusa um que ela aceitaria                                                                |
| `enchantability` | não         | int, 1 ou mais                 | o do próprio item        | O quanto ele aceita encantamentos: quanto maior, mais fortes e numerosos os sorteios. No vanilla vai de 1 a 25; ferramentas de diamante têm 10 e as de ouro 22 |
| `enchantments`   | não         | lista de nomes de encantamento | o que combina com o item | Os únicos encantamentos que a mesa pode sortear para ele, combinem ou não com ele de outro modo                                                                |

Um item que se tornou encantável sem ter encantabilidade própria também precisa de `enchantability`, senão nada é sorteado para ele.

### A mesa inteira

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "keepLapis": true
}
```

| Chave           | Obrigatória | Valor                              | Padrão      | O que faz                                                                                                                                                                                                                                                                                                                              |
| --------------- | ----------- | ---------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantLevels` | não         | lista de 3 ints, cada um 1 ou mais | sorteado    | O nível que cada slot, de cima para baixo, pede no lugar do sorteado; os encantamentos dele também são sorteados nesse nível                                                                                                                                                                                                           |
| `enchantCosts`  | não         | lista de 3 ints, cada um 0 ou mais | `[1, 2, 3]` | Os níveis que cada slot tira ao ser escolhido                                                                                                                                                                                                                                                                                          |
| `lapisCosts`    | não         | lista de 3 ints, cada um 1 ou mais | `[1, 2, 3]` | O lápis-lazúli que cada slot tira ao ser escolhido, que precisa estar na mesa                                                                                                                                                                                                                                                          |
| `shelfCap`      | não         | int, 0 ou mais                     | `15`        | Quantas estantes de livros contam no máximo                                                                                                                                                                                                                                                                                            |
| `shelfPower`    | não         | número de 0 a 16                   | `1`         | Quanto cada estante de livros conta, arredondado sobre o total                                                                                                                                                                                                                                                                         |
| `keepLapis`     | não         | booleano                           | `false`     | `true` faz o lápis-lazúli posto na mesa ficar lá quando a tela fecha, aparecer para o próximo jogador que a abrir e cair quando a mesa é quebrada. Um segundo jogador que abrir a mesa enquanto outro a tem aberta encontra o slot vazio. `false`: a mesa não o guarda, então o lápis-lazúli volta para o jogador quando a tela fecha. |

A tela continua mostrando o um, dois e três do vanilla ao lado dos slots e nas dicas deles; o que a mesa confere e tira segue o arquivo.

## Dormir

`<namespace>/sleeping/*.json` define como funcionam as camas e o pulo da noite no servidor inteiro. O nome do arquivo é escolhido pelo pack; vários arquivos se somam, uma chave que um arquivo posterior define vence, e uma chave omitida mantém o vanilla.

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

| Chave                 | Obrigatório | Valor                    | Padrão  | O que faz                                                                                                                                                                                                                                |
| --------------------- | ----------- | ------------------------ | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bedSetsSpawn`        | não         | booleano                 | `true`  | `true`: dormir numa cama define o ponto de spawn. `false` e dormir numa cama não move mais um ponto de spawn que o jogador já tem; a tela da cama ganha um botão Definir spawn. Um jogador sem ponto de spawn válido ainda recebe a cama |
| `bedSpawnByDay`       | não         | booleano                 | `false` | `true` e usar uma cama de dia define o ponto de spawn ali, a menos que o jogador agache. `false`: uma cama usada de dia não define ponto de spawn ali. Lido só quando `bedSetsSpawn` é `false`                                           |
| `sleepShare`          | não         | inteiro de 0 a 100       | `100`   | Porcentagem dos jogadores contados que precisam estar dormindo para pular a noite; `0` significa que basta um dorminhoco                                                                                                                 |
| `sleepLeavesOutBelow` | não         | inteiro (Y)              | nenhum  | Jogadores acordados parados abaixo deste Y ficam de fora da contagem                                                                                                                                                                     |
| `sleepSays`           | não         | chave de idioma ou texto | nenhum  | Fala para os jogadores daquela dimensão quando alguém dorme                                                                                                                                                                              |
| `wakeSays`            | não         | chave de idioma ou texto | nenhum  | Fala quando alguém sai da cama ainda de noite                                                                                                                                                                                            |
| `morningSays`         | não         | chave de idioma ou texto | nenhum  | Fala quando dormir pula a noite                                                                                                                                                                                                          |
| `sleepSaysIn`         | não         | `chat` ou `bar`          | `chat`  | Onde as três falas aparecem: no chat ou na barra de ação                                                                                                                                                                                 |

As falas recebem `%1$s` o nome do jogador, `%2$s` os jogadores dormindo, `%3$s` os jogadores contados e `%4$s` os jogadores deixados de fora; a fala da manhã cita um dos últimos jogadores que dormiam. Um valor é uma das chaves prontas do RDPL (`rdpl.sleep.asleep`, `rdpl.sleep.awake`, `rdpl.sleep.morning`), uma chave do arquivo de idioma do pack ou texto puro, mostrado como está escrito.

Com `bedSetsSpawn` definido como `false`, a tela da cama mostra o botão Definir spawn quando a cama não é o ponto de spawn do jogador, uma linha azul quando é, uma linha vermelha quando o jogador ainda não tem ponto de spawn e esta cama vira o ponto, e uma linha verde assim que o botão o moveu. Um ponto de spawn definido com `/spawnpoint` conta como um que o jogador tem. Com `bedSpawnByDay`, a linha própria do vanilla diz que o ponto de spawn foi definido. Um jogador sem RDPL no cliente não ganha o botão, e o ponto de spawn continua onde estava.

`sleepShare` define a regra do jogo `playersSleepingPercentage` em todas as dimensões quando o servidor inicia; uma dimensão cujo arquivo `gamerules` próprio cita essa regra mantém o seu valor, e o `/gamerule` de um operador volta ao valor anterior no próximo início enquanto a chave estiver definida. `sleepLeavesOutBelow` é a contagem própria do RDPL, então a contagem de jogadores dormindo na barra de ação do vanilla continua mostrando os números do vanilla.

Um `rules.sleep` definido como `false` num ambiente impede que uma dimensão tenha qualquer sono ([Ambientes](06-the-world-1.md#ambientes)).

## Drops de blocos

*criação, saque e comércio*

`<namespace>/block_drops/*.json`

O nome do arquivo é de sua escolha, só a pasta é lida, e vários arquivos se acumulam.

A tabela de saque de um bloco decide o que ele solta, mas fornecer uma assume a tabela inteira, e uma tabela de saque não pode dar experiência. Uma regra aqui nomeia um bloco e o que quebrá-lo solta além dos drops habituais, ou no lugar deles, experiência incluída, e deixa a tabela do próprio bloco em paz.

```json
{
  "block": "minecraft:stone",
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

`<namespace>/block_drops/*.json`

```json
{
  "block": "minecraft:wheat",
  "properties": { "age": "7" },
  "drops": [
    { "item": "minecraft:gold_nugget", "chance": 0.1 }
  ]
}
```

Uma regra pode rodar um script no lugar dos drops, ou junto com eles. Esta roda um arquivo de script com um argumento e um include compartilhado, e não solta drop nenhum:

```json
{
  "block": "minecraft:stone",
  "scriptFile": "scripts/deep_stone.js",
  "args": { "tier": 2 },
  "include": ["scripts/common.js"]
}
```

| Chave                                                                                                   | Obrigatória     | Valor                                  | Padrão  | O que faz                                                                                                                                                                                                                     |
| ------------------------------------------------------------------------------------------------------- | --------------- | -------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                                                                                 | sim             | id de bloco                            |         | O bloco que a regra observa                                                                                                                                                                                                   |
| `properties`                                                                                            | não             | objeto de propriedade e valor          | nenhum  | Só os estados com esses valores, como `{ "axis": "x" }` em um tronco; sem isso, todo estado. Um `meta` da 1.12.2 não é lido                                                                                                   |
| `replace`                                                                                               | não             | booleano                               | `false` | Se os drops habituais são descartados antes de estes serem sorteados: `true` são descartados, `false` são mantidos junto com estes                                                                                            |
| `advancement`                                                                                           | não             | `namespace:path`                       | nenhum  | A regra só vale para um jogador que tenha esse avanço, de modo que o mesmo bloco pode soltar uma coisa antes e outra depois                                                                                                   |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não             | como em uma trava de receita           | nenhum  | A posição que o jogador que quebra o bloco precisa, verificada como para uma trava de receita. Uma quebra sem jogador nunca atende a essa exigência                                                                           |
| `luckAtLeast`, `luckAtMost`                                                                             | não             | float                                  | nenhum  | O atributo Sorte do jogador precisa estar no mínimo, ou no máximo, neste valor. Uma quebra sem jogador nunca atende a essa exigência                                                                                          |
| `once`                                                                                                  | não             | objeto                                 | nenhum  | Faz a regra valer uma vez para cada jogador. `per` tem de ser `player` e `grant` o id de um avanço. A regra se aplica a um jogador que ainda não tem esse avanço, e o avanço é dado a ele assim que a regra roda. Veja abaixo |
| `runs`                                                                                                  | não             | id de função                           | nenhum  | Uma função executada cada vez que a regra se aplica, como o jogador que quebrou o bloco, ou no bloco quando nenhum jogador o quebrou. Uma função que nenhum pacote fornece é registrada no log                                |
| `where`                                                                                                 | não             | objeto                                 | nenhum  | `dimensions`, `environments`, `seasons`, `biomes` e `structures`, verificados no bloco. Ausente significa em todo lugar                                                                                                       |
| `when`                                                                                                  | não             | objeto                                 | nenhum  | Julga a quebra pelas mesmas chaves do `when` de uma carta. Sem ele, não há verificação                                                                                                                                        |
| `script`                                                                                                | não             | texto                                  | nenhum  | Texto de script inline no lugar de `scriptFile`, nunca os dois. Ele vê `pos`, a posição do bloco, com `drops` e `state` junto. Retornar `"cancel"` limpa os drops                                                             |
| `scriptFile`                                                                                            | não             | `scripts/<name>.js`                    | nenhum  | Um arquivo de script rodado do mesmo jeito que `script`, no lugar dele                                                                                                                                                        |
| `args`                                                                                                  | não             | objeto                                 | nenhum  | Os valores que o script lê como `args`. Um valor que não seja um objeto é registrado no log e ignorado                                                                                                                        |
| `include`                                                                                               | não             | `scripts/<name>.js` ou uma lista delas | nenhum  | Arquivos de script que rodam antes, no mesmo escopo do script                                                                                                                                                                 |
| `drops`                                                                                                 | não, com script | lista de drops                         |         | Cada um sorteado por conta própria quando o bloco é quebrado                                                                                                                                                                  |

Cada drop:

| Chave        | Obrigatória                   | Valor                       | Padrão   | O que faz                                                                                                                                                                                                                                                                                                                    |
| ------------ | ----------------------------- | --------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | sim, a menos que `experience` | id de item                  |          | O que cai                                                                                                                                                                                                                                                                                                                    |
| `experience` | não                           | número ou `low-high`        |          | No lugar de um item, essa quantidade de experiência em orbes, sorteada de modo uniforme dentro do intervalo. `chance` e `silkTouch` se aplicam como para um item                                                                                                                                                             |
| `count`      | não                           | número ou `low-high`        | `1`      | Quantos, sorteados de modo uniforme dentro do intervalo                                                                                                                                                                                                                                                                      |
| `chance`     | não                           | float                       | `1.0`    | A chance de o drop acontecer, sendo `0.05` uma quebra em cada vinte                                                                                                                                                                                                                                                          |
| `fortune`    | não                           | int                         | `0`      | Até essa quantidade extra por nível de Fortuna na ferramenta                                                                                                                                                                                                                                                                 |
| `silkTouch`  | não                           | `either`, `only` ou `never` | `either` | Se o drop exige uma coleta com Toque Suave, a recusa, ou tanto faz. Vale como uma coleta quando um jogador quebra, com uma ferramenta de Toque Suave, um bloco que pode ser coletado assim pela regra da 1.12.2: um bloco inteiro sem entidade de bloco, ou painéis de vidro, barras de ferro, teias de aranha e baús do End |

As regras veem toda quebra que solta o saque do bloco, como na 1.12.2: a de um jogador, e explosões, pistões, água corrente, mobs e um mob de pacote cavando através do bloco, que sorteiam toda regra sem `advancement`. Onde uma explosão reduz os drops do próprio bloco, cada item sorteado sobrevive com as mesmas chances; a experiência não é reduzida. Várias regras para um mesmo bloco se aplicam todas, e um `replace` em qualquer uma delas limpa antes os drops habituais.

Um `when` também aceita um membro `script`. Uma regra com script e sem drops é válida. O script roda depois da função `runs`, e um script que retorna `"cancel"` cancela os drops daquela quebra. Todo o contrato de scripts está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

**Uma tag em `block`.** `block` também pode ser uma tag de bloco escrita com `#`, como `"#minecraft:logs"`, e uma regra sobre uma tag aceita um objeto `properties` opcional que a limita a blocos com esses valores de estado, como uma regra sobre um bloco só faz. Um id de tag que não é válido é registrado no log e o arquivo é ignorado. Os membros são calculados na primeira vez que a regra é necessária e de novo depois de um recarregamento.

**Uma vez por jogador.** `once` entrega uma recompensa uma única vez a cada jogador, usando um avanço para lembrar quem já a recebeu. `per` (que tem de ser `player`) e `grant` são obrigatórios, e o arquivo é ignorado com uma linha no log quando algum deles falta ou quando `once` não é um objeto. A regra só conta para um jogador real num servidor, nunca para uma explosão, uma máquina ou um jogador falso, e só enquanto esse jogador não tiver o avanço `grant`. Depois que a regra larga os seus itens e executa a sua função, o jogador recebe o avanço, então a próxima quebra não faz nada. Se nenhum pacote fornece o avanço, o log diz que a regra é pulada, e ela nunca vale. `once` pode ser combinado com `advancement`, que também tem de valer.

```json
{
  "block": "minecraft:dirt",
  "replace": true,
  "once": { "per": "player", "grant": "mypack:first_dirt" },
  "runs": "mypack:first_dirt",
  "drops": [ { "item": "minecraft:diamond" } ]
}
```

## Colheita com clique direito

*criação, saque e comércio*

`<namespace>/harvests/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

Clicar com o botão direito numa plantação madura normalmente não faz nada. Um arquivo aqui faz as plantações citadas serem colhidas quando um jogador clica nelas com o botão direito já maduras: a plantação solta seus drops de sempre e é replantada no lugar com idade 0, de modo que um clique faz o trabalho de quebrá-la e plantar uma semente. Sem arquivo nada muda, e um pack que queira deixar a escolha para o jogador coloca uma entrada `config:` em `requires`, como descrito em Opções de pack.

```json
{
  "requires": ["config:enableRightClickHarvest"],
  "crops": ["minecraft:wheat", "minecraft:carrots", "minecraft:potatoes", "minecraft:beetroots", "minecraft:nether_wart"],
  "replant": true
}
```

`<namespace>/harvests/*.json`

```json
{
  "crops": ["minecraft:beetroots", "minecraft:nether_wart"],
  "age": 3,
  "replant": true
}
```

| Chave                                                                                                   | Obrigatória | Valor                        | Padrão                           | O que faz                                                                                                                                  |
| ------------------------------------------------------------------------------------------------------- | ----------- | ---------------------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `crops`                                                                                                 | sim         | lista de ids de bloco        |                                  | Os blocos de plantação colhidos com o clique direito, do vanilla ou de um pack. Um bloco que nada registra é ignorado com uma linha no log |
| `age`                                                                                                   | não         | int                          | o maior `age` que o bloco admite | A idade a partir da qual uma plantação conta como madura, para todas as plantações do arquivo                                              |
| `replant`                                                                                               | não         | boolean                      | `true`                           | Se a plantação volta à idade 0 onde está (`true`), ou é removida depois de soltar os drops (`false`)                                       |
| `requires`                                                                                              | não         | lista de strings             | nenhum                           | Ids de mod, namespaces de pack ou opções `config:` que precisam estar presentes, como em qualquer definição                                |
| `advancement`                                                                                           | não         | texto                        | nenhum                           | Uma conquista que o jogador precisa ter para este arquivo funcionar para ele. Sem ela o arquivo vale para todos                            |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como em uma trava de receita | nenhum                           | A posição que o jogador precisa para este arquivo funcionar para ele, verificada como para uma trava de receita                            |

Qualquer bloco com uma propriedade inteira `age` pode ser citado. Uma plantação que não está madura, um jogador agachado e um espectador ficam com o clique direito de sempre. Os drops são os que quebrar a plantação daria, com o Fortuna da ferramenta na mão e todas as regras de Drops de blocos, e o replantio tira deles uma semente da plantação, se houver. A tarefa `harvestFarmland` do aldeão é separada e não muda.

## Mineração de veios

*criação, saque e comércio*

`<namespace>/veins/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

Quebrar um minério com uma picareta normalmente quebra só aquele bloco. Um arquivo aqui indica um grupo de blocos e as ferramentas que o mineram de uma vez: quando um jogador no modo sobrevivência quebra um bloco do grupo com uma dessas ferramentas na mão principal, os blocos do mesmo tipo que o tocam também são quebrados, os mais próximos primeiro, até um limite. Sem arquivo nada muda, e um pack que queira deixar a escolha para o jogador coloca uma entrada `config:` em `requires`, como descrito em Opções de pack.

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:oak_log", "properties": { "axis": "y" } }],
  "tools": ["minecraft:iron_pickaxe", "minecraft:diamond_pickaxe"],
  "limit": 16,
  "hunger": 0.5,
  "advancement": "mypack:found_ore"
}
```

| Chave                                                                                                   | Obrigatória | Valor                                                                                                        | Padrão | O que faz                                                                                                                                          |
| ------------------------------------------------------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------ | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`                                                                                                | sim         | lista de ids de bloco, com `meta` (1.12.2) ou `properties` (1.20.1 e posteriores) como em um grupo de dureza |        | O grupo. Só blocos de um mesmo tipo formam um veio, nunca dois blocos diferentes do grupo                                                          |
| `tools`                                                                                                 | sim         | lista de ids de item, `modid:item:meta` na 1.12.2                                                            |        | Segurado na mão principal quando o primeiro bloco quebra. Um item que não existe é ignorado com uma linha no log                                   |
| `limit`                                                                                                 | não         | int, de 1 a 256                                                                                              | `16`   | Máximo de blocos quebrados além do primeiro                                                                                                        |
| `hunger`                                                                                                | não         | float, 0 ou mais                                                                                             | `0.1`  | Pontos de fome por bloco extra. 1 ponto equivale a 4 de exaustão. O primeiro bloco custa o valor habitual do vanilla                               |
| `advancement`                                                                                           | não         | texto                                                                                                        | nenhum | Uma conquista que o jogador precisa ter para o grupo valer para ele. Sem ela, vale para todos                                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como em uma trava de receita                                                                                 | nenhum | A posição que o jogador precisa para este grupo funcionar para ele, verificada como para uma trava de receita. Um jogador falso nunca minera veios |
| `requires`                                                                                              | não         | lista de strings                                                                                             | nenhum | Ids de mod, namespaces de pack ou opções `config:` que precisam estar presentes, como em qualquer definição                                        |

Tocar significa dividir uma face, uma aresta ou um canto, então cada bloco tem 26 vizinhos. Só no modo sobrevivência: jogadores no criativo e espectadores quebram um bloco só, como sempre. Para quando a ferramenta quebra ou a barra de comida do jogador chega a 0. Cada bloco extra solta seus drops de sempre, com o Fortuna da ferramenta na mão e todas as regras de Drops de blocos, e gasta um uso da ferramenta. Não age sobre um bloco que um grupo de dureza mantém. São dados de pack só de servidor e não precisam de nada no cliente. Um arquivo sem blocos ou ferramentas válidos é ignorado com uma linha de erro.

## Colunas que caem

*criação, saque e comércio*

`<namespace>/columns/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

Quando um jogador quebra um bloco, a sequência de blocos que caem listados logo acima dele também quebra, até um limite. Cada bloco dispara o próprio evento de quebra, então proteções e terrenos podem impedi-lo, e a coluna não gasta a ferramenta nem usa Fortuna, Toque de Seda, fundição ou fome, seja o que for que esteja na mão.

```json
{
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand"}, "minecraft:red_sand"],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1}
}
```

| Chave                                                                                                   | Obrigatória | Valor                                                                                                        | Padrão  | O que faz                                                                                                                                                                             |
| ------------------------------------------------------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | não         | lista de strings                                                                                             | nenhum  | Ids de mod que precisam estar carregados, como em outros lugares.                                                                                                                     |
| `blocks`                                                                                                | sim         | lista de ids de bloco, com `meta` (1.12.2) ou `properties` (1.20.1 e posteriores) como em um grupo de dureza |         | Correspondências de bloco, na mesma forma de `blocks` da mineração de veios.                                                                                                          |
| `limit`                                                                                                 | não         | int, de 1 a 256                                                                                              | `256`   | Máximo de blocos removidos acima do quebrado.                                                                                                                                         |
| `includeSelf`                                                                                           | não         | bool                                                                                                         | `false` | Quando `true`, quebrar um bloco da lista também remove os blocos da lista acima dele. `false`: remove apenas o bloco quebrado.                                                        |
| `unlessSneaking`                                                                                        | não         | bool                                                                                                         | `false` | Quando `true`, um jogador agachado quebra só esse bloco. `false`: agachar não faz diferença.                                                                                          |
| `dropRules`                                                                                             | não         | bool                                                                                                         | `false` | Quando `true`, os drops de cada bloco da coluna passam por todas as regras de Drops de blocos, como faz uma colheita de plantação. `false`: essas regras não veem os drops da coluna. |
| `alternate`                                                                                             | não         | objeto com `item` e `chance` (0 a 1)                                                                         | nenhum  | Cada bloco da coluna deixa cair `item` numa rolagem bem-sucedida, ou o próprio item do bloco numa falha. Sem ele, cada bloco deixa cair seus drops normais com Fortuna 0.             |
| `advancement`                                                                                           | não         | texto                                                                                                        | nenhum  | Uma conquista que o jogador precisa ter para este arquivo funcionar para ele. Sem ela o arquivo vale para todos.                                                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como em uma trava de receita                                                                                 | nenhum  | A posição que o jogador precisa para este arquivo funcionar para ele, verificada como para uma trava de receita.                                                                      |

Jogadores falsos nunca a acionam, e jogadores no criativo não recebem drops. Os arquivos se acumulam; usa-se o primeiro cujos blocos contêm o bloco acima do quebrado. Ao carregar, o log mostra `Loaded N falling column group(s)`, e um arquivo que cite um bloco não registrado ou um `alternate` inválido registra um erro.

## Decomposição de folhas

*criação, saque e comércio*

`<namespace>/leaf_decay/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, cada arquivo traz uma regra e vários arquivos se acumulam. Um primeiro arquivo precisa de reinício, já que os hooks de decomposição só são registrados na inicialização quando existe um arquivo nesse momento.

Quando um bloco perto de folhas muda, cada folha que a atualização alcança e que o vanilla deixaria decompor é agendada para um tick de decomposição após um atraso aleatório entre `minTicks` e `maxTicks`, em vez de esperar pelos ticks aleatórios do vanilla. A própria decomposição do vanilla decide então se cada folha realmente cai: folhas ainda ligadas a um tronco ficam, e folhas colocadas por um jogador nunca são tocadas.

```json
{
  "blocks": ["minecraft:oak_leaves", {"block": "minecraft:birch_leaves"}],
  "tag": ["minecraft:leaves"],
  "except": {"blocks": ["minecraft:azalea_leaves"]},
  "dimensions": ["minecraft:overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| Chave        | Obrigatória  | Valor                                                                                                                | Padrão             | O que faz                                                                                                                                 |
| ------------ | ------------ | -------------------------------------------------------------------------------------------------------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não          | lista de strings                                                                                                     | nenhum             | Ids de mod que precisam estar carregados, como em outros lugares.                                                                         |
| `blocks`     | uma das três | lista de ids de bloco, ou objetos com `block` e um `properties` opcional com um mapa de nomes de estado para valores |                    | Blocos de folhas que a regra cobre.                                                                                                       |
| `tag`        | uma das três | lista de ids de tag de bloco                                                                                         |                    | Tags de bloco cujos blocos a regra cobre, como `minecraft:leaves`.                                                                        |
| `all`        | uma das três | bool                                                                                                                 | `false`            | Se `true`, todo bloco de folhas que o vanilla deixa decompor é coberto. `false`: as outras duas chaves decidem quais folhas são cobertas. |
| `except`     | não          | objeto com `blocks` e `tag`                                                                                          | nenhum             | Folhas que a regra não cobre mesmo quando as chaves acima as citam, nas mesmas formas.                                                    |
| `dimensions` | não          | lista de ids de dimensão, como `minecraft:overworld` ou `minecraft:the_nether`                                       | todas as dimensões | As dimensões em que a regra vale. Nomes e números não se equivalem.                                                                       |
| `minTicks`   | não          | int, de 1 a 1200                                                                                                     | `10`               | Menor atraso antes do tick de decomposição de uma folha.                                                                                  |
| `maxTicks`   | não          | int, de 1 a 1200                                                                                                     | `60`               | Maior atraso. Não pode ser menor que `minTicks`.                                                                                          |

Uma regra precisa de pelo menos uma entre `blocks`, `tag` e `all`; um arquivo sem nenhuma é ignorado com uma linha de erro, assim como um cujo `maxTicks` seja menor que `minTicks`. A primeira regra, na ordem dos arquivos, que cobre a folha e a dimensão e não a exclui define o atraso. Só são cobertas as folhas que o vanilla deixa decompor. Folhas do Dynamic Trees nunca são tocadas, mesmo que um arquivo as liste. São dados de pacote do servidor e não exigem nada no cliente; sem arquivo não há trabalho extra e as folhas se comportam como hoje. Ao carregar, o log mostra `Loaded N leaf decay rule(s)`, e um arquivo que não cite nenhum bloco registrado nem tag registra `Leaf decay <key> names no registered blocks, ignoring it`.

## Regras de crescimento de árvores

*criação, saque e comércio*

`<namespace>/tree_growth/*.json`

Uma regra dá árvores em crescimento às mudas que não são suas: as do vanilla ou as de outros mods. Ela tem as mesmas chaves de crescimento do bloco `sapling` em [Mudas](03-blocks-and-items-1.md#mudas), e não registra nada. Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

```json
{
  "saplings": ["minecraft:oak_sapling", { "block": "minecraft:birch_sapling" }, "#minecraft:saplings"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:birch_sapling", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| Chave                                          | Obrigatória | Valor                | Padrão                                           | O que faz                                                                                                                                                                                                                                                          |
| ---------------------------------------------- | ----------- | -------------------- | ------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `saplings`                                     | sim         | um alvo ou uma lista |                                                  | Os estados de muda que a regra pega. Um alvo é `"minecraft:oak_sapling"`, `{"block": "minecraft:birch_sapling"}`, ou uma tag de bloco `"#minecraft:saplings"`. Quando duas regras casam com o mesmo estado, a primeira carregada vence e a outra registra um aviso |
| `chance`                                       | não         | número de `0` a `1`  | nenhum: o tick aleatório do próprio bloco decide | Chance de um tick aleatório ou de crescimento contar, `0.2` para um em cinco. Quando dado, o RDPL decide o tick aleatório da muda no lugar do bloco                                                                                                                |
| `light`                                        | não         | int, como em Mudas   | nenhum: o tick aleatório do próprio bloco decide | Quando dado, o RDPL decide o tick aleatório da muda no lugar do bloco                                                                                                                                                                                              |
| todas as outras chaves de crescimento de Mudas | não         | como em Mudas        | como em Mudas                                    | `trees`, `steps`, `blocked`, `growBy`, `stepTicks`, `catchUp`, `catchUpLimit`, `bonemeal`, `bonemealTicks`, `bonemealChecks`, `biomes`, `needsSky`, `needsWater` e `waterRange` funcionam igual aqui                                                               |

Sem `trees`, uma regra só muda o que as suas outras chaves mudam. Uma regra sem nenhuma chave além de `saplings` registra um aviso e não faz nada.

Uma regra nunca lê `stages`, `soil`, `log`, `leaves`, `height`, `structure` ou `structures`: o estágio do próprio bloco, o teste de sobrevivência dele e a própria árvore decidem isso. Uma regra que cite um dos seus blocos `sapling` do RDPL é pulada com um aviso, porque o JSON desse bloco é a regra dele. Um bloco que casa e não aceita farinha de ossos nem recebe ticks aleatórios é pulado com um aviso, já que o RDPL não tem como fazê-lo começar.

As mudas do Dynamic Trees são sempre deixadas para o Dynamic Trees. Uma regra que cite uma delas é pulada, e o log diz isso.

O crescimento por chance e por tick aleatório precisa de randomTickSpeed acima de 0; com 0, nada desse tipo cresce. Uma muda que a geração do mundo ou uma estrutura colocou sob uma regra `time` só começa a partir de um tick aleatório, então com randomTickSpeed 0 ela espera, enquanto uma muda que um jogador plantou cresce.

## Propagação de flores

*criação, saque e comércio*

`<namespace>/flower_spreads/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

Farinha de osso na grama faz crescer grama alta e as flores próprias do bioma. Um arquivo aqui adiciona flores à sua escolha ao redor do bloco, de qualquer mod, quer um jogador ou um distribuidor use a farinha de osso. O crescimento vanilla continua funcionando, então essas flores vêm além dele. Sem arquivo nada muda; um pacote que quer que a escolha seja do jogador põe uma entrada `config:` em `requires`, como descrito em Opções de pacotes.

```json
{
  "on": ["minecraft:grass_block"],
  "flowers": ["minecraft:blue_orchid", {"block": "minecraft:dandelion"}],
  "tag": ["minecraft:small_flowers"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| Chave      | Obrigatória | Valor                                                                                                        | Padrão                                                                     | O que faz                                                                                                                                                                                                   |
| ---------- | ----------- | ------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | não         | lista de strings                                                                                             | nenhum                                                                     | Ids de mod que precisam estar carregados, ou opções `config:`, como em outros lugares.                                                                                                                      |
| `on`       | não         | lista de ids de bloco, com `meta` (1.12.2) ou `properties` (1.20.1 e posteriores) como em um grupo de dureza | `minecraft:grass` (1.12.2), `minecraft:grass_block` (1.20.1 e posteriores) | Blocos sobre os quais a farinha de osso é usada. Serve qualquer bloco que ela consiga fazer crescer, como uma plantação.                                                                                    |
| `flowers`  | não         | lista de ids de bloco, com `meta` ou `properties`                                                            | nenhum                                                                     | Flores a colocar. Um bloco sem `meta` ou `properties` coloca qualquer um dos seus estados.                                                                                                                  |
| `oreDict`  | não         | lista de nomes de minério (somente 1.12.2)                                                                   | nenhum                                                                     | Cada bloco registrado com esses nomes de minério é adicionado às flores.                                                                                                                                    |
| `tag`      | não         | lista de tags de bloco (1.20.1 e posteriores)                                                                | nenhum                                                                     | Cada bloco nessas tags é adicionado às flores.                                                                                                                                                              |
| `everyMod` | não         | bool                                                                                                         | `false`                                                                    | Quando `true`, cada flor de cada mod é adicionada: no 1.12.2 cada bloco de flor, no 1.20.1 e posteriores a tag `minecraft:small_flowers` sem a rosa murcha. `false`: só as flores listadas são adicionadas. |
| `radius`   | não         | int, de 1 a 8                                                                                                | `3`                                                                        | Até onde do bloco, em círculo, as flores podem ir.                                                                                                                                                          |
| `count`    | não         | int, de 1 a 64                                                                                               | `4`                                                                        | Máximo de flores colocadas por uso da farinha de osso.                                                                                                                                                      |

Uma flor só vai no ar, um bloco acima do nível do chão do bloco usado ou um bloco para cima ou para baixo, e só onde essa flor poderia ficar, nunca no bloco diretamente acima do usado. A lista de flores é lida a cada uso, então tags e nomes de minério que outros mods preenchem depois também contam. Os arquivos se acumulam; usa-se o primeiro cujo `on` contém o bloco. Um arquivo precisa de pelo menos um de `flowers`, `oreDict`, `tag` ou `everyMod`. Ao carregar, o log mostra `Loaded N flower spread rule(s)`, e um arquivo sem bloco `on` registrado ou sem fonte de flores registra um erro e é ignorado. No 1.20.1 e posteriores, um arquivo que usa `oreDict` registra um aviso para usar `tag`. São dados do servidor e não precisam de nada no cliente.

## Carregar

*criação, saque e comércio*

`<namespace>/carries/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

Um jogador que se agacha e clica com o botão direito com a mão principal vazia pega um bloco ou mob da lista, e agachado com o botão direito num bloco o coloca de volta na face clicada. Um bloco carregado mantém os dados da sua entidade de bloco e um mob carregado todos os dados da sua entidade. Quem carrega se move à metade da velocidade, uma linha da barra de ação diz o que está sendo carregado, e a carga fica nos dados do jogador depois da morte e ao reconectar.

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "mypack:crate", "properties": { "facing": "north" } }],
  "mobs": ["minecraft:cow", "minecraft:sheep"]
}
```

| Chave                                                                                                   | Obrigatória | Valor                                               | Padrão  | O que faz                                                                                                                                                                                                                                       |
| ------------------------------------------------------------------------------------------------------- | ----------- | --------------------------------------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`                                                                                                | não         | lista de ids de bloco ou objetos de correspondência | nenhum  | Os blocos que podem ser carregados, do vanilla ou de um pack. Cada entrada é escrita como uma entrada `blocks` da Mineração de veios: um id ou um objeto com `block` e `properties`. Um bloco que nada registra é ignorado com uma linha no log |
| `mobs`                                                                                                  | não         | lista de ids de entidade                            | nenhum  | Os mobs que podem ser carregados, por id de entidade, do vanilla ou de um pack. Um id que nada registra é ignorado com uma linha de log                                                                                                         |
| `onDeath`                                                                                               | não         | `keep`, `drop`, `release`                           | `keep`  | O que acontece com um item carregado quando quem carrega morre. `keep`: ele fica nos dados do jogador. `drop`: um bloco cai como item, e um mob é solto. `release`: um bloco é posto no lugar onde a morte aconteceu                            |
| `includeVariants`                                                                                       | não         | booleano                                            | `false` | `true`: os mobs listados neste arquivo também cobrem as variantes de entidade baseadas neles. `false`: só os ids exatos são carregados                                                                                                          |
| `requires`                                                                                              | não         | lista de strings                                    | nenhum  | Ids de mod, namespaces de pack ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                     |
| `advancement`                                                                                           | não         | texto                                               | nenhum  | Uma conquista que o jogador precisa ter para pegar o que este arquivo lista. Sem ela o arquivo vale para todos                                                                                                                                  |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como em uma trava de receita                        | nenhum  | A posição que o jogador precisa para pegar o que este arquivo lista, verificada como para uma trava de receita. Quem não a tem recebe a linha de recusa habitual                                                                                |

Só ids, sem tags. Estruturas de dois blocos, como portas, plantas altas e camas, não podem ser carregadas, nem blocos protegidos ou com dureza abaixo de 0. Os passageiros de um mob são soltos quando ele é pego, a guia não recebe tratamento especial e nada é desenhado em quem carrega. Os dados carregados não passam pelo data fixer ao atualizar o jogo, e uma carga cujo bloco ou mob não é mais encontrado é apagada com uma linha de erro no log. Um mob de pack agachado que tenha interface de armazenamento é pego em vez de abri-la.

## Portas pareadas

*criação, saque e comércio*

`<namespace>/paired_doors/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

Uma porta que fica ao lado de outra, com as dobradiças espelhadas, se move junto com ela. Quando um jogador usa uma, um sinal de redstone a muda, ou um mob a abre ou fecha, a outra abre ou fecha do mesmo jeito, então uma porta dupla se comporta como uma porta só. Sem arquivo nada muda; um pack que quer que o pareamento seja escolha do jogador coloca uma entrada `config:` em `requires`, como descrito em Opções de pacotes.

```json
{
  "requires": [],
  "blocks": ["minecraft:oak_door", {"block": "mypack:gate_door"}],
  "tag": ["minecraft:wooden_doors"],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| Chave            | Obrigatória | Valor                                        | Padrão  | O que faz                                                                                                                                                                                                                                                             |
| ---------------- | ----------- | -------------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | não         | lista de strings                             | nenhum  | Ids de mod, namespaces de pacote ou opções `config:` que precisam estar presentes, como nos demais.                                                                                                                                                                   |
| `blocks`         | não         | lista de ids de bloco ou objetos com `block` | nenhum  | As portas que esta regra cobre. Escreva só ids: o estado do bloco de uma porta guarda a direção, a dobradiça e o estado aberto, não o tipo, então não separa uma porta. Uma regra precisa de `blocks`, `tag` ou `all`, senão registra uma linha de erro e é ignorada. |
| `tag`            | não         | lista de ids de tag de bloco                 | nenhum  | As tags de bloco cujas portas esta regra cobre. Uma tag que não é um id de tag válido registra uma linha de erro e fica de fora.                                                                                                                                      |
| `all`            | não         | booleano                                     | `false` | Se `true`, conta cada porta de qualquer mod, sem lista. `false`: só contam as portas listadas.                                                                                                                                                                        |
| `unlessSneaking` | não         | booleano                                     | `true`  | Se `true`, um jogador agachado move só a porta que usou. `false`: agachar não faz diferença.                                                                                                                                                                          |
| `mobs`           | não         | booleano                                     | `false` | Se `true`, uma porta alterada por um mob, por um comando ou por código de outro mod também move a sua par. `false`: o comportamento atual, então essa porta se move sozinha.                                                                                          |

Duas portas se pareiam quando a par fica logo ao lado da porta, tem a dobradiça espelhada e a mesma direção, é coberta pela mesma regra, estava no mesmo estado aberto da porta antes da mudança, e pode ser aberta à mão do mesmo jeito. Uma porta que não pode ser aberta à mão, como a porta de ferro, se pareia só com outra desse tipo e segue redstone e mobs, mas um clique com a mão nunca move uma delas. Um sinal de redstone em qualquer uma das duas move as duas, e uma par que o redstone mantém energizada nunca é fechada pelo par. Tudo que não é clique de jogador nem redstone conta como mudança de mob, e a par só a segue se `mobs` for verdadeiro. Um clique move a par só se o jogador pode usar as duas portas pelas regras de claim, e uma mudança de redstone ou de mob só se as duas portas têm o mesmo dono de claim. Jogadores falsos nunca movem um par, e alçapões e portões de cerca não entram. Um carregamento registra `Loaded N paired door rule(s)`, e um arquivo que não nomeia nenhum bloco registrado nem uma tag válida registra uma linha de erro e é ignorado.

## Conversões de pistão

*criação, saque e comércio*

`<namespace>/piston_conversions/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

Transforma um bloco em outro quando um pistão o empurra: o bloco anda um passo e pousa como o novo bloco. Uma entrada também pode transformar um item largado em outro quando um bloco empurrado se move para o espaço dele. Um arquivo tem um objeto ou uma lista de objetos, cada um com `block` ou `item`.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]", "maxPerPush": 1 },
  { "item": "minecraft:sugar_cane", "becomes": { "item": "minecraft:paper" }, "requires": ["mypack"] }
]
```

| Chave                                     | Valor                                             | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                             |
| ----------------------------------------- | ------------------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id de bloco, ou objeto com `block` e `properties` | nenhum | O bloco que um empurrão converte. Um id cobre todos os estados desse bloco; um objeto com `properties` cobre só os estados com esses valores. Um bloco desconhecido registra uma linha no log e a entrada é ignorada. Um id `namespace:name:meta` da 1.12.2 registra um aviso e cobre todos os estados do bloco. Dê `block` ou `item`, nunca os dois. |
| `item`                                    | id de item                                        | nenhum | O item largado que um empurrão converte, como `namespace:name`, seguido de NBT entre chaves se precisar.                                                                                                                                                                                                                                              |
| `becomes`                                 | id de bloco ou objeto                             | nenhum | Obrigatório. Para um `block`, em que ele cai, com `[property=value,...]` se precisar; as propriedades não citadas mantêm os padrões do bloco. Para um `item`, um objeto com as chaves `item` e `count` de [Conversões de explosão](#conversões-de-explosão).                                                                                          |
| `minHarvestLevel`                         | número                                            | nenhum | Só entradas de `block`. O bloco empurrado precisa exigir pelo menos este nível de colheita.                                                                                                                                                                                                                                                           |
| `maxPerPush`                              | número                                            | `0`    | O máximo de conversões que esta entrada faz em um empurrão. `0` é sem limite.                                                                                                                                                                                                                                                                         |
| `when`                                    | objeto                                            | nenhum | As chaves do [When](08-game-modes.md#quando) de um cartão, verificadas onde o bloco empurrado pousa.                                                                                                                                                                                                                                                  |
| `script`, `scriptFile`, `args`, `include` | como de costume                                   | nenhum | [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). Um valor verdadeiro converte; `false` ou uma falha deixa as coisas como estão, e uma falha registra uma linha no log.                                                                                                                                                 |
| `requires`                                | lista de strings                                  | nenhum | Ids de mod, namespaces de pacote ou opções `config:` que precisam estar presentes, como nos demais.                                                                                                                                                                                                                                                   |

Entradas de `item` e entradas com `maxPerPush`, `when` ou um script rodam só no servidor, então um cliente vê o bloco antigo se mover e o novo quando pousa.

Só um empurrão converte: um pistão pegajoso que puxa um bloco de volta deixa ele como está. Uma regra com `properties` vence uma regra do bloco inteiro, e quando duas entradas nomeiam o mesmo bloco ou estado, vale a que for lida por último. Quando duas entradas nomeiam o mesmo item, vale a primeira que for lida. Blocos que o pistão quebra em vez de mover, como flores, não são convertidos, e um item largado só se converte por uma entrada `item`. O bloco mostra o novo visual enquanto se move, e um mundo salvo no meio de um empurrão guarda o bloco novo. Em um servidor cujos jogadores não têm o pack, eles veem o bloco antigo se mover e o novo quando ele cai. Cada recarregamento começa sem regras, então tirar um arquivo interrompe a conversão. Um carregamento registra `Loaded N piston conversion(s)`, onde N conta cada bloco inteiro e cada estado de bloco isolado que as regras cobrem.

## Conversões de itens no mundo

*criação, saque e comércio*

`<namespace>/item_in_fluid/*.json`, `<namespace>/burn_conversions/*.json`

O caminho do arquivo o nomeia no log e nada mais o lê, então vários arquivos se acumulam.

Um item largado vira outro item, depois de ficar um tempo em um fluido ou no momento em que pega fogo. Cada arquivo tem uma conversão.

Um arquivo `item_in_fluid`:

```json
{ "item": "minecraft:sand", "fluid": "water", "becomes": { "item": "minecraft:clay_ball", "count": 2 }, "ticks": 40 }
```

Um arquivo `item_in_fluid` com várias entradas:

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

Um arquivo `burn_conversions`:

```json
{ "item": "minecraft:oak_log", "becomes": { "item": "minecraft:charcoal" }, "ticks": 40, "requires": ["mypack"] }
```

| Chave                                     | Tipo            | Padrão     | O que faz                                                                                                                                                                                                                                                                       |
| ----------------------------------------- | --------------- | ---------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | id de item      | nenhum     | O item largado que se converte, como `namespace:name`, seguido de NBT entre chaves se precisar. Um item desconhecido registra uma linha no log com o arquivo e o id, e o arquivo é ignorado. Obrigatório, a menos que `inputs` seja informado.                                  |
| `inputs`                                  | lista           | nenhum     | Só `item_in_fluid`, no lugar de `item`. Objetos com `item`, `count` (`1`) e `consume` (`true`: os itens são consumidos; `false`: só precisam estar ali). Todos devem estar no mesmo espaço de bloco.                                                                            |
| `fluid`                                   | nome de fluido  | nenhum     | Só `item_in_fluid`, obrigatório. O fluido em que o item precisa estar: `water`, `lava`, o nome de fluido de outro mod ou o id do bloco dele. Fluido parado e fluido corrente contam igual. Um nome que não casa com nenhum fluido colocável ignora o arquivo.                   |
| `fluidConsume`                            | booleano        | `false`    | Só `item_in_fluid`. `true`: o bloco de fluido é removido pela conversão.                                                                                                                                                                                                        |
| `ticks`                                   | número          | `20` / `0` | Em `item_in_fluid`, quantos ticks do jogo (20 por segundo) o item precisa ficar no fluido; sair do fluido recomeça a contagem. Em `burn_conversions`, por quanto tempo o item precisa levar dano de fogo antes de converter, `0` de imediato; ele não sofre dano enquanto isso. |
| `becomes`                                 | objeto          | nenhum     | Obrigatório. Em que o item se transforma, com as chaves abaixo.                                                                                                                                                                                                                 |
| `when`                                    | objeto          | nenhum     | As chaves do [When](08-game-modes.md#quando) de um cartão, verificadas onde o item está.                                                                                                                                                                                        |
| `script`, `scriptFile`, `args`, `include` | como de costume | nenhum     | [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). O script vê o item largado como `entity`. Um valor verdadeiro converte; `false` ou uma falha o deixa como está, e uma falha registra uma linha no log.                                          |
| `requires`                                | lista           | nenhum     | Ids de mod, namespaces de pacote ou opções `config:` que precisam estar presentes, como nos demais.                                                                                                                                                                             |

| Chave de `becomes` | Tipo        | Padrão | O que faz                                                                                                                  |
| ------------------ | ----------- | ------ | -------------------------------------------------------------------------------------------------------------------------- |
| `item`             | id de item  | nenhum | O resultado, como `namespace:name`, com NBT depois se precisar, como `mod:sword{Tier:2}`. Opcional com `block` ou `fluid`. |
| `count`            | número      | `1`    | Quantos resultados cada item de entrada, ou cada conjunto de `inputs`, dá.                                                 |
| `block`            | id de bloco | nenhum | Só `item_in_fluid`. O bloco que ocupa o lugar do fluido. Não junto com `fluid`.                                            |
| `fluid`            | fluido      | nenhum | Só `item_in_fluid`. O fluido que ocupa o lugar do fluido original. Não junto com `block`.                                  |

Com `block`, `fluid` ou `fluidConsume`, uma conversão acontece por vez e consome um de cada entrada, ou `count` de cada uma em `inputs`.

Cada item de uma pilha largada se converte: 16 areias com `count` 2 dão 32 bolas de argila. O resultado ocupa o lugar do item largado, e o que não cabe em uma pilha cai ao lado em mais pilhas. Quando dois arquivos convertem o mesmo item (no mesmo fluido), vale o primeiro lido.

Uma conversão por queimadura acontece em qualquer dano de fogo: lava, um bloco de fogo, um fluido em chamas, ou um item que já está pegando fogo. O resultado não queima. Ele fica na lava ou no fogo sem dano até ser pego ou desaparecer, e continua sem dano ao fogo mesmo depois de salvar e recarregar. Um item que o fogo não machuca (um resistente ao fogo, como equipamento de netherita) nunca sofre conversão por queimadura, já que nem a lava nem um bloco de fogo o danificam.

A lava destrói um item em poucos ticks, então um arquivo `item_in_fluid` para `lava` precisa de `ticks` 1, de uma entrada resistente ao fogo, ou de uma conversão por queimadura.

O tempo que um item passou em um fluido é salvo com ele. As duas pastas são lidas de novo a cada recarregamento. Um carregamento registra `Loaded N item in fluid conversion(s)` e `Loaded N burn conversion(s)` para cada pasta que tiver alguma.

## Comportamentos de dispensador

*criação, saque e comércio*

`<namespace>/dispenser_behaviors/*.json`

O caminho do arquivo o nomeia no log e nada mais o lê, então vários arquivos se acumulam.

Decide o que um dispensador faz com um item. Um arquivo tem um objeto ou uma lista de objetos.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:oak_sapling" },
  { "item": ["mypack:dust", "#forge:dusts/redstone"], "action": "none", "requires": ["mypack"] },
  { "food": true, "when": { "dimensionIs": "overworld" }, "scriptFile": "scripts/feed.js" }
]
```

| Chave                                     | Tipo            | Padrão                  | O que faz                                                                                                                                                                                                                                                                                                                                           |
| ----------------------------------------- | --------------- | ----------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | texto ou lista  | nenhum                  | Os itens que o dispensador trata. Cada um é `namespace:name`, seguido de NBT entre chaves se precisar, ou `#` e uma tag de item. `*` não é aceito. Um item desconhecido registra uma linha no log.                                                                                                                                                  |
| `food`                                    | booleano        | `false`                 | `true`: só itens de comida casam, e sem `item` todo item de comida casa.                                                                                                                                                                                                                                                                            |
| `action`                                  | texto           | nenhum                  | Uma das ações abaixo. Uma desconhecida registra uma linha com o nome do arquivo e pula a entrada. Pode ser omitida quando há um script.                                                                                                                                                                                                             |
| `when`                                    | objeto          | nenhum                  | As chaves do [When](08-game-modes.md#quando) de um cartão, verificadas no dispensador. Quando ele falha, a próxima regra do item é tentada e depois o comportamento que o item tinha antes.                                                                                                                                                         |
| `script`, `scriptFile`, `args`, `include` | como de costume | nenhum                  | [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). O script vê `world`, `pos`, `facing` (um nome), `stack` e `rdpl`. Um valor verdadeiro significa que ele tratou o item e deve diminuir a pilha por conta própria. `false` ou `null` executa `action`. Um script que falha não muda nada e registra uma linha no log. |
| `block`                                   | id de bloco     | o bloco do próprio item | Só `place`. O bloco colocado na frente do dispensador, como `namespace:name`, com `[property=value,...]` se precisar. Um bloco desconhecido pula a entrada.                                                                                                                                                                                         |
| `entity`                                  | id de entidade  | nenhum                  | Só `shoot`, obrigatório. A entidade criada na frente do dispensador. Um id desconhecido, ou nenhum, pula a entrada.                                                                                                                                                                                                                                 |
| `speed`                                   | número          | `1.1`                   | Só `shoot`. Quão rápido a entidade sai do dispensador.                                                                                                                                                                                                                                                                                              |
| `inaccuracy`                              | número          | `6.0`                   | Só `shoot`. Quanto o tiro pode se desviar de reto à frente. `0` voa reto.                                                                                                                                                                                                                                                                           |
| `requires`                                | lista           | nenhum                  | Ids de mod, namespaces de pacote ou opções `config:` que precisam estar presentes, como nos demais.                                                                                                                                                                                                                                                 |

| Ação    | O que o dispensador faz                                                                                                                                          |
| ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Cospe um item, como o vanilla faz para um item sem comportamento próprio.                                                                                        |
| `place` | Coloca o bloco na frente dele se aquele lugar puder ser substituído, como o ar, e usa um item. Caso contrário, larga o item.                                     |
| `shoot` | Cria a entidade na frente dele, seguindo a direção para onde o dispensador está virado, e usa um item.                                                           |
| `fluid` | Coloca o fluido que o item carrega na frente dele, como um balde cheio, e deixa o recipiente vazio no slot. Sem fluido, ou sem lugar substituível, larga o item. |
| `none`  | Não faz nada e mantém a pilha. O dispensador toca o seu som de clique falho.                                                                                     |

A entrada substitui qualquer comportamento que o item tinha, inclusive o do próprio item do pacote. Quando duas entradas casam com a mesma pilha, a que for lida por último é testada primeiro. Uma regra cujo script devolve `false` ou `null` e não tem `action` passa para a próxima regra, e depois para o comportamento que o item tinha antes. As regras carregam quando o servidor inicia, e cada carregamento devolve primeiro os comportamentos do jogo, então tirar um arquivo os restaura. Um carregamento registra `Loaded N dispenser behavior(s)`.

## Conversões de explosão

*criação, saque e comércio*

`<namespace>/explosion_conversions/*.json`

O caminho do arquivo o nomeia no log e nada mais o lê, então vários arquivos se acumulam.

Transforma um bloco ou um item largado em outro quando uma explosão o atinge. Um arquivo guarda um objeto ou uma lista de objetos, cada um com `block` ou `item`.

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]" },
  { "item": "minecraft:raw_iron", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| Chave                                     | Tipo                                              | Padrão | O que faz                                                                                                                                                                                                                                                      |
| ----------------------------------------- | ------------------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id de bloco, ou objeto com `block` e `properties` | nenhum | Um bloco que a explosão quebraria. Um id cobre todos os estados desse bloco; um objeto com `properties` cobre só os estados com esses valores. Um bloco desconhecido registra uma linha no log e a entrada é ignorada. Dê `block` ou `item`, nunca os dois.    |
| `item`                                    | id de item                                        | nenhum | Um item largado que a explosão atinge, como `namespace:name`, seguido de NBT entre chaves se precisar. Um item desconhecido registra uma linha no log e a entrada é ignorada.                                                                                  |
| `becomes`                                 | id ou objeto de bloco                             | nenhum | Obrigatório. Para um `block`, o bloco que fica no lugar, como `namespace:name`, com `[property=value,...]` se precisar. Para um `item`, um objeto com as chaves abaixo.                                                                                        |
| `chance`                                  | número                                            | `1.0`  | De 0 a 1. A chance de cada bloco apanhado ou pilha largada converter.                                                                                                                                                                                          |
| `when`                                    | objeto                                            | nenhum | As chaves do [When](08-game-modes.md#quando) de um cartão, verificadas no bloco ou item.                                                                                                                                                                       |
| `script`, `scriptFile`, `args`, `include` | como de costume                                   | nenhum | [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). Um valor verdadeiro converte; `false` ou uma falha deixa as coisas como estão, e uma falha registra uma linha no log. O script de uma entrada de item vê o item como `entity`. |
| `requires`                                | lista                                             | nenhum | Ids de mod, namespaces de pacote ou opções `config:` que precisam estar presentes, como nos demais.                                                                                                                                                            |

| Chave de `becomes` | Tipo       | Padrão | O que faz                                                                    |
| ------------------ | ---------- | ------ | ---------------------------------------------------------------------------- |
| `item`             | id de item | nenhum | O resultado, como `namespace:name`, seguido de NBT entre chaves se precisar. |
| `count`            | número     | `1`    | Quantos resultados cada item de entrada dá.                                  |

Um bloco convertido não é quebrado e não larga nada: vira o novo bloco onde estava. Uma regra com `properties` vence uma regra do bloco inteiro, e quando duas entradas nomeiam o mesmo bloco ou estado, vale a que for lida por último. Um item convertido ocupa o lugar do item largado e a explosão não o machuca. Todo item de uma pilha se converte, e o que não cabe em uma pilha cai ao lado em mais pilhas. Quando duas entradas nomeiam o mesmo item, vale a primeira lida. Só explosões no servidor convertem. Cada recarregamento começa sem regras, então tirar um arquivo interrompe a conversão. Um carregamento registra `Loaded N explosion conversion(s)`.

## Injeções de saque

*criação, saque e comércio*

`data/<namespace>/loot_injections/*.json`

Um arquivo aqui adiciona pools a uma tabela de saque que já existe, do vanilla ou de um mod, sem substituí-la como faz um arquivo em `loot_tables/`. Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam. Um pool injetado é adicionado depois que as remoções de [Remoções de saque](#remoções-de-saque) rodam, então uma remoção nunca o tira.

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

| Chave        | Obrigatória                             | Valor                             | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                             |
| ------------ | --------------------------------------- | --------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não                                     | lista de strings                  | nenhum | Ids de mod, namespaces de pacote ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                                                                                                                         |
| `target`     | sim, a menos que `targetType` seja dado | string ou lista de strings        | nenhum | As tabelas em que o arquivo adiciona. Cada palavra é um id de tabela (um nome simples recebe `minecraft:`), `@namespace` para toda tabela desse namespace, ou `/regex/`, que precisa casar com o `namespace:path` inteiro                                                                                                                                             |
| `targetType` | sim, a menos que `target` seja dado     | string                            | nenhum | Restringe as tabelas por tipo: `chest` (`chests/`), `block` (`blocks/`), `entity` (`entities/`), `fishing` (`gameplay/fishing`), `gift` (`gameplay/hero_of_the_village/` e `gameplay/cat_morning_gift`), `barter` (`gameplay/piglin_bartering`) ou `archaeology` (`archaeology/`). Com `target` também, os dois precisam casar. Qualquer outro valor ignora o arquivo |
| `pools`      | sim                                     | lista de objetos de pool de saque | nenhum | Pools de tabela de saque comuns, escritos como num arquivo de `data/<namespace>/loot_tables/`. Cada um é adicionado a toda tabela que o arquivo tem como alvo. Dê a cada pool injetado o seu próprio `name`, já que um pool cujo nome já está na tabela é registrado no log e ignorado                                                                                |
| `where`      | não                                     | objeto                            | nenhum | `dimensions`, `environments`, `seasons`, `biomes` e `structures`. Vira uma condição em cada pool do arquivo, então o pool só sorteia nesse lugar. Sem ele, vale em todo lugar                                                                                                                                                                                         |

Qualquer tabela de saque também pode usar a condição de script e a função de script do próprio RDPL, em um pool injetado ou em qualquer outro lugar.

A condição `rdpl:script` recebe as chaves de um [When](08-game-modes.md#quando) de cartão e as chaves de script, escritas direto na condição. O jogador é quem matou; senão, o mob saqueado é avaliado; senão, a posição. Um erro conta como falso.

```json
{ "condition": "rdpl:script", "tag": "guard", "scriptFile": "scripts/rare_drop.js" }
```

A condição `rdpl:standing` recebe `advancement`, `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast` e `dietCount`, avaliadas como nos [bloqueios de itens](#bloqueios-de-itens). O jogador é quem matou; senão, o jogador para quem a tabela é sorteada, como quem abre um baú. Sem jogador, falha.

A condição `rdpl:where` recebe `dimensions`, `environments`, `seasons`, `biomes` e `structures` e vale quando a posição do drop está dentro de todas as chaves dadas. Sem posição, uma chave que precisa dela falha, e `dimensions` e `seasons` são avaliadas mesmo assim.

A função `rdpl:script` roda um script na pilha largada. Ele vê `item`, `entity` (o mob saqueado), `player` (quem matou), `pos` e `rdpl`. Uma pilha de item que ele devolve substitui o drop; `false`, `null` ou uma falha o mantém. Precisa de `script` ou `scriptFile`.

```json
{ "function": "rdpl:script", "scriptFile": "scripts/polish.js", "args": { "value": 5 } }
```

Ambos aceitam [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

- Defina `lootInjections` na categoria de config `data` como `false` para desligar a pasta. Tabelas de saque são dados do servidor, então só o servidor basta.
- As chaves `target` e `targetType` funcionam do mesmo jeito em [Remoções de saque](#remoções-de-saque).
- [Funções e condições de saque que o RDPL adiciona](#funções-e-condições-de-saque-que-o-rdpl-adiciona) podem ser usadas em um pool injetado.

## Remoções de saque

*criação, saque e comércio*

`data/<namespace>/loot_removals/*.json`

Um arquivo aqui edita uma tabela de saque que já existe, seja do vanilla ou de um mod: tira entradas, muda o peso, a qualidade ou o item delas, ajusta um pool, ou esvazia a tabela, sem substituí-la como faz um arquivo em `data/<namespace>/loot_tables/`. Um arquivo pode nomear várias tabelas com `target` e `targetType` (as mesmas chaves de [Injeções de saque](#injeções-de-saque)), e vários arquivos para a mesma tabela se aplicam todos.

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

| Chave        | Tipo                                                     | Significado                                                                                                                                                                                                                                |
| ------------ | -------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | lista de textos                                          | IDs de mod, namespaces de pacote ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                              |
| `target`     | texto ou lista de textos                                 | As tabelas que o arquivo edita: um id de tabela (um nome simples recebe `minecraft:`), `@namespace` para toda tabela desse namespace, ou `/regex/` casando com o `namespace:path` inteiro. Necessário, a menos que `targetType` seja dado. |
| `targetType` | texto                                                    | `chest`, `block`, `entity`, `fishing`, `gift`, `barter` ou `archaeology`: só tabelas desse tipo. Com `target` também, os dois precisam casar. Outro valor ignora o arquivo.                                                                |
| `clear`      | booleano, padrão `false`                                 | `true` remove todos os pools. A tabela fica vazia, e todas as outras chaves são ignoradas. `false`: os pools são mantidos como escritos.                                                                                                   |
| `entries`    | array de `{pool, entry}` ou `{pool, item ou entry, set}` | `{pool, entry}` remove a entrada chamada `entry` do pool chamado `pool`. Um objeto com `set` edita entradas, veja abaixo.                                                                                                                  |
| `items`      | array de ids de item ou objetos de item                  | Remove toda entrada desse item, em todos os pools, também dentro de `alternatives`, `group` e `sequence`. Um objeto testa o item com mais precisão, veja abaixo.                                                                           |
| `pools`      | array de objetos                                         | Muda um pool no lugar, veja abaixo.                                                                                                                                                                                                        |
| `replace`    | objeto, id de item para id de item                       | Toda entrada de item de primeiro nível do primeiro item, em todos os pools, passa a dar o segundo. Peso, qualidade, funções e condições permanecem.                                                                                        |

Um objeto de `items` aceita estas chaves, e uma entrada que não testa nenhuma delas é ignorada:

| Chave                  | Valor                             | O que testa                                                                                                                                                                |
| ---------------------- | --------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`                   | id de item                        | O item é este                                                                                                                                                              |
| `enchanted`, `damaged` | booleano                          | A pilha está, ou não está, encantada ou danificada                                                                                                                         |
| `nbt` ou `component`   | objeto ou texto NBT               | A pilha carrega estas tags, como casamento parcial de NBT. `component` é um alias de `nbt`: as duas chaves significam o mesmo nesta versão, e dar as duas ignora a entrada |
| `allOf`, `anyOf`       | lista não vazia de formas de item | Todas, ou pelo menos uma, das formas casa. Uma forma é um id de item ou um objeto com estas chaves                                                                         |
| `not`                  | uma forma de item                 | A forma não casa                                                                                                                                                           |

Um objeto `entries` com `set` edita as entradas que encontra e não remove nada. Ele precisa de exatamente um entre `item` (toda entrada desse item) ou `entry` (a entrada com esse nome), e `pool` é opcional; omitido, vale todo pool:

| Chave (dentro de `set`) | Valor                              | O que faz                                                                                                                     |
| ----------------------- | ---------------------------------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `weight`                | número inteiro, 0 a 1000000        | O peso da entrada                                                                                                             |
| `quality`               | número inteiro, -1000000 a 1000000 | A qualidade da entrada                                                                                                        |
| `count`                 | número ou `{min, max}`             | Uma função `set_count` adicionada depois das funções da própria entrada. Uma entrada que não é de item a ignora, com um aviso |

Um objeto `pools` precisa de `pool` e de pelo menos uma das outras chaves:

| Chave        | Valor                       | O que faz                                                                                    |
| ------------ | --------------------------- | -------------------------------------------------------------------------------------------- |
| `pool`       | nome do pool                | O pool a mudar, achado do jeito que `entries` o acha                                         |
| `rolls`      | número ou `{min, max}`      | Substitui as rolagens do pool                                                                |
| `bonusRolls` | número ou `{min, max}`      | Substitui as rolagens bônus do pool                                                          |
| `conditions` | lista de condições de saque | Substitui toda condição do pool, então `[]` o deixa sem nenhuma                              |
| `functions`  | lista de funções de saque   | Acrescentada às funções próprias do pool, depois das funções de toda entrada de item do pool |

- `pool` casa primeiro com o nome de um pool. Quando nenhum pool tem esse nome, `main` é o primeiro pool e `pool<N>` o pool no índice N, contando a partir de 0.
- Entradas não têm nomes, então `entry` casa com o que a entrada dá: um id de item, um id de tag ou um id de tabela de saque. Um pacote que nomeia uma entrada por um `entryName` próprio deve usar o id do item.
- Um `items` simples ignora as funções de uma entrada, então remove a entrada qualquer que seja a quantidade, o dano ou o NBT que ela daria. Um objeto de `items` que testa `enchanted`, `damaged` ou `nbt` só pode ser julgado na pilha que uma tabela rola, então remove as pilhas que casam do que a tabela dá, em vez de remover a entrada. Uma entrada `tag` que daria o item continua, então nomeie a tag em `entry`.
- `replace` mantém as funções de cada entrada.
- Em um arquivo a ordem é: remoções de `entries`, `items`, `replace`, `entries` com `set`, e então `pools`.
- Uma entrada `alternatives`, `group` ou `sequence` que fique sem filhos também é removida.
- As remoções rodam antes de `loot_injections`, então um pool injetado nunca é removido. Um mod que adiciona à tabela depois do RDPL mantém o que adicionou.
- Um pool, entrada ou item que não casa com nada vira um aviso no `rdpl.log`, para que o pacote continue funcionando quando um mod é retirado.
- Definir `lootRemovals` como `false` na configuração as desliga. Tabelas de saque são dados do servidor, então o servidor sozinho basta.
- Uma tabela não pode tirar o que um mob larga do equipamento dele (o arco ou a espada de um esqueleto); [Drops de mobs](#drops-de-mobs) tira por item, seja qual for a origem.

## Funções e condições de saque que o RDPL adiciona

*criação, saque e comércio*

Além das funções e condições de saque do próprio vanilla, o RDPL oferece mais duas, que podem ser usadas em uma tabela de `data/<namespace>/loot_tables/` ou em um pool de um arquivo de `loot_injections/` ou `loot_removals/`.

```json
{
  "pools": [
    {
      "name": "mypack_bow_only",
      "rolls": 1,
      "conditions": [
        { "condition": "minecraft:entity_properties", "entity": "this", "predicate": { "slots": { "weapon.mainhand": { "items": ["minecraft:bow"] } } } }
      ],
      "entries": [
        { "type": "minecraft:item", "name": "mypack:turnip",
          "functions": [ { "function": "minecraft:toggle_tooltips", "toggles": { "minecraft:enchantments": false } } ] }
      ]
    }
  ]
}
```

| Nome                        | Chave                                         | Valor                              | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| --------------------------- | --------------------------------------------- | ---------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minecraft:toggle_tooltips` | `toggles`                                     | objeto de id de dica para booleano | Uma função de saque. `true` mostra aquela parte da dica do item, `false` a esconde, mudando as `HideFlags` do item. Os ids são `minecraft:enchantments`, `minecraft:attribute_modifiers`, `minecraft:unbreakable`, `minecraft:can_destroy`, `minecraft:can_place_on`, `minecraft:stored_enchantments`, `minecraft:dyed_color`, `minecraft:potion_contents` e `minecraft:jukebox_playable`, que dividem uma só flag. Outro id é ignorado, com um aviso |
| `slots`                     | objeto de nome de slot para predicado de item | objeto                             | Um membro do `predicate` de uma condição `entity_properties`. Vale quando, para cada nome de slot dado, pelo menos um slot desse nome tem um item que casa com o predicado. Um nome de slot desconhecido ou sem suporte faz a tabela falhar ao ser lida                                                                                                                                                                                               |

## Alimentos de reprodução

*criaturas e perigos*

`<namespace>/breeding/*.json`

O nome do arquivo é você quem escolhe, só a pasta é lida, e vários arquivos se somam.

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye"], "temptSpeed": 1.2 }
  ]
}
```

| Chave        | Obrigatória | Valor                | Padrão | O que faz                                                                 |
| ------------ | ----------- | -------------------- | ------ | ------------------------------------------------------------------------- |
| `entity`     | sim         | id de entidade       | nenhum | O animal, pelo id exato. Subclasses não entram na correspondência         |
| `items`      | sim         | lista de ids de item | nenhum | Os alimentos                                                              |
| `temptSpeed` | não         | número               | `1.0`  | A velocidade com que o animal segue um jogador que segura um desses itens |

Eles são somados ao que o animal já aceita. Alimentam o animal do mesmo jeito que o alimento próprio dele: o clique direito deixa um adulto apaixonado e acelera um filhote. Cavalos, burros, mulas e lhamas precisam estar domados e adultos, como com uma cenoura dourada, e o alimento não cura nem faz crescer um potro. Um animal que já segue o próprio alimento também segue um jogador que segure esses itens, na `temptSpeed`; os outros não passam a seguir. Um animal de mod funciona pelo id dele, a menos que a própria classe decida o alimento sozinha.

## Drops de mobs

*criação, saque e comércio*

`<namespace>/mob_drops/*.json`

Um arquivo aqui muda o que os mobs nomeados largam quando morrem: tira itens dos drops, venham de onde vierem (a tabela de saque ou o equipamento vestido e na mão), e acrescenta pilhas, opcionalmente conforme o que o assassino segura ou o dano que matou o mob. Funciona em qualquer mob, do vanilla ou de outro mod, o que o `dropChance` de uma variante de entidade não consegue. Vários arquivos se somam. Primeiro rodam todas as remoções, depois cada acréscimo na ordem dos arquivos, então uma checagem `unlessDropped` enxerga os acréscimos anteriores.

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:wither_skeleton_skull", "killerHolds": ["mypack:blade"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:wither_skeleton_skull"] },
    { "item": "mypack:fragment", "count": { "min": 1, "max": 2 }, "chance": 0.5, "unlessDropped": ["minecraft:wither_skeleton_skull"] }
  ]
}
```

Um arquivo pode trocar um drop por outro, e um acréscimo pode depender de um drop que já está lá, dar experiência ou pedir a Sorte do assassino:

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow": "mypack:flint_arrow" },
  "adds": [
    { "item": "mypack:marrow", "ifDropped": ["mypack:old_bone"], "luckAtLeast": 1 },
    { "experience": "3-6", "playerOnly": true, "luckAtMost": 0 }
  ]
}
```

Um arquivo de mob pode julgar o mob com um script `when`, e uma adição pode rodar um script próprio com um argumento:

```json
{
  "entities": ["minecraft:zombie"],
  "when": { "dimensions": ["overworld"], "scriptFile": "scripts/night_only.js" },
  "adds": [
    { "item": "mypack:coin", "count": 1, "scriptFile": "scripts/coin.js", "args": { "value": 5 }, "include": ["scripts/common.js"] }
  ]
}
```

| Chave                                                                                                          | Obrigatória                     | Valor                                            | Padrão   | O que faz                                                                                                                                                                                                                                                                 |
| -------------------------------------------------------------------------------------------------------------- | ------------------------------- | ------------------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                                                                                                     | sim                             | lista de ids de entidade ou categorias           |          | Os mobs a que o arquivo se aplica, pelo id de registro ou pela categoria (`#monster`, `#creature`, `#ambient`, `#water_creature`)                                                                                                                                         |
| `strip`                                                                                                        | não                             | lista de ids de item ou `#tag`                   | nenhum   | Removidos dos drops desses mobs                                                                                                                                                                                                                                           |
| `stripTagged`                                                                                                  | não                             | booleano                                         | `false`  | `true`: uma pilha com NBT além do dano (encantada, com nome) é removida dos drops, como faz `strip`. `false`: ela é mantida                                                                                                                                               |
| `except`                                                                                                       | não                             | lista de nomes, tipos, times ou tags de entidade | nenhum   | Mobs que o arquivo deixa de fora mesmo que `entities` os cite, nas mesmas formas                                                                                                                                                                                          |
| `requires`                                                                                                     | não                             | lista de textos                                  | nenhum   | IDs de mods, namespaces de pacotes ou opções `config:` que precisam estar presentes, como em qualquer definição                                                                                                                                                           |
| `includeVariants`                                                                                              | não                             | booleano                                         | `false`  | `true`: uma variante de entidade também conta como a entidade em que se baseia, então uma variante de `minecraft:zombie` pega a regra listada para o zumbi. `false`: só o id exato conta                                                                                  |
| `replace`                                                                                                      | não                             | objeto, id de item para id de item               | nenhum   | Cada drop do primeiro item vira o segundo item, mantendo a quantidade mas não o NBT da pilha antiga. Roda depois de `strip` e antes de `adds`. Um arquivo só com `replace` é válido                                                                                       |
| `when`                                                                                                         | não                             | objeto                                           | nenhum   | Julga o mob onde ele está: as chaves de mundo como em `where`, mais `script`, que enxerga o mob como `entity`. Chaves que precisam de um jogador, como `advancement` ou uma posição, não são verificadas para um mob. Um mob que não passa é pulado pelo arquivo          |
| `ranks`                                                                                                        | não                             | lista de nomes de patente                        | qualquer | O arquivo se aplica só a um mob de uma destas [patentes](05-creatures-and-hazards.md#níveis-de-mobs). Ausente significa todo mob, com ou sem patente                                                                                                                      |
| `where`                                                                                                        | não                             | objeto                                           | nenhum   | `dimensions`, `environments`, `seasons`, `biomes` e `structures`, verificados no mob. Ausente significa em todo lugar. Também permitido em uma entrada de `adds`                                                                                                          |
| `adds`                                                                                                         | não                             | lista de objetos                                 | nenhum   | Pilhas acrescentadas aos drops                                                                                                                                                                                                                                            |
| `adds[].item`                                                                                                  | sim, a não ser que `experience` | id de item                                       |          | O que é acrescentado                                                                                                                                                                                                                                                      |
| `adds[].count`                                                                                                 | não                             | int, ou `{min, max}`                             | `1`      | Tamanho da pilha                                                                                                                                                                                                                                                          |
| `adds[].chance`                                                                                                | não                             | número de 0 a 1                                  | `1.0`    | Sorteado uma vez por abate                                                                                                                                                                                                                                                |
| `adds[].killerHolds`                                                                                           | não                             | lista de ids de item ou `#tag`                   | nenhum   | A mão principal do assassino segura um destes                                                                                                                                                                                                                             |
| `adds[].damageTypes`                                                                                           | não                             | lista de ids de tipo de dano                     | nenhum   | O dano fatal é um destes. Um nome sem namespace significa `minecraft:`, então `fireworks` é dano de fogos de artifício, e tipos de dano de mods também valem                                                                                                              |
| `adds[].requireAll`                                                                                            | não                             | booleano                                         | `false`  | `true`: todos os indicados precisam valer. `false`: basta `killerHolds` ou `damageTypes`. Sem nenhum dos dois, o acréscimo sempre se aplica                                                                                                                               |
| `adds[].unlessDropped`                                                                                         | não                             | lista de ids de item ou `#tag`                   | nenhum   | Pula o acréscimo quando os drops, incluindo os acréscimos anteriores, já têm um destes                                                                                                                                                                                    |
| `adds[].killerWears`                                                                                           | não                             | lista de ids de item ou `#tag`                   | nenhum   | O assassino, um jogador, veste um destes em um slot de armadura ou em um slot do Curios. Somado a `killerHolds`: os dois precisam ser atendidos                                                                                                                           |
| `adds[].advancement`                                                                                           | não                             | `namespace:path`                                 | nenhum   | A entrada só se aplica quando um jogador matou o mob e tem esta conquista                                                                                                                                                                                                 |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não                             | como em uma trava de receita                     | nenhum   | A posição que o jogador que matou precisa, verificada como para uma trava de receita. Um abate feito por qualquer coisa que não seja um jogador nunca a atende                                                                                                            |
| `adds[].ifDropped`                                                                                             | não                             | lista de ids de item                             | nenhum   | O acréscimo só se aplica quando os drops, incluindo os acréscimos anteriores, têm pelo menos um destes                                                                                                                                                                    |
| `adds[].experience`                                                                                            | não                             | número ou `low-high`                             | nenhum   | Orbes de experiência geradas no mob quando o acréscimo se aplica, sorteadas de modo uniforme dentro do intervalo. Sem `item`, o acréscimo dá só a experiência. `chance`, as condições de abate e `runs` se aplicam como para um item. `count` e `looting` mudam só o item |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | não                             | float                                            | nenhum   | O atributo Sorte do jogador que matou precisa estar no mínimo, ou no máximo, neste valor. Um abate feito por qualquer coisa que não seja um jogador nunca atende a essa exigência                                                                                         |
| `adds[].runs`                                                                                                  | não                             | id de função                                     | nenhum   | Uma função executada cada vez que a entrada se aplica, como o jogador que matou, ou no mob quando nenhum jogador o matou                                                                                                                                                  |
| `adds[].script`                                                                                                | não                             | texto                                            | nenhum   | Texto de script inline no lugar de `adds[].scriptFile`, nunca os dois. Ele vê `entity`, o mob, com `drops` ao lado. Devolver `"cancel"` limpa os drops do mob                                                                                                             |
| `adds[].scriptFile`                                                                                            | não                             | `scripts/<nome>.js`                              | nenhum   | Um arquivo de script executado do mesmo jeito que `adds[].script`, no lugar dele                                                                                                                                                                                          |
| `adds[].args`                                                                                                  | não                             | objeto                                           | nenhum   | Os valores que o script lê como `args`. Um valor que não é um objeto é registrado no log e ignorado                                                                                                                                                                       |
| `adds[].include`                                                                                               | não                             | `scripts/<nome>.js` ou uma lista deles           | nenhum   | Arquivos de script que rodam antes, no mesmo escopo do script                                                                                                                                                                                                             |
| `adds[].looting`                                                                                               | não                             | int                                              | `0`      | Itens extras adicionados para cada nível de Pilhagem na arma do assassino                                                                                                                                                                                                 |
| `adds[].playerOnly`                                                                                            | não                             | booleano                                         | `false`  | `true`: a entrada só se aplica quando um jogador matou o mob, então um abate por `/kill`, fogo ou outro mob não adiciona nada                                                                                                                                             |

Mobs só largam o equipamento vestido e na mão quando um jogador os matou ou quando a chance de drop do item passa de 1, então uma remoção de equipamento só aparece nesse tipo de abate. `mobDrops` na categoria `data` da config desliga a pasta. Drops são dados do servidor, então o servidor sozinho basta.

Um arquivo também pode trazer um `script` ou `scriptFile` próprio, que roda depois das remoções e adições. Um script ali que retorna `"cancel"` cancela todos os drops daquele mob. Todo o contrato de scripts está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

## Saque de jogadores

*criação, saque e comércio*

`<namespace>/player_loot/*.json`

O nome do arquivo é de sua escolha, só a pasta é lida, e vários arquivos se acumulam.

O jogo não dá aos jogadores uma tabela de saque própria: a morte solta apenas o inventário, e não há nome de tabela que um pacote possa substituir. O RDPL acrescenta uma, sorteada quando um jogador morre:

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

| Chave                 | Obrigatória        | Valor                                  | Padrão  | O que faz                                                                                                                                                                       |
| --------------------- | ------------------ | -------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `table`               | não, com um script | nome de tabela                         |         | A tabela de saque sorteada quando um jogador morre                                                                                                                              |
| `mode`                | não                | `add` ou `replace`                     | `add`   | Se os itens da tabela se juntam ao inventário ou tomam o seu lugar                                                                                                              |
| `rollOnKeepInventory` | não                | booleano                               | `false` | Se a tabela é sorteada em uma morte que manteve o inventário: `true` ela é sorteada, `false` não é                                                                              |
| `script`              | não                | texto                                  | nenhum  | Texto de script inline no lugar de `scriptFile`, nunca os dois. Ele vê o jogador que morre como `entity`, com `drops` ao lado. Devolver `"cancel"` limpa os drops daquela morte |
| `scriptFile`          | não                | `scripts/<nome>.js`                    | nenhum  | Um arquivo de script executado do mesmo jeito que `script`, no lugar dele                                                                                                       |
| `args`                | não                | objeto                                 | nenhum  | Os valores que o script lê como `args`. Um valor que não é um objeto é registrado no log e ignorado                                                                             |
| `include`             | não                | `scripts/<nome>.js` ou uma lista deles | nenhum  | Arquivos de script que rodam antes, no mesmo escopo do script                                                                                                                   |
| `when`                | não                | objeto                                 | nenhum  | Julga o jogador que morre: as mesmas chaves do `when` de uma carta, mais `script`, que enxerga o jogador que morre como `player`. Segura a entrada quando não passa             |
| `dropLoose`           | não                | booleano                               | `false` | Se os itens são colocados diretamente no chão em vez de se juntarem aos drops da morte: `true` são colocados ali, `false` se juntam aos drops da morte                          |
| `where`               | não                | objeto                                 | nenhum  | `dimensions`, `environments`, `seasons`, `biomes` e `structures`, como na condição `rdpl:where` abaixo, verificados onde o jogador morreu. Ausente significa em todo lugar      |

`add` solta os itens da tabela junto com o inventário, o que serve para recompensas por abates. `replace` descarta o inventário e solta apenas o que a tabela sorteia. Uma entrada `replace` nunca descarta um item [vinculado à alma](#itens-vinculados-à-alma).

Com `rollOnKeepInventory` definido como `false`, mortes sob `keepInventory` (e mortes de espectador, que sempre mantêm o inventário) não sorteiam nada. Ligá-lo mantém as mortes custosas em mundos com keep-inventory.

Vários arquivos se acumulam, cada um avaliado por conta própria. Se qualquer entrada aplicável for `replace`, o inventário é limpo uma vez antes do sorteio, então uma entrada `add` ao lado dela ainda é entregue.

A tabela é uma tabela de saque comum procurada por nome: pode ficar no pacote em `loot_tables/entities/player.json`, ser qualquer tabela do vanilla ou de mod, e ser alcançada por `loot_injections`. Contexto de saque: o jogador que morre é a entidade saqueada, o assassino (se houver) é o jogador que matou, e a fonte de dano está definida, então `killed_by_player`, `entity_properties`, `random_chance_with_looting` e o resto se comportam normalmente.

Uma função de saque é própria do RDPL, utilizável em qualquer tabela com uma entidade saqueada: `rdpl:killed_name` dá ao item solto o nome da vítima. `format` molda o nome exibido (`%s` é a vítima, por padrão só o nome), e `tag` escreve o nome simples em uma chave de texto NBT para itens que o leem por conta própria.

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "%s's Skull" } ] }
```

**Mods de túmulos.** Os itens sorteados se juntam aos drops habituais da morte antes que qualquer mod de túmulo os leia, então acabam no túmulo junto com todo o resto (`replace` coloca o conteúdo da tabela no túmulo em vez do inventário). Não requer configuração.

`dropLoose` ignora a lista de drops por completo: os itens são colocados diretamente no mundo, então os mods de túmulos nunca os veem; o inventário vai para o túmulo, os itens da tabela ficam no chão para o assassino. Use para espólios que pertencem ao assassino e não ao túmulo da vítima. Sem um mod de túmulo, muda pouco. Ressalva: os itens existem antes que qualquer coisa adiante possa cancelar os drops, então entradas que não devem sobreviver a uma morte cancelada devem deixá-lo em `false`.

Uma entrada de script roda depois da sua tabela, se tiver uma, e um script que devolve `"cancel"` limpa os drops daquela morte, do mesmo jeito que em um drop de mob. O contrato completo do script está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

Defina `playerLoot` na categoria de config `data` como `false` para desligar a pasta por completo.

## Itens vinculados à alma

*criação, saque e comércio*

`<namespace>/soulbound/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam. Cada arquivo faz uma marca: exatamente um de `enchantment`, `items` ou `nbt` vai nele, e um arquivo sem nenhum deles ou com mais de um é registrado no log e ignorado. Uma pilha marcada fica com o jogador através da morte e do renascimento, sujeita às chaves abaixo.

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

| Chave                                                                       | Obrigatória | Valor                            | Padrão                                           | O que faz                                                                                                                                                                                                                                                                             |
| --------------------------------------------------------------------------- | ----------- | -------------------------------- | ------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantment`                                                               | um de três  | id de encantamento               |                                                  | Qualquer encantamento registrado: um do pacote, do vanilla ou de outro mod. Uma pilha com o encantamento em nível 1 ou mais é marcada. Um id desconhecido é registrado uma vez e o arquivo é ignorado na hora do uso                                                                  |
| `items`                                                                     | um de três  | lista de ids de itens            |                                                  | Marca esses itens sejam quais forem as tags. Na 1.12.2, um id aceita `:meta` ou `:*` depois dele, como em `tooltips`; nas versões modernas, só o id                                                                                                                                   |
| `nbt`                                                                       | um de três  | nome de tag                      |                                                  | Marca uma pilha cuja própria tag raiz (dado personalizado na 1.21 e superiores) tem esse booleano como verdadeiro                                                                                                                                                                     |
| `loseChance`                                                                | não         | 0 a 1                            | `0`                                              | Chance por morte de a marca sumir: um nível para `enchantment` (o último nível remove o encantamento), a flag para `nbt`. Marcas de `items` não podem ser perdidas, então a chave é ignorada ali com uma linha no log. 0 nunca, 1 sempre, valores intermediários não são arredondados |
| `rollOnKeepInventory`                                                       | não         | booleano                         | `false`                                          | Se a chance é sorteada em uma morte que manteve o inventário (regra keepInventory ou espectador): `true` sorteia, `false` pula. Mesmo nome e padrão de `player_loot`                                                                                                                  |
| `graves`                                                                    | não         | `player` ou `grave`              | `player`                                         | `player`: o item é retirado do inventário no início da morte, então nenhum mod de túmulo ou lista de drops o vê. `grave`: ele viaja com os drops; um mod de túmulo que o pegue o mantém, senão ele volta ao jogador no renascimento                                                   |
| `loseFirst`                                                                 | não         | booleano                         | `false`                                          | `false`: o item volta nesta morte e retorna sem a marca perdida. `true`: o sorteio vem primeiro, e um item que perdeu toda a marca cai como qualquer outro item                                                                                                                       |
| `keepVanishing`                                                             | não         | booleano                         | `false`                                          | `false`: um item com Maldição do Desaparecimento ainda desaparece, como no vanilla. `true`: a marca vence                                                                                                                                                                             |
| `baubles`                                                                   | não         | booleano                         | `false`                                          | `true`: um item marcado usado em um slot do Curios também é mantido, e volta ao mesmo slot no renascimento, se ele estiver livre. Nesta linha os slots são slots do Curios, que o 1.12.2 chama de Baubles. Precisa do Curios; sem ele a chave não faz nada                            |
| `tooltip`                                                                   | não         | chave de idioma ou texto simples | `rdpl.tooltip.soulbound` (lê "Vinculado à alma") | A linha exibida. String vazia não mostra nenhuma. Uma chave de idioma quando um arquivo de idioma carregado a tem, texto simples caso contrário, como `tooltips` faz                                                                                                                  |
| `advancement`                                                               | não         | `namespace:path`                 | nenhum                                           | A conquista que o jogador morrendo precisa para esta marca manter algo. Sem ela a marca não se aplica a esse jogador                                                                                                                                                                  |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | não         | como em uma trava de receita     | nenhum                                           | A posição que o jogador morrendo precisa para esta marca manter algo, verificada como para uma trava de receita. `tag` aceita um nome ou uma lista. Uma marca que não se aplica ao jogador não marca nada naquela morte                                                               |

Uma pilha que bate com várias entradas fica marcada se qualquer uma bater. `graves` é `player` se alguma entrada correspondente disser isso, cada entrada `enchantment` ou `nbt` correspondente sorteia a própria chance, e cada `tooltip` distinto e não vazio mostra uma linha.

**Na morte.** Um item marcado é retirado do inventário no início da morte, antes que qualquer outro mod ou a lista de drops o leia. No modo `player` ele fica fora dos drops, então nenhum mod de túmulo o vê, e volta ao jogador no renascimento. No modo `grave` ele segue com os drops: um mod de túmulo que o pegue o mantém, e senão ele volta no renascimento. Se outro mod cancelar a morte, como faz um efeito parecido com um totem, cada item retirado volta ao inventário.

**keepInventory e espectador.** O vanilla mantém o inventário inteiro nessas mortes, então nada é retirado. A chance só é sorteada quando `rollOnKeepInventory` é verdadeiro, a mesma regra que `player_loot` segue.

**Substituir.** Uma tabela de `player_loot` no modo `replace` nunca descarta um item vinculado à alma.

**Maldição do Desaparecimento.** O vanilla destrói um item com a Maldição do Desaparecimento antes que os drops existam, então um item com essa maldição e `keepVanishing` verdadeiro sempre segue o modo `player`. Com `keepVanishing` falso, ele desaparece como no vanilla.

**O que não alcança.** Só o inventário do vanilla é lido. Itens em slots do Curios e de outros mods não são alcançados.

**Config.** Defina `soulbound` na categoria `data` da config como `false` para desligar o recurso: nenhum arquivo é lido, nenhum item é mantido e nenhuma dica é desenhada. A marcação funciona só com o servidor e clientes vanilla. A dica fica desligada quando `vanillaClients` está `true`, e precisa do mod no cliente.

## Variedade de comida

*criação, saque e comércio*

`<namespace>/diets/*.json`

O nome do arquivo é livre, só a pasta é lida e só um arquivo vale. Se houver vários, o primeiro carregado é usado e os demais são registrados no log e ignorados.

Normalmente uma comida alimenta o mesmo tanto, não importa quantas vezes seja comida. Com um arquivo aqui, uma comida que já está entre as refeições recentes do jogador alimenta menos, e uma dieta variada alimenta mais. Sem o arquivo nada muda e nada é registrado.

```json
{
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#forge:raw_meats"],
  "variety": [ { "distinct": 4, "multiplier": 1.25, "effects": [ { "potion": "minecraft:regeneration", "duration": 200 } ] },
               { "distinct": 7, "multiplier": 1.5, "effects": [ { "potion": "minecraft:resistance" } ], "runs": "mypack:diet/well_fed" } ],
  "keepOnDeath": { "hunger": [4, 20], "saturation": [0, 20] }
}
```

| Chave         | Obrigatória | Valor                                  | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------- | ----------- | -------------------------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `memory`      | não         | int ≥ 1                                | `10`    | Quantas refeições cada jogador lembra; a mais antiga é esquecida primeiro                                                                                                                                                                                                                                                                                                                                                                   |
| `repeat`      | não         | lista de float ≥ 0                     | `[1.0]` | O multiplicador para a 1ª, 2ª, 3ª vez que a mesma comida aparece entre as refeições lembradas; a última entrada se repete                                                                                                                                                                                                                                                                                                                   |
| `variety`     | não         | lista de objetos                       | nenhum  | Cada objeto tem `distinct` (int ≥ 1) e `multiplier` (float ≥ 0): quando as refeições lembradas reúnem essa quantidade de comidas diferentes, o ganho é multiplicado por `multiplier`                                                                                                                                                                                                                                                        |
| `groups`      | não         | lista de textos                        | nenhum  | IDs de itens ou tags de itens com `#` na frente; uma comida que combina conta como essa entrada, então uma tag é uma só comida; vale a primeira correspondência                                                                                                                                                                                                                                                                             |
| `exempt`      | não         | lista de texto                         | nenhum  | IDs de item ou etiquetas de itens com `#` na frente; uma comida que combina com uma entrada é deixada em paz: não é lembrada nem contada, e seu ganho nunca muda. Vale mais que `groups`                                                                                                                                                                                                                                                    |
| `effects`     | não         | lista de objetos                       | nenhum  | Dentro de um objeto `variety`: efeitos de poção dados após cada refeição enquanto essa faixa for a mais alta que o jogador alcançou. Cada um tem `potion`, `duration` em ticks (padrão `1200`), `amplifier`, `ambient` e `showParticles` (padrão `false`)                                                                                                                                                                                   |
| `runs`        | não         | ID de função                           | nenhum  | Dentro de um objeto `variety`: uma função executada como o jogador na refeição que o leva a essa faixa vindo de baixo, uma vez por travessia                                                                                                                                                                                                                                                                                                |
| `script`      | não         | texto                                  | nenhum  | Dentro de um objeto `variety`: texto de script inline, executado com `runs` na mesma refeição, uma vez a cada cruzamento. Nunca com `scriptFile` no mesmo nível                                                                                                                                                                                                                                                                             |
| `scriptFile`  | não         | `scripts/<nome>.js`                    | nenhum  | Dentro de um objeto `variety`: um arquivo de script executado do mesmo jeito que `script`                                                                                                                                                                                                                                                                                                                                                   |
| `args`        | não         | objeto                                 | nenhum  | Dentro de um objeto `variety`: os valores que o script lê como `args`. Um valor que não é um objeto é registrado no log e ignorado                                                                                                                                                                                                                                                                                                          |
| `include`     | não         | `scripts/<nome>.js` ou uma lista deles | nenhum  | Dentro de um objeto `variety`: arquivos de script que rodam antes, no mesmo escopo do script                                                                                                                                                                                                                                                                                                                                                |
| `keepOnDeath` | não         | objeto                                 | nenhum  | Ao reaparecer depois de morrer, o novo jogador recebe a fome e a saturação do antigo, cada uma limitada ao intervalo `hunger` ou `saturation`, um par `[min, max]` entre 0 e 20 que por padrão é `[0, 20]`. Sem a chave, a reinicialização do vanilla continua. Um arquivo que contém só esta chave não é um arquivo de dieta: ele não define a dieta e não conta como o único arquivo de dieta. Vale o primeiro arquivo que define a chave |
| `tooltip`     | não         | true ou false                          | `false` | `true`: cada item de comida ganha mais uma linha na dica, mostrando se o jogador já comeu essa comida, se nunca comeu ou se ela não conta. Precisa do pack no cliente também. `false`: as dicas de comida ficam como estão                                                                                                                                                                                                                  |
| `messages`    | não         | objeto                                 | —       | Linha na barra de ação após comer: `repeat` se o multiplicador de repetição for menor que 1, `variety` se maior; texto, chave de idioma ou `""`; padrão `rdpl.diet.*`                                                                                                                                                                                                                                                                       |

Um valor inválido registra um erro no log com o nome do arquivo e esse arquivo é ignorado. Uma poção que não existe é ignorada ao dar o efeito. `runs` dispara de novo se refeições saírem da memória, o jogador cair abaixo da faixa e voltar a subir até ela. Uma entrada de `exempt` que não combina com nada registra um aviso no log com o nome do arquivo e da entrada, e só ela é ignorada; o resto do arquivo é carregado.

Onde quer que uma condição de equipe ou de pontuação seja lida, como o `when` de uma carta, uma passagem ou uma recompensa de corações ganhos, `dietAtLeast` (int ≥ 1) funciona ao lado dela: vale enquanto as refeições lembradas do jogador tiverem pelo menos essa quantidade de comidas diferentes, com `groups` aplicados. Com `"dietCount": "lifetime"` ao lado, conta todas as comidas diferentes que o jogador já comeu, em vez de só as refeições lembradas; `"dietCount": "memory"` é o padrão e o comportamento antigo. Sem um arquivo de Variedade de comida, nunca é cumprida e o log registra um erro.

Quando um jogador termina de comer, o que a comida realmente restaurou de fome e saturação (depois dos limites do próprio jogo) é multiplicado por um único fator. O fator é a entrada de `repeat` correspondente a quantas vezes essa comida já está entre as refeições lembradas (a 1ª entrada se não está nenhuma vez), vezes a faixa de `variety` com o maior `distinct` alcançado, seja qual for a posição dela no arquivo. `distinct` é o número de comidas diferentes entre as refeições lembradas, contando a atual, depois de cortar a lista em `memory`. O ganho de fome é arredondado para um ponto inteiro de fome e a nova fome fica entre 0 e 20. A saturação muda pelo mesmo fator, sem passar da nova fome. No exemplo acima, a segunda maçã seguida restaura metade, e a quarta comida diferente lembrada restaura 1,25 vez.

Vale para toda comida do jogo base, de mods e de packs, inclusive as definidas em `overrides`. Uma comida que dá 1 ou mais pontos de fome é sempre lembrada, mesmo quando o jogador já está com a fome cheia e nada é restaurado, então uma maçã dourada comida com a fome cheia também conta. Uma comida que não dá pontos de fome só conta quando a refeição aumenta a fome ou a saturação; poções e leite nunca contam. O que não é comido usando um item, como um bolo, fica de fora. O histórico é guardado por jogador e continua depois da morte e de reiniciar.

Além das refeições lembradas, cada jogador tem uma lista vitalícia: cada comida diferente que ele já comeu, com `groups` e `exempt` aplicados, nunca cortada por `memory`. Ela sobrevive à morte e a reinícios. Um jogador cujo save é anterior à lista recebe o preenchimento uma vez, a partir das refeições lembradas. A lista só é lida onde um pack pede `dietCount` `lifetime`, em uma recompensa ou perda de corações e em qualquer `dietAtLeast`; `repeat` e `variety` sempre usam as refeições lembradas.

## Aldeões e trocas

*criação, saque e comércio*

`<namespace>/villagers/*.json`

O caminho do arquivo é o nome de registro da profissão, então `mypack/villagers/jeweller.json` registra `mypack:jeweller`, que uma troca então nomeia em `profession`.

```json
{
  "jobSite": "mypack:gem_bench",
  "workSound": "minecraft:entity.villager.work_toolsmith"
}
```

| Chave       | Obrigatória | Valor         | Padrão | O que faz                                                                                                                                                                                                                                                                               |
| ----------- | ----------- | ------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `jobSite`   | não         | nome de bloco | nenhum | O bloco que um aldeão reivindica para assumir esta profissão, como a mesa de ferraria faz de um aldeão um ferramenteiro. Sem um, nenhum bloco entrega a profissão: como na 1.12.2, um aldeão gerado ou criado a recebe ao acaso, a mantém e, sem bloco onde trabalhar, nunca reabastece |
| `workSound` | não         | nome de som   | nenhum | O que toca enquanto trabalha nesse bloco                                                                                                                                                                                                                                                |

As carreiras são uma ideia da 1.12.2 que o jogo não tem mais: uma profissão é um único conjunto de trocas, então um pacote que tinha duas carreiras fornece dois arquivos de aldeão. A aparência do aldeão é uma textura comum, fornecida em `assets/<namespace>/textures/entity/villager/profession/<name>.png` e `textures/entity/zombie_villager/profession/<name>.png`, exatamente onde o jogo guarda as suas. Uma troca que nomeia uma profissão vanilla da 1.12.2 junto com a sua `career`, como `minecraft:smith` com `armor`, vai para a profissão em que essa carreira se tornou, aqui `minecraft:armorer`. O `texture` e o `zombieTexture` de um arquivo da 1.12.2, uma skin inteira que um pacote fornece, são copiados para esses dois caminhos quando o pacote não tem nada ali, e a skin é desenhada por cima do próprio aldeão.

### Trocas

*aldeões e trocas*

`<namespace>/trades/*.json`

O nome do arquivo é de sua escolha, só a pasta é lida, e vários arquivos se acumulam.

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "level": 1,
      "maxUses": 12,
      "xp": 2,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:paper", "min": 1 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| Chave          | Obrigatória | Valor             | Padrão | O que faz                                                                                                          |
| -------------- | ----------- | ----------------- | ------ | ------------------------------------------------------------------------------------------------------------------ |
| `profession`   | sim         | nome de profissão |        | De quem é esta troca. Um nome vanilla da 1.12.2 com a sua `career` também é lido, veja acima                       |
| `level`        | não         | int               | `1`    | Em que nível de troca ela aparece, de 1 a 5. Um nível maior se junta ao nível 5, o mais alto que um aldeão alcança |
| `buy`          | sim         | pilha             | nenhum | O que o aldeão recebe, escrito como uma pilha (veja abaixo). Uma troca sem item de compra ou de venda é ignorada   |
| `buySecondary` | não         | pilha             | nenhum | Um segundo item que o aldeão recebe junto com `buy`, escrito do mesmo jeito                                        |
| `sell`         | sim         | pilha             | nenhum | O que o aldeão entrega, escrito como uma pilha (veja abaixo)                                                       |
| `maxUses`      | não         | int               | `12`   | Vezes que pode ser usada antes de travar                                                                           |
| `xp`           | não         | int               | `2`    | Experiência que o aldeão ganha por troca rumo ao próximo nível                                                     |

Um arquivo também pode remover trocas antes de adicionar as suas.

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "fisherman", "level": 1 },
    { "profession": "minecraft:librarian", "requires": ["mypack"] },
    { "profession": "minecraft:farmer", "career": "farmer", "sells": "minecraft:bread" },
    { "profession": "minecraft:farmer", "buys": ["minecraft:wheat", "#minecraft:crops"] }
  ]
}
```

| Chave                | Obrigatória | Valor                                        | Padrão | O que faz                                                                                                                     |
| -------------------- | ----------- | -------------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------- |
| `clear`              | não         | lista                                        | nenhum | Entradas que removem trocas, junto com `trades` ou em vez dele                                                                |
| `clear[].profession` | sim         | nome de profissão                            |        | De qual profissão remover as trocas. Um nome vanilla da 1.12.2 também é lido                                                  |
| `clear[].career`     | não         | nome de carreira                             | todas  | Limita uma profissão da 1.12.2 a uma só carreira                                                                              |
| `clear[].level`      | não         | int                                          | todos  | Qual nível esvaziar, de `1` a `5`. Qualquer outro número registra um erro e pula a entrada                                    |
| `clear[].requires`   | não         | lista de IDs de mods ou namespaces do pacote | nenhum | A entrada é pulada a menos que todos estejam presentes                                                                        |
| `clear[].sells`      | não         | seletores de item                            | nenhum | Remove só as trocas cujo item de resultado casa; as outras trocas da carreira ficam                                           |
| `clear[].buys`       | não         | seletores de item                            | nenhum | Remove só as trocas com um item de preço casando em qualquer um dos dois espaços de preço; as outras trocas da carreira ficam |

`sells` e `buys` aceitam um nome ou uma lista deles: `mod:item`, `mod:*` para um mod inteiro, `#tag` e `@tab:Rótulo`. Com os dois, uma troca precisa casar com ambos para sair. Uma entrada de `clear` com `sells` ou `buys` remove as trocas que casam das listas que a profissão já tem, dentro do `level` que você der, e deixa o resto. Um seletor que não casa com item algum registra uma linha no log com o arquivo e o seletor, e essa entrada não remove nada.

Limpar remove as trocas dadas pelo vanilla e por outros mods, depois que cada mod adiciona as suas e antes das do seu pacote. Uma profissão da 1.12.2 sem carreira abrange todas as profissões em que as suas carreiras se tornaram, então `minecraft:farmer` limpa o fazendeiro, o pescador, o pastor e o flecheiro. Aldeões que já têm trocas as mantêm. Limpar o nível 1 sem adicionar nada deixa um aldeão que não consegue negociar. As trocas do pacote agora vêm depois das de outros mods no mesmo nível.

Uma pilha é `item` com `min` (`1`) e `max` (`min`), então um preço fixo é apenas `min`. Um `nbt` opcional guarda dados do item como texto, na mesma forma do 1.12.2.

Uma troca também pode depender do jogador que abre a janela. Quem não cumpre uma condição não vê a troca, e os outros jogadores não são afetados. Todas as condições precisam valer ao mesmo tempo, e são verificadas toda vez que a janela é aberta.

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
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

| Chave                       | Obrigatório | Valor                             | Padrão   | O que faz                                                                                                                                                                                                                                                          |
| --------------------------- | ----------- | --------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancement`               | não         | `namespace:path`                  | nenhum   | Só um jogador com este avanço vê a troca                                                                                                                                                                                                                           |
| `notTeam`                   | não         | texto ou lista                    | nenhum   | A troca fica oculta de um membro destas equipes do placar                                                                                                                                                                                                          |
| `anyTeam`                   | não         | booleano                          | `false`  | `true`: só um jogador em alguma equipe do placar vê a troca                                                                                                                                                                                                        |
| `team`                      | não         | nome da equipe                    | nenhum   | Só um membro desta equipe do placar vê a troca                                                                                                                                                                                                                     |
| `scoreOf`                   | não         | `player` ou `team`                | `player` | De quem é a linha que `objective` lê: a do próprio jogador, ou a da equipe do jogador                                                                                                                                                                              |
| `objective`, `scoreAtLeast` | não         | texto, inteiro                    | nenhum   | Só um jogador cuja pontuação no objetivo seja pelo menos este valor vê a troca. Os dois são necessários, e um jogador sem pontuação não passa                                                                                                                      |
| `priceScale`                | não         | objeto                            | nenhum   | Multiplica a quantidade de `buy` por `clamp(1 + score * perPoint, min, max)`, arredondada, no mínimo 1 e no máximo o tamanho da pilha. `objective` e `perPoint` são obrigatórios, `min` é `0.0` por padrão e `max` `10.0`, e um jogador sem pontuação conta como 0 |
| `dimensions`                | não         | lista de ids ou nomes de dimensão | nenhum   | Só é oferecida enquanto o aldeão estiver em uma destas dimensões, pelo nome, como `the_nether`, ou pelo id completo, como `minecraft:the_nether`                                                                                                                   |
| `environments`              | não         | lista de nomes de ambiente        | nenhum   | Só é oferecida enquanto um destes ambientes estiver ativo na posição do aldeão. Isso é uma condição da troca; a lista `trades` de um ambiente é outra forma separada de dar outras trocas a um aldeão                                                              |
| `seasons`                   | não         | lista de nomes de estação         | nenhum   | Só é oferecida enquanto a dimensão do aldeão estiver em uma destas estações                                                                                                                                                                                        |

`priceScale` muda só `buy`, nunca `buySecondary`, e o custo escalado ainda recebe por cima a demanda e a reputação do próprio jogo. O jogo distingue uma troca condicional das outras trocas do aldeão pela profissão e pelos itens (`buy`, `buySecondary` e `sell`), então dê a ela itens que nenhuma outra troca dessa profissão use. Duas trocas do pack com os mesmos itens: a segunda é ignorada e registrada no log. Aldeões cujas trocas já foram geradas as mantêm.

---

## Comerciante andarilho

*criação, saque e comércio*

`<namespace>/wandering_traders/*.json`

Você escolhe o nome do arquivo; apenas a pasta é lida, e vários arquivos se acumulam.

O comerciante andarilho tem duas listas de trocas, uma comum e uma rara. Um arquivo acrescenta trocas a qualquer uma delas, e pode tirar trocas antes, do mesmo jeito que um arquivo de trocas de aldeão.

```json
{
  "clear": [
    { "sells": "minecraft:sea_pickle" },
    { "rare": true, "buys": "minecraft:emerald" }
  ],
  "trades": [
    { "sell": { "item": "minecraft:diamond" }, "buy": { "item": "minecraft:emerald", "min": 8, "max": 12 }, "maxUses": 4, "rare": true },
    { "sell": { "item": "minecraft:bread", "min": 2 }, "buy": { "item": "minecraft:wheat", "min": 6 } }
  ]
}
```

| Chave                   | Obrigatória | Valor             | Padrão  | O que faz                                                                                  |
| ----------------------- | ----------- | ----------------- | ------- | ------------------------------------------------------------------------------------------ |
| `trades`                | não         | lista             | nenhum  | Trocas acrescentadas ao comerciante andarilho                                              |
| `trades[].sell`         | sim         | pilha             |         | O que o comerciante dá: `item`, `min`, `max`, `nbt`, como numa troca de aldeão             |
| `trades[].buy`          | sim         | pilha             |         | O primeiro item de preço, escrito como `sell`                                              |
| `trades[].buySecondary` | não         | pilha             | nenhum  | O segundo item de preço, escrito como `sell`                                               |
| `trades[].maxUses`      | não         | int               | `12`    | Quantas vezes pode ser usada antes de travar                                               |
| `trades[].xp`           | não         | int               | `2`     | Experiência que o jogador ganha por troca                                                  |
| `trades[].rare`         | não         | booleano          | `false` | `true`: a troca entra na lista rara; `false`: a lista comum                                |
| `trades[].requires`     | não         | lista de mods     | nenhum  | A troca é ignorada a menos que todos estejam carregados                                    |
| `clear`                 | não         | lista             | nenhum  | Entradas que removem trocas, junto com `trades` ou no lugar dele                           |
| `clear[].rare`          | não         | booleano          | ambas   | `true`: só a lista rara; `false`: só a lista comum; sem o campo: ambas                     |
| `clear[].requires`      | não         | lista de mods     | nenhum  | A entrada é ignorada a menos que todos estejam presentes                                   |
| `clear[].sells`         | não         | seletores de item | nenhum  | Remove só as trocas cujo item resultado casa; o resto fica                                 |
| `clear[].buys`          | não         | seletores de item | nenhum  | Remove só as trocas com um item de preço que case em qualquer um dos dois espaços de preço |

Limpar remove as trocas que o vanilla e outros mods deram, depois que todo mod acrescentou as suas e antes das do seu pacote. `sells` e `buys` aceitam um nome ou uma lista deles, como numa limpeza de aldeão, e um seletor que não casa com item algum registra uma linha no log, e aquela entrada não remove nada. Condições de aldeão, como `advancement` ou `team`, não se aplicam a um comerciante andarilho. O jogo não consegue sortear uma troca rara de uma lista vazia, então, quando as limpezas deixariam a lista rara vazia e nenhuma troca rara é acrescentada, as trocas raras ficam e uma linha de erro nomeia os arquivos. A lista comum pode ficar vazia.

---

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](03-blocks-and-items-2.md) · [Próximo →](05-creatures-and-hazards.md)
