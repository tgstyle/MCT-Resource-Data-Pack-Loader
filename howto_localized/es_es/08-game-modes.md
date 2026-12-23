[Contenido](../../HOWTO.md#español) · [← Anterior](07-generating-the-world.md) · [Siguiente →](09-control-1.md)

# Modos de juego

## Introducción al mundo

*modos de juego*

`<namespace>/worldintro/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta. Se ejecuta toda introducción que distribuya un pack, en el orden de los packs.

Muestra una serie de páginas cuando un jugador entra en el mundo, antes de que tome el control. Texto que se desplaza sobre una imagen, una pantalla de título, una presentación de diapositivas, o las tres cosas seguidas.

```json
{
  "once": true,
  "music": "minecraft:music.credits",
  "requires": ["mypack"],
  "pages": [
    {
      "background": "mypack:textures/gui/sunrise.png",
      "text": "mypack:texts/opening.txt",
      "mode": "scroll",
      "time": 14.0,
      "direction": "up",
      "textScale": 3.0,
      "settle": true
    },
    {
      "backgrounds": [
        "mypack:textures/gui/logo_a.png",
        "mypack:textures/gui/logo_b.png"
      ],
      "interval": 4.0,
      "text": "mypack:texts/title.txt",
      "mode": "static",
      "textScale": 2.0
    }
  ]
}
```

| Clave      | Obligatorio | Valor                                             | Por defecto | Qué hace                                                                                                                                                                                  |
| ---------- | ----------- | ------------------------------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pages`    | sí          | lista de páginas                                  | ninguno     | Se muestran en orden. Un archivo sin páginas se rechaza con un error                                                                                                                      |
| `once`     | no          | booleano                                          | `false`     | `true`: se reproduce una vez por jugador y mundo en lugar de en cada entrada. `false`: se reproduce en cada entrada                                                                       |
| `music`    | no          | nombre de evento de sonido                        | ninguno     | Una pista para toda la serie, que empieza con la primera página                                                                                                                           |
| `when`     | no          | condiciones de carta, como en [Cuándo](#cuándo)   | ninguno     | Solo ven el archivo los jugadores para quienes se cumplen. Un jugador para quien no se cumplen nunca ve sus páginas ni su música, y no se le marca como que ya vio su introducción `once` |
| `requires` | no          | lista de ids de mod o espacios de nombres de pack | ninguno     | La introducción se omite a menos que estén presentes todos                                                                                                                                |

Un archivo con `when` se muestra solo a los jugadores para quienes se cumplen sus condiciones. Este es para los jugadores con la etiqueta de etapa `newcomer`:

```json
{
  "pages": [{ "text": "mypack:texts/welcome.txt" }],
  "when": { "tag": ["newcomer"] }
}
```

### Páginas

*introducción al mundo*

Cada entrada de `pages`:

| Clave         | Obligatorio | Valor                     | Por defecto                   | Qué hace                                                                                                                                                                                                                               |
| ------------- | ----------- | ------------------------- | ----------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mode`        | no          | `scroll` o `static`       | `scroll`                      | Texto que se mueve, o texto que se queda quieto hasta que el jugador avanza                                                                                                                                                            |
| `text`        | no          | ruta a un archivo `.txt`  | ninguno                       | Las palabras. Omítelo para una página que son solo imágenes                                                                                                                                                                            |
| `background`  | no          | ruta de textura           | el fondo de tierra en mosaico | Un fondo                                                                                                                                                                                                                               |
| `backgrounds` | no          | lista de rutas de textura | ninguno                       | Varios, que se alternan. Se suma a `background` si das ambos                                                                                                                                                                           |
| `interval`    | no          | segundos                  | `5.0`                         | Cuánto se mantiene cada fondo, cuando hay más de uno                                                                                                                                                                                   |
| `time`        | no          | segundos                  | calculado a partir del texto  | Cuánto tarda una página con desplazamiento, de principio a fin. En una página fija, o en la última página de cualquier tipo, es el tiempo hasta que la página avanza sola, y sin él esperan al botón                                   |
| `direction`   | no          | `up` o `down`             | `up`                          | En qué sentido se desplaza el texto                                                                                                                                                                                                    |
| `textScale`   | no          | número                    | `1.0`                         | Multiplica el tamaño de la fuente. Una página `static` ajusta su texto al ancho de la pantalla, menos un margen a cada lado, y cuando aun así quedaría bajo los botones su texto se dibuja más pequeño, hasta la mitad, hasta que cabe |
| `settle`      | no          | booleano                  | `false`                       | `true`: termina con la última línea centrada en lugar de salir del todo de la pantalla. `false`: la última línea sale del todo de la pantalla                                                                                          |

### Texto y tiempos

*introducción al mundo*

Los archivos de texto van en `<namespace>/texts/*.txt`. Texto plano, un párrafo por línea, y las líneas en blanco se conservan como líneas en blanco. Un archivo `.md` se lee igual, y ambos tipos admiten el formato descrito más abajo. `PLAYERNAME` se sustituye por el nombre del jugador, la misma sustitución que usa el poema final de vanilla.

`time` fija cuánto dura la página, de modo que la misma página tarda lo mismo tanto si contiene una línea como veinte. Ajusta la velocidad de lectura según cuánto pongas en la página. Si omites `time`, la página avanza a la misma velocidad que los créditos de vanilla, donde más texto simplemente tarda más.

### Formato de texto

*introducción al mundo*

Los textos de introducción admiten Markdown. Un archivo sin marcas se muestra exactamente como texto plano.

```
# The Long Night
## Chapter one
Welcome, **PLAYERNAME**. The *old roads* are ~~open~~ closed; type `/spawn` to go back.
- Find the **lighthouse**
- Keep the fire lit; a long item wraps under its own text, not under the bullet
  - A nested item
1. Gather wood
2. Build the gate
> The keeper wrote this before the storm.
---
![The lighthouse](mypack:textures/gui/lighthouse.png)
See [the map](https://example.com/map) for the way, and \*this\* stays plain.
```

| Marca           | Se escribe como                                          | Se muestra como                                                                                                                                                                                                                                                                                                                   |
| --------------- | -------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| Encabezado      | `# `, `## `, `### ` al principio de una línea            | Negrita y más grande: el doble, una vez y media y una vez y cuarto del tamaño del texto, alineado como el texto del cuerpo                                                                                                                                                                                                        |
| Negrita         | `**text**`                                               | La variante en negrita de la fuente                                                                                                                                                                                                                                                                                               |
| Cursiva         | `*text*`                                                 | La variante en cursiva de la fuente                                                                                                                                                                                                                                                                                               |
| Negrita cursiva | `***text***`                                             | La variante en negrita, inclinada                                                                                                                                                                                                                                                                                                 |
| Tachado         | `~~text~~`                                               | Con una línea que lo tacha                                                                                                                                                                                                                                                                                                        |
| Código          | `` `text` ``                                             | Teñido de aguamarina                                                                                                                                                                                                                                                                                                              |
| Enlace          | `[text](url)`                                            | Solo el texto, subrayado; no se puede pulsar                                                                                                                                                                                                                                                                                      |
| Rúnico          | `{runic}text{/runic}`                                    | El texto en el cifrado de runas, `resourcedatapackloader:rdpl_runic`, mientras el resto de la línea conserva su fuente; la negrita y la cursiva dentro de él usan las variantes en negrita y cursiva del cifrado. Funciona en encabezados, elementos de lista y citas, y un `{runic}` sin cerrar se muestra tal como está escrito |
| Viñeta          | `- ` o `* ` al principio de una línea                    | Una viñeta, con las líneas ajustadas sangradas bajo el texto; dos espacios antes de la marca la anidan un nivel                                                                                                                                                                                                                   |
| Numerado        | `1. ` al principio de una línea                          | El número tal como está escrito, con la misma sangría                                                                                                                                                                                                                                                                             |
| Cita            | `> ` al principio de una línea                           | Sangrada y atenuada                                                                                                                                                                                                                                                                                                               |
| Regla           | `---` en una línea propia                                | Una línea horizontal a lo ancho del texto                                                                                                                                                                                                                                                                                         |
| Imagen          | `![alt](namespace:textures/....png)` en una línea propia | La imagen, reducida al ancho del texto y conservando su proporción; el texto alternativo se muestra si no se puede leer                                                                                                                                                                                                           |
| Escape          | `\` antes de una marca, p. ej. `\*`                      | La marca como un carácter normal                                                                                                                                                                                                                                                                                                  |

Las tablas y los bloques de código delimitados (entre líneas ```) se dibujan como texto plano, con todas sus marcas. El tiempo calculado de una página con desplazamiento y el ajuste de tamaño de una página fija cuentan ambos la altura ya maquetada, imágenes incluidas. Los títulos y líneas de las tarjetas, los mensajes de Says y las notas de bienvenida y de espera admiten las marcas en línea, desde la negrita hasta el rúnico, una línea cada uno.

### Cómo se reproduce

*introducción al mundo*

Una página con desplazamiento pasa a la siguiente cuando se acaba su tiempo. La última página nunca avanza sola, espera. En la parte inferior aparecen **Next Page** y **Skip All**, o un único **Continue to World** en la última página. Escape hace lo mismo que Skip All. Las páginas estáticas centran todas las líneas. Las páginas con desplazamiento se mantienen en una columna fija, como los créditos.

En el modo de un jugador el mundo se pausa detrás de la introducción, de modo que nada se acerca sigilosamente al jugador mientras lee. La única excepción es el terreno que aún se está creando cuando se abre la introducción: entonces la creación continúa detrás de las páginas, y el jugador permanece retenido como espectador hasta que continúa hacia el mundo, aunque la ejecución termine antes. En un servidor el mundo sigue en marcha, y un cliente de vanilla nunca ve la introducción y entra con normalidad. El saludo de bienvenida espera a que se cierren las páginas, para no perderse detrás de ellas.

`once` se recuerda en los datos guardados del jugador y sobrevive a la muerte. `/rdplserver intro` lo borra para quien lo ejecuta, de modo que la introducción se reproduce de nuevo la próxima vez que entre. No se reproduce en el momento, lo que evita que sea una vía de regreso a la secuencia de entrada en mitad de una partida.

Los fondos se estiran para llenar la ventana, así que una imagen 16:9 va bien en una ventana 16:9 y una cuadrada se ve aplastada. Recorta la imagen a la forma adecuada en lugar de confiar en el ajuste. `music` admite cualquier evento de sonido registrado, de vanilla o uno que tu propio pack añada mediante `sounds`. No se repite en bucle, así que una pista corta termina y deja silencio tras ella.

Si más de un pack incluye una introducción, sus páginas se reproducen una tras otra en el orden de los packs en lugar de que una gane. Restríngelas con `requires` si solo quieres una.

## Equipos

*modos de juego*

`<namespace>/teams/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Cada archivo es un bando.

Un bando es un equipo real en el marcador propio del juego, así que `/scoreboard teams list` lo ve, conserva a sus miembros tras guardar y recargar, y un cliente sin este mod muestra los colores y las etiquetas de nombre igual que con cualquier equipo de vanilla. La pertenencia es por nombre, así que cualquier cosa con un nombre o un UUID puede estar en un bando: un jugador, un zombi, un aldeano, un soporte para armadura.

Un bando solo se pone en juego donde un pack lo pide: sin ninguna carpeta `teams`, el mod no añade ningún equipo, no escucha nada y no ofrece el comando. Un operador de servidor que edite un archivo puede ejecutar `/rdpl reload` para aplicar el cambio al mundo en marcha sin reiniciar.

```json
{
  "name": "red",
  "displayName": "Red Team",
  "color": "red",
  "friendlyFire": false,
  "joinable": false,
  "prefix": "[R] ",
  "suffix": " *",
  "scoreboard": true,
  "mobFriendlyFire": false,
  "seeFriendlyInvisibles": true,
  "nameTags": "hideForOtherTeams",
  "deathMessages": "always",
  "collision": "pushOtherTeams",
  "spawnBox": [0, 60, 0, 16, 80, 16],
  "balance": true,
  "spawn": "23,64,10",
  "lead": "first",
  "leadOn": "kaboom",
  "leadIs": "Steve",
  "leadSays": "You lead the red side",
  "entities": ["mypack:zombie_a", "mypack:sapper_a"],
  "picks": 0,
  "picksFrom": ["players"],
  "gives": ["minecraft:iron_pickaxe", { "item": "minecraft:bread", "count": 8 }],
  "standIn": { "entity": "mypack:herobrine", "at": "23,31,0" },
  "leadRuns": "mypack:lead_chosen",
  "down": { "seconds": 30, "reviveSeconds": 5, "bleedOutAs": "cause" }
}
```

### El bando

*equipos*

| Ajuste        | Tipo     | Por defecto           | Qué hace                                                                                                                                                                                                                                     |
| ------------- | -------- | --------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | texto    | el nombre del archivo | El nombre del equipo en el marcador, de 1 a 16 caracteres. Es lo que usan `/scoreboard` y los demás archivos                                                                                                                                 |
| `displayName` | texto    | el nombre             | Lo que se muestra a los jugadores en lugar del nombre                                                                                                                                                                                        |
| `color`       | texto    | `white`               | Uno de los dieciséis colores de texto. Tiñe la etiqueta de nombre y es la clave de los espacios de barra lateral por equipo                                                                                                                  |
| `prefix`      | texto    | vacío                 | Se antepone al nombre de un miembro, después del color                                                                                                                                                                                       |
| `suffix`      | texto    | vacío                 | Se añade después del nombre de un miembro                                                                                                                                                                                                    |
| `scoreboard`  | booleano | `true`                | `true`: el bando figura como equipo en el marcador del juego. `false`: no crea ningún equipo: sus mobs llevan el color del bando en el nombre, nada les impide pelear entre sí y no se le asignan puntos, ya que la puntuación va por equipo |

### Combate y visibilidad

*equipos*

| Ajuste                  | Tipo     | Por defecto    | Qué hace                                                                                                                                                                 |
| ----------------------- | -------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `friendlyFire`          | booleano | `false`        | `true`: los miembros pueden hacerse daño entre sí. `false`: no pueden. También es el valor por defecto de `mobFriendlyFire`                                              |
| `mobFriendlyFire`       | booleano | `friendlyFire` | `true`: los mobs de un bando pueden dañar a su propio bando con explosiones y TNT lanzada, algo que el juego por sí solo nunca impide. `false`: el bando queda protegido |
| `seeFriendlyInvisibles` | booleano | `true`         | `true`: los miembros se ven entre sí estando invisibles. `false`: no se ven entre sí                                                                                     |
| `nameTags`              | texto    | `always`       | `always`, `never`, `hideForOtherTeams` o `hideForOwnTeam`                                                                                                                |
| `deathMessages`         | texto    | `always`       | Las mismas cuatro palabras, para quién recibe el aviso cuando muere un miembro                                                                                           |
| `collision`             | texto    | `always`       | `always`, `never`, `pushOtherTeams` o `pushOwnTeam`                                                                                                                      |

### Quién se une

*equipos*

| Ajuste          | Tipo     | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| --------------- | -------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entities`      | lista    | vacío       | Ids de entidad cuyas apariciones se unen todas a este bando, como `minecraft:zombie` o una propia                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `players`       | lista    | vacío       | Nombres de jugador que se unen a este bando al iniciar sesión                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `spawnBox`      | lista    | ninguno     | Seis números enteros, x y z a x y z. Todo lo que aparezca dentro se une, y las esquinas pueden darse en cualquier orden                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `joinable`      | booleano | `true`      | `true`: un jugador puede unirse con `/rdpl team join`. `false`: ningún jugador puede, lo que va bien con un bando que es solo de mobs                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `balance`       | booleano | `false`     | `true`: `/rdpl team join` sin nombre puede poner aquí a un jugador. Entre los bandos que lo permiten, se elige el que tenga menos jugadores. `false`: nunca pone aquí a un jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `picks`         | número   | `0`         | Cuántos miembros sortea este bando al azar. Cada vez que se abre una ronda, el bando deja volver a donde estaban a los últimos sorteados y sortea de nuevo entre todo lo que nombra `picksFrom`; entre sorteos, un inicio de sesión o una aparición de ese grupo ocupa de inmediato un puesto vacío. Sirve para un jugador elegido entre todos, en un bando propio                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `picksFrom`     | lista    | vacío       | De qué se hace el sorteo: `players` para todos los conectados, e ids de entidad para cada mob vivo de ese tipo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `standIn`       | objeto   | ninguno     | Un mob que mantiene el bando mientras ningún jugador esté en él: `{ "entity": "mypack:herobrine", "at": "23,31,0" }` mantiene vivo un ejemplar de esa entidad en ese punto, invocándolo cuando falta, y lo quita en cuanto un jugador se une al bando, de modo que una partida se juega contra la IA hasta que un jugador toma el papel. Se comprueba cada cinco segundos; el punto debe estar en terreno cargado. En una partida con vestíbulo (`opens.by: leader`), un suplente solo se invoca mientras espera el vestíbulo y cuando se abre la ronda, así que uno que caiga queda fuera durante el resto de la ronda y su final, hasta que todos vuelvan al vestíbulo; sin vestíbulo, un suplente caído no se repone mientras corre una ronda que termina con `ends.lastStanding`. `at` es `x,y,z` en el Overworld, o `dim:x,y,z` para otra dimensión, como `-1:0,64,0` |
| `adoptsOutside` | booleano | `false`     | `true`: un miembro que se pone en este bando desde fuera de RDPL, con `/scoreboard teams join` o una función, se detecta en menos de un segundo y se trata como si se hubiera unido por RDPL: recibe los `gives` del bando, ocupa su puesto para un liderazgo `first` y se le avisa si pasa a liderar. Los miembros que ya estaban en el bando al cargar el mundo no reciben nada otra vez. `false`: solo una unión por RDPL hace esto                                                                                                                                                                                                                                                                                                                                                                                                                                     |

Hay tres formas de unirse, y un bando puede usarlas todas. `entities` nombra ids de entidad, y cualquier cosa de ese tipo se une al aparecer, que es como un pack da bandos a los mobs sin tocar los mobs. `spawnBox` reclama una esquina del mundo, y todo lo que aparezca dentro se une, lo que conviene a una arena donde ambos bandos usan el mismo mob. `players` nombra jugadores de forma directa. Además de eso, un jugador puede unirse con `/rdpl team join <name>` a menos que el bando ponga `joinable` en false, y salir con `/rdpl team leave`.

### Kit inicial y punto de aparición

*equipos*

| Ajuste  | Tipo  | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                                                           |
| ------- | ----- | ----------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `gives` | lista | vacío       | Ítems que se ponen en el inventario de un jugador al unirse al bando, cada uno un nombre de ítem o un objeto con `item`, `count` y `unbreakable`, este último para un ítem que nunca se desgasta. Van a cualquier ranura libre y se sueltan a los pies del jugador cuando no hay ninguna. Se entregan de nuevo tras un reinicio que vacía los inventarios (`resetClearsInventory`) |
| `spawn` | texto | ninguno     | `x,y,z`, o `dim:x,y,z` para otra dimensión, como `-1:0,64,0` (un `x,y,z` simple es el Overworld), donde se coloca a los jugadores del bando cuando se abre una ronda, para que cada bando empiece en su propio terreno; sin él se quedan donde los dejó el reinicio o el vestíbulo                                                                                                 |

### El líder

*equipos*

`leadRuns` también admite el objeto. Su `runs` nombra la función, y `scriptFile` o `script`, `args` e `include` van junto a él en el mismo objeto. Primero se ejecuta la función y luego el script. Los miembros de script se detallan en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición).

```json
{
  "leadRuns": {
    "runs": "mypack:lead_chosen",
    "scriptFile": "scripts/lead_chosen.js",
    "args": { "side": "red" }
  }
}
```

| Ajuste     | Tipo  | Por defecto                        | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| ---------- | ----- | ---------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `lead`     | texto | `none`                             | Cómo se elige al líder del bando: `none`, `first` para quien se unió antes al bando entre los conectados, de modo que pasa por el orden de ingreso mientras uno está ausente y vuelve con él; se les avisa al llegar, tras la introducción y cualquier espera, y de nuevo cuando pasa a ellos, `topScore` para quien tenga la puntuación más alta en el objetivo que nombra `leadOn`, `appointed` para el jugador que nombra `leadIs`, `vote` para quien voten los miembros, o `claim` para quien lo reclame primero. Un líder es una etiqueta y un color y nada más: no concede ningún poder, así que un líder que cierra sesión no rompe nada |
| `leadOn`   | texto | vacío                              | Con `topScore`, el objetivo por el que se clasifica a los miembros. Se calcula de nuevo cada vez que se lee, así que sigue a la puntuación                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `leadIs`   | texto | vacío                              | Con `appointed`, el jugador que lidera                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `leadSays` | texto | `You are the current round leader` | Lo que se dice a un jugador cuando el liderazgo llega a él: al llegar a un bando que lidera, al reclamarlo o cuando un liderazgo `first` pasa a él, en cuyo caso indica quién se fue. `{side}` es el nombre visible del bando; vacío no dice nada                                                                                                                                                                                                                                                                                                                                                                                               |
| `leadRuns` | texto | vacío                              | Una función, `namespace:path`, que se ejecuta una vez cada vez que el liderazgo pasa a un jugador: el primer líder y cada relevo posterior. Se ejecuta como el líder, en su posición, con el permiso que tiene una función que concede un logro, de modo que `@s` es el líder. Se comprueba cada segundo; si un líder está desconectado, se ejecuta para él la próxima vez que esté conectado. Un reinicio decide el liderazgo de nuevo                                                                                                                                                                                                         |

### Quedar caído

*equipos*

| Ajuste          | Tipo                   | Por defecto                                                                     | Qué hace                                                                                                                                                                                                                                                                                                                                  |
| --------------- | ---------------------- | ------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `seconds`       | número                 | `0`                                                                             | Cuánto tiempo, en segundos, permanece caído un jugador de este bando antes de desangrarse. `0`, o la ausencia del objeto `down`, lo desactiva: los jugadores del bando mueren como siempre y no se escucha nada. Desangrarse es una muerte real, así que la puntuación, la eliminación y el botín llegan entonces y no al caer el jugador |
| `reviveSeconds` | número                 | `5`                                                                             | Cuánto tiempo debe estar un compañero que no esté caído a menos de 2 bloques del jugador caído, agachado, para reanimarlo. El progreso vuelve a empezar si deja de agacharse o se aleja                                                                                                                                                   |
| `says`          | texto                  | `You are down and bleed out in {seconds} seconds unless a teammate revives you` | Se dice al jugador cuando cae. `{seconds}` es el tiempo hasta desangrarse. Vacío no dice nada                                                                                                                                                                                                                                             |
| `bleedOutAs`    | `outOfWorld` o `cause` | `outOfWorld`                                                                    | Cómo muere un jugador cuando se acaba el tiempo. `outOfWorld` es el desangrado normal. `cause` mata con el daño que lo dejó caído, así que el mensaje de muerte, los objetos que suelta y cualquier script `player_death` ven al atacante original y el tipo de daño. La causa solo se guarda en memoria                                  |
| `revivedSays`   | texto                  | `You were revived`                                                              | Se dice al jugador cuando un compañero lo reanima. Vacío no dice nada                                                                                                                                                                                                                                                                     |

Un miembro de un bando con `down` cae en lugar de morir: queda con 1 punto de vida, sin poder moverse ni saltar (se le baja de cualquier montura y se le devuelve al lugar donde cayó si se mueve, y la Lentitud al máximo lo señala), brilla, no recibe daño salvo del vacío, de `/kill` y del desangrado, y no puede atacar, usar objetos ni hacer clic en bloques o entidades. El vacío y `/kill` matan de inmediato a un jugador que no está caído, y el desangrado cuenta como una baja del enemigo que lo derribó. Un jugador reanimado vuelve con la mitad de su salud máxima. Los jugadores sin bando mueren como siempre y los mobs no se tocan. El estado solo vive en memoria: un jugador que se desconecta estando caído muere, y un servidor que se detiene con alguien caído lo devuelve con 1 punto de vida y sin los efectos. Los mensajes salen como las tarjetas `rdpl:downed` y `rdpl:revived`

Cuando termina o se reinicia una ronda, todos los caídos quedan libres al instante: se quitan los efectos y vuelven a tener la salud completa.

### Bloques propios

*equipos*

Un bloque que coloca un jugador puede pertenecer al equipo del jugador o al propio jugador. Los bloques propios son la base sobre la que se construyen las reclamaciones y los asaltos; por sí solos no cambian nada que el jugador vea. Las claves van en `settings` de una plantilla de mundo, y `control.ownership` en la configuración decide si se leen ([La capa de control](09-control-1.md#la-capa-de-control)).

```json
{
  "settings": {
    "blocks": ["minecraft:chest", "mypack:*"],
    "who": "teamOrPlayer",
    "onDissolve": "release"
  }
}
```

| Ajuste             | Tipo   | Por defecto  | Qué hace                                                                                                                                                                                                                            |
| ------------------ | ------ | ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`           | lista  | vacío        | Bloques que pertenecen a quien los coloca: `modid:name`, `modid:*` para cada bloque de un mod, o `*` para cada bloque. Se compara por nombre, nunca por meta. Vacío no posee nada y la función no hace ningún trabajo               |
| `who`              | texto  | `team`       | `team` posee un bloque solo cuando quien lo coloca está en un equipo, y se lo da al equipo; `teamOrPlayer` da el bloque a quien lo coloca si no está en un equipo; `player` siempre se lo da a quien lo coloca                      |
| `onJoinTeam`       | texto  | `keep`       | Los bloques propios de un jugador cuando se une a un equipo: `keep` se los deja al jugador, `move` se los entrega al equipo                                                                                                         |
| `onDissolve`       | texto  | `keep`       | Los bloques de un equipo cuando se quita del marcador: `keep` los deja en manos del equipo ya desaparecido, así que no son de nadie; `release` quita la propiedad; `remove` saca los bloques del mundo                              |
| `removeAs`         | texto  | `drop`       | Con `remove`: `drop` rompe los bloques con sus objetos, `vanish` los convierte en aire                                                                                                                                              |
| `dissolvePerTick`  | número | `64`         | Bloques propios liberados o eliminados por tick, todos los chunks a la vez, incluido el barrido (1 a 100000)                                                                                                                        |
| `checkTicks`       | número | `20`         | Cada cuántos ticks se revisa el marcador en busca de equipos eliminados (1 a 1200)                                                                                                                                                  |
| `teamSource`       | texto  | `scoreboard` | De dónde sale un equipo: `scoreboard` toma los equipos del marcador, `ftb` toma en su lugar el equipo FTBLib del jugador. `ftb` necesita FTBLib; sin él se usa el marcador y se registra una línea al arrancar el servidor          |
| `onFtbTeamDeleted` | texto  | `follow`     | Solo se lee con `teamSource` en `ftb`: qué pasa con los bloques de un grupo de FTB borrado. `follow` hace lo que hace `onDissolve`; `keep`, `release` y `remove` toman los mismos valores que `onDissolve`, solo para grupos de FTB |

Un bloque sigue siendo propio solo mientras el mismo bloque siga ahí. Un bloque que se rompe, explota, se reemplaza, lo empuja un pistón o lo cambia un comando pierde a su dueño. Cuando un equipo desaparece, sus bloques se liberan o eliminan un chunk a la vez, a medida que se cargan los chunks, así que los bloques de chunks que nadie visita esperan a cargarse; `/rdplserver ownership sweep` recorre cada chunk guardado y termina el trabajo.

### Chunks reclamados

*equipos*

Un equipo o un jugador puede reclamar chunks de terreno. Un chunk reclamado sigue en manos de su dueño hasta que se libera, y las protecciones de abajo deciden lo que otros pueden hacer en él. Con `methods` vacío no se puede reclamar nada y nada de esto funciona. Las claves van en `settings` de una plantilla de mundo, y `control.claims` en la configuración decide si se leen ([La capa de control](09-control-1.md#la-capa-de-control)). Una reclamación protege cada bloque que contiene, sea propio o no; los bloques propios se llevan aparte.

```json
{
  "settings": {
    "methods": ["command", "item"],
    "claimWho": "team",
    "limitMode": "perMember",
    "limitPerMember": 4,
    "protectBreak": true,
    "protectPlace": true,
    "protectPvp": true,
    "message": true,
    "claimOnDissolve": "release",
    "ftbPolicy": "independent",
    "ftbAllies": "ally",
    "ftbClaimsOnRdpl": "deny",
    "dissolveOnFtbLand": "skip",
    "fakePlayers": "owner",
    "fakePlayerBlocks": "none"
  }
}
```

| Ajuste                   | Tipo     | Por defecto   | Qué hace                                                                                                                                                                                                                                                                                                                                                          |
| ------------------------ | -------- | ------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `methods`                | lista    | vacío         | Cómo puede hacerse una reclamación: `command` para las formas de `/rdplserver claim`, `item` para el objeto de reclamar, `block` para el bloque de reclamar. Cualquier combinación. Vacío significa que no se puede reclamar nada                                                                                                                                 |
| `claimWho`               | texto    | `team`        | A quién pertenece una reclamación. `team` se la da al equipo de quien reclama y exige tener uno; `teamOrPlayer` se la da a quien reclama sin equipo; `player` siempre se la da a quien reclama                                                                                                                                                                    |
| `commandRadius`          | número   | `3`           | La mayor cantidad de chunks, en cada dirección, que puede tomar `/rdplserver claim <radius>` (0 a 64)                                                                                                                                                                                                                                                             |
| `commandLevel`           | número   | `0`           | El nivel de permiso que necesitan los comandos claim, unclaim y claims. 0 es para todos (0 a 4)                                                                                                                                                                                                                                                                   |
| `opLevel`                | número   | `2`           | El nivel de permiso que puede actuar sobre las reclamaciones de otro dueño, y se salta los límites de abajo en `claim for` (0 a 4)                                                                                                                                                                                                                                |
| `item`                   | texto    | vacío         | El objeto de reclamar, como `modid:name`. Vacío significa que no hay objeto de reclamar                                                                                                                                                                                                                                                                           |
| `itemConsume`            | booleano | `false`       | `true`: cada chunk reclamado gasta un objeto de reclamar, y liberar no devuelve ninguno. `false`: reclamar no cuesta nada                                                                                                                                                                                                                                         |
| `block`                  | texto    | vacío         | El bloque de reclamar, como `modid:name`. Vacío significa que no hay bloque de reclamar                                                                                                                                                                                                                                                                           |
| `blockRadius`            | número   | `0`           | Cuántos chunks, en cada dirección, ocupa un bloque de reclamar colocado. 0 es solo su propio chunk (0 a 64)                                                                                                                                                                                                                                                       |
| `blockOverlap`           | texto    | `refuse`      | Qué hace un bloque de reclamar cuando su cuadrado toca un chunk de otro dueño. `refuse` cancela la colocación; `skip` toma solo los chunks libres                                                                                                                                                                                                                 |
| `claimCheckTicks`        | número   | `100`         | Cada cuántos ticks se revisan los bloques de reclamar cargados por si se rompen o se mueven (1 a 1200)                                                                                                                                                                                                                                                            |
| `limitMode`              | texto    | `flat`        | `flat` da `limit` a todos; `perMember` da `limitPerMember` a cada miembro del equipo; `score` lee el objetivo del marcador `limitScore`                                                                                                                                                                                                                           |
| `limit`                  | número   | `16`          | La mayor cantidad de chunks que puede tener cada reclamador en modo `flat`. 0 significa ninguna reclamación para ese dueño                                                                                                                                                                                                                                        |
| `limitPerMember`         | número   | `4`           | Los chunks que aporta cada miembro del equipo en modo `perMember`. Un jugador solo cuenta como un miembro                                                                                                                                                                                                                                                         |
| `limitScore`             | texto    | vacío         | El objetivo que guarda el límite de cada reclamador en modo `score`. El límite de un equipo es la suma de las puntuaciones de sus miembros                                                                                                                                                                                                                        |
| `mustTouch`              | booleano | `false`       | `true`: un chunk nuevo debe compartir un borde con un chunk que el dueño ya tiene, salvo la primera reclamación del dueño. `false`: un chunk nuevo no necesita tocar el terreno del dueño                                                                                                                                                                         |
| `minDistance`            | número   | `0`           | Los chunks mínimos que una reclamación nueva deja entre ella y la de otro dueño. 0 permite tocarse                                                                                                                                                                                                                                                                |
| `spawnRadius`            | número   | `0`           | Ninguna reclamación dentro de esta cantidad de chunks del punto de aparición de la dimensión (0 a 64)                                                                                                                                                                                                                                                             |
| `dimensions`             | lista    | vacío         | Las dimensiones donde funcionan las reclamaciones, por id o `namespace:name` de un archivo de dimensión del pack. Vacío significa todas las dimensiones                                                                                                                                                                                                           |
| `dimensionsAreBlacklist` | booleano | `false`       | `true`: las reclamaciones no funcionan en `dimensions`. `false`: funcionan solo en ellas                                                                                                                                                                                                                                                                          |
| `orphanAccess`           | texto    | `locked`      | Terreno cuyo dueño ya no existe. `locked` deja fuera a todos salvo a los ops; `open` deja entrar a todos e ignora las protecciones de allí, mientras el chunk sigue ocupado                                                                                                                                                                                       |
| `fakePlayers`            | texto    | `deny`        | Si los jugadores falsos, como las máquinas, pueden actuar en reclamaciones ajenas. `deny` se lo impide; `allow` lo permite; `owner` solo permite a la que lleva el UUID de un miembro del dueño de la reclamación (una máquina colocada por un miembro, como hace FTB), y frena al resto. Un jugador falso es el que no tiene conexión o un `FakePlayer` de Forge |
| `fakePlayerBlocks`       | texto    | `source`      | Quién es dueño de un bloque que coloca un jugador falso, cuando las etiquetas de propiedad marcan bloques: `source` sigue al origen del equipo, así que un jugador falso con el UUID de un miembro etiqueta el bloque a un grupo de FTB pero no a un equipo del marcador; `none` deja sin dueño a todos esos bloques                                              |
| `ftbAllies`              | texto    | `none`        | Se lee con `teamSource` `ftb`: `none` deja entrar solo a los miembros del dueño; `ally` también a los aliados que haya puesto el grupo de FTB (el valor por defecto de FTB para editar e interactuar es aliado). Los aliados pueden usar y construir, pero no liberar                                                                                             |
| `ftbClaimsOnRdpl`        | texto    | `allow`       | Si el comando de reclamar chunks de FTB Utilities puede reclamar un chunk que tiene o aún está limpiando una reclamación de RDPL: `allow` lo deja a FTB; `deny` cancela la reclamación de FTB y dice al jugador `Este chunk está retenido por una reclamación de RDPL`. Las reclamaciones de administrador de FTB no se detienen                                  |
| `dissolveOnFtbLand`      | texto    | `purge`       | Con `claimOnDissolve` `remove`: `purge` limpia un chunk liberado aunque FTB Utilities lo haya reclamado después; `skip` omite la limpieza de un chunk que tiene FTB y deja sus bloques en paz                                                                                                                                                                     |
| `denyMessage`            | booleano | `true`        | `true`: a un jugador al que frena una reclamación se le avisa, como máximo una vez por segundo. `false`: no se le avisa                                                                                                                                                                                                                                           |
| `protectBreak`           | booleano | `false`       | `true`: otros no pueden romper bloques ni golpear marcos de cuadro, cuadros o soportes de armadura dentro de una reclamación. `false`: otros sí pueden                                                                                                                                                                                                            |
| `protectPlace`           | booleano | `false`       | `true`: otros no pueden colocar bloques ni llenar cubos dentro de una reclamación. `false`: otros sí pueden                                                                                                                                                                                                                                                       |
| `protectUse`             | booleano | `false`       | `true`: otros no pueden usar los bloques que nombra `useBlocks`, salvo que `useExceptions` lo permita, ni abrir el inventario de una entidad dentro de una reclamación. `false`: otros sí pueden                                                                                                                                                                  |
| `useBlocks`              | lista    | `*`           | Los bloques que `protectUse` impide usar a otros, como `modid:name`, `modid:*` o `*` para cada bloque                                                                                                                                                                                                                                                             |
| `useExceptions`          | lista    | vacío         | Los bloques que `protectUse` deja usar a otros de todos modos, escritos como `useBlocks`                                                                                                                                                                                                                                                                          |
| `protectExplosions`      | booleano | `false`       | `true`: las explosiones no destruyen bloques dentro de una reclamación. `false`: las explosiones sí destruyen bloques dentro de una reclamación                                                                                                                                                                                                                   |
| `protectMobGriefing`     | booleano | `false`       | `true`: un mob que está dentro de una reclamación no puede cambiar sus bloques, como un enderman que se lleva uno o un zombi que rompe una puerta. `false`: sí puede                                                                                                                                                                                              |
| `protectFluids`          | booleano | `false`       | `true`: los fluidos no entran en una reclamación desde terreno de otro. `false`: sí entran                                                                                                                                                                                                                                                                        |
| `protectPistons`         | booleano | `false`       | `true`: los pistones no pueden empujar bloques hacia dentro ni hacia fuera de una reclamación desde fuera. `false`: sí pueden                                                                                                                                                                                                                                     |
| `protectFire`            | booleano | `false`       | `true`: el fuego no se extiende a una reclamación desde fuera ni quema sus bloques. `false`: el fuego sí se extiende a una reclamación desde fuera y puede quemar sus bloques                                                                                                                                                                                     |
| `mobGriefingAt`          | texto    | `mob`         | Dónde mira `protectMobGriefing`. `mob`: en el bloque en el que está el mob. `block`: en el bloque sobre el que trabaja, como hace un mob que excava o un asaltante que rompe una puerta. `either`: en ambos. Los trabajos en yunque y las recogidas por mobs siguen la misma regla                                                                                |
| `mobGriefingOwners`      | booleano | `false`       | `true`: un mob cuyo equipo de marcador es dueño de la reclamación puede seguir cambiando sus bloques. `false`: los mobs propios del dueño se rechazan como cualquier otro                                                                                                                                                                                         |
| `protectGrowth`          | booleano | `false`       | `true`: un árbol que crece desde una regla `tree_growth` omite cada bloque que caería en una reclamación de otro, o que una regla `place` de zona rechace. `false`: los árboles crecen en cualquier reclamación                                                                                                                                                   |
| `protectMobSpawning`     | booleano | `false`       | `true`: los mobs hostiles no aparecen en una reclamación. Un generador solo se frena cuando `gateSpawners` es `true`. `false`: aparecen como antes                                                                                                                                                                                                                |
| `gateSpawners`           | booleano | `false`       | `true`: los generadores obedecen las condiciones de aparición, los bloqueos de aparición y también `protectMobSpawning`. `false`: un generador los ignora                                                                                                                                                                                                         |
| `protectPvp`             | booleano | `false`       | `true`: los jugadores no pueden dañarse entre sí dentro de una reclamación. Los miembros del dueño no están exentos entre ellos. `false`: los jugadores sí pueden dañarse entre sí dentro de una reclamación                                                                                                                                                      |
| `protectStorageMobs`     | booleano | `false`       | `true`: otros no pueden abrir el almacenamiento de un mob en una reclamación al hacer clic agachado sobre él, ni verter un cubo en él. Pasan los miembros del dueño y los ops. `false`: otros sí pueden                                                                                                                                                           |
| `message`                | booleano | `false`       | `true`: un jugador que cruza el borde de una reclamación recibe el aviso de quién es el terreno. `false`: no se muestra ningún aviso                                                                                                                                                                                                                              |
| `messageWilderness`      | booleano | `false`       | `true`: un jugador que pasa de una reclamación a terreno sin reclamar también recibe el aviso. `false`: no se muestra ningún aviso                                                                                                                                                                                                                                |
| `claimOnDissolve`        | texto    | `keep`        | Qué pasa con las reclamaciones de un dueño disuelto. `keep` las deja en manos del dueño desaparecido; `release` las deja libres; `remove` devuelve el terreno y deshace lo construido en él                                                                                                                                                                       |
| `restore`                | booleano | `false`       | `true`: con `remove`, primero se restaura un chunk desde la copia original, cuando la copia lo cubre. `false`: no se restaura desde la copia                                                                                                                                                                                                                      |
| `regenerate`             | booleano | `false`       | `true`: con `remove`, un chunk que la restauración no cubre se regenera a partir de la semilla del mundo. `false`: ningún chunk se regenera                                                                                                                                                                                                                       |
| `restorePerTick`         | número   | `1`           | Cuántas secciones se restauran o regeneran cada tick, todos los chunks a la vez (1 o más)                                                                                                                                                                                                                                                                         |
| `movePlayers`            | booleano | `true`        | `true`: los jugadores dentro de un chunk a punto de restaurarse o regenerarse son sacados antes. `false`: no se les saca                                                                                                                                                                                                                                          |
| `entities`               | texto    | `keep`        | Qué pasa con las entidades de un chunk restaurado o regenerado. `keep` las deja; `remove` quita toda entidad que no sea jugador                                                                                                                                                                                                                                   |
| `ftbPolicy`              | texto    | `independent` | Cómo conviven las reclamaciones con las de FTB Utilities: `independent` las ignora; `yield` deja los chunks de FTB a FTB; `exclusive` rechaza reclamaciones de RDPL mientras haya reclamaciones de FTB activas                                                                                                                                                    |

**Reclamar.** `command` enumera las formas de `/rdplserver claim`, y solo cuando está en `methods`. `item` reclama el chunk donde se usa, o el chunk en el que está el jugador cuando se usa en el aire, y agacharse con él libera. `block` reclama el chunk de un bloque de reclamar colocado, o cada chunk de un cuadrado de `blockRadius` a su alrededor, y romper el bloque libera exactamente los chunks que hizo. Cualquier miembro de un equipo puede reclamar y liberar para él, ya que los equipos del marcador no tienen líder.

**Límites.** Una reclamación nueva se comprueba en este orden, y la primera comprobación que falla da su único mensaje: dimensión, radio de aparición, ocupada por otro dueño, un chunk que aún se está limpiando, el límite, `mustTouch`, `minDistance`. Los ops que reclaman con `claim for` se saltan el límite, `mustTouch`, `minDistance` y `spawnRadius`. Un límite de 0 significa ninguna reclamación para ese dueño.

**Protección.** Pasa un miembro del dueño de la reclamación, y también un op con `opLevel` o superior. Cada clave `protect*` es su propio manejador del evento del juego, con prioridad normal, así que una denegación de FTB Utilities llega primero y solo se muestra un mensaje. `protectPlace` también cubre las formas sobre entidades de colocar y de usar cubos; `protectStorageMobs` es un manejador propio y no necesita ninguno de los otros; `protectUse` también cubre los marcos de cuadro, los soportes de armadura y los cohetes del pack, y `protectBreak` también impide que otros golpeen un cohete del pack; `protectPlace` además impide que otros coloquen un objeto de cohete en una plataforma de aterrizaje. Las tolvas, los dispensadores y otras máquinas que mueven objetos sin jugador no se detienen, ni tampoco un mod que cambia bloques con una llamada directa. Los mobs de fuera de una reclamación que irrumpen en ella no están cubiertos por `protectMobGriefing`.

**Mensajes de entrada y salida.** Con `message`, un jugador que cruza el borde de una reclamación hacia otro dueño ve en la barra de acción `Entering <owner>'s land` o `Leaving <owner>'s land`, en verde para un miembro, en rojo para los demás y en amarillo para un terreno que ya no tiene dueño. `messageWilderness` añade `Wilderness` cuando el jugador pasa de una reclamación a terreno sin reclamar. Los teletransportes y los reaparecimientos cuentan como un cruce en la siguiente comprobación.

**Disolución.** Cuando un equipo se quita del marcador, o se borra un grupo de FTB con `onFtbTeamDeleted`, `claimOnDissolve` decide sus reclamaciones. `keep` las deja retenidas por el dueño desaparecido, así que `orphanAccess` decide quién puede entrar. `release` las libera de inmediato, y los bloques propios del terreno siguen a `onDissolve`. `remove` las libera de inmediato y luego recorre cada chunk en orden: restaurar, si `restore` está activo y la copia original cubre el chunk; regenerar, si `regenerate` está activo; si no, solo se quitan los bloques propios, como indica `removeAs`. La restauración lee la copia original guardada en `rdpl-pristine/<world>` junto al guardado. Regenerar reconstruye solo la forma del terreno desde la semilla, sin árboles, minerales ni estructuras, así que un resultado fiel necesita una restauración sobre una zona pregenerada. Restaurar y regenerar sustituyen cada bloque del chunk, sea quien sea quien lo colocó. El trabajo es diferido: un chunk se pone en cola cuando se carga, se hacen `restorePerTick` secciones cada tick, y un chunk con un jugador dentro espera salvo que `movePlayers` mueva al jugador al lugar seguro más cercano fuera de todos los chunks pendientes. `entities` decide si los mobs, objetos y vehículos de un chunk restaurado se quedan.

**FTB Utilities.** `ftbPolicy` se lee por sí solo, y las reclamaciones de RDPL y las de FTB Utilities son registros separados. `independent` (el valor por defecto) ignora las de FTB. `yield` rechaza una reclamación sobre un chunk que FTB tiene y deja la protección de allí a FTB, así que una reclamación hecha antes de que FTB tomara el chunk deja de proteger mientras FTB lo tenga. `exclusive` rechaza toda reclamación de RDPL, remite al jugador al comando de reclamar de FTB y desactiva la protección de RDPL mientras haya reclamaciones de FTB activas. Sin reclamaciones de FTB activas, `yield` y `exclusive` actúan como `independent`, y se registra una línea al arrancar el servidor. En el modo `yield`, los mensajes de entrada y salida ignoran el terreno que tiene FTB. Con `teamSource` `ftb`, los límites `perMember` y `score` cuentan a los miembros del grupo de FTB, y `claim for` y `claims` aceptan el ID o el título de un grupo.

#### The One Probe y Hwyla

Con The One Probe o Hwyla instalado, al mirar un bloque se muestra su reclamación y su dureza. Nada se configura en un pack: cada línea aparece solo cuando el pack usa la función que hay detrás, y el texto sale del archivo de idioma.

| Línea               | Se muestra cuando                                     | Qué dice                                                                                                      |
| ------------------- | ----------------------------------------------------- | ------------------------------------------------------------------------------------------------------------- |
| `Claimed by <name>` | `methods` en los ajustes de reclamación no está vacío | El equipo o jugador que es dueño de la reclamación que cubre el bloque, tal como lo nombra `claimWho`         |
| `Unclaimed`         | `methods` no está vacío                               | Ninguna reclamación cubre el bloque, o la reclamación cede a FTB Utilities allí                               |
| `Hardness <number>` | se carga una definición de dureza                     | La dureza del bloque por el multiplicador de minado de la definición correspondiente para el jugador que mira |
| `Unbreakable`       | se carga una definición de dureza                     | La dureza propia del bloque es menor que 0                                                                    |

The One Probe muestra cada línea para cada bloque. Hwyla lee la reclamación desde el servidor, que solo la pide para los bloques que tienen una entidad de bloque, así que un bloque simple muestra su dureza pero ninguna línea de reclamación.

### Reglas de zona

*equipos*

`<namespace>/zones/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, una zona por archivo, y varios archivos se acumulan. Una zona es un área fija de una dimensión donde los jugadores no pueden romper, colocar, usar ni abrir ciertas cosas, ni volar. Es una regla estática y no necesita una reclamación.

```json
{
  "id": "rift_rules",
  "where": { "dimension": "ftb:rift", "box": [-256, -64, -207, 192, 320, 256], "claim": false },
  "except": { "creative": true, "tag": "builder" },
  "break": { "allow": ["#minecraft:logs"] },
  "place": { "deny": "all", "on": ["#mypack:altar_base"] },
  "use": { "deny": ["minecraft:ender_pearl"] },
  "open": { "allow": ["minecraft:chest"] },
  "fly": false,
  "message": "mypack.rift.nope"
}
```

`enter` y `leave` admiten el objeto, con `runs` y los miembros de script junto a él, y la función se ejecuta primero, luego el script. `when` admite un miembro `script` junto a sus claves JSON: la zona se aplica mientras el script devuelve true. Un script `when` que falla cuenta como falso, así que la zona no se aplica y el log lo nombra. Los miembros de script se detallan en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición).

```json
{
  "id": "gate_rules",
  "where": { "dimension": "minecraft:overworld", "box": [100, 0, 100, 140, 255, 140] },
  "when": { "scriptFile": "scripts/gate_open.js" },
  "enter": { "runs": "mypack:gate_enter", "scriptFile": "scripts/gate_enter.js", "args": { "gate": "north" } },
  "leave": { "scriptFile": "scripts/gate_leave.js", "include": ["scripts/common.js"] }
}
```

Un segundo archivo de zona, que mantiene las herramientas y el daño fuera de una caja para todos excepto los jugadores en modo creativo. Los jugadores en modo creativo aún pueden labrar y dañar animales allí:

```json
{
  "id": "farm_guard",
  "where": { "dimension": "minecraft:overworld", "box": [100, 0, 100, 140, 255, 140] },
  "except": { "creative": true },
  "denyToolActions": ["hoe_till", "axe_strip", "shovel_flatten"],
  "damage": { "entities": ["minecraft:cow", "minecraft:pig", "#creature"], "unlessAttackerInside": true },
  "open": { "allow": ["minecraft:chest"], "close": true }
}
```

| Clave             | Obligatorio | Valor         | Por defecto           | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| ----------------- | ----------- | ------------- | --------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `id`              | no          | texto         | el nombre del archivo | El nombre que usa el log para la zona                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `where`           | no          | objeto        | el mundo entero       | Dónde está la zona. Un jugador está en la zona cuando coinciden todos los ámbitos indicados. Mira abajo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `except`          | no          | objeto        | nadie                 | Jugadores a los que la zona deja en paz. Mira abajo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `break`           | no          | objeto        | sin regla             | Qué bloques puede romper un jugador. Mira abajo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `place`           | no          | objeto        | sin regla             | Qué bloques puede colocar un jugador, y sobre qué puede estar de pie. Mira abajo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `use`             | no          | objeto        | sin regla             | Qué ítems puede usar un jugador con un clic derecho                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `open`            | no          | objeto        | sin regla             | Qué contenedores puede abrir un jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `denyToolActions` | no          | texto o lista | ninguno               | Acciones de herramienta rechazadas dentro de la zona. En 1.12.2 funcionan `hoe_till` (una azada que convierte tierra, hierba o un camino de hierba en tierra de cultivo) y `shovel_flatten` (una pala que convierte un bloque de hierba en un camino). `axe_strip` se registra como `denies axe_strip, which 1.12.2 cannot do since logs cannot be stripped; ignoring that entry`, porque en 1.12.2 los troncos no se pueden descortezar. Los nombres no distinguen mayúsculas. El bloque que se trabaja debe estar dentro de la zona, y el jugador rechazado ve el `message` de la zona. Un valor que no es texto ni lista, una entrada que no es texto y un nombre que no es ninguno de los tres se registran en el log y se ignoran |
| `damage`          | no          | objeto        | ninguno               | Protege a las criaturas vivas de daño dentro de la zona. Mira abajo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `mobs`            | no          | objeto        | ninguno               | `{"deny": [ids o tipos]}`: las criaturas vivas de estos ids, o de tipos como `#monster`, se eliminan en cuanto aparecen o se invocan dentro de la zona, y las apariciones naturales allí se rechazan. Los mobs que ya están en el mundo se quedan. Los jugadores y `except` no influyen                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `fly`             | no          | booleano      | `true`                | `false`: una vez por segundo, un jugador dentro de la zona que vuela es bajado y pierde la capacidad de volar, salvo que esté en modo creativo o espectador, caso en que solo se corta el vuelo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `message`         | no          | texto         | `rdpl.zone.denied`    | Una clave de lang que se muestra encima de la barra de acceso rápido al jugador al que se le niega, como mucho cada dos segundos. El texto por defecto dice `No puedes hacer eso aquí`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |

| Clave de `where` | Valor                         | Qué hace                                                                                                                                                    |
| ---------------- | ----------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `dimension`      | nombre de dimensión           | Solo esta dimensión, escrita como en todo RDPL: un número, o el nombre con o sin su espacio de nombres. Sin poner: todas las dimensiones                    |
| `dimensions`     | lista de nombres de dimensión | Solo estas dimensiones, con el mismo formato de nombre. Si se omite: todas las dimensiones. Con `dimension` también, ambos deben coincidir                  |
| `environments`   | lista de nombres              | Solo donde uno de estos entornos está activo en el bloque, como en [entornos](06-the-world-1.md#entornos). Si se omite: cualquiera                          |
| `seasons`        | lista de nombres              | Solo mientras la dimensión esté en una de estas estaciones. Si se omite: cualquiera                                                                         |
| `biomes`         | lista de nombres              | Solo en estos biomas, con el nombre que se usa en todas partes, y con `#name` para un tipo de bioma. Si se omite: cualquiera                                |
| `structures`     | lista de nombres              | Solo a menos de 32 bloques de una de estas estructuras, con el nombre que aparece en `structures` de una carta. Si se omite: cualquiera                     |
| `team`           | lista de nombres de equipo    | Solo para jugadores en uno de estos equipos de marcador. Una zona con `team` no se aplica al daño sin un atacante jugador. Si se omite: todos los jugadores |
| `box`            | seis números de bloque        | `[x1, y1, z1, x2, y2, z2]`, dos esquinas opuestas en cualquier orden, ambas incluidas. El bloque que se trabaja debe estar dentro. Sin poner: sin límite    |
| `claim`          | booleano                      | `true`: solo dentro de chunks reclamados en [Chunks reclamados](#chunks-reclamados). `false` o sin poner: las reclamaciones no importan                     |

| Clave de `except` | Valor                      | Qué hace                                                                                                                                                                                      |
| ----------------- | -------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `creative`        | booleano                   | `true`: se saltan los jugadores en modo creativo                                                                                                                                              |
| `tag`             | texto                      | Se saltan los jugadores con esta etiqueta del marcador, puesta con `/tag`                                                                                                                     |
| `team`            | lista de nombres de equipo | Se omiten los jugadores en uno de estos equipos de marcador                                                                                                                                   |
| `standing`        | objeto                     | Se omiten los jugadores que lo cumplen. Usa las mismas claves que el `standing` de una puerta: `team`, `notTeam`, `anyTeam`, `tag`, `objective` con `scoreAtLeast`, `scoreOf` y `dietAtLeast` |

Cada una de `break`, `place`, `use` y `open` admite estas claves. Todas son opcionales, y una regla sin ninguna se ignora y el log lo dice.

| Clave      | Valor                  | Qué hace                                                                                                                                                                                           |
| ---------- | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `allow`    | lista de ids o nombres | Solo se permiten estos; todo lo demás se rechaza                                                                                                                                                   |
| `deny`     | lista, o `"all"`       | Estos se rechazan. `"all"` rechaza todo                                                                                                                                                            |
| `on`       | lista de ids o nombres | Solo en `place`: un bloque solo puede colocarse si el bloque de debajo es uno de estos. Se aplica encima de `allow` y `deny`, así que una colocación que las otras claves rechazan sigue rechazada |
| `close`    | booleano               | Solo `open`: también cierra un contenedor que ya está abierto. Por defecto `false`. Mira abajo                                                                                                     |
| `entities` | booleano               | Solo `open` y `break`: la regla también juzga las entidades por su id de entidad, como `minecraft:chest_minecart`, con `modid:*` para un espacio de nombres. Por defecto `false`. Véase abajo      |

Una entrada es un id de bloque o ítem como `minecraft:chest`, un id con valor de daño como `minecraft:log:2`, un id que termina en `*` para un espacio de nombres entero como `minecraft:*`, o `#nombre` para un nombre del diccionario de minerales, ya que 1.12.2 no tiene etiquetas. Un nombre del diccionario de minerales que nada registra se registra como error y no coincide con nada. `break`, `place` y `open` coinciden con bloques, `use` coincide con el ítem en la mano del jugador, y `on` coincide con el bloque de debajo.

**`open`** nombra los contenedores por el bloque del contenedor que se pulsó, ya que 1.12.2 no tiene nombres de contenedor, y el log lo indica cuando una zona tiene una regla `open`. La regla solo se aplica a un bloque que guarda objetos (un cofre, un horno, una tolva), a una mesa de crafteo o a un yunque. Cualquier otro bloque nunca es rechazado por `open`, sea lo que sea lo que liste `allow`. Un bloque de portal del pack cuenta como uno que guarda objetos, así que una lista `open` también lo detiene. Un clic rechazado no hace nada, así que el contenedor nunca se abre.

**`entities`** hace que la regla juzgue también las entidades además de los bloques; si se omite o es `false`, las entidades nunca se juzgan. En `open`, un clic derecho sobre una entidad que guarda objetos (un mob con almacenamiento, un cohete, una vagoneta con cofre, un caballo) se rechaza cuando la lista rechaza su id de entidad, y ese mismo rechazo impide que un clic agachado abra un mob de almacenamiento o que un cubo se vierta en él. En `break`, golpear cualquier entidad se rechaza cuando la lista rechaza su id de entidad, que es como una zona mantiene a salvo los cohetes y la carga. `allow` lista los ids que siguen permitidos, `deny` los ids que se rechazan, y `"all"` rechaza toda entidad. El `message` de la zona se muestra al jugador.

**`use`** rechaza solo el ítem. Un clic derecho sobre un bloque con un ítem rechazado sigue activando el bloque, como pulsar un botón. El bloque bajo el clic no forma parte de la regla.

**`damage`** rechaza el daño a las criaturas vivas listadas mientras están dentro de la zona, sea cual sea la posición del atacante. El bloque propio de la entidad es lo que se comprueba contra `where`. Una entrada de `entities` es un id de entidad como `minecraft:pig`, con o sin el espacio de nombres `minecraft:`, o un tipo: `#monster`, `#creature`, `#ambient`, `#water_creature` o `#skeleton`. El daño que funciona a través del modo creativo, como el vacío o `/kill`, nunca se rechaza. Un jugador que ataca y coincide con `except` nunca se rechaza, así que una zona que exceptúa a los jugadores creativos deja sus ataques funcionando. Un atacante rechazado que es un jugador ve el `message` de la zona; los demás atacantes se detienen sin mensaje. Un `damage` que no es un objeto, un `entities` que no es una lista, un tipo que no es uno de los cinco, una entrada que no es texto, o una lista `entities` sin nada utilizable se registra en el log y el `damage` se ignora.

| Clave de `damage`      | Obligatorio | Valor               | Por defecto | Qué hace                                                                                                            |
| ---------------------- | ----------- | ------------------- | ----------- | ------------------------------------------------------------------------------------------------------------------- |
| `entities`             | sí          | lista de ids, tipos | ninguno     | Las criaturas vivas que protege la zona                                                                             |
| `unlessAttackerInside` | no          | booleano            | `false`     | `true`: se permite el daño de un atacante que también está dentro de la zona, y solo se rechaza el daño desde fuera |
| `allowNoAttacker`      | no          | booleano            | `false`     | `true`: se permite el daño sin atacante, como una caída, el fuego o la lava. `false`: también se rechaza            |

Un valor de `unlessAttackerInside` o `allowNoAttacker` que no sea `true` ni `false` se registra en el log y cuenta como `false`.

**`close`** hace que `open` juzgue más que el bloque pulsado. Con ella, un contenedor que un jugador abrió pulsando un bloque fuera de la zona se cierra otra vez de inmediato mientras el jugador está dentro de la zona, si la regla `open` rechaza ese bloque. El jugador ve el `message` de la zona. Sin ella, solo decide el bloque pulsado. `close` se lee solo en `open` y cuenta como `false` salvo que sea `true` o `false`, lo que se registra en el log en otro caso. Cierra los contenedores abiertos al pulsar un bloque, no los que se abren de otra forma.

Un archivo de zona sin ninguna de `break`, `place`, `use`, `open`, `damage`, `mobs`, `denyToolActions` o `fly: false` se ignora, y el log lo indica. Un `where.box` con un número de valores distinto de seis se registra en el log como `gives a box of N numbers, it needs 6 (x1, y1, z1, x2, y2, z2), ignoring the zone`, y la zona no se carga.

**Quién está en la zona.** `break`, `place` y `open` miran el bloque que se rompe, coloca o pulsa, así que un jugador fuera no puede trabajar bloques dentro de la zona, y uno dentro sí puede trabajar bloques fuera. `use` sobre un bloque funciona igual, mientras que `use` en el aire y `fly` miran el bloque en el que está el jugador. Una zona sin `where` cubre a todos en el mundo. Los jugadores que coinciden con `except` nunca son rechazados ni bajados.

**Vuelo.** `fly: false` solo desactiva el vuelo. Un jugador que sale de la zona conserva el vuelo desactivado hasta que algo más se lo conceda de nuevo, como el modo creativo o un comando.

Sin archivo no se restringe nada. El log imprime `Loaded N zone(s)` cuando se cargan los archivos, y `/rdplserver reload` los vuelve a cargar.

## Puntuación

*modos de juego*

`<namespace>/scoring/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Cada archivo es un objetivo.

Un objetivo es un objetivo real en el marcador propio del juego, así que `/scoreboard players list` lo lee y conserva sus puntuaciones al guardar. `criterion` es lo que el juego cuenta por sí mismo: `dummy` para una puntuación que solo mueve este pack, o `deathCount`, `playerKillCount`, `totalKillCount`, `health`, o cualquier nombre `stat.` o `achievement.` que el juego conozca.

```json
{
  "name": "kaboom",
  "displayName": "Kills",
  "criterion": "dummy",
  "render": "integer",
  "individuals": true,
  "carries": false,
  "awardsTo": "wins",
  "display": "sidebar",
  "teamTotals": true,
  "tiebreak": true,
  "points": {
    "kill": { "mypack:zombie_a": 1, "mypack:zombie_b": 1 },
    "death": -1,
    "revive": 2,
    "raid": true,
    "order": true,
    "ownKill": -1
  },
  "opens": {
    "by": "leader",
    "lobby": "0,64,0",
    "says": "Waiting for {leader} to start the round",
    "leaderSays": "Type /rdpl round start",
    "lobbyJoins": true,
    "joinsSays": "Round is in progress, you can join after it ends"
  },
  "ends": {
    "afterMinutes": 10,
    "atScore": 50,
    "afterRounds": 5,
    "lastStanding": true,
    "outSays": "You are out until the round ends",
    "locksTeams": true,
    "resets": true,
    "intermissionSeconds": 10,
    "intermissionSays": "Round cooldown {seconds}",
    "startsSays": "Round starting in {seconds}"
  },
  "results": {
    "card": true,
    "title": "Final standings",
    "icon": "minecraft:tnt",
    "seconds": 15,
    "image": "mypack:textures/gui/result.png",
    "background": "1E2630"
  }
}
```

### El objetivo

*puntuación*

| Ajuste        | Tipo     | Por defecto            | Qué hace                                                                                                                                                                                                                                                                                                                               |
| ------------- | -------- | ---------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | texto    | el nombre del archivo  | El nombre del objetivo en el marcador, de 1 a 16 caracteres                                                                                                                                                                                                                                                                            |
| `displayName` | texto    | el nombre              | Lo que se muestra a los jugadores en lugar del nombre                                                                                                                                                                                                                                                                                  |
| `criterion`   | texto    | `dummy`                | Lo que el juego cuenta por sí mismo. Uno desconocido se rechaza con una línea que lo indica                                                                                                                                                                                                                                            |
| `display`     | texto    | vacío                  | `sidebar`, `list`, `belowName` o `sidebar.team.<color>`. Vacío no lo muestra en ningún sitio; no hay una pantalla de marcador que abrir                                                                                                                                                                                                |
| `render`      | texto    | el propio del criterio | `integer` o `hearts`                                                                                                                                                                                                                                                                                                                   |
| `teamTotals`  | booleano | `true`                 | `true`: los puntos se anotan en una fila con el nombre del equipo del miembro. `false`: no se anotan en esa fila                                                                                                                                                                                                                       |
| `individuals` | booleano | `false`                | `true`: los puntos se anotan también en una fila del propio miembro. `false`: no se anotan en esa fila                                                                                                                                                                                                                                 |
| `carries`     | booleano | `false`                | `true`: el objetivo sobrevive a un reinicio del mapa en lugar de borrarse con él. Un recuento de rondas ganadas de una partida es un ejemplo. `false`: el objetivo se borra con el mapa                                                                                                                                                |
| `awardsTo`    | texto    | vacío                  | Otro objetivo al que este concede un punto cuando termina, para el bando que iba en cabeza. Una clasificación igualada no concede nada                                                                                                                                                                                                 |
| `tiebreak`    | booleano | `false`                | `true`: una ronda que termina con empate en cabeza sortea uno de los bandos empatados con el azar del mundo, registra el sorteo y lo premia como de costumbre. Una partida, un objetivo sin `awardsTo`, sortea igual y nombra al bando sorteado al principio de sus resultados. `false`: una ronda empatada no nombra a ningún ganador |

### Puntos

*puntuación*

| Ajuste              | Tipo     | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                                                         |
| ------------------- | -------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `points.kill`       | objeto   | vacío       | Id de entidad a puntos, acreditados al bando del autor de la muerte. `minecraft:player` puntúa la muerte de un jugador; `entity@rank`, como `minecraft:zombie@brute`, puntúa solo la de un mob de ese rango                                                                                                                                      |
| `points.kill` keys  | texto    | ninguno     | Además de `id` e `id@rank`, una clave puede ser un tipo (`#monster`, `#creature`, `#ambient` o `#water_creature`), que puntúa cualquier mob de ese tipo, o `*`, que puntúa cualquier entidad. Una baja toma la clave más específica que encaja: `id@rank`, luego `id`, luego el tipo y luego `*`. Si se omite, solo puntúan los ids y los rangos |
| `points.dimensions` | lista    | todas       | Ids de dimensión que puntúan. Los puntos por una baja, una muerte, una reanimación, un asalto o una orden de trabajo solo cuentan cuando ocurren en una de ellas. Si se omite o está vacía, todas las dimensiones puntúan                                                                                                                        |
| `points.death`      | entero   | `0`         | Puntos cada vez que muere un miembro, muera como muera. Puede ser negativo                                                                                                                                                                                                                                                                       |
| `points.revive`     | entero   | `0`         | Puntos para el miembro que reanima a un compañero caído, abonados a quien reanima. Pueden ser negativos                                                                                                                                                                                                                                          |
| `points.raid`       | booleano | `false`     | `true`: recoge los `points` de cada [asalto](#asaltos) ganado: cada jugador al alcance recibe esa cantidad en la fila de su bando y, con `individuals`, también en la suya. `false`: los asaltos no dan puntos                                                                                                                                   |
| `points.order`      | booleano | `false`     | `true`: recoge los `points` de cada [orden de trabajo](05-creatures-and-hazards-2.md#órdenes-de-trabajo) cumplida: cada jugador recompensado recibe esa cantidad en la fila de su bando y, con `individuals`, también en la suya. `false`: las órdenes de trabajo no dan puntos                                                                  |
| `points.ownKill`    | entero   | `0`         | Puntos por matar a alguien del propio bando del autor, en lugar del valor de `kill`. 0 no puntúa nada por ello; un número negativo es una penalización                                                                                                                                                                                           |

`points` es lo que este mod añade a lo que cuenta el juego, alimentado en el mismo objetivo para que `/scoreboard` lo siga leyendo. `kill` vale tantos puntos por cada id de entidad abatida, acreditados al bando del autor; `death` vale tantos cada vez que muere un miembro de un bando, y puede ser negativo. Con `teamTotals` los puntos se anotan en una fila con el nombre del equipo, que es lo que permite que la barra lateral muestre cuatro bandos en lugar de una fila por cada mob. `individuals` añade además una fila por miembro, y está en `false` por defecto porque una fila por UUID de mob se lee como ruido.

### Cómo termina una ronda

*puntuación*

| Ajuste              | Tipo     | Por defecto                        | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------- | -------- | ---------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ends.atScore`      | entero   | `0`                                | La partida termina en el momento en que un bando alcanza esto. 0 nunca termina por puntuación                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `ends.watchesBoard` | booleano | `false`                            | `true`: el objetivo se lee una vez por segundo, así que una puntuación subida por `/scoreboard`, una función, `setScore` o un criterio también termina la partida en `atScore`. `false`: solo se comprueban los puntos que acredita este mod                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `ends.afterMinutes` | entero   | `0`                                | La partida termina pasados estos minutos. 0 nunca termina por tiempo                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `ends.afterRounds`  | entero   | `0`                                | Para un objetivo al que otro concede con `awardsTo`: la partida termina cuando se han concedido en total tantas rondas, las haya ganado quien sea. 0 nunca termina por rondas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `ends.lastStanding` | booleano | `false`                            | `true`: la ronda termina cuando solo queda en pie un bando. Los bandos en juego son los que tienen un jugador o un mob vivo cuando se abre la ronda, dos como mínimo; un jugador que muere queda fuera, de vuelta como espectador hasta que acabe la ronda, y un bando cuyos jugadores están todos fuera o ausentes y cuyos mobs están todos muertos ha caído. El bando que queda en pie se lleva la ronda, y `awardsTo` la registra para ese bando sea cual sea la puntuación. Con `resets` y `opens.by: leader` la partida vuelve entonces al vestíbulo. El `standIn` de un bando no se invoca de nuevo mientras se juega una ronda así. `false`: la ronda no termina cuando solo queda en pie un bando |
| `ends.outSays`      | texto    | `You are out until the round ends` | Lo que se dice a un jugador eliminado. Vacío no dice nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `ends.locksTeams`   | booleano | `true`                             | `true`: unirse a un bando mientras se juega una ronda espera hasta que acabe la ronda, de modo que nadie entra a mitad de una ronda puntuada. `false`: un jugador puede unirse a un bando a mitad de una ronda y caer en una ronda puntuada a medias                                                                                                                                                                                                                                                                                                                                                                                                                                                      |

`ends` termina la partida, ya sea en el momento en que un bando alcanza `atScore` o una vez pasados `afterMinutes`. La clasificación se muestra entonces, ordenada por el propio juego: como chat, o como tarjeta si `results` la pide. A un jugador sin este mod se le dice la misma clasificación en líneas de chat, así que nadie se queda sin resultado. Con `resets`, ese final es el de una ronda: la clasificación permanece durante `intermissionSeconds` mientras una cuenta atrás se muestra en la barra de acción, el mapa se reinicia al estado de bienvenida y la siguiente ronda se abre tras una cuenta de cinco segundos. `awardsTo` entrega la ronda al bando que iba en cabeza, en un objetivo que `carries` a través del reinicio. Un objetivo arrastrado puede terminar por sí solo -- `atScore` para una serie al mejor de, `afterRounds` para una cantidad fija -- y su clasificación se borra en el reinicio posterior, de modo que se abre una partida nueva.

### Barra de jefe de la ronda

*puntuación*

```json
{
  "name": "kaboom",
  "criterion": "dummy",
  "ends": { "afterMinutes": 10 },
  "bossBar": {
    "name": "Kaboom",
    "color": "blue",
    "style": "notched_10",
    "background": { "texture": "mymod:textures/gui/boss_back.png", "width": 182, "height": 19, "x": 0, "y": 0 }
  }
}
```

| Ajuste               | Tipo   | Por defecto                   | Qué hace                                                                                                                                                                                                                                                                         |
| -------------------- | ------ | ----------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `bossBar`            | objeto | ninguno                       | Muestra una barra de jefe a todos los jugadores mientras la ronda está en marcha                                                                                                                                                                                                 |
| `bossBar.name`       | texto  | el `displayName` del objetivo | El título de la barra                                                                                                                                                                                                                                                            |
| `bossBar.color`      | texto  | `purple`                      | `pink`, `blue`, `red`, `green`, `yellow`, `purple` o `white`                                                                                                                                                                                                                     |
| `bossBar.style`      | texto  | `progress`                    | `progress`, `notched_6`, `notched_10`, `notched_12` o `notched_20`                                                                                                                                                                                                               |
| `bossBar.background` | objeto | ninguno                       | Una textura dibujada detrás de la barra y su título: `texture` (`namespace:ruta.png`, obligatoria), `width` y `height` (por defecto 182 y la altura de la fila de la barra), `x` e `y` (desplazamiento desde la esquina superior izquierda de la fila del título, por defecto 0) |

La barra aparece cuando empieza la ronda y desaparece cuando termina. Con `ends.afterMinutes` se vacía a medida que se agota el tiempo. Si no, con `ends.atScore`, se llena a medida que el bando que va en cabeza se acerca a esa puntuación. Con ninguno de los dos se mantiene llena. Un `color` o `style` desconocido se registra en el log y se usa el valor por defecto.

### Entre rondas

*puntuación*

| Ajuste                     | Tipo     | Por defecto                   | Qué hace                                                                                                                                                                                            |
| -------------------------- | -------- | ----------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `ends.resets`              | booleano | `false`                       | `true`: al terminar la ronda se reinicia el mapa, como describen `resetSays` y los demás ajustes de reinicio, y luego se abre una ronda nueva. `false`: el mapa no se reinicia al terminar la ronda |
| `ends.intermissionSeconds` | entero   | `10`                          | Cuánto permanece la clasificación entre el final y el reinicio                                                                                                                                      |
| `ends.intermissionSays`    | texto    | `Round cooldown {seconds}`    | Se muestra en la barra de acción cada segundo del intermedio tras terminar una ronda, con `{seconds}` contando hacia atrás hasta el reinicio. Vacío no muestra nada                                 |
| `ends.startsSays`          | texto    | `Round starting in {seconds}` | Se muestra en la barra de acción durante la cuenta de cinco segundos que abre la siguiente ronda tras el reinicio, con `{seconds}` contando hacia atrás. Vacío no muestra nada                      |

### El vestíbulo

*puntuación*

Los ajustes del objeto `opens` deciden cuándo empieza una ronda y dónde esperan los jugadores hasta entonces.

| Ajuste             | Tipo     | Por defecto                                        | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------------ | -------- | -------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `opens.by`         | texto    | `auto`                                             | `auto` abre la siguiente ronda por sí solo, cinco segundos después del reinicio. `leader` mantiene la partida en un vestíbulo: tras el reinicio, y cuando el mundo se carga por primera vez, no se puntúa nada y no corre ningún reloj, los bandos pueden unirse y abandonarse libremente, y la ronda solo se abre cuando el líder de un bando, o un operador, ejecuta `/rdpl round start`, y no mientras alguien siga leyendo la introducción al mundo; entonces corre la cuenta de cinco segundos, se hacen los sorteos y cada bando se coloca en su `spawn`. Mientras el mundo espera, hasta que termina la cuenta de cinco segundos, los jugadores se quedan donde están y no pueden romper, colocar, usar, golpear ni soltar nada ni reciben daño, y se les muestra la línea de espera cuando lo intentan, y todo lo demás que está vivo permanece quieto: sin IA, sin movimiento. Los comandos siguen funcionando, así que se puede entrar en los bandos y empezar la ronda |
| `opens.says`       | texto    | `Waiting for {leader} to start the round`          | Se muestra a media pantalla, como la bienvenida, a cada jugador que no lidera: cuando llegan al vestíbulo tras la introducción, una vez que se ha mostrado la bienvenida; cuando el vestíbulo se abre de nuevo tras una ronda; siempre que cambia, al llegar o irse un líder; y cuando intentan algo que el vestíbulo rechaza. `{leader}` son los líderes de todos los bandos, o `a leader` mientras nadie lidera. Vacío no muestra nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `opens.leaderSays` | texto    | `Type /rdpl round start`                           | Se muestra del mismo modo y en los mismos momentos a un jugador que lidera un bando, en lugar de `opens.says`. Vacío no muestra nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `opens.lobby`      | texto    | ninguno                                            | `x,y,z` en el Overworld, o `dimension:x,y,z` en otro mundo, como `-1:0,64,0`, donde todos esperan mientras el vestíbulo está activo: todos los jugadores, y todos los mobs vivos de un bando, se colocan en un anillo alrededor de ese punto, cada uno mirando a su centro, de modo que se quedan mirándose unos a otros. A cada uno se le da un arco tan ancho como él más dos bloques, de modo que ninguno se solapa con otro, y el anillo crece según llegan más; se vuelve a disponer siempre que alguien se une a él o lo deja. La altura es el suelo sobre el que están, buscado en un margen de tres bloques arriba o abajo. Los jugadores y los mobs pasan a ese mundo y vuelven directamente, sin construir ningún portal. Cuando se abre la ronda, los jugadores van al `spawn` de su bando, y un mob que sigue en pie vuelve a donde estaba, en su propio mundo                                                                                                        |
| `opens.lobbyJoins` | booleano | `false`                                            | `true`: coloca en el vestíbulo, como espectador, a un jugador que inicia sesión a mitad de ronda hasta que la ronda termina, en lugar de donde cerró sesión. `false`: vuelve a donde cerró sesión. Requiere `opens.lobby`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `opens.joinsSays`  | texto    | `Round is in progress, you can join after it ends` | Lo que se les dice. Vacío no dice nada                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

### Reiniciar una ronda

*puntuación*

```json
{
  "name": "wall",
  "opens": { "by": "leader" },
  "ends": { "lastStanding": true, "resets": true },
  "reset": {
    "lead": "now",
    "players": "vote",
    "teams": ["miners", "raiders"],
    "passPercent": 51,
    "voteSeconds": 30,
    "cooldownSeconds": 60,
    "leadSays": "{player} reset the round",
    "voteSays": "{player} calls a vote to reset the round: /rdpl round vote yes or no, {seconds} seconds",
    "tallySays": "Reset the round? {yes} yes, {no} no, {seconds}",
    "passSays": "The vote passed, so the round is reset",
    "failSays": "The vote failed, so the round goes on"
  }
}
```

| Ajuste                  | Tipo   | Por defecto                                                                               | Qué hace                                                                                                                                                                                                                                                                                                                                                       |
| ----------------------- | ------ | ----------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `reset.lead`            | texto  | `none`                                                                                    | Lo que hace `/rdpl round reset` por el líder de un bando mientras se juega una ronda. `now` termina la ronda al instante y reinicia el mapa; `vote` convoca una votación en su lugar; `none` no da al líder voz propia, así que el líder convoca una votación como cualquier otro jugador donde `players` lo permita. Un operador siempre reinicia al instante |
| `reset.players`         | texto  | `none`                                                                                    | `vote` deja que un jugador de cualquier bando convoque una votación con `/rdpl round reset`. `none` deja el reinicio en manos del líder                                                                                                                                                                                                                        |
| `reset.teams`           | lista  | vacío                                                                                     | Los bandos cuyos jugadores pueden convocar una votación. Vacío es todos los bandos                                                                                                                                                                                                                                                                             |
| `reset.passPercent`     | entero | `51`                                                                                      | La proporción de votantes, de 1 a 100, que deben votar sí para que se reinicie la ronda. `51` es más de la mitad, `100` es todos                                                                                                                                                                                                                               |
| `reset.voteSeconds`     | entero | `30`                                                                                      | Cuánto dura una votación, cinco segundos como mínimo. Se cierra antes en cuanto el resultado es seguro                                                                                                                                                                                                                                                         |
| `reset.cooldownSeconds` | entero | `60`                                                                                      | Cuánto tiempo tras una votación fallida hasta que se puede convocar otra. Un líder con `now` no se ve frenado por ello                                                                                                                                                                                                                                         |
| `reset.leadSays`        | texto  | `{player} reset the round`                                                                | Se dice a todos cuando la ronda se reinicia al instante, siendo `{player}` quien la reinició. Vacío no dice nada                                                                                                                                                                                                                                               |
| `reset.voteSays`        | texto  | `{player} calls a vote to reset the round: /rdpl round vote yes or no, {seconds} seconds` | Se dice a todos cuando se convoca una votación, siendo `{player}` quien la convocó. Vacío no dice nada                                                                                                                                                                                                                                                         |
| `reset.tallySays`       | texto  | `Reset the round? {yes} yes, {no} no, {seconds}`                                          | Se muestra en la barra de acción cada segundo de una votación, con `{seconds}` contando hacia atrás. Vacío no muestra nada                                                                                                                                                                                                                                     |
| `reset.passSays`        | texto  | `The vote passed, so the round is reset`                                                  | Se dice a todos cuando una votación se aprueba. Vacío no dice nada                                                                                                                                                                                                                                                                                             |
| `reset.failSays`        | texto  | `The vote failed, so the round goes on`                                                   | Se dice a todos cuando una votación fracasa. Vacío no dice nada                                                                                                                                                                                                                                                                                                |

Los corazones ganados desde el archivo de corazones de un pack normalmente sobreviven a un reinicio. Pon `keepOnRound` en `false` en el archivo de corazones ([Recompensas de salud máxima](05-creatures-and-hazards-1.md#recompensas-de-salud-máxima)) y los recuentos ganados y las comidas consumidas de cada jugador conectado vuelven a 0 cuando se reinicia la ronda y otra vez cuando empieza la siguiente.

Un reinicio corta la ronda por donde va. La clasificación se muestra bajo `The round was reset`, nadie recibe la ronda, el intermedio cuenta hacia atrás y el mapa se reinicia como si la ronda hubiera terminado con `ends.resets`, de vuelta al vestíbulo donde `opens.by` es `leader`. Funciona tanto si la ronda llegaría a terminar por sí sola como si no, pero no en el vestíbulo, ni durante la cuenta que abre una ronda, ni una vez que la ronda ha terminado y su reinicio está en camino; una votación que siga en curso entonces se descarta.

Todos los jugadores conectados de un bando votan, sea cual sea su bando, con `/rdpl round vote yes` o `no`, y pueden cambiar su voto mientras dura. Quien convoca la votación ha votado sí, y un jugador que no ha votado cuando se acaba el tiempo cuenta como no. En un pack con bandos, un jugador sin ninguno ni convoca ni vota; en un pack sin bandos, lo hacen todos los jugadores conectados. Se usa el primer archivo de puntuación cuyo `reset` permite reiniciar a alguien.

### Resultados

*puntuación*

| Ajuste               | Tipo     | Por defecto            | Qué hace                                                                                           |
| -------------------- | -------- | ---------------------- | -------------------------------------------------------------------------------------------------- |
| `results.card`       | booleano | `false`                | `true`: muestra la clasificación como tarjeta en lugar de como chat. `false`: se muestra como chat |
| `results.title`      | texto    | el nombre y `results`  | El encabezado de la tarjeta                                                                        |
| `results.icon`       | texto    | vacío                  | Un ítem dibujado en la tarjeta, p. ej. `minecraft:tnt`                                             |
| `results.image`      | texto    | vacío                  | Una imagen dibujada en la tarjeta en lugar de un ítem                                              |
| `results.background` | texto    | un gris pizarra oscuro | El color de fondo de la tarjeta                                                                    |
| `results.seconds`    | entero   | `8`                    | Cuánto permanece la tarjeta, al menos un segundo                                                   |

### Turnos

*puntuación*

```json
{
  "name": "duel",
  "displayName": "Duel",
  "turns": {
    "order": "lowestFirst",
    "seconds": 45,
    "gapSeconds": 3,
    "held": "frozen",
    "endsAtScore": 10,
    "cycles": 5,
    "mobTypes": ["minecraft:zombie"],
    "mobTags": ["pawn"],
    "starts": ["mypack:your_turn"],
    "ends": ["mypack:turn_over"]
  }
}
```

| Ajuste              | Tipo     | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                      |
| ------------------- | -------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `turns.order`       | texto    | `fixed`     | Quién juega cuándo, fijado al empezar cada vuelta. `fixed` mantiene el orden en que se vieron los bandos por primera vez, `random` baraja cada vuelta, `lowestFirst` empieza por la puntuación más baja en este objetivo y `lastWinner` empieza por el bando que ganó la última ronda, el resto en orden fijo |
| `turns.seconds`     | entero   | `60`        | Cuánto dura un turno, al menos un segundo                                                                                                                                                                                                                                                                     |
| `turns.gapSeconds`  | entero   | `3`         | Una pausa entre turnos mientras todos los bandos esperan. 0 sigue sin pausa                                                                                                                                                                                                                                   |
| `turns.held`        | texto    | `frozen`    | Cómo espera un jugador su turno: `frozen` lo deja quieto y le impide golpear, picar, construir, usar o soltar, como hace el vestíbulo; `spectator` o `adventure` lo pone en ese modo de juego hasta su turno y luego le devuelve el suyo                                                                      |
| `turns.endsAtScore` | entero   | `0`         | Los turnos terminan, y la ronda con ellos, en cuanto un bando alcanza esta puntuación en el objetivo. 0 nunca termina por puntuación                                                                                                                                                                          |
| `turns.cycles`      | entero   | `0`         | Los turnos terminan, y la ronda con ellos, tras este número de vueltas; una vuelta es un turno para cada bando en juego. 0 sigue hasta que otra cosa termine la ronda                                                                                                                                         |
| `turns.starts`      | lista    | vacío       | Ids de carta que se muestran a los jugadores de un grupo cuando empieza su turno. Véase [Cartas](#tarjetas)                                                                                                                                                                                                   |
| `turns.ends`        | lista    | vacío       | Ids de carta que se muestran a los jugadores de un grupo cuando termina su turno                                                                                                                                                                                                                              |
| `turns.mobTags`     | lista    | vacío       | Etiquetas de marcador que meten en los turnos a un mob sin equipo, un grupo por etiqueta                                                                                                                                                                                                                      |
| `turns.skipDead`    | booleano | `false`     | `true`: un bando cuyo jugador está muerto se salta en los turnos hasta que reaparezca, en lugar de conservar el turno. `false`: solo se salta a un jugador derribado o en modo espectador                                                                                                                     |
| `turns.mobTypes`    | lista    | vacío       | Ids de entidad que meten en los turnos a un mob sin equipo, con un grupo por id. Las piezas de un juego de tablero nunca se cuentan como mobs                                                                                                                                                                 |

`turns` hace que los bandos jueguen por turnos mientras dura una ronda. Cada equipo es un bando; sin equipos, cada jugador es un bando propio, y un mob de un equipo va con él. Mientras un bando tiene su turno, todos los demás esperan: sus jugadores como indique `held`, sus mobs congelados igual que los retiene el vestíbulo. Se salta un bando sin nadie en juego o con todos sus jugadores eliminados.

Cada turno se anuncia en el chat y su reloj cuenta atrás en la barra de acción. Al bando que tiene el turno se le avisa en el chat con un sonido cuando quedan 10 segundos y otra vez a los 3. `/rdplserver game pass`, o un clic derecho con un ítem que tenga `passesTurn`, termina un turno antes de tiempo: un jugador solo pasa el turno de su propio bando, y un bloque de comandos o la consola pasan el de quien esté jugando.

Terminar por `endsAtScore` o `cycles` termina la ronda como cualquier otro final: se muestra la clasificación, se aplican `awardsTo` y `tiebreak`, y `ends.resets` reinicia el mapa. Solo el primer archivo de puntuación con `turns` juega por turnos. Los textos son las claves `turn`, `turnclock`, `turnwarn`, `turnout`, `turnpass`, `turngap`, `notturn` y `noturns`, que el `says` de un archivo de dados puede cambiar.

## Asaltos

*modos de juego*

`<namespace>/raids/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Cada archivo es un asalto.

Un asalto es el que tiene el juego a partir de 1.14, construido sobre las aldeas que 1.12.2 ya mantiene. Comienza cuando un jugador con el efecto `omen` está dentro de una aldea: se le quita el efecto y aparece una barra de jefe para todos los jugadores a menos de `reach` del centro de la aldea. Tras `waveDelay` ticks llega la primera oleada en un anillo alrededor de la aldea y avanza hacia el centro, atacando jugadores, aldeanos y gólems de hierro por el camino. Los saqueadores nunca se hieren ni se fijan como objetivo entre sí, así que una flecha perdida o un golpe entre dos de ellos no hace nada. La barra muestra la salud que le queda a la oleada, y cuenta los saqueadores cuando quedan dos o menos. Cuando una oleada desaparece, la siguiente espera `waveDelay` ticks. Cuando desaparece la última oleada y nada ha vuelto en dos segundos, el asalto se gana; cuando todos los aldeanos han muerto o la propia aldea ha desaparecido tras llegar una oleada, se pierde. En cualquier caso la barra lo indica durante treinta segundos, y la función correspondiente se ejecuta como cada jugador al alcance.

Un asalto en curso se guarda con el mundo, y sus saqueadores retoman la marcha tras una recarga. Se detiene sin final en pacífico, tras `timeout` ticks, o cuando ningún punto alrededor de la aldea puede acoger una oleada. Una aldea solo cuenta una vez que un aldeano ha encontrado sus puertas, así que un asalto necesita una aldea que el juego haya detectado. Un [entorno](06-the-world-1.md#entornos) también puede iniciar asaltos con un reloj y cambiar sus oleadas y puntos.

Mientras una oleada está sobre la aldea, sus aldeanos corren a refugiarse en la puerta más cercana que conoce la aldea y se quedan allí. Los saqueadores derriban las puertas de madera que encuentran en su camino para llegar a ellos, doce segundos por puerta, en dificultad normal y difícil mientras `mobGriefing` esté en `true`; las puertas de hierro resisten. Un bloque de tipo `bell` es una campana de aldea esté donde esté, y suena como describe [Campanas](03-blocks-and-items-1.md#campanas); el `bell` del asalto nombra cualquier otro bloque que haya que hacer sonar como tal. Todas las campanas de la aldea suenan cuando llega una oleada, y un bloque nombrado suena también cuando un jugador lo usa: los aldeanos a menos de 48 bloques se esconden durante quince segundos y los saqueadores a menos de 48 bloques brillan durante tres. Nada genera una campana. Un pack que quiera una define el bloque, lo incluye en una estructura NBT y coloca esa estructura en la aldea, como parcela o como sustituto del pozo, de modo que la campana esté donde viven los aldeanos.

```json
{
  "omen": "mypack:bad_omen",
  "bossBar": { "name": "Raid", "color": "red", "style": "notched_10" },
  "waveDelay": 300,
  "spawnDistance": 32,
  "sound": "mypack:raid_horn",
  "wins": "mypack:raid_won",
  "loses": "mypack:raid_lost",
  "points": 10,
  "loot": "mypack:raid_reward",
  "anywhere": true,
  "reach": 96,
  "timeout": 48000,
  "bell": "mypack:village_bell",
  "starts": "mypack:raid_begins",
  "onWave": "mypack:raid_wave_cheer",
  "waveLoot": "mypack:wave_reward",
  "when": { "gameMode": "survival" },
  "waves": [
    [ { "entity": "minecraft:vindication_illager", "count": 2 }, { "entity": "mypack:raider", "count": { "min": 1, "max": 3 } } ],
    [ { "entity": "minecraft:evocation_illager" }, { "entity": "minecraft:vindication_illager", "count": 4 } ]
  ]
}
```

### El asalto

*asaltos*

`starts`, `onWave`, `wins` y `loses` admiten el objeto: `runs` nombra la función, y `scriptFile` o `script`, `args` e `include` van junto a él. Primero se ejecuta la función y luego el script. Los miembros de script se detallan en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición).

```json
{
  "starts": { "runs": "mypack:raid_begins", "scriptFile": "scripts/raid_begins.js", "args": { "tier": 2 } },
  "wins": { "scriptFile": "scripts/raid_won.js", "include": ["scripts/raid_common.js"] }
}
```

| Ajuste          | Tipo                     | Por defecto          | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| --------------- | ------------------------ | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`      | lista de cadenas         | ninguno              | Ids de mod, espacios de nombres de pack u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                                                                                                                                                                        |
| `omen`          | nombre de efecto         | ninguno, obligatorio | El efecto que inicia el asalto cuando su portador está dentro de una aldea. Sirve cualquier efecto registrado, incluida una poción propia del pack                                                                                                                                                                                                                                                                                          |
| `name`          | texto                    | `Raid`               | El título de la barra de jefe                                                                                                                                                                                                                                                                                                                                                                                                               |
| `color`         | texto                    | `red`                | El color de la barra: `pink`, `blue`, `red`, `green`, `yellow`, `purple` o `white`                                                                                                                                                                                                                                                                                                                                                          |
| `bossBar`       | objeto                   | ninguno              | La barra de jefe: `name`, `color`, `style` y `background`, como el `bossBar` de una criatura. Un `name` o un `color` omitido recurre al `name` y al `color` de arriba, y un `style` omitido es `notched_10`                                                                                                                                                                                                                                 |
| `waves`         | lista de oleadas         | ninguno, obligatorio | Cada oleada es una lista de grupos, y las oleadas llegan en orden                                                                                                                                                                                                                                                                                                                                                                           |
| `anywhere`      | booleano                 | `false`              | `true`: el augurio también inicia este asalto en un jugador que no está cerca de ninguna aldea, centrado en él. Ese asalto, y el iniciado con `/rdplserver raid`, no necesita aldea: no se puede perder, solo termina en victoria o tras `timeout`, y hace sonar cada campana a menos de 32 bloques del centro. Los puntos y el botín se entregan como en cualquier otro asalto. `false`: el augurio inicia asaltos solo cerca de una aldea |
| `waveDelay`     | entero                   | `300`                | Ticks antes de la primera oleada, y entre el final de una oleada y la siguiente                                                                                                                                                                                                                                                                                                                                                             |
| `spawnDistance` | entero                   | `32`                 | A qué distancia del centro de la aldea llega una oleada. Los primeros intentos son al doble de esto, luego a esta distancia y luego dentro de la aldea                                                                                                                                                                                                                                                                                      |
| `reach`         | entero                   | `96`                 | Los jugadores a esta cantidad de bloques del centro o menos ven la barra, y la función final se ejecuta como ellos. Un saqueador que se aleje dieciséis bloques más allá deja el asalto                                                                                                                                                                                                                                                     |
| `timeout`       | entero                   | `48000`              | Ticks tras los cuales un asalto sin terminar se detiene sin final. `0` nunca lo detiene                                                                                                                                                                                                                                                                                                                                                     |
| `sound`         | nombre de sonido         | ninguno              | Se reproduce a cada jugador al alcance, desde el lado por el que llega la oleada, cuando llega cada oleada                                                                                                                                                                                                                                                                                                                                  |
| `wins`          | función                  | ninguno              | Se ejecuta como cada jugador al alcance cuando se gana el asalto                                                                                                                                                                                                                                                                                                                                                                            |
| `loses`         | función                  | ninguno              | Se ejecuta como cada jugador al alcance cuando se pierde el asalto                                                                                                                                                                                                                                                                                                                                                                          |
| `points`        | entero                   | `0`                  | Puntos que se acreditan a cada jugador al alcance cuando se gana el asalto, en cada objetivo que tenga `points.raid` en `true`. Una derrota no paga nada                                                                                                                                                                                                                                                                                    |
| `loot`          | tabla de botín           | ninguno              | Una tabla de botín que se sortea una vez por cada jugador al alcance cuando se gana el asalto. Los objetos van a su inventario, o caen a sus pies si está lleno                                                                                                                                                                                                                                                                             |
| `bell`          | nombre de bloque o lista | ninguno              | Otros bloques que suenan como una campana, cuando un jugador los usa y siempre que llega una oleada. Un bloque de tipo `bell` suena sin necesidad de nombrarlo. Colócalo en la aldea mediante una estructura NBT, ya que nada lo genera                                                                                                                                                                                                     |
| `starts`        | función                  | ninguno              | Se ejecuta para cada jugador al alcance cuando empieza el asalto                                                                                                                                                                                                                                                                                                                                                                            |
| `onWave`        | función                  | ninguno              | Se ejecuta como cada jugador al alcance cada vez que llega una oleada                                                                                                                                                                                                                                                                                                                                                                       |
| `waveLoot`      | tabla de botín           | ninguno              | Una tabla de botín que se sortea una vez por cada jugador al alcance cada vez que llega una oleada. Los objetos van a su inventario, o caen a sus pies si está lleno                                                                                                                                                                                                                                                                        |
| `when`          | objeto                   | ninguno              | Las condiciones de [Cuándo](#cuándo), comprobadas para cada jugador cuando un asalto empieza por su cuenta. Un asalto cuyo `when` falla para un jugador no empieza para él. Un asalto iniciado con `/rdplserver raid` omite `when`                                                                                                                                                                                                          |

### Un grupo

*asaltos*

| Ajuste   | Tipo                        | Por defecto          | Qué hace                                                                               |
| -------- | --------------------------- | -------------------- | -------------------------------------------------------------------------------------- |
| `entity` | nombre de entidad           | ninguno, obligatorio | Lo que viene. Una variante de entidad conserva todo su comportamiento y gana la marcha |
| `count`  | entero o `{ "min", "max" }` | `1`                  | Cuántos vienen                                                                         |

### Asaltos sobre bases y jugadores

*asaltos*

Un asalto puede ir contra una base que construyó un jugador, o contra el propio jugador, no solo contra una aldea. La lista `target` nombra los tipos en orden de prioridad; el primer tipo que encuentra un objetivo inicia el asalto, y `anywhere` se intenta siempre en último lugar. Un archivo de asalto que no enumera `base` ni `player` ignora el objeto `base` y se comporta como antes.

Una base se encuentra según lo que hizo el jugador, no solo por las reclamaciones. El juego guarda por mundo un registro de camas y puntos de aparición colocados, cofres y otros contenedores con nueve huecos o más abiertos, bloques colocados por jugadores y tiempo pasado, por columna de chunks. Las columnas de chunks vecinas que suman puntos juntas forman un grupo, y el grupo con la cama del propietario o con más tiempo es su base. Su puntuación es la suma de los pesos de abajo, sumada en todo el grupo, de modo que una única cama de la primera noche (20) se queda por debajo del `minScore` por defecto de 40. Los bloques colocados solo cuentan en un chunk donde el jugador haya dormido, abierto un cofre o pasado un minuto. Cuando una reclamación cubre la base, sea de reclamaciones RDPL o de reclamaciones FTB, la base cuenta como reclamada: una reclamación RDPL además nombra al propietario y añade puntos `claim` por cada chunk reclamado, hasta 100 chunks, mientras que una reclamación FTB solo marca la base como reclamada y el jugador que la construyó sigue siendo el propietario. Una base con reclamaciones RDPL se encuentra aunque no se haya registrado nada más. Solo se puede asaltar la base de un propietario, o la de un miembro de su equipo o de su reclamación, a menos que `share` esté en `true`.

Un asalto a base usa el centro y el radio de la base en lugar de la aldea: los saqueadores llegan en anillos al radio de la base más dos veces `spawnDistance` y más `spawnDistance`, las campanas dentro del anillo del radio, y `reach` sigue decidiendo quién ve la barra. Un asalto `player` se centra en el jugador al inicio y, con `follow`, se mueve tras él. Un segundo asalto nunca empieza sobre un propietario que tiene un asalto en curso, ni dentro del radio de la base más 32 bloques de otro asalto.

El asalto se gana como cualquier asalto, cuando desaparece la última oleada. Se pierde cuando ningún defensor está dentro de `reach` durante `loseGrace` ticks después de que llegue la primera oleada. Los defensores son el propietario, si está conectado, y los miembros conectados del equipo o de la reclamación del propietario, en la dimensión de la base, además del jugador objetivo de un asalto `player`. Los aldeanos no cuentan. Un asalto perdido ejecuta `loses` y muestra la carta de asalto perdido a cada defensor conectado en esa dimensión, aunque ninguno esté dentro de `reach`. Solo un asalto ganado paga `points` y `loot` y ejecuta `wins`, y paga a los defensores dentro de `reach`, o a cada jugador dentro de `reach` con `rewardAll`. Cuando el propietario se desconecta, `onLogoff` decide: el asalto se mantiene, con sus saqueadores detenidos, y se detiene sin final tras `logoffGrace` ticks, o sigue en curso, o se detiene de inmediato. Un defensor que vuelva dentro del plazo lo reanuda. Salir de la dimensión cuenta como estar ausente.

Los saqueadores van primero a por los defensores, y con `hostileToAll` a por cualquier otro jugador que vean. Derriban las puertas de madera sin reclamar en el camino, como en un asalto a aldea, doce segundos cada una, mientras `mobGriefing` esté en `true`; las puertas de hierro resisten. Una puerta en terreno reclamado sigue protegida, salvo que `breakClaimed` valga `allow` y la reclamación pertenezca al propietario del asalto; las reclamaciones FTB siguen protegidas en cualquier caso. Los demás bloques, incluidas las trampillas, solo se rompen si están en `breakable`, y una trampilla abierta se atraviesa.

```json
{
  "omen": "mypack:bad_omen",
  "target": ["base", "player", "village"],
  "waves": [ [ { "entity": "minecraft:vindication_illager", "count": 3 } ] ],
  "base": {
    "claims": "any",
    "minScore": 60,
    "fullScore": 200,
    "radius": 48,
    "weights": { "bed": 20, "chest": 3, "placed": 0.05, "minutes": 0.5 },
    "chance": 0.5,
    "rollEvery": 6000,
    "cooldown": 72000,
    "loss": "defenders",
    "loseGrace": 600,
    "onLogoff": "pause",
    "logoffGrace": 1200,
    "breakClaimed": "protect",
    "breakable": ["minecraft:trapdoor"]
  }
}
```

Las formas del comando son `/rdplserver raid <raid>` y `/rdplserver raid <raid> <player>`, que siguen la lista `target` del asalto para ese jugador, `/rdplserver raid <raid> base [player]` y `/rdplserver raid <raid> player <player>`, que fuerzan el tipo, y `/rdplserver raid <raid> <x> <y> <z>`, un asalto alrededor de ese punto. Los mensajes son `rdpl.command.raidstarted` (comienza en el centro), `raidnotarget` (la lista `target` no encontró nada para el jugador), `raidnobase` (no hay base atacable ni jugador para el tipo forzado), `raidownerbusy` (ya hay un asalto en curso sobre la base de ese propietario) y `raidbusy` (otro asalto está en curso cerca del punto).

### Claves del objetivo del asalto

*asaltos*

| Ajuste   | Tipo           | Por defecto                   | Qué hace                                                                                                                                             |
| -------- | -------------- | ----------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------- |
| `target` | lista de texto | `["village"]`                 | Los tipos a probar en orden: `village`, `base` o `player`. Un nombre que no sea ninguno de ellos se descarta, y una lista vacía equivale a `village` |
| `base`   | objeto         | todos los valores por defecto | Las reglas de los asaltos `base` y `player`, abajo. Solo se lee cuando `target` nombra uno de ellos                                                  |

### Claves de la base

*asaltos*

| Ajuste            | Tipo                       | Por defecto | Qué hace                                                                                                                                                                               |
| ----------------- | -------------------------- | ----------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `claims`          | texto                      | `any`       | Qué bases son atacables: `any`, `unclaimed` o `claimed`                                                                                                                                |
| `minScore`        | número, 0 o más            | `40`        | Una base con menos puntos no es atacable, y un objetivo `base` no da nada                                                                                                              |
| `fullScore`       | número, 0 o más            | `0`         | La puntuación a la que se usa la lista completa de oleadas. Una puntuación menor reduce el número de saqueadores en proporción, hasta un mínimo de uno. `0` desactiva el escalado      |
| `radius`          | entero, 16 a 128           | `48`        | El alcance de la base en bloques. Un grupo grande puede hacerlo mayor                                                                                                                  |
| `weights`         | objeto                     | abajo       | Los puntos que aporta cada señal a la puntuación                                                                                                                                       |
| `weights.bed`     | número, 0 o más            | `20`        | Una cama en el grupo                                                                                                                                                                   |
| `weights.spawn`   | número, 0 o más            | `10`        | Un punto de aparición en el grupo. Una cama puesta como aparición cuenta por ambos                                                                                                     |
| `weights.chest`   | número, 0 o más            | `3`         | Cada contenedor abierto con nueve huecos o más, hasta 8 por columna de chunks                                                                                                          |
| `weights.placed`  | número, 0 o más            | `0.05`      | Cada bloque colocado por un jugador, hasta 4000 por columna de chunks                                                                                                                  |
| `weights.minutes` | número, 0 o más            | `0.5`       | Cada minuto que un jugador pasó allí, hasta 60 por columna de chunks. Los jugadores en modo creativo o espectador no cuentan, véase `creative`                                         |
| `weights.claim`   | número, 0 o más            | `10`        | Cada chunk que el propietario ha reclamado con reclamaciones RDPL, hasta 100. Un peso de `0` desactiva esta señal                                                                      |
| `decayDays`       | número, 0 o más            | `0`         | Días en los que lo registrado por una columna de chunks se desvanece hasta nada. `0` nunca se desvanece                                                                                |
| `cellFloor`       | número                     | `1`         | Una columna de chunks con esta puntuación o menos nunca se une a un grupo                                                                                                              |
| `cellCap`         | entero, 100 o más          | `20000`     | Cuántas columnas de chunks guarda el registro. Al llegar al límite se descartan las más antiguas y de menor puntuación                                                                 |
| `creative`        | booleano                   | `false`     | `true`: cuenta el tiempo que pasan en modo creativo los jugadores. `false`: no cuenta                                                                                                  |
| `chance`          | número, 0 a 1              | `1`         | La probabilidad de que un reloj de [entorno](06-the-world-1.md#entornos) inicie el asalto cuando toca. Un augurio o un comando siempre lo inicia                                       |
| `rollEvery`       | entero, 20 o más           | `6000`      | Ticks antes de volver a tirar para un jugador cuya tirada falló                                                                                                                        |
| `cooldown`        | entero, 0 o más            | `0`         | Ticks tras terminar un asalto sobre un propietario antes de que pueda empezar otro sobre él. `0` significa ninguno                                                                     |
| `onlineOnly`      | booleano                   | `true`      | `true`: un asalto solo empieza mientras el propietario o un miembro esté conectado. `false`: un asalto empieza esté o no alguien conectado                                             |
| `share`           | booleano                   | `false`     | Con `false`, un jugador solo puede asaltar una base que posea o de la que sea miembro. Con `true`, se asalta la base encontrada cerca de él, sea quien sea su dueño                    |
| `loss`            | texto                      | `defenders` | `defenders` pierde el asalto cuando ningún defensor está dentro de alcance durante `loseGrace`. `none` nunca lo pierde, así que solo termina con victoria o en `timeout`               |
| `loseGrace`       | entero, 20 o más           | `600`       | Ticks sin defensor dentro de alcance, tras la primera oleada, antes de que el asalto se pierda                                                                                         |
| `rewardAll`       | booleano                   | `false`     | `true`: `points` y `loot` van a cada jugador dentro de alcance y no solo a los defensores. `false`: van solo a los defensores                                                          |
| `onLogoff`        | texto                      | `pause`     | Cuando ningún defensor está conectado: `pause` mantiene el asalto durante `logoffGrace`, `continue` lo deja correr, `end` lo detiene de inmediato. Una parada no paga ni ejecuta nada  |
| `logoffGrace`     | entero, 20 o más           | `1200`      | Ticks que un asalto en pausa espera a un defensor antes de detenerse                                                                                                                   |
| `follow`          | booleano                   | `true`      | `true`: en un asalto `player`, el centro del asalto se mueve tras el jugador. `false`: el centro se queda donde se fijó                                                                |
| `hostileToAll`    | booleano                   | `true`      | `true`: los saqueadores también atacan a los jugadores que no son defensores, cuando los ven. `false`: solo atacan a los defensores                                                    |
| `insideSpawn`     | booleano                   | `false`     | `true`: añade un último intento de generar una oleada en el centro cuando ambos anillos no encuentran sitio. `false`: no se hace ese intento                                           |
| `breakClaimed`    | texto                      | `protect`   | `protect` deja en pie las puertas en terreno reclamado. `allow` deja que los saqueadores las rompan donde la reclamación es del propietario del asalto, siempre sujeto a `mobGriefing` |
| `breakable`       | lista de nombres de bloque | ninguno     | Bloques que los saqueadores rompen además de las puertas de madera. Una trampilla abierta no se rompe. Un nombre que nada registra se descarta                                         |

---

## Tarjetas

*modos de juego*

`<namespace>/cards/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se acumulan. Cada archivo es una regla, y su id es `<namespace>:<file name>`. Una regla espera a un disparador, comprueba su `when` y muestra una tarjeta a su audiencia; también puede ejecutar una función. No hace falta nada en el cliente: un jugador sin el mod recibe una tarjeta de esquina como líneas de chat y una tarjeta central como título.

Cada mensaje que dice este mod por sí mismo es una regla integrada, listada más abajo. Un pack cambia una escribiendo un archivo con ese id, `rdpl/cards/<name>.json`, que no necesita disparador: lo que omita se queda como está hoy, y `{text}` representa el mensaje que habría dicho el mod. Un pack que no escribe ninguna ve todos los mensajes como antes.

```json
{
  "trigger": "biome_enter",
  "biomes": ["minecraft:desert", "#SANDY"],
  "title": "The Dry Lands",
  "lines": ["Day {day}, {player}.", "Water is scarce from here on."],
  "style": "center",
  "image": "mypack:textures/gui/desert_card.png",
  "color": "3A2A10",
  "ticks": 120,
  "when": {
    "timeFrom": 0,
    "timeTo": 12000,
    "dayAtLeast": 3,
    "advancement": "minecraft:story/mine_stone",
    "gameMode": "survival",
    "team": "miners",
    "objective": "kills",
    "scoreAtLeast": 5
  },
  "repeat": "once_per_player",
  "audience": "dimension",
  "runs": "mypack:desert_entered"
}
```

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "icon": "minecraft:ender_eye",
  "cooldown": 30
}
```

El segundo archivo, guardado como `rdpl/cards/gate_blocked.json`, convierte la línea roja de la barra de acción que muestra una puerta cerrada en una tarjeta con un icono y una segunda línea, y la muestra como máximo una vez cada treinta segundos.

```json
{
  "trigger": "first_join",
  "title": "Ruby World",
  "lines": ["Welcome, {player}."],
  "style": "center",
  "background": false,
  "font": "mypack:runes"
}
```

El tercero saluda a un jugador en su primera entrada con una tarjeta central sin panel detrás, solo su texto y la sombra del texto, dibujados con la fuente propia del pack.

### Disparadores

*tarjetas*

`<namespace>/cards/*.json`

```json
{
  "trigger": "login",
  "title": "Welcome back, {player}",
  "sound": "minecraft:entity.player.levelup",
  "runs": "mypack:login_news"
}
```

```json
{
  "trigger": "command",
  "title": "{player} found {item}",
  "lines": ["Worth {value} coins."]
}
```

```json
{
  "trigger": "consume",
  "item": "minecraft:golden_apple",
  "title": "Sabe a almuerzo de rey"
}
```

```json
{
  "trigger": "gate_refused",
  "gate": "mypack:ember",
  "title": "La puerta de brasas sigue cerrada"
}
```

`login` se ejecuta en cada inicio de sesión, `first_join` solo en el primero. El comando `/rdplserver card mypack:found Steve item=Ruby value=50` muestra la segunda tarjeta con `{item}` y `{value}` rellenados desde los pares `key=value`.

| Disparador           | Necesita                   | Se activa cuando                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| -------------------- | -------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `command`            | nada                       | Se ejecuta `/rdplserver card <rule> [players]`. El comando omite `when`, `repeat` y `cooldown`, y sigue ejecutando `runs`. Cualquier regla puede mostrarse así, sea cual sea su disparador                                                                                                                                                                                                                                                                                                                           |
| `first_join`         | nada                       | Un jugador entra en el mundo por primera vez                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `login`              | nada                       | Un jugador inicia sesión, cada vez y no solo la primera. `runs` se ejecuta como con cualquier otro disparador                                                                                                                                                                                                                                                                                                                                                                                                        |
| `dimension_enter`    | `dimension`                | Un jugador llega a esa dimensión                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `biome_enter`        | `biomes`                   | Un jugador entra en uno de esos biomas viniendo de otro sitio                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `structure_enter`    | `structures`               | Un jugador entra en una de esas estructuras, o en una parcela de aldea `plot:<id>`, desde fuera de ella                                                                                                                                                                                                                                                                                                                                                                                                              |
| `cave_region_enter`  | `caveRegions`              | Un jugador entra en una de esas regiones de cuevas desde fuera de ella                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `advancement`        | `advancement`              | Un jugador consigue ese logro                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `time_of_day`        | `time`                     | El reloj del día pasa por ese tick, de `0` a `23999` en la misma escala que `time.windows`, ajustada a la `dayLength` de la dimensión, mientras hay jugadores en la dimensión. Una dimensión con `fixedTime` nunca lo activa. Un reloj cambiado con un comando o una cama no cuenta                                                                                                                                                                                                                                  |
| `day`                | nada, o `day`              | Empieza un día nuevo en la dimensión; con `day`, solo ese día                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `craft`              | `item`                     | Un jugador fabrica ese ítem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `pickup`             | `item`                     | Un jugador recoge ese ítem                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `consume`            | `item`                     | Un jugador termina de usar ese objeto, como comer, beber o acabar una poción                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `use`                | `item`                     | Un jugador hace clic derecho con ese objeto en la mano, en el aire o sobre un bloque. Un clic sobre un bloque puede dispararla dos veces, una por el bloque y otra por el objeto                                                                                                                                                                                                                                                                                                                                     |
| `smelt`              | `item`                     | Un jugador saca ese objeto de un horno                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `toss`               | `item`                     | Un jugador suelta ese objeto                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `harvest`            | nada, o `item`             | Un jugador cosecha un cultivo maduro con clic derecho, véase Cosecha con clic derecho. Con `item`, solo el objeto de ese cultivo, como `minecraft:wheat`                                                                                                                                                                                                                                                                                                                                                             |
| `trade`              | nada, o `item`             | Un jugador completa un intercambio con un aldeano. Con `item`, solo un intercambio que entregue ese objeto                                                                                                                                                                                                                                                                                                                                                                                                           |
| `eat`                | nada, o `item`             | Un jugador termina de comer un alimento. Con `item`, solo ese alimento                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `carry`              | nada, o `item`             | Un jugador recoge un bloque o un mob con las reglas de transporte, o lo deja en el suelo. `change` indica cuál: `enter` (por defecto) para recoger, `leave` para dejarlo, `both` para cualquiera. Con `item`, solo un bloque de ese objeto; un mob transportado no tiene ninguno                                                                                                                                                                                                                                     |
| `player_hurt_entity` | nada, o `entity`, `rank`   | Un jugador hiere a una entidad viva, mostrado a ese jugador. Con `entity`, solo esa entidad o tipo; con `rank`, solo un mob de ese rango. Se dispara en cada ataque que la invulnerabilidad no bloquea, así que usa `cooldown` o `repeat` para evitar que se repita                                                                                                                                                                                                                                                  |
| `entity_hurt_player` | nada, o `entity`, `rank`   | Una entidad hiere a un jugador, mostrado al jugador herido. `entity` y `rank` describen al atacante. Se aplican las mismas reglas sobre la repetición                                                                                                                                                                                                                                                                                                                                                                |
| `kill`               | `entity` o `entities`      | Un jugador mata a una de esas entidades, o a la `count`-ésima de ellas. `killedBy` no se lee para esta. `damageType` y `rank` la restringen, y `at` elige dónde se evalúa `when`                                                                                                                                                                                                                                                                                                                                     |
| `raid_won`           | nada, o `raid`             | Se gana un asalto, una vez por cada jugador al alcance. Con `raid`, solo lo activa ese asalto                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `raid_lost`          | nada, o `raid`             | Se pierde un asalto, una vez por cada jugador al alcance. Con `raid`, solo lo activa ese asalto                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `raid_start`         | nada, o `raid`             | Empieza una incursión, una vez por cada jugador al alcance. Con `raid`, solo esa incursión la dispara                                                                                                                                                                                                                                                                                                                                                                                                                |
| `raid_wave`          | nada, o `raid`             | Llega una oleada de una incursión, una vez por cada jugador al alcance. Con `raid`, solo esa incursión la dispara                                                                                                                                                                                                                                                                                                                                                                                                    |
| `dialog_pick`        | nada, o `dialog`           | Un jugador elige una respuesta en un diálogo, mostrado a ese jugador. Con `dialog`, solo una elección en ese diálogo la dispara                                                                                                                                                                                                                                                                                                                                                                                      |
| `data_change`        | nada, o `data`             | Cambia un valor sincronizado, mostrado a cada jugador en línea que alcanza: ese jugador para el valor de un jugador, los miembros en línea de un equipo para el valor de un equipo, y todos los jugadores en línea para el del mundo. Con `data`, solo un cambio de ese valor la dispara. Se dispara al final del tick en que se produce el cambio, tras el resto del trabajo de ese tick, así que una regla cuyo `sets` cambia el valor que vigila vuelve a dispararse en el tick siguiente, nunca dentro del mismo |
| `respawn`            | nada                       | Un jugador reaparece tras morir                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `death`              | nada, o `killedBy`, `rank` | Un jugador muere. Con `killedBy`, solo una muerte causada por una de esas entidades; con `rank`, solo una causada por un mob de ese rango                                                                                                                                                                                                                                                                                                                                                                            |
| `y_level`            | `below` o `above`          | Un jugador baja por debajo o sube por encima de esa altura                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `play_time`          | `minutes`                  | El tiempo de un jugador en el mundo alcanza esa cantidad de minutos, contados desde que se cierra la introducción al mundo, o desde la entrada cuando no se le muestra ninguna introducción                                                                                                                                                                                                                                                                                                                          |
| `roll`               | nada, o `roll`             | Un jugador tira con `/rdplserver game` o con un objeto con `rolls`. Con `roll`, solo esa tirada la activa, y `atLeast` y `atMost` limitan el total                                                                                                                                                                                                                                                                                                                                                                   |
| `order_done`         | nada, o `order`            | Se cumple una orden de trabajo, una vez por cada jugador al que recompensa. Con `order`, solo la dispara una orden con esa palabra de `sign`                                                                                                                                                                                                                                                                                                                                                                         |
| `downed`             | nada                       | Un miembro de un bando con `down` cae en lugar de morir                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `revived`            | nada                       | Un compañero reanima a un jugador caído. La tarjeta va al jugador reanimado                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `score`              | `objective`                | La puntuación de un jugador en ese objetivo alcanza `score`                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `portway_activate`   | nada                       | Un jugador activa un pasaje con clic derecho. `portway` o `network` lo limita a uno                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `portway_travel`     | nada                       | Un viaje ha superado todas las comprobaciones y está a punto de ocurrir, antes de que el jugador se mueva                                                                                                                                                                                                                                                                                                                                                                                                            |
| `portway_arrive`     | nada                       | Un jugador ha llegado por pasaje                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `portway_refused`    | nada                       | Un pasaje o un ítem de viaje rechaza a un jugador. `reason` dice por qué                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `portway_paid`       | nada                       | Un viaje cobró un precio distinto de cero                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `portway_forget`     | nada                       | Una parada sale de la lista de un jugador porque la olvidó, la quitó un comando o el pasaje ya no existía                                                                                                                                                                                                                                                                                                                                                                                                            |
| `portway_bind`       | nada                       | Un jugador vincula un ítem de viaje a un pasaje                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `rocket_launch`      | nada, o `entity`           | Un cohete (Galacticraft, Extra Planets o GalaxySpace) despega hacia el espacio una vez: un vuelo del controlador de lanzamiento (a otra dimensión o a la misma) que ninguna puerta, comprobación de nivel o script detuvo, o un vuelo al mapa de planetas. Se muestra a cada jugador a bordo; un cohete sin tripulación no muestra nada. Con `entity`, solo ese cohete                                                                                                                                               |
| `rocket_land`        | nada, o `entity`           | Un cohete (Galacticraft, ExtraPlanets o GalaxySpace) aterriza en una plataforma tras un vuelo, mostrado a cada jugador a bordo. Un cohete que solo se coloca en una plataforma o se carga con el mundo no la dispara                                                                                                                                                                                                                                                                                                 |
| `portal_lit`         | nada, o `portal`           | Un jugador enciende un marco de portal de dimensión con su encendedor. `portal` lo limita al bloque de portal con ese id. Encenderlo con un fluido no tiene jugador, así que no muestra ninguna tarjeta                                                                                                                                                                                                                                                                                                              |
| `portal_travel`      | nada, o `portal`           | Un jugador está a punto de viajar por un bloque de portal de dimensión, antes de que cambie la dimensión                                                                                                                                                                                                                                                                                                                                                                                                             |
| `gate_unlock`        | nada, o `gate`             | Una puerta se abre para un jugador, por una tarjeta, un comando, un objeto o un script. `gate` la limita a una puerta, por clave o por nombre de archivo                                                                                                                                                                                                                                                                                                                                                             |
| `gate_refused`       | nada, o `gate`             | Una puerta hace retroceder a un jugador                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `gate_spent`         | nada, o `gate`             | Se agota el tiempo de un jugador en una puerta, o intenta entrar después de que se agotara. Véase `stayMinutes`                                                                                                                                                                                                                                                                                                                                                                                                      |
| `hearts_change`      | nada, `reward` o `loss`    | Se concede a un jugador una recompensa o una pérdida de corazones. `reward` coincide con el `id` de la entrada; `loss` es `true` para una pérdida y `false` para una recompensa                                                                                                                                                                                                                                                                                                                                      |
| `exposure_level`     | nada, o `exposure`         | Cambia el nivel de un jugador en un peligro, hacia arriba o hacia abajo. Con `exposure`, solo ese peligro; con `level`, solo un cambio que llegue a ese nivel. La primera comprobación tras entrar nunca la dispara                                                                                                                                                                                                                                                                                                  |
| `round_start`        | nada                       | Se abre una ronda, tras la cuenta atrás: una vez por cada jugador, o una vez para la `audience`. Ocurre tanto tras un reinicio como con `/rdplserver round start`                                                                                                                                                                                                                                                                                                                                                    |
| `round_end`          | nada                       | Termina una ronda, por cualquier motivo, después de fijar sus clasificaciones: una vez por cada jugador en línea, o una vez para la `audience`. `objective` la limita a la ronda de un archivo de puntuación. `{winner}` contiene el nombre visible del bando o jugador que queda solo en cabeza en el objetivo de ese archivo, y queda vacío cuando la puntuación más alta está empatada (un empate por `tiebreak` no lo rellena), cuando nadie puntuó o cuando la ronda se reinició                                |
| `team_joined`        | nada, o `team`             | Un jugador se une a un equipo del pack, por una elección (incluido un sorteo), una votación o un comando. `team` lo limita a un id de equipo. `{team}` y `{teamName}` contienen el equipo al que se unió                                                                                                                                                                                                                                                                                                             |
| `team_left`          | nada, o `team`             | Un jugador deja un equipo, pasa a otro o queda libre de un equipo sorteado cuando se repite el sorteo. `team` lo limita al equipo abandonado. `{team}` y `{teamName}` contienen el equipo abandonado                                                                                                                                                                                                                                                                                                                 |
| `turn_start`         | nada, `group` o `team`     | Empieza un turno, mostrado a cada jugador del grupo al que le toca. `group` lo limita a un grupo (un id de equipo, una etiqueta de mob o un id de entidad de mob), `team` a jugadores de un equipo del marcador                                                                                                                                                                                                                                                                                                      |
| `board_won`          | nada, o `game`             | Una partida de tablero termina con un ganador, mostrado a cada jugador en línea que tiene el bando ganador. Con `game`, solo ese archivo de partida la dispara                                                                                                                                                                                                                                                                                                                                                       |
| `board_lost`         | nada, o `game`             | Una partida de tablero termina con un ganador, mostrado a cada jugador en línea que tiene el bando perdedor. Con `game`, solo ese archivo de partida la dispara                                                                                                                                                                                                                                                                                                                                                      |
| `board_drawn`        | nada, o `game`             | Una partida de tablero termina en empate, mostrado a cada jugador en línea que tiene cualquiera de los dos bandos. Con `game`, solo ese archivo de partida la dispara                                                                                                                                                                                                                                                                                                                                                |
| `board_move`         | nada, o `game`             | Se juega una jugada en una partida de tablero, mostrado a cada jugador en línea que tiene el bando que movió. Una jugada del ordenador no se muestra a nadie. Con `game`, solo ese archivo de partida la dispara                                                                                                                                                                                                                                                                                                     |
| `turn_end`           | nada, `group` o `team`     | Termina un turno, ya sea porque se agotó, se pasó o dejó el grupo vacío, mostrado a cada jugador del grupo al que le tocaba. Filtra igual que `turn_start`                                                                                                                                                                                                                                                                                                                                                           |
| `environment_change` | nada, o `environment`      | Un entorno se activa en una dimensión, por un comando o una estación, o vuelve `default`: una vez por cada jugador allí, o una vez para la `audience`. Con `environment`, solo ese entorno. Con `change` en `leave`, se dispara cuando un entorno se desactiva; `both` se dispara con cualquiera de los dos. Cargar un mundo guardado nunca la dispara                                                                                                                                                               |
| `structure_respawn`  | nada, o `structures`       | Una estructura que reaparece se reinicia. Se muestra a cada jugador a menos de `radius` bloques de su origen, `32` por defecto. Con `structures`, solo esas estructuras, por clave                                                                                                                                                                                                                                                                                                                                   |
| `worn`               | `when.worn`                | No un momento, sino un medidor: mientras un jugador lleva el objeto `when.worn`, la tarjeta se le vuelve a mostrar cada `every` ticks. Mira abajo. Una regla sin `when.worn` se omite y el log lo dice                                                                                                                                                                                                                                                                                                               |

Una tarjeta `hearts_change` se dispara después de que se conceda una recompensa o pérdida de corazones:

```json
{
  "trigger": "hearts_change",
  "reward": "nether_brave",
  "loss": false,
  "title": "Un corazón más fuerte"
}
```

Una tarjeta `rocket_land` se dispara cuando un cohete aterriza en una plataforma:

```json
{
  "trigger": "rocket_land",
  "entity": "galacticraftcore:rocket_t1",
  "title": "Bienvenido de vuelta al suelo"
}
```

Los niveles de peligro se leen en cada escaneo, así que una carta de `exposure_level` se dispara dentro del `scanInterval` del peligro tras el cambio.

El bioma, la estructura, la altura, el tiempo de juego y la puntuación se comprueban una vez por segundo para cada jugador, y se activan con el cambio de fuera a dentro, nunca en la primera comprobación tras una entrada. Una regla `time_of_day` o `day` cuya audiencia no es `player` se activa una vez para la dimensión en lugar de una vez por cada jugador en ella.

Una tarjeta que se activa mientras un jugador aún tiene abierta la introducción al mundo espera y se muestra cuando la introducción se cierra, sea cual sea su disparador, incluido el `command`. Se descarta si el jugador se va antes.

Una regla `worn` es un medidor en vivo, para una barra de durabilidad o una línea de estado. Cada `every` ticks mira a cada jugador y, para el que lleva el objeto `when.worn`, muestra la tarjeta solo a ese jugador, sea cual sea la `audience`. No se muestra mientras el jugador tiene abierta la introducción al mundo. El resto de `when` y de `dimension` siguen teniendo que cumplirse. `repeat` y `cooldown` no tienen sentido en un medidor y el log avisa cuando se fijan; `sets` y `runs` se ejecutan en cada actualización. Llevar el objeto significa en una ranura de armadura, o en una ranura de Baubles cuando Baubles está instalado. El texto de la tarjeta puede usar `{worn}`, el nombre del objeto, `{percent}`, la durabilidad que queda de 0 a 100, `{left}`, los usos que quedan, `{max}`, la durabilidad completa, y `{bar}`, un indicador de diez caracteres `|` para lo que queda y `.` para lo usado. Un objeto sin durabilidad muestra 100 por ciento, 0 en `{left}` y `{max}`, y una barra llena. Con `style` `bar` la línea se reemplaza a sí misma en la barra de acción.

```json
{
  "trigger": "worn",
  "when": { "worn": "minecraft:iron_helmet" },
  "every": 40,
  "style": "bar",
  "lines": ["{worn} {bar} {percent}%"]
}
```

### Ajustes de disparadores

*tarjetas*

`<namespace>/cards/*.json`

```json
{
  "trigger": "score",
  "dimension": "the_nether",
  "structures": ["Fortress", "plot:mypack:smithy"],
  "radius": 48,
  "advancement": "minecraft:story/mine_stone",
  "item": "minecraft:diamond_sword",
  "entity": "minecraft:zombie",
  "entities": ["#monster", "team:Red", "tag:boss"],
  "killedBy": ["minecraft:skeleton", "tag:boss"],
  "includeVariants": true,
  "at": "victim",
  "damageType": ["arrow", "fireworks"],
  "count": 5,
  "rank": "brute",
  "raid": "mypack:siege",
  "below": 20,
  "above": 80,
  "time": 6000,
  "day": 3,
  "minutes": 30,
  "roll": "2d6",
  "order": "Mine",
  "exposure": "radiation",
  "level": 2,
  "atLeast": 10,
  "atMost": 12,
  "objective": "kills",
  "score": 5,
  "every": 40,
  "requires": ["mypack"]
}
```

| Ajuste               | Tipo                                              | Por defecto          | Qué hace                                                                                                                                                                                                                                                                                                                                                                                 |
| -------------------- | ------------------------------------------------- | -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `trigger`            | texto                                             | ninguno, obligatorio | Uno de los disparadores anteriores. Una regla integrada no lleva ninguno                                                                                                                                                                                                                                                                                                                 |
| `dimension`          | texto                                             | ninguno              | Un id de dimensión como `-1`, o su nombre como `the_nether`. Para `dimension_enter` es aquella en la que se entra; para cualquier otro disparador limita la regla a los jugadores de esa dimensión                                                                                                                                                                                       |
| `biomes`             | lista                                             | ninguno              | Nombres de bioma como `minecraft:desert`, o `#TYPE` para un tipo de bioma de Forge como `#SNOWY`                                                                                                                                                                                                                                                                                         |
| `structures`         | lista                                             | ninguno              | `Village`, `Temple`, `Mansion`, `Monument`, `Mineshaft`, `Stronghold`, `Fortress` o `EndCity`, o el nombre de una estructura que un pack coloca mediante `structures`, que cuenta dentro de `radius` de donde se colocó. `plot:<id>` es una parcela de aldea de un pack, como `plot:mypack:smithy`, y cuenta mientras el jugador está sobre la huella de esa parcela; `radius` no se usa |
| `radius`             | entero                                            | `32`                 | Qué cercanía cuenta como estar dentro de una estructura propia de un pack                                                                                                                                                                                                                                                                                                                |
| `caveRegions`        | lista                                             | ninguno              | Nombres de regiones de cuevas como `mypack:glowdeep`, para `cave_region_enter`. Un nombre sin espacio de nombres toma el de la regla                                                                                                                                                                                                                                                     |
| `advancement`        | texto                                             | ninguno              | El id del logro                                                                                                                                                                                                                                                                                                                                                                          |
| `item`               | texto                                             | ninguno              | El ítem, escrito como en el resto de un pack, como `minecraft:diamond_sword`                                                                                                                                                                                                                                                                                                             |
| `entity`             | texto                                             | ninguno              | El id de la entidad, como `minecraft:zombie`. Para `rocket_launch` y `rocket_land` es el id de entidad del cohete, como `galacticraftcore:rocket_t1`. Para `player_hurt_entity` y `entity_hurt_player` es opcional y también acepta `#monster`, `#creature`, `#ambient` y `#water_creature`                                                                                              |
| `count`              | entero                                            | `1`                  | Para `kill`: cuántas muertes hacen falta. La cuenta vuelve a empezar después de que se active la regla                                                                                                                                                                                                                                                                                   |
| `rank`               | texto                                             | ninguno              | Para `kill`, `player_hurt_entity` y `entity_hurt_player`: solo cuenta un mob que sacó este rango de mob. Un nombre sin más recibe el espacio de nombres de la tarjeta                                                                                                                                                                                                                    |
| `entities`           | lista                                             | ninguno              | Para `kill`: más entidades, añadidas a `entity`. Cada una es un id, un tipo (`#monster`, `#creature`, `#ambient`, `#water_creature`), `team:<team>` para un miembro de un equipo del marcador, o `tag:<tag>` para una entidad con esa etiqueta de comando. `entity` acepta las mismas formas. Una regla cuyo `entity` y `entities` no dan nada útil se omite y el log lo indica          |
| `killedBy`           | texto o lista                                     | ninguno              | Para `death`: el asesino debe ser uno de estos, escrito como `entities`. Una regla que lo nombra pero no da nada utilizable se omite y el log lo dice                                                                                                                                                                                                                                    |
| `includeVariants`    | booleano                                          | `false`              | `true`: una variante de entidad cuenta como la entidad vanilla o de mod en la que se basa, en `entity`, `entities` y `killedBy`. `false`: solo cuenta el id exacto                                                                                                                                                                                                                       |
| `at`                 | texto                                             | `killer`             | Para `kill`: `killer` evalúa `when` donde está el jugador, `victim` donde murió el mob                                                                                                                                                                                                                                                                                                   |
| `damageType`         | texto o lista                                     | ninguno              | Para `kill`: solo cuenta una muerte por uno de estos nombres de fuente de daño, como `arrow` o `fireworks`                                                                                                                                                                                                                                                                               |
| `raid`               | texto                                             | ninguno              | Para `raid_won` y `raid_lost`: la clave de registro del asalto. Vacío significa cualquier asalto                                                                                                                                                                                                                                                                                         |
| `below`, `above`     | entero                                            | ninguno              | Para `y_level`: la altura por debajo o por encima de la cual ir                                                                                                                                                                                                                                                                                                                          |
| `time`               | entero                                            | `0`                  | Para `time_of_day`: el tick del día                                                                                                                                                                                                                                                                                                                                                      |
| `day`                | entero                                            | ninguno              | Para `day`: el único día en que se activa. Sin él, todos los días                                                                                                                                                                                                                                                                                                                        |
| `minutes`            | entero                                            | ninguno              | Para `play_time`                                                                                                                                                                                                                                                                                                                                                                         |
| `roll`               | texto                                             | ninguno              | Para `roll`: `coin`, una notación como `2d6` (`d6` y `1d6` son lo mismo) o el nombre de un dado o un mazo de un pack. Sin ella, toda tirada activa la regla                                                                                                                                                                                                                              |
| `drew`               | texto                                             | ninguno              | Para `roll`: el texto de la carta que tiene que haber salido en una tirada de mazo, tal como la lista el mazo. Sin él, cualquier carta, y cualquier tirada que no sea de mazo, dispara la regla. Con él, solo dispara una tirada de esa carta                                                                                                                                            |
| `order`              | texto                                             | ninguno              | Para `order_done`: la palabra de `sign` de la orden. Sin ella, cada orden cumplida dispara la regla                                                                                                                                                                                                                                                                                      |
| `reward`             | texto                                             | ninguno              | Para `hearts_change`: el `id` de la recompensa o pérdida de corazones. Sin él, cada concesión dispara la regla                                                                                                                                                                                                                                                                           |
| `loss`               | true o false                                      | ninguno              | Para `hearts_change`: `true` se dispara solo con una pérdida, `false` solo con una recompensa. Sin él, se disparan ambas                                                                                                                                                                                                                                                                 |
| `exposure`           | texto                                             | ninguno              | Para `exposure_level`: el nombre de archivo del peligro en `exposures`. Sin él, todos los peligros disparan la regla                                                                                                                                                                                                                                                                     |
| `level`              | entero                                            | ninguno              | Para `exposure_level`: se dispara solo cuando el nivel del jugador pasa a ser este; `0` significa que ya no está expuesto. Sin él, se dispara con cada cambio                                                                                                                                                                                                                            |
| `environment`        | texto                                             | ninguno              | Para `environment_change`: el nombre del entorno que se activó, como `night`, o `default`. Sin él, todo entorno que se activa dispara la regla                                                                                                                                                                                                                                           |
| `change`             | texto                                             | `enter`              | Para `environment_change`: `enter` se dispara cuando un entorno se activa, `leave` cuando se desactiva, `both` en cualquiera de los dos casos                                                                                                                                                                                                                                            |
| `atLeast`, `atMost`  | entero                                            | ninguno              | Para `roll`: el total más bajo y el más alto que activa la regla. Una moneda cuenta 1 por cara y 0 por cruz; un dado o un mazo de un pack, la posición del resultado en su archivo, desde 1                                                                                                                                                                                              |
| `scoreOf`            | texto                                             | `player`             | Para `score`: `team` lee la fila del equipo del jugador en lugar de la fila propia del jugador                                                                                                                                                                                                                                                                                           |
| `objective`, `score` | texto, entero                                     | ninguno, `1`         | Para `score`: el objetivo y el valor que hay que alcanzar. Para `round_end`, `objective` solo limita la regla a un archivo de puntuación                                                                                                                                                                                                                                                 |
| `every`              | entero en ticks                                   | `40`                 | Para `worn`: ticks entre actualizaciones del medidor. Un valor que no sea múltiplo de 20 se redondea al siguiente, y el log lo dice. El mínimo es `20`                                                                                                                                                                                                                                   |
| `portway`            | texto                                             | ninguno              | Para los triggers `portway_*`: el id de bloque del pasaje, como `mypack:northgate`. Sin él, vale cualquier pasaje                                                                                                                                                                                                                                                                        |
| `portal`             | texto                                             | ninguno              | Para `portal_lit` y `portal_travel`: el id de bloque del portal, como `mypack:ember_portal`. Sin él, cualquier portal                                                                                                                                                                                                                                                                    |
| `gate`               | texto                                             | ninguno              | Para `gate_unlock`, `gate_refused` y `gate_spent`: la clave de la puerta, como `mypack:ember`, o su nombre de archivo. Sin él, cualquier puerta                                                                                                                                                                                                                                          |
| `group`              | texto                                             | ninguno              | Para `turn_start` y `turn_end`: el grupo de turno, un id de equipo, una etiqueta de mob o un id de entidad de mob. Sin él, cada grupo dispara la regla                                                                                                                                                                                                                                   |
| `game`               | texto                                             | ninguno              | Para `board_won`, `board_lost`, `board_drawn` y `board_move`: el nombre del archivo de juego, como `chess`. Sin él, cada juego activa la regla                                                                                                                                                                                                                                           |
| `team`               | texto                                             | ninguno              | Para `team_joined` y `team_left`: el id del equipo. Para `turn_start` y `turn_end`: el equipo del marcador en el que debe estar el jugador. Sin él, cualquier equipo                                                                                                                                                                                                                     |
| `network`            | texto                                             | ninguno              | Para los triggers `portway_*`: la red del pasaje. Sin ella, vale cualquier red                                                                                                                                                                                                                                                                                                           |
| `reason`             | texto                                             | ninguno              | Para `portway_refused`: `gate`, `dimension`, `cost`, `cooldown`, `nowhere`, `network`, `travel` o `item`. Para `portway_forget`: `gone`, `player` o `command`. Sin él, vale cualquier motivo                                                                                                                                                                                             |
| `requires`           | lista de ids de mod o espacios de nombres de pack | ninguno              | El archivo se omite a menos que estén presentes todos                                                                                                                                                                                                                                                                                                                                    |

### Cuándo

*tarjetas*

`when` contiene condiciones que deben cumplirse todas en el momento en que se activa el disparador.

```json
{ "when": { "season": ["winter", "spring"], "dimension": "rdpl:overworldlike", "worn": "mypack:miner_helmet", "data": { "name": "quest.stage", "atLeast": 2 } } }
```

```json
{ "when": { "dimensionIs": ["the_nether"], "structures": ["Fortress"], "gate": ["nether_pass"], "tag": ["scout"], "noTag": ["banned"], "holds": { "item": "minecraft:torch", "count": 4 } } }
```

| Ajuste                      | Tipo           | Qué comprueba                                                                                                                                                                                                                                                                                                        |
| --------------------------- | -------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `biomes`                    | lista          | El jugador está en uno de estos biomas, escritos como para el disparador                                                                                                                                                                                                                                             |
| `environments`              | lista          | Uno de estos entornos está activo en la dimensión del jugador, `default` incluido                                                                                                                                                                                                                                    |
| `season`                    | lista          | La dimensión está en una de estas estaciones según el reloj de estaciones, aunque un entorno se haya cambiado a mano. El nombre de una estación es el primer nombre de entorno de una entrada de `order` de las estaciones                                                                                           |
| `dimension`                 | texto          | La dimensión cuya estación lee `season`, un nombre del registro de dimensiones como `rdpl:overworldlike`. Sin él, la dimensión del jugador                                                                                                                                                                           |
| `dimensionIs`               | lista          | El jugador está en una de estas dimensiones, cada una un id de dimensión como `-1` o un nombre como `the_nether`. `dimension` solo elige el reloj de estaciones, así que esta es la prueba de dónde está el jugador                                                                                                  |
| `structures`, `radius`      | lista, entero  | El jugador está dentro de una de estas estructuras, escrita como en el ajuste `structures` de una tarjeta. `radius` (por defecto `32`) es lo cerca que cuenta como dentro de una estructura propia de un pack                                                                                                        |
| `caveRegions`               | lista          | El jugador está en una de estas regiones de cuevas, como `mypack:glowdeep`. Un nombre sin espacio de nombres toma el del archivo                                                                                                                                                                                     |
| `gate`                      | lista          | Cada puerta nombrada, por su clave o nombre de archivo, está abierta para el jugador. Una puerta que no existe cuenta como cerrada                                                                                                                                                                                   |
| `tag`                       | lista          | El jugador tiene cada una de estas etiquetas del marcador, como las pone `/tag`                                                                                                                                                                                                                                      |
| `noTag`                     | lista          | El jugador no tiene ninguna de estas etiquetas del marcador                                                                                                                                                                                                                                                          |
| `holds`                     | objeto         | El jugador sostiene el ítem en cualquiera de las dos manos: `{ "item": "minecraft:diamond", "count": 2 }`. `item` se escribe como en el resto de un pack, `count` vale `1` si se omite y es cuántos necesita la pila                                                                                                 |
| `timeFrom`, `timeTo`        | entero         | El reloj del día está dentro de esta ventana, que puede pasar de medianoche, como `13000` a `1000`. El reloj sigue el `dayLength` y el `fixedTime` de la dimensión                                                                                                                                                   |
| `dayAtLeast`                | entero         | El número de día es al menos este                                                                                                                                                                                                                                                                                    |
| `advancement`               | texto          | El jugador tiene este logro                                                                                                                                                                                                                                                                                          |
| `portway`, `network`        | texto          | El jugador tiene en su lista, o entre los globales, un pasaje con ese id de bloque o de esa red. Puede faltar cualquiera de los dos                                                                                                                                                                                  |
| `via`                       | texto          | Solo para una regla `dimension_enter`: cómo llegó el jugador allí, `rocket`, `portal`, `portway` o `command`. Un cambio de dimensión que nada más reclama, como `/tp`, cuenta como `command`. Una llegada por supervivencia de GalaxySpace a Barnarda C también cuenta como `rocket`. Sin él, cuenta cualquier forma |
| `gameMode`                  | texto          | El jugador está en este modo de juego: `survival`, `creative`, `adventure` o `spectator`                                                                                                                                                                                                                             |
| `notTeam`                   | texto o lista  | El jugador no está en ninguno de estos equipos del marcador                                                                                                                                                                                                                                                          |
| `anyTeam`                   | booleano       | `true`: el jugador está en algún equipo del marcador                                                                                                                                                                                                                                                                 |
| `team`                      | texto o lista  | El jugador está en este equipo del marcador, o en uno de ellos si es una lista                                                                                                                                                                                                                                       |
| `dietAtLeast`               | entero         | Las comidas recordadas del jugador contienen al menos tantas comidas distintas, o con `dietCount` `lifetime` cada alimento que el jugador haya comido alguna vez (requiere un archivo de Variedad de comida)                                                                                                         |
| `dietCount`                 | texto          | `memory` (por defecto) o `lifetime`: lo que cuenta `dietAtLeast`                                                                                                                                                                                                                                                     |
| `scoreOf`                   | texto          | `player` (por defecto) o `team`: de quién es la fila del objetivo que lee `scoreAtLeast`                                                                                                                                                                                                                             |
| `objective`, `scoreAtLeast` | texto, entero  | La puntuación del jugador en el objetivo es al menos esta                                                                                                                                                                                                                                                            |
| `worn`                      | texto          | El jugador lleva este objeto en una ranura de armadura, o en una ranura de Baubles cuando Baubles está instalado. Se escribe como un objeto en el resto del pack, como `minecraft:iron_helmet`. El disparador `worn` lo necesita                                                                                     |
| `data`                      | objeto o lista | Se cumplen todas estas comprobaciones de valores sincronizados. Mira [Datos sincronizados](05-creatures-and-hazards-1.md#datos-sincronizados)                                                                                                                                                                        |

### La tarjeta

*tarjetas*

`<namespace>/cards/*.json`

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "points": { "objective": "duel", "amount": 2 },
  "sound": "minecraft:block.note.chime"
}
```

Una tarjeta admite los miembros de script junto a su `runs`, en el mismo objeto: `scriptFile` o `script`, `args` e `include`. Un script de tarjeta que devuelve `"cancel"` detiene la tarjeta, y su función no se ejecuta, ya que en una tarjeta el script se ejecuta antes que la función. El `when` de la tarjeta también admite un miembro `script`. Los miembros de script se detallan en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición).

```json
{
  "lines": ["{text}", "Speak to the gatekeeper for more."],
  "runs": "mypack:gate_card",
  "scriptFile": "scripts/gate_card.js",
  "args": { "tier": 2 },
  "when": { "scriptFile": "scripts/gate_card_when.js" }
}
```

| Ajuste       | Tipo     | Por defecto      | Qué hace                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| ------------ | -------- | ---------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `title`      | texto    | ninguno          | La primera línea, dibujada más grande en una tarjeta central                                                                                                                                                                                                                                                                                                                                                                                             |
| `lines`      | lista    | ninguno          | Hasta dieciséis líneas. Una regla necesita un título o líneas, salvo una integrada. Se rellenan `{player}`, `{dim}`, `{biome}`, `{day}`, `{team}` (el id del equipo del marcador del jugador), `{teamName}` (su nombre visible), `{score:<objective>}` (la puntuación del jugador, 0 si no tiene ninguna) y `{winner}` (el ganador de la ronda, vacío fuera de `round_end`); `{text}` es el mensaje integrado, y en una línea propia da todas sus líneas |
| `style`      | texto    | `corner`         | `corner` es la tarjeta en la esquina inferior derecha que muestra `saysCard`; `center` es una tarjeta en medio de la pantalla; `chat` son líneas de chat; `bar` es la barra de acción                                                                                                                                                                                                                                                                    |
| `icon`       | texto    | `saysIcon`       | Un ítem dibujado en una tarjeta de esquina. Vacío no dibuja ninguno                                                                                                                                                                                                                                                                                                                                                                                      |
| `color`      | texto    | `saysColor`      | El color de fondo de la tarjeta en hexadecimal                                                                                                                                                                                                                                                                                                                                                                                                           |
| `image`      | texto    | `saysImage`      | Un PNG de los recursos de cliente del pack, estirado sobre la tarjeta como fondo                                                                                                                                                                                                                                                                                                                                                                         |
| `background` | booleano | `saysBackground` | `true`: dibuja el panel, su borde y la franja de color. `false`: suprime el panel, su borde y la franja de color; el texto conserva su sombra, y una `image` se sigue dibujando                                                                                                                                                                                                                                                                          |
| `font`       | texto    | `saysFont`       | La fuente en la que se dibuja el texto de la tarjeta, como `namespace:name`. Vacío usa la fuente de RDPL                                                                                                                                                                                                                                                                                                                                                 |
| `sound`      | texto    | ninguno          | Un ID de evento de sonido, como `minecraft:entity.player.levelup`, que se reproduce a cada jugador al que se muestra la tarjeta. Vacío no reproduce ninguno                                                                                                                                                                                                                                                                                              |
| `ticks`      | entero   | `0`              | Cuánto permanece la tarjeta, con el desvanecimiento incluido. `0` mantiene el estándar `160`                                                                                                                                                                                                                                                                                                                                                             |
| `audience`   | texto    | `player`         | Quién la ve: `player`, `everyone`, `dimension` (todos en la dimensión del jugador) o `team` (el equipo del marcador del jugador)                                                                                                                                                                                                                                                                                                                         |
| `repeat`     | texto    | `always`         | `always`, `once_per_player`, `once_per_world`, `once_per_session` (de nuevo tras volver a iniciar sesión) o `once_per_team` (una vez por cada equipo del marcador; un jugador sin equipo cuenta como su propio equipo)                                                                                                                                                                                                                                   |
| `cooldown`   | entero   | `0`              | Segundos antes de que la regla se active de nuevo para el mismo jugador                                                                                                                                                                                                                                                                                                                                                                                  |
| `runs`       | texto    | ninguno          | Una función que se ejecuta como el jugador cuando se activa la regla                                                                                                                                                                                                                                                                                                                                                                                     |
| `sets`       | objeto   | ninguno          | Valores sincronizados que se fijan para el jugador al que se activa la regla, como `name: value`. Mira [Datos sincronizados](05-creatures-and-hazards-1.md#datos-sincronizados)                                                                                                                                                                                                                                                                          |
| `worldSets`  | objeto   | ninguno          | Valores sincronizados que se fijan para todo el mundo, con la misma forma                                                                                                                                                                                                                                                                                                                                                                                |
| `teamSets`   | objeto   | ninguno          | Valores sincronizados que se asignan al equipo del jugador para el que se dispara la regla, en la misma forma                                                                                                                                                                                                                                                                                                                                            |
| `points`     | objeto   | ninguno          | `objective` y `amount` (por defecto `1`): cada vez que se dispara la regla, el jugador recibe `amount` en el objetivo de ese archivo de puntuación, como ocurre con una muerte, así que se aplican los totales de equipo, `endsAtScore` y una ronda terminada. Un objetivo que ningún archivo de puntuación conserva no paga nada                                                                                                                        |
| `loot`       | texto    | ninguno          | Una tabla de botín que se sortea para el jugador al que se muestra la tarjeta, cada vez que se dispara. Vacío no sortea nada                                                                                                                                                                                                                                                                                                                             |
| `dialog`     | texto    | ninguno          | Para una regla `dialog_pick`, un id de diálogo: solo una elección en ese diálogo la dispara                                                                                                                                                                                                                                                                                                                                                              |
| `data`       | texto    | ninguno          | Para una regla `data_change`, el nombre de un valor sincronizado: solo un cambio de ese valor la dispara. Un nombre que no es válido omite la regla                                                                                                                                                                                                                                                                                                      |

Una tarjeta de esquina va al chat cuando `saysCard` es `false`. Lo que se ha mostrado a un jugador se guarda con el jugador, así que sobrevive a la muerte y al cambio de dimensión; `once_per_world` se guarda con el mundo.

`sets`, `teamSets` y `worldSets` se aplican cuando se activa la regla, después de que sus comprobaciones se cumplan y antes de construir la tarjeta, así que el propio texto de la tarjeta ya muestra los valores nuevos. `title` y `lines` pueden mostrar un valor sincronizado con `{data:name|fallback}`; mira [Datos sincronizados](05-creatures-and-hazards-1.md#datos-sincronizados).

La fuente de RDPL, `resourcedatapackloader:rdpl`, es la fuente por defecto de todo el texto: tarjetas, mensajes de Says, las notas de bienvenida y de espera, la introducción al mundo y los propios menús, chat, HUD y descripciones emergentes del juego. Sus variantes en negrita y cursiva son `resourcedatapackloader:rdpl_bold` y `resourcedatapackloader:rdpl_italic`. Las letras de la mesa de encantamientos siguen siendo las del juego.

RDPL incluye estas fuentes y caracteres. El `font` de una tarjeta, nota o introducción puede nombrar una fuente de RDPL por su nombre corto o por su id completo:

| Nombre                                               | Qué dibuja                                                                                                                                                                                                                   |
| ---------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl` (o `resourcedatapackloader:rdpl`)             | La fuente de RDPL, con cirílico (U+0400 a U+04FF) y el alfabeto rúnico (U+16A0 a U+16F8)                                                                                                                                     |
| `rdpl_runic` (o `resourcedatapackloader:rdpl_runic`) | Un cifrado de runas: las letras A a Z y a a z se dibujan como runas, y cualquier otro carácter se dibuja con la fuente de RDPL. Una pasada en negrita se dibuja en `rdpl_runic_bold` y una en cursiva en `rdpl_runic_italic` |
| Runas, U+16A0 a U+16F8                               | Escritas como los propios caracteres rúnicos (ᚠ ᚢ ᚦ ᚨ ᚱ ᚲ), en cualquier texto que dibuje la fuente de RDPL, chat incluido; las pasadas en negrita y cursiva conservan su variante                                           |

Una fuente de tarjeta es un PNG en `assets/<namespace>/textures/font/<name>.png`, una cuadrícula de 16 por 16 glifos dispuestos como en el propio `ascii.png` del juego, y la tarjeta se dimensiona según los anchos de glifo leídos de él. Un `<name>_cyrillic.png` a su lado, con la misma cuadrícula que contiene Unicode U+0400 a U+04FF, dibuja cirílico; sin él, el cirílico viene de las páginas propias del juego. Un `<name>_runes.png`, la misma cuadrícula con U+1600 a U+16FF, dibuja runas del mismo modo. Las versiones 1.20.1 y 1.21.1 leen en su lugar una definición de fuente en `assets/<namespace>/font/<name>.json`, cuyo proveedor `bitmap` puede apuntar al mismo PNG, de modo que un pack que incluye ambos archivos dibuja las mismas letras en las tres versiones. `minecraft:default` nombra la fuente del juego. Una fuente que ningún pack contiene recurre a la fuente del juego, con un aviso en `rdpl.log`.

Un pack cambia la fuente de RDPL incluyendo su propio `assets/resourcedatapackloader/textures/font/rdpl.png` (y `rdpl_bold.png`, `rdpl_italic.png` y sus hojas `_cyrillic.png` y `_runes.png`), que la sustituye en todas partes, incluido el texto del juego. Un pack que incluye `assets/minecraft/textures/font/ascii.png`, una copia de la de vanilla por ejemplo, da en cambio al texto propio del juego esa fuente, con el cirílico y las runas de las páginas del juego; el texto propio de RDPL conserva la fuente de RDPL salvo que `saysFont` sea `minecraft:default`.

Los títulos y líneas de las tarjetas, los mensajes de Says y las notas de bienvenida y de espera admiten las marcas en línea de la tabla en Introducción al mundo, Formato de texto: negrita, cursiva, negrita cursiva, tachado, código, enlaces y tramos rúnicos. Una pasada en negrita se dibuja con la variante `_bold` de la fuente y una en cursiva con su variante `_italic`; para una fuente sin esa variante, la pasada toma el estilo de negrita o cursiva del juego, y la tarjeta se dimensiona según las pasadas tal como se dibujan. Los jugadores sin el mod reciben las mismas marcas como formato de chat, y un tramo rúnico como sus letras normales.

### Reglas integradas

*tarjetas*

| Id                       | El mensaje                                                                           | De dónde sale su texto                                                                                                                 |
| ------------------------ | ------------------------------------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------- |
| `rdpl:gate_unlocked`     | Una puerta se abre                                                                   | `unlockedMessage` en [Puertas](06-the-world-2.md#puertas)                                                                              |
| `rdpl:gate_blocked`      | Una puerta cerrada hace volver a un jugador, en la barra de acción                   | `blockedMessage` en [Puertas](06-the-world-2.md#puertas)                                                                               |
| `rdpl:gate_stay`         | El tiempo que queda en la dimensión de una puerta, en la barra de acción             | `stayMessage` en [Puertas](06-the-world-2.md#puertas)                                                                                  |
| `rdpl:gate_expired`      | El tiempo de una puerta se agota, o un jugador es devuelto por ese motivo            | `onExpire.message` en [Puertas](06-the-world-2.md#puertas)                                                                             |
| `rdpl:gate_loot_left`    | El botín marcado se queda atrás cuando un jugador sale de la dimensión de una puerta | `dropOnLeave.message` en [Puertas](06-the-world-2.md#puertas)                                                                          |
| `rdpl:team_joined`       | Un jugador se une a un bando                                                         | el `displayName` del bando                                                                                                             |
| `rdpl:team_lead`         | El liderazgo de un bando llega a un jugador                                          | `leadSays` en [Equipos](#equipos)                                                                                                      |
| `rdpl:team_picked`       | Un jugador es elegido para un bando                                                  | el `displayName` del bando                                                                                                             |
| `rdpl:team_round_ended`  | La ronda terminó, así que se mueve a un jugador a un bando                           | el `displayName` del bando                                                                                                             |
| `rdpl:downed`            | Un jugador cae en lugar de morir                                                     | `down.says` en [Equipos](#equipos)                                                                                                     |
| `rdpl:revived`           | Un compañero reanima a un jugador caído                                              | `down.revivedSays` en [Equipos](#equipos)                                                                                              |
| `rdpl:lobby_joins`       | Un jugador que inicia sesión a mitad de ronda es enviado al vestíbulo                | `opens.joinsSays` en [El vestíbulo](#el-vestíbulo)                                                                                     |
| `rdpl:lobby_note`        | La línea del vestíbulo a media pantalla                                              | `opens.says`, `opens.leaderSays` en [El vestíbulo](#el-vestíbulo)                                                                      |
| `rdpl:scoring_results`   | La clasificación al final de una ronda, para cada jugador                            | `results.card`, `results.title`, `results.icon`, `results.image`, `results.background`, `results.seconds` en [Resultados](#resultados) |
| `rdpl:scoring_out`       | Un jugador eliminado                                                                 | `ends.outSays` en [Cómo termina una ronda](#cómo-termina-una-ronda)                                                                    |
| `rdpl:reset_lead`        | El líder reinicia la ronda                                                           | `reset.leadSays` en [Reiniciar una ronda](#reiniciar-una-ronda)                                                                        |
| `rdpl:reset_vote`        | Se convoca una votación de reinicio                                                  | `reset.voteSays`                                                                                                                       |
| `rdpl:reset_pass`        | La votación se aprueba                                                               | `reset.passSays`                                                                                                                       |
| `rdpl:reset_fail`        | La votación fracasa                                                                  | `reset.failSays`                                                                                                                       |
| `rdpl:portway_activated` | Un jugador añade un pasaje a su lista, en la barra de acción                         | el archivo de idioma                                                                                                                   |
| `rdpl:portway_refused`   | Un pasaje rechaza a un jugador, en la barra de acción                                | el archivo de idioma                                                                                                                   |
| `rdpl:portway_forgot`    | Una parada sale de la lista de un jugador, en la barra de acción                     | el archivo de idioma                                                                                                                   |
| `rdpl:anvil_waits`       | El trabajo de un yunque espera a un logro                                            | [Trabajo en el yunque](04-crafting-loot-and-trade.md#trabajo-en-el-yunque)                                                             |
| `rdpl:threat`            | Cambia la franja de amenaza de un jugador                                            | `threatSays`                                                                                                                           |
| `rdpl:prospect`          | Cada línea que informa un hallazgo de prospección                                    | el hallazgo                                                                                                                            |
| `rdpl:prospect_none`     | La prospección no encontró nada                                                      | el archivo de idioma                                                                                                                   |
| `rdpl:board_result`      | Una partida de tablero termina                                                       | el archivo de idioma                                                                                                                   |
| `rdpl:pregen_ended`      | La pregeneración termina o se detiene                                                | `pregenFinishedSays`, `pregenStoppedSays` en [Pregeneración](07-generating-the-world.md#pregeneración)                                 |
| `rdpl:retrogen_done`     | Una pasada de retrogeneración ha alcanzado todos los chunks en cola                  | `Caught up N existing chunk(s)`, no por un ajuste, en [Retrogen](07-generating-the-world.md#retrogen)                                  |
| `rdpl:pregen_running`    | La línea de progreso que ve un jugador al entrar durante la pregeneración            | `pregenRunningSays`                                                                                                                    |

`welcomeSays` no es una regla y conserva su logotipo; una regla `first_join` o `dimension_enter` se suma a él. Las cuentas atrás y los recuentos de una ronda en la barra de acción se quedan como los dejan sus ajustes.

## Diálogos

*modos de juego*

`<namespace>/dialogs/*.json`

El nombre del archivo lo eliges tú, solo se lee la carpeta, y varios archivos se apilan. Cada archivo es un diálogo, y su id es `<namespace>:<file name>`. Una variante de entidad abre un diálogo mediante su clave `dialog`: un clic derecho en esa entidad muestra entonces el nodo `start` del diálogo, en lugar de lo que la entidad haga normalmente con un clic derecho, como la pantalla de comercio de un aldeano.

```json
{
  "start": "hello",
  "title": "{npc}",
  "icon": "minecraft:emerald",
  "color": "3A2A10",
  "font": "mypack:runes",
  "nodes": {
    "hello": {
      "lines": ["Welcome, {player}.", "What brings you to {biome}?"],
      "replies": [
        { "text": "Who are you?", "goto": "who" },
        { "text": "I want work.", "runs": "mypack:give_work", "card": "mypack:work_card" },
        { "text": "Adventure only.", "when": { "gameMode": "adventure" } },
        { "text": "Goodbye." }
      ]
    },
    "who": { "title": "The Guide", "lines": ["I keep the road."], "replies": [{ "text": "Back.", "goto": "hello" }] }
  }
}
```

La primera respuesta va al nodo `who`, que tiene su propio `title` y una respuesta para volver. La segunda ejecuta una función y muestra una tarjeta. La tercera queda oculta salvo que el jugador esté en modo aventura, y la última no tiene `goto`, así que termina la conversación. Un panel más alto que la pantalla se desplaza con la rueda del ratón o con la barra de desplazamiento de su derecha.

### Claves del diálogo

*diálogos*

```json
{
  "start": "hello",
  "starts": [
    { "node": "returning", "when": { "advancement": "mypack:met_guide" } }
  ],
  "opens": "mypack:guide_talk_begins",
  "closes": "mypack:guide_talk_ends",
  "nodes": {
    "hello": {
      "lines": ["Welcome, {player}."],
      "replies": [
        { "text": "Trade a ruby for a map.", "takes": { "item": "mypack:ruby", "count": 1 }, "loot": "mypack:map_reward", "goto": "hello" },
        { "text": "Goodbye." }
      ]
    },
    "returning": { "lines": ["Back again?"], "replies": [{ "text": "Goodbye." }] }
  }
}
```

La conversación se abre en `returning` para un jugador que tiene el logro, y en `hello` para los demás. `opens` se ejecuta cuando se abre la conversación, después de elegir el nodo inicial, y `closes` se ejecuta cuando termina. La respuesta que toma un rubí está oculta para un jugador sin uno, y al elegirla se toma el rubí y luego se sortea el botín del mapa.

`opens` y `closes` admiten el objeto, con `runs` y los miembros de script junto a él. Una respuesta lleva sus miembros de script planos, junto a su `runs`. Un script de respuesta que devuelve `"cancel"` rechaza la elección y vuelve a dibujar el nodo, y su función no se ejecuta. El `when` de un inicio y el `when` de una respuesta también admiten un miembro `script`. Los miembros de script se detallan en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición).

```json
{
  "start": "hello",
  "opens": { "runs": "mypack:talk_opened", "scriptFile": "scripts/talk_opened.js" },
  "closes": { "scriptFile": "scripts/talk_closed.js", "args": { "npc": "smith" } }
}
```

Una respuesta de un nodo puede llevar su propio script de la misma forma:

```json
{ "text": "Quiero trabajo.", "runs": "mypack:give_work", "scriptFile": "scripts/work_pick.js", "args": { "pay": 5 } }
```

| Ajuste            | Tipo                                              | Por defecto              | Qué hace                                                                                                                                                                                                                                                                                              |
| ----------------- | ------------------------------------------------- | ------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `start`           | texto                                             | ninguno, obligatorio     | El nombre del nodo en el que se abre una conversación. Un diálogo cuyo `start` no es uno de sus nodos se descarta                                                                                                                                                                                     |
| `nodes`           | objeto                                            | ninguno, obligatorio     | Los nodos, cada uno con su propio nombre. Hasta 64                                                                                                                                                                                                                                                    |
| `title`           | texto                                             | el nombre de la variante | La primera línea del panel. `{npc}` es el nombre de la entidad                                                                                                                                                                                                                                        |
| `icon`            | texto                                             | `saysIcon`               | Igual que en una tarjeta, véase [La tarjeta](#la-tarjeta)                                                                                                                                                                                                                                             |
| `color`           | texto                                             | `saysColor`              | Igual que en una tarjeta, véase [La tarjeta](#la-tarjeta)                                                                                                                                                                                                                                             |
| `image`           | texto                                             | `saysImage`              | Igual que en una tarjeta, véase [La tarjeta](#la-tarjeta)                                                                                                                                                                                                                                             |
| `background`      | booleano                                          | `saysBackground`         | `true`: igual que en una tarjeta, véase [La tarjeta](#la-tarjeta). `false`: no se dibuja panel, borde ni franja de color                                                                                                                                                                              |
| `font`            | texto                                             | `saysFont`               | Igual que en una tarjeta, véase [La tarjeta](#la-tarjeta)                                                                                                                                                                                                                                             |
| `titleColor`      | texto                                             | `FFFFFF`                 | El color del título, como valor hexadecimal                                                                                                                                                                                                                                                           |
| `textColor`       | texto                                             | `E8E8E8`                 | El color de las líneas bajo el título, como valor hexadecimal                                                                                                                                                                                                                                         |
| `replyColor`      | texto                                             | `FFFFFF`                 | El color de las respuestas, como valor hexadecimal                                                                                                                                                                                                                                                    |
| `hoverColor`      | texto                                             | `FFFF55`                 | El color de la respuesta bajo el puntero, como valor hexadecimal                                                                                                                                                                                                                                      |
| `hoverBackground` | texto                                             | `FFFFFF`                 | El color de la banda detrás de la respuesta bajo el puntero, como valor hexadecimal. Se dibuja con un 25 % de opacidad                                                                                                                                                                                |
| `history`         | booleano                                          | `true`                   | `true`: mantiene los botones `<` y `>` con los que se retrocede por las líneas ya mostradas en esta conversación. `false`: los quita                                                                                                                                                                  |
| `starts`          | lista de objetos                                  | ninguno                  | Cada entrada es `{ "node", "when" }`, con `when` como en [Cuándo](#cuándo). La primera entrada cuyo `when` se cumple, o que no tiene ninguno, elige el nodo en el que se abre la conversación. `node` debe nombrar uno de los nodos. Si ninguna entrada se cumple, la conversación se abre en `start` |
| `opens`           | función                                           | ninguno                  | Se ejecuta como el jugador cuando se abre la conversación, después de elegir el nodo inicial                                                                                                                                                                                                          |
| `closes`          | función                                           | ninguno                  | Se ejecuta como el jugador cuando termina la conversación, sea como sea que termine                                                                                                                                                                                                                   |
| `requires`        | lista de ids de mod o espacios de nombres de pack | ninguno                  | El archivo se omite a menos que estén presentes todos                                                                                                                                                                                                                                                 |

### Claves del nodo

*diálogos*

| Ajuste    | Tipo  | Por defecto           | Qué hace                                                                                                                            |
| --------- | ----- | --------------------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `title`   | texto | el título del diálogo | Sustituye el `title` del diálogo mientras se muestra este nodo                                                                      |
| `lines`   | lista | ninguno               | Hasta dieciséis líneas. `{player}`, `{npc}`, `{dim}`, `{biome}` y `{day}` se rellenan                                               |
| `replies` | lista | ninguno               | Hasta ocho respuestas, mostradas como una lista numerada. Un nodo sin ninguna solo muestra sus líneas y la conversación termina ahí |

### Claves de la respuesta

*diálogos*

| Ajuste      | Tipo     | Por defecto          | Qué hace                                                                                                                                                                                                                                                                                                                                                            |
| ----------- | -------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `text`      | texto    | ninguno, obligatorio | La respuesta tal como la lee el jugador. Una respuesta sin `text` se descarta                                                                                                                                                                                                                                                                                       |
| `goto`      | texto    | ninguno              | El nodo al que se pasa después, por su nombre. Una respuesta cuyo `goto` no nombra ningún nodo se descarta                                                                                                                                                                                                                                                          |
| `card`      | texto    | ninguno              | El id de una regla de [Tarjetas](#tarjetas), que se muestra al elegir la respuesta. Se omiten su `when`, `repeat` y `cooldown`, y su `runs` se ejecuta igualmente                                                                                                                                                                                                   |
| `runs`      | texto    | ninguno              | Una función que se ejecuta como el jugador al elegir la respuesta. Así es como una respuesta ejecuta comandos                                                                                                                                                                                                                                                       |
| `when`      | objeto   | ninguno              | Las condiciones de [Cuándo](#cuándo). Una respuesta que no las cumple queda oculta                                                                                                                                                                                                                                                                                  |
| `close`     | booleano | `true` sin `goto`    | `true`: termina la conversación tras la elección. No hace nada si `goto` está definido. `false`: la conversación no termina tras la elección                                                                                                                                                                                                                        |
| `trade`     | booleano | `false`              | `true`: abre los intercambios del propio interlocutor tras la elección y termina la charla, así que `goto` se ignora. Un interlocutor que no es comerciante o está ocupado comerciando no abre nada, y la charla termina igualmente. `false`: no se abre ningún intercambio, y `goto` no se ignora                                                                  |
| `sets`      | objeto   | ninguno              | Valores sincronizados que se fijan para el jugador que elige, como `name: value`. Mira [Datos sincronizados](05-creatures-and-hazards-1.md#datos-sincronizados)                                                                                                                                                                                                     |
| `takes`     | objeto   | ninguno              | Un ítem que toma la respuesta, como `{ "item", "count" }`, con `count` valiendo 1 si se omite. La respuesta queda oculta para un jugador que no lo tenga. Al elegirla se vuelve a comprobar al jugador, y el nodo se dibuja otra vez si no lo tiene; si lo tiene, se le quita el ítem. Un ítem que no nombra nada utilizable omite la respuesta y registra un error |
| `loot`      | texto    | ninguno              | Una tabla de botín que se sortea para el jugador que eligió, después de `runs` y `card` de la elección                                                                                                                                                                                                                                                              |
| `worldSets` | objeto   | ninguno              | Valores sincronizados que se fijan para todo el mundo, con la misma forma                                                                                                                                                                                                                                                                                           |
| `teamSets`  | objeto   | ninguno              | Valores sincronizados que fijar para el equipo del jugador para el que se activa la regla, con la misma forma                                                                                                                                                                                                                                                       |

Una elección ejecuta primero `runs`, luego muestra `card` y después pasa a `goto` o termina la conversación. Un diálogo no guarda estado propio: no se guarda y una conversación que se cerró, o que se cortó al desconectarse el jugador, no se puede reanudar. Una rama que deba recordar algo asigna una puntuación o una etiqueta en su función.

Una elección asigna primero `sets`, `teamSets` y `worldSets`, y luego ejecuta `runs`. El `title` de un diálogo, el `title` y las `lines` de un nodo, y el `text` de una respuesta pueden mostrar un valor sincronizado con `{data:name|fallback}`, y `when` en una respuesta puede comprobar uno con `data`; mira [Datos sincronizados](05-creatures-and-hazards-1.md#datos-sincronizados). Un nodo muestra los valores tal como están cuando se dibuja, así que una respuesta que fija uno y pasa a otro nodo muestra allí el valor nuevo.

Un cliente con el mod muestra un diálogo como un panel cerca del borde inferior de la pantalla, con una fila por cada respuesta. Haz clic en una fila o pulsa su número, del 1 al 8; Esc o la tecla del inventario cierra la conversación. Un cliente vanilla recibe el mismo texto como líneas de chat, donde cada respuesta es un `[n]` en el que se puede hacer clic y que ejecuta `/rdplserver talk n`. El servidor solo acepta una elección mientras la entidad esté viva y a un máximo de 8 bloques del jugador, e ignora un número que el nodo actual no tiene; la pantalla se cierra sola cuando el jugador se aleja más de 8 bloques. Un `start` ausente, una respuesta sin `text` y un `goto` desconocido se registran en el log y descartan el diálogo o la respuesta; una variante de entidad cuyo `dialog` no aporta ningún pack se registra y se queda sin diálogo.

## Dados y mazos

*modos de juego*

`<namespace>/dice/*.json`

El nombre del archivo lo eliges tú, y varios archivos se acumulan. Un archivo nombra dados cuyas caras llevan pesos, mazos de cartas de los que se roba sin devolver, quién oye una tirada por defecto y la redacción de los resultados. Las tiradas se hacen con [`/rdplserver game`](11-reference.md#juegos) y con cualquier ítem que tenga [`rolls`](03-blocks-and-items-2.md#claves-de-archivo-de-ítems).

```json
{
  "audience": "all",
  "dice": {
    "fate": { "plus": 1, "blank": 2, "minus": 1 }
  },
  "decks": {
    "mobs": ["Creeper", "Zombie", "Skeleton", "Enderman"]
  },
  "says": {
    "pickplayer": "{player} picks {result}",
    "pickteam": "{player} picks the team {result}",
    "heads": "Heads",
    "tails": "Tails",
    "lastnone": "Nobody has rolled yet",
    "nobody": "Nobody is here to hear it",
    "notallowed": "You may not do that",
    "usage": "Use: /rdplserver game coin",
    "die": "{player} rolls {dice}d{sides}: {result}",
    "packdie": "{player} rolls the {die}: {result}",
    "dice": "{player} rolls {dice}: {rolls} makes {result}",
    "advantage": "{player} rolls {dice} with advantage: {first}, {second}, so {result}",
    "disadvantage": "{player} rolls {dice} with disadvantage: {first}, {second}, so {result}",
    "pickmember": "{player} picks {result} from {team}",
    "draw": "{player} draws {result} from {deck}, {left} left",
    "reshuffled": "{player} reshuffles {deck} and draws {result}, {left} left",
    "shuffle": "{player} shuffles {deck}, {left} cards",
    "left": "{left} cards left in {deck}",
    "empty": "{deck} is empty",
    "nodeck": "There is no deck called {deck}",
    "teamroll": "{member} rolls {dice}: {result}",
    "teamrollwin": "The team roll comes to {result}, {score} points",
    "tiebreak": "{objective} is tied between {sides}: {result} wins",
    "notie": "{objective} is not tied",
    "noobjective": "There is no objective called {objective}",
    "turn": "{group} to move, {seconds} seconds",
    "turnclock": "{group}: {seconds} seconds",
    "turnwarn": "{group}: only {seconds} seconds left",
    "turnout": "{group} ran out of time",
    "turnpass": "{group} passes",
    "turngap": "Next turn in {seconds} seconds",
    "notturn": "It is not your turn",
    "noturns": "Turns are not running",
    "badsides": "{sides} is not a number of sides",
    "badroll": "{roll} is not a roll",
    "badaudience": "{audience} is not an audience",
    "nodie": "There is no die called {name}",
    "noteam": "There is no team called {team}",
    "coin": "{player} tosses the old coin: {result}"
  }
}
```

Un mazo en su forma de objeto puede actuar sobre la carta que roba. `runs` da al texto de una carta una función que se ejecuta como el jugador que la robó, y `loot` le da una tabla de botín cuyos objetos van a ese jugador. Una carta sin entrada, y un mazo sin estas claves, solo imprime su línea de chat como antes. Un texto que no es una de las cartas del mazo se registra y se deja fuera. Ejecutado desde la consola o un bloque de comandos, la función se ejecuta como el servidor y no se da botín.

```json
{
  "decks": {
    "fortune": {
      "cards": ["Gold", "Curse", "Nothing"],
      "runs": { "Curse": "mypack:bad_luck" },
      "loot": { "Gold": "mypack:fortune_gold" }
    }
  }
}
```

Los valores `runs` por carta de un mazo admiten el objeto, así que la función de una carta puede llevar sus propios miembros de script junto a `runs`. Primero se ejecuta la función y luego el script. Los miembros de script se detallan en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición).

```json
{
  "decks": {
    "fortune": {
      "cards": ["Gold", "Curse"],
      "runs": { "Curse": { "runs": "mypack:bad_luck", "scriptFile": "scripts/curse.js", "args": { "power": 2 } } }
    }
  }
}
```

| Clave del mazo | Tipo                    | Predeterminado | Qué hace                                                                                                                                           |
| -------------- | ----------------------- | -------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `runs`         | objeto de texto a texto | vacío          | Texto de carta a la función que se ejecuta cuando se roba la carta, después del botín. Se ejecuta como el jugador que roba la carta                |
| `loot`         | objeto de texto a texto | vacío          | Texto de carta a la tabla de botín que se sortea en el inventario del jugador que roba cuando se roba la carta, antes de que se ejecute la función |

Una carta `roll` puede coincidir con una carta robada con `drew`, y un script puede escuchar cada tirada con `dice_roll`.

| Clave      | Tipo             | Por defecto | Qué hace                                                                                                                                                                                                                                                                                                        |
| ---------- | ---------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | lista de cadenas | ninguno     | Ids de mod, espacios de nombres de paquete u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                                         |
| `audience` | texto            | `all`       | Quién oye una tirada que no nombra la suya: `self`, `team`, `all`, `radius <blocks>` o `silent`. Vale el primer pack que lo fija; uno posterior se anota en el registro                                                                                                                                         |
| `dice`     | objeto           | vacío       | Nombre del dado a un objeto de cara y peso. Una cara de peso 2 sale el doble que una de peso 1. Los pesos son enteros de 1 o más                                                                                                                                                                                |
| `decks`    | objeto           | vacío       | Nombre del mazo a su lista de cartas, o a un objeto `{ "cards": [...], "reshuffle": false }`. `reshuffle` es `true` si no se indica: robar de un mazo vacío baraja todas las cartas y roba. Con `false` el mazo sigue vacío hasta `game deck shuffle`. La forma de objeto también admite `runs` y `loot`, abajo |
| `says`     | objeto           | vacío       | Clave de redacción a texto, que sustituye la redacción propia del mod en todos los idiomas. Las claves y sus marcadores están abajo                                                                                                                                                                             |

Un nombre de dado o de mazo pertenece al primer pack que lo carga. Otro pack con el mismo nombre, o con el nombre `coin`, queda fuera con un error en el registro. Un dado del pack se tira con `game die <name>` y muestra su cara; guardado como puntuación, cuenta como el puesto de la cara en el archivo, empezando en 1.

Un mazo es una pila que se va agotando. `game deck draw <name>` roba una carta al azar de lo que queda, y nada vuelve hasta que el mazo vacío se baraja solo en el siguiente robo o `game deck shuffle <name>` devuelve todas las cartas. La pila se guarda con el mundo, así que un reinicio no la baraja.

Cada tirada usa el azar propio del mundo y se escribe en el registro con quién la hizo, qué hizo y qué salió. `game last` muestra las más recientes. Los resultados salen como líneas de chat normales construidas en el servidor, así que también los lee un jugador sin el mod. La notación de dados se lee como cantidad, `d`, caras y un modificador opcional: `3d8-2` son tres dados de ocho caras sumados, menos 2, y `d20` es un dado de veinte caras. El chat y el registro escriben la tirada con palabras, como «Boss tira 3 dados de ocho caras, menos 2: [2, 6, 7] = 13», y `{dice}` contiene esa redacción.

Un objeto puede guardar lo que tira, y una tarjeta puede responder a una tirada. El objeto de abajo tira `2d6` al usarse, lo comunica a la audiencia y escribe el total como puntuación de quien lo sostiene en el objetivo `dice_total`. La tarjeta se muestra cuando alguien tira `2d6` y saca 10 o más, y ejecuta una función que puede leer esa puntuación.

```json
{
  "type": "basic",
  "rolls": "2d6",
  "rollStore": "dice_total",
  "cooldown": 20,
  "variants": { "dice_pair": { "meta": 0 } }
}
```

```json
{
  "trigger": "roll",
  "roll": "2d6",
  "atLeast": 10,
  "title": "Un golpe de suerte",
  "lines": ["{player} sacó una tirada alta."],
  "runs": "mypack:lucky_throw"
}
```

Tanto `/rdplserver game` como la tirada de un objeto activan la tarjeta, una vez guardada la puntuación. Una tirada desde la consola o un bloque de comandos no tiene jugador, así que no activa ninguna tarjeta. Sin `rollStore` y `roll`, el objeto y la tarjeta se comportan como antes.

| Clave de redacción                                            | Marcadores                                                      |
| ------------------------------------------------------------- | --------------------------------------------------------------- |
| `coin`, `pickplayer`, `pickteam`                              | `{player}`, `{result}`                                          |
| `heads`, `tails`, `lastnone`, `nobody`, `notallowed`, `usage` | ninguno                                                         |
| `die`                                                         | `{player}`, `{dice}`, `{sides}`, `{result}`                     |
| `packdie`                                                     | `{player}`, `{die}`, `{result}`                                 |
| `dice`                                                        | `{player}`, `{dice}`, `{rolls}`, `{result}`                     |
| `advantage`, `disadvantage`                                   | `{player}`, `{dice}`, `{first}`, `{second}`, `{result}`         |
| `pickmember`                                                  | `{player}`, `{team}`, `{result}`                                |
| `draw`, `reshuffled`                                          | `{player}`, `{deck}`, `{result}`, `{left}`                      |
| `shuffle`                                                     | `{player}`, `{deck}`, `{left}`                                  |
| `left`, `empty`, `nodeck`                                     | `{deck}` y `{left}` para `left`                                 |
| `teamroll`                                                    | `{member}`, `{dice}`, `{result}`                                |
| `teamrollwin`                                                 | `{result}`, `{score}`                                           |
| `tiebreak`                                                    | `{objective}`, `{sides}`, `{result}`                            |
| `notie`, `noobjective`                                        | `{objective}`                                                   |
| `turn`, `turnclock`, `turnwarn`                               | `{group}`, `{seconds}`                                          |
| `turnout`, `turnpass`                                         | `{group}`                                                       |
| `turngap`                                                     | `{seconds}`                                                     |
| `notturn`, `noturns`                                          | ninguno                                                         |
| `badsides`, `badroll`, `badaudience`, `nodie`, `noteam`       | `{sides}`, `{roll}`, `{audience}`, `{name}`, `{team}` por orden |

La redacción propia del mod está en sus archivos de idioma como `rdpl.game.<key>`, así que un pack de recursos también puede cambiarla idioma por idioma.

## Juegos de tablero

*modos de juego*

`<namespace>/games/*.json`

Un archivo es un juego de tablero, y su nombre es el del archivo. Fija el tablero, los dos bandos, las piezas y cómo se mueven, la posición inicial y lo que paga un resultado. `game board start <game> <board>` monta un tablero donde está quien lo envía, o en la posición indicada: las casillas se colocan un bloque más abajo, las columnas van hacia el este y las filas hacia el sur, y cada pieza es un mob que elige el pack, quieta, muda e invulnerable, con el nombre de su bando. Una pieza capturada queda al lado del tablero.

```json
{
  "name": "Chess",
  "board": { "files": 8, "ranks": 8, "light": "minecraft:quartz_block", "dark": "minecraft:coal_block" },
  "quiet": false,
  "sides": [
    { "name": "White", "color": "white" },
    { "name": "Black", "color": "dark_gray" }
  ],
  "pieces": {
    "pawn": {
      "letter": "p", "value": 1, "mobs": ["minecraft:snowman", "minecraft:zombie"],
      "moves": [
        { "steps": [[0, 1]], "captures": "never", "firstRange": 2 },
        { "steps": [[-1, 1], [1, 1]], "captures": "only" }
      ],
      "enPassant": true, "promotes": ["queen", "rook", "bishop", "knight"]
    },
    "knight": {
      "letter": "n", "value": 3, "mobs": ["minecraft:horse", "minecraft:skeleton_horse"],
      "moves": [{ "steps": [[1, 2], [2, 1], [2, -1], [1, -2], [-1, -2], [-2, -1], [-2, 1], [-1, 2]] }]
    },
    "bishop": {
      "letter": "b", "value": 3, "mobs": ["minecraft:villager", "minecraft:witch"],
      "moves": [{ "steps": [[1, 1], [1, -1], [-1, -1], [-1, 1]], "slides": true }]
    },
    "rook": {
      "letter": "r", "value": 5, "mobs": ["minecraft:villager_golem", "minecraft:wither_skeleton"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1]], "slides": true }]
    },
    "queen": {
      "letter": "q", "value": 9, "mobs": ["minecraft:polar_bear", "minecraft:blaze"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1], [1, 1], [1, -1], [-1, -1], [-1, 1]], "slides": true }]
    },
    "king": {
      "letter": "k", "value": 0, "royal": true, "castles": "rook", "mobs": ["minecraft:evocation_illager", "minecraft:vindication_illager"],
      "moves": [{ "steps": [[1, 0], [0, 1], [-1, 0], [0, -1], [1, 1], [1, -1], [-1, -1], [-1, 1]] }]
    }
  },
  "setup": ["RNBQKBNR", "PPPPPPPP", "........", "........", "........", "........", "pppppppp", "rnbqkbnr"],
  "rules": { "quietDraw": 100, "repeatDraw": 3, "respectsClaims": true, "fakePlayers": false, "reach": 12 },
  "seat": { "advancement": "mypack:chess_club" },
  "clock": { "minutes": 10, "addSeconds": 2 },
  "ai": 2,
  "result": { "objective": "boardwins", "win": 3, "draw": 1, "loss": -1, "wins": "mypack:chess_won", "loses": "mypack:chess_lost", "draws": "mypack:chess_drawn", "loot": "mypack:chess_prize" }
}
```

Las claves de resultado `wins`, `loses` y `draws` admiten el objeto, con `runs` y los miembros de script junto a él. Primero se ejecuta la función y luego el script. Los miembros de script se detallan en [Scripts en cualquier definición](09-control-1.md#scripts-en-cualquier-definición).

```json
{
  "result": { "objective": "boardwins", "win": 3, "draw": 1, "loss": -1, "wins": { "runs": "mypack:chess_won", "scriptFile": "scripts/chess_won.js" } }
}
```

| Clave                | Tipo              | Por defecto           | Qué hace                                                                                                                                                                                                                                                                                                        |
| -------------------- | ----------------- | --------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`           | lista de cadenas  | ninguno               | Ids de mod, espacios de nombres de paquete u opciones `config:` que deben estar presentes, como en cualquier definición                                                                                                                                                                                         |
| `name`               | texto             | el nombre del archivo | El nombre que se ve en el chat y en el resultado                                                                                                                                                                                                                                                                |
| `board`              | objeto            | 8 por 8               | `files` y `ranks`, de 2 a 16 cada uno, y los estados de bloque `light` y `dark` que se ponen bajo las casillas. Si faltan, el suelo queda como está                                                                                                                                                             |
| `sides`              | lista             | `White`, `Black`      | Dos objetos de `name` y `color`, un color de chat. El primer bando mueve primero y se coloca con las letras mayúsculas                                                                                                                                                                                          |
| `pieces`             | objeto            | ninguno               | Nombre de pieza a un objeto con las claves de pieza de abajo                                                                                                                                                                                                                                                    |
| `setup`              | lista             | ninguno               | Un texto por fila, la fila 1 primero. La letra de una pieza la coloca, en mayúscula para el primer bando y en minúscula para el segundo, y `.` deja la casilla vacía                                                                                                                                            |
| `rules`              | objeto            | ninguno               | `mustCapture`, `chainCaptures`, `quietDraw`, `repeatDraw`, `respectsClaims`, `fakePlayers` y `reach`, abajo                                                                                                                                                                                                     |
| `clock`              | objeto            | ninguno               | `minutes` para cada bando y `addSeconds` que se suman tras cada jugada. Pierde el bando al que se le acaba el tiempo                                                                                                                                                                                            |
| `ai`                 | número            | `2`                   | El nivel del ordenador, de 1 a 4, para un bando que nadie tiene                                                                                                                                                                                                                                                 |
| `result`             | objeto            | ninguno               | El `objective` que se paga al acabar la partida, con los puntos `win`, `draw` y `loss`, 1, 0 y 0 si faltan                                                                                                                                                                                                      |
| `result.paysSelf`    | verdadero o falso | `true`                | `true`: un jugador que tiene los dos bandos cobra por ambos. `false`: no se cobra nada cuando un jugador tiene los dos bandos                                                                                                                                                                                   |
| `result.paysClosed`  | verdadero o falso | `true`                | `true`: se pagan puntos mientras la puntuación está cerrada, como durante una espera en el vestíbulo. `false`: no se paga nada mientras la puntuación está cerrada. Nunca se pagan puntos a una ronda que ya terminó                                                                                            |
| `result.paysMembers` | verdadero o falso | `false`               | `true`: los puntos van a cada miembro conectado del equipo del titular, según digan `individuals` y `teamTotals` del objetivo. `false`: se paga la fila propia del titular                                                                                                                                      |
| `result.wins`        | texto             | ninguno               | Una función que se ejecuta como cada jugador conectado que tiene el bando ganador, cuando una partida termina con un ganador. No se ejecuta para un jugador que tiene ambos bandos mientras `paysSelf` es `false`                                                                                               |
| `result.loses`       | texto             | ninguno               | Una función que se ejecuta como cada jugador conectado que tiene el bando perdedor, cuando una partida termina con un ganador. Misma regla para un jugador que tiene ambos bandos                                                                                                                               |
| `result.draws`       | texto             | ninguno               | Una función que se ejecuta como cada jugador conectado que tiene cualquiera de los dos bandos, cuando una partida termina en tablas. La misma regla vale para un jugador que tiene los dos bandos                                                                                                               |
| `result.loot`        | texto             | ninguno               | Una tabla de botín que se sortea para cada jugador conectado que tiene el bando ganador, con las pilas yendo al inventario del jugador. No se sortea nada en un empate                                                                                                                                          |
| `seat`               | objeto            | ninguno               | Una condición `when`, como en una carta, que un jugador debe cumplir para ocupar un asiento libre. Un jugador que no la cumple es rechazado con una línea de chat y no ocupa el asiento. Un asiento ya ocupado no vuelve a comprobarse                                                                          |
| `quiet`              | verdadero o falso | `false`               | `true`: quita del chat las líneas de jugadas, de pieza elegida y de jaque. Los rechazos y el resultado se siguen enviando, y cada jugada sigue quedando en `logs/rdpl.log`. `false`: también se envían al chat. Los rechazos y el resultado se siguen enviando, y cada jugada sigue quedando en `logs/rdpl.log` |

| Clave de pieza | Tipo              | Qué hace                                                                                                                                                                                                                                                                                                                                                                          |
| -------------- | ----------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `letter`       | texto             | La letra que se usa en `setup` y en `game board show`                                                                                                                                                                                                                                                                                                                             |
| `value`        | número            | Lo que vale para el ordenador                                                                                                                                                                                                                                                                                                                                                     |
| `mobs`         | lista             | El mob de cada bando, el primer bando primero. `mob` da una para ambos                                                                                                                                                                                                                                                                                                            |
| `moves`        | lista             | Pasos como objetos: `steps`, una lista de desplazamientos `[file, rank]` vistos desde el extremo del tablero de cada bando; `slides`, para seguir hasta que algo lo impida; `captures`, `both` (por defecto), `never`, `only` o `hop`, que salta una pieza del otro bando a la casilla vacía de detrás y la captura; y `firstRange`, cuántos pasos puede dar en su primera jugada |
| `royal`        | verdadero o falso | `true`: el bando pierde cuando esta pieza recibe jaque mate, y ninguna jugada puede dejarla atacada. `false`: la pieza no es real, y el jaque mate no termina la partida por ella. Sin pieza real, pierde el bando que se queda sin jugadas                                                                                                                                       |
| `enPassant`    | verdadero o falso | `true`: puede capturar una pieza que acaba de pasar dos casillas a su lado. `false`: no puede capturar al paso                                                                                                                                                                                                                                                                    |
| `castles`      | texto             | Una pieza compañera: esta pieza se mueve dos casillas hacia una compañera que no se ha movido, que salta por encima de ella                                                                                                                                                                                                                                                       |
| `promotes`     | lista             | En qué puede convertirse en la última fila. Se usa la primera salvo que la jugada nombre otra                                                                                                                                                                                                                                                                                     |

| Regla            | Qué hace                                                                                                                                                                                                                                                                                                                                |
| ---------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `mustCapture`    | Un bando que puede capturar debe capturar                                                                                                                                                                                                                                                                                               |
| `chainCaptures`  | Tras un salto que captura, la misma pieza sigue capturando mientras pueda                                                                                                                                                                                                                                                               |
| `quietDraw`      | Cuántas jugadas seguidas, contando ambos bandos, pueden pasar sin una captura ni una jugada de una pieza que puede promocionar antes de que la partida quede en tablas. 0 nunca da tablas                                                                                                                                               |
| `respectsClaims` | `true`: un jugador necesita el permiso de la reclamación en la casilla (el bloque de la casilla para un clic sobre la casilla o una pieza, la casilla de partida para `game board move`) para elegir, mover u ocupar un asiento; a un jugador rechazado se le envía una línea de chat. `false` (por defecto): no se piden reclamaciones |
| `fakePlayers`    | `false`: un jugador falso, como una máquina o un dispensador, es rechazado en cada clic y movimiento. `true` (el predeterminado): juega como cualquiera                                                                                                                                                                                 |
| `reach`          | Cuántos bloques desde la posición inicial del tablero puede estar un jugador, en la dimensión del tablero, para hacer clic en una pieza o casilla o usar `game board move`. 0 (el predeterminado) no fija límite                                                                                                                        |
| `repeatDraw`     | La partida queda en tablas cuando la misma posición, con el mismo bando por mover, aparece este número de veces; 3 es la triple repetición del ajedrez. Solo cuentan las posiciones desde la última captura o jugada de una pieza que puede promocionar. 0 nunca da tablas                                                              |

Un bando pertenece al primer jugador que hace clic derecho en una de sus piezas, o a su equipo del marcador si está en uno, de modo que cualquier miembro puede jugarlo después. Un bando que nadie tiene lo juega el ordenador en cuanto se toma el otro bando, o enseguida cuando `game board ai` le fija un nivel; el ordenador piensa fuera del hilo del servidor, y su jugada se hace en él. Haz clic derecho en una pieza para ver adónde puede ir, y luego clic derecho en una casilla o en una pieza del otro bando para moverla allí. `game board move` hace lo mismo con nombres de casilla, como `e2 e4`, con un nombre de pieza al final para una promoción. Cuando una jugada promociona y `promotes` nombra más de una pieza, el jugador elige entre opciones del chat en las que se puede hacer clic; si no elige en 10 segundos o hace clic en el tablero, se juega la primera. El ordenador elige la que considera mejor. Una pieza que captura golpea primero a la capturada, con un gesto de golpear, un destello de daño y un sonido de impacto pero sin daño, y la pieza capturada pasa luego a su fila junto al tablero.

`game board resign` abandona la partida. `game board draw` ofrece tablas, que el otro bando acepta con el mismo comando; el ordenador las rechaza cuando va mejor. `game board takeback` pide deshacer la última jugada de quien lo pide, y el otro bando acepta con el mismo comando; contra el ordenador se deshace al momento.

Un tablero se guarda en los datos guardados del mundo como su lista de jugadas. Cuando el mundo carga o el pack se recarga, la posición se reproduce desde esa lista, las piezas se vuelven a colocar según ella y se quita cualquier pieza anterior del tablero.

Al final, `result` paga al titular de cada bando en su objetivo, como fila de jugador o de equipo. El resultado llega a los jugadores cerca del tablero y a quienes tienen un bando, como la tarjeta `rdpl:board_result` cuando un archivo de tarjetas fija ese id y como una línea de chat si no. La redacción está en los archivos de idioma del mod como `rdpl.game.board.<key>`.

---

[Contenido](../../HOWTO.md#español) · [← Anterior](07-generating-the-world.md) · [Siguiente →](09-control-1.md)
