[Contenido](../../HOWTO.md#español) · [← Anterior](05-creatures-and-hazards-1.md) · [Siguiente →](06-the-world-1.md)

## Órdenes de trabajo

*criaturas y peligros*

`<namespace>/orders/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta y varios archivos se suman. Un archivo contiene una lista `orders` y, junto a ella, tres ajustes para todo el pack; el primer archivo que fija uno lo decide.

Una orden es un trabajo que las variantes de entidad nombradas como sus encargados hacen para un jugador: extraen los bloques que nombra dentro de su área, o traen sus ítems desde otros cofres, y llevan lo obtenido a su cofre. Todas las formas de abrir una funcionan desde un cliente vanilla:

- **Un cartel.** Coloca un cartel sobre un cofre o junto a él y escribe la palabra `sign` de la orden en la primera línea. La orden se abre en ese cofre, y la segunda línea del cartel muestra cuántos ítems faltan. Romper el cartel, o el cofre, la cancela.
- **Una herramienta.** Haz clic derecho sobre un trabajador, sin agacharte, con una herramienta del tipo `tool` de la orden. El trabajador toma la herramienta, la que tenía vuelve a ti, y trabaja la orden en el cofre más cercano dentro de su área.
- **Un cofre de existencias.** Renombra un cofre a `stockName` en un yunque y colócalo. Cada ítem de su primera fila se mantiene lleno hasta un montón completo: los trabajadores lo traen de otros cofres dentro del área de la primera orden `haul` del paquete, con los encargados, la prioridad y el área de esa orden.
- **Una parcela de aldea.** Una parcela que indica un `orderSign` levanta ella misma el cartel. El cofre debe estar justo debajo del cartel o a su lado, y la plantilla de la parcela debe incluirlo. Cualquier trabajador libre que los `takers` de la orden nombren (uno que ningún jugador contrató y que no está en ningún equipo) puede trabajarla, y genera trabajadores libres como cualquier orden. No paga puntos, botín ni función, porque ningún jugador la abrió; dale `standing` para mantenerla abierta. Un cartel cuya palabra no coincide con ninguna orden registra un error al cargarse su chunk. En una parcela de mapa de estructuras girada, el cartel se coloca respecto a la huella del mapa completo, así que con una pieza más pequeña que su celda queda desplazado en el tamaño de la celda menos el ancho de la pieza.

```json
{
  "stockName": "Stock",
  "hire": "minecraft:emerald",
  "spawnCap": 1,
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
      "sign": "Mine",
      "tool": "pickaxe",
      "areaByTier": [8, 16, 24, 32],
      "limit": 64,
      "workers": 2,
      "priority": 1,
      "speed": 1.5,
      "wins": "mypack:ore_done",
      "points": 5,
      "loot": "mypack:miner_reward",
      "takers": ["mypack:miner", "team:Red", "tag:digger"]
    },
    {
      "job": "farm",
      "blocks": "cropWheat",
      "sign": "Farm",
      "tool": "hoe",
      "standing": 64,
      "area": 12,
      "takers": ["mypack:farmer"]
    },
    {
      "job": "haul",
      "blocks": "logWood",
      "sign": "Haul",
      "deliver": "chest",
      "takers": ["mypack:porter"]
    }
  ]
}
```

Dos órdenes más. La primera mantiene a sus trabajadores fuera de terrenos que el jugador que la abrió no puede excavar. La segunda se abre solo para jugadores que han conseguido un logro y pertenecen a un equipo, y solo en invierno y en el Overworld. Un jugador que no cumple los requisitos ve "You cannot open that order yet" y la orden sigue cerrada.

```json
{
  "orders": [
    {
      "job": "mine",
      "blocks": "oreIron",
      "sign": "Mine",
      "tool": "pickaxe",
      "claims": "owner",
      "takers": ["mypack:miner"]
    },
    {
      "job": "gather",
      "blocks": "logWood",
      "sign": "Chop",
      "advancement": "mypack:foresters_guild",
      "anyTeam": true,
      "seasons": ["winter"],
      "dimensions": ["0"],
      "takers": ["mypack:logger"]
    }
  ]
}
```

Ajustes junto a `orders`:

| Clave       | Obligatorio | Valor          | Por defecto | Qué hace                                                                                                                                                                                                              |
| ----------- | ----------- | -------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stockName` | no          | cadena         | `Stock`     | El nombre que convierte un cofre colocado en cofre de existencias, sin distinguir mayúsculas. Vacío desactiva los cofres de existencias                                                                               |
| `hire`      | no          | nombre de ítem | ninguno     | Contrata a un trabajador libre: haz clic derecho sobre él con este ítem, sin agacharte, y será tuyo y el ítem se gasta. Un trabajador libre no pertenece a ningún jugador ni equipo. Metadatos como `minecraft:dye:4` |
| `spawnCap`  | no          | entero         | `1`         | Cuántos trabajadores puede generar una orden en su cofre cuando no acude ninguno. `0` no genera ninguno                                                                                                               |

