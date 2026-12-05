[Sommaire](../../HOWTO.md#français) · [← Précédent](06-the-world-1.md) · [Suivant →](07-generating-the-world.md)

## Régions de grottes

*le monde*

`<namespace>/caveregions/*.json`

Le chemin du fichier est le nom de la région, qu'une entrée de worldgen nomme ensuite dans `caveRegions`. Un nom simple y prend le namespace de cette entrée.

Peint des régions nommées sur le sous-sol, l'équivalent côté pack des biomes de grottes du jeu. Le sous-sol est divisé en cellules arrondies de `caveRegionCells` blocs de large et `caveRegionCellsY` de haut, deux clés `terrain`, et chaque cellule tire au sort une région, ou aucune, selon le poids. Tout ce que fait une région découle de façon déterministe de la graine : les chunks s'accordent donc entre eux sans jamais écrire au-delà d'une frontière.

### Fichiers de région

*régions de grottes*

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin.

```json
{
  "weight": 3,
  "minHeight": -56,
  "maxHeight": 16,
  "waterLevel": 0,
  "skyStone": "minecraft:end_stone",
  "skyIslands": 0.5,
  "skyThickness": 2.0,
  "dimensions": ["minecraft:overworld"],
  "biome": "minecraft:mushroom_fields",
  "floorCover": "minecraft:mycelium",
  "floorChance": 0.8,
  "ceilingCover": "minecraft:brown_mushroom_block",
  "ceilingChance": 0.3,
  "coverReplace": ["minecraft:stone", "mypack:slate"],
  "keepDefaultSpawns": false,
  "spawns": [
    { "entity": "minecraft:mooshroom", "type": "creature", "weight": 12, "min": 2, "max": 4 }
  ],
  "structures": [
    { "structure": "mypack:cave_shrine", "weight": 3 },
    "mypack:cave_well"
  ],
  "structureChance": 0.5,
  "structureLoot": "minecraft:chests/simple_dungeon",
  "ambientSound": "minecraft:block.water.ambient",
  "soundChance": 0.02,
  "particle": "minecraft:dripping_water",
  "particleChance": 0.002,
  "requires": ["mypack"]
}
```

| Clé                 | Valeur                                        | Défaut                                                                                                        | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| ------------------- | --------------------------------------------- | ------------------------------------------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `weight`            | entier                                        | `1`                                                                                                           | Part des cellules que cette région remporte. `0` la désactive                                                                                                                                                                                                                                                                                                                                                                                                            |
| `minHeight`         | entier                                        | le plancher du monde                                                                                          | Bas de la bande dans laquelle la région existe                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `maxHeight`         | entier                                        | `48`                                                                                                          | Haut de cette bande. Une cellule dont le centre est hors de la bande ne choisit jamais la région                                                                                                                                                                                                                                                                                                                                                                         |
| `waterLevel`        | entier                                        | aucun                                                                                                         | Fixe la nappe d'eau à l'intérieur de la région à cette hauteur, à la place des aquifères. Elle reste sous le niveau de la mer et au moins deux blocs au-dessus de la lave profonde                                                                                                                                                                                                                                                                                       |
| `skyStone`          | bloc                                          | aucun                                                                                                         | Le bloc de la terre du ciel à l'intérieur de la région, à la place du `skyStone` du biome et du monde                                                                                                                                                                                                                                                                                                                                                                    |
| `skyIslands`        | -1.0 à 1.0                                    | celui du biome                                                                                                | À quel point la terre du ciel se rassemble en îles à l'intérieur de la région, avant le `skyIslands` du biome et du monde                                                                                                                                                                                                                                                                                                                                                |
| `skyThickness`      | 0.0 à 8.0                                     | celui du biome                                                                                                | À quel point les îles du ciel sont pleines à l'intérieur de la région, avant le `skyThickness` du biome et du monde                                                                                                                                                                                                                                                                                                                                                      |
| `dimensions`        | liste d'ids de dimensions                     | toutes                                                                                                        | Les dimensions où la région apparaît, y compris celles d'un pack. Une région dotée d'un `biome` ne l'affiche que là où les biomes sont placés selon le climat : l'Overworld, le Nether et une dimension de pack qui hérite des biomes de l'Overworld                                                                                                                                                                                                                     |
| `floorCover`        | bloc                                          | aucun                                                                                                         | Remplace le bloc supérieur des sols de grotte à l'intérieur de la région                                                                                                                                                                                                                                                                                                                                                                                                 |
| `floorChance`       | 0.0 à 1.0                                     | `1.0`                                                                                                         | La part du sol qui est recouverte                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `ceilingCover`      | bloc                                          | aucun                                                                                                         | Remplace les blocs de plafond de grotte à l'intérieur de la région                                                                                                                                                                                                                                                                                                                                                                                                       |
| `ceilingChance`     | 0.0 à 1.0                                     | `1.0`                                                                                                         | La part du plafond                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `coverReplace`      | liste de blocs                                | les blocs de base du jeu : pierre, minerais, pierre taillée, grès, terre cuite, pierre de l'End et obsidienne | Ce que les revêtements peuvent remplacer. Un bloc listé ne correspond qu'à lui-même : `minecraft:stone` ne couvre pas aussi l'andésite, le deepslate ou le tuf, listez donc chaque pierre que peut être le sol                                                                                                                                                                                                                                                           |
| `spawns`            | liste                                         | aucun                                                                                                         | Les mobs qui apparaissent dans la région, les mêmes entrées qu'accepte `spawns` d'un biome : `entity`, `type` (monster, creature, ambient ou water), `weight` (`8`), `min` (`1`) et `max` (`4`) pour la taille du groupe. Un endroit qui voit le ciel est laissé au biome, comme le sont les revêtements                                                                                                                                                                 |
| `keepDefaultSpawns` | booléen                                       | `false`                                                                                                       | `true` : conserve la liste d'apparitions propre au biome en plus de celle de la région. `false` : la liste de la région la remplace entièrement à l'intérieur de la région                                                                                                                                                                                                                                                                                               |
| `structures`        | liste                                         | aucun                                                                                                         | Une structure placée une fois par cellule de région, au cœur de la cellule, calée sur un sol de grotte, comme le jeu donne son repère à un biome de grotte. Les entrées sont des modèles `namespace:name`, ou `{ "structure": "...", "weight": 3 }` pour choisir entre plusieurs                                                                                                                                                                                         |
| `structureChance`   | 0.0 à 1.0                                     | `1.0`                                                                                                         | La probabilité que chaque cellule de la région reçoive effectivement sa structure                                                                                                                                                                                                                                                                                                                                                                                        |
| `structureLoot`     | `namespace:path`                              | aucun                                                                                                         | La table de butin dont est rempli chaque coffre d'une structure placée, la première fois qu'il est ouvert                                                                                                                                                                                                                                                                                                                                                                |
| `respawn`           | objet                                         | aucun                                                                                                         | Remet la structure placée en place après que les joueurs l'ont vidée. [Structures qui réapparaissent](07-generating-the-world.md#structures-qui-réapparaissent)                                                                                                                                                                                                                                                                                                          |
| `biome`             | nom de biome                                  | aucun                                                                                                         | Le biome que la région annonce dans son volume, écrit comme un biome 3D. Donne à la région son propre feuillage, ses propres couleurs d'herbe et d'eau, sa musique et ses sons d'ambiance, et permet à vanilla de lire la pondération des apparitions. La surface au-dessus reste intacte, puisque seules les cellules occupées par la région sont écrites. Omis, la région garde le biome qui l'entoure et pose tout de même ses revêtements, structures et apparitions |
| `requires`          | liste d'ids de mods ou de namespaces de packs | aucun                                                                                                         | La région est ignorée à moins que tous soient présents                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `ambientSound`      | nom de son                                    | aucun                                                                                                         | Un son joué de temps à autre à un joueur qui se tient dans la région, comme les biomes du jeu ajoutent leurs propres sons de grotte. Envoyé par le serveur à ce joueur seul                                                                                                                                                                                                                                                                                              |
| `soundChance`       | 0.0 à 1.0                                     | `0.0111`                                                                                                      | La probabilité à chaque tick que `ambientSound` soit joué                                                                                                                                                                                                                                                                                                                                                                                                                |
| `particle`          | nom de particule                              | aucun                                                                                                         | Une particule affichée autour d'un joueur dans la région, l'une des particules du jeu qui n'ont aucun réglage propre, comme `minecraft:dripping_water`, `minecraft:happy_villager` ou `minecraft:underwater`. Un nom de 1.12.2 comme `dripWater` est converti avec son pack. Seul l'air à l'intérieur de la région l'affiche                                                                                                                                             |
| `particleChance`    | 0.0 à 1.0                                     | `0.00625`                                                                                                     | La densité de particules des biomes modernes : environ 667 endroits dans un rayon de 16 blocs par tick, comptés sur chaque pas de 10 ticks, cette part d'entre eux affichant la particule. Le compte est plafonné à 200 endroits par 10 ticks, si bien que les valeurs au-dessus d'environ 0,03 ne changent rien                                                                                                                                                         |

### Cellules

*régions de grottes*

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "caveRegionCells": 128,
    "caveRegionCellsY": 64,
    "caveRegionPlainWeight": 4
  }
}
```

| Réglage                 | Type          | Défaut | Rôle                                                                                                                                                                                                               |
| ----------------------- | ------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `caveRegionCells`       | entier, blocs | `128`  | Largeur d'une cellule de région                                                                                                                                                                                    |
| `caveRegionCellsY`      | entier, blocs | `64`   | Hauteur d'une cellule de région                                                                                                                                                                                    |
| `caveRegionPlainWeight` | entier        | `4`    | Le poids du sous-sol ordinaire, sans région, dans le tirage de chaque cellule. Plus il est élevé, plus il reste de sous-sol sans région : avec une seule région de poids 1, environ une cellule sur cinq la reçoit |

La part du sous-sol qui reste ordinaire est la clé `terrain` `caveRegionPlainWeight`, `4` par défaut : avec une seule région de poids 1, environ une cellule sur cinq reçoit la région. Les revêtements s'appliquent sous un toit : une région qui monte au-dessus du sol n'apparaît donc jamais en surface. Les revêtements fonctionnent dans toutes les grottes, quel que soit le générateur qui les a creusées.

### Éléments d'une région

*régions de grottes*

Les éléments se rattachent par deux clés sur des [entrées de worldgen](07-generating-the-world.md#entrées-de-worldgen) ordinaires. `caveRegions` liste les régions dans lesquelles une entrée peut se générer, vérifiées à la position placée : champignons, cristaux ou tout autre élément n'apparaissent ainsi que dans leur région. `snap` déplace d'abord chaque tentative à la verticale jusqu'à la surface de grotte la plus proche : `floor` pour ce qui se dresse, `ceiling` pour ce qui pend. Une région de type concrétions n'a besoin d'aucune nouvelle forme :

```json
{
  "block": "mypack:stone_spike",
  "attempts": { "min": 4, "max": 8 },
  "minHeight": -60,
  "maxHeight": 40,
  "caveRegions": ["dripstone"],
  "snap": "ceiling",
  "replace": ["minecraft:air"],
  "shape": { "type": "spire", "radius": 1, "height": { "min": 2, "max": 6 }, "taper": "needle", "hanging": true }
}
```

Le `replace` de `minecraft:air` compte : ce sur quoi une forme placée écrit est vérifié par rapport à `replace`, dont le défaut est la pierre, de sorte que tout ce qui est construit dans l'espace ouvert d'une grotte exige que l'air soit listé. La même entrée avec `"snap": "floor"` et sans `hanging` fait pousser les stalagmites correspondantes. Le filtre de région fonctionne avec toutes les formes placées ; `belt` et `field` se placent selon leurs propres règles et l'ignorent.

---

[Sommaire](../../HOWTO.md#français) · [← Précédent](06-the-world-1.md) · [Suivant →](07-generating-the-world.md)
