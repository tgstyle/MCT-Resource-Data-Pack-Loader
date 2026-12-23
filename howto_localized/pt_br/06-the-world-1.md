[Índice](../../HOWTO.md#português-brasil) · [← Anterior](05-creatures-and-hazards.md) · [Próximo →](06-the-world-2.md)

# O mundo

## Modelos de mundo

*o mundo*

`<namespace>/worldtemplates/*.json`

O caminho do arquivo é o nome do modelo, que a opção de config `worldTemplate` pode nomear para escolhê-lo diretamente.

Reúne a forma de um mundo em um único arquivo, para que um pacote entregue um mundo inteiro de uma vez.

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

| Chave        | Obrigatória | Valor                                                                          | Padrão             | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------ | ----------- | ------------------------------------------------------------------------------ | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | não         | texto                                                                          | o nome do arquivo  | Mostrado no log e nos relatórios                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `default`    | não         | nome de bioma ou `void`                                                        | `void`             | O que preenche um bioma que o bloqueio removeu. `void` deixa o bioma vazio ali. Um bioma que não está registrado é registrado no log e o vazio é usado. `fallback` é a mesma chave com outro nome                                                                                                                                                                                                                                                                                                                                                                    |
| `roles`      | não         | objeto de papel para bioma                                                     | nenhum             | Biomas que preenchem papéis específicos: `ocean`, `river`, `beach`, `mushroom`, `swamp`, `hills`, `mountain`, `jungle`, `forest`, `savanna`, `sandy`, `mesa`, `snowy`, `wasteland`, `plains` e `water`, examinados nessa ordem, qualquer que seja a ordem em que o arquivo os escreve, então um bioma bloqueado que é ao mesmo tempo oceano e nevado assume o papel de oceano. Um papel que nomeia `void` ou um bioma não registrado passa para o próximo. Os papéis se aplicam apenas nas `dimensions` do modelo; em outros lugares um bioma bloqueado vira o vazio |
| `structures` | não         | objeto de [nome de estrutura](11-reference.md#listas-de-valores) para booleano | nenhum             | Estruturas vanilla: `true` mantém cada uma em `true`, `false` a põe em `false`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `settings`   | não         | objeto                                                                         | nenhum             | As configurações que o modelo dá a este mod, como `oreWhitelist` ou `pregenOnNewWorld`. `pregenRuns` roda quando uma pré-geração termina, e `resetRuns` quando um reset roda. Cada um aceita um id de função, ou um objeto com `runs`, `script` ou `scriptFile`, `args` e `include`, todos opcionais. A função roda primeiro, depois o script, como em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição); um script que falha é registrado no log e não altera nada                                                                     |
| `dimensions` | não         | lista de ids de dimensão                                                       | todas as dimensões | A quais dimensões se aplica                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `requires`   | não         | lista de ids de mods ou namespaces de pacotes                                  | nenhum             | O modelo é ignorado a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |

Uma configuração que vai em `settings` existe só ali: a config não tem chave para ela.

Qual modelo está ativo é decidido pela opção de config `worldTemplate`. Deixada em `auto`, vence o pacote de maior prioridade que entregar um, na mesma ordem que todo o resto segue; quando mais de um pacote entrega um modelo, o log nomeia todos e o que está em vigor, já que os demais não fazem nada, configurações e tudo. Nomear um modelo ali o escolhe diretamente. Cinco são integrados e podem ser nomeados assim: `void`, `vanilla` (oceanos, rios, praias, campos de cogumelos, pântanos e colinas mantidos como os do próprio jogo, planícies em todo o resto), `ocean` (rios e praias mantidos, oceano em todo o resto), `plains` e `desert`. `auto` nunca escolhe um integrado.

**Um bioma pode construir de forma diferente.** Um objeto `biomes` dentro de `settings` guarda configurações de vila próprias para um bioma nomeado, de modo que uma vila do deserto assenta ruas de arenito onde uma de planície assenta concreto, sem que cada uma seja um pacote separado. Nomeie um bioma pelo seu id, `minecraft:desert`, por uma das palavras de tipo que este mod mapeia para tags de bioma (`sandy`, `snowy`, `desert`, `forest`, `jungle`, `mountain`, `ocean`, `swamp`, `hot`, `cold` e as demais), ou por uma tag escrita por extenso, `#minecraft:is_forest`; um id exato é examinado antes dos tipos, de modo que uma regra geral pode ser substituída para um só bioma. Tudo o que não for nomeado dentro de uma seção recorre à configuração simples acima dela.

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

Toda configuração de bloco que uma estrada, uma ponte, uma ferrovia, um metrô, uma estação ou um esgoto aceita responde a isto, e a sintaxe de mistura ponderada funciona dentro de uma seção como fora dela. O bioma é lido à medida que uma peça é construída, e os blocos são tomados de novo onde o terreno muda de bioma, então uma estrada ou ferrovia que sai de um deserto muda de material na própria divisa. Uma linha de log ao carregar o mundo diz quantas seções um pacote entregou e as nomeia, e com debug em `true` cada bioma diz qual seção escolheu, ou que não escolheu nenhuma e a que teria correspondido.

## Regras do jogo

*o mundo*

`<namespace>/gamerules/*.json`

Você escolhe o nome do arquivo, apenas a pasta é lida, e vários arquivos se acumulam.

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

Cada chave é o id do mundo ao qual as regras pertencem, `minecraft:overworld`, `minecraft:the_nether`, `minecraft:the_end`, o de um pacote ou o que um mod usar; os números da 1.12.2, `0`, `-1` e `1`, ainda são aceitos como os três vanilla. Os valores são textos, como no comando `/gamerule`, então `"false"` e não `false`. Elas são aplicadas a mundos novos. Uma regra que um arquivo omite assume o padrão do próprio jogo naquele mundo, e não o valor que o resto do save usa, e um cliente com o pacote lê as mesmas regras. Um arquivo de dimensão carrega as mesmas regras em um bloco `gameRules`, que se aplica apenas àquele mundo. Uma regra alterada no jogo, pelo `/gamerule` de um operador ou por outro mod, é salva com o mundo e prevalece sobre o valor do pacote após reiniciar; voltá-la ao valor do pacote descarta a alteração salva.

## Biomas

*o mundo*

`<namespace>/biomes/*.json`

O caminho do arquivo é o nome de registro do bioma, então `mypack/biomes/ruby_forest.json` registra `mypack:ruby_forest`. `name` é apenas o que o jogador vê, e `biome.mypack.ruby_forest` nos arquivos de lang o diz em todos os idiomas.

Todas as chaves, mostradas de uma vez. Um arquivo real escreve apenas as de que precisa.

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

| Chave       | Obrigatória | Valor                                              | Padrão             | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ----------- | ----------- | -------------------------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`      | não         | texto                                              | o nome do arquivo  | Nome mostrado ao jogador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `types`     | não         | lista de tipos de bioma                            | deduzido           | Escreve o bioma nas tags que essas palavras de tipo representam, como `forest`, `cold`, `wet` ou `nether`, para que outros mods o encontrem. Se omitida, os tipos são deduzidos do bioma como o jogo os deduzia: `forest` ou `jungle` a partir de três árvores ou mais, `plains` caso contrário, `hot`, `cold`, `wet` e `dry` a partir da temperatura e da umidade, `sparse` ou `dense` a partir da contagem de árvores, `snowy` a partir de `snow`, e `sandy`, `mushroom` ou `mesa` a partir de solo de areia, micélio ou terracota |
| `baseBiome` | não         | nome de bioma                                      | `minecraft:plains` | Um bioma existente de onde copiar configurações. Um que não seja um bioma que o jogo ou um mod entrega é registrado no log, e as planícies são usadas                                                                                                                                                                                                                                                                                                                                                                                |
| `requires`  | não         | lista de ids de mods ou namespaces de pacotes      | nenhum             | O arquivo é ignorado a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `inherits`  | não         | nome do arquivo (`namespace:caminho` ou `caminho`) | nenhum             | Parte de outro arquivo de bioma e sobrescreve só o que difere. Um bioma do vanilla é pego com `baseBiome`                                                                                                                                                                                                                                                                                                                                                                                                                            |

Um bioma é uma entrada de data pack nesta versão, escrita para você em `worldgen/biome/`, e o terreno sob ele vem das configurações de ruído, não do bioma, e é por isso que não há `baseHeight` nem `heightVariation`: a forma do terreno vem de onde o clima coloca o bioma, como acontece com os do próprio jogo. Um `id` da 1.12.2 é lido e ignorado.

### Clima

*biomas*

| Chave         | Obrigatória | Valor        | Padrão  | O que faz                                                                                                                                                                                   |
| ------------- | ----------- | ------------ | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `temperature` | não         | float        | `0.5`   | Abaixo de 0,15 neva, acima de 1,0 é quente como um deserto                                                                                                                                  |
| `rainfall`    | não         | float, 0 a 1 | `0.5`   | Quão úmido é                                                                                                                                                                                |
| `rain`        | não         | booleano     | `true`  | `true`: há clima de qualquer tipo. `false`: nunca há clima                                                                                                                                  |
| `snow`        | não         | booleano     | `false` | `true`: a chuva cai como neve. `false`: continua sendo chuva. A neve só cai onde a temperatura é inferior a 0,15, e isto não muda a temperatura, então um bioma mais quente ainda tem chuva |

### Solo e cores

*biomas*

| Chave          | Obrigatória | Valor              | Padrão        | O que faz                                                                                                                  |
| -------------- | ----------- | ------------------ | ------------- | -------------------------------------------------------------------------------------------------------------------------- |
| `topBlock`     | não         | nome de bloco      | grama         | O bloco da superfície                                                                                                      |
| `fillerBlock`  | não         | nome de bloco      | terra         | Logo abaixo da superfície                                                                                                  |
| `stoneBlock`   | não         | nome de bloco      | pedra         | A maior parte do solo                                                                                                      |
| `skyStone`     | não         | nome de bloco      | o do mundo    | O bloco da terra do céu neste bioma, no lugar do `skyStone` do mundo. Só vale quando o `skyStone` do mundo nomeia um bloco |
| `skyIslands`   | não         | número, -1.0 a 1.0 | o do mundo    | Com que facilidade a terra do céu neste bioma se junta em ilhas, no lugar do `skyIslands` do mundo                         |
| `skyThickness` | não         | número, 0.0 a 8.0  | o do mundo    | O quanto as ilhas do céu neste bioma são sólidas, no lugar do `skyThickness` do mundo                                      |
| `waterColor`   | não         | cor hex            | `FFFFFF`      | Tonalidade da água                                                                                                         |
| `grassColor`   | não         | cor hex            | do clima      | Tonalidade da grama, no lugar da cor que a temperatura e a umidade dariam                                                  |
| `foliageColor` | não         | cor hex            | do clima      | Tonalidade das folhas, do mesmo modo                                                                                       |
| `snowColor`    | não         | cor hex            | a da dimensão | Tonalidade da neve no chão, acima do `snowColor` da dimensão                                                               |

### Decoração e spawns

*biomas*

| Chave               | Obrigatória | Valor                                                                                              | Padrão          | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------------- | ----------- | -------------------------------------------------------------------------------------------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `decoration`        | não         | objeto                                                                                             | o do bioma base | Contagens por chunk, alterando o que o bioma base já coloca. Os nomes que ela lê são `trees`, `flowers`, `grass`, `deadbush`, `mushrooms`, `bigmushrooms`, `reeds`, `cacti`, `sand`, `gravel`, `clay` e `waterlily`, mais os interruptores `falls` (lagos e nascentes), `pumpkins`, `desertwells`, `ice` (espinhos de gelo e manchas de gelo), `fossils` e `rocks` (rochas de floresta), em que qualquer valor acima de zero mantém a taxa do próprio bioma base e zero ou menos remove a característica, e `extratreechance`, uma porcentagem de chance de mais uma árvore, em que `0` também remove a árvore extra que o bioma base sorteia. Uma contagem para um tipo que o bioma base não coloca não adiciona nada; escreva uma entrada de worldgen para isso. Qualquer outro nome é registrado no log e ignorado |
| `spawns`            | não         | lista de objetos                                                                                   | lista vanilla   | Veja abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `keepDefaultSpawns` | não         | booleano                                                                                           | `false`         | `true`: mantém a lista do vanilla junto com a sua. `false`: só a sua lista é usada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `spawnChance`       | não         | float, abaixo de 1                                                                                 | `0.1`           | Quão provável é que outro rebanho seja colocado quando o terreno é criado pela primeira vez. O jogo continua sorteando enquanto tiver sucesso, então 1 nunca para e enche o mundo até acabar o espaço. Qualquer valor igual ou acima de 0,99 é recusado e 0,99 é usado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `spawnRates`        | não         | objeto de `surfaceDay`, `surfaceNight`, `undergroundDay`, `undergroundNight` para um multiplicador | nenhum          | Com que frequência mobs hostis surgem aqui, no lugar das configurações globais. Veja abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

Uma entrada de spawn aceita `entity` (obrigatória), `type` (`creature`, um entre `monster`, `creature`, `ambient` ou `water`, com os sublinhados de um nome como `water_creature` opcionais), `weight` (`10`), `min` (`1`) e `max` (`min`).

`spawnRates` trata apenas de mobs hostis, e de nada mais. Aceita quatro chaves e nenhuma outra: `surfaceDay` e `surfaceNight` para onde o céu pode ser visto, `undergroundDay` e `undergroundNight` para onde não pode. Cada uma é um multiplicador de com que frequência um mob hostil pode aparecer, `1` é a taxa comum, `0` os impede por completo, abaixo de 1 recusa algumas tentativas, e acima de 1 deixa passar tentativas que o jogo de outro modo teria recusado, então `2` é o dobro. Uma chave omitida significa que o bioma não decide, e a configuração global para aquele momento e lugar é usada. Qualquer outra coisa escrita aqui não é uma chave e é ignorada, então uma taxa com o nome de um tipo de criatura não faz absolutamente nada.

### Editando um bioma existente

*biomas*

Um arquivo de bioma com o nome de um bioma que já existe, como `minecraft/biomes/plains.json` para `minecraft:plains`, não define um bioma novo. Ele altera o que já existe. Qualquer bioma existente pode ser editado, inclusive o de outro mod. Um arquivo com o nome de um bioma de `minecraft` ou de um mod carregado que não exista é registrado no log e ignorado.

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| Chave        | Obrigatória | Valor            | Padrão      | O que faz                                                                                                                                                                                                                                                        |
| ------------ | ----------- | ---------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | não         | lista de objetos | nenhum      | Entradas adicionadas às listas de spawn do bioma. O que o bioma já gera continua, e `keepDefaultSpawns` não tem efeito aqui. Uma entrada cai na categoria da própria entidade, qualquer que seja o `type`                                                        |
| `decoration` | não         | objeto           | como estava | Só `trees` se aplica, e só como `0`, que remove as características de árvore do bioma. Qualquer outra contagem não se aplica a um bioma existente e é registrada no log e ignorada. `pumpkins`, `desertwells`, `ice`, `fossils` e `rocks` são para um bioma novo |

Toda outra chave é para um bioma novo, e é registrada no log e ignorada aqui.

### Onde gera

*biomas*

| Chave         | Obrigatória | Valor                                    | Padrão | O que faz                                                                                                                                                |
| ------------- | ----------- | ---------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `placement`   | não         | objeto                                   | nenhum | Onde ele gera. Veja abaixo                                                                                                                               |
| `villageType` | não         | `oak`, `sandstone`, `acacia` ou `spruce` | nenhum | De que é construída uma vila que fique aqui: a vila de planície, de deserto, de savana ou de taiga. Vazio constrói a de planície, como faria sem a chave |

| Chave         | Obrigatória | Valor                                       | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                        |
| ------------- | ----------- | ------------------------------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `climate`     | não         | `icy`, `cool`, `medium`, `warm` ou `desert` | nenhum  | A qual faixa de clima ele se junta, as mesmas cinco pelas quais os biomas do overworld são distribuídos. Omitida, deixada com `weight` 0 ou nomeando um clima que não está listado aqui, o bioma é registrado mas nunca é colocado, a menos que os `roles` de um modelo, o `biome` de uma dimensão ou uma faixa de altura o peça |
| `weight`      | não         | int                                         | `10`    | Com que frequência é escolhido em relação aos vizinhos naquela faixa                                                                                                                                                                                                                                                             |
| `villages`    | não         | booleano                                    | `false` | `true`: vilas podem gerar. `false`: vilas não geram                                                                                                                                                                                                                                                                              |
| `strongholds` | não         | booleano                                    | `false` | `true`: fortalezas podem gerar. `false`: fortalezas não geram                                                                                                                                                                                                                                                                    |
| `playerSpawn` | não         | booleano                                    | `false` | `true`: o spawn do mundo pode ser colocado aqui. `false`: não é colocado aqui                                                                                                                                                                                                                                                    |

### Faixas de altura

*biomas*

| Chave       | Obrigatória | Valor                    | Padrão          | O que faz                                                                                                                                                                                                                                       |
| ----------- | ----------- | ------------------------ | --------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight` | não         | int                      | nenhum          | O menor y em que este bioma assume o controle como um bioma 3D. Definir qualquer uma das alturas transforma o bioma em uma faixa: a coluna mantém seu próprio bioma fora dela, e dentro dela cada célula de 4 por 4 por 4 do mundo informa este |
| `maxHeight` | não         | int                      | nenhum          | O maior y dessa faixa                                                                                                                                                                                                                           |
| `replaces`  | não         | lista de nomes de biomas | todos os biomas | Restringe a faixa às colunas cujo próprio bioma é nomeado aqui, de modo que uma faixa alpina possa ficar sobre montanhas e nada mais. O bioma próprio da coluna é o da sua superfície. Sem `minHeight` ou `maxHeight`, não faz nada             |

### Crateras

*biomas*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

Um objeto `craters` abre bacias redondas no solo onde quer que este bioma esteja, como a Lua é cheia de crateras. Sem ele, o bioma não tem nenhuma. As crateras fazem parte do terreno como ele é gerado pela primeira vez, colocadas a partir da seed do mundo, e o terreno que já existe mantém o que tinha. Uma cratera existe inteira ou não existe, nunca cortada na divisa de um chunk: se uma cratera perto de uma vila se forma é decidido na primeira vez que qualquer um de seus chunks é gerado e fica guardado no save, então todo chunk posterior concorda, inclusive depois de reiniciar. Elas funcionam em toda dimensão em que o bioma aparece, seja uma do mundo principal, do Nether, do End ou plana, tanto nas dimensões próprias de um pack quanto nas do vanilla, e não precisam de nenhum outro mod.

O bioma no meio de uma cratera decide se ela se forma e de que tamanho é, então uma cratera perto da borda do bioma avança um pouco no bioma vizinho. A bacia é cavada da superfície do solo para baixo, mais funda no meio e subindo de forma íngreme até a borda, e depois a passada de superfície do terreno passa por cima do fundo, então o fundo recebe a grama, a areia ou a pedra que o bioma coloca ali. Uma dimensão plana não coloca nenhuma, então ali o fundo é a camada abaixo. Debaixo d'água ou de lava, a bacia se enche desse líquido. Uma cratera nunca cava através do último bloco sólido de uma coluna.

Uma cratera nunca se forma a menos de 12 blocos de uma vila, seus prédios, as ruas da cidade, os lotes e as ligações ferroviárias, incluindo as que ainda faltam colocar, nem de um [mapa de estruturas](07-generating-the-world.md#mapas-de-estruturas), para que fiquem sobre o terreno para o qual foram planejados.

| Chave       | Obrigatória | Valor            | Padrão | O que faz                                                                                         |
| ----------- | ----------- | ---------------- | ------ | ------------------------------------------------------------------------------------------------- |
| `chance`    | não         | float, `0` a `1` | `0.1`  | Qual a probabilidade de cada chunk conter o centro de uma cratera. `0` desliga as crateras        |
| `minRadius` | não         | int, `2` a `64`  | `8`    | O menor raio de cratera, em blocos                                                                |
| `maxRadius` | não         | int, `2` a `64`  | `16`   | O maior, nunca abaixo de `minRadius`. Cada cratera escolhe o raio de forma uniforme entre os dois |
| `depth`     | não         | int, `1` a `32`  | `6`    | Quantos blocos de profundidade tem o meio da bacia. Em direção à borda ela fica mais rasa         |

### Temperatura por altura

*biomas*

**Temperatura por altura.** Um bioma esfria à medida que sobe, o que põe neve nos topos das montanhas e faz parar a chuva acima de uma linha. Três chaves de `terrain` movem essa curva, o que importa em uma dimensão cujo solo fica muito acima ou abaixo da altura que o jogo presume. Sem definição, a curva do próprio jogo permanece, então um pacote que não mexe nelas não muda nada.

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

| Chave                          | Valor | Padrão     | O que faz                                                                                                                                                         |
| ------------------------------ | ----- | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `biomeTemperatureCenterY`      | int   | `80`       | A altura a partir da qual a curva é medida. Nela ou abaixo dela, um bioma informa sua própria `temperature` intacta                                               |
| `biomeTemperatureHeightFactor` | float | `-0.00125` | Quanto a temperatura se move por bloco acima dessa altura, os 0,05 em 40 blocos do próprio jogo. Negativo esfria com a altitude, positivo esquenta                |
| `biomeTemperatureScaleMaxY`    | int   | nenhum     | A altura em que a curva para, para que um mundo mais alto que o do próprio jogo não continue esfriando até o teto. Sem definição, a curva vai até o topo do mundo |

## Dimensões

*o mundo*

`<namespace>/dimensions/*.json`

O caminho do arquivo é o id da dimensão, então `mypack/dimensions/verdant.json` é `mypack:verdant`, que é o que um portal, uma passagem, um arquivo de regras do jogo e `/execute in` nomeiam. Não há id numérico nesta versão, e um `id` ou `suffix` da 1.12.2 é lido e ignorado.

Todas as chaves, mostradas de uma vez. Um arquivo real escreve apenas as de que precisa.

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

| Chave        | Obrigatória | Valor                                              | Padrão | O que faz                                                                                                              |
| ------------ | ----------- | -------------------------------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------- |
| `gameRules`  | não         | objeto                                             | nenhum | Regras que se aplicam apenas aqui                                                                                      |
| `darkDamage` | não         | objeto                                             | nenhum | Fere os jogadores parados no escuro. Veja [Dano por escuridão](#dano-por-escuridão)                                    |
| `portal`     | não         | objeto                                             | nenhum | Uma moldura que abre esta dimensão. Veja [Abrindo uma dimensão com uma moldura](#abrindo-uma-dimensão-com-uma-moldura) |
| `requires`   | não         | lista de ids de mods ou namespaces de pacotes      | nenhum | O arquivo é ignorado a menos que todos estejam presentes                                                               |
| `inherits`   | não         | nome do arquivo (`namespace:caminho` ou `caminho`) | nenhum | Parte de outro arquivo de dimensão e sobrescreve só o que difere                                                       |
| `skyEvents`  | não         | lista de objetos                                   | nenhum | Estrelas cadentes e meteoros. Veja [Eventos do céu](#eventos-do-céu)                                                   |

Uma dimensão é uma entrada de data pack nesta versão: o tipo de dimensão e as configurações de ruído são escritos para você sob o namespace do pacote, de modo que um cliente vanilla é informado dela ao entrar e viaja até lá como a qualquer outra. A dimensão mantém sua própria pasta de save dentro do mundo, com o nome do seu id, e é carregada enquanto alguém está nela, ou enquanto um `forceload` mantém um chunk.

### Dimensões existentes

*dimensões*

```json
{
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

Um arquivo em `minecraft/dimensions/overworld.json`, `the_nether.json` ou `the_end.json`, ou no id de uma dimensão que outro mod ou datapack adiciona, como `othermod/dimensions/caverns.json`, altera essa dimensão em vez de adicionar uma nova. Cada chave que o arquivo escreve se aplica ali, e cada chave que ele omite mantém o comportamento próprio da dimensão, então os dados de nível e os chunks dela ficam como estão e um save existente continua carregando.

`terrain.type` troca o gerador: os chunks gerados a partir de então saem dele, e `generatorOptions`, `structures` e o bloco `biomes` se aplicam junto com ele; sem `terrain.type`, essas chaves são omitidas e o log avisa, já que nesta versão os biomas de uma dimensão fazem parte do seu gerador. As chaves que o tipo de dimensão guarda, como `hasSkyLight` ou `ambientLight`, são escritas no próprio tipo da dimensão. Uma dimensão de mod que usa um dos tipos compartilhados do jogo, ou que escreve o seu tipo embutido, mantém o seu tipo como está, e o log avisa. A linha `dimensions.existing` do resumo lista cada arquivo aplicado dessa forma.

Um `sun` ou um `moon` que define só `texture` troca a imagem no céu da própria dimensão, e a lua mantém as suas fases. Definir `bodies`, `stars`, `sun.size` ou `moon.size` substitui o céu inteiro [pelo do RDPL](#o-renderizador-do-céu).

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

| Chave              | Obrigatória | Valor                                                | Padrão            | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------------ | ----------- | ---------------------------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`             | não         | `overworld`, `flat`, `void`, `nether`, `end`, `cave` | `overworld`       | Qual dos geradores do jogo a constrói, com suas configurações de ruído copiadas e alteradas pelas chaves abaixo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `minHeight`        | não         | int, múltiplo de 16                                  | o do próprio tipo | O piso da dimensão. Mais baixo que o do próprio tipo cria um mundo profundo sob o terreno, veja [O mundo profundo](#o-mundo-profundo)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `maxHeight`        | não         | int, múltiplo de 16                                  | o do próprio tipo | O bloco acima do seu topo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `generatorOptions` | não         | objeto, texto ou lista                               | nenhum            | Para `overworld` e os demais, um objeto, ou o texto de um como a 1.12.2 o escrevia, com `seaLevel`, `useLavaOceans`, `oceanFluid` (qualquer id de fluido, como `minecraft:lava` ou um fluido de pacote como `mypack:molten_ruby`, cujo bloco é o preenchimento de oceanos e rios abaixo do nível do mar; tem prioridade sobre `useLavaOceans`, e um fluido que não está carregado é registrado no log e `useLavaOceans` decide), e `useCaves`, `useRavines`, `useDungeons`, `useLavaLakes`, `useStrongholds`, `useVillages`, `useMineShafts`, `useTemples`, `useMonuments` e `useMansions` definidos como false para deixá-los fora desta dimensão, e as chaves de forma do terreno `coordinateScale`, `heightScale`, `upperLimitScale`, `lowerLimitScale`, `mainNoiseScaleX`, `mainNoiseScaleY`, `mainNoiseScaleZ`, `depthNoiseScaleX`, `depthNoiseScaleZ`, `depthNoiseScaleExponent`, `baseSize`, `stretchY`, `biomeDepthWeight`, `biomeDepthOffset`, `biomeScaleWeight` e `biomeScaleOffset`, que moldam o terreno desta dimensão como as configurações do overworld descrevem. As chaves de minérios, `<ore>Size`, `<ore>Count`, `<ore>MinHeight` e `<ore>MaxHeight` para coal, iron, gold, redstone, diamond, dirt, gravel, granite, diorite e andesite e `lapisSize`, `lapisCount`, `lapisCenterHeight` e `lapisSpread`, e `dungeonChance`, `lavaLakeChance`, `waterLakeChance` e `useWaterLakes` colocam os minérios, masmorras e lagos desta dimensão como as configurações do overworld descrevem, só nesta dimensão; `biomeSize` e `riverSize` valem para o mundo todo e só são lidos das configurações do overworld. Para `flat`, as camadas, de baixo para cima, como `"minecraft:bedrock"`, `"59*minecraft:stone"`, `"3*minecraft:dirt"`, `"minecraft:grass_block"`, que também é o solo padrão, ou o texto superflat da 1.12.2, cujo número de bioma define o bioma e cujos nomes `decoration`, `lava_lake` e de estruturas são lidos como o `generatorOptions` do overworld os lê |
| `structures`       | não         | booleano                                             | `true`            | `true`: as estruturas vanilla geram. `false`: não geram                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `fillBlock`        | não         | id de bloco                                          | `minecraft:stone` | Para `cave`, a rocha de que o mundo é feito. Os minérios vanilla só substituem pedra, então outro bloco não recebe nenhum                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `seaLevel`         | não         | int, de 0 a 255                                      | `32`              | Para `cave`, todo espaço aberto abaixo deste nível é mar. `0` não deixa mar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `seaFluid`         | não         | id de fluido                                         | `minecraft:water` | Para `cave`, o fluido de que o mar é feito                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `dungeonAttempts`  | não         | int, 0 ou mais                                       | `0`               | Para `cave`, quantas vezes por chunk uma masmorra vanilla é tentada. A maioria das tentativas não acha espaço e não coloca nada; o overworld tenta `8`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

`cave` constrói um mundo fechado com 256 blocos de altura: a bedrock fecha o chão e o teto, cada um com uma a cinco camadas de espessura, aleatoriamente, e tudo o que fica no meio é `fillBlock`, aberto pelas cavernas e túneis próprios do RDPL. `generatorOptions` não faz nada para ele, e, nas versões modernas desta linha, `minHeight` e `maxHeight` também não fazem nada. Com `structures` definido como `true`, as minas atravessam a rocha.

### O bloco `biomes`

*dimensões*

| Chave       | Obrigatória     | Valor                                                    | Padrão             | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ----------- | --------------- | -------------------------------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | não             | `inherit`, `single`, `list`                              | `inherit`          | `inherit` usa o mapa de biomas do próprio overworld, seja qual for o tipo de terreno, então uma dimensão `nether` ou `end` recebe os biomas do overworld em seu próprio solo; `single` usa um só bioma em todo lugar, `list` distribui os biomas de `biomeList` pela dimensão em qualquer tipo de terreno, inclusive `flat`, `nether` e `end`. Fora isso, uma dimensão `flat` guarda um só bioma, o de `single` ou o do seu texto superflat                                                                                  |
| `biome`     | quando `single` | nome de bioma                                            | `minecraft:plains` | Qual é esse bioma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `biomeList` | quando `list`   | lista de nomes de bioma ou objetos `{"biome", "weight"}` | nenhum             | Os únicos biomas que `list` usa. Cada região tem cerca de 256 blocos de largura, com bordas arredondadas e irregulares, e recebe ao acaso, pela seed do mundo, um dos biomas da lista na proporção do seu `weight` (10 para um nome sozinho, como na definição de bioma), então com pesos iguais todos aparecem com frequência parecida; qualquer um pode fazer divisa com qualquer outro. Um nome que não é um bioma registrado vai para o log e é deixado de fora; se não sobrar nenhum, a dimensão usa `minecraft:plains` |

### O bloco `sky`

*dimensões*

| Chave              | Obrigatória | Valor               | Padrão  | O que faz                                                                                                                                                                                                                                                         |
| ------------------ | ----------- | ------------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | não         | booleano            | `true`  | `true`: a luz do dia chega nela. `false`: não chega                                                                                                                                                                                                               |
| `surfaceWorld`     | não         | booleano            | `true`  | Se mapas e bússolas se comportam como no overworld. `true`: comportam. `false`: não se comportam                                                                                                                                                                  |
| `respawn`          | não         | booleano            | `true`  | Se os jogadores renascem aqui. `true`: renascem. `false`: não renascem                                                                                                                                                                                            |
| `respawnDimension` | não         | id de dimensão      | nenhum  | Onde eles renascem em vez disso                                                                                                                                                                                                                                   |
| `spawning`         | não         | booleano            | `true`  | Se mobs surgem. `true`: surgem. `false` impede todo spawn, inclusive de spawners, seja o que for que o grupo `spawning` diga                                                                                                                                      |
| `nether`           | não         | booleano            | `false` | `true`: tratada como o Nether para portais e tetos. `false`: não é tratada como o Nether                                                                                                                                                                          |
| `beds`             | não         | booleano            | `true`  | `true`: as camas funcionam normalmente. `false`: as camas explodem                                                                                                                                                                                                |
| `waterVaporizes`   | não         | booleano            | `false` | `true`: a água colocada evapora: baldes e dispensadores geram vapor em vez de água, gelo quebrado ou derretido não deixa nada, e a lava flui como no Nether. A água que já está no mundo ou gerada pelo terreno permanece. `false`: a água colocada continua água |
| `cloudHeight`      | não         | int                 | `128`   | Onde ficam as nuvens. Uma configuração `cloudHeight` que nomeie esta dimensão, ou uma sem dimensão, vence esta                                                                                                                                                    |
| `cloudColor`       | não         | cor hex             | nenhum  | Tonalidade das nuvens                                                                                                                                                                                                                                             |
| `cloudSpeed`       | não         | float               | `1.0`   | Com que velocidade as nuvens derivam. `0` as mantém paradas, um valor negativo as inverte                                                                                                                                                                         |
| `cloudLayers`      | não         | lista de objetos    | nenhum  | Várias camadas de nuvens. Veja [Neblina, luz, nuvens e calor](#neblina-luz-nuvens-e-calor)                                                                                                                                                                        |
| `groundLevel`      | não         | int                 | `63`    | Nível do mar, usado para o horizonte, para buscas de spawn e para onde pousa a chegada por uma passagem ou uma queda sobre o vazio                                                                                                                                |
| `movementFactor`   | não         | float               | `1.0`   | Razão de distância em relação ao overworld. O Nether usa 8                                                                                                                                                                                                        |
| `fogColor`         | não         | cor hex ou `sample` | nenhum  | Tonalidade da neblina ao meio-dia. Escurece à noite como a neblina vanilla. `sample` mistura o céu com o solo ao redor do jogador                                                                                                                                 |
| `showFog`          | não         | booleano            | `false` | `true`: neblina espessa, como no Nether. `false`: sem neblina espessa                                                                                                                                                                                             |
| `fogDensity`       | não         | float, 0 a 1        | `0.0`   | Quão espessa é a neblina. `0` mantém a distância vanilla, `1` a fecha em 8 blocos                                                                                                                                                                                 |
| `fogGroundWeight`  | não         | float, 0 a 1        | `0.5`   | Com `fogColor: sample`, quanto o solo conta em relação ao céu                                                                                                                                                                                                     |
| `skyColor`         | não         | cor hex             | nenhum  | Tonalidade do céu ao meio-dia. Escurece à noite e fica cinza na chuva e na tempestade como o céu vanilla                                                                                                                                                          |
| `fixedTime`        | não         | int, ticks          | nenhum  | Trava a hora do dia                                                                                                                                                                                                                                               |
| `sunriseColors`    | não         | booleano            | `true`  | Se o nascer e o pôr do sol são tingidos. `true`: são. `false`: não são                                                                                                                                                                                            |
| `ambientLight`     | não         | float, 0 a 1        | `0.0`   | Luz mínima em todo lugar                                                                                                                                                                                                                                          |
| `darkness`         | não         | objeto              | nenhum  | Remove o mínimo de luz para que lugares sem iluminação fiquem pretos. Veja [Escuridão total](#escuridão-total)                                                                                                                                                    |
| `nightVisionColor` | não         | cor hex             | nenhum  | Enquanto o jogador tem Visão Noturna, o céu e a névoa assumem esta cor, desaparecendo conforme o efeito acaba. Desenhado só no cliente                                                                                                                            |
| `nightVisionFog`   | não         | booleano            | `true`  | `true`: `nightVisionColor` colore a névoa assim como o céu. `false`: só o céu recebe a cor, e a névoa clareia sob Visão Noturna do mesmo jeito que no vanilla. Desenhado somente no cliente                                                                       |
| `lightSkyColor`    | não         | cor hex             | nenhum  | Tonalidade da luz do dia sobre blocos e mobs                                                                                                                                                                                                                      |
| `lightBlockColor`  | não         | cor hex             | nenhum  | Tonalidade da luz de tochas e de outras luzes de bloco                                                                                                                                                                                                            |
| `skyFactor`        | não         | float, 0 a 1        | `1.0`   | Quão brilhante a luz do dia parece. Desenhada apenas no cliente, então o spawn de mobs não muda                                                                                                                                                                   |
| `starBrightness`   | não         | float, 0 a 1        | nenhum  | Quão brilhantes são as estrelas                                                                                                                                                                                                                                   |
| `sunBrightness`    | não         | float, 0 a 1        | `1.0`   | Quão brilhante o sol é desenhado                                                                                                                                                                                                                                  |
| `moonBrightness`   | não         | float, 0 a 1        | `1.0`   | Quão brilhante a lua é desenhada, e com `bodies` todos os corpos que não definem o próprio `brightness`                                                                                                                                                           |
| `heat`             | não         | objeto              | nenhum  | Uma ondulação de calor sobre a visão. Veja [Neblina, luz, nuvens e calor](#neblina-luz-nuvens-e-calor)                                                                                                                                                            |
| `renderSky`        | não         | booleano            | `true`  | `true`: o céu, o sol, a lua e as estrelas são desenhados. `false`: nada desenha o céu, o sol, a lua nem as estrelas, restando a cor da neblina                                                                                                                    |
| `renderClouds`     | não         | booleano            | `true`  | `true`: nuvens são desenhadas. `false`: nenhuma nuvem é desenhada                                                                                                                                                                                                 |
| `renderWeather`    | não         | booleano            | `true`  | `true`: chuva e neve são desenhadas. `false`: nenhuma chuva ou neve é desenhada                                                                                                                                                                                   |
| `sun`              | não         | objeto              | nenhum  | O seu próprio sol. Veja [O renderizador do céu](#o-renderizador-do-céu)                                                                                                                                                                                           |
| `bodies`           | não         | lista de objetos    | nenhum  | Planetas e luas pendurados no céu. Veja [O renderizador do céu](#o-renderizador-do-céu)                                                                                                                                                                           |
| `stars`            | não         | objeto              | nenhum  | O seu próprio campo de estrelas. Veja [O renderizador do céu](#o-renderizador-do-céu)                                                                                                                                                                             |

### O renderizador do céu

*dimensões*

Definir qualquer um entre `sun`, `moon`, `bodies` ou `stars` troca o céu vanilla pelo próprio do RDPL, que desenha a mesma abóbada, o mesmo brilho do nascer do sol e o mesmo vazio que o vanilla, mas toma o sol, os demais corpos e as estrelas do pacote. Ele é desenhado apenas no cliente, e um servidor dedicado nunca o carrega. `renderSky: false` ainda vence e não desenha nada, e `renderClouds: false` é como se faz um céu sem nuvens.

Sem `bodies`, a lua vanilla e suas fases permanecem. Com `bodies`, a lista é tudo além do sol, então uma lista vazia é um céu sem lua.

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30" }
  }
}
```

`sun.color` tinge o sol e `sun.auraColor` coloca ao redor dele um brilho suave, uma névoa solar. Os dois se atenuam com a chuva e com `sunBrightness`, como o sol. Funcionam no céu vanilla de uma [dimensão existente](#dimensões-existentes) e também no céu próprio do RDPL, e uma [janela de tempo](#o-bloco-time) pode alterá-los durante uma parte do dia. Um corpo feito para ser uma estrela recebe o mesmo brilho e as mesmas linhas do sol.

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

`roll` gira o sol, a lua ou um corpo em torno do centro da própria imagem, no sentido horário como se vê, e `spin` o mantém girando esses graus por segundo de tempo de jogo, somados a `roll`. A imagem mantém o ângulo em relação à trajetória que percorre. `tilt` afasta o sol ou a lua vanilla da trajetória do sol, para o norte quando positivo, como `bodies[].tilt` faz com um corpo. As chaves de `moon` são ignoradas quando `bodies` é definido. Em uma [dimensão existente](#dimensões-existentes), qualquer chave de `sun` ou `moon` ativa o céu próprio do RDPL, como `sun.size`.

Um corpo ou o sol pode esperar pela pesquisa. Dê a ele `gate`, o nome de uma [passagem](#passagens), e ele fica fora do céu do jogador até que essa passagem esteja aberta para ele. A passagem não precisa de `dimension`. Uma lista que um ambiente dá substitui a lista da dimensão, passagens e tudo.

| Chave                  | Obrigatória | Valor                            | Padrão           | O que faz                                                                                                                                                                                                                                                                                                |
| ---------------------- | ----------- | -------------------------------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `sun.texture`          | não         | caminho de textura               | o sol vanilla    | A imagem do sol                                                                                                                                                                                                                                                                                          |
| `sun.size`             | não         | float                            | `30`             | Metade da largura do sol a uma distância de 100. `0` o esconde                                                                                                                                                                                                                                           |
| `sun.color`            | não         | cor hex                          | branco           | Tonalidade do sol                                                                                                                                                                                                                                                                                        |
| `sun.gate`             | não         | nome de passagem                 | nenhum           | Oculta o sol de cada jogador até que esta passagem esteja aberta para ele. Um nome que nenhuma passagem tem mostra o sol e registra um erro                                                                                                                                                              |
| `sun.auraColor`        | não         | cor hex                          | nenhum           | Cor do brilho ao redor do sol. Sem ela, não há brilho                                                                                                                                                                                                                                                    |
| `sun.auraSize`         | não         | float                            | `1.5`            | Raio do brilho ao redor do sol como múltiplo de `sun.size`. `0` ou menos oculta o brilho                                                                                                                                                                                                                 |
| `sun.auraHorizon`      | não         | float, graus                     | `0`              | Graus acima do horizonte a partir dos quais o brilho some. O brilho surge conforme o sol desce em direção ao horizonte, então aparece só perto do nascer e do pôr do sol. `0` o mantém constante                                                                                                         |
| `sun.lineCount`        | não         | int, 0 a 64                      | `0`              | Quantidade de linhas finas que irradiam do sol, distribuídas por igual a partir do ponto médio de suas bordas. Com `8`, sai uma linha de cada canto e de cada ponto médio de borda. `0` não desenha nenhuma                                                                                              |
| `sun.lineStart`        | não         | float, 0 a 1000                  | `0.25`           | Onde as linhas começam, como múltiplo de `sun.size`, medido até a borda do quadrado. `0.25` é a borda visível da textura do sol vanilla, `1` é a borda completa do quad da textura                                                                                                                       |
| `sun.lineLength`       | não         | float, 0 a 1000                  | `3`              | Até onde cada linha se estende além do início, como múltiplo de `sun.size`. A linha esmaece até sumir no fim. As linhas acompanham a inclinação e a rotação do sol e esmaecem com a chuva, mas não no horizonte, então linhas longas podem subir acima do horizonte enquanto o sol está logo abaixo dele |
| `sun.lineWidth`        | não         | float, 0 a 10                    | `0.02`           | Largura total da linha como fração de `sun.size`                                                                                                                                                                                                                                                         |
| `sun.lineColor`        | não         | cor hex                          | `#40C0C0C0`      | Cor das linhas. Com 8 dígitos é ARGB e com 6 dígitos é totalmente opaca. O alfa define a intensidade no início da linha                                                                                                                                                                                  |
| `sun.tilt`             | não         | float, graus                     | `0`              | Quanto o sol fica afastado da trajetória, para o norte ou o sul, como `bodies[].tilt` num corpo                                                                                                                                                                                                          |
| `sun.roll`             | não         | float, graus                     | `0`              | Gira a imagem do sol em torno do próprio centro, no sentido horário                                                                                                                                                                                                                                      |
| `sun.spin`             | não         | float, graus por segundo         | `0`              | Continua girando a imagem, somado a `roll`. Negativo gira ao contrário                                                                                                                                                                                                                                   |
| `sun.flip`             | não         | `horizontal`, `vertical`, `both` | nenhum           | Espelha a imagem da esquerda para a direita, de cima para baixo ou ambos. Maiúsculas e minúsculas não importam. Um valor desconhecido é registrado no log e não espelha nada                                                                                                                             |
| `moon.texture`         | não         | caminho de textura               | a lua do vanilla | Uma folha com as oito fases da lua, quatro na largura e duas na altura. Sem ela, a lua do vanilla é desenhada                                                                                                                                                                                            |
| `moon.size`            | não         | float                            | `20`             | Metade da largura da lua a uma distância de 100. `0` a oculta. Com `bodies`, não é usado                                                                                                                                                                                                                 |
| `moon.tilt`            | não         | float, graus                     | `0`              | Quanto a lua vanilla fica afastada da trajetória, como `sun.tilt`. Ignorado com `bodies`                                                                                                                                                                                                                 |
| `moon.roll`            | não         | float, graus                     | `0`              | Gira a imagem da lua em torno do próprio centro, no sentido horário. Ignorado com `bodies`                                                                                                                                                                                                               |
| `moon.spin`            | não         | float, graus por segundo         | `0`              | Continua girando a imagem da lua, como `sun.spin`. Ignorado com `bodies`                                                                                                                                                                                                                                 |
| `moon.flip`            | não         | `horizontal`, `vertical`, `both` | nenhum           | Espelha a imagem da esquerda para a direita, de cima para baixo ou ambos. Maiúsculas e minúsculas não importam. Um valor desconhecido é registrado no log e não espelha nada. Ignorado com `bodies`                                                                                                      |
| `bodies[].texture`     | sim         | caminho de textura               |                  | A imagem do corpo                                                                                                                                                                                                                                                                                        |
| `bodies[].size`        | não         | float                            | `20`             | Metade da sua largura a uma distância de 100. A lua vanilla é `20`                                                                                                                                                                                                                                       |
| `bodies[].angle`       | não         | float, graus                     | `180`            | Quanto adiante, no caminho do sol, ele fica atrás do sol. `180` é onde está a lua vanilla. Com `followsTime` em `false`, é medido a partir do ponto diretamente acima, então `0` é o zênite e `90` o horizonte                                                                                           |
| `bodies[].tilt`        | não         | float, graus                     | `0`              | Quão afastado da trajetória do sol ele fica, para o norte ou o sul. `angle` corre ao longo da trajetória, `tilt` a atravessa                                                                                                                                                                             |
| `bodies[].followsTime` | não         | booleano                         | `true`           | `true`: ele gira junto com o sol. `false`: ele fica parado no céu em vez de girar junto com o sol                                                                                                                                                                                                        |
| `bodies[].gate`        | não         | nome de passagem                 | nenhum           | Esconde o corpo de cada jogador até que esta passagem esteja aberta para ele. Um nome que nenhuma passagem tem mostra o corpo e registra um erro                                                                                                                                                         |
| `bodies[].brightness`  | não         | float, 0 a 1                     | `moonBrightness` | Quão claro este corpo é desenhado, no lugar de `moonBrightness` e não multiplicado por ele. Se omitido, o corpo usa `moonBrightness`                                                                                                                                                                     |
| `bodies[].auraColor`   | não         | cor hex                          | nenhum           | Cor de um brilho ao redor do corpo, como [`sun.auraColor`](#o-renderizador-do-céu). Sem ele, não há brilho                                                                                                                                                                                               |
| `bodies[].auraSize`    | não         | float                            | `1.5`            | Raio do brilho como múltiplo de `bodies[].size`, como `sun.auraSize`. `0` o oculta. Sem efeito sem `bodies[].auraColor`                                                                                                                                                                                  |
| `bodies[].auraHorizon` | não         | float, graus                     | `0`              | Quando definido, o brilho some conforme a altura do corpo, como `sun.auraHorizon`. `0` mantém o brilho constante                                                                                                                                                                                         |
| `bodies[].lineCount`   | não         | int, 0 a 64                      | `0`              | Quantidade de linhas finas que irradiam do corpo, como `sun.lineCount`. `0` não desenha nenhuma                                                                                                                                                                                                          |
| `bodies[].lineStart`   | não         | float, 0 a 1000                  | `0.25`           | Onde as linhas começam, como múltiplo de `bodies[].size`, como `sun.lineStart`                                                                                                                                                                                                                           |
| `bodies[].lineLength`  | não         | float, 0 a 1000                  | `3`              | Até onde cada linha se estende além do início, como múltiplo de `bodies[].size`, como `sun.lineLength`. A linha esmaece até sumir no fim                                                                                                                                                                 |
| `bodies[].lineWidth`   | não         | float, 0 a 10                    | `0.02`           | Largura total da linha como fração de `bodies[].size`, como `sun.lineWidth`                                                                                                                                                                                                                              |
| `bodies[].lineColor`   | não         | cor hex                          | `#40C0C0C0`      | Cor das linhas, como `sun.lineColor`. Com 8 dígitos é ARGB e com 6 dígitos é totalmente opaca                                                                                                                                                                                                            |
| `bodies[].roll`        | não         | float, graus                     | `0`              | Gira a imagem em torno do próprio centro, no sentido horário                                                                                                                                                                                                                                             |
| `bodies[].spin`        | não         | float, graus por segundo         | `0`              | Continua girando a imagem, somado a `roll`. Negativo gira ao contrário                                                                                                                                                                                                                                   |
| `bodies[].flip`        | não         | `horizontal`, `vertical`, `both` | nenhum           | Espelha a imagem da esquerda para a direita, de cima para baixo ou ambos. Maiúsculas e minúsculas não importam. Um valor desconhecido é registrado no log e não espelha nada                                                                                                                             |
| `stars.count`          | não         | int                              | `1500`           | Quantas estrelas                                                                                                                                                                                                                                                                                         |
| `stars.size`           | não         | float                            | `0.15`           | A menor estrela; a maior é dois terços maior ainda                                                                                                                                                                                                                                                       |

### Neblina, luz, nuvens e calor

*dimensões*

Estas chaves ficam no bloco `sky` ao lado das mais antigas, que continuam funcionando como antes. Todas são desenhadas apenas no cliente, então um servidor dedicado as ignora e nenhum save muda.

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

`fogColor: "sample"` lê os blocos do topo em um quadrado de 33 por 33 blocos ao redor do jogador uma vez por segundo, ilumina suas cores de mapa conforme a hora do dia e as mistura com a cor do céu. A neblina se ajusta suavemente a cada nova amostra. `fogDensity` funciona com uma cor de neblina amostrada, uma definida ou nenhuma. Debaixo d'água, na lava e sob cegueira, a neblina vanilla permanece.

`lightSkyColor` e `lightBlockColor` tingem o mapa de luz, então todo bloco iluminado e todo mob assume a tonalidade. `skyFactor` escala quão brilhante a luz do dia parece, enquanto o nível de luz que o servidor conta para spawn e plantações permanece o mesmo.

Sem `cloudLayers`, `cloudSpeed` muda a velocidade da única camada vanilla em `cloudHeight`. Com `cloudLayers`, cada entrada é uma camada própria, e `cloudHeight`, `cloudSpeed` e `cloudColor` preenchem o que uma entrada omite. `renderClouds: false` ainda não desenha nenhuma.

`sunBrightness` e `moonBrightness` esmaecem o sol e a lua além do esmaecimento vanilla da chuva, no céu vanilla e no seu próprio, do [renderizador do céu](#o-renderizador-do-céu).

`fogDimsSky` faz a neblina espessa esconder o céu. O sol, a lua, os corpos e as estrelas do [seu próprio céu](#o-renderizador-do-céu), a [skybox e a aurora](#skybox-aurora-e-arco-íris), se apagam por `fogDimsSky` vezes a densidade da neblina em vigor, inclusive a de uma [janela de tempo](#o-bloco-time), e a skybox assume a cor da neblina conforme se apaga. O arco-íris não se apaga com ele.

`heat` estende uma ondulação de calor sobre a visão enquanto o jogador está em um bioma pelo menos tão quente quanto `minTemperature`. Um deserto é 2,0 e as planícies são 0,8. A ondulação surge e some gradualmente em alguns segundos e fica desligada debaixo d'água. Ela precisa de suporte a shaders da placa de vídeo e fica desligada enquanto outro shader de tela inteira, como a visão de espectador, está ativo.

`mode` define onde a ondulação aparece. `screen` distorce uma faixa fixa na parte inferior da tela, para onde quer que o jogador olhe. `world` acompanha o terreno: o que está a menos de `startDistance` blocos continua nítido, a ondulação vai aumentando em direção à borda distante da distância de renderização, onde a neblina se fecha, e o céu nunca é afetado, seja o jogador olhando para baixo, para a frente ou para cima.

| Chave                  | Obrigatória | Valor           | Padrão        | O que faz                                                                                              |
| ---------------------- | ----------- | --------------- | ------------- | ------------------------------------------------------------------------------------------------------ |
| `cloudLayers[].height` | não         | float           | `cloudHeight` | Onde a camada fica                                                                                     |
| `cloudLayers[].speed`  | não         | float           | `cloudSpeed`  | Com que velocidade ela deriva. `0` a mantém parada, um valor negativo a inverte                        |
| `cloudLayers[].color`  | não         | cor hex         | `cloudColor`  | Sua tonalidade                                                                                         |
| `heat.strength`        | não         | float, 0 a 1    | `0.1`         | Quão forte é a ondulação                                                                               |
| `heat.minTemperature`  | não         | float           | `1.5`         | A temperatura de bioma mais baixa que ondula                                                           |
| `heat.dayOnly`         | não         | booleano        | `true`        | `true`: a ondulação esmaece com a luz do dia e some à noite. `false`: ela não esmaece com a luz do dia |
| `heat.mode`            | não         | texto           | `screen`      | Onde a ondulação aparece, `screen` ou `world`                                                          |
| `heat.startDistance`   | não         | float           | `32`          | No modo `world`, a quantos blocos de distância a ondulação começa                                      |
| `fogDimsSky`           | não         | float, de 0 a 1 | `0`           | Quanto a neblina apaga o céu. `0` o deixa como está                                                    |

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

`darkness` remove a luz mínima que o jogo acrescenta em todo lugar, então uma caverna ou um cômodo sem tocha fica preto e só a luz dos blocos e a do céu aparecem. Sem a chave, a dimensão fica como sempre foi. Funciona nas dimensões do próprio RDPL e, por meio de um arquivo para uma [dimensão existente](#dimensões-existentes), no overworld, no Nether, no End e nas dimensões de outros mods; uma dimensão sem esse arquivo mantém a luz de sempre. É desenhada só no cliente, então o nível de luz que o servidor conta para o surgimento de mobs e para as plantações continua o mesmo.

`mode` decide o que acontece com a luz do céu à noite. `full` também a reduz a nada. `block` mantém a luz noturna do céu do vanilla e remove só o mínimo sob a luz dos blocos. `moon` define a luz noturna do céu pela lua: `moonLight` traz cinco valores para 0, 25, 50, 75 e 100% de lua visível, de `0` (preto) a `1` (claro como o dia), então com `0` a lua nova é escuridão total.

No Nether, `darkness` também remove o mínimo de luz próprio dele, que é mais alto, a não ser que o arquivo defina `ambientLight`, que então decide. No End, o brilho uniforme, que clareia tudo um pouco, continua; com `endGlow` em `false`, ele também some. A visão noturna continua iluminando o escuro.

`grayNight`, nos modos `block` e `moon`, desenha em cinza os lugares iluminados pelo céu em vez do leve azul da noite do vanilla; no modo `block`, também os clareia um pouco. No modo `full`, o mesmo cinza aparece enquanto o jogador tem visão noturna. `gamma` trava o ajuste de brilho nesse valor enquanto o jogador está na dimensão, e o controle deslizante das configurações de vídeo o mostra e não se move.

| Chave                | Obrigatória | Valor                    | Padrão                           | O que faz                                                                                                 |
| -------------------- | ----------- | ------------------------ | -------------------------------- | --------------------------------------------------------------------------------------------------------- |
| `darkness.mode`      | não         | texto                    | `full`                           | `full`, `block` ou `moon`, como descrito acima                                                            |
| `darkness.moonLight` | não         | lista de 5 floats, 0 a 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | No modo `moon`, a luz noturna do céu com 0, 25, 50, 75 e 100% de lua                                      |
| `darkness.grayNight` | não         | booleano                 | `false`                          | `true`: luz noturna do céu cinza nos modos `block` e `moon`. `false`: a luz do céu não fica cinza à noite |
| `darkness.endGlow`   | não         | booleano                 | `true`                           | `true`: no End, mantém o brilho uniforme. `false`: o remove                                               |
| `darkness.gamma`     | não         | float, 0 a 1             | nenhum                           | Trava o ajuste de brilho nesta dimensão                                                                   |

### Neve, fluidos, estrelas e raios

*dimensões*

Estas chaves também ficam no bloco `sky` e também são desenhadas apenas no cliente.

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

`birchTint` multiplica à parte a cor das folhas de bétula. Se faltar, as folhas de bétula usam `foliageTint` como as demais.

`grassTint` multiplica a cor da grama, da grama alta, das samambaias e da cana-de-açúcar, e `foliageTint` a das folhas e das trepadeiras. A cor própria do bioma continua aparecendo, e as duas chaves funcionam dentro do `sky` de um ambiente, que é como uma estação muda as plantas. Itens na mão e nos menus mantêm suas cores.

`snowColor` tinge as camadas de neve e os blocos de neve no chão. O `snowColor` próprio de um bioma tem prioridade sobre o da dimensão, e as cores se misturam nas bordas entre biomas, como acontece com a grama.

`waterFogColor` e `lavaFogColor` substituem a cor da neblina que a câmera vê debaixo d'água ou dentro da lava. A noite, a profundidade e a visão noturna continuam escurecendo ou clareando essa cor, como fazem com a cor vanilla.

Nesta versão, `waterFogColor` substitui em toda a dimensão o `water_fog_color` que cada bioma traz nos seus `effects`. Sem a chave, o `water_fog_color` de um JSON de bioma vanilla funciona normalmente.

`starColor` tinge as estrelas, no céu vanilla e no seu próprio, do [renderizador do céu](#o-renderizador-do-céu). `starTwinkle` faz as estrelas cintilarem: elas se dividem em oito grupos que escurecem e clareiam cada um no seu ritmo, e o valor diz o quanto escurecem; com `1`, um grupo some por completo no ponto mais baixo.

`lightningColor` tinge os raios.

| Chave            | Obrigatória | Valor                               | Padrão        | O que faz                                                                                                        |
| ---------------- | ----------- | ----------------------------------- | ------------- | ---------------------------------------------------------------------------------------------------------------- |
| `snowColor`      | não         | cor hex                             | branco        | Tonalidade das camadas e dos blocos de neve                                                                      |
| `waterFogColor`  | não         | cor hex                             | a do bioma    | Cor da neblina debaixo d'água                                                                                    |
| `lavaFogColor`   | não         | cor hex                             | `991A00`      | Cor da neblina na lava                                                                                           |
| `starColor`      | não         | cor hex                             | branco        | Tonalidade das estrelas                                                                                          |
| `starTwinkle`    | não         | float, 0 a 1                        | `0.0`         | O quanto as estrelas escurecem ao cintilar. `0` as mantém firmes                                                 |
| `grassTint`      | não         | cor hex                             | branco        | Multiplica a cor da grama, da grama alta, das samambaias e da cana-de-açúcar                                     |
| `foliageTint`    | não         | cor hex                             | branco        | Multiplica a cor das folhas e das trepadeiras                                                                    |
| `birchTint`      | não         | cor hex                             | `foliageTint` | Multiplica a cor das folhas de bétula                                                                            |
| `tintMode`       | não         | `multiply`, `overlay` ou `absolute` | `multiply`    | Como as três tonalidades da planta se combinam com a cor própria dela: multiplicando, sobrepondo ou substituindo |
| `lightningColor` | não         | cor hex                             | `737380`      | Tonalidade dos raios                                                                                             |

### Skybox, aurora e arco-íris

*dimensões*

Essas chaves também ficam no bloco `sky`, e também são desenhadas só no cliente.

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

`skybox` pinta suas próprias imagens no céu, atrás do brilho do amanhecer, do sol, da lua e das estrelas. Informe as seis faces de um cubo como caminhos de textura completos, dispostas como o cubo aberto: `up` encosta na borda de cima de `north`, `down` na borda de baixo, `west` fica à esquerda e `east` à direita, com `south` depois de `east`. Ou informe só `panorama`, uma imagem 2:1 que envolve o céu inteiro: a borda esquerda aponta para o norte e ela segue no sentido horário pelo leste, sul e oeste; a linha de cima fica bem no alto e a de baixo bem embaixo. Uma skybox sem uma das faces e sem panorama é deixada de fora, com um erro no log.

`aurora` pendura cortinas luminosas baixas sobre o céu do norte durante a noite. Elas ondulam devagar, surgem quando o sol se põe e somem de dia e na chuva. `color` é a cor na base delas e `topColor` aquela em que se apagam no alto.

`skybox.yaw` gira o skybox no sentido horário visto de cima, `skybox.pitch` o inclina em torno do eixo leste-oeste e `skybox.roll` em torno do eixo norte-sul, e `skybox.spin` o mantém girando em torno do próprio polo, depois de `pitch` e `roll`, em graus por segundo de tempo de jogo; um valor positivo o gira no sentido horário visto de cima, como `yaw`. Com `skybox.followsTime` definido como `true`, ele gira ao longo do dia junto com as estrelas. `aurora.yaw` gira as cortinas no sentido horário visto de cima. O arco-íris, o brilho do nascer e do pôr do sol e as estrelas não giram.

`rainbow` mostra um arco-íris do lado oposto ao sol quando a chuva para durante o dia. Ele se apaga nos dois minutos seguintes ao fim da chuva, e uma nova pancada o desfaz.

Skybox, aurora e arco-íris podem, cada um, esperar pela pesquisa, como um [corpo](#o-renderizador-do-céu) pode. Dê a eles `gate`, o nome de uma [passagem](#passagens), e eles só aparecem quando essa passagem estiver aberta para o jogador. Para o arco-íris, escreva um objeto no lugar de `true`.

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

Nenhuma chave vanilla dá a uma dimensão suas próprias imagens de céu, uma aurora ou um arco-íris, então essas chaves funcionam igual em todas as versões.

```json
{
  "sky": {
    "skybox": { "panorama": "mypack:textures/sky/panorama.png" }
  }
}
```

| Chave                | Obrigatória | Valor                            | Padrão   | O que faz                                                                                                                                                                                   |
| -------------------- | ----------- | -------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | não         | caminho de textura               | nenhum   | Uma face do cubo: `up`, `down`, `north`, `east`, `south` ou `west`. As seis são necessárias                                                                                                 |
| `skybox.panorama`    | não         | caminho de textura               | nenhum   | Uma imagem que envolve o céu inteiro, no lugar das faces                                                                                                                                    |
| `skybox.yaw`         | não         | float, graus                     | `0`      | Gira o skybox no sentido horário visto de cima                                                                                                                                              |
| `skybox.pitch`       | não         | float, graus                     | `0`      | Inclina o skybox em torno do eixo leste-oeste                                                                                                                                               |
| `skybox.roll`        | não         | float, graus                     | `0`      | Inclina o skybox em torno do eixo norte-sul                                                                                                                                                 |
| `skybox.spin`        | não         | float, graus por segundo         | `0`      | Continua girando o skybox em torno do próprio polo, depois de `pitch` e `roll`                                                                                                              |
| `skybox.flip`        | não         | `horizontal`, `vertical`, `both` | nenhum   | Espelha cada face ou o panorama da esquerda para a direita, de cima para baixo ou ambos. Maiúsculas e minúsculas não importam. Um valor desconhecido é registrado no log e não espelha nada |
| `skybox.followsTime` | não         | booleano                         | `false`  | `true`: a skybox gira ao longo do dia junto com as estrelas. `false`: ela não gira                                                                                                          |
| `aurora.color`       | não         | cor hex                          | `40FF90` | Cor na base das cortinas                                                                                                                                                                    |
| `aurora.topColor`    | não         | cor hex                          | `8040FF` | Cor no alto, onde as cortinas se apagam                                                                                                                                                     |
| `aurora.yaw`         | não         | float, graus                     | `0`      | Gira as cortinas no sentido horário visto de cima. `0` é o norte                                                                                                                            |
| `rainbow`            | não         | booleano ou objeto               | `false`  | `true` ou um objeto: mostra um arco-íris depois da chuva. `false`: nenhum arco-íris                                                                                                         |
| `skybox.gate`        | não         | nome de passagem                 | nenhum   | Oculta a skybox de cada jogador até que esta passagem esteja aberta para ele. Um nome que nenhuma passagem tem a mostra e registra um erro                                                  |
| `aurora.gate`        | não         | nome de passagem                 | nenhum   | O mesmo para a aurora                                                                                                                                                                       |
| `rainbow.gate`       | não         | nome de passagem                 | nenhum   | O mesmo para o arco-íris                                                                                                                                                                    |

### O bloco `physics`

*dimensões*

| Chave          | Obrigatória | Valor             | Padrão          | O que faz                                                                            |
| -------------- | ----------- | ----------------- | --------------- | ------------------------------------------------------------------------------------ |
| `gravity`      | não         | float, acima de 0 | `1.0`           | Aceleração de queda aqui, como multiplicador do vanilla. `0.17` é a gravidade da Lua |
| `fallDamage`   | não         | float, acima de 0 | `1.0`           | Dano de queda aqui, como multiplicador                                               |
| `arrowGravity` | não         | float, acima de 0 | segue `gravity` | Com que rapidez as flechas caem aqui, como multiplicador                             |

São os mesmos multiplicadores que as chaves de modelo de mundo `worldGravity` e `worldFallDamage`, definidos na dimensão. Uma linha `dimension=value` do modelo de mundo para esta dimensão ainda vence; um valor simples do modelo de mundo cobre apenas as dimensões que não definem nada por conta própria.

### Dano por escuridão

*dimensões*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 }
}
```

Um jogador parado onde a luz está igual ou abaixo de `brightness` leva `damage` a cada `interval` ticks. Jogadores no modo criativo ou espectador ficam de fora, e todos ficam de fora quando o mod Grue está instalado. Aí o Grue caça no escuro; acrescente o id da dimensão à lista de permissões do Grue. `brightness` é a luz em que o jogador está, de 0 a 1: com `ambientLight` em `0`, `0.05` equivale a cerca de nível de luz 2 ou menos. O dano ignora a armadura, e só o servidor o calcula, então os jogadores sem o mod também o sofrem.

| Chave                    | Obrigatória | Valor                            | Padrão | O que faz                                                                                                                                                                  |
| ------------------------ | ----------- | -------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `darkDamage.damage`      | não         | float, acima de 0                | `2.0`  | Vida tirada por golpe. `2.0` é um coração                                                                                                                                  |
| `darkDamage.interval`    | não         | int, ticks, 1 ou mais            | `100`  | Ticks entre um golpe e outro. `100` são 5 segundos                                                                                                                         |
| `darkDamage.brightness`  | não         | float, de 0 a 1                  | `0.05` | Fere nesta luz ou em uma mais escura                                                                                                                                       |
| `darkDamage.immunity`    | não         | nome de poção                    | nenhum | Um jogador com este efeito não recebe dano de escuridão. Igual ao `immunity` de [exposição](05-creatures-and-hazards.md#exposições)                                        |
| `darkDamage.immuneItems` | não         | lista de nomes de item           | nenhum | Um jogador que use ou segure qualquer um destes (slots de armadura, as duas mãos e os slots de Curios) não recebe dano de escuridão. Um nome também pode ser `#tag` ou `*` |
| `darkDamage.immuneTeams` | não         | lista de nomes de time do placar | nenhum | Membros destes times não recebem dano de escuridão                                                                                                                         |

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

Uma estrela pode levar luz com `lightBlock`, como em `{ "type": "star", "item": "mypack:fallen_star", "lightBlock": "mypack:star_light" }`: cerca de duas vezes por segundo, enquanto uma estrela caída deste evento está no chão ou caindo na dimensão, esse bloco é posto na célula de ar onde ela está, e é removido assim que a estrela se move ou é pega. Faça de `lightBlock` um bloco invisível com um nível de `light` e sem colisão (`opaque` e `fullCube` false, `lightOpacity` 0, `bounds` pequenos). O jogo só lembra das células iluminadas enquanto está rodando, então depois de reiniciar um bloco de luz que sobrou fica até algo o remover; dê ao bloco um `randomTick` (uma chave de bloco) que o transforme em `minecraft:air` (por exemplo com `chance` `0.5`) para ele sumir sozinho. Um meteoro não precisa dessa chave, pois o `block` que cai pode ser um bloco com nível de `light`.

`afterVisit` troca a chance depois que qualquer jogador esteve na dimensão citada, em qualquer momento desde o começo do mundo: a dimensão é um nome ou id como nas listas `dimensions`, e a `chance` dela aceita as mesmas duas formas da do evento (um número, ou `day` e `night`); se omitida, fica a do evento. Até lá vale a `chance` do próprio evento.

A cada minuto, cada jogador tem uma `chance` de ver uma estrela cadente: um item do tipo `item` aparece a 16 a 48 blocos de distância, `height` blocos acima dele, e cai até o chão com um rastro de partículas, onde qualquer um pode pegá-lo. Estrelas são itens comuns caídos e o rastro são partículas comuns, então jogadores sem o mod também as veem. A rolagem é feita para cada jogador da dimensão, e só enquanto a dimensão (ou o seu [ambiente](#ambientes)) lista o evento. A estrela cadente é um item normal, então é salva com o mundo como qualquer outro drop; depois de um reinício ela continua onde caiu, mas sem rastro.

Um meteoro é um bloco que cai riscando o céu e atinge o chão: ele explode, deixa uma estrutura e pode trazer criaturas consigo. Ele cai a até `radius` blocos do jogador para quem a rolagem foi feita. Se esse ponto estiver fora de terreno carregado, o meteoro espera e atinge na primeira vez em que o ponto for carregado, então meteoros também caem onde ninguém está; `locateAs` torna cada meteoro localizável com `/rdplserver locate <nome>`, inclusive os que estão esperando. `keepOff` impede que um segundo meteoro caia perto de um recente. Nenhum meteoro cai durante os primeiros `graceDays` dias do mundo. Um meteoro no ar quando o servidor para, ou quando a sua área é descarregada, é salvo com o mundo e continua caindo, com o seu rastro, quando a área é carregada de novo; o que ele faz no impacto é decidido quando é rolado. Meteoros são blocos que caem, partículas, explosões e texto de chat comuns, então jogadores sem o mod também os veem, desde que `block` seja um bloco do vanilla.

| Chave                               | Obrigatório | Valor                                             | Padrão                  | O que faz                                                                                                                         |
| ----------------------------------- | ----------- | ------------------------------------------------- | ----------------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `skyEvents[].type`                  | sim         | `star`, `meteor`                                  | nenhum                  | O tipo do evento. Entradas de outro tipo são ignoradas                                                                            |
| `skyEvents[].item`                  | sim         | id de item                                        | nenhum                  | O item que cai. Só estrelas                                                                                                       |
| `skyEvents[].chance`                | não         | float, 0 a 1, ou { "day": float, "night": float } | `0.3`                   | Chance por jogador a cada vez. `1` é sempre. A forma com objeto dá uma chance de dia e outra de noite                             |
| `skyEvents[].per`                   | não         | `player_minute`                                   | `player_minute`         | Com que frequência a chance é rolada: uma vez por minuto para cada jogador                                                        |
| `skyEvents[].night`                 | não         | booleano                                          | `false`                 | `true` faz o evento acontecer só à noite (chance de dia igual a 0)                                                                |
| `skyEvents[].height`                | não         | `[min, max]`, 1 a 256                             | `[32, 64]`              | Blocos acima do jogador onde aparece uma estrela, ou acima do chão onde aparece um meteoro                                        |
| `skyEvents[].sound`                 | não         | id de som                                         | nenhum                  | Som tocado perto do jogador quando uma estrela cai, ou onde um meteoro atinge                                                     |
| `skyEvents[].trail`                 | não         | nome de partícula                                 | nenhum                  | Partícula deixada ao longo da queda, como `firework`                                                                              |
| `skyEvents[].lightBlock`            | não         | id de bloco                                       | nenhum                  | Só estrelas. Um bloco posto, para dar luz, na célula de ar onde uma estrela está ou cai, e removido quando ela se move ou some    |
| `skyEvents[].afterVisit.dimension`  | não         | nome ou id de dimensão                            | nenhum                  | Depois que qualquer jogador visitou esta dimensão, `afterVisit.chance` substitui `chance`. Obrigatório quando `afterVisit` é dado |
| `skyEvents[].afterVisit.chance`     | não         | float, 0 a 1, ou { "day": float, "night": float } | a do evento             | A chance usada depois da visita. `night` em `true` no evento continua zerando o valor do dia                                      |
| `skyEvents[].graceDays`             | não         | número inteiro, 0 ou mais                         | `0`                     | Só meteoros. Dias no início do mundo em que nenhum meteoro cai                                                                    |
| `skyEvents[].radius`                | não         | número inteiro, 0 a 100000                        | `128`                   | Só meteoros. Blocos a partir do jogador onde o meteoro pode cair                                                                  |
| `skyEvents[].block`                 | não         | id de bloco                                       | `minecraft:magma_block` | Só meteoros. O bloco que cai                                                                                                      |
| `skyEvents[].keepOff.chunks`        | não         | número inteiro                                    | `0`                     | Só meteoros. Nenhum outro meteoro cai a até esta quantidade de chunks deste. `0` desliga                                          |
| `skyEvents[].keepOff.ticks`         | não         | número inteiro                                    | `0`                     | Só meteoros. Por quanto tempo `keepOff.chunks` vale, em ticks                                                                     |
| `skyEvents[].structures`            | não         | array de objetos                                  | nenhum                  | Só meteoros. Estruturas deixadas no impacto, uma escolhida por peso, centralizada no ponto de impacto                             |
| `skyEvents[].structures[].template` | sim         | id de template de estrutura                       | nenhum                  | A estrutura                                                                                                                       |
| `skyEvents[].structures[].weight`   | não         | número inteiro, 1 ou mais                         | `1`                     | Quão provável é ser escolhida                                                                                                     |
| `skyEvents[].explosion`             | não         | float, 0 a 16                                     | `0`                     | Só meteoros. Força da explosão no impacto (TNT é 4). `0` não tem explosão                                                         |
| `skyEvents[].summons`               | não         | array de objetos                                  | nenhum                  | Só meteoros. Criaturas que aparecem no impacto                                                                                    |
| `skyEvents[].summons[].entity`      | sim         | id de entidade                                    | nenhum                  | A criatura                                                                                                                        |
| `skyEvents[].summons[].min`         | não         | número inteiro, 0 a 64                            | `1`                     | O menor número que aparece                                                                                                        |
| `skyEvents[].summons[].max`         | não         | número inteiro, 0 a 64                            | `min`                   | O maior número que aparece                                                                                                        |
| `skyEvents[].message`               | não         | texto                                             | nenhum                  | Só meteoros. Linha de chat enviada a todos os jogadores da dimensão no impacto                                                    |
| `skyEvents[].locateAs`              | não         | nome                                              | nenhum                  | Só meteoros. Nome sob o qual `/rdplserver locate` encontra o meteoro                                                              |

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

`windows` muda algumas chaves de `sky` e `weather` durante uma parte de cada dia: aqui neblina à noite, uma neblina mais leve e um sol vermelho enevoado perto do amanhecer, e chuva só à noite. `from` e `to` são horas do dia na escala habitual de 24000 ticks, em que 0 é o nascer do sol, 6000 o meio-dia, 12000 o pôr do sol e 18000 a meia-noite, e se esticam com `dayLength`, então 13000 fica sempre logo depois do pôr do sol. Uma janela cujo `from` é maior que o `to` atravessa a meia-noite. Onde as janelas se sobrepõem, vale a primeira da lista. Com `fixedTime` a hora do dia nunca avança, então uma janela ou sempre se aplica, ou nunca.

As mudanças de neblina e de sol aparecem e somem aos poucos, em um ou dois segundos, quando uma janela começa e termina. Fora de todas as janelas, valem as chaves da própria dimensão.

| Chave                             | Obrigatória | Valor               | Padrão        | O que faz                                                                                                        |
| --------------------------------- | ----------- | ------------------- | ------------- | ---------------------------------------------------------------------------------------------------------------- |
| `dayLength`                       | não         | int, ticks          | `24000`       | Quanto dura um dia e uma noite aqui. A fase da lua ainda completa um ciclo a cada 24000 ticks                    |
| `windows[].from`                  | sim         | int, 0 a 24000      |               | Hora do dia em que a janela começa                                                                               |
| `windows[].to`                    | sim         | int, 0 a 24000      |               | Hora do dia em que termina                                                                                       |
| `windows[].sky.fogDensity`        | não         | float, 0 a 1        | o da dimensão | [`fogDensity`](#o-bloco-sky) durante a janela                                                                    |
| `windows[].sky.fogColor`          | não         | cor hex ou `sample` | o da dimensão | [`fogColor`](#o-bloco-sky) durante a janela                                                                      |
| `windows[].sky.sun.color`         | não         | cor hex             | o da dimensão | [`sun.color`](#o-renderizador-do-céu) durante a janela                                                           |
| `windows[].sky.sun.auraColor`     | não         | cor hex             | o da dimensão | [`sun.auraColor`](#o-renderizador-do-céu) durante a janela                                                       |
| `windows[].weather.precipitation` | não         | `false`             | o da dimensão | `false`: a chuva e as tempestades se dissipam e não voltam enquanto durar a janela                               |
| `windows[].weather.alwaysRain`    | não         | booleano            | o da dimensão | `true`: [`alwaysRain`](#o-bloco-weather) vale durante a janela. `false`: vale a configuração própria da dimensão |

Qualquer outra chave numa janela é ignorada com um erro no log, assim como `precipitation: true` ou `alwaysRain: true` numa dimensão cuja `precipitation` está em `false`.

### O bloco `weather`

*dimensões*

| Chave                   | Obrigatória | Valor                   | Padrão                   | O que faz                                                                                                                                                                                                                                   |
| ----------------------- | ----------- | ----------------------- | ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | não         | booleano                | `true`                   | `true`: chove, neva e há tempestades aqui. `false`: nunca chove, neva nem há tempestade aqui                                                                                                                                                |
| `lightning`             | não         | booleano                | `true`                   | `true`: chuva e tempestades vêm com raios. `false`: chuva e tempestades vêm sem raios                                                                                                                                                       |
| `snow`                  | não         | booleano                | `true`                   | `true`: a neve se acumula. `false`: a neve nunca se acumula                                                                                                                                                                                 |
| `freeze`                | não         | booleano                | `true`                   | `true`: a água congela. `false`: a água nunca congela                                                                                                                                                                                       |
| `alwaysRain`            | não         | booleano                | `false`                  | `true`: chove aqui o tempo todo, sem períodos de céu limpo, à frente de qualquer `cycle`. `false`: o `cycle` define o clima como de costume. Não é usado quando `precipitation` é `false`                                                   |
| `cycle.rainTicks`       | não         | int ou `[min, max]`     | `[1000, 4600]`           | Quanto dura uma pancada de chuva                                                                                                                                                                                                            |
| `cycle.clearTicks`      | não         | int ou `[min, max]`     | `[1000, 3000]`           | Quanto dura o período seco entre pancadas de chuva                                                                                                                                                                                          |
| `cycle.maxStrength`     | não         | float, acima de 0 até 1 | `0.6`                    | A intensidade máxima que uma pancada de chuva atinge. Cada pancada varia entre um quarto disso e o valor inteiro. Durante uma tempestade com trovões, a chuva ignora este valor e chega à força total                                       |
| `cycle.thunderTicks`    | não         | int ou `[min, max]`     | nenhum                   | Quanto dura uma tempestade com trovões. Sem ele, o ciclo nunca tem tempestade                                                                                                                                                               |
| `cycle.calmTicks`       | não         | int ou `[min, max]`     | `[12000, 180000]`        | Quanto dura a calmaria entre tempestades                                                                                                                                                                                                    |
| `cycle.thunderStrength` | não         | float, acima de 0 até 1 | `1`                      | Quão escura fica uma tempestade. Raios caem apenas acima de `0.9`                                                                                                                                                                           |
| `rain.particle`         | não         | id de partícula         | `minecraft:rain`         | O que respinga onde a chuva cai                                                                                                                                                                                                             |
| `rain.sound`            | não         | nome de som             | `minecraft:weather.rain` | O som da chuva                                                                                                                                                                                                                              |
| `rain.volume`           | não         | float                   | `0.2`                    | Seu volume, reduzido pela metade quando a chuva cai sobre você                                                                                                                                                                              |
| `rain.interval`         | não         | int                     | `3`                      | Com que raridade o som toca; mais alto é mais esparso, `0` toca a cada oportunidade                                                                                                                                                         |
| `rain.color`            | não         | cor hex                 | `#FFFFFF`                | Tom da chuva que cai                                                                                                                                                                                                                        |
| `rain.snowColor`        | não         | cor hex                 | `#FFFFFF`                | Tom da neve que cai                                                                                                                                                                                                                         |
| `rain.colorMode`        | não         | `multiply` ou `solid`   | `multiply`               | Como `rain.color` se combina com a textura da chuva: `multiply` tinge os riscos cinza-azulados, então cores vivas saem escuras; `solid` desenha os riscos em `rain.color`, mantendo forma e transparência; a luz da noite ainda os escurece |
| `rain.angle`            | não         | float, 0 a 180          | `0`                      | Graus a partir da vertical para baixo: `90` sopra de lado, `180` sobe em linha reta. É desenhada inclinada em no máximo 75 graus                                                                                                            |
| `rain.heading`          | não         | float, graus            | `0`                      | Para onde sopra: `0` sul, `90` oeste, `180` norte, `270` leste                                                                                                                                                                              |
| `rain.splashColor`      | não         | cor hex                 | sem tonalidade           | Tonalidade dos respingos onde a chuva cai. Sem ela, ficam sem tonalidade                                                                                                                                                                    |
| `rain.splashUpward`     | não         | booleano                | `false`                  | `true`: a chuva que sobe (`angle` acima de `90`) continua respingando no chão e tocando o som. `false`: a chuva que sobe não respinga                                                                                                       |
| `wind.gust`             | não         | float, 0 a 90           | `15`                     | Graus que uma rajada soma a `angle` no auge, sem nunca passar da horizontal                                                                                                                                                                 |
| `wind.every`            | não         | int ou `[min, max]`     | `[200, 600]`             | Ticks de uma rajada até a seguinte                                                                                                                                                                                                          |
| `wind.swing`            | não         | float, 0 a 180          | `30`                     | Graus que uma rajada desvia `heading` para um dos lados                                                                                                                                                                                     |

Um bloco `wind` deixa a chuva com rajadas. De vez em quando, uma rajada a inclina até `gust` graus a mais e desvia sua direção até `swing` graus para um lado; ela cresce e se desfaz em até quatro segundos, e as rajadas vêm a cada `every` ticks. A chuva e a neve se inclinam junto, e as partículas de ambiente da dimensão derivam para onde a chuva se inclina, com ou sem rajadas. Um bloco `wind` sem bloco `rain` dá à chuva os valores padrão.

As outras dimensões compartilham a chuva do overworld. Um `cycle` dá a esta dimensão um clima próprio: as pancadas de chuva vêm e vão nos tempos acima, não importa o que o overworld esteja fazendo. Com `thunderTicks` ela também tem tempestades, em tempos próprios; uma tempestade que encontra uma pancada leva a pancada à força máxima, escurece o céu e, com `lightning` definido como `true`, traz raios. O `weatherCeiling` em um [modelo de mundo](#modelos-de-mundo) ainda limita a altura até onde a chuva chega. Uma [janela de tempo](#o-bloco-time) com `precipitation: false` limita a chuva ao resto do dia: uma pancada que já está caindo se dissipa em poucos segundos e o clima espera até a janela terminar, e uma com `alwaysRain` faz chover forte durante a sua parte do dia.

Um bloco `rain` muda a aparência e o som da chuva e da neve aqui, com ou sem `cycle`; sem ele, têm a aparência e o som do vanilla.

### O bloco `ambience`

*dimensões*

| Chave            | Obrigatória | Valor               | Padrão           | O que faz                                                                                                                                                                                                                |
| ---------------- | ----------- | ------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `music`          | não         | nome de som         | nenhum           | Música tocada aqui no lugar das faixas de sempre, no criativo também. Ao chegar, a faixa atual é cortada                                                                                                                 |
| `musicDelay`     | não         | int ou `[min, max]` | `[12000, 24000]` | Ticks de silêncio entre duas faixas                                                                                                                                                                                      |
| `loopSound`      | não         | nome de som         | nenhum           | Um som que toca em loop enquanto você está aqui, subindo ao chegar e sumindo ao sair                                                                                                                                     |
| `ambientSound`   | não         | nome de som         | nenhum           | Um som tocado de vez em quando, como o som adicional (additions) de um bioma                                                                                                                                             |
| `soundChance`    | não         | 0.0 a 1.0           | `0.0111`         | A chance por tick de `ambientSound` tocar                                                                                                                                                                                |
| `particle`       | não         | id de partícula     | nenhum           | Uma partícula flutuando no ar ao seu redor, como `minecraft:ash`, `minecraft:white_ash`, `minecraft:crimson_spore` ou `minecraft:dust`                                                                                   |
| `particleChance` | não         | 0.0 a 1.0           | `0.00625`        | Sua densidade, contada como nos biomas modernos: a cada tick cerca de 667 pontos num raio de 16 blocos e outros 667 num raio de 32 são tentados, e cada um que não é um bloco inteiro mostra a partícula com esta chance |
| `particleColor`  | não         | cor hex             | nenhum           | A cor de uma partícula que aceita uma: `minecraft:dust`, `minecraft:entity_effect` e `minecraft:ambient_entity_effect`                                                                                                   |

Um bloco `ambience` dá à dimensão música, sons e partículas flutuantes próprios. As chaves alimentam os próprios efeitos de bioma do jogo (música, loop ambiente, som adicional e partícula ambiente), então soam e aparecem como os de um bioma, e a opção “Partículas” as reduz do mesmo jeito. Uma chave definida aqui vale sobre todos os biomas da dimensão; se faltar, cada bioma mantém o seu, então um JSON de bioma vanilla com seus efeitos também funciona.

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

`environments` dá à dimensão outras aparências para trocar enquanto o jogo roda. Cada uma é um conjunto de chaves `sky` e `ambience` sobreposto às da dimensão: uma chave que ela deixa de fora mantém o valor da dimensão, um objeto como `sun` ou `aurora` se mescla com o da dimensão, e uma lista como `cloudLayers` ou `bodies` substitui a da dimensão. Definir `sun`, `moon`, `bodies` ou `stars` traz o [renderizador do céu](#o-renderizador-do-céu), e `renderSky`, `renderClouds` e `renderWeather` ligam e desligam os do vanilla. Um ambiente também pode dar [`windows` de tempo](#o-bloco-time), que vêm antes dos da dimensão onde se sobrepõem. Ele não pode mudar `dayLength` ali: um `time.dayLength` em um ambiente é ignorado com um erro no log, e `rules.dayLength`, abaixo, é a chave para isso.

`/rdplserver environment <dimension> <name>` passa a dimensão para um ambiente, e `default` devolve a aparência própria dela; `/rdplserver environment` lista cada dimensão que tem ambientes e o que cada uma está usando. O comando precisa do nível de permissão 2, então uma função pode executá-lo: o `runs` de uma [regra de carta](08-game-modes.md#cartas), um turno ou uma rodada de pontuação, uma invasão ou um bloco de comando podem mudar o céu assim, numa hora do dia, num dia, depois de um tempo de jogo ou em qualquer outro gatilho. A dimensão é indicada pelo seu id, como `minecraft:overworld` ou `mypack:mars`. O ambiente em uso é salvo com o mundo, então um reinício o mantém, e o servidor o envia a cada jogador ao entrar e a todos quando ele muda. As [janelas de horário](#o-bloco-time) continuam valendo por cima.

Um ambiente com `layered` em `true` não substitui o ambiente da dimensão inteira em uso, como uma estação: ele é ligado ao lado, como um com `biomes`, e cobre a dimensão inteira ou os `biomes` dele. As chaves que ele omite vêm do ambiente abaixo, então uma lua de sangue que dá só um `skyColor` mantém o tom da estação, e uma que dá só `crops` mantém os `saplings` da estação. `fade` é o número de ticks em que a densidade da neblina, a cor da neblina e a cor do sol entram aos poucos quando o ambiente liga e saem quando ele desliga; o padrão `0` muda tudo de uma vez.

Um ambiente com `biomes` vale só nesses biomas. `/rdplserver environment <dimension> <name>` o liga junto com o que a dimensão inteira usa, e `/rdplserver environment <dimension> <name> off` o desliga de novo; `off` no ambiente da dimensão inteira devolve a aparência própria dela. Vários podem estar ligados ao mesmo tempo, e onde os biomas deles se sobrepõem vence o último ligado. Um jogador que está em um desses biomas o vê, e no resto a dimensão fica como antes. Cada ambiente em uso é listado, salvo e enviado do mesmo jeito.

Um ambiente também pode ter um bloco `spawning`, que muda o surgimento natural na dimensão enquanto o ambiente estiver ligado. As chaves de taxa e de limite têm os nomes e os significados de [Spawn](09-control-1.md#spawn) e substituem os valores do mundo e dos biomas. `weights` ajusta a frequência com que um mob citado é escolhido: `10` o torna dez vezes mais provável e `0` o impede de aparecer sozinho. Com `biomes`, o bloco vale só ali, e onde vários ambientes se sobrepõem decide o que foi ligado por último, como no céu. Um limite conta o tipo de mob na dimensão inteira, como o vanilla faz, mas segura os novos surgimentos só onde o bloco vale. Uma chave que o bloco omite mantém o valor de sempre. Desligar o ambiente encerra tudo isso na hora: os mobs que já surgiram ficam. As taxas valem onde quer que valham as taxas de surgimento do mundo, inclusive para mobs de spawners; os limites e os pesos afetam só o surgimento natural, e ovos e comandos nunca são afetados.

Um ambiente também pode ter um bloco `growth`, que acelera ou desacelera o crescimento na dimensão enquanto o ambiente estiver ligado. `crops` abrange plantações, caules, cacau, fungo do Nether, cana-de-açúcar, cacto, flores de chorus e qualquer planta de mod que cresça pelo evento de plantações do Forge; `saplings` abrange mudas que crescem até virar árvores; `animals` abrange a rapidez com que os filhotes crescem; `breeding` abrange quanto tempo leva até os animais que acabaram de procriar poderem procriar de novo, e em `0` os animais alimentados deixam de ter filhotes. Cada um é um multiplicador de `0` a `100`: `1` é a velocidade de sempre, `0.5` metade, `2` o dobro e `0` a interrompe. Acima de 1, a planta recebe chances extras de crescer a cada vez que o jogo a escolhe para crescer, então luz, solo e água continuam valendo. Farinha de osso, alimentação e comandos nunca são afetados. Com `biomes`, o bloco vale só ali, e onde vários ambientes se sobrepõem decide o que foi ligado por último, como no céu. Uma chave omitida mantém a velocidade de sempre. Desligar o ambiente restaura a velocidade de sempre na hora; o que já cresceu permanece.

Dentro de `growth`, `byBlock` define a velocidade de um bloco de plantação ou de muda, ou de um grupo, no lugar do valor de `crops` ou `saplings`: um id de bloco como `minecraft:wheat`, ou `#` seguido de uma tag de bloco como `#minecraft:saplings`, com um número de `0` a `100`. Um id de bloco vence uma tag, e quando duas tags combinam, vence a que foi escrita primeiro. `tooltip` mostra a velocidade em uma semente, uma muda ou o item de uma plantação: `here` dá a do ambiente em que quem segura o item está, `year` acrescenta uma linha para cada estação da dimensão, e `off`, o padrão, não mostra nada. Precisa do mod no cliente, então com `vanillaClients` definido como `true` nada aparece. `waiver` aumenta a velocidade das plantas que têm um bloco da lista acima delas, como vidro sobre uma plantação de inverno: enquanto um dos `blocks` estiver a `within` blocos ou menos logo acima da planta, ela cresce a `scale` em vez da velocidade do ambiente, para os `kinds` indicados. Com `clear` definido como `true`, nenhum bloco entre a planta e o bloco da lista pode ser totalmente opaco, então um teto de lajes de pedra no meio encerra a exceção. Animais e reprodução nunca usam `byBlock` nem `waiver`.

`water` faz as plantas precisarem de um fluido da lista por perto: um bloco com um dos `fluids` (ids ou tags de fluido com `#`) dentro de `within` blocos na horizontal e `height` camadas acima e abaixo da planta conta, correndo ou só fonte conforme `flowing`, e blocos encharcados (waterlogged) também contam. Sem `blocks`, cobre plantações e caules, incluindo as plantações de pacote, e mudas, incluindo as mudas de pacote; cacto, cana-de-açúcar, verruga do Nether, coro, cacau e as plantas de outros mods só entram quando nomeados em `blocks`. `except` tira blocos de qualquer um dos dois. A velocidade é a da estação, de `byBlock` ou de `waiver`, vezes `scale` enquanto nenhuma água for encontrada; assim, um `scale` de `0` para o crescimento e `0.25` cresce a um quarto, e uma planta já parada não é procurada. `farmland` e `rain` contam uma terra agrícola hidratada e a chuva que cai como água; `waiver` levanta a exigência enquanto o `waiver` do ambiente vale, e `bonemeal` recusa farinha de ossos numa planta coberta sem água. Com `breaks` em `true`, uma planta coberta sem água se solta e larga o seu saque na próxima tentativa de crescimento, em vez de apenas parar de crescer; plantas sob uma exceção ou a chuva, ou em chunks não carregados, nunca são quebradas. Uma busca que chega a um chunk não carregado encontra água, então nada para nem quebra na borda da terra carregada. A RDPL nunca deixa as plantações vanilla encharcadas, então uma planta dentro d'água não conta como chave. As mudas do Dynamic Trees nunca são tocadas pelo crescimento nem por `breaks`; uma listada em `blocks` só é afetada por `bonemeal`. `tooltip` acrescenta uma linha de água às sementes e mudas.

Dentro de `growth`, `sneak` faz o agachar do jogador fazer crescer as plantas ao redor dele. Cada vez que um jogador começa a agachar no chão, cada planta a até `radius` blocos para os lados e até `height` blocos para cima ou para baixo tem `chance` de crescer, até `most` plantas, das mais próximas para as mais distantes. Com `mode` `bonemeal`, a planta cresce como se tivesse recebido farinha de ossos, independentemente da luz; com `tick`, ela recebe `ticks` ticks aleatórios (um por padrão), que ainda seguem a luz e as outras regras de crescimento e costumam movê-la menos. Com `mode` `auto`, uma planta que aceita farinha de ossos cresce assim, e qualquer outra planta que recebe ticks aleatórios (cana-de-açúcar, cacto, um caule maduro) recebe `ticks` ticks aleatórios, até 16, que também é quantos ticks aleatórios o modo `tick` dá. Sem `blocks`, as plantas são plantações, caules, cacau, verruga do nether e mudas, incluindo tudo que estiver nas tags `minecraft:crops` e `minecraft:saplings`; `blocks` substitui isso por uma lista de ids de bloco ou `#` seguido de uma tag de bloco, como `#minecraft:saplings`, e `except` lista blocos que nunca crescem, mesmo quando `blocks` ou o padrão os incluiriam. Uma planta cuja velocidade de crescimento neste ambiente é `0`, por `crops`, `saplings`, `byBlock` ou um `waiver`, não cresce com o agachar; outras velocidades não mudam isso. `hunger` faz cada agachar que fez algo crescer custar essa quantidade de pontos de comida, tirados direto do nível de comida; um agachar é ignorado enquanto o nível de comida do jogador estiver abaixo disso, e jogadores no criativo não pagam nada. `cooldown` é o menor número de ticks entre dois agachares de um mesmo jogador que contam, então segurar a tecla ou apertá-la rápido não faz crescer nada a mais. `particles` mostra a faísca de farinha de ossos em cada planta que cresceu, `sound` adiciona o som de farinha de ossos, e `gameModes` limita quais modos de jogo contam; espectadores nunca contam. `items` faz um agachar contar só enquanto o jogador segura um item correspondente em qualquer mão, sendo um id de item ou `#` seguido de uma tag de item, como `#minecraft:hoes`; `equipment` só conta enquanto cada slot listado tiver um item correspondente, e `enchantment` também exige que cada um desses itens tenha esse encantamento; `damage` tira essa durabilidade de cada um desses itens para cada planta que cresceu, e os itens de um jogador no criativo não perdem nada. `grass` permite que um jogador com um bloco de grama na mão secundária transforme terra na área em grama, com `chance`. `toggle` permite que cada jogador ligue e desligue o efeito para si com `/rdplserver sneak off` e `/rdplserver sneak on` (sem palavra nenhuma não muda nada); a escolha fica guardada, e o comando só informa que está desligado onde `toggle` não é `true`. `radius` pode chegar a 16, e uma caixa maior custa mais, então `most` ainda limita as plantas que crescem por agachar. Só funciona em um servidor ou em um servidor integrado, e um jogador falso (uma máquina agindo como jogador) nunca conta.

Um ambiente também pode ter um bloco `mobs`, que muda os mobs da dimensão enquanto o ambiente está ligado, por exemplo para um evento como uma lua de sangue. `entities` nomeia os mobs que ele muda, por id ou por tipo com `#monster`, `#creature`, `#ambient`, `#water_creature` ou `#skeleton`, e cobre todos os monstros quando fica de fora. `except` nomeia mobs que o bloco deixa em paz, na mesma forma, e só um mob que `entities` cobre é afetado por ele. `fireImmune` com `true` impede que os mobs peguem fogo, por luz solar, fogo ou lava, enquanto o ambiente estiver ligado. `mobs` também pode ser uma lista desses objetos, cada um com o seu próprio `entities`; um mob pega o primeiro objeto da lista que o cobre. `health`, `damage` e `speed` multiplicam a vida máxima do mob, o dano do seu ataque corpo a corpo e a sua velocidade de caminhada; a vida atual do mob acompanha o máximo. `equipment` dá a cada mob um item em um espaço que ele tenha vazio, com a chance de ele soltar o item ao morrer. O ambiente que um mob recebe é decidido onde ele está quando aparece ou é carregado, e de novo para cada mob carregado sempre que um ambiente é trocado, com `biomes` e sobreposições valendo como no céu. Um mob mantém a mudança enquanto esse ambiente continuar ligado, inclusive depois de reiniciar. Quando o ambiente é desligado, a vida, o dano e a velocidade voltam ao normal, e o equipamento que o ambiente deu some se o mob ainda o tiver. `effects` dá a cada mob efeitos de poção enquanto o ambiente estiver ligado, cada um com um `potion` (id) e um `amplifier` (0 é o nível I), sem partículas; um mob que já tem aquela poção mantém a sua, e mobs mortos-vivos não recebem regeneração nem veneno. Eles somem quando o ambiente é desligado. `effectPool` funciona como `effects`, mas cada mob recebe no máximo um efeito, escolhido ao acaso do pool, e a sua `chance` decide se o mob recebe algum. Com `vanish` como `true`, os mobs somem sem drops quando o ambiente é desligado, ou quando um mob é carregado depois de o ambiente ter terminado, como um despawn faria: um mob que nunca faz despawn, como um com nome dado por etiqueta ou um que pegou um item, fica e volta ao normal. `targets` lista ids de entidade que os mobs caçam enquanto o ambiente estiver ligado, incluindo `minecraft:player`, então um lobo com `"targets": ["minecraft:player"]` passa a atacar jogadores com olhos vermelhos. Só um mob que anda e tem um ataque próprio, como um lobo, aranha ou zumbi, age sobre isso, e um mob domesticado nunca age. Quando o ambiente é desligado, o mob desiste da caçada, e um lobo se acalma. Flechas, bolas de fogo e explosões mantêm o seu dano, e os jogadores nunca são alterados.

Um ambiente também pode levar um bloco `loot`, que troca uma tabela de saque por outra enquanto o ambiente está ativo: o que os mobs soltam, a pesca, as recompensas de avanços e os baús e carrinhos com baú que um mundo gera. Um baú é preenchido na primeira vez que é aberto, então o ambiente ativo nesse momento decide o que há nele. Uma tabela ligada a `minecraft:empty` não solta nada. Um bloco `trades` lista trocas na forma de [Trocas](04-crafting-loot-and-trade.md#trocas); um aldeão cuja profissão ele nomeia oferece essas trocas, até o nível dele, no lugar das próprias enquanto o ambiente está ativo, e recebe as próprias de volta quando é desativado. Cada aldeão guarda as duas: trocas feitas, ofertas esgotadas e reposições continuam de onde estavam quando o ambiente volta, mesmo após reiniciar. É preciso dar trocas de nível 1 para cada profissão listada, senão um aldeão novo dessa profissão não tem nada a oferecer. Comerciantes ambulantes nunca são alterados. Com `biomes` e sobreposições, como no céu.

Um ambiente também pode ter um bloco `rules`, que muda como o mundo funciona enquanto ele está ligado. `dayLength` estica o dia como [`time.dayLength`](#o-bloco-time), `weather` mantém o clima em `clear`, `rain` ou `thunder`, e `weatherSpeed` faz o clima da dimensão ir e vir mais rápido ou mais devagar, com `0` deixando como está; sem um `weather.cycle`, ele acelera o clima do overworld, que as outras dimensões compartilham. `difficulty` substitui aqui a dificuldade do mundo, antes de `worldDifficulty`, e `localDifficulty` define a dificuldade local, de `0` a `6.75`, que decide com que frequência os mobs nascem com armadura ou pegam itens. Com `sleep` em `false`, ninguém pode dormir e quem está dormindo acorda; `wakeAt` define a hora do dia em que uma noite de sono termina, o que só move o relógio no overworld, como o pulo da vanilla. `sleep`, `localDifficulty` e `snow` seguem `biomes` e as sobreposições como no céu; as outras chaves cobrem a dimensão inteira, então um ambiente com `biomes` que informe uma delas é registrado no log e a chave é ignorada. Desligar o ambiente restaura tudo na hora; o clima volta aos poucos em alguns segundos.

Dentro de `rules`, `snow` decide onde a neve se acumula e onde a água congela enquanto o ambiente está ligado. `place` e `freeze` aceitam cada um um de quatro valores. `default` mantém o `weather.snow` ou o `weather.freeze` da dimensão e o teste de bioma frio do vanilla. `biome` mantém o teste de bioma frio, mas ignora um `false` no bloco `weather` da dimensão. `any` deixa qualquer bioma receber neve ou gelo, por mais quente que seja, e também ignora esse `false`. `never` impede. A neve só cai com chuva, e a água congela até com o tempo limpo, como no vanilla; continuam necessários céu aberto, luz de bloco abaixo de 10 e um chão onde a neve possa ficar. Com `whenDry`, a neve também se acumula sem chuva, ao redor de cada jogador, na área onde o jogo atualiza os blocos, mais ou menos na velocidade com que a chuva a acumularia. `melt: always` derrete os blocos de `meltBlocks` no topo de cada coluna nessa mesma área, independentemente da luz ou do bioma. Uma camada de neve perde uma camada por vez, e o gelo vira água, ou some onde o `waterVaporizes` da dimensão é `true`. Qualquer outro bloco da lista, como `minecraft:snow_block`, é removido. `meltChance` é a chance de uma coluna verificada derreter: com `1`, uma coluna perto de um jogador derrete mais ou menos tão frequentemente quanto a chuva lhe acrescentaria uma camada, e o padrão é dezesseis vezes mais lento. Com `melt: always`, o `whenDry` não faz nada. Nada é salvo: quando o ambiente é desligado, o degelo para onde estiver, e o que já derreteu ou se assentou fica como está.

Um ambiente também pode levar um bloco `raids`, que muda as [invasões](08-game-modes.md#invasões) da dimensão enquanto ele está ativo. Com `every`, cada jogador mantém uma contagem dos ticks que passa onde o ambiente está ativo. Quando ela chega a `every`, uma das invasões nomeadas em `start` começa nele, como se ele levasse o seu `omen`: na vila em que ele está, ou ao redor dele quando a invasão tem `anywhere`. Se a invasão não puder começar ali, a contagem fica cheia e o relógio tenta de novo a cada segundo. Toda invasão que começa zera a contagem de todo jogador a até `reach` dela, então `every` é o menor tempo entre invasões. `waves` e `points` multiplicam o número de ondas e os pontos de toda invasão que começa sob o ambiente, inclusive a do `omen` e a de `/rdplserver raid`. Os dois são arredondados, e uma invasão sempre tem pelo menos uma onda; depois do fim da lista da própria invasão, a última onda vem de novo. Uma invasão mantém as ondas e os pontos com que começou, mesmo que o ambiente seja desligado, e eles são salvos com ela. Com `biomes`, o relógio é julgado onde o jogador está, e as ondas e os pontos no centro da invasão. Onde vários ambientes se sobrepõem, vale o que foi ligado por último. A contagem fica em pausa onde nenhum ambiente dá `every`, e é salva com o jogador, uma contagem por dimensão.

| Chave                                                  | Obrigatória  | Valor                                        | Padrão                                | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------------------------------------------ | ------------ | -------------------------------------------- | ------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | não          | objeto                                       | nenhum                                | Um ambiente. O nome é uma palavra só, qualquer uma menos `default`                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.biomes`                           | não          | lista de nomes de biomas                     | todos os biomas                       | Ids de bioma como `minecraft:desert`, ou `#tag` para uma tag de bioma como `#minecraft:is_ocean`. O ambiente passa a valer só nesses biomas                                                                                                                                                                                                                                                                                |
| `environments.<name>.layered`                          | não          | true ou false                                | `false`                               | `true`: ligado, o ambiente não toma o lugar da estação ou de outro ambiente da dimensão inteira em uso, ele fica por cima. Uma chave que ele omite, de `sky` ou `ambience`, de `growth` ou `spawning`, ou um bloco inteiro `mobs`, `loot`, `trades` ou `raids`, mantém o valor do ambiente de baixo. Ele cobre a dimensão inteira ou os `biomes` dele. As `rules` de um ambiente assim seguem as regras de um com `biomes` |
| `environments.<name>.fade`                             | não          | número inteiro de ticks, 0 a 1200            | `0`                                   | Ticks que o céu leva para entrar quando o ambiente liga e para sair quando desliga (um sobreposto ou de bioma muda aos poucos quando o jogador o vê começar ou terminar). A densidade e a cor da neblina e a cor do sol mudam aos poucos; toda outra chave do céu muda de uma vez. `0` muda de uma vez                                                                                                                     |
| `environments.<name>.sky`                              | não          | objeto                                       | nenhum                                | Chaves do [bloco `sky`](#o-bloco-sky), menos as que o mundo define uma vez ao carregar: `hasSkyLight`, `surfaceWorld`, `respawn`, `respawnDimension`, `spawning`, `nether`, `beds`, `waterVaporizes`, `groundLevel`, `movementFactor`, `fixedTime` e `ambientLight`                                                                                                                                                        |
| `environments.<name>.ambience`                         | não          | objeto                                       | nenhum                                | Chaves do [bloco `ambience`](#o-bloco-ambience)                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.time.windows`                     | não          | lista de objetos                             | nenhum                                | [Janelas de tempo](#o-bloco-time) adicionadas antes das da dimensão. Nenhuma outra chave de `time` pode ser dada aqui                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.spawning`                         | não          | objeto                                       | nenhum                                | As chaves de taxa e limite de [Spawn](09-control-1.md#spawn), mais `weights`                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.spawning.weights`                 | não          | objeto de id de entidade para multiplicador  | nenhum                                | Multiplica o peso desse mob em todas as listas de spawn em que ele está; `0` o impede de nascer naturalmente                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.spawning.minDistance`             | não          | número, 0 a 128                              | 24 do vanilla                         | A distância mínima em que um mob gerado pelo mundo pode aparecer de um jogador, em blocos                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth`                           | não          | objeto                                       | nenhum                                | Velocidades de `crops`, `saplings`, `animals` e `breeding`                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.crops`                     | não          | número de 0 a 100                            | `1`                                   | Velocidade de crescimento das plantações; `0` a interrompe                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.saplings`                  | não          | número de 0 a 100                            | `1`                                   | Velocidade de crescimento das mudas; `0` a interrompe                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.mushrooms`                 | não          | número, 0 a 100                              | `1`                                   | Quão rápido cogumelos pequenos se espalham; `0` para o processo                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.animals`                   | não          | número de 0 a 100                            | `1`                                   | Rapidez com que os filhotes crescem; `0` os mantém filhotes                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.breeding`                  | não          | número de 0 a 100                            | `1`                                   | Rapidez com que a espera depois de procriar termina; `0` interrompe a procriação                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.byBlock`                   | não          | objeto de id de bloco ou `#tag` para número  | nenhum                                | Velocidade de um bloco de plantação ou de muda, ou de um grupo, no lugar de `crops` ou `saplings`. Um id de bloco vence uma tag; entre duas tags, vence a escrita primeiro                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.tooltip`                   | não          | `"off"`, `"here"`, `"year"`                  | `"off"`                               | Mostra a velocidade em sementes, mudas e itens de plantação: `here` para o ambiente em que quem segura o item está, `year` acrescenta uma linha por estação                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.waiver`                    | não          | objeto                                       | nenhum                                | Substitui a velocidade de crescimento de uma planta enquanto um bloco da lista estiver acima dela                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.waiver.blocks`             | com `waiver` | lista de ids de bloco ou `#tag`              | nenhum                                | Os blocos que contam                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.waiver.within`             | não          | número inteiro de 1 a 64                     | `8`                                   | Quantos blocos acima da planta são procurados                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.waiver.scale`              | não          | número de 0 a 100                            | `1`                                   | A velocidade usada no lugar enquanto a exceção vale                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.waiver.kinds`              | não          | lista de `crops`, `saplings`                 | ambos                                 | Quais tipos a exceção abrange                                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.waiver.clear`              | não          | `true` ou `false`                            | `false`                               | `true` exige que nenhum bloco entre a planta e o bloco da lista seja totalmente opaco; `false` conta qualquer bloco que houver no meio                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water`                     | não          | objeto                                       | nenhum                                | Faz as plantações e mudas precisarem de um fluido da lista por perto para crescer na velocidade total                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.water.within`              | não          | número inteiro de 1 a 16                     | `4`                                   | Alcance horizontal da busca em blocos; 4 é o alcance da terra agrícola vanilla                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.water.fluids`              | não          | lista de ids de fluido ou `#tag`             | `["minecraft:water"]`                 | Fluidos que contam, como `minecraft:water`, `#minecraft:water` ou um fluido de pacote pelo id. Um fluido corrente conta como fonte. Lista sem entrada utilizável volta para a água                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.kinds`               | não          | lista de `crops`, `saplings`                 | ambos                                 | Quais tipos precisam de água                                                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.blocks`              | não          | lista de ids de bloco ou `#tag`              | nenhum                                | Quando indicado, só estes blocos precisam de água, no lugar do conjunto padrão                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.water.except`              | não          | lista de ids de bloco ou `#tag`              | nenhum                                | Blocos que nunca precisam de água                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.scale`               | não          | número de 0 a 1                              | `0`                                   | Multiplicador da velocidade enquanto não há água; `0` para o crescimento, `0.25` é um quarto                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.flowing`             | não          | `true` ou `false`                            | `true`                                | `true`: a água corrente conta também. `false`: conta só blocos de fonte; um bloco encharcado conta como fonte                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.height`              | não          | número inteiro de 0 a 4                      | `1`                                   | Camadas acima e abaixo da planta que são procuradas; `1` cobre uma vala no nível do solo                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.water.shape`               | não          | `"box"` ou `"diamond"`                       | `"box"`                               | `box` procura num quadrado em volta da planta; `diamond` mantém as células cujas distâncias nos dois eixos somam no máximo `within`                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.water.farmland`            | não          | `true` ou `false`                            | `false`                               | `true`: conta a terra agrícola hidratada sob a planta como água, sem busca, quando água é um dos fluidos. `false`: a terra agrícola não conta                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.rain`                | não          | `true` ou `false`                            | `false`                               | `true`: conta a chuva que cai sobre a planta como água. `false`: a chuva não conta                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.bonemeal`            | não          | `true` ou `false`                            | `false`                               | `true`: recusa a farinha de ossos numa planta coberta sem água, e a farinha não é gasta. `false`: a farinha de ossos funciona nela sem água, e é gasta como de costume                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.waiver`              | não          | `true` ou `false`                            | `false`                               | `true`: levanta a exigência de água onde o `waiver` do ambiente se aplica à planta. `false`: a exigência de água continua                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.breaks`              | não          | `true` ou `false`                            | `false`                               | `true`: faz uma planta coberta sem água se soltar e largar o seu saque na próxima tentativa de crescimento; um caule deixa a sua fruta. `false`: uma planta coberta sem água apenas não cresce                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak`                     | não          | objeto                                       | nenhum                                | Agachar faz crescer plantas próximas; todas as chaves abaixo são opcionais                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.chance`              | não          | número maior que 0, até 1                    | `0.25`                                | Chance de uma planta crescer por agachada                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.radius`              | não          | número inteiro de 1 a 16                     | `3`                                   | Blocos para cada lado do jogador                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.height`              | não          | número inteiro de 0 a 2                      | `1`                                   | Blocos acima e abaixo dos pés do jogador                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.blocks`              | não          | lista de ids de bloco ou `#nome`             | plantações e mudas                    | As plantas que crescem (`#nome` é uma tag de bloco)                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.except`              | não          | lista de ids de bloco ou `#nome`             | nenhum                                | Blocos que nunca crescem                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.mode`                | não          | `"bonemeal"`, `"tick"`, `"auto"`             | `"bonemeal"`                          | Crescimento com farinha de ossos, ticks aleatórios, ou farinha de ossos onde funciona e ticks aleatórios no resto                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.ticks`               | não          | número inteiro de 1 a 16                     | `1`                                   | Ticks aleatórios por planta nos modos `tick` e `auto`                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.hunger`              | não          | número de 0 a 20                             | `0`                                   | Pontos de comida que um agachar que fez algo crescer custa; abaixo disso o agachar é ignorado                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.cooldown`            | não          | número inteiro de 4 a 600                    | `10`                                  | Ticks entre dois agachares que contam                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.most`                | não          | número inteiro de 1 a 256                    | `64`                                  | Máximo de plantas que crescem por agachar                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.particles`           | não          | `true` ou `false`                            | `true`                                | `true`: faísca de farinha de ossos nas plantas que cresceram. `false`: sem faísca                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.sound`               | não          | `true` ou `false`                            | `false`                               | `true`: som de farinha de ossos nas plantas que cresceram. `false`: sem som                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.sneak.gameModes`           | não          | lista de `survival`, `creative`, `adventure` | os três                               | Modos de jogo em que o agachar conta                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.items`               | não          | lista de ids de item ou `#nome`              | nenhum                                | O agachar só conta enquanto um item correspondente estiver em uma das mãos (`#nome` é uma tag de item)                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak.equipment`           | não          | objeto de slot para id de item ou `#nome`    | nenhum                                | Cada slot listado (`head`, `chest`, `legs`, `feet`, `mainhand`, `offhand`) precisa ter um item correspondente                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.enchantment`         | não          | id de encantamento                           | nenhum                                | Cada item correspondente precisa ter esse encantamento                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak.damage`              | não          | número inteiro de 0 a 64                     | `0`                                   | Durabilidade tirada de cada item correspondente por planta que cresce                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.grass`               | não          | `true` ou `false`                            | `false`                               | `true`: com um bloco de grama na mão secundária, a terra na área vira grama. `false`: a terra não vira grama                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.sneak.toggle`              | não          | `true` ou `false`                            | `false`                               | `true`: jogadores podem ligar e desligar o efeito para si com `/rdplserver sneak`. `false`: jogadores não podem desligá-lo                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.mobs`                             | não          | objeto                                       | nenhum                                | Altera os mobs enquanto o ambiente está ligado                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.mobs.entities`                    | não          | lista de ids de entidade ou tipos            | `["#monster"]`                        | Ids como `minecraft:zombie`, ou `#monster`, `#creature`, `#ambient`, `#water_creature` ou `#skeleton`                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.except`                      | não          | lista de ids de entidade ou tipos            | nenhum                                | Mobs que o bloco não muda, mesmo que `entities` os cubra                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.fireImmune`                  | não          | true ou false                                | `false`                               | `true`: os mobs não pegam fogo enquanto o ambiente estiver ligado                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.health`                      | não          | número maior que 0                           | `1`                                   | Multiplica a vida máxima                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.damage`                      | não          | número de 0 ou mais                          | `1`                                   | Multiplica o dano do ataque corpo a corpo                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.speed`                       | não          | número de 0 ou mais                          | `1`                                   | Multiplica a velocidade de caminhada; `0` mantém o mob parado                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.equipment`                   | não          | objeto de slot para item                     | nenhum                                | Slots `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`; só um slot vazio é preenchido                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.equipment.<slot>.item`       | sim          | id do item                                   | nenhum                                | O item dado                                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | não          | número de 0 a 1                              | `0.085`                               | Chance de o item cair quando o mob morre                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.effects`                     | não          | lista de objetos                             | nenhum                                | Efeitos de poção que os mobs carregam enquanto o ambiente estiver ligado                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.vanish`                      | não          | true ou false                                | `false`                               | `true`: os mobs somem quando o ambiente termina, a menos que nunca façam despawn                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.mobs.targets`                     | não          | lista de ids de entidade                     | nenhum                                | Mobs, ou `minecraft:player`, que os mobs caçam enquanto o ambiente estiver ligado                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.mobs.effectPool`                  | não          | objeto                                       | nenhum                                | Dá a cada mob no máximo um efeito sorteado de `effects`, uma vez, quando o ambiente o alcança pela primeira vez; como `effects`, dura enquanto o ambiente durar, e um mob que já tem essa poção fica com a dele                                                                                                                                                                                                            |
| `environments.<name>.mobs.effectPool.chance`           | não          | número 0 a 1                                 | `1`                                   | A chance de um mob receber algum efeito do grupo. `0.45` deixa 55 por cento dos mobs sem nenhum                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.mobs.effectPool.effects`          | sim          | lista de objetos                             | nenhum                                | O grupo. Cada entrada aceita `potion` (obrigatório), `amplifier` (0 a 255, padrão `0`) e `weight` (número inteiro a partir de 1, padrão `1`); uma entrada é escolhida em proporção ao peso dela                                                                                                                                                                                                                            |
| `environments.<name>.loot`                             | não          | objeto de id de tabela para id de tabela     | nenhum                                | Troca cada tabela citada pela indicada enquanto o ambiente está ativo                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.trades`                           | não          | lista de trocas                              | nenhum                                | Entradas como em [Trocas](04-crafting-loot-and-trade.md#trocas); aldeões de uma profissão listada oferecem só estas, até o nível deles                                                                                                                                                                                                                                                                                     |
| `environments.<name>.trades[].profession`              | sim          | id da profissão                              | nenhum                                | Com `career`, `level`, `buy`, `buySecondary`, `sell` e `maxUses` como em [Trocas](04-crafting-loot-and-trade.md#trocas)                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules`                            | não          | objeto                                       | nenhum                                | Regras do mundo enquanto o ambiente está ligado                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.dayLength`                  | não          | inteiro maior que 0                          | própria                               | Duração de um dia, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.rules.weather`                    | não          | `clear`, `rain`, `thunder`                   | nenhum                                | Mantém o clima, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.weatherSpeed`               | não          | número de 0 a 100                            | `1`                                   | Velocidade com que o clima muda, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.thunderSpeed`               | não          | número, 0 a 100                              | `1`                                   | Quão rápido a calmaria entre as tempestades acaba; `0` não inicia nenhuma; só para a dimensão inteira, então por estação em um ambiente de estação sem `biomes`                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.difficulty`                 | não          | `peaceful`…`hard`                            | nenhum                                | Dificuldade, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.localDifficulty`            | não          | número de 0 a 6.75                           | do vanilla                            | Dificuldade local                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.sleep`                      | não          | booleano                                     | `true`                                | `true`: jogadores podem dormir. `false`: ninguém consegue dormir                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.wakeAt`                     | não          | inteiro de 0 a 23999                         | `0`                                   | Hora do dia em que o sono termina, só para a dimensão inteira                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.rules.gameRules`                  | não          | objeto de regra de jogo para valor           | nenhum                                | Regras de jogo enquanto o ambiente estiver ligado, só para a dimensão inteira; uma mudança salva de `/gamerule` feita por um op prevalece                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.daylight`                   | não          | número, 0 a 1                                | `1`                                   | Escala o brilho do sol como o servidor o avalia; `0` faz o dia contar como noite para mobs, camas e sensores, só para a dimensão inteira                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.rain`                       | não          | `default`, `never`, `always`                 | `default`                             | Onde chove enquanto o ambiente está ligado; segue `biomes`. `never`: aqui não cai chuva. `always`: quando chove no mundo, chove aqui também, em qualquer bioma e nunca como neve. O clima em si não muda                                                                                                                                                                                                                   |
| `environments.<name>.rules.snow`                       | não          | objeto                                       | nenhum                                | Neve e gelo enquanto o ambiente está ligado; segue `biomes`                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.snow.place`                 | não          | `default`, `biome`, `any`, `never`           | `default`                             | Onde a neve se acumula: como a dimensão diz, só pelo teste de bioma frio, em todo bioma ou em nenhum                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.snow.freeze`                | não          | `default`, `biome`, `any`, `never`           | `default`                             | O mesmo para a água que congela                                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.snow.whenDry`               | não          | booleano                                     | `false`                               | `true`: a neve também se acumula sem chuva, ao redor dos jogadores. `false`: a neve se acumula só com chuva                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.rules.snow.melt`                  | não          | `never`, `always`, `warm`                    | `never`                               | `always` derrete os `meltBlocks` ao redor dos jogadores, independentemente da luz ou do bioma. `warm` só os derrete onde a temperatura, contando a altura e `chill`, é de pelo menos 0.15, então os picos altos mantêm a neve                                                                                                                                                                                              |
| `environments.<name>.rules.snow.meltChance`            | não          | número acima de 0, até 1                     | `0.0625`                              | Quão provável é uma coluna verificada derreter                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.rules.snow.meltArea`              | não          | `players`, `loaded`                          | `players`                             | `players` derrete ao redor dos jogadores; `loaded` derrete em todo chunk carregado                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.rules.snow.meltBlocks`            | não          | lista de IDs de bloco                        | `["minecraft:snow", "minecraft:ice"]` | O que derrete: uma camada de neve perde uma camada, o gelo vira água (nada com `waterVaporizes`), qualquer outro bloco é removido                                                                                                                                                                                                                                                                                          |
| `environments.<name>.raids`                            | não          | objeto                                       | nenhum                                | Muda as invasões: `every`, `start`, `waves` e `points`                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.raids.every`                      | não          | inteiro maior que 0                          | nenhum                                | Ticks que um jogador passa aqui antes de uma invasão começar nele. Exige `start`                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.raids.start`                      | com `every`  | id de invasão ou lista de ids                | nenhum                                | A invasão que o relógio inicia, ou as invasões entre as quais ele escolhe ao acaso                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.raids.waves`                      | não          | número maior que 0, até 100                  | `1`                                   | Multiplica quantas ondas uma invasão envia                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.raids.points`                     | não          | número de 0 a 100                            | `1`                                   | Multiplica os pontos que uma invasão vencida paga                                                                                                                                                                                                                                                                                                                                                                          |

Qualquer outra chave num ambiente, ou uma das chaves `sky` acima, é ignorada com um erro no log. Um mundo salvo com um ambiente que o pacote não nomeia mais volta à aparência própria da dimensão.

### Estações

*dimensões*

Uma estação é um ambiente, e `seasons` liga e desliga os ambientes da dimensão em um ciclo anual.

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

Cada entrada de `order` nomeia um ambiente, ou uma lista de nomes para alternar juntos, e as entradas se revezam, cada uma por `days` dias, antes de o ciclo recomeçar. Uma lista só pode ter um ambiente que cubra a dimensão inteira; os demais precisam de `biomes`, como `autumnlocal` acima. O bloco `environments` precisa estar no mesmo arquivo de dimensão.

Um dia são 24000 ticks do relógio do Overworld, o mesmo dia que o gatilho `day` das cartas conta, em qualquer dimensão que tenha estações. O dia 0 começa a primeira estação. O servidor verifica uma vez por segundo, com a dimensão carregada ou não: quando a estação muda, desliga os ambientes da anterior e liga os da próxima, e registra `Dimension X enters the season 'name' on day N` no log, com o primeiro nome da entrada. Ele só mexe nos nomes listados em `order`.

Um comando ou uma cama que mova o relógio move a estação também, e um mundo carrega na estação a que seu dia pertence. Um ambiente ligado à mão se mantém até a próxima mudança de estação. Um ambiente de bioma é colocado sobre as configurações próprias da dimensão, não sobre a estação, então repete qualquer tonalidade que queira manter. `rules.weatherSpeed` só age no Overworld ou em uma dimensão com `weather.cycle`.

Um track dá a um grupo de biomas um ciclo próprio, no lugar de `order`:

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

`exclude` lista biomas, por nome ou `#tag` como `biomes` faz, em que ambientes de estação não se aplicam ao crescimento de plantas nem à coloração de grama, folhagem e bétula: nenhuma velocidade de crescimento vinda de uma estação, seja a própria, a de uma trilha ou a de um ambiente de bioma, e a cor simples do bioma. A coloração da própria dimensão e um ambiente que você troca à mão ainda se aplicam, e o céu segue a estação como antes. Também seguem as seções `rules`, `spawning` e `raids` da estação, a menos que `excludeRules` seja `true`: aí os biomas excluídos também não recebem nenhuma delas de uma estação. `exclude` vence uma trilha que nomeia o mesmo bioma.

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#minecraft:is_ocean"], "excludeRules": true }
}
```

| Chave                  | Obrigatória   | Valor                                             | Padrão      | O que faz                                                                                                                                                                                                                                                                                                                                               |
| ---------------------- | ------------- | ------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasons`              | não           | objeto                                            | nenhum      | Liga e desliga os ambientes da dimensão em um ciclo anual                                                                                                                                                                                                                                                                                               |
| `seasons.days`         | com `seasons` | inteiro maior que 0                               | nenhum      | Dias que cada estação dura                                                                                                                                                                                                                                                                                                                              |
| `seasons.start`        | não           | número inteiro                                    | 0           | Dias em que o ciclo é adiantado; negativo o atrasa                                                                                                                                                                                                                                                                                                      |
| `seasons.clock`        | não           | `worldTime`, `totalTime`, `ownDay`                | `worldTime` | Com o que as estações contam os dias: a hora do Overworld, os ticks que o mundo já rodou ou um contador próprio de dias salvo                                                                                                                                                                                                                           |
| `seasons.tracks`       | não           | lista de objetos track                            | nenhum      | Biomas que seguem um ciclo próprio. Cada track tem `biomes` (obrigatório, uma lista de ids de bioma), `days` (acima de 0, padrão `seasons.days`) e `order` (obrigatório, como em `seasons.order`). Um ambiente que um track nomeia não pode estar também em `seasons.order` nem em outro track; um track que quebra isso é registrado no log e ignorado |
| `seasons.order`        | com `seasons` | lista de nomes de ambientes ou de listas de nomes | nenhum      | As estações em ordem. Uma entrada que é lista alterna seus ambientes juntos                                                                                                                                                                                                                                                                             |
| `seasons.exclude`      | não           | lista de nomes de bioma                           | nenhum      | Biomas onde as estações não alteram a velocidade de crescimento nem a tonalidade de grama, folhagem e bétula                                                                                                                                                                                                                                            |
| `seasons.excludeRules` | não           | booleano                                          | `false`     | `true`: o `rules`, o `spawning` e o `raids` de uma estação também ficam de fora dos biomas excluídos. `false`: eles se aplicam                                                                                                                                                                                                                          |

### Relógio de estações

*itens*

Um item com `seasonClock` é um relógio de estações. O modelo dele lê a estação por dois predicados, e um clique direito diz a quem o segura a estação e o dia em que está.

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

E o modelo dele, `assets/mypack/models/item/season_clock.json`, com um quadro para cada uma de quatro estações:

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

| Chave                   | Obrigatória | Valor            | Padrão             | O que faz                                                                                                            |
| ----------------------- | ----------- | ---------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------- |
| `seasonClock`           | não         | `true` ou objeto | nenhum             | Faz do item um relógio de estações. `true` lê a dimensão em que está quem o segura                                   |
| `seasonClock.dimension` | não         | id da dimensão   | a de quem o segura | De quais estações ele mostra                                                                                         |
| `seasonClock.message`   | não         | booleano         | `true`             | `true`: um clique direito diz a quem o segura a estação e o dia em que está. `false`: um clique direito não diz nada |

| Predicado     | Valor                 | O que faz                                                                                                                                                     |
| ------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:year`   | decimal de 0 até 1    | Quanto do ano já passou: o número da estação mais a parte dos dias dela que já passaram, dividido pelo número de estações. 0 onde a dimensão não tem estações |
| `rdpl:season` | inteiro a partir de 0 | O número da estação, 0 para a primeira entrada de `order`. Permite escolher quadros por estação em vez de por fração. 0 onde a dimensão não tem estações      |

Uma substituição vale quando o predicado alcança o seu valor, e vence a última que vale, então elas vão do menor para o maior, como na bússola localizadora com `angle`. Onde a dimensão não tem estações, a mensagem diz isso.

### Sensor de estações

*blocos*

Um bloco do tipo `seasonSensor` emite sinal de redstone conforme a estação de uma dimensão, e um comparador lê o mesmo número. Ele confere o relógio a cada 100 ticks.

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

| Chave                    | Obrigatória   | Valor                                           | Padrão                               | O que faz                                                                                                                                                |
| ------------------------ | ------------- | ----------------------------------------------- | ------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasonSensor`           | com esse tipo | objeto                                          | nenhum                               | Um bloco que emite sinal de redstone conforme a estação                                                                                                  |
| `seasonSensor.dimension` | não           | id da dimensão                                  | a do próprio bloco                   | De quais estações ele lê                                                                                                                                 |
| `seasonSensor.output`    | não           | objeto, nome da estação para potência de 1 a 15 | distribuição igual entre as estações | A potência de cada estação. Uma estação omitida recebe `(índice + 1) * 15 / quantidade`, arredondado para baixo, então quatro estações dão 3, 7, 11 e 15 |
| `seasonSensor.others`    | não           | int, 0 a 15                                     | distribuição igual                   | A potência de cada estação que `output` deixa de fora. `0` não dá nenhuma a elas                                                                         |

A potência é o estado de bloco `power`, então o blockstate precisa de uma variante para cada um dos 16 valores. Uma dimensão sem estações o deixa em 0. Uma estação em `output` leva o nome do primeiro ambiente da sua entrada em `order`.

### Planetas do Ad Astra

*dimensões*

`<namespace>/dimensions/*.json`

Um bloco `adastra` em um arquivo de dimensão faz dessa dimensão um planeta ou lua na tela de planetas do Ad Astra, para que um foguete possa voar até lá. Isto precisa do Ad Astra instalado e não faz nada sem ele: o bloco é ignorado e o log avisa. Só uma dimensão que o próprio pacote cria recebe o bloco, não uma já existente como `minecraft:overworld`. Tudo fora do bloco, o céu, a física, o tempo e o clima, continua sendo da própria dimensão e funciona igual com ou sem o Ad Astra. `RDPLExampleAdAstra.zip` (namespace `rdplplanets`) traz um pacote funcionando.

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

| Chave            | Obrigatória  | Valor                       | Padrão                | O que faz                                                                                                                                                                                                                                                            |
| ---------------- | ------------ | --------------------------- | --------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`           | não          | `planet`, `moon`, `station` | `planet`              | O que a dimensão é. Uma [estação](#estações-espaciais-do-ad-astra) tem a sua própria seção. `asteroids` é ignorado, já que o Ad Astra não tem dimensão de asteroides                                                                                                 |
| `parent`         | para uma lua | nome                        | `sol` para um planeta | O sistema estelar de um planeta: `sol` para o Sistema Solar do próprio Ad Astra, ou um [sistema estelar do pacote](#sistemas-estelares-do-ad-astra) pelo id (`mypack:ember`) ou pelo caminho no namespace da dimensão. O planeta de uma lua, pelo id ou pelo caminho |
| `tier`           | não          | int                         | `1`                   | O nível de foguete que o planeta exige                                                                                                                                                                                                                               |
| `minTier`        | não          | int                         | `tier`                | O menor nível de foguete que pode pousar. Quando os dois são dados, este decide                                                                                                                                                                                      |
| `reachable`      | não          | booleano                    | `true`                | `true`: um planeta é escrito, então ele aparece na tela de planetas e um foguete pode ir até lá. `false`: nenhum planeta é escrito, então ele não aparece na tela de planetas e nenhum foguete vai até lá. Ele ainda ocupa o seu lugar no mapa                       |
| `launchFrom`     | não          | lista de ids de dimensão    | nenhum                | Mais dimensões de onde um foguete pode decolar para chegar a este planeta. Uma entrada que não é um id é ignorada com um erro                                                                                                                                        |
| `solarEnergy`    | não          | float, 0 ou mais            | `1.0`                 | Saída dos painéis solares. `1.0` é a do Overworld                                                                                                                                                                                                                    |
| `exitHeight`     | não          | int, acima de 0             | veja abaixo           | A altura em que um foguete que sai desta dimensão a deixa                                                                                                                                                                                                            |
| `landingHeight`  | não          | int, acima de 0             | veja abaixo           | A altura em que o jogador chega                                                                                                                                                                                                                                      |
| `fuelMultiplier` | não          | float, 0 ou mais            | `1.0`                 | Combustível que um foguete gasta decolando daqui                                                                                                                                                                                                                     |

O bloco também aceita as [chaves de mapa](#chaves-de-mapa-ad-astra), que colocam o corpo no mapa do sistema estelar.

| Chave de `atmosphere` | Obrigatória | Valor         | Padrão  | O que faz                                                                                                                                                                                                                                 |
| --------------------- | ----------- | ------------- | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breathable`          | não         | booleano      | `false` | `true`: os jogadores respiram sem traje. `false`: eles precisam de traje                                                                                                                                                                  |
| `temperature`         | não         | float, -1 a 1 | `0`     | `0` são 22 graus Celsius, `1` são 71 e `-1` são -51, com os valores entre eles espalhados igualmente para cada lado. Além dessa faixa, fica no limite                                                                                     |
| `corrosive`           | não         | booleano      | `false` | `true`: cai chuva ácida. Os biomas da dimensão entram na tag `ad_astra:has_acid_rain` do Ad Astra, então `biomes.source` precisa ser `single` ou `list`; com qualquer outra origem nada entra e o log avisa. `false`: não cai chuva ácida |

A gravidade é o `physics.gravity` da própria dimensão vezes 9.807, e o Ad Astra a aplica. Cada planeta ou lua também ganha uma dimensão de órbita vazia, `<namespace>:<path>_orbit`, que um foguete alcança subindo: sem oxigênio, sem gravidade, -270 graus e potência solar de 32. Um corpo que não pode ser escrito, porque a sua dimensão não é uma que o pacote gera ou porque a sua órbita não pode ser feita, não ganha planeta, e o log diz o motivo.

**Alturas.** O Ad Astra usa uma altura fixa, 600 (a sua configuração `atmosphereLeave`), para sair de um planeta, pousar, chegar da órbita e cair para fora da órbita. Um `exitHeight` ou `landingHeight` omitido é o maior entre 600 e o topo do mundo da dimensão mais 280, o que mantém o foguete de uma dimensão alta acima do limite de construção. Um valor de 0 ou menos é registrado no log e o padrão é usado. O ocultamento é só visual: com um `exitHeight` acima de 600, o foguete e quem está nele não são desenhados entre 600 e a altura de saída, e com um valor abaixo de 600 eles nunca se ocultam.

**Nomes.** O Ad Astra mostra um planeta pela chave de idioma `planet.<namespace>.<path>`, e a sua órbita por `planet.<namespace>.<path>_orbit`. Um sistema estelar usa `solar_system.<namespace>.<path>`. Coloque-as no arquivo de idioma do pacote.

### Sistemas estelares do Ad Astra

*dimensões*

`<namespace>/celestial/*.json`

Um arquivo aqui é um sistema estelar, ou um planeta, lua ou cinturão de asteroides que fica no mapa de um sistema estelar do pacote sem lugar para pousar. Isto precisa do Ad Astra instalado e não faz nada sem ele: os arquivos são ignorados. Um corpo em que se pode pousar é uma dimensão com um [bloco `adastra`](#planetas-do-ad-astra), que se coloca sozinho com as mesmas chaves de mapa. As adições ao mapa só são desenhadas em sistemas estelares do pacote. Em volta de `sol`, o Ad Astra desenha o seu próprio Sistema Solar a partir dos dados de planetas, então um corpo só de mapa ali não é desenhado.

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

| Chave      | Obrigatória | Valor                                       | Padrão | O que faz                                                                                                                            |
| ---------- | ----------- | ------------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------ |
| `kind`     | sim         | `system`, `planet`, `moon`                  |        | O que o arquivo cria. `subsystem` e `override` são pulados com uma nota no log, e qualquer outro valor fica fora do mapa             |
| `star`     | não         | objeto                                      |        | A estrela de um sistema, desenhada no centro dele. Aceita `icon`, padrão a imagem do sol do Ad Astra, e `relativeSize`, padrão `1.0` |
| `requires` | não         | lista de ids de mod ou namespaces de pacote | nenhum | O arquivo é pulado a menos que todos estejam presentes                                                                               |

Um `system` também aceita `name` e `ringColor`. Um planeta ou lua aceita as chaves de mapa abaixo. Um corpo cujo sistema estelar nenhum arquivo de `celestial/` define fica fora do mapa, e o log diz isso. Chaves escritas para a 1.12.2 que esta versão não lê (`galaxy`, `galaxyImage`, `mapPosition`, `subsystem`, `scaledDistance`, `galaxyspace`, `extraplanets`) são puladas com uma nota no log.

### Chaves de mapa (Ad Astra)

*dimensões*

Todo corpo, seja um arquivo de `celestial/` ou o bloco `adastra` de uma dimensão, se coloca no mapa com estas chaves.

| Chave          | Obrigatória  | Valor              | Padrão                                                    | O que faz                                                                                                                                                                                                   |
| -------------- | ------------ | ------------------ | --------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | não          | texto              | o nome do arquivo ou da dimensão                          | Pelo que um `parent` pode nomear o corpo, além do id e do caminho. Um nome vazio tira o corpo do mapa                                                                                                       |
| `parent`       | para uma lua | nome               | `sol` para um planeta                                     | O sistema estelar que um planeta circunda, ou o planeta que uma lua circunda, pelo id, pelo caminho ou pelo `name`. Uma lua sem pai fica fora do mapa                                                       |
| `icon`         | não          | caminho de textura | a imagem de Marte do Ad Astra, a imagem de lua de uma lua | A imagem no mapa                                                                                                                                                                                            |
| `relativeSize` | não          | float              | `1.0`, uma lua `0.2667`                                   | O seu tamanho no mapa                                                                                                                                                                                       |
| `distance`     | não          | float              | `1.0`, uma lua `13`                                       | A que distância ele circunda                                                                                                                                                                                |
| `orbitTime`    | não          | float              | `1.0`, uma lua `100`                                      | Quanto leva uma órbita no mapa. `0` ou menos o mantém parado                                                                                                                                                |
| `phaseShift`   | não          | float, radianos    | `0`                                                       | Onde na sua órbita ele começa                                                                                                                                                                               |
| `ring`         | não          | caminho de textura | nenhum                                                    | Uma imagem só de um anel, vista inclinada e mais larga que alta, desenhada em volta do corpo no mapa, atrás e na frente dele                                                                                |
| `ringSize`     | não          | float, 0.1 ou mais | `2.5`                                                     | A largura do anel como múltiplo da largura do corpo no mapa                                                                                                                                                 |
| `ringFront`    | não          | texto              | `bottom`                                                  | Qual metade da imagem de `ring` passa na frente do corpo: `bottom`, `top`, `left` ou `right`. Qualquer outro valor é registrado e `bottom` é usado                                                          |
| `ringColor`    | não          | cor hexadecimal    | `19E599`                                                  | A linha da órbita                                                                                                                                                                                           |
| `beltWidth`    | não          | float, 0 ou mais   | `0`                                                       | Acima de `0` o corpo é um cinturão de asteroides: uma faixa dessa largura, nas unidades de `distance`, centrada na sua órbita e com a borda e o miolo em `ringColor`, sem corpo desenhado e nada circulando |

**Cinturões de asteroides.** O Ad Astra não tem dimensão de asteroides, então um cinturão é desenhado só no mapa. Dê a um arquivo de `celestial/` um `beltWidth`, como no último exemplo acima. Uma dimensão cujo bloco `adastra` diz `"kind": "asteroids"` é pulada como planeta, e a própria dimensão continua carregando como uma dimensão comum.

### Estações espaciais do Ad Astra

*dimensões*

`<namespace>/dimensions/*.json`

Um arquivo de dimensão cujo bloco `adastra` tem `kind: "station"` permite que os jogadores construam uma estação espacial em órbita de um planeta ou lua do pacote, pelo botão "+" na tela de planetas do Ad Astra. Isto precisa do Ad Astra instalado e não faz nada sem ele: o bloco é ignorado e o log avisa.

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

| Chave       | Obrigatória | Valor                              | Padrão                                         | O que faz                                                                                                          |
| ----------- | ----------- | ---------------------------------- | ---------------------------------------------- | ------------------------------------------------------------------------------------------------------------------ |
| `kind`      | sim         | `station`                          |                                                | Torna o arquivo uma estação                                                                                        |
| `parent`    | sim         | nome                               |                                                | O planeta ou lua que ela orbita: um alcançável que uma dimensão do pacote cria, pelo id ou pelo caminho            |
| `tier`      | não         | int                                | o nível do planeta pai                         | O nível de foguete que alcança a estação                                                                           |
| `minTier`   | não         | int                                | `tier`                                         | O mesmo, e decide quando os dois são dados                                                                         |
| `recipe`    | não         | objeto de ingrediente e quantidade | a receita de estação `earth_orbit` do Ad Astra | O que custa construir a estação. Um ingrediente é `namespace:item` ou `#namespace:tag`, uma quantidade é 1 ou mais |
| `structure` | não         | id de estrutura                    | `ad_astra:space_station`                       | A estrutura construída em órbita                                                                                   |

O mundo da estação é sempre um mundo de órbita vazio do RDPL, com faixa de construção de -64 a 320, então `terrain` e `biomes` são ignorados com um erro no log. A estação é uma órbita como a de um planeta: sem oxigênio, sem gravidade, -270 graus e potência solar de 32. A chave da dimensão é a da estação, e o nome dela vem de `planet.<namespace>.<path>`.

**O que uma estação não faz.**

- Uma estação não aparece no mapa do Ad Astra. O Ad Astra a lista na página do planeta.
- Um id de item em uma `recipe` só é verificado quanto à forma. Se um item for desconhecido, o Ad Astra recusa a receita inteira ao recarregar.
- Um ingrediente com metadados (`namespace:item:meta`) ou um nome puro de ore dictionary é recusado, uma chave por vez, e o log diz isso.
- `showName` e `checklist` não têm efeito.
- Uma estação recusada, com um `parent` ruim ou uma segunda em um planeta que já tem estação, ainda carrega como uma dimensão vazia comum, sem entrada de planeta.

**Céu.** Deixada como está, uma estação ganha este céu do Ad Astra:

| Parte          | Padrão                                                                                  |
| -------------- | --------------------------------------------------------------------------------------- |
| Sol            | O sol do Ad Astra, tamanho 9, cruzando o céu com a hora do dia                          |
| Corpo pai      | O `icon` do mapa do pai, ou a imagem de lua do Ad Astra sem um, tamanho 80, fixo no céu |
| Estrelas       | 13000, com brilho 0.6                                                                   |
| Nuvens         | Desenhadas                                                                              |
| Neblina, clima | Nenhum                                                                                  |

Quando a dimensão define qualquer chave de aparência do céu, o céu do RDPL é desenhado no lugar, e o pacote desenha o próprio corpo pai por meio de `sky.bodies`.

## Portais e passagens

*o mundo*

`<namespace>/blocks/*.json`

Um portal é uma definição de bloco comum, então a mesma regra de caminho vale e cada variante é um bloco de portal.

Um bloco `portal` carrega uma seção `portal`:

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

| Chave             | Obrigatória | Valor                                              | Padrão                | O que faz                                                                                                                                                                                                                                                                                                    |
| ----------------- | ----------- | -------------------------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `dimension`       | sim         | id de dimensão                                     |                       | Para onde ele leva você                                                                                                                                                                                                                                                                                      |
| `returnDimension` | não         | id de dimensão                                     | `minecraft:overworld` | Para onde envia você de volta, ou a alternativa quando `returnTo` é `origin` e a origem é desconhecida ou não existe mais                                                                                                                                                                                    |
| `returnTo`        | não         | `fixed` ou `origin`                                | `fixed`               | `fixed` sempre envia você de volta para `returnDimension`. `origin` envia você de volta à dimensão de onde veio, Nether e End incluídos                                                                                                                                                                      |
| `landing`         | não         | `surface` ou `same`                                | `surface`             | `surface` chega ao bloco sólido mais alto. `same` chega na mesma altura de onde você saiu, escalada como as dimensões escalam distâncias, em uma sala escavada ao redor do portal com um piso embaixo                                                                                                        |
| `sameHeight`      | não         | `absolute` ou `window`                             | `absolute`            | Com `landing` `same`: `absolute` mantém a altura de onde você saiu, presa dentro do piso e do teto do mundo de chegada. `window` também soma o deslocamento de terreno do mundo de chegada, para um mundo Rubic cujo terreno fica mais alto ou mais baixo que o mundo de onde você saiu                      |
| `avoidStructures` | não         | booleano                                           | `false`               | `true`: a chegada se afasta de uma estrutura que renasce e do local de uma masmorra. `false`: ela pode cair dentro de uma delas. Em qualquer caso, uma chegada nunca sobrescreve um baú, um spawner ou um bloco inquebrável, e se afasta quando a moldura dele iria atingi-lo                                |
| `torches`         | não         | booleano                                           | `false`               | `true`: com `landing` `same` e `platform` `true`, duas tochas na sala. `false`: nenhuma tocha é colocada                                                                                                                                                                                                     |
| `useRange`        | não         | int, blocos                                        | `0`                   | Se acima de 0, o jogador precisa estar na altura do portal e a não mais deste número de blocos dele para usá-lo. `0` desliga a regra                                                                                                                                                                         |
| `mounted`         | não         | booleano                                           | `true`                | `true`: um jogador montado em algo pode usá-lo. `false`: ele não pode                                                                                                                                                                                                                                        |
| `entities`        | não         | `players`, `all` ou uma lista de nomes de entidade | `players`             | O que pode entrar. `players`: apenas jogadores. `all`: qualquer entidade. Uma lista como `["minecraft:pig"]`: jogadores e essas entidades. Entidades que não são jogadores ignoram `allow`, `gate` e a mensagem de montaria, e esperam `cooldown` antes de passar de novo                                    |
| `gate`            | não         | nome de passagem                                   | nenhum                | Uma passagem que precisa estar aberta para atravessar                                                                                                                                                                                                                                                        |
| `cooldown`        | não         | int, ticks                                         | `60`                  | Antes que o mesmo jogador possa usá-lo de novo                                                                                                                                                                                                                                                               |
| `platform`        | não         | booleano                                           | `true`                | `true`: constrói uma plataforma de pouso na chegada. Com `landing` `same`, ela é o piso da sala de pouso. `false`: nenhuma plataforma de pouso é construída na chegada                                                                                                                                       |
| `platformBlock`   | não         | nome de bloco                                      | pedra                 | De que é feita essa plataforma                                                                                                                                                                                                                                                                               |
| `sound`           | não         | nome de som                                        | nenhum                | Tocado ao atravessar. Veja [nomes de sons](11-reference.md#listas-de-valores)                                                                                                                                                                                                                                |
| `owned`           | não         | booleano                                           | `true`                | `true`: apenas quem o acendeu ou construiu pode quebrá-lo, e ele é imune a explosões. `false`: qualquer pessoa pode quebrá-lo, e ele não é imune a explosões                                                                                                                                                 |
| `walkIn`          | não         | booleano                                           | `false`               | `true`: entrar andando no bloco viaja, como um portal do Nether. `false`: ele é usado com a mão                                                                                                                                                                                                              |
| `allow`           | não         | `owner`, `team` ou `everyone`                      | `everyone`            | Quem pode usá-lo. `owner`: apenas o jogador que o acendeu ou construiu. `team`: o dono e os jogadores na equipe de placar do dono. `everyone`: qualquer jogador. Um portal sem dono registrado, como um aceso por um fluido, aceita todos. Um jogador recusado recebe "Este portal pertence a outro jogador" |

### Molduras de portais

*portais e passagens*

`<namespace>/portalframes/*.json`

O caminho do arquivo é o nome de registro da moldura, que uma dimensão então cita em `frames`.

Uma moldura é um desenho do que o jogador precisa construir, e nada mais: diz quais blocos formam a borda e onde fica o vazio, e não diz nada sobre para onde o portal leva. Isso é proposital, porque uma dimensão reivindica uma moldura em vez de ser dona dela, e duas dimensões podem reivindicar a mesma.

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

| Chave       | Obrigatória | Valor                                | Padrão            | O que faz                                                                                                          |
| ----------- | ----------- | ------------------------------------ | ----------------- | ------------------------------------------------------------------------------------------------------------------ |
| `name`      | não         | texto                                | o nome do arquivo | O nome usado no log                                                                                                |
| `axis`      | não         | `vertical`, `horizontal` ou `both`   | `vertical`        | Se fica de pé como um portal do Nether, deitada como um portal do End, ou pode ser de qualquer um dos dois jeitos  |
| `legend`    | sim         | objeto de um caractere para um bloco | nenhum            | Os blocos que as linhas podem usar. Um nome de bloco com estados é lido da mesma forma que em qualquer outro lugar |
| `rows`      | sim         | lista de textos                      | nenhum            | O desenho, com a linha de cima primeiro                                                                            |
| `maxWidth`  | não         | int                                  | `21`              | O vazio mais largo até onde um `*` pode se esticar                                                                 |
| `maxHeight` | não         | int                                  | `21`              | O vazio mais alto até onde um `*` pode se esticar                                                                  |

Três caracteres não são blocos. `.` é o vazio em que o portal fica, e uma moldura sem ele é recusada. Um espaço é uma célula com a qual a moldura não se importa, então um contorno em formato de L é desenhado deixando os cantos em branco. `*` repete: uma linha que seja apenas `*` repete a linha acima quantas vezes o jogador construir, e um `*` dentro de uma linha repete o caractere anterior da mesma forma. Ele pode se repetir nenhuma vez, então o desenho lido com todos os `*` riscados é a menor coisa que vai acender, e os máximos acima são a maior. Um desenho sem nenhum `*` é exato, e o jogador deve construir isso e nada mais.

Uma moldura vertical é encontrada em qualquer um dos eixos horizontais e em qualquer sentido, então não importa para onde o construtor estava virado. Uma horizontal é encontrada nas quatro rotações.

**O tamanho máximo é decisão do pacote.** `maxWidth` e `maxHeight` são o maior vazio até onde um `*` vai se esticar, e qualquer coisa menor, até o mínimo, é aceita, então um pacote decide se sua passagem chega no máximo ao 21 do vanilla ou a 4. O mínimo é um jogador: uma moldura de pé é recusada a menos que seu vazio possa ter pelo menos 1 de largura e 2 de altura, uma deitada pelo menos 1 por 1, e um desenho que nunca pode chegar a isso é recusado no carregamento com uma linha no log, em vez de ser uma moldura que ninguém consegue atravessar.

**Uma moldura custa mais para ser procurada quanto mais ela pode se esticar.** Um `*` de linha e um `*` de coluna juntos significam que toda combinação até os dois máximos é tentada, então uma moldura que se estica nos dois sentidos até 21 são 441 desenhos. A busca desiste em vez de travar, e avisa no log, o que é o sinal para diminuir um máximo ou abandonar um dos esticamentos.

**Nada impede que uma moldura seja de obsidiana acesa com isqueiro, mas ela tem precedência.** Uma moldura é procurada antes que o item faça seu próprio trabalho, então tal moldura abre a dimensão do pacote onde um portal do Nether estaria. Escolha outro bloco ou outro acendedor para deixar o portal do vanilla em paz.

### Abrindo uma dimensão com uma moldura

*portais e passagens*

`<namespace>/dimensions/*.json`

Uma dimensão se abre por uma moldura quando traz uma seção `portal`. A moldura e o que a acende, juntos, escolhem a dimensão, então um formato de moldura pode levar a vários lugares dependendo do que a acendeu.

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

| Chave             | Obrigatória | Valor                                              | Padrão                      | O que faz                                                                                                                                                                                                                                                                               |
| ----------------- | ----------- | -------------------------------------------------- | --------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `frames`          | sim         | lista de nomes de molduras                         | nenhum                      | As molduras que abrem esta dimensão                                                                                                                                                                                                                                                     |
| `ignitedBy`       | não         | nome de item                                       | `minecraft:flint_and_steel` | O que um jogador segura para acender uma                                                                                                                                                                                                                                                |
| `ignitedByFluid`  | não         | nome de bloco de fluido                            | nenhum                      | Um bloco de fluido que para ou escorre para a abertura da moldura acende o portal. Com `ignitedBy` também definido, qualquer um dos dois acende. Sem `ignitedBy`, só o fluido faz isso                                                                                                  |
| `lightGate`       | não         | nome de passagem                                   | nenhum                      | Uma passagem que precisa estar aberta para o jogador que acende a moldura, ou a moldura não acende. Uma dimensão com `lightGate` não pode ser acesa por `ignitedByFluid`, já que um fluido não tem jogador a verificar                                                                  |
| `color`           | não         | cor hex                                            | branco                      | A cor em que o portal é desenhado                                                                                                                                                                                                                                                       |
| `return`          | não         | `built`, `player` ou `none`                        | `built`                     | Se um caminho de volta é fornecido, construído pelo jogador, ou nenhum                                                                                                                                                                                                                  |
| `returnDimension` | não         | id de dimensão                                     | `minecraft:overworld`       | Para onde envia você de volta, ou a alternativa quando `returnTo` é `origin` e a origem é desconhecida ou não existe mais                                                                                                                                                               |
| `gate`            | não         | nome de passagem                                   | nenhum                      | Uma passagem que precisa estar aberta para atravessar                                                                                                                                                                                                                                   |
| `cooldown`        | não         | int, ticks                                         | `60`                        | Antes que o mesmo jogador possa atravessar de novo                                                                                                                                                                                                                                      |
| `returnTo`        | não         | `fixed` ou `origin`                                | `fixed`                     | `fixed` sempre envia você de volta para `returnDimension`. `origin` envia você de volta para a dimensão de onde veio, com o Nether e o End incluídos                                                                                                                                    |
| `landing`         | não         | `surface` ou `same`                                | `surface`                   | `surface` chega no bloco sólido mais alto. `same` chega na altura de onde você saiu, escalada do jeito que as dimensões escalam distância, em uma sala cortada em volta do portal, com piso embaixo                                                                                     |
| `sameHeight`      | não         | `absolute` ou `window`                             | `absolute`                  | Com `landing` `same`: `absolute` mantém a altura de onde você saiu, presa dentro do piso e do teto do mundo de chegada. `window` também soma o deslocamento de terreno do mundo de chegada, para um mundo Rubic cujo terreno fica mais alto ou mais baixo que o mundo de onde você saiu |
| `avoidStructures` | não         | booleano                                           | `false`                     | `true`: a chegada se afasta de uma estrutura que renasce e do local de uma masmorra. `false`: ela pode cair dentro de uma delas. Em qualquer caso, uma chegada nunca sobrescreve um baú, um spawner ou um bloco inquebrável, e se afasta quando a moldura dele iria atingi-lo           |
| `torches`         | não         | booleano                                           | `false`                     | `true`: com `landing` `same` e `platform` `true`, duas tochas na sala. `false`: nenhuma tocha é colocada                                                                                                                                                                                |
| `useRange`        | não         | int, blocos                                        | `0`                         | Se acima de 0, o jogador precisa estar perto da altura do portal para usá-lo                                                                                                                                                                                                            |
| `mounted`         | não         | booleano                                           | `true`                      | `true`: um jogador montado em algo pode usá-lo. `false`: ele não pode                                                                                                                                                                                                                   |
| `entities`        | não         | `players`, `all` ou uma lista de nomes de entidade | `players`                   | O que pode entrar. `players`: apenas jogadores. `all`: qualquer entidade. Uma lista como `["minecraft:pig"]`: jogadores e essas entidades. Entidades que não são jogadores ignoram `allow` e `gate`                                                                                     |
| `platform`        | não         | booleano                                           | `true`                      | `true`: constrói uma plataforma de pouso na chegada. `false`: nenhuma plataforma de pouso é construída na chegada                                                                                                                                                                       |
| `platformBlock`   | não         | nome de bloco                                      | pedra                       | De que é feita essa plataforma                                                                                                                                                                                                                                                          |
| `sound`           | não         | nome de som                                        | nenhum                      | Tocado ao atravessar. Veja [nomes de sons](11-reference.md#listas-de-valores)                                                                                                                                                                                                           |
| `owned`           | não         | booleano                                           | `false`                     | `true`: apenas quem o acendeu pode quebrá-lo, e ele é imune a explosões. `false`: qualquer pessoa pode quebrá-lo                                                                                                                                                                        |
| `allow`           | não         | `owner`, `team` ou `everyone`                      | `everyone`                  | Quem pode usá-lo. `owner`: apenas o jogador que o acendeu. `team`: o dono e os jogadores na equipe de placar do dono. `everyone`: qualquer jogador. Um portal sem dono registrado aceita todos                                                                                          |

O bloco que fica no vazio não é escrito pelo pacote. Uma dimensão com uma seção `portal` recebe um próprio, desenhado na textura de portal do próprio jogo sob `color`, atravessado andando em vez de usado com a mão, e inquebrável. A cor multiplica a textura, como um `tintindex` faz, então `#C77DFF` mantém o violeta do Nether e `#4CFFB0` o torna venenoso. Para um portal que não use a textura do vanilla, escreva um bloco `portal` comum seu, com sua própria textura, desenhada como um [mapa de pixels](03-blocks-and-items-1.md#texturas-escritas-como-mapas-de-pixels) se quiser, onde `tint` pode fazer a transição entre duas cores.

`return` decide o que acontece do outro lado. `built` ergue a mesma moldura, no tamanho que o jogador construiu, e a acende, que é o jeito como o vanilla se comporta. `player` não constrói nada, mas deixa a mesma moldura ser acesa lá, então o caminho de casa precisa ser encontrado e feito. `none` se recusa a acender a moldura naquela dimensão, e a viagem é só de ida.

**Uma moldura, várias dimensões.** O par formado por uma moldura e o item que a acende é o que escolhe a dimensão, então o mesmo `standing_gate` aceso com isqueiro e aceso com um acendedor do próprio pacote abre dois lugares diferentes, cada um com sua cor. Duas dimensões reivindicando a mesma moldura *e* o mesmo item é um erro do pacote: a segunda é recusada e avisa no log, em vez de uma delas vencer silenciosamente.

Quebrar qualquer bloco da moldura apaga o portal, como no vanilla.

### Passagens

*portais e passagens*

`<namespace>/gates/*.json`

O caminho do arquivo é o nome de registro da passagem, que um portal então cita em `gate`. Uma passagem sem `dimension` também pode esconder um corpo celeste.

Todas as chaves, mostradas de uma vez. Um arquivo real escreve apenas as de que precisa.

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

| Chave             | Obrigatória | Valor                                         | Padrão                           | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ----------------- | ----------- | --------------------------------------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | não         | id de dimensão                                | nenhum                           | A dimensão que ela protege. Uma passagem sem ela não guarda nenhuma dimensão e apenas tranca as [rotas](03-blocks-and-items-1.md#rotas) que a citam                                                                                                                                                                                                                                                                                               |
| `name`            | não         | texto                                         | o nome do arquivo                | Mostrado ao jogador                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `scope`           | não         | `player`, `global`, `team`                    | `player`                         | Um jogador por vez, o mundo inteiro de uma vez, ou toda a equipe de quem o abriu (uma equipe é um lado da pasta `<namespace>/teams` do pacote; os jogadores entram nele se constarem em seu `players`, com `/rdplserver team join <nome>` a menos que o lado defina `joinable` como false, com `/rdplserver team join` sozinho no menor lado com `balance`, ou pelo sorteio de `picks`, veja [Equipes](08-game-modes.md#quem-entra))              |
| `teamless`        | não         | `player`, `refuse`                            | `player`                         | Com o escopo `team`, o que recebe um jogador sem equipe: um desbloqueio só seu ou a recusa                                                                                                                                                                                                                                                                                                                                                        |
| `open`            | não         | booleano                                      | `false`                          | `true`: ela começa aberta. `false`: ela começa fechada                                                                                                                                                                                                                                                                                                                                                                                            |
| `unlock`          | não         | objeto                                        |                                  | O que a abre. Veja abaixo                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `unlockedMessage` | não         | texto                                         | `%dim% is now open`              | Mostrada quando ela abre                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `blockedMessage`  | não         | texto                                         | `You need %item% to enter %dim%` | Mostrada quando ela recusa                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `safeReturn`      | não         | booleano                                      | `false`                          | `true`: um jogador mandado de volta é colocado em um lugar seguro no mundo que tentou deixar: ao lado de sua cama ou de sua âncora de renascimento carregada ali, quando ainda existir, senão no spawn daquele mundo. `false`: um jogador mandado de volta não é movido para um lugar seguro                                                                                                                                                      |
| `requires`        | não         | lista de ids de mods ou namespaces de pacotes | nenhum                           | A passagem é ignorada a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                                                         |
| `portalBlocks`    | não         | lista de nomes de blocos                      | todos os portais                 | Limita a passagem a esses blocos de portal, de modo que uma dimensão possa ter uma passagem protegida e uma aberta                                                                                                                                                                                                                                                                                                                                |
| `environments`    | não         | lista de nomes de ambiente                    | nenhum                           | A passagem recusa a menos que um destes [ambientes](#ambientes) esteja ativo onde o jogador está, lido a cada vez que a passagem é verificada. Vazio ou ausente: sem verificação. Lido na dimensão em que o jogador está                                                                                                                                                                                                                          |
| `stayMinutes`     | não         | int                                           | nenhum                           | Um orçamento de tempo em minutos para a `dimension` da passagem. O tempo conta para trás enquanto o jogador está nessa dimensão, um segundo por vez, e é guardado com o jogador entre saídas e reinícios. Quando se esgota, o jogador é mandado para fora e uma nova ida à dimensão é recusada até o orçamento voltar (veja `stayReset`). Precisa de `dimension`; sem ela, ou com um valor 0 ou menor, o log avisa e a passagem não tem orçamento |
| `stayReset`       | não         | `never`, `day`, `visit`                       | `never`                          | Quando o tempo usado é devolvido. `never`: não é. `day`: no começo de cada novo dia do overworld. `visit`: cada vez que o jogador esteve fora da dimensão, então cada visita começa com o orçamento cheio. Qualquer outra palavra é registrada no log e `never` é usado                                                                                                                                                                           |
| `stayMessage`     | não         | texto                                         | `%dim%: %time% left`             | Mostrada na barra de ação conforme o orçamento diminui. `%dim%` é o `name` da passagem e `%time%` o tempo restante em minutos e segundos, como `0:30`                                                                                                                                                                                                                                                                                             |
| `stayWarn`        | não         | lista de ints                                 | `[60, 30, 10, 5, 4, 3, 2, 1]`    | Os segundos restantes em que `stayMessage` é mostrada. Uma lista vazia nunca a mostra. Uma entrada que não é número é ignorada                                                                                                                                                                                                                                                                                                                    |
| `onExpire`        | não         | objeto                                        | nenhum                           | O que acontece quando o orçamento se esgota. Veja abaixo                                                                                                                                                                                                                                                                                                                                                                                          |
| `seasonsIn`       | não         | nome de dimensão                              | a dimensão do jogador            | Só com `seasons`: a dimensão do pacote cujo relógio de estações é lido, como `mypack:ruby_realm`. Ambientes são sempre lidos onde o jogador está                                                                                                                                                                                                                                                                                                  |
| `dropOnLeave`     | não         | `true` ou objeto                              | nenhum                           | Marca o que o jogador ganha na dimensão e o larga quando ele sai. `true` usa todos os padrões abaixo. Precisa de `dimension`; sem ela o log avisa e nada é marcado                                                                                                                                                                                                                                                                                |
| `when`            | não         | objeto                                        | nenhum                           | Uma condição como o `when` de um cartão, verificada quando o jogador tenta passar. Seu membro `script` (`script` ou `scriptFile`, com `args` e `include`) recusa o jogador quando o script devolve um valor falso. Um script que falha não recusa ninguém                                                                                                                                                                                         |

`unlock` aceita `hold` (um item que precisa ser segurado), `holdIn` (`inventory`, o padrão, ou `contents`: com `contents` o item também conta quando está dentro de uma bolsa ou outro item contêiner que o jogador carrega, e não só solto no inventário), `consume` com `consumeCount` (`1`), `craft` (um item que precisa ter sido fabricado), `smelt` (um item retirado de uma fornalha), `advancement` e `killed` (um nome de entidade; a passagem abre para quem matar uma, então um chefe pode guardar a chave de um mundo) com `killedCount` (`1`) quando uma não basta, contados por jogador ou para o mundo inteiro conforme o escopo indicar. `killedRank` (o nome de um nível de mob) só conta as mortes de um mob que tirou esse nível. Adicionar `killedDrops` (um nome de item) faz as mortes contadas largarem esse item aos pés de quem matou em vez de abrir a passagem, e recomeça a contagem, de modo que uma chave possa ser conquistada de novo e entregue a alguém que nunca lutou por ela; use `hold` ou `consume` do mesmo item para torná-lo a chave. `%item%`, `%mob%` e `%dim%` são preenchidos para você. Uma chave que um mob solta não precisa de nada especial aqui: dê o drop ao mob e use `hold` ou `consume`. `team`, e `objective` com `scoreAtLeast`, abrem a passagem para um jogador dessa equipe do placar cuja pontuação nesse objetivo seja pelo menos esse valor, as mesmas condições que o `when` de um cartão aceita; cada uma também funciona sozinha. Elas são verificadas quando o jogador atravessa, e a passagem então se abre no seu escopo como em qualquer outro desbloqueio. Com o escopo `team`, o desbloqueio pertence à equipe de quem a abriu: todos dela passam, inclusive quem entrar depois, e um jogador sem equipe a desbloqueia só para si. `teamAndScore` define como essas duas contam: `alone` (o padrão) deixa que elas abram a passagem sozinhas, enquanto `with` as torna uma condição a mais, e a passagem só se abre quando outra chave de desbloqueio for cumprida e o jogador também estiver nessa equipe com essa pontuação. `killedTally` em `team` soma para `killedCount` todos os abates da equipe de quem mata, em vez dos de cada jogador separadamente (`player`, o padrão); quem não tem equipe continua contando sozinho. `teamless` em `refuse` barra numa passagem de escopo `team` um jogador sem equipe, em vez de deixá-lo desbloqueá-la só para si (`player`, o padrão).

| Chave          | Tipo                      | Padrão      | O que faz                                                                                                                                    |
| -------------- | ------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `hold`         | id de item                | nenhum      | Um item que o jogador precisa estar segurando                                                                                                |
| `holdIn`       | `inventory` ou `contents` | `inventory` | Onde `hold` procura: `inventory` só no inventário do jogador, `contents` também dentro de uma bolsa ou outro item contêiner que ele carregue |
| `smelt`        | id de item                | nenhum      | Um item que o jogador precisa tirar de uma fornalha                                                                                          |
| `craft`        | id de item                | nenhum      | Um item que o jogador precisa ter fabricado                                                                                                  |
| `consume`      | id de item                | nenhum      | Um item tirado do jogador para abrir o portão                                                                                                |
| `consumeCount` | int, 1 ou mais            | `1`         | Quantos de `consume` são tirados                                                                                                             |
| `advancement`  | id de progresso           | nenhum      | Um progresso que o jogador precisa ter                                                                                                       |
| `killed`       | id de entidade            | nenhum      | Uma entidade cujos abates abrem o portão                                                                                                     |
| `killedCount`  | int, 1 ou mais            | `1`         | Quantos abates de `killed` são necessários                                                                                                   |
| `killedRank`   | nome de nível de mob      | nenhum      | Conta só os abates de um mob que sorteou este nível                                                                                          |
| `killedDrops`  | id de item                | nenhum      | Faz os abates contados largarem este item aos pés de quem matou, em vez de abrir o portão                                                    |
| `team`         | nome de equipe            | nenhum      | Uma equipe de placar em que o jogador precisa estar                                                                                          |
| `objective`    | nome de objetivo          | nenhum      | O objetivo de placar que `scoreAtLeast` verifica                                                                                             |
| `scoreAtLeast` | int                       | nenhum      | A pontuação mínima em `objective` que o jogador precisa ter                                                                                  |

`unlock` também aceita `worn`, um nome de item que o jogador precisa estar vestindo: nos quatro slots de armadura, ou num slot do Curios quando o Curios está instalado. `worn` aceita um id de item sem metadados, e um item com dados alterados conta só quando o nome é o de um item simples. Enquanto o jogador o veste, o portão fica aberto para ele. Por padrão, atravessar um portal ou portway vestindo o item também destrava o portão para sempre no seu escopo, como qualquer outro desbloqueio. Definir `each` como `true` em `unlock` desliga isso: o item precisa estar vestido toda vez, nada é lembrado, e tirá-lo fecha o portão de novo. `%item%` em `blockedMessage` mostra o nome do item quando `worn` é a única coisa que o portão pede. Um nome de item que não existe é registrado no log, e então o portão não pode ser aberto vestindo-o. `each` sem `worn` é registrado no log e não faz nada.

```json
{
  "dimension": "mypack:ruby_world",
  "unlock": { "worn": "minecraft:iron_helmet", "each": true }
}
```

`unlock` também aceita `data`, uma verificação ou uma lista delas como em [Dados sincronizados](05-creatures-and-hazards.md#dados-sincronizados). Ela não abre a passagem: é uma condição a mais, verificada toda vez que um jogador tenta passar, então uma passagem aberta, ou já desbloqueada para o jogador, ainda o devolve com `blockedMessage` enquanto uma verificação falha.

**Orçamento de tempo.** `onExpire` aceita estas chaves. Suas chaves de script funcionam como em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição).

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

| Chave        | Obrigatória | Valor                        | Padrão                     | O que faz                                                                                                                                                                                                                                                                                                          |
| ------------ | ----------- | ---------------------------- | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `exit`       | não         | booleano                     | `true`                     | `true`: manda o jogador para a cama dele ou para o spawn do mundo no overworld. Ele desce de qualquer veículo antes, e os itens do baú de um veículo vão com ele. `false`: o jogador não é movido. Se a movimentação falha, o log avisa                                                                            |
| `function`   | não         | id de função                 | nenhum                     | Executa esta função como o jogador depois da mensagem                                                                                                                                                                                                                                                              |
| `script`     | não         | texto JavaScript             | nenhum                     | Script em linha executado como o jogador quando o orçamento acaba, antes da mensagem e de `function`. Um script que devolve `"cancel"` deixa o jogador ficar pelo resto dessa estadia: ele não é mandado para fora, e nem a mensagem nem `function` rodam. Um script que falha é registrado no log e não muda nada |
| `scriptFile` | não         | arquivo `.js` em `scripts/`  | nenhum                     | Roda como `script`, a partir de um arquivo do pacote. Informe um de `script` e `scriptFile`, não os dois                                                                                                                                                                                                           |
| `args`       | não         | objeto                       | nenhum                     | Passado ao script como `args`                                                                                                                                                                                                                                                                                      |
| `include`    | não         | arquivo ou lista de arquivos | nenhum                     | Arquivos `.js` em `scripts/` que rodam primeiro, no mesmo escopo do script                                                                                                                                                                                                                                         |
| `message`    | não         | texto                        | `Your time in %dim% is up` | Mostrada na barra de ação quando o orçamento acaba, e de novo cada vez que um jogador tenta entrar enquanto ele está esgotado. `%dim%` é o `name` da passagem. Vazio não mostra nada                                                                                                                               |

**Itens que ficam.** Com `dropOnLeave`, um item que o jogador pega, cria, funde ou tira de um recipiente enquanto está na dimensão é marcado. Quando o jogador sai da dimensão, todo item marcado que ele carrega é largado onde ele estava, com um pequeno atraso antes que possa ser pego de novo, e `message` é mostrada. Um item marcado dentro de uma caixa de shulker ou de outro recipiente de itens conta, e um barco ou carrinho levando itens marcados não pode sair. Um item marcado carrega uma tag até ser largado, então não empilha com um item não marcado. Um jogador que morre com `keepInventory` ligado larga os itens marcados onde morreu. O que o jogador carrega significa o inventário, a armadura e as mãos dele, um baú no veículo em que anda, e os slots que o Curios usa. `dropOnLeave` aceita estas chaves.

| Chave        | Obrigatório | Valor                  | Padrão                         | O que faz                                                                                                                                                                                      |
| ------------ | ----------- | ---------------------- | ------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keep`       | não         | lista de nomes de item | nenhum                         | Itens que nunca são marcados, escritos `modid:name`, casando com o item qualquer que seja o seu dado. Um nome que não é um item conhecido, ou não tem `modid:`, é registrado no log e ignorado |
| `enderChest` | não         | booleano               | `true`                         | `true`: itens marcados no baú do ender do jogador também são largados quando ele sai. `false`: ficam nele. Uma morte com `keepInventory` nunca larga o baú do ender                            |
| `message`    | não         | texto                  | `Loot from %dim% stays behind` | Mostrada na barra de ação quando pelo menos um item foi largado. `%dim%` é o `name` da passagem e `%count%` o número de itens. Vazio não mostra nada                                           |

As passagens também protegem as dimensões do próprio jogo: uma passagem cujo `dimension` seja `minecraft:the_nether` fica na frente de todo portal do Nether.

**Passagens para rotas.** Uma [rota](03-blocks-and-items-1.md#rotas) cita uma passagem em `gate` e fica trancada para um jogador até a passagem estar aberta para ele, com os mesmos escopos, regras de desbloqueio e mensagens de um portal. Dê a mesma passagem a todas as rotas de uma rede para trancar a rede inteira. Para abrir uma passagem gastando um item em uma rota, liste o bloco da rota em `portalBlocks` e dê à passagem um item `consume`. Esta passagem não tem `dimension`, e um bloco de rota a cita com `"gate": "mypack:northgate_network"`:

```json
{
  "name": "Northgate Network",
  "scope": "player",
  "unlock": { "consume": "minecraft:emerald", "consumeCount": 3 },
  "portalBlocks": ["mypack:northgate"]
}
```

`/rdplserver gate list` mostra `-` para uma passagem sem dimensão.

**Ad Astra.** Na 1.20.1 e na 1.21.1, um planeta atrás de uma passagem fica oculto na tela de planetas do Ad Astra para o jogador que a passagem barra, e um pouso ali é recusado. Uma construção de estação atrás de passagem é recusada pelo servidor, embora o botão "+" da estação continue desenhado enquanto o seu pai estiver bloqueado. Veja [Planetas do Ad Astra](#planetas-do-ad-astra).

## O mundo profundo

*o mundo*

O overworld pode ser mais alto ou mais profundo do que o jogo o faz, e o espaço que se abre sob o terreno é preenchido com uma geração própria. Quatro chaves de `terrain` fazem isso, no bloco `settings` de um modelo de mundo como as demais; uma dimensão do pacote faz o mesmo com `minHeight` e `maxHeight` em seu próprio `terrain`.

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

| Chave            | Valor                                                         | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                                          |
| ---------------- | ------------------------------------------------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldMinHeight` | int, múltiplo de 16, até -2032                                | `-64`  | O bloco mais baixo do overworld. O fundo do próprio jogo é -64; mais baixo cria um mundo profundo sob o terreno do vanilla, de pedra maciça até que a camada de worldgen a escave ou `noiseCaves` leve as cavernas do jogo para baixo. Só é aplicado pelo preset gerado, então um mundo criado antes do pacote mantém sua altura                                                   |
| `worldMaxHeight` | int, múltiplo de 16, até 2032 e no máximo 4064 acima do fundo | `320`  | O bloco acima do topo do overworld. O topo do próprio jogo é 320; mais alto deixa céu aberto acima do terreno do vanilla                                                                                                                                                                                                                                                           |
| `deepStone`      | nome de bloco                                                 | nenhum | O bloco de que é feito o mundo abaixo do terreno do vanilla quando o fundo vai abaixo de -64, como a ardósia abissal própria de um pacote. Ele se mistura à ardósia abissal ao longo das oito camadas abaixo de -64, como a ardósia abissal se mistura à pedra. Vazio mantém a pedra                                                                                               |
| `noiseCaves`     | `off`, `deep` ou `world`                                      | `off`  | Onde as cavernas, túneis, noodles e aquíferos do jogo continuam quando o fundo vai abaixo de -64: `off` mantém o mundo sob o terreno do vanilla como pedra profunda maciça para a camada de worldgen escavar, `deep` os leva até o fundo com os lagos de lava movidos para as dez camadas inferiores, `world` significa o mesmo nesta versão porque o terreno do vanilla já os tem |

O mundo profundo é onde as entradas de worldgen, as regiões de cavernas e os grupos de dureza do próprio pacote fazem seu trabalho: `minHeight` e `maxHeight` em uma entrada alcançam tão fundo quanto o fundo do mundo vai. As características colocadas do próprio jogo ficam no terreno do vanilla: uma cuja altura conta a partir do fundo do mundo, entre elas os diamantes e a redstone inferior do jogo, ainda conta a partir de -64, e uma colocação que cairia abaixo de -64 é deixada de fora, como em um mundo cujo fundo é -64. As chaves da 1.12.2 `deepRavines`, `oreVeins` e o próprio mundo rubic não têm equivalente aqui, já que a geração própria deste motor já alcança do fundo ao teto.

## Terra do céu

*o mundo*

Com `worldMaxHeight` acima de 320, o céu aberto acima do terreno do vanilla pode ser preenchido com terra própria. `skyStone` a liga, e o ruído de cavernas do próprio jogo lhe dá forma: o que seria caverna embaixo é sólido em cima, e o céu se junta em ilhas flutuantes. As chaves vão no bloco `settings` de um modelo de mundo; uma dimensão do pacote com `maxHeight` acima de 320 também as aceita.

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

| Chave          | Valor                 | Padrão    | O que faz                                                                                                                                                                                                                                                                                             |
| -------------- | --------------------- | --------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skyStone`     | nome de bloco         | nenhum    | O bloco de que é feito o céu acima do terreno do vanilla quando `worldMaxHeight` passa de 320, moldado em terra flutuante pelo ruído de cavernas do jogo, de modo que o que é caverna embaixo é ilha em cima. O topo e o enchimento vêm da regra de superfície de cada bioma. Vazio deixa o céu vazio |
| `skyShape`     | `islands` ou `caves`  | `islands` | No que o céu acima do terreno do vanilla é moldado: `islands` para terra flutuante, ou `caves` para rocha sólida atravessada por cavernas. Só vale quando `skyStone` nomeia um bloco                                                                                                                  |
| `skyIslands`   | número, -1.0 a 1.0    | `0.5`     | Com que facilidade o céu se junta em ilhas, de -1 para terra quase contínua a 1 para céu vazio. Menor espalha a terra por mais do céu, maior deixa menos peças e menores. Só vale quando `skyStone` nomeia um bloco e `skyShape` é `islands`                                                          |
| `skyThickness` | número, 0.0 a 8.0     | `2.0`     | O quanto uma ilha do céu é sólida. Maior preenche as ilhas, menor as esvazia e faz suas bordas sumirem. Só vale quando `skyStone` nomeia um bloco e `skyShape` é `islands`                                                                                                                            |
| `skyHeights`   | lista de dois números | vazio     | O bloco mais baixo e o mais alto que a terra do céu pode alcançar. Vazio preenche o mundo todo acima do terreno do vanilla. Só vale quando `skyStone` nomeia um bloco                                                                                                                                 |
| `skyAnimals`   | booleano              | `true`    | `true`: mobs que não são monstros nascem naturalmente na terra do céu acima do terreno do vanilla, as ilhas do céu acima de tudo. `false`: mantém animais, morcegos e qualquer outro mob que não seja monstro no chão lá embaixo. Spawners não são afetados. Uma chave do grupo `spawning`            |

`skyStone` e `skyShape` também aceitam uma lista, em que um valor solto vale para todas as dimensões e uma entrada escrita como `dimension=value`, como `mypack:skylands=caves`, define só aquela dimensão. O `skyStone`, `skyIslands` e `skyThickness` de um arquivo de bioma mudam a terra do céu sobre esse bioma, e os de uma região de cavernas a mudam dentro da região, acima dos do bioma; uma região de cavernas só chega ao céu onde seu `maxHeight` passa de 320. A terra do céu nunca começa abaixo de 320, e seu topo fica abaixo do teto do mundo. As características de solo do jogo sob uma ilha continuam achando o chão lá embaixo, e cada ilha recebe as plantas, as árvores e os animais do seu bioma.

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](05-creatures-and-hazards.md) · [Próximo →](06-the-world-2.md)
