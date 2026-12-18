[Contenido](../../HOWTO.md#español) · [← Anterior](03-blocks-and-items-2.md) · [Siguiente →](05-creatures-and-hazards-1.md)

# Fabricación, botín y comercio

## Bloques e ítems desactivados

*fabricación, botín y comercio*

`<namespace>/disabled/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Saca bloques e ítems del juego sin anular su registro, de modo que los mundos conservan sus ids y borrar el archivo lo devuelve todo. El contenido de vanilla, de mods y de packs se trata igual, incluidos los propios bloques e ítems de un pack, y un bloque desactivado desactiva su ítem igual que un ítem desactivado desactiva su bloque.

```json
{
  "requires": ["thermalfoundation"],
  "names": ["thermalfoundation:ore", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["bigreactors"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "dimensions": ["the_nether"],
  "hideOnly": false,
  "untag": ["minecraft:stick"]
}
```

| Clave            | Obligatorio | Valor                                         | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ---------------- | ----------- | --------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `names`          | no          | lista de nombres de bloques e ítems           | ninguno     | Lo que se desactiva. Los metadatos como tercera parte, `"thermalfoundation:material:128"`, desactivan ese único ítem, y `:*` todos los metadatos. Un nombre que termina en `*` coincide con todo nombre que empiece por el resto. `"@tab:buildingBlocks"` coincide con todo ítem de esa pestaña creativa, escrita con la etiqueta de la pestaña como texto sensible a mayúsculas tras `@tab:`; una etiqueta desconocida registra un error que lista las etiquetas conocidas y no coincide con nada                                                                                                            |
| `namespaces`     | no          | lista de ids de mods                          | ninguno     | Todos los bloques e ítems del mod                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `oreDict`        | no          | lista de nombres del diccionario de minerales | ninguno     | Todo ítem registrado bajo el nombre, y el nombre queda vacío                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `hideOnly`       | no          | `true` o `false`                              | `false`     | Con `true`, el archivo oculta lo que lista solo en JEI y HEI. Esos bloques e ítems siguen siendo fabricables, colocables y utilizables                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `untag`          | no          | lista de nombres de bloques e ítems           | ninguno     | Quita los ítems listados de todos los nombres del diccionario de minerales a la vez. Siguen en juego, a diferencia de los desactivados. Los nombres se escriben como en `names`                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `hideCategories` | no          | lista de ids de categoría de JEI              | ninguno     | Categorías de recetas de JEI que ocultar, por el id que JEI da a la categoría, como `minecraft.smelting` para las recetas de horno. Cada categoría listada desaparece de JEI y de HEI, con sus recetas. Se lee de todos los archivos, sea cual sea lo que diga `hideOnly`, y no cambia nada para el juego en sí. Un id que ningún plugin cargado registra queda anotado en el log como error y la categoría se muestra como antes. No hace nada sin JEI o HEI. Un pack que oculta categorías sin un archivo de desactivación lo hace en un [archivo de visor](10-other-mods.md#archivos-de-visor-de-recetas). |
| `fluids`         | no          | lista de nombres de fluido                    | ninguno     | Todo ítem que contenga uno de estos fluidos, como un cubo lleno, un ítem de tanque o un bidón, se desactiva como un ítem listado, de modo que no se puede usar, colocar ni recoger, y el fluido no puede verterse de él. Los nombres son nombres de fluido de 1.12.2, como `lava`; uno que no es un fluido registrado se registra como error                                                                                                                                                                                                                                                                  |
| `dimensions`     | no          | lista de dimensiones                          | ninguna     | Limita lo que el archivo desactiva para usar, colocar, recoger y el barrido a estas dimensiones, por id como `-1` o por nombre como `the_nether`. Las recetas, el botín y los comercios siguen desactivados en todas partes. Un archivo sin él desactiva en todas partes                                                                                                                                                                                                                                                                                                                                      |
| `requires`       | no          | lista de ids de mods                          | ninguno     | El archivo se omite a menos que estén cargados todos. Las entradas `config:` y `file:` funcionan como en cualquier otro sitio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

Un bloque o ítem desactivado:

- desaparece de todas las pestañas creativas y de la pestaña de búsqueda, y se oculta en JEI y HEI
- no tiene receta que lo fabrique ni que lo use: se va toda receta de fabricación que lo tiene como resultado, y también toda receta de fabricación con una ranura que solo él puede llenar, junto con toda receta de horno que lo funda o que funda algo para obtenerlo. Una ranura que admite también otra cosa conserva su receta, y una ranura del diccionario de minerales simplemente lo pierde junto con el nombre
- se quita de todos los nombres del diccionario de minerales
- se quita de toda tirada de botín, de cofres, de mobs y de pesca por igual, de los drops de bloques y de los comercios de aldeanos, y una pila suelta suya desaparece
- no se puede colocar, usar, blandir ni recoger, y la pila que se lleva en la mano se borra cuando un jugador lo intenta
- se borra dondequiera que aparezca una pila suya: del inventario y del cofre de Ender de un jugador al entrar y cada segundo después, de cualquier contenedor cuando un jugador lo abre, de cofres y otros inventarios al cargarse su chunk, y de un almacén de ender de pack al entrar y cada vez que se abre o lo alcanza la automatización. El barrido también cubre lo que llevan mobs y entidades, comprobado al unirse al mundo o al cargarse su chunk: marcos de objetos, soportes de armadura y equipo de mobs, cofres de vagonetas, inventarios de caballos y aldeanos, y el almacenamiento de entidades de pack, que además rechaza una pila desactivada desde la automatización
- se quita del mundo donde está colocado: cada bloque suyo se convierte en aire, junto con su entidad de bloque, al cargarse su chunk y otra vez cuando el chunk y sus vecinos se pueblan, de modo que un bloque que la generación del mundo decora también se barre
- nunca lo coloca una reacción de fluidos ni un intercambio `becomes` de dureza: una reacción o intercambio que colocaría un bloque desactivado no coloca nada, y el registro lo indica al arrancar

Para cambiar los bloques colocados por otra cosa en lugar de eliminarlos, dales una línea `blockReplacements` como `thermalfoundation:ore=minecraft:stone` en la plantilla de mundo, véase [Sustituciones](09-control-2.md#sustituciones). Un bloque que el proceso de sustitución cambia se deja en manos de este. Las recetas que otro mod guarda dentro de sus propias máquinas pertenecen a ese mod y no se alcanzan. Los archivos se leen una vez al arrancar, y `content.disabled` en la configuración desactiva la carpeta, lo que requiere reiniciar.

Para vaciar un nombre del diccionario de minerales mientras sus ítems siguen en juego, usa en cambio `"-name": ["*"]` en un archivo del [diccionario de minerales](03-blocks-and-items-2.md#diccionario-de-minerales).

## Bloqueos de ítems

*fabricación, botín y comercio*

`<namespace>/item_locks/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Oculta ítems en las pestañas creativas, la búsqueda creativa y JEI de un jugador hasta que consigue un logro.

```json
{
  "advancement": "mypack:deep_miner",
  "team": "miners",
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "requires": ["thermalfoundation"],
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:material:128", "mekanism:salt*"],
  "namespaces": ["tconstruct"],
  "oreDict": ["oreTin"],
  "fluids": ["lava"],
  "recipes": true,
  "tooltip": "Reserved for the miners team"
}
```

| Clave                                                                                                   | Obligatorio | Valor                                         | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                 |
| ------------------------------------------------------------------------------------------------------- | ----------- | --------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancement`                                                                                           | no          | `namespace:path`                              | ninguno     | El logro que debe haber conseguido un jugador para que estos ítems se le muestren. Un archivo sin él ni una de las claves de condición de abajo sigue bloqueado para todos, y también uno que nombra un logro que ningún pack define; el registro lo indica al arrancar el servidor                                                                                      |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no          | como en un bloqueo de receta                  | ninguno     | La condición que necesita un jugador, comprobada como en un bloqueo de receta. Con `advancement` definido, un jugador necesita ambas                                                                                                                                                                                                                                     |
| `data`                                                                                                  | no          | objeto o lista de objetos                     | ninguno     | Comprobaciones de datos sincronizados que el jugador debe cumplir, escritas como se escribe el `data` de una puerta de aparición. Deben cumplirse todas                                                                                                                                                                                                                  |
| `worn`                                                                                                  | no          | nombre de ítem                                | ninguno     | Un ítem que el jugador debe llevar puesto en una ranura de armadura, o en una ranura de Baubles cuando Baubles está instalado                                                                                                                                                                                                                                            |
| `gate`                                                                                                  | no          | id de puerta                                  | ninguno     | Una [puerta](06-the-world-2.md#puertas) que el jugador debe tener desbloqueada. Una puerta que nada define nunca se abre                                                                                                                                                                                                                                                 |
| `names`                                                                                                 | no          | lista de nombres de ítems                     | ninguno     | Lo que se bloquea. Los metadatos como tercera parte, `"thermalfoundation:material:128"`, bloquean ese único ítem, y `:*` todos los metadatos. Un nombre que termina en `*` coincide con todo nombre que empiece por el resto. `"@tab:buildingBlocks"` coincide con todo ítem de esa pestaña, como en un archivo de desactivación                                         |
| `namespaces`                                                                                            | no          | lista de ids de mods                          | ninguno     | Todos los ítems del mod                                                                                                                                                                                                                                                                                                                                                  |
| `oreDict`                                                                                               | no          | lista de nombres del diccionario de minerales | ninguno     | Todo ítem registrado bajo el nombre                                                                                                                                                                                                                                                                                                                                      |
| `fluids`                                                                                                | no          | lista de nombres de fluido                    | ninguno     | Todo ítem que contenga uno de estos fluidos, como un cubo lleno o un ítem de tanque. Los nombres son nombres de fluido de 1.12.2, como `lava`                                                                                                                                                                                                                            |
| `recipes`                                                                                               | no          | `true` o `false`                              | `false`     | `true` también impide fabricar: una receta de fabricación cuyo resultado es uno de estos ítems muestra una casilla de resultado vacía mientras el bloqueo está cerrado para ese jugador, igual que lo hace un [bloqueo de receta](#bloqueos-de-recetas). Un jugador que ha cumplido el bloqueo fabrica como de costumbre                                                 |
| `tooltip`                                                                                               | no          | texto                                         | ninguno     | Una línea añadida a la descripción de un ítem bloqueado mientras falla la condición de `team`, `notTeam`, `anyTeam` o de puntuación del jugador. El cliente ve los equipos siempre, y una puntuación solo cuando el marcador ha enviado ese objetivo, así que un bloqueo que espera a `tag`, `dietAtLeast`, `data`, `worn`, `gate` o a un logro no muestra ninguna línea |
| `requires`                                                                                              | no          | lista de ids de mods                          | ninguno     | El archivo se omite a menos que estén cargados todos. Las entradas `config:` y `file:` funcionan como en cualquier otro sitio                                                                                                                                                                                                                                            |

Un ítem bloqueado permanece oculto en las pestañas creativas, la búsqueda creativa y JEI de un jugador hasta que este consigue el logro y cumple cada condición que define el archivo. Un archivo con condiciones y sin logro se abre en cuanto se cumplen. Funciona por jugador, y el servidor le indica a cada cliente qué bloqueos están abiertos para ese jugador. Una lista de JEI abierta se actualiza en el siguiente cambio de pantalla. Un bloqueo solo cambia lo que muestran las listas: el uso lo retienen los [Bloqueos de recetas](#bloqueos-de-recetas) y `anvils`, y los [Bloques e ítems desactivados](#bloques-e-ítems-desactivados) sacan un ítem del juego para todos. Varios archivos se acumulan, y un ítem que coincide con dos archivos necesita ambos logros. Un archivo que no selecciona ningún ítem se omite y el registro lo indica. `content.itemLocks` en la configuración desactiva la carpeta. La descripción muestra dónde es visible el ítem, como el inventario de un jugador; un ítem cerrado sigue oculto en las pestañas creativas, la búsqueda y JEI.

## Pesos de ítems

*fabricación, botín y comercio*

`<namespace>/weights/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Da a los ítems un peso de carga y un límite de carga, y ralentiza al jugador por escalones a medida que la carga supera ese límite. La función está desactivada mientras no haya pesos cargados, y poner `content.weights` en la configuración a `false` también la desactiva.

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
    { "worn": ["mypack:strap_belt", "mypack:pack_frame:*", "#itemBelt"], "add": 25 },
    { "team": "porters", "data": { "name": "quest.stage", "atLeast": 2 }, "add": 10 }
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
  "hud": { "show": "tiers", "inventory": true, "anchor": "hotbar", "x": 0, "y": 0, "actionBar": false },
  "items": [
    { "names": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "weight": 0.9 },
    { "names": ["minecraft:cobblestone", "minecraft:stone:*"], "weight": 1.5 },
    { "oreDict": ["blockIron"], "weight": 8 },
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
| `wornFactor`      | no          | número desde 0                    | `1.0`       | Proporción de las ranuras de armadura y de Baubles que cuenta                                                                 |
| `creative`        | no          | booleano                          | `false`     | `true`: los jugadores en modo creativo quedan cargados. `false`: no quedan cargados. Los espectadores nunca lo están          |
| `tooltip`         | no          | booleano                          | `true`      | `true`: las descripciones de los ítems muestran los pesos, véase abajo. `false`: no los muestran                              |
| `hud`             | no          | objeto                            | véase abajo | La barra de peso y la línea del inventario, véase abajo                                                                       |
| `items`           | no          | lista de entradas de ítem         | ninguno     | El peso de cada ítem o grupo, véase abajo                                                                                     |

`items` es una lista de entradas. Cada una toma `weight` (un número desde 0, obligatorio; una entrada sin él se omite con una línea en el registro) y al menos una forma de elegir los ítems: `names` (las mismas formas que en otros sitios: `namespace:name`, `namespace:name:meta`, `namespace:name:*` para todos los metadatos, y un `*` final para todo nombre que empiece por el resto; un nombre de bloque pesa lo mismo que su ítem), `namespaces` (todos los ítems del mod) u `oreDict` (todos los ítems registrados bajo ese nombre). Cuando varias reglas coinciden con un ítem, gana la más específica, en este orden: la clave `weight` en el archivo propio del ítem, del bloque o de una sobrescritura; una entrada de `names` con metadatos; una entrada de `names`; `oreDict`; `namespaces` o un prefijo `*` final; y `default`.

`bonuses` es una lista de entradas que suman cada una `add` al límite mientras se cumple una condición. `add` es un número, obligatorio, y puede ser negativo. `advancement` (`namespace:path`) se cumple una vez que el jugador lo ha conseguido, y `worn` (una lista de nombres de ítem) se cumple mientras se lleve uno de ellos en una ranura de armadura, de mano secundaria o de Baubles, y acepta las mismas formas que `names` en `items`: `namespace:name:meta`, `namespace:name:*`, un `*` final y `#oreName` para un nombre del diccionario de minerales. Una entrada que define `advancement` y `worn` cuenta cuando se cumple cualquiera de los dos. `data` (comprobaciones de datos sincronizados, escritas como el `data` de una puerta de aparición) y las claves de condición `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast` y `dietCount` (como en un bloqueo de receta) también deben cumplirse, y una entrada que solo define estas cuenta mientras se cumplan. Una entrada sin ninguna de estas condiciones se omite, y el registro lo indica. Un `advancement` que ningún pack define se nombra en el log al arrancar el servidor y tras un refield, y ese bonus nunca se aplica.

`tiers` es una lista de escalones, ordenada por `above`, que es un múltiplo de `limit` (`0.75` significa el 75 por ciento). Se aplica el escalón más alto alcanzado, y los escalones no se acumulan. Cada escalón toma `above` (un número mayor que 0, obligatorio), `speed` (de -1 a 0, por defecto `0`, el cambio de velocidad de movimiento, así que `-0.25` es un 25 por ciento más lento), `sprint` (booleano, por defecto `true`, `false` impide correr), `jump` (booleano, por defecto `true`, `false` impide saltar), `exhaustion` (un número desde 0, por defecto `0`, agotamiento de hambre extra por segundo), `effects` (una lista de los mismos objetos que toman los efectos de comida, mantenida mientras el jugador esté en el escalón y renovada cada 2 segundos, con las partículas ocultas) `color` (un color hexadecimal como `FF8800`, por defecto `FFFFFF`, el color de la barra de peso mientras el jugador está en el escalón), y `message` (texto o una clave de idioma, que se muestra en la barra de acción al entrar el jugador en el escalón).

Lo que ve el jugador: con `tooltip` en `true`, la descripción de un ítem termina en una línea gris con su peso, más el peso de toda la pila cuando hay más de una, y un contenedor llevado añade una línea con el peso de su contenido. `hud` admite `show` (`never`, `tiers` o `always`, por defecto `tiers`, que muestra la barra solo cuando se alcanza el primer escalón) e `inventory` (booleano, por defecto `true`, una línea con el total y el límite bajo la ventana del inventario). `anchor` elige dónde se sitúa la barra: `hotbar` (por defecto, a la derecha de la barra rápida), `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom` o `bottom_right`. `x` e `y` (números enteros, por defecto `0`) la mueven en píxeles de GUI, `x` a la derecha e `y` hacia abajo; nada se limita, así que una barra movida fuera de la pantalla no se ve. Se llena en `limit` por `hardLimit` (en `limit` si no hay `hardLimit`) y toma el `color` del escalón actual. Nada de esto se dibuja mientras la opción de configuración `vanillaClients` esté en `true`. `actionBar` (booleano, por defecto `false`) es la única clave de `hud` que ven los clientes vanilla: con `true`, el servidor pone una línea en la barra de acción cada vez que cambia el escalón del jugador, como `Steve carries 62.500 of 50.000, tier 2, speed 0.0750`, que es la línea que imprime `/rdplserver weight`.

`hardLimit` rechaza los ítems que llevarían al jugador por encima de `limit` multiplicado por `hardLimit`. Con `pickup` o `both`, el jugador recoge de una pila tirada solo lo que cabe, el resto queda en el suelo y la barra de acción indica que es demasiado pesado. Con `take` o `both`, un clic que llevaría al jugador por encima del tope se rechaza y nada se mueve: sacar algo de un cofre u otro contenedor, de la salida de una mesa de crafteo o de un horno, o de un contenedor llevado abierto (en proporción a `containerFactor`, así que nunca con `1`). Un clic izquierdo o un shift-clic pesa la pila entera, un clic derecho la mitad redondeada hacia arriba, y la barra de acción indica que es demasiado pesado. No comprobado: un shift-clic en la salida de una mesa de crafteo pesa solo la primera fabricación, y un slot de otro mod que sobrescribe `canTakeStack` sin llamar al original, como el `SlotItemHandler` de Forge que usan muchos bloques de almacenamiento modificados, o un slot de Baubles. `stackBudget` fija el tamaño máximo de pila de cada ítem en `stackBudget` dividido entre su peso, redondeado hacia abajo, nunca por debajo de `stackBudgetMin` ni por encima del tamaño máximo propio del ítem. Un ítem con varios pesos según sus metadatos usa el más pesado; los ítems con durabilidad, los que ya apilan de uno en uno y los que pesan 0 conservan su tamaño máximo de pila. Entonces `/give` y otros comandos rechazan una cantidad por encima del nuevo tamaño máximo de pila.

Cuenta como llevado: el inventario principal y la barra rápida, la mano secundaria, la pila del cursor, las ranuras de armadura y de Baubles (por `wornFactor`), un bloque llevado con la función de transporte de RDPL, y los contenedores llevados según permita `countContents`. Un cofre abierto, el cofre de ender y los ítems en el suelo no cuentan. `countContents` admite `none` (solo el ítem contenedor), `rdpl` (bolsas y contenedores de RDPL) o `all` (también cualquier otro ítem llevado que tenga ítems, como una caja shulker o la mochila de otro mod, mediante un manejador de ítems o un `BlockEntityTag` con una lista `Items`, anidado hasta 3 niveles de profundidad). `containerFactor` fija la proporción del contenido de un contenedor que cuenta.

Los valores se guardan en milésimas. El total se actualiza al recoger, tirar, fabricar, fundir, usar, colocar, abrir y cerrar un contenedor, al entrar, al reaparecer, al cambiar de dimensión y con los logros, y además se comprueba cada medio segundo. Un valor incorrecto registra un error con el nombre del archivo y se ignora. Los operadores pueden leer el total de un jugador con `/rdplserver weight [player]`. La velocidad es un modificador de atributo y no necesita un mod en el cliente, así que los pesos funcionan con clientes vanilla.

## Recetas de horno y combustibles

*fabricación, botín y comercio*

`<namespace>/furnace/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Añade y elimina recetas de fundición.

```json
{
  "remove": [
    "minecraft:iron_ingot",
    { "input": "minecraft:gold_ore" },
    { "input": "minecraft:iron_ore", "result": "minecraft:iron_ingot" }
  ],
  "add": [
    { "input": "mypack:ruby_ore", "output": "mypack:ruby", "count": 2, "experience": 1.0 }
  ]
}
```

Un archivo puede llevar `requires`, una lista de ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes; si no, el archivo se omite.

Entradas bajo `add`:

| Clave        | Obligatorio | Valor          | Por defecto | Qué hace                                                                                                                       |
| ------------ | ----------- | -------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `input`      | sí          | nombre de ítem | ninguno     | Lo que entra. Un nombre que empieza por `#` es un nombre del diccionario de minerales y añade una receta por cada ítem bajo él |
| `output`     | sí          | nombre de ítem | ninguno     | Lo que sale                                                                                                                    |
| `count`      | no          | entero         | `1`         | Cuántos salen                                                                                                                  |
| `experience` | no          | número         | `0.0`       | Experiencia por fundición. El mineral de hierro da 0.7                                                                         |

Una adición cuya entrada ya funde algo se ignora, y el registro nombra en qué se funde ahora esa entrada; elimina esa receta en el mismo archivo para sustituirla.

Las entradas bajo `remove` son o bien un nombre de ítem sin más, que elimina toda receta que lo produce, o bien un objeto que nombra `input`, `result`, o ambos para acotar. Un `input` que empieza por `#` es un nombre del diccionario de minerales y elimina las recetas de todos los ítems bajo él. Una eliminación que no nombra ninguno se omite, y el registro lo indica.

`<namespace>/fuels/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

```json
{
  "fuels": [
    { "item": "mypack:ruby_coal", "burnTime": 2400 },
    { "oreDict": "gemRuby", "burnTime": 800 }
  ]
}
```

| Clave      | Obligatorio    | Valor                               | Por defecto | Qué hace                             |
| ---------- | -------------- | ----------------------------------- | ----------- | ------------------------------------ |
| `item`     | una de las dos | nombre de ítem                      | ninguno     | El ítem que arde                     |
| `oreDict`  | una de las dos | nombre del diccionario de minerales | ninguno     | Todo lo que hay bajo ese nombre arde |
| `burnTime` | sí             | entero, ticks                       | `0`         | El carbón es 1600, una tabla 300     |

## Eliminación de recetas

*fabricación, botín y comercio*

`<namespace>/recipe_removals/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Elimina recetas de fabricación. Una receta desaparece cuando coincide con cualquiera de estos selectores o, con `match` en `all`, cuando cumple todas las claves que lista el archivo.

```json
{
  "names": ["minecraft:bow", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "inputs": ["minecraft:string", "#plankWood"],
  "regex": ["^minecraft:.*_slab$"],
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

Un nombre de ítem en `inputs` también puede ser `@tab:` seguido de la etiqueta de una pestaña creativa, que representa a todos los ítems de esa pestaña (`outputs` no lo admite). Esta elimina toda receta que usa un ítem de bloques de construcción:

```json
{
  "inputs": ["@tab:buildingBlocks"]
}
```

| Clave             | Obligatorio | Valor                    | Por defecto | Qué hace                                                                                                                                                                                                                                                                                              |
| ----------------- | ----------- | ------------------------ | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | no          | lista de cadenas         | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                                  |
| `includeScripted` | no          | booleano                 | `false`     | `true`: este archivo también elimina las recetas a salvo que se nombran abajo; `false`: se quedan                                                                                                                                                                                                     |
| `names`           | no          | lista                    | ninguno     | Nombres de recetas a eliminar. Un `*` final coincide con todos los nombres que empiezan por ese texto                                                                                                                                                                                                 |
| `namespaces`      | no          | lista                    | ninguno     | Todas las recetas de estos espacios de nombres                                                                                                                                                                                                                                                        |
| `outputs`         | no          | lista de nombres de ítem | ninguno     | Todas las recetas que fabrican alguno de estos ítems. Un nombre que empieza por `#` es un nombre del diccionario de minerales y coincide con cada receta cuyo resultado está en él                                                                                                                    |
| `inputs`          | no          | lista de nombres de ítem | ninguno     | Todas las recetas con un ingrediente en el que encaja alguno de estos ítems. Un nombre que empieza por `#` es un nombre del diccionario de minerales                                                                                                                                                  |
| `regex`           | no          | lista de cadenas         | ninguno     | Una expresión regular de Java que coincide con cualquier parte del nombre de la receta (se busca, no es coincidencia completa; ánclala con `^` y `$`), como `minecraft:oak_.*`                                                                                                                        |
| `types`           | no          | lista                    | ninguno     | En 1.12.2 nombra tipos de receta: `minecraft:crafting` (con forma y sin forma), `minecraft:smelting`, un id de puente como `ie:crusher`, o un patrón como `ie:*`. Con `match` en `any`, selecciona tipos completos; con `all`, restringe las demás claves a los tipos listados                        |
| `paths`           | no          | lista                    | ninguno     | No disponible en 1.12.2, que lee los ingredientes del objeto de receta. El registro lo indica una vez por archivo y la clave se ignora                                                                                                                                                                |
| `groups`          | no          | lista de cadenas         | ninguno     | Cada receta cuyo `group` es uno de estos valores                                                                                                                                                                                                                                                      |
| `match`           | no          | `any` o `all`            | `any`       | `any`: una receta se selecciona cuando coincide cualquier clave listada. `all`: solo cuando coinciden todas las claves listadas; dentro de una misma clave basta con cualquiera de sus valores. Cualquier otro valor registra una línea y no selecciona nada. Cada archivo mantiene su propio `match` |

Un selector que solo tiene `types` funciona en `recipe_removals`, en el ámbito de un intercambio, en las reescrituras de recetas y en las descripciones emergentes de los bloqueos de recetas. Un pack que antes listaba `types` en 1.12.2 la tenía ignorada; ahora selecciona tipos completos con `any` y restringe con `all`. En un puente de máquina, un texto de entrada o de salida sin `:` es el nombre de un fluido, y `gas:<name>` nombra un gas de Mekanism. Un bloque en una receta, como la entrada de la Margarita pura, coincide como su ítem o por el nombre del fluido cuando es un fluido como el agua. Un selector que nombra un id de puente en `types` también elimina las recetas de máquina de ese puente, y el resumen las cuenta aparte de las recetas de fabricación.

Las recetas que registró otro mod después del propio, y las de CraftTweaker, KubeJS y GroovyScript, quedan a salvo de la eliminación y del bloqueo de recetas. Un archivo con `includeScripted` en `true` las elimina también; el bloqueo de recetas sigue dejándolas a salvo. Una receta que el selector no puede leer, como la de otro mod que falla al leerse, se omite con una línea en el registro y no se selecciona.

## Intercambio de recetas

*fabricación, botín y comercio*

`<namespace>/recipe_swaps/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Sustituye un ítem por otro en las recetas de fabricación y de horno, sin reescribir cada receta a mano.

```json
{
  "requires": ["thermalfoundation"],
  "swaps": [
    {
      "from": { "names": ["minecraft:cobblestone", "thermalfoundation:material:128"], "oreDict": ["ingotTin"] },
      "to": "minecraft:iron_ingot"
    },
    {
      "from": { "names": ["minecraft:string"] },
      "to": "thermalfoundation:material:801",
      "output": true,
      "recipes": { "names": ["minecraft:bow", "thermalfoundation:*"], "namespaces": ["tconstruct"], "regex": ["^minecraft:.*_bow$"], "inputs": ["#plankWood"] }
    }
  ]
}
```

Un archivo que fija restos en lugar de intercambios:

```json
{
  "recipes": { "names": ["minecraft:mushroom_stew"] },
  "remainder": [
    { "ingredient": "minecraft:potion", "returns": "minecraft:glass_bottle", "slot": 2 }
  ]
}
```

| Clave       | Obligatorio                                                                                         | Valor               | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------- | --------------------------------------------------------------------------------------------------- | ------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`  | no                                                                                                  | lista de ids de mod | ninguno     | El archivo solo se lee si están cargados todos estos mods                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `swaps`     | sí, salvo que el archivo tenga `remainder`, `transfer`, `template`, `edit`, `script` o `scriptFile` | lista               | ninguno     | Los intercambios, aplicados en orden                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `transfer`  | no                                                                                                  | objeto              | ninguno     | Un archivo con `transfer` y un objeto `recipes` y sin `swaps` hace que las recetas de fabricación nombradas lleven datos de la cuadrícula al resultado, como se describe en Transferencia más abajo                                                                                                                                                                                                                                                                                                                                                                           |
| `remainder` | no                                                                                                  | lista               | ninguno     | Un archivo con `remainder` y un objeto `recipes` y sin `swaps` fija lo que dejan en la cuadrícula las recetas de fabricación nombradas: cada entrada tiene un `ingredient` (nombre de ítem o nombre `#` del diccionario de minerales) y un ítem `returns`, más un `slot` opcional (el índice de la cuadrícula desde 0, como en [Reglas de fabricación](#reglas-de-fabricación); sin él cuenta cada ranura). Cada `ingredient` consumido deja `returns`, en lugar de lo que dejaba antes. `recipes` acepta los selectores de [Eliminación de recetas](#eliminación-de-recetas) |

Entradas bajo `swaps`:

| Clave      | Obligatorio | Valor          | Por defecto | Qué hace                                                                                                                                                                                                                                                                       |
| ---------- | ----------- | -------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `from`     | sí          | objeto         | ninguno     | Lo que se sustituye: `names` (con un valor de metadatos como tercera parte, `:*` para todos, o un `*` final), `namespaces` y `oreDict`, las claves de [Bloques e ítems desactivados](#bloques-e-ítems-desactivados)                                                            |
| `to`       | sí          | nombre de ítem | ninguno     | Lo que ocupa su lugar, con un valor de metadatos opcional como `thermalfoundation:material:128`. Un comodín o un ítem desconocido omite la entrada y el registro lo indica                                                                                                     |
| `output`   | no          | booleano       | `false`     | `true`: también sustituye `from` cuando es lo que produce una receta. La cantidad se mantiene. `false`: las salidas no se tocan                                                                                                                                                |
| `recipes`  | no          | objeto         | cada receta | Limita el intercambio a las recetas de fabricación que elige su selector, con las mismas claves y `match` que [Eliminación de recetas](#eliminación-de-recetas). Una entrada con `recipes` deja en paz las recetas de horno, que no tienen nombre                              |
| `types`    | no          | lista          | ninguno     | No lo lee 1.12.2, que no tiene tipos de receta. La entrada sigue funcionando para las recetas de fabricación y de horno, y el registro dice `A swap in <file> has types, which 1.12.2 does not read, ignoring it`                                                              |
| `except`   | no          | objeto         | ninguno     | Deja fuera las recetas que selecciona: las claves de `recipes` y además `outputs`, los nombres de ítem o nombres con `#` de lo que hace una receta                                                                                                                             |
| `to` + NBT | no          | cadena         | ninguno     | `to` puede llevar NBT tras el nombre, como `mod:sword{Tier:2}`. Una ranura cambiada acepta entonces solo ítems con ese NBT, y un resultado cambiado lo lleva. 1.12.2 deja como están las entradas de horno con él. En 1.21.1 y 26.x cada componente debe coincidir exactamente |
| `paths`    | no          | lista          | ninguno     | No lo lee 1.12.2. La entrada sigue funcionando para las recetas de fabricación y de horno, y el registro dice `A swap in <file> has paths, which 1.12.2 does not read, ignoring it`                                                                                            |

Una ranura que solo admite ítems de `from` pasa a ser `to`. Una ranura que también admite otros ítems los conserva y admite `to` además, pero pierde su vínculo con el diccionario de minerales, así que un ítem añadido a ese nombre más tarde no entra allí. Un ítem oculto en las pestañas creativas también sale de una ranura así.

En 1.12.2 un `to` que empieza por `#` es un nombre del diccionario de minerales, así que una ranura cambiada acepta cualquier objeto bajo él. Deja como están las entradas de horno, y `output` se registra y se ignora con él. 1.12.2 llega solo a las recetas de fabricación y de horno. No hay tipos de receta, así que nada fuera de ellas se reescribe.

Un `to` que coincide con su propio `from` se conserva: los demás ítems de `from` se reemplazan, y una ranura que solo contiene `to` queda como está. Una entrada de horno no se intercambia cuando `to` ya es la entrada de otra receta, y el registro nombra esa receta.

El intercambio se aplica cuando termina la carga, después de que la eliminación y el bloqueo de recetas hayan elegido sus recetas, así que estas siguen juzgando una receta por lo que fabricaba antes del intercambio. [Bloques e ítems desactivados](#bloques-e-ítems-desactivados) y [bloqueos de recetas](#bloqueos-de-recetas) ven la receta ya intercambiada.

Se reescriben las recetas de fabricación de los tipos con y sin forma de vanilla y de Forge, y también la de horno. Una receta de otro mod con su propio tipo que nombre un ítem sustituido se deja como está, y el registro nombra su tipo una vez con un ejemplo de receta. El registro lo resume: `Replaced N ingredient(s) and N result(s) in N crafting and N furnace recipe(s)`, y `Left N recipe(s) of N type(s) alone` cuando queda alguna.

Los intercambios también reescriben las recetas de máquina de un puente ([Recetas de máquina](#recetas-de-máquina)). Un intercambio con alcance, uno con `recipes`, llega a un puente solo cuando su `recipes.types` lista ese id de puente, y un intercambio sin alcance llega a todos los puentes. Los nombres de mineral se dejan como están y se registran: una entrada que nombra uno se omite, y el registro dice `Left <n> entry(ies) of bridge <id> alone, they name a replaced item where RDPL cannot rewrite it`. Los fluidos y los gases nunca se reescriben y no se registran. El resumen cuenta lo cambiado como `Replaced <n> item(s) in <n> entry(ies) of bridge <id>`.

Transferencia: un archivo que hace que el resultado conserve los datos de un ingrediente y tome partes de otro:

```json
{
  "recipes": { "names": ["mypack:enchant_armor"] },
  "transfer": { "from": "armor", "take": ["enchantments"], "source": "book" }
}
```

| Clave    | Obligatorio | Valor                                     | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                               |
| -------- | ----------- | ----------------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `from`   | sí          | `armor`, `tool`, `weapon`, ítem o `#mena` | ninguno     | El ingrediente cuyos datos conserva el resultado enteros, incluido el daño. `armor`, `tool` y `weapon` coinciden por la clase de ítem; un nombre de ítem o un nombre `#` del diccionario de minerales coincide con ese                                                                                                                 |
| `source` | sí          | `book`, ítem o `#mena`                    | ninguno     | El ingrediente del que salen las partes de `take`. `book` es un libro encantado, cuyos encantamientos guardados cuentan como sus encantamientos                                                                                                                                                                                        |
| `take`   | sí          | lista                                     | ninguno     | Las partes que se toman de `source`: `enchantments` se unen al resultado, ganando el nivel más alto, y un encantamiento que el resultado no admite o que choca con uno que ya tiene se omite, como en un yunque; `name` pone el nombre personalizado; `damage` pone el daño; `nbt` une el resto de la etiqueta, sin los encantamientos |

La primera entrada coincidente de la cuadrícula se usa para cada una, y las dos deben estar en ranuras distintas. La receta se envuelve, así que la vista previa de la ranura de resultado, un clic normal y un clic con mayúsculas dan el mismo resultado, y un cliente de vanilla lo ve por la actualización de la ranura. El registro lo resume: `Gave N crafting recipe(s) a transfer`.

Reescrituras de recetas: un archivo en `recipe_swaps` que tiene `template`, `edit`, `script` o cualquier combinación de ellos, y no necesita `swaps`, cambia las recetas por su JSON. Cubre las recetas que nombran su límite `recipes` y su lista `types`, y cuando se dan los dos, una receta tiene que coincidir con ambos. En 1.12.2 una reescritura llega a las recetas de fabricación que vienen de un archivo de recetas: las de vanilla, los archivos `assets/<mod>/recipes` de un mod y la carpeta `recipes` propia del paquete. El JSON es el de recetas de 1.12.2, así que un resultado es `result.item`, `result.data` y `result.count`, y una ranura de diccionario de minerales es `{ "type": "forge:ore_dict", "ore": "ingotIron" }`. Un objeto con subtipos, como el tinte, necesita `data` en cada objeto que escribe una plantilla, como `"data": 0`; sin él, la reescritura no se parsea y la receta queda sin cambios.

Edición: un archivo que duplica la cantidad del resultado de cada receta de tablones y fija su grupo.

```json
{
  "types": ["minecraft:crafting_shaped", "minecraft:crafting_shapeless"],
  "recipes": { "namespaces": ["minecraft"], "regex": ["_planks$"] },
  "edit": [
    { "op": "multiply", "path": "result.count", "by": 2 },
    { "op": "set", "path": "group", "value": "boards" }
  ]
}
```

Plantilla: un archivo que sustituye cada receta nombrada por una receta sin forma que conserva su cantidad de resultado.

```json
{
  "recipes": { "names": ["mypack:iron_rod"] },
  "template": {
    "type": "minecraft:crafting_shapeless",
    "ingredients": [{ "item": "{result.item}" }],
    "result": { "item": "mypack:rod_bundle", "count": "{result.count}" }
  }
}
```

Script: un archivo que hace que cada receta de palo nombrada dé 8.

```json
{
  "recipes": { "names": ["minecraft:stick"] },
  "script": "(function (text) { var recipe = JSON.parse(text); recipe.result.count = 8; return recipe; })"
}
```

| Clave        | Obligatorio             | Valor         | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------ | ----------------------- | ------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no                      | lista de mods | ninguno     | El archivo solo se lee cuando están cargados todos estos mods                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `recipes`    | uno de este y `types`   | objeto        | ninguno     | Qué recetas, con las mismas claves y `match` que [Eliminación de recetas](#eliminación-de-recetas): `names` (un `*` final coincide con cada nombre que empieza por ese texto), `namespaces`, `regex`, una lista de expresiones que se prueban contra el id de la receta, como `minecraft:iron_ingot`, donde cuenta una coincidencia en cualquier parte, y también `outputs`, `inputs`, `groups` y `types`. En 1.12.2, `inputs`, `outputs` y `groups` leen la receta registrada, y `types` funciona como en [Eliminación de recetas](#eliminación-de-recetas). Una `regex` no válida se registra y el archivo se omite     |
| `types`      | uno de este y `recipes` | lista         | ninguno     | La cadena `type` del JSON de la receta, con un `*` final para un prefijo, como en el `types` de un intercambio. Un tipo escrito sin namespace, como hace vanilla, cuenta bajo el namespace de la receta, así que `crafting_shaped` en un archivo de vanilla es `minecraft:crafting_shaped`                                                                                                                                                                                                                                                                                                                                |
| `template`   | no                      | objeto        | ninguno     | La receta pasa a ser este objeto. En cada cadena, `{path}` se sustituye por lo que la receta antigua tiene en esa ruta con puntos, como `{result.item}` o `{ingredients.0.item}`. Una cadena que es solo un marcador toma el valor tal cual, sea un número, texto, objeto o lista. Un marcador dentro de un texto más largo necesita un solo valor; si no, la receta se deja como está y el log dice por qué. Una ruta que la receta antigua no tiene deja la receta como está. Una plantilla que no es un objeto se registra y se ignora. Las condiciones de la receta se conservan cuando la plantilla no tiene ninguna |
| `edit`       | no                      | lista         | ninguno     | Cambios que se hacen a la receta, en orden. Véase abajo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `script`     | no                      | texto         | ninguno     | JavaScript que cambia cada receta coincidente, véase abajo. No se usa junto con `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `scriptFile` | no                      | ruta          | ninguno     | Lo mismo, como ruta bajo `scripts/` en el mismo namespace, que acaba en `.js`, véase [Scripting](09-control-1.md#scripts)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

| Clave de `edit` | Obligatorio            | Valor           | Por defecto | Qué hace                                                                                                                                                                                                                            |
| --------------- | ---------------------- | --------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `op`            | sí                     | texto           | ninguno     | `set` pone `value` en `path`, añadiéndolo si falta, siempre que exista la parte de encima. `replace` pone `value` en `path` y necesita que la ruta exista. `multiply` multiplica el número en `path` por `by`                       |
| `path`          | sí                     | ruta con puntos | ninguno     | Dónde está en el JSON de la receta, como `cookingtime`, `result.count` o `ingredients.0.item`. Una ruta con una parte vacía se registra y la edición se omite                                                                       |
| `value`         | para `set` y `replace` | cualquier JSON  | ninguno     | Qué poner ahí. Un `value` que falta se registra y la edición se omite                                                                                                                                                               |
| `by`            | para `multiply`        | número          | ninguno     | El factor. Un `by` que falta o no es numérico se registra y la edición se omite                                                                                                                                                     |
| `round`         | no                     | texto           | `nearest`   | Para `multiply` sobre un número entero: `nearest`, `down` o `up`. Un número positivo nunca se redondea a 0, pasa a 1. Un número escrito con punto decimal sigue siendo decimal. Cualquier otro valor se registra y se usa `nearest` |

Un script de reescritura se ejecuta una vez por cada receta coincidente, después de la lista `edit` y de `template` del archivo. El script tiene que evaluarse como una función, así que ponla entre paréntesis como en el ejemplo. La función recibe el JSON de la receta como texto, nada más, y devuelve texto JSON o un objeto, que pasa a ser la receta. Una receta se queda como estaba antes del script cuando la función devuelve null o nada, devuelve algo que no es un objeto JSON, devuelve una receta que no se interpreta, o falla. Un script que falla o tarda más de 50 ms no se vuelve a llamar hasta la siguiente recarga, así que las demás recetas de ese archivo se quedan como estaban. El log dice cada caso una vez por archivo y por recarga: `The script of recipe rewrite file <file> <why> (first seen on <recipe>), keeping each such recipe as it was before the script`, siendo `<why>` `failed: <message>`, `returned null`, `returned text that is not JSON`, `returned JSON that is not an object` o `returned a recipe that does not parse`. Un archivo con `script` y `scriptFile` a la vez se registra como `Recipe rewrite file <file> has more than one of script and scriptFile, ignoring both`; sus `edit` y `template` siguen aplicándose.

Una edición que no puede aplicarse, porque falta la ruta para `replace` o `multiply` o el número no es un número, deja esa receta como está, y el log dice cuál. Una receta cuya forma reescrita no se interpreta se queda como estaba, y el log dice `Left <recipe> alone, its rewritten form from <file> does not parse`. Una edición con un `op` distinto de esos tres, o sin `path`, se registra y se omite. El log resume con `Edited N recipe(s) and rewrote N recipe(s) from a template`. Un archivo en `recipe_swaps` que no tiene `swaps`, `template`, `edit`, `remainder` ni `transfer` se registra como sin array de intercambios. Poner `swaps` en `false` en la configuración `recipes` desactiva las reescrituras junto con los intercambios. Una receta que ningún archivo de recetas hizo, como una que un mod registra desde código, la receta de un mod de scripts o una de las recetas especiales de vanilla (teñido de armaduras, fuegos artificiales, copia de mapas y libros, estandartes, decoración de escudos, flechas con poción, reparación, teñido de cajas de shulker), se deja como está, y el log dice `Left <recipe> alone, no recipe file made it` por cada una que nombrara un límite `recipes`. Las reescrituras se ejecutan antes de los intercambios y de las eliminaciones cuando se registran las recetas, y cada archivo de reescritura se ejecuta una vez al arrancar, así que `before_swaps` no se lee.

## Recetas de máquina

*fabricación, botín y comercio*

Un puente de receta indica a RDPL cómo llegar a la lista de recetas de la máquina de otro mod. Es un archivo JSON en `<namespace>/recipe_bridges/`: RDPL lee la lista y llama por reflexión al método de añadir del mod. Un archivo `machine_recipes` añade y quita entradas a través de un puente, nombrado por su id.

`<namespace>/machine_recipes/*.json`

El nombre del archivo lo eliges tú; solo se lee la carpeta, y varios archivos se suman. Las entradas van a la lista propia de la máquina, así que así cambia un pack las recetas de máquina de un mod, como la trituradora de Immersive Engineering.

```json
{
  "bridge": "ie:crusher",
  "remove": [
    { "input": "minecraft:iron_ore" }
  ],
  "add": [
    { "output": "mypack:ruby_dust", "input": "mypack:ruby_ore", "energy": 6400 }
  ]
}
```

| Clave      | Obligatorio | Valor            | Por defecto | Qué hace                                                                                                                                                                                           |
| ---------- | ----------- | ---------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bridge`   | sí          | id de puente     | ninguno     | El id del puente de receta, como `ie:crusher`. Un archivo sin uno se registra y se ignora                                                                                                          |
| `add`      | no          | lista de objetos | ninguno     | Una receta por objeto. Cada clave es el nombre de un argumento de la llamada `add` del puente, como `output`, `input` y `energy` para `ie:crusher`. Un argumento opcional puede omitirse           |
| `remove`   | no          | lista de objetos | ninguno     | Entradas que se quitan de la lista de la máquina. Cada objeto nombra `input`, `output`, o ambos, o es `{ "all": true }`, que vacía la lista. Un objeto sin ninguno de estos se registra y se omite |
| `requires` | no          | lista de texto   | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                               |

Un `remove` no necesita ningún método del mod: las entradas que coinciden se sacan de la lista. `{ "all": true }` vacía toda la lista antes de los demás `remove` del archivo y antes de cualquier `add`, así que un archivo puede dejar limpia una máquina y añadir solo sus propias recetas. Al recargar se devuelve cada entrada quitada. `{ "all": true }` no funciona en un puente que usa un adaptador, donde se registra y se ignora; los `remove` simples sí funcionan. Un archivo que nombra un puente cuyo mod falta se omite con una línea de información.

```json
{
  "bridge": "mekanism:sawmill",
  "remove": [
    { "all": true }
  ],
  "add": [
    { "input": "minecraft:log", "primary": "minecraft:planks 0*6" }
  ]
}
```

Un puente también es un archivo JSON. Este ejemplo inventado llega a la lista de recetas de un mod de molino:

```json
{
  "id": "mypack:mill",
  "requires": ["mypack"],
  "class": "com.example.mill.MillRecipes",
  "list": { "field": "RECIPES", "input": "input", "output": "output" },
  "add": { "method": "addRecipe", "args": ["output:stack", "input:ingredient", "energy:int?"] }
}
```

| Clave          | Obligatorio   | Valor                     | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| -------------- | ------------- | ------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`           | sí            | texto `mod:name`          | ninguno     | El id que nombran los archivos `machine_recipes`. Dos packs no pueden definir el mismo id; un archivo de pack con el id de un puente incluido en RDPL sustituye al incluido                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `requires`     | no            | lista de texto            | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes. Si no, el puente se omite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `class`        | sí            | nombre de clase           | ninguno     | La clase que tiene el campo de la lista y la llamada de añadir, por su nombre completo. Una clase que falta, o que no puede usarse en este lado, se registra y el puente se omite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `add`          | sí            | objeto                    | ninguno     | La llamada que añade una receta. Tiene `method` (un método de `class`) o `new` (un constructor), exactamente uno, más `args`, la lista de argumentos, y `then`, llamadas que se ejecutan sobre el objeto que devuelve la llamada. Cada llamada de `then` tiene un `method` y sus propios `args`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `list`         | sí            | objeto                    | ninguno     | Dónde están las recetas. `field` es un campo estático de `class`. `get` es un método sin argumentos que se llama sobre ese campo cuando la lista está un paso más allá. `input` y `output` nombran los campos de cada entrada que guardan sus entradas y salidas, como texto o lista de texto. `key` es `input` o `field:<name>` y es la clave de un almacén de tipo mapa, obligatoria con `new`. `by`, `kind` y `sort` se describen debajo de esta tabla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `refresh`      | no            | objeto o lista de objetos | ninguno     | Una llamada con `method` o `new` y `args`, o una lista de llamadas de ese tipo que se ejecutan en orden, que se ejecuta después de que el puente cambie su lista. Un fallo se registra y la siguiente llamada se ejecuta igual. Una llamada puede tener también `each`, descrito debajo de esta tabla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `refresh_with` | no            | objeto                    | ninguno     | Valores para los argumentos de la llamada `refresh`, con los nombres que tiene una entrada de `machine_recipes`. Necesita `refresh`; sin él, la clave se registra y se ignora. `{ "refresh": { "method": "recalculateChances", "args": ["mute:boolean"] }, "refresh_with": { "mute": false } }` es la forma en que un puente da a su llamada de refresco un booleano                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `adapter`      | no            | texto                     | ninguno     | Un adaptador incluido por nombre, que se usa en lugar de `class`, `add`, `list` y `refresh`. Los adaptadores son `enderio_xml` (véase Máquinas de Ender IO más abajo), `thermalexpansion_native` (máquinas de Thermal Expansion), `chisel_native`, `draconicevolution_native` e `industrialforegoing_native` (las tres secciones tras la de Thermal Expansion), y `appliedenergistics2_native` (máquinas de Applied Energistics 2), `ic2classic_native` (máquinas de IndustrialCraft 2 Classic), `extrautils2_native` (máquinas de Extra Utilities 2), `botania_native` (Botania), `astralsorcery_native` (Astral Sorcery), `armorplus_native` (bancos de ArmorPlus), `avaritia_native` (Mesa de Crafteo Extrema de Avaritia), `extendedcrafting_native` (mesas de Extended Crafting y Ender Crafter), `betterwithmods_native` (yunque de Better With Mods), `pyrotech_native` (ajustes de Pyrotech), `quarryplus_native` (Quarry Plus), `advancedmortars_native` (Advanced Mortars), `advancedrocketry_native` (Advanced Rocketry) y `alchemistry_native` (electrolizador de Alchemistry); un nombre desconocido, o uno cuyo mod no está cargado, se registra y el puente se omite |
| `machine`      | con `adapter` | texto                     | ninguno     | La máquina que alimenta el adaptador. Para `enderio_xml` es `alloying`, `sagmilling`, `enchanting` o `slicing`; los demás adaptadores enumeran las suyas en su propia sección                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |

Un mod que guarda una caché de búsqueda junto a su lista de recetas necesita que la caché se reconstruya después de que RDPL edite la lista; si no, una receta quitada sigue funcionando. Una lista `refresh` puede hacerlo. Una llamada con `each` nombra una ruta, escrita como lo es un campo de `list`, que da una colección, y su `method` se ejecuta una vez por cada elemento. Cada argumento de una llamada así es `name:each`, que entrega el propio elemento, y `then` no está permitido en ella. Los puentes de máquinas de IC2 que vienen con RDPL vacían las dos cachés del gestor y vuelven a añadir cada receta que queda:

```json
{
  "refresh": [
    { "method": "macerator.recipeCache#clear" },
    { "method": "macerator.uncacheableRecipes#clear" },
    { "each": "macerator.recipes.values()", "method": "macerator#addToCache", "args": ["recipe:each"] }
  ]
}
```

Cuatro claves de `list` cambian cómo se lee el almacén. Van junto a `field`, y `field`, `input` y `output` de la lista siguen nombrando el almacén y sus entradas.

```json
{
  "id": "mypack:reservoir",
  "requires": ["mypack"],
  "class": "com.example.oil.Reservoirs",
  "list": { "field": "reservoirList", "by": "key", "input": ["name"], "output": ["fluid"] },
  "add": { "method": "addReservoir", "args": ["name:string", "fluid:string", "weight:int"] }
}
```

| Clave     | Valor                                        | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| --------- | -------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `by`      | `key`                                        | El almacén es un mapa cuyas claves son las recetas y cuyos valores son solo un peso o una cantidad. Las entradas se leen, se emparejan y se quitan por clave, y un par quitado se devuelve entero al recargar. Una adición debe ir por `method`, y ese método tiene que poner el par él mismo; `new` sobre un mapa así no está soportado. Un campo que no es un mapa se registra y la clave se ignora                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `entries` | nombre de clase                              | Solo se leen, emparejan y quitan las entradas de esta clase; cualquier otra entrada del almacén se deja intacta. Úsala cuando un mod guarda varios tipos de receta en una misma lista. Una clase que no se encuentra se registra en el log y se leen todas las entradas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `kind`    | `forge_registry`                             | `field` es un registro estático de Forge. RDPL lo desbloquea, registra cada objeto añadido y quita las entradas editando las tablas propias del registro, y luego lo vuelve a bloquear si estaba bloqueado. El objeto añadido necesita un nombre de registro, así que su `add` le pone uno con una llamada `then` a `setRegistryName`. Al recargar se devuelven las entradas quitadas y se descartan las añadidas. El nombre es un texto completo `espacio:nombre`, y un `add` cuyo nombre ya está registrado se registra y se omite. Las variantes que un mod deriva por su cuenta, como las copias de ladrillo y mecánicas de Pyrotech, son `add` separados. Un registro que se guarda con el mundo y se sincroniza con los jugadores conserva las entradas añadidas: cada cliente necesita el mismo pack, y quitar el pack de un mundo existente hace que Forge pregunte por las entradas que faltan. No puede combinarse con `by` |
| `sort`    | ruta, con `-` delante para orden descendente | Una ruta, escrita como en `input` y `output`, hasta un número de cada entrada de un almacén de lista. Tras las adiciones, la lista se ordena por ella, manteniendo el orden de las entradas iguales. Una ruta que no da un número se registra y el orden se deja como está. Al recargar se deshace el orden antes de devolver las demás entradas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

En una ruta de `input` o `output`, un segmento puede dar varios nombres separados por `|`, como `getMatchingStacks|func_193365_a()`. RDPL los prueba en orden sobre la entrada y usa el primero que exista, como campo o como método, lo que permite que un archivo de puente funcione tanto en una copia de desarrollo como en una publicada de un mod. Los `()` al final marcan todo el segmento como llamada a método. Lo mismo vale para el tipo `lookup`, escrito `lookup:<class>.<name>|<name>`, que usa el primer método estático público de ese nombre que toma un texto. No se registra nada salvo que no exista ningún nombre.

Los tipos `pattern` y `map` reciben estructuras JSON. Esta entrada de `machine_recipes` para los puentes incluidos `forestry:carpenter` y `forestry:centrifuge` escribe una cuadrícula con forma y un mapa de salidas a probabilidades:

```json
{
  "bridge": "forestry:carpenter",
  "add": [
    {
      "packagingTime": 50,
      "box": "minecraft:paper",
      "product": "minecraft:book",
      "materials": { "rows": ["PP", "P "], "key": { "P": "#paper" } }
    }
  ]
}
```

```json
{
  "bridge": "forestry:centrifuge",
  "add": [
    {
      "timePerItem": 20,
      "resource": "minecraft:string",
      "products": { "minecraft:wool 0": 0.5, "minecraft:feather": 0.25 }
    }
  ]
}
```

Cada entrada de `args` es `name:kind`, como `output:stack`. Un `?` tras el tipo, como en `energy:int?`, marca un argumento opcional: se deja fuera cuando la entrada de `machine_recipes` no lo nombra. Un argumento opcional escrito como `null` en una entrada de `machine_recipes` pasa `null` a la llamada, para un mod que no admite ningún valor ahí; un argumento de lista no puede tomar `null`. Cuando los constructores de un mod solo aceptan la forma corta o la completa, los argumentos opcionales se dan juntos o no se dan: `chops` y `quantities` de `pyrotech:chopping_block` van los dos o no va ninguno.

| Tipo         | Recibe                                                                                                                                                                                                                                                                                                                                                                                                       | Ejemplo                                                                                                      |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ------------------------------------------------------------------------------------------------------------ |
| `stack`      | Un nombre de ítem, con un metadato y una cantidad opcionales tras un espacio: `4*2` es metadato 4 y cantidad 2. Un nombre del diccionario de minerales, que da el primer ítem bajo él                                                                                                                                                                                                                        | `minecraft:dye 4*2`                                                                                          |
| `ingredient` | Un ítem como en `stack`, un nombre del diccionario de minerales, o varios ítems separados por `\|`, que encajan como un solo ingrediente. Donde el constructor toma el Ingredient de Minecraft, un nombre del diccionario de minerales hace un ingrediente de mineral, y los ítems unidos con `\|` hacen uno que acepta cualquiera de ellos                                                                  | `#ingotIron` o `minecraft:coal\|minecraft:charcoal`                                                          |
| `fluid`      | Un nombre de fluido, con una cantidad opcional en milibaldes tras un espacio. Si se omite, la cantidad es 1000                                                                                                                                                                                                                                                                                               | `water 250`                                                                                                  |
| `int`        | Un número entero                                                                                                                                                                                                                                                                                                                                                                                             | `6400`                                                                                                       |
| `float`      | Un número, con decimales permitidos                                                                                                                                                                                                                                                                                                                                                                          | `0.5`                                                                                                        |
| `block`      | Un nombre de bloque. El argumento es el bloque, no un estado; un metadato se da como un argumento `int` aparte                                                                                                                                                                                                                                                                                               | `minecraft:log`                                                                                              |
| `registry`   | Un nombre buscado en el registro de Forge que contiene la clase, escrito `registry:<class>`; la clase es el tipo de entrada del registro. Un nombre desconocido se registra y la entrada se omite. La receta tiene que añadirse antes, así que un puente que nombra entradas de otro puente debe ordenarse después de él                                                                                     | `"name:registry:<class>"`                                                                                    |
| `crafting`   | Una receta de crafteo vanilla para una cuadrícula de 3 x 3, escrita como objeto en el formato de tabla compartido: `pattern` y `key` para una receta con forma, o `ingredients` para una sin forma, más `output` (`mod:item meta*count`). El argumento es la receta, para un parámetro que toma `IRecipe`                                                                                                    | `{ "pattern": ["XX", "XX"], "key": { "X": "minecraft:cobblestone" }, "output": "minecraft:stonebrick 0*4" }` |
| `string`     | Un texto. Un parámetro que toma un ResourceLocation recibe el texto leído como uno                                                                                                                                                                                                                                                                                                                           | `"metal"`                                                                                                    |
| `boolean`    | `true` o `false`                                                                                                                                                                                                                                                                                                                                                                                             | `true`                                                                                                       |
| `enum`       | El nombre de una constante del tipo enum del parámetro, sin distinguir mayúsculas                                                                                                                                                                                                                                                                                                                            | `"HIGH"`                                                                                                     |
| `list`       | Una lista JSON cuyas entradas toman el tipo tras los dos puntos, escrito como `list:<kind>`                                                                                                                                                                                                                                                                                                                  | `"additives:list:ingredient"`                                                                                |
| `lookup`     | Un texto que se pasa a un método estático público, escrito como `lookup:<class>.<method>`, que recibe un texto. El objeto que devuelve es el argumento. Un resultado `null` se registra y la entrada se omite                                                                                                                                                                                                | `"gas:lookup:<class>.<method>"`                                                                              |
| `pattern`    | Una cuadrícula con forma para un parámetro que toma `Object[]` en la forma de receta con forma de vanilla. Un objeto con `rows`, una lista de textos con una fila de la cuadrícula cada uno, y `key`, un objeto que asigna cada símbolo de un carácter usado en las filas a un `ingredient` (un ítem o un nombre del diccionario de minerales). Un espacio en una fila no necesita clave y es un hueco vacío | `{ "rows": ["II", "I "], "key": { "I": "minecraft:iron_ingot" } }`                                           |
| `map`        | Un objeto JSON o una lista de pares, escrito como `map:<key kind>:<value kind>`. La clave es un tipo simple como `stack`; el valor puede ser cualquier tipo, así que `map:stack:float` asigna ítems a números. Como objeto, las claves son los textos de clave; como lista de pares, cada entrada es `[key, value]`                                                                                          | `"products:map:stack:float"` con `{ "minecraft:string": 0.5 }` o `[["minecraft:string", 0.5]]`               |
| `entity`     | Un id de entidad, que se convierte en la clase de la entidad. Un id desconocido se registra y la entrada se omite. El parámetro tiene que aceptar una clase                                                                                                                                                                                                                                                  | `minecraft:zombie`                                                                                           |
| `object`     | Escrito como objeto, no como texto: `name`, `kind` con el valor `object`, `class` y `args`. El argumento lo construye el constructor de `class` con sus propios `args`, y puede ponerse `optional`                                                                                                                                                                                                           | `{ "name": "left", "kind": "object", "class": "<class>", "args": [] }`                                       |
| `objects`    | Escrito como objeto, igual que `object`, con `kind` con el valor `objects`. El valor `machine_recipes` es una lista JSON de objetos, y cada uno lo construye el constructor de `class` con los `args`. El argumento es una lista cuando la llamada recibe un List, y un array de esa clase cuando la recibe como varargs; si encajan las dos, se elige la de List                                            | `{ "name": "outputs", "kind": "objects", "class": "<class>", "args": ["name:string", "amount:int"] }`        |

Los puentes de Mekanism que trae RDPL usan `lookup` para sus argumentos de gas y de tipo de infusión.

### Máquinas de Ender IO

Ender IO lee sus recetas de XML, así que sus puentes incluidos usan el adaptador `enderio_xml` en lugar de `class`, `add` y `list`. RDPL escribe cada entrada de `add` como XML de receta de Ender IO y la entrega al cargador propio de Ender IO, y toma una entrada `remove` de la lista activa de la máquina.

```json
{
  "bridge": "enderio:alloysmelter",
  "remove": [
    { "output": "enderio:item_alloy_ingot 3" }
  ],
  "add": [
    { "input": ["minecraft:iron_ingot", "#dustRedstone"], "output": "mypack:red_iron", "energy": 3000, "exp": 0.2 }
  ]
}
```

| Puente                 | Máquina        | Claves de entrada                                                                                                                                                                                                                                |
| ---------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `enderio:alloysmelter` | Alloy Smelter  | `input`, de uno a tres ítems; `output`, un ítem; `energy` mayor que 0; `exp` de 0 a 1, por defecto 0                                                                                                                                             |
| `enderio:sagmill`      | SAG Mill       | `input`, un ítem; `output`, uno o más ítems; `energy` mayor que 0; `chance`, un número de 0 a 1, o una lista de ellos, uno por salida en orden, por defecto 1; `bonus`, `none`, `multiply_output` o `chance_only`, por defecto `multiply_output` |
| `enderio:enchanter`    | Enchanter      | `input`, un ítem; `enchantment`, un id de encantamiento; `cost` mayor que 0, por defecto 1                                                                                                                                                       |
| `enderio:slicensplice` | Slice'n'Splice | `input`, seis ítems; `output`, un ítem; `energy` mayor que 0                                                                                                                                                                                     |

Un ítem se escribe como en `stack`, o como un nombre del diccionario de minerales que empieza por `#`. Una entrada con una cantidad incorrecta, un ítem o encantamiento desconocido, o un nombre de mineral sin ítems se registra y se omite antes de que Ender IO la vea, ya que Ender IO detiene el juego ante una receta que no puede leer tan tarde. El Enchanter indexa sus recetas por la entrada, así que una receta añadida cuya entrada ya usa una receta de Ender IO reemplaza a esa; al recargar, vuelve.

### Máquinas de Thermal Expansion

Los puentes de Thermal Expansion solo se cargan si Thermal Expansion está instalado. Sus entradas `add` usan como claves los argumentos del método de receta propio de la máquina, y una entrada `remove` saca una receta del mapa vivo de la máquina.

```json
{
  "bridge": "thermalexpansion:pulverizer",
  "remove": [
    { "input": "minecraft:cobblestone", "output": "minecraft:gravel" }
  ],
  "add": [
    { "energy": 4000, "input": "minecraft:iron_ore", "output": "mypack:iron_dust", "secondary": "minecraft:gravel", "chance": 10 }
  ]
}
```

| Puente                                | Máquina                      | Claves de entrada                                                                                                                                                                                   |
| ------------------------------------- | ---------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `thermalexpansion:pulverizer`         | Pulverizer                   | `energy`, entero; `input`, un ítem; `output`, un ítem; `secondary`, un ítem, opcional; `chance`, entero, opcional                                                                                   |
| `thermalexpansion:sawmill`            | Sawmill                      | `energy`, entero; `input`, un ítem; `output`, un ítem; `secondary`, un ítem, opcional; `chance`, entero, opcional                                                                                   |
| `thermalexpansion:furnace`            | Redstone Furnace             | `energy`, entero; `input`, un ítem; `output`, un ítem                                                                                                                                               |
| `thermalexpansion:furnace_pyrolysis`  | Pyrolyzer                    | `energy`, entero; `input`, un ítem; `output`, un ítem; `creosote`, entero                                                                                                                           |
| `thermalexpansion:charger`            | Charger                      | `energy`, entero; `input`, un ítem; `output`, un ítem                                                                                                                                               |
| `thermalexpansion:smelter`            | Induction Smelter            | `energy`, entero; `primaryInput`, un ítem; `secondaryInput`, un ítem; `primaryOutput`, un ítem; `secondaryOutput`, un ítem, opcional; `secondaryChance`, entero, opcional                           |
| `thermalexpansion:insolator`          | Phytogenic Insolator         | `energy`, entero; `primary`, un ítem; `secondary`, un ítem; `output`, un ítem; `water`, entero, opcional; `byproduct`, un ítem, opcional; `chance`, entero, opcional; `type`, enumeración, opcional |
| `thermalexpansion:crucible`           | Magma Crucible               | `energy`, entero; `input`, un ítem; `output`, un fluido                                                                                                                                             |
| `thermalexpansion:brewer`             | Alchemical Imbuer            | `energy`, entero; `input`, un ítem; `inputFluid`, un fluido; `outputFluid`, un fluido                                                                                                               |
| `thermalexpansion:compactor_plate`    | Compactor (plate)            | `energy`, entero; `input`, un ítem; `output`, un ítem; `mode`, enumeración                                                                                                                          |
| `thermalexpansion:compactor_coin`     | Compactor (coin)             | `energy`, entero; `input`, un ítem; `output`, un ítem; `mode`, enumeración                                                                                                                          |
| `thermalexpansion:compactor_gear`     | Compactor (gear)             | `energy`, entero; `input`, un ítem; `output`, un ítem; `mode`, enumeración                                                                                                                          |
| `thermalexpansion:transposer_fill`    | Fluid Transposer (fill)      | `energy`, entero; `input`, un ítem; `output`, un ítem; `fluid`, un fluido; `reversible`, booleano                                                                                                   |
| `thermalexpansion:transposer_extract` | Fluid Transposer (extract)   | `energy`, entero; `input`, un ítem; `output`, un ítem; `fluid`, un fluido; `chance`, entero; `reversible`, booleano                                                                                 |
| `thermalexpansion:centrifuge`         | Centrifuge                   | `energy`, entero; `input`, un ítem; `output`, una lista de ítems; `chance`, una lista de enteros, opcional; `fluid`, un fluido                                                                      |
| `thermalexpansion:centrifuge_mobs`    | Centrifuge (mobs)            | `energy`, entero; `input`, un ítem; `output`, una lista de ítems; `chance`, una lista de enteros; `fluid`, un fluido                                                                                |
| `thermalexpansion:refinery`           | Fractionating Still          | `energy`, entero; `input`, un fluido; `output`, un fluido; `item`, un ítem, opcional; `chance`, entero, opcional                                                                                    |
| `thermalexpansion:refinery_potion`    | Fractionating Still (potion) | `energy`, entero; `input`, un fluido; `output`, un fluido                                                                                                                                           |
| `thermalexpansion:enchanter`          | Arcane Ensorcellator         | `energy`, entero; `primaryInput`, un ítem; `secondaryInput`, un ítem; `output`, un ítem; `experience`, entero; `type`, enumeración                                                                  |
| `thermalexpansion:factorizer`         | Pneumatic Servo              | `input`, un ítem; `output`, un ítem; `reverse`, booleano                                                                                                                                            |
| `thermalexpansion:factorizer_reverse` | Pneumatic Servo (reverse)    | `input`, un ítem; `output`, un ítem; `reverse`, booleano                                                                                                                                            |
| `thermalexpansion:reactant`           | Reactant Dynamo              | `reactant`, un ítem; `fluid`, un fluido; `energy`, entero                                                                                                                                           |
| `thermalexpansion:reactant_elemental` | Reactant Dynamo (elemental)  | `reactant`, un ítem; `fluid`, un fluido; `energy`, entero                                                                                                                                           |

Una entrada `remove` se empareja por `input` y `output`, y los puentes Reactant la emparejan solo por `input` (`reactant`). Las claves marcadas como opcionales pueden omitirse; todas las demás son obligatorias.

El adaptador `thermalexpansion_native` llega a una máquina de Thermal Expansion por su nombre y no por una clase, así que el puente nombra una `machine` en lugar de `class`, `add` y `list`. El puente del Magmatic Dynamo fija `"id": "thermalexpansion:magmatic"`, `"requires": ["thermalexpansion"]`, `"adapter": "thermalexpansion_native"` y `"machine": "magmatic"`; su archivo machine_recipes queda así.

```json
{
  "bridge": "thermalexpansion:magmatic",
  "remove": [
    { "input": "lava" }
  ],
  "add": [
    { "input": "creosote", "energy": 120000 }
  ]
}
```

| Máquina                | Qué contiene                                                            | Claves de `add`                                                 |
| ---------------------- | ----------------------------------------------------------------------- | --------------------------------------------------------------- |
| `extruder_igneous`     | Recetas del Igneous Extruder                                            | `energy`, `output`, `hot`, `cold`                               |
| `extruder_sedimentary` | Recetas del Sedimentary Extruder                                        | `energy`, `output`, `hot`, `cold`                               |
| `precipitator`         | Recetas del Precipitator                                                | `energy`, `output`, `input`                                     |
| `fisher`               | Salidas de pesca del Fisher, con peso                                   | `output`, `weight`                                              |
| `steam`                | Combustibles de ítem para el Steam Dynamo                               | `input`, `energy`                                               |
| `enervation`           | Combustibles de ítem para el Enervation Dynamo                          | `input`, `energy`                                               |
| `numismatic`           | Combustibles de ítem para el Numismatic Dynamo                          | `input`, `energy`                                               |
| `lapidary`             | Combustibles de gema para el Lapidary Dynamo                            | `input`, `energy`                                               |
| `gourmand`             | Combustibles de comida para el Gourmand Dynamo                          | `input`, `energy`                                               |
| `magmatic`             | Combustibles de fluido para el Magmatic Dynamo                          | `input`, `energy`                                               |
| `compression`          | Combustibles de fluido para el Compression Dynamo                       | `input`, `energy`                                               |
| `coolant`              | Refrigerantes, cada uno con un valor de RF y un factor                  | `input`, `rf`, `factor`                                         |
| `fisher_bait`          | Cebos para el Fisher, cada uno con un multiplicador                     | `input`, `multiplier`                                           |
| `tapper_fertilizer`    | Fertilizantes para el Tapper, cada uno con un multiplicador             | `input`, `multiplier`                                           |
| `xp_collector`         | Catalizadores para el XP Collector, cada uno con XP y un factor         | `input`, `xp`, `factor`                                         |
| `diffuser`             | Reactivos para el Diffuser, cada uno con un amplificador y una duración | `input`, `amplifier`, `duration`                                |
| `tapper_item`          | Salida de fluido para un ítem de entrada                                | `input`, `output` (un fluido)                                   |
| `tapper_block`         | Salida de fluido para un bloque de entrada                              | `input`, `output` (un fluido)                                   |
| `tapper_tree`          | Bloques de tronco y hoja que el Tapper lee de un árbol                  | `log`, `leaf` (un bloque como `modid:name` o `modid:name:meta`) |

Una entrada `remove` se empareja por `input` (`output` para `fisher`, `log` para `tapper_tree`). Al recargar se restauran los valores originales. La última entrada de `fisher` y la última de `tapper_tree` no pueden eliminarse, porque Thermal Expansion se cerraría; RDPL lo registra y conserva esa entrada.

### Tallado de Chisel

El adaptador `chisel_native` edita los grupos de tallado de Chisel, los conjuntos de bloques que el cincel convierte unos en otros. El puente `chisel:carving` solo se carga cuando Chisel está instalado. Sus entradas son de dos tipos: una por grupo, que tiene un nombre y ninguna salida, y una por variante, que tiene salida y ningún nombre. Por eso, una entrada `remove` nombra un grupo o una variante. Chisel guarda sus grupos en varios índices enlazados, así que RDPL los cambia solo mediante las llamadas propias de Chisel.

```json
{
  "bridge": "chisel:carving",
  "remove": [
    { "input": "#cobblestone" },
    { "output": "minecraft:stonebrick:1" }
  ],
  "add": [
    { "group": "mypack_marble", "output": "minecraft:stone:3" },
    { "group": "cobblestone", "output": "minecraft:glass", "order": 40 }
  ]
}
```

| Clave de entrada | Dónde  | Valor                   | Qué hace                                                                                     |
| ---------------- | ------ | ----------------------- | -------------------------------------------------------------------------------------------- |
| `input`          | remove | `#<nombre de grupo>`    | Quita el grupo entero con sus variantes                                                      |
| `output`         | remove | ítem                    | Quita esa variante de todos los grupos que la contienen                                      |
| `group`          | add    | texto, obligatorio      | El nombre del grupo. Un grupo que no existe se crea                                          |
| `output`         | add    | ítem, opcional          | La variante que se pone en el grupo. Si se omite, la entrada solo crea un grupo vacío        |
| `order`          | add    | número entero, opcional | Dónde se ordena la variante dentro del grupo. Por defecto, el orden más alto del grupo más 1 |

Una adición se rechaza y se registra cuando el grupo ya existe y no se da `output`, o cuando el grupo ya tiene ese ítem. Chisel no quita variantes de un grupo formado a partir de un nombre del diccionario de minerales, así que quitar de uno registra el propio rechazo de Chisel. Al recargar se deshace cada adición y cada quitado.

### Fusión de Draconic Evolution

El adaptador `draconicevolution_native` edita las recetas de Fusion Crafting. El puente `draconicevolution:fusion` solo se carga cuando Draconic Evolution está instalado. Cada receta de fusión es una entrada: sus entradas son el catalizador y los ingredientes, y su salida es el resultado. La estructura del núcleo de energía no forma parte de ella.

```json
{
  "bridge": "draconicevolution:fusion",
  "remove": [
    { "output": "draconicevolution:draconic_core" }
  ],
  "add": [
    { "output": "minecraft:diamond 2", "catalyst": "minecraft:diamond", "ingredients": ["#gemEmerald", "minecraft:gold_ingot"], "energy": 20000, "tier": 1 }
  ]
}
```

| Clave de entrada | Dónde  | Valor                                   | Qué hace                                                                                  |
| ---------------- | ------ | --------------------------------------- | ----------------------------------------------------------------------------------------- |
| `input`          | remove | ítem o `#<nombre de mineral>`           | Coincide con el catalizador o con cualquier ingrediente                                   |
| `output`         | remove | ítem                                    | Coincide con el resultado. Pon las dos claves para coincidir con ambos                    |
| `output`         | add    | ítem, obligatorio                       | El resultado                                                                              |
| `catalyst`       | add    | ítem, obligatorio                       | El ítem del inyector central                                                              |
| `ingredients`    | add    | lista de ítems o `#<nombre de mineral>` | Uno o más ítems para los inyectores exteriores. Un nombre de mineral sin ítems se rechaza |
| `energy`         | add    | número entero, 0 o más                  | La energía que cuesta cada ingrediente                                                    |
| `tier`           | add    | número entero de 0 a 3, opcional        | `0` es básico y `3` es caótico. Por defecto es `0`                                        |

Draconic Evolution puede seguir rechazando una receta, por ejemplo cuando tiene demasiados ingredientes, y ese rechazo se registra. Al recargar se devuelve lo quitado y se descarta lo añadido.

### Taladro láser de Industrial Foregoing

El adaptador `industrialforegoing_native` edita lo que extrae el Taladro láser. El puente `industrialforegoing:laser_drill` solo se carga cuando Industrial Foregoing está instalado. Cada entrada es una rareza de un mineral: la salida es el mineral, y no hay entradas. Tras cada cambio, RDPL reconstruye las tablas por nivel del taladro igual que lo hace Industrial Foregoing.

```json
{
  "bridge": "industrialforegoing:laser_drill",
  "remove": [
    { "output": "minecraft:coal_ore" }
  ],
  "add": [
    { "output": "minecraft:diamond_ore", "lens": 3, "weight": 4, "minY": 5, "maxY": 40, "whitelist": ["minecraft:plains"] }
  ]
}
```

| Clave de entrada | Dónde  | Valor                                      | Qué hace                                                                                                                                     |
| ---------------- | ------ | ------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `output`         | remove | ítem o `#<nombre de mineral>`              | Quita cada rareza de ese mineral                                                                                                             |
| `output`         | add    | ítem o `#<nombre de mineral>`, obligatorio | El mineral. Un nombre del diccionario de minerales usa su primera entrada                                                                    |
| `lens`           | add    | número entero de 0 a 32767, obligatorio    | La lente, por su valor de metadato, que lo extrae. Si el mineral ya tiene una entrada, Industrial Foregoing conserva la lente de esa entrada |
| `weight`         | add    | número entero, 1 o más, obligatorio        | Lo probable que es frente a los demás minerales a la misma altura                                                                            |
| `minY`           | add    | número entero de 0 a 255, obligatorio      | La altura más baja a la que se encuentra                                                                                                     |
| `maxY`           | add    | número entero de 0 a 255, obligatorio      | La altura más alta. `minY` no puede estar por encima de ella                                                                                 |
| `whitelist`      | add    | lista de ids de bioma, opcional            | Los biomas en los que se encuentra. Si se omite, cualquier bioma                                                                             |
| `blacklist`      | add    | lista de ids de bioma, opcional            | Los biomas en los que no se encuentra. Un id de bioma que no existe rechaza la entrada                                                       |

Al recargar, las rarezas quitadas vuelven a su lugar y se descartan las añadidas.

### Máquinas de Applied Energistics 2

Los puentes de Applied Energistics 2 solo se cargan cuando Applied Energistics 2 está instalado. `appliedenergistics2:charger` es un puente sencillo. El Triturador y el Inscriptor pasan por el adaptador `appliedenergistics2_native`, así que sus archivos de puente nombran un `machine` (`grinder` o `inscriber`) en lugar de `class`, `add` y `list`.

```json
{
  "bridge": "appliedenergistics2:grinder",
  "remove": [
    { "input": "minecraft:gravel" }
  ],
  "add": [
    { "input": "minecraft:stick", "output": "minecraft:planks 0*2", "turns": 4, "optional": "minecraft:gravel", "optional_chance": 0.3 }
  ]
}
```

| Puente                          | Máquina    | Claves de entrada                                                                                                                                                                   |
| ------------------------------- | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `appliedenergistics2:charger`   | Cargador   | `item`, un ítem; `rate`, un número, que Applied Energistics 2 limita a 16000                                                                                                        |
| `appliedenergistics2:grinder`   | Triturador | `input`, un ítem; `output`, un ítem; `turns`, número entero, 8 por defecto; `optional`, un ítem, opcional; `optional_chance`; `second_optional`, un ítem, opcional; `second_chance` |
| `appliedenergistics2:inscriber` | Inscriptor | `type`, `inscribe` o `press`; `input`, una lista de ítems o nombres de mineral; `output`, un ítem; `top`, un ítem; `bottom`, un ítem                                                |

Una entrada `remove` del Cargador toma `input`, el ítem, y nada más, ya que el cargador solo guarda una tasa para cada ítem. Añadir un ítem que ya tiene tasa cambia la tasa, y al recargar no se restaura la antigua. El Triturador y el Inscriptor hacen coincidir una entrada `remove` por `input` y `output`, y el `input` del Inscriptor también acepta un nombre de mineral que empiece por `#`. Una entrada `add` del Inscriptor necesita al menos uno de `top` y `bottom`. El Triturador registra `already has a recipe` cuando la entrada ya está ocupada.

Una receta del Inscriptor quitada sigue en las listas de entradas aceptadas y de ítems opcionales de Applied Energistics 2, porque su API no puede vaciarlas. La receta en sí ya no se ejecuta.

### Máquinas de Forestry

Los puentes de Forestry solo se cargan cuando Forestry está instalado. La mayoría toman la receta o el combustible de una máquina como argumentos de su propia llamada `add`, así que una entrada nombra esos argumentos como claves. Una entrada `remove` hace coincidir la entrada y la salida de una receta, y `{ "all": true }` vacía la máquina.

```json
{
  "bridge": "forestry:carpenter",
  "remove": [
    { "output": "minecraft:paper" }
  ],
  "add": [
    {
      "packagingTime": 50,
      "liquid": "water 250",
      "box": "minecraft:paper",
      "product": "minecraft:book",
      "materials": { "rows": ["PP", "P "], "key": { "P": "#paper" } }
    }
  ]
}
```

| Puente                         | Máquina                             | Claves de entrada                                                                                                           |
| ------------------------------ | ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------- |
| `forestry:carpenter`           | Carpintero                          | `packagingTime`, entero; `liquid`, un fluido, opcional; `box`, un ítem; `product`, un ítem; `materials`, un `pattern`       |
| `forestry:centrifuge`          | Centrifugadora                      | `timePerItem`, entero; `resource`, un ítem; `products`, un `map:stack:float` de ítems a probabilidades                      |
| `forestry:fabricator`          | Fabricador termiónico               | `plan`, un ítem; `molten`, un fluido; `result`, un ítem; `pattern`, un `pattern`                                            |
| `forestry:fabricator_smelting` | Fundición del fabricador termiónico | `resource`, un ítem; `molten`, un fluido; `meltingPoint`, entero                                                            |
| `forestry:fermenter`           | Fermentador                         | `resource`, un ítem; `fermentationValue`, entero; `modifier`, decimal; `output`, un fluido; `liquid`, un fluido, opcional   |
| `forestry:moistener`           | Humidificador                       | `resource`, un ítem; `product`, un ítem; `timePerItem`, entero                                                              |
| `forestry:squeezer`            | Exprimidor                          | `timePerItem`, entero; `resources`, un ítem; `liquid`, un fluido; `remnants`, un ítem, opcional; `chance`, entero, opcional |
| `forestry:still`               | Alambique                           | `timePerUnit`, entero; `input`, un fluido; `output`, un fluido                                                              |
| `forestry:hygroregulator`      | Higrorregulador                     | `resource`, un fluido; `transferTime`, entero; `tempChange`, decimal; `humidChange`, decimal                                |
| `forestry:squeezer_container`  | Exprimidor (contenedores)           | `container`, un ítem; `time`, entero; `remnants`, un ítem; `chance`, decimal                                                |
| `forestry:fermenter_fuel`      | Combustible del fermentador         | `item`, un ítem; `fermentPerCycle`, entero; `burnDuration`, entero                                                          |
| `forestry:moistener_resource`  | Recursos del humidificador          | `item`, un ítem; `product`, un ítem; `stage`, entero; `moistenerValue`, entero                                              |
| `forestry:rain_substrate`      | Sustratos del generador de lluvia   | `item`, un ítem; `duration`, entero, opcional; `speed`, decimal                                                             |
| `forestry:bronze_engine_fuel`  | Combustible del motor de bronce     | `fluid`, un nombre de fluido; `powerPerCycle`, entero; `burnDuration`, entero; `dissipationMultiplier`, entero              |
| `forestry:copper_engine_fuel`  | Combustible del motor de cobre      | `fuel`, un ítem; `powerPerCycle`, entero; `burnDuration`, entero                                                            |
| `forestry:generator_fuel`      | Combustible del motor eléctrico     | `fuel`, un fluido; `eu`, entero; `rate`, entero                                                                             |

El Carpintero y el Fabricador toman su cuadrícula como `pattern`. Sus patrones no admiten espejo, y Forestry rechaza una alternativa `|` como ingrediente, así que cada alternativa se escribe como nombre del diccionario de minerales. En el Carpintero, `liquid` puede omitirse. `remnants` y `chance` del Exprimidor van juntos: pon ambos o ninguno. Una entrada `rain_substrate` sin `duration` es un sustrato inverso que el generador de lluvia toma como su carga de disipación por defecto. En `bronze_engine_fuel` el fluido se escribe solo con su nombre, como `water`, y una entrada `remove` lo nombra igual. Las entradas por defecto de `generator_fuel` usan una pila de 1 mB, así que un pack escribe `"bio.ethanol 1"` para su combustible.

El Higrorregulador y los combustibles que no tienen producto no tienen `output` que hacer coincidir, así que una entrada `remove` para ellos da solo `input`.

Un `remove` omite la eliminación propia de Forestry, así que el Alambique y el Fermentador conservan en sus listas de fluidos aceptados el fluido de una receta quitada, y el tanque lo sigue aceptando. Una máquina que la configuración de Forestry desactiva no tiene lista de recetas, y su puente registra que no puede encontrarla. Las listas de combustible se llenan durante la preinicialización de Forestry, así que un puente solo las cambia después de esa fase.

### Máquinas de IndustrialCraft 2

IndustrialCraft 2 viene en dos versiones que comparten el id de mod `ic2`, la experimental e IndustrialCraft 2 Classic, y su código de máquinas es distinto. Los puentes de la versión experimental se describen aquí y llevan en su `requires` la entrada `class:` de [Opciones del pack](02-how-packs-work.md#opciones-del-pack), así que quedan inactivos con Classic. Los puentes de Classic están en la sección siguiente.

```json
{
  "bridge": "ic2:macerator",
  "remove": [
    { "input": "minecraft:iron_ore" }
  ],
  "add": [
    {
      "input": "minecraft:cobblestone*2",
      "metadata": "{}",
      "replace": false,
      "outputs": ["minecraft:gravel"]
    }
  ]
}
```

Una `input` se escribe como `modid:item@meta*cantidad`, `OreDict:name*cantidad` o, para un fluido, `Fluid:name*cantidad`. Si se omite `@meta`, es la metadata 0, y `@*` coincide con cualquier metadata. La `metadata` es un texto con la forma de un compuesto NBT, como `{minHeat:1000}`, y `{}` cuando la máquina no necesita ninguno. Con `replace` en `true`, una receta existente para la misma entrada se reemplaza. Un ítem desconocido se registra y la entrada se omite.

| Puente                       | Máquina                                         | Claves de entrada                                                                                        |
| ---------------------------- | ----------------------------------------------- | -------------------------------------------------------------------------------------------------------- |
| `ic2:macerator`              | Macerador                                       | `input`, `metadata`, `replace`, `outputs`, una lista de ítems                                            |
| `ic2:extractor`              | Extractor                                       | `input`, `metadata`, `replace`, `outputs`                                                                |
| `ic2:compressor`             | Compresor                                       | `input`, `metadata`, `replace`, `outputs`                                                                |
| `ic2:centrifuge`             | Centrífuga térmica                              | `input`, `metadata` con `minHeat`, `replace`, `outputs`                                                  |
| `ic2:block_cutter`           | Cortabloques                                    | `input`, `metadata` con `hardness`, `replace`, `outputs`                                                 |
| `ic2:blast_furnace`          | Horno de explosión                              | `input`, `metadata` con `fluid` y `duration`, `replace`, `outputs`                                       |
| `ic2:metal_former_extruding` | Formadora de metal (extrusión)                  | `input`, `metadata`, `replace`, `outputs`                                                                |
| `ic2:metal_former_cutting`   | Formadora de metal (corte)                      | `input`, `metadata`, `replace`, `outputs`                                                                |
| `ic2:metal_former_rolling`   | Formadora de metal (laminado)                   | `input`, `metadata`, `replace`, `outputs`                                                                |
| `ic2:ore_washing`            | Planta de lavado de minerales                   | `input`, `metadata` con `amount`, `replace`, `outputs`                                                   |
| `ic2:canner_bottle`          | Máquina de enlatado (llenado)                   | `container`, `fill`, ambos escritos como un `input`; `output`, un ítem                                   |
| `ic2:canner_enrich`          | Máquina de enlatado (enriquecimiento)           | `fluid`, un fluido; `additive`, escrito como un `input`; `output`, un fluido                             |
| `ic2:fermenter`              | Fermentador                                     | `input`, un nombre de fluido; `inputAmount`; `heat`; `output`, un nombre de fluido; `outputAmount`       |
| `ic2:electrolyzer`           | Electrolizador                                  | `input`, un nombre de fluido; `inputAmount`; `euPerTick`; `ticksNeeded`; `outputs`, una lista de objetos |
| `ic2:semi_fluid_generator`   | Generador semifluido                            | `fluidName`; `energyPerMb`; `energyPerTick`                                                              |
| `ic2:fluid_heat_generator`   | Hogar de combustible líquido                    | `fluidName`; `amount`; `heat`                                                                            |
| `ic2:liquid_heatup`          | Intercambiador de calor líquido (calentamiento) | `fluidName`, el fluido frío; `fluidOutput`; `huPerMB`                                                    |
| `ic2:liquid_cooldown`        | Intercambiador de calor líquido (enfriamiento)  | `fluidName`, el fluido caliente; `fluidOutput`; `huPerMB`                                                |
| `ic2:matter_amplifier`       | Amplificadores del fabricador de masa           | `input`, `amplification`, `metadata`, `replace`                                                          |
| `ic2:recycler_blacklist`     | Lista negra del reciclador                      | `input`                                                                                                  |
| `ic2:recycler_whitelist`     | Lista blanca del reciclador                     | `input`                                                                                                  |
| `ic2:scrapbox_drops`         | Botines de la caja de chatarra                  | `drop`, un ítem; `weight`, un número relativo a los demás botines                                        |

Las `outputs` del Electrolizador son objetos con `fluidName`, `fluidAmount` y `tankDirection`, un nombre de lado; es el tipo `objects` de la tabla de tipos de argumento de [Recetas de máquina](#recetas-de-máquina). Una entrada `remove` coincide con `input` y `output` cuando la lista de la máquina tiene ambos. El Fermentador, el Electrolizador, los combustibles de fluido, el intercambiador de calor y las listas del Reciclador no tienen salida con la que coincidir, así que sus entradas `remove` dan solo `input`, y lo mismo vale para los amplificadores del fabricador de masa. Los botines de la caja de chatarra coinciden por `output`, el ítem. Las máquinas que mantienen una caché de recetas, desde el Macerador hasta las listas del Reciclador, se refrescan tras un cambio, como se muestra en `refresh` más arriba, así que una receta quitada deja de funcionar al instante. Escribe las claves de metadata que muestra la tabla: una receta del Horno de explosión con `{}` tiene un `fluid` y un `duration` de 0 y nunca funciona.

IndustrialCraft 2 no tiene almacén que un puente pueda cambiar en cuatro cosas, así que no tienen puente: las recetas del Reciclador en sí (usa las dos listas de arriba), las máquinas que vacían y llenan contenedores de fluido, el horno (lee las recetas de horno de vanilla, véase [Recetas de horno y combustibles](#recetas-de-horno-y-combustibles)) y las recetas de fabricación avanzada, que son recetas de mesa de trabajo.

Los botines de la caja de chatarra no tienen refresco. Tras una eliminación, los botines restantes conservan los límites de probabilidad que tenían, así que el siguiente botín ocupa la parte de probabilidad del eliminado.

### Máquinas de IndustrialCraft 2 Classic

Los puentes de Classic solo se cargan con IndustrialCraft 2 Classic, que reconocen por la entrada `class:` de su `requires`. Cada entrada de `add` necesita un `id`, un nombre a tu elección para la receta; un duplicado recibe un sufijo. La máquina de enlatado y su combustible van por el adaptador `ic2classic_native`, así que sus archivos de puente nombran una `machine` en lugar de `class`, `add` y `list`.

```json
{
  "bridge": "ic2classic:macerator",
  "remove": [
    { "input": "minecraft:redstone_ore" }
  ],
  "add": [
    {
      "id": "pack_gravel",
      "input": { "stack": "minecraft:cobblestone", "amount": 2 },
      "output": "minecraft:gravel"
    }
  ]
}
```

| Puente                              | Máquina                               | Claves de entrada                                                                                                        |
| ----------------------------------- | ------------------------------------- | ------------------------------------------------------------------------------------------------------------------------ |
| `ic2classic:macerator`              | Macerador                             | `id`; `input`, un objeto con `stack` y `amount`; `output`, un ítem                                                       |
| `ic2classic:compressor`             | Compresor                             | `id`, `input`, `output`                                                                                                  |
| `ic2classic:extractor`              | Extractor                             | `id`, `input`, `output`                                                                                                  |
| `ic2classic:sawmill`                | Aserradero                            | `id`, `input`, `output`                                                                                                  |
| `ic2classic:massfab_amplifier`      | Amplificadores del fabricador de masa | `input`, un ítem; `amplification`, número entero; `id`, opcional; la salida de materia UU la añade IC2 Classic           |
| `ic2classic:recycler`               | Reciclador                            | `id`, `input`, `output`                                                                                                  |
| `ic2classic:electrolyzer_charge`    | Electrolizador (carga)                | `id`; `input`, un ítem; `output`, un ítem; `energy`, número entero                                                       |
| `ic2classic:electrolyzer_discharge` | Electrolizador (descarga)             | `id`, `input`, `output`, `energy`                                                                                        |
| `ic2classic:fluid_generator`        | Generador de fluidos                  | `fluid`, un nombre de fluido; `burnTicks`, número entero; `euPerTick`, un número                                         |
| `ic2classic:rare_earth`             | Extractor de tierras raras            | `value`, un número; `items`, una lista de ítems                                                                          |
| `ic2classic:scrapbox`               | Botines de la caja de chatarra        | `drop`, un ítem; `chance`, un número                                                                                     |
| `ic2classic:canner`                 | Máquina de enlatado                   | `container`, un ítem; `input`, un ítem o un nombre de mineral que empiece por `#`; `output`, un ítem; `amount`, opcional |
| `ic2classic:canner_fuel`            | Combustible de la máquina de enlatado | `item`, un ítem; `amount`, bonificación opcional, 0 por defecto; `multiplier`, opcional, 0 por defecto                   |

En los puentes de máquina, una entrada `remove` coincide con `input` y `output`. El Generador de fluidos y el Extractor de tierras raras dan solo `input`, y la Caja de chatarra da `output`. Un `remove` del Reciclador no puede impedir que un ítem se recicle, porque los ítems sin receta caen a chatarra en la propia máquina. Una receta del Electrolizador que funciona en los dos sentidos está en ambos puentes como una sola entrada, así que quitarla de uno deja el otro sentido. Tras un cambio en la Caja de chatarra, el puente recalcula las probabilidades de los botines por sí mismo.

IndustrialCraft 2 Classic no tiene puente para el horno (lee las recetas de horno de vanilla), para las recetas de fabricación avanzada (son recetas de mesa de trabajo), para el registro de escaneo de minerales ni para el registro de teletransportadores, ninguno de los cuales es una lista de recetas de máquina.

### Máquinas de Extra Utilities 2

Los puentes de Extra Utilities 2 solo se cargan cuando Extra Utilities 2 está instalado. El horno, el triturador, el encantador y el resonador son puentes sencillos. Los diez generadores pasan por el adaptador `extrautils2_native`, y cada archivo de puente nombra el generador como su `machine`.

```json
{
  "bridge": "extrautils2:crusher",
  "remove": [
    { "input": "minecraft:blaze_rod" }
  ],
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:gold_nugget 0*9", "secondary": "minecraft:gravel", "chance": 0.25 }
  ]
}
```

| Puente                             | Máquina                          | Claves de entrada                                                                               |
| ---------------------------------- | -------------------------------- | ----------------------------------------------------------------------------------------------- |
| `extrautils2:furnace`              | Horno                            | `input`, un ítem; `output`, un ítem                                                             |
| `extrautils2:crusher`              | Triturador                       | `input`, `output`; `secondary`, un ítem, opcional; `chance`, opcional, se omite con `secondary` |
| `extrautils2:enchanter`            | Encantador                       | `input`, `output`; `lapis`, número entero; `energy`, número entero; `gem`, un nombre de mineral |
| `extrautils2:resonator`            | Resonador                        | `input`, `output`; `energy`, número entero; `ownerTag`, `true` o `false`                        |
| `extrautils2:generator_tnt`        | Generador de TNT                 | `input`, un ítem; `energy`, RF totales; `rate`, RF por tick, opcional                           |
| `extrautils2:generator_pink`       | Generador rosa                   | `input`, `energy`, `rate?`                                                                      |
| `extrautils2:generator_netherstar` | Generador de estrella del Nether | `input`, `energy`, `rate?`                                                                      |
| `extrautils2:generator_ender`      | Generador ender                  | `input`, `energy`, `rate?`                                                                      |
| `extrautils2:generator_dragon`     | Generador de dragón              | `input`, `energy`, `rate?`                                                                      |
| `extrautils2:generator_ice`        | Generador de hielo               | `input`, `energy`, `rate?`                                                                      |
| `extrautils2:generator_death`      | Generador de muerte              | `input`, `energy`, `rate?`                                                                      |
| `extrautils2:generator_lava`       | Generador de lava                | `energy`, `rate`; `fluid`, un nombre de fluido; `amount`, en milibaldes (mB)                    |
| `extrautils2:generator_redstone`   | Generador de redstone            | `energy`, `rate`; `item`, un ítem o un nombre de mineral; `count`; `fluid`; `amount`            |
| `extrautils2:generator_slime`      | Generador de slime               | `energy`, `rate`; `item`; `count`; `item2`, un ítem con su cantidad                             |

La primera tanda de generadores toma un ítem quemable. Su tiempo de combustión es `energy` dividido entre `rate`, y si no se da `rate`, es la energía dividida entre 400, con un mínimo de 1. El Generador de hielo también acepta nieve, porque es uno de sus combustibles. Los últimos tres generadores toman una receta con las entradas que se muestran, y una clave que la máquina no tiene se rechaza. Una entrada `remove` coincide con el ítem o, en el Triturador, con `input` y `output`. Las recetas incluidas del horno de Extra Utilities 2 reflejan la fundición de vanilla, así que un `remove` sobre `extrautils2:furnace` nunca coincide con ellas: quítalas por la fundición de vanilla (véase [Recetas de horno y combustibles](#recetas-de-horno-y-combustibles)) y usa el puente solo para añadir recetas exclusivas del horno. La receta por defecto del Generador rosa no tiene entradas listadas, así que un `remove` nunca la quita. El puente del Encantador se abre solo cuando Extra Utilities 2 ha preparado sus máquinas, y los generadores y las demás máquinas devuelven una receta eliminada a su lugar anterior al recargar.

Seis generadores no tienen puente. El horno, el de supervivencia y el de sobrecarga usan los tiempos de combustión de vanilla, que cambian mediante un manejador de combustible de Forge. Los de poción, encantamiento y culinario calculan su salida a partir de la pila, así que no existe lista de recetas para ellos.

El puente de Grid Power (`extrautils2:grid_power`) fija el multiplicador de potencia y el escalado de un generador pasivo. Cada entrada nombra un `generator`, uno de los tipos de generador pasivo de Extra Utilities 2, que se compara sin distinguir mayúsculas. Da un `multiplier`, un `scaling` o ambos. La potencia base y la potencia del nivel de cierre no se pueden cambiar. Este puente no tiene `remove`: quita la entrada del archivo, o el pack entero, y recarga, y los valores del generador vuelven a ser exactamente los que eran.

```json
{
  "bridge": "extrautils2:grid_power",
  "add": [
    { "generator": "dragon", "multiplier": "solar" },
    { "generator": "netherstar", "scaling": [80, 0.66, 160, 0.5] }
  ]
}
```

| Clave        | Obligatorio                     | Valor            | Por defecto             | Qué hace                                                                                                               |
| ------------ | ------------------------------- | ---------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `generator`  | Sí                              | Texto            | Ninguno                 | El tipo de generador pasivo. El error enumera los nombres aceptados.                                                   |
| `multiplier` | Uno de `multiplier` o `scaling` | Número o texto   | El valor antes del pack | Un número de 0 a 1000000, o uno de `constant`, `solar`, `lunar` o `wind`.                                              |
| `scaling`    | Uno de `multiplier` o `scaling` | Array de números | El valor antes del pack | Pares de un umbral de potencia (GP, de 0 a 1000000000, creciente) y un factor (de 0 a 1), como `[80, 0.66, 160, 0.5]`. |

### Botania

Los puentes de Botania solo se cargan cuando Botania está instalado. La mayoría son puentes sencillos que declaran sus claves en el archivo del puente. Las flores especiales, las entradas del Léxico y las páginas del Léxico pasan por el adaptador `botania_native`, así que sus archivos de puente nombran una `machine` en lugar de `class`, `add` y `list`. Estos son los límites conocidos:

- Quitar por una salida de ítem también quita las recetas del diccionario de minerales que producen ese ítem.
- Quitar la salida de una flor especial (Petal Apothecary) quita toda receta del apotecario para una flor especial, porque las salidas coinciden sin NBT.
- Una receta quitada sigue apareciendo en su página del Léxico.
- La infusión de maná, la alquimia y la conjuración comparten una sola lista de recetas, así que un `remove` por salida en un puente también quita las recetas coincidentes de las otras dos.
- Una receta cuya entrada es un contenedor de fluido nunca coincide con un selector por nombre de fluido.
- Una flor colocada cuya clave se quitó permanece en el mundo y no hace nada.
- Las páginas de recetas del Léxico (fabricación, infusión, runa, pétalo y élfica) toman la primera receta cuya salida coincide con el ítem y el meta de la entrada, sin NBT; una página de fabricación toma un `recipe` con el id; una página de poción toma los textos `brew` y `bottom`.

```json
{
  "bridge": "botania:apothecary",
  "remove": [
    { "output": "botania:petal 0" }
  ],
  "add": [
    { "output": "mypack:mossy_petal", "inputs": ["minecraft:cobblestone", "minecraft:vine"] }
  ]
}
```

| Puente                     | Máquina                                | Claves de entrada                                                                                                                                                                                                                                             |
| -------------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `botania:apothecary`       | Petal Apothecary                       | `output`, un ítem; `inputs`, una lista de ingredientes                                                                                                                                                                                                        |
| `botania:brew`             | Tipos de poción                        | `brew`, un objeto con `key`, `name`, `color`, `cost` y `effects`; cada efecto tiene `potion`, `duration` y `amplifier`                                                                                                                                        |
| `botania:brew_recipe`      | Recetas de poción                      | `brew`, la clave de un tipo de poción; `inputs`, una lista de ingredientes                                                                                                                                                                                    |
| `botania:elven_trade`      | Intercambio élfico                     | `outputs`, una lista de ítems; `inputs`, una lista de ingredientes                                                                                                                                                                                            |
| `botania:flower_menu`      | Menú creativo de flores                | `key`, la clave de una flor especial                                                                                                                                                                                                                          |
| `botania:flowers`          | Flores especiales (adaptador)          | `key`; `class`, la clase de la flor; `mod`, opcional, por defecto `botania`                                                                                                                                                                                   |
| `botania:knowledge`        | Tipos de conocimiento del Léxico       | `id`; `color`, un nombre de color; `autoUnlock`, `true` o `false`                                                                                                                                                                                             |
| `botania:lexicon_category` | Categorías del Léxico                  | `name`; `icon`, un objeto con `path`; `priority`, un número entero                                                                                                                                                                                            |
| `botania:lexicon_entry`    | Entradas del Léxico (adaptador)        | `name`; `category`; `icon`, opcional; `priority`, opcional, `true` o `false`; `knowledge`, opcional, un id de tipo de conocimiento                                                                                                                            |
| `botania:lexicon_page`     | Páginas del Léxico (adaptador)         | `entry`, el nombre de la entrada del Léxico; `type`; `name`; `index`, opcional; `resource` para una imagen; `recipe` para una página de fabricación; `output` para una página de pétalo, runa, infusión o élfica; `brew` y `bottom` para una página de poción |
| `botania:magnet_block`     | Lista negra del imán de maná (bloques) | `block`, un nombre de bloque; `meta`, un número entero                                                                                                                                                                                                        |
| `botania:magnet_item`      | Lista negra del imán de maná (ítems)   | `item`, un ítem                                                                                                                                                                                                                                               |
| `botania:mana_alchemy`     | Alquimia de maná                       | `output`, un ítem; `input`, un ingrediente; `mana`, un número entero                                                                                                                                                                                          |
| `botania:mana_conjuration` | Conjuración de maná                    | `output`, un ítem; `input`, un ingrediente; `mana`, un número entero                                                                                                                                                                                          |
| `botania:mana_infusion`    | Infusión de maná                       | `output`, un ítem; `input`, un ingrediente; `mana`, un número entero                                                                                                                                                                                          |
| `botania:orechid`          | Orechid                                | `ore`, un nombre de mineral; `weight`, un número entero                                                                                                                                                                                                       |
| `botania:orechid_ignem`    | Orechid Ignem                          | `ore`, un nombre de mineral; `weight`, un número entero                                                                                                                                                                                                       |
| `botania:pure_daisy`       | Margarita pura                         | `input`, un estado de bloque; `output`, un estado de bloque; `time`, opcional, un número entero                                                                                                                                                               |
| `botania:rune_altar`       | Altar de runas                         | `output`, un ítem; `mana`, un número entero; `inputs`, una lista de ingredientes                                                                                                                                                                              |

### Mesas de crafteo

Los bancos de ArmorPlus, la Mesa de Crafteo Extrema de Avaritia, la mesa de Extended Crafting y el yunque de Better With Mods comparten un mismo formato de receta. Cada puente solo se carga cuando su mod está instalado. Una receta es con forma (`pattern` y `key`) o sin forma (`ingredients`), nunca las dos cosas. Una entrada `remove` quita recetas por `output` o por `input`; `{ "all": true }` no está permitido en estos puentes. Al recargar se devuelve lo que se quitó y se descarta lo que se añadió.

```json
{
  "bridge": "avaritia:extreme_crafting",
  "remove": [
    { "output": "avaritia:resource" }
  ],
  "add": [
    { "pattern": ["XXX", "X X", "XXX"], "key": { "X": "minecraft:gold_ingot" }, "output": "minecraft:gold_block 0*2" },
    { "ingredients": ["minecraft:stone", "#ingotIron"], "output": "minecraft:diamond" }
  ]
}
```

La mesa de trabajo de Pyrotech acepta el mismo formato de receta en `recipe`, junto con un `name`, y una herramienta opcional: `tool` es un ítem o `#<nombre de mineral>` que el jugador debe llevar consigo, y `toolDamage` es el daño que cada crafteo le hace. Los puentes `pyrotech:worktable_blacklist` y `pyrotech:worktable_whitelist` añaden un id de receta vanilla (`recipe`) a las listas de la mesa; una ruta `*` abarca un mod entero, como en `minecraft:*`. `stages`, opcional, es el árbol de etapas que el jugador necesita para usar esa receta, como en la sección de Pyrotech más abajo.

```json
{
  "bridge": "pyrotech:worktable",
  "add": [
    { "name": "mypack:iron_plate", "recipe": { "ingredients": ["minecraft:iron_ingot", "minecraft:iron_ingot"], "output": "minecraft:iron_block" }, "tool": "pyrotech:iron_hammer", "toolDamage": 3 }
  ]
}
```

| Clave         | Dónde  | Valor                                                             | Qué hace                                                                                                                                                                                                     |
| ------------- | ------ | ----------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `input`       | remove | ítem o `#<nombre de mineral>`                                     | Coincide con cualquier ingrediente                                                                                                                                                                           |
| `output`      | remove | ítem                                                              | Coincide con el resultado                                                                                                                                                                                    |
| `output`      | add    | ítem como `mod:item meta*count`, obligatorio                      | El resultado y su cantidad                                                                                                                                                                                   |
| `pattern`     | add    | lista de filas                                                    | La cuadrícula con forma, un texto por fila, con un espacio para un hueco vacío; todas las filas de la misma longitud y dentro del tamaño de la mesa                                                          |
| `key`         | add    | objeto de nombres de un carácter a ítems o `#<nombre de mineral>` | Lo que significa cada carácter del patrón; cada clave tiene que usarse. Un nombre de mineral sin ítems se rechaza                                                                                            |
| `ingredients` | add    | lista de ítems o `#<nombre de mineral>`                           | Las entradas sin forma, como mucho tantas como huecos tiene la mesa                                                                                                                                          |
| `mirrored`    | add    | `true` o `false`, opcional                                        | Si el patrón reflejado también encaja; por defecto `true`. ArmorPlus encaja en ambos sentidos, sea lo que sea esto                                                                                           |
| `tier`        | add    | número entero de 0 a 4, opcional                                  | Solo Extended Crafting: `1` Básica, `2` Avanzada, `3` Élite, `4` Definitiva; `0`, el valor por defecto, encaja en cualquier mesa lo bastante grande                                                          |
| `shape`       | remove | `shaped` o `shapeless`, opcional                                  | Limita el remove a las recetas con forma o sin forma; por sí solo quita todas las recetas de esa forma. Las mesas de Extended Crafting no distinguen las dos, así que allí registra un error y no quita nada |

| Puente                      | Mesa                                        | Cuadrícula    |
| --------------------------- | ------------------------------------------- | ------------- |
| `armorplus:workbench`       | Banco de trabajo de ArmorPlus               | 3 x 3         |
| `armorplus:high_tech_bench` | Banco de alta tecnología de ArmorPlus       | 5 x 5         |
| `armorplus:ulti_tech_bench` | Banco de ultratecnología de ArmorPlus       | 7 x 7         |
| `armorplus:champion_bench`  | Banco campeón de ArmorPlus                  | 9 x 9         |
| `avaritia:extreme_crafting` | Mesa de Crafteo Extrema de Avaritia         | 9 x 9         |
| `extendedcrafting:table`    | Mesas de Extended Crafting                  | 3 x 3 a 9 x 9 |
| `betterwithmods:anvil`      | Yunque de acero forjado de Better With Mods | 4 x 4         |

Límites: el yunque de Better With Mods también fabrica toda receta vanilla que quepa, y un `remove` solo llega a la lista propia del yunque. La mesa de trabajo de Pyrotech también fabrica recetas vanilla salvo que su lista negra las oculte, y un `remove` solo llega a su propia lista. «Bloquear todo» no se ofrece; enumera las recetas vanilla o `mod:*` en su lugar.

```json
{
  "bridge": "extendedcrafting:ender",
  "remove": [
    { "input": "minecraft:redstone_block" }
  ],
  "add": [
    { "pattern": ["XXX", "X X", "XXX"], "key": { "X": "minecraft:iron_ingot" }, "output": "minecraft:iron_block", "time": 10 }
  ]
}
```

`extendedcrafting:ender` (Ender Crafter) acepta las claves de puente de mesa de arriba salvo `tier`, en una cuadrícula de 3 x 3. `time` es el tiempo de crafteo en segundos enteros, 1 o más; si se omite, lo fija la configuración del mod. Un `remove` quita recetas por `output` o por `input`.

```json
{
  "bridge": "extendedcrafting:compression",
  "add": [
    { "output": "minecraft:gold_ingot 0*7", "input": "minecraft:clay_ball", "inputCount": 100, "catalyst": "minecraft:diamond", "consumeCatalyst": true, "powerCost": 10000, "powerRate": 1000 }
  ],
  "remove": [
    { "output": "extendedcrafting:singularity:6" }
  ]
}
```

`extendedcrafting:compression` (Compressor) acepta `inputCount` ítems por crafteo, y `catalyst` va en la ranura de catalizador. `consumeCatalyst` es false por defecto. `powerCost` es el total de RF y `powerRate` los RF por tick, el valor de la configuración por defecto si se omite. Un `remove` por `input` también quita las recetas que usan ese ítem como catalizador.

```json
{
  "bridge": "extendedcrafting:combination",
  "add": [
    { "input": "minecraft:iron_block", "pedestals": ["minecraft:redstone", "minecraft:gold_ingot"], "output": "minecraft:diamond", "cost": 10000, "perTick": 100 }
  ]
}
```

`extendedcrafting:combination` (Crafting Core) acepta `input` en el núcleo y `pedestals`, una lista de ítems o `#ore`. `cost` es el total de RF y `perTick` los RF por tick, el valor de la configuración por defecto si se omite.

```json
{
  "bridge": "avaritia:compressor",
  "add": [
    { "name": "mypack:iron_compressed", "output": "minecraft:iron_block", "cost": 9, "absolute": true, "ingredients": ["#ingotIron"] }
  ],
  "remove": [
    { "output": "avaritia:singularity" }
  ]
}
```

`avaritia:compressor` (Compresor de neutronio) acepta `cost`, el número de ítems necesario, e `ingredients`, una lista de ítems o `#ore` de los que hace falta uno. `absolute: true` omite el factor de equilibrio de Avaritia, y `name` es el nombre de la receta.

```json
{
  "bridge": "armorplus:lava_infuser",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:clay_ball 0*2", "xp": 5.0 }
  ],
  "remove": [
    { "output": "armorplus:lava_infused_obsidian" }
  ]
}
```

`armorplus:lava_infuser` acepta los ítems `input` y `output` y un `xp` opcional (por defecto 0). Un `remove` por `input` u `output` también detiene la máquina y oculta la receta de JEI.

### Pyrotech

Los puentes de Pyrotech solo se cargan cuando Pyrotech está instalado; `pyrotech:stages` además necesita Game Stages. Cuatro de ellos no añaden recetas: cambian los ajustes de Pyrotech como lo haría CraftTweaker, y cada entrada nombra lo que cambia con `target`. Un mismo archivo de máquina puede mezclar destinos. Un `remove` por `input` solo llega a `pyrotech:lists` y `pyrotech:fuel_modifier`, en todos sus destinos; para deshacer los demás, borra la entrada y recarga, y el ajuste vuelve a lo que era.

```json
{
  "bridge": "pyrotech:stages",
  "add": [
    { "target": "drying_rack", "stages": { "and": ["chapter_1", { "not": "cursed" }] } },
    { "target": "crate", "stages": "chapter_2" }
  ]
}
```

```json
{
  "bridge": "pyrotech:lists",
  "add": [
    { "target": "campfire_fuel_whitelist", "item": "minecraft:coal_block" }
  ]
}
```

```json
{
  "bridge": "pyrotech:biome_speed",
  "add": [
    { "target": "drying_rack", "biome": "minecraft:desert", "speed": 2.0 }
  ]
}
```

```json
{
  "bridge": "pyrotech:fuel_modifier",
  "add": [
    { "target": "bloomery", "fuel": "minecraft:coal_block", "value": 1.5 }
  ]
}
```

| Nodo           | Qué hace                                       |
| -------------- | ---------------------------------------------- |
| `<stage name>` | El jugador necesita esa etapa.                 |
| `and`          | Todos los nodos de una lista no vacía.         |
| `or`           | Cualquiera de los nodos de una lista no vacía. |
| `not`          | El nodo no debe cumplirse.                     |

Los destinos de `pyrotech:stages`, una fila por módulo. Un destino lleva el nombre de su campo de configuración de Pyrotech en minúsculas, y `drying_rack_crude` aparece como `crude_drying_rack`.

| Módulo          | Destinos                                                                                                                                                                                                                                    |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `storage`       | `durable_rock_bag`, `simple_rock_bag`, `brick_tank`, `stone_tank`, `wood_rack`, `crate`, `durable_crate`, `shelf`, `durable_shelf`, `stash`, `durable_stash`, `faucet_stone`, `faucet_brick`                                                |
| `hunting`       | `carcass`, `butchers_block`                                                                                                                                                                                                                 |
| `ignition`      | `oil_lamp`                                                                                                                                                                                                                                  |
| `tech.basic`    | `worktable`, `worktable_stone`, `soaking_pot`, `pit_kiln`, `crude_drying_rack`, `drying_rack`, `compacting_bin`, `compost_bin`, `chopping_block`, `campfire`, `anvil_ironclad`, `anvil_granite`, `anvil_obsidian`, `barrel`, `tanning_rack` |
| `tech.bloomery` | `bloom`, `bloomery`, `wither_forge`                                                                                                                                                                                                         |
| `tech.machine`  | `brick_crucible`, `brick_kiln`, `brick_oven`, `brick_sawmill`, `stone_crucible`, `stone_kiln`, `stone_oven`, `stone_sawmill`, `mechanical_hopper`, `mechanical_mulcher`, `trip_hammer`, `bellows`, `mechanical_bellows`                     |

Para los destinos de `pyrotech:lists`, `item` es un ítem, `#<nombre de mineral>` o ítems unidos por `|`.

| Destino                         | Qué hace                                                   |
| ------------------------------- | ---------------------------------------------------------- |
| `campfire_smelting_blacklist`   | Ítems que la hoguera no puede fundir.                      |
| `campfire_smelting_whitelist`   | Ítems que la hoguera puede fundir.                         |
| `stone_oven_smelting_blacklist` | Ítems que el horno de piedra no puede fundir.              |
| `stone_oven_smelting_whitelist` | Ítems que el horno de piedra puede fundir.                 |
| `brick_oven_smelting_blacklist` | Ítems que el horno de ladrillo no puede fundir.            |
| `brick_oven_smelting_whitelist` | Ítems que el horno de ladrillo puede fundir.               |
| `campfire_fuel_whitelist`       | Ítems que la hoguera puede quemar.                         |
| `campfire_fuel_blacklist`       | Ítems que la hoguera no puede quemar; la lista negra gana. |

`speed` en `pyrotech:biome_speed` es un número, 1.0 es lo normal. Un bioma desconocido registra un error.

`value` en `pyrotech:fuel_modifier` multiplica la quema. Las entradas se comprueban en orden y cuenta la primera que encaja.

«Bloquear todo» no tiene puente.

### Advanced Mortars

El puente `advancedmortars:mortar` solo se carga cuando Advanced Mortars está instalado y usa el adaptador `advancedmortars_native`.

```json
{
  "bridge": "advancedmortars:mortar",
  "add": [
    { "types": ["stone", "iron"], "output": "minecraft:blaze_powder 0*2", "duration": 3, "secondaryOutput": "minecraft:gunpowder", "secondaryChance": 0.25, "inputs": ["minecraft:blaze_rod"] }
  ]
}
```

`types` lista los morteros que reciben la receta: `wood`, `stone`, `iron`, `diamond`, `gold`, `obsidian` o `emerald`. `output` es un ítem y `duration` un número entero, 1 o más. `secondaryOutput` es un segundo ítem opcional y `secondaryChance` su probabilidad, de 0 a 1, por defecto 0. `inputs` son de uno a ocho ítems o nombres `#ore`. Un `remove` por `input` o `output` quita la receta de todos los tipos de mortero que la tengan; `output` también coincide con la salida secundaria.

### Advanced Rocketry

Los puentes de Advanced Rocketry solo se cargan cuando Advanced Rocketry y LibVulpes están instalados y usan el adaptador `advancedrocketry_native`. Hay un puente por máquina, nombrada en su clave `machine`: `advancedrocketry:arc_furnace`, `centrifuge`, `chemical_reactor`, `crystallizer`, `cutting_machine`, `electrolyser`, `laser_etcher`, `lathe`, `plate_press`, `precision_assembler` y `rolling_machine`.

```json
{
  "bridge": "advancedrocketry:crystallizer",
  "add": [
    { "inputs": ["minecraft:quartz 0*2"], "fluidInputs": ["water 500"], "outputs": ["minecraft:quartz_block", { "item": "minecraft:diamond", "chance": 0.1 }], "time": 100, "power": 40 }
  ]
}
```

`time` es 1 o más y `power` 0 o más, en las unidades propias del mod. `inputs` es una lista de ítems o nombres `#ore`, y `fluidInputs` una lista de fluidos con una cantidad opcional en milicubos (1000 si se omite). `outputs` es una lista cuyas entradas son un ítem o un objeto con `item` y `chance` (0 a 1, por defecto 1), y `fluidOutputs` una lista de fluidos. Una entrada necesita al menos un input de cualquiera de los dos tipos y al menos un output de cualquiera de los dos tipos. `outputSize` es opcional, 0 o más, y limita la cantidad de salida; 0 o ausente no fija límite. Un `remove` por `input` o `output` funciona; `{ "all": true }` no, porque estos puentes usan un adaptador.

### Aether

Los puentes de Aether solo se cargan cuando el Aether (legacy) está instalado. Añaden a los registros propios del Aether, así que un `remove` quita una entrada del registro y una recarga la vuelve a poner.

```json
{
  "bridge": "aether:enchanter",
  "add": [
    { "input": "minecraft:gold_ingot", "output": "minecraft:gold_block", "time": 1000 }
  ]
}
```

| Puente                  | Claves                                       |
| ----------------------- | -------------------------------------------- |
| `aether:enchanter`      | `input`, `output`, `time` (un número entero) |
| `aether:enchanter_fuel` | `fuel`, `time`                               |
| `aether:freezer`        | `input`, `output`, `time`                    |
| `aether:freezer_fuel`   | `fuel`, `time`                               |
| `aether:accessory`      | `item`, `type`                               |

`type` de `aether:accessory` es el nombre de uno de los tipos de accesorio del Aether, en mayúsculas o minúsculas. Los dos puentes de combustible y el de accesorios no tienen output, así que un `remove` nombra `input` (el combustible o el ítem).

### Alchemistry

Los puentes de Alchemistry solo se cargan cuando Alchemistry está instalado. Cinco son puentes sencillos y `alchemistry:electrolyzer` usa el adaptador `alchemistry_native`.

```json
{
  "bridge": "alchemistry:combiner",
  "add": [
    { "output": "minecraft:diamond", "inputs": ["minecraft:coal 0*4", "minecraft:coal_block"] }
  ]
}
```

| Puente                     | Claves                                                         |
| -------------------------- | -------------------------------------------------------------- |
| `alchemistry:atomizer`     | `reversible?`, `input` (un fluido), `output`                   |
| `alchemistry:combiner`     | `output`, `inputs`, `gamestage?`                               |
| `alchemistry:dissolver`    | `input`, `reversible?`, `outputs`                              |
| `alchemistry:evaporator`   | `input` (un fluido), `output`                                  |
| `alchemistry:liquifier`    | `input`, `output` (un fluido)                                  |
| `alchemistry:electrolyzer` | `input`, `electrolyte?`, `consumption?`, `outputs`, `chances?` |

`reversible` es false por defecto. El `outputs` de un dissolver es un objeto escrito como en la tabla de tipos de más arriba: `groups`, una lista de objetos con `items` (una lista de ítems) y `probability` (por defecto 1.0), más `relativeProbability` (por defecto true) y `rolls` (por defecto 1). Un dissolver se quita solo por `input`.

```json
{
  "bridge": "alchemistry:electrolyzer",
  "add": [
    { "input": "water 1000", "electrolyte": "minecraft:redstone", "consumption": 10, "outputs": ["minecraft:redstone", "minecraft:glowstone_dust"], "chances": [50] }
  ]
}
```

En el electrolyzer, `input` es un fluido con una cantidad opcional (1000 si se omite) y `electrolyte` un ítem o nombre `#ore` opcional. `consumption` es un número entero de 0 a 100, por defecto 0. `outputs` son de uno a cuatro ítems, y `chances` hasta dos números enteros de 0 a 100, para la tercera y la cuarta salida por orden; una probabilidad omitida es 50.

### Arcane Archives

`arcanearchives:gem_cutting_table` solo se carga cuando Arcane Archives está instalado.

```json
{
  "bridge": "arcanearchives:gem_cutting_table",
  "add": [
    {
      "recipe": {
        "name": "mypack:cut_diamond",
        "result": "minecraft:diamond 0*2",
        "ingredients": [ { "stack": "minecraft:diamond_ore" } ]
      }
    }
  ]
}
```

La entrada tiene una sola clave, `recipe`, un objeto con `name` (un texto), `result` (un ítem) e `ingredients`, una lista de objetos que llevan cada uno un `stack` (un ítem). El `refresh` del puente quita una receta por su `name` antes de que RDPL vuelva a poner la lista al recargar. Un `remove` va por `output`.

### Arcane World

Los puentes de rituales de Arcane World solo se cargan cuando Arcane World está instalado. Cada uno añade un tipo de ritual al registro de rituales, así que toda entrada lleva `name` (el nombre de registro, `mod:name`), `key` (la clave de traducción) e `ingredients` (una lista de ítems o nombres `#ore`) más las claves de la tabla.

```json
{
  "bridge": "arcaneworld:ritual_time",
  "add": [
    { "name": "mypack:ritual_midnight", "key": "mypack.ritual.midnight", "time": 18000, "ingredients": ["minecraft:clock", "minecraft:ender_pearl"] }
  ]
}
```

| Puente                             | Claves adicionales                                           |
| ---------------------------------- | ------------------------------------------------------------ |
| `arcaneworld:ritual_arena`         | `entity`, un id de entidad                                   |
| `arcaneworld:ritual_command`       | `commands`, una lista de textos                              |
| `arcaneworld:ritual_create_item`   | `result`, un ítem                                            |
| `arcaneworld:ritual_dragon_breath` | ninguna                                                      |
| `arcaneworld:ritual_dungeon`       | ninguna                                                      |
| `arcaneworld:ritual_summon`        | `entity`, un id de entidad                                   |
| `arcaneworld:ritual_time`          | `time`, un número entero                                     |
| `arcaneworld:ritual_weather`       | `weather`, el nombre de un clima, en mayúsculas o minúsculas |

Un `remove` va por `input`, que coincide con los ingredientes del ritual. `arcaneworld:ritual_command` solo añade. Un ritual añadido se descarta de nuevo al recargar.

### Atum

Los puentes de Atum solo se cargan cuando Atum está instalado. Cada uno añade a las listas de recetas propias de Atum, así que toda entrada lleva un `name`, el nombre de registro de la receta.

```json
{
  "bridge": "atum:quern",
  "add": [
    { "name": "mypack:flint_dust", "input": "minecraft:flint", "output": "minecraft:gunpowder", "rotations": 3 }
  ]
}
```

| Puente                    | Claves                                                         |
| ------------------------- | -------------------------------------------------------------- |
| `atum:kiln`               | `name`, `input`, `output`, `experience` (un número)            |
| `atum:kiln_ore`           | `name`, `input` (un nombre de mineral), `output`, `experience` |
| `atum:quern`              | `name`, `input`, `output`, `rotations` (un número entero)      |
| `atum:quern_ore`          | `name`, `input` (un nombre de mineral), `output`, `rotations`  |
| `atum:spinning_wheel`     | `name`, `input`, `output`, `rotations`                         |
| `atum:spinning_wheel_ore` | `name`, `input` (un nombre de mineral), `output`, `rotations`  |

Los puentes `_ore` toman como texto de `input` un nombre del diccionario de minerales, como `ingotIron`, y comparten la lista de su puente sencillo; los dos tipos se leen y se quitan por `input` y `output`.

### Better With Addons

Los puentes de Better With Addons solo se cargan cuando Better With Addons está instalado. Dos de ellos necesitan además un módulo de Better With Mods: `betterwithaddons:packing` y `betterwithaddons:spindle` necesitan el módulo CondensedOutputs de Better With Mods, y un puente cuya clase falta se registra y se omite.

```json
{
  "bridge": "betterwithaddons:sand_net",
  "add": [
    { "outputs": ["minecraft:gold_nugget", "minecraft:flint"], "input": "minecraft:gravel", "sand": 2 }
  ]
}
```

| Puente                           | Claves                                |
| -------------------------------- | ------------------------------------- |
| `betterwithaddons:drying_box`    | `input`, `output`                     |
| `betterwithaddons:soaking_box`   | `input`, `output`                     |
| `betterwithaddons:tatara`        | `input`, `output`                     |
| `betterwithaddons:fire_net`      | `outputs`, `input`, `sand?`           |
| `betterwithaddons:sand_net`      | `outputs`, `input`, `sand?`           |
| `betterwithaddons:water_net`     | `outputs`, `input`, `sand?`           |
| `betterwithaddons:infuser`       | `recipe`, `spirits`                   |
| `betterwithaddons:transmutation` | `input`, `spirits`, `output`          |
| `betterwithaddons:packing`       | `output`, `jeiOutput?`, `input`       |
| `betterwithaddons:spindle`       | `outputs`, `input`, `consumesSpindle` |
| `betterwithaddons:lure_tree`     | `stack`, `amount`                     |
| `betterwithaddons:rotting`       | `match`, `time`, `baseName`, `rotted` |

`input` es un ítem, un nombre `#ore` o ítems unidos por `|`. `outputs` es una lista de ítems. `spirits`, `sand`, `amount` y `time` son números enteros, y `consumesSpindle` es true o false. `recipe` del infuser es una receta de crafteo en el formato compartido del tipo `crafting`. `output` de `betterwithaddons:packing` es un estado de bloque, un nombre de bloque con propiedades opcionales como en `minecraft:stone[variant=granite]`, y `jeiOutput` es un ítem que se muestra en JEI. `betterwithaddons:lure_tree` no tiene output, así que un `remove` nombra la comida como `input`. `betterwithaddons:rotting` toma `match` como el ítem que se pudre, `baseName` como un nombre para la etapa de podredumbre y `rotted` como el ítem en que se convierte.

### The Betweenlands

Los puentes de The Betweenlands solo se cargan cuando The Betweenlands está instalado. Sus ids usan el id de mod `thebetweenlands`.

```json
{
  "bridge": "thebetweenlands:purifier",
  "add": [
    { "output": "minecraft:iron_ingot", "input": "minecraft:iron_ore" }
  ]
}
```

| Puente                             | Claves                                           |
| ---------------------------------- | ------------------------------------------------ |
| `thebetweenlands:animator`         | `input`, `fuel`, `life`, `result`                |
| `thebetweenlands:compost`          | `amount`, `time`, `input`                        |
| `thebetweenlands:crab_pot_bubbler` | `output`, `input`                                |
| `thebetweenlands:crab_pot_silt`    | `output`, `input`                                |
| `thebetweenlands:druid_altar`      | `input1`, `input2`, `input3`, `input4`, `output` |
| `thebetweenlands:pestle_mortar`    | `output`, `input`                                |
| `thebetweenlands:purifier`         | `output`, `input`                                |
| `thebetweenlands:smoking_rack`     | `output`, `time`, `input`                        |
| `thebetweenlands:steeping_pot`     | `output`, `fluid`, `input`, una lista de ítems   |

Todos los ítems se escriben como `stack`; `fluid` es un fluido con una cantidad opcional. `amount`, `fuel`, `life` y `time` son números enteros. El animator se quita por `input` o `result`, el puente compost solo por `input`, y los demás por `input` o `output`.

### Quarry Plus

`quarryplus:workbench` solo se carga cuando Quarry Plus está instalado y usa el adaptador `quarryplus_native`.

```json
{
  "bridge": "quarryplus:workbench",
  "add": [
    { "name": "mypack:iron_block_craft", "output": "minecraft:iron_block", "energy": 4000, "inputs": ["minecraft:iron_ingot 0*9"] }
  ]
}
```

`name` es el nombre de la receta; sin un `:` va al espacio de nombres `rdpl`. `output` es un ítem y `energy` un número mayor que 0. `inputs` es una lista de uno o más ítems o nombres `#ore`, uno por ranura. Un ítem lleva su cantidad como `minecraft:iron_ingot 0*9`, un nombre de mineral como `#ingotIron*9`; una cantidad omitida es 1. Un `remove` por `input` o `output` funciona.

### Astral Sorcery

Los puentes de Astral Sorcery solo se cargan cuando Astral Sorcery está instalado. La mayoría son puentes sencillos que declaran sus claves en el archivo del puente. El altar, las constelaciones, el efecto del mapa de constelaciones, el árbol de perks, los cuatro puentes de probabilidad de mineral y el puente de investigación pasan por el adaptador `astralsorcery_native`, así que sus archivos de puente nombran una `machine` en lugar de `class`, `add` y `list`. Estos son los límites conocidos:

- Cada cambio de Astral también debe estar en el pack del cliente: el diario, JEI y los ids de receta vienen del registro del propio cliente, y ningún paquete los sincroniza.
- Los cambios de infusión reasignan los ids de receta guardados en los altares de infusión colocados.
- La infusión no puede fijar «consume multiple».
- El `constellation` de la transmutación de luz solo acepta constelaciones mayores.
- Las adiciones al altar no pueden fijar un tiempo de fabricación, y los cambios del altar no pasan a JEI.
- Los cambios de investigación solo funcionan en un cliente; un servidor dedicado registra una línea y los omite.
- `/rdpl reload` en un servidor dedicado no llega a los clientes. Tras un cambio de constelación o de árbol de perks, reinicia el servidor y los clientes.

```json
{
  "bridge": "astralsorcery:infusion",
  "remove": [
    { "output": "minecraft:emerald" }
  ],
  "add": [
    { "output": "mypack:star_crystal", "input": "minecraft:quartz", "consumptionChance": 0.5 }
  ]
}
```

| Puente                                      | Máquina                                             | Claves de entrada                                                                                                                                                                                                                  |
| ------------------------------------------- | --------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `astralsorcery:altar`                       | Altar de luz estelar (adaptador)                    | `tier`, uno de `discovery`, `attunement`, `constellation` o `trait`; `id`; `output`; `rows`; `key`; `outer`, opcional; `starlight`, opcional; `constellation`, opcional; `attunement_slots`, `constellation_slots` y `trait_slots` |
| `astralsorcery:chalice_interaction`         | Interacción de cáliz con líquidos                   | `probability`, un número entero; `fluid1` y `fluid2`, nombres de fluido; `action`, un objeto con `chance1`, `chance2` y `result`                                                                                                   |
| `astralsorcery:fountain`                    | Fuente                                              | `fluid`, un nombre de fluido; `rarity`, un número entero; `guaranteedAmount`, un número entero; `additionalRandomAmount`, un número entero                                                                                         |
| `astralsorcery:grindstone`                  | Piedra de amolar                                    | `recipe`, un objeto con `input`, un ítem; `output`, un ítem; `chance`, un número entero; `doubleChance`, un número                                                                                                                 |
| `astralsorcery:infusion`                    | Infusión estelar                                    | `output`, un ítem; `input`, un ítem; `consumptionChance`, opcional, un número; `chalices`, opcional, `true` o `false`                                                                                                              |
| `astralsorcery:infusion_low`                | Infusión de bajo consumo                            | `output`, un ítem; `input`, un ítem; `consumptionChance`, opcional, un número; `chalices`, opcional, `true` o `false`                                                                                                              |
| `astralsorcery:light_transmutation`         | Transmutación de luz                                | `transmutation`, un objeto con `input`, un estado de bloque; `output`, un estado de bloque; `cost`, un número; `constellation`, opcional, el nombre de una constelación mayor                                                      |
| `astralsorcery:lightwell`                   | Pozo de luz                                         | `catalyst`, un ítem; `fluid`, un nombre de fluido; `productionMultiplier` y `shatterMultiplier`, números; `color`, un objeto con `rgb`                                                                                             |
| `astralsorcery:constellation_map_effect`    | Efecto del mapa de constelaciones (adaptador)       | `constellation`; `enchantments`, una lista de `enchantment`, `min`, `max` y `ignoreCompatibility` opcional; `potions`, una lista de `potion`, `min` y `max`                                                                        |
| `astralsorcery:aevitas_ore_perk`            | Mejora de mineral de Aevitas (adaptador)            | `ore`; `weight`, un número entero                                                                                                                                                                                                  |
| `astralsorcery:mineralis_ritual`            | Ritual de Mineralis (adaptador)                     | `ore`; `weight`, un número entero                                                                                                                                                                                                  |
| `astralsorcery:treasure_shrine`             | Santuario del tesoro (adaptador)                    | `ore`; `weight`, un número entero                                                                                                                                                                                                  |
| `astralsorcery:perk_void_trash_replacement` | Mejora de reemplazo de basura del vacío (adaptador) | `ore`; `weight`, un número entero                                                                                                                                                                                                  |
| `astralsorcery:research`                    | Nodos de investigación (adaptador)                  | ver Investigación de Astral Sorcery                                                                                                                                                                                                |
| `astralsorcery:constellation`               | Constelaciones y objetos de firma (adaptador)       | ver Constelaciones de Astral Sorcery                                                                                                                                                                                               |
| `astralsorcery:perk_tree`                   | Árbol de perks (adaptador)                          | ver Árbol de perks de Astral Sorcery                                                                                                                                                                                               |

### Constelaciones de Astral Sorcery

`astralsorcery:constellation` añade y quita constelaciones completas y sus objetos de firma, los objetos que van en el papel de constelación y en la capa.

```json
{
  "bridge": "astralsorcery:constellation",
  "remove": [
    { "input": "astralsorcery.constellation.bootes" },
    { "input": "astralsorcery.constellation.discidia.signature" }
  ],
  "add": [
    {
      "type": "major",
      "name": "square",
      "color": "0xE01903",
      "connections": [[12, 2, 2, 2], [12, 12, 12, 2], [2, 12, 12, 12], [2, 2, 2, 12]],
      "signature": ["minecraft:diamond", "#gemEmerald"]
    },
    {
      "type": "minor",
      "name": "slow",
      "connections": [[10, 5, 5, 5], [5, 10, 5, 5]],
      "phases": ["FULL", "NEW"]
    },
    { "constellation": "astralsorcery.constellation.discidia", "signature": ["minecraft:gold_ingot"] }
  ]
}
```

Una entrada de add con `type` crea una constelación. Una entrada de add con `constellation` da objetos de firma a una que ya existe.

| Clave           | Valor                                                                                                                                        |
| --------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`          | `major`, `weak` o `minor`                                                                                                                    |
| `name`          | Letras minúsculas, dígitos y guiones bajos. El nombre completo pasa a ser `astralsorcery.constellation.<name>`                               |
| `connections`   | Las líneas, cada una `[x1, y1, x2, y2]` con números enteros de 0 a 29. Cada extremo es una estrella, y una línea une dos estrellas distintas |
| `stars`         | Opcional. Más estrellas, cada una `[x, y]` de 0 a 29                                                                                         |
| `color`         | Opcional. Un número entero, o texto como `0xE01903` o `#E01903`                                                                              |
| `phases`        | Solo `minor`, y obligatorio ahí. Una lista de `FULL`, `WANING3_4`, `WANING1_2`, `WANING1_4`, `NEW`, `WAXING1_4`, `WAXING1_2` y `WAXING3_4`   |
| `signature`     | Una lista de objetos: `modid:item`, `modid:item:meta`, `#oreName` o `~fluid`. Opcional en una constelación nueva                             |
| `constellation` | El nombre completo de la constelación que recibe los objetos de firma                                                                        |

En `remove`, el `input` es un nombre completo de constelación; un nombre completo seguido de `.signature`, que quita todos sus objetos de firma; o un objeto, que quita los objetos de firma que lo aceptan.

Da a una constelación nueva estas claves de idioma: `astralsorcery.constellation.<name>` para su nombre y `astralsorcery.constellation.<name>.info` para su línea de tema. El diario también muestra `.effect`, `.enchantments`, `.capeeffect`, `.ritual` y `.trait` tras el mismo nombre cuando existen.

Estos son los límites:

- Una constelación `weak` o `major` nueva se puede descubrir y sintonizar, pero no tiene ritual, efecto de capa ni perk raíz. Un pedestal de ritual con su cristal no hace nada.
- Añadir o quitar una constelación cambia en qué noches aparece cada constelación, también en los mundos existentes.
- Quitar una constelación desintoniza para siempre a los jugadores sintonizados con ella. Sus cristales de recolector desaparecen sin soltar nada, y los papeles de esa constelación se convierten en otra constelación. Lo que los jugadores descubrieron se conserva y vuelve si la constelación se añade de nuevo.
- Nunca añadas de nuevo un nombre quitado con el otro tipo, `minor` en lugar de `weak` o `major`, o al revés: sus cristales hacen que el juego se cierre.
- Nunca quites todas las constelaciones `weak` y `major`: la mejora de cristales necesita al menos una.
- Un cambio de objetos de firma reescribe las recetas del papel de constelación y de la capa, y el diario. Las demás recetas del altar conservan sus objetos.
- Tras una recarga, un mundo con `doDaylightCycle` desactivado no tiene ninguna constelación en el cielo hasta que se vuelva a activar la regla.

### Árbol de perks de Astral Sorcery

`astralsorcery:perk_tree` quita perks, y sus entradas de add hacen cada una una operación, indicada por `op`.

```json
{
  "bridge": "astralsorcery:perk_tree",
  "remove": [
    { "input": "astralsorcery.mec_inc_ms_2" }
  ],
  "add": [
    { "op": "disable", "perk": "astralsorcery:key_reach" },
    { "op": "modify", "perk": "astralsorcery:med_inc_ms", "multiplier": 2.0 },
    { "op": "move", "perk": "astralsorcery:magnet_ats_reach", "x": 30, "y": 30 },
    { "op": "connect", "perk": "astralsorcery:med_inc_ms", "to": "astralsorcery:magnet_ats_reach" },
    { "op": "disconnect", "perk": "astralsorcery:med_inc_ms", "to": "astralsorcery:not_vic_dodge_ms" },
    {
      "op": "add",
      "perk": "mypack:swift",
      "x": 40,
      "y": 12,
      "connect": ["astralsorcery:med_inc_ms"],
      "modifiers": [{ "type": "astralsorcery.movespeed", "mode": "added_multiply", "value": 0.1 }]
    },
    { "op": "levels", "cap": 5, "xp": [200, 250, 300, 350, 400] }
  ]
}
```

| `op`                     | Claves                                                                                                                                                                                                                                                                    |
| ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `disable`                | `perk`. El perk se queda en el árbol y sus bonificaciones de atributo dejan de aplicarse                                                                                                                                                                                  |
| `modify`                 | `perk`; `multiplier`, de 0.001 a 1000, multiplica lo que da el perk                                                                                                                                                                                                       |
| `move`                   | `perk`; `x` e `y`, números enteros de -1000 a 1000, un punto que ningún otro perk ocupa                                                                                                                                                                                   |
| `connect` o `disconnect` | `perk` y `to`, los dos perks                                                                                                                                                                                                                                              |
| `add`                    | `perk`, el id nuevo con tu espacio de nombres; `x` e `y`; `connect`, una lista de al menos un perk; `modifiers`, una lista de `type`, un atributo como `astralsorcery.movespeed`; `mode`, uno de `addition`, `added_multiply` o `stacking_multiply`; y `value`, un número |
| `levels`                 | `cap`, el nivel de perk más alto, de 1 a 100; `xp`, la experiencia que cuesta cada nivel, un número entero por nivel. Cualquiera de los dos puede omitirse                                                                                                                |

En `remove`, escribe el id del perk con un punto en lugar de los dos puntos, `astralsorcery.mec_inc_ms_2`, ya que un texto con dos puntos se lee como un ítem. Un `output` de `base`, `root`, `major`, `key`, `epiphany` o `focus` quita todos los perks de ese tipo.

Da a un perk nuevo las claves de idioma `perk.<namespace>.<path>.name` y `perk.<namespace>.<path>.desc`.

Estos son los límites:

- `disable` no detiene el efecto especial de un perk clave ni de un perk raíz. Quita el perk para detener también ese efecto.
- Un perk quitado sale del progreso de un jugador cuando el servidor o el mundo se vuelven a iniciar, y su punto regresa. No se le devuelve si el perk vuelve. Los puntos libres de un perk de epifanía quitado se conservan.
- Los jugadores sintonizados con una constelación cuyo perk raíz se quita no tienen punto de partida en el árbol.
- Un límite de nivel más bajo no quita perks, pero un jugador por encima de él no puede gastar puntos hasta que sus puntos vuelvan a estar por encima de cero.
- Tras una recarga, los jugadores del mundo vuelven a entrar para ver el cambio. En un mundo de un jugador, vuelve a entrar antes de desbloquear otro perk. Un jugador que ya tiene un perk creado con `add` conserva sus valores antiguos hasta que el servidor o el mundo se reinicien.

### Investigación de Astral Sorcery

`astralsorcery:research` quita, añade, mueve y enlaza los nodos del diario. En `remove`, el `input` es el nombre de un nodo.

```json
{
  "bridge": "astralsorcery:research",
  "remove": [
    { "input": "CPAPER" }
  ],
  "add": [
    {
      "name": "MY_NODE",
      "tab": "discovery",
      "x": 3,
      "z": 4,
      "icon": "minecraft:pumpkin",
      "pages": [
        { "type": "text", "key": "mypack.journal.my_node.1" },
        { "type": "empty" },
        { "type": "discovery", "output": "astralsorcery:blockaltar 1" }
      ],
      "connections": ["ALTAR1"]
    },
    { "op": "move", "name": "SOOTYMARBLE", "x": 5, "z": 4 },
    { "op": "connect", "from": "MY_NODE", "to": "SOOTYMARBLE" },
    { "op": "disconnect", "from": "SHRINES", "to": "WAND" }
  ]
}
```

| `op`                     | Claves                                                                                                                                                                                                                                                                                       |
| ------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `node`, o sin `op`       | `name`, nuevo y único; `tab`, uno de `discovery`, `exploration`, `attunement`, `constellation`, `radiance` o `brilliance`; `x` y `z`, números enteros de -100 a 100, un lugar que ningún otro nodo ocupa; `icon`, un ítem, o `texture`; `pages`; `connections`, opcional, una lista de nodos |
| `move`                   | `name`, `x` y `z`                                                                                                                                                                                                                                                                            |
| `connect` o `disconnect` | `from` y `to`, los dos nodos                                                                                                                                                                                                                                                                 |

Una `texture` es un objeto con `location`, uno de `items`, `blocks`, `gui`, `misc`, `models`, `effect` o `environment`, y `name`, un archivo en `assets/astralsorcery/textures/<location>/` sin `.png`. `rows` y `columns`, dados juntos, leen el archivo como hoja de sprites.

| `type` de página                                     | Muestra                                                                             |
| ---------------------------------------------------- | ----------------------------------------------------------------------------------- |
| `text`                                               | El texto de la clave de idioma en `key`. `<NL>` en el texto empieza una línea nueva |
| `empty`                                              | Nada                                                                                |
| `discovery`, `attunement`, `constellation` o `trait` | La receta de altar de ese nivel que fabrica `output`, un ítem                       |

El título de un nodo nuevo es la clave de idioma `research.<NAME>.name`. Para reemplazar un nodo, quítalo y añade uno con el mismo nombre en el mismo archivo. Tras una recarga, vuelve a abrir la pestaña para ver el cambio.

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
  "data": { "name": "quest.stage", "atLeast": 2 },
  "worn": "mypack:miner_helmet",
  "gate": "mypack:deep_mine",
  "names": ["minecraft:diamond_pickaxe", "thermalfoundation:*"],
  "namespaces": ["tconstruct"],
  "outputs": ["minecraft:diamond_sword", "#ingotCopper"],
  "regex": ["^tconstruct:.*_pickaxe$"],
  "message": "Join the miners team to craft this",
  "tooltip": "Reserved for the miners team"
}
```

| Clave                       | Obligatorio | Valor                    | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| --------------------------- | ----------- | ------------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                  | no          | lista de cadenas         | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                                                                                                                                                                                                                                    |
| `advancement`               | no          | `namespace:path`         | ninguno     | El logro que necesita un jugador para poder fabricar con estas recetas. Un bloqueo necesita este o una condición de equipo o puntuación (`team`, u `objective` con `scoreAtLeast`); si se fijan ambos, el jugador necesita los dos. Un archivo con ninguno de los dos se omite y el registro lo indica                                                                                                                                                                                                  |
| `names`                     | no          | lista                    | ninguno     | Nombres de recetas que se retienen. Un `*` final coincide con todos los nombres que empiezan por ese texto, como `thermalfoundation:*`                                                                                                                                                                                                                                                                                                                                                                  |
| `namespaces`                | no          | lista                    | ninguno     | Todas las recetas de estos espacios de nombres                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `outputs`                   | no          | lista de nombres de ítem | ninguno     | Todas las recetas que fabrican alguno de estos ítems. Un nombre que empieza por `#` es un nombre del diccionario de minerales y coincide con cada receta cuyo resultado está en él                                                                                                                                                                                                                                                                                                                      |
| `inputs`                    | no          | lista de nombres de ítem | ninguno     | Todas las recetas con un ingrediente en el que encaja alguno de estos ítems. Un nombre que empieza por `#` es un nombre del diccionario de minerales                                                                                                                                                                                                                                                                                                                                                    |
| `groups`                    | no          | lista de cadenas         | ninguno     | Cada receta cuyo `group` es uno de estos valores                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `regex`                     | no          | lista de cadenas         | ninguno     | Una expresión regular de Java que coincide con cualquier parte del nombre de la receta (se busca, no es coincidencia completa; ánclala con `^` y `$`)                                                                                                                                                                                                                                                                                                                                                   |
| `match`                     | no          | `any` o `all`            | `any`       | `any`: una receta queda bloqueada cuando coincide cualquier clave listada. `all`: solo cuando coinciden todas las claves listadas; dentro de una misma clave basta con cualquiera de sus valores. Cualquier otro valor registra una línea y no selecciona nada, así que el archivo se omite                                                                                                                                                                                                             |
| `types`                     | no          | lista                    | ninguno     | En 1.12.2 nombra tipos de receta: `minecraft:crafting` (con forma y sin forma), `minecraft:smelting`, un id de puente como `ie:crusher`, o un patrón como `ie:*`. Con `match` en `any`, selecciona tipos completos; con `all`, restringe las demás claves a los tipos listados                                                                                                                                                                                                                          |
| `paths`                     | no          | lista                    | ninguno     | No disponible en 1.12.2, que lee los ingredientes del objeto de receta. El registro lo indica una vez por archivo y la clave se ignora                                                                                                                                                                                                                                                                                                                                                                  |
| `team`, `notTeam`           | no          | texto o lista            | ninguno     | El equipo del marcador en el que el jugador debe estar (uno de ellos, en una lista), o en el que no debe estar. `anyTeam` (`true`) exige que el jugador esté en algún equipo, y `tag` exige cada etiqueta de marcador indicada, puesta con `/tag`, de modo que una fase de `RdplApi` pueda abrir el bloqueo                                                                                                                                                                                             |
| `scoreOf`                   | no          | `player` o `team`        | `player`    | De quién lee `objective` la fila: la del propio jugador, o la fila del equipo del jugador, que es donde los archivos de puntuación escriben los totales de equipo                                                                                                                                                                                                                                                                                                                                       |
| `anyTeam`, `tag`            | no          | booleano, lista          | ninguno     | Véase la fila de `team`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `objective`, `scoreAtLeast` | no          | texto, entero            | ninguno     | La puntuación del jugador en el objetivo debe ser al menos esta. Hacen falta los dos                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `dietAtLeast`               | no          | entero, 1 o más          | ninguno     | Las comidas recordadas del jugador contienen al menos esta cantidad de alimentos distintos o, con `dietCount` en `lifetime`, cada alimento que el jugador haya comido alguna vez. Necesita un archivo de variedad de comida, o nunca se cumple                                                                                                                                                                                                                                                          |
| `dietCount`                 | no          | `memory`, `lifetime`     | `memory`    | Qué cuenta `dietAtLeast`: las comidas recordadas, o cada alimento distinto que el jugador haya comido alguna vez                                                                                                                                                                                                                                                                                                                                                                                        |
| `data`                      | no          | objeto o lista           | ninguno     | Comprobaciones de datos sincronizados que el jugador debe cumplir, escritas como el `data` de una puerta de aparición. Deben cumplirse todas. Cualquiera de `data`, `worn` y `gate` también cuenta como condición para un bloqueo sin `advancement`                                                                                                                                                                                                                                                     |
| `worn`                      | no          | nombre de ítem           | ninguno     | Un ítem que el jugador debe llevar en una ranura de armadura, o en una ranura de Baubles cuando Baubles está instalado                                                                                                                                                                                                                                                                                                                                                                                  |
| `gate`                      | no          | id de puerta             | ninguno     | Una [puerta](06-the-world-2.md#puertas) que el jugador debe tener desbloqueada. Una puerta que nada define nunca se abre                                                                                                                                                                                                                                                                                                                                                                                |
| `message`                   | no          | texto                    | ninguno     | Se muestra encima de la barra rápida a un jugador cuya receta bloquea este bloqueo. Como máximo una vez cada 2 segundos por jugador y archivo. Un bloqueo sin él bloquea en silencio, como antes                                                                                                                                                                                                                                                                                                        |
| `tooltip`                   | no          | texto                    | ninguno     | Una línea añadida a la descripción de un ítem que este archivo selecciona mediante `outputs`, mientras el equipo del jugador o una puntuación que conoce el cliente hace fallar el bloqueo. Los bloqueos que seleccionan por `names`, `namespaces`, `regex`, `inputs` o `groups` no muestran descripción, ya que una descripción conoce el ítem, no la receta. Con `match` en `all`, un bloqueo que lista `outputs` junto con otra clave tampoco muestra ninguna, aunque la fabricación sigue bloqueada |

Un jugador sin el logro ve una casilla de resultado vacía para una receta que coincide, en una mesa de trabajo, en la cuadrícula 2x2 del inventario y cuando el libro de recetas rellena la cuadrícula; quien tiene el logro fabrica como de costumbre. Los hornos, los yunques y los fabricadores automáticos no se retienen. Varios archivos se acumulan, y una receta que coincide con dos archivos necesita ambos logros. Un archivo que no selecciona ninguna receta se omite, y el registro lo indica. Un archivo que nombra un logro que ningún pack define bloquea a todos, y el registro lo indica al arrancar el servidor y tras un refield. JEI oculta al jugador las recetas de fabricación que un bloqueo le impide hacer, y las vuelve a mostrar cuando el bloqueo se abre; el servidor le indica a un cliente con mod qué recetas están bloqueadas, y a un cliente vanilla no se le dice nada. Un archivo con `message` también le explica al jugador el motivo.

## Reglas de fabricación

*fabricación, botín y comercio*

`<namespace>/craft_rules/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Cambia lo que fabrican las recetas de fabricación con nombre, lo que dejan en la cuadrícula y quién puede fabricarlas, por jugador.

```json
{
  "recipes": { "outputs": ["mypack:rune_blade"] },
  "when": { "tag": "smith", "dimensions": "minecraft:overworld", "advancement": "mypack:forge_found" },
  "result": { "copy": ["damage", "enchantments"], "from": "minecraft:iron_sword", "count": 1, "set": "{RuneMark:1b}" },
  "remainders": [
    { "ingredient": "minecraft:stick", "returns": "minecraft:coal" },
    { "ingredient": "minecraft:water_bucket", "returns": "minecraft:bucket", "slot": 1 }
  ],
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

| Clave        | Obligatorio | Valor                                    | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------ | ----------- | ---------------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no          | lista de cadenas                         | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `recipes`    | sí          | objeto                                   | ninguno     | Las recetas de fabricación que cubre la regla, con las mismas claves y `match` que [Eliminación de recetas](#eliminación-de-recetas). Un archivo que no selecciona ninguna receta se omite, y el registro lo indica                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `when`       | no          | objeto                                   | ninguno     | Lo que debe cumplir quien fabrica, todas las claves listadas: las mismas condiciones de jugador que [Bloqueos de recetas](#bloqueos-de-recetas) (`tag`, `objective` con `scoreAtLeast`, `gate` y el resto), más `advancement` y `dimensions` (un nombre como `minecraft:the_nether`, o una lista; basta con que cumpla uno)                                                                                                                                                                                                                                                                                                                                                                                                |
| `result`     | no          | objeto                                   | ninguno     | Cambios en el resultado: `count` (1 o más, nunca por encima del límite de la pila), `copy` (una lista de `damage`, `enchantments`, `name`, `nbt`) con `from` (el ingrediente del que se copian: `armor`, `tool`, `weapon`, `book`, un ítem o un nombre `#` del diccionario de minerales, igual que en `transfer`), y `set` (NBT en forma de texto que se fusiona con el resultado)                                                                                                                                                                                                                                                                                                                                         |
| `remainders` | no          | objeto o lista                           | ninguno     | Lo que deja un ingrediente en la cuadrícula. O bien un objeto, cada clave un nombre de ítem o un nombre `#` del diccionario de minerales y cada valor el ítem que queda, o bien una lista de entradas con un `ingredient`, un ítem `returns` y un `slot` opcional. `slot` es el índice de la cuadrícula desde 0, fila a fila, el índice de ranura propio del inventario de fabricación: de 0 a 8 en una mesa de fabricación y de 0 a 3 en la cuadrícula 2x2 del inventario, así que la ranura 5 no existe allí. La entrada entonces solo se aplica a esa ranura. Sin `slot` se aplica a todas. Una ranura fuera de la cuadrícula en la que se fabrica registra una línea con la regla y la ranura, y esa entrada se ignora |
| `deny`       | no          | texto                                    | ninguno     | Se muestra encima de la barra rápida a un jugador cuyo `when` falla, como máximo una vez cada 2 segundos por jugador y archivo. `card:<id>` muestra esa carta en su lugar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `script`     | no          | texto                                    | ninguno     | Texto de script en línea en lugar de `scriptFile`, nunca los dos. Se ejecuta y devuelve igual que `scriptFile`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `args`       | no          | objeto                                   | ninguno     | Los valores que el script lee como `args`. Un valor que no sea un objeto se registra y se ignora                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `include`    | no          | `scripts/<name>.js` o una lista de ellos | ninguno     | Archivos de script que se ejecutan primero, en el mismo ámbito que el script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `scriptFile` | no          | `scripts/<name>.js`                      | ninguno     | Un script que se ejecuta para un jugador que cumple `when`. Recibe `rdpl`, `player`, `result` (una copia de la pila de resultado) e `inputs` (las pilas de la cuadrícula, un array de copias). Si devuelve una pila de ítems, esa pila pasa a ser el resultado; si devuelve `"cancel"`, la casilla de resultado queda vacía, y cualquier otro valor mantiene el resultado y registra un error                                                                                                                                                                                                                                                                                                                              |

Una regla puede tener solo un script junto a `recipes`, sin otra clave. Un `when` admite las mismas claves de script, y un script de regla de fabricación que devuelve `"cancel"` rechaza la fabricación. El contrato completo del script está en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición).

Un jugador que no cumple `when` ve una casilla de resultado vacía para una receta que coincide, en una mesa de trabajo y en la cuadrícula 2x2 del inventario, y se muestra `deny`; quien la cumple fabrica como de costumbre. La receta va envuelta, así que un clic normal y un clic con Mayús dan el mismo resultado, y un cliente vanilla lo ve en la actualización de la casilla. Una receta que ninguna regla selecciona no se toca. Cuando varias reglas seleccionan una receta, se aplican en el orden de los archivos, y la primera cuyo `when` falla termina la comprobación. La fabricación a través de la cuadrícula propia de otro mod, JEI y la automatización reciben el resultado y los restos cambiados, pero no `when`, `deny` ni el script. Una mesa de trabajo de un mod que no usa la actualización habitual de la cuadrícula vanilla también omite `when`, `deny` y el script, así que fabrica la receta para cualquiera. Las reglas se leen mientras el juego construye sus recetas al arrancar, así que un cambio necesita reiniciar, y la opción `recipes.swaps` de `config` en `false` desactiva la carpeta. El registro lo resume con la línea `Gave N crafting recipe(s) a craft rule`.

## Generadores

*fabricación, botín y comercio*

`<namespace>/for_each/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Un generador escribe archivos del pack a partir de una plantilla, una vez por cada ítem, bloque, entidad, valor o receta que coincida, así que una familia de lingotes necesita un archivo en lugar de una docena. El primer ejemplo crea un ítem de polvo, su receta y su modelo para dos lingotes. El segundo crea una receta a partir de cada receta que encuentra el selector.

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "files": {
    "assets/mypack/items/{ingot.path}_dust.json": {
      "variants": { "{ingot.path}_dust": { "meta": 0 } }
    },
    "assets/mypack/recipes/{ingot.path}_to_dust.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [{ "item": "{ingot.id}", "data": 0 }],
      "result": { "item": "mypack:{ingot.path}_dust", "data": 0 }
    },
    "assets/mypack/models/item/{ingot.path}_dust.json": {
      "parent": "item/generated",
      "textures": { "layer0": "{ingot.id}" }
    }
  }
}
```

```json
{
  "for_each": { "recipes": { "names": ["minecraft:iron_ingot_from_block"] }, "as": "r" },
  "files": {
    "assets/mypack/recipes/{r.name}_twice.json": {
      "type": "minecraft:crafting_shapeless",
      "ingredients": [
        { "item": "{r.result.id}", "data": 0 },
        { "item": "{r.result.id}", "data": 0 }
      ],
      "result": { "item": "minecraft:diamond", "data": 0 }
    }
  }
}
```

Un generador puede crear sus archivos con un script en lugar de una plantilla. El script se ejecuta una vez por coincidencia y lo lee como `match`, con las claves que usan los marcadores, de modo que `{ingot.name}` es `match.name`. Devuelve las rutas y su JSON, y `args` e `include` funcionan como en cualquier definición:

```json
{
  "for_each": { "items": ["minecraft:iron_ingot", "minecraft:gold_ingot"], "as": "ingot" },
  "scriptFile": "scripts/ingot_files.js",
  "args": { "prefix": "mypack" },
  "include": ["scripts/names.js"]
}
```

| Clave                                    | Obligatorio       | Valor                                    | Por defecto | Qué hace                                                                                                                                                                                                    |
| ---------------------------------------- | ----------------- | ---------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                               | no                | lista de cadenas                         | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                        |
| `for_each`                               | sí                | objeto                                   | ninguno     | Sobre qué se recorre, con exactamente uno de `items`, `blocks`, `entities`, `values` o `recipes`, y `as`, el prefijo de los marcadores                                                                      |
| `for_each.items`, `.blocks`, `.entities` | no                | lista de cadenas                         | ninguno     | Los ids que coinciden. Cada entrada es un id, una forma `id@meta`, una expresión regular, `namespace:*` o `#oreName` para un nombre del diccionario de minerales                                            |
| `for_each.values`                        | no                | lista de objetos                         | ninguno     | Una coincidencia por objeto. `{as.<clave>}` lee esa clave del objeto, con puntos para las claves anidadas                                                                                                   |
| `for_each.recipes`                       | no                | selector de recetas                      | ninguno     | Selecciona recetas con las mismas claves que [Eliminación de recetas](#eliminación-de-recetas) y [Bloqueos de recetas](#bloqueos-de-recetas). Un selector nunca selecciona una receta que creó un generador |
| `for_each.as`                            | sí                | texto                                    | ninguno     | El prefijo de los marcadores, `ingot` en `{ingot.id}`                                                                                                                                                       |
| `files`                                  | no, con un script | objeto                                   | ninguno     | Cada clave es una ruta completa del pack, `assets/<namespace>/<carpeta>/<nombre>.json`, y cada valor es la plantilla JSON que se escribe ahí                                                                |
| `script`                                 | no                | texto                                    | ninguno     | Texto de script en línea en lugar de `scriptFile`, nunca los dos. Devuelve un objeto de ruta de salida a JSON, como en el ejemplo de arriba                                                                 |
| `args`                                   | no                | objeto                                   | ninguno     | Los valores que el script lee como `args`. Un valor que no sea un objeto se registra y se ignora                                                                                                            |
| `include`                                | no                | `scripts/<name>.js` o una lista de ellos | ninguno     | Archivos de script que se ejecutan primero, en el mismo ámbito que el script                                                                                                                                |
| `scriptFile`                             | no                | ruta                                     | ninguno     | Un archivo de script, que se ejecuta igual que `script`, en su lugar, nunca los dos. Devuelve un objeto de ruta de salida a JSON, como en el ejemplo de arriba                                              |

Los marcadores se rellenan en cada valor de texto y en cada clave de objeto, así que funcionan en las rutas de archivo y en los nombres dentro de una plantilla.

| Marcador                                                       | Disponible para           | Qué contiene                                                                                                                                                          |
| -------------------------------------------------------------- | ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `{as.id}`                                                      | ítems, bloques, entidades | El id completo, `minecraft:iron_ingot`                                                                                                                                |
| `{as.namespace}`, `{as.path}`                                  | ítems, bloques, entidades | Las dos mitades del id                                                                                                                                                |
| `{as.name}`                                                    | ítems, bloques, entidades | La parte del nombre del id                                                                                                                                            |
| `{as.meta}`                                                    | ítems, bloques            | El valor de metadatos de una entrada `id@meta`                                                                                                                        |
| `{as.<clave>}`                                                 | valores                   | Esa clave del objeto, con puntos para las claves anidadas                                                                                                             |
| `{r.name}`, `{r.id}`, `{r.namespace}`, `{r.path}`, `{r.group}` | recetas                   | El nombre de la receta, su id, las dos mitades del id y su grupo. Aquí `r` es tu `as`                                                                                 |
| `{r.result.id}`, `{r.result.meta}`, `{r.result.count}`         | recetas                   | El resultado de la receta                                                                                                                                             |
| `{r.ingredient}`, `{r.ingredients.N}`                          | recetas                   | El primer ingrediente, y el ingrediente número `N`. Un ingrediente se escribe como `ns:item@meta`, o como `#oreName` para un ingrediente del diccionario de minerales |

Un marcador desconocido omite esa coincidencia con un error en el registro que lo nombra; las demás coincidencias se escriben igual. Una receta cuyo ingrediente es un conjunto de ítems sin relación entre sí deja ese campo fuera, así que una plantilla que lo usa omite esa receta.

Los generadores se ejecutan en cuatro pasadas, en este orden:

| Pasada   | Qué ejecuta                                                                                                                                                   |
| -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| registry | Generadores que coinciden por id, por expresión regular o por `values`. Es la única pasada que puede escribir archivos de `items/` o `blocks/`                |
| tags     | Generadores con cualquier selector `#`. Ven el diccionario de minerales tal como está en el evento de recetas, con los archivos `oredict/` del pack incluidos |
| recipes  | Generadores con `for_each.recipes`                                                                                                                            |
| assets   | Generadores cuyos archivos son todos modelos, texturas, blockstates, lang o sonidos. Se ejecutan solo en el cliente                                           |

Un generador de etiquetas o de recetas que escribe archivos de `items/` o `blocks/` se rechaza entero. En 1.12.2, una expresión regular o `namespace:*` en un generador que crea ítems o bloques solo ve ids de vanilla, porque las definiciones de ítems se cargan antes de que otros mods registren los suyos, así que nombra los ids de otro mod en una lista. Un generador que solo genera assets ve los ids de todos los mods.

Los archivos de recetas en 1.12.2 solo pueden ser de fabricación (`minecraft:crafting_shaped`, `minecraft:crafting_shapeless`, `forge:ore_shaped` o `forge:ore_shapeless`) o un archivo `furnace/`. Cualquier otro tipo se registra como que necesita un puente y se omite.

Los archivos generados actúan como archivos normales del pack para eliminaciones, intercambios, bloqueos y el resto. Un archivo que el pack trae a mano con la misma ruta gana, y el registro lo indica. `/rdplserver dump generated` escribe cada archivo generado en `rdpl_generated/` dentro de la carpeta del servidor, que es la forma más rápida de revisar una plantilla.

Una ruta de script que la pasada no puede escribir, porque no está bajo `assets/<namespace>/<folder>/<name>.json` o su carpeta no se lee en esa pasada, se registra y solo se omite esa ruta; las demás rutas se siguen escribiendo.

`/rdplserver reload` vuelve a ejecutar los generadores. Un cambio en la salida de `items/`, `blocks/`, `recipes/`, `furnace/` u `oredict/` necesita reiniciar, y la línea del registro `Generators reload: <n> file(s) differ from startup, restart needed` indica cuántos archivos son. Los demás datos y los assets se recargan en vivo. Dos líneas de `logs/rdpl.log` muestran lo que se ejecutó: `Generators <pass> pass: <n> file(s) from <m> generator(s), <k> skipped` y `Generators <file id>: for_each.recipes matched <n>`.

## Descripciones emergentes

*ítems, bloques y encantamientos*

`<namespace>/tooltips/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Cada línea es una clave de idioma si los archivos de idioma cargados la tienen, y texto plano si no. Las líneas de un ítem se añaden al final, en gris; las de un encantamiento van justo debajo de su nombre, tanto en un libro encantado como en un ítem encantado. `content.tooltips` en la configuración desactiva la carpeta.

```json
{
  "items": [
    { "item": "mypack:ruby:1", "lines": ["tooltip.mypack.ruby", "Found deep underground. Stage {data:quest.stage|0}."], "when": { "data": { "name": "quest.stage", "atLeast": 1 } } },
    { "item": "mypack:ruby_ring", "lines": ["Hums while you wear the crown."], "when": { "worn": "mypack:crown", "holds": "minecraft:diamond", "advancement": "mypack:quest/ring" } },
    { "item": "#gemRuby", "lines": ["A cut ruby of any mod."] },
    { "item": "minecraft:potion", "potion": "minecraft:healing", "lines": ["Smells of copper and honey."] },
    { "item": "mypack:relic", "clear": true, "lines": ["Nothing is known about it."] },
    { "item": "minecraft:diamond_sword", "regex": "^Attack Damage", "replace": true, "lines": ["Cuts anything."] },
    { "item": "minecraft:iron_sword", "regex": "Durability" }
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

| Clave         | Obligatorio | Valor                    | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------- | ----------- | ------------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`        | sí          | nombre de ítem           | ninguno     | El ítem, o el ítem de un bloque. `:meta` tras el nombre elige una variante, `:*` elige todas, `#name` coincide con todo ítem de ese nombre del diccionario de minerales y `*` coincide con todo ítem. Solo una entrada en `items` lo admite, y una entrada más exacta nunca oculta a una general: cada entrada que coincide añade sus líneas                                                                                                                                                                                                                                                     |
| `potion`      | no          | nombre de tipo de poción | ninguno     | Solo para una entrada de `items`: las líneas se muestran solo en una pila de este tipo de poción, como `minecraft:strong_healing` o `minecraft:water`, de modo que una botella, una arrojadiza o una persistente pueda llevar líneas por tipo. Si se omite, la entrada coincide con lo que coincida su `item`. Un nombre que no es un tipo de poción omite la entrada y lo registra                                                                                                                                                                                                              |
| `enchantment` | sí          | nombre de encantamiento  | ninguno     | El encantamiento que recibe las líneas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `lines`       | sí          | lista de cadenas         | ninguno     | Claves de idioma o texto plano, en orden. Una entrada de `items` con `clear` o `regex` puede omitirla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `shift`       | no          | booleano                 | `false`     | `true`: las líneas solo se muestran mientras el jugador mantiene Mayús, así que un ítem puede llevar una pista corta y el resto a demanda. `false`: siempre se muestran                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `position`    | no          | entero, 0 o más          | ninguno     | Dónde van las líneas. `0` las pone justo debajo del nombre del ítem, o justo debajo del nombre del encantamiento en una entrada de encantamiento; `1` las pone una línea más abajo. Un número más allá del final del tooltip las añade al final. Sin poner, las líneas de ítem van al final y las de encantamiento justo después del nombre. Un número negativo se registra en el log y la entrada se omite                                                                                                                                                                                      |
| `replace`     | no          | booleano                 | `false`     | `true`: la primera de las líneas de la entrada ocupa el lugar de la línea que ya está en `position`, y las demás se añaden después. `false`: las líneas se añaden sin quitar nada. Necesita `position`: sin él el log lo dice y las líneas se añaden al final. No se reemplaza nada cuando `position` está más allá del final del tooltip                                                                                                                                                                                                                                                        |
| `clear`       | no          | booleano                 | `false`     | Solo una entrada de `items`. `true`: antes se quita toda línea del tooltip salvo el nombre del ítem, y luego se añaden las líneas de la entrada como de costumbre                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `regex`       | no          | texto                    | ninguno     | Solo una entrada de `items`. Una expresión regular (sintaxis de Java). Se quita toda línea en la que encuentre una coincidencia, nunca el nombre del ítem. Con `replace` en `true`, las líneas de la entrada ocupan el lugar de la primera línea que coincida, y no se añade nada si ninguna coincide. Con `regex` no hace falta `position`. Un patrón no válido se registra con el archivo, el ítem y el patrón, y la clave se ignora                                                                                                                                                           |
| `when`        | no          | objeto                   | ninguno     | Muestra las líneas solo mientras se cumplan las comprobaciones. `data`: una comprobación o una lista, como en [Datos sincronizados](05-creatures-and-hazards-1.md#datos-sincronizados). `worn`: un ítem que el jugador que mira lleva en una ranura de armadura o, con Baubles, en una ranura de Baubles. `holds`: un ítem en cualquiera de las manos. `advancement`: un id de logro que el jugador ha completado. Deben cumplirse todas las claves indicadas, y un ítem de `worn` o `holds` admite `:meta` y `:*` como `item`. Cualquier otra clave se registra en el log y la entrada se omite |

**Borrar y coincidir.** `lines` puede omitirse en una entrada de `items` con `clear` o `regex`. Las líneas existentes se comparan sin sus códigos de formato, así que `regex` ve `Attack Damage`, nunca `§9+7 Attack Damage`, y el patrón puede coincidir en cualquier parte de la línea. Una entrada con `clear` o `regex` se ejecuta después de todos los demás manejadores del cliente con prioridad normal o superior, así que también quita las líneas que otros mods añaden de ese modo, y las del propio pack: líneas de peso, dieta, bloqueo, afijo y engaste, y las de otras entradas para el mismo ítem. Las líneas propias de la entrada se añaden después de la quita. Las demás entradas conservan su lugar como antes. Un mod que añade sus líneas con la prioridad más baja puede ejecutarse después, y sus líneas se quedan. `clear` y `regex` funcionan solo en un cliente que tiene el pack, y no con `vanillaClients` activado.

**Valores del ítem.** Una línea puede mostrar un valor guardado en el ítem que se mira. `{nbt:path}` se sustituye por el valor que se encuentra en esa ruta en la etiqueta propia del ítem, y `{item:path}` hace lo mismo en 1.12.2. La ruta se escribe como nombres separados por puntos, y una parte que es un número entero elige ese lugar de una lista, contando desde 0. Funciona en las claves de idioma y en texto plano por igual.

```json
{
  "items": [
    { "item": "mypack:ruby_ring", "lines": ["Charge {nbt:mypack.charge} of {nbt:mypack.max}", "First gem: {nbt:gems.0.id}"] }
  ]
}
```

Un número se muestra como entero cuando no tiene fracción, y un valor de texto se muestra sin sus códigos de color. Algo que no está, un lugar más allá del final de una lista, o una parte que contiene más de un valor en lugar de un número o un texto no muestra nada. Un `{nbt:}` sin ruta, y un `{nbt:` abierto que nunca se cierra con `}`, se quedan en la línea tal como están escritos, y el vacío se registra en el log.

Una línea puede mostrar un valor sincronizado con `{data:name|fallback}`. El cliente lee los valores sincronizados que le envía el servidor, así que un cliente sin el mod, o un servidor con `vanillaClients` activo, nunca muestra una entrada con `when`, y muestra el respaldo en una línea. Las comprobaciones `worn`, `holds` y `advancement` leen lo que sabe el propio cliente del jugador, así que también necesitan el pack en el cliente, y un `advancement` se muestra una vez que el servidor le ha indicado al cliente que el logro está hecho.

## Puertas de idioma

*entradas de idioma que dependen de una condición*

`<namespace>/langgates/<name>/gate.json`

Una puerta de idioma es un conjunto de entradas de idioma que un pack carga solo mientras se cumple su `requires`, así que un pack puede traer nombres alternativos detrás de una opción del pack, un mod instalado o un archivo. Las entradas van en `<namespace>/langgates/<name>/<lang>.lang`, escritas igual que los archivos de `lang/` pero con solo las entradas que cambian, y `gate.json`, en la misma carpeta, dice cuándo se aplican. El nombre de la carpeta lo eliges tú.

Digamos que un pack tiene la opción `stupidNames` y quiere que `Block A` se llame `Stupid Block!` mientras sea `true`:

    mypack/langgates/stupid_names/gate.json
    mypack/langgates/stupid_names/en_us.lang

```json
{
  "requires": ["config:stupidNames"]
}
```

y `en_us.lang`, en esa carpeta, contiene la entrada cambiada:

    tile.mypack:block_a.name=Stupid Block!

| Clave      | Obligatorio | Valor            | Por defecto       | Qué hace                                                                                                                                                                             |
| ---------- | ----------- | ---------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires` | no          | lista de cadenas | se aplica siempre | Todas las entradas deben cumplirse para que la puerta se aplique. Las mismas entradas que en cualquier definición: un id de mod o un espacio de nombres de pack, `config:` y `file:` |

- El nombre del archivo es el código de idioma, así que `de_de.lang` solo cambia el alemán. Una carpeta con archivos de idioma y sin `gate.json` se ignora, con un aviso.
- Mientras la puerta se cumple, sus entradas se colocan sobre el `lang/<lang>.lang` del mismo espacio de nombres, y una entrada de la puerta gana a la misma clave de ese archivo. Una puerta para un idioma del que el pack no tiene archivo añade las entradas de ese idioma mientras se cumple. Si no se cumple, el archivo base se lee tal cual.
- Cada entrada del `requires` de una puerta debe cumplirse. Para un «o», escribe dos carpetas.
- Las puertas se aplican en el orden de los packs y luego por nombre de carpeta, y la posterior gana la clave. Una puerta cambia el archivo base lo tenga el pack que lo tenga, pero un archivo de idioma en un pack que sobrescribe sigue ganando a una puerta de un pack normal, véase [Packs de recursos: quién gana](01-getting-started.md#packs-de-recursos-quién-gana).
- Las claves de vanilla o de otro mod van en una puerta bajo ese espacio de nombres, por ejemplo `minecraft/langgates/<name>/en_us.lang`. Queda por encima del archivo del propio mod, así que cambia también los nombres del mod.
- Un id de mod en `requires` es aquí una dependencia dura, como en todas partes. Para un texto que debe aparecer solo cuando algo está instalado, usa en su lugar una entrada `file:` o un espacio de nombres de pack.
- Los archivos de idioma se leen al cargar los recursos, así que una puerta que depende de un mod o de un archivo se decide entonces, y F3+T la vuelve a leer. Con una opción `config:`, al pulsar Hecho en la pantalla de opciones del pack los archivos de idioma se recargan al instante, sin aviso de reinicio.
- El idioma se lee solo en el cliente, así que un servidor dedicado ignora la carpeta. Un `<lang>.json` en un pack escrito para 1.20.1, 1.21.1 o 26.x se convierte de vuelta a `.lang`, como los archivos de `lang/`; un pack escrito para 1.12.2 usa solo `.lang`.

## Pociones, tipos de poción y elaboración

*fabricación, botín y comercio*

`<namespace>/potions/*.json`

La ruta del archivo es el nombre de registro del efecto, así que `mypack/potions/ruby_sight.json` registra `mypack:ruby_sight`, que un tipo de poción nombra después.

```json
{
  "name": "effect.mypack.ruby_sight",
  "color": "C0304A",
  "badEffect": false,
  "beneficial": true,
  "instant": false,
  "effectiveness": 0.5,
  "icon": { "x": 0, "y": 0 },
  "iconTexture": "mypack:textures/gui/effects.png",
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40 },
  "breakSpeed": 0.8,
  "attributes": [
    { "attribute": "generic.movementSpeed", "uuid": "91AEAA56-376B-4498-935B-2F7F68070635", "amount": 0.2, "operation": 2 }
  ]
}
```

| Clave           | Obligatorio | Valor                | Por defecto                                                    | Qué hace                                                                                                                           |
| --------------- | ----------- | -------------------- | -------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `name`          | no          | clave de traducción  | `effect.<namespace>.<name>`                                    | Lo que ve el jugador                                                                                                               |
| `color`         | no          | color hexadecimal    | `FFFFFF`                                                       | Color de las partículas                                                                                                            |
| `badEffect`     | no          | booleano             | `false`                                                        | `true`: cuenta como dañino, así que un ojo de araña fermentado lo invierte. `false`: no cuenta como dañino                         |
| `beneficial`    | no          | booleano             | `false`                                                        | `true`: se muestra como un efecto bueno. `false`: no lo es                                                                         |
| `instant`       | no          | booleano             | `false`                                                        | `true`: se aplica una sola vez en lugar de con el tiempo. `false`: se aplica con el tiempo                                         |
| `effectiveness` | no          | decimal              | `0.5`                                                          | Se acepta y se guarda, pero no hace nada: vanilla nunca lo lee                                                                     |
| `icon`          | no          | objeto con `x` e `y` | `0`, `0`                                                       | Dónde se sitúa el icono en la hoja                                                                                                 |
| `iconTexture`   | no          | ruta de textura      | el icono de RDPL, o la hoja de vanilla cuando se define `icon` | Tu propio icono de 18 por 18                                                                                                       |
| `attributes`    | no          | lista de objetos     | ninguno                                                        | `attribute`, `uuid`, `amount` (`0.0`), `operation` (`0`)                                                                           |
| `tickDamage`    | no          | objeto               | ninguno                                                        | Daña a la entidad a un ritmo fijo mientras dura el efecto. Véase [Comportamiento de las pociones](#comportamiento-de-las-pociones) |
| `breakSpeed`    | no          | float, de 0 a 16     | `1.0`                                                          | Multiplicador de la velocidad de extracción por nivel                                                                              |
| `jump`          | no          | float, de 0 a 16     | `1.0`                                                          | Multiplicador de la fuerza de salto por nivel                                                                                      |
| `blocksSprint`  | no          | boolean              | `false`                                                        | `true`: un jugador con el efecto no puede correr                                                                                   |
| `noAI`          | no          | boolean              | `false`                                                        | `true`: un mob con el efecto tiene su IA desactivada hasta que el efecto termina                                                   |

### Comportamiento de las pociones

```json
{
  "tickDamage": { "amount": 1.0, "perAmplifier": 1.0, "every": 40, "halvesPerAmplifier": true,
                  "damageType": "magic", "fireImmuneMultiplier": 2.0, "ignoresHurtTime": false },
  "breakSpeed": 0.8,
  "jump": 0.75,
  "blocksSprint": true,
  "noAI": true
}
```

Estas claves dan a un efecto de pack un comportamiento propio; un efecto sin ellas funciona como antes.

`tickDamage` daña a la entidad cada `every` ticks, contados sobre el tiempo que le queda al efecto, como hacen Veneno y Marchitamiento. Cada golpe es `amount` más `perAmplifier` por cada nivel por encima del primero, multiplicado por `fireImmuneMultiplier` en una entidad que el fuego no puede dañar (blazes, cubos de magma, zombis piglin). Con `halvesPerAmplifier`, cada nivel por encima del primero reduce `every` a la mitad, igual que acelera Veneno. Una criatura que acaba de recibir daño ignora los golpes menores durante medio segundo, así que un `every` menor de 10 pierde golpes a menos que `ignoresHurtTime` sea `true`. A diferencia de Veneno, este daño puede matar. Un tipo de daño de fuego (`lava`, `in_fire`, `on_fire`, `hot_floor`) nunca daña a una entidad que el fuego no puede dañar, así que `fireImmuneMultiplier` necesita otro tipo.

`breakSpeed` y `jump` se multiplican una vez por nivel: `0.8` en el nivel II es 0.8 × 0.8 = 0.64. `jump` escala el salto entero, incluido Impulso, tanto para jugadores como para mobs. Varios de estos efectos se multiplican entre sí. `blocksSprint` detiene la carrera de un jugador en cada tick, igual que lo hace una carga pesada con `sprint` desactivado.

`noAI` desactiva la IA de un mob, igual que lo hace la etiqueta `NoAI`, mientras dure el efecto; los jugadores no se ven afectados. Cuando el efecto se acaba o se elimina, la IA vuelve, a menos que otro efecto `noAI` siga activo en el mob. Un mob que ya tenía `NoAI` lo conserva. Mientras está congelado, el mob lleva la etiqueta de marcador `rdpl_potion_noai`, que RDPL usa para saber qué ha cambiado; no le pongas esa etiqueta tú mismo.

Los saltos y la carrera del jugador se calculan en el ordenador del propio jugador, así que estas claves necesitan RDPL en el cliente, como ya lo necesitan los efectos de pack.

| Clave                             | Obligatorio | Valor                       | Por defecto | Qué hace                                                                                                                                                                                   |
| --------------------------------- | ----------- | --------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `tickDamage.amount`               | no          | float, de 0 a 1000          | `1.0`       | Daño de cada golpe en el nivel I                                                                                                                                                           |
| `tickDamage.perAmplifier`         | no          | float, de 0 a 1000          | `0.0`       | Daño añadido por cada nivel por encima del I                                                                                                                                               |
| `tickDamage.every`                | no          | ticks enteros, de 1 a 72000 | `20`        | Ticks entre golpes                                                                                                                                                                         |
| `tickDamage.halvesPerAmplifier`   | no          | boolean                     | `false`     | `true`: cada nivel por encima del I reduce `every` a la mitad; en 0 golpea en cada tick                                                                                                    |
| `tickDamage.damageType`           | no          | nombre de daño              | `magic`     | `magic`, `wither`, `generic`, `lava`, `in_fire`, `on_fire`, `hot_floor`, `drown`, `fireworks`, o cualquier otro nombre para un daño propio (su mensaje de muerte es `death.attack.<name>`) |
| `tickDamage.fireImmuneMultiplier` | no          | float, de 0 a 100           | `1.0`       | Multiplicador de daño en entidades que el fuego no puede dañar                                                                                                                             |
| `tickDamage.ignoresHurtTime`      | no          | boolean                     | `false`     | `true`: cada golpe entra completo, incluso justo después de otro                                                                                                                           |
| `breakSpeed`                      | no          | float, de 0 a 16            | `1.0`       | Multiplicador de la velocidad de extracción por nivel; `0` detiene la extracción                                                                                                           |
| `jump`                            | no          | float, de 0 a 16            | `1.0`       | Multiplicador de la fuerza de salto por nivel; `0` impide saltar                                                                                                                           |
| `blocksSprint`                    | no          | boolean                     | `false`     | `true`: un jugador con el efecto no puede correr                                                                                                                                           |
| `noAI`                            | no          | boolean                     | `false`     | `true`: un mob con el efecto se queda quieto con su IA desactivada                                                                                                                         |

Un número fuera de su rango se anota en el registro y se usa el valor por defecto.

### Tipos de poción

*pociones, tipos de poción y elaboración*

`<namespace>/potion_types/*.json`

La ruta del archivo es el nombre de registro del tipo de poción, que un ítem `potion_bottle` nombra después en `potionTypes`.

```json
{
  "baseName": "ruby_sight",
  "effects": [
    { "potion": "mypack:ruby_sight", "duration": 3600, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

| Clave      | Obligatorio | Valor            | Por defecto                       | Qué hace                                            |
| ---------- | ----------- | ---------------- | --------------------------------- | --------------------------------------------------- |
| `baseName` | no          | cadena           | el espacio de nombres y el nombre | El nombre a partir del cual se construye la botella |
| `effects`  | sí          | lista de objetos |                                   | Véase más abajo                                     |

Cada efecto acepta `potion` (obligatorio), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) y `showParticles` (`true`).

### Elaboración de pociones

*pociones, tipos de poción y elaboración*

`<namespace>/brewing/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

```json
{
  "brewing": [
    { "input": "minecraft:potion", "ingredient": "mypack:ruby", "output": "mypack:ruby_potion", "requires": ["mypack"] },
    { "from": "minecraft:awkward", "ingredient": "mypack:ruby", "to": "mypack:ruby_tonic" },
    { "from": "minecraft:awkward", "ingredient": "#gemRuby", "to": "minecraft:strong_healing" },
    { "from": "minecraft:awkward", "ingredient": "minecraft:ghast_tear", "to": "minecraft:regeneration", "remove": true }
  ]
}
```

Cada entrada es `input`, `ingredient` y `output`, que transforma un ítem en otro mediante elaboración, o bien `from`, `ingredient` y `to`, que convierte un tipo de poción en otro. `ingredient` es obligatorio en ambos casos.

| Clave        | Significado                                                                                                                                                                         |
| ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `input`      | El ítem que se coloca en los huecos de frascos, junto con `output`                                                                                                                  |
| `output`     | El ítem que sale, junto con `input`                                                                                                                                                 |
| `from`       | El tipo de poción que se introduce, junto con `to`                                                                                                                                  |
| `to`         | El tipo de poción que sale, junto con `from`                                                                                                                                        |
| `ingredient` | El ítem que va en la ranura superior. `#name` admite cualquier ítem de esa entrada del diccionario de minerales                                                                     |
| `requires`   | Mods o packs que deben estar presentes, para que una receta se pueda omitir sin que el archivo quede                                                                                |
| `remove`     | `true` quita la receta que describen `from`, `ingredient` y `to`, o `input`, `ingredient` y `output`, en lugar de añadir una, incluidas las mezclas de vanilla. Por defecto `false` |

Los archivos de elaboración se leen siempre que `content.brewing` esté activado, con o sin `content.potions` y con clientes de vanilla permitidos. Se omite toda receta cuya entrada, ingrediente o salida sea un ítem desactivado. Tras `/rdpl reload`, las recetas que añadió un pack se quitan y se vuelven a añadir desde los archivos tal como están ahora, y las que quitó vuelven primero. Una eliminación solo alcanza a las mezclas y recetas del tipo de poción o de la forma de ítem que nombra, así que una botella cambiada por `splash` o `lingering` no es una receta de elaboración que pueda quitar.

## Encantamientos

*fabricación, botín y comercio*

`<namespace>/enchantments/*.json`

La ruta del archivo es el nombre de registro del encantamiento, así que `mypack/enchantments/venom_edge.json` registra `mypack:venom_edge`. Va en los ítems de su `category` y en cada ítem nombrado en `items`; la mesa de encantamientos lo ofrece, el botín lo lleva y los aldeanos comercian con él como con cualquier otro.

```json
{
  "name": "enchantment.mypack.venom_edge",
  "maxLevel": 3,
  "rarity": "uncommon",
  "slots": ["mainhand"],
  "category": "weapon",
  "items": ["mypack:ruby_blade"],
  "treasure": false,
  "incompatible": ["mypack:solar_edge"],
  "minCost": { "base": 10, "perLevel": 10 },
  "maxCost": { "base": 60, "perLevel": 10 },
  "effects": [
    { "type": "apply_effect", "on": "attack", "potion": "minecraft:wither", "duration": { "base": 100, "perLevel": 60 }, "amplifier": 0 },
    { "type": "damage", "mob": "undead", "amount": { "base": 1.0, "perLevel": 0.5 }, "when": "night" },
    { "type": "attract_items", "radius": 6, "amount": { "base": 0.004, "perLevel": 0.002 } }
  ],
  "requires": ["mypack"]
}
```

| Clave          | Obligatorio | Valor                                                                                                                                      | Por defecto                                   | Qué hace                                                                                                                                               |
| -------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------ | --------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`         | no          | clave de traducción                                                                                                                        | `enchantment.<namespace>.<name>`              | Lo que ve el jugador                                                                                                                                   |
| `maxLevel`     | no          | número entero de 1 a 255                                                                                                                   | `1`                                           | El nivel más alto. Un valor fuera del rango se recorta, con una línea de error                                                                         |
| `rarity`       | no          | `common`, `uncommon`, `rare`, `very_rare`                                                                                                  | `common`                                      | Con qué frecuencia lo eligen la mesa de encantamientos y el botín: peso 10, 5, 2 o 1                                                                   |
| `slots`        | no          | lista de `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn`                                                                    | `["mainhand"]`                                | Dónde debe sostenerse o llevarse el ítem para que el encantamiento cuente. `worn` es una ranura de Baubles                                             |
| `category`     | no          | `all`, `armor`, `armor_head`, `armor_chest`, `armor_legs`, `armor_feet`, `weapon`, `digger`, `fishing_rod`, `breakable`, `bow`, `wearable` | ninguna                                       | Los tipos de ítem que lo admiten. `weapon` son las espadas y `digger` son hachas, picos y palas. `all` son todos los ítems                             |
| `items`        | no          | lista de ids de ítems, o nombres del diccionario de minerales con `#`                                                                      | ninguno                                       | Otros ítems que también lo admiten, o los únicos cuando no hay `category`. `#ingotGold` nombra todos los ítems de ese nombre de mineral                |
| `treasure`     | no          | booleano                                                                                                                                   | `false`                                       | `true`: solo se encuentra como botín o en intercambios, la mesa de encantamientos nunca lo ofrece. `false`: la mesa de encantamientos puede ofrecerlo  |
| `minCost`      | no          | objeto con `base` y `perLevel`                                                                                                             | `11` y `10`                                   | El poder de encantamiento que necesita el nivel                                                                                                        |
| `maxCost`      | no          | objeto con `base` y `perLevel`                                                                                                             | el `base` de `minCost` más 5, y su `perLevel` | El mayor poder de encantamiento con el que el nivel aún aparece                                                                                        |
| `effects`      | no          | lista de objetos                                                                                                                           | ninguno                                       | Lo que hace el encantamiento, véase abajo                                                                                                              |
| `incompatible` | no          | lista de ids de encantamiento                                                                                                              | ninguno                                       | Encantamientos que no pueden compartir ítem con este, en la mesa de encantamientos, el yunque y `/enchant`. Basta con listarlo en uno de los dos lados |
| `requires`     | no          | lista de ids de mods                                                                                                                       | ninguno                                       | Omite el archivo cuando falta alguno de esos mods                                                                                                      |

Un archivo sin `category` ni `items` se omite con una línea de error en el registro, igual que uno sin ranura utilizable. Un id en `items` que ningún mod instalado aporta no hace daño. Los costes siguen `base + perLevel * (level - 1)`.

Cada entrada de `effects` tiene un `type`:

| Tipo            | Claves                                  | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| --------------- | --------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `protection`    | `from`, `amount`, `mode`                | Cuenta como puntos de protección en la armadura puesta, igual que los encantamientos de protección de vanilla. `from` enumera `all`, `fire`, `fall`, `explosion` y `projectile` (si se omite, vale `all`, que omite el daño que ignora la protección). Con `mode` `fraction`, `amount` es una parte del daño recibido que se descuenta (0.01 es el uno por ciento), sumada entre las piezas puestas y limitada a 1, en lugar de puntos de protección |
| `damage`        | `mob`, `amount`                         | Daño extra con el arma, contra mobs `any` (por defecto), `undead`, `arthropod` o `illager`                                                                                                                                                                                                                                                                                                                                                           |
| `attract_items` | `radius`, `amount`                      | Atrae los objetos caídos hacia quien lo sostiene o lo lleva en cada tick. `radius` va en bloques (`4`, de 0.5 a 32), `amount` es la fuerza con la que empuja cada tick, en bloques por tick al cuadrado (la gravedad es 0.04). Los objetos que aún no se pueden recoger se dejan en paz                                                                                                                                                              |
| `apply_effect`  | `on`, `potion`, `duration`, `amplifier` | Da un efecto de poción. `on` es `attack` (lo recibe el mob golpeado, por defecto) o `hurt` (lo recibe el atacante cuando golpean a quien lo lleva). `potion` es obligatorio, `duration` va en ticks (`100`) y `amplifier` va de 0 a 255 (`0`)                                                                                                                                                                                                        |

Una ranura `worn` surte efecto en un ítem de una ranura de Baubles, cuando quien lo lleva golpea o recibe daño: `protection` reduce el daño que recibe quien lo lleva (los puntos de todos los encantamientos puestos suman como máximo 20, cada punto un 4 por ciento, como en vanilla), `damage` añade a lo que causa en cuerpo a cuerpo, y `apply_effect` aplica su poción en `attack` o `hurt`. Sin Baubles no hace nada. Un anillo que protege del fuego y que vale para cualquier ítem, puesto:

```json
{
  "name": "enchantment.mypack.ember_ward",
  "maxLevel": 2,
  "slots": ["worn"],
  "category": "all",
  "items": ["#ingotGold"],
  "effects": [
    { "type": "protection", "from": ["fire"], "amount": { "base": 4, "perLevel": 2 } }
  ]
}
```

`amount` y `duration` usan el mismo par `base` y `perLevel` que los costes, y `protection` redondea ambos hacia abajo a puntos enteros, salvo que `mode` sea `fraction`. Un efecto `protection` en una ranura que no es de armadura, y un `apply_effect` que nombra una poción desconocida, se omiten con una línea de error.

Todo efecto también admite `when`: `always` (por defecto), `day` (hora del mundo de 0 a 12000) o `night` (de 13000 a 23000), leído del reloj del mundo en el que está quien lo lleva. El día son los 24000 ticks propios del mundo, no la duración personalizada de un pack. Un efecto `damage` con `when` está pensado para los ataques de jugadores: un mob que empuñe el ítem puede o no recibirlo. `mode` lo lee solo `protection`, `radius` solo `attract_items`, y un valor fuera de las listas se registra y se usa el valor por defecto.

El registro de encantamientos se guarda con el mundo, igual que las pociones propias. Quitar el pack lleva al servidor por el aviso de entradas que faltan de Forge, que pide una confirmación y hace antes una copia de seguridad del mundo; un servidor dedicado espera a que se confirme, salvo que arranque con `-Dfml.queryResult=confirm`. El id sigue reservado para que ningún otro encantamiento lo ocupe, los ítems lo conservan en su etiqueta, vanilla lo ignora mientras falta el pack, y al devolver el pack vuelve.

Un archivo [ligado al alma](#objetos-ligados-al-alma) también puede nombrar un encantamiento, así que cada pila que lo lleve se queda con el jugador al morir.

## Trabajo en el yunque

*fabricación, botín y comercio*

`<namespace>/anvils/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Cada archivo es un trabajo.

Pon el ítem indicado en la ranura izquierda de un yunque y su ítem `with` en la derecha, y el yunque devuelve el de la izquierda con los encantamientos indicados, o su `result`, por los niveles indicados; se gasta uno de cada uno salvo que un recuento pida más, y el resto de cada pila queda en el yunque. Sacarlo también puede otorgar un logro, y el ítem puede quedar bloqueado para su uso hasta que se consiga ese logro: una espada que solo golpea una vez trabajada.

```json
{
  "item": "minecraft:iron_sword",
  "with": "minecraft:wooden_sword",
  "levels": 3,
  "enchantments": { "minecraft:sharpness": 2 },
  "result": { "item": "minecraft:diamond_sword", "count": 1 },
  "advancement": "mypack:sword_rite",
  "grants": "mypack:sword_rite",
  "locks": true
}
```

Cualquier nombre del diccionario de minerales o `*` también vale para los ítems de la izquierda y la derecha, así que esto admite cualquier tabla y cualquier palo, y bloquea las tijeras hasta que se retire el resultado del trabajo:

```json
{
  "item": "#plankWood",
  "with": "#stickWood",
  "levels": 1,
  "enchantments": { "minecraft:unbreaking": 1 },
  "grants": "mypack:plank_rite",
  "locks": true
}
```

| Clave                                                                       | Obligatorio | Valor                                     | Por defecto       | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                       |
| --------------------------------------------------------------------------- | ----------- | ----------------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`                                                                      | sí          | nombre de ítem, o `{ "item", "count" }`   |                   | Lo que va en la ranura izquierda, y cuántas unidades de ella consume un trabajo, una por defecto; el resto de la pila queda para el siguiente. `{ "item": "minecraft:coal", "count": 8 }` con un `result` de diamante son ocho de carbón por un diamante. Metadatos como `minecraft:dye:4`. También puede ser `#oreName` para cualquier ítem registrado con ese nombre del diccionario de minerales, o `*` para cualquier ítem |
| `with`                                                                      | sí          | nombre de ítem, o `{ "item", "count" }`   |                   | Lo que va en la ranura derecha, y cuántas unidades se gastan, una por defecto: `{ "item": "minecraft:coal", "count": 10 }` pide una pila de al menos diez y se lleva diez. El yunque nunca ofrece nada por un ítem suelto, así que cada trabajo es una pareja. Admite las mismas formas `#oreName`, `*` y de metadatos que `item`                                                                                              |
| `result`                                                                    | no          | nombre de ítem, o `{ "item", "count" }`   | el ítem izquierdo | Lo que sale en lugar del ítem izquierdo, y cuántas unidades, una por defecto, conservando las etiquetas del ítem izquierdo, de modo que un pico de hierro irrompible y diez de carbón pueden devolver uno de diamante irrompible. Los encantamientos van en lo que salga                                                                                                                                                       |
| `levels`                                                                    | no          | entero                                    | `1`               | Los niveles de experiencia que cuesta el trabajo, 1 como mínimo                                                                                                                                                                                                                                                                                                                                                                |
| `enchantments`                                                              | no          | objeto de nombre de encantamiento a nivel | ninguno           | Con qué vuelve el ítem. Un nivel que ya tiene a esa altura o más se deja como está, y si no hay nada que subir el yunque no ofrece nada, salvo que `grants` esté definido                                                                                                                                                                                                                                                      |
| `grants`                                                                    | no          | `namespace:path`                          | ninguno           | Un logro que se consigue al sacar el trabajo. Inclúyelo en `advancements/` con un criterio `impossible`, para que nada más lo otorgue                                                                                                                                                                                                                                                                                          |
| `locks`                                                                     | no          | booleano                                  | `false`           | `true`: hasta que el jugador tenga `grants`, el ítem no se puede blandir contra nada, usar, usar sobre un bloque o una entidad, ni excavar con él; se le informa de qué espera cuando le llega a la mano. Ponerlo en el yunque sigue estando permitido, que es como se desbloquea. `false`: nada queda bloqueado                                                                                                               |
| `advancement`                                                               | no          | `namespace:path`                          | ninguno           | Un logro que el jugador debe tener antes de que se ofrezca el trabajo, así que sin él la ranura de resultado queda vacía. A diferencia de `grants`, que el trabajo otorga, aquí es un requisito previo                                                                                                                                                                                                                         |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no          | igual que las claves `needs` de un ítem   | ninguno           | Las claves de condición, iguales que las `needs` de un ítem: el trabajo solo se ofrece a un jugador que las cumpla                                                                                                                                                                                                                                                                                                             |
| `requires`                                                                  | no          | lista de cadenas                          | ninguno           | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes todos, o se omite el archivo                                                                                                                                                                                                                                                                                                            |

El trabajo de yunque de un mob ignora `advancement` y las claves de condición, ya que un mob no tiene logros ni condición de equipo.

Las reparaciones y combinaciones propias del yunque no se tocan: esto solo responde cuando la izquierda tiene un ítem indicado y la derecha tiene su `with`.

Un mob con `collectsExperience` también gasta aquí sus niveles. Mientras tenga `item` en la mano principal y `with` en la secundaria y tenga `levels` que pagar, camina hasta un yunque a menos de 16 bloques y lo trabaja una vez que está a menos de 3 bloques: los niveles se le descuentan como a un jugador, `with` se consume, el yunque se desgasta como con un jugador, y el resultado acaba en su mano principal. Al pasar sobre un ítem caído que algún trabajo de yunque nombra en `with`, lo recoge en la mano secundaria. `grants` y `locks` solo afectan a los jugadores, así que un mob no obtiene nada de `grants` y ningún bloqueo lo frena.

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

Un archivo con `match` cambia cómo el yunque repara y combina el ítem que nombra. Una clave omitida mantiene la forma vanilla, así que un archivo con solo `match` funciona exactamente como vanilla. El cambio de nombre nunca se toca: su nivel y el coste de trabajo previo que llevan los ítems se siguen sumando a cualquier coste fijado aquí. JEI muestra cada trabajo de yunque de la carpeta `anvils` en una categoría Anvil Work, con la entrada izquierda, la derecha, el resultado y el coste en niveles.

```json
{
  "match": "minecraft:iron_sword",
  "advancement": "mypack:sword_rite",
  "repairWith": "minecraft:iron_ingot",
  "repairPerUnit": 0.5,
  "repairCost": 2,
  "combineCost": { "multiplier": 0.5 },
  "penalty": "none"
}
```

| Clave                                                                       | Obligatorio | Valor                                                               | Por defecto                               | Qué hace                                                                                                                                                                              |
| --------------------------------------------------------------------------- | ----------- | ------------------------------------------------------------------- | ----------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`                                                                     | sí          | nombre de ítem, `#` y un nombre del diccionario de minerales, o `*` |                                           | El ítem de la ranura izquierda al que se aplica la regla. Un nombre de ítem gana a un nombre del diccionario y este a `*`; entre dos del mismo tipo gana el archivo cargado el último |
| `advancement`                                                               | no          | `namespace:path`                                                    |                                           | Un logro que el jugador debe tener antes de que se aplique la regla. Si no se cumple, el yunque responde como en vanilla                                                              |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no          | igual que las claves `needs` de un ítem                             |                                           | Las claves de condición, iguales que las `needs` de un ítem. Si no se cumplen, el yunque responde como en vanilla                                                                     |
| `repairWith`                                                                | no          | nombre de ítem, `#` y un nombre del diccionario de minerales, o `*` | el material de reparación propio del ítem | Lo que lo repara desde la ranura derecha                                                                                                                                              |
| `repairPerUnit`                                                             | no          | número mayor que 0 hasta 1                                          | `0.25`                                    | La parte de la durabilidad total que devuelve cada ítem de reparación                                                                                                                 |
| `repairCost`                                                                | no          | entero de 1 a 32767, o `{ "multiplier": n }`                        | vanilla                                   | Los niveles que cuesta una reparación. Un número sustituye el precio vanilla, y un multiplicador mayor que 0 hasta 100 lo escala, redondeado y como mínimo 1                          |
| `combineCost`                                                               | no          | como `repairCost`                                                   | vanilla                                   | Lo mismo al unir dos de ese ítem                                                                                                                                                      |
| `bookCost`                                                                  | no          | como `repairCost`                                                   | vanilla                                   | Lo mismo con un libro encantado en la ranura derecha                                                                                                                                  |
| `penalty`                                                                   | no          | `"vanilla"`, `"none"` o `{ "factor": n }`                           | `"vanilla"`                               | Cómo crece el coste de trabajo previo con cada uso. Vanilla lo duplica y suma uno, `none` lo deja donde está, y un factor de 0 a 16 lo multiplica y suma uno                          |
| `repair`                                                                    | no          | booleano                                                            | `true`                                    | `true`: el yunque lo repara. `false`: el yunque no lo repara                                                                                                                          |
| `combine`                                                                   | no          | booleano                                                            | `true`                                    | `true`: el yunque une dos de ellos. `false`: el yunque no une dos de ellos; los libros encantados siguen aplicándose                                                                  |
| `requires`                                                                  | no          | lista de cadenas                                                    | ninguno                                   | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes todos, o se omite el archivo                                                                   |

## Afijos y engastes

*fabricación, botín y comercio*

`<namespace>/affixes/*.json`, `<namespace>/gems/*.json`

Los nombres de archivo los eliges tú, solo se leen las carpetas, y varios archivos se acumulan. Un archivo de afijos nombra un ítem y las bonificaciones que puede sacar al azar, y un archivo de gema nombra un ítem que encaja en un engaste.

Un ítem que coincide se sortea una vez, la primera vez que un jugador lo sostiene, y conserva lo que sacó. Con Baubles instalado, un ítem en una ranura de Baubles también se sortea, y un afijo o gema con `"slot": "worn"` cambia el atributo de quien lo lleva mientras el ítem esté en una ranura de Baubles; la bonificación desaparece al sacarlo. En ningún otro sitio cuenta. Las gemas entran en sus engastes en un yunque por los niveles de la gema. El ítem no debe apilarse. Un paquete retirado deja los valores sacados en la pila.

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

| Clave     | Obligatorio | Valor                       | Predeterminado | Qué hace                                                                                      |
| --------- | ----------- | --------------------------- | -------------- | --------------------------------------------------------------------------------------------- |
| `item`    | sí          | nombre de ítem, o `id:meta` |                | El ítem que se tira. No debe apilarse: un ítem apilable es un error y se omite el archivo     |
| `rolls`   | no          | `{ "min", "max" }`          | `1`            | Cuántos afijos distintos saca                                                                 |
| `sockets` | no          | `{ "min", "max" }`          | `0`            | Cuántos engastes para gemas saca                                                              |
| `affixes` | sí          | lista de objetos            |                | Lo que puede sacar, cada entrada como abajo. Una entrada con un atributo desconocido se omite |

Un anillo que sortea una bonificación `worn`:

```json
{
  "item": "mypack:lucky_ring",
  "rolls": { "min": 1, "max": 1 },
  "affixes": [
    { "name": "Hardy", "attribute": "generic.maxHealth", "min": 2.0, "max": 4.0, "operation": 0, "slot": "worn" }
  ]
}
```

Una gema con el mismo `slot` funciona del mismo modo a través de un engaste. El ítem no debe apilarse.

Cada entrada de `affixes` admite:

| Clave       | Obligatorio | Valor                                                                  | Predeterminado | Qué hace                                                                                                                                  |
| ----------- | ----------- | ---------------------------------------------------------------------- | -------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `name`      | no          | texto, o una clave de idioma                                           | ninguno        | La línea que la descripción emergente del ítem muestra para él                                                                            |
| `attribute` | sí          | nombre de atributo                                                     |                | Lo que cambia, como `generic.attackDamage` o `generic.maxHealth`                                                                          |
| `min`       | no          | número                                                                 | `0`            | Lo mínimo que suma                                                                                                                        |
| `max`       | no          | número                                                                 | `min`          | Lo máximo que suma. Valores iguales dan una bonificación exacta, si no se tira entre ambos                                                |
| `operation` | no          | `0`, `1` o `2`                                                         | `0`            | `0` suma al atributo, `1` multiplica su base, `2` multiplica el total                                                                     |
| `slot`      | no          | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn` o `any` | `any`          | La ranura en la que debe estar el ítem para que cuente la bonificación. `worn` cuenta solo mientras el ítem esté en una ranura de Baubles |
| `weight`    | no          | entero                                                                 | `1`            | Qué tan probable es frente a los demás. Los afijos de un ítem son distintos entre sí, elegidos por peso                                   |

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

| Clave       | Obligatorio | Valor                                                                  | Predeterminado              | Qué hace                                                                                                                                                       |
| ----------- | ----------- | ---------------------------------------------------------------------- | --------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`      | sí          | nombre de ítem, o `id:meta`                                            |                             | La gema, que va en la ranura derecha del yunque                                                                                                                |
| `name`      | no          | texto, o una clave de idioma                                           | el nombre propio de la gema | Lo que muestra la descripción emergente cuando la gema está en un engaste. Si se omite, muestra el nombre visible del ítem de la gema en el idioma del jugador |
| `attribute` | sí          | nombre de atributo                                                     |                             | Lo que cambia la gema                                                                                                                                          |
| `amount`    | no          | número                                                                 | `0`                         | Lo que suma                                                                                                                                                    |
| `operation` | no          | `0`, `1` o `2`                                                         | `0`                         | Como en un afijo                                                                                                                                               |
| `slot`      | no          | `mainhand`, `offhand`, `head`, `chest`, `legs`, `feet`, `worn` o `any` | `any`                       | Igual que en un afijo, incluido `worn`                                                                                                                         |
| `levels`    | no          | entero                                                                 | `1`                         | Los niveles de experiencia que cuesta engastar la gema, 1 como mínimo y siempre por debajo del punto de demasiado caro del yunque                              |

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
| `requires`    | no          | lista de cadenas        | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes todos, o se omite el archivo               |

### Cada ítem

```json
{
  "match": "minecraft:shears",
  "enchantable": true,
  "enchantability": 10,
  "enchantments": ["minecraft:efficiency", "minecraft:unbreaking"]
}
```

| Clave            | Obligatorio | Valor                                                               | Por defecto               | Qué hace                                                                                                                                                                              |
| ---------------- | ----------- | ------------------------------------------------------------------- | ------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `match`          | sí          | nombre de ítem, `#` y un nombre del diccionario de minerales, o `*` |                           | El ítem en la mesa. Un nombre de ítem gana a un nombre del diccionario y este a `*`; entre dos del mismo tipo gana el archivo cargado el último                                       |
| `enchantable`    | no          | booleano                                                            | vanilla                   | `true` deja que la mesa acepte un ítem que vanilla rechaza, y `false` rechaza uno que aceptaría                                                                                       |
| `enchantability` | no          | entero, 1 o más                                                     | el propio del ítem        | Lo bien que acepta encantamientos: un valor más alto saca encantamientos más fuertes y más numerosos. En vanilla va de 1 a 25; las herramientas de diamante tienen 10 y las de oro 22 |
| `enchantments`   | no          | lista de nombres de encantamiento                                   | lo que encaja con el ítem | Los únicos encantamientos que la mesa puede sacar para él, encajen o no de otro modo                                                                                                  |
| `requires`       | no          | lista de cadenas                                                    | ninguno                   | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes todos, o se omite el archivo                                                                   |

Un ítem que se vuelve encantable sin tener encantabilidad propia necesita también `enchantability`, o nunca saldrá nada para él.

### La mesa entera

```json
{
  "enchantLevels": [5, 15, 30],
  "enchantCosts": [1, 2, 3],
  "lapisCosts": [1, 2, 3],
  "shelfCap": 20,
  "shelfPower": 1.5,
  "advancement": "mypack:enchanter_rite",
  "keepLapis": true
}
```

| Clave                                                                       | Obligatorio | Valor                                   | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                |
| --------------------------------------------------------------------------- | ----------- | --------------------------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enchantLevels`                                                             | no          | lista de 3 enteros, cada uno 1 o más    | al azar     | El nivel que pide cada ranura, de arriba abajo, en lugar del sorteado; sus encantamientos se sortean también a ese nivel                                                                                                                                                                                                                |
| `enchantCosts`                                                              | no          | lista de 3 enteros, cada uno 0 o más    | `[1, 2, 3]` | Los niveles que quita cada ranura al elegirla                                                                                                                                                                                                                                                                                           |
| `lapisCosts`                                                                | no          | lista de 3 enteros, cada uno 1 o más    | `[1, 2, 3]` | El lapislázuli que quita cada ranura al elegirla, que debe estar en la mesa                                                                                                                                                                                                                                                             |
| `shelfCap`                                                                  | no          | entero, 0 o más                         | `15`        | Cuántas librerías cuentan como máximo                                                                                                                                                                                                                                                                                                   |
| `shelfPower`                                                                | no          | número de 0 a 16                        | `1`         | Cuánto cuenta cada librería, redondeado sobre el total                                                                                                                                                                                                                                                                                  |
| `keepLapis`                                                                 | no          | booleano                                | `false`     | `true` hace que el lapislázuli puesto en la mesa se quede ahí al cerrar la pantalla, se muestre al siguiente jugador que la abra y se suelte al romper la mesa. Un segundo jugador que la abra mientras otro la tiene abierta encuentra la ranura vacía. `false`: el lapislázuli no se queda y vuelve al jugador al cerrar la pantalla. |
| `advancement`                                                               | no          | `namespace:path`                        | ninguno     | Un logro que el jugador debe tener para usar la mesa. Si no lo tiene, el clic de encantar no hace nada                                                                                                                                                                                                                                  |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no          | igual que las claves `needs` de un ítem | ninguno     | Las claves de condición, iguales que las `needs` de un ítem. Si no se cumplen, el clic de encantar no hace nada                                                                                                                                                                                                                         |
| `requires`                                                                  | no          | lista de cadenas                        | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes todos, o se omite el archivo                                                                                                                                                                                                                     |

Con Quark's Matrix Enchanting activado, la mesa de Quark conserva su lapislázuli y `keepLapis` no se aplica.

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

Con `bedSetsSpawn` en `false`, la pantalla de la cama muestra el botón Fijar aparición cuando la cama no es el punto de aparición del jugador, una línea azul cuando sí lo es, una línea roja cuando el jugador aún no tiene punto de aparición y esta cama pasa a serlo, y una línea verde una vez que el botón la ha movido. Un punto de aparición fijado con `/spawnpoint` cuenta como uno que el jugador tiene. Con `bedSpawnByDay`, una línea del chat dice que el punto de aparición se ha fijado. Un jugador sin RDPL en el cliente no recibe el botón, y el punto de aparición se queda donde estaba.

Un `rules.sleep` en `false` en un entorno impide que una dimensión duerma en absoluto ([Entornos](06-the-world-1.md#entornos)).

## Drops de bloques

*fabricación, botín y comercio*

`<namespace>/block_drops/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Los bloques de vanilla 1.12 no tienen tablas de botín, así que un pack podía añadir cosas a lo que sueltan sus propios bloques, pero no tocar la piedra, un mineral ni el bloque de otro mod. Esto sí lo permite: una regla nombra un bloque y lo que suelta un jugador que lo recolecta además de los drops habituales, o en lugar de ellos.

```json
{
  "block": "minecraft:stone",
  "meta": 0,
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

Una regla puede ejecutar un script en lugar de sus drops, o junto a ellos. Esta ejecuta un archivo de script con un argumento y un include compartido, y no suelta nada propio:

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
| `requires`                                                                                              | no                | lista de cadenas                         | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                             |
| `block`                                                                                                 | sí                | id de bloque                             |             | El bloque que vigila la regla                                                                                                                                                                                                                    |
| `meta`                                                                                                  | no                | entero                                   | `-1`        | Solo este metadato del bloque; `-1` es cualquier estado                                                                                                                                                                                          |
| `replace`                                                                                               | no                | booleano                                 | `false`     | `true`: los drops habituales se descartan antes de sortear estos. `false`: se conservan junto a estos                                                                                                                                            |
| `advancement`                                                                                           | no                | `namespace:path`                         | ninguno     | La regla cuenta solo para un jugador que tenga ese logro, de modo que el mismo bloque puede soltar una cosa antes y otra después                                                                                                                 |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no                | como en un bloqueo de receta             | ninguno     | La condición que necesita el jugador que rompe el bloque, comprobada como para un bloqueo de receta. Una rotura sin jugador nunca la cumple                                                                                                      |
| `luckAtLeast`, `luckAtMost`                                                                             | no                | decimal                                  | ninguno     | El atributo de Suerte del jugador debe ser como mínimo, o como máximo, este valor. Una rotura sin jugador nunca la cumple                                                                                                                        |
| `once`                                                                                                  | no                | objeto                                   | ninguno     | Hace que la regla se dispare una vez por cada jugador. `per` debe ser `player` y `grant` el id de un logro. La regla se aplica a un jugador que aún no tiene ese logro, y el logro se le concede en cuanto la regla se ha ejecutado. Véase abajo |
| `runs`                                                                                                  | no                | id de función                            | ninguno     | Una función que se ejecuta cada vez que la regla se aplica, como el jugador que rompió el bloque, o en el bloque cuando no hubo jugador. Una función que ningún pack aporta se registra en el log                                                |
| `where`                                                                                                 | no                | objeto                                   | ninguno     | `dimensions`, `environments`, `seasons`, `biomes` y `structures`, comprobados en el bloque. Si no está, vale en todas partes                                                                                                                     |
| `when`                                                                                                  | no                | objeto                                   | ninguno     | Juzga la rotura con las mismas claves que el `when` de una carta. Si falta, no hay comprobación                                                                                                                                                  |
| `script`                                                                                                | no                | texto                                    | ninguno     | Texto de script en línea en lugar de `scriptFile`, nunca los dos. Ve `pos`, la posición del bloque, con `drops` y `state` junto a él. Devolver `"cancel"` borra los drops                                                                        |
| `scriptFile`                                                                                            | no                | `scripts/<name>.js`                      | ninguno     | Un archivo de script que se ejecuta igual que `script`, en su lugar                                                                                                                                                                              |
| `args`                                                                                                  | no                | objeto                                   | ninguno     | Los valores que el script lee como `args`. Un valor que no sea un objeto se registra y se ignora                                                                                                                                                 |
| `include`                                                                                               | no                | `scripts/<name>.js` o una lista de ellos | ninguno     | Archivos de script que se ejecutan primero, en el mismo ámbito que el script                                                                                                                                                                     |
| `drops`                                                                                                 | no, con un script | lista de drops                           |             | Cada uno se tira por separado cuando un jugador rompe el bloque                                                                                                                                                                                  |

Cada drop:

| Clave        | Obligatorio            | Valor                      | Por defecto | Qué hace                                                                                                                                                 |
| ------------ | ---------------------- | -------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | sí, salvo `experience` | id de ítem                 |             | Lo que suelta, con metadatos como `minecraft:dye:4`                                                                                                      |
| `experience` | no                     | número o `low-high`        |             | En lugar de un ítem, esa cantidad de experiencia en orbes, tirada de forma uniforme dentro del rango. `chance` y `silkTouch` se aplican como con un ítem |
| `count`      | no                     | número o `low-high`        | `1`         | Cuántos, tirado de forma uniforme dentro del rango                                                                                                       |
| `chance`     | no                     | decimal                    | `1.0`       | La probabilidad de que el drop ocurra, siendo `0.05` una rotura de cada veinte                                                                           |
| `fortune`    | no                     | entero                     | `0`         | Hasta tantos extra por cada nivel de Fortuna de la herramienta                                                                                           |
| `silkTouch`  | no                     | `either`, `only` o `never` | `either`    | Si el drop necesita una herramienta con Toque de seda, la rechaza, o le da igual                                                                         |

Las reglas solo ven la recolección de un jugador; las explosiones, los pistones y el vandalismo de los mobs no tiran nada. Varias reglas para un mismo bloque se aplican todas, y un `replace` en cualquiera de ellas elimina primero los drops habituales.

Un `when` admite también un miembro `script`. Una regla con script y sin drops es válida. El script se ejecuta después de la función `runs`, y un script que devuelve `"cancel"` borra los drops de esa rotura. El contrato completo del script está en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición).

**Un tag en `block`.** Escribe el nombre de un nombre del diccionario de minerales con una `#` delante, como `"#oreIron"`, y la regla se aplica a cada bloque que tiene un ítem con ese nombre en el diccionario de minerales. Un nombre con dos puntos, como `"#forge:ores/iron"`, se convierte en su nombre del diccionario de minerales cuando existe. Un nombre que no tiene nombre del diccionario de minerales en esta versión, o uno sin miembros, se registra en el log y el archivo se ignora. `meta` sigue aplicándose a los bloques que coinciden. Los miembros se calculan la primera vez que hace falta la regla, y de nuevo tras una recarga.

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
  "replant": true,
  "age": 7,
  "advancement": "mypack:farmer"
}
```

| Clave                                                                                                   | Obligatorio | Valor                        | Por defecto                         | Qué hace                                                                                                                                            |
| ------------------------------------------------------------------------------------------------------- | ----------- | ---------------------------- | ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `crops`                                                                                                 | sí          | lista de ids de bloque       |                                     | Los bloques de cultivo que se cosechan con clic derecho, de vanilla o de un pack. Un bloque que nada registra se omite con una línea en el registro |
| `age`                                                                                                   | no          | int                          | el mayor `age` que admite el bloque | La edad desde la que un cultivo cuenta como maduro, para todos los cultivos del archivo                                                             |
| `replant`                                                                                               | no          | boolean                      | `true`                              | Si el cultivo vuelve a edad 0 donde está (`true`), o se retira una vez soltados sus drops (`false`)                                                 |
| `advancement`                                                                                           | no          | texto                        | ninguno                             | Un logro que el jugador debe tener para que este archivo funcione para él. Sin él, el archivo se aplica a todos                                     |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no          | como en un bloqueo de receta | ninguno                             | La condición que necesita un jugador para que este archivo funcione para él, comprobada como para un bloqueo de receta                              |
| `requires`                                                                                              | no          | lista de cadenas             | ninguno                             | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                |

Se puede nombrar cualquier bloque con una propiedad entera `age`. Un cultivo sin madurar, un jugador agachado, un espectador y un jugador que no tenga el `advancement` o la condición se quedan con el clic derecho de siempre. La cosecha consulta antes el evento de rotura de bloque, así que claims, zonas y scripts pueden rechazarla, y cuenta la estadística de bloque y cuesta el agotamiento de romper un bloque. Los drops son los que daría romper el cultivo, con la Fortuna de la herramienta en mano y aplicándose todas las reglas de Drops de bloques, y al replantar se le quita una semilla del cultivo si la tiene. La tarea `harvestFarmland` de un aldeano es aparte y no cambia.

## Minería de vetas

*fabricación, botín y comercio*

`<namespace>/veins/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Romper un mineral con un pico normalmente rompe solo ese bloque. Un archivo aquí nombra un grupo de bloques y las herramientas que lo extraen de una vez: cuando un jugador en supervivencia rompe un bloque del grupo con una de esas herramientas en la mano principal, también se rompen los bloques del mismo tipo que lo tocan, los más cercanos primero, hasta un límite. Sin archivo no cambia nada, y un pack que quiera dejar la elección al jugador pone una entrada `config:` en `requires`, como se describe en Opciones de pack.

```json
{
  "requires": [],
  "blocks": ["minecraft:coal_ore", { "block": "minecraft:log", "meta": 0 }],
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
  "blocks": ["minecraft:gravel", {"block": "minecraft:sand", "meta": 0}],
  "limit": 256,
  "includeSelf": false,
  "unlessSneaking": false,
  "alternate": {"item": "minecraft:flint", "chance": 0.1},
  "dropRules": true,
  "advancement": "mypack:found_gravel"
}
```

| Clave                                                                                                   | Obligatorio | Valor                                                                                                        | Por defecto | Qué hace                                                                                                                                                                                                     |
| ------------------------------------------------------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `requires`                                                                                              | no          | lista de cadenas                                                                                             | ninguno     | Ids de mod que deben estar cargados, como en el resto.                                                                                                                                                       |
| `blocks`                                                                                                | sí          | lista de ids de bloque, con `meta` (1.12.2) o `properties` (1.20.1 y posteriores) como en un grupo de dureza |             | Coincidencias de bloque, con la misma forma que `blocks` de la minería de vetas.                                                                                                                             |
| `limit`                                                                                                 | no          | int, de 1 a 256                                                                                              | `256`       | Máximo de bloques eliminados encima del roto.                                                                                                                                                                |
| `includeSelf`                                                                                           | no          | bool                                                                                                         | `false`     | `true`: romper un bloque de la lista también elimina los de la lista que estén encima. `false`: solo se elimina el bloque roto.                                                                              |
| `unlessSneaking`                                                                                        | no          | bool                                                                                                         | `false`     | `true`: un jugador agachado rompe solo ese bloque. `false`: agacharse no cambia nada.                                                                                                                        |
| `alternate`                                                                                             | no          | objeto con `item` y `chance` (de 0 a 1)                                                                      | ninguno     | Cada bloque de la columna suelta `item` si acierta la tirada, o su propio objeto de bloque si falla. Sin él, cada bloque suelta sus drops normales con Fortuna 0.                                            |
| `dropRules`                                                                                             | no          | bool                                                                                                         | `false`     | Con `true`, los drops de cada bloque de la columna pasan por todas las reglas de la sección Drops de bloques, como ocurre con la cosecha de un cultivo. `false`: esas reglas no ven los drops de la columna. |
| `advancement`                                                                                           | no          | texto                                                                                                        | ninguno     | Un logro que el jugador debe tener para que este archivo funcione para él. Sin él, el archivo se aplica a todos.                                                                                             |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no          | como en un bloqueo de receta                                                                                 | ninguno     | La condición que necesita un jugador para que este archivo funcione para él, comprobada como para un bloqueo de receta.                                                                                      |

Los jugadores falsos nunca la activan, y los jugadores en creativo no reciben drops. Los archivos se acumulan; se usa el primero cuyos bloques contienen el bloque de encima del roto. Al cargar se escribe `Loaded N falling column group(s)`, y un archivo que nombre un bloque no registrado o tenga un `alternate` incorrecto escribe un error.

## Caída de hojas

*fabricación, botín y comercio*

`<namespace>/leaf_decay/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, cada archivo contiene una regla y varios archivos se acumulan.

Cuando se quita un tronco u otro bloque que sostiene hojas, las hojas cubiertas en un radio de 4 bloques se marcan para decaer y se programa un tick de decaimiento tras una espera aleatoria entre `minTicks` y `maxTicks`, en lugar de esperar a los ticks aleatorios de vanilla. Después, el propio decaimiento de vanilla decide si cada hoja cae de verdad: las hojas que siguen unidas a un tronco se quedan y las que puso un jugador nunca se tocan.

```json
{
  "blocks": ["minecraft:leaves", "minecraft:leaves2"],
  "tag": ["#treeLeaves"],
  "except": {"blocks": [{"block": "minecraft:leaves2", "meta": 1}]},
  "dimensions": ["overworld"],
  "minTicks": 10,
  "maxTicks": 60
}
```

| Clave        | Obligatorio     | Valor                                                                                                        | Por defecto           | Qué hace                                                                                                                                                        |
| ------------ | --------------- | ------------------------------------------------------------------------------------------------------------ | --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no              | lista de cadenas                                                                                             | ninguno               | Ids de mod que deben estar cargados, como en el resto.                                                                                                          |
| `blocks`     | uno de los tres | lista de ids de bloque, con `meta` (1.12.2) o `properties` (1.20.1 y posteriores) como en un grupo de dureza |                       | Bloques de hojas que cubre la regla, con la misma forma que `blocks` de las columnas que caen.                                                                  |
| `tag`        | uno de los tres | lista de cadenas                                                                                             |                       | Nombres del diccionario de minerales con un `#` delante, como `#treeLeaves`. También se acepta un id de bloque. Los nombres se leen la primera vez que se usan. |
| `all`        | uno de los tres | bool                                                                                                         | `false`               | `true`: se cubre todo bloque de hojas que pueda decaer. `false`: no cubre esas hojas.                                                                           |
| `except`     | no              | objeto con `blocks` y `tag`                                                                                  | ninguno               | Hojas que la regla no cubre aunque las claves anteriores las nombren, con las mismas formas.                                                                    |
| `dimensions` | no              | lista de ids o nombres de dimensión                                                                          | todas las dimensiones | Las dimensiones en las que se aplica la regla, por id o por nombre, como `-1` o `the_nether`.                                                                   |
| `minTicks`   | no              | int, de 1 a 1200                                                                                             | `10`                  | Espera mínima antes del tick de decaimiento de una hoja.                                                                                                        |
| `maxTicks`   | no              | int, de 1 a 1200                                                                                             | `60`                  | Espera máxima. No puede ser menor que `minTicks`.                                                                                                               |

Una regla necesita al menos una de las claves `blocks`, `tag` o `all`; un archivo sin ninguna se ignora con una línea de error, igual que uno cuyo `maxTicks` sea menor que `minTicks`. La primera regla, en el orden de los archivos, que cubre la hoja y la dimensión y no la exceptúa fija la espera. Solo se cubren las hojas que vanilla deja decaer, y solo en chunks cargados. Un bloque de hojas de un mod que sobrescriba `updateTick` recibe un tick extra por cada disparo, y las hojas de Dynamic Trees nunca se tocan, aunque un archivo las liste. Son datos de paquete del servidor y no necesitan nada en el cliente; sin archivo no hay trabajo extra y las hojas se comportan como hasta ahora. Al cargar se escribe `Loaded N leaf decay rule(s)`, y un archivo que no nombre ningún bloque registrado ni ninguna etiqueta escribe `Leaf decay <key> names no registered blocks, ignoring it`.

## Reglas de crecimiento de árboles

*fabricación, botín y comercio*

`<namespace>/tree_growth/*.json`

Una regla da árboles en crecimiento a los brotes que no son tuyos: los brotes vanilla o los de otros mods. Tiene las mismas claves de crecimiento que el bloque `sapling` de [Brotes](03-blocks-and-items-1.md#brotes), y no registra nada. El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

```json
{
  "saplings": ["minecraft:sapling:0", { "block": "minecraft:sapling", "meta": 2 }, "#treeSapling"],
  "chance": 0.2,
  "light": 9,
  "trees": [
    { "vanilla": "minecraft:sapling:2", "weight": 2 },
    { "own": true }
  ],
  "growBy": "chance",
  "bonemeal": "step"
}
```

| Clave                            | Obligatorio | Valor                   | Por defecto                                         | Qué hace                                                                                                                                                                                                                                                                                                                                                                                            |
| -------------------------------- | ----------- | ----------------------- | --------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `saplings`                       | sí          | un objetivo o una lista |                                                     | Los estados de brote que toma la regla. Un objetivo es `"minecraft:sapling:0"` (bloque, y luego meta), `{ "block": "minecraft:sapling", "meta": 2 }`, o `"#treeSapling"`, un nombre del diccionario de minerales que se busca a través del objeto del bloque y su meta al soltarse. Cuando dos reglas coinciden con un mismo estado, gana la primera que se cargó y la otra escribe una advertencia |
| `chance`                         | no          | número de `0` a `1`     | ninguno: decide el tick aleatorio del propio bloque | Probabilidad de que cuente un tick aleatorio o de crecimiento, `0.2` para uno de cada cinco. Cuando se da, RDPL decide el tick aleatorio del brote en lugar del bloque                                                                                                                                                                                                                              |
| `light`                          | no          | entero, como en Brotes  | ninguno: decide el tick aleatorio del propio bloque | Cuando se da, RDPL decide el tick aleatorio del brote en lugar del bloque                                                                                                                                                                                                                                                                                                                           |
| todas las demás claves de Brotes | no          | como en Brotes          | como en Brotes                                      | `trees`, `steps`, `blocked`, `growBy`, `stepTicks`, `catchUp`, `catchUpLimit`, `bonemeal`, `bonemealTicks`, `bonemealChecks`, `biomes`, `needsSky`, `needsWater` y `waterRange` funcionan igual aquí                                                                                                                                                                                                |

Sin `trees`, una regla solo cambia lo que cambian sus otras claves. Una regla sin ninguna clave aparte de `saplings` escribe una advertencia y no hace nada.

Una regla nunca lee `stages`, `soil`, `log`, `leaves`, `height`, `structure` ni `structures`: la etapa propia del bloque, su prueba de supervivencia y su propio árbol deciden eso. Una regla que nombra uno de tus bloques `sapling` de RDPL se omite con una advertencia, porque el JSON de ese bloque es su regla. Un bloque coincidente que no admite polvo de hueso y no recibe ticks aleatorios se omite con una advertencia, ya que RDPL no tiene forma de ponerlo en marcha.

Los brotes de Dynamic Trees siempre se dejan a Dynamic Trees. Una regla que nombra uno se omite y el registro lo dice.

El crecimiento por probabilidad y por tick aleatorio necesita un randomTickSpeed por encima de 0; con 0 no crece nada de ese tipo. Un brote que colocó la generación del mundo o una estructura bajo una regla `time` solo empieza desde un tick aleatorio, así que con randomTickSpeed 0 espera, mientras que un brote que colocó un jugador sí crece.

## Propagación de flores

*fabricación, botín y comercio*

`<namespace>/flower_spreads/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

El polvo de hueso sobre hierba hace crecer hierba alta y las flores propias del bioma. Un archivo aquí añade flores de tu elección alrededor del bloque, de cualquier mod, ya lo use un jugador o un dispensador. El crecimiento de vainilla sigue funcionando, así que estas flores se suman al suyo. Nunca se coloca una flor en un punto donde quien usa el polvo no podría colocarla: un claim que le impide colocar, o una zona cuya lista `places` rechaza esa flor, omite ese punto. Sin archivo no cambia nada; un pack que quiera que la elección sea del jugador pone una entrada `config:` en `requires`, como se describe en Opciones del pack.

```json
{
  "on": ["minecraft:grass"],
  "flowers": ["minecraft:red_flower:1", {"block": "minecraft:yellow_flower"}],
  "oreDict": ["flowerCustom"],
  "everyMod": false,
  "radius": 3,
  "count": 4
}
```

| Clave      | Obligatorio | Valor                                                                                                        | Por defecto                                                                | Qué hace                                                                                                                                                                                          |
| ---------- | ----------- | ------------------------------------------------------------------------------------------------------------ | -------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | no          | lista de cadenas                                                                                             | ninguno                                                                    | Ids de mod que deben estar cargados, u opciones `config:`, como en el resto.                                                                                                                      |
| `on`       | no          | lista de ids de bloque, con `meta` (1.12.2) o `properties` (1.20.1 y posteriores) como en un grupo de dureza | `minecraft:grass` (1.12.2), `minecraft:grass_block` (1.20.1 y posteriores) | Bloques sobre los que se usa el polvo de hueso. Sirve cualquier bloque que el polvo de hueso pueda hacer crecer, como un cultivo.                                                                 |
| `flowers`  | no          | lista de ids de bloque, con `meta` o `properties`                                                            | ninguno                                                                    | Flores a colocar. Un bloque sin `meta` ni `properties` coloca cualquiera de sus estados.                                                                                                          |
| `oreDict`  | no          | lista de nombres de mena (solo 1.12.2)                                                                       | ninguno                                                                    | Cada bloque registrado con estos nombres de mena se añade a las flores.                                                                                                                           |
| `tag`      | no          | lista de tags de bloque (1.20.1 y posteriores)                                                               | ninguno                                                                    | Cada bloque de estos tags se añade a las flores.                                                                                                                                                  |
| `everyMod` | no          | bool                                                                                                         | `false`                                                                    | `true`: se añade cada flor de cada mod: en 1.12.2 cada bloque de flor, en 1.20.1 y posteriores el tag `minecraft:small_flowers` sin la rosa marchita. `false`: no se añade cada flor de cada mod. |
| `radius`   | no          | int, de 1 a 8                                                                                                | `3`                                                                        | Hasta dónde desde el bloque, en círculo, pueden llegar las flores.                                                                                                                                |
| `count`    | no          | int, de 1 a 64                                                                                               | `4`                                                                        | Máximo de flores colocadas por cada uso de polvo de hueso.                                                                                                                                        |

Una flor solo va en el aire, una capa por encima del nivel del suelo del bloque usado o un bloque arriba o abajo, y solo donde esa flor pueda quedarse, nunca en el bloque justo encima del usado. La lista de flores se lee en cada uso, así que los tags y nombres de mena que otros mods rellenen tarde también cuentan. Los archivos se acumulan; se usa el primero cuyo `on` contiene el bloque. Un archivo necesita al menos uno de `flowers`, `oreDict`, `tag` o `everyMod`. Al cargar se escribe `Loaded N flower spread rule(s)`, y un archivo sin bloque `on` registrado o sin fuente de flores escribe un error en el log y se ignora. En 1.20.1 y posteriores, un archivo que usa `oreDict` escribe un aviso para usar `tag`. Son datos del servidor y no necesitan nada en el cliente.

## Transporte

*fabricación, botín y comercio*

`<namespace>/carries/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Un jugador que se agacha y hace clic derecho con la mano principal vacía recoge un bloque o mob de la lista, y agachado con clic derecho en un bloque lo vuelve a dejar en la cara en la que hizo clic. Un bloque transportado conserva los datos de su entidad de bloque y un mob transportado conserva todos sus datos de entidad. Quien transporta se mueve a media velocidad, una línea de la barra de acción indica qué lleva, y lo transportado se guarda en los datos del jugador al reconectar, y tras la muerte salvo que `onDeath` indique lo contrario. Las líneas de la barra de acción se envían como texto terminado, así que también las lee un cliente sin el mod.

```json
{
  "requires": ["config:enableCarrying"],
  "blocks": ["minecraft:chest", "minecraft:furnace", { "block": "mypack:crate", "meta": 2 }],
  "mobs": ["minecraft:cow", "minecraft:sheep"],
  "advancement": "mypack:strong_back",
  "onDeath": "drop",
  "includeVariants": true
}
```

| Clave                                                                                                   | Obligatorio | Valor                                            | Por defecto | Qué hace                                                                                                                                                                                                                                                                                |
| ------------------------------------------------------------------------------------------------------- | ----------- | ------------------------------------------------ | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`                                                                                           | no          | texto                                            | ninguno     | Un logro que el jugador debe tener para recoger lo que lista este archivo. Sin él, el archivo se aplica a todos                                                                                                                                                                         |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no          | como en un bloqueo de receta                     | ninguno     | La condición que necesita un jugador para recoger lo que lista este archivo, comprobada como para un bloqueo de receta. Un jugador que no la tenga recibe la línea de rechazo de siempre                                                                                                |
| `onDeath`                                                                                               | no          | `keep`, `drop`, `release`                        | `keep`      | Qué pasa con lo que se lleva cuando muere quien lo lleva. `keep`: se queda en los datos del jugador. `drop`: un bloque cae como ítem y un mob se suelta. `release`: un bloque se deja en el lugar donde murió el jugador, o cae como ítem si ese sitio está ocupado, y un mob se suelta |
| `blocks`                                                                                                | no          | lista de ids de bloque u objetos de coincidencia | ninguno     | Los bloques que se pueden llevar, de vanilla o de un pack. Cada entrada se escribe como una entrada `blocks` de Minería de vetas: un id, `modid:block:meta` o un objeto con `block` y `meta`. Un bloque que nada registra se omite con una línea en el registro                         |
| `mobs`                                                                                                  | no          | lista de ids de entidad                          | ninguno     | Los mobs que se pueden transportar, por id de entidad, de vanilla o de un pack. Un id que nada registra se omite con una línea de registro                                                                                                                                              |
| `includeVariants`                                                                                       | no          | booleano                                         | `false`     | `true`: los mobs de este archivo cubren también las variantes de entidad basadas en ellos. `false`: solo se llevan los ids exactos                                                                                                                                                      |
| `requires`                                                                                              | no          | lista de cadenas                                 | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                    |

Solo ids, sin etiquetas. Las estructuras de dos bloques, como puertas, plantas altas y camas, no se pueden transportar, ni tampoco los bloques protegidos o con dureza inferior a 0. Los jinetes de un mob se bajan al recogerlo, la correa no recibe trato especial y no se dibuja nada en quien carga. Los datos transportados no pasan por el data fixer al actualizar el juego, y una carga cuyo bloque o mob ya no se resuelve se borra con una línea de error en el registro. Un mob de un pack con interfaz de almacenamiento, estando agachado, se recoge en vez de abrirla.

## Puertas emparejadas

*fabricación, botín y comercio*

`<namespace>/paired_doors/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Una puerta que está junto a otra, con las bisagras en espejo, se mueve con ella. Cuando un jugador usa una, una señal de redstone la cambia o un mob la abre o cierra, su pareja se abre o cierra igual, de modo que una puerta doble se comporta como una sola. Sin archivo no cambia nada; un pack que quiera que el emparejado sea decisión del jugador pone una entrada `config:` en `requires`, como se describe en Opciones del pack.

```json
{
  "requires": [],
  "blocks": ["minecraft:wooden_door", {"block": "mypack:gate_door"}],
  "all": false,
  "unlessSneaking": true,
  "mobs": false
}
```

| Clave            | Obligatorio | Valor                                        | Por defecto | Qué hace                                                                                                                                                                                                                                                       |
| ---------------- | ----------- | -------------------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | no          | lista de cadenas                             | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en el resto.                                                                                                                                                      |
| `blocks`         | no          | lista de ids de bloque u objetos con `block` | ninguno     | Las puertas que cubre esta regla. Escribe solo ids: el meta de una puerta guarda su orientación y su estado abierto, no su tipo, así que no sirve para elegir una puerta. Una regla necesita `blocks` o `all`; si no, registra una línea de error y se ignora. |
| `all`            | no          | booleano                                     | `false`     | `true`: cuenta cada puerta de cualquier mod, sin lista. `false`: solo cuentan las puertas de la lista.                                                                                                                                                         |
| `unlessSneaking` | no          | booleano                                     | `true`      | `true`: un jugador agachado mueve solo la puerta que usó. `false`: agacharse no cambia nada.                                                                                                                                                                   |
| `mobs`           | no          | booleano                                     | `false`     | `true`: una puerta que cambia un mob, un comando u otro código de mod mueve también a su pareja. `false` mantiene el comportamiento actual, y la pareja no se mueve.                                                                                           |

Dos puertas se emparejan cuando la pareja está justo al lado de la puerta, tiene la bisagra en espejo y la misma orientación, la cubre la misma regla, está en el mismo estado abierto que tenía la puerta antes del cambio y se puede abrir a mano de la misma forma. Las puertas de hierro se emparejan con puertas de hierro y siguen al redstone y a los mobs, pero un clic a mano nunca mueve una. Una señal de redstone en cualquiera de las dos mueve ambas, y una pareja que el redstone mantiene activada nunca se cierra por el par. Todo lo que no es un clic de jugador ni redstone cuenta como cambio de mob en 1.12.2, y la pareja lo sigue solo si `mobs` es verdadero. Un clic mueve la pareja solo si el jugador puede usar las dos puertas según las reglas de claim, y un cambio de redstone o de mob solo si ambas puertas tienen el mismo dueño de claim. Una pareja que está en una zona cuya lista `opens` rechaza esa puerta no se mueve, sin importar quién cambió la primera. Una pareja que sí se mueve dispara antes el evento de script `block_interact` en su posición, y un script que lo cancele deja la pareja como estaba. Los jugadores falsos nunca mueven un par, y las trampillas y las puertas de valla no están incluidas. Una carga registra `Loaded N paired door rule(s)`, y un archivo que no nombra ningún bloque registrado registra una línea de error y se ignora. En 1.12.2 no existe la clave `tag`; las etiquetas son de 1.20.1 en adelante.

## Comportamientos del dispensador

*fabricación, botín y comercio*

`<namespace>/dispenser_behaviors/*.json`

El nombre del archivo solo sirve para identificarlo en el log y no se lee para nada más, así que varios archivos se apilan.

Decide qué hace un dispensador con un ítem. Un archivo contiene un objeto o una lista de objetos, uno por ítem.

```json
[
  { "item": "mypack:bomb", "action": "shoot", "entity": "mypack:bomb", "speed": 1.4, "inaccuracy": 2.0 },
  { "item": "mypack:sapling_pod", "action": "place", "block": "minecraft:sapling:1" },
  { "item": "mypack:dust", "action": "none", "requires": ["mypack"] }
]
```

| Clave        | Tipo          | Por defecto               | Qué hace                                                                                                                                            |
| ------------ | ------------- | ------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`       | id de ítem    | ninguno                   | El ítem que maneja el dispensador, como `namespace:name`. Un ítem desconocido registra una línea con el archivo y el id, y la entrada se omite.     |
| `action`     | texto         | ninguno                   | Una de las acciones de abajo. Una desconocida registra una línea con el archivo y omite la entrada.                                                 |
| `block`      | id de bloque  | el bloque propio del ítem | Solo `place`. El bloque que se pone delante del dispensador, como `namespace:name` o `namespace:name:meta`. Un bloque desconocido omite la entrada. |
| `entity`     | id de entidad | ninguno                   | Solo `shoot`, obligatorio. La entidad que aparece delante del dispensador. Un id desconocido, o ninguno, omite la entrada.                          |
| `speed`      | número        | `1.1`                     | Solo `shoot`. Con qué rapidez sale la entidad del dispensador.                                                                                      |
| `inaccuracy` | número        | `6.0`                     | Solo `shoot`. Cuánto puede desviarse el disparo de la línea recta hacia delante. Con `0` vuela recto.                                               |
| `requires`   | lista         | ninguno                   | Ids de pack que deben estar todos cargados para que la entrada se aplique.                                                                          |

| Acción  | Qué hace el dispensador                                                                                                                                           |
| ------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `drop`  | Expulsa un ítem, como hace vanilla con un ítem que no tiene comportamiento.                                                                                       |
| `place` | Pone el bloque delante si ese sitio es reemplazable, como el aire, y gasta un ítem. Si no, suelta el ítem.                                                        |
| `shoot` | Hace aparecer la entidad delante, avanzando en la dirección a la que mira el dispensador, y gasta un ítem.                                                        |
| `fluid` | Coloca delante el fluido que contiene el ítem, como un cubo lleno, y deja el recipiente vacío en la ranura. Sin fluido, o sin sitio reemplazable, suelta el ítem. |
| `none`  | No hace nada y conserva la pila. El dispensador emite su clic de fallo.                                                                                           |

La entrada sustituye cualquier comportamiento que tuviera el ítem, incluido el propio de un ítem del pack. Cada recarga restaura primero los comportamientos del juego, así que al quitar un archivo se recuperan.

## Conversiones de pistón

*fabricación, botín y comercio*

`<namespace>/piston_conversions/*.json`

El nombre del archivo solo sirve para identificarlo en el log y no se lee para nada más, así que varios archivos se apilan.

Convierte un bloque en otro cuando un pistón lo empuja: el bloque se mueve un paso y aterriza como el bloque nuevo. Un archivo contiene un objeto o una lista de objetos, uno por bloque.

```json
[
  { "block": "minecraft:cobblestone", "becomes": "minecraft:stone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2" },
  { "block": "mypack:raw_clay", "becomes": "mypack:pressed_clay", "requires": ["mypack"] }
]
```

| Clave      | Tipo         | Por defecto | Qué hace                                                                                                                                                                                                           |
| ---------- | ------------ | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `block`    | id de bloque | ninguno     | El bloque que convierte un empuje. `namespace:name` cubre todas las variantes de ese bloque; `namespace:name:meta` cubre solo ese valor de metadatos. Un bloque desconocido registra una línea y omite la entrada. |
| `becomes`  | id de bloque | ninguno     | En lo que aterriza el bloque, como `namespace:name` o `namespace:name:meta`. Obligatorio; un bloque desconocido, o ninguno, registra una línea y omite la entrada.                                                 |
| `requires` | lista        | ninguno     | Ids de pack que deben estar todos cargados para que la entrada se aplique.                                                                                                                                         |

Solo un empuje convierte: un pistón pegajoso que tira de un bloque lo deja como está. Una regla con meta gana a una regla para el bloque entero, y cuando dos entradas nombran el mismo bloque, gana la que se lee al final. Los bloques que el pistón rompe en lugar de mover, como las flores, y los ítems que empuja no se convierten. El bloque muestra su nuevo aspecto mientras se mueve, y un mundo guardado a mitad de un empuje conserva el bloque nuevo. En un servidor cuyos jugadores no tienen el pack, estos ven moverse el bloque antiguo y el nuevo aparece al aterrizar. Cada recarga parte de ninguna regla, así que al quitar un archivo se detiene la conversión. Al cargar se registra `Loaded N piston conversion(s)`.

## Conversiones de ítems en el mundo

*fabricación, botín y comercio*

`<namespace>/item_in_fluid/*.json`, `<namespace>/burn_conversions/*.json`

El nombre del archivo solo sirve para identificarlo en el log y no se lee para nada más, así que varios archivos se apilan.

Un ítem soltado se convierte en otro ítem, bien después de estar un rato en un fluido o en el momento en que arde. Cada archivo contiene una conversión.

Un archivo `item_in_fluid`:

```json
{ "item": "minecraft:sand", "fluid": "water", "becomes": { "item": "minecraft:clay_ball", "count": 2 }, "ticks": 40 }
```

Un archivo `burn_conversions`:

```json
{ "item": "minecraft:log:*", "becomes": { "item": "minecraft:coal:1" }, "requires": ["mypack"] }
```

| Clave      | Tipo             | Por defecto | Qué hace                                                                                                                                                                                                                                                                 |
| ---------- | ---------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `item`     | id de ítem       | ninguno     | El ítem soltado que se convierte, como `namespace:name`, `namespace:name:meta` o `namespace:name:*` para todos los metadatos. Un ítem desconocido registra una línea con el archivo y el id, y el archivo se omite.                                                      |
| `fluid`    | nombre de fluido | ninguno     | Solo `item_in_fluid`, obligatorio. El fluido en el que debe estar el ítem: `water`, `lava`, el nombre de un fluido de Forge o el id de su bloque. Cuentan igual el fluido quieto y el que fluye. Un nombre que no coincide con ningún fluido colocable omite el archivo. |
| `ticks`    | número           | `20`        | Solo `item_in_fluid`. Cuántos ticks de juego (20 por segundo) debe permanecer el ítem en el fluido. Salir del fluido vuelve a empezar la cuenta.                                                                                                                         |
| `becomes`  | objeto           | ninguno     | Obligatorio. En lo que se convierte el ítem, con las claves de abajo.                                                                                                                                                                                                    |
| `requires` | lista            | ninguno     | Ids de pack que deben estar todos cargados para que el archivo se aplique.                                                                                                                                                                                               |

| Clave de `becomes` | Tipo       | Por defecto | Qué hace                                                                                                 |
| ------------------ | ---------- | ----------- | -------------------------------------------------------------------------------------------------------- |
| `item`             | id de ítem | ninguno     | El resultado, como `namespace:name` o `namespace:name:meta`, con NBT entre llaves después si hace falta. |
| `count`            | número     | `1`         | Cuántos resultados da cada ítem de entrada.                                                              |

Se convierte cada ítem de una pila soltada: 16 de arena con `count` 2 dan 32 bolas de arcilla. El resultado ocupa el lugar del ítem soltado, y lo que no cabe en una pila cae al lado como más pilas. Cuando dos archivos convierten el mismo ítem (en el mismo fluido), gana el primero que se lee.

Una conversión por fuego ocurre con cualquier daño de fuego: lava, un bloque de fuego, un fluido en llamas o un ítem que ya arde. El resultado no arde. Queda en la lava o el fuego sin daño hasta que se recoge o desaparece, o hasta que se descarga su chunk; después arde como cualquier otro ítem. Un ítem que el fuego no puede dañar (uno con `fireResistant`) solo se convierte en un bloque de fuego, ya que la lava nunca le hace daño.

La lava destruye un ítem en dos ticks, así que un archivo `item_in_fluid` para `lava` necesita `ticks` 1, una entrada con `fireResistant` o una conversión por fuego en su lugar.

El tiempo pasado en un fluido no se guarda: un ítem cuyo chunk se descarga antes de convertirse vuelve a empezar la cuenta. Ambas carpetas se vuelven a leer en cada recarga.

## Conversiones por explosión

*fabricación, botín y comercio*

`<namespace>/explosion_conversions/*.json`

El nombre del archivo solo sirve para identificarlo en el log y no se lee para nada más, así que varios archivos se apilan.

Convierte un bloque o un ítem soltado en otro cuando una explosión lo alcanza. Un archivo contiene un objeto o una lista de objetos, cada uno con `block` o `item`.

```json
[
  { "block": "minecraft:stone", "becomes": "minecraft:cobblestone" },
  { "block": "minecraft:stone:1", "becomes": "minecraft:stone:2" },
  { "item": "minecraft:iron_ore", "becomes": { "item": "minecraft:iron_ingot", "count": 2 }, "requires": ["mypack"] }
]
```

| Clave      | Tipo                  | Por defecto | Qué hace                                                                                                                                                                                                                                                     |
| ---------- | --------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `block`    | id de bloque          | ninguno     | Un bloque que la explosión rompería. `namespace:name` cubre todas las variantes de ese bloque; `namespace:name:meta` cubre solo ese valor de metadatos. Un bloque desconocido registra una línea y omite la entrada. Indica `block` o `item`, nunca los dos. |
| `item`     | id de ítem            | ninguno     | Un ítem soltado que alcanza la explosión, como `namespace:name`, `namespace:name:meta` o `namespace:name:*` para todos los metadatos. Un ítem desconocido registra una línea y omite la entrada.                                                             |
| `becomes`  | id de bloque u objeto | ninguno     | Obligatorio. Para un `block`, el bloque que queda en su sitio, como `namespace:name` o `namespace:name:meta`. Para un `item`, un objeto con las claves de abajo.                                                                                             |
| `requires` | lista                 | ninguno     | Ids de pack que deben estar todos cargados para que la entrada se aplique.                                                                                                                                                                                   |

| Clave de `becomes` | Tipo       | Por defecto | Qué hace                                                                                                 |
| ------------------ | ---------- | ----------- | -------------------------------------------------------------------------------------------------------- |
| `item`             | id de ítem | ninguno     | El resultado, como `namespace:name` o `namespace:name:meta`, con NBT entre llaves después si hace falta. |
| `count`            | número     | `1`         | Cuántos resultados da cada ítem de entrada.                                                              |

Un bloque convertido no se rompe ni suelta nada: se convierte en el bloque nuevo donde estaba. Una regla con meta gana a una regla para el bloque entero, y cuando dos entradas nombran el mismo bloque, gana la que se lee al final. Un ítem convertido ocupa el lugar del ítem soltado y la explosión no le hace daño. Se convierte cada ítem de una pila, y lo que no cabe en una pila cae al lado como más pilas. Cuando dos entradas nombran el mismo ítem, gana la primera que se lee. Solo las explosiones en el servidor convierten. Cada recarga parte de ninguna regla, así que al quitar un archivo se detiene la conversión. Al cargar se registra `Loaded N explosion conversion(s)`.

---

## Inyecciones de botín

*fabricación, botín y comercio*

`<namespace>/loot_injections/*.json`

Un archivo de esta carpeta añade grupos a tablas de botín que ya existen, sean de vanilla o de un mod, sin sustituir la tabla como lo hace un archivo en `loot_tables/`. El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Un grupo inyectado se añade después de las eliminaciones de [Eliminaciones de botín](#eliminaciones-de-botín), así que una eliminación nunca lo quita.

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

| Clave        | Obligatorio                      | Valor                     | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                             |
| ------------ | -------------------------------- | ------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | no                               | lista de cadenas          | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                                                 |
| `target`     | sí, salvo que se dé `targetType` | texto o lista de cadenas  | ninguno     | Las tablas a las que añade el archivo. Cada palabra es un id de tabla (un nombre sin espacio de nombres recibe `minecraft:`), `@namespace` para cada tabla de ese espacio de nombres, o `/regex/`, que debe coincidir con el `namespace:path` completo                                                               |
| `targetType` | sí, salvo que se dé `target`     | texto                     | ninguno     | Acota las tablas por tipo: `chest` (`chests/`), `block` (`blocks/`), `entity` (`entities/`) o `fishing` (`gameplay/fishing`). Con `target` también, deben cumplirse ambos. `gift`, `barter` y `archaeology` se admiten y no coinciden con nada en esta versión, con un aviso. Cualquier otro valor ignora el archivo |
| `pools`      | sí                               | lista de objetos de grupo | ninguno     | Grupos de botín corrientes, escritos como en un archivo de `loot_tables/`. Cada uno se añade a todas las tablas a las que apunta el archivo. Dale a cada grupo inyectado su propio `name`, porque un grupo con un nombre que ya está en la tabla se registra y se omite                                              |
| `where`      | no                               | objeto                    | ninguno     | `dimensions`, `environments`, `seasons`, `biomes` y `structures`. Se añade como condición a cada grupo del archivo, así que el grupo solo se tira en ese lugar. Si no está, vale en todas partes                                                                                                                     |

- Pon `lootInjections` a `false` en la configuración para desactivar la carpeta. Las tablas de botín son datos del servidor, así que basta con el servidor.
- Las claves `target` y `targetType` funcionan igual que en [Eliminaciones de botín](#eliminaciones-de-botín).

## Eliminaciones de botín

*fabricación, botín y comercio*

`<namespace>/loot_removals/*.json`

Un archivo de esta carpeta edita una tabla de botín que ya existe, sea de vanilla o de un mod: quita entradas, cambia su peso, cantidad o ítem, ajusta un grupo, o vacía la tabla, sin sustituirla como lo hace un archivo en `loot_tables/`. Un archivo puede nombrar varias tablas con `target` y `targetType` (las mismas claves que en [Inyecciones de botín](#inyecciones-de-botín)), y varios archivos para la misma tabla se aplican todos.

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

| Clave        | Valor                                                  | Qué hace                                                                                                                                                                                                                                                               |
| ------------ | ------------------------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`   | lista de cadenas                                       | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                   |
| `target`     | texto o lista de cadenas                               | La tabla o tablas que edita el archivo: un id de tabla (un nombre sin espacio de nombres recibe `minecraft:`), `@namespace` para cada tabla de ese espacio de nombres, o `/regex/` comparado con el `namespace:path` completo. Hace falta salvo que se dé `targetType` |
| `targetType` | texto                                                  | `chest`, `block`, `entity` o `fishing`: solo las tablas de ese tipo. Con `target` también, deben cumplirse ambos. `gift`, `barter` y `archaeology` no coinciden con nada en esta versión. Otro valor ignora el archivo                                                 |
| `clear`      | booleano, por defecto `false`                          | `true`: quita todos los grupos. La tabla queda vacía y todas las demás claves se ignoran. `false`: los grupos se conservan tal como están escritos.                                                                                                                    |
| `entries`    | array de `{pool, entry}` o `{pool, item o entry, set}` | `{pool, entry}` quita la entrada `entry` del grupo `pool`. Un objeto con `set` edita entradas en su lugar, véase abajo                                                                                                                                                 |
| `items`      | array de ids de ítem u objetos de ítem                 | Quita toda entrada de ese ítem, en todos los grupos. Un objeto prueba el ítem con más detalle, véase abajo                                                                                                                                                             |
| `pools`      | array de objetos                                       | Cambia un grupo en su sitio, véase abajo                                                                                                                                                                                                                               |
| `replace`    | objeto, id de ítem a id de ítem                        | Cada entrada de ítem del primer ítem, en todos los grupos, da el segundo en su lugar. Se conservan el peso, la calidad, las funciones, las condiciones y el nombre de la entrada                                                                                       |

Un objeto de `items` admite estas claves, y una entrada que no prueba ninguna de ellas se ignora:

| Clave                  | Valor                            | Qué prueba                                                                                                       |
| ---------------------- | -------------------------------- | ---------------------------------------------------------------------------------------------------------------- |
| `id`                   | id de ítem                       | El ítem es este                                                                                                  |
| `enchanted`, `damaged` | booleano                         | La pila está, o no está, encantada o dañada                                                                      |
| `nbt` o `component`    | objeto o texto NBT               | La pila lleva estas etiquetas. Ambas claves significan lo mismo en esta versión, y dar las dos ignora la entrada |
| `allOf`, `anyOf`       | lista no vacía de formas de ítem | Todas, o al menos una, de las formas coinciden. Una forma es un id de ítem o un objeto con estas claves          |
| `not`                  | una forma de ítem                | La forma no coincide                                                                                             |

Un objeto de `entries` con `set` cambia las entradas que encuentra y no quita ninguna. Necesita exactamente uno de `item` (cada entrada de ese ítem) o `entry` (la entrada con ese nombre), y `pool` es opcional: si se omite, se refiere a todos los grupos:

| Clave (dentro de `set`) | Valor                        | Qué hace                                                                                                                              |
| ----------------------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------- |
| `weight`                | entero de 0 a 1000000        | El peso de la entrada                                                                                                                 |
| `quality`               | entero de -1000000 a 1000000 | La calidad de la entrada                                                                                                              |
| `count`                 | número o `{min, max}`        | Una función `set_count` añadida después de las funciones propias de la entrada. Una entrada que no es de ítem la ignora, con un aviso |

Un objeto de `pools` necesita `pool` y al menos una de las otras claves:

| Clave        | Valor                         | Qué hace                                                                    |
| ------------ | ----------------------------- | --------------------------------------------------------------------------- |
| `pool`       | nombre de grupo               | El grupo a cambiar, encontrado como lo encuentra `entries`                  |
| `rolls`      | número o `{min, max}`         | Reemplaza las tiradas del grupo                                             |
| `bonusRolls` | número o `{min, max}`         | Reemplaza las tiradas extra del grupo                                       |
| `conditions` | lista de condiciones de botín | Reemplaza todas las condiciones del grupo, así que `[]` lo deja sin ninguna |
| `functions`  | lista de funciones de botín   | Se añade después de las funciones de cada entrada de ítem del grupo         |

- `pool` coincide primero con el nombre de un grupo. Si ningún grupo tiene ese nombre, `main` es el primer grupo y `pool<N>` el grupo en el índice N, contando desde 0.
- `entry` es el nombre de la entrada, que es su id de ítem salvo que la tabla defina un `entryName`.
- Un `items` con un id simple ignora las funciones de una entrada, así que la quita sea cual sea la cantidad, el daño o el NBT que habría dado. Un objeto de `items` que prueba `enchanted`, `damaged` o `nbt` solo puede juzgarse con la pila que tira una tabla, así que quita las pilas que coinciden de lo que da la tabla, en lugar de quitar la entrada.
- En un archivo el orden es: quitar `entries`, `items`, `replace`, `entries` con `set`, y después `pools`.
- Las eliminaciones se ejecutan antes que `loot_injections`, así que un grupo inyectado nunca se quita. Un mod que añade a la tabla después de RDPL conserva lo que añadió.
- Un grupo, entrada o ítem que no coincide con nada produce un aviso en `rdpl.log`, así que un pack sigue funcionando cuando se quita un mod.
- `lootRemovals` en la configuración las desactiva. Las tablas de botín son datos del servidor, así que basta con el servidor.
- Para quitar un ítem de los drops de un mob según lo que llevaba o sostenía, usa [Drops de mobs](#drops-de-mobs): el equipo cae fuera de la tabla de botín, así que `items` aquí no puede alcanzarlo.

## Nombres modernos de tablas de botín

*fabricación, botín y comercio*

Las tablas de botín escritas para versiones más nuevas de Minecraft usan nombres que 1.12.2 no tiene. RDPL registra nueve de ellos, así que una tabla así, o un grupo en un archivo `loot_tables/`, `loot_injections/` o `loot_removals/`, se lee tal como está escrito. Los nombres se usan como los usa la versión más nueva: las condiciones con `condition`, las entradas con `type`, las funciones con `function`, y las propiedades de entidad dentro de `entity_properties`.

```json
{
  "pools": [
    {
      "name": "mypack_rain_only",
      "rolls": 1,
      "conditions": [
        { "condition": "any_of", "terms": [
          { "condition": "weather_check", "raining": true },
          { "condition": "inverted", "term": { "condition": "time_check", "value": { "min": 0, "max": 12000 }, "period": 24000 } }
        ] },
        { "condition": "location_check", "offsetY": 1, "predicate": { "light": { "light": { "min": 0, "max": 7 } } } },
        { "condition": "entity_properties", "entity": "this", "properties": { "distance": { "horizontal": { "min": 0, "max": 20 } }, "slots": { "weapon.mainhand": { "item": "minecraft:bow" } } } }
      ],
      "entries": [
        { "type": "minecraft:alternatives", "children": [
          { "type": "item", "name": "mypack:rain_drop", "conditions": [ { "condition": "weather_check", "thundering": true } ] },
          { "type": "item", "name": "mypack:turnip",
            "functions": [ { "function": "toggle_tooltips", "toggles": { "minecraft:enchantments": false } } ] }
        ] }
      ]
    }
  ]
}
```

Condiciones:

| Nombre           | Clave                                        | Valor                               | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ---------------- | -------------------------------------------- | ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `any_of`         | `terms`                                      | lista de condiciones                | Se cumple cuando se cumple al menos un término                                                                                                                                                                                                                                                                                                                                                                                              |
| `all_of`         | `terms`                                      | lista de condiciones                | Se cumple cuando se cumplen todos los términos                                                                                                                                                                                                                                                                                                                                                                                              |
| `inverted`       | `term`                                       | una condición                       | Se cumple cuando el término no se cumple                                                                                                                                                                                                                                                                                                                                                                                                    |
| `weather_check`  | `raining`, `thundering`                      | booleano cada una, ambas opcionales | Se cumple cuando la lluvia y el trueno del mundo son como se indican. Una clave que se omite no se comprueba                                                                                                                                                                                                                                                                                                                                |
| `time_check`     | `value`, `period`                            | número o `{min, max}`; entero       | Se cumple cuando la hora del mundo está en `value`. Con un `period` mayor que 0, la hora se toma primero módulo ese periodo, así que `24000` la convierte en la hora del día                                                                                                                                                                                                                                                                |
| `location_check` | `offsetX`, `offsetY`, `offsetZ`, `predicate` | enteros, por defecto `0`; objeto    | Comprueba el bloque en la posición de la entidad que suelta el botín, o en la del asesino cuando no hay ninguna, desplazado por los offsets. Nunca se cumple si no hay ninguna de las dos. `predicate.light.light` es un número o `{min, max}` en el que debe estar el nivel de luz, y `predicate.fluid.fluids` una lista de nombres de fluido, uno de los cuales debe tener el bloque. Otro miembro de `predicate` se ignora, con un aviso |

Propiedades de entidad, escritas dentro de las `properties` de una condición `entity_properties`:

| Nombre     | Valor                                              | Qué hace                                                                                                                                                                             |
| ---------- | -------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `distance` | objeto con `x`, `y`, `z`, `horizontal`, `absolute` | Se cumple cuando la distancia desde la entidad que suelta el botín hasta la entidad probada encaja. Nunca se cumple si la tabla no tiene entidad que suelte el botín                 |
| `slots`    | objeto de nombre de ranura a predicado de ítem     | Se cumple cuando, para cada nombre dado, al menos una ranura de ese nombre tiene un ítem que cumple el predicado. Un nombre de ranura desconocido hace que la tabla no se pueda leer |

Los nombres de ranura son `weapon` (igual que `weapon.mainhand`), `weapon.mainhand`, `weapon.offhand`, `weapon.*`, `armor.head`, `armor.chest`, `armor.legs`, `armor.feet`, `armor.*`, `hotbar.0` a `hotbar.8`, `inventory.0` a `inventory.26`, `enderchest.0` a `enderchest.26`, `villager.0` a `villager.7`, `horse.saddle` y `horse.0` a `horse.14`. Un `*` al final de un nombre (`hotbar.*`, `inventory.*`, `enderchest.*`, `villager.*`, `horse.*`) significa cualquier ranura de ese grupo.

Entradas, escritas como `type` con o sin `minecraft:`:

| Nombre         | Claves                                                     | Qué hace                                                                   |
| -------------- | ---------------------------------------------------------- | -------------------------------------------------------------------------- |
| `alternatives` | `children`, `conditions`, `weight`, `quality`, `entryName` | Ofrece el primer hijo cuyas condiciones se cumplen, y ninguno después      |
| `sequence`     | `children`, `conditions`, `weight`, `quality`, `entryName` | Ofrece los hijos en orden hasta el primero cuyas condiciones no se cumplen |
| `group`        | `children`, `conditions`, `weight`, `quality`, `entryName` | Ofrece cada hijo cuyas condiciones se cumplen                              |

El grupo tira lo que ofrece una entrada compuesta igual que sus otras entradas: una elección por tirada, por peso, entre todo lo ofrecido. `weight` vale `1` por defecto, y `quality` `0`. Antes deben cumplirse las `conditions` propias de la entrada, y los hijos también pueden ser entradas compuestas.

Función:

| Nombre            | Clave     | Valor                                  | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ----------------- | --------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `toggle_tooltips` | `toggles` | objeto de id de descripción a booleano | `true` muestra esa parte de la descripción del ítem, `false` la oculta, cambiando los `HideFlags` del ítem. Los ids son `minecraft:enchantments`, `minecraft:attribute_modifiers`, `minecraft:unbreakable`, `minecraft:can_destroy`, `minecraft:can_place_on`, `minecraft:stored_enchantments`, `minecraft:dyed_color`, `minecraft:potion_contents` y `minecraft:jukebox_playable`, que comparten una sola marca. Otro id se ignora, con un aviso |

## Alimentos de cría

*animales*

`<namespace>/breeding/*.json`

El nombre del archivo es libre, solo se lee la carpeta, y varios archivos se suman.

```json
{
  "breeding": [
    { "entity": "minecraft:pig", "items": ["mypack:turnip"] },
    { "entity": "minecraft:chicken", "items": ["mypack:corn_kernel", "mypack:rye:0"], "temptSpeed": 1.2 }
  ]
}
```

| Clave        | Obligatorio | Valor                         | Por defecto | Qué hace                                                                   |
| ------------ | ----------- | ----------------------------- | ----------- | -------------------------------------------------------------------------- |
| `entity`     | sí          | nombre de registro de entidad | ninguno     | El animal, por su nombre de registro exacto. No se comparan las subclases  |
| `items`      | sí          | lista de nombres de ítems     | ninguno     | Los alimentos. Un nombre de ítem puede terminar en `:meta`                 |
| `temptSpeed` | no          | número                        | `1.0`       | Lo rápido que sigue el animal a un jugador que sostiene uno de estos ítems |

Se suman a lo que el animal ya acepta. Alimentan al animal igual que su propia comida: el clic derecho pone en celo a un adulto y acelera a una cría. Caballos, burros, mulas y llamas deben estar domesticados y ser adultos, como con una zanahoria de oro, y la comida no cura ni hace crecer a un potro. Un animal que ya sigue a un jugador con su propia comida (cerdo, gallina, vaca, oveja, mooshroom, conejo, ocelote) también lo sigue cuando el jugador tiene estos ítems, a `temptSpeed`; los demás no empiezan a seguir. Un animal de mod funciona por su id, salvo que su propia clase decida por sí misma su comida.

## Drops de mobs

*fabricación, botín y comercio*

`<namespace>/mob_drops/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Un archivo quita ítems con nombre de lo que sueltan los mobs indicados al morir, sea cual sea el origen del drop (una tabla de botín, o el equipo puesto y sostenido), y añade pilas. Una regla puede depender de lo que sostenga el asesino, del tipo de daño que mató al mob y de si el mob ya soltó algún ítem. Sin archivo no se quita ni se añade nada.

```json
{
  "entities": ["minecraft:skeleton", "minecraft:stray", "#water_creature", "team:Red", "tag:boss"],
  "includeVariants": false,
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "stripTagged": false,
  "adds": [
    { "item": "minecraft:skull:0", "count": 1, "chance": 1.0, "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"] }
  ]
}
```

Un añadido también puede depender del jugador que mata y escalar con Botín (Looting):

```json
{
  "entities": ["minecraft:zombie"],
  "ranks": ["mypack:elite"],
  "where": { "dimensions": ["overworld"] },
  "adds": [
    { "item": "mypack:coin", "count": 1, "looting": 1, "playerOnly": true, "advancement": "mypack:knight", "tag": "guard", "killerWears": ["mypack:helm"], "runs": "mypack:paid" }
  ]
}
```

Un segundo archivo da a un esqueleto wither su propia cabeza, salvo que ya haya soltado una:

```json
{
  "entities": ["minecraft:wither_skeleton"],
  "strip": ["minecraft:stone_sword", "minecraft:bow"],
  "adds": [
    { "item": "minecraft:skull:1", "killerHolds": ["mypack:blade", "mypack:blade2"], "damageTypes": ["fireworks"], "unlessDropped": ["minecraft:skull:1"] },
    { "item": "mypack:fragment", "chance": 1.0, "unlessDropped": ["minecraft:skull:1"] }
  ]
}
```

Un archivo puede cambiar un drop por otro, y un añadido puede depender de un drop que ya esté, dar experiencia o pedir la suerte del asesino:

```json
{
  "entities": ["minecraft:skeleton"],
  "replace": { "minecraft:bone": "mypack:old_bone", "minecraft:arrow:0": "mypack:flint_arrow" },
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

| Clave                                                                                                          | Obligatorio            | Valor                                                                            | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                |
| -------------------------------------------------------------------------------------------------------------- | ---------------------- | -------------------------------------------------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                                                                                     | no                     | lista de cadenas                                                                 | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                                                    |
| `entities`                                                                                                     | sí                     | lista de nombres de entidad, tipos, equipos o etiquetas                          | ninguno     | Los mobs a los que se aplica el archivo, de vanilla o de cualquier mod: ids, un tipo (`#monster`, `#creature`, `#ambient`, `#water_creature`, o `#skeleton` para todos los tipos de esqueleto), `team:<team>` para los miembros de un equipo de marcadores, `tag:<tag>` para las entidades con esa etiqueta de comando. |
| `includeVariants`                                                                                              | no                     | booleano                                                                         | `false`     | `true`: una variante de entidad también cuenta como la entidad en la que se basa, así que una variante de `minecraft:zombie` toma la regla listada para el zombi. `false`: solo cuenta el id exacto                                                                                                                     |
| `strip`                                                                                                        | no                     | lista de ids de ítem (`id:meta`), o `#` y un nombre del diccionario de minerales | ninguno     | Se quita de los drops de esos mobs                                                                                                                                                                                                                                                                                      |
| `stripTagged`                                                                                                  | no                     | booleano                                                                         | `false`     | `true`: se quita de los drops una pila con NBT distinto del daño (encantada, con nombre), como hace `strip`. `false`: se conserva                                                                                                                                                                                       |
| `replace`                                                                                                      | no                     | objeto, id de ítem a id de ítem                                                  | ninguno     | Cada drop del primer ítem (`id` o `id:meta`; sin metadatos vale cualquier valor) se convierte en el segundo, conservando su cantidad. Si el ítem nuevo tiene subtipos, también se conservan los metadatos del drop. Se ejecuta después de `strip` y antes de `adds`. Un archivo con `replace` solo es válido            |
| `except`                                                                                                       | no                     | lista de nombres de entidad, tipos, equipos o etiquetas                          | ninguno     | Mobs que el archivo deja fuera aunque `entities` los nombre, en las mismas formas                                                                                                                                                                                                                                       |
| `adds`                                                                                                         | no                     | lista de objetos                                                                 | ninguno     | Pilas añadidas a los drops, en orden                                                                                                                                                                                                                                                                                    |
| `adds[].item`                                                                                                  | sí, salvo `experience` | id de ítem, `id:meta`                                                            | ninguno     | Lo que se añade                                                                                                                                                                                                                                                                                                         |
| `adds[].count`                                                                                                 | no                     | entero, o `{min, max}`                                                           | `1`         | El tamaño de la pila                                                                                                                                                                                                                                                                                                    |
| `adds[].chance`                                                                                                | no                     | decimal de 0 a 1                                                                 | `1.0`       | Se tira una vez por muerte                                                                                                                                                                                                                                                                                              |
| `adds[].killerHolds`                                                                                           | no                     | lista de ids de ítem o nombres `#` del diccionario de minerales                  | ninguno     | La mano principal del asesino sostiene uno de estos                                                                                                                                                                                                                                                                     |
| `adds[].damageTypes`                                                                                           | no                     | lista de nombres de fuente de daño                                               | ninguno     | El daño que mató al mob es uno de estos. El daño de fuegos artificiales es `fireworks`, el daño instantáneo y la vida instantánea en no muertos `magic`                                                                                                                                                                 |
| `adds[].requireAll`                                                                                            | no                     | booleano                                                                         | `false`     | Con `false` basta con `killerHolds` o `damageTypes`; con `true` hacen falta ambos. Si no se da ninguno, la adición siempre se aplica                                                                                                                                                                                    |
| `adds[].unlessDropped`                                                                                         | no                     | lista de ids de ítem (`id:meta`; sin metadatos vale cualquier valor)             | ninguno     | Se omite la adición si los drops, incluidas las adiciones anteriores, ya contienen uno de estos                                                                                                                                                                                                                         |
| `adds[].ifDropped`                                                                                             | no                     | lista de ids de ítem (`id:meta`; sin metadatos vale cualquier valor)             | ninguno     | La adición solo se aplica si los drops, incluidas las adiciones anteriores, contienen al menos uno de estos                                                                                                                                                                                                             |
| `adds[].experience`                                                                                            | no                     | número o `low-high`                                                              | ninguno     | Orbes de experiencia que aparecen en el mob cuando se aplica la adición, tirados de forma uniforme dentro del rango. Sin `item`, la adición da solo la experiencia. `chance`, las condiciones de muerte y `runs` se aplican como con un ítem. `count` y `looting` cambian solo el ítem                                  |
| `when`                                                                                                         | no                     | objeto                                                                           | ninguno     | Juzga a la criatura donde está: las claves de mundo como en `where`, más `script`, que ve a la criatura como `entity`. Las claves que necesitan un jugador, como `advancement` o una posición social, no se comprueban para una criatura. Una criatura que no lo cumple se salta el archivo                             |
| `ranks`                                                                                                        | no                     | lista de nombres de rango                                                        | cualquiera  | El archivo se aplica solo a un mob de uno de estos [rangos](05-creatures-and-hazards-1.md#rangos-de-mobs). Si no está, se aplica a todos los mobs, tengan rango o no                                                                                                                                                    |
| `where`                                                                                                        | no                     | objeto                                                                           | ninguno     | `dimensions`, `environments`, `seasons`, `biomes` y `structures`, comprobados en el mob. Si no está, vale en todas partes. También se admite en un añadido                                                                                                                                                              |
| `adds[].killerWears`                                                                                           | no                     | lista de ids de ítems o nombres del diccionario de minerales con `#`             | ninguno     | El asesino, un jugador, lleva uno de estos en una ranura de armadura o en una ranura de Baubles. Se suma a `killerHolds`: deben cumplirse ambos                                                                                                                                                                         |
| `adds[].advancement`                                                                                           | no                     | `namespace:path`                                                                 | ninguno     | El añadido se aplica solo cuando un jugador mató al mob y tiene este logro                                                                                                                                                                                                                                              |
| `adds[].team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no                     | como en un bloqueo de receta                                                     | ninguno     | La condición que necesita el jugador que mata, comprobada como para un bloqueo de receta. Una muerte causada por algo que no es un jugador nunca la cumple                                                                                                                                                              |
| `adds[].luckAtLeast`, `luckAtMost`                                                                             | no                     | decimal                                                                          | ninguno     | El atributo de Suerte del jugador que mata debe ser como mínimo, o como máximo, este valor. Una muerte causada por algo que no es un jugador nunca la cumple                                                                                                                                                            |
| `adds[].runs`                                                                                                  | no                     | id de función                                                                    | ninguno     | Una función que se ejecuta cada vez que se aplica el añadido, como el jugador que mata, o en el mob cuando no lo mató un jugador                                                                                                                                                                                        |
| `adds[].script`                                                                                                | no                     | texto                                                                            | ninguno     | Texto de script en línea en lugar de `adds[].scriptFile`, nunca los dos. Ve `entity`, la criatura, con `drops` junto a él. Devolver `"cancel"` borra los drops de la criatura                                                                                                                                           |
| `adds[].scriptFile`                                                                                            | no                     | `scripts/<name>.js`                                                              | ninguno     | Un archivo de script que se ejecuta igual que `adds[].script`, en su lugar                                                                                                                                                                                                                                              |
| `adds[].args`                                                                                                  | no                     | objeto                                                                           | ninguno     | Los valores que el script lee como `args`. Un valor que no sea un objeto se registra y se ignora                                                                                                                                                                                                                        |
| `adds[].include`                                                                                               | no                     | `scripts/<name>.js` o una lista de ellos                                         | ninguno     | Archivos de script que se ejecutan primero, en el mismo ámbito que el script                                                                                                                                                                                                                                            |
| `adds[].looting`                                                                                               | no                     | entero                                                                           | `0`         | Ítems extra añadidos por cada nivel de Saqueo del arma del asesino                                                                                                                                                                                                                                                      |
| `adds[].playerOnly`                                                                                            | no                     | booleano                                                                         | `false`     | `true`: la adición solo se aplica cuando un jugador mató a la criatura, así que una muerte por `/kill`, fuego u otra criatura no añade nada                                                                                                                                                                             |

- El equipo solo cae si un jugador mató al mob o si la probabilidad de drop de la ranura supera 1, así que un pack que quita la espada de un esqueleto solo la verá desaparecer en esos casos.
- Los quitados se ejecutan primero, luego las adiciones en orden, después de los drops propios del mob y de los drops por rango.
- Un archivo también puede llevar un `script` o `scriptFile` propio, que se ejecuta después de las quitas y los añadidos. Un script ahí que devuelve `"cancel"` borra todos los drops de esa criatura. El contrato completo del script está en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición).
- `mobDrops` en la configuración apaga la carpeta. Los drops son datos del servidor, así que basta con el servidor.

## Botín de jugadores

*fabricación, botín y comercio*

`<namespace>/player_loot/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Vanilla 1.12 no da a los jugadores ninguna tabla de botín: al morir solo suelta el inventario, y no hay un nombre de tabla que un pack pueda sobrescribir. RDPL añade una, que se tira cuando muere un jugador:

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
| `requires`            | no                | lista de cadenas                         | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                       |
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

`add` suelta los ítems de la tabla junto al inventario: úsalo para recompensas por matar. `replace` descarta el inventario y suelta solo lo que tira la tabla. Una entrada `replace` nunca descarta un ítem [ligado al alma](#objetos-ligados-al-alma).

Con `rollOnKeepInventory` en `false`, las muertes bajo `keepInventory` (y las muertes de espectador, que siempre conservan el inventario) no sortean nada. Activarlo mantiene las muertes costosas en los mundos con conservación de inventario.

Varios archivos se acumulan, cada uno evaluado por separado. Si alguna entrada aplicable es `replace`, el inventario se vacía una sola vez antes de tirar, de modo que una entrada `add` junto a ella igualmente se aplica.

La tabla es una tabla de botín corriente buscada por nombre: puede estar en el pack en `loot_tables/entities/player.json`, ser cualquier tabla de vanilla o de un mod, y alcanzarse mediante `loot_injections`. Contexto del botín: el jugador que muere es la entidad saqueada, el asesino (si lo hay) es el jugador que mata, y la fuente de daño está definida; `killed_by_player`, `entity_properties`, `random_chance_with_looting`, `looting_enchant` y `quality` se comportan con normalidad.

Una función de botín es propia de RDPL, utilizable en cualquier tabla con una entidad saqueada: `rdpl:killed_name` da al ítem soltado el nombre de la víctima. `format` da forma al nombre mostrado (`%s` es la víctima, por defecto solo el nombre), y `tag` escribe en su lugar el nombre sin formato en una clave de cadena NBT para ítems que lo leen por sí mismos.

```json
{ "item": "mypack:human_skull", "weight": 1,
  "functions": [ { "function": "rdpl:killed_name", "format": "%s's Skull" } ] }
```

Dos condiciones de botín son propias de RDPL y sirven en cualquier pool o entrada de cualquier tabla:

```json
{ "item": "mypack:crest", "weight": 1,
  "conditions": [
    { "condition": "rdpl:standing", "advancement": "mypack:knight", "tag": "guard", "notTeam": "red" },
    { "condition": "rdpl:where", "dimensions": ["overworld"], "biomes": ["minecraft:plains"] }
  ] }
```

Un archivo `loot_injections`, un archivo `block_drops`, un archivo `mob_drops` y un archivo `player_loot` también admiten un objeto `where` con las mismas claves, de modo que el pool inyectado o la regla solo se aplica en ese lugar; sin `where` se aplica en todas partes, como antes.

| Condición       | Claves                                                                                                                 | Qué hace                                                                                                                                                                                                                                                               |
| --------------- | ---------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:standing` | `advancement`, `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | Se cumple cuando el jugador del contexto de botín cumple la situación, comprobada como en un bloqueo de receta: el asesino cuando un jugador mató a la entidad saqueada; si no, el jugador para el que se tira la tabla, como el que abre un cofre. Sin jugador, falla |
| `rdpl:where`    | `dimensions`, `environments`, `seasons`, `biomes`, `structures`                                                        | Se cumple cuando el lugar del contexto de botín está dentro de todas las claves indicadas. El lugar es la entidad saqueada; si no, el jugador. Sin ninguno, una clave que necesita una posición falla, y `dimensions` y `seasons` se siguen comprobando                |

Una entrada de script se ejecuta después de su tabla, si la tiene, y un script que devuelve `"cancel"` borra los drops de esa muerte, igual que en un drop de criatura. El contrato completo del script está en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición).

**Mods de tumbas.** Los ítems tirados se suman a los drops de muerte habituales antes de que ningún mod de tumbas los lea, así que acaban en la tumba con todo lo demás (`replace` pone en la tumba el contenido de la tabla en lugar del inventario). Vale para Gravestone, GraveStone Mod, Corail Tombstone y cualquier otro que trabaje a partir de la lista de drops de la muerte. No requiere configuración.

`dropLoose` se salta por completo la lista de drops: los ítems se colocan directamente en el mundo, de modo que los mods de tumbas nunca los ven: el inventario va a la tumba y los ítems de la tabla quedan en el suelo para el asesino. Úsalo para botines que pertenecen al asesino y no a la tumba de la víctima. Sin un mod de tumbas cambia poco. Advertencia: los ítems existen antes de que nada posterior pudiera cancelar los drops, así que las entradas que no deban sobrevivir a una muerte cancelada deberían dejarlo desactivado.

Pon `playerLoot` en la categoría `data` de la configuración a `false` para desactivar la carpeta por completo.

## Objetos ligados al alma

*fabricación, botín y comercio*

`<namespace>/soulbound/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Cada archivo crea una marca, por un encantamiento, una lista de objetos o un booleano en la etiqueta propia de la pila, así que en cada archivo va exactamente uno de `enchantment`, `items` y `nbt`. Un archivo sin ninguno de ellos, o con más de uno, se registra en el log y se omite.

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
| `requires`                                                                  | no          | lista de cadenas             | ninguno                                          | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                                 |
| `enchantment`                                                               | uno de tres | id de encantamiento          |                                                  | Cualquier encantamiento registrado: uno del pack, de vanilla o de otro mod. Una pila de nivel 1 o más queda marcada. Un id desconocido se registra una vez y el archivo se omite al usarlo                                                                                                           |
| `items`                                                                     | uno de tres | lista de ids de ítems        |                                                  | Marcados sean cuales sean sus etiquetas. En 1.12.2, `:meta` y `:*` funcionan después del id, como en `tooltips`                                                                                                                                                                                      |
| `nbt`                                                                       | uno de tres | nombre de etiqueta           |                                                  | Marcado cuando la etiqueta raíz de la pila tiene ese booleano como verdadero                                                                                                                                                                                                                         |
| `loseChance`                                                                | no          | 0 a 1                        | `0`                                              | Probabilidad por muerte de que la marca se pierda: un nivel para `enchantment` (el último nivel quita el encantamiento) o la bandera para `nbt`. Las marcas de `items` no se pueden perder, así que la clave se ignora ahí con una línea en el log. 0 nunca, 1 siempre, lo intermedio no se redondea |
| `rollOnKeepInventory`                                                       | no          | booleano                     | `false`                                          | Si la probabilidad se tira en una muerte que conservó el inventario (regla keepInventory o espectador): `true`: sí. `false`: no. Mismo nombre y valor por defecto que `player_loot`                                                                                                                  |
| `graves`                                                                    | no          | `player` o `grave`           | `player`                                         | `player`: el objeto nunca llega a la lista de drops, así que ningún mod de tumbas lo ve. `grave`: viaja con los drops; un mod de tumbas que lo tome o lo quite lo conserva, si no vuelve al jugador                                                                                                  |
| `loseFirst`                                                                 | no          | booleano                     | `false`                                          | `false`: el objeto vuelve en esta muerte y regresa sin la marca perdida. `true`: primero se tira la probabilidad, y un objeto que pierde toda su marca cae como cualquier otro                                                                                                                       |
| `keepVanishing`                                                             | no          | booleano                     | `false`                                          | `false`: un objeto con Maldición de desaparición sigue desapareciendo, como en vanilla. `true`: gana la marca                                                                                                                                                                                        |
| `tooltip`                                                                   | no          | clave de lang o texto plano  | `rdpl.tooltip.soulbound` (dice "Ligado al alma") | La línea que se muestra. Una cadena vacía no muestra ninguna. Una clave de lang cuando un archivo de idioma cargado la tiene, y texto plano si no, igual que `tooltips`                                                                                                                              |
| `advancement`                                                               | no          | `namespace:path`             | ninguno                                          | El logro que necesita el jugador que muere para que esta marca conserve algo. Sin él, la marca no se aplica a ese jugador                                                                                                                                                                            |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf` | no          | como en un bloqueo de receta | ninguno                                          | La situación que necesita el jugador que muere para que esta marca conserve algo, comprobada como en un bloqueo de receta. `tag` acepta un nombre o una lista. Una marca que no se aplica al jugador no marca nada en esa muerte                                                                     |
| `baubles`                                                                   | no          | booleano                     | `false`                                          | `true`: un objeto marcado que lleve puesto en una ranura de Baubles también se conserva, y vuelve a la misma ranura al reaparecer si está libre. Necesita Baubles; sin él, la clave no hace nada                                                                                                     |

Varias marcas en una misma pila: queda marcada si coincide cualquier entrada. `graves` es `player` si alguna entrada que coincide lo dice. Cada entrada `enchantment` o `nbt` que coincide tira su propia probabilidad. Sale una línea de tooltip por cada `tooltip` distinto y no vacío de las entradas que coinciden.

**Al morir.** Con `graves` en `player`, el valor por defecto, un objeto marcado sale del inventario al inicio de la muerte, antes de que lo vea cualquier mod de tumbas o la lista de drops, y vuelve al jugador al reaparecer. Si otro mod cancela la muerte, como hace un efecto tipo tótem, los objetos vuelven al inventario.

**Perder la marca.** Con `loseFirst` en `false`, una marca perdida aún conserva el objeto en esa muerte, y el objeto vuelve sin la marca. Con `loseFirst` en `true`, la probabilidad se tira primero, y un objeto que pierde toda su marca cae como cualquier otro.

**Tumbas.** Con `graves` en `grave`, los objetos marcados se unen a los drops junto con todo lo demás. Los objetos que toma un mod de tumbas se quedan con él, y el resto vuelve al jugador al reaparecer.

**keepInventory y espectadores.** Vanilla conserva todo en una muerte con keepInventory y en una muerte de espectador, así que no se mueve nada. Una marca se tira en esas muertes solo cuando `rollOnKeepInventory` es verdadero.

**Reemplazo.** Una entrada `replace` en [Botín de jugadores](#botín-de-jugadores) nunca descarta un objeto ligado al alma.

**Maldición de desaparición.** Vanilla destruye un objeto con esa maldición cuando el jugador muere, antes de que existan drops. Así que un objeto con esa maldición siempre toma el modo jugador cuando `keepVanishing` es verdadero, sea cual sea el valor de `graves`. Con `keepVanishing` en falso desaparece como en vanilla.

**Condiciones.** Una marca con `advancement` o con una clave de situación se comprueba contra el jugador que muere en cada paso de la muerte. La descripción emergente comprueba al jugador que sostiene la pila, y comprueba el logro y las filas del marcador tal como las conoce el cliente. Las etiquetas del marcador no se envían a un cliente, así que una marca condicionada por `tag` no muestra ninguna línea de descripción allí, aunque el servidor sigue conservando el objeto.

**Lo que no alcanza.** Los objetos fuera del inventario vanilla solo se alcanzan en las ranuras de Baubles, y solo con una marca que tenga `baubles` en `true`.

**Configuración.** Pon `soulbound` en la categoría `data` de la configuración a `false` para desactivar la carpeta: no se lee ningún archivo, nada se conserva y no se muestra tooltip. El tooltip también se desactiva cuando `vanillaClients` está en `true`, y necesita el mod en el cliente. Las marcas funcionan con un servidor solo y clientes vanilla.

## Variedad de comida

*fabricación, botín y comercio*

`<namespace>/diets/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta y solo cuenta un archivo: si hay varios, se usa el primero que se carga y los demás se anotan en el registro y se ignoran.

Normalmente una comida alimenta igual por muchas veces que la comas. Un archivo aquí hace que una comida que ya está entre las últimas comidas de un jugador alimente menos, y que una dieta variada alimente más. Sin archivo no cambia nada y no se lleva ninguna cuenta.

```json
{
  "requires": [],
  "memory": 8,
  "tooltip": true,
  "repeat": [1.0, 0.5, 0.25],
  "exempt": ["minecraft:rotten_flesh", "minecraft:spider_eye", "#listAllmeatraw"],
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
| `groups`      | no          | lista de cadenas                         | ninguno     | Ids de ítem o nombres `#ore`; una comida que coincide cuenta como esa entrada, así que un nombre de mena es una sola comida; gana la primera coincidencia                                                                                                                                                                                                                                                                                |
| `exempt`      | no          | lista de cadenas                         | ninguno     | Ids de ítem o nombres `#ore`; una comida que coincide con una entrada se deja en paz: no se recuerda, no se cuenta y su ganancia nunca cambia. Tiene prioridad sobre `groups`                                                                                                                                                                                                                                                            |
| `effects`     | no          | lista de objetos                         | ninguno     | Dentro de un objeto `variety`: efectos de poción que se dan tras cada comida mientras ese escalón sea el más alto que el jugador ha alcanzado. Cada uno tiene `potion`, `duration` en ticks (por defecto `1200`), `amplifier`, `ambient` y `showParticles` (por defecto `false`)                                                                                                                                                         |
| `runs`        | no          | id de función                            | ninguno     | Dentro de un objeto `variety`: una función que se ejecuta como el jugador en la comida que lo sube a ese escalón desde abajo, una vez por cruce                                                                                                                                                                                                                                                                                          |
| `script`      | no          | texto                                    | ninguno     | Dentro de un objeto `variety`: texto de script en línea, que se ejecuta con `runs` en la misma comida, una vez por cruce. Nunca con `scriptFile` en el mismo nivel                                                                                                                                                                                                                                                                       |
| `scriptFile`  | no          | `scripts/<name>.js`                      | ninguno     | Dentro de un objeto `variety`: un archivo de script que se ejecuta igual que `script`                                                                                                                                                                                                                                                                                                                                                    |
| `args`        | no          | objeto                                   | ninguno     | Dentro de un objeto `variety`: los valores que el script lee como `args`. Un valor que no sea un objeto se registra y se ignora                                                                                                                                                                                                                                                                                                          |
| `include`     | no          | `scripts/<name>.js` o una lista de ellos | ninguno     | Dentro de un objeto `variety`: archivos de script que se ejecutan primero, en el mismo ámbito que el script                                                                                                                                                                                                                                                                                                                              |
| `keepOnDeath` | no          | objeto                                   | ninguno     | Al reaparecer tras morir, el jugador nuevo recibe el hambre y la saturación del anterior, cada una limitada al rango `hunger` o `saturation`, un par `[min, max]` entre 0 y 20 que por defecto es `[0, 20]`. Sin la clave se mantiene el reinicio de vanilla. Un archivo que solo contiene esta clave no es un archivo de dieta: no define la dieta ni cuenta como el único archivo de dieta. Gana el primer archivo que define la clave |
| `tooltip`     | no          | true o false                             | `false`     | `true`: cada alimento muestra una línea más en su descripción: si el jugador lo ha comido alguna vez, nunca lo ha comido, o no cuenta. `false`: las descripciones de comida quedan como están. Hace falta que el pack esté también en el cliente                                                                                                                                                                                         |
| `messages`    | no          | objeto                                   | —           | Línea en la barra de acción tras comer: `repeat` si el multiplicador de repetición es menor que 1, `variety` si es mayor; texto, clave de idioma o `""`; por defecto `rdpl.diet.*`                                                                                                                                                                                                                                                       |
| `requires`    | no          | lista de cadenas                         | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                                                                                                                                                                     |

Un valor erróneo registra un error con el nombre del archivo y se omite ese archivo. Una poción que no existe se omite al dar el efecto. `runs` se ejecuta de nuevo si las comidas salen de la memoria, el jugador baja del escalón y vuelve a subir a él. Una entrada de `exempt` que no coincide con nada registra una advertencia con el nombre del archivo y de la entrada, y se omite solo esa entrada; el resto del archivo se carga.

En cualquier sitio donde se lea una condición de equipo o de puntuación, como el `when` de una tarjeta, una puerta o una recompensa de corazones ganados, `dietAtLeast` (entero ≥ 1) funciona a su lado: se cumple mientras las comidas recordadas del jugador contengan al menos tantas comidas distintas, con `groups` aplicados. Añade `"dietCount": "lifetime"` junto a él para contar cada alimento distinto que el jugador haya comido alguna vez, en lugar de solo las comidas recordadas; `"dietCount": "memory"` es el valor por defecto y el comportamiento antiguo. Sin un archivo de Variedad de comida nunca se cumple y el registro da un error.

Cuando un jugador termina de comer, el hambre y la saciedad que la comida restauró de verdad (tras el tope propio de vanilla) se multiplican por un único número: la entrada de `repeat` según las veces que la comida ya está entre las comidas recordadas (ninguna es la 1.ª entrada), por el escalón de `variety` con el mayor `distinct` alcanzado, esté donde esté en el archivo. `distinct` cuenta los alimentos distintos entre las comidas recordadas, incluida esta, tras recortar la lista a `memory`. La ganancia de hambre se redondea a medios muslos enteros y el nuevo nivel de hambre se queda entre 0 y 20; la saciedad se escala igual y nunca sube por encima del nuevo nivel de hambre. Con el ejemplo de arriba, una segunda manzana seguida restaura la mitad, y el cuarto alimento distinto en la memoria restaura 1,25 veces lo normal.

Cuenta cualquier comida, de vanilla, de un mod o de un pack, incluida una definida mediante `overrides`. Una comida que da 1 o más puntos de hambre siempre se recuerda, incluso si el jugador ya está lleno y no se restaura nada, así que una manzana dorada comida con el hambre al máximo cuenta. Una comida que no da puntos de hambre cuenta solo si la comida sube el hambre o la saciedad; las pociones y la leche nunca cuentan. La tarta también cuenta, una porción por comida, como la comida `minecraft:cake`, y también un bloque de tarta de un mod que amplíe el de vanilla; `groups` y `exempt` se aplican a ella por su objeto. Un objeto que no es comida, ni tarta, ni una comida creada por `overrides` nunca cuenta, sin importar lo que restaure. La línea de la descripción emergente sigue la misma regla, así que aparece en la tarta y en las comidas creadas por `overrides`, y en nada más. Las comidas se guardan por jugador y sobreviven a la muerte y a los reinicios.

Además de las comidas recordadas, cada jugador tiene una lista de por vida: cada alimento distinto que el jugador haya comido alguna vez, con `groups` y `exempt` aplicados, sin recortar nunca por `memory`. Sobrevive a la muerte y a los reinicios. A un jugador cuyo guardado sea anterior a la lista se le rellena una vez a partir de las comidas recordadas. La lista solo se lee donde un pack la pide con `dietCount` `lifetime`: en una recompensa o pérdida de corazones y en cualquier `dietAtLeast`; `repeat` y `variety` usan siempre las comidas recordadas.

Una comida con variantes, como la manzana dorada, cuenta cada variante como una comida distinta.

## Aldeanos y comercio

*fabricación, botín y comercio*

`<namespace>/villagers/*.json`

La ruta del archivo es el nombre de registro de la profesión, así que `mypack/villagers/jeweller.json` registra `mypack:jeweller`, que un comercio nombra después en `profession`.

```json
{
  "careers": ["gem_cutter", "appraiser"],
  "texture": "mypack:textures/entity/villager/jeweller.png",
  "zombieTexture": "mypack:textures/entity/zombie_villager/jeweller.png"
}
```

| Clave           | Obligatorio | Valor            | Por defecto                 | Qué hace                                                                     |
| --------------- | ----------- | ---------------- | --------------------------- | ---------------------------------------------------------------------------- |
| `careers`       | sí          | lista de nombres | ninguno                     | Las carreras que ofrece esta profesión. Una profesión sin ninguna se rechaza |
| `texture`       | no          | ruta de textura  | el aldeano de vanilla       | Qué aspecto tiene el aldeano                                                 |
| `zombieTexture` | no          | ruta de textura  | el aldeano zombi de vanilla | Qué aspecto tiene una vez zombificado                                        |

### Comercio

*aldeanos y comercio*

`<namespace>/trades/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

```json
{
  "trades": [
    {
      "profession": "mypack:jeweller",
      "career": "gem_cutter",
      "level": 1,
      "maxUses": 12,
      "buy": { "item": "minecraft:emerald", "min": 2, "max": 4 },
      "buySecondary": { "item": "minecraft:gold_nugget", "min": 1, "max": 2 },
      "sell": { "item": "mypack:ruby", "min": 1 }
    }
  ]
}
```

| Clave          | Obligatorio | Valor               | Por defecto | Qué hace                                    |
| -------------- | ----------- | ------------------- | ----------- | ------------------------------------------- |
| `profession`   | sí          | nombre de profesión |             | De quién es este comercio                   |
| `career`       | sí          | nombre de carrera   |             | Qué carrera dentro de ella                  |
| `level`        | no          | entero              | `1`         | En qué nivel de comercio aparece            |
| `maxUses`      | no          | entero              | `12`        | Veces que se puede usar antes de bloquearse |
| `buy`          | sí          | pila                |             | Lo que pide el aldeano                      |
| `buySecondary` | no          | pila                | ninguno     | Un segundo ítem que se pide además de `buy` |
| `sell`         | sí          | pila                |             | Lo que da el aldeano a cambio               |

Una pila es `item` con `min` (`1`) y `max` (`min`), así que un precio fijo es solo `min`. Añade `nbt` para pedir o entregar una pila con etiqueta:

```json
{ "item": "minecraft:potion", "min": 1, "nbt": "{Potion:\"minecraft:healing\"}" }
```

| Clave  | Obligatorio | Valor               | Por defecto | Qué hace                                                                                                                       |
| ------ | ----------- | ------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------ |
| `item` | sí          | nombre de objeto    |             | El objeto, como `mod:item` o `mod:item:meta`                                                                                   |
| `min`  | no          | entero              | `1`         | La cantidad, o la cantidad mínima                                                                                              |
| `max`  | no          | entero              | `min`       | La cantidad máxima                                                                                                             |
| `nbt`  | no          | texto NBT (`{...}`) | ninguno     | La etiqueta de la pila. El mismo texto puede ir tras el nombre del objeto, como `minecraft:potion{Potion:"minecraft:healing"}` |

Siempre que un nombre se lee como pila, un `{...}` tras él fija la etiqueta de la pila, y una puerta, un combustible u otra comprobación que compare pilas acepta cualquier pila que tenga al menos esas etiquetas, así que una pila simple del objeto no cuenta. Un nombre en una pila que ya no existe también se busca en los renombres del registro.

Un array `clear` junto a `trades` elimina los comercios que una carrera ya tiene. Un archivo puede tener `clear` sin `trades`.

```json
{
  "clear": [
    { "profession": "minecraft:farmer", "career": "farmer", "level": 1 },
    { "profession": "minecraft:librarian", "requires": ["mypack:library"] },
    { "profession": "minecraft:farmer", "career": "farmer", "sells": "minecraft:bread" },
    { "profession": "minecraft:farmer", "buys": ["minecraft:wheat", "#cropPumpkin"] }
  ]
}
```

| Clave                | Obligatorio | Valor               | Por defecto | Qué hace                                                                                                                                             |
| -------------------- | ----------- | ------------------- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `clear`              | no          | array               | ninguno     | Las carreras que se vaciarán, cada una como objeto                                                                                                   |
| `clear[].profession` | sí          | nombre de profesión |             | De quién se eliminan los comercios                                                                                                                   |
| `clear[].career`     | no          | nombre de carrera   | todas       | Solo esa carrera; si se omite, todas las carreras de la profesión                                                                                    |
| `clear[].level`      | no          | `1` a `5`           | todos       | Qué nivel de comercio se vacía; si se omite, todos los niveles                                                                                       |
| `clear[].requires`   | no          | lista de mods       | ninguno     | La entrada solo se aplica cuando estos mods están cargados, igual que `requires` en otros lugares                                                    |
| `clear[].sells`      | no          | selectores de ítem  | ninguno     | Elimina solo los comercios cuyo ítem resultado coincide; los demás comercios de la carrera se quedan                                                 |
| `clear[].buys`       | no          | selectores de ítem  | ninguno     | Elimina solo los comercios con un ítem de precio que coincide en cualquiera de los dos huecos de precio; los demás comercios de la carrera se quedan |

`sells` y `buys` admiten un nombre o una lista de ellos: `mod:item`, `mod:item:meta`, `mod:*` para un mod entero, `#nombredeoredict` y `@tab:Etiqueta`. Con ambos, un comercio debe coincidir con los dos para salir. Una entrada `clear` con `sells` o `buys` quita los comercios que coinciden de las listas que la carrera ya tiene, dentro del `level` y la `career` que indiques, y deja el resto. Un selector que no coincide con ningún ítem registra una línea con el archivo y el selector, y esa entrada no quita nada.

Vaciar elimina los comercios que el juego base y otros mods dieron a la carrera, una vez que cada mod ha añadido los suyos, y antes de que se añada cualquier comercio de tu paquete. Los comercios que un mod añade después, al iniciar el servidor, no se eliminan. Los aldeanos que ya tienen comercios los conservan. Vaciar el nivel 1 sin añadir nada deja un aldeano que no puede comerciar. Los comercios del paquete ahora van después de los de otros mods en el mismo nivel.

Un comercio también puede depender del jugador que abre la ventana. Quien no cumple una condición no ve el comercio, y los demás jugadores no se ven afectados. Todas las condiciones deben cumplirse a la vez, y se comprueban cada vez que se abre la ventana.

```json
{
  "trades": [
    {
      "profession": "minecraft:farmer",
      "career": "farmer",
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

| Clave                                  | Obligatorio | Valor                               | Por defecto | Qué hace                                                                                                                                                                                                                                                                             |
| -------------------------------------- | ----------- | ----------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `advancement`                          | no          | `namespace:path`                    | ninguno     | Solo un jugador con este logro ve el comercio                                                                                                                                                                                                                                        |
| `team`                                 | no          | nombre de equipo                    | ninguno     | Solo un miembro de este equipo del marcador ve el comercio                                                                                                                                                                                                                           |
| `objective`, `scoreAtLeast`            | no          | texto, entero                       | ninguno     | Solo un jugador cuya puntuación en el objetivo sea al menos este valor ve el comercio. Hacen falta ambas, y un jugador sin puntuación no lo cumple                                                                                                                                   |
| `notTeam`, `anyTeam`, `tag`, `scoreOf` | no          | como en un bloqueo de receta        | ninguno     | `team` también acepta una lista. `notTeam` oculta el comercio a los miembros de estos equipos, `anyTeam` (`true`) exige que el jugador esté en algún equipo, `tag` exige todas las etiquetas del marcador indicadas, y `scoreOf` con valor `team` lee la fila del equipo del jugador |
| `dimensions`                           | no          | lista de ids o nombres de dimensión | ninguno     | Solo se ofrece mientras el aldeano esté en una de estas dimensiones, por id o nombre, como `-1` o `the_nether`                                                                                                                                                                       |
| `environments`                         | no          | lista de nombres de entorno         | ninguno     | Solo se ofrece mientras esté activo uno de estos entornos en la posición del aldeano. Es una condición del comercio; la lista `trades` de un entorno es otra forma de dar comercios distintos a un aldeano                                                                           |
| `seasons`                              | no          | lista de nombres de estación        | ninguno     | Solo se ofrece mientras la dimensión del aldeano esté en una de estas estaciones                                                                                                                                                                                                     |
| `priceScale`                           | no          | objeto                              | ninguno     | Multiplica la cantidad de `buy` por `clamp(1 + score * perPoint, min, max)`, redondeada, como mínimo 1 y como máximo el tamaño de la pila. `objective` y `perPoint` son obligatorios, `min` vale `0.0` por defecto y `max` `10.0`, y un jugador sin puntuación cuenta como 0         |

`priceScale` cambia solo `buy`, nunca `buySecondary`. El juego distingue un comercio condicional de los demás comercios del aldeano por su profesión y sus ítems (`buy`, `buySecondary` y `sell`, con sus metadatos), así que dale ítems que ningún otro comercio de esa profesión use. Dos comercios del pack con los mismos ítems: el segundo se omite y se registra en el log. Lo mismo vale para los comercios condicionales dentro de los `trades` de un entorno, que se comparan solo dentro de ese entorno, así que dos entornos pueden llevar cada uno un comercio con los mismos ítems. Los aldeanos cuyos comercios ya se generaron los conservan.

---

[Contenido](../../HOWTO.md#español) · [← Anterior](03-blocks-and-items-2.md) · [Siguiente →](05-creatures-and-hazards-1.md)
