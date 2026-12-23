[Contenido](../../HOWTO.md#español) · [← Anterior](03-blocks-and-items-1.md) · [Siguiente →](04-crafting-loot-and-trade.md)

## Ítems

*bloques e ítems*

`<namespace>/items/*.json`

La ruta del archivo es el nombre de registro del ítem, así que `mypack/items/ruby.json` registra `mypack:ruby`. Las claves dentro de `variants` nombran los valores de metadatos de ese ítem, y el modelo de cada una va en `models/item/ruby/<key>.json`.

Todas las claves, mostradas a la vez. Un archivo real escribe solo las que necesita. Una clave marcada para un tipo solo la lee ese tipo.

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
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "rocket": "mypack:supply_rocket",
  "attackReach": 5.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": { "window": 40, "steps": [{ "damage": 1.0 }, { "damage": 1.5 }] },
  "fireSeconds": 10,
  "finisher": { "targets": ["minecraft:skeleton"], "health": 1.0, "damage": 150.0, "damageType": "fireworks", "push": { "horizontal": 2.0, "vertical": 4.0 } },
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" },
  "fallImmune": true,
  "explosionResistance": 0.1,
  "knockbackResistance": 0.6,
  "attractItems": { "radius": 6.0, "strength": 0.004 },
  "heldSound": "mypack:beam_hum",
  "onHit": [{ "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }],
  "unbreakable": false,
  "noBlockBreak": false,
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "bauble": "ring",
  "wornEffects": [{ "potion": "minecraft:night_vision", "amplifier": 0, "ambient": false, "showParticles": false }],
  "wornAttributes": [{ "attribute": "generic.maxHealth", "amount": 2.0, "operation": 0 }],
  "needs": { "advancement": "mypack:story/ruby", "team": "miners" },
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "meta": 0,
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "oreDict": ["foodRuby"],
      "potion": "minecraft:speed,600,1",
      "potions": [{ "potion": "minecraft:regeneration", "duration": 100, "amplifier": 0, "chance": 50 }]
    },
    "dried_ruby_apple": { "meta": 1, "healAmount": 3, "saturation": 0.4 }
  }
}
```

### Tipos de ítem

*ítems*

| Tipo                | Qué obtienes                                                                                                                                                     |
| ------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`             | Un ítem normal. Se usa cuando falta `type`                                                                                                                       |
| `food`              | Se come, con hambre y saturación                                                                                                                                 |
| `drink`             | Se bebe en lugar de comerse, y devuelve un recipiente vacío                                                                                                      |
| `tool`              | Pico, hacha, pala o espada a partir de un material                                                                                                               |
| `armor`             | Casco, peto, pantalones o botas a partir de un material                                                                                                          |
| `seed`              | Planta uno de tus cultivos                                                                                                                                       |
| `potion`            | Aplica los efectos de tu poción al usarse                                                                                                                        |
| `portway`           | Viaja a un pasaje: abre el menú de todas las paradas o va al pasaje al que está vinculado. Consulta [Pasajes](03-blocks-and-items-1.md#pasajes)                  |
| `potion_bottle`     | Contiene tus tipos de poción y los muestra en una pestaña creativa                                                                                               |
| `container_upgrade` | Convierte un contenedor colocado en uno mayor, conservando lo que tiene dentro. Consulta [Mejorar un contenedor](03-blocks-and-items-1.md#mejorar-un-contenedor) |
| `rocket`            | Coloca una de tus variantes de cohete de Galacticraft en una plataforma de lanzamiento                                                                           |
| `record`            | Un disco de música que suena en una jukebox. Sus claves `jukebox` se escriben más abajo                                                                          |
| `bow`               | Un arco con su propia durabilidad, ítem de reparación, daño de flecha, velocidad de flecha, tiempo de tensado y dispersión. Sus claves se describen más abajo    |

Un `potion_bottle` lista lo que puede contener con `potionTypes`, una matriz de nombres de tipos de poción como `["mypack:ruby_tonic"]`. Uno con una lista vacía no registra nada, y el registro lo indica.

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
| `splash`    | Un nombre de ítem, como otro `potion_bottle` o `minecraft:splash_potion`. La pólvora en el soporte de pociones convierte esta botella en él. Por defecto ninguno |
| `lingering` | Un nombre de ítem en el que el aliento de dragón convierte la forma `splash`, así que necesita `splash`. Por defecto ninguno                                     |

Un `rocket` nombra con `rocket` la variante de entidad que coloca. Necesita Galacticraft, y sin él o sin `rocket` no registra nada, y el registro lo indica. Consulta los cohetes de Galacticraft en las variantes de entidades.

Un `record` es un disco de música. Su objeto `jukebox` nombra la canción y cómo se comporta en una jukebox.

```json
{
  "type": "record",
  "jukebox": {
    "sound": "mypack:song_one",
    "ticks": 2400,
    "comparator": 7
  }
}
```

| Clave                | Obligatorio | Valor           | Por defecto                          | Qué hace                                                                                                                                                                                                                      |
| -------------------- | ----------- | --------------- | ------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `jukebox.sound`      | sí          | id de sonido    | ninguno                              | La canción que reproduce la jukebox. Sin ella se registra un error y el ítem no se registra                                                                                                                                   |
| `jukebox.ticks`      | no          | entero, 1 o más | la canción nunca termina por sí sola | La duración de la canción en ticks. 1.12.2 la ignora, ya que una jukebox de 1.12.2 nunca termina una canción                                                                                                                  |
| `jukebox.comparator` | no          | 0 a 15          | véase abajo                          | El nivel que lee un comparador de una jukebox que tiene el disco. Sin ponerlo, 1.12.2 mantiene el nivel de vanilla y 1.20.1 en adelante dan 1. Un valor fuera de 0 a 15 se registra en el log y se trata como si no estuviera |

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
| `repair`     | no          | id de ítem, o `#` y un nombre de mineral | ninguno          | Lo que lo repara en un yunque. Un nombre de mineral como `#gemRuby` admite cualquier ítem con ese nombre del diccionario de minerales                                     |
| `damage`     | no          | decimal, 0 o más                         | `1.0`            | Multiplica el daño base de la flecha. Poder se suma encima, como en vanilla                                                                                               |
| `velocity`   | no          | decimal, 0 o más                         | `1.0`            | Multiplica la velocidad de la flecha. Una flecha más rápida también golpea más fuerte, como en vanilla                                                                    |
| `drawTime`   | no          | decimal, 0.05 o más                      | `1.0`            | Escala los 20 ticks que tarda un tensado completo. `0.5` tensa en 10 ticks. La animación de tensado lo sigue, así que los valores `pull` del modelo siguen yendo de 0 a 1 |
| `inaccuracy` | no          | decimal, 0 o más                         | `1.0`            | Cuánto se desvían las flechas. `0` vuela recta                                                                                                                            |
| `ammo`       | no          | lista de ids de ítem                     | cualquier flecha | Solo estos ítems cargan el arco. Uno que no es un ítem de flecha dispara una flecha normal, y se recoge como flecha normal                                                |

Las claves de arco en un ítem de otro tipo se registran y se ignoran. El modelo es tuyo: dale las sustituciones habituales `pull` y `pulling`, como hace el modelo del arco de vanilla.

Un ítem simple con `locates` es una brújula localizadora. Un clic derecho busca el lugar más cercano con ese nombre y orienta el ítem hacia él, y quien lo sostiene se entera de dónde se detuvo la aguja. El nombre es una estructura de vanilla como `Village`, el id de un bioma como `minecraft:river` o un nombre registrado con `locateAs`. El ítem se apila de uno en uno, y `cooldown` fija cuánto tiempo rechaza otra búsqueda.

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "cooldown": 100,
  "variants": {
    "seeker": {
      "meta": 0,
      "maxSize": 1
    }
  }
}
```

El destino se guarda en la pila, así que el ítem sigue apuntando a él hasta el siguiente clic derecho, y gira en cualquier otra dimensión. La aguja la dibuja el modelo propio del ítem, que usa la misma anulación `angle` que la brújula de vanilla, con una entrada por fotograma:

`assets/mypack/models/item/seeker/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:items/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

Un ítem simple con `sleepingBag` es un saco de dormir. Con un clic derecho en la cara superior de un bloque sólido, de noche, quien lo sostiene se tumba en el bloque de encima. Exige las mismas condiciones que una cama: noche, una dimensión que permita dormir y ninguna criatura hostil a menos de ocho bloques. La noche se salta cuando todos los jugadores duermen, igual que con las camas. Al despertar no cambia el punto de reaparición, y el saco sigue en el inventario. `cooldown` evita que se pueda volver a usar enseguida.

### Claves de archivo de ítems

*ítems*

`<namespace>/items/*.json`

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
  ]
}
```

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.endereye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

Un nombre de `locates` que empieza por `#` es una etiqueta, para la que esta versión no tiene etiquetas de estructuras: el ítem se registra sin `locates` y el registro lo indica.

