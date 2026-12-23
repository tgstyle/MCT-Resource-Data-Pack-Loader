[Índice](../../HOWTO.md#português-portugal) · [← Anterior](09-control-1.md) · [Seguinte →](10-other-mods.md)

## O que faz cada grupo

*controlo*

### Minérios

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockOres": true,
    "oreWhitelist": ["minecraft", "mypack"],
    "oreTypes": ["COAL", "IRON"],
    "oreTypesAreBlacklist": true,
    "blockOreDimensions": [0, -1],
    "blockOreDimensionsAreBlacklist": false,
    "prospectItems": ["minecraft:compass=iron_vein|coal_seam", "mypack:dowsing_rod=*,12"],
    "prospectItemsAreBlacklist": false,
    "prospectWear": 2,
    "prospectSlow": 2,
    "prospectDrops": false
  }
}
```

| Definição                        | Tipo                      | Predefinição    | O que faz                                                                                                                                                                                                                                                                                                                       |
| -------------------------------- | ------------------------- | --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | booleano                  | `false`         | `true`: impede todos os mods e o Minecraft de gerarem minério, exceto os mods indicados em `oreWhitelist`. Só se consegue alcançar a geração que passa pelo evento de geração de minério do Forge, que é a do Minecraft e a da maioria dos mods, mas não de todos. `false`: o minério gera como normalmente, e nada é bloqueado |
| `oreWhitelist`                   | lista de ids de mods      | `["minecraft"]` | Os mods que ainda podem gerar minério enquanto `blockOres` está `true`                                                                                                                                                                                                                                                          |
| `oreTypes`                       | lista de tipos de minério | nenhum          | A que tipos de minério se aplica o bloqueio, escritos como nomes do Forge, `COAL`, `IRON`. Vazio significa todos os tipos                                                                                                                                                                                                       |
| `oreTypesAreBlacklist`           | booleano                  | `true`          | `true`: os tipos em `oreTypes` são os bloqueados. `false`: só esses tipos se geram                                                                                                                                                                                                                                              |
| `blockOreDimensions`             | lista de números inteiros | nenhum          | As dimensões a que se aplica o bloqueio de minério; vazio significa todas. Uma dimensão fora do âmbito não é tocada de todo, pelo que os minérios de outro mod são gerados aí enquanto a Superfície continua bloqueada                                                                                                          |
| `blockOreDimensionsAreBlacklist` | booleano                  | `false`         | `true`: as dimensões listadas são as deixadas em paz. `false`: só as dimensões listadas são afetadas                                                                                                                                                                                                                            |
| `prospectItems`                  | lista de `item=entries`   | nenhum          | Itens que prospetam entradas de worldgen em forma de `vein` quando um jogador agachado parte um bloco com um deles na mão. A forma está no parágrafo abaixo                                                                                                                                                                     |
| `prospectItemsAreBlacklist`      | booleano                  | `false`         | `true`: a lista de cada item são as entradas que ele não lê. `false`: a lista de cada item são as entradas que ele lê                                                                                                                                                                                                           |
| `prospectWear`                   | número inteiro            | `2`             | Quantas vezes o desgaste normal custa à ferramenta uma quebra de prospeção. `2`, o dobro, é o mínimo permitido, e um item sem durabilidade não paga nada                                                                                                                                                                        |
| `prospectSlow`                   | número inteiro            | `2`             | Quantas vezes mais tempo leva um jogador agachado com um item marcado a partir um bloco. `1` é a velocidade normal                                                                                                                                                                                                              |
| `prospectDrops`                  | booleano                  | `false`         | `true`: um bloco partido em modo de prospeção continua a largar itens e a dar experiência. `false`: a amostra é gasta                                                                                                                                                                                                           |

**A leitura.** Uma entrada de `prospectItems` escreve-se `item=entry|entry[,radius in chunks]`, ou `item=*[,radius]` para todas as entradas de filão, sendo o raio predefinido 8. Um jogador agachado que parta um bloco com um destes itens na mão é informado, por cada entrada que o item lê, `Possible hit on <ore> <direction> of this location, <deeper down | higher up | at about this depth>`: uma de oito direções da rosa dos ventos, desde o bloco partido até ao filão semeado mais próximo, e nunca uma posição; `at this location` quando o bloco já está ao alcance do filão, e `No sign of anything here` quando nada está semeado dentro do raio. O minério é designado pelo `prospectAs` da entrada ou, na falta dele, pelo nome do ficheiro. A leitura repete os mesmos sorteios que a geração faz, por isso acerta mesmo em terreno que ainda não foi criado, e um item marcado diz na sua dica de ferramenta o que prospeta.

### Biomas

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockBiomes": true,
    "biomeWhitelist": ["minecraft", "mypack"],
    "biomeNames": ["minecraft:mesa", "minecraft:mesa_rock"],
    "biomeNamesAreBlacklist": true,
    "blockBiomeDimensions": [0],
    "blockBiomeDimensionsAreBlacklist": false
  }
}
```

| Definição                          | Tipo                      | Predefinição      | O que faz                                                                                                                                                                                                                                                                                                                                                                                  |
| ---------------------------------- | ------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockBiomes`                      | booleano                  | `false`           | `true`: impede a geração de todos os biomas, exceto os dos mods em `biomeWhitelist`. Os biomas bloqueados são substituídos no mapa de biomas já concluído, a única forma de chegar aos oceanos, ilhas de cogumelos, variantes das terras baldias, selva, colinas e margens. Bloqueia todos e a Superfície torna-se, por si só, um mundo vazio. `false`: os biomas geram como habitualmente |
| `biomeWhitelist`                   | lista de ids de mods      | `minecraft`       | Os mods cujos biomas continuam a ser gerados enquanto `blockBiomes` é `true`. Um bioma de pacote usa o namespace do pacote                                                                                                                                                                                                                                                                 |
| `biomeNames`                       | lista de nomes de biomas  | nenhum            | Biomas a que isto se aplica por nome, seja quem for o dono e diga o que disser a whitelist. Um nome visível como `Birch Forest`, um nome de registo completo, um caminho simples como `mesa`, ou um tipo de dicionário de biomas `#`, em qualquer combinação de maiúsculas e minúsculas                                                                                                    |
| `biomeNamesAreBlacklist`           | booleano                  | `true`            | `true`: os nomes em `biomeNames` são bloqueados. `false`: só esses nomes se geram                                                                                                                                                                                                                                                                                                          |
| `blockBiomeDimensions`             | lista de números inteiros | `0`, a Superfície | As dimensões a que se aplica o bloqueio de biomas. Vazio significa todas                                                                                                                                                                                                                                                                                                                   |
| `blockBiomeDimensionsAreBlacklist` | booleano                  | `false`           | `true`: o bloqueio ignora as dimensões listadas. `false`: aplica-se apenas a elas                                                                                                                                                                                                                                                                                                          |

`blockBiomes` e `biomeWhitelist` funcionam por mod, e `biomeNames` com `biomeNamesAreBlacklist` por nome. Os biomas bloqueados são substituídos no mapa de biomas já concluído, que é a única forma de chegar aos oceanos, ilhas de cogumelos, variantes das terras baldias, selva, colinas e margens, porque estes são escolhidos fora das listas que um mod pode editar. Bloqueia todos os biomas e a Superfície torna-se, por si só, um mundo vazio. `blockBiomeDimensions` limita tudo isto a certas dimensões (vazio significa todas), e `blockBiomeDimensionsAreBlacklist` transforma essa lista numa exclusão.

`biomeNames`, `biomeWhitelist` e `flatBedrockBiomes` também aceitam entradas de padrão e combinadas, além dos nomes simples. Isto bloqueia o bioma mesa, todos os biomas cujo nome termina em `ocean` e todos os biomas com `ocean` no nome que sejam frios ou o deep ocean:

```json
{
  "settings": {
    "biomeNames": [
      "minecraft:mesa",
      {"regex": "minecraft:.*ocean"},
      {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}
    ],
    "biomeNamesAreBlacklist": true
  }
}
```

| Entrada                  | Corresponde a                                                                                                                                                   |
| ------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `{"regex": "<pattern>"}` | Biomas cujo nome completo no registo, como `minecraft:deep_ocean`, corresponde ao padrão inteiro. Em `biomeWhitelist`, a entrada testa o bioma, não o id do mod |
| `{"and": [<entries>]}`   | Biomas a que todas as entradas lá dentro correspondem                                                                                                           |
| `{"or": [<entries>]}`    | Biomas a que pelo menos uma entrada lá dentro corresponde                                                                                                       |

Uma entrada dentro de `and` ou `or` é um nome simples, nas formas acima, ou outro objeto. Um padrão que não é uma regex válida regista no log o ficheiro, a lista e o padrão, e a sua entrada é ignorada. Um padrão que não corresponde a nenhum bioma registado também fica registado no log. Ver a página de referência para a tabela completa.

#### Funcionalidades e lagos por bioma

*o que cada grupo faz*

**Uma entrada de bioma pode remover funcionalidades do mundo e acrescentar um lago.** O objeto `biomes` dentro de `settings` aceita uma entrada por bioma, indicada pelo seu id, um caminho simples como `plains`, um nome amigável, ou um tipo de bioma `#` como `#SANDY`. `remove_features` lista as funcionalidades que deixam de gerar nos biomas que a entrada indica. `lakes` acrescenta um lago de um bloco escolhido nesses biomas.

```json
{
  "settings": {
    "biomes": {
      "minecraft:plains": {
        "remove_features": ["minecraft:lake_water", "minecraft:tree"],
        "lakes": { "block": "minecraft:lava", "chance": 6 }
      },
      "#SANDY": {
        "remove_features": ["minecraft:cactus", "minecraft:desert_well"]
      }
    }
  }
}
```

| Chave             | Tipo           | Predefinição | O que faz                                                                                                                                                                                                                              |
| ----------------- | -------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | lista de ids   | nenhuma      | Funcionalidades cuja geração é cancelada nos biomas que a entrada indica. Um id que não está na tabela abaixo é registado no log uma vez, com os ids conhecidos, e ignorado                                                            |
| `lakes`           | objeto         | nenhuma      | Acrescenta um lago de `block` nos biomas que a entrada indica, colocado pelo gerador de lagos do vanilla quando a população do chunk termina. Um chunk com uma aldeia não recebe nenhum, como acontece com os lagos de água do vanilla |
| `lakes.block`     | id de bloco    | nenhuma      | O bloco com que o lago é preenchido: `minecraft:water`, `minecraft:lava` ou qualquer outro bloco. Obrigatório                                                                                                                          |
| `lakes.chance`    | número inteiro | `4`          | Um chunk em cada tantos recebe um lago, como o `waterLakeChance` do vanilla. `1` é todos os chunks. Cada lago é uma tentativa num sítio aleatório, e uma tentativa que não encontra espaço para um lago não coloca nada                |

| Id da funcionalidade          | O que deixa de gerar                |
| ----------------------------- | ----------------------------------- |
| `minecraft:tree`              | Árvores                             |
| `minecraft:flower`            | Flores                              |
| `minecraft:grass`             | Erva alta e fetos                   |
| `minecraft:dead_bush`         | Arbustos mortos                     |
| `minecraft:mushroom`          | Cogumelos                           |
| `minecraft:big_mushroom`      | Cogumelos gigantes                  |
| `minecraft:reed`              | Cana-de-açúcar                      |
| `minecraft:cactus`            | Cactos                              |
| `minecraft:sand`              | Manchas de areia                    |
| `minecraft:gravel`            | Manchas de cascalho                 |
| `minecraft:clay`              | Manchas de argila                   |
| `minecraft:lily_pad`          | Nenúfares                           |
| `minecraft:pumpkin`           | Manchas de abóbora                  |
| `minecraft:desert_well`       | Poços do deserto                    |
| `minecraft:ice_spike`         | Picos de gelo                       |
| `minecraft:fossil`            | Fósseis                             |
| `minecraft:forest_rock`       | Calhaus com musgo                   |
| `minecraft:lake_water`        | Lagos de água                       |
| `minecraft:lake_lava`         | Lagos de lava                       |
| `minecraft:dungeon`           | Masmorras                           |
| `minecraft:animals`           | Animais criados com o chunk         |
| `minecraft:freeze`            | Camadas de gelo e neve à superfície |
| `minecraft:nether_fire`       | Fogo do Nether                      |
| `minecraft:nether_glowstone`  | Aglomerados de glowstone do Nether  |
| `minecraft:nether_lava`       | Lava do Nether                      |
| `minecraft:nether_lava_small` | Pequenas bolsas de lava do Nether   |
| `minecraft:nether_magma`      | Magma do Nether                     |

Uma funcionalidade é avaliada pelo bioma num ponto do chunk que está a ser populado, por isso um chunk numa fronteira de biomas segue esse bioma por inteiro. `minecraft:lake_water` e `minecraft:lake_lava` param os lagos que o gerador do mundo faz sozinho, e deixam os que `lakes` acrescenta.

### Geradores

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockWorldGenerators": true,
    "generatorWhitelist": ["minecraft", "mypack"],
    "blockedGenerators": ["tconstruct"],
    "blockGeneratorDimensions": [0],
    "blockGeneratorDimensionsAreBlacklist": false,
    "generatorTypes": ["ores", "lakes"],
    "generatorTypesAreBlacklist": true,
    "generatorTypeMap": ["mrtjpcore=ores", "deworldgenhandler=structures"],
    "logBlockedGenerators": true
  }
}
```

| Definição                              | Tipo                                               | Predefinição      | O que faz                                                                                                                                                                                                                                                                                                                                   |
| -------------------------------------- | -------------------------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | booleano                                           | `false`           | `true`: impede que outros mods gerem através dos seus próprios geradores de mundo, que é como os mods acrescentam o que os eventos do Forge nunca veem: ilhas de slime, cristais de caverna e coisas do género. A geração dos pacotes deste mod nunca é bloqueada. `false`: os geradores de mundo dos outros mods correm como habitualmente |
| `generatorWhitelist`                   | lista de ids de mods                               | `minecraft`       | Os mods que ainda podem executar os seus próprios geradores                                                                                                                                                                                                                                                                                 |
| `blockedGenerators`                    | lista de ids de mods ou partes de nomes de classes | nenhum            | Geradores individuais bloqueados em absoluto, diga o que disser a whitelist                                                                                                                                                                                                                                                                 |
| `blockGeneratorDimensions`             | lista de números inteiros                          | `0`, a Superfície | As dimensões a que isto se aplica. Vazio significa todas                                                                                                                                                                                                                                                                                    |
| `blockGeneratorDimensionsAreBlacklist` | booleano                                           | `false`           | `true`: o bloqueio ignora as dimensões listadas. `false`: aplica-se apenas a elas                                                                                                                                                                                                                                                           |
| `generatorTypes`                       | lista de tipos                                     | nenhum            | Bloqueia pelo que um gerador produz, em vez de por quem é o seu dono: `ores`, `structures`, `flora`, `lakes`, `terrain`, ou `unknown` para os que nada identificou                                                                                                                                                                          |
| `generatorTypesAreBlacklist`           | booleano                                           | `true`            | `true`: os tipos em `generatorTypes` são os bloqueados. `false`: só esses tipos se geram                                                                                                                                                                                                                                                    |
| `generatorTypeMap`                     | lista de `pattern=type`                            | nenhum            | Tipos para geradores que o nome da classe não descreve, sendo o padrão um id de mod ou parte do nome de uma classe de gerador. As entradas mapeadas são verificadas antes das palavras integradas, pelo que também corrigem um gerador que as palavras interpretem mal                                                                      |
| `logBlockedGenerators`                 | booleano                                           | `true`            | `true`: regista cada gerador com o tipo que recebeu da primeira vez que é bloqueado. `/rdplserver generators` mostra os totais acumulados por mod e tipo. `false`: nada é registado                                                                                                                                                         |

`blockWorldGenerators` impede que outros mods gerem através dos seus próprios geradores de mundo, que é como os mods acrescentam o que os eventos do Forge nunca veem, ilhas de slime, cristais de caverna e coisas do género. `generatorWhitelist` mantém os mods indicados, `blockedGenerators` indica geradores individuais, e a geração dos pacotes deste mod nunca é bloqueada. `blockGeneratorDimensions` limita-o a certas dimensões, com `blockGeneratorDimensionsAreBlacklist` para inverter a lista.

`generatorTypes` bloqueia pelo que um gerador produz, em vez de pelo mod que é seu dono: `ores`, `structures`, `flora`, `lakes`, `terrain`, ou `unknown` para os que nada identificou. `generatorTypesAreBlacklist` decide o sentido: com `true`, os tipos listados são bloqueados; com `false`, só os tipos listados são gerados. Um tipo bloqueia diga o que disser a whitelist, tal como `oreTypes`, por isso podes impedir todos os mods de acrescentar minério e deixar em paz as suas masmorras e árvores.

O tipo vem do nome da classe do gerador, comparado com uma lista integrada de palavras por tipo. Isso identifica corretamente a maioria dos mods, `NetherOreGenerator` é minérios, `SlimeIslandGenerator` é estruturas, mas um gerador batizado sem nada de particular, como o `SimpleGenHandler` do ProjectRed ou o `DEWorldGenHandler` do Draconic Evolution, acaba como `unknown`. `generatorTypeMap` corrige esses casos à mão, um `pattern=type` por linha, em que o padrão é um id de mod ou parte do nome de uma classe de gerador:

```
mrtjpcore=ores
deworldgenhandler=structures
```

As entradas mapeadas são verificadas antes das palavras integradas, pelo que também corrigem um gerador que as palavras interpretem mal. Com `logBlockedGenerators` a `true`, cada gerador é registado com o tipo que recebeu na primeira vez que é bloqueado, e `/rdplserver generators` mostra os totais acumulados por mod e tipo.

### Substituições

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockReplacements": [
      "bigreactors:oreyellorite=minecraft:stone",
      "mekanism:oreblock:0=minecraft:stone"
    ],
    "blockReplacementDimensions": [0],
    "blockReplacementDimensionsAreBlacklist": false,
    "blockReplacementMinHeight": 0,
    "blockReplacementMaxHeight": 255,
    "blockReplacementKey": "cleanup_v1"
  }
}
```

| Definição                                | Tipo                      | Predefinição | O que faz                                                                                                                                                                                             |
| ---------------------------------------- | ------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | lista de `block=block`    | nenhum       | Blocos trocados em chunks que já existem, com um meta opcional de cada lado. Cada chunk é processado uma vez ao carregar e marcado nos seus próprios dados, de modo que nunca é processado duas vezes |
| `blockReplacementDimensions`             | lista de números inteiros | nenhum       | As dimensões a que isto se aplica. Vazio significa todas                                                                                                                                              |
| `blockReplacementDimensionsAreBlacklist` | booleano                  | `false`      | `true`: a substituição ignora as dimensões listadas. `false`: aplica-se apenas a elas                                                                                                                 |
| `blockReplacementMinHeight`              | número inteiro            | `0`          | O y mais baixo que examina                                                                                                                                                                            |
| `blockReplacementMaxHeight`              | número inteiro            | `255`        | O y mais alto que examina                                                                                                                                                                             |
| `blockReplacementKey`                    | texto                     | `0000`       | Altera-a e todos os chunks voltam a passar pela substituição                                                                                                                                          |

`blockReplacements` troca blocos em chunks que já existem, um `block=block` por linha, com um meta opcional de cada lado:

```
bigreactors:oreyellorite=minecraft:stone
mekanism:oreblock:0=minecraft:stone
tconstruct:ore:0=minecraft:netherrack
```

Cada chunk é processado uma vez, quando carrega do disco, e marcado nos dados do próprio chunk para nunca ser processado duas vezes. Um chunk gerado pela primeira vez é limpo na vez seguinte em que carrega, e não de imediato, porque os chunks vizinhos ainda estão a escrever nele enquanto ele é gerado. Um chunk no limite da área explorada é limpo, mas não marcado, de modo que é limpo outra vez quando o terreno à sua volta passa a existir. `blockReplacementDimensions` e `blockReplacementDimensionsAreBlacklist` escolhem onde, `blockReplacementMinHeight` e `blockReplacementMaxHeight` escolhem a faixa do mundo a examinar, e `blockReplacementKey` é um texto que alteras para fazer todos os chunks passarem por isto outra vez. Funciona com `retrogen` a `true` ou não, uma vez que um mundo que precisa de limpeza costuma ser um mundo ao qual não queres acrescentar filões novos. Apenas troca blocos: algo que um mod gerou como estrutura não pode ser retirado por este meio, porque o terreno que substituiu nunca foi registado.

