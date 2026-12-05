[Contenido](../../HOWTO.md#español) · [← Anterior](06-the-world-1.md) · [Siguiente →](07-generating-the-world.md)

## Regiones de cuevas

*el mundo*

`<namespace>/caveregions/*.json`

La ruta del archivo es el nombre de la región, que luego una entrada de worldgen nombra en `caveRegions`. Un nombre sin espacio de nombres allí toma el de esa entrada.

Pinta regiones con nombre sobre el subsuelo, la contrapartida en packs de los biomas de cueva del juego. El subsuelo se divide en celdas redondeadas, de `caveRegionCells` bloques de ancho y `caveRegionCellsY` de alto, ambas claves de `terrain`, y cada celda sortea una región, o ninguna, según su peso. Todo lo que hace una región sale de forma determinista de la semilla, de modo que los chunks coinciden entre sí sin escribir nunca a través de un borde.

### Archivos de región

*regiones de cuevas*

Todas las claves, mostradas a la vez. Un archivo real escribe solo las que necesita.

```json
{
  "weight": 3,
  "minHeight": -56,
  "maxHeight": 16,
  "waterLevel": 0,
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.5,
  "skyThickness": 2.0,
  "dimensions": ["minecraft:overworld"],
  "biome": "minecraft:mushroom_fields",
  "floorCover": "minecraft:mycelium",
  "floorChance": 0.8,
  "ceilingCover": "minecraft:brown_mushroom_block",
  "ceilingChance": 0.3,
  "coverReplace": ["minecraft:stone", "mypack:slate"],
  "keepDefaultSpawns": false,
  "spawns": [
    { "entity": "minecraft:mooshroom", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "structures": [
    { "structure": "mypack:cave_shrine", "weight": 3 },
    "mypack:cave_well"
  ],
  "structureChance": 0.5,
  "structureLoot": "minecraft:chests/simple_dungeon",
  "ambientSound": "minecraft:block.water.ambient",
  "soundChance": 0.02,
  "particle": "minecraft:dripping_water",
  "particleChance": 0.002,
  "requires": ["mypack"]
}
```

| Clave               | Valor                                             | Por defecto                                                                                          | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ------------------- | ------------------------------------------------- | ---------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `weight`            | entero                                            | `1`                                                                                                  | Proporción de celdas que gana esta región. `0` la desactiva                                                                                                                                                                                                                                                                                                                                                                                    |
| `minHeight`         | entero                                            | el fondo del mundo                                                                                   | Límite inferior de la franja en la que existe la región                                                                                                                                                                                                                                                                                                                                                                                        |
| `maxHeight`         | entero                                            | `48`                                                                                                 | Límite superior de esa franja. Una celda cuyo centro quede fuera de la franja nunca elige la región                                                                                                                                                                                                                                                                                                                                            |
| `waterLevel`        | entero                                            | ninguno                                                                                              | Fija el nivel freático dentro de la región a esta altura, en lugar de los acuíferos de allí. Se mantiene por debajo del nivel del mar y al menos dos bloques por encima de la lava profunda                                                                                                                                                                                                                                                    |
| `skyStone`          | bloque                                            | ninguno                                                                                              | El bloque de la tierra del cielo dentro de la región, en lugar del `skyStone` del bioma y del mundo                                                                                                                                                                                                                                                                                                                                            |
| `skyIslands`        | -1.0 a 1.0                                        | el del bioma                                                                                         | Con cuánta facilidad se reúne en islas la tierra del cielo dentro de la región, por encima del `skyIslands` del bioma y del mundo                                                                                                                                                                                                                                                                                                              |
| `skyThickness`      | 0.0 a 8.0                                         | el del bioma                                                                                         | Cuán sólidas son las islas del cielo dentro de la región, por encima del `skyThickness` del bioma y del mundo                                                                                                                                                                                                                                                                                                                                  |
| `dimensions`        | lista de ids de dimensión                         | todas                                                                                                | En qué dimensiones aparece la región, incluidas las propias de un pack. Una región con `biome` solo lo muestra donde los biomas se colocan por clima: el Overworld, el Nether y una dimensión de pack que hereda los biomas del Overworld                                                                                                                                                                                                      |
| `floorCover`        | bloque                                            | ninguno                                                                                              | Sustituye el bloque superior de los suelos de cueva dentro de la región                                                                                                                                                                                                                                                                                                                                                                        |
| `floorChance`       | 0.0 a 1.0                                         | `1.0`                                                                                                | Qué parte del suelo queda cubierta                                                                                                                                                                                                                                                                                                                                                                                                             |
| `ceilingCover`      | bloque                                            | ninguno                                                                                              | Sustituye los bloques del techo de cueva dentro de la región                                                                                                                                                                                                                                                                                                                                                                                   |
| `ceilingChance`     | 0.0 a 1.0                                         | `1.0`                                                                                                | Qué parte del techo                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `coverReplace`      | lista de bloques                                  | los bloques base del juego de piedra, mena, adoquín, arenisca, terracota, piedra del End y obsidiana | Lo que pueden sustituir las coberturas. Un bloque de la lista solo coincide consigo mismo: `minecraft:stone` no cubre también andesita, pizarra abisal ni toba, así que enumera todas las piedras que pueda tener el suelo                                                                                                                                                                                                                     |
| `spawns`            | lista                                             | ninguno                                                                                              | Mobs que aparecen dentro de la región, las mismas entradas que admite el `spawns` de un bioma: `entity`, `type` (monster, creature, ambient o water), `weight` (`8`), `min` (`1`) y `max` (`4`) para el tamaño del grupo. Un punto desde el que se ve el cielo se deja al bioma, igual que las coberturas                                                                                                                                      |
| `keepDefaultSpawns` | booleano                                          | `false`                                                                                              | `true`: conserva la lista de apariciones del propio bioma junto a la de la región. `false`: la lista de la región la sustituye por completo dentro de la región                                                                                                                                                                                                                                                                                |
| `structures`        | lista                                             | ninguno                                                                                              | Una estructura colocada una vez por celda de región, en el corazón de la celda, ajustada al suelo de una cueva, como el juego da su hito a un bioma de cueva. Las entradas son plantillas `namespace:name`, o `{ "structure": "...", "weight": 3 }` para elegir entre varias                                                                                                                                                                   |
| `structureChance`   | 0.0 a 1.0                                         | `1.0`                                                                                                | La probabilidad de que cada celda de la región reciba realmente su estructura                                                                                                                                                                                                                                                                                                                                                                  |
| `structureLoot`     | `namespace:path`                                  | ninguno                                                                                              | La tabla de botín con la que se llena cada cofre de una estructura colocada la primera vez que se abre                                                                                                                                                                                                                                                                                                                                         |
| `respawn`           | objeto                                            | ninguno                                                                                              | Devuelve la estructura colocada cuando los jugadores la han despejado. [Estructuras que reaparecen](07-generating-the-world.md#estructuras-que-reaparecen)                                                                                                                                                                                                                                                                                     |
| `biome`             | nombre de bioma                                   | ninguno                                                                                              | El bioma que la región indica dentro de su volumen, escrito como bioma 3D. Da a la región su propio color de follaje, hierba y agua, música y sonidos ambientales, y permite que la ponderación de apariciones de vanilla lo lea. La superficie de arriba no se toca, ya que solo se escriben las celdas que ocupa la región. Si se omite, la región conserva el bioma que la rodea y aun así coloca sus coberturas, estructuras y apariciones |
| `requires`          | lista de ids de mod o espacios de nombres de pack | ninguno                                                                                              | La región se omite salvo que estén presentes todos                                                                                                                                                                                                                                                                                                                                                                                             |
| `ambientSound`      | nombre de sonido                                  | ninguno                                                                                              | Un sonido que se reproduce de vez en cuando para un jugador dentro de la región, como los biomas del juego añaden sus propios sonidos de cueva. El servidor lo envía solo a ese jugador                                                                                                                                                                                                                                                        |
| `soundChance`       | 0.0 a 1.0                                         | `0.0111`                                                                                             | La probabilidad por tick de que suene `ambientSound`                                                                                                                                                                                                                                                                                                                                                                                           |
| `particle`          | nombre de partícula                               | ninguno                                                                                              | Una partícula que se muestra alrededor de un jugador dentro de la región, una de las partículas del juego que no admiten ajustes propios, como `minecraft:dripping_water`, `minecraft:happy_villager` o `minecraft:underwater`. Un nombre de 1.12.2 como `dripWater` se convierte junto con su pack. Solo la muestra el aire dentro de la región                                                                                               |
| `particleChance`    | 0.0 a 1.0                                         | `0.00625`                                                                                            | La densidad de partículas de los biomas modernos: unos 667 puntos a menos de 16 bloques por tick, contados en cada paso de 10 ticks, y esta proporción de ellos muestra la partícula. El recuento se limita a 200 puntos cada 10 ticks, así que los valores por encima de aproximadamente 0,03 no cambian nada                                                                                                                                 |

### Celdas

*regiones de cuevas*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "caveRegionCells": 128,
    "caveRegionCellsY": 64,
    "caveRegionPlainWeight": 4
  }
}
```

| Ajuste                  | Tipo            | Por defecto | Qué hace                                                                                                                                                                                                          |
| ----------------------- | --------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `caveRegionCells`       | entero, bloques | `128`       | Cuánto mide de ancho una celda de región                                                                                                                                                                          |
| `caveRegionCellsY`      | entero, bloques | `64`        | Cuánto mide de alto una celda de región                                                                                                                                                                           |
| `caveRegionPlainWeight` | entero          | `4`         | El peso del subsuelo llano, sin región, en el sorteo de cada celda. Un valor mayor deja más subsuelo sin ninguna región: con una sola región de peso 1, aproximadamente una quinta parte de las celdas la reciben |

Cuánto subsuelo permanece llano lo decide la clave de `terrain` `caveRegionPlainWeight`, por defecto `4`: con una sola región de peso 1, aproximadamente una quinta parte de las celdas reciben la región. Las coberturas se aplican bajo un techo, así que una región que llegue por encima del suelo nunca se ve en la superficie. Las coberturas funcionan en todas las cuevas, sea cual sea el generador que las excavó.

### Características en una región

*regiones de cuevas*

Las características se integran mediante dos claves de las [entradas de worldgen](07-generating-the-world.md#entradas-de-worldgen) corrientes. `caveRegions` enumera las regiones en las que puede generarse una entrada, comprobado en la posición colocada, de modo que setas, cristales o cualquier otra cosa aparecen solo dentro de su región. `snap` primero mueve cada intento en vertical hasta la superficie de cueva más cercana: `floor` para lo que se apoya, `ceiling` para lo que cuelga. Una región al estilo de la espeleotema no necesita formas nuevas:

```json
{
  "block": "mypack:stone_spike",
  "attempts": { "min": 4, "max": 8 },
  "minHeight": -60,
  "maxHeight": 40,
  "caveRegions": ["dripstone"],
  "snap": "ceiling",
  "replace": ["minecraft:air"],
  "shape": { "type": "spire", "radius": 1, "height": { "min": 2, "max": 6 }, "taper": "needle", "hanging": true }
}
```

El `replace` de `minecraft:air` importa: aquello sobre lo que escribe una forma colocada se comprueba con `replace`, cuyo valor por defecto es piedra, así que todo lo que se construya en el espacio abierto de una cueva necesita que se enumere el aire. La misma entrada con `"snap": "floor"` y sin `hanging` hace crecer las estalagmitas a juego. El filtro de región funciona con todas las formas colocadas; `belt` y `field` se colocan según sus propias reglas y lo ignoran.

---

[Contenido](../../HOWTO.md#español) · [← Anterior](06-the-world-1.md) · [Siguiente →](07-generating-the-world.md)
