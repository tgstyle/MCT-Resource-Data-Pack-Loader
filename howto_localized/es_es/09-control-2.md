[Contenido](../../HOWTO.md#español) · [← Anterior](09-control-1.md) · [Siguiente →](10-other-mods.md)

## Qué hace cada grupo

*control*

### Minerales

*qué hace cada grupo*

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

| Ajuste                           | Tipo                      | Por defecto     | Qué hace                                                                                                                                                                                                                                                                                                                                                        |
| -------------------------------- | ------------------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockOres`                      | booleano                  | `false`         | `true`: impide que todos los mods y Minecraft generen minerales, salvo los mods nombrados en `oreWhitelist`. Solo se puede alcanzar la generación que pasa por el evento de generación de minerales de Forge, que es la de Minecraft y la de la mayoría de los mods, pero no la de todos. `false`: los minerales se generan con normalidad y no se bloquea nada |
| `oreWhitelist`                   | lista de ids de mod       | `["minecraft"]` | Los mods a los que se sigue permitiendo generar minerales mientras `blockOres` sea `true`                                                                                                                                                                                                                                                                       |
| `oreTypes`                       | lista de tipos de mineral | ninguno         | A qué tipos de mineral se aplica el bloqueo, escritos como nombres de Forge, `COAL`, `IRON`. Vacío significa todos los tipos                                                                                                                                                                                                                                    |
| `oreTypesAreBlacklist`           | booleano                  | `true`          | `true`: los tipos de `oreTypes` son los bloqueados. `false`: solo generan esos tipos                                                                                                                                                                                                                                                                            |
| `blockOreDimensions`             | lista de enteros          | ninguno         | Las dimensiones a las que se aplica el bloqueo de minerales, y si está vacía, todas. Una dimensión fuera del alcance no se toca en absoluto, así que los minerales de otro mod se generan allí mientras el Overworld sigue bloqueado                                                                                                                            |
| `blockOreDimensionsAreBlacklist` | booleano                  | `false`         | `true`: las dimensiones listadas son las que se dejan en paz. `false`: solo se afectan las dimensiones listadas                                                                                                                                                                                                                                                 |
| `prospectItems`                  | lista de `item=entries`   | ninguno         | Ítems que prospectan entradas de generación de mundo con forma de `vein` cuando un jugador agachado rompe un bloque con uno en la mano. La forma se explica en el párrafo siguiente                                                                                                                                                                             |
| `prospectItemsAreBlacklist`      | booleano                  | `false`         | `true`: la lista de cada ítem son las entradas que no lee. `false`: la lista de cada ítem son las entradas que sí lee                                                                                                                                                                                                                                           |
| `prospectWear`                   | entero                    | `2`             | Cuántas veces el desgaste normal le cuesta a la herramienta una rotura de prospección. `2`, el doble, es lo mínimo permitido, y un ítem sin durabilidad no paga nada                                                                                                                                                                                            |
| `prospectSlow`                   | entero                    | `2`             | Cuántas veces más tarda un jugador agachado con un ítem etiquetado en romper un bloque. `1` es velocidad normal                                                                                                                                                                                                                                                 |
| `prospectDrops`                  | booleano                  | `false`         | `true`: un bloque roto en modo prospección sigue soltando drops y dando experiencia. `false`: la muestra se consume                                                                                                                                                                                                                                             |

**La lectura.** Una entrada de `prospectItems` se escribe `item=entry|entry[,radius in chunks]`, o `item=*[,radius]` para cada entrada de veta, con 8 como radio por defecto. A un jugador agachado que rompe un bloque con uno de estos ítems en la mano se le dice, por cada entrada que lee, `Possible hit on <ore> <direction> of this location, <deeper down | higher up | at about this depth>` — uno de ocho puntos cardinales desde el bloque roto hasta la veta sembrada más cercana, y nunca una posición; `at this location` cuando el bloque ya está dentro del alcance de la veta, y `No sign of anything here` cuando no hay nada sembrado en el radio. El mineral se nombra con el `prospectAs` de la entrada, o si no con el nombre de su archivo. La lectura repite las mismas tiradas que hace la generación, así que acierta sobre terreno que aún no se ha creado, y un ítem etiquetado dice en su descripción emergente qué prospecta.

### Biomas

*qué hace cada grupo*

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

| Ajuste                             | Tipo                      | Por defecto       | Qué hace                                                                                                                                                                                                                                                                                                                                                                             |
| ---------------------------------- | ------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockBiomes`                      | booleano                  | `false`           | `true`: impide que se genere cualquier bioma salvo los de los mods de `biomeWhitelist`. Los biomas bloqueados se sustituyen en el mapa de biomas terminado, la única forma de alcanzar océanos, islas de hongos, variantes de mesa, jungla, colinas y costas. Bloquea todos y el Overworld se convierte por sí solo en un mundo vacío. `false`: los biomas se generan con normalidad |
| `biomeWhitelist`                   | lista de ids de mod       | `minecraft`       | Los mods cuyos biomas se siguen generando mientras `blockBiomes` está activado. Un bioma de un pack usa el espacio de nombres del pack                                                                                                                                                                                                                                               |
| `biomeNames`                       | lista de nombres de bioma | ninguno           | Biomas a los que se aplica por nombre, sea quien sea su propietario y diga lo que diga la lista blanca. Un nombre común como `Birch Forest`, un nombre de registro completo, una ruta simple como `mesa`, o un tipo del diccionario de biomas `#`, sin importar mayúsculas o minúsculas                                                                                              |
| `biomeNamesAreBlacklist`           | booleano                  | `true`            | `true`: los nombres de `biomeNames` se bloquean. `false`: solo se generan esos nombres                                                                                                                                                                                                                                                                                               |
| `blockBiomeDimensions`             | lista de enteros          | `0`, el Overworld | Las dimensiones a las que se aplica el bloqueo de biomas. Vacío significa todas                                                                                                                                                                                                                                                                                                      |
| `blockBiomeDimensionsAreBlacklist` | booleano                  | `false`           | `true`: el bloqueo se salta las dimensiones listadas. `false`: se aplica solo a ellas                                                                                                                                                                                                                                                                                                |

`blockBiomes` y `biomeWhitelist` funcionan por mod, y `biomeNames` con `biomeNamesAreBlacklist` por nombre. Los biomas bloqueados se sustituyen en el mapa de biomas terminado, que es la única forma de alcanzar océanos, islas de hongos, variantes de mesa, jungla, colinas y costas, que se eligen fuera de las listas que un mod puede editar. Bloquea todos los biomas y el Overworld se convierte por sí solo en un mundo vacío. `blockBiomeDimensions` limita todo ello a ciertas dimensiones (si está vacía, todas), y `blockBiomeDimensionsAreBlacklist` convierte esa lista en una exclusión.

`biomeNames`, `biomeWhitelist` y `flatBedrockBiomes` admiten también entradas con patrón y combinadas, además de los nombres simples. Esto bloquea la mesa, todo bioma cuyo nombre termina en `ocean` y todo bioma con `ocean` en el nombre que sea frío u océano profundo:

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

| Entrada                 | Coincide con                                                                                                                                                         |
| ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `{"regex": "<patrón>"}` | Biomas cuyo nombre completo del registro, como `minecraft:deep_ocean`, coincide con todo el patrón. En `biomeWhitelist` la entrada prueba el bioma, no el id del mod |
| `{"and": [<entradas>]}` | Biomas que coinciden con todas las entradas que contiene                                                                                                             |
| `{"or": [<entradas>]}`  | Biomas que coinciden con al menos una de las entradas que contiene                                                                                                   |

Una entrada dentro de `and` u `or` es un nombre simple, en las formas de arriba, u otro objeto. Un patrón que no es una expresión regular válida se registra en el log con el archivo, la lista y el patrón, y su entrada se ignora. Un patrón que no coincide con ningún bioma registrado también se registra. Consulta la página de referencia para la tabla completa.

#### Características y lagos por bioma

*qué hace cada grupo*

**Una entrada de bioma puede quitar características del mundo y añadir un lago.** El objeto `biomes` dentro de `settings` admite una entrada por bioma, nombrada por su id, una ruta sin más como `plains`, un nombre amigable o un tipo de bioma `#` como `#SANDY`. `remove_features` enumera las características que dejan de generarse en los biomas que nombra la entrada. `lakes` añade un lago de un bloque elegido en ellos.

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

| Clave             | Tipo          | Por defecto | Qué hace                                                                                                                                                                                                                                |
| ----------------- | ------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `remove_features` | lista de ids  | ninguno     | Características cuya generación se cancela en los biomas que nombra la entrada. Un id que no está en la tabla de abajo se registra una vez con los ids conocidos y se ignora                                                            |
| `lakes`           | objeto        | ninguno     | Añade un lago de `block` en los biomas que nombra la entrada, colocado por el generador de lagos de vanilla cuando termina la población del chunk. Un chunk con una aldea no recibe ninguno, igual que con los lagos de agua de vanilla |
| `lakes.block`     | id de bloque  | ninguno     | El bloque con el que se llena el lago, `minecraft:water`, `minecraft:lava` o cualquier otro bloque. Obligatorio                                                                                                                         |
| `lakes.chance`    | número entero | `4`         | Uno de cada tantos chunks recibe un lago, como `waterLakeChance` de vanilla. `1` es todos los chunks. Cada lago es un intento en un sitio al azar, y un intento que no encuentra sitio para el lago no pone nada                        |

| Id de característica          | Qué deja de generarse                      |
| ----------------------------- | ------------------------------------------ |
| `minecraft:tree`              | Árboles                                    |
| `minecraft:flower`            | Flores                                     |
| `minecraft:grass`             | Hierba alta y helechos                     |
| `minecraft:dead_bush`         | Arbustos muertos                           |
| `minecraft:mushroom`          | Setas                                      |
| `minecraft:big_mushroom`      | Setas gigantes                             |
| `minecraft:reed`              | Caña de azúcar                             |
| `minecraft:cactus`            | Cactus                                     |
| `minecraft:sand`              | Parches de arena                           |
| `minecraft:gravel`            | Parches de grava                           |
| `minecraft:clay`              | Parches de arcilla                         |
| `minecraft:lily_pad`          | Nenúfares                                  |
| `minecraft:pumpkin`           | Parches de calabaza                        |
| `minecraft:desert_well`       | Pozos del desierto                         |
| `minecraft:ice_spike`         | Picos de hielo                             |
| `minecraft:fossil`            | Fósiles                                    |
| `minecraft:forest_rock`       | Rocas musgosas                             |
| `minecraft:lake_water`        | Lagos de agua                              |
| `minecraft:lake_lava`         | Lagos de lava                              |
| `minecraft:dungeon`           | Mazmorras                                  |
| `minecraft:animals`           | Animales que aparecen con el chunk         |
| `minecraft:freeze`            | Capas de hielo y nieve en la superficie    |
| `minecraft:nether_fire`       | Fuego del Nether                           |
| `minecraft:nether_glowstone`  | Agrupaciones de piedra luminosa del Nether |
| `minecraft:nether_lava`       | Lava del Nether                            |
| `minecraft:nether_lava_small` | Bolsas pequeñas de lava del Nether         |
| `minecraft:nether_magma`      | Magma del Nether                           |

Una característica se juzga por el bioma en un punto del chunk que se está poblando, así que un chunk en el borde de un bioma sigue a ese bioma entero. `minecraft:lake_water` y `minecraft:lake_lava` detienen los lagos que el generador del mundo crea por sí mismo y dejan los que añade `lakes`.

### Generadores

*qué hace cada grupo*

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

| Ajuste                                 | Tipo                                                | Por defecto       | Qué hace                                                                                                                                                                                                                                                                                                                                  |
| -------------------------------------- | --------------------------------------------------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockWorldGenerators`                 | booleano                                            | `false`           | `true`: impide que otros mods generen a través de sus propios generadores de mundo, que es como los mods añaden lo que los eventos de Forge nunca ven: islas de slimes, cristales de cueva y cosas así. La generación de los packs de este mod nunca se bloquea. `false`: los generadores de mundo de otros mods funcionan con normalidad |
| `generatorWhitelist`                   | lista de ids de mod                                 | `minecraft`       | Los mods que aún pueden ejecutar sus propios generadores                                                                                                                                                                                                                                                                                  |
| `blockedGenerators`                    | lista de ids de mod o fragmentos de nombre de clase | ninguno           | Generadores concretos bloqueados sin más, diga lo que diga la lista blanca                                                                                                                                                                                                                                                                |
| `blockGeneratorDimensions`             | lista de enteros                                    | `0`, el Overworld | Las dimensiones a las que se aplica. Vacía significa todas                                                                                                                                                                                                                                                                                |
| `blockGeneratorDimensionsAreBlacklist` | booleano                                            | `false`           | `true`: el bloqueo se salta las dimensiones listadas. `false`: se aplica solo a ellas                                                                                                                                                                                                                                                     |
| `generatorTypes`                       | lista de tipos                                      | ninguno           | Bloquea por lo que produce un generador en lugar de por quién lo posee: `ores`, `structures`, `flora`, `lakes`, `terrain`, o `unknown` para los que no coincidieron con nada                                                                                                                                                              |
| `generatorTypesAreBlacklist`           | booleano                                            | `true`            | `true`: los tipos de `generatorTypes` son los bloqueados. `false`: solo generan esos tipos                                                                                                                                                                                                                                                |
| `generatorTypeMap`                     | lista de `pattern=type`                             | ninguno           | Tipos para generadores cuyo nombre de clase no los describe, siendo el patrón un id de mod o parte del nombre de clase de un generador. Las entradas asignadas se comprueban antes que las palabras integradas, así que también corrigen un generador que las palabras interpretan mal                                                    |
| `logBlockedGenerators`                 | booleano                                            | `true`            | `true`: registra cada generador con el tipo que se le dio la primera vez que se bloquea. `/rdplserver generators` muestra los totales acumulados por mod y tipo. `false`: no se registra nada                                                                                                                                             |

`blockWorldGenerators` impide que otros mods generen a través de sus propios generadores de mundo, que es como los mods añaden lo que los eventos de Forge nunca ven: islas de slimes, cristales de cueva y cosas así. `generatorWhitelist` mantiene los mods indicados, `blockedGenerators` nombra generadores concretos, y la generación de los packs de este mod nunca se bloquea. `blockGeneratorDimensions` lo limita a ciertas dimensiones, y `blockGeneratorDimensionsAreBlacklist` invierte la lista.

`generatorTypes` bloquea por lo que produce un generador en lugar de por el mod que lo posee: `ores`, `structures`, `flora`, `lakes`, `terrain`, o `unknown` para los que no coincidieron con nada. `generatorTypesAreBlacklist` decide el sentido: con `true`, se bloquean los tipos indicados; con `false`, solo se generan los tipos indicados. Un tipo bloquea diga lo que diga la lista blanca, igual que `oreTypes`, de modo que puedes impedir que cualquier mod añada minerales sin tocar sus mazmorras ni sus árboles.

El tipo sale del nombre de clase del generador, comparado con una lista integrada de palabras por tipo. Eso interpreta bien la mayoría de los mods: `NetherOreGenerator` es de minerales, `SlimeIslandGenerator` es de estructuras, pero un generador con un nombre que no alude a nada en particular, como el `SimpleGenHandler` de ProjectRed o el `DEWorldGenHandler` de Draconic Evolution, resulta ser `unknown`. `generatorTypeMap` lo corrige a mano, un `pattern=type` por línea, donde el patrón es un id de mod o parte del nombre de clase de un generador:

```
mrtjpcore=ores
deworldgenhandler=structures
```

Las entradas asignadas se comprueban antes que las palabras integradas, así que también corrigen un generador que las palabras interpretan mal. Pon `logBlockedGenerators` en `true` y cada generador se anota en el registro con el tipo que se le asignó la primera vez que se bloquea, y `/rdplserver generators` muestra los totales acumulados por mod y tipo.

### Sustituciones

*qué hace cada grupo*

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

| Ajuste                                   | Tipo                   | Por defecto | Qué hace                                                                                                                                                                                           |
| ---------------------------------------- | ---------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blockReplacements`                      | lista de `block=block` | ninguno     | Bloques que se cambian en chunks que ya existen, con un meta opcional a cada lado. Cada chunk se procesa una sola vez al cargarse y se marca en sus propios datos, así que nunca se hace dos veces |
| `blockReplacementDimensions`             | lista de enteros       | ninguno     | Las dimensiones a las que se aplica. Vacía significa todas                                                                                                                                         |
| `blockReplacementDimensionsAreBlacklist` | booleano               | `false`     | `true`: la sustitución se salta las dimensiones listadas. `false`: se aplica solo a ellas                                                                                                          |
| `blockReplacementMinHeight`              | entero                 | `0`         | La y más baja que examina                                                                                                                                                                          |
| `blockReplacementMaxHeight`              | entero                 | `255`       | La y más alta que examina                                                                                                                                                                          |
| `blockReplacementKey`                    | cadena                 | `0000`      | Cámbiala y todos los chunks pasan de nuevo por la sustitución                                                                                                                                      |

`blockReplacements` cambia bloques en chunks que ya existen, un `block=block` por línea, con un meta opcional a cada lado:

```
bigreactors:oreyellorite=minecraft:stone
mekanism:oreblock:0=minecraft:stone
tconstruct:ore:0=minecraft:netherrack
```

Cada chunk se procesa una sola vez, al cargarse desde el disco, y se marca en los datos del propio chunk para que nunca se haga dos veces. Un chunk que se genera por primera vez se limpia la siguiente vez que se carga y no de inmediato, porque los chunks vecinos siguen escribiendo en él mientras se genera. Un chunk en el borde de la tierra explorada se limpia pero no se marca, de modo que se vuelve a limpiar cuando existe el terreno que lo rodea. `blockReplacementDimensions` y `blockReplacementDimensionsAreBlacklist` eligen dónde, `blockReplacementMinHeight` y `blockReplacementMaxHeight` eligen la franja del mundo que se examina, y `blockReplacementKey` es una cadena que cambias para que todos los chunks pasen por el proceso otra vez. Se ejecuta con `retrogen` en `true` o en `false`, ya que un mundo que necesita limpieza suele ser uno al que no quieres añadir vetas nuevas. Solo cambia bloques: algo que un mod generó como estructura no puede retirarse así, porque el terreno al que sustituyó nunca se guardó.

### Aldeas

*qué hace cada grupo*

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

| Ajuste                      | Tipo                            | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                |
| --------------------------- | ------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageBlocks`             | lista de `original=replacement` | ninguno     | Los bloques con los que se construyen las piezas de aldea, aplicados después de que todos los demás mods hayan dicho lo suyo. Un par puede llevar una probabilidad y una condición, y entonces es una regla; los campos están en la tabla de más abajo                                                                                                                  |
| `villagePieces`             | lista de nombres de pieza       | ninguno     | Piezas de aldea vanilla nombradas una por línea: `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1`, `field2`. Una parcela de pack se nombra por su propia plantilla, y también las piezas que añaden otros mods                                                                                                                       |
| `villagePiecesAreBlacklist` | booleano                        | `true`      | `true`: se bloquean las piezas indicadas. `false`: solo se generan esas piezas, y una lista blanca solo retira las piezas propias de vanilla                                                                                                                                                                                                                            |
| `villagePlotsLeast`         | entero                          | `0`         | Las menos parcelas construidas con las que se conforma una aldea, contando casas, campos y parcelas de pack pero nunca caminos, antorchas ni el pozo. Una aldea que se traza más pequeña se vuelve a hacer crecer unas cuantas veces y gana el trazado más grande. `0` mantiene vanilla                                                                                 |
| `villagePlotsBackRow`       | booleano                        | `true`      | `true`: una vez que la aldea ha crecido, una segunda pasada asienta una parcela justo detrás de cada parcela que da a una calle, girada para mirarla, con el mismo sorteo y la misma prueba de espacio, de modo que el interior de una manzana entre dos calles se construye en lugar de quedar vacío. `false`: el interior de una manzana entre dos calles queda vacío |
| `villagePlotsMost`          | entero                          | `0`         | Las más que puede tener; al llegar al máximo deja de crecer por completo, sin más edificios ni más caminos. `0` mantiene vanilla                                                                                                                                                                                                                                        |
| `villageTieStreets`         | booleano                        | `true`      | `true`: un distrito que no puede hacer crecer sus calles hasta la aldea ya existente recibe una calle de enlace recta trazada hasta la calle más cercana con la que se alinea. `false`: ese distrito se desmonta                                                                                                                                                        |
| `villageCitySpacing`        | entero, de 0 a 256              | `0`         | `1`, con `terrainAdaptation` en `true`, hace de cada distrito del mundo una ciudad, la ciudad continua. En 1.12.2 solo `1` cambia algo: `0` y cualquier otro número siguen sembrando las aldeas según `structureSpacing`                                                                                                                                                |
| `villageBlockSizes`         | lista de `size=weight`          | ninguno     | Cuánto de profundas son las manzanas entre las calles paralelas de una ciudad, tirado una vez por distrito a partir de la posición de su plaza. Vacía, dimensiona todas las manzanas según la parcela más grande que incluye el pack                                                                                                                                    |
| `villageLayout`             | cadena                          | vacía       | Nombra un [mapa de trazado de ciudad](07-generating-the-world.md#mapas-de-trazado-de-ciudades), o una lista ponderada de ellos, que dispone la aldea a partir de un plano de calles dibujado en lugar de hacerla crecer                                                                                                                                                 |

Las aldeas usan las mismas listas `structure=value` que cualquier otra estructura, bajo el nombre `villages`, de modo que `structureSpacing`, `structureMinDistanceFromSpawn`, `structureBiomes` y `structureBiomesAreBlacklist` las alcanzan todas. Una lista `structureBiomes` que no sea lista negra también añade cualquier bioma nombrado que la lista propia de la estructura nunca contuvo, de modo que las aldeas pueden enviarse a las montañas; nómbralos por su nombre de registro para eso, ya que solo los nombres de registro pueden añadir. Su separación tiene un mínimo de 9, porque vanilla le resta 8. `villagePieces` pertenece al mismo grupo, así que un solo interruptor cubre todo lo relativo a dónde van las aldeas y con qué se construyen, mientras que el grupo `villages` cubre únicamente las parcelas que añade un pack.

`villageBlocks` sustituye los bloques con los que se construye una aldea, como pares `original=replacement`: `minecraft:cobblestone=mypack:ruby_brick`. Se aplica después de que todos los demás mods hayan dicho lo suyo, así que un pack siempre gana, incluso frente a mods que cambian los materiales de aldea por bioma. Ambos lados aceptan un nombre de bloque simple o un nombre con estados. Los caminos se nombran aparte con `villagePathBlock` y sus hermanos.

Un par puede llevar detrás una probabilidad y una condición, escritas como campos separados por comas, y entonces es una regla y no un simple cambio. `minecraft:cobblestone=minecraft:mossy_cobblestone,20` desgasta una quinta parte de los adoquines que coloca una aldea; `minecraft:planks=minecraft:sandstone,100,under=minecraft:sand` cambia el suelo solo donde una casa se levanta sobre arena. Los campos que siguen al par pueden darse en cualquier orden, y una entrada que nombre un campo que no pueda leerse se rechaza entera en lugar de aplicarse a medias.

| Campo    | Valor              | Por defecto | Qué hace                                                             |
| -------- | ------------------ | ----------- | -------------------------------------------------------------------- |
| chance   | entero, de 1 a 100 | `100`       | Con qué frecuencia se aplica la regla, sobre cien                    |
| `at=`    | nombre de bloque   | ninguno     | Solo donde este bloque ya está en el lugar sobre el que se construye |
| `under=` | nombre de bloque   | ninguno     | Solo donde este bloque queda justo debajo del lugar                  |

Un par simple se responde cuando una pieza le pregunta al juego con qué debe construir, así que cambia todos los muros de ese bloque a la vez. Una regla se pondera donde el bloque se coloca realmente, un lugar cada vez, que es lo que permite que una probabilidad y una condición signifiquen algo, y ve el bloque tal como está a punto de colocarse, después de que cualquier par simple haya dicho lo suyo. Los lugares sobre los que cae una probabilidad se calculan a partir de la semilla del mundo y del propio lugar, de modo que el mismo mundo siempre desgasta los mismos bloques, por muchas veces que se genere.

Los caminos nunca se rigen por reglas, para que las pendientes, los puentes y los diseños de cruce sigan leyendo el camino que trazaron. Una parcela de plantilla coloca su propio archivo `.nbt` en lugar de construir a la manera del juego, así que las reglas no llegan a su interior; sus bloques son los del archivo. Tanto los pares simples como las reglas funcionan con `terrainAdaptation` en `true` o en `false`.

`villagePieces` nombra piezas de aldea vanilla: `house1`, `house2`, `house3`, `house4garden`, `church`, `woodhut`, `hall`, `field1` y `field2`, y `villagePiecesAreBlacklist` decide el sentido, de modo que puedes quitar los campos de trigo de vanilla y dejar las casas, o listar las únicas piezas que quieres. Una parcela de pack se nombra por su propia plantilla: el nombre completo, `mypack:big_house`, o solo `big_house`, o el nombre propio de la parcela si lo prefieres. Así, un pack puede incluir diez parcelas y una plantilla de mundo puede quitar una de ellas sin tocar las otras nueve. Lo mismo vale para las piezas que añaden otros mods, entre ellas las casas de Tektopia o las parcelas de Recurrent Complex: una lista blanca solo retira las piezas propias de vanilla, así que listar las de vanilla que quieres no borrará en silencio las de otro. Para quitar una pieza de un mod, usa una lista negra y nómbrala, `tekhouse2` y similares.

`villagePlotsLeast` y `villagePlotsMost` acotan con cuántas parcelas se construye una aldea, contando casas, campos y parcelas de pack, nunca caminos, antorchas ni el pozo. Una aldea que se traza por debajo del mínimo se vuelve a hacer crecer a un tamaño mayor, unos cuantos intentos, y gana el trazado más grande, así que un terreno angosto aún puede quedarse corto. Al llegar al máximo la aldea deja de crecer por completo: ni más edificios ni más caminos. `0` en cualquiera de los extremos mantiene ahí el comportamiento vanilla.

`villageTieStreets`, `true` salvo que se indique lo contrario, tiende una calle de enlace para un distrito que no puede hacer crecer sus calles hasta la aldea ya existente: una calle recta de anchura completa desde uno de los extremos de calle del distrito hasta la calle existente más cercana con la que se alinea, cuando esa línea es más larga que la anchura de un camino, no pasa de 112 filas, está libre de toda pieza, no queda junto a una calle paralela, no atraviesa un túnel y es lo bastante llana para caminar. Sin ella, ese distrito se deshace, que es lo que mantiene una ciudad en terreno accidentado reducida a su plaza y cuatro calles; con ella, el distrito se une y sigue creciendo. Una ciudad en terreno llano rara vez la necesita, y es `true` por defecto para que un pack que pide una ciudad grande la obtenga; ponla en `false` para mantener pequeña una ciudad en terreno accidentado.

`villageBlockSizes` establece cuánto de profundas son las manzanas entre las calles paralelas de una ciudad, como entradas ponderadas `size=weight`: `32=3` y `64=1` trazan tres distritos de cada cuatro con manzanas de 32 de profundidad y el resto con 64. Cada distrito tira su tamaño una vez a partir de la posición de su plaza, así que el mismo mundo siempre obtiene la misma mezcla. Sus calles ramifican calles laterales a lo largo de su longitud cada dos manzanas más una anchura de camino, de modo que un distrito de 16 es una cuadrícula fina y uno de 64 una gruesa, y dos calles paralelas conservan entre sí esa cantidad de bloques más los del distrito vecino, así que un distrito de 32 junto a uno de 64 deja 96 entre ellas. Solo se construyen a lo largo de las calles de un distrito las parcelas que caben en la profundidad, y entre las que caben, la probabilidad de una parcela es su peso por su anchura, de modo que las manzanas profundas favorecen los edificios que las llenan y una parcela de 64 de ancho nunca da a una manzana de 32 de profundidad. La longitud de las calles y la separación de las plazas siguen la parcela más grande que incluye el pack, que es lo que permite que todos los distritos lleguen a la ciudad. Vacía, dimensiona todas las manzanas según esa parcela más grande y ramifica las calles solo en sus extremos, como antes.

`villageLayout` nombra un [mapa de trazado de ciudad](07-generating-the-world.md#mapas-de-trazado-de-ciudades) que dispone la aldea a partir de un plano de calles dibujado en lugar de hacerla crecer; vacía, crece como de costumbre. Una lista ponderada como `mypack:downtown=3,mypack:harbor` elige un mapa por aldea, con una entrada sin peso que pesa 1; se sortea a partir de la posición de la aldea y la semilla del mundo, de modo que el mismo mundo siempre da el mismo mapa en el mismo lugar.

#### Caminos de aldea

*aldeas*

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

Todo lo que sigue solo hace algo mientras `terrainAdaptation` sea `true`. Todos ellos están vacíos o a cero por defecto, lo que deja los caminos de vanilla exactamente como estaban.

**Mezclar bloques.** Algunos ajustes de bloque admiten una mezcla en lugar de un solo bloque: bloques separados por comas, cada uno seguido de un espacio y un peso, como en `"minecraft:stonebrick 3, minecraft:cobblestone 1"`. Un bloque sin peso cuenta una vez. Cada bloque colocado tira la mezcla a partir de la semilla del mundo y de su lugar, de modo que el mismo mundo siempre construye el mismo patrón. Los ajustes que admiten una mezcla son `villagePathVergeBlock`, `villagePathVergeWaterBlock`, `villagePathTunnelBlock`, `villagePathBridgeFrameBlock`, `villagePathBridgeFrameTopBlock`, `villageRailTunnelBlock`, `villageRailDeckBlock`, `villageRailSupportBlock`, `villageRailBarrierBlock`, `villageRailBridgeFrameBlock`, `villageRailBridgeFrameTopBlock`, `villageSubwayTunnelBlock`, `villageSubwayPlatformBlock`, `villageSubwayRailingBlock`, `villageSubwayBenchEndBlock` y `villageSewerMossBlock`. Todos los demás ajustes de bloque usan en todo momento el primer bloque de una mezcla.

| Ajuste                       | Tipo                      | Por defecto         | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| ---------------------------- | ------------------------- | ------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathBlock`           | bloque                    | vacío               | La superficie del camino. Vacío mantiene el bloque que usaría el bioma: arenisca sobre arena, arcilla endurecida sobre mesa, senda de hierba sobre tierra                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathVergeBlock`      | bloque                    | vacío               | El bloque con el que se rellena el suelo junto a un camino y bajo una parcela donde la aldea tiene que crear terreno. Vacío sigue el terreno, colocando el relleno propio del bioma con hierba encima donde sería tierra                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `villagePathVergeWaterBlock` | bloque                    | `minecraft:planks`  | En qué se convierte ese relleno donde queda sobre agua, para que un arcén llevado sobre un lago no sea una columna de tierra. También reviste un umbral de piedra que quede sobre el agua                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `villagePathCenterBlock`     | bloque                    | vacío               | Una línea central por el medio del camino. Vacío no dibuja ninguna                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `villagePathCenterDash`      | número                    | `0`                 | Hace discontinua esa línea: N bloques de línea y luego uno de camino. Anclada a las coordenadas del mundo, de modo que los trazos de una pieza de camino continúan en la siguiente. `0` la mantiene continua                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `villagePathLineBlock`       | bloque                    | vacío               | Líneas de borde entre el camino y la acera. Vacío no dibuja ninguna                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathSidewalkBlock`   | bloque                    | vacío               | Aceras, a nivel con el camino fuera de las líneas de borde. Vacío no coloca ninguna                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathSidewalkWidth`   | número                    | `2`                 | Cuánto de ancha es cada acera, una vez establecido `villagePathSidewalkBlock`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `villagePathExtraWidth`      | número                    | `0`                 | Bloques extra de camino a cada lado más allá de los 3 de vanilla. Ensancha las propias piezas de camino, de modo que las casas quedan más retiradas de una calle ancha                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `villagePathMinimumWidth`    | número                    | `0`                 | El camino más estrecho que merece la pena trazar. Un tramo que no cabe con todo su acabado se reduce a un callejón desnudo de 3 de ancho; por debajo de esta anchura no se traza en absoluto y la aldea se dispone a su alrededor. `0` nunca lo rechaza                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `villagePathAlleyBlock`      | bloque                    | vacío               | La superficie de un callejón, un camino demasiado estrecho para llevar líneas y aceras. Un callejón discurre entre las aceras de las calles con las que se cruza y no lleva ninguna propia, y no se pinta ningún paso donde se encuentra con una calle. Vacío traza los callejones con el bloque del camino                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathAlleyChance`     | número                    | `0`                 | La probabilidad en porcentaje de que un camino se trace como callejón en lugar de ensancharse a calle completa. `0` traza un callejón solo donde no cabe una calle completa, lo que en la práctica es solo el primer distrito, el abarrotado. Subirla cambia qué caminos se trazan y por tanto remodela todo el grafo de calles; medido en 50, costó siete cruces divididos más, así que súbela y comprueba el resultado                                                                                                                                                                                                                                                                                              |
| `villagePathFlatRun`         | número                    | `6`                 | Cuántos bloques mantiene un camino una misma altura antes de escalonarse. Anclado a las coordenadas del mundo para que las piezas vecinas coincidan. `0` escalona cada bloque, como hacen las pendientes de vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `villagePathIntersects`      | lista                     | ninguno             | Diseños pintados en los cruces, nombrados por clave de registro desde `<namespace>/pathintersects/` de un pack. Una entrada pinta todos los cruces por igual; si hay varias, se elige una por cruce según su peso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathDeadEnds`        | lista                     | ninguno             | Cómo se cierra un camino que acaba en un fondo de saco, cuando no le creció una calle sin salida, descritos más abajo. Una entrada cierra todos los extremos por igual; si hay varias, se tira una por extremo a partir de la semilla del mundo. Vacía deja los extremos abiertos                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `villagePathLampBlock`       | bloque o bloque con datos | `minecraft:fence`   | El bloque con el que se construye un poste de farola junto a un camino, apilado sobre el bordillo. Vacío no levanta postes de farola                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `villagePathLampHeight`      | número                    | `3`                 | Cuántos bloques de alto se alza el poste antes de su cabeza                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `villagePathLampTopBlock`    | bloque o bloque con datos | `minecraft:wool:15` | La cabeza sobre el poste. Vacío la deja desnuda                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `villagePathLampSideBlock`   | bloque o bloque con datos | `minecraft:torch`   | La luz colgada a cada lado de la cabeza, mirando hacia fuera. Vacío no cuelga ninguna                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `villagePathLampStructure`   | texto                     | vacío               | Un archivo de estructura colocado como farola completa en lugar de apilar los tres bloques de farola, nombrado `mypack:street_lamp` y leído de la carpeta `structures` de ese pack. Se centra en el lugar de la farola con su capa más baja sobre el bordillo, y los bloques que coloca quedan fijados para que nada más los sobrescriba. Vacío apila los bloques                                                                                                                                                                                                                                                                                                                                                     |
| `villageWellStructure`       | lista                     | ninguno             | Archivos de estructura colocados como pieza central de la plaza en lugar del pozo, como entradas ponderadas `name=weight` como `mypack:plaza_spire=3`, leídos de la carpeta `structures` de ese pack y tirados una vez por pozo a partir de su posición, de modo que el mismo pozo siempre obtiene la misma. Una entrada `empty=weight` conserva el pozo para esa proporción. La elegida se centra en la huella de seis por seis del pozo con su capa más baja sobre el suelo de la plaza, ese suelo se pavimenta bajo ella, y los bloques que coloca quedan fijados para que el acabado de la plaza no los toque. Una estructura más ancha se extiende por el anillo de la plaza. Sin entradas, se construye el pozo |

Un camino se remata de dentro hacia fuera: línea central, luego camino, luego líneas de borde, luego aceras. Las anchuras que no caben se reducen en lugar de desbordarse, así que un tramo estrecho pierde su acera sin avisar antes de perder su camino.

`villagePathBlock` y sus hermanos ganan a `villageBlocks`. Un bloque de camino nombrado se usa tal cual, mientras que el mapa solo toca lo que el camino habría elegido por sí mismo. Déjalos vacíos y decide el mapa, que es como un pack conserva la superficie fiel al bioma y aun así la recolorea.

**Los bloques de farola llevan datos.** Los tres bloques de farola admiten un nombre simple, un nombre con metadatos o un nombre con datos de entidad de bloque entre llaves, `minecraft:skull:1{SkullType:3}`. Las llaves se leen como NBT y se aplican a la entidad de bloque después de colocar el bloque, que es como una farola de otro mod conserva los ajustes que necesita. Un NBT incorrecto se notifica y se ignora en lugar de impedir que se construya la farola.

**Extremos sin salida.** Un camino que acaba sin que le crezca una calle sin salida se cierra con `villagePathDeadEnds`, un estilo tirado por extremo a partir de la semilla del mundo. Un estilo cuyo bloque no está definido queda fuera de la tirada, así que `barrier` no cierra nada hasta que `villagePathBridgeBarrierBlock` nombra un bloque, y el extremo de un callejón nunca toma `sidewalk`.

| Valor      | Qué hace                                                                                                    |
| ---------- | ----------------------------------------------------------------------------------------------------------- |
| `sidewalk` | Pavimenta la fila del extremo con el bloque de acera                                                        |
| `barrier`  | Levanta el bloque de barrera a lo largo de la fila del extremo, de `villagePathBridgeBarrierHeight` de alto |

**Diseños de cruce.** `villagePathIntersects` nombra archivos que incluye un pack, cada uno un pequeño dibujo de lo que hay que pintar donde se encuentran dos caminos, trazado como filas de caracteres sueltos, un carácter por bloque.

`<namespace>/pathintersects/*.json`

La ruta del archivo es la clave de registro del diseño, que `villagePathIntersects` nombra a continuación.

```json
{
  "name": "Crosswalk",
  "weight": 3,
  "legend": { "w": "minecraft:quartz_block", "y": "minecraft:wool@4" },
  "mouth": ["wwww", "....", "wwww"],
  "corner": ["yy.", "y..", "..."]
}
```

| Clave    | Valor                             | Por defecto           | Qué hace                                                                                                                                                                                                                                                                       |
| -------- | --------------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`   | cadena                            | el nombre del archivo | El nombre usado en el registro                                                                                                                                                                                                                                                 |
| `weight` | entero, 1 o más                   | `1`                   | Proporción de cruces que gana este diseño cuando hay varios listados                                                                                                                                                                                                           |
| `legend` | objeto de un carácter a un bloque | ninguno               | Los caracteres que pueden usar las filas además de los roles de abajo. Un carácter que ya es un rol se rechaza con una línea de registro                                                                                                                                       |
| `mouth`  | lista de cadenas                  | ninguno               | Filas pintadas en cada acceso, fuera del camino que se cruza. La primera fila es la más cercana al cruce y las demás avanzan hacia fuera. Los caracteres recorren el camino a lo ancho y se repiten donde una fila es más corta que la anchura del camino                      |
| `corner` | lista de cadenas                  | ninguno               | Filas pintadas dentro del propio cruce. La primera fila es la más cercana al borde del camino que se cruza, y dentro de una fila el primer carácter es el más cercano al borde del propio camino, avanzando hacia dentro. Una celda que el dibujo no alcanza se deja como está |

Cinco caracteres son roles y no bloques, así que siguen lo que ya lleve puesto el camino: `r` es la superficie del camino, `l` la línea de borde, `s` la acera, `.` deja el bloque exactamente como estaba, y `c` está reservado y pinta la superficie del camino. Un rol cuyo bloque el pack nunca definió recurre a la superficie del camino, y cualquier otro carácter se busca en `legend`, recurriendo también a la superficie del camino.

Qué diseño obtiene un cruce se calcula a partir de la semilla del mundo y de la posición del propio cruce, de modo que el mismo mundo siempre pinta los mismos cruces. Un diseño se pinta solo donde se encuentran tres o más calles, en un cruce o en la plaza de un pozo; dos calles que se encuentran se representan como un simple codo.

#### Puentes y embarcaderos de aldea

*aldeas*

| Ajuste                           | Tipo   | Por defecto                                | Qué hace                                                                                                                                                                                                                                                                                                                                          |
| -------------------------------- | ------ | ------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathSupportBlock`        | bloque | vacío                                      | La propia superficie donde el suelo es roca desnuda, y los pilares y patas bajo un camino sobre agua. Vacío mantiene la grava de vanilla, arenisca en las aldeas del desierto                                                                                                                                                                     |
| `villagePathBridgeBlock`         | bloque | vacío                                      | Con qué cruza un camino el agua. Vacío mantiene los tablones de vanilla                                                                                                                                                                                                                                                                           |
| `villagePathBridgeBarrierBlock`  | bloque | vacío                                      | Barreras apiladas a lo largo de ambos bordes de la plataforma de un puente. Vacío no construye ninguna                                                                                                                                                                                                                                            |
| `villagePathBridgeBarrierHeight` | número | `1`                                        | Cuántos bloques de alto se alzan esas barreras                                                                                                                                                                                                                                                                                                    |
| `villagePathBridgeSidewalkBlock` | bloque | vacío                                      | Reviste la acera donde un camino cruza el agua. Vacío lleva el bloque de acera normal al otro lado                                                                                                                                                                                                                                                |
| `villagePathBridgeDrop`          | número | `0`                                        | A cuánta distancia del suelo debe quedar la rasante de un camino para que el desnivel bajo él se tienda con un puente en lugar de rellenarse con bloques macizos. `0` mantiene los caminos sobre el suelo: tienden puentes sobre el agua y nada más. `3` es la regla que sigue un viaducto ferroviario. Esto mueve la rasante, no solo el acabado |
| `villagePathBridgeFrameBlock`    | bloque | vacío                                      | Un pórtico sobre un puente largo: un poste a cada lado de la plataforma y una viga por encima. Cada pórtico lleva un pilar hasta el suelo bajo la plataforma, y no se levanta ningún poste de farola en la fila donde se alza. Vacío no construye ninguno                                                                                         |
| `villagePathBridgeFrameTopBlock` | bloque | vacío                                      | La viga que cruza la parte superior de ese pórtico. Vacío usa `villagePathBridgeFrameBlock`                                                                                                                                                                                                                                                       |
| `villagePathBridgeFrameHeight`   | número | `4`                                        | Cuántos bloques de altura libre deja el pórtico sobre la plataforma, quedando la viga un bloque por encima                                                                                                                                                                                                                                        |
| `villagePathBridgeFrameRun`      | número | `24`                                       | A cuántas filas de distancia se alzan los pórticos cuando un puente es lo bastante largo para varios                                                                                                                                                                                                                                              |
| `villagePathBridgeFrameLeast`    | número | `24`                                       | El tramo tendido más corto que obtiene un pórtico. Un puente más corto se deja liso                                                                                                                                                                                                                                                               |
| `villagePathPiers`               | lista  | ninguno                                    | Estilos de embarcadero para un camino que termina sin salida sobre el agua, descritos más abajo. La cola tendida pasa a ser un embarcadero; con varias entradas se tira un estilo por embarcadero. Vacía deja ese puente como un puente normal                                                                                                    |
| `villagePathPierCargo`           | lista  | ninguno                                    | Carga colocada a lo largo del interior de las barandillas de un embarcadero, como entradas ponderadas descritas más abajo. Cada dos filas de cada embarcadero tira la lista a cada lado, así que los pesos deciden cuán abarrotado se ve un embarcadero. Vacía deja los embarcaderos desnudos                                                     |
| `villagePathPierLoot`            | texto  | `resourcedatapackloader:chests/pier_cargo` | La tabla de botín con la que se rellena la carga que tiene inventario, tirada la primera vez que se abre. Vacía deja vacía esa carga                                                                                                                                                                                                              |

**Una plataforma a nivel.** Todo puente se tiende a una sola altura de extremo a extremo, estén como estén sus dos orillas; el camino a ambos lados se inclina para encontrarse con ella.

**Un desnivel seco.** Un camino rellena un hueco con bloques macizos y tiende puentes solo sobre el agua, a menos que `villagePathBridgeDrop` indique una altura: una fila cuya rasante queda a más de esa cantidad de bloques del suelo se cubre entonces con una plataforma sobre patas, a la manera en que un viaducto ferroviario cruza un barranco. Cambia la rasante y no solo el acabado, así que una aldea trazada con él no coincide con una trazada sin él.

**Pórticos elevados.** Un tramo tendido de `villagePathBridgeFrameLeast` filas o más lleva pórticos sobre la plataforma una vez que `villagePathBridgeFrameBlock` nombra un bloque: un poste a cada lado y una viga por encima, con `villagePathBridgeFrameHeight` bloques de altura libre bajo ella. Varios se alzan en un puente largo, a `villagePathBridgeFrameRun` filas de distancia y repartidos simétricamente respecto al centro del tramo, de modo que el mismo puente siempre lleva los mismos pórticos. Una fila donde otro camino cruza el puente se deja abierta, y un embarcadero no lleva ningún pórtico: un muelle no es un puente.

**Embarcaderos.** Un camino que se adentra en el agua y acaba en nada se convierte en un embarcadero en lugar de un puente a ninguna parte, una vez que `villagePathPiers` nombra al menos un estilo. Con varias entradas se tira un estilo por embarcadero, a partir de la semilla del mundo y del extremo del embarcadero, de modo que el mismo mundo siempre construye el mismo embarcadero. Todo embarcadero se apoya en pilotes del bloque de soporte, hincados hasta el lecho en ambos bordes de la plataforma cada cuarta fila, sea cual sea su estilo. La plataforma es el bloque de puente, las barandillas y los postes son el bloque de barrera, y los pilotes son el bloque de soporte.

| Valor       | Qué hace                                                                                                                   |
| ----------- | -------------------------------------------------------------------------------------------------------------------------- |
| `railed`    | Mantiene la plataforma completa, lisa y sin líneas ni franja de acera, y cierra el extremo lejano con el bloque de barrera |
| `pilings`   | Abre las barreras laterales en postes cada cuarta fila, sobre esos mismos soportes                                         |
| `boardwalk` | Estrecha la plataforma al ancho del núcleo del camino                                                                      |

**Carga del embarcadero.** `villagePathPierCargo` coloca carga en un embarcadero. Cada dos filas tira la lista una vez a cada lado, una columna hacia dentro desde las barandillas, lo que deja libre el centro de la plataforma para caminar, nunca satura la fila del extremo con barandilla y evita que dos cargas queden jamás una junto a otra, ya que dos cofres puestos en contacto se unirían en un cofre doble. Una pila se coloca solo donde cabe cada bloque de ella, y nombrar el mismo bloque dos veces a distintas alturas es cómo un embarcadero obtiene montones de tamaños mezclados.

| Valor                       | Qué hace                                                               |
| --------------------------- | ---------------------------------------------------------------------- |
| `<block>=<weight>`          | Un bloque y su proporción de los lugares, colocado a un bloque de alto |
| `<block>=<weight>,<height>` | Lo mismo, apilado esa cantidad de bloques de alto, de 1 a 8            |
| `empty=<weight>`            | La proporción de plataforma que se deja libre                          |

Un bloque que lleva un inventario de botín, un cofre entre ellos, se rellena desde `villagePathPierLoot`, tirado la primera vez que un jugador lo abre como se hace con un cofre de vanilla. La tabla integrada es salvamento marino fácil de reunir. Un pack la sustituye incluyendo su propio `loot_tables/chests/pier_cargo.json` bajo el espacio de nombres `resourcedatapackloader`, o nombrando una tabla propia.

#### Túneles de aldea

*aldeas*

| Ajuste                        | Tipo   | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                 |
| ----------------------------- | ------ | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villagePathTunnelBlock`      | bloque | vacío       | Reviste un camino donde atraviesa una colina en lugar de abrirla a cielo abierto: los muros a ambos lados de la perforación y el techo sobre ella. Vacío no perfora túneles, y un camino corta la colina como antes                                                                                                                                                                      |
| `villagePathTunnelDepth`      | número | `10`        | Cuánto terreno tiene que haber sobre la superficie del camino para que un tramo se perfore en lugar de cortarse. Una elevación enterrada a esa profundidad durante doce filas o más se mantiene a nivel y se perfora, y sus accesos menos profundos se cortan a cielo abierto; un bulto más corto se corta como antes. Solo cuenta una vez que `villagePathTunnelBlock` nombra un bloque |
| `villagePathTunnelLightBlock` | bloque | vacío       | Una luz incrustada en el techo del túnel a lo largo de su línea central. Vacío no ilumina nada                                                                                                                                                                                                                                                                                           |
| `villagePathTunnelLightRun`   | número | `8`         | A cuántos bloques de distancia se colocan esas luces. Ancladas a las coordenadas del mundo, de modo que las luces de una pieza de camino continúan en la siguiente; un túnel demasiado corto para alcanzar uno de esos lugares se ilumina una vez, en su centro                                                                                                                          |

**Túneles.** Sin un bloque de túnel, un camino que se topa con una colina la sube, un bloque por fila como máximo, y no corta más de dos bloques de profundidad en una elevación corta. Una vez que `villagePathTunnelBlock` nombra un bloque, una elevación que queda `villagePathTunnelDepth` o más sobre el camino durante al menos doce filas se perfora: el camino mantiene el nivel del lado más alto a lo largo de toda la elevación, cada fila con tanto terreno encima recibe una perforación de cuatro bloques de alto con el bloque de revestimiento para muros y techo, y las filas menos profundas antes de los portales se cortan a cielo abierto como acceso. Un camino que se topa con la pared de una montaña y no con una colina que pueda ver por encima tampoco se sube: mantiene el nivel al que llega y busca el otro lado, hasta 98 filas más allá de donde habría terminado la pieza. Si lo encuentra dentro de ese alcance, con el terreno intermedio libre de otras piezas, la pieza se alarga para salir por el portal lejano, de modo que un túnel siempre atraviesa. Si no lo encuentra, el camino se detiene al pie de la montaña y nunca entra en ella. Toda la calle atraviesa, carriles, líneas y aceras por igual, iluminada desde el techo por `villagePathTunnelLightBlock` cada `villagePathTunnelLightRun` bloques, mientras que los postes de farola y la decoración del arcén se detienen en los portales. Un cruce nunca se perfora, así que una calle que cruza siempre se encuentra con el camino a cielo abierto. No se asienta ninguna parcela a lo largo de un tramo que el camino va a perforar ni se ramifica ninguna calle desde él, de modo que una casa nunca da a un túnel y ningún cruce se corta en uno; un distrito que no encuentra espacio para sus parcelas en otro sitio traza allí menos calles.

#### Alcantarillas de aldea

*aldeas*

| Ajuste                     | Tipo             | Por defecto       | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                     |
| -------------------------- | ---------------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSewerBlock`        | nombre de bloque | ninguno           | El bloque con el que se reviste una alcantarilla bajo las calles y callejones de una aldea: su suelo, sus dos muros y su techo. Vacío no excava alcantarillas                                                                                                                                                                                                                                                                |
| `villageSewerDepth`        | número           | `8`               | A qué profundidad bajo la propia superficie de una calle queda el suelo de la alcantarilla. La alcantarilla sigue la calle bajo la que discurre, así que una calle que sube lleva una alcantarilla que sube                                                                                                                                                                                                                  |
| `villageSewerHeight`       | número           | `3`               | Cuántos bloques de altura libre hay sobre el pasillo                                                                                                                                                                                                                                                                                                                                                                         |
| `villageSewerWidth`        | número           | `5`               | Cuánto de ancha es la alcantarilla, contada a lo ancho incluidos sus dos muros. Un número par se redondea hacia arriba para que el canal conserve el centro                                                                                                                                                                                                                                                                  |
| `villageSewerWaterBlock`   | nombre de bloque | `minecraft:water` | Lo que llena el canal del centro. Vacío deja el canal seco                                                                                                                                                                                                                                                                                                                                                                   |
| `villageSewerWalkBlock`    | nombre de bloque | ninguno           | Con qué se reviste la superficie de los pasillos a ambos lados del canal. Vacío camina sobre el bloque de revestimiento                                                                                                                                                                                                                                                                                                      |
| `villageSewerLightBlock`   | nombre de bloque | ninguno           | El bloque incrustado en el techo sobre el canal como luz. Vacío no ilumina nada                                                                                                                                                                                                                                                                                                                                              |
| `villageSewerLightRun`     | número           | `8`               | A cuántos bloques de distancia se colocan esas luces. Ancladas a las coordenadas del mundo, de modo que las luces de una pieza de camino continúan en la siguiente                                                                                                                                                                                                                                                           |
| `villageSewerLadderBlock`  | nombre de bloque | ninguno           | El bloque por el que se sube por el pozo de una boca de alcantarilla, colocado por el pozo desde la calle hasta el pasillo de la alcantarilla. Vacío deja el pozo abierto                                                                                                                                                                                                                                                    |
| `villageSewerCoverBlock`   | nombre de bloque | ninguno           | El bloque que cubre una boca de alcantarilla, colocado a ras en una calle este-oeste dondequiera que una calle o callejón se encuentra con ella, y en la plaza donde esa calle cruza el anillo de la alcantarilla. Una trampilla de madera es la elección habitual: una de hierro admite una señal de redstone y ningún jugador puede abrirla a mano, lo que les cierra la alcantarilla. Vacío deja abierta la boca del pozo |
| `villageSewerMossBlock`    | nombre de bloque | ninguno           | Un segundo bloque mezclado aquí y allá en el revestimiento, por ejemplo piedra musgosa entre piedra lisa. Vacío reviste la alcantarilla con un solo bloque en todo su recorrido                                                                                                                                                                                                                                              |
| `villageSewerMossChance`   | de 0 a 100       | `25`              | Qué porcentaje de los bloques de revestimiento salen como ese segundo bloque. Tirado por posición de bloque a partir de la semilla del mundo, de modo que la misma alcantarilla siempre sale igual                                                                                                                                                                                                                           |
| `villageSewerVineBlock`    | nombre de bloque | ninguno           | Un bloque colgado aquí y allá en el interior de los muros de la alcantarilla, por ejemplo enredaderas. Se adhiere a la pared contra la que se encuentra. Vacío no cuelga nada                                                                                                                                                                                                                                                |
| `villageSewerVineChance`   | de 0 a 100       | `20`              | Qué porcentaje de las celdas junto a un muro lo llevan. Tirado por posición de bloque a partir de la semilla del mundo, de modo que la misma alcantarilla siempre cuelga lo mismo                                                                                                                                                                                                                                            |
| `villageSewerWellEntrance` | booleano         | `true`            | `true`: un bucle de alcantarilla bajo el anillo de la plaza alrededor del pozo, con la alcantarilla de cada calle pasando por él, y una boca de registro en la plaza que baja al bucle a cada lado donde lo cruza una calle este-oeste, de modo que las alcantarillas son un sistema conectado con una entrada en el centro del pueblo. `false`: la alcantarilla de cada calle termina en el pozo y la plaza no tiene bajada |

**Alcantarillas.** Nombrar `villageSewerBlock` excava una alcantarilla bajo cada calle y callejón, a `villageSewerDepth` bloques bajo la propia superficie de esa calle. No es una red independiente: sigue los caminos, así que adondequiera que van las calles va la alcantarilla, gira donde ellas giran, sube donde ellas suben, y dos alcantarillas se encuentran bajo un cruce porque las calles que tienen encima se encuentran; donde una calle o callejón acaba contra otro camino, su alcantarilla sigue bajo ese camino para unirse a la del otro. Una calle sin salida con ensanche final y una fila llevada sobre un puente no llevan ninguna. La sección es un suelo revestido, un canal por el medio lleno de `villageSewerWaterBlock`, un pasillo a cada lado revestido con `villageSewerWalkBlock`, `villageSewerHeight` bloques de altura libre y un techo revestido, de `villageSewerWidth` de ancho incluidos sus dos muros. `villageSewerLightBlock` incrusta una luz en el techo sobre el canal cada `villageSewerLightRun` bloques. Una alcantarilla nunca sube lo bastante como para perturbar la calle que tiene encima, y un tramo sin espacio entre el camino y el fondo del mundo se omite en lugar de comprimirse.

#### Ferrocarriles de aldea

*aldeas*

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

Una línea ferroviaria es un tramo recto de vía que cruza toda la aldea sobre un eje y sigue más allá de su última pieza en ambos extremos. Se traza antes que la primera calle, así que el pueblo crece a su alrededor: ninguna casa se levanta sobre la línea, una calle solo puede cruzarla en recto y nada se ramifica desde ella. Como los caminos, necesita `terrainAdaptation`. `villageRailLines` es `0` por defecto, lo que no traza ninguna y deja una aldea exactamente como estaba.

| Ajuste                           | Tipo                | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                  |
| -------------------------------- | ------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLines`               | número              | `0`         | Cuántas líneas atraviesan cada aldea. `0` no traza ninguna                                                                                                                                                                                                                                                                                                                                                                |
| `villageRailSpacing`             | número              | `48`        | Los menos bloques de terreno libre entre el balasto de una línea y el de la siguiente de la misma aldea. `1` las traza a un bloque de distancia, que es como un pack construye un haz de vías paralelas                                                                                                                                                                                                                   |
| `villageRailDirection`           | texto               | `any`       | Hacia dónde corren las líneas: `ew` de este a oeste, `ns` de norte a sur, `any` lo tira por aldea. `e`, `w`, `n` y `s` se leen del mismo modo                                                                                                                                                                                                                                                                             |
| `villageRailWidth`               | número              | `3`         | Lo mínimo que mide el lecho ferroviario. `3` lleva una vía por el centro y `5` lleva dos; un lecho al que se piden más vías de las que caben se ensancha para alojarlas                                                                                                                                                                                                                                                   |
| `villageRailTracks`              | número              | `0`         | Cuántas vías lleva un mismo lecho, una junto a otra y separadas por `villageRailTrackGap`. **El lecho se ensancha para alojarlas todas**, así que tres vías comparten un mismo lecho en lugar de convertirse en tres líneas. `0` traza una vía en un lecho de menos de cinco de ancho y dos en uno más ancho                                                                                                              |
| `villageRailTrackGap`            | número              | `2`         | A cuántos bloques de distancia se sitúan las vías de un lecho, de centro a centro. `2`, el mínimo permitido, deja un bloque de lecho entre ellas, que es lo que evita que se curven una hacia otra como hacen los raíles que se tocan                                                                                                                                                                                     |
| `villageRailBlock`               | bloque              | vacío       | La vía. Vacío coloca raíles de vanilla, por los que ruedan las vagonetas; cualquier otro bloque se coloca tal cual                                                                                                                                                                                                                                                                                                        |
| `villageRailTrackSeat`           | `auto`, `on` o `in` | `auto`      | Dónde se asienta la vía. `auto` asienta un bloque de raíl sobre el lecho y incrusta a ras de la superficie del lecho cualquier otro bloque; `on` siempre lo coloca sobre el lecho; `in` siempre lo incrusta en el lecho. Una vía incrustada en el lecho es como un pack logra un aspecto de raíl con bloques de hierro o losas en lugar de raíles de vagoneta, y un paso a nivel discurre entonces a ras por el pavimento |
| `villageRailBedBlock`            | bloque              | vacío       | El lecho bajo la vía. Vacío coloca grava                                                                                                                                                                                                                                                                                                                                                                                  |
| `villageRailTieBlock`            | bloque              | vacío       | La traviesa colocada a través del lecho cada `villageRailTieRun` filas. Vacío coloca tablones                                                                                                                                                                                                                                                                                                                             |
| `villageRailTieRun`              | número              | `2`         | A cuántas filas de distancia se sitúan las traviesas                                                                                                                                                                                                                                                                                                                                                                      |
| `villageRailShoulderBlock`       | bloque              | vacío       | Reviste las columnas más externas del lecho, un camino de mantenimiento junto a la vía y la respuesta del ferrocarril a la acera de un camino. Vacío no coloca ninguno                                                                                                                                                                                                                                                    |
| `villageRailShoulderWidth`       | número              | `1`         | Cuántas columnas de ancho tiene ese arcén a cada lado, añadidas fuera de `villageRailWidth`                                                                                                                                                                                                                                                                                                                               |
| `villageRailPowerBlock`          | bloque              | vacío       | La vía propulsada incrustada en la línea cada `villageRailPowerRun` filas. Vacío usa un raíl propulsor de vanilla; un bloque que no sea un raíl simplemente se coloca ahí                                                                                                                                                                                                                                                 |
| `villageRailPowerBase`           | bloque              | vacío       | Lo que se coloca bajo una vía propulsada para alimentarla. Vacío usa un bloque de redstone                                                                                                                                                                                                                                                                                                                                |
| `villageRailPowerRun`            | número              | `0`         | Cada tantas filas se incrusta un raíl propulsor sobre un bloque de redstone en una vía de raíl de vanilla, para que la vagoneta siga rodando. `0` no propulsa ninguna, y cualquier vía que no sean raíles de vanilla lo ignora                                                                                                                                                                                            |
| `villageRailSupportBlock`        | bloque              | vacío       | Los postes bajo un viaducto. Vacío usa troncos                                                                                                                                                                                                                                                                                                                                                                            |
| `villageRailDeckBlock`           | bloque              | vacío       | La plataforma sobre la que un viaducto lleva el lecho. Vacío usa tablones                                                                                                                                                                                                                                                                                                                                                 |
| `villageRailBarrierBlock`        | bloque              | vacío       | Barreras a lo largo de ambos bordes de la plataforma de un viaducto. Vacío no coloca ninguna                                                                                                                                                                                                                                                                                                                              |
| `villageRailBridgeFrameBlock`    | bloque              | vacío       | Un pórtico sobre un viaducto largo: un poste a cada lado de la plataforma y una viga por encima. Toda fila que lleva uno lleva también sus postes de soporte hasta el lecho. Vacío no construye ninguno                                                                                                                                                                                                                   |
| `villageRailBridgeFrameTopBlock` | bloque              | vacío       | La viga que cruza la parte superior de ese pórtico. Vacío usa `villageRailBridgeFrameBlock`                                                                                                                                                                                                                                                                                                                               |
| `villageRailBridgeFrameHeight`   | número              | `4`         | Cuántos bloques de altura libre deja el pórtico sobre la plataforma, quedando la viga un bloque por encima                                                                                                                                                                                                                                                                                                                |
| `villageRailBridgeFrameRun`      | número              | `24`        | A cuántas filas de distancia se alzan los pórticos cuando un viaducto es lo bastante largo para varios                                                                                                                                                                                                                                                                                                                    |
| `villageRailBridgeFrameLeast`    | número              | `24`        | El viaducto más corto que obtiene un pórtico. Un viaducto más corto se deja liso                                                                                                                                                                                                                                                                                                                                          |
| `villageRailTunnelBlock`         | bloque              | vacío       | Reviste los muros y el techo donde la línea atraviesa una colina. Vacío no perfora túneles y corta toda colina a cielo abierto                                                                                                                                                                                                                                                                                            |
| `villageRailTunnelDepth`         | número              | `6`         | Cuánto terreno debe haber sobre el lecho para que un tramo se perfore en lugar de cortarse. Necesita `villageRailTunnelBlock`                                                                                                                                                                                                                                                                                             |
| `villageRailTunnelLightBlock`    | bloque              | vacío       | Una luz incrustada en el techo de un túnel ferroviario a lo largo de su línea central. Vacío no ilumina nada                                                                                                                                                                                                                                                                                                              |
| `villageRailTunnelLightRun`      | número              | `8`         | A cuántos bloques de distancia se sitúan esas luces del túnel, ancladas a las coordenadas del mundo para que las piezas coincidan                                                                                                                                                                                                                                                                                         |
| `villageRailClimb`               | número              | `8`         | Cuántas filas corre la línea a nivel por cada bloque que sube o baja. `1` la inclina tanto como un camino                                                                                                                                                                                                                                                                                                                 |
| `villageRailTail`                | número              | `48`        | Cuánto sigue la línea más allá de la última pieza de la aldea en ambos extremos                                                                                                                                                                                                                                                                                                                                           |

**Por dónde va una línea.** Las líneas corren en paralelo, sobre el eje que nombra `villageRailDirection`, y se reparten a partir de la plaza del pozo por turnos, primero a un lado y luego al otro, cada una manteniendo al menos `villageRailSpacing` bloques de terreno entre su lecho y el de la siguiente. Una línea nunca atraviesa la plaza ni una parcela: se traza antes que la primera calle, así que todas las calles y casas de la aldea se colocan a su alrededor, y se recorta a la aldea ya crecida más `villageRailTail` en ambos extremos una vez trazada la aldea.

**Rasante.** Un ferrocarril no sube como un camino. Su lecho sigue el terreno suavizado a lo largo de un tramo largo y cambia de nivel un bloque como máximo cada `villageRailClimb` filas. Donde el terreno cae más de tres bloques, la línea corre sobre un viaducto, `villageRailDeckBlock` sobre postes `villageRailSupportBlock` cada cuatro filas, tanto sobre el agua como sobre un barranco. Donde el terreno sube, la línea se corta a cielo abierto, o se perfora con `villageRailTunnelBlock` una vez que el terreno sobre el lecho alcanza `villageRailTunnelDepth` de profundidad durante doce filas o más. Se mantienen libres cuatro bloques sobre el lecho a lo largo de toda la línea. Un viaducto queda a una sola altura de extremo a extremo, y el lecho a ambos lados se inclina para encontrarse con esa altura; donde mantener un viaducto a nivel y el ritmo de ascenso discrepan, gana el nivel y la rampa contigua puede escalonarse antes de lo que dice `villageRailClimb`. Un viaducto de `villageRailBridgeFrameLeast` filas o más lleva pórticos elevados una vez que `villageRailBridgeFrameBlock` nombra un bloque, a `villageRailBridgeFrameRun` filas de distancia y repartidos simétricamente respecto al centro del viaducto, y toda fila que lleva uno lleva con él sus postes de soporte hasta el lecho. Una fila donde un camino cruza la línea se deja abierta.

**Cruces.** Una calle cruza una línea en recto y sigue libre más allá de ambos bordes del lecho siete bloques o más. Una calle que acabaría en la línea o dentro de esos siete bloques se prolonga al otro lado cuando su rasante lo permite, y si no se detiene siete bloques antes del lecho; una calle que empezaría en la línea o correría a lo largo de ella se rechaza. En un cruce la calle se adapta a la línea, nunca al revés, y se inclina hasta ese nivel con su propia pendiente transitable a ambos lados. El pavimento conserva la superficie y la vía lo cruza un bloque más arriba, de modo que una vagoneta cruza el camino y un aldeano cruza la vía. Una línea perforada a través de una colina no se cruza en absoluto: la calle pasa por encima del túnel.

**Umbrales.** Con `terrainAdaptation` en `true`, ningún edificio de aldea coloca un bloque de escaleras fuera de su propia caja: los escalones de umbral que vanilla pone ante una puerta se omiten, ya que la fachada del camino y el delantal de la parcela llevan el terreno hasta la puerta por sí mismos.

**Vía.** Con `villageRailBlock` vacío, la vía es raíl de vanilla orientado a lo largo de la línea, y `villageRailPowerRun` coloca un raíl propulsor sobre un bloque de redstone cada tantas filas para que una vagoneta recorra toda la línea. Un pack que quiera bloques de hierro, barrotes o cualquier otra cosa los nombra en su lugar, y la línea se acaba con ese bloque tal cual.

#### Metros de aldea

*aldeas*

| Ajuste                          | Tipo   | Por defecto | Qué hace                                                                                                                                                                                                                                              |
| ------------------------------- | ------ | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayLines`            | número | `0`         | Cuántas líneas de ferrocarril subterráneo excava una aldea. 0 no excava ninguna y no tira nada, así que la aldea se traza exactamente como se trazaría sin ellas                                                                                      |
| `villageSubwayDepth`            | número | `24`        | A qué profundidad bajo la superficie queda el lecho. La línea se nivela a partir del terreno que tiene encima, así que sigue el terreno a esa profundidad en lugar de correr a nivel                                                                  |
| `villageSubwaySpacing`          | número | `64`        | A qué distancia se mantienen entre sí las líneas de metro de una aldea                                                                                                                                                                                |
| `villageSubwayDirection`        | cadena | `any`       | Hacia dónde corren las líneas de metro: `ew` de este a oeste, `ns` de norte a sur, o `any` para tirarlo por aldea                                                                                                                                     |
| `villageSubwayWidth`            | número | `3`         | Cuánto de ancho es el lecho, antes de los arcenes                                                                                                                                                                                                     |
| `villageSubwayTracks`           | número | `0`         | Cuántas vías paralelas lleva el lecho. 0 toma tantas como permita la anchura                                                                                                                                                                          |
| `villageSubwayTrackGap`         | número | `2`         | A qué distancia se sitúan las vías paralelas                                                                                                                                                                                                          |
| `villageSubwayBlock`            | bloque | vacío       | El bloque de vía. Vacío coloca raíl de vanilla                                                                                                                                                                                                        |
| `villageSubwayTrackSeat`        | cadena | `auto`      | Si la vía se asienta sobre el lecho, en él, o `auto` para que lo decida el bloque                                                                                                                                                                     |
| `villageSubwayBedBlock`         | bloque | vacío       | El bloque del que está hecho el lecho. Vacío usa grava                                                                                                                                                                                                |
| `villageSubwayTieBlock`         | bloque | vacío       | El bloque colocado a través del lecho como traviesas. Vacío usa tablones                                                                                                                                                                              |
| `villageSubwayTieRun`           | número | `2`         | A cuántos bloques de distancia se sitúan las traviesas                                                                                                                                                                                                |
| `villageSubwayShoulderBlock`    | bloque | vacío       | El bloque a cada lado del lecho. Vacío no deja arcén                                                                                                                                                                                                  |
| `villageSubwayShoulderWidth`    | número | `1`         | Cuánto de ancho es ese arcén                                                                                                                                                                                                                          |
| `villageSubwayPowerBlock`       | bloque | vacío       | El bloque de vía propulsada. Vacío usa raíl propulsor de vanilla                                                                                                                                                                                      |
| `villageSubwayPowerBase`        | bloque | vacío       | El bloque colocado bajo una vía propulsada para accionarla. Vacío usa un bloque de redstone                                                                                                                                                           |
| `villageSubwayPowerRun`         | número | `0`         | A cuántos bloques de distancia se sitúan las vías propulsadas. 0 no coloca ninguna                                                                                                                                                                    |
| `villageSubwayTunnelBlock`      | bloque | vacío       | El bloque con el que se reviste la perforación: los muros a ambos lados y el techo sobre ella. Vacío excava la perforación y sus estaciones sin revestir                                                                                              |
| `villageSubwayTunnelLightBlock` | bloque | vacío       | El bloque incrustado en el techo del túnel como luz. Vacío no ilumina nada                                                                                                                                                                            |
| `villageSubwayTunnelLightRun`   | número | `8`         | A cuántos bloques de distancia se sitúan esas luces, ancladas a las coordenadas del mundo para que las piezas coincidan                                                                                                                               |
| `villageSubwayClimb`            | número | `8`         | Cuántos bloques corre una línea antes de poder subir o bajar un bloque                                                                                                                                                                                |
| `villageSubwayTail`             | número | `48`        | Cuánto sigue una línea más allá de las propias piezas de la aldea antes de detenerse                                                                                                                                                                  |
| `villageSubwaySurfaces`         | número | `25`        | La probabilidad sobre cien de que una línea de metro suba a la superficie por un extremo y siga desde allí como un ferrocarril ordinario, con el túnel detrás y la vía a cielo abierto delante. `0` mantiene todo metro enterrado en toda su longitud |

**Salir a la superficie.** `villageSubwaySurfaces` es la probabilidad sobre cien de que una línea, en lugar de permanecer enterrada de extremo a extremo, suba a la superficie por un extremo y siga desde allí como un ferrocarril ordinario: túnel detrás, vía a cielo abierto delante. La subida obedece a `villageSubwayClimb`, un bloque por esa cantidad de filas, así que una línea de `villageSubwayDepth` de profundidad gasta solo en la rampa tantas filas como esa profundidad multiplicada por el ascenso, y necesita un buen tramo más allá para merecer el nombre; una línea sin espacio para ambos se queda simplemente bajo tierra. En una línea corta que lleva una estación, subir `villageSubwayClimb` es lo que deja espacio para ambos.

#### Estaciones de metro

*aldeas*

| Ajuste                       | Tipo   | Por defecto            | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ---------------------------- | ------ | ---------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageSubwayStationLength` | número | `0`                    | Cuántos bloques de largo tiene la cámara de una estación, centrada en la fila donde la línea pasa más cerca del pozo. 0 no construye ninguna estación                                                                                                                                                                                                                                                                                                                                                                                    |
| `villageSubwayStationRun`    | número | `0`                    | A cuántos bloques de distancia se sitúan más estaciones a lo largo de la línea, además de la del pozo. Cada una se desliza un poco a lo largo para encontrar terreno que la admita y se omite donde ninguno lo hace. 0 construye solo esa                                                                                                                                                                                                                                                                                                |
| `villageSubwayStationRepeat` | número | `12`                   | Cuántas capas de la construcción de una estación se repiten, para que una sola construcción sirva a cualquier profundidad: el pozo crece por copias enteras de esta banda y el corredor absorbe lo que sobra. Debe ser una vuelta entera de las escaleras o los tramos no se unirán. `0` nunca hace crecer la construcción                                                                                                                                                                                                               |
| `villageSubwayStationFoot`   | número | `4`                    | Cuántas capas en la base de la construcción de una estación se colocan una sola vez, antes de la parte que se repite. Aquí viven el suelo y la puerta hacia el andén                                                                                                                                                                                                                                                                                                                                                                     |
| `villageSubwayPlatformWidth` | número | `3`                    | Cuánto se abre la cámara a cada lado del lecho para formar un andén                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villageSubwayPlatformBlock` | bloque | vacío                  | El bloque con el que se pavimenta el andén. Vacío lo pavimenta con el revestimiento del túnel                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `villageSubwayStation`       | texto  | vacío                  | El archivo de estructura con el que se construye cada estación, nombrado `mypack:subway_station` y leído de la carpeta `structures` de ese pack. Sus bloques se colocan tal como se construyeron, con esponja en lugar del revestimiento del túnel, y sus celdas de aire se excavan, de modo que lo que se alza bajo tierra es la construcción y no una descripción de ella. Una línea obtiene estaciones solo cuando esto nombra una construcción que se carga: vacío, o un nombre que no puede cargarse, no construye ninguna estación |
| `villageSubwayRailingBlock`  | bloque | `minecraft:iron_bars`  | El bloque que rodea con barandilla la cabecera de las escaleras de una estación donde se abren a la calle, para que nadie caiga al pozo. Vacío deja la cabecera sin barandilla                                                                                                                                                                                                                                                                                                                                                           |
| `villageSubwayBenchBlock`    | bloque | `minecraft:oak_stairs` | El asiento de los bancos colocados en el andén de una estación y junto a la cabecera de la escalera. Un bloque de escaleras se orienta de espaldas a la línea y se lee como un banco; sirve cualquier bloque. Vacío deja los bancos fuera                                                                                                                                                                                                                                                                                                |
| `villageSubwayBenchEndBlock` | bloque | `minecraft:log`        | Los brazos en cada extremo de un banco de estación. Vacío deja el asiento desnudo en ambos extremos                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `villageSubwayBenchLength`   | número | `5`                    | Cuánto de largo es un banco de estación, brazos incluidos. `0` deja los bancos fuera                                                                                                                                                                                                                                                                                                                                                                                                                                                     |

**Estaciones.** Una línea de metro obtiene una estación donde pasa más cerca del pozo una vez que `villageSubwayStationLength` está definido y `villageSubwayStation` nombra una construcción que se carga, y otras cada `villageSubwayStationRun` bloques a lo largo de ella. Cada una de ellas se desliza unos bloques en cualquier sentido para encontrar un lugar que el terreno admita, se mantiene alejada de las estaciones ya reclamadas y simplemente se omite donde no hay nada viable cerca, de modo que una línea nunca lleva una cámara sin acceso. La cámara es el lecho abierto `villageSubwayPlatformWidth` a cada lado, pavimentada con `villageSubwayPlatformBlock`, con muros y techo en el revestimiento del túnel, e iluminada con el propio `villageSubwayTunnelLightBlock` y `villageSubwayTunnelLightRun` del túnel. Desde el andén un corredor lleva a una caja de escaleras que sube a la calle junto al camino, nunca bajo él, y nunca por la plaza del pozo ni por una casa; donde la subida es demasiado larga para ir en recto, el corredor gira primero de vuelta a lo largo de la cámara. Una barandilla de `villageSubwayRailingBlock` rodea la cabecera de la escalera a nivel de calle con el extremo cercano abierto como entrada, y un banco de `villageSubwayBenchBlock` con brazos de `villageSubwayBenchEndBlock`, de `villageSubwayBenchLength` de largo, se alza en el andén y de nuevo junto a la cabecera de la escalera.

**Construir la estación a mano.** `villageSubwayStation` nombra el archivo de estructura con el que se construye cada estación, y sin él no se construye ninguna. Es como un pack incluye una forma que alguien construyó en lugar de una descrita en ajustes. Constrúyela en un mundo, marca la estructura con cualquier bloque, expórtala y colócala con el pack: sus bloques se colocan tal como se construyeron, con esponja en lugar del revestimiento del túnel, y sus celdas de aire se excavan. Una sola construcción sirve a cualquier profundidad porque su parte central se repite: `villageSubwayStationFoot` capas se colocan una vez abajo, con el suelo y la puerta hacia el andén, y luego se apilan copias enteras de las siguientes `villageSubwayStationRepeat` capas hasta que la construcción llega a la calle. Esa banda debe ser una vuelta entera de las escaleras o los tramos no se encontrarán donde se unen dos copias. La construcción lleva su propia abertura a la calle.

#### Enlaces ferroviarios

*aldeas*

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

Los enlaces ferroviarios unen aldeas vecinas en una sola red. Las aldeas se fundan una por celda de la cuadrícula de aldeas (`structureSpacing`), y un enlace corre a lo largo de la junta entre dos celdas: la primera línea de cada aldea sigue más allá de su cola como ramal, recto hasta la junta, y se encuentra con un tronco tendido a lo largo de la junta en ángulo recto. El tronco va de un ramal al otro y nunca más allá de ninguno. Necesita `villageRailLines`, o `villageSubwayLines` en un pack sin líneas de superficie, y `villageRailLinks` tiene `false` por defecto.

| Ajuste                         | Tipo              | Por defecto | Qué hace                                                                                                                                                                                          |
| ------------------------------ | ----------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageRailLinks`             | verdadero o falso | `false`     | `true`: enlaza aldeas vecinas cuyas primeras líneas se miran a través de una junta. `false`: las aldeas vecinas no se enlazan por vía férrea                                                      |
| `villageRailLinkLeast`         | número            | `128`       | El enlace más corto que se traza, ramal más tronco más ramal, en bloques                                                                                                                          |
| `villageRailLinkMost`          | número            | `1024`      | El enlace más largo que se traza, ramal más tronco más ramal, en bloques                                                                                                                          |
| `villageRailLinkBridgeMost`    | número            | `96`        | El puente más largo que puede necesitar un enlace. Un enlace sobre agua más ancha o un desnivel más profundo no se traza                                                                          |
| `villageRailLinkTunnelMost`    | número            | `192`       | El túnel más largo que puede necesitar un enlace donde `villageRailTunnelBlock` perfora túneles. Un enlace que tendría que perforar más no se traza                                               |
| `villageRailLinkStation`       | texto             | `both`      | La estación en cada ramal justo antes del tronco: `both` coloca un andén a cada lado de la línea, `one` un único andén a la izquierda de un tren que llega al tronco, `none` no construye ninguno |
| `villageRailLinkStationLength` | número            | `16`        | Cuántas filas de largo tienen los andenes de la estación. `0` no construye estaciones                                                                                                             |
| `villageRailLinkPlatformWidth` | número            | `3`         | Cuántos bloques de ancho tiene cada andén                                                                                                                                                         |
| `villageRailLinkPlatformBlock` | bloque            | vacío       | El bloque con el que se construyen los andenes. Vacío usa ladrillos de piedra                                                                                                                     |

**Qué aldeas se enlazan.** Dos aldeas se enlazan solo cuando están en celdas vecinas, sus primeras líneas corren sobre el eje que cruza la junta entre ellas, y el enlace completo, medido de pozo a pozo a lo largo de la vía, mide entre `villageRailLinkLeast` y `villageRailLinkMost` bloques. Cada parte de la decisión se calcula a partir de la semilla y de los dos emplazamientos de aldea, de modo que sale igual se genere primero la aldea o el chunk que se genere. Un enlace que no puede construirse entero no se traza en absoluto, nunca a medias: uno que necesitaría un puente o un túnel más largo de lo que permiten los ajustes, llegaría más allá del borde del mundo, chocaría con una mansión del bosque, dejaría dos aldeas más cerca de lo que permite `structureSeparation`, o acercaría demasiado una unión a una esquina de las celdas. Un tronco solo se tiende hacia una aldea que se fundó realmente: cuando un tope como `structureMost` detiene a la vecina, o esta crece demasiado poco para conservarse, no se construye ninguna mitad del tronco ni el ramal más allá de la propia cola de la aldea. Las aldeas fijadas se enlazan del mismo modo, una por celda; una celda con dos fijadas no enlaza ninguna. Otras aldeas se mantienen apartadas del ramal y el tronco de un enlace a medida que crecen, como se mantienen apartadas unas de otras.

**Rasante.** Los ramales y troncos son líneas ferroviarias y se nivelan, tienden sobre puentes, perforan en túneles y cruzan exactamente como una línea de aldea, con `villageRailClimb` y los ajustes de viaducto y túnel de más arriba. Donde un ramal se encuentra con el tronco ambos quedan a nivel, y también la estación contigua.

**El empalme.** Un ramal se une solo a la vía cercana del tronco. Esa vía se interrumpe donde el centro del ramal se encuentra con ella, la vía izquierda del ramal gira a la izquierda hacia ella y su vía derecha gira a la derecha, y la vía lejana sigue recta. Con dos vías, el tronco por arriba y el ramal subiendo desde abajo:

```
xxxxxxx
ooooooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

`x` es lecho y `o` es vía. Donde dos ramales llegarían a pocos bloques uno del otro, la primera línea de la segunda aldea se desplaza para alinearse con la primera, y ambos se encuentran en cambio en un cruce: cada ramal se funde solo con su propia vía cercana exactamente como arriba, ambas vías del tronco se interrumpen en el centro del ramal, y ningún raíl cruza otro:

```
 xoxox
xxoxoxx
oooxooo
xxxxxxx
oooxooo
xxoxoxx
 xoxox
```

Un tronco de vía única no tiene una segunda vía que dar al otro ramal, así que un enlace cuyos ramales se encontrarían de frente sobre una vía única no se traza. Con una sola vía, la vía del ramal se curva hacia la vía del tronco hacia la izquierda, y la vía del tronco más allá de esa curva termina contra ella. Las curvas se colocan con su forma fija, de modo que el raíl de vanilla gira donde se dibuja el empalme y en ningún otro sitio.

**Estaciones.** Las últimas filas de un ramal antes del empalme son una estación: andenes de `villageRailLinkPlatformBlock` a nivel con el raíl, con barandilla a lo largo del borde exterior con `villageSubwayRailingBlock`, y con un banco de `villageSubwayBenchBlock` a mitad de cada andén.

**Metros.** En un pack con solo líneas de metro, el enlace lleva la primera línea de metro de una aldea. La línea sale del terreno hacia el tronco, con una rampa de `villageSubwayDepth` por `villageSubwayClimb` filas de largo, y llega a la estación y al empalme en la superficie; una aldea de este tipo se enlaza solo por un lado, el del enlace más corto, y el tronco es un ferrocarril de superficie construido con los ajustes `villageRail`. Donde un ramal no tiene espacio para esa rampa y su estación, el tronco baja en cambio al metro: todo el enlace, ramales y tronco, permanece bajo tierra a `villageSubwayDepth`, se construye con los ajustes `villageSubway` y se encuentra en el mismo empalme sin estación.

#### Decoración de aldea

*aldeas*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "villageDecor": ["mypack:street_flowers=2", "mypack:street_tree=1", "empty=3"],
    "villageDecorSpacing": 3
  }
}
```

| Ajuste                | Tipo                   | Por defecto | Qué hace                                                                                                                                                                                                                                                    |
| --------------------- | ---------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `villageDecor`        | lista de `name=weight` | ninguno     | Reparte la generación propia de este pack por los arcenes de los caminos de aldea. El nombre es una clave de registro de generación, el peso es la proporción de lugares de esa entrada, y `empty=weight` es la proporción de lugares que se dejan desnudos |
| `villageDecorSpacing` | entero, de 1 a 16      | `3`         | El intervalo entre lugares de decoración a lo largo de cada lado de un camino de aldea, en bloques. Se limita de 1 a 16. Una plantilla más ancha que el espaciado puede invadir el lugar vecino                                                             |

`villageDecor` reparte la generación de un pack por los arcenes de los caminos de aldea, que es lo que evita que una aldea parezca casas en un terreno de hierba pelada. Cada entrada es `name=weight`: el nombre es una clave de registro de generación, `mypack:street_flowers`, y el peso es la proporción de lugares de esa entrada. El nombre `empty` es la proporción de lugares que se dejan desnudos, y es el que hay que acertar, porque una lista sin él llena todos los lugares de todos los arcenes y la aldea resulta un vivero en lugar de una calle.

Los lugares se suceden a lo largo de cada lado de un camino cada `villageDecorSpacing` bloques, tres por defecto, contados a partir de las coordenadas del mundo para que el espaciado continúe de una pieza de camino a la siguiente. Una plantilla más ancha que el espaciado puede invadir el lugar vecino. Un lugar se omite donde cae dentro de cualquier pieza de la aldea, sobre el propio camino, frente a una puerta, o donde el suelo no es aire libre apoyado en algo sólido. Lo que crece en un lugar se calcula a partir de la semilla del mundo y del propio lugar, de modo que el mismo mundo siempre reparte de la misma manera.

El nombre apunta a una entrada de generación corriente de `<namespace>/worldgen/*.json`, así que sirven una `decoration`, un `tree` o un `imprint`, y cada una conserva sus propios bloques, tamaños y dispersión. Aquí solo se usa la forma de esa entrada: sus biomas, dimensiones, alturas y rareza son cómo se siembra por el mundo en general, y la aldea no los consulta, así que una entrada pensada para el arcén es mejor escribirla para nada más. Un arcén es aire libre sobre el suelo, así que una entrada así necesita `replace` con el valor `minecraft:air`; una que nunca nombra `replace` recibe el valor por defecto habitual `minecraft:stone` y no coloca nada aquí sin avisar.

Mientras `terrainAdaptation` sea `true`, lo que crece en un lugar queda protegido de la limpieza propia de la aldea, de modo que un árbol en un arcén no se vuelve a talar al acabar el siguiente chunk. Con él en `false` no hay limpieza contra la que protegerlo, y la dispersión es la misma.

#### Ajustes de aldea por bioma

*aldeas*

**Un bioma puede construir de forma distinta.** Un objeto `biomes` dentro de `settings` contiene ajustes de aldea propios para un bioma nombrado, de modo que una aldea de desierto traza calles de arenisca donde una de llanuras traza hormigón sin que ninguna sea un pack aparte. Nombra un bioma por su id, `minecraft:desert`, o por un tipo de bioma de Forge, `SANDY`, `SNOWY`, `MESA`, `JUNGLE` y los demás; un id exacto se mira antes que los tipos, así que una regla general puede anularse para un bioma. Todo lo que no se nombre dentro de una sección recurre al ajuste simple que hay sobre ella.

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

Todo ajuste de bloque que admite un camino, un puente, un ferrocarril, un metro, una estación o una alcantarilla responde a esto, y la sintaxis de mezcla ponderada funciona dentro de una sección igual que fuera. El bioma se lee al construir una pieza, y los bloques se toman de nuevo dondequiera que el terreno cambia de bioma, así que un camino o un ferrocarril que sale de un desierto cambia de material en la propia frontera. Una línea de registro al cargar el mundo indica cuántas secciones incluyó un pack y las nombra, y con la depuración activada cada bioma dice qué sección tomó, o que no tomó ninguna y a qué habría respondido.

### Blast Plaster

*qué hace cada grupo*

Qué ocurre después de una explosión, a partir de `<namespace>/blastplaster/*.json`. `default` deja que decidan los packs, `global` ignora los archivos de los packs y deja los valores por defecto de este mod sobre la configuración de Blast Plaster, y `off` devuelve Blast Plaster por completo a su propia configuración.

### Estructuras

*qué hace cada grupo*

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

| Ajuste                          | Tipo                                          | Por defecto | Qué hace                                                                                                                                                                                                                                       |
| ------------------------------- | --------------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing`              | lista de `structure=chunks`                   | vanilla     | A qué distancia unas de otras se siembran las estructuras. Alcanza a templos, monumentos, mansiones, ciudades del End y fortalezas; en `mineshafts` el número significa un chunk de cada tantos, porque así las coloca vanilla                 |
| `structureSeparation`           | lista de `structure=chunks`                   | vanilla     | Lo más cerca que pueden estar dos de una misma estructura. Alcanza a monumentos, mansiones, ciudades del End, fortalezas y aldeas, para las que es el mínimo de chunks entre una aldea y la siguiente, aunque la cuadrícula permitiera menos   |
| `structureMinDistanceFromSpawn` | lista de `structure=blocks`                   | vanilla     | A qué distancia del punto de aparición del mundo empieza a generarse una estructura                                                                                                                                                            |
| `structureBiomes`               | lista de `structure=biome,biome`              | vanilla     | En qué biomas se genera una estructura, por nombre de registro o por tipo del diccionario de biomas. Alcanza a todas las estructuras salvo las ciudades del End, ya que en esta versión el End es un único bioma                               |
| `structureBiomesAreBlacklist`   | lista de `structure=true` o `structure=false` | `false`     | El sentido de la lista de biomas de cada estructura                                                                                                                                                                                            |
| `structureSpawns`               | lista de `structure=entity:weight:least:most` | vanilla     | Los mobs que genera una estructura diga lo que diga el bioma que la rodea. Solo los templos, los monumentos y las fortalezas del Nether tienen una lista así; una línea vacía tras el signo igual impide que esa estructura genere nada propio |
| `structureSpawners`             | lista de `structure=entity`                   | vanilla     | Qué genera el spawner de mobs dentro de una estructura vanilla, separado por comas para elegir al azar en cada spawner. Las cuatro que colocan uno son las mazmorras, las minas abandonadas, las fortalezas del Nether y las fortalezas        |
| `structureAt`                   | lista de `structure=x,z`                      | ninguno     | Fija una estructura en un punto exacto. Consulta [Estructuras en lugares exactos](07-generating-the-world.md#estructuras-en-lugares-exactos)                                                                                                   |
| `structureMost`                 | lista de `structure=count`                    | ninguno     | El máximo de una estructura que puede contener una dimensión. Solo lo leen las aldeas, y una fijada con `structureAt` se funda de todos modos                                                                                                  |

Las estructuras vanilla se pueden desactivar por nombre, por dimensión. La colocación se controla con cuatro listas escritas como `structure=value`, una por línea: `structureSpacing` para la distancia a la que se siembran, `structureSeparation` para lo cerca que pueden estar dos, `structureMinDistanceFromSpawn` para lo lejos que empiezan y `structureBiomes` con `structureBiomesAreBlacklist` para dónde se permiten.

```
temples=24
monuments=40
mineshafts=200
```

```
temples=minecraft:desert,SANDY
monuments=minecraft:deep_ocean
```

No todas las estructuras entienden todos los ajustes. `structureSpacing` alcanza a templos, monumentos, mansiones, ciudades del End y fortalezas; en `mineshafts` el número significa un chunk de cada tantos en lugar de una cuadrícula, porque así las coloca vanilla. `structureSeparation` alcanza a monumentos, mansiones, ciudades del End, fortalezas y aldeas, para las que es el mínimo de chunks entre una aldea y la siguiente, aunque la cuadrícula permitiera menos. `structureMost` limita cuántas de una estructura puede contener una dimensión, `villages=100`: una vez fundadas tantas, no se funda ninguna más, la ponga donde la ponga la cuadrícula, mientras que una aldea fijada con `structureAt` se funda de todos modos. Solo las aldeas lo leen. Los biomas alcanzan a todas las estructuras salvo las ciudades del End, porque el End es un único bioma en esta versión y no hay nada entre lo que elegir. Las ciudades del End siguen escogiendo su propio lugar dentro de la cuadrícula: solo se asientan en una isla exterior cuya superficie llegue a y60, de modo que aumentar su separación las hace más escasas pero no puede colocar ninguna sobre el vacío. Las fortalezas del Nether se asientan sobre una cuadrícula fija que vanilla no expone, así que solo les alcanzan las listas de biomas y de distancia al punto de aparición. Las aldeas conservan sus propios `villageSpacing`, `villageBiomes` y el resto.

`structureSpawns` sustituye los mobs que genera una estructura diga lo que diga el bioma que la rodea, escrito como `structure=namespace:entity:weight:least:most`, separado por comas:

```
netherbridges=minecraft:blaze:10:2:3,minecraft:wither_skeleton:8:5:5
temples=minecraft:witch:1:1:1
monuments=
```

En esta versión solo los templos, los monumentos y las fortalezas del Nether tienen una lista así; las aldeas colocan a sus aldeanos a partir de las propias piezas, y las minas abandonadas, las fortalezas y las ciudades del End usan spawners y mobs colocados en su lugar. Dejar la línea vacía tras el signo igual, como con los monumentos arriba, impide que esa estructura genere nada propio.

`structureSpawners` indica qué genera el spawner de mobs dentro de una estructura vanilla, escrito como `structure=namespace:entity`, separado por comas para elegir al azar en cada spawner:

```
dungeons=minecraft:zombie,minecraft:husk
mineshafts=minecraft:cave_spider
netherbridges=minecraft:wither_skeleton
strongholds=minecraft:silverfish
```

Cuatro estructuras vanilla colocan un spawner: la sala de la mazmorra, el corredor de la mina abandonada, el trono de la fortaleza del Nether y la sala del portal de la fortaleza. Cada una se alcanza por separado, así que los spawners colocados por otros mods nunca se tocan. Las mazmorras suelen elegir de la lista a la que los mods añaden a través de Forge, de modo que nombrarlas aquí también sustituye esa elección.

`structureSpacing` decide dónde se siembra una estructura, por lo que cambiarla en un mundo que ya existe deja lo que hay y coloca las nuevas en una cuadrícula distinta.

### Aparición

*qué hace cada grupo*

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

| Ajuste                        | Tipo                        | Por defecto | Qué hace                                                                                                                                                                                                                                              |
| ----------------------------- | --------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surfaceDayMonsterRate`       | decimal                     | `1.0`       | Multiplicador de la aparición de hostiles en la superficie de día, siendo `1.0` el valor vanilla, de modo que la aparición en superficie a plena luz se puede desactivar sin tocar las cuevas                                                         |
| `surfaceNightMonsterRate`     | decimal                     | `1.0`       | Lo mismo para la superficie de noche                                                                                                                                                                                                                  |
| `undergroundDayMonsterRate`   | decimal                     | `1.0`       | Lo mismo bajo tierra de día                                                                                                                                                                                                                           |
| `undergroundNightMonsterRate` | decimal                     | `1.0`       | Lo mismo bajo tierra de noche                                                                                                                                                                                                                         |
| `monsterCap`                  | entero                      | `-1`        | Cuántos hostiles pueden estar cargados a la vez. En vanilla es 70, y `-1` lo deja como está                                                                                                                                                           |
| `creatureCap`                 | entero                      | `-1`        | Lo mismo para los animales pasivos. En vanilla es 10                                                                                                                                                                                                  |
| `ambientCap`                  | entero                      | `-1`        | Lo mismo para los murciélagos y similares. En vanilla es 15                                                                                                                                                                                           |
| `waterCreatureCap`            | entero                      | `-1`        | Lo mismo para los calamares. En vanilla es 5                                                                                                                                                                                                          |
| `monsterSpawnLight`           | entero                      | `-1`        | La mayor luz de bloque que tolera la aparición de un hostil, además de las comprobaciones de vanilla. `0` es la regla moderna, en la que una antorcha protege por completo una cueva; `-1` mantiene los dados de vanilla                              |
| `skyAnimals`                  | booleano                    | `true`      | `true`: los mobs pasivos se asientan en el terreno que un mundo rubic genera sobre su ventana de terreno, sobre todo las islas flotantes. `false`: mantiene a los animales y a los murciélagos en el suelo de abajo. Los spawners ignoran ambos       |
| `threatItems`                 | lista de `item=level,count` | ninguno     | Los ítems que elevan la puntuación de amenaza de un portador, con un `,each` o `,batch` opcional: `each`, el valor por defecto, suma el nivel por cada uno que se lleve hasta `count`; `batch` lo suma una vez por cada `count` completo que se lleve |
| `threatLevels`                | lista de enteros            | ninguno     | Las puntuaciones a las que se entra en cada franja, en orden ascendente, de modo que `10, 25, 50` crea tres franjas. Vacío desactiva el nivel de amenaza                                                                                              |
| `threatMost`                  | entero                      | `-1`        | Limita la puntuación. `-1` la deja sin límite                                                                                                                                                                                                         |
| `threatSpawnRate`             | decimal                     | `1.0`       | Escala la aparición de hostiles a menos de 128 bloques de un portador en la franja más alta, además de las otras tasas, y las franjas inferiores reciben una parte proporcional                                                                       |
| `threatNotice`                | decimal, bloques            | `0.0`       | A cuántos bloques más lejos ven los mobs hostiles, incluidos los de vanilla, a un portador en la franja más alta, repartido de nuevo entre las franjas inferiores                                                                                     |
| `threatSays`                  | lista de `band=message`     | ninguno     | Las líneas que se muestran en amarillo cuando cambia la franja de un jugador, siendo la franja `0` la línea para cuando baja de la primera franja                                                                                                     |

Tasas y límites de aparición de mobs, por bioma. La aparición de hostiles se escala con `surfaceDayMonsterRate`, `surfaceNightMonsterRate`, `undergroundDayMonsterRate` y `undergroundNightMonsterRate`, cada uno un multiplicador donde `1.0` es vanilla, de modo que la aparición en superficie a plena luz se puede desactivar sin tocar las cuevas. Los límites son `monsterCap`, `creatureCap` para los animales pasivos, `ambientCap` para los murciélagos y similares, y `waterCreatureCap` para los calamares; los de vanilla son 70, 10, 15 y 5, y `-1` deja uno como está. `monsterSpawnLight` limita la luz de bloque que tolera la aparición de un hostil además de las comprobaciones de vanilla: `0` es la regla moderna, en la que una antorcha protege por completo una cueva, y `-1`, el valor por defecto, mantiene los dados de vanilla. `skyAnimals` decide si los mobs pasivos se asientan en el terreno que un mundo rubic genera sobre su ventana de terreno, sobre todo las islas flotantes: `true`, el valor por defecto, deja las manadas de vanilla donde esté el bloque superior, y `false` mantiene a los animales y a los murciélagos en el suelo de abajo. Los spawners ignoran ambos.

El nivel de amenaza puntúa lo que lleva cada jugador y deja que el mundo responda. `threatItems` enumera los ítems que cuentan, como entradas `item=level,count` con un `,each` o `,batch` opcional al final: `each`, el valor por defecto, suma el nivel por cada uno que se lleve, contando como máximo `count` de ellos, y `batch` suma el nivel una vez por cada `count` que se lleve, solo lotes completos. Un `count` superior al tamaño de pila del ítem se recorta al tamaño de pila, de modo que una pila completa es lo máximo que puede contar una entrada, y el ítem puede llevar metadatos como `minecraft:dye:4`. Toda entidad cargada que tenga ítems es un portador, no solo los jugadores: el inventario principal, la armadura y la mano secundaria de un jugador, una pila soltada, cualquier cosa con un inventario de ítems como una mula con cofre o una vagoneta con cofre, y los ítems en mano y la armadura de cualquier otro mob, de modo que una zona sigue siendo peligrosa en torno a lo que yace, cabalga o camina por ella. Los jugadores en creativo y en espectador no puntúan nada. `threatLevels` son las puntuaciones a las que se entra en cada franja, en orden ascendente, de modo que `[10, 25, 50]` crea tres franjas, y `threatMost` limita la puntuación, dejándola sin límite con `-1`. La puntuación se toma cada cinco segundos. `threatSpawnRate` escala la aparición de hostiles a menos de 128 bloques de un portador en la franja más alta, además de las otras tasas, y las franjas inferiores reciben una parte proporcional del cambio: `2.0` la duplica en la más alta y suma un tercio en la franja uno de tres. `threatNotice` es a cuántos bloques más lejos ven los mobs hostiles, incluidos los de vanilla, a un portador en la franja más alta, repartido de nuevo de forma proporcional entre las franjas inferiores. `threatSays` son las líneas que se muestran en amarillo cuando cambia la franja de un jugador, como entradas `band=message`, siendo la franja `0` la línea para cuando baja de la primera franja. Una variante de entidad puede fijar `threatLeast` para aparecer de forma natural solo mientras un portador a menos de 128 bloques esté en esa franja o en una superior. Dejar cualquiera de las dos listas vacía desactiva el nivel de amenaza.

### Asentamiento de estructuras

*qué hace cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAdaptation": ["villages=beard_thin", "mansions=bury", "monuments=none"]
  }
}
```

| Ajuste                | Tipo                      | Por defecto                                      | Qué hace                                                                                                                                                                                    |
| --------------------- | ------------------------- | ------------------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAdaptation` | lista de `structure=mode` | aldeas y mansiones `beard_thin`, el resto `none` | A qué estructuras se adapta el terreno y cómo, entre aldeas, fortalezas, minas abandonadas, monumentos y mansiones. Los modos son `none`, `bury`, `beard_thin`, `beard_box` y `encapsulate` |

`structureAdaptation` decide a qué estructuras se adapta el terreno y cómo, como entradas `structure=mode`, `"mansions=bury"`, `"monuments=none"`, entre aldeas, fortalezas, minas abandonadas, monumentos y mansiones, con los cinco modos que usan las versiones modernas: `none`, `bury`, `beard_thin`, `beard_box` y `encapsulate`. Las aldeas y las mansiones son `beard_thin` salvo que se sobrescriba, y todo lo demás es `none` salvo que se nombre. Los templos todavía no se pueden nombrar, porque se colocan a sí mismos solo a medida que se construyen, de modo que no hay nada a lo que el terreno pueda adaptarse a tiempo.

### Asentamiento de aldeas

*qué hace cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true
  }
}
```

| Ajuste              | Tipo     | Por defecto | Qué hace                                                                                                                                                                                                                                                                                      |
| ------------------- | -------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation` | booleano | `false`     | `true`: rehace cómo eligen las aldeas su terreno y cómo se asientan en él: caminos nivelados, edificios asentados, anillos con talud y todo lo demás que describe esta sección. Lo que deja puesto es permanente. `false`: las aldeas eligen su terreno y se asientan en él como de costumbre |

**Lo que deja puesto es permanente.** Remodela el terreno a medida que se crea el mundo, de modo que lo que ponga en un guardado se queda ahí. Una aldea generada por una compilación anterior nunca la revisa ni la repara una más nueva, así que dos mundos creados con la misma semilla en dos versiones distintas del mod no coincidirán, y las aldeas de un mundo son una instantánea del día en que se generaron esos chunks.

`terrainAdaptation` rehace cómo eligen las aldeas su terreno y cómo se asientan en él, portado en espíritu de cómo asientan sus estructuras las versiones modernas y llevado después más lejos. Una aldea solo se funda en un chunk cuyo terreno varíe como mucho diez bloques, y nunca a menos de ocho chunks de otra aldea; las regiones que no ofrecen ningún chunk así no fundan nada. El pozo se asienta en el terreno más bajo que toca su propia huella, y toda la aldea se desplaza con él, de modo que todo lo demás se nivela a partir de ahí.

Los caminos se nivelan a medida que se trazan: la superficie sigue el terreno natural más bajo a lo ancho del camino, se cortan los bultos, se rellenan los hoyos, la pendiente nunca supera un bloque por escalón y los barrancos cortos se salvan con tablones. La superficie del camino sigue el terreno que cruza: sendas de hierba sobre tierra, arenisca sobre arena, arcilla endurecida en la mesa, grava sobre piedra y sobre grava, tablones sobre el agua, de modo que una aldea del desierto tiene calles de arenisca en lugar de un sendero de tierra y los caminos ya no desaparecen donde el suelo no es de hierba. Donde dos caminos se cruzan, se encuentran a la menor de las dos cotas, ya que un nivel que ambos pueden alcanzar es el único que no deja escalón entre ellos.

Cada edificio se asienta un bloque por encima del camino al que da, leído del camino ya trazado o previsto a partir del terreno sobre el que se nivelará el camino cuando todavía no se ha construido, de modo que las escaleras de su umbral descansan sobre la superficie del camino y su puerta queda detrás de ellas. Un edificio cuya huella necesitaría más de dos bloques de terreno aportado bajo cualquier parte de ella no se construye allí: se desliza hasta doce bloques a lo largo de su camino buscando el asiento más somero, y se descarta por completo si no encuentra ninguno, de modo que las aldeas en terreno accidentado salen más dispersas en lugar de encaramadas. El anillo alrededor de un edificio se eleva con talud en el lado cuesta abajo y se recorta en el lado cuesta arriba, un bloque menos de nuevo en cada anillo más alejado.

Las granjas conservan el nivel de terreno propio de vanilla. Las farolas se alzan a la cota del camino que iluminan en lugar de la del arcén contiguo, con terreno rellenado bajo ellas donde el camino queda por encima del borde, y los postes de antorcha propios de vanilla se omiten del trazado porque estos los sustituyen. Se rellena el terreno bajo cada edificio hasta la superficie de apoyo más cercana con el mismo material sobre el que descansa, se abren muros y puertas en las laderas, se retira la tierra de los tejados, y cualquier árbol que esté dentro de una estructura se tala entero, llevándose consigo sus hojas junto con su madera, mientras que cada hoja que aún pertenece a una rama en pie se deja intacta. Las mansiones y las características dispersas (templos, chozas, iglús) se someten al mismo criterio de terreno llano antes de poder colocarse.

Remodela el propio terreno a medida que se crea, de modo que un mundo generado con esto en `true` difiere de uno generado con esto en `false`, la misma advertencia que llevan las versiones modernas, y es `false` salvo que un pack lo pida.

### Lecho de roca

*qué hace cada grupo*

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

| Ajuste                              | Tipo                           | Por defecto                         | Qué hace                                                                                                                                                                                                                                                  |
| ----------------------------------- | ------------------------------ | ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flatBedrock`                       | booleano                       | `false`                             | `true`: sustituye el lecho de roca irregular del fondo del mundo por capas planas. Solo en chunks nuevos, salvo que `flatBedrockRetrogen` esté en `true`. `false`: el lecho de roca se queda irregular                                                    |
| `flatBedrockRetrogen`               | booleano                       | `false`                             | `true`: aplana también el lecho de roca de los chunks que ya existen. Cada chunk se procesa una vez y lo recuerda, y no se puede deshacer: el patrón original no se guarda en ningún sitio. `false`: los chunks que ya existen conservan su lecho de roca |
| `flatBedrockRetrogenKey`            | texto                          | `0000`                              | Cámbiala para que todos los chunks vuelvan a ser aptos para el aplanado. Los chunks que ya existen solo se tocan con `flatBedrockRetrogen` en `true`                                                                                                      |
| `bedrockLayers`                     | entero                         | `1`                                 | Cuántas capas de lecho de roca se conservan                                                                                                                                                                                                               |
| `flatBedrockRoof`                   | booleano                       | `false`                             | `true`: aplana también el techo de lecho de roca, donde una dimensión lo tiene, como el techo del Nether. `false`: el techo se queda como está                                                                                                            |
| `flatBedrockFiller`                 | bloque                         | vacío                               | Lo que sustituye al lecho de roca que se retira. Vacío elige según la dimensión: piedra, netherrack, piedra del End                                                                                                                                       |
| `flatBedrockFillers`                | lista de `dimension=block`     | los del Nether y el End por defecto | Un relleno por dimensión, que sobrescribe `flatBedrockFiller` para las dimensiones nombradas                                                                                                                                                              |
| `flatBedrockDimensions`             | lista de enteros               | `0`, el Overworld                   | Las dimensiones en las que aplanar. Vacío significa todas                                                                                                                                                                                                 |
| `flatBedrockDimensionsAreBlacklist` | booleano                       | `false`                             | `true`: el aplanado omite las dimensiones de la lista. `false`: solo se aplica a ellas                                                                                                                                                                    |
| `flatBedrockBiomes`                 | lista de nombres de bioma      | ninguno                             | Los biomas en los que aplanar, por nombre común, nombre de registro completo, ruta simple o tipo del diccionario de biomas `#`, sin importar mayúsculas o minúsculas. Vacío significa todos los biomas                                                    |
| `flatBedrockBiomeTypes`             | lista de tipos del diccionario | ninguno                             | Tipos del diccionario de biomas en los que aplanar, junto con `flatBedrockBiomes`. `OCEAN`, `RIVER`, `MOUNTAIN` y el resto                                                                                                                                |
| `flatBedrockBiomesAreBlacklist`     | booleano                       | `false`                             | `true`: el aplanado omite los biomas de la lista. `false`: solo se aplica a ellos                                                                                                                                                                         |

`flatBedrock` sustituye la capa irregular por capas planas, por dimensión y por bioma, con un bloque de relleno a tu elección. `flatBedrockRetrogen` lo hace en chunks que ya existen. No se puede deshacer, el patrón original no se guarda en ningún sitio. `bedrockLayers` fija cuántas capas se conservan, `flatBedrockRoof` hace también el techo donde una dimensión lo tiene, y `flatBedrockFiller` es lo que sustituye al lecho de roca retirado, dejándolo vacío para elegir según la dimensión, con `flatBedrockFillers` nombrando uno por dimensión en su lugar. A qué dimensiones y biomas alcanza lo deciden `flatBedrockDimensions`, `flatBedrockBiomes` y `flatBedrockBiomeTypes`, con `flatBedrockDimensionsAreBlacklist` y `flatBedrockBiomesAreBlacklist` convirtiendo esas listas en exclusiones.

### Ticks lentos a distancia

*qué hace cada grupo*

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

Las entidades cuestan a un servidor más que cualquier otra cosa, y la mayoría están lejos de cualquier jugador. `slowDistantEntities` da a un chunk sin ningún jugador a menos de `slowDistance` bloques un tick de cada `slowRate`, de modo que lo que hay en él sigue moviéndose, flotando, ardiendo y desapareciendo, solo que a un ritmo más lento. Nada se deja nunca sin procesar.

| Clave                 | Obligatorio | Valor                                         | Por defecto           | Qué hace                                                                                                                                                       |
| --------------------- | ----------- | --------------------------------------------- | --------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `slowDistantEntities` | no          | booleano                                      | `true`                | Si se ralentiza algo en absoluto                                                                                                                               |
| `slowedKinds`         | no          | lista de `items`, `experience`, `projectiles` | `{items, experience}` | A qué clases se les dan menos ticks. Todo lo que piensa por sí mismo se ralentiza siempre de otra manera y no se nombra aquí. Las máquinas nunca se ralentizan |
| `slowDistance`        | no          | entero, 64 o más                              | `192`                 | A qué distancia del jugador más cercano se ralentiza un chunk                                                                                                  |
| `slowRate`            | no          | entero, de 1 a 20                             | `4`                   | A un chunk ralentizado se le da un tick de cada tantos. `1` no ralentiza nada                                                                                  |
| `neverSlowed`         | no          | lista de nombres de entidad                   | ninguno               | Se dejan como están por muy lejos que estén                                                                                                                    |
| `slowRecheck`         | no          | entero, de 1 a 100                            | `20`                  | Cada cuánto se vuelve a calcular la distancia al jugador más cercano                                                                                           |

Todo lo que piensa por sí mismo, cada mob, animal, aldeano y gólem, venga del mod que venga, recibe un trato distinto del resto, y no se nombra en absoluto en `slowedKinds`. Nunca se le dan menos ticks, porque un jugador puede verlo caminar. En su lugar sigue recibiendo todos los ticks y se hace que piense con menos frecuencia: la parte de su mente que decide qué hacer a continuación, que es también la parte cara, se consulta una vez de cada `slowRate` en lugar de cada tres ticks. Sigue moviéndose, cayendo, ahogándose, ardiendo y siguiendo rutas exactamente igual, y simplemente cambia de idea con menos frecuencia mientras nadie está cerca. No hay nada que ver, ni pasos entrecortados ni recuperación, y uno al que se acerca un jugador vuelve a su ser normal antes de entrar en su campo de visión. Como no se puede notar, no es una opción: ocurre dondequiera que la ralentización esté activada.

Lo que recibe menos ticks sigue envejeciendo al ritmo normal. Un ítem soltado y una esfera de experiencia llevan cada uno su propio contador que decide cuándo desaparece, y en un tick que un chunk ralentizado no toma, ese contador avanza de todos modos. Así que un ítem sigue en el suelo durante cinco minutos y no veinte. Solo se reduce lo que hace en cada tick, nunca cuánto dura.

Un chunk que algo mantiene cargado deliberadamente nunca se ralentiza, por lejos que esté. Son los chunks que mantiene un cargador de chunks, y el objetivo de mantener uno es que lo que hay en él siga funcionando, de modo que una granja que se deja trabajando mientras su dueño está en otra parte trabaja al ritmo para el que se construyó. Los chunks alrededor del punto de aparición de un mundo no son de estos, ya que nada los pidió, así que se ralentizan como cualquier otro.

Un chunk entero se ralentiza o no se ralentiza en conjunto, de modo que lo que hay dentro se comporta como debe: los ítems caen en el mismo montón, un mob sigue al que tiene al lado. Cada jugador cuenta por sí mismo, así que quien anda por su cuenta tiene un espacio tranquilo a su alrededor esté donde esté. Algo montado, con nombre, domado, atado con correa, brillante, que no puede desaparecer, bajo un efecto o que ya persigue a un jugador se deja como está por lejos que esté, igual que todas las máquinas. Se aplica a todos los mundos, incluidos los que añade un mod.

### Vigilar el trabajo de chunks

*qué hace cada grupo*

Con `worldgenDebug` en `true`, cada cien rondas una línea indica cómo está gastando el mundo su trabajo de chunks: cuántos chunks se crearon de cero, cuántos hubo que recuperar tras haberlos soltado, cuántos de estos salieron del disco en lugar de la cola que aún espera a ser escrita, cuántos archivos de región se abrieron y con qué frecuencia se cerraron todos a la vez, y el máximo de chunks retenidos y de escrituras pendientes en cualquier momento. Está pensada para averiguar si generar terreno cuesta tiempo en la generación o en recuperar el mismo terreno, así que conviene ponerla en `true` antes de una pregeneración grande y en `false` después.

Le siguen tres líneas más: una para escribir los chunks de vuelta al almacenamiento, otra para iluminarlos, y otra que divide la creación del propio terreno en el suelo, el adorno que le pone el juego y el adorno que le pone cada mod, nombrando a los cinco peores. Así, un mundo lento se puede leer como cuatro costes separados en lugar de uno, y el mod responsable se nombra en lugar de adivinarse.

### Crear terreno por adelantado

*qué hace cada grupo*

Es lo bastante grande como para tener su propia sección, consulta [Pregeneración](07-generating-the-world.md#pregeneración).

### Bloques a la espera de su turno

*qué hace cada grupo*

El agua que se extiende, la lava que se enfría y los cultivos que crecen son todos bloques que esperan un rato antes de hacer algo, y el juego guarda todos ellos en un único montón. Cada vez que se escribe un chunk, recorre ese montón entero de punta a punta buscando los pocos que le pertenecen, de modo que cuantos más tiene un mundo, más lenta se vuelve cada escritura, tenga o no alguno el chunk que se está escribiendo. Se ordenan según el chunk en el que se encuentran, y esa ordenación se descarta y se rehace en cuanto el montón cambia o la ronda avanza, de modo que escribir un chunk solo mira los pocos que le atañen.

### Más espacio para los bloques de un chunk

*qué hace cada grupo*

Un chunk se guarda en secciones, y cada sección contiene una lista de los tipos de bloque que hay en ella, empezando con espacio para dieciséis. Pasar de dieciséis significa crear una lista más grande y copiar a ella cada uno de los cuatro mil bloques de la sección, y luego otra vez a treinta y dos, y otra vez a sesenta y cuatro. El terreno con unos cuantos tipos de piedra y mineral los supera todos, así que se hace cuatro veces por un poco de espacio. Ahora pasa directamente al mayor de esos tamaños la primera vez que se queda sin espacio, lo que supone una copia en lugar de cuatro y cuesta unos pocos kilobytes por sección que se está usando en cuestión de instantes de todos modos.

### Preparar los chunks para escribirlos

*qué hace cada grupo*

Antes de poder escribir un chunk se convierte a la forma que va al disco, lo que recorre cada uno de sus bloques y busca cada uno en una tabla por nombre. El terreno viene en largas tiradas de lo mismo, de modo que se hace la misma búsqueda miles de veces para la misma piedra, y la respuesta de la última simplemente se conserva y se reutiliza cuando el siguiente bloque es igual. No se puede desactivar, ya que no hay nada que sopesar: la respuesta es la misma de cualquier modo.

### Escritura de chunks

*qué hace cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "hurryWritesAbove": 100
  }
}
```

| Ajuste             | Tipo           | Por defecto | Qué hace                                                                                                                                                                                                                                           |
| ------------------ | -------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hurryWritesAbove` | entero, chunks | `100`       | Cuántos chunks terminados pueden estar esperando a ser escritos antes de que el escritor deje de descansar una centésima de segundo tras cada uno y escriba simplemente tan rápido como pueda. `0` lo deja descansando siempre, como hace el juego |

El juego escribe los chunks terminados en un hilo propio, uno a uno, descansando una centésima de segundo tras cada uno. Eso lo limita a unos cien chunks por segundo sin importar lo rápido que sea el disco, lo cual sobra mientras alguien juega y se queda muy corto mientras se crea terreno en masa, de modo que los chunks sin escribir se acumulan en memoria. `hurryWritesAbove` indica cuántos pueden estar esperando antes de que deje de descansar y escriba simplemente tan rápido como pueda. `100` es el valor por defecto y coincide con el punto en el que el propio juego empieza a frenar la generación; `0` lo deja descansando siempre, como hace el juego. No cambia nada mientras el número de los que esperan es pequeño, que es cada momento normal de juego.

Cada vez que se ejecuta la limpieza se escribe una línea en el momento, que nombra qué barredor se ejecutó, cuánto tardó, qué se retenía antes y después, y cuánto espacio tenía el juego en ese momento. Si ese espacio cambia, se indica, porque el crecimiento del espacio es en sí lo que causa las más largas de estas pausas: un juego iniciado con menos espacio del que acaba necesitando se detendrá para ampliarlo, repetidamente, en momentos que nada tienen que ver con lo que está haciendo. Iniciarlo con todo el espacio que se le permite evita eso por completo.

Una última línea indica cuánto desecho de trabajo se tiró desde la última vez, cuánto tardó su limpieza y cuántos barridos fueron, y cuánto del espacio que se le permite tiene retenido el juego en ese momento. Crear terreno tira muchísimo por su propia naturaleza, ya que cada chunk se convierte en matrices nuevas antes de escribirse, y esa limpieza ocurre entre rondas y no durante ellas, de modo que se nota como un tirón y no como tiempo en ninguno de los recuentos anteriores.

### Chunks de aparición

*qué hace cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["0=64", "7=0"]
  }
}
```

| Ajuste             | Tipo                        | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------------ | --------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `spawnChunkRadius` | entero, bloques             | `128`       | A qué distancia del punto de aparición de un mundo, en bloques, se mantienen cargados los chunks haya alguien o no. B bloques mantienen `r = (B + 8) / 16` chunks en cada dirección desde el chunk de aparición, `(2r+1)²` en total, y el mundo prepara `(2r+9)²` chunks a su alrededor al arrancar. `128` es lo que hace el juego, con 289 retenidos y 625 preparados, y `0` no mantiene ni prepara ninguno |
| `spawnChunkRadii`  | lista de `dimension=blocks` | ninguno     | Un radio para una dimensión cada vez, que sobrescribe `spawnChunkRadius` para las dimensiones nombradas                                                                                                                                                                                                                                                                                                      |

El juego mantiene cargados los chunks alrededor del punto de aparición de un mundo haya alguien o no, para que los mods tengan un lugar que siempre hace tick. Son 128 bloques en todas direcciones, unos 289 chunks, y no se puede ajustar en el juego. `spawnChunkRadius` fija esa distancia. `128` es lo que hace el juego y es el valor por defecto, un número menor mantiene un ancla más pequeña, y `0` no mantiene ninguna, de modo que la zona de aparición se descarga como cualquier otra. `spawnChunkRadii` fija un radio para una dimensión cada vez, escrito como `dimension=blocks`, uno por línea, y sobrescribe `spawnChunkRadius` para las dimensiones nombradas.

Solo una dimensión que se registró para mantener su punto de aparición conserva uno, que en el propio juego es únicamente el Overworld; el Nether y el End nunca lo mantuvieron, así que configurarlo para ellos no cambia nada. Una dimensión que añade un mod mantiene uno solo si ese mod lo pidió, y un mod que lo hizo suele arrastrar otros 289 chunks que un pack nunca quiso. Que un mundo se mantenga cargado en absoluto es otra cosa que esto no toca: una dimensión que un mod marcó como siempre cargada sigue cargada con `0`, simplemente deja de mantener chunks. La mayoría de los mods que usan el punto de aparición como ancla quieren que haya algo ahí en lugar de 289 chunks, de modo que un número pequeño suele mantenerlos funcionando mientras que un `0` no.

### Mundo vacío

*qué hace cada grupo*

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

| Ajuste                            | Tipo             | Por defecto       | Qué hace                                                                                                                                                                                                                       |
| --------------------------------- | ---------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `voidWorld`                       | booleano         | `false`           | `true`: genera un mundo vacío con una plataforma en el punto de aparición, e impide que se generen allí mobs, animales, estructuras y todo lo que un mod generaría de otro modo. `false`: el mundo se genera como de costumbre |
| `voidPlatformBlock`               | bloque           | `minecraft:stone` | De qué está hecha la plataforma                                                                                                                                                                                                |
| `voidPlatformSize`                | entero, bloques  | `9`               | Qué anchura tiene la plataforma, redondeada hacia abajo a un número impar para que quede centrada en el punto de aparición                                                                                                     |
| `voidPlatformHeight`              | entero           | `64`              | A qué altura sobre el fondo del mundo está la plataforma                                                                                                                                                                       |
| `voidWorldDimensions`             | lista de enteros | `0`, el Overworld | Qué dimensiones se vacían. Solo el Overworld recibe una plataforma                                                                                                                                                             |
| `voidWorldDimensionsAreBlacklist` | booleano         | `false`           | `true`: las dimensiones listadas son las que se dejan en paz. `false`: solo se ven afectadas las dimensiones listadas                                                                                                          |

`voidWorld` genera un mundo vacío con una plataforma en el punto de aparición, e impide que se generen allí mobs, animales, estructuras y todo lo que un mod generaría de otro modo. El bloque, el tamaño y la altura de la plataforma son `voidPlatformBlock`, `voidPlatformSize` y `voidPlatformHeight`; el tamaño se redondea hacia abajo a un número impar de bloques para que la plataforma quede centrada en el punto de aparición. `voidWorldDimensions` elige qué mundos se vacían, solo el Overworld por defecto, y `voidWorldDimensionsAreBlacklist` convierte esa lista en las que se deben dejar como están. El Nether y el End se vacían igual que el Overworld, ya sean los que construye esta versión o aquellos por los que un mod los ha sustituido. Solo el Overworld recibe una plataforma, así que una vía de entrada a un Nether o un End vacíos es algo que aporta el propio pack. Un End vacío tampoco tiene dragón, ni cristales, ni fuente de lecho de roca, ya que el combate que los construye no llega a iniciarse.

### El dragón

*qué hace cada grupo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "dragonFight": true
  }
}
```

| Ajuste        | Tipo     | Por defecto | Qué hace                                                                                                                                                                                                                             |
| ------------- | -------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `dragonFight` | booleano | `true`      | `true`: ocurre todo en absoluto: el dragón, su barra, los cristales, la fuente sobre la que se alza y la reaparición que un jugador iniciaría con cristales del End. Pertenece al grupo `structures`. `false`: no ocurre nada de eso |

`dragonFight` pertenece al grupo `structures` y decide si ocurre todo en absoluto: el dragón, su barra, los cristales, la fuente sobre la que se alza y la reaparición que un jugador iniciaría con cristales del End. Un End vacío lo omite salvo que un pack lo pida, y un End normal lo tiene salvo que un pack diga lo contrario, de modo que merece la pena configurar `dragonFight` en un sentido u otro.

### Terreno

*qué hace cada grupo*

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

| Ajuste                          | Tipo                    | Por defecto                      | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------------------------- | ----------------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `worldType`                     | cadena                  | vacío                            | El tipo de mundo con el que se crea cada mundo nuevo, sea cual sea el elegido en la pantalla donde se creó: `default`, `largebiomes`, `amplified`, `customized`, o uno que añada un mod. Un servidor dedicado lo escribe en `server.properties` como `level-type` antes de que carguen los mundos, salvo que `level-type` ya nombre uno de los `worldTypeExceptions`. Vacío deja la elección a quien crea el mundo |
| `worldTypeExceptions`           | lista de tipos de mundo | `flat`, `debug_all_block_states` | Las opciones que `worldType` deja en pie                                                                                                                                                                                                                                                                                                                                                                           |
| `worldSeed`                     | cadena                  | vacío                            | La semilla con la que se crea cada mundo nuevo, escrita como se tecleará: un número se usa tal cual, y cualquier otra cosa se convierte en uno como hace el juego. Un servidor dedicado la escribe en `server.properties` como `level-seed` antes de que carguen los mundos                                                                                                                                        |
| `terrainWorldTypes`             | lista de tipos de mundo | ninguno                          | A qué tipos de mundo se aplican en absoluto los ajustes de terreno. Vacío significa todos                                                                                                                                                                                                                                                                                                                          |
| `terrainWorldTypesAreBlacklist` | booleano                | `false`                          | `true`: los tipos de mundo listados son los que se dejan como están. `false`: solo se aplica a los tipos de mundo listados                                                                                                                                                                                                                                                                                         |

`worldType` decide qué clase de mundo es un mundo nuevo, sea cual sea el elegido en la pantalla donde se creó, `default`, `largebiomes`, `amplified`, `customized`, o uno que añada un mod como `biomesop` o `realistic`. Un pack construido en torno a un tipo de mundo lo nombra aquí y todo mundo nuevo se crea así. Vacío, el valor por defecto, deja la elección a quien crea el mundo. Un mundo que ya existe conserva el tipo con el que se creó, y un nombre que nada aporta se anota en el registro y se ignora. `worldTypeExceptions` nombra las opciones que se dejan en pie, plano y el mundo de depuración para empezar, ya que un pack que quiere un solo tipo de mundo rara vez pretende quitarle el superplano a quien está haciendo pruebas, y a quien crea un mundo se le avisa en el chat, una sola vez al entrar, de que el pack eligió su tipo. Ese mensaje lo decide el archivo de configuración con `tellWorldType`, no un pack, de modo que quien juega puede desactivarlo para sí mismo y ningún pack puede volver a activarlo. Los ajustes con los que se creó el mundo se descartan cuando se cambia el tipo, ya que se escribieron para el tipo que se eligió.

`worldSeed` decide la semilla con la que se crea cada mundo nuevo, sea lo que sea lo que se tecleó en la pantalla donde se creó. Se escribe de la misma manera que se teclearía: un número se usa tal cual, y cualquier otra cosa se convierte en un número como hace el juego con una palabra, de modo que `Hollow Ridge` y `-4172144997902289642` están permitidos y dan siempre el mismo mundo. Vacío, el valor por defecto, deja la elección a quien crea el mundo. Un mundo que ya existe conserva la semilla con la que se creó, así que esto solo decide qué recibe uno nuevo. Un pack construido en torno a un mapa nombra aquí su semilla y todo mundo creado con ese pack es ese mapa.

`generatorOptions` da forma al propio Overworld, nivel del mar, océanos de lava y cada ruido del terreno, en el mismo formato que escribe el tipo de mundo personalizado. Se aplica a un mundo al crearlo y nunca después, de modo que un mundo que ya existe se queda exactamente como estaba. Un mundo que ya lleva opciones propias las conserva, y el registro nombra la cadena que usó. Un servidor dedicado las escribe en `server.properties` como `generator-settings` antes de que carguen los mundos.

Un tipo de mundo que lleva sus propios ajustes y nunca mira los del mundo, como el tipo realistic de Quark, recibe los ajustes del pack fusionados con los suyos, de modo que la forma para la que se construyó se mantiene salvo que un pack pida otra cosa.

`terrainWorldTypes` nombra los tipos de mundo a los que se aplican los ajustes en absoluto, `default`, `customized`, `biomesop`, `realistic` y así sucesivamente, y `terrainWorldTypesAreBlacklist` lo convierte en la lista de los que se dejan como están. Vacío, que es el valor por defecto, significa todos los tipos de mundo. Un pack que da forma al mundo ordinario pero quiere que el tipo de mundo de un mod quede exactamente como ese mod lo hizo lo nombra aquí y listo: no se fusiona nada, no se entrega nada y la pantalla de personalización del propio mod sigue abierta. Los nombres se comparan con el tipo de mundo con el que se creó un mundo, de modo que nombrar uno que nada de aquí proporciona simplemente nunca coincide y no cuesta nada.

Todo lo que sigue sobre Biomes O' Plenty solo ocurre cuando ese mod está instalado, ya que el trabajo lo hace una compatibilidad que solo se carga cuando está presente. Sin él no hay tipo de mundo `biomesop` que elegir, y un pack que nombra uno se queda con el tipo de mundo con el que realmente se creó el mundo.

En un mundo de Biomes O' Plenty, los mismos ajustes se convierten en las palabras que lee ese mod, de modo que un pack no necesita una segunda copia. `biomeSize` se convierte en uno de sus cinco tamaños, los ajustes de ruido y escala pasan tal cual, y todo lo que nunca lee se omite con una línea en el registro que lo indica. Ese mod lee mucho menos que el tipo de mundo personalizado, y nunca lee del todo el nivel del mar, las cuevas, los lagos ni los interruptores de estructuras de sus ajustes, así que se le entregan directamente, y un pack los configura igual que lo haría para cualquier otro mundo.

Hay dos cosas que decide por sí mismo. Los ríos salen de sus propias capas y no tienen ajuste, así que `riverSize` no significa nada ahí. Y dónde están realmente los océanos, las montañas y las regiones también lo deciden sus capas, alcanzables solo mediante `landScheme`, `tempScheme`, `rainScheme` y `biomeSize`, de modo que un pack da forma a ese mundo en los términos de ese mod y no en los del tipo de mundo personalizado. Un mundo de un solo bioma sigue pudiendo crearlo un pack: bloquea todos los biomas y nombra el que quieras como `default` de la plantilla, lo que funciona igual en su tipo de mundo que en cualquier otro.

Todo lo demás que hace un pack, bloquear biomas y minerales, sustituir bloques, lecho de roca plano, colocación de estructuras, su propia generación de mundo, nunca pasó por esa cadena, y funciona igual en cualquier tipo de mundo.

#### Las claves de generatorOptions

*cada clave con su valor por defecto*

`generatorOptions` para el Overworld es un objeto JSON escrito como cadena con las comillas escapadas. Una clave que omite conserva el valor por defecto indicado aquí. Se aplica al tipo de terreno `overworld` de una dimensión y al tipo de mundo `customized`; un preset de mundo superplano conserva su propio formato, que esta tabla no cubre.

```json
{
  "settings": {
    "worldType": "customized",
    "generatorOptions": "{\"seaLevel\":40,\"oceanFluid\":\"mypack:molten_ruby\"}"
  }
}
```

Las mismas claves escritas como JSON normal, cada una con su valor por defecto:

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

| Clave                     | Tipo     | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------------- | -------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `coordinateScale`         | decimal  | `684.412`   | Escala horizontal del ruido principal del terreno                                                                                                                                                                                                                                                                                                                                                      |
| `heightScale`             | decimal  | `684.412`   | Escala vertical del ruido principal del terreno                                                                                                                                                                                                                                                                                                                                                        |
| `upperLimitScale`         | decimal  | `512.0`     | Escala del ruido que limita el terreno por arriba                                                                                                                                                                                                                                                                                                                                                      |
| `lowerLimitScale`         | decimal  | `512.0`     | Escala del ruido que limita el terreno por abajo                                                                                                                                                                                                                                                                                                                                                       |
| `depthNoiseScaleX`        | decimal  | `200.0`     | Escala del ruido de profundidad en x                                                                                                                                                                                                                                                                                                                                                                   |
| `depthNoiseScaleZ`        | decimal  | `200.0`     | Escala del ruido de profundidad en z                                                                                                                                                                                                                                                                                                                                                                   |
| `depthNoiseScaleExponent` | decimal  | `0.5`       | No tiene efecto: el ruido de profundidad del juego lo ignora, así que cambiarlo no cambia nada. Se conserva para que una cadena de mundo personalizada que lo lleve se lea tal como está escrita                                                                                                                                                                                                       |
| `mainNoiseScaleX`         | decimal  | `80.0`      | Cuánto se estira el ruido principal en x                                                                                                                                                                                                                                                                                                                                                               |
| `mainNoiseScaleY`         | decimal  | `160.0`     | Cuánto se estira el ruido principal en y                                                                                                                                                                                                                                                                                                                                                               |
| `mainNoiseScaleZ`         | decimal  | `80.0`      | Cuánto se estira el ruido principal en z                                                                                                                                                                                                                                                                                                                                                               |
| `baseSize`                | decimal  | `8.5`       | Altura base del terreno                                                                                                                                                                                                                                                                                                                                                                                |
| `stretchY`                | decimal  | `12.0`      | Cuánto se estira el terreno en vertical                                                                                                                                                                                                                                                                                                                                                                |
| `seaLevel`                | entero   | `63`        | La altura Y hasta la que se llenan los océanos                                                                                                                                                                                                                                                                                                                                                         |
| `useLavaOceans`           | booleano | `false`     | `true`: llena los océanos de lava en lugar de agua. `false`: los océanos se llenan de agua                                                                                                                                                                                                                                                                                                             |
| `oceanFluid`              | texto    | vacío       | El fluido del que se hacen los océanos, los ríos y el relleno bajo el nivel del mar: cualquier id de fluido, como `minecraft:lava` o un fluido de un pack como `mypack:molten_ruby`; necesita un bloque de fluido. Vacío usa agua, o lava si `useLavaOceans` es true; esta clave tiene prioridad sobre `useLavaOceans`. Un fluido que no está cargado se anota en el registro y decide `useLavaOceans` |
| `useWaterLakes`           | booleano | `true`      | `true`: se generan lagos de agua. `false`: no se generan                                                                                                                                                                                                                                                                                                                                               |
| `waterLakeChance`         | entero   | `4`         | Probabilidad de lagos de agua, uno entre tantos; más alto es más raro                                                                                                                                                                                                                                                                                                                                  |
| `useLavaLakes`            | booleano | `true`      | `true`: se generan lagos de lava. `false`: no se generan                                                                                                                                                                                                                                                                                                                                               |
| `lavaLakeChance`          | entero   | `80`        | Probabilidad de lagos de lava, uno entre tantos; más alto es más raro                                                                                                                                                                                                                                                                                                                                  |
| `useCaves`                | booleano | `true`      | `true`: se generan cuevas. `false`: no se generan                                                                                                                                                                                                                                                                                                                                                      |
| `useRavines`              | booleano | `true`      | `true`: se generan barrancos. `false`: no se generan                                                                                                                                                                                                                                                                                                                                                   |
| `useDungeons`             | booleano | `true`      | `true`: se generan mazmorras. `false`: no se generan                                                                                                                                                                                                                                                                                                                                                   |
| `dungeonChance`           | entero   | `8`         | Intentos de mazmorra por chunk                                                                                                                                                                                                                                                                                                                                                                         |
| `useStrongholds`          | booleano | `true`      | `true`: se generan fortalezas. `false`: no se generan                                                                                                                                                                                                                                                                                                                                                  |
| `useVillages`             | booleano | `true`      | `true`: se generan aldeas. `false`: no se generan                                                                                                                                                                                                                                                                                                                                                      |
| `useMineShafts`           | booleano | `true`      | `true`: se generan minas abandonadas. `false`: no se generan                                                                                                                                                                                                                                                                                                                                           |
| `useTemples`              | booleano | `true`      | `true`: se generan templos, iglús y chozas de bruja. `false`: no se generan                                                                                                                                                                                                                                                                                                                            |
| `useMonuments`            | booleano | `true`      | `true`: se generan monumentos oceánicos. `false`: no se generan                                                                                                                                                                                                                                                                                                                                        |
| `useMansions`             | booleano | `true`      | `true`: se generan mansiones del bosque. `false`: no se generan                                                                                                                                                                                                                                                                                                                                        |
| `biomeDepthWeight`        | decimal  | `1.0`       | Peso de la altura base propia de cada bioma                                                                                                                                                                                                                                                                                                                                                            |
| `biomeDepthOffset`        | decimal  | `0.0`       | Desplazamiento que se suma a la altura base de cada bioma                                                                                                                                                                                                                                                                                                                                              |
| `biomeScaleWeight`        | decimal  | `1.0`       | Peso de la variación de altura propia de cada bioma                                                                                                                                                                                                                                                                                                                                                    |
| `biomeScaleOffset`        | decimal  | `0.0`       | Desplazamiento que se suma a la variación de altura de cada bioma                                                                                                                                                                                                                                                                                                                                      |
| `fixedBiome`              | entero   | `-1`        | El ID numérico de bioma que recibe cada columna; -1 significa ninguno                                                                                                                                                                                                                                                                                                                                  |
| `biomeSize`               | entero   | `4`         | Tamaño de los biomas en pasos de zoom, 4 normalmente y 6 en biomas grandes                                                                                                                                                                                                                                                                                                                             |
| `riverSize`               | entero   | `4`         | Tamaño de los ríos en pasos de zoom                                                                                                                                                                                                                                                                                                                                                                    |
| `dirtSize`                | entero   | `33`        | Tierra: tamaño de la veta en bloques                                                                                                                                                                                                                                                                                                                                                                   |
| `dirtCount`               | entero   | `10`        | Tierra: vetas por chunk                                                                                                                                                                                                                                                                                                                                                                                |
| `dirtMinHeight`           | entero   | `0`         | Tierra: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                                |
| `dirtMaxHeight`           | entero   | `256`       | Tierra: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                                |
| `gravelSize`              | entero   | `33`        | Grava: tamaño de la veta en bloques                                                                                                                                                                                                                                                                                                                                                                    |
| `gravelCount`             | entero   | `8`         | Grava: vetas por chunk                                                                                                                                                                                                                                                                                                                                                                                 |
| `gravelMinHeight`         | entero   | `0`         | Grava: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                                 |
| `gravelMaxHeight`         | entero   | `256`       | Grava: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                                 |
| `graniteSize`             | entero   | `33`        | Granito: tamaño de la veta en bloques                                                                                                                                                                                                                                                                                                                                                                  |
| `graniteCount`            | entero   | `10`        | Granito: vetas por chunk                                                                                                                                                                                                                                                                                                                                                                               |
| `graniteMinHeight`        | entero   | `0`         | Granito: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                               |
| `graniteMaxHeight`        | entero   | `80`        | Granito: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                               |
| `dioriteSize`             | entero   | `33`        | Diorita: tamaño de la veta en bloques                                                                                                                                                                                                                                                                                                                                                                  |
| `dioriteCount`            | entero   | `10`        | Diorita: vetas por chunk                                                                                                                                                                                                                                                                                                                                                                               |
| `dioriteMinHeight`        | entero   | `0`         | Diorita: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                               |
| `dioriteMaxHeight`        | entero   | `80`        | Diorita: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                               |
| `andesiteSize`            | entero   | `33`        | Andesita: tamaño de la veta en bloques                                                                                                                                                                                                                                                                                                                                                                 |
| `andesiteCount`           | entero   | `10`        | Andesita: vetas por chunk                                                                                                                                                                                                                                                                                                                                                                              |
| `andesiteMinHeight`       | entero   | `0`         | Andesita: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                              |
| `andesiteMaxHeight`       | entero   | `80`        | Andesita: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                              |
| `coalSize`                | entero   | `17`        | Carbón: tamaño de la veta en bloques                                                                                                                                                                                                                                                                                                                                                                   |
| `coalCount`               | entero   | `20`        | Carbón: vetas por chunk                                                                                                                                                                                                                                                                                                                                                                                |
| `coalMinHeight`           | entero   | `0`         | Carbón: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                                |
| `coalMaxHeight`           | entero   | `128`       | Carbón: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                                |
| `ironSize`                | entero   | `9`         | Hierro: tamaño de la veta en bloques                                                                                                                                                                                                                                                                                                                                                                   |
| `ironCount`               | entero   | `20`        | Hierro: vetas por chunk                                                                                                                                                                                                                                                                                                                                                                                |
| `ironMinHeight`           | entero   | `0`         | Hierro: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                                |
| `ironMaxHeight`           | entero   | `64`        | Hierro: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                                |
| `goldSize`                | entero   | `9`         | Oro: tamaño de la veta en bloques                                                                                                                                                                                                                                                                                                                                                                      |
| `goldCount`               | entero   | `2`         | Oro: vetas por chunk                                                                                                                                                                                                                                                                                                                                                                                   |
| `goldMinHeight`           | entero   | `0`         | Oro: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                                   |
| `goldMaxHeight`           | entero   | `32`        | Oro: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                                   |
| `redstoneSize`            | entero   | `8`         | Redstone: tamaño de la veta en bloques                                                                                                                                                                                                                                                                                                                                                                 |
| `redstoneCount`           | entero   | `8`         | Redstone: vetas por chunk                                                                                                                                                                                                                                                                                                                                                                              |
| `redstoneMinHeight`       | entero   | `0`         | Redstone: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                              |
| `redstoneMaxHeight`       | entero   | `16`        | Redstone: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                              |
| `diamondSize`             | entero   | `8`         | Diamante: tamaño de la veta en bloques                                                                                                                                                                                                                                                                                                                                                                 |
| `diamondCount`            | entero   | `1`         | Diamante: vetas por chunk                                                                                                                                                                                                                                                                                                                                                                              |
| `diamondMinHeight`        | entero   | `0`         | Diamante: altura Y mínima                                                                                                                                                                                                                                                                                                                                                                              |
| `diamondMaxHeight`        | entero   | `16`        | Diamante: altura Y máxima                                                                                                                                                                                                                                                                                                                                                                              |
| `lapisSize`               | entero   | `7`         | Lapislázuli: tamaño de la veta en bloques                                                                                                                                                                                                                                                                                                                                                              |
| `lapisCount`              | entero   | `1`         | Lapislázuli: vetas por chunk                                                                                                                                                                                                                                                                                                                                                                           |
| `lapisCenterHeight`       | entero   | `16`        | La altura Y en la que se centran las vetas de lapislázuli                                                                                                                                                                                                                                                                                                                                              |
| `lapisSpread`             | entero   | `16`        | Cuánto se dispersan las vetas de lapislázuli por encima y por debajo del centro                                                                                                                                                                                                                                                                                                                        |

### Servidor

*qué hace cada grupo*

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

`control.server` decide este grupo: las líneas de `server.properties` que un pack puede fijar, con el modo de juego, la dificultad y los comandos en un mundo abierto a LAN. En un servidor dedicado, cada valor que un pack fija aquí se escribe en `server.properties` al arrancar el servidor, de modo que el archivo indica lo que está en vigor, y los que el servidor ya ha leído también se fijan en él. Un mundo de un jugador toma lo que tiene un servidor integrado, como indica cada fila. Vacío, o `-1` en un número, deja el valor del propio servidor, y con `control.server` en `off` cada línea se queda como la tiene el servidor.

| Ajuste                 | Tipo                                                          | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ---------------------- | ------------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `worldGameMode`        | `survival`, `hardcore`, `creative`, `adventure` o `spectator` | vacío       | El modo en el que se inicia cada mundo nuevo, aplicado al crearlo, solo en un jugador. Un servidor dedicado pone cada mundo en el modo de su `server.properties` en cada arranque, así que allí el modo del pack se escribe en `server.properties` (`gamemode` y `hardcore`) antes de que carguen los mundos. `hardcore` es supervivencia más la marca de hardcore de todo el guardado, y `creative` también activa los trucos |
| `worldLanCommands`     | booleano                                                      | `true`      | `true`: un jugador que abre un mundo de un jugador a LAN puede activar los comandos para todos los que se unan. `false`: atenúa el botón Permitir trucos de la pantalla Abrir a LAN y lo mantiene en `false`, y el mundo se abre sin comandos se pidan como se pidan, `/publish` incluido                                                                                                                                      |
| `worldDifficulty`      | lista                                                         | ninguno     | Bloquea la dificultad en `peaceful`, `easy`, `normal` o `hard`. Una dificultad sola cubre todas las dimensiones, y una línea `dimension=difficulty` la sobrescribe para esa dimensión. Un servidor dedicado escribe la dificultad del Overworld en `server.properties` como `difficulty`                                                                                                                                       |
| `worldForceGameMode`   | booleano                                                      | vacío       | `true`: un jugador que se une vuelve a ponerse en el modo de juego del servidor cada vez, la línea `force-gamemode`. Un mundo de un jugador abierto a LAN también lo toma. `false`: un jugador que se une no vuelve a ponerse en el modo de juego del servidor                                                                                                                                                                 |
| `worldPvp`             | booleano                                                      | vacío       | `true`: los jugadores pueden hacerse daño entre sí, la línea `pvp`. Un mundo de un jugador también la toma. `false`: no pueden hacerse daño                                                                                                                                                                                                                                                                                    |
| `worldFlight`          | booleano                                                      | vacío       | `true`: a un jugador que vuela en supervivencia se le deja en paz en lugar de expulsarlo, la línea `allow-flight`. Un mundo de un jugador también lo toma. `false`: a un jugador que vuela en supervivencia se le expulsa                                                                                                                                                                                                      |
| `worldSpawnProtection` | entero, -1 o más                                              | `-1`        | Cuántos bloques alrededor del punto de aparición solo pueden construir los operadores, la línea `spawn-protection`, 0 para ninguno. Solo un servidor dedicado protege su punto de aparición                                                                                                                                                                                                                                    |
| `worldNether`          | booleano                                                      | vacío       | `true`: se puede entrar en el Nether, la línea `allow-nether`. `false`: lo cierra también en un mundo de un jugador                                                                                                                                                                                                                                                                                                            |
| `worldCommandBlocks`   | booleano                                                      | vacío       | `true`: los bloques de comandos se ejecutan, la línea `enable-command-block`. Un mundo de un jugador ya los ejecuta, y `false` los desactiva también ahí                                                                                                                                                                                                                                                                       |
| `worldIdleTimeout`     | entero, -1 o más                                              | `-1`        | Cuántos minutos puede estar inactivo un jugador antes de ser expulsado, la línea `player-idle-timeout`, 0 para nunca. Un mundo de un jugador también lo toma                                                                                                                                                                                                                                                                   |
| `worldMotd`            | texto                                                         | vacío       | La línea que se muestra bajo el nombre del servidor en la lista de servidores, la línea `motd`. Un mundo de un jugador abierto a LAN la muestra en lugar del propietario y el nombre del mundo                                                                                                                                                                                                                                 |
| `worldMaxSize`         | entero, de -1 a 29999984                                      | `-1`        | Lo más lejos, en bloques desde el centro, que puede llegar un borde de mundo, la línea `max-world-size`. Un mundo de un jugador también lo toma                                                                                                                                                                                                                                                                                |
| `worldStructures`      | booleano                                                      | vacío       | `true`: un mundo nuevo genera estructuras, la línea `generate-structures` y la opción Generar estructuras de la pantalla de mundo. Solo se aplica a un mundo al crearse. `false`: un mundo nuevo no genera estructuras                                                                                                                                                                                                         |
| `worldSpawnMonsters`   | booleano                                                      | vacío       | `true`: aparecen mobs hostiles, la línea `spawn-monsters`. `false`: los detiene también en un mundo de un jugador                                                                                                                                                                                                                                                                                                              |
| `worldSpawnAnimals`    | booleano                                                      | vacío       | `true`: aparecen animales, la línea `spawn-animals`. `false`: los detiene también en un mundo de un jugador                                                                                                                                                                                                                                                                                                                    |
| `worldSpawnNpcs`       | booleano                                                      | vacío       | `true`: aparecen aldeanos, la línea `spawn-npcs`. `false`: los detiene también en un mundo de un jugador                                                                                                                                                                                                                                                                                                                       |
| `worldViewDistance`    | entero, de -1 a 32                                            | `-1`        | A cuántos chunks de distancia envía un servidor dedicado el mundo a cada jugador, la línea `view-distance`. Un mundo de un jugador sigue en su lugar la distancia de renderizado                                                                                                                                                                                                                                               |
| `worldBuildHeight`     | entero, de -1 a 256                                           | `-1`        | La y más alta a la que se puede colocar un bloque, la línea `max-build-height`, redondeada a un múltiplo de 16 entre 64 y 256. Un mundo de un jugador también lo toma                                                                                                                                                                                                                                                          |

**`worldGameMode`** (grupo `server`): `survival`, `hardcore`, `creative`, `adventure` o `spectator`. Se aplica solo al crear el mundo; los mundos existentes no se tocan, y cambiar el modo más tarde se deja como está. `hardcore` es supervivencia más la marca de hardcore de todo el guardado de vanilla; `creative` también activa los trucos, como haría la casilla de la pantalla de creación. La pantalla de creación se abre con el modo (y la semilla del pack) preseleccionados; un jugador puede cambiarlo ahí, pero el pack lo vuelve a fijar al crear. `adventure` y `spectator` no se ofrecen en esa pantalla y se aplican al crear el mundo.

**`worldLanCommands`** (grupo `server`): `true` (valor por defecto) deja la pantalla Abrir a red local como la tiene vanilla. `false` atenúa su botón Permitir trucos y lo mantiene desactivado, de modo que un jugador que abre el mundo a LAN no puede dar comandos a todos los que se unan. El mundo se abre también sin comandos en el lado del servidor, lo pida quien lo pida, `/publish` incluido. Solo rige la apertura a LAN; un servidor dedicado no se ve afectado.

**`worldDifficulty`** (grupo `server`): `peaceful`, `easy`, `normal` o `hard`. Un valor solo cubre todas las dimensiones; las líneas `dimension=difficulty` (`-1=hard`) sobrescriben por dimensión. El bloqueo se mantiene frente al menú de pausa. Vacío (valor por defecto) deja la dificultad al jugador.

### Registro

*qué hace cada grupo*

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

| Ajuste                 | Tipo     | Por defecto | Qué hace                                                                                                                              |
| ---------------------- | -------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `logBlockedOres`       | booleano | `true`      | `true`: registra la primera vez que se rechaza cada mod y tipo de mineral. `false`: no se registra nada                               |
| `logBlockedBiomes`     | booleano | `true`      | `true`: registra un recuento por mod de qué biomas se bloquearon. `false`: no se registra nada                                        |
| `logBlockedGenerators` | booleano | `true`      | `true`: registra la primera vez que se bloquea cada mod y generador. `false`: no se registra nada                                     |
| `logBlockedRecipes`    | booleano | `true`      | `true`: registra un recuento por mod de lo que se bloqueó. `false`: no se registra nada                                               |
| `logBlockReplacements` | booleano | `true`      | `true`: registra la primera vez que se hace cada sustitución, y un total cuando un mundo se pone al día. `false`: no se registra nada |

`logBlockedOres`, `logBlockedBiomes`, `logBlockedRecipes` y `logBlockReplacements` registran cada uno la primera vez que se rechaza algo, de modo que puedes ver lo que una regla de bloqueo realmente atrapó en lugar de adivinarlo por lo que falta. Son lo primero que hay que activar cuando una regla parece no hacer nada, o hacer demasiado.

Se avisa a los operadores en el chat cuando un pack registra errores. La configuración del mod puede hacer que también se les avise de las advertencias:

| Opción            | Categoría | Por defecto | Qué hace                                                                                                                                                                             |
| ----------------- | --------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `tellOpsWarnings` | `packs`   | `false`     | `true`: también se avisa una vez a los operadores de qué packs registraron advertencias, al entrar o en cuanto se registra la advertencia. `false`: solo se les avisa de los errores |

### Recetas

*qué hace cada grupo*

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

| Ajuste                | Tipo                        | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                             |
| --------------------- | --------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `blockRecipes`        | booleano                    | `false`     | `true`: elimina todas las recetas de fabricación salvo las de los mods de `recipeWhitelist`. La lista blanca solo contiene `minecraft` por defecto, así que las recetas de vanilla se quedan y las de cualquier otro mod se van; lista el espacio de nombres de tu propio pack para conservar sus recetas. Las adiciones de CraftTweaker y GroovyScript sobreviven siempre. `false`: las recetas de fabricación se quedan como están |
| `recipeWhitelist`     | lista de ids de mod         | `minecraft` | Los mods cuyas recetas de fabricación sobreviven                                                                                                                                                                                                                                                                                                                                                                                     |
| `blockedRecipeMods`   | lista de ids de mod         | ninguno     | Mods cuyas recetas de fabricación se eliminan de plano, diga lo que diga la lista blanca                                                                                                                                                                                                                                                                                                                                             |
| `blockFurnaceRecipes` | booleano                    | `false`     | `true`: lo mismo para las recetas de horno, leyendo el mod a partir del ítem producido. `false`: no se elimina ninguna receta de horno                                                                                                                                                                                                                                                                                               |
| `furnaceWhitelist`    | lista de ids de mod         | `minecraft` | Los mods cuyas recetas de horno sobreviven                                                                                                                                                                                                                                                                                                                                                                                           |
| `blockedFurnaceMods`  | lista de ids de mod         | ninguno     | Mods cuyas recetas de horno se eliminan de plano                                                                                                                                                                                                                                                                                                                                                                                     |
| `recipeMatch`         | `recipe`, `output` o `both` | `recipe`    | De dónde se lee el id del mod cuando se bloquean recetas de fabricación: el nombre de la propia receta, el ítem que fabrica, o cualquiera de los dos, que bloquea cuando coincide cualquiera y exime cuando cualquiera está en la lista blanca                                                                                                                                                                                       |

`blockRecipes` y `blockFurnaceRecipes` eliminan todo salvo los mods de sus listas blancas. Ambas listas blancas solo contienen `minecraft` por defecto, así que las recetas de vanilla se quedan y las de cualquier otro mod se van; lista el espacio de nombres de tu propio pack para conservar sus recetas. Las adiciones de CraftTweaker y GroovyScript sobreviven siempre, diga lo que diga la lista blanca. Las listas blancas son `recipeWhitelist` y `furnaceWhitelist`; `blockedRecipeMods` y `blockedFurnaceMods` van en sentido contrario y eliminan las recetas de un mod nombrado diga lo que diga la lista blanca. `recipeMatch` decide de dónde se lee el id del mod cuando se bloquean recetas de fabricación: `recipe`, el valor por defecto, usa el nombre de la propia receta, `output` usa el ítem que fabrica, y `both` bloquea cuando coincide cualquiera y exime cuando cualquiera está en la lista blanca.

#### Recargar recetas

*qué hace cada grupo*

Las recetas se leen normalmente una vez, al inicio. Un ajuste de la configuración del mod permite que `/rdplserver reload` las vuelva a ejecutar:

| Opción    | Categoría | Por defecto | Qué hace                                                                                                                                                                                                                                                     |
| --------- | --------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `recipes` | `reload`  | `false`     | `true`: `/rdplserver reload` también vuelve a ejecutar los cambios de recetas de fabricación, de horno y de diccionario de minerales. Las recetas que añadió otro mod o script no se tocan. `false`: hace falta un reinicio para cualquiera de estos cambios |

Un archivo que reemplaza una receta completa sigue necesitando un reinicio, y el log lo nombra. Los jugadores deben volver a entrar para ver las recetas cambiadas en el libro de recetas y en JEI.

Algunas otras cosas también esperan a un reinicio: un tipo de entidad con un `kind`, y una definición de bloque u objeto con un `container`. El log nombra cada una que se añadió, cambió o quitó. Los generadores se vuelven a ejecutar justo después de escanear los packs, y los jugadores de un servidor que tienen el mod actualizan su propio lado por sí mismos. Con `vanillaClients` activado, no lo hacen.

---

[Contenido](../../HOWTO.md#español) · [← Anterior](09-control-1.md) · [Siguiente →](10-other-mods.md)
