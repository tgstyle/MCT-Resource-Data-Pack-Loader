[Contenido](../../HOWTO.md#español) · [← Anterior](02-how-packs-work.md) · [Siguiente →](03-blocks-and-items-2.md)

# Bloques e ítems

## Bloques

*bloques e ítems*

`<namespace>/blocks/*.json`

La ruta del archivo es el nombre de registro del bloque, así que `mypack/blocks/ruby_ore.json` registra `mypack:ruby_ore`. Las claves dentro de `variants` nombran los valores de metadatos de ese único bloque; no son bloques por sí mismos.

Todas las claves, mostradas de una vez. Un archivo real escribe solo las que necesita. Una clave marcada para un tipo solo la lee ese tipo.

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
  "enchantPower": 0.0,
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
  "modelMeta": 0,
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
  "growth": { "stages": 8 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": 12 },
  "needsOxygen": true,
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note.bell", "resonateSound": "minecraft:block.note.chime" },
  "contactDamage": { "amount": 1.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [ { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 } ],
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "meta": 0,
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "oreDict": ["oreRuby"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "meta": 1,
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3,
      "contactDamage": { "amount": 0 }
    }
  }
}
```

### Tipos

*bloques*

| Tipo         | Qué obtienes                                                                                                                                                                                                                                                             |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `basic`      | Un bloque simple. Se usa cuando falta `type`                                                                                                                                                                                                                             |
| `ore`        | Suelta algo distinto de sí mismo, con fortuna y toque de seda                                                                                                                                                                                                            |
| `falling`    | Cae como la arena o la grava                                                                                                                                                                                                                                             |
| `slab`       | Inferior, superior y doble, y dos de ellos se fusionan en la mano                                                                                                                                                                                                        |
| `stairs`     | Esquinas y pendientes resueltas por ti                                                                                                                                                                                                                                   |
| `fence`      | Se conecta con sus vecinos y con las vallas de otros mods                                                                                                                                                                                                                |
| `pane`       | Se conecta como los paneles de cristal                                                                                                                                                                                                                                   |
| `wall`       | Se conecta como los muros de adoquín, con la forma de poste                                                                                                                                                                                                              |
| `door`       | De dos bloques de alto, se abre a mano y responde a la redstone. Usa una sola variante, ya que el resto de los metadatos llevan la bisagra, la orientación y si está abierta                                                                                             |
| `trapdoor`   | Una trampilla abatible en la parte superior o inferior de un bloque, abierta a mano o con redstone. Una sola variante, los metadatos llevan la orientación, la mitad y si está abierta                                                                                   |
| `fence_gate` | Una puerta de valla en una línea de vallas, abierta a mano o con redstone, y rebajada donde se une a un muro. Una sola variante                                                                                                                                          |
| `banner`     | Un estandarte sobre un poste o contra una pared, con dieciséis rotaciones de pie, que lleva tu propio diseño. Registra un segundo bloque llamado `<name>_wall` para el colgado                                                                                           |
| `ladder`     | Se puede trepar, colocado contra una pared                                                                                                                                                                                                                               |
| `torch`      | Colocación en pared y en suelo, con una partícula                                                                                                                                                                                                                        |
| `portway`    | Se añade a la lista de paradas de quien lo usa y abre un menú para viajar a cualquiera de ellas, también entre dimensiones. Su entidad de bloque guarda solo un nombre                                                                                                   |
| `bell`       | Una campana como la que tienen las aldeas desde 1.14: suena al usarla por un lado, con redstone o cuando la golpea un proyectil, se balancea en su marco y hace brillar a los saqueadores cercanos. Una sola variante, los metadatos llevan la orientación y cómo cuelga |
| `log`        | Gira hacia la cara contra la que lo colocas, y se registra como `logWood` en el diccionario de minerales para que la tala de árboles y Blast Plaster lo traten como tronco                                                                                               |
| `pillar`     | Gira hacia la cara contra la que lo colocas, igual que `log`, pero no se registra en el diccionario de minerales, así que la tala de árboles y Blast Plaster lo ignoran                                                                                                  |
| `carpet`     | Una capa fina de una dieciseisava parte de bloque, como la alfombra de vanilla. No se puede colocar sobre aire, y se rompe y suelta su objeto cuando desaparece el bloque de debajo                                                                                      |
| `leaves`     | Se descompone, se cizalla, se tiñe y suelta un brote, y se registra como `treeLeaves` en el diccionario de minerales                                                                                                                                                     |
| `sapling`    | Crece hasta convertirse en un árbol o en una de tus estructuras                                                                                                                                                                                                          |
| `crop`       | Crece por etapas, suelta una semilla y un ítem de cosecha; con `tall`, de varios bloques de alto                                                                                                                                                                         |
| `flower`     | Una planta de un solo bloque que se sostiene sobre tierra; con `tall`, de varios bloques de alto, colocada entera                                                                                                                                                        |
| `cane`       | Crece hacia arriba en una columna, como las cañas o el cactus                                                                                                                                                                                                            |
| `vine`       | Trepa y cuelga de los lados de los bloques                                                                                                                                                                                                                               |
| `portal`     | Envía a lo que entre a otra dimensión                                                                                                                                                                                                                                    |
| `container`  | Guarda un inventario que un jugador puede abrir, de cualquier tamaño, y puede llenarse solo desde una tabla de botín la primera vez que se abre. Se dibuja como un bloque normal o como un cofre, según lo que pida el pack                                              |

### Claves de archivo

*bloques*

| Clave                        | Obligatorio                               | Valor                                                                | Por defecto                                                                                                     | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ---------------------------- | ----------------------------------------- | -------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                   | sí, salvo que `compressable` indique `of` | objeto de nombre de variante a variante                              |                                                                                                                 | Una entrada por cada valor de metadatos. La clave nombra ese valor en el blockstate, la ruta del modelo y la clave de idioma. El nombre de registro sale de la propia ruta del archivo                                                                                                                                                                                                                                                                                                                                          |
| `type`                       | no                                        | uno de los tipos anteriores                                          | `basic`                                                                                                         | Qué forma adopta el bloque                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `material`                   | no                                        | uno de los [materiales de bloque](11-reference.md#listas-de-valores) | `rock`; `banner`: `wood`                                                                                        | Comportamiento al minar, pistones, fuego y líquidos                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `soundType`                  | no                                        | uno de los [tipos de sonido](11-reference.md#listas-de-valores)      | `stone`; `wood` para un `log`, `plant` para `leaves` y un `crop`, el del `modelBlock` para `stairs` y un `wall` | Pasos, rotura y colocación                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `mapColor`                   | no                                        | uno de los [colores de mapa](11-reference.md#listas-de-valores)      | el del material                                                                                                 | Cómo se ve en un mapa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `harvestTool`                | no                                        | `pickaxe`, `axe`, `shovel`                                           | `pickaxe`                                                                                                       | Qué herramienta lo recolecta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `harvestToolLevel`           | no                                        | entero, 0 o más                                                      | `0`                                                                                                             | 0 madera, 1 piedra, 2 hierro, 3 diamante, y más para herramientas de un material con un `harvestLevel` mayor                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `silkHarvest`                | no                                        | booleano                                                             | `true`                                                                                                          | `true`: el toque de seda devuelve el propio bloque. `false`: no lo devuelve                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `opensWith`                  | no                                        | id de ítem                                                           | ninguno                                                                                                         | Convierte el bloque en una caja con cerradura: al romperlo suelta el propio bloque, y al hacer clic derecho con el ítem nombrado se consume uno, suena el sonido de rotura del bloque, se entrega la lista `drops` de la variante y se elimina el bloque. Cualquier otro clic muestra en la barra de acción la línea `tile.<pack>:<block>.<variant>.locked` de los archivos de idioma                                                                                                                                           |
| `openSound`                  | no                                        | nombre de sonido                                                     | el sonido de rotura                                                                                             | Lo que reproduce una caja con cerradura al abrirse en lugar de su sonido de rotura                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `expDrop`                    | no                                        | objeto con `min` y `max`                                             | ninguno                                                                                                         | Experiencia soltada al romperlo sin toque de seda                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `creativeTab`                | no                                        | nombre de pestaña                                                    | ninguno                                                                                                         | La pestaña en la que aparece                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `renderLayer`                | no                                        | `solid`, `cutout`, `cutout_mipped`, `translucent`                    | según el tipo                                                                                                   | Cómo se dibuja. Por defecto, `cutout_mipped` para `pane` y para `leaves`, `cutout` para `sapling`, `flower`, `cane`, `vine`, `ladder`, `torch`, `door`, `trapdoor` y `bell`, `translucent` para `portal` y `solid` para el resto (o `cutout` si `opaque` es false). También se aplica a un modelo que aportes tú; un valor que indiques tiene prioridad                                                                                                                                                                         |
| `opaque`                     | no                                        | booleano                                                             | `true`                                                                                                          | `true`: bloquea por completo la vista y la luz. `false`: la vista y la luz lo atraviesan; en `sapling`, `flower`, `crop`, `cane` y `vine` el valor por defecto es `false`                                                                                                                                                                                                                                                                                                                                                       |
| `fullCube`                   | no                                        | booleano                                                             | igual que `opaque`                                                                                              | `true`: llena todo su espacio. `false`: no lo llena                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `lightOpacity`               | no                                        | 0 a 255                                                              | `255` si es opaco, si no `0`                                                                                    | Cuánta luz absorbe                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `slipperiness`               | no                                        | decimal                                                              | `0.6`                                                                                                           | El hielo es `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `flammability`               | no                                        | entero                                                               | `0`                                                                                                             | Con qué facilidad lo consume el fuego                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `fireSpread`                 | no                                        | entero                                                               | `0`                                                                                                             | Con qué facilidad se propaga el fuego desde él                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `enchantPower`               | no                                        | número, de 0 a 15                                                    | `0`                                                                                                             | Cuánto suma este bloque a la potencia de una mesa de encantamientos cuando está en el anillo alrededor de la mesa, como lo hacen las estanterías. Una estantería vale `1`; la mesa lee como máximo 15 de potencia en total                                                                                                                                                                                                                                                                                                      |
| `explosionResistanceDivisor` | no                                        | decimal                                                              | `1.0`                                                                                                           | Divide la `resistance` de cada variante frente a las explosiones                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `modelBlock`                 | no                                        | nombre de bloque                                                     | `minecraft:stone`                                                                                               | Bloque cuyo modelo se toma prestado cuando el tuyo no tiene ninguno                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `modelMeta`                  | no                                        | entero                                                               | `0`                                                                                                             | Qué variante de ese modelo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `itemModel`                  | no                                        | `state`, `item`                                                      | `state`                                                                                                         | `state` sigue el blockstate, `item` busca su propio archivo                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `tint`                       | no                                        | `biome`, `none` o un color hexadecimal                               | ninguno                                                                                                         | Necesita un `tintindex` en el modelo para verse                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `plantTypes`                 | no                                        | lista de [tipos de planta](11-reference.md#listas-de-valores)        | ninguno                                                                                                         | Qué se puede plantar sobre él                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `behavesAs`                  | no                                        | lista de `till`, `path`, `bush`, `animals`                           | ninguno                                                                                                         | Comportamientos de vanilla que adopta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `blocksSpawns`               | no                                        | objeto con `radius`, `mobs`, `entities`                              | ninguno                                                                                                         | Se detienen las apariciones naturales de mobs dentro de `radius` de este bloque. Ver [Escudos de aparición y clima](#escudos-de-aparición-y-clima)                                                                                                                                                                                                                                                                                                                                                                              |
| `blocksWeather`              | no                                        | objeto con `radius`                                                  | ninguno                                                                                                         | La lluvia y la nieve se detienen en las columnas dentro de `radius` de este bloque. Ver [Escudos de aparición y clima](#escudos-de-aparición-y-clima)                                                                                                                                                                                                                                                                                                                                                                           |
| `bounds`                     | no                                        | lista de seis números, 0 a 1                                         | bloque completo                                                                                                 | El contorno al que apuntas, como `[x1, y1, z1, x2, y2, z2]`, y también la caja de colisión salvo que `collision` fije la suya                                                                                                                                                                                                                                                                                                                                                                                                   |
| `collision`                  | no                                        | `false`, o una lista de seis números, 0 a 1                          | la del propio bloque                                                                                            | Con lo que chocan y sobre lo que se paran las entidades, como `[x1, y1, z1, x2, y2, z2]`. `false`: la atraviesan sin más. Una caja o un valor no válidos se registran y se ignoran                                                                                                                                                                                                                                                                                                                                              |
| `speedFactor`                | no                                        | número, 0 o más                                                      | `1`                                                                                                             | Cada tick que una entidad pasa sobre el bloque, su velocidad se multiplica por este valor. Por debajo de `1` la frena, por encima la acelera                                                                                                                                                                                                                                                                                                                                                                                    |
| `jumpFactor`                 | no                                        | número, 0 o más                                                      | `1`                                                                                                             | Multiplica el salto de un mob o jugador que salta desde el bloque. `0` impide saltar. Los slimes y los caballos montados lo ignoran                                                                                                                                                                                                                                                                                                                                                                                             |
| `requires`                   | no                                        | lista de ids de mods o espacios de nombres de packs                  | ninguno                                                                                                         | El archivo se omite salvo que estén presentes todos                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `particle`                   | solo antorcha                             | `none`, `flame`, `colored`                                           | `flame`                                                                                                         | La partícula sobre una antorcha; para partículas en cualquier bloque, consulta `particles`                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `particleColor`              | solo torch                                | color hexadecimal                                                    | `FFFFFF`                                                                                                        | Se usa cuando `particle` es `colored`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `smoke`                      | solo torch                                | booleano                                                             | `true`                                                                                                          | `true`: echa humo. `false`: no echa humo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `contactDamage`              | no                                        | objeto                                                               | ninguno                                                                                                         | Daña a lo que está sobre el bloque. Consulta [Daño por contacto y partículas](#daño-por-contacto-y-partículas)                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `particles`                  | no                                        | lista de objetos                                                     | ninguno                                                                                                         | Partículas que el bloque emite por sí mismo, de cualquier tipo. Consulta [Daño por contacto y partículas](#daño-por-contacto-y-partículas)                                                                                                                                                                                                                                                                                                                                                                                      |
| `randomTick`                 | no                                        | objeto                                                               | ninguno                                                                                                         | El bloque se convierte en otro en su propio tick aleatorio. `becomes` es el estado de bloque en el que se convierte (obligatorio), `chance` la probabilidad por tick aleatorio (`0` a `1`, por defecto `1`) y `sound` un sonido que suena en el bloque al cambiar (por defecto ninguno). El `randomTickSpeed` del mundo debe estar por encima de 0. Vale para bloques simples y los tipos basados en ellos, no para plantas, fluidos ni otros tipos con tick propio. Un bloque con `spreadsOnto` sigue extendiéndose como antes |
| `detector`                   | no                                        | nombre, como `gate_sensor`                                           | ninguno                                                                                                         | Hace que el bloque informe de los cambios de redstone. Recibe un estado de bloque `powered`, que se activa y se desactiva a medida que la energía de redstone llega y se va, y dispara un evento `detector_change`. Solo funciona en bloques `basic`, `ore` y `container`, con como mucho 8 variantes (meta 0 a 7). Si no, RDPL registra un error e ignora `detector`, y conserva las variantes                                                                                                                                 |
| `detectorOnPlace`            | no                                        | booleano                                                             | `false`                                                                                                         | Solo con `detector`. `true`: colocar el bloque también dispara `detector_change`, tenga o no energía. `false`: dispara solo cuando su energía cambia después                                                                                                                                                                                                                                                                                                                                                                    |
| `leafSapling`                | solo leaves                               | nombre de bloque                                                     | ninguno                                                                                                         | El brote que sueltan                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `leafSaplingChance`          | solo leaves                               | entero                                                               | `5`                                                                                                             | Probabilidad en porcentaje, de 0 a 100, de que una hoja rota suelte el brote. Cuanto más alta, más a menudo lo suelta, y cada nivel de fortuna suma 2                                                                                                                                                                                                                                                                                                                                                                           |
| `seed`                       | solo crop                                 | nombre de ítem                                                       | `minecraft:wheat_seeds`                                                                                         | El ítem que lo planta y lo que suelta un cultivo sin madurar                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `produce`                    | solo crop                                 | nombre de ítem                                                       | `minecraft:wheat`                                                                                               | Lo que da la cosecha                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `maxAge`                     | solo crop                                 | entero                                                               | `7`                                                                                                             | Cuántas etapas de crecimiento                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `growth`                     | solo plants                               | objeto                                                               | ninguno                                                                                                         | Consulta [Crecimiento](#crecimiento)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `tall`                       | crop, flower                              | objeto                                                               | ninguno                                                                                                         | Varios bloques de alto. Consulta [Plantas altas](#plantas-altas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `sapling`                    | solo sapling                              | objeto                                                               | ninguno                                                                                                         | Consulta [Brotes](#brotes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `needsOxygen`                | crop, flower, sapling, leaves             | booleano                                                             | `true`                                                                                                          | `true`: con GalaxySpace, un `crop`, `flower`, `sapling` o `leaves` se marchita donde no hay oxígeno. `false`: no se marchita por falta de oxígeno. Consulta [Oxígeno](#oxígeno)                                                                                                                                                                                                                                                                                                                                                 |
| `portal`                     | solo portal                               | objeto                                                               | ninguno                                                                                                         | Consulta [Portales y puertas](06-the-world-2.md#portales-y-puertas)                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `container`                  | solo container                            | objeto                                                               | ninguno                                                                                                         | Consulta [Contenedores](#contenedores)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `portway`                    | solo portway                              | objeto                                                               | ninguno                                                                                                         | Consulta [Pasajes](#pasajes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `bell`                       | solo bell                                 | objeto                                                               | ninguno                                                                                                         | Consulta [Campanas](#campanas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `tagged`                     | no                                        | `true` o `false`                                                     | `true`                                                                                                          | Solo para `log`: `false` deja el bloque fuera del nombre `logWood` del diccionario de minerales, que es lo que hace `pillar`                                                                                                                                                                                                                                                                                                                                                                                                    |
| `weight`                     | no                                        | número desde 0                                                       | ninguno                                                                                                         | Peso llevado del ítem del bloque, en la unidad de los archivos de pesos. Gana a cada entrada de los archivos de pesos. Consulta [Pesos de ítems](04-crafting-loot-and-trade.md#pesos-de-ítems)                                                                                                                                                                                                                                                                                                                                  |

Un bloque con `detector` informa de los cambios de redstone a los scripts, mediante un [evento `detector_change`](09-control-1.md#eventos-de-script). Su estado `powered` se guarda con el mundo, así que un reinicio no pierde nada. Ambos estados se dibujan con la variante que el archivo de blockstate ya nombra, y el modelo es el mismo para cada uno, así que el blockstate no necesita variantes `powered`. Un detector colocado junto a energía lo registra como activado sin disparar el evento, salvo que `detectorOnPlace` sea `true`. Añadir `detector` a bloques ya colocados los carga desactivados, y informan en su próxima actualización de vecinos. Quitar `detector` de un paquete mientras un detector está activado carga ese bloque como una variante de marcador sin nombre, así que desactiva los detectores antes de quitar la clave.

### Daño por contacto y partículas

*bloques*

```json
{
  "type": "basic",
  "material": "rock",
  "contactDamage": { "amount": 2.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [
    { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 },
    { "type": "smoke", "chance": 0.1, "count": 1, "spread": 0.4 }
  ],
  "variants": {
    "ember": { "meta": 0 },
    "cinder": { "meta": 1, "contactDamage": { "amount": 0 }, "particles": [] }
  }
}
```

Cualquier tipo de bloque admite ambas claves, salvo los fluidos (usa sus claves `creatures`). `contactDamage` daña a las criaturas vivas que están de pie sobre el bloque, como hace el magma de vanilla: cada `every` ticks, cada una recibe `amount` de `damageType`. Un jugador agachado también recibe daño salvo que `sneakSafe` sea `true`, que es como se comporta el magma. Los ítems y otras entidades que no son seres vivos no reciben daño. `particles` dibuja cada entrada en todos los clientes cercanos al bloque, unas cuantas veces por segundo: con el `chance` indicado, `count` partículas de `type` aparecen en un punto al azar a menos de `spread` bloques del centro del bloque, sobre su cara superior. El `contactDamage` o `particles` propio de una variante sustituye al del archivo. Las capas comprimidas no copian ninguno de los dos.

| Clave                           | Obligatorio | Valores                  | Por defecto | Significado                                                                                                                |
| ------------------------------- | ----------- | ------------------------ | ----------- | -------------------------------------------------------------------------------------------------------------------------- |
| `contactDamage.amount`          | no          | decimal, 0 a 1000        | `1.0`       | Daño por golpe; `0` significa ninguno                                                                                      |
| `contactDamage.damageType`      | no          | texto                    | `hot_floor` | Fuente del daño: `hot_floor`, `in_fire`, `on_fire`, `lava`, `drown`, `magic`, `wither`, `generic`, o un nombre propio      |
| `contactDamage.every`           | no          | entero de ticks, 1 o más | `20`        | Ticks entre golpes                                                                                                         |
| `contactDamage.skipsFireImmune` | no          | `true` o `false`         | `true`      | `true`: las criaturas inmunes al fuego no reciben daño                                                                     |
| `contactDamage.sneakSafe`       | no          | `true` o `false`         | `false`     | `true`: un jugador agachado no recibe daño                                                                                 |
| `particles[].type`              | sí          | nombre de partícula      |             | La partícula, por los nombres que admite la clave `particle` de un estilo de corazón; una que necesita argumentos se omite |
| `particles[].chance`            | no          | decimal, 0 a 1           | `0.2`       | Probabilidad de una emisión cada vez que el juego anima el bloque                                                          |
| `particles[].count`             | no          | entero, 1 a 16           | `1`         | Partículas por emisión                                                                                                     |
| `particles[].spread`            | no          | decimal, 0 a 4           | `0.5`       | A qué distancia del centro, y a qué altura sobre la cara superior, aparecen                                                |

### Capas comprimidas

*bloques*

`compressable` apila capas sobre la variante con el valor de metadatos más bajo de un archivo de bloque. Esa variante es la capa 0, y cada archivo solo produce un conjunto de capas. Las capas 1 a 16 toman los metadatos 0 a 15 de `<name>_compressed`, y las capas 17 a 20 toman metadatos de `<name>_compressed_2`. La dureza y la resistencia crecen con cada capa, cada capa se suelta a sí misma, y la herramienta y el sonido vienen de la base.

Cada capa recibe además un nombre del diccionario de minerales, `compressed<Name><n>x`, y una textura más oscura que la de la capa inferior, con un marco que crece. Una base que arde da a cada capa diez veces el tiempo de combustión de la capa de abajo.

Un bloque `container` o un bloque con `detector` no puede ser la base, ya que las capas son bloques simples sin ninguno de los dos. RDPL registra un error y no crea capas para él.

Un archivo sin bloque propio puede comprimir un objeto en su lugar, con `item`. La capa 0 es entonces un bloque que RDPL crea: nueve objetos se combinan para formarlo, y de él salen otra vez nueve. Toma los metadatos 0 de `<name>_compressed`, así que ese bloque contiene las capas 0 a 15 y `<name>_compressed_2` el resto. Su textura es la del propio objeto sobre un fondo del color del objeto, oscurecida. Como en Additional Compression, la capa 0 tiene dureza 6 y diez veces el tiempo de combustión de un objeto, y los nombres del diccionario de minerales empiezan en `compressed<Name>1x` para la capa 0, así que un archivo con el nombre del objeto recibe los mismos nombres que usa Additional Compression.

Para dibujar las capas tú mismo, incluye un PNG donde RDPL dibujaría uno: `assets/<namespace>/textures/blocks/<name>_compressed_<n>.png`, donde `<namespace>` es el espacio de nombres del archivo y `<n>` es el número de capa. RDPL dibuja solo las capas que tus packs no incluyen, así que puedes reemplazar una capa o todas. Para mantener el oscurecimiento y el marco de RDPL pero partir de otra imagen, da al archivo una `texture` en su lugar, y cada capa se construye a partir de ella.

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
    "slate": { "meta": 0 }
  },
  "compressable": { "layers": 9 }
}
```

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 3, "weight": "scaled" }
}
```

| Clave     | Obligatorio                  | Valor                            | Por defecto       | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                   |
| --------- | ---------------------------- | -------------------------------- | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | sí, opcional con `item`      | 1 a 20                           |                   | Cuántas capas construir sobre la capa 0. Con `item`, si se omite, queda solo el Bloque de X. Si se reduce después, los bloques colocados se conservan; sus metadatos bajan a la capa más alta que quede                                                                                                                                                                                                    |
| `of`      | solo sin `variants` y `item` | `id` o `id:meta`, meta 0 a 15    | ninguno           | El bloque que se comprime en un archivo sin `variants`: un bloque de otro mod, uno de vanilla o uno que define un pack                                                                                                                                                                                                                                                                                     |
| `item`    | solo sin `variants` y `of`   | `id` o `id:meta`, meta 0 a 32766 | ninguno           | El objeto que se comprime en un archivo sin `variants`: un objeto de otro mod o de vanilla. La capa 0, el Bloque de X, es un bloque sencillo que RDPL crea con nueve de ellos, la base sobre la que se construyen las capas comprimidas, como la piedra empedrada lo es para `of`, y no se cuenta en `layers`                                                                                              |
| `texture` | no                           | ruta de textura                  | modelo de la base | La textura base de la que se construyen las capas, en lugar de la que RDPL lee del modelo de la base o del objeto. Necesaria para un `item` con una meta distinta de 0                                                                                                                                                                                                                                     |
| `recipes` | no                           | booleano                         | `true`            | `true` añade las recetas `<name>_compress_<n>` y `<name>_decompress_<n>`: nueve de la capa n-1 en forma de 3x3 para una de la capa n, y una de vuelta a nueve. En `item`, `_compress_0` y `_decompress_0` convierten nueve objetos en la capa 0 y viceversa. `false` no añade ninguna                                                                                                                      |
| `weight`  | no                           | `none` o `scaled`                | `none`            | `scaled` da a cada capa el peso de la base multiplicado por nueve por cada nivel de compresión, es decir, el peso de los nueve ítems que representa, y luego nueve veces ese peso para la siguiente capa. El peso base es el que da el [sistema de pesos](04-crafting-loot-and-trade.md#pesos-de-ítems) al bloque o ítem base, incluido el peso por defecto. `none` deja las capas con el peso por defecto |

### Claves de variantes

*bloques*

| Clave           | Obligatorio | Valor                                         | Por defecto          | Qué hace                                                                                                                                                    |
| --------------- | ----------- | --------------------------------------------- | -------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`          | sí          | 0 a 15                                        |                      | El valor de metadatos que reclama esta variante                                                                                                             |
| `hardness`      | no          | decimal                                       | `1.0`                | Cuánto tarda en romperse. La obsidiana es `50`, `-1` es irrompible                                                                                          |
| `resistance`    | no          | decimal                                       | `5.0`                | Resistencia a las explosiones                                                                                                                               |
| `light`         | no          | 0 a 15                                        | `0`                  | Luz que emite                                                                                                                                               |
| `harvestLevel`  | no          | entero, 0 o más                               | `0`                  | Sustituye el nivel de herramienta para esta variante. Por encima de 3 solo mina el bloque una herramienta cuyo `harvestLevel` de material sea igual de alto |
| `rarity`        | no          | `common`, `uncommon`, `rare`, `epic`          | `common`             | Color del nombre en la descripción emergente                                                                                                                |
| `maxSize`       | no          | 1 a 64                                        | `64`                 | Tamaño de pila                                                                                                                                              |
| `oreDict`       | no          | lista de nombres del diccionario de minerales | ninguno              | Nombres del diccionario de minerales bajo los que se registra esta variante                                                                                 |
| `drops`         | no          | lista de drops                                | se suelta a sí mismo | Lo que da al romperlo                                                                                                                                       |
| `contactDamage` | no          | objeto                                        | el del archivo       | Sustituye el `contactDamage` del archivo para esta variante; `{ "amount": 0 }` lo apaga                                                                     |
| `particles`     | no          | lista de objetos                              | la del archivo       | Sustituye las `particles` del archivo para esta variante; `[]` las desactiva                                                                                |
| `container`     | no          | objeto con `rows` y `columns`                 | el del archivo       | En un bloque contenedor, el tamaño propio de esta variante. Ver [Contenedores](#contenedores)                                                               |

**Los metadatos son permanentes.** El número que reclama una variante se escribe en todos los mundos guardados que la contienen. Renumerar o reordenar variantes más adelante convierte los bloques colocados en otra cosa. Añade las variantes nuevas al final y no reutilices nunca un número.

Un bloque `basic` puede tener dieciséis variantes; un `slab`, ocho; `log` y `leaves`, cuatro, porque el eje y los indicadores de descomposición necesitan bits propios; los tipos de un solo estado tienen una.

### Drops

*bloques*

```json
{
  "drops": [
    { "block": "mypack:ruby", "meta": 0, "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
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
| `entity`      | una de las dos | nombre de entidad       |                                             | Una entidad liberada al romperse el bloque, en lugar de un ítem                                                                                                                                                                                                                                                                  |
| `meta`        | no             | entero                  | `0`                                         | Qué variante de ello                                                                                                                                                                                                                                                                                                             |
| `amount`      | no             | entero o rango          | `1`                                         | Cuántos                                                                                                                                                                                                                                                                                                                          |
| `chance`      | no             | 0 a 100                 | `100`, o `0` cuando `guaranteed` es `false` | Con qué frecuencia ocurre el drop                                                                                                                                                                                                                                                                                                |
| `weight`      | no             | entero                  | `0`                                         | Por encima de cero, la entrada se une a un grupo que da exactamente un drop. Mira más abajo                                                                                                                                                                                                                                      |
| `bonusChance` | no             | lista de enteros        | ninguno                                     | Lista de probabilidades en porcentaje, una por nivel de fortuna empezando sin fortuna. Cada una es la probabilidad de que el drop salga una vez más, la misma cantidad otra vez, tirada con los mismos dados que `chance`, así que nunca añade más de un extra. La última entrada también cubre los niveles de fortuna más altos |
| `guaranteed`  | no             | booleano                | `true`                                      | Abreviatura heredada de `chance`. `true` es `100`, `false` es `0`                                                                                                                                                                                                                                                                |

Cada entrada sin `weight` se decide por separado, así que un bloque con tres de ellas puede soltar las tres o ninguna. Dale un `weight` a las entradas y dejan de ser independientes: forman un único grupo del que se elige exactamente una cada vez que se rompe el bloque, con probabilidades proporcionales a los pesos. Arriba, el diamante y la esmeralda comparten un grupo a razón de uno a cuatro, así que siempre sale una de las dos y es esmeralda cuatro veces de cada cinco, mientras que el rubí y el carbón se deciden por separado y el lepisma es otra cosa distinta. Los ítems y las entidades forman grupos separados, de modo que un ítem con peso y una entidad con peso no compiten.

Una entrada que nombra una `entity` libera una donde estaba el bloque, mirando en una dirección aleatoria, y a un mob se le da su tratamiento de aparición habitual según la dificultad local, de modo que llega con el equipo y los efectos que habría tenido. `amount` decide cuántas, `chance` con qué frecuencia, `weight` la mete en el grupo de entidades. Ocurre al romperse el bloque, sea cual sea la forma en que se rompió, así que una explosión o un pistón las libera igual que un pico. `meta`, `bonusChance` y la fortuna no significan nada para una entidad y se ignoran.

Un drop que nombra tanto un `block` como una `entity` usa la entidad y lo dice en el registro.

### Crecimiento

*bloques*

Para `crop`, `flower`, `cane` y `vine`.

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "drop": "mypack:reed",
    "dropCount": 1,
    "chance": 4,
    "produceCount": { "min": 0, "max": 2 },
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| Clave             | Obligatorio | Valor                              | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                    |
| ----------------- | ----------- | ---------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stages`          | no          | entero                             | `16`        | Etapas de crecimiento antes de terminar                                                                                                                                                                                                                                                                                                                                     |
| `spread`          | no          | entero                             | `0`         | Solo `vine`. `0` o `1` desactiva la extensión lateral. Por encima de eso, una enredadera se extiende un bloque hacia el lado solo mientras haya menos de esta cantidad de esa misma enredadera, ella incluida, dentro de dos bloques en horizontal y uno arriba o abajo, así que un número más alto la deja crecer más densa. Nunca llega más lejos que el siguiente bloque |
| `maxHeight`       | no          | entero                             | `3`         | Solo cane. Qué altura alcanza la columna                                                                                                                                                                                                                                                                                                                                    |
| `drop`            | no          | nombre de ítem                     | ninguno     | Lo que suelta al romperse                                                                                                                                                                                                                                                                                                                                                   |
| `dropCount`       | no          | entero                             | `1`         | Cuántos                                                                                                                                                                                                                                                                                                                                                                     |
| `chance`          | no          | entero, 1 o más                    | `1`         | Solo cultivos. Un tick aleatorio pasa al cálculo de crecimiento de vanilla solo una de cada tantas veces, así que lo multiplica, no lo sustituye. `4` hace crecer el cultivo aproximadamente a una cuarta parte de la velocidad sin la clave. Los valores menores que 1 cuentan como 1. El abono no lo tiene en cuenta                                                      |
| `produceCount`    | no          | entero, o `{ "min": 0, "max": 2 }` | `1`         | Solo cultivo. Cuántos ítems de cultivo suelta un cultivo completamente crecido, sorteados en cada cosecha. Un `min` de 0 puede no soltar nada. Las semillas no cambian. Con `tall` y `produceFrom: all`, cada parte madura también lo sortea                                                                                                                                |
| `needsSky`        | no          | booleano                           | `false`     | `true`: solo crece donde se ve el cielo. `false`: no necesita el cielo                                                                                                                                                                                                                                                                                                      |
| `needsWater`      | no          | booleano                           | `false`     | `true`: solo crece cerca del agua. `false`: el agua no importa                                                                                                                                                                                                                                                                                                              |
| `waterRange`      | no          | entero                             | `1`         | A qué distancia puede estar esa agua                                                                                                                                                                                                                                                                                                                                        |
| `damage`          | no          | booleano                           | `false`     | `true`: hace daño a lo que lo toca. `false`: no hace daño                                                                                                                                                                                                                                                                                                                   |
| `damageAmount`    | no          | decimal, medios corazones          | `1.0`       | Cuánto daño hace                                                                                                                                                                                                                                                                                                                                                            |
| `breaksNeighbors` | no          | booleano                           | `false`     | `true`: rompe los bloques colocados a su lado, como el cactus. `false`: no lo hace                                                                                                                                                                                                                                                                                          |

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

**Caja y aspecto.** Ninguna parte tiene colisión. La base conserva la caja de cultivo de vanilla según la edad hasta su primera edad de `rise`, y luego es un bloque completo, y una parte es un bloque completo recortado dos píxeles por cada lado. Elegir bloque sobre una parte da la semilla, o el ítem de la base en una flor. Cada parte tiene su propio blockstate y sus modelos, consulta [Blockstates por tipo](#blockstates-por-tipo); dibuja el tallo en la base y en las partes del medio y la mazorca en la de arriba.

### Propagación

*bloques*

Para bloques `basic` y `ore`. Un bloque que nombra los bloques sobre los que se propaga se comporta como la hierba que se extiende sobre la tierra.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:dirt:1"]
}
```

| Clave         | Obligatorio | Valor                      | Por defecto | Qué hace                                                                        |
| ------------- | ----------- | -------------------------- | ----------- | ------------------------------------------------------------------------------- |
| `spreadsOnto` | no          | lista de nombres de bloque | ninguno     | Bloques sobre los que se propaga. El primero es en el que se vuelve a convertir |

El bloque recibe ticks aleatorios y sigue a la hierba de vanilla. Donde la luz sobre él es 9 o más, hace cuatro intentos por tick en un punto al azar a hasta un bloque a cada lado y desde tres bloques por debajo hasta uno por encima. El punto se convierte en este bloque si es un bloque de la lista, la luz sobre el punto es 4 o más y el bloque que tiene encima bloquea como mucho 2 de luz. Donde la luz sobre él es menor que 4 y el bloque que tiene encima bloquea más de 2 de luz, vuelve a convertirse en el primer bloque de la lista. `minecraft:dirt` es solo tierra normal; los metadatos van como tercera parte, así que `minecraft:dirt:1` es tierra gruesa.

### Brotes

*bloques*

Todas las claves, mostradas de una vez. Un archivo real escribe solo las que necesita.

```json
{
  "sapling": {
    "soil": ["minecraft:grass", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "structure": "mypack:ruby_tree"
  }
}
```

Una `structure` sustituye el árbol generado por una de tus plantillas, que es la forma de construir algo que un generador no puede, y no hace falta escribir nada más en el bloque. Nombra varias bajo `structures` en su lugar y el brote elige una cada vez que crece, de modo que un bosque no sea el mismo árbol una y otra vez:

```json
{
  "sapling": {
    "structures": [
      { "structure": "mypack:ruby_tree", "weight": 3 },
      "mypack:tall_ruby_tree"
    ]
  }
}
```

| Clave        | Obligatorio | Valor                      | Por defecto        | Qué hace                                                                                                                                                                                                       |
| ------------ | ----------- | -------------------------- | ------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | no          | lista de nombres de bloque | ninguno            | Sobre qué crecerá                                                                                                                                                                                              |
| `stages`     | no          | entero                     | `2`                | Etapas de crecimiento antes de convertirse en árbol                                                                                                                                                            |
| `chance`     | no          | entero                     | `7`                | Una entre N por tick aleatorio                                                                                                                                                                                 |
| `light`      | no          | 0 a 15                     | `9`                | Nivel de luz necesario                                                                                                                                                                                         |
| `log`        | no          | nombre de bloque           | `minecraft:log`    | Bloque del tronco                                                                                                                                                                                              |
| `leaves`     | no          | nombre de bloque           | `minecraft:leaves` | Bloque de las hojas                                                                                                                                                                                            |
| `height`     | no          | entero                     | `4`                | Altura del tronco                                                                                                                                                                                              |
| `structure`  | no          | `namespace:name`           | ninguno            | Crece hasta esta plantilla en lugar de un árbol generado                                                                                                                                                       |
| `structures` | no          | lista                      | ninguno            | Varias plantillas en las que crecer, una elegida cada vez que crece. Cada entrada es `{ "structure": "namespace:name", "weight": 3 }`, o un nombre simple para probabilidades iguales. Sobrescribe `structure` |

**Árboles en crecimiento.** Si le das al brote una lista `trees`, ya no suelta su árbol de una sola pieza. Tras sus propias etapas, empieza un árbol que crece unos pocos bloques cada vez, hasta la forma final que indiques. Todas las claves de abajo son opcionales, y sin `trees` no se lee ninguna de ellas, así que el brote funciona como antes. Con `trees` presente, `structure` y `structures` se ignoran y la carga escribe una sola advertencia.

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:sapling:2", "weight": 1 },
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
| `bonemealChecks` | no                  | booleano                   | `false`                                                           | Si un paso con polvo de hueso también necesita las condiciones: `true` sí, `false` no. El espacio siempre se comprueba                                                                                                                                                                                                                                            |
| `biomes`         | no                  | lista de ids de bioma      | cualquier bioma                                                   | El árbol solo crece en estos biomas                                                                                                                                                                                                                                                                                                                               |
| `needsSky`       | no                  | booleano                   | `false`                                                           | `true`, como en las plantas: la punta que crece debe ver el cielo. `false`: no hace falta                                                                                                                                                                                                                                                                         |
| `needsWater`     | no                  | booleano                   | `false`                                                           | `true`, como en las plantas: el agua debe estar cerca de la base. `false`: no hace falta                                                                                                                                                                                                                                                                          |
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
    { "vanilla": "minecraft:sapling:5" },
    { "own": true, "inSteps": true }
  ]
}
```

| Campo              | Valor                                                | Por defecto                                                                                                           | Qué hace                                                                                                                                                                               |
| ------------------ | ---------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | `namespace:name` de una plantilla                    | ninguno                                                                                                               | La forma final es la plantilla, centrada en el brote como un `structure` de arriba, y luego reflejada y girada alrededor de su columna central. El tronco debe estar sobre esa columna |
| `turns`, `mirrors` | listas, como los `turns` y `mirrors` de un `imprint` | solo `none`                                                                                                           | Se eligen una vez cuando empieza el árbol. Solo una entrada `structure` las lee; en las demás escriben una advertencia                                                                 |
| `vanilla`          | `minecraft:sapling:<meta>`                           | ninguno                                                                                                               | La forma final es el árbol que ese brote vanilla crecería en este sitio, con sus propias probabilidades y su regla 2x2. Un id de otro mod es un error y la entrada se descarta         |
| `own`              | `true`                                               | ninguno                                                                                                               | La forma final es el árbol que crece el propio brote elegido. Un bloque tuyo usa su árbol generado; un brote vanilla usa el suyo, como con `vanilla`                                   |
| `inSteps`          | booleano                                             | `true` para `structure`, `vanilla`, y `own` en un brote vanilla o de RDPL; `false` para `own` en un brote de otro mod | `true` hace crecer el árbol por pasos. `false` coloca la forma entera cuando empieza el árbol, así que un árbol de otro mod crece como lo dibujó su mod, salvo que lo actives          |
| `weight`           | entero, 1 o más                                      | `1`                                                                                                                   | Su parte en la elección                                                                                                                                                                |

### Oxígeno

*bloques*

```json
{
  "type": "flower",
  "needsOxygen": false
}
```

Con `enableOxygenForPlantsAndFoods` de GalaxySpace en `true`, un `crop`, `flower` o `sapling` en un mundo sin oxígeno se marchita hasta convertirse en un arbusto muerto o desaparece, y las `leaves` se secan, siempre que ninguna sala sellada ni burbuja de oxígeno mantenga aire a su alrededor, y en un mundo muy caliente o muy frío también siempre que no haya control térmico; `"needsOxygen": false` libra al bloque, de modo que vive allí como lo haría en el Overworld.

## Contenedores

*bloques e ítems*

`<namespace>/blocks/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "decorations",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222,
    "bauble": "body"
  },
  "variants": [ { "name": "crate", "hardness": 2.5 } ]
}
```

Un ítem contenedor que se lleva puesto puede cambiar de tamaño según su variante, con el objeto `container` propio de la variante:

```json
{
  "container": { "rows": 3, "columns": 9, "bauble": "body" },
  "variants": {
    "small":  { "meta": 0 },
    "medium": { "meta": 1, "container": { "rows": 4 } },
    "large":  { "meta": 2, "container": { "rows": 6, "columns": 11 } }
  }
}
```

Un pack puede dejar fuera de un contenedor ciertos ítems con `blacklist`, y fijar cuántas veces se puede abrir uno llevado con `uses`:

```json
{
  "container": { "rows": 3, "blacklist": ["minecraft:tnt", "minecraft:shulker_box", "#oreDiamond"] }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| Ajuste            | Tipo             | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ----------------- | ---------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `rows`            | entero           | `3`         | Cuántas filas de ranuras, de 1 a 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `columns`         | entero           | `9`         | Cuántas ranuras por fila, de 1 a 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `lootTable`       | texto            | vacío       | Una tabla de botín que se sortea dentro del bloque la primera vez que algo accede a su contenido, ya sea un jugador al abrirlo, una tolva, un comparador o al romperlo, exactamente como se llena un cofre de mazmorra. Un contenedor que coloca un jugador nunca la sortea. Vacío lo deja empezando vacío                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `chestModel`      | booleano o texto | `false`     | `true`: se dibuja como un cofre con tapa que se abre, con el aspecto del cofre de vanilla; un nombre de textura como `mypack:blocks/strongbox_chest` usa en su lugar tu propia hoja de cofre, tanto para el bloque colocado como para el ítem. Dale al blockstate el modelo `resourcedatapackloader:pack_chest`, con el mismo nombre en `texture`, para que el ítem que llevas en la mano también tenga forma de cofre. Un bloque con modelo de cofre también establece `opaque` en `false` por defecto, como un cofre de vanilla, de modo que la luz no se corta en el bloque y el cofre no se dibuja oscuro. `false`: se dibuja como un bloque normal con tu propio modelo.                                                                                                                                                                                                                                                                                                                                                                                                  |
| `facing`          | booleano         | `false`     | `true`: el bloque colocado gira su frente, el lado norte del modelo, hacia el jugador. En 1.12.2 tu archivo blockstate debe nombrar las variantes, por ejemplo `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}`; en versiones posteriores el blockstate generado gira el modelo, y tu propio archivo también puede nombrar `facing`. Las estructuras también lo giran. Solo para bloques; en un ítem, o junto con `chestModel` o `shulkerModel`, se registra un error                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `shulkerModel`    | booleano o texto | `false`     | `true`: se dibuja como una caja de shulker cuya tapa se levanta y gira al abrirse, con los sonidos de apertura y cierre de la caja de shulker de vanilla y su arte morado de vanilla; un nombre de textura, como `minecraft:entity/shulker/shulker_red`, o una hoja propia con la misma disposición que la de vanilla, dibuja esa en su lugar, tanto para el bloque colocado como para el ítem. La caja mira hacia el lado del bloque contra el que se colocó, como hace una caja de shulker de vanilla, así que se queda de pie en el suelo, cuelga boca abajo del techo y se tumba de lado contra una pared; una colocada de cualquier otra forma, con un comando o una estructura, queda de pie. Asigna al blockstate el modelo `resourcedatapackloader:pack_shulker`, con el mismo nombre bajo `texture`, para que el ítem en la mano también tenga forma de caja. Por defecto `opaque` es `false`, como en `chestModel`. Si se ponen ambos, dibuja un cofre e ignora `shulkerModel`, con una línea de error que lo indica. `false`: dibuja según lo que fije `chestModel` |
| `guiTexture`      | texto            | vacío       | Tu propia imagen de fondo para la pantalla. Vacío dibuja una a partir de la pantalla del cofre de vanilla, con el tamaño que necesiten las filas y columnas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `guiWidth`        | entero           | ninguno     | Ancho de esa imagen, obligatorio con `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `guiHeight`       | entero           | ninguno     | Alto de esa imagen, obligatorio con `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `keepContents`    | booleano         | `false`     | `true`: al romper el bloque, cae como un solo objeto que conserva todo lo que tiene dentro, igual que una caja de shulker, y al colocar ese objeto todo vuelve a su sitio. Cae como sí mismo en lugar de cualquier lista `drops`, con cualquier herramienta y también en una explosión, conserva el nombre puesto en el yunque y no se apila; si un jugador en modo creativo rompe uno vacío, no cae nada. La descripción del objeto indica cuántas pilas contiene. No cabe en otro contenedor del pack ni en uno que se lleve encima, y una tolva no puede meterlo en un bloque con `keepContents`, así que nada queda anidado; un objeto contenedor que ya estuviera dentro cae al romperse el bloque. Solo para bloques. `false`: el contenido se desparrama como siempre                                                                                                                                                                                                                                                                                                   |
| `ender`           | booleano         | `false`     | `true`: abre el almacén propio del jugador en lugar de las ranuras del contenedor, como un cofre de Ender. Cada contenedor con `ender` en `true`, bloque u objeto, sostenido o llevado en una ranura de Baubles, abre ese mismo almacén, y lo que cada jugador deja en él es solo suyo, salvo que `enderOwner` elija otro almacén. El almacén se guarda con el mundo, uno por jugador en todas las dimensiones, se conserva tras la muerte y tiene hasta 108 ranuras; un contenedor muestra las primeras `rows` × `columns`, así que uno más pequeño deja el resto fuera de la vista sin perderlo. `lootTable` y `keepContents` se ignoran en él, con una línea de error que lo indica. Una tolva o una tubería no pueden meter objetos en él a menos que `enderAutomation` sea `true`. `false`: el contenedor usa sus propias ranuras                                                                                                                                                                                                                                         |
| `contentsLine`    | booleano         | `false`     | Solo para ítems: `true` añade una línea a la descripción del ítem, `Holds 3 stacks`, que cuenta los stacks que contiene, igual que ya hace un bloque con `keepContents`. `false` no muestra esa línea en el ítem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `enderChest`      | booleano         | `false`     | `true`, en un contenedor con `ender`, 27 ranuras como máximo, `enderOwner` `player` y sin `enderAutomation`: abre el cofre de ender vanilla del dueño en lugar del almacén propio del jugador, mientras el dueño está conectado. En cualquier otro contenedor se registra y se ignora. `false`: abre el almacén propio del jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `enderAutomation` | booleano         | `false`     | `true`, solo en un bloque con `ender`: tolvas, tuberías y comparadores trabajan con el almacén del jugador que colocó el bloque, esté ese jugador conectado o no: meten objetos, los sacan y leen cuán lleno está, sobre las primeras `rows` × `columns` ranuras. Quien abre el bloque sigue viendo su propio almacén. Un bloque colocado por algo que no es un jugador, o colocado antes de activar esto en una versión anterior, no tiene dueño y sigue cerrado a la automatización hasta que se rompa y se vuelva a colocar. Sin `ender`, `true` se ignora con una línea de error. `false`: tolvas, tuberías y comparadores no llegan al almacén                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `enderOwner`      | texto            | `player`    | En un contenedor `ender`, cuyo almacén se abre. `player`: el de quien lo abre. `team`: un almacén compartido por el equipo de quien lo abre. `placer`: el almacén del jugador que colocó el bloque, para todos. Sin equipo, o sin colocador como un ítem llevado, se abre el almacén propio de quien lo abre. En un contenedor sin `ender` se registra y se ignora                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `tooltip`         | booleano         | `false`     | `true`: el ítem recibe líneas grises de tooltip sobre el contenedor: de qué almacén de ender abre, qué coloca como o en qué se convierte al lavarlo, los usos que le quedan y la ranura de Baubles, cada una solo donde aplica. `false`: sin esas líneas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `bauble`          | texto            | vacío       | Solo para ítems: la ranura de Baubles en la que se puede llevar puesto: `amulet`, `ring`, `belt`, `trinket`, `head`, `body` o `charm`. Una mochila suele usar `body` o `charm`. Se ignora, y todo lo demás del ítem sigue funcionando, cuando Baubles no está instalado. Cada nombre es un solo hueco de la pestaña de Baubles, así que un ítem que pide `body` cabe en ese hueco y en ningún otro; `ring` son los dos huecos de anillo y `trinket` cabe en todos los huecos. Baubles es una dependencia blanda: este mod se carga después de él cuando está presente y funciona sin él cuando no lo está, así que un pack que nombra una ranura es seguro en un servidor que nunca ha oído hablar de Baubles.                                                                                                                                                                                                                                                                                                                                                                 |
| `blacklist`       | lista de texto   | ninguna     | Ítems que no se pueden meter, como nombres de ítem con un meta opcional o nombres de mineral con `#`. Los clics, los clics con mayúsculas y las tolvas los rechazan. Los ítems contenedor y las cajas tipo shulker que guardan su contenido ya se rechazan siempre                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `uses`            | entero           | `0`         | En un ítem contenedor que se lleva puesto, cuántas veces se puede abrir. Cada apertura gasta una; al llegar al límite se queda en el inventario y no se abre. Una barra muestra lo que queda. `0` es ilimitado. Un bloque lo ignora, con una línea de error que lo indica                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `wornOut`         | texto            | `keep`      | Qué hace un contenedor llevado cuando se agotan sus `uses`: `keep` se queda y se niega a abrirse, `break` se gasta al abrirlo por última vez. El contenido del almacén del Ender nunca se pierde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |

En un ítem, una variante puede llevar su propio objeto `container`. Las claves de la variante sustituyen a las del ítem; lo que no incluya se queda como lo fija el ítem. El tamaño, los modelos, `ender` y el resto se leen por pila desde su variante, así que un mismo ítem puede venderse en varios tamaños. Una variante sin `container` usa la del ítem. Los ítems guardados viven en los datos de la pila por número de ranura, así que una pila cambiada a una variante más grande conserva su contenido.

Un bloque contenedor colocado puede cambiar de tamaño según su variante. Aquí el bloque es de 3 por 9, la variante `big` de 6 por 9 y la variante `wide` de 3 por 12:

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": { "meta": 0 },
    "big":   { "meta": 1, "container": { "rows": 6 } },
    "wide":  { "meta": 2, "container": { "columns": 12 } }
  }
}
```

| Clave     | Tipo | Por defecto   | Qué hace                                                                                            |
| --------- | ---- | ------------- | --------------------------------------------------------------------------------------------------- |
| `rows`    | int  | el del bloque | Filas de esta variante al colocarla, de 1 a 9; lo demás se recorta a eso con una línea de error     |
| `columns` | int  | el del bloque | Columnas de esta variante al colocarla, de 1 a 12; lo demás se recorta a eso con una línea de error |

En una variante de bloque solo puede cambiar el tamaño; cualquier otra clave se notifica como desconocida. Una variante sin `container` conserva el tamaño del bloque, y un bloque sin `container` lo ignora con una línea de error. El tamaño se lee cuando el contenedor se coloca, se abre, se mejora o se deposita desde un objeto llevado, así que el `placesAs` de un contenedor llevado necesita el mismo tamaño que al menos una variante del bloque, y una variante solo se coloca con ese objeto si su tamaño coincide. Una mejora a una variante se rechaza si esta es más pequeña que el contenedor que se mejora.

**Nueve filas por doce es el límite**, que es lo más grande que ofrece Iron Chest y lo máximo que cabe en una pantalla. Un pack que pida más se recorta a ese límite con una línea de error que lo indica. Una advertencia sobre el más alto: una pantalla de nueve filas mide 276 píxeles, y una pantalla de 1080 con la escala de GUI en `auto` da 270, así que arriba y abajo se recortan tres píxeles por lado; con la escala 3 se ve entera. Iron Chest cabe con nueve filas porque trae su propio arte, más compacto; un pack que quiera lo mismo puede definir `guiTexture` y dibujar el suyo.

**La pantalla se dibuja, no se incluye.** Un contenedor de nueve columnas o menos y seis filas o menos usa la pantalla del cofre de vanilla tal cual, así que se ve exactamente como un cofre de ese tamaño. Cualquier cosa mayor se ensambla a partir de la misma imagen al dibujar -- el borde superior, una fila de ranuras repetida hasta ajustarse y la parte inferior con el inventario del propio jugador --, de modo que un pack puede pedir tamaños que ninguna pantalla de vanilla cubre sin incluir una imagen propia. `guiTexture` anula todo eso cuando un pack quiere su propio aspecto, y entonces `guiWidth` y `guiHeight` deben indicar su tamaño; si no, se usa la dibujada y una línea de error lo indica.

**Qué hace el bloque.** Conserva su contenido al guardar y volver a cargar, lo suelta al romperse, responde a un comparador según lo lleno que esté y se puede renombrar en un yunque como un cofre. `chestModel` le da además el sonido de apertura del cofre y la animación de la tapa, y `shulkerModel` el sonido de la caja de shulker y su tapa elevada; si se dejan ambos desactivados, el bloque se dibuja con el modelo que nombre tu propio `modelBlock`, así que sirven igual una caja, un barril o un armario.

**Un contenedor de ender es un almacén por jugador.** Poner `ender` en `true` en un contenedor que ya tiene cosas deja esas cosas donde estaban: un objeto las mantiene fuera de la vista, y vuelven a aparecer si `ender` es `false`, y un bloque las suelta al romperse. Nada del almacén viaja con el objeto, así que una mochila de ender puede soltarse, perderse o intercambiarse sin que su contenido vaya con ella. Sin `enderAutomation`, una tolva todavía puede sacar lo que el bloque contenía antes de poner `ender` en `true`, y un comparador lee esos restos, no el almacén. Con la opción, el bloque recuerda quién lo colocó, y todo lo que una tolva o una tubería mueve entra o sale del almacén de ese jugador, el mismo que abren sus bolsas y los demás bloques de ender.

**Colorear un cofre.** La hoja del cofre es una textura normal, así que un mapa de píxeles puede recolorear la de vanilla sin dibujar un solo píxel: extiéndela con `extends` y dale un `tint`, y luego nombra ese mapa en `chestModel` y como `texture` del modelo.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

El bloque colocado y el ítem que llevas en la mano leen ese mismo nombre, así que coinciden. Si lo nombras solo en uno de los dos, el otro se queda con el marrón de vanilla.

**Dar color a una caja de shulker.** Cada color de vanilla ya es una hoja, `minecraft:entity/shulker/shulker_<color>`, con los dieciséis nombres de tinte (`light_blue`, `silver` para gris claro), así que dieciséis colores son dieciséis archivos de contenedor, cada uno nombrando su hoja en `shulkerModel` y como `texture` del modelo. Un color que vanilla no tiene es un mapa de píxeles que `extends` `minecraft:textures/entity/shulker/shulker_white` con un `tint`, igual que se recolorea un cofre. La hoja pertenece a todo el bloque, no a una de sus `variants`. Una caja de shulker conserva el lado al que mira al guardar, al recargar y al mejorar el contenedor; al romperla y volverla a colocar, mira hacia el nuevo lado, como en vanilla.

**Un ítem contenedor se puede llevar puesto.** Dale `bauble` y, donde Baubles esté instalado, va en esa ranura y una tecla lo abre sin quitárselo: `V` por defecto, reasignable en los controles bajo Resource Data Pack Loader. `B` es la que Baubles asigna a su propia pestaña, así que las dos no comparten tecla. Al pulsarla de nuevo, con un contenedor puesto ya abierto, pasa al siguiente que lleves puesto y vuelve al principio, de modo que se puede llegar a todos aunque lleves varios a la vez. La tecla solo aparece cuando Baubles está presente, y todo lo demás del ítem, el clic derecho y su inventario, funciona tanto si lo está como si no. Baubles no tiene una ranura de mochila propia; `body` y `charm` son las dos que suele usar una mochila.

**Extras del ítem llevado.** Un ítem con `container` también se puede lavar, colocar como bloque, renombrar y dibujar en quien lo lleva. Todos los ajustes son opcionales, y un ítem sin ellos se comporta como antes. Los cuatro son para ítems; en un bloque se ignoran con una línea de error.

```json
{
  "bauble": "body",
  "container": {
    "rows": 3,
    "columns": 9,
    "washesTo": "mypack:backpack",
    "placesAs": "mypack:backpack_block",
    "rename": true,
    "wornModel": true
  },
  "variants": { "backpack_red": { "meta": 1, "maxSize": 1 } }
}
```

| Ajuste      | Tipo     | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------- | -------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `washesTo`  | texto    | vacío       | Clic derecho sobre un caldero con agua con este ítem y se convierte en el ítem indicado aquí, `modid:item` o `modid:item:meta`, conservando su contenido, nombre y todo lo demás guardado en él. El agua del caldero baja un nivel, como con una armadura de cuero, también en creativo. Ambos ítems necesitan los mismos `rows`, `columns` y `ender`; si no, una línea de error lo indica y no se lava nada. Agacharse lo omite. Vacío: el caldero no hace nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `placesAs`  | texto    | vacío       | Agachado, clic derecho sobre un bloque con este ítem lo coloca como el bloque contenedor indicado aquí, `modid:block`, con todo lo de dentro y su nombre, y el ítem se gasta. El meta propio de la pila elige la variante de bloque del mismo número. El bloque necesita `keepContents` (o `ender`, y entonces el ítem también necesita `ender`) y los mismos `rows` y `columns`; si no, una línea de error lo indica y el ítem no se coloca. Al romper ese bloque, se suelta de nuevo este ítem con el contenido, en lugar del ítem propio del bloque. El desgaste del ítem (`uses`) se queda en el bloque colocado y vuelve con el ítem soltado: cada apertura del bloque gasta un uso, ninguno en modo creativo, y al llegar al límite se aplica `wornOut`, donde `break` quita el bloque sin soltar ningún ítem, solo el contenido que guardaba. Sin agacharse, el ítem se abre como antes. Vacío: el ítem no se puede colocar |
| `rename`    | booleano | `false`     | `true`: la pantalla del ítem recibe un pequeño botón `Aa` en la barra de título. Abre una pantalla de texto; Listo nombra el ítem (hasta 35 caracteres, como en un yunque) y vuelve a abrir la pantalla con el nuevo nombre en el título, y un nombre vacío lo borra. Funciona para un ítem en la mano, puesto en una ranura de Baubles o en `ender`. Necesita este mod en el cliente; un cliente sin él nunca ve el botón. `false`: sin botón                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `wornModel` | booleano | `false`     | `true`, con `bauble` puesto: mientras el ítem está puesto en una ranura de Baubles se dibuja en la espalda de quien lo lleva, con su propio modelo de ítem, para todos los jugadores, incluido uno mismo en tercera persona. Solo se dibuja el primer ítem de ese tipo puesto, y no se dibuja nada mientras quien lo lleva es invisible. Necesita este mod en el cliente; un cliente sin él no ve nada en la espalda y el resto no cambia. `false`: no se dibuja nada                                                                                                                                                                                                                                                                                                                                                                                                                                                              |

**La tabla de botín se llena en el primer uso**, no al colocar el bloque, lo que lo hace útil en una estructura: quien lo abra primero se lleva el sorteo, y una tolva o un comparador que lo alcance antes lo sortea igual. La misma tabla se puede usar con `lootTable` en una forma de imprint o en una parcela de aldea, de modo que un pack puede colocar estos bloques mediante worldgen y llenarlos de la misma manera.

**Cualquier ítem se puede llevar puesto.** `bauble` es también una clave de ítem, no solo de contenedor, así que un anillo, un amuleto o un talismán no necesita contenedor. El ítem va a esa ranura de Baubles y, mientras está en ella, `wornEffects` y `wornAttributes` se aplican a quien lo lleva. Una pieza de armadura no necesita `bauble`: las mismas dos claves se aplican mientras se lleva en su propia ranura de armadura, y eso funciona sin Baubles instalado.

```json
{
  "bauble": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "meta": 0, "maxSize": 1 } }
}
```

Una entrada de `wornEffects` admite `potion`, `amplifier`, `ambient` y `showParticles`, que aquí es `false`. No tiene `duration`: el efecto se mantiene mientras el ítem esté puesto y se desvanece uno o dos segundos después de quitarlo. Una entrada de `wornAttributes` admite `attribute`, `amount` y `operation`, donde `0` suma, `1` multiplica la base y `2` multiplica el total, y el cambio se retira junto con el ítem. No hay `uuid`: el cambio lleva el nombre del ítem, así que dos ítems iguales puestos a la vez comparten un solo cambio y no se acumulan. Los efectos se leen una vez por segundo, y los atributos de una ranura de Baubles también; un atributo de un ítem `armor` se aplica en cuanto se pone y se retira en cuanto se quita, y aparece en su descripción como cualquier atributo de armadura. Ninguno de los dos se guarda con el jugador. Una armadura que se sostiene en la mano o se pone en una ranura equivocada con un comando no hace nada. Un mob que lleva la armadura recibe los atributos pero no los efectos. Quitar una bonificación de salud baja la salud de quien la lleva al nuevo máximo. Los tipos de ranura de Curios que puede añadir un pack moderno no tienen equivalente aquí, porque las ranuras de Baubles son fijas, así que la carpeta `curioslots` no se lee en esta versión.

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
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest:2", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt", "advancement": "mypack:story/smith", "gate": "mypack:forge_access" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

Un ítem contenedor que se lleva puesto se mejora con una ruta de nombres de ítem:

```json
{ "fromItem": "mypack:backpack:0", "toItem": "mypack:backpack:1" }
```

| Ajuste         | Tipo             | Por defecto | Qué hace                                                                                                                                                                                                                       |
| -------------- | ---------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `paths`        | lista de objetos | ninguno     | Los cambios que puede hacer este ítem, cada uno con un `fromBlock` y un `toBlock`. Se usa la primera entrada cuyo `fromBlock` coincide                                                                                         |
| `fromBlock`    | texto            | ninguno     | El bloque contenedor sobre el que actúa el ítem                                                                                                                                                                                |
| `toBlock`      | texto            | ninguno     | El bloque contenedor en el que se convierte. Debe tener al menos tantas ranuras                                                                                                                                                |
| `fromItem`     | texto            | ninguno     | El ítem contenedor que se lleva puesto sobre el que trabaja la ruta, como nombre de ítem con un meta opcional, como `mypack:backpack:0`. Úsalo con `toItem`, en lugar de `fromBlock` y `toBlock`                               |
| `toItem`       | texto            | ninguno     | El ítem contenedor en el que se convierte, escrito de la misma forma. Debe tener al menos tantas ranuras                                                                                                                       |
| `consume`      | booleano         | `true`      | `true` gasta un ítem por mejora, y `false` no gasta ninguno. Un jugador en modo creativo nunca gasta ninguno                                                                                                                   |
| `unopenedLoot` | texto            | `refuse`    | Qué hacer con un contenedor cuyo botín aún no se ha sorteado. `refuse` pide al jugador que lo abra primero; `carry` traslada la tabla de botín pendiente, de modo que se sortea la primera vez que se abre el contenedor mayor |

Cada entrada de `paths` puede fijar además estos ajustes, que deciden cómo se mueve el contenido.

| Ajuste de ruta | Tipo             | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                 |
| -------------- | ---------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancement`  | texto            | vacío       | Un logro que el jugador debe haber conseguido para usar esta ruta. Sin él, la barra de acciones lo indica y el ítem se conserva                                                                                                                                                                                                                                                                                          |
| `gate`         | nombre de puerta | vacío       | Una [puerta](06-the-world-2.md#puertas) que debe estar abierta para que el jugador use esta ruta. Una puerta cerrada la rechaza y conserva el ítem                                                                                                                                                                                                                                                                       |
| `contents`     | texto            | `container` | Qué mueve la ruta. `container` es el cambio entre dos contenedores de este cargador; `slots` mueve los ítems a través del inventario, así que sirve con cualquier bloque de almacenamiento de cualquier mod; `nbt` conserva íntegros los datos guardados de la entidad de bloque, para dos bloques que guardan igual. La regla de ranuras de `toBlock` rige en `container` y en `slots` salvo que `fewerSlots` sea `fit` |
| `linked`       | texto            | `refuse`    | En una ruta `slots`, qué hacer con un cofre doble o cualquier bloque que comparta su almacenamiento con otro. `refuse` lo rechaza; `half` mejora solo el bloque pulsado. Una ruta `nbt` siempre lo rechaza                                                                                                                                                                                                               |
| `fewerSlots`   | texto            | `refuse`    | En una ruta `slots`, si se admite un destino con menos ranuras de las que muestra el bloque antiguo. `refuse` lo rechaza; `fit` coloca los ítems en las ranuras que hay y aun así rechaza si no caben todos                                                                                                                                                                                                              |
| `strict`       | booleano         | `true`      | En una ruta `slots`, `true` rechaza lo que no puede mover con exactitud: un fluido, incluido el combustible que un bloque guarda solo en sus datos guardados, y un bloque cuyas ranuras muestran ítems distintos de los que guarda. Con `false` mueve lo que muestran las ranuras                                                                                                                                        |
| `state`        | texto            | `carry`     | En una ruta `slots` o `nbt`, el estado del bloque nuevo. `carry` conserva la orientación, el eje, la rotación y el anegamiento del antiguo donde el nuevo los tiene; `named` le da el estado escrito en `toBlock`, donde un número tras el nombre son los metadatos, como en `mypack:iron_chest:2`. Un `toBlock` con número se toma siempre tal como está escrito                                                        |

**Qué se conserva.** Cada ítem sigue en su número de ranura, igual que la orientación, el nombre personalizado y el candado. Un destino con más columnas muestra los mismos ítems en otra disposición, porque las ranuras se cuentan de izquierda a derecha y de arriba abajo. Una tabla de botín fijada en el destino se ignora si el contenedor ya tiene contenido.

**Cómo sostenerlo.** Sostén el ítem en la mano principal y haz clic derecho en el contenedor. Un ítem en la mano secundaria solo funciona al agacharse con la mano principal vacía.

**Mejorar un contenedor llevado.** `fromItem` y `toItem` crean una ruta para un ítem contenedor que se lleva puesto, en lugar de un bloque colocado, escrita como nombre de ítem y un meta opcional, por ejemplo `mypack:backpack:1`. Sostén la mejora en la mano principal y el ítem contenedor en la mano secundaria, o llévalo en una ranura de Baubles, y haz clic derecho. Apunta lejos de cualquier bloque contenedor, que se queda con el clic. Mientras la mejora está en enfriamiento, el contenedor de la mano secundaria se abre en su lugar. El ítem cambia en el sitio y conserva su contenido, nombre y encantamientos. Se rechaza cuando el destino tiene menos ranuras o el contenedor está abierto. Una ruta define `fromBlock` y `toBlock`, o `fromItem` y `toItem`.

Una rejilla de fabricación puede hacer la misma mejora sin código: una receta con forma del contenedor antiguo y el kit da el nuevo, y una transferencia en esa receta conserva en el resultado los datos de la pila antigua, incluido su contenido:

```json
{
  "recipes": { "names": ["mypack:backpack_upgrade"] },
  "transfer": { "from": "mypack:backpack:0", "source": "mypack:kit", "take": ["name"] }
}
```

**Cuándo lo rechaza.** El ítem se conserva y la barra de acción dice el motivo: el contenedor equivocado, un destino más pequeño, otra persona lo tiene abierto, el botín aún no se ha sorteado o un terreno que el jugador no puede modificar. Los cofres de vanilla y el almacenamiento de otros mods se abren como siempre.

**Otro almacenamiento.** Una ruta `slots` saca los ítems a través del inventario y los coloca en el bloque nuevo, de modo que el bloque antiguo puede ser un cofre de vanilla, un barril o el almacenamiento de otro mod, y el nuevo también. Una ruta `nbt` traslada los datos guardados tal cual. Eso solo es seguro entre dos bloques que guardan igual, así que la mejora prueba antes el bloque nuevo y rechaza si no conservaría lo que se le da. Las claves que no hacen nada en una ruta se nombran en el registro: `linked`, `fewerSlots`, `strict` y `state` en una ruta `container`, y `linked` y `fewerSlots` en una ruta `nbt`.

**Lo que ve el jugador.** Un rechazo aparece en la barra de acción y el ítem se conserva: «Alguien tiene abierto ese contenedor», «Dos bloques comparten este almacén» para un cofre doble sin `linked: half`, y «Hay algo dentro que no se puede mover». Este último cubre una ruta estricta que se topa con un fluido, un bloque cuyo contenido no se puede sacar o devolver por completo y un destino que no puede guardar lo que había dentro. Un contenedor cuyo botín no se ha sorteado se rechaza en toda ruta salvo que `unopenedLoot` sea `carry`. Trasladar una tabla pendiente exige un destino que también guarde una tabla de botín y, en una ruta `slots`, un bloque que aún no contenga ítems.

**Lo que dice el registro.** Al cargar los ítems, el registro nombra una ruta que nunca puede funcionar: un `fromBlock` o un `toBlock` que no es un contenedor (en una ruta `container`), un bloque que se convierte en sí mismo, un `toBlock` con menos ranuras (entre los contenedores de este cargador), un bloque que no guarda nada, un bloque que son dos bloques y por eso nunca funciona, y un bloque desconocido, que omite la entrada. Una ruta sin `fromBlock` o sin `toBlock` se omite.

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
    "sound": "minecraft:block.note.bell",
    "resonateSound": "minecraft:block.note.chime"
  },
  "variants": { "village_bell": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

Y su blockstate, `assets/mypack/blockstates/village_bell.json`:

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:bell_floor" },
  "variants": {
    "inventory": [{ "model": "mypack:bell_item" }],
    "body": [{ "model": "mypack:bell_body" }],
    "facing": { "north": { "y": 0 }, "east": { "y": 90 }, "south": { "y": 180 }, "west": { "y": 270 } },
    "attachment": {
      "floor": { "model": "mypack:bell_floor" },
      "ceiling": { "model": "mypack:bell_ceiling" },
      "single_wall": { "model": "mypack:bell_wall" },
      "double_wall": { "model": "mypack:bell_between_walls" }
    }
  }
}
```

| Ajuste          | Tipo             | Por defecto                  | Qué hace                                                                                                                                                                                                      |
| --------------- | ---------------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | booleano         | `true`                       | `true` dibuja la parte oscilante a partir de un archivo de modelo propio y la hace oscilar cuando suena la campana. `false` dibuja la campana entera a partir de los modelos del blockstate, sin nada animado |
| `sound`         | nombre de sonido | `minecraft:block.note.bell`  | Se reproduce cuando la campana suena. Vacío suena en silencio                                                                                                                                                 |
| `resonateSound` | nombre de sonido | `minecraft:block.note.chime` | Se reproduce cuando la campana resuena porque hay asaltantes cerca. Vacío resuena en silencio                                                                                                                 |

**Cuelga igual que la campana del propio juego desde 1.14.** Colocada encima de un bloque se apoya en el suelo, girada hacia donde miras; bajo un bloque cuelga del techo; contra una pared cuelga de esa pared, y entre dos paredes cuando el lado opuesto también es sólido. Se cae cuando desaparece lo que la sostiene, y una campana entre dos paredes pasa a ser de una sola pared cuando una de ellas desaparece. Su caja de colisión sigue la de vanilla para cada uno de los cuatro casos, así que `bounds` no se lee.

**Qué la hace sonar.** Usar el lado del cuerpo, por debajo de la viga: en una campana de suelo, las dos caras que cruza su viga; en una de pared, las dos caras junto a la pared; en una de techo, cualquier lado. La parte superior, la inferior y cualquier cosa por encima del cuerpo no hacen nada. Una señal de redstone la hace sonar una vez al activarse, y una flecha, una bola de nieve o cualquier otro proyectil la hace sonar al golpear un lado que una mano podría alcanzar. El cuerpo se balancea alejándose del lado golpeado durante dos segundos y medio; la redstone lo balancea en la dirección hacia la que mira la campana.

**Qué hace un toque.** Los aldeanos a menos de 32 bloques lo oyen y se meten en casa durante quince segundos, hacia la puerta más cercana que conozca su aldea. Cuando hay un asaltante a menos de 32 bloques, la campana resuena un cuarto de segundo después del toque, y dos segundos más tarde todos los asaltantes a menos de 48 bloques brillan durante tres segundos, con partículas de colores junto a la campana en el lado en que se encuentra cada uno. Es asaltante todo lo que envía un [asalto](08-game-modes.md#asaltos), además de los illagers y las brujas del propio juego. Una campana de este tipo es una campana de aldea para todos los asaltos: suena cada vez que llega una oleada sin que haga falta nombrarla en el `bell` del asalto.

**Los modelos.** Una campana no tiene propiedad `blocks`, así que su blockstate se define por `facing` y `attachment`. Con `swing` en `true`, esos modelos dibujan solo el armazón, y la parte que se balancea es una entrada más llamada `body`, modelada en el espacio del bloque donde reposa; se inclina alrededor del punto situado medio bloque hacia dentro y tres cuartos de bloque hacia arriba, como la de vanilla. La entrada `inventory` es el ítem, con armazón y cuerpo juntos. Con `swing` en `false` no hay entrada `body`, y los cuatro modelos del armazón dibujan también la campana.

**El balanceo lo dibuja el cliente.** Un toque llega a los jugadores como un evento de bloque, así que un servidor dedicado balancea la campana para todos los que tengan este mod, y un jugador sin él solo la oye. Los sonidos, la resonancia y el brillo suceden todos en el servidor.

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
    "deny": [-1],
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
  "variants": { "portway": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

| Ajuste             | Tipo                      | Por defecto                       | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| ------------------ | ------------------------- | --------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activateSound`    | nombre de sonido          | `minecraft:block.beacon.activate` | Suena junto al pasaje cuando un jugador lo añade a su lista. Vacío no reproduce nada                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `travelSound`      | nombre de sonido          | `minecraft:block.portal.travel`   | Suena en ambos extremos cuando un jugador viaja. Vacío no reproduce nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `names`            | lista de textos           | vacío                             | Nombres para los pasajes colocados. Cada uno toma un nombre de la lista según su posición, siempre el mismo, salvo que se le haya dado otro. Con una lista de uno, todos se llaman igual                                                                                                                                                                                                                                                                                                                                                       |
| `allow`            | lista de ids de dimensión | vacío                             | Las únicas dimensiones donde este pasaje funciona y cuyos pasajes lista. Vacío permite todas las dimensiones                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `deny`             | lista de ids de dimensión | vacío                             | Dimensiones donde este pasaje no funciona y cuyos pasajes no lista. Prevalece sobre `allow`                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `crossDimension`   | verdadero o falso         | `true`                            | `true`: el menú lista pasajes de todas las dimensiones. `false`: el menú lista solo los pasajes de la misma dimensión                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `gate`             | nombre de puerta          | vacío                             | Una [puerta](06-the-world-2.md#puertas) que el jugador debe haber abierto para activar este pasaje, abrir su menú y viajar a él. Sin ella, la parada aparece bloqueada. Indica la misma puerta en todos los pasajes de una red para bloquear la red entera. Vacío no pide ninguna                                                                                                                                                                                                                                                              |
| `network`          | texto                     | vacío                             | El grupo al que pertenece este pasaje. Un pasaje solo lista y viaja a pasajes de su propia red, y el menú omite el resto. Vacío es la red predeterminada compartida                                                                                                                                                                                                                                                                                                                                                                            |
| `global`           | verdadero, falso o texto  | `false`                           | Con `true` todos los jugadores ven este pasaje en el menú sin activarlo. Con `"toggle"` conserva su propio `scope`, y quien lo colocó o un operador puede cambiarlo a global y de vuelta desde el menú; véase Cambiar el ámbito. Si no, cada jugador ve solo los que ha activado                                                                                                                                                                                                                                                               |
| `scope`            | texto                     | `player`                          | Quién comparte los destinos: `player` guarda una lista por jugador, `team` comparte lo que active un miembro con todo el equipo (un equipo es un bando de la carpeta `<namespace>/teams` del paquete; los jugadores se unen si figuran en su `players`, con `/rdpl team join <nombre>` salvo que el bando ponga `joinable` en false, con `/rdpl team join` a secas al bando más pequeño con `balance`, o por el sorteo de `picks`, véase [Equipos](08-game-modes.md#quién-se-une)), `global` como arriba. Sin equipo se usa una lista personal |
| `tall`             | verdadero o falso         | `false`                           | `true`: dos bloques de alto, como una puerta. `false`: un bloque de alto. Consulta [Altura y orientación](#altura-y-orientación)                                                                                                                                                                                                                                                                                                                                                                                                               |
| `facing`           | verdadero o falso         | `false`                           | `true`: se orienta hacia el jugador que lo coloca, y los viajeros llegan por ese lado. `false`: no gira, y los viajeros llegan sin importar su lado. Consulta [Altura y orientación](#altura-y-orientación)                                                                                                                                                                                                                                                                                                                                    |
| `activateParticle` | nombre de partícula       | vacío                             | Partículas que aparecen en el pasaje cuando un jugador lo añade a su lista, como `minecraft:portal`. Vacío no muestra ninguna                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `travelParticle`   | nombre de partícula       | vacío                             | Partículas donde el jugador sale y donde llega. Vacío no muestra ninguna                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `carry`            | objeto                    | ninguno                           | Lo que acompaña al jugador. Consulta [Llevar consigo](#llevar-consigo)                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `cost`             | objeto                    | gratis                            | Lo que cuesta un viaje, véanse las tablas siguientes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `menu`             | objeto                    | consulta [Menú](#menú)            | Orden inicial del menú de viaje y los iconos de sus botones, véase la tabla del menú más abajo                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

### Costes

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
    "item": { "id": "minecraft:emerald", "amount": 1, "from": "ender" },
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

| Clave       | Tipo              | Por defecto | Qué hace                                                                                                                                                          |
| ----------- | ----------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `amount`    | número entero     | `0`         | Precio fijo de cada viaje                                                                                                                                         |
| `perBlocks` | número entero     | `0`         | Suma uno por cada `perBlocks` bloques de distancia empezados. `0` no suma nada. En un viaje entre dimensiones la distancia cuenta como `0`                        |
| `dimension` | número entero     | `0`         | Se suma cuando el viaje cruza dimensiones                                                                                                                         |
| `max`       | número entero     | `0`         | Precio máximo de esta parte. `0` significa sin límite                                                                                                             |
| `points`    | verdadero o falso | `false`     | Solo en `xp`. `true`: el precio se da en puntos de experiencia. `false`: el precio se da en niveles                                                               |
| `id`        | nombre de ítem    | vacío       | Solo en `item`. Nombre de registro del ítem con el que se paga                                                                                                    |
| `from`      | texto             | `inventory` | Solo `item`. `inventory` toma del inventario principal. `ender` toma también del cofre de Ender del jugador y de los bloques de almacenamiento de Ender que posee |

**Espera.** La espera empieza cuando el jugador llega. Se guarda en el jugador como el momento de juego en que se permite el siguiente viaje, así que sobrevive a un reinicio, y la descripción emergente de cada parada muestra los segundos que faltan. `/rdplserver portway cooldown` la fija o la borra.

### Uso de un pasaje

**Cómo se usa.** Al hacer clic derecho en un pasaje, la parada (dimensión y posición) se añade a la lista propia de ese jugador, que se guarda en el jugador. Si la parada ya estaba en la lista, lo avisa. Después se abre el menú de viaje. Al jugador que no haya abierto la `gate` del pasaje, o que esté en una dimensión que el pasaje excluye, se le avisa y el menú no se abre.

**Cambiar el ámbito.** En un pasaje con `"global": "toggle"`, el botón de ámbito de la parte inferior del menú cambia ese pasaje entre su propio `scope` (`player` o `team`) y global. Solo ven el botón el jugador que colocó el pasaje y los operadores; un pasaje que no colocó ningún jugador, como uno de la generación del mundo, de una plantilla de estructura o de `/setblock`, depende solo de los operadores. El servidor comprueba cada clic. El cambio es gratis y no tiene tiempo de espera. Las listas conservan lo que han aprendido, no se copian ni se borran, y volver a cambiar quita el pasaje de la lista global. Los límites `allow`, `deny` y `crossDimension`, la `network`, la puerta y el coste se aplican a la parada como antes. La elección se guarda con la entidad de bloque del pasaje y no la lleva su objeto al soltarse. `"toggle"` se ignora con un aviso en un objeto de pasaje y en un pasaje cuyo `scope` ya es `global`.

### Nombres de las paradas

**Nombres.** Un pasaje muestra el primero de estos que tenga: un nombre propio, un nombre de `names` o su dimensión y posición. Tiene nombre propio cuando el ítem se renombró en un yunque antes de colocarlo, o cuando una plantilla de estructura o `/setblock` da a su entidad de bloque el texto `Name`. Un nombre tomado de `names` nunca se guarda, así que editar la lista renombra los pasajes ya colocados. No hay pantalla para renombrar.

**Marcadores y paradas gemelas.** Un nombre de `names` puede contener `{biome}`, que se convierte en el nombre del bioma donde está el pasaje, como `Dark Forest`. Cuando dos paradas del menú de un jugador comparten nombre, cada una muestra su posición detrás, como en `Puerta Norte (12, 64, -30)`, y también su dimensión si están en dimensiones distintas.

### Menú

**El menú.** Muestra las paradas del jugador: las propias, las globales y las de equipo como una sola lista, en el orden que el jugador eligió con el botón de orden: por cercanía (primero la dimensión actual, de la más cercana a la más lejana, y luego las demás dimensiones por ID), por nombre de la A a la Z (las paradas sin nombre al final, por posición) o por las encontradas más recientemente (las encontradas antes de esta versión, al final). Se omiten las paradas que excluyen `allow`, `deny` o `crossDimension`, y también las de otra `network`. Una parada cuya `gate`, o cuya dimensión, cierra una [puerta](06-the-world-2.md#puertas) que el jugador no ha abierto, aparece como una barrera marcada como bloqueada, y al elegirla se muestra la negativa. La descripción emergente de cada parada indica lo que costaría el viaje a ese jugador y los segundos de espera que faltan.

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
| `crossDimension` | verdadero o falso | `true`         | `true`: lo que se lleva viaja también entre dimensiones. `false`: no se lleva nada entre dimensiones                                 |

Todo viaje hace que el jugador se apee, y cualquier otra cosa que lo monte se queda atrás.

### Altura y orientación

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "meta": 0 } }
}
```

`tall` hace que el pasaje tenga dos bloques de alto, como una puerta. Para colocarlo hace falta espacio encima, se colocan las dos mitades, y romper cualquiera de ellas quita ambas y suelta un solo pasaje. La parada es la mitad inferior, y usar la superior equivale a usar la inferior. `facing` lo orienta hacia el jugador que lo coloca, lo gira y lo refleja con una plantilla de estructura, y hace que los viajeros lleguen por el lado al que mira, mirando en esa dirección.

El bloque guarda su orientación y su mitad en los metadatos, así que con cualquiera de las dos opciones ocupa una sola variante y las demás de `variants` se ignoran. Su blockstate se indexa por `blocks`, como siempre, más `facing` (`north`, `east`, `south`, `west`) donde se orienta y `half` (`lower`, `upper`) donde es alto. Una plantilla de estructura contiene las dos mitades de un pasaje alto, igual que con una puerta. Un pack que trae su propio blockstate para un pasaje alto necesita además una variante `inventory` en él para el objeto, ya que el objeto usa esa variante y RDPL no deriva ningún modelo de objeto del blockstate de un pack.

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

Definir un bloque o un ítem lo registra. Cómo *se ve* sigue siendo un conjunto normal de archivos de recursos, en las mismas carpetas y con el mismo formato que ya usa Minecraft, bajo tu propio espacio de nombres.

```
assets/mypack/blockstates/ruby_ore.json
assets/mypack/models/block/ruby_ore.json
assets/mypack/models/item/ruby/ruby.json
assets/mypack/textures/blocks/ruby_ore.png
assets/mypack/lang/en_us.lang
```

### Nombrar las variantes

*modelos, blockstates y texturas*

Todo bloque con más de una variante recibe una propiedad llamada `blocks`, cuyos valores son los nombres de variante de la definición. Así, un archivo de bloque que registre `ruby_ore` y `deep_ruby_ore` necesita un blockstate con esas dos variantes:

```json
{
  "variants": {
    "blocks=ruby_ore": { "model": "mypack:ruby_ore" },
    "blocks=deep_ruby_ore": { "model": "mypack:deep_ruby_ore" }
  }
}
```

Un bloque con una sola variante conserva también la propiedad `blocks`, así que su clave sigue siendo `blocks=<name>`, pero solo en los tipos que tienen esa propiedad. Doce tipos gastan todos sus metadatos en su forma, tienen una sola variante y no llevan la propiedad `blocks`, así que se identifican únicamente por sus propias propiedades. [Blockstates por tipo](#blockstates-por-tipo) indica cuál es cuál.

Cuando el bloque tiene propiedades propias, se unen con comas en el orden en que las lista el estado: `blocks=ruby_log,axis=y`, `blocks=ruby_slab,half=bottom`, `blocks=ruby_wall,up=true,north=true`. Un bloque de escaleras no tiene propiedad `blocks`, así que se identifica por `facing=east,half=bottom,shape=straight` y nada más. Dos propiedades se dejan fuera a propósito: la propiedad de variante propia de un muro, y `check_decay` y `decayable` de un bloque de hojas, de modo que las hojas solo necesitan `blocks=ruby_leaves`. Un estandarte no tiene ninguna propiedad de variante, y se identifica por `rotation=0` hasta `15` si está de pie, o por `facing=north` en una pared, lo que cubre [Estandartes](#estandartes).

### Blockstates por tipo

*modelos, blockstates y texturas*

Dos cosas deciden lo que debe contener un archivo de blockstate: si el tipo lleva la propiedad `blocks` y qué propiedades tiene de por sí.

| Tipo                      | Registra                                           | Propiedades del blockstate                                                                                                              | Variantes |
| ------------------------- | -------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------- | --------- |
| `basic`, `ore`, `falling` | un bloque                                          | `blocks`                                                                                                                                | 16        |
| `container`               | un bloque                                          | `blocks`                                                                                                                                | 16        |
| `flower`                  | un bloque                                          | `blocks`                                                                                                                                | 16        |
| `portal`                  | un bloque                                          | `blocks`                                                                                                                                | 16        |
| `portway`                 | un bloque                                          | `blocks`, más `facing` si el bloque define `facing`, y `half` (`lower`, `upper`) si define `tall`                                       | 1         |
| `fence`, `pane`           | un bloque                                          | `blocks`, `north`, `east`, `south`, `west`                                                                                              | 16        |
| `wall`                    | un bloque                                          | `blocks`, `up`, `north`, `east`, `south`, `west`                                                                                        | 16        |
| `slab`                    | dos, `<name>` y `<name>_double`                    | la losa simple `blocks` y `half`; la doble solo `blocks`                                                                                | 8         |
| `log`, `pillar`           | un bloque                                          | `blocks`, `axis`, que es `x`, `y`, `z` o `none`                                                                                         | 4         |
| `carpet`                  | un bloque                                          | `blocks`; el modelo es el `block/carpet` de vanilla, con la textura como `wool`                                                         | 16        |
| `leaves`                  | un bloque                                          | `blocks`                                                                                                                                | 4         |
| `stairs`                  | un bloque                                          | `facing`, `half`, `shape`                                                                                                               | 1         |
| `door`                    | un bloque                                          | `facing`, `half`, `hinge`, `open`                                                                                                       | 1         |
| `trapdoor`                | un bloque                                          | `facing`, `half`, `open`                                                                                                                | 1         |
| `fence_gate`              | un bloque                                          | `facing`, `in_wall`, `open`                                                                                                             | 1         |
| `banner`                  | dos, `<name>` y `<name>_wall`                      | `rotation` de pie, de `0` a `15`; el de pared `facing`                                                                                  | 1         |
| `ladder`, `torch`         | un bloque                                          | `facing`, y una antorcha añade `up` a las cuatro paredes                                                                                | 1         |
| `bell`                    | un bloque                                          | `facing` y `attachment`, que es `floor`, `ceiling`, `single_wall` o `double_wall`, más una entrada `body` para la parte que se balancea | 1         |
| `crop`                    | un bloque                                          | `age`, siempre de `0` a `7`, diga lo que diga `maxAge`                                                                                  | 1         |
| `crop` con `tall`         | `<name>` y `<name>_part1` hasta `_part<parts - 1>` | `age`, siempre de `0` a `7`, en cada bloque                                                                                             | 1         |
| `flower` con `tall`       | `<name>` y `<name>_part1` hasta `_part<parts - 1>` | `blocks` en cada bloque                                                                                                                 | 16        |
| `cane`                    | un bloque                                          | `age`, de `0` a `15`                                                                                                                    | 1         |
| `sapling`                 | un bloque                                          | `stage`, de `0` a uno menos que `stages`                                                                                                | 1         |
| `vine`                    | un bloque                                          | `up`, `north`, `east`, `south`, `west`, y solo multipart                                                                                | 1         |

Cuatro propiedades se eliminan por ti, así que escribe las claves sin ellas: `powered` en puertas y puertas de valla, `variant` en muros, y `check_decay` y `decayable` en hojas.

Un cultivo conserva los ocho valores de `age` de vanilla sea cual sea `maxAge`, ya que `maxAge` solo decide hasta dónde crece, así que su blockstate escribe siempre de `age=0` a `age=7`. Los bloques de parte de un cultivo alto siguen la misma regla: cada `<name>_part1`, `<name>_part2` y así sucesivamente tiene su propio blockstate, con `age=0` a `age=7`, y modelos llamados `<name>_part<n>_stage<age>`. Consulta [Plantas altas](#plantas-altas).

Dos tipos registran un segundo bloque. El `<name>_double` de una losa necesita su propio blockstate, definido por `blocks` sin `half`, y nunca recibe un ítem propio. El `<name>_wall` de un estandarte se explica en [Estandartes](#estandartes).

**Vine es el único tipo que no puede usar el formato de Forge**, ya que `forge_marker` no admite multipart, así que su blockstate es una lista `multipart` de vanilla normal con la textura incluida en el modelo.

**El formato de Forge es más corto, y es el que usa el pack de ejemplo.** Un blockstate de vanilla escribe cada combinación como una clave propia, que para las escaleras son cuarenta. Con `"forge_marker": 1` el archivo lista cada propiedad una sola vez y el juego las combina, de modo que esos mismos cuarenta estados son once entradas:

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "stairs",
    "textures": {
      "bottom": "mypack:blocks/ruby_brick",
      "top": "mypack:blocks/ruby_brick",
      "side": "mypack:blocks/ruby_brick"
    },
    "uvlock": true
  },
  "variants": {
    "inventory": [{}],
    "facing": { "east": { "y": 0 }, "south": { "y": 90 }, "west": { "y": 180 }, "north": { "y": 270 } },
    "half": { "bottom": {}, "top": { "x": 180 } },
    "shape": {
      "straight": {},
      "inner_left": { "model": "inner_stairs" },
      "inner_right": { "model": "inner_stairs" },
      "outer_left": { "model": "outer_stairs" },
      "outer_right": { "model": "outer_stairs" }
    }
  }
}
```

`defaults` se fusiona en cada entrada, un nombre de modelo sin más como `stairs` significa `minecraft:block/stairs`, e `inventory` es el modelo que usa el ítem que llevas en la mano. Los tres modelos padre de escaleras, `stairs`, `inner_stairs` y `outer_stairs`, aceptan las texturas `bottom`, `top` y `side`.

**Los tipos conectables añaden un submodelo por lado.** Una valla, un panel o un muro tiene un booleano por dirección, y un `true` pega otro modelo al poste en lugar de sustituirlo:

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "fence_post",
    "textures": { "texture": "mypack:blocks/ruby_planks" },
    "uvlock": true
  },
  "variants": {
    "blocks": {
      "oak": { "textures": { "texture": "mypack:blocks/ruby_planks" } },
      "birch": { "textures": { "texture": "mypack:blocks/pale_planks" } }
    },
    "north": { "true": { "submodel": { "north": { "model": "fence_side", "uvlock": true } } }, "false": {} },
    "east": { "true": { "submodel": { "east": { "model": "fence_side", "y": 90, "uvlock": true } } }, "false": {} },
    "south": { "true": { "submodel": { "south": { "model": "fence_side", "y": 180, "uvlock": true } } }, "false": {} },
    "west": { "true": { "submodel": { "west": { "model": "fence_side", "y": 270, "uvlock": true } } }, "false": {} }
  }
}
```

Los modelos padre son `fence_post` y `fence_side` con una `texture`; `wall_post` y `wall_side` con un `wall`, más `block` para el caso sin poste; y `pane_post`, `pane_side`, `pane_side_alt`, `pane_noside` y `pane_noside_alt` con un `pane` y un `edge`. Todos ellos necesitan `"uvlock": true`.

Los demás aceptan un único modelo padre. `cube_all` acepta un `all`, y es lo que quiere un bloque `basic`, `ore`, `falling` o `leaves`. `cube_column` acepta un `end` y un `side`, que es un `log`, girado según `axis`. `cross` acepta un `cross` y es lo que quiere un `flower`, `cane` o `sapling`; un `crop` usa sus propios modelos por etapa. Una losa necesita dos modelos propios, una mitad inferior y una superior, ya que se dibuja como una forma y no como un cubo.

**El pack de ejemplo es la referencia práctica.** [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) incluye una definición, un blockstate y modelos para cada tipo de la tabla anterior, tanto en el formato de vanilla como en el de Forge, así que una forma que no resulta obvia es más rápida de copiar que de deducir.

### Modelos de ítems

*modelos, blockstates y texturas*

Por defecto el ítem usa lo que el blockstate le dé a esa variante, así que no hace falta nada más. Si pones `"itemModel": "item"` en el bloque, buscará en su lugar su propio archivo, en `models/item/<block>/<variant>.json`.

Los ítems siempre funcionan de esta segunda manera, porque todo ítem de un pack tiene subtipos:

```
assets/mypack/models/item/ruby/ruby.json
assets/mypack/models/item/ruby/polished_ruby.json
```

La ruta es el nombre de registro del ítem y después el nombre de la variante.

Los fluidos no necesitan ningún modelo: se genera uno a partir de las texturas `still` y `flow`.

### Puertas, trampillas y puertas de valla

*modelos, blockstates y texturas*

Los tres gastan todos sus metadatos en la forma que adoptan, así que cada uno es una única variante, y cada uno tiene algunas cosas que conviene saber antes de escribir los archivos.

**No llevan propiedad `blocks`**, así que sus blockstates se identifican solo por la forma: `facing=east,half=lower,hinge=left,open=false` para una puerta, `facing=north,half=bottom,open=false` para una trampilla, `facing=south,in_wall=false,open=false` para una puerta de valla. Son 32 claves, 16 y 16.

**`powered` se omite en puertas y puertas de valla.** Ambos lo tienen de verdad, y de otro modo duplicarían sus blockstates por un eje que no cambia nada visible. Se elimina por ti, exactamente como el juego lo elimina de sus propias puertas y puertas de valla, así que escribe las claves sin él. Las trampillas nunca lo tuvieron.

**Apunta los modelos a los padres que aceptan texturas**, no a los de vanilla ya terminados:

| Tipo         | Modelos padre                                                                                        |
| ------------ | ---------------------------------------------------------------------------------------------------- |
| `door`       | `block/door_bottom`, `block/door_bottom_rh`, `block/door_top`, `block/door_top_rh`                   |
| `trapdoor`   | `block/trapdoor_bottom`, `block/trapdoor_top`, `block/trapdoor_open`                                 |
| `fence_gate` | `block/fence_gate_closed`, `block/fence_gate_open`, `block/wall_gate_closed`, `block/wall_gate_open` |

Una puerta acepta dos texturas, `bottom` y `top`; las otras dos aceptan una, `texture`. Los dos modelos de la parte superior de la puerta usan `bottom` para cubrir su borde superior, así que declara ambas en los cuatro archivos aunque los de arriba parezcan necesitar solo una. Las variantes de puerta de valla necesitan `"uvlock": true`, como las del propio juego.

**Sus texturas usan todos los píxeles, y esta es la que pilla a la gente.** Las caras anchas de una puerta se mapean con `[0, 0, 16, 16]`, la imagen entera, y sus bordes estrechos y su parte superior e inferior salen del mismo cuadrado: las columnas de 0 a 3 para los lados, de 13 a 16 para arriba y abajo. Una trampilla es igual: sus caras planas son la imagen entera y sus cuatro cantos se toman de las filas de 13 a 16.

Así que no dejes ningún margen vacío. Si dejas libres unas columnas en un borde pensando que la forma es más estrecha que el archivo, abres una rendija de lado a lado en mitad de la cara y pierdes por completo la parte superior e inferior. Dibuja en su lugar el marco o los largueros en esos píxeles del borde, y se leerán como remate en los bordes del propio bloque.

**Sus ítems difieren según el tipo.** El de una puerta es un sprite plano, `item/generated` sobre su propio `textures/items/<name>.png`, ya que una puerta en la mano se dibuja como una imagen y no como una forma. El de una trampilla y el de una puerta de valla tienen como padre un modelo de bloque, la mitad inferior y la puerta cerrada, que es lo que hace el juego con los suyos.

Los tres aceptan el `material` que les des. Una puerta de valla se construye sobre un bloque que se fija a la madera, así que este mod devuelve el material al tuyo al registrarla, y una puerta de valla de piedra se mina con un pico como la piedra que dice ser.

### Estandartes

*modelos, blockstates y texturas*

Un estandarte es el único tipo en el que la forma del bloque y la forma del modelo se separan, así que merece explicarse por completo.

**Registra dos bloques.** Una definición te da el estandarte de pie con tu propio nombre y un segundo bloque llamado `<name>_wall` para el colgado. Ambos necesitan un blockstate; solo el de pie recibe un ítem, y ese ítem decide cuál de los dos coloca: de pie cuando haces clic en la parte superior de un bloque y de pared cuando haces clic en un lado. Nunca colocas directamente el bloque de pared y no necesita ítem propio.

**El de pie necesita un blockstate de Forge.** Su propiedad es `rotation`, que va de `0` a `15`, porque un estandarte gira en dieciseisavos y no en cuartos. Un blockstate de vanilla no puede expresarlo: su `y` pasa por `ModelRotation`, que solo acepta 0, 90, 180 y 270 y lanza una excepción con cualquier otro valor. El formato de Forge admite cualquier ángulo, así que las dieciséis entradas se escriben como una transformación:

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:my_banner" },
  "variants": {
    "rotation": {
      "0": { "transform": { "rotation": { "y": 0 } } },
      "1": { "transform": { "rotation": { "y": -22.5 } } }
    }
  }
}
```

…y así hasta `15`, cada una `-22.5` grados más allá. El signo coincide con el de los estandartes del propio juego, que giran en menos la rotación. Construye el modelo mirando al sur, ya que ahí es donde acaba apuntando un estandarte colocado por un jugador que mira al sur. El bloque de pared es un blockstate de vanilla normal con las cuatro entradas habituales de `facing` a 0, 90, 180 y 270, ya que no tiene nada de fraccionario.

**Un pack portado de la línea moderna recibe estos archivos generados.** Cuando un estandarte de la línea moderna no tiene blockstate de 1.12.2, el port genera el de pie con las dieciséis entradas `rotation` mostradas arriba, un blockstate `<name>_wall` con las cuatro entradas `facing`, y un modelo de ítem plano a partir de la textura del estandarte, y lo anota en el registro del port. Un blockstate que envíes tú se deja como está.

**El modelo mide casi dos bloques de alto.** Un estandarte ocupa un bloque para la colocación y la colisión, pero se dibuja muy por fuera de él, y un modelo que se detiene en la parte superior de su propio bloque se ve raquítico. Conviene copiar exactamente las proporciones de vanilla, en dieciseisavos de bloque:

| Parte            | Desde  | Hasta   |
| ---------------- | ------ | ------- |
| Poste            | `0`    | `28`    |
| Travesaño        | `28`   | `29.33` |
| Tela             | `2.67` | `29.33` |
| Ancho de la tela | `1.33` | `14.67` |
| Tela de pared    | `-13`  | `13.67` |

Así que un estandarte de pie llega hasta `29.33`, casi dos bloques, y un estandarte de pared cuelga trece dieciseisavos *por debajo* del bloque que lo sostiene. Los elementos del modelo pueden ir de `-16` a `32`, de modo que ambos caben. La forma de pared no tiene poste ni travesaño, solo tela.

**La tela es el doble de alta que de ancha, y tu textura también tiene que serlo.** Esa cara mide `13.33` por `26.67`. Si mapeas una textura cuadrada sobre ella, el diseño se aplasta a la mitad de su altura. Las texturas de bloque no pueden ser el doble de altas que de anchas, ya que cualquier cosa no cuadrada se interpreta como una animación, así que la solución es una hoja cuadrada más grande con la tela en una parte de ella: un archivo de 32×32 que contenga la tela como una región de 16×32, direccionada como `"uv": [0, 0, 8, 16]`, con las tiras del poste y el travesaño en el espacio contiguo. Las coordenadas UV siempre van de 0 a 16 sea cual sea la resolución del archivo, así que los mismos números sirven con cualquier tamaño.

**Su ítem necesita un modelo propio.** Un ítem que hereda un modelo tan alto se saldrá de su ranura a la escala habitual de bloque, así que dale a `models/item/<name>.json` un bloque `display` propio con la escala reducida y todo el conjunto trasladado de vuelta al encuadre.

**No tiene colores ni patrones.** Un estandarte de pack no tiene entidad de bloque, así que nada guarda la lista de capas que los estandartes de vanilla conservan en la suya. El diseño es la textura, igual que el aspecto de una puerta es su textura, y una definición es un estandarte. Teñirlo y apilarle patrones no es algo a lo que un pack pueda llegar.

**Acepta el `material` que le des.** El bloque sobre el que se construye se fija a la madera, así que este mod devuelve el material al tuyo al registrarlo, y un estandarte de piedra se mina con un pico como la piedra que dice ser.

### Texturas escritas como mapas de píxeles

*modelos, blockstates y texturas*

Una textura puede ser un archivo JSON en lugar de un PNG. Colócalo donde habría ido el PNG, con `.json` añadido al final del nombre completo, de modo que `textures/blocks/panel.png.json` responde a toda petición de `textures/blocks/panel.png`. Nada más cambia: los modelos apuntan a `mypack:blocks/panel` como siempre, y el atlas, los mipmaps y un `.mcmeta` de animación funcionan, porque lo que recibe el juego sigue siendo un PNG. Las capas comprimidas son mapas de píxeles que RDPL genera en memoria a partir de la textura base, y un PNG del paquete en la ruta de textura de la capa sustituye al generado.

```json
{
  "extends": "mypack:textures/blocks/panel_template",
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

| Clave     | Obligatorio     | Valor                    | Por defecto | Qué hace                                                                     |
| --------- | --------------- | ------------------------ | ----------- | ---------------------------------------------------------------------------- |
| `size`    | sí, o heredada  | `anchoxalto`             |             | Cuántos píxeles de ancho y de alto                                           |
| `rows`    | sí, o heredadas | lista de texto           |             | Una cadena por fila de píxeles, un carácter por píxel, de arriba abajo       |
| `palette` | sí, o heredada  | objeto                   |             | Un carácter para cada color, `#RRGGBB` o `#AARRGGBB`                         |
| `extends` | no              | otro mapa de píxeles     |             | El mapa del que parte este                                                   |
| `tint`    | no              | objeto con `from` y `to` |             | Recolorea todo lo heredado a lo largo de una rampa entre dos colores         |
| `notes`   | no              | objeto                   |             | Un carácter con una línea que dice para qué sirve, heredada y nunca dibujada |

**No hay ningún nombre que declarar.** La propia ruta del archivo es su nombre, exactamente como la de un PNG, así que un mapa en `assets/mypack/textures/blocks/panel.png.json` es `mypack:blocks/panel` en un modelo, y un mapa en `assets/mypack/textures/items/gem.png.json` es `mypack:items/gem` en un modelo de ítem. Nada apunta a un mapa de píxeles de forma especial; un bloque o un ítem nombra su textura como siempre y nunca llega a saber cuál de las dos recibió. Eso significa también que las carpetas de bloques y de ítems siguen separadas, como con los PNG: `textures/blocks/gem.png.json` y `textures/items/gem.png.json` son dos texturas distintas y se guardan en caché como dos archivos distintos.

**Cualquier tamaño**, hasta 4096 por lado, y los dos lados no tienen por qué coincidir. `16x16` es una cara de bloque normal, `16x32` es el tipo de tira alta que quiere la mitad de una puerta o una animación. El tamaño se comprueba en lugar de adivinarse: da una fila por cada línea de píxeles y un carácter por cada píxel de ancho, o el mapa se rechaza y el registro indica la fila y lo que encontró. Un carácter sin color en la paleta se deja transparente, así que `.` o un espacio es un hueco.

**Las plantillas son lo importante.** `extends` nombra otro mapa de píxeles, como `namespace:path` o una ruta sin más dentro del mismo pack, y el archivo que lo extiende hereda su `size`, sus `rows` y su `palette`. Lo que nombre por sí mismo prevalece, y no necesita nombrarlo todo, así que una variante entera puede ser un puñado de colores:

```json
{
  "extends": "mypack:textures/blocks/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

Eso es una segunda textura completa: la misma forma en púrpura, y si algún día se redibuja la forma en la plantilla, todas las variantes la siguen. Una variante puede en cambio dar sus propias `rows` y conservar la paleta de la plantilla, que es lo contrario: los mismos colores con un patrón distinto. La herencia llega hasta ocho niveles, un bucle se detecta y se notifica, y un mapa que nombra una plantilla que nada proporciona se notifica en lugar de dibujarse en blanco.

**Cuál de dos texturas es la plantilla** lo decide cuál contiene más distinciones, no cuál se dibujó primero. Una variante da un color a cada carácter, así que todo píxel que la plantilla llama con el mismo carácter sale del mismo color en la variante. Por eso un mineral dibujado sobre piedra no puede heredar las `rows` de la piedra: la piedra llama piedra normal a las posiciones de las motas, y nada de lo que pueda escribir una variante separa un carácter en dos. Dale la vuelta y funciona. Haz que el mineral sea la plantilla, de modo que los tonos de piedra y los del mineral tengan cada uno sus propios caracteres, y un segundo mineral son cuatro colores:

```json
{
  "extends": "mypack:textures/blocks/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

Una variante que de verdad quiera un patrón distinto da sus propias `rows`, como más arriba, y entonces hereda solo la paleta. Merece la pena cuando lo importante son los colores y la forma es incidental; cuando lo importante es la forma, pon la forma en la plantilla y deja que las variantes nombren los colores.

**Una plantilla no tiene por qué ser una textura.** Un mapa solo se sirve al juego cuando su ruta termina en `.png`, así que una plantilla en `textures/blocks/ore_template.json` es invisible para el juego y existe únicamente para ser extendida, mientras que una en `textures/blocks/ore_template.png.json` respondería también a las peticiones de `ore_template.png`. Nombra una forma compartida sin el `.png` y nada podrá pedirla por accidente.

**Una plantilla puede ser una imagen real en lugar de un mapa.** Apunta `extends` a un PNG que proporcione cualquier pack o el propio juego y la paleta cambia de significado: las claves pasan a ser los colores que ya hay en esa imagen y los valores, los colores que se ponen en su lugar. No se traza nada y no se escriben `rows`, así que un pack puede recolorear una textura de vanilla o de un mod donde está:

```json
{
  "extends": "minecraft:textures/blocks/coal_ore.png",
  "palette": {
    "#3F3F3F": "#C4353F",
    "#343434": "#8E2029",
    "#373737": "#A32A33",
    "#454545": "#DE5F68"
  }
}
```

Eso es un mineral de rubí sobre la propia piedra de vanilla: los cuatro tonos de las motas se cambian y todos los demás píxeles se dejan como estaban. Un color que la imagen no contiene simplemente nunca coincide, y el tamaño sale de la imagen a menos que indiques uno, que entonces debe concordar.

`extends` prefiere un mapa de píxeles: busca primero el mapa en esa ruta y solo recurre a la imagen cuando ningún pack lo proporciona. Un nombre que no es ni lo uno ni lo otro se notifica en lugar de dibujarse en blanco. Construir sobre una imagen es trabajo del lado del cliente, ya que se leen los recursos del propio juego, así que un servidor dedicado nunca lo hace.

**Una plantilla puede teñirse en lugar de repintarse.** `tint` nombra dos colores y recolorea todo lo que el mapa hereda a lo largo de la rampa entre ellos. El brillo de cada color heredado es su posición en esa rampa, de modo que el negro cae en `from`, el blanco cae en `to` y cada tono intermedio se mezcla en proporción. La transparencia no se toca. Eso hace que una plantilla en escala de grises más dos colores sea una variante completa:

```json
{
  "extends": "mypack:textures/items/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` puede omitirse, en cuyo caso es negro y el tinte se convierte en una multiplicación normal, con la misma forma que un `tintindex` en el momento de renderizar. La diferencia es que este se dibuja una sola vez en el PNG y se guarda en caché, así que no cuesta nada por fotograma y llega a una textura que nada tiñe, pero tampoco puede seguir a un bioma como lo hacen `grass` o `foliage`.

La plantilla sigue siendo un mapa normal: ábrela, mírala y se dibuja con el gris que es. Ambos colores aceptan `#RRGGBB`, `#AARRGGBB` o un `0x` inicial, y un valor que no sea ninguno de ellos deja el mapa sin dibujar en lugar de dibujarlo con el color equivocado. Un tinte se hereda como todo lo demás y gana el primero de la cadena, así que el tinte propio de una variante prevalece sobre el del mapa que extiende. También funciona con una plantilla de imagen, donde se aplica después de los cambios de color de la paleta.

**Un tinte es una rampa entre dos colores**, así que solo sirve para una textura cuyos tonos estén en una. Una forma con dos regiones sin relación, como la piedra de un mineral frente a sus motas, no lo es, y necesita en cambio su paleta escrita por completo.

**Saber qué significan los caracteres de una plantilla** es la parte incómoda de extender una, y para eso está el bloque `notes` de arriba: un carácter con una línea breve, heredada igual que la paleta y nunca dibujada. Etiqueta los caracteres de una plantilla y quien la extienda sabrá cuáles sobrescribir.

`/rdpl pixelmap <namespace:path>` informa entonces de cómo quedó realmente un mapa, que es la manera fiable de escribir una variante sin abrir todos los archivos de la cadena:

```
oretest:textures/blocks/ruby_ore.png is 16x16
  built from oretest:textures/blocks/ruby_ore.png.json
  built from oretest:textures/blocks/gem_ore.png.json
  rows come from oretest:textures/blocks/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  ore body, most of every lump
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  ore shadow, the darkest tone
  a  #747474  86 pixel(s)  set by gem_ore.png.json   stone, the commonest tone
```

Cada carácter aparece con su color, cuántos píxeles cubre, qué archivo de la cadena lo definió y para qué dice ese archivo que sirve. La ruta puede darse en la forma corta, `mypack:blocks/panel`, o completa. Un carácter que muestra 0 píxeles es uno que la paleta nombra y que las filas nunca usan, lo que suele ser un error tipográfico en una fila.

**Las imágenes dibujadas se guardan en disco** en `rdploader/pixelmap-cache`, bajo una carpeta por espacio de nombres y con el nombre de la textura seguido de un hash de su origen. El hash abarca toda la cadena, el propio mapa y cada plantilla por encima de él, así que editar una plantilla cambia la marca de todas las variantes que heredan de ella y todas se redibujan. Cuando un mapa se redibuja, sus archivos anteriores se eliminan.

La carpeta también se recorre cada vez que se examinan los packs, y se elimina toda imagen cuyo mapa ya no proporcione ningún pack, junto con cualquier carpeta que quede vacía. Renombra una textura, quita un pack o borra un mapa y su imagen en caché desaparece con él en lugar de quedarse ahí para siempre. Borrar la carpeta entera no cuesta más que el tiempo de volver a dibujarlas, y se omite al examinar los packs, así que nunca se confunde con un pack.

Un PNG siempre gana. Si existen `panel.png` y `panel.png.json`, se sirve el PNG y el mapa nunca se dibuja, así que una textura generada se puede sustituir más adelante por una pintada sin cambiar nada de lo que apunta a ella.

**Nadie tiene que escribir estos archivos a mano.** El repositorio incluye scripts para todo el proceso en [`pixelmap/`](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/tree/1.12.2-1.0-Release/pixelmap): `png_to_pixelmap.py` convierte un PNG en un mapa, `convert_pack.py` lo hace con todas las texturas que contiene un pack, y `verify_pack.py` dibuja los mapas de un pack convertido y los compara con los PNG de los que salieron, de modo que se puede confiar en una conversión antes de apartar los originales.

### Trampas que conviene conocer

*modelos, blockstates y texturas*

**Un blockstate que nombra un modelo de vanilla sin más hereda también las texturas de vanilla.** `normal_torch`, `ladder`, `wooden_door_*` y `wheat_stage*` llevan todos sus propias texturas, así que un bloque que apunte a uno de ellos obtiene el aspecto de vanilla pongas lo que pongas en el blockstate. Los modelos padre como `cube_all`, `cross` y `block/crop` toman sus texturas del blockstate y se portan bien, igual que los modelos padre de puerta, trampilla y puerta de valla indicados en [Puertas, trampillas y puertas de valla](#puertas-trampillas-y-puertas-de-valla).

**`forge_marker: 1` no admite multipart.** El blockstate de una enredadera tiene que ser un multipart de vanilla normal, con las texturas incluidas en el modelo en lugar de pasadas desde fuera.

**Los nombres salen del archivo de idioma, y un bloque necesita DOS.** Un bloque o un ítem muestra una clave en bruto hasta que `lang/en_us.lang` le da un nombre. El ítem que sostienes y colocas se identifica por el nombre de registro del bloque seguido de la variante, `tile.mypack:ruby_ore.ruby_ore.name=Ruby Ore`, y esa es la que más packs recuerdan. El BLOQUE en sí se identifica solo por el nombre de registro, `tile.mypack:ruby_ore.name=Ruby Ore`, y es lo que lee cualquier cosa que le pida su nombre al bloque colocado, como el título de la pantalla de un contenedor. Escribe las dos, o el ítem se leerá bien en tu mano mientras que la pantalla que abre tendrá el título en blanco.

**Los tipos de variante única se nombran dos veces.** Un bloque que puede contener varias variantes se identifica solo por su nombre de registro, como arriba. Un bloque cuyos metadatos van todos a su forma añade detrás el nombre de la variante, así que una puerta definida en `blocks/my_door.json` con una variante llamada `my_door` es `tile.mypack:my_door.my_door.name=My Door`. Eso abarca `door`, `trapdoor`, `fence_gate`, `banner`, `stairs`, `ladder`, `torch`, `crop`, `cane`, `sapling` y `vine`. Cuando un tipo así tiene un ítem propio, como una puerta y un estandarte, necesita la misma clave otra vez bajo `item.` en lugar de `tile.`.

## Hacer que vanilla trate bien tu bloque

*bloques e ítems*

Vanilla comprueba sus propios bloques por identidad en una docena de sitios, así que un bloque de pack que obviamente debería funcionar a menudo no lo hace. Dos claves lo resuelven.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "meta": 0, "hardness": 0.6 } }
}
```

**`plantTypes`** lista los tipos de planta de Forge que admite tu bloque, de modo que se puedan plantar en él brotes, cultivos y flores.

**`behavesAs`** hace que vanilla trate tu bloque como uno de los suyos:

| Valor     | Qué hace                                                                                                                |
| --------- | ----------------------------------------------------------------------------------------------------------------------- |
| `till`    | Una azada lo convierte en tierra de cultivo                                                                             |
| `path`    | Una pala lo convierte en un camino de tierra                                                                            |
| `bush`    | Se pueden plantar en él flores, hierba y brotes, y se mantienen, como en la tierra. Equivale a `plains` en `plantTypes` |
| `animals` | Los animales aparecen en él con luz, como en la hierba                                                                  |

### Escudos de aparición y clima

Un bloque puede impedir que aparezcan mobs a su alrededor, mantener el clima alejado del suelo que lo rodea, o ambas cosas.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "meta": 0, "hardness": 2.0 } }
}
```

**`blocksSpawns`** detiene la aparición natural en un cubo alrededor del bloque, a `radius` bloques en todas direcciones, incluidas arriba y abajo. Los generadores, los huevos de aparición, los comandos y la cría siguen funcionando. Empieza en cuanto se coloca el bloque y se detiene al romperlo.

| Clave      | Valor                       | Por defecto | Qué hace                                                                                         |
| ---------- | --------------------------- | ----------- | ------------------------------------------------------------------------------------------------ |
| `radius`   | 1 a 128                     | 32          | Hasta dónde llega el bloque                                                                      |
| `mobs`     | `hostile`, `passive`, `all` | `hostile`   | Qué mobs se detienen: monstruos, todo lo demás, o ambos                                          |
| `entities` | lista de ids de entidad     | ninguno     | Detiene solo estos, siempre dentro de `mobs`. Un id desconocido se registra en el log y se omite |

**`blocksWeather`** mantiene la lluvia y la nieve fuera de cada columna dentro de `radius` bloques a lo ancho, a cualquier altura. Allí no se acumula nieve, ni la estacional, el agua no se congela, los calderos no se llenan y los rayos no caen. Los jugadores con RDPL no ven llover ni nevar allí y no oyen la lluvia. La nieve que ya está en el suelo sigue derritiéndose. Una dimensión con su propio renderizador de clima sigue dibujando allí su lluvia.

| Clave    | Valor   | Por defecto | Qué hace                           |
| -------- | ------- | ----------- | ---------------------------------- |
| `radius` | 1 a 128 | 32          | Cuántos bloques a lo ancho alcanza |

[Contenido](../../HOWTO.md#español) · [← Anterior](02-how-packs-work.md) · [Siguiente →](03-blocks-and-items-2.md)
