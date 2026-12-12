[Índice](../../HOWTO.md#português-portugal) · [← Anterior](05-creatures-and-hazards-1.md) · [Seguinte →](06-the-world-1.md)

## Ordens de trabalho

*criaturas e perigos*

`<namespace>/orders/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se. Um ficheiro contém uma lista `orders` e, a seu lado, três definições para o pacote inteiro; o primeiro ficheiro que define uma decide-a.

Uma ordem é um trabalho que as variantes de entidade indicadas como encarregados fazem para um jogador: escavam os blocos que ela indica dentro da sua área, ou transportam os seus itens de outros baús, e levam o que obtêm até ao seu baú. Todas as formas de abrir uma funcionam a partir de um cliente vanilla:

- **Uma placa.** Coloca uma placa em cima ou ao lado de um baú e escreve a palavra `sign` da ordem na primeira linha. A ordem abre nesse baú, e a segunda linha da placa mostra quantos itens ainda são pretendidos. Partir a placa, ou o baú, cancela-a.
- **Uma ferramenta.** Clica com o botão direito num trabalhador, sem agachar, com uma ferramenta do tipo `tool` da ordem. O trabalhador fica com a ferramenta, qualquer ferramenta que tivesse volta para ti, e executa a ordem no baú mais próximo dentro da sua área.
- **Um baú de reserva.** Muda o nome de um baú para `stockName` numa bigorna e coloca-o. Cada item da sua primeira fila é mantido reposto até uma pilha completa: os trabalhadores vão buscá-lo a outros baús dentro da área da primeira ordem `haul` do pacote, sob os encarregados, a prioridade e a área dessa ordem.
- **Um terreno de aldeia.** Um terreno que indica um `orderSign` ergue ele próprio a placa. O baú tem de estar mesmo por baixo da placa ou ao lado, e o modelo do terreno tem de o conter. Qualquer trabalhador livre que os `takers` da ordem indiquem (um que nenhum jogador contratou e que não está em nenhuma equipa) pode trabalhá-la, e ela cria trabalhadores livres como qualquer ordem. Não paga pontos, saque nem função, porque nenhum jogador a abriu; dá-lhe `standing` para a manter aberta. Uma placa cuja palavra não corresponde a nenhuma ordem regista um erro quando o seu chunk é carregado. Num terreno de mapa de estruturas rodado, a placa fica posicionada em relação à área do mapa inteiro, pelo que, com uma peça mais pequena do que a sua célula, fica deslocada pelo tamanho da célula menos a largura da peça.

```json
{
  "stockName": "Stock",
  "hire": "minecraft:emerald",
  "spawnCap": 1,
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
      "sign": "Mine",
      "tool": "pickaxe",
      "areaByTier": [8, 16, 24, 32],
      "limit": 64,
      "workers": 2,
      "priority": 1,
      "speed": 1.5,
      "wins": "mypack:ore_done",
      "points": 5,
      "loot": "mypack:miner_reward",
      "takers": ["mypack:miner", "team:Red", "tag:digger"]
    },
    {
      "job": "farm",
      "blocks": "cropWheat",
      "sign": "Farm",
      "tool": "hoe",
      "standing": 64,
      "area": 12,
      "takers": ["mypack:farmer"]
    },
    {
      "job": "haul",
      "blocks": "logWood",
      "sign": "Haul",
      "deliver": "chest",
      "takers": ["mypack:porter"]
    }
  ]
}
```

Mais duas ordens. A primeira mantém os seus trabalhadores fora de terrenos que o jogador que a abriu não pode escavar. A segunda abre só para jogadores que obtiveram um progresso e pertencem a uma equipa, e só no inverno e no overworld. Um jogador que não cumpre os requisitos vê "You cannot open that order yet" e a ordem fica fechada.

```json
{
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
      "sign": "Mine",
      "tool": "pickaxe",
      "claims": "owner",
      "takers": ["mypack:miner"]
    },
    {
      "job": "gather",
      "blocks": "logWood",
      "sign": "Chop",
      "advancement": "mypack:foresters_guild",
      "anyTeam": true,
      "seasons": ["winter"],
      "dimensions": ["0"],
      "takers": ["mypack:logger"]
    }
  ]
}
```

Definições ao lado de `orders`:

| Chave       | Obrigatório | Valor          | Predefinição | O que faz                                                                                                                                                                                                                                   |
| ----------- | ----------- | -------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stockName` | não         | texto          | `Stock`      | O nome que faz de um baú colocado um baú de reserva, comparado sem distinguir maiúsculas de minúsculas. Vazio desativa os baús de reserva                                                                                                   |
| `hire`      | não         | nome de item   | nenhum       | Contrata um trabalhador livre: clica com o botão direito nele com este item, sem agachar, e passa a ser teu e o item é consumido. Um trabalhador livre não pertence a nenhum jogador nem a nenhuma equipa. Metadados como `minecraft:dye:4` |
| `spawnCap`  | não         | número inteiro | `1`          | Quantos trabalhadores uma ordem pode gerar no seu baú quando nenhum lá chega. `0` não gera nenhum                                                                                                                                           |

