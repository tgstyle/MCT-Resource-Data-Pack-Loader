[Sommaire](../../HOWTO.md#français) · [← Précédent](06-the-world-2.md) · [Suivant →](08-game-modes.md)

# Générer le monde

## Entrées de worldgen

*générer le monde*

`<namespace>/worldgen/*.json`

Le chemin du fichier nomme l'entrée, et les formes `belt` et `field` initialisent leur bruit à partir de lui : renommer un fichier déplace donc ce qu'il génère.

Décrit quelque chose qui se génère. Chaque entrée est une **forme** placée par une **propagation**, filtrée selon l'endroit où elle est autorisée.

```json
{
  "block": "mypack:ruby_ore",
  "meta": 0,
  "blocks": [
    { "block": "mypack:ruby_ore", "meta": 0, "weight": 80 },
    { "block": "minecraft:wool", "weight": 20, "properties": { "color": "magenta" } }
  ],
  "size": 8,
  "attempts": 12,
  "replace": ["minecraft:stone"],
  "adjacent": ["minecraft:air"],
  "minHeight": 8,
  "maxHeight": 48,
  "dimensions": [0],
  "dimensionsAreBlacklist": false,
  "biomes": ["minecraft:extreme_hills"],
  "biomeTypes": ["MOUNTAIN"],
  "biomesAreBlacklist": false,
  "minTemperature": -100.0,
  "maxTemperature": 100.0,
  "minRainfall": -100.0,
  "maxRainfall": 100.0,
  "minDistanceFromSpawn": 0,
  "sparse": false,
  "retrogen": false,
  "retrogenKey": "ruby_v1",
  "caveRegions": ["dripstone"],
  "snap": "floor",
  "snapDepth": 0,
  "indicators": ["mypack:iron_rock=3", "minecraft:gravel=1", "empty=4"],
  "indicatorCount": { "min": 1, "max": 3 },
  "indicatorSpread": 2,
  "prospectAs": "Hematite",
  "then": ["mypack:quartz_halo=2", "empty=1", { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }],
  "thenCount": 1,
  "thenSpread": 6,
  "thenDepth": { "min": -8, "max": -2 },
  "requires": ["quark"],
  "shape": { "type": "cluster" },
  "spread": { "type": "even" }
}
```

Seul `block` est requis ; tout le reste peut être omis et prend sa valeur par défaut. `blocks` remplace `block` quand un seul ne suffit pas et possède son propre exemple plus bas.

### Ce qu'il place

*entrées de worldgen*

| Clé        | Requis | Valeur                             | Défaut                  | Rôle                                                                                                                   |
| ---------- | ------ | ---------------------------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------------------- |
| `block`    | oui    | nom de bloc                        |                         | Ce qui est placé                                                                                                       |
| `meta`     | non    | entier                             | `0`                     | Quelle variante de ce bloc                                                                                             |
| `blocks`   | non    | liste d'objets                     | aucun                   | Une liste pondérée, utilisée à la place d'un seul bloc. Voir ci-dessous                                                |
| `size`     | non    | entier ou intervalle               | `8`                     | Combien de blocs une tentative place, ou la taille d'une forme dotée d'un rayon                                        |
| `attempts` | non    | entier ou intervalle               | `8`                     | Combien de fois par chunk il essaie                                                                                    |
| `sparse`   | non    | booléen                            | `false`                 | `true` : disperse les blocs au lieu de les tasser. `false` : les tasse ensemble                                        |
| `shape`    | non    | objet                              | `{ "type": "cluster" }` | La forme qu'il prend. Voir [Formes](#formes)                                                                           |
| `spread`   | non    | objet                              | `{ "type": "even" }`    | Où il est placé. Voir [Propagations](#propagations)                                                                    |
| `replace`  | non    | liste de noms de blocs ou d'objets | `["minecraft:stone"]`   | Ce qu'il peut remplacer. Voir ci-dessous                                                                               |
| `adjacent` | non    | liste de noms de blocs ou d'objets | aucun                   | Ne place que si l'un de ceux-ci figure parmi les 26 blocs qui touchent l'emplacement. Mêmes trois formes que `replace` |

### Où il peut se générer

*entrées de worldgen*

| Clé                      | Requis | Valeur                         | Défaut                | Rôle                                                                                                                                                                                                                                                                                                                                                                               |
| ------------------------ | ------ | ------------------------------ | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `minHeight`              | non    | entier                         | `0`                   | Le y le plus bas où il placera                                                                                                                                                                                                                                                                                                                                                     |
| `maxHeight`              | non    | entier                         | `64`                  | Le y le plus haut où il placera                                                                                                                                                                                                                                                                                                                                                    |
| `snap`                   | non    | `floor` ou `ceiling`           | aucun                 | Déplace d'abord chaque tentative verticalement jusqu'au sol ou au plafond de grotte le plus proche                                                                                                                                                                                                                                                                                 |
| `snapDepth`              | non    | entier                         | `0`                   | De combien `snap` se déplace ensuite au-delà de la surface, vers le bas depuis un sol et vers le haut depuis un plafond. `0` reste dans l'espace ouvert contre la surface, `1` est le bloc de surface lui-même, `2` celui qui est derrière. Ce qu'il peut écraser reste régi par `replace` : c'est ainsi qu'un pack répartit en bandes un bloc juste sous le sol plutôt que dessus |
| `dimensions`             | non    | liste d'ids ou de noms         | toutes les dimensions | Dans quelles dimensions il s'exécute, par id ou `namespace:name` d'un fichier de dimension du pack                                                                                                                                                                                                                                                                                 |
| `dimensionsAreBlacklist` | non    | booléen                        | `false`               | `true` : cette liste nomme les dimensions à éviter. `false` : cette liste nomme les seules dimensions à utiliser                                                                                                                                                                                                                                                                   |
| `biomes`                 | non    | liste de noms de biomes        | tous les biomes       | Dans quels biomes il s'exécute. Un nom sans espace de noms est lu d'abord dans celui du pack, puis comme `minecraft`                                                                                                                                                                                                                                                               |
| `biomeTypes`             | non    | liste de types du dictionnaire | aucun                 | Les biomes par type, comme `FOREST` ou `NETHER`                                                                                                                                                                                                                                                                                                                                    |
| `biomesAreBlacklist`     | non    | booléen                        | `false`               | `true` : ces listes nomment ceux à éviter. `false` : ces listes nomment les seuls à utiliser                                                                                                                                                                                                                                                                                       |
| `minTemperature`         | non    | flottant                       | `-100.0`              | Le biome le plus froid dans lequel il se générera                                                                                                                                                                                                                                                                                                                                  |
| `maxTemperature`         | non    | flottant                       | `100.0`               | Le biome le plus chaud dans lequel il se générera                                                                                                                                                                                                                                                                                                                                  |
| `minRainfall`            | non    | flottant                       | `-100.0`              | Le biome le plus sec dans lequel il se générera                                                                                                                                                                                                                                                                                                                                    |
| `maxRainfall`            | non    | flottant                       | `100.0`               | Le biome le plus humide dans lequel il se générera                                                                                                                                                                                                                                                                                                                                 |
| `minDistanceFromSpawn`   | non    | entier, en blocs               | `0`                   | À quelle distance du point d'apparition du monde il commence                                                                                                                                                                                                                                                                                                                       |
| `caveRegions`            | non    | liste de noms de régions       | aucun                 | Ne se génère qu'à l'intérieur de ces [régions de grottes](06-the-world-2.md#régions-de-grottes)                                                                                                                                                                                                                                                                                    |

### Panneaux de surface et suiveurs

*entrées de worldgen*

| Clé               | Requis | Valeur                             | Défaut               | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------------- | ------ | ---------------------------------- | -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `indicators`      | non    | liste de `block=weight`            | aucun                | Des blocs laissés éparpillés en surface au-dessus d'un filon qui s'est généré, afin qu'un joueur puisse savoir ce qui se trouve sous terre ; choisissez-les pour qu'ils correspondent au contenu du filon. `empty=weight` laisse un endroit nu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `indicatorCount`  | non    | entier ou intervalle               | `1`                  | Combien d'endroits de surface chaque filon généré obtient                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `indicatorSpread` | non    | entier, en blocs                   | `0`                  | À quelle distance au-delà de l'emprise du filon un indicateur peut atterrir                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `then`            | non    | liste de `name=weight` ou d'objets | aucun                | Les entrées de worldgen qui poussent à partir de celle-ci juste après sa génération, rattachées à elle : l'origine du suiveur est placée juste hors du bord de ce filon, dans la direction que donnent `thenSpread` et `thenDepth`, de sorte que les deux se touchent. Une entrée est `name=weight`, ou un objet avec `name`, `weight` et ses propres `spread` et `depth` (entier ou intervalle) qui remplacent ceux du filon pour ce seul suiveur, si bien qu'une même liste peut envoyer une pointe de diamant vers le bas et une branche sur le côté. Un nom seul est lu dans le namespace de ce pack, `empty=weight` ne met rien en file. Un suiveur garde sa propre forme, ses blocs, sa taille et son `replace`, mais ignore ses propres tentatives, sa probabilité, sa bande de hauteur et ses filtres de biome, et peut lui-même porter `then`, aussi profondément que le pack le souhaite ; une entrée déjà générée dans la même chaîne l'arrête |
| `thenCount`       | non    | entier ou intervalle               | `1`                  | Combien de suiveurs différents sont choisis dans cette liste par filon généré, chaque entrée au plus une fois : un nombre égal à la longueur de la liste fait donc pousser chacun d'eux                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `thenSpread`      | non    | entier, en blocs                   | le rayon de la forme | De combien la direction dans laquelle pousse un suiveur peut s'incliner latéralement, tirée de moins cette valeur à plus cette valeur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `thenDepth`       | non    | entier ou intervalle               | `0`                  | De combien la direction s'incline vers le bas (négatif) ou vers le haut. `0` sans inclinaison latérale fait pendre le suiveur droit vers le bas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `prospectAs`      | non    | texte                              | le nom du fichier    | Comment un objet de prospection nomme cette entrée dans sa lecture, par ex. `Hematite`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |

### Retrogen et prérequis

*entrées de worldgen*

| Clé           | Requis | Valeur                                        | Défaut                     | Rôle                                                                                                                    |
| ------------- | ------ | --------------------------------------------- | -------------------------- | ----------------------------------------------------------------------------------------------------------------------- |
| `retrogen`    | non    | booléen                                       | `false`                    | `true` : génère aussi dans les chunks qui existent déjà. `false` : les chunks qui existent déjà sont laissés tels quels |
| `retrogenKey` | non    | texte                                         | la clé de la configuration | Remplace la clé de retrogen pour cette seule entrée                                                                     |
| `requires`    | non    | liste d'ids de mods ou de namespaces de packs | aucun                      | L'entrée est ignorée sauf si tous sont présents                                                                         |

### Blocs pondérés

*entrées de worldgen*

`blocks` remplace `block` quand une seule entrée ne suffit pas. Les poids sont relatifs : 80 et 20 donnent donc quatre contre un.

```json
{
  "blocks": [
    { "block": "minecraft:wool", "meta": 2, "weight": 80 },
    { "block": "minecraft:wool", "weight": 20, "properties": { "color": "lime" } }
  ]
}
```

| Clé          | Requis | Valeur                         | Défaut | Rôle                                                                     |
| ------------ | ------ | ------------------------------ | ------ | ------------------------------------------------------------------------ |
| `block`      | oui    | nom de bloc                    |        | Ce qui est placé                                                         |
| `meta`       | non    | entier                         | `0`    | Quelle variante                                                          |
| `weight`     | non    | entier                         | `1`    | Fréquence de choix de celui-ci par rapport aux autres                    |
| `properties` | non    | objet de propriété vers valeur | aucun  | Propriétés d'état de bloc par nom, pour les états sans métadonnée propre |

`block` et `meta` restent requis au niveau supérieur du fichier même quand `blocks` est utilisé ; la première entrée y est une bonne valeur.

### Cibles de remplacement

*entrées de worldgen*

`replace` est une liste, et chaque entrée prend l'une des trois formes.

```json
{
  "replace": [
    "minecraft:stone",
    "minecraft:stone:3",
    { "block": "minecraft:stone", "properties": { "variant": "andesite" } },
    { "block": "minecraft:stone", "meta": 5 }
  ]
}
```

| Forme             | Exemple                                                                   | Ce qu'elle cible                            |
| ----------------- | ------------------------------------------------------------------------- | ------------------------------------------- |
| Nom               | `"minecraft:stone"`                                                       | Tous les états de ce bloc                   |
| Nom et métadonnée | `"minecraft:stone:3"`                                                     | Uniquement cette métadonnée, ici la diorite |
| Objet             | `{ "block": "minecraft:stone", "properties": { "variant": "andesite" } }` | Uniquement cet état                         |

La forme objet accepte aussi `meta` à la place de `properties`, ce qui équivaut à la forme avec deux-points. Utilisez `"minecraft:air"` pour générer dans l'espace libre.

### Blocs adjacents

*entrées de worldgen*

`adjacent` accepte les trois mêmes formes que `replace` et ajoute une seconde condition par-dessus : l'emplacement n'est utilisé que si au moins un des 26 blocs qui le touchent, par les faces, les arêtes et les coins, correspond à la liste. S'il est omis, rien n'est vérifié.

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:sandstone"],
  "adjacent": ["minecraft:air"]
}
```

Cela place du soufre dans le grès uniquement là où il est déjà ouvert sur une grotte ou sur la surface, et laisse en paix le grès enfoui. Les voisins situés dans des chunks qui n'existent pas encore sont considérés comme ne correspondant pas, au lieu d'être lus, de sorte que la vérification ne provoque jamais la génération d'un chunk.

Toutes les formes la respectent, puisqu'elle fait partie de la décision de savoir si un bloc isolé peut être pris. Une `geode` nomme séparément sa croûte et son remplissage, et ces deux-là sont placés sans cette vérification.

Une entrée qui ne nomme que des blocs non enregistrés est ignorée avec une erreur au lieu de se générer partout.

### Entrées de suiveurs

*entrées de worldgen*

Une entrée de la liste `then` d'une entrée de worldgen est un nom accompagné d'un poids, ou un objet quand ce suiveur a besoin d'une direction qui lui est propre.

```json
{
  "then": [
    "mypack:quartz_halo=2",
    "empty=1",
    { "name": "mypack:side_branch", "weight": 1, "spread": 4, "depth": 0 }
  ]
}
```

| Clé      | Requis | Valeur               | Défaut                      | Rôle                                                                                                            |
| -------- | ------ | -------------------- | --------------------------- | --------------------------------------------------------------------------------------------------------------- |
| `name`   | oui    | nom d'entrée         |                             | L'entrée de worldgen qui pousse à partir de celle-ci. Un nom seul est lu dans le namespace de ce pack           |
| `weight` | non    | entier               | `1`                         | Fréquence de choix de ce suiveur par rapport aux autres de la liste                                             |
| `spread` | non    | entier, en blocs     | le `thenSpread` de l'entrée | De combien la direction de ce suiveur peut dévier latéralement, pour cette entrée seulement                     |
| `depth`  | non    | entier ou intervalle | le `thenDepth` de l'entrée  | De combien la direction de ce suiveur penche vers le bas (négatif) ou vers le haut, pour cette entrée seulement |

`name=weight` est la forme courte d'un objet qui ne contient que ces deux clés, et `empty=weight` ne met rien en file d'attente. Comme `spread` et `depth` sont propres à chaque entrée, une même liste peut envoyer une pointe de diamant droit vers le bas et une branche sur le côté à partir du même filon.

## Formes

*générer le monde*

Un bloc `shape` avec un `type`. Les clés non listées pour un type sont ignorées par celui-ci.

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin. Une clé marquée pour un seul type n'est lue que par ce type.

```json
{
  "shape": {
    "type": "geode",
    "radius": 6,
    "height": 8,
    "width": 12,
    "plane": "circle",
    "slim": false,
    "hanging": false,
    "taper": "needle",
    "outline": "minecraft:obsidian",
    "middle": "mypack:calcite",
    "budding": "mypack:budding_amethyst",
    "buddingChance": 0.083,
    "crystal": "mypack:amethyst_cluster",
    "crystalChance": 0.35,
    "crack": 0.95,
    "fill": "minecraft:glowstone",
    "surface": ["minecraft:grass"],
    "seeSky": true,
    "checkStay": true,
    "stackHeight": 1,
    "scatterX": 8,
    "scatterY": 4,
    "scatterZ": 8,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "vines": false,
    "structure": "mypack:crypt",
    "structures": [
      { "structure": "mypack:crypt", "weight": 3 },
      "mypack:shrine"
    ],
    "integrity": 100,
    "lootTable": "mypack:chests/crypt",
    "turns": ["none", { "turn": "half", "weight": 2 }],
    "mirrors": ["none", { "mirror": "leftright", "weight": 2 }],
    "at": [1000, -500],
    "locateAs": "Crypt",
    "field": { "type": "speckle", "spread": 0.15 },
    "threshold": 0.5,
    "fade": 0,
    "pattern": "banded",
    "density": 0.8,
    "rich": "mypack:rich_ruby_ore",
    "poor": "mypack:poor_ruby_ore",
    "richAt": 0.88,
    "poorAt": 0.4,
    "rarity": 400,
    "rarityIsPerChunk": false
  }
}
```

| Type         | Ce qu'il crée                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cluster`    | L'amas par défaut, un filon de minerai. Utilise `size`                                                                                                                                                                                                                                                                                                                                                                           |
| `largevein`  | Un long filon sinueux avec des ramifications. Utilise `size`                                                                                                                                                                                                                                                                                                                                                                     |
| `plate`      | Un disque plat                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `geode`      | Une poche creuse avec une croûte                                                                                                                                                                                                                                                                                                                                                                                                 |
| `decoration` | Un semis en surface, comme des fleurs ou des champignons. Utilise `size`                                                                                                                                                                                                                                                                                                                                                         |
| `tree`       | Un arbre entier                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `vines`      | Des lianes sur ce qui est déjà là. Utilise `size`                                                                                                                                                                                                                                                                                                                                                                                |
| `basin`      | Une cuvette qui s'approfondit vers le milieu                                                                                                                                                                                                                                                                                                                                                                                     |
| `spire`      | Une colonne qui s'effile                                                                                                                                                                                                                                                                                                                                                                                                         |
| `nodule`     | Une boule irrégulière                                                                                                                                                                                                                                                                                                                                                                                                            |
| `vent`       | Une colonne étroite qui s'arrête dès qu'elle heurte quelque chose                                                                                                                                                                                                                                                                                                                                                                |
| `imprint`    | Un de vos modèles `.nbt`. Un modèle qui tient dans un chunk est décalé pour atterrir en entier dans le chunk en cours de construction, au lieu d'empiéter sur un voisin qui n'a pas encore été créé, quelle que soit son orientation ; un modèle plus grand qu'un chunk n'est placé que là où le terrain environnant existe déjà                                                                                                 |
| `belt`       | Un amas couvrant plusieurs chunks, pour les régions de pierre                                                                                                                                                                                                                                                                                                                                                                    |
| `field`      | Des filons calculés pour tous les blocs à la fois, partageant leur forme avec les groupes de dureté                                                                                                                                                                                                                                                                                                                              |
| `vein`       | Un gisement calculé comme un champ de bruit à graine autour d'une origine, à la manière d'Immersive Geology : chaque chunk écrit sa propre tranche de chaque filon dont la portée de 24 blocs l'atteint, donc rien ne se propage en cascade, et `/rdplserver vein` peut dire où se trouvera un filon avant que le terrain soit créé. Utilise `size`, `attempts`, `rarity` et la bande d'altitude ; `pattern` choisit l'apparence |
| `spring`     | Un fluide qui suinte d'une paroi de grotte : placé là où il y a de la roche au-dessus, en dessous et sur trois côtés, avec un côté ouvert, et mis en écoulement                                                                                                                                                                                                                                                                  |

### Taille et forme

*formes*

| Clé             | Utilisé par                                    | Valeur                       | Défaut                             | Rôle                                                                                                                                                                                                   |
| --------------- | ---------------------------------------------- | ---------------------------- | ---------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `type`          | tous                                           | l'une des formes ci-dessus   | `cluster`                          | Quelle forme                                                                                                                                                                                           |
| `radius`        | plate, geode, basin, spire, nodule, vent, belt | entier ou intervalle         | `6`, `32` pour belt                | Largeur. Au plus `8` pour plate, spire, nodule et vent, `16` pour basin ; une valeur au-dessus de son maximum consigne un avertissement et est ramenée à lui. belt n'a pas de maximum                  |
| `height`        | plate, geode, basin, spire, vent, tree         | entier ou intervalle         | `1`, `8` pour geode, `5` pour tree | Sa hauteur ou son épaisseur                                                                                                                                                                            |
| `width`         | geode                                          | entier ou intervalle         | `12`                               | L'étendue totale de la poche                                                                                                                                                                           |
| `plane`         | plate, basin, spire, vent                      | `circle`, `square`           | `circle`                           | Son empreinte au sol                                                                                                                                                                                   |
| `slim`          | plate, largevein, nodule                       | booléen                      | `false`                            | `true` : Plate : une couche de moins. Largevein : branches d'un seul bloc. Nodule : coque creuse. `false` : plate et largevein gardent leur épaisseur et leurs branches pleines, et nodule reste plein |
| `hanging`       | spire, vent                                    | booléen                      | `false`                            | `true` : pousse vers le bas depuis un plafond au lieu de vers le haut depuis un sol. `false` : pousse vers le haut depuis un sol                                                                       |
| `taper`         | spire                                          | `straight`, `bell`, `needle` | `straight`                         | Comment la largeur diminue vers la pointe. `straight` s'amincit régulièrement, `bell` garde sa largeur en bas puis chute, `needle` s'affine d'emblée en une longue pointe                              |
| `outline`       | geode                                          | nom de bloc                  | aucun                              | Le bloc de la croûte                                                                                                                                                                                   |
| `fill`          | geode                                          | nom de bloc                  | aucun                              | Ce qui remplit le milieu. S'il est omis, le milieu est creux                                                                                                                                           |
| `middle`        | geode                                          | nom de bloc                  | aucun                              | Une coque entre le corps et `outline`, la calcite d'une géode d'améthyste moderne                                                                                                                      |
| `budding`       | geode                                          | nom de bloc                  | aucun                              | Substitué aux blocs du corps qui font face au milieu creux, comme l'améthyste bourgeonnante. Nécessite `fill`                                                                                          |
| `buddingChance` | geode                                          | 0.0 à 1.0                    | `0.083`                            | Quelle part de ces blocs du corps bourgeonne                                                                                                                                                           |
| `crystal`       | geode                                          | nom de bloc                  | aucun                              | Qui pousse dans le creux à côté d'un bloc `budding`, comme un amas d'améthyste                                                                                                                         |
| `crystalChance` | geode                                          | 0.0 à 1.0                    | `0.35`                             | Quelle part de ces emplacements en voit pousser un                                                                                                                                                     |
| `crack`         | geode                                          | 0.0 à 1.0                    | `0`                                | La probabilité qu'une géode soit ouverte : un tube allant du milieu vers l'extérieur à travers chaque couche d'un côté, rempli avec `fill`. Les géodes d'améthyste modernes utilisent `0.95`           |

### Placement

*formes*

| Clé                | Utilisé par             | Valeur                 | Défaut                  | Rôle                                                                                                                                                                                                                                                             |
| ------------------ | ----------------------- | ---------------------- | ----------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `surface`          | decoration, tree, spire | liste de noms de blocs | aucun                   | Ce sur quoi il se posera. Spire : le bloc sur lequel sa base doit reposer, ou auquel elle pend quand `hanging` vaut `true`. Chaque entrée désigne un bloc, un état ou une valeur de meta, sous les formes d'une [cible de remplacement](#cibles-de-remplacement) |
| `whole`            | spire, vent             | booléen                | `false`                 | `true` : placé seulement là où tous ses blocs tiennent. `false` : place les blocs qui tiennent et ignore le reste                                                                                                                                                |
| `seeSky`           | decoration              | booléen                | `true`                  | `true` : ne place que là où le ciel est visible. `false` : place, que le ciel soit visible ou non                                                                                                                                                                |
| `checkStay`        | decoration              | booléen                | `true`                  | `true` : ne place que là où le bloc survivrait. `false` : place sans ce contrôle                                                                                                                                                                                 |
| `stackHeight`      | decoration              | entier ou intervalle   | `1`                     | Combien en empiler les uns sur les autres                                                                                                                                                                                                                        |
| `scatterX`         | decoration, tree        | entier                 | `8`                     | Jusqu'où il s'écarte latéralement                                                                                                                                                                                                                                |
| `scatterY`         | decoration, tree        | entier                 | `4`                     | Jusqu'où il s'écarte verticalement                                                                                                                                                                                                                               |
| `scatterZ`         | decoration, tree        | entier                 | `8`                     | Jusqu'où il s'écarte latéralement                                                                                                                                                                                                                                |
| `rarity`           | toutes                  | entier                 | aucun (`400` pour belt) | Un placement par ce nombre de chunks. Sur une ceinture, cela espace les ceintures ; sur toute autre forme, cela filtre l'entrée entière, de sorte qu'un seul chunk sur ce nombre tente ses `attempts`. `field` l'ignore                                          |
| `rarityIsPerChunk` | toute                   | booléen                | `false`                 | `true` : `rarity` est le nombre de placements que reçoit chaque chunk. `false` : `rarity` garde son sens habituel                                                                                                                                                |

### Arbres

*formes*

```json
{
  "shape": { "type": "tree", "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves", "height": { "min": 4, "max": 7 }, "surface": ["minecraft:grass"] }
}
```

Un `tree` sans `log` ni `leaves` ne génère rien, et le dit dans le journal. Nommer une `structure`, ou plusieurs sous `structures`, plante ce modèle à chaque emplacement au lieu d'y faire pousser un arbre, et ni `log` ni `leaves` ne sont alors nécessaires ; un arbre issu d'un modèle lit `turns`, `mirrors`, `integrity`, `lootTable` et `locateAs` exactement comme le fait un `imprint`.

| Clé      | Utilisé par | Valeur      | Défaut  | Rôle                                                                  |
| -------- | ----------- | ----------- | ------- | --------------------------------------------------------------------- |
| `log`    | tree        | nom de bloc | aucun   | Le bloc du tronc                                                      |
| `leaves` | tree        | nom de bloc | aucun   | Le bloc de feuillage                                                  |
| `vines`  | tree        | booléen     | `false` | `true` : fait pendre des lianes aux feuilles. `false` : pas de lianes |

### Placer des modèles

*formes*

| Clé          | Utilisé par   | Valeur               | Défaut | Rôle                                                                                                                                                                                                                                                                                 |
| ------------ | ------------- | -------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structure`  | imprint, tree | `namespace:name`     | aucun  | Le modèle à placer                                                                                                                                                                                                                                                                   |
| `integrity`  | imprint, tree | 1 à 100              | `100`  | Pourcentage des blocs du modèle qui apparaissent réellement                                                                                                                                                                                                                          |
| `lootTable`  | imprint, tree | `namespace:path`     | aucun  | La table de butin dont est rempli chaque coffre du modèle placé à sa première ouverture, ainsi que tout autre conteneur qui en accepte une, boîte de shulker ou caisse d'un mod comprises. Couvre `structure` et chaque entrée de `structures` ; chaque coffre tire sa propre graine |
| `respawn`    | imprint       | objet                | aucun  | Remet le modèle placé en place après que les joueurs l'ont vidé. [Structures qui réapparaissent](#structures-qui-réapparaissent)                                                                                                                                                     |
| `structures` | imprint, tree | liste                | aucun  | Plusieurs modèles au choix, un seul placé à chaque fois. Chaque entrée s'écrit `{ "structure": "namespace:name", "weight": 3 }`, ou un simple nom pour des chances égales. Remplace `structure`                                                                                      |
| `turns`      | imprint, tree | liste                | toutes | Dans quel sens il peut être placé : `none`, `quarter`, `half`, `threequarter`. Les entrées peuvent porter un `weight`. S'il est omis, les quatre sont équiprobables                                                                                                                  |
| `mirrors`    | imprint, tree | liste                | aucun  | Le retourner aussi : `none`, `leftright`, `frontback`, avec `weight` facultatif. Une entrée qui nomme son propre poids est un objet avec `mirror` et `weight`, comme `{ "mirror": "leftright", "weight": 2 }`, et une entrée de `turns` de même avec `turn`                          |
| `at`         | imprint       | deux entiers, x et z | aucun  | Place une seule fois, exactement à ces coordonnées de bloc en surface, quand ce chunk se génère, au lieu d'un tirage aléatoire. Voir [Structures à des endroits précis](#structures-à-des-endroits-précis)                                                                           |
| `locateAs`   | imprint, tree | texte                | aucun  | Enregistre chaque structure placée par cette entrée sous ce nom, pour que `/locate <name>` trouve la plus proche. Voir [Retrouver les structures placées](#retrouver-les-structures-placées)                                                                                         |

Pour une forme qu'aucun type intégré ne couvre, `imprint` est la solution : construisez-la comme un modèle `.nbt` et placez celui-ci, avec `structures` pour le varier, `turns` et `mirrors` pour le tourner, et `integrity` pour le dissoudre en quelque chose de plus rugueux que le fichier que vous avez dessiné.

### Structures à des endroits précis

*formes*

Les structures vanilla se fixent à des endroits exacts avec `structureAt` dans les réglages `terrain`, sous forme d'entrées `structure=x,z`, une par ligne : `"structureAt": ["villages=1000,-500"]`. **Les x et z sont des coordonnées de bloc, pas de chunk**, et la structure se génère dans le chunk qui contient ce bloc ; le puits d'un village se dresse sur ce bloc même, tandis que les autres structures démarrent là où le jeu les ferait démarrer dans ce chunk. Une entrée par instance voulue. Son espacement, sa séparation, sa distance minimale d'apparition et ses vérifications de terrain plat sont tous mis de côté, donc l'endroit relève de la responsabilité du pack, et deux points fixés à moins d'un chunk l'un de l'autre mettent deux structures dans le même chunk. Une fois fondée, la structure s'ancre au sol de son chunk selon les règles habituelles.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "structureAt": ["villages=1000,-500", "Fortress=-2000,300"]
  }
}
```

| Réglage       | Type                     | Défaut | Rôle                                                                                                                                                                                                                                                                                                               |
| ------------- | ------------------------ | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `structureAt` | liste de `structure=x,z` | aucun  | Fixe une structure vanilla à un endroit exact, une entrée par instance voulue. Les x et z sont des coordonnées de bloc, et la structure se génère dans le chunk qui contient ce bloc ; son espacement, sa séparation, sa distance minimale d'apparition et ses vérifications de terrain plat sont tous mis de côté |

Une entrée `imprint` se fixe de la même façon avec `"at": [x, z]` dans sa forme, se plaçant exactement une fois à ces coordonnées en surface quand ce chunk se génère, au lieu d'un tirage aléatoire. Elle se combine avec `locateAs`, de sorte qu'une structure fixée peut aussi être retrouvée avec /locate.

### Retrouver les structures placées

*formes*

Une entrée `imprint` avec `"locateAs": "Crypt"` enregistre chaque structure qu'elle place sous ce nom, et `/locate Crypt` désigne alors la plus proche, le nom étant proposé dans la complétion par tabulation. Seules les structures déjà générées peuvent être retrouvées, puisque les structures de pack sont placées au hasard à mesure que les chunks sont créés, et non sur une grille que le jeu pourrait prédire. Les noms sont conservés dans la sauvegarde du monde, donc ils survivent aux redémarrages et fonctionnent sur les serveurs. Un nom enregistré ainsi peut aussi recevoir sa propre permission avec `gotoPlaceLevels`, afin qu'un pack décide qui peut être emmené vers ses propres structures séparément de celles de vanilla.

Une recherche de structure ne trouve les structures vanilla que là où le générateur de la dimension est celui de l'Overworld, du Nether ou de l'End (`Village`, `Mansion`, `Temple`, `Mineshaft`, `Stronghold` et `Monument` dans l'Overworld, `Fortress` dans le Nether, `EndCity` dans l'End) ; un générateur plat, vide ou autre n'en a aucune à chercher, si bien que ces noms ne trouvent rien là-bas. Pendant qu'une recherche tourne, un second `/locate` ou `/goto` répond qu'une recherche est déjà en cours et n'en lance pas une autre. Les lieux mémorisés pour un nom ne comptent chaque endroit qu'une fois, et le plus proche se mesure à plat, sans tenir compte de la hauteur.

### Clés de champs et de filons

*formes*

| Clé         | Utilisé par | Valeur                        | Défaut                  | Rôle                                                                                                                                                                                                                                                                             |
| ----------- | ----------- | ----------------------------- | ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `field`     | field       | objet                         | `{ "type": "speckle" }` | Comment le champ est calculé. Mêmes clés que le `field` d'un groupe de dureté, décrites sous [Le champ](03-blocks-and-items-2.md#le-champ) : `speckle` avec `chances` et `spread`, ou `seeded` avec `cell`, `seeds`, `reach`, `arms` et `armReach`                               |
| `threshold` | field, vein | 0.0 à 1.0                     | `0.5` (`0.4` pour vein) | Quelle intensité le champ doit atteindre en un bloc pour qu'il soit placé. Plus bas, cela remplit davantage                                                                                                                                                                      |
| `fade`      | field       | entier                        | `0`                     | Éparpille le haut de la bande au lieu de la terminer net : sur ce nombre de blocs au sommet de l'intervalle d'altitude, la probabilité de placement de chaque bloc diminue progressivement, le même aspect que le moteur donne à `deepStone` là où il rejoint le monde au-dessus |
| `pattern`   | vein        | `default`, `banded` ou `tube` | `default`               | L'apparence du gisement : un amas déformé, des strates empilées tous les quelques blocs, ou des tubes creux serpentant dans la roche                                                                                                                                             |
| `density`   | vein        | 0.0 à 1.0                     | `1.0`                   | La part des blocs éligibles qui sont réellement placés, un tirage à pile ou face par bloc                                                                                                                                                                                        |
| `rich`      | vein        | nom de bloc                   | aucun                   | Placé dans le cinquième supérieur de l'intervalle du champ au-dessus de `threshold`, le cœur du gisement, à la place des blocs de l'entrée                                                                                                                                       |
| `poor`      | vein        | nom de bloc                   | aucun                   | Placé dans les deux cinquièmes inférieurs de cet intervalle, la frange, à la place des blocs de l'entrée ; le milieu est constitué des blocs de l'entrée. Si l'un des paliers est omis, les blocs de l'entrée y sont placés                                                      |
| `richAt`    | vein        | 0.0 à 1.0                     | `0.88`                  | Où le palier riche commence dans cet intervalle : `0.88` limite le bloc riche au huitième le plus intense du gisement, un nombre plus bas épaissit le cœur riche, `1.0` ne laisse aucun bloc riche                                                                               |
| `poorAt`    | vein        | 0.0 à 1.0                     | `0.4`                   | Où commencent les blocs propres à l'entrée : en dessous, le bloc `poor` est placé, donc `0.4` donne une frange des deux cinquièmes inférieurs et `0.0` ne laisse aucune frange pauvre. Borné à `richAt`                                                                          |

### Ceintures

*formes*

Une `belt` est une boule bien plus grande qu'un chunk, utilisée pour des régions de pierre plutôt que pour des filons de minerai. Son `radius` est la taille de la boule, et chaque chunk calcule lui-même où commencent les boules proches de lui, à partir de la graine du monde et du nom de l'entrée, de sorte qu'une ceinture ressort entière quelle que soit la façon dont les chunks sont générés et que rien n'est jamais écrit dans un chunk voisin.

```json
{
  "shape": { "type": "belt", "radius": 32, "rarity": 400 }
}
```

Une ceinture ignore `attempts` et `spread`, puisqu'elle est placée par chunk et non par tentative. `minHeight` et `maxHeight` forment la bande où se trouvent les centres, et la boule s'étend de `radius` au-delà de cette bande. `replace` décide de ce qu'elle dévore, `biomes` et les limites de température et de précipitations sont vérifiés au centre, de sorte qu'une ceinture apparaît soit entière, soit pas du tout, au lieu d'être coupée à la frontière d'un biome.

Le coût croît avec le cube de `radius`, et une `rarity` basse le multiplie, donc partez des valeurs par défaut et augmentez le rayon lentement.

### Champs

*formes*

Un `field` ne place rien en un point et tout à la fois. Au lieu de choisir un endroit et de construire une forme autour, il pose une question à chaque bloc du chunk, entre `minHeight` et `maxHeight`, et place là où la réponse atteint au moins `threshold`. La question est la même que celle des groupes de dureté, de sorte que les deux décrivent les mêmes filons, et qu'un pack peut créer un groupe et une entrée qui concordent.

```json
{
  "block": "mypack:sulfur_ore",
  "replace": ["minecraft:stone"],
  "minHeight": 8,
  "maxHeight": 48,
  "shape": {
    "type": "field",
    "threshold": 0.6,
    "field": { "type": "speckle", "spread": 0.15 }
  }
}
```

| Clé         | Requis | Valeur    | Défaut | Rôle                                                                                      |
| ----------- | ------ | --------- | ------ | ----------------------------------------------------------------------------------------- |
| `threshold` | non    | 0.0 à 1.0 | `0.5`  | Quelle intensité le champ doit atteindre avant qu'un bloc soit placé                      |
| `field`     | oui    | objet     | aucun  | Le même objet que celui d'un groupe de dureté, avec les mêmes types `speckle` et `seeded` |

Un `threshold` bas prend la majeure partie du champ et donne de larges veines, un `threshold` élevé ne prend que le centre de chaque amas et donne de petites poches dispersées. Avec `speckle`, vous obtenez de nombreuses minuscules taches ; avec `seeded`, des plaques plus rondes ou, dès qu'il a des bras, des nœuds dont les tentacules s'étendent entre eux.

Comme une ceinture, un champ ignore `attempts` et `spread`, puisqu'on l'interroge par chunk et non par tentative, et il n'écrit jamais dans un chunk voisin. Il est calculé à partir de la graine du monde et du nom de l'entrée, donc la même graine donne toujours les mêmes filons, et deux entrées de noms différents ne s'alignent jamais. `replace`, `adjacent`, `biomes` et les limites climatiques s'appliquent comme d'habitude.

Un filon `field` est la seule forme que l'on décrit au lieu de la choisir. Il exécute le même réseau que celui des groupes de dureté, donc `seeded` avec quelques bras donne des nœuds dont les tentacules s'étendent vers leurs voisins, ce qui fait un filon plutôt qu'un amas, et `threshold` décide quelle part est assez solide pour être placée :

```json
{
  "shape": {
    "type": "field",
    "threshold": 0.4,
    "field": { "type": "seeded", "cell": 10, "reach": 6.0, "arms": 3, "armReach": 5.0 }
  }
}
```

Les clés vont dans un objet `field` à part, et non à côté de `type`, puisque le `type` de la forme dit déjà `field`.

## Propagations

*générer le monde*

Un bloc `spread` avec un `type`.

Chaque clé est montrée d'un coup. Un vrai fichier n'écrit que celles dont il a besoin. Une clé marquée pour un type n'est lue que par ce type.

```json
{
  "spread": {
    "type": "centered",
    "center": 32,
    "range": 12,
    "smoothness": 3,
    "veinHeight": 24,
    "veinDiameter": 12,
    "verticalDensity": 16,
    "horizontalDensity": 32,
    "offsetMin": 0,
    "offsetMax": 2,
    "ceiling": false
  }
}
```

| Type        | Où elle place les choses                                                |
| ----------- | ----------------------------------------------------------------------- |
| `even`      | N'importe où entre les altitudes, de façon uniforme. Celle par défaut   |
| `centered`  | Pondérée vers une altitude, de plus en plus clairsemée avec la distance |
| `sprawl`    | Filons fractals couvrant une plage d'altitudes                          |
| `terrain`   | Suit la surface                                                         |
| `cavern`    | Sur le sol des grottes, ou leur plafond                                 |
| `submerged` | Sous l'eau ou un autre fluide                                           |

| Clé                 | Utilisée par | Valeur                           | Défaut                            | Rôle                                                                                                                                                                                                                                                                                                             |
| ------------------- | ------------ | -------------------------------- | --------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`              | tous         | l'une des propagations ci-dessus | `even`                            | Quelle propagation                                                                                                                                                                                                                                                                                               |
| `center`            | centered     | entier                           | milieu de la plage d'altitudes    | L'altitude autour de laquelle elle se concentre                                                                                                                                                                                                                                                                  |
| `range`             | centered     | entier                           | la moitié de la plage d'altitudes | Jusqu'où elle s'étend à partir de cette altitude                                                                                                                                                                                                                                                                 |
| `smoothness`        | centered     | 1 à 8                            | `2`                               | Combien de tirages de `range` sont additionnés. La bande s'étend d'environ `range` fois la moitié de ce nombre autour de `center`, donc chaque tirage l'élargit, et davantage de filons se rassemblent près de `center` à l'intérieur. Avec la valeur par défaut `2`, la bande s'étend de `range` de chaque côté |
| `veinHeight`        | sprawl       | entier                           | la plage d'altitudes              | La hauteur d'un filon                                                                                                                                                                                                                                                                                            |
| `veinDiameter`      | sprawl       | entier                           | `12`                              | La largeur d'un filon                                                                                                                                                                                                                                                                                            |
| `verticalDensity`   | sprawl       | 1 à 100                          | `16`                              | La compacité à la verticale                                                                                                                                                                                                                                                                                      |
| `horizontalDensity` | sprawl       | 1 à 100                          | `32`                              | La compacité à l'horizontale                                                                                                                                                                                                                                                                                     |
| `offsetMin`         | terrain      | entier                           | `0`                               | Décalage minimal par rapport à la surface                                                                                                                                                                                                                                                                        |
| `offsetMax`         | terrain      | entier                           | `offsetMin`                       | Décalage maximal par rapport à la surface                                                                                                                                                                                                                                                                        |
| `ceiling`           | cavern       | booléen                          | `false`                           | `true` : s'accroche au plafond de la grotte plutôt qu'au sol. `false` : s'accroche au sol                                                                                                                                                                                                                        |

## Cartes de structures

*générer le monde*

Une carte de structures assemble des modèles en un seul bâtiment nommé sur une grille, bien au-delà de la limite de 32 blocs d'un simple fichier `.nbt`. Chaque couche est dessinée en rangées de caractères uniques, un caractère par cellule, et s'empile d'une hauteur de cellule au-dessus de la couche précédente. Au plus 8 couches de 8 sur 8 cellules, ce qui, avec la cellule par défaut de 32, fait 256 blocs de côté, la hauteur de construction de vanilla.

`<namespace>/structuremaps/*.json`

```json
{
  "name": "Castle",
  "cell": 32,
  "ground": 0,
  "spacing": 64,
  "chance": 25,
  "at": [128, -64],
  "dimensions": [0],
  "layers": [
    {
      "palette": { "a": "mypack:keep_base", "b": ["mypack:wall=3", "mypack:wall_broken=1"] },
      "map": ["aba",
              "b.b",
              "aba"]
    },
    {
      "palette": { "a": "mypack:keep_top" },
      "map": [".a.",
              "...",
              ".a."]
    }
  ]
}
```

Une carte peut aussi s'enfoncer sous le terrain et remplir les spawners et les coffres que contiennent ses modèles :

```json
{
  "cell": 24,
  "depth": [8, 20],
  "spacing": 48,
  "chance": 30,
  "spawners": ["minecraft:zombie=3", "minecraft:skeleton=2", "mypack:angry_cow"],
  "loot": "minecraft:chests/simple_dungeon",
  "layers": [
    {
      "palette": { "a": "mypack:dungeon_rooms" },
      "map": ["aa",
              "aa"]
    }
  ]
}
```

Une carte peut être limitée à certains biomes et tenue à l'écart du point d'apparition :

```json
{
  "cell": 32,
  "spacing": 48,
  "chance": 40,
  "biomeTypes": ["FOREST", "PLAINS"],
  "noOceans": true,
  "minDistanceFromSpawn": 200,
  "dimensions": [-1],
  "dimensionsAreBlacklist": true,
  "layers": [
    {
      "palette": { "a": "mypack:ruin" },
      "map": ["a"]
    }
  ]
}
```

| Réglage                  | Type                           | Défaut            | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------------ | ------------------------------ | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`                   | texte                          | le nom du fichier | Comment la carte est appelée dans les journaux                                                                                                                                                                                                                                                                                                                                                                                      |
| `cell`                   | nombre                         | `32`              | Le pas de la grille en blocs, jusqu'à 48. Un modèle plus petit que la cellule se place au coin de la cellule, de sorte que les pièces de pleine taille se raccordent sans couture                                                                                                                                                                                                                                                   |
| `ground`                 | nombre                         | `0`               | Quelle couche repose sur la surface du terrain. Les couches précédentes creusent vers le bas, ce qui donne des sous-sols au bâtiment                                                                                                                                                                                                                                                                                                |
| `at`                     | deux nombres                   | aucun             | Fixe une copie à des coordonnées de bloc exactes, comme `structureAt` fixe un village                                                                                                                                                                                                                                                                                                                                               |
| `spacing`                | nombre                         | `0`               | Disperse des copies sur une grille espacée de ce nombre de chunks, avec un décalage aléatoire tiré de la graine du monde. `0` n'en disperse aucune, donc une carte avec seulement `at` ne se construit qu'une fois                                                                                                                                                                                                                  |
| `chance`                 | nombre                         | `100`             | Le pourcentage des emplacements de la grille qui construisent une copie                                                                                                                                                                                                                                                                                                                                                             |
| `depth`                  | nombre ou deux nombres         | aucun             | Enfonce le bâtiment sous le terrain : le sol de la couche `ground` se trouve à autant de blocs sous la surface échantillonnée, au lieu d'être à sa hauteur. Deux nombres donnent un minimum et un maximum, et chaque copie tire le sien à partir de la graine du monde. S'applique aux copies que la carte disperse ou épingle avec `at` ; une carte qu'un village ou une ville place pose toujours sa couche `ground` à la surface |
| `spawners`               | liste d'ids d'entité           | aucun             | Le mob de chaque spawner des modèles de la carte qui a été enregistré sans mob ou avec un simple cochon. Une entrée peut porter un poids, comme `id=2` ; un spawner enregistré avec un autre mob qu'un cochon le garde. Un id qu'aucun registre ne connaît (la variante d'entité d'un pack quand `vanillaClients` est à `true`) est écarté du tirage                                                                                |
| `loot`                   | id de table de butin           | aucun             | La table de butin de chaque coffre et coffre piégé des modèles de la carte qui a été enregistré sans table de butin et sans objets ; un coffre enregistré avec l'un des deux le garde                                                                                                                                                                                                                                               |
| `respawn`                | objet                          | aucun             | Remet le bâtiment en place après que les joueurs l'ont vidé. [Structures qui réapparaissent](#structures-qui-réapparaissent)                                                                                                                                                                                                                                                                                                        |
| `dimensions`             | liste d'ids ou de noms         | toutes            | Dimensions où la carte peut se construire, par id ou `namespace:name` d'un fichier de dimension du pack                                                                                                                                                                                                                                                                                                                             |
| `dimensionsAreBlacklist` | `true`/`false`                 | `false`           | `true` : `dimensions` nomme les dimensions à éviter. `false` : il nomme les seules où construire                                                                                                                                                                                                                                                                                                                                    |
| `biomes`                 | liste d'identifiants de biomes | toutes            | Biomes où la carte peut se construire, vérifiés au centre de son emprise. Un nom sans espace de noms est d'abord cherché dans l'espace de noms du pack                                                                                                                                                                                                                                                                              |
| `biomeTypes`             | liste de texte                 | toutes            | Types de biomes (`FOREST`, `SANDY`, `OCEAN`) où la carte peut se construire, ajoutés à `biomes`                                                                                                                                                                                                                                                                                                                                     |
| `biomesAreBlacklist`     | booléen                        | `false`           | `true` : `biomes` et `biomeTypes` sont ceux à éviter. `false` : ce sont ceux à utiliser                                                                                                                                                                                                                                                                                                                                             |
| `minDistanceFromSpawn`   | nombre                         | `0`               | Aucune copie ne se construit à moins de ce nombre de blocs du point d'apparition du monde                                                                                                                                                                                                                                                                                                                                           |
| `noOceans`               | booléen                        | `false`           | `true` : aucune copie ne se construit là où le centre de l'emprise est un biome océanique                                                                                                                                                                                                                                                                                                                                           |
| `layers`                 | liste                          | aucun             | Les couches, de bas en haut, chacune avec une `palette` et une `map`                                                                                                                                                                                                                                                                                                                                                                |

Une palette nomme des modèles par clé de registre à partir du dossier `<namespace>/structures/` d'un pack.

| Valeur                                      | Rôle                                                                                                                                                                                                                     |
| ------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `"a": "mypack:keep"`                        | Chaque cellule `a` de cette couche place ce modèle                                                                                                                                                                       |
| `"a": ["mypack:wall=3", "mypack:broken=1"]` | Chaque cellule `a` tire dans la liste selon les poids, à partir de la graine du monde et de l'emplacement de la cellule, de sorte que deux copies du bâtiment diffèrent mais qu'un même monde construit toujours le même |
| `.`                                         | Une cellule vide, rien n'est placé                                                                                                                                                                                       |

Chaque copie tire l'une des quatre orientations à partir de la graine du monde et le bâtiment entier tourne d'un bloc, modèles compris, de sorte que les murs qui se rejoignent d'une cellule à l'autre se rejoignent toujours. La couche de sol repose sur la surface du terrain échantillonnée sous le milieu du bâtiment. Chaque chunk ne construit que sa propre tranche de la grille, donc un bâtiment qui s'étend sur de nombreux chunks apparaît sans génération en cascade, quel que soit l'ordre de chargement des chunks. Une [parcelle de village](#parcelles-de-village) de type `template` peut aussi nommer une carte comme `structure`, ce qui fait du composite un bâtiment de village.

Une carte creuse le terrain : chaque bloc qu'un modèle contient, air compris, remplace ce qui s'y trouvait, tandis qu'une cellule vide ou l'espace autour d'un modèle plus petit reste plein ; il faut donc donner à chaque salle son air dans le modèle et à un puits ses cellules jusqu'à la surface.

## Structures qui réapparaissent

*générer le monde*

Une structure peut revenir une fois que les joueurs l'ont vidée : ses coffres se remplissent à nouveau, ses générateurs se remettent en place, ses monstres reviennent, et les murs cassés peuvent être reconstruits. Ajoutez un objet `respawn` à une carte de structures, une région de grottes, une parcelle de village ou au `shape` d'une entrée `imprint` de worldgen.

```json
{
  "cell": 24,
  "at": [128, -64],
  "loot": "minecraft:chests/simple_dungeon",
  "respawn": { "after": 1200, "playerDistance": 48, "loot": "emptied", "rebuild": "broken" },
  "layers": [
    {
      "palette": { "a": "mypack:crypt" },
      "map": ["a"]
    }
  ]
}
```

| Réglage          | Type       | Défaut    | Rôle                                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------- | ---------- | --------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `after`          | nombre     | aucun     | Secondes entre une réinitialisation et la suivante, comptées à partir de la construction de la structure. Au moins `10` ; `0` désactive la réapparition. Obligatoire                                                                                                                                                                                                                         |
| `playerDistance` | nombre     | `64`      | Aucune réinitialisation tant qu'un joueur se trouve à moins de ce nombre de blocs de la structure, jusqu'à `256` ; elle réessaie 15 secondes plus tard                                                                                                                                                                                                                                       |
| `loot`           | texte      | `emptied` | Quels coffres se remplissent à nouveau à partir de la table de butin avec laquelle ils ont été construits, comme indiqué ci-dessous                                                                                                                                                                                                                                                          |
| `spawners`       | booléen    | `true`    | `true` : remet chaque générateur comme il a été construit, monstre et minutage compris. `false` : les générateurs ne sont pas remis                                                                                                                                                                                                                                                          |
| `mobs`           | booléen    | `true`    | `true` : remet les monstres que contient le modèle, dans les empreintes, les régions de grottes et les cartes de structures uniquement. `false` : les monstres ne sont pas remis                                                                                                                                                                                                             |
| `mobCap`         | nombre     | `0`       | Le nombre maximal de types de monstres du modèle vivants dans la structure après une réinitialisation, jusqu'à `64`. `0` en laisse autant que le modèle en contient. Une valeur hors de `0` à `64` est signalée dans le journal et `0` est utilisé. Elle compte chaque monstre que contient le modèle et ne s'applique qu'aux empreintes, aux régions de grottes et aux cartes de structures |
| `keepPortals`    | true/false | `false`   | `true` : une reconstruction laisse seuls chaque bloc de portail et chaque bloc de portway présent dans la structure, de sorte qu'un passage qui y est placé survit. S'applique aux cartes de structures, aux villages, aux empreintes, aux régions de grottes et aux donjons                                                                                                                 |
| `skipClaimed`    | true/false | `false`   | `true` : aucune remise à zéro n'a lieu tant qu'un chunk couvert par la structure est réclamé par un joueur ou une équipe ; elle réessaie 15 secondes plus tard                                                                                                                                                                                                                               |
| `rebuild`        | texte      | `none`    | Quels blocs sont remis en place, comme indiqué ci-dessous                                                                                                                                                                                                                                                                                                                                    |

| Valeur              | Rôle                                                                                                                                              |
| ------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `loot: "none"`      | Les coffres restent intacts                                                                                                                       |
| `loot: "emptied"`   | Seul un coffre sans rien à l'intérieur se remplit ; un coffre qui contient encore des objets les garde                                            |
| `loot: "all"`       | Chaque coffre est vidé puis rempli à nouveau                                                                                                      |
| `rebuild: "none"`   | Aucun bloc n'est remis en place                                                                                                                   |
| `rebuild: "broken"` | Un bloc du modèle n'est remis que là où il y a désormais de l'air ou quelque chose de remplaçable, pour que les constructions des joueurs restent |
| `rebuild: "full"`   | Chaque bloc du modèle est posé à nouveau, par-dessus ce qui se trouve là                                                                          |

Une reconstruction qui conserve les portails et attend la fin des revendications :

```json
{
  "respawn": { "after": 1200, "rebuild": "full", "keepPortals": true, "skipClaimed": true }
}
```

Seuls les coffres qui avaient une table de butin au moment de la construction de la structure se remplissent. Une réinitialisation attend que chaque chunk couvert par la structure soit chargé, et ne charge ni ne génère jamais de chunk ; une structure en terrain non chargé se réinitialise dès qu'un joueur s'en approche de nouveau. Les structures construites avant que le pack ajoute `respawn` ne sont pas suivies. Tout tourne sur le serveur, les joueurs n'ont rien à installer.

## Donjons procéduraux

*génération du monde*

Un donjon est un bâtiment enterré sur plusieurs niveaux, fait de salles, de couloirs et de puits. Le mod le planifie à partir de la graine du monde au lieu de le reproduire depuis des modèles, si bien qu'une même graine donne le même donjon. Chaque chunk n'écrit que sa propre part du donjon, et un chunk ne charge ni ne génère jamais un voisin pour terminer sa part. RDPL ne fournit aucun thème de donjon : un pack doit en fournir au moins un, sans quoi ses donjons ne placent rien. L'apparence, les monstres et le butin d'un donjon viennent tous de son thème.

`<namespace>/dungeons/*.json` pour les donjons, `<namespace>/dungeonthemes/*.json` pour les thèmes

### Fichier de donjon

```json
{
  "name": "Old Crypt",
  "themes": ["mypack:stone_crypt=3", "mypack:mossy_crypt=2", "mypack:sand_tomb"],
  "dimensions": [0],
  "chance": 75,
  "minDistance": 600,
  "minDistanceFromSpawn": 200,
  "noOceans": true,
  "biomeTypes": ["OCEAN", "RIVER"],
  "biomesAreBlacklist": true,
  "locateAs": "Crypt",
  "sizes": [
    { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20], "maxRoomSize": 9 },
    { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] }
  ],
  "surfaceBuffer": 7,
  "levelHeight": [5, 8],
  "roomSize": [5, 15],
  "corridor": { "width": 3, "height": 3 },
  "loops": 25,
  "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" },
  "roomKinds": [
    { "kind": "hall", "weight": 10 },
    { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
      "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" }
  ],
  "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2"], "extra": "few" },
  "boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss" },
  "shafts": ["ladder=2", "spiral=2", "stairs=1"],
  "difficulty": "norm",
  "support": { "depth": 12 },
  "decay": { "base": 20, "perDepth": 25 },
  "levelRules": [
    { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "lootBonus": 1 }
  ],
  "respawn": { "after": 3600, "playerDistance": 64, "loot": "emptied", "spawners": true, "rebuild": "broken" },
  "retrogen": true
}
```

| Clé                      | Type                                  | Défaut                           | Ce qu'il fait                                                                                                                                                                                                                                                                           |
| ------------------------ | ------------------------------------- | -------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`               | booléen                               | `false`                          | `true` : le donjon est aussi construit dans les chunks sauvegardés avant son existence, lorsque le réglage `retrogen` est activé. Chaque chunk l'enregistre avec un jeton qui lui est propre, et un chunk revendiqué par une carte de structures est ignoré. Voir [Retrogen](#retrogen) |
| `requires`               | liste de chaînes                      | aucun                            | Identifiants de mods, espaces de noms du pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                                               |
| `name`                   | texte                                 | le nom du fichier                | Nom dans les logs                                                                                                                                                                                                                                                                       |
| `themes`                 | liste de `id` ou `id=poids`           | aucun, obligatoire               | Le réservoir de thèmes. Chaque site en tire un. Un thème que le biome, la dimension ou la hauteur du site refuse est écarté. S'il n'en reste aucun, le site n'a pas de donjon                                                                                                           |
| `dimensions`             | liste d'identifiants ou de noms       | `[0]`, l'Overworld               | Dimensions où le donjon peut se générer, par identifiant ou `namespace:name` d'un fichier de dimension du pack                                                                                                                                                                          |
| `dimensionsAreBlacklist` | true/false                            | `false`                          | `true` : transforme `dimensions` en liste des dimensions à éviter. `false` : `dimensions` est la liste à autoriser                                                                                                                                                                      |
| `chance`                 | 1 à 100                               | `75`                             | Pourcentage de sites qui abritent un donjon, tiré une fois par site à partir de la graine du monde                                                                                                                                                                                      |
| `minDistance`            | 0 à 100000 blocs                      | `600`                            | Distance minimale entre deux sites de ce donjon, ou de son `group`, mesurée sur le plus grand de x et z                                                                                                                                                                                 |
| `group`                  | texte                                 | l'identifiant propre du donjon   | Les donjons d'un même groupe espacent leurs sites selon le plus grand `minDistance` du groupe                                                                                                                                                                                           |
| `minDistanceFromSpawn`   | 0 à 100000 blocs                      | `0`                              | Un site aussi proche du point d'apparition du monde est refusé                                                                                                                                                                                                                          |
| `noOceans`               | true/false                            | `true`                           | `true` : refuse un site dont le biome central est un océan. `false` : un centre océanique est autorisé                                                                                                                                                                                  |
| `biomes`                 | liste d'identifiants de biome         | aucun                            | Filtre de biomes, comme pour les entrées de worldgen                                                                                                                                                                                                                                    |
| `biomeTypes`             | liste de noms de types de biome       | aucun                            | Filtre de biomes par type, comme `OCEAN` ou `RIVER`. Les thèmes ajoutent leurs propres filtres                                                                                                                                                                                          |
| `biomesAreBlacklist`     | true/false                            | `false`                          | `true` : transforme `biomes` et `biomeTypes` en biomes à éviter. `false` : ce sont les biomes à autoriser                                                                                                                                                                               |
| `at`                     | `[x, z]`, ou une liste de ces couples | aucun                            | Fixe un donjon à des coordonnées de blocs exactes. Ignore `chance`, `minDistance` et le filtre de biome, comme `at` fixe une carte de structures                                                                                                                                        |
| `locateAs`               | texte                                 | aucun                            | Enregistre chaque site sous ce nom, pour que `/locate <nom>` le trouve. Fonctionne avant que le chunk soit généré                                                                                                                                                                       |
| `sizes`                  | liste d'objets de taille              | les quatre tailles intégrées     | Le tirage de taille de chaque site. Voir le tableau des tailles                                                                                                                                                                                                                         |
| `shrink`                 | 0 à 100 pour cent                     | `0`                              | Le champ de chaque niveau est inférieur de ce pourcentage à celui du dessus, jusqu'à un plancher de la moitié de l'emprise                                                                                                                                                              |
| `surfaceBuffer`          | 0 à 64 blocs                          | `7`                              | Couverture pleine entre le plafond du niveau supérieur et la surface                                                                                                                                                                                                                    |
| `minY`                   | y de bloc                             | le plancher du monde             | Le plancher le plus bas qu'un niveau peut prendre. Les niveaux qui ne tiennent plus ne sont pas construits                                                                                                                                                                              |
| `levelHeight`            | `[min, max]`, 4 à 64                  | `[5, 8]`                         | Hauteur en blocs d'un niveau, du sol au plafond. La hauteur tirée vaut par niveau. Les salles sont bornées à elle moins 2                                                                                                                                                               |
| `roomSize`               | `[min, max]`, 3 à 64                  | `[5, 15]`                        | Plage de largeur et de profondeur des salles. Un minimum inférieur à la largeur du couloir plus 2 est relevé à cette valeur, et le log le signale                                                                                                                                       |
| `corridor`               | `{ "width", "height" }`               | `{ 3, 3 }`                       | Taille des liaisons entre salles. La largeur va de 1 à 5. La hauteur va de 2 jusqu'au `levelHeight` le plus bas moins 2                                                                                                                                                                 |
| `loops`                  | 0 à 100 pour cent                     | `25`                             | Liaisons supplémentaires entre salles au-delà de l'arbre couvrant, en proportion des paires de voisines possibles                                                                                                                                                                       |
| `rolls`                  | objet élément vers degré              | aucun                            | Degrés des 13 tirages, comme listé ci-dessous. Tiré une fois par donjon. Un tirage omis vaut `none`                                                                                                                                                                                     |
| `roomKinds`              | liste d'objets de type de salle       | un `hall`                        | Les types de salles et leurs poids. Voir Types de salles                                                                                                                                                                                                                                |
| `entrance`               | objet                                 | `{ "types": ["simple"] }`        | Comment le donjon atteint la surface. Voir Entrée, boss et puits                                                                                                                                                                                                                        |
| `boss`                   | objet                                 | aucun                            | La salle du boss. Voir Entrée, boss et puits                                                                                                                                                                                                                                            |
| `shafts`                 | liste de `type` ou `type=weight`      | `ladder`                         | Les types de liaison entre niveaux : `ladder`, `spiral` et `stairs`                                                                                                                                                                                                                     |
| `difficulty`             | nom de préréglage ou objet            | `"norm"`                         | Combien de salles ont des monstres, comment les rangs grimpent et à quelle fréquence les générateurs apparaissent. Voir le tableau des préréglages                                                                                                                                      |
| `support`                | objet, `true` ou `false`              | `{ "depth": 8 }`                 | Jusqu'où une colonne est remplie sous un sol au-dessus de l'air ou d'un liquide. `false` désactive la passe                                                                                                                                                                             |
| `decay`                  | objet                                 | `{ "base": 15, "perDepth": 20 }` | Force des blocs de dégradation : `base` est le départ et `perDepth` s'ajoute avec la profondeur. Chacun va de 0 à 100                                                                                                                                                                   |
| `levelRules`             | liste                                 | aucun                            | Surcharges par profondeur. Voir Règles de profondeur                                                                                                                                                                                                                                    |
| `respawn`                | objet                                 | aucun                            | Le même objet que dans Structures qui réapparaissent. S'applique à tout le donjon                                                                                                                                                                                                       |

L'objet de taille fixe la forme de chaque taille. Les clés d'une taille sont :

```json
{ "sizes": [
  { "name": "small", "weight": 30, "footprint": 80, "levels": [2, 5], "rooms": [10, 20] },
  { "name": "medium", "weight": 25, "footprint": 112, "levels": [4, 7], "rooms": [15, 30] },
  { "name": "large", "weight": 25, "footprint": 144, "levels": [6, 9], "rooms": [20, 40] },
  { "name": "vast", "weight": 20, "footprint": 176, "levels": [8, 11], "rooms": [25, 50] }
] }
```

| Clé           | Type                  | Défaut                          | Ce qu'il fait                                                                                                                                                                                                                                                                                                            |
| ------------- | --------------------- | ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `name`        | texte                 | `size` et sa position           | Nom dans les logs                                                                                                                                                                                                                                                                                                        |
| `weight`      | 1 à 1000000           | `1`                             | La part de la taille dans le tirage de taille                                                                                                                                                                                                                                                                            |
| `footprint`   | 48 à 176 blocs        | `112`                           | Côté du champ carré où reposent les niveaux                                                                                                                                                                                                                                                                              |
| `levels`      | `[min, max]`, 1 à 64  | `[4, 7]`                        | Nombre de niveaux, tiré uniformément                                                                                                                                                                                                                                                                                     |
| `rooms`       | `[min, max]`, 1 à 400 | `[15, 30]`                      | Salles par niveau, tirées uniformément                                                                                                                                                                                                                                                                                   |
| `maxRoomSize` | 3 à 64                | maximum de `roomSize` du donjon | Plus grande largeur ou profondeur d'une salle simple à cette taille. Elle ne peut pas dépasser le maximum de `roomSize` du donjon ; en dessous de son minimum, elle est ignorée. Les salles-modèles et la `size` d'un boss gardent leur propre taille, et un type de salle dont `minSize` est plus grand devient un hall |

Un préréglage de difficulté fixe les valeurs par défaut du volet monstres d'un donjon. Un objet peut nommer un `preset` comme base, puis modifier n'importe laquelle des clés ci-dessous.

```json
{ "difficulty": { "preset": "hard", "spawners": 40, "entranceMobs": false } }
```

| Préréglage ou clé | Générateurs | Promotion | Rang max | Rang de nœud | Rang du boss | Blocs par générateur | Monstres d'entrée |
| ----------------- | ----------- | --------- | -------- | ------------ | ------------ | -------------------- | ----------------- |
| `baby`            | 30          | 0         | 0        | 0            | 0            | 371                  | `false`           |
| `noob`            | 40          | 10        | 1        | 1            | 1            | 248                  | `false`           |
| `norm`            | 50          | 20        | 1        | 1            | 2            | 180                  | `false`           |
| `hard`            | 60          | 30        | 2        | 2            | 3            | 136                  | `true`            |
| `nuts`            | 70          | 50        | 2        | 2            | 4            | 50                   | `true`            |

Chaque clé qu'un objet omet vient de son préréglage, et de `norm` quand il n'en nomme aucun. Les niveaux vont de 0 pour `common` à 4 pour `boss`.

| Clé                | Type              | Défaut               | Ce qu'il fait                                                                                                                                                                                                                     |
| ------------------ | ----------------- | -------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `preset`           | nom de préréglage | `norm`               | Le préréglage que modifient les autres clés                                                                                                                                                                                       |
| `spawners`         | 0 à 100           | depuis le préréglage | Pourcentage de salles qui ont des monstres                                                                                                                                                                                        |
| `promote`          | 0 à 100           | depuis le préréglage | Chance par pas, en pour cent, qu'une salle monte d'un rang de monstre                                                                                                                                                             |
| `maxTier`          | 0 à 4             | depuis le préréglage | Rang le plus haut auquel la promotion élève une salle ordinaire. Aucune salle du niveau le plus profond n'est sous la moitié de celui-ci, arrondie vers le bas, et les niveaux au-dessus montent vers cette valeur au même rythme |
| `nodeTier`         | 0 à 4             | depuis le préréglage | Rang le plus bas des salles où plusieurs chemins se rejoignent                                                                                                                                                                    |
| `bossTier`         | 0 à 4             | depuis le préréglage | Rang le plus haut auquel la promotion élève ces salles de jonction. La salle du boss prend son rang du monstre boss                                                                                                               |
| `blocksPerSpawner` | 1 à 100000        | depuis le préréglage | Densité des générateurs, en blocs de donjon par générateur                                                                                                                                                                        |
| `entranceMobs`     | true ou false     | depuis le préréglage | `true` : la salle d'entrée reçoit des monstres quand son type de salle ne fixe pas de nombre de générateurs. `false` : elle n'en reçoit aucun dans ce cas                                                                         |

Les 13 tirages nomment chacun une caractéristique. Un degré fixe la chance que la caractéristique apparaisse, comme le montre le tableau suivant.

```json
{ "rolls": { "pillars": "some", "liquids": { "none": 5, "few": 30, "some": 50, "plenty": 20 }, "naturals": "few" } }
```

| Tirage        | Ce qu'il pilote                                                                                                                           |
| ------------- | ----------------------------------------------------------------------------------------------------------------------------------------- |
| `outside`     | Une salle peut ouvrir un trou d'effondrement vers la surface                                                                              |
| `liquids`     | Mares dans les fosses et dans certaines salles                                                                                            |
| `subrooms`    | Cloisons qui coupent une salle en deux                                                                                                    |
| `islands`     | Îlots posés dans les fosses                                                                                                               |
| `pillars`     | Piliers dans les salles                                                                                                                   |
| `symmetry`    | Un jumeau miroir d'un pilier ou d'une mare                                                                                                |
| `variability` | Une salle peut prendre une autre variante de bloc de son thème                                                                            |
| `degeneracy`  | La dégradation que subissent les blocs de la salle                                                                                        |
| `complexity`  | Combien de caractéristiques chaque salle essaie d'obtenir                                                                                 |
| `vertical`    | De combien la hauteur des salles varie dans un niveau, et à quelle fréquence une salle s'enfonce d'un ou deux blocs sous le sol du niveau |
| `entrances`   | Puits supplémentaires depuis d'autres salles du niveau supérieur jusqu'à la surface, utilisés quand `entrance.extra` n'est pas défini     |
| `fences`      | Clôtures autour des fosses et des trous d'effondrement                                                                                    |
| `naturals`    | Une salle en boîte simple devient une salle de caverne                                                                                    |

| Degré    | Chance |
| -------- | ------ |
| `none`   | 0      |
| `few`    | 10     |
| `some`   | 30     |
| `plenty` | 50     |
| `heaps`  | 90     |
| `always` | 100    |

Un degré s'écrit aussi comme un objet de poids, tel que `{ "none": 5, "few": 30 }`, qui tire un degré par donjon selon le poids. Un objet ne contenant que des zéros est une erreur et est ignoré.

### Types de salles

Les types de salles fixent ce que contient chaque salle. Un donjon sans `roomKinds` reçoit un seul type `hall` simple.

```json
{ "roomKinds": [
  { "kind": "hall", "weight": 10 },
  { "kind": "library", "weight": 2, "maxPerDungeon": 3, "minSize": [7, 7], "height": [5, 7],
    "decor": ["shelves", "carpet", "cobweb"], "loot": "library", "mobs": "weak" },
  { "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "maxPerLevel": 1 }
] }
```

| Clé                    | Type                                               | Défaut                        | Ce qu'il fait                                                                                                                                                                                      |
| ---------------------- | -------------------------------------------------- | ----------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `kind`                 | texte                                              | obligatoire                   | Le nom dans les logs. `hall` est la salle simple                                                                                                                                                   |
| `weight`               | 1 à 1000000                                        | `1`                           | La part du type dans le tirage de chaque salle                                                                                                                                                     |
| `minLevel`, `maxLevel` | 0 à 64                                             | n'importe quel niveau         | Les niveaux où il peut apparaître, en comptant depuis le haut à 0                                                                                                                                  |
| `maxPerDungeon`        | 0 à 100000                                         | aucun                         | Le plus grand nombre de salles de ce type dans un donjon. Appliqué pendant la planification, donc la limite est exacte                                                                             |
| `maxPerLevel`          | 0 à 100000                                         | aucun                         | Le plus grand nombre de salles de ce type sur un niveau                                                                                                                                            |
| `minSize`              | `[x, z]`                                           | le minimum de taille de salle | L'emprise la plus petite dont le type a besoin. Une salle placée dans un emplacement trop petit revient à `hall`                                                                                   |
| `height`               | `[min, max]`, 3 à 64                               | la hauteur du niveau moins 2  | Hauteur intérieure de la salle                                                                                                                                                                     |
| `shapes`               | liste de `type` ou `type=weight`                   | `box`                         | La forme de la salle : `box`, `pillared`, `ring`, `pit`, `cross` ou `cave`                                                                                                                         |
| `templates`            | liste de `id` ou `id=weight`                       | aucun                         | Modèles de structure pour ce type. Chaque salle du type en tire un. Voir Modèles dans les donjons                                                                                                  |
| `yOffset`              | -64 à 64                                           | `0`                           | De combien au-dessus du sol du niveau se trouve la rangée 0 du modèle                                                                                                                              |
| `turns`                | liste de `none`, `quarter`, `half`, `threequarter` | n'importe lequel              | Les tours qu'un modèle peut prendre, comme dans un imprint                                                                                                                                         |
| `decor`                | liste de noms de décorateurs                       | aucun                         | Les décorateurs du thème à exécuter dans la salle. Voir Décorateurs du thème                                                                                                                       |
| `mobs`                 | texte                                              | `common`                      | Le rang de monstre ou le groupe d'apparition du thème pour les générateurs de la salle                                                                                                             |
| `loot`                 | texte                                              | `basic`                       | L'ensemble de butin du thème pour les coffres de la salle                                                                                                                                          |
| `spawners`             | 0 à 100 pour cent, ou `[min, max]`                 | depuis `difficulty`           | Générateurs par salle. Un nombre est une chance, et une paire est une plage de quantité                                                                                                            |
| `chests`               | 0 à 100 pour cent, ou `[min, max]`                 | depuis `difficulty`           | Coffres par salle, sous les mêmes formes que `spawners`                                                                                                                                            |
| `rolls`                | objet                                              | les tirages du donjon         | Degrés qui ne surchargent que ce type                                                                                                                                                              |
| `decay`                | 0 à 100 pour cent, ou true/false                   | `0`                           | Pourcentage ajouté à la force de dégradation dans les salles de ce type. Sur un type à modèle, `true` laisse la dégradation toucher les blocs propres du modèle, ce qu'elle ne fait pas par défaut |
| `node`                 | true/false                                         | `false`                       | `true` : marque la salle comme nœud, qui reçoit un rang de monstre plus élevé et un coffre supplémentaire. `false` : salle ordinaire                                                               |

### Entrée, boss et puits

```json
{ "entrance": { "types": ["simple=2", "spiral=2", "toproom=3"], "topRoomTemplates": ["mypack:crypt_ruin=2", "mypack:crypt_gate"], "extra": "few" },
"boss": { "templates": ["mypack:boss_hall"], "size": [12, 12], "height": [8, 10], "mob": "boss", "loot": "boss", "count": 2, "decor": ["carpet", "lamps"] },
"shafts": ["ladder=2", "spiral=2", "stairs=1"] }
```

| Clé                         | Type                                                     | Défaut                                     | Ce qu'il fait                                                                                                                                                               |
| --------------------------- | -------------------------------------------------------- | ------------------------------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `entrance.types`            | liste de `simple`, `spiral` ou `toproom`, avec `=weight` | `simple`                                   | Comment le haut du donjon atteint la surface                                                                                                                                |
| `entrance.topRoomTemplates` | liste de `id` ou `id=weight`                             | aucun, un bâtiment procédural ou une ruine | Modèles pour une salle du haut. Utilisés avec `toproom`                                                                                                                     |
| `entrance.extra`            | degré (voir le tableau des tirages)                      | le tirage `entrances`                      | Chance d'un second puits depuis d'autres salles du niveau supérieur jusqu'à la surface                                                                                      |
| `boss.templates`            | liste de `id` ou `id=weight`                             | aucun                                      | Modèles pour la salle du boss                                                                                                                                               |
| `boss.size`                 | `[min, max]`, 3 à 64                                     | aucun                                      | Emprise de la salle du boss                                                                                                                                                 |
| `boss.height`               | `[min, max]`, 3 à 64                                     | aucun                                      | Hauteur intérieure de la salle du boss                                                                                                                                      |
| `boss.mob`                  | nom de rang ou de groupe d'apparition                    | `boss`                                     | Les monstres du générateur de la salle du boss                                                                                                                              |
| `boss.loot`                 | nom d'ensemble de butin                                  | `boss`                                     | L'ensemble de butin du coffre unique de la salle du boss                                                                                                                    |
| `boss.count`                | 1 à 16                                                   | `1`                                        | Générateurs dans la salle du boss                                                                                                                                           |
| `boss.decor`                | liste de noms de décorateurs                             | aucun                                      | Les décorateurs du thème à exécuter dans la salle du boss, comme le fait `decor` dans un type de salle. Non exécutés dans une salle de boss construite à partir d'un modèle |
| `shafts`                    | liste de `type` ou `type=weight`                         | `ladder`                                   | Le type de liaison entre deux niveaux : `ladder`, `spiral` ou `stairs`                                                                                                      |

Un donjon sans `boss` n'a pas de salle de boss : chaque salle du niveau le plus bas est une salle ordinaire.

### Règles de profondeur

Une règle de niveau modifie certaines clés pour les niveaux à partir d'une profondeur donnée et en descendant. `fromDepth` va de 0.0 au niveau le plus haut à 1.0 au niveau le plus bas. La dernière règle située à la profondeur d'un niveau ou au-dessus l'emporte, clé par clé.

```json
{ "levelRules": [
  { "fromDepth": 0.5, "theme": "mypack:deep_crypt", "difficulty": { "spawners": 70 }, "decay": { "base": 35, "perDepth": 25 }, "lootBonus": 1 }
] }
```

| Clé          | Type                            | Défaut             | Ce qu'il fait                                                                                       |
| ------------ | ------------------------------- | ------------------ | --------------------------------------------------------------------------------------------------- |
| `fromDepth`  | 0.0 à 1.0                       | obligatoire        | La profondeur où commence la règle. Une règle sans elle, ou hors de la plage, est écartée           |
| `theme`      | identifiant de thème            | le thème du donjon | Le thème de ces niveaux                                                                             |
| `rolls`      | objet                           | aucun              | Surcharges de degrés pour ces niveaux                                                               |
| `difficulty` | nom de préréglage ou objet      | aucun              | Une difficulté pour ces niveaux                                                                     |
| `decay`      | objet                           | aucun              | Un objet de dégradation pour ces niveaux                                                            |
| `lootBonus`  | nombre                          | aucun              | Ajouté à chaque niveau de coffre de ces niveaux                                                     |
| `roomKinds`  | liste d'objets de type de salle | aucun              | Types de salles pour ces niveaux. Une règle avec cette clé n'ajoute pas le `hall` simple par défaut |

### Thèmes

Un thème est une apparence : les blocs de chaque partie du donjon, les monstres, le butin et les décorateurs. Le fichier de thème est un seul objet.

```json
{
  "name": "Stone Crypt",
  "weight": 1,
  "dimensions": [0],
  "biomeTypes": ["FOREST=3", "PLAINS", "HILLS"],
  "notBiomeTypes": ["SANDY"],
  "biomes": [],
  "notBiomes": ["minecraft:mushroom_island"],
  "minY": 10,
  "maxY": 60,
  "blocks": {
    "walls": [ { "block": "minecraft:stonebrick", "weight": 5 },
               { "block": "minecraft:stonebrick", "meta": 1, "weight": 2 } ],
    "floors": [ { "block": "minecraft:stonebrick" } ],
    "ceilings": [ { "block": "minecraft:stonebrick" } ],
    "pillars": [ { "block": "minecraft:stone_slab" } ],
    "fencing": [ { "block": "minecraft:iron_bars" } ],
    "liquid": [ { "block": "minecraft:water" } ],
    "cave": [ { "block": "minecraft:cobblestone" } ],
    "air": [ { "block": "minecraft:air" } ],
    "support": [ { "block": "minecraft:cobblestone" } ],
    "decay": [ { "block": "minecraft:stonebrick", "meta": 2 }, { "block": "minecraft:cobblestone" },
               { "block": "minecraft:gravel" }, { "block": "minecraft:air" } ]
  },
  "mobs": {
    "common": ["minecraft:zombie=3", "minecraft:skeleton=3"],
    "hard": ["minecraft:cave_spider"],
    "brute": ["minecraft:creeper"],
    "elite": ["minecraft:witch"],
    "boss": ["mypack:crypt_lord"]
  },
  "spawnGroups": [
    { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "chance": 60, "kinds": ["library"] }
  ],
  "loot": {
    "weak": [ { "table": "minecraft:chests/simple_dungeon", "weight": 1, "minLevel": 0, "maxLevel": 2 } ],
    "basic": [ { "table": "minecraft:chests/simple_dungeon", "minLevel": 0, "maxLevel": 6 } ],
    "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "minLevel": 2, "maxLevel": 6 } ],
    "boss": [ { "table": "mypack:chests/crypt_boss" } ],
    "library": [ { "table": "mypack:chests/books" } ]
  },
  "decorators": {
    "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
    "carpet": { "type": "floorPatch", "block": ["minecraft:carpet"], "percent": 60 },
    "cobweb": { "type": "scatter", "block": ["minecraft:web"], "on": "ceiling", "per100": 4 }
  },
  "rolls": { "degeneracy": { "none": 50, "few": 5, "some": 15, "plenty": 50, "heaps": 10 } },
  "difficulty": "norm",
  "lootLevels": 6,
  "lootBonus": 0
}
```

| Clé                                                  | Type                                           | Défaut                | Ce qu'il fait                                                                                                                                                                                                                                                                                                                                        |
| ---------------------------------------------------- | ---------------------------------------------- | --------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`                                           | liste de chaînes                               | aucun                 | Identifiants de mods, espaces de noms du pack ou options `config:` qui doivent être présents, comme dans toute définition                                                                                                                                                                                                                            |
| `name`                                               | texte                                          | le nom du fichier     | Nom dans les logs                                                                                                                                                                                                                                                                                                                                    |
| `weight`                                             | nombre                                         | `1`                   | La part du thème dans le tirage de thèmes d'un donjon                                                                                                                                                                                                                                                                                                |
| `dimensions`, `dimensionsAreBlacklist`               | liste d'identifiants ou de noms, booléen       | toutes les dimensions | Filtre de dimensions, comme pour un donjon, par identifiant ou `namespace:name`                                                                                                                                                                                                                                                                      |
| `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` | listes, les entrées peuvent être `name=weight` | tous les biomes       | Filtre de biomes par nom et par type, et les deux exclusions. Un poids est la part de ce biome, si bien qu'un groupe par biome peut être constitué à partir de plusieurs thèmes                                                                                                                                                                      |
| `minY`, `maxY`                                       | y de bloc                                      | les limites du donjon | La bande dans laquelle doivent se trouver les étages supérieur et inférieur du donjon. Un site qui n'y a aucune place perd le thème                                                                                                                                                                                                                  |
| `blocks`                                             | objet de listes                                | `walls` obligatoire   | Les familles de blocs, comme le montre le tableau suivant. Chaque entrée est un objet de bloc                                                                                                                                                                                                                                                        |
| `mobs`                                               | objet de rang vers liste                       | aucun                 | Les monstres de chaque rang. Voir Rangs de mobs                                                                                                                                                                                                                                                                                                      |
| `spawnGroups`                                        | liste                                          | aucun                 | Groupes nommés de monstres avec une plage de profondeur, les types de salles où ils apparaissent, et une `chance` de 0 à 100 (100 par défaut) qu'un groupe soit seulement pris en compte pour un générateur. Un groupe dont la chance échoue est ignoré, comme celui qui se trouve hors de sa plage de profondeur                                    |
| `loot`                                               | objet d'ensemble vers liste                    | aucun                 | Les entrées de coffre de chaque ensemble de butin. Voir Ensembles de butin                                                                                                                                                                                                                                                                           |
| `lootLevels`                                         | 1 à 12                                         | `6`                   | Le niveau de coffre le plus haut. Le niveau du coffre vient de la profondeur, ramenée à cette valeur, plus `lootBonus`                                                                                                                                                                                                                               |
| `lootBonus`                                          | nombre                                         | `0`                   | Ajouté à chaque niveau de coffre du thème                                                                                                                                                                                                                                                                                                            |
| `swampy`                                             | true/false                                     | `false`               | `true` : le sol de chaque salle ordinaire (pas celles de l'entrée, du boss, de grotte ou de fosse, et pas une salle construite à partir d'un modèle) est le bloc `liquid` du thème, au niveau de la surface de marche. Les marches de porte, les puits et les piliers restent secs. `false` : les sols sont secs                                     |
| `swampPercent`                                       | 1 à 100                                        | `100`                 | S'utilise avec `swampy`. La part du sol qui est liquide. `100` : tout le sol, comme avec `swampy` seul. Moins : des mares rondes séparées d'environ cinq blocs de large et d'un bloc de profondeur, avec du sol sec entre elles, placées selon une graine de la salle. Les marches de porte, les puits et les piliers restent secs dans tous les cas |
| `decorators`                                         | objet de nom vers décorateur                   | aucun                 | Décorateurs que les types de salles, et le `boss` du donjon, peuvent nommer dans `decor`. Voir Décorateurs du thème                                                                                                                                                                                                                                  |
| `rolls`, `difficulty`, `decay`                       | comme dans un donjon                           | aucun                 | Valeurs par défaut du thème. La valeur propre du donjon l'emporte, puis les règles de profondeur                                                                                                                                                                                                                                                     |
| `append`                                             | texte ou liste d'identifiants de thème         | aucun                 | Fait de ce fichier un ajout à ces thèmes. Voir Ajouts de thème                                                                                                                                                                                                                                                                                       |

Un objet de bloc prend `block`, l'identifiant du bloc, et facultativement `meta`, qui vaut 0 par défaut, `weight`, qui vaut 1 par défaut et au moins 1, et `properties`, une table de noms d'états de bloc vers des valeurs. Chaque donjon choisit un bloc par famille, et le tirage `variability` permet à une salle d'en choisir un autre.

Une entrée de famille peut aussi s'écrire sous forme de texte, `id`, `id:meta`, `id=poids` ou `id:meta=poids`, et le `block` d'un objet peut porter la méta en suffixe, `minecraft:wool:14`. Un bloc qu'aucun enregistrement ne reconnaît, comme celui d'un mod non installé, est écarté avec une ligne dans le journal, et la famille retombe sur la suivante, comme le montre le tableau suivant.

Les familles de blocs et leurs replis :

| Famille    | Sert à                                                                    | Si le thème l'omet                       |
| ---------- | ------------------------------------------------------------------------- | ---------------------------------------- |
| `walls`    | Murs des salles. Obligatoire dans chaque thème                            | aucun, le fichier est ignoré             |
| `floors`   | Sols des salles                                                           | la famille `walls`                       |
| `ceilings` | Plafonds des salles                                                       | la famille `walls`                       |
| `pillars`  | Piliers, et les morceaux de pilier des salles                             | la famille `walls`                       |
| `fencing`  | Clôtures autour des fosses et des trous d'effondrement                    | la famille `walls`                       |
| `liquid`   | Mares                                                                     | eau                                      |
| `cave`     | Salles de caverne                                                         | la famille `walls`                       |
| `air`      | Espace libre dans les salles et les couloirs                              | air                                      |
| `support`  | Colonnes sous un sol au-dessus de l'air ou d'un liquide, et sous l'entrée | la famille `floors`                      |
| `stairs`   | Puits d'escalier                                                          | escaliers en pierre taillée              |
| `slabs`    | Puits en spirale et en escalier, où les escaliers ont besoin d'une dalle  | une dalle lisse en pierre taillée        |
| `decay`    | Les blocs usés, du plus léger au pire                                     | aucun, donc la dégradation ne place rien |

```json
{ "blocks": {
  "walls": [ { "block": "minecraft:stonebrick", "weight": 5 }, { "block": "minecraft:stonebrick", "meta": 1, "weight": 2 } ],
  "decay": [ { "block": "minecraft:stonebrick", "meta": 2 }, { "block": "minecraft:cobblestone" }, { "block": "minecraft:air" } ]
} }
```

#### Rangs de mobs

Les rangs de monstres se suivent dans cet ordre, de 0 à 4 : `common`, `hard`, `brute`, `elite` et `boss`. Un rang sans monstres retombe sur le rang inférieur qui en a. S'il n'en reste aucun, le générateur n'est pas placé. Le `mobs` d'un type de salle nomme un rang ou un groupe d'apparition, et `difficulty` fixe la hauteur à laquelle les rangs grimpent dans les salles.

```json
{ "mobs": { "common": ["minecraft:zombie=3", "minecraft:skeleton=3"], "hard": ["minecraft:cave_spider"] } }
```

Une entrée de monstre est un identifiant d'entité, avec un `=weight` facultatif et un suffixe `{nbt}` facultatif écrit après l'identifiant. Un identifiant qu'aucun mod n'enregistre est écarté du tirage.

```json
{ "spawnGroups": [ { "name": "weak", "mobs": ["minecraft:silverfish"], "weight": 2, "minDepth": 0.0, "maxDepth": 0.4, "tier": "common", "kinds": ["library"] } ] }
```

| Clé                    | Type                             | Défaut           | Ce qu'il fait                                                                                     |
| ---------------------- | -------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------- |
| `name`                 | texte                            | obligatoire      | Le nom qu'utilise le `mobs` d'un type de salle pour choisir ce groupe                             |
| `mobs`                 | liste d'identifiants d'entité    | aucun            | Les monstres du groupe, comme dans un rang                                                        |
| `weight`               | nombre, au moins 1               | `1`              | La part du groupe dans le tirage                                                                  |
| `minDepth`, `maxDepth` | 0.0 à 1.0                        | `0.0`, `1.0`     | La plage de profondeur où apparaît le groupe. Les deux sont inversés s'ils sont écrits à l'envers |
| `kinds`                | liste de noms de types de salles | n'importe lequel | Les types de salles où le groupe peut apparaître                                                  |
| `tier`                 | l'un des cinq noms de rang       | aucun            | Un rang auquel appartiennent les monstres du groupe. Un rang inconnu est écarté                   |

#### Ensembles de butin

Chaque ensemble de butin est une liste d'entrées. Un coffre tire ses entrées dans l'ensemble que nomme sa salle, qui est `basic` par défaut pour une salle et `boss` pour la salle du boss. Les ensembles `weak`, `basic`, `treasure` et `boss` sont intégrés, et un pack peut en ajouter d'autres.

```json
{ "loot": { "treasure": [ { "table": "minecraft:chests/stronghold_corridor", "weight": 2, "minLevel": 2, "maxLevel": 6 } ] } }
```

| Clé        | Type                          | Défaut                | Ce qu'il fait                                                                                   |
| ---------- | ----------------------------- | --------------------- | ----------------------------------------------------------------------------------------------- |
| `table`    | identifiant de table de butin | obligatoire           | La table de butin, vanilla ou du pack, que tire le coffre                                       |
| `weight`   | nombre, au moins 1            | `1`                   | La part de l'entrée parmi celles qu'autorise le niveau du coffre                                |
| `minLevel` | 0 ou plus                     | `0`                   | Le plus bas niveau de coffre où l'entrée est utilisée                                           |
| `maxLevel` | nombre                        | n'importe quel niveau | Le plus haut niveau de coffre où l'entrée est utilisée. Ne doit pas être inférieur à `minLevel` |

#### Décorateurs du thème

Un décorateur est un objet avec un `type`, un `block` (un identifiant, ou une liste d'identifiants) et les nombres que son type lit. Un type de salle exécute les décorateurs nommés dans `decor`.

```json
{ "decorators": {
  "shelves": { "type": "wallLine", "block": ["minecraft:bookshelf"], "height": 3, "gap": 4 },
  "lamps": { "type": "torchLine", "block": ["minecraft:torch"], "gap": 6, "height": 2 },
  "carpet": { "type": "floorPatch", "block": ["minecraft:carpet@14", "minecraft:carpet@11", "minecraft:carpet@5"], "percent": 100, "pick": "room" },
  "gallery": { "type": "painting", "art": ["minecraft:pool", "minecraft:sea", "minecraft:sunset"], "gap": 5 },
  "loot": { "type": "fill", "loot": "treasure", "per100": 3 }
} }
```

| Clé    | Valeur           | Défaut | Ce qu'il fait                                                                                                                                                                                                                                                                               |
| ------ | ---------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pick` | `cell` ou `room` | `cell` | Comment est utilisée une liste `block` à plusieurs entrées. `cell` : chaque bloc posé choisit sa propre entrée, donc elles se mélangent. `room` : chaque salle choisit une entrée, et tous les blocs de ce décorateur dans la salle l'utilisent, par exemple une couleur de tapis par salle |

| Type         | Nombres lus (défaut)             | Ce qu'il place                                                                                                                                                                                                                                                                                                                                         |
| ------------ | -------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `wallLine`   | `height` (1), `gap` (1)          | Séries de quatre blocs le long des murs, chacune haute de `height`, avec `gap` blocs entre les séries                                                                                                                                                                                                                                                  |
| `floorPatch` | `percent` (10)                   | Blocs au sol, selon ce pourcentage des cellules du sol                                                                                                                                                                                                                                                                                                 |
| `scatter`    | `per100` (3), `on` (floor)       | Blocs au hasard sur le sol, le plafond ou les murs, avec `per100` de chance sur 100 par cellule                                                                                                                                                                                                                                                        |
| `pillarsRow` | `height` (3), `gap` (2)          | Une rangée de piliers au milieu de la salle, hauts de `height`, espacés de `gap`                                                                                                                                                                                                                                                                       |
| `bannerLine` | `gap` (4), `height` (2)          | Blocs suspendus aux murs tous les `gap` blocs, à `height` au-dessus du sol                                                                                                                                                                                                                                                                             |
| `torchLine`  | `gap` (4), `height` (2)          | Torches suspendues aux murs de la même façon qu'une ligne de bannières                                                                                                                                                                                                                                                                                 |
| `painting`   | `gap` (4), `height` (2), `art`   | Tableaux suspendus aux murs tous les `gap` blocs, à `height` au-dessus du sol. Aucun `block` n'est nécessaire. `art` est l'id d'un tableau ou une liste d'ids, et chaque emplacement en prend un qui tient sur le mur. Sans `art`, tous les tableaux qu'un joueur peut poser sont utilisés. Avec `pick` à `room`, chaque salle utilise un seul tableau |
| `fill`       | `per100` (3), `loot` obligatoire | Coffres sur les cellules de mur, avec `per100` de chance sur 100 par cellule, remplis depuis l'ensemble de butin nommé                                                                                                                                                                                                                                 |

Un `fill` sans `loot` est écarté, et un `on` de `scatter` qui n'est ni `floor`, ni `ceiling`, ni `wall` est supprimé, si bien que la dispersion tombe sur le sol.

### Ajouts de thème

Un ajout complète un ou plusieurs thèmes sans les remplacer. Son fichier a une clé `append`, et les clés qu'il écrit sont fusionnées dans chaque thème nommé.

```json
{
  "append": ["mypack:stone_crypt", "mypack:mossy_crypt"],
  "blocks": {
    "walls": [ { "block": "minecraft:stonebrick", "meta": 1, "weight": 4 } ],
    "remove:decay": [ { "block": "minecraft:air" } ]
  },
  "mobs": { "boss": ["mypack:crypt_lord_2"] },
  "lootBonus": 1
}
```

- Les ajouts sont appliqués après le chargement de tous les thèmes de base de tous les packs, dans l'ordre de leurs clés de ressource, si bien que le résultat ne dépend pas de l'ordre des fichiers.
- Dans un ajout, les clés de liste s'étendent : familles de `blocks`, rangs de `mobs`, ensembles de `loot`, `decorators`, `biomes`, `biomeTypes`, `notBiomes`, `notBiomeTypes` et `spawnGroups`.
- Une clé de liste nommée `remove:` suivie de sa clé retire des entrées au lieu d'en ajouter. `"remove:walls"` retire une entrée de murs par son identifiant de bloc, et `"remove:decorators"` retire un décorateur par son nom.
- Les clés scalaires ne remplacent la valeur de base que lorsque l'ajout les écrit : `weight`, `minY`, `maxY`, `lootLevels` et `lootBonus`. Les clés `rolls`, `difficulty` et `decay` remplacent aussi, quand elles sont écrites.
- `name`, `dimensions` et `dimensionsAreBlacklist` restent tels que le thème de base les a.
- Un ajout dont la cible ne nomme aucun thème d'aucun pack est ignoré avec une erreur dans le log. Un ajout qui laisserait un thème sans murs n'est pas appliqué.

### Placer des donjons

Les sites sont choisis à partir de la graine du monde. Un site est refusé quand un filtre échoue, et un site refusé est ignoré plutôt que retenté. Les filtres de biome, de dimension et de hauteur sont ceux du donjon, et un thème ajoute les siens dans les `dimensions` du thème, ses listes de biomes, ainsi que `minY` et `maxY`.

- `dimensions` et `biomes` filtrent les endroits où le donjon peut se générer, comme le font les entrées de worldgen.
- `noOceans` refuse un site dont le biome central est un océan. Sa valeur par défaut est `true`.
- `minDistance` maintient les sites d'un donjon à distance. `group` permet à plusieurs donjons de partager cet espacement, et chacun garde le plus grand `minDistance` du groupe.
- `at` place des copies à des coordonnées exactes et ignore `chance`, `minDistance` et le filtre de biome.
- `locateAs` enregistre chaque site sous un nom pour `/locate`. Il trouve un site même avant que le chunk soit généré.

Un donjon ne réserve que l'emprise de son entrée, si bien que les villages restent à l'écart. Pour savoir comment une structure placée est retrouvée et comment la carte est organisée, voir [Où il peut se générer](#où-il-peut-se-générer) et [Retrouver les structures placées](#retrouver-les-structures-placées).

### Modèles dans les donjons

Un type de salle peut nommer des modèles `.nbt` du dossier `<namespace>/structures/` du pack. Chaque salle de ce type tire un modèle selon son poids. La salle prend la taille du modèle, tournée selon le tour de la salle, et les tours qu'il peut prendre sont listés dans `turns`. La rangée 0 du modèle se place `yOffset` blocs au-dessus du sol du niveau. Pour savoir comment les modèles sont écrits et placés, voir [Placer des modèles](#placer-des-modèles).

```json
{ "kind": "shrine", "weight": 2, "templates": ["mypack:shrine_a=2", "mypack:shrine_b"], "turns": ["none", "half"], "yOffset": 1, "maxPerLevel": 1 }
```

### Donjons qui réapparaissent

Un donjon prend le même objet `respawn` qu'une structure, et la réinitialisation s'applique à tout le donjon. Chaque tranche de chunk du donjon est enregistrée comme sa propre reconstruction, si bien qu'une réinitialisation attend que chaque chunk soit chargé, comme pour toute structure. Voir [Structures qui réapparaissent](#structures-qui-réapparaissent) pour ce que fait chaque clé.

### Notes

- Un donjon s'écrit un chunk à la fois, et aucun chunk ne charge ni ne génère ses voisins pour finir sa part.
- La même graine donne le même donjon, et le thème et la taille d'un site viennent de la graine du monde.
- Une `depth` dans une règle de niveau ou un groupe d'apparition est une fraction, de 0.0 au niveau le plus haut à 1.0 au niveau le plus bas, et non un nombre de blocs.
- Les `biomeTypes` d'un thème sont les noms du dictionnaire de biomes de 1.12.2, en majuscules, comme `OCEAN`, `FOREST` et `PLAINS`.

## Parcelles de village

*générer le monde*

`<namespace>/villages/*.json`

Le chemin du fichier est le nom de la parcelle, que `villagePieces` peut ensuite nommer pour la garder ou l'écarter.

Un fichier ici ajoute une pièce que les villages peuvent construire, en plus de celles de vanilla. Deux sortes, choisies avec `type`.

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin. Une clé marquée pour un seul type n'est lue que par ce type.

```json
{
  "type": "farm",
  "weight": 3,
  "leastCount": 1,
  "mostCount": 4,
  "width": 7,
  "height": 4,
  "depth": 9,
  "crops": ["simplecorn:corn", "minecraft:wheat"],
  "edge": "minecraft:log",
  "soil": "minecraft:farmland",
  "water": true,
  "rowWidth": 2,
  "structure": "mypack:blacksmith_shed",
  "integrity": 100,
  "villagers": 2,
  "villagerEntity": "mypack:jeweller",
  "villagerX": 1,
  "villagerY": 1,
  "villagerZ": 1,
  "profession": "minecraft:farmer",
  "career": 1,
  "ground": "minecraft:dirt",
  "apron": 2,
  "requires": ["mypack"]
}
```

### Chaque parcelle

*parcelles de village*

| Clé          | Utilisé par | Valeur                                        | Défaut           | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------ | ----------- | --------------------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`       | toutes      | `farm` ou `template`                          | `farm`           | Quelle sorte de parcelle                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `weight`     | toutes      | entier                                        | `3`              | Fréquence de choix de cette parcelle par rapport aux autres du pack                                                                                                                                                                                                                                                                                                                                                                                                 |
| `leastCount` | toutes      | entier                                        | `1`              | Minimum par village, avant ajout de la taille du village                                                                                                                                                                                                                                                                                                                                                                                                            |
| `mostCount`  | toutes      | entier                                        | `4`              | Maximum par village, avant ajout de la taille du village                                                                                                                                                                                                                                                                                                                                                                                                            |
| `width`      | toutes      | entier                                        | `7`              | Taille dans le sens du chemin                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `height`     | toutes      | entier                                        | `4`              | Hauteur dégagée au-dessus du sol                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `depth`      | toutes      | entier                                        | `9`              | Taille en s'éloignant du chemin                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `apron`      | toutes      | entier                                        | `2`              | De combien le sol peut différer du niveau de la route sous la parcelle avant qu'elle soit refusée ou glissée le long de sa route : ce nombre de blocs de remblai dessous, ou de déblai dans une hauteur au-dessus, et pas plus que cela entre son coin le plus haut et le plus bas. Une grande parcelle en terrain vallonné en demande davantage. Réglé haut, la parcelle se met en terrasses droit dans une pente, ce qui, au mauvais endroit, dévore une montagne |
| `ground`     | toutes      | nom de bloc                                   | `minecraft:dirt` | Ce qui est tassé dessous sur une pente                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `requires`   | toutes      | liste d'ids de mods ou de namespaces de packs | aucun            | La parcelle est écartée sauf si tous sont présents                                                                                                                                                                                                                                                                                                                                                                                                                  |

Chaque parcelle de pack est proposée aux villages comme une seule entrée, donc `weight` décide laquelle de vos parcelles est choisie quand un village en demande une. La parcelle utilisée par un placement est inscrite dans les données propres du village, de sorte qu'il se reconstruit correctement au chargement.

### Fermes

*parcelles de village*

Une `farm` est le champ de vanilla, décrit plutôt que codé : une parcelle de la taille demandée, bordée d'un bloc, remplie de rangées de terre séparées par des canaux d'eau, plantée d'une culture tirée par bloc dans votre liste.

```json
{
  "type": "farm",
  "weight": 3,
  "width": 7,
  "depth": 9,
  "crops": ["simplecorn:corn"],
  "edge": "minecraft:log",
  "water": true,
  "rowWidth": 2
}
```

| Clé        | Utilisé par | Valeur                 | Défaut               | Rôle                                                                                                   |
| ---------- | ----------- | ---------------------- | -------------------- | ------------------------------------------------------------------------------------------------------ |
| `crops`    | farm        | liste de noms de blocs | blé                  | Plantées une par bloc, à un stade de croissance aléatoire                                              |
| `edge`     | farm        | nom de bloc            | `minecraft:log`      | Le cadre autour de la parcelle                                                                         |
| `soil`     | farm        | nom de bloc            | `minecraft:farmland` | De quoi sont faites les rangées                                                                        |
| `water`    | farm        | booléen                | `true`               | `true` : met un canal d'eau entre les rangées. `false` : aucun canal d'eau n'est mis entre les rangées |
| `rowWidth` | farm        | entier                 | `2`                  | La largeur de chaque rangée de terre                                                                   |

### Construit à partir de modèles

*parcelles de village*

Un `template` place à la place une de vos structures `.nbt`, tournée pour faire face au chemin du village.

```json
{
  "type": "template",
  "weight": 2,
  "width": 9,
  "height": 6,
  "depth": 9,
  "structure": "mypack:blacksmith_shed",
  "lootTable": "mypack:chests/smithy",
  "orderSign": "Mine",
  "orderX": 3,
  "orderY": 1,
  "orderZ": 2
}
```

Un `template` dont la `structure` nomme l'une de vos [cartes de structures](#cartes-de-structures) place le composite entier comme parcelle. La taille de la parcelle vient alors de la carte, son empreinte et ses couches empilées multipliées par la cellule, donc `width`, `height`, `depth` et `integrity` ne sont pas lus. Les couches précédant le `ground` de la carte creusent vers le bas comme sous-sols, et les cellules de palette pondérées sont toujours tirées pour chaque bâtiment, de sorte que deux tours issues de la même carte peuvent différer.

```json
{
  "type": "template",
  "weight": 2,
  "structure": "mypack:castle",
  "villagers": 4
}
```

| Clé              | Utilisé par | Valeur           | Défaut        | Rôle                                                                                                                                                            |
| ---------------- | ----------- | ---------------- | ------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`      | template    | `namespace:name` | aucun         | Le modèle à placer, ou l'une de vos cartes de structures, qui fixe alors la taille de la parcelle                                                               |
| `integrity`      | template    | 1 à 100          | `100`         | Pourcentage des blocs du modèle qui apparaissent                                                                                                                |
| `lootTable`      | template    | `namespace:path` | aucun         | La table de butin dont est rempli chaque coffre du modèle placé à sa première ouverture. Une parcelle qui nomme une carte de structures n'est pas touchée       |
| `respawn`        | template    | objet            | aucun         | Remet la parcelle en place après que les joueurs l'ont vidée. [Structures qui réapparaissent](#structures-qui-réapparaissent)                                   |
| `villagers`      | toutes      | entier           | `0`           | Combien de personnes la parcelle fait apparaître                                                                                                                |
| `villagerEntity` | toutes      | `namespace:name` | un villageois | Qui y habite, par exemple une variante d'entité de votre cru                                                                                                    |
| `villagerX`      | toutes      | entier           | `1`           | Où ils apparaissent, dans la largeur de la parcelle                                                                                                             |
| `villagerY`      | toutes      | entier           | `1`           | Où ils apparaissent, au-dessus du sol                                                                                                                           |
| `villagerZ`      | toutes      | entier           | `1`           | Où ils apparaissent, en profondeur dans la parcelle                                                                                                             |
| `profession`     | tous        | `namespace:name` | aléatoire     | La profession que prend chaque villageois de la parcelle. Une parcelle qui en nomme une fait apparaître de simples villageois lorsque `villagerEntity` est vide |
| `career`         | tous        | entier           | aléatoire     | Le métier au sein de cette profession, compté à partir de `1`, avec ses premiers échanges. Un nombre au-delà des métiers de la profession prend le dernier      |
| `orderSign`      | template    | texte            | aucun         | Le mot `sign` d'un ordre, sans distinction de casse. La parcelle dresse ce panneau et l'ordre s'ouvre au coffre voisin, aux travailleurs libres seulement       |
| `orderX`         | template    | entier           | `1`           | Où se dresse le panneau, en travers de la parcelle                                                                                                              |
| `orderY`         | template    | entier           | `1`           | Où se dresse le panneau, au-dessus du sol                                                                                                                       |
| `orderZ`         | template    | entier           | `1`           | Où se dresse le panneau, en profondeur dans la parcelle                                                                                                         |

## Cartes de plan des villes

*générer le monde*

Une carte de ville dessine le plan des rues d'un village sur une grille, un caractère par cellule, et le village est aménagé d'après le dessin au lieu de croître. Les rues, les places et les parcelles ressortent sous forme des mêmes pièces qu'un village qui a grandi, de sorte que chaque option de route, pont, ponton, impasse, lampadaire, cul-de-sac et pièce maîtresse de place s'applique sans changement. Le modèle de monde nomme la carte dans `villageLayout`.

`<namespace>/citymaps/*.json`

```json
{
  "name": "Downtown",
  "cell": 48,
  "settings": { "villagePathCenterBlock": "minecraft:concrete:14" },
  "palette": {
    "#": "street",
    "+": "plaza",
    "a": "alley",
    "T": ["mypack:tower_blue=1", "mypack:tower_gray=1"],
    "B": "mypack:block",
    "s": ["mypack:shop_blue=2", "mypack:shop_gray=1"],
    "g": "grow",
    "J": "junction",
    "b": "bulb",
    "E": { "kind": "elevated", "height": 8 },
    "W": { "kind": "street", "settings": { "villagePathExtraWidth": 8, "villagePathSidewalkWidth": 3 } }
  },
  "map": [
    "sss#BBB#sss",
    "sgs#BgB#sgs",
    "###+###+###",
    "BBB#TTT#BBB",
    "BgB#TgT#BgB",
    "###+###+###",
    "sss#BBB#sss"
  ]
}
```

| Réglage    | Type   | Défaut            | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ---------- | ------ | ----------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`     | texte  | le nom du fichier | Comment la carte est appelée dans les journaux                                                                                                                                                                                                                                                                                                                                                                                           |
| `cell`     | nombre | `48`              | Le pas de la grille en blocs, de 8 à 128. Les routes passent au milieu de leurs cellules à la largeur de route du pack et les parcelles sont centrées dans les leurs, donc une cellule doit accueillir la plus large parcelle plus de la place pour donner sur la rue                                                                                                                                                                    |
| `palette`  | objet  | aucun             | Ce que pose chaque caractère, listé ci-dessous                                                                                                                                                                                                                                                                                                                                                                                           |
| `map`      | liste  | aucun             | Les rangées, jusqu'à 64 sur 64 cellules. Une rangée plus courte que la plus large est ouverte au-delà de sa fin                                                                                                                                                                                                                                                                                                                          |
| `settings` | objet  | aucun             | Réglages de village pour cette seule carte, sous les noms qu'utilise un modèle de monde, comme `villagePathCenterBlock`. Ils l'emportent sur ceux du modèle, et les réglages de village propres à un biome l'emportent encore sur eux. Les clés qui décident où commencent les villages, comme `villageCitySpacing`, ne sont lues que dans les réglages de village du pack, si bien que le `settings` d'une carte ne s'y applique jamais |

| Valeur                                                                  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ----------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `"#": "street"`                                                         | Une suite de cellules de rue le long d'une rangée ou d'une colonne devient une seule boîte de route à la largeur de route du pack. Là où une suite en rangée croise une suite en colonne, le carrefour est peint comme n'importe quel autre. Une cellule de rue isolée, sans suite dans aucun des deux axes, est posée comme un court tronçon le long de la rangée                                                                                                                                                                                        |
| `"+": "plaza"`                                                          | Un puits avec son anneau de place. Les suites traversent les cellules de place, donc les rues se rejoignent au puits, et une place sur un croisement dresse son puits, ou sa pièce maîtresse `villageWellStructure`, au milieu du carrefour comme un rond-point. La première place du fichier est le puits propre du village, ce qui fixe la carte à l'endroit où le village se fonde ; une carte sans place est centrée à cet endroit                                                                                                                    |
| `"a": "alley"`                                                          | Une voie étroite. Les bâtiments y donnent, mais elle ne relie rien, la règle des ruelles comme d'habitude                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `"J": "junction"`                                                       | Une cellule de rue posée dans les deux sens, de sorte qu'un croisement s'y dresse même quand le dessin ne la traverse que dans un sens. Le bras qui la traverse mesure une cellule                                                                                                                                                                                                                                                                                                                                                                        |
| `"b": "bulb"`                                                           | Une cellule de rue qui se termine en cul-de-sac. Dès qu'une carte possède une cellule bulb, seuls les bouts de route situés dans des cellules bulb reçoivent un bulbe, et tous ceux qui ont la place en reçoivent un ; une carte sans cellule bulb en garde trois bouts sur quatre                                                                                                                                                                                                                                                                        |
| `"E": { "kind": "elevated", "height": 8 }`                              | Une cellule de rue surélevée sur un tablier de `height` blocs, de 2 à 64, au-dessus du sol le plus haut sous son tronçon de cellules surélevées jointes, avec une rampe d'un bloc par rangée à chaque bout. Un croisement de rues à l'intérieur du tronçon monte avec lui. Un tronçon dont le tablier ou les rampes atteindraient une rangée qu'une voie ferrée ou un puits tient à son propre niveau reste au niveau du sol, avec une ligne dans le journal. N'importe quelle valeur peut s'écrire ainsi sous forme d'objet, `kind` nommant le mot       |
| `"W": { "kind": "street", "settings": { "villagePathExtraWidth": 8 } }` | Une rue posée et pavée avec ses propres clés de route, qui l'emportent sur celles de la carte et du modèle. Sa largeur suit ses propres `villagePathExtraWidth`, `villagePathSidewalkWidth` et ligne, et sa surface, ses lignes et ses trottoirs suivent ses propres clés de blocs, de sorte qu'une avenue ou une venelle se dessine avec un marquage propre. Une suite prend les clés de sa première cellule qui en définit. Aussi large ou étroite soit-elle, une rue dessinée reste une rue : elle n'est jamais prise pour une ruelle ou un cul-de-sac |
| `"T": "mypack:tower"`                                                   | Une cellule de parcelle, posée d'après cette définition de parcelle, centrée dans la cellule et tournée vers la rue la plus proche                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `"T": ["mypack:a=3", "mypack:b=1"]`                                     | Pareil, tiré selon les poids à partir de la graine du monde et de l'emplacement de la cellule, de sorte qu'un même monde pose toujours la même parcelle à cet endroit                                                                                                                                                                                                                                                                                                                                                                                     |
| `"g": "grow"`                                                           | Laissée à la croissance. Avec `villagePlotsLeast` défini, les quartiers qui ont grandi et le remplissage des rues comblent ces cellules et s'étendent vers l'extérieur depuis la carte ; sans lui, la cellule reste ouverte                                                                                                                                                                                                                                                                                                                               |
| `.`                                                                     | Terrain ouvert, rien n'est posé                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |

Chaque carte tire l'une des quatre orientations à partir de la graine du monde et tourne d'un bloc, de sorte qu'un plan se lit de la même façon de tous les côtés. Les routes sont posées en premier, donc une parcelle qui chevaucherait une route ou une autre parcelle est laissée ouverte avec une ligne dans le journal, et un nom de parcelle qu'aucun pack ne fournit laisse sa cellule ouverte de la même façon. La carte ne change pas la façon dont les pièces sont habillées : les clés de route, `villageBlocks`, les lampadaires et le remplacement du puits se lisent tous comme pour un village qui a grandi. Rien ne pousse à partir d'une carte dessinée : aucune ruelle n'est comblée à côté de ses rues, et ses bouts de route reçoivent leurs bulbes, trois sur quatre comme d'habitude ou selon ses cellules bulb, mais sans maisons le long.

## Ville continue

*générer le monde*

Une ville continue n'a pas de bord. Avec `villageCitySpacing` à `1`, chaque quartier du monde est une ville à part entière : une place avec le puits en son centre et des rues qui en partent et rejoignent celles des quartiers voisins. La ville continue de se générer partout où vont les joueurs, sans campagne entre les villes.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "terrainAdaptation": true,
    "villageCitySpacing": 1,
    "villageBlockSizes": ["32=3", "64=1"],
    "villagePlotsMost": 0,
    "villagePlotsBackRow": true
  }
}
```

| Réglage               | Type                   | Défaut  | Rôle                                                                                                                                                                                                                               |
| --------------------- | ---------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `terrainAdaptation`   | booléen                | `false` | `true` : pose les rues de ville propres à RDPL. Une ville continue a besoin de `true`. `false` : RDPL ne pose pas ses propres rues de ville                                                                                        |
| `villageCitySpacing`  | entier, 0 à 256        | `0`     | `1` fait de chaque quartier une ville, et c'est ce qui rend la ville continue. En 1.12.2, seul `1` change quelque chose : `0` et tout autre nombre laissent les villages semés selon `structureSpacing` comme avant                |
| `villageBlockSizes`   | liste de `size=weight` | vide    | Profondeur des îlots entre rues parallèles, tirée une fois par quartier, si bien que la ville mêle grilles fines et grossières                                                                                                     |
| `villagePlotsMost`    | entier, 0 ou plus      | `0`     | Le plus grand nombre de parcelles qu'un quartier accueille. 0 ne fixe aucun plafond                                                                                                                                                |
| `villagePlotsBackRow` | booléen                | `true`  | `true` : place une parcelle derrière chaque parcelle donnant sur une rue, pour que l'intérieur de chaque îlot soit bâti lui aussi. `false` : aucune parcelle n'est placée derrière elles, et l'intérieur de chaque îlot reste vide |

Un quartier est un carré du monde deux fois plus large que la plus grande parcelle, plus une place et une rue de chaque côté, arrondi à 16 blocs et jamais sous 96. Tous les autres réglages de rue, des blocs de chaussée aux lampadaires, ponts, tunnels et égouts, habillent une ville continue comme toute autre ville. `villagePlotsLeast` n'a aucun effet, puisque chaque quartier est déjà une ville entière. Un quartier dont le plan compte deux parcelles et puits ou moins reste vide, comme toute ville aussi petite.

**Comment les rues se rejoignent.** Chaque quartier fonde son puits dans le même chunk du quartier et mène sa croix principale, les deux rues qui se croisent à son puits, jusqu'au bord du quartier. Les rues de la croix de quartiers voisins s'alignent donc en avenues droites qui traversent tout le monde, et se rejoignent à la couture entre deux quartiers sans que l'un regarde l'autre. Rien de ce que pose un quartier ne dépasse son bord : un quartier sort donc pareil, quel que soit le voisin généré en premier, et son puits ne bouge jamais.

**Ce que ça coûte.** Chaque chunk d'une ville continue est bâti, donc un terrain neuf coûte partout ce que coûte le centre d'une grande ville : poser les bâtiments et les éclairer. Un joueur qui vole vite dépasse la génération, et le taux de ticks baisse pendant que de nouveaux quartiers se génèrent. Prégénérer le terrain où les joueurs commencent, avec `pregenOnNewWorld` ou `/rdplserver pregen`, et une distance d'affichage modérée gardent cela en main, mais les TPS restent plus bas que dans un monde ordinaire tant que les joueurs explorent du terrain neuf. La sauvegarde grandit avec le terrain exploré, comme tout terrain bâti. Le jeu ne garde en mémoire que les villages à 96 chunks au plus d'un joueur ou du point d'apparition, range les autres avec le registre des villages de la sauvegarde et en relit un, exactement tel qu'il était, quand le terrain proche est de nouveau généré.

## Retrogen

*générer le monde*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "retrogen": true,
    "adoptExistingChunks": false
  }
}
```

| Réglage               | Type    | Défaut  | Rôle                                                                                                                                                                                                                                                                                           |
| --------------------- | ------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `retrogen`            | booléen | `false` | `true` : rattrape les chunks sauvegardés avant l'existence d'une entrée, pour chaque entrée de worldgen marquée `"retrogen": true`. `false` : les chunks déjà existants sont laissés tels quels                                                                                                |
| `adoptExistingChunks` | booléen | `false` | Ce qui se passe la première fois qu'un ancien chunk est vu : `true`, il est estampillé comme si ce pack l'avait déjà généré et n'est jamais rattrapé ; `false`, il est rattrapé comme n'importe quel autre. Pour remplir un monde existant, mettez `retrogen` à `true` et ce réglage à `false` |

Une entrée avec `"retrogen": true` est générée dans les chunks qui ont été sauvegardés avant son ajout. Chaque chunk enregistre ce qu'il a reçu, donc rien n'est fait deux fois.

Le drapeau de l'entrée marque seulement une entrée comme éligible. Le rattrapage se fait quand le réglage `retrogen` vaut `true`, qu'un pack définit dans son bloc `settings`, et sa valeur par défaut est `false`. En complément, `adoptExistingChunks` décide de ce qui se passe la première fois qu'un ancien chunk est vu : `true`, le chunk est marqué comme si ce pack l'avait déjà généré et n'est jamais rattrapé ; `false`, il est rattrapé comme n'importe quel autre. Activer `retrogen` alors que `adoptExistingChunks` l'est aussi ne fait rien, car chaque ancien chunk est écarté avant de pouvoir être mis en file d'attente. Pour remplir un monde existant, activez `retrogen` et désactivez `adoptExistingChunks` ensemble.

```json
{
  "block": "mypack:ruby_ore",
  "size": 8,
  "attempts": 12,
  "minHeight": 8,
  "maxHeight": 48,
  "retrogen": true,
  "retrogenKey": "ruby_v1"
}
```

Changer `retrogenKey` dans la configuration rend de nouveau chaque chunk éligible, ce qui ajoute les nouveaux filons par-dessus les anciens, donc la densité double. C'est voulu, et c'est pourquoi la clé est manuelle.

Un [donjon](#donjons-procéduraux) participe de la même manière avec `"retrogen": true` dans son fichier, `false` par défaut. Il est construit dans les chunks sauvegardés qui ne l'ont jamais eu, chaque donjon avec un jeton qui lui est propre, et un chunk revendiqué par une carte de structures est laissé tel quel. Un donjon n'intervient que dans un chunk que son emplacement atteint, si bien que la plupart des chunks ne reçoivent rien.

```json
{
  "themes": ["mypack:stone_crypt"],
  "retrogen": true
}
```

Lorsqu'une passe a rattrapé tous les chunks en file, la carte intégrée `rdpl:retrogen_done` s'affiche à tous les joueurs connectés, si un pack définit une carte sous cet identifiant. Voir [Règles intégrées](08-game-modes.md#règles-intégrées).

Le nombre de chunks sauvegardés rattrapés par tick se règle avec `retrogenChunksPerTick`, dans la catégorie de configuration `worldgen`, à `2` par défaut. Une valeur plus haute termine plus vite, mais fait davantage saccader.

## Prégénération

*générer le monde*

Créer le terrain d'un monde à l'avance, pour que personne ne génère de chunks en jouant : pas de lag de chunks, une taille connue sur le disque, et une attente unique au départ au lieu d'une première heure saccadée.

Les 12 premiers chunks autour du point d'apparition sont toujours pris en charge, quoi que dise un pack, parce que le jeu en crée exactement autant lui-même avant que quiconque rejoigne. Laissé à lui-même, ce terrain arrive sans éclairage et est habillé chunk par chunk à mesure que le joueur le parcourt ; adopté, il est terminé en une seule passe et le joueur atterrit sur un terrain déjà fini. `pregenOnNewWorld` fixe jusqu'où aller au-delà, et la commande en lance une à la main.

`/rdplserver pregen <radius>` crée chaque chunk situé à ce nombre de chunks ou moins de l'endroit où elle est lancée. `status` indique où elle en est, `stop` y met fin, et `<radius> relight` ne lance que la passe d'éclairage sur le terrain qui existe déjà, habillant les raccords que la passe n'avait pas pu atteindre et laissant tranquille tout ce qui n'a jamais été créé.

Tant qu'une exécution est en cours, tout le monde est retenu : mis en spectateur, maintenu en place, avec une ligne pulsante au milieu de l'écran, le monde en pause autour de lui. Le mode dans lequel chaque joueur est arrivé est inscrit sur le joueur au moment où il est retenu, de sorte qu'une sauvegarde faite en cours d'exécution, un plantage ou une reconnexion ne laisse jamais personne bloqué en spectateur ; la fin de l'exécution rend exactement le mode qu'elle a pris, ou le `worldGameMode` du pack quand il est défini. La progression est annoncée à chaque dixième du parcours, chaque exécution rééclaire son propre carré à sa fin, et quand tout est terminé les joueurs sont libérés et accueillis. Une exécution qui se termine, et non une qui est arrêtée, exécute aussi la fonction `pregenRuns` du pack et déclenche l'[événement de script](09-control-1.md#événements-de-script) `pregen_done`. La part de chaque dimension déjà créée est sauvegardée dans le monde, donc un monde terminé ne se relance jamais, sauf si l'un des fichiers où vit le terrain d'une dimension disparaît du disque, ce qui est remarqué et fait refaire cette dimension.

Dans un pack, ces clés vont dans le bloc `settings` d'un [modèle de monde](06-the-world-1.md#modèles-de-monde), comme toute autre clé `chunks`. Toutes sont montrées, `pregenBorderLimit` étant la seule absente puisque seule la configuration la contient :

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "pregenOnNewWorld": 63,
    "pregenDimensions": [0, -1],
    "pregenAllDimensions": false,
    "pregenDimensionsWhenEntered": [1],
    "pregenToBorder": false,
    "pregenResume": true,
    "pregenKeepLoaded": 2048,
    "pregenPauseAbove": 2000,
    "pregenMillisPerRound": 200,
    "pregenRunningSays": "Building your world, %d%% done",
    "pregenRelightSays": "Lighting your world, %d%% done",
    "pregenFinishedSays": "Your world is ready",
    "pregenStoppedSays": "World building stopped",
    "pregenSpectatingSays": "Spectating until the world is ready",
    "pregenLogo": "center",
    "pregenBackup": true,
    "pregenBackupSays": "Pack requested world backup",
    "resetSays": "Pack requested map reset",
    "resetSendsTo": "spawn",
    "resetRuns": "",
    "pregenRuns": "rubyworld:after_pregen",
    "resetClearsEntities": true,
    "resetClearsScores": true,
    "resetClearsInventory": true,
    "resetClearsExperience": true,
    "welcomeSays": ["Welcome to Ruby World!", "-1=Welcome to the Nether!"],
    "saysCard": true,
    "saysIcon": "minecraft:compass",
    "saysColor": "1E2630",
    "saysImage": "rubyworld:textures/gui/card.png",
    "saysBackground": true,
    "saysFont": "rubyworld:runes",
    "toasts": ["advancements"]
  }
}
```

### Ce qui est créé

*prégénération*

`config/mct_resourcedatapackloader_mixin.cfg`

```ini
chunks {
    I:pregenBorderLimit=8192
}
```

| Clé                           | Rôle                                                                                                                                                                                                                                                                                                                                                                                                 | Pourquoi la régler                                                                                                                |
| ----------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------- |
| `pregenOnNewWorld`            | Rayon en chunks créé autour du point d'apparition avant que quiconque joue. 12 est le plancher et 0 signifie ce plancher plutôt que rien, puisque le jeu crée de toute façon 12 chunks autour du point d'apparition : l'exécution adopte ce terrain et l'éclaire en une seule passe au lieu de le laisser arriver au compte-gouttes derrière le joueur. Augmentez-le pour aller plus loin que le jeu | Fixe jusqu'où un pack va au-delà du terrain que le jeu crée déjà                                                                  |
| `pregenDimensions`            | Quelles dimensions sont créées, dans l'ordre, chacune autour de son propre point d'apparition, par identifiant ou `namespace:name` d'un fichier de dimension du pack                                                                                                                                                                                                                                 | Ajoutez le Nether, l'End ou vos propres dimensions                                                                                |
| `pregenAllDimensions`         | Chaque dimension enregistrée au lieu d'une liste, l'Overworld en premier                                                                                                                                                                                                                                                                                                                             | Packs comptant de nombreuses dimensions. Les dimensions de chaque mod comptent, donc attention à la taille                        |
| `pregenDimensionsWhenEntered` | Celles-ci sont créées la première fois que quelqu'un y met le pied, en retenant de nouveau tout le monde jusqu'à la fin. Identifiants ou `namespace:name` d'un fichier de dimension du pack                                                                                                                                                                                                          | Dimensions que la plupart des joueurs ne visitent pas ; ceux qui n'y vont jamais ne paient rien                                   |
| `pregenToBorder`              | Remplit chaque dimension jusqu'à sa bordure de monde au lieu d'un rayon                                                                                                                                                                                                                                                                                                                              | Mondes bornés                                                                                                                     |
| `pregenBorderLimit`           | Jusqu'où une bordure peut s'étendre avant que l'exécution soit refusée. Configuration uniquement, jamais une clé de pack                                                                                                                                                                                                                                                                             | Une protection contre une exécution qui s'emballe ; ne l'augmentez qu'en connaissant le temps et l'espace disque qu'elle autorise |

### Comportement d'une partie

*prégénération*

| Clé                    | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                              | Pourquoi la régler                                                                                     |
| ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------ |
| `pregenResume`         | Une exécution arrêtée ou interrompue reprend là où elle s'était arrêtée. La dimension, le centre et le rayon de l'exécution sont inscrits dans la sauvegarde à son démarrage, donc un plantage, une coupure de courant ou une fermeture en cours d'exécution reprennent tous à une dizaine de secondes près de l'endroit où ils se sont arrêtés au chargement suivant. Une exécution arrêtée volontairement, par commande ou par le chien de garde, reste arrêtée | Longues exécutions sur serveur ; les petites exécutions redémarrent à peu de frais sans cela           |
| `pregenKeepLoaded`     | Chunks gardés chargés derrière l'exécution pour que les voisins d'un chunk soient disponibles quand il est habillé et éclairé                                                                                                                                                                                                                                                                                                                                     | Augmentez-le si le rééclairage signale de nombreux chunks laissés pour plus tard ; coûte de la mémoire |
| `pregenPauseAbove`     | L'exécution se repose quand ce nombre de chunks attendent d'être écrits                                                                                                                                                                                                                                                                                                                                                                                           | Baissez-le pour un disque lent                                                                         |
| `pregenMillisPerRound` | Combien de temps chaque tick peut passer à créer du terrain                                                                                                                                                                                                                                                                                                                                                                                                       | Augmentez-le sur un monde vide, baissez-le sur un serveur où des gens jouent                           |

La prégénération a son propre chemin rapide pour l'éclairage, et elle s'efface quand un moteur de lumière comme Alfheim ou Phosphor est installé, laissant ce moteur faire le travail. Dans les deux cas, vous obtenez un terrain terminé et entièrement éclairé.

Lancez-la vous-même avant de publier, au rayon qui sera livré, du début à la fin. Les chunks croissent avec le carré du rayon, 63 dans les deux sens font seize mille chunks, 500 en font plus d'un million, à environ dix kilo-octets chacun, donc le dossier de région de votre monde de test et le temps écoulé sont les chiffres honnêtes à présenter aux joueurs. Ne livrez pas un rayon qui n'a jamais été exécuté.

### Ce que voient les joueurs

*prégénération*

| Clé                                                                                 | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Pourquoi la régler                                                                                                                                       |
| ----------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `pregenRunningSays`, `pregenRelightSays`, `pregenFinishedSays`, `pregenStoppedSays` | Les messages de chat de chaque étape. Les deux premiers peuvent contenir `%d` pour le pourcentage puis, après lui, `%s` pour le nom de la dimension, ou `%1$d` et `%2$s` pour les placer dans n'importe quel ordre, et se terminent toujours par ` - ETA 00:00:00` pour cette passe, ce qui n'est pas un réglage. Terminé et arrêté sont dits une seule fois, quand tout ce qui était demandé est fait, et se terminent par ` - Total time 00:00:00` pour l'ensemble, ce qui n'est pas non plus un réglage           | Reformulez-les dans la voix de votre pack, nommez la dimension quand plusieurs sont créées, ou rendez-les muets                                          |
| `pregenSpectatingSays`                                                              | La ligne de retenue au milieu de l'écran pendant la création du terrain. Laissée à sa valeur par défaut, elle parle la langue de chaque joueur ; vide, elle n'affiche rien                                                                                                                                                                                                                                                                                                                                           | Gardez-la sous environ trente-cinq caractères sinon les petites fenêtres la tronquent                                                                    |
| `pregenLogo`                                                                        | Où se tient le logo à la fin de la prégénération : `left`, `center` ou `right`, au-dessus du texte du milieu de l'écran, affiché quelques secondes puis s'estompant avec le brouillard                                                                                                                                                                                                                                                                                                                               | Il est toujours affiché ; un mot inconnu est lu comme `center`                                                                                           |
| `welcomeSays`                                                                       | Le message d'accueil vert, affiché à chaque connexion et après la prégénération. Une entrée simple est la ligne valable partout ; une entrée `dimension=message` la remplace pour cette dimension et accueille aussi chaque arrivée là-bas, par ex. `"-1=Welcome to the Nether!"`. Un message vide après le `=` rend cette dimension muette ; une liste vide n'affiche rien. Laissé à sa valeur par défaut, il parle la langue de chaque joueur                                                                      | Une ligne simple nomme votre pack ; ajoutez des lignes par dimension pour thématiser chaque monde. Gardez les lignes sous environ trente-cinq caractères |
| `saysCard`                                                                          | Affiche les lignes que ce mod prononce, l'accueil, la progression de la prégénération et les lignes de menace, sous forme de carte dans le coin inférieur droit au lieu du chat. La carte glisse en place, reste huit secondes et s'estompe, et s'affiche aussi par-dessus un écran ouvert                                                                                                                                                                                                                           | Activez-le quand le chat est chargé ou que les lignes doivent se lire comme faisant partie du monde plutôt que comme du bavardage                        |
| `saysIcon`                                                                          | Un objet dessiné sur la carte, par ex. `minecraft:compass`. Vide, n'en dessine aucun                                                                                                                                                                                                                                                                                                                                                                                                                                 | Donnez à la carte l'emblème de votre pack                                                                                                                |
| `saysColor`                                                                         | La couleur de fond de la carte en hexadécimal, par ex. `1E2630`. Vide, utilise un gris ardoise sombre                                                                                                                                                                                                                                                                                                                                                                                                                | Accordez-la à la palette de votre pack                                                                                                                   |
| `saysImage`                                                                         | Un PNG des ressources client du pack, par ex. `rubyworld:textures/gui/card.png`, étiré sur la carte comme arrière-plan et dessiné par-dessus la couleur. Vide, n'en dessine aucun                                                                                                                                                                                                                                                                                                                                    | Donnez à la carte un panneau peint ; gardez l'image large et basse, elle est étirée à ce dont le texte a besoin                                          |
| `saysBackground`                                                                    | Dessine le panneau de la carte, sa bordure et la bande de couleur, ainsi que le fond sombre derrière l'accueil et les notes au milieu de l'écran pendant qu'un joueur est retenu. `false`, il ne reste que le texte, qui garde son ombre, et `saysImage` s'il est défini                                                                                                                                                                                                                                             | Laissez les lignes flotter au-dessus du monde, ou laissez un `saysImage` peint se suffire à lui-même                                                     |
| `saysFont`                                                                          | La police dans laquelle le texte de la carte est dessiné, nommée `namespace:name`, par ex. `rubyworld:runes`. Vide, utilise la police de RDPL, `resourcedatapackloader:rdpl`. Le fichier qu'elle nomme est décrit sous Cartes                                                                                                                                                                                                                                                                                        | Donnez à la carte les lettres propres à votre pack                                                                                                       |
| `toasts`                                                                            | Lesquelles des notifications du jeu, les fenêtres en haut à droite, sont affichées. `true` les affiche toutes et `false` aucune ; une liste n'affiche que les sortes qu'elle nomme : `advancements`, `recipes` pour les recettes débloquées, `tutorial` pour les conseils du tutoriel, `system` pour les avis propres au jeu, et `other` pour toute notification que les autres ne couvrent pas, comme celles d'autres mods. Par défaut, aucune n'est affichée. Le client d'un joueur prend la valeur à sa connexion | Gardez `["advancements"]` quand votre pack guide les joueurs par des progrès et que les autres gênent                                                    |

### Sauvegarde et réinitialisation de la carte

*prégénération*

| Clé                     | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | Pourquoi la régler            |
| ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------- |
| `pregenBackup`          | Copie le monde dans une sauvegarde vierge une fois la prégénération terminée, pendant que les joueurs sont encore retenus. La génération n'est alors payée qu'une fois : une réinitialisation ultérieure, ou un nouveau monde sur le même pack et la même graine, restaure la copie au lieu de générer de nouveau, ce qui est bien plus rapide que de prégénérer deux fois. La copie est gardée en dehors de la sauvegarde, dans `rdpl-pristine/<world>` à côté d'elle, afin que les sauvegardes d'un autre mod ne la balaient pas et qu'elle n'apparaisse pas dans un dossier qu'ils gèrent. Une copie dont les packs ne correspondent plus à ceux chargés est jetée et refaite à partir du monde en cours, de sorte qu'un changement de pack ne réinitialise jamais vers la carte de quelqu'un d'autre | `false`                       |
| `pregenBackupSays`      | La ligne au milieu de l'écran montrée aux joueurs pendant la réalisation de cette copie, suivie du pourcentage. Vide, n'affiche rien et la copie est faite silencieusement                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | `Pack requested world backup` |
| `resetSays`             | La ligne au milieu de l'écran montrée aux joueurs pendant que `/rdplserver reset` ou la fin d'une manche remet la carte en place. Vide, réinitialise silencieusement                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     | `Pack requested map reset`    |
| `resetSendsTo`          | Où les joueurs sont placés par une réinitialisation : `spawn`, une position sous la forme `x,y,z`, ou `dimension:x,y,z` pour les envoyer dans un autre monde, ce qui permet à une réinitialisation de déposer tout le monde dans un hall d'attente plutôt que de les remettre dans l'arène                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | `spawn`                       |
| `resetRuns`             | Une fonction exécutée après qu'une réinitialisation a vidé la carte, nommée `namespace:path`. C'est ce qui reconstruit l'arène, puisqu'un pack qui a fait sa carte à partir d'une fonction peut simplement l'exécuter une seconde fois. Vide, n'exécute rien                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | vide                          |
| `pregenRuns`            | Une fonction exécutée quand une prégénération se termine, nommée `namespace:path`, après l'affichage de la ligne d'arrivée et avant la libération des joueurs. Une exécution arrêtée ne la lance pas. Vide ne lance rien                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | vide                          |
| `resetClearsEntities`   | Supprime toute entité qui n'est pas un joueur. Les monstres, les objets au sol et l'expérience disparaissent tous, ce qui laisse la carte comme au départ                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                | `true`                        |
| `resetClearsScores`     | Remet à zéro chaque objectif que le pack tient, pour qu'un nouveau match parte de zéro. Les équipes elles-mêmes sont conservées                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | `true`                        |
| `resetClearsInventory`  | Vide l'inventaire de chaque joueur, armure et main secondaire comprises, pour qu'une manche commence avec ce que la carte distribue et non avec ce que la précédente a laissé. Le `gives` d'un camp est redistribué juste après                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          | `false`                       |
| `resetClearsGates`      | Oublie les déverrouillages et compteurs de portes de chaque équipe, si bien que les portes d'équipe repartent verrouillées. Les portes conservées pour un seul joueur ou pour tout le monde sont laissées telles quelles                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | `false`                       |
| `resetClearsCards`      | Oublie quelles cartes une fois par monde ont été déclenchées, afin qu'elles puissent se déclencher à nouveau au prochain tour                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | `false`                       |
| `resetClearsData`       | Vide les données que les scripts conservent, celles du monde, de chaque joueur et de chaque équipe, telles que `data()`, `data(player)` et `teamData(name)` les enregistrent                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             | `false`                       |
| `resetClearsClaims`     | Libère chaque chunk revendiqué, chaque ancre et chaque revendication en attente, dans toutes les dimensions                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              | `false`                       |
| `resetClearsOwnership`  | Oublie chaque enregistrement de propriétaire. À utiliser avec `resetClearsClaims`, car les revendications sans propriétaire pointent vers personne                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       | `false`                       |
| `resetClearsEnderChest` | Vide le coffre de l'Ender de chaque joueur. Un joueur absent lors de la réinitialisation voit vidé à sa prochaine connexion celui de l'inventaire, de l'expérience ou du coffre de l'Ender qui est réglé pour être vidé, afin que personne ne garde ce que le dernier tour a laissé                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      | `false`                       |
| `resetClearsExperience` | Remet l'expérience de chaque joueur au niveau zéro                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       | `false`                       |

---

[Sommaire](../../HOWTO.md#français) · [← Précédent](06-the-world-2.md) · [Suivant →](08-game-modes.md)
