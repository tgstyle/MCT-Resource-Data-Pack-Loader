[Índice](../../HOWTO.md#português-portugal) · [← Anterior](03-blocks-and-items-1.md) · [Seguinte →](04-crafting-loot-and-trade.md)

## Fluidos

*blocos e itens*

`<namespace>/fluids/*.json`

O caminho do ficheiro é o nome de registo do bloco do fluido. O `name` dá nome ao próprio fluido, ao seu balde e às suas chaves de idioma, e é o caminho do ficheiro, a menos que o ficheiro o defina.

```json
{
  "name": "molten_ruby",
  "still": "mypack:block/molten_ruby_still",
  "flow": "mypack:block/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:block/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "requires": ["mypack"],
  "block": {
    "material": "lava",
    "flammability": 0,
    "fireSpread": 0,
    "quantaPerBlock": 8,
    "potions": ["minecraft:wither,200,0"]
  }
}
```

| Chave         | Obrigatório | Valor                                         | Predefinição            | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------- | ----------- | --------------------------------------------- | ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | não         | texto                                         | o nome do ficheiro      | O nome de registo do fluido e do seu balde (`<name>_bucket`); o bloco mantém o caminho do ficheiro                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `still`       | não         | caminho de textura                            | água parada do vanilla  | Textura do fluido parado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `flow`        | não         | caminho de textura                            | água a fluir do vanilla | Textura do fluido a fluir                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `color`       | não         | cor hexadecimal                               | nenhum                  | Tom aplicado a essas texturas. Nas texturas de água predefinidas, é multiplicado pelo azul da água da 1.12.2, por isso uma cor escolhida para a 1.12.2 tem o mesmo aspeto aqui                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `bucket`      | não         | booleano                                      | `true`                  | `true`: regista um balde para ele. `false`: não regista                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `luminosity`  | não         | 0 a 15                                        | `0`                     | Luz emitida                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `density`     | não         | número inteiro                                | `1000`                  | Um valor negativo flutua para cima, como um gás                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `temperature` | não         | número inteiro, kelvin                        | `300`                   | A água é 300, a lava 1300                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `viscosity`   | não         | número inteiro                                | `1000`                  | Com que lentidão flui: o fluido avança uma vez a cada viscosity / 200 ticks. A água é 1000, a lava 6000                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `gaseous`     | não         | booleano                                      | `false`                 | `true`: tratado como um gás. `false`: não é                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `creativeTab` | não         | nome de separador                             | nenhum                  | O separador em que aparece o balde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `rarity`      | não         | `common`, `uncommon`, `rare`, `epic`          | `common`                | A raridade do fluido. Uma cor do chat não é aceite aqui: regista "Unknown rarity" no log e usa-se `common`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `overlay`     | não         | caminho de textura                            | nenhum                  | Textura desenhada num lado do fluido que assenta contra uma face sólida, como vidro. O RDPL não acrescenta entrada de atlas para ela: mantenha-a em `textures/block/`, ou acrescente-a ao atlas de blocos do pacote                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `fillSound`   | não         | nome de som                                   | o som de encher balde   | Tocado quando o fluido é recolhido. Um som que não existe é registado no log e usa-se a predefinição                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `emptySound`  | não         | nome de som                                   | o som de esvaziar balde | Tocado quando o fluido é despejado, com a mesma alternativa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `isFinite`    | não         | booleano                                      | nenhum                  | Não faz nada nesta versão e regista um aviso no log                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `block`       | não         | objeto                                        |                         | O bloco do fluido. `material` (`water`): `water` pode ser nadada e nela é possível afogar-se, faz flutuar barcos, apaga criaturas a arder, mantém a terra cultivada húmida e evapora-se quando despejada no Nether; `lava` pega fogo a tudo o que nela se encontre, não pode ser nadada nem nela é possível afogar-se e usa os sons do balde de lava; qualquer outro material não faz nada disto. `flammability` (`0`) e `fireSpread` (`0`): com que facilidade o fogo consome o bloco e se espalha a partir dele. `quantaPerBlock` (`0`, lido como 8): até onde corre a partir de uma fonte, um bloco a menos do que o número, como na 1.12.2; aqui os fluidos chegam a 1, 2, 3 ou 7 blocos, por isso 4 e 5 correm 3 blocos e 6 e acima correm 7. `potions` (nenhum, uma lista de efeitos dados a tudo o que nele se encontre, cada um escrito `potion,duration,amplifier` com uma quarta parte opcional `true` para um efeito ambiente) |
| `requires`    | não         | lista de ids de mods ou namespaces de pacotes | nenhum                  | O ficheiro é ignorado, a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

### Fluxo

As chaves de fluxo ficam em `block`, ao lado de `material`. Uma chave omitida mantém o valor do próprio fluido, por isso um fluido sem nenhuma delas flui como flui hoje.

```json
{
  "name": "acid",
  "block": {
    "material": "lava",
    "flowTicks": 10,
    "spread": 5,
    "infinite": false,
    "byDimension": [
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true }
    ]
  }
}
```

| Chave         | Obrigatória | Valor           | Padrão                       | O que faz                                                                                                                                                                          |
| ------------- | ----------- | --------------- | ---------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | não         | int, 1 ou mais  | a partir de `viscosity`      | Ticks entre os passos do fluxo. Tem prioridade sobre `viscosity` só para o fluxo                                                                                                   |
| `spread`      | não         | int, de 1 a 15  | a partir de `quantaPerBlock` | Blocos que uma fonte alcança para os lados. Tem prioridade sobre `quantaPerBlock`. As versões modernas param em 7 e registam um aviso                                              |
| `infinite`    | não         | booleano        | `false`                      | `true`: duas fontes ao lado de um bloco a correr, com sólido ou uma fonte para além dele, criam uma nova fonte. `false`: isto não acontece                                         |
| `infiniteIn`  | não         | objeto          | nenhum                       | `biomes` e/ou `dimensions`: onde duas fontes ao lado de um bloco a correr criam uma nova fonte mesmo com `infinite` a `false`. Acrescenta-se a `infinite`, nunca o retira          |
| `byDimension` | não         | lista de linhas | nenhum                       | A primeira linha cujas `dimensions` coincidirem ganha. Cada linha exige `dimensions` e pode definir `flowTicks`, `spread` e `infinite`. Uma chave omitida volta ao valor do fluido |

### Criaturas

As chaves de criatura ficam em `block.creatures` e aplicam-se às entidades vivas no fluido. Uma chave omitida mantém o que o material do fluido faz hoje.

```json
{
  "block": {
    "creatures": { "damage": 2.0, "damageEvery": 20, "damageType": "magic", "fireSeconds": 0, "drown": true, "swim": true, "push": 0.007, "drag": 0.6 }
  }
}
```

| Chave         | Obrigatória | Valor            | Padrão                                               | O que faz                                                                                                                                                                                                                                                        |
| ------------- | ----------- | ---------------- | ---------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `damage`      | não         | float            | nenhum, 4 na lava                                    | Dano a cada tick de `damageEvery`. Num material lava, definir `damage` ou `fireSeconds` desliga a queimadura de lava embutida, por isso estas chaves decidem sozinhas                                                                                            |
| `damageEvery` | não         | int, 1 ou mais   | `20`                                                 | Ticks entre os golpes, contados pelo contador de ticks da entidade                                                                                                                                                                                               |
| `damageType`  | não         | texto            | `generic`                                            | `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor` ou `generic`. Na 1.12.2, qualquer outro nome cria uma fonte de dano com esse nome. As versões modernas aceitam um id de tipo de dano, e um id desconhecido regista um erro e usa `generic` |
| `fireSeconds` | não         | int, 0 ou mais   | `0`, ou 15 na lava                                   | Põe a entidade em chamas durante este número de segundos. As entidades imunes ao fogo saltam isto                                                                                                                                                                |
| `drown`       | não         | booleano         | `true` na água, senão `false`                        | `true`: o ar acaba com a cabeça no fluido, e a barra de ar aparece. `false`: não acaba                                                                                                                                                                           |
| `swim`        | não         | booleano         | `true` na água, senão `false`                        | `true`: movimento de nado. Também apaga o fogo e zera a distância de queda, como a água faz. `false`: não nada                                                                                                                                                   |
| `push`        | não         | float, 0 ou mais | o empurrão do fluxo da água na água, senão desligado | Empurra a entidade ao longo do fluxo nesta escala. `0` é desligado                                                                                                                                                                                               |
| `drag`        | não         | float, 0 a 1     | nenhum                                               | Multiplica o movimento da entidade a cada tick. `0.6` dá a lentidão da lava em qualquer versão                                                                                                                                                                   |

### Itens no chão

As chaves de item ficam em `block.items` e aplicam-se aos itens largados caídos no fluido. Uma chave omitida mantém o que o material do fluido faz hoje.

```json
{
  "block": {
    "items": { "burn": false, "dissolve": 0.02, "immune": ["minecraft:gold_ingot"], "drift": 0.02, "buoyancy": 0.05 }
  }
}
```

| Chave      | Obrigatória | Valor                | Padrão                        | O que faz                                                                                                   |
| ---------- | ----------- | -------------------- | ----------------------------- | ----------------------------------------------------------------------------------------------------------- |
| `burn`     | não         | booleano             | `true` na lava, senão `false` | `true`: dano de queimadura até o item ser destruído. `false`: sem dano de queimadura                        |
| `dissolve` | não         | float, 0 a 1         | `0`                           | Probabilidade a cada verificação de o item ser destruído. Uma verificação a cada tick em que o item se move |
| `immune`   | não         | lista de ids de item | nenhum                        | Itens que a queimadura e a dissolução deixam em paz. A deriva e a flutuação ainda os movem                  |
| `drift`    | não         | float                | nenhum                        | Empurrão extra ao longo do fluxo. Um fluido parado não tem fluxo, por isso a deriva não faz nada ali        |
| `buoyancy` | não         | float                | nenhum                        | Somado ao movimento para cima a cada tick. `0.05` vence a gravidade                                         |

Em 26.1.2, um item largado afunda num fluido quando nenhuma chave está definida. Ver Notas de versão.

### Reações

As reações ficam em `block.reactions` como uma lista de regras. Uma regra procura um bloco ou fluido em contacto com o fluido e muda algo quando encontra um. As regras são testadas pela ordem da lista, e no máximo uma regra dispara por verificação. Uma regra que não passa no seu `chance` deixa a seguinte tentar.

```json
{
  "block": {
    "reactions": [
      { "touching": "minecraft:water", "source": "minecraft:obsidian", "flowing": "minecraft:cobblestone", "sound": "minecraft:block.lava.extinguish", "particles": "minecraft:large_smoke" },
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt" },
      { "touching": "minecraft:tnt", "explosion": { "power": 4, "fire": false, "grief": true, "at": "touching" }, "source": "minecraft:air", "flowing": "minecraft:air" },
      { "touching": ["#minecraft:logs", "minecraft:hay_block"], "becomes": "minecraft:air", "chance": 0.1, "interval": 200, "drops": false }
    ]
  }
}
```

Os ids de bloco nestes exemplos são nomes modernos.

```json
{
  "touching": "minecraft:water",
  "becomes": "minecraft:cobblestone",
  "function": {
    "runs": "mypack:steam_puff",
    "scriptFile": "scripts/steam.js",
    "args": { "volume": 0.4 }
  }
}
```

| Chave          | Obrigatória | Valor                                                   | Padrão        | O que faz                                                                                                                                                                                                                                                                                                                                                                                   |
| -------------- | ----------- | ------------------------------------------------------- | ------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `touching`     | sim         | id de bloco, id de fluido, `#tag` ou uma lista destes   | nenhum        | O bloco ou fluido que a regra procura. Um id de fluido coincide tanto com a sua fonte como com os blocos a correr. Uma entrada que não nomeia nada regista um erro, e uma regra sem entrada utilizável é descartada                                                                                                                                                                         |
| `faces`        | não         | lista de `down`, `up`, `north`, `south`, `west`, `east` | todas as seis | Que lados do fluido contam. Vale a primeira coincidência, nessa ordem                                                                                                                                                                                                                                                                                                                       |
| `chance`       | não         | float, 0 a 1                                            | `1`           | Sorteado a cada verificação. Uma falha deixa a regra seguinte tentar                                                                                                                                                                                                                                                                                                                        |
| `interval`     | não         | int, 20 ou mais                                         | desligado     | Volta a verificar um contacto parado a cada tantos ticks. Sem ele, uma poça parada não reage; ver as notas abaixo                                                                                                                                                                                                                                                                           |
| `becomes`      | não         | estado de bloco                                         | nenhum        | Em que se transforma o bloco tocado                                                                                                                                                                                                                                                                                                                                                         |
| `drops`        | não         | booleano                                                | `false`       | `true`: o bloco tocado larga os seus itens quando `becomes` o substitui. `false`: não larga                                                                                                                                                                                                                                                                                                 |
| `source`       | não         | estado de bloco                                         | nenhum        | Em que se transforma este ponto quando é uma fonte. `minecraft:air` consome o fluido                                                                                                                                                                                                                                                                                                        |
| `flowing`      | não         | estado de bloco                                         | nenhum        | Em que se transforma este ponto quando está a correr                                                                                                                                                                                                                                                                                                                                        |
| `explosion`    | não         | objeto                                                  | nenhum        | Uma explosão. `power` (um float acima de 0, obrigatório), `fire` (`false`), `grief` (`true`), `at` (`touching` ou `self`, predefinido `touching`). Com `grief` definido como `false`, fere entidades e deixa os blocos                                                                                                                                                                      |
| `sound`        | não         | id de som                                               | nenhum        | Tocado no ponto                                                                                                                                                                                                                                                                                                                                                                             |
| `particles`    | não         | nome de partícula                                       | nenhum        | Enviado pelo servidor no ponto                                                                                                                                                                                                                                                                                                                                                              |
| `function`     | não         | id de função ou objeto                                  | nenhum        | Executada no ponto, na sua dimensão, com nível de permissão 2, sem saída. A forma de objeto aceita `runs`, `script` ou `scriptFile`, `args` e `include`, todos opcionais. A função corre primeiro e depois o script, com `pos` e `state` ligados, como em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). Um script que falha é registado e não altera nada |
| `dimensions`   | não         | lista de nomes de dimensões                             | qualquer      | A regra só é testada nestas dimensões. Os mesmos nomes de `byDimension`                                                                                                                                                                                                                                                                                                                     |
| `environments` | não         | lista de nomes de ambientes                             | qualquer      | A regra só é testada onde um destes ambientes está ativo no fluido. Quando `dimensions` também está definido, ambos têm de coincidir                                                                                                                                                                                                                                                        |

