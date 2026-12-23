[Contenido](../../HOWTO.md#español) · [← Anterior](02-how-packs-work.md) · [Siguiente →](03-blocks-and-items-2.md)

# Bloques e ítems

## Bloques

*bloques e ítems*

`<namespace>/blocks/*.json`

Cada clave dentro de `variants` es un bloque, registrado bajo el espacio de nombres del pack: un archivo que contenga `ruby_ore` y `deep_ruby_ore` registra `mypack:ruby_ore` y `mypack:deep_ruby_ore`, que comparten todos los ajustes que el archivo escribe fuera de `variants`. El nombre del propio archivo es solo una agrupación.

Todas las claves, mostradas a la vez. Un archivo real escribe solo las que necesita. Una clave marcada para un tipo solo la lee ese tipo.

```json
{
  "inherits": "mypack:ore_template",
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "mapColor": "red",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "silkHarvest": true,
  "opensWith": "mypack:ruby_key",
  "openSound": "block.chest.open",
  "expDrop": { "min": 3, "max": 7 },
  "creativeTab": "mypack:tab",
  "renderLayer": "solid",
  "opaque": true,
  "fullCube": true,
  "lightOpacity": 255,
  "slipperiness": 0.6,
  "flammability": 0,
  "fireSpread": 0,
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
  "itemModel": "state",
  "tint": "biome",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "bounds": [0.0, 0.0, 0.0, 1.0, 1.0, 1.0],
  "collision": [0.0, 0.0, 0.0, 1.0, 0.875, 1.0],
  "speedFactor": 1.0,
  "jumpFactor": 1.0,
  "requires": ["mypack"],
  "particle": "colored",
  "particleColor": "C0304A",
  "smoke": true,
  "leafSapling": "mypack:ruby_sapling",
  "leafSaplingChance": 5,
  "seed": "mypack:ruby_seed",
  "produce": "mypack:ruby_fruit",
  "maxAge": 7,
  "growth": { "stages": 8, "growth": 10 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": "mypack:ruby_world" },
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note_block.bell" },
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "tags": ["forge:ores/ruby", "forge:ores"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3
    }
  }
}
```

### Tipos

*bloques*

| Tipo         | Qué obtienes                                                                                                                                                                                                                                                                          |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`      | Un bloque simple. Se usa cuando falta `type`                                                                                                                                                                                                                                          |
| `ore`        | Suelta algo distinto de sí mismo, con fortuna y toque de seda                                                                                                                                                                                                                         |
| `falling`    | Cae como la arena o la grava                                                                                                                                                                                                                                                          |
| `slab`       | Inferior, superior y doble, y dos de ellos se fusionan en la mano                                                                                                                                                                                                                     |
| `stairs`     | Esquinas y pendientes que el mod resuelve por ti                                                                                                                                                                                                                                      |
| `fence`      | Se conecta con sus vecinos y con las vallas de otros mods                                                                                                                                                                                                                             |
| `pane`       | Se conecta como los paneles de vidrio                                                                                                                                                                                                                                                 |
| `wall`       | Se conecta como los muros de adoquín, con la forma de poste                                                                                                                                                                                                                           |
| `door`       | Dos bloques de alto, se abre a mano y responde a la redstone                                                                                                                                                                                                                          |
| `trapdoor`   | Una trampilla con bisagra en la parte superior o inferior de un bloque, que se abre a mano o con redstone                                                                                                                                                                             |
| `fence_gate` | Una puerta en una línea de vallas, que se abre a mano o con redstone y baja donde se encuentra con un muro                                                                                                                                                                            |
| `banner`     | Un estandarte sobre un poste o contra una pared, con dieciséis rotaciones de pie, que lleva tu propio diseño                                                                                                                                                                          |
| `ladder`     | Se puede trepar, colocada contra una pared                                                                                                                                                                                                                                            |
| `torch`      | Colocación en pared y en suelo, con una partícula. Emite la `light` de la variante tal como está escrita, así que una antorcha con `0` no da ninguna                                                                                                                                  |
| `portway`    | Se añade a la lista de paradas de quien lo usa y abre un menú para viajar a cualquiera de ellas, con límites, costes y puertas opcionales. Mide uno o dos bloques de alto y puede mirar al jugador. Tiene entidad de bloque                                                           |
| `bell`       | Una campana como la que tienen las aldeas del juego: suena al usarla por un lado, con redstone o cuando un proyectil la golpea, se balancea en su marco y hace brillar a los saqueadores cercanos. Su blockstate lleva la orientación y cómo cuelga                                   |
| `log`        | Gira hacia la cara contra la que la colocas y lleva la etiqueta `minecraft:logs`, de modo que la tala de árboles y Blast Plaster la traten como un tronco                                                                                                                             |
| `pillar`     | Gira hacia la cara contra la que la colocas, igual que `log`, pero no lleva la etiqueta `minecraft:logs`, de modo que la tala de árboles y Blast Plaster la dejan en paz                                                                                                              |
| `carpet`     | Una capa fina de un dieciseisavo de bloque de alto, como la alfombra del juego. No se puede colocar sobre el aire, y se rompe y suelta su objeto cuando desaparece el bloque de debajo                                                                                                |
| `leaves`     | Se descompone, se cizalla, se tiñe y suelta un brote, y lleva la etiqueta `minecraft:leaves`. Con `opaque` sin tocar, se dibujan sólidas, como las hojas rápidas; pon `"opaque": false` para ver a través de ellas                                                                    |
| `sapling`    | Crece hasta convertirse en un árbol o en una de tus estructuras                                                                                                                                                                                                                       |
| `crop`       | Crece por etapas, suelta una semilla y un ítem de cosecha, semillas de trigo y trigo para lo que el archivo no indique; con `tall`, de varios bloques de alto                                                                                                                         |
| `flower`     | Una planta de un bloque que se sostiene sobre tierra; con `tall`, de varios bloques de alto, colocada entera                                                                                                                                                                          |
| `cane`       | Crece hacia arriba en columna, como las cañas o el cactus                                                                                                                                                                                                                             |
| `vine`       | Trepa y cuelga de los lados de los bloques. Con `growth` crece hacia abajo hasta `maxHeight` y, con `spread`, llega hacia los lados a las paredes vecinas; sin ello, se queda como se colocó                                                                                          |
| `portal`     | Envía a otra dimensión a lo que entra en él                                                                                                                                                                                                                                           |
| `container`  | Contiene un inventario que un jugador puede abrir, de cualquier tamaño, y puede llenarse solo desde una tabla de botín la primera vez que se abre. Se dibuja como un bloque normal o como un cofre, según lo que pida el pack. Sin un objeto `container` contiene tres filas de nueve |

### Claves de archivo

*bloques*

| Clave                           | Obligatorio                               | Valor                                                                | Por defecto                                                                                                     | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------------------------- | ----------------------------------------- | -------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                      | sí, salvo que `compressable` indique `of` | objeto de nombre de variante a variante                              |                                                                                                                 | Un bloque por entrada. La clave es su nombre de registro y nombra su blockstate, sus modelos, sus texturas y su clave de lang                                                                                                                                                                                                                                                                                                                                                                                                   |
| `type`                          | no                                        | uno de los tipos de arriba                                           | `basic`                                                                                                         | Qué forma toma el bloque                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `material`                      | no                                        | uno de los [materiales de bloque](11-reference.md#listas-de-valores) | `rock`; `banner`: `wood`                                                                                        | El bloque hace lo que hacía ese material en 1.12.2: si suelta algo al romperlo a mano, cómo lo tratan los pistones, si la lava lo incendia, si el líquido que fluye lo arrastra y si un bloque colocado lo sustituye. Un `log` es siempre `wood`, `leaves` siempre `leaves`, una `vine` `vine`, una `torch` o `ladder` `circuits`, un `crop` `plants`, y `stairs` y un `wall` se comportan como su `modelBlock`                                                                                                                 |
| `soundType`                     | no                                        | uno de los [tipos de sonido](11-reference.md#listas-de-valores)      | `stone`; `wood` para un `log`, `plant` para `leaves` y un `crop`, el del `modelBlock` para `stairs` y un `wall` | Pasos, rotura y colocación                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `mapColor`                      | no                                        | uno de los [colores de mapa](11-reference.md#listas-de-valores)      | el del material                                                                                                 | Cómo se ve en un mapa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `harvestTool`                   | no                                        | `pickaxe`, `axe`, `shovel`, `hoe`, `sword`                           | `pickaxe`                                                                                                       | Qué herramienta lo recolecta, que el mod escribe por ti en las etiquetas `mineable` del juego; `sword` va a `resourcedatapackloader:mineable/sword`, que minan las herramientas `sword` propias de un pack. Para los drops solo importa en un material que necesita herramienta. Como en 1.12.2, un pico también mina `rock`, `iron` y `anvil` a máxima velocidad, y un hacha `wood`, `plants` y `vine`. Cualquier otro nombre, como `shears`, se anota en el registro y se deja fuera                                          |
| `harvestToolLevel`              | no                                        | 0 a 4                                                                | `0`                                                                                                             | 0 madera, 1 piedra, 2 hierro, 3 diamante, 4 netherita, que el mod escribe por ti en las etiquetas `needs_*_tool`. Un bloque `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab` o `wall` lo ignora y toma el `harvestLevel` de la variante, como en 1.12.2                                                                                                                                                                                                                                         |
| `silkHarvest`                   | no                                        | booleano                                                             | `true`                                                                                                          | `true`: el toque de seda devuelve el propio bloque. `false`: no lo devuelve, y el bloque cae como sin toque de seda                                                                                                                                                                                                                                                                                                                                                                                                             |
| `opensWith`                     | no                                        | id de ítem                                                           | ninguno                                                                                                         | Convierte el bloque en una caja con cerradura: al romperlo suelta el propio bloque, y al hacer clic derecho con el ítem nombrado se consume uno, suena el sonido de rotura del bloque, se entrega la lista `drops` de la variante y se elimina el bloque. Cualquier otro clic muestra en la barra de acciones la línea `block.<pack>.<block>.locked` de los archivos de idioma                                                                                                                                                  |
| `openSound`                     | no                                        | nombre de sonido                                                     | el sonido de rotura                                                                                             | Lo que reproduce una caja con cerradura al abrirse en lugar de su sonido de rotura. Un nombre de 1.12.2 sigue leyéndose, véanse los [nombres de sonido](11-reference.md#listas-de-valores)                                                                                                                                                                                                                                                                                                                                      |
| `expDrop`                       | no                                        | objeto con `min` y `max`                                             | ninguno                                                                                                         | Experiencia que se suelta cuando un jugador rompe el bloque, o cuando un mob de un pack que recoge experiencia lo excava; los pistones, el agua y las explosiones no sueltan ninguna. El toque de seda la quita solo cuando `silkHarvest` es `true`                                                                                                                                                                                                                                                                             |
| `creativeTab`                   | no                                        | nombre de pestaña                                                    | ninguno                                                                                                         | La pestaña en la que aparece, véase [Pestañas creativas](03-blocks-and-items-2.md#pestañas-creativas)                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `renderLayer`                   | no                                        | `solid`, `cutout`, `cutout_mipped`, `translucent`                    | según el tipo                                                                                                   | Cómo se dibuja. Por defecto, `cutout_mipped` para `pane` y para `leaves`, `cutout` para `sapling`, `flower`, `crop`, `cane`, `vine`, `ladder`, `torch`, `door`, `trapdoor` y `bell`, `translucent` para `portal` y `solid` para el resto (o `cutout` si `opaque` es false). También se aplica a un modelo que aportes tú; un valor que indiques tiene prioridad                                                                                                                                                                 |
| `opaque`                        | no                                        | booleano                                                             | `true`                                                                                                          | `true`: bloquea por completo la vista y la luz. `false`: no lo hace. En un contenedor con modelo de cofre es `false` por defecto; también para `sapling`, `flower`, `crop`, `cane` y `vine`                                                                                                                                                                                                                                                                                                                                     |
| `fullCube`                      | no                                        | booleano                                                             | igual que `opaque`                                                                                              | `true`: llena todo su espacio. `false`: no lo llena                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `lightOpacity`                  | no                                        | 0 a 255                                                              | `255` cuando es opaco, si no `0`                                                                                | Cuánta luz absorbe: 15 o más la detiene toda, y `0` deja pasar la luz del sol directamente. Un `slab` conserva el propio del juego, y un contenedor con modelo de cofre deja pasar la luz                                                                                                                                                                                                                                                                                                                                       |
| `slipperiness`                  | no                                        | decimal                                                              | `0.6`                                                                                                           | El hielo es `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `flammability`                  | no                                        | entero                                                               | `0`                                                                                                             | Con qué facilidad lo consume el fuego                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `fireSpread`                    | no                                        | entero                                                               | `0`                                                                                                             | Con qué facilidad se propaga el fuego desde él                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `enchantPower`                  | no                                        | número, de 0 a 15                                                    | `0`                                                                                                             | Cuánto suma este bloque a la potencia de una mesa de encantamientos cuando está en el anillo alrededor de la mesa, como lo hacen las estanterías. Una estantería vale `1`; la mesa lee como máximo 15 de potencia en total                                                                                                                                                                                                                                                                                                      |
| `explosionResistanceDivisor`    | no                                        | decimal                                                              | `1.0`                                                                                                           | Divide la `resistance` de cada variante frente a las explosiones                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `modelBlock`                    | no                                        | nombre de bloque                                                     | `minecraft:stone`                                                                                               | Bloque cuyo modelo se toma prestado cuando el tuyo no incluye textura ni modelo propio                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `itemModel`                     | no                                        | `state`, `item`                                                      | `state`                                                                                                         | `state` sigue el blockstate, `item` busca su propio archivo, `models/item/<name>.json`                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `tint`                          | no                                        | `biome`, `none` o un color hexadecimal                               | ninguno                                                                                                         | Necesita un `tintindex` en el modelo para verse                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `plantTypes`                    | no                                        | lista de [tipos de planta](11-reference.md#listas-de-valores)        | ninguno                                                                                                         | Qué se puede plantar sobre él                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `needsOxygen`                   | no                                        | `true`, `false`                                                      | `true`                                                                                                          | true por defecto; false mantiene el bloque vivo en los planetas de Ad Astra sin oxígeno                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `behavesAs`                     | no                                        | lista de `till`, `path`, `bush`, `animals`                           | ninguno                                                                                                         | Comportamientos de vanilla que adopta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `blocksSpawns`                  | no                                        | objeto con `radius`, `mobs`, `entities`                              | ninguno                                                                                                         | Se detienen las apariciones naturales de mobs dentro de `radius` de este bloque. Ver [Escudos de aparición y clima](#escudos-de-aparición-y-clima)                                                                                                                                                                                                                                                                                                                                                                              |
| `blocksWeather`                 | no                                        | objeto con `radius`                                                  | ninguno                                                                                                         | La lluvia y la nieve se detienen en las columnas dentro de `radius` de este bloque. Ver [Escudos de aparición y clima](#escudos-de-aparición-y-clima)                                                                                                                                                                                                                                                                                                                                                                           |
| `bounds`                        | no                                        | lista de seis números, 0 a 1                                         | bloque completo                                                                                                 | El contorno al que apuntas, como `[x1, y1, z1, x2, y2, z2]`, y también la caja de colisión salvo que `collision` defina la suya                                                                                                                                                                                                                                                                                                                                                                                                 |
| `collision`                     | no                                        | `false`, o una lista de seis números, 0 a 1                          | la del propio bloque                                                                                            | Con lo que chocan y sobre lo que se paran las entidades, como `[x1, y1, z1, x2, y2, z2]`. `false`: la atraviesan sin más. Una caja o un valor no válidos se registran y se ignoran                                                                                                                                                                                                                                                                                                                                              |
| `speedFactor`                   | no                                        | número, 0 o más                                                      | `1`                                                                                                             | Cada tick que una entidad pasa sobre el bloque, su velocidad se multiplica por este valor. Por debajo de `1` la frena, por encima la acelera                                                                                                                                                                                                                                                                                                                                                                                    |
| `jumpFactor`                    | no                                        | número, 0 o más                                                      | `1`                                                                                                             | Multiplica el salto de un mob o jugador que salta desde el bloque. `0` impide saltar. Los slimes y los caballos montados lo ignoran                                                                                                                                                                                                                                                                                                                                                                                             |
| `requires`                      | no                                        | lista de ids de mod o espacios de nombres de pack                    | ninguno                                                                                                         | El archivo se omite a menos que estén presentes todos                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `particle`                      | solo torch                                | `none`, `flame`, `colored`                                           | `flame`                                                                                                         | La partícula sobre una antorcha                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `particleColor`                 | solo torch                                | color hexadecimal                                                    | `FFFFFF`                                                                                                        | Se usa cuando `particle` es `colored`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `smoke`                         | solo torch                                | booleano                                                             | `true`                                                                                                          | `true`: echa humo. `false`: no echa humo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `leafSapling`                   | solo leaves                               | nombre de bloque                                                     | ninguno                                                                                                         | El brote que sueltan                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `leafSaplingChance`             | solo leaves                               | entero                                                               | `5`                                                                                                             | Probabilidad en porcentaje, de 0 a 100, de que una hoja rota suelte el brote. Cuanto más alta, más a menudo lo suelta, y cada nivel de fortuna suma 2.                                                                                                                                                                                                                                                                                                                                                                          |
| `seed`                          | solo crop                                 | nombre de ítem                                                       | `minecraft:wheat_seeds`                                                                                         | El ítem que lo planta y lo que suelta un cultivo sin madurar                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `produce`                       | solo crop                                 | nombre de ítem                                                       | `minecraft:wheat`                                                                                               | Lo que da la cosecha                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `maxAge`                        | solo crop                                 | entero                                                               | `7`                                                                                                             | Cuántas etapas de crecimiento                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `growth`                        | solo plantas                              | objeto                                                               | ninguno                                                                                                         | Véase [Crecimiento](#crecimiento)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `tall`                          | crop, flower                              | objeto                                                               | ninguno                                                                                                         | Varios bloques de alto. Consulta [Plantas altas](#plantas-altas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `sapling`                       | solo sapling                              | objeto                                                               | ninguno                                                                                                         | Véase [Brotes](#brotes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `portal`                        | solo portal                               | objeto                                                               | ninguno                                                                                                         | Véase [Portales y puertas](06-the-world-1.md#portales-y-puertas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `container`                     | solo container                            | objeto                                                               | ninguno                                                                                                         | Véase [Contenedores](#contenedores)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `portway`                       | solo portway                              | objeto                                                               | ninguno                                                                                                         | Consulta [Pasajes](#pasajes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `bell`                          | solo bell                                 | objeto                                                               | ninguno                                                                                                         | Véase [Campanas](#campanas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `tagged`                        | no                                        | `true` o `false`                                                     | `true`                                                                                                          | Solo para `log`: `false` deja el bloque fuera de la etiqueta `minecraft:logs`, que es lo que hace `pillar`                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `weight`                        | no                                        | número desde 0                                                       | ninguno                                                                                                         | Peso llevado del ítem del bloque, en la unidad de los archivos de pesos. Gana a cada entrada de los archivos de pesos. Consulta [Pesos de ítems](04-crafting-loot-and-trade.md#pesos-de-ítems)                                                                                                                                                                                                                                                                                                                                  |
| `contactDamage`                 | no                                        | objeto                                                               | ninguno                                                                                                         | Hace daño a las criaturas vivas que están de pie sobre el bloque, como lo hace el magma de vanilla: `amount` de daño (`1.0`, 0 o más) de `damageType` (`hot_floor`) cada `every` ticks (`20`, al menos 1). Los fluidos usan en su lugar sus claves `creatures`                                                                                                                                                                                                                                                                  |
| `contactDamage.skipsFireImmune` | no                                        | booleano                                                             | `true`                                                                                                          | `true` perdona el daño a una criatura inmune al fuego. `false` le hace daño también                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `contactDamage.sneakSafe`       | no                                        | booleano                                                             | `false`                                                                                                         | `true` perdona el daño a un jugador agachado. `false` también le hace daño                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `randomTick`                    | no                                        | objeto                                                               | ninguno                                                                                                         | El bloque se convierte en otro en su propio tick aleatorio. `becomes` es el estado de bloque en el que se convierte (obligatorio), `chance` la probabilidad por tick aleatorio (`0` a `1`, por defecto `1`) y `sound` un sonido que suena en el bloque al cambiar (por defecto ninguno). El `randomTickSpeed` del mundo debe estar por encima de 0. Vale para bloques simples y los tipos basados en ellos, no para plantas, fluidos ni otros tipos con tick propio. Un bloque con `spreadsOnto` sigue extendiéndose como antes |
| `detector`                      | no                                        | nombre, como `gate_sensor`                                           | ninguno                                                                                                         | Hace que el bloque informe de los cambios de redstone. Recibe un estado de bloque `powered`, que se activa y se desactiva a medida que la energía de redstone llega y se va, y dispara un evento `detector_change`. Solo funciona en bloques `basic`, `ore` y `container`. Si no, RDPL registra un error e ignora `detector`                                                                                                                                                                                                    |
| `detectorOnPlace`               | no                                        | booleano                                                             | `false`                                                                                                         | Solo con `detector`. `true`: colocar el bloque también dispara `detector_change`, tenga o no energía. `false`: dispara solo cuando su energía cambia después                                                                                                                                                                                                                                                                                                                                                                    |

Un bloque con `detector` informa de los cambios de redstone a los scripts, mediante un [evento `detector_change`](09-control-1.md#eventos-de-script). Su estado `powered` se guarda con el mundo, así que un reinicio no pierde nada. Ambos estados se dibujan con la variante que el archivo de blockstate ya nombra, y el modelo es el mismo para cada uno, así que el blockstate no necesita variantes `powered`. Un detector colocado junto a energía lo registra como activado sin disparar el evento, salvo que `detectorOnPlace` sea `true`. Añadir `detector` a bloques ya colocados los carga desactivados, y informan en su próxima actualización de vecinos. Quitar `detector` de un paquete carga cada detector como el bloque simple, sin su estado `powered`.

### Capas comprimidas

*bloques*

`compressable` apila capas sobre la primera variante de un archivo de bloque. Esa variante es la capa 0, y cada archivo solo produce un conjunto de capas. La capa n es su propio bloque `<name>_compressed_<n>`, con n de 1 a 20. La dureza y la resistencia crecen con cada capa, cada capa se suelta a sí misma, y la herramienta y el sonido vienen de la base.

Cada capa recibe además la etiqueta de objeto y bloque `c:compressed/<name>/<n>x`, y una textura más oscura que la de la capa inferior, con un marco que crece. Una base que arde da a cada capa diez veces el tiempo de combustión de la capa de abajo. El tiempo de combustión se detiene en 2147483647.

Un bloque `container` o un bloque con `detector` no puede ser la base, ya que las capas son bloques simples sin ninguno de los dos. RDPL registra un error y no crea capas para él.

Un archivo sin bloque propio puede comprimir un objeto en su lugar, con `item`. La capa 0 es entonces un bloque que RDPL crea, `<name>_compressed_0`: nueve del objeto lo fabrican, y se vuelve a fabricar en nueve. Su textura es la propia del objeto sobre un fondo del color del objeto, oscurecida. Como en Additional Compression, la capa 0 tiene dureza 6 y arde diez veces más que un objeto, y las etiquetas empiezan en `1x` para la capa 0.

Para dibujar las capas tú mismo, incluye un PNG donde RDPL dibujaría uno: `assets/<namespace>/textures/block/<name>_compressed_<n>.png`, donde `<namespace>` es el espacio de nombres del archivo y `<n>` es el número de capa. RDPL dibuja solo las capas que tus packs no incluyen, así que puedes reemplazar una capa o todas. Para mantener el oscurecimiento y el marco de RDPL pero partir de otra imagen, da al archivo una `texture` en su lugar, y cada capa se construye a partir de ella.

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 9 }
}
```

```json
{
  "compressable": { "item": "minecraft:flint", "layers": 3 }
}
```

```json
{
  "type": "basic",
  "variants": {
    "slate": { "hardness": 2.0 }
  },
  "compressable": { "layers": 9 }
}
```

| Clave     | Obligatorio                  | Valor                                | Por defecto       | Qué hace                                                                                                                                                                                                                                                                                              |
| --------- | ---------------------------- | ------------------------------------ | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | sí                           | 1 a 20                               |                   | Cuántas capas construir sobre la capa 0. Si se reduce después, los bloques colocados se conservan; los id de las capas eliminadas se leen como la capa más alta que quede                                                                                                                             |
| `of`      | solo sin `variants` y `item` | `id`, p. ej. `minecraft:cobblestone` | ninguno           | El bloque que se comprime en un archivo sin `variants`: un bloque de otro mod, uno de vanilla o uno que define un pack                                                                                                                                                                                |
| `item`    | solo sin `variants` y `of`   | `id`, p. ej. `minecraft:flint`       | ninguno           | El objeto que se comprime en un archivo sin `variants`: un objeto de otro mod o uno de vanilla. La capa 0 es un bloque que RDPL crea a partir de nueve de ellos                                                                                                                                       |
| `texture` | no                           | ruta de textura                      | modelo de la base | La textura base de la que se construyen las capas, en lugar de la que RDPL lee del modelo de la base o del objeto                                                                                                                                                                                     |
| `recipes` | no                           | booleano                             | `true`            | `true` añade las recetas `<name>_compress_<n>` y `<name>_decompress_<n>`: nueve de la capa n-1 en forma de 3x3 para una de la capa n, y una de vuelta a nueve. Para un `item`, `_compress_0` y `_decompress_0` convierten nueve objetos en la capa 0 y viceversa. `false` no añade ninguna de las dos |

### Claves de variantes

*bloques*

| Clave           | Obligatorio | Valor                                | Por defecto          | Qué hace                                                                                                                                                                                                                 |
| --------------- | ----------- | ------------------------------------ | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `hardness`      | no          | decimal                              | `1.0`                | Cuánto se tarda en romperlo. La obsidiana es `50`, `-1` es irrompible                                                                                                                                                    |
| `resistance`    | no          | decimal                              | `5.0`                | Resistencia a las explosiones como la lee 1.12.2: el bloque conserva tres quintos de la cifra, así que `10` da el `6` de la piedra                                                                                       |
| `light`         | no          | 0 a 15                               | `0`                  | Luz emitida                                                                                                                                                                                                              |
| `harvestLevel`  | no          | 0 a 4                                | `0`                  | El nivel de herramienta de un bloque `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab` o `wall`, en lugar del `harvestToolLevel` del archivo. Los demás tipos siguen el valor del archivo |
| `rarity`        | no          | `common`, `uncommon`, `rare`, `epic` | `common`             | Color del nombre en la descripción emergente                                                                                                                                                                             |
| `maxSize`       | no          | 1 a 64                               | `64`                 | Tamaño de pila                                                                                                                                                                                                           |
| `tags`          | no          | lista de ids de etiqueta             | ninguno              | Etiquetas de bloque e ítem en las que se escribe esta variante, como `forge:ores/ruby` en 1.20.1 o `c:ores/ruby` en 1.21.1. Los archivos de etiquetas se generan por ti                                                  |
| `drops`         | no          | lista de drops                       | se suelta a sí mismo | Lo que da al romperlo                                                                                                                                                                                                    |
| `contactDamage` | no          | objeto                               | el del archivo       | Sustituye el `contactDamage` del archivo para esta variante; `{ "amount": 0 }` lo apaga                                                                                                                                  |
| `container`     | no          | objeto con `rows` y `columns`        | el del archivo       | En un bloque contenedor, el tamaño propio de esta variante. Ver [Contenedores](#contenedores)                                                                                                                            |
| `portal`        | solo portal | objeto                               | el del archivo       | El portal propio de esta variante en lugar del del archivo, escrito como en [Portales y puertas](06-the-world-1.md#portales-y-puertas). El archivo sigue necesitando uno propio                                          |

**Los nombres son permanentes.** La clave de una variante se escribe en cada mundo guardado que la contenga. Renombrarla más tarde convierte los bloques colocados en aire, a menos que un [renombrado de registro](02-how-packs-work.md#renombrados-de-registro) asigne el nombre antiguo al nuevo. Un archivo puede contener tantas variantes como quiera; cada una es un bloque propio, y una clave `meta` de un pack de 1.12.2 se ignora con una nota en el log.

### Drops

*bloques*

```json
{
  "drops": [
    { "block": "mypack:ruby", "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
    { "block": "minecraft:coal", "amount": 1, "chance": 25 },
    { "block": "minecraft:diamond", "weight": 1 },
    { "block": "minecraft:emerald", "weight": 4 },
    { "entity": "minecraft:silverfish", "amount": { "min": 1, "max": 2 }, "chance": 15 }
  ]
}
```

| Clave         | Obligatorio    | Valor                   | Por defecto                                 | Qué hace                                                                                                                                                                                                                                                                                                                         |
| ------------- | -------------- | ----------------------- | ------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | una de las dos | nombre de bloque o ítem |                                             | Lo que se suelta                                                                                                                                                                                                                                                                                                                 |
| `entity`      | una de las dos | nombre de entidad       |                                             | Una entidad liberada cuando el bloque se rompe, en lugar de un ítem                                                                                                                                                                                                                                                              |
| `amount`      | no             | entero o rango          | `1`                                         | Cuántos                                                                                                                                                                                                                                                                                                                          |
| `chance`      | no             | 0 a 100                 | `100`, o `0` cuando `guaranteed` es `false` | Con qué frecuencia ocurre el drop                                                                                                                                                                                                                                                                                                |
| `weight`      | no             | entero                  | `0`                                         | Por encima de cero, la entrada se une a una reserva que da exactamente un drop. Véase más abajo                                                                                                                                                                                                                                  |
| `bonusChance` | no             | lista de enteros        | ninguno                                     | Lista de probabilidades en porcentaje, una por nivel de fortuna empezando sin fortuna. Cada una es la probabilidad de que el drop salga una vez más, la misma cantidad otra vez, tirada con los mismos dados que `chance`, así que nunca añade más de un extra. La última entrada también vale para niveles de fortuna más altos |
| `guaranteed`  | no             | booleano                | `true`                                      | Abreviatura heredada de `chance`. `true` es `100`, `false` es `0`                                                                                                                                                                                                                                                                |

Cada entrada sin `weight` se decide por separado, así que un bloque con tres de ellas puede soltar las tres, o ninguna. Dale un `weight` a las entradas y dejan de ser independientes: forman una reserva, de la que se elige exactamente una cada vez que se rompe el bloque, con probabilidades proporcionales a los pesos. Arriba, el diamante y la esmeralda comparten una reserva en proporción de uno a cuatro, así que siempre sale uno de los dos y es la esmeralda cuatro veces de cada cinco, mientras que el rubí y el carbón se deciden por separado y el pez de plata es otra cosa distinta. Los ítems y las entidades se agrupan por separado, de modo que un ítem con peso y una entidad con peso no compiten.

Una entrada que nombra una `entity` libera una donde estaba el bloque, mirando en una dirección aleatoria, y a un mob se le da su tratamiento de aparición habitual según la dificultad local, de modo que llega con el equipo y los efectos que habría tenido. `amount` decide cuántas, `chance` con qué frecuencia, y `weight` la mete en la reserva de entidades. Ocurre al romperse el bloque, sea como sea que se rompa, así que una explosión o un pistón las suelta igual que lo hace un pico. `bonusChance` y la fortuna no significan nada para una entidad y se ignoran.

Un drop que nombra a la vez un `block` y una `entity` usa la entidad y lo indica en el log.

Los drops se escriben en una tabla de botín generada, `loot_tables/blocks/<name>.json` bajo el espacio de nombres del pack, a menos que el pack incluya una propia en esa ruta, en cuyo caso el bloque usa el archivo del pack y `drops` no se lee.

### Crecimiento

*bloques*

Para `crop`, `flower`, `cane` y `vine`.

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "soil": ["minecraft:sand", "minecraft:red_sand"],
    "drop": "mypack:reed",
    "dropCount": 1,
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| Clave             | Obligatorio | Valor                              | Por defecto          | Qué hace                                                                                                                                                                                                                                                                                                                                                   |
| ----------------- | ----------- | ---------------------------------- | -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `produceCount`    | no          | entero, o `{ "min": 0, "max": 2 }` | `1`                  | Solo cultivo. Cuántos ítems de cultivo suelta un cultivo completamente crecido, sorteados en cada cosecha. Un `min` de 0 puede no soltar nada. Las semillas no cambian. Con `tall` y `produceFrom: all`, cada parte madura también lo sortea                                                                                                               |
| `stages`          | no          | entero                             | `16`                 | Etapas de crecimiento hasta completarse. Una enredadera intenta crecer en uno de cada tantos random ticks                                                                                                                                                                                                                                                  |
| `spread`          | no          | entero                             | `0`                  | Solo enredadera. `0` o `1` desactiva la extensión lateral. Por encima, una enredadera se extiende un bloque hacia un lado solo mientras haya menos de tantas de la misma enredadera, ella incluida, a dos bloques de lado y uno arriba o abajo de ella, así que un número más alto la deja crecer más densa. Nunca llega más lejos que el bloque siguiente |
| `maxHeight`       | no          | entero                             | `3`                  | Caña y enredadera. Hasta qué altura crece la columna, o cuánto cuelga una enredadera; una enredadera con `1` ni crece ni se extiende                                                                                                                                                                                                                       |
| `soil`            | no          | lista de nombres de bloque         | el habitual del tipo | Sobre qué se asienta                                                                                                                                                                                                                                                                                                                                       |
| `drop`            | no          | nombre de ítem                     | ninguno              | Caña y enredadera. Qué suelta al romperse; una flor se suelta a sí misma                                                                                                                                                                                                                                                                                   |
| `dropCount`       | no          | entero                             | `1`                  | Caña y enredadera. Cuántos                                                                                                                                                                                                                                                                                                                                 |
| `needsSky`        | no          | booleano                           | `false`              | `true`: solo crece donde se ve el cielo. `false`: no necesita cielo                                                                                                                                                                                                                                                                                        |
| `needsWater`      | no          | booleano                           | `false`              | `true`: solo crece cerca del agua. `false`: no necesita agua                                                                                                                                                                                                                                                                                               |
| `waterRange`      | no          | entero                             | `1`                  | A qué distancia puede estar esa agua                                                                                                                                                                                                                                                                                                                       |
| `damage`          | no          | booleano                           | `false`              | `true`: hace daño a lo que lo toca. `false`: no hace daño                                                                                                                                                                                                                                                                                                  |
| `damageAmount`    | no          | decimal, medios corazones          | `1.0`                | Cuánto daño hace                                                                                                                                                                                                                                                                                                                                           |
| `breaksNeighbors` | no          | booleano                           | `false`              | `true`: rompe los bloques colocados a su lado, como el cactus. `false`: no lo hace                                                                                                                                                                                                                                                                         |

### Plantas altas

*bloques*

Un objeto `tall` hace que un cultivo o una flor tenga varios bloques de alto. Un cultivo crece hacia arriba por sus partes a medida que envejece, y una flor se coloca entera, como una planta doble de vanilla.

```json
{
  "type": "crop",
  "seed": "mypack:corn_seed",
  "produce": "mypack:corn_cob",
  "maxAge": 7,
  "opaque": false,
  "tall": {
    "parts": 3,
    "rise": [3, 5],
    "produceFrom": "all",
    "regrow": true
  }
}
```

| Clave         | Obligatoria | Valor                                                                             | Por defecto                                  | Qué hace                                                                                                                                                                                                                                                                                                                   |
| ------------- | ----------- | --------------------------------------------------------------------------------- | -------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tall`        | no          | objeto                                                                            | ninguno                                      | Presente: la planta mide `parts` bloques de alto cuando está crecida. Ausente: es un solo bloque                                                                                                                                                                                                                           |
| `parts`       | no          | entero `2` a `4`                                                                  | `3`                                          | Bloques de alto. Registra `<name>_part1` hasta `<name>_part<parts - 1>` junto a la base. Un valor fuera del rango se recorta a él                                                                                                                                                                                          |
| `rise`        | no          | lista de `parts - 1` enteros, cada uno de `1` a `maxAge`, estrictamente creciente | `ceil(maxAge * n / parts)` para la parte `n` | Solo cultivo. La edad de la base a la que aparece la parte `n`. Una lista incorrecta es un error en el registro y se usa la de por defecto                                                                                                                                                                                 |
| `produceFrom` | no          | `base` o `all`                                                                    | `base`                                       | Solo cultivo. `base`: solo la base suelta cosecha y semillas, y las partes no sueltan nada. `all`: cada parte totalmente crecida suelta además una cosecha                                                                                                                                                                 |
| `regrow`      | no          | booleano                                                                          | `false`                                      | Solo cultivo. `false`: romper cualquier parte destruye toda la planta. `true`: romper la parte `n` sobre la base quita las partes `n` y superiores y pone la edad de la base en `rise[n-1] - 1`, así que vuelven a crecer. Un corte nunca rompe la base, así que combínalo con `produceFrom: all` o el corte no da cosecha |

`opaque: false` es obligatorio, ya que un cultivo de contenido sin él se cae solo, y las partes leen el mismo archivo de bloque. `seed` y `produce` conservan su significado, y `growth.soil` y el `soil` del ítem de semilla siguen decidiendo sobre qué se apoya la base. Las partes no necesitan suelo ni luz.

**Cada tipo reacciona a `tall` a su manera.**

| Tipo                      | Con `tall`                                                                                                                                                                                                                                                  |
| ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `crop`                    | Las partes suben con la edad de la base, a las edades de `rise`                                                                                                                                                                                             |
| `flower`                  | Todas las partes se colocan a la vez, y `rise`, `regrow` y `produceFrom` se ignoran con un aviso en el registro. Colocarla necesita bloques libres encima, como en una planta doble de vanilla, o la colocación falla. El ítem de la base se suelta una vez |
| `cane`, `vine`, `sapling` | No compatible: `tall` se ignora con un aviso. Una caña y una enredadera ya crecen en columna hasta `growth.maxHeight`, y un brote crece hasta su árbol                                                                                                      |

**Cómo crece un cultivo.** Solo la base hace tick y toma luz, suelo y crecimiento del entorno igual que sin `tall`. Cuando cambia su edad, por un tick o por harina de huesos, se detiene bajo la primera parte cuyo bloque superior está ocupado y lo intenta de nuevo en ticks posteriores. Cada parte se pone o se coloca entonces con la edad de la base en cuanto esta llega a su edad de `rise`. Una parte perdida por el borde de un chunk o por un comando vuelve en el siguiente tick de la base. Una base colocada por worldgen o por un comando con una edad ya crecida recibe sus partes del mismo modo.

**Cómo se rompe.** Una parte solo se apoya en la base o en la parte de debajo. Romper cualquier cosa bajo una parte la suelta, por cualquier causa, y cada parte suelta una vez según su propia regla. Con `regrow` en `false`, un jugador que rompe una parte rompe también la base; una parte perdida de otra forma la hace crecer de nuevo la base. Romper en creativo no suelta nada. La harina de huesos usada en cualquier parte actúa sobre la base.

**Caja y aspecto.** Ninguna parte tiene colisión. La base conserva la caja de cultivo de vanilla según la edad hasta su primera edad de `rise`, y luego es un bloque completo, y una parte es un bloque completo recortado dos píxeles por cada lado. Elegir bloque sobre una parte da la semilla, o el ítem de la base en una flor. Las partes son bloques propios, y sus blockstates y modelos se generan a partir de las texturas nombradas en [Modelos, blockstates y texturas](#modelos-blockstates-y-texturas): `<name>_part<n>_stage<age>` para un cultivo, dibujada según `age`, y `<name>_part<n>` para una flor, cada una con la textura de la base como respaldo. Dibuja el tallo en la base y en las partes del medio y la mazorca en la de arriba.

### Propagación

*bloques*

Para bloques `basic` y `ore`. Un bloque que nombra los bloques sobre los que se propaga se comporta como la hierba que se extiende sobre la tierra.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:coarse_dirt"]
}
```

| Clave         | Obligatorio | Valor                      | Por defecto | Qué hace                                                                        |
| ------------- | ----------- | -------------------------- | ----------- | ------------------------------------------------------------------------------- |
| `spreadsOnto` | no          | lista de nombres de bloque | ninguno     | Bloques sobre los que se propaga. El primero es en el que se vuelve a convertir |

El bloque recibe ticks aleatorios y sigue a la hierba de vanilla. Donde la luz sobre él es 9 o más, hace cuatro intentos por tick en un punto al azar a hasta un bloque a cada lado y desde tres bloques por debajo hasta uno por encima. El punto se convierte en este bloque si es un bloque de la lista, la luz sobre el punto es 4 o más y el bloque que tiene encima bloquea como mucho 2 de luz. Donde la luz sobre él es menor que 4 y el bloque que tiene encima bloquea más de 2 de luz, vuelve a convertirse en el primer bloque de la lista. `minecraft:dirt` es solo tierra normal y `minecraft:coarse_dirt` es tierra gruesa.

### Brotes

*bloques*

Todas las claves a la vez. Un archivo real solo escribe las que necesita.

```json
{
  "sapling": {
    "soil": ["minecraft:grass_block", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "vines": false,
    "structure": "mypack:ruby_tree"
  }
}
```

Una `structure` sustituye el árbol generado por una de tus plantillas, que es la forma de construir algo que un generador no puede, y no hace falta escribir nada más en el bloque. Si en su lugar nombras varias en `structures`, el brote elige una cada vez que crece, de modo que un bosque no sea el mismo árbol una y otra vez:

```json
{
  "sapling": {
    "structures": [
      { "structure": "mypack:ruby_tree", "weight": 3 },
      { "structure": "mypack:ruby_tree_tall", "weight": 1 }
    ]
  }
}
```

| Clave        | Obligatorio | Valor                      | Por defecto            | Qué hace                                                                                                                                                                                                       |
| ------------ | ----------- | -------------------------- | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | no          | lista de nombres de bloque | ninguno                | Sobre qué crecerá                                                                                                                                                                                              |
| `stages`     | no          | entero                     | `2`                    | Etapas de crecimiento hasta convertirse en árbol                                                                                                                                                               |
| `chance`     | no          | entero                     | `7`                    | Una entre N por random tick                                                                                                                                                                                    |
| `light`      | no          | 0 a 15                     | `9`                    | Nivel de luz necesario                                                                                                                                                                                         |
| `log`        | no          | nombre de bloque           | `minecraft:oak_log`    | Bloque del tronco                                                                                                                                                                                              |
| `leaves`     | no          | nombre de bloque           | `minecraft:oak_leaves` | Bloque de las hojas                                                                                                                                                                                            |
| `height`     | no          | entero                     | `4`                    | Altura del tronco                                                                                                                                                                                              |
| `vines`      | no          | booleano                   | `false`                | `true`: cuelga enredaderas de las hojas. `false`: no cuelga ninguna                                                                                                                                            |
| `structure`  | no          | `namespace:name`           | ninguno                | Crece como esta plantilla en lugar de como un árbol generado                                                                                                                                                   |
| `structures` | no          | lista                      | ninguno                | Varias plantillas en las que crecer, una elegida cada vez que crece. Cada entrada es `{ "structure": "namespace:name", "weight": 3 }`, o un nombre suelto para probabilidades iguales. Sustituye a `structure` |

**Árboles en crecimiento.** Si le das al brote una lista `trees`, ya no suelta su árbol de una sola pieza. Tras sus propias etapas, empieza un árbol que crece unos pocos bloques cada vez, hasta la forma final que indiques. Todas las claves de abajo son opcionales, y sin `trees` no se lee ninguna de ellas, así que el brote funciona como antes. Con `trees` presente, `structure` y `structures` se ignoran y la carga escribe una sola advertencia.

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:birch_sapling", "weight": 1 },
      { "own": true, "weight": 1, "inSteps": true }
    ],
    "steps": 0,
    "blocked": "wait",
    "growBy": "time",
    "stepTicks": 1200,
    "catchUp": "world",
    "catchUpLimit": 0,
    "bonemeal": "step",
    "bonemealTicks": 600,
    "bonemealChecks": false,
    "biomes": ["minecraft:forest"],
    "needsSky": false,
    "needsWater": false,
    "waterRange": 1
  }
}
```

| Clave            | Obligatorio         | Valor                      | Por defecto                                                       | Qué hace                                                                                                                                                                                                                                                                                                                                                          |
| ---------------- | ------------------- | -------------------------- | ----------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `trees`          | no                  | lista de entradas de árbol | ninguno                                                           | Las formas finales en las que puede crecer el brote, cada una con un `weight` opcional (un entero, 1 o más, 1 por defecto). Se elige una cuando empieza el árbol. Véase más abajo Entradas de árbol                                                                                                                                                               |
| `steps`          | no                  | `0`, o de 4 a 64           | `0`                                                               | Cuántos pasos da el árbol desde que empieza hasta su tamaño completo. `0` lo calcula a partir de la altura y la anchura de la forma elegida, dentro de 4 a 64. Otro valor fuera de 4 a 64 se ajusta a ese límite y escribe una advertencia. `stages` son las etapas propias del brote antes de que empiece el árbol; `steps` es el crecimiento del árbol después  |
| `blocked`        | no                  | `wait`, `reset`, `drop`    | `wait`                                                            | Qué pasa cuando un paso no tiene sitio para sus troncos. `wait` lo intenta de nuevo en la siguiente probabilidad. `reset` quita todo lo que colocó el árbol y devuelve el brote a la etapa 0. `drop` quita todo y suelta el brote como objeto                                                                                                                     |
| `growBy`         | no                  | `chance`, `time`           | `chance`                                                          | `chance` da un paso cada vez que un tick de crecimiento supera `chance` y se cumplen las condiciones. `time` da un paso cada `stepTicks` ticks de tiempo de juego mientras se cumplan las condiciones                                                                                                                                                             |
| `stepTicks`      | con `growBy` `time` | entero, 1 o más            | ninguno                                                           | Ticks por paso en el modo por tiempo. Las etapas propias del brote también cuentan, así que desde plantarlo hasta el árbol completo tarda `stepTicks` por las etapas más `steps`. Si falta con `growBy` `time`, el brote crece por probabilidad y la carga escribe un error                                                                                       |
| `catchUp`        | no                  | `world`, `pause`           | `world`                                                           | Modo por tiempo mientras el chunk está descargado. `world` abona ese tiempo cuando el chunk vuelve a cargarse, juzgado por las condiciones tal como están en ese momento. `pause` no lo abona                                                                                                                                                                     |
| `catchUpLimit`   | no                  | entero, 0 o más            | `0` (sin límite)                                                  | El máximo de pasos que puede recuperar una carga de chunk. El resto del tiempo ganado se descarta                                                                                                                                                                                                                                                                 |
| `bonemeal`       | no                  | `step`, `time`, `off`      | brote: una etapa por uso como antes; árbol en crecimiento: `step` | `step` da un paso por uso, una etapa del brote o un paso de crecimiento, sin tirada de probabilidad. `time` suma `bonemealTicks` al reloj; en modo por probabilidad actúa como `step`. `off` hace que el polvo de hueso no haga nada y no se gaste, tanto en el brote como en el árbol. El modo de polvo de hueso de crecer agachado (`sneak`) sigue a esta clave |
| `bonemealTicks`  | no                  | entero, 0 o más            | `0`                                                               | Ticks que suma un uso con `bonemeal` `time`                                                                                                                                                                                                                                                                                                                       |
| `bonemealChecks` | no                  | booleano                   | `false`                                                           | `true`: un paso con polvo de hueso también necesita las condiciones, y el espacio siempre se comprueba. `false`: no las necesita, y solo se comprueba el espacio                                                                                                                                                                                                  |
| `biomes`         | no                  | lista de ids de bioma      | cualquier bioma                                                   | El árbol solo crece en estos biomas                                                                                                                                                                                                                                                                                                                               |
| `needsSky`       | no                  | booleano                   | `false`                                                           | Como en las plantas. `true`: la punta que crece debe ver el cielo. `false`: no necesita cielo                                                                                                                                                                                                                                                                     |
| `needsWater`     | no                  | booleano                   | `false`                                                           | Como en las plantas. `true`: el agua debe estar cerca de la base. `false`: no necesita agua                                                                                                                                                                                                                                                                       |
| `waterRange`     | no                  | entero                     | `1`                                                               | A qué distancia de la base se busca agua                                                                                                                                                                                                                                                                                                                          |

`light`, `biomes`, `needsSky` y `needsWater` son las condiciones, en los dos modos. `chance` solo se lee cuando `growBy` es `chance`; en un brote conserva su sentido de una entre N, y cada paso de crecimiento pasa con las mismas probabilidades de una entre N que una etapa. El agua y el bioma se comprueban en la base del árbol. La luz y el cielo se leen en la punta que crece, de modo que la copa propia del árbol nunca le hace sombra. Las reglas de agua que ya tiene un bloque de brote siguen valiendo mientras sea brote.

En modo por tiempo, a un árbol que ha estado descargado se le abona el tiempo que le faltó cuando su chunk vuelve a cargarse, juzgado por las condiciones tal como están en ese momento. Una noche o una sequía que cayó en el tiempo descargado no se resta por separado. Un árbol que creció en modo `time` sigue creciendo con randomTickSpeed 0, pero un brote que colocó la generación del mundo o una estructura solo empieza desde un tick aleatorio, así que con randomTickSpeed 0 espera.

El tronco de una plantilla `structure` debe estar sobre su columna central, que es el centro del ancho y del fondo de la plantilla, redondeado hacia abajo. El árbol gira y refleja alrededor de esa columna, así que el tronco se queda donde estaba el brote en cada giro. Una plantilla sin ningún tronco a menos de un bloque de la columna se coloca entera de una vez, y también una sin troncos.

El polvo de hueso funciona en cualquier tronco del árbol, en cada columna de un tronco de 2x2 y en cada tronco que hay encima, no solo en la base. Sigue a `bonemeal`, y el árbol da un paso.

Un cuadrado 2x2 de brotes por tiempo hace un solo árbol: el primer brote del cuadrado que llega a su tiempo crece el árbol gigante, y los otros tres se gastan con él.

Si editas una plantilla o la lista `trees`, o quitas el brote, los árboles que ya crecían desde él dejan de crecer; los bloques se quedan donde están y el registro dice por qué. Un bloque del mismo tipo que el árbol que un comando como `/setblock` pone en el sitio de un árbol entre dos comprobaciones cuenta como parte del árbol.

Una forma de más de 4096 bloques, o que quede fuera de una caja de 48 bloques de ancho, 64 de alto y 48 de fondo alrededor del inicio, crece entera de una vez con una línea en el registro. Esa caja llega a 24 bloques en cada dirección hacia los lados, 16 hacia abajo y 47 hacia arriba.

Cada entrada de árbol es una de `structure`, `vanilla` u `own`:

```json
{
  "trees": [
    { "structure": "mypack:oak_tall", "weight": 3, "turns": [{ "turn": "half", "weight": 2 }, "none"], "mirrors": ["none", "frontback"] },
    { "vanilla": "minecraft:dark_oak_sapling" },
    { "own": true, "inSteps": true }
  ]
}
```

| Campo              | Valor                                                | Por defecto                                                                                                           | Qué hace                                                                                                                                                                               |
| ------------------ | ---------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | `namespace:name` de una plantilla                    | ninguno                                                                                                               | La forma final es la plantilla, centrada en el brote como un `structure` de arriba, y luego reflejada y girada alrededor de su columna central. El tronco debe estar sobre esa columna |
| `turns`, `mirrors` | listas, como los `turns` y `mirrors` de un `imprint` | solo `none`                                                                                                           | Se eligen una vez cuando empieza el árbol. Solo una entrada `structure` las lee; en las demás escriben una advertencia                                                                 |
| `vanilla`          | `minecraft:<name>_sapling`                           | ninguno                                                                                                               | La forma final es el árbol que ese brote vanilla crecería en este sitio, con sus propias probabilidades y su regla 2x2. Un id de otro mod es un error y la entrada se descarta         |
| `own`              | `true`                                               | ninguno                                                                                                               | La forma final es el árbol que crece el propio brote elegido. Un bloque tuyo usa su árbol generado; un brote vanilla usa el suyo, como con `vanilla`                                   |
| `inSteps`          | booleano                                             | `true` para `structure`, `vanilla`, y `own` en un brote vanilla o de RDPL; `false` para `own` en un brote de otro mod | `true` hace crecer el árbol por pasos. `false` coloca la forma entera cuando empieza el árbol, así que un árbol de otro mod crece como lo dibujó su mod, salvo que lo actives          |
| `weight`           | entero, 1 o más                                      | `1`                                                                                                                   | Su parte en la elección                                                                                                                                                                |

## Contenedores

*bloques e ítems*

`<namespace>/blocks/*.json`, `<namespace>/items/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "mypack:tab",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222
  },
  "variants": { "crate": { "hardness": 2.5 } }
}
```

`<namespace>/items/*.json`

```json
{
  "type": "container",
  "container": {
    "rows": 2,
    "columns": 9,
    "curioSlot": "belt"
  },
  "variants": { "pouch": { "maxSize": 1 } }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| Ajuste            | Tipo             | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------------- | ---------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | entero           | `3`         | Cuántas filas de ranuras, de 1 a 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `columns`         | entero           | `9`         | Cuántas ranuras por fila, de 1 a 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `lootTable`       | texto            | vacío       | Una tabla de botín que se sortea dentro del bloque la primera vez que algo accede a su contenido, ya sea un jugador al abrirlo, una tolva, un comparador o al romperlo, exactamente como se llena un cofre de mazmorra. Un contenedor que coloca un jugador nunca la sortea. Vacío lo deja empezando vacío                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `chestModel`      | booleano o texto | `false`     | `true` lo dibuja como un cofre con una tapa que se abre, usando el aspecto del cofre de vanilla; un nombre de textura como `mypack:entity/chest/strongbox` usa en su lugar tu propia hoja de cofre, tanto para el bloque colocado como para el ítem. `false` lo dibuja como un bloque normal con tu propia textura. Un bloque con modelo de cofre también pone `opaque` a `false` por defecto, como un cofre de vanilla, de modo que la luz no se corta en el bloque y el cofre no se dibuja oscuro                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `facing`          | booleano         | `false`     | `true`: el bloque colocado gira su frente, el lado norte del modelo, hacia el jugador. En 1.12.2 tu archivo blockstate debe nombrar las variantes, por ejemplo `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`; en versiones posteriores el blockstate generado gira el modelo, y tu propio archivo también puede nombrar `facing`. Las estructuras también lo giran. Solo para bloques; en un ítem, o junto con `chestModel` o `shulkerModel`, se registra un error                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `shulkerModel`    | booleano o texto | `false`     | `true` lo dibuja como una caja de shulker cuya tapa se levanta y gira al abrirse, con los sonidos de apertura y cierre de la caja de shulker de vanilla y su dibujo morado de vanilla; un nombre de textura como `minecraft:entity/shulker/shulker_red`, o tu propia hoja con el diseño de la de vanilla, dibuja eso en su lugar, tanto para el bloque colocado como para el ítem. La caja mira hacia el lado del bloque contra el que se colocó, como una caja de shulker de vanilla, así que queda de pie en un suelo, cuelga de un techo y se tumba contra una pared. Pone `opaque` en `false` por defecto, como lo hace `chestModel`. Si se ponen ambos, se dibuja un cofre y `shulkerModel` se ignora, con una línea de error que lo dice. `false` dibuja según lo que ponga `chestModel`                                                                                                                                     |
| `guiTexture`      | texto            | vacío       | Tu propia imagen de fondo para la pantalla. Vacío dibuja una a partir de la pantalla del cofre de vanilla, con el tamaño que necesiten las filas y columnas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `guiWidth`        | entero           | ninguno     | Cuánto mide de ancho la pantalla, dibujada desde la esquina superior izquierda de esa imagen leída como una hoja de 256 por 256, obligatoria con `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `guiHeight`       | entero           | ninguno     | Cuánto mide de alto la pantalla, obligatoria con `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `keepContents`    | booleano         | `false`     | `true`: al romper el bloque, cae como un solo objeto que conserva todo lo que tiene dentro, igual que una caja de shulker, y al colocar ese objeto todo vuelve a su sitio. Cae como sí mismo en lugar de cualquier lista `drops`, con cualquier herramienta y también en una explosión, conserva el nombre puesto en el yunque y no se apila; si un jugador en modo creativo rompe uno vacío, no cae nada. La descripción del objeto indica cuántas pilas contiene. No cabe en otro contenedor del pack ni en uno que se lleve encima, y una tolva no puede meterlo en un bloque con `keepContents`, así que nada queda anidado; un objeto contenedor que ya estuviera dentro cae al romperse el bloque. Solo para bloques. `false`: el contenido se desparrama como siempre                                                                                                                                                       |
| `ender`           | booleano         | `false`     | `true` abre el almacén propio del jugador en lugar de las ranuras del contenedor, igual que un cofre de ender. `false` abre las ranuras propias del contenedor. Todo contenedor con `ender` en `true`, bloque u objeto, llevado en la mano o en una ranura de Curios, abre ese mismo almacén, y lo que cada jugador mete es solo suyo, salvo que `enderOwner` elija otro almacén. El almacén se guarda con el mundo, uno por jugador en todas las dimensiones, y se conserva al morir; tiene hasta 108 ranuras, y un contenedor muestra las primeras `rows` × `columns`, así que uno más pequeño deja el resto fuera de la vista sin perderlo. `lootTable` y `keepContents` se ignoran en él, con una línea de error que lo indica. Una tolva o una tubería solo puede meter objetos en él si `enderAutomation` es `true`                                                                                                          |
| `enderAutomation` | booleano         | `false`     | Solo en un bloque con `ender`. `true`: las tolvas, las tuberías y los comparadores trabajan entonces con el almacén del jugador que colocó el bloque, esté conectado o no: meten objetos, los sacan y leen cuánto está lleno, en las primeras `rows` × `columns` ranuras. Quien abra el bloque sigue viendo su propio almacén. Un bloque colocado por cualquier cosa que no sea un jugador, o colocado antes de poner esta opción en `true` en una versión anterior, no tiene dueño y sigue cerrado a la automatización hasta que se rompe y se vuelve a colocar. Sin `ender`, se ignora con una línea de error. `false`: las tolvas, las tuberías y los comparadores no pueden llegar al almacén                                                                                                                                                                                                                                  |
| `contentsLine`    | booleano         | `false`     | Solo para ítems: `true` añade una línea a la descripción del ítem, `Holds 3 stacks`, que cuenta los stacks que contiene, igual que ya hace un bloque con `keepContents`. `false` no muestra esa línea en el ítem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `enderChest`      | boolean          | `false`     | `true`, en un contenedor con `ender`, 27 ranuras como máximo, `enderOwner` `player` y sin `enderAutomation`: abre el cofre de ender vanilla del dueño en lugar del almacén propio del jugador, mientras el dueño está conectado. En cualquier otro contenedor se registra y se ignora. `false`: abre el almacén propio del jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `enderOwner`      | texto            | `player`    | En un contenedor `ender`, cuyo almacén se abre. `player`: el de quien lo abre. `team`: un almacén compartido por el equipo de quien lo abre. `placer`: el almacén del jugador que colocó el bloque, para todos. Sin equipo, o sin colocador como un ítem llevado, se abre el almacén propio de quien lo abre. En un contenedor sin `ender` se registra y se ignora                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `tooltip`         | booleano         | `false`     | `true`: el objeto recibe líneas grises de descripción sobre el contenedor: de quién es el almacén de ender que abre, en qué se coloca o a qué se lava, los usos restantes y la ranura de Curios, cada una solo donde aplique. Con `vanillaClients` activado, no se muestra ninguna. `false`: sin esas líneas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `blacklist`       | lista de texto   | ninguno     | Ítems que no se pueden meter, como ids de ítem o etiquetas de ítem con `#`. Los clics, los shift-clics y las tolvas los rechazan. Los ítems contenedor y las cajas tipo shulker que guardan su contenido ya se rechazan siempre                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `uses`            | entero           | `0`         | En un ítem contenedor que se lleva puesto, cuántas veces se puede abrir. Cada apertura gasta una; al llegar al límite se queda en el inventario y no se abre. Una barra muestra lo que queda. `0` es ilimitado. Un bloque lo ignora, con una línea de error que lo indica                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `wornOut`         | texto            | `keep`      | Qué hace un contenedor llevado cuando se agotan sus `uses`: `keep` se queda y se niega a abrirse, `break` se gasta al abrirlo por última vez. El contenido del almacén del Ender nunca se pierde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `washesTo`        | texto            | vacío       | Haz clic derecho sobre un caldero con agua con este ítem y se convierte en el ítem indicado aquí, `modid:item`, conservando su contenido, su nombre y todo lo demás guardado en él. El agua del caldero baja un nivel, como pasa con una armadura de cuero, también en creativo. Ambos ítems necesitan los mismos `rows`, `columns` y `ender`; si no, una línea de error lo dice y no se lava nada. Agacharse lo evita. Vacío: un caldero no hace nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `placesAs`        | texto            | vacío       | Agachado, clic derecho sobre un bloque con este ítem lo coloca como el bloque contenedor indicado aquí, `modid:block`, con todo lo de dentro y su nombre, y el ítem se gasta. El meta propio de la pila elige la variante de bloque del mismo número. El bloque necesita `keepContents` (o `ender`, y entonces el ítem también necesita `ender`) y los mismos `rows` y `columns`; si no, una línea de error lo indica y el ítem no se coloca. Al romper ese bloque, se suelta de nuevo este ítem con el contenido, en lugar del ítem propio del bloque. El desgaste del ítem (`uses`) se queda en el bloque colocado y vuelve con el ítem soltado: cada apertura del bloque gasta un uso, ninguno en modo creativo, y al llegar al límite se aplica `wornOut`, donde `break` quita el bloque sin soltar ningún ítem, solo el contenido que guardaba. Sin agacharse, el ítem se abre como antes. Vacío: el ítem no se puede colocar |
| `rename`          | booleano         | `false`     | `true`: la pantalla del ítem recibe un pequeño botón `Aa` en la barra de título. Abre una pantalla de texto; Listo le pone nombre al ítem (hasta 35 caracteres, como en un yunque) y vuelve a abrir la pantalla con el nuevo nombre en el título, y un nombre vacío lo borra. Funciona para un ítem en la mano, puesto en una ranura de Curios o en `ender`. Necesita este mod en el cliente; un cliente sin él nunca ve el botón. `false`: sin botón                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `wornModel`       | booleano         | `false`     | `true`, con `curioSlot` puesto: mientras el ítem se lleva en una ranura de Curios, se dibuja en la espalda de quien lo lleva con su propio modelo de ítem, para todos los jugadores, incluido tú mismo en tercera persona. Solo se dibuja el primer ítem de ese tipo que se lleve, y no se dibuja nada mientras quien lo lleva es invisible. Necesita este mod en el cliente; un cliente sin él no ve nada en la espalda y lo demás no cambia. `false`: no se dibuja nada                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `curioSlot`       | texto            | vacío       | Solo para ítems: la ranura de Curios en la que se puede llevar puesto, `back`, `belt`, `body`, `charm`, `head`, `necklace`, `ring` o cualquier ranura que añada otro mod. Una mochila suele usar `back`. Se ignora, sin que el resto del ítem deje de funcionar, cuando Curios no está instalado. La clave de 1.12.2 `bauble` se lee como esta y acepta los nombres de Baubles: `amulet` pasa a ser `necklace`, `ring` da dos ranuras de anillo, `belt`, `head`, `body` y `charm` conservan su nombre, y `trinket` encaja en todas esas ranuras. Cualquier otro nombre deja el ítem sin poder llevarse, con una línea de error                                                                                                                                                                                                                                                                                                     |

Un bloque contenedor colocado puede cambiar de tamaño según su variante. Aquí el bloque es de 3 por 9, la variante `big` de 6 por 9 y la variante `wide` de 3 por 12:

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": {},
    "big": { "container": { "rows": 6 } },
    "wide": { "container": { "columns": 12 } }
  }
}
```

| Clave     | Tipo | Por defecto   | Qué hace                                                                                            |
| --------- | ---- | ------------- | --------------------------------------------------------------------------------------------------- |
| `rows`    | int  | el del bloque | Filas de esta variante al colocarla, de 1 a 9; lo demás se recorta a eso con una línea de error     |
| `columns` | int  | el del bloque | Columnas de esta variante al colocarla, de 1 a 12; lo demás se recorta a eso con una línea de error |

En una variante de bloque solo puede cambiar el tamaño; cualquier otra clave se notifica como desconocida. Una variante sin `container` conserva el tamaño del bloque, y un bloque sin `container` lo ignora con una línea de error. El tamaño se lee cuando el contenedor se coloca, se abre, se mejora o se deposita desde un objeto llevado, así que el `placesAs` de un contenedor llevado necesita el mismo tamaño que al menos una variante del bloque, y una variante solo se coloca con ese objeto si su tamaño coincide. Una mejora a una variante se rechaza si esta es más pequeña que el contenedor que se mejora.

**Nueve filas por doce es el límite**, lo máximo que cabe en una pantalla. Un pack que pida más se recorta a ese límite con una línea de error que lo indica. Una advertencia sobre la más alta: una pantalla de nueve filas mide 276 píxeles, y una pantalla de 1080 con la escala de GUI en `auto` ofrece 270, de modo que la parte superior e inferior se recortan tres píxeles cada una; con escala 3 se ve entera.

**La pantalla se dibuja, no se distribuye.** Un contenedor de nueve columnas o menos y seis filas o menos usa la pantalla del cofre de vanilla tal cual, así que se ve exactamente como un cofre de ese tamaño. Cualquier cosa mayor se ensambla a partir de la misma imagen al dibujar: el borde superior, una fila de ranuras repetida hasta ajustarse y la parte inferior con el inventario del propio jugador, de modo que un pack puede pedir tamaños que ninguna pantalla de vanilla cubre sin distribuir una imagen propia. `guiTexture` anula todo eso cuando un pack quiere su propio aspecto, y entonces `guiWidth` y `guiHeight` deben indicar su tamaño o se usa la dibujada y una línea de error lo dice.

**Qué hace el bloque.** Conserva su contenido al guardar y recargar, lo suelta al romperse, responde a un comparador según lo lleno que esté y conserva las filas y columnas con las que se creó, de modo que cambiarlas después en el pack deja los contenedores que ya hay en un mundo como estaban. Un ítem contenedor o un bloque contenedor no se puede meter dentro de un contenedor. `chestModel` también le da el sonido de apertura del cofre y la animación de la tapa; si se deja desactivado, el bloque se dibuja con su propia textura como cualquier otro bloque, así que sirven igual una caja, un barril o un armario.

**Un contenedor de ender es un almacén por jugador.** Poner `ender` en `true` en un contenedor que ya tiene cosas deja esas cosas donde estaban: un objeto las mantiene fuera de la vista, y vuelven a aparecer si `ender` es `false`, y un bloque las suelta al romperse. Nada del almacén viaja con el objeto, así que una mochila de ender puede soltarse, perderse o intercambiarse sin que su contenido vaya con ella. Sin `enderAutomation`, una tolva todavía puede sacar lo que el bloque contenía antes de poner `ender` en `true`, y un comparador lee esos restos, no el almacén. Con la opción, el bloque recuerda quién lo colocó, y todo lo que una tolva o una tubería mueve entra o sale del almacén de ese jugador, el mismo que abren sus bolsas y los demás bloques de ender.

**Colorear un cofre.** La hoja del cofre es una textura normal, de modo que un mapa de píxeles puede recolorear la de vanilla sin dibujar un solo píxel: extiéndela con `extends`, dale un `tint`, y luego nombra ese mapa en `chestModel`.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

**Un ítem contenedor es una bolsa**, un ítem de tipo `container` que lleva el mismo bloque `container` con `rows` y `columns`; se abre con clic derecho y conserva su contenido al cambiar de manos. Sin el objeto `container` tiene una sola fila de nueve. Dale `curioSlot` y, donde Curios esté instalado, va en esa ranura y una tecla lo abre sin quitárselo, `V` por defecto, reasignable en Resource Data Pack Loader dentro de los controles. Al pulsarla de nuevo, con un contenedor puesto ya abierto, pasa al siguiente que lleves y da la vuelta al llegar al final, de modo que se pueda acceder a varios llevados a la vez. La tecla solo aparece cuando Curios está presente, y todo lo demás del ítem, el clic derecho y su inventario, funciona esté o no. La posibilidad de llevar la bolsa puesta la escribe el mod por ti en la etiqueta de Curios de esa ranura.

**La tabla de botín se llena en el primer uso**, no al colocar el bloque, que es lo que la hace útil en una estructura: quien lo abra primero recibe el sorteo, y una tolva o un comparador que lo alcance antes lo sortea igual. La misma tabla puede usarse con `lootTable` en una forma de impronta o en una parcela de aldea, de modo que un pack puede colocar estos contenedores mediante worldgen y abastecerlos del mismo modo.

**Cualquier ítem se puede llevar puesto.** `curioSlot` es también una clave de ítem, no solo de contenedor, así que un anillo, un collar o un amuleto no necesita contenedor. El ítem va a esa ranura de Curios y, mientras está en ella, `wornEffects` y `wornAttributes` se aplican a quien lo lleva. La clave `bauble` de 1.12.2 se lee como `curioSlot`.

```json
{
  "curioSlot": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "maxSize": 1 } }
}
```

Una entrada de `wornEffects` admite `potion`, `amplifier`, `ambient` y `showParticles`, que aquí es `false`. No tiene `duration`: el efecto se mantiene mientras el ítem esté puesto y se desvanece uno o dos segundos después de quitarlo. Una entrada de `wornAttributes` admite `attribute`, `amount` y `operation`, donde `0` suma, `1` multiplica la base y `2` multiplica el total, y el cambio se retira junto con el ítem. No hay `uuid`: el cambio lleva el nombre del ítem, así que dos ítems iguales puestos a la vez comparten un solo cambio y no se acumulan. Ambos se leen una vez por segundo y nunca se guardan con el jugador.

### Mejorar un contenedor

*items*

`<namespace>/items/*.json`

```json
{
  "type": "container_upgrade",
  "creativeTab": "tools",
  "upgrade": {
    "paths": [
      { "fromBlock": "mypack:wood_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "mypack:copper_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest[facing=north]", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

| Ajuste         | Tipo             | Por defecto | Qué hace                                                                                                                                                                                                                       |
| -------------- | ---------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `paths`        | lista de objetos | ninguno     | Los cambios que puede hacer este ítem, cada uno con un `fromBlock` y un `toBlock`. Se usa la primera entrada cuyo `fromBlock` coincide                                                                                         |
| `fromBlock`    | texto            | ninguno     | El bloque contenedor sobre el que actúa el ítem                                                                                                                                                                                |
| `fromItem`     | texto            | ninguno     | El ítem contenedor llevado sobre el que actúa la ruta, como un id de ítem como `mypack:backpack`. Úsalo junto con `toItem`, en lugar de `fromBlock` y `toBlock`                                                                |
| `toItem`       | texto            | ninguno     | El ítem contenedor en el que se convierte, escrito de la misma forma. Debe tener al menos tantas ranuras                                                                                                                       |
| `toBlock`      | texto            | ninguno     | El bloque contenedor en el que se convierte. Debe tener al menos tantas ranuras                                                                                                                                                |
| `consume`      | booleano         | `true`      | `true`: gasta un ítem por mejora. Un jugador en modo creativo nunca gasta ninguno. `false`: una mejora no gasta ningún ítem                                                                                                    |
| `unopenedLoot` | texto            | `refuse`    | Qué hacer con un contenedor cuyo botín aún no se ha sorteado. `refuse` pide al jugador que lo abra primero; `carry` traslada la tabla de botín pendiente, de modo que se sortea la primera vez que se abre el contenedor mayor |

Cada entrada de `paths` puede fijar además estos ajustes, que deciden cómo se mueve el contenido.

| Ajuste de ruta | Tipo             | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                 |
| -------------- | ---------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `contents`     | texto            | `container` | Qué mueve la ruta. `container` es el cambio entre dos contenedores de este cargador; `slots` mueve los ítems a través del inventario, así que sirve con cualquier bloque de almacenamiento de cualquier mod; `nbt` conserva íntegros los datos guardados de la entidad de bloque, para dos bloques que guardan igual. La regla de ranuras de `toBlock` rige en `container` y en `slots` salvo que `fewerSlots` sea `fit` |
| `linked`       | texto            | `refuse`    | En una ruta `slots`, qué hacer con un cofre doble o cualquier bloque que comparta su almacenamiento con otro. `refuse` lo rechaza; `half` mejora solo el bloque pulsado. Una ruta `nbt` siempre lo rechaza                                                                                                                                                                                                               |
| `fewerSlots`   | texto            | `refuse`    | En una ruta `slots`, si se admite un destino con menos ranuras de las que muestra el bloque antiguo. `refuse` lo rechaza; `fit` coloca los ítems en las ranuras que hay y aun así rechaza si no caben todos                                                                                                                                                                                                              |
| `strict`       | booleano         | `true`      | `true`: en una ruta `slots`, rechaza lo que no puede mover con exactitud: un fluido, incluido el combustible que un bloque guarda solo en sus datos guardados, y un bloque cuyas ranuras muestran ítems distintos de los que guarda. `false`: mueve lo que muestran las ranuras                                                                                                                                          |
| `state`        | texto            | `carry`     | En una ruta `slots` o `nbt`, el estado del bloque nuevo. `carry` conserva la orientación, el eje, la rotación y el anegamiento del antiguo donde el nuevo los tiene; `named` le da el estado escrito en `toBlock`, donde los corchetes tras el nombre contienen sus propiedades, como en `mypack:iron_chest[facing=north]`. Un `toBlock` con corchetes se toma siempre tal como está escrito                             |
| `advancement`  | texto            | vacío       | Un logro que el jugador debe haber conseguido para usar esta ruta. Sin él, la barra de acciones lo indica y el ítem se conserva                                                                                                                                                                                                                                                                                          |
| `gate`         | nombre de puerta | vacío       | Una [puerta](06-the-world-1.md#puertas) que debe estar abierta para que el jugador use esta ruta. Una puerta cerrada la rechaza y conserva el ítem                                                                                                                                                                                                                                                                       |

**Qué se conserva.** Cada ítem sigue en su número de ranura, igual que la orientación, el nombre personalizado y el candado. Un destino con más columnas muestra los mismos ítems en otra disposición, porque las ranuras se cuentan de izquierda a derecha y de arriba abajo. Una tabla de botín fijada en el destino se ignora si el contenedor ya tiene contenido. Una ruta coincide solo con el ID del bloque, sin metadatos. El destino toma su estado predeterminado, con la orientación copiada.

**Cómo sostenerlo.** Sostén el ítem en la mano principal y haz clic derecho en el contenedor. Un ítem en la mano secundaria solo funciona al agacharse con la mano principal vacía. En modo aventura se abre la pantalla del contenedor, el kit se conserva y no hay intercambio.

**Cuándo lo rechaza.** El ítem se conserva y la barra de acción dice el motivo: el contenedor equivocado, un destino más pequeño, otra persona lo tiene abierto, el botín aún no se ha sorteado o un terreno que el jugador no puede modificar. Los cofres de vanilla y el almacenamiento de otros mods se abren como siempre.

**Otro almacenamiento.** Una ruta `slots` saca los ítems a través del inventario y los coloca en el bloque nuevo, de modo que el bloque antiguo puede ser un cofre de vanilla, un barril o el almacenamiento de otro mod, y el nuevo también. Una ruta `nbt` traslada los datos guardados tal cual. Eso solo es seguro entre dos bloques que guardan igual, así que la mejora prueba antes el bloque nuevo y rechaza si no conservaría lo que se le da. Las claves que no hacen nada en una ruta se nombran en el registro: `linked`, `fewerSlots`, `strict` y `state` en una ruta `container`, y `linked` y `fewerSlots` en una ruta `nbt`.

**Lo que ve el jugador.** Un rechazo aparece en la barra de acción y el ítem se conserva: «Alguien tiene abierto ese contenedor», «Dos bloques comparten este almacén» para un cofre doble sin `linked: half`, y «Hay algo dentro que no se puede mover». Este último cubre una ruta estricta que se topa con un fluido, un bloque cuyo contenido no se puede sacar o devolver por completo y un destino que no puede guardar lo que había dentro. Un contenedor cuyo botín no se ha sorteado se rechaza en toda ruta salvo que `unopenedLoot` sea `carry`. Trasladar una tabla pendiente exige un destino que también guarde una tabla de botín y, en una ruta `slots`, un bloque que aún no contenga ítems.

**Lo que dice el registro.** Al cargar los ítems, el registro nombra una ruta que nunca puede funcionar: un `fromBlock` o un `toBlock` que no es un contenedor (en una ruta `container`), un bloque que se convierte en sí mismo, un `toBlock` con menos ranuras (entre los contenedores de este cargador), un bloque que no guarda nada, un bloque que son dos bloques y por eso nunca funciona, y un bloque desconocido, que omite la entrada. Una ruta sin `fromBlock` o sin `toBlock` se omite.

## Tipos de ranura de Curios

*ítems*

`<namespace>/curioslots/*.json`

```json
{
  "size": 2,
  "order": 5,
  "icon": "mypack:slot/gem",
  "cosmetic": true,
  "dropRule": "ALWAYS_KEEP",
  "renderToggle": true,
  "entities": ["minecraft:player"]
}
```

Un archivo aquí añade un tipo de ranura de Curios, o remodela uno que Curios ya tiene, y un ítem lo nombra en `curioSlot`. El nombre del archivo es el id de la ranura, así que `gem.json` es la ranura `gem`. Los jugadores ven su nombre por la clave lang `curios.identifier.gem`, y el icono de la casilla vacía es la textura en `assets/<namespace>/textures/slot/<name>.png`. La versión de 1.12.2 no tiene esa carpeta, porque las ranuras de Baubles son fijas.

| Clave          | Obligatorio | Valor                                              | Por defecto        | Qué hace                                                                                         |
| -------------- | ----------- | -------------------------------------------------- | ------------------ | ------------------------------------------------------------------------------------------------ |
| `size`         | no          | entero                                             | `1`                | Cuántas casillas tiene la ranura                                                                 |
| `order`        | no          | entero                                             | el de Curios       | Dónde se coloca la ranura en la pantalla de Curios, la más baja primero                          |
| `icon`         | no          | `namespace:name`                                   | ninguno            | El icono de la casilla vacía, de `textures/slot/<name>.png` en ese namespace                     |
| `cosmetic`     | no          | booleano                                           | `false`            | `true`: añade una casilla cosmética por cada casilla de la ranura. `false`: no añade ninguna     |
| `dropRule`     | no          | `DEFAULT`, `ALWAYS_DROP`, `ALWAYS_KEEP`, `DESTROY` | el de Curios       | Qué pasa con los ítems que contiene cuando muere quien los lleva                                 |
| `renderToggle` | no          | booleano                                           | el de Curios       | `true`: la ranura tiene el botón que oculta lo que se lleva en ella. `false`: no tiene ese botón |
| `entities`     | no          | lista de ids de entidades                          | `minecraft:player` | Qué entidades reciben la ranura                                                                  |

## Campanas

*bloques*

`<namespace>/blocks/*.json`

```json
{
  "type": "bell",
  "material": "iron",
  "soundType": "metal",
  "renderLayer": "cutout",
  "creativeTab": "decorations",
  "bell": {
    "swing": true,
    "sound": "minecraft:block.note_block.bell",
    "resonateSound": "minecraft:block.note_block.chime"
  },
  "variants": { "village_bell": { "hardness": 5.0, "resistance": 30 } }
}
```

Y su blockstate, `assets/mypack/blockstates/village_bell.json`, con claves `attachment` y `facing`:

```json
{
  "variants": {
    "attachment=floor,facing=north": { "model": "mypack:block/village_bell_floor" },
    "attachment=floor,facing=east": { "model": "mypack:block/village_bell_floor", "y": 90 },
    "attachment=floor,facing=south": { "model": "mypack:block/village_bell_floor", "y": 180 },
    "attachment=floor,facing=west": { "model": "mypack:block/village_bell_floor", "y": 270 },
    "attachment=ceiling,facing=north": { "model": "mypack:block/village_bell_ceiling" },
    "attachment=ceiling,facing=east": { "model": "mypack:block/village_bell_ceiling", "y": 90 },
    "attachment=ceiling,facing=south": { "model": "mypack:block/village_bell_ceiling", "y": 180 },
    "attachment=ceiling,facing=west": { "model": "mypack:block/village_bell_ceiling", "y": 270 },
    "attachment=single_wall,facing=east": { "model": "mypack:block/village_bell_wall" },
    "attachment=single_wall,facing=south": { "model": "mypack:block/village_bell_wall", "y": 90 },
    "attachment=single_wall,facing=west": { "model": "mypack:block/village_bell_wall", "y": 180 },
    "attachment=single_wall,facing=north": { "model": "mypack:block/village_bell_wall", "y": 270 },
    "attachment=double_wall,facing=east": { "model": "mypack:block/village_bell_between_walls" },
    "attachment=double_wall,facing=south": { "model": "mypack:block/village_bell_between_walls", "y": 90 },
    "attachment=double_wall,facing=west": { "model": "mypack:block/village_bell_between_walls", "y": 180 },
    "attachment=double_wall,facing=north": { "model": "mypack:block/village_bell_between_walls", "y": 270 }
  }
}
```

| Ajuste          | Tipo             | Por defecto                        | Qué hace                                                                                                                                                                                                        |
| --------------- | ---------------- | ---------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | booleano         | `true`                             | `true`: dibuja la parte oscilante a partir de un archivo de modelo propio y la hace oscilar cuando suena la campana. `false`: dibuja la campana entera a partir de los modelos del blockstate, sin nada animado |
| `sound`         | nombre de sonido | `minecraft:block.note_block.bell`  | Se reproduce cuando suena la campana. Vacío la hace sonar en silencio                                                                                                                                           |
| `resonateSound` | nombre de sonido | `minecraft:block.note_block.chime` | Se reproduce cuando la campana resuena porque hay saqueadores cerca. Vacío la hace resonar en silencio                                                                                                          |

**Cuelga como la campana del propio juego.** Colocada sobre un bloque, se apoya en el suelo, girada hacia donde miras; bajo un bloque, cuelga del techo; contra una pared, cuelga de esa pared, y entre dos paredes cuando el lado opuesto también es sólido. Se cae cuando desaparece lo que la sostiene, y una campana entre dos paredes pasa a ser una campana de una sola pared cuando una de ellas desaparece. Su hitbox sigue la de vanilla en cada uno de los cuatro casos, de modo que `bounds` no se lee.

**Qué la hace sonar.** Usarla por el lateral del cuerpo, bajo la viga: una campana de suelo por las dos caras que recorre su viga, una campana de pared por las dos caras junto a la pared, una campana de techo por cualquier lado. La parte superior, la inferior y cualquier cosa por encima del cuerpo no hacen nada. Una señal de redstone la hace sonar una vez al activarse, y una flecha, una bola de nieve o cualquier otro proyectil la hace sonar al golpear un lado que una mano podría alcanzar. El cuerpo oscila alejándose del lado por el que lo golpearon durante dos segundos y medio; la redstone lo hace oscilar en la dirección hacia la que mira la campana.

**Qué hace un toque.** Los aldeanos a menos de 32 bloques lo oyen y corren a casa a esconderse durante quince segundos, como los manda la campana del propio juego. Cuando hay un saqueador a menos de 32 bloques, la campana resuena un cuarto de segundo después del toque, y dos segundos más tarde todos los saqueadores a menos de 48 bloques brillan durante tres segundos, con partículas de colores junto a la campana en el lado donde se encuentra cada uno. Es saqueador todo lo que envía un [asalto](08-game-modes.md#asaltos), y los illagers y brujas del propio juego. Una campana de este tipo es una campana de aldea para todos los asaltos: suena al llegar cada oleada sin que se nombre en el `bell` del asalto.

**Los modelos.** Una campana se identifica por `attachment` y `facing`, dieciséis estados en total, y `powered` se deja fuera de las claves. Con `swing` en `true`, esos modelos dibujan solo el marco, y la parte oscilante es un archivo de modelo propio, `<namespace>:block/<name>_body`: el mod lo carga por esa ruta y el renderizador lo dibuja, así que el nombre no lo eliges tú y nunca aparece en el blockstate. Se modela en el espacio del bloque donde reposa el cuerpo, y se inclina alrededor del punto situado medio bloque hacia dentro y tres cuartos de bloque hacia arriba, como en vanilla. Con `swing` en `false` no hay modelo de cuerpo, y los dieciséis modelos de marco dibujan la campana entera. El modelo de ítem escrito para la mano dibuja el marco y el cuerpo juntos, así que la campana se ve entera en la mano; distribuye `models/item/<name>.json` para dibujarla de cualquier otra forma.

**El cliente dibuja la oscilación.** Un toque llega a los jugadores como un evento de bloque, de modo que un servidor dedicado hace oscilar la campana para todos los que tengan este mod, y un jugador sin él solo oye la campana. Los sonidos, la resonancia y el brillo ocurren todos en el servidor.

## Pasajes

*bloques*

`<namespace>/blocks/*.json`

```json
{
  "type": "portway",
  "material": "rock",
  "soundType": "stone",
  "creativeTab": "decorations",
  "portway": {
    "activateSound": "minecraft:block.beacon.activate",
    "travelSound": "minecraft:block.portal.travel",
    "names": ["Puerta Norte", "Molino Viejo", "Valle del Helecho"],
    "allow": [],
    "deny": ["minecraft:the_nether"],
    "crossDimension": true,
    "gate": "",
    "network": "",
    "global": false,
    "tall": false,
    "facing": false,
    "activateParticle": "minecraft:portal",
    "travelParticle": "minecraft:portal",
    "carry": { "mount": false, "leashed": false, "pets": false, "crossDimension": true },
    "cost": {
      "xp": { "amount": 0, "perBlocks": 500, "dimension": 3, "max": 3, "points": false },
      "item": { "id": "minecraft:emerald", "amount": 1, "perBlocks": 0, "dimension": 0, "max": 0 },
      "health": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "hunger": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "cooldown": 30
    },
    "menu": { "order": "nearest", "previous": "minecraft:arrow", "next": "minecraft:arrow", "page": "minecraft:paper", "sort": "minecraft:compass", "locked": "minecraft:barrier" }
  },
  "variants": { "portway": { "hardness": 5.0, "resistance": 30 } }
}
```

| Ajuste             | Tipo                      | Por defecto                       | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------------ | ------------------------- | --------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activateSound`    | nombre de sonido          | `minecraft:block.beacon.activate` | Suena junto al pasaje cuando un jugador lo añade a su lista. Vacío no reproduce nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `travelSound`      | nombre de sonido          | `minecraft:block.portal.travel`   | Suena en ambos extremos cuando un jugador viaja. Vacío no reproduce nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `names`            | lista de textos           | vacío                             | Nombres para los pasajes colocados. Cada uno toma un nombre de la lista según su posición, siempre el mismo, salvo que se le haya dado otro. Con una lista de uno, todos se llaman igual                                                                                                                                                                                                                                                                                                                                                                   |
| `allow`            | lista de ids de dimensión | vacío                             | Las únicas dimensiones donde este pasaje funciona y cuyos pasajes lista. Vacío permite todas las dimensiones                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `deny`             | lista de ids de dimensión | vacío                             | Dimensiones donde este pasaje no funciona y cuyos pasajes no lista. Prevalece sobre `allow`                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `crossDimension`   | verdadero o falso         | `true`                            | `true`: el menú lista pasajes de todas las dimensiones. `false`: el menú lista solo los pasajes de la misma dimensión                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `gate`             | nombre de puerta          | vacío                             | Una [puerta](06-the-world-1.md#puertas) que el jugador debe haber abierto para activar este pasaje, abrir su menú y viajar a él. Sin ella, la parada aparece bloqueada. Indica la misma puerta en todos los pasajes de una red para bloquear la red entera. Vacío no pide ninguna                                                                                                                                                                                                                                                                          |
| `network`          | texto                     | vacío                             | El grupo al que pertenece este pasaje. Un pasaje solo lista y viaja a pasajes de su propia red, y el menú omite el resto. Vacío es la red predeterminada compartida                                                                                                                                                                                                                                                                                                                                                                                        |
| `global`           | verdadero, falso o texto  | `false`                           | Con `true` todos los jugadores ven este pasaje en el menú sin activarlo. Con `"toggle"` conserva su propio `scope`, y quien lo colocó o un operador puede cambiarlo a global y de vuelta desde el menú; véase Cambiar el ámbito. Si no, cada jugador ve solo los que ha activado                                                                                                                                                                                                                                                                           |
| `scope`            | texto                     | `player`                          | Quién comparte los destinos: `player` guarda una lista por jugador, `team` comparte lo que active un miembro con todo el equipo (un equipo es un bando de la carpeta `<namespace>/teams` del paquete; los jugadores se unen si figuran en su `players`, con `/rdplserver team join <nombre>` salvo que el bando ponga `joinable` en false, con `/rdplserver team join` a secas al bando más pequeño con `balance`, o por el sorteo de `picks`, véase [Equipos](08-game-modes.md#quién-se-une)), `global` como arriba. Sin equipo se usa una lista personal |
| `tall`             | verdadero o falso         | `false`                           | `true`: dos bloques de alto, como una puerta. `false`: un bloque de alto. Consulta [Altura y orientación](#altura-y-orientación)                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `facing`           | verdadero o falso         | `false`                           | `true`: se orienta hacia el jugador que lo coloca, y los viajeros llegan por ese lado. `false`: no se gira hacia quien lo coloca, y los viajeros no llegan por el lado hacia el que mira. Consulta [Altura y orientación](#altura-y-orientación)                                                                                                                                                                                                                                                                                                           |
| `activateParticle` | nombre de partícula       | vacío                             | Partículas que aparecen en el pasaje cuando un jugador lo añade a su lista, como `minecraft:portal`. Vacío no muestra ninguna                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `travelParticle`   | nombre de partícula       | vacío                             | Partículas donde el jugador sale y donde llega. Vacío no muestra ninguna                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `carry`            | objeto                    | ninguno                           | Lo que acompaña al jugador. Consulta [Llevar consigo](#llevar-consigo)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `cost`             | objeto                    | gratis                            | Lo que cuesta un viaje, véanse las tablas siguientes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `menu`             | objeto                    | consulta [Menú](#menú)            | Orden inicial del menú de viaje y los iconos de sus botones, véase la tabla del menú más abajo                                                                                                                                                                                                                                                                                                                                                                                                                                                             |

### Costes

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
    "cooldown": 30
  }
}
```

El objeto `cost` tiene una entrada por cada tipo de precio, todas opcionales. Si faltan todas, el viaje es gratis.

| Parte      | Cobra                                                  | Si al jugador le falta                       |
| ---------- | ------------------------------------------------------ | -------------------------------------------- |
| `xp`       | Niveles de experiencia, o puntos con `points`          | Se rechaza el viaje                          |
| `item`     | Ítems indicados por `id`, del inventario principal     | Se rechaza el viaje                          |
| `health`   | Medios corazones, sin bajar nunca al jugador de uno    | Cobra lo que quede, nunca rechaza            |
| `hunger`   | Puntos de comida                                       | Cobra lo que quede, nunca rechaza            |
| `cooldown` | Un número simple de segundos entre viajes, por jugador | Se rechaza el viaje hasta que pase el tiempo |

| Clave       | Tipo              | Por defecto | Qué hace                                                                                                                                   |
| ----------- | ----------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| `amount`    | número entero     | `0`         | Precio fijo de cada viaje                                                                                                                  |
| `perBlocks` | número entero     | `0`         | Suma uno por cada `perBlocks` bloques de distancia empezados. `0` no suma nada. En un viaje entre dimensiones la distancia cuenta como `0` |
| `dimension` | número entero     | `0`         | Se suma cuando el viaje cruza dimensiones                                                                                                  |
| `max`       | número entero     | `0`         | Precio máximo de esta parte. `0` significa sin límite                                                                                      |
| `points`    | verdadero o falso | `false`     | Solo en `xp`. `true`: el precio se da en puntos de experiencia. `false`: el precio se da en niveles                                        |
| `id`        | nombre de ítem    | vacío       | Solo en `item`. Nombre de registro del ítem con el que se paga                                                                             |

**Espera.** La espera empieza cuando el jugador llega. Se guarda en el jugador como el momento de juego en que se permite el siguiente viaje, así que sobrevive a un reinicio, y la descripción emergente de cada parada muestra los segundos que faltan. `/rdplserver portway cooldown` la fija o la borra.

### Uso de un pasaje

**Cómo se usa.** Al hacer clic derecho en un pasaje, la parada (dimensión y posición) se añade a la lista propia de ese jugador, que se guarda en el jugador. Si la parada ya estaba en la lista, lo avisa. Después se abre el menú de viaje. Al jugador que no haya abierto la `gate` del pasaje, o que esté en una dimensión que el pasaje excluye, se le avisa y el menú no se abre.

**Cambiar el ámbito.** En un pasaje con `"global": "toggle"`, el botón de ámbito de la parte inferior del menú cambia ese pasaje entre su propio `scope` (`player` o `team`) y global. Solo ven el botón el jugador que colocó el pasaje y los operadores; un pasaje que no colocó ningún jugador, como uno de la generación del mundo, de una plantilla de estructura o de `/setblock`, depende solo de los operadores. El servidor comprueba cada clic. El cambio es gratis y no tiene tiempo de espera. Las listas conservan lo que han aprendido, no se copian ni se borran, y volver a cambiar quita el pasaje de la lista global. Los límites `allow`, `deny` y `crossDimension`, la `network`, la puerta y el coste se aplican a la parada como antes. La elección se guarda con la entidad de bloque del pasaje y no la lleva su objeto al soltarse. `"toggle"` se ignora con un aviso en un objeto de pasaje y en un pasaje cuyo `scope` ya es `global`.

### Nombres de las paradas

**Nombres.** Un pasaje muestra el primero de estos que tenga: un nombre propio, un nombre de `names` o su dimensión y posición. Tiene nombre propio cuando el ítem se renombró en un yunque antes de colocarlo, o cuando una plantilla de estructura o `/setblock` da a su entidad de bloque el texto `Name`. Un nombre tomado de `names` nunca se guarda, así que editar la lista renombra los pasajes ya colocados. No hay pantalla para renombrar.

**Marcadores y paradas gemelas.** Un nombre de `names` puede contener `{biome}`, que se convierte en el nombre del bioma donde está el pasaje, como `Dark Forest`. Cuando dos paradas del menú de un jugador comparten nombre, cada una muestra su posición detrás, como en `Puerta Norte (12, 64, -30)`, y también su dimensión si están en dimensiones distintas.

### Menú

**El menú.** Muestra las paradas del jugador: las propias, las globales y las de equipo como una sola lista, en el orden que el jugador eligió con el botón de orden: por cercanía (primero la dimensión actual, de la más cercana a la más lejana, y luego las demás dimensiones por ID), por nombre de la A a la Z (las paradas sin nombre al final, por posición) o por las encontradas más recientemente (las encontradas antes de esta versión, al final). Se omiten las paradas que excluyen `allow`, `deny` o `crossDimension`, y también las de otra `network`. Una parada cuya `gate`, o cuya dimensión, cierra una [puerta](06-the-world-1.md#puertas) que el jugador no ha abierto, aparece como una barrera marcada como bloqueada, y al elegirla se muestra la negativa. La descripción emergente de cada parada indica lo que costaría el viaje a ese jugador y los segundos de espera que faltan.

**Páginas y olvidar.** Cada página muestra 45 paradas. La fila inferior tiene la flecha de la página anterior, el botón de orden, el número de página, la flecha de la página siguiente y, en un pasaje con `"global": "toggle"`, el botón de ámbito, en las columnas que le da `slots`. Al hacer clic en el botón de orden se pasa al orden siguiente; su descripción emergente muestra el orden actual y el que elegiría un clic. La elección del jugador se guarda en el jugador y se mantiene al volver a entrar, al morir y al cambiar de dimensión; mientras no elija ninguno, decide el `order` del menú. Hacer clic con Mayús en una parada propia del jugador hace que la olvide. Las paradas globales y el pasaje donde está el jugador lo ignoran. No hay límite de paradas; el menú añade páginas según hagan falta.

**Búsqueda.** El cuadro de arriba a la derecha del menú filtra la lista mientras el jugador escribe, por el nombre de la parada o, en una parada sin nombre, por su dimensión y posición, sin distinguir mayúsculas. Un cuadro vacío muestra todas las paradas. Una búsqueda nueva vuelve a la primera página y conserva el orden elegido. Un clic derecho en el cuadro lo borra. La búsqueda no se guarda.

```json
{ "menu": { "order": "name", "previous": "minecraft:spectral_arrow", "next": "minecraft:spectral_arrow", "page": "minecraft:book", "sort": "minecraft:clock", "locked": "mypack:sealed_rune", "scope": "minecraft:ender_pearl", "slots": { "previous": 1, "sort": 3, "page": 4, "next": 7, "scope": 5 } } }
```

| Clave    | Tipo           | Predeterminado        | Qué hace                                                                                                                                                            |
| -------- | -------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| order    | texto          | `nearest`             | Orden que ve el jugador hasta que elige uno: `nearest`, `name` o `newest`                                                                                           |
| previous | nombre de ítem | `minecraft:arrow`     | Icono del botón de página anterior                                                                                                                                  |
| next     | nombre de ítem | `minecraft:arrow`     | Icono del botón de página siguiente                                                                                                                                 |
| page     | nombre de ítem | `minecraft:paper`     | Icono del número de página                                                                                                                                          |
| sort     | nombre de ítem | `minecraft:compass`   | Icono del botón de orden                                                                                                                                            |
| locked   | nombre de ítem | `minecraft:barrier`   | Icono de una parada que el jugador no ha desbloqueado                                                                                                               |
| scope    | nombre de ítem | `minecraft:ender_eye` | Icono del botón de ámbito, solo visible en un pasaje con `"global": "toggle"`                                                                                       |
| slots    | objeto         | véase abajo           | Columna de la fila inferior, de 0 a 8, de cada botón, según las claves `previous`, `sort`, `page`, `next` y `scope`. Los valores predeterminados son 0, 2, 4, 8 y 6 |

Vale cualquier ítem, incluidos los del propio paquete. Un ID que no es un ítem se registra una vez y se muestra el valor predeterminado. El menú los toma del pasaje o del ítem de viaje que lo abrió.

**Ranuras.** Cada botón conserva su columna en todas las páginas, y el que no se puede usar en ese momento, como la flecha de página anterior en la primera página, deja su columna vacía. Una columna que no sea un número entero de 0 a 8 se anota en el registro y se usa el valor predeterminado del botón. Los botones ocupan columnas en el orden previous, sort, page, next, scope. Si la columna de un botón ya está ocupada, pasa a su propia columna predeterminada si está libre; si no, a la primera columna libre desde la izquierda, y el cambio se anota en el registro. El botón de ámbito solo cuenta en un pasaje con `"global": "toggle"`.

**El viaje.** Al elegir una parada, el jugador se teletransporta a un hueco libre de dos bloques de alto junto al pasaje de destino: primero por el lado al que mira, si tiene `facing`, luego por los otros lados, luego encima (dos bloques más arriba si es `tall`) y, si no, en el sitio libre más cercano. Si el jugador iba montado, se apea, y llega sin distancia de caída ni impulso. El sonido de viaje y `travelParticle` suenan y se ven en ambos extremos. El precio se comprueba antes del viaje y solo se cobra cuando el jugador ha llegado. Los jugadores en modo creativo o espectador no pagan nada ni esperan nada. Si el bloque de destino ya no existe, ya no es un pasaje o su dimensión tampoco existe, la parada se quita de la lista y se avisa al jugador.

**En estructuras.** Un pasaje tiene una entidad de bloque que guarda su nombre y, en un pasaje `"toggle"`, su ámbito cambiado (`Global`) y quien lo colocó (`Placer`), así que uno guardado en una plantilla de estructura `.nbt` (mapas de estructuras, piezas de aldea, estructuras colocadas) funciona igual que uno que coloca un jugador. Un pasaje colocado desde una plantilla conserva su ámbito guardado, pero no a quien lo colocó, así que solo los operadores pueden cambiarlo. Un pasaje global se une a la lista compartida cuando se carga o se activa, y la deja cuando se rompe.

### Llevar consigo

```json
{ "carry": { "mount": true, "leashed": true, "pets": true, "crossDimension": false } }
```

| Clave            | Tipo              | Predeterminado | Qué hace                                                                                                                             |
| ---------------- | ----------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| `mount`          | verdadero o falso | `false`        | `true`: la montura que controla el jugador viaja con él, y el jugador vuelve a subirse a ella. `false`: la montura se queda atrás    |
| `leashed`        | verdadero o falso | `false`        | `true`: los mobs a menos de 10 bloques atados al jugador viajan con él y se vuelven a atar. `false`: los mobs atados se quedan atrás |
| `pets`           | verdadero o falso | `false`        | `true`: las mascotas domadas del jugador que no están sentadas ni atadas viajan con él. `false`: las mascotas se quedan atrás        |
| `crossDimension` | verdadero o falso | `true`         | `true`: lo que se lleva sigue al jugador a otra dimensión. `false`: no se lleva nada entre dimensiones                               |

Todo viaje hace que el jugador se apee, y cualquier otra cosa que lo monte se queda atrás.

### Altura y orientación

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "hardness": 5.0 } }
}
```

`tall` hace que el pasaje tenga dos bloques de alto, como una puerta. Para colocarlo hace falta espacio encima, se colocan las dos mitades, y romper cualquiera de ellas quita ambas y suelta un solo pasaje. La parada es la mitad inferior, y usar la superior equivale a usar la inferior. `facing` lo orienta hacia el jugador que lo coloca, lo gira y lo refleja con una plantilla de estructura, y hace que los viajeros lleguen por el lado al que mira, mirando en esa dirección.

El blockstate se indexa por `facing` (`north`, `east`, `south`, `west`) donde se orienta y `half` (`lower`, `upper`) donde es alto, unidos en ese orden, como en `facing=north,half=lower`. RDPL escribe ese blockstate por ti cuando el pack no lo trae. Una plantilla de estructura contiene las dos mitades de un pasaje alto, igual que con una puerta. Un pack que trae su propio blockstate para un pasaje alto también debe traer `models/item/<name>.json` para el objeto, ya que RDPL no deriva ningún modelo de objeto del blockstate de un pack.

### Ítems de viaje

*items*

`<namespace>/items/*.json`

```json
{
  "type": "portway",
  "creativeTab": "tools",
  "portway": {
    "network": "",
    "allow": [],
    "deny": [],
    "crossDimension": true,
    "cost": { "cooldown": 60 },
    "carry": { "pets": true },
    "travelSound": "minecraft:block.portal.travel",
    "travelParticle": "minecraft:portal",
    "consume": true,
    "bind": true
  }
}
```

| Clave     | Tipo              | Predeterminado | Qué hace                                                                                                          |
| --------- | ----------------- | -------------- | ----------------------------------------------------------------------------------------------------------------- |
| `consume` | verdadero o falso | `false`        | `true`: se gasta un ítem cuando el jugador ha llegado. El modo creativo lo conserva. `false`: el ítem se conserva |
| `bind`    | verdadero o falso | `false`        | `true`: el ítem queda vinculado a un pasaje en lugar de abrir el menú. `false`: el ítem abre el menú              |

El objeto `portway` también admite las claves de un bloque de pasaje que valen para un viaje: `network`, `crossDimension`, `allow`, `deny`, `gate`, `cost`, `menu`, `carry`, `travelSound` y `travelParticle`. Sin `bind`, usar el ítem abre el menú con todas las paradas de su red. No hay ningún pasaje donde estar, así que nada aparece como aquí, y las distancias se cuentan desde el jugador. El menú se cierra si el ítem sale de esa mano. Con `bind`, usar el ítem agachado sobre un pasaje de su red que el jugador conozca, o uno global, y cuya `gate` haya abierto, lo vincula, y la descripción emergente muestra su nombre. Usarlo en el aire viaja entonces al pasaje vinculado con todas las comprobaciones del menú. Un ítem sin vincular lo dice. Si el pasaje vinculado ya no existe, se borra el vínculo y se olvida la parada.

## Modelos, blockstates y texturas

*bloques e ítems*

Definir un bloque o un ítem lo registra. Su *aspecto* es un conjunto de archivos de recursos en las mismas carpetas y el mismo formato que usa el juego, bajo tu propio espacio de nombres, y en esta versión el mod escribe la mayoría por ti.

```
assets/mypack/textures/block/ruby_ore.png
assets/mypack/textures/item/ruby.png
assets/mypack/lang/en_us.json
```

**Distribuye una textura y el resto se genera.** Para cada bloque cuyo blockstate no distribuye el pack, el mod escribe el blockstate y los modelos que el tipo necesita, apuntando a `textures/block/<name>.png`, donde `<name>` es la clave de la variante, y para cada ítem que no tiene `models/item/<name>.json`, un modelo de ítem que apunta a `textures/item/<name>.png`. Un bloque sin textura ni modelo propio toma prestado el aspecto de `modelBlock`, piedra por defecto, de modo que nada se muestra nunca como el cuadrado morado y negro. Distribuye un `blockstates/<name>.json` propio y el mod no genera nada para ese bloque y usa el tuyo; lo mismo con `models/item/<name>.json`.

| Tipo                                                         | Archivos de textura que busca                                                                                 | Se genera a partir de                                                                                                                                                                                                                             |
| ------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`, `ore`, `falling`, `portway`                         | `<name>`, con `<name>_top` y `<name>_bottom` para las caras superior e inferior cuando el pack las distribuye | `cube_all`, o `cube_bottom_top` cuando hay una textura superior o inferior                                                                                                                                                                        |
| `flower`, `sapling`, `cane`, `leaves`, `container` sin cofre | `<name>`                                                                                                      | `cube_all`, `cross` o `leaves`                                                                                                                                                                                                                    |
| `log`, `pillar`                                              | `<name>` para el lateral, `<name>_top` para los extremos                                                      | `cube_column`                                                                                                                                                                                                                                     |
| `carpet`                                                     | `<name>`                                                                                                      | el `carpet` del juego, con la textura como `wool`, nunca un cubo completo                                                                                                                                                                         |
| `slab`                                                       | `<name>`                                                                                                      | `slab`, `slab_top` y un doble `cube_all`                                                                                                                                                                                                          |
| `stairs`                                                     | `<name>`                                                                                                      | `stairs`, `inner_stairs`, `outer_stairs`, con los cuarenta estados escritos                                                                                                                                                                       |
| `fence`                                                      | `<name>`                                                                                                      | `fence_post` y `fence_side` como multipart, y `fence_inventory` para la mano                                                                                                                                                                      |
| `wall`                                                       | `<name>`                                                                                                      | las plantillas de poste y lateral de muro como multipart, y `wall_inventory` para la mano                                                                                                                                                         |
| `pane`                                                       | `<name>` para el panel, `<name>_top` para el borde                                                            | las cinco plantillas de panel de vidrio como multipart                                                                                                                                                                                            |
| `door`                                                       | `<name>_top` y `<name>_bottom`, o `<name>` para ambas                                                         | los ocho modelos de puerta y sus treinta y dos estados                                                                                                                                                                                            |
| `trapdoor`                                                   | `<name>`                                                                                                      | los tres modelos orientables de trampilla                                                                                                                                                                                                         |
| `fence_gate`                                                 | `<name>`                                                                                                      | los cuatro modelos de puerta de valla, cerrada y abierta, en un muro y fuera de él                                                                                                                                                                |
| `ladder`, `vine`, `torch`                                    | `<name>`                                                                                                      | la plantilla del propio juego para cada uno                                                                                                                                                                                                       |
| `bell`                                                       | `<name>`                                                                                                      | los marcos de campana del propio juego como `<name>_floor`, `<name>_ceiling`, `<name>_wall` y `<name>_between_walls`, el `pack_bell_body` del mod como `<name>_body`, y un blockstate de dieciséis estados de `attachment` y `facing` sobre ellos |
| `crop`                                                       | `<name>_stage0` hasta `<name>_stage<maxAge>`, o `<name>` para todas                                           | un modelo `crop` por etapa, con `age=0` a `7` asignados a ellos                                                                                                                                                                                   |
| `crop` con `tall`                                            | por cada parte `<name>_part<n>_stage0` hasta `<name>_part<n>_stage7`, o las texturas de la base               | un modelo `crop` por edad en cada bloque de parte, con `age=0` a `7` asignados a ellos                                                                                                                                                            |
| `flower` con `tall`                                          | `<name>_part<n>`, o la textura de la base                                                                     | un modelo `cross` en cada bloque de parte                                                                                                                                                                                                         |
| `portal`                                                     | `<name>`, o la del portal del Nether                                                                          | `cube_all` para un bloque `fullCube`, como es un bloque de portal en 1.12.2; tres losas de portal, una por eje, para uno que no lo es, como el portal de marco de una dimensión                                                                   |
| `banner`                                                     | su propia hoja, véase [Estandartes](#estandartes)                                                             | el modelo de estandarte del juego                                                                                                                                                                                                                 |
| `container` con `chestModel`                                 | la hoja de cofre nombrada en `chestModel`                                                                     | el modelo `pack_chest` del mod                                                                                                                                                                                                                    |

Cada textura se busca en `textures/block/`, y el nombre es la clave de la variante, de modo que un bloque registrado como `ruby_ore` quiere `textures/block/ruby_ore.png` y no hace falta escribir nada más. Un bloque cuyo ítem se dibuja plano, una puerta, una escalera de mano, una antorcha, un brote, una flor, una caña, una enredadera o un panel, toma `textures/item/<name>.png` para la mano cuando existe y la textura de su bloque cuando no.

**Los ítems** toman `textures/item/<name>.png` y un modelo `item/generated` generado, o `item/handheld` para una herramienta. Distribuye `models/item/<name>.json` para dibujarlo de cualquier otra forma.

**Los fluidos** no necesitan ningún modelo; se genera uno a partir de las texturas `still` y `flow`.

**Un bloque con varias variantes son varios bloques.** Cada clave bajo `variants` se registra por separado, de modo que cada una tiene su propio blockstate, sus propios modelos y sus propias texturas, con el nombre de la clave. No hay un blockstate compartido con una propiedad `blocks`, y nada en un blockstate necesita indicar de qué variante se trata: `blockstates/ruby_ore.json` es el del mineral de rubí, y `blockstates/deep_ruby_ore.json` es el del profundo.

### Escribir los tuyos

*modelos, blockstates y texturas*

Todo lo generado se puede sustituir. Un blockstate que distribuye el pack se usa tal cual, en el formato del propio juego: los `variants` de vanilla con las propiedades del bloque como claves, o `multipart`. Las propiedades son las del propio juego para cada tipo: `axis` en un tronco, `type` en una losa, `facing`, `half` y `shape` en unas escaleras, `facing`, `half`, `hinge` y `open` en una puerta, `facing`, `half` y `open` en una trampilla, `facing`, `in_wall` y `open` en una puerta de valla, `age` en un cultivo y una caña, `stage` en un brote, `north`, `east`, `south`, `west` en una valla o un panel, con `up` añadido en un muro y una enredadera, `rotation` en un estandarte de pie y `facing` en uno de pared, `axis` en un portal, `facing` en un portway que define `facing`, y `half` en uno que define `tall`, `attachment` y `facing` en una campana con su `powered` fuera de las claves. Un bloque `basic`, `ore`, `falling`, `leaves`, `flower` o `container`, o un portway que no define ninguna de las dos, tiene un solo estado, con la clave `""`.

Apunta los modelos a los padres que aceptan texturas, no a los de vanilla ya terminados: `cube_all` toma un `all`; `cube_column` un `end` y un `side`; `cross` un `cross`; los padres de escaleras `bottom`, `top` y `side`; `fence_post` y `fence_side` una `texture`; `template_wall_post` y `template_wall_side` un `wall`; las plantillas de panel de vidrio un `pane` y un `edge`; los padres de puerta un `top` y un `bottom`; `template_orientable_trapdoor_*` y `template_fence_gate*` una `texture`; `template_torch` un `torch`; `crop` un `crop`; `vine` y `ladder` su propio nombre. Un modelo que nombra un modelo de vanilla ya terminado, como `oak_door_bottom_left`, hereda con él las texturas de vanilla, diga lo que diga el blockstate.

### Estandartes

*modelos, blockstates y texturas*

Un estandarte es el único tipo en el que la forma del bloque y la forma del modelo van por caminos distintos, así que merece explicarse por completo.

**Registra dos bloques.** Una definición te da el estandarte de pie con tu propio nombre y un segundo bloque llamado `<name>_wall` para el colgado. Ambos necesitan un blockstate; solo el de pie recibe un ítem, y ese ítem decide cuál de los dos coloca: de pie cuando haces clic en la parte superior de un bloque y de pared cuando lo haces en un lateral. Nunca colocas directamente el bloque de pared y no necesita ítem propio.

**El de pie gira en dieciseisavos.** Su propiedad es `rotation`, de `0` a `15`, porque un estandarte gira en dieciseisavos y no en cuartos. La `y` de un blockstate solo acepta 0, 90, 180 y 270, de modo que cada rotación apunta a un pequeño modelo propio que toma tu modelo de estandarte como padre y lo gira con un `transform`:

```json
{
  "variants": {
    "rotation=0": { "model": "mypack:block/my_banner_rotation_0" },
    "rotation=1": { "model": "mypack:block/my_banner_rotation_1" }
  }
}
```

```json
{
  "parent": "mypack:block/my_banner",
  "transform": { "rotation": { "y": -22.5 }, "origin": "center" }
}
```

…y así hasta `15`, cada uno `-22.5` grados más allá. El signo coincide con los estandartes del propio juego, que giran en menos la rotación. Construye el modelo mirando al sur, ya que ahí acaba apuntando un estandarte colocado por un jugador que mira al sur. El bloque de pared es un blockstate normal con las cuatro entradas habituales de `facing` a 0, 90, 180 y 270, ya que no tiene nada de fraccionario. El blockstate de Forge de un pack de 1.12.2 se convierte exactamente en esto al convertir el pack.

**El modelo mide casi dos bloques de alto.** Un estandarte ocupa un bloque para la colocación y la colisión, pero se dibuja muy por fuera de él, y un modelo que se detiene en la parte superior de su propio bloque parece raquítico. Conviene copiar exactamente las proporciones de vanilla, en dieciseisavos de bloque:

| Parte            | Desde  | Hasta   |
| ---------------- | ------ | ------- |
| Poste            | `0`    | `28`    |
| Travesaño        | `28`   | `29.33` |
| Tela             | `2.67` | `29.33` |
| Ancho de la tela | `1.33` | `14.67` |
| Tela de pared    | `-13`  | `13.67` |

Así que un estandarte de pie llega hasta `29.33`, casi dos bloques, y un estandarte de pared cuelga trece dieciseisavos *por debajo* del bloque que lo sostiene. Los elementos del modelo pueden ir de `-16` a `32`, de modo que ambos caben. La forma de pared no tiene poste ni travesaño, solo tela.

**La tela es el doble de alta que de ancha, y tu textura también tiene que serlo.** Esa cara mide `13.33` por `26.67`. Si asignas una textura cuadrada, el diseño se comprime a la mitad de su altura. Las texturas de bloque no pueden ser el doble de altas que de anchas, ya que todo lo que no es cuadrado se lee como una animación, así que el modo de evitarlo es una hoja cuadrada más grande con la tela en una parte: un archivo de 32×32 que contiene la tela como una región de 16×32, direccionada como `"uv": [0, 0, 8, 16]`, con las tiras del poste y el travesaño en el espacio contiguo. Las coordenadas UV siempre van de 0 a 16 sea cual sea la resolución del archivo, así que los mismos números sirven con cualquier tamaño.

**Su ítem quiere un modelo propio.** Un ítem que hereda un modelo tan alto se saldrá de su ranura a la escala de bloque habitual, así que da a `models/item/<name>.json` un bloque `display` propio con la escala reducida y todo el conjunto desplazado de vuelta al encuadre.

**Sin blockstate se dibuja a partir de una hoja.** Un estandarte cuyo pack no distribuye blockstate recibe uno generado, y el renderizador de estandartes del juego lo dibuja con la forma del estandarte de vanilla a partir de la hoja en `textures/entity/banner/<name>.png`, dispuesta como la del estandarte de vanilla. Esto es una incorporación de esta versión; los bloques de pie y de pared lo deciden cada uno por su propio blockstate.

**No tiene colores ni patrones.** Un estandarte de pack no lleva una lista de capas como los estandartes de vanilla. El diseño es la textura, igual que el aspecto de una puerta es su textura, y una definición es un estandarte. Teñirlo y apilarle patrones no es algo a lo que un pack pueda llegar.

**Toma el `material` que le des.** Un estandarte de piedra se pica con un pico como la piedra que dice ser.

### Texturas escritas como mapas de píxeles

*modelos, blockstates y texturas*

Una textura puede ser un archivo JSON en lugar de un PNG. Ponla donde habría ido el PNG con `.json` al final del nombre completo, de modo que `textures/block/panel.png.json` responde a todas las peticiones de `textures/block/panel.png`. Nada más cambia: los modelos apuntan a `mypack:block/panel` como siempre, y el atlas, los mipmaps y un `.mcmeta` de animación funcionan, porque lo que recibe el juego sigue siendo un PNG. El pack de ejemplo no distribuye ni un solo PNG; todas sus texturas son mapas. Las capas comprimidas son mapas de píxeles que RDPL genera en memoria a partir de la textura base, y un PNG del paquete en la ruta de textura de la capa sustituye al generado.

```json
{
  "extends": "mypack:textures/block/panel_template",
  "size": "16x16",
  "palette": { "s": "#EDE9E2", "d": "#C6C1B5", "e": "#9E988C", "p": "#F6F4EF" },
  "tint": { "from": "#626669", "to": "#DBDFE2" },
  "notes": {
    "s": "the flat surface",
    "d": "shadow inside the border",
    "e": "the outer edge",
    "p": "the raised panel"
  },
  "rows": [
    "eeeeeeeeeeeeeeee",
    "edddddddddddddde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edddddddddddddde",
    "eeeeeeeeeeeeeeee"
  ]
}
```

| Clave     | Obligatorio    | Valor                    | Por defecto | Qué hace                                                                      |
| --------- | -------------- | ------------------------ | ----------- | ----------------------------------------------------------------------------- |
| `size`    | sí, o heredada | `anchoxalto`             |             | Cuántos píxeles de ancho y de alto                                            |
| `rows`    | sí, o heredada | lista de texto           |             | Una cadena por fila de píxeles, un carácter por píxel, de arriba abajo        |
| `palette` | sí, o heredada | objeto                   |             | Un carácter para cada color, `#RRGGBB` o `#AARRGGBB`                          |
| `extends` | no             | otro mapa de píxeles     |             | El mapa del que parte este                                                    |
| `tint`    | no             | objeto con `from` y `to` |             | Recolorea todo lo heredado a lo largo de una rampa entre dos colores          |
| `notes`   | no             | objeto                   |             | Un carácter para una línea que dice para qué sirve, heredada y nunca dibujada |

**No hay ningún nombre que declarar.** La ruta del propio archivo es su nombre, exactamente como la de un PNG, de modo que un mapa en `assets/mypack/textures/block/panel.png.json` es `mypack:block/panel` en un modelo y un mapa en `assets/mypack/textures/item/gem.png.json` es `mypack:item/gem` en un modelo de ítem. Nada apunta a un mapa de píxeles de forma especial; un bloque o un ítem nombra su textura como siempre y nunca llega a saber cuál de los dos recibió. Eso significa también que las carpetas de bloques e ítems siguen separadas, como con los PNG: `textures/block/gem.png.json` y `textures/item/gem.png.json` son dos texturas distintas y se guardan en caché como dos archivos distintos.

**Del tamaño que quieras**, hasta 4096 por lado, y los dos lados no tienen por qué coincidir. `16x16` es una cara de bloque normal, `16x32` es el tipo de tira alta que quiere la mitad de una puerta o una animación. El tamaño se comprueba en lugar de adivinarse: da una fila por cada línea de píxeles y un carácter por cada píxel de ancho, o el mapa se rechaza y el registro indica la fila y lo que encontró. Un carácter sin color en la paleta se deja transparente, así que `.` o un espacio es un hueco.

**Las plantillas son la clave de todo.** `extends` nombra otro mapa de píxeles, como `namespace:path` o una ruta sin más dentro del mismo pack, y el archivo que lo extiende hereda su `size`, sus `rows` y su `palette`. Lo que nombre por sí mismo prevalece, y no necesita nombrarlo todo, de modo que una variante entera puede ser un puñado de colores:

```json
{
  "extends": "mypack:textures/block/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

Eso es una segunda textura completa: la misma forma en purpur, y si algún día se redibuja la forma en la plantilla, todas las variantes la siguen. Una variante puede en cambio dar sus propias `rows` y conservar la paleta de la plantilla, que es lo inverso: los mismos colores en un patrón distinto. La herencia llega hasta ocho niveles, un bucle se detecta y se notifica, y un mapa que nombra una plantilla que nada proporciona se notifica en lugar de dibujarse en blanco.

**Cuál de dos texturas es la plantilla** se decide por cuál contiene más distinciones, no por cuál se dibujó primero. Una variante da un color a cada carácter, de modo que todos los píxeles que la plantilla llama con el mismo carácter salen del mismo color en la variante. Por eso un mineral dibujado sobre piedra no puede heredar las `rows` de la piedra: la piedra llama piedra normal a las posiciones de las motas, y nada que pueda escribir una variante separa un carácter en dos. Dale la vuelta y funciona. Haz que el mineral sea la plantilla, de modo que los tonos de la piedra y los del mineral tengan cada uno sus propios caracteres, y un segundo mineral son cuatro colores:

```json
{
  "extends": "mypack:textures/block/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

Una variante que de verdad quiere un patrón distinto da sus propias `rows`, como antes, y entonces hereda solo la paleta. Merece la pena cuando los colores son lo importante y la forma es secundaria; cuando lo importante es la forma, pon la forma en la plantilla y deja que las variantes nombren colores.

**Una plantilla no tiene por qué ser una textura.** Un mapa solo se sirve al juego cuando su ruta termina en `.png`, de modo que una plantilla en `textures/block/ore_template.json` es invisible para el juego y existe únicamente para ser extendida, mientras que una en `textures/block/ore_template.png.json` también respondería a peticiones de `ore_template.png`. Nombra una forma compartida sin el `.png` y nada podrá pedirla por accidente.

**Una plantilla puede ser una imagen real en lugar de un mapa.** Apunta `extends` a un PNG que proporcione cualquier pack o el propio juego y la paleta cambia de significado: las claves pasan a ser los colores que ya hay en esa imagen, y los valores, los colores que se ponen en su lugar. No se traza nada y no se escriben `rows`, de modo que un pack puede recolorear una textura de vanilla o de un mod donde está:

```json
{
  "extends": "minecraft:textures/block/coal_ore.png",
  "palette": {
    "#3F3F3F": "#C4353F",
    "#343434": "#8E2029",
    "#373737": "#A32A33",
    "#454545": "#DE5F68"
  }
}
```

Eso es un mineral de rubí en la piedra propia de vanilla: se cambian los cuatro tonos de las motas y todos los demás píxeles se dejan como estaban. Un color que la imagen no contiene simplemente nunca coincide, y el tamaño sale de la imagen a menos que nombres uno, que entonces debe coincidir.

`extends` da preferencia a un mapa de píxeles: busca primero el mapa en esa ruta y solo recurre a la imagen cuando ningún pack proporciona uno. Un nombre que no es ninguna de las dos cosas se notifica en lugar de dibujarse en blanco. Construir sobre una imagen es trabajo del lado del cliente, ya que se leen los recursos del propio juego, así que un servidor dedicado nunca lo hace.

**Una plantilla se puede teñir en lugar de repintar.** `tint` nombra dos colores y recolorea todo lo que el mapa hereda a lo largo de la rampa entre ellos. El brillo de cada color heredado es su posición en esa rampa, de modo que el negro cae en `from`, el blanco cae en `to` y cada tono intermedio se mezcla en proporción. La transparencia no se toca. Así, una plantilla en escala de grises más dos colores es una variante completa:

```json
{
  "extends": "mypack:textures/item/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` puede omitirse, en cuyo caso es negro y el tinte se convierte en una multiplicación normal, con la misma forma que un `tintindex` en tiempo de renderizado. La diferencia es que este se dibuja una vez en el PNG y se guarda en caché, de modo que no cuesta nada por fotograma y llega a una textura que nada tiñe, pero tampoco puede seguir a un bioma como lo hacen `grass` o `foliage`.

La plantilla sigue siendo un mapa normal: ábrelo, míralo y se dibuja con el gris que es. Ambos colores aceptan `#RRGGBB`, `#AARRGGBB` o un `0x` inicial, y un valor que no sea ninguno de ellos deja el mapa sin dibujar en lugar de dibujarlo con el color equivocado. Un tinte se hereda como todo lo demás y gana el primero de la cadena, de modo que el tinte propio de una variante prevalece sobre el del mapa que extiende. También funciona con una plantilla de imagen, donde se aplica después de los cambios de color de la paleta.

**Un tinte es una rampa entre dos colores**, así que solo sirve para una textura cuyos tonos estén en una. Una forma con dos regiones sin relación, la piedra de un mineral frente a sus motas, no es el caso, y requiere que se escriba su paleta completa.

**Saber qué significan los caracteres de una plantilla** es la parte incómoda de extender una, y para eso está el bloque `notes` de arriba: un carácter para una línea breve, heredada igual que la paleta y nunca dibujada. Etiqueta los caracteres de una plantilla y quien la extienda sabrá cuáles sobrescribir.

`/rdpl pixelmap <namespace:path>` informa entonces de en qué ha resultado realmente un mapa, que es la forma fiable de escribir una variante sin abrir todos los archivos de la cadena:

```
oretest:textures/block/ruby_ore.png is 16x16
  built from oretest:textures/block/ruby_ore.png.json
  built from oretest:textures/block/gem_ore.png.json
  rows come from oretest:textures/block/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  ore body, most of every lump
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  ore shadow, the darkest tone
  a  #747474  86 pixel(s)  set by gem_ore.png.json   stone, the commonest tone
```

Cada carácter aparece con su color, cuántos píxeles cubre, qué archivo de la cadena lo definió y para qué dice ese archivo que sirve. La ruta puede darse abreviada, `mypack:block/panel`, o completa. Un carácter con 0 píxeles es uno que la paleta nombra y las filas nunca usan, lo que suele ser una errata en una fila.

**Las imágenes dibujadas se guardan en disco** en `rdploader/pixelmap-cache`, en una carpeta por espacio de nombres y con el nombre de la textura seguido de un hash de su origen. El hash abarca toda la cadena, el propio mapa y cada plantilla por encima de él, de modo que editar una plantilla cambia la marca de todas las variantes que heredan de ella y todas se redibujan. Cuando se redibuja un mapa, sus archivos anteriores se eliminan.

La carpeta también se revisa cada vez que se escanean los packs, y cualquier imagen cuyo mapa ya no proporcione ningún pack se elimina, junto con cualquier carpeta que quede vacía. Renombra una textura, quita un pack, borra un mapa, y su imagen en caché se va con él en lugar de quedarse ahí para siempre. Borrar la carpeta entera no cuesta más que el tiempo de volver a dibujarlas, y se omite cuando se escanean los packs, de modo que nunca se confunde con un pack.

Un PNG siempre gana. Si existen tanto `panel.png` como `panel.png.json`, se sirve el PNG y el mapa nunca se dibuja, de modo que una textura generada puede sustituirse más adelante por una pintada sin cambiar nada de lo que apunta a ella.

**Nadie tiene que escribir estos archivos a mano.** El repositorio incluye scripts para todo el recorrido de ida y vuelta en `pixelmap/`: `png_to_pixelmap.py` convierte un PNG en un mapa, `convert_pack.py` lo hace con todas las texturas que contiene un pack, y `verify_pack.py` dibuja los mapas de un pack convertido y los compara con los PNG de los que salieron, de modo que se pueda confiar en una conversión antes de apartar los originales.

### Trampas que conviene conocer

*modelos, blockstates y texturas*

**Un modelo que nombra un modelo de vanilla ya terminado hereda también las texturas de vanilla.** `torch`, `ladder`, `oak_door_bottom_left` y `wheat_stage0` llevan todos sus propias texturas, de modo que un modelo que apunta a uno de ellos obtiene el aspecto de vanilla pongas lo que pongas a su lado. Los modelos padre como `cube_all`, `cross` y `crop` toman sus texturas del modelo que los nombra y se comportan bien, y lo mismo ocurre con las plantillas de puerta, trampilla y puerta de valla.

**Los nombres salen del archivo de idioma.** Un bloque o un ítem muestra una clave en bruto hasta que `lang/en_us.json` le da un nombre, y las claves son las del propio juego: `block.mypack.ruby_ore` para un bloque y el ítem que lo coloca, `item.mypack.ruby` para un ítem, `itemGroup.mypack.tab` para una pestaña creativa, `fluid_type.mypack.molten_ruby` y `fluid.mypack.molten_ruby` para un fluido, `effect.mypack.ruby_sight` para un efecto de poción, `entity.mypack.angry_cow` para una variante de entidad, `biome.mypack.ruby_forest` para un bioma. Un nombre para cada uno; nada en esta versión quiere una clave escrita dos veces.

## Hacer que vanilla trate bien tu bloque

*bloques e ítems*

Vanilla comprueba por identidad cuáles son sus propios bloques en una docena de sitios, así que un bloque de un pack que obviamente debería funcionar a menudo no lo hace. Dos claves lo resuelven.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "hardness": 0.6 } }
}
```

**`plantTypes`** enumera los tipos de planta que admite tu bloque, de modo que se puedan plantar en él brotes, cultivos y flores: `plains`, `desert`, `beach`, `cave`, `water`, `nether` y `crop`. **1.21.1** no tiene tipos de planta en absoluto; allí `bush` en `behavesAs` hace lo que hacía `plains`, la lista de suelos de la propia planta decide el resto, y la clave se lee y se ignora.

**`behavesAs`** hace que vanilla trate tu bloque como uno de los suyos:

| Valor     | Qué hace                                                                                                                      |
| --------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `till`    | Una azada lo convierte en tierra de cultivo, o en lo que nombre `hoeTillsInto` en la configuración                            |
| `path`    | Una pala lo convierte en un camino de tierra, o en lo que nombre `shovelPathBecomes`                                          |
| `bush`    | Se pueden plantar en él flores, hierba y brotes, y se mantienen en él, como en la tierra. Equivale a `plains` en `plantTypes` |
| `animals` | Los animales aparecen en él con luz, como lo hacen en la hierba                                                               |

### Escudos de aparición y clima

Un bloque puede impedir que aparezcan mobs a su alrededor, mantener el clima alejado del suelo que lo rodea, o ambas cosas.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "hardness": 2.0 } }
}
```

**`blocksSpawns`** detiene la aparición natural en un cubo alrededor del bloque, a `radius` bloques en todas direcciones, incluidas arriba y abajo. Los generadores, los huevos de aparición, los comandos y la cría siguen funcionando. Empieza en cuanto se coloca el bloque y se detiene al romperlo.

| Clave      | Valor                            | Por defecto | Qué hace                                                                                                                                                 |
| ---------- | -------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `radius`   | 1 a 128                          | 32          | Hasta dónde llega el bloque                                                                                                                              |
| `mobs`     | `hostile`, `passive`, `all`      | `hostile`   | Qué mobs se detienen: monstruos, todo lo demás, o ambos                                                                                                  |
| `entities` | lista de ids de entidad o `#tag` | ninguno     | Detiene solo estos, siempre dentro de `mobs`. Un id desconocido se registra en el log y se omite. Un `#tag` detiene todas las entidades de esa etiqueta. |

**`blocksWeather`** mantiene la lluvia y la nieve fuera de cada columna dentro de `radius` bloques a lo ancho, a cualquier altura. Allí no se acumula nieve, ni la estacional, el agua no se congela, los calderos no se llenan y los rayos no caen. Los jugadores con RDPL no ven llover ni nevar allí y no oyen la lluvia. La nieve que ya está en el suelo sigue derritiéndose. Una dimensión con su propio renderizador de clima sigue dibujando allí su lluvia.

| Clave    | Valor   | Por defecto | Qué hace                           |
| -------- | ------- | ----------- | ---------------------------------- |
| `radius` | 1 a 128 | 32          | Cuántos bloques a lo ancho alcanza |

## Ítems

*bloques e ítems*

`<namespace>/items/*.json`

Cada clave dentro de `variants` es un ítem, registrado bajo el espacio de nombres del pack, de modo que un archivo con `ruby_apple` y `dried_ruby_apple` registra `mypack:ruby_apple` y `mypack:dried_ruby_apple`; el nombre del propio archivo es solo una agrupación. El modelo de cada uno se genera a partir de `textures/item/<name>.png` a menos que el pack distribuya `models/item/<name>.json`.

Todas las claves a la vez. Un archivo real solo escribe las que necesita. Una clave marcada para un tipo solo la lee ese tipo.

```json
{
  "inherits": "mypack:food_template",
  "type": "food",
  "creativeTab": "mypack:tab",
  "material": "mypack:ruby",
  "toolClass": "pickaxe",
  "slot": "head",
  "eat": true,
  "alwaysEdible": false,
  "useDuration": 32,
  "attackSpeed": -2.4,
  "cooldown": 40,
  "rolls": "d6",
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "attackReach": 3.0,
  "sweep": { "shape": "box", "damage": 0.5 },
  "combo": { "window": 30, "steps": [ { "damage": 1.0 }, { "damage": 2.0 } ] },
  "fireSeconds": 5,
  "finisher": { "targets": ["minecraft:skeleton"], "damage": 20.0 },
  "curioSlot": "ring",
  "wornEffects": [ { "potion": "minecraft:speed", "amplifier": 1 } ],
  "wornAttributes": [ { "attribute": "maxHealth", "amount": 10.0, "operation": 0 } ],
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "tags": ["forge:foods"],
      "potion": "minecraft:speed,600,1"
    },
    "dried_ruby_apple": { "healAmount": 3, "saturation": 0.4 }
  }
}
```

### Tipos de ítem

*ítems*

| Tipo            | Qué obtienes                                                                                                                                                 |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `basic`         | Un ítem normal. Se usa cuando falta `type`                                                                                                                   |
| `food`          | Se come, con hambre y saturación                                                                                                                             |
| `drink`         | Se bebe en lugar de comerse, y devuelve un recipiente vacío                                                                                                  |
| `tool`          | Pico, hacha, pala, azada o espada a partir de un material                                                                                                    |
| `armor`         | Casco, peto, pantalones o botas a partir de un material                                                                                                      |
| `seed`          | Planta uno de tus cultivos                                                                                                                                   |
| `potion`        | Aplica tus efectos de poción al usarse                                                                                                                       |
| `potion_bottle` | Contiene tus tipos de poción y los muestra en una pestaña creativa                                                                                           |
| `portway`       | Viaja a un pasaje: abre el menú de todas las paradas o va al pasaje al que está vinculado. Consulta [Pasajes](#pasajes)                                      |
| `container`     | Una bolsa: un inventario que se lleva en la mano o puesto, véase [Contenedores](#contenedores)                                                               |
| `bow`           | Un arco con su propia durabilidad, ítem de reparación, daño de flecha, velocidad de flecha, tiempo de tensado y dispersión. Sus claves se escriben más abajo |

Un `potion_bottle` enumera lo que puede contener con `potionTypes`, una lista de nombres de tipos de poción como `["mypack:ruby_tonic"]`. Uno con una lista vacía no registra nada, y el registro lo indica.

```json
{
  "type": "potion_bottle",
  "potionTypes": ["mypack:ruby_tonic"],
  "splash": "mypack:splash_bottle",
  "lingering": "mypack:lingering_bottle"
}
```

| Clave       | Significado                                                                                                                                                      |
| ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `splash`    | Un nombre de ítem, como otro `potion_bottle` o `minecraft:splash_potion`. La pólvora en el soporte de pociones convierte este frasco en él. Por defecto, ninguno |
| `lingering` | Un nombre de ítem en el que el aliento de dragón convierte la forma `splash`, así que necesita `splash`. Por defecto, ninguno                                    |

Un ítem simple con `locates` es una brújula localizadora. Un clic derecho busca el lugar más cercano con ese nombre y orienta el ítem hacia él, y quien lo sostiene se entera de dónde se detuvo la aguja. El nombre es una estructura de vanilla como `Village`, el id de un bioma como `minecraft:river` o un nombre registrado con `locateAs`. El ítem se apila de uno en uno, y `cooldown` fija cuánto tiempo rechaza otra búsqueda.

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.ender_eye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

Un nombre de `locates` que empieza por `#` es una etiqueta de estructuras: el ítem encuentra la estructura más cercana de esa etiqueta.

El destino se guarda en la pila, así que el ítem sigue apuntando a él hasta el siguiente clic derecho, y gira en cualquier otra dimensión. La aguja la dibuja el modelo propio del ítem, que usa la misma anulación `angle` que la brújula de vanilla, con una entrada por fotograma:

`assets/mypack/models/item/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:item/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

Un ítem simple con `sleepingBag` es un saco de dormir. Con un clic derecho en la cara superior de un bloque sólido, de noche, quien lo sostiene se tumba en el bloque de encima. Exige las mismas condiciones que una cama: noche, una dimensión que permita dormir y ninguna criatura hostil a menos de ocho bloques. La noche se salta cuando todos los jugadores duermen, igual que con las camas. Al despertar no cambia el punto de reaparición, y el saco sigue en el inventario. `cooldown` evita que se pueda volver a usar enseguida.

### Discos de música

*ítems*

```json
{
  "type": "record",
  "jukebox": { "sound": "mypack:song", "ticks": 2400, "comparator": 5 }
}
```

| Clave                | Tipo               | Por defecto | Qué hace                                                                                 |
| -------------------- | ------------------ | ----------- | ---------------------------------------------------------------------------------------- |
| `jukebox`            | objeto             | ninguno     | Obligatorio en un ítem `record`. Sin él, o sin `jukebox.sound`, el ítem no registra nada |
| `jukebox.sound`      | nombre de sonido   | ninguno     | La canción que reproduce una gramola                                                     |
| `jukebox.ticks`      | entero, desde 1    | ninguno     | La duración de la canción en ticks. Si se omite, la canción nunca termina sola           |
| `jukebox.comparator` | entero, de -1 a 15 | `-1`        | El nivel de redstone que da una gramola mientras suena el disco. `-1` da el nivel 1      |

### Claves de archivo de ítems

*ítems*

```json
{
  "runs": "mypack:ping",
  "cooldown": 100,
  "glint": true,
  "full3d": true,
  "rarity": "gold",
  "rarityWhen": [
    { "nbt": "{charged:1b}", "rarity": "epic" },
    { "damage": 2, "rarity": "dark_purple" }
  ],
  "variants": {
    "commlink": {}
  }
}
```

| Clave                 | Obligatorio   | Valor                                                   | Por defecto                           | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| --------------------- | ------------- | ------------------------------------------------------- | ------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | sí            | objeto de nombre de variante a variante                 |                                       | Un ítem por entrada. La clave es su nombre de registro, y da nombre a su modelo, su textura y su clave de idioma                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `type`                | no            | uno de los tipos anteriores                             | `basic`                               | Qué tipo toma el ítem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `creativeTab`         | no            | nombre de pestaña                                       | ninguno                               | La pestaña en la que aparece, véase [Pestañas creativas](03-blocks-and-items-2.md#pestañas-creativas)                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `material`            | tool, armor   | nombre de material                                      | ninguno                               | De cuál de tus materiales está hecho                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `toolClass`           | tool          | `pickaxe`, `axe`, `shovel`, `sword`                     | ninguno                               | Qué herramienta es. Una `sword` es una herramienta de 1.12.2 y no una espada de vanilla: golpea con 3 más el `damage` del material, pica los bloques cuyo `harvestTool` es `sword`, admite encantamientos de minería y ni barre ni corta telarañas                                                                                                                                                                                                                                                                                                             |
| `slot`                | armor         | `head`, `chest`, `legs`, `feet`                         | ninguno                               | Dónde se lleva puesta. `helmet`, `chestplate`, `leggings` y `boots` también sirven                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `eat`                 | food          | booleano                                                | `false`                               | `true`: usa la animación de comer. `false`: no hay animación de comer                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `alwaysEdible`        | food          | booleano                                                | `false`                               | `true`: se puede comer con la barra de hambre llena. `false`: solo con hambre, como en vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `useDuration`         | drink, potion | entero, ticks                                           | `32`                                  | Para `drink` y `potion`: cuánto tarda en beberse, en ticks (20 ticks = 1 segundo). Los demás tipos lo ignoran                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `attackReach`         | no            | decimal, bloques                                        | `3.0`                                 | Hasta dónde llega un golpe con el ítem en la mano principal. También vale al hacer clic derecho sobre criaturas. Véase [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `sweep`               | no            | objeto                                                  | ninguno                               | Hiere también a otras criaturas alrededor de un golpe con fuerza completa. Véase [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `combo`               | no            | objeto                                                  | ninguno                               | Los golpes con no más de `window` ticks entre sí recorren `steps`. Véase [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `fireSeconds`         | no            | entero, 0 o más                                         | `0`                                   | Prende fuego a la criatura golpeada durante tantos segundos. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `fireSkips`           | no            | lista de ids o tipos de entidad                         | ninguno                               | Criaturas a las que un golpe nunca prende fuego, como las que ya maneja `finisher`. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `finisher`            | no            | objeto                                                  | ninguno                               | Un golpe de remate contra los mobs listados, asestado después del golpe del juego. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `chargeLeap`          | no            | objeto                                                  | ninguno                               | Mantener el uso y soltarlo lanza al jugador. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `landingSlam`         | no            | objeto                                                  | ninguno                               | Caer tras suficiente tiempo en el aire daña y afecta a todo lo cercano. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `onHit`               | no            | lista de objetos                                        | ninguno                               | Cada entrada aplica un efecto de poción y/o daño en área cuando un golpe acierta. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `unbreakable`         | no            | `true` o `false`                                        | `false`                               | El ítem no se desgasta y no muestra barra de daño                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `noBlockBreak`        | no            | boolean                                                 | `false`                               | Un golpe con el ítem en la mano principal no rompe ningún bloque, como hace una espada creativa                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `attackSpeed`         | no            | decimal                                                 | el adecuado a la clase de herramienta | Para `tool`, el atributo de velocidad de ataque, como el `-2.4` de una espada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `cooldown`            | no            | entero, ticks                                           | `0`                                   | Para `food`, `drink` y `potion`, cuánto tiempo rechaza el ítem volver a usarse tras consumirse; en un ítem con `rolls`, el tiempo entre tiradas; en un ítem con `runs`, el tiempo hasta el siguiente clic derecho, que se muestra como el barrido de enfriamiento de vanilla                                                                                                                                                                                                                                                                                   |
| `container`           | drink         | nombre de ítem                                          | ninguno                               | Lo que queda atrás, como una botella. En un ítem `container` esta clave son en cambio los ajustes propios de la bolsa, véase [Contenedores](#contenedores)                                                                                                                                                                                                                                                                                                                                                                                                     |
| `crop`                | seed          | nombre de bloque                                        | ninguno                               | El cultivo que planta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `soil`                | seed          | nombre de bloque                                        | `minecraft:farmland`                  | Sobre qué se puede plantar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `rolls`               | no            | `coin`, `d6`, `2d6+1`, un dado o un mazo                | ninguno                               | En un ítem simple, un clic derecho tira como lo haría `/rdplserver game` y se lo dice a la audiencia por defecto del pack. Consulta [Dados y mazos](08-game-modes.md#dados-y-mazos)                                                                                                                                                                                                                                                                                                                                                                            |
| `rollStore`           | no            | nombre de un objetivo                                   | ninguno                               | Para un objeto con `rolls`, el objetivo del marcador que recibe el total de la tirada como puntuación de quien lo sostiene cada vez que se usa. Si el objetivo no existe, la tirada se rechaza con una línea de chat                                                                                                                                                                                                                                                                                                                                           |
| `portway`             | portway       | objeto                                                  | ninguno                               | Los ajustes de un ítem de viaje: las [claves de pasaje](#pasajes) que valen para un viaje, más `consume` y `bind`. Consulta [Ítems de viaje](#ítems-de-viaje)                                                                                                                                                                                                                                                                                                                                                                                                  |
| `locatesEye`          | no            | booleano                                                | `false`                               | `true`: en un ítem que `locates`, un clic derecho que encuentra el lugar también lanza un ojo de ender desde quien lo sostiene hacia él, volando como un ojo de ender de vanilla                                                                                                                                                                                                                                                                                                                                                                               |
| `locatesSound`        | no            | ID de evento de sonido                                  | ninguno                               | En un ítem que `locates`, un sonido que se reproduce a quien lo sostiene en cada clic derecho, como `minecraft:entity.ender_eye.launch`                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `locatesRange`        | no            | entero, bloques                                         | `0`                                   | En un ítem que `locates`, a qué distancia puede estar el lugar, medida en horizontal desde quien lo sostiene. Un lugar más lejos cuenta como no encontrado. `0` no pone límite                                                                                                                                                                                                                                                                                                                                                                                 |
| `curioSlot`           | no            | nombre de una ranura de Curios                          | ninguno                               | La ranura de Curios en la que se puede llevar puesto el ítem, para cualquier tipo de ítem. Se ignora si Curios no está instalado                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `wornEffects`         | no            | lista de efectos                                        | ninguno                               | Efectos de poción mantenidos en quien lo lleva mientras el ítem está en su ranura de Curios, como `potion`, `amplifier`, `ambient` y `showParticles`                                                                                                                                                                                                                                                                                                                                                                                                           |
| `wornAttributes`      | no            | lista de cambios de atributos                           | ninguno                               | Cambios de atributos mantenidos en quien lo lleva mientras el ítem está en su ranura de Curios, como `attribute`, `amount` y `operation`                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `firework`            | no            | objeto                                                  | ninguno                               | Un clic derecho lanza o hace estallar un fuego artificial, con cualquier tipo de ítem. Consulta [Fuegos artificiales](#fuegos-artificiales)                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `locates`             | no            | `Village`, `minecraft:river`                            | ninguno                               | En un ítem simple, un clic derecho busca el lugar más cercano con ese nombre y orienta el ítem hacia él, como una brújula. El nombre es una estructura o un bioma de vanilla, o uno registrado con `locateAs`. El ítem se apila de uno en uno. Consulta el párrafo de la brújula localizadora, más arriba                                                                                                                                                                                                                                                      |
| `passesTurn`          | no            | booleano                                                | `false`                               | `true`: en un ítem simple, un clic derecho pasa el turno de quien lo sostiene, como hace `/rdplserver game pass`. `false`: un clic derecho no pasa el turno. Consulta [Turnos](08-game-modes.md#turnos)                                                                                                                                                                                                                                                                                                                                                        |
| `needs`               | no            | objeto                                                  | ninguno                               | Lo que debe cumplir un jugador para usar el ítem en absoluto. Quien no lo cumple no puede hacer clic derecho ni golpear con el ítem, y se le dice que todavía no puede usarlo. Las claves son `advancement` y las claves de estado del `unlock` de una puerta: `team`, `notTeam`, `anyTeam`, `tag`, `objective` con `scoreAtLeast`, y `scoreOf`                                                                                                                                                                                                                |
| `fallImmune`          | no            | booleano                                                | `false`                               | Solo para armadura. `true` en una pieza de `feet`: quien la lleva no recibe daño por caída. Otra ranura u otro tipo registra un error y la clave se ignora                                                                                                                                                                                                                                                                                                                                                                                                     |
| `explosionResistance` | no            | decimal, de 0 a 1                                       | `0`                                   | Solo para armadura. La parte del daño de explosión que se quita: `0.1` es el diez por ciento. Se suma entre las piezas puestas y se limita a `1`. Se quita antes de que cuenten los puntos de armadura                                                                                                                                                                                                                                                                                                                                                         |
| `knockbackResistance` | no            | decimal, de 0 a 1                                       | `0`                                   | Solo para armadura. Resistencia al retroceso que se suma mientras la pieza está puesta en su propio hueco: `0.6` es el sesenta por ciento y `1` no deja ningún retroceso. Se suma a la resistencia genérica al retroceso de quien la lleva y desaparece al quitarse la pieza                                                                                                                                                                                                                                                                                   |
| `attractItems`        | no            | objeto                                                  | ninguno                               | Atrae hacia quien lo lleva los ítems soltados, en cada tick: en la armadura mientras se lleva puesta, en cualquier otro ítem mientras está en la mano principal                                                                                                                                                                                                                                                                                                                                                                                                |
| `heldSound`           | no            | nombre de sonido                                        | ninguno                               | Un sonido que suena en bucle para el jugador que lleva el ítem en cualquiera de las manos, como el zumbido de una espada láser, y se detiene en cuanto se cambia o se guarda. Solo lo oye quien lo lleva, a todo volumen y sin dirección. El sonido no necesita más entrada en `sounds.json` que la que nombra el archivo                                                                                                                                                                                                                                      |
| `sleepingBag`         | no            | booleano                                                | `false`                               | `true`: en un ítem simple, un clic derecho en la cara superior de un bloque tumba a quien lo sostiene para dormir y salta la noche como una cama. Nunca cambia el punto de reaparición y no se gasta. Solo funciona donde se puede dormir. Se ignora si el ítem también tiene `locates`, `rolls` o `passesTurn`. `false`: un clic derecho no tumba a quien lo sostiene                                                                                                                                                                                         |
| `runs`                | no            | id de función                                           | ninguno                               | Un clic derecho, en el aire o sobre un bloque, ejecuta la función como quien lo sostiene y en su posición, en el servidor. En un ítem simple, se ejecuta después del uso fijo de `rolls`, `locates`, `passesTurn` o `sleepingBag` cuando el ítem lo tiene. Una función que ningún pack aporta se registra en el log y no se ejecuta nada. Sin ella, un clic derecho hace lo que hacía antes                                                                                                                                                                    |
| `script`              | no            | texto                                                   | ninguno                               | Un script que se ejecuta al hacer clic derecho, ver [Scripts](09-control-1.md#scripts). Puede ponerse junto con `runs`. Un script cuyo resultado es `"cancel"` omite el enfriamiento del ítem                                                                                                                                                                                                                                                                                                                                                                  |
| `scriptFile`          | no            | ruta                                                    | ninguno                               | Lo mismo, como una ruta bajo `scripts/` que termina en `.js`, ver [Scripts](09-control-1.md#scripts)                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `requires`            | no            | lista de ids de mods o espacios de nombres de packs     | ninguno                               | El archivo se omite a menos que estén todos presentes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `weight`              | no            | número desde 0                                          | ninguno                               | Peso llevado de uno de estos ítems (en un bloque, el de su ítem), en la unidad de los archivos de pesos. Gana a cada entrada de los archivos de pesos. Consulta [Pesos de ítems](04-crafting-loot-and-trade.md#pesos-de-ítems)                                                                                                                                                                                                                                                                                                                                 |
| `fireResistant`       | no            | booleano                                                | `false`                               | `true`: el ítem soltado no se quema en el fuego ni en la lava                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `rarity`              | no            | `common`, `uncommon`, `rare`, `epic` o un color de chat | `common`                              | Fija la rareza del ítem, que colorea su nombre. Un color como `gold` o `dark_purple` también vale. Gana al `rarity` propio de cada variante. Un nombre desconocido registra un error y el ítem pasa a `common`                                                                                                                                                                                                                                                                                                                                                 |
| `rarityWhen`          | no            | lista de objetos                                        | ninguna                               | Una rareza que depende de la pila. Cada entrada tiene un `rarity`, escrito como arriba, y `nbt` (SNBT que deben contener los `minecraft:custom_data` de la pila), `damage` (el valor de daño de la pila), o ambos. La primera entrada que coincide gana a `rarity`. Una pila con su propio componente `minecraft:rarity` lo conserva                                                                                                                                                                                                                           |
| `glint`               | no            | booleano                                                | sin cambios                           | `true`: el ítem muestra siempre el brillo de encantamiento. `false`: nunca lo muestra, aunque esté encantado                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `enchantability`      | no            | entero, 0 o más                                         | sin cambios                           | Qué buenos son los encantamientos que una mesa da al ítem, en cualquier tipo de ítem. El oro es 22. `0` impide que una mesa lo encante. La mesa ofrece solo los encantamientos que encajan en el ítem                                                                                                                                                                                                                                                                                                                                                          |
| `full3d`              | no            | booleano                                                | según `type`                          | `true`: se sostiene como una herramienta o una espada. `false`: se sostiene como un ítem normal. Elige el padre del modelo generado, así que no hace nada cuando el pack trae su propio modelo de ítem                                                                                                                                                                                                                                                                                                                                                         |
| `attributes`          | no            | objeto                                                  | ninguno                               | Modificadores de atributo que se suman a los propios del ítem, como `{"attackDamage": 4}`. La forma larga, `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}`, fija también la `operation` (`0` suma, `1` multiplica la base, `2` multiplica el total) y el `slot`: `mainhand`, `offhand`, `feet`, `legs`, `chest` o `head`. Sin slot se usa el natural del ítem: su hueco de armadura en la armadura, si no `mainhand`. Los modificadores se suman a los del ítem, y una pila que trae modificadores de atributo propios se deja como está |
| `repair`              | no            | `false`, o un id de ítem, `#etiqueta` o `*`             | ninguno                               | `false` rechaza la reparación en el yunque, aunque dos del mismo ítem siguen combinándose. Un texto indica con qué se repara el ítem, a coste de vanilla. `true` o un texto vacío registran un error y dejan la reparación como está. El `repair` propio del ítem gana a cualquier archivo de reglas del yunque. En un `bow`, una cadena sigue siendo el material de reparación propio del arco, como antes                                                                                                                                                    |

### Fuegos artificiales

*ítems*

Un objeto `firework` en cualquier ítem, sea cual sea su `type`, hace que un clic derecho lance un cohete. El cohete es uno de vanilla, así que su vuelo, su estallido de vanilla y su daño funcionan como siempre, y los estallidos de partículas propios del ítem se suman encima.

```json
{
  "type": "basic",
  "cooldown": 20,
  "firework": {
    "mode": "launch",
    "on": "both",
    "flight": 2,
    "consume": true,
    "explosions": [
      { "shape": "large_ball", "colors": ["FFD060", "FFFFFF"], "fade": ["806040"], "trail": false, "twinkle": true }
    ],
    "dispense": true,
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework_rocket.blast" },
      { "particle": "mypack:kernel", "speed": 0.3, "delay": 4, "pattern": "points", "points": [[0, 1, 0], [0.7, 0.7, 0], [-0.7, 0.7, 0]] }
    ]
  }
}
```

```json
{
  "firework": {
    "mode": "launch",
    "explosions": [],
    "detonate": {
      "runs": "mypack:popcorn_burst",
      "scriptFile": "scripts/popcorn.js",
      "args": { "kernels": 12 },
      "include": ["scripts/lib/popcorn.js"]
    }
  }
}
```

| Clave        | Obligatoria | Valor                     | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ------------ | ----------- | ------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `firework`   | no          | objeto                    | ninguno     | Un clic derecho con el ítem lanza o hace estallar un fuego artificial                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `replaceUse` | no          | booleano                  | `false`     | `false`: un ítem con clic derecho propio (comida, bebida, herramienta, `rolls`, `locates` y demás) lo conserva, y el fuego artificial solo se dispara al agacharse. Un ítem sin uso propio se dispara con un clic normal. `true`: un clic normal siempre dispara y el uso propio del ítem se pierde                                                                                                                                                                                                                                                                 |
| `mode`       | no          | `launch` o `burst`        | `launch`    | `launch`: un cohete sube durante `flight` y estalla. `burst`: el cohete estalla al instante en el objetivo                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `on`         | no          | `block`, `air` o `both`   | `block`     | `block`: clic derecho en un bloque, y el cohete se queda sobre la cara pulsada como uno de vanilla. `air`: clic derecho en el aire, y empieza 2 bloques en la dirección de la mirada. `both`: cualquiera de los dos                                                                                                                                                                                                                                                                                                                                                 |
| `flight`     | no          | entero `0` a `3`          | `1`         | Tiempo de vuelo como en vanilla, donde `1` es cerca de un segundo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `consume`    | no          | booleano                  | `true`      | `true`: se gasta un ítem por lanzamiento. En creativo nunca se gasta. `false`: no se gasta ningún ítem                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `dispense`   | no          | booleano                  | `true`      | `true`: un dispensador dispara el ítem como cohete: `launch` hacia el lado al que mira, `burst` sobre el bloque de enfrente. `false`: el dispensador suelta el ítem como hace sin `firework`                                                                                                                                                                                                                                                                                                                                                                        |
| `explosions` | no          | lista                     | ninguno     | Los estallidos de vanilla, cada uno con las claves de abajo. Una lista vacía significa ningún estallido de vanilla y ningún daño de vanilla                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `detonate`   | no          | id de función u objeto    | ninguno     | Una función que se ejecuta en la posición del cohete cada vez que estalla, en el servidor. El evento de script `firework_burst` se dispara en el mismo momento. Una función que ningún pack aporta se registra en el log y no se ejecuta nada. La forma de objeto admite `runs`, `script` o `scriptFile`, `args` e `include`, todas opcionales, como en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición). Primero se ejecuta la función y después el script, con `pos` enlazado. Un script que falla se registra y no cambia nada |
| `burst`      | no          | objeto o lista de objetos | ninguno     | Los estallidos propios del ítem: partículas del ítem lanzadas desde la posición del cohete al detonar. Un solo objeto cuenta como una lista de uno                                                                                                                                                                                                                                                                                                                                                                                                                  |

**Claves de una entrada de `explosions`**

| Clave              | Obligatoria | Valor                                                   | Por defecto                     | Qué hace                                                                |
| ------------------ | ----------- | ------------------------------------------------------- | ------------------------------- | ----------------------------------------------------------------------- |
| `shape`            | no          | `small_ball`, `large_ball`, `star`, `creeper` o `burst` | `small_ball`                    | La forma de vanilla de ese estallido                                    |
| `colors`, `fade`   | no          | lista de colores hexadecimales                          | `colors` blanco, `fade` ninguno | Los colores y los colores a los que se funden, como tintes de vanilla   |
| `trail`, `twinkle` | no          | booleano                                                | `false`                         | `true`: el rastro y el parpadeo de vanilla. `false`: ninguno de los dos |

**Claves de una entrada de `burst`**

| Clave      | Obligatoria           | Valor                                   | Por defecto                                                | Qué hace                                                                                                                                                                                                                                                                        |
| ---------- | --------------------- | --------------------------------------- | ---------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | sí                    | nombre de ítem                          | ninguno                                                    | El ítem cuyo icono muestran las partículas. Sin él la entrada se omite con un error en el registro                                                                                                                                                                              |
| `texture`  | no                    | ruta de textura                         | ninguno                                                    | Una partícula dibujada desde una textura en lugar de un ítem: `mypack:particle/popcorn` es `assets/mypack/textures/particle/popcorn.png`. Necesita RDPL en el cliente; un cliente sin él no ve partícula de esta entrada. Con `particle` y `texture` a la vez, se usa `texture` |
| `count`    | no                    | entero `1` a `200`                      | `40`                                                       | Cuántas partículas                                                                                                                                                                                                                                                              |
| `speed`    | no                    | decimal                                 | `0.3`                                                      | Velocidad de las partículas, en bloques por tick                                                                                                                                                                                                                                |
| `pattern`  | no                    | `sphere`, `ring`, `fountain` o `points` | `sphere`                                                   | `sphere`: todas las direcciones. `ring`: un círculo horizontal plano. `fountain`: un cono hacia arriba. `points`: la lista `points`                                                                                                                                             |
| `points`   | con `pattern: points` | lista de `[x, y, z]`                    | ninguno                                                    | Una partícula por punto, lanzada en esa dirección y escalada a `speed`. `count` se ignora. Sin un punto utilizable la entrada se omite                                                                                                                                          |
| `spread`   | no                    | decimal `0` a `1`                       | `0`                                                        | Dispersión aleatoria añadida a cada dirección                                                                                                                                                                                                                                   |
| `delay`    | no                    | entero `0` a `40`                       | `0`                                                        | Ticks tras la detonación en que se dispara esta entrada, desde donde estalló el cohete                                                                                                                                                                                          |
| `sound`    | no                    | nombre de sonido                        | el estallido cuando `explosions` está vacío, si no ninguno | Un sonido que el servidor reproduce en la detonación. El estallido de vanilla reproduce el suyo                                                                                                                                                                                 |

**Cualquier forma son datos.** Un patrón `points` toma las direcciones que escribas, así que un corazón, una letra o un anillo de granos no necesita código. Dale tantas entradas como necesite la forma y usa `delay` para dibujar una tras otra.

```json
{
  "type": "basic",
  "firework": {
    "mode": "launch",
    "on": "block",
    "explosions": [],
    "burst": [
      { "particle": "mypack:kernel", "count": 30, "speed": 0.25, "pattern": "sphere" },
      {
        "particle": "mypack:corn_cob",
        "speed": 0.3,
        "delay": 10,
        "pattern": "points",
        "points": [[0, 0.6, 0], [0.35, 0.95, 0], [0.7, 0.85, 0], [0.85, 0.5, 0], [0.6, 0.05, 0], [0.3, -0.3, 0], [0, -0.6, 0], [-0.3, -0.3, 0], [-0.6, 0.05, 0], [-0.85, 0.5, 0], [-0.7, 0.85, 0], [-0.35, 0.95, 0]]
      }
    ]
  }
}
```

**Fabricar un cohete**

Un pack puede fabricar un cohete y una estrella como recetas propias. Las recetas son dinámicas, así que ninguna aparece en el libro de recetas ni en JEI. Un cohete fabricado se lanza con el vuelo y las explosiones de vanilla de su rejilla, no con `flight` y `explosions` del objeto `firework` del ítem, y sus entradas `burst` propias siguen viniendo de ese objeto. Un cohete fabricado sin estrella no tiene explosiones de vanilla, y no se añaden `explosions`, como en vanilla.

```json
{
  "type": "resourcedatapackloader:firework_rocket",
  "result": { "id": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "id": "mypack:popcorn_star" },
  "powder": { "item": "minecraft:gunpowder" },
  "shapes": [
    { "ingredient": { "item": "mypack:kernel" }, "shape": "large_ball" },
    { "ingredient": { "item": "mypack:corn_cob" }, "shape": "star" }
  ],
  "flicker": { "item": "minecraft:glowstone_dust" },
  "trail": { "item": "minecraft:diamond" }
}
```

**Claves de una receta de cohete**

| Clave       | Obligatorio | Valor                                    | Por defecto                               | Qué hace                                                                                                                                                  |
| ----------- | ----------- | ---------------------------------------- | ----------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | sí          | `resourcedatapackloader:firework_rocket` | ninguno                                   | El tipo de receta                                                                                                                                         |
| `result`    | no          | objeto de ítem con `id` y `count`        | `minecraft:firework_rocket`, cantidad `3` | El cohete fabricado                                                                                                                                       |
| `paper`     | no          | objeto de ítem                           | `minecraft:paper`                         | El único papel que admite la rejilla                                                                                                                      |
| `powder`    | no          | objeto de ítem                           | `minecraft:gunpowder`                     | El vuelo: el número de pólvora en la rejilla, de `1` a `maxPowder`                                                                                        |
| `star`      | no          | objeto de ítem                           | `minecraft:firework_star`                 | Cada estrella de la rejilla añade su explosión de vanilla, a partir de su `Explosion`. Una estrella sin ella no añade nada. Cualquier número de estrellas |
| `maxPowder` | no          | entero `1` a `3`                         | `3`                                       | La mayor cantidad de pólvora que admite la rejilla                                                                                                        |

**Claves de una receta de estrella de fuegos artificiales**

| Clave                 | Obligatorio | Valor                                                   | Por defecto                                                                        | Qué hace                                                                                                                                                                             |
| --------------------- | ----------- | ------------------------------------------------------- | ---------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`                | sí          | `resourcedatapackloader:firework_star`                  | ninguno                                                                            | El tipo de receta                                                                                                                                                                    |
| `result`              | no          | objeto de ítem con `id` y `count`                       | `minecraft:firework_star`, cantidad `1`                                            | La estrella fabricada                                                                                                                                                                |
| `powder`              | no          | objeto de ítem                                          | `minecraft:gunpowder`                                                              | Exactamente una en la rejilla crea una estrella nueva. Sin ninguna, la rejilla desvanece una estrella del ítem resultado: sus tintes se convierten en los colores de desvanecimiento |
| `shapes`              | no          | lista de objetos con `ingredient` y `shape`             | carga de fuego `large_ball`, pepita de oro `star`, cabeza `creeper`, pluma `burst` | Las formas. Una lista `shapes` definida sustituye a la lista de vanilla. Como máximo un ítem de forma en la rejilla                                                                  |
| `shapes[].ingredient` | sí          | objeto de ítem                                          | ninguno                                                                            | El ítem que da la forma                                                                                                                                                              |
| `shapes[].shape`      | sí          | `small_ball`, `large_ball`, `star`, `creeper` o `burst` | ninguno                                                                            | La forma de vanilla que da                                                                                                                                                           |
| `flicker`             | no          | objeto de ítem                                          | `minecraft:glowstone_dust`                                                         | Añade el destello de vanilla. Como máximo uno en la rejilla                                                                                                                          |
| `trail`               | no          | objeto de ítem                                          | `minecraft:diamond`                                                                | Añade la estela de vanilla. Como máximo una en la rejilla                                                                                                                            |

Los tintes de la rejilla dan los colores, como en vanilla. Un ítem de estrella de pack muestra la misma descripción de colores y forma que una estrella de vanilla. Un ingrediente que coincide con dos claves, como una pólvora que también es una estrella, coincide con la primera clave que se comprueba, así que los ingredientes de pólvora y estrella que se solapan no están soportados.

**El disparador es un clic derecho.** Lanzar y golpear no son disparadores, ya que ninguna clave de ítem los modela. `cooldown` es la clave de ítem habitual y se aplica tras un lanzamiento. Un cohete con `explosions` hiere a las criaturas cercanas igual que un cohete de vanilla, y con una lista vacía no hace daño. El impulso de la elytra no está cubierto.

### Claves de variantes de ítems

*ítems*

| Clave        | Obligatorio | Valor                                | Por defecto | Qué hace                                                                                                                                                                                                                                                                             |
| ------------ | ----------- | ------------------------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `maxSize`    | no          | 1 a 64                               | `64`        | Tamaño de la pila                                                                                                                                                                                                                                                                    |
| `rarity`     | no          | `common`, `uncommon`, `rare`, `epic` | `common`    | Color del nombre en la descripción emergente                                                                                                                                                                                                                                         |
| `healAmount` | food        | entero, medios muslos                | `0`         | Hambre que restaura                                                                                                                                                                                                                                                                  |
| `saturation` | food        | decimal                              | `0.0`       | Saturación que restaura                                                                                                                                                                                                                                                              |
| `tags`       | no          | lista de ids de etiquetas            | ninguno     | Etiquetas de ítem en las que se escribe esta variante; los archivos de etiquetas se generan por ti                                                                                                                                                                                   |
| `potion`     | food, drink | `potion,duration,amplifier`          | ninguno     | Un efecto que se aplica al comer o beber la variante. Un cuarto campo, `true`, lo hace ambiental. Un efecto beneficioso se nombra en verde en la descripción emergente, seguido del amplificador en números romanos cuando es mayor que 0, y ningún efecto que dé muestra partículas |
| `potions`    | food, drink | lista de objetos                     | ninguno     | Varios efectos que se aplican al comer o beber la variante, cada uno con `potion` (nombre de efecto), `duration` (ticks, `200`), `amplifier` (`0`) y `chance` (porcentaje, `100`; cada entrada tira por su cuenta)                                                                   |

### Armas

*ítems*

Un ítem puede llegar más lejos que los `3.0` bloques del juego, herir a las criaturas que rodean a su objetivo o recorrer una cadena de golpes. Las claves van en el archivo del ítem, junto a `attackSpeed`. El ejemplo omite las demás claves.

```json
{
  "attackReach": 8.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": {
    "window": 40,
    "steps": [
      { "damage": 1.0 },
      { "damage": 1.5 },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 5.0, "width": 2.0 } },
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } }
    ]
  }
}
```

`attackReach` es hasta dónde llega un golpe con el ítem en la mano principal, en bloques, por encima de `0` y como máximo `64`. También vale al hacer clic derecho sobre criaturas. El modo creativo conserva su alcance extra por encima, y un bloque solo se alcanza hasta donde el juego lo permite.

`sweep` hiere a las demás criaturas alrededor del objetivo cuando un golpe da con fuerza completa, es decir, por encima del 90 % de la recarga de ataque. Admite estas claves:

| Clave    | Obligatorio | Valor                          | Por defecto | Qué hace                                             |
| -------- | ----------- | ------------------------------ | ----------- | ---------------------------------------------------- |
| `shape`  | no          | `box`, `arc`, `line`, `circle` | `box`       | La forma que elige a las criaturas. Véase abajo      |
| `reach`  | no          | decimal, de 0.1 a 64           | `3.0`       | Hasta dónde llega la forma, en bloques               |
| `angle`  | no          | decimal, de 1 a 360            | `90.0`      | En `arc`, la anchura del abanico en grados           |
| `width`  | no          | decimal, de 0.1 a 64           | `1.0`       | En `line`, la anchura de la franja en bloques        |
| `damage` | no          | decimal, de 0 a 10             | `0.5`       | La parte del daño del golpe que recibe cada criatura |

- `box` es el barrido propio del juego: criaturas junto al objetivo, a no más del `attackReach` del ítem desde el jugador (`3.0` si no tiene). Las demás claves se ignoran.
- `arc` es un abanico delante del jugador, de `angle` grados de ancho y `reach` bloques de largo, para criaturas a la altura del jugador, más o menos.
- `line` es una franja de `width` bloques de ancho a lo largo de la línea de visión del jugador, de `reach` bloques de largo.
- `circle` son todas las criaturas a no más de `reach` bloques del jugador, a su altura más o menos, delante o detrás.

`combo` hace que los golpes dados con no más de `window` ticks entre sí recorran `steps`, un paso por golpe, y vuelvan a empezar tras el último:

| Clave    | Obligatorio | Valor                     | Por defecto | Qué hace                                                       |
| -------- | ----------- | ------------------------- | ----------- | -------------------------------------------------------------- |
| `window` | no          | entero, ticks, al menos 1 | `30`        | El mayor intervalo entre dos golpes que aún cuenta como cadena |
| `steps`  | sí          | lista de pasos            |             | Un paso por golpe. Al menos uno                                |

Cada paso admite estas claves:

| Clave    | Obligatorio | Valor               | Por defecto         | Qué hace                                                                      |
| -------- | ----------- | ------------------- | ------------------- | ----------------------------------------------------------------------------- |
| `damage` | no          | decimal, de 0 a 100 | `1.0`               | Multiplica el daño del golpe antes de la armadura                             |
| `sweep`  | no          | objeto              | el `sweep` del ítem | Sustituye el `sweep` del ítem en este golpe, con las mismas claves que arriba |

Solo un golpe con fuerza completa hace avanzar un combo o barre. Un golpe más débil reinicia el combo y no recibe ni el daño del paso ni un barrido. El avance se guarda por jugador en memoria y nunca se graba. Cerrar sesión, cambiar a otro ítem o dejar que se agote `window` lo reinicia. Un barrido nunca hiere al jugador, al objetivo, a los aliados, a los espectadores ni a los soportes de armadura marcadores, y cada criatura recibe `damage` veces el golpe tras el multiplicador del paso. Un golpe cuyo daño base no supera el último daño del objetivo lo descarta la resistencia al daño antes de aplicar el multiplicador del paso, así que un paso no puede aumentarlo; solo afecta a velocidades de ataque de 2 o más.

`fireSeconds` prende fuego a la criatura que recibe cada golpe del ítem que acierta, durante tantos segundos, en segundos enteros, `0` o más. `fireSkips` enumera las criaturas que nunca se prenden, por id o tipo (`"fireSkips": ["#skeleton"]` con un remate sobre esqueletos), y se escribe como `finisher.targets`; sin `fireSeconds` no hace nada, y el registro lo indica.

`finisher` asesta un segundo golpe al final del mismo tick, después de que el golpe del juego haya caído por completo, con su empuje, barrido y desgaste. Solo actúa sobre un objetivo que siga vivo en ese momento, y sobre un mob que nombre su lista `targets`:

```json
{
  "fireSeconds": 150,
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton", "minecraft:bogged"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| Clave        | Obligatorio | Valor                                | Por defecto | Qué hace                                                                                                                                              |
| ------------ | ----------- | ------------------------------------ | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | sí          | lista de ids de entidad              |             | Los mobs que reciben el golpe de remate. Enumera cada mob por id; también funcionan los tipos `#monster`, `#creature`, `#ambient` y `#water_creature` |
| `health`     | no          | float mayor que 0                    | ninguno     | Antes que nada, fija la salud del objetivo a este valor                                                                                               |
| `damage`     | no          | float mayor que 0                    | ninguno     | Luego inflige este daño, sin atacante                                                                                                                 |
| `damageType` | no          | nombre de tipo de daño               | `generic`   | El tipo de daño de ese daño. Un nombre sin espacio de nombres significa `minecraft:`, así que también funcionan los tipos de daño propios de un pack  |
| `push`       | no          | `{ "horizontal": 0, "vertical": 0 }` | ninguno     | Un empuje lateral aleatorio de hasta `horizontal` en cualquier sentido, y un empuje hacia arriba de hasta `vertical`, ambos de 0 a 100                |

El golpe del jugador se mantiene como está, así que una muerte causada por el remate cuenta como del jugador: da experiencia y drops de muerte por jugador, y una entrada `damageTypes` de los [drops de mobs](04-crafting-loot-and-trade.md#drops-de-mobs) ve el tipo de daño del remate. Un objetivo que muera o salga del mundo antes del final del tick se omite.

```json
{
  "onHit": [
    { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
  ]
}
```

`onHit` enumera los efectos que se tiran en cada golpe que acierta. Cada entrada tira su propio `chance` una vez por golpe. La poción va al objetivo; con un `radius` mayor que 0 va también a cada criatura a esa cantidad de bloques del objetivo, nunca al jugador, a compañeros, espectadores ni soportes de armadura marcadores. `extraDamage` se suma al golpe en el objetivo y se inflige aparte a cada una de esas criaturas, así que el objetivo nunca recibe dos golpes. El daño de área no vuelve a activar el ítem. `swept` da también la poción a cada criatura que hirió un `sweep`.

| Clave         | Obligatorio | Valores                | Por defecto | Qué significa                                                                                            |
| ------------- | ----------- | ---------------------- | ----------- | -------------------------------------------------------------------------------------------------------- |
| `potion`      | no          | id de poción           | ninguno     | El efecto que se aplica. Déjalo fuera para solo daño; una entrada sin `potion` ni `extraDamage` se omite |
| `duration`    | no          | entero, ticks, 1 o más | `100`       | Cuánto dura el efecto                                                                                    |
| `amplifier`   | no          | entero, 0 o más        | `0`         | El nivel del efecto menos uno                                                                            |
| `chance`      | no          | decimal, de 0 a 1      | `1.0`       | Probabilidad por golpe que acierta                                                                       |
| `radius`      | no          | decimal, de 0 a 16     | `0`         | `0` significa solo el objetivo                                                                           |
| `extraDamage` | no          | decimal, de 0 a 100    | `0`         | Se suma al golpe, y se inflige a cada criatura en el radio                                               |
| `swept`       | no          | `true` o `false`       | `false`     | Aplica también la poción a las criaturas que hirió un `sweep`                                            |
| `particles`   | no          | nombre de partícula    | ninguno     | Partículas en cada criatura afectada, vistas por todos los clientes                                      |
| `sound`       | no          | id de sonido           | ninguno     | Suena una vez en el objetivo                                                                             |

`unbreakable` elimina la durabilidad del ítem, así que nunca se desgasta y no muestra barra. `noBlockBreak` impide que un bloque se rompa mientras el ítem está en la mano principal, en supervivencia y en creativo. Ambos funcionan en los ítems de RDPL y en los ítems derivados.

```json
{
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` funciona en ítems `tool`. Mantener el uso carga, y soltarlo lanza al jugador hacia donde mira, escalado según cuánto tiempo lo mantuvo (hasta `maxTicks`); soltar antes de `minTicks` no hace nada. Cargar ralentiza al andar, igual que tensar un arco. `landingSlam` funciona en cualquier ítem con claves de arma: mientras el ítem está en la mano principal se cuenta el tiempo en el aire, y al caer tras al menos `minAirTicks`, cada criatura a `radius` bloques, salvo el jugador, compañeros, espectadores y soportes de armadura marcadores, recibe `damage` por el tiempo en el aire sobre `fullAirTicks` (como máximo 1), recibe la poción, es empujada y elevada. Un salto normal dura unos 12 ticks en el aire, así que deja `minAirTicks` por encima de eso salvo que quieras que cada salto golpee. Las dos claves son independientes.

| Clave                      | Obligatorio | Valores                  | Por defecto | Qué significa                                                                                         |
| -------------------------- | ----------- | ------------------------ | ----------- | ----------------------------------------------------------------------------------------------------- |
| `chargeLeap.minTicks`      | no          | entero, 0 o más          | `10`        | Ticks de mantener pulsado antes de que una suelta lance                                               |
| `chargeLeap.maxTicks`      | no          | entero, 1 o más          | `40`        | Ticks de mantener pulsado para el lanzamiento completo; por debajo de `minTicks` se sube a `minTicks` |
| `chargeLeap.upward`        | no          | decimal, de 0 a 8        | `1.25`      | Velocidad hacia arriba con la carga completa                                                          |
| `chargeLeap.forward`       | no          | decimal, de 0 a 8        | `1.0`       | Velocidad hacia delante con la carga completa                                                         |
| `chargeLeap.cooldown`      | no          | entero en ticks, 0 o más | `0`         | Enfriamiento del ítem tras un lanzamiento                                                             |
| `chargeLeap.onGround`      | no          | `true` o `false`         | `true`      | La carga empieza y lanza solo estando de pie en el suelo                                              |
| `landingSlam.radius`       | no          | decimal, de 0.5 a 32     | `6`         | Bloques alrededor del jugador                                                                         |
| `landingSlam.damage`       | no          | decimal, de 0 a 1000     | `0`         | Daño con el tiempo en el aire completo                                                                |
| `landingSlam.minAirTicks`  | no          | entero, 1 o más          | `5`         | Tiempo en el aire necesario para un golpe de caída                                                    |
| `landingSlam.fullAirTicks` | no          | entero, 1 o más          | `35`        | Tiempo en el aire para el daño completo; por debajo de `minAirTicks` se sube a él                     |
| `landingSlam.potion`       | no          | id de poción             | ninguno     | Efecto que recibe cada criatura alcanzada                                                             |
| `landingSlam.duration`     | no          | entero en ticks, 1 o más | `100`       | Duración del efecto                                                                                   |
| `landingSlam.amplifier`    | no          | entero, 0 o más          | `0`         | El nivel del efecto menos uno                                                                         |
| `landingSlam.knockback`    | no          | decimal, de 0 a 16       | `0`         | Empuje lejos del jugador; la resistencia al retroceso lo reduce                                       |
| `landingSlam.lift`         | no          | decimal, de 0 a 4        | `0`         | Empuje hacia arriba en cada criatura                                                                  |
| `landingSlam.particles`    | no          | nombre de partícula      | ninguno     | Partículas a los pies del jugador, vistas por todos los clientes                                      |
| `landingSlam.sound`        | no          | id de sonido             | ninguno     | Suena una vez a los pies del jugador                                                                  |

Un `bow` es un arco propio. Todas las claves son opcionales, y un arco sin ninguna de ellas es el arco de vanilla.

```json
{
  "type": "bow",
  "durability": 2500,
  "repair": "mypack:tektite_gem_cluster",
  "damage": 1.35,
  "velocity": 1.5,
  "drawTime": 0.3,
  "inaccuracy": 0.5,
  "ammo": ["minecraft:arrow"]
}
```

| Clave        | Obligatorio | Valor                                    | Por defecto      | Qué hace                                                                                                                                                                  |
| ------------ | ----------- | ---------------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `durability` | no          | entero, 0 o más                          | `384`            | Disparos antes de romperse. `0` nunca se desgasta                                                                                                                         |
| `repair`     | no          | id de ítem, o `#` y un nombre de mineral | ninguno          | Lo que lo repara en un yunque. Un nombre de mineral como `#gemRuby` acepta cualquier ítem con ese nombre en el diccionario de minerales                                   |
| `damage`     | no          | decimal, 0 o más                         | `1.0`            | Multiplica el daño base de la flecha. El poder se suma encima, como en vanilla                                                                                            |
| `velocity`   | no          | decimal, 0 o más                         | `1.0`            | Multiplica la velocidad de la flecha. Una flecha más rápida también pega más fuerte, como en vanilla                                                                      |
| `drawTime`   | no          | decimal, 0.05 o más                      | `1.0`            | Escala los 20 ticks que tarda un tensado completo. `0.5` tensa en 10 ticks. La animación de tensado lo sigue, así que los valores `pull` del modelo siguen yendo de 0 a 1 |
| `inaccuracy` | no          | decimal, 0 o más                         | `1.0`            | Cuánto se desvían las flechas. `0` vuela recto                                                                                                                            |
| `ammo`       | no          | lista de ids de ítem                     | cualquier flecha | Solo estos ítems cargan el arco. Uno que no es un ítem de flecha dispara una flecha simple, y se recoge como flecha simple                                                |

Las claves de arco en un ítem de otro tipo se registran y se ignoran. El modelo es tuyo: dale los `pull` y `pulling` habituales, como hace el modelo del arco de vanilla.

### Ítems derivados

*ítems*

`<namespace>/items/*.json`

Un ítem derivado es un ítem propio y real que funciona con el comportamiento de otro ítem. Nombra la base con `item`, igual que una variante de entidad nombra su `entity`, y el archivo recibe una copia de la clase y los campos de ese ítem bajo su propio nombre de registro. El ítem base no cambia. Desde ahí cambias las estadísticas de componentes del ítem con `components`, sus campos con `set`, haces que los métodos devuelvan valores fijos con `returns` y añades el ítem a una colección del mod con `addTo`. Solo funciona con ítems: un ítem de bloque como base se registra en el log y se omite, y no hay bloques derivados. El ítem toma su modelo de `assets/<ns>/models/item/<name>.json`, como cualquier otro ítem.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "components": {
    "minecraft:max_damage": 2000,
    "minecraft:rarity": "epic",
    "minecraft:enchantment_glint_override": true
  },
  "set": {
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true
  }
}
```

| Clave         | Obligatorio | Valor                                     | Por defecto | Qué hace                                                                                                                                                     |
| ------------- | ----------- | ----------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`        | sí          | `<mod>:<item>`                            |             | El ítem a copiar. Debe estar registrado cuando se carga el ítem derivado, así que usa `requires` para un mod que lo proporcione                              |
| `components`  | no          | objeto de nombre de componente a valor    | ninguno     | Cambia las estadísticas de componentes del ítem. Ver `components` más abajo                                                                                  |
| `set`         | no          | objeto de ruta de campo con punto a valor | ninguno     | Escribe campos reales de la copia. Ver `set` más abajo                                                                                                       |
| `returns`     | no          | objeto de nombre de método a constante    | ninguno     | Hace que los métodos de la copia devuelvan una constante. Ver `returns` más abajo                                                                            |
| `calls`       | no          | objeto de nombre de método a script       | ninguno     | Ejecuta un script cuando se llama a un método. Ver `calls` más abajo                                                                                         |
| `addTo`       | no          | `<fully.qualified.Class>.<member>`        | ninguno     | Añade el nuevo ítem a un campo estático de colección de otra clase. Ver `addTo` más abajo                                                                    |
| `name`        | no          | texto                                     | ninguno     | El nombre visible, guardado como el componente `minecraft:item_name` del ítem. Una entrada `returns` para `getName` tiene prioridad sobre él, y el log avisa |
| `creativeTab` | no          | nombre de pestaña                         | ninguno     | La pestaña en la que aparece                                                                                                                                 |
| `requires`    | no          | array de ids de mod                       | ninguno     | Omite el ítem cuando un mod de la lista no está cargado                                                                                                      |
| `inherits`    | no          | el archivo del ítem padre                 | ninguno     | Toma las claves del padre. Un `components`, `set` o `returns` del hijo reemplaza por completo el del padre, no se combina                                    |

Estas claves mantienen su significado habitual en un ítem derivado: `curioSlot` (y `bauble`), `wornEffects`, `wornAttributes`, `weight`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile` y `needs`. Un ítem derivado con `cooldown`, `firework`, `runs`, `script`, `scriptFile` o `needs` las ejecuta con un clic derecho, en el aire o sobre un bloque, tras el uso propio del ítem base, y un script que devuelve `"cancel"` omite el enfriamiento.

Estas claves no hacen nada en un ítem derivado, porque pertenecen a una clase de ítem de RDPL que la copia no tiene. Cada una que esté presente se registra una vez y se ignora: `type`, `variants`, `runs`, `script`, `cooldown`, `rolls`, `rollStore`, `locates`, `locator`, `sleepingBag`, `firework`, `container`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `rocket`, `passesTurn`, `record`, `seasonClock` y `holds`. Su efecto, cuando lo hay, ya está en el ítem base, o lo escribes con `components`, `set` y `returns`.

#### Nombrar campos y métodos

Los campos y métodos se escriben con sus nombres de vanilla: `tier`, `isFoil`, `getEnchantmentValue`. El nombre se busca primero en la clase del ítem base, luego en cada superclase por encima, y se usa la primera coincidencia. En un método, los métodos por defecto de las interfaces se buscan al final.

Un método que existe con varias listas de parámetros debe nombrarse con sus tipos de parámetro entre paréntesis, usando nombres simples de clase y sin espacios: `getName(ItemStack)`, o `name(type,type)` para dos parámetros. Basta con un nombre simple cuando solo un método lo tiene. Si el nombre es ambiguo, el log lista las opciones. Un nombre que no coincide con nada se registra en el log y esa entrada se omite.

Estos nombres antiguos se aceptan como alias, así que un pack escrito para otra versión sigue leyéndose:

| Dónde     | Alias                   | Se lee como                           |
| --------- | ----------------------- | ------------------------------------- |
| `set`     | `toolMaterial`          | `tier`                                |
| `set`     | `enchantability`        | `enchantmentValue`, dentro de un tier |
| `set`     | `maxUses`               | `uses`, dentro de un tier             |
| `set`     | `efficiency`            | `speed`, dentro de un tier            |
| `returns` | `hasEffect`             | `isFoil(ItemStack)`                   |
| `returns` | `getItemEnchantability` | `getEnchantmentValue()`               |
| `returns` | `getContainerItem`      | `getCraftingRemainingItem(ItemStack)` |

#### `components`

En un ítem de 1.21.1 la mayoría de las estadísticas no son campos sino componentes de datos: cuánto daño recibe, su rareza, si brilla, si se puede encantar, qué mina una herramienta. `components` es un objeto de nombre de componente a valor. Cada valor lo lee el códec de ese componente, así que se escribe exactamente como el componente en un comando `/give` o en un ítem de datapack, en JSON. `"minecraft:max_damage": 2000` fija el daño que recibe una herramienta, y `"minecraft:tool": { ... }` escribe un componente de herramienta completo con sus reglas. Los nombres son los nombres de componente registrados, incluidos los de un mod.

Los componentes empiezan como los de la base y cada entrada aquí reemplaza uno. Un valor `null` quita ese componente de la copia, por ejemplo `"minecraft:tool": null` para hacer un pico que no mina más rápido que con la mano desnuda. Un nombre que no es un componente con códec, o un valor que su códec rechaza, se registra en el log con el mensaje propio del códec y esa entrada se omite. Las demás entradas siguen aplicándose.

Las estadísticas de herramienta y armadura se leen en componentes al construir el ítem, así que cambiar el objeto `tier` no las cambia. Escribe `minecraft:max_damage`, `minecraft:tool`, `minecraft:attribute_modifiers` y similares en `components`.

#### `set`

`set` es solo para campos reales: un objeto de rutas de campo con punto a valores. `"tier": ...` escribe el campo `tier` de la copia. `"tier.enchantmentValue": 30` entra en el objeto que guarda `tier` y escribe allí. Los campos estáticos nunca se escriben, porque todos los ítems compartirían el cambio. Todo lo que es un componente va en `components`, no aquí.

| Valor JSON           | Tipo de campo                                          | Notas                                                                                                           |
| -------------------- | ------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------- |
| número               | `int`, `long`, `short`, `byte`, `float`, `double`      | Solo números enteros para los tipos enteros, y el valor debe caber en el tipo                                   |
| `true`, `false`      | `boolean`                                              |                                                                                                                 |
| cadena               | `String`, `char`                                       | Un `char` toma una cadena de un solo carácter                                                                   |
| cadena               | un enum                                                | Un nombre de constante, en mayúsculas o minúsculas                                                              |
| cadena               | un tier                                                | Un nombre de tier vanilla sin dos puntos: `wood`, `stone`, `iron`, `gold`, `diamond` o `netherite`              |
| cadena               | `ResourceLocation`                                     | `mod:name`                                                                                                      |
| cadena               | `Component`                                            | Texto plano, mostrado tal cual                                                                                  |
| cadena               | `ItemStack`                                            | Una pila escrita como lo hacen los archivos del pack en otros lugares. No puede quedar vacía                    |
| cadena               | una entrada de registro como `Item`, `Block`, `Potion` | El nombre de registro. Debe estar registrado. Los campos `Holder<T>` y `Supplier<T>` de estos también funcionan |
| array                | un array, o una `List`, `Set` o `Collection`           | Cada elemento sigue esta tabla. Un campo de colección se reemplaza por completo, nunca se añade                 |
| objeto               | cualquier otro objeto                                  | Un objeto anidado, ver más abajo                                                                                |
| cadena `<ns>:<item>` | cualquier otro objeto                                  | Reutiliza el objeto que ese ítem derivado construyó en la misma ruta, ver más abajo                             |
| cadena `#<ns>:<tag>` | un campo `TagKey`                                      | Un tag del registro del campo, como `#c:ingots/iron` para un tag de ítem                                        |

Los registros que puede nombrar una cadena son ítems, bloques, fluidos, tipos de entidad, efectos de mob, pociones, sonidos, atributos, materiales de armadura, instrumentos, tipos de partícula y encantamientos. Un encantamiento se busca una vez que el mundo está en marcha.

**Objetos anidados.** Un objeto JSON bajo `set` tiene las mismas tres claves que el archivo: `set`, `returns` y `addTo`. Cambia una copia del objeto que guarda el campo, así que el ítem base y todo lo que comparte ese objeto conservan el original. Es copia al escribir: solo se copian los objetos a lo largo de una ruta que escribes, y cualquier otro campo sigue apuntando al mismo objeto que la base.

Un tier se copia como un tier nuevo, conservando el ítem de reparación. Sus campos son `uses`, `speed`, `attackDamageBonus` y `enchantmentValue`. Un campo de tier también acepta un nombre de tier simple, así que `"tier": "netherite"` lo fija sin copiar ninguno. Escribe un tier como objeto solo cuando quieras números nuevos. Cualquier otro enum como objeto anidado se rechaza, igual que un objeto de un paquete `java.`. Los arrays y las colecciones no se recorren: una ruta no puede pasar por ellos, y un campo de colección se reemplaza por completo desde un array JSON.

Un record no se copia como objeto, pero una ruta con punto sí puede pasar por él: el record se reconstruye con el nuevo valor y se vuelve a poner. `"set": { "someRecord.size": 3 }` hace eso. Un nombre que no es uno de los campos del record se registra en el log.

Una cadena `"<ns>:<item>"` en lugar de un objeto reutiliza el objeto de ese ítem derivado en la misma ruta. Dos ítems derivados pueden compartir así un tier, y el que se nombra se construye primero.

#### `returns`

`returns` es un objeto de nombre de método a la constante que el método devuelve ahora. La copia sobrescribe el método y devuelve ese valor. Los números, booleanos y cadenas se escriben directamente. Un `Component` toma texto plano, un enum toma el nombre de su constante, y una pila de ítems o una entrada de registro toma su nombre como cadena. Se buscan después de que todos los ítems se hayan registrado, así que pueden nombrar un ítem que se carga más tarde. Un nombre que sigue sin registrarse al final se registra en el log y el comportamiento base se mantiene.

Un método se rechaza, y la entrada se omite, cuando es estático, final, privado, de paquete fuera del paquete de la base, o no tiene valor de retorno. Una constante del tipo equivocado también se rechaza. Un objeto anidado bajo `returns` funciona solo con métodos sin argumentos: es una copia de lo que devuelve el método, ajustada como un objeto `set` anidado, y la copia es lo que el método devuelve.

#### `calls`

`calls` ejecuta un script cuando el juego llama a un método, en lugar de devolver una constante. Las claves nombran métodos igual que `returns`, con los tipos de parámetro cuando el nombre está sobrecargado. Cada valor es un script escrito como cualquier otro script de RDPL: `script` para código en línea o `scriptFile` para un archivo bajo `scripts/`.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "use": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,BlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| Nombre | Lo que recibe el script                                                                                                                 |
| ------ | --------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | El propio ítem                                                                                                                          |
| `args` | Un array de JavaScript con los argumentos del método, en orden                                                                          |
| `rdpl` | La API de scripts. Su mundo es el que esté entre los argumentos si lo hay; si no, el Overworld, y su jugador es el que esté entre ellos |

El valor con el que termina el script se convierte en el resultado del método, ajustado al tipo de retorno: un número para un tipo numérico, `true` o `false` para un booleano, un objeto de la clase correcta, o un texto para una pila de ítems, un enum o una entrada de registro, igual que las lee `returns`. Un script que termina sin valor (`undefined`), que falla o que devuelve un valor del tipo equivocado deja que el método base se ejecute, y el log lo dice una vez por método. Un método sin valor de retorno está permitido aquí: el script se ejecuta en su lugar, y el método base se ejecuta solo si el script falla.

El script se ejecuta solo en el servidor lógico. Cuando un método se llama en un cliente, se ejecuta el método base. Un método se rechaza, y la entrada se omite, cuando es estático, final, privado o de paquete fuera del paquete de la base. Cuando un método aparece en `returns` y en `calls`, gana `calls` y el log lo dice.

#### `addTo`

`addTo` es `<fully.qualified.Class>.<member>`. El miembro es un campo `Collection` estático, o un getter estático sin argumentos escrito con los paréntesis vacíos, como `com.example.Registry.items()`. Cuando todo está registrado, el nuevo ítem se añade a esa colección si aún no está, y solo si el tipo de elemento de la colección acepta el ítem. Úsalo para un mod que lleva su propia lista de ítems, para que la copia se trate como el original. Dentro de un objeto `set` anidado, la misma clave añade ese objeto, como un tier, a una colección.

#### Lo que una copia no obtiene

Una copia es un objeto aparte con los campos de la base copiados, así que lo siguiente no se traslada:

- Comprobaciones de identidad como `== Items.IRON_PICKAXE`, y comparaciones con `getClass`. El código que prueba el ítem base no reconoce la copia.
- Registros ligados al ítem base: su modelo, su manejador de color, sus etiquetas, sus entradas de JEI y sus recetas. Dale a la copia los suyos.
- Efectos secundarios del constructor, como un registro que hizo el constructor de la base.
- Campos que no se nombran en `set`. Los mutables siguen compartidos con la base, así que una lista o mapa en uno es la misma lista o mapa en el otro.

#### Orden y requires

Un ítem derivado cuya base es otro ítem derivado, o que reutiliza el objeto de otro, se construye después de él. Si los ítems derivados dependen unos de otros en un bucle, todos se registran en el log y se omiten. Un ítem derivado cuyo `requires` no se cumple se salta, así que una base de otro mod necesita el mismo `requires`. Un nombre de ítem que ya está registrado se salta.

Tres cosas dejan fuera el ítem entero: falta la base, la base es un ítem de bloque, o la clase base es final.

#### Ejemplo: una cabeza de taladro personalizada

Immersive Engineering guarda los números de cada cabeza de taladro en un solo objeto, `perms`, que lleva el ítem de la cabeza. Un ítem derivado copia ese objeto antes de escribir en él, así que una cabeza propia no necesita código ni script. Copia la cabeza de acero de IE y ajusta los números que quieras. El taladro acepta cualquier ítem que sea una cabeza de taladro, así que la nueva cabeza entra en un taladro como las cabezas de IE.

`data/mypack/items/drillhead_tungsten.json`

```json
{
  "item": "immersiveengineering:drillhead_steel",
  "requires": ["immersiveengineering"],
  "name": "Tungsten Drill Head",
  "set": {
    "perms.drillSize": 5,
    "perms.drillDepth": 2,
    "perms.drillSpeed": 14.0,
    "perms.drillAttack": 9.0,
    "perms.maxDamage": 20000,
    "perms.texture": "mypack:item/drill_tungsten",
    "perms.repairMaterial": "#c:ingots/iron",
    "perms.drillLevel": "netherite"
  }
}
```

El pack necesita dos archivos de textura además del archivo del ítem. Ambos recolorean una textura de IE, así que el pack no incluye ningún PNG.

`assets/mypack/textures/item/drillhead_tungsten.png.json` es el icono de la cabeza. El ítem toma su modelo de esta textura, como cualquier ítem del pack.

```json
{
  "extends": "immersiveengineering:textures/item/drillhead_steel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

`assets/mypack/textures/item/drill_tungsten.png.json` es la textura que el taladro dibuja sobre su cabeza.

```json
{
  "extends": "immersiveengineering:textures/item/drill_diesel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

Qué hace cada entrada:

| Entrada                | Qué cambia                                                                                                     |
| ---------------------- | -------------------------------------------------------------------------------------------------------------- |
| `perms.drillSize`      | El ancho y el alto del área que rompe el taladro, en bloques                                                   |
| `perms.drillDepth`     | Cuántos bloques de profundidad rompe                                                                           |
| `perms.drillSpeed`     | La velocidad de minado                                                                                         |
| `perms.drillAttack`    | El daño de ataque                                                                                              |
| `perms.maxDamage`      | Cuánto desgaste aguanta la cabeza antes de romperse                                                            |
| `perms.texture`        | La textura que dibuja el taladro para esta cabeza: un `mod:ruta` bajo `textures/`, sin la carpeta ni el `.png` |
| `perms.repairMaterial` | Los ítems que reparan la cabeza. Una cadena que empieza por `#` es un tag de ítem                              |
| `perms.drillLevel`     | El nivel de minado, un nombre de tier vanilla: `wood`, `stone`, `iron`, `gold`, `diamond` o `netherite`        |

`perms` es un campo del ítem de la cabeza, así que `set` entra en él y lo copia primero. La cabeza de acero de IE conserva sus propios números.

La descripción de la cabeza muestra 5x5x2, Netherite, velocidad 14, ataque 9 y 20000 de durabilidad, y el taladro dibuja la nueva textura. Para cambiar el nivel en sí, escribe el nombre del tier a secas. Un objeto bajo `perms.drillLevel` hace una copia del tier con tus números, y la descripción sigue mostrando el nombre del tier de origen, como Diamond.

Date la cabeza y un taladro que la contenga:

```
/give @s mypack:drillhead_tungsten
/give @s immersiveengineering:drill[immersiveengineering:items=[{slot:0,item:{id:"mypack:drillhead_tungsten",count:1}}]]
```

Una copia no hereda ninguna receta de IE para la cabeza de acero, así que dale a la nueva cabeza una receta propia.

#### Bloques derivados

`<namespace>/blocks/*.json`

Un bloque derivado es un bloque propio y real que funciona con el comportamiento de otro bloque. Funciona como un ítem derivado, con `block` en lugar de `item`: el archivo recibe una copia de la clase y los campos del bloque base bajo su propio nombre de registro, y el bloque base no cambia. Un archivo en `blocks/` con una clave `block` se lee como bloque derivado. La copia tiene sus propios estados de bloque, con las mismas propiedades y el mismo estado por defecto que la base, y su propio nombre de tabla de botín salvo que la base nombre uno, además del blockstate generado, el modelo del ítem y la tabla de botín, para que el bloque se dibuje como su base y se suelte a sí mismo.

```json
{
  "block": "minecraft:stone",
  "set": { "properties.destroyTime": 12.0, "explosionResistance": 60.0 }
}
```

| Clave         | Obligatorio | Valor                                     | Por defecto | Qué hace                                                                                                                                                                                                      |
| ------------- | ----------- | ----------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | sí          | `<mod>:<block>`                           |             | El bloque a copiar. Debe estar registrado cuando se carga el bloque derivado, así que usa `requires` para un mod que lo proporcione                                                                           |
| `set`         | no          | objeto de ruta de campo con punto a valor | ninguno     | Escribe campos de la copia, escrito como `set` en un ítem derivado. Se aplica antes de construir los estados de bloque                                                                                        |
| `returns`     | no          | objeto de nombre de método a constante    | ninguno     | Hace que los métodos de la copia devuelvan una constante, escrito como `returns` en un ítem derivado                                                                                                          |
| `calls`       | no          | objeto de nombre de método a script       | ninguno     | Ejecuta un script cuando el juego llama a un método de la copia, escrito como `calls` en un ítem derivado, por ejemplo `useWithoutItem`. Un script que no devuelve nada deja en marcha el comportamiento base |
| `name`        | no          | texto                                     | ninguno     | El nombre visible del bloque y de su ítem. Una entrada `getName` en `returns` tiene prioridad para el bloque                                                                                                  |
| `creativeTab` | no          | nombre de pestaña                         | ninguno     | La pestaña creativa que lista el ítem del bloque                                                                                                                                                              |
| `addTo`       | no          | `<fully.qualified.Class>.<member>`        | ninguno     | Añade el nuevo bloque a un campo estático de colección de otra clase, escrito como `addTo` en un ítem derivado                                                                                                |
| `requires`    | no          | array de ids de mod                       | ninguno     | Omite el bloque cuando un mod de la lista no está cargado                                                                                                                                                     |
| `inherits`    | no          | el archivo del bloque padre               | ninguno     | Toma las claves del padre. Un `set` del hijo reemplaza por completo el del padre, no se combina                                                                                                               |

Los nombres de campos y métodos, los objetos anidados y las reglas de lo que una copia no obtiene son los de un ítem derivado de arriba. Un nombre de bloque que ya está registrado se omite. Para un bloque derivado, las líneas del log de más abajo que dicen `Derived item {}` dicen `Derived block {}`.

Una copia de un bloque `container` o de detector de un pack se comporta como su base, pero los enlaces de contenedor no se trasladan: se quedan con la base. Una copia de detector dispara el nombre de detector de la base. El registro avisa de ambas cosas.

#### Mensajes del log

`{}` representa un nombre o valor que el log completa.

| Mensaje                                                                                                                   | Qué significa                                                                                        |
| ------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` falta o no es un nombre de ítem                                                               |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set`, `returns`, `calls` o `components` no es un objeto                                             |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | Una clave de la lista de arriba está en un ítem derivado                                             |
| `An item named {} is already registered, skipping the pack definition`                                                    | El nombre de registro ya está ocupado                                                                |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | El ítem base no existe, añade `requires` para su mod                                                 |
| `Derived item {} is based on {}, a block item, and derived blocks are not supported, leaving it out`                      | La base es un ítem de bloque                                                                         |
| `A block named {} is already registered, skipping the pack definition`                                                    | El nombre de registro de un bloque derivado ya está tomado                                           |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | El nombre de registro del ítem del bloque ya está tomado, así que el bloque no tiene ítem propio     |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | El bloque base no tiene ítem de bloque que copiar, así que el bloque derivado no tiene ninguno       |
| `Derived block {} could not make its item, leaving it out`                                                                | Un error detuvo el ítem del bloque, la traza de la pila sigue                                        |
| `Derived block {} found no blockstate of {} to copy, so it draws as the missing model`                                    | No se pudo leer el archivo de blockstate del bloque base, así que se dibuja como el modelo que falta |
| `Registered {} derived block(s) from packs`                                                                               | La línea de resumen, con el número de bloques derivados creados                                      |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | La clase base es final                                                                               |
| `Could not make a class for derived item {}`                                                                              | La clase de la copia no se pudo definir, la traza sigue                                              |
| `Derived item {} could not be made, leaving it out`                                                                       | Otro error detuvo el ítem, la traza sigue                                                            |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | Un bucle a través de bases u objetos reutilizados, se omite cada ítem del bucle                      |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name` y una entrada `getName` en `returns` están ambos definidos                                    |
| `Derived item {} could not take its components, the base components stay: {}`                                             | Aplicar los `components` del ítem falló, la causa sigue                                              |
| `Derived item {} sets the component {}, which is no component with a codec, leaving it out`                               | Un nombre en `components` no es un componente registrado, o el componente no tiene códec             |
| `Derived item {} sets the component {} to {}, which is {}, leaving it out`                                                | El códec del componente rechazó el valor, sigue su propio mensaje                                    |
| `{} has no field named {}`                                                                                                | Una ruta en `set` no nombra ningún campo                                                             |
| `{} has no method named {}`                                                                                               | Un nombre en `returns` o `calls` no coincide con ningún método                                       |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | Un método sobrecargado necesita `name(type,type)`                                                    |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | Dos claves de `returns` nombran el mismo método                                                      |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | El método se rechaza: es estático, final, privado, de paquete, o no devuelve nada                    |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | La constante es del tipo equivocado para el método                                                   |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | Una pila o entrada de registro en `returns` nombra algo que nunca se registró                        |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | Un objeto anidado en un método con parámetros                                                        |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | No hay objeto origen del que copiar                                                                  |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | El método devolvió null en la base                                                                   |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | El método se rechaza: es estático, final, privado o de paquete fuera del paquete de la base          |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | El valor de `calls` no es un objeto con un solo `script` o `scriptFile`                              |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | Un método aparece en `returns` y en `calls`, y solo se ejecuta el script                             |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | Dos claves de `calls` nombran el mismo método                                                        |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | El script no compiló o lanzó un error, se registra una vez por método                                |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | El valor no se puede convertir al tipo de retorno del método, se registra una vez por método         |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | Fallo al llamar al método en la base                                                                 |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | Fallo al escribir un campo, la causa sigue                                                           |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | Una ruta pasa por un campo que es null                                                               |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | La ruta termina en un campo estático                                                                 |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | Un objeto anidado en un campo que es null                                                            |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | El valor no encaja con el tipo del campo, ver la tabla de valores                                    |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | Un objeto reutilizado no existe en esa ruta                                                          |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | Una ruta u objeto anidado entra en un array o colección                                              |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | Un enum, un record como objeto anidado, o un objeto `java.`                                          |
| `Derived item {} sets {}, but there is no field named {} there, leaving it out`                                           | Una ruta a través de un record nombra un campo que el record no tiene                                |
| `Derived item {} sets {}, but paths do not go through {}, leaving it out`                                                 | Una ruta entra en un campo de record que no contiene un record                                       |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | Un objeto anidado tiene una clave distinta de `set`, `returns` y `addTo`                             |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | Un `set` o `returns` anidado no es un objeto                                                         |
| `Could not make a material named {} for derived item {}`                                                                  | La copia del tier falló                                                                              |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` no tiene clase ni miembro                                                                    |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | No se encontró el miembro                                                                            |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | El miembro no es una colección                                                                       |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | El tipo de elemento de la colección no acepta el ítem                                                |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` falló, por ejemplo porque la clase no existe                                                 |
| `{} sets {} to {}, which is not a tag of a known registry, leaving it out`                                                | Una cadena `#` en un campo de tag no nombra ningún tag que el registro pueda construir               |
| `Registered {} derived item(s) from packs`                                                                                | La línea de resumen, con la cuenta de ítems creados                                                  |

[Contenido](../../HOWTO.md#español) · [← Anterior](02-how-packs-work.md) · [Siguiente →](03-blocks-and-items-2.md)
