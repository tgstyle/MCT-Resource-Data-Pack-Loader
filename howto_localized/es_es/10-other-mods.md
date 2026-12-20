[Contenido](../../HOWTO.md#español) · [← Anterior](09-control-2.md) · [Siguiente →](11-reference.md)

# Otros mods

## Universal Tweaks

*otros mods*

Universal Tweaks se solapa con varios de los ajustes de vanilla de este mod. Donde se solapan, este mod se aparta (queda en el registro cada vez, con lo que se omitió) en lugar de que dos mods editen el mismo método.

| Qué se solapa                 | Cuándo se aparta este mod                         |
| ----------------------------- | ------------------------------------------------- |
| `promptLeafDecay`             | Universal Tweaks tiene `Fast Leaf Decay` activado |
| `lenientPaths`                | Universal Tweaks tiene `Lenient Paths` activado   |
| `cactusMaxHeight`             | Universal Tweaks está instalado                   |
| `caneMaxHeight`               | Universal Tweaks está instalado                   |
| Retorno del portal del Nether | Universal Tweaks está instalado                   |

Los dos primeros leen los propios interruptores de Universal Tweaks de `config/Universal Tweaks - Tweaks.cfg`, de modo que desactivar uno allí devuelve ese trabajo a este mod. El par de alturas no tiene tal interruptor que leer, solo `Cactus Size` y `Sugar Cane Size`, así que este mod se aparta siempre que Universal Tweaks esté presente y la altura se fija allí.

**Retorno del portal del Nether**: este mod registra dónde entraste al Nether y te devuelve allí, en lugar de la búsqueda del portal más cercano de vanilla. Universal Tweaks tiene su propio tratamiento, así que se omite por completo cuando está instalado.

**Nada de esto toca un pack.** Todo lo anterior trata del cactus, la caña, las hojas, los caminos y los portales propios de Minecraft. Los bloques que define tu pack llevan su propio comportamiento, y los portales de pack bajo `portals/*.json` son un sistema aparte que Universal Tweaks nunca ve.

## Mo' Villages

*otros mods*

Mo' Villages añade biomas de aldea y cambia los materiales de las aldeas, ambas cosas que los packs también pueden fijar. A diferencia de los solapamientos con Universal Tweaks, aquí el pack se queda con la última palabra.

| Qué se solapa                  | Qué ocurre                                                                                                                                                                                                  |
| ------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structureSpacing` para aldeas | Mo' Villages fija su propia separación a partir de `villageDistance` después de que este mod la haya pedido. Si un pack nombró una separación, este mod devuelve su número y lo dice una vez en el registro |
| `villageBlocks`                | Mo' Villages cambia los materiales de las aldeas por bioma y marca el cambio como final. El mapa de un pack se aplica después de eso, así que el pack gana                                                  |
| `structureBiomes` para aldeas  | Mo' Villages añade sus biomas a la lista propia del juego. La lista blanca de un pack sigue decidiendo lo que sobrevive                                                                                     |

Nada de esto necesita activarse. Si un pack no indica separación ni mapa de bloques, Mo' Villages se deja a su aire.

Dos cosas que conviene saber cuando ambos están instalados. Mo' Villages fija también `minTownSeparation`, que no hace absolutamente nada en 1.12: el campo se escribe una vez y nunca se lee, ni por el juego ni por este mod. Y los bloques de una aldea los decide Mo' Villages por bioma antes de que se ejecute `villageBlocks`, de modo que mapear tanto el bloque original como el bloque al que Mo' Villages lo cambió abarca una aldea de cualquiera de las dos maneras, `minecraft:cobblestone=...` y `minecraft:brick_block=...` juntos.

## CoFH World

*otros mods*

Los mods que requieren CoFH World cargan sin él: el requisito se elimina automáticamente, salvo en los mods que realmente llaman a su API y fallarían.

Su propia generación entonces no ocurre, porque CoFH World es lo que lee sus `assets/<modid>/world/*.json`. Se espera que un pack lo cubra.

Si no, `readCofhWorldFiles` lee esos archivos directamente de los jars de los mods y los genera a través de este mod. Es `false` por defecto, y se aparta cuando está instalado el CoFH World real, que entonces genera con normalidad. Se convierte cada generador y distribución de CoFH que produzca algo, asignado a las formas y dispersiones de arriba. Las formas son la geometría propia de este mod, así que un lago o una aguja no se verán idénticos. Las listas de estructuras con peso, las tablas de rotación y espejo, las listas de bloques ignorados y el estrechamiento de las estalagmitas se trasladan todos. El estrechamiento se iguala por forma y no por fórmula, de modo que el contorno de una aguja es parecido pero no idéntico.

Convertir los archivos en un pack es la vía admitida, y la única manera de cambiar lo que generan.

## Lost Cities

*otros mods*

Lost Cities sustituye el generador del Overworld por uno propio, de modo que todo lo conectado al generador ordinario dejaría de funcionar en sus mundos. Una compatibilidad que solo se carga cuando Lost Cities está instalado traslada tres cosas:

- `generatorOptions` da forma al terreno entre las ciudades y bajo ellas. Lost Cities lee solo los ajustes de ruido, de modo que el nivel del suelo, el nivel del agua, las cuevas, los lagos y los interruptores de estructuras salen de sus propios perfiles, y `seaLevel` no hace nada en sus mundos; el resumen del registro lo indica. `terrainWorldTypes` lo condiciona como a cualquier otro tipo, y se reconoce como `lostcities`.
- Un mundo vacío funciona, incluido el que provoca una lista de biomas totalmente bloqueada. Las ciudades y el terreno desaparecen ambos, y la plataforma y el punto de aparición se comportan igual que en cualquier otro sitio.
- El `stoneBlock` de un bioma de pack sustituye a la piedra bajo él, en cada tipo de paisaje que tiene Lost Cities, normal, flotante, espacial y de caverna.

Las ciudades en sí no son algo que este mod deba cambiar. Su tamaño y frecuencia, de qué están hechos los edificios, el nivel del suelo y del agua, todo vive en los propios archivos de perfil de Lost Cities bajo `config/lostcities`, y su JSON de edificios pasa por su propio ajuste `assets` en el mismo lugar. Un pack que distribuye un mundo de Lost Cities distribuye esos archivos junto con él, igual que distribuye la configuración de cualquier otro mod.

`worldType` fijado en `lostcities` hace que todo mundo nuevo sea un mundo de Lost Cities, igual que lo hace `biomesop` o `realistic`. Forzar un tipo descarta los ajustes que habría llevado el mundo, de modo que el mundo acaba en el perfil por defecto de Lost Cities, y `defaultProfile` en `config/lostcities/general.cfg` nombra cuál es. A la inversa, un pack que fuerza un tipo distinto le quita Lost Cities a un jugador que lo eligió, de modo que un pack que pretende dejar esa elección abierta añade `lostcities` a `worldTypeExceptions`.

Todo lo demás nunca pasó por el generador y funciona igual que en cualquier otro sitio: el worldgen del pack, el bloqueo de menas y biomas, la separación de estructuras y los spawners, el lecho de roca plano, el retrogen, la pregeneración, y sus dos tablas de botín de cofres se sobrescriben e inyectan como cualesquiera otras.

## Integración con Blast Plaster

*otros mods*

`<namespace>/blastplaster/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se apilan.

Blast Plaster (una dependencia de este mod) se encarga del comportamiento posterior a una explosión: curar cráteres bloque a bloque, tala consciente de los árboles, control de drops. Por sí solo lee una única configuración global. Dirigido desde un pack responde **por dimensión**, y el pack aporta la decisión en lugar de pedir a los jugadores que editen una configuración. La tala de árboles de las aldeas también reutiliza su geometría de árboles, que es la razón por la que un árbol sobre un camino nuevo cae entero. Sin archivos de pack, Blast Plaster se comporta exactamente como si estuviera instalado solo.

Las claves escritas en el nivel superior del archivo se aplican en todas partes; un bloque `dimensions` las sobrescribe para una dimensión por id. Todo lo que un pack nunca nombra conserva lo que diga la propia configuración de Blast Plaster, de modo que un pack fija las pocas que le importan y deja el resto en paz.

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
  "blockConversions": ["minecraft:stone=minecraft:cobblestone@0.75", "#logWood=minecraft:log:0@0.5"],
  "dimensions": {
    "-1": { "explosionMode": "HEAL", "minimumTicksBeforeHeal": 200 },
    "1": { "enableExplosionSmoke": false }
  }
}
```

`explosionMode` es el interruptor principal: `HEAL` restaura el cráter con el tiempo, `EJECT_DROPS` deja el agujero y suelta aproximadamente un tercio de los bloques (comportamiento vanilla), `VISUAL_TOSS` deja el agujero y no suelta nada. Cuando lo dirige un pack, el valor por defecto es `EJECT_DROPS` (no el `HEAL` de Blast Plaster), de modo que una instalación sin configurar se comporta como vanilla.

| Clave                                                                                                       | Valor                                | Qué hace                                                                                                                                                                                                                                                                                                                             |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | Qué ocurre después del estallido                                                                                                                                                                                                                                                                                                     |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | verdadero o falso                    | `true`: esas explosiones se gestionan. `false`: se dejan sin tocar                                                                                                                                                                                                                                                                   |
| `processPlayerIgnitedTNT`                                                                                   | verdadero o falso                    | `true`: el TNT que encendió un jugador se gestiona con el resto. `false`: se deja sin tocar                                                                                                                                                                                                                                          |
| `customEntitiesToHeal`                                                                                      | lista de nombres de entidad          | Explosiones de otros mods, nombradas como `modid:entity`                                                                                                                                                                                                                                                                             |
| `healFullTrees`                                                                                             | verdadero o falso                    | `true`: un árbol alcanzado por una explosión se retira o se restaura entero. `false`: se corta a medias                                                                                                                                                                                                                              |
| `maxTreeSize`                                                                                               | número                               | El máximo de bloques que puede reclamar un árbol antes de dejarse en paz                                                                                                                                                                                                                                                             |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | números                              | Cuánto tarda en empezar la reparación, y cuán irregular es su ritmo                                                                                                                                                                                                                                                                  |
| `overrideBlocks`                                                                                            | verdadero o falso                    | `true`: la reparación sobrescribe lo que se haya construido desde entonces en el agujero. `false`: la reparación deja en su sitio lo que se construyó allí                                                                                                                                                                           |
| `enableFakeTossedBlocks`                                                                                    | verdadero o falso                    | `true`: los escombros que salen despedidos de la explosión. `false`: no sale ningún escombro despedido                                                                                                                                                                                                                               |
| `enableExplosionFlash`                                                                                      | verdadero o falso                    | `true`: aparece el destello brillante en el momento de la explosión. `false`: no hay destello                                                                                                                                                                                                                                        |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | números                              | Cuánto dura el destello, con qué intensidad arde, cuántas partículas lanza y cuántas veces pulsa                                                                                                                                                                                                                                     |
| `enableExplosionSmoke`                                                                                      | verdadero o falso                    | `true`: queda la columna de humo posterior. `false`: no hay humo                                                                                                                                                                                                                                                                     |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | números                              | Cuánto persiste el humo y cuán denso se alza                                                                                                                                                                                                                                                                                         |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | verdadero o falso                    | `playerTNTAlwaysDrops` `true`: el TNT de un jugador siempre suelta objetos reales y quita los bloques, sea cual sea el modo de explosión; `false`: sigue el modo. `playerTNTDropFullBlocks` `true`: esos drops son los bloques completos, como con toque de seda; `false`: los drops normales del bloque                             |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | verdadero o falso                    | `enableDropSuppression` `true`: en los modos de reparación y de lanzamiento no aparece ningún objeto suelto (semillas, palos, lianas) con una explosión; `false`: pueden aparecer. `dtSpecialDrops` `true`: los bloques de Dynamic Trees sueltan el tronco y palos planos del árbol; `false`: los objetos completos de Dynamic Trees |
| `preventMobDrops`                                                                                           | verdadero o falso                    | `true`: los mobs muertos por una explosión no sueltan drops. `false`: siguen soltándolos                                                                                                                                                                                                                                             |
| `blockConversions`                                                                                          | lista de reglas                      | En qué se convierte un bloque alcanzado en lugar de volver como era, de modo que una construcción se desgasta un paso por explosión                                                                                                                                                                                                  |

`blockConversions` decide en qué se convierte un bloque alcanzado en lugar de volver como era. Una regla se lee `<source>=<result>[@chance]`: el origen es un id de bloque, un id de bloque con un meta (`minecraft:log:1`), o un nombre del diccionario de minerales con un `#` delante; el resultado es un id de bloque, un id de bloque con un meta, o `nothing` para dejar el espacio vacío; la probabilidad va de 0.0 a 1.0 y por defecto es 1.0. La primera regla que coincide gana, así que las reglas específicas van encima de las generales, y un bloque que ya es el resultado de alguna regla nunca se vuelve a convertir: un muro cede un paso por explosión en lugar de desgastarse hasta la nada.

**Aspecto totalmente vanilla:** `EJECT_DROPS` más `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` y `playerTNTAlwaysDrops`, todos desactivados. Cada clave admite configuración por dimensión.

**Los clientes vanilla** no ven nada fuera de lo normal. El destello es la única característica que coloca un bloque, así que con `vanillaClients` en `true` se fuerza a `false`; todo lo demás son partículas e ítems que un cliente normal entiende.

No son claves de pack: el registro de depuración de Blast Plaster y su emparejamiento de troncos con hojas (la identificación de árboles debe ser una única respuesta en todo el juego). Ambos permanecen en la propia configuración de Blast Plaster.

## Materiales de Tinkers' Construct

*otros mods*

`<namespace>/tinker_materials/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se apilan. Un archivo añade materiales a Tinkers' Construct, o a su versión Antique, y se lee al arrancar, antes de que Tinkers termine de cargarse, para que los moldes de piezas y las recetas de fundición que Tinkers construye a partir del fluido de un material lo incluyan. Los archivos con un `requires` que no se cumple se omiten.

```json
{
  "requires": ["tconstruct"],
  "removeMaterials": ["paper"],
  "materials": [
    {
      "id": "rubymetal",
      "color": "#E0115F",
      "displayName": "Ruby Metal",
      "craftable": true,
      "ore": "ingotRuby",
      "repair": [{ "ore": "ingotRuby", "needed": 1, "matched": 1 }],
      "shard": { "item": "minecraft:quartz" },
      "head": { "durability": 400, "speed": 5.0, "attack": 4.0, "level": 2 },
      "handle": { "modifier": 1.2, "durability": 30 },
      "extra": { "durability": 60 },
      "bowString": { "modifier": 1.3 },
      "arrowShaft": { "modifier": 0.8, "bonusAmmo": 5 },
      "fletching": { "accuracy": 0.9, "modifier": 1.1 },
      "traits": ["dense"]
    }
  ],
  "edits": [
    { "id": "flint", "head": { "durability": 999 } },
    { "id": "stone", "removeTraits": ["cheap"] }
  ]
}
```

Claves de primer nivel:

| Clave             | Qué hace                                                                                                                                              |
| ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`        | Ids de mod que deben estar cargados, como en cualquier archivo de contenido                                                                           |
| `removeMaterials` | Ids de material que se quitan de Tinkers. Se ejecuta primero en el archivo, así que un archivo puede quitar un material y añadir otro con el mismo id |
| `materials`       | Materiales nuevos, abajo. Un id que ya existe se omite con un error; para ese caso usa `edits`                                                        |
| `edits`           | Cambios a materiales que ya existen, abajo. Se ejecuta después de `materials`                                                                         |

Claves de una entrada de `materials`:

| Clave                   | Qué hace                                                                                                                                                                                           |
| ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`                    | En minúsculas, sin espacios. Obligatorio                                                                                                                                                           |
| `color`                 | Color como `#RRGGBB`. Por defecto blanco                                                                                                                                                           |
| `displayName`           | Nombre que se muestra en el juego. Sin él, Tinkers busca `material.<id>.name` en un archivo de idioma                                                                                              |
| `craftable`             | `true` permite fabricar el material en el constructor de piezas a partir de sus ítems. Por defecto `false`                                                                                         |
| `fluid`                 | Nombre de un fluido registrado; el material pasa a ser fundible. Un fluido desconocido omite el material                                                                                           |
| `ore`                   | Nombre del diccionario de minerales del lingote; también es el ítem que lo representa                                                                                                              |
| `repair`                | Lista de ítems de reparación. Cada uno tiene `ore` o `item` (con `meta` opcional), `needed` (ítems consumidos, por defecto 1) y `matched` (lingotes de valor de reparación que dan, por defecto 1) |
| `shard`                 | `{"item": "mod:name", "meta": 0}`, el ítem que se devuelve como fragmento (vale la mitad de un lingote)                                                                                            |
| `traits`                | Ids de rasgos existentes, añadidos como rasgos por defecto                                                                                                                                         |
| Bloques de estadísticas | Se listan abajo                                                                                                                                                                                    |

Los bloques de estadísticas se usan en `materials` y en `edits`. En un `edit`, un campo omitido conserva el valor actual del material; en un material nuevo toma el valor por defecto.

| Bloque                   | Campos (por defecto)                                                                                                                                                                                                                        |
| ------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `head`                   | `durability` (100), `speed` (1.0), `attack` (1.0), `level` (0)                                                                                                                                                                              |
| `handle`                 | `modifier` (1.0), `durability` (0)                                                                                                                                                                                                          |
| `extra`                  | `durability` (0)                                                                                                                                                                                                                            |
| `bow`                    | `drawSpeed` (1.0), `range` (1.0), `damage` (0.0)                                                                                                                                                                                            |
| `bowString`              | `modifier` (1.0)                                                                                                                                                                                                                            |
| `projectile`             | `{}`; marca el material como usable para cabezas de proyectil. Una estadística de cabeza lo añade por sí sola                                                                                                                               |
| `arrowShaft`             | `modifier` (1.0), `bonusAmmo` (0)                                                                                                                                                                                                           |
| `fletching`              | `accuracy` (1.0), `modifier` (1.0)                                                                                                                                                                                                          |
| `core`, `plates`, `trim` | Estadísticas de Construct's Armory: `core` `durability` (1.0) y `defense` (0.0); `plates` `modifier` (1.0), `durability` (0.0) y `toughness` (0.0); `trim` `durability` (0.0). Se omiten con un error si Construct's Armory no está cargado |

Claves de una entrada de `edits`:

| Clave                   | Qué hace                                                                                                           |
| ----------------------- | ------------------------------------------------------------------------------------------------------------------ |
| `id`                    | Un material existente. Un id desconocido omite la entrada. Obligatorio                                             |
| Bloques de estadísticas | Sustituyen ese bloque; los campos omitidos se quedan como están. Una estadística que el material no tenía se añade |
| `traits`                | Ids de rasgos existentes que se añaden como rasgos por defecto                                                     |
| `removeTraits`          | Ids de rasgo que se quitan del material, de todas sus listas de estadísticas                                       |

Los `edits` se ejecutan al inicializar RDPL. Construct's Armory añade sus rasgos de armadura a los materiales vanilla en su propia inicialización, así que quitar uno de esos rasgos puede no surtir efecto; las estadísticas de armadura no se ven afectadas.

RDPL no añade ninguna receta de fundición para el lingote; Tinkers construye el molde de la pieza a partir del propio fluido. Con `vanillaClients` en `true` no se registra nada de aquí, como con cualquier otro contenido que añade al juego.

Líneas de registro:

- `Loaded N Tinkers material(s)`, `Loaded N Tinkers material edit(s)` y `Loaded N Tinkers material removal(s)` una vez leídos todos los archivos.
- `Tinkers material <id> in <file> cannot be removed, since it does not exist`
- `Tinkers edit in <file> names the material '<id>', which does not exist, skipping it`
- `Tinkers material <id> in <file> has no trait <trait> to remove`
- `Tinkers material <id> in <file> names the unknown trait <trait>, skipping the trait`
- `Tinkers material <id> in <file> has a repair item with no ore and no registered item '<item>', skipping it`
- `Tinkers material <id> in <file> names the shard item '<item>', which is not registered, skipping the shard`
- `Tinkers material <id> in <file> has armor stats, which need Construct's Armory, skipping them`

No incluido:

| Elemento                            | Motivo                                                                                                                                     |
| ----------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| Definir un rasgo nuevo              | Un rasgo de Tinkers es código Java (una subclase de `ModifierTrait`), así que no puede ser datos. Un material usa rasgos que ya existen    |
| Materiales ocultos                  | Tinkers quita los materiales ocultos al final del post-init, salvo que una integración de Tinkers los muestre, y una integración es código |
| Función de localizador              | Es una función de script; `displayName` cubre un nombre fijo                                                                               |
| Quitar un rasgo de todo el registro | Solo es datos la eliminación de un rasgo de un material                                                                                    |

## Tipos de infusión de Mekanism

*otros mods*

`<namespace>/infusion_types/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se apilan. Un archivo añade tipos de infusión a Mekanism, las clases de infusión que acepta el Infusor Metalúrgico, y puede hacer que ciertos ítems sean fuente de uno. Los tipos se registran al arrancar, antes de que se carguen las texturas de bloque, así que el icono se toma del pack sin ningún paso adicional. Los puentes de recetas del propio mod llegan al nuevo tipo por su nombre, como `mekanism:metallurgic_infuser` lo hace mediante `infuse`.

```json
{
  "requires": ["mekanism"],
  "remove": ["fungi"],
  "types": [
    {
      "name": "sapphire",
      "texture": "mypack:blocks/infuse/sapphire",
      "items": [ { "item": "mypack:sapphire_dust", "amount": 10 } ]
    }
  ]
}
```

| Clave      | Obligatorio | Valor                | Por defecto | Qué hace                                                                                                                                                                                                      |
| ---------- | ----------- | -------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | no          | lista de texto       | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes                                                                                                                        |
| `remove`   | no          | lista de texto       | ninguno     | Nombres de tipos de infusión existentes que se quitan, escritos exactamente como Mekanism los nombra. Se ejecuta antes que `types`, así que un archivo puede quitar un tipo y añadir otro con el mismo nombre |
| `name`     | sí          | texto                | ninguno     | El nombre del tipo. Un nombre que Mekanism ya tiene se registra y se omite                                                                                                                                    |
| `texture`  | sí          | ubicación de recurso | ninguno     | El icono, como la ruta bajo `textures/`. `mypack:blocks/infuse/sapphire` es `assets/mypack/textures/blocks/infuse/sapphire.png`, una imagen de 16 por 16. Solo lo necesita el cliente                         |
| `items`    | no          | lista de objetos     | ninguno     | Ítems que cuentan como este tipo de infusión. Cada uno tiene un `item`, escrito como en otras carpetas del pack, y un `amount` de 1 o más. Un ítem o cantidad incorrectos se registran y ese ítem se omite    |

El nombre del tipo en el juego es la clave de idioma `infuse.<name>`, que da el archivo de idioma del pack. Un servidor también necesita el archivo, ya que una máquina o un ítem guardado nombra su tipo y Mekanism busca ese nombre al cargarse. Un error en un tipo se registra y no detiene a los demás. Un nombre de `remove` que Mekanism no tiene se registra como `Mekanism infusion type {name} in {key} cannot be removed because no such type exists, skipping it`, y una eliminación que falla como `Mekanism infusion type {name} in {key}: could not remove it: {cause}`.

## Mods de tumbas

*otros mods*

No hace falta configuración. Los ítems de `player_loot` se unen a los drops de muerte ordinarios antes de que cualquier mod de tumbas los lea, de modo que acaban en la tumba con el inventario: funciona con Gravestone, GraveStone Mod, Corail Tombstone y cualquier otro que lea la lista de drops de la muerte. Por entrada, `dropLoose` evita la lista de drops para que los ítems queden en el suelo para quien los mató en lugar de ir a la tumba. Claves y la salvedad de `dropLoose`: [Botín de jugadores](04-crafting-loot-and-trade.md#botín-de-jugadores).

## Archivos de visor de recetas

*otros mods*

`<namespace>/viewer/*.json` (cliente RDPL)

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se apilan. Un archivo de visor da forma a lo que muestra JEI sin cambiar el juego: añade páginas de descripción, oculta ítems, fluidos, recetas y categorías enteras, añade pilas de ítems, distingue variantes de un ítem y nombra catalizadores. Sin JEI no hace nada; Had Enough Items usa plugins de JEI, así que también lee los archivos.

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#ingotCopper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft.smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft.smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft.crafting", "minecraft.smelting"],
  "add_fluids": ["water"],
  "hide_ingredients": [ { "type": "mekanism.client.jei.MekanismJEI.TYPE_GAS", "entries": ["tritium"] } ]
}
```

| Clave              | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | Mods, espacios de nombres u opciones `config:` que deben estar presentes, como en cualquier archivo del pack                                                                                                                                                                                                                                                                                                                                                                                      |
| `info`             | Cada entrada lista `items` y un `text`. El texto es una clave de idioma, traducida desde `assets/<namespace>/lang` del pack cuando se dibuja la página. Un ítem escrito como `#nombre` equivale a todos los ítems con ese nombre del diccionario de minerales                                                                                                                                                                                                                                     |
| `hide_recipes`     | Las claves de un selector de recetas (`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `match`) ocultan recetas de fabricación por id; JEI solo lleva el id de las recetas de fabricación, así que las demás se ocultan por su categoría. `types` lista ids de categoría de JEI como `minecraft.fuel` en esta línea, y oculta cada una con sus recetas. Un id que ningún plugin cargado registra se registra en el log y la categoría se muestra como antes                         |
| `add_items`        | Pilas de ítems añadidas a la lista de ítems, escritos como id de ítem con un `{nbt}` opcional, como `minecraft:diamond_sword{tier:2}`. JEI muestra una entrada por ítem, así que una pila que solo se diferencia del ítem base por su NBT aparece únicamente si `subtypes` nombra las claves NBT de ese ítem. Un ítem desconocido se registra y se omite                                                                                                                                          |
| `hide_items`       | Ítems ocultos de la lista de ítems. Los nombres se escriben como en el `names` de un archivo de contenido desactivado, y `#nombre` toma un nombre del diccionario de minerales. Los ítems siguen en el juego                                                                                                                                                                                                                                                                                      |
| `hide_fluids`      | Fluidos ocultos de JEI, por nombre de fluido como `lava`. Un nombre que no es un fluido registrado se registra y se omite                                                                                                                                                                                                                                                                                                                                                                         |
| `subtypes`         | Un objeto de id de ítem a una lista de claves NBT de nivel superior. Las pilas de ese ítem cuyos valores listados difieren tienen sus propias entradas y sus propias búsquedas de recetas en JEI                                                                                                                                                                                                                                                                                                  |
| `catalysts`        | Cada entrada nombra un id de `category` de JEI y los `items` que se muestran como sus catalizadores, de modo que la página de recetas de esa categoría los muestra y una búsqueda sobre ellos encuentra la categoría                                                                                                                                                                                                                                                                              |
| `remove_catalysts` | Cada entrada nombra un id de `category` de JEI y los `items` que se quitan de sus catalizadores, sea cual sea el mod que los añadió; la categoría se mantiene. Los nombres se escriben como en `hide_items`. Un id que ningún plugin registra no coincide con nada                                                                                                                                                                                                                                |
| `hide_info`        | Ítems escritos como en `hide_items`. Se oculta cada página de descripción de la categoría `jei.information` de JEI que liste uno de ellos, sea cual sea el mod que la añadió                                                                                                                                                                                                                                                                                                                      |
| `category_order`   | Ids de categoría de JEI. Las categorías listadas van primero, en ese orden, y el resto siguen en su orden habitual. Los archivos se apilan en el orden de carga                                                                                                                                                                                                                                                                                                                                   |
| `add_fluids`       | Fluidos añadidos a la lista de ingredientes de JEI, por nombre de fluido, 1000 mB cada uno. Un nombre que no es un fluido registrado se registra y se omite                                                                                                                                                                                                                                                                                                                                       |
| `add_ingredients`  | Para tipos de ingrediente distintos de ítems y fluidos. Cada entrada tiene un `type`, el campo estático del `IIngredientType` de un mod escrito `paquete.Clase.CAMPO` (por ejemplo `mezz.jei.api.ingredients.VanillaTypes.ENCHANT`), y `entries`, los ids únicos de JEI de los ingredientes, con un `*` final para un prefijo. Devuelve ingredientes registrados que estaban ocultos; no puede crear los que JEI nunca registró. Un tipo o una entrada que no se encuentra se registra y se omite |
| `hide_ingredients` | Mismas entradas que `add_ingredients`; los ingredientes que coinciden se ocultan de JEI. Los ingredientes siguen en el juego. También oculta fluidos, con el tipo `mezz.jei.api.ingredients.VanillaTypes.FLUID` y el id de JEI de cada fluido, `fluid:` y su nombre, como `fluid:lava`                                                                                                                                                                                                            |
| `groups`           | JEI no tiene API para grupos de ítems, así que un archivo que los lista se registra una vez por recarga y los grupos no se muestran                                                                                                                                                                                                                                                                                                                                                               |

Los archivos se vuelven a leer con `/rdpl reload`, porque JEI se reinicia solo cada vez que se recargan los recursos; F3+T hace lo mismo.

---

[Contenido](../../HOWTO.md#español) · [← Anterior](09-control-2.md) · [Siguiente →](11-reference.md)
