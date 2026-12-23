[Índice](../../HOWTO.md#português-portugal) · [← Anterior](03-blocks-and-items-2.md) · [Seguinte →](05-creatures-and-hazards.md)

# Fabrico, saque e comércio

## Blocos e itens desativados

*fabrico, saque e comércio*

`<namespace>/disabled/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Retira blocos e itens do jogo sem os desregistar, pelo que os mundos mantêm os seus ids e apagar o ficheiro traz tudo de volta. O conteúdo vanilla, de mods e de pacotes é tratado de igual forma, incluindo os blocos e itens do próprio pacote, e um bloco desativado desativa o seu item tal como um item desativado desativa o seu bloco.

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

| Chave            | Obrigatório | Valor                                | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------- | ----------- | ------------------------------------ | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | não         | lista de nomes de blocos e itens     | nenhum       | O que fica desativado. Um nome terminado em `*` corresponde a todos os nomes que começam pelo resto. `"@tab:building_blocks"` corresponde a todos os itens desse separador do modo criativo, escrito com o id do separador depois de `@tab:` (sem namespace, é `minecraft`); um separador desconhecido regista um erro que lista os separadores conhecidos e não corresponde a nada. `"*"` sozinho significa tudo                                                                                                                                                                                                                                         |
| `namespaces`     | não         | lista de ids de mods                 | nenhum       | Todos os blocos e itens do mod                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `tags`           | não         | lista de nomes de tags               | nenhum       | Todos os itens da tag de itens e todos os blocos da tag de blocos com esse nome, e ambas as tags ficam vazias. Um `#` inicial é permitido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `hideOnly`       | não         | `true` ou `false`                    | `false`      | `true` faz este ficheiro esconder o que lista só no JEI. Esses blocos e itens continuam a poder ser fabricados, colocados e usados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `untag`          | não         | lista de nomes de blocos e itens     | nenhum       | Retira os itens listados de todas as tags de item ao carregar. Continuam em jogo, ao contrário dos desativados. Os nomes escrevem-se como em `names`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `hideCategories` | não         | lista de ids de tipos de receita JEI | nenhum       | Categorias de receitas JEI a ocultar, pelo id que o JEI dá à categoria, como `minecraft:smelting` para receitas de fornalha. Cada categoria listada desaparece do JEI e do HEI, com as suas receitas. Lida de todos os ficheiros, independentemente de `hideOnly`, e não altera o próprio jogo. Um id que não é válido ou que nenhum plugin carregado regista é registado como erro ("Disabled file hides JEI category") e a categoria continua visível como antes. Não faz nada sem JEI ou HEI. Um pacote que oculta categorias sem ficheiro de desativação fá-lo num [ficheiro de visualizador](10-other-mods.md#ficheiros-de-visualizador-de-receitas) |
| `fluids`         | não         | lista de nomes de fluidos            | nenhum       | Tira os fluidos listados de todas as tags de fluido ao carregar. Continuam em jogo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `requires`       | não         | lista de ids de mods                 | nenhum       | O ficheiro é ignorado a menos que todos estejam carregados. As entradas `config:` e `file:` funcionam como em qualquer outro lado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `withPlacedForm` | não         | `true` ou `false`                    | `false`      | `true` também desativa, para cada item que este ficheiro seleciona, o item em que é colocado. Um bloco colocado escolhido apenas por uma tag de item não está na tag de blocos desativados                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `bridges`        | não         | `true` ou `false`                    | `false`      | `true` também remove qualquer receita cujos dados nomeiem um item desativado como resultado, ou apenas itens desativados num espaço, o que chega aos tipos de receita de outros mods. Um ficheiro que o defina ativa-o para todos os ficheiros desativados                                                                                                                                                                                                                                                                                                                                                                                                |
| `dimensions`     | não         | lista de dimensões                   | nenhum       | Limita o que o ficheiro desativa para uso, colocação, recolha e remoção a estas dimensões, por nome como `the_nether` ou por id completo como `minecraft:the_nether`. Receitas, saques e trocas continuam desativados em todo o lado. Um ficheiro sem isto desativa em todo o lado                                                                                                                                                                                                                                                                                                                                                                        |

Um bloco ou item desativado:

- desaparece de todos os separadores do criativo e do separador de pesquisa, e fica oculto no JEI
- não tem nenhuma receita que o faça ou o use: desaparecem todas as receitas de todos os tipos que o têm como resultado, de fabrico, cozedura, corte de pedra e forja por igual, e também toda a receita com uma ranhura que só ele pode preencher. Uma ranhura que aceite também outra coisa mantém a sua receita, e uma ranhura de tag perde-o simplesmente com a tag
- é retirado de todas as tags de itens e de blocos, e fica listado em `resourcedatapackloader:disabled`
- é retirado de todos os sorteios de saque, baús, mobs e pesca por igual, dos itens largados por blocos e das trocas de aldeões e de mercadores ambulantes, e uma pilha dele largada desaparece
- não pode ser colocado, usado, brandido nem apanhado, e a pilha na mão é apagada quando um jogador tenta
- é apagado onde quer que apareça uma pilha dele: do inventário e do baú do Ender de um jogador ao iniciar sessão e a cada segundo a partir daí, de qualquer contentor quando um jogador o abre, e de baús e outros inventários quando o seu chunk carrega
- é removido do mundo onde está colocado: cada bloco seu transforma-se em ar, juntamente com a sua entidade de bloco, quando o seu chunk carrega

Para trocar os blocos colocados por outra coisa em vez de os remover, dá-lhes uma linha `blockReplacements` como `thermal:tin_ore=minecraft:stone` no modelo de mundo, vê [Substituições](09-control-1.md#substituições). Um bloco que o processo de substituição troca fica a cargo dele. As receitas que outro mod guarda dentro das suas próprias máquinas pertencem a esse mod e não são alcançadas. Ocultar dos separadores do criativo e do JEI acontece no cliente, por isso um cliente vanilla continua a listar o item. `content.disabled` na config desliga a pasta.

Para esvaziar uma tag mantendo os seus itens em jogo, usa antes um ficheiro de tag com `"replace": true` e um `"values": []` vazio, vê [Tags](03-blocks-and-items-2.md#tags).

## Bloqueios de itens

*fabrico, saque e comércio*

`<namespace>/item_locks/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Oculta itens dos separadores do modo criativo, da pesquisa criativa e do JEI de um jogador até ele obter um progresso.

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

| Chave                                                                                                   | Obrigatório | Valor                        | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                    |
| ------------------------------------------------------------------------------------------------------- | ----------- | ---------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | sim         | `namespace:path`             | nenhum       | O progresso que o jogador precisa de ter obtido para que estes itens lhe apareçam. Um ficheiro sem progresso continua bloqueado para todos, tal como um que indica um progresso que nenhum pack define; o registo avisa no arranque do servidor                                                                                                                              |
| `names`                                                                                                 | não         | lista de nomes de itens      | nenhum       | O que fica bloqueado. Um nome terminado em `*` corresponde a todos os nomes que começam pelo resto. `"@tab:building_blocks"` corresponde a todos os itens desse separador do modo criativo, tal como num ficheiro de desativação. `"*"` sozinho significa tudo                                                                                                               |
| `namespaces`                                                                                            | não         | lista de ids de mods         | nenhum       | Todos os itens do mod                                                                                                                                                                                                                                                                                                                                                        |
| `tags`                                                                                                  | não         | lista de tags de itens       | nenhum       | Todos os itens na tag                                                                                                                                                                                                                                                                                                                                                        |
| `requires`                                                                                              | não         | lista de ids de mods         | nenhum       | O ficheiro é ignorado, a menos que todos estejam carregados. As entradas `config:` e `file:` funcionam como em todos os outros sítios                                                                                                                                                                                                                                        |
| `recipes`                                                                                               | não         | `true` ou `false`            | `false`      | `true` também impede a criação: uma receita de criação cujo resultado é um destes itens mostra uma ranhura de resultado vazia enquanto o bloqueio está fechado para esse jogador, tal como faz um [bloqueio de receita](#bloqueios-de-receitas). Um jogador que cumpriu o bloqueio cria normalmente                                                                          |
| `message`                                                                                               | não         | texto ou `card:<id>`         | nenhum       | Texto simples, não uma chave de idioma, mostrado a vermelho com as marcas de texto habituais (negrito, itálico, código) acima da barra de atalhos quando o bloqueio impede um fabrico, por isso só com `recipes` definido como `true`, no máximo uma vez a cada 2 segundos. `card:<id>` mostra esse cartão em vez disso                                                      |
| `withPlacedForm`                                                                                        | não         | `true` ou `false`            | `false`      | `true` também bloqueia, para cada item que este ficheiro seleciona, o item em que é colocado                                                                                                                                                                                                                                                                                 |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como num bloqueio de receita | nenhum       | A posição que um jogador precisa de ter, verificada como num bloqueio de receita. Com `advancement` definido, o jogador precisa de ambos                                                                                                                                                                                                                                     |
| `data`                                                                                                  | não         | objeto ou lista de objetos   | nenhum       | Verificações de dados sincronizados que o jogador tem de cumprir, escritas como o `data` de um portão de spawn. Todas as verificações têm de se cumprir                                                                                                                                                                                                                      |
| `worn`                                                                                                  | não         | nome de item                 | nenhum       | Um item que o jogador tem de vestir numa ranhura de armadura, ou numa ranhura de Curios quando Curios está instalado                                                                                                                                                                                                                                                         |
| `gate`                                                                                                  | não         | id de portão                 | nenhum       | Um [portão](06-the-world-1.md#passagens) que o jogador tem de ter desbloqueado. Um portão que nada define nunca abre                                                                                                                                                                                                                                                         |
| `fluids`                                                                                                | não         | lista de nomes de fluidos    | nenhum       | Cada item que contém um destes fluidos, como um balde cheio ou um item de tanque. Os nomes são ids de fluido completos, como `minecraft:lava`                                                                                                                                                                                                                                |
| `tooltip`                                                                                               | não         | texto                        | nenhum       | Uma linha acrescentada à descrição de um item bloqueado enquanto a condição de `team`, `notTeam`, `anyTeam` ou de pontuação do jogador falha. O cliente vê sempre as equipas, e a pontuação só quando a tabela de pontuações enviou esse objetivo, por isso um bloqueio que espera por `tag`, `dietAtLeast`, `data`, `worn`, `gate` ou um progresso não mostra nenhuma linha |

Um item bloqueado fica oculto nos separadores do modo criativo, na pesquisa criativa e no JEI de um jogador até ele obter o progresso. Isto vale para cada jogador, e o servidor indica a cada cliente quais os bloqueios abertos para esse jogador.  Um bloqueio altera apenas o que as listas mostram: a utilização é retida pelos [Bloqueios de receitas](#bloqueios-de-receitas) e por `anvils`, e os [Blocos e itens desativados](#blocos-e-itens-desativados) retiram um item de jogo para todos. Vários ficheiros acumulam-se, e um item que corresponde a dois ficheiros exige os dois progressos. Um ficheiro que não seleciona nenhum item é ignorado e o registo avisa. `content.itemLocks` na config desativa a pasta.

## Pesos de itens

*fabrico, saque e comércio*

`<namespace>/weights/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros se acumulam. Dá aos itens um peso transportado e um limite de carga, e torna o jogador mais lento por escalões à medida que a carga ultrapassa esse limite. Nada é pesado enquanto não houver pesos carregados. `content.weights` na configuração: `true` pesa o que os pacotes carregam; `false` não pesa nada, seja o que for que os pacotes carreguem.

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
| `wornFactor`      | não         | número a partir de 0         | `1.0`        | Parte dos slots de armadura e Curios que conta                                                                                       |
| `creative`        | não         | booleano                     | `false`      | Se os jogadores em modo criativo ficam sobrecarregados: `true` ficam, `false` não ficam. Os espectadores nunca                       |
| `tooltip`         | não         | booleano                     | `true`       | Se as descrições dos itens mostram os pesos, ver abaixo: `true` mostram, `false` não mostram                                         |
| `hud`             | não         | objeto                       | ver abaixo   | A barra de peso e a linha do inventário, ver abaixo                                                                                  |
| `items`           | não         | lista de entradas de item    | nenhum       | O peso de cada item ou grupo, ver abaixo                                                                                             |

`items` é uma lista de entradas. Cada uma recebe `weight` (um número a partir de 0, obrigatório; uma entrada sem ele é ignorada e fica uma linha no registo) e pelo menos uma forma de escolher os itens: `names` (as mesmas formas que no resto: `namespace:name`, e um `*` final para todo o nome que começa pelo restante; um nome de bloco pesa o seu item), `namespaces` (todos os itens do mod) ou `tags` (todos os itens na tag de itens, escrito `namespace:path` sem `#`). Quando mais de uma regra corresponde a um item, ganha a mais específica, por esta ordem: a chave `weight` no ficheiro do item, do bloco ou de um override; uma entrada `names`; `tags`; `namespaces` ou um prefixo `*` final; e `default`. Uma chave `oreDict` não é lida nesta linha e regista um aviso.

`bonuses` é uma lista de entradas que cada uma soma `add` ao limite enquanto uma condição se verifica. `add` é um número, obrigatório, e pode ser negativo. `advancement` (`namespace:path`) vale depois de o jogador o ter obtido, e `worn` (uma lista de nomes de itens) vale enquanto um deles estiver vestido num slot de armadura, na mão secundária ou em Curios. Uma entrada sem nenhuma das duas condições é ignorada, e o registo diz isso.

`tiers` é uma lista de escalões, ordenada por `above`, que é um múltiplo de `limit` (`0.75` quer dizer 75 por cento). Vale o escalão mais alto atingido, e os escalões não se acumulam. Cada escalão recebe `above` (um número acima de 0, obrigatório), `speed` (de -1 a 0, predefinição `0`, a alteração da velocidade de movimento, por isso `-0.25` é 25 por cento mais lento), `sprint` (booleano, predefinição `true`, `false` impede de correr), `jump` (booleano, predefinição `true`, `false` impede de saltar), `exhaustion` (um número a partir de 0, predefinição `0`, exaustão extra de fome por segundo), `effects` (uma lista dos mesmos objetos que os efeitos de comida aceitam, mantida enquanto o jogador está no escalão e renovada a cada 2 segundos, com partículas ocultas) `color` (uma cor hexadecimal, como `FF8800`, predefinição `FFFFFF`, a cor da barra de peso enquanto o jogador está no escalão), e `message` (texto ou uma chave de idioma, mostrado na barra de ação quando o jogador entra no escalão).

O que o jogador vê: com `tooltip` definido como `true`, a descrição de um item termina com uma linha cinzenta com o peso, mais o peso da pilha inteira quando há mais do que um, e um contentor transportado acrescenta uma linha com o peso do seu conteúdo. `hud` aceita `show` (`never`, `tiers` ou `always`, predefinição `tiers`, que só mostra a barra quando o primeiro escalão é atingido) e `inventory` (booleano, predefinição `true`, uma linha com o total e o limite por baixo da janela do inventário). `anchor` escolhe onde a barra fica: `hotbar` (predefinição, à direita da barra de atalhos), `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` ou `bottom_right`. `x` e `y` (números inteiros, predefinição `0`) deslocam-na depois em píxeis da GUI, `x` para a direita e `y` para baixo; nada é limitado, por isso uma barra movida para fora do ecrã não se vê. A barra fica cheia em `limit` vezes `hardLimit` (em `limit` sem `hardLimit`) e toma a `color` do escalão atual. Nada disto é desenhado enquanto a opção de configuração `vanillaClients` for `true`.

| Chave           | Tipo     | Predefinição | O que faz                                                                                                                              |
| --------------- | -------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------- |
| `hud.actionBar` | booleano | `false`      | `true`: sempre que um jogador passa para um novo escalão, a barra de ação mostra o seu peso, limite, escalão e velocidade de movimento |

`hardLimit` recusa itens que levariam o jogador para além de `limit` vezes `hardLimit`. Com `pickup` ou `both`, o jogador apanha de uma pilha largada apenas o que cabe, o resto fica no chão, e a barra de ação indica que está pesado de mais. Com `take` ou `both`, um clique que levasse o jogador além do teto é recusado e nada se move: tirar de um baú ou de outro contentor, a saída de uma mesa de criação ou de uma fornalha, ou um contentor transportado aberto (na proporção de `containerFactor`, por isso nunca com `1`). Um clique esquerdo ou shift-clique pesa a pilha inteira, um clique direito metade dela arredondada por excesso, e a barra de ação indica que está demasiado pesado. Não verificado: um shift-clique na saída de uma mesa de criação pesa só a primeira criação, e um slot de outro mod que substitui `mayPickup` sem chamar o original, como o `SlotItemHandler` do Forge usado por muitos blocos de armazenamento modificados. `stackBudget` define o tamanho máximo da pilha de cada item como `stackBudget` dividido pelo peso dele, arredondado para baixo, nunca abaixo de `stackBudgetMin` e nunca acima do tamanho máximo próprio do item. Um item com vários pesos de metadados usa o mais pesado; itens com durabilidade, itens que já empilham de 1 em 1 e itens de peso 0 mantêm o tamanho máximo da pilha. Os comandos `/give` e outros recusam então uma quantidade acima do novo tamanho máximo da pilha.

O que conta como transportado: o inventário principal e a barra de atalhos, a mão secundária, a pilha no cursor, os slots de armadura e Curios (vezes `wornFactor`), um bloco transportado com a funcionalidade de transporte do RDPL, e os contentores transportados conforme `countContents` permite. Um baú aberto, o baú do End e os itens no chão não contam. `countContents` aceita `none` (só o próprio item contentor), `rdpl` (bolsas e itens contentores do RDPL) ou `all` (também qualquer outro item transportado que tenha itens dentro, como uma shulker box ou a mochila de outro mod, através de um item handler ou dos dados de entidade de bloco do item com uma lista `Items`, aninhado até 3 níveis). `containerFactor` define a parte do conteúdo de um contentor que conta.

Os valores são guardados em milésimos. O total é atualizado ao apanhar, deitar fora, criar, fundir, usar, colocar, abrir e fechar um contentor, ao entrar, ao renascer, ao mudar de dimensão e nos progressos, e é verificado também a cada meio segundo. Um valor inválido regista um erro que nomeia o ficheiro e é ignorado. Os operadores podem ler o total de um jogador com `/rdplserver weight [player]`. A velocidade é um modificador de atributo e não precisa de mod no cliente, por isso os pesos funcionam com clientes vanilla.

## Receitas de fornalha e combustíveis

*fabrico, saque e comércio*

`<namespace>/furnace/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Adiciona e remove receitas de fornalha. Uma remoção retira também as receitas correspondentes do alto-forno, do fumeiro e da fogueira, já que o 1.12.2 guardava todas as receitas de cozedura na única lista da fornalha; uma adição é apenas uma receita de fornalha.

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

| Chave        | Obrigatório | Valor          | Predefinição | O que faz                                                                                                                                                     |
| ------------ | ----------- | -------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | sim         | nome de item   | nenhum       | O que entra                                                                                                                                                   |
| `output`     | sim         | nome de item   | nenhum       | O que sai                                                                                                                                                     |
| `count`      | não         | número inteiro | `1`          | Quantos saem                                                                                                                                                  |
| `experience` | não         | número         | `0.0`        | Experiência por item fundido, no máximo um ponto: 1.0 ou mais dá um ponto por cada item retirado, pelo que um `count` de 2 dá dois. O minério de ferro dá 0.7 |
| `time`       | não         | int, ticks     | `200`        | Duração de uma cozedura, no mínimo 1                                                                                                                          |

Uma adição cuja entrada algo já funde é ignorada e o registo indica a receita que está no caminho, como o 1.12.2 faz; remove essa receita no mesmo ficheiro ou num anterior para a substituir. A exceção é uma adição com a mesma entrada e saída de uma receita existente e um `time` diferente de 200, que apenas define o tempo dessa receita. Os visualizadores de receitas e as fornalhas de mods que leem o tempo próprio de uma receita continuam a ver o tempo antigo.

As entradas em `remove` são ou um nome de item simples, que remove todas as receitas que o produzem, ou um objeto com `input`, `result` ou ambos para restringir. Uma remoção que não indique nenhum dos dois é ignorada e o registo avisa.

`fuel_conversions` é uma lista de regras para o espaço de combustível: quando uma fornalha termina de fundir um `smelted` com `fuel` nesse espaço, todo o conteúdo do espaço é substituído por um único item `leaves`, tal como uma esponja molhada com um balde vazio deixa um balde de água. Vence a regra posterior. Os altos-fornos e os fumadores fazem o mesmo.

| Chave     | Obrigatório | Valor                         | Predefinição | O que faz                                                                                                                                       |
| --------- | ----------- | ----------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `smelted` | sim         | nome de item, nome `#` ou `*` | nenhum       | O que tem de ser cozido                                                                                                                         |
| `fuel`    | sim         | nome de item, nome `#` ou `*` | nenhum       | O que tem de estar na ranhura de combustível                                                                                                    |
| `leaves`  | sim         | nome de item                  | nenhum       | O que o espaço de combustível passa a ter. NBT entre chavetas pode seguir o nome; NBT que não se consegue analisar é registado em cada fundição |

Os ficheiros aplicam-se pela ordem de carregamento, com as remoções de cada ficheiro antes das suas adições. Uma remoção num ficheiro posterior retira, por isso, também uma adição que um ficheiro anterior fez, mas nunca alcança uma adição que vem depois dela. Uma adição conta como receita de fornalha do mod a que o seu resultado pertence, pelo que `blockFurnaceRecipes` e `blockedFurnaceMods` a bloqueiam como a qualquer outra.

`<namespace>/fuels/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "tag": "forge:gems/ruby", "burnTime": 800 }
  ]
}
```

| Chave      | Obrigatório | Valor                 | Predefinição | O que faz                      |
| ---------- | ----------- | --------------------- | ------------ | ------------------------------ |
| `item`     | um dos dois | nome de item          | nenhum       | O item que arde                |
| `tag`      | um dos dois | id de tag             | nenhum       | Tudo o que está nessa tag arde |
| `burnTime` | sim         | número inteiro, ticks | `0`          | O carvão é 1600, uma tábua 300 |

## Remoções de receitas

*fabrico, saque e comércio*

`<namespace>/recipe_removals/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Apaga receitas. Uma receita sai quando qualquer um dos seletores lhe corresponde, ou, com `match` a `all`, quando lhe correspondem todas as chaves que o ficheiro indica.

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

Com `match` a `all`, um ficheiro remove só as receitas que cumprem todas as chaves que indica. Este remove os arcos que levam fio:

```json
{
  "match": "all",
  "outputs": ["minecraft:bow"],
  "inputs": ["minecraft:string"]
}
```

Com `match` a `all`, os `types` indicados são os tipos em que as outras chaves são avaliadas. Este remove as receitas nomeadas, seja de que tipo forem:

```json
{
  "match": "all",
  "types": ["*"],
  "names": ["minecraft:iron_ingot_from_blasting_iron_ore", "minecraft:iron_ingot_from_smelting_iron_ore"]
}
```

`outputNbt` escolhe uma receita pelo NBT do seu resultado, e `grid` pela disposição em que é fabricada. Este ficheiro remove a receita de tocha com forma:

```json
{
  "grid": { "pattern": ["C", "S"], "key": { "C": "#minecraft:coals", "S": "#forge:rods/wooden" } }
}
```

Este remove as receitas cujo resultado tem a tag:

```json
{
  "outputNbt": "{display:{Name:\"Old Blade\"}}"
}
```

| Chave             | Obrigatório | Valor                  | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ----------------- | ----------- | ---------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`        | não         | lista de textos        | nenhum       | Ids de mods, namespaces de packs ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `includeScripted` | não         | booleano               | `false`      | `true`: este ficheiro também remove as receitas poupadas indicadas abaixo, e avalia cada chave em todos os tipos de receita; `false`: ficam                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `names`           | não         | lista                  | nenhum       | Nomes de receitas a remover. Um `*` no fim corresponde a todos os nomes que começam por esse texto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `namespaces`      | não         | lista                  | nenhum       | Todas as receitas destes namespaces                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `outputs`         | não         | lista de nomes de item | nenhum       | Todas as receitas que fabricam um destes itens. Um nome que começa por `#` é uma tag de item e corresponde a toda a receita cujo resultado está nela                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `inputs`          | não         | lista de nomes de item | nenhum       | Todas as receitas com um ingrediente em que encaixa um destes itens. Um nome que começa por `#` é uma tag de item. `"@tab:building_blocks"` equivale a todos os itens desse separador criativo (`outputs` não o aceita)                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `regex`           | não         | lista de texto         | nenhum       | Uma expressão regular Java que corresponde a qualquer parte do nome da receita (encontrada, não uma correspondência inteira; ancore-a com `^` e `$`), como `minecraft:oak_.*`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `types`           | não         | lista                  | nenhum       | Ids de tipos de receita, como `minecraft:smelting`, nunca o id do serializador, como `minecraft:crafting_shaped`. Todas as receitas destes tipos saem, qualquer que seja o mod que registou o tipo. Um `*` no fim apanha todos os tipos que começam pelo texto antes dele, por isso `create:*` são todos os tipos do Create e `*` sozinho são todos os tipos. Com `match` a `all`, os `types` indicados são os tipos em que as outras chaves são avaliadas. `minecraft:brewing` (receitas de poção e as misturas vanilla) e `minecraft:anvil` (trabalhos de bigorna do pacote) também contam como tipos; `*` e `minecraft:*` nunca chegam a brewing ou anvil, por isso indique esses nomes |
| `groups`          | não         | lista de texto         | nenhum       | Todas as receitas cujo texto `group` seja um destes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `paths`           | não         | lista de caminhos      | nenhum       | Para um tipo de receita cujos ingredientes ou resultados estão em chaves JSON pouco habituais. Cada caminho é uma sequência de chaves separadas por pontos desde o topo do JSON da receita, como `ingredients.0.item` ou `results.0.id`, e é lido por `inputs` e `outputs` quando a receita não tem mais nada para ler. Um caminho que falta numa receita é saltado sem aviso. Um caminho com uma parte vazia é registado e saltado                                                                                                                                                                                                                                                        |
| `match`           | não         | `any` ou `all`         | `any`        | `any`: a receita é selecionada quando qualquer chave indicada lhe corresponde. `all`: só quando lhe correspondem todas as chaves indicadas; dentro de uma chave basta qualquer um dos seus valores. Qualquer outro valor regista um erro e não seleciona nada. Cada ficheiro mantém o seu `match`                                                                                                                                                                                                                                                                                                                                                                                          |
| `outputNbt`       | não         | texto SNBT             | nenhum       | Receitas cujo resultado contém este NBT. Correspondência parcial, por isso o resultado pode ter mais. Funciona sozinha, em receitas de fabrico; com outras chaves ao lado, todas têm de se cumprir                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `grid`            | não         | objeto ou lista        | nenhum       | Receitas fabricadas desta forma. Um objeto com `pattern` e `key` é uma disposição com forma do mesmo tamanho, aceitando-se a forma espelhada, e um espaço é um espaço vazio. Uma lista é uma disposição sem forma com a mesma contagem. Cada célula é um nome de item ou uma tag de item com `#` e tem de ser igual ao que o espaço aceita. Nunca corresponde a entradas de cozedura, poções ou bigorna. Funciona sozinho; com outras chaves ao lado, todas têm de se cumprir                                                                                                                                                                                                              |

`names`, `namespaces`, `regex`, `outputs`, `inputs`, `groups` e `paths` avaliam apenas receitas de fabrico. `types` avalia todos os tipos de receita, pelo id do tipo. Um ficheiro com `includeScripted` avalia todas as chaves em todos os tipos. `outputNbt` e `grid` também são avaliados quando as tags são carregadas. Uma receita que o seletor não consegue ler, como a de outro mod que falha ao ser lida, é ignorada com uma linha no registo e não é selecionada. Quando um tipo de receita não tem nenhum item, tag ou id que o seletor consiga ler, o registo diz uma só vez `Recipe type {} has no item, tag or id a recipe selector can read, so a recipe of it is not selected by inputs or outputs; list paths in the selector to read it`. `inputs` e um seletor que indica uma tag de item só são avaliados depois de as tags serem carregadas, um pouco depois das receitas, por isso essas remoções aparecem na segunda linha do registo, `Removed N more recipe(s) by an item tag or an input, once the tags were bound`. As receitas que um script como o KubeJS cria ficam poupadas, a menos que o ficheiro defina `includeScripted`.

## Trocas de receitas

*fabrico, saque e comércio*

`<namespace>/recipe_swaps/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Troca um item por outro nas receitas de fabrico e de cozedura, sem reescrever cada receita à mão.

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

Um ficheiro que define restos em vez de trocas:

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle" },
    { "ingredient": "minecraft:shears", "mode": "damage", "damage": 2 }
  ]
}
```

| Chave       | Obrigatório                                                                                             | Valor                | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                |
| ----------- | ------------------------------------------------------------------------------------------------------- | -------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | não                                                                                                     | lista de ids de mods | nenhum       | O ficheiro só é lido quando todos estes mods estão carregados                                                                                                                                                                                                                                                                                                                            |
| `swaps`     | sim, a menos que o ficheiro tenha `remainder`, `transfer`, `template`, `edit`, `script` ou `scriptFile` | lista                | nenhum       | As trocas, aplicadas por ordem                                                                                                                                                                                                                                                                                                                                                           |
| `transfer`  | não                                                                                                     | objeto               | nenhum       | Um ficheiro com `transfer` e um objeto `recipes`, e sem `swaps`, faz com que as receitas de fabrico indicadas levem dados da grelha para o resultado, como descrito em Transferência abaixo                                                                                                                                                                                              |
| `remainder` | não                                                                                                     | lista                | nenhum       | Um ficheiro com `remainder` e um objeto `recipes`, e sem `swaps`, define o que as receitas de fabrico indicadas deixam na grelha, no lugar do que deixavam antes; as entradas são descritas abaixo. `recipes` aceita os seletores de [Remoções de receitas](#remoções-de-receitas). As receitas que um script cria só são tocadas quando o ficheiro define `includeScripted` como `true` |

Entradas em `remainder`:

| Chave        | Obrigatório     | Valor                                           | Predefinição     | O que faz                                                                                                                                  |
| ------------ | --------------- | ----------------------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `ingredient` | sim             | nome de item ou nome com `#`                    | nenhum           | O ingrediente consumido a que a entrada se aplica                                                                                          |
| `returns`    | no modo `fixed` | nome de item, `"self"` ou `"none"`              | nenhum           | O que deixa. `"self"` é o mesmo que `reuse` e `"none"` o mesmo que `none`; os dois só contam no modo `fixed`                               |
| `slot`       | não             | int                                             | todos os espaços | O índice da grelha, começando em 0, como nas Regras de fabrico                                                                             |
| `mode`       | não             | `fixed`, `reuse`, `damage`, `none` ou `destroy` | `fixed`          | `fixed` deixa `returns`; `reuse` deixa o próprio ingrediente; `damage` deixa-o danificado; `none` e `destroy` deixam ambos a ranhura vazia |
| `amount`     | não             | int                                             | `1`              | Quantos são devolvidos, nos modos `fixed`, `reuse` e `damage`                                                                              |
| `damage`     | não             | int                                             | `1`              | Dano acrescentado no modo `damage`. Um item que passa do seu máximo parte-se, e um sem durabilidade não muda                               |
| `nbt`        | não             | texto SNBT                                      | nenhum           | Fundido no NBT do que é devolvido                                                                                                          |

Entradas em `swaps`:

| Chave      | Obrigatório | Valor                     | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ---------- | ----------- | ------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | sim         | objeto                    | nenhum       | O que é substituído: `names` (um `*` no fim apanha todo o nome que começa por esse texto), `namespaces` e `tags`, as chaves de [Blocos e itens desativados](#blocos-e-itens-desativados)                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `to`       | sim         | nome de item ou `#tag`    | nenhum       | O que ocupa o lugar, como `minecraft:iron_ingot`, ou uma tag de itens escrita com `#`, como `#c:ingots/iron`. Com uma tag, cada posição de uma receita que tem um item substituído passa a ser essa tag, por isso qualquer membro é aceite. Uma tag não pode ser o que uma receita produz: quando `output` ou um caminho de resultado substituiria um resultado pela tag, o resultado fica como está e o log diz isso. Um `to` que não é um nome válido de item ou tag salta a entrada, e também a salta uma tag que não existe                                                                                                                            |
| `output`   | não         | booleano                  | `false`      | `true`: substitui também `from` quando é o que uma receita produz. A quantidade mantém-se e o NBT do resultado antigo é descartado. `false`: `from` só é substituído quando é um ingrediente                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `recipes`  | não         | objeto                    | cada receita | Limita a troca às receitas que o seu seletor escolhe, com as mesmas chaves e `match` de [Remoções de receitas](#remoções-de-receitas). `recipes.types` é o id do tipo de receita, como `minecraft:smelting`. Um âmbito que indica `types` abrange também as receitas desses tipos, pesquisadas pelo seu JSON. Uma entrada com `recipes` deixa as receitas de cozedura em paz, a menos que o seu âmbito indique o tipo delas. As trocas de poções e de bigorna só se fazem quando `recipes.types` as nomeia                                                                                                                                                 |
| `types`    | não         | lista de tipos de receita | nenhum       | Tipos de receita que a troca também alcança, pelo texto `type` do JSON da receita, como `minecraft:smoking` ou o tipo próprio de um mod. Um `*` no fim apanha todo o tipo que começa pelo texto antes dele, por isso `create:*` são todos os tipos do Create e `*` sozinho são todos os tipos. Um `*` em qualquer outro sítio, ou um nome que não é válido, é registado e saltado. Uma receita de um tipo listado é pesquisada pelo seu JSON, não interpretada pelo tipo                                                                                                                                                                                   |
| `except`   | não         | objeto                    | nenhum       | Deixa de fora as receitas que seleciona. Aceita as mesmas chaves e `match` que `recipes`, incluindo `types`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `to` + NBT | não         | texto                     | nenhum       | `to` pode levar NBT a seguir ao nome, como `mod:sword{Tier:2}`. Um espaço trocado aceita então apenas itens com esse NBT, e um resultado trocado leva-o. O 1.12.2 não mexe nas entradas de fornalha com ele. No 1.21.1 e no 26.x cada componente tem de ser exatamente igual                                                                                                                                                                                                                                                                                                                                                                               |
| `paths`    | não         | lista de caminhos         | nenhum       | Precisa de `types`. Limita a pesquisa nas receitas desses tipos a estes sítios, cada um um caminho com pontos desde o topo do JSON da receita, como `ingredients.0.item` ou `results.0.id`. Um caminho que falta numa receita é saltado em silêncio. Um caminho com uma parte vazia é registado e saltado. Caminhos sem `types` são registados como `has paths but no types, ignoring its paths`. Um caminho que tem `result` ou `output` em alguma das suas partes é tratado como resultado e é substituído mesmo quando `output` é `false`. Omitido, cada parte da receita é pesquisada, e as partes cuja chave tem `result` ou `output` seguem `output` |

Uma receita cuja forma trocada já não é interpretada fica como estava, e o registo diz `Left <recipe> alone, its swapped form does not parse`. O limite `recipes` e `except` de uma troca lê todas as chaves de [Remoções de receitas](#remoções-de-receitas). Os `types` de uma troca, como os `types` do topo de um ficheiro de reescrita, são comparados com o texto `type` do JSON da receita, como `minecraft:crafting_shaped`, enquanto os `types` dentro de `recipes` ou `except` são o id do tipo de receita, como `minecraft:smelting`.

Um slot que aceita só itens `from` passa a `to`. Um slot que aceita também outros itens mantém-nos e aceita `to` também, mas perde a sua tag, por isso um item acrescentado a essa tag mais tarde não é apanhado ali. Um item `from` chega a um slot escrito como tag que o contém, e uma tag `from` chega a um slot que nomeia um dos seus itens.

Um `to` escrito como `#tag` é uma troca de tag, não uma troca de item. Cada posição que tinha um item substituído passa a ter a tag em vez dele, e uma posição que tinha também outros itens mantém-nos e recebe a tag acrescentada. Uma posição que já está escrita como tag fica como está, e o log diz isso.

A preparação e o trabalho de bigorna só são tocados quando `recipes.types` nomeia `minecraft:brewing` ou `minecraft:anvil`, e `output` troca então também os seus resultados. As misturas de poções ficam como estão.

Um `to` que o próprio `from` também inclui é mantido: os outros itens de `from` são trocados, e um slot que só contém `to` fica como está. Um ingrediente de cozedura não é trocado quando `to` já é o ingrediente de outra receita do mesmo tipo (fundição, alto-forno, fumador ou fogueira), e o registo nomeia essa receita.

As trocas reescrevem os ficheiros de receitas ao carregar, por isso correm de novo a cada `/reload`. A remoção e o bloqueio de receitas julgam uma receita pelo que fazia antes da troca, como no 1.12.2; [Blocos e itens desativados](#blocos-e-itens-desativados), os [ficheiros da fornalha](#receitas-de-fornalha-e-combustíveis) e os [bloqueios de receitas](#bloqueios-de-receitas) veem a receita já trocada.

São reescritas as receitas de fabrico e de cozedura, e toda a receita de um tipo nomeado em `types`, e as de poções e de bigorna quando nomeadas. Uma receita de outro tipo que nomeie um item trocado fica como está, e o registo indica o seu tipo uma vez, com um exemplo de receita. O registo resume depois: `Replaced N ingredient(s) and N result(s) in N recipe(s)`, e `Left N recipe(s) alone` quando sobrou alguma. As receitas feitas por um mod de scripts não são reescritas, e o registo di-lo.

Transferência: um ficheiro que faz o resultado manter os dados de um ingrediente e tirar partes de outro:

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| Chave    | Obrigatório | Valor                                     | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                |
| -------- | ----------- | ----------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `from`   | sim         | `armor`, `tool`, `weapon`, item ou `#tag` | nenhum       | O ingrediente cujos dados o resultado mantém inteiros, incluindo o dano. `armor`, `tool` e `weapon` correspondem pelo tipo de item; um nome de item ou uma tag `#` de itens corresponde a esse                                                                                                                           |
| `source` | sim         | `book`, item ou `#tag`                    | nenhum       | O ingrediente de onde vêm as partes de `take`. `book` é um livro encantado, cujos encantamentos guardados contam como os seus encantamentos                                                                                                                                                                              |
| `take`   | sim         | lista                                     | nenhum       | As partes tiradas de `source`: `enchantments` juntam-se ao resultado, ganhando o nível mais alto, e um encantamento que o resultado não aceita ou que colide com um que ele já tem fica de fora, como numa bigorna; `name` define o nome personalizado; `damage` define o dano; `nbt` junta as tags NBT da raiz da pilha |

A primeira correspondência na grelha é usada para cada uma, e os dois têm de ser ranhuras diferentes. Só uma receita de fabrico simples, com forma ou sem forma, aceita uma transferência; qualquer outro tipo de receita é saltado e o registo diz isso. A pré-visualização da ranhura de resultado, um clique normal e um shift-clique dão todos o mesmo resultado, e um cliente vanilla vê-o através da atualização da ranhura. O registo resume: `Gave N crafting recipe(s) a transfer`.

Reescritas de receitas: um ficheiro em `recipe_swaps` que tem `template`, `edit`, `script` ou qualquer um deles juntos, e não precisa de `swaps`, muda as receitas pelo seu JSON. Abrange as receitas que o seu limite `recipes` e a sua lista `types` nomeiam, e quando se dão os dois uma receita tem de casar com ambos.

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

| Chave          | Obrigatório          | Valor         | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| -------------- | -------------------- | ------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`     | não                  | lista de mods | nenhum       | O ficheiro só é lido quando todos estes mods estão carregados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `recipes`      | um deste e `types`   | objeto        | nenhum       | As receitas a que se aplica, com as mesmas chaves e `match` de [Remoções de receitas](#remoções-de-receitas): `names` (um `*` no fim apanha todo o nome que começa por esse texto), `namespaces`, `regex`, `outputs`, `inputs`, `groups`, `types` e `paths`. `types` aqui é o id do tipo de receita, enquanto o `types` do ficheiro, abaixo, é o texto `type` do JSON da receita. Um `regex` que não é válido é registado e o ficheiro é saltado                                                                                                                                                          |
| `types`        | um deste e `recipes` | lista         | nenhum       | O texto `type` do JSON das receitas, com um `*` no fim para um prefixo, como em `types` de uma troca                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `template`     | não                  | objeto        | nenhum       | A receita passa a ser este objeto. Em cada texto, `{path}` é substituído pelo que a receita antiga tem nesse caminho com pontos, como `{result.id}` ou `{ingredients.0.item}`. Um texto que é só um marcador toma o valor tal como está, seja um número, texto, objeto ou lista. Um marcador dentro de um texto mais longo precisa de um único valor, senão a receita fica como está e o log diz porquê. Um caminho que a receita antiga não tem deixa a receita como está. Um `template` que não é um objeto é registado e ignorado. As condições da receita mantêm-se quando o template não tem nenhuma |
| `edit`         | não                  | lista         | nenhum       | Alterações feitas à receita, por ordem. Ver abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `script`       | não                  | texto         | nenhum       | JavaScript que altera cada receita correspondente, ver abaixo. Não junto com `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `scriptFile`   | não                  | caminho       | nenhum       | O mesmo, como caminho sob `scripts/` no mesmo namespace, terminado em `.js`, ver [Scripts](09-control-1.md#scripts)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `before_swaps` | não                  | booleano      | `false`      | `true`: a reescrita corre antes das trocas de itens. `false`: depois delas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

| Chave de `edit` | Obrigatório            | Valor              | Predefinição | O que faz                                                                                                                                                                                                                      |
| --------------- | ---------------------- | ------------------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `op`            | sim                    | texto              | nenhum       | `set` põe `value` em `path`, acrescentando-o quando falta, desde que a parte acima dele exista. `replace` põe `value` em `path` e precisa de o caminho existir. `multiply` multiplica o número em `path` por `by`              |
| `path`          | sim                    | caminho com pontos | nenhum       | Onde no JSON da receita, como `cookingtime`, `result.count` ou `ingredients.0.item`. Um caminho com uma parte vazia é registado e a alteração é saltada                                                                        |
| `value`         | para `set` e `replace` | qualquer JSON      | nenhum       | O que pôr ali. Um `value` em falta é registado e a alteração é saltada                                                                                                                                                         |
| `by`            | para `multiply`        | número             | nenhum       | O fator. Um `by` em falta ou que não é numérico é registado e a alteração é saltada                                                                                                                                            |
| `round`         | não                    | texto              | `nearest`    | Para `multiply` num número inteiro: `nearest`, `down` ou `up`. Um número positivo nunca arredonda para 0, passa a 1. Um número escrito com ponto decimal continua decimal. Qualquer outro valor é registado e usa-se `nearest` |

Um script de reescrita corre uma vez por cada receita correspondente, depois da lista `edit` e do `template` do ficheiro. O script tem de avaliar para uma função, por isso envolve-o em parênteses como no exemplo. A função recebe o JSON da receita como texto, mais nada, e devolve texto JSON ou um objeto, que passa a ser a receita. Uma receita mantém-se como estava antes do script quando a função devolve null ou nada, devolve algo que não é um objeto JSON, devolve uma receita que não é interpretada, ou falha. Um script que falha ou demora mais de 50 ms não é chamado outra vez até ao próximo reload, por isso as outras receitas desse ficheiro ficam como estavam. O log regista cada caso uma vez por ficheiro e por reload: `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, com `<why>` a ser `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` ou `returned a recipe that does not parse`. Um ficheiro com `script` e `scriptFile` juntos é registado como `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both`; a sua lista `edit` e o `template` continuam a aplicar-se.

Uma alteração que não pode aplicar-se, porque o caminho falta para `replace` ou `multiply` ou o número não é um número, deixa essa receita como está, e o log diz qual. Uma receita cuja forma reescrita não é interpretada fica como estava, e o log diz `Left <recipe> alone, its rewritten form from <file> does not parse`. Uma alteração com um `op` diferente destes três, ou sem `path`, é registada e saltada. O log resume com `Edited N recipe(s) and rewrote N recipe(s) from a template`. Um ficheiro em `recipe_swaps` que não tem `swaps`, `template`, `edit`, `remainder` nem `transfer` é registado como sem lista de trocas. Pôr `swaps` a `false` na configuração `recipes` desliga as reescritas junto com as trocas. As receitas feitas por um mod de scripts não são reescritas, e o log diz isso.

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
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#forge:ingots/copper"],
  "regex": ["^tconstruct:.*_pickaxe$"]
}
```

| Chave                       | Obrigatório | Valor                   | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| --------------------------- | ----------- | ----------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancement`               | não         | `namespace:path`        | nenhum       | O progresso de que o jogador precisa para que estas receitas funcionem. Um bloqueio precisa dele ou de uma condição de equipa ou pontuação (`team`, ou `objective` com `scoreAtLeast`); com ambos definidos, o jogador precisa de ambos. Um ficheiro com nenhum deles é ignorado e o registo avisa                                                                                                                                                     |
| `team`, `notTeam`           | não         | texto ou lista          | nenhum       | A equipa do quadro de pontuação em que o jogador tem de estar (uma delas, numa lista), ou em que não pode estar. `anyTeam` (`true`) exige que o jogador esteja numa equipa qualquer, e `tag` exige todas as etiquetas do quadro dadas, definidas com `/tag`, para que uma fase de `RdplApi` possa abrir o bloqueio                                                                                                                                     |
| `scoreOf`                   | não         | `player` ou `team`      | `player`     | De quem é a linha que `objective` lê: a do próprio jogador, ou a linha da equipa do jogador, que é onde os ficheiros de pontuação escrevem os totais das equipas                                                                                                                                                                                                                                                                                       |
| `anyTeam`, `tag`            | não         | booleano, lista         | nenhum       | Ver a linha de `team`                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `objective`, `scoreAtLeast` | não         | texto, número inteiro   | nenhum       | A pontuação do jogador no objetivo tem de ser pelo menos esta. São precisos os dois                                                                                                                                                                                                                                                                                                                                                                    |
| `dietAtLeast`               | não         | inteiro, 1 ou mais      | nenhum       | As refeições memorizadas do jogador têm pelo menos este número de alimentos diferentes, ou, com `dietCount` `lifetime`, todos os alimentos que o jogador alguma vez comeu. Precisa de um ficheiro Food variety, ou nunca é cumprido                                                                                                                                                                                                                    |
| `dietCount`                 | não         | `memory`, `lifetime`    | `memory`     | O que `dietAtLeast` conta: as refeições memorizadas, ou cada alimento diferente que o jogador alguma vez comeu                                                                                                                                                                                                                                                                                                                                         |
| `data`                      | não         | objeto ou lista         | nenhum       | Verificações de dados sincronizados que o jogador tem de cumprir, escritas como o `data` de um portal de geração. Todas as verificações têm de se cumprir. Qualquer um de `data`, `worn` e `gate` também conta como uma condição para um bloqueio sem `advancement`                                                                                                                                                                                    |
| `worn`                      | não         | nome de item            | nenhum       | Um item que o jogador tem de vestir num slot de armadura, ou num slot de Curios quando o Curios está instalado                                                                                                                                                                                                                                                                                                                                         |
| `gate`                      | não         | id de portão            | nenhum       | Um [portão](06-the-world-1.md#passagens) que o jogador tem de ter desbloqueado. Um portão que nada define nunca abre                                                                                                                                                                                                                                                                                                                                   |
| `names`                     | não         | lista                   | nenhum       | Nomes de receitas a reter. Um `*` no fim corresponde a todos os nomes que começam por esse texto, como `thermalfoundation:*`. Um `*` sozinho corresponde a todas as receitas                                                                                                                                                                                                                                                                           |
| `namespaces`                | não         | lista                   | nenhum       | Todas as receitas destes namespaces                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `outputs`                   | não         | lista de nomes de item  | nenhum       | Todas as receitas que fabricam um destes itens. Um nome que começa por `#` é uma tag de item e corresponde a toda a receita cujo resultado está nela                                                                                                                                                                                                                                                                                                   |
| `inputs`                    | não         | lista de nomes de itens | nenhum       | Toda a receita com um ingrediente em que encaixe um destes itens. Um nome que começa por `#` é uma tag de item. `"@tab:building_blocks"` representa cada item desse separador criativo. `*` corresponde a todas as receitas                                                                                                                                                                                                                            |
| `groups`                    | não         | lista de texto          | nenhum       | Todas as receitas cujo texto `group` seja um destes                                                                                                                                                                                                                                                                                                                                                                                                    |
| `regex`                     | não         | lista de texto          | nenhum       | Uma expressão regular Java que corresponde a qualquer parte do nome da receita (encontrada, não uma correspondência inteira; ancore-a com `^` e `$`)                                                                                                                                                                                                                                                                                                   |
| `types`                     | não         | lista                   | nenhum       | Ids de tipos de receita, como `minecraft:smelting`, com um `*` no fim para um prefixo, como em [Remoções de receitas](#remoções-de-receitas)                                                                                                                                                                                                                                                                                                           |
| `paths`                     | não         | lista de caminhos       | nenhum       | Para um tipo de receita cujos ingredientes ou resultados estão em chaves JSON pouco habituais, como em [Remoções de receitas](#remoções-de-receitas)                                                                                                                                                                                                                                                                                                   |
| `match`                     | não         | `any` ou `all`          | `any`        | `any`: o bloqueio aplica-se à receita quando qualquer chave indicada lhe corresponde. `all`: só quando lhe correspondem todas as chaves indicadas; dentro de uma chave basta qualquer um dos seus valores. Qualquer outro valor regista um erro e não seleciona nada                                                                                                                                                                                   |
| `message`                   | não         | texto ou `card:<id>`    | nenhum       | Mostrado acima da barra de atalhos a um jogador cujo fabrico este bloqueio impede. `card:<id>` mostra esse cartão em vez disso. No máximo uma vez a cada 2 segundos por jogador e ficheiro. Um bloqueio sem ele impede em silêncio, como antes                                                                                                                                                                                                         |
| `tooltip`                   | não         | texto                   | nenhum       | Uma linha acrescentada à dica de ferramenta de um item que este ficheiro seleciona através de `outputs`, enquanto o jogador não cumprir o bloqueio. Os bloqueios que selecionam por `names`, `namespaces`, `regex`, `types`, `inputs` ou `groups` não mostram dica, já que uma dica conhece o item, não a receita. Com `match` a `all`, um bloqueio que indica `outputs` com outra chave também não mostra nenhuma, embora o fabrico continue impedido |

Um jogador sem o progresso vê vazia a casa de resultado de uma receita correspondente, na mesa de trabalho, na grelha 2x2 do inventário e quando o livro de receitas preenche a grelha; quem o tem fabrica como de costume. Os fornos, as bigornas e os fabricadores automáticos não são retidos. Vários ficheiros acumulam-se, e uma receita que corresponde a dois ficheiros exige os dois progressos. Um ficheiro que não seleciona nenhuma receita é ignorado e o registo avisa.

## Regras de fabrico

*fabrico, saque e comércio*

`<namespace>/craft_rules/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Altera o que certas receitas de fabrico com nome fabricam, o que deixam na grelha e quem as pode fabricar, por jogador.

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

Uma regra pode correr um script sozinha, e `when` também pode ter um. Aqui o script de `when` recebe um argumento `rank`, e o script do resultado inclui primeiro um ficheiro partilhado:

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "scriptFile": "scripts/smith_only.js", "args": { "rank": 2 } },
  "scriptFile": "scripts/rune_craft.js",
  "include": ["scripts/rune_common.js"]
}
```

| Chave             | Obrigatório | Valor                                  | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ----------------- | ----------- | -------------------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | não         | lista de textos                        | nenhum       | Ids de mods, namespaces de packs ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `recipes`         | sim         | objeto                                 | nenhum       | As receitas de fabrico abrangidas pela regra, com as mesmas chaves e o mesmo `match` de [Remoções de receitas](#remoções-de-receitas). Um ficheiro que não seleciona receita nenhuma é ignorado e o registo diz isso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `when`            | não         | objeto                                 | nenhum       | O que o fabricador tem de cumprir, todas as chaves indicadas: as mesmas condições de jogador de [Bloqueios de receitas](#bloqueios-de-receitas) (`tag`, `objective` com `scoreAtLeast`, `gate` e as restantes), mais `advancement` e `dimensions` (um nome como `minecraft:the_nether`, ou uma lista, em que basta um)                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `includeScripted` | não         | booleano                               | `false`      | `true`: este ficheiro também alcança receitas que os scripts acrescentam tarde. `false`: deixa-as em paz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `result`          | não         | objeto                                 | nenhum       | Alterações ao resultado: `count` (1 ou mais, nunca acima do limite da pilha), `copy` (uma lista de `damage`, `enchantments`, `name`, `nbt`) com `from` (o ingrediente de onde vêm: `armor`, `tool`, `weapon`, `book`, um item ou um nome `#` do dicionário de minérios, como `transfer` em [Trocas de receitas](#trocas-de-receitas)), e `set` (NBT em texto, fundido no resultado)                                                                                                                                                                                                                                                                                                                                                     |
| `remainders`      | não         | objeto                                 | nenhum       | O que um ingrediente deixa na grelha. Pode ser um objeto, cada chave um nome de item ou uma tag `#` de item e cada valor o item que fica para trás, ou uma lista de entradas com um `ingredient`, um item `returns` e `slot`, `mode`, `amount`, `damage` e `nbt` opcionais, como descreve a tabela depois das regras. `slot` é o índice da grelha a partir de 0, linha a linha, o índice de slot do próprio inventário de fabrico: 0 a 8 numa mesa de fabrico e 0 a 3 na grelha 2x2 do inventário, pelo que o slot 5 não existe aí. A entrada então aplica-se só a esse slot. Sem `slot` aplica-se a todos os slots. Um slot fora da grelha em que se está a fabricar regista uma linha com a regra e o slot, e essa entrada é ignorada |
| `ingredients`     | não         | lista de objetos                       | nenhum       | O que a grelha tem de conter para a receita corresponder. Cada entrada precisa de pelo menos uma pilha que corresponda, e todas têm de se verificar. Caso contrário, a receita não corresponde a ninguém, automação incluída, e não aparece nenhum texto de `deny`. As chaves de cada entrada estão na tabela a seguir às regras                                                                                                                                                                                                                                                                                                                                                                                                        |
| `hideInViewer`    | não         | booleano                               | `false`      | `true`: as receitas que este ficheiro abrange ficam escondidas no JEI a um jogador cujo `when` falha, e voltam a aparecer quando for cumprido. `false`: continuam listadas. Um `script` em `when` não pode ser avaliado antes de uma criação, pelo que não esconde nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `hide`            | não         | booleano                               | `false`      | `true`: o mesmo, e os itens que essas receitas fabricam também ficam escondidos, no JEI e nos separadores criativos. `false`: os itens continuam listados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `tooltip`         | não         | texto                                  | nenhum       | Uma linha acrescentada à descrição de um item que este ficheiro seleciona através de `outputs`, enquanto o jogador está fora de `dimensions` ou não cumpre a equipa ou uma pontuação que o cliente conhece. As outras chaves de `when` não mostram nenhuma linha                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `deny`            | não         | texto                                  | nenhum       | Mostrado acima da barra de atalhos a um jogador cujo `when` falha, no máximo uma vez a cada 2 segundos por jogador e ficheiro. `card:<id>` mostra essa carta em vez disso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `script`          | não         | texto                                  | nenhum       | Texto de script em linha, no lugar de `scriptFile`, nunca os dois. Corre e devolve da mesma forma que `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `args`            | não         | objeto                                 | nenhum       | Os valores que o script lê como `args`. Um valor que não seja um objeto é registado e ignorado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `include`         | não         | `scripts/<nome>.js` ou uma lista deles | nenhum       | Ficheiros de script que correm primeiro, no mesmo âmbito que o script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `scriptFile`      | não         | `scripts/<nome>.js`                    | nenhum       | Um script executado para um jogador que cumpre `when`. Vê `rdpl`, `player`, `result` (uma cópia da pilha do resultado) e `inputs` (as pilhas da grelha, uma lista de cópias). Devolver uma pilha de itens faz dela o resultado, devolver `"cancel"` deixa a ranhura de resultado vazia, e qualquer outra coisa mantém o resultado e regista um erro                                                                                                                                                                                                                                                                                                                                                                                     |

Uma regra pode ter um script sozinha, ao lado de `recipes`, sem outra chave. Um `when` também aceita um membro `script`, e uma regra de fabrico cujo script devolve `"cancel"` recusa o fabrico. A lista completa do contrato de script está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

Um jogador que falha `when` vê vazia a ranhura de resultado de uma receita correspondente, na mesa de trabalho, na grelha 2x2 do inventário e quando o livro de receitas preenche a grelha, e `deny` aparece; quem cumpre fabrica como de costume. Um clique normal e um shift-clique dão o mesmo resultado, e um cliente vanilla vê-o através da atualização da ranhura. Uma receita que nenhuma regra seleciona fica como está. `result` só funciona numa receita de fabrico simples, com forma ou sem forma; em qualquer outra receita o registo diz qual é e o resultado fica como está, enquanto `when`, `deny`, `remainders` e o script continuam a aplicar-se. Quando várias regras selecionam uma receita, aplicam-se por ordem de ficheiro, e a primeira cujo `when` falha termina a verificação. O fabrico através da grelha de outro mod, do JEI e da automação recebe o resultado e os restos alterados, mas não `when`, `deny` nem o script. Uma mesa de fabrico de outro mod que não usa a atualização da grelha vanilla também salta `when`, `deny` e o script, por isso fabrica a receita para toda a gente. As regras são lidas sempre que o servidor carrega os seus dados: no arranque, em `/reload` e em `/rdplserver reload`. A opção `recipes.swaps` de `config` a `false` desliga a pasta. O registo resume: `Gave N crafting recipe(s) a craft rule`.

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

| Chave        | Obrigatório     | Valor                                           | Predefinição | O que faz                                                                                                                                                                                                                                                                          |
| ------------ | --------------- | ----------------------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | sim             | nome de item ou tag `#` de item                 | nenhum       | O ingrediente a que a entrada se aplica                                                                                                                                                                                                                                            |
| `returns`    | no modo `fixed` | nome de item, `self` ou `none`                  | nenhum       | O que fica na grelha: um item, `self` para reutilizar o ingrediente, ou `none` para nada                                                                                                                                                                                           |
| `slot`       | não             | int, 0 ou mais                                  | nenhum       | A ranhura da grelha, como na linha `remainders` da tabela de regras. Sem ele, todas as ranhuras                                                                                                                                                                                    |
| `mode`       | não             | `fixed`, `reuse`, `damage`, `none` ou `destroy` | `fixed`      | `fixed` deixa `returns` como está. `reuse` devolve o ingrediente. `damage` devolve-o com `damage` retirado à sua durabilidade, e o item parte-se depois da última utilização. `none` e `destroy` não deixam nada. Um modo desconhecido regista um erro no log e conta como `fixed` |
| `amount`     | não             | int, 1 ou mais                                  | `1`          | Quantos ficam                                                                                                                                                                                                                                                                      |
| `damage`     | não             | int, 0 ou mais                                  | `1`          | Quanta durabilidade gasta cada fabrico, no modo `damage`                                                                                                                                                                                                                           |
| `nbt`        | não             | texto SNBT                                      | nenhum       | Fundido no que fica                                                                                                                                                                                                                                                                |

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

| Chave        | Obrigatório | Valor                                | Predefinição | O que faz                                                                           |
| ------------ | ----------- | ------------------------------------ | ------------ | ----------------------------------------------------------------------------------- |
| `ingredient` | sim         | nome de item, tag `#` de item ou `*` | nenhum       | O item que o slot da grelha tem de ter, `*` para qualquer item                      |
| `slot`       | não         | int, 0 ou mais                       | nenhum       | A ranhura da grelha, como em `remainders`                                           |
| `damaged`    | não         | booleano                             | `false`      | `true`: só conta um item danificado                                                 |
| `tag`        | não         | texto SNBT                           | nenhum       | NBT que o item tem de ter                                                           |
| `contains`   | não         | nome de fluido                       | nenhum       | Um fluido que o item tem de conter                                                  |
| `count`      | não         | int, 0 ou mais                       | `0`          | A menor quantidade de pilha que conta                                               |
| `consume`    | não         | int, 1 ou mais                       | `1`          | Quantos são consumidos pelo fabrico                                                 |
| `nbtMatch`   | não         | `subset` ou `exact`                  | `subset`     | Como `tag` é comparado com o NBT do item, como subconjunto ou correspondência exata |

## Geradores

*fabrico, saque e comércio*

`<namespace>/for_each/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Um gerador escreve ficheiros do pack a partir de um modelo, uma vez por cada item, bloco, entidade, valor ou receita que corresponda, pelo que uma família de lingotes precisa de um ficheiro em vez de uma dúzia. O primeiro exemplo cria um item de pó, a sua receita e o seu modelo para dois lingotes. O segundo cria uma receita a partir de cada receita que o seletor encontra.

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

Um gerador também pode construir os seus ficheiros com um script, em vez de um modelo. O script corre uma vez por correspondência e lê-o como `match`, com as chaves que os marcadores usam, pelo que `{ingot.name}` é `match.name`. Devolve os caminhos e o seu JSON, e `args` e `include` funcionam como em qualquer definição. Um gerador só com script, sem seletor `#` e sem `recipes`, escreve apenas pastas de assets, e `files` pode ser omitido:

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "scriptFile": "scripts/ingot_files.js",
  "args": { "prefix": "mypack" },
  "include": ["scripts/names.js"]
}
```

| Chave                                    | Obrigatório | Valor                                  | Predefinição | O que faz                                                                                                                                                                                                                                                                             |
| ---------------------------------------- | ----------- | -------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                               | não         | lista de textos                        | nenhum       | Ids de mods, namespaces de packs ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                           |
| `for_each`                               | sim         | objeto                                 | nenhum       | O que percorrer, com exatamente um de `items`, `blocks`, `entities`, `values` ou `recipes`, e `as`, o prefixo dos marcadores                                                                                                                                                          |
| `for_each.items`, `.blocks`, `.entities` | não         | lista de textos                        | nenhum       | Os ids a corresponder. Cada entrada é um id, uma expressão regular, `namespace:*` ou, só em `items`, `#namespace:tag` para uma tag de item. Uma entrada `#` em `blocks` ou `entities` regista um erro e é ignorada                                                                    |
| `for_each.values`                        | não         | lista de objetos                       | nenhum       | Uma correspondência por objeto. `{as.<chave>}` lê essa chave do objeto, com pontos para as chaves aninhadas                                                                                                                                                                           |
| `for_each.recipes`                       | não         | seletor de receitas                    | nenhum       | Seleciona receitas com as mesmas chaves das [remoções de receitas](#remoções-de-receitas) e dos [bloqueios de receitas](#bloqueios-de-receitas). Um seletor nunca seleciona uma receita que um gerador fez                                                                            |
| `for_each.as`                            | sim         | texto                                  | nenhum       | O prefixo dos marcadores, `ingot` em `{ingot.id}`                                                                                                                                                                                                                                     |
| `files`                                  | sim         | objeto                                 | nenhum       | Cada chave é um caminho completo no pack e cada valor é o modelo JSON escrito aí. Uma chave que começa por `data/` são dados do servidor, `data/<namespace>/<folder>/<name>.json`; uma chave que começa por `assets/` são dados do cliente, `assets/<namespace>/<folder>/<name>.json` |
| `script`                                 | não         | texto                                  | nenhum       | Texto de script em linha, no lugar de `scriptFile`, nunca os dois. Devolve um objeto de caminho de saída para JSON, como no exemplo acima                                                                                                                                             |
| `args`                                   | não         | objeto                                 | nenhum       | Os valores que o script lê como `args`. Um valor que não seja um objeto é registado e ignorado                                                                                                                                                                                        |
| `include`                                | não         | `scripts/<nome>.js` ou uma lista deles | nenhum       | Ficheiros de script que correm primeiro, no mesmo âmbito que o script                                                                                                                                                                                                                 |
| `scriptFile`                             | não         | caminho                                | nenhum       | Um ficheiro de script, executado da mesma forma que `script`, no lugar dele, nunca os dois. Devolve um objeto de caminho de saída para JSON, como no exemplo acima                                                                                                                    |

Os marcadores são preenchidos em cada valor de texto e em cada chave de objeto, pelo que funcionam em caminhos de ficheiros e em nomes dentro de um modelo.

| Marcador                                                       | Disponível para          | O que contém                                                                                                                                      |
| -------------------------------------------------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `{as.id}`                                                      | itens, blocos, entidades | O id completo, `minecraft:iron_ingot`                                                                                                             |
| `{as.namespace}`, `{as.path}`                                  | itens, blocos, entidades | As duas metades do id                                                                                                                             |
| `{as.name}`                                                    | itens, blocos, entidades | A parte do nome do id                                                                                                                             |
| `{as.<key>}`                                                   | valores                  | Essa chave do objeto, com pontos para as chaves aninhadas                                                                                         |
| `{r.name}`, `{r.id}`, `{r.namespace}`, `{r.path}`, `{r.group}` | receitas                 | O nome da receita, o id, as duas metades do id e o seu grupo. Aqui `r` representa o teu `as`                                                      |
| `{r.result.id}`, `{r.result.count}`                            | receitas                 | O resultado da receita                                                                                                                            |
| `{r.ingredient}`, `{r.ingredients.N}`                          | receitas                 | O primeiro ingrediente, e o ingrediente número `N`. Um ingrediente sai como `namespace:item`, ou como `#namespace:tag` para um ingrediente de tag |

Um marcador desconhecido salta essa correspondência com um erro no registo que o indica; as outras correspondências são escritas na mesma. Uma receita cujo ingrediente é um conjunto de itens sem relação deixa esse campo de fora, pelo que um modelo que o usa salta essa receita.

Os geradores correm em quatro passagens:

| Passagem | Quando corre                                                                               | O que executa                                                                                                                                                |
| -------- | ------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| registry | Quando o mod é construído                                                                  | Geradores que correspondem por id, expressão regular ou `values`. Esta é a única passagem que pode escrever definições em `items/`, `blocks/` ou `entities/` |
| tags     | A cada recarregamento de dados, quando as receitas carregam, antes da passagem de receitas | Geradores com algum seletor `#`. Veem as tags de itens desse recarregamento, incluindo os ficheiros `tags/` do pack                                          |
| recipes  | A cada recarregamento de dados, quando as receitas carregam, depois da passagem de tags    | Geradores com `for_each.recipes`                                                                                                                             |
| assets   | Quando os recursos carregam, só no cliente                                                 | Geradores cujos ficheiros são todos modelos, texturas, blockstates, lang ou sons. Correm de novo em cada recarregamento do cliente                           |

Um gerador de tags ou de receitas que escreva `items/`, `blocks/` ou `entities/` é rejeitado por inteiro: o registo indica o ficheiro e diz que as definições de itens só existem antes dos eventos de registo. Um gerador de registo é o único que pode criar um item, bloco ou entidade novos. Em 1.20.1, uma expressão regular ou `namespace:*` num gerador de registo vê apenas os ids do vanilla, porque a passagem de registo corre quando o mod é construído, antes de os outros mods registarem os seus, pelo que deves nomear os ids de outro mod numa lista. Um gerador só de assets vê os ids de todos os mods.

Todo o tipo de receita é JSON nesta versão, por isso um gerador pode escrever uma receita de qualquer tipo que o jogo conheça, incluindo de outro mod. Um tipo que nada registou falha quando o jogo carrega a receita, e o jogo regista-o como qualquer outra receita que não se consiga ler.

As receitas das passagens de tags e de receitas estão no mesmo recarregamento de dados que as cria, por isso as remoções, trocas e bloqueios de receitas as veem como receitas normais do pack. Os outros ficheiros que essas duas passagens escrevem, um modelo ou uma tabela de saque por exemplo, só têm efeito no recarregamento seguinte. Os ficheiros gerados funcionam como ficheiros normais do pack para remoções, trocas, bloqueios e o resto. Um ficheiro que o pack traz à mão no mesmo caminho ganha, e o registo diz isso. `/rdplserver dump generated` escreve cada ficheiro gerado em `rdpl_generated/` na pasta do servidor, que é a forma mais rápida de verificar um modelo.

Um caminho de script que a passagem não consegue escrever, porque não está em `data/<namespace>/<folder>/<name>.json` nem em `assets/<namespace>/<folder>/<name>.json`, ou porque a sua pasta não é lida nessa passagem, é registado e só esse caminho é ignorado; os outros caminhos continuam a ser escritos.

`/reload` e `/rdplserver reload` voltam a correr os geradores, logo a seguir à leitura dos packs, e um recarregamento do cliente volta a correr a passagem de assets. Uma alteração ao resultado em `items/`, `blocks/` ou `entities/` precisa de um reinício, e a linha do registo `Generators reload: <n> file(s) differ from startup, restart needed` diz quantos ficheiros; quando nenhum desses mudou, a linha diz `Generators reload: <n> file(s) differ from startup`. Mais duas linhas em `logs/rdpl.log` mostram o que correu: `Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped` e `Generators <file id>: for_each.recipes matched <n>`.

## Dicas de ferramenta

*itens, blocos e encantamentos*

`<namespace>/tooltips/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Cada linha é uma chave de idioma quando os ficheiros de idioma carregados a têm, e texto simples caso contrário. As linhas de um item entram no fim, a cinzento; as de um encantamento ficam logo abaixo do nome, tanto num livro encantado como num item encantado. `content.tooltips` na configuração desliga a pasta.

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

| Chave          | Obrigatório | Valor            | Predefinição | O que faz                                            |
| -------------- | ----------- | ---------------- | ------------ | ---------------------------------------------------- |
| `items`        | não         | lista de objetos | nenhum       | Linhas adicionadas a itens e blocos                  |
| `enchantments` | não         | lista de objetos | nenhum       | Linhas adicionadas abaixo do nome de um encantamento |

Uma entrada de `items` ou `enchantments` aceita estas chaves.

| Chave         | Obrigatório                      | Valor                 | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------- | -------------------------------- | --------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | sim, exceto se `food` for `true` | nome de item          | nenhum       | O item, ou o item de um bloco. `#name` corresponde a todos os itens dessa tag de item e `*` corresponde a todos os itens. Só uma entrada em `items` o aceita, e uma entrada mais exata nunca esconde uma geral: cada entrada que corresponde acrescenta as suas linhas                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `food`        | não                              | booleano              | `false`      | Só uma entrada de `items`. `true`: a entrada corresponde só a itens de comida, e `item` pode então ser omitido para corresponder a toda a comida. `false`: `item` sozinho escolhe os itens                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `potion`      | não                              | nome de tipo de poção | nenhum       | Só uma entrada de `items`: as linhas aparecem só numa pilha deste tipo de poção, como `minecraft:strong_healing` ou `minecraft:water`, para que uma garrafa de poção, uma poção de salpico ou um item persistente possam levar linhas por tipo. Se for omitido, a entrada corresponde ao que o seu `item` corresponder. Um nome que não é um tipo de poção salta a entrada e regista-o no log                                                                                                                                                                                                                                                                                                                        |
| `enchantment` | sim                              | nome de encantamento  | nenhum       | O encantamento que recebe as linhas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `lines`       | sim                              | lista de textos       | nenhum       | Chaves de idioma ou texto simples, por ordem. Um item de `items` com `clear` ou `regex` pode deixá-lo de fora                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `shift`       | não                              | booleano              | `false`      | `true`: as linhas só aparecem enquanto o jogador segura Shift, para que um item possa levar uma dica curta e o resto a pedido. `false`: aparecem sempre                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `position`    | não                              | inteiro, 0 ou mais    | nenhum       | Onde vão as linhas. `0` põe-nas logo abaixo do nome do item, ou logo abaixo do nome do encantamento numa entrada de encantamento; `1` põe-nas uma linha mais abaixo. Um número para além do fim da dica acrescenta-as no fim. Sem ele, as linhas de item vão por último e as de encantamento logo a seguir ao nome. Um número negativo é registado no log e a entrada é ignorada                                                                                                                                                                                                                                                                                                                                     |
| `replace`     | não                              | booleano              | `false`      | `true`: a primeira das linhas da entrada ocupa o lugar da linha que já está em `position`, e as seguintes são acrescentadas depois dela. `false`: as linhas são acrescentadas sem remover nada. Precisa de `position`: sem ele o log diz isso e as linhas são acrescentadas no fim. Nada é substituído quando `position` está para além do fim da dica                                                                                                                                                                                                                                                                                                                                                               |
| `when`        | não                              | objeto                | nenhum       | Mostra as linhas só enquanto as verificações se cumprirem. `tag` e `noTag`: tags de estágio, como em [Bloqueios de receitas](#bloqueios-de-receitas). `data`: uma verificação ou uma lista, como em [Dados sincronizados](05-creatures-and-hazards.md#dados-sincronizados). `worn`: um nome de item que o jogador que olha veste num slot de armadura ou, com Curios, num slot de Curios. `holds`: um item numa das mãos, um nome de item sozinho ou com texto NBT `{...}`. `advancement`: um id de progresso que o jogador completou. Também `biomes`, `dimension`, as chaves de relógio, `season`, `environments`, `gameMode`, `team`, `notTeam`, `anyTeam` e `dietAtLeast`. Cada chave indicada tem de se cumprir |
| `clear`       | não                              | booleano              | `false`      | Só uma entrada de `items`. `true`: todas as linhas da dica, exceto o nome do item, são retiradas primeiro, e depois as linhas da entrada são acrescentadas como de costume                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `regex`       | não                              | texto                 | nenhum       | Só uma entrada de `items`. Uma expressão regular (sintaxe Java). Cada linha em que encontre uma correspondência é retirada, nunca o nome do item. Com `replace` a `true`, as linhas da entrada ocupam o lugar da primeira linha que corresponde, e nada é acrescentado quando nenhuma linha corresponde. `position` não é necessário com `regex`. Um padrão inválido é registado no log com o ficheiro, o item e o padrão, e a chave é ignorada                                                                                                                                                                                                                                                                      |

**Condições que o cliente não consegue testar.** Um `when` que tenha `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, `objective` com `scoreAtLeast`, `luckAtLeast` ou `luckAtMost` não é testável no cliente, pelo que essa entrada é ignorada com um erro.

**Limpeza e correspondência.** `lines` pode ser omitido numa entrada de `items` que tenha `clear` ou `regex`. As linhas existentes são comparadas sem os seus códigos de formatação, por isso `regex` vê `Attack Damage`, nunca `+7 Attack Damage` a cores, e o padrão pode corresponder em qualquer parte da linha. A lista contém todas as linhas, incluindo as de atributos e de encantamentos. Uma entrada com `clear` ou `regex` corre depois de todos os outros manipuladores do cliente com prioridade normal ou superior, por isso também retira as linhas que outros mods acrescentam dessa forma, e as linhas do próprio pack: as de peso, dieta, bloqueio, afixo e encaixe, e as linhas de outras entradas para o mesmo item. As linhas da própria entrada são acrescentadas depois da remoção. As outras entradas mantêm o seu lugar como antes. Um mod que acrescenta as suas linhas com a prioridade mais baixa pode correr depois disto, e as suas linhas ficam. `clear` e `regex` funcionam só num cliente que tem o pack, e não com `vanillaClients` ligado.

Uma linha pode mostrar um valor sincronizado com `{data:name|fallback}`. O cliente lê os valores sincronizados que o servidor lhe enviou, por isso um cliente sem o mod, ou um servidor com `vanillaClients` ligado, nunca mostra uma entrada com `when`, e mostra a alternativa numa linha.

**Valores do item.** Uma linha pode mostrar um valor guardado no item que está a ser visto. `{nbt:path}` é substituído pelo valor encontrado nesse caminho na etiqueta própria do item, e `{item:path}` faz o mesmo. O caminho escreve-se como nomes separados por pontos, e uma parte que é um número inteiro escolhe esse lugar de uma lista, contando a partir de 0. Funciona nas chaves de idioma e no texto simples da mesma forma.

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

Um número aparece como inteiro quando não tem fração, e um valor de texto aparece sem os seus códigos de cor. Algo que não está lá, um lugar para além do fim de uma lista, ou uma parte que contém mais valores em vez de um número ou texto, não mostra nada. Um `{nbt:}` sem caminho, e um `{nbt:` aberto que nunca é fechado com `}`, ficam na linha como estão escritos, e o vazio é registado no log.

## Entradas de idioma condicionais

*entradas de idioma que dependem de uma condição*

`<namespace>/langgates/<name>/*.json`

Uma pasta de condição reúne entradas de idioma que um pacote só carrega enquanto as suas condições se verificam, por exemplo uma opção do pacote em `true`. O nome da pasta é à tua escolha. O `gate.json` lista as condições, e cada `<code>.json` ao lado, com o nome de um ficheiro de `lang/`, como `en_us.json`, contém apenas as entradas que a pasta altera.

`assets/mypack/langgates/stupid_names/gate.json` ativa a pasta através de uma opção do pacote.

```json
{
  "requires": ["config:stupidNames"]
}
```

`assets/mypack/langgates/stupid_names/en_us.json` contém as entradas que ela altera.

```json
{
  "block.mypack.block_a": "Stupid Block!"
}
```

| Chave      | Obrigatório | Valor           | Predefinição     | O que faz                                                                                                                                                             |
| ---------- | ----------- | --------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | não         | lista de textos | aplica-se sempre | O que o `requires` de qualquer definição aceita: ids de mods, namespaces de pacotes, opções `config:` e caminhos `file:`. A pasta só vale enquanto todos se verificam |

As entradas de uma pasta substituem a mesma chave do ficheiro de idioma e acrescentam as que ele não tem, mesmo uma chave que nenhum ficheiro de idioma tem. Enquanto nenhuma pasta se verifica, o ficheiro de idioma é usado tal como está.

As pastas de condição são lidas sempre que o idioma carrega, por isso F3+T aplica uma edição nos ficheiros. Alternar uma opção `config:` que uma pasta usa recarrega os idiomas ao clicar em Concluído nas Opções do pacote, sem reiniciar.

Várias pastas acumulam-se. Aplicam-se pela ordem dos pacotes, do mais baixo para o mais alto, e dentro de um pacote pelo nome da pasta, sem distinguir maiúsculas de minúsculas; ganha a última que define uma chave. Todos os `requires` de uma pasta têm de se verificar, por isso duas pastas com condições diferentes funcionam como um «ou». Uma pasta aplica-se por cima do ficheiro de idioma, seja qual for o pacote que tenha um ou outro, mas um ficheiro `lang/` num pacote do nível que sobrepõe ([Pacotes de recursos: quem ganha](01-getting-started.md#pacotes-de-recursos-quem-ganha)) continua a vencer uma pasta num pacote que não é desse nível.

Uma pasta para chaves do vanilla ou de outro mod fica sob o namespace dele, `assets/minecraft/langgates/<name>/`, e empilha-se acima do jar do próprio mod. Para uma pasta que só deve valer quando um mod está instalado, usa uma entrada `file:` ou um namespace de pacote: um id de mod em `requires` que não esteja instalado interrompe o jogo e lista os mods de que os pacotes precisam. Um pacote escrito para a 1.12.2 coloca ficheiros `<code>.lang` nas mesmas pastas ([Pacotes escritos para 1.12.2](02-how-packs-work.md#pacotes-escritos-para-1122)).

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

| Chave           | Obrigatório | Valor              | Predefinição                                           | O que faz                                                                                                                   |
| --------------- | ----------- | ------------------ | ------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------- |
| `name`          | não         | chave de tradução  | `effect.<namespace>.<name>`                            | O que o jogador vê                                                                                                          |
| `color`         | não         | cor hexadecimal    | `FFFFFF`                                               | Cor das partículas                                                                                                          |
| `badEffect`     | não         | booleano           | `false`                                                | `true`: conta como prejudicial, pelo que um olho de aranha fermentado o inverte. `false`: não conta                         |
| `beneficial`    | não         | booleano           | `false`                                                | `true`: mostrado como um efeito bom. `false`: não é mostrado como um efeito bom                                             |
| `instant`       | não         | booleano           | `false`                                                | `true`: aplica-se uma vez em vez de ao longo do tempo. `false`: aplica-se ao longo do tempo                                 |
| `effectiveness` | não         | número decimal     | `0.5`                                                  | Aceite para que um ficheiro 1.12.2 carregue, e não faz nada em nenhuma linha: o vanilla 1.12.2 também nunca o lê            |
| `attributes`    | não         | lista de objetos   | nenhum                                                 | `attribute` (o id do jogo, como `minecraft:generic.movement_speed`), `uuid`, `amount` (`0.0`), `operation` (`0`)            |
| `icon`          | não         | objeto             | nenhum                                                 | `x` e `y`, a coluna e a linha do ícone na folha de estados do 1.12.2, cada um `0` se omitido. Lido apenas sem `iconTexture` |
| `iconTexture`   | não         | caminho de textura | o ícone do RDPL, ou nenhum quando `icon` está definido | Uma imagem que um pacote inclui, como `mypack:textures/effect/rage.png`, desenhada inteira como o ícone                     |
| `noAI`          | não         | booleano           | `false`                                                | `true`: uma criatura com o efeito tem a IA desligada até o efeito acabar                                                    |

O ícone do efeito é a textura `assets/<namespace>/textures/mob_effect/<name>.png`, de 18 por 18 como as do próprio jogo, e um pacote que a inclua aí ganha sempre. Caso contrário, `iconTexture` nomeia uma imagem que um pacote inclui, que é copiada para lá inteira; `icon` sozinho escolhe o ícone de um efeito vanilla pelo seu lugar na folha de estados do 1.12.2, `x` na horizontal e `y` na vertical a partir de 0, como `{ "x": 2, "y": 1 }` para o salto melhorado; e um efeito que não indique nenhum dos dois mostra o ícone do RDPL.

### Comportamento das poções

*poções*

| Opção                             | Tipo                     | Predefinição | O que faz                                                                                                                                            |
| --------------------------------- | ------------------------ | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breakSpeed`                      | número decimal, 0 a 16   | `1.0`        | Multiplicador da velocidade de mineração por nível; `0` impede de minerar                                                                            |
| `jump`                            | número decimal, 0 a 16   | `1.0`        | Multiplicador da força de salto por nível; `0` impede de saltar                                                                                      |
| `blocksSprint`                    | booleano                 | `false`      | `true`: um jogador com o efeito não pode correr                                                                                                      |
| `noAI`                            | booleano                 | `false`      | `true`: uma criatura com o efeito fica parada, com a IA desligada                                                                                    |
| `tickDamage`                      | objeto                   | nenhum       | Fere a entidade a um ritmo fixo enquanto o efeito durar, com `amount` (`1.0`), `every` (`20` ticks) e `damageType` (`magic`), além das chaves abaixo |
| `tickDamage.perAmplifier`         | número decimal, 0 a 1000 | `0.0`        | Dano somado por cada nível acima de I                                                                                                                |
| `tickDamage.halvesPerAmplifier`   | booleano                 | `false`      | `true`: cada nível acima de I divide `every` ao meio; a 0 bate em todos os ticks                                                                     |
| `tickDamage.fireImmuneMultiplier` | número decimal, 0 a 100  | `1.0`        | Multiplicador de dano nas entidades que o fogo não consegue ferir                                                                                    |
| `tickDamage.ignoresHurtTime`      | booleano                 | `false`      | `true`: cada golpe acerta por inteiro, mesmo logo após outro                                                                                         |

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

| Chave      | Obrigatório | Valor            | Predefinição         | O que faz                                                                                                                                                                                                                                                                                                             |
| ---------- | ----------- | ---------------- | -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `baseName` | não         | texto            | o namespace e o nome | Dá nome à poção: a chave de idioma `item.minecraft.potion.effect.<baseName>`, com `splash_potion`, `lingering_potion` ou `tipped_arrow` no lugar de `potion` para as outras formas. Um `potion_bottle` que a contenha mostra o mesmo nome, e as chaves `potion.effect.<baseName>` de um pacote 1.12.2 são convertidas |
| `effects`  | sim         | lista de objetos |                      | Ver abaixo                                                                                                                                                                                                                                                                                                            |

Cada efeito aceita `potion` (obrigatório), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) e `showParticles` (`true`).

### Preparação de poções

*poções, tipos de poção e preparação*

`<namespace>/brewing/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" }
  ]
}
```

Cada entrada é ou `input`, `ingredient` e `output`, que prepara um item a partir de outro, ou `from`, `ingredient` e `to`, que transforma um tipo de poção noutro. `ingredient` é obrigatório nos dois casos, e uma entrada também aceita `requires`, pelo que uma receita pode ser ignorada sem que o ficheiro o seja. `remove` (por defeito `false`) retira a receita descrita em vez de a adicionar, incluindo as receitas do próprio jogo.

## Encantamentos

*fabrico, saque e comércio*

`<namespace>/enchantments/*.json`

O caminho do ficheiro é o nome de registo do encantamento, pelo que `mypack/enchantments/venom_edge.json` regista `mypack:venom_edge`. Aplica-se aos itens da sua `category` e a cada item indicado em `items`; a mesa de encantamentos oferece-o, o saque transporta-o e os aldeões negoceiam-no como qualquer outro. Um ficheiro de [itens vinculados à alma](#itens-vinculados-à-alma) também pode fazer de um encantamento uma marca.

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

| Chave          | Obrigatório | Valor                                                                                                                               | Predefinição                                     | O que faz                                                                                                                                    |
| -------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | não         | chave de tradução                                                                                                                   | `enchantment.<namespace>.<name>`                 | O que o jogador vê                                                                                                                           |
| `maxLevel`     | não         | número inteiro de 1 a 255                                                                                                           | `1`                                              | O nível mais alto. Um valor fora do intervalo é limitado, com uma linha de erro                                                              |
| `rarity`       | não         | `common`, `uncommon`, `rare`, `very_rare`                                                                                           | `common`                                         | Com que frequência a mesa de encantamentos e o saque o escolhem: peso 10, 5, 2 ou 1                                                          |
| `slots`        | não         | lista de `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`                                                                     | `["mainhand"]`                                   | Onde o item tem de estar na mão ou vestido para o encantamento valer                                                                         |
| `category`     | não         | `armor`, `armor_head`, `armor_chest`, `armor_legs`, `armor_feet`, `weapon`, `digger`, `fishing_rod`, `breakable`, `bow`, `wearable` | nenhuma                                          | Os tipos de item que o aceitam. `weapon` são as espadas e `digger` são machados, picaretas e pás                                             |
| `items`        | não         | lista de ids de itens                                                                                                               | nenhum                                           | Outros itens que o aceitam, ou os únicos quando não há `category`                                                                            |
| `treasure`     | não         | booleano                                                                                                                            | `false`                                          | `true`: só se encontra no saque ou em trocas, a mesa de encantamentos nunca o oferece. `false`: a mesa de encantamentos pode oferecê-lo      |
| `minCost`      | não         | objeto com `base` e `perLevel`                                                                                                      | `11` e `10`                                      | O poder de encantamento que o nível exige                                                                                                    |
| `maxCost`      | não         | objeto com `base` e `perLevel`                                                                                                      | o `base` de `minCost` mais 5, e o seu `perLevel` | O maior poder de encantamento em que o nível ainda aparece                                                                                   |
| `incompatible` | não         | lista de ids de encantamento                                                                                                        | nenhum                                           | Encantamentos que não podem partilhar um item com este, na mesa de encantamentos, na bigorna e no `/enchant`. Basta listá-lo de um dos lados |
| `effects`      | não         | lista de objetos                                                                                                                    | nenhum                                           | O que o encantamento faz, ver abaixo                                                                                                         |
| `requires`     | não         | lista de ids de mods                                                                                                                | nenhum                                           | Ignora o ficheiro quando falta um desses mods                                                                                                |

Um ficheiro sem `category` e sem `items` é ignorado com uma linha de erro no registo, tal como um sem ranhura utilizável. Um id em `items` que nenhum mod instalado fornece não causa problema. Os custos seguem `base + perLevel * (level - 1)`.

Cada entrada de `effects` tem um `type`:

| Tipo           | Chaves                                  | O que faz                                                                                                                                                                                                                             |
| -------------- | --------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `protection`   | `from`, `amount`                        | Conta como pontos de proteção na armadura vestida, como os encantamentos de proteção do vanilla. `from` lista `all`, `fire`, `fall`, `explosion` e `projectile` (sem ele vale `all`, que não cobre o dano que ignora a proteção)      |
| `damage`       | `mob`, `amount`                         | Dano extra com a arma, contra mobs `any` (predefinição), `undead`, `arthropod` ou `illager`                                                                                                                                           |
| `apply_effect` | `on`, `potion`, `duration`, `amplifier` | Dá um efeito de poção. `on` é `attack` (o mob atingido recebe-o, predefinição) ou `hurt` (o atacante recebe-o quando quem o usa é atingido). `potion` é obrigatório, `duration` é em ticks (`100`) e `amplifier` vai de 0 a 255 (`0`) |

`amount` e `duration` usam o mesmo par `base` e `perLevel` dos custos, e `protection` arredonda os dois para baixo, para pontos inteiros. Um efeito `protection` numa ranhura que não é de armadura, e um `apply_effect` que indica uma poção desconhecida, são ignorados com uma linha de erro.

O registo de encantamentos é guardado com o mundo, como as poções personalizadas. Remover o pack leva o servidor ao aviso do Forge sobre entradas em falta, que pede uma confirmação e antes faz uma cópia de segurança do mundo; um servidor dedicado espera por ela, a não ser que arranque com `-Dfml.queryResult=confirm`. O id continua reservado para que nenhum outro encantamento o assuma, os itens guardam-no na sua tag como id de texto, o vanilla ignora-o enquanto o pack falta, e ele volta quando o pack volta.

## Trabalho na bigorna

*fabrico, saque e comércio*

`<namespace>/anvils/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Cada ficheiro é um trabalho.

Coloca o item indicado na ranhura esquerda de uma bigorna e o seu item `with` na direita, e a bigorna devolve o da esquerda com os encantamentos listados, ou o seu `result`, pelos níveis indicados; gasta-se um de cada, a menos que uma quantidade peça mais, e o resto de cada pilha fica na bigorna. Retirar o resultado também pode render um progresso, e o item pode ficar impedido de ser usado até esse progresso ser obtido: uma espada que só golpeia depois de trabalhada.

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

| Chave                                                                       | Obrigatório | Valor                                                   | Predefinição       | O que faz                                                                                                                                                                                                                                                                            |
| --------------------------------------------------------------------------- | ----------- | ------------------------------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`                                                                      | sim         | nome de item, uma lista deles, ou `{ "item", "count" }` |                    | O que entra na ranhura esquerda, qualquer item de uma lista, e quantos dele um trabalho leva, um por predefinição; o resto da pilha fica para o seguinte. `{ "item": "minecraft:coal", "count": 8 }` com um `result` de diamante são oito carvões por um diamante                    |
| `with`                                                                      | sim         | nome de item, uma lista deles, ou `{ "item", "count" }` |                    | O que entra na ranhura direita, qualquer item de uma lista, e quantos dele são gastos, um por predefinição: `{ "item": "minecraft:coal", "count": 10 }` pede uma pilha de pelo menos dez e leva dez. Uma bigorna nunca responde a um item isolado, pelo que todo o trabalho é um par |
| `result`                                                                    | não         | nome de item, ou `{ "item", "count" }`                  | o item da esquerda | O que sai em vez do item da esquerda, e quantos, um por predefinição, mantendo as tags do item da esquerda, pelo que uma picareta de ferro inquebrável e dez carvões podem voltar como uma de diamante inquebrável. Os encantamentos vão para o que sair                             |
| `levels`                                                                    | não         | número inteiro                                          | `1`                | Os níveis de experiência que o trabalho custa, no mínimo 1                                                                                                                                                                                                                           |
| `enchantments`                                                              | não         | objeto de nome de encantamento para nível               | nenhum             | Com o que o item volta. Um nível que já tenha nessa altura ou acima é deixado como está, e sem nada a subir a bigorna não oferece nada, a menos que `grants` esteja definido                                                                                                         |
| `grants`                                                                    | não         | `namespace:path`                                        | nenhum             | Um progresso obtido quando o trabalho é retirado. Inclui-a em `advancements/` com um critério `impossible`, para que mais nada a obtenha                                                                                                                                             |
| `locks`                                                                     | não         | booleano                                                | `false`            | `true`: enquanto o jogador não tiver `grants`, o item não pode ser brandido, usado nem servir para escavar; é-lhe dito o que ele aguarda quando lhe chega à mão. Colocá-lo na bigorna continua a ser permitido, que é como se desbloqueia. `false`: nada fica bloqueado              |
| `advancement`                                                               | não         | `namespace:path`                                        | nenhum             | Um avanço que o jogador tem de ter antes de o trabalho ser oferecido, pelo que sem ele o espaço de resultado fica vazio. Ao contrário de `grants`, que o trabalho ganha, este é exigido ao trabalho                                                                                  |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | não         | como as chaves `needs` de um item                       | nenhum             | As chaves de estatuto, iguais às `needs` de um item: o trabalho só é oferecido a um jogador que as cumpra                                                                                                                                                                            |

As reparações e combinações próprias da bigorna ficam intactas: isto só responde quando a esquerda contém um item indicado e a direita contém o seu `with`.

Um mob com `collectsExperience` gasta aqui também os seus níveis. Enquanto tiver `item` na mão principal e `with` na mão secundária e tiver `levels` para pagar, anda até uma bigorna, uma bigorna lascada ou uma bigorna danificada a 16 blocos na horizontal e 4 na vertical, e trabalha-a quando estiver a 3 blocos dela: os níveis saem dos seus tal como saem dos de um jogador, `with` é gasto, a bigorna desgasta-se como sob um jogador, e o trabalho acaba na sua mão principal. Ao passar por um item largado que algum trabalho de bigorna nomeie em `with`, apanha-o para a mão secundária. `grants` e `locks` dizem respeito apenas a jogadores, pelo que um mob não obtém nada de `grants` e nenhum bloqueio o detém.

O trabalho de bigorna de um mob ignora `advancement` e as chaves de estatuto, já que um mob não tem avanços nem estatuto de equipa.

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

Um ficheiro com `match` muda a forma como a bigorna repara e combina o item que nomeia. Uma chave omitida mantém a forma vanilla, por isso um ficheiro só com `match` funciona exatamente como o vanilla. A mudança de nome nunca é tocada: o seu nível e o custo de trabalho anterior que os itens trazem continuam a somar-se a qualquer custo definido aqui.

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

| Chave                                                                       | Obrigatório | Valor                                                 | Predefinição                            | O que faz                                                                                                                                                                 |
| --------------------------------------------------------------------------- | ----------- | ----------------------------------------------------- | --------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`                                                                     | sim         | nome de item, `#tag` ou `*`                           |                                         | O item da ranhura esquerda a que a regra se aplica. Um nome de item vence uma tag e uma tag vence `*`; entre dois do mesmo tipo vale o ficheiro carregado em último lugar |
| `advancement`                                                               | não         | `namespace:path`                                      |                                         | Um avanço que o jogador tem de ter antes de a regra se aplicar. Sem o cumprir, a bigorna responde como o vanilla                                                          |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | não         | como as chaves `needs` de um item                     |                                         | As chaves de estatuto, iguais às `needs` de um item. Sem o cumprir, a bigorna responde como o vanilla                                                                     |
| `repairWith`                                                                | não         | nome de item, `#tag` ou `*`                           | o material de reparação do próprio item | O que o repara a partir da ranhura direita                                                                                                                                |
| `repairPerUnit`                                                             | não         | número acima de 0 até 1                               | `0.25`                                  | A parte da durabilidade total que cada item de reparação devolve                                                                                                          |
| `repairCost`                                                                | não         | número inteiro de 1 a 32767, ou `{ "multiplier": n }` | vanilla                                 | Os níveis que custa uma reparação. Um número substitui o preço vanilla, e um multiplicador acima de 0 até 100 ajusta-o, arredondado e no mínimo 1                         |
| `combineCost`                                                               | não         | como `repairCost`                                     | vanilla                                 | O mesmo para juntar dois desse item                                                                                                                                       |
| `bookCost`                                                                  | não         | como `repairCost`                                     | vanilla                                 | O mesmo para um livro encantado na ranhura direita                                                                                                                        |
| `penalty`                                                                   | não         | `"vanilla"`, `"none"` ou `{ "factor": n }`            | `"vanilla"`                             | Como o custo de trabalho anterior cresce a cada uso. O vanilla duplica-o e soma um, `none` deixa-o onde está, e um fator de 0 a 16 multiplica-o e soma um                 |
| `repair`                                                                    | não         | booleano                                              | `true`                                  | `true`: a bigorna repara-o. `false`: a bigorna não o repara                                                                                                               |
| `combine`                                                                   | não         | booleano                                              | `true`                                  | `true`: a bigorna junta dois deles. `false`: a bigorna não junta dois deles; os livros encantados continuam a aplicar-se                                                  |

## Afixos e engastes

*fabrico, saque e comércio*

`<namespace>/affixes/*.json`, `<namespace>/gems/*.json`

Os nomes dos ficheiros são à tua escolha, só as pastas são lidas, e vários ficheiros acumulam-se. Um ficheiro de afixos nomeia um item e os bónus que ele pode sortear, e um ficheiro de gema nomeia um item que encaixa num engaste.

Um item correspondente é sorteado uma vez, na primeira vez que um jogador o segura, e mantém o que sorteou. As gemas entram nos engastes numa bigorna pelos níveis da gema. O item não pode empilhar. Um pacote removido deixa os valores sorteados na pilha.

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

| Chave     | Obrigatório | Valor              | Predefinição | O que faz                                                                                          |
| --------- | ----------- | ------------------ | ------------ | -------------------------------------------------------------------------------------------------- |
| `item`    | sim         | nome do item       |              | O item que sorteia. Não pode empilhar: um item empilhável é um erro e o ficheiro é ignorado        |
| `rolls`   | não         | `{ "min", "max" }` | `1`          | Quantos afixos diferentes ele sorteia                                                              |
| `sockets` | não         | `{ "min", "max" }` | `0`          | Quantos engastes de gema ele sorteia                                                               |
| `affixes` | sim         | lista de objetos   |              | O que ele pode sortear, cada entrada como abaixo. Uma entrada com atributo desconhecido é ignorada |

Cada entrada de `affixes` aceita:

| Chave       | Obrigatório | Valor                                                           | Predefinição | O que faz                                                                                                  |
| ----------- | ----------- | --------------------------------------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------- |
| `name`      | não         | texto, ou uma chave de idioma                                   | nenhum       | A linha que a dica do item mostra para ele                                                                 |
| `attribute` | sim         | nome do atributo                                                |              | O que ele muda, como `generic.attackDamage` ou `generic.maxHealth`                                         |
| `min`       | não         | número                                                          | `0`          | O mínimo que ele soma                                                                                      |
| `max`       | não         | número                                                          | `min`        | O máximo que ele soma. Valores iguais dão um bónus exato, senão sorteia-se entre os dois                   |
| `operation` | não         | `0`, `1` ou `2`                                                 | `0`          | `0` soma ao atributo, `1` multiplica a base, `2` multiplica o total                                        |
| `slot`      | não         | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet` ou `any` | `any`        | A ranhura em que o item tem de estar para o bónus valer                                                    |
| `weight`    | não         | número inteiro                                                  | `1`          | Quão provável ele é ao lado dos outros. Os afixos de um item são diferentes entre si, escolhidos pelo peso |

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

| Chave       | Obrigatório | Valor                                                           | Predefinição | O que faz                                                                                                          |
| ----------- | ----------- | --------------------------------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------ |
| `item`      | sim         | nome do item                                                    |              | A gema, que vai na ranhura direita da bigorna                                                                      |
| `name`      | não         | texto, ou uma chave de idioma                                   | o item       | O que a dica mostra quando a gema está num engaste                                                                 |
| `attribute` | sim         | nome do atributo                                                |              | O que a gema muda                                                                                                  |
| `amount`    | não         | número                                                          | `0`          | O que ela soma                                                                                                     |
| `operation` | não         | `0`, `1` ou `2`                                                 | `0`          | Como num afixo                                                                                                     |
| `slot`      | não         | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet` ou `any` | `any`        | Como num afixo                                                                                                     |
| `levels`    | não         | número inteiro                                                  | `1`          | Os níveis de experiência que encaixar a gema custa, no mínimo 1 e sempre abaixo do ponto de caro demais da bigorna |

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

| Chave         | Obrigatório | Valor                     | Predefinição | O que faz                                                                                                                   |
| ------------- | ----------- | ------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------- |
| `enchantment` | sim         | nome de encantamento      |              | O encantamento a que o ficheiro se refere                                                                                   |
| `off`         | não         | booleano                  | `false`      | Com `true` a mesa nunca o oferece; o saque, o comércio e as bigornas ainda podem. `false`: a mesa oferece-o como de costume |
| `weight`      | não         | número inteiro, 1 ou mais | o seu        | Com que frequência sai face aos outros; no vanilla vai de 1 para os mais raros a 10                                         |
| `minLevel`    | não         | número inteiro, 1 ou mais | o seu        | O nível mais baixo que a mesa oferece                                                                                       |
| `maxLevel`    | não         | número inteiro, 1 ou mais | o seu        | O nível mais alto que a mesa oferece, que pode passar do máximo do próprio encantamento                                     |

### Cada item

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| Chave            | Obrigatório | Valor                          | Predefinição        | O que faz                                                                                                                                                         |
| ---------------- | ----------- | ------------------------------ | ------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`          | sim         | nome de item, `#tag` ou `*`    |                     | O item na mesa. Um nome de item vence uma tag e uma tag vence `*`; entre dois do mesmo tipo vale o ficheiro carregado em último lugar                             |
| `enchantable`    | não         | booleano                       | vanilla             | `true` deixa a mesa aceitar um item que o vanilla recusa, e `false` recusa um que ela aceitaria                                                                   |
| `enchantability` | não         | número inteiro, 1 ou mais      | o do próprio item   | Quão bem aceita encantamentos: quanto mais alto, mais fortes e numerosos os sorteios. No vanilla vai de 1 a 25; as ferramentas de diamante têm 10 e as de ouro 22 |
| `enchantments`   | não         | lista de nomes de encantamento | o que serve ao item | Os únicos encantamentos que a mesa pode sortear para ele, sirvam-lhe ou não de outra forma                                                                        |

Um item tornado encantável sem encantabilidade própria precisa também de `enchantability`, senão nunca sai nada para ele.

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

| Chave           | Obrigatório | Valor                                          | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                              |
| --------------- | ----------- | ---------------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantLevels` | não         | lista de 3 números inteiros, cada um 1 ou mais | sorteado     | O nível que cada ranhura, de cima para baixo, pede em vez do sorteado; os seus encantamentos são também sorteados a esse nível                                                                                                                                                                                                         |
| `enchantCosts`  | não         | lista de 3 números inteiros, cada um 0 ou mais | `[1, 2, 3]`  | Os níveis que cada ranhura tira quando é escolhida                                                                                                                                                                                                                                                                                     |
| `lapisCosts`    | não         | lista de 3 números inteiros, cada um 1 ou mais | `[1, 2, 3]`  | O lápis-lazúli que cada ranhura tira quando é escolhida, que tem de estar na mesa                                                                                                                                                                                                                                                      |
| `shelfCap`      | não         | número inteiro, 0 ou mais                      | `15`         | Quantas estantes contam no máximo                                                                                                                                                                                                                                                                                                      |
| `shelfPower`    | não         | número de 0 a 16                               | `1`          | Quanto conta cada estante, arredondado sobre o total                                                                                                                                                                                                                                                                                   |
| `keepLapis`     | não         | booleano                                       | `false`      | `true` faz o lápis-lazúli colocado na mesa ficar lá quando o ecrã fecha, aparecer ao jogador seguinte que a abrir e cair quando a mesa é partida. Um segundo jogador que abra a mesa enquanto outro a tem aberta encontra a ranhura vazia. `false`: a mesa não o guarda, pelo que o lápis-lazúli volta ao jogador quando o ecrã fecha. |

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

| Chave                 | Obrigatória | Valor                    | Predefinição | O que faz                                                                                                                                                                                                                                                     |
| --------------------- | ----------- | ------------------------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bedSetsSpawn`        | não         | booleano                 | `true`       | `true`: dormir numa cama define o ponto de spawn. `false` e dormir numa cama deixa de mover um ponto de spawn que o jogador já tem; o ecrã da cama recebe em vez disso um botão Definir spawn. Um jogador sem ponto de spawn válido continua a receber a cama |
| `bedSpawnByDay`       | não         | booleano                 | `false`      | `true` e usar uma cama de dia define aí o ponto de spawn, a menos que o jogador se agache. `false`: uma cama usada de dia não define aí ponto de spawn. Lido só quando `bedSetsSpawn` é `false`                                                               |
| `sleepShare`          | não         | inteiro de 0 a 100       | `100`        | Percentagem dos jogadores contados que têm de estar a dormir para saltar a noite; `0` significa que basta um a dormir                                                                                                                                         |
| `sleepLeavesOutBelow` | não         | inteiro (Y)              | nenhum       | Os jogadores acordados que estejam abaixo deste Y ficam fora da contagem                                                                                                                                                                                      |
| `sleepSays`           | não         | chave de idioma ou texto | nenhum       | Linha para os jogadores dessa dimensão quando alguém adormece                                                                                                                                                                                                 |
| `wakeSays`            | não         | chave de idioma ou texto | nenhum       | Linha quando alguém sai da cama enquanto ainda é noite                                                                                                                                                                                                        |
| `morningSays`         | não         | chave de idioma ou texto | nenhum       | Linha quando dormir salta a noite                                                                                                                                                                                                                             |
| `sleepSaysIn`         | não         | `chat` ou `bar`          | `chat`       | Onde aparecem as três linhas: no chat ou na barra de ação                                                                                                                                                                                                     |

As linhas recebem `%1$s` o nome do jogador, `%2$s` os jogadores a dormir, `%3$s` os jogadores contados e `%4$s` os jogadores deixados de fora; a linha da manhã nomeia um dos últimos jogadores a dormir. Um valor é uma das chaves prontas do RDPL (`rdpl.sleep.asleep`, `rdpl.sleep.awake`, `rdpl.sleep.morning`), uma chave do ficheiro de idioma do pack ou texto simples, mostrado tal como está escrito.

Com `bedSetsSpawn` definido como `false`, o ecrã da cama mostra o botão Definir spawn quando a cama não é o ponto de spawn do jogador, uma linha azul quando é, uma linha vermelha quando o jogador ainda não tem ponto de spawn e esta cama passa a ser, e uma linha verde depois de o botão a ter movido. Um ponto de spawn definido com `/spawnpoint` conta como um que o jogador tem. Com `bedSpawnByDay`, a linha própria do vanilla diz que o ponto de spawn foi definido. Um jogador sem RDPL no cliente não recebe o botão, e o ponto de spawn fica onde estava.

`sleepShare` define a regra de jogo `playersSleepingPercentage` em todas as dimensões quando o servidor arranca; uma dimensão cujo ficheiro `gamerules` próprio cita essa regra mantém o seu valor, e o `/gamerule` de um operador volta ao valor anterior no arranque seguinte enquanto a chave estiver definida. `sleepLeavesOutBelow` é a contagem própria do RDPL, por isso a contagem de jogadores a dormir na barra de ação do vanilla continua a mostrar os números do vanilla.

Um `rules.sleep` definido como `false` num ambiente impede a dimensão de dormir por completo ([Ambientes](06-the-world-1.md#ambientes)).

## Itens largados por blocos

*fabrico, saque e comércio*

`<namespace>/block_drops/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

A tabela de saque de um bloco decide o que ele larga, mas incluir uma assume toda a tabela, e uma tabela de saque não pode dar experiência. Uma regra aqui nomeia um bloco e o que partir esse bloco larga além dos itens habituais, ou em vez deles, experiência incluída, e deixa em paz a tabela do próprio bloco.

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

Uma regra pode correr um script em vez dos seus itens largados, ou ao lado deles. Esta corre um ficheiro de script com um argumento e um include partilhado, e não larga nada por conta própria:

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
| `block`                                                                                                 | sim                | id de bloco                            |              | O bloco que a regra vigia                                                                                                                                                                                                              |
| `properties`                                                                                            | não                | objeto de propriedade para valor       | nenhum       | Apenas os estados com estes valores, como `{ "axis": "x" }` num tronco; sem isto, todos os estados. Um `meta` do 1.12.2 não é lido                                                                                                     |
| `replace`                                                                                               | não                | booleano                               | `false`      | Se os itens habituais são descartados antes de estes serem sorteados: `true` são, `false` são mantidos juntamente com estes                                                                                                            |
| `advancement`                                                                                           | não                | `namespace:path`                       | nenhum       | A regra conta apenas para um jogador que tenha esse progresso, pelo que o mesmo bloco pode largar uma coisa antes e outra depois                                                                                                       |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não                | como num bloqueio de receita           | nenhum       | O estatuto que o jogador que parte o bloco precisa, verificado como num bloqueio de receita. Uma quebra sem jogador nunca cumpre nenhum                                                                                                |
| `luckAtLeast`, `luckAtMost`                                                                             | não                | número decimal                         | nenhum       | A Sorte do jogador tem de ser pelo menos, ou no máximo, este valor. Uma quebra sem jogador nunca cumpre nenhum                                                                                                                         |
| `once`                                                                                                  | não                | objeto                                 | nenhum       | Faz a regra disparar uma vez por cada jogador. `per` tem de ser `player` e `grant` o id de um progresso. A regra aplica-se a um jogador que ainda não tem esse progresso, e o progresso é-lhe dado logo que a regra correu. Ver abaixo |
| `runs`                                                                                                  | não                | id de função                           | nenhum       | Uma função executada cada vez que a regra se aplica, como o jogador que partiu o bloco, ou no bloco quando nenhum jogador o fez. Uma função que nenhum pacote fornece é registada no log                                               |
| `where`                                                                                                 | não                | objeto                                 | nenhum       | `dimensions`, `environments`, `seasons`, `biomes` e `structures`, verificados no bloco. Ausente significa em todo o lado                                                                                                               |
| `when`                                                                                                  | não                | objeto                                 | nenhuma      | Avalia o bloco partido pelas mesmas chaves que o `when` de uma carta. Sem ele, não há verificação                                                                                                                                      |
| `script`                                                                                                | não                | texto                                  | nenhuma      | Texto de script em linha no lugar de `scriptFile`, nunca ambos. Vê `pos`, a posição do bloco, com `drops` e `state` ao lado. Devolver `"cancel"` limpa os itens largados                                                               |
| `scriptFile`                                                                                            | não                | `scripts/<name>.js`                    | nenhuma      | Um ficheiro de script executado da mesma forma que `script`, no lugar dele                                                                                                                                                             |
| `args`                                                                                                  | não                | objeto                                 | nenhuma      | Os valores que o script lê como `args`. Um valor que não seja um objeto é registado e ignorado                                                                                                                                         |
| `include`                                                                                               | não                | `scripts/<name>.js` ou uma lista deles | nenhuma      | Ficheiros de script que correm primeiro, no mesmo âmbito que o script                                                                                                                                                                  |
| `drops`                                                                                                 | não, com um script | lista de itens largados                |              | Cada um é sorteado por si quando o bloco é partido                                                                                                                                                                                     |

Cada item largado:

| Chave        | Obrigatório                        | Valor                       | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                     |
| ------------ | ---------------------------------- | --------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | sim, a menos que haja `experience` | id de item                  |              | O que é largado                                                                                                                                                                                                                                                                                                                               |
| `experience` | não                                | número ou `low-high`        |              | Em vez de um item, essa quantidade de experiência em orbes, sorteada uniformemente dentro do intervalo. `chance` e `silkTouch` aplicam-se como num item                                                                                                                                                                                       |
| `count`      | não                                | número ou `low-high`        | `1`          | Quantos, sorteados uniformemente dentro do intervalo                                                                                                                                                                                                                                                                                          |
| `chance`     | não                                | número decimal              | `1.0`        | A probabilidade de o item ser largado, sendo `0.05` uma quebra em vinte                                                                                                                                                                                                                                                                       |
| `fortune`    | não                                | número inteiro              | `0`          | Até este número de extras por nível de fortuna na ferramenta                                                                                                                                                                                                                                                                                  |
| `silkTouch`  | não                                | `either`, `only` ou `never` | `either`     | Se o item exige uma colheita com toque de seda, a recusa, ou lhe é indiferente. É o caso quando um jogador parte, com uma ferramenta de toque de seda, um bloco que possa ser colhido com toque de seda como o 1.12.2 decidia: um bloco completo sem entidade de bloco, ou painéis de vidro, barras de ferro, teias de aranha e baús do Ender |

As regras veem todas as quebras que largam o saque do bloco, como o 1.12.2 fazia: a de um jogador, e as explosões, pistões, água a fluir, mobs e um mob de pacote a escavar através do bloco, que sorteiam todas as regras sem `advancement`. Quando uma explosão reduz os itens largados do próprio bloco, cada item sorteado sobrevive com as mesmas probabilidades; a experiência não é reduzida. Várias regras para o mesmo bloco aplicam-se todas, e um `replace` em qualquer uma delas limpa primeiro os itens habituais.

Um `when` também aceita um membro `script`. Uma regra com um script e sem itens largados é válida. O script corre depois da função `runs`, e um script que devolve `"cancel"` limpa os itens largados ao partir esse bloco. Todo o contrato dos scripts está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

**Uma tag em `block`.** `block` pode também ser uma tag de blocos escrita com `#`, como `"#minecraft:logs"`, e uma regra sobre uma tag aceita um objeto `properties` opcional que a limita a blocos com esses valores de estado, como uma regra sobre um só bloco. Um id de tag que não é válido é registado e o ficheiro ignorado. Os membros são calculados na primeira vez que a regra é precisa, e outra vez depois de um reload.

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

| Chave                                                                                                   | Obrigatório | Valor                        | Predefinição                     | O que faz                                                                                                                                  |
| ------------------------------------------------------------------------------------------------------- | ----------- | ---------------------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `crops`                                                                                                 | sim         | lista de ids de bloco        |                                  | Os blocos de cultura colhidos com o botão direito, do vanilla ou de um pack. Um bloco que nada regista é ignorado com uma linha no registo |
| `age`                                                                                                   | não         | int                          | o maior `age` que o bloco admite | A idade a partir da qual uma cultura conta como madura, para todas as culturas do ficheiro                                                 |
| `replant`                                                                                               | não         | boolean                      | `true`                           | Se a cultura volta à idade 0 onde está (`true`), ou é removida depois de largar os drops (`false`)                                         |
| `requires`                                                                                              | não         | lista de strings             | nenhum                           | Ids de mod, espaços de nomes de pack ou opções `config:` que têm de estar presentes, como em qualquer definição                            |
| `advancement`                                                                                           | não         | texto                        | nenhum                           | Um avanço que o jogador tem de ter para este ficheiro funcionar para ele. Sem ele, o ficheiro aplica-se a todos                            |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como num bloqueio de receita | nenhum                           | O estatuto que o jogador precisa para este ficheiro funcionar para ele, verificado como num bloqueio de receita                            |

Qualquer bloco com uma propriedade inteira `age` pode ser indicado. Uma cultura que não está madura, um jogador agachado e um espectador ficam com o clique direito habitual. Os drops são os que partir a cultura daria, com a Fortuna da ferramenta na mão e todas as regras de Itens largados por blocos, e o replantio tira-lhes uma semente da cultura, se a houver. A tarefa `harvestFarmland` do aldeão é separada e não muda.

## Mineração de filões

*fabrico, saque e comércio*

`<namespace>/veins/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Partir um minério com uma picareta normalmente parte só esse bloco. Um ficheiro aqui indica um grupo de blocos e as ferramentas que o mineram de uma vez: quando um jogador em sobrevivência parte um bloco do grupo com uma dessas ferramentas na mão principal, os blocos do mesmo tipo que lhe tocam também são partidos, os mais próximos primeiro, até um limite. Sem ficheiro nada muda, e um pack que queira deixar a escolha ao jogador põe uma entrada `config:` em `requires`, como descrito em Opções de pack.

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
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand"}, "minecraft:red_sand"],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1}
}
```

| Chave                                                                                                   | Obrigatório | Valor                                                                                                      | Predefinição | O que faz                                                                                                                                                                                                        |
| ------------------------------------------------------------------------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                              | não         | lista de strings                                                                                           | nenhum       | Ids de mod que têm de estar carregados, como em toda a parte.                                                                                                                                                    |
| `blocks`                                                                                                | sim         | lista de ids de bloco, com `meta` (1.12.2) ou `properties` (1.20.1 e posteriores) como num grupo de dureza |              | Correspondências de bloco, na mesma forma de `blocks` na mineração de filões.                                                                                                                                    |
| `limit`                                                                                                 | não         | int, de 1 a 256                                                                                            | `256`        | Máximo de blocos removidos acima do partido.                                                                                                                                                                     |
| `includeSelf`                                                                                           | não         | bool                                                                                                       | `false`      | Quando `true`, partir um bloco da lista também remove os blocos da lista acima dele. `false`: remove apenas o bloco partido.                                                                                     |
| `unlessSneaking`                                                                                        | não         | bool                                                                                                       | `false`      | Quando `true`, um jogador agachado parte apenas esse bloco. `false`: agachar-se não faz diferença.                                                                                                               |
| `dropRules`                                                                                             | não         | bool                                                                                                       | `false`      | Quando `true`, os itens largados por cada bloco de coluna passam por todas as regras de Itens largados por blocos, como uma colheita de plantação. `false`: essas regras não veem os itens largados por colunas. |
| `alternate`                                                                                             | não         | objeto com `item` e `chance` (0 a 1)                                                                       | nenhum       | Cada bloco da coluna deixa cair `item` numa jogada bem-sucedida, ou o item do próprio bloco numa falha. Sem ele, cada bloco deixa cair os seus itens normais com Fortuna 0.                                      |
| `advancement`                                                                                           | não         | texto                                                                                                      | nenhum       | Um avanço que o jogador tem de ter para este ficheiro funcionar para ele. Sem ele, o ficheiro aplica-se a todos.                                                                                                 |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como num bloqueio de receita                                                                               | nenhum       | O estatuto que o jogador precisa para este ficheiro funcionar para ele, verificado como num bloqueio de receita.                                                                                                 |

Jogadores falsos nunca a ativam, e os jogadores em criativo não recebem itens largados. Os ficheiros acumulam-se; usa-se o primeiro cujos blocos contêm o bloco acima do partido. Ao carregar, o registo mostra `Loaded N falling column group(s)`, e um ficheiro que nomeie um bloco não registado ou um `alternate` inválido regista um erro.

## Decomposição das folhas

*fabrico, saque e comércio*

`<namespace>/leaf_decay/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, cada ficheiro traz uma regra e vários ficheiros acumulam-se. Um primeiro ficheiro precisa de reinício, já que os hooks de decomposição só são registados na inicialização quando existe um ficheiro nesse momento.

Quando um bloco junto de folhas muda, cada folha que a atualização alcança e que o vanilla deixaria decompor fica agendada para um tick de decomposição após um atraso aleatório entre `minTicks` e `maxTicks`, em vez de esperar pelos ticks aleatórios do vanilla. Depois, é a própria decomposição do vanilla que decide se cada folha cai mesmo: as folhas ainda ligadas a um tronco ficam, e as folhas colocadas por um jogador nunca são tocadas.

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

| Chave        | Obrigatório | Valor                                                                                                                | Predefinição       | O que faz                                                                                                                                          |
| ------------ | ----------- | -------------------------------------------------------------------------------------------------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não         | lista de strings                                                                                                     | nenhum             | Ids de mod que têm de estar carregados, como em toda a parte.                                                                                      |
| `blocks`     | um dos três | lista de ids de bloco, ou objetos com `block` e um `properties` opcional com um mapa de nomes de estado para valores |                    | Blocos de folhas que a regra abrange.                                                                                                              |
| `tag`        | um dos três | lista de ids de etiqueta de bloco                                                                                    |                    | Etiquetas de bloco cujos blocos a regra abrange, como `minecraft:leaves`.                                                                          |
| `all`        | um dos três | bool                                                                                                                 | `false`            | Se `true`, todo o bloco de folhas que o vanilla deixa decompor fica abrangido. `false`: as outras duas chaves decidem que folhas ficam abrangidas. |
| `except`     | não         | objeto com `blocks` e `tag`                                                                                          | nenhum             | Folhas que a regra não abrange mesmo quando as chaves acima as nomeiam, nas mesmas formas.                                                         |
| `dimensions` | não         | lista de ids de dimensão, como `minecraft:overworld` ou `minecraft:the_nether`                                       | todas as dimensões | As dimensões em que a regra vale. Nomes e números não são equivalentes.                                                                            |
| `minTicks`   | não         | int, de 1 a 1200                                                                                                     | `10`               | Menor atraso antes do tick de decomposição de uma folha.                                                                                           |
| `maxTicks`   | não         | int, de 1 a 1200                                                                                                     | `60`               | Maior atraso. Não pode ser menor que `minTicks`.                                                                                                   |

Uma regra precisa de pelo menos uma entre `blocks`, `tag` e `all`; um ficheiro sem nenhuma é ignorado com uma linha de erro, tal como um cujo `maxTicks` seja menor que `minTicks`. A primeira regra, pela ordem dos ficheiros, que abrange a folha e a dimensão e não a exclui define o atraso. Só são abrangidas as folhas que o vanilla deixa decompor. As folhas do Dynamic Trees nunca são tocadas, mesmo que um ficheiro as liste. São dados de pacote do servidor e não exigem nada no cliente; sem ficheiro não há trabalho extra e as folhas comportam-se como até agora. Ao carregar, o registo mostra `Loaded N leaf decay rule(s)`, e um ficheiro que não nomeie nenhum bloco registado nem etiqueta regista `Leaf decay <key> names no registered blocks, ignoring it`.

## Regras de crescimento das árvores

*fabrico, saque e comércio*

`<namespace>/tree_growth/*.json`

Uma regra dá árvores em crescimento a rebentos que não são teus: os rebentos vanilla ou os de outro mod. Tem as mesmas chaves de crescimento do bloco `sapling` em [Rebentos](03-blocks-and-items-1.md#rebentos), e não regista nada. O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

```json
{
  "saplings": ["minecraft:oak_sapling", {"block": "minecraft:birch_sapling"}, "#minecraft:saplings"],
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

| Chave                               | Obrigatório | Valor                 | Predefinição                                      | O que faz                                                                                                                                                                                                                                                                      |
| ----------------------------------- | ----------- | --------------------- | ------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `saplings`                          | sim         | um alvo ou uma lista  |                                                   | Os estados de rebento que a regra toma. Um alvo é `"minecraft:oak_sapling"`, `{"block": "minecraft:birch_sapling"}`, ou uma etiqueta de blocos `"#minecraft:saplings"`. Quando duas regras correspondem ao mesmo estado, ganha a primeira carregada e a outra regista um aviso |
| `chance`                            | não         | número de `0` a `1`   | nenhuma: o tick aleatório do próprio bloco decide | Probabilidade de um tick aleatório ou de crescimento contar, `0.2` para um em cada cinco. Quando indicada, o RDPL decide o tick aleatório do rebento em vez do bloco                                                                                                           |
| `light`                             | não         | int, como em Rebentos | nenhuma: o tick aleatório do próprio bloco decide | Quando indicada, o RDPL decide o tick aleatório do rebento em vez do bloco                                                                                                                                                                                                     |
| qualquer outra chave de crescimento | não         | como em Rebentos      | como em Rebentos                                  | `trees`, `steps`, `blocked`, `growBy`, `stepTicks`, `catchUp`, `catchUpLimit`, `bonemeal`, `bonemealTicks`, `bonemealChecks`, `biomes`, `needsSky`, `needsWater` e `waterRange` funcionam aqui do mesmo modo                                                                   |

Sem `trees`, uma regra só muda o que as suas outras chaves mudam. Uma regra sem nenhuma chave além de `saplings` regista um aviso e não faz nada.

Uma regra nunca lê `stages`, `soil`, `log`, `leaves`, `height`, `structure` ou `structures`: a fase do próprio bloco, o seu teste de sobrevivência e a sua própria árvore decidem isso. Uma regra que nomeia um dos teus blocos `sapling` do RDPL é ignorada com um aviso, porque o JSON desse bloco é a sua regra. Um bloco correspondente que não pode receber farinha de ossos e não recebe ticks aleatórios é ignorado com um aviso, já que o RDPL não tem maneira de o pôr a crescer.

Os rebentos do Dynamic Trees ficam sempre entregues ao Dynamic Trees. Uma regra que nomeie um é ignorada e o registo diz isso.

O crescimento por probabilidade e por tick aleatório precisa de randomTickSpeed acima de 0; com 0 nenhum desses cresce. Um rebento que o worldgen ou uma estrutura colocou sob uma regra `time` só começa a partir de um tick aleatório, pelo que com randomTickSpeed 0 espera, enquanto um rebento que um jogador plantou cresce.

## Propagação de flores

*fabrico, saque e comércio*

`<namespace>/flower_spreads/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Pó de osso na relva faz crescer relva alta e as flores próprias do bioma. Um ficheiro aqui acrescenta flores à tua escolha à volta do bloco, de qualquer mod, quer um jogador ou um distribuidor use o pó de osso. O crescimento vanilla continua a correr, pelo que estas flores vêm por cima dele. Sem ficheiro nada muda; um pacote que quer que a escolha seja do jogador põe uma entrada `config:` em `requires`, como descrito em Opções de pacotes.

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

| Chave      | Obrigatório | Valor                                                                                                      | Predefinição                                                               | O que faz                                                                                                                                                                                                            |
| ---------- | ----------- | ---------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | não         | lista de strings                                                                                           | nenhum                                                                     | Ids de mod que têm de estar carregados, ou opções `config:`, como em toda a parte.                                                                                                                                   |
| `on`       | não         | lista de ids de bloco, com `meta` (1.12.2) ou `properties` (1.20.1 e posteriores) como num grupo de dureza | `minecraft:grass` (1.12.2), `minecraft:grass_block` (1.20.1 e posteriores) | Blocos sobre os quais se usa o pó de osso. Serve qualquer bloco que o pó de osso consiga fazer crescer, como uma cultura.                                                                                            |
| `flowers`  | não         | lista de ids de bloco, com `meta` ou `properties`                                                          | nenhum                                                                     | Flores a colocar. Um bloco sem `meta` ou `properties` coloca qualquer um dos seus estados.                                                                                                                           |
| `oreDict`  | não         | lista de nomes de minério (apenas 1.12.2)                                                                  | nenhum                                                                     | Cada bloco registado com estes nomes de minério é acrescentado às flores.                                                                                                                                            |
| `tag`      | não         | lista de tags de bloco (1.20.1 e posteriores)                                                              | nenhum                                                                     | Cada bloco nestas tags é acrescentado às flores.                                                                                                                                                                     |
| `everyMod` | não         | bool                                                                                                       | `false`                                                                    | Quando `true`, acrescenta-se cada flor de cada mod: no 1.12.2 cada bloco de flor, no 1.20.1 e posteriores a tag `minecraft:small_flowers` sem a rosa murcha. `false`: só se acrescentam as flores nomeadas na lista. |
| `radius`   | não         | int, de 1 a 8                                                                                              | `3`                                                                        | Até onde do bloco, em círculo, podem ir as flores.                                                                                                                                                                   |
| `count`    | não         | int, de 1 a 64                                                                                             | `4`                                                                        | Máximo de flores colocadas por cada uso do pó de osso.                                                                                                                                                               |

Uma flor só vai para o ar, um bloco acima do nível do chão do bloco usado ou um bloco para cima ou para baixo, e só onde essa flor poderia ficar, nunca no bloco diretamente acima do usado. A lista de flores é lida a cada uso, por isso as tags e os nomes de minério que outros mods preenchem tarde também contam. Os ficheiros acumulam-se; usa-se o primeiro cujo `on` contém o bloco. Um ficheiro precisa de pelo menos um de `flowers`, `oreDict`, `tag` ou `everyMod`. Ao carregar, o registo mostra `Loaded N flower spread rule(s)`, e um ficheiro sem bloco `on` registado ou sem fonte de flores regista um erro e é ignorado. No 1.20.1 e posteriores, um ficheiro que usa `oreDict` regista um aviso para usar `tag`. São dados do servidor e não precisam de nada no cliente.

## Transportar

*fabrico, saque e comércio*

`<namespace>/carries/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Um jogador que se agacha e clica com o botão direito com a mão principal vazia apanha um bloco ou mob da lista, e agachado com o botão direito num bloco volta a pousá-lo na face clicada. Um bloco transportado mantém os dados da sua entidade de bloco e um mob transportado todos os dados da sua entidade. Quem transporta move-se a metade da velocidade, uma linha da barra de ação diz o que leva, e a carga fica nos dados do jogador depois da morte e ao voltar a ligar.

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "mypack:crate", "properties": { "facing": "north" } }],
  "mobs": ["minecraft:cow", "minecraft:sheep"]
}
```

| Chave                                                                                                   | Obrigatório | Valor                                               | Predefinição | O que faz                                                                                                                                                                                                                                                                                 |
| ------------------------------------------------------------------------------------------------------- | ----------- | --------------------------------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`                                                                                                | não         | lista de ids de bloco ou objetos de correspondência | nenhum       | Os blocos que podem ser transportados, do vanilla ou de um pack. Cada entrada escreve-se como uma entrada `blocks` da Mineração de filões: um id ou um objeto com `block` e `properties`. Um bloco que nada regista é ignorado com uma linha de registo                                   |
| `mobs`                                                                                                  | não         | lista de ids de entidade                            | nenhum       | Os mobs que podem ser transportados, por id de entidade, do vanilla ou de um pack. Um id que nada regista é ignorado com uma linha de registo                                                                                                                                             |
| `onDeath`                                                                                               | não         | `keep`, `drop`, `release`                           | `keep`       | O que acontece ao que é transportado quando o transportador morre. `keep`: continua nos dados do jogador. `drop`: um bloco cai como item, e um mob é libertado. `release`: um bloco é pousado onde o jogador morreu, ou cai como item se esse sítio estiver ocupado, e um mob é libertado |
| `includeVariants`                                                                                       | não         | booleano                                            | `false`      | `true`: os mobs listados neste ficheiro também cobrem as variantes de entidade baseadas neles. `false`: só são transportados os ids exatos                                                                                                                                                |
| `requires`                                                                                              | não         | lista de strings                                    | nenhum       | Ids de mod, espaços de nomes de pack ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                           |
| `advancement`                                                                                           | não         | texto                                               | nenhum       | Um avanço que o jogador tem de ter para apanhar o que este ficheiro lista. Sem ele, o ficheiro aplica-se a todos                                                                                                                                                                          |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não         | como num bloqueio de receita                        | nenhum       | O estatuto que o jogador precisa para apanhar o que este ficheiro lista, verificado como num bloqueio de receita. Quem não o tiver recebe a linha de recusa habitual                                                                                                                      |

Só ids, sem etiquetas. As estruturas de dois blocos, como portas, plantas altas e camas, não podem ser transportadas, nem os blocos protegidos ou com dureza abaixo de 0. Os passageiros de um mob são largados quando ele é apanhado, a trela não tem tratamento especial e nada é desenhado em quem transporta. Os dados transportados não passam pelo data fixer ao atualizar o jogo, e uma carga cujo bloco ou mob já não se resolve é apagada com uma linha de erro no registo. Um mob de pack agachado com interface de armazenamento é apanhado em vez de a abrir.

## Portas emparelhadas

*fabrico, saque e comércio*

`<namespace>/paired_doors/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Uma porta que fica ao lado de outra, com as dobradiças espelhadas, move-se com ela. Quando um jogador usa uma, um sinal de redstone a muda, ou um mob a abre ou fecha, a outra abre ou fecha da mesma forma, por isso uma porta dupla comporta-se como uma só. Sem ficheiro nada muda; um pack que queira que o emparelhamento seja escolha do jogador põe uma entrada `config:` em `requires`, como descrito em Opções de pacotes.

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

| Chave            | Obrigatório | Valor                                        | Predefinição | O que faz                                                                                                                                                                                                                                                                                |
| ---------------- | ----------- | -------------------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | não         | lista de strings                             | nenhuma      | Ids de mod, espaços de nomes de pack ou opções `config:` que têm de estar presentes, como nos restantes.                                                                                                                                                                                 |
| `blocks`         | não         | lista de ids de bloco ou objetos com `block` | nenhuma      | As portas que esta regra abrange. Escreve apenas ids: o estado do bloco de uma porta guarda a orientação, a dobradiça e o estado aberto, não o tipo, por isso não isola uma porta. Uma regra precisa de `blocks`, `tag` ou `all`, caso contrário regista uma linha de erro e é ignorada. |
| `tag`            | não         | lista de ids de tag de bloco                 | nenhuma      | As tags de bloco cujas portas esta regra abrange. Uma tag que não é um id de tag válido regista uma linha de erro e fica de fora.                                                                                                                                                        |
| `all`            | não         | booleano                                     | `false`      | Se `true`, conta cada porta de qualquer mod, sem lista. `false`: só contam as portas nomeadas na lista.                                                                                                                                                                                  |
| `unlessSneaking` | não         | booleano                                     | `true`       | Se `true`, um jogador agachado move apenas a porta que usou. `false`: agachar-se não faz diferença.                                                                                                                                                                                      |
| `mobs`           | não         | booleano                                     | `false`      | Se `true`, uma porta alterada por um mob, um comando ou código de outro mod move também o seu par. `false`: o comportamento atual, pelo que essa porta se move sozinha.                                                                                                                  |

Duas portas emparelham quando o par fica mesmo ao lado da porta, tem a dobradiça espelhada e a mesma orientação, é abrangido pela mesma regra, estava no mesmo estado aberto da porta antes da alteração e pode ser aberto à mão da mesma maneira. Uma porta que não pode ser aberta à mão, como a porta de ferro, só emparelha com outra desse tipo e segue o redstone e os mobs, mas um clique com a mão nunca move uma delas. Um sinal de redstone em qualquer das duas move ambas, e um par que o redstone mantém alimentado nunca é fechado pelo par. Tudo o que não é clique de jogador nem redstone conta como alteração de mob, e o par só a segue se `mobs` for verdadeiro. Um clique move o par apenas se o jogador puder usar as duas portas segundo as regras de claim, e uma alteração de redstone ou de mob apenas se as duas portas tiverem o mesmo dono de claim. Jogadores falsos nunca movem um par, e alçapões e portões de vedação não estão incluídos. Um carregamento regista `Loaded N paired door rule(s)`, e um ficheiro que não nomeia nenhum bloco registado nem uma tag válida regista uma linha de erro e é ignorado.

## Conversões de pistão

*fabrico, saque e comércio*

`<namespace>/piston_conversions/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Transforma um bloco noutro quando um pistão o empurra: o bloco move-se um passo e assenta como o novo bloco. Uma entrada também pode transformar um item largado noutro quando um bloco empurrado se move para o seu espaço. Um ficheiro tem um objeto ou uma lista de objetos, cada um com um `block` ou um `item`.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]", "maxPerPush": 1 },
  { "item": "minecraft:sugar_cane", "becomes": { "item": "minecraft:paper" }, "requires": ["mypack"] }
]
```

| Chave                                     | Valor                                             | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                          |
| ----------------------------------------- | ------------------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id de bloco, ou objeto com `block` e `properties` | nenhuma      | O bloco que um empurrão converte. Um id abrange todos os estados desse bloco; um objeto com `properties` abrange só os estados com esses valores. Um bloco desconhecido regista uma linha e ignora a entrada. Um id `namespace:name:meta` de 1.12.2 regista um aviso e abrange todos os estados do bloco. Indica `block` ou `item`, nunca os dois. |
| `item`                                    | id de item                                        | nenhum       | O item largado que um empurrão converte, como `namespace:name`, com o NBT entre chavetas depois, se for preciso.                                                                                                                                                                                                                                   |
| `becomes`                                 | id de bloco ou objeto                             | nenhum       | Obrigatório. Para um `block`, em que se transforma, com `[propriedade=valor,...]` se for preciso; as propriedades não indicadas ficam com as predefinições do bloco. Para um `item`, um objeto com as chaves `item` e `count` de [Conversões de explosões](#conversões-de-explosões).                                                              |
| `minHarvestLevel`                         | número                                            | nenhuma      | Só entradas de `block`. O bloco empurrado tem de exigir pelo menos este nível de colheita.                                                                                                                                                                                                                                                         |
| `maxPerPush`                              | número                                            | `0`          | O máximo de conversões que esta entrada faz num empurrão. `0` é sem limite.                                                                                                                                                                                                                                                                        |
| `when`                                    | objeto                                            | nenhuma      | As chaves de [Quando](08-game-modes.md#quando) de um cartão, verificadas onde o bloco empurrado assenta.                                                                                                                                                                                                                                           |
| `script`, `scriptFile`, `args`, `include` | como de costume                                   | nenhuma      | [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). Um valor verdadeiro converte; `false` ou uma falha deixa as coisas como estão, e uma falha regista uma linha no log.                                                                                                                                               |
| `requires`                                | lista de textos                                   | nenhuma      | Ids de mod, espaços de nomes de pacote ou opções `config:` que têm de estar presentes, como nos restantes.                                                                                                                                                                                                                                         |

As entradas de `item` e as que têm `maxPerPush`, `when` ou um script correm só no servidor, por isso um cliente vê o bloco antigo a mover-se e o novo quando assenta.

Só um empurrão converte: um pistão pegajoso que puxa um bloco de volta deixa-o como está. Uma regra com `properties` ganha a uma regra para o bloco inteiro, e quando duas entradas nomeiam o mesmo bloco ou estado, ganha a lida por último. Quando duas entradas nomeiam o mesmo item, ganha a primeira lida. Os blocos que o pistão parte em vez de mover, como as flores, não são convertidos, e um item largado só se converte através de uma entrada `item`. O bloco mostra o aspeto novo enquanto se move, e um mundo gravado a meio de um empurrão guarda o bloco novo. Num servidor cujos jogadores não têm o pacote, veem o bloco antigo a mover-se e o novo quando aterra. Cada recarregamento começa sem regras, por isso retirar um ficheiro faz parar a conversão. Um carregamento regista `Loaded N piston conversion(s)`, onde N conta cada bloco inteiro e cada estado de bloco isolado que as regras abrangem.

## Conversões de itens no mundo

*fabrico, saque e comércio*

`<namespace>/item_in_fluid/*.json`, `<namespace>/burn_conversions/*.json`

O caminho do ficheiro dá-lhe o nome no log e mais nada o lê, por isso vários ficheiros acumulam-se.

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
{ "item": "minecraft:oak_log", "becomes": { "item": "minecraft:charcoal" }, "ticks": 40, "requires": ["mypack"] }
```

| Chave                                     | Tipo            | Predefinição | O que faz                                                                                                                                                                                                                                                          |
| ----------------------------------------- | --------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`                                    | id de item      | nenhuma      | O item largado que converte, como `namespace:name`, com o NBT entre chavetas depois, se for preciso. Um item desconhecido regista uma linha com o nome do ficheiro e o id, e o ficheiro é ignorado. Obrigatório, exceto se `inputs` for indicado.                  |
| `inputs`                                  | lista           | nenhuma      | Só `item_in_fluid`, em vez de `item`. Objetos com `item`, `count` (`1`) e `consume` (`true`: os itens são gastos; `false`: só têm de estar lá). Todos têm de estar no mesmo espaço de bloco.                                                                       |
| `fluid`                                   | nome de fluido  | nenhuma      | Só `item_in_fluid`, obrigatória. O fluido em que o item tem de estar: `water`, `lava`, o nome de fluido de outro mod ou o id do seu bloco. Fluido parado e a correr contam ambos. Um nome que não corresponde a nenhum fluido colocável ignora o ficheiro.         |
| `fluidConsume`                            | booleano        | `false`      | Só `item_in_fluid`. `true`: o bloco de fluido é removido pela conversão.                                                                                                                                                                                           |
| `ticks`                                   | número          | `20` / `0`   | Em `item_in_fluid`, quantos ticks do jogo (20 por segundo) o item tem de permanecer no fluido; sair dele recomeça a contagem. Em `burn_conversions`, quanto tempo o item tem de sofrer dano de fogo antes de se converter, `0` de imediato; entretanto fica ileso. |
| `becomes`                                 | objeto          | nenhuma      | Obrigatório. Em que o item se transforma, com as chaves abaixo.                                                                                                                                                                                                    |
| `when`                                    | objeto          | nenhuma      | As chaves de [Quando](08-game-modes.md#quando) de um cartão, verificadas onde o item está.                                                                                                                                                                         |
| `script`, `scriptFile`, `args`, `include` | como de costume | nenhuma      | [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). O script vê o item largado como `entity`. Um valor verdadeiro converte; `false` ou uma falha deixa-o como está, e uma falha regista uma linha no log.                              |
| `requires`                                | lista           | nenhuma      | Ids de mod, espaços de nomes de pack ou opções `config:` que têm de estar presentes, como nos restantes.                                                                                                                                                           |

| Chave de `becomes` | Tipo        | Predefinição | O que faz                                                                                                                       |
| ------------------ | ----------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------- |
| `item`             | id de item  | nenhuma      | O resultado, como `namespace:name`, com NBT a seguir se for preciso, como `mod:sword{Tier:2}`. Opcional com `block` ou `fluid`. |
| `count`            | número      | `1`          | Quantos resultados dá cada item de entrada, ou cada conjunto de `inputs`.                                                       |
| `block`            | id de bloco | nenhuma      | Só `item_in_fluid`. O bloco que toma o lugar do fluido. Não junto com `fluid`.                                                  |
| `fluid`            | fluido      | nenhuma      | Só `item_in_fluid`. O fluido que toma o lugar do original. Não junto com `block`.                                               |

Com `block`, `fluid` ou `fluidConsume`, uma conversão de cada vez acontece e gasta um de cada entrada, ou `count` de cada uma em `inputs`.

Cada item de uma pilha largada é convertido: 16 de areia com `count` 2 dão 32 bolas de argila. O resultado toma o lugar do item largado, e o que não cabe numa pilha cai ao lado em mais pilhas. Quando dois ficheiros convertem o mesmo item (no mesmo fluido), vence o primeiro lido.

Uma conversão por fogo acontece em qualquer dano de fogo: lava, um bloco de fogo, um fluido a arder, ou um item já em chamas. O resultado não arde. Fica na lava ou no fogo sem dano até ser apanhado ou desaparecer, e continua sem dano depois de gravar e recarregar. Um item que o fogo não pode ferir (um resistente ao fogo, como equipamento de netherite) nunca sofre conversão por fogo, já que nem a lava nem um bloco de fogo o danificam.

A lava destrói um item em poucos ticks, por isso um ficheiro `item_in_fluid` para `lava` precisa de `ticks` 1, de uma entrada resistente ao fogo, ou de uma conversão por fogo.

O tempo que um item passou num fluido fica gravado com ele. As duas pastas são lidas de novo a cada recarregamento. Um carregamento regista `Loaded N item in fluid conversion(s)` e `Loaded N burn conversion(s)` para cada pasta que tenha alguma.

## Comportamentos do dispensador

*fabrico, saque e comércio*

`<namespace>/dispenser_behaviors/*.json`

O caminho do ficheiro dá-lhe o nome no log e mais nada o lê, por isso vários ficheiros acumulam-se.

Decide o que um dispensador faz com um item. Um ficheiro tem um objeto ou uma lista de objetos.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:oak_sapling" },
  { "item": ["mypack:dust", "#forge:dusts/redstone"], "action": "none", "requires": ["mypack"] },
  { "food": true, "when": { "dimensionIs": "overworld" }, "scriptFile": "scripts/feed.js" }
]
```

| Chave                                     | Tipo            | Predefinição            | O que faz                                                                                                                                                                                                                                                                                                                                   |
| ----------------------------------------- | --------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | texto ou lista  | nenhuma                 | Os itens que o dispensador trata. Cada um é `namespace:name`, com o NBT entre chavetas depois, se for preciso, ou `#` e uma tag de item. `*` não é aceite. Um item desconhecido regista uma linha.                                                                                                                                          |
| `food`                                    | booleano        | `false`                 | `true`: só correspondem os itens de comida, e sem `item` corresponde cada item de comida.                                                                                                                                                                                                                                                   |
| `action`                                  | texto           | nenhum                  | Uma das ações abaixo. Uma desconhecida regista uma linha no log com o nome do ficheiro e ignora a entrada. Pode ser omitida quando há um script.                                                                                                                                                                                            |
| `when`                                    | objeto          | nenhum                  | As chaves de [Quando](08-game-modes.md#quando) de um cartão, verificadas no dispensador. Quando falha, tenta-se a regra seguinte para o item e depois o comportamento que o item tinha antes.                                                                                                                                               |
| `script`, `scriptFile`, `args`, `include` | como de costume | nenhum                  | [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). O script vê `world`, `pos`, `facing` (um nome), `stack` e `rdpl`. Um valor verdadeiro significa que tratou o item e tem de reduzir a pilha ele próprio. `false` ou `null` executa `action`. Um script que falha não altera nada e regista uma linha no log. |
| `block`                                   | id de bloco     | o bloco do próprio item | Só `place`. O bloco colocado à frente do dispensador, como `namespace:name`, com `[propriedade=valor,...]` se for preciso. Um bloco desconhecido ignora a entrada.                                                                                                                                                                          |
| `entity`                                  | id de entidade  | nenhuma                 | Só `shoot`, obrigatória. A entidade criada à frente do dispensador. Um id desconhecido, ou nenhum, ignora a entrada.                                                                                                                                                                                                                        |
| `speed`                                   | número          | `1.1`                   | Só `shoot`. A velocidade a que a entidade sai do dispensador.                                                                                                                                                                                                                                                                               |
| `inaccuracy`                              | número          | `6.0`                   | Só `shoot`. Quanto o disparo se pode desviar da frente. `0` voa em linha reta.                                                                                                                                                                                                                                                              |
| `requires`                                | lista           | nenhuma                 | Ids de mod, espaços de nomes de pack ou opções `config:` que têm de estar presentes, como nos restantes.                                                                                                                                                                                                                                    |

| Ação    | O que o dispensador faz                                                                                                                                       |
| ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Cospe um item, como o vanilla faz para um item que não tem comportamento.                                                                                     |
| `place` | Coloca o bloco à sua frente se esse sítio for substituível, como o ar, e gasta um item. Caso contrário, larga o item.                                         |
| `shoot` | Cria a entidade à sua frente, a deslocar-se na direção para onde o dispensador está virado, e gasta um item.                                                  |
| `fluid` | Coloca à sua frente o fluido que o item tem, como um balde cheio, e deixa o recipiente vazio na ranhura. Sem fluido, ou sem sítio substituível, larga o item. |
| `none`  | Não faz nada e mantém a pilha. O dispensador toca o seu clique de falha.                                                                                      |

A entrada substitui o comportamento que o item tinha, incluindo o próprio de um item do pacote. Quando duas entradas correspondem à mesma pilha, a lida por último é experimentada primeiro. Uma regra cujo script devolve `false` ou `null` e não tem `action` passa para a regra seguinte, e depois para o comportamento que o item tinha antes. As regras carregam quando o servidor arranca, e cada carregamento repõe primeiro os comportamentos do jogo, por isso retirar um ficheiro restaura-os. Um carregamento regista `Loaded N dispenser behavior(s)`.

## Conversões de explosões

*fabrico, saque e comércio*

`<namespace>/explosion_conversions/*.json`

O caminho do ficheiro dá-lhe o nome no log e mais nada o lê, por isso vários ficheiros acumulam-se.

Transforma um bloco ou um item largado noutro quando uma explosão o apanha. Um ficheiro tem um objeto ou uma lista de objetos, cada um com `block` ou `item`.

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]" },
  { "item": "minecraft:raw_iron", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| Chave                                     | Tipo                                              | Predefinição | O que faz                                                                                                                                                                                                                                                     |
| ----------------------------------------- | ------------------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id de bloco, ou objeto com `block` e `properties` | nenhuma      | Um bloco que a explosão partiria. Um id abrange todos os estados desse bloco; um objeto com `properties` abrange só os estados com esses valores. Um bloco desconhecido regista uma linha e ignora a entrada. Indica `block` ou `item`, nunca os dois.        |
| `item`                                    | id de item                                        | nenhuma      | Um item largado que a explosão apanha, como `namespace:name`, com o NBT entre chavetas depois, se for preciso. Um item desconhecido regista uma linha e ignora a entrada.                                                                                     |
| `becomes`                                 | id de bloco/objeto                                | nenhuma      | Obrigatório. Para um `block`, o bloco que fica no seu lugar, como `namespace:name`, com `[propriedade=valor,...]` se for preciso. Para um `item`, um objeto com as chaves abaixo.                                                                             |
| `chance`                                  | número                                            | `1.0`        | De 0 a 1. A probabilidade de cada bloco apanhado ou pilha largada se converter.                                                                                                                                                                               |
| `when`                                    | objeto                                            | nenhuma      | As chaves de [Quando](08-game-modes.md#quando) de um cartão, verificadas no bloco ou item.                                                                                                                                                                    |
| `script`, `scriptFile`, `args`, `include` | como de costume                                   | nenhuma      | [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). Um valor verdadeiro converte; `false` ou uma falha deixa as coisas como estão, e uma falha regista uma linha no log. O script de uma entrada de item vê o item como `entity`. |
| `requires`                                | lista                                             | nenhuma      | Ids de mod, espaços de nomes de pack ou opções `config:` que têm de estar presentes, como nos restantes.                                                                                                                                                      |

| Chave de `becomes` | Tipo       | Predefinição | O que faz                                                                            |
| ------------------ | ---------- | ------------ | ------------------------------------------------------------------------------------ |
| `item`             | id de item | nenhum       | O resultado, como `namespace:name`, com o NBT entre chavetas depois, se for preciso. |
| `count`            | número     | `1`          | Quantos resultados dá cada item de entrada.                                          |

Um bloco convertido não é partido nem deixa nada cair: torna-se o novo bloco onde estava. Uma regra com `properties` vence uma regra para o bloco inteiro, e quando duas entradas nomeiam o mesmo bloco ou estado, vence a lida por último. Um item convertido toma o lugar do item largado, e a explosão não lhe faz mal. Cada item de uma pilha é convertido, e o que não cabe numa pilha cai ao lado em mais pilhas. Quando duas entradas nomeiam o mesmo item, vence a primeira lida. Só as explosões no servidor convertem. Cada recarregamento começa sem regras, por isso retirar um ficheiro faz parar a conversão. Um carregamento regista `Loaded N explosion conversion(s)`.

## Injeções de saque

*fabrico, saque e comércio*

`data/<namespace>/loot_injections/*.json`

Um ficheiro aqui acrescenta pools a uma tabela de saque que já existe, seja do vanilla ou de um mod, sem a substituir como faz um ficheiro em `loot_tables/`. O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Um pool injetado é acrescentado depois de correrem as [Remoções de saque](#remoções-de-saque), por isso uma remoção nunca o tira.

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

| Chave        | Obrigatório                             | Valor                             | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                 |
| ------------ | --------------------------------------- | --------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | não                                     | lista de strings                  | nenhuma      | Ids de mod, espaços de nomes de pack ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                                                                                                           |
| `target`     | sim, a menos que `targetType` seja dado | string ou lista de strings        | nenhuma      | As tabelas a que o ficheiro acrescenta. Cada entrada é um id de tabela (um nome sem espaço de nomes recebe `minecraft:`), `@namespace` para cada tabela desse espaço de nomes, ou `/regex/`, que tem de corresponder a todo o `namespace:path`                                                                                                                            |
| `targetType` | sim, a menos que `target` seja dado     | string                            | nenhuma      | Restringe as tabelas por tipo: `chest` (`chests/`), `block` (`blocks/`), `entity` (`entities/`), `fishing` (`gameplay/fishing`), `gift` (`gameplay/hero_of_the_village/` e `gameplay/cat_morning_gift`), `barter` (`gameplay/piglin_bartering`) ou `archaeology` (`archaeology/`). Com `target` também, ambos têm de corresponder. Qualquer outro valor ignora o ficheiro |
| `pools`      | sim                                     | lista de objetos de pool de saque | nenhuma      | Pools de tabela de saque comuns, escritos como num ficheiro de `data/<namespace>/loot_tables/`. Cada um é acrescentado a todas as tabelas que o ficheiro visa. Dá a cada pool injetado o seu próprio `name`, porque um pool cujo nome já está na tabela é registado e ignorado                                                                                            |
| `where`      | não                                     | objeto                            | nenhuma      | `dimensions`, `environments`, `seasons`, `biomes` e `structures`. Acrescentado como condição a cada pool do ficheiro, para o pool só sair nesse sítio. Sem ele, vale em todo o lado                                                                                                                                                                                       |

Qualquer tabela de saque pode também usar a condição de script e a função de script próprias do RDPL, num conjunto injetado ou em qualquer outro sítio.

A condição `rdpl:script` recebe as chaves de [Quando](08-game-modes.md#quando) de um cartão e as chaves de script, escritas diretamente na condição. O jogador é quem matou, senão avalia-se o mob saqueado, senão a posição. Um erro conta como falso.

```json
{ "condition": "rdpl:script", "tag": "guard", "scriptFile": "scripts/rare_drop.js" }
```

A condição `rdpl:standing` recebe `advancement`, `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast` e `dietCount`, avaliadas como nos [bloqueios de itens](#bloqueios-de-itens). O jogador é quem matou; senão, o jogador para quem a tabela é sorteada, como quem abre um baú. Sem jogador, falha.

A condição `rdpl:where` recebe `dimensions`, `environments`, `seasons`, `biomes` e `structures` e verifica-se quando a posição do drop está dentro de todas as chaves dadas. Sem posição, uma chave que precisa dela falha, mas `dimensions` e `seasons` são avaliadas na mesma.

A função `rdpl:script` executa um script sobre a pilha largada. Vê `item`, `entity` (o mob saqueado), `player` (quem matou), `pos` e `rdpl`. Uma pilha de itens que devolva substitui o item largado; `false`, `null` ou uma falha mantêm-no. Precisa de `script` ou `scriptFile`.

```json
{ "function": "rdpl:script", "scriptFile": "scripts/polish.js", "args": { "value": 5 } }
```

Ambas recebem [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

- Define `lootInjections` na categoria `data` da configuração como `false` para desligar a pasta. As tabelas de saque são dados do servidor, por isso o servidor basta.
- As chaves `target` e `targetType` funcionam da mesma forma em [Remoções de saque](#remoções-de-saque).
- [Funções e condições de saque que o RDPL acrescenta](#funções-e-condições-de-saque-que-o-rdpl-acrescenta) podem ser usadas num pool injetado.

## Remoções de saque

*fabrico, saque e comércio*

`data/<namespace>/loot_removals/*.json`

Um ficheiro aqui edita uma tabela de saque que já existe, seja do vanilla ou de um mod: retira entradas, muda o peso, a quantidade ou o item de uma entrada, ajusta um pool, ou esvazia a tabela, sem substituir a tabela como faz um ficheiro em `data/<namespace>/loot_tables/`. Um ficheiro pode nomear várias tabelas com `target` e `targetType` (as mesmas chaves de [Injeções de saque](#injeções-de-saque)), e vários ficheiros para a mesma tabela aplicam-se todos.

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

| Chave        | Tipo                                                     | Significado                                                                                                                                                                                                                                                  |
| ------------ | -------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | lista de strings                                         | Ids de mod, espaços de nomes de pack ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                              |
| `target`     | string ou lista de strings                               | As tabelas que o ficheiro edita: um id de tabela (um nome sem espaço de nomes recebe `minecraft:`), `@namespace` para cada tabela desse espaço de nomes, ou `/regex/` comparado com todo o `namespace:path`. Necessário, a menos que `targetType` seja dado. |
| `targetType` | string                                                   | `chest`, `block`, `entity`, `fishing`, `gift`, `barter` ou `archaeology`: só tabelas desse tipo. Com `target` também, ambos têm de corresponder. Qualquer outro valor ignora o ficheiro.                                                                     |
| `clear`      | booleano, predefinição `false`                           | `true` remove todos os pools. A tabela fica vazia, e todas as outras chaves são ignoradas. `false`: os pools são mantidos como escritos.                                                                                                                     |
| `entries`    | array de `{pool, entry}` ou `{pool, item ou entry, set}` | `{pool, entry}` remove a entrada `entry` do pool `pool`. Um objeto com `set` edita entradas em vez disso, ver abaixo.                                                                                                                                        |
| `items`      | array de ids de item ou objetos de item                  | Remove cada entrada desse item, em todos os pools, também dentro de alternativas, grupos e sequências. Um objeto testa o item com mais pormenor, ver abaixo.                                                                                                 |
| `pools`      | array de objetos                                         | Altera um pool no lugar, ver abaixo.                                                                                                                                                                                                                         |
| `replace`    | objeto, id de item para id de item                       | Cada entrada de item de topo do primeiro item, em todos os pools, passa a dar o segundo. Peso, qualidade, funções e condições mantêm-se.                                                                                                                     |

Um objeto `items` aceita estas chaves, e uma entrada que não testa nenhuma delas é ignorada:

| Chave                  | Valor                             | O que testa                                                                                                                                                               |
| ---------------------- | --------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`                   | id de item                        | O item é este                                                                                                                                                             |
| `enchanted`, `damaged` | booleano                          | A pilha está, ou não está, encantada ou danificada                                                                                                                        |
| `nbt` ou `component`   | objeto ou string NBT              | A pilha tem estas tags, como correspondência NBT parcial. `component` é um alias de `nbt`: as duas chaves significam o mesmo nesta versão, e dar as duas ignora a entrada |
| `allOf`, `anyOf`       | lista não vazia de formas de item | Todas, ou pelo menos uma, das formas corresponde. Uma forma é um id de item ou um objeto com estas chaves                                                                 |
| `not`                  | uma forma de item                 | A forma não corresponde                                                                                                                                                   |

Um objeto `entries` com `set` altera as entradas que encontra e não remove nada. Precisa de exatamente um de `item` (cada entrada de item desse item) ou `entry` (a entrada desse nome), e `pool` é opcional; sem ele, valem todos os pools:

| Chave (dentro de `set`) | Valor                              | O que faz                                                                                                                       |
| ----------------------- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `weight`                | número inteiro, 0 a 1000000        | O peso da entrada                                                                                                               |
| `quality`               | número inteiro, -1000000 a 1000000 | A qualidade da entrada                                                                                                          |
| `count`                 | número ou `{min, max}`             | Uma função `set_count` acrescentada depois das funções da própria entrada. Uma entrada que não é de item ignora-a, com um aviso |

Um objeto `pools` precisa de `pool` e de pelo menos uma das outras chaves:

| Chave        | Valor                       | O que faz                                                                                   |
| ------------ | --------------------------- | ------------------------------------------------------------------------------------------- |
| `pool`       | nome do pool                | O pool a alterar, encontrado da forma como `entries` o encontra                             |
| `rolls`      | número ou `{min, max}`      | Substitui as jogadas do pool                                                                |
| `bonusRolls` | número ou `{min, max}`      | Substitui as jogadas de bónus do pool                                                       |
| `conditions` | lista de condições de saque | Substitui cada condição do pool, por isso `[]` deixa-o sem nenhuma                          |
| `functions`  | lista de funções de saque   | Acrescentada às funções do próprio pool, depois das funções de cada entrada de item do pool |

- `pool` corresponde primeiro ao nome de um pool. Quando nenhum pool tem esse nome, `main` é o primeiro pool e `pool<N>` o pool no índice N, contando a partir de 0.
- As entradas não têm nomes, por isso `entry` corresponde ao que a entrada dá: um id de item, um id de tag ou um id de tabela de saque. Um pacote que nomeia uma entrada com um `entryName` próprio, como no 1.12.2, tem de usar o id do item.
- Um `items` simples ignora as funções de uma entrada, por isso remove a entrada seja qual for a quantidade, o dano ou o NBT que daria. Um objeto `items` que testa `enchanted`, `damaged` ou `nbt` só pode ser avaliado pela pilha que a tabela sorteia, por isso remove as pilhas que correspondem do que a tabela dá, em vez de remover a entrada. Uma entrada `tag` que daria o item mantém-se, por isso nomeia a tag em `entry`.
- `replace` mantém as funções de cada entrada.
- Num ficheiro a ordem é remoções de `entries`, `items`, `replace`, `entries` com `set` e depois `pools`.
- Uma entrada `alternatives`, `group` ou `sequence` que fique sem filhos também é removida.
- As remoções correm antes de `loot_injections`, por isso um pool injetado nunca é removido. Um mod que acrescenta à tabela depois do RDPL mantém o que acrescentou.
- Um pool, entrada ou item que não corresponde a nada produz um aviso no `rdpl.log`, para o pacote continuar a funcionar quando um mod é retirado.
- Definir `lootRemovals` como `false` na configuração desliga-as. As tabelas de saque são dados do servidor, por isso o servidor basta.
- Uma tabela não pode tirar o que um mob deixa cair do equipamento dele (o arco ou a espada de um esqueleto); [Itens largados por mobs](#itens-largados-por-mobs) tira por item, seja qual for a origem.

## Funções e condições de saque que o RDPL acrescenta

*fabrico, saque e comércio*

Para além das funções e condições de saque do próprio vanilla, o RDPL acrescenta mais duas, que podem ser usadas numa tabela de `data/<namespace>/loot_tables/` ou num pool de um ficheiro `loot_injections/` ou `loot_removals/`.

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

| Nome                        | Chave                                            | Valor                                 | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| --------------------------- | ------------------------------------------------ | ------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minecraft:toggle_tooltips` | `toggles`                                        | objeto de id de tooltip para booleano | Uma função de saque. `true` mostra essa parte da descrição do item, `false` esconde-a, alterando as `HideFlags` do item. Os ids são `minecraft:enchantments`, `minecraft:attribute_modifiers`, `minecraft:unbreakable`, `minecraft:can_destroy`, `minecraft:can_place_on`, e `minecraft:stored_enchantments`, `minecraft:dyed_color`, `minecraft:potion_contents`, `minecraft:jukebox_playable`, que partilham uma flag. Outro id é ignorado, com um aviso |
| `slots`                     | objeto de nome de ranhura para predicado de item | objeto                                | Um membro do `predicate` de uma condição `entity_properties`. Cumpre-se quando, para cada nome de ranhura indicado, pelo menos uma ranhura com esse nome tem um item que corresponde ao predicado. Um nome de ranhura desconhecido ou não suportado faz a tabela falhar ao ser lida                                                                                                                                                                        |

## Alimentos de reprodução

*criaturas e perigos*

`<namespace>/breeding/*.json`

O nome do ficheiro é à sua escolha, só a pasta é lida, e vários ficheiros somam-se.

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye"], "temptSpeed": 1.2 }
  ]
}
```

| Chave        | Obrigatório | Valor                 | Predefinição | O que faz                                                                   |
| ------------ | ----------- | --------------------- | ------------ | --------------------------------------------------------------------------- |
| `entity`     | sim         | id da entidade        | nenhum       | O animal, pelo seu id exato. As subclasses não são reconhecidas             |
| `items`      | sim         | lista de ids de itens | nenhum       | Os alimentos                                                                |
| `temptSpeed` | não         | número                | `1.0`        | A velocidade a que o animal segue um jogador que tem um destes itens na mão |

Estes são somados ao que o animal já aceita. Alimentam o animal como o seu próprio alimento: clicar com o botão direito põe um adulto apaixonado e acelera um bebé. Cavalos, burros, mulas e lamas têm de estar domesticados e crescidos, como com uma cenoura dourada, e o alimento não cura nem faz crescer um potro. Um animal que já segue o seu próprio alimento segue também um jogador que tenha estes itens, à velocidade `temptSpeed`; os outros não começam a seguir. Um animal de um mod funciona pelo seu id, a menos que a sua própria classe decida sozinha o que come.

## Itens largados por mobs

*fabrico, saque e comércio*

`<namespace>/mob_drops/*.json`

Um ficheiro aqui muda o que os mobs indicados largam quando morrem: tira itens dos drops, venham de onde vierem (a tabela de saque ou o equipamento vestido e na mão), e acrescenta pilhas, opcionalmente conforme o que o assassino segura ou o dano que matou o mob. Funciona em qualquer mob, do vanilla ou de outro mod, o que a `dropChance` de uma variante de entidade não consegue. Vários ficheiros acumulam-se. Primeiro correm todas as remoções, depois cada acréscimo pela ordem dos ficheiros, por isso uma verificação `unlessDropped` vê os acréscimos anteriores.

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

Um ficheiro pode trocar um drop por outro, e um acréscimo pode depender de um drop que já lá esteja, dar experiência, ou pedir a Sorte do assassino:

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

| Chave                                                                                                          | Obrigatório                   | Valor                                               | Predefinição | O que faz                                                                                                                                                                                                                                                                        |
| -------------------------------------------------------------------------------------------------------------- | ----------------------------- | --------------------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                                                                                                     | sim                           | lista de ids de entidade ou tipos                   |              | Os mobs a que o ficheiro se aplica, pelo id de registo ou pelo tipo (`#monster`, `#creature`, `#ambient`, `#water_creature`)                                                                                                                                                     |
| `strip`                                                                                                        | não                           | lista de ids de item ou `#tag`                      | nenhum       | Retirados dos drops desses mobs                                                                                                                                                                                                                                                  |
| `stripTagged`                                                                                                  | não                           | booleano                                            | `false`      | `true`: uma pilha com NBT além do dano (encantada, com nome) é retirada dos drops, como faz `strip`. `false`: é mantida                                                                                                                                                          |
| `except`                                                                                                       | não                           | lista de nomes, tipos, equipas ou tags de entidades | nenhum       | Mobs que o ficheiro deixa de fora mesmo que `entities` os indique, nas mesmas formas                                                                                                                                                                                             |
| `requires`                                                                                                     | não                           | lista de textos                                     | nenhum       | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar presentes, como em qualquer definição                                                                                                                                                                    |
| `includeVariants`                                                                                              | não                           | booleano                                            | `false`      | `true`: uma variante de entidade também conta como a entidade em que se baseia, por isso uma variante de `minecraft:zombie` segue a regra listada para o zombie. `false`: só conta o id exato                                                                                    |
| `replace`                                                                                                      | não                           | objeto, id de item para id de item                  | nenhum       | Cada drop do primeiro item passa a ser o segundo, mantendo a quantidade mas não o NBT da pilha antiga. Corre depois de `strip` e antes de `adds`. Um ficheiro só com `replace` é válido                                                                                          |
| `when`                                                                                                         | não                           | objeto                                              | nenhum       | Julga o mob onde está: as chaves de mundo como em `where`, mais `script`, que vê o mob como `entity`. Chaves que precisam de um jogador, como `advancement` ou um estatuto, não são verificadas para um mob. Um mob que a falha é saltado pelo ficheiro                          |
| `ranks`                                                                                                        | não                           | lista de nomes de patentes                          | qualquer     | O ficheiro aplica-se só a um mob de uma destas [patentes](05-creatures-and-hazards.md#níveis-de-mobs). Ausente significa todos os mobs, com ou sem patente                                                                                                                       |
| `where`                                                                                                        | não                           | objeto                                              | nenhum       | `dimensions`, `environments`, `seasons`, `biomes` e `structures`, verificados no mob. Ausente significa em todo o lado. Também permitido num acréscimo                                                                                                                           |
| `adds`                                                                                                         | não                           | lista de objetos                                    | nenhum       | Pilhas acrescentadas aos drops                                                                                                                                                                                                                                                   |
| `adds[].item`                                                                                                  | sim, a menos que `experience` | id de item                                          |              | O que é acrescentado                                                                                                                                                                                                                                                             |
| `adds[].count`                                                                                                 | não                           | número inteiro, ou `{min, max}`                     | `1`          | Tamanho da pilha                                                                                                                                                                                                                                                                 |
| `adds[].chance`                                                                                                | não                           | número de 0 a 1                                     | `1.0`        | Sorteado uma vez por abate                                                                                                                                                                                                                                                       |
| `adds[].killerHolds`                                                                                           | não                           | lista de ids de item ou `#tag`                      | nenhum       | A mão principal do assassino segura um destes                                                                                                                                                                                                                                    |
| `adds[].damageTypes`                                                                                           | não                           | lista de ids de tipo de dano                        | nenhum       | O dano que mata é um destes. Um nome sem namespace quer dizer `minecraft:`, por isso `fireworks` é dano de fogo de artifício, e os tipos de dano de mods também funcionam                                                                                                        |
| `adds[].requireAll`                                                                                            | não                           | booleano                                            | `false`      | `true`: todos os indicados têm de se cumprir. `false`: basta `killerHolds` ou `damageTypes`. Sem nenhum dos dois, o acréscimo aplica-se sempre                                                                                                                                   |
| `adds[].unlessDropped`                                                                                         | não                           | lista de ids de item ou `#tag`                      | nenhum       | Salta o acréscimo quando os drops, incluindo os acréscimos anteriores, já têm um destes                                                                                                                                                                                          |
| `adds[].killerWears`                                                                                           | não                           | lista de ids de item ou `#tag`                      | nenhum       | O assassino, um jogador, usa um destes numa ranhura de armadura ou numa ranhura do Curios. Somado a `killerHolds`: ambos têm de se verificar                                                                                                                                     |
| `adds[].advancement`                                                                                           | não                           | `namespace:path`                                    | nenhum       | O acréscimo só se aplica quando um jogador matou o mob e tem este avanço                                                                                                                                                                                                         |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | não                           | como num bloqueio de receita                        | nenhum       | O estatuto que o jogador assassino precisa, verificado como num bloqueio de receita. Um abate feito por algo que não seja um jogador nunca cumpre nenhum                                                                                                                         |
| `adds[].ifDropped`                                                                                             | não                           | lista de ids de item                                | nenhum       | O acréscimo só se aplica quando os drops, incluindo os acréscimos anteriores, têm pelo menos um destes                                                                                                                                                                           |
| `adds[].experience`                                                                                            | não                           | número ou `baixo-alto`                              | nenhum       | Orbes de experiência geradas no mob quando o acréscimo se aplica, sorteadas de forma uniforme dentro do intervalo. Sem `item`, o acréscimo dá só a experiência. `chance`, as condições do abate e `runs` aplicam-se como para um item. `count` e `looting` alteram apenas o item |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | não                           | número decimal                                      | nenhum       | A Sorte do jogador que fez o abate tem de ser pelo menos, ou no máximo, este valor. Um abate por algo que não seja um jogador nunca cumpre nenhum                                                                                                                                |
| `adds[].runs`                                                                                                  | não                           | id de função                                        | nenhum       | Uma função executada sempre que o acréscimo se aplica, como o jogador assassino, ou no mob quando nenhum jogador o matou                                                                                                                                                         |
| `adds[].script`                                                                                                | não                           | texto                                               | nenhum       | Texto de script em linha, no lugar de `adds[].scriptFile`, nunca os dois. Vê `entity`, o mob, com `drops` ao lado. Devolver `"cancel"` limpa as quedas do mob                                                                                                                    |
| `adds[].scriptFile`                                                                                            | não                           | `scripts/<nome>.js`                                 | nenhum       | Um ficheiro de script executado da mesma forma que `adds[].script`, no lugar dele                                                                                                                                                                                                |
| `adds[].args`                                                                                                  | não                           | objeto                                              | nenhum       | Os valores que o script lê como `args`. Um valor que não seja um objeto é registado e ignorado                                                                                                                                                                                   |
| `adds[].include`                                                                                               | não                           | `scripts/<nome>.js` ou uma lista deles              | nenhum       | Ficheiros de script que correm primeiro, no mesmo âmbito que o script                                                                                                                                                                                                            |
| `adds[].looting`                                                                                               | não                           | int                                                 | `0`          | Itens extra acrescentados por cada nível de Pilhagem na arma do assassino                                                                                                                                                                                                        |
| `adds[].playerOnly`                                                                                            | não                           | booleano                                            | `false`      | `true`: o acréscimo só se aplica quando um jogador matou o mob, por isso um abate por `/kill`, fogo ou outro mob não acrescenta nada                                                                                                                                             |

Os mobs só largam o equipamento vestido e na mão quando um jogador os matou ou quando a chance de drop do item passa de 1, por isso uma remoção de equipamento só aparece nesse tipo de abate. `mobDrops` na configuração, na categoria `data`, desliga a pasta. Os drops são dados do servidor, por isso o servidor basta.

Um ficheiro pode também trazer um `script` ou `scriptFile` próprio, que corre depois das remoções e dos acrescentos. Um script aí que devolve `"cancel"` limpa todos os itens largados desse mob. Todo o contrato dos scripts está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

## Saque de jogadores

*fabrico, saque e comércio*

`<namespace>/player_loot/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

O jogo não dá aos jogadores nenhuma tabela de saque própria: a morte larga apenas o inventário, e não há nome de tabela que um pacote possa substituir. O RDPL acrescenta uma, sorteada quando um jogador morre:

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

`add` larga os itens da tabela juntamente com o inventário, o que serve para recompensas por abates. `replace` descarta o inventário e larga apenas o que a tabela sortear. Uma entrada `replace` nunca descarta um item [vinculado à alma](#itens-vinculados-à-alma).

Com `rollOnKeepInventory` definido como `false`, as mortes sob `keepInventory` (e as mortes em modo espectador, que mantêm sempre o inventário) não sorteiam nada. Ativá-lo mantém as mortes dispendiosas em mundos com keep-inventory.

Vários ficheiros acumulam-se, cada um avaliado à sua maneira. Se alguma entrada aplicável for `replace`, o inventário é limpo uma única vez antes do sorteio, pelo que uma entrada `add` a seu lado continua a ser entregue.

A tabela é uma tabela de saque normal procurada pelo nome: pode estar no pacote em `loot_tables/entities/player.json`, ser qualquer tabela vanilla ou de mods, e ser alcançada por `loot_injections`. Contexto de saque: o jogador que morre é a entidade saqueada, o assassino (se existir) é o jogador que matou, e a fonte de dano está definida, pelo que `killed_by_player`, `entity_properties`, `random_chance_with_looting` e o resto se comportam todos normalmente.

Uma função de saque é própria do RDPL, utilizável em qualquer tabela com uma entidade saqueada: `rdpl:killed_name` dá ao item largado o nome da vítima. `format` molda o nome apresentado (`%s` é a vítima, por predefinição apenas o nome), e `tag` escreve antes o nome simples numa chave de texto NBT, para itens que o leem por si próprios.

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "%s's Skull" } ] }
```

**Mods de sepulturas.** Os itens sorteados juntam-se aos itens largados normais na morte antes de qualquer mod de sepulturas os ler, pelo que acabam na sepultura com tudo o resto (`replace` põe o conteúdo da tabela na sepultura em vez do inventário). Não é preciso configurar nada.

`dropLoose` contorna por completo a lista de itens largados: os itens são colocados diretamente no mundo, pelo que os mods de sepulturas nunca os veem; o inventário vai para a sepultura, os itens da tabela ficam no chão para o assassino. Usa-o para espólios que pertencem ao assassino e não à sepultura da vítima. Sem um mod de sepulturas muda pouco. Ressalva: os itens existem antes de algo a jusante poder cancelar os itens largados, pelo que as entradas que não devem sobreviver a uma morte cancelada devem deixá-lo em `false`.

Uma entrada com script corre depois da sua tabela, se tiver uma, e um script que devolve `"cancel"` limpa as quedas dessa morte, tal como numa queda de mob. O contrato completo do script está em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

Define `playerLoot` na categoria `data` da config como `false` para desativar a pasta por completo.

## Itens vinculados à alma

*fabrico, saque e comércio*

`<namespace>/soulbound/*.json`

O nome do ficheiro é escolhido por si; apenas a pasta é lida, e vários ficheiros acumulam-se. Cada ficheiro faz uma marca: exatamente um de `enchantment`, `items` ou `nbt` vai nele, e um ficheiro sem nenhum deles ou com mais de um é registado no registo e ignorado. Uma pilha marcada fica com o jogador através da morte e do renascimento, sujeita às chaves abaixo.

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
| `enchantment`                                                               | um de três  | id de encantamento               |                                                  | Qualquer encantamento registado: um do pacote, do vanilla ou de outro mod. Uma pilha com o encantamento em nível 1 ou superior fica marcada. Um id desconhecido é registado uma vez e o ficheiro ignorado no momento da utilização                                                                       |
| `items`                                                                     | um de três  | lista de ids de itens            |                                                  | Marca esses itens sejam quais forem as tags. Na 1.12.2, um id aceita `:meta` ou `:*` depois dele, como em `tooltips`; nas versões modernas, apenas o id                                                                                                                                                  |
| `nbt`                                                                       | um de três  | nome de tag                      |                                                  | Marca uma pilha cuja própria tag raiz (dado personalizado na 1.21 e superiores) tem esse booleano como verdadeiro                                                                                                                                                                                        |
| `loseChance`                                                                | não         | 0 a 1                            | `0`                                              | Probabilidade por morte de a marca desaparecer: um nível para `enchantment` (o último nível remove o encantamento), a flag para `nbt`. As marcas de `items` não podem ser perdidas, por isso a chave é ignorada aí com uma linha no registo. 0 nunca, 1 sempre, valores intermédios não são arredondados |
| `rollOnKeepInventory`                                                       | não         | booleano                         | `false`                                          | Se a probabilidade é sorteada numa morte que manteve o inventário (regra keepInventory ou espectador): `true` sorteia, `false` ignora. Mesmo nome e predefinição de `player_loot`                                                                                                                        |
| `graves`                                                                    | não         | `player` ou `grave`              | `player`                                         | `player`: o item é retirado do inventário no início da morte, por isso nenhum mod de túmulos ou lista de itens largados o vê. `grave`: ele segue com os itens largados; um mod de túmulos que o tome mantém-no, senão regressa ao jogador no renascimento                                                |
| `loseFirst`                                                                 | não         | booleano                         | `false`                                          | `false`: o item regressa nesta morte e volta sem a marca perdida. `true`: o sorteio vem primeiro, e um item que perdeu toda a marca cai como qualquer outro item                                                                                                                                         |
| `keepVanishing`                                                             | não         | booleano                         | `false`                                          | `false`: um item com a Maldição do Desaparecimento continua a desaparecer, como no vanilla. `true`: a marca prevalece                                                                                                                                                                                    |
| `baubles`                                                                   | não         | booleano                         | `false`                                          | `true`: um item marcado usado num espaço do Curios também é mantido, e volta ao mesmo espaço ao renascer se estiver livre. Nesta linha os espaços são os do Curios, que a 1.12.2 chama Baubles. Precisa do Curios; sem ele a chave não faz nada                                                          |
| `tooltip`                                                                   | não         | chave de idioma ou texto simples | `rdpl.tooltip.soulbound` (lê "Vinculado à alma") | A linha mostrada. Uma cadeia vazia não mostra nenhuma. Uma chave de idioma quando um ficheiro de idioma carregado a tem, texto simples caso contrário, como faz `tooltips`                                                                                                                               |
| `advancement`                                                               | não         | `namespace:path`                 | nenhum                                           | O avanço que o jogador que morre precisa para esta marca manter alguma coisa. Sem ele, a marca não se aplica a esse jogador                                                                                                                                                                              |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | não         | como num bloqueio de receita     | nenhum                                           | O estatuto que o jogador que morre precisa para esta marca manter alguma coisa, verificado como num bloqueio de receita. `tag` aceita um nome ou uma lista. Uma marca que não se aplica ao jogador não marca nada nessa morte                                                                            |

Uma pilha que corresponde a várias entradas fica marcada se qualquer uma corresponder. `graves` é `player` se alguma entrada correspondente o disser, cada entrada `enchantment` ou `nbt` correspondente sorteia a sua própria probabilidade, e cada `tooltip` distinto e não vazio mostra uma linha.

**Na morte.** Um item marcado é retirado do inventário no início da morte, antes que qualquer outro mod ou a lista de itens largados o leia. No modo `player` fica fora dos itens largados, por isso nenhum mod de túmulos o vê, e regressa ao jogador no renascimento. No modo `grave` segue com os itens largados: um mod de túmulos que o tome mantém-no, e senão regressa no renascimento. Se outro mod cancelar a morte, como faz um efeito tipo totem, cada item retirado volta ao inventário.

**keepInventory e espectador.** O vanilla mantém o inventário inteiro nestas mortes, por isso nada é retirado. A probabilidade só é sorteada quando `rollOnKeepInventory` é verdadeiro, a mesma regra que `player_loot` segue.

**Substituir.** Uma tabela de `player_loot` no modo `replace` nunca descarta um item vinculado à alma.

**Maldição do Desaparecimento.** O vanilla destrói um item com a Maldição do Desaparecimento antes que os itens largados existam, por isso um item com essa maldição e `keepVanishing` verdadeiro segue sempre o modo `player`. Com `keepVanishing` falso, desaparece como no vanilla.

**O que não alcança.** Só o inventário do vanilla é lido. Itens em slots do Curios e de outros mods não são alcançados.

**Config.** Define `soulbound` na categoria `data` da config como `false` para desligar a funcionalidade: nenhum ficheiro é lido, nenhum item é mantido e nenhuma dica é desenhada. A marcação funciona apenas com o servidor e clientes vanilla. A dica fica desligada quando `vanillaClients` é `true`, e precisa do mod no cliente.

## Variedade alimentar

*fabrico, saque e comércio*

`<namespace>/diets/*.json`

O nome do ficheiro é livre, só a pasta é lida e só um ficheiro vale. Se houver vários, o primeiro carregado é usado e os restantes são registados no log e ignorados.

Normalmente um alimento sacia o mesmo, por muitas vezes que seja comido. Com um ficheiro aqui, um alimento que já está entre as refeições recentes do jogador sacia menos, e uma dieta variada sacia mais. Sem o ficheiro nada muda e nada é registado.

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

| Chave         | Obrigatório | Valor                                  | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------- | ----------- | -------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `memory`      | não         | int ≥ 1                                | `10`         | Quantas refeições cada jogador recorda; a mais antiga é esquecida primeiro                                                                                                                                                                                                                                                                                                                                                                         |
| `repeat`      | não         | lista de float ≥ 0                     | `[1.0]`      | O multiplicador para a 1.ª, 2.ª, 3.ª vez que o mesmo alimento aparece entre as refeições recordadas; a última entrada repete-se                                                                                                                                                                                                                                                                                                                    |
| `variety`     | não         | lista de objetos                       | nenhum       | Cada objeto tem `distinct` (int ≥ 1) e `multiplier` (float ≥ 0): quando as refeições recordadas reúnem essa quantidade de alimentos diferentes, o ganho é multiplicado por `multiplier`                                                                                                                                                                                                                                                            |
| `groups`      | não         | lista de textos                        | nenhum       | IDs de itens ou etiquetas de itens com `#` à frente; um alimento que corresponde conta como essa entrada, por isso uma etiqueta é um só alimento; vale a primeira correspondência                                                                                                                                                                                                                                                                  |
| `exempt`      | não         | lista de texto                         | nenhum       | IDs de item ou etiquetas de itens com `#` à frente; uma comida que corresponde a uma entrada é deixada em paz: não é lembrada nem contada, e o seu ganho nunca muda. Tem prioridade sobre `groups`                                                                                                                                                                                                                                                 |
| `effects`     | não         | lista de objetos                       | nenhum       | Dentro de um objeto `variety`: efeitos de poção dados depois de cada refeição enquanto esse escalão for o mais alto que o jogador alcançou. Cada um tem `potion`, `duration` em ticks (predefinição `1200`), `amplifier`, `ambient` e `showParticles` (predefinição `false`)                                                                                                                                                                       |
| `runs`        | não         | ID de função                           | nenhum       | Dentro de um objeto `variety`: uma função executada como o jogador na refeição que o leva a esse escalão vindo de baixo, uma vez por travessia                                                                                                                                                                                                                                                                                                     |
| `script`      | não         | texto                                  | nenhum       | Dentro de um objeto `variety`: texto de script em linha, executado com `runs` na mesma refeição, uma vez por cada subida de escalão. Nunca com `scriptFile` no mesmo escalão                                                                                                                                                                                                                                                                       |
| `scriptFile`  | não         | `scripts/<nome>.js`                    | nenhum       | Dentro de um objeto `variety`: um ficheiro de script executado da mesma forma que `script`                                                                                                                                                                                                                                                                                                                                                         |
| `args`        | não         | objeto                                 | nenhum       | Dentro de um objeto `variety`: os valores que o script lê como `args`. Um valor que não seja um objeto é registado e ignorado                                                                                                                                                                                                                                                                                                                      |
| `include`     | não         | `scripts/<nome>.js` ou uma lista deles | nenhum       | Dentro de um objeto `variety`: ficheiros de script que correm primeiro, no mesmo âmbito que o script                                                                                                                                                                                                                                                                                                                                               |
| `keepOnDeath` | não         | objeto                                 | nenhum       | Ao reaparecer depois de morrer, o novo jogador recebe a fome e a saturação do anterior, cada uma limitada ao intervalo `hunger` ou `saturation`, um par `[min, max]` entre 0 e 20 que por predefinição é `[0, 20]`. Sem a chave, a reposição do vanilla mantém-se. Um ficheiro que contém apenas esta chave não é um ficheiro de dieta: não define a dieta e não conta como o único ficheiro de dieta. Vale o primeiro ficheiro que define a chave |
| `tooltip`     | não         | true ou false                          | `false`      | `true`: cada item alimentar ganha mais uma linha na descrição, mostrando se o jogador já comeu esse alimento, se nunca o comeu ou se não conta. Precisa do pack também no cliente. `false`: as descrições dos alimentos ficam como estão                                                                                                                                                                                                           |
| `messages`    | não         | objeto                                 | —            | Linha na barra de ação depois de comer: `repeat` se o multiplicador de repetição for inferior a 1, `variety` se superior; texto, chave de idioma ou `""`; predefinição `rdpl.diet.*`                                                                                                                                                                                                                                                               |

Um valor inválido regista um erro no log com o nome do ficheiro e esse ficheiro é ignorado. Uma poção que não existe é ignorada ao dar o efeito. `runs` dispara outra vez se refeições saírem da memória, o jogador descer abaixo do escalão e voltar a subir até ele. Uma entrada de `exempt` que não corresponde a nada regista um aviso no log com o nome do ficheiro e da entrada, e só ela é ignorada; o resto do ficheiro é carregado.

Onde quer que uma condição de equipa ou de pontuação seja lida, como o `when` de uma carta, uma passagem ou uma recompensa de corações ganhos, `dietAtLeast` (int ≥ 1) funciona ao lado dela: vale enquanto as refeições lembradas do jogador tiverem pelo menos esse número de comidas diferentes, com `groups` aplicados. Com `"dietCount": "lifetime"` ao lado, conta todos os alimentos diferentes que o jogador já comeu, em vez de só as refeições recordadas; `"dietCount": "memory"` é o valor por defeito e o comportamento antigo. Sem um ficheiro de Variedade alimentar, nunca é cumprida e o log regista um erro.

Quando um jogador acaba de comer, o que o alimento realmente restaurou de fome e saturação (depois dos limites do próprio jogo) é multiplicado por um único fator. O fator é a entrada de `repeat` correspondente ao número de vezes que esse alimento já está entre as refeições recordadas (a 1.ª entrada se não está nenhuma vez), vezes o escalão de `variety` com o maior `distinct` atingido, qualquer que seja a posição dele no ficheiro. `distinct` é o número de alimentos diferentes entre as refeições recordadas, contando a atual, depois de cortar a lista em `memory`. O ganho de fome é arredondado a um ponto inteiro de fome e a nova fome fica entre 0 e 20. A saturação muda pelo mesmo fator, sem passar da nova fome. No exemplo acima, a segunda maçã seguida restaura metade, e o quarto alimento diferente recordado restaura 1,25 vez.

Vale para todos os alimentos do jogo base, de mods e de packs, incluindo os definidos em `overrides`. Um alimento que dá 1 ou mais pontos de fome é sempre recordado, mesmo quando o jogador já está com a fome cheia e nada é restaurado, por isso uma maçã dourada comida com a fome cheia também conta. Um alimento que não dá pontos de fome só conta quando a refeição aumenta a fome ou a saturação; poções e leite nunca contam. O que não se come com um item, como um bolo, fica de fora. O histórico é guardado por jogador e mantém-se depois da morte e de reiniciar.

Além das refeições recordadas, cada jogador tem uma lista vitalícia: cada alimento diferente que já comeu, com `groups` e `exempt` aplicados, nunca cortada por `memory`. Mantém-se depois da morte e de reiniciar. Um jogador cujo save é anterior à lista recebe o preenchimento uma vez, a partir das refeições recordadas. A lista só é lida onde um pack pede `dietCount` `lifetime`, numa recompensa ou perda de corações e em qualquer `dietAtLeast`; `repeat` e `variety` usam sempre as refeições recordadas.

## Aldeões e trocas

*fabrico, saque e comércio*

`<namespace>/villagers/*.json`

O caminho do ficheiro é o nome de registo da profissão, pelo que `mypack/villagers/jeweller.json` regista `mypack:jeweller`, que uma troca passa então a indicar em `profession`.

```json
{
  "jobSite": "mypack:gem_bench",
  "workSound": "minecraft:entity.villager.work_toolsmith"
}
```

| Chave       | Obrigatório | Valor         | Predefinição | O que faz                                                                                                                                                                                                                                                                        |
| ----------- | ----------- | ------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `jobSite`   | não         | nome de bloco | nenhum       | O bloco que um aldeão reclama para assumir esta profissão, como a mesa de ferraria faz de um ferramenteiro. Sem um, nenhum bloco atribui a profissão: como no 1.12.2, um aldeão que nasce ou é criado recebe-a ao acaso, mantém-na e, sem bloco onde trabalhar, nunca reabastece |
| `workSound` | não         | nome de som   | nenhum       | O que toca enquanto trabalha nesse bloco                                                                                                                                                                                                                                         |

As carreiras são uma ideia do 1.12.2 que o jogo já não tem: uma profissão é um único conjunto de trocas, pelo que um pacote que tinha duas carreiras inclui dois ficheiros de aldeão. O aspeto do aldeão é uma textura normal, incluída em `assets/<namespace>/textures/entity/villager/profession/<name>.png` e `textures/entity/zombie_villager/profession/<name>.png`, exatamente onde o jogo guarda as suas. Uma troca que nomeie uma profissão vanilla do 1.12.2 juntamente com a sua `career`, como `minecraft:smith` com `armor`, vai para a profissão em que essa carreira se tornou, aqui `minecraft:armorer`. O `texture` e o `zombieTexture` de um ficheiro 1.12.2, uma pele inteira que um pacote inclui, são copiados para esses dois caminhos quando o pacote não tem nada lá, e a pele é desenhada por cima da do próprio aldeão.

### Trocas

*aldeões e trocas*

`<namespace>/trades/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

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

| Chave          | Obrigatório | Valor             | Predefinição | O que faz                                                                                                          |
| -------------- | ----------- | ----------------- | ------------ | ------------------------------------------------------------------------------------------------------------------ |
| `profession`   | sim         | nome de profissão |              | De quem é esta troca. Um nome vanilla do 1.12.2 com a sua `career` também é lido, ver acima                        |
| `level`        | não         | número inteiro    | `1`          | Em que nível de trocas aparece, de 1 a 5. Um nível superior junta-se ao nível 5, o mais alto que um aldeão alcança |
| `buy`          | sim         | pilha             | nenhum       | O que o aldeão aceita, escrito como uma pilha (ver abaixo). Uma troca sem item de compra ou de venda é ignorada    |
| `buySecondary` | não         | pilha             | nenhum       | Um segundo item que o aldeão aceita juntamente com `buy`, escrito da mesma forma                                   |
| `sell`         | sim         | pilha             | nenhum       | O que o aldeão entrega, escrito como uma pilha (ver abaixo)                                                        |
| `maxUses`      | não         | número inteiro    | `12`         | Vezes que pode ser usada antes de bloquear                                                                         |
| `xp`           | não         | número inteiro    | `2`          | Experiência que o aldeão ganha por troca para o seu nível seguinte                                                 |

Um ficheiro também pode remover trocas antes de adicionar as suas.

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

| Chave                | Obrigatório | Valor                                              | Predefinição | O que faz                                                                                                                                  |
| -------------------- | ----------- | -------------------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `clear`              | não         | lista                                              | nenhum       | Entradas que removem trocas, juntamente com `trades` ou em vez dele                                                                        |
| `clear[].profession` | sim         | nome de profissão                                  |              | De que profissão remover trocas. Também se lê um nome vanilla do 1.12.2                                                                    |
| `clear[].career`     | não         | nome de carreira                                   | todas        | Limita uma profissão do 1.12.2 a uma só carreira                                                                                           |
| `clear[].level`      | não         | número inteiro                                     | todos        | Que nível esvaziar, de `1` a `5`. Qualquer outro número regista um erro e ignora a entrada                                                 |
| `clear[].requires`   | não         | lista de IDs de mods ou espaços de nomes do pacote | nenhum       | A entrada é ignorada a menos que todos estejam presentes                                                                                   |
| `clear[].sells`      | não         | seletores de item                                  | nenhum       | Remove só as trocas cujo item de resultado corresponde; as restantes trocas da carreira ficam                                              |
| `clear[].buys`       | não         | seletores de item                                  | nenhum       | Remove só as trocas com um item de preço que corresponda em qualquer uma das duas ranhuras de preço; as restantes trocas da carreira ficam |

`sells` e `buys` aceitam um nome ou uma lista deles: `mod:item`, `mod:*` para um mod inteiro, `#tag` e `@tab:Label`. Com os dois, uma troca tem de corresponder a ambos para sair. Uma remoção com `sells` ou `buys` retira as trocas correspondentes das listas que a profissão já tem, dentro do `level` que indicar, e deixa as restantes. Um seletor que não corresponde a nenhum item regista uma linha no log com o ficheiro e o seletor, e essa entrada não remove nada.

Esvaziar remove as trocas dadas pelo vanilla e por outros mods, depois de cada mod adicionar as suas e antes das do seu pacote. Uma profissão do 1.12.2 sem carreira abrange todas as profissões em que as suas carreiras se tornaram, pelo que `minecraft:farmer` esvazia o agricultor, o pescador, o pastor e o fabricante de setas. Os aldeões que já têm trocas mantêm-nas. Esvaziar o nível 1 sem adicionar nada deixa um aldeão que não pode negociar. As trocas do pacote passam agora a vir depois das dos outros mods no mesmo nível.

Uma pilha é `item` com `min` (`1`) e `max` (`min`), pelo que um preço fixo é apenas `min`. Um `nbt` opcional guarda dados do item como texto, na mesma forma do 1.12.2.

Uma troca também pode depender do jogador que abre a janela. Quem não cumpre uma condição não vê a troca, e os outros jogadores não são afetados. Todas as condições têm de se verificar ao mesmo tempo, e são avaliadas sempre que a janela é aberta.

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

| Chave                       | Obrigatório | Valor                             | Predefinição | O que faz                                                                                                                                                                                                                                                                |
| --------------------------- | ----------- | --------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancement`               | não         | `namespace:path`                  | nenhuma      | Só um jogador com este progresso vê a troca                                                                                                                                                                                                                              |
| `notTeam`                   | não         | texto ou lista                    | nenhuma      | A troca fica escondida de um membro destas equipas do marcador                                                                                                                                                                                                           |
| `anyTeam`                   | não         | booleano                          | `false`      | `true`: só um jogador numa equipa do marcador vê a troca                                                                                                                                                                                                                 |
| `team`                      | não         | nome da equipa                    | nenhuma      | Só um membro desta equipa do marcador vê a troca                                                                                                                                                                                                                         |
| `scoreOf`                   | não         | `player` ou `team`                | `player`     | De quem é a linha que o `objective` lê: a do próprio jogador, ou a linha da equipa do jogador                                                                                                                                                                            |
| `objective`, `scoreAtLeast` | não         | texto, inteiro                    | nenhuma      | Só um jogador cuja pontuação no objetivo seja pelo menos este valor vê a troca. São precisos os dois, e um jogador sem pontuação não passa                                                                                                                               |
| `priceScale`                | não         | objeto                            | nenhuma      | Multiplica a quantidade de `buy` por `clamp(1 + score * perPoint, min, max)`, arredondada, no mínimo 1 e no máximo o tamanho da pilha. `objective` e `perPoint` são obrigatórios, `min` é `0.0` por predefinição e `max` `10.0`, e um jogador sem pontuação conta como 0 |
| `dimensions`                | não         | lista de ids ou nomes de dimensão | nenhum       | Só é oferecida enquanto o aldeão está numa destas dimensões, pelo nome, como `the_nether`, ou pelo id completo, como `minecraft:the_nether`                                                                                                                              |
| `environments`              | não         | lista de nomes de ambiente        | nenhum       | Só é oferecida enquanto um destes ambientes está ativo na posição do aldeão. Isto é uma condição da troca; a lista `trades` de um ambiente é outra forma de dar outras trocas a um aldeão                                                                                |
| `seasons`                   | não         | lista de nomes de estação         | nenhum       | Só é oferecida enquanto a dimensão do aldeão está numa destas estações                                                                                                                                                                                                   |

`priceScale` altera só `buy`, nunca `buySecondary`, e o custo escalado continua a receber por cima a procura e a reputação do próprio jogo. O jogo distingue uma troca condicional das outras trocas do aldeão pela profissão e pelos itens (`buy`, `buySecondary` e `sell`), por isso dá-lhe itens que nenhuma outra troca dessa profissão use. Duas trocas do pack com os mesmos itens: a segunda é ignorada e registada no log. Os aldeões cujas trocas já foram geradas mantêm-nas.

---

## Comerciante ambulante

*fabrico, saque e comércio*

`<namespace>/wandering_traders/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

O comerciante ambulante tem duas pools de trocas, uma genérica e uma rara. Um ficheiro acrescenta trocas a qualquer uma delas, e pode remover primeiro trocas, da mesma forma que um ficheiro de trocas de aldeões.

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

| Chave                   | Obrigatório | Valor             | Predefinição | O que faz                                                                                           |
| ----------------------- | ----------- | ----------------- | ------------ | --------------------------------------------------------------------------------------------------- |
| `trades`                | não         | lista             | nenhum       | Trocas acrescentadas ao comerciante ambulante                                                       |
| `trades[].sell`         | sim         | pilha             |              | O que o comerciante entrega: `item`, `min`, `max`, `nbt`, como numa troca de aldeão                 |
| `trades[].buy`          | sim         | pilha             |              | O primeiro item de preço, escrito como `sell`                                                       |
| `trades[].buySecondary` | não         | pilha             | nenhum       | O segundo item de preço, escrito como `sell`                                                        |
| `trades[].maxUses`      | não         | número inteiro    | `12`         | Vezes que pode ser usada antes de bloquear                                                          |
| `trades[].xp`           | não         | número inteiro    | `2`          | Experiência que o jogador ganha por troca                                                           |
| `trades[].rare`         | não         | booleano          | `false`      | `true`: a troca entra na pool rara; `false`: a pool genérica                                        |
| `trades[].requires`     | não         | lista de mods     | nenhum       | A troca é ignorada a menos que todos estejam carregados                                             |
| `clear`                 | não         | lista             | nenhum       | Entradas que removem trocas, juntamente com `trades` ou em vez dele                                 |
| `clear[].rare`          | não         | booleano          | ambas        | `true`: só a pool rara; `false`: só a pool genérica; se omitido: as duas                            |
| `clear[].requires`      | não         | lista de mods     | nenhum       | A entrada é ignorada a menos que todos estejam presentes                                            |
| `clear[].sells`         | não         | seletores de item | nenhum       | Remove só as trocas cujo item de resultado corresponde; as restantes ficam                          |
| `clear[].buys`          | não         | seletores de item | nenhum       | Remove só as trocas com um item de preço que corresponda em qualquer uma das duas ranhuras de preço |

Esvaziar remove as trocas dadas pelo vanilla e por outros mods, depois de cada mod adicionar as suas e antes das do seu pacote. `sells` e `buys` aceitam um nome ou uma lista deles, como num esvaziamento de aldeão, e um seletor que não corresponde a nenhum item regista uma linha, e essa entrada não remove nada. As condições de aldeão, como `advancement` ou `team`, não se aplicam a um comerciante ambulante. O jogo não consegue escolher uma troca rara de uma pool vazia, por isso, quando os esvaziamentos deixariam a pool rara vazia e nenhuma troca rara é acrescentada, as trocas raras mantêm-se e uma linha de erro indica os ficheiros. A pool genérica pode ficar vazia.

---

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](03-blocks-and-items-2.md) · [Seguinte →](05-creatures-and-hazards.md)
