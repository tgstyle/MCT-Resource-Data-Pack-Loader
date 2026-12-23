[Contenido](../../HOWTO.md#español) · [← Anterior](03-blocks-and-items-1.md) · [Siguiente →](04-crafting-loot-and-trade.md)

## Fluidos

*bloques e ítems*

`<namespace>/fluids/*.json`

La ruta del archivo es el nombre de registro del bloque del fluido. `name` da nombre al propio fluido, a su cubo y a sus claves de idioma, y es la ruta del archivo a menos que el archivo lo establezca.

```json
{
  "name": "molten_ruby",
  "still": "mypack:block/molten_ruby_still",
  "flow": "mypack:block/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:block/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "requires": ["mypack"],
  "block": {
    "material": "lava",
    "flammability": 0,
    "fireSpread": 0,
    "quantaPerBlock": 8,
    "potions": ["minecraft:wither,200,0"]
  }
}
```

| Clave         | Obligatorio | Valor                                               | Por defecto                   | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------- | ----------- | --------------------------------------------------- | ----------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | no          | cadena                                              | el nombre del archivo         | El nombre de registro del fluido y de su cubo (`<name>_bucket`); el bloque conserva la ruta del archivo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `still`       | no          | ruta de textura                                     | agua quieta de vanilla        | Textura del fluido quieto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `flow`        | no          | ruta de textura                                     | agua en movimiento de vanilla | Textura del fluido en movimiento                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `color`       | no          | color hexadecimal                                   | ninguno                       | Tinte aplicado a esas texturas. En las texturas de agua por defecto se multiplica por el azul del agua de 1.12.2, de modo que un color elegido para 1.12.2 se ve igual aquí                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `bucket`      | no          | booleano                                            | `true`                        | `true`: registra un cubo para él. `false`: no se registra ningún cubo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `luminosity`  | no          | 0 a 15                                              | `0`                           | Luz que emite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `density`     | no          | entero                                              | `1000`                        | Negativa flota hacia arriba, como un gas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `temperature` | no          | entero, kelvin                                      | `300`                         | El agua es 300, la lava 1300                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `viscosity`   | no          | entero                                              | `1000`                        | Con qué lentitud fluye: el fluido avanza una vez cada viscosity / 200 ticks. El agua es 1000, la lava 6000                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `gaseous`     | no          | booleano                                            | `false`                       | `true`: se trata como un gas. `false`: no                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `creativeTab` | no          | nombre de pestaña                                   | ninguno                       | La pestaña en la que aparece el cubo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `rarity`      | no          | `common`, `uncommon`, `rare`, `epic`                | `common`                      | La rareza del fluido. Un color de chat no se acepta aquí: registra "Unknown rarity" y se usa `common`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `overlay`     | no          | ruta de textura                                     | ninguna                       | Textura dibujada en un lado del fluido que se apoya contra una cara sólida, como el cristal. RDPL no añade entrada de atlas para ella: guárdala bajo `textures/block/`, o añádela al atlas de bloques del pack                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `fillSound`   | no          | nombre de sonido                                    | el sonido de llenado del cubo | Se reproduce al recoger el fluido. Un sonido que no existe se registra y se usa el predeterminado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `emptySound`  | no          | nombre de sonido                                    | el sonido de vaciado del cubo | Se reproduce al verter el fluido, con el mismo respaldo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `isFinite`    | no          | booleano                                            | ninguno                       | No hace nada en esta versión y registra un aviso                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `block`       | no          | objeto                                              |                               | El bloque del fluido. `material` (`water`): `water` permite nadar y ahogarse en él, hace flotar los botes, apaga a las criaturas en llamas, mantiene húmeda la tierra de cultivo y se evapora al verterse en el Nether; `lava` prende fuego a lo que se encuentre en ella, no permite nadar ni ahogarse en ella y usa los sonidos del cubo de lava; cualquier otro material no hace nada de esto. `flammability` (`0`) y `fireSpread` (`0`): con qué facilidad lo consume el fuego y se propaga desde él. `quantaPerBlock` (`0`, leído como 8): hasta dónde corre desde una fuente, un bloque menos que el número como en 1.12.2; los fluidos aquí llegan a 1, 2, 3 o 7 bloques, de modo que 4 y 5 corren 3 bloques y 6 o más corren 7. `potions` (ninguno, una lista de efectos que se dan a lo que se encuentre en él, cada uno escrito `potion,duration,amplifier` con un cuarto campo opcional `true` para uno ambiental) |
| `requires`    | no          | lista de ids de mods o espacios de nombres de packs | ninguno                       | El archivo se omite a menos que estén todos presentes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |

### Flujo

Las claves de flujo van en `block`, junto a `material`. Una clave omitida conserva el valor propio del fluido, así que un fluido sin ninguna de ellas fluye como hoy.

```json
{
  "name": "acid",
  "block": {
    "material": "lava",
    "flowTicks": 10,
    "spread": 5,
    "infinite": false,
    "byDimension": [
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true }
    ]
  }
}
```

| Clave         | Obligatorio | Valor          | Por defecto            | Qué hace                                                                                                                                                                            |
| ------------- | ----------- | -------------- | ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | no          | int, 1 o más   | desde `viscosity`      | Ticks entre pasos de flujo. Tiene prioridad sobre `viscosity`, solo para el flujo                                                                                                   |
| `spread`      | no          | int, 1 a 15    | desde `quantaPerBlock` | Bloques que una fuente alcanza hacia los lados. Tiene prioridad sobre `quantaPerBlock`. Las versiones modernas se detienen en 7 y registran una advertencia                         |
| `infinite`    | no          | boolean        | `false`                | `true`: dos fuentes junto a un bloque que fluye, con sólido o una fuente más allá, crean una fuente nueva. `false`: no                                                              |
| `infiniteIn`  | no          | objeto         | ninguno                | `biomes` y/o `dimensions`: dónde dos fuentes junto a un bloque que fluye forman una fuente nueva, aunque `infinite` sea `false`. Se suma a `infinite`, nunca lo quita               |
| `byDimension` | no          | lista de filas | ninguna                | Gana la primera fila cuyas `dimensions` coincidan. Cada fila necesita `dimensions` y puede definir `flowTicks`, `spread` e `infinite`. Una clave omitida vuelve al valor del fluido |

### Criaturas

Las claves de criaturas van en `block.creatures` y afectan a las entidades vivas dentro del fluido. Una clave omitida conserva lo que el material del fluido hace hoy.

```json
{
  "block": {
    "creatures": { "damage": 2.0, "damageEvery": 20, "damageType": "magic", "fireSeconds": 0, "drown": true, "swim": true, "push": 0.007, "drag": 0.6 }
  }
}
```

| Clave         | Obligatorio | Valor          | Por defecto                                   | Qué hace                                                                                                                                                                                                                                                                |
| ------------- | ----------- | -------------- | --------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `damage`      | no          | float          | ninguno, 4 en lava                            | Daño en cada tick de `damageEvery`. En un material de lava, definir `damage` o `fireSeconds` desactiva la quemadura de lava integrada, así que solo estas claves deciden                                                                                                |
| `damageEvery` | no          | int, 1 o más   | `20`                                          | Ticks entre golpes, contados con el contador de ticks de la entidad                                                                                                                                                                                                     |
| `damageType`  | no          | texto          | `generic`                                     | `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor` o `generic`. En 1.12.2, cualquier otro nombre crea una fuente de daño con ese nombre. Las versiones modernas aceptan un id de tipo de daño, y un id desconocido registra un error y usa `generic` |
| `fireSeconds` | no          | int, 0 o más   | `0`, o 15 en lava                             | Prende fuego a la entidad durante estos segundos. Las entidades inmunes al fuego lo omiten                                                                                                                                                                              |
| `drown`       | no          | boolean        | `true` en agua, si no `false`                 | `true`: el aire se agota con la cabeza en el fluido, y la barra de aire se muestra. `false`: no se agota el aire                                                                                                                                                        |
| `swim`        | no          | boolean        | `true` en agua, si no `false`                 | `true`: movimiento de nado. También apaga el fuego y borra la distancia de caída, como hace el agua. `false`: no hay movimiento de nado                                                                                                                                 |
| `push`        | no          | float, 0 o más | el empuje del agua en agua, si no desactivado | Empuja a la entidad por la corriente con esta escala. `0` desactiva                                                                                                                                                                                                     |
| `drag`        | no          | float, 0 a 1   | ninguno                                       | Multiplica el movimiento de la entidad en cada tick. `0.6` da una lentitud parecida a la lava en cualquier línea                                                                                                                                                        |

### Objetos soltados

Las claves de objetos van en `block.items` y afectan a los objetos soltados que están en el fluido. Una clave omitida conserva lo que el material del fluido hace hoy.

```json
{
  "block": {
    "items": { "burn": false, "dissolve": 0.02, "immune": ["minecraft:gold_ingot"], "drift": 0.02, "buoyancy": 0.05 }
  }
}
```

| Clave      | Obligatorio | Valor                  | Por defecto                   | Qué hace                                                                                                            |
| ---------- | ----------- | ---------------------- | ----------------------------- | ------------------------------------------------------------------------------------------------------------------- |
| `burn`     | no          | boolean                | `true` en lava, si no `false` | `true`: daño por quemadura hasta que el objeto se destruye. `false`: no hay daño por quemadura                      |
| `dissolve` | no          | float, 0 a 1           | `0`                           | Probabilidad por comprobación de que el objeto se destruya. Una comprobación en cada tick en que el objeto se mueve |
| `immune`   | no          | lista de ids de objeto | ninguno                       | Objetos que no se queman ni se disuelven. La deriva y la flotación siguen moviéndolos                               |
| `drift`    | no          | float                  | ninguno                       | Empuje extra a lo largo de la corriente. Un fluido quieto no tiene corriente, así que la deriva no hace nada allí   |
| `buoyancy` | no          | float                  | ninguno                       | Se suma al movimiento hacia arriba en cada tick. `0.05` vence a la gravedad                                         |

En 26.1.2, un objeto soltado se hunde en un fluido cuando no hay claves definidas. Véase Notas por versión.

### Reacciones

Las reacciones van en `block.reactions` como una lista de reglas. Una regla busca un bloque o fluido que toque el fluido, y cambia algo cuando lo encuentra. Las reglas se prueban en orden de lista, y como máximo una regla se activa por comprobación. Una regla que falla su `chance` deja probar a la siguiente.

```json
{
  "block": {
    "reactions": [
      { "touching": "minecraft:water", "source": "minecraft:obsidian", "flowing": "minecraft:cobblestone", "sound": "minecraft:block.lava.extinguish", "particles": "minecraft:large_smoke" },
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt" },
      { "touching": "minecraft:tnt", "explosion": { "power": 4, "fire": false, "grief": true, "at": "touching" }, "source": "minecraft:air", "flowing": "minecraft:air" },
      { "touching": ["#minecraft:logs", "minecraft:hay_block"], "becomes": "minecraft:air", "chance": 0.1, "interval": 200, "drops": false }
    ]
  }
}
```

Los ids de bloque de estos ejemplos son nombres modernos.

```json
{
  "touching": "minecraft:water",
  "becomes": "minecraft:cobblestone",
  "function": {
    "runs": "mypack:steam_puff",
    "scriptFile": "scripts/steam.js",
    "args": { "volume": 0.4 }
  }
}
```

| Clave          | Obligatorio | Valor                                                   | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                     |
| -------------- | ----------- | ------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `touching`     | sí          | id de bloque, id de fluido, `#tag` o una lista de estos | ninguno     | El bloque o fluido que busca la regla. Un id de fluido coincide con su fuente y con sus bloques que fluyen. Una entrada que no nombra nada registra un error, y una regla sin entrada útil se descarta                                                                                                                                                                                                       |
| `faces`        | no          | lista de `down`, `up`, `north`, `south`, `west`, `east` | las seis    | Qué caras del fluido cuentan. Se usa la primera coincidencia en ese orden                                                                                                                                                                                                                                                                                                                                    |
| `chance`       | no          | float, 0 a 1                                            | `1`         | Se tira en cada comprobación. Un fallo deja probar a la siguiente regla                                                                                                                                                                                                                                                                                                                                      |
| `interval`     | no          | int, 20 o más                                           | desactivado | Vuelve a comprobar un contacto estable cada tantos ticks. Sin él, un charco quieto no reacciona; véanse las notas de abajo                                                                                                                                                                                                                                                                                   |
| `becomes`      | no          | estado de bloque                                        | ninguno     | En qué se convierte el bloque tocado                                                                                                                                                                                                                                                                                                                                                                         |
| `drops`        | no          | boolean                                                 | `false`     | `true`: el bloque tocado suelta sus objetos cuando `becomes` lo reemplaza. `false`: no suelta nada                                                                                                                                                                                                                                                                                                           |
| `source`       | no          | estado de bloque                                        | ninguno     | En qué se convierte este punto cuando es una fuente. `minecraft:air` consume el fluido                                                                                                                                                                                                                                                                                                                       |
| `flowing`      | no          | estado de bloque                                        | ninguno     | En qué se convierte este punto cuando fluye                                                                                                                                                                                                                                                                                                                                                                  |
| `explosion`    | no          | objeto                                                  | ninguno     | Una explosión. `power` (un float mayor que 0, obligatorio), `fire` (`false`), `grief` (`true`), `at` (`touching` o `self`, por defecto `touching`). Con `grief` en `false` daña a las entidades y no destruye bloques                                                                                                                                                                                        |
| `sound`        | no          | id de sonido                                            | ninguno     | Se reproduce en el punto                                                                                                                                                                                                                                                                                                                                                                                     |
| `particles`    | no          | nombre de partícula                                     | ninguno     | Lo envía el servidor en el punto                                                                                                                                                                                                                                                                                                                                                                             |
| `function`     | no          | id de función u objeto                                  | ninguno     | Se ejecuta en el punto, en su dimensión, con nivel de permiso 2, sin salida. La forma de objeto admite `runs`, `script` o `scriptFile`, `args` e `include`, todas opcionales. Primero se ejecuta la función y después el script, con `pos` y `state` enlazados, como en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición). Un script que falla se registra y no cambia nada |
| `dimensions`   | no          | lista de nombres de dimensión                           | cualquiera  | La regla solo se prueba en estas dimensiones. Mismos nombres que `byDimension`                                                                                                                                                                                                                                                                                                                               |
| `environments` | no          | lista de nombres de entorno                             | cualquiera  | La regla solo se prueba donde uno de estos entornos está activo en el fluido. Si también se define `dimensions`, ambos deben coincidir                                                                                                                                                                                                                                                                       |

