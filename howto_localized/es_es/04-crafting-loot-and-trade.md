[Contenido](../../HOWTO.md#español) · [← Anterior](03-blocks-and-items-2.md) · [Siguiente →](05-creatures-and-hazards.md)

# Fabricación, botín y comercio

## Bloques e ítems desactivados

*fabricación, botín y comercio*

`<namespace>/disabled/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Saca bloques e ítems del juego sin quitarles el registro, de modo que los mundos conservan sus ids y borrar el archivo lo devuelve todo. El contenido de vanilla, de mods y de packs se trata por igual, incluidos los bloques e ítems del propio pack, y un bloque desactivado desactiva su ítem igual que un ítem desactivado desactiva su bloque.

```json
{
  "requires": ["thermal"],
  "names": ["thermal:tin_ore", "thermal:deepslate_tin_ore", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "tags": ["forge:ores/tin"],
  "hideOnly": false,
  "untag": ["minecraft:stick"],
  "fluids": ["minecraft:water"],
  "withPlacedForm": true,
  "bridges": true
}
```

| Clave            | Obligatorio | Valor                                  | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ---------------- | ----------- | -------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | no          | lista de nombres de bloques e ítems    | ninguno     | Qué se desactiva. Un nombre que termina en `*` coincide con todos los nombres que empiecen por el resto. `"@tab:building_blocks"` coincide con cada ítem de esa pestaña del modo creativo, escrita con el id de la pestaña tras `@tab:` (sin espacio de nombres equivale a `minecraft`); una pestaña desconocida registra un error que lista las pestañas conocidas y no coincide con nada. `"*"` por sí solo significa todo                                                                                                                                                                                                                  |
| `namespaces`     | no          | lista de ids de mods                   | ninguno     | Todos los bloques e ítems del mod                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `tags`           | no          | lista de nombres de etiquetas          | ninguno     | Todos los ítems de la etiqueta de ítems y todos los bloques de la etiqueta de bloques con ese nombre, y ambas etiquetas quedan vacías. Se admite un `#` inicial                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `hideOnly`       | no          | `true` o `false`                       | `false`     | `true` hace que este archivo oculte lo que lista solo en JEI. Esos bloques e ítems siguen pudiéndose fabricar, colocar y usar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `untag`          | no          | lista de nombres de bloques e ítems    | ninguno     | Saca los ítems listados de todas las etiquetas de ítems al cargar. Siguen en juego, a diferencia de los desactivados. Los nombres se escriben como en `names`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `hideCategories` | no          | lista de ids de tipos de receta de JEI | ninguno     | Categorías de receta de JEI que se ocultan, por el id que JEI da a la categoría, como `minecraft:smelting` para las recetas de horno. Cada categoría listada desaparece de JEI y HEI, con sus recetas. Se lee de cada archivo, sea cual sea lo que diga `hideOnly`, y no cambia nada para el propio juego. Un id que no es válido o que ningún plugin cargado registra se registra como error ("Disabled file hides JEI category") y la categoría se muestra como antes. No hace nada sin JEI o HEI. Un pack que oculta categorías sin un archivo desactivado lo hace en un [archivo de visor](10-other-mods.md#archivos-de-visor-de-recetas) |
| `fluids`         | no          | lista de nombres de fluidos            | ninguno     | Saca los fluidos listados de todas las etiquetas de fluidos al cargar. Siguen en juego                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `requires`       | no          | lista de ids de mods                   | ninguno     | El archivo se omite salvo que estén cargados todos. Las entradas `config:` y `file:` funcionan como en el resto de sitios                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `withPlacedForm` | no          | `true` o `false`                       | `false`     | `true` también desactiva, para cada ítem que selecciona este archivo, el ítem con el que se coloca. Un bloque colocado que solo se elige por una etiqueta de ítem no está en la etiqueta de bloques desactivados                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `bridges`        | no          | `true` o `false`                       | `false`     | `true` también quita cualquier receta cuyos datos nombren un ítem desactivado como resultado, o solo los ítems desactivados en una ranura, lo que alcanza a los tipos de receta de otros mods. Un solo archivo que lo establezca lo activa para todos los archivos de desactivación                                                                                                                                                                                                                                                                                                                                                           |
| `dimensions`     | no          | lista de dimensiones                   | ninguna     | Limita lo que el archivo desactiva para usar, colocar, recoger y el barrido a estas dimensiones, por nombre como `the_nether` o por id completo como `minecraft:the_nether`. Las recetas, el botín y los comercios siguen desactivados en todas partes. Un archivo sin él desactiva en todas partes                                                                                                                                                                                                                                                                                                                                           |

Un bloque o ítem desactivado:

- desaparece de todas las pestañas creativas y de la pestaña de búsqueda, y queda oculto en JEI
- no tiene ninguna receta que lo fabrique o lo use: se van todas las recetas de cualquier tipo que lo tengan como resultado, ya sean de fabricación, cocción, cortapiedras o herrería, y también toda receta con una ranura que solo él pueda ocupar. Una ranura que admite además otra cosa conserva su receta, y una ranura de etiqueta simplemente la pierde junto con la etiqueta
- se retira de todas las etiquetas de ítems y de bloques, y figura en su lugar en `resourcedatapackloader:disabled`
- se elimina de toda tirada de botín, ya sea de cofres, mobs o pesca, de los drops de bloques y de los comercios de aldeanos y del comerciante errante, y una pila suya que se suelte se desvanece
- no se puede colocar, usar, blandir ni recoger, y la pila que se lleva en la mano se elimina cuando un jugador lo intenta
- se elimina allí donde aparezca una pila suya: del inventario y del cofre de Ender de un jugador al iniciar sesión y cada segundo después, de cualquier contenedor cuando un jugador lo abre, y de cofres y otros inventarios cuando se carga su chunk
- se retira del mundo allí donde esté colocado: cada bloque suyo se convierte en aire, con su entidad de bloque, cuando se carga su chunk

Para cambiar los bloques colocados por otra cosa en lugar de eliminarlos, dales una línea `blockReplacements` como `thermal:tin_ore=minecraft:stone` en la plantilla de mundo, consulta [Sustituciones](09-control-1.md#sustituciones). Un bloque que el proceso de sustitución cambia queda a cargo de este. Las recetas que otro mod guarda dentro de sus propias máquinas pertenecen a ese mod y no se alcanzan. Ocultar de las pestañas creativas y de JEI ocurre en el cliente, así que un cliente vanilla sigue mostrando el ítem. `content.disabled` en la configuración desactiva la carpeta.

Para vaciar una etiqueta mientras sus ítems siguen en juego, usa en su lugar un archivo de etiqueta con `"replace": true` y un `"values": []` vacío, consulta [Etiquetas](03-blocks-and-items-2.md#etiquetas).

## Bloqueos de ítems

*fabricación, botín y comercio*

`<namespace>/item_locks/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Oculta ítems en las pestañas creativas, la búsqueda creativa y JEI de un jugador hasta que consigue un logro.

```json
{
  "advancement": "mypack:deep_miner",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "tags": ["forge:ingots/tin"],
  "recipes": true,
  "message": "Only the miners team can craft this",
  "withPlacedForm": true
}
```

| Clave                                                                                                   | Obligatorio | Valor                        | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------------------------------------------------------------------------------------------- | ----------- | ---------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancement`                                                                                           | sí          | `namespace:path`             | ninguno     | El logro que debe haber conseguido un jugador para que estos ítems se le muestren. Un archivo sin él sigue bloqueado para todos, igual que uno que nombra un logro que ningún pack define; el registro lo indica al arrancar el servidor                                                                                                                                 |
| `names`                                                                                                 | no          | lista de nombres de ítems    | ninguno     | Lo que se bloquea. Un nombre que termina en `*` coincide con todo nombre que empiece por el resto. `"@tab:building_blocks"` coincide con cada ítem de esa pestaña del modo creativo, como en un archivo de desactivación. `"*"` por sí solo significa todo                                                                                                               |
| `namespaces`                                                                                            | no          | lista de ids de mods         | ninguno     | Todos los ítems del mod                                                                                                                                                                                                                                                                                                                                                  |
| `tags`                                                                                                  | no          | lista de etiquetas de ítems  | ninguno     | Todo ítem de la etiqueta                                                                                                                                                                                                                                                                                                                                                 |
| `requires`                                                                                              | no          | lista de ids de mods         | ninguno     | El archivo se omite a menos que estén cargados todos. Las entradas `config:` y `file:` funcionan como en cualquier otro sitio                                                                                                                                                                                                                                            |
| `recipes`                                                                                               | no          | `true` o `false`             | `false`     | `true` también impide fabricar: una receta de fabricación cuyo resultado es uno de estos ítems muestra una casilla de resultado vacía mientras el bloqueo está cerrado para ese jugador, igual que lo hace un [bloqueo de receta](#bloqueos-de-recetas). Un jugador que ha cumplido el bloqueo fabrica como de costumbre                                                 |
| `message`                                                                                               | no          | texto o `card:<id>`          | ninguno     | Texto plano, no una clave de idioma, que se muestra en rojo con las marcas de texto habituales (negrita, cursiva, código) encima de la barra de acceso rápido cuando el bloqueo impide una fabricación, así que solo con `recipes` en `true`, como mucho una vez cada 2 segundos. `card:<id>` muestra esa tarjeta en su lugar                                            |
| `withPlacedForm`                                                                                        | no          | `true` o `false`             | `false`     | `true` también bloquea, para cada ítem que este archivo selecciona, el ítem en el que se coloca                                                                                                                                                                                                                                                                          |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no          | como en un bloqueo de receta | ninguno     | La condición que necesita un jugador, comprobada como en un bloqueo de receta. Con `advancement` definido, un jugador necesita ambas                                                                                                                                                                                                                                     |
| `data`                                                                                                  | no          | objeto o lista de objetos    | ninguno     | Comprobaciones de datos sincronizados que el jugador debe cumplir, escritas como se escribe el `data` de una puerta de aparición. Deben cumplirse todas                                                                                                                                                                                                                  |
| `worn`                                                                                                  | no          | nombre de ítem               | ninguno     | Un ítem que el jugador debe llevar puesto en una ranura de armadura, o en una ranura de Curios cuando Curios está instalado                                                                                                                                                                                                                                              |
| `gate`                                                                                                  | no          | id de puerta                 | ninguno     | Una [puerta](06-the-world-1.md#puertas) que el jugador debe tener desbloqueada. Una puerta que nada define nunca se abre                                                                                                                                                                                                                                                 |
| `fluids`                                                                                                | no          | lista de nombres de fluido   | ninguno     | Todo ítem que contenga uno de estos fluidos, como un cubo lleno o un ítem de tanque. Los nombres son ids de fluido completos, como `minecraft:lava`                                                                                                                                                                                                                      |
| `tooltip`                                                                                               | no          | texto                        | ninguno     | Una línea añadida a la descripción de un ítem bloqueado mientras falla la condición de `team`, `notTeam`, `anyTeam` o de puntuación del jugador. El cliente ve los equipos siempre, y una puntuación solo cuando el marcador ha enviado ese objetivo, así que un bloqueo que espera a `tag`, `dietAtLeast`, `data`, `worn`, `gate` o a un logro no muestra ninguna línea |

Un ítem bloqueado permanece oculto en las pestañas creativas, la búsqueda creativa y JEI de un jugador hasta que este consigue el logro. Funciona por jugador, y el servidor le indica a cada cliente qué bloqueos están abiertos para ese jugador.  Un bloqueo solo cambia lo que muestran las listas: el uso lo retienen los [Bloqueos de recetas](#bloqueos-de-recetas) y `anvils`, y los [Bloques e ítems desactivados](#bloques-e-ítems-desactivados) sacan un ítem del juego para todos. Varios archivos se acumulan, y un ítem que coincide con dos archivos necesita ambos logros. Un archivo que no selecciona ningún ítem se omite y el registro lo indica. `content.itemLocks` en la configuración desactiva la carpeta.

## Pesos de ítems

*fabricación, botín y comercio*

`<namespace>/weights/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Da a los ítems un peso de carga y un límite de carga, y ralentiza al jugador por escalones a medida que la carga supera ese límite. No se pesa nada mientras no haya pesos cargados. `content.weights` en la configuración: `true` pesa lo que cargan los packs; `false` no pesa nada, aunque los packs carguen pesos.

```json
{
  "requires": ["thermalfoundation"],
  "unit": "kg",
  "default": 0.5,
  "limit": 120,
  "hardLimit": 1.25,
  "stackBudget": 64,
  "bonuses": [
    { "advancement": "mypack:pack_mule", "add": 40 },
    { "worn": ["mypack:strap_belt"], "add": 25 }
  ],
  "tiers": [
    { "above": 0.75, "speed": -0.10, "color": "FFFF00" },
    { "above": 1.0, "speed": -0.25, "sprint": false, "exhaustion": 0.01, "message": "mypack.weight.heavy",
      "effects": [ { "potion": "minecraft:mining_fatigue", "amplifier": 0 } ] },
    { "above": 1.25, "speed": -0.60, "sprint": false, "jump": false }
  ],
  "containerFactor": 1.0,
  "countContents": "rdpl",
  "wornFactor": 1.0,
  "creative": false,
  "tooltip": true,
  "hud": { "show": "tiers", "anchor": "hotbar", "x": 0, "y": 0, "inventory": true },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone*"], "weight": 1.5 },
    { "tags": ["forge:storage_blocks/iron"], "weight": 8 },
    { "namespaces": ["mypack"], "weight": 1 },
    { "names": ["minecraft:feather"], "weight": 0 }
  ]
}
```

| Clave             | Obligatorio | Valor                             | Por defecto | Qué hace                                                                                                                      |
| ----------------- | ----------- | --------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | no          | lista de ids de mod               | ninguno     | El archivo se omite a menos que estén cargados todos. Las entradas `config:` y `file:` funcionan como en cualquier otro sitio |
| `unit`            | no          | texto                             | `""`        | Etiqueta de los números, como `kg`. Gana el último archivo que la defina                                                      |
| `default`         | no          | número desde 0                    | `0`         | Peso de cualquier ítem que ninguna entrada nombre. `0` deja libres los ítems sin nombre                                       |
| `limit`           | no          | número mayor que 0                | ninguno     | El límite de carga. Sin él, los pesos se cuentan pero no se aplica nada                                                       |
| `hardLimit`       | no          | número mayor que 0                | ninguno     | Tope duro como múltiplo de `limit` (`1.1` significa el 110 por ciento). Por encima se rechaza lo que nombre `hardLimitMode`   |
| `hardLimitMode`   | no          | `pickup`, `take` o `both`         | `both`      | Qué forma de obtener ítems rechaza el tope duro, véase abajo                                                                  |
| `stackBudget`     | no          | número mayor que 0                | ninguno     | Reduce el tamaño máximo de pila de cada ítem con peso a este valor dividido entre el peso del ítem, véase abajo               |
| `stackBudgetMin`  | no          | número entero de 1 a 64           | `1`         | El tamaño máximo de pila más bajo que fija `stackBudget`                                                                      |
| `bonuses`         | no          | lista de entradas de bonificación | ninguno     | Cada una suma al límite mientras se cumpla su condición, véase abajo                                                          |
| `tiers`           | no          | lista de entradas de escalón      | ninguno     | Escalones de sobrecarga, véase abajo                                                                                          |
| `containerFactor` | no          | número desde 0                    | `1.0`       | Proporción del contenido de un contenedor llevado que cuenta. El peso propio del contenedor cuenta siempre completo           |
| `countContents`   | no          | `none`, `rdpl` o `all`            | `rdpl`      | Qué contenedores llevados cuentan su contenido, véase abajo                                                                   |
| `wornFactor`      | no          | número desde 0                    | `1.0`       | Proporción de las ranuras de armadura y de Curios que cuenta                                                                  |
| `creative`        | no          | booleano                          | `false`     | `true`: los jugadores en modo creativo quedan cargados. `false`: no quedan cargados. Los espectadores nunca lo están          |
| `tooltip`         | no          | booleano                          | `true`      | `true`: las descripciones de los ítems muestran los pesos, véase abajo. `false`: no los muestran                              |
| `hud`             | no          | objeto                            | véase abajo | La barra de peso y la línea del inventario, véase abajo                                                                       |
| `items`           | no          | lista de entradas de ítem         | ninguno     | El peso de cada ítem o grupo, véase abajo                                                                                     |

`items` es una lista de entradas. Cada una toma `weight` (un número desde 0, obligatorio; una entrada sin él se omite con una línea en el registro) y al menos una forma de elegir los ítems: `names` (las mismas formas que en otros sitios: `namespace:name`, y un `*` final para todo nombre que empiece por el resto; un nombre de bloque pesa lo mismo que su ítem), `namespaces` (todos los ítems del mod) o `tags` (todos los ítems de la etiqueta de ítems, escrita como `namespace:path` sin `#`). Cuando varias reglas coinciden con un ítem, gana la más específica, en este orden: la clave `weight` en el archivo propio del ítem, del bloque o de una sobrescritura; una entrada de `names`; `tags`; `namespaces` o un prefijo `*` final; y `default`. Una clave `oreDict` no se lee en esta línea y registra un aviso.

`bonuses` es una lista de entradas que suman cada una `add` al límite mientras se cumple una condición. `add` es un número, obligatorio, y puede ser negativo. `advancement` (`namespace:path`) se cumple cuando el jugador ha conseguido el logro, y `worn` (una lista de nombres de ítems) se cumple mientras se lleve uno de ellos en una ranura de armadura, de mano secundaria o de Curios. Una entrada sin ninguna de las dos condiciones se omite, y el registro lo indica.

`tiers` es una lista de escalones, ordenada por `above`, que es un múltiplo de `limit` (`0.75` significa el 75 por ciento). Se aplica el escalón más alto alcanzado, y los escalones no se acumulan. Cada escalón toma `above` (un número mayor que 0, obligatorio), `speed` (de -1 a 0, por defecto `0`, el cambio de velocidad de movimiento, así que `-0.25` es un 25 por ciento más lento), `sprint` (booleano, por defecto `true`, `false` impide correr), `jump` (booleano, por defecto `true`, `false` impide saltar), `exhaustion` (un número desde 0, por defecto `0`, agotamiento de hambre extra por segundo), `effects` (una lista de los mismos objetos que toman los efectos de comida, mantenida mientras el jugador esté en el escalón y renovada cada 2 segundos, con las partículas ocultas) `color` (un color hexadecimal como `FF8800`, por defecto `FFFFFF`, el color de la barra de peso mientras el jugador está en el escalón), y `message` (texto o una clave de idioma, que se muestra en la barra de acción al entrar el jugador en el escalón).

Lo que ve el jugador: con `tooltip` en `true`, la descripción de un ítem termina en una línea gris con su peso, más el peso de toda la pila cuando hay más de una, y un contenedor llevado añade una línea con el peso de su contenido. `hud` admite `show` (`never`, `tiers` o `always`, por defecto `tiers`, que muestra la barra solo cuando se alcanza el primer escalón) e `inventory` (booleano, por defecto `true`, una línea con el total y el límite bajo la ventana del inventario). `anchor` elige dónde se coloca la barra: `hotbar` (por defecto, a la derecha de la barra rápida), `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` o `bottom_right`. `x` e `y` (números enteros, por defecto `0`) la desplazan después en píxeles de la GUI, `x` hacia la derecha e `y` hacia abajo; no se recorta nada, así que una barra movida fuera de la pantalla no se ve. La barra se llena en `limit` por `hardLimit` (en `limit` si no hay `hardLimit`) y toma el `color` del escalón actual. Nada de esto se dibuja mientras la opción de configuración `vanillaClients` sea `true`.

| Clave           | Tipo     | Por defecto | Qué hace                                                                                                                                        |
| --------------- | -------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `hud.actionBar` | booleano | `false`     | `true`: cada vez que un jugador pasa a un escalón nuevo, la barra de acción muestra su peso, su límite, su escalón y su velocidad de movimiento |

`hardLimit` rechaza los ítems que llevarían al jugador por encima de `limit` multiplicado por `hardLimit`. Con `pickup` o `both`, el jugador recoge de una pila tirada solo lo que cabe, el resto queda en el suelo y la barra de acción indica que es demasiado pesado. Con `take` o `both`, un clic que llevaría al jugador por encima del tope se rechaza y nada se mueve: sacar algo de un cofre u otro contenedor, de la salida de una mesa de crafteo o de un horno, o de un contenedor llevado abierto (en proporción a `containerFactor`, así que nunca con `1`). Un clic izquierdo o un shift-clic pesa la pila entera, un clic derecho la mitad redondeada hacia arriba, y la barra de acción indica que es demasiado pesado. No comprobado: un shift-clic en la salida de una mesa de crafteo pesa solo la primera fabricación, y un slot de otro mod que sobrescribe `mayPickup` sin llamar al original, como el `SlotItemHandler` de Forge que usan muchos bloques de almacenamiento modificados. `stackBudget` fija el tamaño máximo de pila de cada ítem en `stackBudget` dividido entre su peso, redondeado hacia abajo, nunca por debajo de `stackBudgetMin` ni por encima del tamaño máximo propio del ítem. Un ítem con varios pesos según sus metadatos usa el más pesado; los ítems con durabilidad, los que ya apilan de uno en uno y los que pesan 0 conservan su tamaño máximo de pila. Entonces `/give` y otros comandos rechazan una cantidad por encima del nuevo tamaño máximo de pila.

Cuenta como llevado: el inventario principal y la barra rápida, la mano secundaria, la pila del cursor, las ranuras de armadura y de Curios (por `wornFactor`), un bloque llevado con la función de transporte de RDPL, y los contenedores llevados según permita `countContents`. Un cofre abierto, el cofre de ender y los ítems en el suelo no cuentan. `countContents` admite `none` (solo el ítem contenedor), `rdpl` (bolsas y contenedores de RDPL) o `all` (también cualquier otro ítem llevado que tenga ítems, como una caja shulker o la mochila de otro mod, mediante un manejador de ítems o los datos de entidad de bloque del ítem con una lista `Items`, anidado hasta 3 niveles de profundidad). `containerFactor` fija la proporción del contenido de un contenedor que cuenta.

Los valores se guardan en milésimas. El total se actualiza al recoger, tirar, fabricar, fundir, usar, colocar, abrir y cerrar un contenedor, al entrar, al reaparecer, al cambiar de dimensión y con los logros, y además se comprueba cada medio segundo. Un valor incorrecto registra un error con el nombre del archivo y se ignora. Los operadores pueden leer el total de un jugador con `/rdplserver weight [player]`. La velocidad es un modificador de atributo y no necesita un mod en el cliente, así que los pesos funcionan con clientes vanilla.

## Recetas de horno y combustibles

*fabricación, botín y comercio*

`<namespace>/furnace/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Añade y elimina recetas de horno. Una eliminación quita también las recetas correspondientes del alto horno, el ahumador y la hoguera, ya que 1.12.2 guardaba todas las recetas de cocción en una única lista del horno; una adición es solo una receta de horno.

```json
{
  "remove": [
    "minecraft:iron_ingot",
    { "input": "minecraft:gold_ore" },
    { "input": "minecraft:iron_ore", "result": "minecraft:iron_ingot" }
  ],
  "add": [
    { "input": "mypack:ruby_ore", "output": "mypack:ruby", "count": 2, "experience": 1.0, "time": 100 }
  ],
  "fuel_conversions": [
    { "smelted": "minecraft:wet_sponge", "fuel": "minecraft:bucket", "leaves": "minecraft:water_bucket" }
  ]
}
```

Entradas bajo `add`:

| Clave        | Obligatorio | Valor          | Por defecto | Qué hace                                                                                                                                                 |
| ------------ | ----------- | -------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | sí          | nombre de ítem | ninguno     | Lo que entra                                                                                                                                             |
| `output`     | sí          | nombre de ítem | ninguno     | Lo que sale                                                                                                                                              |
| `count`      | no          | entero         | `1`         | Cuántos salen                                                                                                                                            |
| `experience` | no          | número         | `0.0`       | Experiencia por ítem fundido, como máximo uno: 1.0 o más da un punto por cada ítem retirado, así que un `count` de 2 da dos. El mineral de hierro da 0.7 |
| `time`       | no          | entero, ticks  | `200`       | Cuánto tarda cada fundición, como mínimo 1                                                                                                               |

Una adición cuyo input ya funde otra cosa se ignora y el registro nombra la receta que lo impide, como hace 1.12.2; elimina esa receta en el mismo archivo o en uno anterior para sustituirla. La excepción es una adición con el mismo input y el mismo resultado que una receta existente y un `time` distinto de 200, que solo fija el tiempo de esa receta. Los visores de recetas y los hornos de mods que leen el tiempo propio de una receta siguen viendo el tiempo antiguo.

Las entradas de `remove` son o bien un nombre de ítem a secas, que elimina todas las recetas que lo producen, o bien un objeto que nombra `input`, `result` o ambos para acotar. Una eliminación que no nombra ninguno de los dos se omite y el registro lo indica.

`fuel_conversions` es una lista de reglas para la ranura de combustible: cuando un horno termina de fundir uno `smelted` con `fuel` en esa ranura, todo el contenido de la ranura se sustituye por un objeto `leaves`, igual que una esponja mojada con un cubo vacío deja un cubo de agua. Gana una regla posterior. Los altos hornos y los ahumadores hacen lo mismo.

| Clave     | Obligatorio | Valor                            | Por defecto | Qué hace                                                                                                                                                 |
| --------- | ----------- | -------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `smelted` | sí          | nombre de ítem, nombre `#` o `*` | ninguno     | Lo que hay que fundir                                                                                                                                    |
| `fuel`    | sí          | nombre de ítem, nombre `#` o `*` | ninguno     | Lo que tiene que haber en la ranura de combustible                                                                                                       |
| `leaves`  | sí          | nombre de ítem                   | ninguno     | Lo que tiene la ranura de combustible después. Puede seguir al nombre un NBT entre llaves; un NBT que no se puede analizar se registra en cada fundición |

Los archivos se aplican en orden de carga, con las eliminaciones de cada archivo antes que sus adiciones. Por tanto, una eliminación en un archivo posterior también quita una adición hecha por uno anterior, pero nunca alcanza una adición que venga después. Una adición cuenta como receta de horno del mod al que pertenece su output, así que `blockFurnaceRecipes` y `blockedFurnaceMods` la bloquean como a cualquier otra.

`<namespace>/fuels/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "tag": "forge:gems/ruby", "burnTime": 800 }
  ]
}
```

| Clave      | Obligatorio    | Valor          | Por defecto | Qué hace                             |
| ---------- | -------------- | -------------- | ----------- | ------------------------------------ |
| `item`     | uno de los dos | nombre de ítem | ninguno     | El ítem que arde                     |
| `tag`      | uno de los dos | id de etiqueta | ninguno     | Todo lo que hay en esa etiqueta arde |
| `burnTime` | sí             | entero, ticks  | `0`         | El carbón son 1600, un tablón 300    |

## Eliminación de recetas

*fabricación, botín y comercio*

`<namespace>/recipe_removals/*.json`

El nombre del archivo es libre, solo se lee la carpeta, y varios archivos se acumulan. Elimina recetas. Una receta desaparece cuando cualquier selector la alcanza o, con `match` en `all`, cuando la alcanzan todas las claves que el archivo enumera.

```json
{
  "names": ["minecraft:bow", "thermal:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#forge:ingots/copper"],
  "inputs": ["minecraft:string", "#minecraft:planks"],
  "regex": ["^minecraft:.*_slab$"],
  "types": ["minecraft:smelting", "create:milling"],
  "includeScripted": true
}
```

Con `match` en `all`, un archivo elimina solo las recetas que cumplen todas las claves que lista. Este elimina los arcos que llevan cuerda:

```json
{
  "match": "all",
  "outputs": ["minecraft:bow"],
  "inputs": ["minecraft:string"]
}
```

Con `match` en `all`, los `types` listados son los tipos por los que se juzgan las demás claves. Esta elimina las recetas nombradas de todos los tipos:

```json
{
  "match": "all",
  "types": ["*"],
  "names": ["minecraft:iron_ingot_from_blasting_iron_ore", "minecraft:iron_ingot_from_smelting_iron_ore"]
}
```

`outputNbt` elige una receta por el NBT de su resultado, y `grid` por la disposición en la que se fabrica. Este archivo elimina la receta de antorcha con forma:

```json
{
  "grid": { "pattern": ["C", "S"], "key": { "C": "#minecraft:coals", "S": "#forge:rods/wooden" } }
}
```

Este elimina las recetas cuyo resultado lleva la etiqueta:

```json
{
  "outputNbt": "{display:{Name:\"Old Blade\"}}"
}
```

| Clave             | Obligatorio | Valor                     | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ----------------- | ----------- | ------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`        | no          | lista de cadenas          | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `includeScripted` | no          | booleano                  | `false`     | `true`: este archivo también elimina las recetas a salvo que se nombran abajo, y juzga cada clave en cada tipo de receta; `false`: quedan como están                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `names`           | no          | lista                     | ninguno     | Nombres de recetas a eliminar. Un `*` final coincide con todos los nombres que empiezan por ese texto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `namespaces`      | no          | lista                     | ninguno     | Todas las recetas de estos espacios de nombres                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `outputs`         | no          | lista de nombres de ítems | ninguno     | Toda receta que fabrica uno de estos ítems. Un nombre que empieza por `#` es una etiqueta de ítem y coincide con toda receta cuyo resultado esté en ella                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `inputs`          | no          | lista de nombres de ítems | ninguno     | Toda receta con un ingrediente en el que encaja alguno de estos ítems. Un nombre que empieza por `#` es una etiqueta de ítem. `"@tab:building_blocks"` equivale a todos los ítems de esa pestaña creativa (`outputs` no lo admite)                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `regex`           | no          | lista de texto            | ninguno     | Una expresión regular de Java que coincide con cualquier parte del nombre de la receta (se busca, no es coincidencia completa; anclala con `^` y `$`), como `minecraft:oak_.*`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `types`           | no          | lista                     | ninguno     | Ids de tipo de receta, como `minecraft:smelting`, nunca un id de serializador como `minecraft:crafting_shaped`. Desaparece toda receta de estos tipos, sea cual sea el mod que registró el tipo. Un `*` final coincide con cada tipo que empieza por el texto anterior, así que `create:*` abarca todos los tipos de Create y `*` solo abarca todos los tipos. Con `match` en `all`, los `types` listados son los tipos por los que se juzgan las demás claves. `minecraft:brewing` (recetas de elaboración de pociones y las mezclas de vanilla) y `minecraft:anvil` (trabajo de yunque del pack) también cuentan como tipos; `*` y `minecraft:*` nunca llegan a esos dos, así que hay que nombrarlos |
| `groups`          | no          | lista de texto            | ninguno     | Cada receta cuya cadena `group` es una de estas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `paths`           | no          | lista de rutas            | ninguno     | Para un tipo de receta cuyos ingredientes o resultados están bajo claves JSON poco comunes. Cada ruta es una ruta con puntos desde la parte superior del JSON de la receta, como `ingredients.0.item` o `results.0.id`, y `inputs` y `outputs` la leen cuando la receta no ofrece nada más que leer. Una ruta que falta en una receta se omite sin aviso. Una ruta con una parte vacía se registra y se omite                                                                                                                                                                                                                                                                                          |
| `match`           | no          | `any` o `all`             | `any`       | `any`: una receta se selecciona cuando alcanza cualquiera de las claves listadas. `all`: solo cuando la alcanzan todas las claves listadas; dentro de una clave basta con cualquiera de sus valores. Cualquier otro valor registra un error y no selecciona nada. Cada archivo conserva su propio `match`                                                                                                                                                                                                                                                                                                                                                                                              |
| `outputNbt`       | no          | texto SNBT                | ninguno     | Recetas cuyo resultado contiene este NBT. Es una coincidencia parcial, así que el resultado puede contener más. Funciona por sí solo, en recetas de fabricación; con otras claves a su lado, deben cumplirse todas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `grid`            | no          | objeto o lista            | ninguno     | Recetas fabricadas de esta manera. Un objeto con `pattern` y `key` es una disposición con forma del mismo tamaño, se acepta la forma especular, y un espacio es una ranura vacía. Una lista es una sin forma con el mismo recuento. Cada celda es un nombre de ítem o una etiqueta de ítem con `#` y debe igualar lo que acepta la ranura. Nunca coincide con entradas de cocción, elaboración ni yunque. Funciona por sí sola; con otras claves junto a ella, deben cumplirse todas                                                                                                                                                                                                                   |

`names`, `namespaces`, `regex`, `outputs`, `inputs`, `groups` y `paths` juzgan solo las recetas de fabricación. `types` juzga cada tipo de receta por su id de tipo. Un archivo con `includeScripted` juzga cada clave en cada tipo. `outputNbt` y `grid` también se juzgan una vez cargadas las etiquetas. Una receta que el selector no puede leer, como la de otro mod que falla al leerse, se omite con una línea de log y no se selecciona. Cuando un tipo de receta no tiene ningún ítem, etiqueta ni id que el selector pueda leer, el log lo indica una vez: `Recipe type {} has no item, tag or id a recipe selector can read, so a recipe of it is not selected by inputs or outputs; list paths in the selector to read it`. `inputs` y un selector que nombra una etiqueta de ítem se juzgan cuando las etiquetas se cargan, un momento después de las recetas, así que esas eliminaciones aparecen en la segunda línea del log, `Removed N more recipe(s) by an item tag or an input, once the tags were bound`. Las recetas que hace un script como KubeJS quedan a salvo, salvo que el archivo establezca `includeScripted`.

## Intercambio de recetas

*fabricación, botín y comercio*

`<namespace>/recipe_swaps/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Sustituye un ítem por otro en las recetas de fabricación y de horno, sin reescribir cada receta a mano.

```json
{
  "requires": ["thermal"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermal:tin_ingot"], "tags": ["forge:ingots/tin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermal:cured_rubber",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermal:*"], "namespaces": ["tconstruct"] }
    }
  ]
}
```

Un archivo que fija restos en lugar de intercambios:

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle" },
    { "ingredient": "minecraft:shears", "mode": "damage", "damage": 2 }
  ]
}
```

| Clave       | Obligatorio                                                                                         | Valor               | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                  |
| ----------- | --------------------------------------------------------------------------------------------------- | ------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | no                                                                                                  | lista de ids de mod | ninguno     | El archivo solo se lee si están cargados todos estos mods                                                                                                                                                                                                                                                                                                                                                 |
| `swaps`     | sí, salvo que el archivo tenga `remainder`, `transfer`, `template`, `edit`, `script` o `scriptFile` | lista               | ninguno     | Los intercambios, aplicados en orden                                                                                                                                                                                                                                                                                                                                                                      |
| `transfer`  | no                                                                                                  | objeto              | ninguno     | Un archivo con `transfer` y un objeto `recipes` y sin `swaps` hace que las recetas de fabricación nombradas lleven datos de la cuadrícula al resultado, como se describe en Transferencia más abajo                                                                                                                                                                                                       |
| `remainder` | no                                                                                                  | lista               | ninguno     | Un archivo con `remainder` y un objeto `recipes` y sin `swaps` fija lo que dejan en la cuadrícula las recetas de fabricación nombradas, en lugar de lo que dejaban antes; las entradas se describen más abajo. `recipes` acepta los selectores de [Eliminación de recetas](#eliminación-de-recetas). Las recetas que hace un script solo se tocan cuando el archivo establece `includeScripted` en `true` |

Entradas bajo `remainder`:

| Clave        | Obligatoria     | Valor                                          | Predeterminado | Qué hace                                                                                                                      |
| ------------ | --------------- | ---------------------------------------------- | -------------- | ----------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | sí              | nombre de ítem o nombre `#`                    | ninguno        | El ingrediente consumido al que se aplica la entrada                                                                          |
| `returns`    | en modo `fixed` | nombre de ítem, `"self"` o `"none"`            | ninguno        | Lo que deja. `"self"` equivale a `reuse` y `"none"` equivale a `none`; ambos cuentan solo en modo `fixed`                     |
| `slot`       | no              | int                                            | cada slot      | El índice de la cuadrícula desde 0, como en Reglas de fabricación                                                             |
| `mode`       | no              | `fixed`, `reuse`, `damage`, `none` o `destroy` | `fixed`        | `fixed` deja `returns`; `reuse` deja el propio ingrediente; `damage` lo deja dañado; `none` y `destroy` dejan la ranura vacía |
| `amount`     | no              | int                                            | `1`            | Cuántos se devuelven, en los modos `fixed`, `reuse` y `damage`                                                                |
| `damage`     | no              | int                                            | `1`            | Daño añadido en modo `damage`. Un ítem que pasa de su máximo se rompe, y uno sin durabilidad no cambia                        |
| `nbt`        | no              | texto SNBT                                     | ninguno        | Se fusiona con el NBT de lo que se devuelve                                                                                   |

Entradas bajo `swaps`:

| Clave      | Obligatorio | Valor                        | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ---------- | ----------- | ---------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`     | sí          | objeto                       | ninguno     | Lo que se sustituye: `names` (un `*` final coincide con cada nombre que empieza por ese texto), `namespaces` y `tags`, las claves de [Bloques e ítems desactivados](#bloques-e-ítems-desactivados)                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `to`       | sí          | nombre de ítem o `#etiqueta` | ninguno     | Lo que ocupa su lugar, como `minecraft:iron_ingot`, o una etiqueta de ítems escrita con `#`, como `#c:ingots/iron`. Con una etiqueta, cada hueco de una receta que tenga un ítem sustituido pasa a ser esa etiqueta, así que se acepta cualquier miembro. Una etiqueta no puede ser lo que fabrica una receta: si `output` o una ruta de resultado sustituyese un resultado por la etiqueta, ese resultado queda como está y el log lo dice. Un `to` que no es un nombre válido de ítem o etiqueta omite la entrada, y también la omite una etiqueta que no existe                                                                                              |
| `output`   | no          | booleano                     | `false`     | `true` también sustituye `from` cuando es lo que produce una receta. La cantidad se mantiene y se descarta el NBT del resultado anterior. `false`: `from` solo se sustituye donde es un ingrediente                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `recipes`  | no          | objeto                       | cada receta | Limita el intercambio a las recetas que selecciona su selector, con las mismas claves y `match` que [Eliminación de recetas](#eliminación-de-recetas). `recipes.types` es el id de tipo de receta, como `minecraft:smelting`. Un ámbito que lista `types` abarca también las recetas de esos tipos, buscadas en su JSON. Una entrada con `recipes` deja en paz las recetas de horno, salvo que su ámbito liste su tipo. La elaboración y el trabajo de yunque solo se intercambian cuando `recipes.types` los nombra                                                                                                                                            |
| `types`    | no          | lista de tipos de receta     | ninguno     | Tipos de receta que el intercambio también alcanza, según la cadena `type` del JSON de la receta, como `minecraft:smoking` o un tipo propio de un mod. Un `*` final coincide con cada tipo que empieza por el texto anterior, así que `create:*` son todos los tipos de Create y `*` solo son todos los tipos. Un `*` en cualquier otro sitio, o un nombre no válido, se registra y se omite. Una receta de un tipo listado se busca en su JSON, no se interpreta por tipo                                                                                                                                                                                      |
| `except`   | no          | objeto                       | ninguno     | Deja fuera las recetas que selecciona. Acepta las mismas claves y `match` que `recipes`, incluido `types`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `to` + NBT | no          | cadena                       | ninguno     | `to` puede llevar NBT tras el nombre, como `mod:sword{Tier:2}`. Una ranura cambiada acepta entonces solo objetos con ese NBT, y un resultado cambiado lo lleva. 1.12.2 deja como están las entradas de horno con él. En 1.21.1 y 26.x cada componente debe coincidir exactamente                                                                                                                                                                                                                                                                                                                                                                                |
| `paths`    | no          | lista de rutas               | ninguno     | Requiere `types`. Limita la búsqueda en las recetas de esos tipos a estos sitios, cada uno una ruta con puntos desde lo alto del JSON de la receta, como `ingredients.0.item` o `results.0.id`. Una ruta que falta en una receta se omite sin ruido. Una ruta con una parte vacía se registra y se omite. Las rutas sin `types` se registran como `has paths but no types, ignoring its paths`. Una ruta que tenga `result` u `output` en cualquiera de sus partes se trata como un resultado y se sustituye aunque `output` sea `false`. Si se omite, se busca en cada parte de la receta, y las partes cuya clave tenga `result` u `output` siguen a `output` |

Una receta cuya forma sustituida ya no se interpreta se queda como estaba, y el log dice `Left <recipe> alone, its swapped form does not parse`. El límite `recipes` y `except` de un intercambio leen cada clave de [Eliminación de recetas](#eliminación-de-recetas). Los `types` de un intercambio, como los `types` de nivel de archivo de una reescritura, se comparan con la cadena `type` del JSON de la receta, como `minecraft:crafting_shaped`, mientras que `types` dentro de `recipes` o `except` es el id de tipo de receta, como `minecraft:smelting`.

Una ranura que solo admite ítems de `from` pasa a ser `to`. Una ranura que también admite otros ítems los conserva y admite `to` además, y pierde su etiqueta, así que un ítem añadido a esa etiqueta más tarde no entra allí. Un ítem de `from` llega a una ranura escrita como etiqueta que lo contiene, y una etiqueta de `from` llega a una ranura que nombra uno de sus ítems.

Un `to` escrito como `#etiqueta` es un intercambio de etiqueta, no de ítem. Cada ranura que tomaba un ítem sustituido toma la etiqueta en su lugar, y una ranura que también admitía otros ítems los conserva y recibe la etiqueta añadida. Una ranura que ya está escrita como etiqueta se queda como está, y el log lo dice.

Las elaboraciones y el trabajo de yunque solo se tocan cuando `recipes.types` nombra `minecraft:brewing` o `minecraft:anvil`, y `output` entonces intercambia también sus resultados. Las mezclas de pociones se quedan como están.

Un `to` que coincide con su propio `from` se conserva: los demás ítems de `from` se reemplazan, y una ranura que solo contiene `to` queda como está. Una entrada de horno no se intercambia cuando `to` ya es la entrada de otra receta del mismo tipo (fundición, horno alto, ahumador o fogata), y el registro nombra esa receta.

Los intercambios reescriben los archivos de recetas al cargarse, así que se vuelven a ejecutar con cada `/reload`. La eliminación y el bloqueo de recetas juzgan una receta por lo que fabricaba antes del intercambio, como en 1.12.2; [Bloques e ítems desactivados](#bloques-e-ítems-desactivados), los [archivos de horno](#recetas-de-horno-y-combustibles) y los [bloqueos de recetas](#bloqueos-de-recetas) ven la receta ya intercambiada.

Se reescriben las recetas de fabricación y de cocción, cada receta de cualquier tipo nombrado en `types`, y la elaboración y el trabajo de yunque cuando se nombran. Una receta de otro tipo que nombra un ítem sustituido se queda como está, y el log nombra su tipo una vez con una receta de ejemplo. El log lo resume: `Replaced N ingredient(s) and N result(s) in N recipe(s)`, y `Left N recipe(s) alone` cuando quedó alguna. Las recetas que hace un mod de scripts no se reescriben, y el log lo dice.

Transferencia: un archivo que hace que el resultado conserve los datos de un ingrediente y tome partes de otro:

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| Clave    | Obligatorio | Valor                                         | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                       |
| -------- | ----------- | --------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `from`   | sí          | `armor`, `tool`, `weapon`, ítem o `#etiqueta` | ninguno     | El ingrediente cuyos datos conserva el resultado enteros, incluido el daño. `armor`, `tool` y `weapon` coinciden por la clase de ítem; un nombre de ítem o una etiqueta de ítem `#` coincide con ese                                                                                                                           |
| `source` | sí          | `book`, ítem o `#etiqueta`                    | ninguno     | El ingrediente del que salen las partes de `take`. `book` es un libro encantado, cuyos encantamientos guardados cuentan como sus encantamientos                                                                                                                                                                                |
| `take`   | sí          | lista                                         | ninguno     | Las partes que se toman de `source`: `enchantments` se unen al resultado, ganando el nivel más alto, y un encantamiento que el resultado no admite o que choca con uno que ya tiene se omite, como en un yunque; `name` pone el nombre personalizado; `damage` pone el daño; `nbt` une las etiquetas NBT de la raíz de la pila |

La primera entrada coincidente de la cuadrícula se usa para cada una, y las dos deben estar en ranuras distintas. Solo una receta de fabricación con forma o sin forma simple admite un transfer; cualquier otro tipo de receta se omite y el registro lo indica. La vista previa de la ranura de resultado, un clic normal y un clic con mayúsculas dan el mismo resultado, y un cliente de vanilla lo ve por la actualización de la ranura. El registro lo resume: `Gave N crafting recipe(s) a transfer`.

Reescrituras de recetas: un archivo en `recipe_swaps` que tiene `template`, `edit`, `script` o varios de ellos juntos, y no necesita `swaps`, cambia las recetas por su JSON. Cubre las recetas que nombran su límite `recipes` y su lista `types`, y cuando se dan los dos, una receta tiene que coincidir con ambos.

```json
{
  "types": ["minecraft:smelting", "minecraft:blasting"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_ore$"] },
  "edit": [
    { "op": "multiply", "path": "cookingtime", "by": 0.5, "round": "down" },
    { "op": "set", "path": "experience", "value": 1.0 }
  ]
}
```

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.id}" }],
    "result": { "id": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| Clave          | Obligatorio             | Valor         | Predeterminado | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| -------------- | ----------------------- | ------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`     | no                      | lista de mods | ninguno        | El archivo solo se lee cuando están cargados todos estos mods                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `recipes`      | uno de este y `types`   | objeto        | ninguno        | Qué recetas, con las mismas claves y `match` que [Eliminación de recetas](#eliminación-de-recetas): `names` (un `*` final coincide con cada nombre que empieza por ese texto), `namespaces`, `regex`, una lista de expresiones que se prueban contra el id completo de la receta, como `minecraft:iron_ingot`, donde cuenta una coincidencia en cualquier parte, y también `outputs`, `inputs`, `groups`, `types` y `paths`. `types` aquí es el id de tipo de receta, mientras que el `types` de nivel de archivo, más abajo, es el `type` del JSON de la receta. Una `regex` no válida se registra y el archivo se omite |
| `types`        | uno de este y `recipes` | lista         | ninguno        | La cadena `type` del JSON de la receta, con un `*` final para un prefijo, como en el `types` de un intercambio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `template`     | no                      | objeto        | ninguno        | La receta pasa a ser este objeto. En cada cadena, `{path}` se sustituye por lo que la receta antigua tiene en esa ruta con puntos, como `{result.id}` o `{ingredients.0.item}`. Una cadena que es solo un marcador toma el valor tal cual, sea un número, texto, objeto o lista. Un marcador dentro de un texto más largo necesita un solo valor; si no, la receta se deja como está y el log dice por qué. Una ruta que la receta antigua no tiene deja la receta como está. Una plantilla que no es un objeto se registra y se ignora. Las condiciones de la receta se conservan cuando la plantilla no tiene ninguna   |
| `edit`         | no                      | lista         | ninguno        | Cambios que se hacen a la receta, en orden. Véase abajo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `script`       | no                      | texto         | ninguno        | JavaScript que cambia cada receta coincidente, véase abajo. No se usa junto con `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `scriptFile`   | no                      | ruta          | ninguno        | Lo mismo, como ruta bajo `scripts/` en el mismo namespace, que acaba en `.js`, véase [Scripting](09-control-1.md#scripting)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `before_swaps` | no                      | booleano      | `false`        | `true`: la reescritura se ejecuta antes de los intercambios de ítems. `false`: después de ellos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

| Clave de `edit` | Obligatorio            | Valor           | Por defecto | Qué hace                                                                                                                                                                                                                            |
| --------------- | ---------------------- | --------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `op`            | sí                     | texto           | ninguno     | `set` pone `value` en `path`, añadiéndolo si falta, siempre que exista la parte de encima. `replace` pone `value` en `path` y necesita que la ruta exista. `multiply` multiplica el número en `path` por `by`                       |
| `path`          | sí                     | ruta con puntos | ninguno     | Dónde está en el JSON de la receta, como `cookingtime`, `result.count` o `ingredients.0.item`. Una ruta con una parte vacía se registra y la edición se omite                                                                       |
| `value`         | para `set` y `replace` | cualquier JSON  | ninguno     | Qué poner ahí. Un `value` que falta se registra y la edición se omite                                                                                                                                                               |
| `by`            | para `multiply`        | número          | ninguno     | El factor. Un `by` que falta o no es numérico se registra y la edición se omite                                                                                                                                                     |
| `round`         | no                     | texto           | `nearest`   | Para `multiply` sobre un número entero: `nearest`, `down` o `up`. Un número positivo nunca se redondea a 0, pasa a 1. Un número escrito con punto decimal sigue siendo decimal. Cualquier otro valor se registra y se usa `nearest` |

Un script de reescritura se ejecuta una vez por cada receta coincidente, después de la lista `edit` y de `template` del archivo. El script tiene que evaluarse como una función, así que ponla entre paréntesis como en el ejemplo. La función recibe el JSON de la receta como texto, nada más, y devuelve texto JSON o un objeto, que pasa a ser la receta. Una receta se queda como estaba antes del script cuando la función devuelve null o nada, devuelve algo que no es un objeto JSON, devuelve una receta que no se interpreta, o falla. Un script que falla o tarda más de 50 ms no se vuelve a llamar hasta la siguiente recarga, así que las demás recetas de ese archivo se quedan como estaban. El log dice cada caso una vez por archivo y por recarga: `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, siendo `<why>` `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` o `returned a recipe that does not parse`. Un archivo con `script` y `scriptFile` a la vez se registra como `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both`; sus `edit` y `template` siguen aplicándose.

Una edición que no puede aplicarse, porque falta la ruta para `replace` o `multiply` o el número no es un número, deja esa receta como está, y el log dice cuál. Una receta cuya forma reescrita no se interpreta se queda como estaba, y el log dice `Left <recipe> alone, its rewritten form from <file> does not parse`. Una edición con un `op` distinto de esos tres, o sin `path`, se registra y se omite. El log resume con `Edited N recipe(s) and rewrote N recipe(s) from a template`. Un archivo en `recipe_swaps` que no tiene `swaps`, `template`, `edit`, `remainder` ni `transfer` se registra como sin array de intercambios. Poner `swaps` en `false` en la configuración `recipes` desactiva las reescrituras junto con los intercambios. Las recetas hechas por un mod de scripts no se reescriben, y el log lo dice.

## Bloqueos de recetas

*fabricación, botín y comercio*

`<namespace>/recipe_locks/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Mantiene cerradas las recetas de fabricación para un jugador hasta que consigue un logro.

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "objective": "kills",
  "scoreAtLeast": 5,
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#forge:ingots/copper"],
  "regex": ["^tconstruct:.*_pickaxe$"]
}
```

| Clave                       | Obligatorio | Valor                    | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| --------------------------- | ----------- | ------------------------ | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`               | no          | `namespace:path`         | ninguno     | El logro que necesita un jugador para poder fabricar con estas recetas. Un bloqueo necesita este o una condición de equipo o puntuación (`team`, u `objective` con `scoreAtLeast`); si se fijan ambos, el jugador necesita los dos. Un archivo con ninguno de los dos se omite y el registro lo indica                                                                                                                                                                             |
| `team`, `notTeam`           | no          | texto o lista            | ninguno     | El equipo del marcador en el que el jugador debe estar (uno de ellos, en una lista), o en el que no debe estar. `anyTeam` (`true`) exige que el jugador esté en algún equipo, y `tag` exige cada etiqueta de marcador indicada, puesta con `/tag`, de modo que una fase de `RdplApi` pueda abrir el bloqueo                                                                                                                                                                        |
| `scoreOf`                   | no          | `player` o `team`        | `player`    | De quién lee `objective` la fila: la del propio jugador, o la fila del equipo del jugador, que es donde los archivos de puntuación escriben los totales de equipo                                                                                                                                                                                                                                                                                                                  |
| `anyTeam`, `tag`            | no          | booleano, lista          | ninguno     | Véase la fila de `team`                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `objective`, `scoreAtLeast` | no          | texto, entero            | ninguno     | La puntuación del jugador en el objetivo debe ser al menos esta. Hacen falta los dos                                                                                                                                                                                                                                                                                                                                                                                               |
| `dietAtLeast`               | no          | entero, 1 o más          | ninguno     | Las comidas recordadas del jugador contienen al menos esta cantidad de alimentos distintos o, con `dietCount` en `lifetime`, cada alimento que el jugador haya comido alguna vez. Necesita un archivo de variedad de comida, o nunca se cumple                                                                                                                                                                                                                                     |
| `dietCount`                 | no          | `memory`, `lifetime`     | `memory`    | Qué cuenta `dietAtLeast`: las comidas recordadas, o cada alimento distinto que el jugador haya comido alguna vez                                                                                                                                                                                                                                                                                                                                                                   |
| `data`                      | no          | objeto o lista           | ninguno     | Comprobaciones de datos sincronizados que el jugador debe cumplir, escritas como el `data` de una puerta de aparición. Deben cumplirse todas. Cualquiera de `data`, `worn` y `gate` también cuenta como condición para un bloqueo sin `advancement`                                                                                                                                                                                                                                |
| `worn`                      | no          | nombre de ítem           | ninguno     | Un ítem que el jugador debe llevar en una ranura de armadura, o en una ranura de Curios cuando Curios está instalado                                                                                                                                                                                                                                                                                                                                                               |
| `gate`                      | no          | id de puerta             | ninguno     | Una [puerta](06-the-world-1.md#puertas) que el jugador debe tener desbloqueada. Una puerta que nada define nunca se abre                                                                                                                                                                                                                                                                                                                                                           |
| `names`                     | no          | lista                    | ninguno     | Nombres de recetas que se retienen. Un `*` final coincide con todos los nombres que empiezan por ese texto, como `thermalfoundation:*`. Un `*` solo coincide con todas las recetas                                                                                                                                                                                                                                                                                                 |
| `namespaces`                | no          | lista                    | ninguno     | Todas las recetas de estos espacios de nombres                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `outputs`                   | no          | lista de nombres de ítem | ninguno     | Todas las recetas que fabrican alguno de estos ítems. Un nombre que empieza por `#` es una etiqueta de ítem y coincide con toda receta cuyo resultado esté en ella                                                                                                                                                                                                                                                                                                                 |
| `inputs`                    | no          | lista de nombres de ítem | ninguno     | Toda receta con un ingrediente que encaje con uno de estos ítems. Un nombre que empieza por `#` es una etiqueta de ítem. `"@tab:building_blocks"` representa todos los ítems de esa pestaña creativa. `*` coincide con toda receta                                                                                                                                                                                                                                                 |
| `groups`                    | no          | lista de texto           | ninguno     | Cada receta cuya cadena `group` es una de estas                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `regex`                     | no          | lista de texto           | ninguno     | Una expresión regular de Java que coincide con cualquier parte del nombre de la receta (se busca, no es coincidencia completa; anclala con `^` y `$`)                                                                                                                                                                                                                                                                                                                              |
| `types`                     | no          | lista                    | ninguno     | Ids de tipo de receta, como `minecraft:smelting`, con un `*` final para un prefijo, como en [Eliminación de recetas](#eliminación-de-recetas)                                                                                                                                                                                                                                                                                                                                      |
| `paths`                     | no          | lista de rutas           | ninguno     | Para un tipo de receta cuyos ingredientes o resultados están bajo claves JSON poco comunes, como en [Eliminación de recetas](#eliminación-de-recetas)                                                                                                                                                                                                                                                                                                                              |
| `match`                     | no          | `any` o `all`            | `any`       | `any`: un bloqueo se aplica cuando alcanza cualquiera de las claves listadas. `all`: solo cuando la alcanzan todas las claves listadas; dentro de una clave basta con cualquiera de sus valores. Cualquier otro valor registra un error y no selecciona nada                                                                                                                                                                                                                       |
| `message`                   | no          | texto o `card:<id>`      | ninguno     | Se muestra encima de la barra rápida a un jugador cuya fabricación bloquea este bloqueo. `card:<id>` muestra esa tarjeta en su lugar. Como máximo una vez cada 2 segundos por jugador y archivo. Un bloqueo sin él bloquea en silencio, como antes                                                                                                                                                                                                                                 |
| `tooltip`                   | no          | texto                    | ninguno     | Una línea añadida a la descripción emergente de un ítem que este archivo selecciona mediante `outputs`, cuando el jugador no cumple el bloqueo. Los bloqueos que seleccionan por `names`, `namespaces`, `regex`, `types`, `inputs` o `groups` no muestran descripción emergente, porque una descripción emergente conoce el ítem, no la receta. Con `match` en `all`, un bloqueo que lista `outputs` con otra clave tampoco muestra ninguna, aunque la fabricación sigue bloqueada |

Un jugador sin el logro ve vacía la casilla de resultado de una receta que coincide, en una mesa de crafteo, en la cuadrícula de 2x2 del inventario y cuando el libro de recetas rellena la cuadrícula; quien lo tiene fabrica como siempre. Los hornos, los yunques y los fabricadores automáticos no se retienen. Varios archivos se acumulan, y una receta que coincide con dos archivos necesita ambos logros. Un archivo que no selecciona ninguna receta se omite y el registro lo indica.

## Reglas de fabricación

*fabricación, botín y comercio*

`<namespace>/craft_rules/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Cambia lo que fabrican las recetas de fabricación con nombre, lo que dejan en la cuadrícula y quién puede fabricarlas, por jugador.

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": { "minecraft:stick": "minecraft:coal" },
  "deny": "Only smiths can craft this",
  "scriptFile": "scripts/rune_craft.js"
}
```

Una regla puede ejecutar un script por sí sola, y `when` también puede tener uno. Aquí el script de `when` recibe un argumento `rank`, y el script de resultado incluye primero un archivo compartido:

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "scriptFile": "scripts/smith_only.js", "args": { "rank": 2 } },
  "scriptFile": "scripts/rune_craft.js",
  "include": ["scripts/rune_common.js"]
}
```

| Clave             | Obligatorio | Valor                                    | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| ----------------- | ----------- | ---------------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | no          | lista de cadenas                         | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `recipes`         | sí          | objeto                                   | ninguno     | Las recetas de fabricación que cubre la regla, con las mismas claves y `match` que [Eliminación de recetas](#eliminación-de-recetas). Un archivo que no selecciona ninguna receta se omite, y el registro lo indica                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `when`            | no          | objeto                                   | ninguno     | Lo que debe cumplir quien fabrica, todas las claves listadas: las mismas condiciones de jugador que [Bloqueos de recetas](#bloqueos-de-recetas) (`tag`, `objective` con `scoreAtLeast`, `gate` y el resto), más `advancement` y `dimensions` (un nombre como `minecraft:the_nether`, o una lista; basta con que cumpla uno)                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `includeScripted` | no          | booleano                                 | `false`     | `true`: este archivo también alcanza las recetas que los scripts añaden tarde. `false`: las deja en paz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `result`          | no          | objeto                                   | ninguno     | Cambios en el resultado: `count` (1 o más, nunca por encima del límite de la pila), `copy` (una lista de `damage`, `enchantments`, `name`, `nbt`) con `from` (el ingrediente del que se copian: `armor`, `tool`, `weapon`, `book`, un ítem o una etiqueta `#` de ítem, igual que en `transfer` de [Intercambio de recetas](#intercambio-de-recetas)), y `set` (NBT en forma de texto que se fusiona con el resultado)                                                                                                                                                                                                                                                                                                                                                                              |
| `remainders`      | no          | objeto                                   | ninguno     | Lo que deja un ingrediente en la cuadrícula. Puede ser un objeto, con cada clave un nombre de ítem o una etiqueta `#` de ítem y cada valor el ítem que queda, o una lista de entradas con un `ingredient`, un ítem `returns` y `slot`, `mode`, `amount`, `damage` y `nbt` opcionales, como describe la tabla tras las reglas. `slot` es el índice de la cuadrícula desde 0, fila a fila, el índice de ranura propio del inventario de fabricación: de 0 a 8 en una mesa de fabricación y de 0 a 3 en la cuadrícula 2x2 del inventario, así que la ranura 5 no existe allí. La entrada se aplica entonces solo a esa ranura. Sin `slot` se aplica a cada ranura. Una ranura fuera de la cuadrícula en la que se fabrica registra una línea que nombra la regla y la ranura, y esa entrada se ignora |
| `ingredients`     | no          | lista de objetos                         | ninguno     | Lo que la cuadrícula debe contener para que la receta coincida. Cada entrada necesita al menos una pila que coincida, y todas deben cumplirse. Si no, la receta no coincide para nadie, la automatización incluida, y no aparece ningún texto de `deny`. Las claves de entrada están en la tabla tras las reglas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `hideInViewer`    | no          | booleano                                 | `false`     | `true`: las recetas que cubre este archivo se ocultan en JEI a un jugador cuyo `when` falla, y vuelven a aparecer en cuanto se cumple. `false`: siguen listadas. Un `script` en `when` no puede juzgarse antes de una fabricación, así que no oculta nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `hide`            | no          | booleano                                 | `false`     | `true`: lo mismo, y los ítems que fabrican esas recetas también se ocultan, en JEI y en las pestañas creativas. `false`: los ítems siguen listados                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `tooltip`         | no          | texto                                    | ninguno     | Una línea añadida a la descripción de un ítem que este archivo selecciona mediante `outputs`, mientras el jugador está fuera de `dimensions` o no cumple el equipo o una puntuación que el cliente conoce. Las demás claves de `when` no muestran ninguna línea                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `deny`            | no          | texto                                    | ninguno     | Se muestra encima de la barra rápida a un jugador cuyo `when` falla, como máximo una vez cada 2 segundos por jugador y archivo. `card:<id>` muestra esa carta en su lugar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `script`          | no          | texto                                    | ninguno     | Texto de script en línea en lugar de `scriptFile`, nunca los dos. Se ejecuta y devuelve igual que `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `args`            | no          | objeto                                   | ninguno     | Los valores que el script lee como `args`. Un valor que no sea un objeto se registra y se ignora                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `include`         | no          | `scripts/<name>.js` o una lista de ellos | ninguno     | Archivos de script que se ejecutan primero, en el mismo ámbito que el script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `scriptFile`      | no          | `scripts/<name>.js`                      | ninguno     | Un script que se ejecuta para un jugador que cumple `when`. Recibe `rdpl`, `player`, `result` (una copia de la pila de resultado) e `inputs` (las pilas de la cuadrícula, un array de copias). Si devuelve una pila de ítems, esa pila pasa a ser el resultado; si devuelve `"cancel"`, la casilla de resultado queda vacía, y cualquier otro valor mantiene el resultado y registra un error                                                                                                                                                                                                                                                                                                                                                                                                      |

Una regla puede tener solo un script junto a `recipes`, sin otra clave. Un `when` admite las mismas claves de script, y un script de regla de fabricación que devuelve `"cancel"` rechaza la fabricación. El contrato completo del script está en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición).

Un jugador que no cumple `when` ve una casilla de resultado vacía para una receta que coincide, en una mesa de crafteo, en la cuadrícula de 2x2 del inventario y cuando el libro de recetas llena la cuadrícula, y se muestra `deny`; quien la cumple fabrica como de costumbre. Un clic normal y un clic con Mayús dan el mismo resultado, y un cliente vanilla lo recibe con la actualización de la casilla. Una receta que ninguna regla selecciona no se toca. `result` solo funciona en las recetas de fabricación normales, con forma o sin forma; en cualquier otra, el registro la nombra y el resultado no se toca, mientras que `when`, `deny`, `remainders` y el script siguen aplicándose. Cuando varias reglas seleccionan una receta, se aplican en el orden de los archivos, y la primera cuyo `when` falla termina la comprobación. La fabricación a través de la cuadrícula propia de otro mod, JEI y la automatización reciben el resultado y los restos cambiados, pero no `when`, `deny` ni el script. Una mesa de fabricación con mod que no usa la actualización habitual de la cuadrícula vanilla también omite `when`, `deny` y el script, así que fabrica la receta para cualquiera. Las reglas se leen cada vez que el servidor carga sus datos: al arrancar, con `/reload` y con `/rdplserver reload`; y la opción `recipes.swaps` de `config` en `false` desactiva la carpeta. El registro lo resume con la línea `Gave N crafting recipe(s) a craft rule`.

Cada entrada de la lista `remainders` admite estas claves.

```json
{
  "remainders": [
    { "ingredient": "minecraft:iron_sword", "returns": "self", "mode": "damage", "damage": 2 },
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal", "mode": "fixed", "amount": 1 },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1, "nbt": "{Tag:1b}" }
  ]
}
```

| Clave        | Obligatorio     | Valor                                          | Por defecto | Qué hace                                                                                                                                                                                                                                                               |
| ------------ | --------------- | ---------------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ingredient` | sí              | nombre de ítem o etiqueta `#` de ítem          | ninguno     | El ingrediente al que se aplica la entrada                                                                                                                                                                                                                             |
| `returns`    | en modo `fixed` | nombre de ítem, `self` o `none`                | ninguno     | Lo que queda en la cuadrícula: un ítem, `self` para reutilizar el ingrediente, o `none` para nada                                                                                                                                                                      |
| `slot`       | no              | entero, 0 o más                                | ninguno     | La ranura de la cuadrícula, como en la fila `remainders` de la tabla de reglas. Sin él, cada ranura                                                                                                                                                                    |
| `mode`       | no              | `fixed`, `reuse`, `damage`, `none` o `destroy` | `fixed`     | `fixed` deja `returns` tal cual. `reuse` devuelve el ingrediente. `damage` lo devuelve con `damage` restado a su durabilidad, y el ítem se rompe al pasar su último uso. `none` y `destroy` no dejan nada. Un modo desconocido registra un error y cuenta como `fixed` |
| `amount`     | no              | entero, 1 o más                                | `1`         | Cuántos quedan                                                                                                                                                                                                                                                         |
| `damage`     | no              | entero, 0 o más                                | `1`         | Cuánta durabilidad gasta cada fabricación, para el modo `damage`                                                                                                                                                                                                       |
| `nbt`        | no              | texto SNBT                                     | ninguno     | Se combina con lo que queda                                                                                                                                                                                                                                            |

Cada entrada de `ingredients` admite estas claves.

```json
{
  "ingredients": [
    { "ingredient": "mypack:rune_blade", "slot": 4, "damaged": false, "tag": "{RuneMark:1b}", "count": 1 },
    { "ingredient": "minecraft:water_bucket", "slot": 1, "contains": "water" },
    { "ingredient": "minecraft:coal", "count": 2, "consume": 2 }
  ]
}
```

| Clave        | Obligatorio | Valor                                      | Por defecto | Qué hace                                                                               |
| ------------ | ----------- | ------------------------------------------ | ----------- | -------------------------------------------------------------------------------------- |
| `ingredient` | sí          | nombre de ítem, etiqueta `#` de ítem o `*` | ninguno     | El ítem que debe tener la ranura de la cuadrícula, `*` para cualquier ítem             |
| `slot`       | no          | entero, 0 o más                            | ninguno     | La ranura de la cuadrícula, como en `remainders`                                       |
| `damaged`    | no          | booleano                                   | `false`     | `true`: solo cuenta un ítem dañado                                                     |
| `tag`        | no          | texto SNBT                                 | ninguno     | NBT que debe contener el ítem                                                          |
| `contains`   | no          | nombre de fluido                           | ninguno     | Un fluido que debe contener el ítem                                                    |
| `count`      | no          | entero, 0 o más                            | `0`         | El tamaño mínimo de pila que cuenta                                                    |
| `consume`    | no          | entero, 1 o más                            | `1`         | Cuántos se gastan en la fabricación                                                    |
| `nbtMatch`   | no          | `subset` o `exact`                         | `subset`    | Cómo se compara `tag` con el NBT del ítem, como subconjunto o como coincidencia exacta |

## Generadores

*fabricación, botín y comercio*

`<namespace>/for_each/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Un generador escribe archivos del pack a partir de una plantilla, una vez por cada ítem, bloque, entidad, valor o receta que coincida, así que una familia de lingotes necesita un archivo en lugar de una docena. El primer ejemplo crea un ítem de polvo, su receta y su modelo para dos lingotes. El segundo crea una receta a partir de cada receta que encuentra el selector.

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "data/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": {} }
    },
    "data/mypack/recipes/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [{ "item": "{ingot.id}" }, { "item": "minecraft:redstone" }],
      "result": { "item": "mypack:{ingot.path}_dust" }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "minecraft:item/generated",
      "textures": { "layer0": "{ingot.namespace}:item/{ingot.path}" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_iron_block"] }, "as": "r" },
  "files": {
    "data/mypack/recipes/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [
        { "item": "{r.result.id}" },
        { "item": "{r.result.id}" }
      ],
      "result": { "item": "minecraft:diamond" }
    }
  }
}
```

Un generador puede crear sus archivos con un script en lugar de una plantilla. El script se ejecuta una vez por coincidencia y lo lee como `match`, con las claves que usan los marcadores, de modo que `{ingot.name}` es `match.name`. Devuelve las rutas y su JSON, y `args` e `include` funcionan como en cualquier definición. Un generador solo de script, sin selector `#` y sin `recipes`, escribe solo carpetas de assets, y `files` puede omitirse:

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "scriptFile": "scripts/ingot_files.js",
  "args": { "prefix": "mypack" },
  "include": ["scripts/names.js"]
}
```

| Clave                                    | Obligatorio       | Valor                                    | Por defecto | Qué hace                                                                                                                                                                                                                                                                                          |
| ---------------------------------------- | ----------------- | ---------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                               | no                | lista de cadenas                         | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                              |
| `for_each`                               | sí                | objeto                                   | ninguno     | Sobre qué se recorre, con exactamente uno de `items`, `blocks`, `entities`, `values` o `recipes`, y `as`, el prefijo de los marcadores                                                                                                                                                            |
| `for_each.items`, `.blocks`, `.entities` | no                | lista de texto                           | ninguno     | Los ids que coinciden. Cada entrada es un id, una expresión regular, `namespace:*` o, solo para `items`, `#namespace:tag` para una etiqueta de ítem. Una entrada `#` bajo `blocks` o `entities` registra un error y se omite                                                                      |
| `for_each.values`                        | no                | lista de objetos                         | ninguno     | Una coincidencia por objeto. `{as.<clave>}` lee esa clave del objeto, con puntos para las claves anidadas                                                                                                                                                                                         |
| `for_each.recipes`                       | no                | selector de recetas                      | ninguno     | Selecciona recetas con las mismas claves que [Eliminación de recetas](#eliminación-de-recetas) y [Bloqueos de recetas](#bloqueos-de-recetas). Un selector nunca selecciona una receta que creó un generador                                                                                       |
| `for_each.as`                            | sí                | texto                                    | ninguno     | El prefijo de los marcadores, `ingot` en `{ingot.id}`                                                                                                                                                                                                                                             |
| `files`                                  | no, con un script | objeto                                   | ninguno     | Cada clave es una ruta completa del pack, y cada valor es la plantilla JSON que se escribe ahí. Una clave que empieza por `data/` son datos del servidor, `data/<namespace>/<folder>/<name>.json`; una que empieza por `assets/` son datos del cliente, `assets/<namespace>/<folder>/<name>.json` |
| `script`                                 | no                | texto                                    | ninguno     | Texto de script en línea en lugar de `scriptFile`, nunca los dos. Devuelve un objeto de ruta de salida a JSON, como en el ejemplo de arriba                                                                                                                                                       |
| `args`                                   | no                | objeto                                   | ninguno     | Los valores que el script lee como `args`. Un valor que no sea un objeto se registra y se ignora                                                                                                                                                                                                  |
| `include`                                | no                | `scripts/<name>.js` o una lista de ellos | ninguno     | Archivos de script que se ejecutan primero, en el mismo ámbito que el script                                                                                                                                                                                                                      |
| `scriptFile`                             | no                | ruta                                     | ninguno     | Un archivo de script, que se ejecuta igual que `script`, en su lugar, nunca los dos. Devuelve un objeto de ruta de salida a JSON, como en el ejemplo de arriba                                                                                                                                    |

Los marcadores se rellenan en cada valor de texto y en cada clave de objeto, así que funcionan en las rutas de archivo y en los nombres dentro de una plantilla.

| Marcador                                                       | Disponible para           | Qué contiene                                                                                                                                                 |
| -------------------------------------------------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `{as.id}`                                                      | ítems, bloques, entidades | El id completo, `minecraft:iron_ingot`                                                                                                                       |
| `{as.namespace}`, `{as.path}`                                  | ítems, bloques, entidades | Las dos mitades del id                                                                                                                                       |
| `{as.name}`                                                    | ítems, bloques, entidades | La parte del nombre del id                                                                                                                                   |
| `{as.<clave>}`                                                 | valores                   | Esa clave del objeto, con puntos para las claves anidadas                                                                                                    |
| `{r.name}`, `{r.id}`, `{r.namespace}`, `{r.path}`, `{r.group}` | recetas                   | El nombre de la receta, su id, las dos mitades del id y su grupo. Aquí `r` es tu `as`                                                                        |
| `{r.result.id}`, `{r.result.count}`                            | recetas                   | El resultado de la receta                                                                                                                                    |
| `{r.ingredient}`, `{r.ingredients.N}`                          | recetas                   | El primer ingrediente, y el ingrediente número `N`. Un ingrediente se escribe como `namespace:item`, o como `#namespace:tag` para un ingrediente de etiqueta |

Un marcador desconocido omite esa coincidencia con un error en el registro que lo nombra; las demás coincidencias se escriben igual. Una receta cuyo ingrediente es un conjunto de ítems sin relación entre sí deja ese campo fuera, así que una plantilla que lo usa omite esa receta.

Los generadores se ejecutan en cuatro pasadas, en este orden:

| Pasada   | Cuándo se ejecuta                                                                     | Qué ejecuta                                                                                                                                                     |
| -------- | ------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| registry | Cuando se construye el mod                                                            | Generadores que coinciden por id, por expresión regular o por `values`. Es la única pasada que puede escribir definiciones de `items/`, `blocks/` o `entities/` |
| tags     | En cada recarga de datos, cuando se cargan las recetas, antes de la pasada de recetas | Generadores con cualquier selector `#`. Ven las etiquetas de ítems de esa recarga, incluidos los archivos `tags/` del pack                                      |
| recipes  | En cada recarga de datos, cuando se cargan las recetas, después de la pasada de tags  | Generadores con `for_each.recipes`                                                                                                                              |
| assets   | Cuando se cargan los recursos, solo en el cliente                                     | Generadores cuyos archivos son todos modelos, texturas, blockstates, lang o sonidos. Se vuelven a ejecutar en cada recarga del cliente                          |

Un generador de tags o de recetas que escribe `items/`, `blocks/` o `entities/` se rechaza entero: el registro nombra el archivo y dice que las definiciones de ítems solo existen antes de los eventos de registro. Un generador de registro es el único que puede crear un ítem, bloque o entidad nuevos. En 1.20.1, una expresión regular o `namespace:*` en un generador de registro solo ve ids de vanilla, porque la pasada de registro se ejecuta cuando se construye el mod, antes de que otros mods registren los suyos; por eso nombra los ids de otro mod en una lista. Un generador que solo genera assets ve los ids de todos los mods.

Cada tipo de receta es JSON en esta versión, así que un generador puede escribir una receta de cualquier tipo que el juego conozca, incluido el de otro mod. Un tipo que nada ha registrado falla cuando el juego carga la receta, y el juego lo registra como cualquier otra receta que no se puede leer.

Las recetas de las pasadas de tags y de recetas se crean dentro de la misma recarga de datos que las lee, así que las eliminaciones, intercambios y bloqueos de recetas las ven como recetas normales del pack. Los demás archivos que escriben esas dos pasadas, por ejemplo un modelo o una tabla de botín, surten efecto en la siguiente recarga. Los archivos generados actúan como archivos normales del pack para eliminaciones, intercambios, bloqueos y el resto. Un archivo que el pack incluye a mano con la misma ruta prevalece, y el registro lo indica. `/rdplserver dump generated` escribe cada archivo generado en `rdpl_generated/` dentro de la carpeta del servidor, que es la forma más rápida de revisar una plantilla.

Una ruta de script que la pasada no puede escribir, porque no está bajo `data/<namespace>/<folder>/<name>.json` o `assets/<namespace>/<folder>/<name>.json`, o porque su carpeta no se lee en esa pasada, se registra y solo se omite esa ruta; las demás rutas se siguen escribiendo.

`/rdplserver reload` vuelve a ejecutar los generadores justo después del escaneo de packs, y también `/reload`; una recarga del cliente vuelve a ejecutar la pasada de assets. Un cambio en la salida de `items/`, `blocks/` o `entities/` necesita reiniciar, y la línea del registro `Generators reload: <n> file(s) differ from startup, restart needed` indica cuántos archivos son; si ninguno cambió, la línea dice `Generators reload: <n> file(s) differ from startup`. Dos líneas más en `logs/rdpl.log` muestran lo que se ejecutó: `Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped` y `Generators <file id>: for_each.recipes matched <n>`.

## Descripciones emergentes

*ítems, bloques y encantamientos*

`<namespace>/tooltips/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Cada línea es una clave de idioma si los archivos de idioma cargados la tienen, y texto plano si no. Las líneas de un ítem se añaden al final, en gris; las de un encantamiento van justo debajo de su nombre, tanto en un libro encantado como en un ítem encantado. `content.tooltips` en la configuración desactiva la carpeta.

```json
{
  "items": [
    { "item": "mypack:relic", "clear": true, "lines": ["Nothing is known about it."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Cuts anything."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" },
    { "item": "mypack:ruby", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } }
  ],
  "enchantments": [
    { "enchantment": "minecraft:sharpness", "lines": ["Extra damage to every mob."] }
  ]
}
```

| Clave          | Obligatorio | Valor            | Por defecto | Qué hace                                           |
| -------------- | ----------- | ---------------- | ----------- | -------------------------------------------------- |
| `items`        | no          | lista de objetos | ninguno     | Líneas añadidas a ítems y bloques                  |
| `enchantments` | no          | lista de objetos | ninguno     | Líneas añadidas bajo el nombre de un encantamiento |

Una entrada de `items` o `enchantments` admite estas claves.

| Clave         | Obligatorio                     | Valor                    | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------- | ------------------------------- | ------------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | sí, salvo que `food` sea `true` | nombre de ítem           | ninguno     | El ítem, o el ítem de un bloque. `#name` coincide con todos los ítems de esa etiqueta de ítem y `*` coincide con todos los ítems. Solo una entrada en `items` lo admite, y una entrada más exacta nunca oculta una general: cada entrada que coincide añade sus líneas                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `food`        | no                              | booleano                 | `false`     | Solo una entrada de `items`. `true`: la entrada coincide solo con ítems de comida, y `item` puede omitirse entonces para coincidir con toda comida. `false`: `item` por sí solo elige los ítems                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `potion`      | no                              | nombre de tipo de poción | ninguno     | Solo una entrada de `items`: las líneas se muestran solo en una pila de este tipo de poción, como `minecraft:strong_healing` o `minecraft:water`, de modo que una misma botella de poción, poción arrojadiza o poción de permanencia pueda llevar líneas por tipo. Sin poner, la entrada coincide con lo que coincida su `item`. Un nombre que no es un tipo de poción omite la entrada y se registra en el log                                                                                                                                                                                                                                                                                                                               |
| `enchantment` | sí                              | nombre de encantamiento  | ninguno     | El encantamiento que recibe las líneas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `lines`       | sí                              | lista de textos          | ninguno     | Claves de idioma o texto plano, en orden. Una entrada de `items` con `clear` o `regex` puede dejarlo fuera                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `shift`       | no                              | booleano                 | `false`     | `true`: las líneas solo se muestran mientras el jugador mantiene Mayús, así que un ítem puede llevar una pista corta y el resto a demanda. `false`: siempre se muestran                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `position`    | no                              | entero, 0 o más          | ninguno     | Dónde van las líneas. `0` las pone justo debajo del nombre del ítem, o justo debajo del nombre del encantamiento en una entrada de encantamiento; `1` las pone una línea más abajo. Un número más allá del final del tooltip las añade al final. Sin poner, las líneas de ítem van al final y las de encantamiento justo después del nombre. Un número negativo se registra en el log y la entrada se omite                                                                                                                                                                                                                                                                                                                                   |
| `replace`     | no                              | booleano                 | `false`     | `true`: la primera de las líneas de la entrada ocupa el lugar de la línea que ya está en `position`, y las demás se añaden después. `false`: las líneas se añaden sin quitar nada. Necesita `position`: sin él el log lo dice y las líneas se añaden al final. No se reemplaza nada cuando `position` está más allá del final del tooltip                                                                                                                                                                                                                                                                                                                                                                                                     |
| `when`        | no                              | objeto                   | ninguno     | Muestra las líneas solo mientras se cumplan las comprobaciones. `tag` y `noTag`: etiquetas de etapa, como en [Bloqueos de recetas](#bloqueos-de-recetas). `data`: una comprobación o una lista, como en [Datos sincronizados](05-creatures-and-hazards.md#datos-sincronizados). `worn`: un nombre de ítem que el jugador que mira lleva en una ranura de armadura o, con Curios, en una ranura de Curios. `holds`: un ítem en cualquiera de las manos, un nombre de ítem solo o con texto NBT `{...}`. `advancement`: un id de logro que el jugador ha completado. También `biomes`, `dimension`, las claves de reloj, `season`, `environments`, `gameMode`, `team`, `notTeam`, `anyTeam` y `dietAtLeast`. Cada clave indicada debe cumplirse |
| `clear`       | no                              | booleano                 | `false`     | Solo en una entrada de `items`. `true`: primero se quitan todas las líneas de la descripción emergente menos el nombre del ítem, y luego se añaden las líneas de la entrada como de costumbre                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `regex`       | no                              | texto                    | ninguno     | Solo en una entrada de `items`. Una expresión regular (sintaxis de Java). Se quita cada línea en la que encuentra una coincidencia, nunca el nombre del ítem. Con `replace` en `true`, las líneas de la entrada ocupan el lugar de la primera línea que coincide, y no se añade nada cuando ninguna coincide. `position` no hace falta con `regex`. Un patrón no válido se registra en el log con el archivo, el ítem y el patrón, y la clave se ignora                                                                                                                                                                                                                                                                                       |

**Condiciones que el cliente no puede comprobar.** Un `when` que contiene `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, `objective` con `scoreAtLeast`, `luckAtLeast` o `luckAtMost` no se puede comprobar en el cliente, así que esa entrada se omite con un error.

**Quitar y buscar coincidencias.** `lines` se puede omitir en una entrada de `items` que tiene `clear` o `regex`. Las líneas existentes se comparan sin sus códigos de formato, así que `regex` ve `Attack Damage`, nunca `+7 Attack Damage` en color, y el patrón puede coincidir en cualquier parte de la línea. La lista incluye todas las líneas, también las de atributos y encantamientos. Una entrada con `clear` o `regex` se ejecuta después de todos los demás manejadores del cliente con prioridad normal o superior, así que también quita las líneas que otros mods añaden de esa forma, y las del propio pack: las líneas de peso, dieta, bloqueo, afijo y engaste, y las de otras entradas para el mismo ítem. Las líneas propias de la entrada se añaden después de la quita. Las demás entradas conservan su lugar como antes. Un mod que añade sus líneas con la prioridad más baja puede ejecutarse después de esto, y sus líneas se quedan. `clear` y `regex` funcionan solo en un cliente que tiene el pack, y no con `vanillaClients` activo.

Una línea puede mostrar un valor sincronizado con `{data:name|fallback}`. El cliente lee los valores sincronizados que le envía el servidor, así que un cliente sin el mod, o un servidor con `vanillaClients` activo, nunca muestra una entrada con `when`, y muestra el respaldo en una línea.

**Valores del ítem.** Una línea puede mostrar un valor guardado en el ítem que se mira. `{nbt:path}` se sustituye por el valor que hay en esa ruta dentro de la etiqueta propia del ítem, y `{item:path}` hace lo mismo. La ruta se escribe como nombres separados por puntos, y una parte que es un número entero elige ese lugar de una lista, contando desde 0. Funciona igual en las claves de lang y en texto plano.

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

Un número se muestra como entero cuando no tiene fracción, y un valor de texto se muestra sin sus códigos de color. Algo que no está, un lugar más allá del final de una lista, o una parte que contiene más de un valor en lugar de un número o un texto no muestra nada. Un `{nbt:}` sin ruta, y un `{nbt:` abierto que nunca se cierra con `}`, se quedan en la línea tal como están escritos, y el vacío se registra en el log.

## Entradas de idioma condicionales

*entradas de idioma que dependen de una condición*

`<namespace>/langgates/<name>/*.json`

Una carpeta de condición reúne entradas de idioma que un pack carga solo mientras se cumplen sus condiciones, por ejemplo que una opción del pack esté en `true`. El nombre de la carpeta lo eliges tú. `gate.json` indica las condiciones, y cada `<code>.json` a su lado, con el nombre de un archivo de `lang/` como `en_us.json`, contiene solo las entradas que cambia la carpeta.

`assets/mypack/langgates/stupid_names/gate.json` activa la carpeta con una opción del pack.

```json
{
  "requires": ["config:stupidNames"]
}
```

`assets/mypack/langgates/stupid_names/en_us.json` contiene las entradas que cambia.

```json
{
  "block.mypack.block_a": "Stupid Block!"
}
```

| Clave      | Obligatorio | Valor           | Por defecto       | Qué hace                                                                                                                                                                                |
| ---------- | ----------- | --------------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | no          | lista de textos | se aplica siempre | Lo que admite el `requires` de cualquier definición: ids de mods, espacios de nombres de packs, opciones `config:` y rutas `file:`. La carpeta se aplica solo mientras se cumplen todas |

Las entradas de una carpeta sustituyen la misma clave del archivo de idioma y añaden las claves que le faltan, incluso una que ningún archivo de idioma tiene. Mientras ninguna carpeta se cumple, el archivo de idioma se usa tal cual.

Las carpetas de condición se leen cada vez que se carga el idioma, así que F3+T aplica un cambio en los archivos. Cambiar una opción `config:` que usa una carpeta recarga los idiomas al pulsar Hecho en Pack Options, sin reiniciar.

Varias carpetas se acumulan. Se aplican en el orden de los packs, el más bajo primero, y dentro de un pack por nombre de carpeta, sin distinguir mayúsculas; gana la última que fija una clave. Deben cumplirse todos los `requires` de una carpeta, así que dos carpetas con condiciones distintas funcionan como un «o». Una carpeta se aplica sobre el archivo de idioma sea cual sea el pack que tenga uno u otra, pero un archivo `lang/` de un pack del nivel que sobrescribe ([Packs de recursos: quién gana](01-getting-started.md#packs-de-recursos-quién-gana)) sigue ganando a una carpeta de un pack que no lo es.

Una carpeta para claves de vanilla o de otro mod va bajo ese espacio de nombres, `assets/minecraft/langgates/<name>/`, y se apila sobre el jar propio del mod. Para una carpeta que debe aplicarse solo si hay un mod instalado, usa una entrada `file:` o el espacio de nombres de un pack: un id de mod en `requires` que no esté instalado detiene el juego y enumera los mods que necesitan los packs. Un pack escrito para 1.12.2 pone archivos `<code>.lang` en las mismas carpetas ([Packs escritos para 1.12.2](02-how-packs-work.md#packs-escritos-para-1122)).

## Pociones, tipos de poción y elaboración

*fabricación, botín y comercio*

`<namespace>/potions/*.json`

La ruta del archivo es el nombre de registro del efecto, así que `mypack/potions/ruby_sight.json` registra `mypack:ruby_sight`, que luego nombra un tipo de poción.

```json
{
  "name": "effect.mypack.ruby_sight",
  "color": "C0304A",
  "badEffect": false,
  "beneficial": true,
  "instant": false,
  "effectiveness": 0.5,
  "iconTexture": "mypack:textures/effect/ruby_sight.png",
  "attributes": [
    { "attribute": "minecraft:generic.movement_speed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

`<namespace>/potions/*.json`

```json
{
  "color": "C0304A",
  "icon": { "x": 2, "y": 1 }
}
```

| Clave           | Obligatorio | Valor               | Por defecto                                     | Qué hace                                                                                                                           |
| --------------- | ----------- | ------------------- | ----------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `name`          | no          | clave de traducción | `effect.<namespace>.<name>`                     | Lo que ve el jugador                                                                                                               |
| `color`         | no          | color hexadecimal   | `FFFFFF`                                        | Color de las partículas                                                                                                            |
| `badEffect`     | no          | booleano            | `false`                                         | `true`: cuenta como dañino, así que un ojo de araña fermentado lo invierte. `false`: no cuenta como dañino                         |
| `beneficial`    | no          | booleano            | `false`                                         | `true`: se muestra como un efecto bueno. `false`: no se muestra así                                                                |
| `instant`       | no          | booleano            | `false`                                         | `true`: se aplica una sola vez en lugar de con el tiempo. `false`: se aplica con el tiempo                                         |
| `effectiveness` | no          | decimal             | `0.5`                                           | Se acepta para que se cargue un archivo de 1.12.2 y no hace nada en ninguna línea: el vanilla de 1.12.2 tampoco lo lee nunca       |
| `attributes`    | no          | lista de objetos    | ninguno                                         | `attribute` (el id del juego, como `minecraft:generic.movement_speed`), `uuid`, `amount` (`0.0`), `operation` (`0`)                |
| `icon`          | no          | objeto              | ninguno                                         | `x` e `y`, la columna y la fila del icono en la hoja de estados de 1.12.2, cada una `0` si se omite. Solo se lee sin `iconTexture` |
| `iconTexture`   | no          | ruta de textura     | el icono de RDPL, o ninguno si se indica `icon` | Una imagen que aporta un pack, como `mypack:textures/effect/rage.png`, dibujada entera como icono                                  |
| `noAI`          | no          | boolean             | `false`                                         | `true`: un mob con el efecto tiene su IA desactivada hasta que el efecto termina                                                   |

El icono del efecto es la textura `assets/<namespace>/textures/mob_effect/<name>.png`, de 18 por 18 como las del propio juego, y un pack que la aporte ahí siempre gana. En caso contrario, `iconTexture` nombra una imagen que aporta un pack, que se copia allí entera; `icon` por sí solo elige el icono de un efecto de vanilla según su posición en la hoja de estados de 1.12.2, `x` en horizontal e `y` en vertical a partir de 0, como `{ "x": 2, "y": 1 }` para el salto mejorado; y un efecto que no nombra ninguno muestra el icono de RDPL.

### Comportamiento de las pociones

*pociones*

| Ajuste                            | Tipo               | Por defecto | Qué hace                                                                                                                                                           |
| --------------------------------- | ------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `breakSpeed`                      | float, de 0 a 16   | `1.0`       | Multiplicador de la velocidad de minado por nivel; `0` detiene el minado                                                                                           |
| `jump`                            | float, de 0 a 16   | `1.0`       | Multiplicador de la fuerza de salto por nivel; `0` detiene los saltos                                                                                              |
| `blocksSprint`                    | booleano           | `false`     | `true`: un jugador con el efecto no puede correr                                                                                                                   |
| `noAI`                            | boolean            | `false`     | `true`: un mob con el efecto se queda quieto con su IA desactivada                                                                                                 |
| `tickDamage`                      | objeto             | ninguno     | Hace daño a la entidad a un ritmo fijo mientras dure el efecto, con `amount` (`1.0`), `every` (`20` ticks) y `damageType` (`magic`), además de las claves de abajo |
| `tickDamage.perAmplifier`         | float, de 0 a 1000 | `0.0`       | Daño añadido por cada nivel por encima del I                                                                                                                       |
| `tickDamage.halvesPerAmplifier`   | booleano           | `false`     | `true`: cada nivel por encima del I reduce `every` a la mitad; con 0 golpea en cada tick                                                                           |
| `tickDamage.fireImmuneMultiplier` | float, de 0 a 100  | `1.0`       | Multiplicador de daño sobre las entidades que el fuego no puede dañar                                                                                              |
| `tickDamage.ignoresHurtTime`      | booleano           | `false`     | `true`: cada golpe acierta completo, incluso justo después de otro                                                                                                 |

### Tipos de poción

*pociones, tipos de poción y elaboración*

`<namespace>/potion_types/*.json`

La ruta del archivo es el nombre de registro del tipo de poción, que luego nombra un ítem `potion_bottle` en `potionTypes`.

```json
{
  "baseName": "ruby_sight",
  "effects": [
    { "potion": "mypack:ruby_sight", "duration": 3600, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

| Clave      | Obligatorio | Valor            | Por defecto                       | Qué hace                                                                                                                                                                                                                                                                                                                     |
| ---------- | ----------- | ---------------- | --------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `baseName` | no          | cadena           | el espacio de nombres y el nombre | Nombra la poción: la clave de idioma `item.minecraft.potion.effect.<baseName>`, con `splash_potion`, `lingering_potion` o `tipped_arrow` en lugar de `potion` para las otras formas. Una `potion_bottle` que la contenga muestra el mismo nombre, y las claves `potion.effect.<baseName>` de un pack de 1.12.2 se convierten |
| `effects`  | sí          | lista de objetos |                                   | Véase más abajo                                                                                                                                                                                                                                                                                                              |

Cada efecto admite `potion` (obligatorio), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) y `showParticles` (`true`).

### Elaboración de pociones

*pociones, tipos de poción y elaboración*

`<namespace>/brewing/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" }
  ]
}
```

Cada entrada es o bien `input`, `ingredient` y `output`, que elabora un ítem a partir de otro, o bien `from`, `ingredient` y `to`, que convierte un tipo de poción en otro. `ingredient` es obligatorio en ambos casos, y una entrada admite además `requires`, de modo que se pueda omitir una receta sin omitir el archivo. `remove` (por defecto `false`) quita la receta descrita en lugar de añadirla, incluidas las recetas propias del juego.

## Encantamientos

*fabricación, botín y comercio*

`<namespace>/enchantments/*.json`

La ruta del archivo es el nombre de registro del encantamiento, así que `mypack/enchantments/venom_edge.json` registra `mypack:venom_edge`. Va en los ítems de su `category` y en cada ítem nombrado en `items`; la mesa de encantamientos lo ofrece, el botín lo lleva y los aldeanos comercian con él como con cualquier otro. Un archivo de [Objetos ligados al alma](#objetos-ligados-al-alma) también puede convertir un encantamiento en una marca.

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 } }
  ],
  "requires": ["mypack"]
}
```

| Clave          | Obligatorio | Valor                                                                                                                               | Por defecto                                   | Qué hace                                                                                                                                               |
| -------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`         | no          | clave de traducción                                                                                                                 | `enchantment.<namespace>.<name>`              | Lo que ve el jugador                                                                                                                                   |
| `maxLevel`     | no          | número entero de 1 a 255                                                                                                            | `1`                                           | El nivel más alto. Un valor fuera del rango se recorta, con una línea de error                                                                         |
| `rarity`       | no          | `common`, `uncommon`, `rare`, `very_rare`                                                                                           | `common`                                      | Con qué frecuencia lo eligen la mesa de encantamientos y el botín: peso 10, 5, 2 o 1                                                                   |
| `slots`        | no          | lista de `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`                                                                     | `["mainhand"]`                                | Dónde debe sostenerse o llevarse el ítem para que el encantamiento cuente                                                                              |
| `category`     | no          | `armor`, `armor_head`, `armor_chest`, `armor_legs`, `armor_feet`, `weapon`, `digger`, `fishing_rod`, `breakable`, `bow`, `wearable` | ninguna                                       | Los tipos de ítem que lo admiten. `weapon` son las espadas y `digger` son hachas, picos y palas                                                        |
| `items`        | no          | lista de ids de ítems                                                                                                               | ninguno                                       | Otros ítems que lo admiten, o los únicos cuando no hay `category`                                                                                      |
| `treasure`     | no          | booleano                                                                                                                            | `false`                                       | `true`: solo se encuentra como botín o en intercambios, la mesa de encantamientos nunca lo ofrece. `false`: la mesa de encantamientos puede ofrecerlo  |
| `minCost`      | no          | objeto con `base` y `perLevel`                                                                                                      | `11` y `10`                                   | El poder de encantamiento que necesita el nivel                                                                                                        |
| `maxCost`      | no          | objeto con `base` y `perLevel`                                                                                                      | el `base` de `minCost` más 5, y su `perLevel` | El mayor poder de encantamiento con el que el nivel aún aparece                                                                                        |
| `incompatible` | no          | lista de ids de encantamiento                                                                                                       | ninguno                                       | Encantamientos que no pueden compartir ítem con este, en la mesa de encantamientos, el yunque y `/enchant`. Basta con listarlo en uno de los dos lados |
| `effects`      | no          | lista de objetos                                                                                                                    | ninguno                                       | Lo que hace el encantamiento, véase abajo                                                                                                              |
| `requires`     | no          | lista de ids de mods                                                                                                                | ninguno                                       | Omite el archivo cuando falta alguno de esos mods                                                                                                      |

Un archivo sin `category` ni `items` se omite con una línea de error en el registro, igual que uno sin ranura utilizable. Un id en `items` que ningún mod instalado aporta no hace daño. Los costes siguen `base + perLevel * (level - 1)`.

Cada entrada de `effects` tiene un `type`:

| Tipo           | Claves                                  | Qué hace                                                                                                                                                                                                                                                 |
| -------------- | --------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `protection`   | `from`, `amount`                        | Cuenta como puntos de protección en la armadura puesta, igual que los encantamientos de protección de vanilla. `from` enumera `all`, `fire`, `fall`, `explosion` y `projectile` (si se omite, vale `all`, que no cubre el daño que ignora la protección) |
| `damage`       | `mob`, `amount`                         | Daño extra con el arma, contra mobs `any` (por defecto), `undead`, `arthropod` o `illager`                                                                                                                                                               |
| `apply_effect` | `on`, `potion`, `duration`, `amplifier` | Da un efecto de poción. `on` es `attack` (lo recibe el mob golpeado, por defecto) o `hurt` (lo recibe el atacante cuando golpean a quien lo lleva). `potion` es obligatorio, `duration` va en ticks (`100`) y `amplifier` va de 0 a 255 (`0`)            |

`amount` y `duration` usan el mismo par `base` y `perLevel` que los costes, y `protection` redondea ambos hacia abajo a puntos enteros. Un efecto `protection` en una ranura que no es de armadura, y un `apply_effect` que nombra una poción desconocida, se omiten con una línea de error.

El registro de encantamientos se guarda con el mundo, igual que las pociones propias. Quitar el pack lleva al servidor por el aviso de entradas que faltan de Forge, que pide una confirmación y hace antes una copia de seguridad del mundo; un servidor dedicado espera a que se confirme, salvo que arranque con `-Dfml.queryResult=confirm`. El id sigue reservado para que ningún otro encantamiento lo ocupe, los ítems lo conservan en su etiqueta como id de texto, vanilla lo ignora mientras falta el pack, y al devolver el pack vuelve.

## Trabajo en el yunque

*fabricación, botín y comercio*

`<namespace>/anvils/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Cada archivo es un trabajo.

Coloca el ítem indicado en la ranura izquierda de un yunque y su ítem `with` en la derecha, y el yunque ofrece de vuelta el de la izquierda con los encantamientos indicados, o su `result`, por los niveles señalados; se gasta uno de cada salvo que un recuento pida más, y el resto de cualquiera de las pilas se queda en el yunque. Sacarlo puede además otorgar un logro, y el ítem puede quedar bloqueado para su uso hasta que se consiga ese logro: una espada que solo se puede blandir una vez trabajada.

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "result": "minecraft:golden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "grants": "mypack:sword_rite",
  "locks": true
}
```

| Clave                                                                       | Obligatorio | Valor                                                      | Por defecto       | Qué hace                                                                                                                                                                                                                                                                                   |
| --------------------------------------------------------------------------- | ----------- | ---------------------------------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`                                                                      | sí          | nombre de ítem, una lista de ellos o `{ "item", "count" }` |                   | Lo que va en la ranura izquierda, cualquier ítem de una lista, y cuántos de ellos necesita un trabajo, uno por defecto; el resto de la pila queda para el siguiente. `{ "item": "minecraft:coal", "count": 8 }` con un `result` de diamante son ocho carbones por un diamante              |
| `with`                                                                      | sí          | nombre de ítem, una lista de ellos o `{ "item", "count" }` |                   | Lo que va en la ranura derecha, cualquier ítem de una lista, y cuántos se gastan, uno por defecto: `{ "item": "minecraft:coal", "count": 10 }` pide una pila de al menos diez y toma diez. Un yunque nunca responde ante un ítem solitario, así que todo trabajo es una pareja             |
| `result`                                                                    | no          | nombre de ítem, o `{ "item", "count" }`                    | el ítem izquierdo | Lo que sale en lugar del ítem izquierdo, y cuántos, uno por defecto, conservando las etiquetas del ítem izquierdo, de modo que un pico de hierro irrompible y diez carbones pueden volver como uno de diamante irrompible. Los encantamientos se aplican a lo que salga                    |
| `levels`                                                                    | no          | entero                                                     | `1`               | Los niveles de experiencia que cuesta el trabajo, 1 como mínimo                                                                                                                                                                                                                            |
| `enchantments`                                                              | no          | objeto de nombre de encantamiento a nivel                  | ninguno           | Con lo que vuelve el ítem. Un nivel que ya tiene a esa altura o por encima se deja como está, y si no hay nada que subir el yunque no ofrece nada, salvo que se indique `grants`                                                                                                           |
| `grants`                                                                    | no          | `namespace:path`                                           | ninguno           | Un logro que se obtiene al sacar el trabajo. Inclúyelo en `advancements/` con un criterio `impossible`, para que nada más lo consiga                                                                                                                                                       |
| `locks`                                                                     | no          | booleano                                                   | `false`           | `true`: hasta que el jugador tenga `grants`, el ítem no se puede blandir contra nada, usar ni emplear para excavar; se le informa de qué espera cuando le llega a la mano. Ponerlo en el yunque sigue estando permitido, que es como se desbloquea. `false`: el ítem nunca queda bloqueado |
| `advancement`                                                               | no          | `namespace:path`                                           | ninguno           | Un logro que el jugador debe tener antes de que se ofrezca el trabajo, así que sin él la ranura de resultado queda vacía. A diferencia de `grants`, que el trabajo otorga, aquí es un requisito previo                                                                                     |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no          | igual que las claves `needs` de un ítem                    | ninguno           | Las claves de condición, iguales que las `needs` de un ítem: el trabajo solo se ofrece a un jugador que las cumpla                                                                                                                                                                         |

Las reparaciones y combinaciones propias del yunque no se tocan: esto solo responde cuando la izquierda contiene un ítem indicado y la derecha contiene su `with`.

Un mob con `collectsExperience` también gasta aquí sus niveles. Mientras tenga `item` en la mano principal y `with` en la secundaria y tenga `levels` que pagar, va hasta un yunque, un yunque astillado o un yunque dañado situado a 16 bloques en horizontal y 4 arriba o abajo, y lo trabaja una vez que está a 3 bloques: los niveles se descuentan de los suyos igual que de los de un jugador, `with` se consume, el yunque se desgasta como con un jugador, y el trabajo acaba en su mano principal. Al pasar por encima de un ítem soltado que algún trabajo de yunque nombre en `with`, lo recoge a su mano secundaria. `grants` y `locks` solo afectan a los jugadores, así que un mob no obtiene nada de `grants` y ningún bloqueo lo frena.

El trabajo de yunque de un mob ignora `advancement` y las claves de condición, ya que un mob no tiene logros ni condición de equipo.

### Demasiado caro

Un archivo con `tooExpensive` mueve el punto en el que el yunque se rinde. Un trabajo que cuesta esos niveles o más muestra «¡Demasiado caro!» y no se puede sacar, salvo en modo creativo, y un simple cambio de nombre sigue costando como mucho un nivel menos. Puede ir en su propio archivo o junto a un trabajo, y gana el archivo cargado el último.

```json
{
  "tooExpensive": 60
}
```

| Clave          | Obligatorio | Valor                | Por defecto | Qué hace                                                                        |
| -------------- | ----------- | -------------------- | ----------- | ------------------------------------------------------------------------------- |
| `tooExpensive` | sí          | entero, de 1 a 32767 | `40`        | El coste en niveles a partir del cual el trabajo en el yunque es demasiado caro |

### Reglas del yunque

Un archivo con `match` cambia cómo el yunque repara y combina el ítem que nombra. Una clave omitida mantiene la forma vanilla, así que un archivo con solo `match` funciona exactamente como vanilla. El cambio de nombre nunca se toca: su nivel y el coste de trabajo previo que llevan los ítems se siguen sumando a cualquier coste fijado aquí.

```json
{
  "match": "minecraft:iron_sword",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| Clave                                                                       | Obligatorio | Valor                                        | Por defecto                               | Qué hace                                                                                                                                                             |
| --------------------------------------------------------------------------- | ----------- | -------------------------------------------- | ----------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`                                                                     | sí          | nombre de ítem, `#tag` o `*`                 |                                           | El ítem de la ranura izquierda al que se aplica la regla. Un nombre de ítem gana a un tag y un tag a `*`; entre dos del mismo tipo gana el archivo cargado el último |
| `advancement`                                                               | no          | `namespace:path`                             |                                           | Un logro que el jugador debe tener antes de que se aplique la regla. Si no se cumple, el yunque responde como en vanilla                                             |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no          | igual que las claves `needs` de un ítem      |                                           | Las claves de condición, iguales que las `needs` de un ítem. Si no se cumplen, el yunque responde como en vanilla                                                    |
| `repairWith`                                                                | no          | nombre de ítem, `#tag` o `*`                 | el material de reparación propio del ítem | Lo que lo repara desde la ranura derecha                                                                                                                             |
| `repairPerUnit`                                                             | no          | número mayor que 0 hasta 1                   | `0.25`                                    | La parte de la durabilidad total que devuelve cada ítem de reparación                                                                                                |
| `repairCost`                                                                | no          | entero de 1 a 32767, o `{ "multiplier": n }` | vanilla                                   | Los niveles que cuesta una reparación. Un número sustituye el precio vanilla, y un multiplicador mayor que 0 hasta 100 lo escala, redondeado y como mínimo 1         |
| `combineCost`                                                               | no          | como `repairCost`                            | vanilla                                   | Lo mismo al unir dos de ese ítem                                                                                                                                     |
| `bookCost`                                                                  | no          | como `repairCost`                            | vanilla                                   | Lo mismo con un libro encantado en la ranura derecha                                                                                                                 |
| `penalty`                                                                   | no          | `"vanilla"`, `"none"` o `{ "factor": n }`    | `"vanilla"`                               | Cómo crece el coste de trabajo previo con cada uso. Vanilla lo duplica y suma uno, `none` lo deja donde está, y un factor de 0 a 16 lo multiplica y suma uno         |
| `repair`                                                                    | no          | booleano                                     | `true`                                    | `true`: el yunque lo repara. `false`: el yunque no lo repara                                                                                                         |
| `combine`                                                                   | no          | booleano                                     | `true`                                    | `true`: el yunque une dos de ellos. `false`: el yunque no une dos de ellos; los libros encantados siguen aplicándose                                                 |

## Afijos y engastes

*fabricación, botín y comercio*

`<namespace>/affixes/*.json`, `<namespace>/gems/*.json`

Los nombres de archivo los eliges tú, solo se leen las carpetas, y varios archivos se acumulan. Un archivo de afijos nombra un ítem y las bonificaciones que puede sacar al azar, y un archivo de gema nombra un ítem que encaja en un engaste.

Un ítem que coincide se tira una vez, la primera vez que un jugador lo sostiene, y conserva lo que sacó. Las gemas entran en sus engastes en un yunque por los niveles de la gema. El ítem no debe apilarse. Un paquete retirado deja los valores sacados en la pila.

Con un ítem ya tirado que tiene un engaste vacío en la ranura izquierda de un yunque y una gema en la derecha, el yunque devuelve el ítem con la gema en su primer engaste vacío y la bonificación de la gema añadida, y gasta una gema. Un ítem sin engaste vacío no recibe ninguna oferta, y una gema nunca se vuelve a sacar. La descripción emergente del ítem muestra cada afijo con su `name`, luego cada engaste, vacío o con su gema.

```json
{
  "item": "minecraft:diamond_sword",
  "rolls": { "min": 1, "max": 2 },
  "sockets": { "min": 0, "max": 3 },
  "affixes": [
    { "name": "Keen", "attribute": "generic.attackDamage", "min": 1.0, "max": 3.0, "operation": 0, "slot": "mainhand", "weight": 3 }
  ]
}
```

| Clave     | Obligatorio | Valor              | Predeterminado | Qué hace                                                                                      |
| --------- | ----------- | ------------------ | -------------- | --------------------------------------------------------------------------------------------- |
| `item`    | sí          | nombre de ítem     |                | El ítem que se tira. No debe apilarse: un ítem apilable es un error y se omite el archivo     |
| `rolls`   | no          | `{ "min", "max" }` | `1`            | Cuántos afijos distintos saca                                                                 |
| `sockets` | no          | `{ "min", "max" }` | `0`            | Cuántos engastes para gemas saca                                                              |
| `affixes` | sí          | lista de objetos   |                | Lo que puede sacar, cada entrada como abajo. Una entrada con un atributo desconocido se omite |

Cada entrada de `affixes` admite:

| Clave       | Obligatorio | Valor                                                          | Predeterminado | Qué hace                                                                                                |
| ----------- | ----------- | -------------------------------------------------------------- | -------------- | ------------------------------------------------------------------------------------------------------- |
| `name`      | no          | texto, o una clave de idioma                                   | ninguno        | La línea que la descripción emergente del ítem muestra para él                                          |
| `attribute` | sí          | nombre de atributo                                             |                | Lo que cambia, como `generic.attackDamage` o `generic.maxHealth`                                        |
| `min`       | no          | número                                                         | `0`            | Lo mínimo que suma                                                                                      |
| `max`       | no          | número                                                         | `min`          | Lo máximo que suma. Valores iguales dan una bonificación exacta, si no se tira entre ambos              |
| `operation` | no          | `0`, `1` o `2`                                                 | `0`            | `0` suma al atributo, `1` multiplica su base, `2` multiplica el total                                   |
| `slot`      | no          | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet` o `any` | `any`          | La ranura en la que debe estar el ítem para que cuente la bonificación                                  |
| `weight`    | no          | entero                                                         | `1`            | Qué tan probable es frente a los demás. Los afijos de un ítem son distintos entre sí, elegidos por peso |

```json
{
  "item": "minecraft:emerald",
  "name": "Emerald",
  "attribute": "generic.maxHealth",
  "amount": 2.0,
  "operation": 0,
  "slot": "any",
  "levels": 1
}
```

| Clave       | Obligatorio | Valor                                                          | Predeterminado | Qué hace                                                                                                                          |
| ----------- | ----------- | -------------------------------------------------------------- | -------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `item`      | sí          | nombre de ítem                                                 |                | La gema, que va en la ranura derecha del yunque                                                                                   |
| `name`      | no          | texto, o una clave de idioma                                   | el ítem        | Lo que muestra la descripción emergente cuando la gema está en un engaste                                                         |
| `attribute` | sí          | nombre de atributo                                             |                | Lo que cambia la gema                                                                                                             |
| `amount`    | no          | número                                                         | `0`            | Lo que suma                                                                                                                       |
| `operation` | no          | `0`, `1` o `2`                                                 | `0`            | Como en un afijo                                                                                                                  |
| `slot`      | no          | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet` o `any` | `any`          | Como en un afijo                                                                                                                  |
| `levels`    | no          | entero                                                         | `1`            | Los niveles de experiencia que cuesta engastar la gema, 1 como mínimo y siempre por debajo del punto de demasiado caro del yunque |

## Mesa de encantamientos

*fabricación, botín y comercio*

`<namespace>/enchanting/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se suman. Un archivo con `enchantment` da forma a un encantamiento, uno con `match` a un ítem, y cualquier otro ajusta la mesa entera. Una clave omitida mantiene la forma vanilla, así que un archivo con solo `enchantment` o `match` no cambia nada. El ajuste `enchanting` de la categoría `data` de la configuración desactiva toda la carpeta.

### Cada encantamiento

```json
{
  "enchantment": "minecraft:sharpness",
  "weight": 30,
  "minLevel": 2,
  "maxLevel": 4
}
```

| Clave         | Obligatorio | Valor                   | Por defecto | Qué hace                                                                                                                          |
| ------------- | ----------- | ----------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `enchantment` | sí          | nombre de encantamiento |             | El encantamiento al que se refiere el archivo                                                                                     |
| `off`         | no          | booleano                | `false`     | `true`: la mesa nunca lo ofrece; el botín, el comercio y los yunques todavía pueden. `false`: la mesa lo ofrece como de costumbre |
| `weight`      | no          | entero, 1 o más         | el suyo     | Con qué frecuencia sale frente a los demás; en vanilla va de 1 para los más raros a 10                                            |
| `minLevel`    | no          | entero, 1 o más         | el suyo     | El nivel más bajo que ofrece la mesa                                                                                              |
| `maxLevel`    | no          | entero, 1 o más         | el suyo     | El nivel más alto que ofrece la mesa, que puede pasar del máximo propio del encantamiento                                         |

### Cada ítem

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| Clave            | Obligatorio | Valor                             | Por defecto               | Qué hace                                                                                                                                                                              |
| ---------------- | ----------- | --------------------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`          | sí          | nombre de ítem, `#tag` o `*`      |                           | El ítem en la mesa. Un nombre de ítem gana a un tag y un tag a `*`; entre dos del mismo tipo gana el archivo cargado el último                                                        |
| `enchantable`    | no          | booleano                          | vanilla                   | `true` deja que la mesa acepte un ítem que vanilla rechaza, y `false` rechaza uno que aceptaría                                                                                       |
| `enchantability` | no          | entero, 1 o más                   | el propio del ítem        | Lo bien que acepta encantamientos: un valor más alto saca encantamientos más fuertes y más numerosos. En vanilla va de 1 a 25; las herramientas de diamante tienen 10 y las de oro 22 |
| `enchantments`   | no          | lista de nombres de encantamiento | lo que encaja con el ítem | Los únicos encantamientos que la mesa puede sacar para él, encajen o no de otro modo                                                                                                  |

Un ítem que se vuelve encantable sin tener encantabilidad propia necesita también `enchantability`, o nunca saldrá nada para él.

### La mesa entera

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "keepLapis": true
}
```

| Clave           | Obligatorio | Valor                                | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                |
| --------------- | ----------- | ------------------------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantLevels` | no          | lista de 3 enteros, cada uno 1 o más | al azar     | El nivel que pide cada ranura, de arriba abajo, en lugar del sorteado; sus encantamientos se sortean también a ese nivel                                                                                                                                                                                                                |
| `enchantCosts`  | no          | lista de 3 enteros, cada uno 0 o más | `[1, 2, 3]` | Los niveles que quita cada ranura al elegirla                                                                                                                                                                                                                                                                                           |
| `lapisCosts`    | no          | lista de 3 enteros, cada uno 1 o más | `[1, 2, 3]` | El lapislázuli que quita cada ranura al elegirla, que debe estar en la mesa                                                                                                                                                                                                                                                             |
| `shelfCap`      | no          | entero, 0 o más                      | `15`        | Cuántas librerías cuentan como máximo                                                                                                                                                                                                                                                                                                   |
| `shelfPower`    | no          | número de 0 a 16                     | `1`         | Cuánto cuenta cada librería, redondeado sobre el total                                                                                                                                                                                                                                                                                  |
| `keepLapis`     | no          | booleano                             | `false`     | `true` hace que el lapislázuli puesto en la mesa se quede ahí al cerrar la pantalla, se muestre al siguiente jugador que la abra y se suelte al romper la mesa. Un segundo jugador que la abra mientras otro la tiene abierta encuentra la ranura vacía. `false`: el lapislázuli no se queda y vuelve al jugador al cerrar la pantalla. |

La pantalla sigue dibujando el uno, dos y tres de vanilla junto a las ranuras y en sus descripciones emergentes; lo que la mesa comprueba y quita sigue al archivo.

## Dormir

`<namespace>/sleeping/*.json` define cómo funcionan las camas y el salto de la noche en todo el servidor. El nombre del archivo lo elige el pack; varios archivos se apilan, una clave que pone un archivo posterior gana, y una clave que se omite conserva el valor de vanilla.

```json
{
  "bedSetsSpawn": false,
  "bedSpawnByDay": true,
  "sleepShare": 50,
  "sleepLeavesOutBelow": 54,
  "sleepSays": "rdpl.sleep.asleep",
  "wakeSays": "rdpl.sleep.awake",
  "morningSays": "rdpl.sleep.morning",
  "sleepSaysIn": "chat"
}
```

| Clave                 | Obligatoria | Valor                   | Predeterminado | Qué hace                                                                                                                                                                                                                                                              |
| --------------------- | ----------- | ----------------------- | -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bedSetsSpawn`        | no          | booleano                | `true`         | `true`: dormir en una cama mueve el punto de aparición. `false`: dormir en una cama ya no mueve un punto de aparición que el jugador tenga; la pantalla de la cama recibe un botón Fijar aparición. Un jugador sin punto de aparición válido sigue recibiendo la cama |
| `bedSpawnByDay`       | no          | booleano                | `false`        | `true` y usar una cama de día fija el punto de aparición allí, salvo que el jugador se agache. `false`: una cama usada de día no fija el punto de aparición. Solo se lee cuando `bedSetsSpawn` es `false`                                                             |
| `sleepShare`          | no          | entero de 0 a 100       | `100`          | Porcentaje de los jugadores contados que deben estar dormidos para saltar la noche; `0` significa que basta con un durmiente                                                                                                                                          |
| `sleepLeavesOutBelow` | no          | entero (Y)              | ninguno        | Los jugadores despiertos por debajo de esta Y quedan fuera del recuento                                                                                                                                                                                               |
| `sleepSays`           | no          | clave de idioma o texto | ninguno        | Línea para los jugadores de esa dimensión cuando alguien se duerme                                                                                                                                                                                                    |
| `wakeSays`            | no          | clave de idioma o texto | ninguno        | Línea cuando alguien sale de la cama mientras aún es de noche                                                                                                                                                                                                         |
| `morningSays`         | no          | clave de idioma o texto | ninguno        | Línea cuando dormir salta la noche                                                                                                                                                                                                                                    |
| `sleepSaysIn`         | no          | `chat` o `bar`          | `chat`         | Dónde se muestran las tres líneas: en el chat o en la barra de acción                                                                                                                                                                                                 |

Las líneas usan `%1$s` el nombre del jugador, `%2$s` los jugadores dormidos, `%3$s` los jugadores contados y `%4$s` los jugadores que quedan fuera; la línea de la mañana nombra a uno de los últimos jugadores dormidos. Un valor es una de las claves listas de RDPL (`rdpl.sleep.asleep`, `rdpl.sleep.awake`, `rdpl.sleep.morning`), una clave del archivo de idioma del pack o texto plano, que se muestra tal como está escrito.

Con `bedSetsSpawn` en `false`, la pantalla de la cama muestra el botón Fijar aparición cuando la cama no es el punto de aparición del jugador, una línea azul cuando sí lo es, una línea roja cuando el jugador aún no tiene punto de aparición y esta cama pasa a serlo, y una línea verde una vez que el botón la ha movido. Un punto de aparición fijado con `/spawnpoint` cuenta como uno que el jugador tiene. Con `bedSpawnByDay`, la línea propia de vanilla dice que el punto de aparición se ha fijado. Un jugador sin RDPL en el cliente no recibe el botón, y el punto de aparición se queda donde estaba.

`sleepShare` fija la regla de juego `playersSleepingPercentage` en todas las dimensiones al arrancar el servidor; una dimensión cuyo propio archivo `gamerules` menciona esa regla conserva su valor, y el `/gamerule` de un operador se restablece en el siguiente arranque mientras la clave esté puesta. `sleepLeavesOutBelow` es el recuento propio de RDPL, así que el recuento de jugadores dormidos en la barra de acción de vanilla sigue mostrando los números de vanilla.

Un `rules.sleep` en `false` en un entorno impide que una dimensión duerma en absoluto ([Entornos](06-the-world-1.md#entornos)).

## Drops de bloques

*fabricación, botín y comercio*

`<namespace>/block_drops/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

La tabla de botín de un bloque decide qué suelta, pero aportar una se apodera de toda la tabla, y una tabla de botín no puede dar experiencia. Una regla de aquí nombra un bloque y lo que suelta al romperlo además de los drops habituales, o en lugar de ellos, experiencia incluida, y deja en paz la tabla propia del bloque.

```json
{
  "block": "minecraft:stone",
  "replace": false,
  "advancement": "mypack:deep_miner",
  "luckAtLeast": 1,
  "drops": [
    { "item": "minecraft:diamond", "count": "1-2", "chance": 0.05, "fortune": 1, "silkTouch": "never" },
    { "item": "minecraft:emerald", "silkTouch": "only" },
    { "experience": "2-4", "chance": 0.5 }
  ]
}
```

`<namespace>/block_drops/*.json`

```json
{
  "block": "minecraft:wheat",
  "properties": { "age": "7" },
  "drops": [
    { "item": "minecraft:gold_nugget", "chance": 0.1 }
  ]
}
```

Una regla puede ejecutar un script en lugar de sus drops, o junto a ellos. Esta ejecuta un archivo de script con un argumento y un include compartido, y no suelta drops propios:

```json
{
  "block": "minecraft:stone",
  "scriptFile": "scripts/deep_stone.js",
  "args": { "tier": 2 },
  "include": ["scripts/common.js"]
}
```

| Clave                                                                                                   | Obligatorio       | Valor                                    | Por defecto | Qué hace                                                                                                                                                                                                                                         |
| ------------------------------------------------------------------------------------------------------- | ----------------- | ---------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `block`                                                                                                 | sí                | id de bloque                             |             | El bloque que vigila la regla                                                                                                                                                                                                                    |
| `properties`                                                                                            | no                | objeto de propiedad a valor              | ninguno     | Solo los estados con estos valores, como `{ "axis": "x" }` en un tronco; sin ello, todos los estados. Un `meta` de 1.12.2 no se lee                                                                                                              |
| `replace`                                                                                               | no                | booleano                                 | `false`     | `true`: los drops habituales se descartan antes de sortear estos. `false`: se conservan junto a estos                                                                                                                                            |
| `advancement`                                                                                           | no                | `namespace:path`                         | ninguno     | La regla cuenta solo para un jugador que tenga ese logro, así que el mismo bloque puede soltar una cosa antes y otra después                                                                                                                     |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no                | como en un bloqueo de receta             | ninguno     | La condición que necesita el jugador que rompe el bloque, comprobada como para un bloqueo de receta. Una rotura sin jugador nunca la cumple                                                                                                      |
| `luckAtLeast`, `luckAtMost`                                                                             | no                | decimal                                  | ninguno     | El atributo Suerte del jugador debe ser al menos, o como mucho, este valor. Una rotura sin jugador nunca lo cumple                                                                                                                               |
| `once`                                                                                                  | no                | objeto                                   | ninguno     | Hace que la regla se dispare una vez por cada jugador. `per` debe ser `player` y `grant` el id de un logro. La regla se aplica a un jugador que aún no tiene ese logro, y el logro se le concede en cuanto la regla se ha ejecutado. Véase abajo |
| `runs`                                                                                                  | no                | id de función                            | ninguno     | Una función que se ejecuta cada vez que la regla se aplica, como el jugador que rompió el bloque, o en el bloque cuando no hubo jugador. Una función que ningún pack aporta se registra en el log                                                |
| `where`                                                                                                 | no                | objeto                                   | ninguno     | `dimensions`, `environments`, `seasons`, `biomes` y `structures`, comprobados en el bloque. Si no está, vale en todas partes                                                                                                                     |
| `when`                                                                                                  | no                | objeto                                   | ninguno     | Juzga la rotura con las mismas claves que el `when` de una carta. Si falta, no hay comprobación                                                                                                                                                  |
| `script`                                                                                                | no                | texto                                    | ninguno     | Texto del script en línea en lugar de `scriptFile`, nunca ambos. Ve `pos`, la posición del bloque, con `drops` y `state` junto a él. Devolver `"cancel"` anula los drops                                                                         |
| `scriptFile`                                                                                            | no                | `scripts/<name>.js`                      | ninguno     | Un archivo de script que se ejecuta igual que `script`, en su lugar                                                                                                                                                                              |
| `args`                                                                                                  | no                | objeto                                   | ninguno     | Los valores que el script lee como `args`. Un valor que no es un objeto se registra y se ignora                                                                                                                                                  |
| `include`                                                                                               | no                | `scripts/<name>.js` o una lista de ellos | ninguno     | Archivos de script que se ejecutan primero, en el mismo ámbito que el script                                                                                                                                                                     |
| `drops`                                                                                                 | no, con un script | lista de drops                           |             | Cada uno se sortea por separado cuando se rompe el bloque                                                                                                                                                                                        |

Cada drop:

| Clave        | Obligatorio                | Valor                      | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                           |
| ------------ | -------------------------- | -------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | sí, salvo con `experience` | id de ítem                 |             | Lo que suelta                                                                                                                                                                                                                                                                                                                                      |
| `experience` | no                         | número o `low-high`        |             | En lugar de un ítem, esa cantidad de experiencia en forma de orbes, sorteada de manera uniforme dentro del rango. `chance` y `silkTouch` se aplican igual que con un ítem                                                                                                                                                                          |
| `count`      | no                         | número o `low-high`        | `1`         | Cuántos, sorteados de manera uniforme dentro del rango                                                                                                                                                                                                                                                                                             |
| `chance`     | no                         | decimal                    | `1.0`       | La probabilidad de que el drop se produzca, siendo `0.05` una rotura de cada veinte                                                                                                                                                                                                                                                                |
| `fortune`    | no                         | entero                     | `0`         | Hasta tantos extra por nivel de Fortuna de la herramienta                                                                                                                                                                                                                                                                                          |
| `silkTouch`  | no                         | `either`, `only` o `never` | `either`    | Si el drop necesita una recolección con Toque de seda, la rechaza o le da igual. Es una cuando un jugador rompe, con una herramienta con Toque de seda, un bloque que se puede recolectar con Toque de seda como lo decidía 1.12.2: un bloque completo sin entidad de bloque, o paneles de vidrio, barrotes de hierro, telarañas y cofres de Ender |

Las reglas ven toda rotura que suelta el botín del bloque, como hacía 1.12.2: la de un jugador, y las explosiones, los pistones, el agua que fluye, los mobs y un mob del pack que cave a través del bloque, que sortean toda regla sin `advancement`. Cuando una explosión reduce los drops propios del bloque, cada ítem sorteado sobrevive con las mismas probabilidades; la experiencia no se reduce. Varias reglas para un mismo bloque se aplican todas, y un `replace` en cualquiera de ellas borra primero los drops habituales.

Un `when` también admite un miembro `script`. Una regla con un script y sin drops es válida. El script se ejecuta después de la función `runs`, y un script que devuelve `"cancel"` anula los drops de esa rotura. Todo el contrato de los scripts está en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición).

**Una etiqueta en `block`.** `block` también puede ser una etiqueta de bloques escrita con `#`, como `"#minecraft:logs"`, y una regla sobre una etiqueta admite un objeto `properties` opcional que la limita a los bloques con esos valores de estado, igual que una regla sobre un solo bloque. Un id de etiqueta no válido se registra y el archivo se ignora. Los miembros se calculan la primera vez que hace falta la regla y de nuevo después de una recarga.

**Una vez por jugador.** `once` entrega una recompensa una sola vez a cada jugador, usando un logro para recordar quién la ha tenido. `per` (que debe ser `player`) y `grant` son obligatorios, y el archivo se ignora con una línea en el log cuando falta cualquiera de los dos o cuando `once` no es un objeto. La regla solo cuenta para un jugador real en un servidor, nunca para una explosión, una máquina o un jugador falso, y solo mientras ese jugador no tenga el logro `grant`. Después de que la regla haya soltado sus ítems y ejecutado su función, al jugador se le concede el logro, así que la siguiente rotura no hace nada. Si ningún pack aporta el logro, el log dice que la regla se omite, y nunca se aplica. `once` puede combinarse con `advancement`, que también debe cumplirse.

```json
{
  "block": "minecraft:dirt",
  "replace": true,
  "once": { "per": "player", "grant": "mypack:first_dirt" },
  "runs": "mypack:first_dirt",
  "drops": [ { "item": "minecraft:diamond" } ]
}
```

## Cosecha con clic derecho

*fabricación, botín y comercio*

`<namespace>/harvests/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Un clic derecho sobre un cultivo maduro normalmente no hace nada. Un archivo aquí hace que los cultivos nombrados se cosechen cuando un jugador les hace clic derecho estando maduros: el cultivo suelta sus drops habituales y se vuelve a plantar donde está con edad 0, de modo que un clic hace el trabajo de romperlo y plantar una semilla. Sin archivo no cambia nada, y un pack que quiera dejar la elección al jugador pone una entrada `config:` en `requires`, como se describe en Opciones de pack.

```json
{
  "requires": ["config:enableRightClickHarvest"],
  "crops": ["minecraft:wheat", "minecraft:carrots", "minecraft:potatoes", "minecraft:beetroots", "minecraft:nether_wart"],
  "replant": true
}
```

`<namespace>/harvests/*.json`

```json
{
  "crops": ["minecraft:beetroots", "minecraft:nether_wart"],
  "age": 3,
  "replant": true
}
```

| Clave                                                                                                   | Obligatorio | Valor                        | Por defecto                         | Qué hace                                                                                                                                            |
| ------------------------------------------------------------------------------------------------------- | ----------- | ---------------------------- | ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `crops`                                                                                                 | sí          | lista de ids de bloque       |                                     | Los bloques de cultivo que se cosechan con clic derecho, de vanilla o de un pack. Un bloque que nada registra se omite con una línea en el registro |
| `age`                                                                                                   | no          | int                          | el mayor `age` que admite el bloque | La edad desde la que un cultivo cuenta como maduro, para todos los cultivos del archivo                                                             |
| `replant`                                                                                               | no          | boolean                      | `true`                              | Si el cultivo vuelve a edad 0 donde está (`true`), o se retira una vez soltados sus drops (`false`)                                                 |
| `requires`                                                                                              | no          | lista de cadenas             | ninguno                             | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                |
| `advancement`                                                                                           | no          | texto                        | ninguno                             | Un logro que el jugador debe tener para que este archivo funcione para él. Sin él, el archivo se aplica a todos                                     |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no          | como en un bloqueo de receta | ninguno                             | La condición que necesita un jugador para que este archivo funcione para él, comprobada como para un bloqueo de receta                              |

Se puede nombrar cualquier bloque con una propiedad entera `age`. Un cultivo sin madurar, un jugador agachado y un espectador se quedan con el clic derecho de siempre. Los drops son los que daría romper el cultivo, con la Fortuna de la herramienta en mano y todas las reglas de Drops de bloques, y al replantar se les quita una semilla del cultivo si la contienen. La tarea `harvestFarmland` de un aldeano es aparte y no cambia.

## Minería de vetas

*fabricación, botín y comercio*

`<namespace>/veins/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Romper un mineral con un pico normalmente rompe solo ese bloque. Un archivo aquí nombra un grupo de bloques y las herramientas que lo extraen de una vez: cuando un jugador en supervivencia rompe un bloque del grupo con una de esas herramientas en la mano principal, también se rompen los bloques del mismo tipo que lo tocan, los más cercanos primero, hasta un límite. Sin archivo no cambia nada, y un pack que quiera dejar la elección al jugador pone una entrada `config:` en `requires`, como se describe en Opciones de pack.

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:oak_log", "properties": { "axis": "y" } }],
  "tools": ["minecraft:iron_pickaxe", "minecraft:diamond_pickaxe"],
  "limit": 16,
  "hunger": 0.5,
  "advancement": "mypack:found_ore"
}
```

| Clave                                                                                                   | Obligatorio | Valor                                                                                                        | Por defecto | Qué hace                                                                                                                                                                |
| ------------------------------------------------------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------ | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`                                                                                                | sí          | lista de ids de bloque, con `meta` (1.12.2) o `properties` (1.20.1 y posteriores) como en un grupo de dureza |             | El grupo. Solo los bloques de un mismo tipo forman una veta, nunca dos bloques distintos del grupo                                                                      |
| `tools`                                                                                                 | sí          | lista de ids de ítem, `modid:item:meta` en 1.12.2                                                            |             | Se sostiene en la mano principal cuando se rompe el primer bloque. Un ítem que no existe se omite con una línea en el registro                                          |
| `limit`                                                                                                 | no          | int, de 1 a 256                                                                                              | `16`        | Máximo de bloques rotos además del primero                                                                                                                              |
| `hunger`                                                                                                | no          | float, 0 o más                                                                                               | `0.1`       | Puntos de hambre por cada bloque extra. 1 punto son 4 de agotamiento. El primer bloque cuesta lo habitual de vanilla                                                    |
| `advancement`                                                                                           | no          | texto                                                                                                        | ninguno     | Un logro que el jugador debe tener para que el grupo funcione para él. Sin él, vale para todos                                                                          |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no          | como en un bloqueo de receta                                                                                 | ninguno     | La condición que necesita un jugador para que este grupo funcione para él, comprobada como para un bloqueo de receta. Un jugador falso nunca activa la minería de vetas |
| `requires`                                                                                              | no          | lista de cadenas                                                                                             | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                    |

Tocar significa compartir cara, arista o esquina, así que un bloque tiene 26 vecinos. Solo en supervivencia: los jugadores en creativo y los espectadores rompen un solo bloque como siempre. Se detiene cuando la herramienta se rompe o la barra de comida del jugador llega a 0. Cada bloque extra suelta sus drops habituales, con la Fortuna de la herramienta en mano y todas las reglas de Drops de bloques, y desgasta la herramienta un uso. No actúa sobre un bloque que conserva un grupo de dureza. Son datos de pack solo de servidor y no necesitan nada en el cliente. Un archivo sin bloques ni herramientas válidos se ignora con una línea de error.

## Columnas que caen

*fabricación, botín y comercio*

`<namespace>/columns/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Cuando un jugador rompe un bloque, la hilera de bloques que caen listados justo encima de él (grava, arena) también se rompe, hasta un límite. Cada bloque lanza su propio evento de rotura, así que las protecciones pueden detenerlo, y la columna no gasta la herramienta ni usa Fortuna, Toque de seda, fundición ni hambre, tenga lo que tenga en la mano.

```json
{
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand"}, "minecraft:red_sand"],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1}
}
```

| Clave                                                                                                   | Obligatorio | Valor                                                                                                        | Por defecto | Qué hace                                                                                                                                                                                                     |
| ------------------------------------------------------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`                                                                                              | no          | lista de cadenas                                                                                             | ninguno     | Ids de mod que deben estar cargados, como en el resto.                                                                                                                                                       |
| `blocks`                                                                                                | sí          | lista de ids de bloque, con `meta` (1.12.2) o `properties` (1.20.1 y posteriores) como en un grupo de dureza |             | Coincidencias de bloque, con la misma forma que `blocks` de la minería de vetas.                                                                                                                             |
| `limit`                                                                                                 | no          | int, de 1 a 256                                                                                              | `256`       | Máximo de bloques eliminados encima del roto.                                                                                                                                                                |
| `includeSelf`                                                                                           | no          | bool                                                                                                         | `false`     | `true`: romper un bloque de la lista también elimina los de la lista que estén encima. `false`: solo se elimina el bloque roto.                                                                              |
| `unlessSneaking`                                                                                        | no          | bool                                                                                                         | `false`     | `true`: un jugador agachado rompe solo ese bloque. `false`: agacharse no cambia nada.                                                                                                                        |
| `dropRules`                                                                                             | no          | bool                                                                                                         | `false`     | Con `true`, los drops de cada bloque de la columna pasan por todas las reglas de la sección Drops de bloques, como ocurre con la cosecha de un cultivo. `false`: esas reglas no ven los drops de la columna. |
| `alternate`                                                                                             | no          | objeto con `item` y `chance` (de 0 a 1)                                                                      | ninguno     | Cada bloque de la columna suelta `item` si acierta la tirada, o su propio objeto de bloque si falla. Sin él, cada bloque suelta sus drops normales con Fortuna 0.                                            |
| `advancement`                                                                                           | no          | texto                                                                                                        | ninguno     | Un logro que el jugador debe tener para que este archivo funcione para él. Sin él, el archivo se aplica a todos.                                                                                             |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no          | como en un bloqueo de receta                                                                                 | ninguno     | La condición que necesita un jugador para que este archivo funcione para él, comprobada como para un bloqueo de receta.                                                                                      |

Los jugadores falsos nunca la activan, y los jugadores en creativo no reciben drops. Los archivos se acumulan; se usa el primero cuyos bloques contienen el bloque de encima del roto. Al cargar se escribe `Loaded N falling column group(s)`, y un archivo que nombre un bloque no registrado o tenga un `alternate` incorrecto escribe un error.

## Caída de hojas

*fabricación, botín y comercio*

`<namespace>/leaf_decay/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, cada archivo contiene una regla y varios archivos se acumulan. Un primer archivo necesita un reinicio, ya que los hooks de decaimiento solo se registran al arrancar si existe un archivo en ese momento.

Cuando cambia un bloque junto a hojas, cada hoja que la actualización alcanza y que vanilla dejaría decaer se programa para un tick de decaimiento tras una espera aleatoria entre `minTicks` y `maxTicks`, en lugar de esperar a los ticks aleatorios de vanilla. Después, el propio decaimiento de vanilla decide si cada hoja cae de verdad: las hojas que siguen unidas a un tronco se quedan y las que puso un jugador nunca se tocan.

```json
{
  "blocks": ["minecraft:oak_leaves", {"block": "minecraft:birch_leaves"}],
  "tag": ["minecraft:leaves"],
  "except": {"blocks": ["minecraft:azalea_leaves"]},
  "dimensions": ["minecraft:overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| Clave        | Obligatorio     | Valor                                                                                                        | Por defecto           | Qué hace                                                                                                                  |
| ------------ | --------------- | ------------------------------------------------------------------------------------------------------------ | --------------------- | ------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no              | lista de cadenas                                                                                             | ninguno               | Ids de mod que deben estar cargados, como en el resto.                                                                    |
| `blocks`     | uno de los tres | lista de ids de bloque, u objetos con `block` y un mapa opcional `properties` de nombres de estado a valores |                       | Bloques de hojas que cubre la regla.                                                                                      |
| `tag`        | uno de los tres | lista de ids de etiqueta de bloque                                                                           |                       | Etiquetas de bloque cuyos bloques cubre la regla, como `minecraft:leaves`.                                                |
| `all`        | uno de los tres | bool                                                                                                         | `false`               | `true`: se cubre todo bloque de hojas que vanilla deja decaer. `false`: las otras dos claves deciden qué hojas se cubren. |
| `except`     | no              | objeto con `blocks` y `tag`                                                                                  | ninguno               | Hojas que la regla no cubre aunque las claves de arriba las nombren, con las mismas formas.                               |
| `dimensions` | no              | lista de ids de dimensión, como `minecraft:overworld` o `minecraft:the_nether`                               | todas las dimensiones | Las dimensiones en las que se aplica la regla. Los nombres y los números no coinciden.                                    |
| `minTicks`   | no              | int, de 1 a 1200                                                                                             | `10`                  | Espera mínima antes del tick de decaimiento de una hoja.                                                                  |
| `maxTicks`   | no              | int, de 1 a 1200                                                                                             | `60`                  | Espera máxima. No puede ser menor que `minTicks`.                                                                         |

Una regla necesita al menos una de las claves `blocks`, `tag` o `all`; un archivo sin ninguna se ignora con una línea de error, igual que uno cuyo `maxTicks` sea menor que `minTicks`. La primera regla, en el orden de los archivos, que cubre la hoja y la dimensión y no la exceptúa fija la espera. Solo se cubren las hojas que vanilla deja decaer. Las hojas de Dynamic Trees nunca se tocan, aunque un archivo las liste. Son datos de paquete del servidor y no necesitan nada en el cliente; sin archivo no hay trabajo extra y las hojas se comportan como hasta ahora. Al cargar se escribe `Loaded N leaf decay rule(s)`, y un archivo que no nombre ningún bloque registrado ni etiqueta escribe `Leaf decay <key> names no registered blocks, ignoring it`.

## Reglas de crecimiento de árboles

*fabricación, botín y comercio*

`<namespace>/tree_growth/*.json`

Una regla da árboles en crecimiento a los brotes que no son tuyos: los brotes vanilla o los de otros mods. Tiene las mismas claves de crecimiento que el bloque `sapling` de [Brotes](03-blocks-and-items-1.md#brotes), y no registra nada. El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

```json
{
  "saplings": ["minecraft:oak_sapling", { "block": "minecraft:birch_sapling" }, "#minecraft:saplings"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:birch_sapling", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| Clave                            | Obligatorio | Valor                   | Por defecto                                         | Qué hace                                                                                                                                                                                                                                                                                                                                        |
| -------------------------------- | ----------- | ----------------------- | --------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `saplings`                       | sí          | un objetivo o una lista |                                                     | Los estados de brote que toma la regla. Un objetivo es un id de bloque como `"minecraft:oak_sapling"`, un objeto de coincidencia como `{"block": "minecraft:birch_sapling"}`, o una etiqueta de bloque `"#minecraft:saplings"`. Cuando dos reglas coinciden con un mismo estado, gana la primera que se cargó y la otra escribe una advertencia |
| `chance`                         | no          | número de `0` a `1`     | ninguno: decide el tick aleatorio del propio bloque | Probabilidad de que cuente un tick aleatorio o de crecimiento, `0.2` para uno de cada cinco. Cuando se da, RDPL decide el tick aleatorio del brote en lugar del bloque                                                                                                                                                                          |
| `light`                          | no          | entero, como en Brotes  | ninguno: decide el tick aleatorio del propio bloque | Cuando se da, RDPL decide el tick aleatorio del brote en lugar del bloque                                                                                                                                                                                                                                                                       |
| todas las demás claves de Brotes | no          | como en Brotes          | como en Brotes                                      | `trees`, `steps`, `blocked`, `growBy`, `stepTicks`, `catchUp`, `catchUpLimit`, `bonemeal`, `bonemealTicks`, `bonemealChecks`, `biomes`, `needsSky`, `needsWater` y `waterRange` funcionan igual aquí                                                                                                                                            |

Sin `trees`, una regla solo cambia lo que cambian sus otras claves. Una regla sin ninguna clave aparte de `saplings` escribe una advertencia y no hace nada.

Una regla nunca lee `stages`, `soil`, `log`, `leaves`, `height`, `structure` ni `structures`: la etapa propia del bloque, su prueba de supervivencia y su propio árbol deciden eso. Una regla que nombra uno de tus bloques `sapling` de RDPL se omite con una advertencia, porque el JSON de ese bloque es su regla. Un bloque coincidente que no admite polvo de hueso y no recibe ticks aleatorios se omite con una advertencia, ya que RDPL no tiene forma de ponerlo en marcha.

Los brotes de Dynamic Trees siempre se dejan a Dynamic Trees. Una regla que nombra uno se omite y el registro lo dice.

El crecimiento por probabilidad y por tick aleatorio necesita un randomTickSpeed por encima de 0; con 0 no crece nada de ese tipo. Un brote que colocó la generación del mundo o una estructura bajo una regla `time` solo empieza desde un tick aleatorio, así que con randomTickSpeed 0 espera, mientras que un brote que colocó un jugador sí crece.

## Propagación de flores

*fabricación, botín y comercio*

`<namespace>/flower_spreads/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

El polvo de hueso sobre hierba hace crecer hierba alta y las flores propias del bioma. Un archivo aquí añade flores de tu elección alrededor del bloque, de cualquier mod, tanto si la usa un jugador como un dispensador. El crecimiento de vainilla sigue funcionando, así que estas flores se suman al suyo. Sin archivo no cambia nada; un pack que quiera que la elección sea del jugador pone una entrada `config:` en `requires`, como se describe en Opciones del pack.

```json
{
  "on": ["minecraft:grass_block"],
  "flowers": ["minecraft:blue_orchid", {"block": "minecraft:dandelion"}],
  "tag": ["minecraft:small_flowers"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| Clave      | Obligatorio | Valor                                                                                                        | Por defecto                                                                | Qué hace                                                                                                                                                                                                      |
| ---------- | ----------- | ------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | no          | lista de cadenas                                                                                             | ninguno                                                                    | Ids de mod que deben estar cargados, u opciones `config:`, como en el resto.                                                                                                                                  |
| `on`       | no          | lista de ids de bloque, con `meta` (1.12.2) o `properties` (1.20.1 y posteriores) como en un grupo de dureza | `minecraft:grass` (1.12.2), `minecraft:grass_block` (1.20.1 y posteriores) | Bloques sobre los que se usa el polvo de hueso. Sirve cualquier bloque que el polvo de hueso pueda hacer crecer, como un cultivo.                                                                             |
| `flowers`  | no          | lista de ids de bloque, con `meta` o `properties`                                                            | ninguno                                                                    | Flores a colocar. Un bloque sin `meta` ni `properties` coloca cualquiera de sus estados.                                                                                                                      |
| `oreDict`  | no          | lista de nombres de mena (solo 1.12.2)                                                                       | ninguno                                                                    | Cada bloque registrado con estos nombres de mena se añade a las flores.                                                                                                                                       |
| `tag`      | no          | lista de tags de bloque (1.20.1 y posteriores)                                                               | ninguno                                                                    | Cada bloque de estos tags se añade a las flores.                                                                                                                                                              |
| `everyMod` | no          | bool                                                                                                         | `false`                                                                    | `true`: se añade cada flor de cada mod: en 1.12.2 cada bloque de flor, en 1.20.1 y posteriores el tag `minecraft:small_flowers` sin la rosa marchita. `false`: solo se añaden las flores que nombra la lista. |
| `radius`   | no          | int, de 1 a 8                                                                                                | `3`                                                                        | Hasta dónde desde el bloque, en círculo, pueden llegar las flores.                                                                                                                                            |
| `count`    | no          | int, de 1 a 64                                                                                               | `4`                                                                        | Máximo de flores colocadas por cada uso de polvo de hueso.                                                                                                                                                    |

Una flor solo va en el aire, una capa por encima del nivel del suelo del bloque usado o un bloque arriba o abajo, y solo donde esa flor pueda quedarse, nunca en el bloque justo encima del usado. La lista de flores se lee en cada uso, así que los tags y nombres de mena que otros mods rellenen tarde también cuentan. Los archivos se acumulan; se usa el primero cuyo `on` contiene el bloque. Un archivo necesita al menos uno de `flowers`, `oreDict`, `tag` o `everyMod`. Al cargar se escribe `Loaded N flower spread rule(s)`, y un archivo sin bloque `on` registrado o sin fuente de flores escribe un error en el log y se ignora. En 1.20.1 y posteriores, un archivo que usa `oreDict` escribe un aviso para usar `tag`. Son datos del servidor y no necesitan nada en el cliente.

## Transporte

*fabricación, botín y comercio*

`<namespace>/carries/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Un jugador que se agacha y hace clic derecho con la mano principal vacía recoge un bloque o mob de la lista, y agachado con clic derecho en un bloque lo vuelve a dejar en la cara pulsada. Un bloque transportado conserva los datos de su entidad de bloque y un mob transportado todos los datos de su entidad. Quien carga se mueve a media velocidad, una línea de la barra de acción dice qué lleva, y lo que lleva se guarda en los datos del jugador tras la muerte y al reconectar.

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "mypack:crate", "properties": { "facing": "north" } }],
  "mobs": ["minecraft:cow", "minecraft:sheep"]
}
```

| Clave                                                                                                   | Obligatorio | Valor                                            | Por defecto | Qué hace                                                                                                                                                                                                                                                                                |
| ------------------------------------------------------------------------------------------------------- | ----------- | ------------------------------------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`                                                                                                | no          | lista de ids de bloque u objetos de coincidencia | ninguno     | Los bloques que se pueden llevar, de vanilla o de un pack. Cada entrada se escribe como una entrada `blocks` de Minería de vetas: un id o un objeto con `block` y `properties`. Un bloque que nada registra se omite con una línea en el registro                                       |
| `mobs`                                                                                                  | no          | lista de ids de entidad                          | ninguno     | Los mobs que se pueden transportar, por id de entidad, de vanilla o de un pack. Un id que nada registra se omite con una línea de registro                                                                                                                                              |
| `onDeath`                                                                                               | no          | `keep`, `drop`, `release`                        | `keep`      | Qué pasa con lo que se lleva cuando muere quien lo lleva. `keep`: se queda en los datos del jugador. `drop`: un bloque cae como ítem y un mob se suelta. `release`: un bloque se deja en el lugar donde murió el jugador, o cae como ítem si ese sitio está ocupado, y un mob se suelta |
| `includeVariants`                                                                                       | no          | booleano                                         | `false`     | `true`: los mobs de este archivo cubren también las variantes de entidad basadas en ellos. `false`: solo se llevan los ids exactos                                                                                                                                                      |
| `requires`                                                                                              | no          | lista de cadenas                                 | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                    |
| `advancement`                                                                                           | no          | texto                                            | ninguno     | Un logro que el jugador debe tener para recoger lo que lista este archivo. Sin él, el archivo se aplica a todos                                                                                                                                                                         |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no          | como en un bloqueo de receta                     | ninguno     | La condición que necesita un jugador para recoger lo que lista este archivo, comprobada como para un bloqueo de receta. Un jugador que no la tenga recibe la línea de rechazo de siempre                                                                                                |

Solo ids, sin etiquetas. Las estructuras de dos bloques, como puertas, plantas altas y camas, no se pueden transportar, ni tampoco los bloques protegidos o con dureza inferior a 0. Los jinetes de un mob se bajan al recogerlo, la correa no recibe trato especial y no se dibuja nada en quien carga. Los datos transportados no pasan por el data fixer al actualizar el juego, y una carga cuyo bloque o mob ya no se resuelve se borra con una línea de error en el registro. Un mob de un pack con interfaz de almacenamiento, estando agachado, se recoge en vez de abrirla.

## Puertas emparejadas

*fabricación, botín y comercio*

`<namespace>/paired_doors/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Una puerta que está junto a otra, con las bisagras en espejo, se mueve con ella. Cuando un jugador usa una, una señal de redstone la cambia o un mob la abre o cierra, su pareja se abre o cierra igual, de modo que una puerta doble se comporta como una sola. Sin archivo no cambia nada; un pack que quiera que el emparejado sea decisión del jugador pone una entrada `config:` en `requires`, como se describe en Opciones del pack.

```json
{
  "requires": [],
  "blocks": ["minecraft:oak_door", {"block": "mypack:gate_door"}],
  "tag": ["minecraft:wooden_doors"],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| Clave            | Obligatorio | Valor                                        | Por defecto | Qué hace                                                                                                                                                                                                                                                                                      |
| ---------------- | ----------- | -------------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | no          | lista de cadenas                             | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en el resto.                                                                                                                                                                                     |
| `blocks`         | no          | lista de ids de bloque u objetos con `block` | ninguno     | Las puertas que cubre esta regla. Escribe solo ids: el estado de bloque de una puerta guarda su orientación, su bisagra y su estado abierto, no su tipo, así que no sirve para elegir una puerta. Una regla necesita `blocks`, `tag` o `all`; si no, registra una línea de error y se ignora. |
| `tag`            | no          | lista de ids de etiqueta de bloque           | ninguno     | Etiquetas de bloque cuyas puertas cubre esta regla. Una etiqueta que no es un id de etiqueta válido registra una línea de error y se omite.                                                                                                                                                   |
| `all`            | no          | booleano                                     | `false`     | `true`: cuenta cada puerta de cualquier mod, sin lista. `false`: solo cuentan las puertas de la lista.                                                                                                                                                                                        |
| `unlessSneaking` | no          | booleano                                     | `true`      | `true`: un jugador agachado mueve solo la puerta que usó. `false`: agacharse no cambia nada.                                                                                                                                                                                                  |
| `mobs`           | no          | booleano                                     | `false`     | `true`: una puerta que cambia un mob, un comando u otro código de mod mueve también a su pareja. `false` mantiene el comportamiento actual, y la pareja no se mueve.                                                                                                                          |

Dos puertas se emparejan cuando la pareja está justo al lado de la puerta, tiene la bisagra en espejo y la misma orientación, la cubre la misma regla, está en el mismo estado abierto que tenía la puerta antes del cambio y se puede abrir a mano de la misma forma. Una puerta que no se puede abrir a mano, como la puerta de hierro, solo se empareja con otra de su tipo y sigue al redstone y a los mobs, pero un clic a mano nunca mueve una. Una señal de redstone en cualquiera de las dos mueve ambas, y una pareja que el redstone mantiene activada nunca se cierra por el par. Todo lo que no es un clic de jugador ni redstone cuenta como cambio de mob, y la pareja lo sigue solo si `mobs` es verdadero. Un clic mueve la pareja solo si el jugador puede usar las dos puertas según las reglas de claim, y un cambio de redstone o de mob solo si ambas puertas tienen el mismo dueño de claim. Los jugadores falsos nunca mueven un par, y las trampillas y las puertas de valla no están incluidas. Una carga registra `Loaded N paired door rule(s)`, y un archivo que no nombra ningún bloque registrado ni una etiqueta válida registra una línea de error y se ignora.

## Conversiones de pistón

*fabricación, botín y comercio*

`<namespace>/piston_conversions/*.json`

El nombre del archivo es libre, solo se lee la carpeta, y varios archivos se acumulan.

Convierte un bloque en otro cuando un pistón lo empuja: el bloque se mueve un paso y aterriza como el bloque nuevo. Una entrada también puede convertir un ítem soltado en otro cuando un bloque empujado se mueve hacia su espacio. Un archivo contiene un objeto o una lista de objetos, cada uno con `block` o `item`.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]", "maxPerPush": 1 },
  { "item": "minecraft:sugar_cane", "becomes": { "item": "minecraft:paper" }, "requires": ["mypack"] }
]
```

| Clave                                     | Valor                                             | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                          |
| ----------------------------------------- | ------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id de bloque, o objeto con `block` y `properties` | ninguno     | El bloque que un empuje convierte. Un id cubre todos los estados de ese bloque; un objeto con `properties` cubre solo los estados con esos valores. Un bloque desconocido registra una línea y omite la entrada. Un id `namespace:name:meta` de 1.12.2 registra un aviso y cubre todos los estados del bloque. Usa `block` o `item`, nunca ambos. |
| `item`                                    | id de ítem                                        | ninguno     | El ítem soltado que convierte un empuje, como `namespace:name`, con NBT entre llaves detrás si hace falta.                                                                                                                                                                                                                                        |
| `becomes`                                 | id de bloque u objeto                             | ninguno     | Obligatorio. Para un `block`, en qué se convierte, con `[property=value,...]` si hace falta; las propiedades que no se nombran conservan los valores por defecto del bloque. Para un `item`, un objeto con las claves `item` y `count` de [Conversiones por explosión](#conversiones-por-explosión).                                              |
| `minHarvestLevel`                         | número                                            | ninguno     | Solo entradas `block`. El bloque empujado debe requerir al menos este nivel de cosecha.                                                                                                                                                                                                                                                           |
| `maxPerPush`                              | número                                            | `0`         | Las conversiones máximas que hace esta entrada en un empuje. `0` no tiene límite.                                                                                                                                                                                                                                                                 |
| `when`                                    | objeto                                            | ninguno     | Las claves de [Cuándo](08-game-modes.md#cuándo) de una tarjeta, comprobadas donde aterriza el bloque empujado.                                                                                                                                                                                                                                    |
| `script`, `scriptFile`, `args`, `include` | como siempre                                      | ninguno     | [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición). Un valor verdadero convierte; `false` o un fallo deja las cosas como están, y un fallo registra una línea.                                                                                                                                                    |
| `requires`                                | lista de textos                                   | ninguno     | Ids de mod, espacios de nombres del pack u opciones `config:` que deben estar presentes, como en el resto.                                                                                                                                                                                                                                        |

Las entradas `item` y las entradas con `maxPerPush`, `when` o un script se ejecutan solo en el servidor, así que un cliente ve moverse el bloque antiguo y el nuevo cuando aterriza.

Solo un empuje convierte: un pistón pegajoso que tira de un bloque hacia atrás lo deja como está. Una regla con `properties` prevalece sobre una regla para todo el bloque, y cuando dos entradas nombran el mismo bloque o estado, prevalece la que se lee la última. Cuando dos entradas nombran el mismo ítem, prevalece la primera que se lee. Los bloques que el pistón rompe en vez de mover, como las flores, no se convierten, y un ítem soltado solo se convierte mediante una entrada `item`. El bloque muestra su nueva apariencia mientras se mueve, y un mundo guardado a mitad de un empuje conserva el bloque nuevo. En un servidor, los jugadores que no tienen el pack ven moverse el bloque viejo y el nuevo cuando queda colocado. Cada recarga parte sin reglas, así que quitar un archivo detiene la conversión. Una carga registra `Loaded N piston conversion(s)`, donde N cuenta cada bloque completo y cada estado de bloque suelto que cubren las reglas.

## Conversiones de ítems en el mundo

*fabricación, botín y comercio*

`<namespace>/item_in_fluid/*.json`, `<namespace>/burn_conversions/*.json`

La ruta del archivo lo nombra en el registro y nada más lo lee, así que varios archivos se acumulan.

Un ítem soltado se convierte en otro ítem, bien después de estar un rato en un fluido o cuando el fuego lo daña. Cada archivo contiene una conversión.

Un archivo `item_in_fluid`:

```json
{ "item": "minecraft:sand", "fluid": "water", "becomes": { "item": "minecraft:clay_ball", "count": 2 }, "ticks": 40 }
```

Un archivo `item_in_fluid` con varias entradas:

```json
{
  "inputs": [
    { "item": "minecraft:sand", "count": 4 },
    { "item": "minecraft:bucket", "consume": false }
  ],
  "fluid": "lava",
  "fluidConsume": true,
  "ticks": 1,
  "becomes": { "block": "minecraft:glass" }
}
```

Un archivo `burn_conversions`:

```json
{ "item": "minecraft:oak_log", "becomes": { "item": "minecraft:charcoal" }, "ticks": 40, "requires": ["mypack"] }
```

| Clave                                     | Tipo             | Por defecto | Qué hace                                                                                                                                                                                                                                                                                     |
| ----------------------------------------- | ---------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | id de ítem       | ninguno     | El ítem soltado que se convierte, como `namespace:name`, con NBT entre llaves detrás si hace falta. Un ítem desconocido registra una línea con el nombre del archivo y el id, y el archivo se omite. Obligatorio salvo que se indique `inputs`.                                              |
| `inputs`                                  | lista            | ninguno     | Solo `item_in_fluid`, en lugar de `item`. Objetos con `item`, `count` (`1`) y `consume` (`true`: los ítems se gastan; `false`: solo tienen que estar ahí). Todos deben estar en el mismo espacio de bloque.                                                                                  |
| `fluid`                                   | nombre de fluido | ninguno     | Solo `item_in_fluid`, obligatorio. El fluido en el que debe estar el ítem: `water`, `lava`, el nombre de fluido de otro mod o el id de su bloque. Cuentan igual el fluido quieto y el que fluye. Un nombre que no coincide con ningún fluido colocable omite el archivo.                     |
| `fluidConsume`                            | booleano         | `false`     | Solo `item_in_fluid`. `true`: la conversión elimina el bloque de fluido.                                                                                                                                                                                                                     |
| `ticks`                                   | número           | `20` / `0`  | En `item_in_fluid`, cuántos ticks de juego (20 por segundo) debe permanecer el ítem en el fluido; salir de él vuelve a empezar la cuenta. En `burn_conversions`, cuánto tiempo debe recibir daño de fuego el ítem antes de convertirse; `0` es de inmediato, y mientras tanto no sufre daño. |
| `becomes`                                 | objeto           | ninguno     | Obligatorio. En lo que se convierte el ítem, con las claves de abajo.                                                                                                                                                                                                                        |
| `when`                                    | objeto           | ninguno     | Las claves de [Cuándo](08-game-modes.md#cuándo) de una tarjeta, comprobadas donde está el ítem.                                                                                                                                                                                              |
| `script`, `scriptFile`, `args`, `include` | como siempre     | ninguno     | [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición). El script ve el ítem soltado como `entity`. Un valor verdadero convierte; `false` o un fallo lo deja como está, y un fallo registra una línea.                                                           |
| `requires`                                | lista            | ninguno     | Ids de mod, espacios de nombres del pack o opciones `config:` que deben estar presentes, como en el resto.                                                                                                                                                                                   |

| Clave de `becomes` | Tipo         | Por defecto | Qué hace                                                                                                                     |
| ------------------ | ------------ | ----------- | ---------------------------------------------------------------------------------------------------------------------------- |
| `item`             | id de ítem   | ninguno     | El resultado, como `namespace:name`, con NBT detrás si hace falta, como `mod:sword{Tier:2}`. Opcional con `block` o `fluid`. |
| `count`            | número       | `1`         | Cuántos resultados da cada ítem de entrada, o cada conjunto de `inputs`.                                                     |
| `block`            | id de bloque | ninguno     | Solo `item_in_fluid`. El bloque que ocupa el lugar del fluido. No se usa junto con `fluid`.                                  |
| `fluid`            | fluido       | ninguno     | Solo `item_in_fluid`. El fluido que ocupa el lugar del fluido original. No se usa junto con `block`.                         |

Con `block`, `fluid` o `fluidConsume`, se hace una conversión a la vez y se toma uno de cada entrada, o `count` de cada una en `inputs`.

Cada ítem de una pila soltada se convierte: 16 de arena con `count` 2 dan 32 bolas de arcilla. El resultado ocupa el lugar del ítem soltado, y lo que no cabe en una pila cae al lado como más pilas. Cuando dos archivos convierten el mismo ítem (en el mismo fluido), gana el primero que se lee.

Una conversión por quemado ocurre con cualquier daño de fuego: lava, un bloque de fuego, un fluido en llamas o un ítem que ya arde. El resultado no se quema. Queda en la lava o en el fuego sin daño hasta que se recoja o desaparezca, y sigue sin dañarse por el fuego incluso después de guardar y recargar. Un ítem que el fuego no puede dañar (uno resistente al fuego, como el equipo de netherita) nunca se convierte por quemado, porque ni la lava ni un bloque de fuego lo dañan.

La lava destruye un ítem en un par de ticks, así que un archivo `item_in_fluid` para `lava` necesita `ticks` 1, una entrada resistente al fuego o una conversión por quemado en su lugar.

El tiempo que un ítem ha pasado en un fluido se guarda con él. Ambas carpetas se vuelven a leer en cada recarga. Una carga registra `Loaded N item in fluid conversion(s)` y `Loaded N burn conversion(s)` por cada carpeta que tenga alguna.

## Comportamientos del dispensador

*fabricación, botín y comercio*

`<namespace>/dispenser_behaviors/*.json`

La ruta del archivo lo nombra en el registro y nada más lo lee, así que varios archivos se acumulan.

Decide qué hace un dispensador con un ítem. Un archivo contiene un objeto o una lista de objetos.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:oak_sapling" },
  { "item": ["mypack:dust", "#forge:dusts/redstone"], "action": "none", "requires": ["mypack"] },
  { "food": true, "when": { "dimensionIs": "overworld" }, "scriptFile": "scripts/feed.js" }
]
```

| Clave                                     | Tipo          | Por defecto               | Qué hace                                                                                                                                                                                                                                                                                                                              |
| ----------------------------------------- | ------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`                                    | texto o lista | ninguno                   | Los ítems que maneja el dispensador. Cada uno es `namespace:name`, con NBT entre llaves detrás si hace falta, o `#` y una etiqueta de ítem. No se acepta `*`. Un ítem desconocido registra una línea.                                                                                                                                 |
| `food`                                    | booleano      | `false`                   | `true`: solo coinciden los ítems de comida, y sin `item` coincide cualquier ítem de comida.                                                                                                                                                                                                                                           |
| `action`                                  | texto         | ninguno                   | Una de las acciones de abajo. Una desconocida registra una línea con el archivo y omite la entrada. Puede omitirse si hay un script.                                                                                                                                                                                                  |
| `when`                                    | objeto        | ninguno                   | Las claves de [Cuándo](08-game-modes.md#cuándo) de una tarjeta, comprobadas en el dispensador. Si falla, se prueba la siguiente regla del ítem y después el comportamiento que tenía antes.                                                                                                                                           |
| `script`, `scriptFile`, `args`, `include` | como siempre  | ninguno                   | [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición). El script ve `world`, `pos`, `facing` (un nombre), `stack` y `rdpl`. Un valor verdadero significa que manejó el ítem y debe reducir la pila él mismo. `false` o `null` ejecuta `action`. Un script que falla no cambia nada y registra una línea. |
| `block`                                   | id de bloque  | el bloque propio del ítem | Solo `place`. El bloque que se coloca delante del dispensador, como `namespace:name`, con `[property=value,...]` si hace falta. Un bloque desconocido omite la entrada.                                                                                                                                                               |
| `entity`                                  | id de entidad | ninguno                   | Solo `shoot`, obligatorio. La entidad que aparece delante del dispensador. Un id desconocido, o ninguno, omite la entrada.                                                                                                                                                                                                            |
| `speed`                                   | número        | `1.1`                     | Solo `shoot`. A qué velocidad sale la entidad del dispensador.                                                                                                                                                                                                                                                                        |
| `inaccuracy`                              | número        | `6.0`                     | Solo `shoot`. Cuánto puede desviarse el disparo de la trayectoria recta hacia delante. Con `0` sale en línea recta.                                                                                                                                                                                                                   |
| `requires`                                | lista         | ninguno                   | Ids de mod, espacios de nombres del pack o opciones `config:` que deben estar presentes, como en el resto.                                                                                                                                                                                                                            |

| Acción  | Qué hace el dispensador                                                                                                                                                |
| ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Suelta un ítem, como hace vanilla con un ítem para el que no tiene comportamiento.                                                                                     |
| `place` | Coloca el bloque delante si ese espacio es reemplazable, como el aire, y gasta un ítem. Si no, suelta el ítem.                                                         |
| `shoot` | Hace aparecer la entidad delante, moviéndose hacia donde mira el dispensador, y gasta un ítem.                                                                         |
| `fluid` | Coloca delante el fluido que contiene el ítem, como un cubo lleno, y deja el recipiente vacío en la ranura. Sin fluido, o sin un espacio reemplazable, suelta el ítem. |
| `none`  | No hace nada y conserva la pila. El dispensador hace su clic de fallo.                                                                                                 |

La entrada reemplaza cualquier comportamiento que tuviera el ítem, incluido el propio de un ítem del pack. Cuando dos entradas coinciden con la misma pila, la que se lee la última se prueba primero. Una regla cuyo script devuelve `false` o `null` y no tiene `action` pasa a la siguiente regla, y luego al comportamiento que tenía antes el ítem. Las reglas se cargan al iniciar el servidor, y cada carga devuelve primero los comportamientos del juego, así que quitar un archivo los restaura. Una carga registra `Loaded N dispenser behavior(s)`.

## Conversiones por explosión

*fabricación, botín y comercio*

`<namespace>/explosion_conversions/*.json`

La ruta del archivo lo nombra en el registro y nada más lo lee, así que varios archivos se acumulan.

Convierte un bloque o un ítem soltado en otro cuando una explosión lo alcanza. Un archivo contiene un objeto o una lista de objetos, cada uno con `block` o `item`.

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": { "block": "minecraft:oak_log", "properties": { "axis": "x" } }, "becomes": "minecraft:stripped_oak_log[axis=x]" },
  { "item": "minecraft:raw_iron", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| Clave                                     | Tipo                                              | Por defecto | Qué hace                                                                                                                                                                                                                                                  |
| ----------------------------------------- | ------------------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`                                   | id de bloque, o objeto con `block` y `properties` | ninguno     | Un bloque que la explosión rompería. Un id cubre todos los estados de ese bloque; un objeto con `properties` cubre solo los estados con esos valores. Un bloque desconocido registra una línea y omite la entrada. Indica `block` o `item`, nunca ambos.  |
| `item`                                    | id de ítem                                        | ninguno     | Un ítem soltado que la explosión alcanza, como `namespace:name`, con NBT entre llaves detrás si hace falta. Un ítem desconocido registra una línea y omite la entrada.                                                                                    |
| `becomes`                                 | id/objeto de bloque                               | ninguno     | Obligatorio. Para un `block`, el bloque que queda en su lugar, como `namespace:name`, con `[property=value,...]` si hace falta. Para un `item`, un objeto con las claves de abajo.                                                                        |
| `chance`                                  | número                                            | `1.0`       | De 0 a 1. La probabilidad de que cada bloque atrapado o pila soltada se convierta.                                                                                                                                                                        |
| `when`                                    | objeto                                            | ninguno     | Las claves de [Cuándo](08-game-modes.md#cuándo) de una tarjeta, comprobadas en el bloque o ítem.                                                                                                                                                          |
| `script`, `scriptFile`, `args`, `include` | como siempre                                      | ninguno     | [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición). Un valor verdadero convierte; `false` o un fallo deja las cosas como están, y un fallo registra una línea. El script de una entrada de ítem ve el ítem como `entity`. |
| `requires`                                | lista                                             | ninguno     | Ids de mod, espacios de nombres del pack o opciones `config:` que deben estar presentes, como en el resto.                                                                                                                                                |

| Clave de `becomes` | Tipo       | Por defecto | Qué hace                                                                        |
| ------------------ | ---------- | ----------- | ------------------------------------------------------------------------------- |
| `item`             | id de ítem | ninguno     | El resultado, como `namespace:name`, con NBT entre llaves detrás si hace falta. |
| `count`            | número     | `1`         | Cuántos resultados da cada ítem de entrada.                                     |

Un bloque convertido no se rompe ni suelta nada: se convierte en el bloque nuevo donde estaba. Una regla con `properties` prevalece sobre una regla para todo el bloque, y cuando dos entradas nombran el mismo bloque o estado, prevalece la que se lee la última. Un ítem convertido ocupa el lugar del ítem soltado, y la explosión no le hace daño. Cada ítem de una pila se convierte, y lo que no cabe en una pila cae al lado como más pilas. Cuando dos entradas nombran el mismo ítem, gana la primera que se lee. Solo las explosiones en el servidor convierten. Cada recarga parte sin reglas, así que quitar un archivo detiene la conversión. Una carga registra `Loaded N explosion conversion(s)`.

## Inyecciones de botín

*fabricación, botín y comercio*

`data/<namespace>/loot_injections/*.json`

Un archivo aquí añade reservas a una tabla de botín que ya existe, sea de vanilla o de un mod, sin reemplazarla como lo hace un archivo en `loot_tables/`. El nombre del archivo es libre, solo se lee la carpeta, y varios archivos se acumulan. Una reserva inyectada se añade después de que se ejecutan las quitas de [Quitar botín](#quitar-botín), así que una quita nunca la saca.

```json
{
  "target": ["minecraft:chests/simple_dungeon", "@mymod", "/minecraft:chests/village/.*/"],
  "targetType": "chest",
  "where": { "dimensions": ["overworld"] },
  "pools": [
    {
      "name": "mypack_extra",
      "rolls": 1,
      "entries": [
        { "type": "item", "name": "mypack:turnip", "weight": 3 }
      ]
    }
  ]
}
```

| Clave        | Obligatorio                      | Valor                       | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                           |
| ------------ | -------------------------------- | --------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`   | no                               | lista de textos             | ninguno     | Ids de mod, espacios de nombres del pack o opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                                                                                              |
| `target`     | sí, salvo que se dé `targetType` | texto o lista de textos     | ninguno     | Las tablas a las que añade el archivo. Cada palabra es un id de tabla (un nombre sin espacio de nombres recibe `minecraft:`), `@namespace` para cada tabla de ese espacio, o `/regex/`, que debe coincidir con todo el `namespace:path`                                                                                                                            |
| `targetType` | sí, salvo que se dé `target`     | texto                       | ninguno     | Filtra las tablas por tipo: `chest` (`chests/`), `block` (`blocks/`), `entity` (`entities/`), `fishing` (`gameplay/fishing`), `gift` (`gameplay/hero_of_the_village/` y `gameplay/cat_morning_gift`), `barter` (`gameplay/piglin_bartering`) o `archaeology` (`archaeology/`). Con `target` también, ambos deben coincidir. Cualquier otro valor ignora el archivo |
| `pools`      | sí                               | lista de objetos de reserva | ninguno     | Reservas normales de tabla de botín, escritas como en un archivo de `data/<namespace>/loot_tables/`. Cada una se añade a cada tabla a la que apunta el archivo. Da a cada reserva inyectada su propio `name`, porque una reserva cuyo nombre ya está en la tabla se registra y se omite                                                                            |
| `where`      | no                               | objeto                      | ninguno     | `dimensions`, `environments`, `seasons`, `biomes` y `structures`. Se añade como condición a cada reserva del archivo, de modo que la reserva solo se tire en ese lugar. Si falta, vale en todas partes                                                                                                                                                             |

Cualquier tabla de botín también puede usar la condición de script y la función de script propias de RDPL, en un pool inyectado o en cualquier otro lugar.

La condición `rdpl:script` toma las claves de [Cuándo](08-game-modes.md#cuándo) de una tarjeta y las claves de script, escritas directamente en la condición. El jugador es el asesino; si no, se juzga al mob del botín; si no, la posición. Un error cuenta como falso.

```json
{ "condition": "rdpl:script", "tag": "guard", "scriptFile": "scripts/rare_drop.js" }
```

La condición `rdpl:standing` toma `advancement`, `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast` y `dietCount`, comprobadas igual que en los [bloqueos de ítems](#bloqueos-de-ítems). El jugador es el asesino; si no, el jugador para el que se tira la tabla, como el que abre un cofre. Sin jugador, falla.

La condición `rdpl:where` toma `dimensions`, `environments`, `seasons`, `biomes` y `structures`, y se cumple cuando la posición del drop está dentro de todas las claves indicadas. Sin posición, falla cualquier clave que la necesite, y `dimensions` y `seasons` se comprueban igualmente.

La función `rdpl:script` ejecuta un script sobre la pila soltada. Ve `item`, `entity` (el mob del botín), `player` (el asesino), `pos` y `rdpl`. Una pila de ítems que devuelva reemplaza lo que se suelta; `false`, `null` o un fallo lo mantienen. Necesita `script` o `scriptFile`.

```json
{ "function": "rdpl:script", "scriptFile": "scripts/polish.js", "args": { "value": 5 } }
```

Ambas aceptan [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición).

- Con `lootInjections` en `false` en la categoría `data` de la configuración, la carpeta se desactiva. Las tablas de botín son datos del servidor, así que basta con el servidor.
- Las claves `target` y `targetType` funcionan igual en [Quitar botín](#quitar-botín).
- [Funciones y condiciones de botín que añade RDPL](#funciones-y-condiciones-de-botín-que-añade-rdpl) se pueden usar en una reserva inyectada.

## Quitar botín

*fabricación, botín y comercio*

`data/<namespace>/loot_removals/*.json`

Un archivo aquí edita una tabla de botín que ya existe, sea de vanilla o de un mod: quita entradas, cambia su peso, cantidad o ítem, ajusta una reserva, o vacía la tabla, sin reemplazar la tabla como lo hace un archivo en `data/<namespace>/loot_tables/`. Un archivo puede nombrar varias tablas con `target` y `targetType` (las mismas claves que en [Inyecciones de botín](#inyecciones-de-botín)), y varios archivos para la misma tabla se aplican todos.

```json
{
  "target": "minecraft:chests/simple_dungeon",
  "entries": [
    { "pool": "main", "entry": "minecraft:saddle" },
    { "pool": "main", "item": "minecraft:golden_apple", "set": { "weight": 1, "quality": 0, "count": { "min": 1, "max": 2 } } }
  ],
  "items": [
    "minecraft:golden_apple",
    { "id": "minecraft:diamond_sword", "enchanted": true, "not": { "nbt": { "display": { "Name": "Keepsake" } } } }
  ],
  "pools": [
    { "pool": "main", "rolls": { "min": 1, "max": 3 }, "bonusRolls": 0, "conditions": [], "functions": [] }
  ],
  "replace": { "minecraft:saddle": "minecraft:lead" }
}
```

```json
{ "targetType": "entity", "target": "@nyx", "clear": true }
```

| Clave        | Tipo                                                   | Significado                                                                                                                                                                                                                                                      |
| ------------ | ------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | lista de textos                                        | Ids de mod, espacios de nombres del pack o opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                            |
| `target`     | texto o lista de textos                                | Las tablas que edita el archivo: un id de tabla (un nombre sin espacio de nombres recibe `minecraft:`), `@namespace` para cada tabla de ese espacio, o `/regex/` que se compara con el `namespace:path` completo. Obligatorio salvo que se indique `targetType`. |
| `targetType` | texto                                                  | `chest`, `block`, `entity`, `fishing`, `gift`, `barter` o `archaeology`: solo las tablas de ese tipo. Con `target` también, ambos deben coincidir. Otro valor ignora el archivo.                                                                                 |
| `clear`      | booleano, por defecto `false`                          | `true` quita cada reserva. La tabla queda vacía, y las demás claves se ignoran. `false`: las reservas se mantienen tal como están.                                                                                                                               |
| `entries`    | array de `{pool, entry}` o `{pool, item o entry, set}` | `{pool, entry}` quita la entrada llamada `entry` de la reserva llamada `pool`. Un objeto con `set` edita entradas en vez de quitarlas; véase abajo.                                                                                                              |
| `items`      | array de ids de ítem u objetos de ítem                 | Quita cada entrada de ese ítem, en cada reserva, también dentro de alternativas, grupos y secuencias. Un objeto comprueba el ítem con más detalle; véase abajo.                                                                                                  |
| `pools`      | array de objetos                                       | Modifica una reserva directamente; véase abajo.                                                                                                                                                                                                                  |
| `replace`    | objeto, id de ítem a id de ítem                        | Cada entrada de nivel superior del primer ítem, en cada reserva, pasa a dar el segundo. El peso, la calidad, las funciones y las condiciones se mantienen.                                                                                                       |

Un objeto de `items` acepta estas claves, y una entrada que no comprueba ninguna se ignora:

| Clave                  | Valor                            | Qué prueba                                                                                                                                                                                     |
| ---------------------- | -------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`                   | id de ítem                       | El ítem es este                                                                                                                                                                                |
| `enchanted`, `damaged` | booleano                         | La pila está, o no está, encantada o dañada                                                                                                                                                    |
| `nbt` o `component`    | objeto o texto NBT               | La pila lleva estas etiquetas, como coincidencia parcial de NBT. `component` es un alias de `nbt`: ambas claves significan lo mismo en esta versión, y si se dan las dos, la entrada se ignora |
| `allOf`, `anyOf`       | lista no vacía de formas de ítem | Todas, o al menos una, de las formas coinciden. Una forma es un id de ítem o un objeto con estas claves                                                                                        |
| `not`                  | una forma de ítem                | La forma no coincide                                                                                                                                                                           |

Un objeto de `entries` con `set` cambia las entradas que encuentra y no quita nada. Necesita exactamente uno de `item` (cada entrada de ítem de ese ítem) o `entry` (la entrada de ese nombre), y `pool` es opcional; si se omite, cuenta cada reserva:

| Clave (dentro de `set`) | Valor                                | Qué hace                                                                                                                                     |
| ----------------------- | ------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `weight`                | número entero, de 0 a 1000000        | El peso de la entrada                                                                                                                        |
| `quality`               | número entero, de -1000000 a 1000000 | La calidad de la entrada                                                                                                                     |
| `count`                 | número o `{min, max}`                | Una función `set_count` añadida después de las funciones propias de la entrada. Una entrada que no es de ítem la ignora, con una advertencia |

Un objeto de `pools` necesita `pool` y al menos una de las otras claves:

| Clave        | Valor                         | Qué hace                                                                                                       |
| ------------ | ----------------------------- | -------------------------------------------------------------------------------------------------------------- |
| `pool`       | nombre de reserva             | La reserva a cambiar, encontrada como la encuentra `entries`                                                   |
| `rolls`      | número o `{min, max}`         | Reemplaza las tiradas de la reserva                                                                            |
| `bonusRolls` | número o `{min, max}`         | Reemplaza las tiradas de bonificación de la reserva                                                            |
| `conditions` | lista de condiciones de botín | Reemplaza cada condición de la reserva, así que `[]` la deja sin ninguna                                       |
| `functions`  | lista de funciones de botín   | Se añade a las funciones propias de la reserva, después de las funciones de cada entrada de ítem de la reserva |

- `pool` coincide primero con el nombre de una reserva. Si ninguna reserva tiene ese nombre, `main` es la primera reserva y `pool<N>` la reserva en el índice N, contando desde 0.
- Las entradas no tienen nombre, así que `entry` coincide con lo que da una entrada: un id de ítem, un id de etiqueta o un id de tabla de botín. Un pack que nombra una entrada con un `entryName` propio debe usar el id del ítem.
- Un `items` con id simple ignora las funciones de una entrada, así que quita la entrada sea cual sea la cantidad, el daño o el NBT que habría dado. Un objeto de `items` que comprueba `enchanted`, `damaged` o `nbt` solo se puede juzgar sobre la pila que tira una tabla, así que quita las pilas que coinciden de lo que da la tabla en vez de quitar la entrada. Una entrada `tag` que daría el ítem se queda, así que nombra la etiqueta en `entry`.
- `replace` mantiene las funciones de cada entrada.
- En un archivo el orden es: las quitas de `entries`, después `items`, `replace`, `entries` con `set`, y por último `pools`.
- Una entrada de alternativas, grupo o secuencia que se queda sin hijos también se quita.
- Las quitas se hacen antes que `loot_injections`, así que una reserva inyectada nunca se quita. Un mod que añade a la tabla después de RDPL conserva lo que añadió.
- Una reserva, entrada o ítem que no coincide con nada es un aviso en `rdpl.log`, para que un pack siga funcionando cuando se quita un mod.
- Poner `lootRemovals` en `false` en la configuración las desactiva. Las tablas de botín son datos del servidor, así que basta con el servidor.
- Una tabla no puede quitar lo que un mob suelta de su equipo (el arco o la espada de un esqueleto); [Botín de mobs](#botín-de-mobs) quita por ítem sea cual sea el origen.

## Funciones y condiciones de botín que añade RDPL

*fabricación, botín y comercio*

Además de las funciones y condiciones de botín propias de vanilla, RDPL añade dos más, que se pueden usar en una tabla de `data/<namespace>/loot_tables/` o en una reserva de un archivo `loot_injections/` o `loot_removals/`.

```json
{
  "pools": [
    {
      "name": "mypack_bow_only",
      "rolls": 1,
      "conditions": [
        { "condition": "minecraft:entity_properties", "entity": "this", "predicate": { "slots": { "weapon.mainhand": { "items": ["minecraft:bow"] } } } }
      ],
      "entries": [
        { "type": "minecraft:item", "name": "mypack:turnip",
          "functions": [ { "function": "minecraft:toggle_tooltips", "toggles": { "minecraft:enchantments": false } } ] }
      ]
    }
  ]
}
```

| Nombre                      | Clave                                          | Valor                                  | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| --------------------------- | ---------------------------------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `minecraft:toggle_tooltips` | `toggles`                                      | objeto de id de descripción a booleano | Una función de botín. `true` muestra esa parte de la descripción emergente del ítem, `false` la oculta, cambiando el `HideFlags` del ítem. Los ids son `minecraft:enchantments`, `minecraft:attribute_modifiers`, `minecraft:unbreakable`, `minecraft:can_destroy`, `minecraft:can_place_on`, `minecraft:stored_enchantments`, `minecraft:dyed_color`, `minecraft:potion_contents` y `minecraft:jukebox_playable`, que comparten un solo indicador. Otro id se ignora, con una advertencia |
| `slots`                     | objeto de nombre de ranura a predicado de ítem | objeto                                 | Un miembro del `predicate` de una condición `entity_properties`. Se cumple cuando, para cada nombre de ranura dado, al menos una ranura de ese nombre tiene un ítem que coincide con el predicado. Un nombre de ranura desconocido o no soportado hace que la tabla no se pueda leer                                                                                                                                                                                                       |

## Alimentos de cría

*criaturas y peligros*

`<namespace>/breeding/*.json`

El nombre del archivo es libre, solo se lee la carpeta, y varios archivos se suman.

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye"], "temptSpeed": 1.2 }
  ]
}
```

| Clave        | Obligatorio | Valor                | Por defecto | Qué hace                                                                   |
| ------------ | ----------- | -------------------- | ----------- | -------------------------------------------------------------------------- |
| `entity`     | sí          | id de entidad        | ninguno     | El animal, por su id exacto. Las subclases no se comparan                  |
| `items`      | sí          | lista de ids de ítem | ninguno     | Los alimentos                                                              |
| `temptSpeed` | no          | número               | `1.0`       | Lo rápido que sigue el animal a un jugador que sostiene uno de estos ítems |

Estos se añaden a lo que el animal ya acepta. Le dan de comer igual que su propio alimento: el clic derecho pone en celo a un adulto y acelera a una cría. Los caballos, burros, mulas y llamas deben estar domados y ser adultos, como con una zanahoria dorada, y el alimento no cura ni hace crecer a un potrillo. Un animal que ya sigue a su propio alimento también sigue a un jugador que sostiene estos ítems, a `temptSpeed`; los demás no empiezan a seguirlo. Un animal de otro mod funciona por su id, salvo que su propia clase decida su alimento por sí misma.

## Botín de mobs

*fabricación, botín y comercio*

`<namespace>/mob_drops/*.json`

Un archivo aquí cambia lo que sueltan al morir los mobs con nombre: quita ítems de los drops, sea cual sea su origen (la tabla de botín o el equipo puesto y en la mano), y añade pilas, opcionalmente según lo que sostenga el asesino o el daño que mató al mob. Funciona con cualquier mob, de vanilla o de otro mod, algo que no puede hacer el `dropChance` de una variante de entidad. Varios archivos se acumulan. Primero se hacen todas las quitas, luego cada añadido en orden de archivo, de modo que una comprobación `unlessDropped` ve los añadidos anteriores.

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:wither_skeleton_skull", "killerHolds": ["mypack:blade"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:wither_skeleton_skull"] },
    { "item": "mypack:fragment", "count": { "min": 1, "max": 2 }, "chance": 0.5, "unlessDropped": ["minecraft:wither_skeleton_skull"] }
  ]
}
```

Un archivo puede cambiar un drop por otro, y un añadido puede depender de un drop que ya está, dar experiencia o pedir la Suerte del asesino:

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow": "mypack:flint_arrow" },
  "adds": [
    { "item": "mypack:marrow", "ifDropped": ["mypack:old_bone"], "luckAtLeast": 1 },
    { "experience": "3-6", "playerOnly": true, "luckAtMost": 0 }
  ]
}
```

Un archivo de criaturas puede juzgar a la criatura con un script `when`, y un añadido puede ejecutar un script propio con un argumento:

```json
{
  "entities": ["minecraft:zombie"],
  "when": { "dimensions": ["overworld"], "scriptFile": "scripts/night_only.js" },
  "adds": [
    { "item": "mypack:coin", "count": 1, "scriptFile": "scripts/coin.js", "args": { "value": 5 }, "include": ["scripts/common.js"] }
  ]
}
```

| Clave                                                                                                          | Obligatorio                | Valor                                                   | Por defecto | Qué hace                                                                                                                                                                                                                                                                                    |
| -------------------------------------------------------------------------------------------------------------- | -------------------------- | ------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`                                                                                                     | sí                         | lista de ids de entidad o tipos                         |             | Los mobs a los que se aplica el archivo, por id de registro o por tipo (`#monster`, `#creature`, `#ambient`, `#water_creature`)                                                                                                                                                             |
| `strip`                                                                                                        | no                         | lista de ids de ítem o `#tag`                           | ninguno     | Se quita de los drops de esos mobs                                                                                                                                                                                                                                                          |
| `stripTagged`                                                                                                  | no                         | booleano                                                | `false`     | `true`: se quita de los drops una pila con NBT distinto del daño (encantada, con nombre), como hace `strip`. `false`: se conserva                                                                                                                                                           |
| `except`                                                                                                       | no                         | lista de nombres de entidad, tipos, equipos o etiquetas | ninguno     | Mobs que el archivo deja fuera aunque `entities` los nombre, en las mismas formas                                                                                                                                                                                                           |
| `requires`                                                                                                     | no                         | lista de cadenas                                        | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                        |
| `includeVariants`                                                                                              | no                         | booleano                                                | `false`     | `true`: una variante de entidad también cuenta como la entidad en la que se basa, así que una variante de `minecraft:zombie` toma la regla listada para el zombi. `false`: solo cuenta el id exacto                                                                                         |
| `replace`                                                                                                      | no                         | objeto, id de ítem a id de ítem                         | ninguno     | Cada drop del primer ítem pasa a ser el segundo, con su cantidad pero sin el NBT de la pila anterior. Se ejecuta después de `strip` y antes de `adds`. Un archivo con solo `replace` es válido                                                                                              |
| `when`                                                                                                         | no                         | objeto                                                  | ninguno     | Juzga a la criatura donde está: las claves de mundo como en `where`, más `script`, que ve a la criatura como `entity`. Las claves que necesitan un jugador, como `advancement` o una posición social, no se comprueban para una criatura. Una criatura que no lo cumple se salta el archivo |
| `ranks`                                                                                                        | no                         | lista de nombres de rango                               | cualquiera  | El archivo se aplica solo a un mob de uno de estos [rangos](05-creatures-and-hazards.md#rangos-de-mobs). Si no está, se aplica a todos los mobs, tengan rango o no                                                                                                                          |
| `where`                                                                                                        | no                         | objeto                                                  | ninguno     | `dimensions`, `environments`, `seasons`, `biomes` y `structures`, comprobados en el mob. Si no está, vale en todas partes. También se admite en un añadido                                                                                                                                  |
| `adds`                                                                                                         | no                         | lista de objetos                                        | ninguno     | Pilas que se añaden a los drops                                                                                                                                                                                                                                                             |
| `adds[].item`                                                                                                  | sí, salvo con `experience` | id de ítem                                              |             | Lo que se añade                                                                                                                                                                                                                                                                             |
| `adds[].count`                                                                                                 | no                         | número entero, o `{min, max}`                           | `1`         | Tamaño de la pila                                                                                                                                                                                                                                                                           |
| `adds[].chance`                                                                                                | no                         | número de 0 a 1                                         | `1.0`       | Se tira una vez por muerte                                                                                                                                                                                                                                                                  |
| `adds[].killerHolds`                                                                                           | no                         | lista de ids de ítem o `#tag`                           | ninguno     | La mano principal del asesino sostiene uno de estos                                                                                                                                                                                                                                         |
| `adds[].damageTypes`                                                                                           | no                         | lista de ids de tipo de daño                            | ninguno     | El daño mortal es uno de estos. Un nombre sin espacio de nombres significa `minecraft:`, así que `fireworks` es daño de fuegos artificiales, y los tipos de daño de mods también coinciden                                                                                                  |
| `adds[].requireAll`                                                                                            | no                         | booleano                                                | `false`     | `true`: deben cumplirse todos los indicados. `false`: basta con `killerHolds` o con `damageTypes`. Si no se indica ninguno, el añadido siempre se aplica                                                                                                                                    |
| `adds[].unlessDropped`                                                                                         | no                         | lista de ids de ítem o `#tag`                           | ninguno     | Omite el añadido si los drops, incluidos los añadidos anteriores, ya tienen alguno de estos                                                                                                                                                                                                 |
| `adds[].killerWears`                                                                                           | no                         | lista de ids de ítem o `#tag`                           | ninguno     | El asesino, un jugador, lleva uno de estos en una ranura de armadura o en una ranura de Curios. Se suma a `killerHolds`: deben cumplirse ambos                                                                                                                                              |
| `adds[].advancement`                                                                                           | no                         | `namespace:path`                                        | ninguno     | El añadido se aplica solo cuando un jugador mató al mob y tiene este logro                                                                                                                                                                                                                  |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no                         | como en un bloqueo de receta                            | ninguno     | La condición que necesita el jugador que mata, comprobada como para un bloqueo de receta. Una muerte causada por algo que no es un jugador nunca la cumple                                                                                                                                  |
| `adds[].ifDropped`                                                                                             | no                         | lista de ids de ítem                                    | ninguno     | El añadido solo se aplica si los drops, incluidos los añadidos anteriores, tienen al menos uno de estos                                                                                                                                                                                     |
| `adds[].experience`                                                                                            | no                         | número o `low-high`                                     | ninguno     | Orbes de experiencia que aparecen en el mob cuando se aplica el añadido, sorteados de forma uniforme dentro del rango. Sin `item`, el añadido da solo la experiencia. `chance`, las condiciones de muerte y `runs` se aplican como para un ítem. `count` y `looting` cambian solo el ítem   |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | no                         | decimal                                                 | ninguno     | El atributo Suerte del jugador que mata debe ser al menos, o como mucho, este valor. Una muerte causada por algo que no es un jugador nunca lo cumple                                                                                                                                       |
| `adds[].runs`                                                                                                  | no                         | id de función                                           | ninguno     | Una función que se ejecuta cada vez que se aplica el añadido, como el jugador que mata, o en el mob cuando no lo mató un jugador                                                                                                                                                            |
| `adds[].script`                                                                                                | no                         | texto                                                   | ninguno     | Texto de script en línea en lugar de `adds[].scriptFile`, nunca los dos. Ve `entity`, la criatura, con `drops` junto a él. Devolver `"cancel"` borra los drops de la criatura                                                                                                               |
| `adds[].scriptFile`                                                                                            | no                         | `scripts/<name>.js`                                     | ninguno     | Un archivo de script que se ejecuta igual que `adds[].script`, en su lugar                                                                                                                                                                                                                  |
| `adds[].args`                                                                                                  | no                         | objeto                                                  | ninguno     | Los valores que el script lee como `args`. Un valor que no sea un objeto se registra y se ignora                                                                                                                                                                                            |
| `adds[].include`                                                                                               | no                         | `scripts/<name>.js` o una lista de ellos                | ninguno     | Archivos de script que se ejecutan primero, en el mismo ámbito que el script                                                                                                                                                                                                                |
| `adds[].looting`                                                                                               | no                         | entero                                                  | `0`         | Objetos extra añadidos por cada nivel de Saqueo del arma del asesino                                                                                                                                                                                                                        |
| `adds[].playerOnly`                                                                                            | no                         | booleano                                                | `false`     | `true`: la adición solo se aplica cuando un jugador mató a la criatura, así que una muerte por `/kill`, fuego u otra criatura no añade nada                                                                                                                                                 |

Los mobs sueltan su equipo puesto y en la mano solo cuando un jugador los mató o cuando la probabilidad de drop del ítem es mayor que 1, así que una quita de equipo solo se ve en una muerte así. `mobDrops` en la categoría `data` de la configuración desactiva la carpeta. Los drops son datos del servidor, así que basta con el servidor.

Un archivo también puede llevar un `script` o un `scriptFile` propio, que se ejecuta después de los quitados y los añadidos. Un script ahí que devuelve `"cancel"` anula todos los drops de ese mob. Todo el contrato de los scripts está en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición).

## Botín de jugadores

*fabricación, botín y comercio*

`<namespace>/player_loot/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

El juego no da a los jugadores ninguna tabla de botín propia: al morir solo se sueltan los ítems del inventario, y no existe un nombre de tabla que un pack pueda sobrescribir. RDPL añade una, que se sortea cuando muere un jugador:

```json
{
  "table": "mypack:entities/player",
  "mode": "add",
  "rollOnKeepInventory": false,
  "dropLoose": false
}
```

Una entrada puede ser solo un script, sin tabla, y recibe sus argumentos e includes como cualquier otro script:

```json
{
  "scriptFile": "scripts/death_toll.js",
  "args": { "toll": 5 },
  "include": ["scripts/common.js"]
}
```

| Clave                 | Obligatorio       | Valor                                    | Por defecto | Qué hace                                                                                                                                                                                   |
| --------------------- | ----------------- | ---------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `table`               | no, con un script | nombre de tabla                          |             | La tabla de botín que se tira cuando muere un jugador                                                                                                                                      |
| `mode`                | no                | `add` o `replace`                        | `add`       | Si los ítems de la tabla se suman al inventario o lo sustituyen                                                                                                                            |
| `rollOnKeepInventory` | no                | booleano                                 | `false`     | Si la tabla se sortea siquiera en una muerte que conservó el inventario. `true`: sí. `false`: no                                                                                           |
| `script`              | no                | texto                                    | ninguno     | Texto de script en línea en lugar de `scriptFile`, nunca los dos. Ve al jugador que muere como `entity`, con `drops` junto a él. Devolver `"cancel"` borra los drops de esa muerte         |
| `scriptFile`          | no                | `scripts/<name>.js`                      | ninguno     | Un archivo de script que se ejecuta igual que `script`, en su lugar                                                                                                                        |
| `args`                | no                | objeto                                   | ninguno     | Los valores que el script lee como `args`. Un valor que no sea un objeto se registra y se ignora                                                                                           |
| `include`             | no                | `scripts/<name>.js` o una lista de ellos | ninguno     | Archivos de script que se ejecutan primero, en el mismo ámbito que el script                                                                                                               |
| `when`                | no                | objeto                                   | ninguno     | Juzga al jugador que muere: las mismas claves que el `when` de una carta, más `script`, que ve al jugador moribundo como `player`. Retiene la entrada cuando falla                         |
| `dropLoose`           | no                | booleano                                 | `false`     | `true`: los ítems se dejan directamente en el suelo. `false`: se suman a los drops de la muerte                                                                                            |
| `where`               | no                | objeto                                   | ninguno     | `dimensions`, `environments`, `seasons`, `biomes` y `structures` igual que para la condición `rdpl:where` de abajo, comprobados donde murió el jugador. Si no está, aplica en todas partes |

`add` suelta los ítems de la tabla junto al inventario, lo que resulta adecuado para recompensas por matar. `replace` descarta el inventario y suelta solo lo que sortee la tabla, pero nunca descarta un ítem [ligado al alma](#objetos-ligados-al-alma).

Con `rollOnKeepInventory` en `false`, las muertes bajo `keepInventory` (y las muertes de espectador, que siempre conservan el inventario) no sortean nada. Activarlo mantiene las muertes costosas en los mundos con conservación de inventario.

Varios archivos se acumulan, cada uno evaluado por separado. Si alguna entrada aplicable es `replace`, el inventario se vacía una sola vez antes de sortear, de modo que una entrada `add` junto a ella sigue surtiendo efecto.

La tabla es una tabla de botín corriente que se busca por nombre: puede estar en el pack en `loot_tables/entities/player.json`, ser cualquier tabla de vanilla o de un mod, y ser alcanzada por `loot_injections`. Contexto de botín: el jugador que muere es la entidad que se saquea, el asesino (si lo hay) es el jugador que mata, y la fuente de daño está definida, de modo que `killed_by_player`, `entity_properties`, `random_chance_with_looting` y el resto se comportan con normalidad.

Una función de botín es propia de RDPL y se puede usar en cualquier tabla con una entidad saqueada: `rdpl:killed_name` pone a un ítem soltado el nombre de la víctima. `format` da forma al nombre mostrado (`%s` es la víctima, por defecto solo el nombre), y `tag` en cambio escribe el nombre simple en una clave de cadena NBT para los ítems que lo leen por sí mismos.

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "%s's Skull" } ] }
```

**Mods de tumbas.** Los ítems sorteados se suman a los drops de muerte habituales antes de que cualquier mod de tumbas los lea, así que acaban en la tumba con todo lo demás (`replace` pone el contenido de la tabla en la tumba en lugar del inventario). No requiere configuración.

`dropLoose` se salta por completo la lista de drops: los ítems se colocan directamente en el mundo, así que los mods de tumbas nunca los ven; el inventario va a la tumba, y los ítems de la tabla quedan en el suelo para el asesino. Úsalo para botines que pertenecen al asesino y no a la tumba de la víctima. Sin un mod de tumbas cambia poco. Advertencia: los ítems existen antes de que nada posterior pudiera cancelar los drops, así que las entradas que no deban sobrevivir a una muerte cancelada deberían dejarlo en `false`.

Una entrada de script se ejecuta después de su tabla, si la tiene, y un script que devuelve `"cancel"` borra los drops de esa muerte, igual que en un drop de criatura. El contrato completo del script está en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición).

Pon `playerLoot` en la categoría de configuración `data` a `false` para desactivar la carpeta por completo.

## Objetos ligados al alma

*fabricación, botín y comercio*

`<namespace>/soulbound/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Cada archivo crea una marca: en él va exactamente uno de `enchantment`, `items` o `nbt`, y un archivo sin ninguno o con más de uno se registra en el log y se omite. Una pila marcada se queda con el jugador al morir y al reaparecer, según las claves de abajo.

```json
{
  "enchantment": "mypack:binding_soul",
  "loseChance": 0.25,
  "rollOnKeepInventory": false,
  "graves": "player",
  "loseFirst": false,
  "keepVanishing": false,
  "tooltip": "Soulbound"
}
```

```json
{ "items": ["minecraft:elytra", "mypack:ruby_blade"], "tooltip": "mypack.tooltip.bound" }
```

```json
{ "nbt": "mypack_soulbound", "loseChance": 0.1 }
```

| Clave                                                                       | Obligatorio | Valor                        | Por defecto                                      | Qué hace                                                                                                                                                                                                                                                                                             |
| --------------------------------------------------------------------------- | ----------- | ---------------------------- | ------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantment`                                                               | uno de tres | id de encantamiento          |                                                  | Cualquier encantamiento registrado: uno del pack, de vanilla o de otro mod. Una pila con el encantamiento de nivel 1 o más queda marcada. Un id desconocido se registra una vez y el archivo se omite al usarlo                                                                                      |
| `items`                                                                     | uno de tres | lista de ids de ítems        |                                                  | Marca esos ítems sean cuales sean sus etiquetas. En 1.12.2 un id admite `:meta` o `:*` después, como en `tooltips`; en las versiones modernas, el id desnudo                                                                                                                                         |
| `nbt`                                                                       | uno de tres | nombre de etiqueta           |                                                  | Marca una pila cuya etiqueta raíz propia (datos personalizados en 1.21 y posteriores) tiene ese booleano como verdadero                                                                                                                                                                              |
| `loseChance`                                                                | no          | 0 a 1                        | `0`                                              | Probabilidad por muerte de que la marca se pierda: un nivel para `enchantment` (el último nivel quita el encantamiento) o la bandera para `nbt`. Las marcas de `items` no se pueden perder, así que la clave se ignora ahí con una línea en el log. 0 nunca, 1 siempre, lo intermedio no se redondea |
| `rollOnKeepInventory`                                                       | no          | booleano                     | `false`                                          | Si la probabilidad se tira en una muerte que conservó el inventario (regla keepInventory o espectador): `true`: sí. `false`: no. Mismo nombre y valor por defecto que `player_loot`                                                                                                                  |
| `graves`                                                                    | no          | `player` o `grave`           | `player`                                         | `player`: el objeto sale al inicio de la muerte, así que ningún mod de tumbas ni la lista de drops lo ve. `grave`: viaja con los drops; un mod de tumbas que lo tome se lo queda, si no, vuelve al jugador al reaparecer                                                                             |
| `loseFirst`                                                                 | no          | booleano                     | `false`                                          | `false`: el objeto vuelve en esta muerte y regresa sin la marca perdida. `true`: primero se tira la probabilidad, y un objeto que pierde toda su marca cae como cualquier otro                                                                                                                       |
| `keepVanishing`                                                             | no          | booleano                     | `false`                                          | `false`: un objeto con Maldición de desaparición sigue desapareciendo, como en vanilla. `true`: gana la marca                                                                                                                                                                                        |
| `baubles`                                                                   | no          | booleano                     | `false`                                          | `true`: un ítem marcado que se lleva en una ranura de Curios también se conserva, y vuelve a la misma ranura al reaparecer si está libre. En esta línea las ranuras son de Curios, que en 1.12.2 se llaman Baubles. Necesita Curios; sin él, la clave no hace nada                                   |
| `tooltip`                                                                   | no          | clave de lang o texto plano  | `rdpl.tooltip.soulbound` (dice "Ligado al alma") | La línea que se muestra. Una cadena vacía no muestra ninguna. Una clave de lang cuando un archivo de idioma cargado la tiene, y texto plano si no, igual que `tooltips`                                                                                                                              |
| `advancement`                                                               | no          | `namespace:path`             | ninguno                                          | El logro que necesita el jugador que muere para que esta marca conserve algo. Sin él, la marca no se aplica a ese jugador                                                                                                                                                                            |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no          | como en un bloqueo de receta | ninguno                                          | La situación que necesita el jugador que muere para que esta marca conserve algo, comprobada como en un bloqueo de receta. `tag` acepta un nombre o una lista. Una marca que no se aplica al jugador no marca nada en esa muerte                                                                     |

Una pila que coincide con varias entradas queda marcada si coincide cualquiera de ellas. `graves` es `player` si alguna entrada coincidente lo dice, cada entrada `enchantment` o `nbt` que coincide tira su propia probabilidad, y cada `tooltip` distinto y no vacío muestra una línea.

**Al morir.** Un objeto marcado sale del inventario en cuanto empieza la muerte, antes de que lo lea cualquier otro mod o la lista de drops. En modo `player` se queda fuera de los drops, así que ningún mod de tumbas lo ve, y vuelve al jugador al reaparecer. En modo `grave` viaja con los drops: un mod de tumbas que lo tome se lo queda, y si no, vuelve al reaparecer. Si otro mod cancela la muerte, como hace un efecto tipo tótem, todo objeto sacado vuelve al inventario.

**keepInventory y espectador.** Vanilla conserva el inventario entero en estas muertes, así que no se saca nada. La probabilidad se tira solo cuando `rollOnKeepInventory` es verdadero, la misma regla que sigue `player_loot`.

**Reemplazo.** Una tabla de `player_loot` en modo `replace` nunca descarta un objeto ligado al alma.

**Desaparición.** Vanilla destruye un objeto con Maldición de desaparición antes de que existan los drops, así que un objeto con esa maldición y `keepVanishing` verdadero siempre toma el modo `player`. Con `keepVanishing` en falso desaparece como en vanilla.

**Lo que no alcanza.** Solo se lee el inventario vanilla. Los objetos en las ranuras de Curios y en las de otros mods no los alcanza.

**Configuración.** Pon `soulbound` en la categoría `data` de la configuración a `false` para apagar la función: no se lee ningún archivo, no se conserva ningún objeto y no se dibuja ningún tooltip. El marcado funciona con un servidor solo y clientes vanilla. El tooltip está apagado cuando `vanillaClients` es `true`, y necesita el mod en el cliente.

## Variedad de comida

*fabricación, botín y comercio*

`<namespace>/diets/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta y solo cuenta un archivo: si hay varios, se usa el primero que se carga y los demás se anotan en el registro y se ignoran.

Normalmente una comida alimenta igual por muchas veces que la comas. Un archivo aquí hace que una comida que ya está entre las últimas comidas de un jugador alimente menos, y que una dieta variada alimente más. Sin archivo no cambia nada y no se lleva ninguna cuenta.

```json
{
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#forge:raw_meats"],
  "variety": [ { "distinct": 4, "multiplier": 1.25, "effects": [ { "potion": "minecraft:regeneration", "duration": 200 } ] },
               { "distinct": 7, "multiplier": 1.5, "effects": [ { "potion": "minecraft:resistance" } ], "runs": "mypack:diet/well_fed" } ],
  "keepOnDeath": { "hunger": [4, 20], "saturation": [0, 20] }
}
```

| Clave         | Obligatorio | Valor                                    | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------- | ----------- | ---------------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `memory`      | no          | int ≥ 1                                  | `10`        | Cuántas comidas recuerda cada jugador; la más antigua se olvida primero                                                                                                                                                                                                                                                                                                                                                                  |
| `repeat`      | no          | lista de float ≥ 0                       | `[1.0]`     | El multiplicador para la 1.ª, 2.ª, 3.ª vez que la misma comida está entre las comidas recordadas; la última entrada se repite                                                                                                                                                                                                                                                                                                            |
| `variety`     | no          | lista de objetos                         | ninguno     | Cada objeto tiene `distinct` (int ≥ 1) y `multiplier` (float ≥ 0): cuando las comidas recordadas reúnen esa cantidad de alimentos distintos, la ganancia se multiplica por `multiplier`                                                                                                                                                                                                                                                  |
| `groups`      | no          | lista de texto                           | ninguno     | ID de objetos o etiquetas de objetos con `#` al inicio; una comida que coincide cuenta como esa entrada, así que una etiqueta es una sola comida; gana la primera coincidencia                                                                                                                                                                                                                                                           |
| `exempt`      | no          | lista de texto                           | ninguno     | ID de objetos o etiquetas de objetos con `#` al inicio; una comida que coincide con una entrada se deja en paz: no se recuerda, no se cuenta y su ganancia nunca cambia. Tiene prioridad sobre `groups`                                                                                                                                                                                                                                  |
| `effects`     | no          | lista de objetos                         | ninguno     | Dentro de un objeto `variety`: efectos de poción que se dan tras cada comida mientras ese escalón sea el más alto que el jugador ha alcanzado. Cada uno tiene `potion`, `duration` en ticks (por defecto `1200`), `amplifier`, `ambient` y `showParticles` (por defecto `false`)                                                                                                                                                         |
| `runs`        | no          | id de función                            | ninguno     | Dentro de un objeto `variety`: una función que se ejecuta como el jugador en la comida que lo sube a ese escalón desde abajo, una vez por cruce                                                                                                                                                                                                                                                                                          |
| `script`      | no          | texto                                    | ninguno     | Dentro de un objeto `variety`: texto de script en línea, que se ejecuta con `runs` en la misma comida, una vez por cruce. Nunca con `scriptFile` en el mismo nivel                                                                                                                                                                                                                                                                       |
| `scriptFile`  | no          | `scripts/<name>.js`                      | ninguno     | Dentro de un objeto `variety`: un archivo de script que se ejecuta igual que `script`                                                                                                                                                                                                                                                                                                                                                    |
| `args`        | no          | objeto                                   | ninguno     | Dentro de un objeto `variety`: los valores que el script lee como `args`. Un valor que no sea un objeto se registra y se ignora                                                                                                                                                                                                                                                                                                          |
| `include`     | no          | `scripts/<name>.js` o una lista de ellos | ninguno     | Dentro de un objeto `variety`: archivos de script que se ejecutan primero, en el mismo ámbito que el script                                                                                                                                                                                                                                                                                                                              |
| `keepOnDeath` | no          | objeto                                   | ninguno     | Al reaparecer tras morir, el jugador nuevo recibe el hambre y la saturación del anterior, cada una limitada al rango `hunger` o `saturation`, un par `[min, max]` entre 0 y 20 que por defecto es `[0, 20]`. Sin la clave se mantiene el reinicio de vanilla. Un archivo que solo contiene esta clave no es un archivo de dieta: no define la dieta ni cuenta como el único archivo de dieta. Gana el primer archivo que define la clave |
| `tooltip`     | no          | true o false                             | `false`     | `true`: cada alimento muestra una línea más en su descripción: si el jugador lo ha comido alguna vez, nunca lo ha comido, o no cuenta. Hace falta que el pack esté también en el cliente. `false`: las descripciones de comida se quedan como están                                                                                                                                                                                      |
| `messages`    | no          | objeto                                   | —           | Línea en la barra de acción tras comer: `repeat` si el multiplicador de repetición es menor que 1, `variety` si es mayor; texto, clave de idioma o `""`; por defecto `rdpl.diet.*`                                                                                                                                                                                                                                                       |

Un valor erróneo registra un error con el nombre del archivo y se omite ese archivo. Una poción que no existe se omite al dar el efecto. `runs` se ejecuta de nuevo si las comidas salen de la memoria, el jugador baja del escalón y vuelve a subir a él. Una entrada de `exempt` que no coincide con nada registra una advertencia con el nombre del archivo y de la entrada, y se omite solo esa entrada; el resto del archivo se carga.

En cualquier sitio donde se lea una condición de equipo o de puntuación, como el `when` de una tarjeta, una puerta o una recompensa de corazones ganados, `dietAtLeast` (entero ≥ 1) funciona a su lado: se cumple mientras las comidas recordadas del jugador contengan al menos tantas comidas distintas, con `groups` aplicados. Añade `"dietCount": "lifetime"` junto a él para contar cada alimento distinto que el jugador haya comido alguna vez, en lugar de solo las comidas recordadas; `"dietCount": "memory"` es el valor por defecto y el comportamiento antiguo. Sin un archivo de Variedad de comida nunca se cumple y el registro da un error.

Cuando un jugador termina de comer, el hambre y la saciedad que la comida restauró de verdad (tras el tope propio de vanilla) se multiplican por un único número: la entrada de `repeat` según las veces que la comida ya está entre las comidas recordadas (ninguna es la 1.ª entrada), por el escalón de `variety` con el mayor `distinct` alcanzado, esté donde esté en el archivo. `distinct` cuenta los alimentos distintos entre las comidas recordadas, incluida esta, tras recortar la lista a `memory`. La ganancia de hambre se redondea a medios muslos enteros y el nuevo nivel de hambre se queda entre 0 y 20; la saciedad se escala igual y nunca sube por encima del nuevo nivel de hambre. Con el ejemplo de arriba, una segunda manzana seguida restaura la mitad, y el cuarto alimento distinto en la memoria restaura 1,25 veces lo normal.

Cuenta cualquier comida, de vanilla, de un mod o de un pack, también una puesta mediante `overrides`. Una comida que da 1 o más puntos de hambre siempre se recuerda, incluso si el jugador ya está lleno y no se restaura nada, así que una manzana dorada comida con el hambre al máximo cuenta. Una comida que no da puntos de hambre cuenta solo si la comida sube el hambre o la saciedad; las pociones y la leche nunca cuentan. La tarta y todo lo que no se come usando un objeto quedan fuera. Las comidas se guardan por jugador y sobreviven a la muerte y a los reinicios.

Además de las comidas recordadas, cada jugador tiene una lista de por vida: cada alimento distinto que el jugador haya comido alguna vez, con `groups` y `exempt` aplicados, sin recortar nunca por `memory`. Sobrevive a la muerte y a los reinicios. A un jugador cuyo guardado sea anterior a la lista se le rellena una vez a partir de las comidas recordadas. La lista solo se lee donde un pack la pide con `dietCount` `lifetime`: en una recompensa o pérdida de corazones y en cualquier `dietAtLeast`; `repeat` y `variety` usan siempre las comidas recordadas.

## Aldeanos y comercio

*fabricación, botín y comercio*

`<namespace>/villagers/*.json`

La ruta del archivo es el nombre de registro de la profesión, así que `mypack/villagers/jeweller.json` registra `mypack:jeweller`, que luego nombra un comercio en `profession`.

```json
{
  "jobSite": "mypack:gem_bench",
  "workSound": "minecraft:entity.villager.work_toolsmith"
}
```

| Clave       | Obligatorio | Valor            | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                           |
| ----------- | ----------- | ---------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `jobSite`   | no          | nombre de bloque | ninguno     | El bloque que un aldeano reclama para asumir esta profesión, como la mesa de herrería hace a un herrero de herramientas. Sin él, ningún bloque otorga la profesión: como en 1.12.2, un aldeano que aparece o se cría la recibe al azar, la conserva y, sin bloque en el que trabajar, nunca repone sus existencias |
| `workSound` | no          | nombre de sonido | ninguno     | Lo que reproduce mientras trabaja en ese bloque                                                                                                                                                                                                                                                                    |

Las carreras son una idea de 1.12.2 que el juego ya no tiene: una profesión es un único conjunto de comercios, así que un pack que tenía dos carreras aporta dos archivos de aldeano. El aspecto del aldeano es una textura corriente, aportada en `assets/<namespace>/textures/entity/villager/profession/<name>.png` y `textures/entity/zombie_villager/profession/<name>.png`, exactamente donde el juego guarda las suyas. Un comercio que nombra una profesión de vanilla de 1.12.2 junto con su `career`, como `minecraft:smith` con `armor`, pasa a la profesión en que se convirtió esa carrera, aquí `minecraft:armorer`. Los `texture` y `zombieTexture` de un archivo de 1.12.2, una piel completa que aporta un pack, se copian a esas dos rutas cuando el pack no tiene nada allí, y la piel se dibuja sobre la propia del aldeano.

### Comercio

*aldeanos y comercio*

`<namespace>/trades/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "level": 1,
      "maxUses": 12,
      "xp": 2,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:paper", "min": 1 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| Clave          | Obligatorio | Valor               | Por defecto | Qué hace                                                                                                          |
| -------------- | ----------- | ------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------- |
| `profession`   | sí          | nombre de profesión |             | De quién es este comercio. También se lee un nombre de vanilla de 1.12.2 con su `career`, véase más arriba        |
| `level`        | no          | entero              | `1`         | En qué nivel de comercio aparece, de 1 a 5. Un nivel mayor se suma al nivel 5, el más alto que alcanza un aldeano |
| `buy`          | sí          | pila                | ninguno     | Lo que el aldeano recibe, escrito como una pila (véase abajo). Un trueque sin ítem de compra o de venta se omite  |
| `buySecondary` | no          | pila                | ninguno     | Un segundo ítem que el aldeano recibe junto con `buy`, escrito igual                                              |
| `sell`         | sí          | pila                | ninguno     | Lo que el aldeano entrega, escrito como una pila (véase abajo)                                                    |
| `maxUses`      | no          | entero              | `12`        | Veces que se puede usar antes de bloquearse                                                                       |
| `xp`           | no          | entero              | `2`         | Experiencia que gana el aldeano por comercio hacia su siguiente nivel                                             |

Un archivo también puede quitar comercios antes de añadir los suyos.

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "fisherman", "level": 1 },
    { "profession": "minecraft:librarian", "requires": ["mypack"] },
    { "profession": "minecraft:farmer", "career": "farmer", "sells": "minecraft:bread" },
    { "profession": "minecraft:farmer", "buys": ["minecraft:wheat", "#minecraft:crops"] }
  ]
}
```

| Clave                | Obligatorio | Valor                                                  | Por defecto | Qué hace                                                                                                                                                  |
| -------------------- | ----------- | ------------------------------------------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `clear`              | no          | lista                                                  | ninguno     | Entradas que quitan comercios, además de `trades` o en lugar de él                                                                                        |
| `clear[].profession` | sí          | nombre de profesión                                    |             | De qué profesión quitar los comercios. También se lee un nombre de vanilla de 1.12.2                                                                      |
| `clear[].career`     | no          | nombre de carrera                                      | todas       | Limita una profesión de 1.12.2 a una sola carrera                                                                                                         |
| `clear[].level`      | no          | entero                                                 | todos       | Qué nivel vaciar, de `1` a `5`. Cualquier otro número registra un error y omite la entrada                                                                |
| `clear[].requires`   | no          | lista de IDs de mods o espacios de nombres del paquete | ninguno     | La entrada se omite a menos que estén presentes todos                                                                                                     |
| `clear[].sells`      | no          | selectores de ítem                                     | ninguno     | Quita solo los intercambios cuyo ítem de resultado coincide; los demás intercambios de la carrera se quedan                                               |
| `clear[].buys`       | no          | selectores de ítem                                     | ninguno     | Quita solo los intercambios con un ítem de precio que coincide en cualquiera de las dos ranuras de precio; los demás intercambios de la carrera se quedan |

`sells` y `buys` aceptan un nombre o una lista de ellos: `mod:item`, `mod:*` para un mod entero, `#tag` y `@tab:Label`. Con ambos, un comercio solo se quita si coincide con los dos. Un `clear` con `sells` o `buys` quita los comercios coincidentes de las listas que la profesión ya tiene, dentro del `level` que indiques, y deja el resto. Un selector que no coincide con ningún ítem registra una línea con el nombre del archivo y el selector, y esa entrada no quita nada.

Vaciar quita los comercios que dieron vanilla y otros mods, después de que cada mod haya añadido los suyos y antes de los de tu paquete. Una profesión de 1.12.2 sin carrera abarca todas las profesiones en las que se convirtieron sus carreras, así que `minecraft:farmer` vacía al granjero, al pescador, al pastor y al flechero. Los aldeanos que ya tienen comercios los conservan. Vaciar el nivel 1 sin añadir nada deja un aldeano que no puede comerciar. Los comercios del paquete ahora van después de los de otros mods en el mismo nivel.

Una pila es `item` con `min` (`1`) y `max` (`min`), de modo que un precio fijo es simplemente `min`. Un `nbt` opcional guarda datos del ítem como texto, en la misma forma que en 1.12.2.

Un comercio también puede depender del jugador que abre la ventana. Quien no cumple una condición no ve el comercio, y los demás jugadores no se ven afectados. Todas las condiciones deben cumplirse a la vez, y se comprueban cada vez que se abre la ventana.

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
      "level": 1,
      "advancement": "mypack:ready",
      "team": "red",
      "objective": "rep",
      "scoreAtLeast": 5,
      "priceScale": { "objective": "rep", "perPoint": -0.1, "min": 0.5, "max": 2.0 },
      "buy": { "item": "minecraft:clay_ball", "min": 10 },
      "sell": { "item": "minecraft:emerald" }
    }
  ]
}
```

| Clave                       | Obligatorio | Valor                               | Por defecto | Qué hace                                                                                                                                                                                                                                                                     |
| --------------------------- | ----------- | ----------------------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`               | no          | `namespace:path`                    | ninguno     | Solo un jugador con este logro ve el comercio                                                                                                                                                                                                                                |
| `notTeam`                   | no          | texto o lista                       | ninguno     | El comercio se oculta a los miembros de estos equipos del marcador                                                                                                                                                                                                           |
| `anyTeam`                   | no          | booleano                            | `false`     | `true`: solo ve el comercio un jugador que esté en algún equipo del marcador                                                                                                                                                                                                 |
| `team`                      | no          | nombre de equipo                    | ninguno     | Solo un miembro de este equipo del marcador ve el comercio                                                                                                                                                                                                                   |
| `scoreOf`                   | no          | `player` o `team`                   | `player`    | De quién se lee la fila de `objective`: la del propio jugador o la fila del equipo del jugador                                                                                                                                                                               |
| `objective`, `scoreAtLeast` | no          | texto, entero                       | ninguno     | Solo un jugador cuya puntuación en el objetivo sea al menos este valor ve el comercio. Hacen falta ambas, y un jugador sin puntuación no lo cumple                                                                                                                           |
| `priceScale`                | no          | objeto                              | ninguno     | Multiplica la cantidad de `buy` por `clamp(1 + score * perPoint, min, max)`, redondeada, como mínimo 1 y como máximo el tamaño de la pila. `objective` y `perPoint` son obligatorios, `min` vale `0.0` por defecto y `max` `10.0`, y un jugador sin puntuación cuenta como 0 |
| `dimensions`                | no          | lista de ids o nombres de dimensión | ninguno     | Solo se ofrece mientras el aldeano esté en una de estas dimensiones, por nombre como `the_nether` o por id completo como `minecraft:the_nether`                                                                                                                              |
| `environments`              | no          | lista de nombres de entorno         | ninguno     | Solo se ofrece mientras esté activo uno de estos entornos en la posición del aldeano. Es una condición del comercio; la lista `trades` de un entorno es otra forma de dar comercios distintos a un aldeano                                                                   |
| `seasons`                   | no          | lista de nombres de estación        | ninguno     | Solo se ofrece mientras la dimensión del aldeano esté en una de estas estaciones                                                                                                                                                                                             |

`priceScale` cambia solo `buy`, nunca `buySecondary`, y al coste escalado se le siguen aplicando encima la demanda y la reputación propias del juego. El juego distingue un comercio condicional de los demás comercios del aldeano por su profesión y sus ítems (`buy`, `buySecondary` y `sell`), así que dale ítems que ningún otro comercio de esa profesión use. Dos comercios del pack con los mismos ítems: el segundo se omite y se registra en el log. Los aldeanos cuyos comercios ya se generaron los conservan.

---

## Comerciante errante

*fabricación, botín y comercio*

`<namespace>/wandering_traders/*.json`

El nombre del archivo es libre, solo se lee la carpeta, y varios archivos se acumulan.

El comerciante errante tiene dos reservas de intercambios, una genérica y una rara. Un archivo añade intercambios a cualquiera de las dos, y puede quitar intercambios antes, como lo hace un archivo de intercambios de aldeanos.

```json
{
  "clear": [
    { "sells": "minecraft:sea_pickle" },
    { "rare": true, "buys": "minecraft:emerald" }
  ],
  "trades": [
    { "sell": { "item": "minecraft:diamond" }, "buy": { "item": "minecraft:emerald", "min": 8, "max": 12 }, "maxUses": 4, "rare": true },
    { "sell": { "item": "minecraft:bread", "min": 2 }, "buy": { "item": "minecraft:wheat", "min": 6 } }
  ]
}
```

| Clave                   | Obligatorio | Valor              | Por defecto | Qué hace                                                                                                  |
| ----------------------- | ----------- | ------------------ | ----------- | --------------------------------------------------------------------------------------------------------- |
| `trades`                | no          | lista              | ninguno     | Intercambios añadidos al comerciante errante                                                              |
| `trades[].sell`         | sí          | pila               |             | Lo que da el comerciante: `item`, `min`, `max`, `nbt`, como en un intercambio de aldeano                  |
| `trades[].buy`          | sí          | pila               |             | El primer ítem de precio, escrito como `sell`                                                             |
| `trades[].buySecondary` | no          | pila               | ninguno     | El segundo ítem de precio, escrito como `sell`                                                            |
| `trades[].maxUses`      | no          | entero             | `12`        | Veces que se puede usar antes de bloquearse                                                               |
| `trades[].xp`           | no          | entero             | `2`         | Experiencia que gana el jugador por intercambio                                                           |
| `trades[].rare`         | no          | booleano           | `false`     | `true`: el intercambio entra en la reserva rara; `false`: la reserva genérica                             |
| `trades[].requires`     | no          | lista de mods      | ninguno     | El intercambio se omite a menos que estén cargados todos                                                  |
| `clear`                 | no          | lista              | ninguno     | Entradas que quitan intercambios, además de `trades` o en lugar de él                                     |
| `clear[].rare`          | no          | booleano           | ambas       | `true`: solo la reserva rara; `false`: solo la genérica; si se omite: ambas                               |
| `clear[].requires`      | no          | lista de mods      | ninguno     | La entrada se omite a menos que estén presentes todos                                                     |
| `clear[].sells`         | no          | selectores de ítem | ninguno     | Quita solo los intercambios cuyo ítem de resultado coincide; los demás se quedan                          |
| `clear[].buys`          | no          | selectores de ítem | ninguno     | Quita solo los intercambios con un ítem de precio que coincide en cualquiera de las dos ranuras de precio |

Quitar elimina los intercambios que dieron vanilla y otros mods, después de que cada mod haya añadido los suyos y antes de los del pack. `sells` y `buys` aceptan un nombre o una lista de ellos, como en un `clear` de aldeano, y un selector que no coincide con ningún ítem registra una línea y esa entrada no quita nada. Las condiciones de aldeano como `advancement` o `team` no se aplican a un comerciante errante. El juego no puede elegir un intercambio raro de una reserva vacía, así que cuando los vaciados dejarían la reserva rara sin nada y no se añade ningún intercambio raro, los intercambios raros se quedan y una línea de error nombra los archivos. La reserva genérica puede quedar vacía.

---

[Contenido](../../HOWTO.md#español) · [← Anterior](03-blocks-and-items-2.md) · [Siguiente →](05-creatures-and-hazards.md)
