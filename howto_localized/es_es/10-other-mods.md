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
| `overrideBlocks`                                                                                            | verdadero o falso                    | `true`: la reparación sobrescribe lo que se haya construido desde entonces en el agujero. `false`: la reparación deja en su sitio lo que se construyó allí                                                                                                                                                                           |
| `enableFakeTossedBlocks`                                                                                    | verdadero o falso                    | `true`: los escombros que salen despedidos de la explosión. `false`: no sale ningún escombro despedido                                                                                                                                                                                                                               |
| `enableExplosionFlash`                                                                                      | verdadero o falso                    | `true`: aparece el destello brillante en el momento de la explosión. `false`: no hay destello                                                                                                                                                                                                                                        |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | números                              | Cuánto dura el destello, cuánto brilla, cuántas partículas lanza y cuántas veces pulsa                                                                                                                                                                                                                                               |
| `enableExplosionSmoke`                                                                                      | verdadero o falso                    | `true`: queda la columna de humo posterior. `false`: no hay humo                                                                                                                                                                                                                                                                     |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | números                              | Cuánto persiste el humo y cuán denso es                                                                                                                                                                                                                                                                                              |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | verdadero o falso                    | `playerTNTAlwaysDrops` `true`: el TNT de un jugador siempre suelta objetos reales y quita los bloques, sea cual sea el modo de explosión; `false`: sigue el modo. `playerTNTDropFullBlocks` `true`: esos drops son los bloques completos, como con toque de seda; `false`: los drops normales del bloque                             |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | verdadero o falso                    | `enableDropSuppression` `true`: en los modos de reparación y de lanzamiento no aparece ningún objeto suelto (semillas, palos, lianas) con una explosión; `false`: pueden aparecer. `dtSpecialDrops` `true`: los bloques de Dynamic Trees sueltan el tronco y palos planos del árbol; `false`: los objetos completos de Dynamic Trees |
| `preventMobDrops`                                                                                           | verdadero o falso                    | `true`: los mobs muertos por una explosión no sueltan drops. `false`: siguen soltándolos                                                                                                                                                                                                                                             |
| `blockConversions`                                                                                          | lista de reglas                      | En qué se convierte un bloque volado en lugar de volver como era, de modo que una construcción se desgasta un paso por explosión                                                                                                                                                                                                     |

`blockConversions` decide en qué se convierte un bloque volado en lugar de volver como era. Una regla se lee `<source>=<result>[@chance]`: el origen es un id de bloque, o una etiqueta de bloque con un `#` inicial; el resultado es un id de bloque, o `nothing` para dejar el espacio vacío; la probabilidad va de 0.0 a 1.0 y por defecto es 1.0. Gana la primera regla que coincide, así que las reglas específicas van por encima de las generales, y un bloque que ya es el resultado de alguna regla nunca se vuelve a convertir: un muro cede un paso por explosión en lugar de desgastarse hasta desaparecer.

**Aspecto totalmente vanilla:** `EJECT_DROPS` más `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` y `playerTNTAlwaysDrops`, todos en `false`. Cada clave admite configuración por dimensión.

**Los clientes vanilla** no notan nada fuera de lo normal. El destello es la única función que coloca un bloque, así que con `vanillaClients` en `true` se fuerza a `false`; todo lo demás son partículas e ítems que un cliente normal entiende.

No son claves de pack: el registro de depuración de Blast Plaster y su emparejamiento de tronco y hojas (la identificación de árboles debe tener una única respuesta en todo el juego). Ambos se quedan en la propia configuración de Blast Plaster.

---

[Contenido](../../HOWTO.md#español) · [← Anterior](09-control-2.md) · [Siguiente →](11-reference.md)