Una regla sin ninguno de `becomes`, `source`, `flowing`, `explosion`, `sound`, `particles` o `function` se descarta con un error.

Un charco quieto no reacciona salvo que una regla defina `interval`. Sin él, una regla se comprueba cuando el fluido fluye, se coloca o cambia un vecino, lo que basta para un bloque puesto junto a un charco. Con `interval`, el servidor encuentra los contactos estables mediante tick aleatorio y los mantiene en una lista de vigilancia, revisando cada uno cada `interval` ticks hasta que desaparece el contacto. Un contacto que ya existe al cargar el mundo se encuentra en unos 1365 ticks (68 segundos) de media. Los ticks aleatorios necesitan a un jugador cerca, y un `randomTickSpeed` de 0 detiene la búsqueda. La lista de vigilancia no se guarda, así que la búsqueda vuelve a empezar tras un reinicio.

Las reacciones consumen un presupuesto que se reinicia en cada tick: 16 puntos por chunk y 256 por dimensión por defecto, ambos definidos en la configuración. Un cambio de bloque cuesta 1, una función 4 y una explosión 16. Una comprobación por encima del presupuesto se vuelve a intentar en el siguiente tick. Una reacción cuyo coste supera todo el presupuesto se ejecuta sola en un chunk que aún no ha gastado nada. Cuando la lista de vigilancia está llena, con su valor por defecto de 4096 por dimensión, la comprobación se descarta y se registra una advertencia por sesión. La configuración puede subir o bajar estos límites.

