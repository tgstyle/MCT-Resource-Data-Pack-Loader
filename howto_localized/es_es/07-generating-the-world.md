[Contenido](../../HOWTO.md#español) · [← Anterior](06-the-world.md) · [Siguiente →](08-game-modes.md)

# Generación del mundo

## Entradas de worldgen

*generación del mundo*

`<namespace>/worldgen/*.json`

La ruta del archivo da nombre a la entrada, y las formas `belt`, `field` y `vein` siembran su ruido a partir de ella, de modo que renombrar un archivo cambia lo que genera.

Describe algo que se genera. Cada entrada es una **forma** colocada mediante una **dispersión**, filtrada por dónde se le permite estar.

```json
{
  "block": "mypack:ruby_ore",
  "blocks": [
    { "block": "mypack:ruby_ore", "weight": 80 },
    { "block": "minecraft:magenta_wool", "weight": 20 }
  ],
  "size": 8,
  "attempts": 12,
  "replace": ["minecraft:stone"],
  "adjacent": ["minecraft:air"],
  "minHeight": 8,
  "maxHeight": 48,
  "dimensions": ["minecraft:overworld"],
  "dimensionsAreBlacklist": false,
  "biomes": ["minecraft:windswept_hills"],
  "biomeTypes": ["mountain"],
  "biomesAreBlacklist": false,
  "minTemperature": -100.0,
  "maxTemperature": 100.0,
  "minRainfall": -100.0,
  "maxRainfall": 100.0,
  "minDistanceFromSpawn": 0,
  "sparse": false,
  "retrogen": false,
  "retrogenKey": "ruby_v1",
  "caveRegions": ["dripstone"],
  "snap": "floor",
  "snapDepth": 0,
  "indicators": ["mypack:iron_rock=3", "minecraft:gravel=1", "empty=4"],
  "indicatorCount": { "min": 1, "max": 3 },
  "indicatorSpread": 2,
  "then": ["mypack:quartz_halo=2", "empty=1", { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }],
  "thenCount": 1,
  "thenSpread": 6,
  "thenDepth": { "min": -8, "max": -2 },
  "prospectAs": "Ruby",
  "requires": ["quark"],
  "shape": { "type": "cluster" },
  "spread": { "type": "even" }
}
```

Solo `block` es obligatorio; todo lo demás puede omitirse y toma su valor por defecto. `blocks` sustituye a `block` cuando uno no basta y tiene su propio ejemplo más abajo.

### Qué coloca

*entradas de worldgen*

| Clave      | Obligatorio | Valor                                | Por defecto             | Qué hace                                                                                                 |
| ---------- | ----------- | ------------------------------------ | ----------------------- | -------------------------------------------------------------------------------------------------------- |
| `block`    | sí          | nombre de bloque                     |                         | Lo que se coloca                                                                                         |
| `blocks`   | no          | lista de objetos                     | ninguno                 | Una lista con pesos, que se usa en lugar de un solo bloque. Véase más abajo                              |
| `size`     | no          | entero o rango                       | `8`                     | Cuántos bloques coloca un intento, o cómo de grande es una forma con radio                               |
| `attempts` | no          | entero o rango                       | `8`                     | Cuántas veces lo intenta por chunk                                                                       |
| `replace`  | no          | lista de nombres de bloque u objetos | `["minecraft:stone"]`   | Lo que puede sustituir. Véase más abajo                                                                  |
| `adjacent` | no          | lista de nombres de bloque u objetos | ninguno                 | Solo coloca donde uno de estos esté entre los 26 bloques que tocan el punto. Mismas formas que `replace` |
| `sparse`   | no          | booleano                             | `false`                 | `true`: dispersa los bloques en lugar de apretarlos juntos. `false`: los aprieta juntos                  |
| `shape`    | no          | objeto                               | `{ "type": "cluster" }` | La forma que adopta. Consulta [Formas](#formas)                                                          |
| `spread`   | no          | objeto                               | `{ "type": "even" }`    | Dónde se coloca. Consulta [Dispersiones](#dispersiones)                                                  |

### Dónde puede generarse

*entradas de worldgen*

| Clave                    | Obligatorio | Valor                      | Por defecto           | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------------------ | ----------- | -------------------------- | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`              | no          | entero                     | `0`                   | La y más baja en la que colocará                                                                                                                                                                                                                                                                                                                                                                           |
| `maxHeight`              | no          | entero                     | `64`                  | La y más alta en la que colocará                                                                                                                                                                                                                                                                                                                                                                           |
| `dimensions`             | no          | lista de ids de dimensión  | todas las dimensiones | En qué dimensiones se ejecuta                                                                                                                                                                                                                                                                                                                                                                              |
| `dimensionsAreBlacklist` | no          | booleano                   | `false`               | `true`: las dimensiones listadas son las que hay que evitar. `false`: solo se ejecuta en ellas                                                                                                                                                                                                                                                                                                             |
| `biomes`                 | no          | lista de nombres de bioma  | todos los biomas      | En qué biomas se ejecuta. Un nombre sin espacio de nombres se lee primero en el del pack y luego como `minecraft`                                                                                                                                                                                                                                                                                          |
| `biomeTypes`             | no          | lista de tipos de bioma    | ninguno               | Biomas por palabra de tipo, como `forest` o `nether`                                                                                                                                                                                                                                                                                                                                                       |
| `biomesAreBlacklist`     | no          | booleano                   | `false`               | `true`: los biomas y tipos de bioma listados son los que hay que evitar. `false`: solo se ejecuta en ellos                                                                                                                                                                                                                                                                                                 |
| `minTemperature`         | no          | decimal                    | `-100.0`              | El bioma más frío en el que se generará                                                                                                                                                                                                                                                                                                                                                                    |
| `maxTemperature`         | no          | decimal                    | `100.0`               | El bioma más cálido en el que se generará                                                                                                                                                                                                                                                                                                                                                                  |
| `minRainfall`            | no          | decimal                    | `-100.0`              | El bioma más seco en el que se generará                                                                                                                                                                                                                                                                                                                                                                    |
| `maxRainfall`            | no          | decimal                    | `100.0`               | El bioma más húmedo en el que se generará                                                                                                                                                                                                                                                                                                                                                                  |
| `minDistanceFromSpawn`   | no          | entero, bloques            | `0`                   | A qué distancia del punto de aparición del mundo empieza a generarse                                                                                                                                                                                                                                                                                                                                       |
| `caveRegions`            | no          | lista de nombres de región | ninguno               | Solo se genera dentro de estas [regiones de cuevas](06-the-world.md#regiones-de-cuevas)                                                                                                                                                                                                                                                                                                                    |
| `snap`                   | no          | `floor` o `ceiling`        | ninguno               | Antes mueve cada intento en vertical hasta el suelo o techo de cueva más cercano                                                                                                                                                                                                                                                                                                                           |
| `snapDepth`              | no          | entero                     | `0`                   | Cuánto más allá de la superficie se mueve `snap`, hacia abajo desde un suelo y hacia arriba desde un techo. `0` se queda en el espacio abierto contra la superficie, `1` es el propio bloque de la superficie, `2` el que hay detrás. Lo que puede sobrescribir sigue rigiéndose por `replace`, así que esta es la forma de que un pack coloque un bloque en bandas justo bajo el suelo en lugar de encima |

### Señales de superficie y seguidores

*entradas de worldgen*

| Clave             | Obligatorio | Valor                            | Por defecto           | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ----------------- | ----------- | -------------------------------- | --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `indicators`      | no          | lista de `block=weight`          | ninguno               | Bloques dejados dispersos en la superficie sobre una veta que se generó, para que un jugador pueda saber qué hay bajo tierra; elígelos para que coincidan con el contenido de la veta. `empty=weight` deja un punto vacío. Una entrada sin peso, o con un peso menor que 1, se anota en el registro y se omite, y no se deja ninguna en las calles y edificios de una aldea o una ciudad                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `indicatorCount`  | no          | entero o rango                   | `1`                   | Cuántos puntos de superficie recibe cada veta generada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `indicatorSpread` | no          | entero, bloques                  | `0`                   | Cuánto más allá de la huella de la veta puede caer un indicador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `then`            | no          | lista de `name=weight` u objetos | ninguno               | Entradas de worldgen que crecen a partir de esta justo después de generarse, unidas a ella: el origen del seguidor se fija justo fuera del borde de esta veta, en la dirección que indican `thenSpread` y `thenDepth`, de modo que ambas se tocan. Una entrada es `name=weight`, o un objeto con `name`, `weight` y sus propios `spread` y `depth` (entero o rango) que sustituyen los de la veta solo para ese seguidor, de modo que una lista puede enviar una punta de diamante hacia abajo y una rama hacia un lado. Un nombre sin espacio de nombres se lee en el de este pack, `empty=weight` no pone nada en cola. Un seguidor conserva su propia forma, bloques, tamaño y `replace` pero se salta sus propios intentos, probabilidad, franja de altura y filtros de bioma, y puede llevar él mismo `then`, tan profundo como quiera el pack; una entrada que ya se generó en la misma cadena la detiene |
| `thenCount`       | no          | entero o rango                   | `1`                   | Cuántos seguidores distintos se eligen de esa lista por cada veta generada, cada entrada como mucho una vez, de modo que un número igual a la longitud de la lista hace crecer a todos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `thenSpread`      | no          | entero, bloques                  | el radio de la forma  | Cuánto puede inclinarse hacia los lados la dirección en la que crece un seguidor, sorteado de menos este valor a más este valor                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `thenDepth`       | no          | entero o rango                   | `0`                   | Cuánto se inclina la dirección hacia abajo (negativo) o hacia arriba. `0` sin inclinación lateral hace que el seguidor cuelgue recto hacia abajo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `prospectAs`      | no          | cadena                           | el nombre del archivo | Cómo nombra esta entrada un ítem de prospección en su lectura, p. ej. `Hematite`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |

### Retrogen y requisitos

*entradas de worldgen*

| Clave         | Obligatorio | Valor                                             | Por defecto                  | Qué hace                                                                                        |
| ------------- | ----------- | ------------------------------------------------- | ---------------------------- | ----------------------------------------------------------------------------------------------- |
| `retrogen`    | no          | booleano                                          | `false`                      | `true`: también genera en chunks que ya existen. `false`: solo en chunks que todavía no existen |
| `retrogenKey` | no          | cadena                                            | la clave de la configuración | Sustituye la clave de retrogen solo para esta entrada                                           |
| `requires`    | no          | lista de ids de mod o espacios de nombres de pack | ninguno                      | La entrada se omite salvo que estén presentes todos                                             |

### Bloques con peso

*entradas de worldgen*

`blocks` sustituye a `block` cuando una sola entrada no basta. Los pesos son relativos, así que 80 y 20 es cuatro a uno.

```json
{
  "blocks": [
    { "block": "minecraft:magenta_wool", "weight": 80 },
    { "block": "minecraft:oak_log", "weight": 20, "properties": { "axis": "x" } }
  ]
}
```

| Clave        | Obligatorio | Valor                       | Por defecto | Qué hace                                                                                                |
| ------------ | ----------- | --------------------------- | ----------- | ------------------------------------------------------------------------------------------------------- |
| `block`      | sí          | nombre de bloque            |             | Lo que se coloca                                                                                        |
| `weight`     | no          | entero                      | `1`         | Con qué frecuencia se elige este frente a los demás                                                     |
| `properties` | no          | objeto de propiedad a valor | ninguno     | Propiedades del estado del bloque por nombre, para un estado distinto del estado por defecto del bloque |

`block` sigue siendo obligatorio en el nivel superior del archivo incluso cuando se usa `blocks`; la primera entrada es un buen valor para poner ahí.

### Objetivos de sustitución

*entradas de worldgen*

`replace` es una lista, y cada entrada admite una de dos formas.

```json
{
  "replace": [
    "minecraft:stone",
    { "block": "minecraft:oak_log", "properties": { "axis": "y" } }
  ]
}
```

| Forma  | Ejemplo                                                           | Con qué coincide                |
| ------ | ----------------------------------------------------------------- | ------------------------------- |
| Nombre | `"minecraft:stone"`                                               | Todos los estados de ese bloque |
| Objeto | `{ "block": "minecraft:oak_log", "properties": { "axis": "y" } }` | Solo ese estado                 |

Un nombre de 1.12.2 con metadatos al final, `minecraft:stone:3`, coincide con todos los estados del bloque y lo dice en el registro, ya que los bloques que llevaban metadatos son ahora bloques distintos: escribe `minecraft:diorite`. Usa `"minecraft:air"` para generar en espacio abierto.

### Bloques adyacentes

*entradas de worldgen*

`adjacent` admite las mismas formas que `replace` y añade una segunda condición además de esta: el punto solo se usa cuando al menos uno de los 26 bloques que lo tocan, caras, aristas y esquinas, coincide con la lista. Si se omite, no se comprueba nada.

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:sandstone"],
  "adjacent": ["minecraft:air"]
}
```

Eso coloca azufre en la arenisca solo donde ya está abierta a una cueva o a la superficie, y deja en paz la arenisca enterrada. Los vecinos en chunks que aún no existen se tratan como si no coincidieran en lugar de leerse, de modo que la comprobación nunca provoca que se genere un chunk.

Todas las formas lo respetan, ya que forma parte de decidir si se puede tomar un solo bloque. Un `geode` nombra su corteza y su relleno por separado, y esos dos se colocan sin la comprobación.

Una entrada que nombra solo bloques no registrados se omite con un error en lugar de generarse en todas partes.

### Entradas de seguidores

*entradas de worldgen*

Una entrada de la lista `then` de una entrada de worldgen es un nombre con un peso, o un objeto cuando ese seguidor necesita una dirección propia.

```json
{
  "then": [
    "mypack:quartz_halo=2",
    "empty=1",
    { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }
  ]
}
```

| Clave    | Obligatorio | Valor             | Por defecto                   | Qué hace                                                                                                         |
| -------- | ----------- | ----------------- | ----------------------------- | ---------------------------------------------------------------------------------------------------------------- |
| `name`   | sí          | nombre de entrada |                               | La entrada de worldgen que crece a partir de esta. Un nombre sin espacio de nombres se lee en el de este pack    |
| `weight` | no          | entero            | `1`                           | Con qué frecuencia se elige este seguidor frente a los demás de la lista                                         |
| `spread` | no          | entero, bloques   | el `thenSpread` de la entrada | Cuánto puede inclinarse hacia los lados la dirección de este seguidor, solo para esta entrada                    |
| `depth`  | no          | entero o rango    | el `thenDepth` de la entrada  | Cuánto se inclina hacia abajo, en negativo, o hacia arriba la dirección de este seguidor, solo para esta entrada |

`name=weight` es la forma abreviada de un objeto con solo esos dos, y `empty=weight` no pone nada en cola. Como `spread` y `depth` son por entrada, una lista puede enviar una punta de diamante recta hacia abajo y una rama hacia un lado desde la misma veta.

## Formas

*generación del mundo*

Un bloque `shape` con un `type`. Las claves que no figuran para un tipo las ignora.

Todas las claves, mostradas a la vez. Un archivo real escribe solo las que necesita. Una clave marcada para un tipo solo la lee ese tipo.

```json
{
  "shape": {
    "type": "geode",
    "radius": 6,
    "height": 8,
    "width": 12,
    "plane": "circle",
    "slim": false,
    "hanging": false,
    "taper": "needle",
    "outline": "minecraft:obsidian",
    "fill": "minecraft:glowstone",
    "middle": "minecraft:calcite",
    "budding": "minecraft:budding_amethyst",
    "buddingChance": 0.083,
    "crystal": "minecraft:amethyst_cluster",
    "crystalChance": 0.35,
    "crack": 0.2,
    "surface": ["minecraft:grass_block"],
    "seeSky": true,
    "checkStay": true,
    "stackHeight": 1,
    "scatterX": 8,
    "scatterY": 4,
    "scatterZ": 8,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "vines": false,
    "structure": "mypack:crypt",
    "structures": [
      { "structure": "mypack:crypt", "weight": 3 },
      "mypack:shrine"
    ],
    "integrity": 100,
    "lootTable": "minecraft:chests/simple_dungeon",
    "turns": ["none", { "turn": "half", "weight": 2 }],
    "mirrors": ["none", { "mirror": "leftright", "weight": 2 }],
    "at": [1000, -500],
    "locateAs": "Crypt",
    "field": { "type": "speckle", "spread": 0.15 },
    "threshold": 0.5,
    "fade": 0,
    "pattern": "banded",
    "density": 0.8,
    "rich": "mypack:rich_ruby_ore",
    "poor": "mypack:poor_ruby_ore",
    "richAt": 0.88,
    "poorAt": 0.4,
    "rarity": 400,
    "rarityIsPerChunk": false
  }
}
```

```json
{
  "shape": { "type": "tree", "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves", "height": { "min": 4, "max": 7 }, "surface": ["minecraft:grass_block"] }
}
```

| Tipo         | Qué crea                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cluster`    | La masa por defecto, una veta de mena. Usa `size`                                                                                                                                                                                                                                                                                                                                                                           |
| `largevein`  | Una veta larga y serpenteante con ramas. Usa `size`                                                                                                                                                                                                                                                                                                                                                                         |
| `plate`      | Un disco plano                                                                                                                                                                                                                                                                                                                                                                                                              |
| `geode`      | Una bolsa hueca con corteza                                                                                                                                                                                                                                                                                                                                                                                                 |
| `decoration` | Dispersión en la superficie, como flores o setas. Usa `size`                                                                                                                                                                                                                                                                                                                                                                |
| `tree`       | Un árbol entero                                                                                                                                                                                                                                                                                                                                                                                                             |
| `vines`      | Enredaderas sobre lo que ya hay. Usa `size`                                                                                                                                                                                                                                                                                                                                                                                 |
| `basin`      | Un cuenco que se hace más profundo hacia el centro                                                                                                                                                                                                                                                                                                                                                                          |
| `spire`      | Una columna que se estrecha                                                                                                                                                                                                                                                                                                                                                                                                 |
| `nodule`     | Una bola irregular                                                                                                                                                                                                                                                                                                                                                                                                          |
| `vent`       | Una columna estrecha que se detiene al chocar con algo                                                                                                                                                                                                                                                                                                                                                                      |
| `imprint`    | Una de tus plantillas `.nbt`. Una que cabe dentro de un chunk se desplaza para que aterrice entera en el chunk que se está construyendo en lugar de invadir un vecino que aún no se ha creado, sea cual sea el giro; una mayor que un chunk solo se coloca donde ya existe el terreno a su alrededor                                                                                                                        |
| `belt`       | Un cluster que abarca varios chunks, para regiones de piedra                                                                                                                                                                                                                                                                                                                                                                |
| `field`      | Vetas calculadas para todos los bloques a la vez, que comparten su forma con los grupos de dureza                                                                                                                                                                                                                                                                                                                           |
| `vein`       | Un yacimiento calculado como un campo de ruido con semilla alrededor de un origen, como lo hace Immersive Geology: cada chunk escribe su propia porción de cada veta cuyo alcance de 24 bloques lo toca, de modo que nada se propaga en cascada, y `/rdplserver vein` puede decir dónde estará una veta antes de que se cree el terreno. Usa `size`, `attempts`, `rarity` y la franja de altura; `pattern` elige el aspecto |
| `spring`     | Un fluido que mana de la pared de una cueva: se coloca donde hay roca arriba, abajo y en tres lados con un lado abierto, y se deja fluyendo                                                                                                                                                                                                                                                                                 |

### Tamaño y forma

*formas*

| Clave           | Usada por                                      | Valor                        | Por defecto                        | Qué hace                                                                                                                                                                                       |
| --------------- | ---------------------------------------------- | ---------------------------- | ---------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`          | todos                                          | una de las formas anteriores | `cluster`                          | Qué forma                                                                                                                                                                                      |
| `radius`        | plate, geode, basin, spire, nodule, vent, belt | entero o rango               | `6`, `32` en belt                  | Cuán ancha es                                                                                                                                                                                  |
| `height`        | plate, geode, basin, spire, vent, tree         | entero o rango               | `1`, `8` para geode, `5` para tree | Cuán alta o gruesa es                                                                                                                                                                          |
| `width`         | geode                                          | entero o rango               | `12`                               | La extensión total de la bolsa                                                                                                                                                                 |
| `plane`         | plate, basin, spire, vent                      | `circle`, `square`           | `circle`                           | Su huella                                                                                                                                                                                      |
| `slim`          | plate, largevein, nodule                       | booleano                     | `false`                            | `true`: Plate: una capa más fina. Largevein: ramas de un solo bloque. Nodule: cáscara hueca. `false`: la forma normal de cada una                                                              |
| `hanging`       | spire, vent                                    | booleano                     | `false`                            | `true`: crece hacia abajo desde un techo en lugar de hacia arriba desde un suelo. `false`: crece hacia arriba desde un suelo                                                                   |
| `taper`         | spire                                          | `straight`, `bell`, `needle` | `straight`                         | Cómo se reduce la anchura hacia la punta. `straight` se estrecha de manera uniforme, `bell` mantiene su anchura abajo y luego cae, `needle` se afina de inmediato hasta una punta larga        |
| `outline`       | geode                                          | nombre de bloque             | ninguno                            | El bloque de la corteza                                                                                                                                                                        |
| `fill`          | geode                                          | nombre de bloque             | ninguno                            | Lo que llena el centro. Si se omite, el centro queda hueco                                                                                                                                     |
| `middle`        | geode                                          | nombre de bloque             | ninguno                            | Una cáscara entre el cuerpo y `outline`, la calcita de la geoda de amatista del juego                                                                                                          |
| `budding`       | geode                                          | nombre de bloque             | ninguno                            | Se coloca en lugar de los bloques del cuerpo que dan al centro hueco, como lo hace la amatista en brote. Necesita `fill`                                                                       |
| `buddingChance` | geode                                          | 0.0 a 1.0                    | `0.083`                            | Cuántos de esos bloques del cuerpo brotan                                                                                                                                                      |
| `crystal`       | geode                                          | nombre de bloque             | ninguno                            | Crece en el hueco junto a un bloque `budding`, como un cúmulo de amatista                                                                                                                      |
| `crystalChance` | geode                                          | 0.0 a 1.0                    | `0.35`                             | En cuántos de esos puntos crece uno                                                                                                                                                            |
| `crack`         | geode                                          | 0.0 a 1.0                    | `0`                                | La probabilidad de que una geoda esté agrietada: un tubo desde el centro hacia fuera a través de todas las capas por un lado, relleno con `fill`. Las geodas de amatista del juego usan `0.95` |

### Colocación

*formas*

| Clave              | Usada por               | Valor            | Por defecto               | Qué hace                                                                                                                                                                                                                                    |
| ------------------ | ----------------------- | ---------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surface`          | decoration, tree, spire | lista de bloques | ninguno                   | Sobre qué se asentará. Spire: el bloque sobre el que debe apoyarse su base, o del que cuelga cuando `hanging` es `true`. Una entrada nombra un bloque o un estado, en las formas de un [objetivo de sustitución](#objetivos-de-sustitución) |
| `whole`            | spire, vent             | booleano         | `false`                   | `true`: se coloca solo donde caben todos sus bloques. `false`: coloca los bloques que caben y omite el resto                                                                                                                                |
| `seeSky`           | decoration              | booleano         | `true`                    | `true`: solo coloca donde el cielo es visible. `false`: no hace falta que el cielo sea visible                                                                                                                                              |
| `checkStay`        | decoration              | booleano         | `true`                    | `true`: solo coloca donde el bloque sobreviviría. `false`: no se comprueba si el bloque sobreviviría                                                                                                                                        |
| `stackHeight`      | decoration              | entero o rango   | `1`                       | Cuántos apilar unos encima de otros                                                                                                                                                                                                         |
| `scatterX`         | decoration, tree        | entero           | `8`                       | Cuánto se desplaza hacia los lados                                                                                                                                                                                                          |
| `scatterY`         | decoration, tree        | entero           | `4`                       | Cuánto se desplaza en vertical                                                                                                                                                                                                              |
| `scatterZ`         | decoration, tree        | entero           | `8`                       | Cuánto se desplaza hacia los lados                                                                                                                                                                                                          |
| `rarity`           | cualquiera              | entero           | ninguno (`400` para belt) | Una colocación por cada tantos chunks. En un belt separa los belts entre sí; en cualquier otra forma condiciona toda la entrada, de modo que solo un chunk de cada tantos sortea siquiera sus `attempts`. `field` la ignora                 |
| `rarityIsPerChunk` | cualquiera              | booleano         | `false`                   | `true`: `rarity` indica cuántas colocaciones recibe cada chunk. `false`: `rarity` es una colocación por cada tantos chunks, como arriba                                                                                                     |

### Árboles

*formas*

| Clave    | Usada por | Valor            | Por defecto | Qué hace                                                            |
| -------- | --------- | ---------------- | ----------- | ------------------------------------------------------------------- |
| `log`    | tree      | nombre de bloque | ninguno     | El bloque del tronco                                                |
| `leaves` | tree      | nombre de bloque | ninguno     | El bloque de las hojas                                              |
| `vines`  | tree      | booleano         | `false`     | `true`: cuelga enredaderas de las hojas. `false`: no cuelga ninguna |

Un `tree` sin `log` ni `leaves` no genera nada, y lo dice en el registro. Nombrar un `structure`, o varios en `structures`, planta esa plantilla en cada punto en lugar de hacer crecer un árbol, y entonces no hace falta `log` ni `leaves`; un árbol de plantilla lee `turns`, `mirrors`, `integrity`, `lootTable` y `locateAs` exactamente igual que un `imprint`.

### Colocación de plantillas

*formas*

| Clave              | Usada por     | Valor                                     | Por defecto | Qué hace                                                                                                                                                                                                                                                                                      |
| ------------------ | ------------- | ----------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | imprint, tree | `namespace:name`                          | ninguno     | La plantilla que se coloca                                                                                                                                                                                                                                                                    |
| `integrity`        | imprint, tree | 1 a 100                                   | `100`       | Porcentaje de los bloques de la plantilla que aparecen realmente                                                                                                                                                                                                                              |
| `lootTable`        | imprint, tree | `namespace:path`                          | ninguno     | La tabla de botín con la que se llena cada cofre de la plantilla colocada la primera vez que se abre, y cualquier otro contenedor que admita una, entre ellos una caja de shulker o el cajón de un mod. Cubre `structure` y cada entrada de `structures`; cada cofre sortea su propia semilla |
| `respawn`          | imprint       | objeto                                    | ninguno     | Devuelve la plantilla colocada cuando los jugadores la han despejado. [Estructuras que reaparecen](#estructuras-que-reaparecen)                                                                                                                                                               |
| `structures`       | imprint, tree | lista                                     | ninguno     | Varias plantillas entre las que elegir, una colocada cada vez. Cada entrada es `{ "structure": "namespace:name", "weight": 3 }`, o un nombre sin más para probabilidades iguales. Sustituye a `structure`                                                                                     |
| `turns`            | imprint, tree | lista                                     | cualquiera  | En qué sentido puede colocarse: `none`, `quarter`, `half`, `threequarter`. Las entradas pueden llevar un `weight`. Si se omite, los cuatro son igual de probables                                                                                                                             |
| `turns[].turn`     | imprint, tree | `none`, `quarter`, `half`, `threequarter` | ninguno     | El giro que nombra una entrada de tipo objeto de `turns`, como en `{ "turn": "half", "weight": 2 }`                                                                                                                                                                                           |
| `mirrors[].mirror` | imprint, tree | `none`, `leftright`, `frontback`          | ninguno     | El volteo que nombra una entrada de tipo objeto de `mirrors`, como en `{ "mirror": "leftright", "weight": 2 }`                                                                                                                                                                                |
| `mirrors`          | imprint, tree | lista                                     | ninguno     | Voltearla además: `none`, `leftright`, `frontback`, con `weight` opcional. Una entrada que nombra su propio peso se escribe `{ "mirror": "leftright", "weight": 2 }`, y una entrada de `turns` igual con `turn`                                                                               |
| `at`               | imprint       | dos enteros, x y z                        | ninguno     | Coloca exactamente una vez en esas coordenadas de bloque sobre la superficie, cuando se genera ese chunk, en lugar de por azar. Consulta [Estructuras en lugares exactos](#estructuras-en-lugares-exactos)                                                                                    |
| `locateAs`         | imprint, tree | cadena                                    | ninguno     | Registra cada estructura que coloca esta entrada con ese nombre, de modo que `/rdplserver locate <name>` encuentre la más cercana. Consulta [Localizar estructuras colocadas](#localizar-estructuras-colocadas)                                                                               |

Para una forma que ningún tipo integrado cubre, `imprint` es el camino: constrúyela como plantilla `.nbt` y colócala, con `structures` para variarla, `turns` y `mirrors` para girarla y `integrity` para disolverla en algo más tosco que el archivo que dibujaste.

### Estructuras en lugares exactos

*formas*

Las estructuras de vanilla se fijan a puntos exactos con `structureAt` en los ajustes de `terrain`, como entradas `structure=x,z`, una por línea: `"structureAt": ["villages=1000,-500"]`. **La x y la z son coordenadas de bloque, no de chunk**, y la estructura se genera en el chunk que contiene ese bloque. Con `terrainAdaptation` trazando las aldeas como calles de ciudad, el pozo de una aldea fijada se alza en ese mismo bloque, o lo más cerca que permita su distrito cuando el bloque queda a pocos bloques del borde del distrito; las demás estructuras, y las aldeas trazadas sin ella, empiezan donde el juego las empezaría en ese chunk. Una entrada por cada instancia deseada. Su espaciado, separación, distancia mínima de aparición y comprobaciones de terreno llano quedan todos al margen, así que el punto es responsabilidad del pack, y dos fijaciones a menos de un chunk de distancia colocan dos estructuras en el mismo chunk. La estructura se asienta en el suelo de su chunk según las reglas habituales una vez fundada.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAt": ["villages=1000,-500"]
  }
}
```

| Ajuste        | Tipo                     | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                         |
| ------------- | ------------------------ | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureAt` | lista de `structure=x,z` | ninguno     | Fija una estructura de vanilla a un punto exacto, una entrada por cada instancia deseada. La x y la z son coordenadas de bloque, y la estructura se genera en el chunk que contiene ese bloque; su espaciado, separación, distancia mínima de aparición y comprobaciones de terreno llano quedan todos al margen |

Una entrada `imprint` se fija del mismo modo con `"at": [x, z]` en su forma, colocando exactamente una vez en esas coordenadas sobre la superficie cuando se genera ese chunk, en lugar de por azar. Se combina con `locateAs`, de modo que una estructura fijada también puede encontrarse.

### Localizar estructuras colocadas

*formas*

Una entrada `imprint` con `"locateAs": "Crypt"` registra con ese nombre cada estructura que coloca, y `/rdplserver locate Crypt` señala entonces la más cercana, con el nombre ofrecido en el autocompletado con tabulador; `/rdplserver goto Crypt` te lleva hasta allí. Solo pueden encontrarse las estructuras que ya se han generado, ya que las estructuras de pack se colocan por azar a medida que se crean los chunks y no sobre una cuadrícula que el juego pueda predecir. Los nombres viven en el guardado del mundo, así que sobreviven a los reinicios y funcionan en servidores. A un nombre registrado así también se le puede dar su propio permiso con `gotoPlaceLevels`, de modo que un pack decida quién puede ser llevado a sus propias estructuras por separado de las de vanilla.

### Claves de campos y vetas

*formas*

| Clave       | Usada por   | Valor                        | Por defecto             | Qué hace                                                                                                                                                                                                                                                                                                                  |
| ----------- | ----------- | ---------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `field`     | field       | objeto                       | `{ "type": "speckle" }` | Cómo se calcula el campo. Mismas claves que el `field` de un grupo de dureza, descritas en [El campo](03-blocks-and-items-2.md#el-campo): `speckle` con `chances` y `spread`, o `seeded` con `cell`, `seeds`, `reach`, `arms` y `armReach`                                                                                |
| `threshold` | field, vein | 0.0 a 1.0                    | `0.5` (`0.4` para vein) | Cuán fuerte debe ser el campo en un bloque para que se coloque. Más bajo llena más                                                                                                                                                                                                                                        |
| `fade`      | field       | entero                       | `0`                     | Difumina en moteado la parte superior de la franja en lugar de terminarla de golpe: sobre esta cantidad de bloques de la parte alta del rango de altura, las probabilidades de colocación de cada bloque disminuyen paso a paso, el mismo aspecto que el motor da a `deepStone` donde se encuentra con el mundo de arriba |
| `pattern`   | vein        | `default`, `banded` o `tube` | `default`               | El aspecto del yacimiento: una masa deformada, capas apiladas cada pocos bloques, o tubos huecos que serpentean por la roca                                                                                                                                                                                               |
| `density`   | vein        | 0.0 a 1.0                    | `1.0`                   | La proporción de bloques que cumplen los requisitos y que se colocan realmente, una moneda por bloque                                                                                                                                                                                                                     |
| `rich`      | vein        | nombre de bloque             | ninguno                 | Se coloca desde `richAt` hacia arriba en el rango del campo por encima de `threshold`, el corazón del yacimiento, en lugar de los bloques de la entrada                                                                                                                                                                   |
| `poor`      | vein        | nombre de bloque             | ninguno                 | Se coloca en las dos quintas partes inferiores de ese rango, la periferia, en lugar de los bloques de la entrada; el medio son los bloques propios de la entrada. Si se omite cualquiera de los niveles, allí se colocan los bloques de la entrada                                                                        |
| `richAt`    | vein        | 0.0 a 1.0                    | `0.88`                  | Dónde empieza el nivel rico en ese rango: `0.88` limita el bloque rico a la octava parte más fuerte del yacimiento, un número menor engorda el núcleo rico, `1.0` no deja ningún bloque rico                                                                                                                              |
| `poorAt`    | vein        | 0.0 a 1.0                    | `0.4`                   | Dónde empiezan los bloques propios de la entrada: por debajo de este valor se coloca el bloque `poor`, así que `0.4` da una periferia de las dos quintas partes inferiores y `0.0` no deja periferia pobre. Se limita a `richAt`                                                                                          |

Una veta `field` es la única forma que se describe en lugar de elegirse. Ejecuta la misma retícula que usan los grupos de dureza, así que `seeded` con unos pocos brazos da nudos con zarcillos que se extienden hacia sus vecinos, lo que es una veta y no una masa, y `threshold` decide cuánto de ella es lo bastante sólido para colocarse:

```json
{
  "shape": {
    "type": "field",
    "threshold": 0.4,
    "field": { "type": "seeded", "cell": 10, "reach": 6.0, "arms": 3, "armReach": 5.0 }
  }
}
```

Las claves van en un objeto `field` propio, no junto a `type`, ya que `type` en la forma ya dice `field`.

### Cinturones

*formas*

Un `belt` es una bola mucho mayor que un chunk, que se usa para regiones de piedra y no para vetas de mena. Su `radius` es el tamaño de la bola (por defecto 32), y cada chunk calcula por sí mismo dónde empiezan las bolas cercanas, a partir de la semilla del mundo y del nombre de la propia entrada, de modo que un belt sale entero se generen como se generen los chunks y nunca se escribe nada en un chunk vecino.

```json
{
  "shape": { "type": "belt", "radius": 32, "rarity": 400 }
}
```

Un belt ignora `attempts` y `spread`, ya que se coloca por chunk y no por intento. `minHeight` y `maxHeight` son la franja en la que se sitúan los centros, y la bola llega `radius` más allá de esa franja. `replace` decide lo que se come, `biomes` y los límites de temperatura y lluvia se comprueban en el centro, de modo que un belt aparece entero o no aparece en absoluto en lugar de quedar cortado en el borde de un bioma.

El coste crece con el cubo de `radius`, y un `rarity` bajo lo multiplica, así que empieza con los valores por defecto y sube el radio poco a poco.

### Campos

*formas*

Un `field` no coloca nada en un punto y lo coloca todo a la vez. En lugar de elegir un lugar y construir una forma a su alrededor, le hace una pregunta a cada bloque del chunk, entre `minHeight` y `maxHeight`, y coloca allí donde la respuesta es al menos `threshold`. La pregunta es la misma que se hacen los grupos de dureza, de modo que ambos describen las mismas vetas y un pack puede crear un grupo y una entrada que coincidan.

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:stone"],
  "minHeight": 8,
  "maxHeight": 48,
  "shape": {
    "type": "field",
    "threshold": 0.6,
    "field": { "type": "speckle", "spread": 0.15 }
  }
}
```

| Clave       | Obligatorio | Valor     | Por defecto | Qué hace                                                                                 |
| ----------- | ----------- | --------- | ----------- | ---------------------------------------------------------------------------------------- |
| `threshold` | no          | 0.0 a 1.0 | `0.5`       | Cuánta intensidad debe tener el campo para que se coloque un bloque                      |
| `field`     | sí          | objeto    | ninguno     | El mismo objeto que admite un grupo de dureza, con los mismos tipos `speckle` y `seeded` |

Un `threshold` bajo toma la mayor parte del campo y da vetas amplias; uno alto toma solo el centro de cada mancha y da bolsas pequeñas y dispersas. Con `speckle` obtienes muchas motas diminutas; con `seeded`, parches más redondeados o, cuando tiene brazos, nudos con zarcillos que se extienden entre ellos.

Como un cinturón, un campo ignora `attempts` y `spread`, porque se consulta por chunk y no por intento, y nunca escribe en un chunk vecino. Se calcula a partir de la semilla del mundo y del nombre de la propia entrada, así que la misma semilla da siempre las mismas vetas y dos entradas con nombres distintos nunca coinciden. `replace`, `adjacent`, `biomes` y los límites de clima se aplican como de costumbre.

## Dispersiones

*generación del mundo*

Un bloque `spread` con un `type`.

Se muestran todas las claves a la vez. Un archivo real escribe solo las que necesita. Una clave marcada para un tipo solo la lee ese tipo.

```json
{
  "spread": {
    "type": "centered",
    "center": 32,
    "range": 12,
    "smoothness": 3,
    "veinHeight": 24,
    "veinDiameter": 12,
    "verticalDensity": 16,
    "horizontalDensity": 32,
    "offsetMin": 0,
    "offsetMax": 2,
    "ceiling": false
  }
}
```

| Tipo        | Dónde lo coloca                                                                  |
| ----------- | -------------------------------------------------------------------------------- |
| `even`      | En cualquier punto entre las alturas, de forma uniforme. Es el valor por defecto |
| `centered`  | Con más peso en una altura, y menos a medida que se aleja                        |
| `sprawl`    | Vetas fractales que abarcan un rango de alturas                                  |
| `terrain`   | Siguiendo la superficie                                                          |
| `cavern`    | En el suelo o el techo de las cuevas                                             |
| `submerged` | Bajo el agua u otro fluido                                                       |

| Clave               | Usada por | Valor                              | Por defecto                      | Qué hace                                                                                                                                                                                                                                                                                      |
| ------------------- | --------- | ---------------------------------- | -------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`              | todos     | una de las dispersiones anteriores | `even`                           | Qué dispersión                                                                                                                                                                                                                                                                                |
| `center`            | centered  | entero                             | punto medio del rango de alturas | La altura en torno a la que se agrupa                                                                                                                                                                                                                                                         |
| `range`             | centered  | entero                             | la mitad del rango de alturas    | Hasta dónde llega desde esa altura                                                                                                                                                                                                                                                            |
| `smoothness`        | centered  | 1 a 8                              | `2`                              | Cuántas tiradas de `range` se suman. La franja llega aproximadamente a `range` por la mitad de este número desde `center`, así que cada tirada la ensancha, y más vetas se reúnen cerca de `center` dentro de ella. Con el valor por defecto `2`, la franja llega a `range` hacia ambos lados |
| `veinHeight`        | sprawl    | entero                             | el rango de alturas              | Cuánto mide de alto una veta                                                                                                                                                                                                                                                                  |
| `veinDiameter`      | sprawl    | entero                             | `12`                             | Cuánto mide de ancho una veta                                                                                                                                                                                                                                                                 |
| `verticalDensity`   | sprawl    | 1 a 100                            | `16`                             | Cuán maciza es en vertical                                                                                                                                                                                                                                                                    |
| `horizontalDensity` | sprawl    | 1 a 100                            | `32`                             | Cuán maciza es en horizontal                                                                                                                                                                                                                                                                  |
| `offsetMin`         | terrain   | entero                             | `0`                              | Desplazamiento mínimo respecto a la superficie                                                                                                                                                                                                                                                |
| `offsetMax`         | terrain   | entero                             | `offsetMin`                      | Desplazamiento máximo respecto a la superficie                                                                                                                                                                                                                                                |
| `ceiling`           | cavern    | booleano                           | `false`                          | `true`: se pega al techo de la cueva en lugar de al suelo. `false`: se pega al suelo                                                                                                                                                                                                          |

## Mapas de estructuras

*generación del mundo*

Un mapa de estructuras compone plantillas en un único edificio con nombre sobre una cuadrícula, muy por encima del límite de 48 bloques de un solo archivo `.nbt`. Cada capa se dibuja como filas de caracteres sueltos, un carácter por celda, y se apila a una altura de celda por encima de la capa anterior. Como máximo 8 capas de 8 por 8 celdas, lo que con la celda por defecto de 32 son 256 bloques por lado.

`<namespace>/structuremaps/*.json`

```json
{
  "cell": 32,
  "ground": 0,
  "spacing": 64,
  "chance": 25,
  "dimensions": ["minecraft:overworld"],
  "layers": [
    {
      "palette": { "a": "mypack:keep_base", "b": ["mypack:wall=3", "mypack:wall_broken=1"] },
      "map": ["aba",
              "b.b",
              "aba"]
    },
    {
      "palette": { "a": "mypack:keep_top" },
      "map": [".a.",
              "...",
              ".a."]
    }
  ]
}
```

```json
{
  "cell": 32,
  "at": [1000, -500],
  "layers": [
    { "palette": { "a": "mypack:keep_base" }, "map": ["a"] }
  ]
}
```

Un mapa también puede hundirse bajo el terreno y rellenar los spawners y los cofres que contienen sus plantillas:

```json
{
  "cell": 24,
  "depth": [8, 20],
  "spacing": 48,
  "chance": 30,
  "spawners": ["minecraft:zombie=3", "minecraft:skeleton=2", "mypack:angry_cow"],
  "loot": "minecraft:chests/simple_dungeon",
  "layers": [
    {
      "palette": { "a": "mypack:dungeon_rooms" },
      "map": ["aa",
              "aa"]
    }
  ]
}
```

| Ajuste                   | Tipo                      | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------------------ | ------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cell`                   | número                    | `32`        | El paso de la cuadrícula en bloques, hasta 48. Una plantilla menor que la celda se sitúa en la esquina de la celda, de modo que las piezas de tamaño completo encajan sin costuras                                                                                                                                                                                                                               |
| `ground`                 | número                    | `0`         | Qué capa apoya en la superficie del terreno. Las capas anteriores excavan hacia abajo, que es como un edificio obtiene sótanos                                                                                                                                                                                                                                                                                   |
| `at`                     | dos números               | ninguno     | Fija una copia en coordenadas de bloque exactas, igual que `structureAt` fija una aldea                                                                                                                                                                                                                                                                                                                          |
| `spacing`                | número                    | `0`         | Dispersa copias en una cuadrícula con esta separación en chunks, con variación según la semilla del mundo. `0` no dispersa ninguna, así que un mapa con solo `at` se construye exactamente una vez                                                                                                                                                                                                               |
| `chance`                 | número                    | `100`       | El porcentaje de puntos de la cuadrícula que construyen una copia                                                                                                                                                                                                                                                                                                                                                |
| `depth`                  | número o dos números      | ninguno     | Hunde el edificio bajo el terreno: el suelo de la capa de suelo queda tantos bloques por debajo de la superficie muestreada en lugar de sobre ella. Dos números son un mínimo y un máximo, y cada copia sortea el suyo a partir de la semilla del mundo. Se aplica a las copias que el mapa reparte o fija con `at`; un mapa que coloca una aldea o una ciudad sigue asentando su capa `ground` en la superficie |
| `spawners`               | lista de ids de entidad   | ninguno     | El mob de cada spawner de las plantillas del mapa que se guardó sin ninguno o solo con un cerdo. Una entrada puede llevar un peso, como `id=2`; un spawner guardado con un mob que no sea un cerdo lo conserva. Un id que nada registra (la variante de entidad de un paquete mientras `vanillaClients` esté en `true`) queda fuera del sorteo                                                                   |
| `loot`                   | id de tabla de botín      | ninguno     | La tabla de botín de cada cofre y cofre trampa de las plantillas del mapa que se guardó sin tabla de botín y sin objetos; un cofre guardado con alguno de los dos lo conserva                                                                                                                                                                                                                                    |
| `respawn`                | objeto                    | ninguno     | Devuelve el edificio cuando los jugadores lo han despejado. [Estructuras que reaparecen](#estructuras-que-reaparecen)                                                                                                                                                                                                                                                                                            |
| `dimensions`             | lista de ids de dimensión | todas       | Dónde puede construirse el mapa, incluidas las dimensiones propias de un pack                                                                                                                                                                                                                                                                                                                                    |
| `dimensionsAreBlacklist` | true/false                | `false`     | `true`: `dimensions` nombra las dimensiones que se omiten. `false`: nombra las únicas en las que se construye                                                                                                                                                                                                                                                                                                    |
| `biomes`                 | lista de ids de bioma     | todas       | Biomas en los que puede construirse el mapa, comprobados en el centro de su huella. Un nombre sin namespace coincide con el bioma de ese nombre en cualquier namespace, y `#` indica una etiqueta de bioma                                                                                                                                                                                                       |
| `biomeTypes`             | lista de texto            | todas       | Tipos de bioma (`FOREST`, `SANDY`, `OCEAN`) en los que puede construirse el mapa, añadidos a `biomes`                                                                                                                                                                                                                                                                                                            |
| `biomesAreBlacklist`     | true/false                | `false`     | `true`: `biomes` y `biomeTypes` son los que hay que evitar. `false`: son los que hay que usar                                                                                                                                                                                                                                                                                                                    |
| `minDistanceFromSpawn`   | número                    | `0`         | Ninguna copia se construye más cerca de esta cantidad de bloques del punto de aparición del mundo                                                                                                                                                                                                                                                                                                                |
| `noOceans`               | true/false                | `false`     | `true`: ninguna copia se construye donde el centro de la huella es un bioma oceánico                                                                                                                                                                                                                                                                                                                             |
| `layers`                 | lista                     | ninguno     | Las capas, de abajo arriba, cada una con una `palette` y un `map`                                                                                                                                                                                                                                                                                                                                                |

Una paleta nombra plantillas por su clave de registro, tomadas de `<namespace>/structures/` de un pack.

| Valor                                       | Qué hace                                                                                                                                                                                              |
| ------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"a": "mypack:keep"`                        | Cada celda `a` de esa capa coloca esta plantilla                                                                                                                                                      |
| `"a": ["mypack:wall=3", "mypack:broken=1"]` | Cada celda `a` sortea la lista según el peso, a partir de la semilla del mundo y la posición de la celda, de modo que dos copias del edificio difieren pero el mismo mundo siempre construye el mismo |
| `.`                                         | Una celda vacía, no se coloca nada                                                                                                                                                                    |

Cada copia sortea una de las cuatro orientaciones a partir de la semilla del mundo y todo el edificio gira a la vez, plantillas incluidas, así que los muros que se encuentran entre celdas siguen encontrándose; un mapa gira, pero nunca se refleja. La capa del suelo apoya en la superficie del terreno muestreada bajo el centro del edificio, y todo el mapa comparte esa única altura. Un mapa disperso es una estructura propia para el juego, colocada mediante un conjunto de estructuras escrito por ti, de modo que cada chunk construye solo su porción de la cuadrícula y un edificio que abarca muchos chunks llega sin generación en cascada, sea cual sea el orden en que se carguen los chunks. Una [parcela de aldea](#parcelas-de-aldea) de tipo `template` también puede nombrar un mapa como su `structure`, lo que convierte el compuesto en un edificio de ciudad.

Un mapa se abre paso en el terreno: cada bloque que contiene una plantilla, aire incluido, sustituye lo que había, mientras que una celda vacía o el espacio alrededor de una plantilla más pequeña sigue sólido, así que da a cada sala su aire en la plantilla y a un pozo sus celdas hasta la superficie.

## Estructuras que reaparecen

*generación del mundo*

Una estructura puede volver después de que los jugadores la hayan despejado: sus cofres se rellenan, sus spawners se reinician, sus mobs regresan y los muros derrumbados pueden reconstruirse. Añade un objeto `respawn` a un mapa de estructuras, a una región de cuevas, a una parcela de aldea o a la `shape` de una entrada de worldgen `imprint`.

```json
{
  "cell": 24,
  "at": [128, -64],
  "loot": "minecraft:chests/simple_dungeon",
  "respawn": { "after": 1200, "playerDistance": 48, "loot": "emptied", "rebuild": "broken" },
  "layers": [
    {
      "palette": { "a": "mypack:crypt" },
      "map": ["a"]
    }
  ]
}
```

| Ajuste           | Tipo       | Por defecto | Qué hace                                                                                                                                                                                                                                    |
| ---------------- | ---------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `after`          | número     | ninguno     | Segundos desde un reinicio hasta el siguiente, contados desde que se construyó la estructura. Como mínimo `10`; `0` desactiva la reaparición. Obligatorio                                                                                   |
| `playerDistance` | número     | `64`        | No hay reinicio mientras un jugador esté a menos de estos bloques de la estructura, hasta `256`; lo vuelve a intentar 15 segundos después                                                                                                   |
| `loot`           | texto      | `emptied`   | Qué cofres se rellenan con la tabla de botín con la que se construyeron, como se indica abajo                                                                                                                                               |
| `spawners`       | booleano   | `true`      | `true`: vuelve a poner cada spawner como se construyó, con su mob y sus tiempos. `false`: los spawners no se vuelven a poner                                                                                                                |
| `mobs`           | booleano   | `true`      | `true`: vuelve a poner los mobs que contiene la plantilla. Solo para imprint y regiones de cuevas. `false`: los mobs no se vuelven a poner                                                                                                  |
| `mobCap`         | número     | `0`         | El máximo de tipos de mob de la plantilla vivos en la estructura tras un reinicio, hasta `64`. `0` son tantos como tenga la plantilla                                                                                                       |
| `rebuild`        | texto      | `none`      | Qué bloques se vuelven a poner, como se indica abajo                                                                                                                                                                                        |
| `keepPortals`    | true/false | `false`     | `true`: una reconstrucción deja intacto cada bloque de portal y de portway que quede en la estructura, de modo que una puerta colocada en ella sobrevive. Se aplica a mapas de estructura, aldeas, imprints, regiones de cuevas y calabozos |
| `skipClaimed`    | true/false | `false`     | `true`: no se produce ningún reinicio mientras un chunk que cubra la estructura esté reclamado por un jugador o un equipo; lo vuelve a intentar 15 segundos después                                                                         |

| Valor               | Qué hace                                                                                                                                             |
| ------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `loot: "none"`      | Los cofres se dejan como están                                                                                                                       |
| `loot: "emptied"`   | Solo se rellena un cofre que no tenga nada dentro; uno que aún tenga objetos los conserva                                                            |
| `loot: "all"`       | Se vacía y se vuelve a rellenar cada cofre                                                                                                           |
| `rebuild: "none"`   | No se vuelve a poner ningún bloque                                                                                                                   |
| `rebuild: "broken"` | Un bloque de la plantilla solo se vuelve a poner donde ahora hay aire o algo reemplazable, para que se conserven las construcciones de los jugadores |
| `rebuild: "full"`   | Cada bloque de la plantilla se vuelve a colocar, sobre lo que haya allí                                                                              |

Solo se rellenan los cofres que tenían una tabla de botín cuando se construyó la estructura. Un reinicio espera hasta que estén cargados todos los chunks que cubre la estructura, y nunca carga ni genera ninguno; una estructura en terreno sin cargar se reinicia cuando un jugador vuelve a acercarse a ella. Las estructuras construidas antes de que el pack añadiera `respawn` no se registran. Todo se ejecuta en el servidor, así que los jugadores no necesitan tener nada instalado.

## Mazmorras procedurales

*generando el mundo*

Una mazmorra es un edificio enterrado de varios niveles, hecho de salas, pasillos y pozos. El mod la planifica a partir de la semilla del mundo en lugar de copiarla de plantillas, así que la misma semilla da la misma mazmorra. Cada chunk escribe solo su parte de la mazmorra, y ningún chunk carga ni genera un vecino para terminar su parte. RDPL no trae ningún tema de mazmorra, así que un pack tiene que dar al menos uno, o sus mazmorras no colocan nada. El aspecto, los monstruos y el botín de una mazmorra vienen todos de su tema.

`<namespace>/dungeons/*.json` para mazmorras, `<namespace>/dungeonthemes/*.json` para temas

### Archivo de mazmorra

```json
{
  "name": "Old Crypt",
  "themes": ["mypack:stone_crypt=3", "mypack:mossy_crypt=2", "mypack:sand_tomb"],
  "dimensions": ["minecraft:overworld"],
  "chance": 75,
  "minDistance": 600,
  "minDistanceFromSpawn": 200,
  "noOceans": true,
  "biomeTypes": ["ocean", "river"],
  "biomesAreBlacklist": true,
  "locateAs": "Crypt",
  "sizes": [
    { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20] },
    { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] }
  ],
  "surfaceBuffer": 7,
  "levelHeight": [5, 8],
  "roomSize": [5, 15],
  "corridor": { "width": 3, "height": 3 },
  "loops": 25,
  "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" },
  "roomKinds": [
    { "kind": "hall", "weight": 10 },
    { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
      "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" }
  ],
  "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2"], "extra": "few" },
  "boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss" },
  "shafts": ["ladder=2", "spiral=2", "stairs=1"],
  "difficulty": "norm",
  "support": { "depth": 12 },
  "decay": { "base": 20, "perDepth": 25 },
  "levelRules": [
    { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "lootBonus": 1 }
  ],
  "respawn": { "after": 3600, "playerDistance": 64, "loot": "emptied", "spawners": true, "rebuild": "broken" }
}
```

| Clave                    | Tipo                             | Por defecto                      | Qué hace                                                                                                                                                                                                                                                        |
| ------------------------ | -------------------------------- | -------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`               | true/false                       | `false`                          | `true`: la mazmorra también se construye en chunks guardados antes de que existiera, cuando el ajuste `retrogen` está activado. Cada chunk lo registra con un token propio, y un chunk que reclama un mapa de estructuras se omite. Véase [Retrogen](#retrogen) |
| `name`                   | texto                            | el nombre del archivo            | Nombre en los logs                                                                                                                                                                                                                                              |
| `themes`                 | lista de `id` o `id=weight`      | ninguno, obligatorio             | La reserva de temas. Cada sitio saca un tema de ella. Un tema que el bioma, la dimensión o la altura del sitio rechazan queda fuera. Si no queda ninguno, el sitio no recibe mazmorra                                                                           |
| `dimensions`             | lista de ids de dimensión        | el Overworld                     | Dimensiones donde puede generarse la mazmorra                                                                                                                                                                                                                   |
| `dimensionsAreBlacklist` | true/false                       | `false`                          | `true`: convierte `dimensions` en la lista de dimensiones que hay que evitar. `false`: `dimensions` es la lista de dimensiones permitidas                                                                                                                       |
| `chance`                 | 1 a 100                          | `75`                             | Porcentaje de sitios que tienen una mazmorra, tirado una vez por sitio a partir de la semilla del mundo                                                                                                                                                         |
| `minDistance`            | 0 a 100000 bloques               | `600`                            | Distancia mínima entre dos sitios de esta mazmorra, o de su `group`, medida en el mayor de x y z                                                                                                                                                                |
| `group`                  | texto                            | el id propio de la mazmorra      | Las mazmorras de un mismo grupo separan sus sitios por el mayor `minDistance` del grupo                                                                                                                                                                         |
| `minDistanceFromSpawn`   | 0 a 100000 bloques               | `0`                              | Se rechaza un sitio tan cerca del punto de aparición del mundo                                                                                                                                                                                                  |
| `noOceans`               | true/false                       | `true`                           | `true`: rechaza un sitio cuyo bioma central es un océano. `false`: se permite un sitio con centro oceánico                                                                                                                                                      |
| `biomes`                 | lista de ids de bioma            | ninguno                          | Filtro de biomas, como en las entradas de worldgen                                                                                                                                                                                                              |
| `biomeTypes`             | lista de tipos de bioma          | ninguno                          | Filtro de biomas por palabra de tipo, como `ocean` o `river`. Los temas añaden sus propios filtros                                                                                                                                                              |
| `biomesAreBlacklist`     | true/false                       | `false`                          | `true`: convierte `biomes` y `biomeTypes` en los biomas que hay que evitar. `false`: `biomes` y `biomeTypes` son los biomas permitidos                                                                                                                          |
| `at`                     | `[x, z]`, o una lista de ellos   | ninguno                          | Fija una mazmorra en coordenadas exactas de bloque. Omite `chance`, `minDistance` y el filtro de bioma, igual que `at` fija un mapa de estructuras                                                                                                              |
| `locateAs`               | texto                            | ninguno                          | Registra cada sitio con este nombre, para que `/locate <nombre>` lo encuentre. Funciona antes de que el chunk se genere                                                                                                                                         |
| `sizes`                  | lista de objetos de tamaño       | los cuatro tamaños integrados    | La tirada de tamaño de cada sitio. Ver la tabla de tamaños                                                                                                                                                                                                      |
| `shrink`                 | 0 a 100 por ciento               | `0`                              | Cada campo de nivel es este porcentaje más estrecho que el de encima, hasta un mínimo de la mitad de la huella                                                                                                                                                  |
| `surfaceBuffer`          | 0 a 64 bloques                   | `7`                              | Cobertura sólida entre el techo del nivel superior y la superficie                                                                                                                                                                                              |
| `minY`                   | coordenada y del bloque          | el suelo del mundo               | El piso más bajo que puede tener un nivel. Los niveles que ya no caben no se construyen                                                                                                                                                                         |
| `levelHeight`            | `[min, max]`, 4 a 64             | `[5, 8]`                         | Altura en bloques de un nivel, del suelo al techo. La altura tirada es por nivel. Las salas se ajustan a ella menos 2                                                                                                                                           |
| `roomSize`               | `[min, max]`, 3 a 64             | `[5, 15]`                        | Rango de ancho y fondo de las salas. Un mínimo por debajo del ancho del pasillo más 2 se sube a ese valor, y el log lo indica                                                                                                                                   |
| `corridor`               | `{ "width", "height" }`          | `{ 3, 3 }`                       | Tamaño de los enlaces entre salas. El ancho va de 1 a 5. La altura va de 2 hasta el `levelHeight` más bajo menos 2                                                                                                                                              |
| `loops`                  | 0 a 100 por ciento               | `25`                             | Enlaces extra entre salas, más allá del árbol de expansión, como proporción de los pares de vecinos posibles                                                                                                                                                    |
| `rolls`                  | objeto de elemento a grado       | ninguno                          | Grados para las 13 tiradas, como se listan abajo. Se tira una vez por mazmorra. Una tirada que se omite es `none`                                                                                                                                               |
| `roomKinds`              | lista de objetos de tipo de sala | un `hall`                        | Los tipos de sala y sus pesos. Ver Tipos de sala                                                                                                                                                                                                                |
| `entrance`               | objeto                           | `{ "types": ["simple"] }`        | Cómo llega la mazmorra a la superficie. Ver Entrada, jefe y pozos                                                                                                                                                                                               |
| `boss`                   | objeto                           | ninguno                          | La sala del jefe. Ver Entrada, jefe y pozos                                                                                                                                                                                                                     |
| `shafts`                 | lista de `type` o `type=weight`  | `ladder`                         | Los tipos de enlace entre niveles: `ladder`, `spiral` y `stairs`                                                                                                                                                                                                |
| `difficulty`             | nombre de preset u objeto        | `"norm"`                         | Cuántas salas tienen monstruos, cómo suben los rangos y con qué frecuencia aparecen los generadores. Ver la tabla de presets                                                                                                                                    |
| `support`                | objeto, `true` o `false`         | `{ "depth": 8 }`                 | Hasta qué profundidad se rellena una columna desde un suelo sobre aire o líquido. `false` apaga la pasada                                                                                                                                                       |
| `decay`                  | objeto                           | `{ "base": 15, "perDepth": 20 }` | Fuerza de los bloques de desgaste: `base` es el inicio y `perDepth` se suma con la profundidad. Cada uno va de 0 a 100                                                                                                                                          |
| `levelRules`             | lista                            | ninguno                          | Anulaciones por profundidad. Ver Reglas de profundidad                                                                                                                                                                                                          |
| `respawn`                | objeto                           | ninguno                          | El mismo objeto que en Estructuras que reaparecen. Se aplica a toda la mazmorra                                                                                                                                                                                 |

El objeto de tamaño fija la forma de cada tamaño. Las claves de un tamaño son:

```json
{ "sizes": [
  { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20] },
  { "name": "medium", "weight": 25, "footprint": 112, "levels": [4, 7], "rooms": [15, 30] },
  { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] },
  { "name": "vast", "weight": 20, "footprint": 176, "levels": [8, 11], "rooms": [25, 50] }
] }
```

| Clave         | Tipo                  | Por defecto                          | Qué hace                                                                                                                                                                                                                                                                                            |
| ------------- | --------------------- | ------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | texto                 | `size` y su posición                 | Nombre en los logs                                                                                                                                                                                                                                                                                  |
| `weight`      | 1 a 1000000           | `1`                                  | La parte del tamaño en la tirada de tamaño                                                                                                                                                                                                                                                          |
| `footprint`   | 48 a 176 bloques      | `112`                                | Lado del campo cuadrado donde se asientan los niveles                                                                                                                                                                                                                                               |
| `levels`      | `[min, max]`, 1 a 64  | `[4, 7]`                             | Número de niveles, tirado uniformemente                                                                                                                                                                                                                                                             |
| `rooms`       | `[min, max]`, 1 a 400 | `[15, 30]`                           | Salas por nivel, tiradas uniformemente                                                                                                                                                                                                                                                              |
| `maxRoomSize` | de 3 a 64             | el máximo de `roomSize` del calabozo | Mayor anchura o profundidad de una sala lisa en este tamaño. No puede superar el máximo de `roomSize` del calabozo; por debajo de su mínimo se ignora. Las salas de plantilla y el `size` de un jefe conservan su propio tamaño, y un tipo de sala cuyo `minSize` es mayor se convierte en un salón |

Un preset de dificultad fija los valores por defecto del lado de monstruos de una mazmorra. Un objeto puede nombrar un `preset` como base y luego cambiar cualquiera de las claves de abajo.

```json
{ "difficulty": { "preset": "hard", "spawners": 40, "entranceMobs": false } }
```

| Preset o clave | Generadores | Promoción | Rango máximo | Rango de nodo | Rango del jefe | Bloques por generador | Monstruos de entrada |
| -------------- | ----------- | --------- | ------------ | ------------- | -------------- | --------------------- | -------------------- |
| `baby`         | 30          | 0         | 0            | 0             | 0              | 371                   | `false`              |
| `noob`         | 40          | 10        | 1            | 1             | 1              | 248                   | `false`              |
| `norm`         | 50          | 20        | 1            | 1             | 2              | 180                   | `false`              |
| `hard`         | 60          | 30        | 2            | 2             | 3              | 136                   | `true`               |
| `nuts`         | 70          | 50        | 2            | 2             | 4              | 50                    | `true`               |

Cada clave que un objeto omite viene de su preajuste, y de `norm` cuando no nombra ninguno. Los tiers van de 0 en `common` a 4 en `boss`.

| Clave              | Tipo             | Por defecto     | Qué hace                                                                                                                                                                                                             |
| ------------------ | ---------------- | --------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `preset`           | nombre de preset | `norm`          | El preset que cambian las demás claves                                                                                                                                                                               |
| `spawners`         | 0 a 100          | desde el preset | Porcentaje de salas que tienen monstruos                                                                                                                                                                             |
| `promote`          | 0 a 100          | desde el preset | Probabilidad por paso, en porcentaje, de que el rango de monstruo de una sala suba uno                                                                                                                               |
| `maxTier`          | 0 a 4            | desde el preset | El rango más alto al que la promoción lleva una sala común. Ninguna sala del nivel más profundo queda por debajo de la mitad de este, redondeada hacia abajo, y los niveles de arriba suben hacia ese valor a la par |
| `nodeTier`         | 0 a 4            | desde el preset | El rango más bajo de las salas donde se juntan varios caminos                                                                                                                                                        |
| `bossTier`         | 0 a 4            | desde el preset | El rango más alto al que la promoción lleva esas salas de unión. La sala del jefe toma su rango del monstruo jefe                                                                                                    |
| `blocksPerSpawner` | 1 a 100000       | desde el preset | Densidad de generadores, en bloques de mazmorra por generador                                                                                                                                                        |
| `entranceMobs`     | true o false     | desde el preset | `true`: la sala de entrada recibe monstruos cuando su tipo de sala no fija un número de generadores. `false`: en ese caso no recibe ninguno                                                                          |

Las 13 tiradas nombran cada una una característica. Un grado fija la probabilidad de que la característica aparezca, como muestra la siguiente tabla.

```json
{ "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" } }
```

| Tirada        | Qué controla                                                                                                                             |
| ------------- | ---------------------------------------------------------------------------------------------------------------------------------------- |
| `outside`     | Una sala puede abrir un hundimiento hacia la superficie                                                                                  |
| `liquids`     | Charcos en fosas y en algunas salas                                                                                                      |
| `subrooms`    | Muros divisorios que parten una sala en dos                                                                                              |
| `islands`     | Islas que se levantan en las fosas                                                                                                       |
| `pillars`     | Pilares en las salas                                                                                                                     |
| `symmetry`    | Un gemelo espejo de un pilar o de un charco                                                                                              |
| `variability` | Una sala puede elegir otra variante de bloque de su tema                                                                                 |
| `degeneracy`  | Cuánto desgaste reciben los bloques de la sala                                                                                           |
| `complexity`  | Cuántas características intenta conseguir cada sala                                                                                      |
| `vertical`    | Cuánto varía la altura de las salas dentro de un nivel, y con qué frecuencia una sala se hunde uno o dos bloques bajo el suelo del nivel |
| `entrances`   | Pozos extra desde otras salas del nivel superior hasta la superficie, que se usan cuando `entrance.extra` no está fijado                 |
| `fences`      | Vallas alrededor de fosas y hundimientos                                                                                                 |
| `naturals`    | Un salón de caja simple se convierte en una sala de cueva                                                                                |

| Grado    | Probabilidad |
| -------- | ------------ |
| `none`   | 0            |
| `few`    | 10           |
| `some`   | 30           |
| `plenty` | 50           |
| `heaps`  | 90           |
| `always` | 100          |

Un grado también se escribe como objeto de pesos, como `{ "none": 5, "few": 30 }`, que tira un grado por mazmorra según el peso. Un objeto con todos los valores en cero es un error y se ignora.

### Tipos de sala

Los tipos de sala fijan lo que tiene cada sala. Una mazmorra sin `roomKinds` recibe un solo tipo `hall` simple.

```json
{ "roomKinds": [
  { "kind": "hall", "weight": 10 },
  { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
    "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" },
  { "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "maxPerLevel": 1 }
] }
```

| Clave                  | Tipo                                               | Por defecto                 | Qué hace                                                                                                                                                                                                |
| ---------------------- | -------------------------------------------------- | --------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`                 | texto                                              | obligatorio                 | El nombre en los logs. `hall` es la sala simple                                                                                                                                                         |
| `weight`               | 1 a 1000000                                        | `1`                         | La parte del tipo en la tirada de cada sala                                                                                                                                                             |
| `minLevel`, `maxLevel` | 0 a 64                                             | cualquier nivel             | Los niveles donde puede aparecer, contando desde arriba en 0                                                                                                                                            |
| `maxPerDungeon`        | 0 a 100000                                         | ninguno                     | El máximo de salas de este tipo en una mazmorra. Se aplica al planificar, así que el tope se cumple exacto                                                                                              |
| `maxPerLevel`          | 0 a 100000                                         | ninguno                     | El máximo de salas de este tipo en un nivel                                                                                                                                                             |
| `minSize`              | `[x, z]`                                           | el mínimo de tamaño de sala | La huella más pequeña que necesita el tipo. Una sala en un hueco demasiado pequeño cae a `hall`                                                                                                         |
| `height`               | `[min, max]`, 3 a 64                               | la altura del nivel menos 2 | Altura interior de la sala                                                                                                                                                                              |
| `shapes`               | lista de `type` o `type=weight`                    | `box`                       | La forma de la sala: `box`, `pillared`, `ring`, `pit`, `cross` o `cave`                                                                                                                                 |
| `templates`            | lista de `id` o `id=weight`                        | ninguno                     | Plantillas de estructura para este tipo. Cada sala del tipo tira una. Ver Plantillas en mazmorras                                                                                                       |
| `yOffset`              | -64 a 64                                           | `0`                         | Cuánto por encima del suelo del nivel está la fila 0 de la plantilla                                                                                                                                    |
| `turns`                | lista de `none`, `quarter`, `half`, `threequarter` | cualquiera                  | Los giros que puede tomar una plantilla, como en un imprint                                                                                                                                             |
| `decor`                | lista de nombres de decorador                      | ninguno                     | Los decoradores del tema que se ejecutan en la sala. Ver Decoradores del tema                                                                                                                           |
| `mobs`                 | texto                                              | `common`                    | El rango de monstruo o el grupo de aparición del tema para los generadores de la sala                                                                                                                   |
| `loot`                 | texto                                              | `basic`                     | El conjunto de botín del tema para los cofres de la sala                                                                                                                                                |
| `spawners`             | 0 a 100 por ciento, o `[min, max]`                 | desde `difficulty`          | Generadores por sala. Un número es una probabilidad, y un par es un rango de cantidad                                                                                                                   |
| `chests`               | 0 a 100 por ciento, o `[min, max]`                 | desde `difficulty`          | Cofres por sala, en las mismas formas que `spawners`                                                                                                                                                    |
| `rolls`                | objeto                                             | las tiradas de la mazmorra  | Grados que anulan solo para este tipo                                                                                                                                                                   |
| `decay`                | 0 a 100 por ciento, o true/false                   | `0`                         | Porcentaje que se suma a la fuerza de desgaste en las salas de este tipo. En un tipo con plantilla, `true` deja que el desgaste toque los bloques propios de la plantilla, cosa que por defecto no hace |
| `node`                 | true/false                                         | `false`                     | `true`: marca la sala como nodo, que recibe un rango de monstruo más alto y un cofre extra. `false`: la sala no es un nodo                                                                              |

### Entrada, jefe y pozos

```json
{ "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2", "mypack:crypt_gate"], "extra": "few" },
"boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss", "count": 2, "decor": ["carpet", "lamps"] },
"shafts": ["ladder=2", "spiral=2", "stairs=1"] }
```

| Clave                       | Tipo                                                   | Por defecto                                 | Qué hace                                                                                                                                                   |
| --------------------------- | ------------------------------------------------------ | ------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entrance.types`            | lista de `simple`, `spiral` o `toproom`, con `=weight` | `simple`                                    | Cómo llega la parte alta de la mazmorra a la superficie                                                                                                    |
| `entrance.topRoomTemplates` | lista de `id` o `id=weight`                            | ninguno, un edificio procedural o una ruina | Plantillas para una sala superior. Se usan con `toproom`                                                                                                   |
| `entrance.extra`            | grado (ver la tabla de tiradas)                        | la tirada `entrances`                       | La probabilidad de un segundo pozo desde otras salas del nivel superior hasta la superficie                                                                |
| `boss.templates`            | lista de `id` o `id=weight`                            | ninguno                                     | Plantillas para la sala del jefe                                                                                                                           |
| `boss.size`                 | `[min, max]`, 3 a 64                                   | ninguno                                     | Huella de la sala del jefe                                                                                                                                 |
| `boss.height`               | `[min, max]`, 3 a 64                                   | ninguno                                     | Altura interior de la sala del jefe                                                                                                                        |
| `boss.mob`                  | nombre de rango o de grupo de aparición                | `boss`                                      | Los monstruos del generador de la sala del jefe                                                                                                            |
| `boss.loot`                 | nombre de conjunto de botín                            | `boss`                                      | El conjunto de botín del único cofre de la sala del jefe                                                                                                   |
| `boss.decor`                | lista de nombres de decorador                          | ninguno                                     | Los decoradores del tema que se ejecutan en la sala del jefe, como hace `decor` en un tipo de sala. No se ejecutan en una sala de jefe hecha con plantilla |
| `boss.count`                | 1 a 16                                                 | `1`                                         | Generadores en la sala del jefe                                                                                                                            |
| `shafts`                    | lista de `type` o `type=weight`                        | `ladder`                                    | El tipo de enlace entre dos niveles: `ladder`, `spiral` o `stairs`                                                                                         |

Una mazmorra sin `boss` no tiene sala de jefe: cada sala del nivel inferior es una sala común.

### Reglas de profundidad

Una regla de nivel cambia algunas claves para los niveles desde una profundidad dada hacia abajo. `fromDepth` va de 0.0 en el nivel superior a 1.0 en el nivel inferior. Gana la última regla que esté en la profundidad de un nivel o por encima de ella, clave por clave.

```json
{ "levelRules": [
  { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "difficulty": { "spawners": 70 }, "decay": { "base": 35, "perDepth": 25 }, "lootBonus": 1 }
] }
```

| Clave        | Tipo                             | Por defecto            | Qué hace                                                                                         |
| ------------ | -------------------------------- | ---------------------- | ------------------------------------------------------------------------------------------------ |
| `fromDepth`  | 0.0 a 1.0                        | obligatorio            | La profundidad donde empieza la regla. Una regla sin ella, o fuera del rango, se omite           |
| `theme`      | id de tema                       | el tema de la mazmorra | El tema de estos niveles                                                                         |
| `rolls`      | objeto                           | ninguno                | Grados que anulan en estos niveles                                                               |
| `difficulty` | nombre de preset u objeto        | ninguno                | Una dificultad para estos niveles                                                                |
| `decay`      | objeto                           | ninguno                | Un objeto de desgaste para estos niveles                                                         |
| `lootBonus`  | número                           | ninguno                | Se suma a cada nivel de cofre de estos niveles                                                   |
| `roomKinds`  | lista de objetos de tipo de sala | ninguno                | Tipos de sala para estos niveles. Una regla con esta clave no añade el `hall` simple por defecto |

### Temas

Un tema es un aspecto: los bloques de cada parte de la mazmorra, los monstruos, el botín y los decoradores. El archivo del tema es un solo objeto.

```json
{
  "name": "Stone Crypt",
  "weight": 1,
  "dimensions": ["minecraft:overworld"],
  "biomeTypes": ["forest=3", "plains", "hills"],
  "notBiomeTypes": ["sandy"],
  "biomes": [],
  "notBiomes": ["minecraft:mushroom_fields"],
  "minY": 10,
  "maxY": 60,
  "blocks": {
    "walls": [ { "block": "minecraft:stone_bricks", "weight": 5 },
               { "block": "minecraft:mossy_stone_bricks", "weight": 2 } ],
    "floors": [ { "block": "minecraft:stone_bricks" } ],
    "ceilings": [ { "block": "minecraft:stone_bricks" } ],
    "pillars": [ { "block": "minecraft:stone_brick_slab" } ],
    "fencing": [ { "block": "minecraft:iron_bars" } ],
    "liquid": [ { "block": "minecraft:water" } ],
    "cave": [ { "block": "minecraft:cobblestone" } ],
    "air": [ { "block": "minecraft:air" } ],
    "support": [ { "block": "minecraft:cobblestone" } ],
    "decay": [ { "block": "minecraft:cracked_stone_bricks" }, { "block": "minecraft:cobblestone" },
               { "block": "minecraft:gravel" }, { "block": "minecraft:air" } ]
  },
  "mobs": {
    "common": ["minecraft:zombie=3", "minecraft:skeleton=3"],
    "hard": ["minecraft:cave_spider"],
    "brute": ["minecraft:creeper"],
    "elite": ["minecraft:witch"],
    "boss": ["mypack:crypt_lord"]
  },
  "spawnGroups": [
    { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "kinds": ["library"] }
  ],
  "loot": {
    "weak": [ { "table": "minecraft:chests/simple_dungeon", "weight": 1, "minLevel": 0, "maxLevel": 2 } ],
    "basic": [ { "table": "minecraft:chests/simple_dungeon", "minLevel": 0, "maxLevel": 6 } ],
    "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "minLevel": 2, "maxLevel": 6 } ],
    "boss": [ { "table": "mypack:chests/crypt_boss" } ],
    "library": [ { "table": "mypack:chests/books" } ]
  },
  "decorators": {
    "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
    "carpet": { "type": "floorPatch", "block": ["minecraft:red_carpet"], "percent": 60 },
    "cobweb": { "type": "scatter", "block": ["minecraft:cobweb"], "on": "ceiling", "per100": 4 }
  },
  "rolls": { "degeneracy": { "none": 50, "few": 5, "some": 15, "plenty": 50, "heaps": 10 } },
  "difficulty": "norm",
  "lootLevels": 6,
  "lootBonus": 0
}
```

| Clave                                                | Tipo                                          | Por defecto                | Qué hace                                                                                                                                                                                                                                                                                                                                     |
| ---------------------------------------------------- | --------------------------------------------- | -------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`                                               | texto                                         | el nombre del archivo      | Nombre en los logs                                                                                                                                                                                                                                                                                                                           |
| `weight`                                             | número                                        | `1`                        | La parte del tema en la tirada de temas de una mazmorra                                                                                                                                                                                                                                                                                      |
| `dimensions`, `dimensionsAreBlacklist`               | lista de ids, true/false                      | todas las dimensiones      | Filtro de dimensiones, como en una mazmorra                                                                                                                                                                                                                                                                                                  |
| `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` | listas, las entradas pueden ser `name=weight` | todos los biomas           | Filtro de biomas por nombre y por tipo, y las dos exclusiones. El peso es la parte de ese bioma, así que se puede armar un grupo por bioma a partir de varios temas                                                                                                                                                                          |
| `minY`, `maxY`                                       | coordenada y del bloque                       | los límites de la mazmorra | La franja donde deben caer los pisos superior e inferior de la mazmorra. Un sitio que no tiene espacio en ella pierde el tema                                                                                                                                                                                                                |
| `blocks`                                             | objeto de listas                              | `walls` obligatorio        | Las familias de bloques, como muestra la siguiente tabla. Cada entrada es un objeto de bloque                                                                                                                                                                                                                                                |
| `mobs`                                               | objeto de rango a lista                       | ninguno                    | Los monstruos de cada rango. Ver Rangos de mobs                                                                                                                                                                                                                                                                                              |
| `spawnGroups`                                        | lista                                         | ninguno                    | Grupos con nombre de monstruos, con un rango de profundidad y los tipos de sala donde aparecen                                                                                                                                                                                                                                               |
| `loot`                                               | objeto de conjunto a lista                    | ninguno                    | Las entradas de cofre de cada conjunto de botín. Ver Conjuntos de botín                                                                                                                                                                                                                                                                      |
| `lootLevels`                                         | 1 a 12                                        | `6`                        | El nivel de cofre más alto. El nivel del cofre sale de la profundidad, escalada a este valor, más `lootBonus`                                                                                                                                                                                                                                |
| `lootBonus`                                          | número                                        | `0`                        | Se suma a cada nivel de cofre del tema                                                                                                                                                                                                                                                                                                       |
| `swampy`                                             | true/false                                    | `false`                    | `true`: el suelo de cada sala corriente (no las de entrada, de jefe, de cueva o de foso, ni una sala hecha con plantilla) es el bloque `liquid` del tema, a nivel de la superficie por la que se camina. Los escalones de puerta, los pozos y los pilares se quedan secos. `false`: los suelos están secos                                   |
| `swampPercent`                                       | 1 a 100                                       | `100`                      | Se usa con `swampy`. La parte del suelo que es líquida. `100`: todo el suelo, como con `swampy` solo. Menos: charcos redondos sueltos de unos cinco bloques de ancho y un bloque de hondo, con suelo seco entre ellos, colocados según una semilla de la sala. Los escalones de puerta, los pozos y los pilares se quedan secos en todo caso |
| `decorators`                                         | objeto de nombre a decorador                  | ninguno                    | Decoradores que los tipos de sala, y el `boss` de la mazmorra, pueden nombrar en `decor`. Ver Decoradores del tema                                                                                                                                                                                                                           |
| `rolls`, `difficulty`, `decay`                       | como en una mazmorra                          | ninguno                    | Valores por defecto del tema. Gana el valor propio de la mazmorra y luego las reglas de profundidad                                                                                                                                                                                                                                          |
| `append`                                             | texto o lista de ids de tema                  | ninguno                    | Convierte el archivo en un añadido a esos temas. Ver Añadidos de tema                                                                                                                                                                                                                                                                        |

Un objeto de bloque toma `block`, que es el id del bloque, y opcionalmente `weight`, que por defecto es 1 y es al menos 1, y `properties`, que es un mapa de nombres de estado del bloque a valores. Cada mazmorra elige un bloque por familia, y la tirada `variability` deja que una sala elija otro.

Las familias de bloques y sus respaldos:

| Familia    | Se usa para                                                            | Si el tema no la incluye                    |
| ---------- | ---------------------------------------------------------------------- | ------------------------------------------- |
| `walls`    | Muros de las salas. Obligatoria en todos los temas                     | ninguno, el archivo se ignora               |
| `floors`   | Suelos de las salas                                                    | la familia `walls`                          |
| `ceilings` | Techos de las salas                                                    | la familia `walls`                          |
| `pillars`  | Pilares, y las piezas de pilar de las salas                            | la familia `walls`                          |
| `fencing`  | Vallas alrededor de fosas y hundimientos                               | la familia `walls`                          |
| `liquid`   | Charcos                                                                | agua                                        |
| `cave`     | Salas de cueva                                                         | la familia `walls`                          |
| `air`      | Espacio abierto dentro de salas y pasillos                             | aire                                        |
| `support`  | Columnas bajo un suelo sobre aire o líquido, y bajo la entrada         | la familia `floors`                         |
| `stairs`   | Pozos de escalera                                                      | escaleras de ladrillo de piedra             |
| `slabs`    | Pozos en espiral y de escalera, donde las escaleras necesitan una losa | una losa lisa de ladrillo de piedra         |
| `decay`    | Los bloques gastados, de leves a peores                                | ninguno, así que el desgaste no coloca nada |

```json
{ "blocks": {
  "walls": [ { "block": "minecraft:stone_bricks", "weight": 5 }, { "block": "minecraft:mossy_stone_bricks", "weight": 2 } ],
  "decay": [ { "block": "minecraft:cracked_stone_bricks" }, { "block": "minecraft:cobblestone" }, { "block": "minecraft:air" } ]
} }
```

#### Rangos de mobs

Los rangos de monstruo van en este orden, del 0 al 4: `common`, `hard`, `brute`, `elite` y `boss`. Un rango sin monstruos baja al siguiente rango inferior que tenga alguno. Si no queda ninguno, el generador no se coloca. El `mobs` de un tipo de sala nombra un rango o un grupo de aparición, y `difficulty` fija cuánto suben los rangos en las salas.

```json
{ "mobs": { "common": ["minecraft:zombie=3", "minecraft:skeleton=3"], "hard": ["minecraft:cave_spider"] } }
```

Una entrada de monstruo es un id de entidad, con un `=weight` opcional y un sufijo `{nbt}` opcional escrito tras el id. Un id que nada registra se omite de la tirada.

```json
{ "spawnGroups": [ { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "tier": "common", "kinds": ["library"] } ] }
```

| Clave                  | Tipo                              | Por defecto  | Qué hace                                                                                        |
| ---------------------- | --------------------------------- | ------------ | ----------------------------------------------------------------------------------------------- |
| `name`                 | texto                             | obligatorio  | El nombre que usa el `mobs` de un tipo de sala para elegir este grupo                           |
| `mobs`                 | lista de ids de entidad           | ninguno      | Los monstruos del grupo, como en un rango                                                       |
| `weight`               | número, al menos 1                | `1`          | La parte del grupo en la tirada                                                                 |
| `minDepth`, `maxDepth` | 0.0 a 1.0                         | `0.0`, `1.0` | El rango de profundidad donde aparece el grupo. Los dos se intercambian si se escriben al revés |
| `kinds`                | lista de nombres de tipo de sala  | cualquiera   | Los tipos de sala donde puede aparecer el grupo                                                 |
| `tier`                 | uno de los cinco nombres de rango | ninguno      | Un rango al que pertenecen los monstruos del grupo. Un rango desconocido se descarta            |

#### Conjuntos de botín

Cada conjunto de botín es una lista de entradas. Un cofre toma sus entradas del conjunto que nombra su sala, que es `basic` por defecto para una sala y `boss` para la sala del jefe. Los conjuntos `weak`, `basic`, `treasure` y `boss` son los integrados, y un pack puede añadir los suyos.

```json
{ "loot": { "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "weight": 2, "minLevel": 2, "maxLevel": 6 } ] } }
```

| Clave      | Tipo                 | Por defecto     | Qué hace                                                                               |
| ---------- | -------------------- | --------------- | -------------------------------------------------------------------------------------- |
| `table`    | id de tabla de botín | obligatorio     | La tabla de botín, de vanilla o del pack, que tira el cofre                            |
| `weight`   | número, al menos 1   | `1`             | La parte de la entrada entre las que permite el nivel del cofre                        |
| `minLevel` | 0 o más              | `0`             | El nivel de cofre más bajo en que se usa la entrada                                    |
| `maxLevel` | número               | cualquier nivel | El nivel de cofre más alto en que se usa la entrada. No puede ser menor que `minLevel` |

#### Decoradores del tema

Un decorador es un objeto con un `type`, un `block` (un id, o una lista de ids) y los números que su tipo lee. Un tipo de sala ejecuta los decoradores que nombra en `decor`.

```json
{ "decorators": {
  "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
  "lamps": { "type": "torchLine", "block": ["minecraft:torch"], "gap": 6, "height": 2 },
  "carpet": { "type": "floorPatch", "block": ["minecraft:red_carpet", "minecraft:blue_carpet", "minecraft:lime_carpet"], "percent": 100, "pick": "room" },
  "gallery": { "type": "painting", "art": ["minecraft:pool", "minecraft:sea", "minecraft:sunset"], "gap": 5 },
  "loot": { "type": "fill", "loot": "treasure", "per100": 3 }
} }
```

| Clave  | Valor           | Por defecto | Qué hace                                                                                                                                                                                                                                                              |
| ------ | --------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pick` | `cell` o `room` | `cell`      | Cómo se usa una lista `block` con varias entradas. `cell`: cada bloque colocado elige su propia entrada, así que se mezclan. `room`: cada sala elige una entrada y todos los bloques de este decorador en esa sala la usan, por ejemplo un color de alfombra por sala |

| Tipo         | Números que lee (por defecto)    | Qué coloca                                                                                                                                                                                                                                                                                                                |
| ------------ | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `wallLine`   | `height` (1), `gap` (1)          | Tramos de cuatro bloques a lo largo de los muros, cada uno de `height` de alto, con `gap` bloques entre tramos                                                                                                                                                                                                            |
| `floorPatch` | `percent` (10)                   | Bloques en el suelo en ese porcentaje de las celdas del suelo                                                                                                                                                                                                                                                             |
| `scatter`    | `per100` (3), `on` (floor)       | Bloques al azar en el suelo, el techo o los muros, con `per100` de probabilidad de 100 por celda                                                                                                                                                                                                                          |
| `pillarsRow` | `height` (3), `gap` (2)          | Una hilera de pilares por el centro de la sala, de `height` de alto, separados por `gap`                                                                                                                                                                                                                                  |
| `bannerLine` | `gap` (4), `height` (2)          | Bloques colgados de los muros cada `gap` bloques, a `height` sobre el suelo                                                                                                                                                                                                                                               |
| `torchLine`  | `gap` (4), `height` (2)          | Antorchas colgadas de los muros de la misma forma que una línea de estandartes                                                                                                                                                                                                                                            |
| `painting`   | `gap` (4), `height` (2), `art`   | Cuadros colgados de los muros cada `gap` bloques, a `height` sobre el suelo. No necesita `block`. `art` es el id de un cuadro o una lista de ellos, y en cada sitio se usa uno que quepa en el muro. Sin `art` se usan todos los cuadros que puede colocar un jugador. Con `pick` en `room`, cada sala usa un solo cuadro |
| `fill`       | `per100` (3), `loot` obligatorio | Cofres en las celdas de muro, con `per100` de probabilidad de 100 por celda, llenados desde el conjunto de botín nombrado                                                                                                                                                                                                 |

Un `fill` sin `loot` se omite, y un `on` de `scatter` que no sea `floor`, `ceiling` o `wall` se descarta, así que la dispersión cae en el suelo.

### Añadidos de tema

Un añadido suma a uno o más temas sin reemplazarlos. Su archivo tiene una clave `append`, y las claves que escribe se fusionan en cada tema nombrado.

```json
{
  "append": ["mypack:stone_crypt", "mypack:mossy_crypt"],
  "blocks": {
    "walls": [ { "block": "minecraft:mossy_stone_bricks", "weight": 4 } ],
    "remove:decay": [ { "block": "minecraft:air" } ]
  },
  "mobs": { "boss": ["mypack:crypt_lord_2"] },
  "lootBonus": 1
}
```

- Los añadidos se aplican después de que carguen todos los temas base de todos los packs, en el orden de sus claves de recurso, así que el resultado no depende del orden de los archivos.
- En un añadido, las claves de lista se suman a: familias de `blocks`, rangos de `mobs`, conjuntos de `loot`, `decorators`, `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` y `spawnGroups`.
- Una clave de lista llamada `remove:` seguida de su clave quita entradas en lugar de sumarlas. `"remove:walls"` quita una entrada de muros por su id de bloque, y `"remove:decorators"` quita un decorador por nombre.
- Las claves escalares reemplazan el valor base solo cuando el añadido las escribe: `weight`, `minY`, `maxY`, `lootLevels` y `lootBonus`. Las claves `rolls`, `difficulty` y `decay` también reemplazan, cuando se escriben.
- `name`, `dimensions` y `dimensionsAreBlacklist` se quedan como los tiene el tema base.
- Un añadido cuyo destino no nombra ningún tema de ningún pack se omite con un error en el log. Un añadido que dejaría un tema sin muros no se aplica.

### Colocar mazmorras

Los sitios se eligen a partir de la semilla del mundo. Un sitio se rechaza cuando falla un filtro, y un sitio rechazado se salta en lugar de reintentarse. Los filtros de bioma, dimensión y altura son los de la mazmorra, y un tema añade los suyos en sus `dimensions`, sus listas de biomas y en `minY` y `maxY`.

- `dimensions` y `biomes` filtran dónde puede generarse la mazmorra, igual que las entradas de worldgen.
- `noOceans` rechaza un sitio cuyo bioma central es un océano. Su valor por defecto es `true`.
- `minDistance` separa los sitios de una mazmorra. `group` permite que varias mazmorras compartan esa separación, y cada una conserva el mayor `minDistance` del grupo.
- `at` fija copias en coordenadas exactas y omite `chance`, `minDistance` y el filtro de bioma.
- `locateAs` registra cada sitio con un nombre para `/locate`. Encuentra un sitio incluso antes de que el chunk se haya generado.

Una mazmorra reclama solo la huella de su entrada, así que las aldeas se mantienen lejos de ella. Para saber cómo se encuentra una estructura colocada y cómo se organiza el mapa, ver [Dónde puede generarse](#dónde-puede-generarse) y [Localizar estructuras colocadas](#localizar-estructuras-colocadas).

### Plantillas en mazmorras

Un tipo de sala puede nombrar plantillas `.nbt` de `<namespace>/structures/` del pack. Cada sala de ese tipo tira una plantilla según su peso. La sala toma el tamaño de la plantilla, girado según el giro de la sala, y los giros que puede tomar figuran en `turns`. La fila 0 de la plantilla queda `yOffset` bloques por encima del suelo del nivel. Para ver cómo se escriben y colocan las plantillas, ver [Colocación de plantillas](#colocación-de-plantillas).

```json
{ "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "turns": ["none", "half"], "yOffset": 1, "maxPerLevel": 1 }
```

### Mazmorras que reaparecen

Una mazmorra toma el mismo objeto `respawn` que una estructura, y el reinicio se aplica a toda la mazmorra. Cada porción de chunk de la mazmorra se registra como su propia reconstrucción, así que un reinicio espera a que cada chunk esté cargado, igual que con cualquier estructura. Ver [Estructuras que reaparecen](#estructuras-que-reaparecen) para lo que hace cada clave.

### Notas

- Una mazmorra se escribe un chunk a la vez, y ningún chunk carga ni genera sus vecinos para terminar su parte.
- La misma semilla da la misma mazmorra, y el tema y el tamaño de un sitio salen de la semilla del mundo.
- Una `depth` en una regla de nivel o en un grupo de aparición es una fracción de 0.0 en el nivel superior a 1.0 en el inferior, no una cantidad de bloques.
- Los `biomeTypes` de un tema son palabras de tipo sin importar mayúsculas o minúsculas, como `ocean`, `forest` y `plains`, o un id de etiqueta de bioma como `minecraft:is_forest`.

## Parcelas de aldea

*generación del mundo*

`<namespace>/villages/*.json`

La ruta del archivo es el nombre de la parcela, que `villagePieces` puede nombrar para conservarla o descartarla.

Un archivo aquí añade una pieza que pueden construir las ciudades y aldeas del pack. Hay dos clases, que se eligen con `type`.

Se muestran todas las claves a la vez. Un archivo real escribe solo las que necesita. Una clave marcada para un tipo solo la lee ese tipo.

```json
{
  "type": "farm",
  "weight": 3,
  "leastCount": 1,
  "mostCount": 4,
  "width": 7,
  "height": 4,
  "depth": 9,
  "apron": 2,
  "crops": ["simplecorn:corn", "minecraft:wheat"],
  "edge": "minecraft:oak_log",
  "soil": "minecraft:farmland",
  "water": true,
  "rowWidth": 2,
  "structure": "mypack:blacksmith_shed",
  "integrity": 100,
  "lootTable": "minecraft:chests/village/village_toolsmith",
  "villagers": 2,
  "villagerEntity": "mypack:jeweller",
  "villagerX": 1,
  "villagerY": 1,
  "villagerZ": 1,
  "ground": "minecraft:dirt",
  "requires": ["mypack"]
}
```

### Cada parcela

*parcelas de aldea*

| Clave        | Usada por | Valor                                             | Por defecto      | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------ | --------- | ------------------------------------------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`       | todos     | `farm` o `template`                               | `farm`           | Qué clase de parcela                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `weight`     | todos     | entero                                            | `3`              | Con qué frecuencia se elige esta parcela frente a las demás del pack                                                                                                                                                                                                                                                                                                                                                                                            |
| `leastCount` | todos     | entero                                            | `1`              | Mínimo por distrito: un distrito sitúa parcelas a lo largo de sus calles hasta un tope sorteado entre el menor `leastCount` y el mayor `mostCount` de las parcelas que puede construir, ambos aumentados en 16, o en una treintaidosava parte de `villagePlotsLeast` cuando esta sea mayor, mientras una ciudad crece. Las parcelas situadas detrás de otras parcelas no cuentan                                                                                |
| `mostCount`  | todos     | entero                                            | `4`              | El límite superior de ese sorteo                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `width`      | todos     | entero                                            | `7`              | Tamaño a lo ancho de la calle                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `height`     | todos     | entero                                            | `4`              | Altura despejada sobre el suelo                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `depth`      | todos     | entero                                            | `9`              | Tamaño en dirección opuesta a la calle                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `apron`      | todos     | entero                                            | `2`              | Cuánto puede desviarse el suelo respecto al nivel de la calle bajo la parcela antes de que se rechace o se deslice a lo largo de su calle: esa cantidad de bloques de relleno bajo ella, o de corte en una elevación sobre ella, y no más que eso entre su esquina más alta y la más baja. Una parcela ancha en colinas necesita más. Si lo pones alto, la parcela se aterraza directamente en una pendiente, lo que en el lugar equivocado se come una montaña |
| `ground`     | todos     | nombre de bloque                                  | `minecraft:dirt` | Lo que se compacta debajo en una pendiente                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `requires`   | todos     | lista de ids de mod o espacios de nombres de pack | ninguno          | La parcela se omite salvo que estén presentes todos                                                                                                                                                                                                                                                                                                                                                                                                             |

Las parcelas son lo que construyen las ciudades propias del pack a lo largo de sus calles, y cada parcela de plantilla se une además a las aldeas del propio juego como una de sus casas, con la entrada en el centro de su fachada. Sin ningún archivo de parcelas, una ciudad construye las casas de aldea del propio juego para el tipo de aldea del bioma de cada distrito. `weight` decide cuál de tus parcelas se elige cuando una calle pide una, y `villagePieces` en los ajustes de `villages` nombra las parcelas que conserva una plantilla, como `mypack:smithy`, `smithy` o la estructura que construye la parcela. Cómo se trazan, decoran, tienden sobre puentes, excavan en túneles y dotan de vías las propias calles lo definen los ajustes `village*` de [Qué hace cada grupo](09-control-1.md#qué-hace-cada-grupo).

### Granjas

*parcelas de aldea*

Una `farm` es un campo descrito en lugar de programado: una parcela del tamaño que pidas, bordeada con un bloque, rellena con filas de tierra separadas por canales de agua y plantada con un cultivo elegido por bloque de tu lista.

```json
{
  "type": "farm",
  "weight": 3,
  "width": 7,
  "depth": 9,
  "crops": ["simplecorn:corn"],
  "edge": "minecraft:oak_log",
  "water": true,
  "rowWidth": 2
}
```

| Clave      | Usada por | Valor                      | Por defecto          | Qué hace                                                                  |
| ---------- | --------- | -------------------------- | -------------------- | ------------------------------------------------------------------------- |
| `crops`    | farm      | lista de nombres de bloque | trigo                | Se planta uno por bloque, en una fase de crecimiento aleatoria            |
| `edge`     | farm      | nombre de bloque           | `minecraft:oak_log`  | El marco alrededor de la parcela                                          |
| `soil`     | farm      | nombre de bloque           | `minecraft:farmland` | De qué están hechas las filas                                             |
| `water`    | farm      | booleano                   | `true`               | `true`: pone un canal de agua entre las filas. `false`: sin canal de agua |
| `rowWidth` | farm      | entero                     | `2`                  | Cuánto mide de ancho cada fila de tierra                                  |

### Construido a partir de plantillas

*parcelas de aldea*

Una `template` coloca en su lugar una de tus estructuras `.nbt`, girada para mirar hacia la calle.

```json
{
  "type": "template",
  "weight": 2,
  "width": 9,
  "height": 6,
  "depth": 9,
  "structure": "mypack:blacksmith_shed",
  "orderSign": "Mine",
  "orderX": 3,
  "orderY": 1,
  "orderZ": 2
}
```

Una `template` cuya `structure` nombra uno de tus [mapas de estructuras](#mapas-de-estructuras) coloca todo el compuesto como la parcela. El tamaño de la parcela proviene entonces del mapa, su huella y sus capas apiladas multiplicadas por la celda, así que `width`, `height`, `depth` e `integrity` no se leen. Las capas anteriores al `ground` del mapa excavan hacia abajo como sótanos, y las celdas de paleta con peso siguen sorteándose por edificio, de modo que dos torres del mismo mapa pueden diferir.

```json
{
  "type": "template",
  "weight": 2,
  "structure": "mypack:castle",
  "villagers": 4
}
```

| Clave            | Usada por | Valor            | Por defecto | Qué hace                                                                                                                                                               |
| ---------------- | --------- | ---------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`      | template  | `namespace:name` | ninguno     | La plantilla que se coloca, o uno de tus mapas de estructuras, que entonces fija el tamaño de la parcela                                                               |
| `integrity`      | template  | 1 a 100          | `100`       | Porcentaje de los bloques de la plantilla que aparecen                                                                                                                 |
| `lootTable`      | template  | `namespace:path` | ninguno     | La tabla de botín con la que se rellena cada cofre de la plantilla colocada la primera vez que se abre. Una parcela que nombra un mapa de estructuras se deja tal cual |
| `respawn`        | template  | objeto           | ninguno     | Devuelve la parcela cuando los jugadores la han despejado. [Estructuras que reaparecen](#estructuras-que-reaparecen)                                                   |
| `villagers`      | todos     | entero           | `0`         | Cuántos habitantes genera la parcela                                                                                                                                   |
| `villagerEntity` | todos     | `namespace:name` | un aldeano  | Quién vive allí, como una variante de entidad propia                                                                                                                   |
| `villagerX`      | todos     | entero           | `1`         | Dónde aparecen, a lo ancho de la parcela                                                                                                                               |
| `villagerY`      | todos     | entero           | `1`         | Dónde aparecen, sobre el suelo                                                                                                                                         |
| `villagerZ`      | todos     | entero           | `1`         | Dónde aparecen, hacia el interior de la parcela                                                                                                                        |
| `profession`     | todas     | `namespace:name` | aleatoria   | La profesión que tiene cada aldeano de la parcela. Una parcela que nombra una profesión genera aldeanos corrientes cuando `villagerEntity` está vacío                  |
| `orderSign`      | template  | cadena           | ninguno     | La palabra `sign` de una orden, sin distinguir mayúsculas. La parcela levanta ese cartel y la orden se abre en el cofre junto a él, solo para trabajadores libres      |
| `orderX`         | template  | entero           | `1`         | Dónde está el cartel, a lo ancho de la parcela                                                                                                                         |
| `orderY`         | template  | entero           | `1`         | Dónde está el cartel, sobre el suelo                                                                                                                                   |
| `orderZ`         | template  | entero           | `1`         | Dónde está el cartel, hacia el interior de la parcela                                                                                                                  |

## Mapas de trazado de ciudades

*generación del mundo*

Un mapa de ciudad dibuja el plano de calles de una ciudad sobre una cuadrícula, un carácter por celda, y la ciudad se traza a partir del dibujo en lugar de sortear uno. Las calles, plazas y parcelas salen como las mismas piezas que usa una ciudad sorteada, así que toda opción de calles, puente, túnel, metro, alcantarilla, farola y pieza central de plaza se aplica sin cambios. La plantilla de mundo nombra el mapa en `villageLayout`.

`<namespace>/citymaps/*.json`

```json
{
  "cell": 48,
  "settings": { "villagePathCenterBlock": "minecraft:red_concrete" },
  "palette": {
    "#": "street",
    "+": "plaza",
    "a": "alley",
    "T": ["mypack:tower_blue=1", "mypack:tower_gray=1"],
    "B": "mypack:block",
    "s": ["mypack:shop_blue=2", "mypack:shop_gray=1"],
    "g": "grow",
    "J": "junction",
    "b": "bulb",
    "E": { "kind": "elevated", "height": 8 },
    "W": { "kind": "street", "settings": { "villagePathExtraWidth": 8, "villagePathSidewalkWidth": 3 } }
  },
  "map": [
    "sss#BBB#sss",
    "sgs#BgB#sgs",
    "###+###+###",
    "BBB#TTT#BBB",
    "BgB#TgT#BgB",
    "###+###+###",
    "sss#BBB#sss"
  ]
}
```

| Ajuste     | Tipo   | Por defecto | Qué hace                                                                                                                                                                                                                                                 |
| ---------- | ------ | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cell`     | número | `48`        | El paso de la cuadrícula en bloques, de 8 a 128. Las calles discurren por el centro de sus celdas con el ancho de calle del pack y las parcelas se centran en las suyas, así que una celda necesita la parcela más ancha más espacio para dar a la calle |
| `palette`  | objeto | ninguno     | Qué traza cada carácter, detallado más abajo                                                                                                                                                                                                             |
| `map`      | lista  | ninguno     | Las filas, hasta 64 por 64 celdas. Una fila más corta que la más ancha queda abierta pasado su final                                                                                                                                                     |
| `settings` | objeto | ninguno     | Ajustes de ciudad solo para este mapa, con los nombres que usa una plantilla de mundo, como `villagePathCenterBlock`. Prevalecen sobre los de la plantilla, y los ajustes propios de un bioma siguen prevaleciendo sobre ellos                           |

| Valor                                                                   | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ----------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"#": "street"`                                                         | Una serie de celdas de calle a lo largo de una fila o columna se convierte en una sola calle con el ancho del pack. Donde una serie de fila cruza una de columna, el cruce se pinta como cualquier otro. Una celda de calle aislada, sin serie en ninguno de los ejes, se traza como un tramo corto a lo largo de la fila                                                                                                                                                                                                                                                   |
| `"+": "plaza"`                                                          | Una plaza con su pieza central. Las series atraviesan las celdas de plaza, así que las calles confluyen en la plaza, y una plaza en un cruce levanta su pieza central `villageWellStructure` en medio del cruce como una rotonda. La primera plaza del archivo es el centro de la propia ciudad, lo que ancla el mapa al lugar donde se funda la ciudad; un mapa sin plaza se centra allí                                                                                                                                                                                   |
| `"a": "alley"`                                                          | Una serie estrecha. Los edificios dan a ella, pero no conecta nada, la regla del callejón de siempre                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `"J": "junction"`                                                       | Una celda de calle trazada en ambas direcciones, de modo que allí se levanta un cruce incluso donde el dibujo la atraviesa en un solo sentido. El brazo que la cruza mide una celda                                                                                                                                                                                                                                                                                                                                                                                         |
| `"b": "bulb"`                                                           | Una celda de calle que termina en un fondo de saco. Cuando un mapa tiene una celda bulb, solo los extremos de calle situados en celdas bulb obtienen uno; un mapa sin ninguna da fondo de saco a tres de cada cuatro extremos muertos, sorteados según la semilla del mundo. Un fondo de saco solo se asienta donde no haya parcela, otra calle, vía férrea ni pieza central de plaza a su alcance: se encoge para ajustarse, hasta un poco más ancho que la calle, y un extremo sin espacio en ningún tamaño sigue siendo un extremo normal                                |
| `"E": { "kind": "elevated", "height": 8 }`                              | Una celda de calle elevada sobre una plataforma situada `height` bloques (de 2 a 64) por encima del terreno más alto bajo su tramo de celdas elevadas contiguas, con una rampa de un bloque por fila en cada extremo. Un cruce de calles dentro del tramo se eleva con él, y las parcelas a lo largo de este permanecen en el suelo. Un tramo cuya plataforma o rampas alcanzarían una vía férrea o la pieza central de la plaza se queda a nivel, con una línea en el registro. Cualquier valor puede escribirse como objeto de este modo, con `kind` nombrando la palabra |
| `"W": { "kind": "street", "settings": { "villagePathExtraWidth": 8 } }` | Una calle trazada y pavimentada con sus propias claves de calle, que prevalecen sobre las del mapa y las de la plantilla. Su ancho sigue a su propio `villagePathExtraWidth`, `villagePathSidewalkWidth` y línea, y su superficie, líneas y aceras siguen a sus propias claves de bloque, de modo que una avenida o un camino se dibuja con una marca propia. Una serie toma las claves de su primera celda que defina alguna. Por ancha o estrecha que sea, una calle dibujada sigue siendo una calle: nunca se toma por un callejón                                       |
| `"T": "mypack:tower"`                                                   | Una celda de parcela, trazada a partir de esa definición de parcela, centrada en la celda y orientada hacia la calle más cercana                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `"T": ["mypack:a=3", "mypack:b=1"]`                                     | Lo mismo, sorteado por peso a partir de la semilla del mundo y la posición de la celda, de modo que el mismo mundo traza siempre la misma parcela allí                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `"g": "grow"`                                                           | Se deja al trazado sorteado, que rellena esas celdas y se extiende hacia fuera desde el mapa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `.` o `open`                                                            | Terreno abierto, no se traza nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

Cada mapa sortea una de las cuatro orientaciones a partir de la semilla del mundo y gira entero, así que un plano se lee igual desde cualquier lado. Las calles se trazan primero, de modo que una parcela que se solaparía con una calle u otra parcela se deja abierta con una línea en el registro, y un nombre de parcela que ningún pack proporciona deja su celda abierta del mismo modo. El mapa no cambia cómo se decoran las piezas: las claves de calle, `villageBlocks`, las farolas y la pieza central de la plaza se leen igual que en una ciudad sorteada.

## Ciudad continua

*generación del mundo*

Una ciudad continua no tiene borde. Con `villageCitySpacing` en `1`, cada distrito del mundo es una ciudad propia: una plaza con el pozo en su centro y calles que salen de ella y enlazan con las calles de los distritos de alrededor. La ciudad sigue generándose allá donde vayan los jugadores, sin campo abierto entre ciudades.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true,
    "villageCitySpacing": 1,
    "villageBlockSizes": ["32=3", "64=1"],
    "villagePlotsMost": 0,
    "villagePlotsBackRow": true
  }
}
```

| Ajuste                | Tipo                   | Por defecto | Qué hace                                                                                                                                                                                                       |
| --------------------- | ---------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation`   | booleano               | `false`     | `true`: traza las calles de ciudad propias de RDPL. Una ciudad continua lo necesita en `true`. `false`: no traza ninguna calle de ciudad                                                                       |
| `villageCitySpacing`  | entero, de 0 a 256     | `16`        | `1` hace de cada distrito una ciudad, y eso es lo que vuelve continua la ciudad. Un número mayor siembra ciudades separadas que terminan en su borde                                                           |
| `villageBlockSizes`   | lista de `size=weight` | vacío       | Qué profundidad tienen las manzanas entre calles paralelas, sorteada una vez por distrito, de modo que la ciudad mezcla cuadrículas finas y gruesas                                                            |
| `villagePlotsMost`    | entero, 0 o más        | `0`         | El máximo de parcelas que asienta un distrito. 0 no pone techo                                                                                                                                                 |
| `villagePlotsBackRow` | booleano               | `true`      | `true`: asienta una parcela detrás de cada parcela que da a una calle, para que también se edifique el interior de cada manzana. `false`: no asienta esa fila, así que el interior de cada manzana queda vacío |

Todos los demás ajustes de calles, desde los bloques de la calzada hasta farolas, puentes, túneles y alcantarillas, visten una ciudad continua como visten cualquier otra. `villagePlotsLeast` no tiene efecto, porque cada distrito ya es una ciudad entera. Un distrito cuyo plano contiene dos o menos parcelas y pozos queda vacío, como cualquier ciudad así de pequeña.

**Cómo se encuentran las calles.** Cada distrito traza su cruce principal, las dos calles que se cruzan en su pozo, en el mismo lugar dentro del distrito. Por eso las calles principales de los distritos vecinos se alinean en avenidas rectas que siguen por todo el mundo, y las calles que salen de cada plaza enlazan con las del distrito siguiente. El pozo de un distrito nunca se mueve, se tracen como se tracen sus vecinos.

**Lo que cuesta.** Cada chunk de una ciudad continua está edificado, así que el terreno nuevo cuesta en todas partes lo que cuesta el centro de una gran ciudad: colocar los edificios e iluminarlos. Un jugador que vuela deprisa adelanta a la generación, y la tasa de ticks baja mientras se generan distritos nuevos. Pregenerar el terreno donde empiezan los jugadores, con `pregenOnNewWorld` o `/rdplserver pregen`, y una distancia de visión moderada lo mantienen a raya, pero los TPS siguen más bajos que en un mundo normal mientras los jugadores exploran terreno nuevo. La partida guardada crece con el terreno explorado, como cualquier terreno edificado. El juego conserva como mucho 1024 planos de distrito en memoria y, cuando vuelve a necesitar uno que descartó, lo rehace a partir de la semilla, exactamente igual que antes.

## Retrogen

*generación del mundo*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": true,
    "adoptExistingChunks": false
  }
}
```

| Ajuste                | Tipo     | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                    |
| --------------------- | -------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`            | booleano | `false`     | `true`: pone al día los chunks guardados antes de que existiera una entrada, para cada entrada de worldgen marcada con `"retrogen": true`. `false`: los chunks que ya existen se dejan como están. Los chunks se marcan al generarse en ambos casos, así que poner `true` más tarde solo afecta a chunks anteriores al pack |
| `adoptExistingChunks` | booleano | `false`     | `true`: la primera vez que se ve un chunk antiguo, se sella como si este pack ya lo hubiera generado y nunca se pone al día. `false`: se pone al día como cualquier otro. Para rellenar un mundo existente, pon `retrogen` en `true` y este en `false`                                                                      |

Una entrada con `"retrogen": true` se genera en los chunks que se guardaron antes de añadirla. Cada chunk registra lo que ha recibido, así que nada se hace dos veces.

La marca de la entrada solo indica que una entrada es apta. Ponerse al día se aplica cuando el ajuste `retrogen` está en `true`, que un pack fija en su bloque `settings`, y su valor por defecto es `false`. Junto a él, `adoptExistingChunks` decide qué ocurre la primera vez que se ve un chunk antiguo: `true`, el chunk se sella como si este pack ya lo hubiera generado y nunca se pone al día; `false`, se pone al día como cualquier otro. Poner `retrogen` en `true` mientras `adoptExistingChunks` también está en `true` no hace nada, porque cada chunk antiguo se da por cubierto antes de poder entrar en la cola. Para rellenar un mundo existente, pon `retrogen` en `true` y `adoptExistingChunks` en `false` a la vez. `retrogenChunksPerTick` en la configuración, por defecto `2`, es cuántos chunks antiguos se ponen al día en cada tick.

```json
{
  "block": "mypack:ruby_ore",
  "size": 8,
  "attempts": 12,
  "minHeight": 8,
  "maxHeight": 48,
  "retrogen": true,
  "retrogenKey": "ruby_v1"
}
```

Cambiar `retrogenKey` en la configuración hace que todos los chunks vuelvan a ser aptos, lo que añade las nuevas vetas encima de las antiguas, de modo que la densidad se duplica. Es deliberado, y por eso la clave es manual.

## Pregeneración

*generación del mundo*

Crear el terreno de un mundo por adelantado, para que nadie genere chunks mientras juega: sin lag de chunks, con un tamaño en disco conocido y una sola espera al principio en lugar de una primera hora a trompicones.

Los primeros 12 chunks alrededor del punto de aparición siempre se encargan, digan lo que digan un pack, porque el juego crea exactamente esa cantidad por sí mismo antes de que entre nadie. `pregenOnNewWorld` fija hasta dónde llegar más allá, y el comando ejecuta una a mano.

`/rdplserver pregen <radius>` crea todos los chunks a esa distancia en chunks del lugar donde se ejecuta. `status` dice cuánto lleva y `stop` la termina. El terreno se pide al propio sistema de chunks del juego, `pregenChunksInFlight` chunks a la vez, un archivo de región de 32 por 32 chunks a la vez, con las regiones tomadas en anillos desde el centro y los chunks de una región entera a lo largo de una curva de Hilbert, terminando cada región antes de empezar la siguiente, y vuelve iluminado y terminado, así que no hay que ejecutar después ningún paso de iluminación.

Mientras una ejecución está en marcha todos quedan retenidos: convertidos en espectadores, inmovilizados, con una línea pulsante a media pantalla y el progreso en la barra de acción, el cielo quieto a su alrededor, toda criatura y máquina de todas las dimensiones congeladas, y la hora y el clima de la dimensión que se está creando detenidos donde estaban. El modo con el que llegó cada jugador se escribe en el jugador al retenerlo, así que una partida guardada a mitad de ejecución, un cierre inesperado o una reconexión nunca deja a nadie atrapado como espectador; al terminar la ejecución se devuelve exactamente el modo que se tomó, o el `worldGameMode` del pack cuando hay uno, supervivencia para `hardcore`. Un cliente con el mod ve la vista con niebla mientras está retenido y el logotipo aparece con un fundido después; un cliente vanilla ve la retención sencilla. Hasta dónde se ha creado cada dimensión se guarda en el mundo, así que un mundo terminado nunca vuelve a ejecutarse. El final se comunica a todos antes de hacer la copia de seguridad del mundo, y una ejecución iniciada desde la consola o un bloque de comandos informa de sus recuentos allí mismo.

En un pack estos van en el bloque `settings` de una [plantilla de mundo](06-the-world.md#plantillas-de-mundo), como cualquier otra clave de `chunks`. Se muestran todas, con `pregenBorderLimit` como única ausencia, porque solo la contiene la configuración:

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "pregenOnNewWorld": 63,
    "pregenDimensions": ["minecraft:overworld", "minecraft:the_nether"],
    "pregenAllDimensions": false,
    "pregenDimensionsWhenEntered": ["minecraft:the_end"],
    "pregenToBorder": false,
    "pregenResume": true,
    "pregenChunksInFlight": 32,
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackup": true,
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "",
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": true,
    "resetClearsExperience": true,
    "spawnChunkRadius": 128,
    "spawnChunkRadii": ["minecraft:overworld=64"],
    "welcomeSays": ["Welcome to Ruby World!", "minecraft:the_nether=Welcome to the Nether!"],
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": ["advancements"],
    "hiddenToasts": ["periodic_notification"]
  }
}
```

### Qué se crea

*pregeneración*

`config/resourcedatapackloader-common.toml`

```toml
[chunks]
pregenBorderLimit = 8192
```

| Clave                         | Qué hace                                                                                                                                                                                                                                                                            | Por qué fijarla                                                                                          |
| ----------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------- |
| `pregenOnNewWorld`            | Radio en chunks que se crea alrededor del punto de aparición antes de que nadie juegue. 12 es el mínimo y 0 significa ese mínimo y no nada, ya que el juego crea de todos modos 12 chunks alrededor del punto de aparición por su cuenta. Súbelo para llegar más lejos que el juego | Fija hasta dónde llega un pack más allá del terreno que el juego ya crea                                 |
| `pregenDimensions`            | Qué dimensiones se crean, por id, en orden, cada una alrededor de su propio punto de aparición                                                                                                                                                                                      | Añade el Nether, el End o tus propias dimensiones                                                        |
| `pregenAllDimensions`         | Todas las dimensiones que tiene el servidor en lugar de una lista, primero el Overworld y el resto por orden de id. `false`: solo se crean las dimensiones de `pregenDimensions`                                                                                                    | Packs con muchas dimensiones. Cuentan las dimensiones de todos los mods, así que ojo con el tamaño       |
| `pregenDimensionsWhenEntered` | Estas se crean la primera vez que alguien pone un pie en ellas, reteniendo de nuevo a todos hasta terminar                                                                                                                                                                          | Dimensiones que la mayoría de los jugadores no visita; quienes nunca van no pagan nada                   |
| `pregenToBorder`              | Rellena cada dimensión hasta su borde del mundo en lugar de un radio, centrado en el borde. `false`: el terreno se rellena hasta el radio que fija `pregenOnNewWorld`, alrededor del punto de aparición                                                                             | Mundos acotados                                                                                          |
| `pregenBorderLimit`           | Hasta dónde puede llegar un borde, en chunks en cada sentido, antes de que se rechace la ejecución. Solo en la configuración, nunca una clave de pack                                                                                                                               | Una protección contra una ejecución descontrolada; súbelo solo sabiendo el tiempo y el disco que permite |

Ejecútala tú mismo antes de publicar, con el radio que vas a publicar, de principio a fin. Los chunks crecen con el cuadrado del radio, 63 en cada sentido son dieciséis mil chunks, 500 son más de un millón, así que la carpeta de regiones y el tiempo real de tu mundo de prueba son las cifras honestas que poner delante de los jugadores. No publiques un radio que nunca se ha ejecutado.

### Cómo se comporta una ejecución

*pregeneración*

| Clave                  | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | Por qué fijarla                                                                       |
| ---------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------- |
| `pregenResume`         | Una ejecución detenida o interrumpida continúa donde se quedó. La dimensión, el centro y el radio de la ejecución se escriben en el guardado al empezar, y el recuento hasta el momento cada diez segundos, así que un cierre inesperado, un corte de luz o una salida a mitad de ejecución se reanudan a unos diez segundos de donde terminaron en la siguiente carga. Una ejecución detenida a propósito, por comando o por el vigilante de bloqueos, se queda detenida. `false`: la ejecución vuelve a empezar desde el principio | Ejecuciones largas en servidores; las pequeñas se reinician sin apenas coste sin esto |
| `pregenChunksInFlight` | Cuántos chunks pide la ejecución al juego a la vez. Más mantiene más ocupados los hilos de generación y al servidor menos receptivo para quien está retenido mirando                                                                                                                                                                                                                                                                                                                                                                 | Súbelo en un servidor vacío, bájalo en uno en el que se juega                         |

### Qué ven los jugadores

*pregeneración*

| Clave                                                          | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | Por qué fijarla                                                                                                                                        |
| -------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `pregenRunningSays`, `pregenFinishedSays`, `pregenStoppedSays` | Los mensajes de cada fase. El primero puede contener `%d` para el porcentaje y, después, `%s` para el nombre de la dimensión, o `%1$d` y `%2$s` para colocarlos en cualquier orden. Con sus valores por defecto hablan el idioma de cada jugador                                                                                                                                                                                                                                                                                                                                  | Reescríbelos con la voz de tu pack, nombra la dimensión cuando se crean varias, o silénciales                                                          |
| `pregenSpectatingSays`                                         | La línea de retención a media pantalla mientras se crea el terreno. Con su valor por defecto habla el idioma de cada jugador; vacía no muestra nada                                                                                                                                                                                                                                                                                                                                                                                                                               | Mantenla por debajo de unos treinta y cinco caracteres o las ventanas pequeñas la recortan                                                             |
| `pregenLogo`                                                   | Dónde se coloca el logotipo cuando termina la pregeneración: `left`, `center` o `right`, sobre el texto de media pantalla, visible unos segundos y luego desvaneciéndose con la niebla                                                                                                                                                                                                                                                                                                                                                                                            | Siempre se muestra; una palabra desconocida se lee como `center`                                                                                       |
| `welcomeSays`                                                  | El saludo verde, mostrado en cada inicio de sesión y tras la pregeneración. Una entrada simple es la línea para todas partes; una entrada `dimension=message` la sustituye para esa dimensión y además saluda a cada llegada allí, p. ej. `"minecraft:the_nether=Welcome to the Nether!"`. La dimensión también puede escribirse como el `0`, `-1` o `1` de 1.12.2, y no se saluda a nadie que llegue mientras se crea el terreno. Un mensaje vacío tras el `=` silencia esa dimensión; una lista vacía no muestra nada. Con su valor por defecto habla el idioma de cada jugador | Una línea simple nombra tu pack; añade líneas de dimensión para dar tema a cada mundo. Mantén las líneas por debajo de unos treinta y cinco caracteres |
| `saysCard`                                                     | Muestra las líneas que dice este mod, la bienvenida, la nota de creación de terreno que recibe un jugador que entra a mitad de ejecución y el final de la ejecución (el progreso en curso sigue en la barra de acción), y las líneas de amenaza, como una tarjeta en la esquina inferior derecha en lugar de en el chat. La tarjeta se desliza al entrar, permanece ocho segundos y se desvanece, y se muestra también sobre una pantalla abierta. `false`: las líneas van al chat                                                                                                | Actívalo cuando el chat esté saturado o las líneas deban leerse como parte del mundo y no como charla                                                  |
| `saysIcon`                                                     | Un ítem dibujado en la tarjeta, p. ej. `minecraft:compass`. Vacío no dibuja ninguno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | Dale a la tarjeta el emblema de tu pack                                                                                                                |
| `saysColor`                                                    | El color de fondo de la tarjeta en hexadecimal, p. ej. `1E2630`. Vacío usa un gris pizarra oscuro                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Combínalo con la paleta de tu pack                                                                                                                     |
| `saysImage`                                                    | Un PNG de los recursos de cliente del pack, p. ej. `rubyworld:textures/gui/card.png`, estirado sobre la tarjeta como fondo y dibujado sobre el color. Vacío no dibuja ninguno                                                                                                                                                                                                                                                                                                                                                                                                     | Dale a la tarjeta un panel pintado; mantén la imagen ancha y baja, se estira a lo que necesite el texto                                                |
| `saysBackground`                                               | `true`: dibuja el panel de la tarjeta, su borde y la franja de color, y el fondo oscuro tras la bienvenida y las notas en medio de la pantalla mientras un jugador está retenido. `false`: deja solo el texto, que conserva su sombra, y `saysImage` si hay uno                                                                                                                                                                                                                                                                                                                   | Deja que las líneas floten sobre el mundo, o que un `saysImage` pintado se sostenga solo                                                               |
| `saysFont`                                                     | La fuente en la que se dibuja el texto de la tarjeta, indicada como `namespace:name`, p. ej. `rubyworld:runes`. Vacío usa la fuente de RDPL, `resourcedatapackloader:rdpl`. El archivo que nombra se describe en Tarjetas                                                                                                                                                                                                                                                                                                                                                         | Dale a la tarjeta la tipografía propia de tu pack                                                                                                      |
| `toasts`                                                       | Cuáles de los avisos del juego, las ventanas emergentes de la esquina superior derecha, se muestran. `true` los muestra todos y `false` ninguno; una lista muestra solo las clases que nombra: `advancements`, `recipes` para las recetas desbloqueadas, `tutorial` para las pistas del tutorial, `system` para los avisos propios del juego y `other` para todo aviso que los demás no cubran, como los de otros mods. Por defecto no muestra ninguno. El cliente de un jugador toma el valor al entrar                                                                          | Conserva `["advancements"]` cuando tu pack guía a los jugadores con logros y el resto estorba                                                          |
| `hiddenToasts`                                                 | Avisos que nunca se muestran, aunque `toasts` muestre su clase. Un aviso del sistema se nombra por su id en minúsculas, como `periodic_notification`, y cualquier otro aviso por su nombre de clase completo, incluidos los de mods, como `net.minecraft.client.gui.components.toasts.TutorialToast`. El servidor envía la lista a cada jugador al entrar. Los nombres de avisos de vanilla aparecen debajo de esta tabla. Un id de sistema desconocido se registra como error en `logs/rdpl.log`, así que una errata aparece allí.                                               | Silencia los avisos que tu pack no quiera, como los que salen cada cierto tiempo                                                                       |

Nombres de avisos de vanilla para `hiddenToasts`. En 26.1.2 los ids del sistema son `narrator_toggle`, `world_backup`, `pack_load_failure`, `world_access_failure`, `pack_copy_failure`, `file_drop_failure`, `periodic_notification`, `low_disk_space`, `chunk_load_failure`, `chunk_save_failure` y `unsecure_server_warning`, 26.2, 26.3 y 26.4.1 añaden `friend_system_notification`. Los demás avisos son `AdvancementToast`, `RecipeToast` y `TutorialToast`, a los que 26.2, 26.3 y 26.4.1 suman `FriendToast`. `NowPlayingToast` no se puede ocultar en 26.x.

### Copia de seguridad y reinicio del mapa

*pregeneración*

| Clave                   | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | Por qué fijarla                                                                                                 |
| ----------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------- |
| `pregenBackup`          | Guarda una copia de seguridad intacta del mundo cuando termina la pregeneración, mientras los jugadores siguen retenidos. La generación se paga entonces una sola vez: un reinicio posterior, o un mundo nuevo con el mismo pack y semilla, restaura la copia en lugar de generar de nuevo, lo que es mucho más rápido que pregenerar dos veces. La copia se guarda fuera de la partida, en `rdpl-pristine/<world>` a su lado, para que las copias de otros mods no la arrastren y no aparezca en una carpeta que ellos gestionen. Una copia cuyos packs ya no coinciden con los cargados se descarta y se vuelve a guardar a partir del mundo actual, así que un cambio de pack nunca restaura el mapa de otro. `false`: no se hace ninguna copia, y un reinicio o un mundo nuevo vuelve a generar | `false`                                                                                                         |
| `pregenBackupSays`      | La línea a media pantalla que ven los jugadores mientras se hace esa copia, con el porcentaje a continuación. Vacía no muestra nada y la copia se hace en silencio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | `Pack requested world backup`                                                                                   |
| `resetSays`             | La línea a media pantalla que ven los jugadores mientras `/rdplserver reset` o el final de una ronda devuelve el mapa a su estado original. Vacía reinicia en silencio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | `Pack requested map reset`                                                                                      |
| `resetSendsTo`          | Adónde se lleva a los jugadores en un reinicio: `spawn`, una posición como `x,y,z` o `x,z`, donde la altura es una por encima del nivel del mar, o cualquiera de ellas tras `dimension:` para enviarlos a otro mundo, la dimensión por id o como el `0`, `-1` o `1` de 1.12.2, que es como un reinicio deja a todos en un vestíbulo en lugar de devolverlos a la arena                                                                                                                                                                                                                                                                                                                                                                                                                              | `spawn`                                                                                                         |
| `resetRuns`             | Una función que se ejecuta tras un reinicio que ha limpiado el mapa, nombrada `namespace:path`. Esto es lo que vuelve a construir la arena, ya que un pack que creó su mapa con una función puede simplemente ejecutarla por segunda vez. Vacía no ejecuta nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | vacío                                                                                                           |
| `resetClearsEntities`   | Elimina toda entidad que no sea un jugador. Mobs, ítems soltados y experiencia desaparecen, lo que deja el mapa como empezó. `false`: las entidades se quedan como están                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | `true`                                                                                                          |
| `resetClearsScores`     | Devuelve a cero todo objetivo que guarda el pack, para que una partida nueva empiece desde cero. Los propios equipos se conservan. `false`: los objetivos conservan sus puntuaciones                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | `true`                                                                                                          |
| `resetClearsInventory`  | Vacía el inventario de cada jugador, armadura y mano secundaria incluidas, para que una ronda empiece con lo que reparte el mapa y no con lo que dejó la anterior. El `gives` de un bando se reparte de nuevo justo después. `false`: los inventarios se conservan                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  | `false`                                                                                                         |
| `resetClearsExperience` | Devuelve la experiencia de cada jugador al nivel cero. `false`: la experiencia se conserva                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | `false`                                                                                                         |
| `resetClearsGates`      | Olvida los desbloqueos y recuentos de puerta de cada equipo, de modo que las puertas de equipo vuelven a empezar cerradas. Las puertas guardadas para un solo jugador o para todo el mundo no se tocan. `false`: las puertas se conservan.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | `false`                                                                                                         |
| `resetClearsCards`      | Olvida qué cartas de una vez por mundo se han activado, para que puedan activarse de nuevo en la siguiente ronda. `false`: las cartas quedan gastadas.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | `false`                                                                                                         |
| `resetClearsData`       | Vacía los datos que guardan los scripts, los del mundo, los de cada jugador y los de cada equipo, tal como los guardan `data()`, `data(player)` y `teamData(name)`. `false`: los datos se conservan.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | `false`                                                                                                         |
| `resetClearsClaims`     | Libera cada chunk reclamado, ancla y reclamación en cola en todas las dimensiones. `false`: las reclamaciones se conservan.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         | `false`                                                                                                         |
| `resetClearsOwnership`  | Olvida cada registro de propietario. Úsalo junto con `resetClearsClaims`, ya que las reclamaciones sin propietario quedarían apuntando a nadie. `false`: los propietarios se conservan.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | `false`                                                                                                         |
| `resetClearsEnderChest` | Vacía el cofre de ender de cada jugador. Un jugador que estaba desconectado durante el reinicio tiene vaciado en su siguiente entrada lo que esté marcado para vaciarse entre inventario, experiencia y cofre de ender, así que nadie conserva lo que dejó la última ronda. `false`: los cofres de ender se conservan.                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | `false`                                                                                                         |
| `spawnChunkRadius`      | A qué distancia del punto de aparición, en bloques, se mantienen cargados los chunks haya o no un jugador allí, redondeado a chunks enteros: `(blocks + 8) / 16` en cada sentido, así que el `128` por defecto mantiene 8. Al iniciarse un mundo, el Overworld prepara un cuadrado 4 chunks más ancho en cada sentido que eso antes de que el servidor esté listo. `0` no prepara ni mantiene ninguno. RDPL los mantiene con sus propios tickets de chunk, así que en 1.21.1 la regla de juego `spawnChunkRadius` no hace nada mientras esta clave esté en vigor                                                                                                                                                                                                                                    | Mantén en marcha una máquina o una granja en el punto de aparición, o desactiva los chunks de aparición con `0` |
| `spawnChunkRadii`       | Un radio para el Overworld escrito como `dimension=blocks`, como en `minecraft:overworld=64`, que sustituye a `spawnChunkRadius`. Solo el Overworld tiene chunks de aparición, así que una entrada para cualquier otra dimensión no cambia nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | Ajusta el tamaño de la zona de aparición en un pack que fija sus radios por dimensión                           |

---

[Contenido](../../HOWTO.md#español) · [← Anterior](06-the-world.md) · [Siguiente →](08-game-modes.md)
