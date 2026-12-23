[Contenido](../../HOWTO.md#español) · [← Anterior](05-creatures-and-hazards.md) · [Siguiente →](06-the-world-2.md)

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

| Clave        | Obligatorio | Valor                                                                          | Por defecto           | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------ | ----------- | ------------------------------------------------------------------------------ | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | no          | cadena                                                                         | el nombre del archivo | Se muestra en el registro y en los informes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `default`    | no          | nombre de bioma o `void`                                                       | `void`                | Qué llena un bioma que el bloqueo ha eliminado. `void` deja ahí el bioma vacío. Un bioma que no está registrado se anota en el registro y se usa el vacío. `fallback` es la misma clave con otro nombre                                                                                                                                                                                                                                                                                                                                                                         |
| `roles`      | no          | objeto de rol a bioma                                                          | ninguno               | Biomas que cubren funciones concretas: `ocean`, `river`, `beach`, `mushroom`, `swamp`, `hills`, `mountain`, `jungle`, `forest`, `savanna`, `sandy`, `mesa`, `snowy`, `wasteland`, `plains` y `water`, consultadas en ese orden sea cual sea el orden en que las escriba el archivo, de modo que un bioma bloqueado que es a la vez océano y nevado toma el rol de océano. Un rol que nombra `void` o un bioma que no está registrado pasa al siguiente. Los roles se aplican solo en las `dimensions` de la plantilla; en el resto, un bioma bloqueado se convierte en el vacío |
| `structures` | no          | objeto de [nombre de estructura](11-reference.md#listas-de-valores) a booleano | ninguno               | Estructuras de vanilla: `true` mantiene cada una activada, `false` la desactiva                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `settings`   | no          | objeto                                                                         | ninguno               | Los ajustes que la plantilla da a este mod, como `oreWhitelist` o `pregenOnNewWorld`. `pregenRuns` se ejecuta cuando termina un pregen y `resetRuns` cuando se ejecuta un reinicio. Cada uno admite un id de función, o un objeto con `runs`, `script` o `scriptFile`, `args` e `include`, todos opcionales. Primero se ejecuta la función y luego el script, como en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición); un script que falla se registra y no cambia nada                                                                      |
| `dimensions` | no          | lista de ids de dimensión                                                      | todas las dimensiones | A qué dimensiones se aplica                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `requires`   | no          | lista de ids de mod o espacios de nombres de pack                              | ninguno               | La plantilla se omite a menos que estén presentes todos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |

Un ajuste que va en `settings` existe solo ahí: la configuración no tiene clave para él.

Qué plantilla está activa lo decide la opción de configuración `worldTemplate`. Con el valor `auto`, gana el pack de mayor prioridad que incluya una, el mismo orden que sigue todo lo demás; cuando más de un pack incluye una plantilla, el registro las nombra todas y señala la que está en vigor, ya que las demás no hacen nada, ajustes incluidos. Nombrar una plantilla ahí la elige directamente. Hay cinco integradas que se pueden nombrar así: `void`, `vanilla` (océanos, ríos, playas, campos de champiñones, pantanos y colinas como los del propio juego, llanuras en todo lo demás), `ocean` (ríos y playas conservados, océano en todo lo demás), `plains` y `desert`. `auto` nunca elige una integrada.

**Un bioma puede construir de otra forma.** Un objeto `biomes` dentro de `settings` contiene ajustes de aldea propios para un bioma con nombre, de modo que una aldea del desierto pone calles de arenisca donde una de llanura pone hormigón sin que cada una sea un pack distinto. Nombra un bioma por su id, `minecraft:desert`, por una de las palabras de tipo que este mod asigna a etiquetas de bioma (`sandy`, `snowy`, `desert`, `forest`, `jungle`, `mountain`, `ocean`, `swamp`, `hot`, `cold` y el resto), o por una etiqueta escrita completa, `#minecraft:is_forest`; un id exacto se consulta antes que los tipos, así que una regla general puede sobrescribirse para un solo bioma. Todo lo que no se nombra dentro de una sección recurre al ajuste simple que tiene encima.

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

Todo ajuste de bloque que usa un camino, un puente, un ferrocarril, un metro, una estación o una alcantarilla responde a esto, y la sintaxis de mezcla con pesos funciona dentro de una sección igual que fuera. El bioma se lee a medida que se construye una pieza, y los bloques se toman de nuevo allí donde el terreno cambia de bioma, así que un camino o un ferrocarril que sale de un desierto cambia de material en el propio límite. Una línea de registro al cargar el mundo indica cuántas secciones incluía un pack y las nombra, y con la depuración activada cada bioma dice qué sección tomó, o que no tomó ninguna y a qué habría respondido.

## Reglas del juego

*el mundo*

`<namespace>/gamerules/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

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

Cada clave es el id del mundo al que pertenecen las reglas, `minecraft:overworld`, `minecraft:the_nether`, `minecraft:the_end`, uno propio del pack o el que use un mod; los números de 1.12.2 `0`, `-1` y `1` se siguen aceptando como los tres de vanilla. Los valores son cadenas, como en el comando `/gamerule`, así que `"false"` y no `false`. Se aplican a los mundos nuevos. Una regla que un archivo omite toma el valor por defecto del propio juego en ese mundo, no el valor que use el resto del guardado, y un cliente con el pack lee las mismas reglas. Un archivo de dimensión lleva las mismas reglas en un bloque `gameRules` en su lugar, que solo se aplica a ese mundo. Una regla cambiada en el juego, con el `/gamerule` de un operador o por otro mod, se guarda con el mundo y prevalece sobre el valor del pack tras un reinicio; volver a ponerla en el valor del pack descarta el cambio guardado.

## Biomas

*el mundo*

`<namespace>/biomes/*.json`

La ruta del archivo es el nombre de registro del bioma, así que `mypack/biomes/ruby_forest.json` registra `mypack:ruby_forest`. `name` es solo lo que se muestra al jugador, y `biome.mypack.ruby_forest` en los archivos de lang lo dice en cada idioma.

Todas las claves, mostradas a la vez. Un archivo real escribe solo las que necesita.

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

### El bioma

*biomas*

| Clave       | Obligatorio | Valor                                             | Por defecto           | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ----------- | ----------- | ------------------------------------------------- | --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | no          | cadena                                            | el nombre del archivo | Nombre que se muestra al jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `types`     | no          | lista de tipos de bioma                           | deducidos             | Escribe el bioma en las etiquetas que representan esas palabras de tipo, como `forest`, `cold`, `wet` o `nether`, para que otros mods lo encuentren. Si se omite, los tipos se deducen del bioma como los deducía el juego: `forest` o `jungle` a partir de tres árboles o más, `plains` en caso contrario, `hot`, `cold`, `wet` y `dry` según la temperatura y la lluvia, `sparse` o `dense` según el número de árboles, `snowy` según `snow`, y `sandy`, `mushroom` o `mesa` según un suelo de arena, micelio o terracota |
| `baseBiome` | no          | nombre de bioma                                   | `minecraft:plains`    | Un bioma existente del que copiar ajustes. Si no es un bioma que traiga el juego o un mod, se anota en el registro y se usa la llanura                                                                                                                                                                                                                                                                                                                                                                                      |
| `inherits`  | no          | nombre de archivo                                 | ninguno               | Parte de otro archivo de bioma y luego sobrescribe lo que cambia; un bioma de vanilla se copia con `baseBiome`                                                                                                                                                                                                                                                                                                                                                                                                              |
| `requires`  | no          | lista de ids de mod o espacios de nombres de pack | ninguno               | El archivo se omite a menos que estén presentes todos                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

Un bioma es una entrada de data pack en esta versión, escrita por ti bajo `worldgen/biome/`, y el terreno que hay debajo es el de los ajustes de ruido y no el del bioma, por lo que no hay `baseHeight` ni `heightVariation`: la forma del terreno viene de dónde coloca el clima al bioma, como ocurre con los del propio juego. Un `id` de 1.12.2 se lee y se ignora.

### Clima

*biomas*

| Clave         | Obligatorio | Valor          | Por defecto | Qué hace                                                                                                                                                                                                                             |
| ------------- | ----------- | -------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `temperature` | no          | decimal        | `0.5`       | Por debajo de 0.15 nieva, por encima de 1.0 hace calor de desierto                                                                                                                                                                   |
| `rainfall`    | no          | decimal, 0 a 1 | `0.5`       | Cuánta humedad hay                                                                                                                                                                                                                   |
| `rain`        | no          | booleano       | `true`      | Si hay clima en absoluto. `true`: lo hay. `false`: no lo hay                                                                                                                                                                         |
| `snow`        | no          | booleano       | `false`     | Si la lluvia cae como nieve. `true`: la nieve solo cae donde la temperatura es inferior a 0.15, y esto no cambia la temperatura, así que un bioma más cálido sigue lloviendo. `false`: la lluvia sigue siendo lluvia en todas partes |

### Suelo y colores

*biomas*

| Clave          | Obligatorio | Valor                 | Por defecto        | Qué hace                                                                                                                                       |
| -------------- | ----------- | --------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------- |
| `topBlock`     | no          | nombre de bloque      | hierba             | El bloque de la superficie                                                                                                                     |
| `fillerBlock`  | no          | nombre de bloque      | tierra             | Justo debajo de la superficie                                                                                                                  |
| `stoneBlock`   | no          | nombre de bloque      | piedra             | El grueso del suelo                                                                                                                            |
| `skyStone`     | no          | nombre de bloque      | el del mundo       | El bloque de la tierra del cielo en este bioma, en lugar del `skyStone` del mundo. Solo se usa cuando el `skyStone` del mundo nombra un bloque |
| `skyIslands`   | no          | número, de -1.0 a 1.0 | el del mundo       | Con cuánta facilidad se reúne en islas la tierra del cielo en este bioma, en lugar del `skyIslands` del mundo                                  |
| `skyThickness` | no          | número, de 0.0 a 8.0  | el del mundo       | Cuán sólidas son las islas del cielo en este bioma, en lugar del `skyThickness` del mundo                                                      |
| `waterColor`   | no          | color hexadecimal     | `FFFFFF`           | Tinte del agua                                                                                                                                 |
| `grassColor`   | no          | color hexadecimal     | según el clima     | Tinte de la hierba, en lugar del color que darían la temperatura y la lluvia                                                                   |
| `foliageColor` | no          | color hexadecimal     | según el clima     | Tinte de las hojas, del mismo modo                                                                                                             |
| `snowColor`    | no          | color hexadecimal     | el de la dimensión | Tinte de la nieve del suelo, por encima del `snowColor` de la dimensión                                                                        |

### Decoración y apariciones

*biomas*

| Clave               | Obligatorio | Valor                                                                                           | Por defecto         | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------------- | ----------- | ----------------------------------------------------------------------------------------------- | ------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `decoration`        | no          | objeto                                                                                          | el del bioma base   | Recuentos por chunk, que modifican lo que el bioma base ya coloca. Los nombres que lee son `trees`, `flowers`, `grass`, `deadbush`, `mushrooms`, `bigmushrooms`, `reeds`, `cacti`, `sand`, `gravel`, `clay` y `waterlily`, además de los interruptores `falls` (lagos y manantiales), `pumpkins`, `desertwells`, `ice` (pinchos y parches de hielo), `fossils` y `rocks` (rocas de bosque), donde cualquier valor superior a cero mantiene la tasa propia del bioma base y cero o menos elimina la característica, y `extratreechance`, un porcentaje de probabilidad de un árbol más, donde `0` también elimina el árbol extra que tira el bioma base. Un recuento sobre un tipo que el bioma base no coloca no añade nada; para eso escribe una entrada de worldgen. Cualquier otro nombre se anota en el registro y se ignora |
| `spawns`            | no          | lista de objetos                                                                                | la lista de vanilla | Véase más abajo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `keepDefaultSpawns` | no          | booleano                                                                                        | `false`             | `true`: conserva la lista de vanilla junto a la tuya. `false`: solo se usa la tuya                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `spawnChance`       | no          | decimal, menor que 1                                                                            | `0.1`               | Con qué probabilidad se coloca otra manada al crearse el terreno por primera vez. El juego sigue tirando mientras tenga éxito, así que 1 no se detiene nunca y llena el mundo hasta quedarse sin sitio. Cualquier valor igual o superior a 0.99 se rechaza y se usa 0.99                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `spawnRates`        | no          | objeto de `surfaceDay`, `surfaceNight`, `undergroundDay`, `undergroundNight` a un multiplicador | ninguno             | Con qué frecuencia aparecen aquí los mobs hostiles, en lugar de los ajustes globales. Véase más abajo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

Una entrada de aparición admite `entity` (obligatoria), `type` (`creature`, uno de `monster`, `creature`, `ambient` o `water`, con los guiones bajos de un nombre como `water_creature` opcionales), `weight` (`10`), `min` (`1`) y `max` (`min`).

`spawnRates` trata solo de los mobs hostiles, y de nada más. Admite cuatro claves y ninguna otra: `surfaceDay` y `surfaceNight` para donde se ve el cielo, `undergroundDay` y `undergroundNight` para donde no. Cada una es un multiplicador de la frecuencia con la que se permite aparecer a un mob hostil, `1` es la tasa normal, `0` los detiene por completo, por debajo de 1 se rechazan algunos intentos, y por encima de 1 se dejan pasar intentos que el juego habría rechazado, así que `2` es el doble. Una clave omitida significa que el bioma no decide, y se usa en su lugar el ajuste global para ese momento y lugar. Cualquier otra cosa escrita aquí no es una clave y se ignora, así que una tasa con el nombre de un tipo de criatura no hace nada en absoluto.

### Editar un bioma existente

*biomas*

Un archivo de bioma con el nombre de un bioma que ya existe, como `minecraft/biomes/plains.json` para `minecraft:plains`, no define un bioma nuevo. Cambia el que existe. Se puede editar cualquier bioma existente, incluido el de otro mod. Un archivo con el nombre de un bioma de `minecraft` o de un mod cargado que no existe se registra en el log y se ignora.

```json
{
  "spawns": [
    { "entity": "minecraft:ghast", "type": "monster", "weight": 5, "min": 1, "max": 2 }
  ],
  "decoration": { "trees": 0 }
}
```

| Clave        | Obligatorio | Valor            | Por defecto | Qué hace                                                                                                                                                                                                                                                 |
| ------------ | ----------- | ---------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `spawns`     | no          | lista de objetos | ninguno     | Entradas que se añaden a las listas de aparición del bioma. Lo que el bioma ya hace aparecer se mantiene, y `keepDefaultSpawns` no tiene efecto aquí. Una entrada va a la categoría de su propia entidad, diga lo que diga `type`                        |
| `decoration` | no          | objeto           | como estaba | Solo `trees` se aplica, y solo como `0`, que quita las características de árbol del bioma. Cualquier otro recuento no tiene forma en esta línea y se registra y se ignora. `pumpkins`, `desertwells`, `ice`, `fossils` y `rocks` son para un bioma nuevo |

Cualquier otra clave es para un bioma nuevo y se registra en el log y se ignora aquí.

### Dónde se genera

*biomas*

| Clave         | Obligatorio | Valor                                   | Por defecto | Qué hace                                                                                                                                                          |
| ------------- | ----------- | --------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `placement`   | no          | objeto                                  | ninguno     | Dónde se genera. Véase más abajo                                                                                                                                  |
| `villageType` | no          | `oak`, `sandstone`, `acacia` o `spruce` | ninguno     | De qué se construye una aldea que se levante aquí: la aldea de llanura, de desierto, de sabana o de taiga. Vacío construye la de llanura, como haría sin la clave |

| Clave         | Obligatorio | Valor                                      | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                               |
| ------------- | ----------- | ------------------------------------------ | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `climate`     | no          | `icy`, `cool`, `medium`, `warm` o `desert` | ninguno     | A qué franja climática se une, las mismas cinco por las que se reparten los biomas del propio Overworld. Si se omite, se deja con un `weight` de 0 o nombra un clima que no figura aquí, el bioma se registra pero nunca se coloca a menos que lo pida el `roles` de una plantilla, el `biome` de una dimensión o una franja de altura |
| `weight`      | no          | entero                                     | `10`        | Con qué frecuencia se elige frente a sus vecinos en esa franja                                                                                                                                                                                                                                                                         |
| `villages`    | no          | booleano                                   | `false`     | `true`: pueden generarse aldeas. `false`: no                                                                                                                                                                                                                                                                                           |
| `strongholds` | no          | booleano                                   | `false`     | `true`: pueden generarse fortalezas. `false`: no                                                                                                                                                                                                                                                                                       |
| `playerSpawn` | no          | booleano                                   | `false`     | `true`: el punto de aparición del mundo puede colocarse aquí. `false`: no                                                                                                                                                                                                                                                              |

### Franjas de altura

*biomas*

| Clave       | Obligatorio | Valor                     | Por defecto      | Qué hace                                                                                                                                                                                                                                                          |
| ----------- | ----------- | ------------------------- | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight` | no          | entero                    | ninguno          | La y más baja desde la que este bioma toma el control como bioma 3D. Establecer cualquiera de las dos alturas convierte el bioma en una franja: la columna conserva su propio bioma fuera de ella, y dentro cada celda de 4 por 4 por 4 del mundo informa de este |
| `maxHeight` | no          | entero                    | ninguno          | La y más alta de esa franja                                                                                                                                                                                                                                       |
| `replaces`  | no          | lista de nombres de bioma | todos los biomas | Restringe la franja a las columnas cuyo propio bioma figura aquí, de modo que una franja alpina pueda quedar sobre las montañas y nada más. El bioma propio de la columna es el de su superficie. Sin `minHeight` ni `maxHeight` no hace nada                     |

### Cráteres

*biomas*

```json
{
  "craters": { "chance": 0.1, "minRadius": 8, "maxRadius": 16, "depth": 6 }
}
```

Un objeto `craters` hunde cuencos redondos en el suelo allí donde esté este bioma, como la Luna está llena de cráteres. Sin él, el bioma no tiene ninguno. Los cráteres forman parte del terreno tal como se genera por primera vez, se colocan a partir de la semilla del mundo, y el terreno que ya existe conserva lo que tenía. Un cráter está entero o no está, nunca cortado por el límite de un chunk: si se forma uno cerca de una aldea se decide la primera vez que se genera cualquiera de sus chunks y se guarda en la partida, de modo que todos los chunks posteriores coinciden, también tras reiniciar. Funcionan en todas las dimensiones en las que aparece el bioma, sea una del mundo principal, del Nether, del End o plana, tanto en las dimensiones propias de un pack como en las de vanilla, y no necesitan ningún otro mod.

El bioma en el centro de un cráter decide si se forma y de qué tamaño es, así que un cráter cerca del borde del bioma se adentra un poco en el bioma vecino. El cuenco se excava desde la superficie del suelo hacia abajo, más hondo en el centro y subiendo de forma empinada hasta el borde, y después la pasada de superficie del terreno recorre el fondo, así que el fondo recibe la hierba, la arena o la piedra que el bioma coloca allí. Una dimensión plana no coloca ninguna, así que allí el fondo es la capa que hay debajo. Bajo el agua o la lava, el cuenco se llena de ese líquido. Un cráter nunca excava a través del último bloque sólido de una columna.

Un cráter nunca se forma a menos de 12 bloques de una aldea, sus edificios, las calles de la ciudad, las parcelas y los enlaces ferroviarios, incluidos los que aún tiene que colocar, ni de un [mapa de estructuras](07-generating-the-world.md#mapas-de-estructuras), de modo que se levantan sobre el terreno para el que se planearon.

| Clave       | Obligatorio | Valor              | Por defecto | Qué hace                                                                                             |
| ----------- | ----------- | ------------------ | ----------- | ---------------------------------------------------------------------------------------------------- |
| `chance`    | no          | decimal, `0` a `1` | `0.1`       | Con qué probabilidad cada chunk contiene el centro de un cráter. `0` desactiva los cráteres          |
| `minRadius` | no          | entero, `2` a `64` | `8`         | El radio mínimo de un cráter, en bloques                                                             |
| `maxRadius` | no          | entero, `2` a `64` | `16`        | El máximo, nunca por debajo de `minRadius`. Cada cráter elige su radio de forma uniforme entre ambos |
| `depth`     | no          | entero, `1` a `32` | `6`         | Cuántos bloques de profundidad tiene el centro del cuenco. Hacia el borde es menos hondo             |

### Temperatura según la altura

*biomas*

**Temperatura según la altura.** Un bioma se enfría a medida que sube, que es lo que pone nieve en las cimas de las montañas y detiene la lluvia por encima de una línea. Tres claves de `terrain` mueven esa curva, lo que importa en una dimensión cuyo suelo está muy por encima o por debajo de la altura que supone el juego. Si no se establecen, se mantiene la curva propia del juego, así que un pack que las deja en paz no cambia nada.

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

| Clave                          | Valor   | Por defecto | Qué hace                                                                                                                                                                        |
| ------------------------------ | ------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `biomeTemperatureCenterY`      | entero  | `80`        | La altura desde la que se mide la curva. A esa altura o por debajo, un bioma informa de su propia `temperature` sin tocar                                                       |
| `biomeTemperatureHeightFactor` | decimal | `-0.00125`  | Cuánto se mueve la temperatura por bloque por encima de esa altura, los 0.05 cada 40 bloques del propio juego. Negativo enfría con la altitud, positivo calienta                |
| `biomeTemperatureScaleMaxY`    | entero  | ninguno     | La altura en la que se detiene la curva, para que un mundo más alto que el del juego no siga enfriándose hasta su techo. Sin establecer, la curva llega hasta lo alto del mundo |

## Dimensiones

*el mundo*

`<namespace>/dimensions/*.json`

La ruta del archivo es el id de la dimensión, así que `mypack/dimensions/verdant.json` es `mypack:verdant`, que es lo que nombran un portal, una puerta, un archivo de reglas del juego y `/execute in`. En esta versión no hay id numérico, y un `id` o `suffix` de 1.12.2 se lee y se ignora.

Todas las claves, mostradas a la vez. Un archivo real escribe solo las que necesita.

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

### Nivel superior

*dimensiones*

| Clave        | Obligatorio | Valor                                             | Por defecto | Qué hace                                                                                                      |
| ------------ | ----------- | ------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------- |
| `inherits`   | no          | nombre de archivo                                 | ninguno     | Parte de otro archivo de dimensión y luego sobrescribe lo que cambia                                          |
| `gameRules`  | no          | objeto                                            | ninguno     | Reglas que se aplican solo aquí                                                                               |
| `darkDamage` | no          | objeto                                            | ninguno     | Daña a los jugadores que están en la oscuridad. Ver [Daño por oscuridad](#daño-por-oscuridad)                 |
| `portal`     | no          | objeto                                            | ninguno     | Un marco que abre esta dimensión. Véase [Abrir una dimensión con un marco](#abrir-una-dimensión-con-un-marco) |
| `skyEvents`  | no          | lista de objetos                                  | ninguno     | Estrellas fugaces y meteoritos. Véase [Eventos del cielo](#eventos-del-cielo)                                 |
| `requires`   | no          | lista de ids de mod o espacios de nombres de pack | ninguno     | El archivo se omite a menos que estén presentes todos                                                         |

Una dimensión es una entrada de data pack en esta versión: el tipo de dimensión y los ajustes de ruido se escriben por ti bajo el espacio de nombres del pack, de modo que a un cliente vanilla se le informa de ella al unirse y viaja allí como a cualquier otra. La dimensión conserva su propia carpeta de guardado dentro del mundo, con el nombre de su id, y se carga mientras alguien está en ella, o mientras un `forceload` mantiene un chunk.

### Dimensiones existentes

*dimensiones*

```json
{
  "sky": { "moon": { "texture": "mypack:textures/environment/pink_moon_phases.png" } },
  "weather": { "alwaysRain": true }
}
```

Un archivo en `minecraft/dimensions/overworld.json`, `the_nether.json` o `the_end.json`, o en el id de una dimensión que añade otro mod o un data pack, como `othermod/dimensions/caverns.json`, cambia esa dimensión en lugar de añadir una nueva. Cada clave que escribe el archivo se aplica allí, y cada clave que omite mantiene el comportamiento propio de la dimensión, así que sus datos de nivel y sus chunks quedan como están y una partida existente sigue cargando.

`terrain.type` cambia el generador: los chunks generados a partir de entonces salen de él, y `generatorOptions`, `structures` y el bloque `biomes` se aplican junto con él; sin `terrain.type` esas claves se omiten y el registro lo indica, ya que en esta versión los biomas de una dimensión forman parte de su generador. Las claves que guarda el tipo de dimensión, como `hasSkyLight` o `ambientLight`, se escriben en el tipo propio de la dimensión. Una dimensión de un mod que usa uno de los tipos compartidos del juego, o que escribe su tipo en línea, conserva su tipo tal cual, y el registro lo indica. La línea `dimensions.existing` del resumen lista cada archivo aplicado de esta forma.

Un `sun` o un `moon` que solo establece `texture` cambia la imagen en el cielo propio de la dimensión, y la luna mantiene sus fases. Establecer `bodies`, `stars`, `sun.size` o `moon.size` reemplaza todo el cielo por [el propio de RDPL](#el-renderizador-del-cielo).

### El bloque `terrain`

*dimensiones*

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

| Clave              | Obligatorio | Valor                                                | Por defecto        | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------ | ----------- | ---------------------------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`             | no          | `overworld`, `flat`, `void`, `nether`, `end`, `cave` | `overworld`        | Cuál de los generadores del juego la construye, con sus ajustes de ruido copiados y modificados por las claves siguientes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `minHeight`        | no          | entero, múltiplo de 16                               | el propio del tipo | El suelo de la dimensión. Más bajo que el del tipo crea un mundo profundo bajo el terreno, véase [El mundo profundo](#el-mundo-profundo)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `maxHeight`        | no          | entero, múltiplo de 16                               | el propio del tipo | El bloque por encima de su techo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `generatorOptions` | no          | objeto, texto o una lista                            | ninguno            | Para `overworld` y los demás, un objeto, o el texto de uno tal como lo escribía 1.12.2, con `seaLevel`, `useLavaOceans`, `oceanFluid` (cualquier id de fluido, como `minecraft:lava` o un fluido de un pack como `mypack:molten_ruby`, cuyo bloque es el relleno de océanos y ríos bajo el nivel del mar; tiene prioridad sobre `useLavaOceans`, y un fluido que no está cargado se anota en el registro y decide `useLavaOceans`), y `useCaves`, `useRavines`, `useDungeons`, `useLavaLakes`, `useStrongholds`, `useVillages`, `useMineShafts`, `useTemples`, `useMonuments` y `useMansions` en false para dejarlos fuera de esta dimensión, y las claves de forma del terreno `coordinateScale`, `heightScale`, `upperLimitScale`, `lowerLimitScale`, `mainNoiseScaleX`, `mainNoiseScaleY`, `mainNoiseScaleZ`, `depthNoiseScaleX`, `depthNoiseScaleZ`, `depthNoiseScaleExponent`, `baseSize`, `stretchY`, `biomeDepthWeight`, `biomeDepthOffset`, `biomeScaleWeight` y `biomeScaleOffset`, que dan forma a la tierra de esta dimensión como describen los ajustes del Overworld. Las claves de minerales, `<ore>Size`, `<ore>Count`, `<ore>MinHeight` y `<ore>MaxHeight` para coal, iron, gold, redstone, diamond, dirt, gravel, granite, diorite y andesite y `lapisSize`, `lapisCount`, `lapisCenterHeight` y `lapisSpread`, y `dungeonChance`, `lavaLakeChance`, `waterLakeChance` y `useWaterLakes` colocan los minerales, mazmorras y lagos de esta dimensión como describen los ajustes del Overworld, solo en esta dimensión; `biomeSize` y `riverSize` valen para todo el mundo y solo se leen de los ajustes del Overworld. Para `flat`, las capas, de abajo arriba, como `"minecraft:bedrock"`, `"59*minecraft:stone"`, `"3*minecraft:dirt"`, `"minecraft:grass_block"`, que es también el suelo por defecto, o el texto de superplano de 1.12.2, cuyo número de bioma establece el bioma y cuyos nombres `decoration`, `lava_lake` y de estructuras se leen como los lee el `generatorOptions` del Overworld |
| `structures`       | no          | booleano                                             | `true`             | `true`: se generan las estructuras de vanilla. `false`: no se generan                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `fillBlock`        | no          | id de bloque                                         | `minecraft:stone`  | Para `cave`, la roca de la que está hecho el mundo. Los minerales de vanilla solo reemplazan piedra, así que otro bloque no recibe ninguno                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `seaLevel`         | no          | entero, 0 a 255                                      | `32`               | Para `cave`, cada espacio abierto por debajo de este nivel es mar. `0` no deja mar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `seaFluid`         | no          | id de fluido                                         | `minecraft:water`  | Para `cave`, el fluido del que está hecho el mar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `dungeonAttempts`  | no          | entero, 0 o más                                      | `0`                | Para `cave`, cuántas veces por chunk se intenta un calabozo vanilla. La mayoría de intentos no encuentran sitio y no colocan nada; el Overworld intenta `8`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |

`cave` construye un mundo cerrado de 256 bloques de alto: el bedrock sella el suelo y el techo, cada uno de uno a cinco bloques de grosor al azar, y todo lo que hay entre ellos es `fillBlock`, abierto por las propias cuevas y túneles de RDPL. `generatorOptions` no hace nada con él, y en las versiones modernas de esta línea `minHeight` y `maxHeight` tampoco. Con `structures` en `true`, las minas atraviesan la roca.

### El bloque `biomes`

*dimensiones*

| Clave       | Obligatorio  | Valor                                                     | Por defecto        | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ----------- | ------------ | --------------------------------------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `source`    | no           | `inherit`, `single`, `list`                               | `inherit`          | `inherit` usa el mapa de biomas del propio Overworld sea cual sea el tipo de terreno, de modo que una dimensión `nether` o `end` recibe los biomas del Overworld sobre su propio suelo; `single` usa un solo bioma en todas partes, `list` reparte los biomas de `biomeList` por la dimensión con cualquier tipo de terreno, también `flat`, `nether` y `end`. En los demás casos una dimensión `flat` contiene un solo bioma, el de `single` o el de su texto de superplano                                                                 |
| `biome`     | con `single` | nombre de bioma                                           | `minecraft:plains` | Cuál es ese bioma                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `biomeList` | con `list`   | lista de nombres de bioma u objetos `{"biome", "weight"}` | ninguno            | Los únicos biomas que usa `list`. Cada región mide unos 256 bloques de ancho, con bordes redondeados e irregulares, y recibe al azar, según la semilla del mundo, uno de los biomas de la lista en proporción a su `weight` (10 para un nombre solo, como en una definición de bioma), así que con pesos iguales todos son más o menos igual de frecuentes; cualquiera puede lindar con cualquier otro. Un nombre que no es un bioma registrado se anota en el registro y se omite; si no queda ninguno, la dimensión usa `minecraft:plains` |

### El bloque `sky`

*dimensiones*

| Clave              | Obligatorio | Valor                        | Por defecto | Qué hace                                                                                                                                                                                                                                                                              |
| ------------------ | ----------- | ---------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hasSkyLight`      | no          | booleano                     | `true`      | `true`: le llega la luz del día. `false`: no le llega                                                                                                                                                                                                                                 |
| `surfaceWorld`     | no          | booleano                     | `true`      | `true`: los mapas y las brújulas se comportan como en el Overworld. `false`: no                                                                                                                                                                                                       |
| `respawn`          | no          | booleano                     | `true`      | `true`: los jugadores reaparecen aquí. `false`: no reaparecen                                                                                                                                                                                                                         |
| `respawnDimension` | no          | id de dimensión              | ninguno     | Dónde reaparecen en su lugar                                                                                                                                                                                                                                                          |
| `spawning`         | no          | booleano                     | `true`      | `true`: aparecen mobs. `false`: detiene toda aparición, spawners incluidos, diga lo que diga el grupo `spawning`                                                                                                                                                                      |
| `nether`           | no          | booleano                     | `false`     | `true`: se trata como el Nether para portales y techos. `false`: no                                                                                                                                                                                                                   |
| `beds`             | no          | booleano                     | `true`      | `true`: las camas funcionan como de costumbre. `false`: las camas explotan                                                                                                                                                                                                            |
| `waterVaporizes`   | no          | booleano                     | `false`     | `true`: el agua colocada se evapora: los cubos y dispensadores producen vapor en lugar de agua, el hielo roto o derretido no deja nada, y la lava fluye como en el Nether. El agua que ya está en el mundo o que genera el terreno permanece. `false`: el agua colocada no se evapora |
| `cloudHeight`      | no          | entero                       | `128`       | Dónde están las nubes. Un ajuste `cloudHeight` que nombre esta dimensión, o uno sin nombre, se impone a este                                                                                                                                                                          |
| `cloudColor`       | no          | color hexadecimal            | ninguno     | Tinte de las nubes                                                                                                                                                                                                                                                                    |
| `cloudSpeed`       | no          | decimal                      | `1.0`       | Con qué rapidez se desplazan las nubes. `0` las mantiene quietas, un valor negativo las invierte                                                                                                                                                                                      |
| `cloudLayers`      | no          | lista de objetos             | ninguno     | Varias capas de nubes. Véase [Niebla, luz, nubes y calor](#niebla-luz-nubes-y-calor)                                                                                                                                                                                                  |
| `groundLevel`      | no          | entero                       | `63`        | Nivel del mar, usado para el horizonte, para las búsquedas de aparición y para donde aterriza una llegada por una puerta o una caída sobre el vacío                                                                                                                                   |
| `movementFactor`   | no          | decimal                      | `1.0`       | Proporción de distancia respecto al Overworld. El Nether usa 8                                                                                                                                                                                                                        |
| `fogColor`         | no          | color hexadecimal o `sample` | ninguno     | Tinte de la niebla al mediodía. Se oscurece de noche como la niebla de vanilla. `sample` mezcla el cielo con el suelo que rodea al jugador                                                                                                                                            |
| `showFog`          | no          | booleano                     | `false`     | `true`: niebla espesa, como en el Nether. `false`: no hay niebla espesa                                                                                                                                                                                                               |
| `fogDensity`       | no          | decimal, 0 a 1               | `0.0`       | Cuán espesa es la niebla. `0` mantiene la distancia de vanilla, `1` la cierra hasta 8 bloques                                                                                                                                                                                         |
| `fogGroundWeight`  | no          | decimal, 0 a 1               | `0.5`       | Con `fogColor: sample`, cuánto cuenta el suelo frente al cielo                                                                                                                                                                                                                        |
| `skyColor`         | no          | color hexadecimal            | ninguno     | Tinte del cielo al mediodía. Se oscurece de noche y se vuelve gris con lluvia y tormenta como el cielo de vanilla                                                                                                                                                                     |
| `fixedTime`        | no          | int, ticks                   | ninguno     | Fija la hora del día                                                                                                                                                                                                                                                                  |
| `sunriseColors`    | no          | booleano                     | `true`      | `true`: el amanecer y el atardecer se tiñen. `false`: no se tiñen                                                                                                                                                                                                                     |
| `ambientLight`     | no          | decimal, 0 a 1               | `0.0`       | Luz mínima en todas partes                                                                                                                                                                                                                                                            |
| `darkness`         | no          | objeto                       | ninguno     | Quita el mínimo de luz para que los lugares sin iluminar queden negros. Véase [Oscuridad total](#oscuridad-total)                                                                                                                                                                     |
| `nightVisionColor` | no          | color hexadecimal            | ninguno     | Mientras el jugador tiene Visión nocturna, el cielo y la niebla toman este color, que se desvanece al acabarse el efecto. Se dibuja solo en el cliente                                                                                                                                |
| `nightVisionFog`   | no          | booleano                     | `true`      | `true`: `nightVisionColor` tiñe la niebla además del cielo. `false`: solo el cielo lo toma, y la niebla se aclara con Visión nocturna como en vanilla. Se dibuja solo en el cliente                                                                                                   |
| `lightSkyColor`    | no          | color hexadecimal            | ninguno     | Tinte de la luz del día sobre bloques y mobs                                                                                                                                                                                                                                          |
| `lightBlockColor`  | no          | color hexadecimal            | ninguno     | Tinte de la luz de las antorchas y otras luces de bloque                                                                                                                                                                                                                              |
| `skyFactor`        | no          | decimal, 0 a 1               | `1.0`       | Cuán brillante parece la luz del día. Se dibuja solo en el cliente, así que la aparición de mobs no cambia                                                                                                                                                                            |
| `starBrightness`   | no          | decimal, 0 a 1               | ninguno     | Cuán brillantes son las estrellas                                                                                                                                                                                                                                                     |
| `sunBrightness`    | no          | decimal, 0 a 1               | `1.0`       | Cuán brillante se dibuja el sol                                                                                                                                                                                                                                                       |
| `moonBrightness`   | no          | decimal, 0 a 1               | `1.0`       | Cuán brillante se dibuja la luna, y con `bodies` todos los cuerpos que no definen su propio `brightness`                                                                                                                                                                              |
| `heat`             | no          | objeto                       | ninguno     | Un espejismo de calor sobre la vista. Véase [Niebla, luz, nubes y calor](#niebla-luz-nubes-y-calor)                                                                                                                                                                                   |
| `renderSky`        | no          | booleano                     | `true`      | `true`: se dibujan el cielo, el sol, la luna y las estrellas. `false`: nada los dibuja, y queda el color de la niebla                                                                                                                                                                 |
| `renderClouds`     | no          | booleano                     | `true`      | `true`: se dibujan nubes. `false`: no se dibujan nubes                                                                                                                                                                                                                                |
| `renderWeather`    | no          | booleano                     | `true`      | `true`: se dibujan lluvia y nieve. `false`: no se dibuja lluvia ni nieve                                                                                                                                                                                                              |
| `sun`              | no          | objeto                       | ninguno     | Tu propio sol. Véase [El renderizador del cielo](#el-renderizador-del-cielo)                                                                                                                                                                                                          |
| `bodies`           | no          | lista de objetos             | ninguno     | Planetas y lunas colgados en el cielo. Véase [El renderizador del cielo](#el-renderizador-del-cielo)                                                                                                                                                                                  |
| `stars`            | no          | objeto                       | ninguno     | Tu propio campo de estrellas. Véase [El renderizador del cielo](#el-renderizador-del-cielo)                                                                                                                                                                                           |

### El renderizador del cielo

*dimensiones*

Establecer cualquiera de `sun`, `moon`, `bodies` o `stars` cambia el cielo de vanilla por el propio de RDPL, que dibuja la misma bóveda, el mismo resplandor del amanecer y el mismo vacío que vanilla pero toma el sol, los demás cuerpos y las estrellas del pack. Se dibuja solo en el cliente, y un servidor dedicado nunca lo carga. `renderSky: false` sigue imponiéndose y no dibuja nada, y `renderClouds: false` es como se consigue un cielo sin nubes.

Sin `bodies` se conservan la luna de vanilla y sus fases. Con `bodies`, la lista es todo lo que hay además del sol, así que una lista vacía es un cielo sin luna.

```json
{
  "sky": {
    "sun": { "color": "#FFB070", "auraColor": "#FF7A30" }
  }
}
```

`sun.color` tiñe el sol y `sun.auraColor` extiende a su alrededor un resplandor suave, una bruma solar. Ambos se atenúan con la lluvia y con `sunBrightness`, igual que el sol. Funcionan tanto en el cielo de vanilla de una [dimensión existente](#dimensiones-existentes) como en el propio de RDPL, y una [ventana de tiempo](#el-bloque-time) puede cambiarlos durante parte del día. Un cuerpo pensado como estrella recibe el mismo resplandor y las mismas líneas que el sol.

```json
{
  "sky": {
    "sun": { "tilt": 10, "roll": 20, "spin": 6, "flip": "horizontal" },
    "bodies": [
      { "texture": "mypack:textures/sky/planet.png", "angle": 60, "tilt": 20, "roll": 30, "spin": -12, "flip": "vertical" },
      { "texture": "mypack:textures/sky/station.png", "angle": 120, "tilt": -10, "gate": "research_mars" }
    ]
  }
}
```

`tilt`, `roll` y `spin` giran el sol, la luna y los cuerpos. `tilt` aparta el sol o la luna de su trayectoria igual que `bodies[].tilt` hace con un cuerpo. `roll` gira la imagen sobre su propio centro y `spin` la sigue girando, de modo que la imagen recorre su trayectoria con ese ángulo. `spin` cuenta ticks de juego, 20 por segundo, así que dormir y `/time` no lo hacen saltar. Las estrellas siguen ocultas tras una imagen girada. Las claves de la luna se ignoran cuando se da `bodies`.

Un cuerpo puede esperar a la investigación. Asígnale `gate`, el nombre de una [puerta](#puertas), y se mantiene fuera del cielo del jugador hasta que esa puerta esté abierta para él. La puerta no necesita `dimension`. Una lista que da un entorno reemplaza la lista de la dimensión, con sus puertas y todo.

| Clave                  | Obligatorio | Valor                            | Por defecto        | Qué hace                                                                                                                                                                                                                                                                                                                                            |
| ---------------------- | ----------- | -------------------------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `sun.texture`          | no          | ruta de textura                  | el sol de vanilla  | La imagen del sol                                                                                                                                                                                                                                                                                                                                   |
| `sun.size`             | no          | decimal                          | `30`               | La mitad del ancho del sol a una distancia de 100. `0` lo oculta                                                                                                                                                                                                                                                                                    |
| `sun.color`            | no          | color hexadecimal                | blanco             | Tinte del sol                                                                                                                                                                                                                                                                                                                                       |
| `sun.gate`             | no          | nombre de puerta                 | ninguno            | Oculta el sol a cada jugador hasta que esta puerta esté abierta para él. Un nombre que ninguna puerta tiene muestra el sol y registra un error                                                                                                                                                                                                      |
| `sun.auraColor`        | no          | color hexadecimal                | ninguno            | Color del resplandor alrededor del sol. Sin él no hay resplandor                                                                                                                                                                                                                                                                                    |
| `sun.auraSize`         | no          | decimal                          | `1.5`              | Radio del resplandor como múltiplo de la mitad del ancho del sol, así que `8` lo hace ocho veces más ancho que el sol. `0` oculta el resplandor                                                                                                                                                                                                     |
| `sun.auraHorizon`      | no          | decimal, grados                  | `0`                | `0` mantiene el resplandor a plena fuerza todo el día. Por encima de `0` se atenúa con la altura del sol: pleno en el horizonte, desaparece a ese número de grados sobre él                                                                                                                                                                         |
| `sun.lineCount`        | no          | entero, 0 a 64                   | `0`                | Número de líneas finas que irradian del sol, repartidas de forma uniforme desde los puntos medios de sus bordes. Con `8` sale una línea de cada esquina y de cada punto medio de borde. `0` no dibuja ninguna                                                                                                                                       |
| `sun.lineStart`        | no          | decimal, 0 a 1000                | `0.25`             | Dónde empiezan las líneas, como múltiplo de `sun.size`, medido hasta el borde del cuadrado. `0.25` es el borde visible de la textura del sol de vanilla, `1` el borde completo del cuadrado de la textura                                                                                                                                           |
| `sun.lineLength`       | no          | decimal, 0 a 1000                | `3`                | Hasta dónde llega cada línea más allá de su inicio, como múltiplo de `sun.size`. La línea se desvanece hasta desaparecer en su extremo. Las líneas siguen la inclinación y el giro del sol y se desvanecen con la lluvia, pero no en el horizonte, así que las líneas largas pueden asomar sobre el horizonte mientras el sol está justo por debajo |
| `sun.lineWidth`        | no          | decimal, 0 a 10                  | `0.02`             | Ancho total de la línea como fracción de `sun.size`                                                                                                                                                                                                                                                                                                 |
| `sun.lineColor`        | no          | color hexadecimal                | `#40C0C0C0`        | Color de las líneas. Con 8 dígitos es ARGB y con 6 dígitos es totalmente opaco. El alfa fija la intensidad al inicio de la línea                                                                                                                                                                                                                    |
| `sun.tilt`             | no          | decimal, grados                  | `0`                | Cuánto se aparta el sol de su recorrido, hacia el norte o el sur, como `bodies[].tilt` en un cuerpo                                                                                                                                                                                                                                                 |
| `sun.roll`             | no          | decimal, grados                  | `0`                | Gira la imagen del sol alrededor de su propio centro, en el sentido de las agujas del reloj                                                                                                                                                                                                                                                         |
| `sun.spin`             | no          | decimal, grados por segundo      | `0`                | Sigue girando la imagen, se suma a `roll`. Un valor negativo la gira al revés                                                                                                                                                                                                                                                                       |
| `sun.flip`             | no          | `horizontal`, `vertical`, `both` | ninguno            | Refleja la imagen de izquierda a derecha, de arriba abajo o ambas. Da igual mayúsculas o minúsculas. Un valor desconocido se anota en el registro y no refleja nada                                                                                                                                                                                 |
| `moon.texture`         | no          | ruta de textura                  | la luna de vanilla | Una hoja con las ocho fases de la luna, cuatro a lo ancho y dos a lo alto. Sin ella se dibuja la luna de vanilla                                                                                                                                                                                                                                    |
| `moon.size`            | no          | decimal                          | `20`               | La mitad del ancho de la luna a una distancia de 100. `0` la oculta. Con `bodies` no se usa                                                                                                                                                                                                                                                         |
| `moon.tilt`            | no          | decimal, grados                  | `0`                | Cuánto se aparta la luna de vanilla de su recorrido, como `sun.tilt`. Se omite con `bodies`                                                                                                                                                                                                                                                         |
| `moon.roll`            | no          | decimal, grados                  | `0`                | Gira la imagen de la luna alrededor de su propio centro, en el sentido de las agujas del reloj. Se omite con `bodies`                                                                                                                                                                                                                               |
| `moon.spin`            | no          | decimal, grados por segundo      | `0`                | Sigue girando la imagen de la luna, como `sun.spin`. Se omite con `bodies`                                                                                                                                                                                                                                                                          |
| `moon.flip`            | no          | `horizontal`, `vertical`, `both` | ninguno            | Refleja la imagen de izquierda a derecha, de arriba abajo o ambas. Da igual mayúsculas o minúsculas. Un valor desconocido se anota en el registro y no refleja nada. Se omite con `bodies`                                                                                                                                                          |
| `bodies[].texture`     | sí          | ruta de textura                  |                    | La imagen del cuerpo                                                                                                                                                                                                                                                                                                                                |
| `bodies[].size`        | no          | decimal                          | `20`               | La mitad de su ancho a una distancia de 100. La luna de vanilla es `20`                                                                                                                                                                                                                                                                             |
| `bodies[].angle`       | no          | decimal, grados                  | `180`              | Cuánto se adelanta a lo largo de la trayectoria del sol, por detrás de este. `180` es donde está la luna de vanilla. Con `followsTime` en `false` se mide desde justo encima, así que `0` es el cenit y `90` el horizonte                                                                                                                           |
| `bodies[].tilt`        | no          | decimal, grados                  | `0`                | Cuánto se aparta de la trayectoria del sol, al norte o al sur                                                                                                                                                                                                                                                                                       |
| `bodies[].followsTime` | no          | booleano                         | `true`             | `true`: gira con el sol. `false`: queda quieto en el cielo en lugar de hacerlo                                                                                                                                                                                                                                                                      |
| `bodies[].gate`        | no          | nombre de puerta                 | ninguno            | Oculta el cuerpo a cada jugador hasta que esta puerta esté abierta para él. Un nombre que ninguna puerta tiene muestra el cuerpo y registra un error                                                                                                                                                                                                |
| `bodies[].roll`        | no          | decimal, grados                  | `0`                | Gira su imagen alrededor de su propio centro, en el sentido de las agujas del reloj. Un anillo de `body` se queda como está                                                                                                                                                                                                                         |
| `bodies[].spin`        | no          | decimal, grados por segundo      | `0`                | Sigue girando la imagen, se suma a `roll`. Un valor negativo la gira al revés                                                                                                                                                                                                                                                                       |
| `bodies[].flip`        | no          | `horizontal`, `vertical`, `both` | ninguno            | Refleja la imagen de izquierda a derecha, de arriba abajo o ambas. Da igual mayúsculas o minúsculas. Un valor desconocido se anota en el registro y no refleja nada                                                                                                                                                                                 |
| `bodies[].brightness`  | no          | decimal, 0 a 1                   | `moonBrightness`   | Qué brillo tiene este cuerpo al dibujarse, en lugar de `moonBrightness` y no multiplicado por él. Si se omite, el cuerpo usa `moonBrightness`                                                                                                                                                                                                       |
| `bodies[].auraColor`   | no          | color hexadecimal                | ninguno            | Color de un resplandor alrededor del cuerpo, como [`sun.auraColor`](#el-renderizador-del-cielo). Sin él no hay resplandor                                                                                                                                                                                                                           |
| `bodies[].auraSize`    | no          | decimal                          | `1.5`              | Radio del resplandor como múltiplo de `bodies[].size`, como `sun.auraSize`. `0` lo oculta. Sin `bodies[].auraColor` no tiene efecto                                                                                                                                                                                                                 |
| `bodies[].auraHorizon` | no          | decimal, grados                  | `0`                | Si se indica, el resplandor se atenúa con la altura del cuerpo, como `sun.auraHorizon`. `0` mantiene el resplandor constante                                                                                                                                                                                                                        |
| `bodies[].lineCount`   | no          | entero, 0 a 64                   | `0`                | Número de líneas finas que irradian del cuerpo, como `sun.lineCount`. `0` no dibuja ninguna                                                                                                                                                                                                                                                         |
| `bodies[].lineStart`   | no          | decimal, 0 a 1000                | `0.25`             | Dónde empiezan las líneas, como múltiplo de `bodies[].size`, como `sun.lineStart`                                                                                                                                                                                                                                                                   |
| `bodies[].lineLength`  | no          | decimal, 0 a 1000                | `3`                | Hasta dónde llega cada línea más allá de su inicio, como múltiplo de `bodies[].size`, como `sun.lineLength`. La línea se desvanece hasta desaparecer en su extremo                                                                                                                                                                                  |
| `bodies[].lineWidth`   | no          | decimal, 0 a 10                  | `0.02`             | Ancho total de la línea como fracción de `bodies[].size`, como `sun.lineWidth`                                                                                                                                                                                                                                                                      |
| `bodies[].lineColor`   | no          | color hexadecimal                | `#40C0C0C0`        | Color de las líneas, como `sun.lineColor`. Con 8 dígitos es ARGB y con 6 dígitos es totalmente opaco                                                                                                                                                                                                                                                |
| `stars.count`          | no          | entero                           | `1500`             | Cuántas estrellas                                                                                                                                                                                                                                                                                                                                   |
| `stars.size`           | no          | decimal                          | `0.15`             | La estrella más pequeña; la mayor es dos tercios más grande                                                                                                                                                                                                                                                                                         |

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

`fogColor: "sample"` lee una vez por segundo los bloques superiores de un cuadrado de 33 por 33 bloques alrededor del jugador, ilumina sus colores de mapa según la hora del día y los mezcla con el color del cielo. La niebla se va acercando a cada nueva muestra. `fogDensity` funciona con un color de niebla muestreado, uno fijo o ninguno. Bajo el agua, en la lava y mientras se está cegado se mantiene la niebla de vanilla.

`lightSkyColor` y `lightBlockColor` tiñen el mapa de luz, de modo que todo bloque iluminado y todo mob toma el tinte. `skyFactor` escala cuán brillante parece la luz del día, mientras que el nivel de luz que cuenta el servidor para la aparición de mobs y los cultivos sigue igual.

Sin `cloudLayers`, `cloudSpeed` cambia la velocidad de la única capa de vanilla en `cloudHeight`. Con `cloudLayers`, cada entrada es una capa propia, y `cloudHeight`, `cloudSpeed` y `cloudColor` completan lo que omite una entrada. `renderClouds: false` sigue sin dibujar ninguna.

`sunBrightness` y `moonBrightness` atenúan el sol y la luna además del desvanecimiento por lluvia de vanilla, tanto en el cielo de vanilla como en el tuyo de [El renderizador del cielo](#el-renderizador-del-cielo).

`fogDimsSky` permite que la niebla espesa oculte el cielo. El sol, la luna, los cuerpos y las estrellas de [tu propio cielo](#el-renderizador-del-cielo), el [skybox y la aurora](#skybox-aurora-y-arcoíris) se desvanecen según `fogDimsSky` multiplicado por la densidad de niebla vigente, incluida la de una [ventana horaria](#el-bloque-time), y el skybox adopta el color de la niebla al desvanecerse. El arcoíris no se desvanece con ella.

`heat` extiende un espejismo ondulante sobre la vista mientras el jugador está en un bioma al menos tan cálido como `minTemperature`. Un desierto es 2.0 y las llanuras 0.8. El espejismo aparece y desaparece poco a poco en unos segundos y se mantiene apagado bajo el agua. Necesita compatibilidad con shaders de la tarjeta gráfica y se mantiene apagado mientras haya otro shader de pantalla completa activo, como una vista de espectador.

`mode` decide dónde se aplica el espejismo. `screen` deforma una franja fija en la parte inferior de la pantalla, mire donde mire el jugador. `world` sigue el terreno: lo que queda a menos de `startDistance` bloques se mantiene nítido, el espejismo va creciendo hacia el borde lejano de la distancia de renderizado, donde se cierra la niebla, y el cielo nunca se ve afectado, tanto si el jugador mira hacia abajo, al frente o hacia arriba.

| Clave                  | Obligatorio | Valor             | Por defecto   | Qué hace                                                                                                                |
| ---------------------- | ----------- | ----------------- | ------------- | ----------------------------------------------------------------------------------------------------------------------- |
| `cloudLayers[].height` | no          | decimal           | `cloudHeight` | Dónde está la capa                                                                                                      |
| `cloudLayers[].speed`  | no          | decimal           | `cloudSpeed`  | Con qué rapidez se desplaza. `0` la mantiene quieta, un valor negativo la invierte                                      |
| `cloudLayers[].color`  | no          | color hexadecimal | `cloudColor`  | Su tinte                                                                                                                |
| `heat.strength`        | no          | decimal, 0 a 1    | `0.1`         | Cuán fuerte es el espejismo                                                                                             |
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

| Clave                | Obligatorio | Valor                          | Por defecto                      | Qué hace                                                                               |
| -------------------- | ----------- | ------------------------------ | -------------------------------- | -------------------------------------------------------------------------------------- |
| `darkness.mode`      | no          | cadena                         | `full`                           | `full`, `block` o `moon`, como se explica arriba                                       |
| `darkness.moonLight` | no          | lista de 5 decimales, de 0 a 1 | `[0.0, 0.075, 0.15, 0.225, 0.3]` | En el modo `moon`, la luz nocturna del cielo con el 0, 25, 50, 75 y 100 % de luna      |
| `darkness.grayNight` | no          | booleano                       | `false`                          | `true`: luz nocturna del cielo gris en los modos `block` y `moon`. `false`: no es gris |
| `darkness.endGlow`   | no          | booleano                       | `true`                           | `true`: en el End conserva el resplandor uniforme; `false` lo quita                    |
| `darkness.gamma`     | no          | decimal, de 0 a 1              | ninguno                          | Fija el ajuste de brillo en esta dimensión                                             |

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
    "birchTint": "#C0D060"
  }
}
```

`birchTint` multiplica por separado el color de las hojas de abedul. Si falta, las hojas de abedul usan `foliageTint` como las demás hojas.

`grassTint` multiplica el color de la hierba, la hierba alta, los helechos y la caña de azúcar, y `foliageTint` el de las hojas y las enredaderas. El color propio del bioma sigue viéndose, y ambas claves funcionan dentro del `sky` de un entorno, que es como una estación cambia las plantas. Los objetos en la mano y en los menús conservan sus colores.

`snowColor` tiñe las capas de nieve y los bloques de nieve del suelo. El `snowColor` propio de un bioma tiene prioridad sobre el de la dimensión, y los colores se funden en los bordes entre biomas como lo hace la hierba.

`waterFogColor` y `lavaFogColor` sustituyen el color de la niebla que ve la cámara bajo el agua o dentro de la lava. La noche, la profundidad y la visión nocturna lo siguen oscureciendo o aclarando como hacen con el color de vanilla.

En esta versión, `waterFogColor` sustituye en toda la dimensión el `water_fog_color` que cada bioma lleva en sus `effects`. Si la clave no está puesta, el `water_fog_color` de un JSON de bioma de vanilla funciona como siempre.

`starColor` tiñe las estrellas, tanto en el cielo de vanilla como en el tuyo de [El renderizador del cielo](#el-renderizador-del-cielo). `starTwinkle` las hace titilar: las estrellas se reparten en ocho grupos que se apagan y se avivan cada uno a su ritmo, y el valor indica cuánto se apagan; con `1` un grupo desaparece del todo en su punto más bajo.

`lightningColor` tiñe los rayos.

| Clave            | Obligatorio | Valor                              | Por defecto   | Qué hace                                                                                                        |
| ---------------- | ----------- | ---------------------------------- | ------------- | --------------------------------------------------------------------------------------------------------------- |
| `snowColor`      | no          | color hexadecimal                  | blanco        | Tinte de las capas y los bloques de nieve                                                                       |
| `waterFogColor`  | no          | color hexadecimal                  | el del bioma  | Color de la niebla bajo el agua                                                                                 |
| `lavaFogColor`   | no          | color hexadecimal                  | `991A00`      | Color de la niebla en la lava                                                                                   |
| `starColor`      | no          | color hexadecimal                  | blanco        | Tinte de las estrellas                                                                                          |
| `starTwinkle`    | no          | decimal, 0 a 1                     | `0.0`         | Cuánto se apagan las estrellas al titilar. `0` las deja fijas                                                   |
| `grassTint`      | no          | color hexadecimal                  | blanco        | Multiplica el color de la hierba, la hierba alta, los helechos y la caña de azúcar                              |
| `foliageTint`    | no          | color hexadecimal                  | blanco        | Multiplica el color de las hojas y las enredaderas                                                              |
| `birchTint`      | no          | color hexadecimal                  | `foliageTint` | Multiplica el color de las hojas de abedul                                                                      |
| `tintMode`       | no          | `multiply`, `overlay` o `absolute` | `multiply`    | Cómo se combinan los tres tintes de la planta con su propio color: multiplicados, superpuestos o sustituyéndolo |
| `lightningColor` | no          | color hexadecimal                  | `737380`      | Tinte de los rayos                                                                                              |

### Skybox, aurora y arcoíris

*dimensiones*

Estas claves también van en el bloque `sky`, y también se dibujan solo en el cliente.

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

`skybox` pinta tus propias imágenes en el cielo, detrás del resplandor del amanecer, el sol, la luna y las estrellas. Indica las seis caras de un cubo como rutas de textura completas, dispuestas como el cubo desplegado: `up` toca el borde superior de `north`, `down` su borde inferior, `west` queda a su izquierda y `east` a su derecha, con `south` después de `east`. O bien indica solo `panorama`, una imagen 2:1 que envuelve todo el cielo: su borde izquierdo mira al norte y recorre el cielo en el sentido de las agujas del reloj por el este, el sur y el oeste; su fila superior queda justo encima y la inferior justo debajo. Una skybox a la que le falta una cara y no tiene panorama se omite, con un error en el registro.

`aurora` cuelga cortinas luminosas bajas sobre el cielo del norte durante la noche. Ondean despacio, aparecen al ponerse el sol y desaparecen de día y con lluvia. `color` es el color de su base y `topColor` aquel en el que se desvanecen arriba.

`rainbow` muestra un arcoíris frente al sol cuando la lluvia para de día. Se desvanece en los dos minutos siguientes al final de la lluvia, y un nuevo chaparrón lo borra.

El skybox, la aurora y el arcoíris pueden esperar a la investigación, igual que un [cuerpo](#el-renderizador-del-cielo). Asígnales `gate`, el nombre de una [puerta](#puertas), y solo se muestran cuando esa puerta esté abierta para el jugador. Para el arcoíris, escribe un objeto en lugar de `true`.

```json
{
  "sky": {
    "aurora": { "gate": "research_aurora" },
    "rainbow": { "gate": "research_rainbow" }
  }
}
```

Ninguna clave de vanilla da a una dimensión sus propias imágenes de cielo, una aurora o un arcoíris, así que estas claves funcionan igual en todas las versiones.

`skybox.yaw` gira el skybox en el sentido de las agujas del reloj visto desde arriba, `skybox.pitch` lo inclina sobre el eje este-oeste y `skybox.roll` sobre el eje norte-sur, y `skybox.spin` lo sigue girando sobre su propio polo, después de `pitch` y `roll`, en grados por segundo de tiempo de juego; un valor positivo lo gira en el sentido de las agujas del reloj visto desde arriba, como `yaw`. Con `skybox.followsTime` en `true`, gira durante el día junto con las estrellas. `aurora.yaw` gira las cortinas en el sentido de las agujas del reloj visto desde arriba. El arcoíris, el resplandor del amanecer y las estrellas no giran.

```json
{
  "sky": {
    "skybox": { "panorama": "mypack:textures/sky/panorama.png" }
  }
}
```

| Clave                | Obligatorio | Valor                            | Por defecto | Qué hace                                                                                                                                                                                                            |
| -------------------- | ----------- | -------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skybox.<face>`      | no          | ruta de textura                  | ninguno     | Una cara del cubo: `up`, `down`, `north`, `east`, `south` o `west`. Hacen falta las seis                                                                                                                            |
| `skybox.panorama`    | no          | ruta de textura                  | ninguno     | Una imagen que envuelve todo el cielo, en lugar de las caras                                                                                                                                                        |
| `skybox.yaw`         | no          | decimal, grados                  | `0`         | Gira el skybox en el sentido de las agujas del reloj visto desde arriba                                                                                                                                             |
| `skybox.pitch`       | no          | decimal, grados                  | `0`         | Inclina el skybox sobre el eje este-oeste                                                                                                                                                                           |
| `skybox.roll`        | no          | decimal, grados                  | `0`         | Inclina el skybox sobre el eje norte-sur                                                                                                                                                                            |
| `skybox.spin`        | no          | decimal, grados por segundo      | `0`         | Sigue girando el skybox sobre su propio polo, después de `pitch` y `roll`, en grados por segundo de tiempo de juego; un valor positivo lo gira en el sentido de las agujas del reloj visto desde arriba, como `yaw` |
| `skybox.flip`        | no          | `horizontal`, `vertical`, `both` | ninguno     | Refleja cada cara o el panorama de izquierda a derecha, de arriba abajo o ambas. Da igual mayúsculas o minúsculas. Un valor desconocido se anota en el registro y no refleja nada                                   |
| `skybox.followsTime` | no          | booleano                         | `false`     | `true`: el skybox gira a lo largo del día junto con las estrellas. `false`: no lo hace                                                                                                                              |
| `aurora.color`       | no          | color hexadecimal                | `40FF90`    | Color en la base de las cortinas                                                                                                                                                                                    |
| `aurora.topColor`    | no          | color hexadecimal                | `8040FF`    | Color arriba, donde las cortinas se desvanecen                                                                                                                                                                      |
| `aurora.yaw`         | no          | decimal, grados                  | `0`         | Gira las cortinas en el sentido de las agujas del reloj visto desde arriba. `0` es el norte                                                                                                                         |
| `rainbow`            | no          | booleano u objeto                | `false`     | `true` u objeto: muestra un arcoíris después de la lluvia. `false`: no hay arcoíris                                                                                                                                 |
| `skybox.gate`        | no          | nombre de puerta                 | ninguno     | Oculta el skybox a cada jugador hasta que esta puerta esté abierta para él. Un nombre que ninguna puerta tiene lo muestra y registra un error                                                                       |
| `aurora.gate`        | no          | nombre de puerta                 | ninguno     | Lo mismo para la aurora                                                                                                                                                                                             |
| `rainbow.gate`       | no          | nombre de puerta                 | ninguno     | Lo mismo para el arcoíris                                                                                                                                                                                           |

### El bloque `physics`

*dimensiones*

| Clave          | Obligatorio | Valor                | Por defecto       | Qué hace                                                                         |
| -------------- | ----------- | -------------------- | ----------------- | -------------------------------------------------------------------------------- |
| `gravity`      | no          | decimal, mayor que 0 | `1.0`             | Aceleración de caída aquí, como multiplicador de vanilla. `0.17` es como la Luna |
| `fallDamage`   | no          | decimal, mayor que 0 | `1.0`             | Daño por caída aquí, como multiplicador                                          |
| `arrowGravity` | no          | decimal, mayor que 0 | sigue a `gravity` | Con qué rapidez caen aquí las flechas, como multiplicador                        |

Son los mismos multiplicadores que las claves de plantilla de mundo `worldGravity` y `worldFallDamage`, establecidos en la dimensión. La línea `dimension=value` de una plantilla de mundo para esta dimensión sigue imponiéndose; un valor de plantilla de mundo sin nombre cubre solo las dimensiones que no establecen nada propio.

### Daño por oscuridad

*dimensiones*

```json
{
  "darkDamage": { "damage": 2.0, "interval": 100, "brightness": 0.05 }
}
```

Un jugador que está donde la luz es igual o menor que `brightness` recibe `damage` cada `interval` ticks. Los jugadores en modo creativo o espectador quedan a salvo, y también todos cuando el mod Grue está instalado. Entonces Grue caza en la oscuridad en su lugar; añade el id de la dimensión a la lista blanca de dimensiones de Grue. `brightness` es la luz en la que está el jugador, de 0 a 1: con `ambientLight` en `0`, `0.05` equivale a un nivel de luz 2 o menos. El daño ignora la armadura, y solo el servidor lo calcula, así que también afecta a los jugadores sin el mod.

| Clave                    | Obligatorio | Valor                                  | Por defecto | Qué hace                                                                                                                                                                                |
| ------------------------ | ----------- | -------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `darkDamage.damage`      | no          | decimal, mayor que 0                   | `2.0`       | Salud que se quita por golpe. `2.0` es un corazón                                                                                                                                       |
| `darkDamage.interval`    | no          | entero, ticks, 1 o más                 | `100`       | Ticks entre golpes. `100` son 5 segundos                                                                                                                                                |
| `darkDamage.brightness`  | no          | decimal, 0 a 1                         | `0.05`      | Golpea con esta luz o más oscuro                                                                                                                                                        |
| `darkDamage.immunity`    | no          | nombre de poción                       | ninguno     | Un jugador con este efecto no recibe daño por oscuridad. Igual que [exposición](05-creatures-and-hazards.md#exposiciones) `immunity`                                                    |
| `darkDamage.immuneItems` | no          | lista de nombres de ítem               | ninguno     | Un jugador que lleve o sostenga cualquiera de estos ítems (ranuras de armadura, ambas manos y ranuras de Curios) no recibe daño por oscuridad. Un nombre también puede ser `#tag` o `*` |
| `darkDamage.immuneTeams` | no          | lista de nombres de equipo de marcador | ninguno     | Los miembros de estos equipos no reciben daño por oscuridad                                                                                                                             |

### Eventos del cielo

*dimensiones*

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

Una estrella puede llevar luz con `lightBlock`, como en `{ "type": "star", "item": "mypack:fallen_star", "lightBlock": "mypack:star_light" }`: unas dos veces por segundo, mientras una estrella caída de este evento esté en el suelo o cayendo en la dimensión, ese bloque se pone en la celda de aire donde está, y se quita en cuanto la estrella se mueve o se recoge. Haz de `lightBlock` un bloque invisible con un nivel de `light` y sin colisión (`opaque` y `fullCube` en false, `lightOpacity` 0, `bounds` pequeños). El juego recuerda las celdas iluminadas solo mientras está en marcha, así que tras un reinicio un bloque de luz sobrante se queda hasta que algo lo quite; dale al bloque un `randomTick` (una clave de bloque) que lo convierta en `minecraft:air` (por ejemplo con `chance` `0.5`) para que desaparezca solo. Un meteorito no necesita esta clave, porque su `block` que cae puede ser un bloque con nivel de `light`.

`afterVisit` cambia la probabilidad una vez que cualquier jugador ha estado en la dimensión nombrada, en cualquier momento desde el comienzo del mundo: la dimensión es un nombre o id como en las listas `dimensions`, y su `chance` admite las mismas dos formas que la del evento (un número, o `day` y `night`); si se omite, queda la del evento. Hasta entonces vale la `chance` propia del evento.

Cada minuto, cada jugador tiene una `chance` de ver caer una estrella: aparece un ítem del tipo `item` a entre 16 y 48 bloques, a `height` bloques por encima de él, y cae al suelo con una estela de partículas, donde cualquiera puede recogerlo. Las estrellas son ítems soltados normales y la estela son partículas normales, así que los jugadores sin el mod también las ven. La tirada se hace para cada jugador de la dimensión, solo mientras la dimensión (o su [entorno](#entornos)) liste el evento. La estrella que cae es un ítem normal, así que se guarda con el mundo como cualquier objeto soltado; tras un reinicio sigue donde cayó, pero sin estela.

Un meteoro es un bloque que cae en picado y golpea: explota, deja una estructura y puede traer criaturas consigo. Cae a menos de `radius` bloques del jugador para el que se hizo la tirada. Si ese punto está fuera del terreno cargado, el meteoro espera y golpea la primera vez que el punto se carga, así que los meteoros también caen donde no hay nadie; `locateAs` hace que cada meteoro se pueda encontrar con `/rdplserver locate <nombre>`, incluidos los que esperan. `keepOff` evita que un segundo meteoro caiga cerca de uno reciente. Ningún meteoro cae durante los primeros `graceDays` días del mundo. Un meteoro en el aire cuando el servidor se detiene, o cuando su zona se descarga, se guarda con el mundo y sigue cayendo, con su estela, cuando la zona vuelve a cargarse; lo que hace al impactar se decide en el momento de la tirada. Los meteoros son bloques que caen, partículas, explosiones y texto de chat normales, así que los jugadores sin el mod también los ven, siempre que `block` sea un bloque de vanilla.

| Clave                               | Obligatorio | Valor                                                     | Por defecto             | Qué hace                                                                                                                                  |
| ----------------------------------- | ----------- | --------------------------------------------------------- | ----------------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `skyEvents[].type`                  | sí          | `star`, `meteor`                                          | ninguno                 | El tipo de evento. Las entradas de otro tipo se ignoran                                                                                   |
| `skyEvents[].item`                  | sí          | id de ítem                                                | ninguno                 | El ítem que cae. Solo estrellas                                                                                                           |
| `skyEvents[].chance`                | no          | flotante, 0 a 1, o { "day": flotante, "night": flotante } | `0.3`                   | Probabilidad por jugador cada vez. `1` es siempre. La forma de objeto da una probabilidad de día y otra de noche                          |
| `skyEvents[].per`                   | no          | `player_minute`                                           | `player_minute`         | Con qué frecuencia se hace la tirada de la probabilidad: una vez por minuto para cada jugador                                             |
| `skyEvents[].night`                 | no          | booleano                                                  | `false`                 | `true` hace que el evento ocurra solo de noche (una probabilidad de día de 0)                                                             |
| `skyEvents[].height`                | no          | `[min, max]`, 1 a 256                                     | `[32, 64]`              | Bloques por encima del jugador donde aparece una estrella, o por encima del suelo donde aparece un meteoro                                |
| `skyEvents[].sound`                 | no          | id de sonido                                              | ninguno                 | Sonido que suena cerca del jugador cuando cae una estrella, o donde impacta un meteoro                                                    |
| `skyEvents[].trail`                 | no          | nombre de partícula                                       | ninguno                 | Partícula que queda a lo largo de la caída, como `firework`                                                                               |
| `skyEvents[].lightBlock`            | no          | id de bloque                                              | ninguno                 | Solo estrellas. Un bloque que se pone como luz en la celda de aire donde está o cae una estrella, y se quita cuando se mueve o desaparece |
| `skyEvents[].afterVisit.dimension`  | no          | nombre o id de dimensión                                  | ninguno                 | Una vez que cualquier jugador ha visitado esta dimensión, `afterVisit.chance` sustituye a `chance`. Obligatorio si se da `afterVisit`     |
| `skyEvents[].afterVisit.chance`     | no          | flotante, 0 a 1, o { "day": flotante, "night": flotante } | la del evento           | La probabilidad tras la visita. `night` en `true` en el evento sigue anulando el valor de día                                             |
| `skyEvents[].graceDays`             | no          | número entero, 0 o más                                    | `0`                     | Solo meteoros. Días al inicio del mundo en que no cae ningún meteoro                                                                      |
| `skyEvents[].radius`                | no          | número entero, 0 a 100000                                 | `128`                   | Solo meteoros. Bloques desde el jugador donde puede caer el meteoro                                                                       |
| `skyEvents[].block`                 | no          | id de bloque                                              | `minecraft:magma_block` | Solo meteoros. El bloque que cae                                                                                                          |
| `skyEvents[].keepOff.chunks`        | no          | número entero                                             | `0`                     | Solo meteoros. Ningún otro meteoro cae a menos de este número de chunks de este. `0` lo desactiva                                         |
| `skyEvents[].keepOff.ticks`         | no          | número entero                                             | `0`                     | Solo meteoros. Cuánto dura `keepOff.chunks`, en ticks                                                                                     |
| `skyEvents[].structures`            | no          | lista de objetos                                          | ninguno                 | Solo meteoros. Estructuras que quedan en el impacto, una elegida por peso, centrada en el punto de impacto                                |
| `skyEvents[].structures[].template` | sí          | id de plantilla de estructura                             | ninguno                 | La estructura                                                                                                                             |
| `skyEvents[].structures[].weight`   | no          | número entero, 1 o más                                    | `1`                     | Qué probable es que se elija                                                                                                              |
| `skyEvents[].explosion`             | no          | flotante, 0 a 16                                          | `0`                     | Solo meteoros. Fuerza de la explosión en el impacto (la de TNT es 4). `0` no hay ninguna                                                  |
| `skyEvents[].summons`               | no          | lista de objetos                                          | ninguno                 | Solo meteoros. Criaturas que aparecen en el impacto                                                                                       |
| `skyEvents[].summons[].entity`      | sí          | id de entidad                                             | ninguno                 | La criatura                                                                                                                               |
| `skyEvents[].summons[].min`         | no          | número entero, 0 a 64                                     | `1`                     | Mínimo que aparecen                                                                                                                       |
| `skyEvents[].summons[].max`         | no          | número entero, 0 a 64                                     | `min`                   | Máximo que aparecen                                                                                                                       |
| `skyEvents[].message`               | no          | texto                                                     | ninguno                 | Solo meteoros. Línea de chat enviada a cada jugador de la dimensión en el impacto                                                         |
| `skyEvents[].locateAs`              | no          | nombre                                                    | ninguno                 | Solo meteoros. Nombre bajo el que `/rdplserver locate` encuentra el meteoro                                                               |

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

`windows` cambia algunas claves de `sky` y `weather` durante una parte de cada día: aquí niebla de noche, una niebla más ligera y un sol rojizo y neblinoso en torno al amanecer, y lluvia solo de noche. `from` y `to` son horas del día en la escala habitual de 24000 ticks, donde 0 es el amanecer, 6000 el mediodía, 12000 el atardecer y 18000 la medianoche, y se estiran con `dayLength`, así que 13000 es siempre justo después del atardecer. Una ventana cuyo `from` es mayor que su `to` se extiende más allá de la medianoche. Donde las ventanas se solapan, cuenta la primera de la lista. Con `fixedTime` la hora del día nunca avanza, así que una ventana se aplica siempre o nunca.

Los cambios de niebla y de sol aparecen y se desvanecen gradualmente durante uno o dos segundos cuando una ventana empieza y termina. Fuera de todas las ventanas se aplican las claves propias de la dimensión.

| Clave                             | Obligatorio | Valor                        | Por defecto        | Qué hace                                                                                                  |
| --------------------------------- | ----------- | ---------------------------- | ------------------ | --------------------------------------------------------------------------------------------------------- |
| `dayLength`                       | no          | entero, ticks                | `24000`            | Cuánto dura aquí un día con su noche. La fase lunar sigue completando un ciclo cada 24000 ticks           |
| `windows[].from`                  | sí          | entero, 0 a 24000            |                    | Hora del día en que empieza la ventana                                                                    |
| `windows[].to`                    | sí          | entero, 0 a 24000            |                    | Hora del día en que termina                                                                               |
| `windows[].sky.fogDensity`        | no          | decimal, 0 a 1               | la de la dimensión | [`fogDensity`](#el-bloque-sky) durante la ventana                                                         |
| `windows[].sky.fogColor`          | no          | color hexadecimal o `sample` | la de la dimensión | [`fogColor`](#el-bloque-sky) durante la ventana                                                           |
| `windows[].sky.sun.color`         | no          | color hexadecimal            | la de la dimensión | [`sun.color`](#el-renderizador-del-cielo) durante la ventana                                              |
| `windows[].sky.sun.auraColor`     | no          | color hexadecimal            | la de la dimensión | [`sun.auraColor`](#el-renderizador-del-cielo) durante la ventana                                          |
| `windows[].weather.precipitation` | no          | `false`                      | la de la dimensión | `false`: la lluvia y las tormentas se extinguen y no vuelven mientras dure la ventana                     |
| `windows[].weather.alwaysRain`    | no          | booleano                     | la de la dimensión | `true`: se aplica [`alwaysRain`](#el-bloque-weather) durante la ventana. `false`: la ventana no lo fuerza |

Cualquier otra clave de una ventana se ignora con un error en el registro, igual que `precipitation: true` o `alwaysRain: true` en una dimensión cuya `precipitation` está en `false`.

### El bloque `weather`

*dimensiones*

| Clave                   | Obligatorio | Valor                        | Por defecto              | Qué hace                                                                                                                                                                                                                                                              |
| ----------------------- | ----------- | ---------------------------- | ------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `precipitation`         | no          | booleano                     | `true`                   | `true`: aquí llueve, nieva y hay tormentas. `false`: aquí nunca llueve, nieva ni hay tormentas                                                                                                                                                                        |
| `lightning`             | no          | booleano                     | `true`                   | `true`: la lluvia y las tormentas llegan con rayos. `false`: llegan sin rayos                                                                                                                                                                                         |
| `snow`                  | no          | booleano                     | `true`                   | `true`: la nieve se acumula. `false`: la nieve nunca se acumula                                                                                                                                                                                                       |
| `freeze`                | no          | booleano                     | `true`                   | `true`: el agua se congela. `false`: el agua nunca se congela                                                                                                                                                                                                         |
| `alwaysRain`            | no          | booleano                     | `false`                  | `true`: aquí llueve todo el tiempo sin claros, antes que cualquier `cycle`. Con `precipitation` en `false` no se usa. `false`: no lo hace                                                                                                                             |
| `cycle.rainTicks`       | no          | entero o `[min, max]`        | `[1000, 4600]`           | Cuánto dura un chubasco                                                                                                                                                                                                                                               |
| `cycle.clearTicks`      | no          | entero o `[min, max]`        | `[1000, 3000]`           | Cuánto dura el periodo seco entre chubascos                                                                                                                                                                                                                           |
| `cycle.maxStrength`     | no          | decimal, mayor que 0 hasta 1 | `0.6`                    | La mayor intensidad que alcanza un chubasco. Cada chubasco oscila entre una cuarta parte de este valor y su totalidad. Durante una tormenta eléctrica la lluvia ignora este valor y se intensifica hasta la fuerza máxima                                             |
| `cycle.thunderTicks`    | no          | entero o `[min, max]`        | ninguno                  | Cuánto dura una tormenta eléctrica. Sin esta clave, el ciclo nunca genera tormentas                                                                                                                                                                                   |
| `cycle.calmTicks`       | no          | entero o `[min, max]`        | `[12000, 180000]`        | Cuánto dura la calma entre tormentas                                                                                                                                                                                                                                  |
| `cycle.thunderStrength` | no          | decimal, mayor que 0 hasta 1 | `1`                      | Cuánto se oscurece el cielo en una tormenta. Los rayos solo caen por encima de `0.9`                                                                                                                                                                                  |
| `rain.particle`         | no          | id de partícula              | `minecraft:rain`         | Lo que salpica donde cae la lluvia                                                                                                                                                                                                                                    |
| `rain.sound`            | no          | nombre de sonido             | `minecraft:weather.rain` | El sonido de la lluvia                                                                                                                                                                                                                                                |
| `rain.volume`           | no          | decimal                      | `0.2`                    | Su volumen, que se reduce a la mitad cuando la lluvia cae justo encima de ti                                                                                                                                                                                          |
| `rain.interval`         | no          | entero                       | `3`                      | Con qué poca frecuencia suena; cuanto mayor, más espaciado, y con `0` suena en cada oportunidad                                                                                                                                                                       |
| `rain.color`            | no          | color hexadecimal            | `#FFFFFF`                | Tinte de la lluvia al caer                                                                                                                                                                                                                                            |
| `rain.snowColor`        | no          | color hexadecimal            | `#FFFFFF`                | Tinte de la nieve al caer                                                                                                                                                                                                                                             |
| `rain.colorMode`        | no          | `multiply` o `solid`         | `multiply`               | Cómo se combina `rain.color` con la textura de la lluvia: `multiply` tiñe las rayas gris azuladas, así que los colores claros salen oscuros; `solid` dibuja las rayas en `rain.color`, conservando su forma y transparencia; la luz de la noche sigue oscureciéndolas |
| `rain.angle`            | no          | decimal, de 0 a 180          | `0`                      | Grados respecto a la vertical descendente: `90` sopla de lado, `180` sube en vertical. Se dibuja inclinada 75 grados como máximo                                                                                                                                      |
| `rain.heading`          | no          | decimal, grados              | `0`                      | Hacia dónde sopla: `0` sur, `90` oeste, `180` norte, `270` este                                                                                                                                                                                                       |
| `rain.splashColor`      | no          | color hexadecimal            | sin tinte                | Tinte de las salpicaduras donde cae la lluvia. Sin él, no llevan tinte                                                                                                                                                                                                |
| `rain.splashUpward`     | no          | booleano                     | `false`                  | `true`: la lluvia que sube (`angle` mayor que `90`) sigue salpicando el suelo y sonando. `false`: no lo hace                                                                                                                                                          |
| `wind.gust`             | no          | decimal, de 0 a 90           | `15`                     | Grados que una ráfaga suma a `angle` en su punto máximo, sin pasar nunca de la horizontal                                                                                                                                                                             |
| `wind.every`            | no          | entero o `[min, max]`        | `[200, 600]`             | Ticks entre una ráfaga y la siguiente                                                                                                                                                                                                                                 |
| `wind.swing`            | no          | decimal, de 0 a 180          | `30`                     | Grados que una ráfaga desvía `heading` hacia un lado                                                                                                                                                                                                                  |

Un bloque `wind` vuelve racheada la lluvia. De vez en cuando, una ráfaga la inclina hasta `gust` grados más y desvía su rumbo hasta `swing` grados hacia un lado; crece y se apaga en menos de cuatro segundos, y las ráfagas llegan cada `every` ticks. La lluvia y la nieve se inclinan con ella, y las partículas ambientales de la dimensión derivan hacia donde se inclina la lluvia, haya ráfagas o no. Un bloque `wind` sin bloque `rain` deja la lluvia con sus valores por defecto.

Las demás dimensiones comparten la lluvia del Overworld. Un `cycle` da a esta dimensión un clima propio: los chubascos van y vienen según los tiempos indicados arriba, haga lo que haga el Overworld. Con `thunderTicks` también hay tormentas, con tiempos propios; una tormenta que coincide con un chubasco lo lleva a su máxima intensidad, oscurece el cielo y, con `lightning` en `true`, trae rayos. `weatherCeiling` en una [plantilla de mundo](#plantillas-de-mundo) sigue limitando hasta qué altura llega la lluvia. Una [ventana de tiempo](#el-bloque-time) con `precipitation: false` limita la lluvia al resto del día: un chubasco que ya cae se apaga en unos segundos y el clima espera a que la ventana termine, y una con `alwaysRain` hace que llueva a cántaros durante su parte del día.

Un bloque `rain` cambia el aspecto y el sonido de la lluvia y la nieve aquí, con o sin `cycle`; sin él se ven y suenan como en vanilla.

### El bloque `ambience`

*dimensiones*

| Clave            | Obligatorio | Valor                 | Por defecto      | Qué hace                                                                                                                                                                                                                      |
| ---------------- | ----------- | --------------------- | ---------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `music`          | no          | nombre de sonido      | ninguno          | Música que suena aquí en lugar de las pistas habituales, también en creativo. Al llegar, corta la pista que suena                                                                                                             |
| `musicDelay`     | no          | entero o `[min, max]` | `[12000, 24000]` | Ticks de silencio entre dos pistas                                                                                                                                                                                            |
| `loopSound`      | no          | nombre de sonido      | ninguno          | Un sonido que se repite en bucle mientras estás aquí; sube al llegar y se apaga al salir                                                                                                                                      |
| `ambientSound`   | no          | nombre de sonido      | ninguno          | Un sonido que se reproduce de vez en cuando, como el sonido adicional (additions) de un bioma                                                                                                                                 |
| `soundChance`    | no          | 0.0 a 1.0             | `0.0111`         | La probabilidad, en cada tick, de que se reproduzca `ambientSound`                                                                                                                                                            |
| `particle`       | no          | id de partícula       | ninguno          | Una partícula que flota en el aire a tu alrededor, como `minecraft:ash`, `minecraft:white_ash`, `minecraft:crimson_spore` o `minecraft:dust`                                                                                  |
| `particleChance` | no          | 0.0 a 1.0             | `0.00625`        | Su densidad, contada como en los biomas modernos: en cada tick se prueban unos 667 puntos a menos de 16 bloques y otros 667 a menos de 32, y cada uno que no es un bloque completo muestra la partícula con esta probabilidad |
| `particleColor`  | no          | color hexadecimal     | ninguno          | El tinte de una partícula que lo admite: `minecraft:dust` y `minecraft:entity_effect`                                                                                                                                         |

Un bloque `ambience` da a la dimensión música, sonidos y partículas flotantes propios. Las claves alimentan los propios efectos de bioma del juego (música, bucle ambiental, sonido adicional y partícula ambiental), así que suenan y se ven como los de un bioma, y el ajuste «Partículas» las reduce del mismo modo. Una clave puesta aquí manda sobre todos los biomas de la dimensión; si falta, cada bioma conserva el suyo, así que un JSON de bioma vanilla con sus efectos también funciona.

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

`environments` da a la dimensión otros aspectos a los que cambiar mientras se juega. Cada uno es un conjunto de claves `sky` y `ambience` que se coloca sobre las de la dimensión: una clave que no aparece conserva el valor de la dimensión, un objeto como `sun` o `aurora` se combina con el de la dimensión, y una lista como `cloudLayers` o `bodies` sustituye a la suya. Dar `sun`, `moon`, `bodies` o `stars` activa el [renderizador del cielo](#el-renderizador-del-cielo), y `renderSky`, `renderClouds` y `renderWeather` apagan y vuelven a encender los de vanilla. Un entorno también puede dar [ventanas `windows` de tiempo](#el-bloque-time), que van antes que las de la dimensión donde se solapan. No puede cambiar `dayLength` allí: un `time.dayLength` en un entorno se ignora con un error en el log, y `rules.dayLength` más abajo es la clave para eso.

`/rdplserver environment <dimension> <name>` pasa la dimensión a un entorno, y `default` le devuelve su propio aspecto; `/rdplserver environment` lista cada dimensión que tiene entornos y el que usa cada una. Necesita nivel de permiso 2, así que una función puede ejecutarlo: el `runs` de una [regla de tarjeta](08-game-modes.md#tarjetas), un turno o una ronda de puntuación, una incursión o un bloque de comandos pueden cambiar así el cielo, a una hora del día, en un día concreto, tras un rato de juego o con cualquier otro disparador. La dimensión se indica con su id, como `minecraft:overworld` o `mypack:mars`. El entorno en uso se guarda con el mundo, así que un reinicio lo conserva, y el servidor se lo envía a cada jugador al entrar y a todos cuando cambia. Las [ventanas horarias](#el-bloque-time) siguen aplicándose encima.

Un entorno con `layered` en `true` no sustituye al entorno de toda la dimensión en uso, como una estación: se activa a su lado, como uno con `biomes`, y cubre toda la dimensión o sus `biomes`. Las claves que omite salen del entorno de debajo, así que una luna de sangre que solo da un `skyColor` conserva el tinte de la estación, y una que solo da `crops` conserva los `saplings` de la estación. `fade` es el número de ticks en que la densidad de la niebla, su color y el color del sol entran poco a poco al activarse el entorno y salen al desactivarse; el valor por defecto `0` los cambia de golpe.

Un entorno con `biomes` solo cubre esos biomas. `/rdplserver environment <dimension> <name>` lo activa junto a lo que use la dimensión entera, y `/rdplserver environment <dimension> <name> off` lo vuelve a desactivar; `off` sobre el entorno de la dimensión entera le devuelve su propio aspecto. Puede haber varios activos a la vez, y donde sus biomas se solapan gana el último que se activó. Un jugador que está en uno de sus biomas lo ve, y en el resto la dimensión se ve como antes. Cada entorno en uso se lista, se guarda y se envía igual.

Un entorno también puede llevar un bloque `spawning`, que cambia la aparición natural en la dimensión mientras el entorno está activado. Sus claves de tasas y límites tienen los nombres y significados de [Aparición](09-control-1.md#aparición) y sustituyen los valores del mundo y de los biomas. `weights` escala la frecuencia con que se elige a un mob concreto: `10` lo hace diez veces más probable y `0` impide que aparezca por sí solo. Con `biomes`, el bloque se aplica solo ahí, y donde varios entornos se solapan decide el último que se activó, igual que con el cielo. Un límite cuenta el tipo de mob en toda la dimensión, como hace vanilla, pero solo frena las apariciones nuevas donde se aplica el bloque. Una clave que el bloque omite conserva el valor habitual. Al desactivar el entorno todo esto termina al instante: los mobs que ya han aparecido se quedan. Las tasas se aplican allí donde se aplican las tasas de aparición del mundo, incluidos los mobs de generadores; los límites y los pesos solo afectan a la aparición natural, y los huevos y los comandos nunca se ven afectados.

Un entorno también puede llevar un bloque `growth`, que acelera o ralentiza el crecimiento en la dimensión mientras el entorno está activado. `crops` abarca los cultivos, los tallos, el cacao, la verruga del Nether, la caña de azúcar, el cactus, las flores de chorus y cualquier planta de un mod que crezca mediante el evento de cultivos de NeoForge; `saplings` abarca los brotes que se convierten en árboles; `animals` abarca la rapidez con que las crías de los animales crecen; `breeding` abarca cuánto tardan en poder reproducirse de nuevo los animales que ya se han reproducido, y con `0` los animales alimentados ya no tienen crías. Cada una es un multiplicador de `0` a `100`: `1` es la velocidad habitual, `0.5` la mitad, `2` el doble y `0` la detiene. Por encima de 1, una planta recibe oportunidades de crecimiento adicionales cada vez que el juego la elige para crecer, de modo que la luz, el suelo y el agua siguen contando. El polvo de hueso, la alimentación y los comandos nunca se ven afectados. Con `biomes`, el bloque se aplica solo ahí, y donde varios entornos se solapan decide el último que se activó, igual que con el cielo. Una clave que se omite conserva la velocidad habitual. Al desactivar el entorno se restablece la velocidad habitual al instante; lo que ya ha crecido se queda como está.

Dentro de `growth`, `byBlock` fija la velocidad de un bloque de cultivo o de brote, o de un grupo, en lugar del valor de `crops` o `saplings`: un id de bloque como `minecraft:wheat`, o `#` seguido de una etiqueta de bloque como `#minecraft:saplings`, con un número de `0` a `100`. Un id de bloque tiene prioridad sobre una etiqueta, y cuando coinciden dos etiquetas, gana la que está escrita primero. `tooltip` muestra la velocidad en una semilla, un brote o el objeto de un cultivo: `here` da la del entorno en el que está quien lo sostiene, `year` añade una línea por cada estación de la dimensión, y `off`, el valor por defecto, no muestra nada. Necesita el mod en el cliente, así que con `vanillaClients` en `true` no se muestra nada. `waiver` sube la velocidad de las plantas que tienen encima un bloque de la lista, como el cristal sobre un cultivo de invierno: mientras uno de los `blocks` esté a `within` bloques o menos justo encima de la planta, esta crece a `scale` en lugar de la velocidad del entorno, para los `kinds` que nombra. Con `clear` en `true`, ningún bloque entre la planta y el bloque de la lista puede ser totalmente opaco, así que un techo de losas de piedra en medio pone fin a la excepción. Los animales y la cría nunca usan `byBlock` ni `waiver`.

`water` hace que las plantas necesiten un fluido cerca. Una planta que cubre crece a su velocidad habitual solo mientras un fluido de la lista esté a `within` bloques en horizontal y hasta `height` capas por encima o por debajo; sin él, su velocidad se multiplica por `scale`, así que el valor por defecto `0` la detiene y `0.25` la frena a un cuarto. Sin `blocks`, cubre cultivos y tallos (todo lo construido sobre los bloques de cultivo y tallo de vanilla, incluidos los cultivos de packs) y brotes, nunca el cactus, la caña de azúcar, la verruga del Nether, el coro, el cacao ni las plantas de otros mods, salvo que `blocks` los nombre; `except` vuelve a quitar bloques, y `kinds` limita el efecto a cultivos o brotes. La velocidad que multiplica es la que el entorno ya da a esa planta, incluidos `byBlock` o `waiver`, así que una planta cuya velocidad ya es `0` no se busca. `fluids` enumera ids de fluidos como `minecraft:water`, o `#` y una etiqueta de fluido como `#minecraft:water`; un fluido que fluye cuenta como su fuente. Con `flowing` en `false`, solo cuentan los bloques fuente, y un bloque con agua cuenta como fuente. `shape` elige un cuadrado o un rombo para la búsqueda. Con `farmland` en `true`, la tierra de cultivo húmeda bajo la planta cuenta como agua sin búsqueda, y con `rain` en `true`, también cuenta una planta sobre la que cae la lluvia. Con `waiver` en `true`, una planta a la que se aplica el `waiver` propio del entorno no necesita agua. Con `bonemeal` en `true`, el polvo de hueso sobre una planta cubierta sin agua se rechaza y no se gasta; con `bonemeal` en `false`, el polvo de hueso ignora el agua, como ignora cualquier clave de crecimiento. Con `breaks` en `true`, una planta cubierta sin agua se desprende y suelta su botín en su siguiente intento de crecer, en lugar de solo no crecer, y `scale` deja de importar para ella; un tallo pierde solo el tallo, y una planta con agua, una planta que cubre `waiver` y una planta en una zona no cargada nunca se rompen. Una búsqueda que llega a una zona no cargada nunca detiene una planta. RDPL nunca hace impermeables los cultivos de vanilla, así que una planta dentro del agua no es una clave: cuenta solo a través de la búsqueda. Los brotes de Dynamic Trees crecen con su propio código, así que `water` nunca cambia su crecimiento y `breaks` nunca los rompe; uno que esté en `blocks` solo se ve afectado por `bonemeal`. Con `tooltip` en `true`, una semilla o un brote en la mano muestra si hay agua, si falta o si no hace falta.

Dentro de `growth`, `sneak` hace que agacharse un jugador haga crecer las plantas que tiene alrededor. Cada vez que un jugador empieza a agacharse en el suelo, cada planta a menos de `radius` bloques hacia los lados y `height` bloques hacia arriba o abajo tiene una probabilidad `chance` de crecer, como mucho `most` plantas, las más cercanas primero. Con `mode` `bonemeal` una planta crece como si le hubieran dado harina de hueso, sin importar la luz; con `tick` recibe `ticks` ticks aleatorios (uno por defecto), que siguen dependiendo de la luz y de las demás reglas de crecimiento, así que normalmente la hacen avanzar menos. Con `mode` `auto` una planta que acepta harina de hueso crece de esa forma, y cualquier otra planta que recibe ticks aleatorios (caña de azúcar, cactus, un tallo maduro) recibe `ticks` ticks aleatorios, hasta 16, que es también cuántos ticks aleatorios da el modo `tick`. Sin `blocks`, las plantas son cultivos, tallos, cacao, verruga del Nether y brotes, además de cualquier cosa de las etiquetas `minecraft:crops` y `minecraft:saplings` (incluidos los brotes de Dynamic Trees); `blocks` lo sustituye por una lista de ids de bloque o `#nombre` (una etiqueta de bloque como `#minecraft:saplings`), y `except` enumera los bloques que nunca crecen, aunque `blocks` o el valor por defecto los incluyan. Una planta cuya velocidad de crecimiento en este entorno sea `0`, mediante `crops`, `saplings`, `byBlock` o un `waiver`, no crece con una agachada; otras velocidades no lo cambian. `hunger` hace que cada agachada que haga crecer algo cueste esa cantidad de puntos de comida, restados directamente del nivel de comida, y una agachada se ignora mientras el nivel de comida del jugador esté por debajo; los jugadores en creativo no pagan nada. `cooldown` es el número mínimo de ticks entre dos agachadas de un jugador que cuentan, así que mantener la tecla o pulsarla rápido no hace crecer nada de más. `particles` muestra el destello de harina de hueso en cada planta que creció, `sound` añade el sonido de harina de hueso, y `gameModes` limita qué modos de juego cuentan; los espectadores nunca cuentan. `items` hace que una agachada cuente solo mientras el jugador sostenga un objeto que coincida en cualquiera de las manos, como `#minecraft:hoes`, `equipment` solo mientras cada ranura indicada tenga una coincidencia, y `enchantment` exige además que cada uno de esos objetos tenga ese encantamiento; `damage` quita esa durabilidad a cada uno de esos objetos por cada planta que creció, y los objetos de un jugador en creativo no pierden nada. `grass` permite a un jugador que sostiene un bloque de hierba en la mano secundaria convertir la tierra en el alcance en hierba, con probabilidad `chance`. `toggle` permite a cada jugador activar y desactivar el efecto para sí mismo con `/rdplserver sneak off` y `/rdplserver sneak on` (ninguna palabra lo cambia); la elección se recuerda, y el comando solo indica que está desactivado donde `toggle` no es `true`. `radius` puede llegar a 16, y una zona mayor cuesta más, así que `most` sigue limitando las plantas que crecen por agachada. Solo funciona en un servidor o en un servidor integrado, y un jugador falso (una máquina que actúa como jugador) nunca cuenta.

Un entorno también puede llevar un bloque `mobs`, que cambia a los mobs de la dimensión mientras el entorno está activo, por ejemplo para un evento como una luna de sangre. `entities` nombra los mobs que cambia, por id o por tipo con `#monster`, `#creature`, `#ambient`, `#water_creature` o `#skeleton`, y si se omite abarca a todos los monstruos. `except` nombra los mobs que el bloque deja en paz, con la misma forma, y solo afecta a un mob que cubra `entities`. `fireImmune` en `true` evita que los mobs ardan, por el sol, el fuego o la lava, mientras el entorno esté activo. `mobs` también puede ser una lista de esos bloques, cada uno con sus propios `entities`; un mob toma el primer bloque de la lista que lo cubra. `health`, `damage` y `speed` multiplican la salud máxima del mob, su daño de ataque cuerpo a cuerpo y su velocidad al caminar; la salud actual del mob se ajusta con el máximo. `equipment` da a cada mob un objeto en una ranura que tenga vacía, con la probabilidad de que lo suelte al morir. `effects` da a cada mob efectos de poción mientras el entorno esté activo, cada uno con un `potion` y un `amplifier` (0 es el nivel I), sin partículas; un mob que ya tenga esa poción conserva la suya, y los mobs no muertos no reciben regeneración ni veneno. Se retiran al desactivarse el entorno. `effectPool` funciona como `effects`, pero cada mob recibe como mucho un efecto, elegido al azar del grupo, y su `chance` decide si el mob recibe alguno. Con `vanish` en `true`, los mobs desaparecen sin botín al desactivarse el entorno, o al cargarse después de haber terminado, como lo haría una desaparición; un mob que nunca desaparece, como uno con etiqueta de nombre o que recogió un objeto, se queda y vuelve a la normalidad. `targets` enumera ids de entidades a las que los mobs cazan mientras el entorno esté activo, `minecraft:player` incluido, así que un lobo con `"targets": ["minecraft:player"]` se vuelve contra los jugadores con ojos rojos. Solo un mob que camina y tiene un ataque propio, como un lobo, una araña o un zombi, actúa sobre ello, y uno domesticado nunca lo hace. Al desactivarse el entorno el mob deja de cazar, y un lobo se calma. El entorno que recibe un mob se decide donde está cuando aparece o se carga, y de nuevo para cada mob cargado cada vez que se cambia un entorno; `biomes` y los solapamientos funcionan como en el cielo. Un mob conserva el cambio mientras ese entorno siga activo, también tras un reinicio. Al desactivar el entorno, su salud, daño y velocidad vuelven a la normalidad, y el equipo que dio el entorno desaparece si el mob aún lo lleva. Las flechas, las bolas de fuego y las explosiones conservan su daño, y los jugadores nunca cambian.

Un entorno también puede llevar un bloque `loot`, que cambia una tabla de botín por otra mientras el entorno está activo: lo que sueltan los mobs, la pesca, las recompensas de logros y los cofres y vagonetas con cofre que genera un mundo. Un cofre se rellena la primera vez que se abre, así que el entorno activo en ese momento decide lo que hay dentro. Una tabla asignada a `minecraft:empty` no suelta nada. Un bloque `trades` enumera comercios con la forma de [Comercio](04-crafting-loot-and-trade.md#comercio); un aldeano cuya profesión nombra ofrece esos comercios, hasta su nivel, en lugar de los suyos mientras el entorno está activo, y recupera los suyos cuando se desactiva. Cada aldeano conserva ambos: los comercios hechos, las ofertas agotadas y las reposiciones continúan donde estaban cuando el entorno vuelve, también tras un reinicio. Conviene dar comercios de nivel 1 para cada profesión que se enumera; si no, un aldeano nuevo de esa profesión no tiene nada que ofrecer. Los comerciantes ambulantes nunca cambian. Con `biomes` y los solapamientos, igual que con el cielo.

Un entorno también puede llevar un bloque `rules`, que cambia cómo funciona el mundo mientras está activado. `dayLength` alarga el día como lo hace [`time.dayLength`](#el-bloque-time), `weather` fija el clima en `clear`, `rain` o `thunder`, y `weatherSpeed` hace que el clima de la dimensión llegue y se vaya más rápido o más despacio, y `0` lo deja como está; sin `weather.cycle` acelera el clima del Overworld, que comparten las demás dimensiones. `difficulty` sustituye aquí la dificultad del mundo, antes que `worldDifficulty`, y `localDifficulty` fija la dificultad local, de `0` a `6.75`, que decide con qué frecuencia los mobs aparecen con armadura o recogen objetos. Con `sleep` en `false` nadie puede dormir y quien esté durmiendo se despierta; `wakeAt` fija la hora del día en que termina una noche durmiendo, lo que mueve el reloj solo en el Overworld, igual que el salto de la vanilla. `sleep`, `localDifficulty` y `snow` siguen a `biomes` y los solapamientos como con el cielo; las demás claves cubren toda la dimensión, así que un entorno con `biomes` que dé alguna se anota en el registro y la clave se ignora. Al desactivar el entorno todo vuelve de inmediato; el clima se desvanece en unos segundos.

Dentro de `rules`, `snow` decide dónde se acumula la nieve y dónde se congela el agua mientras el entorno está activo. `place` y `freeze` toman cada uno uno de cuatro valores. `default` mantiene el `weather.snow` o el `weather.freeze` de la dimensión y la prueba de bioma frío de vanilla. `biome` mantiene la prueba de bioma frío, pero ignora un `false` en el bloque `weather` de la dimensión. `any` deja que cualquier bioma reciba nieve o hielo, por cálido que sea, y también ignora ese `false`. `never` lo impide. La nieve solo cae mientras llueve, y el agua se congela incluso con tiempo despejado, como en vanilla; siguen haciendo falta cielo abierto, luz de bloque inferior a 10 y un suelo donde la nieve pueda asentarse. Con `whenDry`, la nieve también se acumula sin lluvia, alrededor de cada jugador, en la zona donde el juego actualiza bloques, a aproximadamente el ritmo con que la lluvia la añadiría. `melt: always` derrite los bloques de `meltBlocks` en la parte superior de cada columna en esa misma zona, sin importar la luz ni el bioma. Una capa de nieve pierde una capa cada vez, y el hielo se convierte en agua, o desaparece donde `waterVaporizes` de la dimensión esté en `true`. Cualquier otro bloque de la lista, como `minecraft:snow_block`, se quita. `meltChance` indica con qué probabilidad se derrite una columna revisada: con `1`, una columna cerca de un jugador se derrite más o menos tan a menudo como la lluvia le añadiría una capa, y el valor por defecto es dieciséis veces más lento. Con `melt: always`, `whenDry` no hace nada. Nada se guarda: al desactivarse el entorno, el deshielo se detiene donde está, y lo que ya se derritió o se asentó se queda así.

Un entorno también puede llevar un bloque `raids`, que cambia los [asaltos](08-game-modes.md#asaltos) de la dimensión mientras está activo. Con `every`, cada jugador lleva la cuenta de los ticks que pasa donde el entorno está activo. Cuando la cuenta llega a `every`, uno de los asaltos nombrados en `start` empieza en él, como si llevara su `omen`: en la aldea en la que está, o a su alrededor si el asalto tiene `anywhere`. Si el asalto no puede empezar allí, la cuenta se queda llena y el reloj lo intenta de nuevo cada segundo. Cualquier asalto que empieza devuelve la cuenta a 0 para todos los jugadores dentro de su `reach`, así que `every` es el tiempo mínimo entre asaltos. `waves` y `points` multiplican el número de oleadas y los puntos de cada asalto que empieza bajo el entorno, incluidos los del `omen` y los de `/rdplserver raid`. Ambos se redondean, y un asalto siempre tiene al menos una oleada; pasado el final de la lista propia del asalto, su última oleada vuelve a venir. Un asalto conserva las oleadas y los puntos con los que empezó, incluso si el entorno se apaga, y se guardan con él. Con `biomes`, el reloj se juzga donde está el jugador, y las oleadas y los puntos en el centro del asalto. Donde varios entornos se solapan, decide el que se activó último. La cuenta se pausa donde ningún entorno da `every`, y se guarda con el jugador, una cuenta por dimensión.

| Clave                                                  | Obligatorio  | Valor                                                                                       | Por defecto                           | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------------------------------------------ | ------------ | ------------------------------------------------------------------------------------------- | ------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `environments.<name>`                                  | no           | objeto                                                                                      | ninguno                               | Un entorno. Su nombre es una sola palabra, cualquiera menos `default`                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.biomes`                           | no           | lista de nombres de bioma                                                                   | todos los biomas                      | Ids de bioma como `minecraft:desert`, o `#tag` para una etiqueta de bioma como `#minecraft:is_ocean`. El entorno cubre entonces solo esos biomas                                                                                                                                                                                                                                                                          |
| `environments.<name>.layered`                          | no           | true o false                                                                                | `false`                               | `true`: al activarse, el entorno no ocupa el lugar de la estación u otro entorno de toda la dimensión en uso, sino que se superpone. Una clave que omite, sea de `sky` o `ambience`, de `growth` o `spawning`, o un bloque entero `mobs`, `loot`, `trades` o `raids`, conserva el valor del entorno inferior. Cubre toda la dimensión o sus `biomes`. Las `rules` de un entorno así siguen las normas de uno con `biomes` |
| `environments.<name>.fade`                             | no           | número entero de ticks, 0 a 1200                                                            | `0`                                   | Ticks que tarda el cielo en entrar al activarse el entorno y en salir al desactivarse (uno superpuesto o con biomas se funde cuando el jugador ve que empieza o termina). Se funden la densidad y el color de la niebla y el color del sol; las demás claves del cielo cambian de golpe. `0` lo cambia todo de golpe                                                                                                      |
| `environments.<name>.sky`                              | no           | objeto                                                                                      | ninguno                               | Claves del [bloque `sky`](#el-bloque-sky), salvo las que el mundo fija una vez al cargarse: `hasSkyLight`, `surfaceWorld`, `respawn`, `respawnDimension`, `spawning`, `nether`, `beds`, `waterVaporizes`, `groundLevel`, `movementFactor`, `fixedTime` y `ambientLight`                                                                                                                                                   |
| `environments.<name>.ambience`                         | no           | objeto                                                                                      | ninguno                               | Claves del [bloque `ambience`](#el-bloque-ambience)                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.time.windows`                     | no           | lista de objetos                                                                            | ninguno                               | [Ventanas de tiempo](#el-bloque-time) añadidas antes que las de la dimensión. No se puede dar ninguna otra clave de `time` aquí                                                                                                                                                                                                                                                                                           |
| `environments.<name>.spawning`                         | no           | objeto                                                                                      | ninguno                               | Las claves de tasas y límites de [Aparición](09-control-1.md#aparición), más `weights`                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.spawning.weights`                 | no           | objeto de id de entidad a multiplicador                                                     | ninguno                               | Escala el peso de ese mob en todas las listas de aparición donde está; `0` impide que aparezca de forma natural                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.spawning.minDistance`             | no           | número, 0 a 128                                                                             | el 24 de vanilla                      | La distancia mínima a la que puede aparecer un mob generado por el mundo junto a un jugador, en bloques                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth`                           | no           | objeto                                                                                      | ninguno                               | Velocidades de `crops`, `saplings`, `animals` y `breeding`                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.crops`                     | no           | número, de 0 a 100                                                                          | `1`                                   | Velocidad de crecimiento de los cultivos; `0` la detiene                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.saplings`                  | no           | número, de 0 a 100                                                                          | `1`                                   | Velocidad de crecimiento de los brotes; `0` la detiene                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.mushrooms`                 | no           | número, 0 a 100                                                                             | `1`                                   | Qué tan rápido se propagan los hongos pequeños; `0` lo detiene                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.animals`                   | no           | número, de 0 a 100                                                                          | `1`                                   | Rapidez con que las crías crecen; `0` las mantiene como crías                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.breeding`                  | no           | número, de 0 a 100                                                                          | `1`                                   | Rapidez con que termina la espera tras reproducirse; `0` detiene la reproducción                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.byBlock`                   | no           | objeto de id de bloque o `#etiqueta` a número                                               | ninguno                               | Velocidad de un bloque de cultivo o de brote, o de un grupo, en lugar de `crops` o `saplings`. Un id de bloque tiene prioridad sobre una etiqueta; entre dos etiquetas gana la escrita primero                                                                                                                                                                                                                            |
| `environments.<name>.growth.tooltip`                   | no           | `"off"`, `"here"`, `"year"`                                                                 | `"off"`                               | Muestra la velocidad en semillas, brotes y objetos de cultivo: `here` para el entorno en el que está quien lo sostiene, `year` también una línea por estación                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.waiver`                    | no           | objeto                                                                                      | ninguno                               | Sustituye la velocidad de crecimiento de una planta mientras un bloque de la lista esté encima                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.growth.waiver.blocks`             | con `waiver` | lista de ids de bloque o `#etiqueta`                                                        | ninguno                               | Los bloques que cuentan                                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.waiver.within`             | no           | número entero de 1 a 64                                                                     | `8`                                   | Cuántos bloques por encima de la planta se buscan                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.waiver.scale`              | no           | número de 0 a 100                                                                           | `1`                                   | La velocidad que se usa en su lugar mientras la excepción se aplica                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.waiver.kinds`              | no           | lista de `crops`, `saplings`                                                                | ambos                                 | Qué tipos abarca la excepción                                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.growth.waiver.clear`              | no           | `true` o `false`                                                                            | `false`                               | `true`: exige que ningún bloque entre la planta y el de la lista sea totalmente opaco. `false`: cuenta el bloque pase lo que pase en medio                                                                                                                                                                                                                                                                                |
| `environments.<name>.growth.water`                     | no           | objeto                                                                                      | ninguno                               | Las plantas que cubre necesitan un fluido de la lista cerca para crecer a velocidad completa                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.within`              | no           | número entero, 1 a 16                                                                       | `4`                                   | Alcance horizontal en bloques; 4 es el alcance de la tierra de cultivo de vanilla                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.fluids`              | no           | lista de id de fluidos o `#etiqueta`                                                        | `["minecraft:water"]`                 | Fluidos que cuentan; un fluido que fluye cuenta como su fuente. Vacía o sin entradas válidas vuelve al agua                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.growth.water.kinds`               | no           | lista de `crops`, `saplings`                                                                | ambos                                 | Qué tipos cubre la necesidad de agua                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.water.blocks`              | no           | lista de id de bloques o `#etiqueta`                                                        | cultivos y brotes                     | Si se indica, solo estos bloques necesitan agua, en lugar del conjunto habitual                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.water.except`              | no           | lista de id de bloques o `#etiqueta`                                                        | ninguno                               | Bloques que nunca necesitan agua                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.water.scale`               | no           | número, 0 a 1                                                                               | `0`                                   | Multiplicador del crecimiento mientras falta agua; `0` lo detiene                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.growth.water.flowing`             | no           | `true` o `false`                                                                            | `true`                                | `true`: el fluido que fluye también cuenta. `false`: cuenta solo los bloques fuente                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.water.height`              | no           | número entero, 0 a 4                                                                        | `1`                                   | Capas por encima y por debajo de la planta que se buscan                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.shape`               | no           | `"box"`, `"diamond"`                                                                        | `"box"`                               | Un cuadrado alrededor de la planta, o un rombo donde las dos distancias horizontales suman `within`                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.water.farmland`            | no           | `true` o `false`                                                                            | `false`                               | `true`: cuenta la tierra de cultivo húmeda bajo la planta como agua, cuando el agua es un fluido de la lista. `false`: la tierra de cultivo no cuenta                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.water.rain`                | no           | `true` o `false`                                                                            | `false`                               | `true`: cuenta la lluvia que cae sobre la planta como agua. `false`: la lluvia no cuenta                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.water.bonemeal`            | no           | `true` o `false`                                                                            | `false`                               | `true`: rechaza el polvo de hueso sobre una planta cubierta sin agua, y el polvo de hueso no se gasta. `false`: el polvo de hueso funciona sobre ella sin agua, y se gasta como de costumbre                                                                                                                                                                                                                              |
| `environments.<name>.growth.water.waiver`              | no           | `true` o `false`                                                                            | `false`                               | `true`: también levanta la necesidad de agua donde se aplica el `waiver` del entorno. `false`: la necesidad de agua se mantiene                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.water.breaks`              | no           | `true` o `false`                                                                            | `false`                               | `true`: hace que una planta cubierta sin agua se desprenda y suelte su botín en su siguiente intento de crecer. `false`: una planta cubierta sin agua solo deja de crecer                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak`                     | no           | objeto                                                                                      | ninguno                               | Agacharse hace crecer las plantas cercanas; todas las claves siguientes son opcionales                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.chance`              | no           | número mayor que 0, hasta 1                                                                 | `0.25`                                | Probabilidad de que una planta crezca por agachada                                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.radius`              | no           | número entero de 1 a 16                                                                     | `3`                                   | Bloques a cada lado del jugador                                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.height`              | no           | número entero de 0 a 2                                                                      | `1`                                   | Bloques por encima y por debajo de los pies del jugador                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.blocks`              | no           | lista de ids de bloque o `#nombre`                                                          | cultivos y brotes                     | Las plantas que crecen (`#nombre` es una etiqueta de bloque)                                                                                                                                                                                                                                                                                                                                                              |
| `environments.<name>.growth.sneak.except`              | no           | lista de ids de bloque o `#nombre`                                                          | ninguno                               | Bloques que nunca crecen                                                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.growth.sneak.mode`                | no           | `"bonemeal"`, `"tick"`, `"auto"`                                                            | `"bonemeal"`                          | Crecimiento con harina de hueso, ticks aleatorios, o harina de hueso donde funciona y ticks aleatorios en el resto                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.ticks`               | no           | número entero de 1 a 16                                                                     | `1`                                   | Ticks aleatorios por planta en modo `tick` y `auto`                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.growth.sneak.hunger`              | no           | número de 0 a 20                                                                            | `0`                                   | Puntos de comida que cuesta una agachada que hizo crecer algo; por debajo de esto la agachada se ignora                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.growth.sneak.cooldown`            | no           | número entero de 4 a 600                                                                    | `10`                                  | Ticks entre dos agachadas que cuentan                                                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.growth.sneak.most`                | no           | número entero de 1 a 256                                                                    | `64`                                  | Máximo de plantas que crecen por agachada                                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.particles`           | no           | `true` o `false`                                                                            | `true`                                | `true`: destello de harina de hueso en las plantas que crecen. `false`: sin destello                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.sound`               | no           | `true` o `false`                                                                            | `false`                               | `true`: sonido de harina de hueso en las plantas que crecen. `false`: sin sonido                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.gameModes`           | no           | lista de `survival`, `creative`, `adventure`                                                | los tres                              | Modos de juego cuyas agachadas cuentan                                                                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.growth.sneak.items`               | no           | lista de ids de objeto o `#nombre`                                                          | ninguno                               | La agachada cuenta solo si se sostiene uno en alguna mano (`#nombre` es una etiqueta de objeto)                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.growth.sneak.equipment`           | no           | objeto de `head`, `chest`, `legs`, `feet`, `mainhand`, `offhand` a id de objeto o `#nombre` | ninguno                               | Cada ranura indicada debe tener una coincidencia                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.growth.sneak.enchantment`         | no           | id de encantamiento                                                                         | ninguno                               | Cada objeto coincidente debe tenerlo                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.growth.sneak.damage`              | no           | número entero de 0 a 64                                                                     | `0`                                   | Durabilidad quitada a cada objeto coincidente por planta que crece                                                                                                                                                                                                                                                                                                                                                        |
| `environments.<name>.growth.sneak.grass`               | no           | `true` o `false`                                                                            | `false`                               | `true`: con un bloque de hierba en la mano secundaria, la tierra en el alcance se convierte en hierba. `false`: la tierra no se convierte                                                                                                                                                                                                                                                                                 |
| `environments.<name>.growth.sneak.toggle`              | no           | `true` o `false`                                                                            | `false`                               | `true`: los jugadores pueden activar y desactivar el efecto para sí mismos con `/rdplserver sneak`. `false`: los jugadores no pueden cambiarlo                                                                                                                                                                                                                                                                            |
| `environments.<name>.mobs`                             | no           | objeto                                                                                      | ninguno                               | Cambia los mobs mientras el entorno está activado                                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.mobs.entities`                    | no           | lista de ids de entidad o tipos                                                             | `["#monster"]`                        | Ids como `minecraft:zombie`, o `#monster`, `#creature`, `#ambient`, `#water_creature` o `#skeleton`                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.mobs.except`                      | no           | lista de ids de entidad o tipos                                                             | ninguno                               | Mobs que el bloque no cambia, aunque `entities` los incluya                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.fireImmune`                  | no           | true o false                                                                                | `false`                               | `true`: los mobs no se prenden fuego mientras el entorno está activo                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.health`                      | no           | número mayor que 0                                                                          | `1`                                   | Multiplica la salud máxima                                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.damage`                      | no           | número de 0 o más                                                                           | `1`                                   | Multiplica el daño del ataque cuerpo a cuerpo                                                                                                                                                                                                                                                                                                                                                                             |
| `environments.<name>.mobs.speed`                       | no           | número de 0 o más                                                                           | `1`                                   | Multiplica la velocidad al caminar; `0` deja al mob inmóvil                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.mobs.equipment`                   | no           | objeto de ranura a objeto                                                                   | ninguno                               | Ranuras `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`; solo se llena una ranura vacía                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.mobs.equipment.<slot>.item`       | sí           | id de objeto                                                                                | ninguno                               | El objeto que se da                                                                                                                                                                                                                                                                                                                                                                                                       |
| `environments.<name>.mobs.equipment.<slot>.dropChance` | no           | número de 0 a 1                                                                             | `0.085`                               | Probabilidad de que el objeto se suelte al morir el mob                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.mobs.effects`                     | no           | lista de objetos                                                                            | ninguno                               | Efectos de poción que llevan los mobs mientras el entorno está activo                                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.mobs.vanish`                      | no           | true o false                                                                                | `false`                               | `true`: los mobs desaparecen al terminar el entorno, salvo los que nunca desaparecen solos                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.mobs.targets`                     | no           | lista de ids de entidad                                                                     | ninguno                               | Mobs, o `minecraft:player`, a los que los mobs persiguen mientras el entorno está activo                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.mobs.effectPool`                  | no           | objeto                                                                                      | ninguno                               | Da a cada mob como mucho un efecto elegido al azar de `effects`, una vez, cuando el entorno lo alcanza por primera vez; como `effects`, dura lo que el entorno, y un mob que ya tiene esa poción conserva la suya                                                                                                                                                                                                         |
| `environments.<name>.mobs.effectPool.chance`           | no           | número 0 a 1                                                                                | `1`                                   | La probabilidad de que un mob reciba algún efecto del conjunto. `0.45` deja sin ninguno al 55 por ciento de los mobs                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.mobs.effectPool.effects`          | sí           | lista de objetos                                                                            | ninguno                               | El conjunto. Cada entrada admite `potion` (obligatorio), `amplifier` (0 a 255, por defecto `0`) y `weight` (número entero desde 1, por defecto `1`); una entrada se elige en proporción a su peso                                                                                                                                                                                                                         |
| `environments.<name>.loot`                             | no           | objeto de id de tabla a id de tabla                                                         | ninguno                               | Cambia cada tabla nombrada por la indicada mientras el entorno está activo                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.trades`                           | no           | lista de comercios                                                                          | ninguno                               | Entradas como en [Comercio](04-crafting-loot-and-trade.md#comercio); los aldeanos de una profesión enumerada ofrecen solo estos, hasta su nivel                                                                                                                                                                                                                                                                           |
| `environments.<name>.trades[].profession`              | sí           | id de profesión                                                                             | ninguno                               | Con `career`, `level`, `buy`, `buySecondary`, `sell` y `maxUses` como en [Comercio](04-crafting-loot-and-trade.md#comercio)                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules`                            | no           | objeto                                                                                      | ninguno                               | Reglas del mundo mientras el entorno está activo                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.dayLength`                  | no           | entero mayor que 0                                                                          | propia                                | Duración de un día, solo para toda la dimensión                                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.weather`                    | no           | `clear`, `rain`, `thunder`                                                                  | ninguno                               | Mantiene el clima, solo para toda la dimensión                                                                                                                                                                                                                                                                                                                                                                            |
| `environments.<name>.rules.weatherSpeed`               | no           | número, de 0 a 100                                                                          | `1`                                   | Qué tan rápido cambia el clima, solo para toda la dimensión                                                                                                                                                                                                                                                                                                                                                               |
| `environments.<name>.rules.thunderSpeed`               | no           | número, 0 a 100                                                                             | `1`                                   | Qué tan rápido se agota la calma entre tormentas; `0` no inicia ninguna; solo para toda la dimensión, así que por estación en un entorno de estación sin `biomes`                                                                                                                                                                                                                                                         |
| `environments.<name>.rules.difficulty`                 | no           | `peaceful`…`hard`                                                                           | ninguno                               | Dificultad, solo para toda la dimensión                                                                                                                                                                                                                                                                                                                                                                                   |
| `environments.<name>.rules.localDifficulty`            | no           | número, de 0 a 6.75                                                                         | de vanilla                            | Dificultad local                                                                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.sleep`                      | no           | booleano                                                                                    | `true`                                | `true`: los jugadores pueden dormir. `false`: nadie puede dormir                                                                                                                                                                                                                                                                                                                                                          |
| `environments.<name>.rules.wakeAt`                     | no           | entero, de 0 a 23999                                                                        | `0`                                   | Hora del día en que termina el sueño, solo para toda la dimensión                                                                                                                                                                                                                                                                                                                                                         |
| `environments.<name>.rules.gameRules`                  | no           | objeto de regla de juego a valor                                                            | ninguno                               | Reglas de juego mientras el entorno está activo, solo para toda la dimensión; un cambio guardado de `/gamerule` por un op prevalece                                                                                                                                                                                                                                                                                       |
| `environments.<name>.rules.daylight`                   | no           | número, 0 a 1                                                                               | `1`                                   | Escala el brillo del sol tal como lo calcula el servidor; `0` hace que el día cuente como noche para mobs, camas y sensores, solo para toda la dimensión                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.rain`                       | no           | `default`, `never`, `always`                                                                | `default`                             | Dónde llueve mientras el entorno está activo; sigue a `biomes`. `never`: aquí no cae lluvia. `always`: cuando llueve en el mundo también llueve aquí, en cualquier bioma y nunca en forma de nieve. El tiempo en sí no cambia                                                                                                                                                                                             |
| `environments.<name>.rules.snow`                       | no           | objeto                                                                                      | ninguno                               | Nieve y hielo mientras el entorno está activo; sigue a `biomes`                                                                                                                                                                                                                                                                                                                                                           |
| `environments.<name>.rules.snow.place`                 | no           | `default`, `biome`, `any`, `never`                                                          | `default`                             | Dónde se acumula la nieve: como dice la dimensión, solo con la prueba de bioma frío, en todos los biomas o en ninguno                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.rules.snow.freeze`                | no           | `default`, `biome`, `any`, `never`                                                          | `default`                             | Lo mismo para el agua que se congela                                                                                                                                                                                                                                                                                                                                                                                      |
| `environments.<name>.rules.snow.whenDry`               | no           | booleano                                                                                    | `false`                               | `true`: la nieve también se acumula sin lluvia, alrededor de los jugadores. `false`: la nieve se acumula solo con lluvia                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.rules.snow.melt`                  | no           | `never`, `always`, `warm`                                                                   | `never`                               | `always` derrite los `meltBlocks` alrededor de los jugadores, sin importar la luz ni el bioma. `warm` los derrite solo donde la temperatura, contando la altura y `chill`, es de al menos 0.15, así que las cumbres altas conservan su nieve                                                                                                                                                                              |
| `environments.<name>.rules.snow.meltChance`            | no           | número mayor que 0, hasta 1                                                                 | `0.0625`                              | Qué probabilidad tiene una columna revisada de derretirse                                                                                                                                                                                                                                                                                                                                                                 |
| `environments.<name>.rules.snow.meltArea`              | no           | `players`, `loaded`                                                                         | `players`                             | `players` deshiela alrededor de los jugadores; `loaded` deshiela en cada chunk cargado                                                                                                                                                                                                                                                                                                                                    |
| `environments.<name>.rules.snow.meltBlocks`            | no           | lista de ID de bloque                                                                       | `["minecraft:snow", "minecraft:ice"]` | Lo que se derrite: una capa de nieve pierde una capa, el hielo se convierte en agua (en nada con `waterVaporizes`), cualquier otro bloque se quita                                                                                                                                                                                                                                                                        |
| `environments.<name>.raids`                            | no           | objeto                                                                                      | ninguno                               | Cambia los asaltos: `every`, `start`, `waves` y `points`                                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.raids.every`                      | no           | entero mayor que 0                                                                          | ninguno                               | Ticks que un jugador pasa aquí antes de que un asalto empiece en él. Necesita `start`                                                                                                                                                                                                                                                                                                                                     |
| `environments.<name>.raids.start`                      | con `every`  | id de asalto o lista de ids                                                                 | ninguno                               | El asalto que inicia el reloj, o los asaltos entre los que elige al azar                                                                                                                                                                                                                                                                                                                                                  |
| `environments.<name>.raids.waves`                      | no           | número mayor que 0, hasta 100                                                               | `1`                                   | Multiplica cuántas oleadas envía un asalto                                                                                                                                                                                                                                                                                                                                                                                |
| `environments.<name>.raids.points`                     | no           | número, de 0 a 100                                                                          | `1`                                   | Multiplica los puntos que paga un asalto ganado                                                                                                                                                                                                                                                                                                                                                                           |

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
    "autumnlocal": { "biomes": ["minecraft:plains"], "sky": { "grassTint": "#E0A040", "foliageTint": "#FF0000" } },
    "winter": { "growth": { "crops": 0.0 }, "sky": { "snowColor": "#D8E8FF" } }
  }
}
```

Cada entrada de `order` nombra un entorno, o una lista de nombres que se cambian juntos, y las entradas se turnan, cada una durante `days` días, antes de que el ciclo empiece de nuevo. Una lista solo puede contener un entorno que cubra toda la dimensión; los demás necesitan `biomes`, como `autumnlocal` arriba. El bloque `environments` debe estar en el mismo archivo de dimensión.

Un día son 24000 ticks del reloj del mundo principal, el mismo día que cuenta el disparador de tarjetas `day`, sea cual sea la dimensión con estaciones. El día 0 empieza la primera estación. El servidor comprueba una vez por segundo, esté la dimensión cargada o no: cuando la estación cambia, desactiva los entornos de la anterior y activa los de la siguiente, y registra `Dimension X enters the season 'name' on day N`, con el primer nombre de la entrada. Solo toca los nombres que aparecen en `order`.

Un comando o una cama que mueva el reloj mueve también la estación, y un mundo se carga en la estación a la que pertenece su día. Un entorno activado a mano se mantiene hasta el siguiente cambio de estación. Un entorno de bioma se superpone a los ajustes propios de la dimensión, no a la estación, así que repite cualquier tinte que quiera conservar. `rules.weatherSpeed` solo actúa en el mundo principal o en una dimensión con `weather.cycle`.

Una pista da a un grupo de biomas un ciclo propio, en lugar de `order`:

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

`exclude` enumera biomas, por nombre o `#tag` como lo hace `biomes`, en los que los entornos de estación no se aplican al crecimiento de las plantas ni al tinte de la hierba, el follaje y el abedul: ni velocidad de crecimiento por una estación, sea la propia, la de una pista o la de un entorno de bioma, ni el color de bioma normal. El tinte propio de la dimensión y un entorno que cambies a mano siguen aplicándose, y el cielo sigue a la estación como antes. Lo mismo ocurre con los bloques `rules`, `spawning` y `raids` de la estación, salvo que `excludeRules` sea `true`: entonces los biomas excluidos tampoco toman ninguno de ellos de una estación. `exclude` gana a una pista que nombre el mismo bioma.

```json
{
  "seasons": { "days": 2, "order": ["spring", "winter"], "exclude": ["#minecraft:is_ocean"], "excludeRules": true }
}
```

| Clave                  | Obligatorio   | Valor                                               | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                 |
| ---------------------- | ------------- | --------------------------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasons`              | no            | objeto                                              | ninguno     | Activa y desactiva los entornos de la dimensión en un ciclo anual                                                                                                                                                                                                                                                                                        |
| `seasons.days`         | con `seasons` | entero mayor que 0                                  | ninguno     | Días que dura cada estación                                                                                                                                                                                                                                                                                                                              |
| `seasons.start`        | no            | número entero                                       | 0           | Días en que se adelanta el ciclo; un valor negativo lo retrasa                                                                                                                                                                                                                                                                                           |
| `seasons.clock`        | no            | `worldTime`, `totalTime`, `ownDay`                  | `worldTime` | Con qué cuentan los días las estaciones: el tiempo del overworld, los ticks que ha ejecutado el mundo, o un contador de días propio guardado                                                                                                                                                                                                             |
| `seasons.tracks`       | no            | lista de objetos de pista                           | ninguno     | Biomas que siguen un ciclo propio. Cada pista tiene `biomes` (obligatorio, una lista de ids de bioma), `days` (mayor que 0, por defecto `seasons.days`) y `order` (obligatorio, como en `seasons.order`). Un entorno que nombre una pista no puede estar también en `seasons.order` ni en otra pista; una pista que incumpla esto se registra y se omite |
| `seasons.order`        | con `seasons` | lista de nombres de entornos o de listas de nombres | ninguno     | Las estaciones por turnos. Una entrada que es lista cambia sus entornos juntos                                                                                                                                                                                                                                                                           |
| `seasons.exclude`      | no            | lista de nombres de bioma                           | ninguno     | Biomas donde las estaciones no cambian la velocidad de crecimiento ni el tinte de la hierba, el follaje y el abedul                                                                                                                                                                                                                                      |
| `seasons.excludeRules` | no            | booleano                                            | `false`     | `true`: los bloques `rules`, `spawning` y `raids` de una estación también se dejan fuera de los biomas excluidos. `false`: se aplican                                                                                                                                                                                                                    |

### Reloj de estaciones

*ítems*

Un ítem con `seasonClock` es un reloj de estaciones. Su modelo lee la estación con dos predicados, y un clic derecho le dice a quien lo sostiene la estación y el día en que va.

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

Y su modelo, `assets/mypack/models/item/season_clock.json`, con un fotograma para cada una de cuatro estaciones:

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

| Clave                   | Obligatorio | Valor           | Por defecto             | Qué hace                                                                                                                     |
| ----------------------- | ----------- | --------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `seasonClock`           | no          | `true` u objeto | ninguno                 | Convierte el ítem en un reloj de estaciones. `true` lee la dimensión en la que está quien lo sostiene                        |
| `seasonClock.dimension` | no          | id de dimensión | la de quien lo sostiene | De qué dimensión muestra las estaciones                                                                                      |
| `seasonClock.message`   | no          | booleano        | `true`                  | `true`: un clic derecho le dice a quien lo sostiene la estación y el día en que va. `false`: un clic derecho no le dice nada |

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
    "dimension": "minecraft:overworld",
    "output": { "spring": 3, "summer": 6, "autumn": 9, "winter": 12 }
  },
  "variants": { "season_sensor": { "hardness": 1.0, "resistance": 5 } }
}
```

Y su blockstate, `assets/mypack/blockstates/season_sensor.json`, con una entrada para cada potencia de 0 a 15:

```json
{
  "variants": {
    "power=0": { "model": "mypack:block/season_sensor_0" },
    "power=1": { "model": "mypack:block/season_sensor_1" },
    "power=15": { "model": "mypack:block/season_sensor_15" }
  }
}
```

| Clave                    | Obligatorio  | Valor                                           | Por defecto                           | Qué hace                                                                                                                                                         |
| ------------------------ | ------------ | ----------------------------------------------- | ------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seasonSensor`           | con ese tipo | objeto                                          | ninguno                               | Un bloque que da señal de redstone según la estación                                                                                                             |
| `seasonSensor.dimension` | no           | id de dimensión                                 | la del propio bloque                  | De qué dimensión lee las estaciones                                                                                                                              |
| `seasonSensor.output`    | no           | objeto, nombre de estación a potencia de 1 a 15 | reparto uniforme entre las estaciones | La potencia de cada estación. A una estación omitida le toca `(índice + 1) * 15 / cantidad`, redondeado hacia abajo, así que cuatro estaciones dan 3, 7, 11 y 15 |
| `seasonSensor.others`    | no           | entero, de 0 a 15                               | el reparto uniforme                   | La potencia de cada estación que `output` deja fuera. `0` no les da ninguna                                                                                      |

La potencia es el estado de bloque `power`, así que el blockstate necesita una variante para cada uno de sus 16 valores. Una dimensión sin estaciones lo deja en 0. Una estación de `output` se nombra como el primer entorno de su entrada en `order`.

### Planetas de Ad Astra

*dimensiones*

`<namespace>/dimensions/*.json`

Un bloque `adastra` en un archivo de dimensión convierte esa dimensión en un planeta o una luna de la pantalla de planetas de Ad Astra, para que un cohete pueda volar hasta ella. Esto necesita Ad Astra instalado y no hace nada sin él: el bloque se salta y el registro lo dice. Solo toma el bloque una dimensión que el propio pack crea, no una existente como `minecraft:overworld`. Todo lo que queda fuera del bloque, el cielo, la física, la hora y el clima, sigue siendo de la dimensión y funciona igual con o sin Ad Astra. `RDPLExampleAdAstra.zip` (espacio de nombres `rdplplanets`) trae un pack que funciona.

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

| Clave            | Obligatorio   | Valor                       | Por defecto           | Qué hace                                                                                                                                                                                                                                                                       |
| ---------------- | ------------- | --------------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `kind`           | no            | `planet`, `moon`, `station` | `planet`              | Qué es la dimensión. Una [estación](#estaciones-espaciales-de-ad-astra) tiene su propia sección. `asteroids` se salta, ya que Ad Astra no tiene dimensión de asteroides                                                                                                        |
| `parent`         | para una luna | nombre                      | `sol` para un planeta | El sistema estelar de un planeta: `sol` para el Sistema Solar propio de Ad Astra, o un [sistema estelar del pack](#sistemas-estelares-de-ad-astra) por id (`mypack:ember`) o por ruta dentro del espacio de nombres de la dimensión. El planeta de una luna, por id o por ruta |
| `tier`           | no            | entero                      | `1`                   | El nivel de cohete que necesita el planeta                                                                                                                                                                                                                                     |
| `minTier`        | no            | entero                      | `tier`                | El nivel de cohete más bajo que puede aterrizar. Si se ponen los dos, este decide                                                                                                                                                                                              |
| `reachable`      | no            | booleano                    | `true`                | `true`: se escribe un planeta, así que sale en la pantalla de planetas y un cohete puede ir allí. `false`: no se escribe ningún planeta, así que no sale en la pantalla de planetas y ningún cohete va allí. Aun así ocupa su lugar en el mapa                                 |
| `launchFrom`     | no            | lista de ids de dimensión   | ninguno               | Más dimensiones desde las que un cohete puede despegar para llegar a este planeta. Una entrada que no es un id se ignora con un error                                                                                                                                          |
| `solarEnergy`    | no            | decimal, 0 o más            | `1.0`                 | Producción de los paneles solares. `1.0` es la del Overworld                                                                                                                                                                                                                   |
| `exitHeight`     | no            | entero, mayor que 0         | véase abajo           | La altura a la que un cohete que sale de esta dimensión la deja                                                                                                                                                                                                                |
| `landingHeight`  | no            | entero, mayor que 0         | véase abajo           | La altura a la que llega el jugador                                                                                                                                                                                                                                            |
| `fuelMultiplier` | no            | decimal, 0 o más            | `1.0`                 | Combustible que gasta un cohete al despegar desde aquí                                                                                                                                                                                                                         |

El bloque admite también las [claves de mapa](#claves-de-mapa-ad-astra), que colocan el cuerpo en el mapa de su sistema estelar.

| Clave de `atmosphere` | Obligatorio | Valor              | Por defecto | Qué hace                                                                                                                                                                                                                                                               |
| --------------------- | ----------- | ------------------ | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `breathable`          | no          | booleano           | `false`     | `true`: los jugadores respiran sin traje. `false`: necesitan traje                                                                                                                                                                                                     |
| `temperature`         | no          | decimal, de -1 a 1 | `0`         | `0` son 22 grados Celsius, `1` son 71 y `-1` son -51, y los valores intermedios se reparten por igual a cada lado. Más allá de ese rango se mantiene en el extremo                                                                                                     |
| `corrosive`           | no          | booleano           | `false`     | `true`: cae lluvia ácida. Los biomas de la dimensión se suman a la etiqueta `ad_astra:has_acid_rain` de Ad Astra, así que `biomes.source` debe ser `single` o `list`; con cualquier otra fuente no se suma ninguno y el registro lo dice. `false`: no cae lluvia ácida |

La gravedad es el `physics.gravity` propio de la dimensión por 9.807, y Ad Astra la aplica. Cada planeta o luna obtiene también una dimensión de órbita vacía, `<namespace>:<path>_orbit`, a la que un cohete llega subiendo: sin oxígeno, sin gravedad, a -270 grados y con una potencia solar de 32. Un cuerpo que no se puede escribir, porque su dimensión no la genera el pack o porque su órbita no se puede crear, no obtiene planeta, y el registro dice por qué.

**Alturas.** Ad Astra usa una sola altura fija, 600 (su ajuste `atmosphereLeave`), para salir de un planeta, aterrizar, llegar desde la órbita y caer fuera de ella. Un `exitHeight` o un `landingHeight` que falten valen lo mayor entre 600 y el tope de construcción de la dimensión más 280, lo que mantiene el cohete de una dimensión alta por encima de su límite de construcción. Un valor de 0 o menos se registra y se usa el valor por defecto. El ocultamiento es solo visual: con un `exitHeight` por encima de 600, el cohete y quien va dentro no se dibujan entre 600 y esa altura, y con uno por debajo de 600 nunca se ocultan.

**Nombres.** Ad Astra muestra un planeta con la clave de idioma `planet.<namespace>.<path>`, y su órbita con `planet.<namespace>.<path>_orbit`. Un sistema estelar toma `solar_system.<namespace>.<path>`. Ponlas en el archivo de idioma del pack.

### Sistemas estelares de Ad Astra

*dimensiones*

`<namespace>/celestial/*.json`

Un archivo aquí es un sistema estelar, o un planeta, una luna o un cinturón de asteroides que se sitúa en el mapa de un sistema estelar del pack sin ningún lugar donde aterrizar. Esto necesita Ad Astra instalado y no hace nada sin él: los archivos se ignoran. Un cuerpo en el que se puede aterrizar es una dimensión con un [bloque `adastra`](#planetas-de-ad-astra), que se coloca sola con las mismas claves de mapa. Las adiciones al mapa solo se dibujan en los sistemas estelares del pack. Alrededor de `sol`, Ad Astra dibuja su propio Sistema Solar a partir de sus datos de planetas, así que un cuerpo que solo existe en el mapa no se dibuja allí.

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

| Clave      | Obligatorio | Valor                                             | Por defecto | Qué hace                                                                                                                                        |
| ---------- | ----------- | ------------------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`     | sí          | `system`, `planet`, `moon`                        |             | Lo que crea el archivo. `subsystem` y `override` se saltan con una nota en el registro, y cualquier otro valor se deja fuera del mapa           |
| `star`     | no          | objeto                                            |             | La estrella de un sistema, dibujada en su centro. Admite `icon`, por defecto la imagen del sol de Ad Astra, y `relativeSize`, por defecto `1.0` |
| `requires` | no          | lista de ids de mod o espacios de nombres de pack | ninguno     | El archivo se salta a menos que estén todos presentes                                                                                           |

Un `system` admite también `name` y `ringColor`. Un planeta o una luna toman las claves de mapa de abajo. Un cuerpo cuyo sistema estelar no define ningún archivo de `celestial/` se deja fuera del mapa, y el registro lo dice. Las claves escritas para 1.12.2 que esta versión no lee (`galaxy`, `galaxyImage`, `mapPosition`, `subsystem`, `scaledDistance`, `galaxyspace`, `extraplanets`) se saltan con una nota en el registro.

### Claves de mapa (Ad Astra)

*dimensiones*

Cada cuerpo, ya sea un archivo de `celestial/` o el bloque `adastra` de una dimensión, se coloca en el mapa con estas claves.

| Clave          | Obligatorio   | Valor                | Por defecto                                  | Qué hace                                                                                                                                                                                                                   |
| -------------- | ------------- | -------------------- | -------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`         | no            | texto                | el nombre del archivo o de la dimensión      | Lo que un `parent` puede nombrar, además de su id y su ruta. Un nombre vacío deja el cuerpo fuera del mapa                                                                                                                 |
| `parent`       | para una luna | nombre               | `sol` para un planeta                        | El sistema estelar que orbita un planeta, o el planeta que orbita una luna, por id, ruta o `name`. Una luna sin padre se deja fuera del mapa                                                                               |
| `icon`         | no            | ruta de textura      | la imagen de Marte de Ad Astra, o la de luna | La imagen en el mapa                                                                                                                                                                                                       |
| `relativeSize` | no            | decimal              | `1.0`, una luna `0.2667`                     | Su tamaño en el mapa                                                                                                                                                                                                       |
| `distance`     | no            | decimal              | `1.0`, una luna `13`                         | A qué distancia orbita                                                                                                                                                                                                     |
| `orbitTime`    | no            | decimal              | `1.0`, una luna `100`                        | Cuánto tarda una órbita en el mapa. `0` o menos lo deja quieto                                                                                                                                                             |
| `phaseShift`   | no            | decimal, en radianes | `0`                                          | Por dónde de su órbita empieza                                                                                                                                                                                             |
| `ring`         | no            | ruta de textura      | ninguno                                      | Imagen de un anillo solo, vista inclinada y más ancha que alta, que se dibuja alrededor del cuerpo en el mapa, por detrás y por delante                                                                                    |
| `ringSize`     | no            | decimal, desde 0.1   | `2.5`                                        | Ancho del anillo como múltiplo del ancho del cuerpo en el mapa                                                                                                                                                             |
| `ringFront`    | no            | texto                | `bottom`                                     | Qué mitad de la imagen de `ring` pasa delante del cuerpo: `bottom`, `top`, `left` o `right`. Cualquier otro valor se registra y se usa `bottom`                                                                            |
| `ringColor`    | no            | color hexadecimal    | `19E599`                                     | La línea de la órbita                                                                                                                                                                                                      |
| `beltWidth`    | no            | decimal, desde 0     | `0`                                          | Por encima de `0` el cuerpo es un cinturón de asteroides: una franja de ese ancho, en las unidades de `distance`, centrada en su órbita y con borde y relleno en `ringColor`, sin cuerpo dibujado y sin nada que la orbite |

**Cinturones de asteroides.** Ad Astra no tiene dimensión de asteroides, así que un cinturón solo se dibuja en el mapa. Pon a un archivo de `celestial/` un `beltWidth`, como en el último ejemplo de arriba. Una dimensión cuyo bloque `adastra` dice `"kind": "asteroids"` se salta como planeta, y la propia dimensión sigue cargando como una dimensión normal.

### Estaciones espaciales de Ad Astra

*dimensiones*

`<namespace>/dimensions/*.json`

Un archivo de dimensión cuyo bloque `adastra` tiene `kind: "station"` permite a los jugadores construir una estación espacial en órbita alrededor de un planeta o una luna del pack, mediante el botón "+" de la pantalla de planetas de Ad Astra. Esto necesita Ad Astra instalado y no hace nada sin él: el bloque se salta y el registro lo dice.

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

| Clave       | Obligatorio | Valor                            | Por defecto                                     | Qué hace                                                                                                              |
| ----------- | ----------- | -------------------------------- | ----------------------------------------------- | --------------------------------------------------------------------------------------------------------------------- |
| `kind`      | sí          | `station`                        |                                                 | Convierte el archivo en una estación                                                                                  |
| `parent`    | sí          | nombre                           |                                                 | El planeta o la luna que orbita: uno alcanzable que una dimensión del pack crea, por id o por ruta                    |
| `tier`      | no          | entero                           | el nivel del planeta padre                      | El nivel de cohete que llega a la estación                                                                            |
| `minTier`   | no          | entero                           | `tier`                                          | Lo mismo, y decide cuando se ponen los dos                                                                            |
| `recipe`    | no          | objeto de ingrediente y cantidad | la receta de estación `earth_orbit` de Ad Astra | Lo que cuesta construir la estación. Un ingrediente es `namespace:item` o `#namespace:tag`, y una cantidad es 1 o más |
| `structure` | no          | id de estructura                 | `ad_astra:space_station`                        | La estructura que se construye en órbita                                                                              |

El mundo de la estación es siempre un mundo de órbita vacío de RDPL con un rango de construcción de -64 a 320, así que `terrain` y `biomes` se ignoran con un error en el registro. La estación es una órbita como la de un planeta: sin oxígeno, sin gravedad, a -270 grados y con una potencia solar de 32. La clave de la dimensión es la de la estación, y su nombre sale de `planet.<namespace>.<path>`.

**Lo que una estación no hace.**

- Una estación no aparece en el mapa de Ad Astra. Ad Astra la lista en la página del planeta.
- Un id de ítem en una `recipe` solo se comprueba en su forma. Si un ítem es desconocido, Ad Astra rechaza la receta entera al recargar.
- Un ingrediente con metadatos (`namespace:item:meta`) o un nombre suelto de diccionario de minerales se rechaza, una clave a la vez, y el registro lo dice.
- `showName` y `checklist` no tienen efecto.
- Una estación rechazada, con un `parent` malo o una segunda en un padre que ya tiene una, se carga igual como dimensión vacía normal, sin entrada de planeta.

**Cielo.** Si no se toca, una estación recibe de Ad Astra este cielo:

| Parte         | Por defecto                                                                                            |
| ------------- | ------------------------------------------------------------------------------------------------------ |
| Sol           | El sol de Ad Astra, tamaño 9, que cruza el cielo con la hora del día                                   |
| Cuerpo padre  | El `icon` del mapa del padre, o la imagen de luna de Ad Astra si no tiene, tamaño 80, fijo en el cielo |
| Estrellas     | 13000, con brillo 0.6                                                                                  |
| Nubes         | Se dibujan                                                                                             |
| Niebla, clima | Ninguno                                                                                                |

Cuando la dimensión pone cualquier clave de aspecto del cielo, se dibuja el cielo de RDPL en su lugar y el pack dibuja el cuerpo padre con `sky.bodies`.

## Portales y puertas

*el mundo*

`<namespace>/blocks/*.json`

Un portal es una definición de bloque corriente, así que se aplica la misma regla de rutas y cada variante es un bloque de portal.

Un bloque `portal` lleva una sección `portal`:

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

| Clave             | Obligatorio | Valor                                              | Por defecto           | Qué hace                                                                                                                                                                                                                                                                                                                                |
| ----------------- | ----------- | -------------------------------------------------- | --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | sí          | id de dimensión                                    |                       | A dónde te envía                                                                                                                                                                                                                                                                                                                        |
| `returnDimension` | no          | id de dimensión                                    | `minecraft:overworld` | A dónde te devuelve, o el respaldo cuando `returnTo` es `origin` y el origen es desconocido o ya no existe                                                                                                                                                                                                                              |
| `returnTo`        | no          | `fixed` o `origin`                                 | `fixed`               | `fixed` siempre te devuelve a `returnDimension`. `origin` te devuelve a la dimensión de donde vienes, incluidos el Nether y el End                                                                                                                                                                                                      |
| `landing`         | no          | `surface` o `same`                                 | `surface`             | `surface` llega al bloque sólido más alto. `same` llega a la misma altura desde la que saliste, escalada como las dimensiones escalan las distancias, en una sala excavada alrededor del portal con un suelo debajo                                                                                                                     |
| `torches`         | no          | booleano                                           | `false`               | `true`: con `landing` en `same` y `platform` en `true`, se colocan dos antorchas en las esquinas de la sala de llegada. `false`: no se colocan antorchas                                                                                                                                                                                |
| `useRange`        | no          | entero, bloques                                    | `0`                   | Si es mayor que 0, el jugador debe estar a la altura del portal y dentro de tantos bloques de él para usarlo. `0` desactiva la regla                                                                                                                                                                                                    |
| `mounted`         | no          | booleano                                           | `true`                | `true`: un jugador montado en algo puede usarlo. `false`: no puede usarlo                                                                                                                                                                                                                                                               |
| `entities`        | no          | `players`, `all` o una lista de nombres de entidad | `players`             | Quién puede entrar. `players`: solo jugadores. `all`: cada entidad. Una lista como `["minecraft:pig"]`: jugadores y esas entidades. Las entidades que no son jugadores ignoran `allow`, `gate` y el mensaje de montura, y esperan `cooldown` antes de volver a pasar                                                                    |
| `gate`            | no          | nombre de puerta                                   | ninguno               | Una puerta que debe estar abierta para pasar                                                                                                                                                                                                                                                                                            |
| `cooldown`        | no          | entero, ticks                                      | `60`                  | Tiempo antes de que el mismo jugador pueda volver a usarlo                                                                                                                                                                                                                                                                              |
| `platform`        | no          | booleano                                           | `true`                | `true`: construye una plataforma de aterrizaje al llegar. Con `landing` en `same`, es el suelo de la sala de aterrizaje. `false`: no se construye ninguna                                                                                                                                                                               |
| `platformBlock`   | no          | nombre de bloque                                   | piedra                | De qué está hecha esa plataforma                                                                                                                                                                                                                                                                                                        |
| `sound`           | no          | nombre de sonido                                   | ninguno               | Suena al pasar. Consulta los [nombres de sonido](11-reference.md#listas-de-valores)                                                                                                                                                                                                                                                     |
| `owned`           | no          | booleano                                           | `true`                | `true`: solo puede romperlo quien lo encendió o construyó, y es inmune a las explosiones. `false`: cualquiera puede romperlo y no es inmune a las explosiones                                                                                                                                                                           |
| `walkIn`          | no          | booleano                                           | `false`               | `true`: entrar caminando en el bloque te transporta, como en un portal del Nether. `false`: se usa a mano                                                                                                                                                                                                                               |
| `allow`           | no          | `owner`, `team` o `everyone`                       | `everyone`            | Quién puede usarlo. `owner`: solo el jugador que lo encendió o construyó. `team`: el dueño y los jugadores del equipo del marcador del dueño. `everyone`: cualquier jugador. Un portal sin dueño registrado, como uno encendido por un fluido, admite a todos. A un jugador rechazado le aparece «Este portal pertenece a otro jugador» |

### Marcos de portal

*portales y puertas*

`<namespace>/portalframes/*.json`

La ruta del archivo es el nombre de registro del marco, que luego una dimensión nombra en `frames`.

Un marco es un dibujo de lo que el jugador tiene que construir, y nada más: indica qué bloques forman el borde y dónde está el hueco, y no dice nada de adónde lleva el portal. Es deliberado, porque una dimensión reclama un marco en lugar de poseerlo, y dos dimensiones pueden reclamar el mismo.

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

| Clave       | Obligatorio | Valor                             | Por defecto           | Qué hace                                                                                                               |
| ----------- | ----------- | --------------------------------- | --------------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `name`      | no          | cadena                            | el nombre del archivo | El nombre que se usa en el registro                                                                                    |
| `axis`      | no          | `vertical`, `horizontal` o `both` | `vertical`            | Si se alza como un portal del Nether, yace plano como un portal del End, o puede ser de cualquiera de las dos formas   |
| `legend`    | sí          | objeto de un carácter a un bloque | ninguno               | Los bloques que pueden usar las filas. Un nombre de bloque con estados se interpreta igual que en cualquier otro sitio |
| `rows`      | sí          | lista de cadenas                  | ninguno               | El dibujo, empezando por la fila superior                                                                              |
| `maxWidth`  | no          | entero                            | `21`                  | El hueco más ancho al que puede extenderse un `*`                                                                      |
| `maxHeight` | no          | entero                            | `21`                  | El hueco más alto al que puede extenderse un `*`                                                                       |

Tres caracteres no son bloques. `.` es el hueco donde se sitúa el portal, y un marco sin él se rechaza. Un espacio es una celda que al marco le da igual, así que un contorno en forma de L se dibuja dejando las esquinas en blanco. `*` repite: una fila formada solo por `*` repite la fila anterior tantas veces como haya construido el jugador, y un `*` dentro de una fila repite del mismo modo el carácter que lo precede. Puede repetirse cero veces, de modo que el dibujo leído tachando todos los `*` es lo más pequeño que se encenderá, y los máximos de arriba son lo más grande. Un dibujo sin ningún `*` es exacto, y el jugador debe construir eso y nada más.

Un marco vertical se encuentra en cualquiera de los dos ejes horizontales y en cualquier sentido, así que da igual hacia dónde mirara quien lo construyó. Uno horizontal se encuentra en los cuatro giros.

**El tamaño máximo lo decide el pack.** `maxWidth` y `maxHeight` son el hueco más grande al que se extenderá un `*`, y se acepta cualquier tamaño menor hasta el mínimo, de modo que un pack decide si su portal llega como máximo a los 21 de vanilla o a 4. El mínimo es un jugador: un marco vertical se rechaza salvo que su hueco pueda tener al menos 1 de ancho y 2 de alto, y uno horizontal al menos 1 por 1; un dibujo que nunca puede alcanzarlo se rechaza al cargar con una línea en el registro, en lugar de ser un marco que nadie puede atravesar.

**Un marco cuesta más de buscar cuanto más puede estirarse.** Si hay tanto un `*` de fila como un `*` de columna, se prueban todas las combinaciones hasta los dos máximos, así que un marco que se estira en ambos sentidos hasta 21 son 441 dibujos. La búsqueda desiste en lugar de quedarse colgada y lo indica en el registro, que es la señal para bajar un máximo o quitar uno de los estiramientos.

**Nada impide que un marco sea de obsidiana encendido con pedernal y acero, pero tiene prioridad.** Un marco se busca antes de que el ítem haga su propio trabajo, así que ese marco abre la dimensión del pack donde habría estado un portal del Nether. Elige otro bloque u otro encendedor para dejar en paz el portal de vanilla.

### Abrir una dimensión con un marco

*portales y puertas*

`<namespace>/dimensions/*.json`

Una dimensión se abre mediante un marco si lleva una sección `portal`. El marco y lo que lo enciende, juntos, son lo que elige la dimensión, así que una misma forma de marco puede llevar a varios sitios según con qué se encendió.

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

| Clave             | Obligatorio | Valor                                              | Por defecto                 | Qué hace                                                                                                                                                                                                                                                                              |
| ----------------- | ----------- | -------------------------------------------------- | --------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `frames`          | sí          | lista de nombres de marco                          | ninguno                     | Los marcos que abren esta dimensión                                                                                                                                                                                                                                                   |
| `ignitedBy`       | no          | nombre de ítem                                     | `minecraft:flint_and_steel` | Lo que sostiene un jugador para encender uno                                                                                                                                                                                                                                          |
| `ignitedByFluid`  | no          | nombre de bloque de fluido                         | ninguno                     | Un bloque de fluido que se asienta en la abertura del marco o fluye hacia ella enciende el portal. Con `ignitedBy` también fijado, cualquiera de los dos lo enciende. Sin `ignitedBy`, solo el fluido lo hace                                                                         |
| `lightGate`       | no          | nombre de puerta                                   | ninguno                     | Una puerta que debe estar abierta para el jugador que enciende el marco, o el marco no se enciende. Una dimensión con `lightGate` no puede encenderse con `ignitedByFluid`, ya que un fluido no tiene jugador que comprobar                                                           |
| `color`           | no          | color hexadecimal                                  | blanco                      | El color con el que se dibuja el portal                                                                                                                                                                                                                                               |
| `return`          | no          | `built`, `player` o `none`                         | `built`                     | Si se ofrece un camino de vuelta, lo construye el jugador, o no hay ninguno                                                                                                                                                                                                           |
| `gate`            | no          | nombre de puerta                                   | ninguno                     | Una puerta que debe estar abierta para pasar                                                                                                                                                                                                                                          |
| `cooldown`        | no          | entero, ticks                                      | `60`                        | Tiempo antes de que el mismo jugador pueda volver a pasar                                                                                                                                                                                                                             |
| `returnDimension` | no          | id de dimensión                                    | `minecraft:overworld`       | A dónde te devuelve, o el respaldo cuando `returnTo` es `origin` y el origen es desconocido o ya no existe                                                                                                                                                                            |
| `returnTo`        | no          | `fixed` o `origin`                                 | `fixed`                     | `fixed` te devuelve siempre a `returnDimension`. `origin` te devuelve a la dimensión de donde vienes, incluidos el Nether y el End                                                                                                                                                    |
| `landing`         | no          | `surface` o `same`                                 | `surface`                   | `surface` llega al bloque sólido más alto. `same` llega a la altura desde la que saliste, escalada como escalan las dimensiones la distancia, en una sala excavada alrededor del portal con suelo debajo                                                                              |
| `sameHeight`      | no          | `absolute` o `window`                              | `absolute`                  | Con `landing` `same`: `absolute` mantiene la altura desde la que saliste, dentro del suelo y el techo del mundo de llegada. `window` además suma el desplazamiento de terreno del mundo de llegada, para un mundo Rubic cuyo suelo queda más alto o más bajo que el mundo que dejaste |
| `avoidStructures` | no          | booleano                                           | `false`                     | `true`: la llegada se aleja de una estructura que reaparece y del sitio de un calabozo. `false`: puede caer dentro de una. En cualquier caso, una llegada nunca sobrescribe un cofre, un generador o un bloque irrompible, y se aparta cuando su marco lo haría                       |
| `torches`         | no          | booleano                                           | `false`                     | `true`: con `landing` en `same` y `platform` en `true`, dos antorchas en la sala. `false`: no se colocan antorchas                                                                                                                                                                    |
| `useRange`        | no          | entero, bloques                                    | `0`                         | Si es mayor que 0, el jugador debe estar cerca de la altura del portal para usarlo                                                                                                                                                                                                    |
| `mounted`         | no          | booleano                                           | `true`                      | `true`: un jugador montado en algo puede usarlo. `false`: no puede usarlo                                                                                                                                                                                                             |
| `entities`        | no          | `players`, `all` o una lista de nombres de entidad | `players`                   | Quién puede entrar. `players`: solo jugadores. `all`: cada entidad. Una lista como `["minecraft:pig"]`: jugadores y esas entidades. Las entidades que no son jugadores ignoran `allow` y `gate`                                                                                       |
| `platform`        | no          | booleano                                           | `true`                      | `true`: construye una plataforma de aterrizaje al llegar. Con `landing` en `same`, es el suelo de la sala de aterrizaje. `false`: no se construye ninguna                                                                                                                             |
| `platformBlock`   | no          | nombre de bloque                                   | piedra                      | De qué está hecha esa plataforma                                                                                                                                                                                                                                                      |
| `sound`           | no          | nombre de sonido                                   | ninguno                     | Suena al pasar. Consulta los [nombres de sonido](11-reference.md#listas-de-valores)                                                                                                                                                                                                   |
| `owned`           | no          | booleano                                           | `false`                     | `true`: solo puede romperlo quien lo encendió, y es inmune a las explosiones. `false`: cualquiera puede romperlo                                                                                                                                                                      |
| `allow`           | no          | `owner`, `team` o `everyone`                       | `everyone`                  | Quién puede usarlo. `owner`: solo el jugador que lo encendió. `team`: el dueño y los jugadores del equipo del marcador del dueño. `everyone`: cualquier jugador. Un portal sin jugador registrado admite a todos                                                                      |

El bloque que ocupa el hueco no lo escribe el pack. A una dimensión con una sección `portal` se le da uno propio, dibujado con la textura de portal del propio juego bajo `color`, que se atraviesa caminando en lugar de usarse a mano y que es irrompible. El color multiplica la textura, igual que un `tintindex`, de modo que `#C77DFF` conserva el violeta del Nether y `#4CFFB0` lo vuelve venenoso. Para un portal que no use en absoluto la textura de vanilla, escribe un bloque `portal` corriente propio con su propia textura, dibujada como [mapa de píxeles](03-blocks-and-items-1.md#texturas-escritas-como-mapas-de-píxeles) si quieres, donde `tint` puede degradar entre dos colores.

`return` decide qué ocurre al otro lado. `built` levanta el mismo marco, del tamaño que construyó el jugador, y lo enciende, que es como se comporta vanilla. `player` no construye nada pero permite encender allí el mismo marco, de modo que el camino de vuelta hay que encontrarlo y hacerlo. `none` se niega por completo a encender el marco en esa dimensión, y el viaje es solo de ida.

**Un marco, varias dimensiones.** El par formado por un marco y el ítem que lo enciende es lo que elige la dimensión, así que el mismo `standing_gate` encendido con pedernal y acero y encendido con un encendedor propio del pack abre dos lugares distintos, cada uno con su color. Que dos dimensiones reclamen el mismo marco *y* el mismo ítem es un error del pack: la segunda se rechaza y lo dice en el registro, en lugar de que una de ellas gane en silencio.

Romper cualquier bloque del marco apaga el portal, como en vanilla.

### Puertas

*portales y puertas*

`<namespace>/gates/*.json`

Una puerta sin `dimension` también puede ocultar un cuerpo celeste, véase [El renderizador del cielo](#el-renderizador-del-cielo).

La ruta del archivo es el nombre de registro de la puerta, que luego un portal nombra en `gate`.

Todas las claves, mostradas a la vez. Un archivo real escribe solo las que necesita.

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

| Clave             | Obligatorio | Valor                                             | Por defecto                      | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ----------------- | ----------- | ------------------------------------------------- | -------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`       | no          | id de dimensión                                   | ninguna                          | La dimensión que protege. Una puerta sin ella no protege ninguna dimensión y solo bloquea los [pasajes](03-blocks-and-items-1.md#pasajes) que la nombran                                                                                                                                                                                                                                                                                                                |
| `name`            | no          | cadena                                            | el nombre del archivo            | Se muestra al jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `scope`           | no          | `player`, `global`, `team`                        | `player`                         | Un jugador cada vez, todo el mundo a la vez, o todo el equipo de quien la abre (un equipo es un bando de la carpeta `<namespace>/teams` del paquete; los jugadores se unen si figuran en su `players`, con `/rdplserver team join <nombre>` salvo que el bando ponga `joinable` en false, con `/rdplserver team join` a secas al bando más pequeño con `balance`, o por el sorteo de `picks`, véase [Equipos](08-game-modes.md#quién-se-une))                           |
| `teamless`        | no          | `player`, `refuse`                                | `player`                         | Con el ámbito `team`, qué recibe un jugador sin equipo: un desbloqueo propio o el rechazo                                                                                                                                                                                                                                                                                                                                                                               |
| `open`            | no          | booleano                                          | `false`                          | `true`: empieza abierta. `false`: empieza cerrada                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `unlock`          | no          | objeto                                            |                                  | Lo que la abre. Véase más abajo                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `unlockedMessage` | no          | cadena                                            | `%dim% is now open`              | Se muestra cuando se abre                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `blockedMessage`  | no          | cadena                                            | `You need %item% to enter %dim%` | Se muestra cuando la puerta rechaza el paso                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `safeReturn`      | no          | booleano                                          | `false`                          | `true`: un jugador al que se hace volver se deja en un lugar seguro del mundo que intentó abandonar: junto a su cama o ancla de reaparición cargada allí si siguen en pie, y si no, en el punto de aparición de ese mundo. `false`: un jugador al que se hace volver no se mueve a un lugar seguro                                                                                                                                                                      |
| `requires`        | no          | lista de ids de mod o espacios de nombres de pack | ninguno                          | La puerta se omite salvo que estén presentes todos                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `portalBlocks`    | no          | lista de nombres de bloque                        | todos los portales               | Limita la puerta a estos bloques de portal, de modo que una dimensión pueda tener una entrada protegida y otra abierta                                                                                                                                                                                                                                                                                                                                                  |
| `environments`    | no          | lista de nombres de entorno                       | ninguno                          | La puerta rechaza salvo que uno de estos [entornos](#entornos) esté activo donde está el jugador; se lee cada vez que se comprueba la puerta. Vacío o ausente: sin comprobación. Se lee en la dimensión en la que está el jugador                                                                                                                                                                                                                                       |
| `stayMinutes`     | no          | entero                                            | ninguno                          | Un presupuesto de tiempo en minutos para el `dimension` de la puerta. El tiempo baja mientras el jugador está en esa dimensión, un segundo cada vez, y se guarda con el jugador entre desconexiones y reinicios. Cuando se agota, el jugador es expulsado, y un nuevo viaje a la dimensión se rechaza hasta que el presupuesto vuelva (véase `stayReset`). Necesita `dimension`; sin ella, o con un valor de 0 o menos, el log lo dice y la puerta no tiene presupuesto |
| `stayReset`       | no          | `never`, `day`, `visit`                           | `never`                          | Cuándo se devuelve el tiempo usado. `never`: no se devuelve. `day`: al empezar cada nuevo día del Overworld. `visit`: cada vez que el jugador ha estado fuera de la dimensión, así que cada visita empieza con el presupuesto completo. Cualquier otra palabra se registra en el log y se usa `never`                                                                                                                                                                   |
| `stayMessage`     | no          | cadena                                            | `%dim%: %time% left`             | Se muestra en la barra de acción según baja el presupuesto. `%dim%` es el `name` de la puerta y `%time%` el tiempo que queda en minutos y segundos, como `0:30`                                                                                                                                                                                                                                                                                                         |
| `stayWarn`        | no          | lista de enteros                                  | `[60, 30, 10, 5, 4, 3, 2, 1]`    | Los segundos que quedan en los que se muestra `stayMessage`. Una lista vacía no la muestra nunca. Una entrada que no es un número se omite                                                                                                                                                                                                                                                                                                                              |
| `onExpire`        | no          | objeto                                            | ninguno                          | Qué pasa cuando se agota el presupuesto. Véase abajo                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `seasonsIn`       | no          | nombre de dimensión                               | la del jugador                   | Solo con `seasons`: la dimensión del paquete cuyo reloj de estaciones se lee, como `mypack:ruby_realm`. Los entornos siempre se leen donde está el jugador                                                                                                                                                                                                                                                                                                              |
| `dropOnLeave`     | no          | `true` u objeto                                   | ninguno                          | Marca lo que un jugador obtiene en la dimensión y lo suelta cuando sale. `true` toma todos los valores por defecto de abajo. Necesita `dimension`; sin ella el log lo dice y no se marca nada                                                                                                                                                                                                                                                                           |
| `when`            | no          | objeto                                            | ninguno                          | Una condición como el `when` de una tarjeta, comprobada cuando el jugador intenta pasar. Su miembro `script` (`script` o `scriptFile`, con `args` e `include`) rechaza al jugador cuando el script devuelve un valor falso. Un script que falla no rechaza a nadie                                                                                                                                                                                                      |

`unlock` admite `hold` (un ítem que se debe sostener), `holdIn` (`inventory`, el valor por defecto, o `contents`: con `contents` el ítem también cuenta cuando está dentro de una bolsa u otro ítem contenedor que lleve el jugador, no solo suelto en el inventario), `consume` con `consumeCount` (`1`), `craft` (un ítem que debe haberse fabricado), `smelt` (un ítem sacado de un horno), `advancement` y `killed` (un nombre de entidad; la puerta se abre para quien mate una, de modo que un jefe puede guardar la llave de un mundo) con `killedCount` (`1`) cuando una no basta, contabilizado por jugador o para todo el mundo según indique el ámbito. `killedRank` (el nombre de un rango de mob) solo cuenta las muertes de un mob que sacó ese rango. Añadir `killedDrops` (un nombre de ítem) hace que las muertes contadas dejen ese ítem a los pies de quien mató en lugar de abrir la puerta, y reinicia la cuenta, de modo que una llave puede volver a ganarse y entregarse a alguien que nunca peleó por ella; condiciona la puerta a `hold` o `consume` de ese mismo ítem para convertirlo en la llave. `%item%`, `%mob%` y `%dim%` se rellenan por ti. Una llave que suelta un mob no necesita nada especial aquí: haz que el mob suelte el ítem y condiciona la puerta a `hold` o `consume`. `team`, y `objective` con `scoreAtLeast`, la abren para un jugador de ese equipo del marcador cuya puntuación en ese objetivo llegue al menos a ese valor, las mismas condiciones que admite `when` en una tarjeta; cada una funciona también por separado. Se comprueban cuando el jugador la cruza, y entonces la puerta se abre en su ámbito como con cualquier otro desbloqueo. Con el ámbito `team`, el desbloqueo pertenece al equipo de quien la abrió: pasan todos sus miembros, incluidos los que se unan más tarde, y un jugador sin equipo la desbloquea solo para sí mismo. `teamAndScore` decide cómo cuentan esas dos: `alone` (el valor por defecto) les permite abrir la puerta por sí solas, mientras que `with` las convierte en una condición más, de modo que la puerta solo se abre cuando se cumple otra clave de desbloqueo y el jugador además está en ese equipo con esa puntuación. `killedTally` con `team` suma juntas para `killedCount` todas las bajas del equipo de quien mata, en lugar de las de cada jugador por separado (`player`, el valor por defecto); quien no tiene equipo sigue contando solo. `teamless` con `refuse` rechaza en una puerta de ámbito `team` a un jugador sin equipo, en lugar de dejar que la desbloquee para sí mismo (`player`, el valor por defecto).

| Clave          | Tipo                     | Por defecto | Qué hace                                                                                                                                     |
| -------------- | ------------------------ | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `hold`         | id de objeto             | ninguno     | Un objeto que el jugador debe tener en la mano                                                                                               |
| `holdIn`       | `inventory` o `contents` | `inventory` | Dónde busca `hold`: `inventory` solo en el inventario del jugador, `contents` también dentro de una bolsa u otro objeto contenedor que lleve |
| `smelt`        | id de objeto             | ninguno     | Un objeto que el jugador debe sacar de un horno                                                                                              |
| `craft`        | id de objeto             | ninguno     | Un objeto que el jugador debe haber fabricado                                                                                                |
| `consume`      | id de objeto             | ninguno     | Un objeto que se quita al jugador para abrir la puerta                                                                                       |
| `consumeCount` | entero, 1 o más          | `1`         | Cuántos de `consume` se quitan                                                                                                               |
| `advancement`  | id de logro              | ninguno     | Un logro que el jugador debe tener                                                                                                           |
| `killed`       | id de entidad            | ninguno     | Una entidad cuyas muertes abren la puerta                                                                                                    |
| `killedCount`  | int, 1 o más             | `1`         | Cuántas muertes de `killed` hacen falta                                                                                                      |
| `killedRank`   | nombre de rango de mob   | ninguno     | Cuenta solo las muertes de un mob que tiró este rango                                                                                        |
| `killedDrops`  | id de objeto             | ninguno     | Hace que las muertes contadas suelten este objeto a los pies del cazador en lugar de abrir la puerta                                         |
| `team`         | nombre de equipo         | ninguno     | Un equipo del marcador en el que debe estar el jugador                                                                                       |
| `objective`    | nombre de objetivo       | ninguno     | El objetivo del marcador que comprueba `scoreAtLeast`                                                                                        |
| `scoreAtLeast` | entero                   | ninguno     | La puntuación mínima en `objective` que puede tener el jugador                                                                               |

`unlock` también admite `worn`, un nombre de ítem que el jugador debe llevar puesto: en las cuatro ranuras de armadura, o en una ranura de Curios cuando Curios está instalado. `worn` admite un id de ítem sin metadatos, y un ítem con datos cambiados cuenta solo cuando el nombre es un ítem simple. Mientras el jugador lo lleva puesto, la puerta está abierta para él. Por defecto, pasar por un portal o un pasaje mientras lleva el ítem también desbloquea la puerta para siempre en su ámbito, como cualquier otro desbloqueo. Poner `each` en `true` en `unlock` lo desactiva: el ítem tiene que llevarse puesto cada vez, no se recuerda nada, y quitárselo vuelve a cerrar la puerta. `%item%` en `blockedMessage` muestra el nombre del ítem cuando `worn` es lo único que pide la puerta. Un nombre de ítem que no existe se registra, y entonces la puerta no puede abrirse llevándolo puesto. `each` sin `worn` se registra y no hace nada.

```json
{
  "dimension": "mypack:ruby_world",
  "unlock": { "worn": "minecraft:iron_helmet", "each": true }
}
```

`unlock` también admite `data`, una comprobación o una lista de ellas como en [Datos sincronizados](05-creatures-and-hazards.md#datos-sincronizados). No abre la puerta: es una condición más que se comprueba cada vez que un jugador intenta cruzar, así que una puerta abierta, o ya desbloqueada para el jugador, sigue devolviéndole con `blockedMessage` mientras una comprobación falle.

**Tiempo límite.** `onExpire` admite estas claves. Sus miembros de script funcionan como en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición).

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

| Clave        | Obligatorio | Valor                         | Por defecto                | Qué hace                                                                                                                                                                                                                                                                                                                       |
| ------------ | ----------- | ----------------------------- | -------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `exit`       | no          | booleano                      | `true`                     | `true`: envía al jugador a su cama o al punto de aparición del mundo en el Overworld. Antes baja de cualquier vehículo, y los ítems del cofre de un vehículo se van con él. `false`: el jugador no se mueve. Si el traslado falla, el log avisa                                                                                |
| `function`   | no          | id de función                 | ninguno                    | Ejecuta esta función como el jugador, después del mensaje                                                                                                                                                                                                                                                                      |
| `script`     | no          | texto JavaScript              | ninguno                    | Script en línea que se ejecuta como el jugador cuando se agota el presupuesto, antes del mensaje y de `function`. Un script que devuelve `"cancel"` deja al jugador quedarse durante el resto de esa estancia: no lo envían fuera, y ni el mensaje ni `function` se ejecutan. Un script que falla se registra y no cambia nada |
| `scriptFile` | no          | archivo `.js` bajo `scripts/` | ninguno                    | Se ejecuta como `script`, desde un archivo del pack. Usa uno de `script` y `scriptFile`, no los dos                                                                                                                                                                                                                            |
| `args`       | no          | objeto                        | ninguno                    | Se pasa al script como `args`                                                                                                                                                                                                                                                                                                  |
| `include`    | no          | archivo o lista de archivos   | ninguno                    | Archivos `.js` bajo `scripts/` que se ejecutan primero, en el mismo ámbito que el script                                                                                                                                                                                                                                       |
| `message`    | no          | cadena                        | `Your time in %dim% is up` | Se muestra en la barra de acción cuando se agota el tiempo, y otra vez cada vez que un jugador intenta entrar mientras está agotado. `%dim%` es el `name` de la puerta. Vacío no muestra nada                                                                                                                                  |

**Botín que se queda.** Con `dropOnLeave`, un ítem que el jugador recoge, fabrica, funde o saca de un contenedor mientras está en la dimensión queda marcado. Cuando el jugador sale de la dimensión, cada ítem marcado que lleva se suelta donde estaba, con una pausa breve antes de poder recogerse de nuevo, y se muestra `message`. Un ítem marcado dentro de una caja de shulker u otro contenedor de ítems cuenta, y un bote o una vagoneta que lleve ítems marcados no puede salir. Un ítem marcado lleva una etiqueta hasta que se suelta, así que no se apila con uno sin marcar. Un jugador que muere con `keepInventory` activo suelta los ítems marcados donde murió. Lo que lleva el jugador incluye su inventario, armadura y manos, un cofre en el vehículo que monta, y las ranuras que usa Curios. `dropOnLeave` admite estas claves.

| Clave        | Obligatorio | Valor                     | Predeterminado                 | Qué hace                                                                                                                                                                                             |
| ------------ | ----------- | ------------------------- | ------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keep`       | no          | lista de nombres de ítems | ninguno                        | Ítems que nunca se marcan, escritos `modid:name`, y que coinciden con el ítem sea cual sea su dato. Un nombre que no es un ítem conocido, o que no tiene `modid:`, se registra en el log y se ignora |
| `enderChest` | no          | booleano                  | `true`                         | `true`: los ítems marcados del cofre de ender del jugador también se sueltan al salir. `false`: se quedan en él. Una muerte con `keepInventory` nunca suelta el cofre de ender                       |
| `message`    | no          | cadena                    | `Loot from %dim% stays behind` | Se muestra en la barra de acción cuando se suelta al menos un ítem. `%dim%` es el `name` de la puerta y `%count%` el número de ítems. Vacío no muestra nada                                          |

Las puertas también protegen las dimensiones del propio juego: una puerta cuya `dimension` sea `minecraft:the_nether` se interpone ante todos los portales del Nether.

**Puertas para pasajes.** Un [pasaje](03-blocks-and-items-1.md#pasajes) nombra una puerta en `gate` y sigue bloqueado para un jugador hasta que la puerta está abierta para él, con los mismos ámbitos, reglas de desbloqueo y mensajes que un portal. Indica la misma puerta en todos los pasajes de una red para bloquear la red como un todo. Para abrir una puerta gastando un ítem en un pasaje, incluye el bloque del pasaje en `portalBlocks` y da a la puerta un ítem `consume`. Esta puerta no tiene `dimension`, y un bloque de pasaje la nombra con `"gate": "mypack:northgate_network"`:

```json
{
  "name": "Northgate Network",
  "scope": "player",
  "unlock": { "consume": "minecraft:emerald", "consumeCount": 3 },
  "portalBlocks": ["mypack:northgate"]
}
```

`/rdplserver gate list` muestra `-` para una puerta sin dimensión.

**Ad Astra.** En 1.20.1 y 1.21.1, un planeta tras una puerta queda oculto en la pantalla de planetas de Ad Astra para un jugador al que la puerta le cierra el paso, y un aterrizaje allí se rechaza. Una construcción de estación tras una puerta la rechaza el servidor, aunque el botón "+" de la estación sigue dibujado mientras su padre tenga puerta. Véase [Planetas de Ad Astra](#planetas-de-ad-astra).

## El mundo profundo

*el mundo*

El Overworld puede ser más alto o más profundo de lo que el juego permite, y el espacio que se abre bajo el terreno se llena con una generación propia. Lo hacen cuatro claves de `terrain`, en el bloque `settings` de una plantilla de mundo como las demás; una dimensión de pack hace lo mismo con `minHeight` y `maxHeight` en su propio `terrain`.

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

| Clave            | Valor                                                                | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                            |
| ---------------- | -------------------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldMinHeight` | entero, múltiplo de 16, hasta -2032                                  | `-64`       | El bloque más bajo del Overworld. El fondo del propio juego es -64; un valor menor crea un mundo profundo bajo el terreno de vanilla, de piedra maciza hasta que la capa de worldgen la excava o `noiseCaves` lleva las cuevas del juego hacia abajo. Solo se aplica mediante el preset generado, así que un mundo creado antes del pack conserva su altura                                                         |
| `worldMaxHeight` | entero, múltiplo de 16, hasta 2032 y como máximo 4064 sobre el fondo | `320`       | El bloque por encima del techo del Overworld. El techo del propio juego es 320; un valor mayor deja cielo abierto sobre el terreno de vanilla                                                                                                                                                                                                                                                                       |
| `deepStone`      | nombre de bloque                                                     | ninguno     | El bloque del que está hecho el mundo bajo el terreno de vanilla cuando el fondo baja de -64, como la propia pizarra abisal de un pack. Se funde con la pizarra abisal a lo largo de las ocho capas bajo -64, igual que la pizarra abisal se funde con la piedra. Vacío conserva la piedra                                                                                                                          |
| `noiseCaves`     | `off`, `deep` o `world`                                              | `off`       | Hasta dónde continúan las cuevas, túneles, tallarines y acuíferos del juego cuando el fondo baja de -64: `off` mantiene el mundo bajo el terreno de vanilla como piedra profunda maciza para que la capa de worldgen la excave, `deep` los lleva hasta el fondo con los lagos de lava trasladados a sus diez capas inferiores, `world` significa lo mismo en esta versión porque el terreno de vanilla ya los tiene |

El mundo profundo es donde hacen su trabajo las entradas de worldgen, las regiones de cuevas y los grupos de dureza de un pack: `minHeight` y `maxHeight` en una entrada llegan tan abajo como llegue el fondo. Las características colocadas del propio juego se ciñen al terreno de vanilla: una cuya altura se cuenta desde el fondo del mundo, entre ellas los diamantes y la redstone inferior del juego, sigue contando desde -64, y una colocación que quedaría por debajo de -64 se omite, como ocurre en un mundo cuyo fondo es -64. Las claves de 1.12.2 `deepRavines`, `oreVeins` y el propio mundo rubic no tienen equivalente aquí, ya que la generación de este motor ya abarca desde el fondo hasta el techo.

## Tierra del cielo

*el mundo*

Con `worldMaxHeight` por encima de 320, el cielo abierto sobre el terreno de vanilla puede llenarse con tierra propia. `skyStone` la activa, y el ruido de cuevas del propio juego le da forma: lo que abajo sería cueva, arriba es sólido, y el cielo se reúne en islas flotantes. Las claves van en el bloque `settings` de una plantilla de mundo; una dimensión de pack con `maxHeight` por encima de 320 también las toma.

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

| Clave          | Valor                 | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                           |
| -------------- | --------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `skyStone`     | nombre de bloque      | ninguno     | El bloque del que está hecho el cielo sobre el terreno de vanilla cuando `worldMaxHeight` pasa de 320, moldeado en tierra flotante por el ruido de cuevas del juego, de modo que lo que abajo es cueva, arriba es isla. La capa superior y el relleno vienen de la regla de superficie de cada bioma. Vacío deja el cielo vacío    |
| `skyShape`     | `islands` o `caves`   | `islands`   | En qué se moldea el cielo sobre el terreno de vanilla: `islands` para tierra flotante, o `caves` para roca sólida atravesada por cuevas. Solo se usa cuando `skyStone` nombra un bloque                                                                                                                                            |
| `skyIslands`   | número, de -1.0 a 1.0 | `0.5`       | Con cuánta facilidad se reúne el cielo en islas, de -1 para tierra casi continua a 1 para cielo vacío. Más bajo reparte tierra por más cielo, más alto deja menos piezas y más pequeñas. Solo se usa cuando `skyStone` nombra un bloque y `skyShape` es `islands`                                                                  |
| `skyThickness` | número, de 0.0 a 8.0  | `2.0`       | Cuán sólida es una isla del cielo. Más alto llena las islas, más bajo las vacía y hace que sus bordes se desvanezcan. Solo se usa cuando `skyStone` nombra un bloque y `skyShape` es `islands`                                                                                                                                     |
| `skyHeights`   | lista de dos números  | vacío       | El bloque más bajo y el más alto que puede alcanzar la tierra del cielo. Vacío llena todo el mundo sobre el terreno de vanilla. Solo se usa cuando `skyStone` nombra un bloque                                                                                                                                                     |
| `skyAnimals`   | booleano              | `true`      | `true`: los mobs que no son monstruos aparecen de forma natural en la tierra del cielo sobre el terreno de vanilla, sobre todo en las islas del cielo. `false` mantiene a animales, murciélagos y cualquier otro mob que no sea un monstruo en el suelo de abajo. Los spawners no se ven afectados. Una clave del grupo `spawning` |

`skyStone` y `skyShape` también aceptan una lista, donde un valor suelto vale para todas las dimensiones y una entrada escrita como `dimension=value`, como `mypack:skylands=caves`, fija solo esa dimensión. El `skyStone`, `skyIslands` y `skyThickness` de un archivo de bioma cambian la tierra del cielo sobre ese bioma, y los de una región de cuevas la cambian dentro de la región, por encima de los del bioma; una región de cuevas solo llega al cielo donde su `maxHeight` pasa de 320. La tierra del cielo nunca empieza por debajo de 320, y su cima queda por debajo del techo del mundo. Las características de suelo del juego bajo una isla siguen encontrando el suelo de abajo, y cada isla recibe las plantas, los árboles y los animales de su bioma.

[Contenido](../../HOWTO.md#español) · [← Anterior](05-creatures-and-hazards.md) · [Siguiente →](06-the-world-2.md)