Los nombres que empiezan por `#` son tags. En versiones modernas coinciden con un tag de bloque, como `#minecraft:logs`. 1.12.2 no tiene tags de bloque, así que allí `#` lee un nombre del diccionario de minerales, y una pequeña tabla asocia los tags de vanilla que lo tienen, como `#minecraft:logs` con `logWood`. Un `#` desconocido registra un error y no coincide con nada.

### Reglas para agua y lava

`<namespace>/fluid_rules/*.json`

Un archivo aquí asocia reacciones al agua o la lava de vanilla, sin mixin. Su clave `fluid` nombra el fluido, `minecraft:water` o `minecraft:lava`, y `reactions` acepta la misma lista que la tabla de Reacciones de arriba. Una regla sobre un fluido de vanilla no tiene `interval`, ya que RDPL no tiene un temporizador que pueda usar en esos fluidos. Una regla se activa cuando se produce un contacto o cambia, y la mezcla propia de agua y lava de vanilla se ejecuta primero, algo que un pack no puede detener.

```json
{
  "fluid": "minecraft:water",
  "reactions": [
    { "touching": "mypack:iron_grate", "becomes": "mypack:rusty_grate", "chance": 0.25 }
  ]
}
```

Un fluido de pack no necesita este archivo para sus propios contactos. Sus `reactions` ya nombran el fluido de vanilla con el que se encuentra.

Con `rain`, la lluvia convierte el agua poco profunda en fuentes. Cada vez que vanilla elige una columna para la nieve o un caldero en un chunk cargado cerca de un jugador y está lloviendo allí, el agua que fluye en la parte superior de esa columna, bajo cielo abierto, puede convertirse en una fuente. Cuando varios archivos tienen `rain`, decide el primero que coincide con la columna.

Estas reglas funcionan con `vanillaClients`. Son solo estado del servidor, así que un cliente normal no necesita nada del pack. Una regla que nombra un bloque que el servidor no registra se descarta con su error.

```json
{
  "fluid": "minecraft:water",
  "infinite": {
    "biomes": ["minecraft:swamp", "#minecraft:is_ocean"],
    "dimensions": ["overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#minecraft:is_river"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

| Clave                 | Obligatorio | Valor                   | Por defecto           | Qué hace                                                                                                                                                                                                                                                  |
| --------------------- | ----------- | ----------------------- | --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `infinite`            | no          | objeto                  | ninguno (vanilla)     | `fluid` debe ser `minecraft:water`. Dos fuentes junto a un bloque que fluye forman una tercera solo en los lugares listados; en los demás, nunca. Sin la clave: regla vanilla en todas partes. Los archivos de lava la ignoran con un error               |
| `infinite.biomes`     | no          | lista de texto          | cualquier bioma       | Ids de bioma, o `#` seguido de una etiqueta de bioma                                                                                                                                                                                                      |
| `infinite.dimensions` | no          | lista de texto          | cualquier dimensión   | Mismos nombres que `byDimension`. Si se dan ambas listas, el lugar debe cumplir las dos                                                                                                                                                                   |
| `rain`                | no          | objeto                  | ninguno (desactivado) | `fluid` debe ser `minecraft:water`. Convierte el agua que fluye en una fuente mientras llueve sobre ella, como se describe arriba. Los archivos de lava la ignoran con un error, y una clave desconocida dentro de ella descarta la entrada con un error. |
| `rain.biomes`         | no          | lista de textos         | cualquier bioma       | Igual que `infinite.biomes`.                                                                                                                                                                                                                              |
| `rain.dimensions`     | no          | lista de textos         | cualquier dimensión   | Igual que `infinite.dimensions`.                                                                                                                                                                                                                          |
| `rain.chance`         | no          | número entero, 1 o más  | 160                   | Una de cada tantas columnas elegidas se convierte. Menor es más rápido; 1 convierte cada columna elegida.                                                                                                                                                 |
| `rain.maxLevel`       | no          | número entero, de 1 a 7 | 4                     | Se convierte el agua que fluye de nivel 1 hasta este nivel. El nivel 1 está junto a una fuente y el 7 es el borde más fino. El agua que cae nunca se convierte.                                                                                           |
| `rain.minHeight`      | no          | número entero           | ninguno               | Y más baja en la que puede estar el bloque de agua.                                                                                                                                                                                                       |
| `rain.maxHeight`      | no          | número entero           | ninguno               | Y más alta en la que puede estar el bloque de agua.                                                                                                                                                                                                       |
| `rain.seaLevel`       | no          | true o false            | `false`               | `true`: solo se convierte el agua en o por debajo del nivel del mar del mundo. `false`: el agua se convierte a cualquier altura.                                                                                                                          |
| `rain.inClaims`       | no          | true o false            | `true`                | `true`: el agua dentro de una claim se convierte como cualquier otra. `false`: el agua dentro de una claim nunca se convierte.                                                                                                                            |

La regla de juego `waterSourceConversion` sigue aplicándose donde la lista lo permita. El lugar se comprueba en cada fuente vecina.

### Notas por versión

- **Alcance.** 1.12.2 acepta un `spread` de hasta 15. Las versiones modernas se detienen en 7 y registran una advertencia, ya que su nivel de fluido solo guarda 8 cantidades.
- **Objetos en la lava.** En 1.12.2, un objeto soltado en un fluido de material lava se quema y rebota con el sonido de quemadura. En versiones modernas no rebota.
- **Objetos que se hunden.** En 1.12.2 y 26.1.2, un objeto soltado se hunde en un fluido cuando no hay claves definidas. En 1.20.1, 1.21.1 y 26.2 flota despacio. `buoyancy` hace que todas las líneas sean iguales.
- **Claves de movimiento.** El mod aplica `drag`, `drift` y `buoyancy` en cada línea, no el código de fluidos del juego. `push` también en 1.12.2, y define la corriente del fluido en versiones modernas. Un cliente con otro pack da tirones, como ocurre con cualquier contenido que no coincida.
- **Fluidos de lava y movimiento.** En 1.12.2, un fluido de lava mueve a las criaturas con la física de la lava, o como en tierra una vez que tiene una clave de criatura o de objeto que reemplaza su quemadura. En versiones modernas, las criaturas se mueven en cualquier fluido que no sea agua con la física del agua.
- **Vista dentro del fluido.** Con la cabeza en un fluido, un material de lava empaña la vista a un bloque aproximadamente, y cualquier otro material a unos 20. La superposición submarina se dibuja cuando `drown` es `true`, o en un material de agua cuando se omite `drown`.

## Materiales, pestañas, sonidos, etiquetas

*bloques e ítems*

`<namespace>/materials/*.json`

La ruta del archivo es el nombre del material, que un ítem de herramienta o armadura nombra después en `material`.