Claves de la orden:

```json
{
  "job": "gather",
  "blocks": "oreIron",
  "wins": {
    "runs": "mypack:ore_done",
    "scriptFile": "scripts/ore_done.js",
    "args": { "bonus": 2 },
    "include": [ "scripts/lib/common.js" ]
  }
}
```

| Clave                                                                                                     | Obligatorio         | Valor                               | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| --------------------------------------------------------------------------------------------------------- | ------------------- | ----------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `job`                                                                                                     | sí                  | `gather`, `mine`, `farm` o `haul`   |             | `gather` y `mine` extraen los bloques que nombra `blocks`, como el bloque mismo o como lo que suelta, siempre que un lado dé al aire o a un bloque que no sea un cubo completo. `farm` cosecha los cultivos maduros y vuelve a plantar cada uno con sus propias semillas. `haul` lleva los ítems que nombra `blocks` desde otros cofres y contenedores al cofre de la orden                                                                                       |
| `blocks`                                                                                                  | sí, salvo en `farm` | nombre del diccionario de minerales | ninguno     | Lo que quiere la orden, como `oreIron`, `logWood` o `cropWheat`, sin distinguir mayúsculas. En una orden `farm` limita la cosecha a los cultivos que lo sueltan                                                                                                                                                                                                                                                                                                   |
| `area`                                                                                                    | no                  | entero                              | `16`        | Hasta dónde llega el trabajo desde el cofre, en bloques por cada eje                                                                                                                                                                                                                                                                                                                                                                                              |
| `areaByTier`                                                                                              | no                  | lista de entero                     | ninguno     | El alcance según el nivel de extracción de la herramienta del trabajador: la primera entrada sin herramienta o con nivel 0, luego una entrada por nivel, y la última para cada nivel más allá del final. Sustituye a `area`                                                                                                                                                                                                                                       |
| `deliver`                                                                                                 | no                  | `chest` o `self`                    | `chest`     | `chest` lleva lo recogido al cofre de la orden. `self` lo guarda en el almacenamiento propio del trabajador, y la orden lo cuenta al recogerlo                                                                                                                                                                                                                                                                                                                    |
| `limit`                                                                                                   | no                  | entero                              | `64`        | Cuántos ítems quiere la orden antes de cerrarse                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `standing`                                                                                                | no                  | entero                              | `0`         | Por encima de `0` la orden nunca se cierra: mantiene esa cantidad de sus ítems en el cofre y trabaja cuando hay menos. `limit` entonces no se lee                                                                                                                                                                                                                                                                                                                 |
| `wins`                                                                                                    | no                  | id de función u objeto              | ninguno     | Se ejecuta como cada jugador recompensado cuando se cumple la orden: el jugador que la abrió, o cada miembro conectado del equipo para el que se abrió. Admite un id de función o la forma de objeto mostrada encima de esta tabla, ver Scripts en cualquier definición en el capítulo de Control                                                                                                                                                                 |
| `points`                                                                                                  | no                  | entero                              | `0`         | Puntos que se acreditan a cada jugador recompensado cuando se cumple la orden, en cada objetivo que tenga `points.order` en `true`. Una orden que nunca se cumple no paga nada                                                                                                                                                                                                                                                                                    |
| `loot`                                                                                                    | no                  | tabla de botín                      | ninguno     | Una tabla de botín que se sortea una vez por cada jugador recompensado cuando se cumple la orden. Los objetos van a su inventario, o caen a sus pies si está lleno                                                                                                                                                                                                                                                                                                |
| `workers`                                                                                                 | no                  | entero                              | `1`         | El máximo de trabajadores en la orden a la vez                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `priority`                                                                                                | no                  | entero                              | `0`         | Un trabajador ocioso toma primero la orden abierta de mayor prioridad, luego la más cercana                                                                                                                                                                                                                                                                                                                                                                       |
| `takers`                                                                                                  | sí                  | lista                               |             | Quién puede trabajarla: un nombre de variante, `team:<team>` para cualquier miembro de un equipo del marcador, o `tag:<tag>` para cualquier entidad con esa etiqueta                                                                                                                                                                                                                                                                                              |
| `sign`                                                                                                    | no                  | cadena                              | ninguno     | La palabra de la primera línea de un cartel que abre la orden, sin distinguir mayúsculas                                                                                                                                                                                                                                                                                                                                                                          |
| `speed`                                                                                                   | no                  | número                              | `1`         | Multiplica la velocidad de extracción del trabajador. `2` extrae el doble de rápido que un jugador con la misma herramienta                                                                                                                                                                                                                                                                                                                                       |
| `claims`                                                                                                  | no                  | `ignore` u `owner`                  | `ignore`    | `owner` hace que los trabajadores omitan cada bloque o cofre que el jugador que abrió la orden no puede romper: dentro de una reclamación de la que ese jugador no es miembro, o donde una regla `break` de una zona rechaza el bloque. Una reclamación cuyo abridor está desconectado cuenta como cerrada, y una orden que abrió una parcela de aldea no tiene abridor, así que omite cada bloque reclamado. `ignore` funciona dondequiera que estén los bloques |
| `advancement`                                                                                             | no                  | nombre de logro                     | ninguno     | Un jugador abre la orden (cartel, herramienta o cofre de existencias) solo cuando tiene este logro                                                                                                                                                                                                                                                                                                                                                                |
| `team`, `objective` y `scoreAtLeast`, `dietAtLeast` y `dietCount`, `tag`, `notTeam`, `anyTeam`, `scoreOf` | no                  | como en un bloqueo de receta        | ninguno     | La posición que necesita el jugador que abre, comprobada como en un bloqueo de receta                                                                                                                                                                                                                                                                                                                                                                             |
| `gate`                                                                                                    | no                  | clave de puerta                     | ninguno     | El jugador que abre debe haber desbloqueado esta puerta                                                                                                                                                                                                                                                                                                                                                                                                           |
| `data`                                                                                                    | no                  | comprobaciones de datos             | ninguno     | Datos que debe cumplir el jugador que abre, escritos como el `data` de una puerta de aparición                                                                                                                                                                                                                                                                                                                                                                    |
| `seasons` and `dimensions`                                                                                | no                  | listas                              | ninguno     | La orden solo se abre en estas estaciones y en estas dimensiones                                                                                                                                                                                                                                                                                                                                                                                                  |
| `tool`                                                                                                    | no                  | tipo de herramienta                 | ninguno     | El tipo de herramienta, como `pickaxe`, `axe`, `shovel` o `hoe`, que da esta orden a un trabajador con clic derecho. Un trabajador cuya herramienta no puede extraer un bloque vuelve al cofre por una de este tipo                                                                                                                                                                                                                                               |

