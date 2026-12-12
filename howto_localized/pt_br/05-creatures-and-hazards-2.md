[Índice](../../HOWTO.md#português-brasil) · [← Anterior](05-creatures-and-hazards-1.md) · [Próximo →](06-the-world-1.md)

## Ordens de trabalho

*criaturas e perigos*

`<namespace>/orders/*.json`

O nome do arquivo é você quem escolhe, só a pasta é lida, e vários arquivos se somam. Um arquivo contém uma lista `orders` e, ao lado dela, três configurações para o pacote inteiro; o primeiro arquivo que define um deles decide.

Uma ordem é um trabalho que as variantes de entidade nomeadas como seus executores fazem para um jogador: elas extraem os blocos que ela nomeia dentro da área, ou trazem os itens dela de outros baús, e levam o que obtêm para o baú dela. Todas as formas de abrir uma funcionam a partir de um cliente vanilla:

- **Uma placa.** Coloque uma placa sobre um baú ou ao lado dele e escreva a palavra `sign` da ordem na primeira linha. A ordem abre naquele baú, e a segunda linha da placa mostra quantos itens ainda faltam. Quebrar a placa, ou o baú, a cancela.
- **Uma ferramenta.** Clique com o botão direito em um trabalhador, sem agachar, com uma ferramenta do tipo `tool` da ordem. O trabalhador pega a ferramenta, a que ele segurava volta para você, e ele executa a ordem no baú mais próximo dentro da área dele.
- **Um baú de estoque.** Renomeie um baú para `stockName` em uma bigorna e coloque-o. Cada item da primeira fileira dele é mantido cheio até uma pilha completa: trabalhadores o trazem de outros baús dentro da área da primeira ordem `haul` do pacote, com os executores, a prioridade e a área dessa ordem.
- **Um terreno de vila.** Um terreno que indica um `orderSign` ergue a placa sozinho. O baú precisa estar logo abaixo da placa ou ao lado, e o modelo do terreno precisa incluí-lo. Qualquer trabalhador livre que os `takers` da ordem nomeiam (um que nenhum jogador contratou e que não está em nenhuma equipe) pode executá-la, e ela gera trabalhadores livres como qualquer ordem. Ela não paga pontos, saque nem função, porque nenhum jogador a abriu; dê a ela `standing` para mantê-la aberta. Uma placa cuja palavra não corresponde a nenhuma ordem registra um erro quando seu chunk é carregado. Em um terreno de mapa de estruturas girado, a placa fica posicionada em relação à área do mapa inteiro, então com uma peça menor que sua célula ela fica deslocada pelo tamanho da célula menos a largura da peça.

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

Mais duas ordens. A primeira mantém seus trabalhadores fora de terrenos que o jogador que a abriu não pode escavar. A segunda só abre para jogadores que ganharam um avanço e pertencem a uma equipe, e só no inverno e no overworld. Um jogador que não se qualifica vê "Você ainda não pode abrir essa ordem" e a ordem continua fechada.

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

Configurações ao lado de `orders`:

| Chave       | Obrigatória | Valor        | Padrão  | O que faz                                                                                                                                                                                                      |
| ----------- | ----------- | ------------ | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stockName` | não         | texto        | `Stock` | O nome que torna um baú colocado um baú de estoque, sem diferenciar maiúsculas. Vazio desliga os baús de estoque                                                                                               |
| `hire`      | não         | nome de item | nenhum  | Contrata um trabalhador livre: clique nele com este item, sem agachar, e ele passa a ser seu e o item é gasto. Um trabalhador livre não pertence a nenhum jogador nem equipe. Metadados como `minecraft:dye:4` |
| `spawnCap`  | não         | int          | `1`     | Quantos trabalhadores uma ordem pode gerar no baú dela quando nenhum aparece. `0` não gera nenhum                                                                                                              |

Chaves da ordem:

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

| Chave                                                                                                         | Obrigatória           | Valor                              | Padrão   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------------------------------------------------------------------------------------------------- | --------------------- | ---------------------------------- | -------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `job`                                                                                                         | sim                   | `gather`, `mine`, `farm` ou `haul` |          | `gather` e `mine` extraem os blocos que `blocks` nomeia, como o próprio bloco ou como o que ele solta, sempre que um lado esteja aberto ao ar ou a um bloco que não é um cubo completo. `farm` colhe plantações maduras e replanta cada uma com as próprias sementes. `haul` leva os itens que `blocks` nomeia de outros baús e contêineres para o baú da ordem                                            |
| `blocks`                                                                                                      | sim, exceto em `farm` | nome do dicionário de minérios     | nenhum   | O que a ordem quer, como `oreIron`, `logWood` ou `cropWheat`, sem diferenciar maiúsculas. Em uma ordem `farm`, limita a colheita às plantações que o soltam                                                                                                                                                                                                                                                |
| `area`                                                                                                        | não                   | int                                | `16`     | Até onde o trabalho alcança a partir do baú, em blocos ao longo de cada eixo                                                                                                                                                                                                                                                                                                                               |
| `areaByTier`                                                                                                  | não                   | lista de int                       | nenhum   | O alcance pelo nível de extração da ferramenta do trabalhador: a primeira entrada sem ferramenta ou com nível 0, depois uma entrada por nível, e a última para todo nível além do fim. Substitui `area`                                                                                                                                                                                                    |
| `deliver`                                                                                                     | não                   | `chest` ou `self`                  | `chest`  | `chest` leva o que foi coletado para o baú da ordem. `self` guarda no armazenamento do próprio trabalhador, e a ordem conta ao coletar                                                                                                                                                                                                                                                                     |
| `limit`                                                                                                       | não                   | int                                | `64`     | Quantos itens a ordem quer antes de fechar                                                                                                                                                                                                                                                                                                                                                                 |
| `standing`                                                                                                    | não                   | int                                | `0`      | Acima de `0` a ordem nunca fecha: mantém essa quantidade dos itens dela no baú e trabalha sempre que houver menos. `limit` então não é lido                                                                                                                                                                                                                                                                |
| `wins`                                                                                                        | não                   | id de função ou objeto             | nenhum   | Executada como cada jogador recompensado quando a ordem é cumprida: o jogador que a abriu, ou cada membro online da equipe para a qual ela foi aberta. Aceita um id de função ou a forma de objeto acima desta tabela, veja Scripts em qualquer definição no capítulo de Controle                                                                                                                          |
| `points`                                                                                                      | não                   | int                                | `0`      | Pontos creditados a cada jogador recompensado quando a ordem é cumprida, em cada objetivo que tenha `points.order` definido como `true`. Uma ordem que nunca é cumprida não paga nada                                                                                                                                                                                                                      |
| `loot`                                                                                                        | não                   | tabela de saque                    | nenhum   | Uma tabela de saque sorteada uma vez para cada jogador recompensado quando a ordem é cumprida. Os itens vão para o inventário, ou caem aos pés dele quando está cheio                                                                                                                                                                                                                                      |
| `workers`                                                                                                     | não                   | int                                | `1`      | O máximo de trabalhadores na ordem ao mesmo tempo                                                                                                                                                                                                                                                                                                                                                          |
| `priority`                                                                                                    | não                   | int                                | `0`      | Um trabalhador ocioso pega primeiro a ordem aberta de maior prioridade, depois a mais próxima                                                                                                                                                                                                                                                                                                              |
| `takers`                                                                                                      | sim                   | lista                              |          | Quem pode executá-la: um nome de variante, `team:<team>` para qualquer membro de uma equipe do placar, ou `tag:<tag>` para qualquer entidade com essa tag                                                                                                                                                                                                                                                  |
| `sign`                                                                                                        | não                   | texto                              | nenhum   | A palavra na primeira linha de uma placa que abre a ordem, sem diferenciar maiúsculas                                                                                                                                                                                                                                                                                                                      |
| `speed`                                                                                                       | não                   | número                             | `1`      | Multiplica a velocidade de extração do trabalhador. `2` extrai duas vezes mais rápido que um jogador com a mesma ferramenta                                                                                                                                                                                                                                                                                |
| `claims`                                                                                                      | não                   | `ignore` ou `owner`                | `ignore` | `owner` faz os trabalhadores pularem todo bloco ou baú que o jogador que abriu a ordem não pode quebrar: dentro de um claim do qual esse jogador não é membro, ou onde uma regra `break` de zona recusa o bloco. Um claim cujo abridor está offline conta como fechado, e uma ordem que um lote de vila abriu não tem abridor, então pula todo bloco com claim. `ignore` funciona onde os blocos estiverem |
| `advancement`                                                                                                 | não                   | nome de avanço                     | nenhum   | Um jogador só abre a ordem (placa, ferramenta ou baú de estoque) depois de ter este avanço                                                                                                                                                                                                                                                                                                                 |
| `team`, `objective` and `scoreAtLeast`, `dietAtLeast` and `dietCount`, `tag`, `notTeam`, `anyTeam`, `scoreOf` | não                   | como em uma trava de receita       | nenhum   | A posição que o jogador que abre precisa ter, verificada como para uma trava de receita                                                                                                                                                                                                                                                                                                                    |
| `gate`                                                                                                        | não                   | chave de passagem                  | nenhum   | O jogador que abre precisa ter desbloqueado esta passagem                                                                                                                                                                                                                                                                                                                                                  |
| `data`                                                                                                        | não                   | verificações de dados              | nenhum   | Dados do jogador que quem abre precisa atender, escritos como o `data` de uma passagem de spawn                                                                                                                                                                                                                                                                                                            |
| `seasons` e `dimensions`                                                                                      | não                   | listas                             | nenhum   | A ordem só abre nestas estações e nestas dimensões                                                                                                                                                                                                                                                                                                                                                         |
| `tool`                                                                                                        | não                   | tipo de ferramenta                 | nenhum   | O tipo de ferramenta, como `pickaxe`, `axe`, `shovel` ou `hoe`, que dá esta ordem a um trabalhador com clique direito. Um trabalhador cuja ferramenta não consegue extrair um bloco volta ao baú atrás de uma desse tipo                                                                                                                                                                                   |

**Como um trabalhador trabalha.** Uma variante que um executor nomeia, ou toda variante quando algum executor é uma equipe ou uma tag, procura trabalho uma vez por segundo enquanto está ociosa. Ela pega a melhor ordem aberta cujo baú esteja dentro da área dela mais 32 blocos, segura a ordem com uma concessão que expira quando para de trabalhar e mantém a concessão ao salvar e recarregar. Extrair leva o mesmo tempo que levaria a um jogador segurando a ferramenta do trabalhador, Eficiência incluída, e Fortuna conta para o que cai; Toque Suave não. O que ela extrai vai para os itens de `storage` quando a variante os tem, senão para a mão secundária, nunca para o chão. Quando não consegue carregar mais, ela anda até o baú e põe tudo lá. Cada bloco desgasta a ferramenta, e um trabalhador cuja ferramenta quebra volta ao baú atrás de outra do mesmo tipo, ou descansa um minuto quando não há nenhuma. Ao morrer, um trabalhador solta a ferramenta e o que tem nas mãos, e o armazenamento dele se esvazia uma vez, como o armazenamento sempre faz. `mobGriefing` não o impede, já que um jogador pediu o trabalho.

**Quem trabalha para quem.** Quando o jogador que abre uma ordem está em uma equipe do placar, só os trabalhadores dessa equipe a pegam. Caso contrário a ordem pertence a esse jogador, e um trabalhador pertence ao primeiro jogador que lhe dá um trabalho, por uma ferramenta, por `hire` ou ao pegar uma ordem desse jogador; a partir daí ele só executa ordens desse jogador. Um trabalhador livre contratado ou que recebe uma ferramenta de um jogador em uma equipe entra nessa equipe.

**Surgimento no baú.** Uma ordem que ficou dez segundos sem trabalhador gera um dos executores variantes dela ao lado do baú, até `spawnCap` para essa ordem. O trabalhador gerado pertence à equipe ou ao jogador da ordem.

## Exposições

*criaturas e perigos*

`<namespace>/exposures/*.json`

O caminho do arquivo é o nome do perigo, e a mensagem de morte vem da chave de lang `death.attack.rdpl.<file name>`.

Um perigo definido pelo pacote: blocos, itens, dimensões, biomas, estruturas, regiões de cavernas, alturas e estações nomeados expõem os jogadores que estão perto desses blocos, carregam esses itens ou permanecem nessas dimensões, em níveis, cada nível aplicando efeitos e dano periódico. Um perigo também pode ser contraído de mobs e jogadores próximos, ou cair com a chuva ([Contágio e clima](#contágio-e-clima)). Um arquivo define um perigo; vários funcionam lado a lado. Os padrões de cada chave são os números que a radiação do Immersive World usa.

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

`onClear` e o `onEnter` de cada nível também aceitam a forma de objeto, mostrada aqui com as duas:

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

| Chave                 | Obrigatória | Valor                                         | Padrão               | O que faz                                                                                                                                                                                                                                                                                                                                   |
| --------------------- | ----------- | --------------------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`              | um dos onze | lista de `block` ou `block=level`             |                      | Blocos que expõem um jogador parado perto deles. Sem nível, vale 1                                                                                                                                                                                                                                                                          |
| `items`               | um dos onze | lista de `item` ou `item=level`               |                      | Itens que expõem um jogador que os carrega ou veste, no inventário, na mão secundária, nos slots de armadura e nos slots de Baubles. Um nome também pode ser `#ore`, `*` ou qualquer forma que um nome de item tenha em outro lugar                                                                                                         |
| `dimensions`          | um dos onze | lista de `dim` ou `dim=level`                 |                      | Ids de dimensão ou `namespace:name` de um arquivo de dimensão do pacote que expõem qualquer jogador nelas                                                                                                                                                                                                                                   |
| `biomes`              | um dos onze | lista de `biome` ou `biome=level`             |                      | Biomas que expõem qualquer jogador parado neles. `#` nomeia um tipo do BiomeDictionary                                                                                                                                                                                                                                                      |
| `environments`        | um dos onze | lista de `environment` ou `environment=level` |                      | Ambientes que expõem qualquer jogador na dimensão enquanto estiverem ativos, nomeados como o arquivo da dimensão os nomeia. `default` também conta. Sem nível, vale 1                                                                                                                                                                       |
| `structures`          | um dos onze | lista de `structure` ou `structure=level`     |                      | Estruturas que expõem um jogador dentro delas. Uma estrutura do pacote conta dentro de `range` blocos                                                                                                                                                                                                                                       |
| `caveRegions`         | um dos onze | lista de `region` ou `region=level`           |                      | Regiões de caverna que expõem um jogador dentro delas. Um nome puro usa o namespace deste arquivo                                                                                                                                                                                                                                           |
| `heights`             | um dos onze | lista de `from:to=level`                      |                      | Faixas de Y que expõem um jogador dentro delas. Deixe um lado vazio para não ter limite                                                                                                                                                                                                                                                     |
| `seasons`             | um dos onze | lista de `season` ou `season=level`           |                      | Estações de um ciclo de estações de dimensão do pacote que expõem qualquer jogador enquanto estiverem em vigor, nomeadas como o `seasons.order` da dimensão as nomeia. Sem nível, vale 1. Uma dimensão sem estações nunca casa                                                                                                              |
| `seasonDimension`     | não         | id de dimensão ou `namespace:name`            | o do próprio jogador | A dimensão cujo ciclo de estações `seasons` lê. Deixe de fora para ler a dimensão em que o jogador está                                                                                                                                                                                                                                     |
| `levels`              | sim         | lista de níveis                               |                      | A escada de gravidade, a primeira entrada é o nível 1. O jogador recebe o mais alto nível que alguma fonte alcança                                                                                                                                                                                                                          |
| `immunity`            | não         | nome de poção                                 | nenhum               | Um efeito cujo portador não é exposto de forma alguma                                                                                                                                                                                                                                                                                       |
| `immuneItems`         | não         | lista de nomes de item                        | nenhum               | Uma entidade que usa ou segura qualquer um destes itens (slots de armadura, as duas mãos e os slots de Baubles) não fica exposta de forma alguma, como `immunity`. Um nome também pode ser `#ore` ou `*`. Nomeie uma peça por parte do conjunto; qualquer peça única basta. Um nome de item desconhecido é registrado como erro e ignorado. |
| `immuneTeams`         | não         | lista de nomes de equipe do scoreboard        | nenhum               | Os membros destas equipes (arquivos de equipe do pacote ou `/scoreboard teams`) não ficam expostos. Um nome de equipe desconhecido nunca corresponde.                                                                                                                                                                                       |
| `onClear`             | não         | id de função ou objeto                        | nenhum               | Executa como o jogador quando o nível dele cai para 0, inclusive quando ele muda para o modo criativo. Aceita um id de função ou a forma de objeto mostrada acima desta tabela, veja Scripts em qualquer definição no capítulo de Controle.                                                                                                 |
| `scanInterval`        | não         | ticks                                         | `20`                 | Com que frequência o entorno e o inventário são verificados                                                                                                                                                                                                                                                                                 |
| `range`               | não         | blocos                                        | `10`                 | Até onde a exposição de um bloco alcança, como uma esfera                                                                                                                                                                                                                                                                                   |
| `sourcesForNextLevel` | não         | int                                           | `0`                  | Essa quantidade de fontes próximas de um nível o empurra um nível adiante. `0` desativa isso                                                                                                                                                                                                                                                |
| `skipsCreative`       | não         | booleano                                      | `true`               | `true`: jogadores no criativo e no espectador são deixados em paz. `false`: são afetados também                                                                                                                                                                                                                                             |

### Níveis

*exposições*

Cada nível:

| Chave            | Obrigatória | Valor                  | Padrão | O que faz                                                                                                                                                                                                                  |
| ---------------- | ----------- | ---------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `effect`         | sim         | nome de poção          |        | O efeito que marca o nível no jogador. A sua presença aciona o dano, então deve ser um que o pacote defina para isso                                                                                                       |
| `damage`         | não         | meios-corações         | `0`    | Dano causado a cada `damageInterval` ticks enquanto o nível se mantém. Ignora armadura                                                                                                                                     |
| `damageInterval` | não         | ticks                  | `160`  | Com que frequência esse dano é aplicado                                                                                                                                                                                    |
| `effects`        | não         | lista de efeitos       | nenhum | Efeitos extras aplicados junto, no mesmo formato que os tipos de poção usam. Sem `duration`, seguem a janela de verificação                                                                                                |
| `onEnter`        | não         | id de função ou objeto | nenhum | Executa como o jogador toda vez que o nível muda para este nível, para cima ou para baixo. Aceita um id de função ou a forma de objeto mostrada em Exposições, veja Scripts em qualquer definição no capítulo de Controle. |

A primeira verificação depois que um jogador entra não mostra cartas: um jogador encontrado no nível 0 é deixado em paz, então `onClear` não roda, e um encontrado acima de 0 roda o `onEnter` desse nível.

A imunidade tem três formas, e qualquer uma deixa o portador sem exposição: a poção `immunity`, um dos `immuneItems` vestidos ou segurados, ou a participação em uma das `immuneTeams`. Uma mudança de nível executa o `onEnter` do novo nível (um id de função ou a forma de objeto), ou `onClear` quando o nível cai para 0. As funções executam com nível de permissão 2 e @s como o jogador, depois que o efeito marcador do nível é aplicado. A primeira verificação após entrar define o nível inicial sem disparar, então um jogador que entra já exposto não executa nada até o nível mudar, e um respawn mantém o nível. A mesma mudança também dispara o gatilho de carta `exposure_level`.

Os efeitos do nível duram um pouco além da próxima verificação, então se afastar deixa que eles se dissipem sozinhos. A morte por dano de exposição lê a sua mensagem de `death.attack.rdpl.<file name>`, que os arquivos de lang do pacote fornecem.

Uma fonte que vale aos pés do jogador é verificada a cada varredura, então termina no momento em que o jogador sai dela.

### Contágio e clima

*exposições*

Mais duas fontes, escritas no mesmo arquivo. Portadores e expostos passam o perigo adiante para os receptores ao redor, e a chuva ou a tempestade expõem os jogadores em que caem.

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

| Chave               | Obrigatória | Valor                               | Padrão             | O que faz                                                                                                                               |
| ------------------- | ----------- | ----------------------------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------- |
| `carriers`          | um dos dez  | lista de `entity` ou `entity=level` |                    | Mobs, ou `minecraft:player`, que sempre passam o perigo adiante naquele nível. Sem nível, vale 1                                        |
| `contagious`        | não         | booleano                            | `false`            | `true`: qualquer exposto passa o perigo adiante no nível que possui. `false`: não se espalha                                            |
| `catchers`          | não         | lista de nomes de entidades         | `minecraft:player` | Quem pode contraí-lo. Um mob só o contrai de portadores e expostos, nunca de blocos, itens ou clima                                     |
| `contagionRange`    | não         | blocos                              | `4`                | Até onde um portador ou exposto alcança, como uma esfera                                                                                |
| `contagionChance`   | não         | `0` a `1`                           | `0.1`              | A chance, a cada verificação do portador ou exposto, de cada receptor ao alcance contraí-lo                                             |
| `contagionDuration` | não         | ticks                               | `1200`             | Por quanto tempo um perigo contraído mantém o nível contraído. Contraí-lo de novo reinicia o tempo                                      |
| `weather`           | um dos dez  | lista de `kind` ou `kind=level`     |                    | `rain` expõe um jogador em que a chuva cai: céu aberto acima, em um bioma onde chove. `thunder` vale durante uma tempestade             |
| `weatherDimensions` | não         | lista de `dim`                      | todas as dimensões | Ids de dimensão ou `namespace:name` de um arquivo de dimensão do pacote onde o clima expõe                                              |
| `inDimensions`      | não         | lista de `dim`                      | todas as dimensões | IDs de dimensão ou `namespace:name` de um arquivo de dimensão do pacote. Quando definido, o arquivo expõe jogadores só nestas dimensões |

Um perigo contraído conta como mais uma fonte na verificação, com o nível mais alto vencendo como em qualquer outra, e `immunity` protege contra ele também. Nada se espalha a menos que `contagionRange` e `contagionChance` estejam acima de `0` e o arquivo nomeie `carriers` ou defina `contagious`, e os mobs só são examinados quando algum arquivo faz isso.

---

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](05-creatures-and-hazards-1.md) · [Próximo →](06-the-world-1.md)