Chaves de ordem:

```json
{
  "job": "gather",
  "blocks": "oreIron",
  "wins": {
    "runs": "mypack:ore_done",
    "scriptFile": "scripts/ore_done.js",
    "args": { "bonus": 2 },
    "include": [ "scripts/lib/common.js" ]
  }
}
```

| Chave                                                                                                         | Obrigatório           | Valor                              | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------------------------------------------------------------------------------------------------------- | --------------------- | ---------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `job`                                                                                                         | sim                   | `gather`, `mine`, `farm` ou `haul` |              | `gather` e `mine` escavam os blocos que `blocks` indica, como o próprio bloco ou como aquilo que larga, sempre que um dos lados esteja aberto ao ar ou a um bloco que não é um cubo completo. `farm` colhe culturas totalmente crescidas e volta a plantar cada uma com as suas próprias sementes. `haul` leva os itens que `blocks` indica de outros baús e contentores para o baú da ordem                                     |
| `blocks`                                                                                                      | sim, exceto em `farm` | nome do dicionário de minérios     | nenhum       | O que a ordem pretende, como `oreIron`, `logWood` ou `cropWheat`, comparado sem distinguir maiúsculas de minúsculas. Numa ordem `farm`, limita as culturas colhidas às que o largam                                                                                                                                                                                                                                              |
| `area`                                                                                                        | não                   | número inteiro                     | `16`         | A que distância do baú o trabalho chega, em blocos ao longo de cada eixo                                                                                                                                                                                                                                                                                                                                                         |
| `areaByTier`                                                                                                  | não                   | lista de números inteiros          | nenhum       | O alcance consoante o nível de colheita da ferramenta do trabalhador: a primeira entrada sem ferramenta ou com nível 0, depois uma entrada por nível, e a última entrada para todos os níveis além do fim. Substitui `area`                                                                                                                                                                                                      |
| `deliver`                                                                                                     | não                   | `chest` ou `self`                  | `chest`      | `chest` leva o que é recolhido ao baú da ordem. `self` guarda-o no armazenamento do próprio trabalhador, e a ordem conta-o à medida que é recolhido                                                                                                                                                                                                                                                                              |
| `limit`                                                                                                       | não                   | número inteiro                     | `64`         | Quantos itens a ordem pretende antes de se fechar                                                                                                                                                                                                                                                                                                                                                                                |
| `standing`                                                                                                    | não                   | número inteiro                     | `0`          | Acima de `0` a ordem nunca se fecha: mantém essa quantidade dos seus itens no baú e trabalha sempre que haja menos. `limit` não é então lido                                                                                                                                                                                                                                                                                     |
| `wins`                                                                                                        | não                   | id de função ou objeto             | nenhum       | Executada como cada jogador recompensado quando a ordem é cumprida: o jogador que a abriu, ou cada membro online da equipa para a qual foi aberta. Aceita um id de função ou o objeto acima desta tabela, ver Scripts em qualquer definição no capítulo Controlo                                                                                                                                                                 |
| `points`                                                                                                      | não                   | número inteiro                     | `0`          | Pontos creditados a cada jogador recompensado quando a ordem é cumprida, em cada objetivo que tenha `points.order` a `true`. Uma ordem que nunca é cumprida não paga nada                                                                                                                                                                                                                                                        |
| `loot`                                                                                                        | não                   | tabela de saque                    | nenhum       | Uma tabela de saque sorteada uma vez para cada jogador recompensado quando a ordem é cumprida. Os itens vão para o inventário, ou caem aos pés do jogador quando está cheio                                                                                                                                                                                                                                                      |
| `workers`                                                                                                     | não                   | número inteiro                     | `1`          | O máximo de trabalhadores na ordem em simultâneo                                                                                                                                                                                                                                                                                                                                                                                 |
| `priority`                                                                                                    | não                   | número inteiro                     | `0`          | Um trabalhador ocioso escolhe primeiro a ordem aberta com maior prioridade, depois a mais próxima                                                                                                                                                                                                                                                                                                                                |
| `takers`                                                                                                      | sim                   | lista                              |              | Quem a pode executar: um nome de variante, `team:<team>` para qualquer membro de uma equipa do scoreboard, ou `tag:<tag>` para qualquer entidade com essa tag                                                                                                                                                                                                                                                                    |
| `sign`                                                                                                        | não                   | texto                              | nenhum       | A palavra na primeira linha de uma placa que abre a ordem, comparada sem distinguir maiúsculas de minúsculas                                                                                                                                                                                                                                                                                                                     |
| `speed`                                                                                                       | não                   | número                             | `1`          | Multiplica a velocidade de escavação do trabalhador. `2` escava duas vezes mais depressa do que um jogador com a mesma ferramenta                                                                                                                                                                                                                                                                                                |
| `claims`                                                                                                      | não                   | `ignore` ou `owner`                | `ignore`     | `owner` faz os trabalhadores saltarem cada bloco ou baú que o jogador que abriu a ordem não pode partir: dentro de uma proteção de que esse jogador não é membro, ou onde a regra `break` de uma zona recusa o bloco. Uma proteção cujo abridor está offline conta como fechada, e uma ordem que um lote de aldeia abriu não tem abridor, por isso salta cada bloco protegido. `ignore` funciona onde quer que os blocos estejam |
| `advancement`                                                                                                 | não                   | nome de progresso                  | nenhum       | Um jogador abre a ordem (placa, ferramenta ou baú de stock) só depois de ter este progresso                                                                                                                                                                                                                                                                                                                                      |
| `team`, `objective` and `scoreAtLeast`, `dietAtLeast` and `dietCount`, `tag`, `notTeam`, `anyTeam`, `scoreOf` | não                   | como num bloqueio de receita       | nenhum       | A posição que o jogador que abre precisa, verificada como num bloqueio de receita                                                                                                                                                                                                                                                                                                                                                |
| `gate`                                                                                                        | não                   | chave de passagem                  | nenhum       | O jogador que abre tem de ter desbloqueado esta passagem                                                                                                                                                                                                                                                                                                                                                                         |
| `data`                                                                                                        | não                   | verificações de dados              | nenhum       | Dados do jogador que o jogador que abre tem de cumprir, escritos como o `data` de uma condição de spawn                                                                                                                                                                                                                                                                                                                          |
| `seasons` e `dimensions`                                                                                      | não                   | listas                             | nenhum       | A ordem só abre nestas estações e nestas dimensões                                                                                                                                                                                                                                                                                                                                                                               |
| `tool`                                                                                                        | não                   | tipo de ferramenta                 | nenhum       | O tipo de ferramenta, como `pickaxe`, `axe`, `shovel` ou `hoe`, que atribui esta ordem a um trabalhador com um clique direito. Um trabalhador cuja ferramenta não consegue colher um bloco volta ao baú para ir buscar uma deste tipo                                                                                                                                                                                            |