### Aldeias

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageBlocks": [
      "minecraft:cobblestone=mypack:ruby_brick",
      "minecraft:cobblestone=minecraft:mossy_cobblestone,20",
      "minecraft:planks=minecraft:sandstone,100,under=minecraft:sand"
    ],
    "villagePieces": ["field1", "field2"],
    "villagePiecesAreBlacklist": true,
    "villagePlotsLeast": 12,
    "villagePlotsMost": 30,
    "villagePlotsBackRow": true,
    "villageTieStreets": true,
    "villageBlockSizes": ["32=3", "64=1"],
    "villageLayout": "mypack:downtown",
    "villageCitySpacing": 1,
    "villagePathSupportBlock": "minecraft:cobblestone",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:stone_slab",
    "villagePathBridgeDrop": 4,
    "villagePathBridgeFrameBlock": "minecraft:log",
    "villagePathBridgeFrameTopBlock": "minecraft:planks",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathPierCargo": ["minecraft:chest=1", "minecraft:hay_block=2,2", "empty=5"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:glowstone",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stone_slab",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 25,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villageSubwayLines": 1,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "ew",
    "villageSubwayWidth": 3,
    "villageSubwayTracks": 1,
    "villageSubwayTrackGap": 2,
    "villageSubwayBlock": "minecraft:rail",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks",
    "villageSubwayTieRun": 2,
    "villageSubwayShoulderBlock": "minecraft:cobblestone",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "minecraft:golden_rail",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwaySurfaces": 25,
    "villageSubwayStationLength": 12,
    "villageSubwayStationRun": 96,
    "villageSubwayStationRepeat": 12,
    "villageSubwayStationFoot": 4,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stone_slab",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5
  }
}
```

| Definição                   | Tipo                            | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                      |
| --------------------------- | ------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageBlocks`             | lista de `original=replacement` | nenhum       | Os blocos com que as peças da aldeia são construídas, aplicados depois de todos os outros mods terem dito o que tinham a dizer. Um par pode levar uma probabilidade e uma condição e passa então a ser uma regra; os campos estão na tabela abaixo                                                                                                                             |
| `villagePieces`             | lista de nomes de peças         | nenhum       | Peças de aldeia do vanilla indicadas uma por linha: `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1`, `field2`. Um lote de pacote é designado pelo seu próprio modelo, e o mesmo vale para peças que outros mods acrescentam                                                                                                                |
| `villagePiecesAreBlacklist` | booleano                        | `true`       | `true`: as peças listadas são bloqueadas. `false`: só essas peças são geradas, e uma whitelist só remove peças do próprio vanilla                                                                                                                                                                                                                                              |
| `villagePlotsLeast`         | número inteiro                  | `0`          | O mínimo de lotes construídos com que uma aldeia se contenta, contando casas, quintas e lotes de pacote, mas nunca estradas, tochas nem o poço. Uma aldeia que sai mais pequena é regenerada algumas vezes e vence a maior disposição. `0` mantém o vanilla                                                                                                                    |
| `villagePlotsBackRow`       | booleano                        | `true`       | `true`: depois de a aldeia ter crescido, uma segunda passagem assenta uma parcela diretamente atrás de cada parcela que dá frente para uma rua, virada para ela, com o mesmo sorteio e o mesmo teste de espaço, de modo que o interior de um quarteirão entre duas ruas fica construído em vez de ficar vazio. `false`: o interior de um quarteirão entre duas ruas fica vazio |
| `villagePlotsMost`          | número inteiro                  | `0`          | O máximo que pode ter; no máximo, para de crescer de vez, sem mais edifícios e sem mais estradas. `0` mantém o vanilla                                                                                                                                                                                                                                                         |
| `villageTieStreets`         | booleano                        | `true`       | `true`: um bairro que não consegue prolongar as suas ruas até à aldeia existente recebe uma rua de ligação reta traçada até à rua mais próxima com que se alinha. `false`: esse bairro é desfeito                                                                                                                                                                              |
| `villageCitySpacing`        | número inteiro, 0 a 256         | `0`          | `1`, com `terrainAdaptation` a `true`, faz de todos os bairros do mundo uma cidade, a cidade contínua. Na 1.12.2 só `1` muda alguma coisa: `0` e qualquer outro número mantêm as aldeias semeadas por `structureSpacing`                                                                                                                                                       |
| `villageBlockSizes`         | lista de `size=weight`          | nenhum       | A profundidade dos quarteirões entre as ruas paralelas de uma cidade, sorteada uma vez por bairro a partir da posição da sua praça. Vazio dimensiona todos os quarteirões pelo maior lote que o pacote inclui                                                                                                                                                                  |
| `villageLayout`             | texto                           | vazio        | Indica um [mapa de disposição de cidade](07-generating-the-world.md#mapas-de-disposição-de-cidades), ou uma lista ponderada deles, que dispõe a aldeia a partir de uma planta de ruas desenhada, em vez de a fazer crescer                                                                                                                                                     |

As aldeias usam as mesmas listas `structure=value` que todas as outras estruturas, sob o nome `villages`, pelo que `structureSpacing`, `structureMinDistanceFromSpawn`, `structureBiomes` e `structureBiomesAreBlacklist` as alcançam todas. Uma lista `structureBiomes` que não seja uma blacklist também acrescenta qualquer bioma indicado que a lista própria da estrutura nunca continha, de modo que as aldeias podem ser enviadas para as montanhas; para isso, indica-os pelo nome de registo, já que só os nomes de registo podem acrescentar. O seu espaçamento tem um mínimo de 9, porque o vanilla lhe subtrai 8. `villagePieces` pertence ao mesmo grupo, pelo que um único interruptor cobre tudo o que diz respeito ao local onde as aldeias vão e ao que são construídas, enquanto o grupo `villages` cobre apenas os lotes que um pacote acrescenta.

`villageBlocks` substitui os blocos com que uma aldeia é construída, como pares `original=replacement`: `minecraft:cobblestone=mypack:ruby_brick`. É aplicado depois de todos os outros mods terem dito o que tinham a dizer, pelo que um pacote vence sempre, mesmo contra mods que trocam os materiais das aldeias por bioma. Os dois lados aceitam um nome de bloco simples ou um nome com estados. As estradas são indicadas em separado por `villagePathBlock` e pelos seus irmãos.

Um par pode levar uma probabilidade e uma condição a seguir, escritas como campos separados por vírgulas, e então passa a ser uma regra em vez de uma troca simples. `minecraft:cobblestone=minecraft:mossy_cobblestone,20` gasta um quinto do pedregulho que uma aldeia assenta; `minecraft:planks=minecraft:sandstone,100,under=minecraft:sand` muda o piso apenas onde uma casa fica sobre areia. Os campos a seguir ao par podem vir por qualquer ordem, e uma entrada que indique um campo que não sabe ler é recusada por inteiro, em vez de aplicada pela metade.

| Campo         | Valor                   | Predefinição | O que faz                                              |
| ------------- | ----------------------- | ------------ | ------------------------------------------------------ |
| probabilidade | número inteiro, 1 a 100 | `100`        | Com que frequência a regra se aplica, em cem           |
| `at=`         | nome de bloco           | nenhum       | Só onde este bloco já está no local em que se constrói |
| `under=`      | nome de bloco           | nenhum       | Só onde este bloco fica mesmo por baixo do local       |

Um par simples é respondido quando uma peça pergunta ao jogo com que deve ser construída, pelo que muda de uma só vez todas as paredes desse bloco. Uma regra é avaliada onde o bloco é de facto assente, um local de cada vez, o que permite que uma probabilidade e uma condição signifiquem alguma coisa, e vê o bloco tal como está prestes a ser colocado, depois de qualquer par simples ter dito o que tinha a dizer. Os locais em que cai uma probabilidade são calculados a partir da semente do mundo e do próprio local, de modo que o mesmo mundo gasta sempre os mesmos blocos, por muitas vezes que seja gerado.

As estradas nunca são regidas por regras, para que os declives, as pontes e os desenhos de entroncamento continuem a reconhecer a estrada que assentaram. Um lote de modelo assenta o seu próprio ficheiro `.nbt` em vez de construir à maneira do jogo, pelo que as regras não chegam ao seu interior; os seus blocos são os do próprio ficheiro. Os pares simples e as regras funcionam com `terrainAdaptation` a `true` ou não.

`villagePieces` indica peças de aldeia do vanilla, `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1` e `field2`, e `villagePiecesAreBlacklist` decide o sentido, de modo que podes eliminar os campos de trigo do vanilla e manter as casas, ou listar as únicas peças que queres. Um lote de pacote é designado pelo seu próprio modelo: o nome completo, `mypack:big_house`, ou apenas `big_house`, ou o nome do próprio lote, se preferires. Assim, um pacote pode trazer dez lotes e um modelo de mundo pode descartar um deles sem tocar nos outros nove. O mesmo vale para as peças que outros mods acrescentam, entre elas as casas do Tektopia ou os lotes do Recurrent Complex: uma whitelist só remove peças do próprio vanilla, por isso listar as do vanilla que queres não apagará discretamente as de outra pessoa. Para descartar uma peça de um mod, usa uma blacklist e indica-a, `tekhouse2` e afins.

`villagePlotsLeast` e `villagePlotsMost` limitam com quantos lotes uma aldeia é construída, contando casas, quintas e lotes de pacote, nunca estradas, tochas nem o poço. Uma aldeia que sai abaixo do mínimo é regenerada com um tamanho maior, algumas tentativas, e vence a maior disposição, de modo que um terreno apertado ainda pode ficar aquém do pedido. No máximo, a aldeia para de crescer de vez: sem mais edifícios e sem mais estradas. `0` em qualquer das pontas mantém aí o comportamento do vanilla.

`villageTieStreets`, `true` a menos que se defina o contrário, assenta uma rua de ligação para um bairro que não consegue prolongar as suas ruas até à aldeia já estabelecida: uma rua reta de largura total, desde uma das pontas de rua do bairro até à rua estabelecida mais próxima com que se alinha, quando essa linha é mais longa do que a largura de uma estrada, não passa de 112 filas, está livre de qualquer peça, não fica ao lado de uma rua paralela, não atravessa um túnel e é plana o suficiente para se andar. Sem ela, esse bairro é desfeito, o que mantém uma cidade em terreno acidentado restrita à sua praça e a quatro ruas; com ela, o bairro junta-se à aldeia e continua a crescer. Uma cidade em terreno plano raramente precisa dela, e vem com `true` por predefinição para que um pacote que peça uma cidade grande a receba; põe `false` para manter pequena uma cidade em terreno acidentado.

`villageBlockSizes` define a profundidade dos quarteirões entre as ruas paralelas de uma cidade, como entradas ponderadas `size=weight`: `32=3` e `64=1` colocam três bairros em cada quatro com quarteirões de 32 de profundidade e os restantes com 64. Cada bairro sorteia o seu tamanho uma vez a partir da posição da sua praça, de modo que o mesmo mundo recebe sempre a mesma mistura. As suas ruas ramificam ruas laterais ao longo do comprimento a cada dois quarteirões mais a largura de uma estrada, por isso um bairro de 16 é uma malha fina e um de 64 uma malha grossa, e duas ruas paralelas mantêm entre si essa quantidade de blocos mais a do bairro vizinho, de modo que um bairro de 32 ao lado de um de 64 deixa 96 entre elas. Só se constroem ao longo das ruas de um bairro os lotes que cabem na profundidade, e, entre os que cabem, a probabilidade de um lote é o seu peso vezes a sua largura, pelo que os quarteirões profundos favorecem os edifícios que os preenchem e um lote de 64 de largura nunca fica de frente para um quarteirão de 32 de profundidade. O comprimento das ruas e o espaçamento das praças continuam a seguir o maior lote que o pacote inclui, o que permite que todos os bairros alcancem a cidade. Vazio dimensiona todos os quarteirões por esse maior lote e ramifica ruas apenas nas pontas, como antes.

`villageLayout` indica um [mapa de disposição de cidade](07-generating-the-world.md#mapas-de-disposição-de-cidades) que dispõe a aldeia a partir de uma planta de ruas desenhada, em vez de a fazer crescer; vazio cresce como de costume. Uma lista ponderada como `mypack:downtown=3,mypack:harbor` escolhe um mapa por aldeia, com uma entrada sem peso a pesar 1, sorteada a partir da posição da aldeia e da semente do mundo, para que o mesmo mundo dê sempre o mesmo mapa no mesmo sítio.

#### Estradas de aldeias

*aldeias*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villagePathBlock": "minecraft:stonebrick",
    "villagePathSupportBlock": "minecraft:gravel",
    "villagePathBridgeBlock": "minecraft:planks",
    "villagePathBridgeBarrierBlock": "minecraft:oak_fence",
    "villagePathBridgeBarrierHeight": 1,
    "villagePathBridgeSidewalkBlock": "minecraft:planks",
    "villagePathBridgeDrop": 3,
    "villagePathBridgeFrameBlock": "minecraft:stonebrick",
    "villagePathBridgeFrameTopBlock": "minecraft:stone_slab",
    "villagePathBridgeFrameHeight": 4,
    "villagePathBridgeFrameRun": 24,
    "villagePathBridgeFrameLeast": 24,
    "villagePathVergeBlock": "",
    "villagePathVergeWaterBlock": "minecraft:planks",
    "villagePathTunnelBlock": "minecraft:stonebrick",
    "villagePathTunnelDepth": 10,
    "villagePathTunnelLightBlock": "minecraft:sea_lantern",
    "villagePathTunnelLightRun": 8,
    "villageSewerBlock": "minecraft:stonebrick",
    "villageSewerDepth": 8,
    "villageSewerHeight": 3,
    "villageSewerWidth": 5,
    "villageSewerWaterBlock": "minecraft:water",
    "villageSewerWalkBlock": "minecraft:stonebrick:3",
    "villageSewerLightBlock": "minecraft:glowstone",
    "villageSewerLightRun": 8,
    "villageSewerLadderBlock": "minecraft:ladder",
    "villageSewerCoverBlock": "minecraft:iron_trapdoor",
    "villageSewerMossBlock": "minecraft:mossy_cobblestone",
    "villageSewerMossChance": 30,
    "villageSewerVineBlock": "minecraft:vine",
    "villageSewerVineChance": 20,
    "villageSewerWellEntrance": true,
    "villagePathCenterBlock": "minecraft:quartz_block",
    "villagePathCenterDash": 2,
    "villagePathLineBlock": "minecraft:stone_slab",
    "villagePathSidewalkBlock": "minecraft:stonebrick",
    "villagePathSidewalkWidth": 2,
    "villagePathExtraWidth": 1,
    "villagePathMinimumWidth": 0,
    "villagePathAlleyBlock": "minecraft:gravel",
    "villagePathAlleyChance": 25,
    "villagePathFlatRun": 6,
    "villagePathIntersects": ["mypack:crosswalk"],
    "villagePathPiers": ["railed", "pilings", "boardwalk"],
    "villagePathDeadEnds": ["barrier", "sidewalk"],
    "villagePathLampBlock": "minecraft:iron_bars",
    "villagePathLampHeight": 3,
    "villagePathLampTopBlock": "minecraft:skull:1{SkullType:3}",
    "villagePathLampSideBlock": "",
    "villagePathLampStructure": "",
    "villageWellStructure": ["mypack:plaza_spire=3", "mypack:fountain=1", "empty=1"],
    "villagePathPierCargo": ["minecraft:chest=3", "mypack:crate=2,3", "empty=4"],
    "villagePathPierLoot": "resourcedatapackloader:chests/pier_cargo"
  }
}
```

Tudo o que vem a seguir só tem efeito enquanto `terrainAdaptation` estiver a `true`. Todas as definições são vazias ou zero por predefinição, o que deixa as estradas do vanilla exatamente como eram.

**Misturar blocos.** Algumas definições de bloco aceitam uma mistura em vez de um único bloco: blocos separados por vírgulas, cada um seguido de um espaço e de um peso, como em `"minecraft:stonebrick 3, minecraft:cobblestone 1"`. Um bloco sem peso conta uma vez. Cada bloco assente sorteia a mistura a partir da semente do mundo e do seu local, de modo que o mesmo mundo constrói sempre o mesmo padrão. As definições que aceitam uma mistura são `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` e `villageSewerMossBlock`. Todas as outras definições de bloco usam o primeiro bloco de uma mistura do princípio ao fim.

| Definição                    | Tipo                     | Predefinição        | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ---------------------------- | ------------------------ | ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villagePathBlock`           | bloco                    | vazio               | A superfície da estrada. Vazio mantém o bloco que o bioma usaria: arenito sobre areia, argila endurecida nas terras baldias, caminho de relva sobre terra                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villagePathVergeBlock`      | bloco                    | vazio               | O bloco com que se preenche o terreno ao lado de uma estrada e sob um lote onde a aldeia tem de criar chão. Vazio segue o terreno, assentando o enchimento do próprio bioma com relva por cima onde seria terra                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathVergeWaterBlock` | bloco                    | `minecraft:planks`  | Em que se transforma esse enchimento onde fica sobre a água, para que uma berma levada até um lago não seja uma coluna de terra. Reveste também um degrau de pedra deixado sobre a água                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathCenterBlock`     | bloco                    | vazio               | Uma linha central ao meio da estrada. Vazio não desenha nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathCenterDash`      | número                   | `0`                 | Tracejado dessa linha: N blocos de linha, depois um de estrada. Ancorado às coordenadas do mundo, de modo que os traços de uma peça de estrada continuam na seguinte. `0` mantém-na contínua                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathLineBlock`       | bloco                    | vazio               | Linhas de bordo entre a estrada e o passeio. Vazio não desenha nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathSidewalkBlock`   | bloco                    | vazio               | Passeios, assentes ao mesmo nível da estrada, para lá das linhas de bordo. Vazio não assenta nenhum                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathSidewalkWidth`   | número                   | `2`                 | A largura de cada passeio, depois de definido `villagePathSidewalkBlock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathExtraWidth`      | número                   | `0`                 | Blocos extra de estrada de cada lado, além dos 3 do vanilla. Alarga as próprias peças de estrada, de modo que as casas ficam mais afastadas de uma rua larga                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathMinimumWidth`    | número                   | `0`                 | A estrada mais estreita que vale a pena assentar. Um troço que não comporta o seu acabamento completo cai para uma viela nua de 3 de largura; abaixo desta largura, não é assente de todo e a aldeia dispõe-se à sua volta. `0` nunca recusa                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathAlleyBlock`      | bloco                    | vazio               | A superfície de uma viela, uma estrada estreita demais para levar linhas e passeios. Uma viela corre entre os passeios das ruas que encontra e não leva nenhum próprio, e não se pinta nenhuma passadeira onde encontra uma rua. Vazio assenta as vielas com o bloco da estrada                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathAlleyChance`     | número                   | `0`                 | A probabilidade, em percentagem, de uma estrada ser assente como viela em vez de se alargar até uma rua completa. `0` assenta uma viela apenas onde uma rua completa não cabe, o que na prática é só o primeiro bairro, apertado. Aumentá-la altera quais as estradas assentes e, portanto, remodela todo o grafo de ruas; medido em 50, custou mais sete entroncamentos divididos, por isso aumenta-a e confere o resultado                                                                                                                                                                                                                                                         |
| `villagePathFlatRun`         | número                   | `6`                 | Quantos blocos uma estrada mantém a mesma altura antes de dar um degrau. Ancorado às coordenadas do mundo para que as peças vizinhas concordem. `0` dá um degrau a cada bloco, como as rampas do vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathIntersects`      | lista                    | nenhum              | Desenhos pintados nos entroncamentos, designados pela chave de registo a partir de `<namespace>/pathintersects/` de um pacote. Uma entrada pinta todos os entroncamentos da mesma maneira; havendo várias, escolhe-se uma por entroncamento, por peso                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathDeadEnds`        | lista                    | nenhum              | Como se fecha uma estrada sem saída, quando não desenvolveu um impasse circular, listado abaixo. Uma entrada fecha todas as pontas sem saída da mesma maneira; havendo várias, sorteia-se uma por ponta a partir da semente do mundo. Vazio deixa as pontas sem saída abertas                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villagePathLampBlock`       | bloco ou bloco com dados | `minecraft:fence`   | O bloco de que se constrói um candeeiro ao longo de uma estrada, empilhado sobre o lancil. Vazio não ergue candeeiros                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathLampHeight`      | número                   | `3`                 | Quantos blocos de altura tem o poste antes da cabeça                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathLampTopBlock`    | bloco ou bloco com dados | `minecraft:wool:15` | A cabeça no topo do poste. Vazio deixa-a nua                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathLampSideBlock`   | bloco ou bloco com dados | `minecraft:torch`   | A luz pendurada de cada lado da cabeça, virada para fora. Vazio não pendura nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLampStructure`   | texto                    | vazio               | Um ficheiro de estrutura colocado como candeeiro completo, em vez de empilhar os três blocos do candeeiro, designado como `mypack:street_lamp` e lido da pasta `structures` desse pacote. É centrado no local do candeeiro com a sua camada mais baixa sobre o lancil, e os blocos que assenta ficam retidos para que mais nada os sobrescreva. Vazio empilha os blocos                                                                                                                                                                                                                                                                                                              |
| `villageWellStructure`       | lista                    | nenhum              | Ficheiros de estrutura colocados como peça central da praça no lugar do poço, como entradas ponderadas `name=weight` do tipo `mypack:plaza_spire=3`, lidos da pasta `structures` desse pacote e sorteados uma vez por poço a partir da sua posição, de modo que o mesmo poço recebe sempre a mesma. Uma entrada `empty=weight` mantém o poço nessa fatia. A escolhida é centrada na área de seis por seis do poço, com a sua camada mais baixa no piso da praça, esse piso é pavimentado por baixo dela, e os blocos que assenta ficam retidos para que o acabamento da praça os deixe em paz. Uma estrutura mais larga estende-se pelo anel da praça. Sem entradas, constrói o poço |

Uma estrada é revestida de dentro para fora: linha central, depois estrada, depois linhas de bordo, depois passeios. As larguras que não cabem recuam em vez de transbordar, por isso um troço estreito perde discretamente o passeio antes de perder a estrada.

`villagePathBlock` e os seus irmãos prevalecem sobre `villageBlocks`. Um bloco de estrada indicado é usado tal como está, enquanto o mapa apenas toca no que a estrada teria escolhido por si própria. Deixa-os vazios e o mapa decide, que é como um pacote mantém a superfície fiel ao bioma e ainda assim a recolore.

**Os blocos de candeeiro levam dados.** Os três blocos do candeeiro aceitam um nome simples, um nome com metadados ou um nome com dados de entidade de bloco entre chavetas, `minecraft:skull:1{SkullType:3}`. As chavetas são lidas como NBT e aplicadas à entidade de bloco depois de o bloco ser colocado, que é como um candeeiro de outro mod mantém as definições de que precisa. O NBT inválido é comunicado e ignorado, em vez de impedir a construção do candeeiro.

**Becos sem saída.** Uma estrada que termina sem desenvolver um impasse circular é fechada por `villagePathDeadEnds`, sorteando-se um estilo por ponta a partir da semente do mundo. Um estilo cujo bloco não esteja definido sai do sorteio, pelo que `barrier` não fecha nada até que `villagePathBridgeBarrierBlock` indique um bloco, e a ponta de uma viela nunca recebe `sidewalk`.

| Valor      | O que faz                                                                                             |
| ---------- | ----------------------------------------------------------------------------------------------------- |
| `sidewalk` | Pavimenta a fila da ponta com o bloco do passeio                                                      |
| `barrier`  | Ergue o bloco de barreira ao longo da fila da ponta, com a altura de `villagePathBridgeBarrierHeight` |

**Desenhos de entroncamento.** `villagePathIntersects` indica ficheiros que um pacote inclui, cada um um pequeno desenho do que pintar onde duas estradas se encontram, traçado como filas de caracteres únicos, um carater por bloco.

`<namespace>/pathintersects/*.json`

O caminho do ficheiro é a chave de registo do desenho, que `villagePathIntersects` depois indica.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:wool@4" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Chave    | Valor                              | Predefinição       | O que faz                                                                                                                                                                                                                                                                           |
| -------- | ---------------------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | texto                              | o nome do ficheiro | O nome usado no registo                                                                                                                                                                                                                                                             |
| `weight` | número inteiro, 1 ou mais          | `1`                | Fatia dos entroncamentos que este desenho ganha quando são listados vários                                                                                                                                                                                                          |
| `legend` | objeto de um carater para um bloco | nenhum             | Os caracteres que as filas podem usar além dos papéis abaixo. Um carater que já é um papel é recusado com uma linha no registo                                                                                                                                                      |
| `mouth`  | lista de textos                    | nenhum             | Filas pintadas em cada acesso, fora da estrada que cruza. A primeira fila é a mais próxima do entroncamento e as restantes seguem para fora. Os caracteres correm no sentido da largura da estrada e repetem-se onde uma fila é mais curta do que a largura da estrada              |
| `corner` | lista de textos                    | nenhum             | Filas pintadas dentro do próprio entroncamento. A primeira fila é a mais próxima do bordo da estrada que cruza e, dentro de uma fila, o primeiro carater é o mais próximo do bordo da própria estrada, avançando para dentro. Uma célula que o desenho não alcança é deixada em paz |

Cinco caracteres são papéis e não blocos, por isso acompanham o que quer que a estrada já tenha como acabamento: `r` é a superfície da estrada, `l` a linha de bordo, `s` o passeio, `.` deixa o bloco exatamente como estava, e `c` é reservado e pinta a superfície da estrada. Um papel cujo bloco o pacote nunca definiu recua para a superfície da estrada, e qualquer outro carater é procurado na `legend`, recuando também para a superfície da estrada.

O desenho que um entroncamento recebe é calculado a partir da semente do mundo e da posição do próprio entroncamento, de modo que o mesmo mundo pinta sempre os mesmos entroncamentos. Um desenho só é pintado onde três ou mais ruas se encontram, num entroncamento ou na praça de um poço; duas ruas que se encontram resultam num cotovelo simples.

#### Pontes e cais de aldeias

*aldeias*

| Definição                        | Tipo   | Predefinição                               | O que faz                                                                                                                                                                                                                                                                                               |
| -------------------------------- | ------ | ------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | bloco  | vazio                                      | A própria superfície onde o terreno é rocha nua, e os pilares e pernas sob uma estrada sobre a água. Vazio mantém a gravilha do vanilla, arenito nas aldeias de deserto                                                                                                                                 |
| `villagePathBridgeBlock`         | bloco  | vazio                                      | Com o que uma estrada atravessa a água. Vazio mantém as tábuas do vanilla                                                                                                                                                                                                                               |
| `villagePathBridgeBarrierBlock`  | bloco  | vazio                                      | Barreiras empilhadas ao longo dos dois bordos do tabuleiro de uma ponte. Vazio não constrói nenhuma                                                                                                                                                                                                     |
| `villagePathBridgeBarrierHeight` | número | `1`                                        | Quantos blocos de altura têm essas barreiras                                                                                                                                                                                                                                                            |
| `villagePathBridgeSidewalkBlock` | bloco  | vazio                                      | Reveste o passeio onde uma estrada cruza a água. Vazio leva o bloco normal do passeio para o outro lado                                                                                                                                                                                                 |
| `villagePathBridgeDrop`          | número | `0`                                        | A que distância do chão tem de ficar o nível de uma estrada para que o vão sob ela seja coberto por uma ponte em vez de aterrado. `0` mantém as estradas no chão: só fazem ponte sobre a água e mais nada. `3` é a regra que um viaduto ferroviário segue. Isto altera o nível, não apenas o acabamento |
| `villagePathBridgeFrameBlock`    | bloco  | vazio                                      | Um pórtico sobre uma ponte longa: um poste de cada lado do tabuleiro e uma viga por cima. Cada pórtico leva um pilar até ao chão sob o tabuleiro, e não se ergue nenhum candeeiro na fila em que ele está. Vazio não constrói nenhum                                                                    |
| `villagePathBridgeFrameTopBlock` | bloco  | vazio                                      | A viga no topo desse pórtico. Vazio usa `villagePathBridgeFrameBlock`                                                                                                                                                                                                                                   |
| `villagePathBridgeFrameHeight`   | número | `4`                                        | Quantos blocos de altura livre o pórtico deixa sobre o tabuleiro, ficando a viga um bloco acima disso                                                                                                                                                                                                   |
| `villagePathBridgeFrameRun`      | número | `24`                                       | A quantas filas de distância ficam os pórticos quando uma ponte é longa o suficiente para vários                                                                                                                                                                                                        |
| `villagePathBridgeFrameLeast`    | número | `24`                                       | O menor troço em ponte que recebe um pórtico de todo. Uma ponte mais curta fica lisa                                                                                                                                                                                                                    |
| `villagePathPiers`               | lista  | nenhum                                     | Estilos de cais para uma estrada que termina sem saída sobre a água, listados abaixo. O troço final em ponte passa a ser um cais; havendo várias entradas, sorteia-se um estilo por cais. Vazio deixa essa ponte como uma ponte comum                                                                   |
| `villagePathPierCargo`           | lista  | nenhum                                     | Carga colocada ao longo do lado interior das grades de um cais, como entradas ponderadas listadas abaixo. Uma fila sim, outra não, de cada cais sorteia a lista em cada lado, pelo que os pesos decidem o quão cheio um cais parece. Vazio deixa os cais vazios                                         |
| `villagePathPierLoot`            | texto  | `resourcedatapackloader:chests/pier_cargo` | A tabela de saque com que é preenchida a carga que tem inventário, sorteada na primeira vez que é aberta. Vazio deixa essa carga vazia                                                                                                                                                                  |

**Um tabuleiro nivelado.** Todas as pontes ficam a uma única altura de ponta a ponta, sejam quais forem as alturas das duas margens; a estrada de cada lado sobe em rampa para a encontrar.

**Uma queda seca.** Uma estrada aterra uma depressão e faz ponte apenas sobre a água, a menos que `villagePathBridgeDrop` indique uma altura: uma fila cujo nível fica a mais desse número de blocos acima do chão é então coberta por um tabuleiro sobre pernas, à maneira de um viaduto ferroviário que atravessa um barranco. Isto altera o nível em vez do acabamento, pelo que uma aldeia gerada com isto não é igual a uma gerada sem.

**Pórticos.** Um troço em ponte de `villagePathBridgeFrameLeast` filas ou mais leva pórticos sobre o tabuleiro assim que `villagePathBridgeFrameBlock` indica um bloco: um poste de cada lado e uma viga por cima, com `villagePathBridgeFrameHeight` blocos de altura livre por baixo. Numa ponte longa ficam vários, a `villagePathBridgeFrameRun` filas de distância e distribuídos simetricamente em torno do meio do troço, de modo que a mesma ponte leva sempre os mesmos pórticos. Uma fila em que outra estrada cruza a ponte fica aberta, e um cais não leva pórtico algum — um molhe não é uma ponte.

**Cais.** Uma estrada que avança sobre a água e termina no nada passa a ser um cais em vez de uma ponte para lugar nenhum, assim que `villagePathPiers` indica pelo menos um estilo. Havendo várias entradas, sorteia-se um estilo por cais, a partir da semente do mundo e da ponta do cais, de modo que o mesmo mundo constrói sempre o mesmo cais. Todos os cais assentam em estacas do bloco de suporte, cravadas até ao leito por baixo nos dois bordos do tabuleiro de quatro em quatro filas, seja qual for o estilo. O tabuleiro é o bloco de ponte, as grades e os postes são o bloco de barreira, e as estacas são o bloco de suporte.

| Valor       | O que faz                                                                                                           |
| ----------- | ------------------------------------------------------------------------------------------------------------------- |
| `railed`    | Mantém o tabuleiro inteiro, liso, sem linhas nem faixa de passeio, e fecha a ponta distante com o bloco de barreira |
| `pilings`   | Abre as barreiras laterais em postes de quatro em quatro filas, sobre esses mesmos suportes                         |
| `boardwalk` | Estreita o tabuleiro até à largura do núcleo da estrada                                                             |

**Carga do cais.** `villagePathPierCargo` coloca carga num cais. Uma fila sim, outra não, sorteia a lista uma vez em cada lado, uma coluna para dentro das grades, o que deixa o meio do tabuleiro livre para andar, nunca enche a fila da ponta com grade, e impede que duas cargas fiquem lado a lado, já que dois baús encostados formariam um único baú duplo. Uma pilha só é assente onde todos os seus blocos cabem, e indicar o mesmo bloco duas vezes a alturas diferentes é como um cais ganha pilhas de tamanhos variados.

| Valor                       | O que faz                                                            |
| --------------------------- | -------------------------------------------------------------------- |
| `<block>=<weight>`          | Um bloco e a sua fatia dos locais, colocado com um de altura         |
| `<block>=<weight>,<height>` | O mesmo, empilhado com essa quantidade de blocos de altura, de 1 a 8 |
| `empty=<weight>`            | A fatia do tabuleiro deixada livre                                   |

Um bloco que leva um inventário de saque, um baú entre eles, é preenchido a partir de `villagePathPierLoot`, sorteado na primeira vez que um jogador o abre, como um baú do vanilla. A tabela integrada é sucata marinha fácil de reunir. Um pacote substitui-a incluindo o seu próprio `loot_tables/chests/pier_cargo.json` sob o namespace `resourcedatapackloader`, ou indicando uma tabela própria.

#### Túneis de aldeias

*aldeias*

| Definição                     | Tipo   | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                        |
| ----------------------------- | ------ | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | bloco  | vazio        | Reveste uma estrada onde ela atravessa uma colina em vez de a abrir a céu aberto: as paredes de cada lado da galeria e o teto sobre ela. Vazio não escava túneis, e a estrada corta a colina como antes                                                                                                                                                                          |
| `villagePathTunnelDepth`      | número | `10`         | Quanto terreno tem de ficar sobre a superfície da estrada para que um troço seja escavado em vez de cortado. Uma elevação enterrada a essa profundidade durante doze filas ou mais é mantida nivelada e escavada, com as suas aproximações mais rasas cortadas a céu aberto; uma lomba mais curta é cortada como antes. Só conta quando `villagePathTunnelBlock` indica um bloco |
| `villagePathTunnelLightBlock` | bloco  | vazio        | Uma luz embutida no teto do túnel ao longo da sua linha central. Vazio não ilumina                                                                                                                                                                                                                                                                                               |
| `villagePathTunnelLightRun`   | número | `8`          | A quantos blocos de distância ficam essas luzes. Ancorado às coordenadas do mundo, de modo que as luzes de uma peça de estrada continuam na seguinte; um túnel demasiado curto para alcançar um desses pontos é iluminado uma vez, ao meio                                                                                                                                       |

**Túneis.** Sem um bloco de túnel, uma estrada que encontra uma colina sobe por ela, no máximo um bloco por fila, e não corta mais fundo do que dois blocos numa elevação curta. Assim que `villagePathTunnelBlock` indica um bloco, uma elevação que fica `villagePathTunnelDepth` ou mais sobre a estrada durante pelo menos doze filas é escavada: a estrada mantém o nível do lado mais alto durante toda a elevação, cada fila com tanto terreno por cima ganha uma galeria de quatro blocos de altura com o bloco de revestimento nas paredes e no teto, e as filas mais rasas antes das bocas são cortadas a céu aberto como aproximação. Uma estrada que encontra a face de uma montanha, e não uma colina que se vê por cima, também não é escalada: mantém o nível a que chega e procura o outro lado, até 98 filas para lá de onde a peça teria terminado. Se o encontra nesse alcance, com o terreno entre os dois livre de outras peças, a peça é alongada para sair na boca oposta, de modo que um túnel atravessa sempre. Se não o encontra, a estrada para ao pé da montanha e nunca entra nela. A rua inteira atravessa, vias, linhas e passeios incluídos, iluminada a partir do teto por `villagePathTunnelLightBlock` a cada `villagePathTunnelLightRun` blocos, enquanto os candeeiros e a decoração da berma terminam nas bocas. Um entroncamento nunca é escavado, por isso uma rua transversal encontra sempre a estrada a céu aberto. Nenhum lote é assente ao longo de um troço que a estrada vai escavar e nenhuma rua se ramifica dele, por isso uma casa nunca fica de frente para um túnel e nenhum entroncamento é aberto num; um bairro que não encontra espaço para os seus lotes noutro sítio assenta ali menos ruas.

#### Esgotos de aldeias

*aldeias*

| Definição                  | Tipo          | Predefinição      | O que faz                                                                                                                                                                                                                                                                                                                                                                       |
| -------------------------- | ------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | nome de bloco | nenhum            | O bloco com que um esgoto é revestido sob as ruas e vielas de uma aldeia: o piso, as duas paredes e o teto. Vazio não escava esgotos                                                                                                                                                                                                                                            |
| `villageSewerDepth`        | número        | `8`               | A que profundidade sob a superfície da própria rua fica o piso do esgoto. O esgoto acompanha a rua sob a qual corre, por isso uma rua que sobe leva um esgoto que sobe                                                                                                                                                                                                          |
| `villageSewerHeight`       | número        | `3`               | Quantos blocos de altura livre ficam sobre o passadiço                                                                                                                                                                                                                                                                                                                          |
| `villageSewerWidth`        | número        | `5`               | A largura do esgoto, contada na transversal, incluindo as duas paredes. Um número par é arredondado para cima para que o canal fique com o meio                                                                                                                                                                                                                                 |
| `villageSewerWaterBlock`   | nome de bloco | `minecraft:water` | O que enche o canal ao meio. Vazio deixa o canal seco                                                                                                                                                                                                                                                                                                                           |
| `villageSewerWalkBlock`    | nome de bloco | nenhum            | Com que se reveste a superfície dos passadiços de cada lado do canal. Vazio anda sobre o bloco de revestimento                                                                                                                                                                                                                                                                  |
| `villageSewerLightBlock`   | nome de bloco | nenhum            | O bloco embutido no teto sobre o canal como luz. Vazio não ilumina                                                                                                                                                                                                                                                                                                              |
| `villageSewerLightRun`     | número        | `8`               | A quantos blocos de distância ficam essas luzes. Ancorado às coordenadas do mundo, de modo que as luzes de uma peça de estrada continuam na seguinte                                                                                                                                                                                                                            |
| `villageSewerLadderBlock`  | nome de bloco | nenhum            | O bloco por onde se sobe um poço de acesso, colocado ao longo do poço, da rua até ao passadiço do esgoto. Vazio deixa o poço aberto                                                                                                                                                                                                                                             |
| `villageSewerCoverBlock`   | nome de bloco | nenhum            | O bloco que cobre uma boca de esgoto, colocado rente ao chão numa rua este-oeste onde quer que uma rua ou viela a encontre, e na praça onde essa rua cruza o circuito do esgoto. Um alçapão de madeira é a escolha habitual: um de ferro recebe sinal de redstone e nenhum jogador o consegue abrir à mão, o que fecha o esgoto para eles. Vazio deixa a boca do poço aberta    |
| `villageSewerMossBlock`    | nome de bloco | nenhum            | Um segundo bloco misturado no revestimento aqui e ali, por exemplo pedra musgosa entre pedra normal. Vazio reveste o esgoto com um único bloco de ponta a ponta                                                                                                                                                                                                                 |
| `villageSewerMossChance`   | 0 a 100       | `25`              | Que percentagem dos blocos de revestimento sai como esse segundo bloco. Sorteado por posição de bloco a partir da semente do mundo, de modo que o mesmo esgoto sai sempre igual                                                                                                                                                                                                 |
| `villageSewerVineBlock`    | nome de bloco | nenhum            | Um bloco pendurado no lado de dentro das paredes do esgoto aqui e ali, por exemplo trepadeiras. Agarra-se à parede em que estiver encostado. Vazio não pendura nada                                                                                                                                                                                                             |
| `villageSewerVineChance`   | 0 a 100       | `20`              | Que percentagem das células junto a uma parede o leva. Sorteado por posição de bloco a partir da semente do mundo, de modo que o mesmo esgoto pendura sempre igual                                                                                                                                                                                                              |
| `villageSewerWellEntrance` | booleano      | `true`            | `true`: um anel de esgoto sob o anel da praça à volta do poço, com o esgoto de cada rua a passar por ele, e uma boca de esgoto na praça a descer até ao anel em cada lado onde uma rua este-oeste o cruza, de modo que os esgotos formam um sistema ligado com uma entrada no centro da cidade. `false`: o esgoto de cada rua acaba no poço e a praça não tem maneira de descer |

**Esgotos.** Indicar `villageSewerBlock` escava um esgoto sob cada rua e viela, `villageSewerDepth` blocos abaixo da superfície da própria rua. Não é uma rede à parte: acompanha as estradas, pelo que para onde as ruas vão o esgoto vai, vira onde elas viram, sobe onde elas sobem, e dois esgotos encontram-se sob um cruzamento porque as ruas acima deles se encontram; onde uma rua ou viela termina contra outra estrada, o seu esgoto segue por baixo dessa estrada para se juntar ao da outra. Um bolbo de impasse circular e uma fila levada sobre uma ponte não levam esgoto. A secção é um piso revestido, um canal ao meio cheio com `villageSewerWaterBlock`, um passadiço de cada lado com a superfície de `villageSewerWalkBlock`, `villageSewerHeight` blocos de altura livre e um teto revestido, com `villageSewerWidth` de largura na transversal, incluindo as duas paredes. `villageSewerLightBlock` embute uma luz no teto sobre o canal a cada `villageSewerLightRun` blocos. Um esgoto nunca sobe o suficiente para perturbar a rua que tem por cima, e um troço sem espaço entre a estrada e o piso do mundo é saltado em vez de espremido.

#### Linhas ferroviárias de aldeias

*aldeias*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailSpacing": 48,
    "villageRailDirection": "ew",
    "villageRailWidth": 3,
    "villageRailBlock": "minecraft:rail",
    "villageRailTrackSeat": "auto",
    "villageRailBedBlock": "minecraft:gravel",
    "villageRailTieBlock": "minecraft:planks:1",
    "villageRailTieRun": 2,
    "villageRailTracks": 2,
    "villageRailTrackGap": 2,
    "villageRailShoulderBlock": "minecraft:gravel",
    "villageRailShoulderWidth": 1,
    "villageRailPowerBlock": "minecraft:golden_rail",
    "villageRailPowerBase": "minecraft:redstone_block",
    "villageRailTunnelLightBlock": "minecraft:glowstone",
    "villageRailTunnelLightRun": 8,
    "villageRailPowerRun": 16,
    "villageRailSupportBlock": "minecraft:log",
    "villageRailDeckBlock": "minecraft:planks",
    "villageRailBarrierBlock": "minecraft:oak_fence",
    "villageRailBridgeFrameBlock": "minecraft:stonebrick",
    "villageRailBridgeFrameTopBlock": "minecraft:stone_slab",
    "villageRailBridgeFrameHeight": 4,
    "villageRailBridgeFrameRun": 24,
    "villageRailBridgeFrameLeast": 24,
    "villageRailTunnelBlock": "minecraft:stonebrick",
    "villageRailTunnelDepth": 6,
    "villageRailClimb": 8,
    "villageRailTail": 48,
    "villageSubwayLines": 0,
    "villageSubwayDepth": 24,
    "villageSubwaySpacing": 64,
    "villageSubwayDirection": "any",
    "villageSubwayWidth": 5,
    "villageSubwayBlock": "",
    "villageSubwayTrackSeat": "auto",
    "villageSubwayBedBlock": "minecraft:gravel",
    "villageSubwayTieBlock": "minecraft:planks:1",
    "villageSubwayTieRun": 2,
    "villageSubwayTracks": 2,
    "villageSubwayTrackGap": 2,
    "villageSubwayShoulderBlock": "",
    "villageSubwayShoulderWidth": 1,
    "villageSubwayPowerBlock": "",
    "villageSubwayPowerBase": "minecraft:redstone_block",
    "villageSubwayPowerRun": 16,
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "villageSubwayTunnelLightBlock": "minecraft:glowstone",
    "villageSubwayTunnelLightRun": 8,
    "villageSubwayClimb": 8,
    "villageSubwayTail": 48,
    "villageSubwayStationLength": 16,
    "villageSubwayStationRun": 0,
    "villageSubwayPlatformWidth": 3,
    "villageSubwayPlatformBlock": "minecraft:stonebrick:1",
    "villageSubwayStation": "mypack:subway_station",
    "villageSubwayStationFoot": 4,
    "villageSubwayStationRepeat": 12,
    "villageSubwayRailingBlock": "minecraft:iron_bars",
    "villageSubwayBenchBlock": "minecraft:oak_stairs",
    "villageSubwayBenchEndBlock": "minecraft:log",
    "villageSubwayBenchLength": 5,
    "villageSubwaySurfaces": 25
  }
}
```

Uma linha ferroviária é um troço reto de via que atravessa a aldeia inteira num eixo e segue para lá da última peça em cada ponta. É assente antes da primeira rua, de modo que a cidade cresce à sua volta: nenhuma casa fica sobre a linha, uma rua só a pode cruzar em linha reta, e nada se ramifica dela. Tal como as estradas, precisa de `terrainAdaptation`. `villageRailLines` é `0` por predefinição, o que não assenta nenhuma e deixa uma aldeia exatamente como era.

| Definição                        | Tipo                 | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                            |
| -------------------------------- | -------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `villageRailLines`               | número               | `0`          | Quantas linhas passam por cada aldeia. `0` não assenta nenhuma                                                                                                                                                                                                                                                                                                                       |
| `villageRailSpacing`             | número               | `48`         | O mínimo de blocos de terreno livre entre o leito de uma linha e o da seguinte da mesma aldeia. `1` assenta-as a um bloco de distância, que é como um pacote constrói um pátio de linhas paralelas                                                                                                                                                                                   |
| `villageRailDirection`           | texto                | `any`        | Em que sentido correm as linhas: `ew` de este a oeste, `ns` de norte a sul, `any` sorteia por aldeia. `e`, `w`, `n` e `s` são lidos do mesmo modo                                                                                                                                                                                                                                    |
| `villageRailWidth`               | número               | `3`          | O mínimo que o leito tem. `3` leva uma via ao meio e `5` leva duas; um leito para o qual se peçam mais vias do que isso comporta alarga-se para as abrigar                                                                                                                                                                                                                           |
| `villageRailTracks`              | número               | `0`          | Quantas vias leva o mesmo leito, lado a lado e a `villageRailTrackGap` de distância. **O leito alarga-se para as abrigar todas**, por isso três vias partilham um leito em vez de se tornarem três linhas. `0` assenta uma via num leito com menos de cinco de largura e duas num mais largo                                                                                         |
| `villageRailTrackGap`            | número               | `2`          | A quantos blocos de distância ficam as vias de um leito, de centro a centro. `2`, o mínimo permitido, deixa um bloco de leito entre elas, o que impede que se curvem uma para a outra como fazem carris encostados                                                                                                                                                                   |
| `villageRailBlock`               | bloco                | vazio        | A via. Vazio assenta carris do vanilla, sobre os quais circulam as vagonetas; qualquer outro bloco é assente tal como está                                                                                                                                                                                                                                                           |
| `villageRailTrackSeat`           | `auto`, `on` ou `in` | `auto`       | Onde assenta a via. `auto` assenta um bloco de carril sobre o leito e embute qualquer outro bloco rente à superfície do leito; `on` assenta-o sempre sobre o leito; `in` embute-o sempre no leito. Uma via embutida no leito é como um pacote dá a uma via o aspeto de blocos de ferro ou lajes em vez de carris de vagoneta, e uma passagem de nível corre então rente ao pavimento |
| `villageRailBedBlock`            | bloco                | vazio        | O leito sob a via. Vazio assenta gravilha                                                                                                                                                                                                                                                                                                                                            |
| `villageRailTieBlock`            | bloco                | vazio        | A travessa assente atravessada no leito a cada `villageRailTieRun` filas. Vazio assenta tábuas                                                                                                                                                                                                                                                                                       |
| `villageRailTieRun`              | número               | `2`          | A quantas filas de distância ficam as travessas                                                                                                                                                                                                                                                                                                                                      |
| `villageRailShoulderBlock`       | bloco                | vazio        | Reveste as colunas mais exteriores do leito, um caminho de manutenção ao lado da via e a resposta da ferrovia ao passeio de uma estrada. Vazio não assenta nenhum                                                                                                                                                                                                                    |
| `villageRailShoulderWidth`       | número               | `1`          | Quantas colunas de largura tem essa faixa lateral de cada lado, acrescentadas por fora de `villageRailWidth`                                                                                                                                                                                                                                                                         |
| `villageRailPowerBlock`          | bloco                | vazio        | A via elétrica embutida na linha a cada `villageRailPowerRun` filas. Vazio usa um carril elétrico do vanilla; um bloco que não seja um carril é simplesmente assente aí                                                                                                                                                                                                              |
| `villageRailPowerBase`           | bloco                | vazio        | O que fica sob uma via elétrica para a alimentar. Vazio usa um bloco de redstone                                                                                                                                                                                                                                                                                                     |
| `villageRailPowerRun`            | número               | `0`          | A cada tantas filas, um carril elétrico sobre um bloco de redstone é embutido numa via de carris do vanilla, para que a vagoneta continue a rolar. `0` não eletrifica nenhuma, e qualquer via que não seja de carris do vanilla ignora-o                                                                                                                                             |
| `villageRailSupportBlock`        | bloco                | vazio        | Os pilares sob um viaduto. Vazio usa troncos                                                                                                                                                                                                                                                                                                                                         |
| `villageRailDeckBlock`           | bloco                | vazio        | O tabuleiro sobre o qual um viaduto leva o leito. Vazio usa tábuas                                                                                                                                                                                                                                                                                                                   |
| `villageRailBarrierBlock`        | bloco                | vazio        | Barreiras ao longo dos dois bordos do tabuleiro de um viaduto. Vazio não ergue nenhuma                                                                                                                                                                                                                                                                                               |
| `villageRailBridgeFrameBlock`    | bloco                | vazio        | Um pórtico sobre um viaduto longo: um poste de cada lado do tabuleiro e uma viga por cima. Todas as filas que levam um levam também os seus pilares de apoio até ao leito. Vazio não constrói nenhum                                                                                                                                                                                 |
| `villageRailBridgeFrameTopBlock` | bloco                | vazio        | A viga no topo desse pórtico. Vazio usa `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                                                                |
| `villageRailBridgeFrameHeight`   | número               | `4`          | Quantos blocos de altura livre o pórtico deixa sobre o tabuleiro, ficando a viga um bloco acima disso                                                                                                                                                                                                                                                                                |
| `villageRailBridgeFrameRun`      | número               | `24`         | A quantas filas de distância ficam os pórticos quando um viaduto é longo o suficiente para vários                                                                                                                                                                                                                                                                                    |
| `villageRailBridgeFrameLeast`    | número               | `24`         | O menor viaduto que recebe um pórtico de todo. Um viaduto mais curto fica liso                                                                                                                                                                                                                                                                                                       |
| `villageRailTunnelBlock`         | bloco                | vazio        | Reveste as paredes e o teto onde a linha atravessa uma colina. Vazio não escava túneis e corta todas as colinas a céu aberto                                                                                                                                                                                                                                                         |
| `villageRailTunnelDepth`         | número               | `6`          | Quanto terreno tem de ficar sobre o leito para que um troço seja escavado em vez de cortado. Precisa de `villageRailTunnelBlock`                                                                                                                                                                                                                                                     |
| `villageRailTunnelLightBlock`    | bloco                | vazio        | Uma luz embutida no teto de um túnel ferroviário ao longo da sua linha central. Vazio não ilumina                                                                                                                                                                                                                                                                                    |
| `villageRailTunnelLightRun`      | número               | `8`          | A quantos blocos de distância ficam essas luzes do túnel, ancoradas às coordenadas do mundo para que as peças concordem                                                                                                                                                                                                                                                              |
| `villageRailClimb`               | número               | `8`          | Quantas filas a linha corre nivelada por cada bloco que sobe ou desce. `1` inclina-a tão a pique como uma estrada                                                                                                                                                                                                                                                                    |
| `villageRailTail`                | número               | `48`         | Até onde a linha segue para lá da última peça da aldeia em cada ponta                                                                                                                                                                                                                                                                                                                |

**Por onde passa uma linha.** As linhas correm em paralelo, no eixo que `villageRailDirection` indica, e distribuem-se a partir da praça do poço, uma de cada vez, primeiro de um lado e depois do outro, mantendo cada uma pelo menos `villageRailSpacing` blocos de terreno entre o seu leito e o da linha seguinte. Uma linha nunca passa pela praça nem por um lote: é assente antes da primeira rua, pelo que todas as ruas e casas da aldeia são colocadas à volta dela, e é aparada até à aldeia crescida mais `villageRailTail` em cada ponta depois de a aldeia estar disposta.

**Declive.** Uma ferrovia não sobe como uma estrada. O seu leito acompanha o terreno suavizado ao longo de um troço comprido e muda de nível no máximo um bloco a cada `villageRailClimb` filas. Onde o terreno desce mais de três blocos, a linha corre sobre um viaduto, `villageRailDeckBlock` sobre pilares de `villageRailSupportBlock` de quatro em quatro filas, tanto sobre a água como sobre um barranco. Onde o terreno sobe, a linha é cortada a céu aberto, ou escavada com `villageRailTunnelBlock` assim que o terreno sobre o leito atinge `villageRailTunnelDepth` de profundidade durante doze filas ou mais. Mantêm-se quatro blocos livres sobre o leito ao longo de toda a linha. Um viaduto fica a uma única altura de ponta a ponta, e o leito de cada lado sobe em rampa para encontrar essa altura; onde manter um viaduto nivelado e a taxa de subida discordam, vence o nível e a rampa ao lado pode dar degraus antes do que `villageRailClimb` indica. Um viaduto de `villageRailBridgeFrameLeast` filas ou mais leva pórticos assim que `villageRailBridgeFrameBlock` indica um bloco, a `villageRailBridgeFrameRun` filas de distância e distribuídos simetricamente em torno do meio do viaduto, e todas as filas que levam um levam consigo os seus pilares de apoio até ao leito. Uma fila em que uma estrada cruza a linha fica aberta.

**Cruzamentos.** Uma rua cruza uma linha em linha reta e segue livre para lá dos dois bordos do leito durante sete blocos ou mais. Uma rua que terminaria na linha ou dentro desses sete blocos é levada por ela adiante quando o seu declive o permite e, caso contrário, é interrompida sete blocos antes do leito; uma rua que começaria na linha ou correria ao longo dela é recusada. Num cruzamento, a rua é nivelada pela linha, nunca o contrário, e sobe em rampa até esse nível com a sua própria inclinação transitável de cada lado. O pavimento mantém a superfície e a via corre sobre ela um bloco acima, de modo que uma vagoneta cruza a estrada e um aldeão cruza a via. Uma linha escavada através de uma colina não é cruzada de todo: a rua passa por cima do túnel.

**Degraus de porta.** Com `terrainAdaptation` a `true`, nenhum edifício da aldeia assenta um bloco de escada fora da sua própria caixa: as escadas de entrada que o vanilla coloca diante de uma porta são omitidas, já que a frente da estrada e o avental do lote levam o chão até à porta por si próprios.

**Via.** Com `villageRailBlock` vazio, a via é o carril do vanilla virado ao longo da linha, e `villageRailPowerRun` coloca um carril elétrico sobre um bloco de redstone a cada tantas filas, para que uma vagoneta percorra a linha inteira. Um pacote que queira blocos de ferro, barras ou qualquer outra coisa indica-os em vez disso, e a linha é revestida com esse bloco tal como está.

#### Metros de aldeias

*aldeias*

| Definição                       | Tipo   | Predefinição | O que faz                                                                                                                                                                                                           |
| ------------------------------- | ------ | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | número | `0`          | Quantas linhas ferroviárias subterrâneas escava uma aldeia. 0 não escava nenhuma e não sorteia nada, de modo que a aldeia é disposta exatamente como seria sem elas                                                 |
| `villageSubwayDepth`            | número | `24`         | A que profundidade sob a superfície fica o leito. A linha é nivelada a partir do terreno acima dela, pelo que acompanha o relevo a essa profundidade em vez de correr plana                                         |
| `villageSubwaySpacing`          | número | `64`         | A que distância umas das outras se mantêm as linhas de metro de uma aldeia                                                                                                                                          |
| `villageSubwayDirection`        | texto  | `any`        | Em que sentido correm as linhas de metro: `ew` de este a oeste, `ns` de norte a sul, ou `any` para sortear por aldeia                                                                                               |
| `villageSubwayWidth`            | número | `3`          | A largura do leito, antes das faixas laterais                                                                                                                                                                       |
| `villageSubwayTracks`           | número | `0`          | Quantas vias paralelas leva o leito. 0 toma as que a largura permitir                                                                                                                                               |
| `villageSubwayTrackGap`         | número | `2`          | A que distância ficam as vias paralelas                                                                                                                                                                             |
| `villageSubwayBlock`            | bloco  | vazio        | O bloco da via. Vazio assenta carris do vanilla                                                                                                                                                                     |
| `villageSubwayTrackSeat`        | texto  | `auto`       | Se a via assenta sobre o leito, embutida nele, ou `auto` para deixar o bloco decidir                                                                                                                                |
| `villageSubwayBedBlock`         | bloco  | vazio        | O bloco de que o leito é feito. Vazio usa gravilha                                                                                                                                                                  |
| `villageSubwayTieBlock`         | bloco  | vazio        | O bloco assente atravessado no leito como travessas. Vazio usa tábuas                                                                                                                                               |
| `villageSubwayTieRun`           | número | `2`          | A quantos blocos de distância ficam as travessas                                                                                                                                                                    |
| `villageSubwayShoulderBlock`    | bloco  | vazio        | O bloco de cada lado do leito. Vazio não deixa faixa lateral                                                                                                                                                        |
| `villageSubwayShoulderWidth`    | número | `1`          | A largura dessa faixa lateral                                                                                                                                                                                       |
| `villageSubwayPowerBlock`       | bloco  | vazio        | O bloco da via elétrica. Vazio usa o carril elétrico do vanilla                                                                                                                                                     |
| `villageSubwayPowerBase`        | bloco  | vazio        | O bloco colocado sob uma via elétrica para a acionar. Vazio usa um bloco de redstone                                                                                                                                |
| `villageSubwayPowerRun`         | número | `0`          | A quantos blocos de distância ficam as vias elétricas. 0 não assenta nenhuma                                                                                                                                        |
| `villageSubwayTunnelBlock`      | bloco  | vazio        | O bloco com que a galeria é revestida: as paredes de cada lado e o teto sobre ela. Vazio escava a galeria e as suas estações sem revestimento                                                                       |
| `villageSubwayTunnelLightBlock` | bloco  | vazio        | O bloco embutido no teto do túnel como luz. Vazio não ilumina                                                                                                                                                       |
| `villageSubwayTunnelLightRun`   | número | `8`          | A quantos blocos de distância ficam essas luzes, ancoradas às coordenadas do mundo para que as peças concordem                                                                                                      |
| `villageSubwayClimb`            | número | `8`          | Quantos blocos corre uma linha antes de poder subir ou descer um bloco                                                                                                                                              |
| `villageSubwayTail`             | número | `48`         | Até onde, para lá das peças da própria aldeia, uma linha corre antes de parar                                                                                                                                       |
| `villageSubwaySurfaces`         | número | `25`         | A probabilidade em cem de uma linha de metro subir à superfície numa ponta e seguir dali como uma ferrovia comum, túnel atrás e via aberta adiante. `0` mantém todos os metros enterrados em todo o seu comprimento |

**Sair à superfície.** `villageSubwaySurfaces` é a probabilidade em cem de uma linha, em vez de ficar enterrada de ponta a ponta, subir à superfície numa ponta e seguir dali como uma ferrovia comum — túnel atrás, via aberta adiante. A subida obedece a `villageSubwayClimb`, um bloco por essa quantidade de filas, pelo que uma linha de `villageSubwayDepth` de profundidade gasta profundidade vezes subida em filas só na rampa e precisa de um bom troço para além dela para merecer o nome; uma linha sem espaço para ambos fica simplesmente no subsolo. Numa linha curta que leve uma estação, aumentar `villageSubwayClimb` é o que abre espaço para ambos.

#### Estações de metro

*aldeias*

| Definição                    | Tipo   | Predefinição           | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------------------- | ------ | ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | número | `0`                    | Quantos blocos de comprimento tem a câmara de uma estação, centrada na fila em que a linha passa mais perto do poço. 0 não constrói estação nenhuma                                                                                                                                                                                                                                                                                                                                                                               |
| `villageSubwayStationRun`    | número | `0`                    | A quantos blocos de distância ficam as restantes estações ao longo da linha, para além da que fica no poço. Cada uma desliza um pouco ao longo da linha para achar um terreno que a comporte e é omitida onde nenhum comporta. 0 constrói apenas essa                                                                                                                                                                                                                                                                             |
| `villageSubwayStationRepeat` | número | `12`                   | Quantas camadas de uma construção de estação se repetem, de modo que uma só construção sirva a qualquer profundidade: o poço cresce por cópias inteiras desta faixa e o corredor absorve o que sobra. Tem de ser uma volta inteira das escadas, ou os lanços não se encontram. `0` nunca faz a construção crescer                                                                                                                                                                                                                 |
| `villageSubwayStationFoot`   | número | `4`                    | Quantas camadas na base de uma construção de estação são assentes uma única vez, antes da parte que se repete. O piso e a porta para a plataforma ficam aqui                                                                                                                                                                                                                                                                                                                                                                      |
| `villageSubwayPlatformWidth` | número | `3`                    | O quanto a câmara se abre de cada lado do leito para formar uma plataforma                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `villageSubwayPlatformBlock` | bloco  | vazio                  | O bloco com que o piso da plataforma é revestido. Vazio reveste o piso com o revestimento do túnel                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villageSubwayStation`       | texto  | vazio                  | O ficheiro de estrutura de que cada estação é construída, designado como `mypack:subway_station` e lido da pasta `structures` desse pacote. Os seus blocos são assentes tal como foram construídos, com esponja a representar o revestimento do túnel, e as suas células de ar são escavadas, de modo que o que existe no subsolo é a construção e não uma descrição dela. Uma linha só recebe estações quando isto indica uma construção que carrega: vazio, ou um nome que não pode ser carregado, não constrói estação nenhuma |
| `villageSubwayRailingBlock`  | bloco  | `minecraft:iron_bars`  | O bloco posto como guarda à volta do topo das escadas de uma estação onde se abrem para a rua, para que ninguém caia no poço. Vazio deixa o topo sem guarda                                                                                                                                                                                                                                                                                                                                                                       |
| `villageSubwayBenchBlock`    | bloco  | `minecraft:oak_stairs` | O assento dos bancos colocados na plataforma de uma estação e junto ao topo das escadas. Um bloco de escadas é virado de costas para a linha e lê-se como um banco; serve qualquer bloco. Vazio omite os bancos                                                                                                                                                                                                                                                                                                                   |
| `villageSubwayBenchEndBlock` | bloco  | `minecraft:log`        | Os braços em cada ponta de um banco de estação. Vazio deixa o assento nu nas duas pontas                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villageSubwayBenchLength`   | número | `5`                    | O comprimento de um banco de estação, braços incluídos. `0` omite os bancos                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

**Estações.** Uma linha de metro recebe uma estação onde passa mais perto do poço, assim que `villageSubwayStationLength` é definido e `villageSubwayStation` indica uma construção que carrega, e outras a cada `villageSubwayStationRun` blocos ao longo dela. Cada uma desliza alguns blocos para um lado ou para o outro para achar um local que o terreno comporte, mantém distância das estações já reservadas e é simplesmente omitida onde não haja nada viável por perto, de modo que uma linha nunca leva uma câmara sem acesso. A câmara é o leito aberto `villageSubwayPlatformWidth` de cada lado, com o piso de `villageSubwayPlatformBlock`, paredes e teto no revestimento do túnel, e iluminada pelos próprios `villageSubwayTunnelLightBlock` e `villageSubwayTunnelLightRun` do túnel. Da plataforma, um corredor leva a uma caixa de escadas que sobe até à rua ao lado da estrada, nunca por baixo dela, e nunca pela praça do poço nem por uma casa; onde a subida é comprida demais para ir em linha reta, o corredor volta primeiro ao longo da câmara. Uma guarda de `villageSubwayRailingBlock` rodeia o topo das escadas ao nível da rua, com a ponta mais próxima deixada aberta como entrada, e um banco de `villageSubwayBenchBlock` com braços de `villageSubwayBenchEndBlock`, de comprimento `villageSubwayBenchLength`, fica na plataforma e, de novo, junto ao topo das escadas.

**Construir a estação à mão.** `villageSubwayStation` indica o ficheiro de estrutura de que cada estação é construída, e sem ele não se constrói nenhuma estação. É como um pacote traz uma forma que alguém construiu, em vez de uma descrita em definições. Constrói-a num mundo, marca a estrutura em qualquer bloco, exporta-a e coloca-a no pacote: os seus blocos são assentes tal como foram construídos, com esponja a representar o revestimento do túnel, e as suas células de ar são escavadas. Uma construção serve a qualquer profundidade porque o meio dela se repete — `villageSubwayStationFoot` camadas são assentes uma vez na base, levando o piso e a porta para a plataforma, e depois cópias inteiras das `villageSubwayStationRepeat` camadas seguintes empilham-se até a construção chegar à rua. Essa faixa tem de ser uma volta inteira das escadas, ou os lanços não se encontram onde duas cópias se juntam. A construção traz a sua própria abertura para a rua.

#### Ligações ferroviárias

*aldeias*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageRailLines": 1,
    "villageRailLinks": true,
    "villageRailLinkLeast": 128,
    "villageRailLinkMost": 1024,
    "villageRailLinkBridgeMost": 96,
    "villageRailLinkTunnelMost": 192,
    "villageRailLinkStation": "both",
    "villageRailLinkStationLength": 16,
    "villageRailLinkPlatformWidth": 3,
    "villageRailLinkPlatformBlock": "minecraft:stonebrick"
  }
}
```

As ligações ferroviárias unem aldeias vizinhas numa única rede. As aldeias são fundadas uma por célula da grelha de aldeias (`structureSpacing`), e uma ligação corre ao longo da fronteira entre duas células: a primeira linha de cada aldeia segue para lá da sua cauda como um ramal, em linha reta até à fronteira, e encontra um tronco assente ao longo da fronteira em ângulo reto. O tronco corre de um ramal ao outro e nunca para lá de nenhum dos dois. Precisa de `villageRailLines`, ou de `villageSubwayLines` num pacote sem linhas de superfície, e `villageRailLinks` vem como `false` por predefinição.

| Definição                      | Tipo             | Predefinição | O que faz                                                                                                                                                                                               |
| ------------------------------ | ---------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | verdadeiro/falso | `false`      | `true`: liga aldeias vizinhas cujas primeiras linhas ficam de frente uma para a outra através de uma fronteira. `false`: as aldeias vizinhas não são ligadas por linha férrea                           |
| `villageRailLinkLeast`         | número           | `128`        | A menor ligação assente, ramal mais tronco mais ramal, em blocos                                                                                                                                        |
| `villageRailLinkMost`          | número           | `1024`       | A maior ligação assente, ramal mais tronco mais ramal, em blocos                                                                                                                                        |
| `villageRailLinkBridgeMost`    | número           | `96`         | A maior ponte de que uma ligação pode precisar. Uma ligação sobre água mais larga ou uma queda mais funda não é assente                                                                                 |
| `villageRailLinkTunnelMost`    | número           | `192`        | O maior túnel de que uma ligação pode precisar onde `villageRailTunnelBlock` escava túneis. Uma ligação que escavaria mais longe não é assente                                                          |
| `villageRailLinkStation`       | texto            | `both`       | A estação em cada ramal logo antes do tronco: `both` assenta uma plataforma de cada lado da linha, `one` uma única plataforma à esquerda de um comboio que chega ao tronco, `none` não constrói nenhuma |
| `villageRailLinkStationLength` | número           | `16`         | Quantas filas de comprimento têm as plataformas da estação. `0` não constrói estações                                                                                                                   |
| `villageRailLinkPlatformWidth` | número           | `3`          | Quantos blocos de largura tem cada plataforma                                                                                                                                                           |
| `villageRailLinkPlatformBlock` | bloco            | vazio        | O bloco de que as plataformas são construídas. Vazio usa tijolos de pedra                                                                                                                               |

**Que aldeias se ligam.** Duas aldeias só se ligam quando estão em células vizinhas, as suas primeiras linhas correm no eixo que cruza a fronteira entre elas, e a ligação inteira, medida de poço a poço ao longo da via, fica entre `villageRailLinkLeast` e `villageRailLinkMost` blocos. Todas as partes da decisão são calculadas a partir da semente e dos dois locais de aldeia, de modo que o resultado é o mesmo seja qual for a aldeia ou o chunk gerado primeiro. Uma ligação que não pode ser construída inteira não é assente de todo, nunca pela metade: uma que precisaria de uma ponte ou de um túnel mais longo do que as definições permitem, ultrapassaria o limite do mundo, esbarraria numa mansão da floresta, deixaria duas aldeias mais próximas do que `structureSeparation` permite, ou levaria um entroncamento para demasiado perto de um canto das células. Um tronco só é assente em direção a uma aldeia que foi de facto fundada: quando um limite como `structureMost` impede a vizinha, ou ela cresce pequena demais para ser mantida, não se constrói nem a metade do tronco nem o ramal para lá da cauda da própria aldeia. As aldeias fixadas ligam-se do mesmo modo, uma por célula; uma célula com duas fixadas não liga nenhuma das duas. As outras aldeias mantêm distância do ramal e do tronco de uma ligação à medida que crescem, como mantêm distância umas das outras.

**Declive.** Os ramais e os troncos são linhas ferroviárias e são nivelados, atravessados por pontes, escavados por túneis e cruzados exatamente como uma linha de aldeia, com `villageRailClimb` e as definições de viaduto e túnel acima. Onde um ramal encontra o tronco, os dois ficam nivelados, e a estação ao lado também.

**O entroncamento.** Um ramal junta-se apenas à via próxima do tronco. Essa via é interrompida onde o meio do ramal a encontra, a via esquerda do ramal curva-se para a esquerda para dentro dela e a direita curva-se para a direita, e a via distante segue em frente. Com duas vias, o tronco no alto e o ramal a vir de baixo:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` é leito ferroviário e `o` é via. Onde os dois ramais chegariam a poucos blocos um do outro, a primeira linha da segunda aldeia desloca-se para se alinhar com a primeira, e os dois encontram-se num cruzamento em vez disso: cada ramal funde-se apenas com a sua própria via próxima exatamente como acima, as duas vias do tronco são interrompidas no centro do ramal, e nenhum carril cruza outro:

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

Um tronco de via única não tem uma segunda via para dar ao outro ramal, por isso uma ligação cujos ramais se encontrariam de frente sobre uma via única não é assente. Com uma via única, a via do ramal curva-se para dentro da via do tronco para a esquerda, e a via do tronco para lá dessa curva termina contra ela. As curvas são definidas com as suas formas fixas, de modo que o carril do vanilla faz a curva onde o entroncamento está desenhado e em mais nenhum sítio.

**Estações.** As últimas filas de um ramal antes do entroncamento são uma estação: plataformas de `villageRailLinkPlatformBlock` niveladas com o carril, com guarda ao longo do bordo exterior usando `villageSubwayRailingBlock`, e um banco de `villageSubwayBenchBlock` a meio de cada plataforma.

**Metros.** Num pacote só com linhas de metro, a ligação leva a primeira linha de metro de uma aldeia. A linha sai do chão em direção ao tronco, com a rampa de `villageSubwayDepth` vezes `villageSubwayClimb` filas de comprimento, e chega à estação e ao entroncamento à superfície; uma aldeia deste tipo liga-se por um lado apenas, o da ligação mais curta, e o tronco é uma ferrovia de superfície construída com as definições `villageRail`. Onde um ramal não tem espaço para essa rampa e para a sua estação, o tronco desce até ao metro: a ligação inteira, ramais e tronco, fica no subsolo a `villageSubwayDepth`, é construída com as definições `villageSubway` e encontra-se no mesmo entroncamento, sem estação.

#### Decoração de aldeias

*aldeias*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Definição             | Tipo                   | Predefinição | O que faz                                                                                                                                                                                                                     |
| --------------------- | ---------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | lista de `name=weight` | nenhum       | Espalha o worldgen próprio deste pacote ao longo das bermas das estradas da aldeia. O nome é uma chave de registo de worldgen, o peso é a fatia dos locais dessa entrada, e `empty=weight` é a fatia dos locais deixada vazia |
| `villageDecorSpacing` | número inteiro, 1 a 16 | `3`          | O intervalo entre os locais de decoração ao longo de cada lado de uma estrada da aldeia, em blocos. Limitado de 1 a 16. Um modelo mais largo do que o espaçamento pode invadir o local vizinho                                |

`villageDecor` espalha o worldgen próprio de um pacote ao longo das bermas das estradas da aldeia, o que impede que uma aldeia pareça casas no meio de relva nua. Cada entrada é `name=weight`: o nome é uma chave de registo de worldgen, `mypack:street_flowers`, e o peso é a fatia dos locais dessa entrada. O nome `empty` é a fatia dos locais deixada vazia, e é aquela que mais importa acertar, porque uma lista sem ela preenche todos os locais de todas as bermas e a aldeia torna-se um viveiro em vez de uma rua.

Há um local a cada `villageDecorSpacing` blocos de cada lado de uma estrada, três por predefinição, contados a partir das coordenadas do mundo para que o espaçamento passe de uma peça de estrada para a seguinte. Um modelo mais largo do que o espaçamento pode invadir o local vizinho. Um local é ignorado onde cai dentro de qualquer peça da aldeia, sobre a própria estrada, diante de uma porta, ou onde o chão não é ar livre sobre algo sólido. O que cresce num local é calculado a partir da semente do mundo e do próprio local, de modo que o mesmo mundo espalha sempre da mesma maneira.

O nome aponta para uma entrada comum de worldgen de `<namespace>/worldgen/*.json`, por isso servem uma `decoration`, uma `tree` ou uma `imprint`, e cada uma mantém os seus próprios blocos, tamanhos e dispersão. Aqui só se usa a forma dessa entrada: os seus biomas, dimensões, alturas e raridade são a maneira como ela se semeia pelo mundo em geral, e a aldeia não os consulta, pelo que uma entrada pensada para a berma é melhor escrita para mais nada. Uma berma é ar livre sobre o chão, por isso essa entrada quer `replace` definido como `minecraft:air`; uma que nunca indique `replace` recebe a predefinição habitual de `minecraft:stone` e, discretamente, não coloca nada aqui.

Enquanto `terrainAdaptation` estiver a `true`, o que quer que um local faça crescer fica protegido da arrumação da própria aldeia, de modo que uma árvore numa berma não seja derrubada de novo quando o chunk seguinte é arrumado. Com `terrainAdaptation` a `false` não há arrumação contra a qual a proteger, e a dispersão é a mesma.

#### Definições de aldeias por bioma

*aldeias*

**Um bioma pode construir de forma diferente.** Um objeto `biomes` dentro de `settings` guarda definições de aldeia próprias para um bioma indicado, de modo que uma aldeia de deserto assenta ruas de arenito onde uma de planícies assenta betão, sem que cada uma seja um pacote à parte. Indica um bioma pelo seu id, `minecraft:desert`, ou por um tipo de bioma do Forge, `SANDY`, `SNOWY`, `MESA`, `JUNGLE` e os restantes; um id exato é consultado antes dos tipos, pelo que uma regra geral pode ser substituída para um bioma. Tudo o que não for indicado dentro de uma secção recai na definição simples acima dela.

```json
{
  "settings": {
    "villagePathBlock": "minecraft:concrete:15",
    "villageSubwayTunnelBlock": "minecraft:stonebrick",
    "biomes": {
      "SANDY": {
        "villagePathBlock": "minecraft:sandstone:2",
        "villageSubwayTunnelBlock": "minecraft:sandstone"
      },
      "minecraft:icy_plains": {
        "villageSubwayTunnelBlock": "minecraft:packed_ice"
      }
    }
  }
}
```

Todas as definições de bloco que uma estrada, uma ponte, uma ferrovia, um metro, uma estação ou um esgoto aceitam respondem a isto, e a sintaxe de mistura ponderada funciona dentro de uma secção tal como fora. O bioma é lido à medida que uma peça é construída, e os blocos são tomados de novo sempre que o terreno muda de bioma, de modo que uma estrada ou uma ferrovia que saia de um deserto muda de material na própria fronteira. Uma linha de registo ao carregar o mundo diz quantas secções um pacote incluiu e indica-as, e, com a depuração ativada, cada bioma diz que secção tomou, ou que não tomou nenhuma e a que responderia.

### Blast Plaster

*o que faz cada grupo*

O que acontece depois de uma explosão, a partir de `<namespace>/blastplaster/*.json`. `default` deixa os pacotes decidir, `global` ignora os ficheiros dos pacotes e deixa os valores predefinidos do próprio mod por cima da config do Blast Plaster, e `off` devolve o Blast Plaster por inteiro à sua própria config.

### Estruturas

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureSpacing": ["temples=24", "monuments=40", "mineshafts=200"],
    "structureSeparation": ["monuments=12"],
    "structureMinDistanceFromSpawn": ["strongholds=1000"],
    "structureBiomes": ["temples=minecraft:desert,SANDY"],
    "structureBiomesAreBlacklist": false,
    "structureSpawns": ["temples=minecraft:witch:1:1:1", "monuments="],
    "structureSpawners": ["dungeons=minecraft:zombie,minecraft:husk"],
    "structureAt": ["villages=1000,-500"],
    "structureMost": ["villages=100"]
  }
}
```

| Definição                       | Tipo                                           | Predefinição | O que faz                                                                                                                                                                                                                                                      |
| ------------------------------- | ---------------------------------------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | lista de `structure=chunks`                    | vanilla      | A distância a que uma estrutura é semeada. Alcança templos, monumentos, mansões, cidades do Fim e fortalezas; para `mineshafts` o número significa um chunk em tantos, já que é assim que o vanilla as coloca                                                  |
| `structureSeparation`           | lista de `structure=chunks`                    | vanilla      | O mais perto que duas de uma estrutura podem ficar. Alcança monumentos, mansões, cidades do Fim, fortalezas e aldeias, para as quais é o menor número de chunks entre uma aldeia e a seguinte, independentemente do que a grelha permitiria                    |
| `structureMinDistanceFromSpawn` | lista de `structure=blocks`                    | vanilla      | A que distância do spawn do mundo uma estrutura começa a ser gerada                                                                                                                                                                                            |
| `structureBiomes`               | lista de `structure=biome,biome`               | vanilla      | Em que biomas uma estrutura é gerada, por nome de registo ou por tipo do dicionário de biomas. Alcança todas as estruturas exceto as cidades do Fim, já que o Fim é um único bioma nesta versão                                                                |
| `structureBiomesAreBlacklist`   | lista de `structure=true` ou `structure=false` | `false`      | O sentido da lista de biomas de cada estrutura                                                                                                                                                                                                                 |
| `structureSpawns`               | lista de `structure=entity:weight:least:most`  | vanilla      | Os mobs que uma estrutura gera, diga o que disser o bioma à sua volta. Só os templos, os monumentos e as fortalezas do Nether têm uma lista assim; uma linha vazia depois do sinal de igual impede essa estrutura de gerar o que quer que seja por si própria  |
| `structureSpawners`             | lista de `structure=entity`                    | vanilla      | O que o gerador de criaturas gera no interior de uma estrutura do vanilla, separado por vírgulas para uma escolha aleatória por gerador de criaturas. As quatro que colocam um são as masmorras, as minas abandonadas, as fortalezas do Nether e as fortalezas |
| `structureAt`                   | lista de `structure=x,z`                       | nenhum       | Fixa uma estrutura num local exato. Ver [Estruturas em locais exatos](07-generating-the-world.md#estruturas-em-locais-exatos)                                                                                                                                  |
| `structureMost`                 | lista de `structure=count`                     | nenhum       | O máximo de uma estrutura que uma dimensão pode conter. Só as aldeias o leem, e uma fixada com `structureAt` é fundada de qualquer modo                                                                                                                        |

Podes desativar estruturas do vanilla pelo nome, por dimensão. A colocação é controlada com quatro listas escritas como `structure=value`, uma por linha: `structureSpacing` para a distância a que são semeadas, `structureSeparation` para o mais perto que duas podem ficar, `structureMinDistanceFromSpawn` para a distância a que começam, e `structureBiomes` com `structureBiomesAreBlacklist` para onde são permitidas.

```
temples=24
monuments=40
mineshafts=200
```

```
temples=minecraft:desert,SANDY
monuments=minecraft:deep_ocean
```

Nem todas as estruturas compreendem todas as definições. O espaçamento alcança templos, monumentos, mansões, cidades do Fim e fortalezas; para `mineshafts` o número significa um chunk em tantos e não uma grelha, já que é assim que o vanilla as coloca. A separação alcança monumentos, mansões, cidades do Fim, fortalezas e aldeias, para as quais é o menor número de chunks entre uma aldeia e a seguinte, independentemente do que a grelha permitiria. `structureMost` limita quantas de uma estrutura uma dimensão pode conter, `villages=100`: depois de fundadas tantas, não se funda mais nenhuma, onde quer que a grelha a colocasse, ao passo que uma aldeia fixada com `structureAt` é fundada de qualquer modo. Só as aldeias o leem. Os biomas alcançam todas as estruturas exceto as cidades do Fim, porque o Fim é um único bioma nesta versão e não há nada entre que escolher. As cidades do Fim continuam a escolher o seu próprio local dentro da grelha: só ficam numa ilha exterior cuja superfície chegue a y60, pelo que aumentar o seu espaçamento torna-as mais raras mas não consegue pôr uma sobre o vazio. As fortalezas do Nether ficam numa grelha fixa que o vanilla não expõe, pelo que só as listas de bioma e de distância ao spawn as alcançam. As aldeias mantêm os seus próprios `villageSpacing`, `villageBiomes` e os restantes.

`structureSpawns` substitui os mobs que uma estrutura gera, diga o que disser o bioma à sua volta, escrito como `structure=namespace:entity:weight:least:most`, separado por vírgulas:

```
netherbridges=minecraft:blaze:10:2:3,minecraft:wither_skeleton:8:5:5
temples=minecraft:witch:1:1:1
monuments=
```

Só os templos, os monumentos e as fortalezas do Nether têm uma lista assim nesta versão; as aldeias colocam os seus aldeões a partir das próprias peças, e as minas abandonadas, as fortalezas e as cidades do Fim usam geradores de criaturas e mobs colocados. Deixar a linha vazia depois do sinal de igual, como nos monumentos acima, impede essa estrutura de gerar o que quer que seja por si própria.

`structureSpawners` diz o que o gerador de criaturas gera no interior de uma estrutura do vanilla, escrito como `structure=namespace:entity`, separado por vírgulas para uma escolha aleatória por spawner:

```
dungeons=minecraft:zombie,minecraft:husk
mineshafts=minecraft:cave_spider
netherbridges=minecraft:wither_skeleton
strongholds=minecraft:silverfish
```

Quatro estruturas do vanilla colocam um spawner: a sala da masmorra, o corredor da mina abandonada, o trono da fortaleza do Nether e a sala do portal da fortaleza. Cada uma é alcançada por si, pelo que os geradores de criaturas colocados por outros mods nunca são tocados. As masmorras escolhem normalmente da lista a que os mods acrescentam através do Forge, pelo que indicá-los aqui também assume essa escolha.

O espaçamento decide onde uma estrutura é semeada, por isso alterá-lo num mundo que já existe deixa o que lá está e coloca as novas numa grelha diferente.

### Spawn

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "surfaceDayMonsterRate": 0.0,
    "surfaceNightMonsterRate": 1.0,
    "undergroundDayMonsterRate": 1.0,
    "undergroundNightMonsterRate": 1.0,
    "monsterCap": 40,
    "creatureCap": 10,
    "ambientCap": 15,
    "waterCreatureCap": 5,
    "monsterSpawnLight": 0,
    "skyAnimals": false,
    "threatItems": ["minecraft:diamond_sword=5,1", "minecraft:diamond=1,16,batch"],
    "threatLevels": [10, 25, 50],
    "threatMost": -1,
    "threatSpawnRate": 2.0,
    "threatNotice": 16.0,
    "threatSays": ["1=Something out there has taken notice of you.", "0=The world loses interest in you."]
  }
}
```

| Definição                     | Tipo                        | Predefinição | O que faz                                                                                                                                                                                                                       |
| ----------------------------- | --------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | número decimal              | `1.0`        | Multiplicador do spawn de hostis à superfície durante o dia, sendo `1.0` o vanilla, de modo que o spawn à superfície à luz do dia se possa desligar sem tocar nas cavernas                                                      |
| `surfaceNightMonsterRate`     | número decimal              | `1.0`        | O mesmo para a superfície à noite                                                                                                                                                                                               |
| `undergroundDayMonsterRate`   | número decimal              | `1.0`        | O mesmo no subsolo durante o dia                                                                                                                                                                                                |
| `undergroundNightMonsterRate` | número decimal              | `1.0`        | O mesmo no subsolo à noite                                                                                                                                                                                                      |
| `monsterCap`                  | número inteiro              | `-1`         | Quantos hostis podem estar carregados ao mesmo tempo. No vanilla são 70, e `-1` deixa-o em paz                                                                                                                                  |
| `creatureCap`                 | número inteiro              | `-1`         | O mesmo para os animais passivos. No vanilla são 10                                                                                                                                                                             |
| `ambientCap`                  | número inteiro              | `-1`         | O mesmo para os morcegos e afins. No vanilla são 15                                                                                                                                                                             |
| `waterCreatureCap`            | número inteiro              | `-1`         | O mesmo para as lulas. No vanilla são 5                                                                                                                                                                                         |
| `monsterSpawnLight`           | número inteiro              | `-1`         | A luz de bloco máxima que um spawn hostil tolera, além das verificações do vanilla. `0` é a regra moderna, em que uma tocha protege totalmente uma caverna; `-1` mantém o sorteio do vanilla                                    |
| `skyAnimals`                  | booleano                    | `true`       | `true`: os mobs passivos se instalam na terra que um mundo rubic gera acima da sua janela de terreno, sobretudo as ilhas no céu. `false`: mantém os animais e os morcegos no chão por baixo. Os spawners ignoram ambos          |
| `threatItems`                 | lista de `item=level,count` | nenhum       | Os itens que aumentam a pontuação de ameaça de um portador, com um `,each` ou `,batch` opcional: `each`, o predefinido, soma o nível por cada um segurado até `count`; `batch` soma-o uma vez por cada `count` inteiro segurado |
| `threatLevels`                | lista de números inteiros   | nenhum       | As pontuações em que se entra em cada faixa, por ordem crescente, de modo que `10, 25, 50` faz três faixas. Vazio desliga o nível de ameaça                                                                                     |
| `threatMost`                  | número inteiro              | `-1`         | Limita a pontuação. `-1` deixa-a sem limite                                                                                                                                                                                     |
| `threatSpawnRate`             | número decimal              | `1.0`        | Multiplica o spawn de hostis a menos de 128 blocos de um portador na faixa mais alta, além das outras taxas, ficando as faixas mais baixas com uma parte proporcional                                                           |
| `threatNotice`                | número decimal, blocos      | `0.0`        | A quantos blocos mais longe os mobs hostis, incluindo os do vanilla, veem um portador na faixa mais alta, de novo repartido pelas faixas mais baixas                                                                            |
| `threatSays`                  | lista de `band=message`     | nenhum       | As linhas mostradas a amarelo quando muda a faixa de um jogador, sendo a faixa `0` a linha para quando volta a cair abaixo da primeira faixa                                                                                    |

Taxas de spawn de mobs e limites, por bioma. O spawn de hostis é multiplicado por `surfaceDayMonsterRate`, `surfaceNightMonsterRate`, `undergroundDayMonsterRate` e `undergroundNightMonsterRate`, cada um um multiplicador em que `1.0` é o vanilla, de modo que o spawn à superfície à luz do dia se possa desligar sem tocar nas cavernas. Os limites são `monsterCap`, `creatureCap` para os animais passivos, `ambientCap` para os morcegos e afins, e `waterCreatureCap` para as lulas; os do vanilla são 70, 10, 15 e 5, e `-1` deixa um em paz. `monsterSpawnLight` limita a luz de bloco que um spawn hostil tolera, além das verificações do vanilla: `0` é a regra moderna, em que uma tocha protege totalmente uma caverna, e `-1`, o predefinido, mantém o sorteio do vanilla. `skyAnimals` decide se os mobs passivos se instalam na terra que um mundo rubic gera acima da sua janela de terreno, sobretudo as ilhas no céu: `true`, o predefinido, deixa as manadas do vanilla onde quer que fique o bloco mais alto, e `false` mantém os animais e os morcegos no chão por baixo. Os spawners ignoram ambos.

O nível de ameaça pontua o que cada jogador transporta e deixa o mundo responder. `threatItems` lista os itens que contam, como entradas `item=level,count` com um `,each` ou `,batch` opcional no fim: `each`, o predefinido, soma o nível por cada um segurado, sem contar mais do que `count` deles, e `batch` soma o nível uma vez por cada `count` segurado, só lotes inteiros. Uma contagem acima do tamanho da pilha do item é cortada para o tamanho da pilha, de modo que uma pilha cheia é o máximo que uma entrada pode contar, e o item pode levar metadados como em `minecraft:dye:4`. Toda a entidade carregada que segure itens é um portador, não só os jogadores: o inventário principal, a armadura e a mão secundária de um jogador e, com o Baubles instalado, as ranhuras que o Baubles usa, uma pilha largada, qualquer coisa com um inventário de itens, como uma mula com baú ou um vagonete com baú, e os itens segurados e a armadura de qualquer outro mob, de modo que uma zona se mantém perigosa à volta do que lá está, cavalga ou anda. Os jogadores em criativo e em espectador não pontuam nada. `threatLevels` são as pontuações em que se entra em cada faixa, por ordem crescente, de modo que `[10, 25, 50]` faz três faixas, e `threatMost` limita a pontuação, deixando `-1` sem limite. A pontuação é calculada a cada cinco segundos. `threatSpawnRate` multiplica o spawn de hostis a menos de 128 blocos de um portador na faixa mais alta, além das outras taxas, e as faixas mais baixas ficam com uma parte proporcional da alteração: `2.0` duplica-o no topo e acrescenta um terço na faixa um de três. `threatNotice` é a quantos blocos mais longe os mobs hostis, incluindo os do vanilla, veem um portador na faixa mais alta, de novo repartido proporcionalmente pelas faixas mais baixas. `threatSays` são as linhas mostradas a amarelo quando muda a faixa de um jogador, como entradas `band=message`, sendo a faixa `0` a linha para quando volta a cair abaixo da primeira faixa. Uma variante de entidade pode definir `threatLeast` para ser gerada naturalmente apenas enquanto um portador a menos de 128 blocos estiver nessa faixa ou acima. Qualquer das listas deixada vazia desliga o nível de ameaça.

### Assentar estruturas

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"]
  }
}
```

| Definição             | Tipo                      | Predefinição                                        | O que faz                                                                                                                                                                                       |
| --------------------- | ------------------------- | --------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAdaptation` | lista de `structure=mode` | aldeias e mansões `beard_thin`, as restantes `none` | A que estruturas o terreno se adapta e de que forma, entre aldeias, fortalezas, minas abandonadas, monumentos e mansões. Os modos são `none`, `bury`, `beard_thin`, `beard_box` e `encapsulate` |

`structureAdaptation` define a que estruturas o terreno se adapta e de que forma, em entradas `structure=mode`, `"mansions=bury"`, `"monuments=none"`, entre aldeias, fortalezas, minas abandonadas, monumentos e mansões, com os cinco modos que as versões modernas usam: `none`, `bury`, `beard_thin`, `beard_box` e `encapsulate`. As aldeias e as mansões são `beard_thin`, a menos que sejam substituídas, e tudo o resto é `none`, a menos que seja indicado. Os templos ainda não podem ser indicados, porque só se colocam à medida que são construídos, pelo que não há nada a que o terreno se possa adaptar a tempo.

### Assentar aldeias

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true
  }
}
```

| Definição           | Tipo     | Predefinição | O que faz                                                                                                                                                                                                                                                                                     |
| ------------------- | -------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation` | booleano | `false`      | `true`: refaz a forma como as aldeias escolhem o terreno e se assentam nele: estradas niveladas, edifícios assentes, anéis aterrados e tudo o resto que esta secção descreve. O que ela estabelece é permanente. `false`: as aldeias escolhem o terreno e assentam-se nele como habitualmente |

**O que ela estabelece é permanente.** Remodela o terreno à medida que o mundo é criado, pelo que tudo o que coloca num mundo guardado lá fica. Uma aldeia criada por uma compilação mais antiga nunca é revista nem reparada por uma mais recente, por isso dois mundos criados com a mesma semente em duas versões diferentes do mod não serão iguais, e as aldeias de um mundo são um retrato do dia em que esses chunks foram gerados.

`terrainAdaptation` refaz a forma como as aldeias escolhem o terreno e se assentam nele, portado no espírito do modo como as versões modernas assentam as suas estruturas e depois levado mais longe. Uma aldeia só se funda num chunk cujo terreno varie no máximo dez blocos, e nunca a menos de oito chunks de outra aldeia; as regiões que não oferecem nenhum chunk assim não fundam nada. O poço assenta no ponto mais baixo que a sua própria área toca, e a aldeia inteira desloca-se com ele, de modo que tudo o resto se nivela a partir daí.

As estradas são niveladas à medida que são traçadas: a superfície acompanha o terreno natural mais baixo ao longo da largura da estrada, as elevações são cortadas, as depressões são enchidas, o declive nunca excede um bloco por degrau e os abismos curtos são atravessados com pontes de tábuas. A superfície da estrada acompanha o terreno que atravessa: caminhos de relva sobre terra, arenito sobre areia, argila endurecida nas terras baldias, gravilha sobre pedra e sobre gravilha, tábuas sobre água, de modo que uma aldeia do deserto tem ruas de arenito em vez de um caminho de terra e as estradas já não desaparecem onde o terreno não é relva. Onde duas estradas se cruzam, encontram-se no mais baixo dos dois níveis, uma vez que um nível que ambas alcançam é o único que não deixa degrau entre elas.

Cada edifício assenta um bloco acima da estrada para onde dá, lida a partir da estrada já traçada ou prevista a partir do terreno em que a estrada será nivelada quando ainda não foi construída, de modo que os degraus da entrada assentam na superfície da estrada e a porta fica atrás deles. Um edifício cuja área precisasse de mais de dois blocos de terreno acrescentado sob qualquer parte não é construído aí: desliza até doze blocos ao longo da sua estrada à procura do assento mais raso e é descartado por completo se não encontrar nenhum, pelo que as aldeias em terreno acidentado saem mais esparsas em vez de empoleiradas. O anel em volta de um edifício é aterrado no lado de baixo e cortado no lado de cima, um bloco mais raso de novo a cada anel mais afastado.

As quintas mantêm o nível do terreno do próprio vanilla. Os postes de iluminação ficam ao nível da estrada que iluminam e não ao da berma ao lado, com terreno enchido por baixo onde a estrada fica acima da berma, e os postes de tochas do próprio vanilla são deixados fora da disposição, já que estes os substituem. O terreno é enchido sob cada edifício até à superfície de apoio mais próxima, no mesmo material em que assenta, as paredes e as portas são abertas nas encostas, a terra é retirada dos telhados e qualquer árvore que esteja dentro de uma estrutura é abatida por inteiro, com as folhas a irem com a madeira, enquanto todas as folhas que um ramo em pé ainda possui são deixadas. As mansões e as características dispersas (templos, cabanas, iglus) estão sujeitas ao mesmo critério de terreno plano antes de poderem ser colocadas.

Remodela o próprio terreno à medida que este é criado, por isso um mundo gerado com `terrainAdaptation` a `true` difere de um gerado com `false`, o mesmo aviso que as versões modernas apresentam, e vem com `false` a menos que um pacote o peça.

### Rocha-mãe

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "flatBedrock": true,
    "flatBedrockRetrogen": false,
    "flatBedrockRetrogenKey": "0000",
    "bedrockLayers": 1,
    "flatBedrockRoof": true,
    "flatBedrockFiller": "minecraft:stone",
    "flatBedrockFillers": ["-1=minecraft:netherrack", "1=minecraft:end_stone"],
    "flatBedrockDimensions": [0, -1],
    "flatBedrockDimensionsAreBlacklist": false,
    "flatBedrockBiomes": ["minecraft:plains"],
    "flatBedrockBiomeTypes": ["MOUNTAIN"],
    "flatBedrockBiomesAreBlacklist": true
  }
}
```

| Definição                           | Tipo                         | Predefinição                       | O que faz                                                                                                                                                                                                                                        |
| ----------------------------------- | ---------------------------- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `flatBedrock`                       | booleano                     | `false`                            | `true`: substitui a rocha-mãe irregular do fundo do mundo por camadas planas. Apenas chunks novos, a menos que `flatBedrockRetrogen` seja `true`. `false`: a rocha-mãe fica irregular                                                            |
| `flatBedrockRetrogen`               | booleano                     | `false`                            | `true`: aplana também a rocha-mãe dos chunks que já existem. Cada chunk é feito uma vez e fica a sabê-lo, e não pode ser desfeito: o padrão original não fica registado em lado nenhum. `false`: os chunks que já existem mantêm a sua rocha-mãe |
| `flatBedrockRetrogenKey`            | texto                        | `0000`                             | Altera-a para tornar todos os chunks novamente elegíveis para aplanamento. Os chunks que já existem só são tocados com `flatBedrockRetrogen` a `true`                                                                                            |
| `bedrockLayers`                     | número inteiro               | `1`                                | Quantas camadas de rocha-mãe ficam                                                                                                                                                                                                               |
| `flatBedrockRoof`                   | booleano                     | `false`                            | `true`: aplana também o teto de rocha-mãe, onde uma dimensão o tem, como o teto do Nether. `false`: o teto fica como está                                                                                                                        |
| `flatBedrockFiller`                 | bloco                        | vazio                              | O que substitui a rocha-mãe retirada. Vazio escolhe por dimensão: pedra, netherrack, pedra do End                                                                                                                                                |
| `flatBedrockFillers`                | lista de `dimension=block`   | os predefinidos do Nether e do End | Um enchimento por dimensão, que substitui `flatBedrockFiller` para as dimensões indicadas                                                                                                                                                        |
| `flatBedrockDimensions`             | lista de inteiros            | `0`, a Superfície                  | As dimensões em que aplanar. Vazio significa todas                                                                                                                                                                                               |
| `flatBedrockDimensionsAreBlacklist` | booleano                     | `false`                            | `true`: o aplanamento ignora as dimensões listadas. `false`: aplica-se só a elas                                                                                                                                                                 |
| `flatBedrockBiomes`                 | lista de nomes de biomas     | nenhum                             | Os biomas em que aplanar, pelo nome visível, pelo nome de registo completo, por um caminho simples ou por um tipo de dicionário de biomas `#`, em qualquer combinação de maiúsculas e minúsculas. Vazio significa todos os biomas                |
| `flatBedrockBiomeTypes`             | lista de tipos do dicionário | nenhum                             | Tipos do dicionário de biomas em que aplanar, a par de `flatBedrockBiomes`. `OCEAN`, `RIVER`, `MOUNTAIN` e os restantes                                                                                                                          |
| `flatBedrockBiomesAreBlacklist`     | booleano                     | `false`                            | `true`: o aplanamento ignora os biomas listados. `false`: aplica-se só a eles                                                                                                                                                                    |

`flatBedrock` substitui a camada irregular por camadas planas, por dimensão e por bioma, com um bloco de enchimento à tua escolha. `flatBedrockRetrogen` fá-lo a chunks que já existem. Não pode ser desfeito, o padrão original não fica registado em lado nenhum. `bedrockLayers` define quantas camadas ficam, `flatBedrockRoof` faz também o teto onde uma dimensão o tenha, e `flatBedrockFiller` é o que substitui a rocha-mãe retirada, deixado vazio para escolher por dimensão, com `flatBedrockFillers` a indicar um por dimensão em alternativa. As dimensões e os biomas que abrange são definidos por `flatBedrockDimensions`, `flatBedrockBiomes` e `flatBedrockBiomeTypes`, com `flatBedrockDimensionsAreBlacklist` e `flatBedrockBiomesAreBlacklist` a transformarem essas listas em exclusões.

### Ticks lentos ao longe

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "slowDistantEntities": true,
    "slowedKinds": ["items", "experience", "projectiles"],
    "slowDistance": 192,
    "slowRate": 4,
    "neverSlowed": ["minecraft:armor_stand"],
    "slowRecheck": 20
  }
}
```

As entidades custam a um servidor mais do que qualquer outra coisa, e a maioria delas está longe de qualquer jogador. `slowDistantEntities` dá a um chunk sem nenhum jogador a menos de `slowDistance` blocos um tick em cada `slowRate`, de modo que o que lá está continua a mover-se, a flutuar, a arder e a desaparecer, só que a um ritmo mais lento. Nada fica alguma vez sem tick.

| Chave                 | Obrigatório | Valor                                         | Predefinição          | O que faz                                                                                                                                        |
| --------------------- | ----------- | --------------------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------ |
| `slowDistantEntities` | não         | booleano                                      | `true`                | `true`: alguma coisa é abrandada de todo. `false`: nada é abrandado                                                                              |
| `slowedKinds`         | não         | lista de `items`, `experience`, `projectiles` | `{items, experience}` | Que tipos recebem menos ticks. Tudo o que pensa por si é sempre abrandado de outra forma e não é indicado aqui. As máquinas nunca são abrandadas |
| `slowDistance`        | não         | número inteiro, 64 ou mais                    | `192`                 | A que distância do jogador mais próximo um chunk passa a ser abrandado                                                                           |
| `slowRate`            | não         | número inteiro, 1 a 20                        | `4`                   | É dado a um chunk abrandado um tick em cada tantos. `1` não abranda nada                                                                         |
| `neverSlowed`         | não         | lista de nomes de entidades                   | nenhum                | Deixadas em paz por mais longe que estejam                                                                                                       |
| `slowRecheck`         | não         | número inteiro, 1 a 100                       | `20`                  | Com que frequência a distância ao jogador mais próximo é calculada de novo                                                                       |

Tudo o que pensa por si, todos os mobs, animais, aldeões e golems, venha de que mod vier, é tratado de forma diferente do resto e não é indicado de todo em `slowedKinds`. Nunca recebe menos ticks, porque um jogador pode vê-lo andar. Em vez disso, continua a receber tick a cada tick e é feito pensar com menos frequência: a parte da sua mente que decide o que fazer a seguir, que é também a parte dispendiosa, é consultada uma vez em cada `slowRate` em vez de a cada três ticks. Continua a mover-se, a cair, a afogar-se, a arder e a seguir caminhos exatamente como faria, e limita-se a mudar de ideias com menos frequência enquanto ninguém está perto. Não há nada para ver, nem passos aos soluços nem recuperação, e um que um jogador alcance volta ao seu comportamento normal antes de estar à vista. Como não se pode notar, não é uma escolha: acontece sempre que o abrandamento está ativado.

O que recebe menos ticks continua a envelhecer ao ritmo normal. Um item largado e uma orbe de experiência trazem cada um o seu próprio contador, que decide quando desaparecem, e num tick que um chunk abrandado não recebe esse contador avança na mesma. Assim, um item continua a ficar no chão durante cinco minutos e não vinte. Só o que faz a cada tick é reduzido, nunca o tempo que dura.

Um chunk que algo mantém carregado de propósito nunca é abrandado, por mais longe que esteja. São os chunks que um carregador de chunks mantém, e o objetivo de manter um é precisamente que o que lá está continue a funcionar, pelo que uma quinta deixada a trabalhar enquanto o dono está noutro lado trabalha ao ritmo para que foi construída. Os chunks à volta do spawn de um mundo não são destes, uma vez que ninguém os pediu, por isso são abrandados como em qualquer outro sítio.

Um chunk inteiro é abrandado ou não é abrandado em conjunto, de modo que o que está lá dentro continua a comportar-se como deve: os itens caem na mesma pilha, um mob continua a seguir o que está ao lado. Cada jogador conta por si, por isso quem anda sozinho tem sempre um espaço sossegado à sua volta, onde quer que esteja. Algo montado, com nome, domado, preso por trela, a brilhar, impedido de desaparecer, sob um efeito ou que já esteja a perseguir um jogador é deixado em paz por mais longe que esteja, tal como todas as máquinas. Aplica-se a todos os mundos, incluindo os que um mod acrescenta.

### Acompanhar o trabalho dos chunks

*o que faz cada grupo*

Com `worldgenDebug` a `true`, uma linha a cada cem rondas diz como o mundo está a gastar o seu trabalho de chunks: quantos chunks foram criados de novo, quantos tiveram de ser recuperados depois de largados, quantos destes vieram do disco e não da fila ainda à espera de ser gravada, quantos ficheiros de região foram abertos e com que frequência foram todos fechados de uma vez, e o máximo de chunks retidos e de gravações pendentes em qualquer momento. Escreve-se para perceber se gerar terreno está a custar tempo na geração ou a ir buscar de novo o mesmo terreno, por isso vale a pena pô-la a `true` antes de uma grande pré-geração e a `false` depois.

Seguem-se mais três linhas: uma para a gravação de chunks de volta no armazenamento, uma para a sua iluminação e uma que divide a criação do próprio terreno no solo, no revestimento que o jogo lhe põe e no revestimento que cada mod lhe põe, com os cinco piores nomeados. Um mundo lento pode assim ser lido como quatro custos separados e não um só, e o mod responsável fica nomeado em vez de adivinhado.

### Criar terreno com antecedência

*o que faz cada grupo*

É grande o suficiente para ter uma secção própria, ver [Pré-geração](07-generating-the-world.md#pré-geração).

### Blocos à espera da sua vez

*o que faz cada grupo*

A água a espalhar-se, a lava a arrefecer e as colheitas a crescer são todos blocos à espera de algum tempo antes de fazerem alguma coisa, e o jogo guarda cada um deles num único monte. Cada vez que um chunk é gravado, percorre esse monte inteiro de ponta a ponta à procura dos poucos que lhe pertencem, pelo que quanto mais houver num mundo mais lenta fica cada gravação, quer o chunk que está a ser gravado tenha algum ou não. Ficam ordenados pelo chunk em que estão, e a ordenação é deitada fora e refeita assim que o monte muda ou a ronda avança, de modo que gravar um chunk só olha para os poucos que lhe dizem respeito.

### Mais espaço para os blocos num chunk

*o que faz cada grupo*

Um chunk é guardado em fatias, e cada fatia tem uma lista dos tipos de bloco que contém, a começar com espaço para dezasseis. Passar de dezasseis significa fazer uma lista maior e copiar para ela cada um dos quatro mil blocos da fatia, e depois outra vez aos trinta e dois, e outra vez aos sessenta e quatro. O terreno com alguns tipos de pedra e de minério passa por todos esses limites, pelo que isto é feito quatro vezes por causa de um pouco de espaço. Agora vai logo para o maior desses tamanhos à primeira vez que o espaço acaba, o que é uma cópia em vez de quatro e custa alguns quilobytes por uma fatia que é usada daí a momentos de qualquer forma.

### Preparar chunks para gravação

*o que faz cada grupo*

Antes de um chunk poder ser gravado, é convertido para a forma que vai para o disco, o que percorre cada um dos seus blocos e procura cada um numa tabela pelo nome. O terreno vem em longas sequências da mesma coisa, de modo que a mesma pesquisa é feita milhares de vezes para a mesma pedra, e a resposta à última é simplesmente guardada e reutilizada quando o bloco seguinte é igual. Não se pode desativar, porque não há nada a ponderar: a resposta é a mesma de qualquer forma.

### Gravar chunks

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "hurryWritesAbove": 100
  }
}
```

| Definição          | Tipo                   | Predefinição | O que faz                                                                                                                                                                                                                                   |
| ------------------ | ---------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hurryWritesAbove` | número inteiro, chunks | `100`        | Quantos chunks terminados podem estar à espera de ser gravados antes de o gravador deixar de descansar um centésimo de segundo após cada um e passar a gravar o mais depressa que consegue. `0` deixa-o sempre a descansar, como o jogo faz |

O jogo grava os chunks terminados numa thread própria, um de cada vez, descansando um centésimo de segundo após cada um. Isso limita-o a cerca de cem chunks por segundo, por mais rápido que seja o disco, o que é de sobra enquanto alguém joga e está longe de chegar quando se cria terreno em massa, pelo que os chunks por gravar se acumulam na memória. `hurryWritesAbove` indica quantos podem estar à espera antes de deixar de descansar e passar a gravar o mais depressa que consegue. `100` é a predefinição e corresponde ao ponto em que o próprio jogo começa a travar a geração; `0` deixa-o sempre a descansar, como o jogo faz. Nada muda enquanto o número em espera é pequeno, o que acontece em todos os momentos normais de jogo.

Cada vez que a limpeza corre, é escrita uma linha sobre ela em tempo real, a indicar que varredor correu, quanto tempo demorou, o que estava retido antes e depois, e quanto espaço o jogo tinha na altura. Se esse espaço mudar, é dito, porque o crescimento do espaço é em si o que causa as mais longas destas pausas: um jogo iniciado com menos espaço do que acaba por precisar vai parar para o aumentar, repetidamente, em momentos que nada têm que ver com o que está a fazer. Iniciá-lo com todo o espaço que lhe é permitido evita isso por completo.

Uma última linha indica quanta sucata de trabalho foi deitada fora desde a última vez, quanto tempo demorou a sua limpeza e quantas varreduras foram, e quanto do espaço que lhe é permitido o jogo está atualmente a reter. Criar terreno deita fora muita coisa por natureza, já que cada chunk é convertido em novos arrays antes de ser gravado, e essa limpeza acontece entre rondas e não durante elas, pelo que se manifesta como um soluço e não como tempo em qualquer das contagens acima.

### Chunks de spawn

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["0=64", "7=0"]
  }
}
```

| Definição          | Tipo                        | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------ | --------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawnChunkRadius` | número inteiro, blocos      | `128`        | A que distância do ponto de spawn de um mundo, em blocos, os chunks são mantidos carregados haja ou não alguém lá. B blocos mantêm `r = (B + 8) / 16` chunks em cada direção a partir do chunk de spawn, `(2r+1)²` no total, e o mundo prepara `(2r+9)²` chunks à volta dele ao iniciar. `128` é o que o jogo faz, com 289 mantidos e 625 preparados, e `0` não mantém nem prepara nenhum |
| `spawnChunkRadii`  | lista de `dimension=blocks` | nenhum       | Um raio para uma dimensão de cada vez, que substitui `spawnChunkRadius` para as dimensões indicadas                                                                                                                                                                                                                                                                                       |

O jogo mantém carregados os chunks à volta do ponto de spawn de um mundo haja ou não alguém lá, para que os mods tenham um sítio que está sempre a receber ticks. São 128 blocos em todas as direções, cerca de 289 chunks, e não é ajustável no jogo. `spawnChunkRadius` define essa distância. `128` é o que o jogo faz e é a predefinição, um número mais pequeno mantém uma âncora mais pequena, e `0` não mantém nenhuma, de modo que a área de spawn é descarregada como qualquer outra. `spawnChunkRadii` define um raio para uma dimensão de cada vez, escrito como `dimension=blocks`, um por linha, e substitui `spawnChunkRadius` para as dimensões indicadas.

Só uma dimensão que foi registada para manter o seu spawn o mantém, o que no próprio jogo é apenas a Superfície, o Nether e o End nunca o mantiveram, por isso definir isto para eles não altera nada. Uma dimensão que um mod acrescenta só mantém um se esse mod o pediu, e um mod que o fez traz muitas vezes um segundo conjunto de 289 chunks que um pacote nunca quis. Se um mundo se mantém carregado de todo é outra coisa, em que isto não toca: uma dimensão que um mod marcou como permanecendo carregada continua carregada com `0`, apenas deixa de manter chunks. A maioria dos mods que usam o spawn como âncora quer ali alguma coisa e não 289 chunks dele, por isso um número pequeno costuma mantê-los a funcionar enquanto um `0` não.

### Mundo vazio

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "voidWorld": true,
    "voidPlatformBlock": "minecraft:stone",
    "voidPlatformSize": 5,
    "voidPlatformHeight": 64,
    "voidWorldDimensions": [0],
    "voidWorldDimensionsAreBlacklist": false
  }
}
```

| Definição                         | Tipo                   | Predefinição      | O que faz                                                                                                                                                                          |
| --------------------------------- | ---------------------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `voidWorld`                       | booleano               | `false`           | `true`: gera um mundo vazio com uma plataforma no ponto de spawn, e impede mobs, animais, estruturas e tudo o que um mod geraria ali. `false`: o mundo é gerado como habitualmente |
| `voidPlatformBlock`               | bloco                  | `minecraft:stone` | De que é feita a plataforma                                                                                                                                                        |
| `voidPlatformSize`                | número inteiro, blocos | `9`               | Que largura tem a plataforma, arredondada para baixo para um número ímpar de modo a ficar centrada no spawn                                                                        |
| `voidPlatformHeight`              | número inteiro         | `64`              | A que altura acima do fundo do mundo fica a plataforma                                                                                                                             |
| `voidWorldDimensions`             | lista de inteiros      | `0`, a Superfície | Que dimensões são esvaziadas. Só a Superfície recebe uma plataforma                                                                                                                |
| `voidWorldDimensionsAreBlacklist` | booleano               | `false`           | `true`: as dimensões listadas são as que ficam em paz. `false`: só são afetadas as dimensões listadas                                                                              |

`voidWorld` gera um mundo vazio com uma plataforma no ponto de spawn, e impede mobs, animais, estruturas e tudo o que um mod geraria ali. O bloco, o tamanho e a altura da plataforma são `voidPlatformBlock`, `voidPlatformSize` e `voidPlatformHeight`; o tamanho é arredondado para baixo para um número ímpar de blocos, de modo que a plataforma fica centrada no spawn. `voidWorldDimensions` escolhe que mundos são esvaziados, só a Superfície por predefinição, e `voidWorldDimensionsAreBlacklist` transforma essa lista na dos que são deixados em paz. O Nether e o End são esvaziados da mesma forma que a Superfície, quer sejam os que esta versão constrói quer aqueles por que um mod os substituiu. Só a Superfície recebe uma plataforma, por isso um caminho para um Nether ou End esvaziado é algo que um pacote fornece por si. Um End esvaziado também não tem dragão, nem cristais, nem fonte de rocha-mãe, uma vez que o combate que os constrói não é iniciado.

### O dragão

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| Definição     | Tipo     | Predefinição | O que faz                                                                                                                                                                                                                    |
| ------------- | -------- | ------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dragonFight` | booleano | `true`       | `true`: tudo isto acontece de todo: o dragão, a sua barra, os cristais, a fonte em que ele está, e o renascimento que um jogador iniciaria com cristais do End. Pertence ao grupo `structures`. `false`: nada disto acontece |

`dragonFight` pertence ao grupo `structures` e decide se tudo isto acontece de todo: o dragão, a sua barra, os cristais, a fonte em que ele está, e o renascimento que um jogador iniciaria com cristais do End. Um End esvaziado deixa-o de fora a menos que um pacote o peça, e um End normal tem-no a menos que um pacote diga o contrário, por isso vale a pena definir `dragonFight` nos dois sentidos.

### Terreno

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldType": "biomesop",
    "worldTypeExceptions": ["flat", "debug_all_block_states"],
    "worldSeed": "Hollow Ridge",
    "generatorOptions": "3;minecraft:bedrock,59*minecraft:stone,3*minecraft:dirt,minecraft:grass;1",
    "terrainWorldTypes": ["default", "customized"],
    "terrainWorldTypesAreBlacklist": false
  }
}
```

| Definição                       | Tipo                    | Predefinição                     | O que faz                                                                                                                                                                                                                                                                                                                                                                                                             |
| ------------------------------- | ----------------------- | -------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldType`                     | texto                   | vazio                            | O tipo de mundo com que todos os mundos novos são criados, seja qual for o escolhido no ecrã onde foram criados: `default`, `largebiomes`, `amplified`, `customized`, ou um que um mod acrescente. Um servidor dedicado escreve-o em `server.properties` como `level-type` antes de os mundos carregarem, a menos que `level-type` já indique um dos `worldTypeExceptions`. Vazio deixa a escolha a quem cria o mundo |
| `worldTypeExceptions`           | lista de tipos de mundo | `flat`, `debug_all_block_states` | As escolhas que `worldType` deixa de pé                                                                                                                                                                                                                                                                                                                                                                               |
| `worldSeed`                     | texto                   | vazio                            | A semente com que todos os mundos novos são criados, escrita da forma como seria digitada: um número é usado tal como está, e qualquer outra coisa é convertida num número como o jogo faz. Um servidor dedicado escreve-a em `server.properties` como `level-seed` antes de os mundos carregarem                                                                                                                     |
| `terrainWorldTypes`             | lista de tipos de mundo | nenhum                           | A que tipos de mundo as definições de terreno são dadas de todo. Vazio significa todos                                                                                                                                                                                                                                                                                                                                |
| `terrainWorldTypesAreBlacklist` | booleano                | `false`                          | `true`: os tipos de mundo listados são os deixados em paz. `false`: aplica-se só aos tipos de mundo listados                                                                                                                                                                                                                                                                                                          |

`worldType` decide que tipo de mundo é um mundo novo, seja qual for o escolhido no ecrã onde foi criado, `default`, `largebiomes`, `amplified`, `customized`, ou um que um mod acrescente, como `biomesop` ou `realistic`. Um pacote construído em torno de um tipo de mundo indica-o aqui e todos os mundos novos são criados assim. Vazio, a predefinição, deixa a escolha a quem está a criar o mundo. Um mundo que já existe mantém o tipo com que foi criado, e um nome que nada fornece é registado e ignorado. `worldTypeExceptions` indica as escolhas que ficam de pé, o plano e o mundo de depuração para começar, já que um pacote que quer um único tipo de mundo raramente pretende tirar o superplano a quem está a testar, e a quem cria um mundo é dito no chat, uma vez lá dentro, que o pacote escolheu o seu tipo. Essa mensagem cabe à config decidir com `tellWorldType`, não a um pacote, de modo que quem joga a pode desativar por si e nenhum pacote a pode voltar a ativar. As definições com que o mundo foi criado são descartadas quando o tipo é alterado, uma vez que foram escritas para o tipo que foi escolhido.

`worldSeed` decide a semente com que todos os mundos novos são criados, seja qual for a digitada no ecrã onde foi criado. Escreve-se da mesma forma que seria digitada: um número é usado tal como está, e qualquer outra coisa é convertida num número como o jogo converte uma palavra, pelo que `Hollow Ridge` e `-4172144997902289642` são ambos permitidos e dão sempre o mesmo mundo. Vazio, a predefinição, deixa a escolha a quem está a criar o mundo. Um mundo que já existe mantém a semente com que foi criado, de modo que isto só decide o que um novo recebe. Um pacote construído em torno de um mapa indica aqui a sua semente e todos os mundos criados com esse pacote são esse mapa.

`generatorOptions` molda a própria Superfície, nível do mar, oceanos de lava e todos os ruídos do terreno, no mesmo formato que o tipo de mundo customized escreve. É aplicado a um mundo quando este é criado e nunca depois, por isso um mundo que já existe fica exatamente como estava. Um mundo que já traga opções próprias mantém-nas, e o registo indica o texto que usou. Um servidor dedicado escreve-as em `server.properties` como `generator-settings` antes de os mundos carregarem.

Um tipo de mundo que traz as suas próprias definições e nunca olha para as do mundo, como o realistic do Quark, recebe as definições do pacote fundidas com as suas, de modo que a forma para que foi construído se mantém, a menos que um pacote peça outra coisa.

`terrainWorldTypes` indica os tipos de mundo a que as definições são dadas de todo, `default`, `customized`, `biomesop`, `realistic` e assim por diante, e `terrainWorldTypesAreBlacklist` transforma isso na lista dos que são deixados em paz. Vazio, a predefinição, significa todos os tipos de mundo. Um pacote que molda o mundo normal mas quer um tipo de mundo de um mod deixado exatamente como esse mod o fez indica-o aqui e fica despachado: nada é fundido, nada é entregue, e o ecrã de personalização do próprio mod continua aberto. Os nomes são comparados com o tipo de mundo com que um mundo foi criado, pelo que indicar um que nada aqui fornece simplesmente nunca corresponde e não custa nada.

Tudo o que se segue sobre o Biomes O' Plenty só acontece quando esse mod está instalado, uma vez que o trabalho é feito por compatibilidade que só é carregada quando ele está presente. Sem ele não há tipo de mundo `biomesop` para escolher, e um pacote que indique um fica com o tipo de mundo com que o mundo foi realmente criado.

Num mundo do Biomes O' Plenty as mesmas definições são convertidas nas palavras que esse mod lê, para que um pacote não precise de uma segunda cópia delas. `biomeSize` torna-se um dos seus cinco tamanhos, as definições de ruído e de escala passam tal como estão, e tudo o que nunca lê é deixado de fora com uma linha no registo a dizê-lo. Esse mod lê muito menos do que o tipo de mundo customized, e nunca lê das suas definições o nível do mar, as cavernas, os lagos nem os interruptores de estruturas, pelo que estes lhe são entregues diretamente, e um pacote define-os da mesma forma que o faria para qualquer outro tipo de mundo.

Há duas coisas que ele decide por si. Os rios saem das suas próprias camadas e não têm definição, por isso `riverSize` não significa nada ali. E o sítio onde os oceanos, as montanhas e as regiões ficam de facto também são as suas camadas, acessíveis apenas através de `landScheme`, `tempScheme`, `rainScheme` e `biomeSize`, de modo que um pacote molda esse mundo nos termos desse mod e não nos do tipo de mundo customized. Um mundo de um único bioma continua a ser algo que um pacote pode fazer: bloquear todos os biomas e indicar o pretendido como `default` do modelo, o que funciona da mesma forma no seu tipo de mundo como em qualquer outro.

Tudo o resto que um pacote faz, bloquear biomas e minérios, substituir blocos, rocha-mãe plana, colocação de estruturas, a sua própria worldgen, nunca passou por esse texto, e funciona da mesma forma em qualquer tipo de mundo.

#### As chaves de generatorOptions

*todas as chaves e a sua predefinição*

`generatorOptions` para a Superfície é um objeto JSON escrito como um texto com escapes. Uma chave que omite mantém a predefinição listada aqui. Aplica-se ao tipo de terreno `overworld` de uma dimensão e ao tipo de mundo `customized`, e uma predefinição de superplano mantém o seu próprio formato, que esta tabela não cobre.

```json
{
  "settings": {
    "worldType": "customized",
    "generatorOptions": "{\"seaLevel\":40,\"oceanFluid\":\"mypack:molten_ruby\"}"
  }
}
```

As mesmas chaves escritas em JSON simples, cada uma com o seu valor predefinido:

```json
{
  "coordinateScale": 684.412,
  "heightScale": 684.412,
  "upperLimitScale": 512.0,
  "lowerLimitScale": 512.0,
  "depthNoiseScaleX": 200.0,
  "depthNoiseScaleZ": 200.0,
  "depthNoiseScaleExponent": 0.5,
  "mainNoiseScaleX": 80.0,
  "mainNoiseScaleY": 160.0,
  "mainNoiseScaleZ": 80.0,
  "baseSize": 8.5,
  "stretchY": 12.0,
  "seaLevel": 63,
  "useLavaOceans": false,
  "oceanFluid": "",
  "useWaterLakes": true,
  "waterLakeChance": 4,
  "useLavaLakes": true,
  "lavaLakeChance": 80,
  "useCaves": true,
  "useRavines": true,
  "useDungeons": true,
  "dungeonChance": 8,
  "useStrongholds": true,
  "useVillages": true,
  "useMineShafts": true,
  "useTemples": true,
  "useMonuments": true,
  "useMansions": true,
  "biomeDepthWeight": 1.0,
  "biomeDepthOffset": 0.0,
  "biomeScaleWeight": 1.0,
  "biomeScaleOffset": 0.0,
  "fixedBiome": -1,
  "biomeSize": 4,
  "riverSize": 4,
  "dirtSize": 33,
  "dirtCount": 10,
  "dirtMinHeight": 0,
  "dirtMaxHeight": 256,
  "gravelSize": 33,
  "gravelCount": 8,
  "gravelMinHeight": 0,
  "gravelMaxHeight": 256,
  "graniteSize": 33,
  "graniteCount": 10,
  "graniteMinHeight": 0,
  "graniteMaxHeight": 80,
  "dioriteSize": 33,
  "dioriteCount": 10,
  "dioriteMinHeight": 0,
  "dioriteMaxHeight": 80,
  "andesiteSize": 33,
  "andesiteCount": 10,
  "andesiteMinHeight": 0,
  "andesiteMaxHeight": 80,
  "coalSize": 17,
  "coalCount": 20,
  "coalMinHeight": 0,
  "coalMaxHeight": 128,
  "ironSize": 9,
  "ironCount": 20,
  "ironMinHeight": 0,
  "ironMaxHeight": 64,
  "goldSize": 9,
  "goldCount": 2,
  "goldMinHeight": 0,
  "goldMaxHeight": 32,
  "redstoneSize": 8,
  "redstoneCount": 8,
  "redstoneMinHeight": 0,
  "redstoneMaxHeight": 16,
  "diamondSize": 8,
  "diamondCount": 1,
  "diamondMinHeight": 0,
  "diamondMaxHeight": 16,
  "lapisSize": 7,
  "lapisCount": 1,
  "lapisCenterHeight": 16,
  "lapisSpread": 16
}
```

| Chave                     | Tipo           | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------------------- | -------------- | ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `coordinateScale`         | número decimal | `684.412`    | Escala horizontal do ruído principal do terreno                                                                                                                                                                                                                                                                                                                                                                |
| `heightScale`             | número decimal | `684.412`    | Escala vertical do ruído principal do terreno                                                                                                                                                                                                                                                                                                                                                                  |
| `upperLimitScale`         | número decimal | `512.0`      | Escala do ruído que limita o terreno por cima                                                                                                                                                                                                                                                                                                                                                                  |
| `lowerLimitScale`         | número decimal | `512.0`      | Escala do ruído que limita o terreno por baixo                                                                                                                                                                                                                                                                                                                                                                 |
| `depthNoiseScaleX`        | número decimal | `200.0`      | Escala do ruído de profundidade ao longo de x                                                                                                                                                                                                                                                                                                                                                                  |
| `depthNoiseScaleZ`        | número decimal | `200.0`      | Escala do ruído de profundidade ao longo de z                                                                                                                                                                                                                                                                                                                                                                  |
| `depthNoiseScaleExponent` | número decimal | `0.5`        | Não tem efeito: o ruído de profundidade do jogo ignora-o, pelo que alterá-lo não muda nada. Mantido para que uma string de mundo personalizada que o inclua seja lida tal como está escrita                                                                                                                                                                                                                    |
| `mainNoiseScaleX`         | número decimal | `80.0`       | Quanto o ruído principal é esticado ao longo de x                                                                                                                                                                                                                                                                                                                                                              |
| `mainNoiseScaleY`         | número decimal | `160.0`      | Quanto o ruído principal é esticado ao longo de y                                                                                                                                                                                                                                                                                                                                                              |
| `mainNoiseScaleZ`         | número decimal | `80.0`       | Quanto o ruído principal é esticado ao longo de z                                                                                                                                                                                                                                                                                                                                                              |
| `baseSize`                | número decimal | `8.5`        | Altura base do terreno                                                                                                                                                                                                                                                                                                                                                                                         |
| `stretchY`                | número decimal | `12.0`       | Quanto o terreno é esticado na vertical                                                                                                                                                                                                                                                                                                                                                                        |
| `seaLevel`                | número inteiro | `63`         | O nível y até onde os oceanos se enchem                                                                                                                                                                                                                                                                                                                                                                        |
| `useLavaOceans`           | booleano       | `false`      | `true`: enche os oceanos de lava em vez de água. `false`: os oceanos enchem-se de água                                                                                                                                                                                                                                                                                                                         |
| `oceanFluid`              | texto          | vazio        | O fluido de que são feitos os oceanos, os rios e o enchimento abaixo do nível do mar: qualquer id de fluido, como `minecraft:lava` ou um fluido de um pacote como `mypack:molten_ruby`; precisa de um bloco de fluido. Vazio usa água, ou lava quando `useLavaOceans` é true; esta chave tem prioridade sobre `useLavaOceans`. Um fluido que não está carregado fica registado no log e `useLavaOceans` decide |
| `useWaterLakes`           | booleano       | `true`       | `true`: os lagos de água são gerados. `false`: não são gerados                                                                                                                                                                                                                                                                                                                                                 |
| `waterLakeChance`         | número inteiro | `4`          | Probabilidade de lagos de água, um em tantos; mais alto é mais raro                                                                                                                                                                                                                                                                                                                                            |
| `useLavaLakes`            | booleano       | `true`       | `true`: os lagos de lava são gerados. `false`: não são gerados                                                                                                                                                                                                                                                                                                                                                 |
| `lavaLakeChance`          | número inteiro | `80`         | Probabilidade de lagos de lava, um em tantos; mais alto é mais raro                                                                                                                                                                                                                                                                                                                                            |
| `useCaves`                | booleano       | `true`       | `true`: as cavernas são geradas. `false`: não são geradas                                                                                                                                                                                                                                                                                                                                                      |
| `useRavines`              | booleano       | `true`       | `true`: os desfiladeiros são gerados. `false`: não são gerados                                                                                                                                                                                                                                                                                                                                                 |
| `useDungeons`             | booleano       | `true`       | `true`: as masmorras são geradas. `false`: não são geradas                                                                                                                                                                                                                                                                                                                                                     |
| `dungeonChance`           | número inteiro | `8`          | Tentativas de masmorra por chunk                                                                                                                                                                                                                                                                                                                                                                               |
| `useStrongholds`          | booleano       | `true`       | `true`: as fortalezas são geradas. `false`: não são geradas                                                                                                                                                                                                                                                                                                                                                    |
| `useVillages`             | booleano       | `true`       | `true`: as aldeias são geradas. `false`: não são geradas                                                                                                                                                                                                                                                                                                                                                       |
| `useMineShafts`           | booleano       | `true`       | `true`: as minas abandonadas são geradas. `false`: não são geradas                                                                                                                                                                                                                                                                                                                                             |
| `useTemples`              | booleano       | `true`       | `true`: os templos, iglus e cabanas de bruxa são gerados. `false`: não são gerados                                                                                                                                                                                                                                                                                                                             |
| `useMonuments`            | booleano       | `true`       | `true`: os monumentos oceânicos são gerados. `false`: não são gerados                                                                                                                                                                                                                                                                                                                                          |
| `useMansions`             | booleano       | `true`       | `true`: as mansões da floresta são geradas. `false`: não são geradas                                                                                                                                                                                                                                                                                                                                           |
| `biomeDepthWeight`        | número decimal | `1.0`        | Peso da altura base própria de cada bioma                                                                                                                                                                                                                                                                                                                                                                      |
| `biomeDepthOffset`        | número decimal | `0.0`        | Desvio somado à altura base de todos os biomas                                                                                                                                                                                                                                                                                                                                                                 |
| `biomeScaleWeight`        | número decimal | `1.0`        | Peso da variação de altura própria de cada bioma                                                                                                                                                                                                                                                                                                                                                               |
| `biomeScaleOffset`        | número decimal | `0.0`        | Desvio somado à variação de altura de todos os biomas                                                                                                                                                                                                                                                                                                                                                          |
| `fixedBiome`              | número inteiro | `-1`         | O id numérico do bioma que todas as colunas recebem; -1 significa nenhum                                                                                                                                                                                                                                                                                                                                       |
| `biomeSize`               | número inteiro | `4`          | Tamanho do bioma em passos de zoom, 4 normalmente e 6 para biomas grandes                                                                                                                                                                                                                                                                                                                                      |
| `riverSize`               | número inteiro | `4`          | Tamanho dos rios em passos de zoom                                                                                                                                                                                                                                                                                                                                                                             |
| `dirtSize`                | número inteiro | `33`         | Terra: tamanho do filão em blocos                                                                                                                                                                                                                                                                                                                                                                              |
| `dirtCount`               | número inteiro | `10`         | Terra: filões por chunk                                                                                                                                                                                                                                                                                                                                                                                        |
| `dirtMinHeight`           | número inteiro | `0`          | Terra: nível y mais baixo                                                                                                                                                                                                                                                                                                                                                                                      |
| `dirtMaxHeight`           | número inteiro | `256`        | Terra: nível y mais alto                                                                                                                                                                                                                                                                                                                                                                                       |
| `gravelSize`              | número inteiro | `33`         | Gravilha: tamanho do filão em blocos                                                                                                                                                                                                                                                                                                                                                                           |
| `gravelCount`             | número inteiro | `8`          | Gravilha: filões por chunk                                                                                                                                                                                                                                                                                                                                                                                     |
| `gravelMinHeight`         | número inteiro | `0`          | Gravilha: nível y mais baixo                                                                                                                                                                                                                                                                                                                                                                                   |
| `gravelMaxHeight`         | número inteiro | `256`        | Gravilha: nível y mais alto                                                                                                                                                                                                                                                                                                                                                                                    |
| `graniteSize`             | número inteiro | `33`         | Granito: tamanho do filão em blocos                                                                                                                                                                                                                                                                                                                                                                            |
| `graniteCount`            | número inteiro | `10`         | Granito: filões por chunk                                                                                                                                                                                                                                                                                                                                                                                      |
| `graniteMinHeight`        | número inteiro | `0`          | Granito: nível y mais baixo                                                                                                                                                                                                                                                                                                                                                                                    |
| `graniteMaxHeight`        | número inteiro | `80`         | Granito: nível y mais alto                                                                                                                                                                                                                                                                                                                                                                                     |
| `dioriteSize`             | número inteiro | `33`         | Diorito: tamanho do filão em blocos                                                                                                                                                                                                                                                                                                                                                                            |
| `dioriteCount`            | número inteiro | `10`         | Diorito: filões por chunk                                                                                                                                                                                                                                                                                                                                                                                      |
| `dioriteMinHeight`        | número inteiro | `0`          | Diorito: nível y mais baixo                                                                                                                                                                                                                                                                                                                                                                                    |
| `dioriteMaxHeight`        | número inteiro | `80`         | Diorito: nível y mais alto                                                                                                                                                                                                                                                                                                                                                                                     |
| `andesiteSize`            | número inteiro | `33`         | Andesito: tamanho do filão em blocos                                                                                                                                                                                                                                                                                                                                                                           |
| `andesiteCount`           | número inteiro | `10`         | Andesito: filões por chunk                                                                                                                                                                                                                                                                                                                                                                                     |
| `andesiteMinHeight`       | número inteiro | `0`          | Andesito: nível y mais baixo                                                                                                                                                                                                                                                                                                                                                                                   |
| `andesiteMaxHeight`       | número inteiro | `80`         | Andesito: nível y mais alto                                                                                                                                                                                                                                                                                                                                                                                    |
| `coalSize`                | número inteiro | `17`         | Carvão: tamanho do filão em blocos                                                                                                                                                                                                                                                                                                                                                                             |
| `coalCount`               | número inteiro | `20`         | Carvão: filões por chunk                                                                                                                                                                                                                                                                                                                                                                                       |
| `coalMinHeight`           | número inteiro | `0`          | Carvão: nível y mais baixo                                                                                                                                                                                                                                                                                                                                                                                     |
| `coalMaxHeight`           | número inteiro | `128`        | Carvão: nível y mais alto                                                                                                                                                                                                                                                                                                                                                                                      |
| `ironSize`                | número inteiro | `9`          | Ferro: tamanho do filão em blocos                                                                                                                                                                                                                                                                                                                                                                              |
| `ironCount`               | número inteiro | `20`         | Ferro: filões por chunk                                                                                                                                                                                                                                                                                                                                                                                        |
| `ironMinHeight`           | número inteiro | `0`          | Ferro: nível y mais baixo                                                                                                                                                                                                                                                                                                                                                                                      |
| `ironMaxHeight`           | número inteiro | `64`         | Ferro: nível y mais alto                                                                                                                                                                                                                                                                                                                                                                                       |
| `goldSize`                | número inteiro | `9`          | Ouro: tamanho do filão em blocos                                                                                                                                                                                                                                                                                                                                                                               |
| `goldCount`               | número inteiro | `2`          | Ouro: filões por chunk                                                                                                                                                                                                                                                                                                                                                                                         |
| `goldMinHeight`           | número inteiro | `0`          | Ouro: nível y mais baixo                                                                                                                                                                                                                                                                                                                                                                                       |
| `goldMaxHeight`           | número inteiro | `32`         | Ouro: nível y mais alto                                                                                                                                                                                                                                                                                                                                                                                        |
| `redstoneSize`            | número inteiro | `8`          | Redstone: tamanho do filão em blocos                                                                                                                                                                                                                                                                                                                                                                           |
| `redstoneCount`           | número inteiro | `8`          | Redstone: filões por chunk                                                                                                                                                                                                                                                                                                                                                                                     |
| `redstoneMinHeight`       | número inteiro | `0`          | Redstone: nível y mais baixo                                                                                                                                                                                                                                                                                                                                                                                   |
| `redstoneMaxHeight`       | número inteiro | `16`         | Redstone: nível y mais alto                                                                                                                                                                                                                                                                                                                                                                                    |
| `diamondSize`             | número inteiro | `8`          | Diamante: tamanho do filão em blocos                                                                                                                                                                                                                                                                                                                                                                           |
| `diamondCount`            | número inteiro | `1`          | Diamante: filões por chunk                                                                                                                                                                                                                                                                                                                                                                                     |
| `diamondMinHeight`        | número inteiro | `0`          | Diamante: nível y mais baixo                                                                                                                                                                                                                                                                                                                                                                                   |
| `diamondMaxHeight`        | número inteiro | `16`         | Diamante: nível y mais alto                                                                                                                                                                                                                                                                                                                                                                                    |
| `lapisSize`               | número inteiro | `7`          | Lápis-lazúli: tamanho do filão em blocos                                                                                                                                                                                                                                                                                                                                                                       |
| `lapisCount`              | número inteiro | `1`          | Lápis-lazúli: filões por chunk                                                                                                                                                                                                                                                                                                                                                                                 |
| `lapisCenterHeight`       | número inteiro | `16`         | O nível y em que os filões de lápis-lazúli se centram                                                                                                                                                                                                                                                                                                                                                          |
| `lapisSpread`             | número inteiro | `16`         | Quanto acima e abaixo do centro os filões de lápis-lazúli se espalham                                                                                                                                                                                                                                                                                                                                          |

### Servidor

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGameMode": "creative",
    "worldDifficulty": ["normal", "-1=hard"],
    "worldLanCommands": false,
    "worldForceGameMode": true,
    "worldPvp": false,
    "worldFlight": true,
    "worldSpawnProtection": 0,
    "worldNether": false,
    "worldCommandBlocks": true,
    "worldIdleTimeout": 30,
    "worldMotd": "Ruby World",
    "worldMaxSize": 10000,
    "worldStructures": true,
    "worldSpawnMonsters": true,
    "worldSpawnAnimals": true,
    "worldSpawnNpcs": false,
    "worldViewDistance": 12,
    "worldBuildHeight": 256
  }
}
```

`control.server` decide este grupo: as linhas de `server.properties` que um pacote pode definir, com o modo de jogo, a dificuldade e os comandos num mundo aberto à LAN. Num servidor dedicado, todos os valores que um pacote define aqui são escritos em `server.properties` quando o servidor arranca, de modo que o ficheiro indica o que está em vigor, e os que o servidor já leu também lhe são aplicados. Um mundo de um jogador recebe o que um servidor integrado tem, como cada linha indica. Vazio, ou `-1` para um número, deixa o valor do próprio servidor, e com `control.server` em `off` todas as linhas ficam como o servidor as tem.

| Definição              | Tipo                                                           | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ---------------------- | -------------------------------------------------------------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldGameMode`        | `survival`, `hardcore`, `creative`, `adventure` ou `spectator` | vazio        | O modo em que cada mundo novo é iniciado, aplicado apenas na criação em modo de um jogador. Um servidor dedicado coloca todos os mundos no modo do seu `server.properties` a cada arranque, pelo que aí o modo do pacote é escrito em `server.properties` (`gamemode` e `hardcore`) antes de os mundos carregarem. `hardcore` é sobrevivência mais a marca de hardcore de todo o mundo guardado, e `creative` também ativa os truques |
| `worldLanCommands`     | booleano                                                       | `true`       | `true`: um jogador que abre um mundo de um jogador à LAN pode ativar os comandos para todos os que entram. `false`: põe a cinzento o botão Permitir truques do ecrã Abrir à LAN e mantém-no em `false`, e o mundo é aberto sem comandos seja como for que o peçam, `/publish` incluído                                                                                                                                                |
| `worldDifficulty`      | lista                                                          | nenhum       | Bloqueia a dificuldade em `peaceful`, `easy`, `normal` ou `hard`. Uma dificuldade sozinha abrange todas as dimensões, e uma linha `dimension=difficulty` substitui-a para essa. Um servidor dedicado escreve a dificuldade da Superfície em `server.properties` como `difficulty`                                                                                                                                                     |
| `worldForceGameMode`   | booleano                                                       | vazio        | `true`: um jogador que entra é recolocado no modo de jogo do servidor de cada vez, a linha `force-gamemode`. Um mundo de um jogador aberto à LAN também a aceita. `false`: um jogador que entra não é recolocado no modo de jogo do servidor                                                                                                                                                                                          |
| `worldPvp`             | booleano                                                       | vazio        | `true`: os jogadores se podem magoar uns aos outros, a linha `pvp`. Um mundo de um jogador também a aceita. `false`: não se podem magoar                                                                                                                                                                                                                                                                                              |
| `worldFlight`          | booleano                                                       | vazio        | `true`: um jogador que voa em sobrevivência é deixado em paz em vez de expulso, a linha `allow-flight`. Um mundo de um jogador também a aceita. `false`: um jogador que voa em sobrevivência é expulso                                                                                                                                                                                                                                |
| `worldSpawnProtection` | número inteiro, -1 ou mais                                     | `-1`         | Em quantos blocos à volta do ponto de spawn só os operadores podem construir, a linha `spawn-protection`, 0 para nenhum. Só um servidor dedicado protege o seu spawn                                                                                                                                                                                                                                                                  |
| `worldNether`          | booleano                                                       | vazio        | `true`: o Nether pode ser acedido, a linha `allow-nether`. `false`: fecha-o também num mundo de um jogador                                                                                                                                                                                                                                                                                                                            |
| `worldCommandBlocks`   | booleano                                                       | vazio        | `true`: os blocos de comandos funcionam, a linha `enable-command-block`. Um mundo de um jogador já os executa, e `false` desliga-os também aí                                                                                                                                                                                                                                                                                         |
| `worldIdleTimeout`     | número inteiro, -1 ou mais                                     | `-1`         | Quantos minutos um jogador pode ficar inativo antes de ser expulso, a linha `player-idle-timeout`, 0 para nunca. Um mundo de um jogador também a aceita                                                                                                                                                                                                                                                                               |
| `worldMotd`            | texto                                                          | vazio        | A linha mostrada sob o nome do servidor na lista de servidores, a linha `motd`. Um mundo de um jogador aberto à LAN mostra-a no lugar do dono e do nome do mundo                                                                                                                                                                                                                                                                      |
| `worldMaxSize`         | número inteiro, -1 a 29999984                                  | `-1`         | O mais longe, em blocos a partir do centro, que a fronteira de um mundo pode alguma vez chegar, a linha `max-world-size`. Um mundo de um jogador também a aceita                                                                                                                                                                                                                                                                      |
| `worldStructures`      | booleano                                                       | vazio        | `true`: um mundo novo gera estruturas, a linha `generate-structures` e a escolha Gerar Estruturas no ecrã do mundo. Só é aplicado a um mundo quando é criado. `false`: um mundo novo não gera estruturas                                                                                                                                                                                                                              |
| `worldSpawnMonsters`   | booleano                                                       | vazio        | `true`: os mobs hostis fazem spawn, a linha `spawn-monsters`. `false`: pára-os também num mundo de um jogador                                                                                                                                                                                                                                                                                                                         |
| `worldSpawnAnimals`    | booleano                                                       | vazio        | `true`: os animais fazem spawn, a linha `spawn-animals`. `false`: pára-os também num mundo de um jogador                                                                                                                                                                                                                                                                                                                              |
| `worldSpawnNpcs`       | booleano                                                       | vazio        | `true`: os aldeões fazem spawn, a linha `spawn-npcs`. `false`: pára-os também num mundo de um jogador                                                                                                                                                                                                                                                                                                                                 |
| `worldViewDistance`    | número inteiro, -1 a 32                                        | `-1`         | Quantos chunks à volta um servidor dedicado envia o mundo a cada jogador, a linha `view-distance`. Um mundo de um jogador segue antes a distância de renderização                                                                                                                                                                                                                                                                     |
| `worldBuildHeight`     | número inteiro, -1 a 256                                       | `-1`         | O y mais alto em que um bloco pode ser colocado, a linha `max-build-height`, arredondado para um múltiplo de 16 entre 64 e 256. Um mundo de um jogador também a aceita                                                                                                                                                                                                                                                                |

**`worldGameMode`** (grupo `server`): `survival`, `hardcore`, `creative`, `adventure` ou `spectator`. Aplicado apenas na criação do mundo; os mundos existentes não são tocados, e alterar o modo mais tarde é deixado em paz. `hardcore` é sobrevivência mais a marca de hardcore de todo o mundo guardado do vanilla; `creative` também ativa os truques, como faria a caixa de seleção do ecrã de criação. O ecrã de criação abre com o modo (e a semente do pacote) pré-selecionados; um jogador pode alterá-lo aí, mas o pacote repõe-no na criação. `adventure` e `spectator` não são oferecidos nesse ecrã e são aplicados quando o mundo é criado.

**`worldLanCommands`** (grupo `server`): `true` (predefinição) deixa o ecrã Abrir à LAN como o vanilla o tem. `false` desativa o seu botão Permitir truques e mantém-no desligado, de modo que um jogador que abre o mundo à LAN não pode dar comandos a todos os que entram. O mundo é aberto sem comandos também no lado do servidor, seja o que for que os peça, `/publish` incluído. Só rege a abertura à LAN; um servidor dedicado não é afetado.

**`worldDifficulty`** (grupo `server`): `peaceful`, `easy`, `normal` ou `hard`. Um valor sozinho abrange todas as dimensões; as linhas `dimension=difficulty` (`-1=hard`) substituem por dimensão. O bloqueio mantém-se perante o menu de pausa. Vazio (predefinição) deixa a dificuldade ao jogador.

### Registo

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "logBlockedOres": true,
    "logBlockedBiomes": true,
    "logBlockedGenerators": true,
    "logBlockedRecipes": true,
    "logBlockReplacements": true
  }
}
```

| Definição              | Tipo     | Predefinição | O que faz                                                                                                                  |
| ---------------------- | -------- | ------------ | -------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedOres`       | booleano | `true`       | `true`: regista, da primeira vez, cada mod e tipo de minério que é barrado. `false`: nada é registado                      |
| `logBlockedBiomes`     | booleano | `true`       | `true`: regista uma contagem por mod dos biomas que foram bloqueados. `false`: nada é registado                            |
| `logBlockedGenerators` | booleano | `true`       | `true`: regista a primeira vez que cada mod e gerador é bloqueado. `false`: nada é registado                               |
| `logBlockedRecipes`    | booleano | `true`       | `true`: regista uma contagem por mod do que foi bloqueado. `false`: não se regista nada                                    |
| `logBlockReplacements` | booleano | `true`       | `true`: regista da primeira vez cada substituição feita, e um total quando um mundo se atualiza. `false`: nada é registado |

`logBlockedOres`, `logBlockedBiomes`, `logBlockedRecipes` e `logBlockReplacements` registam cada um a primeira vez que algo é recusado, para poderes ver o que uma regra de bloqueio realmente apanhou em vez de adivinhares pelo que falta. São a primeira coisa a ativar quando uma regra parece não fazer nada, ou fazer de mais.

Os operadores são avisados no chat quando um pacote regista erros. A configuração do mod pode também fazer com que sejam avisados dos avisos:

| Opção             | Categoria | Predefinição | O que faz                                                                                                                                                                |
| ----------------- | --------- | ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `tellOpsWarnings` | `packs`   | `false`      | `true`: os operadores também são avisados, uma vez, de quais pacotes registaram avisos, ao entrarem ou assim que o aviso é registado. `false`: são avisados só dos erros |

### Receitas

*o que faz cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "blockRecipes": true,
    "recipeWhitelist": ["minecraft", "mypack"],
    "blockedRecipeMods": ["tconstruct"],
    "blockFurnaceRecipes": true,
    "furnaceWhitelist": ["minecraft", "mypack"],
    "blockedFurnaceMods": ["tconstruct"],
    "recipeMatch": "recipe"
  }
}
```

| Definição             | Tipo                         | Predefinição | O que faz                                                                                                                                                                                                                                                                                                                                                                                             |
| --------------------- | ---------------------------- | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockRecipes`        | booleano                     | `false`      | `true`: remove todas as receitas de fabrico exceto as dos mods em `recipeWhitelist`. A whitelist só tem `minecraft` por predefinição, por isso as receitas do vanilla ficam e as de todos os outros mods saem; lista o namespace do teu próprio pacote para manter as suas receitas. As adições do CraftTweaker e do GroovyScript sobrevivem sempre. `false`: as receitas de fabrico ficam como estão |
| `recipeWhitelist`     | lista de ids de mods         | `minecraft`  | Os mods cujas receitas de fabrico sobrevivem                                                                                                                                                                                                                                                                                                                                                          |
| `blockedRecipeMods`   | lista de ids de mods         | nenhum       | Mods cujas receitas de fabrico são removidas de vez, diga a whitelist o que disser                                                                                                                                                                                                                                                                                                                    |
| `blockFurnaceRecipes` | booleano                     | `false`      | `true`: o mesmo para as receitas de fornalha, lendo-se o mod a partir do item produzido. `false`: nenhuma receita de fornalha é removida                                                                                                                                                                                                                                                              |
| `furnaceWhitelist`    | lista de ids de mods         | `minecraft`  | Os mods cujas receitas de fornalha sobrevivem                                                                                                                                                                                                                                                                                                                                                         |
| `blockedFurnaceMods`  | lista de ids de mods         | nenhum       | Mods cujas receitas de fornalha são removidas de vez                                                                                                                                                                                                                                                                                                                                                  |
| `recipeMatch`         | `recipe`, `output` ou `both` | `recipe`     | De onde o id do mod é lido quando as receitas de fabrico são bloqueadas: o nome da própria receita, o item que ela faz, ou qualquer um, que bloqueia quando qualquer um corresponde e poupa quando qualquer um está na whitelist                                                                                                                                                                      |

`blockRecipes` e `blockFurnaceRecipes` removem tudo exceto os mods nas suas whitelists. As duas whitelists só têm `minecraft` por predefinição, por isso as receitas do vanilla ficam e as de todos os outros mods saem; lista o namespace do teu próprio pacote para manter as suas receitas. As adições do CraftTweaker e do GroovyScript sobrevivem sempre, diga a whitelist o que disser. As whitelists são `recipeWhitelist` e `furnaceWhitelist`; `blockedRecipeMods` e `blockedFurnaceMods` vão no sentido contrário e removem as receitas de um mod indicado, diga a whitelist o que disser. `recipeMatch` decide de onde o id do mod é lido quando as receitas de fabrico são bloqueadas: `recipe`, a predefinição, usa o nome da própria receita, `output` usa o item que ela faz, e `both` bloqueia quando qualquer um corresponde e poupa quando qualquer um está na whitelist.

#### Recarregar receitas

*o que cada grupo faz*

As receitas são normalmente lidas uma vez, no arranque. Uma definição na configuração do mod permite que `/rdplserver reload` as volte a executar:

| Opção     | Categoria | Predefinição | O que faz                                                                                                                                                                                                                                                       |
| --------- | --------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `recipes` | `reload`  | `false`      | `true`: `/rdplserver reload` também volta a aplicar alterações de receitas de fabrico, de fornalha e do dicionário de minérios. As receitas que outro mod ou script acrescentou não são tocadas. `false`: é preciso um reinício para qualquer destas alterações |

Um ficheiro que substitui uma receita inteira ainda precisa de um reinício, e o log indica-o. Os jogadores devem voltar a entrar no jogo para ver as receitas alteradas no livro de receitas e no JEI.

Algumas outras coisas também esperam por um reinício: um tipo de entidade com um `kind`, e uma definição de bloco ou item com um `container`. O log indica cada uma que foi acrescentada, alterada ou removida. Os geradores voltam a correr logo depois de os pacotes serem analisados, e os jogadores de um servidor que tenham o mod atualizam o seu próprio lado sozinhos. Com `vanillaClients` ativo, não o fazem.

---

[Índice](../../HOWTO.md#português-portugal) · [← Anterior](09-control-1.md) · [Seguinte →](10-other-mods.md)