**Cómo trabaja un trabajador.** Una variante que nombra un encargado, o todas las variantes cuando algún encargado es un equipo o una etiqueta, busca trabajo una vez por segundo mientras está ociosa. Toma la mejor orden abierta cuyo cofre esté dentro de su área más 32 bloques, la sostiene con un arriendo que caduca si deja de trabajar y conserva el arriendo al guardar y volver a cargar. Extraer tarda lo mismo que para un jugador con la herramienta del trabajador, Eficiencia incluida, y Fortuna cuenta para lo que suelta; Toque de seda no. Lo que extrae va a sus ítems de `storage` si la variante los tiene, si no a su mano secundaria, nunca al suelo. Cuando no puede cargar más, camina al cofre y lo deja todo dentro. Cada bloque desgasta la herramienta, y un trabajador cuya herramienta se rompe vuelve al cofre por otra del mismo tipo, o descansa un minuto si no la hay. Al morir, un trabajador suelta su herramienta y lo que tiene en las manos, y su almacenamiento se vacía una vez, como siempre lo hace el almacenamiento. `mobGriefing` no lo detiene, porque un jugador pidió el trabajo.

**Quién trabaja para quién.** Si el jugador que abre una orden está en un equipo del marcador, solo la toman los trabajadores de ese equipo. Si no, la orden pertenece a ese jugador, y un trabajador pertenece al primer jugador que le da un trabajo, con una herramienta, con `hire` o al tomar una orden de ese jugador; desde entonces solo trabaja las órdenes de ese jugador. Un trabajador libre contratado o al que da una herramienta un jugador de un equipo se une a ese equipo.