Uma regra sem nenhum de `becomes`, `source`, `flowing`, `explosion`, `sound`, `particles` ou `function` é descartada com um erro.

Uma poça parada não reage a menos que uma regra defina `interval`. Sem ele, uma regra é verificada quando o fluido corre, é colocado ou um vizinho muda, o que basta para um bloco encostado a uma poça. Com `interval`, o servidor encontra os contactos parados por tick aleatório e mantém-nos numa lista de vigilância, voltando a verificar cada um a cada `interval` ticks até o contacto desaparecer. Um contacto já presente quando o mundo carrega é encontrado após cerca de 1365 ticks (68 segundos) em média. Os ticks aleatórios precisam de um jogador perto, e um `randomTickSpeed` de 0 interrompe a procura. A lista de vigilância não é guardada, por isso a procura recomeça após um reinício.

As reações usam um orçamento que se repõe a cada tick: 16 pontos por chunk e 256 por dimensão por predefinição, ambos definidos na config. Uma alteração de bloco custa 1, uma função 4 e uma explosão 16. Uma verificação acima do orçamento é tentada de novo no tick seguinte. Uma reação cujo custo é maior que o orçamento inteiro corre sozinha num chunk que ainda não gastou nada. Quando a lista de vigilância está cheia, no seu padrão de 4096 por dimensão, a verificação é descartada e um aviso é registado uma vez por sessão. A config pode subir ou descer estes limites.

