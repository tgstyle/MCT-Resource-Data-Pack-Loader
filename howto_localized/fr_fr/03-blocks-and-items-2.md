[Sommaire](../../HOWTO.md#français) · [← Précédent](03-blocks-and-items-1.md) · [Suivant →](04-crafting-loot-and-trade.md)

## Fluides

*blocs et objets*

`<namespace>/fluids/*.json`

Le chemin du fichier est le nom de registre du bloc du fluide. `name` nomme le fluide lui-même, son seau et ses clés de langue, et vaut le chemin du fichier sauf si le fichier le définit.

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

| Clé           | Requis | Valeur                                                                       | Défaut                        | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------- | ------ | ---------------------------------------------------------------------------- | ----------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`        | non    | texte                                                                        | le nom du fichier             | Le nom de registre du fluide et de son seau (`<name>_bucket`) ; le bloc garde le chemin du fichier                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `still`       | non    | chemin de texture                                                            | eau vanilla immobile          | Texture du fluide immobile                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `flow`        | non    | chemin de texture                                                            | eau vanilla courante          | Texture du fluide courant                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `color`       | non    | couleur hexadécimale                                                         | aucun                         | Teinte appliquée à ces textures. Sur les textures d'eau par défaut, elle est multipliée par le bleu de l'eau de 1.12.2, de sorte qu'une couleur choisie pour 1.12.2 rend ici la même                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `bucket`      | non    | booléen                                                                      | `true`                        | `true` : enregistre un seau pour lui. `false` : il n'a pas de seau                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `luminosity`  | non    | 0 à 15                                                                       | `0`                           | Lumière émise                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `density`     | non    | entier                                                                       | `1000`                        | Négatif, il flotte vers le haut, comme un gaz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `temperature` | non    | entier, en kelvins                                                           | `300`                         | L'eau est à 300, la lave à 1300                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `viscosity`   | non    | entier                                                                       | `1000`                        | À quel point il s'écoule lentement : le fluide avance une fois tous les viscosity / 200 ticks. L'eau est à 1000, la lave à 6000                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `gaseous`     | non    | booléen                                                                      | `false`                       | `true` : traité comme un gaz. `false` : ce n'est pas un gaz                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `creativeTab` | non    | nom d'onglet                                                                 | aucun                         | L'onglet où apparaît le seau                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `rarity`      | non    | `common`, `uncommon`, `rare`, `epic` ou une couleur de chat telle que `gold` | `common`                      | La rareté du fluide, que lisent les autres mods ; le nom du seau n'en dépend pas. Un nom inconnu journalise "Unknown rarity" et `common` est utilisé                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `overlay`     | non    | chemin de texture                                                            | aucun                         | Texture dessinée sur un côté du fluide qui s'appuie contre une face pleine, comme du verre. RDPL n'ajoute aucune entrée d'atlas pour elle : gardez-la sous `textures/block/`, ou ajoutez-la à l'atlas des blocs du pack                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `fillSound`   | non    | nom de son                                                                   | le son de remplissage du seau | Joué quand le fluide est ramassé. Un son inexistant est journalisé et le défaut est utilisé                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `emptySound`  | non    | nom de son                                                                   | le son de vidage du seau      | Joué quand le fluide est versé, avec le même repli                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `isFinite`    | non    | booléen                                                                      | aucun                         | Sans effet sur cette version, et journalisé comme un avertissement                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `block`       | non    | objet                                                                        |                               | Le bloc du fluide. `material` (`water`) : `water` permet de nager et de se noyer, fait flotter les bateaux, éteint les créatures en feu, garde les terres labourées humides et s'évapore quand on le verse dans le Nether ; `lava` enflamme tout ce qui s'y trouve, ne permet ni de nager ni de se noyer et utilise les sons du seau de lave ; tout autre matériau ne fait rien de tout cela. `flammability` (`0`) et `fireSpread` (`0`) : avec quelle facilité le feu consume le bloc et s'en propage. `quantaPerBlock` (`0`, lu comme 8) : jusqu'où il s'écoule depuis une source, un bloc de moins que le nombre comme sur 1.12.2 ; les fluides atteignent ici 1, 2, 3 ou 7 blocs, de sorte que 4 et 5 s'écoulent sur 3 blocs et 6 et plus sur 7. `potions` (aucun, une liste d'effets donnés à tout ce qui s'y trouve, chacun écrit `potion,duration,amplifier` avec une quatrième partie facultative `true` pour un effet ambiant) |
| `requires`    | non    | liste d'ids de mods ou de namespaces de packs                                | aucun                         | Le fichier est ignoré à moins que tous soient présents                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |

### Écoulement

Les clés d'écoulement se placent dans `block`, à côté de `material`. Une clé absente conserve la valeur propre au fluide, donc un fluide sans aucune de ces clés s'écoule comme aujourd'hui.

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

| Clé           | Requis | Valeur          | Défaut                  | Rôle                                                                                                                                                                                                       |
| ------------- | ------ | --------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `flowTicks`   | non    | int, 1 ou plus  | depuis `viscosity`      | Ticks entre les pas d'écoulement. Prime sur `viscosity`, pour l'écoulement seulement                                                                                                                       |
| `spread`      | non    | int, 1 à 15     | depuis `quantaPerBlock` | Blocs qu'une source atteint sur les côtés. Prime sur `quantaPerBlock`. Les versions modernes s'arrêtent à 7 et écrivent un avertissement dans le journal                                                   |
| `infinite`    | non    | booléen         | `false`                 | `true` : deux sources à côté d'un bloc qui coule, avec un solide ou une source au-delà, forment une nouvelle source. `false` : elles n'en forment pas                                                      |
| `infiniteIn`  | non    | objet           | aucun                   | `biomes` et/ou `dimensions` : là où deux sources placées à côté d'un bloc liquide qui coule en créent une nouvelle, même quand `infinite` vaut `false`. Cela s'ajoute à `infinite`, sans jamais le retirer |
| `byDimension` | non    | liste de lignes | aucune                  | La première ligne dont `dimensions` correspond l'emporte. Chaque ligne demande `dimensions` et peut fixer `flowTicks`, `spread` et `infinite`. Une clé absente revient à la valeur du fluide               |

### Créatures

Les clés de créatures se placent dans `block.creatures` et s'appliquent aux entités vivantes dans le fluide. Une clé absente conserve ce que le matériau du fluide fait aujourd'hui.

```json
{
  "block": {
    "creatures": { "damage": 2.0, "damageEvery": 20, "damageType": "magic", "fireSeconds": 0, "drown": true, "swim": true, "push": 0.007, "drag": 0.6 }
  }
}
```

| Clé           | Requis | Valeur           | Défaut                                            | Rôle                                                                                                                                                                                                                                                                                                 |
| ------------- | ------ | ---------------- | ------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `damage`      | non    | float            | aucun, 4 sur la lave                              | Dégâts à chaque tick `damageEvery`. Sur un matériau lave, définir `damage` ou `fireSeconds` désactive la brûlure de lave intégrée, ces clés décident donc seules                                                                                                                                     |
| `damageEvery` | non    | int, 1 ou plus   | `20`                                              | Ticks entre les coups, comptés sur le compteur de ticks propre à l'entité                                                                                                                                                                                                                            |
| `damageType`  | non    | chaîne           | `generic`                                         | `lava`, `in_fire`, `on_fire`, `drown`, `magic`, `wither`, `hot_floor` ou `generic`. Sur 1.12.2, tout autre nom crée une source de dégâts de ce nom. Les versions modernes prennent un identifiant de type de dégâts, et un identifiant inconnu écrit une erreur dans le journal et utilise `generic` |
| `fireSeconds` | non    | int, 0 ou plus   | `0`, ou 15 sur la lave                            | Met l'entité en feu pendant ce nombre de secondes. Les entités immunisées au feu l'ignorent                                                                                                                                                                                                          |
| `drown`       | non    | booléen          | `true` sur l'eau, sinon `false`                   | `true` : l'air s'épuise la tête dans le fluide, et la barre d'air s'affiche. `false` : l'air ne s'épuise pas                                                                                                                                                                                         |
| `swim`        | non    | booléen          | `true` sur l'eau, sinon `false`                   | `true` : mouvement de nage. Éteint aussi le feu et remet à zéro la hauteur de chute, comme le fait l'eau. `false` : ni mouvement de nage, ni feu éteint, ni hauteur de chute remise à zéro                                                                                                           |
| `push`        | non    | float, 0 ou plus | la poussée du courant sur l'eau, sinon désactivée | Pousse l'entité le long du courant à cette échelle. `0` désactive                                                                                                                                                                                                                                    |
| `drag`        | non    | float, 0 à 1     | aucun                                             | Multiplie le mouvement de l'entité à chaque tick. `0.6` donne une lenteur de lave sur toute ligne                                                                                                                                                                                                    |

### Objets lâchés

Les clés d'objets se placent dans `block.items` et s'appliquent aux objets lâchés posés dans le fluide. Une clé absente conserve ce que le matériau du fluide fait aujourd'hui.

```json
{
  "block": {
    "items": { "burn": false, "dissolve": 0.02, "immune": ["minecraft:gold_ingot"], "drift": 0.02, "buoyancy": 0.05 }
  }
}
```

| Clé        | Requis | Valeur                        | Défaut                            | Rôle                                                                                                           |
| ---------- | ------ | ----------------------------- | --------------------------------- | -------------------------------------------------------------------------------------------------------------- |
| `burn`     | non    | booléen                       | `true` sur la lave, sinon `false` | `true` : dégâts de brûlure jusqu'à la destruction de l'objet. `false` : aucun dégât de brûlure                 |
| `dissolve` | non    | float, 0 à 1                  | `0`                               | Chance à chaque contrôle que l'objet soit détruit. Un contrôle à chaque tick où l'objet bouge                  |
| `immune`   | non    | liste d'identifiants d'objets | aucune                            | Objets que la brûlure et la dissolution épargnent. La dérive et la flottaison les déplacent toujours           |
| `drift`    | non    | float                         | aucune                            | Poussée supplémentaire le long du courant. Un fluide immobile n'a pas de courant, donc la dérive n'y fait rien |
| `buoyancy` | non    | float                         | aucune                            | Ajoutée au mouvement vers le haut à chaque tick. `0.05` l'emporte sur la gravité                               |

Sur 26.1.2, un objet lâché coule dans un fluide quand aucune clé n'est définie. Voir Notes par version.

### Réactions

Les réactions se placent dans `block.reactions` sous forme de liste de règles. Une règle cherche un bloc ou un fluide touchant le fluide, et modifie quelque chose quand elle en trouve un. Les règles sont essayées dans l'ordre de la liste, et au plus une règle se déclenche par contrôle. Une règle qui rate sa `chance` laisse la suivante essayer.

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

Les identifiants de blocs de ces exemples sont des noms modernes.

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

| Clé              | Requis | Valeur                                                                         | Défaut    | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ---------------- | ------ | ------------------------------------------------------------------------------ | --------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `touching`       | oui    | identifiant de bloc, identifiant de fluide, `#tag` ou une liste de ces valeurs | aucun     | Le bloc ou le fluide recherché. Un identifiant de fluide correspond à sa source et à ses blocs coulants. Une entrée qui ne nomme rien écrit une erreur dans le journal, et une règle sans entrée utilisable est écartée                                                                                                                                                                                               |
| `faces`          | non    | liste de `down`, `up`, `north`, `south`, `west`, `east`                        | les six   | Quelles faces du fluide comptent. La première correspondance dans cet ordre est utilisée                                                                                                                                                                                                                                                                                                                              |
| `chance`         | non    | float, 0 à 1                                                                   | `1`       | Tirée à chaque contrôle. Un échec laisse la règle suivante essayer                                                                                                                                                                                                                                                                                                                                                    |
| `interval`       | non    | int, 20 ou plus                                                                | désactivé | Revérifie un contact établi tous les tant de ticks. Sans elle, une flaque immobile ne réagit pas du tout ; voir les notes plus bas                                                                                                                                                                                                                                                                                    |
| `becomes`        | non    | état de bloc                                                                   | aucun     | Ce que devient le bloc touché                                                                                                                                                                                                                                                                                                                                                                                         |
| `drops`          | non    | booléen                                                                        | `false`   | `true` : le bloc touché lâche ses objets quand `becomes` le remplace. `false` : il ne les lâche pas                                                                                                                                                                                                                                                                                                                   |
| `source`         | non    | état de bloc                                                                   | aucun     | Ce que devient cet emplacement quand il est une source. `minecraft:air` consomme le fluide                                                                                                                                                                                                                                                                                                                            |
| `flowing`        | non    | état de bloc                                                                   | aucun     | Ce que devient cet emplacement quand il coule                                                                                                                                                                                                                                                                                                                                                                         |
| `explosion`      | non    | objet                                                                          | aucun     | Une explosion. `power` (un float au-dessus de 0, requis), `fire` (`false`), `grief` (`true`), `at` (`touching` ou `self`, défaut `touching`). Avec `grief` à `false`, elle blesse les entités et laisse les blocs                                                                                                                                                                                                     |
| `sound`          | non    | identifiant de son                                                             | aucun     | Joué à l'emplacement                                                                                                                                                                                                                                                                                                                                                                                                  |
| `particles`      | non    | nom de particule                                                               | aucun     | Envoyé par le serveur à l'emplacement                                                                                                                                                                                                                                                                                                                                                                                 |
| `function`       | non    | identifiant de fonction ou objet                                               | aucun     | Exécutée à l'emplacement, dans sa dimension, au niveau de permission 2, sans sortie. La forme objet accepte `runs`, `script` ou `scriptFile`, `args` et `include`, tous facultatifs. La fonction s'exécute d'abord, puis le script, avec `pos` et `state` disponibles, comme dans [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition). Un script en échec est journalisé et ne change rien |
| `dimensions`     | non    | liste de noms de dimensions                                                    | toutes    | La règle n'est essayée que dans ces dimensions. Mêmes noms que `byDimension`                                                                                                                                                                                                                                                                                                                                          |
| `environments`   | non    | liste de noms d'environnements                                                 | toutes    | La règle n'est essayée que là où l'un de ces environnements est actif pour le fluide. Lorsque `dimensions` est aussi renseigné, les deux doivent correspondre                                                                                                                                                                                                                                                         |
| `respectsClaims` | non    | booléen                                                                        | `false`   | `true` : la réaction ne pose rien dans un claim                                                                                                                                                                                                                                                                                                                                                                       |

Une règle sans aucun de `becomes`, `source`, `flowing`, `explosion`, `sound`, `particles` ou `function` est écartée avec une erreur.

Une flaque immobile ne réagit que si une règle définit `interval`. Sans elle, une règle est contrôlée quand le fluide coule, est posé ou qu'un voisin change, ce qui suffit pour un bloc placé contre une flaque. Avec `interval`, le serveur trouve les contacts établis par tick aléatoire et les garde sur une liste de surveillance, en revérifiant chacun tous les `interval` ticks jusqu'à ce que le contact disparaisse. Un contact déjà présent au chargement du monde est trouvé après environ 1365 ticks (68 secondes) en moyenne. Les ticks aléatoires demandent un joueur à proximité, et un `randomTickSpeed` de 0 arrête la recherche. La liste de surveillance n'est pas sauvegardée, la recherche repart donc après un redémarrage.

Les réactions puisent dans un budget qui se remet à zéro à chaque tick : 16 points par chunk et 256 par dimension par défaut, tous deux réglés dans la configuration. Un changement de bloc coûte 1, une fonction 4 et une explosion 16. Un contrôle au-delà du budget est réessayé au tick suivant. Une réaction dont le coût dépasse tout le budget s'exécute seule dans un chunk qui n'a encore rien dépensé. Quand la liste de surveillance est pleine, par défaut 4096 par dimension, le contrôle est abandonné et un avertissement est journalisé une fois par session. La configuration peut relever ou abaisser ces limites.

Les noms qui commencent par `#` sont des tags. Sur les versions modernes, ils correspondent à un tag de bloc, comme `#minecraft:logs`. 1.12.2 n'a pas de tags de blocs : là, `#` lit un nom de dictionnaire de minerais, et une petite table relie les tags vanilla qui en ont un, comme `#minecraft:logs` à `logWood`. Un `#` inconnu journalise une erreur et ne correspond à rien.

### Règles sur l'eau et la lave

`<namespace>/fluid_rules/*.json`

Un fichier ici attache des réactions à l'eau ou à la lave vanilla, sans mixin. Sa clé `fluid` désigne le fluide, `minecraft:water` ou `minecraft:lava`, et `reactions` prend la même liste que le tableau Réactions ci-dessus. Une règle sur un fluide vanilla n'a pas de `interval`, car RDPL n'a pas de minuteur utilisable sur ces fluides. Une règle se déclenche quand un contact se crée ou change, et le mélange propre à l'eau et à la lave de vanilla s'exécute en premier, ce qu'un pack ne peut pas empêcher.

```json
{
  "fluid": "minecraft:water",
  "reactions": [
    { "touching": "mypack:iron_grate", "becomes": "mypack:rusty_grate", "chance": 0.25 }
  ]
}
```

Un fichier d'eau peut aussi rendre l'eau vanilla infinie. Avec `infinite` défini, deux blocs source à côté d'un bloc qui coule en forment un troisième seulement aux endroits listés :

```json
{
  "fluid": "minecraft:water",
  "infinite": {
    "biomes": ["minecraft:swamp", "#minecraft:is_jungle"],
    "dimensions": ["minecraft:overworld"]
  },
  "rain": {
    "biomes": ["minecraft:plains", "#minecraft:is_river"],
    "chance": 160,
    "maxLevel": 4,
    "seaLevel": true
  }
}
```

Un fluide de pack n'a pas besoin de ce fichier pour ses propres contacts. Ses `reactions` nomment déjà le fluide vanilla qu'il rencontre.

Avec `rain`, la pluie transforme l'eau peu profonde en sources. Chaque fois que vanilla choisit une colonne pour la neige ou un chaudron dans un chunk chargé près d'un joueur et qu'il pleut à cet endroit, l'eau courante au sommet de cette colonne, à ciel ouvert, peut devenir une source. Quand plusieurs fichiers contiennent `rain`, le premier qui correspond à la colonne décide.

Ces règles fonctionnent avec `vanillaClients`. Elles ne concernent que l'état du serveur, donc un client simple n'a besoin de rien du pack. Une règle qui nomme un bloc que le serveur n'enregistre pas est écartée avec son erreur.

| Clé                   | Requis | Valeur                   | Défaut            | Rôle                                                                                                                                                                                                                                                   |
| --------------------- | ------ | ------------------------ | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `infinite`            | non    | objet                    | aucun (vanilla)   | `fluid` doit être `minecraft:water`. Deux sources à côté d'un bloc qui coule en font une troisième seulement aux endroits listés ; ailleurs, jamais. Clé absente : règle vanilla partout. Les fichiers de lave l'ignorent avec une erreur.             |
| `infinite.biomes`     | non    | liste de textes          | tout biome        | Identifiants de biome, ou `#` suivi d'un tag de biome.                                                                                                                                                                                                 |
| `infinite.dimensions` | non    | liste de textes          | toute dimension   | Mêmes noms que `byDimension`. Quand les deux listes sont données, le lieu doit correspondre aux deux.                                                                                                                                                  |
| `rain`                | non    | objet                    | aucun (désactivé) | `fluid` doit être `minecraft:water`. Transforme l'eau courante en source pendant qu'il pleut dessus, comme décrit plus haut. Les fichiers de lave l'ignorent avec une erreur, et une clé inconnue à l'intérieur fait écarter l'entrée avec une erreur. |
| `rain.biomes`         | non    | liste de textes          | tout biome        | Comme `infinite.biomes`.                                                                                                                                                                                                                               |
| `rain.dimensions`     | non    | liste de textes          | toute dimension   | Comme `infinite.dimensions`.                                                                                                                                                                                                                           |
| `rain.chance`         | non    | nombre entier, 1 ou plus | 160               | Une colonne sur autant de colonnes choisies se convertit. Plus la valeur est basse, plus c'est rapide ; 1 convertit chaque colonne choisie.                                                                                                            |
| `rain.maxLevel`       | non    | nombre entier, de 1 à 7  | 4                 | L'eau courante de niveau 1 jusqu'à ce niveau se convertit. Le niveau 1 touche une source et 7 est le bord le plus fin. L'eau qui tombe ne se convertit jamais.                                                                                         |
| `rain.minHeight`      | non    | nombre entier            | aucun             | Y le plus bas où le bloc d'eau peut se trouver.                                                                                                                                                                                                        |
| `rain.maxHeight`      | non    | nombre entier            | aucun             | Y le plus haut où le bloc d'eau peut se trouver.                                                                                                                                                                                                       |
| `rain.seaLevel`       | non    | true ou false            | `false`           | `true` : seule l'eau au niveau de la mer du monde ou en dessous se convertit. `false` : l'eau se convertit à toute hauteur.                                                                                                                            |
| `rain.inClaims`       | non    | true ou false            | `true`            | `true` : l'eau à l'intérieur d'un claim se convertit comme les autres. `false` : l'eau à l'intérieur d'un claim ne se convertit jamais.                                                                                                                |

La règle de jeu `waterSourceConversion` s'applique toujours là où la liste l'autorise. Le lieu est testé à chaque source voisine.

### Notes par version

- **Portée.** 1.12.2 accepte un `spread` jusqu'à 15. Les versions modernes s'arrêtent à 7 et écrivent un avertissement, car leur niveau de fluide ne tient que 8 quantités.
- **Objets dans la lave.** Sur 1.12.2, un objet lâché dans un fluide au matériau lave brûle et rebondit avec le son de brûlure. Sur les versions modernes, il ne rebondit pas.
- **Objets qui coulent.** Sur 1.12.2 et 26.1.2, un objet lâché coule dans un fluide quand aucune clé n'est définie. Sur 1.20.1, 1.21.1 et 26.2, il flotte lentement. `buoyancy` rend toutes les lignes identiques.
- **Clés de mouvement.** `drag`, `drift` et `buoyancy` sont appliquées par le mod sur chaque ligne, et non par le code de fluides du jeu. `push` l'est aussi sur 1.12.2, et règle le courant du fluide sur les versions modernes. Un client avec un autre pack est repoussé en arrière, comme avec tout contenu qui ne correspond pas.
- **Fluides de lave et mouvement.** Sur 1.12.2, un fluide de lave déplace les créatures avec la physique de la lave, ou comme sur terre dès qu'une clé de créature ou d'objet remplace sa combustion. Sur les versions modernes, les créatures se déplacent dans tout fluide autre que l'eau avec la physique de l'eau.
- **Vue dans le fluide.** La tête dans un fluide, un matériau lave brouille la vue à environ un bloc, et tout autre matériau à environ 20. La superposition sous l'eau s'affiche quand `drown` vaut `true`, ou sur un matériau eau quand `drown` est omis.

## Matériaux, onglets, sons, tags

*blocs et objets*

`<namespace>/materials/*.json`

Le chemin du fichier est le nom du matériau, que l'objet outil ou armure nomme ensuite dans `material`.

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

| Clé              | Requis | Valeur                  | Défaut                  | Rôle                                                                                                                                                                                                          |
| ---------------- | ------ | ----------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `harvestLevel`   | non    | 0 à 4                   | `1`                     | Niveau de l'outil. 0 bois, 1 pierre, 2 fer, 3 diamant, 4 netherite                                                                                                                                            |
| `durability`     | non    | entier                  | `250`                   | Utilisations avant qu'il ne se casse                                                                                                                                                                          |
| `efficiency`     | non    | flottant                | `6.0`                   | Vitesse de minage. Le diamant est à 8                                                                                                                                                                         |
| `damage`         | non    | flottant                | `2.0`                   | Bonus de dégâts d'attaque                                                                                                                                                                                     |
| `enchantability` | non    | entier                  | `14`                    | Qualité des enchantements. L'or est à 22                                                                                                                                                                      |
| `repairItem`     | non    | nom d'objet ou `#tag`   | aucun                   | Ce qui répare à l'enclume un outil fait de ce matériau. Une valeur commençant par `#` est un tag d'objets, comme `#forge:nether_stars`. Une armure qui en est faite n'est pas réparée ainsi, comme sur 1.12.2 |
| `reduction`      | non    | liste de quatre entiers | `[2, 5, 6, 2]`          | Points d'armure, dans l'ordre bottes, jambières, plastron, casque                                                                                                                                             |
| `toughness`      | non    | flottant                | `0.0`                   | Résistance de l'armure, comme celle du diamant                                                                                                                                                                |
| `equipSound`     | non    | nom de son              | `item.armor.equip_iron` | Son quand l'armure est enfilée                                                                                                                                                                                |
| `armorTexture`   | non    | préfixe de texture      | le nom du fichier       | La texture de l'armure portée, lue dans `textures/models/armor/<name>_layer_1.png` et `_layer_2.png` sous ce namespace                                                                                        |

### Onglets créatifs

*matériaux, onglets, sons, tags*

`<namespace>/tabs/*.json`

Les blocs, objets et seaux nomment leur onglet dans `creativeTab`. Un id complet, tel que `mypack:rubypack` ou `minecraft:combat`, est utilisé tel qu'écrit. Un nom simple est lu comme la 1.12.2 lisait le libellé d'un onglet : `buildingBlocks` va à `minecraft:building_blocks`, `decorations` à `minecraft:functional_blocks`, `redstone` à `minecraft:redstone_blocks`, `transportation` et `tools` à `minecraft:tools_and_utilities`, `misc` et `materials` à `minecraft:ingredients`, `food` et `brewing` à `minecraft:food_and_drinks`, et `combat` à `minecraft:combat`, et tout autre nom simple est l'onglet `<namespace>:<name>` dans le namespace du fichier qui le nomme. Un onglet qu'aucun fichier ne déclare est créé pour vous, titré d'après `itemGroup.<namespace>.<name>` et montrant le premier objet qu'il contient. Le chemin d'un fichier d'onglet est le nom de l'onglet, sauf si `label` le remplace.

```json
{ "label": "rubypack", "icon": "mypack:ruby" }
```

| Clé        | Requis | Valeur           | Défaut            | Rôle                                                                                                                                                     |
| ---------- | ------ | ---------------- | ----------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `label`    | non    | texte            | le nom du fichier | L'id de l'onglet : blocs et objets le nomment dans `creativeTab`, et le nom affiché vient de `itemGroup.<namespace>.<label>` dans les fichiers de langue |
| `icon`     | non    | nom d'objet      | aucun             | L'objet affiché sur l'onglet                                                                                                                             |
| `requires` | non    | liste de chaînes | aucun             | Identifiants de mods, namespaces de pack ou options `config:` qui doivent tous être présents, sinon le fichier est ignoré                                |

### Sons

*matériaux, onglets, sons, tags*

`<namespace>/sounds/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent.

Un fichier ici enregistre un événement sonore portant le nom du fichier, et son contenu n'est pas lu. L'audio vient du `assets/<namespace>/sounds.json` du pack, au format vanilla, livrez donc les deux, l'index sous `assets` et les événements sous `data`.

### Tags

*matériaux, onglets, sons, tags*

`<namespace>/tags/<kind>/*.json`

Les tags sont au format du jeu, dans le dossier du jeu, et un pack les livre comme il le ferait dans un pack de données : `tags/items/ores/ruby.json` (1.21.1 : `tags/item/`) contenant `{ "values": ["mypack:ruby_ore"] }` place le minerai dans `mypack:ores/ruby`, et un fichier sous `data/forge/tags/items/ores/ruby.json` (1.21.1 : `data/c/...`) ajoute au tag de convention partagé que lit chaque mod. Les blocs et objets propres d'un pack nomment les leurs dans les `tags` de la variante à la place, et les fichiers sont écrits pour vous ; un `harvestTool` et un `harvestToolLevel` écrivent de la même façon les tags `mineable` et `needs_*_tool`.

Le dictionnaire des minerais de 1.12.2 est ce que les tags ont remplacé. Ses noms correspondent aux tags de convention : `oreRuby` est `forge:ores/ruby` sur 1.20.1 et `c:ores/ruby` sur 1.21.1, `ingotCopper` est `ingots/copper`, `gemRuby` est `gems/ruby`, `dustX` est `dusts/x`, `nuggetX` est `nuggets/x`, `blockX` est `storage_blocks/x`, et `logWood`, `plankWood` et `stickWood` sont les `minecraft:logs` et `minecraft:planks` du jeu et le tag de convention `rods/wooden`. Le `"remove": [...]` d'un fichier de tag retire des entrées isolées d'un tag, et `"replace": true` avec un `"values": []` vide le vide entièrement : un tag issu d'un pack inférieur ou d'un mod peut donc être réduit ou vidé. Pour retirer des objets de tous les tags à la fois, et hors du jeu, utilisez [Blocs et objets désactivés](04-crafting-loot-and-trade.md#blocs-et-objets-désactivés).

**Copie par motif.** Un fichier dans `<namespace>/tag_copies/item/*.json` pour les tags d'objets, ou dans `<namespace>/tag_copies/block/*.json` pour les tags de blocs (un fichier placé ailleurs sous `tag_copies` est ignoré avec une ligne dans le journal ; son nom est à votre choix), ne liste aucun nom. Il ajoute à un seul tag chaque objet ou bloc dont l'id correspond à un motif, si bien qu'un pack peut remplir un tag sans lister chaque membre. `tag` et `from` sont des ids de tag, un `#` devant est accepté (`#mypack:rubies`), et un `from` qui n'est pas un id valide est consigné et le fichier ignoré. Le journal dit « Tag copy ».

```json
{
  "tag": "mypack:all_logs",
  "matches": "^minecraft:(oak|birch)_log$",
  "from": "minecraft:logs"
}
```

| Clé       | Requis | Valeur               | Défaut | Rôle                                                                                                                                                                                                                                                                                                |
| --------- | ------ | -------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tag`     | oui    | id de tag            |        | Le tag qui reçoit les objets ou les blocs                                                                                                                                                                                                                                                           |
| `matches` | oui    | expression régulière |        | Un motif Java testé par une recherche sur l'id de chaque objet ou bloc, écrit `namespace:path`, donc il correspond n'importe où dans l'id sauf s'il commence par `^` ou finit par `$`. Un fichier sans motif, ou dont le motif n'est pas une expression valide, est ignoré et le journal le signale |
| `from`    | non    | id de tag            | aucun  | Ne copie que les membres déjà présents dans ce tag. Omis, chaque objet ou bloc du jeu est testé et chaque correspondance rejoint `tag`. Un tag `from` sans membre journalise une erreur et ne copie rien                                                                                            |

La copie ne s'exécute qu'une fois, après que chaque mod a enregistré ses objets et après l'application des fichiers simples ci-dessus. Un motif qui ne correspond à rien est consigné en avertissement, et le fichier ne fait rien.

## Surcharges de propriétés

*blocs et objets*

`<namespace>/overrides/<target>/<name>.json`

Le chemin nomme la cible : tout ce qui suit `overrides/` est le namespace et le nom du bloc, de l'objet ou du type de potion modifié.

Un fichier de surcharge peut prendre un sélecteur à la place du chemin : `"items": [...]`, `"blocks": [...]` ou `"fluids": [...]`. Avec un sélecteur, le chemin ne nomme plus la cible, il ne nomme que le fichier. Les clés d'objet atteignent alors chaque objet sélectionné, les clés de bloc chaque bloc sélectionné et les [clés de fluide](#propriétés-des-fluides) chaque fluide sélectionné. Les entrées de `items` et de `blocks` sont des noms d'objets ou de blocs, `ns:*`, `#tag` et `@tab:<name>` ; celles de `fluids` sont des ids de fluides, des chemins ou `*`. `effects` reste réservé au chemin : il est ignoré avec une erreur dans un fichier à sélecteur. `weight` porte sur l'id de chaque objet, il fonctionne donc aussi avec les sélecteurs.

```json
{
  "items": ["mypack:*", "minecraft:iron_sword"],
  "fireResistant": true,
  "rarity": "rare"
}
```

Partout ailleurs, un pack remplace un fichier ou en ajoute un. Une surcharge ne fait ni l'un ni l'autre : elle modifie les propriétés d'un bloc, d'un objet ou d'un type de potion qui existe déjà, vanilla ou moddé, sans toucher à aucun de ses fichiers. Le chemin nomme la cible : `overrides/minecraft/stone.json` modifie donc `minecraft:stone`, et `overrides/tconstruct/<name>.json` modifie de la même façon le bloc de ce mod.

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin.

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

### Propriétés des blocs

*surcharges de propriétés*

Toutes les clés sont facultatives et un fichier ne modifie que ce qu'il nomme : un fichier situé à `overrides/minecraft/stone.json` qui ne contient que `hardness`, `light` et `soundType` rend la pierre presque instantanée à miner, lumineuse, et au son de verre. Un même fichier porte ensemble des clés de bloc, d'objet et de potion. Celles-ci s'appliquent quand la cible est un bloc :

| Clé            | Valeur                                       | Rôle                                                                                                                                                                                                                                                                                         |
| -------------- | -------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hardness`     | flottant                                     | Temps de minage, le même chiffre que prend une définition de bloc. Sans `resistance`, elle relève aussi la résistance aux explosions à au moins ce même chiffre, comme le fait la 1.12.2                                                                                                     |
| `resistance`   | flottant                                     | Résistance aux explosions telle que la 1.12.2 la lit : le bloc conserve trois cinquièmes du chiffre, donc `10` donne le `6` de la pierre                                                                                                                                                     |
| `slipperiness` | flottant                                     | `0.6` est un sol ordinaire, `0.98` est de la glace                                                                                                                                                                                                                                           |
| `light`        | `0` à `15`                                   | Lumière émise                                                                                                                                                                                                                                                                                |
| `lightOpacity` | `0` à `15`                                   | Quantité de lumière que le bloc arrête                                                                                                                                                                                                                                                       |
| `soundType`    | l'un des types de son                        | Sons de pas, de pose et de destruction                                                                                                                                                                                                                                                       |
| `harvestTool`  | `pickaxe`, `axe`, `shovel`, `hoe` ou `sword` | Ce qui le mine vite, écrit dans les tags d'outils ; `harvestToolLevel`, `0` par défaut, fixe le niveau : 1 pierre, 2 fer, 3 diamant, 4 et plus netherite. Le fait que le bloc lâche ou non son butin sans le bon outil reste tel que le bloc l'a                                             |
| `flammability` | entier                                       | Avec quelle facilité il se consume ; `fireSpread`, `5` par défaut, avec quelle facilité le feu l'atteint                                                                                                                                                                                     |
| `randomTick`   | objet                                        | Le bloc se transforme en un autre bloc à son tick aléatoire, avec les mêmes `becomes`, `chance` et `sound` que la [`randomTick`](03-blocks-and-items-1.md#clés-de-fichier) d'une définition de bloc. Le tick aléatoire propre au bloc, s'il en a un, s'exécute toujours en premier           |
| `collision`    | `false` ou six nombres, 0 à 1                | Remplace ce que les entités heurtent, écrit comme la [`collision`](03-blocks-and-items-1.md#clés-de-fichier) d'une définition de bloc. `false` laisse les entités traverser. Fonctionne sur les blocs qui construisent leurs propres boîtes, comme les clôtures, les escaliers et les vitres |
| `speedFactor`  | nombre, 0 ou plus                            | À chaque tick qu'une entité passe sur le bloc, sa vitesse est multipliée par ce nombre, comme le [`speedFactor`](03-blocks-and-items-1.md#clés-de-fichier) d'une définition de bloc. Remplace celui du bloc, comme celui de l'âme de sable                                                   |
| `jumpFactor`   | nombre, 0 ou plus                            | Multiplie le saut d'un mob ou d'un joueur qui saute depuis le bloc, comme le [`jumpFactor`](03-blocks-and-items-1.md#clés-de-fichier) d'une définition de bloc. Remplace celui du bloc, comme celui du miel                                                                                  |
| `creativeTab`  | nom d'onglet                                 | Déplace le bloc vers cet onglet, nommé comme dans [Onglets créatifs](#onglets-créatifs)                                                                                                                                                                                                      |

### Propriétés des objets

*surcharges de propriétés*

`overrides/minecraft/iron_pickaxe.json`, une pioche de fer qui mine tout ce qui est dans le tag des pioches à la vitesse 6 et compte comme le bon outil pour eux :

```json
{
  "tool": { "speed": 6.0, "minesWith": "#minecraft:mineable/pickaxe" }
}
```

| Clé              | Valeur                                                                       | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ---------------- | ---------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `maxStackSize`   | `1` à `64`                                                                   | Taille de la pile                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `maxDamage`      | entier                                                                       | Durabilité                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `tool`           | objet                                                                        | Ajoute une règle de minage aux données d'outil de l'objet : `minesWith` est un tag de bloc comme `#minecraft:mineable/pickaxe`, et `speed`, supérieur à 0, est la vitesse à laquelle l'objet mine ces blocs. L'objet compte aussi comme le bon outil pour eux, si bien qu'ils lâchent leur butin. Les autres règles de minage de l'objet restent en place. Un fichier avec un `tool` invalide journalise une erreur et laisse l'outil tranquille |
| `containerItem`  | nom d'objet                                                                  | Laissé dans la grille d'artisanat, comme le fait un seau                                                                                                                                                                                                                                                                                                                                                                                         |
| `food`           | objet                                                                        | Rend l'objet comestible, voir ci-dessous                                                                                                                                                                                                                                                                                                                                                                                                         |
| `weight`         | nombre à partir de 0                                                         | Poids porté d'un de ces objets (pour un bloc, celui de son objet), dans l'unité des fichiers de poids. L'emporte sur chaque entrée des fichiers de poids. Voir [Poids des objets](04-crafting-loot-and-trade.md#poids-des-objets)                                                                                                                                                                                                                |
| `fireResistant`  | `true` ou `false`                                                            | L'objet lâché ne brûle ni dans le feu ni dans la lave. Remplace la valeur de l'objet pour cette seule clé                                                                                                                                                                                                                                                                                                                                        |
| `rarity`         | `common`, `uncommon`, `rare`, `epic` ou une couleur de chat telle que `gold` | Remplace la rareté de l'objet pour cette seule clé, et l'emporte sur la `rarity` propre à chaque variante. Un nom inconnu journalise une erreur et l'objet devient `common`                                                                                                                                                                                                                                                                      |
| `rarityWhen`     | liste d'objets                                                               | Rareté selon le NBT ou les dégâts de la pile. Chaque entrée a besoin d'un `rarity` (mêmes valeurs) et d'un `nbt` (SNBT que le NBT de la pile doit contenir), d'un `damage` (les dégâts exacts), ou des deux. La première entrée qui correspond l'emporte, et ces entrées sont essayées avant celles de l'objet du pack                                                                                                                           |
| `glint`          | `true` ou `false`                                                            | Force le reflet d'enchantement à être affiché ou masqué                                                                                                                                                                                                                                                                                                                                                                                          |
| `full3d`         | `true` ou `false`                                                            | Sans effet dans une surcharge, et journalisé comme un avertissement. Dans un fichier d'objet, il ne choisit que le parent du modèle généré, lorsque le pack n'a pas de modèle propre à l'objet                                                                                                                                                                                                                                                   |
| `enchantability` | entier, 0 ou plus                                                            | Qualité des enchantements qu'une table lui donne, sur tout objet. L'or vaut 22. `0` supprime l'enchantabilité                                                                                                                                                                                                                                                                                                                                    |
| `creativeTab`    | nom d'onglet                                                                 | Déplace l'objet vers cet onglet, nommé comme dans [Onglets créatifs](#onglets-créatifs)                                                                                                                                                                                                                                                                                                                                                          |
| `harvestLevels`  | objet classe d'outil vers niveau                                             | Niveau de récolte de l'objet pour chaque outil qu'il nomme : `pickaxe`, `axe`, `shovel`, `hoe` ou `sword`. Les niveaux comptent comme avec `harvestToolLevel`                                                                                                                                                                                                                                                                                    |
| `attributes`     | objet                                                                        | Remplace les `attributes` de l'objet du pack pour cette seule clé. Accepte les mêmes formes qu'un fichier d'objet : `{"attackDamage": 4}`, ou la forme longue avec `amount`, `operation` (`0` à `2`) et `slot` (`mainhand`, `offhand`, `feet`, `legs`, `chest` ou `head`). Sans `slot`, c'est l'emplacement naturel de l'objet qui sert                                                                                                          |
| `repair`         | `false`, ou un id d'objet, `#tag` ou `*`                                     | Remplace le `repair` de l'objet du pack pour cette seule clé. `false` refuse la réparation à l'enclume. `true` ou une chaîne vide journalise une erreur et laisse la réparation telle quelle                                                                                                                                                                                                                                                     |

Un nom qui est à la fois un bloc et un objet, et c'est le cas de l'objet de tout bloc plaçable, prend les deux groupes depuis un seul fichier :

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

À `overrides/minecraft/oak_planks.json`, cela fait que les planches se cassent à peu près aussi vite que la terre et qu'on peut les manger. `food` accepte `heal` (`1`), `saturation` (`0.6`), `alwaysEdible` (`false` ; `true` permet de manger avec une barre de faim pleine) et `effects`, dont les entrées s'écrivent exactement comme celles d'un type de potion. Un objet déjà comestible accepte de nouveaux `heal`, `saturation` et `alwaysEdible` ; `effects` n'est pas pris en charge sur un tel objet, et le journal le signale. Quand l'objet comestible place un bloc, visez le ciel pour manger, puisque viser un bloc le place : c'est l'ordre d'utilisation de vanilla, pas un bogue.

### Propriétés des fluides

*surcharges de propriétés*

Un fichier avec une liste `fluids` modifie des fluides déjà existants. La liste contient des ids de fluides, des chemins ou `*` pour tous les fluides, et ces clés ne s'appliquent que dans un tel fichier :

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

| Clé               | Valeur                                                                       | Rôle                                                                                                                                                                                                                                                               |
| ----------------- | ---------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `temperature`     | entier, en kelvins                                                           | La température du fluide                                                                                                                                                                                                                                           |
| `density`         | entier                                                                       | Densité du fluide, négative pour un gaz. Elle ne fait pas remonter l'écoulement                                                                                                                                                                                    |
| `viscosity`       | entier                                                                       | Plus il s'écoule lentement, plus la valeur est élevée. La vitesse d'écoulement ne change que sur un fluide d'un autre mod, à raison d'une fois tous les viscosity / 200 ticks ; sur un fluide du pack, eau ou lave, seule la valeur lue par les autres mods change |
| `luminosity`      | 0 à 15                                                                       | Lumière émise. Les blocs de l'eau et de la lave vanille gardent leur propre lumière                                                                                                                                                                                |
| `gaseous`         | `true` ou `false`                                                            | Fixe le signe de la densité, négatif pour `true`                                                                                                                                                                                                                   |
| `color`           | couleur hexadécimale                                                         | Teinte du fluide. Elle ne repeint jamais l'eau ni la lave du monde                                                                                                                                                                                                 |
| `rarity`          | `common`, `uncommon`, `rare`, `epic` ou une couleur de chat telle que `gold` | La rareté du fluide, que lisent les autres mods ; le nom du seau n'en dépend pas. Un nom inconnu journalise "Unknown rarity" et `common` est utilisé                                                                                                               |
| `unlocalizedName` | texte                                                                        | Le nom affiché, lu depuis la clé de langue `fluid.<text>`                                                                                                                                                                                                          |

### Effets des types de potions

*surcharges de propriétés*

`effects` au niveau supérieur du fichier réécrit d'un coup la liste d'effets d'un type de potion :

```json
{
  "effects": [
    { "potion": "minecraft:levitation", "duration": 200, "amplifier": 0 }
  ]
}
```

À `overrides/minecraft/swiftness.json`, la potion de Rapidité accorde désormais la Lévitation. Chaque entrée accepte `potion` (requis), `duration` (`3600`), `amplifier` (`0`), `ambient` (`false`) et `showParticles` (`true`), comme dans `potion_types/`, et la liste ne peut pas être vide.

### Autres mods, rechargements et limites

*surcharges de propriétés*

Une cible que possède un autre mod doit porter ce mod dans `requires`, afin que le fichier soit ignoré sans bruit quand le mod n'est pas installé au lieu d'être signalé comme cible manquante :

```json
{
  "requires": ["tconstruct"],
  "hardness": 1.0
}
```

Les surcharges sont actives en direct. Les valeurs d'origine sont mémorisées avant le premier changement : désactiver le pack et lancer `/rdplserver reload` remet donc tout comme c'était, sans redémarrage ; il en va de même à chaque entrée dans un monde. Un fichier par cible : quand deux packs surchargent la même chose, le fichier du pack suivant remplace entièrement celui du précédent, et le journal le signale.

Cela vaut aussi pour `randomTick` : une règle ajoutée ou retirée par un rechargement prend effet tout de suite, dans les chunks déjà chargés comme dans les nouveaux.

Deux limites à connaître. Un bloc ou un objet dont le propre code calcule une propriété ignore le champ qui la sous-tend : la surcharge s'applique alors mais ne change rien ; vanilla ne fait cela que pour la résistance aux explosions des escaliers, mais les mods sont libres de le faire n'importe où. Et les objets rendus comestibles ne fonctionnent que sur des objets sans comportement de clic droit propre : un objet qui fait déjà quelque chose à l'utilisation continue de le faire.

Les surcharges exigent que le pack soit présent côté client comme côté serveur, puisque la vitesse de minage, la lumière et l'alimentation se produisent toutes sur l'écran du joueur : elles ne conviennent donc pas aux packs côté serveur. `overrides` dans la catégorie de configuration `content` désactive entièrement le dossier.

## Groupes de dureté

*blocs et objets*

`<namespace>/hardness/*.json`

Le chemin du fichier nomme le groupe dans le journal et rien d'autre ne le lit, de sorte que plusieurs fichiers se cumulent.

Donne à un groupe de blocs un multiplicateur de temps de minage, tiré par position de bloc. Le bloc lui-même n'est jamais modifié : rien n'est enregistré, rien n'est écrit dans le monde, et un monde ouvert sans le pack est du vanilla ordinaire.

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

### Minage et explosifs

*groupes de dureté*

| Clé               | Requis | Valeur                                        | Défaut           | Rôle                                                                                                                                                                                                                                                                                                    |
| ----------------- | ------ | --------------------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `blocks`          | oui    | liste de noms de blocs ou d'objets            |                  | Le groupe. Mêmes formes qu'un `replace` de worldgen                                                                                                                                                                                                                                                     |
| `except`          | non    | liste de noms de blocs ou d'objets            | aucun            | Retiré du groupe, quoi que dise `blocks`                                                                                                                                                                                                                                                                |
| `miningTime`      | non    | nombre, ou objet avec `min` et `max`          | `1.0`            | Combien de fois plus longtemps le bloc met à se casser, pour un joueur comme pour un mob `digs`                                                                                                                                                                                                         |
| `blastResistance` | non    | nombre, ou objet avec `min` et `max`          | `1.0`            | Multiplie la résistance du bloc aux explosions                                                                                                                                                                                                                                                          |
| `buckets`         | non    | 1 à 256                                       | `10`             | En combien de paliers la plage est divisée                                                                                                                                                                                                                                                              |
| `minHeight`       | non    | entier                                        | le bas du monde  | En dessous, le tirage donne le palier le plus dur                                                                                                                                                                                                                                                       |
| `maxHeight`       | non    | entier                                        | le haut du monde | Au-dessus, le tirage donne le palier le plus dur                                                                                                                                                                                                                                                        |
| `unbreakable`     | non    | booléen                                       | `false`          | `true` : aucun joueur en survie ou en aventure et aucun mob `digs` ne peut casser les blocs du groupe, quelle que soit la valeur de `miningTime`. Le mode créatif les casse encore, et les explosions dépendent toujours de `blastResistance`. `false` : ils se cassent au rythme que fixe `miningTime` |
| `field`           | non    | objet                                         | voir ci-dessous  | La forme en amas que prend le tirage                                                                                                                                                                                                                                                                    |
| `requires`        | non    | liste d'ids de mods ou de namespaces de packs | aucun            | Le fichier est ignoré à moins que tous soient présents                                                                                                                                                                                                                                                  |

Un nombre unique donne à chaque bloc du groupe le même multiplicateur, et rien n'est tiré. Un `min` et un `max` se tirent par position : `max` là où le champ est vide, `min` au centre d'un amas, et les paliers intermédiaires sont déterminés par `buckets`.

### Minage en aventure et déblocages

*groupes de dureté*

| Clé           | Requis | Valeur           | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------- | ------ | ---------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `keeps`       | non    | booléen          | `false` | `true` : le bloc reste en place quand il est miné : le butin, l'expérience, l'usure de l'outil et le son de destruction se produisent tous, et le bloc est toujours là pour être miné à nouveau, de sorte que le groupe forme un filon sans fin au rythme que fixe `miningTime`. Le mode Créatif le retire comme toujours. `false` : le bloc est miné comme d'habitude                                                                                                                  |
| `adventure`   | non    | objet            | aucun   | Qui peut casser le groupe en mode Aventure, où rien ne se casse autrement. `tools` liste les objets dont l'un doit être en main, vide pour n'importe quel objet tenu ; `teams`, `players` et `entities` disent qui, une équipe par son nom, un joueur par son pseudo, un mob par son id d'entité pour la tâche `digs`, et trois listes vides signifient n'importe qui muni de l'outil. Survie et Créatif ne sont pas touchés                                                            |
| `advancement` | non    | `namespace:path` | aucun   | Le groupe ne compte pour un joueur que lorsqu'il a ce progrès. Deux groupes peuvent nommer le même bloc, l'un avec un progrès et l'autre sans, et celui qui est débloqué l'emporte ; un joueur qui ne l'a pas obtient le groupe simple, ou vanilla s'il n'y en a pas. Les mobs n'ont aucun progrès, donc un groupe verrouillé n'atteint jamais une tâche `digs`, et la résistance aux explosions et le tirage de texture, qui n'appartiennent à aucun joueur, viennent du groupe simple |
| `becomes`     | non    | objet            | aucun   | Les blocs du groupe se transforment en un autre bloc, dans tout le monde, dès que n'importe quel joueur obtient `advancement` : `{ "advancement": "mypack:deep_miner", "block": "mypack:rich_ore" }`. Chaque chunk chargé est balayé aussitôt, et un chunk chargé ou créé plus tard l'est à son arrivée, de sorte que l'ancien bloc disparaît pour de bon. Donnez au nouveau bloc un groupe à lui pour changer sa façon de se miner                                                     |

### Le champ

*groupes de dureté*

Le tirage n'est pas fait pour chaque bloc de façon entièrement indépendante, sinon le dur et le tendre ne seraient que du bruit pur, sans aucune forme. `field` décide de cette forme, et `type` choisit entre deux façons d'y parvenir.

```json
{
  "field": { "type": "speckle" }
}
```

| Clé    | Requis | Valeur                | Défaut    | Rôle                                         |
| ------ | ------ | --------------------- | --------- | -------------------------------------------- |
| `type` | non    | `speckle` ou `seeded` | `speckle` | Lequel des deux modes ci-dessous est utilisé |

#### speckle

*le champ*

Chaque bloc tire son propre palier, et un bloc situé à une face de distance peut lui transmettre un palier plus faible. On obtient des taches denses et fines, la plupart d'un seul bloc, avec çà et là une zone plus large là où elles se rejoignent. C'est le mode le plus proche de la sensation de minage du mod dont celui-ci s'inspire.

```json
{
  "field": {
    "type": "speckle",
    "chances": [30, 30, 20, 20, 10, 10, 10, 10, 50],
    "spread": 0.15
  }
}
```

| Clé       | Requis | Valeur                      | Défaut                                 | Rôle                                                                                                                            |
| --------- | ------ | --------------------------- | -------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `chances` | non    | liste d'entiers, pour mille | `[30, 30, 20, 20, 10, 10, 10, 10, 50]` | Fréquence à laquelle un bloc démarre à chaque palier, le plus tendre en dernier. Tout le reste correspond au palier le plus dur |
| `spread`  | non    | 0.0 à 1.0                   | `0.15`                                 | Fréquence à laquelle un palier se transmet au bloc voisin, avec un palier de moins ou trois de moins                            |

La liste se lit en partant du plus tendre à la fin : la dernière entrée est donc le palier le plus tendre, et la première se situe juste au-dessus du plus dur. Avec les nombres ci-dessus, les probabilités totalisent 190 pour mille : environ quatre blocs sur cinq partent d'eux-mêmes du palier le plus dur, le report d'un voisin en adoucit quelques-uns, et les autres sont éparpillés dedans.

#### seeded

*le champ*

Des graines sont disposées sur un réseau calculé à partir du monde et de la position, et le palier d'un bloc dépend de sa proximité avec la graine la plus proche. On obtient des zones moins nombreuses, plus grandes et plus rondes, qui se fondent les unes dans les autres, et qui peuvent pousser des bras.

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

| Clé        | Requis | Valeur          | Défaut | Rôle                                               |
| ---------- | ------ | --------------- | ------ | -------------------------------------------------- |
| `cell`     | non    | entier, blocs   | `8`    | Écart entre les graines                            |
| `seeds`    | non    | 1 à 4           | `1`    | Graines par cellule                                |
| `reach`    | non    | flottant, blocs | `3.0`  | Distance à laquelle l'influence d'une graine porte |
| `arms`     | non    | 0 à 6           | `0`    | Bras rayonnant depuis chaque graine                |
| `armReach` | non    | flottant, blocs | `0.0`  | Distance à laquelle les bras portent               |

Si `arms` est omis, les zones sont rondes. Donner des bras à une graine en fait un nœud à tentacules, et les bras de nœuds voisins s'étendent les uns vers les autres, ce qui donne un filon plutôt qu'une boule. Gardez `reach` au-dessus de la moitié de `cell`, sinon les zones ne peuvent pas se toucher et vous obtenez des boules séparées sans rien entre elles.

### L'afficher

*groupes de dureté*

Le multiplicateur est invisible en lui-même. Pour que le joueur voie quels blocs sont résistants, donnez au bloc un blockstate avec une variante par palier, toutes de poids égal, listées en commençant par la plus dure :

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

Minecraft choisit déjà une variante d'après la position d'un bloc, et un groupe de dureté lui fournit le palier à la place, de sorte que la texture et le multiplicateur concordent toujours. Le pack d'exemple fait exactement cela pour sa pierre de rubis.

Trois points doivent être corrects, et aucun ne s'annonce quand il est faux.

**Exactement `buckets` entrées, toutes de même poids.** Le palier sert de position dans la liste : une liste d'une autre longueur, ou dont les poids diffèrent, pointe discrètement vers la mauvaise texture.

**Un nom de modèle précédé de `block/`.** Sur cette version, un blockstate nomme le fichier de modèle en entier : `"model": "mypack:block/stone_step0"` lit donc `models/block/stone_step0.json` ; un simple `mypack:stone_step0` cherche `models/stone_step0.json`, qui n'existe pas, et l'entrée est ignorée sans un mot.

**La même clé que celle que demande le jeu.** Un bloc à un seul état a pour clé `""`, et la pierre vanilla en fait partie. Un bloc avec des propriétés a pour clé l'ensemble de celles-ci : une surcharge pour une bûche demande donc `axis=x`, `axis=y` et `axis=z`, chacun avec sa propre liste.

Activez `worldgenDebug` et chaque groupe de dureté est vérifié par rapport à son modèle précompilé à l'entrée dans un monde, en indiquant le blockstate, le nombre de variantes restantes, la texture finalement associée à chacune et les packs que le jeu a fusionnés pour y arriver. C'est le moyen le plus rapide de repérer l'un des trois points ci-dessus, et il avertit aussi lorsque la surcharge d'un blockstate partagé a modifié un état que le groupe n'avait jamais nommé.

### Ce qu'il ne touche pas

*groupes de dureté*

Seul le minage du joueur lui-même est modifié. Les machines qui cassent des blocs lisent directement la dureté du bloc et ne sont pas affectées. Les blocs posés par un joueur sont tirés comme les autres, puisque le tirage appartient à l'emplacement et non au bloc, et un bloc transporté ailleurs prend ce que dit son nouvel emplacement.

## Compostables

*blocs et objets*

`<namespace>/compostables/*.json`

Le chemin du fichier le nomme dans le journal et rien d'autre ne le lit, donc plusieurs fichiers s'empilent.

Modifie les objets qu'un composteur accepte et la probabilité que chacun fasse monter son niveau. Un pack ajoute ses propres objets ou retire ceux de vanilla. Le chargeur réécrit la table du composteur à chaque lecture des packs, pour que le composteur et tout ce qui le remplit utilisent le résultat, et un pack retiré laisse la table vanilla telle qu'elle était.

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

| Clé            | Type              | Défaut | Rôle                                                                                                                                                                                    |
| -------------- | ----------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | liste             | aucun  | Objets à rendre compostables. Chaque entrée est un objet avec les clés ci-dessous.                                                                                                      |
| `add[].item`   | id d'objet ou tag | aucun  | L'objet sous la forme `namespace:name`, ou un tag d'objet sous la forme `#namespace:name`. Un objet inconnu journalise une ligne qui nomme le fichier et l'id, et l'entrée est ignorée. |
| `add[].chance` | nombre            | aucun  | La chance, de 0 à 1, qu'un objet fasse monter le composteur d'un niveau. Une entrée sans chance, ou hors de 0 à 1, journalise une ligne et est ignorée.                                 |
| `remove`       | liste d'objets    | aucun  | Objets ou tags `#` à retirer de la table, ceux de vanilla compris. Un objet inconnu journalise une ligne et est ignoré.                                                                 |
| `requires`     | liste             | aucun  | Ids de packs qui doivent tous être chargés pour que le fichier s'applique.                                                                                                              |

Quand deux entrées nomment le même objet, la dernière lue l'emporte. Un chargement journalise `Loaded N compostable(s) and M compostable removal(s)`. Retirer un fichier retire ses entrées à la prochaine lecture des packs.

## Graines d'herbe

*blocs et objets*

`<namespace>/grass_seeds/*.json`

Le chemin du fichier le nomme dans le journal et rien d'autre ne le lit, donc plusieurs fichiers s'empilent.

Modifie les graines que la casse de l'herbe peut lâcher. Un pack ajoute sa propre graine à la liste ou retire une graine vanilla. Le chargeur modifie les tables de butin `minecraft:blocks/grass` et `minecraft:blocks/tall_grass` : là où une table lâche des graines de blé, elle choisit désormais une graine dans une liste pondérée, la chance propre à la table, le bonus de fortune et les règles d'explosion restant appliqués au choix. Une table que le data pack d'un monde remplace est laissée telle que ce data pack l'a écrite.

```json
{
  "add": [ { "item": "mypack:rice", "weight": 10 } ],
  "remove": ["minecraft:wheat_seeds"],
  "requires": ["mypack"]
}
```

| Clé            | Type                 | Défaut | Rôle                                                                                                                                                        |
| -------------- | -------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `add`          | liste                | aucun  | Graines à ajouter. Chaque entrée est un objet avec les clés ci-dessous.                                                                                     |
| `add[].item`   | id d'objet           | aucun  | L'objet graine, sous la forme `namespace:name`. Un objet inconnu journalise une ligne qui nomme le fichier et l'id, et l'entrée est ignorée.                |
| `add[].weight` | nombre               | `10`   | La probabilité de la graine face aux autres de la liste. Les graines de blé vanilla pèsent 10. Jamais en dessous de 1.                                      |
| `remove`       | liste d'ids d'objets | aucun  | Objets graines à retirer de la liste. Seules les graines de blé y figurent au départ ; un `remove` qui ne correspond à rien journalise qu'il n'a rien fait. |
| `requires`     | liste                | aucun  | Ids de packs qui doivent tous être chargés pour que le fichier s'applique.                                                                                  |

Les retraits de chaque fichier passent en premier, puis les ajouts de chaque fichier, pour qu'une graine retirée dans un fichier et ajoutée dans un autre soit présente. Les tables sont reconstruites à partir de celles du jeu à chaque chargement, donc retirer un pack rétablit les graines de blé. Un chargement journalise `Loaded N grass seed(s)`.

---

[Sommaire](../../HOWTO.md#français) · [← Précédent](03-blocks-and-items-1.md) · [Suivant →](04-crafting-loot-and-trade.md)