```json
{
  "harvestLevel": 3,
  "durability": 1200,
  "efficiency": 9.0,
  "damage": 3.5,
  "enchantability": 18,
  "repairItem": "mypack:ruby",
  "reduction": [3, 6, 8, 3],
  "toughness": 2.0,
  "equipSound": "item.armor.equip_diamond",
  "armorTexture": "mypack:ruby"
}
```

| Clave            | Obligatorio | Valor                   | Por defecto             | Qué hace                                                                                                                                                                                                 |
| ---------------- | ----------- | ----------------------- | ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | no          | 0 a 4                   | `1`                     | Nivel de la herramienta. 0 madera, 1 piedra, 2 hierro, 3 diamante, 4 netherita                                                                                                                           |
| `durability`     | no          | entero                  | `250`                   | Usos antes de romperse                                                                                                                                                                                   |
| `efficiency`     | no          | decimal                 | `6.0`                   | Velocidad de minado. El diamante es 8                                                                                                                                                                    |
| `damage`         | no          | decimal                 | `2.0`                   | Bonificación de daño de ataque                                                                                                                                                                           |
| `enchantability` | no          | entero                  | `14`                    | Lo buenos que salen los encantamientos. El oro es 22                                                                                                                                                     |
| `repairItem`     | no          | nombre de ítem o `#tag` | ninguno                 | Lo que repara en un yunque una herramienta hecha con él: un ítem, o con un `#` inicial cualquier ítem de esa etiqueta, como `#c:nether_stars`. La armadura hecha con él no se repara así, como en 1.12.2 |
| `reduction`      | no          | lista de cuatro enteros | `[2, 5, 6, 2]`          | Puntos de armadura, en el orden botas, pantalones, peto, casco                                                                                                                                           |
| `toughness`      | no          | decimal                 | `0.0`                   | Dureza de armadura, como la tiene el diamante                                                                                                                                                            |
| `equipSound`     | no          | nombre de sonido        | `item.armor.equip_iron` | Sonido al ponerse la armadura                                                                                                                                                                            |
| `armorTexture`   | no          | prefijo de textura      | el nombre del archivo   | La textura de la armadura puesta, leída de `textures/models/armor/<name>_layer_1.png` y `_layer_2.png` bajo ese espacio de nombres                                                                       |

### Pestañas creativas

*materiales, pestañas, sonidos, etiquetas*

`<namespace>/tabs/*.json`

Los bloques, ítems y cubos nombran su pestaña en `creativeTab`. Un id completo, como `mypack:rubypack` o `minecraft:combat`, se usa tal como está escrito. Un nombre suelto se lee como 1.12.2 leía la etiqueta de una pestaña: `buildingBlocks` va a `minecraft:building_blocks`, `decorations` a `minecraft:functional_blocks`, `redstone` a `minecraft:redstone_blocks`, `transportation` y `tools` a `minecraft:tools_and_utilities`, `misc` y `materials` a `minecraft:ingredients`, `food` y `brewing` a `minecraft:food_and_drinks`, y `combat` a `minecraft:combat`, y cualquier otro nombre suelto es la pestaña `<namespace>:<name>` en el espacio de nombres del archivo que la nombra. Una pestaña que ningún archivo declara se crea automáticamente, con el título tomado de `itemGroup.<namespace>.<name>` y mostrando el primer ítem que contiene. La ruta de un archivo de pestaña es el nombre de la pestaña a menos que `label` la sustituya.

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| Clave      | Obligatorio | Valor            | Por defecto           | Qué hace                                                                                                                                                         |
| ---------- | ----------- | ---------------- | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `label`    | no          | cadena           | el nombre del archivo | El id de la pestaña: los bloques y los ítems la nombran en `creativeTab`, y el nombre mostrado sale de `itemGroup.<namespace>.<label>` en los archivos de idioma |
| `icon`     | no          | nombre de ítem   | ninguno               | El ítem mostrado en la pestaña                                                                                                                                   |
| `requires` | no          | lista de cadenas | ninguno               | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar todas presentes, o el archivo se omite                                              |

### Sonidos

*materiales, pestañas, sonidos, etiquetas*

