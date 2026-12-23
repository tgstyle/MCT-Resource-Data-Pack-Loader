[Índice](../../HOWTO.md#português-brasil) · [← Anterior](09-control-1.md) · [Próximo →](10-other-mods.md)

## O que cada grupo faz

*controle*

### Minérios

*o que cada grupo faz*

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

| Configuração                     | Tipo                      | Padrão          | O que faz                                                                                                                                                                                                                                                                                                       |
| -------------------------------- | ------------------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | booleano                  | `false`         | `true`: impede todo mod e o Minecraft de gerar minério, exceto os mods nomeados em `oreWhitelist`. Só a geração que passa pelo evento de geração de minério do Forge pode ser alcançada, que é o Minecraft e a maioria dos mods, mas não todos. `false`: o minério é gerado como de costume, e nada é bloqueado |
| `oreWhitelist`                   | lista de ids de mods      | `["minecraft"]` | Os mods ainda autorizados a gerar minério enquanto `blockOres` é `true`                                                                                                                                                                                                                                         |
| `oreTypes`                       | lista de tipos de minério | nenhum          | A quais tipos de minério o bloqueio se aplica, escritos como nomes do Forge, `COAL`, `IRON`. Vazio significa todos os tipos                                                                                                                                                                                     |
| `oreTypesAreBlacklist`           | booleano                  | `true`          | `true`: os tipos em `oreTypes` são os bloqueados. `false`: apenas esses tipos geram                                                                                                                                                                                                                             |
| `blockOreDimensions`             | lista de ints             | nenhum          | As dimensões às quais o bloqueio de minério se aplica, vazio significando todas. Uma dimensão fora do escopo não é tocada de forma alguma, então os minérios de outro mod são gerados lá enquanto o overworld continua bloqueado                                                                                |
| `blockOreDimensionsAreBlacklist` | booleano                  | `false`         | `true`: as dimensões listadas são as deixadas em paz. `false`: só as dimensões listadas são afetadas                                                                                                                                                                                                            |
| `prospectItems`                  | lista de `item=entries`   | nenhum          | Itens que prospectam entradas de worldgen em forma de `vein` quando um jogador agachado quebra um bloco com um deles na mão. A forma está no parágrafo abaixo                                                                                                                                                   |
| `prospectItemsAreBlacklist`      | booleano                  | `false`         | `true`: a lista de cada item são as entradas que ele não lê. `false`: a lista de cada item são as entradas que ele lê                                                                                                                                                                                           |
| `prospectWear`                   | int                       | `2`             | Quantas vezes o desgaste normal uma quebra de prospecção custa à ferramenta. `2`, o dobro, é o mínimo permitido, e um item sem durabilidade não paga nada                                                                                                                                                       |
| `prospectSlow`                   | int                       | `2`             | Quantas vezes mais tempo um jogador agachado com um item marcado leva para quebrar um bloco. `1` é a velocidade normal                                                                                                                                                                                          |
| `prospectDrops`                  | booleano                  | `false`         | `true`: um bloco quebrado no modo de prospecção ainda solta itens e dá experiência. `false`: a amostra é consumida                                                                                                                                                                                              |

**A leitura.** Uma entrada de `prospectItems` é escrita `item=entry|entry[,radius in chunks]`, ou `item=*[,radius]` para toda entrada de veio, com o raio padrão sendo 8. Um jogador agachado que quebra um bloco com um item assim na mão é informado, para cada entrada que ele lê, `Possible hit on <ore> <direction> of this location, <deeper down | higher up | at about this depth>` — um dos oito pontos cardeais do bloco quebrado até o veio semeado mais próximo, e nunca uma posição; `at this location` quando o bloco já está ao alcance do veio, e `No sign of anything here` quando nada está semeado no raio. O minério é nomeado pelo `prospectAs` da entrada, ou então pelo nome do arquivo. A leitura reproduz os mesmos sorteios que a geração faz, então acerta mesmo em terreno ainda não criado, e um item marcado diz o que prospecta na sua dica.

### Biomas

*o que cada grupo faz*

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

| Configuração                       | Tipo                     | Padrão           | O que faz                                                                                                                                                                                                                                                                                                                                                                |
| ---------------------------------- | ------------------------ | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockBiomes`                      | booleano                 | `false`          | `true`: impede todo bioma de ser gerado, exceto os dos mods em `biomeWhitelist`. Os biomas bloqueados são substituídos no mapa de biomas já pronto, a única forma de alcançar oceanos, ilhas de cogumelo, variantes de mesa, selva, colinas e costas. Bloqueie todos e o overworld vira um mundo vazio por conta própria. `false`: os biomas são gerados como de costume |
| `biomeWhitelist`                   | lista de ids de mods     | `minecraft`      | Os mods cujos biomas ainda são gerados enquanto `blockBiomes` é `true`. Um bioma de pacote usa o namespace do pacote                                                                                                                                                                                                                                                     |
| `biomeNames`                       | lista de nomes de biomas | nenhum           | Biomas aos quais isto se aplica por nome, seja qual for o dono e diga o que disser a whitelist. Um nome amigável como `Birch Forest`, um nome completo de registro, um caminho simples como `mesa`, ou um tipo do dicionário de biomas com `#`, em qualquer uso de maiúsculas e minúsculas                                                                               |
| `biomeNamesAreBlacklist`           | booleano                 | `true`           | `true`: os nomes em `biomeNames` são bloqueados. `false`: apenas esses nomes geram                                                                                                                                                                                                                                                                                       |
| `blockBiomeDimensions`             | lista de ints            | `0`, o overworld | As dimensões às quais o bloqueio de biomas se aplica. Vazio significa todas                                                                                                                                                                                                                                                                                              |
| `blockBiomeDimensionsAreBlacklist` | booleano                 | `false`          | `true`: o bloqueio pula as dimensões listadas. `false`: aplica-se apenas a elas                                                                                                                                                                                                                                                                                          |

`blockBiomes` e `biomeWhitelist` funcionam por mod, e `biomeNames` com `biomeNamesAreBlacklist` por nome. Os biomas bloqueados são substituídos no mapa de biomas já pronto, que é a única forma de alcançar oceanos, ilhas de cogumelo, variantes de mesa, selva, colinas e costas, que são escolhidos fora das listas que um mod pode editar. Bloqueie todo bioma e o overworld vira um mundo vazio por conta própria. `blockBiomeDimensions` limita tudo isso a certas dimensões, vazio significando todas, e `blockBiomeDimensionsAreBlacklist` transforma essa lista em uma exclusão.

`biomeNames`, `biomeWhitelist` e `flatBedrockBiomes` também aceitam entradas com padrão e entradas combinadas, além de nomes simples. Isto bloqueia o bioma mesa, todo bioma cujo nome termina em `ocean`, e todo bioma com `ocean` no nome que seja frio ou o Oceano Profundo:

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

| Entrada                  | Casa com                                                                                                                                                     |
| ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `{"regex": "<pattern>"}` | Biomas cujo nome completo do registro, como `minecraft:deep_ocean`, casa com o padrão inteiro. Em `biomeWhitelist`, a entrada testa o bioma, não o id do mod |
| `{"and": [<entries>]}`   | Biomas que casam com todas as entradas dentro dele                                                                                                           |
| `{"or": [<entries>]}`    | Biomas que casam com pelo menos uma das entradas dentro dele                                                                                                 |

Uma entrada dentro de `and` ou `or` é um nome simples, nas formas acima, ou outro objeto. Um padrão que não é uma regex válida é registrado no log com o arquivo, a lista e o padrão, e a entrada é ignorada. Um padrão que não casa com nenhum bioma registrado também é registrado no log. Veja a página de referência para a tabela completa.

#### Recursos e lagos por bioma

*o que cada grupo faz*

**Uma entrada de bioma pode remover recursos do mundo e adicionar um lago.** O objeto `biomes` dentro de `settings` aceita uma entrada por bioma, nomeada pelo seu id, por um caminho simples como `plains`, por um nome amigável, ou por um tipo de bioma `#` como `#SANDY`. `remove_features` lista os recursos que deixam de gerar nos biomas que a entrada nomeia. `lakes` adiciona um lago de um bloco escolhido nesses biomas.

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

| Chave             | Tipo           | Padrão | O que faz                                                                                                                                                                                                                           |
| ----------------- | -------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | lista de ids   | nenhum | Recursos cuja geração é cancelada nos biomas que a entrada nomeia. Um id que não está na tabela abaixo é registrado no log uma vez, com os ids conhecidos, e ignorado                                                               |
| `lakes`           | objeto         | nenhum | Adiciona um lago de `block` nos biomas que a entrada nomeia, posto pelo gerador de lagos do vanilla quando a população do chunk termina. Um chunk com uma vila nele não ganha nenhum, como acontece com os lagos de água do vanilla |
| `lakes.block`     | id de bloco    | nenhum | O bloco que enche o lago: `minecraft:water`, `minecraft:lava` ou qualquer outro bloco. Obrigatório                                                                                                                                  |
| `lakes.chance`    | número inteiro | `4`    | Um em cada tantos chunks ganha um lago, como o `waterLakeChance` do vanilla. `1` é todo chunk. Cada lago é uma tentativa em um ponto aleatório, e uma tentativa que não acha espaço para o lago não põe nada                        |

| Id do recurso                 | O que para de gerar                  |
| ----------------------------- | ------------------------------------ |
| `minecraft:tree`              | Árvores                              |
| `minecraft:flower`            | Flores                               |
| `minecraft:grass`             | Grama alta e samambaias              |
| `minecraft:dead_bush`         | Arbustos mortos                      |
| `minecraft:mushroom`          | Cogumelos                            |
| `minecraft:big_mushroom`      | Cogumelos gigantes                   |
| `minecraft:reed`              | Cana-de-açúcar                       |
| `minecraft:cactus`            | Cactos                               |
| `minecraft:sand`              | Manchas de areia                     |
| `minecraft:gravel`            | Manchas de cascalho                  |
| `minecraft:clay`              | Manchas de argila                    |
| `minecraft:lily_pad`          | Vitórias-régias                      |
| `minecraft:pumpkin`           | Manchas de abóbora                   |
| `minecraft:desert_well`       | Poços do deserto                     |
| `minecraft:ice_spike`         | Picos de gelo                        |
| `minecraft:fossil`            | Fósseis                              |
| `minecraft:forest_rock`       | Pedregulhos musgosos                 |
| `minecraft:lake_water`        | Lagos de água                        |
| `minecraft:lake_lava`         | Lagos de lava                        |
| `minecraft:dungeon`           | Masmorras                            |
| `minecraft:animals`           | Animais criados com o chunk          |
| `minecraft:freeze`            | Camadas de gelo e neve na superfície |
| `minecraft:nether_fire`       | Fogo do Nether                       |
| `minecraft:nether_glowstone`  | Aglomerados de glowstone do Nether   |
| `minecraft:nether_lava`       | Lava do Nether                       |
| `minecraft:nether_lava_small` | Pequenas bolsas de lava do Nether    |
| `minecraft:nether_magma`      | Magma do Nether                      |

Um recurso é julgado pelo bioma em um ponto do chunk que está sendo populado, então um chunk na borda de um bioma segue esse bioma inteiro. `minecraft:lake_water` e `minecraft:lake_lava` param os lagos que o gerador do mundo faz sozinho e deixam os que `lakes` adiciona.

### Geradores

*o que cada grupo faz*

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

| Configuração                           | Tipo                                               | Padrão           | O que faz                                                                                                                                                                                                                                                                                                                              |
| -------------------------------------- | -------------------------------------------------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | booleano                                           | `false`          | `true`: impede que outros mods gerem por meio de seus próprios geradores de mundo, que é como os mods adicionam o que os eventos do Forge nunca enxergam: ilhas de slime, cristais de caverna e coisas do tipo. A geração dos pacotes deste mod nunca é bloqueada. `false`: os geradores de mundo de outros mods rodam como de costume |
| `generatorWhitelist`                   | lista de ids de mods                               | `minecraft`      | Os mods que ainda podem executar seus próprios geradores                                                                                                                                                                                                                                                                               |
| `blockedGenerators`                    | lista de ids de mods ou trechos de nomes de classe | nenhum           | Geradores individuais bloqueados de vez, independentemente da whitelist                                                                                                                                                                                                                                                                |
| `blockGeneratorDimensions`             | lista de ints                                      | `0`, o overworld | As dimensões às quais isso se aplica. Vazio significa todas                                                                                                                                                                                                                                                                            |
| `blockGeneratorDimensionsAreBlacklist` | booleano                                           | `false`          | `true`: o bloqueio pula as dimensões listadas. `false`: aplica-se apenas a elas                                                                                                                                                                                                                                                        |
| `generatorTypes`                       | lista de tipos                                     | nenhum           | Bloqueia pelo que um gerador produz em vez de por quem é o dono dele: `ores`, `structures`, `flora`, `lakes`, `terrain`, ou `unknown` para os que nada identificou                                                                                                                                                                     |
| `generatorTypesAreBlacklist`           | booleano                                           | `true`           | `true`: os tipos em `generatorTypes` são os bloqueados. `false`: apenas esses tipos geram                                                                                                                                                                                                                                              |
| `generatorTypeMap`                     | lista de `pattern=type`                            | nenhum           | Tipos para geradores que o nome da classe não descreve, sendo o padrão um id de mod ou parte do nome de uma classe de gerador. As entradas mapeadas são verificadas antes das palavras integradas, então também corrigem um gerador que as palavras interpretam errado                                                                 |
| `logBlockedGenerators`                 | booleano                                           | `true`           | `true`: registra no log cada gerador com o tipo que recebeu na primeira vez que é bloqueado. `/rdplserver generators` mostra os totais acumulados por mod e tipo. `false`: nenhuma linha de log é escrita para ele                                                                                                                     |

`blockWorldGenerators` impede que outros mods gerem por meio de seus próprios geradores de mundo, que é como os mods adicionam o que os eventos do Forge nunca enxergam: ilhas de slime, cristais de caverna e coisas do tipo. `generatorWhitelist` mantém os mods citados, `blockedGenerators` nomeia geradores individuais, e a geração dos pacotes deste mod nunca é bloqueada. `blockGeneratorDimensions` limita isso a certas dimensões, com `blockGeneratorDimensionsAreBlacklist` para inverter a lista.

`generatorTypes` bloqueia pelo que um gerador produz em vez de pelo mod que é dono dele: `ores`, `structures`, `flora`, `lakes`, `terrain`, ou `unknown` para os que nada identificou. `generatorTypesAreBlacklist` define o sentido: com `true`, os tipos listados são bloqueados; com `false`, somente os tipos listados geram. Um tipo bloqueia independentemente da whitelist, da mesma forma que `oreTypes`, então você pode impedir todos os mods de adicionar minérios deixando em paz suas dungeons e árvores.

O tipo vem do nome da classe do gerador, comparado com uma lista integrada de palavras por tipo. Isso identifica corretamente a maioria dos mods, `NetherOreGenerator` é minérios, `SlimeIslandGenerator` é estruturas, mas um gerador batizado sem nada de específico, como o `SimpleGenHandler` do ProjectRed ou o `DEWorldGenHandler` do Draconic Evolution, acaba como `unknown`. `generatorTypeMap` corrige esses casos à mão, um `pattern=type` por linha, em que o padrão é um id de mod ou parte do nome de uma classe de gerador:

```
mrtjpcore=ores
deworldgenhandler=structures
```

As entradas mapeadas são verificadas antes das palavras integradas, então também corrigem um gerador que as palavras interpretam errado. Defina `logBlockedGenerators` como `true` e cada gerador é registrado no log com o tipo que recebeu na primeira vez em que é bloqueado, e `/rdplserver generators` mostra os totais acumulados por mod e tipo.

### Substituições

*o que cada grupo faz*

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

| Configuração                             | Tipo                   | Padrão  | O que faz                                                                                                                                                                                            |
| ---------------------------------------- | ---------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | lista de `block=block` | nenhum  | Blocos trocados em chunks que já existem, com um meta opcional de cada lado. Cada chunk é processado uma vez ao carregar e marcado em seus próprios dados, de modo que nunca é processado duas vezes |
| `blockReplacementDimensions`             | lista de ints          | nenhum  | As dimensões às quais isso se aplica. Vazio significa todas                                                                                                                                          |
| `blockReplacementDimensionsAreBlacklist` | booleano               | `false` | `true`: a substituição pula as dimensões listadas. `false`: aplica-se apenas a elas                                                                                                                  |
| `blockReplacementMinHeight`              | int                    | `0`     | O menor y que ela examina                                                                                                                                                                            |
| `blockReplacementMaxHeight`              | int                    | `255`   | O maior y que ela examina                                                                                                                                                                            |
| `blockReplacementKey`                    | texto                  | `0000`  | Mude-a e todos os chunks passam pela substituição de novo                                                                                                                                            |

`blockReplacements` troca blocos em chunks que já existem, um `block=block` por linha, com um meta opcional de cada lado:

```
bigreactors:oreyellorite=minecraft:stone
mekanism:oreblock:0=minecraft:stone
tconstruct:ore:0=minecraft:netherrack
```

Cada chunk é processado uma vez, quando carrega do disco, e marcado nos dados do próprio chunk para nunca ser processado duas vezes. Um chunk gerado pela primeira vez é limpo na próxima vez que carrega, e não de imediato, porque os chunks vizinhos ainda estão escrevendo nele enquanto ele é gerado. Um chunk na borda da área explorada é limpo, mas não marcado, de modo que é limpo de novo quando o terreno ao redor passa a existir. `blockReplacementDimensions` e `blockReplacementDimensionsAreBlacklist` escolhem onde, `blockReplacementMinHeight` e `blockReplacementMaxHeight` escolhem a faixa do mundo a examinar, e `blockReplacementKey` é um texto que você muda para fazer todos os chunks passarem por isso de novo. Funciona independentemente de `retrogen` estar `true`, já que um mundo que precisa de limpeza costuma ser um mundo ao qual você não quer adicionar veios novos. Ela apenas troca blocos: algo que um mod gerou como estrutura não pode ser removido por esse meio, porque o terreno que ele substituiu nunca foi registrado.

### Vilas

*o que cada grupo faz*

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

| Configuração                | Tipo                            | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                       |
| --------------------------- | ------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageBlocks`             | lista de `original=replacement` | nenhum | Os blocos com que as peças da vila são construídas, aplicados depois que todos os outros mods já disseram o que tinham a dizer. Um par pode levar uma chance e uma condição e passa então a ser uma regra; os campos estão na tabela abaixo                                                                                                                     |
| `villagePieces`             | lista de nomes de peças         | nenhum | Peças de vila do vanilla nomeadas uma por linha: `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1`, `field2`. Um terreno de pacote é nomeado pelo seu próprio modelo, e o mesmo vale para peças que outros mods adicionam                                                                                                     |
| `villagePiecesAreBlacklist` | booleano                        | `true` | `true`: as peças listadas são bloqueadas. `false`: somente essas peças geram, e uma whitelist só remove peças do próprio vanilla                                                                                                                                                                                                                                |
| `villagePlotsLeast`         | int                             | `0`    | O mínimo de terrenos construídos com que uma vila se contenta, contando casas, fazendas e terrenos de pacote, mas nunca estradas, tochas ou o poço. Uma vila que sai menor é regenerada algumas vezes e vence o maior layout. `0` mantém o vanilla                                                                                                              |
| `villagePlotsBackRow`       | booleano                        | `true` | `true`: depois que a vila cresceu, uma segunda passada acomoda um terreno diretamente atrás de cada terreno que dá para uma rua, voltado para ela, com o mesmo sorteio e o mesmo teste de espaço, de modo que o interior de um quarteirão entre duas ruas é construído em vez de deixado vazio. `false`: o interior de um quarteirão entre duas ruas fica vazio |
| `villagePlotsMost`          | int                             | `0`    | O máximo que ela pode ter; no máximo, ela para de crescer de vez, sem mais construções e sem mais estradas. `0` mantém o vanilla                                                                                                                                                                                                                                |
| `villageTieStreets`         | booleano                        | `true` | `true`: um distrito que não consegue estender suas ruas até a vila existente recebe uma rua de ligação reta traçada até a rua mais próxima com que se alinha. `false`: tal distrito é desfeito                                                                                                                                                                  |
| `villageCitySpacing`        | int, 0 a 256                    | `0`    | `1`, com `terrainAdaptation` `true`, faz de todo distrito do mundo uma cidade, a cidade contínua. Na 1.12.2 só `1` muda alguma coisa: `0` e qualquer outro número mantêm as vilas semeadas por `structureSpacing`                                                                                                                                               |
| `villageBlockSizes`         | lista de `size=weight`          | nenhum | Qual a profundidade dos quarteirões entre as ruas paralelas de uma cidade, sorteada uma vez por distrito a partir da posição da sua praça. Vazio dimensiona todos os quarteirões pelo maior terreno que o pacote traz                                                                                                                                           |
| `villageLayout`             | texto                           | vazio  | Nomeia um [mapa de layout de cidade](07-generating-the-world.md#mapas-de-layout-de-cidades), ou uma lista ponderada deles, que organiza a vila a partir de uma planta de ruas desenhada em vez de fazê-la crescer                                                                                                                                               |

As vilas usam as mesmas listas `structure=value` que toda outra estrutura, sob o nome `villages`, então `structureSpacing`, `structureMinDistanceFromSpawn`, `structureBiomes` e `structureBiomesAreBlacklist` todas as alcançam. Uma lista `structureBiomes` que não seja blacklist também adiciona qualquer bioma citado que a lista própria da estrutura nunca continha, de modo que as vilas podem ser enviadas para as montanhas; nomeie-os pelo nome de registro para isso, já que somente nomes de registro podem adicionar. O espaçamento delas tem um piso de 9, porque o vanilla subtrai 8 dele. `villagePieces` pertence ao mesmo grupo, então um único interruptor cobre tudo sobre onde as vilas vão e do que são construídas, enquanto o grupo `villages` cobre apenas os terrenos que um pacote adiciona.

`villageBlocks` substitui os blocos com que uma vila é construída, como pares `original=replacement`: `minecraft:cobblestone=mypack:ruby_brick`. É aplicado depois que todos os outros mods já disseram o que tinham a dizer, então um pacote sempre vence, até contra mods que trocam os materiais das vilas por bioma. Os dois lados aceitam um nome de bloco simples ou um nome com estados. As estradas são nomeadas separadamente por `villagePathBlock` e seus irmãos.

Um par pode levar uma chance e uma condição depois dele, escritas como campos separados por vírgulas, e então passa a ser uma regra em vez de uma troca simples. `minecraft:cobblestone=minecraft:mossy_cobblestone,20` desgasta um quinto do pedregulho que uma vila assenta; `minecraft:planks=minecraft:sandstone,100,under=minecraft:sand` muda o piso apenas onde uma casa fica sobre areia. Os campos depois do par podem vir em qualquer ordem, e uma entrada que cita um campo que não sabe ler é recusada por inteiro em vez de aplicada pela metade.

| Campo    | Valor         | Padrão | O que faz                                                   |
| -------- | ------------- | ------ | ----------------------------------------------------------- |
| chance   | int, 1 a 100  | `100`  | Com que frequência a regra pega, em cem                     |
| `at=`    | nome de bloco | nenhum | Somente onde este bloco já está no ponto em que se constrói |
| `under=` | nome de bloco | nenhum | Somente onde este bloco está diretamente abaixo do ponto    |

Um par simples é respondido quando uma peça pergunta ao jogo do que deve ser construída, então muda de uma vez todas as paredes daquele bloco. Uma regra é avaliada onde o bloco é de fato assentado, um ponto por vez, o que permite que uma chance e uma condição signifiquem alguma coisa, e ela enxerga o bloco como ele está prestes a ser colocado, depois que qualquer par simples já disse o que tinha a dizer. Em quais pontos uma chance cai é calculado a partir da seed do mundo e do próprio ponto, de modo que o mesmo mundo sempre desgasta os mesmos blocos, não importa quantas vezes seja gerado.

As estradas nunca são regidas por regras, para que os declives, pontes e desenhos de cruzamento ainda reconheçam a estrada que assentaram. Um terreno de modelo assenta o seu próprio arquivo `.nbt` em vez de construir à maneira do jogo, então as regras não alcançam o interior dele; seus blocos são os do próprio arquivo. Pares simples e regras funcionam independentemente de `terrainAdaptation` estar `true`.

`villagePieces` nomeia peças de vila do vanilla, `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1` e `field2`, e `villagePiecesAreBlacklist` define o sentido, de modo que você pode eliminar os campos de trigo do vanilla e manter as casas, ou listar as únicas peças que quer. Um terreno de pacote é nomeado pelo seu próprio modelo: o nome completo, `mypack:big_house`, ou apenas `big_house`, ou o nome do próprio terreno, se preferir. Assim um pacote pode trazer dez terrenos e um modelo de mundo pode descartar um deles sem tocar nos outros nove. O mesmo vale para peças que outros mods adicionam, entre elas as casas do Tektopia ou os terrenos do Recurrent Complex: uma whitelist só remove peças do próprio vanilla, então listar as do vanilla que você quer não apagará discretamente as de outra pessoa. Para descartar uma peça de mod, use uma blacklist e nomeie-a, `tekhouse2` e afins.

`villagePlotsLeast` e `villagePlotsMost` limitam com quantos terrenos uma vila é construída, contando casas, fazendas e terrenos de pacote, nunca estradas, tochas ou o poço. Uma vila que sai abaixo do mínimo é regenerada em tamanho maior, algumas tentativas, e vence o maior layout, de modo que um terreno apertado ainda pode ficar aquém do pedido. No máximo, a vila para de crescer de vez: sem mais construções e sem mais estradas. `0` em qualquer das pontas mantém o comportamento do vanilla ali.

`villageTieStreets`, `true` a menos que seja definido como `false`, assenta uma rua de ligação para um distrito que não consegue estender suas ruas até a vila já estabelecida: uma rua reta de largura total, de uma das pontas de rua do distrito até a rua estabelecida mais próxima com a qual se alinha, quando essa linha é mais longa que a largura de uma estrada, não passa de 112 fileiras, está livre de qualquer peça, não fica ao lado de uma rua paralela, não atravessa um túnel e é plana o bastante para andar. Sem ela, esse distrito é desfeito, o que mantém uma cidade em terreno acidentado restrita à sua praça e quatro ruas; com ela, o distrito se junta à vila e continua crescendo. Uma cidade em terreno plano raramente precisa dela, e ela vem como `true` por padrão para que um pacote que pede uma cidade grande a receba; defina como `false` para manter pequena uma cidade em terreno acidentado.

`villageBlockSizes` define qual a profundidade dos quarteirões entre as ruas paralelas de uma cidade, como entradas ponderadas `size=weight`: `32=3` e `64=1` colocam três distritos em quatro com quarteirões de 32 de profundidade e o restante com 64. Cada distrito sorteia seu tamanho uma vez a partir da posição da sua praça, de modo que o mesmo mundo sempre recebe a mesma mistura. Suas ruas ramificam ruas laterais ao longo do comprimento a cada dois quarteirões mais a largura de uma estrada, então um distrito de 16 é uma malha fina e um de 64 uma malha grossa, e duas ruas paralelas mantêm entre si essa quantidade de blocos mais a do distrito vizinho, de modo que um distrito de 32 ao lado de um de 64 deixa 96 entre elas. Apenas terrenos que cabem na profundidade são construídos ao longo das ruas de um distrito, e entre os que cabem, a chance de um terreno é o seu peso vezes a sua largura, então quarteirões profundos favorecem os edifícios que os preenchem e um terreno de 64 de largura nunca fica de frente para um quarteirão de 32 de profundidade. O comprimento das ruas e o espaçamento das praças ainda seguem o maior terreno que o pacote traz, o que permite que todo distrito alcance a cidade. Vazio dimensiona todos os quarteirões por esse maior terreno e ramifica ruas somente nas pontas, como antes.

`villageLayout` nomeia um [mapa de layout de cidade](07-generating-the-world.md#mapas-de-layout-de-cidades) que organiza a vila a partir de uma planta de ruas desenhada em vez de fazê-la crescer; vazio cresce como de costume. Uma lista ponderada como `mypack:downtown=3,mypack:harbor` escolhe um mapa por vila, uma entrada sem peso valendo 1, sorteada a partir da posição da vila e da semente do mundo, para que o mesmo mundo sempre receba o mesmo mapa no mesmo lugar.

#### Estradas de vilas

*vilas*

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

Tudo o que vem abaixo só tem efeito enquanto `terrainAdaptation` estiver `true`. Todas as configurações são vazias ou zero por padrão, o que deixa as estradas do vanilla exatamente como eram.

**Misturando blocos.** Algumas configurações de bloco aceitam uma mistura em vez de um único bloco: blocos separados por vírgulas, cada um seguido de um espaço e um peso, como em `"minecraft:stonebrick 3, minecraft:cobblestone 1"`. Um bloco sem peso conta uma vez. Cada bloco assentado sorteia a mistura a partir da seed do mundo e do seu ponto, de modo que o mesmo mundo sempre constrói o mesmo padrão. As configurações que aceitam uma mistura são `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` e `villageSewerMossBlock`. Toda outra configuração de bloco usa o primeiro bloco de uma mistura do início ao fim.

| Configuração                 | Tipo                     | Padrão              | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ---------------------------- | ------------------------ | ------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`           | bloco                    | vazio               | A superfície da estrada. Vazio mantém o bloco que o bioma usaria: arenito sobre areia, argila endurecida na mesa, caminho de grama sobre terra                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathVergeBlock`      | bloco                    | vazio               | O bloco com que se preenche o terreno ao lado de uma estrada e sob um terreno onde a vila precisa criar chão. Vazio segue o terreno, assentando o preenchimento do próprio bioma com grama por cima onde seria terra                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathVergeWaterBlock` | bloco                    | `minecraft:planks`  | No que esse preenchimento se transforma onde fica sobre a água, para que um acostamento levado até um lago não seja uma coluna de terra. Ele também reveste um degrau de pedra deixado sobre a água                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villagePathCenterBlock`     | bloco                    | vazio               | Uma linha central no meio da estrada. Vazio não desenha nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathCenterDash`      | número                   | `0`                 | Tracejado dessa linha: N blocos de linha, depois um de estrada. Ancorado nas coordenadas do mundo, de modo que os traços de uma peça de estrada continuam na seguinte. `0` mantém a linha contínua                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathLineBlock`       | bloco                    | vazio               | Linhas de borda entre a estrada e a calçada. Vazio não desenha nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathSidewalkBlock`   | bloco                    | vazio               | Calçadas, assentadas no mesmo nível da estrada fora das linhas de borda. Vazio não assenta nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathSidewalkWidth`   | número                   | `2`                 | A largura de cada calçada, uma vez definido `villagePathSidewalkBlock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathExtraWidth`      | número                   | `0`                 | Blocos extras de estrada de cada lado além dos 3 do vanilla. Alarga as próprias peças de estrada, de modo que as casas ficam mais afastadas de uma rua larga                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathMinimumWidth`    | número                   | `0`                 | A estrada mais estreita que vale a pena assentar. Um trecho que não comporta seu acabamento completo cai para uma viela nua de 3 de largura; abaixo dessa largura ele não é assentado e a vila se organiza ao redor. `0` nunca recusa                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathAlleyBlock`      | bloco                    | vazio               | A superfície de uma viela, uma estrada estreita demais para levar linhas e calçadas. Uma viela corre entre as calçadas das ruas que encontra e não leva nenhuma própria, e nenhuma faixa de pedestres é pintada onde ela encontra uma rua. Vazio assenta as vielas com o bloco da estrada                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathAlleyChance`     | número                   | `0`                 | A chance em porcentagem de uma estrada ser assentada como viela em vez de se alargar até uma rua completa. `0` assenta uma viela apenas onde uma rua completa não cabe, o que na prática é somente o primeiro distrito, apertado. Aumentá-la muda quais estradas são assentadas e, portanto, remodela todo o grafo de ruas; medido em 50, custou sete cruzamentos divididos a mais, então aumente-a e confira o resultado                                                                                                                                                                                                                                                                |
| `villagePathFlatRun`         | número                   | `6`                 | Quantos blocos uma estrada mantém a mesma altura antes de dar um degrau. Ancorado nas coordenadas do mundo para que as peças vizinhas concordem. `0` dá um degrau a cada bloco, como as rampas do vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathIntersects`      | lista                    | nenhum              | Desenhos pintados nos cruzamentos, nomeados pela chave de registro a partir de `<namespace>/pathintersects/` de um pacote. Uma entrada pinta todos os cruzamentos do mesmo jeito; várias são escolhidas por cruzamento, por peso                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathDeadEnds`        | lista                    | nenhum              | Como se fecha uma estrada sem saída, quando ela não desenvolveu um beco circular, listado abaixo. Uma entrada fecha todas as pontas sem saída do mesmo jeito; várias sorteiam uma por ponta a partir da seed do mundo. Vazio deixa as pontas sem saída abertas                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathLampBlock`       | bloco ou bloco com dados | `minecraft:fence`   | O bloco de que se constrói um poste de luz ao longo de uma estrada, empilhado sobre o meio-fio. Vazio não ergue postes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathLampHeight`      | número                   | `3`                 | Quantos blocos de altura o poste tem antes da cabeça                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathLampTopBlock`    | bloco ou bloco com dados | `minecraft:wool:15` | A cabeça no topo do poste. Vazio a deixa nua                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathLampSideBlock`   | bloco ou bloco com dados | `minecraft:torch`   | A luz pendurada em cada lado da cabeça, voltada para fora. Vazio não pendura nenhuma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathLampStructure`   | texto                    | vazio               | Um arquivo de estrutura colocado como o poste inteiro em vez de empilhar os três blocos do poste, nomeado como `mypack:street_lamp` e lido da pasta `structures` desse pacote. É centralizado no ponto do poste com sua camada mais baixa no meio-fio, e os blocos que ele assenta ficam retidos para que nada mais os sobrescreva. Vazio empilha os blocos                                                                                                                                                                                                                                                                                                                              |
| `villageWellStructure`       | lista                    | nenhum              | Arquivos de estrutura colocados como peça central da praça no lugar do poço, como entradas ponderadas `name=weight`, por exemplo `mypack:plaza_spire=3`, lidos da pasta `structures` desse pacote e sorteados uma vez por poço a partir da sua posição, de modo que o mesmo poço sempre recebe a mesma. Uma entrada `empty=weight` mantém o poço naquela fatia. A escolhida é centralizada na área de seis por seis do poço com sua camada mais baixa no piso da praça, esse piso é pavimentado sob ela, e os blocos que ela assenta ficam retidos para que o acabamento da praça os deixe em paz. Uma estrutura mais larga se estende pelo anel da praça. Sem entradas, constrói o poço |

Uma estrada é revestida de dentro para fora: linha central, depois estrada, depois linhas de borda, depois calçadas. Larguras que não cabem recuam em vez de transbordar, então um trecho estreito perde discretamente a calçada antes de perder a estrada.

`villagePathBlock` e seus irmãos vencem `villageBlocks`. Um bloco de estrada nomeado é usado como está, enquanto o mapa apenas toca no que a estrada teria escolhido por conta própria. Deixe-os vazios e o mapa decide, que é como um pacote mantém a superfície fiel ao bioma e ainda assim a recolore.

**Os blocos de poste carregam dados.** Os três blocos do poste aceitam um nome simples, um nome com metadados ou um nome com dados de block entity entre chaves, `minecraft:skull:1{SkullType:3}`. As chaves são lidas como NBT e aplicadas à block entity depois que o bloco é colocado, que é como um poste de outro mod mantém as configurações de que precisa. NBT inválido é relatado e ignorado em vez de impedir a construção do poste.

**Pontas sem saída.** Uma estrada que termina sem desenvolver um beco circular é fechada por `villagePathDeadEnds`, um estilo sorteado por ponta a partir da seed do mundo. Um estilo cujo bloco não esteja definido sai do sorteio, então `barrier` não fecha nada até que `villagePathBridgeBarrierBlock` nomeie um bloco, e a ponta de uma viela nunca recebe `sidewalk`.

| Valor      | O que faz                                                                                                |
| ---------- | -------------------------------------------------------------------------------------------------------- |
| `sidewalk` | Pavimenta a fileira da ponta com o bloco da calçada                                                      |
| `barrier`  | Ergue o bloco de barreira ao longo da fileira da ponta, com a altura de `villagePathBridgeBarrierHeight` |

**Desenhos de cruzamento.** `villagePathIntersects` nomeia arquivos que um pacote traz, cada um um pequeno desenho do que pintar onde duas estradas se encontram, traçado como fileiras de caracteres únicos, um caractere por bloco.

`<namespace>/pathintersects/*.json`

O caminho do arquivo é a chave de registro do desenho, que `villagePathIntersects` então nomeia.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:wool@4" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Chave    | Valor                                | Padrão            | O que faz                                                                                                                                                                                                                                                                                   |
| -------- | ------------------------------------ | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`   | texto                                | o nome do arquivo | O nome usado no log                                                                                                                                                                                                                                                                         |
| `weight` | int, 1 ou mais                       | `1`               | Fatia dos cruzamentos que este desenho ganha quando vários são listados                                                                                                                                                                                                                     |
| `legend` | objeto de um caractere para um bloco | nenhum            | Os caracteres que as fileiras podem usar além dos papéis abaixo. Um caractere que já é um papel é recusado com uma linha no log                                                                                                                                                             |
| `mouth`  | lista de textos                      | nenhum            | Fileiras pintadas em cada acesso, fora da estrada que cruza. A primeira fileira é a mais próxima do cruzamento e as demais seguem para fora. Os caracteres correm no sentido da largura da estrada e se repetem onde uma fileira é mais curta que a largura da estrada                      |
| `corner` | lista de textos                      | nenhum            | Fileiras pintadas dentro do próprio cruzamento. A primeira fileira é a mais próxima da borda da estrada que cruza e, dentro de uma fileira, o primeiro caractere é o mais próximo da borda da própria estrada, avançando para dentro. Uma célula que o desenho não alcança é deixada em paz |

Cinco caracteres são papéis e não blocos, então acompanham o que quer que a estrada já tenha como acabamento: `r` é a superfície da estrada, `l` a linha de borda, `s` a calçada, `.` deixa o bloco exatamente como estava, e `c` é reservado e pinta a superfície da estrada. Um papel cujo bloco o pacote nunca definiu recua para a superfície da estrada, e qualquer outro caractere é procurado na `legend`, recuando também para a superfície da estrada.

Qual desenho um cruzamento recebe é calculado a partir da seed do mundo e da posição do próprio cruzamento, de modo que o mesmo mundo sempre pinta os mesmos cruzamentos. Um desenho só é pintado onde três ou mais ruas se encontram, em um cruzamento ou na praça de um poço; duas ruas que se encontram resultam em um cotovelo simples.

#### Pontes e cais de vilas

*vilas*

| Configuração                     | Tipo   | Padrão                                     | O que faz                                                                                                                                                                                                                                                                                               |
| -------------------------------- | ------ | ------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | bloco  | vazio                                      | A própria superfície onde o terreno é rocha nua, e os pilares e pernas sob uma estrada sobre a água. Vazio mantém o cascalho do vanilla, arenito em vilas de deserto                                                                                                                                    |
| `villagePathBridgeBlock`         | bloco  | vazio                                      | Com o que uma estrada atravessa a água. Vazio mantém as tábuas do vanilla                                                                                                                                                                                                                               |
| `villagePathBridgeBarrierBlock`  | bloco  | vazio                                      | Barreiras empilhadas ao longo das duas bordas do tabuleiro de uma ponte. Vazio não constrói nenhuma                                                                                                                                                                                                     |
| `villagePathBridgeBarrierHeight` | número | `1`                                        | Quantos blocos de altura essas barreiras têm                                                                                                                                                                                                                                                            |
| `villagePathBridgeSidewalkBlock` | bloco  | vazio                                      | Reveste a calçada onde uma estrada cruza a água. Vazio leva o bloco normal da calçada para o outro lado                                                                                                                                                                                                 |
| `villagePathBridgeDrop`          | número | `0`                                        | A que distância do chão o nível de uma estrada precisa ficar para que o vão sob ela seja coberto por ponte em vez de aterrado. `0` mantém as estradas no chão: elas só fazem ponte sobre a água e nada mais. `3` é a regra que um viaduto ferroviário segue. Isso muda o nível, não apenas o acabamento |
| `villagePathBridgeFrameBlock`    | bloco  | vazio                                      | Uma estrutura aérea sobre uma ponte longa: um poste de cada lado do tabuleiro e uma viga por cima. Cada estrutura leva um pilar até o chão sob o tabuleiro, e nenhum poste de luz é erguido na fileira em que ela está. Vazio não constrói nenhuma                                                      |
| `villagePathBridgeFrameTopBlock` | bloco  | vazio                                      | A viga no topo dessa estrutura. Vazio usa `villagePathBridgeFrameBlock`                                                                                                                                                                                                                                 |
| `villagePathBridgeFrameHeight`   | número | `4`                                        | Quantos blocos de espaço livre a estrutura deixa sobre o tabuleiro, ficando a viga um bloco acima disso                                                                                                                                                                                                 |
| `villagePathBridgeFrameRun`      | número | `24`                                       | A quantas fileiras de distância ficam as estruturas quando uma ponte é longa o bastante para várias                                                                                                                                                                                                     |
| `villagePathBridgeFrameLeast`    | número | `24`                                       | O menor trecho em ponte que recebe uma estrutura. Uma ponte mais curta fica lisa                                                                                                                                                                                                                        |
| `villagePathPiers`               | lista  | nenhum                                     | Estilos de cais para uma estrada que termina sem saída sobre a água, listados abaixo. O trecho final em ponte vira um cais; várias entradas sorteiam um estilo por cais. Vazio deixa essa ponte como uma ponte comum                                                                                    |
| `villagePathPierCargo`           | lista  | nenhum                                     | Carga posta ao longo do lado interno das grades de um cais, como entradas ponderadas listadas abaixo. Toda segunda fileira de todo cais sorteia a lista em cada lado, então os pesos decidem o quanto um cais parece cheio. Vazio deixa os cais vazios                                                  |
| `villagePathPierLoot`            | texto  | `resourcedatapackloader:chests/pier_cargo` | A tabela de saque com que a carga que tem inventário é preenchida, sorteada na primeira vez em que é aberta. Vazio deixa essa carga vazia                                                                                                                                                               |

**Um tabuleiro nivelado.** Toda ponte fica em uma única altura de ponta a ponta, qualquer que seja a altura das duas margens; a estrada de cada lado sobe em rampa para encontrá-la.

**Uma queda seca.** Uma estrada aterra uma depressão e faz ponte somente sobre a água, a menos que `villagePathBridgeDrop` indique uma altura: uma fileira cujo nível fica a mais desse número de blocos acima do chão é então coberta por um tabuleiro sobre pernas, à maneira de um viaduto ferroviário que cruza uma ravina. Isso muda o nível em vez do acabamento, de modo que uma vila gerada com ele não é igual a uma gerada sem.

**Estruturas aéreas.** Um trecho em ponte de `villagePathBridgeFrameLeast` fileiras ou mais leva estruturas sobre o tabuleiro assim que `villagePathBridgeFrameBlock` nomeia um bloco: um poste de cada lado e uma viga por cima, com `villagePathBridgeFrameHeight` blocos de espaço livre sob ela. Várias ficam em uma ponte longa, a `villagePathBridgeFrameRun` fileiras de distância e distribuídas simetricamente em torno do meio do trecho, de modo que a mesma ponte sempre leva as mesmas estruturas. Uma fileira em que outra estrada cruza a ponte fica aberta, e um cais não leva estrutura alguma — um molhe não é uma ponte.

**Cais.** Uma estrada que avança sobre a água e termina no nada vira um cais em vez de uma ponte para lugar nenhum, assim que `villagePathPiers` nomeia pelo menos um estilo. Várias entradas sorteiam um estilo por cais, a partir da seed do mundo e da ponta do cais, de modo que o mesmo mundo sempre constrói o mesmo cais. Todo cais fica sobre estacas do bloco de suporte, cravadas até o leito abaixo nas duas bordas do tabuleiro a cada quarta fileira, qualquer que seja o estilo. O tabuleiro é o bloco de ponte, as grades e postes são o bloco de barreira, e as estacas são o bloco de suporte.

| Valor       | O que faz                                                                                                           |
| ----------- | ------------------------------------------------------------------------------------------------------------------- |
| `railed`    | Mantém o tabuleiro inteiro, liso, sem linhas nem faixa de calçada, e fecha a ponta distante com o bloco de barreira |
| `pilings`   | Abre as barreiras laterais em postes a cada quarta fileira, sobre esses mesmos suportes                             |
| `boardwalk` | Estreita o tabuleiro até a largura do núcleo da estrada                                                             |

**Carga do cais.** `villagePathPierCargo` põe carga em um cais. Toda segunda fileira sorteia a lista uma vez em cada lado, uma coluna para dentro das grades, o que deixa o meio do tabuleiro livre para andar, nunca lota a fileira da ponta com grade, e impede que duas cargas fiquem lado a lado, já que dois baús encostados formariam um único baú duplo. Uma pilha só é assentada onde todos os blocos dela cabem, e nomear o mesmo bloco duas vezes em alturas diferentes é como um cais ganha pilhas de tamanhos variados.

| Valor                       | O que faz                                                            |
| --------------------------- | -------------------------------------------------------------------- |
| `<block>=<weight>`          | Um bloco e sua fatia dos pontos, posto com um de altura              |
| `<block>=<weight>,<height>` | O mesmo, empilhado com essa quantidade de blocos de altura, de 1 a 8 |
| `empty=<weight>`            | A fatia do tabuleiro deixada livre                                   |

Um bloco que leva um inventário de saque, um baú entre eles, é preenchido a partir de `villagePathPierLoot`, sorteado na primeira vez em que um jogador o abre, como um baú do vanilla. A tabela integrada é sucata marinha fácil de reunir. Um pacote a substitui trazendo seu próprio `loot_tables/chests/pier_cargo.json` sob o namespace `resourcedatapackloader`, ou nomeando uma tabela própria.

#### Túneis de vilas

*vilas*

| Configuração                  | Tipo   | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                                          |
| ----------------------------- | ------ | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | bloco  | vazio  | Reveste uma estrada onde ela atravessa uma colina em vez de abri-la a céu aberto: as paredes de cada lado da perfuração e o teto sobre ela. Vazio não perfura túneis, e a estrada corta a colina como antes                                                                                                                                                                        |
| `villagePathTunnelDepth`      | número | `10`   | Quanto terreno precisa ficar sobre a superfície da estrada para que um trecho seja perfurado em vez de cortado. Uma elevação enterrada a essa profundidade por doze fileiras ou mais é mantida nivelada e perfurada, com suas aproximações mais rasas cortadas a céu aberto; uma lombada mais curta é cortada como antes. Só conta quando `villagePathTunnelBlock` nomeia um bloco |
| `villagePathTunnelLightBlock` | bloco  | vazio  | Uma luz embutida no teto do túnel ao longo da sua linha central. Vazio não ilumina                                                                                                                                                                                                                                                                                                 |
| `villagePathTunnelLightRun`   | número | `8`    | A quantos blocos de distância ficam essas luzes. Ancorado nas coordenadas do mundo, de modo que as luzes de uma peça de estrada continuam na seguinte; um túnel curto demais para alcançar um desses pontos é iluminado uma vez, no meio                                                                                                                                           |

**Túneis.** Sem um bloco de túnel, uma estrada que encontra uma colina sobe por ela, no máximo um bloco por fileira, e não corta mais fundo que dois blocos em uma elevação curta. Assim que `villagePathTunnelBlock` nomeia um bloco, uma elevação que fica `villagePathTunnelDepth` ou mais sobre a estrada por pelo menos doze fileiras é perfurada: a estrada mantém o nível do lado mais alto durante toda a elevação, toda fileira com tanto terreno por cima ganha uma perfuração de quatro blocos de altura com o bloco de revestimento nas paredes e no teto, e as fileiras mais rasas antes dos portais são cortadas a céu aberto como aproximação. Uma estrada que encontra a face de uma montanha, e não uma colina que dá para ver além, também não é escalada: ela mantém o nível em que chega e procura o outro lado, até 98 fileiras além de onde a peça teria terminado. Se o encontra nesse alcance, com o terreno entre os dois livre de outras peças, a peça é alongada para sair no portal oposto, de modo que um túnel sempre atravessa. Se não o encontra, a estrada para ao pé da montanha e nunca entra nela. A rua inteira atravessa, faixas, linhas e calçadas, iluminada pelo teto com `villagePathTunnelLightBlock` a cada `villagePathTunnelLightRun` blocos, enquanto postes de luz e a decoração do acostamento terminam nos portais. Um cruzamento nunca é perfurado, então uma rua transversal sempre encontra a estrada a céu aberto. Nenhum terreno é assentado ao longo de um trecho que a estrada vai perfurar e nenhuma rua se ramifica dele, então uma casa nunca fica de frente para um túnel e nenhum cruzamento é aberto em um; um distrito que não encontra espaço para seus terrenos em outro lugar assenta menos ruas ali.

#### Esgotos de vilas

*vilas*

| Configuração               | Tipo          | Padrão            | O que faz                                                                                                                                                                                                                                                                                                                                                                    |
| -------------------------- | ------------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | nome de bloco | nenhum            | O bloco com que um esgoto é revestido sob as ruas e vielas de uma vila: seu piso, suas duas paredes e seu teto. Vazio não cava esgotos                                                                                                                                                                                                                                       |
| `villageSewerDepth`        | número        | `8`               | A que profundidade sob a superfície da própria rua fica o piso do esgoto. O esgoto acompanha a rua sob a qual corre, então uma rua que sobe leva um esgoto que sobe                                                                                                                                                                                                          |
| `villageSewerHeight`       | número        | `3`               | Quantos blocos de espaço livre ficam sobre a passarela                                                                                                                                                                                                                                                                                                                       |
| `villageSewerWidth`        | número        | `5`               | Qual a largura do esgoto, contada no sentido transversal incluindo suas duas paredes. Um número par é arredondado para cima para que o canal mantenha o meio                                                                                                                                                                                                                 |
| `villageSewerWaterBlock`   | nome de bloco | `minecraft:water` | O que preenche o canal no meio. Vazio deixa o canal seco                                                                                                                                                                                                                                                                                                                     |
| `villageSewerWalkBlock`    | nome de bloco | nenhum            | Com que se reveste a superfície das passarelas de cada lado do canal. Vazio anda sobre o bloco de revestimento                                                                                                                                                                                                                                                               |
| `villageSewerLightBlock`   | nome de bloco | nenhum            | O bloco embutido no teto sobre o canal como luz. Vazio não ilumina                                                                                                                                                                                                                                                                                                           |
| `villageSewerLightRun`     | número        | `8`               | A quantos blocos de distância ficam essas luzes. Ancorado nas coordenadas do mundo, de modo que as luzes de uma peça de estrada continuam na seguinte                                                                                                                                                                                                                        |
| `villageSewerLadderBlock`  | nome de bloco | nenhum            | O bloco pelo qual se sobe um poço de acesso, posto ao longo do poço da rua até a passarela do esgoto. Vazio deixa o poço aberto                                                                                                                                                                                                                                              |
| `villageSewerCoverBlock`   | nome de bloco | nenhum            | O bloco que cobre um bueiro, posto rente ao chão em uma rua leste-oeste onde quer que uma rua ou viela a encontre, e na praça onde essa rua cruza o circuito do esgoto. Um alçapão de madeira é a escolha usual: um de ferro recebe sinal de redstone e nenhum jogador consegue abri-lo à mão, o que fecha o esgoto para eles. Vazio deixa a boca do poço aberta             |
| `villageSewerMossBlock`    | nome de bloco | nenhum            | Um segundo bloco misturado ao revestimento aqui e ali, por exemplo pedra musgosa entre pedra lisa. Vazio reveste o esgoto com um único bloco do início ao fim                                                                                                                                                                                                                |
| `villageSewerMossChance`   | 0 a 100       | `25`              | Qual porcentagem dos blocos de revestimento sai como esse segundo bloco. Sorteado por posição de bloco a partir da seed do mundo, de modo que o mesmo esgoto sempre sai igual                                                                                                                                                                                                |
| `villageSewerVineBlock`    | nome de bloco | nenhum            | Um bloco pendurado no lado de dentro das paredes do esgoto aqui e ali, por exemplo trepadeiras. Ele se agarra à parede em que estiver encostado. Vazio não pendura nada                                                                                                                                                                                                      |
| `villageSewerVineChance`   | 0 a 100       | `20`              | Qual porcentagem das células ao lado de uma parede o leva. Sorteado por posição de bloco a partir da seed do mundo, de modo que o mesmo esgoto sempre pendura igual                                                                                                                                                                                                          |
| `villageSewerWellEntrance` | booleano      | `true`            | `true`: um anel de esgoto sob o anel da praça em volta do poço, com o esgoto de toda rua passando por ele, e um bueiro na praça descendo até o anel em cada lado onde uma rua leste-oeste o cruza, de modo que os esgotos formam um sistema conectado com uma entrada no centro da cidade. `false`: o esgoto de cada rua termina no poço e a praça não tem acesso para baixo |

**Esgotos.** Nomear `villageSewerBlock` cava um esgoto sob toda rua e viela, `villageSewerDepth` blocos abaixo da superfície da própria rua. Ele não é uma rede à parte: acompanha as estradas, então onde as ruas vão o esgoto vai, vira onde elas viram, sobe onde elas sobem, e dois esgotos se encontram sob um cruzamento porque as ruas acima deles se encontram; onde uma rua ou viela termina contra outra estrada, o esgoto dela segue por baixo dessa estrada para se juntar ao da outra. Um bulbo de beco circular e uma fileira levada sobre uma ponte não levam esgoto. A seção é um piso revestido, um canal no meio preenchido com `villageSewerWaterBlock`, uma passarela de cada lado revestida com `villageSewerWalkBlock`, `villageSewerHeight` blocos de espaço livre e um teto revestido, com `villageSewerWidth` de largura no sentido transversal incluindo suas duas paredes. `villageSewerLightBlock` embute uma luz no teto sobre o canal a cada `villageSewerLightRun` blocos. Um esgoto nunca sobe o bastante para perturbar a rua sobre ele, e um trecho sem espaço entre a estrada e o piso do mundo é pulado em vez de espremido.

#### Ferrovias de vilas

*vilas*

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

Uma linha ferroviária é um trecho reto de trilhos que cruza a vila inteira em um eixo e segue além da última peça em cada ponta. Ela é assentada antes da primeira rua, então a cidade cresce ao redor dela: nenhuma casa fica sobre a linha, uma rua só pode cruzá-la em linha reta, e nada se ramifica dela. Como as estradas, precisa de `terrainAdaptation`. `villageRailLines` é `0` por padrão, o que não assenta nenhuma e deixa uma vila exatamente como era.

| Configuração                     | Tipo                 | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                                                          |
| -------------------------------- | -------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | número               | `0`    | Quantas linhas passam por cada vila. `0` não assenta nenhuma                                                                                                                                                                                                                                                                                                                                       |
| `villageRailSpacing`             | número               | `48`   | O mínimo de blocos de terreno livre entre o leito de uma linha e o da seguinte da mesma vila. `1` as assenta a um bloco de distância, que é como um pacote constrói um pátio de linhas paralelas                                                                                                                                                                                                   |
| `villageRailDirection`           | texto                | `any`  | Em que sentido as linhas correm: `ew` de leste a oeste, `ns` de norte a sul, `any` sorteia por vila. `e`, `w`, `n` e `s` são lidos do mesmo modo                                                                                                                                                                                                                                                   |
| `villageRailWidth`               | número               | `3`    | O mínimo que o leito ferroviário tem. `3` leva um trilho pelo meio e `5` leva dois; um leito para o qual se pedem mais trilhos do que isso comporta se alarga para abrigá-los                                                                                                                                                                                                                      |
| `villageRailTracks`              | número               | `0`    | Quantos trilhos um mesmo leito leva, lado a lado e a `villageRailTrackGap` de distância. **O leito se alarga para abrigar todos**, então três trilhos dividem um leito em vez de virar três linhas. `0` assenta um trilho em um leito com menos de cinco de largura e dois em um mais largo                                                                                                        |
| `villageRailTrackGap`            | número               | `2`    | A quantos blocos de distância ficam os trilhos de um leito, de centro a centro. `2`, o mínimo permitido, deixa um bloco de leito entre eles, o que impede que se curvem um para o outro como fazem trilhos encostados                                                                                                                                                                              |
| `villageRailBlock`               | bloco                | vazio  | O trilho. Vazio assenta trilhos do vanilla, sobre os quais os carrinhos de minas andam; qualquer outro bloco é assentado como está                                                                                                                                                                                                                                                                 |
| `villageRailTrackSeat`           | `auto`, `on` ou `in` | `auto` | Onde o trilho se assenta. `auto` assenta um bloco de trilho sobre o leito e embute qualquer outro bloco rente à superfície do leito; `on` sempre o assenta sobre o leito; `in` sempre o embute no leito. Um trilho embutido no leito é como um pacote dá a um trilho a aparência de blocos de ferro ou lajes em vez de trilhos de carrinho, e uma passagem de nível então corre rente ao pavimento |
| `villageRailBedBlock`            | bloco                | vazio  | O leito sob o trilho. Vazio assenta cascalho                                                                                                                                                                                                                                                                                                                                                       |
| `villageRailTieBlock`            | bloco                | vazio  | O dormente assentado através do leito a cada `villageRailTieRun` fileiras. Vazio assenta tábuas                                                                                                                                                                                                                                                                                                    |
| `villageRailTieRun`              | número               | `2`    | A quantas fileiras de distância ficam os dormentes                                                                                                                                                                                                                                                                                                                                                 |
| `villageRailShoulderBlock`       | bloco                | vazio  | Reveste as colunas mais externas do leito, um caminho de manutenção ao lado do trilho e a resposta da ferrovia à calçada de uma estrada. Vazio não assenta nenhum                                                                                                                                                                                                                                  |
| `villageRailShoulderWidth`       | número               | `1`    | Quantas colunas de largura tem esse acostamento em cada lado, acrescentadas por fora de `villageRailWidth`                                                                                                                                                                                                                                                                                         |
| `villageRailPowerBlock`          | bloco                | vazio  | O trilho energizado embutido na linha a cada `villageRailPowerRun` fileiras. Vazio usa um trilho energizado do vanilla; um bloco que não seja trilho é simplesmente assentado ali                                                                                                                                                                                                                  |
| `villageRailPowerBase`           | bloco                | vazio  | O que fica sob um trilho energizado para alimentá-lo. Vazio usa um bloco de redstone                                                                                                                                                                                                                                                                                                               |
| `villageRailPowerRun`            | número               | `0`    | A cada tantas fileiras, um trilho energizado sobre um bloco de redstone é embutido em uma linha de trilhos do vanilla, para que o carrinho continue rolando. `0` não energiza nenhum, e qualquer trilho que não seja do vanilla o ignora                                                                                                                                                           |
| `villageRailSupportBlock`        | bloco                | vazio  | Os postes sob um cavalete. Vazio usa troncos                                                                                                                                                                                                                                                                                                                                                       |
| `villageRailDeckBlock`           | bloco                | vazio  | O tabuleiro sobre o qual um cavalete leva o leito. Vazio usa tábuas                                                                                                                                                                                                                                                                                                                                |
| `villageRailBarrierBlock`        | bloco                | vazio  | Barreiras ao longo das duas bordas do tabuleiro de um cavalete. Vazio não ergue nenhuma                                                                                                                                                                                                                                                                                                            |
| `villageRailBridgeFrameBlock`    | bloco                | vazio  | Uma estrutura aérea sobre um cavalete longo: um poste de cada lado do tabuleiro e uma viga por cima. Toda fileira que leva uma também leva seus postes de apoio até o leito. Vazio não constrói nenhuma                                                                                                                                                                                            |
| `villageRailBridgeFrameTopBlock` | bloco                | vazio  | A viga no topo dessa estrutura. Vazio usa `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                                                                            |
| `villageRailBridgeFrameHeight`   | número               | `4`    | Quantos blocos de espaço livre a estrutura deixa sobre o tabuleiro, ficando a viga um bloco acima disso                                                                                                                                                                                                                                                                                            |
| `villageRailBridgeFrameRun`      | número               | `24`   | A quantas fileiras de distância ficam as estruturas quando um cavalete é longo o bastante para várias                                                                                                                                                                                                                                                                                              |
| `villageRailBridgeFrameLeast`    | número               | `24`   | O menor cavalete que recebe uma estrutura. Um cavalete mais curto fica liso                                                                                                                                                                                                                                                                                                                        |
| `villageRailTunnelBlock`         | bloco                | vazio  | Reveste as paredes e o teto onde a linha atravessa uma colina. Vazio não perfura túneis e corta toda colina a céu aberto                                                                                                                                                                                                                                                                           |
| `villageRailTunnelDepth`         | número               | `6`    | Quanto terreno precisa ficar sobre o leito para que um trecho seja perfurado em vez de cortado. Precisa de `villageRailTunnelBlock`                                                                                                                                                                                                                                                                |
| `villageRailTunnelLightBlock`    | bloco                | vazio  | Uma luz embutida no teto de um túnel ferroviário ao longo da sua linha central. Vazio não ilumina                                                                                                                                                                                                                                                                                                  |
| `villageRailTunnelLightRun`      | número               | `8`    | A quantos blocos de distância ficam essas luzes do túnel, ancoradas nas coordenadas do mundo para que as peças concordem                                                                                                                                                                                                                                                                           |
| `villageRailClimb`               | número               | `8`    | Quantas fileiras a linha corre nivelada para cada bloco que sobe ou desce. `1` a inclina tão íngreme quanto uma estrada                                                                                                                                                                                                                                                                            |
| `villageRailTail`                | número               | `48`   | Até onde a linha segue além da última peça da vila em cada ponta                                                                                                                                                                                                                                                                                                                                   |

**Por onde passa uma linha.** As linhas correm em paralelo, no eixo que `villageRailDirection` nomeia, e são distribuídas a partir da praça do poço, uma por vez, primeiro de um lado e depois do outro, cada uma mantendo pelo menos `villageRailSpacing` blocos de terreno entre o seu leito e o da linha seguinte. Uma linha nunca passa pela praça nem por um terreno: ela é assentada antes da primeira rua, então toda rua e casa da vila são colocadas ao redor dela, e é aparada até a vila crescida mais `villageRailTail` em cada ponta depois que a vila está organizada.

**Declive.** Uma ferrovia não sobe como uma estrada. Seu leito acompanha o terreno suavizado ao longo de um trecho longo e muda de nível em um bloco no máximo a cada `villageRailClimb` fileiras. Onde o terreno cai mais de três blocos, a linha corre sobre um cavalete, `villageRailDeckBlock` sobre postes de `villageRailSupportBlock` a cada quatro fileiras, tanto sobre a água quanto sobre uma ravina. Onde o terreno sobe, a linha é cortada a céu aberto, ou perfurada com `villageRailTunnelBlock` assim que o terreno sobre o leito atinge `villageRailTunnelDepth` de profundidade por doze fileiras ou mais. Quatro blocos são mantidos livres sobre o leito ao longo de toda a linha. Um cavalete fica em uma única altura de ponta a ponta, e o leito de cada lado sobe em rampa para encontrar essa altura; onde manter um cavalete nivelado e a taxa de subida discordam, o nível vence e a rampa ao lado pode dar degraus antes do que `villageRailClimb` indica. Um cavalete de `villageRailBridgeFrameLeast` fileiras ou mais leva estruturas aéreas assim que `villageRailBridgeFrameBlock` nomeia um bloco, a `villageRailBridgeFrameRun` fileiras de distância e distribuídas simetricamente em torno do meio do cavalete, e toda fileira que leva uma leva junto os seus postes de apoio até o leito. Uma fileira em que uma estrada cruza a linha fica aberta.

**Cruzamentos.** Uma rua cruza uma linha em linha reta e segue livre além das duas bordas do leito por sete blocos ou mais. Uma rua que terminaria na linha ou dentro desses sete blocos é levada adiante através dela quando seu declive permite, e do contrário é interrompida sete blocos antes do leito; uma rua que começaria na linha ou correria ao longo dela é recusada. Em um cruzamento, a rua é nivelada pela linha, nunca o contrário, e sobe em rampa até esse nível com sua própria inclinação transitável de cada lado. O pavimento mantém a superfície e o trilho corre sobre ela um bloco acima, de modo que um carrinho cruza a estrada e um aldeão cruza o trilho. Uma linha perfurada através de uma colina não é cruzada de forma alguma: a rua passa por cima do túnel.

**Degraus de porta.** Com `terrainAdaptation` `true`, nenhuma construção da vila assenta um bloco de escada fora da sua própria caixa: as escadas de entrada que o vanilla coloca diante de uma porta são omitidas, já que a frente da estrada e o avental do terreno levam o chão até a porta por conta própria.

**Trilho.** Com `villageRailBlock` vazio, o trilho é o trilho do vanilla voltado ao longo da linha, e `villageRailPowerRun` coloca um trilho energizado sobre um bloco de redstone a cada tantas fileiras para que um carrinho percorra a linha inteira. Um pacote que quer blocos de ferro, barras ou qualquer outra coisa os nomeia em vez disso, e a linha é revestida com esse bloco como está.

#### Metrôs de vilas

*vilas*

| Configuração                    | Tipo   | Padrão | O que faz                                                                                                                                                                                                   |
| ------------------------------- | ------ | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | número | `0`    | Quantas linhas ferroviárias subterrâneas uma vila cava. 0 não cava nenhuma e não sorteia nada, de modo que a vila é organizada exatamente como seria sem elas                                               |
| `villageSubwayDepth`            | número | `24`   | A que profundidade sob a superfície fica o leito. A linha é nivelada a partir do terreno acima dela, então acompanha o relevo àquela profundidade em vez de correr plana                                    |
| `villageSubwaySpacing`          | número | `64`   | A que distância umas das outras ficam as linhas de metrô de uma vila                                                                                                                                        |
| `villageSubwayDirection`        | texto  | `any`  | Em que sentido as linhas de metrô correm: `ew` de leste a oeste, `ns` de norte a sul, ou `any` para sortear por vila                                                                                        |
| `villageSubwayWidth`            | número | `3`    | Qual a largura do leito, antes dos acostamentos                                                                                                                                                             |
| `villageSubwayTracks`           | número | `0`    | Quantos trilhos paralelos o leito leva. 0 toma quantos a largura permitir                                                                                                                                   |
| `villageSubwayTrackGap`         | número | `2`    | A que distância ficam os trilhos paralelos                                                                                                                                                                  |
| `villageSubwayBlock`            | bloco  | vazio  | O bloco do trilho. Vazio assenta trilhos do vanilla                                                                                                                                                         |
| `villageSubwayTrackSeat`        | texto  | `auto` | Se o trilho fica sobre o leito, embutido nele, ou `auto` para deixar o bloco decidir                                                                                                                        |
| `villageSubwayBedBlock`         | bloco  | vazio  | O bloco de que o leito é feito. Vazio usa cascalho                                                                                                                                                          |
| `villageSubwayTieBlock`         | bloco  | vazio  | O bloco assentado através do leito como dormentes. Vazio usa tábuas                                                                                                                                         |
| `villageSubwayTieRun`           | número | `2`    | A quantos blocos de distância ficam os dormentes                                                                                                                                                            |
| `villageSubwayShoulderBlock`    | bloco  | vazio  | O bloco de cada lado do leito. Vazio não deixa acostamento                                                                                                                                                  |
| `villageSubwayShoulderWidth`    | número | `1`    | Qual a largura desse acostamento                                                                                                                                                                            |
| `villageSubwayPowerBlock`       | bloco  | vazio  | O bloco do trilho energizado. Vazio usa o trilho energizado do vanilla                                                                                                                                      |
| `villageSubwayPowerBase`        | bloco  | vazio  | O bloco posto sob um trilho energizado para acioná-lo. Vazio usa um bloco de redstone                                                                                                                       |
| `villageSubwayPowerRun`         | número | `0`    | A quantos blocos de distância ficam os trilhos energizados. 0 não assenta nenhum                                                                                                                            |
| `villageSubwayTunnelBlock`      | bloco  | vazio  | O bloco com que a perfuração é revestida: as paredes de cada lado e o teto sobre ela. Vazio cava a perfuração e suas estações sem revestimento                                                              |
| `villageSubwayTunnelLightBlock` | bloco  | vazio  | O bloco embutido no teto do túnel como luz. Vazio não ilumina                                                                                                                                               |
| `villageSubwayTunnelLightRun`   | número | `8`    | A quantos blocos de distância ficam essas luzes, ancoradas nas coordenadas do mundo para que as peças concordem                                                                                             |
| `villageSubwayClimb`            | número | `8`    | Quantos blocos uma linha corre antes de poder subir ou descer um bloco                                                                                                                                      |
| `villageSubwayTail`             | número | `48`   | Até onde, além das peças da própria vila, uma linha corre antes de parar                                                                                                                                    |
| `villageSubwaySurfaces`         | número | `25`   | A chance em cem de uma linha de metrô subir à superfície em uma ponta e seguir dali como uma ferrovia comum, túnel atrás e trilho aberto adiante. `0` mantém todo metrô enterrado em todo o seu comprimento |

**Saindo à superfície.** `villageSubwaySurfaces` é a chance em cem de uma linha, em vez de ficar enterrada de ponta a ponta, subir à superfície em uma ponta e seguir dali como uma ferrovia comum — túnel atrás, trilho aberto adiante. A subida obedece a `villageSubwayClimb`, um bloco por essa quantidade de fileiras, então uma linha de `villageSubwayDepth` de profundidade gasta profundidade vezes subida em fileiras só na rampa e precisa de um bom trecho além dela para valer o nome; uma linha sem espaço para os dois simplesmente fica no subsolo. Em uma linha curta que leva uma estação, aumentar `villageSubwayClimb` é o que abre espaço para os dois.

#### Estações de metrô

*vilas*

| Configuração                 | Tipo   | Padrão                 | O que faz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ---------------------------- | ------ | ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | número | `0`                    | Quantos blocos de comprimento tem a câmara de uma estação, centralizada na fileira em que a linha passa mais perto do poço. 0 não constrói estação alguma                                                                                                                                                                                                                                                                                                                                                             |
| `villageSubwayStationRun`    | número | `0`                    | A quantos blocos de distância ficam as demais estações ao longo da linha, além da que fica no poço. Cada uma desliza um pouco ao longo da linha para achar um terreno que a comporte e é omitida onde nenhum comporta. 0 constrói somente aquela                                                                                                                                                                                                                                                                      |
| `villageSubwayStationRepeat` | número | `12`                   | Quantas camadas de uma construção de estação se repetem, de modo que uma construção sirva a qualquer profundidade: o poço cresce por cópias inteiras dessa faixa e o corredor absorve o que sobra. Precisa ser uma volta inteira da escada ou os lances não se encontram. `0` nunca faz a construção crescer                                                                                                                                                                                                          |
| `villageSubwayStationFoot`   | número | `4`                    | Quantas camadas na base de uma construção de estação são assentadas uma única vez, antes da parte que se repete. O piso e a porta para a plataforma ficam aqui                                                                                                                                                                                                                                                                                                                                                        |
| `villageSubwayPlatformWidth` | número | `3`                    | O quanto a câmara se abre de cada lado do leito para formar uma plataforma                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villageSubwayPlatformBlock` | bloco  | vazio                  | O bloco com que a plataforma é revestida no piso. Vazio reveste o piso com o revestimento do túnel                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villageSubwayStation`       | texto  | vazio                  | O arquivo de estrutura de que toda estação é construída, nomeado como `mypack:subway_station` e lido da pasta `structures` desse pacote. Seus blocos são assentados como foram construídos, com esponja representando o revestimento do túnel, e suas células de ar são escavadas, de modo que o que existe no subsolo é a construção e não uma descrição dela. Uma linha só recebe estações quando isto nomeia uma construção que carrega: vazio, ou um nome que não pode ser carregado, não constrói estação alguma |
| `villageSubwayRailingBlock`  | bloco  | `minecraft:iron_bars`  | O bloco posto como grade ao redor da cabeceira da escada de uma estação onde ela se abre para a rua, para que ninguém caia no poço. Vazio deixa a cabeceira sem grade                                                                                                                                                                                                                                                                                                                                                 |
| `villageSubwayBenchBlock`    | bloco  | `minecraft:oak_stairs` | O assento dos bancos postos na plataforma de uma estação e ao lado da cabeceira da escada. Um bloco de escada é virado de costas para a linha e se lê como um banco; qualquer bloco serve. Vazio omite os bancos                                                                                                                                                                                                                                                                                                      |
| `villageSubwayBenchEndBlock` | bloco  | `minecraft:log`        | Os braços em cada ponta de um banco de estação. Vazio deixa o assento nu nas duas pontas                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villageSubwayBenchLength`   | número | `5`                    | Qual o comprimento de um banco de estação, braços incluídos. `0` omite os bancos                                                                                                                                                                                                                                                                                                                                                                                                                                      |

**Estações.** Uma linha de metrô recebe uma estação onde passa mais perto do poço, assim que `villageSubwayStationLength` é definido e `villageSubwayStation` nomeia uma construção que carrega, e outras a cada `villageSubwayStationRun` blocos ao longo dela. Cada uma desliza alguns blocos para um lado ou outro para achar um ponto que o terreno comporte, mantém distância das estações já reservadas e é simplesmente omitida onde nada viável está por perto, de modo que uma linha nunca leva uma câmara sem acesso. A câmara é o leito aberto `villageSubwayPlatformWidth` de cada lado, com o piso de `villageSubwayPlatformBlock`, paredes e teto no revestimento do túnel, e iluminada pelos próprios `villageSubwayTunnelLightBlock` e `villageSubwayTunnelLightRun` do túnel. Da plataforma, um corredor leva a um poço de escada que sobe até a rua ao lado da estrada, nunca por baixo dela, e nunca pela praça do poço nem por uma casa; onde a subida é longa demais para ir em linha reta, o corredor primeiro volta ao longo da câmara. Uma grade de `villageSubwayRailingBlock` cerca a cabeceira da escada ao nível da rua, com a ponta mais próxima deixada aberta como entrada, e um banco de `villageSubwayBenchBlock` com braços de `villageSubwayBenchEndBlock`, de comprimento `villageSubwayBenchLength`, fica na plataforma e de novo ao lado da cabeceira da escada.

**Construindo a estação à mão.** `villageSubwayStation` nomeia o arquivo de estrutura de que toda estação é construída, e sem ele nenhuma estação é construída. É como um pacote traz uma forma que alguém construiu em vez de uma descrita em configurações. Construa-a em um mundo, marque a estrutura em qualquer bloco, exporte-a e coloque-a no pacote: seus blocos são assentados como foram construídos, com esponja representando o revestimento do túnel, e suas células de ar são escavadas. Uma construção serve a qualquer profundidade porque o meio dela se repete — `villageSubwayStationFoot` camadas são assentadas uma vez na base, levando o piso e a porta para a plataforma, depois cópias inteiras das próximas `villageSubwayStationRepeat` camadas se empilham até a construção chegar à rua. Essa faixa precisa ser uma volta inteira da escada ou os lances não se encontram onde duas cópias se juntam. A construção traz a sua própria abertura para a rua.

#### Ligações ferroviárias

*vilas*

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

As ligações ferroviárias unem vilas vizinhas em uma única rede. As vilas são fundadas uma por célula da grade de vilas (`structureSpacing`), e uma ligação corre ao longo da junção entre duas células: a primeira linha de cada vila segue além da sua cauda como um ramal, reto até a junção, e encontra um tronco assentado ao longo da junção em ângulo reto. O tronco corre de um ramal ao outro e nunca além de nenhum dos dois. Precisa de `villageRailLines`, ou de `villageSubwayLines` em um pacote sem linhas de superfície, e `villageRailLinks` vem como `false` por padrão.

| Configuração                   | Tipo       | Padrão  | O que faz                                                                                                                                                                                            |
| ------------------------------ | ---------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | true/false | `false` | `true`: liga vilas vizinhas cujas primeiras linhas ficam de frente uma para a outra através de uma junção. `false`: vilas vizinhas não são ligadas por trilho                                        |
| `villageRailLinkLeast`         | número     | `128`   | A menor ligação assentada, ramal mais tronco mais ramal, em blocos                                                                                                                                   |
| `villageRailLinkMost`          | número     | `1024`  | A maior ligação assentada, ramal mais tronco mais ramal, em blocos                                                                                                                                   |
| `villageRailLinkBridgeMost`    | número     | `96`    | A maior ponte de que uma ligação pode precisar. Uma ligação sobre água mais larga ou uma queda mais funda não é assentada                                                                            |
| `villageRailLinkTunnelMost`    | número     | `192`   | O maior túnel de que uma ligação pode precisar onde `villageRailTunnelBlock` perfura túneis. Uma ligação que perfuraria mais longe não é assentada                                                   |
| `villageRailLinkStation`       | texto      | `both`  | A estação em cada ramal logo antes do tronco: `both` assenta uma plataforma de cada lado da linha, `one` uma única plataforma à esquerda de um trem que chega ao tronco, `none` não constrói nenhuma |
| `villageRailLinkStationLength` | número     | `16`    | Quantas fileiras de comprimento têm as plataformas da estação. `0` não constrói estações                                                                                                             |
| `villageRailLinkPlatformWidth` | número     | `3`     | Quantos blocos de largura tem cada plataforma                                                                                                                                                        |
| `villageRailLinkPlatformBlock` | bloco      | vazio   | O bloco de que as plataformas são construídas. Vazio usa tijolos de pedra                                                                                                                            |

**Quais vilas se ligam.** Duas vilas só se ligam quando estão em células vizinhas, suas primeiras linhas correm no eixo que cruza a junção entre elas, e a ligação inteira, medida de poço a poço ao longo do trilho, fica entre `villageRailLinkLeast` e `villageRailLinkMost` blocos. Cada parte da decisão é calculada a partir da seed e dos dois locais de vila, de modo que o resultado é o mesmo qualquer que seja a vila ou o chunk gerado primeiro. Uma ligação que não pode ser construída inteira não é assentada de forma alguma, nunca pela metade: uma que precisaria de uma ponte ou túnel mais longo do que as configurações permitem, passaria da borda do mundo, esbarraria em uma mansão da floresta, deixaria duas vilas mais próximas do que `structureSeparation` permite, ou levaria uma junção perto demais de um canto das células. Um tronco só é assentado em direção a uma vila que foi de fato fundada: quando um limite como `structureMost` barra a vizinha, ou ela cresce pequena demais para ser mantida, nem a metade do tronco nem o ramal além da cauda da própria vila são construídos. Vilas fixadas se ligam do mesmo modo, uma por célula; uma célula com duas fixadas não liga nenhuma das duas. As outras vilas mantêm distância do ramal e do tronco de uma ligação à medida que crescem, como mantêm distância umas das outras.

**Declive.** Ramais e troncos são linhas ferroviárias e são nivelados, atravessados por pontes, perfurados por túneis e cruzados exatamente como uma linha de vila, com `villageRailClimb` e as configurações de cavalete e túnel acima. Onde um ramal encontra o tronco, os dois ficam nivelados, e a estação ao lado também.

**O entroncamento.** Um ramal se junta apenas ao trilho próximo do tronco. Esse trilho é interrompido onde o meio do ramal o encontra, o trilho esquerdo do ramal se curva para a esquerda para dentro dele e o direito se curva para a direita, e o trilho distante segue reto. Com dois trilhos, o tronco no alto e o ramal vindo de baixo:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` é leito ferroviário e `o` é trilho. Onde os dois ramais chegariam a poucos blocos um do outro, a primeira linha da segunda vila se desloca para se alinhar com a primeira, e os dois se encontram em um cruzamento em vez disso: cada ramal se funde apenas ao seu próprio trilho próximo exatamente como acima, os dois trilhos do tronco são interrompidos no centro do ramal, e nenhum trilho cruza outro:

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

Um tronco de trilho único não tem um segundo trilho para dar ao outro ramal, então uma ligação cujos ramais se encontrariam de frente sobre um trilho único não é assentada. Com um trilho único, o trilho do ramal se curva para dentro do trilho do tronco em direção à esquerda, e o trilho do tronco além dessa curva termina contra ela. As curvas são definidas com suas formas fixas, de modo que o trilho do vanilla faz a curva onde o entroncamento é desenhado e em nenhum outro lugar.

**Estações.** As últimas fileiras de um ramal antes do entroncamento são uma estação: plataformas de `villageRailLinkPlatformBlock` niveladas com o trilho, com grade ao longo da borda externa usando `villageSubwayRailingBlock`, e um banco de `villageSubwayBenchBlock` na metade de cada plataforma.

**Metrôs.** Em um pacote apenas com linhas de metrô, a ligação leva a primeira linha de metrô de uma vila. A linha sai do chão em direção ao tronco, com a rampa de `villageSubwayDepth` vezes `villageSubwayClimb` fileiras de comprimento, e chega à estação e ao entroncamento na superfície; uma vila desse tipo se liga por um lado apenas, o da ligação mais curta, e o tronco é uma ferrovia de superfície construída com as configurações `villageRail`. Onde um ramal não tem espaço para essa rampa e sua estação, o tronco desce até o metrô: a ligação inteira, ramais e tronco, fica no subsolo em `villageSubwayDepth`, é construída com as configurações `villageSubway` e se encontra no mesmo entroncamento, sem estação.

#### Decoração de vilas

*vilas*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Configuração          | Tipo                   | Padrão | O que faz                                                                                                                                                                                                                          |
| --------------------- | ---------------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | lista de `name=weight` | nenhum | Espalha o worldgen próprio deste pacote ao longo dos acostamentos das estradas da vila. O nome é uma chave de registro de worldgen, o peso é a fatia dos pontos dessa entrada, e `empty=weight` é a fatia dos pontos deixada vazia |
| `villageDecorSpacing` | int, 1 a 16            | `3`    | O intervalo entre os pontos de decoração ao longo de cada lado de uma estrada da vila, em blocos. Limitado de 1 a 16. Um modelo mais largo que o espaçamento pode invadir o ponto vizinho                                          |

`villageDecor` espalha o worldgen próprio de um pacote ao longo dos acostamentos das estradas da vila, o que impede que uma vila se pareça com casas em meio a grama nua. Cada entrada é `name=weight`: o nome é uma chave de registro de worldgen, `mypack:street_flowers`, e o peso é a fatia dos pontos dessa entrada. O nome `empty` é a fatia dos pontos deixada vazia, e é a que mais importa acertar, porque uma lista sem ela preenche todos os pontos de todos os acostamentos e a vila vira um viveiro em vez de uma rua.

Há um ponto a cada `villageDecorSpacing` blocos de cada lado de uma estrada, três por padrão, contado a partir das coordenadas do mundo para que o espaçamento passe de uma peça de estrada para a seguinte. Um modelo mais largo que o espaçamento pode invadir o ponto vizinho. Um ponto é ignorado onde cai dentro de qualquer peça da vila, sobre a própria estrada, diante de uma porta, ou onde o chão não é ar livre sobre algo sólido. O que cresce em um ponto é calculado a partir da seed do mundo e do próprio ponto, de modo que o mesmo mundo sempre espalha da mesma maneira.

O nome aponta para uma entrada comum de worldgen de `<namespace>/worldgen/*.json`, então uma `decoration`, uma `tree` ou uma `imprint` servem, e cada uma mantém seus próprios blocos, tamanhos e dispersão. Somente a forma dessa entrada é usada aqui: seus biomas, dimensões, alturas e raridade são como ela se semeia pelo mundo em geral, e a vila não os consulta, então uma entrada pensada para o acostamento é melhor escrita para nada além disso. Um acostamento é ar livre sobre o chão, então essa entrada quer `replace` definido como `minecraft:air`; uma que nunca nomeia `replace` recebe o padrão usual de `minecraft:stone` e discretamente não coloca nada aqui.

Enquanto `terrainAdaptation` estiver `true`, o que quer que um ponto faça crescer fica protegido contra a própria arrumação da vila, de modo que uma árvore em um acostamento não seja derrubada de novo quando o chunk seguinte é arrumado. Com ele em `false` não há arrumação contra a qual protegê-lo, e a dispersão é a mesma.

#### Configurações de vilas por bioma

*vilas*

**Um bioma pode construir de forma diferente.** Um objeto `biomes` dentro de `settings` guarda configurações de vila próprias para um bioma nomeado, de modo que uma vila de deserto assenta ruas de arenito onde uma de planícies assenta concreto, sem que cada uma precise ser um pacote separado. Nomeie um bioma pelo seu id, `minecraft:desert`, ou por um tipo de bioma do Forge, `SANDY`, `SNOWY`, `MESA`, `JUNGLE` e os demais; um id exato é examinado antes dos tipos, de modo que uma regra geral pode ser sobrescrita para um bioma. Tudo o que não for nomeado dentro de uma seção recai na configuração simples acima dela.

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

Toda configuração de bloco que uma estrada, uma ponte, uma ferrovia, um metrô, uma estação ou um esgoto aceita responde a isto, e a sintaxe de mistura ponderada funciona dentro de uma seção como fora dela. O bioma é lido à medida que uma peça é construída, e os blocos são tomados de novo onde quer que o terreno mude de bioma, de modo que uma estrada ou uma ferrovia que sai de um deserto muda de material na própria fronteira. Uma linha de log ao carregar o mundo diz quantas seções um pacote trouxe e as nomeia, e com o debug ligado cada bioma diz qual seção tomou, ou que não tomou nenhuma e a que teria respondido.

### Blast Plaster

*o que cada grupo faz*

O que acontece depois de uma explosão, a partir de `<namespace>/blastplaster/*.json`. `default` deixa os pacotes decidirem, `global` ignora os arquivos dos pacotes e mantém os padrões próprios deste mod sobre a configuração do Blast Plaster, e `off` devolve o Blast Plaster inteiramente à sua própria configuração.

### Estruturas

*o que cada grupo faz*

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

| Configuração                    | Tipo                                           | Padrão  | O que faz                                                                                                                                                                                                                   |
| ------------------------------- | ---------------------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | lista de `structure=chunks`                    | vanilla | A distância entre os pontos de geração de uma estrutura. Alcança templos, monumentos, mansões, cidades do End e fortalezas; em `mineshafts` o número significa um chunk em tantos, pois é assim que o vanilla as posiciona  |
| `structureSeparation`           | lista de `structure=chunks`                    | vanilla | A menor distância permitida entre duas estruturas do mesmo tipo. Alcança monumentos, mansões, cidades do End, fortalezas e vilas, para as quais é o mínimo de chunks entre uma vila e a seguinte, qualquer que seja a grade |
| `structureMinDistanceFromSpawn` | lista de `structure=blocks`                    | vanilla | A que distância do spawn do mundo uma estrutura começa a gerar                                                                                                                                                              |
| `structureBiomes`               | lista de `structure=biome,biome`               | vanilla | Em quais biomas uma estrutura gera, por nome de registro ou tipo do dicionário de biomas. Alcança todas as estruturas exceto cidades do End, já que o End é um único bioma nesta versão                                     |
| `structureBiomesAreBlacklist`   | lista de `structure=true` ou `structure=false` | `false` | O sentido da lista de biomas de cada estrutura                                                                                                                                                                              |
| `structureSpawns`               | lista de `structure=entity:weight:least:most`  | vanilla | Os mobs que uma estrutura gera, qualquer que seja o bioma ao redor. Só templos, monumentos e fortalezas do Nether mantêm essa lista; uma linha vazia após o sinal de igual impede que a estrutura gere qualquer mob próprio |
| `structureSpawners`             | lista de `structure=entity`                    | vanilla | O que o gerador de monstros dentro de uma estrutura vanilla gera, separado por vírgulas para sorteio por gerador. As quatro que colocam um são masmorras, minas abandonadas, fortalezas do Nether e fortalezas              |
| `structureAt`                   | lista de `structure=x,z`                       | nenhum  | Fixa uma estrutura em um ponto exato. Veja [Estruturas em locais exatos](07-generating-the-world.md#estruturas-em-locais-exatos)                                                                                            |
| `structureMost`                 | lista de `structure=count`                     | nenhum  | O máximo de uma estrutura que uma dimensão pode ter. Só as vilas o leem, e uma fixada com `structureAt` é fundada de qualquer forma                                                                                         |

As estruturas vanilla podem ser desativadas por nome, por dimensão. O posicionamento é controlado com quatro listas escritas como `structure=value`, uma por linha: `structureSpacing` para a distância entre os pontos de geração, `structureSeparation` para a menor distância permitida entre duas, `structureMinDistanceFromSpawn` para a que distância começam a surgir, e `structureBiomes` com `structureBiomesAreBlacklist` para onde podem aparecer.

```
temples=24
monuments=40
mineshafts=200
```

```
temples=minecraft:desert,SANDY
monuments=minecraft:deep_ocean
```

Nem toda estrutura entende todas as configurações. O espaçamento alcança templos, monumentos, mansões, cidades do End e fortalezas; em `mineshafts` o número significa um chunk em tantos, e não uma grade, pois é assim que o vanilla as posiciona. A separação alcança monumentos, mansões, cidades do End, fortalezas e vilas, para as quais é o mínimo de chunks entre uma vila e a seguinte, qualquer que seja a grade. `structureMost` limita quantas de uma estrutura uma dimensão pode ter, `villages=100`: depois que essa quantidade foi fundada, nenhuma outra é, onde quer que a grade a colocasse, enquanto uma vila fixada com `structureAt` é fundada de qualquer forma. Só as vilas o leem. Os biomas alcançam todas as estruturas exceto cidades do End, porque o End é um único bioma nesta versão e não há o que escolher. As cidades do End ainda escolhem o próprio ponto dentro da grade: elas só ficam em uma ilha externa cuja superfície chegue a y60, então aumentar o espaçamento as torna mais raras, mas não consegue colocar uma sobre o vazio. As fortalezas do Nether ficam em uma grade fixa que o vanilla não expõe, então só as listas de bioma e de distância do spawn as alcançam. As vilas mantêm seus próprios `villageSpacing`, `villageBiomes` e os demais.

`structureSpawns` substitui os mobs que uma estrutura gera, qualquer que seja o bioma ao redor, escrito como `structure=namespace:entity:weight:least:most`, separado por vírgulas:

```
netherbridges=minecraft:blaze:10:2:3,minecraft:wither_skeleton:8:5:5
temples=minecraft:witch:1:1:1
monuments=
```

Só templos, monumentos e fortalezas do Nether mantêm essa lista nesta versão; as vilas colocam seus aldeões a partir das próprias peças, e minas abandonadas, fortalezas e cidades do End usam geradores e mobs colocados. Deixar a linha vazia após o sinal de igual, como em monuments acima, impede que a estrutura gere qualquer mob próprio.

`structureSpawners` diz o que o gerador de monstros dentro de uma estrutura vanilla gera, escrito como `structure=namespace:entity`, separado por vírgulas para sorteio por gerador:

```
dungeons=minecraft:zombie,minecraft:husk
mineshafts=minecraft:cave_spider
netherbridges=minecraft:wither_skeleton
strongholds=minecraft:silverfish
```

Quatro estruturas vanilla colocam um gerador: a sala da masmorra, o corredor da mina abandonada, o trono da fortaleza do Nether e a sala do portal da fortaleza. Cada uma é alcançada isoladamente, então geradores colocados por outros mods nunca são tocados. As masmorras normalmente sorteiam da lista à qual os mods adicionam via Forge, então nomeá-las aqui assume também essa escolha.

O espaçamento decide onde uma estrutura é semeada, então alterá-lo em um mundo que já existe mantém o que está lá e coloca as novas em uma grade diferente.

### Spawn

*o que cada grupo faz*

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

| Configuração                  | Tipo                        | Padrão | O que faz                                                                                                                                                                                                                   |
| ----------------------------- | --------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | float                       | `1.0`  | Multiplicador do spawn hostil na superfície de dia, sendo `1.0` o vanilla, de modo que o spawn à luz do dia na superfície pode ser desligado sem tocar nas cavernas                                                         |
| `surfaceNightMonsterRate`     | float                       | `1.0`  | O mesmo para a superfície à noite                                                                                                                                                                                           |
| `undergroundDayMonsterRate`   | float                       | `1.0`  | O mesmo no subterrâneo de dia                                                                                                                                                                                               |
| `undergroundNightMonsterRate` | float                       | `1.0`  | O mesmo no subterrâneo à noite                                                                                                                                                                                              |
| `monsterCap`                  | int                         | `-1`   | Quantos hostis podem estar carregados ao mesmo tempo. O vanilla usa 70, e `-1` não mexe nisso                                                                                                                               |
| `creatureCap`                 | int                         | `-1`   | O mesmo para animais passivos. O vanilla usa 10                                                                                                                                                                             |
| `ambientCap`                  | int                         | `-1`   | O mesmo para morcegos e semelhantes. O vanilla usa 15                                                                                                                                                                       |
| `waterCreatureCap`            | int                         | `-1`   | O mesmo para lulas. O vanilla usa 5                                                                                                                                                                                         |
| `monsterSpawnLight`           | int                         | `-1`   | O máximo de luz de bloco que o spawn de um hostil tolera, além das verificações do vanilla. `0` é a regra moderna, em que uma tocha protege totalmente uma caverna; `-1` mantém o sorteio do vanilla                        |
| `skyAnimals`                  | booleano                    | `true` | `true`: os mobs passivos se estabelecem na terra que um mundo rubic gera acima da sua janela de terreno, sobretudo nas ilhas do céu. `false`: mantém animais e morcegos no solo abaixo. Geradores de monstros ignoram ambos |
| `threatItems`                 | lista de `item=level,count` | nenhum | Os itens que aumentam a pontuação de ameaça de um portador, com um `,each` ou `,batch` opcional: `each`, o padrão, soma o nível por cada item carregado até `count`; `batch` soma uma vez a cada `count` inteiro carregado  |
| `threatLevels`                | lista de ints               | nenhum | As pontuações em que se entra em cada faixa, crescentes, então `10, 25, 50` forma três faixas. Vazio desliga o nível de ameaça                                                                                              |
| `threatMost`                  | int                         | `-1`   | Limita a pontuação. `-1` deixa sem limite                                                                                                                                                                                   |
| `threatSpawnRate`             | float                       | `1.0`  | Escala o spawn hostil a até 128 blocos de um portador na faixa mais alta, além das outras taxas, com as faixas mais baixas recebendo uma parcela proporcional                                                               |
| `threatNotice`                | float, blocos               | `0.0`  | Quantos blocos mais longe os mobs hostis, inclusive os vanilla, enxergam um portador na faixa mais alta, de novo repartido entre as faixas mais baixas                                                                      |
| `threatSays`                  | lista de `band=message`     | nenhum | As linhas exibidas em amarelo quando a faixa do próprio jogador muda, sendo a faixa `0` a linha para voltar abaixo da primeira faixa                                                                                        |

Taxas e limites de spawn de mobs, por bioma. O spawn hostil é escalado por `surfaceDayMonsterRate`, `surfaceNightMonsterRate`, `undergroundDayMonsterRate` e `undergroundNightMonsterRate`, cada um um multiplicador em que `1.0` é o vanilla, de modo que o spawn à luz do dia na superfície pode ser desligado sem tocar nas cavernas. Os limites são `monsterCap`, `creatureCap` para animais passivos, `ambientCap` para morcegos e semelhantes, e `waterCreatureCap` para lulas; os do vanilla são 70, 10, 15 e 5, e `-1` não mexe em nenhum. `monsterSpawnLight` limita a luz de bloco que o spawn de um hostil tolera, além das verificações do vanilla: `0` é a regra moderna, em que uma tocha protege totalmente uma caverna, e `-1`, o padrão, mantém o sorteio do vanilla. `skyAnimals` decide se os mobs passivos se estabelecem na terra que um mundo rubic gera acima da sua janela de terreno, sobretudo nas ilhas do céu: `true`, o padrão, mantém os rebanhos do vanilla onde quer que fique o bloco mais alto, e `false` mantém animais e morcegos no solo abaixo. Geradores de monstros ignoram ambos.

O nível de ameaça pontua o que cada jogador carrega e deixa o mundo responder. `threatItems` lista os itens que contam, como entradas `item=level,count` com um `,each` ou `,batch` opcional no fim: `each`, o padrão, soma o nível por cada item carregado, contando no máximo `count` deles, e `batch` soma o nível uma vez a cada `count` carregados, apenas lotes inteiros. Uma quantidade acima do tamanho da pilha do item é reduzida ao tamanho da pilha, então uma pilha cheia é o máximo que uma entrada pode contar, e o item pode ter metadados, como `minecraft:dye:4`. Toda entidade carregada que segura itens é um portador, não apenas jogadores: o inventário principal, a armadura e a mão secundária de um jogador e, com Baubles instalado, os slots que o Baubles usa, uma pilha largada, qualquer coisa com inventário de itens, como uma mula com baú ou um carrinho com baú, e os itens segurados e a armadura de qualquer outro mob, de modo que uma área continua perigosa em torno do que fica, anda ou é cavalgado ali. Jogadores no criativo e no espectador não pontuam nada. `threatLevels` são as pontuações em que se entra em cada faixa, crescentes, então `[10, 25, 50]` forma três faixas, e `threatMost` limita a pontuação, com `-1` deixando-a sem limite. A pontuação é medida a cada cinco segundos. `threatSpawnRate` escala o spawn hostil a até 128 blocos de um portador na faixa mais alta, além das outras taxas, e as faixas mais baixas recebem uma parcela proporcional da mudança: `2.0` o dobra no topo e soma um terço na faixa um de três. `threatNotice` é quantos blocos mais longe os mobs hostis, inclusive os vanilla, enxergam um portador na faixa mais alta, de novo repartido proporcionalmente entre as faixas mais baixas. `threatSays` são as linhas exibidas em amarelo quando a faixa do próprio jogador muda, como entradas `band=message`, sendo a faixa `0` a linha para voltar abaixo da primeira faixa. Uma variante de entidade pode definir `threatLeast` para só gerar naturalmente enquanto um portador a até 128 blocos estiver nessa faixa ou acima. Qualquer uma das listas deixada vazia desliga o nível de ameaça.

### Posicionando estruturas

*o que cada grupo faz*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"]
  }
}
```

| Configuração          | Tipo                      | Padrão                                       | O que faz                                                                                                                                                                               |
| --------------------- | ------------------------- | -------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAdaptation` | lista de `structure=mode` | vilas e mansões `beard_thin`, o resto `none` | A quais estruturas o terreno se adapta e como, entre vilas, fortalezas, minas abandonadas, monumentos e mansões. Os modos são `none`, `bury`, `beard_thin`, `beard_box` e `encapsulate` |

`structureAdaptation` decide a quais estruturas o terreno se adapta e como, em entradas `structure=mode`, `"mansions=bury"`, `"monuments=none"`, entre vilas, fortalezas, minas abandonadas, monumentos e mansões, com os cinco modos usados pelas versões modernas: `none`, `bury`, `beard_thin`, `beard_box` e `encapsulate`. Vilas e mansões usam `beard_thin`, a menos que sejam sobrescritas, e todo o resto é `none`, a menos que seja nomeado. Os templos ainda não podem ser nomeados, porque só se posicionam à medida que são construídos, então não há nada a que o terreno se adaptar a tempo.

### Posicionando vilas

*o que cada grupo faz*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true
  }
}
```

| Configuração        | Tipo     | Padrão  | O que faz                                                                                                                                                                                                                                                                   |
| ------------------- | -------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation` | booleano | `false` | `true`: refaz como as vilas escolhem o terreno e se assentam nele: estradas niveladas, construções assentadas, anéis em talude e tudo o mais que esta seção descreve. O que ela estabelece é permanente. `false`: as vilas escolhem o terreno e se assentam como de costume |

**O que ela estabelece é permanente.** Ela remodela o terreno à medida que o mundo é criado, então tudo o que coloca em um save permanece lá. Uma vila criada por uma versão mais antiga nunca é revisitada nem reparada por uma mais nova, então dois mundos criados com a mesma seed em duas versões diferentes do mod não serão iguais, e as vilas de um mundo são um retrato do dia em que aqueles chunks foram gerados.

`terrainAdaptation` refaz como as vilas escolhem o terreno e se assentam nele, portado no espírito de como as versões modernas assentam suas estruturas e depois levado mais longe. Uma vila só é fundada em um chunk cujo terreno varie no máximo dez blocos, e nunca a menos de oito chunks de outra vila; regiões que não oferecem tal chunk não fundam nada. O poço se assenta no ponto mais baixo que sua própria área toca, e a vila inteira se desloca com ele, de modo que todo o resto se nivela a partir daí.

As estradas são niveladas à medida que são traçadas: a superfície segue o terreno natural mais baixo ao longo da largura da estrada, os montes são cortados, os buracos são preenchidos, a inclinação nunca passa de um bloco por passo, e pequenos abismos são vencidos com tábuas. A superfície da estrada acompanha o terreno que atravessa: caminhos de grama sobre terra, arenito sobre areia, argila endurecida na mesa, cascalho sobre pedra e cascalho, tábuas sobre a água, de modo que uma vila no deserto ganha ruas de arenito em vez de uma trilha de terra e as estradas não somem mais onde o chão não é grama. Onde duas estradas se cruzam, elas se encontram no mais baixo dos dois níveis, já que um nível que ambas alcançam é o único que não deixa degrau entre elas.

Cada construção se assenta um bloco acima da estrada que ela encara, lido da estrada já traçada ou previsto a partir do terreno em que a estrada vai se nivelar quando ainda não foi construída, de modo que os degraus da entrada repousam sobre a superfície da estrada e a porta fica atrás deles. Uma construção cuja área precisaria de mais de dois blocos de terreno aterrado sob qualquer parte dela não é construída ali: ela desliza até doze blocos ao longo da estrada procurando o assento mais raso, e é descartada por completo se não encontra nenhum, então vilas em terreno acidentado saem mais esparsas em vez de empoleiradas. O anel ao redor de uma construção é elevado no lado em declive e cortado no lado em aclive, um bloco mais raso a cada anel mais afastado.

As fazendas mantêm o nível do terreno do próprio vanilla. Os postes de luz ficam no nível da estrada que iluminam em vez do acostamento ao lado, com terra preenchida sob eles onde a estrada passa acima da borda, e os postes de tocha do próprio vanilla ficam fora do layout, já que estes os substituem. O terreno é preenchido sob cada construção até a superfície de apoio mais próxima, no mesmo material em que ela repousa, paredes e portas são abertas nas encostas, a terra é removida dos telhados, e qualquer árvore dentro de uma estrutura é derrubada inteira, com as folhas indo junto com a madeira, enquanto toda folha que um galho em pé ainda possui é deixada em paz. Mansões e as construções isoladas (templos, cabanas, iglus) seguem o mesmo padrão de terreno plano antes de poderem se posicionar.

Ela remodela o próprio terreno à medida que é criado, então um mundo gerado com ela como `true` difere de um gerado com ela como `false`, o mesmo aviso que as versões modernas trazem, e ela fica `false` a menos que um pacote peça.

### Bedrock

*o que cada grupo faz*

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

| Configuração                        | Tipo                         | Padrão                        | O que faz                                                                                                                                                                                                                                   |
| ----------------------------------- | ---------------------------- | ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | booleano                     | `false`                       | `true`: substitui a bedrock irregular do fundo do mundo por camadas planas. Só chunks novos, a menos que `flatBedrockRetrogen` seja `true`. `false`: a bedrock continua irregular                                                           |
| `flatBedrockRetrogen`               | booleano                     | `false`                       | `true`: aplaina também a bedrock de chunks que já existem. Cada chunk é feito uma vez e guarda essa marca, e não é possível desfazer: o padrão original não é registrado em lugar nenhum. `false`: chunks que já existem mantêm sua bedrock |
| `flatBedrockRetrogenKey`            | texto                        | `0000`                        | Mude-a para que todos os chunks voltem a ser elegíveis ao achatamento. Chunks que já existem só são tocados com `flatBedrockRetrogen` definido como `true`                                                                                  |
| `bedrockLayers`                     | int                          | `1`                           | Quantas camadas de bedrock restam                                                                                                                                                                                                           |
| `flatBedrockRoof`                   | booleano                     | `false`                       | `true`: aplaina também o teto de bedrock, onde uma dimensão tem um, como o teto do Nether. `false`: o teto de bedrock continua irregular                                                                                                    |
| `flatBedrockFiller`                 | bloco                        | vazio                         | O que substitui a bedrock removida. Vazio escolhe por dimensão: pedra, netherrack, pedra do End                                                                                                                                             |
| `flatBedrockFillers`                | lista de `dimension=block`   | os padrões do Nether e do End | Um preenchimento por dimensão, que sobrescreve `flatBedrockFiller` nas dimensões nomeadas                                                                                                                                                   |
| `flatBedrockDimensions`             | lista de ints                | `0`, o overworld              | As dimensões em que se achata. Vazio significa todas                                                                                                                                                                                        |
| `flatBedrockDimensionsAreBlacklist` | booleano                     | `false`                       | `true`: o aplainamento ignora as dimensões listadas. `false`: vale apenas para elas                                                                                                                                                         |
| `flatBedrockBiomes`                 | lista de nomes de bioma      | nenhum                        | Os biomas em que se achata, por nome amigável, nome completo de registro, caminho simples ou tipo do dicionário de biomas com `#`, em qualquer uso de maiúsculas e minúsculas. Vazio significa todos os biomas                              |
| `flatBedrockBiomeTypes`             | lista de tipos do dicionário | nenhum                        | Tipos do dicionário de biomas em que se achata, junto com `flatBedrockBiomes`. `OCEAN`, `RIVER`, `MOUNTAIN` e os demais                                                                                                                     |
| `flatBedrockBiomesAreBlacklist`     | booleano                     | `false`                       | `true`: o aplainamento ignora os biomas listados. `false`: vale apenas para eles                                                                                                                                                            |

`flatBedrock` substitui a camada irregular por camadas planas, por dimensão e por bioma, com um bloco de preenchimento à sua escolha. `flatBedrockRetrogen` faz isso nos chunks que já existem. Não pode ser desfeito, o padrão original não é registrado em lugar nenhum. `bedrockLayers` define quantas camadas restam, `flatBedrockRoof` faz o teto também onde a dimensão tem um, e `flatBedrockFiller` é o que substitui a bedrock removida, deixado vazio para escolher por dimensão, com `flatBedrockFillers` nomeando um por dimensão em vez disso. Quais dimensões e biomas ele alcança é definido por `flatBedrockDimensions`, `flatBedrockBiomes` e `flatBedrockBiomeTypes`, com `flatBedrockDimensionsAreBlacklist` e `flatBedrockBiomesAreBlacklist` transformando essas listas em exclusões.

### Ticks lentos à distância

*o que cada grupo faz*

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

As entidades custam ao servidor mais do que qualquer outra coisa, e a maioria delas está longe de qualquer jogador. `slowDistantEntities` dá a um chunk sem jogador a até `slowDistance` blocos um tick a cada `slowRate`, de modo que o que está nele ainda se move, flutua, queima e desaparece, só que em ritmo mais lento. Nada nunca fica sem tick.

| Chave                 | Obrigatória | Valor                                         | Padrão                | O que faz                                                                                                                                                       |
| --------------------- | ----------- | --------------------------------------------- | --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | não         | booleano                                      | `true`                | `true`: algo é desacelerado. `false`: nada é desacelerado                                                                                                       |
| `slowedKinds`         | não         | lista de `items`, `experience`, `projectiles` | `{items, experience}` | Quais tipos recebem menos ticks. Tudo o que pensa por conta própria é sempre desacelerado de outra forma e não é nomeado aqui. Máquinas nunca são desaceleradas |
| `slowDistance`        | não         | int, 64 ou mais                               | `192`                 | A que distância do jogador mais próximo um chunk passa a ser desacelerado                                                                                       |
| `slowRate`            | não         | int, 1 a 20                                   | `4`                   | Um tick a cada tantos é dado a um chunk desacelerado. `1` não desacelera nada                                                                                   |
| `neverSlowed`         | não         | lista de nomes de entidades                   | nenhum                | Deixadas em paz por mais longe que estejam                                                                                                                      |
| `slowRecheck`         | não         | int, 1 a 100                                  | `20`                  | Com que frequência a distância até o jogador mais próximo é calculada de novo                                                                                   |

Tudo o que pensa por conta própria, todo mob, animal, aldeão e golem, de qualquer mod, é tratado de forma diferente do resto e não é nomeado em `slowedKinds`. Ele nunca recebe menos ticks, porque um jogador pode vê-lo andar. Em vez disso, continua com tick a cada tick e passa a pensar com menos frequência: a parte da mente que decide o que fazer em seguida, que também é a parte cara, é consultada uma vez a cada `slowRate` em vez de a cada três ticks. Ele continua se movendo, caindo, se afogando, queimando e se deslocando exatamente como faria, e simplesmente muda de ideia com menos frequência enquanto ninguém está por perto. Não há nada a ver, nem passos entrecortados nem recuperação, e um mob em que um jogador se aproxima volta ao normal antes de entrar em vista. Como não pode ser notado, não é uma escolha: acontece onde quer que a desaceleração esteja ligada.

O que recebe menos ticks continua envelhecendo no ritmo normal. Um item largado e uma esfera de experiência carregam cada um o próprio contador que decide quando somem, e em um tick que um chunk desacelerado não recebe, esse contador é avançado de qualquer forma. Assim, um item ainda fica no chão por cinco minutos em vez de vinte. Só o que ele faz a cada tick é reduzido, nunca quanto tempo dura.

Um chunk que algo mantém carregado de propósito nunca é desacelerado, por mais longe que esteja. São os chunks que um carregador de chunks mantém, e todo o sentido de mantê-los é que o que está neles continue funcionando, de modo que uma fazenda deixada trabalhando enquanto o dono está longe trabalha no ritmo para o qual foi construída. Os chunks ao redor do spawn de um mundo não são desses, já que ninguém os pediu, então são desacelerados como em qualquer outro lugar.

Um chunk inteiro é desacelerado ou não em conjunto, de modo que o que está dentro dele continua se comportando como deveria: os itens caem na mesma pilha, um mob ainda segue o que está ao lado. Cada jogador conta por si, então quem está sozinho em algum lugar ainda tem um espaço tranquilo ao redor, onde quer que esteja. Algo cavalgado, nomeado, domado, preso por guia, brilhando, impedido de desaparecer, sob efeito ou já perseguindo um jogador é deixado em paz por mais longe que esteja, assim como todas as máquinas. Aplica-se a todos os mundos, inclusive os que um mod adiciona.

### Acompanhando o trabalho de chunks

*o que cada grupo faz*

Com `worldgenDebug` definido como `true`, uma linha a cada cem rodadas diz como o mundo está gastando seu trabalho de chunks: quantos chunks foram feitos do zero, quantos tiveram de ser buscados de volta depois de liberados, quantos deles vieram do disco em vez da fila ainda à espera de gravação, quantos arquivos de região foram abertos e com que frequência todos foram fechados de uma vez, e o máximo de chunks retidos e gravações pendentes em qualquer momento. Foi escrita para descobrir se gerar terreno está custando tempo na geração ou em buscar de volta o mesmo chão, então vale a pena defini-la como `true` antes de uma grande pré-geração e como `false` depois.

Mais três linhas a seguem: uma para gravar chunks de volta no armazenamento, uma para iluminá-los, e uma que divide a criação do terreno em si entre o chão, o acabamento que o jogo coloca sobre ele e o acabamento que cada mod coloca, com os cinco piores nomeados. Um mundo lento pode então ser lido como quatro custos separados em vez de um só, e o mod responsável nomeado em vez de adivinhado.

### Criando terreno com antecedência

*o que cada grupo faz*

Grande o bastante para ter uma seção própria, veja [Pré-geração](07-generating-the-world.md#pré-geração).

### Blocos aguardando a vez

*o que cada grupo faz*

Água que se espalha, lava que esfria e plantações que crescem são todos blocos que esperam um tempo antes de fazer algo, e o jogo guarda todos eles em um único monte. Cada vez que um chunk é gravado, ele percorre esse monte inteiro de ponta a ponta atrás dos poucos que lhe pertencem, então quanto mais eles existem em um mundo, mais lenta fica cada gravação, quer o chunk gravado tenha algum ou não. Agora eles são ordenados pelo chunk em que estão, e a ordenação é descartada e refeita no instante em que o monte muda ou a rodada avança, de modo que gravar um chunk olha apenas para o punhado que lhe diz respeito.

### Mais espaço para os blocos em um chunk

*o que cada grupo faz*

Um chunk é guardado em fatias, e cada fatia mantém uma lista dos tipos de bloco que há nela, começando com espaço para dezesseis. Passar de dezesseis significa criar uma lista maior e copiar para ela cada um dos quatro mil blocos da fatia, e de novo aos trinta e dois, e de novo aos sessenta e quatro. Um terreno com alguns tipos de pedra e minério passa por todos esses limites, então isso é feito quatro vezes por um pouco de espaço. Agora ele vai direto ao maior desses tamanhos na primeira vez que o espaço acaba, o que é uma cópia em vez de quatro e custa alguns quilobytes por fatia que de qualquer forma seria usada em instantes.

### Preparando chunks para gravação

*o que cada grupo faz*

Antes que um chunk possa ser gravado, ele é convertido na forma que vai para o disco, o que percorre cada um de seus blocos e procura cada um em uma tabela por nome. O terreno vem em longas sequências da mesma coisa, então a mesma consulta é feita milhares de vezes para a mesma pedra, e a resposta da última é simplesmente guardada e reaproveitada quando o próximo bloco é igual. Não é algo que possa ser desligado, já que não há o que ponderar: a resposta é a mesma de qualquer jeito.

### Gravando chunks

*o que cada grupo faz*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "hurryWritesAbove": 100
  }
}
```

| Configuração       | Tipo        | Padrão | O que faz                                                                                                                                                                                                                           |
| ------------------ | ----------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hurryWritesAbove` | int, chunks | `100`  | Quantos chunks concluídos podem esperar para ser gravados antes que o gravador pare de descansar um centésimo de segundo após cada um e simplesmente grave o mais rápido que puder. `0` o deixa sempre descansando, como faz o jogo |

O jogo grava chunks concluídos em uma thread própria, um de cada vez, descansando um centésimo de segundo após cada um. Isso o limita a cerca de cem chunks por segundo, não importa a rapidez do disco, o que é de sobra enquanto alguém joga e está longe de bastar enquanto o terreno é criado em massa, de modo que os chunks não gravados se acumulam na memória. `hurryWritesAbove` diz quantos podem estar esperando antes que ele pare de descansar e simplesmente grave o mais rápido que puder. `100` é o padrão e coincide com o ponto em que o próprio jogo começa a segurar a geração; `0` o deixa sempre descansando, como faz o jogo. Nada muda enquanto o número de chunks em espera é pequeno, o que é todo momento comum de jogo.

Cada vez que a limpeza roda, uma linha é escrita para ela na hora, nomeando qual varredor rodou, quanto tempo levou, o que estava retido antes e depois, e quanto espaço o jogo tinha na ocasião. Se esse espaço muda, isso é dito, porque o crescimento do espaço é justamente o que causa as mais longas dessas pausas: um jogo iniciado com menos espaço do que acaba precisando vai parar para aumentá-lo, repetidamente, em momentos que nada têm a ver com o que ele está fazendo. Iniciá-lo com todo o espaço que lhe é permitido evita isso por completo.

Uma última linha diz quanto lixo de trabalho foi descartado desde a última verificação, quanto tempo a limpeza levou e quantas varreduras foram, e quanto do espaço permitido ao jogo está retido no momento. Criar terreno descarta muito por natureza, já que cada chunk é transformado em listas novas antes de ser gravado, e essa limpeza acontece entre rodadas e não durante elas, então aparece como um engasgo e não como tempo em nenhuma das contagens acima.

### Chunks de spawn

*o que cada grupo faz*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["0=64", "7=0"]
  }
}
```

| Configuração       | Tipo                        | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------ | --------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawnChunkRadius` | int, blocos                 | `128`  | A que distância do ponto de spawn do mundo, em blocos, os chunks são mantidos carregados, haja alguém ali ou não. B blocos mantêm `r = (B + 8) / 16` chunks em cada direção a partir do chunk de spawn, `(2r+1)²` no total, e o mundo prepara `(2r+9)²` chunks ao redor dele ao iniciar. `128` é o que o jogo faz, com 289 mantidos e 625 preparados, e `0` não mantém nem prepara nenhum |
| `spawnChunkRadii`  | lista de `dimension=blocks` | nenhum | Um raio para uma dimensão de cada vez, que sobrescreve `spawnChunkRadius` nas dimensões nomeadas                                                                                                                                                                                                                                                                                          |

O jogo mantém carregados os chunks ao redor do ponto de spawn de um mundo, haja alguém ali ou não, para que os mods tenham um lugar que sempre recebe ticks. São 128 blocos em todas as direções, cerca de 289 chunks, e não é ajustável no jogo. `spawnChunkRadius` define essa distância. `128` é o que o jogo faz e é o padrão, um número menor mantém uma âncora menor, e `0` não mantém nenhuma, de modo que a área de spawn é descarregada como qualquer outra. `spawnChunkRadii` define um raio para uma dimensão de cada vez, escrito como `dimension=blocks`, um por linha, e sobrescreve `spawnChunkRadius` nas dimensões nomeadas.

Só uma dimensão registrada para manter seu spawn mantém um, o que no próprio jogo é apenas o overworld; o Nether e o End nunca mantiveram, então configurar isso para eles não muda nada. Uma dimensão que um mod adiciona só mantém um se esse mod pediu, e um mod que pediu muitas vezes carrega outros 289 chunks que um pacote nunca quis. Se um mundo permanece carregado ou não é outra questão, que isto não toca: uma dimensão que um mod marcou como permanentemente carregada continua carregada com `0`, apenas deixa de manter chunks. A maioria dos mods que usam o spawn como âncora quer algo ali, e não 289 chunks dele, então um número pequeno costuma mantê-los funcionando enquanto um `0` não.

### Mundo vazio

*o que cada grupo faz*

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

| Configuração                      | Tipo          | Padrão            | O que faz                                                                                                                                                                                              |
| --------------------------------- | ------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `voidWorld`                       | booleano      | `false`           | `true`: gera um mundo vazio com uma plataforma no ponto de spawn, e impede mobs, animais, estruturas e tudo o que um mod geraria ali de outra forma. `false`: a geração do mundo segue como de costume |
| `voidPlatformBlock`               | bloco         | `minecraft:stone` | De que a plataforma é feita                                                                                                                                                                            |
| `voidPlatformSize`                | int, blocos   | `9`               | Qual a largura da plataforma, arredondada para baixo até um número ímpar para que fique centralizada no spawn                                                                                          |
| `voidPlatformHeight`              | int           | `64`              | A que altura acima do fundo do mundo a plataforma fica                                                                                                                                                 |
| `voidWorldDimensions`             | lista de ints | `0`, o overworld  | Quais dimensões são esvaziadas. Só o overworld recebe uma plataforma                                                                                                                                   |
| `voidWorldDimensionsAreBlacklist` | booleano      | `false`           | `true`: as dimensões listadas são as deixadas em paz. `false`: só as dimensões listadas são afetadas                                                                                                   |

`voidWorld` gera um mundo vazio com uma plataforma no ponto de spawn, e impede mobs, animais, estruturas e tudo o que um mod geraria ali de outra forma. O bloco, o tamanho e a altura da plataforma são `voidPlatformBlock`, `voidPlatformSize` e `voidPlatformHeight`; o tamanho é arredondado para baixo até um número ímpar de blocos para que a plataforma fique centralizada no spawn. `voidWorldDimensions` escolhe quais mundos são esvaziados, só o overworld por padrão, e `voidWorldDimensionsAreBlacklist` transforma essa lista na dos que ficam intactos. O Nether e o End são esvaziados da mesma forma que o overworld, sejam os que esta versão constrói ou os que um mod colocou no lugar deles. Só o overworld recebe uma plataforma, então um caminho para um Nether ou End esvaziado é algo que o próprio pacote fornece. Um End esvaziado também não tem dragão, cristais nem fonte de bedrock, já que a luta que os constrói não é iniciada.

### O dragão

*o que cada grupo faz*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| Configuração  | Tipo     | Padrão | O que faz                                                                                                                                                                                                                |
| ------------- | -------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `dragonFight` | booleano | `true` | `true`: tudo isso acontece: o dragão, sua barra, os cristais, a fonte sobre a qual ele fica, e o renascimento que um jogador iniciaria com cristais do End. Pertence ao grupo `structures`. `false`: nada disso acontece |

`dragonFight` pertence ao grupo `structures` e decide se tudo isso acontece ou não: o dragão, sua barra, os cristais, a fonte sobre a qual ele fica, e o renascimento que um jogador iniciaria com cristais do End. Um End esvaziado o deixa de fora a menos que um pacote peça, e um End comum o tem a menos que um pacote diga o contrário, então vale a pena definir `dragonFight` nos dois sentidos.

### Terreno

*o que cada grupo faz*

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

| Configuração                    | Tipo                    | Padrão                           | O que faz                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------------------------- | ----------------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldType`                     | texto                   | vazio                            | O tipo de mundo com que todo mundo novo é criado, qualquer que seja o escolhido na tela em que foi criado: `default`, `largebiomes`, `amplified`, `customized`, ou um que um mod adicione. Um servidor dedicado o grava em `server.properties` como `level-type` antes de os mundos carregarem, a menos que `level-type` já nomeie um dos `worldTypeExceptions`. Vazio deixa a escolha para quem cria o mundo |
| `worldTypeExceptions`           | lista de tipos de mundo | `flat`, `debug_all_block_states` | As escolhas que `worldType` deixa de pé                                                                                                                                                                                                                                                                                                                                                                       |
| `worldSeed`                     | texto                   | vazio                            | A seed com que todo mundo novo é criado, escrita como seria digitada: um número é usado como está, e qualquer outra coisa é convertida em um da forma como o jogo faz. Um servidor dedicado a grava em `server.properties` como `level-seed` antes de os mundos carregarem                                                                                                                                    |
| `terrainWorldTypes`             | lista de tipos de mundo | nenhum                           | A quais tipos de mundo as configurações de terreno são aplicadas. Vazio significa todos                                                                                                                                                                                                                                                                                                                       |
| `terrainWorldTypesAreBlacklist` | booleano                | `false`                          | `true`: os tipos de mundo listados são os que ficam intactos. `false`: vale só para os tipos de mundo listados                                                                                                                                                                                                                                                                                                |

`worldType` decide que tipo de mundo é um mundo novo, qualquer que seja o escolhido na tela em que foi criado, `default`, `largebiomes`, `amplified`, `customized`, ou um que um mod adicione, como `biomesop` ou `realistic`. Um pacote construído em torno de um tipo de mundo o nomeia aqui e todo mundo novo é criado assim. Vazio, o padrão, deixa a escolha para quem está criando o mundo. Um mundo que já existe mantém o tipo com que foi criado, e um nome que nada fornece é registrado no log e ignorado. `worldTypeExceptions` nomeia as escolhas que são deixadas de pé, superplano e o mundo de depuração para começar, já que um pacote que quer um só tipo de mundo raramente pretende tirar o superplano de quem está testando, e quem cria um mundo é avisado no chat, uma vez dentro dele, de que o pacote escolheu o seu tipo. Essa mensagem é decidida pela config com `tellWorldType`, e não por um pacote, de modo que quem joga pode desligá-la para si e nenhum pacote pode religá-la. As configurações com que o mundo foi criado são descartadas quando o tipo é alterado, já que foram escritas para o tipo que havia sido escolhido.

`worldSeed` decide a seed com que todo mundo novo é criado, qualquer que seja a digitada na tela em que foi criado. É escrita da mesma forma como seria digitada: um número é usado como está, e qualquer outra coisa é convertida em um número da forma como o jogo converte uma palavra em um, então `Hollow Ridge` e `-4172144997902289642` são ambos permitidos e sempre dão o mesmo mundo. Vazio, o padrão, deixa a escolha para quem está criando o mundo. Um mundo que já existe mantém a seed com que foi criado, então isso só decide o que um novo recebe. Um pacote construído em torno de um mapa nomeia sua seed aqui e todo mundo criado com esse pacote é esse mapa.

`generatorOptions` molda o próprio overworld, nível do mar, oceanos de lava e todo ruído de terreno, no mesmo formato que o tipo de mundo customizado escreve. É aplicado a um mundo quando ele é criado e nunca depois, então um mundo que já existe fica exatamente como estava. Um mundo que já traz opções próprias as mantém, e o log nomeia o texto usado. Um servidor dedicado as grava em `server.properties` como `generator-settings` antes de os mundos carregarem.

Um tipo de mundo que traz as próprias configurações e nunca olha as do mundo, como o realistic do Quark, recebe as configurações do pacote mescladas às suas, de modo que a forma para a qual foi construído permanece a menos que um pacote peça outra coisa.

`terrainWorldTypes` nomeia os tipos de mundo a que as configurações são aplicadas, `default`, `customized`, `biomesop`, `realistic` e assim por diante, e `terrainWorldTypesAreBlacklist` transforma isso na lista dos que ficam intactos. Vazio, o padrão, significa todos os tipos de mundo. Um pacote que molda o mundo comum mas quer um tipo de mundo de um mod deixado exatamente como esse mod o fez o nomeia aqui e pronto: nada é mesclado, nada é repassado, e a tela de personalização do próprio mod continua aberta. Os nomes são comparados com o tipo de mundo com que um mundo foi criado, então nomear um que nada aqui fornece simplesmente nunca corresponde e não custa nada.

Tudo abaixo sobre o Biomes O' Plenty só acontece quando esse mod está instalado, já que o trabalho é feito por compatibilidade que só é carregada quando ele está presente. Sem ele não há tipo de mundo `biomesop` para escolher, e um pacote que nomeia um fica com o tipo de mundo com que o mundo foi realmente criado.

Em um mundo do Biomes O' Plenty, as mesmas configurações são convertidas nas palavras que esse mod lê, então um pacote não precisa de uma segunda cópia delas. `biomeSize` vira um de seus cinco tamanhos, as configurações de ruído e escala passam como estão, e tudo o que ele nunca lê é deixado de fora com uma linha no log dizendo isso. Esse mod lê bem menos do que o tipo de mundo customizado, e nunca lê nível do mar, cavernas, lagos nem os interruptores de estruturas de suas configurações, então esses são entregues a ele diretamente, e um pacote os define da mesma forma que faria em qualquer outro mundo.

Duas coisas ele decide por conta própria. Os rios saem de suas próprias camadas e não têm configuração, então `riverSize` não significa nada ali. E onde oceanos, montanhas e regiões de fato ficam também são suas camadas, alcançáveis apenas por `landScheme`, `tempScheme`, `rainScheme` e `biomeSize`, então um pacote molda esse mundo nos termos desse mod e não nos do tipo de mundo customizado. Um mundo de um único bioma ainda é algo que um pacote pode fazer: bloqueie todos os biomas e nomeie o que quiser como o `default` do modelo de mundo, o que funciona no tipo de mundo dele da mesma forma que em qualquer outro.

Tudo o mais que um pacote faz, bloquear biomas e minérios, substituir blocos, bedrock plana, posicionamento de estruturas, a própria geração de mundo, nunca passou por esse texto, e funciona da mesma forma em qualquer tipo de mundo.

#### As chaves de generatorOptions

*cada chave com seu padrão*

`generatorOptions` é, para o overworld, um objeto JSON escrito como texto com as aspas escapadas. Uma chave que ele omite mantém o padrão indicado aqui. Vale para o tipo de terreno `overworld` de uma dimensão e para o tipo de mundo `customized`; um preset de mundo superplano mantém seu próprio formato, que esta tabela não cobre.

```json
{
  "settings": {
    "worldType": "customized",
    "generatorOptions": "{\"seaLevel\":40,\"oceanFluid\":\"mypack:molten_ruby\"}"
  }
}
```

As mesmas chaves escritas como JSON simples, cada uma com o seu valor padrão:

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

| Chave                     | Tipo     | Padrão    | O que faz                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------------------- | -------- | --------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `coordinateScale`         | float    | `684.412` | Escala horizontal do ruído principal do terreno                                                                                                                                                                                                                                                                                                                                                                  |
| `heightScale`             | float    | `684.412` | Escala vertical do ruído principal do terreno                                                                                                                                                                                                                                                                                                                                                                    |
| `upperLimitScale`         | float    | `512.0`   | Escala do ruído que limita o terreno por cima                                                                                                                                                                                                                                                                                                                                                                    |
| `lowerLimitScale`         | float    | `512.0`   | Escala do ruído que limita o terreno por baixo                                                                                                                                                                                                                                                                                                                                                                   |
| `depthNoiseScaleX`        | float    | `200.0`   | Escala do ruído de profundidade em x                                                                                                                                                                                                                                                                                                                                                                             |
| `depthNoiseScaleZ`        | float    | `200.0`   | Escala do ruído de profundidade em z                                                                                                                                                                                                                                                                                                                                                                             |
| `depthNoiseScaleExponent` | float    | `0.5`     | Não tem efeito: o ruído de profundidade do jogo o ignora, então mudá-lo não muda nada. Mantido para que uma string de mundo personalizada que o traga seja lida como foi escrita                                                                                                                                                                                                                                 |
| `mainNoiseScaleX`         | float    | `80.0`    | Quanto o ruído principal é esticado em x                                                                                                                                                                                                                                                                                                                                                                         |
| `mainNoiseScaleY`         | float    | `160.0`   | Quanto o ruído principal é esticado em y                                                                                                                                                                                                                                                                                                                                                                         |
| `mainNoiseScaleZ`         | float    | `80.0`    | Quanto o ruído principal é esticado em z                                                                                                                                                                                                                                                                                                                                                                         |
| `baseSize`                | float    | `8.5`     | Altura base do terreno                                                                                                                                                                                                                                                                                                                                                                                           |
| `stretchY`                | float    | `12.0`    | Quanto o terreno é esticado na vertical                                                                                                                                                                                                                                                                                                                                                                          |
| `seaLevel`                | int      | `63`      | A altura Y até onde os oceanos são preenchidos                                                                                                                                                                                                                                                                                                                                                                   |
| `useLavaOceans`           | booleano | `false`   | `true`: preenche os oceanos com lava em vez de água. `false`: os oceanos são preenchidos com água                                                                                                                                                                                                                                                                                                                |
| `oceanFluid`              | string   | vazio     | O fluido de que são feitos os oceanos, os rios e o preenchimento abaixo do nível do mar: qualquer id de fluido, como `minecraft:lava` ou um fluido de pacote como `mypack:molten_ruby`; ele precisa de um bloco de fluido. Vazio usa água, ou lava quando `useLavaOceans` é true; esta chave tem prioridade sobre `useLavaOceans`. Um fluido que não está carregado é registrado no log e `useLavaOceans` decide |
| `useWaterLakes`           | booleano | `true`    | `true`: lagos de água são gerados. `false`: não são gerados                                                                                                                                                                                                                                                                                                                                                      |
| `waterLakeChance`         | int      | `4`       | Chance de lagos de água, um em tantos; quanto maior, mais raro                                                                                                                                                                                                                                                                                                                                                   |
| `useLavaLakes`            | booleano | `true`    | `true`: lagos de lava são gerados. `false`: não são gerados                                                                                                                                                                                                                                                                                                                                                      |
| `lavaLakeChance`          | int      | `80`      | Chance de lagos de lava, um em tantos; quanto maior, mais raro                                                                                                                                                                                                                                                                                                                                                   |
| `useCaves`                | booleano | `true`    | `true`: cavernas são geradas. `false`: não são geradas                                                                                                                                                                                                                                                                                                                                                           |
| `useRavines`              | booleano | `true`    | `true`: ravinas são geradas. `false`: não são geradas                                                                                                                                                                                                                                                                                                                                                            |
| `useDungeons`             | booleano | `true`    | `true`: masmorras são geradas. `false`: não são geradas                                                                                                                                                                                                                                                                                                                                                          |
| `dungeonChance`           | int      | `8`       | Tentativas de masmorra por chunk                                                                                                                                                                                                                                                                                                                                                                                 |
| `useStrongholds`          | booleano | `true`    | `true`: fortalezas são geradas. `false`: não são geradas                                                                                                                                                                                                                                                                                                                                                         |
| `useVillages`             | booleano | `true`    | `true`: vilas são geradas. `false`: não são geradas                                                                                                                                                                                                                                                                                                                                                              |
| `useMineShafts`           | booleano | `true`    | `true`: minas abandonadas são geradas. `false`: não são geradas                                                                                                                                                                                                                                                                                                                                                  |
| `useTemples`              | booleano | `true`    | `true`: templos, iglus e cabanas de bruxa são gerados. `false`: não são gerados                                                                                                                                                                                                                                                                                                                                  |
| `useMonuments`            | booleano | `true`    | `true`: monumentos oceânicos são gerados. `false`: não são gerados                                                                                                                                                                                                                                                                                                                                               |
| `useMansions`             | booleano | `true`    | `true`: mansões florestais são geradas. `false`: não são geradas                                                                                                                                                                                                                                                                                                                                                 |
| `biomeDepthWeight`        | float    | `1.0`     | Peso da altura base própria de cada bioma                                                                                                                                                                                                                                                                                                                                                                        |
| `biomeDepthOffset`        | float    | `0.0`     | Deslocamento somado à altura base de cada bioma                                                                                                                                                                                                                                                                                                                                                                  |
| `biomeScaleWeight`        | float    | `1.0`     | Peso da variação de altura própria de cada bioma                                                                                                                                                                                                                                                                                                                                                                 |
| `biomeScaleOffset`        | float    | `0.0`     | Deslocamento somado à variação de altura de cada bioma                                                                                                                                                                                                                                                                                                                                                           |
| `fixedBiome`              | int      | `-1`      | O ID numérico de bioma que cada coluna recebe; -1 significa nenhum                                                                                                                                                                                                                                                                                                                                               |
| `biomeSize`               | int      | `4`       | Tamanho dos biomas em passos de zoom, 4 normalmente e 6 em biomas grandes                                                                                                                                                                                                                                                                                                                                        |
| `riverSize`               | int      | `4`       | Tamanho dos rios em passos de zoom                                                                                                                                                                                                                                                                                                                                                                               |
| `dirtSize`                | int      | `33`      | Terra: tamanho da veia em blocos                                                                                                                                                                                                                                                                                                                                                                                 |
| `dirtCount`               | int      | `10`      | Terra: veias por chunk                                                                                                                                                                                                                                                                                                                                                                                           |
| `dirtMinHeight`           | int      | `0`       | Terra: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                                           |
| `dirtMaxHeight`           | int      | `256`     | Terra: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                                           |
| `gravelSize`              | int      | `33`      | Cascalho: tamanho da veia em blocos                                                                                                                                                                                                                                                                                                                                                                              |
| `gravelCount`             | int      | `8`       | Cascalho: veias por chunk                                                                                                                                                                                                                                                                                                                                                                                        |
| `gravelMinHeight`         | int      | `0`       | Cascalho: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                                        |
| `gravelMaxHeight`         | int      | `256`     | Cascalho: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                                        |
| `graniteSize`             | int      | `33`      | Granito: tamanho da veia em blocos                                                                                                                                                                                                                                                                                                                                                                               |
| `graniteCount`            | int      | `10`      | Granito: veias por chunk                                                                                                                                                                                                                                                                                                                                                                                         |
| `graniteMinHeight`        | int      | `0`       | Granito: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                                         |
| `graniteMaxHeight`        | int      | `80`      | Granito: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                                         |
| `dioriteSize`             | int      | `33`      | Diorito: tamanho da veia em blocos                                                                                                                                                                                                                                                                                                                                                                               |
| `dioriteCount`            | int      | `10`      | Diorito: veias por chunk                                                                                                                                                                                                                                                                                                                                                                                         |
| `dioriteMinHeight`        | int      | `0`       | Diorito: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                                         |
| `dioriteMaxHeight`        | int      | `80`      | Diorito: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                                         |
| `andesiteSize`            | int      | `33`      | Andesito: tamanho da veia em blocos                                                                                                                                                                                                                                                                                                                                                                              |
| `andesiteCount`           | int      | `10`      | Andesito: veias por chunk                                                                                                                                                                                                                                                                                                                                                                                        |
| `andesiteMinHeight`       | int      | `0`       | Andesito: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                                        |
| `andesiteMaxHeight`       | int      | `80`      | Andesito: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                                        |
| `coalSize`                | int      | `17`      | Carvão: tamanho da veia em blocos                                                                                                                                                                                                                                                                                                                                                                                |
| `coalCount`               | int      | `20`      | Carvão: veias por chunk                                                                                                                                                                                                                                                                                                                                                                                          |
| `coalMinHeight`           | int      | `0`       | Carvão: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                                          |
| `coalMaxHeight`           | int      | `128`     | Carvão: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                                          |
| `ironSize`                | int      | `9`       | Ferro: tamanho da veia em blocos                                                                                                                                                                                                                                                                                                                                                                                 |
| `ironCount`               | int      | `20`      | Ferro: veias por chunk                                                                                                                                                                                                                                                                                                                                                                                           |
| `ironMinHeight`           | int      | `0`       | Ferro: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                                           |
| `ironMaxHeight`           | int      | `64`      | Ferro: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                                           |
| `goldSize`                | int      | `9`       | Ouro: tamanho da veia em blocos                                                                                                                                                                                                                                                                                                                                                                                  |
| `goldCount`               | int      | `2`       | Ouro: veias por chunk                                                                                                                                                                                                                                                                                                                                                                                            |
| `goldMinHeight`           | int      | `0`       | Ouro: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                                            |
| `goldMaxHeight`           | int      | `32`      | Ouro: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                                            |
| `redstoneSize`            | int      | `8`       | Redstone: tamanho da veia em blocos                                                                                                                                                                                                                                                                                                                                                                              |
| `redstoneCount`           | int      | `8`       | Redstone: veias por chunk                                                                                                                                                                                                                                                                                                                                                                                        |
| `redstoneMinHeight`       | int      | `0`       | Redstone: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                                        |
| `redstoneMaxHeight`       | int      | `16`      | Redstone: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                                        |
| `diamondSize`             | int      | `8`       | Diamante: tamanho da veia em blocos                                                                                                                                                                                                                                                                                                                                                                              |
| `diamondCount`            | int      | `1`       | Diamante: veias por chunk                                                                                                                                                                                                                                                                                                                                                                                        |
| `diamondMinHeight`        | int      | `0`       | Diamante: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                                        |
| `diamondMaxHeight`        | int      | `16`      | Diamante: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                                        |
| `lapisSize`               | int      | `7`       | Lápis-lazúli: tamanho da veia em blocos                                                                                                                                                                                                                                                                                                                                                                          |
| `lapisCount`              | int      | `1`       | Lápis-lazúli: veias por chunk                                                                                                                                                                                                                                                                                                                                                                                    |
| `lapisCenterHeight`       | int      | `16`      | A altura Y em que as veias de lápis-lazúli se centralizam                                                                                                                                                                                                                                                                                                                                                        |
| `lapisSpread`             | int      | `16`      | Quanto as veias de lápis-lazúli se espalham acima e abaixo do centro                                                                                                                                                                                                                                                                                                                                             |

### Servidor

*o que cada grupo faz*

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

`control.server` decide este grupo: as linhas de `server.properties` que um pacote pode definir, com o modo de jogo, a dificuldade e os comandos em um mundo aberto para a LAN. Em um servidor dedicado, todo valor que um pacote define aqui é gravado em `server.properties` quando o servidor inicia, de modo que o arquivo nomeia o que está em vigor, e os que o servidor já leu também são definidos nele. Um mundo single player recebe o que um servidor integrado tem, como diz cada linha. Vazio, ou `-1` para um número, deixa o valor do próprio servidor, e com `control.server` em `off` toda linha permanece como o servidor a tem.

| Configuração           | Tipo                                                           | Padrão | O que faz                                                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------------- | -------------------------------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldGameMode`        | `survival`, `hardcore`, `creative`, `adventure` ou `spectator` | vazio  | O modo em que todo mundo novo é iniciado, aplicado apenas na criação em single player. Um servidor dedicado define todo mundo com o modo de seu `server.properties` a cada início, então ali o modo do pacote é gravado em `server.properties` (`gamemode` e `hardcore`) antes de os mundos carregarem. `hardcore` é sobrevivência mais o indicador hardcore do save inteiro, e `creative` também ativa os cheats |
| `worldLanCommands`     | booleano                                                       | `true` | `true`: um jogador que abre um mundo de um jogador para LAN pode deixar os comandos serem usados por todos que entrarem. `false`: deixa o botão Permitir trapaças da tela Abrir para LAN cinza e o mantém em `false`, e o mundo é aberto sem comandos seja qual for o pedido, `/publish` inclusive                                                                                                                |
| `worldDifficulty`      | lista                                                          | nenhum | Trava a dificuldade em `peaceful`, `easy`, `normal` ou `hard`. Uma dificuldade sozinha cobre todas as dimensões, e uma linha `dimension=difficulty` a sobrescreve para aquela. Um servidor dedicado grava a dificuldade do overworld em `server.properties` como `difficulty`                                                                                                                                     |
| `worldForceGameMode`   | booleano                                                       | vazio  | `true`: um jogador que entra é recolocado no modo de jogo do servidor toda vez, a linha `force-gamemode`. Um mundo single player aberto para a LAN também a recebe. `false`: um jogador que entra não é recolocado no modo de jogo do servidor                                                                                                                                                                    |
| `worldPvp`             | booleano                                                       | vazio  | `true`: os jogadores podem se ferir, a linha `pvp`. Um mundo de um jogador também a respeita. `false`: os jogadores não podem se ferir                                                                                                                                                                                                                                                                            |
| `worldFlight`          | booleano                                                       | vazio  | `true`: um jogador voando na sobrevivência é deixado em paz em vez de expulso, a linha `allow-flight`. Um mundo single player também a recebe. `false`: um jogador voando na sobrevivência é expulso                                                                                                                                                                                                              |
| `worldSpawnProtection` | int, -1 ou mais                                                | `-1`   | Quantos blocos ao redor do ponto de spawn só operadores podem construir, a linha `spawn-protection`, 0 para nenhum. Só um servidor dedicado protege seu spawn                                                                                                                                                                                                                                                     |
| `worldNether`          | booleano                                                       | vazio  | `true`: é possível entrar no Nether, a linha `allow-nether`. `false`: fecha o Nether também em um mundo de um jogador                                                                                                                                                                                                                                                                                             |
| `worldCommandBlocks`   | booleano                                                       | vazio  | `true`: os blocos de comando funcionam, a linha `enable-command-block`. Um mundo single player já os executa, e `false` os desliga ali também                                                                                                                                                                                                                                                                     |
| `worldIdleTimeout`     | int, -1 ou mais                                                | `-1`   | Quantos minutos um jogador pode ficar parado antes de ser expulso, a linha `player-idle-timeout`, 0 para nunca. Um mundo single player também a recebe                                                                                                                                                                                                                                                            |
| `worldMotd`            | texto                                                          | vazio  | A linha exibida sob o nome do servidor na lista de servidores, a linha `motd`. Um mundo single player aberto para a LAN a exibe no lugar do dono e do nome do mundo                                                                                                                                                                                                                                               |
| `worldMaxSize`         | int, -1 a 29999984                                             | `-1`   | O mais longe, em blocos a partir do centro, que a borda de um mundo pode chegar, a linha `max-world-size`. Um mundo single player também a recebe                                                                                                                                                                                                                                                                 |
| `worldStructures`      | booleano                                                       | vazio  | `true`: um mundo novo gera estruturas, a linha `generate-structures` e a opção Gerar estruturas da tela de mundo. Só é aplicado a um mundo no momento em que ele é criado. `false`: um mundo novo não gera estruturas                                                                                                                                                                                             |
| `worldSpawnMonsters`   | booleano                                                       | vazio  | `true`: monstros hostis nascem, a linha `spawn-monsters`. `false`: os impede também em um mundo de um jogador                                                                                                                                                                                                                                                                                                     |
| `worldSpawnAnimals`    | booleano                                                       | vazio  | `true`: animais nascem, a linha `spawn-animals`. `false`: os impede também em um mundo de um jogador                                                                                                                                                                                                                                                                                                              |
| `worldSpawnNpcs`       | booleano                                                       | vazio  | `true`: aldeões nascem, a linha `spawn-npcs`. `false`: os impede também em um mundo de um jogador                                                                                                                                                                                                                                                                                                                 |
| `worldViewDistance`    | int, -1 a 32                                                   | `-1`   | A quantos chunks de distância um servidor dedicado envia o mundo a cada jogador, a linha `view-distance`. Um mundo single player segue a distância de renderização                                                                                                                                                                                                                                                |
| `worldBuildHeight`     | int, -1 a 256                                                  | `-1`   | O maior y em que um bloco pode ser colocado, a linha `max-build-height`, arredondado para um múltiplo de 16 entre 64 e 256. Um mundo single player também a recebe                                                                                                                                                                                                                                                |

**`worldGameMode`** (grupo `server`): `survival`, `hardcore`, `creative`, `adventure` ou `spectator`. Aplicado apenas na criação do mundo; mundos existentes não são tocados, e mudar o modo depois é deixado em paz. `hardcore` é sobrevivência mais o indicador hardcore do save inteiro do vanilla; `creative` também ativa os cheats, como a caixa de seleção da tela de criação faria. A tela de criação abre com o modo (e a seed do pacote) já selecionados; um jogador pode alterá-lo ali, mas o pacote o redefine na criação. `adventure` e `spectator` não são oferecidos nessa tela e são aplicados quando o mundo é criado.

**`worldLanCommands`** (grupo `server`): `true` (padrão) deixa a tela Abrir para LAN como o vanilla a tem. `false` deixa cinza o botão Permitir Cheats e o mantém desligado, de modo que um jogador que abre o mundo para a LAN não possa entregar os comandos a todos que entrarem. O mundo é aberto sem comandos também no lado do servidor, seja o que for que os peça, `/publish` inclusive. Governa apenas a abertura para a LAN; um servidor dedicado não é afetado.

**`worldDifficulty`** (grupo `server`): `peaceful`, `easy`, `normal` ou `hard`. Um valor sozinho cobre todas as dimensões; linhas `dimension=difficulty` (`-1=hard`) sobrescrevem por dimensão. A trava vale também contra o menu de pausa. Vazio (padrão) deixa a dificuldade para o jogador.

### Log

*o que cada grupo faz*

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

| Configuração           | Tipo     | Padrão | O que faz                                                                                                                                         |
| ---------------------- | -------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedOres`       | booleano | `true` | `true`: registra no log a primeira vez que cada mod e tipo de minério é barrado. `false`: nada é registrado para isso                             |
| `logBlockedBiomes`     | booleano | `true` | `true`: registra no log uma contagem por mod de quais biomas foram bloqueados. `false`: nada é registrado                                         |
| `logBlockedGenerators` | booleano | `true` | `true`: registra a primeira vez que cada mod e gerador é bloqueado. `false`: nada é registrado                                                    |
| `logBlockedRecipes`    | booleano | `true` | `true`: registra no log uma contagem por mod do que foi bloqueado. `false`: nada é registrado                                                     |
| `logBlockReplacements` | booleano | `true` | `true`: registra no log a primeira vez que cada substituição é feita, e um total quando um mundo se atualiza. `false`: nada é registrado para ela |

`logBlockedOres`, `logBlockedBiomes`, `logBlockedRecipes` e `logBlockReplacements` registram cada um a primeira vez que algo é recusado, para que você veja o que uma regra de bloqueio realmente pegou em vez de adivinhar pelo que está faltando. São a primeira coisa a ligar quando uma regra parece não fazer nada, ou fazer demais.

Os operadores são avisados no chat quando um pacote registra erros. A config do mod pode fazer com que eles também sejam avisados sobre alertas:

| Opção             | Categoria | Padrão  | O que faz                                                                                                                                                                      |
| ----------------- | --------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `tellOpsWarnings` | `packs`   | `false` | `true`: os operadores também são avisados, uma vez, de quais pacotes registraram alertas, ao entrarem ou assim que o alerta é registrado. `false`: são avisados só sobre erros |

### Receitas

*o que cada grupo faz*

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

| Configuração          | Tipo                         | Padrão      | O que faz                                                                                                                                                                                                                                                                                                                                                                                   |
| --------------------- | ---------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockRecipes`        | booleano                     | `false`     | `true`: remove toda receita de criação exceto as dos mods em `recipeWhitelist`. A whitelist tem só `minecraft` por padrão, então as receitas do vanilla ficam e as de todos os outros mods saem; liste o namespace do seu próprio pacote para manter as receitas dele. Adições do CraftTweaker e do GroovyScript sempre sobrevivem. `false`: as receitas de criação são mantidas como estão |
| `recipeWhitelist`     | lista de ids de mods         | `minecraft` | Os mods cujas receitas de criação sobrevivem                                                                                                                                                                                                                                                                                                                                                |
| `blockedRecipeMods`   | lista de ids de mods         | nenhum      | Mods cujas receitas de criação são removidas por completo, diga o que disser a whitelist                                                                                                                                                                                                                                                                                                    |
| `blockFurnaceRecipes` | booleano                     | `false`     | `true`: o mesmo para receitas de fornalha, com o mod lido a partir do item produzido. `false`: nenhuma receita de fornalha é removida                                                                                                                                                                                                                                                       |
| `furnaceWhitelist`    | lista de ids de mods         | `minecraft` | Os mods cujas receitas de fornalha sobrevivem                                                                                                                                                                                                                                                                                                                                               |
| `blockedFurnaceMods`  | lista de ids de mods         | nenhum      | Mods cujas receitas de fornalha são removidas por completo                                                                                                                                                                                                                                                                                                                                  |
| `recipeMatch`         | `recipe`, `output` ou `both` | `recipe`    | De onde o id do mod é lido quando as receitas de criação são bloqueadas: o nome da própria receita, o item que ela faz, ou qualquer um dos dois, o que bloqueia quando qualquer um corresponde e poupa quando qualquer um está na whitelist                                                                                                                                                 |

`blockRecipes` e `blockFurnaceRecipes` removem tudo exceto os mods de suas whitelists. As duas whitelists têm só `minecraft` por padrão, então as receitas do vanilla ficam e as de todos os outros mods saem; liste o namespace do seu próprio pacote para manter as receitas dele. Adições do CraftTweaker e do GroovyScript sempre sobrevivem, diga o que disser a whitelist. As whitelists são `recipeWhitelist` e `furnaceWhitelist`; `blockedRecipeMods` e `blockedFurnaceMods` seguem o caminho oposto e removem as receitas de um mod nomeado, diga o que disser a whitelist. `recipeMatch` decide de onde o id do mod é lido quando as receitas de criação são bloqueadas: `recipe`, o padrão, usa o nome da própria receita, `output` usa o item que ela faz, e `both` bloqueia quando qualquer um corresponde e poupa quando qualquer um está na whitelist.

#### Recarregando receitas

*o que cada grupo faz*

As receitas normalmente são lidas uma vez, na inicialização. Uma configuração do mod faz com que `/rdplserver reload` as rode de novo:

| Opção     | Categoria | Padrão  | O que faz                                                                                                                                                                                                                                               |
| --------- | --------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `recipes` | `reload`  | `false` | `true`: `/rdplserver reload` também roda de novo as mudanças de receita de criação, de fornalha e de dicionário de minérios. Receitas que outro mod ou script adicionou não são tocadas. `false`: é preciso reiniciar para qualquer uma dessas mudanças |

Um arquivo que substitui uma receita inteira ainda precisa de reinício, e o log diz qual. Os jogadores devem relogar para ver as receitas alteradas no livro de receitas e no JEI.

Algumas outras coisas também esperam um reinício: um tipo de entidade com `kind`, e uma definição de bloco ou item com `container`. O log diz cada uma que foi adicionada, alterada ou removida. Os geradores rodam de novo logo depois que os pacotes são varridos, e os jogadores de um servidor que têm o mod atualizam o próprio lado sozinhos. Com `vanillaClients` ligado, eles não atualizam.

---

[Índice](../../HOWTO.md#português-brasil) · [← Anterior](09-control-1.md) · [Próximo →](10-other-mods.md)