**Como trabalha um trabalhador.** Uma variante que um encarregado indique, ou todas as variantes quando algum encarregado é uma equipa ou uma tag, procura trabalho uma vez por segundo enquanto está ociosa. Escolhe a melhor ordem aberta cujo baú esteja dentro da sua área mais 32 blocos, mantém-na numa concessão que caduca quando deixa de trabalhar, e conserva a concessão quando o mundo é guardado e recarregado. Escavar demora tanto como demoraria a um jogador com a ferramenta do trabalhador, Eficiência incluída, e a Fortuna conta para os itens largados; o Toque de Seda não. O que escava vai para os itens do seu `storage` quando a variante os tem, caso contrário para a mão secundária, nunca para o chão. Quando já não consegue levar mais, caminha até ao baú e põe lá tudo. Cada bloco desgasta a ferramenta, e um trabalhador cuja ferramenta parte volta ao baú para ir buscar outra do mesmo tipo, ou descansa um minuto quando não há nenhuma. Um trabalhador larga a ferramenta e o que tem nas mãos quando morre, e o seu armazenamento espalha-se uma vez, como o armazenamento faz sempre. `mobGriefing` não o impede, uma vez que um jogador pediu o trabalho.

**Quem trabalha para quem.** Quando o jogador que abre uma ordem está numa equipa do scoreboard, só os trabalhadores dessa equipa a executam. Caso contrário, a ordem pertence a esse jogador, e um trabalhador pertence ao primeiro jogador que lhe dá um trabalho, por uma ferramenta, por `hire` ou ao executar a ordem desse jogador; a partir daí trabalha apenas para as ordens desse jogador. Um trabalhador livre contratado ou a quem um jogador de uma equipa entregou uma ferramenta junta-se a essa equipa.

