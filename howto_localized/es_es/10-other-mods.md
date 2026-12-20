[Contenido](../../HOWTO.md#español) · [← Anterior](09-control-2.md) · [Siguiente →](11-reference.md)

# Otros mods

## Integración con Blast Plaster

*otros mods*

`<namespace>/blastplaster/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Blast Plaster gestiona el comportamiento posterior a una explosión: reparar cráteres bloque a bloque, talado consciente de los árboles, control de drops. Por sí solo lee una única configuración global. Dirigido desde un pack responde **por dimensión**, y es el pack quien aporta la decisión en lugar de pedir a los jugadores que editen una configuración. Sin archivos de pack, o sin Blast Plaster instalado, nada de esto hace nada, y la carpeta se omite con una línea en el registro.

Las claves escritas en el nivel superior del archivo se aplican en todas partes; un bloque `dimensions` las sustituye para una dimensión por su id. Todo lo que un pack nunca nombra conserva lo que diga la propia configuración de Blast Plaster, de modo que un pack fija las pocas que le importan y deja el resto en paz.

Todas las claves, mostradas a la vez. Un archivo real escribe solo las que necesita.

```json
{
  "explosionMode": "EJECT_DROPS",
  "healCreepers": true,
  "healNonPlayerTNT": true,
  "healWither": true,
  "healAll": false,
  "processPlayerIgnitedTNT": false,
  "customEntitiesToHeal": ["icbmclassic:missile"],
  "healFullTrees": true,
  "maxTreeSize": 400,
  "minimumTicksBeforeHeal": 200,
  "randomTickVar": 20,
  "overrideBlocks": false,
  "enableFakeTossedBlocks": true,
  "enableExplosionFlash": true,
  "explosionFlashDuration": 10,
  "explosionFlashLightLevel": 15,
  "explosionFlashParticleCount": 40,
  "explosionFlashPulses": 2,
  "enableExplosionSmoke": true,
  "explosionSmokeDuration": 100,
  "explosionSmokeParticleCount": 30,
  "playerTNTAlwaysDrops": false,
  "playerTNTDropFullBlocks": false,
  "enableDropSuppression": true,
  "dtSpecialDrops": true,
  "preventMobDrops": false,
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#minecraft:logs=minecraft:stripped_oak_log@0.5"],
  "dimensions": {
    "minecraft:the_nether": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "minecraft:the_end": { "enableExplosionSmoke": false }
  }
}
```

`explosionMode` es el interruptor principal: `HEAL` restaura el cráter con el tiempo, `EJECT_DROPS` deja el agujero y suelta aproximadamente un tercio de los bloques (comportamiento de vanilla), `VISUAL_TOSS` deja el agujero y no suelta nada. Cuando lo dirige un pack, el valor por defecto es `EJECT_DROPS` (no el `HEAL` de Blast Plaster), de modo que una instalación sin configurar se comporta como vanilla.

| Clave                                                                                                       | Valor                                | Qué hace                                                                                                                                                                                                                                                                                                                             |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | Qué ocurre después del estallido                                                                                                                                                                                                                                                                                                     |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | verdadero o falso                    | `true`: esas explosiones se gestionan. `false`: se dejan sin tocar                                                                                                                                                                                                                                                                   |
| `processPlayerIgnitedTNT`                                                                                   | verdadero o falso                    | `true`: el TNT que encendió un jugador se gestiona con el resto. `false`: se deja sin tocar                                                                                                                                                                                                                                          |
| `customEntitiesToHeal`                                                                                      | lista de nombres de entidad          | Explosiones de otros mods, nombradas como `modid:entity`                                                                                                                                                                                                                                                                             |
| `healFullTrees`                                                                                             | verdadero o falso                    | `true`: un árbol alcanzado por una explosión se retira o se restaura entero. `false`: se corta a medias                                                                                                                                                                                                                              |
| `maxTreeSize`                                                                                               | número                               | El máximo de bloques que puede reclamar un árbol antes de dejarlo en paz                                                                                                                                                                                                                                                             |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | números                              | Cuánto tarda en empezar la reparación y cuán irregular es su ritmo                                                                                                                                                                                                                                                                   |
| `overrideBlocks`                                                                                            | verdadero o falso                    | `true`: la reparación sobrescribe lo que se haya construido desde entonces en el agujero. `false`: la reparación respeta lo construido                                                                                                                                                                                               |
| `enableFakeTossedBlocks`                                                                                    | verdadero o falso                    | `true`: los escombros salen despedidos de la explosión. `false`: no sale ningún escombro                                                                                                                                                                                                                                             |
| `enableExplosionFlash`                                                                                      | verdadero o falso                    | `true`: aparece el destello brillante en el momento de la explosión. `false`: no hay destello                                                                                                                                                                                                                                        |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | números                              | Cuánto dura el destello, cuánto brilla, cuántas partículas lanza y cuántas veces pulsa                                                                                                                                                                                                                                               |
| `enableExplosionSmoke`                                                                                      | verdadero o falso                    | `true`: queda la columna de humo posterior. `false`: no hay humo                                                                                                                                                                                                                                                                     |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | números                              | Cuánto persiste el humo y cuán denso es                                                                                                                                                                                                                                                                                              |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | verdadero o falso                    | `playerTNTAlwaysDrops` `true`: el TNT de un jugador siempre suelta objetos reales y quita los bloques, sea cual sea el modo de explosión; `false`: sigue el modo. `playerTNTDropFullBlocks` `true`: esos drops son los bloques completos, como con toque de seda; `false`: los drops normales del bloque                             |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | verdadero o falso                    | `enableDropSuppression` `true`: en los modos de reparación y de lanzamiento no aparece ningún objeto suelto (semillas, palos, lianas) con una explosión; `false`: pueden aparecer. `dtSpecialDrops` `true`: los bloques de Dynamic Trees sueltan el tronco y palos planos del árbol; `false`: los objetos completos de Dynamic Trees |
| `preventMobDrops`                                                                                           | verdadero o falso                    | `true`: los mobs muertos por una explosión no sueltan nada. `false`: siguen soltando drops                                                                                                                                                                                                                                           |
| `blockConversions`                                                                                          | lista de reglas                      | En qué se convierte un bloque volado en lugar de volver como era, de modo que una construcción se desgasta un paso por explosión                                                                                                                                                                                                     |

`blockConversions` decide en qué se convierte un bloque volado en lugar de volver como era. Una regla se lee `<source>=<result>[@chance]`: el origen es un id de bloque, o una etiqueta de bloque con un `#` inicial; el resultado es un id de bloque, o `nothing` para dejar el espacio vacío; la probabilidad va de 0.0 a 1.0 y por defecto es 1.0. Gana la primera regla que coincide, así que las reglas específicas van por encima de las generales, y un bloque que ya es el resultado de alguna regla nunca se vuelve a convertir: un muro cede un paso por explosión en lugar de desgastarse hasta desaparecer.

**Aspecto totalmente vanilla:** `EJECT_DROPS` más `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` y `playerTNTAlwaysDrops`, todos en `false`. Cada clave admite configuración por dimensión.

**Los clientes vanilla** no notan nada fuera de lo normal. El destello es la única función que coloca un bloque, así que con `vanillaClients` en `true` se fuerza a `false`; todo lo demás son partículas e ítems que un cliente normal entiende.

No son claves de pack: el registro de depuración de Blast Plaster y su emparejamiento de tronco y hojas (la identificación de árboles debe tener una única respuesta en todo el juego). Ambos se quedan en la propia configuración de Blast Plaster.

## Archivos de visor de recetas

*otros mods*

`data/<namespace>/viewer/*.json` (cliente RDPL)

El nombre del archivo lo eliges tú; solo se lee la carpeta, y varios archivos se suman. Un archivo de visor cambia lo que muestra el visor de recetas sin cambiar el juego: añade páginas de descripción, oculta ítems, fluidos, recetas y categorías enteras, añade pilas de ítems, distingue variantes de un ítem, nombra catalizadores y reúne ítems en grupos. Funciona con JEI, REI y EMI, y no hace nada sin uno de ellos; la tabla de después de las claves dice qué lee cada visor.

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#c:ingots/copper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft:smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft:smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft:smelting", "minecraft:crafting"],
  "add_fluids": ["minecraft:water"],
  "hide_ingredients": [ { "type": "mezz.jei.api.neoforge.NeoForgeTypes.FLUID_STACK", "entries": ["minecraft:lava"] } ],
  "groups": [ { "id": "mypack:runes", "name": "mypack.group.runes", "items": ["mypack:rune_blade"] } ]
}
```

| Clave              | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | Mods, espacios de nombres u opciones `config:` que deben estar presentes, como en cualquier archivo del pack                                                                                                                                                                                                                                                                                                                                                                                      |
| `info`             | Cada entrada lista `items` y un `text`. El texto es una clave de idioma, traducida desde `assets/<namespace>/lang` del pack al dibujar la página. Un ítem escrito como `#nombre` es cada ítem de esa etiqueta de ítems                                                                                                                                                                                                                                                                            |
| `hide_recipes`     | Las claves de un selector de recetas (`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `paths`, `match`) ocultan recetas de fabricación por id; las demás recetas se ocultan por su categoría. `types` lista ids como `minecraft:fuel` y oculta cada una con sus recetas; la tabla de después de las claves dice qué tipo de id acepta cada visor. Un id que ningún plugin cargado registra se registra en el log y la categoría se muestra como antes                              |
| `add_items`        | Pilas de ítems añadidas a la lista de ítems, escritas como un id de ítem con `{nbt}` opcional, como `minecraft:diamond_sword{tier:2}`; el NBT pasa a ser datos del ítem, y las claves que el juego no tiene como componente se conservan como datos personalizados. JEI muestra una entrada por ítem, así que una pila que solo se diferencia del ítem simple por datos personalizados aparece solo cuando `subtypes` nombra esas claves para su ítem. Un ítem desconocido se registra y se omite |
| `hide_items`       | Ítems ocultos de la lista de ítems. Los nombres se escriben como en `names` de un archivo desactivado, y `#nombre` toma una etiqueta de ítems. Los ítems siguen en el juego                                                                                                                                                                                                                                                                                                                       |
| `hide_fluids`      | Fluidos ocultos en JEI, por id de fluido como `minecraft:lava`; un nombre sin espacio de nombres se lee como `minecraft`. Un nombre que no es un fluido registrado se registra y se omite                                                                                                                                                                                                                                                                                                         |
| `subtypes`         | Un objeto de id de ítem a una lista de claves de datos personalizados de primer nivel. Las pilas de ese ítem cuyos valores en esas claves difieren obtienen sus propias entradas y sus propias búsquedas de recetas en JEI                                                                                                                                                                                                                                                                        |
| `catalysts`        | Cada entrada nombra un id de `category` de JEI y los `items` que se muestran como sus catalizadores, así que la página de recetas de esa categoría los muestra y buscar uno de ellos encuentra la categoría                                                                                                                                                                                                                                                                                       |
| `groups`           | Cada entrada tiene un `id`, un `name` que es una clave de idioma, e `items` escritos como en `hide_items`. REI los muestra como entradas plegables en la lista de ítems. JEI y EMI no tienen API para grupos de ítems, así que un archivo que los lista se registra en el log y los grupos no se muestran                                                                                                                                                                                         |
| `remove_catalysts` | Cada entrada nombra un id de `category` de JEI, el del propio visor como `minecraft:smelting`, y los `items` que se quitan de sus catalizadores, sea cual sea el mod que los añadió; la categoría se mantiene. Los nombres se escriben como en `hide_items`. Un id que ningún plugin registra no coincide con nada                                                                                                                                                                                |
| `hide_info`        | Ítems escritos como en `hide_items`. Se oculta cada página de descripción de la categoría `jei.information` de JEI que liste uno de ellos, sea cual sea el mod que la añadió                                                                                                                                                                                                                                                                                                                      |
| `category_order`   | Ids de categoría, los del propio visor como `minecraft:smelting`. Las categorías listadas van primero, en ese orden, y el resto siguen en su orden habitual. Los archivos se apilan en el orden de carga                                                                                                                                                                                                                                                                                          |
| `add_fluids`       | Fluidos añadidos a la lista de ingredientes por id de fluido, como `minecraft:water`, 1000 mB cada uno. Un nombre sin espacio de nombres se lee como `minecraft`. Un id que no es un fluido registrado se registra y se omite                                                                                                                                                                                                                                                                     |
| `add_ingredients`  | Cada entrada tiene un `type` y `entries`. El tipo es un campo estático de JEI escrito `paquete.Clase.CAMPO`, como `mezz.jei.api.constants.VanillaTypes.ITEM_STACK`, o un id de tipo de entrada de REI o EMI como `minecraft:item` o `minecraft:fluid`. Las entradas son ids de registro, con un `*` final como comodín. Solo devuelve lo que un archivo de visor ocultó en la misma carga, nunca lo que ocultó otro mod; un tipo o una entrada que no se encuentra se registra y se omite         |
| `hide_ingredients` | Mismas entradas que `add_ingredients`; los ingredientes que coinciden se ocultan del visor. Los ingredientes siguen en el juego. Un tipo de fluido de JEI es `mezz.jei.api.neoforge.NeoForgeTypes.FLUID_STACK` con el id de cada fluido, como `minecraft:lava`                                                                                                                                                                                                                                    |

Lo que lee cada visor:

| Clave              | JEI                                      | REI                                                                                                                                                    | EMI                                                                                                                                           |
| ------------------ | ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------- |
| `info`             | sí                                       | sí                                                                                                                                                     | sí                                                                                                                                            |
| `hide_recipes`     | sí, `types` toma ids de categoría de JEI | sí, `types` toma ids de tipo de receta o ids de categoría de REI; un id de JEI de vanilla como `minecraft:fuel` pasa a `minecraft:plugins/fuel` de REI | sí, para las recetas del gestor de recetas del juego, por las claves del selector o por `types`; `types` también toma ids de categoría de EMI |
| `add_items`        | sí                                       | sí                                                                                                                                                     | sí                                                                                                                                            |
| `hide_items`       | sí                                       | sí                                                                                                                                                     | sí                                                                                                                                            |
| `hide_fluids`      | sí                                       | sí                                                                                                                                                     | sí                                                                                                                                            |
| `subtypes`         | sí                                       | sí                                                                                                                                                     | sí                                                                                                                                            |
| `catalysts`        | sí                                       | sí                                                                                                                                                     | sí, `category` toma un id de categoría de EMI                                                                                                 |
| `groups`           | no                                       | sí, como entradas plegables                                                                                                                            | no, se registra como no soportado                                                                                                             |
| `remove_catalysts` | sí                                       | sí                                                                                                                                                     | sí, se aplica tras registrar todos los plugins, así que un puesto que añada un mod más tarde se mantiene                                      |
| `hide_info`        | sí                                       | sí                                                                                                                                                     | sí                                                                                                                                            |
| `category_order`   | sí                                       | sí, va primero en el orden de categorías de REI durante la sesión; REI lo guarda en su propia configuración solo cuando REI guarda                     | sí                                                                                                                                            |
| `add_fluids`       | sí                                       | sí                                                                                                                                                     | sí                                                                                                                                            |
| `add_ingredients`  | igual que `hide_ingredients`             | igual que `hide_ingredients`; una adición gana a un ocultado de la misma entrada                                                                       | igual que `hide_ingredients`                                                                                                                  |
| `hide_ingredients` | sí                                       | sí, tipo `minecraft:item` o `minecraft:fluid` o cualquier id de tipo de entrada de REI                                                                 | sí para ítems y fluidos; cualquier otro tipo se registra y se omite                                                                           |

Los archivos se leen cada vez que arranca el visor de recetas, así que un cambio se ve cuando el visor se ha reiniciado.

---

[Contenido](../../HOWTO.md#español) · [← Anterior](09-control-2.md) · [Siguiente →](11-reference.md)