Os nomes que começam por `#` são tags. Nas versões modernas coincidem com uma tag de bloco, como `#minecraft:logs`. A 1.12.2 não tem tags de bloco, por isso aí o `#` lê um nome do dicionário de minérios, e uma pequena tabela associa as tags vanilla que têm um, como `#minecraft:logs` a `logWood`. Um `#` desconhecido regista um erro e não coincide com nada.

### Regras sobre água e lava

`<namespace>/fluid_rules/*.json`

Um ficheiro aqui liga reações à água ou à lava vanilla, sem mixin. A sua chave `fluid` nomeia o fluido, `minecraft:water` ou `minecraft:lava`, e `reactions` aceita a mesma lista da tabela Reações acima. Uma regra num fluido vanilla não tem `interval`, porque a RDPL não tem um temporizador que possa usar nesses fluidos. Uma regra dispara quando um contacto é feito ou muda, e a mistura de água e lava do próprio vanilla corre primeiro, o que um pacote não consegue impedir.

```json
{
  "fluid": "minecraft:water",
  "reactions": [
    { "touching": "mypack:iron_grate", "becomes": "mypack:rusty_grate", "chance": 0.25 }
  ],
  "infinite": {
    "biomes": ["minecraft:river", "#minecraft:is_ocean"],
    "dimensions": ["minecraft:overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#minecraft:is_river"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

Um fluido do pacote não precisa deste ficheiro para os seus próprios contactos. As suas `reactions` já nomeiam o fluido vanilla que encontra.

Com `rain`, a chuva transforma a água pouco funda em fontes. Sempre que o vanilla escolhe uma coluna para a neve ou um caldeirão num chunk carregado perto de um jogador e está a chover aí, a água que corre no topo dessa coluna, a céu aberto, pode tornar-se fonte. Quando vários ficheiros têm `rain`, decide o primeiro que corresponde à coluna.

Estas regras funcionam com `vanillaClients`. São apenas estado do servidor, por isso um cliente simples não precisa de nada do pacote. Uma regra que nomeia um bloco que o servidor não regista é descartada com o seu erro.

| Chave                 | Obrigatória | Valor                     | Padrão             | O que faz                                                                                                                                                                                                                            |
| --------------------- | ----------- | ------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `infinite`            | não         | objeto                    | nenhum (vanilla)   | `fluid` tem de ser `minecraft:water`. Duas fontes ao lado de um bloco que corre formam uma terceira só nos sítios listados; noutros nunca. Chave omitida: regra vanilla em todo o lado. Os ficheiros de lava ignoram-na com um erro. |
| `infinite.biomes`     | não         | lista de texto            | qualquer bioma     | IDs de bioma, ou `#` seguido de uma tag de bioma.                                                                                                                                                                                    |
| `infinite.dimensions` | não         | lista de texto            | qualquer dimensão  | Os mesmos nomes de `byDimension`. Quando se dão as duas listas, o sítio tem de coincidir com ambas.                                                                                                                                  |
| `rain`                | não         | objeto                    | nenhum (desligado) | `fluid` tem de ser `minecraft:water`. Transforma a água que corre em fonte enquanto chove sobre ela, como descrito acima. Os ficheiros de lava ignoram-na com erro, e uma chave desconhecida nela descarta a entrada com erro.       |
| `rain.biomes`         | não         | lista de texto            | qualquer bioma     | Igual a `infinite.biomes`.                                                                                                                                                                                                           |
| `rain.dimensions`     | não         | lista de texto            | qualquer dimensão  | Igual a `infinite.dimensions`.                                                                                                                                                                                                       |
| `rain.chance`         | não         | número inteiro, 1 ou mais | 160                | Uma em cada tantas colunas escolhidas converte-se. Quanto menor, mais rápido; 1 converte cada coluna escolhida.                                                                                                                      |
| `rain.maxLevel`       | não         | número inteiro, 1 a 7     | 4                  | A água que corre do nível 1 até este nível converte-se. O nível 1 fica junto a uma fonte e o 7 é a borda mais fina. A água que cai nunca converte-se.                                                                                |
| `rain.minHeight`      | não         | número inteiro            | nenhum             | Y mais baixo em que o bloco de água pode estar.                                                                                                                                                                                      |
| `rain.maxHeight`      | não         | número inteiro            | nenhum             | Y mais alto em que o bloco de água pode estar.                                                                                                                                                                                       |
| `rain.seaLevel`       | não         | verdadeiro ou falso       | falso              | `true`: só converte a água ao nível do mar do mundo ou abaixo dele.                                                                                                                                                                  |
| `rain.inClaims`       | não         | verdadeiro ou falso       | verdadeiro         | `false`: a água dentro de um claim nunca converte.                                                                                                                                                                                   |

A regra de jogo `water_source_conversion` continua a aplicar-se onde a lista o permite. O sítio é testado em cada fonte vizinha.

### Notas de versão

