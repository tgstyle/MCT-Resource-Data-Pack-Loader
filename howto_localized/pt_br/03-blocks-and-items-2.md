[Índice](../../HOWTO.md#português-brasil) · [← Anterior](03-blocks-and-items-1.md) · [Próximo →](04-crafting-loot-and-trade.md)

## Fluidos

*blocos e itens*

`<namespace>/fluids/*.json`

O caminho do arquivo é o nome de registro do bloco do fluido. `name` nomeia o fluido em si, seu balde e suas chaves de lang, e é o caminho do arquivo a menos que o arquivo o defina.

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

| Chave         | Obrigatória | Valor                                         | Padrão                   | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------- | ----------- | --------------------------------------------- | ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | não         | texto                                         | o nome do arquivo        | O nome de registro do fluido e de seu balde (`<name>_bucket`); o bloco mantém o caminho do arquivo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `still`       | não         | caminho de textura                            | água parada do vanilla   | Textura do fluido parado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `flow`        | não         | caminho de textura                            | água corrente do vanilla | Textura do fluido em movimento                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `color`       | não         | cor hex                                       | nenhum                   | Cor aplicada a essas texturas. Nas texturas de água padrão ela é multiplicada pelo azul da água da 1.12.2, então uma cor escolhida para a 1.12.2 fica igual aqui                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `bucket`      | não         | booleano                                      | `true`                   | `true`: registra um balde para ele. `false`: não registra balde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `luminosity`  | não         | 0 a 15                                        | `0`                      | Luz emitida                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `density`     | não         | int                                           | `1000`                   | Negativo flutua para cima, como um gás                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `temperature` | não         | int, kelvin                                   | `300`                    | A água é 300, a lava 1300                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `viscosity`   | não         | int                                           | `1000`                   | Com que lentidão flui: o fluido avança uma vez a cada viscosity / 200 ticks. A água é 1000, a lava 6000                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `gaseous`     | não         | booleano                                      | `false`                  | `true`: tratado como um gás. `false`: não é tratado como gás                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `creativeTab` | não         | nome de aba                                   | nenhum                   | A aba em que o balde aparece                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `rarity`      | não         | `common`, `uncommon`, `rare`, `epic`          | `common`                 | A raridade do fluido. Uma cor do chat não é aceita aqui: registra "Unknown rarity" no log e `common` é usado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `overlay`     | não         | caminho de textura                            | nenhum                   | Textura desenhada em um lado do fluido que encosta numa face sólida, como vidro. O RDPL não adiciona entrada de atlas para ela: mantenha-a em `textures/block/`, ou adicione-a ao atlas de blocos do pacote                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `fillSound`   | não         | nome de som                                   | o som de encher balde    | Tocado quando o fluido é recolhido. Um som que não existe é registrado no log e o padrão é usado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `emptySound`  | não         | nome de som                                   | o som de esvaziar balde  | Tocado quando o fluido é derramado, com a mesma regra de reserva                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `isFinite`    | não         | booleano                                      | nenhum                   | Não faz nada nesta versão e registra um aviso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `block`       | não         | objeto                                        |                          | O bloco do fluido. `material` (`water`): `water` permite nadar e se afogar, faz barcos flutuarem, apaga criaturas em chamas, mantém a terra arada úmida e evapora quando derramada no Nether; `lava` incendeia tudo o que estiver nela, não permite nadar nem se afogar e usa os sons do balde de lava; qualquer outro material não faz nada disso. `flammability` (`0`) e `fireSpread` (`0`): com que facilidade o fogo consome o bloco e se espalha a partir dele. `quantaPerBlock` (`0`, lido como 8): até onde corre a partir de uma fonte, um bloco a menos que o número, como na 1.12.2; os fluidos aqui chegam a 1, 2, 3 ou 7 blocos, então 4 e 5 correm 3 blocos e 6 ou mais correm 7. `potions` (nenhum, uma lista de efeitos dados a tudo o que estiver nele, cada um escrito `potion,duration,amplifier` com uma quarta parte opcional `true` para um ambiente) |
| `requires`    | não         | lista de ids de mods ou namespaces de pacotes | nenhum                   | O arquivo é ignorado a menos que todos estejam presentes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |

### Fluxo

As chaves de fluxo ficam em `block`, ao lado de `material`. Uma chave omitida mantém o valor do próprio fluido, então um fluido sem nenhuma delas flui como flui hoje.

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

| Chave         | Obrigatória | Valor           | Padrão                       | O que faz                                                                                                                                                                    |
| ------------- | ----------- | --------------- | ---------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | não         | int, 1 ou mais  | a partir de `viscosity`      | Ticks entre os passos do fluxo. Tem prioridade sobre `viscosity` só para o fluxo                                                                                             |
| `spread`      | não         | int, de 1 a 15  | a partir de `quantaPerBlock` | Blocos que uma fonte alcança para os lados. Tem prioridade sobre `quantaPerBlock`. As versões modernas param em 7 e registram um aviso                                       |
| `infinite`    | não         | booleano        | `false`                      | `true`: duas fontes ao lado de um bloco que flui, com sólido ou uma fonte além dele, criam uma nova fonte. `false`: isso não acontece                                        |
| `infiniteIn`  | não         | objeto          | nenhum                       | `biomes` e/ou `dimensions`: onde duas fontes ao lado de um bloco que flui criam uma nova fonte mesmo com `infinite` em `false`. Soma-se a `infinite`, nunca o remove         |
| `byDimension` | não         | lista de linhas | nenhum                       | A primeira linha cujas `dimensions` batem vence. Cada linha exige `dimensions` e pode definir `flowTicks`, `spread` e `infinite`. Uma chave omitida volta ao valor do fluido |

### Criaturas

As chaves de criatura ficam em `block.creatures` e se aplicam a entidades vivas no fluido. Uma chave omitida mantém o que o material do fluido faz hoje.

```json
{
  "block": {
    "creatures": { "damage": 2.0, "damageEvery": 20, "damageType": "magic", "fireSeconds": 0, "drown": true, "swim": true, "push": 0.007, "drag": 0.6 }
  }
}
```

| Chave         | Obrigatória | Valor            | Padrão                                             | O que faz                                                                                                                                                                                                                                                         |
| ------------- | ----------- | ---------------- | -------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `damage`      | não         | float            | nenhum, 4 na lava                                  | Dano a cada tick de `damageEvery`. Em material lava, definir `damage` ou `fireSeconds` desliga a queimadura de lava embutida, então estas chaves decidem sozinhas                                                                                                 |
| `damageEvery` | não         | int, 1 ou mais   | `20`                                               | Ticks entre os golpes, contados pelo contador de ticks da entidade                                                                                                                                                                                                |
| `damageType`  | não         | texto            | `generic`                                          | `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor` ou `generic`. Na 1.12.2, qualquer outro nome cria uma fonte de dano com esse nome. As versões modernas aceitam um id de tipo de dano, e um id desconhecido registra um erro e usa `generic` |
| `fireSeconds` | não         | int, 0 ou mais   | `0`, ou 15 na lava                                 | Põe a entidade em chamas por este número de segundos. Entidades imunes a fogo pulam isso                                                                                                                                                                          |
| `drown`       | não         | booleano         | `true` na água, senão `false`                      | `true`: o ar acaba com a cabeça no fluido, e a barra de ar aparece. `false`: não acaba                                                                                                                                                                            |
| `swim`        | não         | booleano         | `true` na água, senão `false`                      | `true`: movimento de nado. Também apaga o fogo e zera a distância de queda, como a água faz. `false`: não há movimento de nado                                                                                                                                    |
| `push`        | não         | float, 0 ou mais | o empuxo do fluxo da água na água, senão desligado | Empurra a entidade ao longo do fluxo nesta escala. `0` é desligado                                                                                                                                                                                                |
| `drag`        | não         | float, 0 a 1     | nenhum                                             | Multiplica o movimento da entidade a cada tick. `0.6` dá a lentidão da lava em qualquer versão                                                                                                                                                                    |

### Itens no chão

As chaves de item ficam em `block.items` e se aplicam a itens largados caídos no fluido. Uma chave omitida mantém o que o material do fluido faz hoje.

```json
{
  "block": {
    "items": { "burn": false, "dissolve": 0.02, "immune": ["minecraft:gold_ingot"], "drift": 0.02, "buoyancy": 0.05 }
  }
}
```

| Chave      | Obrigatória | Valor                | Padrão                        | O que faz                                                                                            |
| ---------- | ----------- | -------------------- | ----------------------------- | ---------------------------------------------------------------------------------------------------- |
| `burn`     | não         | booleano             | `true` na lava, senão `false` | `true`: dano de queimadura até o item ser destruído. `false`: nenhum dano de queimadura              |
| `dissolve` | não         | float, 0 a 1         | `0`                           | Chance a cada verificação de o item ser destruído. Uma verificação a cada tick em que o item se move |
| `immune`   | não         | lista de ids de item | nenhum                        | Itens que queimadura e dissolução deixam em paz. Deriva e flutuação ainda os movem                   |
| `drift`    | não         | float                | nenhum                        | Empurrão extra ao longo do fluxo. Um fluido parado não tem fluxo, então a deriva não faz nada ali    |
| `buoyancy` | não         | float                | nenhum                        | Somado ao movimento para cima a cada tick. `0.05` vence a gravidade                                  |

Em 26.1.2, um item largado afunda em um fluido quando nenhuma chave está definida. Veja Notas de versão.

### Reações

As reações ficam em `block.reactions` como uma lista de regras. Uma regra procura um bloco ou fluido tocando o fluido e muda algo quando encontra um. As regras são testadas na ordem da lista, e no máximo uma regra dispara por verificação. Uma regra que não passa no seu `chance` deixa a próxima tentar.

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

| Chave          | Obrigatória | Valor                                                   | Padrão        | O que faz                                                                                                                                                                                                                                                                                                                                                                                            |
| -------------- | ----------- | ------------------------------------------------------- | ------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `touching`     | sim         | id de bloco, id de fluido, `#tag` ou uma lista destes   | nenhum        | O bloco ou fluido que a regra procura. Um id de fluido bate tanto com a sua fonte quanto com os blocos que fluem. Uma entrada que não nomeia nada registra um erro, e uma regra sem entrada utilizável é descartada                                                                                                                                                                                  |
| `faces`        | não         | lista de `down`, `up`, `north`, `south`, `west`, `east` | todas as seis | Quais lados do fluido contam. Vale a primeira que bater, nessa ordem                                                                                                                                                                                                                                                                                                                                 |
| `chance`       | não         | float, 0 a 1                                            | `1`           | Sorteado a cada verificação. Uma falha deixa a próxima regra tentar                                                                                                                                                                                                                                                                                                                                  |
| `interval`     | não         | int, 20 ou mais                                         | desligado     | Reverifica um contato parado a cada tantos ticks. Sem ele, uma poça parada não reage; veja as notas abaixo                                                                                                                                                                                                                                                                                           |
| `becomes`      | não         | estado de bloco                                         | nenhum        | Em que o bloco tocado se transforma                                                                                                                                                                                                                                                                                                                                                                  |
| `drops`        | não         | booleano                                                | `false`       | `true`: o bloco tocado larga seus itens quando `becomes` o substitui. `false`: não larga itens                                                                                                                                                                                                                                                                                                       |
| `source`       | não         | estado de bloco                                         | nenhum        | Em que este ponto se transforma quando é uma fonte. `minecraft:air` consome o fluido                                                                                                                                                                                                                                                                                                                 |
| `flowing`      | não         | estado de bloco                                         | nenhum        | Em que este ponto se transforma quando está fluindo                                                                                                                                                                                                                                                                                                                                                  |
| `explosion`    | não         | objeto                                                  | nenhum        | Uma explosão. `power` (um float acima de 0, obrigatório), `fire` (`false`), `grief` (`true`), `at` (`touching` ou `self`, padrão `touching`). Com `grief` definido como `false`, fere entidades e deixa os blocos                                                                                                                                                                                    |
| `sound`        | não         | id de som                                               | nenhum        | Tocado no ponto                                                                                                                                                                                                                                                                                                                                                                                      |
| `particles`    | não         | nome de partícula                                       | nenhum        | Enviado pelo servidor no ponto                                                                                                                                                                                                                                                                                                                                                                       |
| `function`     | não         | id de função ou objeto                                  | nenhum        | Executada no ponto, na sua dimensão, com nível de permissão 2, sem saída. A forma de objeto aceita `runs`, `script` ou `scriptFile`, `args` e `include`, todos opcionais. A função roda primeiro, depois o script, com `pos` e `state` vinculados, como em [Scripts em qualquer definição](09-control-1.md#scripts-em-qualquer-definição). Um script que falha é registrado no log e não altera nada |
| `dimensions`   | não         | lista de nomes de dimensão                              | qualquer      | A regra só é testada nestas dimensões. Mesmos nomes de `byDimension`                                                                                                                                                                                                                                                                                                                                 |
| `environments` | não         | lista de nomes de ambiente                              | qualquer      | A regra só é testada onde um destes ambientes está ativo no fluido. Quando `dimensions` também é definido, os dois precisam bater                                                                                                                                                                                                                                                                    |

Uma regra sem nenhum de `becomes`, `source`, `flowing`, `explosion`, `sound`, `particles` ou `function` é descartada com um erro.

Uma poça parada não reage a menos que uma regra defina `interval`. Sem ele, uma regra é verificada quando o fluido flui, é colocado ou um vizinho muda, o que basta para um bloco encostado em uma poça. Com `interval`, o servidor encontra os contatos parados por tick aleatório e os mantém em uma lista de observação, reverificando cada um a cada `interval` ticks até o contato sumir. Um contato já presente quando o mundo carrega é achado após cerca de 1365 ticks (68 segundos) em média. Ticks aleatórios precisam de um jogador por perto, e um `randomTickSpeed` de 0 interrompe a busca. A lista de observação não é salva, então a busca recomeça após um reinício.

As reações usam um orçamento que zera a cada tick: 16 pontos por chunk e 256 por dimensão por padrão, ambos definidos na config. Uma troca de bloco custa 1, uma função 4 e uma explosão 16. Uma verificação acima do orçamento é tentada de novo no tick seguinte. Uma reação cujo custo é maior que o orçamento inteiro roda sozinha em um chunk que ainda não gastou nada. Quando a lista de observação está cheia, no seu padrão de 4096 por dimensão, a verificação é descartada e um aviso é registrado uma vez por sessão. A config pode aumentar ou diminuir esses limites.

Nomes que começam com `#` são tags. Nas versões modernas, batem com uma tag de bloco, como `#minecraft:logs`. A 1.12.2 não tem tags de bloco, então lá o `#` lê um nome do dicionário de minérios, e uma pequena tabela associa as tags vanilla que têm um, como `#minecraft:logs` a `logWood`. Um `#` desconhecido registra um erro e não bate com nada.

### Regras sobre água e lava

`<namespace>/fluid_rules/*.json`

Um arquivo aqui liga reações à água ou à lava vanilla, sem mixin. Sua chave `fluid` nomeia o fluido, `minecraft:water` ou `minecraft:lava`, e `reactions` aceita a mesma lista da tabela Reações acima. Uma regra em fluido vanilla não tem `interval`, já que a RDPL não tem um timer que possa usar nesses fluidos. Uma regra dispara quando um contato é feito ou muda, e a mistura de água e lava do próprio vanilla roda antes, o que um pacote não consegue impedir.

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

Um fluido do pacote não precisa deste arquivo para os seus próprios contatos. Suas `reactions` já nomeiam o fluido vanilla que ele encontra.

Com `rain`, a chuva transforma a água rasa em fontes. Cada vez que o vanilla escolhe uma coluna para neve ou um caldeirão em um chunk carregado perto de um jogador e está chovendo ali, a água que flui no topo dessa coluna, a céu aberto, pode virar uma fonte. Quando vários arquivos têm `rain`, decide o primeiro que combina com a coluna.

Estas regras funcionam com `vanillaClients`. São só estado do servidor, então um cliente simples não precisa de nada do pacote. Uma regra que nomeia um bloco que o servidor não registra é descartada com o seu erro.

| Chave                 | Obrigatória | Valor                     | Padrão             | O que faz                                                                                                                                                                                                                               |
| --------------------- | ----------- | ------------------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `infinite`            | não         | objeto                    | nenhum (vanilla)   | `fluid` deve ser `minecraft:water`. Duas fontes ao lado de um bloco que flui formam uma terceira só nos lugares listados; em outros lugares, nunca. Chave omitida: regra vanilla em todo lugar. Arquivos de lava a ignoram com um erro. |
| `infinite.biomes`     | não         | lista de texto            | qualquer bioma     | IDs de bioma, ou `#` seguido de uma tag de bioma.                                                                                                                                                                                       |
| `infinite.dimensions` | não         | lista de texto            | qualquer dimensão  | Mesmos nomes de `byDimension`. Quando as duas listas são dadas, o lugar precisa coincidir com ambas.                                                                                                                                    |
| `rain`                | não         | objeto                    | nenhum (desligado) | `fluid` deve ser `minecraft:water`. Transforma a água que flui em fonte enquanto chove sobre ela, como descrito acima. Arquivos de lava a ignoram com erro, e uma chave desconhecida dentro dela descarta a entrada com erro.           |
| `rain.biomes`         | não         | lista de texto            | qualquer bioma     | Igual a `infinite.biomes`.                                                                                                                                                                                                              |
| `rain.dimensions`     | não         | lista de texto            | qualquer dimensão  | Igual a `infinite.dimensions`.                                                                                                                                                                                                          |
| `rain.chance`         | não         | número inteiro, 1 ou mais | 160                | Uma em cada tantas colunas escolhidas se converte. Quanto menor, mais rápido; 1 converte toda coluna escolhida.                                                                                                                         |
| `rain.maxLevel`       | não         | número inteiro, 1 a 7     | 4                  | A água que flui do nível 1 até este nível se converte. O nível 1 fica ao lado de uma fonte e o 7 é a borda mais fina. A água que cai nunca se converte.                                                                                 |
| `rain.minHeight`      | não         | número inteiro            | nenhum             | Y mais baixo em que o bloco de água pode estar.                                                                                                                                                                                         |
| `rain.maxHeight`      | não         | número inteiro            | nenhum             | Y mais alto em que o bloco de água pode estar.                                                                                                                                                                                          |
| `rain.seaLevel`       | não         | verdadeiro ou falso       | falso              | `true`: só se converte a água no nível do mar do mundo ou abaixo dele. `false`: a água se converte em qualquer altura.                                                                                                                  |
| `rain.inClaims`       | não         | verdadeiro ou falso       | verdadeiro         | `true`: a água dentro de um claim se converte como qualquer outra. `false`: a água dentro de um claim nunca se converte.                                                                                                                |

A regra do jogo `water_source_conversion` ainda vale onde a lista permite. O lugar é testado em cada fonte vizinha.

### Notas de versão

- **Alcance.** A 1.12.2 aceita um `spread` de até 15. As versões modernas param em 7 e registram um aviso, já que o nível de fluido delas guarda só 8 quantidades.
- **Itens na lava.** Na 1.12.2, um item largado em um fluido de material lava queima e quica com o som de queimadura. Nas versões modernas, não quica.
- **Itens afundando.** Na 1.12.2 e na 26.1.2, um item largado afunda em um fluido quando nenhuma chave está definida. Na 1.20.1, 1.21.1 e 26.2 ele flutua devagar. `buoyancy` deixa todas as versões iguais.
- **Chaves de movimento.** `drag`, `drift` e `buoyancy` são aplicados pelo mod em todas as versões, não pelo código de fluidos do jogo. `push` também, na 1.12.2, e define a corrente do fluido nas versões modernas. Um cliente com outro pacote sofre rubber-banding, como aconteceria com qualquer conteúdo que não bate.
- **Fluidos de lava e movimento.** Na 1.12.2, um fluido de lava move as criaturas com a física da lava, ou como em terra firme quando ele tem uma chave de criatura ou item que substitui a sua queimadura. Nas versões modernas, as criaturas se movem em qualquer fluido que não seja água com a física da água.
- **Visão no fluido.** Com a cabeça em um fluido, um material lava embaça a visão a cerca de um bloco e qualquer outro material a cerca de 20. A sobreposição subaquática aparece quando `drown` é `true`, ou em um material água quando `drown` é omitido.
- **Valores de fluido na 26.4.1.** Um fluido ali não guarda valor de temperatura, densidade, viscosidade nem de gás. Em um arquivo de fluido, uma `temperature` ou `density` diferente do padrão registra um aviso e só o sinal de `density` é mantido, enquanto `viscosity` ainda define a velocidade do fluxo. Em uma [substituição](#propriedades-de-fluidos), as quatro não fazem nada e registram um aviso.

## Materiais, abas, sons, tags

*blocos e itens*

`<namespace>/materials/*.json`

O caminho do arquivo é o nome do material, que um item de ferramenta ou armadura então nomeia em `material`.

Na 26.x, só um material chamado `minecraft:leather`, `minecraft:chainmail`, `minecraft:iron`, `minecraft:gold`, `minecraft:diamond`, `minecraft:turtle`, `minecraft:netherite` ou `minecraft:armadillo` toma emprestados os valores de um material de armadura já existente; qualquer outro nome, inclusive um que coincida com o material próprio de outro mod, constrói um material personalizado a partir deste arquivo.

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

| Chave            | Obrigatória | Valor                  | Padrão                  | O que faz                                                                                                                                                                     |
| ---------------- | ----------- | ---------------------- | ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | não         | 0 a 4                  | `1`                     | Nível da ferramenta. 0 madeira, 1 pedra, 2 ferro, 3 diamante, 4 netherite                                                                                                     |
| `durability`     | não         | int                    | `250`                   | Usos antes de quebrar                                                                                                                                                         |
| `efficiency`     | não         | float                  | `6.0`                   | Velocidade de mineração. O diamante é 8                                                                                                                                       |
| `damage`         | não         | float                  | `2.0`                   | Bônus de dano de ataque                                                                                                                                                       |
| `enchantability` | não         | int                    | `14`                    | Quão bons são os encantamentos. O ouro é 22                                                                                                                                   |
| `repairItem`     | não         | nome de item ou `#tag` | nenhum                  | O que repara em uma bigorna uma ferramenta feita dele. Um valor com `#` é uma tag de item, como `#c:nether_stars`. A armadura feita dele não é reparada assim, como na 1.12.2 |
| `reduction`      | não         | lista de quatro ints   | `[2, 5, 6, 2]`          | Pontos de armadura, na ordem botas, calças, peitoral, capacete                                                                                                                |
| `toughness`      | não         | float                  | `0.0`                   | Resistência da armadura, como a do diamante                                                                                                                                   |
| `equipSound`     | não         | nome de som            | `item.armor.equip_iron` | Som ao vestir a armadura                                                                                                                                                      |
| `armorTexture`   | não         | prefixo de textura     | o nome do arquivo       | A textura da armadura vestida, lida de `textures/models/armor/<name>_layer_1.png` e `_layer_2.png` sob esse namespace                                                         |

### Abas criativas

*materiais, abas, sons, tags*

`<namespace>/tabs/*.json`

Blocos, itens e baldes nomeiam sua aba em `creativeTab`. Um id completo, como `mypack:rubypack` ou `minecraft:combat`, é usado como escrito. Um nome simples é lido como a 1.12.2 lia o rótulo de uma aba: `buildingBlocks` vai para `minecraft:building_blocks`, `decorations` para `minecraft:functional_blocks`, `redstone` para `minecraft:redstone_blocks`, `transportation` e `tools` para `minecraft:tools_and_utilities`, `misc` e `materials` para `minecraft:ingredients`, `food` e `brewing` para `minecraft:food_and_drinks`, e `combat` para `minecraft:combat`, e qualquer outro nome simples é a aba `<namespace>:<name>` no namespace do arquivo que o nomeia. Uma aba que nenhum arquivo declara é criada para você, com título vindo de `itemGroup.<namespace>.<name>` e mostrando o primeiro item dela. O caminho do arquivo de uma aba é o nome da aba, a menos que `label` o substitua.

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| Chave      | Obrigatória | Valor            | Padrão            | O que faz                                                                                                                              |
| ---------- | ----------- | ---------------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------- |
| `label`    | não         | texto            | o nome do arquivo | O id da aba: blocos e itens a nomeiam em `creativeTab`, e o nome exibido vem de `itemGroup.<namespace>.<label>` nos arquivos de idioma |
| `icon`     | não         | nome de item     | nenhum            | O item mostrado na aba                                                                                                                 |
| `requires` | não         | lista de strings | nenhum            | IDs de mods, namespaces de pack ou opções `config:` que precisam estar todas presentes, senão o arquivo é ignorado                     |

### Sons

*materiais, abas, sons, tags*

`<namespace>/sounds/*.json`

O nome do arquivo é de sua escolha, só a pasta é lida, e vários arquivos se acumulam.

Um arquivo aqui registra um evento de som com o nome do arquivo, e seu conteúdo não é lido. O áudio vem do `assets/<namespace>/sounds.json` do próprio pacote, no formato do vanilla, então distribua os dois, o índice em `assets` e os eventos em `data`.

### Tags

*materiais, abas, sons, tags*

`<namespace>/tags/<kind>/*.json`

As tags estão no formato do próprio jogo na pasta do próprio jogo, e um pacote as distribui como faria em um data pack: `tags/items/ores/ruby.json` (1.21.1: `tags/item/`) contendo `{ "values": ["mypack:ruby_ore"] }` põe o minério em `mypack:ores/ruby`, e um arquivo em `data/forge/tags/items/ores/ruby.json` (1.21.1: `data/c/...`) acrescenta à tag de convenção compartilhada que todo mod lê. Os blocos e itens do próprio pacote nomeiam as suas em `tags` na variante, e os arquivos são escritos para você; um `harvestTool` e `harvestToolLevel` escrevem as tags `mineable` e `needs_*_tool` da mesma forma.

O dicionário de minérios da 1.12.2 é o que as tags substituíram. Seus nomes correspondem às tags de convenção: `oreRuby` é `forge:ores/ruby` na 1.20.1 e `c:ores/ruby` na 1.21.1, `ingotCopper` é `ingots/copper`, `gemRuby` é `gems/ruby`, `dustX` é `dusts/x`, `nuggetX` é `nuggets/x`, `blockX` é `storage_blocks/x`, e `logWood`, `plankWood` e `stickWood` são `minecraft:logs` e `minecraft:planks` do próprio jogo e a de convenção `rods/wooden`. O `"remove": [...]` de um arquivo de tag retira entradas avulsas de uma tag, e `"replace": true` com um `"values": []` vazio a esvazia, de modo que uma tag de um pacote inferior ou de um mod pode ser reduzida ou limpa. Para tirar itens de todas as tags de uma vez, e do jogo, use [Blocos e itens desativados](04-crafting-loot-and-trade.md#blocos-e-itens-desativados).

**Cópia por padrão.** Um arquivo em `<namespace>/tag_copies/item/*.json` para tags de itens ou `<namespace>/tag_copies/block/*.json` para tags de blocos (um arquivo em qualquer outro lugar dentro de `tag_copies` é ignorado com uma linha no log, e o nome do arquivo é você quem escolhe) não lista nomes. Ele adiciona a uma tag todo item ou bloco cujo id casa com um padrão, assim um pacote pode preencher uma tag sem listar cada membro. `tag` e `from` são ids de tag, `#` na frente é aceito (`#mypack:rubies`), e um `from` que não é um id válido é registrado no log e o arquivo é pulado. O log diz "Tag copy".

```json
{
  "tag": "mypack:all_logs",
  "matches": "^minecraft:(oak|birch)_log$",
  "from": "minecraft:logs"
}
```

| Chave     | Obrigatório | Valor             | Padrão | O que faz                                                                                                                                                                                                                                                           |
| --------- | ----------- | ----------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`     | sim         | id de tag         |        | A tag que recebe os itens ou blocos                                                                                                                                                                                                                                 |
| `matches` | sim         | expressão regular |        | Um padrão Java testado com uma busca contra o id de cada item ou bloco, escrito `namespace:path`, então casa em qualquer ponto do id, a menos que comece com `^` ou termine com `$`. Um arquivo sem padrão, ou com uma expressão inválida, é ignorado e o log avisa |
| `from`    | não         | id de tag         | nenhum | Copia só dos membros que já estão nesta tag. Omitido, cada item ou bloco do jogo é testado e cada casamento entra em `tag`. Uma tag `from` sem membros registra um erro e não copia nada                                                                            |

A cópia roda uma vez, depois que cada mod registrou seus itens e depois que os arquivos simples acima foram aplicados. Um padrão que não casa com nada é registrado como aviso, e o arquivo não faz nada.

## Substituições de propriedades

*blocos e itens*

`<namespace>/overrides/<target>/<name>.json`

O caminho nomeia o alvo: tudo depois de `overrides/` é o namespace e o nome do bloco, item ou tipo de poção que está sendo alterado.

Em todo outro lugar, um pacote substitui um arquivo ou acrescenta um. Uma substituição não faz nenhum dos dois: ela altera as propriedades de um bloco, item ou tipo de poção que já existe, vanilla ou de mod, sem tocar em nenhum dos seus arquivos. O caminho nomeia o alvo, então `overrides/minecraft/stone.json` altera `minecraft:stone`, e `overrides/tconstruct/<name>.json` altera o bloco desse mod do mesmo modo.

Um arquivo de substituição pode usar um seletor no lugar do caminho: `"items": [...]`, `"blocks": [...]` ou `"fluids": [...]`. Com um seletor, o caminho deixa de nomear o alvo e passa a nomear apenas o arquivo. As chaves de item então chegam a todo item selecionado, as de bloco a todo bloco selecionado e as [chaves de fluido](#propriedades-de-fluidos) a todo fluido selecionado. As entradas de `items` e `blocks` são nomes de item ou bloco, `ns:*`, `#tag` e `@tab:<nome>`; as de `fluids` são ids de fluido, caminhos ou `*`. `effects` continua só com caminho e é ignorado com um erro em um arquivo de seletor. `weight` usa o id de cada item, então também funciona com seletores.

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

Todas as chaves, mostradas de uma vez. Um arquivo real escreve apenas as que precisa.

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

Toda chave é opcional e um arquivo altera apenas o que nomeia, então um arquivo em `overrides/minecraft/stone.json` contendo só `hardness`, `light` e `soundType` faz a pedra ser minerada quase instantaneamente, brilhar e soar como vidro. Um arquivo carrega chaves de bloco, de item e de poção juntas. Estas se aplicam quando o alvo é um bloco:

| Chave          | Valor                                        | O que faz                                                                                                                                                                                                                                                  |
| -------------- | -------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`     | float                                        | Tempo de mineração, o mesmo valor que uma definição de bloco aceita. Sem `resistance`, ele também eleva a resistência a explosões para pelo menos o mesmo valor, como a 1.12.2 faz                                                                         |
| `resistance`   | float                                        | Resistência a explosões como a 1.12.2 a lê: o bloco fica com três quintos do valor, então `10` dá o `6` da pedra                                                                                                                                           |
| `slipperiness` | float                                        | `0.6` é chão comum, `0.98` é gelo                                                                                                                                                                                                                          |
| `light`        | `0` a `15`                                   | Luz emitida                                                                                                                                                                                                                                                |
| `lightOpacity` | `0` a `15`                                   | Quanta luz o bloco bloqueia                                                                                                                                                                                                                                |
| `soundType`    | um dos tipos de som                          | Sons de passos, de colocação e de quebra                                                                                                                                                                                                                   |
| `harvestTool`  | `pickaxe`, `axe`, `shovel`, `hoe` ou `sword` | O que o minera rápido, escrito nas tags de ferramenta; `harvestToolLevel`, padrão `0`, define o nível: 1 pedra, 2 ferro, 3 diamante, 4 ou mais netherite. Se o bloco solta itens sem a ferramenta certa continua como o bloco tem                          |
| `flammability` | int                                          | Com que facilidade queima; `fireSpread`, padrão `5`, com que facilidade o fogo o alcança                                                                                                                                                                   |
| `randomTick`   | objeto                                       | O bloco vira outro bloco no seu tick aleatório, com os mesmos `becomes`, `chance` e `sound` de um [`randomTick`](03-blocks-and-items-1.md#chaves-de-arquivo) da definição de um bloco. O tick aleatório próprio do bloco, se tiver um, ainda roda primeiro |
| `collision`    | `false` ou seis números, 0 a 1               | Substitui onde as entidades batem, escrito como o [`collision`](03-blocks-and-items-1.md#chaves-de-arquivo) de uma definição de bloco. `false` deixa que elas atravessem. Funciona em blocos que montam as próprias caixas, como cercas, escadas e painéis |
| `speedFactor`  | número, 0 ou mais                            | A cada tick que uma entidade passa no bloco, a velocidade dela é multiplicada por este valor, como o [`speedFactor`](03-blocks-and-items-1.md#chaves-de-arquivo) de uma definição de bloco. Substitui o do próprio bloco, como o da areia das almas        |
| `jumpFactor`   | número, 0 ou mais                            | Multiplica o pulo de um mob ou jogador que pula deste bloco, como o [`jumpFactor`](03-blocks-and-items-1.md#chaves-de-arquivo) de uma definição de bloco. Substitui o do próprio bloco, como o do mel                                                      |
| `creativeTab`  | nome da aba                                  | Move o bloco para essa aba, nomeada como em [Abas criativas](#abas-criativas)                                                                                                                                                                              |

### Propriedades de itens

*substituições de propriedades*

Um item pode receber uma regra de ferramenta com `tool`, então `overrides/minecraft/iron_pickaxe.json` com o conteúdo abaixo faz uma picareta de ferro também minerar tudo que está na tag de picareta, na velocidade 6, e largar o que minera, além do que ela já minera:

```json
{
  "tool": { "speed": 6.0, "minesWith": "#minecraft:mineable/pickaxe" }
}
```

| Chave            | Valor                                                                       | O que faz                                                                                                                                                                                                                                                                                                                                                                                      |
| ---------------- | --------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tool`           | objeto                                                                      | Acrescenta uma regra de ferramenta antes das regras existentes do item: minera os blocos da tag de bloco `minesWith` na velocidade `speed` e conta como a ferramenta certa para o saque deles. O que o item já minerava continua como estava, junto com as outras configurações de ferramenta dele (dano por bloco, velocidade padrão). As duas chaves são necessárias e a tag precisa existir |
| `maxStackSize`   | `1` a `64`                                                                  | Tamanho da pilha                                                                                                                                                                                                                                                                                                                                                                               |
| `maxDamage`      | int                                                                         | Durabilidade                                                                                                                                                                                                                                                                                                                                                                                   |
| `containerItem`  | nome de item                                                                | Deixado na grade de criação, como um balde é                                                                                                                                                                                                                                                                                                                                                   |
| `food`           | objeto                                                                      | Torna o item comestível, veja abaixo                                                                                                                                                                                                                                                                                                                                                           |
| `weight`         | número a partir de 0                                                        | Peso carregado de um item (para um bloco, do seu item), na unidade dos arquivos de pesos. Prevalece sobre cada entrada dos arquivos de pesos. Veja [Pesos de itens](04-crafting-loot-and-trade.md#pesos-de-itens)                                                                                                                                                                              |
| `fireResistant`  | `true` ou `false`                                                           | O item largado não queima no fogo nem na lava. `false` remove a resistência a dano de fogo. Substitui o valor do item só para esta chave.                                                                                                                                                                                                                                                      |
| `rarity`         | `common`, `uncommon`, `rare`, `epic` ou um nome de cor do chat, como `gold` | Substitui a `rarity` do item do pacote só para esta chave. Prevalece sobre a `rarity` de cada variante. Uma cor do chat também aparece sobre um `item_name` colorido que o item traz. Um nome desconhecido registra um erro no log e o item fica `common`                                                                                                                                      |
| `rarityWhen`     | lista de objetos                                                            | Raridade pelos dados ou dano da pilha. Cada entrada precisa de uma `rarity` (os mesmos valores) e `nbt` (SNBT que os dados customizados da pilha devem conter), `damage` (o dano exato) ou ambos. A primeira correspondência vence, e essas entradas são testadas antes das do próprio item do pacote. Uma pilha com o próprio componente de raridade fica como está                           |
| `glint`          | `true` ou `false`                                                           | Força o brilho de encantamento ligado ou desligado                                                                                                                                                                                                                                                                                                                                             |
| `full3d`         | `true` ou `false`                                                           | Não faz nada em uma substituição e registra um aviso. Em um arquivo de item, só escolhe o pai do modelo gerado, quando o pacote não tem modelo próprio para o item                                                                                                                                                                                                                             |
| `enchantability` | int, 0 ou mais                                                              | Quão bons são os encantamentos que uma mesa dá a ele, em qualquer item. Ouro é 22. `0` remove a encantabilidade                                                                                                                                                                                                                                                                                |
| `creativeTab`    | nome da aba                                                                 | Move o item para essa aba, nomeada como em [Abas criativas](#abas-criativas)                                                                                                                                                                                                                                                                                                                   |
| `harvestLevels`  | objeto de ferramenta para nível                                             | O nível de colheita do item para cada ferramenta que ele nomeia: `pickaxe`, `axe`, `shovel`, `hoe` ou `sword`. Os níveis contam como `harvestToolLevel` faz                                                                                                                                                                                                                                    |
| `attributes`     | objeto                                                                      | Substitui o `attributes` do item do pacote só para esta chave. Usa as mesmas formas de um arquivo de item: `{"attackDamage": 4}`, ou a forma longa com `amount`, `operation` (`0` a `2`) e `slot` (`mainhand`, `offhand`, `feet`, `legs`, `chest` ou `head`). Sem slot, usa-se o slot natural do item                                                                                          |
| `repair`         | `false`, ou um id de item, `#tag` ou `*`                                    | Substitui o `repair` do item do pacote só para esta chave. `false` remove o componente `repairable`, então o reparo na bigorna é recusado. Qualquer outro id de item, `#tag` ou `*` o define. `true` ou um texto vazio registra um erro no log e deixa o reparo como está.                                                                                                                     |
| `components`     | objeto                                                                      | Componentes do item por id, escritos do mesmo jeito que os `components` de um item derivado, como `{"minecraft:max_stack_size": 16}`. Um valor `null` remove o componente. Ele se aplica depois das outras chaves do item, então prevalece sobre elas. Um componente que não existe ou não pode ser decodificado registra um erro e fica de fora.                                              |

Um nome que é ao mesmo tempo um bloco e um item, e o item de todo bloco colocável é, recebe os dois grupos de um mesmo arquivo:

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

Em `overrides/minecraft/oak_planks.json` isso faz as tábuas quebrarem quase tão rápido quanto a terra e permite comê-las. `food` aceita `heal` (`1`), `saturation` (`0.6`), `alwaysEdible` (`false`; `true` permite comer com a barra de fome cheia) e `effects`, cujas entradas são escritas exatamente como as de um tipo de poção. Um item que já é comida recebe novos `heal`, `saturation` e `alwaysEdible`; `effects` em um desses não é suportado, e o log avisa. Quando o item comestível coloca um bloco, mire no céu para comer, já que mirar em um bloco o coloca: essa é a ordem de uso do vanilla, não um bug.

### Propriedades de fluidos

*substituições de propriedades*

Um arquivo com uma lista `fluids` altera fluidos que já existem. A lista traz ids de fluido, caminhos ou `*` para todos os fluidos, e estas chaves valem só em tal arquivo:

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

| Chave             | Valor                                | O que faz                                                                                                                                                                                                                                      |
| ----------------- | ------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `temperature`     | int, kelvin                          | A temperatura do fluido. Não faz nada na 26.4.1 e registra um aviso                                                                                                                                                                            |
| `density`         | int                                  | A densidade do fluido, negativa para um gás. Não faz o fluxo subir. Não faz nada na 26.4.1 e registra um aviso                                                                                                                                 |
| `viscosity`       | int                                  | Quão devagar ele flui. A velocidade do fluxo muda só em fluido de outro mod, para uma vez a cada viscosity / 200 ticks; em um fluido do pacote, água ou lava, só muda o valor que outros mods leem. Não faz nada na 26.4.1 e registra um aviso |
| `luminosity`      | `0` a `15`                           | Luz emitida. Os blocos de água e lava vanilla mantêm a própria luz                                                                                                                                                                             |
| `gaseous`         | `true` ou `false`                    | Define o sinal da densidade, negativo para `true`. Não faz nada na 26.4.1 e registra um aviso                                                                                                                                                  |
| `color`           | cor hex                              | Tonalidade do fluido. Nunca repinta água ou lava no mundo                                                                                                                                                                                      |
| `rarity`          | `common`, `uncommon`, `rare`, `epic` | A raridade do fluido. Uma cor do chat registra "Unknown rarity" no log e `common` é usado                                                                                                                                                      |
| `unlocalizedName` | texto                                | O nome exibido, lido da chave de idioma `fluid.<text>`                                                                                                                                                                                         |

### Efeitos de tipos de poção

*substituições de propriedades*

`effects` no nível superior do arquivo reescreve por completo a lista de efeitos de um tipo de poção:

```json
{
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0 }
  ]
}
```

Em `overrides/minecraft/swiftness.json` a Poção de Rapidez agora concede Levitação. Cada entrada aceita `potion` (obrigatório), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) e `showParticles` (`true`), o mesmo que em `potion_types/`, e a lista não pode ser vazia.

### Outros mods, recarregamentos e limites

*substituições de propriedades*

Um alvo que outro mod possui deve carregar esse mod em `requires`, para que o arquivo seja ignorado em silêncio quando o mod não está instalado, em vez de ser reportado como alvo ausente:

```json
{
  "requires": ["tconstruct"],
  "hardness": 1.0
}
```

As substituições são ao vivo. Os valores originais são lembrados antes da primeira alteração, então desativar o pacote e executar `/rdplserver reload` restaura tudo ao que era, sem reiniciar; o mesmo acontece a cada entrada em um mundo. Um arquivo por alvo: quando dois pacotes substituem a mesma coisa, o arquivo do pacote posterior substitui o anterior por inteiro, e o log avisa.

Isso inclui `randomTick`: uma regra acrescentada ou removida por um recarregamento vale na hora, tanto em chunks já carregados quanto nos novos.

Dois limites que vale conhecer. Um bloco ou item cujo próprio código calcula uma propriedade ignora o campo por trás dela, então a substituição se aplica mas não muda nada; o vanilla só faz isso com a resistência a explosões das escadas, mas os mods são livres para fazê-lo em qualquer lugar. E itens tornados comestíveis só funcionam em itens sem comportamento próprio de botão direito: um item que já faz algo quando usado continua fazendo isso.

As substituições precisam do pacote no cliente e também no servidor, já que velocidade de mineração, luz e comer acontecem todos na tela do jogador, então não servem para pacotes do lado do servidor. `overrides` na categoria de config `content` desativa a pasta por completo.

## Grupos de dureza

*blocos e itens*

`<namespace>/hardness/*.json`

O caminho do arquivo nomeia o grupo no log e nada mais o lê, então vários arquivos se acumulam.

Dá a um grupo de blocos um multiplicador de tempo de mineração, sorteado por posição de bloco. O bloco em si nunca é alterado: nada é registrado, nada é escrito no mundo, e um mundo aberto sem o pacote é vanilla comum.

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

| Chave             | Obrigatória | Valor                                         | Padrão           | O que faz                                                                                                                                                                                                                                                                 |
| ----------------- | ----------- | --------------------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | sim         | lista de nomes de blocos ou objetos           |                  | O grupo. As mesmas formas de um `replace` de worldgen                                                                                                                                                                                                                     |
| `except`          | não         | lista de nomes de blocos ou objetos           | nenhum           | Retirado do grupo, diga o que disser `blocks`                                                                                                                                                                                                                             |
| `miningTime`      | não         | número, ou objeto com `min` e `max`           | `1.0`            | Quantas vezes mais tempo o bloco leva para quebrar, para um jogador e para um mob `digs` igualmente                                                                                                                                                                       |
| `blastResistance` | não         | número, ou objeto com `min` e `max`           | `1.0`            | Multiplica a resistência a explosões do bloco                                                                                                                                                                                                                             |
| `buckets`         | não         | 1 a 256                                       | `10`             | Em quantos degraus o intervalo é dividido                                                                                                                                                                                                                                 |
| `minHeight`       | não         | int                                           | o fundo do mundo | Abaixo disto o sorteio é o degrau mais duro                                                                                                                                                                                                                               |
| `maxHeight`       | não         | int                                           | o topo do mundo  | Acima disto o sorteio é o degrau mais duro                                                                                                                                                                                                                                |
| `unbreakable`     | não         | booleano                                      | `false`          | `true`: nenhum jogador em sobrevivência ou aventura e nenhum mob `digs` pode quebrar os blocos do grupo, qualquer que seja o `miningTime`. O criativo ainda os quebra, e explosões ainda seguem `blastResistance`. `false`: eles quebram no ritmo que `miningTime` define |
| `field`           | não         | objeto                                        | veja abaixo      | A forma em que o sorteio se agrupa                                                                                                                                                                                                                                        |
| `requires`        | não         | lista de ids de mods ou namespaces de pacotes | nenhum           | O arquivo é ignorado a menos que todos estejam presentes                                                                                                                                                                                                                  |

Um único número dá a todo bloco do grupo o mesmo multiplicador, e nada é sorteado. Um `min` e `max` sorteiam por posição: `max` onde o campo está vazio, `min` no meio de um agrupamento, e os degraus entre eles decididos por `buckets`.

### Mineração de aventura e desbloqueios

*grupos de dureza*

| Chave         | Obrigatória | Valor            | Padrão  | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------- | ----------- | ---------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | não         | booleano         | `false` | `true`: o bloco permanece onde está quando é minerado: os drops, a experiência, o desgaste da ferramenta e o som de quebra acontecem, e o bloco continua ali para ser minerado de novo, então o grupo é um veio sem fim no ritmo que `miningTime` definir. `false`: o bloco é removido quando é minerado, como de costume. O modo criativo o remove como sempre                                                              |
| `adventure`   | não         | objeto           | nenhum  | Quem pode quebrar o grupo no modo aventura, onde nada quebra de outra forma. `tools` lista os itens dos quais um deve estar na mão, vazio para qualquer coisa segurada; `teams`, `players` e `entities` dizem quem, uma equipe pelo nome, um jogador pelo nome, um mob pelo id de entidade para a tarefa `digs`, e os três vazios significa qualquer um com a ferramenta. Sobrevivência e criativo não são afetados          |
| `advancement` | não         | `namespace:path` | nenhum  | O grupo só vale para um jogador depois que ele tiver esse avanço. Dois grupos podem nomear o mesmo bloco, um com avanço e um sem, e o desbloqueado vence; um jogador sem ele recebe o grupo simples, ou o vanilla se não houver. Mobs não têm avanços, então um grupo restrito nunca chega a uma tarefa `digs`, e a resistência a explosões e o sorteio de textura, que não pertencem a nenhum jogador, vêm do grupo simples |
| `becomes`     | não         | objeto           | nenhum  | Os blocos do grupo se transformam em outro bloco, em todo o mundo, no momento em que qualquer jogador obtém `advancement`: `{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`. Todo chunk carregado é varrido de uma vez, e um chunk carregado ou criado depois é varrido ao entrar, então o bloco antigo desaparece de vez. Dê ao novo bloco um grupo próprio para mudar como ele é minerado              |

### O campo

*grupos de dureza*

O sorteio não é feito para cada bloco de forma totalmente isolada, ou duro e macio seriam puro ruído, sem forma alguma. O `field` decide que forma isso toma, e `type` escolhe entre dois caminhos para chegar lá.

```json
{
  "field": { "type": "speckle" }
}
```

| Chave  | Obrigatória | Valor                 | Padrão    | O que faz                    |
| ------ | ----------- | --------------------- | --------- | ---------------------------- |
| `type` | não         | `speckle` ou `seeded` | `speckle` | Qual dos dois abaixo é usado |

#### speckle

*o campo*

Cada bloco sorteia o seu próprio degrau, e um bloco a uma face de distância pode lhe passar um degrau mais fraco. Isso dá pontinhos densos e de grão fino, a maioria de um único bloco, com uma mancha maior aqui e ali onde eles se encontram. É a que mais se aproxima da sensação de minerar no mod em que isto se inspira.

```json
{
  "field": {
    "type": "speckle",
    "chances": [30, 30, 20, 20, 10, 10, 10, 10, 50],
    "spread": 0.15
  }
}
```

| Chave     | Obrigatória | Valor                  | Padrão                                 | O que faz                                                                                                     |
| --------- | ----------- | ---------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------- |
| `chances` | não         | lista de ints, por mil | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | Com que frequência um bloco começa em cada degrau, o mais macio por último. O que sobrar é o degrau mais duro |
| `spread`  | não         | 0.0 a 1.0              | `0.15`                                 | Com que frequência um degrau passa para o bloco vizinho, um degrau mais fraco ou três                         |

A lista é lida do mais macio para trás, então a última entrada é o degrau mais macio e a primeira fica um acima do mais duro. As chances padrão somam 190 por mil, então cerca de oito em cada dez blocos sorteiam sozinhos o degrau mais duro, e `spread` amolece uma parte deles, o que deixa cerca de sete em cada dez no degrau mais duro e o resto se espalha entre eles.

#### seeded

*o campo*

As sementes ficam em uma grade calculada a partir do mundo e da posição, e o degrau de um bloco vem de quão perto ele está da semente mais próxima. Isso dá manchas menos numerosas, maiores e mais redondas, que se fundem umas com as outras, e pode fazer crescer braços.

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

| Chave      | Obrigatória | Valor         | Padrão | O que faz                                  |
| ---------- | ----------- | ------------- | ------ | ------------------------------------------ |
| `cell`     | não         | int, blocos   | `8`    | A distância entre as sementes              |
| `seeds`    | não         | 1 a 4         | `1`    | Sementes em cada célula                    |
| `reach`    | não         | float, blocos | `3.0`  | Até onde chega a influência de uma semente |
| `arms`     | não         | 0 a 6         | `0`    | Braços que irradiam de cada semente        |
| `armReach` | não         | float, blocos | `0.0`  | Até onde chegam os braços                  |

Sem `arms`, as manchas são redondas. Dar braços a uma semente a transforma em um nó com tentáculos, e os braços de nós vizinhos se estendem uns na direção dos outros, o que forma um veio em vez de uma bolha. Mantenha `reach` acima da metade de `cell`, ou as manchas não conseguem se tocar e você acaba com bolas separadas sem nada entre elas.

### Exibindo

*grupos de dureza*

O multiplicador é invisível por si só. Para que o jogador veja quais blocos são resistentes, dê ao bloco um blockstate com uma variante por faixa, todas com o mesmo peso, listadas da mais dura para a mais macia:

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

O Minecraft já escolhe uma variante a partir da posição de um bloco, e um grupo de dureza lhe entrega a faixa no lugar, de modo que a textura e o multiplicador sempre concordam. O pacote de exemplo faz exatamente isso com a sua pedra de rubi.

Três coisas precisam estar certas, e nenhuma delas avisa quando está errada.

**Exatamente `buckets` entradas, todas com o mesmo peso.** A faixa é usada como uma posição na lista, então uma lista de tamanho diferente, ou uma em que os pesos diferem, aponta em silêncio para a textura errada.

**Um nome de modelo com `block/` na frente.** Um blockstate nesta versão nomeia o arquivo do modelo por inteiro, então `"model": "mypack:block/stone_step0"` lê `models/block/stone_step0.json`; um `mypack:stone_step0` sem prefixo procura `models/stone_step0.json`, que não existe, e a entrada é descartada sem nenhum aviso.

**A mesma chave que o jogo pede.** Um bloco com um único estado usa a chave `""`, e a pedra do vanilla é um desses. Um bloco com propriedades usa a chave formada por todas elas, então uma substituição para um tronco quer `axis=x`, `axis=y` e `axis=z`, cada um com a sua própria lista.

Ative `worldgenDebug` e cada grupo de dureza é conferido com o seu modelo compilado ao entrar em um mundo, nomeando o blockstate, quantas variantes sobreviveram, que textura cada uma acabou recebendo e quais pacotes o jogo mesclou para chegar lá. É a forma mais rápida de achar qualquer um dos três problemas acima, e também avisa quando a substituição de um blockstate compartilhado alterou um estado que o grupo nunca nomeou.

### O que não alcança

*grupos de dureza*

Só a mineração do próprio jogador é alterada. Máquinas que quebram blocos leem a dureza do bloco diretamente e não são afetadas. Blocos colocados por um jogador são sorteados como quaisquer outros, já que o sorteio pertence ao lugar e não ao bloco, e um bloco levado para outro lugar assume o que o novo lugar determinar.

## Compostáveis

*blocos e itens*

`<namespace>/compostables/*.json`

O caminho do arquivo o nomeia no log e nada mais o lê, então vários arquivos se acumulam.

Altera quais itens um compostador aceita e a chance de cada um deles subir o nível. Um pacote adiciona os próprios itens ou tira itens do vanilla. O loader escreve o resultado como o data map `neoforge:compostables`, então o compostador e os aldeões leem isso do mesmo jeito que leem qualquer data map.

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

| Chave          | Tipo              | Padrão | O que faz                                                                                                                                                             |
| -------------- | ----------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | lista             | nenhum | Itens a tornar compostáveis. Cada entrada é um objeto com as chaves abaixo.                                                                                           |
| `add[].item`   | id de item ou tag | nenhum | O item como `namespace:name`, ou uma tag de item como `#namespace:name`. Um item desconhecido registra uma linha no log com o arquivo e o id, e a entrada é ignorada. |
| `add[].chance` | número            | nenhum | A chance de 0 a 1 de que um item suba o compostor um nível. Uma entrada sem chance, ou com chance fora de 0 a 1, registra uma linha no log e é ignorada.              |
| `remove`       | lista de itens    | nenhum | Itens ou tags `#` a retirar da tabela, inclusive os do vanilla. Um item desconhecido registra uma linha no log e é ignorado.                                          |
| `requires`     | lista             | nenhum | Ids de pacotes que precisam estar todos carregados para o arquivo valer.                                                                                              |

Quando duas entradas nomeiam o mesmo item, vale a que for lida por último. Um carregamento registra `Loaded N compostable(s) and M compostable removal(s)`. Retirar um arquivo tira as suas entradas na próxima vez que os pacotes forem lidos.

## Sementes de grama

*blocos e itens*

`<namespace>/grass_seeds/*.json`

O caminho do arquivo o nomeia no log e nada mais o lê, então vários arquivos se acumulam.

Altera as sementes que caem ao quebrar grama. Um pacote adiciona a própria semente à lista ou tira uma semente do vanilla. O loader edita as tabelas de saque `minecraft:blocks/short_grass` e `minecraft:blocks/tall_grass`: onde uma tabela faz cair sementes de trigo, agora ela escolhe uma semente de uma lista com pesos, e a chance da tabela, o bônus de fortuna e as regras de explosão continuam valendo sobre a escolha.

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| Chave          | Tipo                  | Padrão | O que faz                                                                                                                          |
| -------------- | --------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | lista                 | nenhum | Sementes a acrescentar. Cada entrada é um objeto com as chaves abaixo.                                                             |
| `add[].item`   | id de item            | nenhum | A semente como `namespace:name`. Um item desconhecido registra uma linha no log com o arquivo e o id, e a entrada é ignorada.      |
| `add[].weight` | número                | `10`   | Quão provável é a semente em relação às outras da lista. As sementes de trigo do vanilla pesam 10. Nunca abaixo de 1.              |
| `remove`       | lista de ids de itens | nenhum | Sementes a retirar da lista. Só as sementes de trigo estão nela no início; um `remove` que não casa com nada registra isso no log. |
| `requires`     | lista                 | nenhum | Ids de pacotes que precisam estar todos carregados para o arquivo valer.                                                           |

Primeiro rodam as remoções de todos os arquivos, depois as adições de todos, então uma semente retirada em um arquivo e acrescentada em outro fica presente. As tabelas são refeitas a partir das do próprio jogo a cada carregamento, então tirar um pacote restaura as sementes de trigo. Um carregamento registra `Loaded N grass seed(s)`.

---

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](03-blocks-and-items-1.md) · [Próximo →](04-crafting-loot-and-trade.md)