`<namespace>/sounds/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Un archivo aquí registra un evento de sonido con el nombre del archivo, y su contenido no se lee. El audio sale del `assets/<namespace>/sounds.json` del propio pack, en el formato de vanilla, así que distribuye ambos: el índice bajo `assets` y los eventos bajo `data`.

### Etiquetas

*materiales, pestañas, sonidos, etiquetas*

`<namespace>/tags/<kind>/*.json`

Las etiquetas tienen el formato del propio juego en la carpeta del propio juego, y un pack las distribuye como lo haría en un data pack: `tags/items/ores/ruby.json` (1.21.1: `tags/item/`) con `{ "values": ["mypack:ruby_ore"] }` pone el mineral en `mypack:ores/ruby`, y un archivo en `data/forge/tags/items/ores/ruby.json` (1.21.1: `data/c/...`) añade a la etiqueta de convención compartida que lee todo mod. Los bloques e ítems propios de un pack nombran las suyas en las `tags` de la variante, y el mod escribe los archivos por ti; un `harvestTool` y un `harvestToolLevel` escriben del mismo modo las etiquetas `mineable` y `needs_*_tool`.

El diccionario de minerales de 1.12.2 es lo que las etiquetas sustituyeron. Sus nombres se corresponden con las etiquetas de convención: `oreRuby` es `forge:ores/ruby` en 1.20.1 y `c:ores/ruby` en 1.21.1, `ingotCopper` es `ingots/copper`, `gemRuby` es `gems/ruby`, `dustX` es `dusts/x`, `nuggetX` es `nuggets/x`, `blockX` es `storage_blocks/x`, y `logWood`, `plankWood` y `stickWood` son los `minecraft:logs` y `minecraft:planks` del propio juego y el `rods/wooden` de convención. El `"remove": [...]` de un archivo de etiqueta quita entradas sueltas de una etiqueta, y `"replace": true` con un `"values": []` vacío la vacía, de modo que una etiqueta de un pack inferior o de un mod puede recortarse o vaciarse. Para quitar ítems de todas las etiquetas a la vez, y fuera de juego, usa [Bloques e ítems desactivados](04-crafting-loot-and-trade.md#bloques-e-ítems-desactivados).

**Copia por patrón.** Un archivo en `<namespace>/tag_copies/item/*.json` para etiquetas de ítems o `<namespace>/tag_copies/block/*.json` para etiquetas de bloques (un archivo en cualquier otro sitio dentro de `tag_copies` se omite con una línea en el log, y el nombre del archivo lo eliges tú) no enumera nombres. Añade a una sola etiqueta cada ítem o bloque cuyo id coincida con un patrón, así un pack puede llenar una etiqueta sin listar cada miembro. `tag` y `from` son ids de etiqueta, se admite `#` delante (`#mypack:rubies`), y un `from` que no sea un id válido se registra en el log y el archivo se omite. El log dice "Tag copy".

```json
{
  "tag": "mypack:all_logs",
  "matches": "^minecraft:(oak|birch)_log$",
  "from": "minecraft:logs"
}
```

| Clave     | Obligatorio | Valor             | Por defecto | Qué hace                                                                                                                                                                                                                                                                      |
| --------- | ----------- | ----------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`     | sí          | id de etiqueta    |             | La etiqueta que recibe los ítems o bloques                                                                                                                                                                                                                                    |
| `matches` | sí          | expresión regular |             | Un patrón de Java que se busca contra el id de cada ítem o bloque, escrito `namespace:path`, así que coincide en cualquier parte del id salvo que empiece por `^` o acabe en `$`. Un archivo sin patrón, o con uno que no es una expresión válida, se ignora y el log lo dice |
| `from`    | no          | id de etiqueta    | ninguno     | Copia solo de los miembros que ya están en esta etiqueta. Si se omite, se prueba cada ítem o bloque del juego y cada coincidencia entra en `tag`. Una etiqueta `from` sin miembros registra un error y no copia nada                                                          |

La copia se ejecuta una vez, después de que cada mod haya registrado sus ítems y después de aplicar los archivos simples de arriba. Un patrón que no coincide con nada se registra como advertencia y el archivo no hace nada.

## Sobrescritura de propiedades

*bloques e ítems*

`<namespace>/overrides/<target>/<name>.json`

La ruta nombra el objetivo: todo lo que sigue a `overrides/` es el espacio de nombres y el nombre del bloque, ítem o tipo de poción que se modifica.

En todos los demás sitios, un pack sustituye un archivo o añade uno. Una sobrescritura no hace ninguna de las dos cosas: cambia las propiedades de un bloque, ítem o tipo de poción que ya existe, de vanilla o de un mod, sin tocar ninguno de sus archivos. La ruta nombra el objetivo, de modo que `overrides/minecraft/stone.json` cambia `minecraft:stone`, y `overrides/tconstruct/<name>.json` cambia del mismo modo el bloque de ese mod.

Un archivo de sobrescritura puede usar un selector en lugar de una ruta: `"items": [...]`, `"blocks": [...]` o `"fluids": [...]`. Con un selector la ruta ya no nombra el objetivo, solo nombra el archivo. Las claves de ítem llegan entonces a cada ítem seleccionado, las de bloque a cada bloque seleccionado y las [claves de fluido](#propiedades-de-fluidos) a cada fluido seleccionado. Las entradas del selector son nombres de ítem o de bloque, `ns:*`, `#etiqueta` y `@tab:<nombre>`. `effects` sigue funcionando solo por ruta: en un archivo con selector se ignora y se registra un error. `weight` se refiere al id de cada ítem, así que también funciona con selectores.

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

Todas las claves a la vez. Un archivo real solo escribe las que necesita.

```json
{
  "requires": ["tconstruct"],
  "hardness": 0.1,
  "resistance": 3.0,
  "slipperiness": 0.98,
  "light": 10,
  "lightOpacity": 0,
  "soundType": "glass",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "flammability": 5,
  "fireSpread": 5,
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
  "tool": { "speed": 6.0, "minesWith": "#minecraft:mineable/pickaxe" },
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "enchantability": 22,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1, "ambient": false, "showParticles": true }
    ]
  },
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0, "ambient": false, "showParticles": true }
  ]
}
```

### Propiedades de bloques

*sobrescritura de propiedades*

Todas las claves son opcionales y un archivo solo cambia lo que nombra, de modo que un archivo en `overrides/minecraft/stone.json` con solo `hardness`, `light` y `soundType` hace que la piedra se pique casi al instante, brille y suene como el cristal. Un archivo lleva juntas las claves de bloque, ítem y poción. Estas se aplican cuando el objetivo es un bloque:

| Clave          | Valor                                       | Qué hace                                                                                                                                                                                                                                                                                       |
| -------------- | ------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`     | decimal                                     | Tiempo de minado, la misma cifra que acepta una definición de bloque. Sin `resistance`, también sube la resistencia a las explosiones al menos a esa misma cifra, como hace 1.12.2                                                                                                             |
| `resistance`   | decimal                                     | Resistencia a las explosiones como la lee 1.12.2: el bloque conserva tres quintos de la cifra, de modo que `10` da el `6` de la piedra                                                                                                                                                         |
| `slipperiness` | decimal                                     | `0.6` es suelo normal, `0.98` es hielo                                                                                                                                                                                                                                                         |
| `light`        | `0` a `15`                                  | Luz que emite                                                                                                                                                                                                                                                                                  |
| `lightOpacity` | `0` a `15`                                  | Cuánta luz detiene el bloque                                                                                                                                                                                                                                                                   |
| `soundType`    | uno de los tipos de sonido                  | Sonidos de pisada, colocación y rotura                                                                                                                                                                                                                                                         |
| `harvestTool`  | `pickaxe`, `axe`, `shovel`, `hoe` o `sword` | Qué lo pica rápido, escrito en las etiquetas de herramientas; `harvestToolLevel`, `0` por defecto, fija el nivel: 1 piedra, 2 hierro, 3 diamante, 4 y superiores netherita. Si el bloque suelta ítems sin la herramienta adecuada se queda como lo tenga el bloque                             |
| `flammability` | entero                                      | Con qué facilidad se consume al arder; `fireSpread`, `5` por defecto, con qué facilidad le llega el fuego                                                                                                                                                                                      |
| `randomTick`   | objeto                                      | El bloque se convierte en otro bloque en su tick aleatorio, con los mismos `becomes`, `chance` y `sound` que el [`randomTick`](03-blocks-and-items-1.md#claves-de-archivo) de una definición de bloque. El tick aleatorio propio del bloque, si lo tiene, sigue ejecutándose antes             |
| `collision`    | `false` o seis números, de 0 a 1            | Sustituye aquello con lo que chocan las entidades, escrito como el [`collision`](03-blocks-and-items-1.md#claves-de-archivo) de una definición de bloque. `false` deja que las entidades lo atraviesen. Funciona en bloques que construyen sus propias cajas, como vallas, escaleras y paneles |
| `speedFactor`  | número, 0 o más                             | Cada tick que una entidad pasa sobre el bloque, su velocidad se multiplica por este valor, como el [`speedFactor`](03-blocks-and-items-1.md#claves-de-archivo) de una definición de bloque. Sustituye al del propio bloque, como el de la arena de almas                                       |
| `jumpFactor`   | número, 0 o más                             | Multiplica el salto de un mob o jugador que salta desde el bloque, como el [`jumpFactor`](03-blocks-and-items-1.md#claves-de-archivo) de una definición de bloque. Sustituye al del propio bloque, como el de la miel                                                                          |
| `creativeTab`  | nombre de pestaña                           | Mueve el bloque a esa pestaña, nombrada como en [Pestañas creativas](#pestañas-creativas)                                                                                                                                                                                                      |

### Propiedades de ítems

*sobrescritura de propiedades*

| Clave            | Valor                                                               | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ---------------- | ------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxStackSize`   | `1` a `64`                                                          | Tamaño de la pila                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `maxDamage`      | entero                                                              | Durabilidad                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `containerItem`  | nombre de ítem                                                      | Se queda en la cuadrícula de fabricación, como ocurre con un cubo                                                                                                                                                                                                                                                                                                                                                                                   |
| `tool`           | objeto                                                              | Añade una regla de minería a los datos de herramienta del ítem: `minesWith` es una etiqueta de bloque como `#minecraft:mineable/pickaxe`, y `speed`, mayor que 0, es lo rápido que el ítem mina esos bloques. El ítem también cuenta como la herramienta correcta para ellos, así que sueltan su botín. Las demás reglas de minería del ítem quedan detrás de esta. Un archivo con un `tool` malo registra un error y deja la herramienta como está |
| `food`           | objeto                                                              | Hace el ítem comestible, véase más abajo                                                                                                                                                                                                                                                                                                                                                                                                            |
| `weight`         | número desde 0                                                      | Peso llevado de uno de estos ítems (en un bloque, el de su ítem), en la unidad de los archivos de pesos. Gana a cada entrada de los archivos de pesos. Consulta [Pesos de ítems](04-crafting-loot-and-trade.md#pesos-de-ítems)                                                                                                                                                                                                                      |
| `fireResistant`  | `true` o `false`                                                    | El ítem soltado no arde en el fuego ni en la lava. Sustituye el valor del ítem solo para esta clave                                                                                                                                                                                                                                                                                                                                                 |
| `rarity`         | `common`, `uncommon`, `rare`, `epic` o un color de chat como `gold` | Sustituye la rareza del ítem solo para esta clave. Gana a la `rarity` propia de cada variante. Un color de chat también se ve sobre un `item_name` coloreado que trae el ítem. Un nombre desconocido registra un error y el ítem pasa a `common`                                                                                                                                                                                                    |
| `rarityWhen`     | lista de objetos                                                    | Rareza según los datos o el daño de la pila. Cada entrada necesita un `rarity` (los mismos valores) y `nbt` (SNBT que deben contener los datos personalizados de la pila), `damage` (el daño exacto), o ambos. Gana la primera coincidencia, y estas entradas se prueban antes que las del propio ítem del pack. Una pila con su propio componente de rareza se deja como está                                                                      |
| `glint`          | `true` o `false`                                                    | Fuerza el brillo de encantamiento a encenderse o apagarse                                                                                                                                                                                                                                                                                                                                                                                           |
| `full3d`         | `true` o `false`                                                    | No hace nada en una sobrescritura y registra un aviso. En un archivo de ítem solo elige el padre del modelo generado, cuando el pack no tiene modelo propio para el ítem                                                                                                                                                                                                                                                                            |
| `enchantability` | entero, 0 o más                                                     | Qué buenos son los encantamientos que una mesa le da, en cualquier ítem. El oro es 22. `0` quita la encantabilidad                                                                                                                                                                                                                                                                                                                                  |
| `creativeTab`    | nombre de pestaña                                                   | Mueve el ítem a esa pestaña, nombrada como en [Pestañas creativas](#pestañas-creativas)                                                                                                                                                                                                                                                                                                                                                             |
| `harvestLevels`  | objeto de herramienta a nivel                                       | Fija el nivel de cosecha del ítem para cada herramienta que nombra: `pickaxe`, `axe`, `shovel`, `hoe` o `sword`. Los niveles cuentan como lo hace `harvestToolLevel`                                                                                                                                                                                                                                                                                |
| `attributes`     | objeto                                                              | Sustituye los `attributes` del ítem del pack solo para esta clave. Acepta las mismas formas que un archivo de ítem: `{"attackDamage": 4}`, o la forma larga con `amount`, `operation` (de `0` a `2`) y `slot` (`mainhand`, `offhand`, `feet`, `legs`, `chest` o `head`). Sin `slot` se usa la ranura natural del ítem                                                                                                                               |
| `repair`         | `false`, o un id de ítem, `#etiqueta` o `*`                         | Sustituye el `repair` del ítem del pack solo para esta clave. `false` rechaza la reparación en el yunque. `true` o una cadena vacía registran un error y dejan `repair` como está                                                                                                                                                                                                                                                                   |
| `components`     | objeto                                                              | Componentes del ítem por id, escritos como los `components` de un ítem derivado, como `{"minecraft:max_stack_size": 16}`. Un valor `null` quita el componente. Se aplica después de las otras claves del ítem, así que gana sobre ellas. Un componente que no existe o no se decodifica registra un error y se omite                                                                                                                                |

Un nombre que es a la vez un bloque y un ítem, y el ítem de todo bloque colocable lo es, toma ambos grupos de un solo archivo:

```json
{
  "hardness": 0.2,
  "food": {
    "heal": 4,
    "saturation": 0.3,
    "alwaysEdible": true,
    "effects": [
      { "potion": "minecraft:speed", "duration": 200, "amplifier": 1 }
    ]
  }
}
```

En `overrides/minecraft/oak_planks.json` eso hace que los tablones se rompan casi tan rápido como la tierra y que se puedan comer. `food` acepta `heal` (`1`), `saturation` (`0.6`), `alwaysEdible` (`false`; `true` permite comer con la barra de hambre llena) y `effects`, cuyas entradas se escriben exactamente como las de un tipo de poción. Un ítem que ya es comida acepta nuevos `heal`, `saturation` y `alwaysEdible`; `effects` en uno de esos no está soportado, y el registro lo indica. Cuando el ítem comestible coloca un bloque, apunta al cielo para comer, ya que apuntar a un bloque lo coloca: ese es el orden de uso de vanilla, no un fallo.

### Propiedades de fluidos

*sobrescrituras de propiedades*

Un archivo con una lista `fluids` cambia fluidos que ya existen. La lista contiene ids de fluido, rutas o `*` para todos los fluidos, y estas claves solo se aplican en un archivo así:

```json
{
  "fluids": ["water", "lava"],
  "temperature": 400,
  "density": 1200,
  "viscosity": 2000,
  "luminosity": 5,
  "gaseous": false,
  "color": "3366FF",
  "rarity": "uncommon",
  "unlocalizedName": "mypack.brine"
}
```

| Clave             | Valor                                | Qué hace                                                                                                                                                                                       |
| ----------------- | ------------------------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `temperature`     | entero, kelvin                       | Temperatura del fluido                                                                                                                                                                         |
| `density`         | entero                               | Densidad del fluido, negativa para un gas. No hace que el flujo suba                                                                                                                           |
| `viscosity`       | entero                               | Qué tan lento fluye. El ritmo de flujo cambia solo en un fluido de otro mod, a una vez cada viscosity / 200 ticks; en un fluido del pack, agua o lava solo cambia el valor que leen otros mods |
| `luminosity`      | `0` a `15`                           | Luz que emite. Los bloques de agua y lava de vanilla mantienen su propia luz                                                                                                                   |
| `gaseous`         | `true` o `false`                     | Fija el signo de la densidad, negativo para `true`                                                                                                                                             |
| `color`           | color hex                            | Tinte del fluido. Nunca repinta el agua ni la lava del mundo                                                                                                                                   |
| `rarity`          | `common`, `uncommon`, `rare`, `epic` | La rareza del fluido, que leen otros mods; el nombre del cubo no cambia con ella. Un color de chat registra "Unknown rarity" y se usa `common`                                                 |
| `unlocalizedName` | texto                                | El nombre que se muestra, leído de la clave de idioma `fluid.<text>`                                                                                                                           |

### Efectos de los tipos de poción

*sobrescritura de propiedades*

`effects` en el nivel superior del archivo reescribe por completo la lista de efectos de un tipo de poción:

```json
{
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0 }
  ]
}
```

En `overrides/minecraft/swiftness.json`, la poción de velocidad ahora concede levitación. Cada entrada acepta `potion` (obligatoria), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) y `showParticles` (`true`), igual que en `potion_types/`, y la lista no puede estar vacía.

### Otros mods, recargas y límites

*sobrescritura de propiedades*

Un objetivo que pertenece a otro mod debería llevar ese mod en `requires`, de modo que el archivo se omita en silencio cuando el mod no está instalado en lugar de notificarse como un objetivo ausente:

```json
{
  "requires": ["tconstruct"],
  "hardness": 1.0
}
```

Las sobrescrituras son en vivo. Los valores originales se recuerdan antes del primer cambio, de modo que al desactivar el pack y ejecutar `/rdplserver reload` todo vuelve a lo que era, sin reiniciar; lo mismo ocurre en cada entrada a un mundo. Un archivo por objetivo: cuando dos packs sobrescriben lo mismo, el archivo del pack posterior sustituye por completo al anterior, y el registro lo indica.

Eso incluye `randomTick`: una regla que una recarga añade o quita se aplica al instante, tanto en los chunks ya cargados como en los nuevos.

Dos límites que conviene conocer. Un bloque o ítem cuyo propio código calcula una propiedad ignora el campo que hay detrás, de modo que la sobrescritura se aplica pero no cambia nada; vanilla solo hace esto con la resistencia a las explosiones de las escaleras, pero los mods son libres de hacerlo en cualquier sitio. Y los ítems hechos comestibles solo funcionan con ítems sin comportamiento propio al hacer clic derecho: un ítem que ya hace algo al usarse sigue haciéndolo.

Las sobrescrituras necesitan el pack tanto en el cliente como en el servidor, ya que la velocidad de minado, la luz y el comer ocurren todos en la pantalla del jugador, así que no son para packs del lado del servidor. `overrides` en la categoría de configuración `content` desactiva la carpeta por completo.

## Grupos de dureza

*bloques e ítems*

`<namespace>/hardness/*.json`

La ruta del archivo nombra el grupo en el registro y nada más la lee, de modo que varios archivos se acumulan.

Da a un grupo de bloques un multiplicador del tiempo de minado, sorteado por posición de bloque. El bloque en sí nunca cambia: no se registra nada, no se escribe nada en el mundo, y un mundo abierto sin el pack es vanilla normal.

```json
{
  "blocks": ["minecraft:stone"],
  "except": [{ "block": "minecraft:oak_log", "properties": { "axis": "y" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": -64,
  "maxHeight": 319,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### Minería y voladuras

*grupos de dureza*

| Clave             | Obligatorio | Valor                                               | Por defecto        | Qué hace                                                                                                                                                                                                                                                                     |
| ----------------- | ----------- | --------------------------------------------------- | ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | sí          | lista de nombres de bloque u objetos                |                    | El grupo. Las mismas formas que un `replace` de worldgen                                                                                                                                                                                                                     |
| `except`          | no          | lista de nombres de bloque u objetos                | ninguno            | Se saca del grupo, diga lo que diga `blocks`                                                                                                                                                                                                                                 |
| `miningTime`      | no          | número, u objeto con `min` y `max`                  | `1.0`              | Cuántas veces más tarda en romperse el bloque, tanto para un jugador como para un mob con `digs`                                                                                                                                                                             |
| `blastResistance` | no          | número, u objeto con `min` y `max`                  | `1.0`              | Multiplica la resistencia a las explosiones del bloque                                                                                                                                                                                                                       |
| `buckets`         | no          | 1 a 256                                             | `10`               | En cuántos pasos se divide el rango                                                                                                                                                                                                                                          |
| `minHeight`       | no          | entero                                              | el fondo del mundo | Por debajo de esto el sorteo da el paso más duro                                                                                                                                                                                                                             |
| `maxHeight`       | no          | entero                                              | la cima del mundo  | Por encima de esto el sorteo da el paso más duro                                                                                                                                                                                                                             |
| `unbreakable`     | no          | booleano                                            | `false`            | `true`: ningún jugador en supervivencia o aventura ni ningún mob `digs` puede romper los bloques del grupo, sea cual sea el `miningTime`. El modo creativo sí los rompe, y las explosiones siguen según `blastResistance`. `false`: se rompen al ritmo que fija `miningTime` |
| `field`           | no          | objeto                                              | véase más abajo    | La forma en la que se agrupa el sorteo                                                                                                                                                                                                                                       |
| `requires`        | no          | lista de ids de mods o espacios de nombres de packs | ninguno            | El archivo se omite a menos que estén todos presentes                                                                                                                                                                                                                        |

Un solo número da a todos los bloques del grupo el mismo multiplicador, y no se sortea nada. Un `min` y un `max` sortean por posición: `max` donde el campo está vacío, `min` en el centro de un grupo, y los pasos intermedios los decide `buckets`.

### Minería de aventura y desbloqueos

*grupos de dureza*

| Clave         | Obligatorio | Valor            | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------- | ----------- | ---------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | no          | booleano         | `false`     | El bloque se queda donde está cuando se pica: los drops, la experiencia, el desgaste de la herramienta y el sonido de rotura ocurren y el bloque sigue ahí para volver a picarlo, de modo que el grupo es una veta interminable al ritmo que fije `miningTime`. `true`: el bloque se queda donde está cuando se pica, como se describe arriba. `false`: el bloque se elimina al picarlo, como de costumbre. El modo creativo lo elimina como siempre          |
| `adventure`   | no          | objeto           | ninguno     | Quién puede romper el grupo en modo aventura, donde de otro modo no se rompe nada. `tools` enumera los ítems de los cuales uno debe estar en la mano, vacío para cualquier cosa que se sostenga; `teams`, `players` y `entities` dicen quién, un equipo por su nombre, un jugador por su nombre, un mob por su id de entidad para la tarea `digs`, y los tres vacíos significan cualquiera con la herramienta. Supervivencia y creativo no se tocan           |
| `advancement` | no          | `namespace:path` | ninguno     | El grupo cuenta para un jugador solo una vez que tiene ese logro. Dos grupos pueden nombrar el mismo bloque, uno con un logro y otro sin él, y gana el desbloqueado; un jugador sin él recibe el grupo normal, o vanilla si no hay ninguno. Los mobs no tienen logros, de modo que un grupo restringido nunca llega a una tarea `digs`, y la resistencia a las explosiones y el sorteo de textura, que no pertenecen a ningún jugador, salen del grupo normal |
| `becomes`     | no          | objeto           | ninguno     | Los bloques del grupo se convierten en otro bloque, en todo el mundo, en el momento en que cualquier jugador consigue `advancement`: `{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`. Se barren de golpe todos los chunks cargados, y un chunk cargado o creado más tarde se barre al entrar, de modo que el bloque antiguo desaparece para siempre. Dale al nuevo bloque un grupo propio para cambiar cómo se pica                      |

### El campo

*grupos de dureza*

La tirada no se hace para cada bloque de forma totalmente independiente, o lo duro y lo blando serían puro ruido sin forma alguna. `field` decide qué forma adopta, y `type` elige entre dos maneras de conseguirla.

```json
{
  "field": { "type": "speckle" }
}
```

| Clave  | Obligatorio | Valor                | Por defecto | Qué hace                          |
| ------ | ----------- | -------------------- | ----------- | --------------------------------- |
| `type` | no          | `speckle` o `seeded` | `speckle`   | Cuál de los dos siguientes se usa |

#### speckle

*el campo*

Cada bloque sortea su propio escalón, y un bloque contiguo por una cara puede transmitirle un escalón más débil. El resultado son motas densas y de grano fino, la mayoría de un solo bloque, con alguna mancha mayor allí donde se juntan. De los dos, es el que más se acerca a la sensación de minar en el mod del que se toma la idea.

```json
{
  "field": {
    "type": "speckle",
    "chances": [30, 30, 20, 20, 10, 10, 10, 10, 50],
    "spread": 0.15
  }
}
```

| Clave     | Obligatorio | Valor                     | Por defecto                            | Qué hace                                                                                                          |
| --------- | ----------- | ------------------------- | -------------------------------------- | ----------------------------------------------------------------------------------------------------------------- |
| `chances` | no          | lista de enteros, por mil | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | Con qué frecuencia un bloque empieza en cada escalón, el más blando al final. Lo que sobra es el escalón más duro |
| `spread`  | no          | 0.0 a 1.0                 | `0.15`                                 | Con qué frecuencia un escalón pasa al bloque contiguo, un escalón más débil o tres                                |

La lista se lee con el más blando al final, de modo que la última entrada es el escalón más blando y la primera es una por encima del más duro. Con los números anteriores, las probabilidades suman 190 por mil, así que 810 de cada mil bloques empiezan en el escalón más duro; la propagación sube algunos de ellos, y quedan unos siete bloques de cada diez en el escalón más duro y el resto repartido entre ellos.

#### seeded

*el campo*

Las semillas se sitúan en una retícula calculada a partir del mundo y la posición, y el escalón de un bloque depende de lo cerca que esté de la más próxima. El resultado son manchas menos numerosas, mayores y más redondeadas que se funden entre sí, y pueden echar brazos.

```json
{
  "field": {
    "type": "seeded",
    "cell": 8,
    "seeds": 1,
    "reach": 3.0,
    "arms": 0,
    "armReach": 0.0
  }
}
```

| Clave      | Obligatorio | Valor            | Por defecto | Qué hace                                       |
| ---------- | ----------- | ---------------- | ----------- | ---------------------------------------------- |
| `cell`     | no          | entero, bloques  | `8`         | A qué distancia están las semillas             |
| `seeds`    | no          | 1 a 4            | `1`         | Semillas en cada celda                         |
| `reach`    | no          | decimal, bloques | `3.0`       | Hasta dónde llega la influencia de una semilla |
| `arms`     | no          | 0 a 6            | `0`         | Brazos que irradian de cada semilla            |
| `armReach` | no          | decimal, bloques | `0.0`       | Hasta dónde llegan los brazos                  |

Si se omite `arms`, las manchas son redondas. Dar brazos a una semilla la convierte en un nudo con zarcillos, y los brazos de nudos vecinos se alcanzan entre sí, lo que forma una veta en lugar de una mancha. Mantén `reach` por encima de la mitad de `cell` o las manchas no podrán tocarse y obtendrás bolas sueltas sin nada entre ellas.

### Mostrarlo

*grupos de dureza*

El multiplicador es invisible por sí solo. Para que el jugador vea qué bloques son duros, dale al bloque un blockstate con una variante por cada cubo, todas con el mismo peso, listadas empezando por la más dura:

```json
{
  "variants": {
    "": [
      { "model": "mypack:block/stone_step0", "weight": 1 },
      { "model": "mypack:block/stone_step1", "weight": 1 }
    ]
  }
}
```

Minecraft ya elige una variante según la posición del bloque, y un grupo de dureza le entrega el cubo en su lugar, de modo que la textura y el multiplicador siempre coinciden. El pack de ejemplo hace exactamente esto con su piedra de rubí.

Tres cosas tienen que estar bien, y ninguna avisa cuando falla.

**Exactamente `buckets` entradas, todas con el mismo peso.** El cubo se usa como posición en la lista, así que una lista de otra longitud, o una cuyos pesos difieran, apunta en silencio a la textura equivocada.

**Un nombre de modelo con `block/` delante.** En esta versión un blockstate nombra el archivo del modelo completo, así que `"model": "mypack:block/stone_step0"` lee `models/block/stone_step0.json`; un `mypack:stone_step0` a secas busca `models/stone_step0.json`, que no existe, y la entrada se descarta sin decir nada.

**La misma clave que pide el juego.** Un bloque con un solo estado se identifica con `""`, y la piedra de vanilla es uno de ellos. Un bloque con propiedades se identifica con todas ellas, de modo que una sobrescritura para un tronco necesita `axis=x`, `axis=y` y `axis=z`, cada uno con su propia lista.

Activa `worldgenDebug` y cada grupo de dureza se comprueba contra su modelo ya compilado al entrar en un mundo, indicando el blockstate, cuántas variantes sobrevivieron, qué textura acabó teniendo cada una y qué packs fusionó el juego para llegar ahí. Es la forma más rápida de encontrar cualquiera de las tres anteriores, y además avisa cuando sobrescribir un blockstate compartido ha cambiado un estado que el grupo nunca nombró.

### Lo que no alcanza

*grupos de dureza*

Solo cambia la minería del propio jugador. Las máquinas que rompen bloques leen la dureza del bloque directamente y no se ven afectadas. Los bloques que coloca un jugador se sortean igual que cualquier otro, ya que la tirada pertenece al lugar y no al bloque, y un bloque transportado a otro sitio adopta lo que diga su nuevo lugar.

## Compostables

*bloques e ítems*

`<namespace>/compostables/*.json`

La ruta del archivo lo nombra en el log y nada más lo lee, así que varios archivos se apilan.

Cambia qué ítems acepta un compostador y con qué probabilidad sube cada uno su nivel. Un pack añade sus propios ítems o quita los de vanilla. El cargador escribe el resultado como el data map `neoforge:compostables`, así que el compostador y los aldeanos lo leen igual que cualquier otro data map.

```json
{
  "add": [
    { "item": "mypack:husk", "chance": 0.65 },
    { "item": "#minecraft:flowers", "chance": 0.65 }
  ],
  "remove": ["minecraft:poisonous_potato"],
  "requires": ["mypack"]
}
```

| Clave          | Tipo                  | Por defecto | Qué hace                                                                                                                                                                        |
| -------------- | --------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | lista                 | ninguno     | Ítems que se pueden compostar. Cada entrada es un objeto con las claves de abajo.                                                                                               |
| `add[].item`   | id de ítem o etiqueta | ninguno     | El ítem como `namespace:name`, o una etiqueta de ítems como `#namespace:name`. Un ítem desconocido registra una línea con el nombre del archivo y el id, y la entrada se omite. |
| `add[].chance` | número                | ninguno     | La probabilidad, de 0 a 1, de que un ítem suba el compostador un nivel. Una entrada sin probabilidad, o fuera de 0 a 1, registra una línea y se omite.                          |
| `remove`       | lista de ítems        | ninguno     | Ítems o etiquetas `#` que se quitan de la tabla, también los de vanilla. Un ítem desconocido registra una línea y se omite.                                                     |
| `requires`     | lista                 | ninguno     | Ids de pack que deben estar cargados todos para que el archivo se aplique.                                                                                                      |

Cuando dos entradas nombran el mismo ítem, gana la que se lee al final. Una carga registra `Loaded N compostable(s) and M compostable removal(s)`. Quitar un archivo le quita sus entradas la próxima vez que se leen los packs.

## Semillas de hierba

*bloques e ítems*

`<namespace>/grass_seeds/*.json`

La ruta del archivo lo nombra en el log y nada más lo lee, así que varios archivos se apilan.

Cambia las semillas que puede soltar la hierba al romperse. Un pack añade su propia semilla a la lista o quita una de vanilla. El cargador edita las tablas de botín `minecraft:blocks/short_grass` y `minecraft:blocks/tall_grass`: donde una tabla suelta semillas de trigo, ahora elige una semilla de una lista ponderada, y siguen aplicándose a la elección la probabilidad propia de la tabla, el bonus de fortuna y las reglas de explosión.

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| Clave          | Tipo                 | Por defecto | Qué hace                                                                                                                                                        |
| -------------- | -------------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | lista                | ninguno     | Semillas que añadir. Cada entrada es un objeto con las claves de abajo.                                                                                         |
| `add[].item`   | id de ítem           | ninguno     | La semilla, como `namespace:name`. Un ítem desconocido registra una línea con el nombre del archivo y el id, y la entrada se omite.                             |
| `add[].weight` | número               | `10`        | Cuánto sale la semilla frente a las demás de la lista. Las semillas de trigo de vanilla pesan 10. Nunca menos de 1.                                             |
| `remove`       | lista de ids de ítem | ninguno     | Ítems de semilla que quitar de la lista. Al principio solo las semillas de trigo están en ella; un `remove` que no coincide con nada registra que no hizo nada. |
| `requires`     | lista                | ninguno     | Ids de pack que deben estar cargados todos para que el archivo se aplique.                                                                                      |

Primero se aplican todas las quitas de todos los archivos y después todas las adiciones, así que una semilla quitada en un archivo y añadida en otro queda presente. Las tablas se reconstruyen a partir de las del juego cada vez que se cargan, así que quitar un pack restaura las semillas de trigo. Una carga registra `Loaded N grass seed(s)`.

---

[Contenido](../../HOWTO.md#español) · [← Anterior](03-blocks-and-items-1.md) · [Siguiente →](04-crafting-loot-and-trade.md)
