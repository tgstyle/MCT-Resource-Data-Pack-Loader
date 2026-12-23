[Índice](../../HOWTO.md#português-portugal) · [← Anterior](05-creatures-and-hazards.md) · [Seguinte →](06-the-world-2.md)

# O mundo

## Modelos de mundo

*o mundo*

`<namespace>/worldtemplates/*.json`

O caminho do ficheiro é o nome do modelo, que a opção de config `worldTemplate` pode indicar para o escolher diretamente.

Reúne a forma de um mundo num único ficheiro, para que um pacote entregue um mundo inteiro de uma só vez.

```json
{
  "name": "Ruby World",
  "default": "void",
  "dimensions": ["minecraft:overworld"],
  "settings": {
    "voidWorld": true,
    "flatBedrock": true,
    "blockBiomes": true
  },
  "structures": {
    "villages": false,
    "mineshafts": false,
    "strongholds": true
  },
  "roles": { "ocean": "mypack:ruby_ocean" },
  "requires": ["mypack"]
}
```

```json
{
  "settings": {
    "pregenRuns": {
      "runs": "mypack:ruby_pregen_done",
      "scriptFile": "scripts/after_pregen.js",
      "args": { "announce": true }
    },
    "resetRuns": "mypack:ruby_reset"
  }
}
```

| Chave        | Obrigatório | Valor                                                                          | Predefinição       | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------ | ----------- | ------------------------------------------------------------------------------ | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | não         | texto                                                                          | o nome do ficheiro | Mostrado no registo e nos relatórios                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `default`    | não         | nome de bioma ou `void`                                                        | `void`             | O que preenche um bioma que o bloqueio removeu. `void` deixa lá o bioma do vazio. Um bioma que não está registado é assinalado no registo e usa-se o vazio. `fallback` é a mesma chave com outro nome                                                                                                                                                                                                                                                                                                                                                   |
| `roles`      | não         | objeto de papel para bioma                                                     | nenhum             | Biomas que preenchem papéis específicos: `ocean`, `river`, `beach`, `mushroom`, `swamp`, `hills`, `mountain`, `jungle`, `forest`, `savanna`, `sandy`, `mesa`, `snowy`, `wasteland`, `plains` e `water`, consultados por essa ordem seja qual for a ordem em que o ficheiro os escreve, pelo que um bioma bloqueado que seja oceano e nevado toma o papel de oceano. Um papel que nomeie `void` ou um bioma que não esteja registado passa ao seguinte. Os papéis só se aplicam nas `dimensions` do modelo; noutras, um bioma bloqueado torna-se o vazio |
| `structures` | não         | objeto de [nome de estrutura](11-reference.md#listas-de-valores) para booleano | nenhum             | Estruturas vanilla: `true` mantém cada uma, `false` desliga-a                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `settings`   | não         | objeto                                                                         | nenhum             | As definições que o modelo dá a este mod, como `oreWhitelist` ou `pregenOnNewWorld`. `pregenRuns` corre quando uma pré-geração termina e `resetRuns` quando uma reposição corre. Cada um aceita um id de função, ou um objeto com `runs`, `script` ou `scriptFile`, `args` e `include`, todos opcionais. A função corre primeiro e depois o script, como em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição); um script que falha é registado e não altera nada                                                           |
| `dimensions` | não         | lista de ids de dimensão                                                       | todas as dimensões | A que dimensões se aplica                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `requires`   | não         | lista de ids de mods ou namespaces de pacotes                                  | nenhum             | O modelo é ignorado a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

Uma definição que vai em `settings` existe apenas ali: a configuração não tem chave para ela.

Qual modelo está ativo é decidido pela opção de config `worldTemplate`. Deixada em `auto`, ganha o pacote de maior prioridade que inclua um, a mesma ordem que tudo o resto segue; quando mais de um pacote inclui um modelo, o registo nomeia todos e o que está em vigor, já que os restantes não fazem nada, definições incluídas. Nomear um modelo aí escolhe-o diretamente. Cinco estão integrados e podem ser nomeados dessa forma: `void`, `vanilla` (oceanos, rios, praias, campos de cogumelos, pântanos e colinas mantidos como os do próprio jogo, planícies em todo o resto), `ocean` (rios e praias mantidos, oceano em todo o resto), `plains` e `desert`. `auto` nunca escolhe um integrado.

**Um bioma pode construir de forma diferente.** Um objeto `biomes` dentro de `settings` contém definições de aldeia próprias para um bioma nomeado, pelo que uma aldeia do deserto assenta ruas de arenito onde uma das planícies assenta betão, sem que cada uma seja um pacote à parte. Nomeia um bioma pelo seu id, `minecraft:desert`, por uma das palavras de tipo que este mod mapeia para tags de bioma (`sandy`, `snowy`, `desert`, `forest`, `jungle`, `mountain`, `ocean`, `swamp`, `hot`, `cold` e as restantes), ou por uma tag escrita por extenso, `#minecraft:is_forest`; um id exato é consultado antes dos tipos, pelo que uma regra geral pode ser substituída para um só bioma. Tudo o que não for nomeado dentro de uma secção recai na definição simples acima dela.

```json
{
  "settings": {
    "villagePathBlock": "minecraft:black_concrete",
    "villageSubwayTunnelBlock": "minecraft:stone_bricks",
    "biomes": {
      "sandy": {
        "villagePathBlock": "minecraft:cut_sandstone",
        "villageSubwayTunnelBlock": "minecraft:sandstone"
      },
      "minecraft:snowy_plains": {
        "villageSubwayTunnelBlock": "minecraft:packed_ice"
      }
    }
  }
}
```

Todas as definições de bloco que uma estrada, uma ponte, uma ferrovia, um metro, uma estação ou um esgoto aceitam respondem a isto, e a sintaxe de mistura ponderada funciona dentro de uma secção tal como fora. O bioma é lido à medida que uma peça é construída, e os blocos são tomados de novo sempre que o terreno muda de bioma, de modo que uma estrada ou uma ferrovia que saia de um deserto muda de material na própria fronteira. Uma linha de registo ao carregar o mundo diz quantas secções um pacote incluiu e indica-as, e, com a depuração em `true`, cada bioma diz que secção tomou, ou que não tomou nenhuma e a que responderia.

## Regras do jogo

*o mundo*

`<namespace>/gamerules/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

```json
{
  "minecraft:overworld": {
    "doFireTick": "false",
    "keepInventory": "true",
    "randomTickSpeed": "3"
  },
  "minecraft:the_nether": {
    "doFireTick": "true"
  }
}
```

Cada chave é o id do mundo a que as regras pertencem, `minecraft:overworld`, `minecraft:the_nether`, `minecraft:the_end`, o de um pacote ou o que um mod usar; os números `0`, `-1` e `1` do 1.12.2 continuam a ser tomados como os três do vanilla. Os valores são texto, como no comando `/gamerule`, pelo que `"false"` e não `false`. Estas aplicam-se a mundos novos. Uma regra que um ficheiro omite toma a predefinição do próprio jogo nesse mundo, não o valor que o resto do mundo guardado usa, e um cliente com o pacote lê as mesmas regras. Um ficheiro de dimensão traz as mesmas regras num bloco `gameRules`, que se aplica apenas a esse mundo. Uma regra alterada no jogo, pelo `/gamerule` de um operador ou por outro mod, é guardada com o mundo e prevalece sobre o valor do pacote depois de um reinício; repô-la no valor do pacote descarta a alteração guardada.

## Biomas

*o mundo*

`<namespace>/biomes/*.json`

O caminho do ficheiro é o nome de registo do bioma, pelo que `mypack/biomes/ruby_forest.json` regista `mypack:ruby_forest`. `name` é apenas o que é mostrado ao jogador, e `biome.mypack.ruby_forest` nos ficheiros de lang di-lo em todos os idiomas.

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa.

```json
{
  "name": "Ruby Forest",
  "types": ["forest", "dense", "wet"],
  "temperature": 0.7,
  "rainfall": 0.8,
  "rain": true,
  "snow": false,
  "topBlock": "mypack:ruby_grass",
  "fillerBlock": "minecraft:dirt",
  "stoneBlock": "mypack:ruby_stone",
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.5,
  "skyThickness": 2.0,
  "baseBiome": "minecraft:forest",
  "waterColor": "8040A0",
  "grassColor": "6BA33C",
  "foliageColor": "4E8B2A",
  "snowColor": "E8F0FF",
  "decoration": {
    "trees": 10,
    "extratreechance": 10,
    "flowers": 4,
    "grass": 5,
    "deadbush": 0,
    "mushrooms": 1,
    "bigmushrooms": 0,
    "reeds": 10,
    "cacti": 0,
    "sand": 3,
    "gravel": 1,
    "clay": 1,
    "waterlily": 0,
    "falls": 1
  },
  "spawns": [
    { "entity": "minecraft:sheep", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "keepDefaultSpawns": false,
  "spawnChance": 0.1,
  "spawnRates": { "surfaceDay": 0.0, "surfaceNight": 0.5, "undergroundDay": 2.0, "undergroundNight": 2.0 },
  "placement": {
    "climate": "warm",
    "weight": 8,
    "villages": true,
    "strongholds": false,
    "playerSpawn": true
  },
  "villageType": "oak",
  "minHeight": 100,
  "maxHeight": 156,
  "replaces": ["minecraft:plains", "minecraft:forest"],
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 },
  "requires": ["mypack"]
}
```

### O bioma

*biomas*

| Chave       | Obrigatório | Valor                                               | Predefinição       | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ----------- | ----------- | --------------------------------------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | não         | texto                                               | o nome do ficheiro | Nome mostrado ao jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `types`     | não         | lista de tipos de bioma                             | deduzido           | Escreve o bioma nas tags que essas palavras de tipo representam, como `forest`, `cold`, `wet` ou `nether`, para que outros mods o encontrem. Se omitido, os tipos são deduzidos do bioma como o jogo os deduzia: `forest` ou `jungle` a partir de três árvores ou mais, `plains` caso contrário, `hot`, `cold`, `wet` e `dry` da temperatura e da pluviosidade, `sparse` ou `dense` da contagem de árvores, `snowy` de `snow`, e `sandy`, `mushroom` ou `mesa` de solo de areia, micélio ou terracota |
| `baseBiome` | não         | nome de bioma                                       | `minecraft:plains` | Um bioma existente de onde copiar definições. Um que não seja um bioma do jogo ou de um mod é assinalado no registo, e usa-se a planície                                                                                                                                                                                                                                                                                                                                                              |
| `requires`  | não         | lista de ids de mods ou namespaces de pacotes       | nenhum             | O ficheiro é ignorado a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `inherits`  | não         | nome do ficheiro (`namespace:caminho` ou `caminho`) | nenhum             | Parte de outro ficheiro de bioma e sobrescreve só o que difere. Um bioma do vanilla vai buscar-se com `baseBiome`                                                                                                                                                                                                                                                                                                                                                                                     |

Um bioma é uma entrada de pacote de dados nesta versão, escrita automaticamente em `worldgen/biome/`, e o terreno por baixo é o das definições de ruído e não o do bioma, razão pela qual não há `baseHeight` nem `heightVariation`: a forma da terra vem de onde o clima coloca o bioma, como acontece com os do próprio jogo. Um `id` do 1.12.2 é lido e ignorado.

### Clima

*biomas*

| Chave         | Obrigatório | Valor                 | Predefinição | O que faz                                                                                                                                                                                                               |
| ------------- | ----------- | --------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `temperature` | não         | número decimal        | `0.5`        | Abaixo de 0.15 neva, acima de 1.0 é quente como o deserto                                                                                                                                                               |
| `rainfall`    | não         | número decimal, 0 a 1 | `0.5`        | Quão húmido é                                                                                                                                                                                                           |
| `rain`        | não         | booleano              | `true`       | Se há meteorologia de todo: `true` há, `false` nunca há                                                                                                                                                                 |
| `snow`        | não         | booleano              | `false`      | Se a chuva cai como neve: `true` cai como neve, `false` continua a ser chuva. A neve só cai onde a temperatura está abaixo de 0.15, e isto não altera a temperatura, pelo que um bioma mais quente continua a ter chuva |

### Solo e cores

*biomas*

| Chave          | Obrigatório | Valor              | Predefinição  | O que faz                                                                                                                     |
| -------------- | ----------- | ------------------ | ------------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `topBlock`     | não         | nome de bloco      | relva         | O bloco da superfície                                                                                                         |
| `fillerBlock`  | não         | nome de bloco      | terra         | Logo abaixo da superfície                                                                                                     |
| `stoneBlock`   | não         | nome de bloco      | pedra         | A maior parte do chão                                                                                                         |
| `skyStone`     | não         | nome de bloco      | o do mundo    | O bloco da terra do céu neste bioma, no lugar do `skyStone` do mundo. Só é usado quando o `skyStone` do mundo nomeia um bloco |
| `skyIslands`   | não         | número, -1.0 a 1.0 | o do mundo    | Com que facilidade a terra do céu neste bioma se reúne em ilhas, no lugar do `skyIslands` do mundo                            |
| `skyThickness` | não         | número, 0.0 a 8.0  | o do mundo    | Quão sólidas são as ilhas do céu neste bioma, no lugar do `skyThickness` do mundo                                             |
| `waterColor`   | não         | cor hexadecimal    | `FFFFFF`      | Tom da água                                                                                                                   |
| `grassColor`   | não         | cor hexadecimal    | do clima      | Tom da relva, no lugar da cor que a temperatura e a pluviosidade dariam                                                       |
| `foliageColor` | não         | cor hexadecimal    | do clima      | Tom das folhas, da mesma forma                                                                                                |
| `snowColor`    | não         | cor hexadecimal    | o da dimensão | Tom da neve no chão, por cima do `snowColor` da dimensão                                                                      |

### Decoração e spawns

*biomas*

| Chave               | Obrigatório | Valor                                                                                              | Predefinição     | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------------- | ----------- | -------------------------------------------------------------------------------------------------- | ---------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `decoration`        | não         | objeto                                                                                             | o do bioma base  | Contagens por chunk, que alteram o que o bioma base já coloca. Os nomes que lê são `trees`, `flowers`, `grass`, `deadbush`, `mushrooms`, `bigmushrooms`, `reeds`, `cacti`, `sand`, `gravel`, `clay` e `waterlily`, mais os interruptores `falls` (lagos e nascentes), `pumpkins`, `desertwells`, `ice` (espigões de gelo e manchas de gelo), `fossils` e `rocks` (rochas de floresta), em que qualquer valor acima de zero mantém a taxa própria do bioma base e zero ou menos retira a característica, e `extratreechance`, uma percentagem de probabilidade de mais uma árvore, em que `0` retira também a árvore extra que o bioma base sorteia. Uma contagem num tipo que o bioma base não coloca não acrescenta nada; escreve uma entrada de worldgen para isso. Qualquer outro nome é assinalado no registo e ignorado |
| `spawns`            | não         | lista de objetos                                                                                   | lista do vanilla | Ver abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `keepDefaultSpawns` | não         | booleano                                                                                           | `false`          | `true`: mantém a lista do vanilla ao lado da tua. `false`: só a tua é usada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `spawnChance`       | não         | número decimal, abaixo de 1                                                                        | `0.1`            | A probabilidade de outro rebanho ser colocado quando a terra é feita pela primeira vez. O jogo continua a sortear enquanto tiver sucesso, pelo que 1 nunca pára e enche o mundo até ficar sem espaço. Qualquer valor igual ou superior a 0.99 é recusado e usa-se 0.99                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `spawnRates`        | não         | objeto de `surfaceDay`, `surfaceNight`, `undergroundDay`, `undergroundNight` para um multiplicador | nenhum           | Com que frequência os mobs hostis aparecem aqui, no lugar das definições globais. Ver abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

Uma entrada de spawn aceita `entity` (obrigatório), `type` (`creature`, um de `monster`, `creature`, `ambient` ou `water`, sendo opcionais os sublinhados num nome como `water_creature`), `weight` (`10`), `min` (`1`) e `max` (`min`).

`spawnRates` trata apenas de mobs hostis, e de mais nada. Aceita quatro chaves e nenhuma outra: `surfaceDay` e `surfaceNight` para onde o céu se pode ver, `undergroundDay` e `undergroundNight` para onde não se pode. Cada uma é um multiplicador da frequência com que um mob hostil pode aparecer: `1` é a taxa normal, `0` impede-os por completo, abaixo de 1 reduz algumas tentativas, e acima de 1 deixa passar tentativas que o jogo, de outro modo, teria recusado, pelo que `2` é o dobro. Uma chave omitida significa que o bioma não decide, e é usada a definição global para essa hora e esse lugar. Qualquer outra coisa escrita aqui não é uma chave e é ignorada, pelo que uma taxa com o nome de um tipo de criatura não faz absolutamente nada.

### Editar um bioma existente

*biomas*

Um ficheiro de bioma com o nome de um bioma que já existe, como `minecraft/biomes/plains.json` para `minecraft:plains`, não define um bioma novo. Altera o que existe. Qualquer bioma existente pode ser editado, incluindo os de outro mod. Um ficheiro com o nome de um bioma de `minecraft` ou de um mod carregado que não exista é registado e ignorado.

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| Chave        | Obrigatório | Valor            | Predefinição | O que faz                                                                                                                                                                                                                                                     |
| ------------ | ----------- | ---------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | não         | lista de objetos | nenhuma      | Entradas acrescentadas às listas de spawn do bioma. O que o bioma já gera fica, e `keepDefaultSpawns` não tem efeito aqui. Uma entrada cai na categoria da sua própria entidade, seja qual for o `type`                                                       |
| `decoration` | não         | objeto           | como estava  | Só `trees` se aplica, e só como `0`, que retira as características de árvore do bioma. Qualquer outra contagem não tem equivalente nesta versão e é registada no log e ignorada. `pumpkins`, `desertwells`, `ice`, `fossils` e `rocks` são para um bioma novo |

Qualquer outra chave é para um bioma novo e é registada e ignorada aqui.

### Onde gera

*biomas*

| Chave         | Obrigatório | Valor                                    | Predefinição | O que faz                                                                                                                                         |
| ------------- | ----------- | ---------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `placement`   | não         | objeto                                   | nenhum       | Onde gera. Ver abaixo                                                                                                                             |
| `villageType` | não         | `oak`, `sandstone`, `acacia` ou `spruce` | nenhum       | De que é feita uma aldeia aqui: a aldeia das planícies, do deserto, da savana ou da taiga. Vazio constrói a das planícies, como faria sem a chave |

| Chave         | Obrigatório | Valor                                       | Predefinição | O que faz                                                                                                                                                                                                                                                                                                         |
| ------------- | ----------- | ------------------------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `climate`     | não         | `icy`, `cool`, `medium`, `warm` ou `desert` | nenhum       | Que faixa de clima integra, as mesmas cinco por que os biomas do mundo normal são distribuídos. Se omitido, deixado com um `weight` de 0 ou a nomear um clima não listado aqui, o bioma é registado mas nunca colocado, a menos que `roles` de um modelo, o `biome` de uma dimensão ou uma faixa de altura o peça |
| `weight`      | não         | número inteiro                              | `10`         | Com que frequência é escolhido em relação aos vizinhos nessa faixa                                                                                                                                                                                                                                                |
| `villages`    | não         | booleano                                    | `false`      | `true`: podem gerar-se aldeias. `false`: não se geram aldeias                                                                                                                                                                                                                                                     |
| `strongholds` | não         | booleano                                    | `false`      | `true`: podem gerar-se fortalezas. `false`: não se geram fortalezas                                                                                                                                                                                                                                               |
| `playerSpawn` | não         | booleano                                    | `false`      | `true`: o spawn do mundo pode ser colocado aqui. `false`: não é colocado aqui                                                                                                                                                                                                                                     |

### Faixas de altura

*biomas*

| Chave       | Obrigatório | Valor                   | Predefinição    | O que faz                                                                                                                                                                                                                          |
| ----------- | ----------- | ----------------------- | --------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight` | não         | número inteiro          | nenhum          | O y mais baixo que este bioma assume como bioma 3D. Definir qualquer das alturas transforma o bioma numa faixa: a coluna mantém o seu bioma fora dela, e dentro dela cada célula de 4 por 4 por 4 do mundo comunica este           |
| `maxHeight` | não         | número inteiro          | nenhum          | O y mais alto dessa faixa                                                                                                                                                                                                          |
| `replaces`  | não         | lista de nomes de bioma | todos os biomas | Restringe a faixa às colunas cujo bioma próprio está nomeado aqui, para que uma faixa alpina possa ficar sobre montanhas e nada mais. O bioma próprio da coluna é o da sua superfície. Sem `minHeight` ou `maxHeight` não faz nada |

### Crateras

*biomas*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

Um objeto `craters` abre bacias redondas no solo onde quer que este bioma esteja, como a Lua é cheia de crateras. Sem ele, o bioma não tem nenhuma. As crateras fazem parte do terreno como é gerado pela primeira vez, colocadas a partir da seed do mundo, e o terreno que já existe mantém o que tinha. Uma cratera existe inteira ou não existe, nunca cortada no limite de um chunk: se uma cratera perto de uma aldeia se forma é decidido na primeira vez que qualquer um dos seus chunks é gerado e fica guardado no save, pelo que todos os chunks seguintes concordam, mesmo depois de reiniciar. Funcionam em todas as dimensões em que o bioma aparece, seja uma do mundo principal, do Nether, do End ou plana, tanto nas dimensões próprias de um pack como nas do vanilla, e não precisam de nenhum outro mod.

O bioma no meio de uma cratera decide se ela se forma e de que tamanho é, por isso uma cratera junto ao limite do bioma avança um pouco no bioma vizinho. A bacia é escavada da superfície do solo para baixo, mais funda no meio e subindo de forma íngreme até à borda, e depois a passagem de superfície do terreno corre por cima do fundo, por isso o fundo recebe a relva, a areia ou a pedra que o bioma aí coloca. Uma dimensão plana não coloca nenhuma, por isso aí o fundo é a camada por baixo. Debaixo de água ou de lava, a bacia enche-se desse líquido. Uma cratera nunca escava através do último bloco sólido de uma coluna.

Uma cratera nunca se forma a menos de 12 blocos de uma aldeia, dos seus edifícios, das ruas da cidade, dos lotes e das ligações ferroviárias, incluindo as que ainda faltam colocar, nem de um [mapa de estruturas](07-generating-the-world.md#mapas-de-estruturas), para que fiquem sobre o terreno para o qual foram planeados.

| Chave       | Obrigatório | Valor                      | Predefinição | O que faz                                                                                         |
| ----------- | ----------- | -------------------------- | ------------ | ------------------------------------------------------------------------------------------------- |
| `chance`    | não         | número decimal, `0` a `1`  | `0.1`        | Qual a probabilidade de cada chunk conter o centro de uma cratera. `0` desliga as crateras        |
| `minRadius` | não         | número inteiro, `2` a `64` | `8`          | O menor raio de cratera, em blocos                                                                |
| `maxRadius` | não         | número inteiro, `2` a `64` | `16`         | O maior, nunca abaixo de `minRadius`. Cada cratera escolhe o raio de forma uniforme entre os dois |
| `depth`     | não         | número inteiro, `1` a `32` | `6`          | Quantos blocos de profundidade tem o meio da bacia. Em direção à borda fica mais rasa             |

### Temperatura por altura

*biomas*

**Temperatura por altura.** Um bioma arrefece à medida que sobe, o que põe neve nos cumes das montanhas e faz parar a chuva acima de uma linha. Três chaves `terrain` movem essa curva, o que importa numa dimensão cujo chão fica muito acima ou abaixo da altura que o jogo assume. Se não forem definidas, a curva do próprio jogo mantém-se, pelo que um pacote que as deixe em paz não muda nada.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "biomeTemperatureCenterY": 80,
    "biomeTemperatureHeightFactor": -0.00125,
    "biomeTemperatureScaleMaxY": 320
  }
}
```

| Chave                          | Valor          | Predefinição | O que faz                                                                                                                                                              |
| ------------------------------ | -------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `biomeTemperatureCenterY`      | número inteiro | `80`         | A altura a partir da qual a curva é medida. A essa altura ou abaixo dela um bioma comunica a sua `temperature` intacta                                                 |
| `biomeTemperatureHeightFactor` | número decimal | `-0.00125`   | Quanto a temperatura se move por bloco acima dessa altura, os 0.05 em 40 blocos do próprio jogo. Negativo arrefece com a altitude, positivo aquece                     |
| `biomeTemperatureScaleMaxY`    | número inteiro | nenhum       | A altura em que a curva pára, para que um mundo mais alto do que o do jogo não continue a arrefecer até ao teto. Se não for definido, a curva vai até ao topo do mundo |

## Dimensões

*o mundo*

`<namespace>/dimensions/*.json`

O caminho do ficheiro é o id da dimensão, pelo que `mypack/dimensions/verdant.json` é `mypack:verdant`, que é o que um portal, uma passagem, um ficheiro de regras do jogo e `/execute in` nomeiam. Não há id numérico nesta versão, e um `id` ou `suffix` do 1.12.2 é lido e ignorado.

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa.

```json
{
  "requires": ["mypack"],
  "terrain": {
    "type": "overworld",
    "minHeight": -64,
    "maxHeight": 320,
    "generatorOptions": { "seaLevel": 63, "useLavaOceans": false, "oceanFluid": "mypack:molten_ruby" },
    "structures": false
  },
  "biomes": {
    "source": "single",
    "biome": "mypack:ruby_forest",
    "biomeList": ["minecraft:plains", { "biome": "minecraft:forest", "weight": 20 }, "mypack:ruby_forest"]
  },
  "sky": {
    "hasSkyLight": true,
    "surfaceWorld": true,
    "respawn": true,
    "respawnDimension": "minecraft:overworld",
    "spawning": true,
    "nether": false,
    "beds": true,
    "waterVaporizes": false,
    "cloudHeight": 160,
    "cloudColor": "5B3E6A",
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "groundLevel": 63,
    "movementFactor": 4.0,
    "fogColor": "20102A",
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "showFog": false,
    "skyColor": "3B1E4A",
    "fixedTime": 18000,
    "sunriseColors": true,
    "ambientLight": 0.1,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "starBrightness": 0.8,
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 },
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "texture": "mypack:textures/environment/red_sun.png", "size": 18 },
    "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png", "size": 20 },
    "bodies": [
      { "texture": "mypack:textures/environment/twin_moon.png", "size": 12, "angle": 150, "tilt": 20 },
      { "texture": "mypack:textures/environment/home.png", "size": 6, "angle": 20, "tilt": 40, "followsTime": false }
    ],
    "stars": { "count": 6000, "size": 0.12 }
  },
  "physics": { "gravity": 0.4, "fallDamage": 0.5, "arrowGravity": 0.3 },
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 },
  "time": { "dayLength": 36000 },
  "weather": {
    "precipitation": true,
    "lightning": true,
    "snow": false,
    "freeze": false,
    "alwaysRain": false,
    "cycle": { "rainTicks": [1000, 4600], "clearTicks": [1000, 3000], "maxStrength": 0.6, "thunderTicks": [3600, 15600], "calmTicks": [12000, 60000], "thunderStrength": 1.0 },
    "rain": { "particle": "minecraft:rain", "sound": "minecraft:weather.rain", "volume": 0.2, "interval": 3, "color": "#88AAFF", "colorMode": "solid", "snowColor": "#FFFFFF", "angle": 30, "heading": 90, "splashUpward": true },
    "wind": { "gust": 15, "every": [200, 600], "swing": 30 }
  },
  "ambience": { "music": "mypack:music.ruby", "musicDelay": [1200, 3600], "loopSound": "mypack:ambient.ruby_wind", "ambientSound": "minecraft:ambient.cave", "soundChance": 0.0111, "particle": "minecraft:dust", "particleChance": 0.00625, "particleColor": "#FF4060" },
  "gameRules": { "doMobSpawning": "false" },
  "portal": { "frames": ["mypack:standing_gate"], "ignitedBy": "minecraft:flint_and_steel" }
}
```

### Nível superior

*dimensões*

| Chave        | Obrigatório | Valor                                               | Predefinição | O que faz                                                                                                         |
| ------------ | ----------- | --------------------------------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------- |
| `gameRules`  | não         | objeto                                              | nenhum       | Regras que se aplicam só aqui                                                                                     |
| `darkDamage` | não         | objeto                                              | nenhum       | Fere os jogadores parados no escuro. Ver [Dano por escuridão](#dano-por-escuridão)                                |
| `portal`     | não         | objeto                                              | nenhum       | Uma moldura que abre esta dimensão. Ver [Abrir uma dimensão com uma moldura](#abrir-uma-dimensão-com-uma-moldura) |
| `requires`   | não         | lista de ids de mods ou namespaces de pacotes       | nenhum       | O ficheiro é ignorado a menos que todos estejam presentes                                                         |
| `inherits`   | não         | nome do ficheiro (`namespace:caminho` ou `caminho`) | nenhum       | Parte de outro ficheiro de dimensão e sobrescreve só o que difere                                                 |
| `skyEvents`  | não         | lista de objetos                                    | nenhum       | Estrelas cadentes e meteoros. Ver [Eventos do céu](#eventos-do-céu)                                               |

Uma dimensão é uma entrada de pacote de dados nesta versão: o tipo de dimensão e as definições de ruído são escritos automaticamente sob o namespace do pacote, pelo que um cliente vanilla é informado dela ao entrar e viaja para lá como para qualquer outra. A dimensão mantém a sua própria pasta de gravação dentro do mundo, com o nome do seu id, e é carregada enquanto alguém está nela, ou enquanto um `forceload` mantém um chunk.

### Dimensões existentes

*dimensões*

```json
{
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

Um ficheiro em `minecraft/dimensions/overworld.json`, `the_nether.json` ou `the_end.json`, ou no id de uma dimensão que outro mod ou pacote de dados acrescente, como `othermod/dimensions/caverns.json`, altera essa dimensão em vez de acrescentar uma. Todas as chaves que o ficheiro escreve aplicam-se lá, e todas as que omite mantêm o comportamento próprio da dimensão, pelo que os seus dados de nível e chunks ficam como estão e um mundo guardado existente continua a carregar.

`terrain.type` troca o gerador, pelo que os chunks gerados a partir daí vêm dele, e `generatorOptions`, `structures` e o bloco `biomes` aplicam-se juntamente com ele; sem `terrain.type` essas chaves são deixadas de fora e o registo di-lo, já que os biomas de uma dimensão pertencem ao seu gerador nesta versão. As chaves que o tipo de dimensão contém, como `hasSkyLight` ou `ambientLight`, são escritas no tipo próprio da dimensão. Uma dimensão de mod que use um dos tipos partilhados do jogo, ou escreva o seu tipo em linha, mantém o seu tipo como está, e o registo di-lo. A linha `dimensions.existing` do resumo lista todos os ficheiros aplicados desta forma.

Um `sun` ou `moon` que defina apenas uma `texture` troca a imagem no céu da própria dimensão, e a lua mantém as suas fases. Definir `bodies`, `stars`, `sun.size` ou `moon.size` substitui todo o céu pelo [do próprio RDPL](#o-renderizador-do-céu).

### O bloco `terrain`

*dimensões*

```json
{
  "terrain": {
    "type": "cave",
    "fillBlock": "minecraft:stone",
    "seaLevel": 32,
    "seaFluid": "minecraft:water",
    "structures": true
  },
  "biomes": { "source": "single", "biome": "mypack:deep_caves" },
  "sky": {
    "hasSkyLight": false,
    "surfaceWorld": false,
    "renderSky": false,
    "renderClouds": false,
    "renderWeather": false
  },
  "weather": { "precipitation": false }
}
```

| Chave              | Obrigatório | Valor                                                | Predefinição      | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------ | ----------- | ---------------------------------------------------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`             | não         | `overworld`, `flat`, `void`, `nether`, `end`, `cave` | `overworld`       | Qual dos geradores do jogo a constrói, com as suas definições de ruído copiadas e alteradas pelas chaves abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `minHeight`        | não         | número inteiro, múltiplo de 16                       | o do próprio tipo | O piso da dimensão. Mais baixo do que o do próprio tipo cria um mundo profundo sob o terreno, ver [O mundo profundo](#o-mundo-profundo)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `maxHeight`        | não         | número inteiro, múltiplo de 16                       | o do próprio tipo | O bloco acima do seu topo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `generatorOptions` | não         | objeto, texto ou uma lista                           | nenhum            | Para `overworld` e os outros, um objeto, ou o texto de um como o 1.12.2 o escrevia, com `seaLevel`, `useLavaOceans`, `oceanFluid` (qualquer id de fluido, como `minecraft:lava` ou um fluido de um pacote como `mypack:molten_ruby`, cujo bloco é o enchimento de oceanos e rios abaixo do nível do mar; tem prioridade sobre `useLavaOceans`, e um fluido que não está carregado fica registado no log e `useLavaOceans` decide), e `useCaves`, `useRavines`, `useDungeons`, `useLavaLakes`, `useStrongholds`, `useVillages`, `useMineShafts`, `useTemples`, `useMonuments` e `useMansions` definidos como false para os deixar de fora desta dimensão, e as chaves de forma do terreno `coordinateScale`, `heightScale`, `upperLimitScale`, `lowerLimitScale`, `mainNoiseScaleX`, `mainNoiseScaleY`, `mainNoiseScaleZ`, `depthNoiseScaleX`, `depthNoiseScaleZ`, `depthNoiseScaleExponent`, `baseSize`, `stretchY`, `biomeDepthWeight`, `biomeDepthOffset`, `biomeScaleWeight` e `biomeScaleOffset`, que dão forma à terra desta dimensão como as definições da Superfície descrevem. As chaves de minério, `<ore>Size`, `<ore>Count`, `<ore>MinHeight` e `<ore>MaxHeight` para carvão, ferro, ouro, redstone, diamante, terra, gravilha, granito, diorito e andesito e `lapisSize`, `lapisCount`, `lapisCenterHeight` e `lapisSpread`, e `dungeonChance`, `lavaLakeChance`, `waterLakeChance` e `useWaterLakes` colocam os minérios, masmorras e lagos desta dimensão como as definições da Superfície descrevem, só nesta dimensão; `biomeSize` e `riverSize` são de todo o mundo e lidos apenas das definições da Superfície. Para `flat`, as camadas, de baixo para cima, como `"minecraft:bedrock"`, `"59*minecraft:stone"`, `"3*minecraft:dirt"`, `"minecraft:grass_block"`, que é também o chão predefinido, ou o texto superflat do 1.12.2, cujo número de bioma define o bioma e cujos nomes `decoration`, `lava_lake` e de estruturas são lidos como o `generatorOptions` da Superfície os lê |
| `structures`       | não         | booleano                                             | `true`            | Se as estruturas vanilla são geradas: `true` são, `false` não são                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `fillBlock`        | não         | id de bloco                                          | `minecraft:stone` | Para `cave`, a rocha de que o mundo é feito. Os minérios vanilla só substituem pedra, por isso outro bloco não recebe nenhum                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `seaLevel`         | não         | número inteiro, de 0 a 255                           | `32`              | Para `cave`, todo o espaço aberto abaixo deste nível é mar. `0` não deixa mar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `seaFluid`         | não         | id de fluido                                         | `minecraft:water` | Para `cave`, o fluido de que é feito o mar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `dungeonAttempts`  | não         | int, 0 ou mais                                       | `0`               | Em `cave`, quantas vezes por chunk se tenta uma masmorra vanilla. A maioria das tentativas não encontra espaço e não põe nada; o overworld tenta `8`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |

`cave` constrói um mundo fechado com 256 blocos de altura: a bedrock fecha o chão e o teto, cada um com uma a cinco camadas de espessura, ao acaso, e tudo o que fica entre eles é `fillBlock`, aberto pelas grutas e túneis próprios do RDPL. `generatorOptions` não faz nada para ele, e nas versões modernas desta linha também não fazem `minHeight` e `maxHeight`. Com `structures` em `true`, as minas atravessam a rocha.

### O bloco `biomes`

*dimensões*

| Chave       | Obrigatório     | Valor                                                    | Predefinição       | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ----------- | --------------- | -------------------------------------------------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | não             | `inherit`, `single`, `list`                              | `inherit`          | `inherit` usa o mapa de biomas da própria Superfície seja qual for o tipo de terreno, pelo que uma dimensão `nether` ou `end` recebe os biomas da Superfície no seu próprio chão; `single` usa um só bioma em todo o lado, `list` espalha os biomas de `biomeList` pela dimensão em todos os tipos de terreno, `flat`, `nether` e `end` incluídos. Caso contrário, uma dimensão `flat` tem um só bioma, o de `single` ou o do seu texto superflat                                                                                             |
| `biome`     | quando `single` | nome de bioma                                            | `minecraft:plains` | Qual é esse bioma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `biomeList` | quando `list`   | lista de nomes de bioma ou objetos `{"biome", "weight"}` | nenhum             | Os únicos biomas que `list` usa. Cada região tem cerca de 256 blocos de largura com limites arredondados e irregulares, e toma ao acaso um dos biomas listados a partir da semente do mundo em proporção ao seu `weight` (10 para um nome simples, como numa definição de bioma), pelo que pesos iguais tornam cada bioma tão comum como o seguinte; qualquer um pode fazer fronteira com qualquer outro. Um nome que não é um bioma registado é assinalado no registo e deixado de fora; se nenhum sobrar, a dimensão usa `minecraft:plains` |

### O bloco `sky`

*dimensões*

| Chave              | Obrigatório | Valor                       | Predefinição | O que faz                                                                                                                                                                                                                                                                                      |
| ------------------ | ----------- | --------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | não         | booleano                    | `true`       | Se a luz do dia lá chega: `true` chega, `false` não chega                                                                                                                                                                                                                                      |
| `surfaceWorld`     | não         | booleano                    | `true`       | Se os mapas e as bússolas se comportam como na Superfície: `true` comportam-se, `false` não se comportam                                                                                                                                                                                       |
| `respawn`          | não         | booleano                    | `true`       | Se os jogadores renascem aqui: `true` renascem, `false` não renascem                                                                                                                                                                                                                           |
| `respawnDimension` | não         | id de dimensão              | nenhum       | Onde renascem em vez disso                                                                                                                                                                                                                                                                     |
| `spawning`         | não         | booleano                    | `true`       | Se os mobs aparecem: `true` aparecem, `false` pára todos os spawns, geradores de criaturas incluídos, diga o que disser o grupo `spawning`                                                                                                                                                     |
| `nether`           | não         | booleano                    | `false`      | `true`: tratada como o Nether para portais e tetos. `false`: não é tratada como o Nether                                                                                                                                                                                                       |
| `beds`             | não         | booleano                    | `true`       | `true`: as camas funcionam como normalmente. `false`: as camas explodem                                                                                                                                                                                                                        |
| `waterVaporizes`   | não         | booleano                    | `false`      | `true`: a água colocada vaporiza-se: os baldes e os dispensadores produzem vapor em vez de água, o gelo partido ou derretido não deixa nada, e a lava flui como no Nether. A água que já estava no mundo ou que foi feita pelo terreno mantém-se. `false`: a água colocada continua a ser água |
| `cloudHeight`      | não         | número inteiro              | `128`        | Onde ficam as nuvens. Uma definição `cloudHeight` que nomeie esta dimensão, ou uma sem nome, prevalece sobre ela                                                                                                                                                                               |
| `cloudColor`       | não         | cor hexadecimal             | nenhum       | Tonalidade das nuvens                                                                                                                                                                                                                                                                          |
| `cloudSpeed`       | não         | número decimal              | `1.0`        | Com que velocidade as nuvens se deslocam. `0` mantém-nas paradas, um valor negativo inverte-as                                                                                                                                                                                                 |
| `cloudLayers`      | não         | lista de objetos            | nenhum       | Várias camadas de nuvens. Ver [Nevoeiro, luz, nuvens e calor](#nevoeiro-luz-nuvens-e-calor)                                                                                                                                                                                                    |
| `groundLevel`      | não         | número inteiro              | `63`         | O nível do mar, usado para o horizonte, para as pesquisas de spawn e para onde aterra uma chegada por passagem ou uma queda sobre o vazio                                                                                                                                                      |
| `movementFactor`   | não         | número decimal              | `1.0`        | Razão de distância em relação à Superfície. O Nether usa 8                                                                                                                                                                                                                                     |
| `fogColor`         | não         | cor hexadecimal ou `sample` | nenhum       | Tonalidade do nevoeiro ao meio-dia. Escurece à noite como o nevoeiro vanilla. `sample` mistura o céu com o solo à volta do jogador                                                                                                                                                             |
| `showFog`          | não         | booleano                    | `false`      | `true`: nevoeiro espesso, como no Nether. `false`: sem nevoeiro espesso                                                                                                                                                                                                                        |
| `fogDensity`       | não         | número decimal, 0 a 1       | `0.0`        | Quão espesso é o nevoeiro. `0` mantém a distância vanilla, `1` fecha-a até 8 blocos                                                                                                                                                                                                            |
| `fogGroundWeight`  | não         | número decimal, 0 a 1       | `0.5`        | Com `fogColor: sample`, quanto conta o solo em relação ao céu                                                                                                                                                                                                                                  |
| `skyColor`         | não         | cor hexadecimal             | nenhum       | Tonalidade do céu ao meio-dia. Escurece à noite e acinzenta com chuva e trovoada, como o céu vanilla                                                                                                                                                                                           |
| `fixedTime`        | não         | número inteiro, ticks       | nenhum       | Fixa a hora do dia                                                                                                                                                                                                                                                                             |
| `sunriseColors`    | não         | booleano                    | `true`       | Se o nascer e o pôr do sol são tingidos: `true` são, `false` não são                                                                                                                                                                                                                           |
| `ambientLight`     | não         | número decimal, 0 a 1       | `0.0`        | Luz mínima em toda a parte                                                                                                                                                                                                                                                                     |
| `darkness`         | não         | objeto                      | nenhum       | Retira o mínimo de luz para que os locais sem iluminação fiquem negros. Ver [Escuridão total](#escuridão-total)                                                                                                                                                                                |
| `nightVisionColor` | não         | cor hexadecimal             | nenhum       | Enquanto o jogador tem Visão Noturna, o céu e o nevoeiro tomam esta cor, desvanecendo-se à medida que o efeito acaba. Desenhado apenas no cliente                                                                                                                                              |
| `nightVisionFog`   | não         | true ou false               | `true`       | `true`: `nightVisionColor` pinta o nevoeiro tal como o céu. `false`: só o céu a usa, e o nevoeiro fica mais claro com Visão Noturna como no vanilla. Desenhado só no cliente                                                                                                                   |
| `lightSkyColor`    | não         | cor hexadecimal             | nenhum       | Tonalidade da luz do dia sobre blocos e mobs                                                                                                                                                                                                                                                   |
| `lightBlockColor`  | não         | cor hexadecimal             | nenhum       | Tonalidade da luz de tochas e de outra luz de blocos                                                                                                                                                                                                                                           |
| `skyFactor`        | não         | número decimal, 0 a 1       | `1.0`        | Quão brilhante parece a luz do dia. Desenhada apenas no cliente, pelo que o spawn de mobs não muda                                                                                                                                                                                             |
| `starBrightness`   | não         | número decimal, 0 a 1       | nenhum       | Quão brilhantes são as estrelas                                                                                                                                                                                                                                                                |
| `sunBrightness`    | não         | número decimal, 0 a 1       | `1.0`        | Quão brilhante é desenhado o sol                                                                                                                                                                                                                                                               |
| `moonBrightness`   | não         | número decimal, 0 a 1       | `1.0`        | Quão brilhante é desenhada a lua e, com `bodies`, todos os corpos que não definem o seu próprio `brightness`                                                                                                                                                                                   |
| `heat`             | não         | objeto                      | nenhum       | Uma cintilação de calor sobre a vista. Ver [Nevoeiro, luz, nuvens e calor](#nevoeiro-luz-nuvens-e-calor)                                                                                                                                                                                       |
| `renderSky`        | não         | booleano                    | `true`       | `true`: o céu, o sol, a lua e as estrelas são desenhados. `false`: nada desenha o céu, o sol, a lua nem as estrelas, ficando a cor do nevoeiro                                                                                                                                                 |
| `renderClouds`     | não         | booleano                    | `true`       | `true`: desenham-se nuvens. `false`: não se desenham nuvens                                                                                                                                                                                                                                    |
| `renderWeather`    | não         | booleano                    | `true`       | `true`: desenham-se chuva e neve. `false`: não se desenha chuva nem neve                                                                                                                                                                                                                       |
| `sun`              | não         | objeto                      | nenhum       | O teu próprio sol. Ver [O renderizador do céu](#o-renderizador-do-céu)                                                                                                                                                                                                                         |
| `bodies`           | não         | lista de objetos            | nenhum       | Planetas e luas pendurados no céu. Ver [O renderizador do céu](#o-renderizador-do-céu)                                                                                                                                                                                                         |
| `stars`            | não         | objeto                      | nenhum       | O teu próprio campo de estrelas. Ver [O renderizador do céu](#o-renderizador-do-céu)                                                                                                                                                                                                           |

### O renderizador do céu

*dimensões*

Definir qualquer um de `sun`, `moon`, `bodies` ou `stars` troca o céu vanilla pelo do próprio RDPL, que desenha a mesma cúpula, o mesmo brilho do nascer do sol e o mesmo vazio que o vanilla, mas obtém o sol, os outros corpos e as estrelas do pacote. É desenhado apenas no cliente, e um servidor dedicado nunca o carrega. `renderSky: false` continua a prevalecer e não desenha nada, e `renderClouds: false` é como se faz um céu sem nuvens.

Sem `bodies`, a lua vanilla e as suas fases mantêm-se. Com `bodies`, a lista é tudo exceto o sol, pelo que uma lista vazia é um céu sem lua.

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30" }
  }
}
```

`sun.color` tinge o sol e `sun.auraColor` coloca à volta dele um brilho suave, uma névoa solar. Ambos se atenuam com a chuva e com `sunBrightness`, tal como o sol. Funcionam no céu vanilla de uma [dimensão existente](#dimensões-existentes) e também no céu próprio do RDPL, e uma [janela de tempo](#o-bloco-time) pode alterá-los durante uma parte do dia. Um corpo pensado como estrela recebe o mesmo brilho e as mesmas linhas do sol.

```json
{
  "sky": {
    "sun": { "tilt": 10, "roll": 20, "spin": 6, "flip": "horizontal" },
    "bodies": [
      { "texture": "mypack:textures/sky/ringworld.png", "size": 20, "angle": 120, "roll": 90, "spin": -12, "flip": "vertical" },
      { "texture": "mypack:textures/sky/mars.png", "size": 8, "angle": 60, "gate": "research_mars" }
    ]
  }
}
```

`roll` roda o sol, a lua ou um corpo em torno do centro da própria imagem, no sentido horário tal como se vê, e `spin` mantém-no a rodar esses graus por segundo de tempo de jogo, somados a `roll`. A imagem mantém o ângulo em relação à trajetória que percorre. `tilt` afasta o sol ou a lua vanilla da trajetória do sol, para norte quando positivo, como `bodies[].tilt` faz com um corpo. As chaves de `moon` são ignoradas quando `bodies` está definido. Numa [dimensão existente](#dimensões-existentes), qualquer chave de `sun` ou `moon` ativa o céu próprio do RDPL, como `sun.size`.

Um corpo ou o sol pode esperar pela investigação. Dá-lhe `gate`, o nome de uma [passagem](#passagens), e fica fora do céu de um jogador até essa passagem estar aberta para ele. A passagem não precisa de `dimension`. Uma lista que um ambiente dá substitui a lista da dimensão, passagens incluídas.

| Chave                  | Obrigatório | Valor                             | Predefinição     | O que faz                                                                                                                                                                                                                                                                                                                |
| ---------------------- | ----------- | --------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `sun.texture`          | não         | caminho da textura                | o sol vanilla    | A imagem do sol                                                                                                                                                                                                                                                                                                          |
| `sun.size`             | não         | número decimal                    | `30`             | Metade da largura do sol a uma distância de 100. `0` esconde-o                                                                                                                                                                                                                                                           |
| `sun.color`            | não         | cor hexadecimal                   | branco           | Tonalidade do sol                                                                                                                                                                                                                                                                                                        |
| `sun.gate`             | não         | nome de passagem                  | nenhum           | Esconde o sol de cada jogador até esta passagem estar aberta para ele. Um nome que nenhuma passagem tem mostra o sol e regista um erro no log                                                                                                                                                                            |
| `sun.auraColor`        | não         | cor hexadecimal                   | nenhum           | Cor do brilho à volta do sol. Sem ela, não há brilho                                                                                                                                                                                                                                                                     |
| `sun.auraSize`         | não         | número decimal                    | `1.5`            | Raio do brilho à volta do sol como múltiplo de `sun.size`. `0` ou menos oculta o brilho                                                                                                                                                                                                                                  |
| `sun.auraHorizon`      | não         | número decimal, graus             | `0`              | Graus acima do horizonte a partir dos quais o brilho desaparece. O brilho surge à medida que o sol desce para o horizonte, por isso só aparece perto do nascer e do pôr do sol. `0` mantém-no constante                                                                                                                  |
| `sun.lineCount`        | não         | número inteiro, 0 a 64            | `0`              | Número de linhas finas que irradiam do sol, distribuídas de modo uniforme a partir do ponto médio dos seus bordos. Com `8`, sai uma linha de cada canto e de cada ponto médio de bordo. `0` não desenha nenhuma                                                                                                          |
| `sun.lineStart`        | não         | número decimal, 0 a 1000          | `0.25`           | Onde as linhas começam, como múltiplo de `sun.size`, medido até ao bordo do quadrado. `0.25` é o bordo visível da textura do sol vanilla, `1` é o bordo completo do quad da textura                                                                                                                                      |
| `sun.lineLength`       | não         | número decimal, 0 a 1000          | `3`              | Até onde cada linha se estende para lá do início, como múltiplo de `sun.size`. A linha esbate-se até desaparecer no fim. As linhas acompanham a inclinação e a rotação do sol e esbatem-se com a chuva, mas não no horizonte, pelo que linhas longas podem subir acima do horizonte enquanto o sol está logo abaixo dele |
| `sun.lineWidth`        | não         | número decimal, 0 a 10            | `0.02`           | Largura total da linha como fração de `sun.size`                                                                                                                                                                                                                                                                         |
| `sun.lineColor`        | não         | cor hexadecimal                   | `#40C0C0C0`      | Cor das linhas. Com 8 dígitos é ARGB e com 6 dígitos é totalmente opaca. O alfa define a intensidade no início da linha                                                                                                                                                                                                  |
| `sun.tilt`             | não         | número decimal, graus             | `0`              | A que distância o sol fica da trajetória, para norte ou para sul, como `bodies[].tilt` num corpo                                                                                                                                                                                                                         |
| `sun.roll`             | não         | número decimal, graus             | `0`              | Roda a imagem do sol em torno do próprio centro, no sentido horário                                                                                                                                                                                                                                                      |
| `sun.spin`             | não         | número decimal, graus por segundo | `0`              | Continua a rodar a imagem, somado a `roll`. Negativo roda ao contrário                                                                                                                                                                                                                                                   |
| `sun.flip`             | não         | `horizontal`, `vertical`, `both`  | nenhum           | Espelha a imagem da esquerda para a direita, de cima para baixo ou ambos. Maiúsculas e minúsculas não importam. Um valor desconhecido fica registado no log e não espelha nada                                                                                                                                           |
| `moon.texture`         | não         | caminho da textura                | a lua vanilla    | Uma folha das oito fases da lua, quatro na horizontal e duas na vertical. Sem ela desenha-se a lua vanilla                                                                                                                                                                                                               |
| `moon.size`            | não         | número decimal                    | `20`             | Metade da largura da lua a uma distância de 100. `0` esconde-a. Ignorado com `bodies`                                                                                                                                                                                                                                    |
| `moon.tilt`            | não         | número decimal, graus             | `0`              | A que distância a lua vanilla fica da trajetória, como `sun.tilt`. Ignorado com `bodies`                                                                                                                                                                                                                                 |
| `moon.roll`            | não         | número decimal, graus             | `0`              | Roda a imagem da lua em torno do próprio centro, no sentido horário. Ignorado com `bodies`                                                                                                                                                                                                                               |
| `moon.spin`            | não         | número decimal, graus por segundo | `0`              | Continua a rodar a imagem da lua, como `sun.spin`. Ignorado com `bodies`                                                                                                                                                                                                                                                 |
| `moon.flip`            | não         | `horizontal`, `vertical`, `both`  | nenhum           | Espelha a imagem da esquerda para a direita, de cima para baixo ou ambos. Maiúsculas e minúsculas não importam. Um valor desconhecido fica registado no log e não espelha nada. Ignorado com `bodies`                                                                                                                    |
| `bodies[].texture`     | sim         | caminho da textura                |                  | A imagem do corpo                                                                                                                                                                                                                                                                                                        |
| `bodies[].size`        | não         | número decimal                    | `20`             | Metade da sua largura a uma distância de 100. A lua vanilla é `20`                                                                                                                                                                                                                                                       |
| `bodies[].angle`       | não         | número decimal, graus             | `180`            | A que distância ao longo da trajetória do sol fica atrás dele. `180` é onde está a lua vanilla. Com `followsTime` definido como `false`, mede-se a partir do ponto mais alto, pelo que `0` é o zénite e `90` o horizonte                                                                                                 |
| `bodies[].tilt`        | não         | número decimal, graus             | `0`              | A que distância fica da trajetória do sol, para norte ou para sul. `angle` corre ao longo da trajetória, `tilt` atravessa-a                                                                                                                                                                                              |
| `bodies[].followsTime` | não         | booleano                          | `true`           | `true`: gira com o sol. `false`: fica parado no céu em vez de girar com o sol                                                                                                                                                                                                                                            |
| `bodies[].gate`        | não         | nome de passagem                  | nenhum           | Oculta o corpo a cada jogador até que esta passagem esteja aberta para ele. Um nome que nenhuma passagem tem mostra o corpo e regista um erro                                                                                                                                                                            |
| `bodies[].roll`        | não         | número decimal, graus             | `0`              | Roda a imagem em torno do próprio centro, no sentido horário                                                                                                                                                                                                                                                             |
| `bodies[].spin`        | não         | número decimal, graus por segundo | `0`              | Continua a rodar a imagem, somado a `roll`. Negativo roda ao contrário                                                                                                                                                                                                                                                   |
| `bodies[].flip`        | não         | `horizontal`, `vertical`, `both`  | nenhum           | Espelha a imagem da esquerda para a direita, de cima para baixo ou ambos. Maiúsculas e minúsculas não importam. Um valor desconhecido fica registado no log e não espelha nada                                                                                                                                           |
| `bodies[].brightness`  | não         | float, 0 a 1                      | `moonBrightness` | Quão claro este corpo é desenhado, no lugar de `moonBrightness` e não multiplicado por ele. Se omitido, o corpo usa `moonBrightness`                                                                                                                                                                                     |
| `bodies[].auraColor`   | não         | cor hexadecimal                   | nenhum           | Cor de um brilho à volta do corpo, como [`sun.auraColor`](#o-renderizador-do-céu). Sem ela, não há brilho                                                                                                                                                                                                                |
| `bodies[].auraSize`    | não         | número decimal                    | `1.5`            | Raio do brilho como múltiplo de `bodies[].size`, como `sun.auraSize`. `0` esconde-o. Sem efeito sem `bodies[].auraColor`                                                                                                                                                                                                 |
| `bodies[].auraHorizon` | não         | número decimal, graus             | `0`              | Quando definido, o brilho esbate-se com a altura do corpo, como `sun.auraHorizon`. `0` mantém o brilho constante                                                                                                                                                                                                         |
| `bodies[].lineCount`   | não         | número inteiro, 0 a 64            | `0`              | Número de linhas finas que irradiam do corpo, como `sun.lineCount`. `0` não desenha nenhuma                                                                                                                                                                                                                              |
| `bodies[].lineStart`   | não         | número decimal, 0 a 1000          | `0.25`           | Onde as linhas começam, como múltiplo de `bodies[].size`, como `sun.lineStart`                                                                                                                                                                                                                                           |
| `bodies[].lineLength`  | não         | número decimal, 0 a 1000          | `3`              | Até onde cada linha se estende para lá do início, como múltiplo de `bodies[].size`, como `sun.lineLength`. A linha esbate-se até desaparecer no fim                                                                                                                                                                      |
| `bodies[].lineWidth`   | não         | número decimal, 0 a 10            | `0.02`           | Largura total da linha como fração de `bodies[].size`, como `sun.lineWidth`                                                                                                                                                                                                                                              |
| `bodies[].lineColor`   | não         | cor hexadecimal                   | `#40C0C0C0`      | Cor das linhas, como `sun.lineColor`. Com 8 dígitos é ARGB e com 6 dígitos é totalmente opaca                                                                                                                                                                                                                            |
| `stars.count`          | não         | número inteiro                    | `1500`           | Quantas estrelas                                                                                                                                                                                                                                                                                                         |
| `stars.size`           | não         | número decimal                    | `0.15`           | A menor estrela; a maior é ainda dois terços maior                                                                                                                                                                                                                                                                       |

### Nevoeiro, luz, nuvens e calor

*dimensões*

Estas chaves ficam no bloco `sky`, ao lado das mais antigas, que continuam a funcionar como antes. São todas desenhadas apenas no cliente, pelo que um servidor dedicado as ignora e nenhuma gravação muda.

```json
{
  "sky": {
    "fogColor": "sample",
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 },
    "fogDimsSky": 0.8
  }
}
```

`fogColor: "sample"` lê os blocos de topo numa área de 33 por 33 blocos à volta do jogador uma vez por segundo, ilumina as suas cores de mapa para a hora do dia e mistura-as com a cor do céu. O nevoeiro suaviza-se em direção a cada nova amostra. `fogDensity` funciona com uma cor de nevoeiro amostrada, definida ou nenhuma. Debaixo de água, na lava e quando cego, mantém-se o nevoeiro vanilla.

`lightSkyColor` e `lightBlockColor` tingem o mapa de luz, pelo que todos os blocos iluminados e mobs adquirem a tonalidade. `skyFactor` regula o brilho da luz do dia, enquanto o nível de luz que o servidor conta para o spawn e para as culturas se mantém igual.

Sem `cloudLayers`, `cloudSpeed` altera a velocidade da única camada vanilla em `cloudHeight`. Com `cloudLayers`, cada entrada é uma camada própria, e `cloudHeight`, `cloudSpeed` e `cloudColor` preenchem o que uma entrada omita. `renderClouds: false` continua a não desenhar nenhuma.

`sunBrightness` e `moonBrightness` esbatem o sol e a lua por cima do esbatimento vanilla da chuva, tanto no céu vanilla como no teu próprio, de [O renderizador do céu](#o-renderizador-do-céu).

`fogDimsSky` deixa a névoa densa esconder o céu. O sol, a lua, os corpos e as estrelas do [teu próprio céu](#o-renderizador-do-céu), a [skybox e a aurora](#skybox-aurora-e-arco-íris) desvanecem-se por `fogDimsSky` vezes a densidade da névoa em vigor, incluindo a da [janela de tempo](#o-bloco-time), e a skybox toma a cor da névoa à medida que desvanece. O arco-íris não desaparece com ela.

`heat` cria uma cintilação ondulada sobre a vista enquanto o jogador está num bioma pelo menos tão quente como `minTemperature`. Um deserto tem 2.0 e as planícies 0.8. A cintilação aparece e desaparece gradualmente ao longo de alguns segundos e fica desativada debaixo de água. Precisa de suporte de shaders da placa gráfica e fica desativada enquanto outro shader de ecrã inteiro, como uma vista de espectador, estiver ativo.

`mode` decide onde a cintilação incide. `screen` deforma uma faixa fixa na parte inferior do ecrã, para onde quer que o jogador olhe. `world` segue antes o terreno: o terreno mais próximo do que `startDistance` blocos fica nítido, a cintilação acumula-se em direção ao limite da distância de renderização onde o nevoeiro se fecha, e o céu nunca cintila, quer o jogador olhe para baixo, em frente ou para cima.

| Chave                  | Obrigatório | Valor                 | Predefinição  | O que faz                                                                                                     |
| ---------------------- | ----------- | --------------------- | ------------- | ------------------------------------------------------------------------------------------------------------- |
| `cloudLayers[].height` | não         | número decimal        | `cloudHeight` | Onde fica a camada                                                                                            |
| `cloudLayers[].speed`  | não         | número decimal        | `cloudSpeed`  | Com que velocidade se desloca. `0` mantém-na parada, um valor negativo inverte-a                              |
| `cloudLayers[].color`  | não         | cor hexadecimal       | `cloudColor`  | A sua tonalidade                                                                                              |
| `heat.strength`        | não         | número decimal, 0 a 1 | `0.1`         | Quão forte é a cintilação                                                                                     |
| `heat.minTemperature`  | não         | número decimal        | `1.5`         | A temperatura de bioma mais baixa que cintila                                                                 |
| `heat.dayOnly`         | não         | booleano              | `true`        | `true`: a cintilação esbate-se com a luz do dia e desaparece à noite. `false`: não se esbate com a luz do dia |
| `heat.mode`            | não         | texto                 | `screen`      | Onde a cintilação incide, `screen` ou `world`                                                                 |
| `heat.startDistance`   | não         | número decimal        | `32`          | No modo `world`, a quantos blocos de distância a cintilação começa                                            |
| `fogDimsSky`           | não         | float, de 0 a 1       | `0`           | Quanto o nevoeiro desvanece o céu. `0` deixa-o como está                                                      |

### Escuridão total

*dimensões*

```json
{
  "id": 0,
  "sky": {
    "darkness": {
      "mode": "moon",
      "moonLight": [0.0, 0.025, 0.05, 0.075, 0.1],
      "grayNight": false,
      "gamma": 0.0
    }
  }
}
```

`darkness` retira a luz mínima que o jogo acrescenta em todo o lado, pelo que uma gruta ou uma divisão sem tocha fica negra e só se vê a luz dos blocos e a do céu. Sem a chave, a dimensão fica como sempre foi. Funciona nas dimensões do próprio RDPL e, através de um ficheiro para uma [dimensão existente](#dimensões-existentes), na Superfície, no Nether, no End e nas dimensões de outros mods; uma dimensão sem esse ficheiro mantém a luz habitual. É desenhada apenas no cliente, pelo que o nível de luz que o servidor conta para o aparecimento de mobs e para as culturas se mantém.

`mode` decide o que acontece à luz do céu durante a noite. `full` reduz também essa luz a nada. `block` mantém a luz noturna do céu do vanilla e retira apenas o mínimo sob a luz dos blocos. `moon` define a luz noturna do céu pela lua: `moonLight` contém cinco valores para 0, 25, 50, 75 e 100% de lua visível, de `0` (negro) a `1` (claro como de dia), pelo que, com `0`, a lua nova é escuridão total.

No Nether, `darkness` retira também o mínimo de luz próprio, mais alto, a menos que o ficheiro defina `ambientLight`, que então decide. No End, o brilho uniforme, que aclara tudo um pouco, mantém-se; com `endGlow` a `false`, também desaparece. A visão noturna continua a iluminar o escuro.

`grayNight`, nos modos `block` e `moon`, desenha a cinzento os locais iluminados pelo céu em vez do ligeiro azul da noite do vanilla; no modo `block`, também os aclara um pouco. No modo `full`, o mesmo cinzento aparece enquanto o jogador tiver visão noturna. `gamma` fixa a definição de brilho nesse valor enquanto o jogador estiver na dimensão, e o controlo deslizante das definições de vídeo mostra-o e não se move.

| Chave                | Obrigatório | Valor                              | Predefinição                     | O que faz                                                                                                       |
| -------------------- | ----------- | ---------------------------------- | -------------------------------- | --------------------------------------------------------------------------------------------------------------- |
| `darkness.mode`      | não         | texto                              | `full`                           | `full`, `block` ou `moon`, como acima                                                                           |
| `darkness.moonLight` | não         | lista de 5 números decimais, 0 a 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | No modo `moon`, a luz noturna do céu com 0, 25, 50, 75 e 100% de lua                                            |
| `darkness.grayNight` | não         | booleano                           | `false`                          | `true`: luz noturna do céu cinzenta nos modos `block` e `moon`. `false`: a luz do céu não fica cinzenta à noite |
| `darkness.endGlow`   | não         | booleano                           | `true`                           | `true`: no End, mantém o brilho uniforme. `false`: retira-o                                                     |
| `darkness.gamma`     | não         | número decimal, 0 a 1              | nenhum                           | Fixa a definição de brilho nesta dimensão                                                                       |

### Neve, fluidos, estrelas e relâmpagos

*dimensões*

Estas chaves ficam também no bloco `sky`, e também elas são desenhadas apenas no cliente.

```json
{
  "sky": {
    "snowColor": "#C8E0FF",
    "waterFogColor": "#103040",
    "lavaFogColor": "#802000",
    "starColor": "#FFE0A0",
    "starTwinkle": 0.5,
    "lightningColor": "#A080FF",
    "grassTint": "#A0FF80",
    "foliageTint": "#E0A040",
    "birchTint": "#C0D060"
  }
}
```

`birchTint` multiplica à parte a cor das folhas de bétula. Se faltar, as folhas de bétula usam `foliageTint` como as restantes.

`grassTint` multiplica a cor da relva, da relva alta, dos fetos e da cana-de-açúcar, e `foliageTint` a das folhas e das trepadeiras. A cor própria do bioma continua a ver-se, e as duas chaves funcionam dentro do `sky` de um ambiente, que é como uma estação muda as plantas. Os itens na mão e nos menus mantêm as suas cores.

`snowColor` tinge as camadas de neve e os blocos de neve no chão. O `snowColor` próprio de um bioma prevalece sobre o da dimensão, e as cores misturam-se nas fronteiras entre biomas como a relva.

`waterFogColor` e `lavaFogColor` substituem a cor do nevoeiro que a câmara vê debaixo de água ou na lava. A noite, a profundidade e a visão noturna continuam a escurecê-la ou a clareá-la como fazem com a cor vanilla.

Nesta versão `waterFogColor` substitui o `water_fog_color` que cada bioma traz em `effects`, em toda a dimensão. Onde não está definido, o `water_fog_color` do JSON de um bioma vanilla funciona como de costume.

`starColor` tinge as estrelas, tanto no céu vanilla como no teu próprio, de [O renderizador do céu](#o-renderizador-do-céu). `starTwinkle` faz com que cintilem: as estrelas dividem-se em oito grupos que escurecem e clareiam cada um ao seu ritmo, e o valor é a profundidade a que escurecem, pelo que com `1` um grupo desaparece por completo no seu ponto mais baixo.

`lightningColor` tinge os raios.

| Chave            | Obrigatório | Valor                               | Predefinição  | O que faz                                                                                                    |
| ---------------- | ----------- | ----------------------------------- | ------------- | ------------------------------------------------------------------------------------------------------------ |
| `snowColor`      | não         | cor hexadecimal                     | branco        | Tom das camadas de neve e dos blocos de neve                                                                 |
| `waterFogColor`  | não         | cor hexadecimal                     | o do bioma    | Cor do nevoeiro debaixo de água                                                                              |
| `lavaFogColor`   | não         | cor hexadecimal                     | `991A00`      | Cor do nevoeiro na lava                                                                                      |
| `starColor`      | não         | cor hexadecimal                     | branco        | Tom das estrelas                                                                                             |
| `starTwinkle`    | não         | número decimal, 0 a 1               | `0.0`         | Quão fundo as estrelas escurecem ao cintilar. `0` mantém-nas estáveis                                        |
| `grassTint`      | não         | cor hexadecimal                     | branco        | Multiplica a cor da relva, da relva alta, dos fetos e da cana-de-açúcar                                      |
| `foliageTint`    | não         | cor hexadecimal                     | branco        | Multiplica a cor das folhas e das trepadeiras                                                                |
| `birchTint`      | não         | cor hexadecimal                     | `foliageTint` | Multiplica a cor das folhas de bétula                                                                        |
| `tintMode`       | não         | `multiply`, `overlay` ou `absolute` | `multiply`    | Como as três cores de planta se juntam à cor própria da planta: multiplicadas, sobrepostas ou a substituí-la |
| `lightningColor` | não         | cor hexadecimal                     | `737380`      | Tom do raio                                                                                                  |

### Skybox, aurora e arco-íris

*dimensões*

Estas chaves ficam também no bloco `sky`, e também elas são desenhadas apenas no cliente.

```json
{
  "sky": {
    "skybox": {
      "flip": "both",
      "up": "mypack:textures/sky/up.png",
      "down": "mypack:textures/sky/down.png",
      "north": "mypack:textures/sky/north.png",
      "east": "mypack:textures/sky/east.png",
      "south": "mypack:textures/sky/south.png",
      "west": "mypack:textures/sky/west.png",
      "yaw": 90
    },
    "aurora": {
      "color": "#40FF90",
      "topColor": "#8040FF",
      "yaw": 90
    },
    "rainbow": true
  }
}
```

`skybox` pinta as tuas próprias imagens no céu, por trás do brilho do nascer do sol, do sol, da lua e das estrelas. Indica as seis faces de um cubo como caminhos completos de textura, dispostas como o cubo se desdobra: `up` encontra o limite superior de `north`, `down` o seu limite inferior, `west` fica à sua esquerda e `east` à sua direita, com `south` depois de `east`. Ou indica apenas `panorama`, uma imagem 2:1 enrolada em todo o céu: o seu limite esquerdo está virado a norte e corre no sentido horário por este, sul e oeste, a sua linha superior é a vertical para cima e a inferior a vertical para baixo. Uma skybox com uma face em falta e sem panorama é ignorada, com um erro no registo.

`aurora` pendura cortinas luminosas baixas sobre o céu do norte à noite. Ondulam lentamente, surgem gradualmente quando o sol se põe, e desaparecem de dia e com chuva. `color` é a cor na base e `topColor` a cor em que se esbatem no topo.

`skybox.yaw` roda o skybox no sentido horário visto de cima, `skybox.pitch` inclina-o em torno do eixo este-oeste e `skybox.roll` em torno do eixo norte-sul, e `skybox.spin` mantém-no a rodar em torno do próprio polo, depois de `pitch` e `roll`, em graus por segundo de tempo de jogo; um valor positivo roda-o no sentido horário visto de cima, como `yaw`. Com `skybox.followsTime` em `true`, roda ao longo do dia com as estrelas. `aurora.yaw` roda as cortinas no sentido horário visto de cima. O arco-íris, o brilho do nascer e do pôr do sol e as estrelas não rodam.

`rainbow` mostra um arco-íris oposto ao sol quando a chuva pára durante o dia. Esbate-se ao longo dos dois minutos seguintes ao fim da chuva, e uma nova aguaceira apaga-o.

O skybox, a aurora e o arco-íris podem cada um esperar pela investigação, como um [corpo](#o-renderizador-do-céu) pode. Dá-lhe `gate`, o nome de uma [passagem](#passagens), e só aparece quando essa passagem estiver aberta para o jogador. Para o arco-íris, escreva um objeto em vez de `true`.

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

Nenhuma chave vanilla dá a uma dimensão as suas próprias imagens de céu, uma aurora ou um arco-íris, pelo que estas funcionam da mesma forma em todas as versões.

```json
{
  "sky": {
    "skybox": { "panorama": "mypack:textures/sky/panorama.png" }
  }
}
```

| Chave                | Obrigatório | Valor                             | Predefinição | O que faz                                                                                                                                                                                     |
| -------------------- | ----------- | --------------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | não         | caminho da textura                | nenhum       | Uma face do cubo: `up`, `down`, `north`, `east`, `south` ou `west`. Indica as seis                                                                                                            |
| `skybox.panorama`    | não         | caminho da textura                | nenhum       | Uma imagem enrolada em todo o céu, usada no lugar das faces                                                                                                                                   |
| `skybox.yaw`         | não         | número decimal, graus             | `0`          | Roda o skybox no sentido horário visto de cima                                                                                                                                                |
| `skybox.pitch`       | não         | número decimal, graus             | `0`          | Inclina o skybox em torno do eixo este-oeste                                                                                                                                                  |
| `skybox.roll`        | não         | número decimal, graus             | `0`          | Inclina o skybox em torno do eixo norte-sul                                                                                                                                                   |
| `skybox.spin`        | não         | número decimal, graus por segundo | `0`          | Continua a rodar o skybox em torno do próprio polo, depois de `pitch` e `roll`                                                                                                                |
| `skybox.flip`        | não         | `horizontal`, `vertical`, `both`  | nenhum       | Espelha cada face ou o panorama da esquerda para a direita, de cima para baixo ou ambos. Maiúsculas e minúsculas não importam. Um valor desconhecido fica registado no log e não espelha nada |
| `skybox.followsTime` | não         | booleano                          | `false`      | `true`: a skybox roda ao longo do dia com as estrelas. `false`: não roda                                                                                                                      |
| `aurora.color`       | não         | cor hexadecimal                   | `40FF90`     | Cor na base das cortinas                                                                                                                                                                      |
| `aurora.topColor`    | não         | cor hexadecimal                   | `8040FF`     | Cor no topo, onde as cortinas se esbatem                                                                                                                                                      |
| `aurora.yaw`         | não         | número decimal, graus             | `0`          | Roda as cortinas no sentido horário visto de cima. `0` é o norte                                                                                                                              |
| `rainbow`            | não         | booleano ou objeto                | `false`      | `true` ou um objeto: mostra um arco-íris depois da chuva. `false`: não há arco-íris                                                                                                           |
| `skybox.gate`        | não         | nome de passagem                  | nenhum       | Esconde o skybox de cada jogador até esta passagem estar aberta para ele. Um nome que nenhuma passagem tem mostra-o e regista um erro no log                                                  |
| `aurora.gate`        | não         | nome de passagem                  | nenhum       | O mesmo para a aurora                                                                                                                                                                         |
| `rainbow.gate`       | não         | nome de passagem                  | nenhum       | O mesmo para o arco-íris                                                                                                                                                                      |

### O bloco `physics`

*dimensões*

| Chave          | Obrigatório | Valor                      | Predefinição    | O que faz                                                                       |
| -------------- | ----------- | -------------------------- | --------------- | ------------------------------------------------------------------------------- |
| `gravity`      | não         | número decimal, acima de 0 | `1.0`           | Aceleração da queda aqui, como multiplicador do vanilla. `0.17` é como a da Lua |
| `fallDamage`   | não         | número decimal, acima de 0 | `1.0`           | Dano de queda aqui, como multiplicador                                          |
| `arrowGravity` | não         | número decimal, acima de 0 | segue `gravity` | Com que rapidez caem aqui as flechas, como multiplicador                        |

Estes são os mesmos multiplicadores que as chaves `worldGravity` e `worldFallDamage` do modelo de mundo, definidos na dimensão. Uma linha `dimension=value` de um modelo de mundo para esta dimensão continua a prevalecer; um valor simples de modelo de mundo cobre apenas as dimensões que não definem nada próprio.

### Dano por escuridão

*dimensões*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 }
}
```

Um jogador parado onde a luz está ao nível de `brightness` ou abaixo sofre `damage` a cada `interval` ticks. Os jogadores em modo criativo ou espectador ficam isentos, e todos ficam isentos quando o mod Grue está instalado. Aí o Grue caça no escuro; acrescenta o id da dimensão à lista branca de dimensões do Grue. `brightness` é a luz em que o jogador está, de 0 a 1: com `ambientLight` em `0`, `0.05` é cerca do nível de luz 2 ou menos. O dano ignora a armadura, e só o servidor o calcula, por isso sofrem-no também os jogadores sem o mod.

| Chave                    | Obrigatório | Valor                                   | Predefinição | O que faz                                                                                                                                                                       |
| ------------------------ | ----------- | --------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `darkDamage.damage`      | não         | número decimal, acima de 0              | `2.0`        | Vida tirada por golpe. `2.0` é um coração                                                                                                                                       |
| `darkDamage.interval`    | não         | número inteiro, ticks, 1 ou mais        | `100`        | Ticks entre um golpe e o seguinte. `100` são 5 segundos                                                                                                                         |
| `darkDamage.brightness`  | não         | número decimal, de 0 a 1                | `0.05`       | Fere nesta luz ou em menos                                                                                                                                                      |
| `darkDamage.immunity`    | não         | nome de poção                           | nenhum       | Um jogador com este efeito não sofre dano de escuridão. Igual ao `immunity` de [exposição](05-creatures-and-hazards.md#exposições)                                              |
| `darkDamage.immuneItems` | não         | lista de nomes de itens                 | nenhum       | Um jogador que use ou segure qualquer um destes (ranhuras de armadura, as duas mãos e as ranhuras de Curios) não sofre dano de escuridão. Um nome também pode ser `#tag` ou `*` |
| `darkDamage.immuneTeams` | não         | lista de nomes de equipas de scoreboard | nenhum       | Os membros destas equipas não sofrem dano de escuridão                                                                                                                          |

### Eventos do céu

*dimensões*

```json
{
  "skyEvents": [
    { "type": "star", "chance": 0.3, "per": "player_minute", "night": true, "item": "mypack:fallen_star",
      "height": [32, 64], "sound": "mypack:star_fall", "trail": "firework" },
    { "type": "meteor", "chance": { "day": 0.004, "night": 0.007 }, "graceDays": 10, "radius": 1000,
      "keepOff": { "chunks": 14, "ticks": 12000 }, "block": "minecraft:magma_block", "trail": "flame",
      "structures": [ { "template": "mypack:meteor_small", "weight": 3 }, { "template": "mypack:meteor_big", "weight": 1 } ],
      "explosion": 4.0, "summons": [ { "entity": "minecraft:zombie", "min": 1, "max": 3 } ],
      "message": "A meteor has struck the ground!", "sound": "mypack:meteor_impact", "locateAs": "meteor",
      "afterVisit": { "dimension": "mypack:ruby", "chance": { "day": 0.01, "night": 0.02 } } }
  ]
}
```

Uma estrela pode trazer luz com `lightBlock`, como em `{ "type": "star", "item": "mypack:fallen_star", "lightBlock": "mypack:star_light" }`: cerca de duas vezes por segundo, enquanto uma estrela caída deste evento está no chão ou a cair na dimensão, esse bloco é posto na célula de ar onde ela está, e é retirado assim que a estrela se move ou é apanhada. Faça de `lightBlock` um bloco invisível com um nível de `light` e sem colisão (`opaque` e `fullCube` false, `lightOpacity` 0, `bounds` pequenos). O jogo só se lembra das células iluminadas enquanto está a correr, por isso após um reinício um bloco de luz esquecido fica até algo o retirar; dá ao bloco um `randomTick` (uma chave de bloco) que o transforme em `minecraft:air` (por exemplo com `chance` `0.5`) para desaparecer sozinho. Um meteoro não precisa desta chave, pois o `block` que cai pode ser um bloco com nível de `light`.

`afterVisit` troca a probabilidade depois de qualquer jogador ter estado na dimensão indicada, em qualquer momento desde o início do mundo: a dimensão é um nome ou id como nas listas `dimensions`, e a sua `chance` aceita as mesmas duas formas da do evento (um número, ou `day` e `night`); se for omitida, fica a do evento. Até lá vale a `chance` do próprio evento.

A cada minuto, cada jogador tem uma `chance` de ver cair uma estrela: um item do tipo `item` aparece entre 16 e 48 blocos de distância, `height` blocos acima deles, e cai ao chão com um rasto de partículas, onde qualquer pessoa o pode apanhar. As estrelas são itens largados normais e o rasto são partículas normais, por isso os jogadores sem o mod também as veem. O sorteio é feito para cada jogador na dimensão, e só enquanto a dimensão (ou o seu [ambiente](#ambientes)) listar o evento. A estrela cadente é um item normal, por isso fica guardada com o mundo como qualquer outro item largado; depois de um reinício continua onde caiu, mas sem rasto.

Um meteoro é um bloco em queda que risca o céu e cai com força: explode, deixa uma estrutura e pode trazer criaturas consigo. Cai a menos de `radius` blocos do jogador para quem o sorteio foi feito. Se esse ponto estiver fora de terreno carregado, o meteoro espera e atinge na primeira vez que o ponto for carregado, por isso os meteoros também caem onde ninguém está; `locateAs` torna cada meteoro localizável com `/rdplserver locate <name>`, incluindo os que estão à espera. `keepOff` impede que um segundo meteoro caia perto de um recente. Nenhum meteoro cai durante os primeiros `graceDays` dias do mundo. Um meteoro no ar quando o servidor para, ou quando a sua área é descarregada, é guardado com o mundo e continua a cair, com o seu rasto, quando a área voltar a ser carregada; o que faz ao impacto é decidido quando é sorteado. Os meteoros são blocos em queda, partículas, explosões e texto de chat normais, por isso os jogadores sem o mod também os veem, desde que `block` seja um bloco do vanilla.

| Chave                               | Obrigatório | Valor                                             | Predefinição            | O que faz                                                                                                                                 |
| ----------------------------------- | ----------- | ------------------------------------------------- | ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `skyEvents[].type`                  | sim         | `star`, `meteor`                                  | nenhum                  | O tipo de evento. As entradas de outro tipo são ignoradas                                                                                 |
| `skyEvents[].item`                  | sim         | id de item                                        | nenhum                  | O item que cai. Só estrelas                                                                                                               |
| `skyEvents[].chance`                | não         | float, 0 a 1, ou { "day": float, "night": float } | `0.3`                   | Probabilidade por jogador de cada vez. `1` é sempre. A forma de objeto dá uma probabilidade de dia e outra de noite                       |
| `skyEvents[].per`                   | não         | `player_minute`                                   | `player_minute`         | Com que frequência a probabilidade é sorteada: uma vez por minuto para cada jogador                                                       |
| `skyEvents[].night`                 | não         | booleano                                          | `false`                 | `true` deixa o evento acontecer só de noite (probabilidade de dia de 0)                                                                   |
| `skyEvents[].height`                | não         | `[min, max]`, 1 a 256                             | `[32, 64]`              | Blocos acima do jogador onde aparece uma estrela, ou acima do chão onde aparece um meteoro                                                |
| `skyEvents[].sound`                 | não         | id de som                                         | nenhum                  | Som tocado perto do jogador quando cai uma estrela, ou onde um meteoro atinge                                                             |
| `skyEvents[].trail`                 | não         | nome de partícula                                 | nenhum                  | Partícula deixada ao longo da queda, como `firework`                                                                                      |
| `skyEvents[].lightBlock`            | não         | id de bloco                                       | nenhum                  | Só estrelas. Um bloco posto, para dar luz, na célula de ar onde uma estrela está ou cai, e retirado quando ela se move ou desaparece      |
| `skyEvents[].afterVisit.dimension`  | não         | nome ou id de dimensão                            | nenhum                  | Depois de qualquer jogador ter visitado esta dimensão, `afterVisit.chance` substitui `chance`. Obrigatório quando `afterVisit` é indicado |
| `skyEvents[].afterVisit.chance`     | não         | float, 0 a 1, ou { "day": float, "night": float } | a do evento             | A probabilidade usada depois da visita. `night` a `true` no evento continua a anular o valor do dia                                       |
| `skyEvents[].graceDays`             | não         | número inteiro, 0 ou mais                         | `0`                     | Só meteoros. Dias no início do mundo em que nenhum meteoro cai                                                                            |
| `skyEvents[].radius`                | não         | número inteiro, 0 a 100000                        | `128`                   | Só meteoros. Blocos a partir do jogador onde o meteoro pode cair                                                                          |
| `skyEvents[].block`                 | não         | id de bloco                                       | `minecraft:magma_block` | Só meteoros. O bloco que cai                                                                                                              |
| `skyEvents[].keepOff.chunks`        | não         | número inteiro                                    | `0`                     | Só meteoros. Nenhum outro meteoro cai dentro deste número de chunks deste. `0` desliga                                                    |
| `skyEvents[].keepOff.ticks`         | não         | número inteiro                                    | `0`                     | Só meteoros. Por quanto tempo `keepOff.chunks` se mantém, em ticks                                                                        |
| `skyEvents[].structures`            | não         | array de objetos                                  | nenhum                  | Só meteoros. Estruturas deixadas no impacto, uma escolhida por peso, centrada no ponto de impacto                                         |
| `skyEvents[].structures[].template` | sim         | id de modelo de estrutura                         | nenhum                  | A estrutura                                                                                                                               |
| `skyEvents[].structures[].weight`   | não         | número inteiro, 1 ou mais                         | `1`                     | Quão provável é ser escolhida                                                                                                             |
| `skyEvents[].explosion`             | não         | float, 0 a 16                                     | `0`                     | Só meteoros. Força da explosão no impacto (o TNT é 4). `0` é nenhuma                                                                      |
| `skyEvents[].summons`               | não         | array de objetos                                  | nenhum                  | Só meteoros. Criaturas que aparecem no impacto                                                                                            |
| `skyEvents[].summons[].entity`      | sim         | id de entidade                                    | nenhum                  | A criatura                                                                                                                                |
| `skyEvents[].summons[].min`         | não         | número inteiro, 0 a 64                            | `1`                     | O menor número que aparece                                                                                                                |
| `skyEvents[].summons[].max`         | não         | número inteiro, 0 a 64                            | `min`                   | O maior número que aparece                                                                                                                |
| `skyEvents[].message`               | não         | texto                                             | nenhum                  | Só meteoros. Linha de chat enviada a todos os jogadores da dimensão no impacto                                                            |
| `skyEvents[].locateAs`              | não         | nome                                              | nenhum                  | Só meteoros. Nome com que o `/rdplserver locate` encontra o meteoro                                                                       |

### O bloco `time`

*dimensões*

```json
{
  "time": {
    "dayLength": 36000,
    "windows": [
      { "from": 13000, "to": 23000, "sky": { "fogDensity": 0.6, "fogColor": "#9AA4B0" } },
      { "from": 23000, "to": 2000, "sky": { "fogDensity": 0.35, "sun": { "color": "#FF9050", "auraColor": "#FF5020" } } },
      { "from": 2000, "to": 13000, "weather": { "precipitation": false } }
    ]
  }
}
```

`windows` altera algumas chaves de `sky` e `weather` durante uma parte de cada dia: aqui nevoeiro à noite, um nevoeiro mais leve e um sol vermelho enevoado perto do amanhecer, e chuva apenas à noite. `from` e `to` são horas do dia na escala habitual de 24000 ticks, em que 0 é o nascer do sol, 6000 o meio-dia, 12000 o pôr do sol e 18000 a meia-noite, e esticam-se com `dayLength`, pelo que 13000 fica sempre logo a seguir ao pôr do sol. Uma janela cujo `from` é maior do que o `to` passa a meia-noite. Onde as janelas se sobrepõem, conta a primeira da lista. Com `fixedTime` a hora do dia nunca avança, pelo que uma janela ou se aplica sempre, ou nunca.

As alterações de nevoeiro e de sol surgem e desvanecem-se gradualmente, ao longo de um ou dois segundos, quando uma janela começa e termina. Fora de todas as janelas, aplicam-se as chaves da própria dimensão.

| Chave                             | Obrigatório | Valor                       | Predefinição  | O que faz                                                                                                       |
| --------------------------------- | ----------- | --------------------------- | ------------- | --------------------------------------------------------------------------------------------------------------- |
| `dayLength`                       | não         | número inteiro, ticks       | `24000`       | Quanto dura aqui um dia e uma noite. A fase da lua continua a mudar uma vez a cada 24000 ticks                  |
| `windows[].from`                  | sim         | número inteiro, 0 a 24000   |               | Hora do dia em que a janela começa                                                                              |
| `windows[].to`                    | sim         | número inteiro, 0 a 24000   |               | Hora do dia em que termina                                                                                      |
| `windows[].sky.fogDensity`        | não         | número decimal, 0 a 1       | o da dimensão | [`fogDensity`](#o-bloco-sky) durante a janela                                                                   |
| `windows[].sky.fogColor`          | não         | cor hexadecimal ou `sample` | o da dimensão | [`fogColor`](#o-bloco-sky) durante a janela                                                                     |
| `windows[].sky.sun.color`         | não         | cor hexadecimal             | o da dimensão | [`sun.color`](#o-renderizador-do-céu) durante a janela                                                          |
| `windows[].sky.sun.auraColor`     | não         | cor hexadecimal             | o da dimensão | [`sun.auraColor`](#o-renderizador-do-céu) durante a janela                                                      |
| `windows[].weather.precipitation` | não         | `false`                     | o da dimensão | `false`: a chuva e as tempestades desvanecem-se e ficam de fora durante a janela                                |
| `windows[].weather.alwaysRain`    | não         | booleano                    | o da dimensão | `true`: [`alwaysRain`](#o-bloco-weather) aplica-se durante a janela. `false`: aplica-se a definição da dimensão |

Qualquer outra chave numa janela é ignorada com um erro no registo, tal como `precipitation: true` ou `alwaysRain: true` numa dimensão cuja `precipitation` seja `false`.

### O bloco `weather`

*dimensões*

| Chave                   | Obrigatório | Valor                            | Predefinição             | O que faz                                                                                                                                                                                                                                                      |
| ----------------------- | ----------- | -------------------------------- | ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | não         | booleano                         | `true`                   | `true`: chove, neva e há tempestades aqui. `false`: nunca chove, neva nem há tempestades aqui                                                                                                                                                                  |
| `lightning`             | não         | booleano                         | `true`                   | `true`: a chuva e as tempestades vêm com relâmpagos. `false`: vêm sem relâmpagos                                                                                                                                                                               |
| `snow`                  | não         | booleano                         | `true`                   | `true`: a neve assenta. `false`: a neve nunca assenta                                                                                                                                                                                                          |
| `freeze`                | não         | booleano                         | `true`                   | `true`: a água congela. `false`: a água nunca congela                                                                                                                                                                                                          |
| `alwaysRain`            | não         | booleano                         | `false`                  | `true`: chove aqui sempre, sem períodos limpos, antes de qualquer `cycle`. `false`: o `cycle` define o tempo como habitualmente. Ignorado quando `precipitation` é `false`                                                                                     |
| `cycle.rainTicks`       | não         | número inteiro ou `[min, max]`   | `[1000, 4600]`           | Quanto dura uma aguaceira                                                                                                                                                                                                                                      |
| `cycle.clearTicks`      | não         | número inteiro ou `[min, max]`   | `[1000, 3000]`           | Quanto dura o período seco entre aguaceiras                                                                                                                                                                                                                    |
| `cycle.maxStrength`     | não         | número decimal, acima de 0 até 1 | `0.6`                    | A maior intensidade que uma aguaceira atinge. Cada aguaceira oscila entre um quarto disto e a totalidade. Durante uma trovoada, a chuva ignora este valor e chega à força total                                                                                |
| `cycle.thunderTicks`    | não         | número inteiro ou `[min, max]`   | nenhum                   | Quanto dura uma trovoada. Sem isto, o ciclo nunca tem tempestades                                                                                                                                                                                              |
| `cycle.calmTicks`       | não         | número inteiro ou `[min, max]`   | `[12000, 180000]`        | Quanto dura a calmaria entre tempestades                                                                                                                                                                                                                       |
| `cycle.thunderStrength` | não         | número decimal, acima de 0 até 1 | `1`                      | Quão escura fica uma tempestade. Os relâmpagos caem apenas acima de `0.9`                                                                                                                                                                                      |
| `rain.particle`         | não         | id de partícula                  | `minecraft:rain`         | O que salpica onde a chuva cai                                                                                                                                                                                                                                 |
| `rain.sound`            | não         | nome de som                      | `minecraft:weather.rain` | O som da chuva                                                                                                                                                                                                                                                 |
| `rain.volume`           | não         | número decimal                   | `0.2`                    | O seu volume, reduzido a metade quando a chuva cai por cima de ti                                                                                                                                                                                              |
| `rain.interval`         | não         | número inteiro                   | `3`                      | Quão raramente o som toca; mais alto é mais espaçado, `0` toca-o a cada oportunidade                                                                                                                                                                           |
| `rain.color`            | não         | cor hexadecimal                  | `#FFFFFF`                | Tonalidade da chuva a cair                                                                                                                                                                                                                                     |
| `rain.snowColor`        | não         | cor hexadecimal                  | `#FFFFFF`                | Tonalidade da neve a cair                                                                                                                                                                                                                                      |
| `rain.colorMode`        | não         | `multiply` ou `solid`            | `multiply`               | Como `rain.color` se combina com a textura da chuva: `multiply` tinge os riscos cinzento-azulados, pelo que as cores vivas saem escuras; `solid` desenha os riscos em `rain.color`, mantendo a forma e a transparência; a luz da noite continua a escurecê-los |
| `rain.angle`            | não         | número decimal, 0 a 180          | `0`                      | Graus a partir da vertical: `90` sopra de lado, `180` sobe na vertical. É desenhada inclinada, no máximo, 75 graus                                                                                                                                             |
| `rain.heading`          | não         | número decimal, graus            | `0`                      | Para onde sopra: `0` sul, `90` oeste, `180` norte, `270` este                                                                                                                                                                                                  |
| `rain.splashColor`      | não         | cor hexadecimal                  | sem tonalidade           | Tonalidade dos salpicos onde a chuva cai. Sem ela, não têm tonalidade                                                                                                                                                                                          |
| `rain.splashUpward`     | não         | booleano                         | `false`                  | `true`: a chuva que sobe (`angle` acima de `90`) continua a salpicar no chão e a tocar o seu som. `false`: a chuva que sobe não salpica                                                                                                                        |
| `wind.gust`             | não         | número decimal, 0 a 90           | `15`                     | Graus que uma rajada acrescenta a `angle` no seu pico, nunca além da horizontal                                                                                                                                                                                |
| `wind.every`            | não         | número inteiro ou `[min, max]`   | `[200, 600]`             | Ticks de uma rajada à seguinte                                                                                                                                                                                                                                 |
| `wind.swing`            | não         | número decimal, 0 a 180          | `30`                     | Graus que uma rajada desvia `heading` para cada lado                                                                                                                                                                                                           |

Um bloco `wind` torna a chuva rajada. De vez em quando, uma rajada inclina-a até `gust` graus mais e desvia a sua direção até `swing` graus para um lado, intensificando-se e desvanecendo em quatro segundos; as rajadas surgem com `every` ticks de intervalo. A chuva e a neve inclinam-se com ela, e as partículas ambiente da dimensão derivam no sentido para onde a chuva se inclina, com ou sem rajadas. Um bloco `wind` sem bloco `rain` dá à chuva as suas predefinições.

As outras dimensões partilham a chuva da Superfície. Um `cycle` dá a esta uma meteorologia própria: as aguaceiras vêm e vão segundo os tempos acima, faça a Superfície o que fizer. Com `thunderTicks` também há tempestades, com tempos próprios; uma tempestade que encontre uma aguaceira leva-a à força máxima, escurece o céu e, com `lightning` em `true`, traz relâmpagos. `weatherCeiling` num [modelo de mundo](#modelos-de-mundo) continua a limitar a altura a que a chuva chega. Uma [janela de tempo](#o-bloco-time) com `precipitation: false` limita a chuva ao resto do dia: uma aguaceira que já esteja a cair desvanece-se em poucos segundos e o tempo espera até a janela terminar, e uma com `alwaysRain` faz chover a cântaros durante a sua parte do dia.

Um bloco `rain` muda o aspeto e o som da chuva e da neve aqui, com ou sem `cycle`; sem um, têm o aspeto e o som do vanilla.

### O bloco `ambience`

*dimensões*

| Chave            | Obrigatório | Valor                          | Predefinição     | O que faz                                                                                                                                                                                                                                    |
| ---------------- | ----------- | ------------------------------ | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `music`          | não         | nome de som                    | nenhum           | Música reproduzida aqui no lugar das faixas habituais, também em criativo. Ao chegar, corta a faixa anterior                                                                                                                                 |
| `musicDelay`     | não         | número inteiro ou `[min, max]` | `[12000, 24000]` | Ticks de silêncio entre duas faixas                                                                                                                                                                                                          |
| `loopSound`      | não         | nome de som                    | nenhum           | Um som que se repete enquanto estiveres aqui, surgindo gradualmente quando chegas e desvanecendo quando sais                                                                                                                                 |
| `ambientSound`   | não         | nome de som                    | nenhum           | Um som tocado de vez em quando, o som de adições de um bioma                                                                                                                                                                                 |
| `soundChance`    | não         | 0.0 a 1.0                      | `0.0111`         | A probabilidade, em cada tick, de `ambientSound` tocar                                                                                                                                                                                       |
| `particle`       | não         | id de partícula                | nenhum           | Uma partícula a flutuar no ar à tua volta, como `minecraft:ash`, `minecraft:white_ash`, `minecraft:crimson_spore` ou `minecraft:dust`                                                                                                        |
| `particleChance` | não         | 0.0 a 1.0                      | `0.00625`        | A sua densidade, contada como os biomas modernos a contam: em cada tick são tentados cerca de 667 pontos num raio de 16 blocos e mais 667 num raio de 32, e cada um que não seja um bloco completo mostra a partícula com esta probabilidade |
| `particleColor`  | não         | cor hexadecimal                | nenhum           | O tom de uma partícula que o aceite: `minecraft:dust`, `minecraft:entity_effect` e `minecraft:ambient_entity_effect`                                                                                                                         |

Um bloco `ambience` dá à dimensão a sua própria música, sons e partículas a flutuar. As chaves alimentam os efeitos de bioma do próprio jogo (música, ciclo ambiente, som de adições e partícula ambiente), pelo que tocam e se veem como os de um bioma, e a definição de vídeo Partículas reduz-as da mesma forma. Uma chave definida aqui prevalece sobre todos os biomas da dimensão; uma omitida deixa a cada bioma a sua, pelo que o JSON de um bioma vanilla com os seus efeitos também funciona.

### Ambientes

*dimensões*

```json
{
  "environments": {
    "storm": {
      "sky": { "skyColor": "#4A5260", "fogColor": "#5A6070", "fogDensity": 0.5, "cloudColor": "#3A3F48", "lightSkyColor": "#B0B8D0" },
      "ambience": { "loopSound": "minecraft:weather.rain" }
    },
    "aurora": {
      "sky": { "aurora": { "color": "#40FF90" }, "starBrightness": 1.0 }
    },
    "swarm": {
      "spawning": { "surfaceNightMonsterRate": 4.0, "undergroundNightMonsterRate": 4.0, "monsterCap": 210, "weights": { "minecraft:zombie": 10, "minecraft:creeper": 0 } }
    },
    "harvest": {
      "growth": {
        "crops": 2.0, "saplings": 2.0, "animals": 2.0, "breeding": 1.5,
        "byBlock": { "minecraft:wheat": 4.0, "minecraft:melon_stem": 0.0, "#minecraft:saplings": 0.5 },
        "tooltip": "here",
        "waiver": { "blocks": ["minecraft:glass", "#minecraft:impermeable"], "within": 6, "scale": 1.0, "kinds": ["crops", "saplings"], "clear": false },
        "water": { "within": 4, "fluids": ["minecraft:water"], "scale": 0.0, "farmland": true },
        "sneak": { "chance": 0.25, "radius": 3, "height": 1, "blocks": ["minecraft:wheat", "#minecraft:saplings"], "except": ["minecraft:carrots"], "mode": "bonemeal", "ticks": 1, "hunger": 1, "cooldown": 10, "most": 64, "particles": true, "sound": false, "gameModes": ["survival", "adventure"], "items": ["#minecraft:hoes"], "equipment": { "head": "minecraft:leather_helmet" }, "enchantment": "minecraft:unbreaking", "damage": 1, "grass": false, "toggle": true }
      }
    },
    "bloodmoon": {
      "layered": true,
      "fade": 100,
      "sky": { "skyColor": "#5A1010", "fogColor": "#401010" },
      "mobs": { "entities": ["#monster"], "health": 2.0, "damage": 1.5, "speed": 1.2, "effectPool": { "chance": 0.45, "effects": [{ "potion": "minecraft:speed", "weight": 3 }, { "potion": "minecraft:strength", "weight": 3 }, { "potion": "minecraft:invisibility" }] }, "equipment": { "head": { "item": "minecraft:iron_helmet", "dropChance": 0.0 }, "mainhand": { "item": "minecraft:iron_sword" } } }
    },
    "bounty": {
      "loot": { "minecraft:entities/cow": "mypack:entities/rich_cow", "minecraft:chests/simple_dungeon": "mypack:chests/bounty" },
      "trades": [
        { "profession": "minecraft:farmer", "career": "farmer", "level": 1, "buy": { "item": "minecraft:wheat", "min": 10 }, "sell": { "item": "minecraft:emerald" } }
      ]
    },
    "longnight": {
      "rules": { "dayLength": 48000, "weather": "thunder", "difficulty": "hard", "sleep": false, "weatherSpeed": 2.0, "localDifficulty": 3.0, "wakeAt": 1000 }
    },
    "deepwinter": {
      "rules": { "snow": { "place": "any", "freeze": "any", "whenDry": true } }
    },
    "thaw": {
      "rules": { "snow": { "melt": "always", "meltChance": 0.25, "meltBlocks": ["minecraft:snow", "minecraft:ice"] } }
    },
    "siege": {
      "raids": { "every": 72000, "start": "mypack:raid", "waves": 2.0, "points": 2.0 }
    },
    "desertheat": {
      "biomes": ["minecraft:desert"],
      "sky": { "skyColor": "#E0A050", "fogColor": "#D8B070" }
    }
  }
}
```

`environments` dá à dimensão outras aparências para mudar durante o jogo. Cada uma é um conjunto de chaves `sky` e `ambience` posto por cima das da dimensão: uma chave que fica de fora mantém o valor da dimensão, um objeto como `sun` ou `aurora` junta-se ao da dimensão, e uma lista como `cloudLayers` ou `bodies` substitui a dela. Definir `sun`, `moon`, `bodies` ou `stars` traz o [renderizador do céu](#o-renderizador-do-céu), e `renderSky`, `renderClouds` e `renderWeather` desligam e voltam a ligar os do vanilla. Um ambiente também pode dar [janelas de tempo](#o-bloco-time) `windows`, que vêm antes das da dimensão onde se sobrepõem. Não pode mudar `dayLength` aí: um `time.dayLength` num ambiente é ignorado com um erro no log, e `rules.dayLength` abaixo é a chave para isso.

`/rdplserver environment <dimension> <name>` muda a dimensão para um ambiente, e `default` devolve-lhe o seu próprio aspeto; `/rdplserver environment` lista cada dimensão que tem ambientes e o que cada uma está a usar. O comando precisa do nível de permissão 2, por isso uma função pode executá-lo: o `runs` de uma [regra de carta](08-game-modes.md#cartas), um turno ou uma ronda de pontuação, uma incursão ou um bloco de comandos podem assim mudar o céu, a uma hora do dia, num dia, depois de algum tempo de jogo ou com qualquer outro gatilho. A dimensão é indicada pelo seu id, como `minecraft:overworld` ou `mypack:mars`. O ambiente em uso é guardado com o mundo, por isso um reinício mantém-no, e o servidor envia-o a cada jogador quando entra e a todos quando muda. As [janelas de tempo](#o-bloco-time) continuam a aplicar-se por cima.

Um ambiente com `layered` a `true` não substitui o ambiente de toda a dimensão em uso, como uma estação: é ligado ao lado, como um com `biomes`, e cobre toda a dimensão ou os seus `biomes`. As chaves que omite vêm do ambiente por baixo, por isso uma lua de sangue que só dá um `skyColor` mantém o tom da estação, e uma que só dá `crops` mantém os `saplings` da estação. `fade` é o número de ticks em que a densidade do nevoeiro, a cor do nevoeiro e a cor do sol entram aos poucos quando o ambiente se liga e saem quando se desliga; a predefinição `0` muda-os de uma vez.

Um ambiente com `biomes` aplica-se só a esses biomas. `/rdplserver environment <dimension> <name>` liga-o a par do que a dimensão inteira usa, e `/rdplserver environment <dimension> <name> off` desliga-o outra vez; `off` no ambiente da dimensão inteira devolve-lhe o seu próprio aspeto. Podem estar vários ligados ao mesmo tempo, e onde os seus biomas se sobrepõem ganha o último a ser ligado. Um jogador que esteja num desses biomas vê-o, e no resto a dimensão fica como estava. Cada ambiente em uso é listado, guardado e enviado da mesma forma.

Um ambiente também pode ter um bloco `spawning`, que altera o surgimento natural na dimensão enquanto o ambiente estiver ligado. As chaves de taxa e de limite têm os nomes e os significados de [Spawn](09-control-1.md#spawn) e substituem os valores do mundo e dos biomas. `weights` ajusta a frequência com que um mob indicado é escolhido: `10` torna-o dez vezes mais provável e `0` impede-o de surgir sozinho. Com `biomes`, o bloco aplica-se só aí, e onde vários ambientes se sobrepõem decide o que foi ligado por último, como no céu. Um limite conta o tipo de mob na dimensão inteira, como o vanilla faz, mas trava os novos surgimentos só onde o bloco se aplica. Uma chave que o bloco omite mantém o valor habitual. Desligar o ambiente termina tudo isto de imediato: os mobs que já surgiram ficam. As taxas valem em qualquer lugar onde valham as taxas de surgimento do mundo, incluindo os mobs de spawners; os limites e os pesos afetam só o surgimento natural, e os ovos e os comandos nunca são afetados.

Um ambiente também pode ter um bloco `growth`, que acelera ou abranda o crescimento na dimensão enquanto o ambiente estiver ligado. `crops` abrange culturas, caules, cacau, verruga do Nether, cana-de-açúcar, cato, flores de chorus e qualquer planta de um mod que cresça através do evento de culturas do Forge; `saplings` abrange rebentos que crescem até se tornarem árvores; `animals` abrange a rapidez com que as crias crescem; `breeding` abrange quanto tempo demora até os animais que acabaram de procriar poderem procriar de novo, e em `0` os animais alimentados deixam de ter crias. Cada um é um multiplicador de `0` a `100`: `1` é a velocidade habitual, `0.5` metade, `2` o dobro e `0` interrompe-o. Acima de 1, a planta recebe oportunidades extra de crescer de cada vez que o jogo a escolhe para crescer, pelo que a luz, o solo e a água continuam a contar. O pó de osso, a alimentação e os comandos nunca são afetados. Com `biomes`, o bloco aplica-se só aí, e onde vários ambientes se sobrepõem decide o que foi ligado por último, como no céu. Uma chave omitida mantém a velocidade habitual. Desligar o ambiente repõe de imediato a velocidade habitual; o que já cresceu fica como está.

Dentro de `growth`, `byBlock` define a velocidade de um bloco de cultura ou de rebento, ou de um grupo, no lugar do valor de `crops` ou `saplings`: um id de bloco como `minecraft:wheat`, ou uma tag de bloco com `#`, como `#minecraft:saplings`, com um número de `0` a `100`. Um id de bloco sobrepõe-se a uma tag, e quando duas tags coincidem, ganha a que foi escrita primeiro. `tooltip` mostra a velocidade numa semente, num rebento ou no item de uma cultura: `here` dá a do ambiente em que está quem o segura, `year` acrescenta uma linha por cada estação da dimensão, e `off`, o valor por omissão, não mostra nada. Precisa do mod no cliente, por isso com `vanillaClients` em `true` não se mostra nada. `waiver` aumenta a velocidade das plantas que têm um bloco da lista por cima, como vidro sobre uma cultura de inverno: enquanto um dos `blocks` estiver a `within` blocos ou menos mesmo por cima da planta, ela cresce a `scale` em vez da velocidade do ambiente, para os `kinds` indicados. Com `clear` em `true`, nenhum bloco entre a planta e o bloco da lista pode ser totalmente opaco, pelo que um teto de lajes de pedra pelo meio termina a exceção. Os animais e a reprodução nunca usam `byBlock` nem `waiver`.

`water` faz com que as plantas precisem de um fluido da lista por perto: um bloco com um dos `fluids` (ids ou tags de fluido com `#`) a `within` blocos na horizontal e `height` camadas acima e abaixo da planta conta, a correr ou só fonte conforme `flowing`, e os blocos com água (waterlogged) também contam. Sem `blocks`, abrange culturas e caules, incluindo as culturas de pacote, e rebentos, incluindo os rebentos de pacote; cato, cana-de-açúcar, verruga do Nether, coro, cacau e as plantas de outros mods só entram quando indicados em `blocks`. `except` retira blocos de qualquer um dos dois. A velocidade é a da estação, de `byBlock` ou de `waiver`, multiplicada por `scale` enquanto não se encontrar água; assim, um `scale` de `0` para o crescimento e `0.25` cresce a um quarto, e uma planta já parada não é procurada. `farmland` e `rain` contam a terra agrícola hidratada e a chuva que cai como água; `waiver` levanta a exigência enquanto o `waiver` do ambiente se aplica, e `bonemeal` recusa a farinha de ossos numa planta abrangida sem água. Com `breaks` definido como `true`, uma planta abrangida sem água solta-se e deixa cair o seu saque na próxima tentativa de crescimento, em vez de apenas parar de crescer; as plantas sob uma exceção ou a chuva, ou em chunks não carregados, nunca são partidas. Uma procura que chega a um chunk não carregado encontra água, por isso nada para nem parte na margem da terra carregada. A RDPL nunca torna as culturas de origem encharcadas, por isso uma planta dentro de água não conta como chave. Os rebentos do Dynamic Trees nunca são tocados pelo crescimento nem por `breaks`; um indicado em `blocks` só é afetado por `bonemeal`. Com `tooltip` ativo, as sementes e os rebentos mostram uma linha de água.

Dentro de `growth`, `sneak` faz o agachar do jogador fazer crescer as plantas à volta dele. Cada vez que um jogador começa a agachar-se no chão, cada planta a até `radius` blocos para os lados e até `height` blocos para cima ou para baixo tem `chance` de crescer, até `most` plantas, das mais próximas para as mais distantes. Com `mode` `bonemeal`, a planta cresce como se tivesse recebido pó de osso, seja qual for a luz; com `tick`, recebe `ticks` ticks aleatórios (um por omissão), que continuam a seguir a luz e as outras regras de crescimento e costumam movê-la menos. Com `mode` `auto`, uma planta que aceita pó de osso cresce assim, e qualquer outra planta que recebe ticks aleatórios (cana-de-açúcar, cato, um caule maduro) recebe `ticks` ticks aleatórios, até 16, que é também quantos ticks aleatórios dá o modo `tick`. Sem `blocks`, as plantas são culturas, caules, cacau, verruga do Nether e rebentos, incluindo tudo o que estiver nas tags `minecraft:crops` e `minecraft:saplings`; `blocks` substitui isso por uma lista de ids de bloco ou `#` seguido de uma tag de bloco, como `#minecraft:saplings`, e `except` lista os blocos que nunca crescem, mesmo quando `blocks` ou o padrão os incluiriam. Uma planta cuja velocidade de crescimento neste ambiente é `0`, por `crops`, `saplings`, `byBlock` ou um `waiver`, não cresce com o agachar; as outras velocidades não mudam isso. `hunger` faz cada agachar que fez crescer algo custar essa quantidade de pontos de comida, tirados diretamente do nível de comida; um agachar é ignorado enquanto o nível de comida do jogador estiver abaixo disso, e os jogadores no modo criativo não pagam nada. `cooldown` é o número mínimo de ticks entre dois agachares de um mesmo jogador que contam, pelo que manter a tecla premida ou carregar nela depressa não faz crescer nada a mais. `particles` mostra a faísca de pó de osso em cada planta que cresceu, `sound` acrescenta o som de pó de osso, e `gameModes` limita os modos de jogo que contam; os espectadores nunca contam. `items` faz um agachar contar só enquanto o jogador tiver um item correspondente numa das mãos, sendo um id de item ou `#` seguido de uma tag de item, como `#minecraft:hoes`; `equipment` só conta enquanto cada slot listado tiver um item correspondente, e `enchantment` exige também que cada um desses itens tenha esse encantamento; `damage` tira essa durabilidade a cada um desses itens por cada planta que cresceu, e os itens de um jogador no modo criativo não perdem nada. `grass` permite que um jogador com um bloco de relva na mão secundária transforme a terra na área em relva, com `chance`. `toggle` permite que cada jogador ligue e desligue o efeito para si com `/rdplserver sneak off` e `/rdplserver sneak on` (sem palavra nenhuma não muda nada); a escolha fica guardada, e o comando só informa que está desligado onde `toggle` não é `true`. `radius` pode chegar a 16, e uma caixa maior custa mais, pelo que `most` continua a limitar as plantas que crescem por agachar. Só funciona num servidor ou num servidor integrado, e um jogador falso (uma máquina a agir como jogador) nunca conta.

Um ambiente também pode ter um bloco `mobs`, que altera os mobs da dimensão enquanto o ambiente está ativo, por exemplo para um evento como uma lua de sangue. `entities` indica os mobs que ele altera por id, ou por tipo com `#monster`, `#creature`, `#ambient`, `#water_creature` ou `#skeleton`, e abrange todos os monstros quando é omitido. `except` indica os mobs que o bloco deixa em paz, na mesma forma, e só um mob que `entities` abranja é afetado por ele. `fireImmune` com `true` impede os mobs de arder, pelo sol, fogo ou lava, enquanto o ambiente estiver ativo. `mobs` pode também ser uma lista destes objetos, cada um com o seu `entities`; um mob usa o primeiro objeto da lista que o abranja. `health`, `damage` e `speed` multiplicam a vida máxima do mob, o dano do seu ataque corpo a corpo e a sua velocidade a andar; a vida atual do mob acompanha o máximo. `equipment` dá a cada mob um item numa ranhura que esteja vazia, com a probabilidade de o largar ao morrer. O ambiente que um mob recebe é decidido no sítio onde ele está quando aparece ou é carregado, e de novo para cada mob carregado sempre que um ambiente é mudado; `biomes` e as sobreposições valem como no céu. Um mob mantém a alteração enquanto esse ambiente continuar ativo, mesmo depois de um reinício. Quando o ambiente é desativado, a vida, o dano e a velocidade voltam ao normal, e o equipamento que o ambiente deu desaparece se o mob ainda o tiver. `effects` dá a cada mob efeitos de poção enquanto o ambiente estiver ativo, cada um com um id de `potion` e um `amplifier` (0 é o nível I), sem partículas; um mob que já tenha essa poção mantém a sua, e os mobs mortos-vivos não recebem regeneração nem veneno. Desaparecem quando o ambiente é desativado. `effectPool` funciona como `effects`, mas cada mob recebe no máximo um efeito, escolhido ao acaso da lista, e o seu `chance` decide se o mob recebe algum. Com `vanish` a `true`, os mobs desaparecem sem drops quando o ambiente é desativado, ou quando um deles é carregado depois de ele ter terminado, como faria um despawn: um mob que nunca faz despawn, como um com nome de etiqueta ou um que apanhou um item, fica e volta ao normal. `targets` indica ids de entidades que os mobs caçam enquanto o ambiente está ativo, incluindo `minecraft:player`, pelo que um lobo com `"targets": ["minecraft:player"]` passa a atacar jogadores com olhos vermelhos. Só um mob andante com um ataque próprio, como um lobo, uma aranha ou um zombie, age sobre isso, e um domesticado nunca. Quando o ambiente é desativado, o mob desiste da caçada, e um lobo acalma-se. As flechas, as bolas de fogo e as explosões mantêm o seu dano, e os jogadores nunca são alterados.

Um ambiente também pode levar um bloco `loot`, que troca uma tabela de saque por outra enquanto o ambiente está ativo: o que os mobs largam, a pesca, as recompensas de conquistas e os baús e vagonetas com baú que um mundo gera. Um baú é preenchido a primeira vez que é aberto, por isso o ambiente ativo nesse momento decide o que lá está. Uma tabela associada a `minecraft:empty` não larga nada. Um bloco `trades` lista trocas na forma de [Trocas](04-crafting-loot-and-trade.md#trocas); um aldeão cuja profissão ele nomeia oferece essas trocas, até ao nível dele, em vez das suas enquanto o ambiente está ativo, e volta a ter as suas quando é desativado. Cada aldeão guarda as duas: as trocas feitas, as ofertas esgotadas e as reposições continuam de onde estavam quando o ambiente volta, mesmo após reiniciar. É preciso dar trocas de nível 1 para cada profissão listada, senão um aldeão novo dessa profissão não tem nada para oferecer. Os comerciantes ambulantes nunca são alterados. Com `biomes` e sobreposições, como no céu.

Um ambiente também pode ter um bloco `rules`, que muda o funcionamento do mundo enquanto estiver ligado. `dayLength` estica o dia como [`time.dayLength`](#o-bloco-time), `weather` mantém o clima em `clear`, `rain` ou `thunder`, e `weatherSpeed` faz o clima da dimensão ir e vir mais depressa ou mais devagar, com `0` a deixá-lo como está; sem um `weather.cycle`, acelera o clima do overworld, que as outras dimensões partilham. `difficulty` substitui aqui a dificuldade do mundo, antes de `worldDifficulty`, e `localDifficulty` define a dificuldade local, de `0` a `6.75`, que decide com que frequência os mobs nascem com armadura ou apanham itens. Com `sleep` definido como `false`, ninguém pode dormir e quem está a dormir acorda; `wakeAt` define a hora do dia em que uma noite de sono termina, o que só move o relógio no overworld, como o salto da vanilla. `sleep`, `localDifficulty` e `snow` seguem `biomes` e as sobreposições como no céu; as outras chaves cobrem a dimensão inteira, por isso um ambiente com `biomes` que indique uma delas fica registado no log e a chave é ignorada. Desligar o ambiente repõe tudo de imediato; o clima volta aos poucos em alguns segundos.

Dentro de `rules`, `snow` decide onde a neve assenta e onde a água congela enquanto o ambiente está ativo. `place` e `freeze` aceitam cada um um de quatro valores. `default` mantém o `weather.snow` ou o `weather.freeze` da dimensão e o teste de bioma frio do vanilla. `biome` mantém o teste de bioma frio, mas ignora um `false` no bloco `weather` da dimensão. `any` deixa qualquer bioma receber neve ou gelo, por mais quente que seja, e ignora também esse `false`. `never` impede. A neve só cai com chuva, e a água congela mesmo com tempo limpo, como no vanilla; continuam a ser necessários céu aberto, luz de bloco abaixo de 10 e um chão onde a neve possa assentar. Com `whenDry`, a neve assenta também sem chuva, à volta de cada jogador, na área onde o jogo atualiza os blocos, mais ou menos à velocidade com que a chuva a acrescentaria. `melt: always` derrete os blocos de `meltBlocks` no topo de cada coluna nessa mesma área, independentemente da luz ou do bioma. Uma camada de neve perde uma camada de cada vez, e o gelo passa a água, ou desaparece onde o `waterVaporizes` da dimensão está em `true`. Qualquer outro bloco da lista, como `minecraft:snow_block`, é removido. `meltChance` indica a probabilidade de uma coluna verificada derreter: com `1`, uma coluna perto de um jogador derrete mais ou menos tão frequentemente como a chuva lhe acrescentaria uma camada, e o valor por defeito é dezasseis vezes mais lento. Com `melt: always`, o `whenDry` não faz nada. Nada fica guardado: quando o ambiente se desliga, o degelo para onde está, e o que já derreteu ou assentou fica como está.

Um ambiente também pode levar um bloco `raids`, que altera as [invasões](08-game-modes.md#invasões) da dimensão enquanto está ativo. Com `every`, cada jogador mantém uma contagem dos ticks que passa onde o ambiente está ativo. Quando chega a `every`, uma das invasões indicadas em `start` começa nele, como se trouxesse o seu `omen`: na aldeia em que se encontra, ou à sua volta quando a invasão tem `anywhere`. Se a invasão não puder começar aí, a contagem fica cheia e o relógio tenta de novo a cada segundo. Qualquer invasão que comece repõe a contagem a 0 de todos os jogadores a até `reach` dela, pelo que `every` é o tempo mínimo entre invasões. `waves` e `points` multiplicam o número de vagas e os pontos de cada invasão que começa sob o ambiente, incluindo a do `omen` e a de `/rdplserver raid`. Ambos são arredondados, e uma invasão tem sempre pelo menos uma vaga; depois do fim da lista própria da invasão, a sua última vaga volta a vir. Uma invasão mantém as vagas e os pontos com que começou, mesmo que o ambiente se desative, e ficam guardados com ela. Com `biomes`, o relógio é avaliado onde o jogador está, e as vagas e os pontos no centro da invasão. Onde vários ambientes se sobrepõem, decide o que foi ativado em último. A contagem fica em pausa onde nenhum ambiente dê `every`, e é guardada com o jogador, uma contagem por dimensão.

| Chave                                                  | Obrigatório  | Valor                                        | Predefinição                          | O que faz                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------------------------------------------ | ------------ | -------------------------------------------- | ------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | não          | objeto                                       | nenhum                                | Um ambiente. O nome é uma só palavra, qualquer uma exceto `default`                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.biomes`                           | não          | lista de nomes de biomas                     | todos os biomas                       | Ids de bioma como `minecraft:desert`, ou `#tag` para uma tag de bioma como `#minecraft:is_ocean`. O ambiente passa a aplicar-se só a esses biomas                                                                                                                                                                                                                                                          |
| `environments.<name>.layered`                          | não          | true ou false                                | `false`                               | `true`: ligado, o ambiente não toma o lugar da estação ou de outro ambiente de toda a dimensão em uso, fica por cima. Uma chave que omite, de `sky` ou `ambience`, de `growth` ou `spawning`, ou um bloco inteiro `mobs`, `loot`, `trades` ou `raids`, mantém o valor do ambiente de baixo. Cobre toda a dimensão ou os seus `biomes`. As `rules` de um ambiente assim seguem as regras de um com `biomes` |
| `environments.<name>.fade`                             | não          | número inteiro de ticks, 0 a 1200            | `0`                                   | Ticks que o céu leva a entrar quando o ambiente se liga e a sair quando se desliga (um sobreposto ou de bioma muda aos poucos quando o jogador o vê começar ou acabar). A densidade e a cor do nevoeiro e a cor do sol mudam aos poucos; todas as outras chaves do céu mudam de uma vez. `0` muda de uma vez                                                                                               |
| `environments.<name>.sky`                              | não          | objeto                                       | nenhum                                | Chaves do [bloco `sky`](#o-bloco-sky), exceto as que o mundo fixa uma vez ao carregar: `hasSkyLight`, `surfaceWorld`, `respawn`, `respawnDimension`, `spawning`, `nether`, `beds`, `waterVaporizes`, `groundLevel`, `movementFactor`, `fixedTime` e `ambientLight`                                                                                                                                         |
| `environments.<name>.ambience`                         | não          | objeto                                       | nenhum                                | Chaves do [bloco `ambience`](#o-bloco-ambience)                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.time.windows`                     | não          | lista de objetos                             | nenhum                                | [Janelas de tempo](#o-bloco-time) adicionadas antes das da dimensão. Nenhuma outra chave de `time` pode ser dada aqui                                                                                                                                                                                                                                                                                      |
| `environments.<name>.spawning`                         | não          | objeto                                       | nenhum                                | As chaves de taxa e limite de [Spawn](09-control-1.md#spawn), mais `weights`                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.spawning.weights`                 | não          | objeto de id de entidade para multiplicador  | nenhum                                | Multiplica o peso desse mob em todas as listas de spawn em que está; `0` impede-o de nascer naturalmente                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.spawning.minDistance`             | não          | número, 0 a 128                              | o 24 do vanilla                       | A distância mínima a que um mob gerado pelo mundo pode aparecer de um jogador, em blocos                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth`                           | não          | objeto                                       | nenhum                                | Velocidades de `crops`, `saplings`, `animals` e `breeding`                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.crops`                     | não          | número de 0 a 100                            | `1`                                   | Velocidade de crescimento das culturas; `0` interrompe-o                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.saplings`                  | não          | número de 0 a 100                            | `1`                                   | Velocidade de crescimento dos rebentos; `0` interrompe-o                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.mushrooms`                 | não          | número, 0 a 100                              | `1`                                   | Velocidade com que os cogumelos pequenos se espalham; `0` impede-o                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.animals`                   | não          | número de 0 a 100                            | `1`                                   | Rapidez com que as crias crescem; `0` mantém-nas crias                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.breeding`                  | não          | número de 0 a 100                            | `1`                                   | Rapidez com que a espera depois de procriar termina; `0` interrompe a procriação                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.byBlock`                   | não          | objeto de id de bloco ou `#tag` para número  | nenhum                                | Velocidade de um bloco de cultura ou de rebento, ou de um grupo, no lugar de `crops` ou `saplings`. Um id de bloco sobrepõe-se a uma tag; entre duas tags, ganha a escrita primeiro                                                                                                                                                                                                                        |
| `environments.<name>.growth.tooltip`                   | não          | `"off"`, `"here"`, `"year"`                  | `"off"`                               | Mostra a velocidade em sementes, rebentos e itens de cultura: `here` para o ambiente em que está quem o segura, `year` acrescenta uma linha por estação                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.waiver`                    | não          | objeto                                       | nenhum                                | Substitui a velocidade de crescimento de uma planta enquanto um bloco da lista estiver por cima dela                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.waiver.blocks`             | com `waiver` | lista de ids de bloco ou `#tag`              | nenhum                                | Os blocos que contam                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.waiver.within`             | não          | número inteiro de 1 a 64                     | `8`                                   | Quantos blocos por cima da planta são procurados                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.waiver.scale`              | não          | número de 0 a 100                            | `1`                                   | A velocidade usada em vez da normal enquanto a exceção vale                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.waiver.kinds`              | não          | lista de `crops`, `saplings`                 | ambos                                 | Que tipos a exceção abrange                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.waiver.clear`              | não          | `true` ou `false`                            | `false`                               | `true` exige que nenhum bloco entre a planta e o bloco da lista seja totalmente opaco; `false` conta o bloco, haja o que houver pelo meio                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water`                     | não          | objeto                                       | nenhum                                | Faz as culturas e os rebentos precisarem de um fluido da lista por perto para crescer à velocidade total                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.within`              | não          | número inteiro de 1 a 16                     | `4`                                   | Alcance horizontal da procura em blocos; 4 é o alcance da terra agrícola vanilla                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.water.fluids`              | não          | lista de ids de fluido ou `#tag`             | `["minecraft:water"]`                 | Fluidos que contam, como `minecraft:water`, `#minecraft:water` ou um fluido de pacote pelo id. Um fluido a correr conta como fonte. Uma lista sem entrada utilizável volta à água                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.kinds`               | não          | lista de `crops`, `saplings`                 | ambos                                 | Que tipos precisam de água                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.blocks`              | não          | lista de ids de bloco ou `#tag`              | nenhum                                | Quando indicado, só estes blocos precisam de água, em vez do conjunto predefinido                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.except`              | não          | lista de ids de bloco ou `#tag`              | nenhum                                | Blocos que nunca precisam de água                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.scale`               | não          | número de 0 a 1                              | `0`                                   | Multiplicador da velocidade enquanto não há água; `0` para o crescimento, `0.25` é um quarto                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.flowing`             | não          | `true` ou `false`                            | `true`                                | `true`: a água a correr também conta como água. `false` conta apenas blocos de fonte, e um bloco com água conta como fonte                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.water.height`              | não          | número inteiro de 0 a 4                      | `1`                                   | Camadas acima e abaixo da planta que são procuradas; `1` cobre uma vala ao nível do solo                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.shape`               | não          | `"box"` ou `"diamond"`                       | `"box"`                               | `box` procura num quadrado à volta da planta; `diamond` mantém as células cujas distâncias nos dois eixos somam, no máximo, `within`                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.water.farmland`            | não          | `true` ou `false`                            | `false`                               | `true` conta a terra agrícola hidratada sob a planta como água, sem procura, quando a água é um dos fluidos. `false`: a terra agrícola nunca conta como água                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.rain`                | não          | `true` ou `false`                            | `false`                               | `true` conta a chuva que cai sobre a planta como água. `false`: a chuva não conta                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.bonemeal`            | não          | `true` ou `false`                            | `false`                               | `true` recusa a farinha de ossos numa planta abrangida sem água, e a farinha não se gasta. `false`: a farinha de ossos é usada na planta como habitualmente                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water.waiver`              | não          | `true` ou `false`                            | `false`                               | `true` levanta a exigência de água onde o `waiver` do ambiente se aplica à planta. `false`: a exigência de água mantém-se                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.breaks`              | não          | `true` ou `false`                            | `false`                               | `true` faz uma planta abrangida sem água soltar-se e deixar cair o seu saque na próxima tentativa de crescimento; um caule deixa o seu fruto. `false`: uma planta sem água fica como está                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak`                     | não          | objeto                                       | nenhum                                | Agachar faz crescer as plantas à volta; todas as chaves abaixo são opcionais                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.chance`              | não          | número maior que 0, até 1                    | `0.25`                                | Probabilidade de uma planta crescer por agachar                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.sneak.radius`              | não          | número inteiro de 1 a 16                     | `3`                                   | Blocos para cada lado do jogador                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.height`              | não          | número inteiro de 0 a 2                      | `1`                                   | Blocos acima e abaixo dos pés do jogador                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.blocks`              | não          | lista de ids de bloco ou `#nome`             | culturas e rebentos                   | As plantas que crescem (`#nome` é uma tag de bloco)                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.except`              | não          | lista de ids de bloco ou `#nome`             | nenhum                                | Blocos que nunca crescem                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.mode`                | não          | `"bonemeal"`, `"tick"`, `"auto"`             | `"bonemeal"`                          | Crescimento com pó de osso, ticks aleatórios, ou pó de osso onde funciona e ticks aleatórios no resto                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.ticks`               | não          | número inteiro de 1 a 16                     | `1`                                   | Ticks aleatórios por planta nos modos `tick` e `auto`                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.hunger`              | não          | número de 0 a 20                             | `0`                                   | Pontos de comida que um agachar que fez crescer algo custa; abaixo disso o agachar é ignorado                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.cooldown`            | não          | número inteiro de 4 a 600                    | `10`                                  | Ticks entre dois agachares que contam                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.most`                | não          | número inteiro de 1 a 256                    | `64`                                  | Máximo de plantas que crescem por agachar                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.particles`           | não          | `true` ou `false`                            | `true`                                | `true`: faísca de pó de osso nas plantas que cresceram. `false`: sem faísca                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.sneak.sound`               | não          | `true` ou `false`                            | `false`                               | `true`: som de pó de osso nas plantas que cresceram. `false`: sem som                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.gameModes`           | não          | lista de `survival`, `creative`, `adventure` | os três                               | Modos de jogo em que o agachar conta                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.items`               | não          | lista de ids de item ou `#nome`              | nenhum                                | O agachar só conta enquanto um item correspondente estiver numa das mãos (`#nome` é uma tag de item)                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.equipment`           | não          | objeto de slot para id de item ou `#nome`    | nenhum                                | Cada slot listado (`head`, `chest`, `legs`, `feet`, `mainhand`, `offhand`) tem de ter um item correspondente                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.enchantment`         | não          | id de encantamento                           | nenhum                                | Cada item correspondente tem de ter esse encantamento                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.damage`              | não          | número inteiro de 0 a 64                     | `0`                                   | Durabilidade retirada de cada item correspondente por planta que cresce                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.grass`               | não          | `true` ou `false`                            | `false`                               | `true`: com um bloco de relva na mão secundária, a terra na área passa a relva. `false`: não passa                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.sneak.toggle`              | não          | `true` ou `false`                            | `false`                               | `true`: os jogadores podem ligar e desligar o efeito para si com `/rdplserver sneak`. `false`: não o podem fazer                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs`                             | não          | objeto                                       | nenhum                                | Altera os mobs enquanto o ambiente estiver ligado                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.entities`                    | não          | lista de ids de entidade ou tipos            | `["#monster"]`                        | Ids como `minecraft:zombie`, ou `#monster`, `#creature`, `#ambient`, `#water_creature` ou `#skeleton`                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.except`                      | não          | lista de ids de entidade ou tipos            | nenhum                                | Mobs que o bloco não altera, mesmo que `entities` os abranja                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.fireImmune`                  | não          | true ou false                                | `false`                               | `true`: os mobs não ardem enquanto o ambiente está ativo                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.health`                      | não          | número maior que 0                           | `1`                                   | Multiplica a vida máxima                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.damage`                      | não          | número de 0 ou mais                          | `1`                                   | Multiplica o dano do ataque corpo a corpo                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.speed`                       | não          | número de 0 ou mais                          | `1`                                   | Multiplica a velocidade de caminhada; `0` mantém o mob parado                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.equipment`                   | não          | objeto de slot para item                     | nenhum                                | Slots `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`; só um slot vazio é preenchido                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.equipment.<slot>.item`       | sim          | id do item                                   | nenhum                                | O item dado                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | não          | número de 0 a 1                              | `0.085`                               | Probabilidade de o item cair quando o mob morre                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.mobs.effects`                     | não          | lista de objetos                             | nenhum                                | Efeitos de poção que os mobs têm enquanto o ambiente está ativo                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.mobs.vanish`                      | não          | true ou false                                | `false`                               | `true`: os mobs desaparecem quando o ambiente termina, a menos que nunca façam despawn                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.mobs.targets`                     | não          | lista de ids de entidade                     | nenhum                                | Mobs, ou `minecraft:player`, que os mobs caçam enquanto o ambiente está ativo                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.effectPool`                  | não          | objeto                                       | nenhum                                | Dá a cada mob no máximo um efeito sorteado de `effects`, uma vez, quando o ambiente o alcança pela primeira vez; tal como `effects`, dura enquanto o ambiente durar, e um mob que já tem essa poção fica com a sua                                                                                                                                                                                         |
| `environments.<name>.mobs.effectPool.chance`           | não          | número 0 a 1                                 | `1`                                   | A probabilidade de um mob receber algum efeito do conjunto. `0.45` deixa 55 por cento dos mobs sem nenhum                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.effectPool.effects`          | sim          | lista de objetos                             | nenhum                                | O conjunto. Cada entrada aceita `potion` (obrigatório), `amplifier` (0 a 255, predefinição `0`) e `weight` (número inteiro a partir de 1, predefinição `1`); uma entrada é escolhida em proporção ao seu peso                                                                                                                                                                                              |
| `environments.<name>.loot`                             | não          | objeto de id de tabela para id de tabela     | nenhum                                | Troca cada tabela indicada pela dada enquanto o ambiente está ativo                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.trades`                           | não          | lista de trocas                              | nenhum                                | Entradas como em [Trocas](04-crafting-loot-and-trade.md#trocas); os aldeões de uma profissão listada oferecem só estas, até ao nível deles                                                                                                                                                                                                                                                                 |
| `environments.<name>.trades[].profession`              | sim          | id da profissão                              | nenhum                                | Com `career`, `level`, `buy`, `buySecondary`, `sell` e `maxUses` como em [Trocas](04-crafting-loot-and-trade.md#trocas)                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules`                            | não          | objeto                                       | nenhum                                | Regras do mundo enquanto o ambiente está ativo                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.rules.dayLength`                  | não          | inteiro maior que 0                          | própria                               | Duração de um dia, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.rules.weather`                    | não          | `clear`, `rain`, `thunder`                   | nenhum                                | Mantém o clima, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.weatherSpeed`               | não          | número de 0 a 100                            | `1`                                   | Velocidade a que o clima muda, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.thunderSpeed`               | não          | número, 0 a 100                              | `1`                                   | Velocidade com que a calmaria entre trovoadas acaba; `0` não deixa começar nenhuma; só a dimensão inteira, pelo que por estação num ambiente de estação sem `biomes`                                                                                                                                                                                                                                       |
| `environments.<name>.rules.difficulty`                 | não          | `peaceful`…`hard`                            | nenhum                                | Dificuldade, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.localDifficulty`            | não          | número de 0 a 6.75                           | do vanilla                            | Dificuldade local                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.sleep`                      | não          | booleano                                     | `true`                                | `true`: os jogadores podem dormir. `false`: ninguém consegue dormir                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.wakeAt`                     | não          | inteiro de 0 a 23999                         | `0`                                   | Hora do dia em que o sono termina, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.rules.gameRules`                  | não          | objeto de regra de jogo para valor           | nenhum                                | Regras de jogo enquanto o ambiente está ativo, só na dimensão inteira; uma alteração guardada de `/gamerule` de um operador prevalece                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.daylight`                   | não          | número, 0 a 1                                | `1`                                   | Ajusta o brilho do sol tal como o servidor o avalia; `0` faz o dia contar como noite para mobs, camas e sensores, só na dimensão inteira                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.rain`                       | não          | `default`, `never`, `always`                 | `default`                             | Onde chove enquanto o ambiente está ativo; segue `biomes`. `never`: aqui não cai chuva. `always`: quando chove no mundo, também chove aqui, em qualquer bioma e nunca sob a forma de neve. A meteorologia em si não muda                                                                                                                                                                                   |
| `environments.<name>.rules.snow`                       | não          | objeto                                       | nenhum                                | Neve e gelo enquanto o ambiente está ativo; segue `biomes`                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.snow.place`                 | não          | `default`, `biome`, `any`, `never`           | `default`                             | Onde a neve assenta: como a dimensão diz, só pelo teste de bioma frio, em todo o bioma ou em nenhum                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.rules.snow.freeze`                | não          | `default`, `biome`, `any`, `never`           | `default`                             | O mesmo para a água que congela                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.snow.whenDry`               | não          | booleano                                     | `false`                               | `true`: a neve também assenta sem chuva, à volta dos jogadores. `false`: a neve assenta só com chuva                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.snow.melt`                  | não          | `never`, `always`, `warm`                    | `never`                               | `always` derrete os `meltBlocks` à volta dos jogadores, independentemente da luz ou do bioma. `warm` só os derrete onde a temperatura, contando a altura e `chill`, é de pelo menos 0.15, pelo que os picos altos mantêm a neve                                                                                                                                                                            |
| `environments.<name>.rules.snow.meltChance`            | não          | número acima de 0, até 1                     | `0.0625`                              | Qual a probabilidade de uma coluna verificada derreter                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.snow.meltArea`              | não          | `players`, `loaded`                          | `players`                             | `players` derrete à volta dos jogadores; `loaded` derrete em todos os chunks carregados                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.snow.meltBlocks`            | não          | lista de IDs de blocos                       | `["minecraft:snow", "minecraft:ice"]` | O que derrete: uma camada de neve perde uma camada, o gelo passa a água (nada com `waterVaporizes`), qualquer outro bloco é removido                                                                                                                                                                                                                                                                       |
| `environments.<name>.raids`                            | não          | objeto                                       | nenhum                                | Altera as invasões: `every`, `start`, `waves` e `points`                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.raids.every`                      | não          | inteiro maior que 0                          | nenhum                                | Ticks que um jogador passa aqui antes de uma invasão começar nele. Requer `start`                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.raids.start`                      | com `every`  | id de invasão ou lista de ids                | nenhum                                | A invasão que o relógio inicia, ou as invasões entre as quais escolhe ao acaso                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.raids.waves`                      | não          | número maior que 0, até 100                  | `1`                                   | Multiplica quantas vagas uma invasão envia                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.raids.points`                     | não          | número de 0 a 100                            | `1`                                   | Multiplica os pontos que uma invasão vencida paga                                                                                                                                                                                                                                                                                                                                                          |

Qualquer outra chave num ambiente, ou uma das chaves `sky` acima, é ignorada com um erro no registo. Um mundo guardado com um ambiente que o pacote já não nomeia volta ao aspeto próprio da dimensão.

### Estações

*dimensões*

Uma estação é um ambiente, e `seasons` liga e desliga os ambientes da dimensão num ciclo anual.

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", ["autumn", "autumnlocal"], "winter"]
  },
  "environments": {
    "spring": { "growth": { "crops": 1.5 } },
    "summer": { "rules": { "weather": "clear" } },
    "autumn": { "sky": { "grassTint": "#E0A040", "foliageTint": "#FF8020" } },
    "autumnlocal": { "biomes": ["minecraft:plains"], "sky": { "grassTint": "#E0A040", "foliageTint": "#FF0000" } },
    "winter": { "growth": { "crops": 0.0 }, "sky": { "snowColor": "#D8E8FF" } }
  }
}
```

Cada entrada de `order` nomeia um ambiente, ou uma lista de nomes para alternar em conjunto, e as entradas revezam-se, cada uma durante `days` dias, antes de o ciclo recomeçar. Uma lista só pode ter um ambiente que cubra a dimensão inteira; os restantes precisam de `biomes`, como `autumnlocal` acima. O bloco `environments` tem de estar no mesmo ficheiro de dimensão.

Um dia são 24000 ticks do relógio do Overworld, o mesmo dia que o gatilho `day` das cartas conta, em qualquer dimensão que tenha estações. O dia 0 começa a primeira estação. O servidor verifica uma vez por segundo, com a dimensão carregada ou não: quando a estação muda, desliga os ambientes da anterior e liga os da seguinte, e regista `Dimension X enters the season 'name' on day N` no registo, com o primeiro nome da entrada. Só mexe nos nomes listados em `order`.

Um comando ou uma cama que mova o relógio move também a estação, e um mundo carrega na estação a que o seu dia pertence. Um ambiente ligado à mão mantém-se até à próxima mudança de estação. Um ambiente de bioma é colocado sobre as definições próprias da dimensão, não sobre a estação, pelo que repete qualquer tonalidade que queira manter. `rules.weatherSpeed` só atua no Overworld ou numa dimensão com `weather.cycle`.

Um percurso dá a um grupo de biomas um ciclo próprio, no lugar de `order`:

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", "autumn", "winter"],
    "tracks": [
      { "biomes": ["minecraft:desert", "minecraft:jungle", "minecraft:badlands", "minecraft:savanna"], "days": 4, "order": ["dry", "wet"] }
    ]
  },
  "environments": {
    "dry": { "growth": { "crops": 0.0 } },
    "wet": { "growth": { "crops": 1.5 } }
  }
}
```

`exclude` lista biomas, por nome ou `#tag` como `biomes`, em que os ambientes de estação não se aplicam ao crescimento das plantas nem à tonalidade da relva, folhagem e bétula: nenhuma velocidade de crescimento vinda de uma estação, seja a sua própria, a de uma faixa ou a de um ambiente de bioma, nem a cor simples do bioma. A tonalidade própria da dimensão e um ambiente que ativas à mão continuam a aplicar-se, e o céu segue a estação como antes. O mesmo vale para os blocos `rules`, `spawning` e `raids` da estação, a menos que `excludeRules` seja `true`: nesse caso os biomas excluídos também não recebem nenhum desses de uma estação. `exclude` tem prioridade sobre uma faixa que nomeie o mesmo bioma.

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#minecraft:is_ocean"], "excludeRules": true }
}
```

| Chave                  | Obrigatório   | Valor                                             | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                            |
| ---------------------- | ------------- | ------------------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasons`              | não           | objeto                                            | nenhum       | Liga e desliga os ambientes da dimensão num ciclo anual                                                                                                                                                                                                                                                                                                              |
| `seasons.days`         | com `seasons` | inteiro maior que 0                               | nenhum       | Dias que cada estação dura                                                                                                                                                                                                                                                                                                                                           |
| `seasons.start`        | não           | número inteiro                                    | 0            | Dias de quanto o ciclo é avançado; um valor negativo atrasa-o                                                                                                                                                                                                                                                                                                        |
| `seasons.clock`        | não           | `worldTime`, `totalTime`, `ownDay`                | `worldTime`  | Em que contam os dias as estações: a hora do Overworld, os ticks que o mundo já correu, ou um contador de dias próprio guardado                                                                                                                                                                                                                                      |
| `seasons.tracks`       | não           | lista de objetos de percurso                      | nenhum       | Biomas que seguem um ciclo próprio. Cada percurso tem `biomes` (obrigatório, uma lista de ids de bioma), `days` (acima de 0, predefinição `seasons.days`) e `order` (obrigatório, como em `seasons.order`). Um ambiente que um percurso nomeia não pode estar também em `seasons.order` nem noutro percurso; um percurso que quebre isto fica registado e é ignorado |
| `seasons.order`        | com `seasons` | lista de nomes de ambientes ou de listas de nomes | nenhum       | As estações por ordem. Uma entrada que é lista alterna os seus ambientes em conjunto                                                                                                                                                                                                                                                                                 |
| `seasons.exclude`      | não           | lista de nomes de biomas                          | nenhum       | Biomas onde as estações não alteram a velocidade de crescimento nem a tonalidade da relva, folhagem e bétula                                                                                                                                                                                                                                                         |
| `seasons.excludeRules` | não           | booleano                                          | `false`      | `true`: as `rules`, `spawning` e `raids` de uma estação também ficam de fora dos biomas excluídos. `false`: aplicam-se                                                                                                                                                                                                                                               |

### Relógio das estações

*itens*

Um item com `seasonClock` é um relógio das estações. O modelo dele lê a estação através de dois predicados, e um clique direito diz a quem o segura a estação e o dia dentro dela.

`<namespace>/items/*.json`

```json
{
  "seasonClock": { "dimension": "minecraft:overworld", "message": true },
  "variants": {
    "season_clock": {
      "maxSize": 1
    }
  }
}
```

E o modelo dele, `assets/mypack/models/item/season_clock.json`, com uma imagem para cada uma das quatro estações:

```json
{
  "parent": "item/generated",
  "textures": { "layer0": "mypack:item/clock_spring" },
  "overrides": [
    { "predicate": { "rdpl:year": 0.25 }, "model": "mypack:item/clock_summer" },
    { "predicate": { "rdpl:year": 0.5 }, "model": "mypack:item/clock_autumn" },
    { "predicate": { "rdpl:year": 0.75 }, "model": "mypack:item/clock_winter" }
  ]
}
```

| Chave                   | Obrigatório | Valor            | Predefinição       | O que faz                                                                                                                            |
| ----------------------- | ----------- | ---------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------ |
| `seasonClock`           | não         | `true` ou objeto | nenhum             | Faz do item um relógio das estações. `true` lê a dimensão em que está quem o segura                                                  |
| `seasonClock.dimension` | não         | id da dimensão   | a de quem o segura | De que dimensão mostra as estações                                                                                                   |
| `seasonClock.message`   | não         | booleano         | `true`             | `true`: um clique direito diz a quem o segura a estação e o dia dentro dela. `false`: um clique direito não diz nada a quem o segura |

| Predicado     | Valor                 | O que faz                                                                                                                                                     |
| ------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:year`   | decimal de 0 a 1      | Quanto do ano já passou: o número da estação mais a fração dos seus dias já decorridos, a dividir pelo número de estações. 0 onde a dimensão não tem estações |
| `rdpl:season` | inteiro a partir de 0 | O número da estação, 0 para a primeira entrada de `order`. Permite escolher imagens por estação em vez de por fração. 0 onde a dimensão não tem estações      |

Uma substituição aplica-se quando o predicado atinge o seu valor, e ganha a última que se aplica, por isso vão do menor para o maior, como na bússola localizadora com `angle`. Onde a dimensão não tem estações, a mensagem di-lo.

### Sensor das estações

*blocos*

Um bloco do tipo `seasonSensor` emite sinal de redstone conforme a estação de uma dimensão, e um comparador lê o mesmo número. Verifica o relógio de 100 em 100 ticks.

`<namespace>/blocks/*.json`

```json
{
  "type": "seasonSensor",
  "material": "rock",
  "creativeTab": "redstone",
  "seasonSensor": {
    "dimension": "minecraft:overworld",
    "output": { "spring": 3, "summer": 6, "autumn": 9, "winter": 12 }
  },
  "variants": { "season_sensor": { "hardness": 1.0, "resistance": 5 } }
}
```

E o blockstate dele, `assets/mypack/blockstates/season_sensor.json`, com uma entrada para cada potência de 0 a 15:

```json
{
  "variants": {
    "power=0": { "model": "mypack:block/season_sensor_0" },
    "power=1": { "model": "mypack:block/season_sensor_1" },
    "power=15": { "model": "mypack:block/season_sensor_15" }
  }
}
```

| Chave                    | Obrigatório   | Valor                                           | Predefinição            | O que faz                                                                                                                                                    |
| ------------------------ | ------------- | ----------------------------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `seasonSensor`           | com esse tipo | objeto                                          | nenhum                  | Um bloco que emite sinal de redstone conforme a estação                                                                                                      |
| `seasonSensor.dimension` | não           | id da dimensão                                  | a do próprio bloco      | De que dimensão lê as estações                                                                                                                               |
| `seasonSensor.output`    | não           | objeto, nome da estação para potência de 1 a 15 | uniforme pelas estações | A potência de cada estação. Uma estação omitida recebe `(índice + 1) * 15 / quantidade`, arredondado por defeito, por isso quatro estações dão 3, 7, 11 e 15 |
| `seasonSensor.others`    | não           | int, de 0 a 15                                  | a distribuição uniforme | A potência de cada estação que `output` deixa de fora. `0` não dá nenhuma                                                                                    |

A potência é o estado de bloco `power`, por isso o blockstate precisa de uma variante para cada um dos 16 valores. Uma dimensão sem estações deixa-o em 0. Uma estação em `output` tem o nome do primeiro ambiente da sua entrada em `order`.

### Planetas do Ad Astra

*dimensões*

`<namespace>/dimensions/*.json`

Um bloco `adastra` num ficheiro de dimensão faz dessa dimensão um planeta ou lua no ecrã de planetas do Ad Astra, para que um foguete possa lá voar. Isto requer o Ad Astra instalado e não faz nada sem ele: o bloco é ignorado e o registo avisa. Só uma dimensão que o próprio pacote cria recebe o bloco, não uma já existente como `minecraft:overworld`. Tudo o que está fora do bloco, o céu, a física, o tempo e o clima, continua a ser da própria dimensão e funciona igual com ou sem o Ad Astra. `RDPLExampleAdAstra.zip` (namespace `rdplplanets`) traz um pacote a funcionar.

```json
{
  "physics": { "gravity": 0.4 },
  "adastra": {
    "kind": "planet",
    "parent": "mypack:ember",
    "tier": 2,
    "minTier": 2,
    "reachable": true,
    "launchFrom": ["minecraft:overworld"],
    "atmosphere": {
      "breathable": false,
      "temperature": 0.6,
      "corrosive": true
    },
    "solarEnergy": 1.6,
    "exitHeight": 800,
    "landingHeight": 900,
    "fuelMultiplier": 0.9,
    "name": "cinder",
    "distance": 0.75,
    "orbitTime": 2.5
  }
}
```

| Chave            | Obrigatório  | Valor                       | Predefinição          | O que faz                                                                                                                                                                                                                                                            |
| ---------------- | ------------ | --------------------------- | --------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`           | não          | `planet`, `moon`, `station` | `planet`              | O que a dimensão é. Uma [estação](#estações-espaciais-do-ad-astra) tem a sua própria secção. `asteroids` é ignorado, já que o Ad Astra não tem dimensão de asteroides                                                                                                |
| `parent`         | para uma lua | nome                        | `sol` para um planeta | O sistema estelar de um planeta: `sol` para o Sistema Solar do próprio Ad Astra, ou um [sistema estelar do pacote](#sistemas-estelares-do-ad-astra) pelo id (`mypack:ember`) ou pelo caminho no namespace da dimensão. O planeta de uma lua, pelo id ou pelo caminho |
| `tier`           | não          | int                         | `1`                   | O nível de foguete que o planeta exige                                                                                                                                                                                                                               |
| `minTier`        | não          | int                         | `tier`                | O nível de foguete mais baixo que pode aterrar. Quando os dois são dados, este decide                                                                                                                                                                                |
| `reachable`      | não          | booleano                    | `true`                | `true`: o planeta é escrito e aparece no ecrã de planetas, e os foguetes podem lá ir. `false`: nenhum planeta é escrito, por isso não aparece no ecrã de planetas e nenhum foguete lá vai. Continua a ocupar o seu lugar no mapa                                     |
| `launchFrom`     | não          | lista de ids de dimensão    | nenhum                | Mais dimensões de onde um foguete pode descolar para chegar a este planeta. Uma entrada que não é um id é ignorada com um erro                                                                                                                                       |
| `solarEnergy`    | não          | float, 0 ou mais            | `1.0`                 | Saída dos painéis solares. `1.0` é a do Overworld                                                                                                                                                                                                                    |
| `exitHeight`     | não          | int, acima de 0             | veja abaixo           | A altura a que um foguete que sai desta dimensão a deixa                                                                                                                                                                                                             |
| `landingHeight`  | não          | int, acima de 0             | veja abaixo           | A altura a que o jogador chega                                                                                                                                                                                                                                       |
| `fuelMultiplier` | não          | float, 0 ou mais            | `1.0`                 | Combustível que um foguete gasta a descolar daqui                                                                                                                                                                                                                    |

O bloco também aceita as [chaves de mapa](#chaves-de-mapa-ad-astra), que colocam o corpo no mapa do sistema estelar.

| Chave de `atmosphere` | Obrigatório | Valor         | Predefinição | O que faz                                                                                                                                                                                                                                       |
| --------------------- | ----------- | ------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breathable`          | não         | booleano      | `false`      | Se os jogadores respiram sem fato: `true` respiram, `false` precisam de fato                                                                                                                                                                    |
| `temperature`         | não         | float, -1 a 1 | `0`          | `0` são 22 graus Celsius, `1` são 71 e `-1` são -51, com os valores entre eles espalhados igualmente para cada lado. Fora desse intervalo, fica no limite                                                                                       |
| `corrosive`           | não         | booleano      | `false`      | `true`: cai chuva ácida. Os biomas da dimensão entram na tag `ad_astra:has_acid_rain` do Ad Astra, por isso `biomes.source` tem de ser `single` ou `list`; com qualquer outra origem nada entra e o registo avisa. `false`: não cai chuva ácida |

A gravidade é o `physics.gravity` da própria dimensão vezes 9.807, e o Ad Astra aplica-a. Cada planeta ou lua também ganha uma dimensão de órbita vazia, `<namespace>:<path>_orbit`, que um foguete alcança subindo: sem oxigénio, sem gravidade, -270 graus e potência solar de 32. Um corpo que não pode ser escrito, porque a sua dimensão não é uma que o pacote gera ou porque a sua órbita não pode ser feita, não ganha planeta, e o registo diz porquê.

**Alturas.** O Ad Astra usa uma altura fixa, 600 (a sua definição `atmosphereLeave`), para sair de um planeta, aterrar, chegar da órbita e cair para fora da órbita. Um `exitHeight` ou `landingHeight` omitido é o maior entre 600 e o topo do mundo da dimensão mais 280, o que mantém o foguete de uma dimensão alta acima do limite de construção. Um valor de 0 ou menos é registado e usa-se a predefinição. O ocultar é só visual: com um `exitHeight` acima de 600, o foguete e quem vai nele não são desenhados entre 600 e a altura de saída, e com um valor abaixo de 600 nunca ficam ocultos.

**Nomes.** O Ad Astra mostra um planeta pela chave de idioma `planet.<namespace>.<path>`, e a sua órbita por `planet.<namespace>.<path>_orbit`. Um sistema estelar usa `solar_system.<namespace>.<path>`. Põe-as no ficheiro de idioma do pacote.

### Sistemas estelares do Ad Astra

*dimensões*

`<namespace>/celestial/*.json`

Um ficheiro aqui é um sistema estelar, ou um planeta, lua ou cinturão de asteroides que fica no mapa de um sistema estelar do pacote sem sítio onde aterrar. Isto requer o Ad Astra instalado e não faz nada sem ele: os ficheiros são ignorados. Um corpo onde se pode aterrar é uma dimensão com um [bloco `adastra`](#planetas-do-ad-astra), que se coloca sozinho com as mesmas chaves de mapa. As adições ao mapa só são desenhadas em sistemas estelares do pacote. À volta de `sol`, o Ad Astra desenha o seu próprio Sistema Solar a partir dos dados dos planetas, por isso um corpo só de mapa ali não é desenhado.

```json
{
  "kind": "system",
  "name": "ember",
  "requires": ["mypack"],
  "star": {
    "icon": "ad_astra:textures/environment/sun.png",
    "relativeSize": 1.2
  }
}
```

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "mypack:ember",
  "icon": "ad_astra:textures/environment/mars.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "orbitTime": 2.5,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5
}
```

```json
{
  "kind": "moon",
  "name": "clinker",
  "parent": "ash"
}
```

```json
{
  "kind": "planet",
  "name": "slag",
  "parent": "mypack:ember",
  "distance": 2.0,
  "beltWidth": 0.15,
  "ringColor": "8A8A8A"
}
```

| Chave      | Obrigatório | Valor                                       | Predefinição | O que faz                                                                                                                                   |
| ---------- | ----------- | ------------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`     | sim         | `system`, `planet`, `moon`                  |              | O que o ficheiro cria. `subsystem` e `override` são ignorados com uma nota no registo, e qualquer outro valor fica fora do mapa             |
| `star`     | não         | objeto                                      |              | A estrela de um sistema, desenhada no centro. Aceita `icon`, predefinição a imagem do sol do Ad Astra, e `relativeSize`, predefinição `1.0` |
| `requires` | não         | lista de ids de mod ou namespaces de pacote | nenhum       | O ficheiro é ignorado a menos que todos estejam presentes                                                                                   |

Um `system` também aceita `name` e `ringColor`. Um planeta ou lua aceita as chaves de mapa abaixo. Um corpo cujo sistema estelar nenhum ficheiro de `celestial/` define fica fora do mapa, e o registo diz isso. Chaves escritas para a 1.12.2 que esta versão não lê (`galaxy`, `galaxyImage`, `mapPosition`, `subsystem`, `scaledDistance`, `galaxyspace`, `extraplanets`) são ignoradas com uma nota no registo.

### Chaves de mapa (Ad Astra)

*dimensões*

Todo o corpo, seja um ficheiro de `celestial/` ou o bloco `adastra` de uma dimensão, se coloca no mapa com estas chaves.

| Chave          | Obrigatório  | Valor              | Predefinição                                              | O que faz                                                                                                                                                                                                         |
| -------------- | ------------ | ------------------ | --------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | não          | texto              | o nome do ficheiro ou da dimensão                         | Pelo que um `parent` pode nomear o corpo, além do id e do caminho. Um nome vazio tira o corpo do mapa                                                                                                             |
| `parent`       | para uma lua | nome               | `sol` para um planeta                                     | O sistema estelar que um planeta circunda, ou o planeta que uma lua circunda, pelo id, pelo caminho ou pelo `name`. Uma lua sem pai fica fora do mapa                                                             |
| `icon`         | não          | caminho de textura | a imagem de Marte do Ad Astra, a imagem de lua de uma lua | A imagem no mapa                                                                                                                                                                                                  |
| `relativeSize` | não          | float              | `1.0`, uma lua `0.2667`                                   | O seu tamanho no mapa                                                                                                                                                                                             |
| `distance`     | não          | float              | `1.0`, uma lua `13`                                       | A que distância circunda                                                                                                                                                                                          |
| `orbitTime`    | não          | float              | `1.0`, uma lua `100`                                      | Quanto dura uma órbita no mapa. `0` ou menos mantém-no parado                                                                                                                                                     |
| `phaseShift`   | não          | float, radianos    | `0`                                                       | Onde na sua órbita começa                                                                                                                                                                                         |
| `ring`         | não          | caminho de textura | nenhum                                                    | Uma imagem só de um anel, vista inclinada e mais larga que alta, desenhada à volta do corpo no mapa, atrás e à frente dele                                                                                        |
| `ringSize`     | não          | float, 0.1 ou mais | `2.5`                                                     | A largura do anel como múltiplo da largura do corpo no mapa                                                                                                                                                       |
| `ringFront`    | não          | texto              | `bottom`                                                  | Que metade da imagem de `ring` passa à frente do corpo: `bottom`, `top`, `left` ou `right`. Qualquer outro valor é registado e usa-se `bottom`                                                                    |
| `ringColor`    | não          | cor hexadecimal    | `19E599`                                                  | A linha da órbita                                                                                                                                                                                                 |
| `beltWidth`    | não          | float, 0 ou mais   | `0`                                                       | Acima de `0` o corpo é um cinturão de asteroides: uma faixa dessa largura, nas unidades de `distance`, centrada na sua órbita e com a borda e o interior em `ringColor`, sem corpo desenhado e nada a circundá-la |

**Cinturões de asteroides.** O Ad Astra não tem dimensão de asteroides, por isso um cinturão é desenhado só no mapa. Dá a um ficheiro de `celestial/` um `beltWidth`, como no último exemplo acima. Uma dimensão cujo bloco `adastra` diz `"kind": "asteroids"` é ignorada como planeta, e a própria dimensão continua a carregar como uma dimensão normal.

### Estações espaciais do Ad Astra

*dimensões*

`<namespace>/dimensions/*.json`

Um ficheiro de dimensão cujo bloco `adastra` tem `kind: "station"` permite aos jogadores construir uma estação espacial em órbita de um planeta ou lua do pacote, através do botão "+" no ecrã de planetas do Ad Astra. Isto requer o Ad Astra instalado e não faz nada sem ele: o bloco é ignorado e o registo avisa.

```json
{
  "adastra": {
    "kind": "station",
    "parent": "cinder",
    "tier": 2,
    "recipe": {
      "minecraft:iron_block": 8,
      "#forge:ingots/tin": 24
    },
    "structure": "ad_astra:space_station"
  }
}
```

| Chave       | Obrigatório | Valor                              | Predefinição                                   | O que faz                                                                                                          |
| ----------- | ----------- | ---------------------------------- | ---------------------------------------------- | ------------------------------------------------------------------------------------------------------------------ |
| `kind`      | sim         | `station`                          |                                                | Torna o ficheiro uma estação                                                                                       |
| `parent`    | sim         | nome                               |                                                | O planeta ou lua que ela orbita: um alcançável que uma dimensão do pacote cria, pelo id ou pelo caminho            |
| `tier`      | não         | int                                | o nível do planeta pai                         | O nível de foguete que alcança a estação                                                                           |
| `minTier`   | não         | int                                | `tier`                                         | O mesmo, e decide quando os dois são dados                                                                         |
| `recipe`    | não         | objeto de ingrediente e quantidade | a receita de estação `earth_orbit` do Ad Astra | O que custa construir a estação. Um ingrediente é `namespace:item` ou `#namespace:tag`, uma quantidade é 1 ou mais |
| `structure` | não         | id de estrutura                    | `ad_astra:space_station`                       | A estrutura construída em órbita                                                                                   |

O mundo da estação é sempre um mundo de órbita vazio do RDPL, com uma faixa de construção de -64 a 320, por isso `terrain` e `biomes` são ignorados com um erro no registo. A estação é uma órbita como a de um planeta: sem oxigénio, sem gravidade, -270 graus e potência solar de 32. A chave da dimensão é a da estação, e o nome vem de `planet.<namespace>.<path>`.

**O que uma estação não faz.**

- Uma estação não aparece no mapa do Ad Astra. O Ad Astra a lista na página do planeta.
- Um id de item numa `recipe` só é verificado quanto à forma. Se um item for desconhecido, o Ad Astra recusa a receita inteira ao recarregar.
- Um ingrediente com metadados (`namespace:item:meta`) ou um nome simples de ore dictionary é recusado, uma chave de cada vez, e o registo diz isso.
- `showName` e `checklist` não têm efeito.
- Uma estação recusada, com um `parent` mau ou uma segunda num planeta que já tem estação, continua a carregar como uma dimensão vazia normal, sem entrada de planeta.

**Céu.** Deixada como está, uma estação recebe este céu do Ad Astra:

| Parte           | Predefinição                                                                            |
| --------------- | --------------------------------------------------------------------------------------- |
| Sol             | O sol do Ad Astra, tamanho 9, atravessando o céu com a hora do dia                      |
| Corpo pai       | O `icon` do mapa do pai, ou a imagem de lua do Ad Astra sem um, tamanho 80, fixo no céu |
| Estrelas        | 13000, com brilho 0.6                                                                   |
| Nuvens          | Desenhadas                                                                              |
| Nevoeiro, clima | Nenhum                                                                                  |

Quando a dimensão define qualquer chave de aspeto do céu, o céu do RDPL é desenhado em vez deste, e o pacote desenha o próprio corpo pai através de `sky.bodies`.

## Portais e passagens

*o mundo*

`<namespace>/blocks/*.json`

Um portal é uma definição de bloco normal, pelo que se aplica a mesma regra de caminho e cada variante é um bloco de portal.

Um bloco `portal` traz uma secção `portal`:

```json
{
  "type": "portal",
  "material": "portal",
  "portal": {
    "dimension": "mypack:ruby_world",
    "returnDimension": "minecraft:overworld",
    "gate": "mypack:ruby_gate",
    "cooldown": 60,
    "platform": true,
    "platformBlock": "mypack:ruby_block",
    "sound": "block.portal.travel",
    "owned": true,
    "walkIn": false
  },
  "variants": { "ruby_portal": { "hardness": -1, "light": 11 } }
}
```

| Chave             | Obrigatório | Valor                                               | Predefinição          | O que faz                                                                                                                                                                                                                                                                                                              |
| ----------------- | ----------- | --------------------------------------------------- | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | sim         | id de dimensão                                      |                       | Para onde te envia                                                                                                                                                                                                                                                                                                     |
| `returnDimension` | não         | id de dimensão                                      | `minecraft:overworld` | Para onde te envia de volta, ou a alternativa quando `returnTo` é `origin` e a origem é desconhecida ou já não existe                                                                                                                                                                                                  |
| `returnTo`        | não         | `fixed` ou `origin`                                 | `fixed`               | `fixed` envia-te sempre de volta para `returnDimension`. `origin` envia-te de volta à dimensão de onde vieste, incluindo Nether e End                                                                                                                                                                                  |
| `landing`         | não         | `surface` ou `same`                                 | `surface`             | `surface` chega ao bloco sólido mais alto. `same` chega à mesma altura de onde saíste, escalada como as dimensões escalam distâncias, numa sala escavada à volta do portal com um piso por baixo                                                                                                                       |
| `sameHeight`      | não         | `absolute` ou `window`                              | `absolute`            | Com `landing` `same`: `absolute` mantém a altura de onde saíste, limitada entre o piso e o teto do mundo de chegada. `window` soma também o desvio de terreno do mundo de chegada, para um mundo Rubic cuja terra fica mais alta ou mais baixa que o mundo que deixaste                                                |
| `avoidStructures` | não         | true ou false                                       | `false`               | `true`: a chegada afasta-se de uma estrutura que reaparece e do sítio de uma masmorra. `false`: pode cair dentro de uma. Em qualquer dos casos, uma chegada nunca sobrescreve um baú, um spawner ou um bloco inquebrável, e afasta-se quando a moldura o faria                                                         |
| `torches`         | não         | booleano                                            | `false`               | `true`: com `landing` `same` e `platform` em `true`, duas tochas na sala. `false`: não são colocadas tochas                                                                                                                                                                                                            |
| `useRange`        | não         | número inteiro, blocos                              | `0`                   | Se acima de 0, o jogador tem de estar à altura do portal e a não mais deste número de blocos dele para o usar. `0` desliga a regra                                                                                                                                                                                     |
| `mounted`         | não         | booleano                                            | `true`                | Se um jogador montado em algo pode usá-lo: `true` pode, `false` não pode                                                                                                                                                                                                                                               |
| `entities`        | não         | `players`, `all` ou uma lista de nomes de entidades | `players`             | O que pode entrar. `players`: só jogadores. `all`: qualquer entidade. Uma lista como `["minecraft:pig"]`: jogadores e essas entidades. As entidades que não são jogadores ignoram `allow`, `gate` e a mensagem de montar, e esperam `cooldown` antes de passar outra vez                                               |
| `gate`            | não         | nome de passagem                                    | nenhum                | Uma passagem que tem de estar aberta para passar                                                                                                                                                                                                                                                                       |
| `cooldown`        | não         | número inteiro, ticks                               | `60`                  | Antes de o mesmo jogador o poder usar de novo                                                                                                                                                                                                                                                                          |
| `platform`        | não         | booleano                                            | `true`                | `true`: constrói uma plataforma de aterragem à chegada. Com `landing` `same`, é o piso da sala de aterragem. `false`: não se constrói plataforma à chegada                                                                                                                                                             |
| `platformBlock`   | não         | nome de bloco                                       | pedra                 | De que é feita essa plataforma                                                                                                                                                                                                                                                                                         |
| `sound`           | não         | nome de som                                         | nenhum                | Tocado ao passar. Ver [nomes de sons](11-reference.md#listas-de-valores)                                                                                                                                                                                                                                               |
| `owned`           | não         | booleano                                            | `true`                | `true`: só quem o acendeu ou construiu o pode partir, e é imune a explosões. `false`: qualquer pessoa o pode partir, e não é imune a explosões                                                                                                                                                                         |
| `walkIn`          | não         | booleano                                            | `false`               | `true`: andar para dentro do bloco viaja, como num portal do Nether. `false`: usa-se à mão                                                                                                                                                                                                                             |
| `allow`           | não         | `owner`, `team` ou `everyone`                       | `everyone`            | Quem pode usá-lo. `owner`: só o jogador que o acendeu ou construiu. `team`: o dono e os jogadores da equipa de marcador do dono. `everyone`: qualquer jogador. Um portal sem dono registado, como um aceso por um fluido, deixa entrar toda a gente. Um jogador recusado recebe "Este portal pertence a outro jogador" |

### Molduras de portais

*portais e passagens*

`<namespace>/portalframes/*.json`

O caminho do ficheiro é o nome de registo da moldura, que uma dimensão depois indica em `frames`.

Uma moldura é o desenho do que o jogador tem de construir, e nada mais: diz que blocos formam a borda e onde fica o vão, e nada diz sobre o destino do portal. É propositado, porque uma dimensão reivindica uma moldura em vez de ser dona dela, e duas dimensões podem reivindicar a mesma.

```json
{
  "name": "Standing Gate",
  "axis": "vertical",
  "legend": { "q": "minecraft:quartz_block", "r": "mypack:ruby_block" },
  "rows": [
    "rqqqqr",
    "q....q",
    "*",
    "rqqqqr"
  ],
  "maxWidth": 6,
  "maxHeight": 9
}
```

| Chave       | Obrigatório | Valor                               | Predefinição       | O que faz                                                                                                         |
| ----------- | ----------- | ----------------------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------- |
| `name`      | não         | texto                               | o nome do ficheiro | O nome usado no registo                                                                                           |
| `axis`      | não         | `vertical`, `horizontal` ou `both`  | `vertical`         | Se fica de pé como um portal do Nether, deitada como um portal do End, ou se pode ser de qualquer uma das formas  |
| `legend`    | sim         | objeto de um carácter para um bloco | nenhum             | Os blocos que as linhas podem usar. Um nome de bloco com estados é lido da mesma forma que em qualquer outro lado |
| `rows`      | sim         | lista de textos                     | nenhum             | O desenho, com a linha de cima primeiro                                                                           |
| `maxWidth`  | não         | número inteiro                      | `21`               | O vão mais largo até onde um `*` se pode esticar                                                                  |
| `maxHeight` | não         | número inteiro                      | `21`               | O vão mais alto até onde um `*` se pode esticar                                                                   |

Três caracteres não são blocos. `.` é o vão onde o portal fica, e uma moldura sem ele é recusada. Um espaço é uma célula que não interessa à moldura, pelo que um contorno em forma de L se desenha deixando os cantos em branco. `*` repete: uma linha composta apenas por `*` repete a linha de cima tantas vezes quantas o jogador construir, e um `*` dentro de uma linha repete da mesma forma o carácter anterior. Pode repetir zero vezes, pelo que o desenho lido com todos os `*` riscados é o mais pequeno que acende, e os máximos acima são o maior. Um desenho sem nenhum `*` é exato, e o jogador tem de construir isso e nada mais.

Uma moldura vertical é encontrada em qualquer um dos eixos horizontais e de qualquer lado, pelo que não importa para onde o construtor estava virado. Uma horizontal é encontrada nas quatro rotações.

**O tamanho máximo é decisão do pacote.** `maxWidth` e `maxHeight` são o maior vão até onde um `*` se esticará, e qualquer coisa menor, até ao mínimo, é aceite, pelo que um pacote decide se a sua passagem chega no máximo aos 21 do vanilla ou apenas a 4. O mínimo é um jogador: uma moldura de pé é recusada, a menos que o seu vão possa ter pelo menos 1 de largura e 2 de altura, uma deitada pelo menos 1 por 1, e um desenho que nunca chega a isso é recusado ao carregar, com uma linha no registo, em vez de ficar uma moldura por onde ninguém consegue passar.

**Uma moldura custa mais a procurar quanto mais se puder esticar.** Um `*` de linha e um `*` de coluna em conjunto significam que se tentam todas as combinações até aos dois máximos, pelo que uma moldura que se estica nos dois sentidos até 21 dá 441 desenhos. A procura desiste em vez de bloquear, e di-lo no registo, o que é o sinal para baixar um máximo ou abdicar de uma das extensões.

**Nada impede que uma moldura seja de obsidiana acesa com um isqueiro, mas ela tem precedência.** Uma moldura é procurada antes de o item fazer o seu próprio trabalho, pelo que essa moldura abre a dimensão do pacote onde estaria um portal do Nether. Escolhe outro bloco ou outro acendedor para deixar o portal do vanilla em paz.

### Abrir uma dimensão com uma moldura

*portais e passagens*

`<namespace>/dimensions/*.json`

Uma dimensão abre-se através de uma moldura ao trazer uma secção `portal`. A moldura e aquilo que a acende, em conjunto, escolhem a dimensão, pelo que o mesmo formato de moldura pode levar a vários lugares consoante aquilo com que foi acesa.

```json
{
  "portal": {
    "frames": ["mypack:standing_gate"],
    "ignitedBy": "minecraft:flint_and_steel",
    "color": "#C77DFF",
    "return": "built",
    "gate": "mypack:ruby_gate",
    "cooldown": 60,
    "platform": true,
    "landing": "same",
    "torches": true,
    "returnTo": "origin",
    "sound": "block.portal.travel"
  }
}
```

| Chave             | Obrigatório | Valor                                               | Predefinição                | O que faz                                                                                                                                                                                                                                                               |
| ----------------- | ----------- | --------------------------------------------------- | --------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `frames`          | sim         | lista de nomes de moldura                           | nenhum                      | As molduras que abrem esta dimensão                                                                                                                                                                                                                                     |
| `ignitedBy`       | não         | nome de item                                        | `minecraft:flint_and_steel` | O que o jogador segura para acender uma                                                                                                                                                                                                                                 |
| `ignitedByFluid`  | não         | nome de bloco de fluido                             | nenhum                      | Um bloco de fluido que assenta ou corre para dentro da abertura da moldura acende o portal. Com `ignitedBy` também definido, qualquer um dos dois acende-o. Sem `ignitedBy`, só o fluido o faz                                                                          |
| `lightGate`       | não         | nome de passagem                                    | nenhum                      | Uma passagem que tem de estar aberta para o jogador que acende a moldura, ou a moldura não acende. Uma dimensão com `lightGate` não pode ser acesa por `ignitedByFluid`, já que um fluido não tem jogador a verificar                                                   |
| `color`           | não         | cor hex                                             | branco                      | A cor com que o portal é desenhado                                                                                                                                                                                                                                      |
| `return`          | não         | `built`, `player` ou `none`                         | `built`                     | Se é fornecido um caminho de volta, construído pelo jogador, ou nenhum                                                                                                                                                                                                  |
| `returnDimension` | não         | id de dimensão                                      | `minecraft:overworld`       | Para onde te envia de volta, ou a alternativa quando `returnTo` é `origin` e a origem é desconhecida ou já não existe                                                                                                                                                   |
| `gate`            | não         | nome de passagem                                    | nenhum                      | Uma passagem que tem de estar aberta para passar                                                                                                                                                                                                                        |
| `cooldown`        | não         | número inteiro, ticks                               | `60`                        | Tempo até o mesmo jogador poder passar de novo                                                                                                                                                                                                                          |
| `returnTo`        | não         | `fixed` ou `origin`                                 | `fixed`                     | `fixed` envia-te sempre de volta para `returnDimension`. `origin` envia-te de volta para onde estavas, incluindo Nether e End                                                                                                                                           |
| `landing`         | não         | `surface` ou `same`                                 | `surface`                   | `surface` chega ao bloco sólido mais alto. `same` chega à altura de onde saíste, escalada como as dimensões escalam a distância, numa sala recortada em volta do portal com piso por baixo                                                                              |
| `sameHeight`      | não         | `absolute` ou `window`                              | `absolute`                  | Com `landing` `same`: `absolute` mantém a altura de onde saíste, limitada entre o piso e o teto do mundo de chegada. `window` soma também o desvio de terreno do mundo de chegada, para um mundo Rubic cuja terra fica mais alta ou mais baixa que o mundo que deixaste |
| `avoidStructures` | não         | true ou false                                       | `false`                     | `true`: a chegada afasta-se de uma estrutura que reaparece e do sítio de uma masmorra. `false`: pode cair dentro de uma. Em qualquer dos casos, uma chegada nunca sobrescreve um baú, um spawner ou um bloco inquebrável, e afasta-se quando a moldura o faria          |
| `torches`         | não         | booleano                                            | `false`                     | `true`: com `landing` `same` e `platform` em `true`, duas tochas na sala. `false`: não são colocadas tochas                                                                                                                                                             |
| `useRange`        | não         | número inteiro, blocos                              | `0`                         | Se acima de 0, o jogador tem de estar perto da altura do portal para o usar                                                                                                                                                                                             |
| `mounted`         | não         | booleano                                            | `true`                      | Se um jogador montado em algo pode usá-lo: `true` pode, `false` não pode                                                                                                                                                                                                |
| `entities`        | não         | `players`, `all` ou uma lista de nomes de entidades | `players`                   | O que pode entrar. `players`: só jogadores. `all`: qualquer entidade. Uma lista como `["minecraft:pig"]`: jogadores e essas entidades. As entidades que não são jogadores ignoram `allow` e `gate`                                                                      |
| `platform`        | não         | booleano                                            | `true`                      | `true`: constrói uma plataforma de aterragem à chegada. `false`: não se constrói plataforma à chegada                                                                                                                                                                   |
| `platformBlock`   | não         | nome de bloco                                       | pedra                       | De que é feita essa plataforma                                                                                                                                                                                                                                          |
| `sound`           | não         | nome de som                                         | nenhum                      | Tocado ao passar. Ver [nomes de sons](11-reference.md#listas-de-valores)                                                                                                                                                                                                |
| `owned`           | não         | booleano                                            | `false`                     | `true`: só quem o acendeu pode partir, e é imune a explosões. `false`: qualquer pessoa o pode partir                                                                                                                                                                    |
| `allow`           | não         | `owner`, `team` ou `everyone`                       | `everyone`                  | Quem pode usá-lo. `owner`: só o jogador que o acendeu. `team`: o dono e os jogadores da equipa de marcador do dono. `everyone`: qualquer jogador. Um portal sem dono registado deixa entrar toda a gente                                                                |

O bloco que está no vão não é escrito pelo pacote. Uma dimensão com uma secção `portal` recebe um próprio, desenhado com a textura de portal do próprio jogo sob `color`, em que se entra a andar em vez de se usar à mão, e inquebrável. A cor multiplica a textura, como faz um `tintindex`, pelo que `#C77DFF` mantém o violeta do Nether e `#4CFFB0` o torna venenoso. Para um portal que não tem de todo a textura vanilla, escreve um bloco `portal` normal teu com a sua própria textura, desenhada como [mapa de píxeis](03-blocks-and-items-1.md#texturas-escritas-como-mapas-de-píxeis) se quiseres, onde `tint` pode variar entre duas cores.

`return` decide o que acontece do outro lado. `built` ergue a mesma moldura, ao tamanho que o jogador construiu, e acende-a, que é como o vanilla se comporta. `player` não constrói nada, mas deixa que a mesma moldura seja acesa lá, pelo que o caminho para casa tem de ser encontrado e feito. `none` recusa acender a moldura nessa dimensão, e a viagem é só de ida.

**Uma moldura, várias dimensões.** O par formado por uma moldura e pelo item que a acende é o que escolhe a dimensão, pelo que o mesmo `standing_gate` aceso com um isqueiro e aceso com um acendedor próprio do pacote abre dois lugares diferentes, cada um com a sua cor. Duas dimensões reivindicarem a mesma moldura *e* o mesmo item é um erro do pacote: a segunda é recusada e isso é dito no registo, em vez de uma delas vencer em silêncio.

Partir qualquer bloco da moldura apaga o portal, como no vanilla.

### Passagens

*portais e passagens*

`<namespace>/gates/*.json`

O caminho do ficheiro é o nome de registo da passagem, que um portal depois indica em `gate`. Uma passagem sem `dimension` também pode ocultar um corpo celeste.

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa.

```json
{
  "dimension": "mypack:ruby_world",
  "name": "The Ruby Gate",
  "scope": "player",
  "teamless": "player",
  "open": false,
  "unlock": {
    "hold": "mypack:ruby_key",
    "consume": "mypack:ruby",
    "consumeCount": 4,
    "craft": "mypack:ruby_pickaxe",
    "advancement": "mypack:story/ruby",
    "killed": "minecraft:wither",
    "killedCount": 2,
    "killedDrops": "mypack:ruby_key",
    "killedTally": "player",
    "team": "red",
    "objective": "quests",
    "scoreAtLeast": 5,
    "teamAndScore": "alone",
    "data": { "name": "quest.stage", "atLeast": 2 }
  },
  "unlockedMessage": "%dim% is now open",
  "blockedMessage": "You need %item% to enter %dim%",
  "safeReturn": true,
  "stayMinutes": 20,
  "stayReset": "day",
  "stayMessage": "%dim%: %time% left",
  "stayWarn": [60, 30, 10, 5],
  "onExpire": { "exit": true, "function": "mypack:time_up", "message": "Your time in %dim% is up" },
  "dropOnLeave": { "keep": ["mypack:ruby_key"], "enderChest": true, "message": "Loot from %dim% stays behind" },
  "portalBlocks": ["mypack:ruby_portal"],
  "requires": ["mypack"]
}
```

| Chave             | Obrigatório | Valor                                         | Predefinição                     | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ----------------- | ----------- | --------------------------------------------- | -------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | não         | id de dimensão                                | nenhum                           | A dimensão que guarda. Uma passagem sem ela não guarda nenhuma dimensão e apenas tranca as [rotas](03-blocks-and-items-1.md#rotas) que a citam                                                                                                                                                                                                                                                                                                                         |
| `name`            | não         | texto                                         | o nome do ficheiro               | Mostrado ao jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `scope`           | não         | `player`, `global`, `team`                    | `player`                         | Um jogador de cada vez, o mundo inteiro de uma vez, ou toda a equipa de quem o abriu (uma equipa é um lado da pasta `<namespace>/teams` do pacote; os jogadores entram nele se constarem do seu `players`, com `/rdplserver team join <nome>` a menos que o lado defina `joinable` como false, com `/rdplserver team join` sozinho no menor lado com `balance`, ou pelo sorteio de `picks`, ver [Equipas](08-game-modes.md#quem-entra))                                |
| `teamless`        | não         | `player`, `refuse`                            | `player`                         | Com o âmbito `team`, o que recebe um jogador sem equipa: um desbloqueio só seu ou a recusa                                                                                                                                                                                                                                                                                                                                                                             |
| `open`            | não         | booleano                                      | `false`                          | `true`: começa aberta. `false`: começa fechada                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `unlock`          | não         | objeto                                        |                                  | O que a abre. Ver abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `unlockedMessage` | não         | texto                                         | `%dim% is now open`              | Mostrada quando abre                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `blockedMessage`  | não         | texto                                         | `You need %item% to enter %dim%` | Mostrada quando recusa                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `safeReturn`      | não         | booleano                                      | `false`                          | `true`: um jogador mandado de volta é pousado num lugar seguro no mundo que tentou deixar: junto da sua cama ou da âncora de renascimento carregada que lá exista, se ainda estiver de pé, senão no spawn desse mundo. `false`: um jogador mandado de volta não é pousado num lugar seguro                                                                                                                                                                             |
| `requires`        | não         | lista de ids de mods ou namespaces de pacotes | nenhum                           | A passagem é ignorada a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                                                                              |
| `portalBlocks`    | não         | lista de nomes de blocos                      | todos os portais                 | Limita a passagem a estes blocos de portal, para que uma dimensão possa ter uma porta guardada e uma aberta                                                                                                                                                                                                                                                                                                                                                            |
| `environments`    | não         | lista de nomes de ambientes                   | nenhum                           | A passagem recusa a menos que um destes [ambientes](#ambientes) esteja ativo onde o jogador está, lido de cada vez que a passagem é verificada. Vazio ou ausente: sem verificação. Lido na dimensão em que o jogador está                                                                                                                                                                                                                                              |
| `stayMinutes`     | não         | número inteiro                                | nenhum                           | Um orçamento de tempo em minutos para a `dimension` da passagem. O tempo conta para baixo enquanto o jogador está nessa dimensão, um segundo de cada vez, e fica guardado com o jogador entre saídas e reinícios. Quando se esgota, o jogador é mandado para fora e uma nova viagem para a dimensão é recusada até o orçamento voltar (ver `stayReset`). Precisa de `dimension`; sem ela, ou com um valor de 0 ou menos, o log diz isso e a passagem não tem orçamento |
| `stayReset`       | não         | `never`, `day`, `visit`                       | `never`                          | Quando o tempo usado é devolvido. `never`: não é. `day`: no início de cada novo dia do overworld. `visit`: cada vez que o jogador esteve fora da dimensão, por isso cada visita começa com o orçamento completo. Qualquer outra palavra é registada no log e usa-se `never`                                                                                                                                                                                            |
| `stayMessage`     | não         | texto                                         | `%dim%: %time% left`             | Mostrada na barra de ação à medida que o orçamento baixa. `%dim%` é o `name` da passagem e `%time%` o tempo que resta em minutos e segundos, como `0:30`                                                                                                                                                                                                                                                                                                               |
| `stayWarn`        | não         | lista de inteiros                             | `[60, 30, 10, 5, 4, 3, 2, 1]`    | Os segundos que restam em que `stayMessage` é mostrada. Uma lista vazia nunca a mostra. Uma entrada que não é número é ignorada                                                                                                                                                                                                                                                                                                                                        |
| `onExpire`        | não         | objeto                                        | nenhum                           | O que acontece quando o orçamento se esgota. Ver abaixo                                                                                                                                                                                                                                                                                                                                                                                                                |
| `seasonsIn`       | não         | nome de dimensão                              | a dimensão do jogador            | Só com `seasons`: a dimensão do pacote cujo relógio das estações é lido, como `mypack:ruby_realm`. Os ambientes são sempre lidos onde o jogador está                                                                                                                                                                                                                                                                                                                   |
| `dropOnLeave`     | não         | `true` ou objeto                              | nenhum                           | Marca o que um jogador apanha na dimensão e larga-o quando sai. `true` toma todas as predefinições abaixo. Precisa de `dimension`; sem ela o log diz isso e nada é marcado                                                                                                                                                                                                                                                                                             |
| `when`            | não         | objeto                                        | nenhum                           | Uma condição como no `when` de uma carta, verificada quando o jogador tenta passar. A sua chave `script` (`script` ou `scriptFile`, com `args` e `include`) recusa o jogador quando o script devolve um valor falso. Um script que falha não recusa ninguém                                                                                                                                                                                                            |

`unlock` aceita `hold` (um item que tem de estar na mão), `holdIn` (`inventory`, a predefinição, ou `contents`: com `contents` o item também conta quando está dentro de uma bolsa ou de outro item contentor que o jogador leva, e não só solto no inventário), `consume` com `consumeCount` (`1`), `craft` (um item que tem de ter sido fabricado), `smelt` (um item retirado de uma fornalha), `advancement` e `killed` (um nome de entidade; a passagem abre para quem matar uma, de modo que um chefe pode guardar a chave de um mundo) com `killedCount` (`1`) quando uma não chega, contabilizado por jogador ou para o mundo inteiro conforme o âmbito. `killedRank` (o nome de um nível de mob) conta apenas as mortes de um mob que tenha sorteado esse nível. Acrescentar `killedDrops` (um nome de item) faz com que as mortes contadas larguem esse item aos pés de quem matou em vez de abrir a passagem, e recomeça a contagem, de modo que uma chave pode ser ganha de novo e entregue a alguém que nunca lutou por ela; usa `hold` ou `consume` do mesmo item como condição para o tornar a chave. `%item%`, `%mob%` e `%dim%` são preenchidos por ti. Uma chave que um mob larga não precisa aqui de nada de especial: dá o item ao mob e usa `hold` ou `consume` como condição. `team`, e `objective` com `scoreAtLeast`, abrem a passagem a um jogador dessa equipa do marcador cuja pontuação nesse objetivo seja pelo menos esse valor, as mesmas condições que o `when` de um cartão aceita; cada uma também funciona sozinha. São verificadas quando o jogador a atravessa, e a passagem abre-se então no seu âmbito como em qualquer outro desbloqueio. Com o âmbito `team`, o desbloqueio pertence à equipa de quem a abriu: passam todos os seus membros, incluindo quem entrar mais tarde, e um jogador sem equipa desbloqueia-a só para si. `teamAndScore` define como essas duas contam: `alone` (predefinição) deixa-as abrir a passagem sozinhas, enquanto `with` as torna uma condição adicional, e a passagem só se abre quando outra chave de desbloqueio estiver cumprida e o jogador estiver também nessa equipa com essa pontuação. `killedTally` em `team` soma para `killedCount` todas as mortes causadas pela equipa de quem mata, em vez das de cada jogador em separado (`player`, predefinição); quem não tem equipa continua a contar sozinho. `teamless` em `refuse` barra numa passagem de âmbito `team` um jogador sem equipa, em vez de o deixar desbloqueá-la só para si (`player`, predefinição).

| Chave          | Tipo                      | Predefinição | O que faz                                                                                                                                |
| -------------- | ------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `hold`         | id de item                | nenhum       | Um item que o jogador tem de ter na mão                                                                                                  |
| `holdIn`       | `inventory` ou `contents` | `inventory`  | Onde `hold` procura: `inventory` só no inventário do jogador, `contents` também dentro de uma bolsa ou outro item contentor que ele leve |
| `smelt`        | id de item                | nenhum       | Um item que o jogador tem de tirar de uma fornalha                                                                                       |
| `craft`        | id de item                | nenhum       | Um item que o jogador tem de ter fabricado                                                                                               |
| `consume`      | id de item                | nenhum       | Um item retirado ao jogador para abrir a passagem                                                                                        |
| `consumeCount` | int, 1 ou mais            | `1`          | Quantos de `consume` são retirados                                                                                                       |
| `advancement`  | id de progresso           | nenhum       | Um progresso que o jogador tem de ter                                                                                                    |
| `killed`       | id de entidade            | nenhum       | Uma entidade cujas mortes abrem a passagem                                                                                               |
| `killedCount`  | int, 1 ou mais            | `1`          | Quantas mortes de `killed` são necessárias                                                                                               |
| `killedRank`   | nome de nível de mob      | nenhum       | Conta só as mortes de um mob que sorteou este nível                                                                                      |
| `killedDrops`  | id de item                | nenhum       | Faz as mortes contadas largarem este item aos pés do assassino em vez de abrir a passagem                                                |
| `team`         | nome de equipa            | nenhum       | Uma equipa do marcador em que o jogador tem de estar                                                                                     |
| `objective`    | nome de objetivo          | nenhum       | O objetivo do marcador que `scoreAtLeast` verifica                                                                                       |
| `scoreAtLeast` | int                       | nenhum       | A pontuação mínima em `objective` que o jogador pode ter                                                                                 |

`unlock` aceita também `worn`, um nome de item que o jogador tem de ter vestido: nos quatro espaços de armadura, ou num espaço do Curios quando o Curios está instalado. `worn` aceita um id de item sem metadados, e um item com dados alterados só conta quando o nome é um item simples. Enquanto o jogador o veste, o portão está aberto para ele. Por omissão, passar por um portal ou portway com o item vestido também desbloqueia o portão para sempre no seu âmbito, como qualquer outro desbloqueio. Pôr `each` em `unlock` a `true` desliga isso: o item tem de estar vestido sempre, nada é lembrado, e tirá-lo fecha o portão outra vez. `%item%` em `blockedMessage` mostra o nome do item quando `worn` é a única coisa que o portão pede. Um nome de item que não existe é registado, e o portão então não pode ser aberto vestindo-o. `each` sem `worn` é registado e não faz nada.

```json
{
  "dimension": "mypack:ruby_world",
  "unlock": { "worn": "minecraft:iron_helmet", "each": true }
}
```

`unlock` também aceita `data`, uma verificação ou uma lista delas como em [Dados sincronizados](05-creatures-and-hazards.md#dados-sincronizados). Não abre a passagem: é uma condição extra verificada cada vez que um jogador tenta passar, por isso uma passagem que está aberta, ou já desbloqueada para o jogador, continua a devolvê-lo com `blockedMessage` enquanto uma verificação falhar.

**Tempo de orçamento.** `onExpire` aceita estas chaves. As suas chaves de script funcionam como em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

```json
{
  "onExpire": {
    "exit": true,
    "function": "mypack:time_up",
    "scriptFile": "scripts/time_up.js",
    "args": { "grace": 60 },
    "include": ["scripts/lib/gates.js"]
  }
}
```

| Chave        | Obrigatória | Valor                          | Padrão                     | O que faz                                                                                                                                                                                                                                                                                                     |
| ------------ | ----------- | ------------------------------ | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `exit`       | não         | booleano                       | `true`                     | `true`: manda o jogador para a cama ou para o spawn do mundo no overworld. Sai de qualquer veículo primeiro, e os itens do baú de um veículo vão com ele. `false`: o jogador não é movido. Se a mudança falhar, o log avisa                                                                                   |
| `function`   | não         | id de função                   | nenhum                     | Executa esta função como o jogador depois da mensagem                                                                                                                                                                                                                                                         |
| `script`     | não         | JavaScript em texto            | nenhum                     | Script em linha executado como o jogador quando o orçamento se esgota, antes da mensagem e de `function`. Um script que devolve `"cancel"` deixa o jogador ficar pelo resto dessa estadia: não é enviado para fora, e nem a mensagem nem `function` correm. Um script que falha é registado e não altera nada |
| `scriptFile` | não         | ficheiro `.js` em `scripts/`   | nenhum                     | Corre como `script`, a partir de um ficheiro do pacote. Indica um de `script` e `scriptFile`, nunca os dois                                                                                                                                                                                                   |
| `args`       | não         | objeto                         | nenhum                     | Passado ao script como `args`                                                                                                                                                                                                                                                                                 |
| `include`    | não         | ficheiro ou lista de ficheiros | nenhum                     | Ficheiros `.js` em `scripts/` que correm primeiro, no mesmo âmbito que o script                                                                                                                                                                                                                               |
| `message`    | não         | texto                          | `Your time in %dim% is up` | Mostrada na barra de ação quando o orçamento acaba, e de novo cada vez que um jogador tenta entrar enquanto está esgotado. `%dim%` é o `name` da passagem. Vazia não mostra nada                                                                                                                              |

**Itens que ficam.** Com `dropOnLeave`, um item que o jogador apanha, fabrica, funde ou tira de um contentor enquanto está na dimensão fica marcado. Quando o jogador sai da dimensão, cada item marcado que ele leva é largado onde estava, com um curto atraso antes de poder ser apanhado outra vez, e `message` é mostrada. Um item marcado dentro de uma caixa de shulker ou de outro contentor de itens conta, e um barco ou carrinho que leve itens marcados não pode sair. Um item marcado tem uma tag até ser largado, por isso não empilha com um não marcado. Um jogador que morre com `keepInventory` ligado larga os itens marcados onde morreu. O que o jogador leva quer dizer o seu inventário, armadura e mãos, um baú no veículo em que vai, e os espaços que o Curios usa. `dropOnLeave` aceita estas chaves.

| Chave        | Obrigatório | Valor                  | Predefinição                   | O que faz                                                                                                                                                                                  |
| ------------ | ----------- | ---------------------- | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `keep`       | não         | lista de nomes de item | nenhum                         | Itens que nunca são marcados, escritos `modid:name`, e que casam com o item seja qual for o seu dado. Um nome que não é um item conhecido, ou que não tem `modid:`, é registado e ignorado |
| `enderChest` | não         | booleano               | `true`                         | `true`: os itens marcados no baú de ender do jogador também são largados quando ele sai. `false`: ficam lá. Uma morte com `keepInventory` nunca larga o baú de ender                       |
| `message`    | não         | texto                  | `Loot from %dim% stays behind` | Mostrada na barra de ação quando pelo menos um item foi largado. `%dim%` é o `name` da passagem e `%count%` o número de itens. Vazia não mostra nada                                       |

As passagens guardam também as dimensões do próprio jogo: uma passagem cujo `dimension` seja `minecraft:the_nether` fica à frente de todos os portais do Nether.

**Passagens para rotas.** Uma [rota](03-blocks-and-items-1.md#rotas) cita uma passagem em `gate` e fica trancada para um jogador até a passagem estar aberta para ele, com os mesmos âmbitos, regras de desbloqueio e mensagens de um portal. Dá a mesma passagem a todas as rotas de uma rede para trancar a rede inteira. Para abrir uma passagem gastando um item numa rota, indica o bloco da rota em `portalBlocks` e dá à passagem um item `consume`. Esta passagem não tem `dimension`, e um bloco de rota cita-a com `"gate": "mypack:northgate_network"`:

```json
{
  "name": "Northgate Network",
  "scope": "player",
  "unlock": { "consume": "minecraft:emerald", "consumeCount": 3 },
  "portalBlocks": ["mypack:northgate"]
}
```

`/rdplserver gate list` mostra `-` para uma passagem sem dimensão.

**Ad Astra.** Na 1.20.1 e na 1.21.1, um planeta atrás de uma passagem fica oculto no ecrã de planetas do Ad Astra para o jogador que a passagem barra, e uma aterragem ali é recusada. Uma construção de estação atrás de passagem é recusada pelo servidor, embora o botão "+" da estação continue desenhado enquanto o seu pai estiver bloqueado. Veja [Planetas do Ad Astra](#planetas-do-ad-astra).

## O mundo profundo

*o mundo*

A Superfície pode ser mais alto ou mais fundo do que o jogo o faz, e o espaço que se abre sob o terreno é preenchido com geração própria. Quatro chaves `terrain` fazem-no, no bloco `settings` de um modelo de mundo como as restantes; uma dimensão de pacote faz o mesmo com `minHeight` e `maxHeight` no seu próprio `terrain`.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldMinHeight": -320,
    "worldMaxHeight": 320,
    "deepStone": "mypack:slate",
    "noiseCaves": "deep"
  }
}
```

| Chave            | Valor                                                                   | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                          |
| ---------------- | ----------------------------------------------------------------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldMinHeight` | número inteiro, múltiplo de 16, até -2032                               | `-64`        | O bloco mais baixo da Superfície. O fundo do próprio jogo é -64; mais baixo cria um mundo profundo sob o terreno vanilla, pedra maciça até a camada de worldgen a escavar ou `noiseCaves` levar as cavernas do jogo para baixo. Só aplicado através da predefinição de mundo gerada, pelo que um mundo criado antes do pacote mantém a sua altura                                  |
| `worldMaxHeight` | número inteiro, múltiplo de 16, até 2032 e no máximo 4064 acima do piso | `320`        | O bloco acima do topo da Superfície. O topo do próprio jogo é 320; mais alto deixa céu aberto acima do terreno vanilla                                                                                                                                                                                                                                                             |
| `deepStone`      | nome de bloco                                                           | nenhum       | O bloco de que é feito o mundo abaixo do terreno vanilla quando o piso desce abaixo de -64, como uma ardósia do próprio pacote. Mistura-se com a ardósia ao longo das oito camadas abaixo de -64, como a ardósia se mistura com a pedra. Vazio mantém a pedra                                                                                                                      |
| `noiseCaves`     | `off`, `deep` ou `world`                                                | `off`        | Onde as cavernas, túneis, noodles e aquíferos do jogo continuam quando o piso desce abaixo de -64: `off` mantém o mundo sob o terreno vanilla como pedra profunda maciça para a camada de worldgen escavar, `deep` leva-os até ao piso com os lagos de lava movidos para as suas dez camadas inferiores, `world` significa o mesmo nesta versão porque o terreno vanilla já os tem |

O mundo profundo é onde as entradas de worldgen, regiões de cavernas e grupos de dureza do próprio pacote fazem o seu trabalho: `minHeight` e `maxHeight` numa entrada chegam tão fundo quanto o piso. As características colocadas do próprio jogo ficam no terreno vanilla: uma cuja altura conta a partir do fundo do mundo, entre elas os diamantes e a redstone inferior do jogo, continua a contar a partir de -64, e uma colocação que cairia abaixo de -64 é deixada de fora, como num mundo cujo piso é -64. As chaves `deepRavines`, `oreVeins` e o próprio mundo rubic do 1.12.2 não têm equivalente aqui, já que a geração própria deste motor já vai do piso ao teto.

## Terra do céu

*o mundo*

Com `worldMaxHeight` acima de 320, o céu aberto acima do terreno vanilla pode ser preenchido com terra própria. `skyStone` liga-o, e o ruído de cavernas do próprio jogo dá-lhe forma: o que seria uma caverna em baixo é maciço em cima, pelo que o céu se reúne em ilhas flutuantes. As chaves vão no bloco `settings` de um modelo de mundo; uma dimensão de pacote com um `maxHeight` acima de 320 também as aceita.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldMaxHeight": 1024,
    "skyStone": "mypack:cloudstone",
    "skyShape": "islands",
    "skyIslands": 0.4,
    "skyThickness": 3.0,
    "skyHeights": [400, 900],
    "skyAnimals": false
  }
}
```

| Chave          | Valor                 | Predefinição | O que faz                                                                                                                                                                                                                                                                                                          |
| -------------- | --------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `skyStone`     | nome de bloco         | nenhum       | O bloco de que é feito o céu acima do terreno vanilla quando `worldMaxHeight` passa de 320, moldado em terra flutuante pelo ruído de cavernas do próprio jogo, pelo que o que é caverna em baixo é ilha em cima. O topo e o enchimento por baixo vêm da regra de superfície de cada bioma. Vazio deixa o céu vazio |
| `skyShape`     | `islands` ou `caves`  | `islands`    | Em que forma é moldado o céu acima do terreno vanilla: `islands` para terra flutuante, ou `caves` para rocha maciça com cavernas escavadas através dela. Só usado quando `skyStone` nomeia um bloco                                                                                                                |
| `skyIslands`   | número, -1.0 a 1.0    | `0.5`        | Com que facilidade o céu se reúne em ilhas, de -1 para terra quase contínua a 1 para céu vazio. Mais baixo espalha terra por mais do céu, mais alto deixa menos peças e mais pequenas. Só usado quando `skyStone` nomeia um bloco e `skyShape` é `islands`                                                         |
| `skyThickness` | número, 0.0 a 8.0     | `2.0`        | Quão sólida é uma ilha do céu. Mais alto preenche as ilhas, mais baixo escava-as e afina os seus bordos até nada. Só usado quando `skyStone` nomeia um bloco e `skyShape` é `islands`                                                                                                                              |
| `skyHeights`   | lista de dois números | vazio        | O bloco mais baixo e o mais alto que a terra do céu pode alcançar. Vazio preenche todo o mundo acima do terreno vanilla. Só usado quando `skyStone` nomeia um bloco                                                                                                                                                |
| `skyAnimals`   | booleano              | `true`       | `true`: os mobs que não são monstros aparecem naturalmente na terra do céu acima do terreno vanilla, sobretudo nas ilhas do céu. `false`: mantém os animais, morcegos e todos os outros mobs que não são monstros no chão em baixo. Os geradores de criaturas não são afetados. Uma chave do grupo `spawning`      |

`skyStone` e `skyShape` também aceitam uma lista, em que um valor simples cobre todas as dimensões e uma entrada escrita como `dimension=value`, como `mypack:skylands=caves`, define só essa dimensão. O `skyStone`, `skyIslands` e `skyThickness` do ficheiro de um bioma alteram a terra do céu sobre esse bioma, e os de uma região de cavernas alteram-na dentro da região, por cima dos do bioma; uma região de cavernas só chega ao céu onde o seu `maxHeight` passa de 320. A terra do céu nunca começa abaixo de 320, e o seu topo fica afastado do teto do mundo. As características de chão do jogo sob uma ilha continuam a encontrar o chão por baixo dela, e cada ilha recebe as plantas, árvores e animais do seu bioma.

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](05-creatures-and-hazards.md) · [Seguinte →](06-the-world-2.md)