**Aparición en el cofre.** Una orden que lleva diez segundos sin trabajador genera a uno de sus encargados variante junto a su cofre, hasta `spawnCap` para esa orden. El trabajador generado pertenece al equipo o al jugador de la orden.

## Exposiciones

*criaturas y peligros*

`<namespace>/exposures/*.json`

La ruta del archivo es el nombre del peligro, y su mensaje de muerte sale de la clave de lang `death.attack.rdpl.<file name>`.

Un peligro definido por el pack: los bloques, ítems, dimensiones, biomas, estructuras, regiones de cuevas, alturas y estaciones que se nombran exponen a los jugadores que están cerca de esos bloques, que llevan esos ítems o que permanecen en esas dimensiones, en niveles; cada nivel aplica efectos y daño periódico. Un peligro también puede contagiarse de mobs y jugadores cercanos, o caer con la lluvia ([Contagio y clima](#contagio-y-clima)). Un archivo define un peligro; varios funcionan a la vez. Los valores por defecto de cada clave son los números que usa la radiación de Immersive World.

```json
{
  "blocks": [ "mypack:nuclear_waste=2", "mypack:uranium_ore" ],
  "items": [ "mypack:nuclear_waste", "#oreUranium=2" ],
  "dimensions": [ "-1" ],
  "biomes": [ "minecraft:desert=2", "#SANDY" ],
  "structures": [ "Village", "mypack:ruin=2" ],
  "caveRegions": [ "mypack:glowcave=2" ],
  "heights": [ "-64:0=2", "200:=1" ],
  "seasons": [ "summer", "winter=2" ],
  "seasonDimension": "mypack:skylands",
  "immunity": "mypack:antirad",
  "immuneItems": [ "mypack:hazmat_helmet", "#itemHazmat" ],
  "immuneTeams": [ "scientists" ],
  "onClear": "mypack:rad/clear",
  "scanInterval": 20,
  "range": 10,
  "sourcesForNextLevel": 4,
  "skipsCreative": true,
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": "mypack:rad/low", "damage": 4.0, "damageInterval": 160,
      "effects": [ { "potion": "minecraft:nausea", "duration": 0, "amplifier": 0, "ambient": false, "showParticles": false },
                   { "potion": "minecraft:hunger" } ] },
    { "effect": "mypack:radiation_2", "onEnter": "mypack:rad/high", "damage": 8.0, "damageInterval": 120,
      "effects": [ { "potion": "minecraft:nausea", "amplifier": 1 }, { "potion": "minecraft:hunger", "amplifier": 1 } ] }
  ]
}
```

`onClear` y el `onEnter` de cada nivel también admiten la forma de objeto, mostrada aquí con ambos:

```json
{
  "onClear": {
    "runs": "mypack:rad/clear",
    "scriptFile": "scripts/rad_clear.js",
    "args": { "sound": "mypack:geiger_off" }
  },
  "levels": [
    { "effect": "mypack:radiation_1", "onEnter": { "include": [ "scripts/lib/rad.js" ], "scriptFile": "scripts/rad_low.js" } }
  ]
}
```

| Clave                 | Obligatorio     | Valor                                        | Por defecto    | Qué hace                                                                                                                                                                                                                                                                                                                                                  |
| --------------------- | --------------- | -------------------------------------------- | -------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`              | una de las once | lista de `block` o `block=level`             |                | Bloques que exponen a un jugador que está cerca de ellos. Sin nivel, es 1                                                                                                                                                                                                                                                                                 |
| `items`               | una de las once | lista de `item` o `item=level`               |                | Ítems que exponen a un jugador que los lleva o los viste, en el inventario, la mano secundaria, las ranuras de armadura y las ranuras de Baubles. Un nombre también puede ser `#ore`, `*` o cualquier forma que tome un nombre de ítem en otra parte                                                                                                      |
| `dimensions`          | una de las once | lista de `dim` o `dim=level`                 |                | Ids de dimensión o `namespace:name` de un archivo de dimensión del pack que exponen a cualquier jugador que esté en ellas                                                                                                                                                                                                                                 |
| `biomes`              | una de las once | lista de `biome` o `biome=level`             |                | Biomas que exponen a cualquier jugador que esté en ellos. `#` nombra un tipo de BiomeDictionary                                                                                                                                                                                                                                                           |
| `environments`        | una de las once | lista de `environment` o `environment=level` |                | Entornos que exponen a cualquier jugador de la dimensión mientras están activos, con el nombre que les da el archivo de la dimensión. `default` también cuenta. Sin nivel, es 1                                                                                                                                                                           |
| `structures`          | una de las once | lista de `structure` o `structure=level`     |                | Estructuras que exponen a un jugador dentro de ellas. Una estructura del pack cuenta dentro de `range` bloques                                                                                                                                                                                                                                            |
| `caveRegions`         | una de las once | lista de `region` o `region=level`           |                | Regiones de cuevas que exponen a un jugador que esté en ellas. Un nombre sin espacio de nombres usa el de este archivo                                                                                                                                                                                                                                    |
| `heights`             | una de las once | lista de `from:to=level`                     |                | Franjas de Y que exponen a un jugador que esté en ellas. Deja un lado vacío para no poner límite                                                                                                                                                                                                                                                          |
| `seasons`             | una de las once | lista de `season` o `season=level`           |                | Estaciones del ciclo de estaciones de una dimensión del pack que exponen a cualquier jugador mientras están vigentes, con el nombre que les da `seasons.order` de la dimensión. Sin nivel, es 1. Una dimensión sin estaciones nunca coincide                                                                                                              |
| `seasonDimension`     | no              | id de dimensión o `namespace:name`           | la del jugador | La dimensión cuyo ciclo de estaciones lee `seasons`. Déjalo fuera para leer la dimensión en la que está el jugador                                                                                                                                                                                                                                        |
| `levels`              | sí              | lista de niveles                             |                | La escala de gravedad, la primera entrada es el nivel 1. Un jugador recibe el nivel más alto que alcance cualquier fuente                                                                                                                                                                                                                                 |
| `immunity`            | no              | nombre de poción                             | ninguno        | Un efecto cuyo portador no queda expuesto en absoluto                                                                                                                                                                                                                                                                                                     |
| `immuneItems`         | no              | lista de nombres de ítem                     | ninguno        | Una entidad que lleve o sostenga cualquiera de estos ítems (ranuras de armadura, ambas manos y ranuras de Baubles) no queda expuesta en absoluto, como con `immunity`. Un nombre también puede ser `#ore` o `*`. Indique una pieza por cada parte del traje; basta con cualquier pieza. Un nombre de ítem desconocido se registra como error y se ignora. |
| `immuneTeams`         | no              | lista de nombres de equipo del scoreboard    | ninguno        | Los miembros de estos equipos (archivos de equipo del pack o `/scoreboard teams`) no quedan expuestos. Un nombre de equipo desconocido nunca coincide.                                                                                                                                                                                                    |
| `onClear`             | no              | id de función u objeto                       | ninguno        | Se ejecuta como el jugador cuando su nivel baja a 0, incluso al cambiar al modo creativo. Admite un id de función o la forma de objeto mostrada encima de esta tabla, ver Scripts en cualquier definición en el capítulo de Control.                                                                                                                      |
| `scanInterval`        | no              | ticks                                        | `20`           | Cada cuánto se comprueban el entorno y el inventario                                                                                                                                                                                                                                                                                                      |
| `range`               | no              | bloques                                      | `10`           | Hasta dónde llega la exposición de un bloque, en forma de esfera                                                                                                                                                                                                                                                                                          |
| `sourcesForNextLevel` | no              | entero                                       | `0`            | Esta cantidad de fuentes cercanas de un mismo nivel lo sube un nivel más. `0` lo desactiva                                                                                                                                                                                                                                                                |
| `skipsCreative`       | no              | booleano                                     | `true`         | `true`: los jugadores en creativo y en espectador se dejan en paz. `false`: también les afecta                                                                                                                                                                                                                                                            |

### Niveles

*exposiciones*

Cada nivel:

| Clave            | Obligatorio | Valor                  | Por defecto | Qué hace                                                                                                                                                                                                                             |
| ---------------- | ----------- | ---------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `effect`         | sí          | nombre de poción       |             | El efecto que marca el nivel en el jugador. Su presencia activa el daño, así que debería ser uno que el pack defina para esto                                                                                                        |
| `damage`         | no          | medios corazones       | `0`         | Daño infligido cada `damageInterval` ticks mientras se mantiene el nivel. Ignora la armadura                                                                                                                                         |
| `damageInterval` | no          | ticks                  | `160`       | Cada cuánto se aplica ese daño                                                                                                                                                                                                       |
| `effects`        | no          | lista de efectos       | ninguno     | Efectos adicionales aplicados a la vez, con la misma forma que usan los tipos de poción. Sin `duration`, siguen la ventana de escaneo                                                                                                |
| `onEnter`        | no          | id de función u objeto | ninguno     | Se ejecuta como el jugador cada vez que el nivel cambia a este nivel, al subir o al bajar. Admite un id de función o la forma de objeto mostrada bajo *exposiciones*, ver Scripts en cualquier definición en el capítulo de Control. |

La primera comprobación tras entrar un jugador no muestra tarjetas: un jugador encontrado en el nivel 0 se deja en paz, así que `onClear` no se ejecuta, y uno encontrado por encima de 0 ejecuta el `onEnter` de ese nivel.

La inmunidad tiene tres formas, y cualquiera de ellas deja al portador sin exposición: la poción `immunity`, uno de los `immuneItems` puestos o sostenidos, o la pertenencia a uno de los `immuneTeams`. Un cambio de nivel ejecuta el `onEnter` del nuevo nivel (un id de función o la forma de objeto), o `onClear` cuando el nivel baja a 0. Las funciones se ejecutan con nivel de permiso 2 y con @s como jugador, después de aplicar el efecto marcador del nivel. La primera comprobación tras entrar fija el nivel inicial sin ejecutar nada, así que un jugador que entra ya expuesto no ejecuta nada hasta que el nivel cambia, y un renacimiento mantiene el nivel. El mismo cambio también activa el disparador de carta `exposure_level`.

Los efectos del nivel duran un poco más allá del siguiente escaneo, así que al alejarse se agotan por sí solos. La muerte por daño de exposición lee su mensaje de `death.attack.rdpl.<file name>`, que aportan los archivos de lang del pack.

Una fuente que se cumple a los pies del jugador se comprueba en cada escaneo, así que termina en cuanto el jugador la abandona.

### Contagio y clima

*exposiciones*

Dos fuentes más, escritas en el mismo archivo. Los portadores y los afectados expuestos transmiten el peligro a los receptores que tienen alrededor, y la lluvia o la tormenta exponen a los jugadores sobre los que caen.

```json
{
  "carriers": [ "minecraft:zombie_villager=2" ],
  "contagious": true,
  "catchers": [ "minecraft:player", "minecraft:villager" ],
  "contagionRange": 4,
  "contagionChance": 0.1,
  "contagionDuration": 1200,
  "weather": [ "rain", "thunder=2" ],
  "weatherDimensions": [ "0" ],
  "levels": [ { "effect": "mypack:sickness_1", "damage": 1.0 }, { "effect": "mypack:sickness_2", "damage": 2.0, "damageInterval": 80 } ]
}
```

| Clave               | Obligatorio     | Valor                              | Por defecto           | Qué hace                                                                                                                                             |
| ------------------- | --------------- | ---------------------------------- | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `carriers`          | una de las once | lista de `entity` o `entity=level` |                       | Mobs, o `minecraft:player`, que siempre transmiten el peligro a ese nivel. Sin nivel, es 1                                                           |
| `contagious`        | no              | booleano                           | `false`               | `true`: cualquiera que esté expuesto transmite el peligro con el nivel que tenga. `false`: la exposición no lo transmite                             |
| `catchers`          | no              | lista de nombres de entidad        | `minecraft:player`    | Quién puede contagiarse. Un mob solo se contagia de portadores y afectados, nunca de bloques, ítems o clima                                          |
| `contagionRange`    | no              | bloques                            | `4`                   | Hasta dónde llega un portador o afectado, en forma de esfera                                                                                         |
| `contagionChance`   | no              | `0` a `1`                          | `0.1`                 | La probabilidad, en cada escaneo del portador o afectado, de que cada receptor al alcance se contagie                                                |
| `contagionDuration` | no              | ticks                              | `1200`                | Cuánto tiempo mantiene un peligro contagiado el nivel recibido. Volver a contagiarse reinicia el tiempo                                              |
| `weather`           | una de las once | lista de `kind` o `kind=level`     |                       | `rain` expone a un jugador sobre el que cae la lluvia: cielo abierto encima, en un bioma donde llueve. `thunder` cuenta durante una tormenta         |
| `weatherDimensions` | no              | lista de `dim`                     | todas las dimensiones | Ids de dimensión o `namespace:name` de un archivo de dimensión del pack donde el clima expone                                                        |
| `inDimensions`      | no              | lista de `dim`                     | todas las dimensiones | Ids de dimensión o `namespace:name` de un archivo de dimensión del paquete. Si se fija, el archivo muestra a los jugadores solo en estas dimensiones |

Un peligro contagiado cuenta como una fuente más en el escaneo, y gana el nivel más alto, como con cualquier otra, y `immunity` también protege contra él. Nada se propaga a menos que `contagionRange` y `contagionChance` estén por encima de `0` y el archivo nombre `carriers` o establezca `contagious`, y solo se examina a los mobs cuando algún archivo lo requiere.

---

[Contenido](../../HOWTO.md#español) · [← Anterior](05-creatures-and-hazards-1.md) · [Siguiente →](06-the-world-1.md)
