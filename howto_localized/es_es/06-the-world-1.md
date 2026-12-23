[Contenido](../../HOWTO.md#español) · [← Anterior](05-creatures-and-hazards-2.md) · [Siguiente →](06-the-world-2.md)

# El mundo

## Plantillas de mundo

*el mundo*

`<namespace>/worldtemplates/*.json`

La ruta del archivo es el nombre de la plantilla, que la opción de configuración `worldTemplate` puede nombrar para elegirla directamente.

Reúne la forma de un mundo en un solo archivo, de modo que un pack entrega un mundo completo de una vez.

```json
{
  "name": "Ruby World",
  "default": "void",
  "dimensions": [0],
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
  "roles": { "ocean": "mypack:ruby_ocean" }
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

| Clave        | Obligatorio | Valor                                                                          | Por defecto           | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------ | ----------- | ------------------------------------------------------------------------------ | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | no          | cadena                                                                         | el nombre del archivo | Se muestra en el registro y en los informes                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `default`    | no          | nombre de bioma o `void`                                                       | `void`                | Lo que llena un bioma que el bloqueo ha eliminado                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `roles`      | no          | objeto de rol a bioma                                                          | ninguno               | Biomas que cubren funciones concretas, como océano o río                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `structures` | no          | objeto de [nombre de estructura](11-reference.md#listas-de-valores) a booleano | ninguno               | Estructuras de vanilla en `true` o `false`                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `settings`   | no          | objeto                                                                         | ninguno               | Los ajustes que la plantilla da a este mod, como `oreWhitelist` o `pregenOnNewWorld`. `pregenRuns` se ejecuta cuando termina un pregen y `resetRuns` cuando se ejecuta un reinicio. Cada uno admite un id de función, o un objeto con `runs`, `script` o `scriptFile`, `args` e `include`, todos opcionales. Primero se ejecuta la función y luego el script, como en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición); un script que falla se registra y no cambia nada |
| `dimensions` | no          | lista de ids o nombres                                                         | todas las dimensiones | A qué dimensiones se aplica, por id o por `namespace:name` de un archivo de dimensión del pack                                                                                                                                                                                                                                                                                                                                                                                                             |
| `gameRules`  | no          | objeto de id de dimensión a reglas                                             | ninguno               | Reglas del juego por id de dimensión, como en [Reglas del juego](#reglas-del-juego), colocadas bajo los archivos `gamerules`. Solo cuentan las dimensiones que cubre la lista `dimensions` de la plantilla                                                                                                                                                                                                                                                                                                 |

Un ajuste que va en `settings` existe solo ahí: la configuración no tiene clave para él. Una clave de nivel superior que no está en la tabla, y un nombre en `settings` que no es un ajuste, se registran como advertencia, para cada plantilla que trae el pack y no solo para la activa, así que un error de escritura aparece de inmediato. Cuando un grupo `control` es `global` u `off`, el registro dice que los ajustes de la plantilla activa no se leen para él.

Qué plantilla está activa lo decide la opción de configuración `worldTemplate`. Con `auto`, gana el pack de mayor prioridad que incluya una, con el mismo orden que sigue todo lo demás. Nombrar una plantilla ahí la elige directamente.

## Reglas del juego

*el mundo*

`<namespace>/gamerules/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

```json
{
  "0": {
    "doWeatherCycle": "false",
    "keepInventory": "true",
    "randomTickSpeed": "3"
  },
  "-1": {
    "doMobSpawning": "true"
  }
}
```

Cada clave es el id del mundo al que pertenecen las reglas: `0` para el Overworld, `-1` para el Nether, `1` para el End, y lo que use un mod para los suyos. Los valores son cadenas, como en el comando `/gamerule`, así que `"false"` y no `false`. Se aplican a los mundos nuevos. Un archivo de dimensión lleva las mismas reglas en un bloque `gameRules`, que solo se aplica a ese mundo. Una regla cambiada en el juego, con el `/gamerule` de un operador o por otro mod, se guarda con el mundo y prevalece sobre el valor del pack tras un reinicio; volver a ponerla en el valor del pack descarta el cambio guardado. El `gameRules` de una plantilla de mundo va bajo estos archivos, y el `gameRules` de un archivo de dimensión por encima de ellos. El `rules.gameRules` de un entorno se superpone a todos ellos mientras está activo; un cambio con `/gamerule` de un operador gana a todos los valores del pack y se mantiene al cambiar de entorno, incluso si se vuelve al valor del pack, hasta que el pack deje de superponer esa regla sobre la dimensión.

## Biomas

*el mundo*

`<namespace>/biomes/*.json`

La ruta del archivo es el nombre de registro del bioma, así que `mypack/biomes/ruby_forest.json` registra `mypack:ruby_forest`. `name` es solo lo que se muestra al jugador.

Todas las claves, mostradas a la vez. Un archivo real escribe solo las que necesita.

```json
{
  "name": "Ruby Forest",
  "id": 200,
  "types": ["FOREST", "DENSE", "WET"],
  "temperature": 0.7,
  "rainfall": 0.8,
  "rain": true,
  "snow": false,
  "baseHeight": 0.15,
  "heightVariation": 0.25,
  "topBlock": "mypack:ruby_grass",
  "fillerBlock": "minecraft:dirt",
  "stoneBlock": "mypack:ruby_stone",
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
    "villageSpawn": true,
    "strongholds": false,
    "playerSpawn": true
  },
  "villageType": "oak",
  "minHeight": 100,
  "maxHeight": 156,
  "replaces": ["minecraft:plains", "minecraft:forest"],
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.2,
  "skyThickness": 2.0,
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 },
  "requires": ["mypack"]
}
```

### El bioma

*biomas*

| Clave       | Obligatorio | Valor                                             | Por defecto              | Qué hace                                                                                                                                                                                                                                           |
| ----------- | ----------- | ------------------------------------------------- | ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | no          | cadena                                            | el nombre del archivo    | Nombre que se muestra al jugador                                                                                                                                                                                                                   |
| `id`        | no          | entero                                            | asignado automáticamente | Id de bioma fijo. Establécelo solo si necesitas que sea estable                                                                                                                                                                                    |
| `inherits`  | no          | nombre de archivo (`ns:ruta` o `ruta`)            | ninguno                  | Parte de otro archivo de bioma y sobrescribe lo que cambie. Los biomas de vanilla se nombran con `baseBiome`                                                                                                                                       |
| `types`     | no          | lista de tipos del diccionario                    | deducido                 | Registra el bioma bajo estos tipos, como `FOREST`, `COLD`, `WET` o `NETHER`, para que otros mods lo encuentren. Si se omite, Forge los estima a partir del número de árboles, la altura, la temperatura, la lluvia y el bloque del suelo del bioma |
| `baseBiome` | no          | nombre de bioma                                   | ninguno                  | Un bioma existente del que copiar los ajustes                                                                                                                                                                                                      |
| `requires`  | no          | lista de ids de mod o espacios de nombres de pack | ninguno                  | El archivo se omite a menos que estén presentes todos                                                                                                                                                                                              |

### Clima

*biomas*

| Clave         | Obligatorio | Valor             | Por defecto | Qué hace                                                           |
| ------------- | ----------- | ----------------- | ----------- | ------------------------------------------------------------------ |
| `temperature` | no          | decimal           | `0.5`       | Por debajo de 0.15 nieva, por encima de 1.0 hace calor de desierto |
| `rainfall`    | no          | decimal, de 0 a 1 | `0.5`       | Lo húmedo que es                                                   |
| `rain`        | no          | booleano          | `true`      | Si hay clima en absoluto: `true` lo hay, `false` nunca hay clima   |
| `snow`        | no          | booleano          | `false`     | `true`: la lluvia cae como nieve. `false`: no                      |

### Suelo y colores

*biomas*

| Clave             | Obligatorio | Valor             | Por defecto        | Qué hace                                                                     |
| ----------------- | ----------- | ----------------- | ------------------ | ---------------------------------------------------------------------------- |
| `baseHeight`      | no          | decimal           | `0.1`              | Altura del terreno. El nivel del mar es 0, las llanuras 0.125                |
| `heightVariation` | no          | decimal           | `0.2`              | Lo accidentado que es                                                        |
| `topBlock`        | no          | nombre de bloque  | hierba             | El bloque de la superficie                                                   |
| `fillerBlock`     | no          | nombre de bloque  | tierra             | Justo debajo de la superficie                                                |
| `stoneBlock`      | no          | nombre de bloque  | piedra             | El grueso del suelo                                                          |
| `waterColor`      | no          | color hexadecimal | `FFFFFF`           | Tinte del agua                                                               |
| `grassColor`      | no          | color hexadecimal | según el clima     | Tinte de la hierba, en lugar del color que darían la temperatura y la lluvia |
| `foliageColor`    | no          | color hexadecimal | según el clima     | Tinte de las hojas, del mismo modo                                           |
| `snowColor`       | no          | color hexadecimal | el de la dimensión | Tinte de la nieve del suelo, por encima del `snowColor` de la dimensión      |

### Decoración y apariciones

*biomas*

| Clave               | Obligatorio | Valor                                                                                           | Por defecto              | Qué hace                                                                                                                                                                                                                                                                                                                                                                                           |
| ------------------- | ----------- | ----------------------------------------------------------------------------------------------- | ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `decoration`        | no          | objeto                                                                                          | los recuentos de vanilla | Recuentos por chunk. Los nombres que lee son `trees`, `flowers`, `grass`, `deadbush`, `mushrooms`, `bigmushrooms`, `reeds`, `cacti`, `sand`, `gravel`, `clay` y `waterlily`, además de `falls`, donde un valor mayor que cero hace que se generen lagos y manantiales, y `extratreechance`, una probabilidad porcentual de un árbol más. Cualquier otro nombre se anota en el registro y se ignora |
| `spawns`            | no          | lista de objetos                                                                                | la lista de vanilla      | Véase más abajo                                                                                                                                                                                                                                                                                                                                                                                    |
| `keepDefaultSpawns` | no          | booleano                                                                                        | `false`                  | `true`: conserva la lista de vanilla junto a la tuya. `false`: solo se usa la tuya                                                                                                                                                                                                                                                                                                                 |
| `spawnChance`       | no          | decimal, menor que 1                                                                            | `0.1`                    | Qué probabilidad hay de que se coloque otra manada al crearse el terreno por primera vez. El juego sigue intentándolo mientras lo consiga, así que 1 no se detiene nunca y llena el mundo hasta quedarse sin espacio. Todo valor igual o superior a 0.99 se rechaza y se usa 0.99                                                                                                                  |
| `spawnRates`        | no          | objeto de `surfaceDay`, `surfaceNight`, `undergroundDay`, `undergroundNight` a un multiplicador | ninguno                  | Con qué frecuencia aparecen aquí los mobs hostiles, en lugar de los ajustes globales. Véase más abajo                                                                                                                                                                                                                                                                                              |

Una entrada de aparición admite `entity` (obligatoria), `type` (`creature`, uno de los [tipos de criatura](11-reference.md#listas-de-valores)), `weight` (`10`), `min` (`1`) y `max` (`min`).

`spawnRates` se refiere solo a los mobs hostiles, y a nada más. Admite cuatro claves y ninguna otra: `surfaceDay` y `surfaceNight` para donde se ve el cielo, `undergroundDay` y `undergroundNight` para donde no. Cada una es un multiplicador de la frecuencia con la que se permite que aparezca un mob hostil: `1` es la tasa normal, `0` los detiene por completo, por debajo de 1 se descartan algunos intentos, y por encima de 1 se dejan pasar intentos que el juego habría rechazado, así que `2` es el doble. Una clave omitida significa que el bioma no decide, y se usa en su lugar el ajuste global para ese momento y ese lugar. Cualquier otra cosa escrita aquí no es una clave y se ignora, así que una tasa con el nombre de un tipo de criatura no hace absolutamente nada.

### Editar un bioma existente

*biomas*

Un archivo de bioma con el nombre de un bioma que ya está registrado, como `minecraft/biomes/plains.json` para `minecraft:plains`, no define un bioma nuevo. Cambia el que existe. Se puede editar cualquier bioma registrado, incluido el de otro mod. Un archivo con el nombre de un bioma no registrado de `minecraft` o de un mod cargado se registra en el log y se ignora.

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| Clave        | Obligatorio | Valor            | Por defecto | Qué hace                                                                                                                                                                                                                                             |
| ------------ | ----------- | ---------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | no          | lista de objetos | ninguno     | Entradas que se añaden a las listas de aparición del bioma. Lo que el bioma ya hace aparecer se mantiene, y `keepDefaultSpawns` no tiene efecto aquí                                                                                                 |
| `decoration` | no          | objeto           | como estaba | Fija los recuentos por chunk que nombra, con los mismos nombres que para un bioma nuevo. Un recuento que no nombra conserva su valor. `pumpkins`, `desertwells`, `ice`, `fossils` y `rocks` son para un bioma nuevo y se registran y se ignoran aquí |

Cualquier otra clave es para un bioma nuevo y se registra en el log y se ignora aquí.

### Dónde se genera

*biomas*

| Clave         | Obligatorio | Valor                                   | Por defecto | Qué hace                                                                                           |
| ------------- | ----------- | --------------------------------------- | ----------- | -------------------------------------------------------------------------------------------------- |
| `placement`   | no          | objeto                                  | ninguno     | Dónde se genera. Véase más abajo                                                                   |
| `villageType` | no          | `oak`, `sandstone`, `acacia` o `spruce` | ninguno     | De qué se construye una aldea situada aquí. Vacío, construye con roble, como lo haría sin la clave |

`placement`:

| Clave          | Obligatorio | Valor    | Por defecto | Qué hace                                                                        |
| -------------- | ----------- | -------- | ----------- | ------------------------------------------------------------------------------- |
| `climate`      | no          | cadena   | ninguno     | A qué grupo climático de vanilla pertenece                                      |
| `weight`       | no          | entero   | `10`        | Con qué frecuencia se elige frente a sus vecinos                                |
| `villages`     | no          | booleano | `false`     | `true`: pueden generarse aldeas. `false`: no                                    |
| `villageSpawn` | no          | booleano | `true`      | `true`: pueden aparecer aldeanos en ellas. `false`: no                          |
| `strongholds`  | no          | booleano | `false`     | `true`: pueden generarse fortalezas. `false`: no                                |
| `playerSpawn`  | no          | booleano | `false`     | `true`: el punto de aparición del mundo puede colocarse aquí. `false`: no puede |

### Franjas de altura e islas flotantes

*biomas*

| Clave          | Obligatorio | Valor                     | Por defecto         | Qué hace                                                                                                                                                                                                                                                                                                                                                                               |
| -------------- | ----------- | ------------------------- | ------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`    | no          | entero                    | ninguno             | La y más baja desde la que este bioma toma el control como bioma 3D. Establecer cualquiera de las dos alturas convierte el bioma en una franja: la columna conserva su propio bioma fuera de ella, y dentro de ella cada celda de 4 por 4 por 4 del mundo informa de este. Solo en mundos Rubic, y se aplica al crearse el terreno, así que el terreno existente conserva lo que tenía |
| `maxHeight`    | no          | entero                    | ninguno             | La y más alta de esa franja                                                                                                                                                                                                                                                                                                                                                            |
| `replaces`     | no          | lista de nombres de bioma | todos los biomas    | Restringe la franja a las columnas cuyo propio bioma se nombra aquí, de modo que una franja alpina pueda situarse sobre las montañas y nada más                                                                                                                                                                                                                                        |
| `skyStone`     | no          | nombre de bloque          | el ajuste del mundo | El bloque del que se hacen las islas flotantes bajo su superficie donde se aplica este bioma. En una franja, `topBlock` y `fillerBlock` pintan con él la superficie de la isla, así que una franja es la forma de dar a un tramo de cielo sus propias islas                                                                                                                            |
| `skyIslands`   | no          | decimal, `-1` a `1`       | el ajuste del mundo | El umbral de las islas donde se aplica este bioma. Cuanto más bajo, más tierra reúne                                                                                                                                                                                                                                                                                                   |
| `skyThickness` | no          | decimal, `0` a `8`        | el ajuste del mundo | Lo sólidas que son las islas donde se aplica este bioma                                                                                                                                                                                                                                                                                                                                |

### Cráteres

*biomas*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

Un objeto `craters` hunde cuencos redondos en el suelo allí donde esté este bioma, como la Luna está llena de cráteres. Sin él, el bioma no tiene ninguno. Los cráteres forman parte del terreno tal como se genera por primera vez, se colocan a partir de la semilla del mundo, y el terreno que ya existe conserva lo que tenía. Un cráter está entero o no está, nunca cortado por el límite de un chunk: si se forma uno cerca de una aldea se decide la primera vez que se genera cualquiera de sus chunks y se guarda en la partida, de modo que todos los chunks posteriores coinciden, también tras reiniciar. Funcionan en todas las dimensiones en las que aparece el bioma, sea una del mundo principal, del Nether, del End o plana, tanto en las dimensiones propias de un pack como en las de vanilla, y no necesitan ningún otro mod.

El bioma en el centro de un cráter decide si se forma y de qué tamaño es, así que un cráter cerca del borde del bioma se adentra un poco en el bioma vecino. El cuenco se excava desde la superficie del suelo hacia abajo, más hondo en el centro y subiendo de forma empinada hasta el borde, y después la pasada de superficie del terreno recorre el fondo. Donde esa pasada coloca suelo de bioma, como en un mundo principal, lo cubren el `topBlock` y el `fillerBlock` del bioma; el Nether, el End y una dimensión plana no colocan ninguno, así que allí el fondo es la piedra o la capa que hay debajo. Bajo el agua o la lava, el cuenco se llena de ese líquido. Un cráter nunca excava a través del último bloque sólido de una columna.

Un cráter nunca se forma a menos de 12 bloques de una aldea, sus caminos, las calles de la ciudad y los enlaces ferroviarios, incluidos los que aún tiene que colocar, ni de un [mapa de estructuras](07-generating-the-world.md#mapas-de-estructuras), de modo que se levantan sobre el terreno para el que se planearon. Eso vale para las aldeas de los generadores de vanilla, Biomes O' Plenty y Realistic Terrain Generation.

| Clave       | Obligatorio | Valor              | Por defecto | Qué hace                                                                                             |
| ----------- | ----------- | ------------------ | ----------- | ---------------------------------------------------------------------------------------------------- |
| `chance`    | no          | decimal, `0` a `1` | `0.1`       | Con qué probabilidad cada chunk contiene el centro de un cráter. `0` desactiva los cráteres          |
| `minRadius` | no          | entero, `2` a `64` | `8`         | El radio mínimo de un cráter, en bloques                                                             |
| `maxRadius` | no          | entero, `2` a `64` | `16`        | El máximo, nunca por debajo de `minRadius`. Cada cráter elige su radio de forma uniforme entre ambos |
| `depth`     | no          | entero, `1` a `32` | `6`         | Cuántos bloques de profundidad tiene el centro del cuenco. Hacia el borde es menos hondo             |

### Temperatura según la altura

*biomas*

**Temperatura según la altura.** Un bioma se enfría a medida que sube, que es lo que pone nieve en las cimas de las montañas y detiene la lluvia por encima de una línea. Tres claves de `terrain` desplazan esa curva, lo que importa en un mundo Rubic donde el suelo puede estar muy por encima o por debajo de la altura que el juego da por supuesta. Los valores por defecto son lo que hace el juego, así que un pack que no los toque no cambia nada.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "biomeTemperatureCenterY": 64,
    "biomeTemperatureHeightFactor": -0.001667,
    "biomeTemperatureScaleMaxY": 256
  }
}
```

| Clave                          | Valor   | Por defecto | Qué hace                                                                                                                                                               |
| ------------------------------ | ------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `biomeTemperatureCenterY`      | entero  | `64`        | La altura desde la que se mide la curva. A esa altura o por debajo, un bioma informa de su propia `temperature` sin tocar                                              |
| `biomeTemperatureHeightFactor` | decimal | `-0.001667` | Cuánto varía la temperatura por bloque por encima de esa altura, los 0.05 del propio juego a lo largo de 30 bloques. Negativo enfría con la altitud, positivo calienta |
| `biomeTemperatureScaleMaxY`    | entero  | `256`       | La altura en la que se detiene la curva, para que un mundo más alto que el del propio juego no siga enfriándose hasta su techo                                         |

## Dimensiones

*el mundo*

`<namespace>/dimensions/*.json`

La ruta del archivo da nombre a la dimensión para `suffix`, cuyo valor por defecto es `DIM_<name>`. La dimensión en sí se encuentra por su `id`, así que ese es el número al que remite todo lo demás.

Todas las claves, mostradas a la vez. Un archivo real escribe solo las que necesita.

```json
{
  "id": 12,
  "suffix": "DIM_ruby",
  "keepLoaded": false,
  "requires": ["mypack"],
  "terrain": {
    "type": "overworld",
    "generatorOptions": "",
    "structures": false
  },
  "biomes": {
    "source": "single",
    "biome": "mypack:ruby_forest",
    "biomeList": ["minecraft:plains", "minecraft:forest", "mypack:ruby_forest"]
  },
  "sky": {
    "hasSkyLight": true,
    "surfaceWorld": true,
    "respawn": true,
    "respawnDimension": 0,
    "spawning": true,
    "nether": false,
    "beds": true,
    "waterVaporizes": false,
    "cloudHeight": 160,
    "cloudColor": "5B3E6A",
    "groundLevel": 63,
    "movementFactor": 4.0,
    "fogColor": "20102A",
    "showFog": false,
    "skyColor": "3B1E4A",
    "fixedTime": 18000,
    "sunriseColors": true,
    "ambientLight": 0.1,
    "starBrightness": 0.8,
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "texture": "mypack:textures/environment/red_sun.png", "size": 18 },
    "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png", "size": 20 },
    "bodies": [
      { "texture": "mypack:textures/environment/twin_moon.png", "size": 12, "angle": 150, "tilt": 20, "body": "ash" },
      { "texture": "mypack:textures/environment/home.png", "size": 6, "angle": 20, "tilt": 40, "followsTime": false }
    ],
    "stars": { "count": 6000, "size": 0.12 },
    "cloudSpeed": 2.0,
    "cloudLayers": [
      { "height": 140, "speed": 1.0, "color": "#FFFFFF" },
      { "height": 220, "speed": -3.0, "color": "#C0A0FF" }
    ],
    "fogDensity": 0.4,
    "fogGroundWeight": 0.6,
    "lightSkyColor": "#FFD8A0",
    "lightBlockColor": "#A0C0FF",
    "skyFactor": 0.7,
    "sunBrightness": 0.5,
    "moonBrightness": 0.3,
    "heat": { "strength": 0.1, "minTemperature": 1.5, "dayOnly": true, "mode": "world", "startDistance": 32 }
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
    "rain": { "particle": "droplet", "sound": "minecraft:weather.rain", "volume": 0.2, "interval": 3, "color": "#88AAFF", "colorMode": "solid", "snowColor": "#FFFFFF", "angle": 30, "heading": 90, "splashUpward": false },
    "wind": { "gust": 15, "every": [200, 600], "swing": 30 }
  },
  "ambience": { "music": "mypack:music.ruby", "musicDelay": [1200, 3600], "loopSound": "mypack:ambient.ruby_wind", "ambientSound": "minecraft:ambient.cave", "soundChance": 0.0111, "particle": "reddust", "particleChance": 0.00625, "particleColor": "#FF4060" },
  "gameRules": { "doMobSpawning": "false" }
}
```

### Nivel superior

*dimensiones*

| Clave        | Obligatorio | Valor                                             | Por defecto  | Qué hace                                                                                      |
| ------------ | ----------- | ------------------------------------------------- | ------------ | --------------------------------------------------------------------------------------------- |
| `id`         | sí          | entero                                            |              | El id de la dimensión. No debe chocar con el de otro mod                                      |
| `suffix`     | no          | cadena                                            | `DIM_<name>` | La carpeta de guardado                                                                        |
| `inherits`   | no          | nombre de archivo (`ns:ruta` o `ruta`)            | ninguno      | Parte de otro archivo de dimensión y sobrescribe lo que cambie                                |
| `keepLoaded` | no          | booleano                                          | `false`      | `true`: la mantiene cargada cuando no hay nadie en ella. `false`: no se mantiene cargada      |
| `gameRules`  | no          | objeto                                            | ninguno      | Reglas que se aplican solo aquí                                                               |
| `darkDamage` | no          | objeto                                            | ninguno      | Daña a los jugadores que están en la oscuridad. Ver [Daño por oscuridad](#daño-por-oscuridad) |
| `skyEvents`  | no          | lista de objetos                                  | ninguno      | Estrellas fugaces y meteoritos. Véase [Eventos del cielo](#eventos-del-cielo)                 |
| `requires`   | no          | lista de ids de mod o espacios de nombres de pack | ninguno      | El archivo se omite a menos que estén presentes todos                                         |

### Dimensiones existentes

*dimensiones*

```json
{
  "id": 0,
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

Un archivo cuyo `id` es una dimensión que ya existe, como `0` para el Overworld, `-1` para el Nether, `1` para el End o una dimensión que registra otro mod, cambia esa dimensión en lugar de añadir una nueva. Cada clave que escribe el archivo se aplica allí, y cada clave que omite mantiene el comportamiento propio de la dimensión, así que sus datos de nivel y sus chunks quedan como están y un guardado existente sigue cargándose.

Con Galacticraft cargado, los planetas y lunas que él y sus complementos añaden al mapa también cuentan como existentes, aunque Galacticraft solo los registra al iniciar el mundo, así que `-28` cambia la Luna. El tipo de dimensión de una estación espacial cambia cada estación de ese tipo y ninguna otra: `-27` cubre las estaciones del Overworld, y las que se mantienen cargadas son `-26`, que necesita un archivo propio. El id de una estación concreta se asigna por mundo, así que no se puede nombrar, y `keepLoaded` en un archivo de tipo de estación no hace nada.

`terrain.type` cambia el generador: los chunks generados a partir de entonces salen de él, y `generatorOptions` y `structures` se aplican junto con él (con `overworld`, `generatorOptions` es el objeto JSON de [las claves de generatorOptions](09-control-2.md#las-claves-de-generatoroptions); un preset de mundo superplano conserva su propio formato); sin `terrain.type` esas dos se omiten y el registro lo indica. Un bloque `biomes` cambia los biomas de los chunks generados a partir de entonces. `suffix` se ignora, ya que la carpeta de guardado sigue siendo la de la dimensión. La línea `dimensions.existing` del resumen lista cada archivo aplicado de esta forma.

Un `sun` o un `moon` que solo establece `texture` cambia la imagen en el cielo propio de la dimensión, y la luna mantiene sus fases. Poner en `false` `bodies`, `stars`, `sun.size`, `moon.size` o `moon.phases` reemplaza todo el cielo por [el propio de RDPL](#el-renderizador-del-cielo).

### El bloque `terrain`

*dimensiones*

```json
{
  "id": 14,
  "terrain": {
    "type": "cave",
    "fillBlock": "minecraft:stone",
    "seaLevel": 32,
    "seaFluid": "minecraft:water",
    "waterLakeChance": 10,
    "lavaLakeChance": 10,
    "dungeonAttempts": 8,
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

| Clave              | Obligatorio | Valor                                                | Por defecto       | Qué hace                                                                                                                                                       |
| ------------------ | ----------- | ---------------------------------------------------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`             | no          | `overworld`, `flat`, `void`, `nether`, `end`, `cave` | `overworld`       | Qué generador la construye                                                                                                                                     |
| `generatorOptions` | no          | cadena                                               | ninguno           | La cadena del generador: con `overworld`, el JSON de [estas claves](09-control-2.md#las-claves-de-generatoroptions); con `flat`, un preset de mundo superplano |
| `structures`       | no          | booleano                                             | `true`            | `true`: se generan las estructuras de vanilla. `false`: no se generan                                                                                          |
| `fillBlock`        | no          | id de bloque                                         | `minecraft:stone` | Para `cave`, la roca de la que está hecho el mundo. Los minerales de vanilla solo reemplazan piedra, así que otro bloque no recibe ninguno                     |
| `seaLevel`         | no          | entero, 0 a 255                                      | `32`              | Para `cave`, cada espacio abierto por debajo de este nivel es mar. `0` no deja mar                                                                             |
| `seaFluid`         | no          | id de fluido                                         | `minecraft:water` | Para `cave`, el fluido del que está hecho el mar                                                                                                               |
| `waterLakeChance`  | no          | entero, 0 o más                                      | `0`               | Para `cave`, la probabilidad de un lago de agua en cada chunk: `10` es 1 de cada 10, `1` es uno en cada chunk. `0` no crea ninguno                             |
| `lavaLakeChance`   | no          | entero, 0 o más                                      | `0`               | Para `cave`, lo mismo para un lago de lava. Un 1 de cada N simple, a diferencia del `lavaLakeChance` de `generatorOptions`                                     |
| `dungeonAttempts`  | no          | entero, 0 o más                                      | `0`               | Para `cave`, cuántas veces por chunk se intenta un calabozo vanilla. La mayoría de intentos no encuentran sitio y no colocan nada; el Overworld intenta `8`    |

`cave` construye un mundo cerrado de 256 bloques de alto: el bedrock sella el suelo y el techo, cada uno de uno a cinco bloques de grosor al azar, y todo lo que hay entre ellos es `fillBlock`, abierto por las propias cuevas y túneles de RDPL. `generatorOptions` no hace nada con él. Con `structures` en `true`, las minas atraviesan la roca.

Los lagos y las mazmorras se colocan antes de la decoración propia del bioma, y las [opciones de estructura](#plantillas-de-mundo) `waterlakes`, `lavalakes` y `dungeons` de una plantilla de mundo siguen apagándolos. Las estalactitas y estalagmitas no necesitan una clave de terreno: dos entradas `spire` de [worldgen](07-generating-the-world.md#entradas-de-worldgen) cuyo `dimensions` nombra la cueva, una con `"snap": "ceiling"` y `"hanging": true`, y otra con `"snap": "floor"`, ambas con `"replace": ["minecraft:air"]` y `attempts` como cantidad por chunk, como en [el ejemplo de estalactitas](06-the-world-2.md#regiones-de-cuevas).

### El bloque `biomes`

*dimensiones*

| Clave       | Obligatorio  | Valor                       | Por defecto        | Qué hace                                                                                                                                                                            |
| ----------- | ------------ | --------------------------- | ------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | no           | `inherit`, `single`, `list` | `inherit`          | `inherit` usa el mapa de biomas normal, `single` usa un solo bioma en todas partes, `list` reparte los biomas de `biomeList` por la dimensión como lo hace el mapa de biomas normal |
| `biome`     | con `single` | nombre de bioma             | `minecraft:plains` | Cuál es ese bioma                                                                                                                                                                   |
| `biomeList` | con `list`   | lista de nombres de bioma   | ninguno            | Los únicos biomas que usa `list`, en regiones de tamaño y variedad comparables a las del mapa normal                                                                                |

### El bloque `sky`

*dimensiones*

| Clave              | Obligatorio | Valor                        | Por defecto | Qué hace                                                                                                                                                                                                                                                                              |
| ------------------ | ----------- | ---------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | no          | booleano                     | `true`      | `true`: le llega la luz del día. `false`: no le llega                                                                                                                                                                                                                                 |
| `surfaceWorld`     | no          | booleano                     | `true`      | `true`: los mapas y las brújulas se comportan como en el Overworld. `false`: no se comportan así                                                                                                                                                                                      |
| `respawn`          | no          | booleano                     | `true`      | `true`: los jugadores reaparecen aquí. `false`: no reaparecen                                                                                                                                                                                                                         |
| `respawnDimension` | no          | entero                       | ninguno     | Dónde reaparecen en su lugar                                                                                                                                                                                                                                                          |
| `spawning`         | no          | booleano                     | `true`      | `true`: aparecen mobs. `false`: no                                                                                                                                                                                                                                                    |
| `nether`           | no          | booleano                     | `false`     | `true`: se trata como el Nether para los portales y los techos. `false`: no                                                                                                                                                                                                           |
| `beds`             | no          | booleano                     | `true`      | `true`: las camas funcionan con normalidad. `false`: las camas explotan                                                                                                                                                                                                               |
| `waterVaporizes`   | no          | booleano                     | `false`     | `true`: el agua colocada se evapora: los cubos y dispensadores producen vapor en lugar de agua, el hielo roto o derretido no deja nada, y la lava fluye como en el Nether. El agua que ya está en el mundo o que genera el terreno permanece. `false`: el agua colocada no se evapora |
| `cloudHeight`      | no          | entero                       | `128`       | Dónde se sitúan las nubes                                                                                                                                                                                                                                                             |
| `cloudColor`       | no          | color hexadecimal            | ninguno     | Tinte de las nubes                                                                                                                                                                                                                                                                    |
| `cloudSpeed`       | no          | decimal                      | `1.0`       | A qué velocidad se desplazan las nubes. `0` las deja quietas, un valor negativo las invierte                                                                                                                                                                                          |
| `cloudLayers`      | no          | lista de objetos             | ninguno     | Varias capas de nubes. Véase [Niebla, luz, nubes y calor](#niebla-luz-nubes-y-calor)                                                                                                                                                                                                  |
| `groundLevel`      | no          | entero                       | `63`        | Nivel del mar, usado para el horizonte y las búsquedas de punto de aparición                                                                                                                                                                                                          |
| `movementFactor`   | no          | decimal                      | `1.0`       | Relación de distancia con el Overworld. El Nether usa 8                                                                                                                                                                                                                               |
| `fogColor`         | no          | color hexadecimal o `sample` | ninguno     | Tinte de la niebla al mediodía. Se oscurece de noche como la niebla de vanilla. `sample` mezcla el cielo con el suelo que rodea al jugador                                                                                                                                            |
| `showFog`          | no          | booleano                     | `false`     | `true`: niebla espesa, como en el Nether. `false`: no hay niebla espesa                                                                                                                                                                                                               |
| `fogDensity`       | no          | decimal, de 0 a 1            | `0.0`       | Lo espesa que es la niebla. `0` mantiene la distancia de vanilla, `1` la cierra hasta 8 bloques                                                                                                                                                                                       |
| `fogGroundWeight`  | no          | decimal, de 0 a 1            | `0.5`       | Con `fogColor: sample`, cuánto cuenta el suelo frente al cielo                                                                                                                                                                                                                        |
| `skyColor`         | no          | color hexadecimal            | ninguno     | Tinte del cielo al mediodía. Se oscurece de noche y se agrisa con la lluvia y las tormentas como el cielo de vanilla                                                                                                                                                                  |
| `fixedTime`        | no          | entero, ticks                | ninguno     | Fija la hora del día                                                                                                                                                                                                                                                                  |
| `sunriseColors`    | no          | booleano                     | `true`      | `true`: el amanecer y el atardecer se tiñen. `false`: no se tiñen                                                                                                                                                                                                                     |
| `ambientLight`     | no          | decimal, de 0 a 1            | `0.0`       | Luz mínima en todas partes                                                                                                                                                                                                                                                            |
| `darkness`         | no          | objeto                       | ninguno     | Quita el mínimo de luz para que los lugares sin iluminar queden negros. Véase [Oscuridad total](#oscuridad-total)                                                                                                                                                                     |
| `nightVisionColor` | no          | color hexadecimal            | ninguno     | Mientras el jugador tiene Visión nocturna, el cielo y la niebla toman este color, que se desvanece al acabarse el efecto. Se dibuja solo en el cliente                                                                                                                                |
| `nightVisionFog`   | no          | booleano                     | `true`      | `true`: `nightVisionColor` tiñe la niebla además del cielo. `false`: solo el cielo lo toma, y la niebla se aclara con Visión nocturna como en vanilla. Se dibuja solo en el cliente                                                                                                   |
| `lightSkyColor`    | no          | color hexadecimal            | ninguno     | Tinte de la luz del día sobre bloques y mobs                                                                                                                                                                                                                                          |
| `lightBlockColor`  | no          | color hexadecimal            | ninguno     | Tinte de la luz de las antorchas y de otras luces de bloque                                                                                                                                                                                                                           |
| `skyFactor`        | no          | decimal, de 0 a 1            | `1.0`       | Lo brillante que parece la luz del día. Se dibuja solo en el cliente, así que la aparición de mobs no cambia                                                                                                                                                                          |
| `starBrightness`   | no          | decimal, de 0 a 1            | ninguno     | Lo brillantes que son las estrellas                                                                                                                                                                                                                                                   |
| `sunBrightness`    | no          | decimal, de 0 a 1            | `1.0`       | Lo brillante que se dibuja el sol                                                                                                                                                                                                                                                     |
| `moonBrightness`   | no          | decimal, de 0 a 1            | `1.0`       | Lo brillante que se dibuja la luna y, con `bodies`, todos los cuerpos que no definen su propio `brightness`                                                                                                                                                                           |
| `heat`             | no          | objeto                       | ninguno     | Un espejismo de calor sobre la vista. Véase [Niebla, luz, nubes y calor](#niebla-luz-nubes-y-calor)                                                                                                                                                                                   |
| `renderSky`        | no          | booleano                     | `true`      | `true`: se dibujan el cielo, el sol, la luna y las estrellas. `false`: nada los dibuja, y queda el color de la niebla                                                                                                                                                                 |
| `renderClouds`     | no          | booleano                     | `true`      | `true`: se dibujan nubes. `false`: no se dibujan nubes                                                                                                                                                                                                                                |
| `renderWeather`    | no          | booleano                     | `true`      | `true`: se dibujan lluvia y nieve. `false`: no se dibuja lluvia ni nieve                                                                                                                                                                                                              |
| `sun`              | no          | objeto                       | ninguno     | Tu propio sol. Véase [El renderizador del cielo](#el-renderizador-del-cielo)                                                                                                                                                                                                          |
| `bodies`           | no          | lista de objetos             | ninguno     | Planetas y lunas colgados en el cielo. Véase [El renderizador del cielo](#el-renderizador-del-cielo)                                                                                                                                                                                  |
| `stars`            | no          | objeto                       | ninguno     | Tu propio campo de estrellas. Véase [El renderizador del cielo](#el-renderizador-del-cielo)                                                                                                                                                                                           |

### El renderizador del cielo

*dimensiones*

Establecer cualquiera de `sun`, `moon`, `bodies` o `stars` cambia el cielo de vanilla por el propio de RDPL, que dibuja la misma cúpula, el mismo resplandor del amanecer y el mismo vacío que vanilla, pero toma el sol, los demás cuerpos y las estrellas del pack. Se dibuja solo en el cliente, y un servidor dedicado nunca lo carga. `renderSky: false` sigue ganando y no dibuja nada, y `renderClouds: false` es la forma de conseguir un cielo sin nubes.

Sin `bodies` se mantienen la luna de vanilla y sus fases. Con `bodies`, la lista es todo lo que no sea el sol, así que una lista vacía es un cielo sin luna.

Un cuerpo puede esperar a la investigación. Asígnale `gate`, el nombre de una [puerta](06-the-world-2.md#puertas), y se mantiene fuera del cielo del jugador hasta que esa puerta esté abierta para él. La puerta no necesita `dimension`. Una lista que da un entorno reemplaza la lista de la dimensión, con sus puertas y todo.

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30", "tilt": 10, "roll": 20, "spin": 6, "flip": "horizontal" },
    "bodies": [
      { "texture": "mypack:textures/environment/mars.png", "gate": "research_mars" }
    ]
  }
}
```

`roll` gira el sol, la luna o un cuerpo alrededor del centro de su propia imagen, en el sentido de las agujas del reloj tal como se ve, y `spin` lo mantiene girando esos grados por segundo de tiempo de juego, sumados a `roll`. La imagen conserva su ángulo respecto al recorrido que sigue. `tilt` aparta el sol o la luna de vanilla del recorrido del sol, hacia el norte si es positivo, como hace `bodies[].tilt` con un cuerpo. El anillo de un cuerpo no gira con su imagen, y el sol del cielo propio de AsmodeusCore no se gira. Las claves de `moon` se ignoran cuando se indica `bodies`.

`sun.color` tiñe el sol y `sun.auraColor` extiende a su alrededor un resplandor suave, una calima solar. Ambos se atenúan con la lluvia y con `sunBrightness`, igual que el sol. Funcionan en el cielo de vanilla de una [dimensión existente](#dimensiones-existentes), en el cielo del Overworld de AsmodeusCore y en un [cuerpo de Galacticraft](#cuerpos-de-galacticraft), además de en el propio cielo de RDPL, y una [ventana de tiempo](#el-bloque-time) puede cambiarlos durante parte del día. Un cuerpo pensado como estrella recibe el mismo resplandor y las mismas líneas que el sol.

| Clave                  | Obligatorio | Valor                             | Por defecto        | Qué hace                                                                                                                                                                                                                                                                                                                                            |
| ---------------------- | ----------- | --------------------------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `sun.texture`          | no          | ruta de textura                   | el sol de vanilla  | La imagen del sol                                                                                                                                                                                                                                                                                                                                   |
| `sun.size`             | no          | decimal                           | `30`               | La mitad del ancho del sol a una distancia de 100. `0` lo oculta                                                                                                                                                                                                                                                                                    |
| `sun.color`            | no          | color hexadecimal                 | blanco             | Tinte del sol                                                                                                                                                                                                                                                                                                                                       |
| `sun.gate`             | no          | nombre de puerta                  | ninguno            | Oculta el sol a cada jugador hasta que esta puerta esté abierta para él. Un nombre que ninguna puerta tiene muestra el sol y registra un error                                                                                                                                                                                                      |
| `sun.auraColor`        | no          | color hexadecimal                 | ninguno            | Color del resplandor alrededor del sol. Sin él no hay resplandor                                                                                                                                                                                                                                                                                    |
| `sun.auraSize`         | no          | decimal                           | `1.5`              | Radio del resplandor como múltiplo de `sun.size`. `0` lo oculta. Sin `sun.auraColor` no tiene efecto                                                                                                                                                                                                                                                |
| `sun.auraHorizon`      | no          | decimal, grados                   | `0`                | Si se indica, el resplandor se atenúa con la altura del sol: completo en el horizonte y nulo a estos grados sobre él. `0` mantiene el resplandor constante                                                                                                                                                                                          |
| `sun.lineCount`        | no          | entero, 0 a 64                    | `0`                | Número de líneas finas que irradian del sol, repartidas de forma uniforme desde los puntos medios de sus bordes. Con `8` sale una línea de cada esquina y de cada punto medio de borde. `0` no dibuja ninguna                                                                                                                                       |
| `sun.lineStart`        | no          | decimal, 0 a 1000                 | `0.25`             | Dónde empiezan las líneas, como múltiplo de `sun.size`, medido hasta el borde del cuadrado. `0.25` es el borde visible de la textura del sol de vanilla, `1` el borde completo del cuadrado de la textura                                                                                                                                           |
| `sun.lineLength`       | no          | decimal, 0 a 1000                 | `3`                | Hasta dónde llega cada línea más allá de su inicio, como múltiplo de `sun.size`. La línea se desvanece hasta desaparecer en su extremo. Las líneas siguen la inclinación y el giro del sol y se desvanecen con la lluvia, pero no en el horizonte, así que las líneas largas pueden asomar sobre el horizonte mientras el sol está justo por debajo |
| `sun.lineWidth`        | no          | decimal, 0 a 10                   | `0.02`             | Ancho total de la línea como fracción de `sun.size`                                                                                                                                                                                                                                                                                                 |
| `sun.lineColor`        | no          | color hexadecimal                 | `#40C0C0C0`        | Color de las líneas. Con 8 dígitos es ARGB y con 6 dígitos es totalmente opaco. El alfa fija la intensidad al inicio de la línea                                                                                                                                                                                                                    |
| `moon.texture`         | no          | ruta de textura                   | la luna de vanilla | La imagen de la luna: una hoja con sus ocho fases, cuatro a lo ancho y dos a lo alto, como `moon_phases.png` de vanilla, salvo que `moon.phases` sea `false`                                                                                                                                                                                        |
| `moon.phases`          | no          | booleano                          | `true`             | `true` lee la imagen de la luna como una hoja de ocho fases, cuatro a lo ancho y dos a lo alto. `false` dibuja toda la imagen como una sola luna cada noche, y pasa la dimensión al cielo propio de RDPL                                                                                                                                            |
| `moon.size`            | no          | decimal                           | `20`               | La mitad del ancho de la luna a una distancia de 100. `0` la oculta. Con `bodies` no se usa                                                                                                                                                                                                                                                         |
| `bodies[].texture`     | sí          | ruta de textura                   |                    | La imagen del cuerpo                                                                                                                                                                                                                                                                                                                                |
| `bodies[].size`        | no          | decimal                           | `20`               | La mitad de su ancho a una distancia de 100. La luna de vanilla es `20`                                                                                                                                                                                                                                                                             |
| `bodies[].angle`       | no          | decimal, grados                   | `180`              | Cuánto avanza por el recorrido del sol por detrás de este. `180` es donde está la luna de vanilla. Con `followsTime` en `false` se mide desde justo encima, así que `0` es el cénit y `90` el horizonte                                                                                                                                             |
| `bodies[].tilt`        | no          | decimal, grados                   | `0`                | Cuánto se aparta del recorrido del sol, hacia el norte o el sur. `angle` va a lo largo del recorrido, `tilt` de través                                                                                                                                                                                                                              |
| `bodies[].body`        | no          | nombre                            | ninguno            | Un cuerpo celeste del pack, por su nombre o el nombre de su archivo. Si define un `ring`, el mismo anillo se dibuja alrededor de este cuerpo, por detrás y por delante                                                                                                                                                                              |
| `sun.tilt`             | no          | decimal, grados                   | `0`                | Cuánto se aparta el sol de su recorrido, hacia el norte o el sur, como `bodies[].tilt` en un cuerpo                                                                                                                                                                                                                                                 |
| `sun.roll`             | no          | decimal, grados                   | `0`                | Gira la imagen del sol alrededor de su propio centro, en el sentido de las agujas del reloj                                                                                                                                                                                                                                                         |
| `sun.spin`             | no          | decimal, grados por segundo       | `0`                | Sigue girando la imagen, se suma a `roll`. Un valor negativo la gira al revés                                                                                                                                                                                                                                                                       |
| `sun.flip`             | no          | `horizontal`, `vertical` o `both` | ninguno            | Refleja la imagen: `horizontal` de izquierda a derecha, `vertical` de arriba abajo, `both` en ambos sentidos. No distingue mayúsculas. Cualquier otro valor registra una advertencia y se dibuja sin reflejo                                                                                                                                        |
| `moon.tilt`            | no          | decimal, grados                   | `0`                | Cuánto se aparta la luna de vanilla de su recorrido, como `sun.tilt`. Se omite con `bodies`                                                                                                                                                                                                                                                         |
| `moon.roll`            | no          | decimal, grados                   | `0`                | Gira la imagen de la luna alrededor de su propio centro, en el sentido de las agujas del reloj. Se omite con `bodies`                                                                                                                                                                                                                               |
| `moon.spin`            | no          | decimal, grados por segundo       | `0`                | Sigue girando la imagen de la luna, como `sun.spin`. Se omite con `bodies`                                                                                                                                                                                                                                                                          |
| `moon.flip`            | no          | `horizontal`, `vertical` o `both` | ninguno            | Refleja la imagen de la luna, como `sun.flip`. Con `bodies` no se usa                                                                                                                                                                                                                                                                               |
| `bodies[].roll`        | no          | decimal, grados                   | `0`                | Gira su imagen alrededor de su propio centro, en el sentido de las agujas del reloj. Un anillo de `body` se queda como está                                                                                                                                                                                                                         |
| `bodies[].spin`        | no          | decimal, grados por segundo       | `0`                | Sigue girando la imagen, se suma a `roll`. Un valor negativo la gira al revés                                                                                                                                                                                                                                                                       |
| `bodies[].flip`        | no          | `horizontal`, `vertical` o `both` | ninguno            | Refleja su imagen, como `sun.flip`. Un anillo de `body` se queda como está                                                                                                                                                                                                                                                                          |
| `bodies[].followsTime` | no          | booleano                          | `true`             | `true`: gira con el sol. `false`: queda quieto en el cielo en lugar de hacerlo                                                                                                                                                                                                                                                                      |
| `bodies[].gate`        | no          | nombre de puerta                  | ninguno            | Oculta el cuerpo a cada jugador hasta que esta puerta esté abierta para él. Un nombre que ninguna puerta tiene muestra el cuerpo y registra un error                                                                                                                                                                                                |
| `bodies[].brightness`  | no          | decimal, 0 a 1                    | `moonBrightness`   | Qué brillo tiene este cuerpo al dibujarse, en lugar de `moonBrightness` y no multiplicado por él. Si se omite, el cuerpo usa `moonBrightness`                                                                                                                                                                                                       |
| `bodies[].auraColor`   | no          | color hexadecimal                 | ninguno            | Color de un resplandor alrededor del cuerpo, como [`sun.auraColor`](#el-renderizador-del-cielo). Sin él no hay resplandor                                                                                                                                                                                                                           |
| `bodies[].auraSize`    | no          | decimal                           | `1.5`              | Radio del resplandor como múltiplo de `bodies[].size`, como `sun.auraSize`. `0` lo oculta. Sin `bodies[].auraColor` no tiene efecto                                                                                                                                                                                                                 |
| `bodies[].auraHorizon` | no          | decimal, grados                   | `0`                | Si se indica, el resplandor se atenúa con la altura del cuerpo, como `sun.auraHorizon`. `0` mantiene el resplandor constante                                                                                                                                                                                                                        |
| `bodies[].lineCount`   | no          | entero, 0 a 64                    | `0`                | Número de líneas finas que irradian del cuerpo, como `sun.lineCount`. `0` no dibuja ninguna                                                                                                                                                                                                                                                         |
| `bodies[].lineStart`   | no          | decimal, 0 a 1000                 | `0.25`             | Dónde empiezan las líneas, como múltiplo de `bodies[].size`, como `sun.lineStart`                                                                                                                                                                                                                                                                   |
| `bodies[].lineLength`  | no          | decimal, 0 a 1000                 | `3`                | Hasta dónde llega cada línea más allá de su inicio, como múltiplo de `bodies[].size`, como `sun.lineLength`. La línea se desvanece hasta desaparecer en su extremo                                                                                                                                                                                  |
| `bodies[].lineWidth`   | no          | decimal, 0 a 10                   | `0.02`             | Ancho total de la línea como fracción de `bodies[].size`, como `sun.lineWidth`                                                                                                                                                                                                                                                                      |
| `bodies[].lineColor`   | no          | color hexadecimal                 | `#40C0C0C0`        | Color de las líneas, como `sun.lineColor`. Con 8 dígitos es ARGB y con 6 dígitos es totalmente opaco                                                                                                                                                                                                                                                |
| `stars.count`          | no          | entero                            | `1500`             | Cuántas estrellas                                                                                                                                                                                                                                                                                                                                   |
| `stars.size`           | no          | decimal                           | `0.15`             | La estrella más pequeña; la mayor es dos tercios más grande                                                                                                                                                                                                                                                                                         |

### Niebla, luz, nubes y calor

*dimensiones*

Estas claves van en el bloque `sky` junto a las más antiguas, que siguen funcionando como antes. Todas se dibujan solo en el cliente, así que un servidor dedicado las ignora y ningún guardado cambia.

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

`fogColor: "sample"` lee los bloques superiores de un cuadrado de 33 por 33 bloques alrededor del jugador una vez por segundo, ilumina sus colores de mapa según la hora del día y los mezcla con el color del cielo. La niebla se acerca poco a poco a cada nueva muestra. `fogDensity` funciona con un color de niebla muestreado, con uno fijo o sin ninguno. Bajo el agua, en la lava y mientras se está cegado se mantiene la niebla de vanilla.

`lightSkyColor` y `lightBlockColor` tiñen el mapa de luz, así que cada bloque iluminado y cada mob adoptan el tinte. `skyFactor` escala lo brillante que parece la luz del día, mientras que el nivel de luz que el servidor cuenta para la aparición de mobs y los cultivos sigue igual.

Sin `cloudLayers`, `cloudSpeed` cambia la velocidad de la única capa de vanilla situada en `cloudHeight`. Con `cloudLayers`, cada entrada es una capa propia, y `cloudHeight`, `cloudSpeed` y `cloudColor` rellenan lo que una entrada deje sin indicar. `renderClouds: false` sigue sin dibujar ninguna.

`sunBrightness` y `moonBrightness` atenúan el sol y la luna además del desvanecimiento por lluvia de vanilla, tanto en el cielo de vanilla como en el tuyo de [El renderizador del cielo](#el-renderizador-del-cielo).

`fogDimsSky` permite que la niebla espesa oculte el cielo. El sol, la luna, los cuerpos y las estrellas de [tu propio cielo](#el-renderizador-del-cielo), el [skybox y la aurora](#skybox-aurora-y-arcoíris) se desvanecen según `fogDimsSky` multiplicado por la densidad de niebla vigente, incluida la de una [ventana de tiempo](#el-bloque-time), y el skybox toma el color de la niebla al desvanecerse. El arcoíris no se desvanece con ella.

`heat` extiende un espejismo ondulante sobre la vista mientras el jugador está en un bioma al menos tan cálido como `minTemperature`. Un desierto es 2.0 y las llanuras 0.8. El espejismo aparece y se desvanece a lo largo de unos segundos y no se muestra bajo el agua. Necesita compatibilidad con shaders de la tarjeta gráfica y se desactiva mientras haya otro shader de pantalla completa activo, como la vista de espectador.

`mode` decide dónde se aplica el espejismo. `screen` deforma una franja fija en la parte inferior de la pantalla, mire donde mire el jugador. `world` sigue el terreno: lo que queda a menos de `startDistance` bloques se mantiene nítido, el espejismo va creciendo hacia el borde lejano de la distancia de renderizado, donde se cierra la niebla, y el cielo nunca se ve afectado, tanto si el jugador mira hacia abajo, al frente o hacia arriba.

| Clave                  | Obligatorio | Valor             | Por defecto   | Qué hace                                                                                                                |
| ---------------------- | ----------- | ----------------- | ------------- | ----------------------------------------------------------------------------------------------------------------------- |
| `cloudLayers[].height` | no          | decimal           | `cloudHeight` | Dónde se sitúa la capa                                                                                                  |
| `cloudLayers[].speed`  | no          | decimal           | `cloudSpeed`  | A qué velocidad se desplaza. `0` la deja quieta, un valor negativo la invierte                                          |
| `cloudLayers[].color`  | no          | color hexadecimal | `cloudColor`  | Su tinte                                                                                                                |
| `heat.strength`        | no          | decimal, de 0 a 1 | `0.1`         | Lo intenso que es el espejismo                                                                                          |
| `heat.minTemperature`  | no          | decimal           | `1.5`         | La temperatura de bioma más baja que produce espejismo                                                                  |
| `heat.dayOnly`         | no          | booleano          | `true`        | `true`: el espejismo se desvanece con la luz del día y desaparece de noche. `false`: no se desvanece con la luz del día |
| `heat.mode`            | no          | cadena            | `screen`      | Dónde se aplica el espejismo, `screen` o `world`                                                                        |
| `heat.startDistance`   | no          | decimal           | `32`          | En el modo `world`, a cuántos bloques de distancia empieza el espejismo                                                 |
| `fogDimsSky`           | no          | decimal, de 0 a 1 | `0`           | Cuánto desvanece la niebla el cielo. `0` lo deja como está                                                              |

### Oscuridad total

*dimensiones*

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

`darkness` quita la luz mínima que el juego añade en todas partes, de modo que una cueva o una habitación sin antorcha queda negra y solo se ven la luz de los bloques y la del cielo. Sin la clave, la dimensión se ve como siempre. Funciona en las dimensiones propias de RDPL y, mediante un archivo para una [dimensión existente](#dimensiones-existentes), en el overworld, el Nether, el End y las dimensiones de otros mods; una dimensión sin ese archivo conserva su luz de siempre. Se dibuja solo en el cliente, así que el nivel de luz que el servidor cuenta para la aparición de mobs y los cultivos no cambia.

`mode` decide qué pasa con la luz del cielo por la noche. `full` la reduce también a nada. `block` conserva la luz nocturna del cielo de vanilla y solo quita el mínimo bajo la luz de los bloques. `moon` fija la luz nocturna del cielo según la luna: `moonLight` contiene cinco valores para el 0, 25, 50, 75 y 100 % de luna visible, de `0` (negro) a `1` (tan claro como de día), así que con `0` la luna nueva es oscuridad total.

En el Nether, `darkness` quita también su propio mínimo de luz, más alto, salvo que el archivo fije `ambientLight`, que entonces decide. En el End se mantiene su resplandor uniforme, que aclara un poco todo; con `endGlow` en `false` también desaparece. La visión nocturna sigue iluminando la oscuridad.

`grayNight`, en los modos `block` y `moon`, pinta de gris los lugares con luz del cielo en lugar del leve azul de la noche de vanilla; en el modo `block` además los aclara un poco. En el modo `full` el mismo gris aparece mientras el jugador tiene visión nocturna. `gamma` fija el ajuste de brillo en ese valor mientras el jugador está en la dimensión, y el control deslizante de los ajustes de vídeo lo muestra y no se puede mover.

| Clave                | Obligatorio | Valor                          | Por defecto                      | Qué hace                                                                                                         |
| -------------------- | ----------- | ------------------------------ | -------------------------------- | ---------------------------------------------------------------------------------------------------------------- |
| `darkness.mode`      | no          | cadena                         | `full`                           | `full`, `block` o `moon`, como se explica arriba                                                                 |
| `darkness.moonLight` | no          | lista de 5 decimales, de 0 a 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | En el modo `moon`, la luz nocturna del cielo con el 0, 25, 50, 75 y 100 % de luna                                |
| `darkness.grayNight` | no          | booleano                       | `false`                          | `true`: luz nocturna del cielo gris en los modos `block` y `moon`. `false`: la luz del cielo no es gris de noche |
| `darkness.endGlow`   | no          | booleano                       | `true`                           | `true`: en el End conserva el resplandor uniforme; `false` lo quita                                              |
| `darkness.gamma`     | no          | decimal, de 0 a 1              | ninguno                          | Fija el ajuste de brillo en esta dimensión                                                                       |

### Nieve, fluidos, estrellas y rayos

*dimensiones*

Estas claves también van en el bloque `sky` y también se dibujan solo en el cliente.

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
    "birchTint": "#C0D060",
    "tintMode": "multiply"
  }
}
```

`birchTint` multiplica por separado el color de las hojas de abedul. Si falta, las hojas de abedul usan `foliageTint` como las demás hojas.

`grassTint` multiplica el color de la hierba, la hierba alta, los helechos y la caña de azúcar, y `foliageTint` el de las hojas y las enredaderas. Con el `tintMode` por defecto, el color propio del bioma sigue viéndose, y ambas claves funcionan dentro del `sky` de un entorno, que es como una estación cambia las plantas. Los objetos en la mano y en los menús conservan sus colores.

`tintMode` fija cómo `grassTint`, `foliageTint` y `birchTint` se combinan con el color propio de la planta. `multiply`, el valor por defecto, los multiplica, así que el color del bioma sigue viéndose. `overlay` conserva las zonas claras y oscuras del bioma pero lo acerca al tinte, y un gris medio `#808080` lo deja más o menos como estaba. `absolute` pinta el propio color del tinte en todos los biomas, salvo el sombreado de la textura; las hojas de abedul y de abeto, que vanilla dibuja en un color fijo, también lo toman, así que un `birchTint` absoluto da al abedul su propio color. Un tinte que falta mantiene el color propio de la planta en todos los modos.

`snowColor` tiñe las capas de nieve y los bloques de nieve del suelo. El `snowColor` propio de un bioma tiene prioridad sobre el de la dimensión, y los colores se funden en los bordes entre biomas como lo hace la hierba.

`waterFogColor` y `lavaFogColor` sustituyen el color de la niebla que ve la cámara bajo el agua o dentro de la lava. La noche, la profundidad y la visión nocturna lo siguen oscureciendo o aclarando como hacen con el color de vanilla.

`starColor` tiñe las estrellas, tanto en el cielo de vanilla como en el tuyo de [El renderizador del cielo](#el-renderizador-del-cielo). `starTwinkle` las hace titilar: las estrellas se reparten en ocho grupos que se apagan y se avivan cada uno a su ritmo, y el valor indica cuánto se apagan; con `1` un grupo desaparece del todo en su punto más bajo.

`lightningColor` tiñe los rayos.

| Clave            | Obligatorio | Valor                              | Por defecto   | Qué hace                                                                                                        |
| ---------------- | ----------- | ---------------------------------- | ------------- | --------------------------------------------------------------------------------------------------------------- |
| `snowColor`      | no          | color hexadecimal                  | blanco        | Tinte de las capas y los bloques de nieve                                                                       |
| `waterFogColor`  | no          | color hexadecimal                  | `050533`      | Color de la niebla bajo el agua                                                                                 |
| `lavaFogColor`   | no          | color hexadecimal                  | `991A00`      | Color de la niebla en la lava                                                                                   |
| `starColor`      | no          | color hexadecimal                  | blanco        | Tinte de las estrellas                                                                                          |
| `starTwinkle`    | no          | decimal, de 0 a 1                  | `0.0`         | Cuánto se apagan las estrellas al titilar. `0` las deja fijas                                                   |
| `grassTint`      | no          | color hexadecimal                  | blanco        | Multiplica el color de la hierba, la hierba alta, los helechos y la caña de azúcar, según `tintMode`            |
| `foliageTint`    | no          | color hexadecimal                  | blanco        | Multiplica el color de las hojas y las enredaderas, según `tintMode`                                            |
| `birchTint`      | no          | color hexadecimal                  | `foliageTint` | Multiplica el color de las hojas de abedul, según `tintMode`                                                    |
| `tintMode`       | no          | `multiply`, `overlay` o `absolute` | `multiply`    | Cómo se combinan los tres tintes de la planta con su propio color: multiplicados, superpuestos o sustituyéndolo |
| `lightningColor` | no          | color hexadecimal                  | `737380`      | Tinte de los rayos                                                                                              |

### Skybox, aurora y arcoíris

*dimensiones*

Estas claves también van en el bloque `sky`, y también se dibujan solo en el cliente.

```json
{
  "sky": {
    "skybox": {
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

`skybox.yaw` gira el skybox en el sentido de las agujas del reloj visto desde arriba, `skybox.pitch` lo inclina sobre el eje este-oeste y `skybox.roll` sobre el eje norte-sur, y `skybox.spin` lo sigue girando sobre su propio polo, después de `pitch` y `roll`, en grados por segundo de tiempo de juego; un valor positivo lo gira en el sentido de las agujas del reloj visto desde arriba, como `yaw`. Con `skybox.followsTime` en `true`, gira durante el día junto con las estrellas. `aurora.yaw` gira las cortinas en el sentido de las agujas del reloj visto desde arriba. El arcoíris, el resplandor del amanecer y las estrellas no giran.

Una sola imagen que envuelve todo el cielo en lugar de las seis caras:

```json
{
  "sky": {
    "skybox": {
      "panorama": "mypack:textures/sky/panorama.png"
    }
  }
}
```

`skybox` pinta tus propias imágenes en el cielo, detrás del resplandor del amanecer, el sol, la luna y las estrellas. Indica las seis caras de un cubo como rutas de textura completas, dispuestas como el cubo desplegado: `up` toca el borde superior de `north`, `down` su borde inferior, `west` queda a su izquierda y `east` a su derecha, con `south` después de `east`. O bien indica solo `panorama`, una imagen 2:1 que envuelve todo el cielo: su borde izquierdo mira al norte y recorre el cielo en el sentido de las agujas del reloj por el este, el sur y el oeste; su fila superior queda justo encima y la inferior justo debajo. Una skybox a la que le falta una cara y no tiene panorama se omite, con un error en el registro.

`aurora` cuelga cortinas luminosas bajas sobre el cielo del norte durante la noche. Ondean despacio, aparecen al ponerse el sol y desaparecen de día y con lluvia. `color` es el color de su base y `topColor` aquel en el que se desvanecen arriba.

`rainbow` muestra un arcoíris frente al sol cuando la lluvia para de día. Se desvanece en los dos minutos siguientes al final de la lluvia, y un nuevo chaparrón lo borra.

El skybox, la aurora y el arcoíris pueden esperar a la investigación, igual que un [cuerpo](#el-renderizador-del-cielo). Asígnales `gate`, el nombre de una [puerta](06-the-world-2.md#puertas), y solo se muestran cuando esa puerta esté abierta para el jugador. Para el arcoíris, escribe un objeto en lugar de `true`.

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

Ninguna clave de vanilla da a una dimensión sus propias imágenes de cielo, una aurora o un arcoíris, así que estas claves funcionan igual en todas las versiones.

| Clave                | Obligatorio | Valor                             | Por defecto | Qué hace                                                                                                                                                                                       |
| -------------------- | ----------- | --------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | no          | ruta de textura                   | ninguno     | Una cara del cubo: `up`, `down`, `north`, `east`, `south` o `west`. Hacen falta las seis                                                                                                       |
| `skybox.panorama`    | no          | ruta de textura                   | ninguno     | Una imagen que envuelve todo el cielo, en lugar de las caras                                                                                                                                   |
| `skybox.yaw`         | no          | decimal, grados                   | `0`         | Gira el skybox en el sentido de las agujas del reloj visto desde arriba                                                                                                                        |
| `skybox.pitch`       | no          | decimal, grados                   | `0`         | Inclina el skybox sobre el eje este-oeste                                                                                                                                                      |
| `skybox.roll`        | no          | decimal, grados                   | `0`         | Inclina el skybox sobre el eje norte-sur                                                                                                                                                       |
| `skybox.spin`        | no          | decimal, grados por segundo       | `0`         | Sigue girando el skybox sobre su propio polo, después de `pitch` y `roll`                                                                                                                      |
| `skybox.flip`        | no          | `horizontal`, `vertical` o `both` | ninguno     | Refleja todo el skybox igual: `horizontal` de izquierda a derecha, `vertical` de arriba abajo, `both` en ambos sentidos. Cualquier otro valor registra una advertencia y se dibuja sin reflejo |
| `skybox.followsTime` | no          | booleano                          | `false`     | `true`: el skybox gira a lo largo del día junto con las estrellas. `false`: no lo hace                                                                                                         |
| `aurora.color`       | no          | color hexadecimal                 | `40FF90`    | Color en la base de las cortinas                                                                                                                                                               |
| `aurora.topColor`    | no          | color hexadecimal                 | `8040FF`    | Color arriba, donde las cortinas se desvanecen                                                                                                                                                 |
| `aurora.yaw`         | no          | decimal, grados                   | `0`         | Gira las cortinas en el sentido de las agujas del reloj visto desde arriba. `0` es el norte                                                                                                    |
| `rainbow`            | no          | booleano u objeto                 | `false`     | `true` u objeto: muestra un arcoíris después de la lluvia. `false`: no hay arcoíris                                                                                                            |
| `skybox.gate`        | no          | nombre de puerta                  | ninguno     | Oculta el skybox a cada jugador hasta que esta puerta esté abierta para él. Un nombre que ninguna puerta tiene lo muestra y registra un error                                                  |
| `aurora.gate`        | no          | nombre de puerta                  | ninguno     | Lo mismo para la aurora                                                                                                                                                                        |
| `rainbow.gate`       | no          | nombre de puerta                  | ninguno     | Lo mismo para el arcoíris                                                                                                                                                                      |

### El bloque `physics`

*dimensiones*

| Clave          | Obligatorio | Valor                | Por defecto       | Qué hace                                                                               |
| -------------- | ----------- | -------------------- | ----------------- | -------------------------------------------------------------------------------------- |
| `gravity`      | no          | decimal, mayor que 0 | `1.0`             | Aceleración de caída aquí, como multiplicador de vanilla. `0.17` es como la de la Luna |
| `fallDamage`   | no          | decimal, mayor que 0 | `1.0`             | Daño por caída aquí, como multiplicador                                                |
| `arrowGravity` | no          | decimal, mayor que 0 | sigue a `gravity` | Con qué rapidez caen aquí las flechas, como multiplicador                              |

Son los mismos multiplicadores que en [Física del mundo](11-reference.md#física-del-mundo), establecidos en la dimensión. La línea `dimension=value` de una plantilla de mundo para esta dimensión sigue ganando; un valor suelto de la plantilla de mundo cubre solo las dimensiones que no establecen nada propio. En un [cuerpo de Galacticraft](#cuerpos-de-galacticraft) los aplica Galacticraft.

### Daño por oscuridad

*dimensiones*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05, "immunity": "minecraft:night_vision", "immuneItems": [ "mypack:miner_helmet", "#itemLamp" ], "immuneTeams": [ "miners" ] }
}
```

Un jugador que está donde la luz es igual o menor que `brightness` recibe `damage` cada `interval` ticks. Los jugadores en modo creativo o espectador quedan a salvo, y también todos cuando el mod Grue está instalado. Entonces Grue caza en la oscuridad en su lugar; añade el id de la dimensión a la lista blanca de dimensiones de Grue. `brightness` es la luz en la que está el jugador, de 0 a 1: con `ambientLight` en `0`, `0.05` equivale a un nivel de luz 2 o menos. El daño ignora la armadura, y solo el servidor lo calcula, así que también afecta a los jugadores sin el mod.

| Clave                    | Obligatorio | Valor                                  | Por defecto | Qué hace                                                                                                                                                                                 |
| ------------------------ | ----------- | -------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `darkDamage.damage`      | no          | decimal, mayor que 0                   | `2.0`       | Salud que se quita por golpe. `2.0` es un corazón                                                                                                                                        |
| `darkDamage.interval`    | no          | entero, ticks, 1 o más                 | `100`       | Ticks entre golpes. `100` son 5 segundos                                                                                                                                                 |
| `darkDamage.brightness`  | no          | decimal, 0 a 1                         | `0.05`      | Golpea con esta luz o más oscuro                                                                                                                                                         |
| `darkDamage.immunity`    | no          | nombre de poción                       | ninguno     | Un jugador con este efecto no recibe daño por oscuridad. Igual que [exposición](05-creatures-and-hazards-2.md#exposiciones) `immunity`                                                   |
| `darkDamage.immuneItems` | no          | lista de nombres de ítem               | ninguno     | Un jugador que lleve o sostenga cualquiera de estos ítems (ranuras de armadura, ambas manos y ranuras de Baubles) no recibe daño por oscuridad. Un nombre también puede ser `#ore` o `*` |
| `darkDamage.immuneTeams` | no          | lista de nombres de equipo de marcador | ninguno     | Los miembros de estos equipos no reciben daño por oscuridad                                                                                                                              |

### Eventos del cielo

*dimensiones*

```json
{
  "skyEvents": [
    { "type": "star", "chance": 0.3, "per": "player_minute", "night": true, "item": "mypack:fallen_star",
      "height": [32, 64], "sound": "mypack:star_fall", "trail": "fireworksSpark" },
    { "type": "meteor", "chance": { "day": 0.004, "night": 0.007 }, "graceDays": 10, "radius": 1000,
      "keepOff": { "chunks": 14, "ticks": 12000 }, "block": "minecraft:magma", "trail": "flame",
      "structures": [ { "template": "mypack:meteor_small", "weight": 3 }, { "template": "mypack:meteor_big", "weight": 1 } ],
      "explosion": 4.0, "summons": [ { "entity": "minecraft:zombie", "min": 1, "max": 3 } ],
      "message": "A meteor has struck the ground!", "sound": "mypack:meteor_impact", "locateAs": "meteor",
      "afterVisit": { "dimension": "mypack:ruby", "chance": { "day": 0.01, "night": 0.02 } } }
  ]
}
```

Una estrella puede llevar luz con `lightBlock`, como en `{ "type": "star", "item": "mypack:fallen_star", "lightBlock": "mypack:star_light" }`: unas dos veces por segundo, mientras una estrella caída de este evento esté en el suelo o cayendo en la dimensión, ese bloque se pone en la celda de aire donde está, y se quita en cuanto la estrella se mueve o se recoge. Haz de `lightBlock` un bloque invisible con un nivel de `light` y sin colisión (`opaque` y `fullCube` en false, `lightOpacity` 0, `bounds` pequeños). El juego recuerda las celdas iluminadas solo mientras está en marcha, así que tras un reinicio un bloque de luz sobrante se queda hasta que algo lo quite; dale al bloque un `randomTick` (una clave de bloque) que lo convierta en `minecraft:air` (por ejemplo con `chance` `0.5`) para que desaparezca solo. Un meteorito no necesita esta clave, porque su `block` que cae puede ser un bloque con nivel de `light`.

`afterVisit` cambia la probabilidad una vez que cualquier jugador ha estado en la dimensión nombrada, en cualquier momento desde el comienzo del mundo: la dimensión es un nombre o id como en las listas `dimensions`, y su `chance` admite las mismas dos formas que la del evento (un número, o `day` y `night`); si se omite, queda la del evento. Hasta entonces vale la `chance` propia del evento.

Cada minuto, cada jugador tiene una `chance` de ver caer una estrella: aparece un ítem del tipo `item` a entre 16 y 48 bloques, a `height` bloques por encima de él, y cae al suelo con una estela de partículas, donde cualquiera puede recogerlo. Las estrellas son ítems soltados normales y la estela son partículas normales, así que los jugadores sin el mod también las ven. La tirada se hace para cada jugador de la dimensión, solo mientras la dimensión (o su [entorno](#entornos)) liste el evento. La estrella que cae es un ítem normal, así que se guarda con el mundo como cualquier objeto soltado; tras un reinicio sigue donde cayó, pero sin estela.

Un meteoro es un bloque que cae en picado y golpea: explota, deja una estructura y puede traer criaturas consigo. Cae a menos de `radius` bloques del jugador para el que se hizo la tirada. Si ese punto está fuera del terreno cargado, el meteoro espera y golpea la primera vez que el punto se carga, así que los meteoros también caen donde no hay nadie; `locateAs` hace que cada meteoro se pueda encontrar con `/locate <nombre>`, incluidos los que esperan. `keepOff` evita que un segundo meteoro caiga cerca de uno reciente. Ningún meteoro cae durante los primeros `graceDays` días del mundo. Un meteoro en el aire cuando el servidor se detiene, o cuando su zona se descarga, se guarda con el mundo y sigue cayendo, con su estela, cuando la zona vuelve a cargarse; lo que hace al impactar se decide en el momento de la tirada. Los meteoros son bloques que caen, partículas, explosiones y texto de chat normales, así que los jugadores sin el mod también los ven, siempre que `block` sea un bloque de vanilla.

| Clave                               | Obligatorio | Valor                                                     | Por defecto       | Qué hace                                                                                                                                  |
| ----------------------------------- | ----------- | --------------------------------------------------------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `skyEvents[].type`                  | sí          | `star`, `meteor`                                          | ninguno           | El tipo de evento. Las entradas de otro tipo se ignoran                                                                                   |
| `skyEvents[].item`                  | sí          | id de ítem                                                | ninguno           | El ítem que cae. Solo estrellas                                                                                                           |
| `skyEvents[].chance`                | no          | flotante, 0 a 1, o { "day": flotante, "night": flotante } | `0.3`             | Probabilidad por jugador cada vez. `1` es siempre. La forma de objeto da una probabilidad de día y otra de noche                          |
| `skyEvents[].per`                   | no          | `player_minute`                                           | `player_minute`   | Con qué frecuencia se hace la tirada de la probabilidad: una vez por minuto para cada jugador                                             |
| `skyEvents[].night`                 | no          | booleano                                                  | `false`           | `true` hace que el evento ocurra solo de noche (una probabilidad de día de 0)                                                             |
| `skyEvents[].height`                | no          | `[min, max]`, 1 a 256                                     | `[32, 64]`        | Bloques por encima del jugador donde aparece una estrella, o por encima del suelo donde aparece un meteoro                                |
| `skyEvents[].sound`                 | no          | id de sonido                                              | ninguno           | Sonido que suena cerca del jugador cuando cae una estrella, o donde impacta un meteoro                                                    |
| `skyEvents[].trail`                 | no          | nombre de partícula                                       | ninguno           | Partícula que queda a lo largo de la caída, como `fireworksSpark`                                                                         |
| `skyEvents[].lightBlock`            | no          | id de bloque                                              | ninguno           | Solo estrellas. Un bloque que se pone como luz en la celda de aire donde está o cae una estrella, y se quita cuando se mueve o desaparece |
| `skyEvents[].afterVisit.dimension`  | no          | nombre o id de dimensión                                  | ninguno           | Una vez que cualquier jugador ha visitado esta dimensión, `afterVisit.chance` sustituye a `chance`. Obligatorio si se da `afterVisit`     |
| `skyEvents[].afterVisit.chance`     | no          | flotante, 0 a 1, o { "day": flotante, "night": flotante } | la del evento     | La probabilidad tras la visita. `night` en `true` en el evento sigue anulando el valor de día                                             |
| `skyEvents[].graceDays`             | no          | número entero, 0 o más                                    | `0`               | Solo meteoros. Días al inicio del mundo en que no cae ningún meteoro                                                                      |
| `skyEvents[].radius`                | no          | número entero, 0 a 100000                                 | `128`             | Solo meteoros. Bloques desde el jugador donde puede caer el meteoro                                                                       |
| `skyEvents[].block`                 | no          | id de bloque                                              | `minecraft:magma` | Solo meteoros. El bloque que cae                                                                                                          |
| `skyEvents[].keepOff.chunks`        | no          | número entero                                             | `0`               | Solo meteoros. Ningún otro meteoro cae a menos de este número de chunks de este. `0` lo desactiva                                         |
| `skyEvents[].keepOff.ticks`         | no          | número entero                                             | `0`               | Solo meteoros. Cuánto dura `keepOff.chunks`, en ticks                                                                                     |
| `skyEvents[].structures`            | no          | lista de objetos                                          | ninguno           | Solo meteoros. Estructuras que quedan en el impacto, una elegida por peso, centrada en el punto de impacto                                |
| `skyEvents[].structures[].template` | sí          | id de plantilla de estructura                             | ninguno           | La estructura                                                                                                                             |
| `skyEvents[].structures[].weight`   | no          | número entero, 1 o más                                    | `1`               | Qué probable es que se elija                                                                                                              |
| `skyEvents[].explosion`             | no          | flotante, 0 a 16                                          | `0`               | Solo meteoros. Fuerza de la explosión en el impacto (la de TNT es 4). `0` no hay ninguna                                                  |
| `skyEvents[].summons`               | no          | lista de objetos                                          | ninguno           | Solo meteoros. Criaturas que aparecen en el impacto                                                                                       |
| `skyEvents[].summons[].entity`      | sí          | id de entidad                                             | ninguno           | La criatura                                                                                                                               |
| `skyEvents[].summons[].min`         | no          | número entero, 0 a 64                                     | `1`               | Mínimo que aparecen                                                                                                                       |
| `skyEvents[].summons[].max`         | no          | número entero, 0 a 64                                     | `min`             | Máximo que aparecen                                                                                                                       |
| `skyEvents[].message`               | no          | texto                                                     | ninguno           | Solo meteoros. Línea de chat enviada a cada jugador de la dimensión en el impacto                                                         |
| `skyEvents[].locateAs`              | no          | nombre                                                    | ninguno           | Solo meteoros. Nombre bajo el que `/locate` encuentra el meteoro                                                                          |

### El bloque `time`

*dimensiones*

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

`windows` cambia unas pocas claves de `sky` y `weather` durante parte de cada día: aquí, niebla por la noche, una niebla más ligera y un sol rojizo y brumoso hacia el amanecer, y lluvia solo de noche. `from` y `to` son horas del día en la escala habitual de 24000 ticks, donde 0 es el amanecer, 6000 el mediodía, 12000 el atardecer y 18000 la medianoche, y se estiran con `dayLength`, así que 13000 es siempre justo después del atardecer. Una ventana cuyo `from` es mayor que su `to` pasa de largo la medianoche. Donde las ventanas se solapan, cuenta la primera de la lista. Con `fixedTime` la hora del día nunca se mueve, así que una ventana se aplica siempre o nunca.

Los cambios de niebla y de sol se funden al empezar y al terminar una ventana en uno o dos segundos. Fuera de todas las ventanas se aplican las claves propias de la dimensión.

| Clave                             | Obligatorio | Valor                        | Por defecto        | Qué hace                                                                                                                                            |
| --------------------------------- | ----------- | ---------------------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dayLength`                       | no          | entero, ticks                | `24000`            | Cuánto dura aquí un día con su noche. La fase de la luna sigue dando una vuelta cada 24000 ticks                                                    |
| `windows[].from`                  | sí          | entero, de 0 a 24000         |                    | Hora del día en que empieza la ventana                                                                                                              |
| `windows[].to`                    | sí          | entero, de 0 a 24000         |                    | Hora del día en que termina                                                                                                                         |
| `windows[].sky.fogDensity`        | no          | decimal, de 0 a 1            | la de la dimensión | [`fogDensity`](#el-bloque-sky) durante la ventana                                                                                                   |
| `windows[].sky.fogColor`          | no          | color hexadecimal o `sample` | la de la dimensión | [`fogColor`](#el-bloque-sky) durante la ventana                                                                                                     |
| `windows[].sky.sun.color`         | no          | color hexadecimal            | la de la dimensión | [`sun.color`](#el-renderizador-del-cielo) durante la ventana                                                                                        |
| `windows[].sky.sun.auraColor`     | no          | color hexadecimal            | la de la dimensión | [`sun.auraColor`](#el-renderizador-del-cielo) durante la ventana                                                                                    |
| `windows[].weather.precipitation` | no          | `false`                      | la de la dimensión | `false`: la lluvia y las tormentas se extinguen y no vuelven mientras dure la ventana                                                               |
| `windows[].weather.alwaysRain`    | no          | booleano                     | la de la dimensión | `true`: [`alwaysRain`](#el-bloque-weather) es `true` durante la ventana. `false`: [`alwaysRain`](#el-bloque-weather) es `false` durante la ventana. |

Cualquier otra clave de una ventana se ignora con un error en el log, igual que `precipitation: true` o `alwaysRain: true` en una dimensión cuyo `precipitation` está en `false`.

### El bloque `weather`

*dimensiones*

| Clave                   | Obligatorio | Valor                        | Por defecto              | Qué hace                                                                                                                                                                                                                                                              |
| ----------------------- | ----------- | ---------------------------- | ------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | no          | booleano                     | `true`                   | `true`: el clima sigue lo que marque el ciclo. `false`: aquí nunca llueve, nieva ni hay tormentas                                                                                                                                                                     |
| `lightning`             | no          | booleano                     | `true`                   | `true`: la lluvia y las tormentas llegan con rayos. `false`: llegan sin rayos                                                                                                                                                                                         |
| `snow`                  | no          | booleano                     | `true`                   | `true`: la nieve se acumula. `false`: la nieve nunca se acumula                                                                                                                                                                                                       |
| `freeze`                | no          | booleano                     | `true`                   | `true`: el agua se congela en los lugares fríos. `false`: el agua nunca se congela                                                                                                                                                                                    |
| `alwaysRain`            | no          | booleano                     | `false`                  | `true`: aquí llueve todo el tiempo sin claros, antes que cualquier `cycle`. `false`: el `cycle` marca el tiempo como de costumbre. Con `precipitation` en `false` no se usa                                                                                           |
| `cycle.rainTicks`       | no          | entero o `[min, max]`        | `[1000, 4600]`           | Cuánto dura un chaparrón                                                                                                                                                                                                                                              |
| `cycle.clearTicks`      | no          | entero o `[min, max]`        | `[1000, 3000]`           | Cuánto dura el periodo seco entre chaparrones                                                                                                                                                                                                                         |
| `cycle.maxStrength`     | no          | decimal, mayor que 0 hasta 1 | `0.6`                    | Lo fuerte que llega a ser un chaparrón. Cada chaparrón oscila entre una cuarta parte de este valor y su totalidad. Durante una tormenta eléctrica la lluvia ignora este valor y crece hasta la fuerza máxima                                                          |
| `cycle.thunderTicks`    | no          | entero o `[min, max]`        | ninguno                  | Cuánto dura una tormenta eléctrica. Sin él, el ciclo nunca produce tormentas                                                                                                                                                                                          |
| `cycle.calmTicks`       | no          | entero o `[min, max]`        | `[12000, 180000]`        | Cuánto dura la calma entre tormentas                                                                                                                                                                                                                                  |
| `cycle.thunderStrength` | no          | decimal, mayor que 0 hasta 1 | `1`                      | Lo oscura que se pone una tormenta. Los rayos caen solo por encima de `0.9`                                                                                                                                                                                           |
| `rain.particle`         | no          | nombre de partícula          | `droplet`                | Lo que salpica donde cae la lluvia                                                                                                                                                                                                                                    |
| `rain.sound`            | no          | nombre de sonido             | `minecraft:weather.rain` | El sonido de la lluvia                                                                                                                                                                                                                                                |
| `rain.volume`           | no          | decimal                      | `0.2`                    | Su volumen, reducido a la mitad cuando la lluvia cae sobre ti                                                                                                                                                                                                         |
| `rain.interval`         | no          | entero                       | `3`                      | Lo espaciado que suena; más alto es más escaso, `0` lo reproduce en cada ocasión                                                                                                                                                                                      |
| `rain.color`            | no          | color hexadecimal            | `#FFFFFF`                | Tinte de la lluvia al caer                                                                                                                                                                                                                                            |
| `rain.snowColor`        | no          | color hexadecimal            | `#FFFFFF`                | Tinte de la nieve al caer                                                                                                                                                                                                                                             |
| `rain.colorMode`        | no          | `multiply` o `solid`         | `multiply`               | Cómo se combina `rain.color` con la textura de la lluvia: `multiply` tiñe las rayas gris azuladas, así que los colores claros salen oscuros; `solid` dibuja las rayas en `rain.color`, conservando su forma y transparencia; la luz de la noche sigue oscureciéndolas |
| `rain.angle`            | no          | decimal, de 0 a 180          | `0`                      | Grados respecto a la vertical hacia abajo: `90` sopla de lado, `180` sube en vertical. Se dibuja inclinada 75 grados como máximo                                                                                                                                      |
| `rain.heading`          | no          | decimal, grados              | `0`                      | Hacia dónde sopla: `0` sur, `90` oeste, `180` norte, `270` este                                                                                                                                                                                                       |
| `rain.splashColor`      | no          | color hexadecimal            | sin tinte                | Tinte de las salpicaduras donde cae la lluvia. Sin él, no llevan tinte                                                                                                                                                                                                |
| `rain.splashUpward`     | no          | booleano                     | `false`                  | `true`: la lluvia que sube (`angle` mayor que `90`) sigue salpicando el suelo y sonando. `false`: la lluvia que sube no salpica ni suena                                                                                                                              |
| `wind.gust`             | no          | decimal, de 0 a 90           | `15`                     | Grados que una ráfaga suma a `angle` en su punto máximo, sin pasar nunca de la horizontal                                                                                                                                                                             |
| `wind.every`            | no          | entero o `[min, max]`        | `[200, 600]`             | Ticks entre una ráfaga y la siguiente                                                                                                                                                                                                                                 |
| `wind.swing`            | no          | decimal, de 0 a 180          | `30`                     | Grados que una ráfaga desvía `heading` hacia cada lado                                                                                                                                                                                                                |

Un bloque `wind` vuelve racheada la lluvia. De vez en cuando, una ráfaga la inclina hasta `gust` grados más y desvía su rumbo hasta `swing` grados hacia un lado; crece y se apaga en menos de cuatro segundos, y las ráfagas llegan cada `every` ticks. La lluvia y la nieve se inclinan con ella, y las partículas ambientales de la dimensión derivan hacia donde se inclina la lluvia, haya ráfagas o no. Un bloque `wind` sin bloque `rain` deja la lluvia con sus valores por defecto.

Las demás dimensiones comparten la lluvia del Overworld. Un `cycle` da a esta un clima propio: los chaparrones vienen y van con los tiempos indicados arriba, haga lo que haga el Overworld. Con `thunderTicks` también hay tormentas, con tiempos propios; una tormenta que coincide con un chaparrón lleva el chaparrón a toda su fuerza, oscurece el cielo y, con `lightning` en `true`, trae rayos. `weatherCeiling` en una [plantilla de mundo](#plantillas-de-mundo) sigue limitando hasta dónde llega la lluvia. Una [ventana de tiempo](#el-bloque-time) con `precipitation: false` deja la lluvia para el resto del día: un chaparrón que ya cae se apaga en unos segundos y el clima espera a que termine la ventana, y una con `alwaysRain` hace que llueva a cántaros durante su parte del día.

Un bloque `rain` cambia el aspecto y el sonido de la lluvia y la nieve aquí, con o sin `cycle`; sin él tienen el aspecto y el sonido de vanilla. Funciona igual en un planeta o una luna de Galacticraft.

### El bloque `ambience`

*dimensiones*

| Clave            | Obligatorio | Valor                 | Por defecto      | Qué hace                                                                                                                                                                                                                      |
| ---------------- | ----------- | --------------------- | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `music`          | no          | nombre de sonido      | ninguno          | Música que suena aquí en lugar de las pistas habituales, también en creativo. Al llegar, corta la pista que suena                                                                                                             |
| `musicDelay`     | no          | entero o `[min, max]` | `[12000, 24000]` | Ticks de silencio entre dos pistas                                                                                                                                                                                            |
| `loopSound`      | no          | nombre de sonido      | ninguno          | Un sonido que se repite en bucle mientras estás aquí; sube al llegar y se apaga al salir                                                                                                                                      |
| `ambientSound`   | no          | nombre de sonido      | ninguno          | Un sonido que se reproduce de vez en cuando, como los biomas modernos añaden los suyos. El servidor lo envía solo a ese jugador                                                                                               |
| `soundChance`    | no          | 0.0 a 1.0             | `0.0111`         | La probabilidad, en cada tick, de que se reproduzca `ambientSound`                                                                                                                                                            |
| `particle`       | no          | nombre de partícula   | ninguno          | Una partícula que flota en el aire a tu alrededor, uno de los nombres de partícula del juego, como `depthsuspend`, `townaura`, `reddust` o `mobSpellAmbient`                                                                  |
| `particleChance` | no          | 0.0 a 1.0             | `0.00625`        | Su densidad, contada como en los biomas modernos: en cada tick se prueban unos 667 puntos a menos de 16 bloques y otros 667 a menos de 32, y cada uno que no es un bloque completo muestra la partícula con esta probabilidad |
| `particleColor`  | no          | color hexadecimal     | ninguno          | El tinte de una partícula que lo admite: `reddust`, `mobSpell` y `mobSpellAmbient`                                                                                                                                            |

Un bloque `ambience` da a la dimensión música, sonidos y partículas flotantes propios, como los tiene un bioma moderno. El ajuste de vídeo «Partículas» las reduce igual que las de vanilla, y los sonidos de cueva del juego siguen sonando.

### Entornos

*dimensiones*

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
        "crops": 2.0, "saplings": 2.0, "mushrooms": 2.0, "grass": 2.0, "animals": 2.0, "breeding": 2.0,
        "byBlock": { "minecraft:wheat": 4.0, "minecraft:melon_stem": 0.0, "#treeSapling": 0.5 },
        "tooltip": "here",
        "waiver": { "blocks": ["minecraft:glass", "#blockGlass"], "within": 6, "scale": 1.0, "kinds": ["crops", "saplings"], "clear": false },
        "water": { "within": 4, "fluids": ["minecraft:water"], "scale": 0.0, "farmland": true },
        "sneak": { "chance": 0.25, "radius": 3, "height": 1, "blocks": ["minecraft:wheat", "#treeSapling"], "except": ["minecraft:carrots"], "mode": "bonemeal", "ticks": 1, "hunger": 1, "cooldown": 10, "most": 64, "particles": true, "sound": false, "gameModes": ["survival", "adventure"], "items": ["minecraft:wooden_hoe"], "equipment": { "head": "minecraft:leather_helmet" }, "enchantment": "minecraft:unbreaking", "damage": 1, "grass": false, "toggle": true }
      }
    },
    "bloodmoon": {
      "layered": true,
      "fade": 100,
      "sky": { "skyColor": "#5A1010", "fogColor": "#401010" },
      "mobs": [
        { "entities": ["minecraft:skeleton"], "effectPool": { "chance": 0.45, "effects": [{ "potion": "minecraft:speed", "weight": 3 }, { "potion": "minecraft:strength", "weight": 3 }, { "potion": "minecraft:regeneration", "weight": 2 }, { "potion": "minecraft:invisibility" }] } },
        { "entities": ["#monster", "minecraft:zombie"], "except": ["minecraft:husk"], "health": 2.0, "damage": 1.5, "speed": 1.2, "fireImmune": true, "vanish": true, "effects": [{ "potion": "minecraft:resistance", "amplifier": 1 }], "equipment": { "head": { "item": "minecraft:iron_helmet", "dropChance": 0.0 }, "mainhand": { "item": "minecraft:iron_sword" } } },
        { "entities": ["minecraft:wolf"], "targets": ["minecraft:player"] }
      ]
    },
    "bounty": {
      "loot": { "minecraft:entities/cow": "mypack:entities/rich_cow", "minecraft:chests/simple_dungeon": "mypack:chests/bounty" },
      "trades": [{ "profession": "minecraft:farmer", "career": "farmer", "level": 1, "buy": { "item": "minecraft:wheat", "min": 10 }, "sell": { "item": "minecraft:emerald" } }]
    },
    "longnight": {
      "rules": { "dayLength": 48000, "weather": "thunder", "difficulty": "hard", "sleep": false, "weatherSpeed": 2.0, "localDifficulty": 4.0, "wakeAt": 1000 }
    },
    "eclipse": {
      "rules": { "daylight": 0.0 },
      "spawning": { "minDistance": 16 }
    },
    "deepwinter": {
      "rules": { "snow": { "place": "any", "freeze": "any", "whenDry": true } }
    },
    "thaw": {
      "rules": { "snow": { "melt": "always", "meltChance": 0.25, "meltBlocks": ["minecraft:snow_layer", "minecraft:ice"] } }
    },
    "spring": {
      "rules": { "snow": { "chill": 0.7, "melt": "always", "meltArea": "loaded", "meltChance": 4 }, "thunderSpeed": 2.0 }
    },
    "siege": {
      "raids": { "every": 72000, "start": "mypack:raid", "waves": 2.0, "points": 2.0 }
    },
    "desertheat": {
      "biomes": ["minecraft:desert"],
      "sky": { "skyColor": "#E0A050", "fogColor": "#D8B070" }
    },
    "market": {
      "structures": ["Village", "plot:mypack:smithy"],
      "spawning": { "monsterCap": 0 }
    }
  }
}
```

`environments` da a la dimensión otros aspectos a los que cambiar mientras se juega. Cada uno es un conjunto de claves `sky` y `ambience` que se coloca sobre las de la dimensión: una clave que no aparece conserva el valor de la dimensión, un objeto como `sun` o `aurora` se combina con el de la dimensión, y una lista como `cloudLayers` o `bodies` sustituye a la suya. Dar `sun`, `moon`, `bodies` o `stars` activa el [renderizador del cielo](#el-renderizador-del-cielo), y `renderSky`, `renderClouds` y `renderWeather` apagan y vuelven a encender los de vanilla. Un entorno también puede dar [ventanas `windows` de tiempo](#el-bloque-time), que van antes que las de la dimensión donde se solapan. No puede cambiar `dayLength` allí: un `time.dayLength` en un entorno se ignora con un error en el log, y `rules.dayLength` más abajo es la clave para eso.

`/rdplserver environment <dimension> <name>` pasa la dimensión a un entorno, y `default` le devuelve su propio aspecto; `/rdplserver environment` lista cada dimensión que tiene entornos y el que usa cada una. Necesita nivel de permiso 2, así que una función puede ejecutarlo: el `runs` de una [regla de tarjeta](08-game-modes.md#tarjetas), un turno o una ronda de puntuación, una incursión o un bloque de comandos pueden cambiar así el cielo, a una hora del día, en un día concreto, tras un rato de juego o con cualquier otro disparador. La dimensión es el número de su `id`. El entorno en uso se guarda con el mundo, así que un reinicio lo conserva, y el servidor se lo envía a cada jugador al entrar y a todos cuando cambia. Las [ventanas horarias](#el-bloque-time) siguen aplicándose encima.

Un entorno con `layered` en `true` no sustituye al entorno de toda la dimensión en uso, como una estación: se activa a su lado, como uno con `biomes`, y cubre toda la dimensión o sus `biomes`. Las claves que omite salen del entorno de debajo, así que una luna de sangre que solo da un `skyColor` conserva el tinte de la estación, y una que solo da `crops` conserva los `saplings` de la estación. `fade` es el número de ticks en que la densidad de la niebla, su color y el color del sol entran poco a poco al activarse el entorno y salen al desactivarse; el valor por defecto `0` los cambia de golpe.

Un entorno con `biomes` solo cubre esos biomas. `/rdplserver environment <dimension> <name>` lo activa junto a lo que use la dimensión entera, y `/rdplserver environment <dimension> <name> off` lo vuelve a desactivar; `off` sobre el entorno de la dimensión entera le devuelve su propio aspecto. Puede haber varios activos a la vez, y donde sus biomas se solapan gana el último que se activó. Un jugador que está en uno de sus biomas lo ve, y en el resto la dimensión se ve como antes. Cada entorno en uso se lista, se guarda y se envía igual.

Un entorno también puede nombrar `structures`, junto a `biomes` o en lugar de él, con las mismas entradas que los `structures` de una [regla de tarjeta](08-game-modes.md#tarjetas): `Village`, `Temple` y las demás estructuras del juego, el nombre de una estructura propia del pack, o `plot:<id>` para una parcela de aldea del pack. Entonces cubre solo los lugares dentro de una de esas estructuras, y con `biomes` y `structures` a la vez, solo los lugares que cumplen ambos. La respuesta para un bloque se calcula una vez y se guarda hasta que cambian las aldeas del mundo o se reinicia el servidor. Solo las claves del servidor (`spawning`, `growth`, `mobs`, `loot`, `trades`, `rules` y `raids`) siguen a `structures`; `sky` y `ambience` de un entorno así no se muestran por lugar, ya que el cliente no conoce las estructuras.

Un entorno también puede llevar un bloque `spawning`, que cambia la aparición natural en la dimensión mientras el entorno está activado. Sus claves de tasas y límites tienen los nombres y significados de [Aparición](09-control-2.md#aparición) y sustituyen los valores del mundo y de los biomas. `weights` escala la frecuencia con que se elige a un mob concreto: `10` lo hace diez veces más probable y `0` impide que aparezca por sí solo. Con `biomes`, el bloque se aplica solo ahí, y donde varios entornos se solapan decide el último que se activó, igual que con el cielo. Un límite cuenta el tipo de mob en toda la dimensión, como hace vanilla, pero solo frena las apariciones nuevas donde se aplica el bloque. Una clave que el bloque omite conserva el valor habitual. Al desactivar el entorno todo esto termina al instante: los mobs que ya han aparecido se quedan. Las tasas se aplican allí donde se aplican las tasas de aparición del mundo, incluidos los mobs de generadores; los límites y los pesos solo afectan a la aparición natural, y los huevos y los comandos nunca se ven afectados.

Un entorno también puede llevar un bloque `growth`, que acelera o ralentiza el crecimiento en la dimensión mientras el entorno está activado. `crops` abarca los cultivos, los tallos, el cacao, las verrugas del Nether, la caña de azúcar, los cactus, las flores de chorus y cualquier planta de un mod que crezca mediante el evento de cultivos de Forge; `saplings` abarca los brotes que crecen hasta ser árboles; `animals` indica la rapidez con que las crías se hacen adultas; `breeding` indica cuánto tarda en poder volver a criar un animal que ya crió, y con `0` los animales alimentados dejan de tener crías. Cada una es un multiplicador de `0` a `100`: `1` es la velocidad habitual, `0.5` la mitad, `2` el doble y `0` la detiene. Por encima de 1, una planta recibe oportunidades de crecimiento extra cada vez que el juego la elige para crecer, así que la luz, el suelo y el agua siguen contando. La harina de huesos, la alimentación y los comandos nunca se ven afectados. Con `biomes`, el bloque se aplica solo ahí, y donde varios entornos se solapan decide el último que se activó, igual que con el cielo. Una clave que el bloque omite conserva la velocidad habitual. Al desactivar el entorno se restablece la velocidad habitual al instante; lo que ya creció se queda.

Dentro de `growth`, `byBlock` fija la velocidad de un bloque de cultivo o de brote, o de un grupo, en lugar del valor de `crops` o `saplings`: un id de bloque como `minecraft:wheat`, o `#nombre` para un nombre del diccionario de menas (ore dictionary) como `#treeSapling`, con un número de `0` a `100`. Un id de bloque tiene prioridad sobre un `#nombre`, y cuando coinciden dos `#nombre`, gana el que está escrito primero. Un `#nombre` se busca la primera vez que hace falta y abarca los bloques de los objetos de esa entrada del diccionario; el nombre de una semilla, como `#cropWheat`, llega al cultivo que planta. `tooltip` muestra la velocidad en una semilla, un brote o el objeto de un cultivo: `here` da la del entorno en el que está quien lo sostiene, `year` añade una línea por cada estación de la dimensión, y `off`, el valor por defecto, no muestra nada. `waiver` sube la velocidad de las plantas que tienen encima un bloque de la lista, como el cristal sobre un cultivo de invierno: mientras uno de los `blocks` esté a `within` bloques o menos justo encima de la planta, esta crece a `scale` en lugar de la velocidad del entorno, para los `kinds` que nombra. Con `clear` en `true`, ningún bloque entre la planta y el bloque de la lista puede ser totalmente opaco, así que un techo de losas de piedra en medio pone fin a la excepción. Los animales y la cría nunca usan `byBlock` ni `waiver`.

`water` hace que las plantas que cubre necesiten un fluido de la lista cerca. Sin `blocks`, cubre todos los bloques de cultivo y de tallo, incluidos los cultivos de packs, y todos los bloques de brote, incluidos los brotes de packs; el cactus, la caña de azúcar, la verruga del Nether, el coro, el cacao y las plantas de otros mods solo quedan cubiertos si `blocks` los nombra, y `except` los quita de nuevo. Una planta cuenta como regada cuando un bloque de uno de los `fluids` está a `within` bloques en horizontal y a `height` capas por encima o por debajo, buscado por el nombre de fluido de Forge; así, `mymod:molten` busca el fluido `molten`. El agua que fluye cuenta como su fuente, y con `flowing: false` solo cuentan los bloques fuente. `shape` es `box` o `diamond`. Mientras no se encuentre agua, la velocidad que da el entorno a la planta, `byBlock` o `waiver` incluidos, se multiplica por `scale`: el valor por defecto `0` la detiene, y `0.25` la deja crecer a una cuarta parte. Con `farmland`, la tierra de cultivo hidratada bajo la planta cuenta como agua, y con `rain`, la lluvia que cae sobre la planta también cuenta; con `waiver` en `true`, una planta a la que se aplica el `waiver` del entorno no necesita agua. Con `bonemeal` en `true`, el polvo de hueso sobre una planta cubierta sin agua se rechaza y no se gasta. Con `breaks` en `true`, una planta cubierta sin agua se desprende y suelta su botín en su siguiente intento de crecer, en lugar de solo dejar de crecer. Las plantas en zonas no cargadas nunca se detienen ni se rompen. RDPL nunca hace impermeables los cultivos de vanilla, así que una planta dentro del agua no cuenta como clave. Los brotes de Dynamic Trees crecen con su propio código, así que `water` nunca cambia su crecimiento y `breaks` nunca los rompe; uno que esté en `blocks` solo se ve afectado por `bonemeal`. Con `tooltip` en `true`, una semilla o un brote en la mano muestra si hay agua donde está quien lo sostiene.

Dentro de `growth`, `sneak` hace que agacharse un jugador haga crecer las plantas que tiene alrededor. Cada vez que un jugador empieza a agacharse en el suelo, cada planta a menos de `radius` bloques hacia los lados y `height` bloques hacia arriba o abajo tiene una probabilidad `chance` de crecer, como mucho `most` plantas, las más cercanas primero. Con `mode` `bonemeal` una planta crece como si le hubieran dado harina de hueso, sin importar la luz; con `tick` recibe `ticks` ticks aleatorios (uno por defecto), que siguen dependiendo de la luz y de las demás reglas de crecimiento, así que normalmente la hacen avanzar menos. Con `mode` `auto` una planta que acepta harina de hueso crece de esa forma, y cualquier otra planta que recibe ticks aleatorios (caña de azúcar, cactus, un tallo maduro) recibe `ticks` ticks aleatorios, hasta 16, que es también cuántos ticks aleatorios da el modo `tick`. Sin `blocks`, las plantas son cultivos, tallos, cacao, verruga del Nether y brotes (incluidos los de Dynamic Trees); `blocks` lo sustituye por una lista de ids de bloque o `#nombre` (un nombre del diccionario de minería como `#treeSapling`), y `except` enumera los bloques que nunca crecen, aunque `blocks` o el valor por defecto los incluyan. Una planta cuya velocidad de crecimiento en este entorno sea `0`, mediante `crops`, `saplings`, `byBlock` o un `waiver`, no crece con una agachada; otras velocidades no lo cambian. `hunger` hace que cada agachada que haga crecer algo cueste esa cantidad de puntos de comida, restados directamente del nivel de comida, y una agachada se ignora mientras el nivel de comida del jugador esté por debajo; los jugadores en creativo no pagan nada. `cooldown` es el número mínimo de ticks entre dos agachadas de un jugador que cuentan, así que mantener la tecla o pulsarla rápido no hace crecer nada de más. `particles` muestra el destello de harina de hueso en cada planta que creció, `sound` añade un sonido de hierba (1.12.2 no tiene sonido de harina de hueso), y `gameModes` limita qué modos de juego cuentan; los espectadores nunca cuentan. `items` hace que una agachada cuente solo mientras el jugador sostenga un objeto que coincida en cualquiera de las manos, `equipment` solo mientras cada ranura indicada tenga una coincidencia, y `enchantment` exige además que cada uno de esos objetos tenga ese encantamiento; `damage` quita esa durabilidad a cada uno de esos objetos por cada planta que creció, y los objetos de un jugador en creativo no pierden nada. `grass` permite a un jugador que sostiene un bloque de hierba en la mano secundaria convertir la tierra en el alcance en hierba, con probabilidad `chance`. `toggle` permite a cada jugador activar y desactivar el efecto para sí mismo con `/rdplserver sneak off` y `/rdplserver sneak on` (ninguna palabra lo cambia); la elección se recuerda, y el comando solo indica que está desactivado donde `toggle` no es `true`. `radius` puede llegar a 16, y una zona mayor cuesta más, así que `most` sigue limitando las plantas que crecen por agachada. Solo funciona en un servidor o en un servidor integrado, y un jugador falso (una máquina que actúa como jugador) nunca cuenta.

Un entorno también puede llevar un bloque `mobs`, que cambia a los mobs de la dimensión mientras el entorno está activo, por ejemplo para un evento como una luna de sangre. `entities` nombra los mobs que cambia, por id o por tipo con `#monster`, `#creature`, `#ambient`, `#water_creature` o `#skeleton`, y si se omite abarca a todos los monstruos. `except` nombra los mobs que el bloque deja en paz, con la misma forma, y solo afecta a un mob que cubra `entities`. `fireImmune` en `true` evita que los mobs ardan, por el sol, el fuego o la lava, mientras el entorno esté activo. `mobs` también puede ser una lista de esos bloques, cada uno con sus propios `entities`; un mob toma el primer bloque de la lista que lo cubra. `health`, `damage` y `speed` multiplican la salud máxima del mob, su daño de ataque cuerpo a cuerpo y su velocidad al caminar; la salud actual del mob se ajusta con el máximo. `equipment` da a cada mob un objeto en una ranura que tenga vacía, con la probabilidad de que lo suelte al morir. `effects` da a cada mob efectos de poción mientras el entorno esté activo, cada uno con un `potion` y un `amplifier` (0 es el nivel I), sin partículas; un mob que ya tenga esa poción conserva la suya, y los mobs no muertos no reciben regeneración ni veneno. Se retiran al desactivarse el entorno. `effectPool` funciona como `effects`, pero cada mob recibe como mucho un efecto, elegido al azar del grupo, y su `chance` decide si el mob recibe alguno. Con `vanish` en `true`, los mobs desaparecen sin botín al desactivarse el entorno, o al cargarse después de haber terminado, como lo haría una desaparición; un mob que nunca desaparece, como uno con etiqueta de nombre o que recogió un objeto, se queda y vuelve a la normalidad. `targets` enumera ids de entidades a las que los mobs cazan mientras el entorno esté activo, `minecraft:player` incluido, así que un lobo con `"targets": ["minecraft:player"]` se vuelve contra los jugadores con ojos rojos. Solo un mob que camina y tiene un ataque propio, como un lobo, una araña o un zombi, actúa sobre ello, y uno domesticado nunca lo hace. Al desactivarse el entorno el mob deja de cazar, y un lobo se calma. El entorno que recibe un mob se decide donde está cuando aparece o se carga, y de nuevo para cada mob cargado cada vez que se cambia un entorno; `biomes` y los solapamientos funcionan como en el cielo. Un mob conserva el cambio mientras ese entorno siga activo, también tras un reinicio. Al desactivar el entorno, su salud, daño y velocidad vuelven a la normalidad, y el equipo que dio el entorno desaparece si el mob aún lo lleva. Las flechas, las bolas de fuego y las explosiones conservan su daño, y los jugadores nunca cambian.

Un entorno también puede llevar un bloque `loot`, que cambia una tabla de botín por otra mientras el entorno está activo: lo que sueltan los mobs, la pesca, las recompensas de logros y los cofres y vagonetas con cofre que genera un mundo. Un cofre se rellena la primera vez que se abre, así que el entorno activo en ese momento decide lo que hay dentro. Una tabla asignada a `minecraft:empty` no suelta nada. Un bloque `trades` enumera comercios con la forma de [Comercio](04-crafting-loot-and-trade.md#comercio); un aldeano cuya profesión nombra ofrece esos comercios, hasta su nivel, en lugar de los suyos mientras el entorno está activo, y recupera los suyos cuando se desactiva. Cada aldeano conserva ambos: los comercios hechos, las ofertas agotadas y las reposiciones continúan donde estaban cuando el entorno vuelve, también tras un reinicio. Conviene dar comercios de nivel 1 para cada profesión que se enumera; si no, un aldeano nuevo de esa profesión no tiene nada que ofrecer. Los comerciantes ambulantes nunca cambian. Con `biomes` y los solapamientos, igual que con el cielo.

Un entorno también puede llevar un bloque `rules`, que cambia cómo funciona el mundo mientras está activo. `dayLength` alarga el día igual que [`time.dayLength`](#el-bloque-time), `weather` mantiene el clima en `clear`, `rain` o `thunder`, y `weatherSpeed` hace que el clima de la dimensión vaya y venga más rápido o más lento, y `0` lo mantiene como está; `thunderSpeed` hace lo mismo solo para la calma entre tormentas eléctricas, así que `2` trae tormentas casi el doble de veces y `0` no deja que empiece ninguna, mientras una tormenta ya en curso sigue su curso. Ponlo en el entorno de cada estación para dar a cada una su propio trueno: un entorno de estación que cubre toda la dimensión lo fija para esa estación, mientras que uno limitado por `biomes` no puede tenerlo; sin un `weather.cycle`, acelera el clima del Overworld, que comparten las demás dimensiones. `difficulty` reemplaza aquí la dificultad del mundo, por delante de `worldDifficulty`, y `localDifficulty` fija la dificultad local, de `0` a `6.75`, que decide con qué frecuencia los mobs aparecen con armadura o recogen objetos. Con `sleep` en `false` nadie puede dormir y quien esté dormido se despierta; `wakeAt` fija la hora del día en que termina una noche de sueño, y solo mueve el reloj en el Overworld, igual que el salto de vanilla. `daylight` escala lo brillante que el servidor considera el sol, de `0` a `1`: con `0` el servidor trata el día como noche, así que los no muertos dejan de arder, los monstruos aparecen en la superficie, se pueden usar camas y los sensores de luz bajan a su salida nocturna. Pon `sleep` en `false` en el mismo `rules` para mantener las camas cerradas. El cielo que ven los jugadores no cambia; oscurécelo con las claves `sky` del entorno. `sleep`, `localDifficulty` y `snow` siguen a `biomes` y los solapamientos, igual que con el cielo; las demás claves cubren toda la dimensión, así que un entorno con `biomes` que dé una de ellas se registra en el log y la clave se ignora. Un `weather` de `rain` o `thunder` en una dimensión cuyo `precipitation` es `false` también se registra y se ignora. Al desactivar el entorno todo se restaura de golpe; el clima se desvanece en unos segundos.

Dentro de `rules`, `snow` decide dónde se acumula la nieve y dónde se congela el agua mientras el entorno está activo. `place` y `freeze` toman cada uno uno de cuatro valores. `default` mantiene el `weather.snow` o el `weather.freeze` de la dimensión y la prueba de bioma frío de vanilla. `biome` mantiene la prueba de bioma frío, pero ignora un `false` en el bloque `weather` de la dimensión. `any` deja que cualquier bioma reciba nieve o hielo, por cálido que sea, y también ignora ese `false`. `never` lo impide. `chill` baja la temperatura de todos los biomas en esa cantidad para la nieve y el hielo, después de que la altura la haya bajado como en vanilla, así que un bioma de mod nieva en invierno sin estar listado. Vanilla nieva por debajo de 0.15: las llanuras son 0.8, un bosque 0.7, una taiga 0.25, así que un `chill` de 0.7 nieva en las llanuras mientras que 0.5 solo nieva en las zonas altas de allí. Entonces los copos caen en lugar de la lluvia. Un `chill` grande nieva también en desiertos y otros biomas secos. La nieve sigue asentándose solo mientras llueve, y el agua se congela incluso con tiempo despejado, como en vanilla; siguen haciendo falta cielo abierto, luz de bloque inferior a 10 y un suelo donde la nieve pueda asentarse. Con `whenDry`, la nieve también se asienta sin lluvia, alrededor de cada jugador, en la zona donde el juego actualiza bloques, a aproximadamente el ritmo con el que la lluvia la dejaría. `melt: always` derrite los bloques de `meltBlocks` en la parte superior de cada columna en esa misma zona, sin importar la luz ni el bioma. Una capa de nieve pierde una capa a la vez, y el hielo se convierte en agua, o desaparece donde `waterVaporizes` de la dimensión es `true`. Cualquier otro bloque de la lista, como `minecraft:snow`, se quita. Con `meltArea: loaded` el deshielo cubre cada chunk cargado de la dimensión, con o sin jugador cerca, en lugar de la zona alrededor de los jugadores; nunca derrite una columna junto a un chunk que no esté cargado. `meltChance` es qué tan rápido se derrite una columna: con `1`, más o menos tan a menudo como la lluvia le añadiría una capa, hasta `16` para dieciséis veces eso, y el valor por defecto es dieciséis veces más lento. Con `melt: always`, `whenDry` no hace nada. Nada se guarda: al desactivarse el entorno, el deshielo se detiene donde está, y lo que ya se derritió o se asentó se queda así.

Un entorno también puede llevar una lista `skyEvents`, que reemplaza los [eventos del cielo](#eventos-del-cielo) de la dimensión mientras el entorno está activo; una lista vacía los desactiva.

Un entorno también puede llevar un bloque `raids`, que cambia los [asaltos](08-game-modes.md#asaltos) de la dimensión mientras está activo. Con `every`, cada jugador lleva la cuenta de los ticks que pasa donde el entorno está activo. Cuando la cuenta llega a `every`, uno de los asaltos nombrados en `start` empieza en él, como si llevara su `omen`: en la aldea en la que está, o a su alrededor si el asalto tiene `anywhere`. Si el asalto no puede empezar allí, la cuenta se queda llena y el reloj lo intenta de nuevo cada segundo. Cualquier asalto que empieza devuelve la cuenta a 0 para todos los jugadores dentro de su `reach`, así que `every` es el tiempo mínimo entre asaltos. `waves` y `points` multiplican el número de oleadas y los puntos de cada asalto que empieza bajo el entorno, incluidos los del `omen` y los de `/rdplserver raid`. Ambos se redondean, y un asalto siempre tiene al menos una oleada; pasado el final de la lista propia del asalto, su última oleada vuelve a venir. Un asalto conserva las oleadas y los puntos con los que empezó, incluso si el entorno se apaga, y se guardan con él. Con `biomes`, el reloj se juzga donde está el jugador, y las oleadas y los puntos en el centro del asalto. Donde varios entornos se solapan, decide el que se activó último. La cuenta se pausa donde ningún entorno da `every`, y se guarda con el jugador, una cuenta por dimensión.

| Clave                                                  | Obligatorio  | Valor                                        | Por defecto                                 | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------------------------------------------ | ------------ | -------------------------------------------- | ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | no           | objeto                                       | ninguno                                     | Un entorno. Su nombre es una sola palabra, cualquiera menos `default`                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.biomes`                           | no           | lista de nombres de bioma                    | todos los biomas                            | Nombres de bioma como `minecraft:desert`, o `#TYPE` para un tipo de bioma de Forge como `#SNOWY`. El entorno cubre entonces solo esos biomas                                                                                                                                                                                                                                                                              |
| `environments.<name>.layered`                          | no           | true o false                                 | `false`                                     | `true`: al activarse, el entorno no ocupa el lugar de la estación u otro entorno de toda la dimensión en uso, sino que se superpone. Una clave que omite, sea de `sky` o `ambience`, de `growth` o `spawning`, o un bloque entero `mobs`, `loot`, `trades` o `raids`, conserva el valor del entorno inferior. Cubre toda la dimensión o sus `biomes`. Las `rules` de un entorno así siguen las normas de uno con `biomes` |
| `environments.<name>.fade`                             | no           | número entero de ticks, 0 a 1200             | `0`                                         | Ticks que tarda el cielo en entrar al activarse el entorno y en salir al desactivarse (uno superpuesto o con biomas se funde cuando el jugador ve que empieza o termina). Se funden la densidad y el color de la niebla y el color del sol; las demás claves del cielo cambian de golpe. `0` lo cambia todo de golpe                                                                                                      |
| `environments.<name>.sky`                              | no           | objeto                                       | ninguno                                     | Claves del [bloque `sky`](#el-bloque-sky), salvo las que el mundo fija una vez al cargarse: `hasSkyLight`, `surfaceWorld`, `respawn`, `respawnDimension`, `spawning`, `nether`, `beds`, `waterVaporizes`, `groundLevel`, `movementFactor`, `fixedTime` y `ambientLight`                                                                                                                                                   |
| `environments.<name>.ambience`                         | no           | objeto                                       | ninguno                                     | Claves del [bloque `ambience`](#el-bloque-ambience)                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.time.windows`                     | no           | lista de objetos                             | ninguno                                     | [Ventanas de tiempo](#el-bloque-time) añadidas antes que las de la dimensión. No se puede dar ninguna otra clave de `time` aquí                                                                                                                                                                                                                                                                                           |
| `environments.<name>.spawning`                         | no           | objeto                                       | ninguno                                     | Las claves de tasas y límites de [Aparición](09-control-2.md#aparición), más `weights` y `minDistance`                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.spawning.weights`                 | no           | objeto de id de entidad a multiplicador      | ninguno                                     | Escala el peso de ese mob en cada lista de apariciones en la que está; `0` impide que aparezca de forma natural                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.spawning.minDistance`             | no           | número, 0 a 128                              | el 24 de vanilla                            | La distancia mínima a la que puede aparecer un mob generado por el mundo junto a un jugador, en bloques                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth`                           | no           | objeto                                       | ninguno                                     | Velocidades de `crops`, `saplings`, `mushrooms`, `grass`, `animals` y `breeding`                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.crops`                     | no           | número, de 0 a 100                           | `1`                                         | Velocidad de crecimiento de los cultivos; `0` la detiene                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.saplings`                  | no           | número, de 0 a 100                           | `1`                                         | Velocidad de crecimiento de los brotes; `0` la detiene                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.mushrooms`                 | no           | número, 0 a 100                              | `1`                                         | Qué tan rápido se propagan los hongos pequeños; `0` lo detiene                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.grass`                     | no           | número, 0 a 100                              | `1`                                         | Qué tan rápido se extienden los bloques de hierba sobre la tierra; `0` lo detiene. La hierba en la oscuridad sigue convirtiéndose en tierra. La hierba alta no tiene crecimiento propio: solo se extiende con polvo de hueso, así que la cubre `grass`                                                                                                                                                                    |
| `environments.<name>.growth.animals`                   | no           | número, de 0 a 100                           | `1`                                         | Rapidez con que las crías se hacen adultas; `0` las mantiene crías                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.breeding`                  | no           | número, de 0 a 100                           | `1`                                         | Rapidez con que se agota la espera tras criar; `0` detiene la cría                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.byBlock`                   | no           | objeto de id de bloque o `#nombre` a número  | ninguno                                     | Velocidad de un bloque de cultivo o de brote, o de un grupo, en lugar de `crops` o `saplings`. Un id de bloque tiene prioridad sobre un `#nombre`; entre dos `#nombre` gana el escrito primero; un `#nombre` es un nombre del diccionario de menas                                                                                                                                                                        |
| `environments.<name>.growth.tooltip`                   | no           | `"off"`, `"here"`, `"year"`                  | `"off"`                                     | Muestra la velocidad en semillas, brotes y objetos de cultivo: `here` para el entorno en el que está quien lo sostiene, `year` también una línea por estación                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.waiver`                    | no           | objeto                                       | ninguno                                     | Sustituye la velocidad de crecimiento de una planta mientras un bloque de la lista esté encima                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.waiver.blocks`             | con `waiver` | lista de ids de bloque o `#nombre`           | ninguno                                     | Los bloques que cuentan                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.waiver.within`             | no           | número entero de 1 a 64                      | `8`                                         | Cuántos bloques por encima de la planta se buscan                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.waiver.scale`              | no           | número de 0 a 100                            | `1`                                         | La velocidad que se usa en su lugar mientras la excepción se aplica                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.waiver.kinds`              | no           | lista de `crops`, `saplings`                 | ambos                                       | Qué tipos abarca la excepción                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.waiver.clear`              | no           | `true` o `false`                             | `false`                                     | `true` exige que ningún bloque entre la planta y el bloque de la lista sea totalmente opaco; `false` cuenta el bloque sea lo que sea que haya en medio                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak`                     | no           | objeto                                       | ninguno                                     | Agacharse hace crecer las plantas cercanas; todas las claves siguientes son opcionales                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.chance`              | no           | número mayor que 0, hasta 1                  | `0.25`                                      | Probabilidad de que una planta crezca por agachada                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.radius`              | no           | número entero de 1 a 16                      | `3`                                         | Bloques a cada lado del jugador                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.height`              | no           | número entero de 0 a 2                       | `1`                                         | Bloques por encima y por debajo de los pies del jugador                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.blocks`              | no           | lista de ids de bloque o `#nombre`           | cultivos y brotes                           | Las plantas que crecen (`#nombre` es un nombre del diccionario de minería)                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.sneak.except`              | no           | lista de ids de bloque o `#nombre`           | ninguno                                     | Bloques que nunca crecen                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.mode`                | no           | `"bonemeal"`, `"tick"`, `"auto"`             | `"bonemeal"`                                | Crecimiento con harina de hueso, ticks aleatorios, o harina de hueso donde funciona y ticks aleatorios en el resto                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.ticks`               | no           | número entero de 1 a 16                      | `1`                                         | Ticks aleatorios por planta en modo `tick` y `auto`                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.hunger`              | no           | número de 0 a 20                             | `0`                                         | Puntos de comida que cuesta una agachada que hizo crecer algo; por debajo de esto la agachada se ignora                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.cooldown`            | no           | número entero de 4 a 600                     | `10`                                        | Ticks entre dos agachadas que cuentan                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak.most`                | no           | número entero de 1 a 256                     | `64`                                        | Máximo de plantas que crecen por agachada                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.particles`           | no           | `true` o `false`                             | `true`                                      | `true`: destello de harina de hueso en las plantas que crecen. `false`: sin destello                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.sound`               | no           | `true` o `false`                             | `false`                                     | `true`: sonido de hierba en las plantas que crecen (1.12.2 no tiene sonido de harina de hueso). `false`: sin sonido                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.gameModes`           | no           | lista de `survival`, `creative`, `adventure` | los tres                                    | Modos de juego cuyas agachadas cuentan                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.items`               | no           | lista de ids de objeto o `#nombre`           | ninguno                                     | La agachada cuenta solo si se sostiene uno en alguna mano (`#nombre` es un nombre del diccionario de minería)                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.sneak.equipment`           | no           | objeto de ranura a id de objeto o `#nombre`  | ninguno                                     | Cada ranura indicada (`head`, `chest`, `legs`, `feet`, `mainhand`, `offhand`) debe tener una coincidencia                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.enchantment`         | no           | id de encantamiento                          | ninguno                                     | Cada objeto coincidente debe tenerlo                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.damage`              | no           | número entero de 0 a 64                      | `0`                                         | Durabilidad quitada a cada objeto coincidente por planta que crece                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.grass`               | no           | `true` o `false`                             | `false`                                     | `true`: con un bloque de hierba en la mano secundaria, la tierra en el alcance se convierte en hierba. `false`: la tierra no se convierte                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.toggle`              | no           | `true` o `false`                             | `false`                                     | `true`: los jugadores pueden activar y desactivar el efecto para sí mismos con `/rdplserver sneak`. `false`: los jugadores no pueden cambiarlo                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.water`                     | no           | objeto                                       | ninguno                                     | Hace que los cultivos y brotes necesiten un fluido de la lista cerca; sin él no cambia nada                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.within`              | no           | número entero, 1 a 16                        | `4`                                         | Cuántos bloques en horizontal se busca el fluido                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.fluids`              | no           | lista de id de fluidos                       | `["minecraft:water"]`                       | Los fluidos que cuentan, por nombre de fluido de Forge; el agua que fluye cuenta como su fuente. Si no hay ningún fluido válido, se usa agua                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.kinds`               | no           | lista de `crops`, `saplings`                 | ambos                                       | Qué tipos necesitan agua                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.blocks`              | no           | lista de id de bloques o `#nombre`           | cultivos, tallos y brotes                   | Si se indica, solo estos bloques necesitan agua, en lugar de los cultivos, tallos y brotes habituales                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.except`              | no           | lista de id de bloques o `#nombre`           | ninguno                                     | Bloques que nunca necesitan agua                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.scale`               | no           | número, 0 a 1                                | `0`                                         | Multiplica la velocidad mientras no hay agua; `0` detiene el crecimiento                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.flowing`             | no           | `true` o `false`                             | `true`                                      | `true`: también cuentan los bloques que fluyen del fluido. `false` cuenta solo los bloques fuente del fluido                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.height`              | no           | número entero, 0 a 4                         | `1`                                         | Cuántas capas por encima y por debajo de la planta se buscan                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.shape`               | no           | `"box"`, `"diamond"`                         | `"box"`                                     | `box` busca en un cuadrado alrededor de la planta; `diamond` en un rombo                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.farmland`            | no           | `true` o `false`                             | `false`                                     | `true` cuenta la tierra de cultivo hidratada bajo la planta como agua, cuando el agua es uno de los `fluids`. `false`: la tierra hidratada no cuenta                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.water.rain`                | no           | `true` o `false`                             | `false`                                     | `true`: cuenta la lluvia que cae sobre la planta como agua. `false`: la lluvia no cuenta                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.bonemeal`            | no           | `true` o `false`                             | `false`                                     | `true`: rechaza el polvo de hueso sobre una planta cubierta sin agua, y el polvo de hueso no se gasta. `false`: el polvo de hueso funciona sobre ella sin agua, y se gasta como de costumbre                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.waiver`              | no           | `true` o `false`                             | `false`                                     | `true`: levanta la necesidad de agua donde se aplica el `waiver` del entorno a la planta. `false`: la necesidad de agua se mantiene                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.water.breaks`              | no           | `true` o `false`                             | `false`                                     | `true` hace que una planta cubierta sin agua se desprenda y suelte su botín en su siguiente intento de crecer. `false`: una planta cubierta sin agua se deja como está                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs`                             | no           | objeto o lista de objetos                    | ninguno                                     | Cambia a los mobs mientras el entorno está activo                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.entities`                    | no           | lista de ids de entidad o tipos              | `["#monster"]`                              | Ids como `minecraft:zombie`, o `#monster`, `#creature`, `#ambient`, `#water_creature` o `#skeleton`                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.mobs.except`                      | no           | lista de ids de entidad o tipos              | ninguno                                     | Mobs que el bloque no cambia, aunque `entities` los incluya                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.fireImmune`                  | no           | true o false                                 | `false`                                     | `true`: los mobs no se prenden fuego mientras el entorno está activo                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.health`                      | no           | número mayor que 0                           | `1`                                         | Multiplica la salud máxima                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.damage`                      | no           | número de 0 en adelante                      | `1`                                         | Multiplica el daño de ataque cuerpo a cuerpo                                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.mobs.speed`                       | no           | número de 0 en adelante                      | `1`                                         | Multiplica la velocidad al caminar; `0` deja al mob inmóvil                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.equipment`                   | no           | objeto de ranura a objeto                    | ninguno                                     | Ranuras `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`; solo se llena una ranura vacía                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.mobs.equipment.<slot>.item`       | sí           | id de objeto                                 | ninguno                                     | El objeto que se da                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | no           | número de 0 a 1                              | `0.085`                                     | Probabilidad de que el objeto caiga al morir el mob                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.mobs.effects`                     | no           | lista de objetos                             | ninguno                                     | Efectos de poción que llevan los mobs mientras el entorno está activo                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.mobs.effects[].potion`            | sí           | id de poción                                 | ninguno                                     | El efecto, como `minecraft:resistance`                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.mobs.effects[].amplifier`         | no           | número entero de 0 a 255                     | `0`                                         | El nivel del efecto menos uno                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.mobs.effectPool`                  | no           | objeto                                       | ninguno                                     | Da a cada mob como mucho un efecto elegido al azar de `effects`, una vez, cuando el entorno lo alcanza por primera vez; como `effects`, dura lo que el entorno, y un mob que ya tiene esa poción conserva la suya                                                                                                                                                                                                         |
| `environments.<name>.mobs.effectPool.chance`           | no           | número 0 a 1                                 | `1`                                         | La probabilidad de que un mob reciba algún efecto del conjunto. `0.45` deja sin ninguno al 55 por ciento de los mobs                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.effectPool.effects`          | sí           | lista de objetos                             | ninguno                                     | El conjunto. Cada entrada admite `potion` (obligatorio), `amplifier` (0 a 255, por defecto `0`) y `weight` (número entero desde 1, por defecto `1`); una entrada se elige en proporción a su peso                                                                                                                                                                                                                         |
| `environments.<name>.mobs.vanish`                      | no           | true o false                                 | `false`                                     | `true`: los mobs desaparecen al terminar el entorno, salvo los que nunca desaparecen solos                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.targets`                     | no           | lista de ids de entidad                      | ninguno                                     | Mobs, o `minecraft:player`, a los que los mobs persiguen mientras el entorno está activo                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.loot`                             | no           | objeto de id de tabla a id de tabla          | ninguno                                     | Cambia cada tabla nombrada por la indicada mientras el entorno está activo                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.trades`                           | no           | lista de comercios                           | ninguno                                     | Entradas como en [Comercio](04-crafting-loot-and-trade.md#comercio); los aldeanos de una profesión enumerada ofrecen solo estos, hasta su nivel                                                                                                                                                                                                                                                                           |
| `environments.<name>.trades[].profession`              | sí           | id de profesión                              | ninguno                                     | Con `career`, `level`, `buy`, `buySecondary`, `sell` y `maxUses` como en [Comercio](04-crafting-loot-and-trade.md#comercio)                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules`                            | no           | objeto                                       | ninguno                                     | Reglas del mundo mientras el entorno está activo                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.dayLength`                  | no           | entero mayor que 0                           | propia                                      | Duración de un día, solo para toda la dimensión                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.weather`                    | no           | `clear`, `rain`, `thunder`                   | ninguno                                     | Mantiene el clima, solo para toda la dimensión                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.weatherSpeed`               | no           | número, de 0 a 100                           | `1`                                         | Qué tan rápido cambia el clima, solo para toda la dimensión                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.thunderSpeed`               | no           | número, 0 a 100                              | `1`                                         | Qué tan rápido se agota la calma entre tormentas; `0` no inicia ninguna; solo para toda la dimensión, así que por estación en un entorno de estación sin `biomes`                                                                                                                                                                                                                                                         |
| `environments.<name>.rules.difficulty`                 | no           | `peaceful`…`hard`                            | ninguno                                     | Dificultad, solo para toda la dimensión                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.localDifficulty`            | no           | número, de 0 a 6.75                          | de vanilla                                  | Dificultad local                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.sleep`                      | no           | booleano                                     | `true`                                      | `true`: los jugadores pueden dormir. `false`: nadie puede dormir                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.wakeAt`                     | no           | entero, de 0 a 23999                         | `0`                                         | Hora del día en que termina el sueño, solo para toda la dimensión                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.rules.gameRules`                  | no           | objeto de regla de juego a valor             | ninguno                                     | Reglas de juego mientras el entorno está activo, solo para toda la dimensión; un cambio guardado de `/gamerule` por un op prevalece                                                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.daylight`                   | no           | número, 0 a 1                                | `1`                                         | Escala el brillo del sol tal como lo calcula el servidor; `0` hace que el día cuente como noche para mobs, camas y sensores, solo para toda la dimensión                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.rain`                       | no           | `default`, `never`, `always`                 | `default`                                   | Dónde llueve mientras el entorno está activo; sigue a `biomes`. `never`: aquí no cae lluvia. `always`: cuando llueve en el mundo también llueve aquí, en cualquier bioma y nunca en forma de nieve. El tiempo en sí no cambia                                                                                                                                                                                             |
| `environments.<name>.rules.snow`                       | no           | objeto                                       | ninguno                                     | Nieve y hielo mientras el entorno está activo; sigue a `biomes`                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.snow.place`                 | no           | `default`, `biome`, `any`, `never`           | `default`                                   | Dónde se acumula la nieve: como dice la dimensión, solo con la prueba de bioma frío, en todos los biomas o en ninguno                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.snow.freeze`                | no           | `default`, `biome`, `any`, `never`           | `default`                                   | Lo mismo para el agua que se congela                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.snow.whenDry`               | no           | booleano                                     | `false`                                     | `true`: la nieve también se acumula sin lluvia, alrededor de los jugadores. `false`: la nieve se acumula solo con lluvia                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.snow.melt`                  | no           | `never`, `always`, `warm`                    | `never`                                     | `always` derrite los `meltBlocks` alrededor de los jugadores, sin importar la luz ni el bioma. `warm` los derrite solo donde la temperatura, contando la altura y `chill`, es de al menos 0.15, así que las cumbres altas conservan su nieve                                                                                                                                                                              |
| `environments.<name>.rules.snow.meltChance`            | no           | número mayor que 0, hasta 16                 | `0.0625`                                    | Qué tan rápido se deshiela una columna; `1` es la velocidad a la que la lluvia deposita nieve                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.rules.snow.meltArea`              | no           | `players`, `loaded`                          | `players`                                   | `players` deshiela alrededor de los jugadores; `loaded` deshiela en cada chunk cargado                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.snow.chill`                 | no           | número, 0 a 2.5                              | `0`                                         | Baja la temperatura de cada bioma para la nieve y el hielo, contando la altura como en vanilla                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.snow.meltBlocks`            | no           | lista de ID de bloque                        | `["minecraft:snow_layer", "minecraft:ice"]` | Lo que se derrite: una capa de nieve pierde una capa, el hielo se convierte en agua (en nada con `waterVaporizes`), cualquier otro bloque se quita                                                                                                                                                                                                                                                                        |
| `environments.<name>.raids`                            | no           | objeto                                       | ninguno                                     | Cambia los asaltos: `every`, `start`, `waves` y `points`                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.raids.every`                      | no           | entero mayor que 0                           | ninguno                                     | Ticks que un jugador pasa aquí antes de que un asalto empiece en él. Necesita `start`                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.raids.start`                      | con `every`  | id de asalto o lista de ids                  | ninguno                                     | El asalto que inicia el reloj, o los asaltos entre los que elige al azar                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.raids.waves`                      | no           | número mayor que 0, hasta 100                | `1`                                         | Multiplica cuántas oleadas envía un asalto                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.raids.points`                     | no           | número, de 0 a 100                           | `1`                                         | Multiplica los puntos que paga un asalto ganado                                                                                                                                                                                                                                                                                                                                                                           |

Cualquier otra clave de un entorno, o una de las claves `sky` de arriba, se ignora con un error en el registro. Un mundo guardado con un entorno que el pack ya no nombra vuelve al aspecto propio de la dimensión.

### Estaciones

*dimensiones*

Una estación es un entorno, y `seasons` activa y desactiva los entornos de la dimensión en un ciclo anual.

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
    "autumnlocal": { "biomes": ["plains"], "sky": { "grassTint": "#E0A040", "foliageTint": "#FF0000" } },
    "winter": { "growth": { "crops": 0.0 }, "sky": { "snowColor": "#D8E8FF" } }
  }
}
```

Los biomas pueden seguir un ciclo propio con `tracks`, y `exclude` mantiene a las estaciones fuera de algunos biomas:

```json
{
  "seasons": {
    "days": 2,
    "order": ["spring", "summer", "autumn", "winter"],
    "tracks": [
      { "biomes": ["#SANDY", "#JUNGLE", "#MESA", "#SAVANNA"], "days": 4, "order": ["dry", "wet"] }
    ],
    "exclude": ["#OCEAN", "#RIVER", "#MUSHROOM"]
  },
  "environments": {
    "dry": { "growth": { "crops": 0.0, "byBlock": { "minecraft:wheat": 1.0, "minecraft:melon_stem": 1.0 } } },
    "wet": { "growth": { "crops": 1.5 } }
  }
}
```

Cada entrada de `order` nombra un entorno, o una lista de nombres que se cambian juntos, y las entradas se turnan, cada una durante `days` días, antes de que el ciclo empiece de nuevo. Una lista solo puede contener un entorno que cubra toda la dimensión; los demás necesitan `biomes`, como `autumnlocal` arriba. El bloque `environments` debe estar en el mismo archivo de dimensión.

`start` es un número entero de días, `0` por defecto, en el que se adelanta el ciclo: con `"start": 2` y `"days": 2`, el día 0 del mundo ya cae en la segunda entrada de `order`, y el avance del año se desplaza con él. Un número negativo lo retrasa.

```json
{
  "seasons": { "days": 2, "start": 2, "order": ["spring", "summer"] }
}
```

`clock` elige en qué cuentan los días las estaciones. `worldTime`, el valor por defecto, es el reloj del overworld, así que un comando o una cama que mueva la hora mueve la estación. `totalTime` cuenta los ticks que ha ejecutado el mundo, que ni `/time set` ni dormir cambian. `ownDay` cuenta los días con un contador propio que RDPL guarda con el mundo, uno por dimensión: avanza en uno cada vez que el día del overworld cambia, y un salto de `/time set` o `/time add` de varios días no lo mueve, mientras que una noche dormida sí cuenta como un día. Un mundo que aún no tiene contador lo inicia en el día actual.

```json
{
  "seasons": { "days": 2, "clock": "ownDay", "order": ["spring", "summer", "autumn", "winter"] }
}
```

Un día son 24000 ticks del reloj del mundo principal, el mismo día que cuenta el disparador de tarjetas `day`, sea cual sea la dimensión con estaciones. El día 0 empieza la primera estación. El servidor comprueba una vez por segundo, esté la dimensión cargada o no: cuando la estación cambia, desactiva los entornos de la anterior y activa los de la siguiente, y registra `Dimension X enters the season 'name' on day N`, con el primer nombre de la entrada. Solo toca los nombres que aparecen en `order`.

Un comando o una cama que mueva el reloj mueve también la estación, y un mundo se carga en la estación a la que pertenece su día. Con `ownDay`, la estación es la que indique el contador guardado, y un mundo se carga en ella. Un entorno activado a mano se mantiene hasta el siguiente cambio de estación. Un entorno de bioma se superpone a los ajustes propios de la dimensión, no a la estación, así que repite cualquier tinte que quiera conservar. `rules.weatherSpeed` solo actúa en el mundo principal o en una dimensión con `weather.cycle`.

| Clave                     | Obligatorio   | Valor                                               | Por defecto    | Qué hace                                                                                                                                     |
| ------------------------- | ------------- | --------------------------------------------------- | -------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasons`                 | no            | objeto                                              | ninguno        | Activa y desactiva los entornos de la dimensión en un ciclo anual                                                                            |
| `seasons.days`            | con `seasons` | entero mayor que 0                                  | ninguno        | Días que dura cada estación                                                                                                                  |
| `seasons.start`           | no            | número entero                                       | 0              | Días en que se adelanta el ciclo; un valor negativo lo retrasa                                                                               |
| `seasons.clock`           | no            | `worldTime`, `totalTime`, `ownDay`                  | `worldTime`    | Con qué cuentan los días las estaciones: el tiempo del overworld, los ticks que ha ejecutado el mundo, o un contador de días propio guardado |
| `seasons.order`           | con `seasons` | lista de nombres de entornos o de listas de nombres | ninguno        | Las estaciones por turnos. Una entrada que es lista cambia sus entornos juntos                                                               |
| `seasons.tracks`          | no            | lista de objetos                                    | ninguno        | Biomas con un ciclo propio, en lugar de `order`                                                                                              |
| `seasons.tracks[].biomes` | con un track  | lista de nombres de bioma                           | ninguno        | Nombres de bioma como `minecraft:desert`, o `#TYPE` para un tipo de bioma de Forge. El track cubre solo estos biomas                         |
| `seasons.tracks[].days`   | no            | número entero mayor que 0                           | `seasons.days` | Días que dura cada estación del track                                                                                                        |
| `seasons.tracks[].order`  | con un track  | lista de nombres de entorno, o de listas de nombres | ninguno        | Las estaciones del track por turnos. Cada nombre es un entorno sin `biomes` que ningún otro `order` ni track nombra                          |
| `seasons.exclude`         | no            | lista de nombres de bioma                           | ninguno        | Biomas donde las estaciones no cambian la velocidad de crecimiento ni el tinte de la hierba, el follaje y el abedul                          |
| `seasons.excludeRules`    | no            | booleano                                            | `false`        | `true`: los bloques `rules`, `spawning` y `raids` de una estación también se dejan fuera de los biomas excluidos. `false`: se aplican        |

Un track da a los biomas que nombra un ciclo propio, en lugar del `order` principal: las entradas del track se turnan, cada una durante los `days` del track, sin importar lo que haga el ciclo principal, y un entorno de track cubre solo los biomas del track. Sus nombres deben ser entornos del mismo archivo de dimensión sin `biomes` propios, y ningún nombre puede estar en el `order` principal ni en otro track. Un entorno de track deja los demás bloques de entorno de la dimensión intactos solo donde no tiene uno propio: en sus biomas reemplaza en bloque el `growth`, las `rules`, el `sky` y lo demás de la estación, así que un entorno de track sin `rules` no trae nieve estacional allí, y uno con `growth` limita los cultivos a las plantas que enumera, como hace `byBlock` arriba. Cuando dos entornos cubren el mismo bioma, gana el que se activó último, como con el cielo. Los tracks siguen el mismo reloj que `order`; el reloj de estaciones, el sensor, el tooltip de `year` y la opción de tarjeta `season` leen solo `order`.

`exclude` lista biomas, por nombre o `#TYPE` como lo hace `biomes`, donde los entornos de estación no se aplican al crecimiento de plantas ni al tinte de la hierba, el follaje y el abedul: ni velocidad de crecimiento por estación, sea la propia, la de un track o la de un entorno de bioma, ni el color de bioma normal. El tinte propio de la dimensión y un entorno que actives a mano siguen aplicándose, y el cielo sigue a la estación como antes. Lo mismo ocurre con los bloques `rules`, `spawning` y `raids` de la estación, salvo que `excludeRules` sea `true`: entonces los biomas excluidos tampoco toman ninguno de esos de una estación. `exclude` gana sobre un track que nombra el mismo bioma.

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#OCEAN"], "excludeRules": true }
}
```

### Reloj de estaciones

*ítems*

Un ítem con `seasonClock` es un reloj de estaciones. Su modelo lee la estación con dos predicados, y un clic derecho le dice a quien lo sostiene la estación y el día en que va.

`<namespace>/items/*.json`

```json
{
  "seasonClock": { "dimension": "rdpl:overworldlike", "message": true },
  "variants": {
    "clock": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

Y su modelo, `assets/mypack/models/item/season_clock.json`, con un fotograma para cada una de cuatro estaciones:

```json
{
  "parent": "item/generated",
  "textures": { "layer0": "mypack:items/clock_spring" },
  "overrides": [
    { "predicate": { "rdpl:year": 0.25 }, "model": "mypack:item/clock_summer" },
    { "predicate": { "rdpl:year": 0.5 }, "model": "mypack:item/clock_autumn" },
    { "predicate": { "rdpl:year": 0.75 }, "model": "mypack:item/clock_winter" }
  ]
}
```

| Clave                   | Obligatorio | Valor                              | Por defecto             | Qué hace                                                                                                                     |
| ----------------------- | ----------- | ---------------------------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `seasonClock`           | no          | `true` u objeto                    | ninguno                 | Convierte el ítem en un reloj de estaciones. `true` lee la dimensión en la que está quien lo sostiene                        |
| `seasonClock.dimension` | no          | nombre de registro de la dimensión | la de quien lo sostiene | De qué dimensión muestra las estaciones                                                                                      |
| `seasonClock.message`   | no          | booleano                           | `true`                  | `true`: un clic derecho le dice a quien lo sostiene la estación y el día en que va. `false`: un clic derecho no le dice nada |

| Predicado     | Valor            | Qué hace                                                                                                                                                              |
| ------------- | ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:year`   | decimal de 0 a 1 | Cuánto del año ha pasado: el número de la estación más la parte de sus días transcurrida, entre el número de estaciones. 0 donde la dimensión no tiene estaciones     |
| `rdpl:season` | entero desde 0   | El número de la estación, 0 para la primera entrada de `order`. Sirve para elegir fotogramas por estación y no por fracción. 0 donde la dimensión no tiene estaciones |

Una sustitución se aplica cuando el predicado alcanza su valor, y gana la última que se aplica, así que van de menor a mayor, como en la brújula localizadora con `angle`. Donde la dimensión no tiene estaciones, el mensaje lo dice.

### Sensor de estaciones

*bloques*

Un bloque de tipo `seasonSensor` da señal de redstone según la estación de una dimensión, y un comparador lee el mismo número. Mira el reloj cada 100 ticks.

`<namespace>/blocks/*.json`

```json
{
  "type": "seasonSensor",
  "material": "rock",
  "creativeTab": "redstone",
  "seasonSensor": {
    "dimension": "rdpl:overworldlike",
    "output": { "spring": 3, "summer": 6, "autumn": 9, "winter": 12 }
  },
  "variants": { "season_sensor": { "meta": 0, "hardness": 1.0, "resistance": 5 } }
}
```

Un sensor que da 15 en invierno y 0 en todas las demás estaciones, uno de los cuatro que un pack puede construir para las cuatro estaciones:

```json
{ "seasonSensor": { "output": { "winter": 15 }, "others": 0 } }
```

Y su blockstate, `assets/mypack/blockstates/season_sensor.json`, con una entrada para cada potencia de 0 a 15:

```json
{
  "variants": {
    "power=0": { "model": "mypack:season_sensor_0" },
    "power=1": { "model": "mypack:season_sensor_1" },
    "power=15": { "model": "mypack:season_sensor_15" }
  }
}
```

| Clave                    | Obligatorio  | Valor                                           | Por defecto                           | Qué hace                                                                                                                                                                         |
| ------------------------ | ------------ | ----------------------------------------------- | ------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasonSensor`           | con ese tipo | objeto                                          | ninguno                               | Un bloque que da señal de redstone según la estación                                                                                                                             |
| `seasonSensor.dimension` | no           | nombre de registro de la dimensión              | la del propio bloque                  | De qué dimensión lee las estaciones                                                                                                                                              |
| `seasonSensor.output`    | no           | objeto, nombre de estación a potencia de 1 a 15 | reparto uniforme entre las estaciones | La potencia de cada estación. A una estación omitida le toca `others`, o sin él `(índice + 1) * 15 / cantidad`, redondeado hacia abajo; así, cuatro estaciones dan 3, 7, 11 y 15 |
| `seasonSensor.others`    | no           | número, 0 a 15                                  | reparto uniforme entre las estaciones | La potencia de cada estación que `output` omite. `0` hace un sensor que solo está encendido en las estaciones que enumera                                                        |

La potencia es el estado de bloque `power`, así que el blockstate necesita una variante para cada uno de sus 16 valores. Los nombres de variante son exactamente `power=0` a `power=15`: el bloque no tiene otra propiedad, así que no hay parte `blocks=` ni `variant=`. Una dimensión sin estaciones lo deja en 0. Una estación de `output` se nombra por el primer entorno de su entrada en `order`.

## Cuerpos de Galacticraft

*el mundo*

`<namespace>/celestial/*.json` y el bloque `galacticraft` de `<namespace>/dimensions/*.json`

Con Galacticraft instalado, un pack puede poner sus propios sistemas estelares, planetas, lunas, cinturones de asteroides y estaciones espaciales en el mapa estelar de Galacticraft, y hacer que una dimensión del pack sea un lugar al que vuela un cohete. Sin Galacticraft se omite todo: los archivos de `celestial/` se ignoran y una dimensión con un bloque `galacticraft` no se registra, y el registro lo indica.

El nombre de un cuerpo en el mapa sale del archivo de lang del pack, bajo la clave que usa Galacticraft: `solarsystem.<name>`, `star.<name>`, `planet.<name>`, `moon.<name>` o, para una estación, `satellite.<name>`. Un subsistema usa `planet.<name>`, y un cinturón de asteroides usa `planet.<name>` alrededor de una estrella y `moon.<name>` alrededor de un planeta, subsistema o luna. Una galaxia usa `galaxy.<name>`, que se muestra en la lista de galaxias y sobre sus sistemas.

### Sistemas estelares y cuerpos solo de mapa

*cuerpos de galacticraft*

`<namespace>/celestial/*.json`

Un archivo aquí es un sistema estelar, un subsistema, o un planeta o una luna que figura en el mapa sin ningún lugar donde aterrizar.

```json
{
  "kind": "system",
  "name": "ember",
  "galaxy": "milky_way",
  "galaxyImage": "mypack:textures/gui/ember_galaxy.png",
  "requires": ["mypack"],
  "mapPosition": [0.9, -0.5],
  "star": {
    "name": "ember",
    "icon": "galacticraftcore:textures/gui/celestialbodies/sun.png",
    "relativeSize": 1.2
  }
}
```

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "ember",
  "icon": "galacticraftcore:textures/gui/celestialbodies/mercury.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "orbitTime": 2.5,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5,
  "tier": 3
}
```

```json
{
  "kind": "subsystem",
  "name": "kindle",
  "parent": "ember",
  "relativeSize": 0.6,
  "distance": 2.2,
  "orbitTime": 6,
  "galaxyspace": { "starType": "dwarf", "starColor": "red" }
}
```

```json
{
  "kind": "moon",
  "name": "clinker",
  "parent": "kindle"
}
```

| Clave         | Obligatorio   | Valor                                             | Por defecto                | Qué hace                                                                                                                                                                                           |
| ------------- | ------------- | ------------------------------------------------- | -------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | sí            | `system`, `planet`, `subsystem`, `moon`           |                            | Qué crea el archivo                                                                                                                                                                                |
| `galaxy`      | no            | cadena, `a-z`, `0-9` y `_`                        | `milky_way`                | La galaxia de un sistema. Un nombre que ningún sistema ha usado aún crea una galaxia nueva, con su propio mapa                                                                                     |
| `galaxyImage` | no            | ruta de textura                                   | la imagen de la Vía Láctea | El icono de la galaxia en la lista de galaxias. Lo fija el primer sistema de la galaxia; solo se lee con GalaxySpace                                                                               |
| `mapPosition` | en un sistema | `[x, y]` o `[x, y, z]`                            |                            | Dónde se sitúa el sistema en el mapa de la galaxia. Galacticraft multiplica el valor por 500, y la órbita exterior de Sol alcanza unos 0,33, así que un sistema cercano usa valores menores que 1. |
| `star`        | no            | objeto de [claves de mapa](#claves-de-mapa)       |                            | La estrella del sistema, dibujada en su centro                                                                                                                                                     |
| `requires`    | no            | lista de ids de mod o espacios de nombres de pack | ninguno                    | El archivo se omite a menos que estén presentes todos                                                                                                                                              |

Un planeta, un subsistema o una luna aquí admite las [claves de mapa](#claves-de-mapa) con un `tier` por defecto de `0`. Se colocan en el mapa después de todos los sistemas, primero los subsistemas, luego los planetas y luego las lunas, así que cada uno puede orbitar un cuerpo del mismo pack.

Con GalaxySpace, el mapa de galaxias de AsmodeusCore lista cada galaxia que contiene un sistema y cambia entre ellas, dibujando una galaxia cada vez, así que una `mapPosition` vale dentro de su propia galaxia. Un cuerpo en una galaxia distinta de aquella de la que sale su cohete necesita el nivel de cohete más alto. El mapa propio de Galacticraft no cambia de galaxia: dibuja todos los sistemas juntos, sea cual sea su galaxia, y la galaxia solo se ve como el nombre sobre el sistema.

Una luna, o un cinturón de asteroides, puede nombrar otra luna como `parent`. Orbita esa luna en el mapa galáctico, con su órbita centrada en la luna, y aparece cuando esa luna está seleccionada, igual que las lunas de un planeta aparecen cuando el planeta está seleccionado. La luna que nombra puede venir de cualquier archivo de `celestial/` o dimensión, en cualquier orden.

Un subsistema es una segunda estrella que orbita la estrella del sistema. Galacticraft lo trata como un planeta, así que orbita como uno, pero el mapa lo dibuja con el icono del Sol, su `tier` es siempre `-1` y no tiene dimensión, así que ningún cohete vuela allí. Solo una luna o un cinturón de asteroides puede nombrarlo como `parent`; un planeta o una estación espacial que lo haga queda fuera del mapa, y el registro dice por qué. Con GalaxySpace, el mapa de AsmodeusCore lo trata como una estrella y dibuja a su alrededor el resplandor de su `starColor` de `galaxyspace`.

### Claves de mapa

*cuerpos de galacticraft*

Todo cuerpo, ya sea un archivo de `celestial/`, la `star` de un sistema o el bloque `galacticraft` de una dimensión, se sitúa en el mapa con estas claves.

`<namespace>/celestial/*.json`

```json
{
  "kind": "planet",
  "name": "ash",
  "parent": "ember",
  "icon": "galacticraftcore:textures/gui/celestialbodies/mercury.png",
  "relativeSize": 0.5,
  "distance": 1.4,
  "scaledDistance": 1.4,
  "orbitTime": 2.5,
  "phaseShift": 1.2,
  "ring": "mypack:textures/gui/ash_ring.png",
  "ringSize": 2.5,
  "ringColor": "19E599",
  "tier": 3
}
```

| Clave            | Obligatorio            | Valor                       | Por defecto                                                                      | Qué hace                                                                                                                                                                                                                                                                                                                                                                             |
| ---------------- | ---------------------- | --------------------------- | -------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`           | no                     | cadena                      | el nombre del archivo                                                            | El nombre del cuerpo, que usan su clave de lang y todo `parent`                                                                                                                                                                                                                                                                                                                      |
| `parent`         | en una luna o estación | nombre                      | `sol` para un planeta, subsistema o cinturón                                     | El sistema que orbita un planeta o subsistema, el planeta, subsistema o luna que orbita una luna, el planeta o la luna que orbita una estación, o un sistema, planeta, subsistema o luna para un cinturón de asteroides                                                                                                                                                              |
| `icon`           | no                     | ruta de textura             | el icono de Marte, la Luna, el Sol, asteroide o estación de Galacticraft         | La imagen en el mapa                                                                                                                                                                                                                                                                                                                                                                 |
| `relativeSize`   | no                     | decimal                     | `1.0`, una luna o estación `0.2667`                                              | Su tamaño en el mapa                                                                                                                                                                                                                                                                                                                                                                 |
| `distance`       | no                     | decimal                     | `1.0`, una luna `13`, una estación `9`                                           | A qué distancia orbita                                                                                                                                                                                                                                                                                                                                                               |
| `scaledDistance` | no                     | decimal                     | `distance`                                                                       | No cambia nada que se pueda ver en los cuerpos de RDPL. El mapa de Galacticraft sitúa y ordena los cuerpos solo por `distance`. El único lector es AsmodeusCore, que usa la diferencia entre ambos para dibujar una banda de anillos alrededor de un cuerpo cuyo color de anillo es uno de sus propios valores marcadores, y un `ringColor` hexadecimal nunca puede ser uno de ellos |
| `orbitTime`      | no                     | decimal, años               | `1.0`, una luna `100`, una estación `20`                                         | Cuánto tarda una órbita en el mapa. Un valor negativo va hacia atrás                                                                                                                                                                                                                                                                                                                 |
| `phaseShift`     | no                     | decimal, radianes           | `0`, una estación separada de las demás                                          | Dónde empieza a lo largo de su órbita. Una estación sin ella empieza 2.4 radianes después de la última estación alrededor del mismo planeta, incluidas las de sus lunas, de modo que no haya dos en el mismo punto                                                                                                                                                                   |
| `spin`           | no                     | decimal, grados por segundo | `0`                                                                              | Hace girar el icono sobre su centro en el mapa, en el sentido de las agujas del reloj, como lo hace el `spin` de un cuerpo del cielo. Un valor negativo lo hace girar en sentido contrario. El `ring` no gira con él                                                                                                                                                                 |
| `ring`           | no                     | ruta de textura             | ninguno                                                                          | Solo planetas y lunas. Una imagen del anillo solo, visto en ángulo y más ancho que alto, que el mapa dibuja alrededor del cuerpo, por detrás y por delante, como GalaxySpace hace con Saturno. Un anillo incluido en `icon` aplastaría el planeta dentro del cuadrado del icono. Un [cuerpo del cielo](#el-bloque-sky) que nombre este cuerpo muestra el mismo anillo                |
| `ringSize`       | no                     | decimal                     | `2.5`                                                                            | El ancho del anillo como múltiplo del ancho del cuerpo en el mapa                                                                                                                                                                                                                                                                                                                    |
| `ringFront`      | no                     | cadena                      | `bottom`                                                                         | Qué mitad de la imagen `ring` pasa delante del cuerpo: `bottom`, `top`, `left` o `right`. La otra mitad se dibuja detrás. El predeterminado sirve para un anillo inclinado más ancho que alto; un anillo casi vertical, más alto que ancho, toma `left` o `right`, para que la imagen se dibuje entera. Cualquier otro valor se escribe en el log y se usa `bottom`                  |
| `ringColor`      | no                     | color hex                   | `19E599`                                                                         | La línea de la órbita, donde el mapa dibuja una                                                                                                                                                                                                                                                                                                                                      |
| `tier`           | no                     | entero                      | `1` para una dimensión, el de su padre para una estación, `0` en los demás casos | El nivel de cohete que el mapa muestra como necesario. Con GalaxySpace, el mapa de AsmodeusCore calcula el nivel a partir de la distancia, y un cuerpo alrededor de otra estrella necesita el nivel más alto, salvo que `enableNewTierSystem` esté en `false` en `config/AsmodeusCore/core.conf`                                                                                     |

### El bloque `galacticraft`

*cuerpos de galacticraft*

`<namespace>/dimensions/*.json`

Un bloque `galacticraft` en un archivo de dimensión convierte esa dimensión en un planeta o una luna propios, o en un [cinturón de asteroides](#cinturones-de-asteroides) o una [estación espacial](#estaciones-espaciales). Todo lo que queda fuera del bloque, el cielo, la física, la hora y el clima, sigue siendo de la dimensión y funciona igual con o sin Galacticraft; el bloque contiene solo lo que lee Galacticraft.

```json
{
  "id": 71,
  "sky": { "skyColor": "3A1A10", "sun": { "size": 18 } },
  "physics": { "gravity": 0.4, "fallDamage": 0.5 },
  "weather": {
    "cycle": { "maxStrength": 0.5 },
    "rain": { "particle": "smoke", "sound": "minecraft:block.lava.extinguish", "volume": 0.04, "interval": 20 }
  },
  "galacticraft": {
    "kind": "planet",
    "name": "cinder",
    "parent": "ember",
    "distance": 0.75,
    "tier": 2,
    "minTier": 2,
    "reachable": true,
    "landing": "balloons",
    "landingHeight": 700,
    "arrival": "departure",
    "exitHeight": 1000,
    "rocketGui": "mypack:textures/gui/cinder_rocket_gui.png",
    "checklist": ["equip_oxygen_suit", "thermal_padding"],
    "atmosphere": {
      "gases": ["CO2", "NITROGEN"],
      "breathable": false,
      "corrosive": true,
      "temperature": 3.0,
      "wind": 0.3,
      "density": 0.4
    },
    "meteorFrequency": 10,
    "fuelMultiplier": 0.9,
    "soundReduction": 2.5,
    "solarEnergy": 1.6,
    "netherPortals": false,
    "dungeon": { "spacing": 704, "chest": "mypack:chests/cinder_dungeon" }
  }
}
```

El bloque admite las [claves de mapa](#claves-de-mapa), además de:

| Clave             | Obligatorio | Valor                                    | Por defecto                      | Qué hace                                                                                                                                                                        |
| ----------------- | ----------- | ---------------------------------------- | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`            | no          | `planet`, `moon`, `asteroids`, `station` | `planet`                         | Qué es la dimensión                                                                                                                                                             |
| `reachable`       | no          | booleano                                 | `true`                           | `true`: los cohetes pueden llegar aquí. `false`: figura en el mapa pero ningún cohete va allí                                                                                   |
| `minTier`         | no          | entero                                   | `tier`                           | El nivel de cohete más bajo que puede aterrizar                                                                                                                                 |
| `landing`         | no          | `lander`, `parachute`, `balloons`        | `lander`                         | Cómo desciende un jugador. `balloons` necesita Galacticraft Planets y es un módulo de aterrizaje sin él. `disableLander` de Galacticraft fuerza `parachute`                     |
| `landingHeight`   | no          | decimal                                  | `900`, con paracaídas `250`      | La altura a la que llega un jugador                                                                                                                                             |
| `arrival`         | no          | `departure`, `spawn`                     | `departure`                      | Aterrizar sobre el punto de despegue del cohete o sobre el punto de aparición de esta dimensión                                                                                 |
| `exitHeight`      | no          | decimal                                  | `-1`                             | La altura a la que un cohete que sale de esta dimensión la abandona. Por encima de `0` fija la altura; `-1` mantiene el estándar `1200`, o el techo más `944` en un mundo rubic |
| `rocketGui`       | no          | ruta de textura                          | la del Overworld de Galacticraft | La pantalla de vuelo                                                                                                                                                            |
| `checklist`       | no          | lista de cadenas                         | ninguno                          | Claves de la lista de comprobación de Galacticraft mostradas antes del despegue                                                                                                 |
| `meteorFrequency` | no          | decimal                                  | según `density`                  | Lo poco frecuentes que son las caídas de meteoritos, cerca de cada jugador una vez cada tantas veces 750 ticks. `0` las detiene                                                 |
| `fuelMultiplier`  | no          | decimal                                  | `1.0`                            | Combustible que quema un cohete al partir de aquí                                                                                                                               |
| `soundReduction`  | no          | decimal                                  | según `density`                  | Cuánto más bajo suena el sonido en este aire                                                                                                                                    |
| `solarEnergy`     | no          | decimal                                  | `1.0`                            | Producción de los paneles solares aquí                                                                                                                                          |
| `netherPortals`   | no          | booleano                                 | `false`                          | `true`: los portales del Nether se encienden aquí. `false`: no se encienden aquí                                                                                                |

| Clave de `atmosphere` | Obligatorio | Valor                                                                                   | Por defecto                    | Qué hace                                                                                                            |
| --------------------- | ----------- | --------------------------------------------------------------------------------------- | ------------------------------ | ------------------------------------------------------------------------------------------------------------------- |
| `gases`               | no          | lista de `NITROGEN`, `OXYGEN`, `CO2`, `WATER`, `METHANE`, `HYDROGEN`, `HELIUM`, `ARGON` | ninguno                        | El aire. Ninguno es el vacío, y el fuego necesita `OXYGEN`                                                          |
| `breathable`          | no          | booleano                                                                                | con oxígeno y sin CO2          | `true`: los jugadores respiran sin traje. `false`: necesitan traje                                                  |
| `corrosive`           | no          | booleano                                                                                | `false`                        | `true`: corroe la armadura sin un controlador de escudo. `false`: no corroe la armadura                             |
| `temperature`         | no          | decimal                                                                                 | `0`                            | El nivel térmico de Galacticraft. Por debajo de 0 es frío y por encima es calor; el relleno térmico lo contrarresta |
| `wind`                | no          | decimal                                                                                 | `1.0` con gases, `0` sin ellos | Mueve las banderas y alimenta la energía eólica                                                                     |
| `density`             | no          | decimal                                                                                 | `1.0`                          | Lo denso que es el aire. Determina los valores por defecto de meteoritos y sonido                                   |

| Clave de `dungeon` | Obligatorio | Valor           | Por defecto | Qué hace                                                  |
| ------------------ | ----------- | --------------- | ----------- | --------------------------------------------------------- |
| `spacing`          | no          | entero, bloques | `0`         | Distancia entre mazmorras de Galacticraft. `0` es ninguna |
| `chest`            | no          | tabla de botín  | ninguno     | El botín de sus cofres                                    |

Galacticraft solo construye sus mazmorras en su propio terreno, así que `dungeon` importa solo donde algo ejecuta el generador de mazmorras de Galacticraft; el terreno de RDPL no lo hace.

El aspecto y el sonido de la lluvia en un planeta son el propio bloque [`weather.rain`](#el-bloque-weather) de la dimensión, como en el ejemplo de arriba.

**Quién registra la dimensión.** La dimensión de un cuerpo accesible la registra Galacticraft, de modo que los cohetes y los clientes multijugador la ven; una con `reachable: false` la registra RDPL. Si el cuerpo no se puede colocar, porque su padre es desconocido o su nombre ya está en uso, la dimensión no se registra, y el registro indica por qué.

### Cinturones de asteroides

*cuerpos de galacticraft*

`<namespace>/dimensions/*.json`

Una dimensión cuyo bloque `galacticraft` tiene `kind: "asteroids"` es un cinturón de asteroides: el propio campo de asteroides de Galacticraft, generado en el vacío. Necesita Galacticraft Planets y un `terrain` de tipo `void`; sin alguno de los dos la dimensión no se registra, y el registro indica por qué.

```json
{
  "id": 73,
  "terrain": { "type": "void" },
  "sky": {
    "skyColor": "000000",
    "fogColor": "000000",
    "starBrightness": 1.0,
    "renderClouds": false,
    "sunriseColors": false,
    "sun": { "size": 6 }
  },
  "physics": { "gravity": 0.1 },
  "time": { "dayLength": 24000 },
  "galacticraft": {
    "kind": "asteroids",
    "name": "slag",
    "parent": "ember",
    "distance": 1.75,
    "tier": 3,
    "landing": "lander",
    "landingHeight": 500,
    "arrival": "spawn",
    "dungeon": { "spacing": 704, "chest": "mypack:chests/slag_dungeon" },
    "beltWidth": 0.15
  }
}
```

El `parent` de un cinturón es un sistema estelar, un planeta, un subsistema o una luna. Alrededor de un sistema figura en el mapa como un planeta, y alrededor de un planeta, subsistema o luna como una luna. Admite todas las claves del [bloque `galacticraft`](#el-bloque-galacticraft) salvo estas, que un cinturón ignora:

| Clave           | En un cinturón                                                                                                        |
| --------------- | --------------------------------------------------------------------------------------------------------------------- |
| `landing`       | Un jugador llega en una cápsula de entrada sobre el asteroide más cercano, como en el cinturón propio de Galacticraft |
| `landingHeight` | La cápsula de entrada fija su propia altura                                                                           |
| `arrival`       | La cápsula de entrada elige el asteroide                                                                              |
| `dungeon`       | Un cinturón del pack no tiene bases abandonadas                                                                       |

Además, un cinturón admite una clave propia, que dibujan tanto el mapa de Galacticraft como el de AsmodeusCore:

| Clave       | Obligatorio | Valor   | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                           |
| ----------- | ----------- | ------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `beltWidth` | no          | decimal | `0`         | El ancho con que se dibuja la zona del cinturón en el mapa, en las unidades de `distance` y centrada en su órbita, con borde y relleno de `ringColor`. `0` dibuja la línea de órbita simple. El cinturón propio de Galacticraft se dibuja con un ancho de 0,08 veces su distancia. El mapa de AsmodeusCore muestra la zona solo mientras sus zonas están activadas |

El cielo, la gravedad, la hora y el clima son las claves propias de la dimensión, como en cualquier planeta de un pack. Cinco de ellas tienen un valor por defecto distinto en un cinturón, para ajustarse al de Galacticraft:

| Clave                                | Sin ella                                                                                                               |
| ------------------------------------ | ---------------------------------------------------------------------------------------------------------------------- |
| `sky.fogColor`                       | `000000`, así que la niebla y el horizonte son negros                                                                  |
| `sky.renderClouds`                   | `false`                                                                                                                |
| `sky.sunriseColors`                  | `false`, un cinturón no tiene atardecer                                                                                |
| `sky.sun`, `sky.bodies`, `sky.stars` | Se dibuja el cielo de asteroides propio de Galacticraft: un pequeño sol blanco, sin luna y un denso campo de estrellas |
| `time.dayLength`                     | Sin día: el sol permanece inmóvil en el horizonte y siempre es de día                                                  |

Establecer cualquiera de `sun`, `bodies` o `stars` dibuja en su lugar el cielo del pack, y `sky.renderSky` en `false` sigue sin dibujar ninguno. Establecer `time.dayLength`, aunque sea a `24000`, o `sky.fixedTime` da al cinturón un día propio.

### Estaciones espaciales

*cuerpos de galacticraft*

`<namespace>/dimensions/*.json`

Un archivo de dimensión cuyo bloque `galacticraft` tiene `kind: "station"` permite a los jugadores construir una estación espacial en órbita alrededor de cualquier planeta o luna al que llegue un cohete, incluidos los de otro mod, a menos que ya tenga una estación espacial propia, mediante el propio botón del mapa de Galacticraft y su propia dimensión de órbita. El archivo es el tipo de estación, no una estación: cada estación que construye un jugador es una dimensión propia, que Galacticraft crea y conserva.

```json
{
  "id": 80,
  "sky": {
    "skyColor": "000000",
    "starBrightness": 1.0,
    "renderSky": true,
    "renderClouds": true,
    "renderWeather": true,
    "sun": { "size": 12 }
  },
  "time": { "dayLength": 12000 },
  "galacticraft": {
    "kind": "station",
    "name": "cinder_station",
    "parent": "cinder",
    "tier": 2,
    "checklist": ["equip_oxygen_suit", "equip_parachute"],
    "showName": true,
    "recipe": {
      "ingotTin": 32,
      "ingotIron": 24,
      "minecraft:wool:14": 8
    }
  }
}
```

| Clave       | Obligatorio | Valor                            | Por defecto                                  | Qué hace                                                                                                                                                                                                                                                                                                                                                     |
| ----------- | ----------- | -------------------------------- | -------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `kind`      | sí          | `station`                        |                                              | Convierte el archivo en una estación                                                                                                                                                                                                                                                                                                                         |
| `parent`    | sí          | nombre                           |                                              | El planeta o la luna que orbita: cualquiera accesible, incluidos los de otro mod, que no tenga una estación espacial propia. La estación de una luna orbita la luna en el mapa y aparece cuando la luna está seleccionada                                                                                                                                    |
| `tier`      | no          | entero                           | el de su padre                               | El nivel de cohete que llega a la estación                                                                                                                                                                                                                                                                                                                   |
| `showName`  | no          | booleano                         | `false`                                      | `true`: el mapa enumera cada estación bajo el `name` de este archivo donde Galacticraft escribe `Station: <owner>`; la línea del propietario se mantiene. Una estación a la que su propietario cambió el nombre conserva el nombre del propietario. `false`: el mapa muestra solo la línea `Station: <owner>` de Galacticraft, sin el `name` de este archivo |
| `recipe`    | no          | objeto de ingrediente y cantidad | la receta de estación propia de Galacticraft | Lo que cuesta construir una. Un ingrediente es un nombre del diccionario de minerales, `modid:item` o `modid:item:meta`                                                                                                                                                                                                                                      |
| `checklist` | no          | lista de cadenas                 | ninguno                                      | Claves de la lista de comprobación de Galacticraft mostradas antes del despegue                                                                                                                                                                                                                                                                              |

Las demás [claves de mapa](#claves-de-mapa) sitúan la estación en el mapa. Nada más del bloque `galacticraft` se aplica: una estación tiene el aire, la gravedad y la llegada propios de las estaciones de Galacticraft.

Fuera del bloque, una estación lee estas claves de dimensión y ninguna otra, salvo `physics`:

| Clave                                                           | Sin ella                                                |
| --------------------------------------------------------------- | ------------------------------------------------------- |
| `id`                                                            | Obligatorio. La estación toma este id y el siguiente    |
| `sky.skyColor`, `sky.fogColor`                                  | Los colores de órbita de Galacticraft                   |
| `sky.starBrightness`                                            | Las estrellas de órbita de Galacticraft                 |
| `sky.sun`, `sky.bodies`, `sky.stars`                            | El cielo de órbita de Galacticraft, con su padre debajo |
| `sky.renderSky`, `sky.renderClouds`, `sky.renderWeather`        | `true`                                                  |
| `time.dayLength`                                                | `24000`                                                 |
| `physics.gravity`, `physics.fallDamage`, `physics.arrowGravity` | Se aplica a cada estación del archivo, ver abajo        |

La fila de `physics` es la única excepción a «ninguna otra»: el código de física busca la dimensión de una estación a través del archivo de la estación, así que cada estación construida con el archivo recibe sus valores de `physics`.

**Ids.** `id` e `id + 1` son ids de tipo de dimensión, no la dimensión de la estación; ambos deben estar libres. Cada estación construida recibe el siguiente id de dimensión libre en el momento de construirse, y Galacticraft guarda ese id, el propietario y el nombre de la estación en el guardado del mundo, así que la estación vuelve con el mismo id tras un reinicio. Su carpeta de guardado es la de Galacticraft, `DIM_SPACESTATION<id>`.

**Un tipo de estación por cuerpo.** Un planeta o una luna que ya tiene una estación, de otro pack o de otro mod, la conserva: la segunda no se registra, y el registro lo indica.

### GalaxySpace y ExtraPlanets

*cuerpos de galacticraft*

`<namespace>/celestial/*.json` y el bloque `galacticraft` de `<namespace>/dimensions/*.json`

Dos complementos de Galacticraft leen más información de un cuerpo que Galacticraft. Un objeto `galaxyspace`, en un planeta o una luna de `celestial/`, en la `star` de un sistema o en el bloque `galacticraft` de una dimensión, surte efecto cuando GalaxySpace está instalado. Un objeto `extraplanets`, solo en el bloque `galacticraft` de una dimensión, surte efecto cuando ExtraPlanets está instalado. Sin el complemento, su objeto no hace nada y el registro lo indica una vez para el cuerpo, que se crea igualmente como un cuerpo de Galacticraft normal. Un planeta puede orbitar un sistema de GalaxySpace, como `tauceti`, `barnards`, `acentauri` o `proxima`, con o sin estos objetos.

```json
{
  "id": 72,
  "physics": { "gravity": 0.7 },
  "time": { "dayLength": 48000 },
  "galacticraft": {
    "name": "frost",
    "parent": "tauceti",
    "distance": 1.4,
    "tier": 5,
    "atmosphere": { "gases": ["NITROGEN", "METHANE"], "temperature": -2.5 },
    "galaxyspace": {
      "pressure": 30,
      "radiation": true,
      "class": "iceworld",
      "orbitEccentricity": [1.2, 0.9],
      "orbitOffset": [0.5, 0],
      "thermalVariation": 0.4,
      "solarWind": 0.8,
      "weather": "frozen_storm",
      "weatherFrequency": 2.0,
      "freezeBlocks": false
    },
    "extraplanets": {
      "pressure": 40,
      "radiation": 12,
      "temperatureDay": -60,
      "temperatureNight": -80,
      "lander": "general"
    }
  }
}
```

```json
{
  "kind": "system",
  "name": "ember",
  "mapPosition": [0.9, -0.5],
  "star": {
    "name": "ember",
    "galaxyspace": { "starType": "subgiant", "starColor": "orange", "auraColor": "#FF7A30", "habitableZone": [1.2, 0.6] }
  }
}
```

La `gravity` y la `dayLength` de una dimensión son también lo que GalaxySpace muestra para el cuerpo y usa para él; no necesitan una clave propia.

| Clave de `galaxyspace` | Obligatorio | Valor                                                                                            | Por defecto                          | Qué hace                                                                                                                                                                                                                        |
| ---------------------- | ----------- | ------------------------------------------------------------------------------------------------ | ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pressure`             | no          | decimal                                                                                          | `0`                                  | Presión del aire. Por encima de `10` provoca náuseas, por encima de `25` lentitud, por encima de `35` ceguera y por encima de `45` daño, salvo que lo impida la armadura de GalaxySpace o su configuración                      |
| `radiation`            | no          | booleano                                                                                         | `false`                              | Radiación solar, que se acumula en un jugador que está a la luz del día bajo cielo abierto salvo que su armadura lo proteja. `false`: no se acumula radiación solar                                                             |
| `class`                | no          | `selena`, `desert`, `terra`, `oceanide`, `gasgiant`, `icegiant`, `asteroid`, `titan`, `iceworld` | ninguno                              | La clase de planeta que muestran el mapa de GalaxySpace y su libro guía                                                                                                                                                         |
| `orbitEccentricity`    | no          | `[x, y]`                                                                                         | `[0, 0]`                             | Estira la órbita que dibuja el mapa de GalaxySpace a lo largo de cada eje. `0` o menos deja ese eje redondo                                                                                                                     |
| `orbitOffset`          | no          | `[x, y]`                                                                                         | `[0, 0]`                             | Desplaza el centro de esa órbita                                                                                                                                                                                                |
| `freezeBlocks`         | no          | booleano                                                                                         | `true`                               | `true`: el metano líquido y el helio-hidrógeno de GalaxySpace colocados fuera de aire sellado se convierten en fuego con calor intenso o se desvanecen con frío intenso; el agua nunca cambia. `false`: esos fluidos no cambian |
| `thermalVariation`     | no          | decimal                                                                                          | `0`                                  | Cuánto oscila el nivel térmico entre el mediodía y la medianoche, como proporción de `atmosphere.temperature`, o en esta cantidad cuando esta es `0`. Necesita el sistema térmico avanzado de GalaxySpace                       |
| `solarWind`            | no          | decimal                                                                                          | el tamaño de la estrella al cuadrado | Producción de los paneles de viento solar de GalaxySpace aquí                                                                                                                                                                   |
| `weather`              | no          | `dust_storm`, `frozen_storm`, `lightning_storm`, `meteoric_rain`                                 | ninguno                              | Una tormenta que viene y va. Una tormenta de polvo hiere a quien está bajo cielo abierto, la lluvia meteórica deja caer meteoritos, una tormenta eléctrica lanza rayos                                                          |
| `weatherFrequency`     | no          | decimal                                                                                          | `1`                                  | Rareza de la tormenta eléctrica: aproximadamente un rayo por cada (valor × 100) comprobaciones, así que un valor mayor la hace más rara; por debajo de 0,01 no hay ninguna. Solo con `weather` `LIGHTNING_STORM`                |
| `starType`             | no          | `subdwarf`, `dwarf`, `subgiant`, `giant`, `supergiant`, `hypergiant`, `blackhole`                | ninguno                              | El tipo de una estrella, mostrado en el mapa de GalaxySpace                                                                                                                                                                     |
| `starColor`            | no          | `brown`, `red`, `orange`, `yellow`, `white`, `lightblue`, `blue`, o una clase `M1` a `O3`        | ninguno                              | La clase de color de una estrella, mostrada en el mapa de GalaxySpace                                                                                                                                                           |
| `auraColor`            | no          | color hexadecimal                                                                                | el color de `starColor`              | El color del halo que rodea a una estrella en el mapa de GalaxySpace, en lugar del color de `starColor`                                                                                                                         |
| `habitableZone`        | no          | `[distance, width]`                                                                              | `[0, 0]`                             | La banda alrededor de una estrella que el mapa de GalaxySpace marca como habitable                                                                                                                                              |

`starType`, `starColor`, `auraColor` y `habitableZone` se leen solo en la `star` de un sistema o en un subsistema, y `orbitEccentricity` y `orbitOffset` también en un subsistema; el resto, solo en un planeta o una luna. GalaxySpace dibuja sus tormentas por planeta, así que la tormenta de un pack actúa pero no muestra un cielo propio.

| Clave de `extraplanets` | Obligatorio | Valor                                                          | Por defecto                                                  | Qué hace                                                                                                                                                              |
| ----------------------- | ----------- | -------------------------------------------------------------- | ------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pressure`              | no          | entero, `0` a `100`                                            | ninguno                                                      | Presión de ExtraPlanets. Por encima de `0` hiere a un jugador sin traje espacial de ExtraPlanets, y se muestra en su HUD                                              |
| `radiation`             | no          | entero, `0` a `100`                                            | el valor por defecto de ExtraPlanets para otros complementos | Radiación de ExtraPlanets, que se acumula en un jugador cuyo nivel de traje no la cubre                                                                               |
| `temperatureDay`        | no          | decimal                                                        | `atmosphere.temperature`                                     | El nivel térmico de día, en la escala de ExtraPlanets, que va de aproximadamente `-140` a `100`. Necesita la opción de relleno térmico de nivel 3 y 4 de ExtraPlanets |
| `temperatureNight`      | no          | decimal                                                        | `temperatureDay`                                             | El nivel térmico de noche                                                                                                                                             |
| `lander`                | no          | `general`, `jupiter`, `saturn`, `mercury`, `neptune`, `uranus` | el módulo de aterrizaje de Galacticraft                      | El módulo de aterrizaje de ExtraPlanets en el que desciende un jugador, donde `landing` es `lander`                                                                   |

### Cambiar los cuerpos de otro mod

*cuerpos de galacticraft*

`<namespace>/celestial/*.json`

Un archivo con `kind` `override` cambia el aspecto en el mapa de un cuerpo que Galacticraft u otro mod ya registró, en lugar de añadir uno nuevo. Se aplica cuando todos los mods han cargado, así que alcanza también a los planetas propios de Galacticraft, que terminan su configuración tarde. Sin Galacticraft, el archivo se omite.

```json
{
  "kind": "override",
  "body": "star.sol",
  "requires": ["galaxyspace"],
  "icon": "mypack:textures/gui/celestialbodies/sun.png",
  "galaxyspace": { "starType": "giant", "starColor": "orange", "auraColor": "#FF7A30" }
}
```

```json
{
  "kind": "override",
  "body": "planet.saturn",
  "ring": "mypack:textures/gui/saturn_ring.png",
  "ringSize": 3
}
```

| Clave         | Obligatorio | Valor                                    | Por defecto                       | Qué hace                                                                                                                                                                   |
| ------------- | ----------- | ---------------------------------------- | --------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`        | sí          | `override`                               |                                   | Convierte el archivo en un cambio a un cuerpo que ya existe                                                                                                                |
| `body`        | sí          | clave de traducción                      |                                   | El cuerpo que se cambia, en la forma de clave de Galacticraft, como `star.sol` o `planet.saturn`                                                                           |
| `icon`        | no          | ruta de textura                          | la propia del cuerpo              | La imagen en el mapa                                                                                                                                                       |
| `ring`        | no          | ruta de textura                          | la propia del cuerpo, si la tiene | Solo para un planeta o una luna. Una imagen del anillo solo, en la forma que admite la clave de mapa `ring`. Se dibuja en lugar de cualquier anillo que el cuerpo ya tenga |
| `ringSize`    | no          | decimal                                  | `2.5`                             | La anchura del anillo como múltiplo de la anchura del cuerpo en el mapa                                                                                                    |
| `ringFront`   | no          | cadena                                   | `bottom`                          | Qué mitad de la imagen `ring` pasa delante del cuerpo, como en la clave de mapa `ringFront`                                                                                |
| `galaxyspace` | no          | objeto                                   |                                   | `starType`, `starColor` y `auraColor`, que se leen como en [GalaxySpace y ExtraPlanets](#galaxyspace-y-extraplanets). Necesitan GalaxySpace                                |
| `requires`    | no          | lista de ids de mod o namespaces de pack | ninguno                           | El archivo se omite salvo que estén presentes todos                                                                                                                        |

El `body` es la clave del nombre del cuerpo: `star.<name>` para la estrella principal de un sistema, `planet.<name>`, `moon.<name>` o `satellite.<name>`. Los cuerpos propios de Galacticraft son `star.sol`, `planet.overworld`, `planet.mercury`, `planet.venus`, `planet.mars`, `planet.jupiter`, `planet.saturn`, `planet.uranus`, `planet.neptune`, `planet.asteroids` (módulo Asteroids), `moon.moon` y `satellite.spacestation.overworld`. No se distingue entre mayúsculas y minúsculas, así que `planet.saturn` también encuentra el `Saturn` de ExtraPlanets. Se cambian todos los cuerpos con esa clave, y una clave que no coincide con ninguno se registra como error. El `starType` y el `starColor` de una estrella sustituyen solo esos valores y conservan el resto de lo que GalaxySpace guarda de ella, como su zona habitable.

El nombre de un cuerpo y el texto de su panel de información no se establecen aquí. Vienen de las claves de lang `<type>.<name>` y `gui.message.<name>.<line>.<0 or 1>.name`, donde la línea es `daynightcycle`, `surfacegravity`, `surfacecomposition`, `atmosphere` o `meansurfacetemp`. Un archivo de lang del pack las sobrescribe como cualquier otra. A diferencia de `body`, una clave de lang conserva las mayúsculas y minúsculas con que el mod registró el cuerpo: el Mercury de ExtraPlanets es `planet.Mercury`.

Qué se ve y dónde:

| Cambio | Mapa de Galacticraft | Mapa de GalaxySpace                                              | Mapa de ExtraPlanets                            |
| ------ | -------------------- | ---------------------------------------------------------------- | ----------------------------------------------- |
| `icon` | sí                   | sí, y la lista de galaxias lee el icono de la estrella principal | sí                                              |
| aura   | no                   | sí                                                               | no                                              |
| anillo | sí                   | sí, en lugar del anillo que dibuja GalaxySpace                   | sí, en lugar del anillo que dibuja ExtraPlanets |

Un override deja algunas cosas como están: la descripción de un cuerpo en los mapas de GalaxySpace y ExtraPlanets, que ellos calculan con sus propios datos, el aura de un agujero negro, que sigue invisible, y el color de la línea de la órbita. Un anillo no se puede quitar, solo sustituir. El cielo que un jugador ve dentro de la dimensión de otro mod lo dibuja ese mod, así que solo lo alcanza un archivo del pack en la misma ruta de asset que la textura del propio mod.

[Contenido](../../HOWTO.md#español) · [← Anterior](05-creatures-and-hazards-2.md) · [Siguiente →](06-the-world-2.md)