**Spawn no baú.** Uma ordem que esteve dez segundos sem trabalhador faz aparecer um dos seus encarregados de variante ao lado do baú, até `spawnCap` para essa ordem. O trabalhador que aparece pertence à equipa ou ao jogador da ordem.

## Exposições

*criaturas e perigos*

`<namespace>/exposures/*.json`

O caminho do ficheiro é o nome do perigo, e a mensagem de morte vem da chave de lang `death.attack.rdpl.<file name>`.

Um perigo definido pelo pacote: blocos, itens, dimensões, biomas, estruturas, regiões de cavernas e alturas indicados expõem os jogadores que estão perto desses blocos, que transportam esses itens ou que permanecem nessas dimensões, por níveis, aplicando cada nível efeitos e dano periódico. Um perigo também pode ser apanhado de mobs e jogadores próximos, ou cair com a chuva ([Contágio e meteorologia](#contágio-e-meteorologia)). Um ficheiro define um perigo; vários funcionam lado a lado. As predefinições de cada chave são os números que a radiação do Immersive World usa.

```json
{
  "blocks": [ "mypack:nuclear_waste=2", "mypack:uranium_ore" ],
  "items": [ "mypack:nuclear_waste", "#oreUranium=2" ],
  "dimensions": [ "-1" ],
  "biomes": [ "minecraft:desert=2", "#SANDY" ],
  "structures": [ "Village", "mypack:ruin=2" ],
  "caveRegions": [ "mypack:glowcave=2" ],
  "heights": [ "-64:0=2", "200:=1" ],
  "seasons": [ "summer", "winter=2" ],
  "seasonDimension": "mypack:skylands",
  "immunity": "mypack:antirad",
  "immuneItems": [ "mypack:hazmat_helmet", "#itemHazmat" ],
  "immuneTeams": [ "scientists" ],
  "onClear": "mypack:rad/clear",
  "scanInterval": 20,
  "range": 10,
  "sourcesForNextLevel": 4,
  "skipsCreative": true,
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": "mypack:rad/low", "damage": 4.0, "damageInterval": 160,
      "effects": [ { "potion": "minecraft:nausea", "duration": 0, "amplifier": 0, "ambient": false, "showParticles": false },
                   { "potion": "minecraft:hunger" } ] },
    { "effect": "mypack:radiation_2", "onEnter": "mypack:rad/high", "damage": 8.0, "damageInterval": 120,
      "effects": [ { "potion": "minecraft:nausea", "amplifier": 1 }, { "potion": "minecraft:hunger", "amplifier": 1 } ] }
  ]
}
```

`onClear` e o `onEnter` de cada nível também aceitam a forma de objeto, mostrada aqui com ambos:

```json
{
  "onClear": {
    "runs": "mypack:rad/clear",
    "scriptFile": "scripts/rad_clear.js",
    "args": { "sound": "mypack:geiger_off" }
  },
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": { "include": [ "scripts/lib/rad.js" ], "scriptFile": "scripts/rad_low.js" } }
  ]
}
```

| Chave                 | Obrigatório | Valor                                         | Predefinição         | O que faz                                                                                                                                                                                                                                                                                                                              |
| --------------------- | ----------- | --------------------------------------------- | -------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`              | um dos onze | lista de `block` ou `block=level`             |                      | Blocos que expõem um jogador que esteja perto deles. Sem nível, vale 1                                                                                                                                                                                                                                                                 |
| `items`               | um dos onze | lista de `item` ou `item=level`               |                      | Itens que expõem um jogador que os transporte ou vista, no inventário, na mão secundária, nas ranhuras de armadura e nas ranhuras de Baubles. Um nome pode também ser `#ore`, `*` ou qualquer forma que um nome de item tome noutro lado                                                                                               |
| `dimensions`          | um dos onze | lista de `dim` ou `dim=level`                 |                      | Ids de dimensão, ou `namespace:name` de um ficheiro de dimensão do pacote, que expõem qualquer jogador que esteja nelas                                                                                                                                                                                                                |
| `biomes`              | um dos onze | lista de `biome` ou `biome=level`             |                      | Biomas que expõem qualquer jogador que esteja neles. `#` indica um tipo do BiomeDictionary                                                                                                                                                                                                                                             |
| `environments`        | um dos onze | lista de `environment` ou `environment=level` |                      | Ambientes que expõem qualquer jogador na dimensão enquanto estão ativos, com o nome que o ficheiro da dimensão lhes dá. `default` também conta. Sem nível, vale 1                                                                                                                                                                      |
| `structures`          | um dos onze | lista de `structure` ou `structure=level`     |                      | Estruturas que expõem um jogador dentro delas. Uma estrutura do pacote conta até `range` blocos de distância                                                                                                                                                                                                                           |
| `caveRegions`         | um dos onze | lista de `region` ou `region=level`           |                      | Regiões de cavernas que expõem um jogador dentro delas. Um nome sem namespace usa o namespace deste ficheiro                                                                                                                                                                                                                           |
| `heights`             | um dos onze | lista de `from:to=level`                      |                      | Faixas de Y que expõem um jogador dentro delas. Deixe um lado vazio para não ter limite                                                                                                                                                                                                                                                |
| `seasons`             | um dos onze | lista de `season` ou `season=level`           |                      | Estações do ciclo de estações de uma dimensão do pacote que expõem qualquer jogador enquanto estão em vigor, com o nome que `seasons.order` da dimensão lhes dá. Sem nível, vale 1. Uma dimensão sem estações nunca coincide                                                                                                           |
| `seasonDimension`     | não         | id de dimensão ou `namespace:name`            | a do próprio jogador | A dimensão cujo ciclo de estações `seasons` lê. Deixe de fora para ler a dimensão em que o jogador está                                                                                                                                                                                                                                |
| `levels`              | sim         | lista de níveis                               |                      | A escala de gravidade; a primeira entrada é o nível 1. O jogador recebe o nível mais alto que qualquer fonte atinja                                                                                                                                                                                                                    |
| `immunity`            | não         | nome de poção                                 | nenhum               | Um efeito cujo portador não fica exposto de todo                                                                                                                                                                                                                                                                                       |
| `immuneItems`         | não         | lista de nomes de item                        | nenhum               | Uma entidade que use ou segure qualquer um destes itens (ranhuras de armadura, as duas mãos e as ranhuras de Baubles) não fica exposta de todo, como `immunity`. Um nome pode também ser `#ore` ou `*`. Indique uma peça por parte do equipamento; basta qualquer peça. Um nome de item desconhecido é registado como erro e ignorado. |
| `immuneTeams`         | não         | lista de nomes de equipa do scoreboard        | nenhum               | Os membros destas equipas (ficheiros de equipa do pack ou `/scoreboard teams`) não ficam expostos. Um nome de equipa desconhecido nunca corresponde.                                                                                                                                                                                   |
| `onClear`             | não         | id de função ou objeto                        | nenhum               | Executa como o jogador quando o nível dele desce para 0, incluindo quando muda para o modo criativo. Aceita um id de função ou a forma de objeto acima desta tabela, ver Scripts em qualquer definição no capítulo Controlo.                                                                                                           |
| `scanInterval`        | não         | ticks                                         | `20`                 | Com que frequência se verificam as redondezas e o inventário                                                                                                                                                                                                                                                                           |
| `range`               | não         | blocos                                        | `10`                 | Até onde chega a exposição de um bloco, como uma esfera                                                                                                                                                                                                                                                                                |
| `sourcesForNextLevel` | não         | número inteiro                                | `0`                  | Esta quantidade de fontes próximas de um nível sobe-o mais um nível. `0` desativa isto                                                                                                                                                                                                                                                 |
| `skipsCreative`       | não         | booleano                                      | `true`               | `true`: os jogadores em modo criativo e espectador são deixados em paz. `false`: também são afetados                                                                                                                                                                                                                                   |

### Níveis

*exposições*

Cada nível:

| Chave            | Obrigatório | Valor                  | Predefinição | O que faz                                                                                                                                                                                                            |
| ---------------- | ----------- | ---------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `effect`         | sim         | nome de poção          |              | O efeito que marca o nível no jogador. A sua presença aciona o dano, pelo que deve ser um que o pacote defina para isso                                                                                              |
| `damage`         | não         | meios corações         | `0`          | Dano causado a cada `damageInterval` ticks enquanto o nível se mantiver. Ignora a armadura                                                                                                                           |
| `damageInterval` | não         | ticks                  | `160`        | Com que frequência esse dano é aplicado                                                                                                                                                                              |
| `effects`        | não         | lista de efeitos       | nenhum       | Efeitos adicionais aplicados em simultâneo, com o mesmo formato que os tipos de poção usam. Sem `duration`, seguem a janela de verificação                                                                           |
| `onEnter`        | não         | id de função ou objeto | nenhum       | Executa como o jogador sempre que o nível muda para este nível, para cima ou para baixo. Aceita um id de função ou a forma de objeto mostrada em exposições, ver Scripts em qualquer definição no capítulo Controlo. |

A primeira verificação depois de um jogador entrar não mostra cartas: um jogador encontrado no nível 0 fica em paz, por isso `onClear` não corre, e um encontrado acima de 0 corre o `onEnter` desse nível.

A imunidade tem três formas, e qualquer uma deixa o portador sem exposição: a poção `immunity`, um dos `immuneItems` vestidos ou seguros, ou a pertença a uma das `immuneTeams`. Uma mudança de nível executa o `onEnter` do novo nível (um id de função ou a forma de objeto), ou `onClear` quando o nível desce para 0. As funções executam com nível de permissão 2 e com @s como o jogador, depois de aplicado o efeito marcador do nível. A primeira verificação após entrar define o nível inicial sem disparar, pelo que um jogador que entra já exposto não executa nada até o nível mudar, e um renascimento mantém o nível. A mesma mudança também dispara o gatilho de carta `exposure_level`.

Os efeitos do nível duram um pouco mais do que a verificação seguinte, pelo que, ao afastares-te, deixas que se dissipem sozinhos. A morte por dano de exposição lê a sua mensagem de `death.attack.rdpl.<file name>`, que os ficheiros de lang do pacote fornecem.

Uma fonte que se verifica aos pés do jogador é conferida a cada varrimento, pelo que termina no momento em que o jogador sai dela.

### Contágio e meteorologia

*exposições*

Mais duas fontes, escritas no mesmo ficheiro. Os portadores e os expostos transmitem o perigo aos recetores à sua volta, e a chuva ou a trovoada expõem os jogadores sobre quem caem.

```json
{
  "carriers": [ "minecraft:zombie_villager=2" ],
  "contagious": true,
  "catchers": [ "minecraft:player", "minecraft:villager" ],
  "contagionRange": 4,
  "contagionChance": 0.1,
  "contagionDuration": 1200,
  "weather": [ "rain", "thunder=2" ],
  "weatherDimensions": [ "0" ],
  "levels": [ { "effect": "mypack:sickness_1", "damage": 1.0 }, { "effect": "mypack:sickness_2", "damage": 2.0, "damageInterval": 80 } ]
}
```

| Chave               | Obrigatório | Valor                               | Predefinição       | O que faz                                                                                                                                 |
| ------------------- | ----------- | ----------------------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `carriers`          | um dos dez  | lista de `entity` ou `entity=level` |                    | Mobs, ou `minecraft:player`, que transmitem sempre o perigo a esse nível. Sem nível, vale 1                                               |
| `contagious`        | não         | booleano                            | `false`            | `true`: qualquer exposto transmite o perigo ao nível que possui. `false`: não se transmite                                                |
| `catchers`          | não         | lista de nomes de entidades         | `minecraft:player` | Quem o pode apanhar. Um mob só o apanha de portadores e expostos, nunca de blocos, itens ou meteorologia                                  |
| `contagionRange`    | não         | blocos                              | `4`                | Até onde chega um portador ou exposto, como uma esfera                                                                                    |
| `contagionChance`   | não         | `0` a `1`                           | `0.1`              | A probabilidade, em cada verificação do portador ou exposto, de cada recetor ao alcance o apanhar                                         |
| `contagionDuration` | não         | ticks                               | `1200`             | Durante quanto tempo um perigo apanhado mantém o nível apanhado. Apanhá-lo outra vez reinicia a contagem                                  |
| `weather`           | um dos dez  | lista de `kind` ou `kind=level`     |                    | `rain` expõe um jogador sobre quem cai a chuva: céu aberto por cima, num bioma onde chove. `thunder` conta durante uma tempestade         |
| `weatherDimensions` | não         | lista de `dim`                      | todas as dimensões | Ids de dimensão, ou `namespace:name` de um ficheiro de dimensão do pacote, onde a meteorologia expõe                                      |
| `inDimensions`      | não         | lista de `dim`                      | todas as dimensões | Ids de dimensão ou `namespace:name` de um ficheiro de dimensão do pacote. Quando definido, o ficheiro expõe jogadores só nestas dimensões |

Um perigo apanhado conta como mais uma fonte na verificação, e vence o nível mais alto, como com qualquer outra; `immunity` também protege contra ele. Nada se propaga a menos que `contagionRange` e `contagionChance` estejam acima de `0` e o ficheiro indique `carriers` ou defina `contagious`, e os mobs só são examinados quando algum ficheiro o faz.

---

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](05-creatures-and-hazards-1.md) · [Seguinte →](06-the-world-1.md)