| Clave                 | Obligatorio       | Valor                                                        | Por defecto                   | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| --------------------- | ----------------- | ------------------------------------------------------------ | ----------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | sí                | objeto de nombre de variante a variante                      |                               | Una entrada por valor de metadatos. La clave da nombre a ese valor en el blockstate, la ruta del modelo y la clave de idioma. El nombre de registro sale de la propia ruta del archivo                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `type`                | no                | uno de los tipos anteriores                                  | `basic`                       | Qué tipo adopta el ítem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `creativeTab`         | no                | nombre de pestaña                                            | ninguno                       | La pestaña en la que aparece                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `material`            | tool, armor       | nombre de material                                           | ninguno                       | De cuál de tus materiales está hecho                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `toolClass`           | herramienta       | `pickaxe`, `axe`, `shovel`, `sword`, `hoe`                   | ninguno                       | Qué herramienta es. Una `hoe` es un azadón de vanilla hecho del material: labra como lo hace el azadón del juego, y `attackSpeed` no se le aplica                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `durability`          | arco              | entero, 0 o más                                              | `384`                         | Disparos antes de que se rompa un arco. Consulta [Tipos de ítem](#tipos-de-ítem)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `repair`              | arco              | id de ítem o nombre de mineral con `#`                       | ninguno                       | Lo que repara un arco. Consulta [Tipos de ítem](#tipos-de-ítem)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `damage`              | arco              | decimal                                                      | `1.0`                         | Multiplica el daño de una flecha. Consulta [Tipos de ítem](#tipos-de-ítem)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `velocity`            | arco              | decimal                                                      | `1.0`                         | Multiplica la velocidad de una flecha. Consulta [Tipos de ítem](#tipos-de-ítem)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `drawTime`            | arco              | decimal                                                      | `1.0`                         | Escala el tiempo de tensado completo. Consulta [Tipos de ítem](#tipos-de-ítem)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `inaccuracy`          | arco              | decimal                                                      | `1.0`                         | Cuánto se desvían las flechas. Consulta [Tipos de ítem](#tipos-de-ítem)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `ammo`                | arco              | lista de ids de ítem                                         | cualquier flecha              | Lo que carga el arco. Consulta [Tipos de ítem](#tipos-de-ítem)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `slot`                | armor             | `head`, `chest`, `legs`, `feet`                              | ninguno                       | Dónde se lleva puesto. También valen `helmet`, `chestplate`, `leggings` y `boots`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `eat`                 | food              | booleano                                                     | `false`                       | `true`: usa la animación de comer. `false`: no la usa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `alwaysEdible`        | food              | booleano                                                     | `false`                       | `true`: se puede comer con la barra de hambre llena. `false`: solo con hambre, como en vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `useDuration`         | drink, potion     | entero, ticks                                                | `32`                          | Para `drink` y `potion`: cuánto tarda en beberse, en ticks (20 ticks = 1 segundo). Los demás tipos lo ignoran                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `attackReach`         | no                | decimal, bloques                                             | `3.0`                         | Hasta dónde llega un golpe con el ítem en la mano principal. También vale al hacer clic derecho sobre criaturas. Véase [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `sweep`               | no                | objeto                                                       | ninguno                       | Hiere también a otras criaturas alrededor de un golpe con fuerza completa. Véase [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `combo`               | no                | objeto                                                       | ninguno                       | Los golpes con no más de `window` ticks entre sí recorren `steps`. Véase [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `fireSeconds`         | no                | entero, 0 o más                                              | `0`                           | Un golpe que acierta prende fuego al objetivo durante esta cantidad de segundos. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `fireSkips`           | no                | lista de ids o tipos de entidad                              | ninguno                       | Mobs a los que un golpe que acierta nunca prende fuego, como los que ya maneja `finisher`. Consulta [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `finisher`            | no                | objeto                                                       | ninguno                       | Un golpe de remate contra los mobs listados, dado tras el golpe al final del tick. Ver [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `chargeLeap`          | no                | objeto                                                       | ninguno                       | Mantén el uso y suelta para lanzar al jugador. Consulta [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `landingSlam`         | no                | objeto                                                       | ninguno                       | Aterrizar tras suficiente tiempo en el aire hace daño y afecta a todo lo cercano. Consulta [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `fallImmune`          | no                | booleano                                                     | `false`                       | Solo armadura. `true` en una pieza `feet`: quien la lleva no recibe daño por caída. Otra ranura u otro tipo registra un error y la clave se ignora                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `explosionResistance` | no                | decimal, 0 a 1                                               | `0`                           | Solo armadura. La parte del daño de explosión que se quita; `0.1` es el diez por ciento. Se suma en las piezas puestas y se limita a `1`. Se quita antes de que cuenten los puntos de armadura                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `knockbackResistance` | no                | decimal, 0 a 1                                               | `0`                           | Solo armadura. Resistencia al retroceso que se suma mientras la pieza va puesta en su propia ranura; `0.6` es el sesenta por ciento, y `1` lo anula por completo. Se suma a la resistencia genérica al retroceso de quien la lleva y desaparece al quitarse la pieza                                                                                                                                                                                                                                                                                                                                                   |
| `attractItems`        | no                | objeto                                                       | ninguno                       | Atrae hacia quien lo lleva los ítems tirados en cada tick: en una armadura mientras se lleva, en cualquier otro ítem mientras está en la mano principal. Véase abajo                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `heldSound`           | no                | nombre de sonido                                             | ninguno                       | Un sonido que suena en bucle para el jugador que lleva el ítem en cualquiera de las manos, como el zumbido de una espada láser, y se detiene en cuanto se cambia o se guarda. Solo lo oye quien lo lleva, a todo volumen y sin dirección. El sonido no necesita más entrada en `sounds.json` que la que nombra el archivo                                                                                                                                                                                                                                                                                              |
| `onHit`               | no                | lista de objetos                                             | ninguno                       | Cada entrada aplica un efecto de poción y/o daño de área cuando un golpe acierta. Consulta [Armas](#armas)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `unbreakable`         | no                | `true` o `false`                                             | `false`                       | El ítem no se desgasta y no muestra barra de daño                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `noBlockBreak`        | no                | `true` o `false`                                             | `false`                       | Un golpe con el ítem en la mano principal no rompe ningún bloque, como hace una espada creativa                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `attackSpeed`         | no                | decimal                                                      | según la clase de herramienta | Para `tool`, el atributo de velocidad de ataque, como el `-2.4` de una espada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `cooldown`            | no                | entero, ticks                                                | `0`                           | Para `food`, `drink` y `potion`, cuánto tiempo rechaza el ítem volver a usarse tras consumirse, y `runs` y `script` se ejecutan una vez consumido; para un ítem que `rolls`, cuánto tiempo pasa entre tiradas; para un ítem que `runs`, cuánto tiempo pasa hasta el siguiente clic derecho, que se muestra como el barrido de enfriamiento de vanilla                                                                                                                                                                                                                                                                  |
| `container`           | food, drink       | nombre de ítem                                               | ninguno                       | Lo que queda atrás, como una botella o un cuenco, que se devuelve cuando se consume el último ítem de una pila                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `crop`                | seed              | nombre de bloque                                             | ninguno                       | El cultivo que planta                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `soil`                | seed              | nombre de bloque                                             | `minecraft:farmland`          | Sobre qué se puede plantar                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `portway`             | portway           | objeto                                                       | ninguno                       | Los ajustes de un ítem de viaje: las [claves de pasaje](03-blocks-and-items-1.md#pasajes) que valen para un viaje, más `consume` y `bind`. Consulta [Ítems de viaje](03-blocks-and-items-1.md#ítems-de-viaje)                                                                                                                                                                                                                                                                                                                                                                                                          |
| `upgrade`             | container_upgrade | objeto                                                       | ninguno                       | Los ajustes de un ítem de mejora de contenedores: `paths`, `consume` y `unopenedLoot`. Consulta [Mejorar un contenedor](03-blocks-and-items-1.md#mejorar-un-contenedor)                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `rocket`              | rocket            | `namespace:name`                                             | ninguno                       | La variante de entidad que coloca                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `rolls`               | no                | `coin`, `d6`, `2d6+1`, un dado o un mazo                     | ninguno                       | En un ítem simple, un clic derecho tira como lo haría `/rdplserver game` y se lo dice a la audiencia por defecto del pack. Consulta [Dados y mazos](08-game-modes.md#dados-y-mazos)                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `rollStore`           | no                | nombre de un objetivo                                        | ninguno                       | Para un objeto con `rolls`, el objetivo del marcador que recibe el total de la tirada como puntuación de quien lo sostiene cada vez que se usa. Si el objetivo no existe, la tirada se rechaza con una línea de chat                                                                                                                                                                                                                                                                                                                                                                                                   |
| `bauble`              | no                | `amulet`, `ring`, `belt`, `trinket`, `head`, `body`, `charm` | ninguno                       | La ranura de Baubles en la que se puede llevar puesto el ítem, para cualquier tipo de ítem. Se ignora si Baubles no está instalado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `wornEffects`         | no                | lista de efectos                                             | ninguno                       | Efectos de poción mantenidos en quien lo lleva mientras el ítem está en su ranura de Baubles, como `potion`, `amplifier`, `ambient` y `showParticles`                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `wornAttributes`      | no                | lista de cambios de atributos                                | ninguno                       | Cambios de atributos mantenidos en quien lo lleva mientras el ítem está en su ranura de Baubles, como `attribute`, `amount` y `operation`                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `locates`             | no                | `Village`, `minecraft:river`                                 | ninguno                       | En un ítem simple, un clic derecho busca el lugar más cercano con ese nombre y orienta el ítem hacia él, como una brújula. El nombre es una estructura o un bioma de vanilla, o uno registrado con `locateAs`. El ítem se apila de uno en uno. Consulta el párrafo de la brújula localizadora, más arriba                                                                                                                                                                                                                                                                                                              |
| `locatesEye`          | no                | booleano                                                     | `false`                       | `true`: en un ítem que `locates`, un clic derecho que encuentra el lugar también lanza un ojo de ender desde quien lo sostiene hacia él, volando como un ojo de ender de vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `locatesSound`        | no                | ID de evento de sonido                                       | ninguno                       | En un ítem que `locates`, un sonido que se reproduce a quien lo sostiene en cada clic derecho, como `minecraft:entity.endereye.launch`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `locatesRange`        | no                | entero, bloques                                              | `0`                           | En un ítem que `locates`, a qué distancia puede estar el lugar, medida en horizontal desde quien lo sostiene. Un lugar más lejos cuenta como no encontrado. `0` no pone límite                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `passesTurn`          | no                | booleano                                                     | `false`                       | `true`: en un ítem simple, un clic derecho pasa el turno de quien lo sostiene, como hace `/rdplserver game pass`. `false`: no lo hace. Consulta [Turnos](08-game-modes.md#turnos)                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `sleepingBag`         | no                | booleano                                                     | `false`                       | `true`: en un ítem simple, un clic derecho sobre la cara superior de un bloque tumba a quien lo sostiene para dormir, saltando la noche como lo hace una cama. Nunca fija el punto de reaparición y no se gasta. Solo funciona donde se puede dormir. Se ignora con `locates`, `rolls` o `passesTurn`. `false`: un clic derecho no tumba a quien lo sostiene                                                                                                                                                                                                                                                           |
| `firework`            | no                | objeto                                                       | ninguno                       | Un clic derecho lanza o hace estallar un fuego artificial, con cualquier tipo de ítem. Consulta [Fuegos artificiales](#fuegos-artificiales)                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `runs`                | no                | id de función                                                | ninguno                       | Un clic derecho, en el aire o sobre un bloque, ejecuta la función como y en la posición de quien lo sostiene, en el servidor. Funciona en ítems simples, y se ejecuta después del uso fijo de `rolls`, `locates`, `passesTurn` o `sleepingBag` cuando el ítem lo tiene; los ítems de herramienta, armadura y contenedor conservan su propio clic derecho. Un ítem de comida, bebida o poción la ejecuta una vez consumido, y un script que devuelve `"cancel"` omite el enfriamiento. Una función que ningún pack aporta se registra en el log y no se ejecuta nada. Sin ella, un clic derecho hace lo que hacía antes |
| `script`              | no                | texto                                                        | ninguno                       | Un script que se ejecuta al hacer clic derecho, ver [Scripts](09-control-1.md#scripts). Puede ponerse junto con `runs`. Un script cuyo resultado es `"cancel"` omite el enfriamiento del ítem                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `needs`               | no                | objeto                                                       | ninguno                       | Lo que un jugador debe cumplir para usar el ítem en absoluto. Un jugador que no lo cumple no puede hacer clic derecho ni golpear con el ítem, y se le indica que aún no puede usarlo. Las claves son `advancement` y las claves de estado del `unlock` de una puerta: `team`, `notTeam`, `anyTeam`, `tag`, `objective` con `scoreAtLeast`, y `scoreOf`. Véase el ejemplo de arriba                                                                                                                                                                                                                                     |
| `scriptFile`          | no                | ruta                                                         | ninguno                       | Lo mismo, como una ruta bajo `scripts/` que termina en `.js`, ver [Scripts](09-control-1.md#scripts)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `requires`            | no                | lista de ids de mods o espacios de nombres de packs          | ninguno                       | El archivo se omite a menos que estén presentes todos                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `weight`              | no                | número desde 0                                               | ninguno                       | Peso llevado de uno de estos ítems (en un bloque, el de su ítem), en la unidad de los archivos de pesos. Gana a cada entrada de los archivos de pesos. Consulta [Pesos de ítems](04-crafting-loot-and-trade.md#pesos-de-ítems)                                                                                                                                                                                                                                                                                                                                                                                         |
| `fireResistant`       | no                | booleano                                                     | `false`                       | `true`: el ítem soltado no arde en fuego ni en lava                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `rarity`              | no                | `common`, `uncommon`, `rare`, `epic` o un color de chat      | `common`                      | Fija la rareza del ítem, que colorea su nombre. Un color como `gold` o `dark_purple` también vale. Gana al `rarity` propio de cada variante. Un nombre desconocido registra un error y el ítem pasa a `common`                                                                                                                                                                                                                                                                                                                                                                                                         |
| `rarityWhen`          | no                | lista de objetos                                             | ninguna                       | Una rareza que depende de la pila. Cada entrada tiene un `rarity`, escrito como arriba, y `nbt` (SNBT que deben contener los datos de la pila), `damage` (los metadatos de la pila), o ambos. La primera entrada que coincide gana a `rarity`                                                                                                                                                                                                                                                                                                                                                                          |
| `glint`               | no                | booleano                                                     | sin cambios                   | `true`: el ítem muestra siempre el brillo de encantamiento. `false`: nunca lo muestra, aunque esté encantado                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `enchantability`      | no                | entero, 0 o más                                              | sin cambios                   | Qué buenos son los encantamientos que una mesa da al ítem, en cualquier tipo de ítem. El oro es 22                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `full3d`              | no                | booleano                                                     | sin cambios                   | `true`: se sostiene como una herramienta o una espada. `false`: se sostiene como un ítem normal                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `attributes`          | no                | objeto                                                       | ninguno                       | Modificadores de atributo que se suman a los del ítem, como `{"generic.attackDamage": 4}`. La forma larga, `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}`, fija además la `operation` (de `0` a `2`) y la ranura, `slot`: `mainhand`, `offhand`, `feet`, `legs`, `chest` o `head`. Sin ranura se usa la ranura natural del ítem: la de armadura en una armadura, la mano secundaria en un escudo y la mano principal en los demás. Los modificadores se suman a los del ítem, así que una espada de hierro con `+4` de daño de ataque muestra `1 + 5 + 4 = 10`                                  |
| `repair`              | no                | `false`, o un id de ítem, `ns:id:meta`, `#ore` o `*`         | ninguno                       | `false` rechaza la reparación en el yunque, aunque dos del mismo ítem siguen combinándose. Una cadena es el material que repara el ítem, al coste de vanilla. `true` o una cadena vacía registra un error y deja la reparación como está. El `repair` propio del ítem gana a cualquier regla del archivo de yunques y funciona aunque el interruptor de yunques esté apagado. En un `bow` una cadena sigue siendo el material de reparación propio del arco, como antes                                                                                                                                                |

`attractItems` admite `radius`, en bloques (`4.0`, de 0.5 a 32), y `strength`, con qué fuerza empuja cada tick un ítem hacia ti, en bloques por tick al cuadrado (`0.004`, de 0.0001 a 0.2; la gravedad es 0.04). Los ítems que todavía no se pueden recoger se dejan en paz. Dos piezas con `attractItems` tiran cada una, así que se suman. Una clave con un valor fuera de su rango registra un error y usa el valor por defecto.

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
    "detonate": "mypack:popcorn_burst",
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework.blast" },
      { "texture": "mypack:particle/popcorn", "count": 20, "pattern": "sphere" },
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

| Clave              | Obligatoria | Valor                                                   | Por defecto                     | Qué hace                                                                 |
| ------------------ | ----------- | ------------------------------------------------------- | ------------------------------- | ------------------------------------------------------------------------ |
| `shape`            | no          | `small_ball`, `large_ball`, `star`, `creeper` o `burst` | `small_ball`                    | La forma de vanilla de ese estallido                                     |
| `colors`, `fade`   | no          | lista de colores hexadecimales                          | `colors` blanco, `fade` ninguno | Los colores y los colores a los que se funden, como tintes de vanilla    |
| `trail`, `twinkle` | no          | booleano                                                | `false`                         | `true`: el rastro y el parpadeo de vanilla. `false`: no se añade ninguno |

**Claves de una entrada de `burst`**

| Clave      | Obligatoria           | Valor                                   | Por defecto                                                | Qué hace                                                                                                                                                                                                                                                                        |
| ---------- | --------------------- | --------------------------------------- | ---------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `particle` | sin `texture`         | nombre de ítem                          | ninguno                                                    | El ítem cuyo icono muestran las partículas. Obligatorio salvo que `texture` esté definido; si no, la entrada se omite con un error en el registro                                                                                                                               |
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
  "result": { "item": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "item": "mypack:popcorn_star" },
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

| Clave       | Obligatorio | Valor                                    | Por defecto                         | Qué hace                                                                                                                                                  |
| ----------- | ----------- | ---------------------------------------- | ----------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | sí          | `resourcedatapackloader:firework_rocket` | ninguno                             | El tipo de receta                                                                                                                                         |
| `result`    | no          | objeto de ítem con `item` y `count`      | `minecraft:fireworks`, cantidad `3` | El cohete fabricado                                                                                                                                       |
| `paper`     | no          | objeto de ítem                           | `minecraft:paper`                   | El único papel que admite la rejilla                                                                                                                      |
| `powder`    | no          | objeto de ítem                           | `minecraft:gunpowder`               | El vuelo: el número de pólvora en la rejilla, de `1` a `maxPowder`                                                                                        |
| `star`      | no          | objeto de ítem                           | `minecraft:firework_charge`         | Cada estrella de la rejilla añade su explosión de vanilla, a partir de su `Explosion`. Una estrella sin ella no añade nada. Cualquier número de estrellas |
| `maxPowder` | no          | entero `1` a `3`                         | `3`                                 | La mayor cantidad de pólvora que admite la rejilla                                                                                                        |

**Claves de una receta de estrella de fuegos artificiales**

| Clave                 | Obligatorio | Valor                                                   | Por defecto                                                                        | Qué hace                                                                                                                                                                             |
| --------------------- | ----------- | ------------------------------------------------------- | ---------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`                | sí          | `resourcedatapackloader:firework_star`                  | ninguno                                                                            | El tipo de receta                                                                                                                                                                    |
| `result`              | no          | objeto de ítem con `item` y `count`                     | `minecraft:firework_charge`, cantidad `1`                                          | La estrella fabricada                                                                                                                                                                |
| `powder`              | no          | objeto de ítem                                          | `minecraft:gunpowder`                                                              | Exactamente una en la rejilla crea una estrella nueva. Sin ninguna, la rejilla desvanece una estrella del ítem resultado: sus tintes se convierten en los colores de desvanecimiento |
| `shapes`              | no          | lista de objetos con `ingredient` y `shape`             | carga de fuego `large_ball`, pepita de oro `star`, cabeza `creeper`, pluma `burst` | Las formas. Una lista `shapes` definida sustituye a la lista de vanilla. Como máximo un ítem de forma en la rejilla                                                                  |
| `shapes[].ingredient` | sí          | objeto de ítem                                          | ninguno                                                                            | El ítem que da la forma                                                                                                                                                              |
| `shapes[].shape`      | sí          | `small_ball`, `large_ball`, `star`, `creeper` o `burst` | ninguno                                                                            | La forma de vanilla que da                                                                                                                                                           |
| `flicker`             | no          | objeto de ítem                                          | `minecraft:glowstone_dust`                                                         | Añade el destello de vanilla. Como máximo uno en la rejilla                                                                                                                          |
| `trail`               | no          | objeto de ítem                                          | `minecraft:diamond`                                                                | Añade la estela de vanilla. Como máximo una en la rejilla                                                                                                                            |

Los tintes de la rejilla dan los colores, como en vanilla. Un ítem de estrella de pack muestra la misma descripción de colores y forma que una estrella de vanilla. Un ingrediente que coincide con dos claves, como una pólvora que también es una estrella, coincide con la primera clave que se comprueba, así que los ingredientes de pólvora y estrella que se solapan no están soportados.

**El disparador es un clic derecho.** Lanzar y golpear no son disparadores, ya que ninguna clave de ítem los modela. `cooldown` es la clave de ítem habitual y se aplica tras un lanzamiento. Un cohete con `explosions` hiere a las criaturas cercanas igual que un cohete de vanilla, y con una lista vacía no hace daño. El impulso de la elytra no está cubierto.

### Ítems derivados

*ítems*

`<namespace>/items/*.json`

Un ítem derivado es un ítem propio y real que funciona con el comportamiento de otro ítem. Nombra la base con `item`, igual que una variante de entidad nombra su `entity`, y el archivo recibe una copia de la clase y los campos de ese ítem bajo su propio nombre de registro. El ítem base no cambia. Desde ahí cambias campos con `set`, haces que los métodos devuelvan valores fijos con `returns` y añades el ítem a una colección del mod con `addTo`. Un ítem de bloque como base se registra en el log y se omite: copia su bloque con un bloque derivado, más abajo. El ítem toma su modelo de `assets/<ns>/models/item/<name>.json`, como cualquier otro ítem.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "set": {
    "maxDamage": 2000,
    "efficiency": 9.0,
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true,
    "getRarity": "EPIC"
  }
}
```

| Clave         | Obligatorio | Valor                                     | Por defecto | Qué hace                                                                                                                                           |
| ------------- | ----------- | ----------------------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | sí          | `<mod>:<item>`                            |             | El ítem a copiar. Debe estar registrado cuando se carga el ítem derivado, así que usa `requires` para un mod que lo proporcione                    |
| `set`         | no          | objeto de ruta de campo con punto a valor | ninguno     | Escribe campos de la copia. Ver `set` más abajo                                                                                                    |
| `returns`     | no          | objeto de nombre de método a constante    | ninguno     | Hace que los métodos de la copia devuelvan una constante. Ver `returns` más abajo                                                                  |
| `calls`       | no          | objeto de nombre de método a script       | ninguno     | Ejecuta un script cuando el juego llama a un método. Ver `calls` más abajo                                                                         |
| `addTo`       | no          | `<fully.qualified.Class>.<member>`        | ninguno     | Añade el nuevo ítem a un campo estático de colección de otra clase. Ver `addTo` más abajo                                                          |
| `name`        | no          | texto                                     | ninguno     | El nombre visible, como en las variantes de entidad. Una entrada `returns` para `getItemStackDisplayName` tiene prioridad sobre él, y el log avisa |
| `creativeTab` | no          | nombre de pestaña                         | ninguno     | La pestaña en la que aparece                                                                                                                       |
| `requires`    | no          | array de ids de mod                       | ninguno     | Omite el ítem cuando un mod de la lista no está cargado                                                                                            |
| `inherits`    | no          | el archivo del ítem padre                 | ninguno     | Toma las claves del padre. El `set` de un hijo reemplaza por completo el del padre, no se combina                                                  |

Estas claves mantienen su significado habitual en un ítem derivado: `bauble`, `wornEffects`, `wornAttributes`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile` y `needs`. Un ítem derivado con `cooldown`, `firework`, `runs`, `script`, `scriptFile` o `needs` las ejecuta con un clic derecho, en el aire o sobre un bloque, tras el uso propio del ítem base, y un script que devuelve `"cancel"` omite el enfriamiento.

Estas claves no hacen nada en un ítem derivado, porque pertenecen a una clase de ítem de RDPL que la copia no tiene. Cada una que esté presente se registra una vez y se ignora: `type`, `variants`, `rolls`, `rollStore`, `locates`, `sleepingBag`, `container`, `containerItem`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `rocket` y `passesTurn`. Su efecto, cuando lo hay, ya está en el ítem base, o lo escribes con `set` y `returns`.

#### Nombrar campos y métodos

Los campos y métodos se escriben con los nombres vanilla legibles, no con los ofuscados: `maxDamage`, `efficiency`, `getRarity`. El nombre se busca primero en la clase del ítem base, luego en cada superclase por encima, y se usa la primera coincidencia.

Un método que existe con varias listas de parámetros debe nombrarse con sus tipos de parámetro entre paréntesis, usando nombres simples de clase y sin espacios: `getItemStackDisplayName(ItemStack)`, o `name(type,type)` para dos parámetros. Basta con un nombre simple cuando solo un método lo tiene. Si el nombre es ambiguo, el log lista las opciones. Un nombre que no coincide con nada se registra y esa entrada se omite.

#### `set`

`set` es un objeto de rutas de campo con punto a valores. `"maxDamage": 2000` escribe el campo `maxDamage` de la copia. `"toolMaterial.enchantability": 30` entra en el objeto que guarda `toolMaterial` y escribe allí. Los campos estáticos nunca se escriben, porque todos los ítems compartirían el cambio.

| Valor JSON           | Tipo de campo                                          | Notas                                                                                           |
| -------------------- | ------------------------------------------------------ | ----------------------------------------------------------------------------------------------- |
| número               | `int`, `long`, `short`, `byte`, `float`, `double`      | Solo números enteros para los tipos enteros, y el valor debe caber en el tipo                   |
| `true`, `false`      | `boolean`                                              |                                                                                                 |
| cadena               | `String`, `char`                                       | Un `char` toma una cadena de un solo carácter                                                   |
| cadena               | un enum                                                | Un nombre de constante, en mayúsculas o minúsculas                                              |
| cadena               | `ResourceLocation`                                     | `mod:name`                                                                                      |
| cadena               | `ItemStack`                                            | Una pila escrita como lo hacen los archivos del pack en otros lugares. No puede quedar vacía    |
| cadena               | una entrada de registro como `Item`, `Block`, `Potion` | El nombre de registro. Debe estar registrado                                                    |
| array                | un array, o una `List`, `Set` o `Collection`           | Cada elemento sigue esta tabla. Un campo de colección se reemplaza por completo, nunca se añade |
| objeto               | cualquier otro objeto                                  | Un objeto anidado, ver más abajo                                                                |
| cadena `<ns>:<item>` | cualquier otro objeto                                  | Reutiliza el objeto que ese ítem derivado construyó en la misma ruta, ver más abajo             |

**Objetos anidados.** Un objeto JSON bajo `set` tiene las mismas tres claves que el archivo: `set`, `returns` y `addTo`. Cambia una copia del objeto que guarda el campo, así que el ítem base y todo lo que comparte ese objeto conservan el original. Es copia al escribir: solo se copian los objetos a lo largo de una ruta que escribes, y cualquier otro campo sigue apuntando al mismo objeto que la base.

Un material de herramienta o de armadura se copia como una nueva constante de enum, conservando el ítem de reparación. Cualquier otro enum como objeto anidado se rechaza, igual que un objeto de un paquete `java.`. Los arrays y las colecciones no se recorren: una ruta no puede pasar por ellos, y un campo de colección se reemplaza por completo desde un array JSON.

Una cadena `"<ns>:<item>"` en lugar de un objeto reutiliza el objeto de ese ítem derivado en la misma ruta. Dos ítems derivados pueden compartir así un material, y el que se nombra se construye primero.

**Lo que ya copiaron los constructores.** `ItemTool`, `ItemSword` e `ItemArmor` leen su material una vez en el constructor y guardan los valores en sus propios campos. Cambiar el material anidado no cambia esos. Ponlos en el ítem: `maxDamage`, `efficiency`, `attackDamage`, `damageReduceAmount`, `toughness`, y el nivel de cosecha dentro de `toolClasses`. Un material anidado solo cambia lo que se lee de él después: la encantabilidad, el ítem de reparación y el nombre del material de herramienta.

#### `returns`

`returns` es un objeto de nombre de método a la constante que el método devuelve ahora. La copia sobrescribe el método y devuelve ese valor. Los números, booleanos y cadenas se escriben directamente. Un enum toma el nombre de su constante, y una pila de ítems o una entrada de registro toma su nombre como cadena; se buscan después de que todos los ítems se hayan registrado, así que pueden nombrar un ítem que se carga más tarde. Un nombre que sigue sin registrarse al final se registra en el log y el comportamiento base se mantiene.

Un método se rechaza, y la entrada se omite, cuando es estático, final, privado, de paquete fuera del paquete de la base, o no tiene valor de retorno. Una constante del tipo equivocado también se rechaza. Un objeto anidado bajo `returns` funciona solo con métodos sin argumentos: es una copia de lo que devuelve el método, ajustada como un objeto `set` anidado, y la copia es lo que el método devuelve.

#### `calls`

`calls` ejecuta un script cuando el juego llama a un método, en lugar de devolver una constante. Las claves nombran métodos igual que `returns`, con los tipos de parámetro cuando el nombre está sobrecargado. Cada valor es un script escrito como cualquier otro script de RDPL: `script` para código en línea o `scriptFile` para un archivo bajo `scripts/`.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "onItemRightClick": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,IBlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| Nombre | Lo que recibe el script                                                                                                                           |
| ------ | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | El propio ítem                                                                                                                                    |
| `args` | Un array de JavaScript con los argumentos del método, en orden                                                                                    |
| `rdpl` | La API de scripts. Su mundo es el que aparezca entre los argumentos o, si no hay ninguno, el Overworld; su jugador es el que aparezca entre ellos |

El valor final del script pasa a ser el resultado del método, convertido a su tipo de retorno: un número para un tipo numérico, `true` o `false` para un booleano, un objeto de la clase correcta, o una cadena para una pila de ítems, un enum o una entrada de registro, igual que las lee `returns`. Un script que termina sin valor (`undefined`), falla o devuelve un valor del tipo equivocado deja que el método base se ejecute, y el log lo dice una vez por método. Aquí se admite un método sin valor de retorno: el script se ejecuta en su lugar, y el método base solo se ejecuta si el script falla.

El script se ejecuta solo en el servidor lógico. Cuando un método se llama en un cliente, se ejecuta el método base. Un método se rechaza, y la entrada se omite, cuando es estático, final, privado, o de paquete privado fuera del paquete de la base. Cuando un método está nombrado en `returns` y en `calls`, gana `calls` y el log lo dice.

#### `addTo`

`addTo` es `<fully.qualified.Class>.<member>`. El miembro es un campo `Collection` estático, o un getter estático sin argumentos escrito con los paréntesis vacíos, como `com.example.Registry.items()`. Cuando todo está registrado, el nuevo ítem se añade a esa colección si aún no está, y solo si el tipo de elemento de la colección acepta el ítem. Úsalo para un mod que lleva su propia lista de ítems, de modo que la copia se trate como el original.

#### Lo que una copia no obtiene

Una copia es un objeto aparte con los campos de la base copiados, así que lo siguiente no se traslada:

- Comprobaciones de identidad como `== ModItems.X`, y comparaciones con `getClass`. El código que prueba el ítem base no reconoce la copia.
- Registros ligados al ítem base: su modelo, su manejador de color, sus entradas del diccionario de minerales, sus subtipos de JEI y sus recetas. Dale a la copia los suyos.
- Efectos secundarios del constructor, como un registro que hizo el constructor de la base.
- Campos que no se nombran en `set`. Los mutables siguen compartidos con la base, así que una lista o mapa en uno es la misma lista o mapa en el otro.

Una base con subtipos los conserva, con un modelo en metadatos 0. Pon `"hasSubtypes": false` en `set` si la copia es un ítem único.

#### Orden y requires

Un ítem derivado cuya base es otro ítem derivado, o que reutiliza el objeto de otro, se construye después de él. Si los ítems derivados dependen unos de otros en un bucle, todos se registran en el log y se omiten. Un ítem derivado cuyo `requires` no se cumple se salta, así que una base de otro mod necesita el mismo `requires`. Un nombre de ítem que ya está registrado se salta.

Tres cosas dejan fuera el ítem entero: falta la base, la base es un ítem de bloque (para eso usa un bloque derivado), o la clase base es final. También se omite una clase cargada por un cargador de clases que no puede ver RDPL.

#### Ejemplo: un ítem de mod que guarda sus estadísticas en campos

Algunos mods guardan los números de un ítem en campos sueltos, o en un material que el ítem lleva. Un ítem derivado copia el ítem con esos campos, así que una variante no necesita código. Copia el ítem y usa `set` para dar valor a los campos que quieras. Los nombres de abajo son un ejemplo: `othermod`, `power_blade` y los nombres de los campos sustituyen a los de un mod real.

`data/mypack/items/power_blade_plus.json`

```json
{
  "item": "othermod:power_blade",
  "requires": ["othermod"],
  "name": "Power Blade+",
  "set": {
    "maxDamage": 3000,
    "attackDamage": 9.0,
    "toolMaterial": "DIAMOND",
    "repairStack": "othermod:steel_ingot:0"
  }
}
```

| Entrada        | Qué cambia                                                                                                  |
| -------------- | ----------------------------------------------------------------------------------------------------------- |
| `maxDamage`    | Un campo de número entero                                                                                   |
| `attackDamage` | Un campo decimal                                                                                            |
| `toolMaterial` | Un campo que guarda un material de herramienta. Es un enum, así que la cadena es el nombre de una constante |
| `repairStack`  | Un campo `ItemStack`, escrito como `mod:item` o `mod:item:meta`                                             |

La base conserva sus propios números. Pon el icono de la copia en `assets/mypack/textures/items/power_blade_plus.png` y su modelo en `assets/mypack/models/item/power_blade_plus.json`. Una copia no hereda ninguna receta ni entrada del diccionario de minerales de la base, así que dale las suyas.

#### Bloques derivados

`<namespace>/blocks/*.json`

Un bloque derivado es un bloque propio y real que funciona con el comportamiento de otro bloque. Funciona como un ítem derivado, con `block` en lugar de `item`: el archivo recibe una copia de la clase y los campos del bloque base bajo su propio nombre de registro, y el bloque base no cambia. Un archivo en `blocks/` con una clave `block` se lee como bloque derivado. El bloque se dibuja con el blockstate y los modelos del bloque base, y el ítem de un bloque derivado es una copia del ítem de bloque base bajo el mismo nombre de registro, que muestra el modelo del ítem base. Una base sin ítem da un bloque derivado sin ítem.

```json
{
  "block": "minecraft:stone",
  "name": "Hard Stone",
  "set": { "blockHardness": 12.0, "blockResistance": 60.0, "lightValue": 4 }
}
```

| Clave         | Obligatorio | Valor                                     | Por defecto | Qué hace                                                                                                                            |
| ------------- | ----------- | ----------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | sí          | `<mod>:<block>`                           |             | El bloque a copiar. Debe estar registrado cuando se carga el bloque derivado, así que usa `requires` para un mod que lo proporcione |
| `set`         | no          | objeto de ruta de campo con punto a valor | ninguno     | Escribe campos de la copia, igual que `set` en un ítem derivado                                                                     |
| `returns`     | no          | objeto de nombre de método a constante    | ninguno     | Hace que los métodos de la copia devuelvan una constante, igual que `returns` en un ítem derivado                                   |
| `calls`       | no          | objeto de nombre de método a script       | ninguno     | Ejecuta un script cuando el juego llama a un método de la copia, igual que `calls` en un ítem derivado                              |
| `addTo`       | no          | `<fully.qualified.Class>.<member>`        | ninguno     | Añade el nuevo bloque a un campo estático de colección de otra clase, igual que `addTo` en un ítem derivado                         |
| `name`        | no          | texto                                     | ninguno     | El nombre visible. Una entrada `returns` para `getLocalizedName()` tiene prioridad sobre él                                         |
| `creativeTab` | no          | nombre de pestaña                         | ninguno     | La pestaña en la que aparece                                                                                                        |
| `requires`    | no          | array de ids de mod                       | ninguno     | Omite el bloque cuando un mod de la lista no está cargado                                                                           |
| `inherits`    | no          | el archivo del bloque padre               | ninguno     | Toma las claves del padre. El `set` de un hijo reemplaza por completo el del padre, no se combina                                   |

Los nombres de campos y métodos, los objetos anidados y las reglas de lo que una copia no obtiene son los de un ítem derivado arriba. Un nombre de bloque que ya está registrado se omite. Un bloque derivado no necesita archivos de modelo propios, y una receta o una entrada del diccionario de minerales del bloque base no se copia.

Una copia de un bloque `container` o de detector de un pack se comporta como su base, pero los enlaces de contenedor no se trasladan: se quedan con la base. Una copia de detector dispara el nombre de detector de la base. El registro avisa de ambas cosas.

`calls` en un bloque derivado nombra métodos de la clase del bloque por sus nombres en tiempo de ejecución, con los tipos de parámetro cuando el nombre está sobrecargado, y cada valor es un script, exactamente como en un ítem derivado. El bloque de abajo responde a un clic derecho y fija su propia dureza desde un script.

```json
{
  "block": "minecraft:stone",
  "name": "Script Stone",
  "calls": {
    "onBlockActivated": { "script": "rdpl.actionbar('Clicked'); true" },
    "getBlockHardness(IBlockState,World,BlockPos)": { "script": "4.5" }
  }
}
```

| Nombre | Lo que recibe el script                                                                                                                                                                              |
| ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | El bloque derivado                                                                                                                                                                                   |
| `args` | Un array de JavaScript con los argumentos del método, en orden                                                                                                                                       |
| `rdpl` | La API de scripts. Su mundo es el que aparezca entre los argumentos (un `World`, o un `IBlockAccess` que sea un mundo) o, si no hay ninguno, el Overworld; su jugador es el que aparezca entre ellos |

El resultado se convierte al tipo de retorno del método, y un script que devuelve `undefined`, falla o devuelve el tipo equivocado deja que el método base se ejecute, como en un ítem derivado. El script se ejecuta solo en el servidor lógico; una llamada hecha en un cliente ejecuta el método base.

#### Mensajes del log

`{}` representa un nombre o valor que el log completa. Para un bloque derivado, las filas que dicen `Derived item {}` dicen `Derived block {}` en su lugar.

| Mensaje                                                                                                                   | Qué significa                                                                                |
| ------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` falta o no es un nombre de ítem                                                       |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set` o `returns` no es un objeto                                                            |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | Una clave de la lista de arriba está en un ítem derivado                                     |
| `An item named {} is already registered, skipping the pack definition`                                                    | El nombre de registro ya está ocupado                                                        |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | El ítem base no existe, añade `requires` para su mod                                         |
| `Derived item {} is based on {}, a block item; make a derived block from its block instead, leaving it out`               | La base es un ítem de bloque; para copiarlo, haz un bloque derivado                          |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | La clase base es final                                                                       |
| `Derived item {} is based on {}, which is loaded by a class loader that cannot see RDPL, so it cannot be copied`          | La clase base viene de un cargador al que RDPL no puede llegar                               |
| `Could not make a class for derived item {}`                                                                              | La clase de la copia no se pudo definir, la traza sigue                                      |
| `Derived item {} could not be made, leaving it out`                                                                       | Otro error detuvo el ítem, la traza sigue                                                    |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | Un bucle a través de bases u objetos reutilizados, se omite cada ítem del bucle              |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name` y una entrada `getItemStackDisplayName` en `returns` están ambos definidos            |
| `{} has no field named {}`                                                                                                | Una ruta en `set` no nombra ningún campo                                                     |
| `{} has no method named {}`                                                                                               | Un nombre en `returns` o `calls` no coincide con ningún método                               |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | Un método sobrecargado necesita `name(type,type)`                                            |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | Dos claves `returns` nombran el mismo método                                                 |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | El método se rechaza: es estático, final, privado, de paquete, o no devuelve nada            |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | La constante es del tipo equivocado para el método                                           |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | Una pila o entrada de registro en `returns` nombra algo que nunca se registró                |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | Un objeto anidado en un método con parámetros                                                |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | No hay objeto origen del que copiar                                                          |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | El método se rechaza: es estático, final, privado o de paquete                               |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | El valor de `calls` no es un objeto con un solo `script` o `scriptFile`                      |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | Un método está nombrado en ambas claves, y solo se ejecuta el script                         |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | Dos claves `calls` nombran el mismo método                                                   |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | El script no compiló o lanzó un error, se registra una vez por método                        |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | El valor no se puede convertir al tipo de retorno del método, se registra una vez por método |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | El método devolvió null en la base                                                           |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | Fallo al llamar al método en la base                                                         |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | Fallo al escribir un campo, la causa sigue                                                   |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | Una ruta pasa por un campo que es null                                                       |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | La ruta termina en un campo estático                                                         |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | Un objeto anidado en un campo que es null                                                    |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | El valor no encaja con el tipo del campo, ver la tabla de valores                            |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | Un objeto reutilizado no existe en esa ruta                                                  |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | Una ruta u objeto anidado entra en un array o colección                                      |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | Un enum que no es material, o un objeto `java.`, como objeto anidado                         |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | Un objeto anidado tiene una clave distinta de `set`, `returns` y `addTo`                     |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | Un `set` o `returns` anidado no es un objeto                                                 |
| `Could not make a material named {} for derived item {}`                                                                  | Falló la copia del material de herramienta o armadura                                        |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` no tiene clase ni miembro                                                            |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | No se encontró el miembro                                                                    |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | El miembro no es una colección                                                               |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | El tipo de elemento de la colección no acepta el ítem                                        |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` falló, por ejemplo porque la clase no existe                                         |
| `Registered {} derived item(s) from packs`                                                                                | La línea de resumen, con la cuenta de ítems creados                                          |
| `Derived block {} is based on {}, which nothing registers, leaving it out`                                                | El bloque base no existe, añade `requires` para su mod                                       |
| `A block named {} is already registered, skipping the pack definition`                                                    | El nombre de registro del bloque ya está ocupado                                             |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | El nombre de registro de un bloque derivado está ocupado por un ítem                         |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | El bloque base no tiene ítem, así que el bloque derivado tampoco                             |
| `Registered {} derived block(s) from packs`                                                                               | La línea de resumen, con la cuenta de bloques creados                                        |

### Claves de variantes de ítems

*ítems*

| Clave        | Obligatorio | Valor                                         | Por defecto | Qué hace                                                                                                                                                                                                           |
| ------------ | ----------- | --------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `meta`       | sí          | de 0 a 15                                     |             | El valor de metadatos que reclama esta variante                                                                                                                                                                    |
| `maxSize`    | no          | de 1 a 64                                     | `64`        | Tamaño de la pila                                                                                                                                                                                                  |
| `rarity`     | no          | `common`, `uncommon`, `rare`, `epic`          | `common`    | Color del nombre en la descripción emergente                                                                                                                                                                       |
| `healAmount` | food, drink | entero, medios muslos                         | `0`         | Hambre restaurada                                                                                                                                                                                                  |
| `saturation` | food, drink | decimal                                       | `0.0`       | Saturación restaurada                                                                                                                                                                                              |
| `oreDict`    | no          | lista de nombres del diccionario de minerales | ninguno     | Nombres del diccionario de minerales bajo los que se registra esta variante                                                                                                                                        |
| `potion`     | food, drink | `potion,duration,amplifier`                   | ninguno     | Un efecto que se aplica cuando se come o se bebe la variante. Una cuarta parte, `true`, lo hace ambiental. Un efecto beneficioso se nombra en la descripción emergente                                             |
| `potions`    | food, drink | lista de objetos                              | ninguno     | Varios efectos que se aplican al comer o beber la variante, cada uno con `potion` (nombre de efecto), `duration` (ticks, `200`), `amplifier` (`0`) y `chance` (porcentaje, `100`; cada entrada tira por su cuenta) |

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
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 6.0, "width": 1.5 } }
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

`fireSeconds` prende fuego al objetivo durante tantos segundos en cada golpe del objeto que acierta, en segundos enteros, `0` o más. `fireSkips` enumera los mobs a los que nunca prende fuego, por id o tipo (`"fireSkips": ["#skeleton"]` con un `finisher` en esqueletos), y se escribe como `finisher.targets`; sin `fireSeconds` no hace nada y el log lo indica.

```json
{
  "onHit": [
    { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
  ]
}
```

`onHit` enumera efectos que se aplican en cada golpe que acierta. Cada entrada tira su propio `chance` una vez por golpe. El efecto de poción va al objetivo; con un `radius` mayor que 0 también va a cada criatura a menos de esa cantidad de bloques del objetivo, nunca al jugador, a sus compañeros de equipo, a los espectadores ni a las armaduras de soporte marcadoras. `extraDamage` se suma al golpe sobre el objetivo y se inflige por separado a cada una de esas criaturas, así que el objetivo nunca recibe dos golpes. El daño de área no vuelve a activar el ítem. `swept` también da el efecto a cada criatura que un `sweep` haya dañado.

| Clave         | Obligatorio | Valores                | Por defecto | Significado                                                                                         |
| ------------- | ----------- | ---------------------- | ----------- | --------------------------------------------------------------------------------------------------- |
| `potion`      | no          | id de poción           | ninguno     | El efecto que se aplica. Omítelo para solo daño; una entrada sin `potion` ni `extraDamage` se omite |
| `duration`    | no          | entero, ticks, 1 o más | `100`       | Cuánto dura el efecto                                                                               |
| `amplifier`   | no          | entero, 0 o más        | `0`         | El nivel del efecto menos uno                                                                       |
| `chance`      | no          | decimal, de 0 a 1      | `1.0`       | Probabilidad por golpe acertado                                                                     |
| `radius`      | no          | decimal, de 0 a 16     | `0`         | `0` significa solo el objetivo                                                                      |
| `extraDamage` | no          | decimal, de 0 a 100    | `0`         | Se suma al golpe, y se inflige a cada criatura dentro del radio                                     |
| `swept`       | no          | `true` o `false`       | `false`     | Aplica también la poción a las criaturas que un `sweep` ha dañado                                   |
| `particles`   | no          | nombre de partícula    | ninguno     | Partículas sobre cada criatura afectada, visibles para todos los clientes                           |
| `sound`       | no          | id de sonido           | ninguno     | Se reproduce una vez en el objetivo                                                                 |

`unbreakable` elimina la durabilidad del ítem, así que nunca se desgasta y no muestra barra. `noBlockBreak` impide que un bloque se rompa mientras el ítem está en la mano principal, en supervivencia y en creativo. Ambos funcionan en los ítems de RDPL y en los ítems derivados.

`finisher` añade un golpe de remate después de que acierte el golpe del propio juego. El golpe del juego queda entero: su empuje, su barrido y el desgaste de durabilidad, y la muerte sigue acreditándose al jugador, así que la experiencia y los drops de muerte por jugador llegan como de costumbre. Al final del tick del servidor, a cada objetivo que sigue vivo se le borra su enfriamiento de daño, recibe la vida y el daño del finisher, y es empujado. Un objetivo que murió, se descargó o fue eliminado para entonces se omite.

```json
{
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| Clave        | Requerido | Valor                                    | Por defecto | Qué hace                                                                                                                                                                 |
| ------------ | --------- | ---------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `targets`    | sí        | lista de ids de entidad                  |             | Los mobs que reciben el golpe de remate. Enumera cada esqueleto por id; los tipos `#monster`, `#creature`, `#ambient`, `#water_creature` y `#skeleton` también funcionan |
| `health`     | no        | decimal mayor que 0                      | ninguno     | Primero fija la vida del objetivo a este valor                                                                                                                           |
| `damage`     | no        | decimal mayor que 0                      | ninguno     | Luego inflige este daño fijo sin atacante                                                                                                                                |
| `damageType` | no        | nombre de fuente de daño                 | `generic`   | La fuente de ese daño: `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor`, `generic`, `fireworks`, o cualquier otro nombre                            |
| `push`       | no        | `{ "horizontal": 0.0, "vertical": 0.0 }` | `0`, `0`    | Un empuje lateral aleatorio de hasta `horizontal` en cualquier sentido y un empuje hacia arriba de hasta `vertical`, cada uno de 0 a 64                                  |

```json
{
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` funciona en los ítems `tool`. Mantener pulsado el uso carga, y al soltar lanza al jugador en la dirección en que mira, escalado según el tiempo que lo mantuvo (hasta `maxTicks`); soltar antes de `minTicks` no hace nada. Cargar ralentiza al caminar, igual que tensar un arco. `landingSlam` funciona en cualquier ítem con claves de arma: mientras el ítem está en la mano principal se cuenta el tiempo en el aire, y al aterrizar tras al menos `minAirTicks`, cada criatura dentro de `radius` bloques, salvo el jugador, sus compañeros, los espectadores y los soportes de armadura marcadores, recibe `damage` multiplicado por el tiempo en el aire dividido entre `fullAirTicks` (como máximo 1), recibe la poción, es empujada y elevada. Un salto normal dura unos 12 ticks en el aire, así que conviene dejar `minAirTicks` por encima de eso salvo que cada salto deba golpear. Las dos claves son independientes.

| Clave                      | Obligatorio | Valores                  | Por defecto | Significado                                                                                |
| -------------------------- | ----------- | ------------------------ | ----------- | ------------------------------------------------------------------------------------------ |
| `chargeLeap.minTicks`      | no          | entero, 0 o más          | `10`        | Ticks de carga antes de que al soltar se lance                                             |
| `chargeLeap.maxTicks`      | no          | entero, 1 o más          | `40`        | Ticks de carga para el lanzamiento completo; por debajo de `minTicks` se sube a `minTicks` |
| `chargeLeap.upward`        | no          | decimal, de 0 a 8        | `1.25`      | Velocidad hacia arriba con carga completa                                                  |
| `chargeLeap.forward`       | no          | decimal, de 0 a 8        | `1.0`       | Velocidad hacia adelante con carga completa                                                |
| `chargeLeap.cooldown`      | no          | entero en ticks, 0 o más | `0`         | Enfriamiento del ítem tras un lanzamiento                                                  |
| `chargeLeap.onGround`      | no          | `true` o `false`         | `true`      | La carga empieza y se lanza solo estando de pie en el suelo                                |
| `landingSlam.radius`       | no          | decimal, de 0.5 a 32     | `6`         | Bloques alrededor del jugador                                                              |
| `landingSlam.damage`       | no          | decimal, de 0 a 1000     | `0`         | Daño con el tiempo máximo en el aire                                                       |
| `landingSlam.minAirTicks`  | no          | entero, 1 o más          | `5`         | Tiempo en el aire necesario para un golpe                                                  |
| `landingSlam.fullAirTicks` | no          | entero, 1 o más          | `35`        | Tiempo en el aire para el daño completo; por debajo de `minAirTicks` se sube a ese valor   |
| `landingSlam.potion`       | no          | id de poción             | ninguno     | Efecto que recibe cada criatura alcanzada                                                  |
| `landingSlam.duration`     | no          | entero en ticks, 1 o más | `100`       | Duración del efecto                                                                        |
| `landingSlam.amplifier`    | no          | entero, 0 o más          | `0`         | El nivel del efecto menos uno                                                              |
| `landingSlam.knockback`    | no          | decimal, de 0 a 16       | `0`         | Empuje alejándose del jugador; la resistencia al retroceso lo reduce                       |
| `landingSlam.lift`         | no          | decimal, de 0 a 4        | `0`         | Empuje hacia arriba sobre cada criatura                                                    |
| `landingSlam.particles`    | no          | nombre de partícula      | ninguno     | Partículas a los pies del jugador, visibles para todos los clientes                        |
| `landingSlam.sound`        | no          | id de sonido             | ninguno     | Se reproduce una vez a los pies del jugador                                                |

## Fluidos

*bloques e ítems*

`<namespace>/fluids/*.json`

La ruta del archivo es el nombre de registro del fluido, a menos que `name` lo anule.

```json
{
  "name": "molten_ruby",
  "still": "mypack:blocks/molten_ruby_still",
  "flow": "mypack:blocks/molten_ruby_flow",
  "color": "C0304A",
  "bucket": true,
  "luminosity": 12,
  "density": 2000,
  "temperature": 1500,
  "viscosity": 4000,
  "gaseous": false,
  "creativeTab": "mypack:tab",
  "rarity": "rare",
  "overlay": "mypack:blocks/molten_ruby_overlay",
  "fillSound": "minecraft:item.bucket.fill_lava",
  "emptySound": "minecraft:item.bucket.empty_lava",
  "isFinite": false,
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

| Clave         | Obligatorio | Valor                                               | Por defecto                   | Qué hace                                                                                                                                                                                                                                                                                                                                                                                        |
| ------------- | ----------- | --------------------------------------------------- | ----------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | no          | cadena                                              | el nombre del archivo         | El nombre de registro del fluido                                                                                                                                                                                                                                                                                                                                                                |
| `still`       | no          | ruta de textura                                     | agua quieta de vanilla        | Textura del fluido quieto                                                                                                                                                                                                                                                                                                                                                                       |
| `flow`        | no          | ruta de textura                                     | agua en movimiento de vanilla | Textura del fluido en movimiento                                                                                                                                                                                                                                                                                                                                                                |
| `color`       | no          | color hexadecimal                                   | ninguno                       | Tinte aplicado a esas texturas                                                                                                                                                                                                                                                                                                                                                                  |
| `bucket`      | no          | booleano                                            | `true`                        | `true`: registra un cubo para él. `false`: no se registra ningún cubo                                                                                                                                                                                                                                                                                                                           |
| `luminosity`  | no          | de 0 a 15                                           | `0`                           | Luz que emite                                                                                                                                                                                                                                                                                                                                                                                   |
| `density`     | no          | entero                                              | `1000`                        | Un valor negativo flota hacia arriba, como un gas                                                                                                                                                                                                                                                                                                                                               |
| `temperature` | no          | entero, kelvin                                      | `300`                         | El agua es 300, la lava 1300                                                                                                                                                                                                                                                                                                                                                                    |
| `viscosity`   | no          | entero                                              | `1000`                        | Con qué lentitud fluye. El agua es 1000, la lava 6000                                                                                                                                                                                                                                                                                                                                           |
| `gaseous`     | no          | booleano                                            | `false`                       | `true`: se trata como un gas. `false`: no                                                                                                                                                                                                                                                                                                                                                       |
| `creativeTab` | no          | nombre de pestaña                                   | ninguno                       | La pestaña en la que aparece el cubo. El bloque del fluido va en la misma pestaña; una pestaña nombrada aquí que ningún archivo define se crea                                                                                                                                                                                                                                                  |
| `rarity`      | no          | `common`, `uncommon`, `rare`, `epic`                | `common`                      | La rareza del fluido                                                                                                                                                                                                                                                                                                                                                                            |
| `overlay`     | no          | ruta de textura                                     | ninguna                       | Textura dibujada en un lado del fluido que se apoya contra una cara sólida, como el cristal                                                                                                                                                                                                                                                                                                     |
| `fillSound`   | no          | nombre de sonido                                    | el sonido de llenado del cubo | Se reproduce al recoger el fluido. Un sonido que no existe se registra y se usa el predeterminado                                                                                                                                                                                                                                                                                               |
| `emptySound`  | no          | nombre de sonido                                    | el sonido de vaciado del cubo | Se reproduce al verter el fluido, con el mismo respaldo                                                                                                                                                                                                                                                                                                                                         |
| `isFinite`    | no          | booleano                                            | `false`                       | `true`: el fluido en el mundo tiene una cantidad fija que se extiende y se adelgaza en lugar de fluir desde una fuente. De los ajustes de `block`, se aplican `potions`, `quantaPerBlock` y la velocidad de flujo, pero las demás reglas de [Flujo](#flujo), [Criaturas](#criaturas), [Objetos soltados](#objetos-soltados) y [Reacciones](#reacciones) no le llegan. `false`: un fluido normal |
| `block`       | no          | objeto o `false`                                    |                               | `false`: el fluido no tiene bloque en el mundo, véase abajo. Un objeto: el bloque del fluido. `material` (`water`), `flammability` (`0`), `fireSpread` (`0`), `quantaPerBlock` (`0`), `potions` (ninguno, una lista de efectos que se aplican a todo lo que esté dentro, cada uno escrito `potion,duration,amplifier` con una cuarta parte opcional `true` para uno ambiental)                  |
| `requires`    | no          | lista de ids de mods o espacios de nombres de packs | ninguno                       | El archivo se omite a menos que estén presentes todos                                                                                                                                                                                                                                                                                                                                           |

Un fluido con `"block": false` no tiene bloque en el mundo. Existe para tanques, recetas y cubos, y su cubo no puede verterse. Dejar `block` fuera, o escribir un objeto, se comporta como antes.

```json
{
  "name": "mist",
  "block": false,
  "still": "mypack:blocks/mist_still",
  "flow": "mypack:blocks/mist_flow"
}
```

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
      { "dimensions": ["minecraft:the_nether"], "flowTicks": 4, "spread": 7, "infinite": true },
      { "dimensions": ["overworld"], "environments": ["storm"], "flowTicks": 20 }
    ]
  }
}
```

| Clave         | Obligatorio | Valor          | Por defecto            | Qué hace                                                                                                                                                                                                                                                                                                                                                                    |
| ------------- | ----------- | -------------- | ---------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | no          | int, 1 o más   | desde `viscosity`      | Ticks entre pasos de flujo. Tiene prioridad sobre `viscosity`, solo para el flujo                                                                                                                                                                                                                                                                                           |
| `spread`      | no          | int, 1 a 15    | desde `quantaPerBlock` | Bloques que una fuente alcanza hacia los lados. Tiene prioridad sobre `quantaPerBlock`. Las versiones modernas se detienen en 7 y registran una advertencia                                                                                                                                                                                                                 |
| `infinite`    | no          | booleano       | `false`                | `true`: dos fuentes junto a un bloque que fluye, con sólido o una fuente más allá, crean una fuente nueva. `false`: nunca crea una                                                                                                                                                                                                                                          |
| `byDimension` | no          | lista de filas | ninguno                | Gana la primera fila cuyas `dimensions` coincidan, y cuyas `environments` coincidan cuando las define. Cada fila necesita `dimensions` y puede definir `environments`, `flowTicks`, `spread` e `infinite`. Una clave omitida toma el valor del fluido                                                                                                                       |
| `rain`        | no          | objeto         | ninguno (apagado)      | Convierte un bloque fluyente de este fluido en fuente mientras llueve sobre él, a cielo abierto, en un bioma donde llueve. Mismos miembros que `rain` en un archivo de reglas de fluidos (`biomes`, `dimensions`, `chance`, `maxLevel`, `minHeight`, `maxHeight`, `seaLevel`, `inClaims`), con `maxLevel` hasta 15. Funciona en fluidos cuyo `material` es `water` o `lava` |
| `infiniteIn`  | no          | objeto         | ninguno                | `biomes` y/o `dimensions`: dónde dos fuentes junto a un bloque que fluye forman una fuente nueva, aunque `infinite` sea `false`. Se suma a `infinite`, nunca lo quita                                                                                                                                                                                                       |

### Criaturas

Las claves de criaturas van en `block.creatures` y afectan a las entidades vivas dentro del fluido. Una clave omitida conserva lo que el material del fluido hace hoy.

```json
{
  "block": {
    "creatures": { "damage": 2.0, "damageEvery": 20, "damageType": "magic", "fireSeconds": 0, "drown": true, "swim": true, "push": 0.007, "drag": 0.6 }
  }
}
```

| Clave         | Obligatorio | Valor            | Por defecto                                   | Qué hace                                                                                                                                                                                                                                                                |
| ------------- | ----------- | ---------------- | --------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `damage`      | no          | decimal          | ninguno, 4 en lava                            | Daño en cada tick de `damageEvery`. En un material de lava, definir `damage` o `fireSeconds` desactiva la quemadura de lava integrada, así que solo estas claves deciden                                                                                                |
| `damageEvery` | no          | int, 1 o más     | `20`                                          | Ticks entre golpes, contados con el contador de ticks de la entidad                                                                                                                                                                                                     |
| `damageType`  | no          | texto            | `generic`                                     | `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor` o `generic`. En 1.12.2, cualquier otro nombre crea una fuente de daño con ese nombre. Las versiones modernas aceptan un id de tipo de daño, y un id desconocido registra un error y usa `generic` |
| `fireSeconds` | no          | int, 0 o más     | `0`, o 15 en lava                             | Prende fuego a la entidad durante estos segundos. Las entidades inmunes al fuego lo omiten                                                                                                                                                                              |
| `drown`       | no          | booleano         | `true` en agua, si no `false`                 | `true`: el aire se agota con la cabeza en el fluido, y la barra de aire se muestra. `false`: no se agota el aire                                                                                                                                                        |
| `swim`        | no          | booleano         | `true` en agua, si no `false`                 | `true`: movimiento de nado. También apaga el fuego y borra la distancia de caída, como hace el agua. `false`: no hay movimiento de nado                                                                                                                                 |
| `push`        | no          | decimal, 0 o más | el empuje del agua en agua, si no desactivado | Empuja a la entidad por la corriente con esta escala. `0` desactiva                                                                                                                                                                                                     |
| `drag`        | no          | decimal, 0 a 1   | ninguno                                       | Multiplica el movimiento de la entidad en cada tick. `0.6` da una lentitud parecida a la lava en cualquier línea                                                                                                                                                        |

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
| `burn`     | no          | booleano               | `true` en lava, si no `false` | `true`: daño por quemadura hasta que el objeto se destruye. `false`: no hay daño por quemadura                      |
| `dissolve` | no          | decimal, 0 a 1         | `0`                           | Probabilidad por comprobación de que el objeto se destruya. Una comprobación en cada tick en que el objeto se mueve |
| `immune`   | no          | lista de ids de objeto | ninguno                       | Objetos que no se queman ni se disuelven. La deriva y la flotación siguen moviéndolos                               |
| `drift`    | no          | decimal                | ninguno                       | Empuje extra a lo largo de la corriente. Un fluido quieto no tiene corriente, así que la deriva no hace nada allí   |
| `buoyancy` | no          | decimal                | ninguno                       | Se suma al movimiento hacia arriba en cada tick. `0.05` vence a la gravedad                                         |

En 26.1.2, un objeto soltado se hunde en un fluido cuando no hay claves definidas. Véase Notas por versión.

### Reacciones

Las reacciones van en `block.reactions` como una lista de reglas. Una regla busca un bloque o fluido que toque el fluido, y cambia algo cuando lo encuentra. Las reglas se prueban en orden de lista, y como máximo una regla se activa por comprobación. Una regla que falla su `chance` deja probar a la siguiente.

```json
{
  "block": {
    "reactions": [
      { "touching": "minecraft:water", "source": "minecraft:obsidian", "flowing": "minecraft:cobblestone", "sound": "minecraft:block.lava.extinguish", "particles": "minecraft:large_smoke" },
      { "touching": "minecraft:dirt", "becomes": "minecraft:coarse_dirt", "dimensions": ["the_nether"], "environments": ["storm"] },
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

| Clave            | Obligatorio | Valor                                                   | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                     |
| ---------------- | ----------- | ------------------------------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `touching`       | sí          | id de bloque, id de fluido, `#tag` o una lista de estos | ninguno     | El bloque o fluido que busca la regla. Un id de fluido coincide con su fuente y con sus bloques que fluyen. Una entrada que no nombra nada registra un error, y una regla sin entrada útil se descarta                                                                                                                                                                                                       |
| `faces`          | no          | lista de `down`, `up`, `north`, `south`, `west`, `east` | las seis    | Qué caras del fluido cuentan. Se usa la primera coincidencia en ese orden                                                                                                                                                                                                                                                                                                                                    |
| `chance`         | no          | decimal, 0 a 1                                          | `1`         | Se tira en cada comprobación. Un fallo deja probar a la siguiente regla                                                                                                                                                                                                                                                                                                                                      |
| `interval`       | no          | int, 20 o más                                           | desactivado | Vuelve a comprobar un contacto estable cada tantos ticks. Sin él, un charco quieto no reacciona; véanse las notas de abajo                                                                                                                                                                                                                                                                                   |
| `becomes`        | no          | estado de bloque                                        | ninguno     | En qué se convierte el bloque tocado                                                                                                                                                                                                                                                                                                                                                                         |
| `drops`          | no          | booleano                                                | `false`     | `true`: el bloque tocado suelta sus objetos cuando `becomes` lo reemplaza. `false`: no suelta nada                                                                                                                                                                                                                                                                                                           |
| `source`         | no          | estado de bloque                                        | ninguno     | En qué se convierte este punto cuando es una fuente. `minecraft:air` consume el fluido                                                                                                                                                                                                                                                                                                                       |
| `flowing`        | no          | estado de bloque                                        | ninguno     | En qué se convierte este punto cuando fluye                                                                                                                                                                                                                                                                                                                                                                  |
| `explosion`      | no          | objeto                                                  | ninguno     | Una explosión. `power` (un float mayor que 0, obligatorio), `fire` (`false`), `grief` (`true`), `at` (`touching` o `self`, por defecto `touching`). Con `grief` en `false` daña a las entidades y no destruye bloques                                                                                                                                                                                        |
| `sound`          | no          | id de sonido                                            | ninguno     | Se reproduce en el punto                                                                                                                                                                                                                                                                                                                                                                                     |
| `particles`      | no          | nombre de partícula                                     | ninguno     | Lo envía el servidor en el punto                                                                                                                                                                                                                                                                                                                                                                             |
| `function`       | no          | id de función u objeto                                  | ninguno     | Se ejecuta en el punto, en su dimensión, con nivel de permiso 2, sin salida. La forma de objeto admite `runs`, `script` o `scriptFile`, `args` e `include`, todas opcionales. Primero se ejecuta la función y después el script, con `pos` y `state` enlazados, como en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición). Un script que falla se registra y no cambia nada |
| `dimensions`     | no          | lista de nombres de dimensión                           | cualquiera  | La regla solo se prueba en estas dimensiones. Mismos nombres que `byDimension`                                                                                                                                                                                                                                                                                                                               |
| `environments`   | no          | lista de nombres de entorno                             | cualquiera  | La regla solo se prueba donde uno de estos entornos está activo en el fluido. Si también se define `dimensions`, ambos deben coincidir                                                                                                                                                                                                                                                                       |
| `respectsClaims` | no          | booleano                                                | `false`     | `true`: la reacción no coloca nada en un chunk reclamado                                                                                                                                                                                                                                                                                                                                                     |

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
  ],
  "infinite": {
    "biomes": ["minecraft:ocean", "#RIVER"],
    "dimensions": ["overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#RIVER"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

Un fluido de pack no necesita este archivo para sus propios contactos. Sus `reactions` ya nombran el fluido de vanilla con el que se encuentra.

Con `rain`, la lluvia convierte el agua poco profunda en fuentes. Cada vez que vanilla elige una columna para la nieve o un caldero en un trozo cargado cerca de un jugador y está lloviendo allí, el agua que fluye en la parte superior de esa columna, bajo cielo abierto, puede convertirse en fuente. Cuando varios archivos contienen `rain`, decide el primero que coincide con la columna.

Estas reglas funcionan con `vanillaClients`. Son solo estado del servidor, así que un cliente normal no necesita nada del pack. Una regla que nombra un bloque que el servidor no registra se descarta con su error.

| Clave                 | Obligatorio | Valor                   | Por defecto           | Qué hace                                                                                                                                                                                                                                                |
| --------------------- | ----------- | ----------------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `infinite`            | no          | objeto                  | ninguno (vanilla)     | `fluid` debe ser `minecraft:water`. Dos fuentes junto a un bloque que fluye crean una tercera solo en los lugares indicados; en otros nunca. Clave omitida: regla de vanilla en todas partes. Los archivos de lava la ignoran con un error.             |
| `infinite.biomes`     | no          | lista de textos         | cualquier bioma       | IDs de bioma, o `#` seguido de un tipo de BiomeDictionary, como `#OCEAN`.                                                                                                                                                                               |
| `infinite.dimensions` | no          | lista de textos         | cualquier dimensión   | Mismos nombres que `byDimension`. Si se dan ambas listas, el lugar debe cumplir las dos.                                                                                                                                                                |
| `rain`                | no          | objeto                  | ninguno (desactivado) | `fluid` debe ser `minecraft:water`. Convierte el agua que fluye en una fuente mientras llueve sobre ella, como se describe arriba. Los archivos de lava lo ignoran con un error, y una clave desconocida dentro de él descarta la entrada con un error. |
| `rain.biomes`         | no          | lista de textos         | cualquier bioma       | Igual que `infinite.biomes`.                                                                                                                                                                                                                            |
| `rain.dimensions`     | no          | lista de textos         | cualquier dimensión   | Igual que `infinite.dimensions`.                                                                                                                                                                                                                        |
| `rain.chance`         | no          | número entero, 1 o más  | 160                   | Una de cada tantas columnas elegidas se convierte. Menor es más rápido; 1 convierte cada columna elegida.                                                                                                                                               |
| `rain.maxLevel`       | no          | número entero, de 1 a 7 | 4                     | El agua que fluye de nivel 1 hasta este nivel se convierte. El nivel 1 está junto a una fuente y el 7 es el borde más fino. El agua que cae nunca se convierte.                                                                                         |
| `rain.minHeight`      | no          | número entero           | ninguno               | Y más baja en la que puede estar el bloque de agua.                                                                                                                                                                                                     |
| `rain.maxHeight`      | no          | número entero           | ninguno               | Y más alta en la que puede estar el bloque de agua.                                                                                                                                                                                                     |
| `rain.seaLevel`       | no          | true o false            | `false`               | `true`: solo se convierte el agua en o por debajo del nivel del mar del mundo. `false`: el agua se convierte a cualquier altura.                                                                                                                        |
| `rain.inClaims`       | no          | true o false            | `true`                | `true`: el agua dentro de un claim se convierte como cualquier otra. `false`: el agua dentro de un claim nunca se convierte.                                                                                                                            |

### Notas por versión

- **Alcance.** 1.12.2 acepta un `spread` de hasta 15. Las versiones modernas se detienen en 7 y registran una advertencia, ya que su nivel de fluido solo guarda 8 cantidades.
- **Objetos en la lava.** En 1.12.2, un objeto soltado en un fluido de material lava se quema y rebota con el sonido de quemadura. En versiones modernas no rebota.
- **Objetos que se hunden.** En 1.12.2 y 26.1.2, un objeto soltado se hunde en un fluido cuando no hay claves definidas. En 1.20.1, 1.21.1 y 26.2 flota despacio. `buoyancy` hace que todas las líneas sean iguales.
- **Claves de movimiento.** El mod aplica `drag`, `drift` y `buoyancy` en cada línea, no el código de fluidos del juego. `push` también en 1.12.2, y define la corriente del fluido en versiones modernas. Un cliente con otro pack da tirones, como ocurre con cualquier contenido que no coincida.
- **Fluidos de lava y movimiento.** En 1.12.2, un fluido de lava mueve a las criaturas con la física de la lava, o como en tierra una vez que tiene una clave de criatura o de objeto que reemplaza su quemadura. En versiones modernas, las criaturas se mueven en cualquier fluido que no sea agua con la física del agua.
- **Vista dentro del fluido.** Con la cabeza en un fluido, un material de lava empaña la vista a un bloque aproximadamente, y cualquier otro material a unos 20. La superposición submarina se dibuja cuando `drown` está activo, o en un material de agua cuando se omite `drown`.

## Materiales, pestañas, sonidos, diccionario de minerales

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

| Clave            | Obligatorio | Valor                        | Por defecto             | Qué hace                                                                                                                                                                   |
| ---------------- | ----------- | ---------------------------- | ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | no          | entero, 0 o más              | `1`                     | Nivel de la herramienta. 0 madera, 1 piedra, 2 hierro, 3 diamante; los niveles superiores pueden extraer bloques de mods o de packs que exijan más                         |
| `durability`     | no          | entero                       | `250`                   | Usos antes de romperse                                                                                                                                                     |
| `efficiency`     | no          | decimal                      | `6.0`                   | Velocidad de minado. El diamante es 8                                                                                                                                      |
| `damage`         | no          | decimal                      | `2.0`                   | Bonificación de daño de ataque                                                                                                                                             |
| `enchantability` | no          | entero                       | `14`                    | Calidad de los encantamientos. El oro es 22                                                                                                                                |
| `repairItem`     | no          | nombre de ítem, o `#oreName` | ninguno                 | Lo que lo repara en un yunque. Un valor que empieza por `#` es un nombre del diccionario de minerales: cualquier ítem registrado bajo ese nombre lo repara (`#netherStar`) |
| `reduction`      | no          | lista de cuatro enteros      |                         | Puntos de armadura, en el orden botas, pantalones, peto, casco                                                                                                             |
| `toughness`      | no          | decimal                      | `0.0`                   | Dureza de la armadura, como la tiene el diamante                                                                                                                           |
| `equipSound`     | no          | nombre de sonido             | `item.armor.equip_iron` | Sonido al ponerse la armadura                                                                                                                                              |
| `armorTexture`   | no          | prefijo de textura           | el nombre del archivo   | La textura de la armadura puesta                                                                                                                                           |
| `requires`       | no          | lista de cadenas             | ninguno                 | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar todas presentes, o el archivo se omite                                                        |

### Pestañas creativas

*materiales, pestañas, sonidos, diccionario de minerales*

`<namespace>/tabs/*.json`

La ruta del archivo es el nombre de la pestaña, a menos que `label` lo anule, y los bloques, ítems y fluidos la nombran en `creativeTab`.

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| Clave      | Obligatorio | Valor            | Por defecto           | Qué hace                                                                                                                                               |
| ---------- | ----------- | ---------------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `label`    | no          | cadena           | el nombre del archivo | El id de la pestaña: los bloques e ítems la nombran en `creativeTab`, y el nombre que se muestra sale de `itemGroup.<label>` en los archivos de idioma |
| `icon`     | no          | nombre de ítem   | ninguno               | El ítem que se muestra en la pestaña                                                                                                                   |
| `requires` | no          | lista de cadenas | ninguno               | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar todas presentes, o el archivo se omite                                    |

Las pestañas se leen una vez al arrancar el servidor, así que un cambio necesita reinicio. Ni `/rdpl reload` ni `/rdplserver reload` las vuelven a leer.

### Sonidos

*materiales, pestañas, sonidos, diccionario de minerales*

`<namespace>/sounds/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Un archivo aquí registra un evento de sonido con el nombre del archivo, y su contenido no se lee. El audio sale del `assets/<namespace>/sounds.json` del propio pack, en el formato de vanilla, así que incluye ambos.

Los sonidos se leen una vez al arrancar el servidor, así que un cambio necesita reinicio. Ni `/rdpl reload` ni `/rdplserver reload` los vuelven a leer.

### Diccionario de minerales

*materiales, pestañas, sonidos, diccionario de minerales*

`<namespace>/oredict/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan.

Añade nombres del diccionario de minerales a ítems que ya existen. Cada clave es un nombre del diccionario de minerales y su valor los ítems registrados bajo él, así que un archivo no tiene claves fijas propias. Los bloques e ítems propios de un pack nombran las suyas en el `oreDict` de la variante.

Una clave que empieza por `-` elimina en lugar de añadir: `"-ingotCopper": ["thermalfoundation:material:128"]` quita ese ítem del nombre, y `["*"]` vacía el nombre. Las recetas que usaban el nombre dejan de reconocer el ítem al instante, que es lo que se busca. Un nombre que nada registra se rechaza con un error, y también un ítem que el nombre no contiene. Una entrada registrada para todos los metadatos, como vanilla registra `plankWood`, se elimina entera sea cual sea el metadato que nombres, y el registro lo indica; nómbrala con `:*` para decir lo mismo con claridad.

**Copia por patrón.** Un archivo con una clave `tag` no lista nombres. Añade a un nombre del diccionario de minerales cada ítem cuyo nombre de registro coincide con un patrón, así que un pack puede llenar un nombre sin listar cada miembro. Las demás claves de ese archivo no se leen como nombres del diccionario de minerales.

```json
{
  "tag": "logWoodAll",
  "matches": "^minecraft:log2?$",
  "from": "logWood"
}
```

| Clave      | Obligatorio | Valor                               | Por defecto | Qué hace                                                                                                                                                                                                                                                                                          |
| ---------- | ----------- | ----------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`      | sí          | nombre del diccionario de minerales |             | El nombre que recibe los ítems. Un nombre con dos puntos, como `forge:ingots/copper`, se convierte en su nombre del diccionario de minerales cuando existe. Si no, el log dice que no tiene nombre del diccionario de minerales en esta versión y el archivo se ignora                            |
| `matches`  | sí          | expresión regular                   |             | Un patrón de Java que se prueba con una búsqueda contra el nombre de registro de cada ítem, escrito `namespace:path`, así que coincide en cualquier parte del nombre salvo que empiece por `^` o termine en `$`. Un archivo sin patrón, o con una expresión no válida, se ignora y el log lo dice |
| `from`     | no          | nombre del diccionario de minerales | ninguno     | Copia solo desde los ítems ya registrados bajo este nombre, con los metadatos que llevan allí. Sin poner, se prueba cada ítem del juego y cada coincidencia entra en `tag` para todos los metadatos. Un nombre `from` sin miembros registra un error y no copia nada                              |
| `requires` | no          | lista de cadenas                    | ninguno     | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar todas presentes, o el archivo se omite                                                                                                                                                                               |

La copia se ejecuta una vez, después de que cada mod haya registrado sus ítems y después de que se hayan aplicado los archivos sencillos de arriba. Un patrón que no coincide con nada se registra como advertencia y el archivo no hace nada. `content.oreDictionary` en la configuración desactiva toda la carpeta.

```json
{
  "_note": "ruby equivalents",
  "gemRuby": ["mypack:ruby", "mypack:polished_ruby:1"],
  "oreRuby": ["mypack:ruby_ore", "minecraft:redstone_ore"]
}
```

| Clave                                  | Obligatorio | Valor                     | Por defecto | Qué hace                                                                           |
| -------------------------------------- | ----------- | ------------------------- | ----------- | ---------------------------------------------------------------------------------- |
| un nombre del diccionario de minerales | sí          | lista de nombres de ítems |             | Los ítems registrados bajo él. Los metadatos como tercera parte, `"mypack:ruby:1"` |
| un nombre que empieza por `_`          | no          | cualquier cosa            |             | Se omite, de modo que un archivo puede llevar una nota para sí mismo               |

El diccionario de minerales se lee una vez al arrancar el servidor, así que un cambio necesita reinicio. Ni `/rdpl reload` ni `/rdplserver reload` lo vuelven a leer.

## Sobrescritura de propiedades

*bloques e ítems*

`<namespace>/overrides/<target>/<name>.json`

La ruta nombra el objetivo: todo lo que sigue a `overrides/` es el espacio de nombres y el nombre del bloque, ítem o tipo de poción que se modifica.

En cualquier otro sitio, un pack sustituye un archivo o añade uno. Una sobrescritura no hace ninguna de las dos cosas: cambia las propiedades de un bloque, ítem o tipo de poción que ya existe, de vanilla o de un mod, sin tocar ninguno de sus archivos. La ruta nombra el objetivo, así que `overrides/minecraft/stone.json` cambia `minecraft:stone`, y `overrides/tconstruct/<name>.json` cambia igual el bloque de ese mod.

Un archivo de sobrescritura puede usar un selector en lugar de una ruta: `"items": [...]`, `"blocks": [...]` o `"fluids": [...]`. Con un selector la ruta ya no nombra el objetivo, solo nombra el archivo. Las claves de ítem llegan entonces a cada ítem seleccionado, las de bloque a cada bloque seleccionado y las [claves de fluido](#propiedades-de-fluidos) a cada fluido seleccionado. Las entradas de ítems y bloques usan las formas de selector de ítems: ids, `ns:*`, `ns:id:meta`, `#ore` y `@tab:<name>`. `effects` sigue siendo solo por ruta y se ignora con un error en un archivo con selector. `weight` se basa en el id propio de cada ítem, así que funciona también con selectores.

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

Todas las claves, mostradas a la vez. Un archivo real escribe solo las que necesita.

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
  "blocksSpawns": { "radius": 48, "mobs": "hostile" },
  "blocksWeather": { "radius": 32 },
  "randomTick": { "becomes": "minecraft:obsidian", "chance": 0.05 },
  "collision": false,
  "speedFactor": 0.4,
  "jumpFactor": 1.8,
  "creativeTab": "decorations",
  "harvestLevels": { "pickaxe": 3, "shovel": 2 },
  "rarityWhen": [ { "nbt": "{charged:1b}", "rarity": "epic" } ],
  "glint": true,
  "full3d": true,
  "maxStackSize": 16,
  "maxDamage": 250,
  "containerItem": "minecraft:bucket",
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

Todas las claves son opcionales y un archivo cambia solo lo que nombra, así que un archivo en `overrides/minecraft/stone.json` que contenga únicamente `hardness`, `light` y `soundType` hace que la piedra se mine casi al instante, brille y suene como el cristal. Un archivo puede llevar claves de bloque, de ítem y de poción a la vez. Estas se aplican cuando el objetivo es un bloque:

| Clave           | Valor                            | Qué hace                                                                                                                                                                                                                                                                                                 |
| --------------- | -------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`      | decimal                          | Tiempo de minado, la misma cifra que acepta una definición de bloque                                                                                                                                                                                                                                     |
| `resistance`    | decimal                          | Resistencia a las explosiones                                                                                                                                                                                                                                                                            |
| `slipperiness`  | decimal                          | `0.6` es suelo normal, `0.98` es hielo                                                                                                                                                                                                                                                                   |
| `light`         | de `0` a `15`                    | Luz que emite                                                                                                                                                                                                                                                                                            |
| `lightOpacity`  | de `0` a `255`                   | Cuánta luz detiene el bloque                                                                                                                                                                                                                                                                             |
| `soundType`     | uno de los tipos de sonido       | Sonidos de pisada, colocación y rotura                                                                                                                                                                                                                                                                   |
| `harvestTool`   | clase de herramienta             | Lo que lo mina; `harvestToolLevel`, por defecto `0`, fija el nivel                                                                                                                                                                                                                                       |
| `flammability`  | entero                           | Con qué facilidad se consume al arder; `fireSpread`, por defecto `5`, con qué facilidad le llega el fuego                                                                                                                                                                                                |
| `blocksSpawns`  | objeto                           | Hace que el bloque detenga la aparición natural a su alrededor, con el mismo `radius`, `mobs` y `entities` que el [escudo de aparición](03-blocks-and-items-1.md#escudos-de-aparición-y-clima) de la definición de un bloque. Un escudo que define la propia definición del bloque se sustituye por este |
| `blocksWeather` | objeto                           | Hace que el bloque retenga la lluvia y la nieve a su alrededor, con el mismo `radius` que el [escudo de clima](03-blocks-and-items-1.md#escudos-de-aparición-y-clima) de la definición de un bloque. Un escudo que define la propia definición del bloque se sustituye por este                          |
| `randomTick`    | objeto                           | El bloque se convierte en otro en su tick aleatorio, con los mismos `becomes`, `chance` y `sound` que el [`randomTick`](03-blocks-and-items-1.md#claves-de-archivo) de la definición de un bloque. El tick aleatorio propio del bloque, si lo tiene, se ejecuta antes                                    |
| `collision`     | `false` o seis números, de 0 a 1 | Sustituye aquello con lo que chocan las entidades, escrito como el [`collision`](03-blocks-and-items-1.md#claves-de-archivo) de una definición de bloque. `false` deja que la atraviesen. Funciona en bloques que construyen sus propias cajas, como vallas, escaleras y paneles                         |
| `speedFactor`   | número, 0 o más                  | Cada tick que una entidad pasa sobre el bloque, su velocidad se multiplica por este valor, como el [`speedFactor`](03-blocks-and-items-1.md#claves-de-archivo) de una definición de bloque                                                                                                               |
| `jumpFactor`    | número, 0 o más                  | Multiplica el salto de un mob o jugador que salta desde el bloque, como el [`jumpFactor`](03-blocks-and-items-1.md#claves-de-archivo) de una definición de bloque                                                                                                                                        |
| `creativeTab`   | nombre de pestaña                | Mueve el bloque a esa pestaña                                                                                                                                                                                                                                                                            |

### Propiedades de ítems

*sobrescritura de propiedades*

Y estas cuando el objetivo es un ítem:

| Clave            | Valor                                                   | Qué hace                                                                                                                                                                                                                                                                                                                     |
| ---------------- | ------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxStackSize`   | de `1` a `64`                                           | Tamaño de la pila                                                                                                                                                                                                                                                                                                            |
| `maxDamage`      | entero                                                  | Durabilidad                                                                                                                                                                                                                                                                                                                  |
| `containerItem`  | nombre de ítem                                          | Se queda en la cuadrícula de fabricación, como un cubo                                                                                                                                                                                                                                                                       |
| `food`           | objeto                                                  | Hace que el ítem sea comestible, véase más abajo                                                                                                                                                                                                                                                                             |
| `weight`         | número desde 0                                          | Peso llevado de uno de estos ítems (en un bloque, el de su ítem), en la unidad de los archivos de pesos. Gana a cada entrada de los archivos de pesos. Consulta [Pesos de ítems](04-crafting-loot-and-trade.md#pesos-de-ítems)                                                                                               |
| `fireResistant`  | `true` o `false`                                        | El ítem soltado no arde en fuego ni en lava. Sustituye el valor del ítem del pack solo para esta clave                                                                                                                                                                                                                       |
| `rarity`         | `common`, `uncommon`, `rare`, `epic` o un color de chat | Sustituye el `rarity` del ítem del pack solo para esta clave. Gana al `rarity` propio de cada variante. Un nombre desconocido registra un error y el ítem pasa a `common`                                                                                                                                                    |
| `rarityWhen`     | lista de objetos                                        | Rareza según los datos o metadatos de la pila, escrita como en un [archivo de ítem](#claves-de-archivo-de-ítems). Estas entradas se prueban antes que las del propio ítem del pack                                                                                                                                           |
| `glint`          | `true` o `false`                                        | Fuerza el brillo de encantamiento a encenderse o apagarse                                                                                                                                                                                                                                                                    |
| `full3d`         | `true` o `false`                                        | Se sostiene como una herramienta (`true`) o como un ítem normal (`false`)                                                                                                                                                                                                                                                    |
| `enchantability` | entero, 0 o más                                         | Qué buenos son los encantamientos que una mesa le da, en cualquier ítem. El oro es 22                                                                                                                                                                                                                                        |
| `creativeTab`    | nombre de pestaña                                       | Mueve el ítem a esa pestaña                                                                                                                                                                                                                                                                                                  |
| `harvestLevels`  | objeto de clase de herramienta a nivel                  | Fija el nivel de cosecha del ítem para cada clase de herramienta que nombra, como `pickaxe`                                                                                                                                                                                                                                  |
| `attributes`     | objeto                                                  | Sustituye el `attributes` del ítem del pack solo para esta clave. Acepta las mismas formas que un archivo de ítem: `{"generic.attackDamage": 4}`, o la forma larga con `amount`, `operation` (de `0` a `2`) y `slot` (`mainhand`, `offhand`, `feet`, `legs`, `chest` o `head`). Sin ranura se usa la ranura natural del ítem |
| `repair`         | `false`, o un id de ítem, `ns:id:meta`, `#ore` o `*`    | Sustituye el `repair` del ítem del pack solo para esta clave. `false` rechaza la reparación en el yunque. `true` o una cadena vacía registra un error y deja la reparación como está                                                                                                                                         |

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

En `overrides/minecraft/planks.json` eso hace que las tablas se rompan casi tan rápido como la tierra y que se puedan comer. `food` acepta `heal` (`1`), `saturation` (`0.6`), `alwaysEdible` (`false`; `true` permite comer con la barra de hambre llena) y `effects`, cuyas entradas se escriben exactamente como las de un tipo de poción. Un ítem que ya es comida acepta nuevos `heal`, `saturation` y `alwaysEdible`; `effects` en uno de esos no está admitido, y el registro lo indica. Cuando el ítem comestible coloca un bloque, apunta al cielo para comer, ya que apuntar a un bloque lo coloca: ese es el orden de uso de vanilla, no un error.

### Propiedades de fluidos

*sobrescrituras de propiedades*

Un archivo con una lista `fluids` cambia fluidos que ya existen. La lista contiene nombres de fluido, o `*` para todos los fluidos, y estas claves solo se aplican en un archivo así:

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

| Clave             | Valor                                 | Qué hace                                                                              |
| ----------------- | ------------------------------------- | ------------------------------------------------------------------------------------- |
| `temperature`     | entero, kelvin                        | Temperatura del fluido                                                                |
| `density`         | entero                                | Un valor negativo hace que flote hacia arriba                                         |
| `viscosity`       | entero                                | Qué tan lento fluye                                                                   |
| `luminosity`      | `0` a `15`                            | Luz que emite                                                                         |
| `gaseous`         | `true` o `false`                      | Si se trata como gas                                                                  |
| `color`           | color hex                             | Tinte del fluido                                                                      |
| `rarity`          | `common`, `uncommon`, `rare` o `epic` | La rareza del fluido                                                                  |
| `unlocalizedName` | texto                                 | El nombre con el que se muestra el fluido, leído de la clave de idioma `fluid.<text>` |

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

En `overrides/minecraft/swiftness.json` la poción de velocidad ahora otorga Levitación. Cada entrada acepta `potion` (obligatorio), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) y `showParticles` (`true`), igual que en `potion_types/`, y la lista no puede estar vacía.

### Otros mods, recargas y límites

*sobrescritura de propiedades*

Un objetivo que pertenece a otro mod debe llevar ese mod en `requires`, de modo que el archivo se omita sin ruido cuando el mod no está instalado en lugar de notificarse como un objetivo inexistente:

```json
{
  "requires": ["tconstruct"],
  "hardness": 1.0
}
```

Las sobrescrituras son en vivo. Los valores originales se recuerdan antes del primer cambio, así que al desactivar el pack y ejecutar `/rdpl reload` todo vuelve a como estaba, sin reiniciar; lo mismo ocurre en cada entrada a un mundo. Un archivo por objetivo: cuando dos packs sobrescriben lo mismo, el archivo del pack posterior sustituye al anterior por completo, y el registro lo indica.

Eso incluye `randomTick`: una regla que una recarga añade o quita surte efecto de inmediato, tanto en los chunks ya cargados como en los nuevos.

Dos límites que conviene conocer. Un bloque o ítem cuyo propio código calcula una propiedad ignora el campo que hay detrás, de modo que la sobrescritura se aplica pero no cambia nada; vanilla solo hace esto con la resistencia a las explosiones de las escaleras, pero los mods son libres de hacerlo en cualquier parte. Y los ítems hechos comestibles solo funcionan con ítems sin comportamiento propio al hacer clic derecho: un ítem que ya hace algo al usarse sigue haciéndolo.

Las sobrescrituras necesitan el pack tanto en el cliente como en el servidor, ya que la velocidad de minado, la luz y el comer suceden en la pantalla del jugador, así que no son para packs del lado del servidor. `overrides` en la categoría de configuración `content` desactiva la carpeta por completo.

**Qué recarga `/rdplserver reload`.** Estas carpetas se vuelven a leer en un mundo en marcha: `anvils`, `affixes`, `enchanting`, `sleeping`, `hardness` (los grupos, no la pasada del generador de mundo que intercambia bloques), `raids`, `ranks`, `fluids` (las reglas de fluidos de vanilla), `orders`, `disabled` (qué ítems y bloques se ocultan o bloquean, no las recetas ya eliminadas), `dungeons`, `dungeonthemes`, `structuremaps`, `exposures`, `gates`, `intro`, `weights` y las caídas de mobs. Un manejador cuya condición solo se cumple tras un cambio de pack se registra al final de la recarga. Vaciar `weights` borra la visualización del peso en todos los clientes a la vez.

**Qué sigue necesitando reinicio.** `materials`, `tabs`, `sounds`, `oredict`, los archivos de bloques e ítems de contenedor, portway y mejora, `entities` (variantes de entidad), los datos de las puertas de comercio, los intercambios de bloques de dureza en la generación del mundo, las recetas que los archivos desactivados ya quitaron y el generador poblado, todo lo que hay bajo `worldgen`, y los archivos de `celestial`, `dimensions` y estaciones. Cambiar uno de estos y recargar no hace nada hasta que el servidor vuelve a arrancar.

## Grupos de dureza

*bloques e ítems*

`<namespace>/hardness/*.json`

La ruta del archivo nombra el grupo en el registro y nada más la lee, así que varios archivos se acumulan.

Da a un grupo de bloques un multiplicador del tiempo de minado, sorteado por posición de bloque. El bloque en sí nunca se modifica: no se registra nada, no se escribe nada en el mundo, y un mundo abierto sin el pack es vanilla normal.

```json
{
  "blocks": ["minecraft:stone:0"],
  "except": [{ "block": "minecraft:stone", "properties": { "variant": "andesite" } }],
  "miningTime": { "min": 1.0, "max": 20.0 },
  "blastResistance": { "min": 1.0, "max": 4.0 },
  "buckets": 10,
  "minHeight": 0,
  "maxHeight": 255,
  "unbreakable": false,
  "field": { "type": "speckle", "spread": 0.15 },
  "keeps": false,
  "adventure": { "tools": ["minecraft:iron_pickaxe"], "teams": ["red"], "players": [], "entities": ["mypack:digger"] },
  "advancement": "mypack:deep_miner",
  "team": "red",
  "dimensions": ["overworld"], "dimensionsAreBlacklist": false,
  "environments": ["storm"],
  "becomes": { "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" },
  "requires": ["mypack"]
}
```

### Minería y voladuras

*grupos de dureza*

| Clave             | Obligatorio | Valor                                               | Por defecto     | Qué hace                                                                                                                                                                                                                                                                     |
| ----------------- | ----------- | --------------------------------------------------- | --------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | sí          | lista de nombres de bloques u objetos               |                 | El grupo. Las mismas tres formas que un `replace` de worldgen                                                                                                                                                                                                                |
| `except`          | no          | lista de nombres de bloques u objetos               | ninguno         | Se retira del grupo, diga lo que diga `blocks`                                                                                                                                                                                                                               |
| `miningTime`      | no          | número, u objeto con `min` y `max`                  | `1.0`           | Cuántas veces más tarda en romperse el bloque, tanto para un jugador como para un mob con `digs`                                                                                                                                                                             |
| `blastResistance` | no          | número, u objeto con `min` y `max`                  | `1.0`           | Multiplica la resistencia a las explosiones del bloque                                                                                                                                                                                                                       |
| `buckets`         | no          | de 1 a 256                                          | `10`            | En cuántos pasos se divide el rango                                                                                                                                                                                                                                          |
| `minHeight`       | no          | entero                                              | `0`             | Por debajo de esto el sorteo da el paso más duro                                                                                                                                                                                                                             |
| `maxHeight`       | no          | entero                                              | `255`           | Por encima de esto el sorteo da el paso más duro                                                                                                                                                                                                                             |
| `unbreakable`     | no          | booleano                                            | `false`         | `true`: ningún jugador en supervivencia o aventura ni ningún mob `digs` puede romper los bloques del grupo, sea cual sea el `miningTime`. El modo creativo sí los rompe, y las explosiones siguen según `blastResistance`. `false`: se rompen al ritmo que fija `miningTime` |
| `field`           | no          | objeto                                              | véase más abajo | La forma en que se agrupa el sorteo                                                                                                                                                                                                                                          |
| `requires`        | no          | lista de ids de mods o espacios de nombres de packs | ninguno         | El archivo se omite a menos que estén presentes todos                                                                                                                                                                                                                        |

Un solo número da a todos los bloques del grupo el mismo multiplicador, y no se sortea nada. Un `min` y un `max` se sortean por posición: `max` donde el campo está vacío, `min` en el centro de un grupo, y los pasos intermedios los decide `buckets`.

### Minería de aventura y desbloqueos

*grupos de dureza*

| Clave         | Obligatorio | Valor            | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------- | ----------- | ---------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | no          | booleano         | `false`     | `true`: el bloque se queda donde está cuando se agota: los drops, la experiencia, el desgaste de la herramienta y el sonido de rotura ocurren, y el bloque sigue ahí para volver a extraerlo, de modo que el grupo es una veta sin fin al ritmo que fije `miningTime`. El evento de script `block_break` se dispara primero, antes de cualquier drop, y un script que lo cancela detiene la extracción sin soltar nada. El modo creativo lo elimina como siempre. `false`: el bloque se agota como de costumbre             |
| `adventure`   | no          | objeto           | ninguno     | Quién puede romper el grupo en modo aventura, donde de otro modo no se rompe nada. `tools` lista los ítems de los que uno debe estar en la mano, vacío para cualquier cosa que se sostenga; `teams`, `players` y `entities` indican quién, un equipo por su nombre, un jugador por su nombre, un mob por su id de entidad para la tarea `digs`, y si los tres están vacíos vale cualquiera con la herramienta. Supervivencia y creativo no se tocan                                                                         |
| `advancement` | no          | `namespace:path` | ninguno     | El grupo cuenta para un jugador solo cuando tiene ese logro. Dos grupos pueden nombrar el mismo bloque, uno con un logro y otro sin él, y gana el desbloqueado; un jugador que no lo tiene recibe el grupo normal, o vanilla si no hay ninguno. Los mobs no tienen logros, así que un grupo restringido nunca llega a una tarea `digs`, y la resistencia a las explosiones y el sorteo de textura, que no pertenecen a ningún jugador, proceden del grupo normal                                                            |
| `becomes`     | no          | objeto           | ninguno     | Los bloques del grupo se convierten en otro bloque, en todo el mundo, en el momento en que cualquier jugador consigue `advancement`: `{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`. Todos los chunks cargados se recorren al instante, un chunk que se cargue más tarde se recorre al entrar, y un chunk que se cree más tarde se recorre justo después de colocar su mineral, de modo que el bloque antiguo desaparece para siempre. Dale al nuevo bloque un grupo propio para cambiar cómo se mina |

### Quién y dónde

*grupos de dureza*

| Clave                                                                                                   | Obligatorio | Valor                               | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                      |
| ------------------------------------------------------------------------------------------------------- | ----------- | ----------------------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `team`, `notTeam`, `anyTeam`, `tag`, `objective`, `scoreAtLeast`, `scoreOf`, `dietAtLeast`, `dietCount` | no          | como en un bloqueo de receta        | ninguno     | La condición que necesita un jugador para que el grupo cuente para él, comprobada como en un bloqueo de receta y junto con `advancement` cuando ambos están definidos. Los mobs no tienen condición, así que un grupo así nunca llega a una tarea `digs`                                                                                                      |
| `dimensions`                                                                                            | no          | lista de ids o nombres de dimensión | cualquiera  | El grupo cuenta solo en estas dimensiones, o en todas menos en ellas cuando `dimensionsAreBlacklist` es `true`. Mismos nombres que el `byDimension` de un fluido, y los ids numéricos también sirven. La velocidad de extracción, la resistencia a explosiones y la tirada de textura siguen todas a esto, y fuera de ellas `becomes` deja los bloques en paz |
| `dimensionsAreBlacklist`                                                                                | no          | booleano                            | `false`     | `true`: `dimensions` nombra las dimensiones que hay que evitar. `false`: nombra las únicas que se usan                                                                                                                                                                                                                                                        |
| `environments`                                                                                          | no          | lista de nombres de entorno         | cualquiera  | El grupo cuenta solo donde uno de estos entornos está activo en el bloque. Si también se define `dimensions`, ambos deben coincidir. La velocidad de extracción, la resistencia a explosiones y la tirada de textura siguen todas a esto                                                                                                                      |

La resistencia a explosiones y la tirada de textura no pertenecen a ningún jugador, así que un grupo con condición nunca las concede.

### El campo

*grupos de dureza*

El sorteo no se hace para cada bloque completamente por separado, o lo duro y lo blando serían puro ruido sin forma alguna. `field` decide qué forma toma, y `type` elige entre dos maneras de lograrlo.

```json
{
  "field": { "type": "speckle" }
}
```

| Clave  | Obligatorio | Valor                | Por defecto | Qué hace                          |
| ------ | ----------- | -------------------- | ----------- | --------------------------------- |
| `type` | no          | `speckle` o `seeded` | `speckle`   | Cuál de las dos siguientes se usa |

#### speckle

*el campo*

Cada bloque saca su propio paso, y un bloque situado a una cara de distancia puede pasarle un paso más débil. Eso da motas densas y de grano fino, la mayoría de un solo bloque, con alguna mancha mayor donde se juntan. Es la más cercana de las dos a cómo se siente el minado en el mod del que se toma la idea.

```json
{
  "field": {
    "type": "speckle",
    "chances": [30, 30, 20, 20, 10, 10, 10, 10, 50],
    "spread": 0.15
  }
}
```

| Clave     | Obligatorio | Valor                     | Por defecto                            | Qué hace                                                                                                    |
| --------- | ----------- | ------------------------- | -------------------------------------- | ----------------------------------------------------------------------------------------------------------- |
| `chances` | no          | lista de enteros, por mil | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | Con qué frecuencia empieza un bloque en cada paso, el más blando al final. Lo que sobra es el paso más duro |
| `spread`  | no          | de 0.0 a 1.0              | `0.15`                                 | Con qué frecuencia un paso se transmite al bloque contiguo, un paso más débil o tres                        |

La lista se lee con el más blando al final, así que la última entrada es el paso más blando y la primera es uno por encima del más duro. Los números anteriores suman 190 por mil, así que unos ocho bloques de cada diez no sacan un paso propio y empiezan como el paso más duro. `spread` sube algunos de ellos, de modo que algo más de siete de cada diez se quedan en el paso más duro y el resto está repartido entre los demás.

#### seeded

*el campo*

Las semillas se sitúan en una retícula calculada a partir del mundo y de la posición, y el paso de un bloque depende de lo cerca que esté de la más próxima. Eso da manchas menos numerosas, más grandes y más redondeadas que se funden unas con otras, y puede crecer con brazos.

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
| `cell`     | no          | entero, bloques  | `8`         | A qué distancia están las semillas entre sí    |
| `seeds`    | no          | de 1 a 4         | `1`         | Semillas en cada celda                         |
| `reach`    | no          | decimal, bloques | `3.0`       | Hasta dónde llega la influencia de una semilla |
| `arms`     | no          | de 0 a 6         | `0`         | Brazos que salen de cada semilla               |
| `armReach` | no          | decimal, bloques | `0.0`       | Hasta dónde llegan los brazos                  |

Si se omite `arms`, las manchas son redondas. Dar brazos a una semilla la convierte en un nudo con zarcillos, y los brazos de nudos vecinos se alcanzan entre sí, lo que es una veta y no una bola. Mantén `reach` por encima de la mitad de `cell` o las manchas no podrán tocarse y obtendrás bolas separadas sin nada entre ellas.

### Mostrarlo

*grupos de dureza*

El multiplicador es invisible por sí solo. Para que un jugador pueda ver qué bloques son duros, dale al bloque un blockstate con una variante por cada paso, todas del mismo peso, listadas empezando por la más dura:

```json
{
  "variants": {
    "normal": [
      { "model": "mypack:stone_step0", "weight": 1 },
      { "model": "mypack:stone_step1", "weight": 1 }
    ]
  }
}
```

Minecraft ya elige una variante según la posición de un bloque, y un grupo de dureza le entrega el paso en su lugar, de modo que la textura y el multiplicador siempre coinciden.

Tres cosas tienen que estar bien, y ninguna avisa cuando está mal.

**Exactamente `buckets` entradas, todas con el mismo peso.** El paso se usa como un lugar en la lista, así que una lista de otra longitud, o una en la que los pesos difieran, apunta en silencio a la textura equivocada.

**Un nombre de modelo sin `block/` delante.** Un blockstate añade `block/` por sí mismo, así que `"model": "mypack:step_stone"` lee el archivo en `models/block/step_stone.json`. Escribir `mypack:block/step_stone` busca `models/block/block/step_stone.json`, que no existe, y la entrada se descarta sin decir nada.

**La misma clave que pide el juego.** No todos los bloques se identifican como se lee en sus propiedades. La piedra de vanilla lo guarda todo bajo `normal`, no bajo `variant=stone`, así que una sobrescritura que solo escribe `variant=stone` se fusiona y luego nunca se consulta. Escribir ambas claves es seguro, ya que la fusión es por clave y un pack prevalece sobre lo anterior.

Con `worldgenDebug` en `true`, cada grupo de dureza se comprueba contra su modelo ya horneado al entrar en un mundo, indicando el blockstate, cuántas variantes sobrevivieron, qué textura acabó teniendo cada una y qué packs fusionó el juego para llegar ahí. Es la forma más rápida de encontrar cualquiera de los tres problemas anteriores, y además avisa cuando sobrescribir un blockstate compartido ha cambiado un estado que el grupo nunca nombró.

### Lo que no alcanza

*grupos de dureza*

Solo cambia el minado del propio jugador. Las máquinas que rompen bloques leen la dureza del bloque directamente y no se ven afectadas. Los bloques que coloca un jugador se sortean igual que cualquier otro, ya que el sorteo pertenece al lugar y no al bloque, y un bloque llevado a otro sitio adopta lo que diga su nuevo lugar.

## Semillas de hierba

*bloques e ítems*

`<namespace>/grass_seeds/*.json`

El nombre del archivo solo sirve para identificarlo en el log y no se lee para nada más, así que varios archivos se apilan.

Cambia las semillas que puede soltar la hierba alta al romperla. Un pack añade su propia semilla a la lista o quita una de vanilla.

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| Clave          | Tipo                 | Por defecto | Qué hace                                                                                                                                              |
| -------------- | -------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | lista                | ninguno     | Semillas que añadir. Cada entrada es un objeto con las claves de abajo.                                                                               |
| `add[].item`   | id de ítem           | ninguno     | El ítem semilla, como `namespace:name` o `namespace:name:meta`. Un ítem desconocido registra una línea con el archivo y el id, y la entrada se omite. |
| `add[].weight` | número               | `10`        | Qué probabilidad tiene la semilla frente a las demás de la lista. Las semillas de trigo de vanilla pesan 10. Nunca menos de 1.                        |
| `remove`       | lista de ids de ítem | ninguno     | Ítems semilla que quitar de la lista, también los de vanilla. Un `remove` que no coincide con ninguna entrada registra que no coincidió con nada.     |
| `requires`     | lista                | ninguno     | Ids de pack que deben estar todos cargados para que se aplique el archivo.                                                                            |

Primero se aplican las eliminaciones de todos los archivos y después todas las adiciones, así que una semilla quitada en un archivo y añadida en otro queda presente. La lista vuelve a la del juego antes de cada recarga, así que al quitar un pack se restauran las semillas de trigo.

---

[Contenido](../../HOWTO.md#español) · [← Anterior](03-blocks-and-items-1.md) · [Siguiente →](04-crafting-loot-and-trade.md)