- **Alcance.** A 1.12.2 aceita um `spread` até 15. As versões modernas param em 7 e registam um aviso, já que o nível de fluido delas guarda apenas 8 quantidades.
- **Itens na lava.** Na 1.12.2, um item largado num fluido de material lava queima e salta com o som de queimadura. Nas versões modernas não salta.
- **Itens a afundar.** Na 1.12.2 e na 26.1.2, um item largado afunda num fluido quando nenhuma chave está definida. Na 1.20.1, 1.21.1 e 26.2 flutua devagar. `buoyancy` torna todas as versões iguais.
- **Chaves de movimento.** `drag`, `drift` e `buoyancy` são aplicados pelo mod em todas as versões, não pelo código de fluidos do jogo. `push` também, na 1.12.2, e define a corrente do fluido nas versões modernas. Um cliente com outro pacote sofre rubber-banding, como aconteceria com qualquer conteúdo que não coincide.
- **Fluidos de lava e movimento.** Na 1.12.2, um fluido de lava move as criaturas com a física da lava, ou como em terra firme quando tem uma chave de criatura ou item que substitui a sua queimadura. Nas versões modernas, as criaturas movem-se em qualquer fluido que não seja água com a física da água.
- **Vista no fluido.** Com a cabeça num fluido, um material lava enevoa a vista a cerca de um bloco e qualquer outro material a cerca de 20. A sobreposição subaquática aparece quando `drown` é `true`, ou num material água quando `drown` é omitido.
- **Valores de fluido na 26.4.1.** Um fluido ali não guarda valores de temperatura, densidade, viscosidade nem gaseoso. Num ficheiro de fluido, uma `temperature` ou `density` diferente da predefinição regista um aviso e só o sinal de `density` é mantido, enquanto `viscosity` continua a definir a velocidade do fluxo. Numa [substituição](#propriedades-de-fluidos), as quatro não fazem nada e registam um aviso.

## Materiais, separadores, sons, tags

*blocos e itens*

`<namespace>/materials/*.json`

O caminho do ficheiro é o nome do material, que um item de ferramenta ou armadura indica depois em `material`.

Na 26.x, só um material chamado `minecraft:leather`, `minecraft:chainmail`, `minecraft:iron`, `minecraft:gold`, `minecraft:diamond`, `minecraft:turtle`, `minecraft:netherite` ou `minecraft:armadillo` toma emprestados os valores de um material de armadura já existente; qualquer outro nome, incluindo um que coincida com o material próprio de outro mod, constrói em vez disso um material personalizado a partir deste ficheiro.

```json
{
  "harvestLevel": 3,
  "durability": 1200,
  "efficiency": 9.0,
  "damage": 3.5,
  "enchantability": 18,
  "repairItem": "mypack:ruby",
  "reduction": [3, 6, 8, 3],
  "toughness": 2.0,
  "equipSound": "item.armor.equip_diamond",
  "armorTexture": "mypack:ruby"
}
```

| Chave            | Obrigatório | Valor                    | Predefinição            | O que faz                                                                                                                                                                               |
| ---------------- | ----------- | ------------------------ | ----------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | não         | 0 a 4                    | `1`                     | Nível da ferramenta. 0 madeira, 1 pedra, 2 ferro, 3 diamante, 4 netherite                                                                                                               |
| `durability`     | não         | número inteiro           | `250`                   | Utilizações até partir                                                                                                                                                                  |
| `efficiency`     | não         | número decimal           | `6.0`                   | Velocidade de mineração. O diamante é 8                                                                                                                                                 |
| `damage`         | não         | número decimal           | `2.0`                   | Bónus de dano de ataque                                                                                                                                                                 |
| `enchantability` | não         | número inteiro           | `14`                    | Quão bons são os encantamentos. O ouro é 22                                                                                                                                             |
| `repairItem`     | não         | nome de item ou `#tag`   | nenhum                  | O que repara numa bigorna uma ferramenta feita com ele. Um valor com `#` é uma tag de item, como `#c:nether_stars`. A armadura feita com ele não é reparada desta forma, como na 1.12.2 |
| `reduction`      | não         | lista de quatro inteiros | `[2, 5, 6, 2]`          | Pontos de armadura, pela ordem botas, calças, peitoral, capacete                                                                                                                        |
| `toughness`      | não         | número decimal           | `0.0`                   | Resistência da armadura, como o diamante tem                                                                                                                                            |
| `equipSound`     | não         | nome de som              | `item.armor.equip_iron` | Som ao vestir a armadura                                                                                                                                                                |
| `armorTexture`   | não         | prefixo de textura       | o nome do ficheiro      | A textura da armadura vestida, lida de `textures/models/armor/<name>_layer_1.png` e `_layer_2.png` sob esse namespace                                                                   |

### Separadores criativos

*materiais, separadores, sons, tags*

`<namespace>/tabs/*.json`

Blocos, itens e baldes indicam o seu separador em `creativeTab`. Um id completo, como `mypack:rubypack` ou `minecraft:combat`, é usado tal como está escrito. Um nome simples é lido como a 1.12.2 lia a etiqueta de um separador: `buildingBlocks` vai para `minecraft:building_blocks`, `decorations` para `minecraft:functional_blocks`, `redstone` para `minecraft:redstone_blocks`, `transportation` e `tools` para `minecraft:tools_and_utilities`, `misc` e `materials` para `minecraft:ingredients`, `food` e `brewing` para `minecraft:food_and_drinks`, e `combat` para `minecraft:combat`, e qualquer outro nome simples é o separador `<namespace>:<name>` no namespace do ficheiro que o indica. Um separador que nenhum ficheiro declare é criado para ti, com o título tirado de `itemGroup.<namespace>.<name>` e mostrando o primeiro item que contém. O caminho do ficheiro de um separador é o nome do separador, a menos que `label` o substitua.

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| Chave      | Obrigatório | Valor            | Predefinição       | O que faz                                                                                                                                          |
| ---------- | ----------- | ---------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `label`    | não         | texto            | o nome do ficheiro | O id do separador: os blocos e itens indicam-no em `creativeTab`, e o nome mostrado vem de `itemGroup.<namespace>.<label>` nos ficheiros de idioma |
| `icon`     | não         | nome de item     | nenhum             | O item mostrado no separador                                                                                                                       |
| `requires` | não         | lista de strings | nenhum             | Ids de mods, namespaces de pacotes ou opções `config:` que têm de estar todos presentes, senão o ficheiro é ignorado                               |

### Sons

*materiais, separadores, sons, tags*

`<namespace>/sounds/*.json`

O nome do ficheiro é à tua escolha, só a pasta é lida, e vários ficheiros acumulam-se.

Um ficheiro aqui regista um evento de som com o nome do ficheiro, e o seu conteúdo não é lido. O áudio vem do `assets/<namespace>/sounds.json` do próprio pacote, no formato do vanilla, por isso inclui os dois, o índice em `assets` e os eventos em `data`.

### Tags

*materiais, separadores, sons, tags*

`<namespace>/tags/<kind>/*.json`

As tags são o formato do próprio jogo na pasta do próprio jogo, e um pacote inclui-as como o faria num pacote de dados: `tags/items/ores/ruby.json` (1.21.1: `tags/item/`) com `{ "values": ["mypack:ruby_ore"] }` põe o minério em `mypack:ores/ruby`, e um ficheiro em `data/forge/tags/items/ores/ruby.json` (1.21.1: `data/c/...`) acrescenta à tag de convenção partilhada que todos os mods leem. Os blocos e itens do próprio pacote indicam as suas nas `tags` da variante, e os ficheiros são escritos para ti; um `harvestTool` e um `harvestToolLevel` escrevem as tags `mineable` e `needs_*_tool` da mesma forma.

O dicionário de minérios da 1.12.2 é aquilo que as tags substituíram. Os seus nomes mapeiam-se nas tags de convenção: `oreRuby` é `forge:ores/ruby` na 1.20.1 e `c:ores/ruby` na 1.21.1, `ingotCopper` é `ingots/copper`, `gemRuby` é `gems/ruby`, `dustX` é `dusts/x`, `nuggetX` é `nuggets/x`, `blockX` é `storage_blocks/x`, e `logWood`, `plankWood` e `stickWood` são os `minecraft:logs` e `minecraft:planks` do próprio jogo e o `rods/wooden` de convenção. O `"remove": [...]` de um ficheiro de tag retira entradas individuais de uma tag, e `"replace": true` com um `"values": []` vazio esvazia-a, por isso uma tag de um pacote inferior ou de um mod pode ser reduzida ou limpa. Para retirar itens de todas as tags de uma só vez, e de jogo, usa [Blocos e itens desativados](04-crafting-loot-and-trade.md#blocos-e-itens-desativados).

**Cópia por padrão.** Um ficheiro em `<namespace>/tag_copies/item/*.json` para tags de itens ou `<namespace>/tag_copies/block/*.json` para tags de blocos (um ficheiro em qualquer outro sítio dentro de `tag_copies` é ignorado com uma linha no log, e o nome do ficheiro é à tua escolha) não lista nomes. Acrescenta a uma tag todos os itens ou blocos cujo id case com um padrão, para que um pacote possa encher uma tag sem listar cada membro. `tag` e `from` são ids de tags, `#` à frente é permitido (`#mypack:rubies`), e um `from` que não seja um id válido é registado no log e o ficheiro ignorado. O log diz "Tag copy".

```json
{
  "tag": "mypack:all_logs",
  "matches": "^minecraft:(oak|birch)_log$",
  "from": "minecraft:logs"
}
```

| Chave     | Obrigatório | Valor             | Predefinição | O que faz                                                                                                                                                                                                                                                                            |
| --------- | ----------- | ----------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `tag`     | sim         | id de tag         |              | A tag que recebe os itens ou blocos                                                                                                                                                                                                                                                  |
| `matches` | sim         | expressão regular |              | Um padrão Java testado com uma pesquisa contra o id de cada item ou bloco, escrito `namespace:path`, por isso casa em qualquer ponto do id a menos que comece por `^` ou acabe em `$`. Um ficheiro sem padrão, ou com um que não é uma expressão válida, é ignorado e o log diz isso |
| `from`    | não         | id de tag         | nenhum       | Copia só dos membros já nesta tag. Se omitido, cada item ou bloco do jogo é testado e cada correspondência entra em `tag`. Uma tag `from` sem membros regista um erro e não copia nada                                                                                               |

A cópia corre uma vez, depois de todos os mods terem registado os seus itens e depois de aplicados os ficheiros simples acima. Um padrão que não case com nada é registado como aviso e o ficheiro não faz nada.

## Substituições de propriedades

*blocos e itens*

`<namespace>/overrides/<target>/<name>.json`

O caminho nomeia o alvo: tudo o que vem depois de `overrides/` é o namespace e o nome do bloco, item ou tipo de poção que está a ser alterado.

Em todos os outros sítios, um pacote substitui um ficheiro ou acrescenta um. Uma substituição não faz nem uma coisa nem outra: altera as propriedades de um bloco, item ou tipo de poção que já existe, do vanilla ou de um mod, sem tocar em nenhum dos seus ficheiros. O caminho nomeia o alvo, por isso `overrides/minecraft/stone.json` altera `minecraft:stone`, e `overrides/tconstruct/<name>.json` altera o bloco desse mod da mesma forma.

Um ficheiro de substituição pode usar um seletor no lugar do caminho: `"items": [...]`, `"blocks": [...]` ou `"fluids": [...]`. Com um seletor, o caminho deixa de nomear o alvo e limita-se a nomear o ficheiro. As chaves de item chegam então a cada item selecionado, as de bloco a cada bloco selecionado e as [chaves de fluido](#propriedades-de-fluidos) a cada fluido selecionado. As entradas de `items` e `blocks` são nomes de item ou de bloco, `ns:*`, `#tag` e `@tab:<name>`; as de `fluids` são ids de fluido, caminhos ou `*`. `effects` continua a aceitar apenas caminho e é ignorado, com erro, num ficheiro com seletor. `weight` usa o id próprio de cada item, por isso também funciona com seletores.

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

Todas as chaves, mostradas de uma vez. Um ficheiro real escreve apenas as de que precisa.

```json
{
  "requires": ["tconstruct"],
  "hardness": 0.1,
  "resistance": 3.0,
  "slipperiness": 0.98,
  "light": 10,
  "lightOpacity": 0,
  "soundType": "glass",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "flammability": 5,
  "fireSpread": 5,
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "enchantability": 22,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1, "ambient": false, "showParticles": true }
    ]
  },
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

### Propriedades de blocos

*substituições de propriedades*

Todas as chaves são opcionais e um ficheiro altera apenas o que indica, por isso um ficheiro em `overrides/minecraft/stone.json` com apenas `hardness`, `light` e `soundType` faz a pedra ser minerada quase instantaneamente, brilhar e soar como vidro. Um ficheiro traz chaves de bloco, de item e de poção em conjunto. Estas aplicam-se quando o alvo é um bloco:

| Chave          | Valor                                        | O que faz                                                                                                                                                                                                                                                                    |
| -------------- | -------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`     | número decimal                               | Tempo de mineração, o mesmo valor que a definição de um bloco aceita. Sem `resistance`, também eleva a resistência a explosões para pelo menos o mesmo valor, como a 1.12.2 faz                                                                                              |
| `resistance`   | número decimal                               | Resistência a explosões como a 1.12.2 a lê: o bloco fica com três quintos do valor, por isso `10` dá os `6` da pedra                                                                                                                                                         |
| `slipperiness` | número decimal                               | `0.6` é chão normal, `0.98` é gelo                                                                                                                                                                                                                                           |
| `light`        | `0` a `15`                                   | Luz emitida                                                                                                                                                                                                                                                                  |
| `lightOpacity` | `0` a `15`                                   | Quanta luz o bloco pára                                                                                                                                                                                                                                                      |
| `soundType`    | um dos tipos de som                          | Sons de passos, de colocação e de quebra                                                                                                                                                                                                                                     |
| `harvestTool`  | `pickaxe`, `axe`, `shovel`, `hoe` ou `sword` | O que o extrai depressa, escrito nas tags de ferramentas; `harvestToolLevel`, predefinido `0`, define o nível: 1 pedra, 2 ferro, 3 diamante, 4 e acima netherite. Se o bloco larga algo sem a ferramenta certa fica como o bloco o tem                                       |
| `flammability` | número inteiro                               | Com que facilidade arde; `fireSpread`, predefinido `5`, com que facilidade o fogo lhe chega                                                                                                                                                                                  |
| `randomTick`   | objeto                                       | O bloco transforma-se noutro bloco no seu tick aleatório, com os mesmos `becomes`, `chance` e `sound` que o [`randomTick`](03-blocks-and-items-1.md#chaves-de-ficheiro) de uma definição de bloco. O tick aleatório próprio do bloco, se o tiver, continua a correr primeiro |
| `collision`    | `false` ou seis números, de 0 a 1            | Substitui a caixa contra a qual as entidades colidem, escrita como o [`collision`](03-blocks-and-items-1.md#chaves-de-ficheiro) de uma definição de bloco. `false` deixa-as passar. Funciona em blocos que criam as suas próprias caixas, como vedações, escadas e painéis   |
| `speedFactor`  | número, 0 ou mais                            | Em cada tick que uma entidade passa no bloco, a sua velocidade é multiplicada por este valor, como o [`speedFactor`](03-blocks-and-items-1.md#chaves-de-ficheiro) de uma definição de bloco. Substitui o do próprio bloco, como o da areia das almas                         |
| `jumpFactor`   | número, 0 ou mais                            | Multiplica o salto de um mob ou jogador que salta a partir do bloco, como o [`jumpFactor`](03-blocks-and-items-1.md#chaves-de-ficheiro) de uma definição de bloco. Substitui o do próprio bloco, como o do mel                                                               |
| `creativeTab`  | nome de separador                            | Move o bloco para esse separador, com o nome indicado em [Separadores criativos](#separadores-criativos)                                                                                                                                                                     |

### Propriedades de itens

*substituições de propriedades*

Um item pode receber uma regra de ferramenta com `tool`, por isso `overrides/minecraft/iron_pickaxe.json` com o seguinte faz uma picareta de ferro minerar também tudo o que está na tag de picareta à velocidade 6 e largar o que mina, somando-se ao que já minava:

```json
{
  "tool": { "speed": 6.0, "minesWith": "#minecraft:mineable/pickaxe" }
}
```

| Chave            | Valor                                                                       | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ---------------- | --------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tool`           | objeto                                                                      | Acrescenta uma regra de ferramenta à frente das regras que o item já tem: minera os blocos da tag de blocos `minesWith` à velocidade `speed` e conta como a ferramenta certa para os seus itens largados. O que o item já minerava mantém-se, com as suas outras definições de ferramenta (dano por bloco, velocidade predefinida). As duas chaves são precisas e a tag tem de existir                                             |
| `maxStackSize`   | `1` a `64`                                                                  | Tamanho da pilha                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `maxDamage`      | número inteiro                                                              | Durabilidade                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `containerItem`  | nome de item                                                                | Fica na grelha de criação, tal como acontece com um balde                                                                                                                                                                                                                                                                                                                                                                          |
| `food`           | objeto                                                                      | Torna o item comestível, ver abaixo                                                                                                                                                                                                                                                                                                                                                                                                |
| `weight`         | número a partir de 0                                                        | Peso transportado de um item (para um bloco, do seu item), na unidade dos ficheiros de pesos. Prevalece sobre cada entrada dos ficheiros de pesos. Ver [Pesos de itens](04-crafting-loot-and-trade.md#pesos-de-itens)                                                                                                                                                                                                              |
| `fireResistant`  | `true` ou `false`                                                           | O item largado não arde no fogo nem na lava. `false` remove a resistência ao dano do fogo. Só substitui esta chave no item do pacote                                                                                                                                                                                                                                                                                               |
| `rarity`         | `common`, `uncommon`, `rare`, `epic` ou um nome de cor do chat, como `gold` | Só substitui a `rarity` do item do pacote. Prevalece sobre a `rarity` de cada variante. Uma cor do chat também aparece sobre um `item_name` colorido que o item traga. Um nome desconhecido regista um erro no log e o item passa a `common`                                                                                                                                                                                       |
| `rarityWhen`     | lista de objetos                                                            | Raridade pelos dados ou pelo dano da pilha. Cada entrada precisa de uma `rarity` (os mesmos valores) e de `nbt` (SNBT que os dados personalizados da pilha, `minecraft:custom_data`, têm de conter), `damage` (o valor de dano exato) ou de ambos. Prevalece a primeira entrada que corresponda, e estas entradas são testadas antes das do próprio item do pacote. Uma pilha com um componente de raridade próprio fica como está |
| `glint`          | `true` ou `false`                                                           | Força o brilho de encantamento a ligar ou a desligar                                                                                                                                                                                                                                                                                                                                                                               |
| `full3d`         | `true` ou `false`                                                           | Não faz nada numa substituição e regista um aviso no log. Num ficheiro de item, só escolhe o pai do modelo gerado, quando o pacote não tem modelo próprio para o item                                                                                                                                                                                                                                                              |
| `enchantability` | int, 0 ou mais                                                              | Qualidade dos encantamentos que uma mesa dá ao item, em qualquer item. O ouro é 22. `0` retira a capacidade de encantamento                                                                                                                                                                                                                                                                                                        |
| `creativeTab`    | nome de separador                                                           | Move o item para esse separador, com o nome indicado em [Separadores criativos](#separadores-criativos)                                                                                                                                                                                                                                                                                                                            |
| `harvestLevels`  | objeto de classe de ferramenta para nível                                   | O nível de colheita do item para cada classe de ferramenta que nomear: `pickaxe`, `axe`, `shovel`, `hoe` ou `sword`. Os níveis contam como em `harvestToolLevel`                                                                                                                                                                                                                                                                   |
| `attributes`     | objeto                                                                      | Só substitui os `attributes` do item do pacote. Aceita as mesmas formas que um ficheiro de item: `{"attackDamage": 4}`, ou a forma longa com `amount`, `operation` (`0` a `2`) e `slot` (`mainhand`, `offhand`, `feet`, `legs`, `chest` ou `head`). Sem `slot`, usa-se a ranhura natural do item                                                                                                                                   |
| `repair`         | `false`, ou um id de item, `#tag` ou `*`                                    | Só substitui o `repair` do item do pacote. `false` remove o componente reparável, por isso a reparação na bigorna é recusada. Qualquer outro id de item, `#tag` ou `*` define-o. `true` ou um texto vazio regista um erro e deixa a reparação como está                                                                                                                                                                            |
| `components`     | objeto                                                                      | Componentes do item por id, escritos como os `components` de um item derivado, por exemplo `{"minecraft:max_stack_size": 16}`. Um valor `null` remove o componente. Aplica-se depois das outras chaves do item, por isso prevalece sobre elas. Um componente que não existe ou que não se descodifica regista um erro e é ignorado                                                                                                 |

Um nome que é ao mesmo tempo bloco e item, e o item de todo o bloco colocável é, aceita os dois grupos num só ficheiro:

```json
{
  "hardness": 0.2,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1 }
    ]
  }
}
```

Em `overrides/minecraft/oak_planks.json`, isso faz as tábuas partirem-se quase tão depressa como a terra e permite comê-las. O `food` aceita `heal` (`1`), `saturation` (`0.6`), `alwaysEdible` (`false`; `true` permite comer com a barra de fome cheia) e `effects`, cujas entradas são escritas exatamente como as de um tipo de poção. Um item que já é comida aceita novos `heal`, `saturation` e `alwaysEdible`; `effects` num desses não é suportado, e o registo di-lo. Quando o item comestível coloca um bloco, aponta para o céu para comer, já que apontar para um bloco o coloca: é a ordem de utilização do vanilla, não um erro.

### Propriedades de fluidos

*substituições de propriedades*

Um ficheiro com uma lista `fluids` altera fluidos que já existem. A lista tem ids de fluido, caminhos ou `*` para todos os fluidos, e estas chaves só se aplicam nesse tipo de ficheiro:

```json
{
  "fluids": ["water", "lava"],
  "temperature": 400,
  "density": 1200,
  "viscosity": 2000,
  "luminosity": 5,
  "gaseous": false,
  "color": "3366FF",
  "rarity": "uncommon",
  "unlocalizedName": "mypack.brine"
}
```

| Chave             | Valor                                | O que faz                                                                                                                                                                                                                                       |
| ----------------- | ------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `temperature`     | int, kelvin                          | A temperatura do fluido. Não faz nada na 26.4.1 e regista um aviso no log                                                                                                                                                                       |
| `density`         | int                                  | A densidade do fluido, negativa para um gás. Não faz o fluxo subir. Não faz nada na 26.4.1 e regista um aviso no log                                                                                                                            |
| `viscosity`       | int                                  | Quão devagar flui. A velocidade do fluxo só muda num fluido de outro mod, para uma vez a cada viscosity / 200 ticks; num fluido do pacote, água ou lava, só muda o valor que outros mods leem. Não faz nada na 26.4.1 e regista um aviso no log |
| `luminosity`      | 0 a 15                               | Luz emitida. Os blocos de água e lava do vanilla mantêm a sua própria luz                                                                                                                                                                       |
| `gaseous`         | `true` ou `false`                    | Define o sinal da densidade, negativo para `true`. Não faz nada na 26.4.1 e regista um aviso no log                                                                                                                                             |
| `color`           | cor hexadecimal                      | Tonalidade do fluido. Nunca pinta a água nem a lava do mundo                                                                                                                                                                                    |
| `rarity`          | `common`, `uncommon`, `rare`, `epic` | A raridade do fluido. Uma cor do chat regista "Unknown rarity" no log e usa-se `common`                                                                                                                                                         |
| `unlocalizedName` | texto                                | O nome mostrado, lido da chave de idioma `fluid.<text>`                                                                                                                                                                                         |

### Efeitos de tipos de poção

*substituições de propriedades*

`effects` ao nível superior do ficheiro reescreve de uma só vez a lista de efeitos de um tipo de poção:

```json
{
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0 }
  ]
}
```

Em `overrides/minecraft/swiftness.json`, a Poção de Rapidez passa a conceder Levitação. Cada entrada aceita `potion` (obrigatório), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) e `showParticles` (`true`), tal como em `potion_types/`, e a lista não pode estar vazia.

### Outros mods, recarregamentos e limites

*substituições de propriedades*

Um alvo que pertence a outro mod deve levar esse mod em `requires`, para que o ficheiro seja ignorado em silêncio quando o mod não está instalado, em vez de ser comunicado como alvo em falta:

```json
{
  "requires": ["tconstruct"],
  "hardness": 1.0
}
```

As substituições são em direto. Os valores originais são memorizados antes da primeira alteração, por isso desativar o pacote e executar `/rdplserver reload` repõe tudo como estava, sem reiniciar; o mesmo acontece em cada entrada num mundo. Um ficheiro por alvo: quando dois pacotes substituem a mesma coisa, o ficheiro do pacote posterior substitui o anterior por inteiro, e o registo di-lo.

Dois limites que vale a pena conhecer. Um bloco ou item cujo próprio código calcula uma propriedade ignora o campo que está por trás, por isso a substituição aplica-se mas não muda nada; o vanilla só faz isto com a resistência a explosões das escadas, mas os mods são livres de o fazer em qualquer lado. E os itens tornados comestíveis só funcionam em itens sem comportamento próprio de clique direito: um item que já faz alguma coisa quando usado continua a fazê-lo.

Dois limites que vale a pena conhecer. Um bloco ou item cujo próprio código calcula uma propriedade ignora o campo que está por trás, por isso a substituição aplica-se mas não muda nada; o vanilla só faz isto com a resistência a explosões das escadas, mas os mods são livres de o fazer em qualquer lado. E os itens tornados comestíveis só funcionam em itens sem comportamento próprio de clique direito: um item que já faz alguma coisa quando usado continua a fazê-lo.

As substituições exigem o pacote tanto no cliente como no servidor, já que a velocidade de mineração, a luz e o ato de comer acontecem todos no ecrã do jogador, por isso não servem para pacotes do lado do servidor. `overrides` na categoria de config `content` desativa a pasta por completo.

## Grupos de dureza

*blocos e itens*

`<namespace>/hardness/*.json`

O caminho do ficheiro nomeia o grupo no registo e mais nada o lê, por isso vários ficheiros se acumulam.

Dá a um grupo de blocos um multiplicador do tempo de mineração, sorteado por posição de bloco. O bloco em si nunca é alterado: nada é registado, nada é escrito no mundo, e um mundo aberto sem o pacote é vanilla normal.

```json
{
  "blocks": ["minecraft:stone"],
  "except": [{ "block": "minecraft:oak_log", "properties": { "axis": "y" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": -64,
  "maxHeight": 319,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### Mineração e detonação

*grupos de dureza*

| Chave             | Obrigatório | Valor                                         | Predefinição     | O que faz                                                                                                                                                                                                                                                                 |
| ----------------- | ----------- | --------------------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | sim         | lista de nomes de blocos ou objetos           |                  | O grupo. As mesmas formas que um `replace` de worldgen                                                                                                                                                                                                                    |
| `except`          | não         | lista de nomes de blocos ou objetos           | nenhum           | Retirado de novo do grupo, diga o que disser `blocks`                                                                                                                                                                                                                     |
| `miningTime`      | não         | número, ou objeto com `min` e `max`           | `1.0`            | Quantas vezes mais demora o bloco a partir, para um jogador e para um mob `digs` por igual                                                                                                                                                                                |
| `blastResistance` | não         | número, ou objeto com `min` e `max`           | `1.0`            | Multiplica a resistência a explosões do bloco                                                                                                                                                                                                                             |
| `buckets`         | não         | 1 a 256                                       | `10`             | Em quantos degraus se divide o intervalo                                                                                                                                                                                                                                  |
| `minHeight`       | não         | número inteiro                                | o fundo do mundo | Abaixo disto o sorteio é o degrau mais duro                                                                                                                                                                                                                               |
| `maxHeight`       | não         | número inteiro                                | o topo do mundo  | Acima disto o sorteio é o degrau mais duro                                                                                                                                                                                                                                |
| `unbreakable`     | não         | booleano                                      | `false`          | `true`: nenhum jogador em sobrevivência ou aventura e nenhum mob com `digs` consegue partir os blocos do grupo, seja qual for `miningTime`. O criativo continua a partí-los, e as explosões seguem `blastResistance`. `false`: partem-se ao ritmo que `miningTime` define |
| `field`           | não         | objeto                                        | ver abaixo       | A forma em que o sorteio se agrupa                                                                                                                                                                                                                                        |
| `requires`        | não         | lista de ids de mods ou namespaces de pacotes | nenhum           | O ficheiro é ignorado, a menos que todos estejam presentes                                                                                                                                                                                                                |

Um único número dá a todos os blocos do grupo o mesmo multiplicador, e nada é sorteado. Um `min` e um `max` sorteiam por posição: `max` onde o campo está vazio, `min` no meio de um aglomerado, e os degraus entre eles decididos por `buckets`.

### Mineração em aventura e desbloqueios

*grupos de dureza*

| Chave         | Obrigatório | Valor            | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------- | ----------- | ---------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | não         | booleano         | `false`      | `true`: o bloco fica onde está quando é minerado: os itens largados, a experiência, o desgaste da ferramenta e o som de quebra acontecem e o bloco continua lá para ser minerado de novo, por isso o grupo é um filão sem fim ao ritmo que `miningTime` definir. `false`: o bloco é removido quando é minerado, como de costume. O criativo remove-o como sempre                                                                                  |
| `adventure`   | não         | objeto           | nenhum       | Quem pode partir o grupo no modo aventura, onde nada se parte de outra forma. `tools` lista os itens dos quais um tem de estar na mão, vazio para qualquer coisa segurada; `teams`, `players` e `entities` dizem quem, uma equipa pelo nome, um jogador pelo nome, um mob pelo id de entidade para a tarefa `digs`, e os três vazios significam qualquer um com a ferramenta. Sobrevivência e criativo não são afetados                           |
| `advancement` | não         | `namespace:path` | nenhum       | O grupo só conta para um jogador depois de ele ter esse progresso. Dois grupos podem indicar o mesmo bloco, um com progresso e outro sem, e o desbloqueado prevalece; um jogador sem ela recebe o grupo simples, ou o vanilla se não houver. Os mobs não têm progressos, por isso um grupo restrito nunca chega a uma tarefa `digs`, e a resistência a explosões e o sorteio de textura, que não pertencem a nenhum jogador, vêm do grupo simples |
| `becomes`     | não         | objeto           | nenhum       | Os blocos do grupo transformam-se noutro bloco, em todo o mundo, no momento em que qualquer jogador obtém `advancement`: `{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`. Todos os chunks carregados são varridos de uma vez, e um chunk carregado ou criado mais tarde é varrido à medida que entra, pelo que o bloco antigo desaparece para sempre. Dá ao novo bloco um grupo próprio para mudar a forma como é minerado   |

### O campo

*grupos de dureza*

O sorteio não é feito para cada bloco totalmente por si só, ou o duro e o macio seriam pura estática, sem forma alguma. `field` decide que forma toma, e `type` escolhe entre duas maneiras de lá chegar.

```json
{
  "field": { "type": "speckle" }
}
```

| Chave  | Obrigatório | Valor                 | Predefinição | O que faz                    |
| ------ | ----------- | --------------------- | ------------ | ---------------------------- |
| `type` | não         | `speckle` ou `seeded` | `speckle`    | Qual das duas abaixo é usada |

#### speckle

*o campo*

Cada bloco sorteia o seu próprio degrau, e um bloco a uma face de distância pode passar-lhe um degrau mais fraco. Isso dá manchas densas e de grão fino, a maioria de um único bloco, com um ou outro trecho maior onde se encontram. Das duas, é a que mais se aproxima da sensação de mineração do mod de onde isto foi emprestado.

```json
{
  "field": {
    "type": "speckle",
    "chances": [30, 30, 20, 20, 10, 10, 10, 10, 50],
    "spread": 0.15
  }
}
```

| Chave     | Obrigatório | Valor                      | Predefinição                           | O que faz                                                                                                     |
| --------- | ----------- | -------------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------- |
| `chances` | não         | lista de inteiros, por mil | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | Com que frequência um bloco começa em cada degrau, o mais macio por último. O que sobrar é o degrau mais duro |
| `spread`  | não         | 0.0 a 1.0                  | `0.15`                                 | Com que frequência um degrau passa para o bloco ao lado, um degrau mais fraco ou três                         |

A lista é lida com o mais macio por último, pelo que a última entrada é o degrau mais macio e a primeira fica um acima do mais duro. As probabilidades predefinidas somam 190 por mil, pelo que cerca de oito blocos em cada dez sorteiam por si sós o degrau mais duro, e `spread` amacia alguns deles, o que deixa cerca de sete em cada dez no degrau mais duro e os restantes espalhados por ele.

#### seeded

*o campo*

As sementes ficam numa malha calculada a partir do mundo e da posição, e o degrau de um bloco vem da proximidade da semente mais próxima. Isso dá trechos menos numerosos, maiores e mais arredondados que se fundem uns nos outros, e pode fazer crescer braços.

```json
{
  "field": {
    "type": "seeded",
    "cell": 8,
    "seeds": 1,
    "reach": 3.0,
    "arms": 0,
    "armReach": 0.0
  }
}
```

| Chave      | Obrigatório | Valor                  | Predefinição | O que faz                                  |
| ---------- | ----------- | ---------------------- | ------------ | ------------------------------------------ |
| `cell`     | não         | número inteiro, blocos | `8`          | A distância entre as sementes              |
| `seeds`    | não         | 1 a 4                  | `1`          | Sementes em cada célula                    |
| `reach`    | não         | número decimal, blocos | `3.0`        | Até onde chega a influência de uma semente |
| `arms`     | não         | 0 a 6                  | `0`          | Braços que irradiam de cada semente        |
| `armReach` | não         | número decimal, blocos | `0.0`        | Até onde chegam os braços                  |

Com `arms` omitido, os trechos são redondos. Dar braços a uma semente transforma-a num nó com tentáculos, e os braços de nós vizinhos estendem-se uns para os outros, o que é um filão e não uma bolha. Mantém `reach` acima de metade de `cell`, ou os trechos não conseguem tocar-se e obténs bolas separadas sem nada entre elas.

### Mostrar

*grupos de dureza*

O multiplicador é invisível por si só. Para deixar um jogador ver quais os blocos resistentes, dá ao bloco um blockstate com uma variante por bucket, todas de peso igual, listadas com a mais dura primeiro:

```json
{
  "variants": {
    "": [
      { "model": "mypack:block/stone_step0", "weight": 1 },
      { "model": "mypack:block/stone_step1", "weight": 1 }
    ]
  }
}
```

O Minecraft já escolhe uma variante a partir da posição de um bloco, e um grupo de dureza entrega-lhe o bucket em vez disso, pelo que a textura e o multiplicador concordam sempre. O pacote de exemplo faz exatamente isto para a sua pedra de rubi.

Três coisas têm de estar certas, e nenhuma delas se anuncia quando está errada.

**Exatamente `buckets` entradas, todas com o mesmo peso.** O bucket é usado como uma posição na lista, por isso uma lista de tamanho diferente, ou uma em que os pesos diferem, aponta silenciosamente para a textura errada.

**Um nome de modelo com `block/` à frente.** Um blockstate nesta versão nomeia o ficheiro de modelo por inteiro, pelo que `"model": "mypack:block/stone_step0"` lê `models/block/stone_step0.json`; um simples `mypack:stone_step0` procura `models/stone_step0.json`, que não existe, e a entrada é descartada sem uma palavra.

**A mesma chave que o jogo pede.** Um bloco com um só estado tem a chave `""`, e a pedra vanilla é um desses. Um bloco com propriedades tem como chave todas elas, pelo que uma substituição para um tronco quer `axis=x`, `axis=y` e `axis=z`, cada um com a sua própria lista.

Ativa `worldgenDebug` e todos os grupos de dureza são verificados contra o seu modelo processado ao entrar num mundo, indicando o blockstate, quantas variantes sobreviveram, que textura cada uma acabou por receber e quais os pacotes que o jogo fundiu para chegar lá. É a forma mais rápida de encontrar qualquer um dos três problemas acima, e também avisa quando a substituição de um blockstate partilhado alterou um estado que o grupo nunca indicou.

### O que não alcança

*grupos de dureza*

Apenas a mineração do próprio jogador é alterada. As máquinas que partem blocos leem a dureza do bloco diretamente e não são afetadas. Os blocos que um jogador coloca são sorteados como quaisquer outros, já que o sorteio pertence ao lugar e não ao bloco, e um bloco levado para outro lugar assume o que o seu novo lugar disser.

## Compostáveis

*blocos e itens*

`<namespace>/compostables/*.json`

O caminho do ficheiro dá-lhe nome no log e mais nada o lê, por isso vários ficheiros se acumulam.

Altera os itens que um compostor aceita e a probabilidade de cada um subir o nível. Um pacote acrescenta os seus próprios itens ou retira os do vanilla. O carregador escreve o resultado como o data map `neoforge:compostables`, por isso o compostor e os aldeões leem-no como qualquer outro data map.

```json
{
  "add": [
    { "item": "mypack:husk", "chance": 0.65 },
    { "item": "#minecraft:flowers", "chance": 0.65 }
  ],
  "remove": ["minecraft:poisonous_potato"],
  "requires": ["mypack"]
}
```

| Chave          | Tipo              | Predefinição | O que faz                                                                                                                                                              |
| -------------- | ----------------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | lista             | nenhuma      | Itens a tornar compostáveis. Cada entrada é um objeto com as chaves abaixo.                                                                                            |
| `add[].item`   | id de item ou tag | nenhuma      | O item como `namespace:name`, ou uma tag de item como `#namespace:name`. Um item desconhecido regista uma linha com o nome do ficheiro e o id, e a entrada é ignorada. |
| `add[].chance` | número            | nenhuma      | A probabilidade, de 0 a 1, de o item subir o compostor um nível. Uma entrada sem `chance`, ou fora de 0 a 1, regista uma linha e é ignorada.                           |
| `remove`       | lista de itens    | nenhuma      | Itens ou tags `#` a retirar da tabela, incluindo os do vanilla. Um item desconhecido regista uma linha e é ignorado.                                                   |
| `requires`     | lista             | nenhuma      | Ids de pacotes que têm de estar todos carregados para o ficheiro se aplicar.                                                                                           |

Quando duas entradas nomeiam o mesmo item, prevalece a lida por último. Um carregamento regista `Loaded N compostable(s) and M compostable removal(s)`. Retirar um ficheiro retira as suas entradas na próxima vez que os pacotes forem lidos.

## Sementes da erva

*blocos e itens*

`<namespace>/grass_seeds/*.json`

O caminho do ficheiro dá-lhe nome no log e mais nada o lê, por isso vários ficheiros se acumulam.

Altera as sementes que a erva partida pode deixar cair. Um pacote acrescenta a sua própria semente à lista ou retira uma do vanilla. O carregador edita as tabelas de saque `minecraft:blocks/short_grass` e `minecraft:blocks/tall_grass`: onde uma tabela deixa cair sementes de trigo, passa a escolher uma semente de uma lista ponderada, mantendo-se aplicados a essa escolha a probabilidade, o bónus de Fortuna e as regras de explosão da própria tabela.

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| Chave          | Tipo                 | Predefinição | O que faz                                                                                                                                                   |
| -------------- | -------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | lista                | nenhuma      | Sementes a acrescentar. Cada entrada é um objeto com as chaves abaixo.                                                                                      |
| `add[].item`   | id de item           | nenhuma      | A semente, como `namespace:name`. Um item desconhecido regista uma linha com o nome do ficheiro e o id, e a entrada é ignorada.                             |
| `add[].weight` | número               | `10`         | Peso da semente face às outras da lista: quanto maior, mais vezes cai. As sementes de trigo do vanilla pesam 10. O mínimo é 1.                              |
| `remove`       | lista de ids de item | nenhuma      | Sementes a retirar da lista. No início, só lá estão as sementes de trigo; um `remove` que não corresponde a nenhuma entrada regista que não encontrou nada. |
| `requires`     | lista                | nenhuma      | Ids de pacotes que têm de estar todos carregados para o ficheiro se aplicar.                                                                                |

As remoções de todos os ficheiros correm primeiro, depois as adições de todos os ficheiros, por isso uma semente retirada num ficheiro e acrescentada noutro fica presente. As tabelas são reconstruídas a partir das do próprio jogo sempre que são carregadas, por isso retirar um pacote repõe as sementes de trigo. Um carregamento regista `Loaded N grass seed(s)`.

---

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](03-blocks-and-items-1.md) · [Seguinte →](04-crafting-loot-and-trade.md)
