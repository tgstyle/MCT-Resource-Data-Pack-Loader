[Sommaire](../../HOWTO.md#français) · [← Précédent](02-how-packs-work.md) · [Suivant →](03-blocks-and-items-2.md)

# Blocs et objets

## Blocs

*blocs et objets*

`<namespace>/blocks/*.json`

Le chemin du fichier est le nom de registre du bloc, de sorte que `mypack/blocks/ruby_ore.json` enregistre `mypack:ruby_ore`. Les clés à l'intérieur de `variants` nomment les valeurs de métadonnée de ce seul bloc ; ce ne sont pas des blocs à part entière.

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin. Une clé marquée pour un type n'est lue que par ce type.

```json
{
  "inherits": "mypack:ore_template",
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "mapColor": "red",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "silkHarvest": true,
  "opensWith": "mypack:ruby_key",
  "openSound": "block.chest.open",
  "expDrop": { "min": 3, "max": 7 },
  "creativeTab": "mypack:tab",
  "renderLayer": "solid",
  "opaque": true,
  "fullCube": true,
  "lightOpacity": 255,
  "slipperiness": 0.6,
  "flammability": 0,
  "fireSpread": 0,
  "enchantPower": 0.0,
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
  "modelMeta": 0,
  "itemModel": "state",
  "tint": "biome",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "bounds": [0.0, 0.0, 0.0, 1.0, 1.0, 1.0],
  "collision": [0.0, 0.0, 0.0, 1.0, 0.875, 1.0],
  "speedFactor": 1.0,
  "jumpFactor": 1.0,
  "requires": ["mypack"],
  "particle": "colored",
  "particleColor": "C0304A",
  "smoke": true,
  "leafSapling": "mypack:ruby_sapling",
  "leafSaplingChance": 5,
  "seed": "mypack:ruby_seed",
  "produce": "mypack:ruby_fruit",
  "maxAge": 7,
  "growth": { "stages": 8 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": 12 },
  "needsOxygen": true,
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note.bell", "resonateSound": "minecraft:block.note.chime" },
  "contactDamage": { "amount": 1.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [ { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 } ],
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "meta": 0,
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "oreDict": ["oreRuby"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "meta": 1,
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3,
      "contactDamage": { "amount": 0 }
    }
  }
}
```

### Types

*blocs*

| Type         | Ce que vous obtenez                                                                                                                                                                                                                                                                                               |
| ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`      | Un bloc ordinaire. Utilisé lorsque `type` est absent                                                                                                                                                                                                                                                              |
| `ore`        | Laisse autre chose que lui-même, avec Fortune et Toucher de soie                                                                                                                                                                                                                                                  |
| `falling`    | Tombe comme le sable ou le gravier                                                                                                                                                                                                                                                                                |
| `slab`       | Bas, haut et double, et deux dalles fusionnent en main                                                                                                                                                                                                                                                            |
| `stairs`     | Coins et pentes gérés pour vous                                                                                                                                                                                                                                                                                   |
| `fence`      | Se connecte à ses voisins, et aux barrières d'autres mods                                                                                                                                                                                                                                                         |
| `pane`       | Se connecte comme les vitres                                                                                                                                                                                                                                                                                      |
| `wall`       | Se connecte comme les murets de pierre, avec la forme de poteau                                                                                                                                                                                                                                                   |
| `door`       | Haute de deux blocs, s'ouvre à la main et répond à la redstone. Utilise une seule variante, puisque le reste de la métadonnée porte la charnière, l'orientation et l'état ouvert ou non                                                                                                                           |
| `trapdoor`   | Un battant à charnière sur le haut ou le bas d'un bloc, ouvert à la main ou par la redstone. Une seule variante, la métadonnée porte l'orientation, la moitié et l'état ouvert ou non                                                                                                                             |
| `fence_gate` | Un portillon dans une ligne de barrières, ouvert à la main ou par la redstone, et abaissé là où il rencontre un muret. Une seule variante                                                                                                                                                                         |
| `banner`     | Une bannière sur un poteau ou contre un mur, seize rotations debout, portant votre propre motif. Enregistre un second bloc nommé `<name>_wall` pour la bannière accrochée                                                                                                                                         |
| `ladder`     | Escaladable, posée contre un mur                                                                                                                                                                                                                                                                                  |
| `torch`      | Pose murale et au sol, avec une particule                                                                                                                                                                                                                                                                         |
| `portway`    | S'ajoute à la liste d'étapes de quiconque l'utilise et ouvre un menu pour se rendre à l'une d'elles, d'une dimension à l'autre. Son entité de bloc ne garde qu'un nom                                                                                                                                             |
| `bell`       | Une cloche comme celle des villages à partir de 1.14 : elle sonne lorsqu'on l'utilise sur son côté, par la redstone ou lorsqu'un projectile la frappe, se balance dans son cadre, et fait briller les pillards proches. Une seule variante, la métadonnée porte l'orientation et la façon dont elle est suspendue |
| `log`        | Pivote vers la face contre laquelle vous la placez, et est enregistrée comme `logWood` dans le dictionnaire des minerais pour que l'abattage d'arbres et Blast Plaster la traitent comme un tronc                                                                                                                 |
| `pillar`     | Pivote vers la face contre laquelle vous le placez, comme `log`, mais n'est pas enregistré dans le dictionnaire des minerais, si bien que l'abattage d'arbres et Blast Plaster l'ignorent                                                                                                                         |
| `carpet`     | Une fine couche d'un seizième de bloc de haut, comme le tapis de vanilla. Il ne se pose pas sur de l'air, et se brise en laissant son objet quand le bloc dessous disparaît                                                                                                                                       |
| `leaves`     | Se dégrade, se coupe à la cisaille, se teinte et laisse une pousse, et est enregistré comme `treeLeaves` dans le dictionnaire des minerais                                                                                                                                                                        |
| `sapling`    | Pousse en arbre ou en l'une de vos structures                                                                                                                                                                                                                                                                     |
| `crop`       | Pousse par étapes, laisse une graine et un produit ; avec `tall`, haute de plusieurs blocs                                                                                                                                                                                                                        |
| `flower`     | Une plante d'un bloc dressée sur le sol ; avec `tall`, haute de plusieurs blocs, posée d'un seul coup                                                                                                                                                                                                             |
| `cane`       | Pousse vers le haut en colonne, comme la canne à sucre ou le cactus                                                                                                                                                                                                                                               |
| `vine`       | Grimpe et pend sur les côtés des blocs                                                                                                                                                                                                                                                                            |
| `portal`     | Envoie tout ce qui y entre vers une autre dimension                                                                                                                                                                                                                                                               |
| `container`  | Contient un inventaire qu'un joueur peut ouvrir, de n'importe quelle taille, et peut se remplir à partir d'une table de butin à sa première ouverture. S'affiche comme un bloc ordinaire ou comme un coffre, selon ce que demande le pack                                                                         |

### Clés de fichier

*blocs*

| Clé                          | Requis                                 | Valeur                                                           | Défaut                                                                                                               | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ---------------------------- | -------------------------------------- | ---------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                   | oui, sauf si `compressable` nomme `of` | objet associant nom de variante et variante                      |                                                                                                                      | Une entrée par valeur de métadonnée. La clé nomme cette valeur dans l'état de bloc, le chemin du modèle et la clé de langue. Le nom de registre provient du chemin du fichier lui-même                                                                                                                                                                                                                                                                                                                                        |
| `type`                       | non                                    | l'un des types ci-dessus                                         | `basic`                                                                                                              | La forme que prend le bloc                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `material`                   | non                                    | l'un des [matériaux de bloc](11-reference.md#listes-de-valeurs)  | `rock`; `banner`: `wood`                                                                                             | Comportement au minage, pistons, feu et liquides                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `soundType`                  | non                                    | l'un des [types de son](11-reference.md#listes-de-valeurs)       | `stone` ; `wood` pour un `log`, `plant` pour `leaves` et un `crop`, celui du `modelBlock` pour `stairs` et un `wall` | Pas, destruction et pose                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `mapColor`                   | non                                    | l'une des [couleurs de carte](11-reference.md#listes-de-valeurs) | selon le matériau                                                                                                    | Son apparence sur une carte                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `harvestTool`                | non                                    | `pickaxe`, `axe`, `shovel`                                       | `pickaxe`                                                                                                            | Quel outil le récolte                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `harvestToolLevel`           | non                                    | entier, 0 ou plus                                                | `0`                                                                                                                  | 0 bois, 1 pierre, 2 fer, 3 diamant, et plus haut pour les outils d'un `harvestLevel` de matériau plus élevé                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `silkHarvest`                | non                                    | booléen                                                          | `true`                                                                                                               | `true` : Toucher de soie rend le bloc lui-même. `false` : il ne le rend pas                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `opensWith`                  | non                                    | identifiant d'objet                                              | aucun                                                                                                                | Fait du bloc un coffre verrouillé : le casser laisse le bloc lui-même, et un clic droit avec l'objet nommé en consomme un, joue le son de destruction du bloc, verse la liste `drops` de la variante et retire le bloc. Tout autre clic affiche dans la barre d'action la ligne `tile.<pack>:<block>.<variant>.locked` tirée des fichiers de langue                                                                                                                                                                           |
| `openSound`                  | non                                    | nom de son                                                       | le son de destruction                                                                                                | Ce que joue un coffre verrouillé à l'ouverture à la place de son son de destruction                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `expDrop`                    | non                                    | objet avec `min` et `max`                                        | aucun                                                                                                                | Expérience laissée lorsqu'il est cassé sans Toucher de soie                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `creativeTab`                | non                                    | nom d'onglet                                                     | aucun                                                                                                                | L'onglet où il apparaît                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `renderLayer`                | non                                    | `solid`, `cutout`, `cutout_mipped`, `translucent`                | adapté au type                                                                                                       | Comment il est dessiné. Par défaut, `cutout_mipped` pour `pane` et pour `leaves`, `cutout` pour `sapling`, `flower`, `cane`, `vine`, `ladder`, `torch`, `door`, `trapdoor` et `bell`, `translucent` pour `portal`, sinon `solid` (ou `cutout` si `opaque` vaut false). Cela vaut aussi pour un modèle que vous fournissez vous-même ; une valeur que vous indiquez l'emporte                                                                                                                                                  |
| `opaque`                     | non                                    | booléen                                                          | `true`                                                                                                               | `true` : il bloque entièrement la vue et la lumière. `false` : la vue et la lumière le traversent ; le défaut est `false` pour `sapling`, `flower`, `crop`, `cane` et `vine`                                                                                                                                                                                                                                                                                                                                                  |
| `fullCube`                   | non                                    | booléen                                                          | identique à `opaque`                                                                                                 | `true` : il remplit tout son espace. `false` : il ne le fait pas                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `lightOpacity`               | non                                    | 0 à 255                                                          | `255` si opaque, sinon `0`                                                                                           | Quelle quantité de lumière il absorbe                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `slipperiness`               | non                                    | flottant                                                         | `0.6`                                                                                                                | La glace vaut `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `flammability`               | non                                    | entier                                                           | `0`                                                                                                                  | Avec quelle facilité le feu le consume                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `fireSpread`                 | non                                    | entier                                                           | `0`                                                                                                                  | Avec quelle facilité le feu se propage depuis lui                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `enchantPower`               | non                                    | nombre de 0 à 15                                                 | `0`                                                                                                                  | Puissance que ce bloc ajoute à une table d'enchantement quand il se trouve dans l'anneau autour de la table, comme le font les bibliothèques. Une bibliothèque vaut `1` ; la table ne lit jamais plus de 15 de puissance au total                                                                                                                                                                                                                                                                                             |
| `explosionResistanceDivisor` | non                                    | flottant                                                         | `1.0`                                                                                                                | Divise la `resistance` de chaque variante face aux explosions                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `modelBlock`                 | non                                    | nom de bloc                                                      | `minecraft:stone`                                                                                                    | Bloc dont le modèle est emprunté lorsque le vôtre n'en a pas                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `modelMeta`                  | non                                    | entier                                                           | `0`                                                                                                                  | Quelle variante de ce modèle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `itemModel`                  | non                                    | `state`, `item`                                                  | `state`                                                                                                              | `state` suit l'état de bloc, `item` cherche son propre fichier                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `tint`                       | non                                    | `biome`, `none`, ou une couleur hexadécimale                     | aucun                                                                                                                | Nécessite un `tintindex` dans le modèle pour s'afficher                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `plantTypes`                 | non                                    | liste de [types de plantes](11-reference.md#listes-de-valeurs)   | aucun                                                                                                                | Ce qui peut être planté dessus                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `behavesAs`                  | non                                    | liste de `till`, `path`, `bush`, `animals`                       | aucun                                                                                                                | Comportements vanilla à adopter                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `blocksSpawns`               | non                                    | objet avec `radius`, `mobs`, `entities`                          | aucun                                                                                                                | Les apparitions naturelles de mobs dans un rayon de `radius` autour de ce bloc sont arrêtées. Voir [Boucliers contre les apparitions et la météo](#boucliers-contre-les-apparitions-et-la-météo)                                                                                                                                                                                                                                                                                                                              |
| `blocksWeather`              | non                                    | objet avec `radius`                                              | aucun                                                                                                                | La pluie et la neige s'arrêtent dans les colonnes à moins de `radius` de ce bloc. Voir [Boucliers contre les apparitions et la météo](#boucliers-contre-les-apparitions-et-la-météo)                                                                                                                                                                                                                                                                                                                                          |
| `bounds`                     | non                                    | liste de six nombres, 0 à 1                                      | bloc plein                                                                                                           | La silhouette que vous visez, sous la forme `[x1, y1, z1, x2, y2, z2]`, et la boîte de collision aussi, sauf si `collision` en fixe une autre                                                                                                                                                                                                                                                                                                                                                                                 |
| `collision`                  | non                                    | `false`, ou une liste de six nombres, 0 à 1                      | celui du bloc                                                                                                        | Ce contre quoi les entités butent et sur quoi elles se tiennent, sous la forme `[x1, y1, z1, x2, y2, z2]`. `false` : elles passent au travers. Une boîte ou une valeur non valide est signalée dans le journal et ignorée                                                                                                                                                                                                                                                                                                     |
| `speedFactor`                | non                                    | nombre, 0 ou plus                                                | `1`                                                                                                                  | À chaque tick passé sur le bloc, la vitesse de l'entité est multipliée par cette valeur. En dessous de `1` elle ralentit, au-dessus de `1` elle accélère                                                                                                                                                                                                                                                                                                                                                                      |
| `jumpFactor`                 | non                                    | nombre, 0 ou plus                                                | `1`                                                                                                                  | Multiplie le saut d'un mob ou d'un joueur qui saute depuis le bloc. `0` empêche de sauter. Les slimes et les chevaux montés l'ignorent                                                                                                                                                                                                                                                                                                                                                                                        |
| `requires`                   | non                                    | liste d'ids de mods ou de namespaces de packs                    | aucun                                                                                                                | Le fichier est ignoré sauf si tous sont présents                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `particle`                   | torche uniquement                      | `none`, `flame`, `colored`                                       | `flame`                                                                                                              | La particule au-dessus d'une torche ; pour les particules de n'importe quel bloc, voir `particles`                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `particleColor`              | torch uniquement                       | couleur hexadécimale                                             | `FFFFFF`                                                                                                             | Utilisée lorsque `particle` vaut `colored`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `smoke`                      | torch uniquement                       | booléen                                                          | `true`                                                                                                               | `true` : elle fume. `false` : elle ne fume pas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `contactDamage`              | non                                    | objet                                                            | aucun                                                                                                                | Blesse ce qui se tient sur le bloc. Voir [Dégâts de contact et particules](#dégâts-de-contact-et-particules)                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `particles`                  | non                                    | liste d'objets                                                   | aucun                                                                                                                | Particules que le bloc émet de lui-même, pour tout type. Voir [Dégâts de contact et particules](#dégâts-de-contact-et-particules)                                                                                                                                                                                                                                                                                                                                                                                             |
| `randomTick`                 | non                                    | objet                                                            | aucun                                                                                                                | Le bloc devient un autre bloc lors de son propre tick aléatoire. `becomes` est l'état de bloc qu'il devient (obligatoire), `chance` la probabilité par tick aléatoire (`0` à `1`, défaut `1`) et `sound` un son joué au bloc quand il change (aucun par défaut). Le `randomTickSpeed` du monde doit être supérieur à 0. Vaut pour les blocs simples et les types bâtis dessus, pas pour les plantes, les fluides ni les autres types qui ont leur propre tick. Un bloc avec `spreadsOnto` continue de se répandre comme avant |
| `detector`                   | non                                    | nom, comme `gate_sensor`                                         | aucun                                                                                                                | Fait signaler au bloc les changements de redstone. Il reçoit un état de bloc `powered`, qui s'allume et s'éteint à mesure que la puissance redstone l'atteint puis le quitte, et déclenche un événement `detector_change`. Ne vaut que pour les blocs `basic`, `ore` et `container`, avec 8 variantes au plus (meta 0 à 7). Sinon RDPL journalise une erreur, ignore `detector` et garde les variantes                                                                                                                        |
| `detectorOnPlace`            | non                                    | booléen                                                          | `false`                                                                                                              | Seulement avec `detector`. `true` : poser le bloc déclenche aussi `detector_change`, alimenté ou non. `false` : il ne se déclenche qu'ensuite, lorsque sa puissance change                                                                                                                                                                                                                                                                                                                                                    |
| `leafSapling`                | leaves uniquement                      | nom de bloc                                                      | aucun                                                                                                                | La pousse qu'elles laissent                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `leafSaplingChance`          | leaves uniquement                      | entier                                                           | `5`                                                                                                                  | Probabilité en pourcentage, de 0 à 100, qu'une feuille cassée laisse la pousse. Plus elle est haute, plus elle la laisse souvent, et chaque niveau de Fortune ajoute 2                                                                                                                                                                                                                                                                                                                                                        |
| `seed`                       | crop uniquement                        | nom d'objet                                                      | `minecraft:wheat_seeds`                                                                                              | L'objet qui le plante, et ce que laisse une culture non mûre                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `produce`                    | crop uniquement                        | nom d'objet                                                      | `minecraft:wheat`                                                                                                    | Ce que donne la récolte                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `maxAge`                     | crop uniquement                        | entier                                                           | `7`                                                                                                                  | Combien d'étapes de croissance                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `growth`                     | plants uniquement                      | objet                                                            | aucun                                                                                                                | Voir [Croissance](#croissance)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `tall`                       | crop, flower                           | objet                                                            | aucun                                                                                                                | Haute de plusieurs blocs. Voir [Plantes hautes](#plantes-hautes)                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `sapling`                    | sapling uniquement                     | objet                                                            | aucun                                                                                                                | Voir [Pousses](#pousses)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `needsOxygen`                | crop, flower, sapling, leaves          | booléen                                                          | `true`                                                                                                               | Avec GalaxySpace, `true` : un `crop`, `flower`, `sapling` ou `leaves` se flétrit là où il n'y a pas d'oxygène. `false` : il ne se flétrit pas faute d'oxygène. Voir [Oxygène](#oxygène)                                                                                                                                                                                                                                                                                                                                       |
| `portal`                     | portal uniquement                      | objet                                                            | aucun                                                                                                                | Voir [Portails et passages](06-the-world-2.md#portails-et-passages)                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `container`                  | container uniquement                   | objet                                                            | aucun                                                                                                                | Voir [Conteneurs](#conteneurs)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `portway`                    | portway uniquement                     | objet                                                            | aucun                                                                                                                | Voir [Relais](#relais)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `bell`                       | bell uniquement                        | objet                                                            | aucun                                                                                                                | Voir [Cloches](#cloches)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `tagged`                     | non                                    | `true` ou `false`                                                | `true`                                                                                                               | Pour `log` seulement : `false` laisse le bloc hors du nom `logWood` du dictionnaire des minerais, ce que fait `pillar`                                                                                                                                                                                                                                                                                                                                                                                                        |
| `weight`                     | non                                    | nombre à partir de 0                                             | aucun                                                                                                                | Poids porté de l'objet du bloc, dans l'unité des fichiers de poids. L'emporte sur chaque entrée des fichiers de poids. Voir [Poids des objets](04-crafting-loot-and-trade.md#poids-des-objets)                                                                                                                                                                                                                                                                                                                                |

Un bloc avec `detector` signale les changements de redstone aux scripts, sous forme d'[événement `detector_change`](09-control-1.md#événements-de-script). Son état `powered` est sauvegardé avec le monde, donc un redémarrage ne perd rien. Les deux états s'affichent avec la variante que le fichier d'états de bloc nomme déjà, et le modèle est le même pour chacun, si bien que l'état de bloc n'a pas besoin de variantes `powered`. Un détecteur posé à côté d'une puissance redstone l'enregistre comme alimenté sans déclencher d'événement, sauf si `detectorOnPlace` vaut `true`. Ajouter `detector` à des blocs déjà posés les charge non alimentés, et ils signalent leur changement à leur prochaine mise à jour de voisinage. Retirer `detector` d'un pack alors qu'un détecteur est alimenté charge ce bloc comme une variante de remplacement sans nom, donc coupez d'abord l'alimentation des détecteurs avant de retirer la clé.

### Dégâts de contact et particules

*blocs*

```json
{
  "type": "basic",
  "material": "rock",
  "contactDamage": { "amount": 2.0, "damageType": "hot_floor", "every": 20, "skipsFireImmune": true, "sneakSafe": false },
  "particles": [
    { "type": "flame", "chance": 0.2, "count": 1, "spread": 0.5 },
    { "type": "smoke", "chance": 0.1, "count": 1, "spread": 0.4 }
  ],
  "variants": {
    "ember": { "meta": 0 },
    "cinder": { "meta": 1, "contactDamage": { "amount": 0 }, "particles": [] }
  }
}
```

Tout type de bloc accepte les deux clés, sauf les fluides (utilisez leurs clés `creatures`). `contactDamage` blesse les créatures vivantes qui se tiennent sur le bloc, comme le fait le magma de vanilla : toutes les `every` ticks, chacune subit `amount` de `damageType`. Un joueur qui s'accroupit est blessé aussi, sauf si `sneakSafe` vaut `true`, ce qui est le comportement du magma. Les objets et les autres entités non vivantes ne sont pas blessés. `particles` dessine chaque entrée sur chaque client proche du bloc, quelques fois par seconde : avec le `chance` donné, `count` particules de `type` apparaissent à un endroit au hasard, à moins de `spread` blocs du centre du bloc, au-dessus de sa face supérieure. Le `contactDamage` ou les `particles` propres à une variante remplacent ceux du fichier. Les couches compressées ne copient ni l'un ni l'autre.

| Clé                             | Obligatoire | Valeurs                    | Défaut      | Signification                                                                                                                       |
| ------------------------------- | ----------- | -------------------------- | ----------- | ----------------------------------------------------------------------------------------------------------------------------------- |
| `contactDamage.amount`          | non         | flottant, 0 à 1000         | `1.0`       | Dégâts par coup ; `0` signifie aucun                                                                                                |
| `contactDamage.damageType`      | non         | texte                      | `hot_floor` | Source de dégâts : `hot_floor`, `in_fire`, `on_fire`, `lava`, `drown`, `magic`, `wither`, `generic`, ou un nom de votre choix       |
| `contactDamage.every`           | non         | entier en ticks, 1 ou plus | `20`        | Ticks entre deux coups                                                                                                              |
| `contactDamage.skipsFireImmune` | non         | `true` ou `false`          | `true`      | `true` : les créatures immunisées au feu ne sont pas blessées                                                                       |
| `contactDamage.sneakSafe`       | non         | `true` ou `false`          | `false`     | `true` : un joueur qui s'accroupit n'est pas blessé                                                                                 |
| `particles[].type`              | oui         | nom de particule           |             | La particule, selon les noms que la clé `particle` d'un style de cœur accepte ; une particule qui demande des arguments est ignorée |
| `particles[].chance`            | non         | flottant, 0 à 1            | `0.2`       | Probabilité d'un nuage à chaque animation du bloc par le jeu                                                                        |
| `particles[].count`             | non         | entier, 1 à 16             | `1`         | Particules par nuage                                                                                                                |
| `particles[].spread`            | non         | flottant, 0 à 4            | `0.5`       | Distance du centre, et hauteur au-dessus du sommet, à laquelle elles apparaissent                                                   |

### Couches compressées

*blocs*

`compressable` empile des couches sur la variante de plus petite métadonnée d'un fichier de bloc. Cette variante est la couche 0, et chaque fichier ne produit qu'un seul jeu de couches. Les couches 1 à 16 prennent les métadonnées 0 à 15 de `<name>_compressed`, et les couches 17 à 20 prennent des métadonnées de `<name>_compressed_2`. La dureté et la résistance augmentent à chaque couche, chaque couche laisse le bloc lui-même comme butin, et l'outil et le son viennent de la base.

Chaque couche reçoit aussi un nom du dictionnaire des minerais, `compressed<Name><n>x`, et une texture plus sombre que la couche inférieure, avec un cadre qui grandit. Une base qui brûle donne à chaque couche dix fois le temps de combustion de la couche en dessous.

Un bloc `container` ou un bloc avec `detector` ne peut pas servir de base, car les couches sont des blocs simples, sans l'un ni l'autre. RDPL signale une erreur dans le journal et ne crée aucune couche pour lui.

Un fichier sans bloc propre peut compresser un objet à la place, avec `item`. La couche 0 est alors un bloc que RDPL crée : neuf objets permettent de le fabriquer, et il redonne neuf objets en retour. Il prend la métadonnée 0 de `<name>_compressed`, si bien que ce bloc contient les couches 0 à 15 et `<name>_compressed_2` le reste. Sa texture est celle de l'objet lui-même sur un fond de la couleur de l'objet, assombrie. Comme dans Additional Compression, la couche 0 a une dureté de 6 et brûle dix fois plus longtemps qu'un objet, et les noms du dictionnaire des minerais commencent à `compressed<Name>1x` pour la couche 0, si bien qu'un fichier nommé d'après l'objet reçoit les mêmes noms qu'Additional Compression.

Pour dessiner les couches vous-même, fournissez un PNG à l'endroit où RDPL en dessinerait un : `assets/<namespace>/textures/blocks/<name>_compressed_<n>.png`, où `<namespace>` est l'espace de noms du fichier et `<n>` le numéro de la couche. RDPL ne dessine que les couches que vos packs ne fournissent pas, vous pouvez donc remplacer une couche ou toutes. Pour garder l'assombrissement et le cadre de RDPL tout en partant d'une autre image, donnez plutôt au fichier une `texture` : chaque couche est alors construite à partir de celle-ci.

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 9 }
}
```

```json
{
  "compressable": { "item": "minecraft:flint", "layers": 3 }
}
```

```json
{
  "type": "basic",
  "variants": {
    "slate": { "meta": 0 }
  },
  "compressable": { "layers": 9 }
}
```

```json
{
  "compressable": { "of": "minecraft:cobblestone", "layers": 3, "weight": "scaled" }
}
```

| Clé       | Requis                              | Valeur                            | Défaut            | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                     |
| --------- | ----------------------------------- | --------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `layers`  | oui, facultatif avec `item`         | 1 à 20                            |                   | Nombre de couches à construire au-dessus de la couche 0. Avec `item`, l'omettre ne donne que le bloc de X. Si on le baisse plus tard, les blocs posés sont conservés ; leurs métadonnées descendent à la couche la plus haute restante                                                                                                                                                                                   |
| `of`      | seulement sans `variants` et `item` | `id` ou `id:meta`, meta 0 à 15    | aucun             | Le bloc à compresser dans un fichier sans `variants` : un bloc d'un autre mod, un bloc vanilla ou un bloc défini par un pack                                                                                                                                                                                                                                                                                             |
| `item`    | seulement sans `variants` et `of`   | `id` ou `id:meta`, meta 0 à 32766 | aucun             | L'objet à compresser dans un fichier sans `variants` : un objet d'un autre mod ou un objet vanilla. La couche 0, le bloc de X, est un bloc simple que RDPL crée à partir de neuf de ces objets ; il sert de base aux couches compressées, comme le pavé pour `of`, et il n'est pas compté dans `layers`                                                                                                                  |
| `texture` | non                                 | chemin de texture                 | modèle de la base | La texture de base dont les couches sont construites, à la place de celle que RDPL lit dans le modèle de la base ou de l'objet. Nécessaire pour un `item` avec une meta autre que 0                                                                                                                                                                                                                                      |
| `recipes` | non                                 | booléen                           | `true`            | `true` ajoute les recettes `<name>_compress_<n>` et `<name>_decompress_<n>` : neuf de la couche n-1 en grille 3x3 vers une de la couche n, et une vers neuf. Pour un `item`, `_compress_0` et `_decompress_0` transforment neuf objets en couche 0 et inversement. `false` n'en ajoute aucune des deux séries                                                                                                            |
| `weight`  | non                                 | `none` ou `scaled`                | `none`            | `scaled` donne à chaque couche le poids de la base multiplié par neuf pour chaque niveau de compression, soit le poids des neuf objets qu'elle représente, puis neuf fois cela pour la couche suivante. Le poids de base est celui que le [système de poids](04-crafting-loot-and-trade.md#poids-des-objets) donne au bloc ou à l'objet de base, poids par défaut compris. `none` laisse les couches au poids par défaut |

### Clés de variantes

*blocs*

| Clé             | Requis | Valeur                                     | Défaut                  | Rôle                                                                                                                                         |
| --------------- | ------ | ------------------------------------------ | ----------------------- | -------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`          | oui    | 0 à 15                                     |                         | La valeur de métadonnée que revendique cette variante                                                                                        |
| `hardness`      | non    | flottant                                   | `1.0`                   | Le temps qu'il faut pour le casser. L'obsidienne vaut `50`, `-1` est incassable                                                              |
| `resistance`    | non    | flottant                                   | `5.0`                   | Résistance aux explosions                                                                                                                    |
| `light`         | non    | 0 à 15                                     | `0`                     | Lumière émise                                                                                                                                |
| `harvestLevel`  | non    | entier, 0 ou plus                          | `0`                     | Remplace le niveau d'outil pour cette variante. Au-delà de 3, seul un outil dont le `harvestLevel` de matériau est aussi élevé peut le miner |
| `rarity`        | non    | `common`, `uncommon`, `rare`, `epic`       | `common`                | Couleur du nom dans l'infobulle                                                                                                              |
| `maxSize`       | non    | 1 à 64                                     | `64`                    | Taille de pile                                                                                                                               |
| `oreDict`       | non    | liste de noms du dictionnaire des minerais | aucun                   | Noms du dictionnaire des minerais sous lesquels cette variante est enregistrée                                                               |
| `drops`         | non    | liste de butins                            | laisse le bloc lui-même | Ce que donne sa destruction                                                                                                                  |
| `contactDamage` | non    | objet                                      | celui du fichier        | Remplace le `contactDamage` du fichier pour cette variante ; `{ "amount": 0 }` le désactive                                                  |
| `particles`     | non    | liste d'objets                             | celui du fichier        | Remplace les `particles` du fichier pour cette variante ; `[]` les désactive                                                                 |
| `container`     | non    | objet avec `rows` et `columns`             | celui du fichier        | Sur un bloc conteneur, la taille propre à cette variante. Voir [Conteneurs](#conteneurs)                                                     |

**La métadonnée est permanente.** Le nombre qu'une variante revendique est écrit dans chaque monde sauvegardé qui la contient. Renuméroter ou réordonner les variantes plus tard transforme les blocs placés en autre chose. Ajoutez les nouvelles variantes à la fin et ne réutilisez jamais un numéro.

Un bloc `basic` peut contenir seize variantes ; un `slab` huit ; `log` et `leaves` quatre, parce que les indicateurs d'axe et de dégradation ont besoin de bits à eux ; les types à état unique en contiennent une.

### Butins

*blocs*

```json
{
  "drops": [
    { "block": "mypack:ruby", "meta": 0, "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
    { "block": "minecraft:coal", "amount": 1, "chance": 25 },
    { "block": "minecraft:diamond", "weight": 1 },
    { "block": "minecraft:emerald", "weight": 4 },
    { "entity": "minecraft:silverfish", "amount": { "min": 1, "max": 2 }, "chance": 15 }
  ]
}
```

| Clé           | Requis        | Valeur                 | Défaut                                        | Rôle                                                                                                                                                                                                                                                                                                                                            |
| ------------- | ------------- | ---------------------- | --------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | l'un des deux | nom de bloc ou d'objet |                                               | Ce qui est laissé                                                                                                                                                                                                                                                                                                                               |
| `entity`      | l'un des deux | nom d'entité           |                                               | Une entité libérée à la destruction du bloc, à la place d'un objet                                                                                                                                                                                                                                                                              |
| `meta`        | non           | entier                 | `0`                                           | Quelle variante de celui-ci                                                                                                                                                                                                                                                                                                                     |
| `amount`      | non           | entier ou intervalle   | `1`                                           | Combien                                                                                                                                                                                                                                                                                                                                         |
| `chance`      | non           | 0 à 100                | `100`, ou `0` quand `guaranteed` vaut `false` | La fréquence à laquelle le butin se produit                                                                                                                                                                                                                                                                                                     |
| `weight`      | non           | entier                 | `0`                                           | Au-dessus de zéro, l'entrée rejoint une réserve qui donne exactement un butin. Voir ci-dessous                                                                                                                                                                                                                                                  |
| `bonusChance` | non           | liste d'entiers        | aucun                                         | Liste de probabilités en pourcentage, une par niveau de Fortune en commençant sans Fortune. Chacune est la probabilité que le butin sorte une fois de plus, la même quantité encore, tirée avec les mêmes dés que `chance`, si bien qu'il n'ajoute jamais plus d'un en plus. La dernière entrée couvre aussi les niveaux de Fortune plus élevés |
| `guaranteed`  | non           | booléen                | `true`                                        | Raccourci hérité de `chance`. `true` vaut `100`, `false` vaut `0`                                                                                                                                                                                                                                                                               |

Chaque entrée sans `weight` est décidée isolément, de sorte qu'un bloc qui en compte trois peut tout laisser, ou rien. Donnez un `weight` aux entrées et elles cessent d'être indépendantes : elles forment une seule réserve, dont exactement une est choisie à chaque destruction du bloc, avec des probabilités proportionnelles aux poids. Ci-dessus, le diamant et l'émeraude partagent une réserve à un contre quatre, de sorte que l'un des deux sort toujours et que c'est l'émeraude quatre fois sur cinq, tandis que le rubis et le charbon sont décidés séparément et que le poisson d'argent est encore une affaire à part. Les objets et les entités se mettent en réserve séparément, de sorte qu'un objet pondéré et une entité pondérée ne se concurrencent pas.

Une entrée qui nomme une `entity` en libère une là où se tenait le bloc, orientée au hasard, et un mob reçoit son traitement d'apparition habituel selon la difficulté locale, de sorte qu'il arrive avec l'équipement et les effets qu'il aurait eus. `amount` décide combien, `chance` à quelle fréquence, `weight` la place dans la réserve d'entités. Cela se produit à la destruction du bloc, quelle qu'en soit la cause, de sorte qu'une explosion ou un piston les libère tout comme une pioche. `meta`, `bonusChance` et Fortune ne signifient rien pour une entité et sont ignorés.

Un butin qui nomme à la fois un `block` et une `entity` utilise l'entité et le signale dans le journal.

### Croissance

*blocs*

Pour `crop`, `flower`, `cane` et `vine`.

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "drop": "mypack:reed",
    "dropCount": 1,
    "chance": 4,
    "produceCount": { "min": 0, "max": 2 },
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| Clé               | Requis | Valeur                              | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                  |
| ----------------- | ------ | ----------------------------------- | ------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `stages`          | non    | entier                              | `16`    | Étapes de croissance avant la fin                                                                                                                                                                                                                                                                                                                                     |
| `spread`          | non    | entier                              | `0`     | `vine` uniquement. `0` ou `1` désactive la propagation latérale. Au-delà, une liane ne gagne un bloc sur le côté que tant qu'il y a moins de ce nombre de la même liane, elle comprise, à moins de deux blocs sur le côté et un bloc au-dessus ou en dessous ; un nombre plus haut la laisse donc pousser plus dense. Elle ne va jamais plus loin que le bloc suivant |
| `maxHeight`       | non    | entier                              | `3`     | Cane uniquement. La hauteur que la colonne atteint                                                                                                                                                                                                                                                                                                                    |
| `drop`            | non    | nom d'objet                         | aucun   | Ce qu'il laisse lorsqu'il est cassé                                                                                                                                                                                                                                                                                                                                   |
| `dropCount`       | non    | entier                              | `1`     | Combien                                                                                                                                                                                                                                                                                                                                                               |
| `chance`          | non    | entier, 1 ou plus                   | `1`     | Cultures uniquement. Un tick aléatoire ne passe au tirage de croissance propre à vanilla qu'une fois sur ce nombre : il multiplie ce tirage, il ne le remplace pas. `4` fait pousser la culture environ quatre fois moins vite que sans cette clé. Les valeurs inférieures à 1 valent 1. La poudre d'os l'ignore                                                      |
| `produceCount`    | non    | entier, ou `{ "min": 0, "max": 2 }` | `1`     | Culture uniquement. Nombre d'objets de culture que donne une culture arrivée à maturité, tiré à chaque récolte. Un `min` à 0 peut ne rien donner. Les graines ne changent pas. Avec `tall` et `produceFrom: all`, chaque partie mûre fait aussi ce tirage                                                                                                             |
| `needsSky`        | non    | booléen                             | `false` | `true` : ne pousse que là où le ciel est visible. `false` : le ciel n'est pas nécessaire                                                                                                                                                                                                                                                                              |
| `needsWater`      | non    | booléen                             | `false` | `true` : ne pousse qu'à proximité de l'eau. `false` : l'eau n'est pas nécessaire                                                                                                                                                                                                                                                                                      |
| `waterRange`      | non    | entier                              | `1`     | À quelle distance cette eau peut se trouver                                                                                                                                                                                                                                                                                                                           |
| `damage`          | non    | booléen                             | `false` | `true` : blesse tout ce qui la touche. `false` : elle ne blesse pas                                                                                                                                                                                                                                                                                                   |
| `damageAmount`    | non    | flottant, demi-cœurs                | `1.0`   | À quel point il blesse                                                                                                                                                                                                                                                                                                                                                |
| `breaksNeighbors` | non    | booléen                             | `false` | `true` : casse les blocs posés à côté, comme le cactus. `false` : elle ne le fait pas                                                                                                                                                                                                                                                                                 |

### Plantes hautes

*blocs*

Un objet `tall` fait d'une culture ou d'une fleur une plante haute de plusieurs blocs. Une culture grandit en montant à travers ses parties à mesure qu'elle vieillit, et une fleur est posée d'un seul coup, comme une plante double vanilla.

```json
{
  "type": "crop",
  "seed": "mypack:corn_seed",
  "produce": "mypack:corn_cob",
  "maxAge": 7,
  "opaque": false,
  "tall": {
    "parts": 3,
    "rise": [3, 5],
    "produceFrom": "all",
    "regrow": true
  }
}
```

| Clé           | Requis | Valeur                                                                         | Défaut                                        | Ce qu'elle fait                                                                                                                                                                                                                                                                                                                                         |
| ------------- | ------ | ------------------------------------------------------------------------------ | --------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `tall`        | non    | objet                                                                          | aucun                                         | Présent : la plante fait `parts` blocs de haut une fois adulte. Absent : elle fait un bloc                                                                                                                                                                                                                                                              |
| `parts`       | non    | entier de `2` à `4`                                                            | `3`                                           | Hauteur en blocs. Enregistre `<name>_part1` jusqu'à `<name>_part<parts - 1>` à côté de la base. Une valeur hors de la plage est ramenée à ses bornes                                                                                                                                                                                                    |
| `rise`        | non    | liste de `parts - 1` entiers, chacun de `1` à `maxAge`, strictement croissants | `ceil(maxAge * n / parts)` pour la partie `n` | Culture uniquement. L'âge de la base auquel la partie `n` apparaît. Une liste incorrecte est une erreur dans le journal et la valeur par défaut est utilisée                                                                                                                                                                                            |
| `produceFrom` | non    | `base` ou `all`                                                                | `base`                                        | Culture uniquement. `base` : seule la base laisse produit et graines, les parties ne laissent rien. `all` : chaque partie entièrement poussée laisse aussi un produit                                                                                                                                                                                   |
| `regrow`      | non    | booléen                                                                        | `false`                                       | Culture uniquement. `false` : casser une partie détruit toute la plante. `true` : casser la partie `n` au-dessus de la base retire les parties `n` et suivantes et ramène l'âge de la base à `rise[n-1] - 1`, afin qu'elles repoussent. Une coupe ne casse jamais la base, associez-la donc à `produceFrom: all`, sinon la coupe ne donne aucun produit |

`opaque: false` est obligatoire, puisqu'une culture de contenu sans lui se détache toute seule, et les parties lisent le même fichier de bloc. `seed` et `produce` gardent leur sens, et `growth.soil` ainsi que le `soil` de l'objet graine décident toujours sur quoi se tient la base. Les parties n'ont besoin ni de sol ni de lumière.

**Chaque type réagit à `tall` à sa façon.**

| Type                      | Avec `tall`                                                                                                                                                                                                                                                                         |
| ------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `crop`                    | Les parties montent avec l'âge de la base, aux âges de `rise`                                                                                                                                                                                                                       |
| `flower`                  | Toutes les parties sont posées d'un coup, et `rise`, `regrow` et `produceFrom` sont ignorés avec un avertissement dans le journal. La pose demande des blocs libres au-dessus, comme pour une plante double vanilla, sinon elle échoue. L'objet de la base n'est laissé qu'une fois |
| `cane`, `vine`, `sapling` | Non pris en charge : `tall` est ignoré avec un avertissement. Une canne et une liane font déjà pousser une colonne jusqu'à `growth.maxHeight`, et un sapling devient un arbre                                                                                                       |

**Comment pousse une culture.** Seule la base reçoit des ticks et tire du milieu la lumière, le sol et la croissance, comme sans `tall`. Quand son âge change, par un tick ou à la poudre d'os, elle s'arrête sous la première partie dont le bloc au-dessus est occupé, et réessaie aux ticks suivants. Chaque partie est alors posée ou mise à jour avec l'âge de la base dès que celle-ci atteint son âge de `rise`. Une partie perdue à la limite d'un chunk ou par une commande revient au tick suivant de la base. Une base posée par la génération du monde ou par une commande à un âge adulte reçoit ses parties de la même façon.

**Comment elle se casse.** Une partie ne tient que sur la base ou sur la partie en dessous. Casser quoi que ce soit sous une partie la fait tomber, quelle qu'en soit la cause, et chaque partie laisse son butin selon sa propre règle, une fois. Avec `regrow` réglé sur `false`, un joueur qui casse une partie casse aussi la base ; une partie perdue autrement est refaite par la base. Casser en Créatif ne laisse rien. La poudre d'os utilisée sur n'importe quelle partie agit sur la base.

**Boîte et aspect.** Aucune partie n'a de collision. La base garde la boîte de culture de vanilla selon l'âge jusqu'à son premier âge de `rise`, puis c'est un bloc plein, et une partie est un bloc plein rétréci de deux pixels de chaque côté. Choisir le bloc sur une partie donne la graine, ou l'objet de la base sur une fleur. Chaque partie a son propre état de bloc et ses modèles, voir [États de bloc par type](#états-de-bloc-par-type) ; dessinez la tige sur la base et les parties du milieu, et l'épi sur celle du haut.

### Propagation

*blocs*

Pour les blocs `basic` et `ore`. Un bloc qui nomme les blocs sur lesquels il se propage se comporte comme l'herbe qui gagne la terre.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:dirt:1"]
}
```

| Clé           | Requis | Valeur                 | Défaut | Rôle                                                                          |
| ------------- | ------ | ---------------------- | ------ | ----------------------------------------------------------------------------- |
| `spreadsOnto` | non    | liste de noms de blocs | aucun  | Blocs sur lesquels il se propage. Le premier est celui en lequel il redevient |

Le bloc reçoit des ticks aléatoires et suit l'herbe de vanilla. Là où la lumière au-dessus de lui vaut 9 ou plus, il fait quatre essais par tick sur un endroit au hasard, jusqu'à un bloc de chaque côté et de trois blocs en dessous à un au-dessus. L'endroit devient ce bloc s'il s'agit d'un bloc de la liste, si la lumière au-dessus de cet endroit vaut 4 ou plus et si le bloc qui s'y trouve bloque au plus 2 de lumière. Là où la lumière au-dessus de lui est inférieure à 4 et où le bloc au-dessus bloque plus de 2 de lumière, il redevient le premier bloc de la liste. `minecraft:dirt` désigne uniquement la terre simple ; les métadonnées forment la troisième partie, donc `minecraft:dirt:1` est la terre stérile.

### Pousses

*blocs*

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin.

```json
{
  "sapling": {
    "soil": ["minecraft:grass", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "structure": "mypack:ruby_tree"
  }
}
```

Un `structure` remplace l'arbre généré par l'un de vos modèles, ce qui permet de construire ce qu'un générateur ne peut pas, et rien d'autre dans le bloc n'a besoin d'être écrit. Nommez-en plusieurs sous `structures` à la place et la pousse en choisit un à chaque croissance, pour qu'un bois ne soit pas le même arbre à l'infini :

```json
{
  "sapling": {
    "structures": [
      { "structure": "mypack:ruby_tree", "weight": 3 },
      "mypack:tall_ruby_tree"
    ]
  }
}
```

| Clé          | Requis | Valeur                 | Défaut             | Rôle                                                                                                                                                                                                      |
| ------------ | ------ | ---------------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | non    | liste de noms de blocs | aucun              | Ce sur quoi elle poussera                                                                                                                                                                                 |
| `stages`     | non    | entier                 | `2`                | Étapes de croissance avant de devenir un arbre                                                                                                                                                            |
| `chance`     | non    | entier                 | `7`                | Une chance sur N par tick aléatoire                                                                                                                                                                       |
| `light`      | non    | 0 à 15                 | `9`                | Niveau de lumière requis                                                                                                                                                                                  |
| `log`        | non    | nom de bloc            | `minecraft:log`    | Bloc de tronc                                                                                                                                                                                             |
| `leaves`     | non    | nom de bloc            | `minecraft:leaves` | Bloc de feuillage                                                                                                                                                                                         |
| `height`     | non    | entier                 | `4`                | Hauteur du tronc                                                                                                                                                                                          |
| `structure`  | non    | `namespace:name`       | aucun              | Pousse en ce modèle au lieu d'un arbre généré                                                                                                                                                             |
| `structures` | non    | liste                  | aucun              | Plusieurs modèles en lesquels pousser, un choisi à chaque croissance. Chaque entrée est `{ "structure": "namespace:name", "weight": 3 }`, ou un simple nom pour des chances égales. Surcharge `structure` |

**Croissance des arbres.** Donnez à la pousse une liste `trees` et elle ne dépose plus son arbre d'un seul bloc. Après ses propres étapes, elle commence un arbre qui pousse quelques blocs à la fois, jusqu'à la forme finale que vous listez. Chaque clé ci-dessous est facultative, et sans `trees` aucune n'est lue, donc la pousse fonctionne comme plus haut. Avec `trees` présent, `structure` et `structures` sont ignorées et le journal affiche un avertissement au chargement.

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:sapling:2", "weight": 1 },
      { "own": true, "weight": 1, "inSteps": true }
    ],
    "steps": 0,
    "blocked": "wait",
    "growBy": "time",
    "stepTicks": 1200,
    "catchUp": "world",
    "catchUpLimit": 0,
    "bonemeal": "step",
    "bonemealTicks": 600,
    "bonemealChecks": false,
    "biomes": ["minecraft:forest"],
    "needsSky": false,
    "needsWater": false,
    "waterRange": 1
  }
}
```

| Clé              | Requis               | Valeur                  | Défaut                                                                  | Rôle                                                                                                                                                                                                                                                                                                                                                                        |
| ---------------- | -------------------- | ----------------------- | ----------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `trees`          | non                  | liste d'entrées d'arbre | aucun                                                                   | Les formes finales que la pousse peut prendre, chacune avec un `weight` facultatif (un entier, 1 ou plus, 1 par défaut). Une est choisie au départ de l'arbre. Voir Entrées d'arbre plus bas                                                                                                                                                                                |
| `steps`          | non                  | `0`, ou 4 à 64          | `0`                                                                     | Nombre de pas que l'arbre fait du départ à sa pleine taille. `0` le calcule d'après la hauteur et la largeur de la forme choisie, entre 4 et 64. Une autre valeur hors de 4 à 64 est ramenée à la limite et le journal affiche un avertissement. `stages` sont les étapes propres à la pousse avant le départ de l'arbre ; `steps` sont la croissance de l'arbre après cela |
| `blocked`        | non                  | `wait`, `reset`, `drop` | `wait`                                                                  | Ce qui se passe quand un pas n'a pas de place pour ses bûches. `wait` retente à la prochaine chance. `reset` retire tout ce que l'arbre a posé et remet la pousse à l'étape 0. `drop` retire tout et fait tomber la pousse en objet                                                                                                                                         |
| `growBy`         | non                  | `chance`, `time`        | `chance`                                                                | `chance` fait un pas à chaque fois qu'un tick de croissance passe `chance` et que les conditions sont réunies. `time` fait un pas tous les `stepTicks` ticks de temps de jeu tant que les conditions sont réunies                                                                                                                                                           |
| `stepTicks`      | avec `growBy` `time` | int, 1 ou plus          | aucun                                                                   | Ticks par pas en mode temporisé. Les étapes propres à la pousse comptent aussi, donc de la plantation à l'arbre complet il faut `stepTicks` fois les étapes plus `steps`. Sans lui avec `growBy` `time`, la pousse grandit au hasard et le journal affiche une erreur au chargement                                                                                         |
| `catchUp`        | non                  | `world`, `pause`        | `world`                                                                 | Mode temporisé quand le chunk est déchargé. `world` crédite ce temps au rechargement du chunk, jugé d'après les conditions telles qu'elles sont au chargement. `pause` ne le fait pas                                                                                                                                                                                       |
| `catchUpLimit`   | non                  | int, 0 ou plus          | `0` (pas de limite)                                                     | Le plus grand nombre de pas qu'un chargement de chunk peut rattraper. Le reste du temps gagné est perdu                                                                                                                                                                                                                                                                     |
| `bonemeal`       | non                  | `step`, `time`, `off`   | pousse : une étape par usage comme avant ; arbre en croissance : `step` | `step` donne un pas par usage, une étape de pousse ou un pas de croissance, sans jet de chance. `time` ajoute `bonemealTicks` à l'horloge ; en mode chance il agit comme `step`. `off` fait que la poudre d'os ne fait rien et n'est pas consommée, sur la pousse comme sur l'arbre. Le mode poudre d'os de Sneak grow suit cette clé                                       |
| `bonemealTicks`  | non                  | int, 0 ou plus          | `0`                                                                     | Ticks qu'un usage ajoute avec `bonemeal` `time`                                                                                                                                                                                                                                                                                                                             |
| `bonemealChecks` | non                  | booléen                 | `false`                                                                 | `true` : un pas de poudre d'os exige aussi les conditions, et la place est toujours vérifiée. `false` : il ne les exige pas, et seule la place est vérifiée                                                                                                                                                                                                                 |
| `biomes`         | non                  | liste d'ids de biomes   | tout biome                                                              | L'arbre ne pousse que dans ces biomes                                                                                                                                                                                                                                                                                                                                       |
| `needsSky`       | non                  | booléen                 | `false`                                                                 | Comme pour les plantes. `true` : la pointe en croissance doit voir le ciel. `false` : elle n'en a pas besoin                                                                                                                                                                                                                                                                |
| `needsWater`     | non                  | booléen                 | `false`                                                                 | Comme pour les plantes. `true` : l'eau doit être près de la base. `false` : elle n'en a pas besoin                                                                                                                                                                                                                                                                          |
| `waterRange`     | non                  | int                     | `1`                                                                     | Jusqu'où de la base chercher de l'eau                                                                                                                                                                                                                                                                                                                                       |

`light`, `biomes`, `needsSky` et `needsWater` sont les conditions, dans les deux modes. `chance` n'est lu que quand `growBy` vaut `chance` ; sur une pousse il garde son sens d'une chance sur N, et chaque pas de croissance passe aux mêmes chances d'une sur N qu'une étape. L'eau et le biome sont vérifiés à la base de l'arbre. La lumière et le ciel sont lus à la pointe en croissance, pour que la canopée de l'arbre ne lui fasse jamais d'ombre. Les règles d'eau qu'un bloc de pousse a déjà s'appliquent encore tant qu'il est une pousse.

En mode temporisé, un arbre déchargé est crédité du temps manqué quand son chunk se recharge, jugé d'après les conditions telles qu'elles sont à ce moment-là. Une nuit ou une sécheresse tombée pendant le temps déchargé n'est pas retranchée à part. Un arbre qui a poussé en mode `time` continue de pousser avec randomTickSpeed 0, mais une pousse que la génération du monde ou une structure a placée ne démarre qu'à partir d'un tick aléatoire, donc avec randomTickSpeed 0 elle attend.

Le tronc d'un modèle `structure` doit reposer sur sa colonne centrale, c'est-à-dire le milieu de sa largeur et de sa profondeur, arrondi vers le bas. L'arbre tourne et se reflète autour de cette colonne, donc le tronc reste là où la pousse était à chaque rotation. Un modèle sans bûche à moins d'un bloc de la colonne est placé en entier d'un coup, et il en va de même pour un modèle sans aucune bûche.

La poudre d'os agit sur n'importe quelle bûche du tronc, sur chaque colonne d'un tronc 2x2 et sur chaque bûche au-dessus, pas seulement sur la base. Elle suit `bonemeal`, et l'arbre fait un pas.

Un carré 2x2 de pousses temporisées ne fait qu'un arbre : la première pousse du carré à atteindre son temps fait pousser l'arbre géant, et les trois autres sont consommées par lui.

Si vous modifiez un modèle ou la liste `trees`, ou si vous retirez la pousse, les arbres déjà en croissance à partir d'elle cessent de pousser ; les blocs restent en place et le journal en dit la raison. Un bloc de l'espèce de l'arbre qu'une commande comme `/setblock` place à la place d'un arbre entre deux contrôles compte comme une partie de cet arbre.

Une forme de plus de 4096 blocs, ou qui sort d'une boîte de 48 blocs de large, 64 de haut et 48 de profondeur autour du départ, pousse d'un coup, avec une ligne de journal. Cette boîte va jusqu'à 24 blocs de chaque côté en largeur, 16 vers le bas et 47 vers le haut.

Chaque entrée d'arbre est l'une de `structure`, `vanilla` ou `own` :

```json
{
  "trees": [
    { "structure": "mypack:oak_tall", "weight": 3, "turns": [{ "turn": "half", "weight": 2 }, "none"], "mirrors": ["none", "frontback"] },
    { "vanilla": "minecraft:sapling:5" },
    { "own": true, "inSteps": true }
  ]
}
```

| Champ              | Valeur                                                 | Défaut                                                                                                                        | Rôle                                                                                                                                                                                     |
| ------------------ | ------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | `namespace:name` d'un modèle                           | aucun                                                                                                                         | La forme finale est le modèle, centré sur la pousse comme une `structure` plus haut, puis reflété et tourné autour de sa colonne centrale. Le tronc doit reposer sur cette colonne       |
| `turns`, `mirrors` | listes, comme les `turns` et `mirrors` d'une empreinte | `none` seulement                                                                                                              | Choisies une fois au départ de l'arbre. Seule une entrée `structure` les lit ; ailleurs elles journalisent un avertissement                                                              |
| `vanilla`          | `minecraft:sapling:<meta>`                             | aucun                                                                                                                         | La forme finale est l'arbre que cette pousse vanilla ferait pousser à cet endroit, avec ses propres chances et sa règle 2x2. Un id d'un autre mod est une erreur et l'entrée est retirée |
| `own`              | `true`                                                 | aucun                                                                                                                         | La forme finale est l'arbre que la pousse elle-même fait pousser. Un bloc à vous utilise son arbre généré ; une pousse vanilla utilise la sienne, comme avec `vanilla`                   |
| `inSteps`          | booléen                                                | `true` pour `structure`, `vanilla`, et `own` sur une pousse vanilla ou RDPL ; `false` pour `own` sur la pousse d'un autre mod | `true` fait pousser l'arbre par étapes. `false` place la forme entière au départ de l'arbre, donc un arbre de mod pousse comme son mod l'a dessiné, sauf si vous l'activez               |
| `weight`           | int, 1 ou plus                                         | `1`                                                                                                                           | Sa part dans le tirage                                                                                                                                                                   |

### Oxygène

*blocs*

```json
{
  "type": "flower",
  "needsOxygen": false
}
```

Lorsque `enableOxygenForPlantsAndFoods` de GalaxySpace est à `true`, un `crop`, `flower` ou `sapling` dans un monde sans oxygène se flétrit en buisson mort ou disparaît, et les `leaves` se dessèchent, partout où aucune pièce étanche ni bulle d'oxygène ne retient de l'air autour d'eux, et dans un monde très chaud ou très froid aussi partout où il n'y a pas de contrôle thermique ; `"needsOxygen": false` épargne le bloc, qui y vit alors comme dans l'Overworld.

## Conteneurs

*blocs et objets*

`<namespace>/blocks/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "decorations",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222,
    "bauble": "body"
  },
  "variants": [ { "name": "crate", "hardness": 2.5 } ]
}
```

Un objet conteneur porté peut changer de taille selon sa variante, grâce à l'objet `container` propre à cette variante :

```json
{
  "container": { "rows": 3, "columns": 9, "bauble": "body" },
  "variants": {
    "small":  { "meta": 0 },
    "medium": { "meta": 1, "container": { "rows": 4 } },
    "large":  { "meta": 2, "container": { "rows": 6, "columns": 11 } }
  }
}
```

Un pack peut écarter des objets d'un conteneur avec `blacklist`, et fixer combien de fois un conteneur porté s'ouvre avec `uses` :

```json
{
  "container": { "rows": 3, "blacklist": ["minecraft:tnt", "minecraft:shulker_box", "#oreDiamond"] }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| Réglage           | Type             | Défaut   | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| ----------------- | ---------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | entier           | `3`      | Nombre de rangées d'emplacements, de 1 à 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `columns`         | entier           | `9`      | Nombre d'emplacements par rangée, de 1 à 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `lootTable`       | texte            | vide     | Une table de butin tirée dans le bloc la première fois que quoi que ce soit atteint son contenu, qu'il s'agisse d'un joueur qui l'ouvre, d'un entonnoir, d'un comparateur ou de sa destruction, exactement comme un coffre de donjon se remplit. Un conteneur posé par un joueur ne la tire jamais. Vide, il commence vide                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `chestModel`      | booléen ou texte | `false`  | `true` : s'affiche comme un coffre à couvercle qui s'ouvre, avec la texture de coffre vanilla ; un nom de texture tel que `mypack:blocks/strongbox_chest` utilise votre propre feuille de coffre, pour le bloc placé comme pour l'objet. Donnez à l'état de bloc le modèle `resourcedatapackloader:pack_chest`, avec le même nom sous `texture`, pour que l'objet tenu en main ait lui aussi la forme d'un coffre. Un bloc à modèle de coffre met aussi `opaque` à `false` par défaut, comme un coffre vanilla, de sorte que la lumière n'est pas coupée au niveau du bloc et que le coffre n'est pas dessiné sombre. `false` : s'affiche comme un bloc ordinaire issu de votre propre modèle.                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `facing`          | booléen          | `false`  | `true` : le bloc posé tourne sa face avant, le côté nord du modèle, vers le joueur. En 1.12.2, votre fichier blockstate doit nommer les variantes, par exemple `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}` ; dans les versions suivantes, le blockstate généré tourne le modèle, et votre propre fichier peut aussi nommer `facing`. Les structures le tournent également. Pour les blocs seulement ; sur un objet, ou avec `chestModel` ou `shulkerModel`, une erreur est inscrite au journal                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `shulkerModel`    | booléen ou texte | `false`  | `true` : dessine une boîte de shulker dont le couvercle se soulève et pivote à l'ouverture, avec les sons d'ouverture et de fermeture de la boîte de shulker de vanilla et son illustration violette d'origine ; un nom de texture, tel que `minecraft:entity/shulker/shulker_red`, ou votre propre feuille disposée comme celle de vanilla, dessine celle-ci à la place, pour le bloc posé comme pour l'objet. La boîte s'oriente vers la face du bloc contre laquelle elle a été posée, comme une boîte de shulker de vanilla : elle se tient debout sur un sol, pend à l'envers d'un plafond et se couche contre un mur. Une boîte posée autrement, par une commande ou une structure, se tient debout. Donnez à l'état de bloc le modèle `resourcedatapackloader:pack_shulker`, avec le même nom sous `texture`, pour que l'objet en main soit lui aussi en forme de boîte. Il met `opaque` à `false` par défaut, comme le fait `chestModel`. Si les deux sont renseignés, un coffre est dessiné et `shulkerModel` est ignoré, avec une ligne d'erreur qui le signale. `false` : dessine selon `chestModel` |
| `guiTexture`      | texte            | vide     | Votre propre image de fond pour l'écran. Vide, l'écran est dessiné à partir de l'écran de coffre vanilla, à la taille qu'exigent les rangées et les colonnes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `guiWidth`        | entier           | aucun    | Largeur de cette image, requise avec `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `guiHeight`       | entier           | aucun    | Hauteur de cette image, requise avec `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `keepContents`    | booléen          | `false`  | `true` : casser le bloc le fait tomber sous la forme d'un seul objet qui garde tout ce qu'il contient, comme une boîte de shulker, et poser cet objet remet tout en place. Il tombe tel quel à la place de toute liste `drops`, quel que soit l'outil et même dans une explosion, garde le nom donné à l'enclume et ne s'empile pas ; un joueur en mode Créatif qui en casse un vide n'obtient rien. L'infobulle de l'objet indique combien de piles il contient. Il ne peut entrer ni dans un autre conteneur du pack ni dans un conteneur porté, et un entonnoir ne peut pas le faire entrer dans un bloc `keepContents`, si bien que rien ne s'imbrique ; un objet conteneur déjà à l'intérieur tombe quand le bloc est cassé. Pour les blocs seulement. `false` : le contenu se répand comme avant                                                                                                                                                                                                                                                                                                          |
| `ender`           | booléen          | `false`  | `true` : ouvre le stockage propre au joueur à la place des emplacements du conteneur, comme un coffre de l'Ender. Chaque conteneur dont `ender` vaut `true`, bloc ou objet, tenu en main ou porté dans un emplacement Baubles, ouvre ce même stockage, et ce que chaque joueur y dépose ne lui appartient qu'à lui, sauf si `enderOwner` choisit un autre stockage. Le stockage est sauvegardé avec le monde, un par joueur à travers toutes les dimensions, conservé après la mort, et contient jusqu'à 108 emplacements ; un conteneur montre les premiers `rows` × `columns`, si bien qu'un plus petit laisse le reste hors de vue sans le perdre. `lootTable` et `keepContents` sont ignorés sur lui, avec une ligne d'erreur qui le signale. Un entonnoir ou un tuyau ne peut pas y insérer d'objets, sauf si `enderAutomation` vaut `true`. `false` : le conteneur utilise ses propres emplacements                                                                                                                                                                                                       |
| `contentsLine`    | booléen          | `false`  | Pour un objet uniquement : `true` ajoute à l'objet une ligne d'infobulle, `Holds 3 stacks`, qui compte les piles qu'il contient, comme le fait déjà un bloc avec `keepContents`. `false` n'affiche aucune ligne de ce genre sur l'objet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `enderChest`      | boolean          | `false`  | `true`, sur un conteneur avec `ender`, 27 emplacements au plus, `enderOwner` à `player` et sans `enderAutomation` : ouvre le coffre de l'Ender vanilla du propriétaire à la place de la réserve propre au joueur, tant que le propriétaire est en ligne. Sur tout autre conteneur, c'est noté dans le journal et ignoré. `false` : ouvre la réserve propre au joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `enderAutomation` | booléen          | `false`  | `true`, sur un bloc avec `ender` uniquement : entonnoirs, tuyaux et comparateurs travaillent sur le stockage du joueur qui a posé le bloc, qu'il soit connecté ou non : ils insèrent des objets, en retirent et lisent son taux de remplissage, sur les premiers `rows` × `columns` emplacements. Celui qui ouvre le bloc voit toujours son propre stockage. Un bloc posé par autre chose qu'un joueur, ou posé avant que cette option vaille `true` dans une version plus ancienne, n'a pas de propriétaire et reste fermé à l'automatisation jusqu'à ce qu'il soit cassé puis reposé. Sans `ender`, `true` est ignoré avec une ligne d'erreur. `false` : entonnoirs, tuyaux et comparateurs n'atteignent pas le stockage                                                                                                                                                                                                                                                                                                                                                                                      |
| `enderOwner`      | texte            | `player` | Sur un conteneur `ender`, dont le stockage s'ouvre. `player` : celui de la personne qui l'ouvre. `team` : un stockage commun à l'équipe de celui qui l'ouvre. `placer` : le stockage du joueur qui a posé le bloc, pour tout le monde. Sans équipe, ou sans poseur comme un objet porté, le stockage propre à celui qui l'ouvre s'ouvre. Sur un conteneur sans `ender`, c'est noté dans le journal et ignoré                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `tooltip`         | booléen          | `false`  | `true` : l'objet reçoit des lignes grises d'infobulle sur le conteneur : à qui appartient le stockage de l'Ender qu'il ouvre, ce qu'il pose ou ce qu'il devient au lavage, les utilisations restantes et l'emplacement Baubles, chacune seulement là où elle s'applique. `false` : aucune de ces lignes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `bauble`          | texte            | vide     | Pour un objet uniquement : l'emplacement Baubles où il peut être porté — `amulet`, `ring`, `belt`, `trinket`, `head`, `body` ou `charm`. Un sac à dos prend généralement `body` ou `charm`. Ignoré, sans que rien d'autre dans l'objet cesse de fonctionner, quand Baubles n'est pas installé. Chaque nom correspond à une case de l'onglet Baubles : un objet demandant `body` va dans cette case et aucune autre ; `ring` désigne les deux cases d'anneau et `trinket` convient à toutes les cases. Baubles est une dépendance facultative : ce mod se charge après lui quand il est présent et fonctionne sans lui quand il est absent, si bien qu'un pack nommant un emplacement ne pose aucun problème sur un serveur qui n'a jamais entendu parler de Baubles.                                                                                                                                                                                                                                                                                                                                            |
| `blacklist`       | liste de texte   | aucun    | Objets qui ne peuvent pas être rangés, sous forme de noms d'objets avec un méta facultatif, ou de noms de minerais `#`. Les clics, les clics avec Maj et les entonnoirs les refusent. Les objets conteneurs et les boîtes de type shulker qui conservent leur contenu sont déjà toujours refusés.                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `uses`            | entier           | `0`      | Sur un objet conteneur porté, nombre d'ouvertures possibles. Chaque ouverture en consomme une ; à la limite, l'objet reste dans l'inventaire et refuse de s'ouvrir. Une barre indique ce qui reste. `0` signifie illimité. Un bloc l'ignore, avec une ligne d'erreur qui le signale                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `wornOut`         | texte            | `keep`   | Ce que fait un conteneur porté quand ses `uses` s'épuisent : `keep` reste en place et refuse de s'ouvrir, `break` est épuisé à sa dernière ouverture. Le contenu du stock de l'Ender n'est jamais perdu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |

Sur un objet, une variante peut porter son propre objet `container`. Les clés de la variante remplacent celles de l'objet ; ce qu'elle omet reste tel que l'objet le définit. La taille, les modèles, `ender` et le reste sont lus pour chaque pile d'après sa variante, si bien qu'un même objet peut être vendu en plusieurs tailles. Une variante sans `container` utilise celui de l'objet. Les objets rangés sont stockés dans les données de la pile, par numéro d'emplacement, si bien qu'une pile passée à une variante plus grande conserve son contenu.

Un bloc conteneur posé peut changer de taille selon sa variante. Ici le bloc fait 3 sur 9, la variante `big` 6 sur 9 et la variante `wide` 3 sur 12 :

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": { "meta": 0 },
    "big":   { "meta": 1, "container": { "rows": 6 } },
    "wide":  { "meta": 2, "container": { "columns": 12 } }
  }
}
```

| Clé       | Type | Défaut        | Ce qu'il fait                                                                                        |
| --------- | ---- | ------------- | ---------------------------------------------------------------------------------------------------- |
| `rows`    | int  | celui du bloc | Rangées de cette variante une fois posée, de 1 à 9 ; le reste y est ramené avec une ligne d'erreur   |
| `columns` | int  | celui du bloc | Colonnes de cette variante une fois posée, de 1 à 12 ; le reste y est ramené avec une ligne d'erreur |

Sur une variante de bloc, seule la taille peut changer ; toute autre clé y est signalée comme inconnue. Une variante sans `container` garde la taille du bloc, et un bloc sans `container` l'ignore avec une ligne d'erreur. La taille est lue quand le conteneur est posé, ouvert, amélioré ou déposé depuis un objet porté ; le `placesAs` d'un conteneur porté doit donc avoir la même taille qu'au moins une variante du bloc, et une variante n'est posée avec cet objet que si sa taille correspond. Une amélioration vers une variante est refusée si celle-ci est plus petite que le conteneur amélioré.

**Neuf rangées sur douze, c'est le plafond**, soit le plus grand format qu'offre Iron Chest et le maximum qu'un écran peut contenir. Un pack qui en demande davantage est ramené à cette limite, avec une ligne d'erreur qui le signale. Un avertissement à propos du format le plus haut : un écran de neuf rangées mesure 276 pixels, et un affichage 1080 avec l'échelle d'interface `auto` en donne 270, si bien que le haut et le bas sont rognés de trois pixels chacun — l'échelle 3 l'affiche en entier. Iron Chest tient sur neuf rangées parce qu'il fournit ses propres textures, plus compactes ; un pack qui veut la même chose peut définir `guiTexture` et dessiner la sienne.

**L'écran est dessiné, pas fourni.** Un conteneur de neuf colonnes ou moins et de six rangées ou moins utilise tel quel l'écran de coffre vanilla, et ressemble donc exactement à un coffre de cette taille. Tout ce qui est plus grand est assemblé à partir de la même image au moment du dessin -- le bord supérieur, une rangée d'emplacements répétée autant que nécessaire, et le bas avec l'inventaire du joueur -- de sorte qu'un pack peut demander des tailles qu'aucun écran vanilla ne couvre sans fournir d'image. `guiTexture` remplace tout cela quand un pack veut son propre aspect ; `guiWidth` et `guiHeight` doivent alors en donner la taille, faute de quoi l'écran dessiné est utilisé et une ligne d'erreur le signale.

**Ce que fait le bloc.** Il conserve son contenu à travers une sauvegarde et un rechargement, le lâche lorsqu'on le casse, répond à un comparateur selon son remplissage et peut être renommé dans une enclume comme un coffre. `chestModel` lui donne aussi le son d'ouverture du coffre et l'animation du couvercle, et `shulkerModel` les sons de la boîte de shulker ainsi que son couvercle qui se soulève ; avec les deux laissés à `false`, le bloc est dessiné d'après le modèle que nomme votre propre `modelBlock`, si bien qu'une caisse, un tonneau ou une armoire fonctionnent tous.

**Un conteneur de l'Ender a un seul coffre par joueur.** Mettre `ender` à `true` sur un conteneur qui contient déjà des objets laisse ces objets à leur place : un objet les garde hors de vue, ils réapparaissent si `ender` vaut `false`, et un bloc les lâche quand il est cassé. Rien du coffre ne suit l'objet, donc un sac à dos de l'Ender peut être lâché, perdu ou échangé sans que son contenu parte avec lui. Sans `enderAutomation`, une trémie peut encore extraire ce que le bloc contenait avant que `ender` passe à `true`, et un comparateur lit ces restes, pas le coffre. Avec l'option, le bloc retient qui l'a placé, et tout ce qu'une trémie ou un tuyau déplace entre ou sort du coffre de ce joueur, le même que leurs sacs et les autres blocs de l'Ender ouvrent.

**Colorer un coffre.** La feuille de coffre est une texture ordinaire : une carte de pixels peut donc recolorer celle de vanilla sans dessiner un seul pixel. Faites un `extends` de cette texture et donnez-lui un `tint`, puis nommez cette carte dans `chestModel` et comme `texture` du modèle.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

Le bloc placé et l'objet tenu en main lisent ce même nom, ils sont donc assortis. Ne le nommer que dans l'un des deux laisse l'autre au brun vanilla.

**Colorer une boîte de shulker.** Chaque couleur de vanilla est déjà une feuille, `minecraft:entity/shulker/shulker_<color>`, avec les seize noms de teinture (`light_blue`, `silver` pour le gris clair) ; seize couleurs font donc seize fichiers de conteneur, chacun nommant sa feuille dans `shulkerModel` et comme `texture` du modèle. Une couleur absente de vanilla est une carte de pixels qui `extends` `minecraft:textures/entity/shulker/shulker_white` avec un `tint`, comme on recolore un coffre. La feuille appartient à tout le bloc, non à l'une de ses `variants`. Une boîte de shulker garde la face vers laquelle elle est tournée à travers une sauvegarde, un rechargement et une amélioration de conteneur ; la casser et la reposer la tourne dans le nouveau sens, comme dans vanilla.

**Un objet conteneur peut être porté.** Donnez-lui `bauble` et, là où Baubles est installé, il se place dans cet emplacement et une touche l'ouvre sans l'enlever — `V` par défaut, modifiable sous Resource Data Pack Loader dans les contrôles. `B` est la touche que Baubles utilise pour son propre onglet : les deux ne partagent donc pas de touche. Appuyer de nouveau, alors qu'un conteneur porté est déjà ouvert, passe au suivant parmi ceux que vous portez et reboucle, si bien que plusieurs conteneurs portés en même temps sont tous accessibles. La touche n'apparaît que lorsque Baubles est présent, et tout le reste de l'objet, le clic droit et son inventaire, fonctionne qu'il le soit ou non. Baubles n'a pas d'emplacement de sac à dos propre ; `body` et `charm` sont les deux qu'un sac à dos prend généralement.

**Options des objets portés.** Un objet doté d'un `container` peut aussi être lavé, posé comme bloc, renommé et dessiné sur celui qui le porte. Chaque réglage est facultatif, et un objet sans eux se comporte comme avant. Les quatre concernent les objets ; sur un bloc, ils sont ignorés avec une ligne d'erreur.

```json
{
  "bauble": "body",
  "container": {
    "rows": 3,
    "columns": 9,
    "washesTo": "mypack:backpack",
    "placesAs": "mypack:backpack_block",
    "rename": true,
    "wornModel": true
  },
  "variants": { "backpack_red": { "meta": 1, "maxSize": 1 } }
}
```

| Réglage     | Type    | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ----------- | ------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `washesTo`  | texte   | vide    | Un clic droit sur un chaudron qui contient de l'eau avec cet objet le transforme en l'objet nommé ici, `modid:item` ou `modid:item:meta`, en gardant son contenu, son nom et tout ce qui est enregistré sur lui. Le niveau d'eau du chaudron baisse d'un cran, comme pour une armure de cuir, y compris en créatif. Les deux objets doivent avoir les mêmes `rows`, `columns` et `ender`, sinon une ligne d'erreur le signale et rien n'est lavé. S'accroupir l'empêche. Vide : un chaudron ne fait rien                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `placesAs`  | texte   | vide    | S'accroupir et faire un clic droit sur un bloc avec cet objet le pose comme le bloc conteneur nommé ici, `modid:block`, avec tout ce qu'il contient et son nom, et l'objet est consommé. Le méta propre à la pile choisit la variante de bloc de même numéro. Le bloc exige `keepContents` (ou `ender`, et alors l'objet exige aussi `ender`) et les mêmes `rows` et `columns`, sinon une ligne d'erreur le signale et l'objet n'est pas posé. Casser ce bloc fait lâcher de nouveau cet objet avec son contenu, à la place de l'objet propre au bloc. L'usure de l'objet (`uses`) reste dans le bloc posé et revient avec l'objet lâché : chaque ouverture du bloc dépense une utilisation, aucune en mode créatif, et à la limite `wornOut` s'applique, où `break` retire le bloc sans lâcher d'objet, seulement le contenu qu'il gardait. Sans s'accroupir, l'objet s'ouvre comme avant. Vide : l'objet ne peut pas être posé |
| `rename`    | booléen | `false` | `true` : l'écran de l'objet reçoit un petit bouton `Aa` dans la barre de titre. Il ouvre un écran de texte ; Terminé nomme l'objet (jusqu'à 35 caractères, comme une enclume) et rouvre l'écran avec le nouveau nom dans le titre, et un nom vide l'efface. Fonctionne pour un objet tenu, porté dans un emplacement Baubles ou dans `ender`. Nécessite ce mod côté client ; un client sans lui ne voit jamais de bouton. `false` : aucun bouton                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `wornModel` | booléen | `false` | `true`, avec `bauble` renseigné : tant que l'objet est porté dans un emplacement Baubles, il est dessiné dans le dos de son porteur avec son propre modèle d'objet, pour tous les joueurs, soi-même à la troisième personne compris. Seul le premier objet de ce type porté est dessiné, et rien n'est dessiné tant que le porteur est invisible. Nécessite ce mod côté client ; un client sans lui ne voit rien dans le dos, et rien d'autre ne change. `false` : rien n'est dessiné                                                                                                                                                                                                                                                                                                                                                                                                                                            |

**La table de butin se remplit à la première utilisation**, et non quand le bloc est placé, ce qui la rend utile dans une structure : celui qui l'ouvre le premier obtient le tirage, et un entonnoir ou un comparateur qui l'atteint en premier la tire tout aussi bien. La même table peut servir à `lootTable` sur une forme d'empreinte ou une parcelle de village, de sorte qu'un pack peut placer ces blocs par la génération du monde et les garnir de la même façon.

**Tout objet peut être porté.** `bauble` est aussi une clé d'objet, pas seulement de conteneur ; une bague, une amulette ou un charme n'a donc pas besoin de conteneur. L'objet se place dans cet emplacement Baubles et, tant qu'il y est, `wornEffects` et `wornAttributes` s'appliquent à celui qui le porte. Un objet d'armure n'a besoin d'aucun `bauble` : les deux mêmes clés s'appliquent tant qu'il est porté dans son propre emplacement d'armure, et cela fonctionne sans Baubles installé.

```json
{
  "bauble": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "meta": 0, "maxSize": 1 } }
}
```

Une entrée de `wornEffects` accepte `potion`, `amplifier`, `ambient` et `showParticles`, qui vaut ici `false`. Elle n'a pas de `duration` : l'effet est maintenu tant que l'objet est porté et s'estompe une à deux secondes après son retrait. Une entrée de `wornAttributes` accepte `attribute`, `amount` et `operation`, où `0` ajoute, `1` multiplie la base et `2` multiplie le total ; la modification est retirée avec l'objet. Il n'y a pas de `uuid` : la modification porte le nom de l'objet, si bien que deux objets identiques portés en même temps partagent une seule modification et ne se cumulent pas. Les effets sont lus une fois par seconde, et les attributs d'un emplacement Baubles aussi ; un attribut d'un objet `armor` est appliqué dès qu'on l'enfile et retiré dès qu'on le retire, et apparaît dans son infobulle comme tout attribut d'armure. Ni l'un ni l'autre n'est enregistré avec le joueur. Un objet d'armure tenu en main, ou placé dans le mauvais emplacement par une commande, ne fait rien. Un monstre qui porte l'armure reçoit les attributs mais pas les effets. Retirer un bonus de vie ramène la vie du porteur au nouveau maximum. Les types d'emplacement Curios qu'un pack moderne peut ajouter n'ont pas d'équivalent ici, car les emplacements Baubles sont fixes ; le dossier `curioslots` n'est donc pas lu sur cette version.

### Améliorer un conteneur

*items*

`<namespace>/items/*.json`

```json
{
  "type": "container_upgrade",
  "creativeTab": "tools",
  "upgrade": {
    "paths": [
      { "fromBlock": "mypack:wood_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "mypack:copper_chest", "toBlock": "mypack:iron_chest" },
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest:2", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt", "advancement": "mypack:story/smith", "gate": "mypack:forge_access" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

Un objet conteneur porté s'améliore selon un chemin de noms d'objets :

```json
{ "fromItem": "mypack:backpack:0", "toItem": "mypack:backpack:1" }
```

| Réglage        | Type           | Défaut   | Rôle                                                                                                                                                                                                                                |
| -------------- | -------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | liste d'objets | aucun    | Les changements que cet objet peut effectuer, chacun avec un `fromBlock` et un `toBlock`. La première entrée dont le `fromBlock` correspond est utilisée                                                                            |
| `fromBlock`    | texte          | aucun    | Le bloc de conteneur sur lequel l'objet agit                                                                                                                                                                                        |
| `toBlock`      | texte          | aucun    | Le bloc de conteneur qu'il devient. Il doit avoir au moins autant d'emplacements                                                                                                                                                    |
| `fromItem`     | texte          | aucun    | L'objet conteneur porté sur lequel agit le chemin, sous forme de nom d'objet avec un méta facultatif, tel que `mypack:backpack:0`. À utiliser avec `toItem`, à la place de `fromBlock` et `toBlock`                                 |
| `toItem`       | texte          | aucun    | L'objet conteneur qu'il devient, écrit de la même façon. Il doit avoir au moins autant d'emplacements                                                                                                                               |
| `consume`      | booléen        | `true`   | `true` utilise un objet par amélioration, et `false` n'en utilise aucun. Un joueur en mode créatif n'en consomme jamais                                                                                                             |
| `unopenedLoot` | texte          | `refuse` | Que faire d'un conteneur dont le butin n'a pas encore été tiré. `refuse` demande au joueur de l'ouvrir d'abord ; `carry` transfère la table de butin en attente, qui est donc tirée à la première ouverture du plus grand conteneur |

Chaque entrée de `paths` peut aussi définir ces réglages, qui décident comment le contenu se déplace.

| Réglage de chemin | Type           | Défaut      | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ----------------- | -------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancement`     | texte          | vide        | Un progrès que le joueur doit avoir obtenu pour utiliser ce chemin. Sans lui, la barre d'action le signale et l'objet est conservé                                                                                                                                                                                                                                                                                                                            |
| `gate`            | nom de passage | vide        | Un [passage](06-the-world-2.md#passages) qui doit être ouvert pour que le joueur utilise ce chemin. Un passage fermé le refuse et l'objet est conservé                                                                                                                                                                                                                                                                                                        |
| `contents`        | texte          | `container` | Ce que le chemin déplace. `container` est le changement entre deux conteneurs de ce chargeur ; `slots` déplace les objets par l'inventaire, donc il fonctionne avec n'importe quel bloc de stockage de n'importe quel mod ; `nbt` garde intactes les données enregistrées de l'entité de bloc, pour deux blocs qui enregistrent de la même façon. La règle d'emplacements de `toBlock` vaut pour `container`, et pour `slots` sauf si `fewerSlots` vaut `fit` |
| `linked`          | texte          | `refuse`    | Sur un chemin `slots`, que faire d'un coffre double ou de tout bloc qui partage son stockage avec un autre. `refuse` le rejette ; `half` n'améliore que le bloc sur lequel on a cliqué. Un chemin `nbt` le rejette toujours                                                                                                                                                                                                                                   |
| `fewerSlots`      | texte          | `refuse`    | Sur un chemin `slots`, si une cible ayant moins d'emplacements que ceux que montre l'ancien bloc est admise. `refuse` la rejette ; `fit` range les objets dans les emplacements disponibles et rejette quand même s'ils ne tiennent pas tous                                                                                                                                                                                                                  |
| `strict`          | booléen        | `true`      | Sur un chemin `slots`, `true` rejette ce qu'il ne peut pas déplacer exactement : un fluide, y compris le combustible qu'un bloc ne garde que dans ses données enregistrées, et un bloc dont les emplacements montrent d'autres objets que ceux qu'il enregistre. Avec `false`, il déplace ce que montrent les emplacements                                                                                                                                    |
| `state`           | texte          | `carry`     | Sur un chemin `slots` ou `nbt`, l'état du nouveau bloc. `carry` garde l'orientation, l'axe, la rotation et l'immersion de l'ancien là où le nouveau les possède ; `named` lui donne l'état écrit dans `toBlock`, où un nombre après le nom est la métadonnée, comme dans `mypack:iron_chest:2`. Un `toBlock` avec un nombre est toujours pris tel qu'il est écrit                                                                                             |

**Ce qui suit.** Chaque objet reste dans son numéro d'emplacement, avec l'orientation, le nom personnalisé et le verrou. Une cible comptant plus de colonnes présente les mêmes objets dans une autre disposition, car les emplacements se comptent de gauche à droite et de haut en bas. Une table de butin définie sur la cible est ignorée pour un conteneur qui a déjà un contenu.

**Le tenir en main.** Tenez l'objet dans la main principale et faites un clic droit sur le conteneur. Un objet dans la main secondaire ne fonctionne qu'en étant accroupi avec la main principale vide.

**Améliorer un conteneur porté.** `fromItem` et `toItem` forment un chemin pour un objet conteneur porté, au lieu d'un bloc posé, écrit comme un nom d'objet avec un méta facultatif, par exemple `mypack:backpack:1`. Tenez l'amélioration dans la main principale et l'objet conteneur dans la main secondaire, ou portez-le dans un emplacement Baubles, puis faites un clic droit. Visez loin de tout bloc conteneur, qui garde le clic pour lui. Pendant que l'amélioration est en recharge, le conteneur de la main secondaire s'ouvre à la place. L'objet change sur place et garde son contenu, son nom et ses enchantements. Elle est refusée si la cible contient moins d'emplacements ou si le conteneur est ouvert. Un chemin définit soit `fromBlock` et `toBlock`, soit `fromItem` et `toItem`.

Une grille d'artisanat peut faire la même amélioration sans code : une recette à forme, faite de l'ancien conteneur et du kit, donne le nouveau, et un transfert sur cette recette conserve sur le résultat les données de l'ancienne pile, son contenu compris :

```json
{
  "recipes": { "names": ["mypack:backpack_upgrade"] },
  "transfer": { "from": "mypack:backpack:0", "source": "mypack:kit", "take": ["name"] }
}
```

**Quand il refuse.** L'objet est conservé et la barre d'action en donne la raison : mauvais conteneur, cible plus petite, quelqu'un d'autre l'a ouvert, butin pas encore tiré, ou terrain que le joueur n'a pas le droit de modifier. Les coffres de vanilla et le stockage d'autres mods s'ouvrent comme d'habitude.

**Autre stockage.** Un chemin `slots` sort les objets par l'inventaire et les range dans le nouveau bloc : l'ancien bloc peut donc être un coffre vanilla, un tonneau ou le stockage d'un autre mod, et le nouveau aussi. Un chemin `nbt` recopie les données enregistrées telles quelles. Cela n'est sûr qu'entre deux blocs qui enregistrent de la même façon ; l'amélioration essaie donc d'abord le nouveau bloc et refuse s'il ne garderait pas ce qu'on lui donne. Les clés sans effet sur un chemin sont nommées dans le journal : `linked`, `fewerSlots`, `strict` et `state` sur un chemin `container`, `linked` et `fewerSlots` sur un chemin `nbt`.

**Ce que voit le joueur.** Un refus s'affiche dans la barre d'action et l'objet est conservé : « Quelqu'un a ouvert ce conteneur », « Deux blocs partagent ce stockage » pour un coffre double sans `linked: half`, et « Quelque chose à l'intérieur ne peut pas être déplacé ». Ce dernier couvre un chemin strict qui rencontre un fluide, un bloc dont le contenu ne peut pas être entièrement sorti ou remis, et une cible qui ne peut pas contenir ce qui s'y trouvait. Un conteneur dont le butin n'a pas été tiré est refusé sur tout chemin sauf si `unopenedLoot` vaut `carry`. Emporter une table en attente exige une cible qui garde elle aussi une table de butin et, sur un chemin `slots`, un bloc qui ne contient pas encore d'objets.

**Ce que dit le journal.** Au chargement des objets, le journal nomme un chemin qui ne peut jamais fonctionner : un `fromBlock` ou un `toBlock` qui n'est pas un conteneur (sur un chemin `container`), un bloc qui devient lui-même, un `toBlock` ayant moins d'emplacements (entre les conteneurs de ce chargeur), un bloc qui ne contient rien, un bloc fait de deux blocs et qui ne fonctionne donc jamais, et un bloc inconnu, ce qui ignore l'entrée. Un chemin sans `fromBlock` ou sans `toBlock` est ignoré.

## Cloches

*blocs*

`<namespace>/blocks/*.json`

```json
{
  "type": "bell",
  "material": "iron",
  "soundType": "metal",
  "renderLayer": "cutout",
  "creativeTab": "decorations",
  "bell": {
    "swing": true,
    "sound": "minecraft:block.note.bell",
    "resonateSound": "minecraft:block.note.chime"
  },
  "variants": { "village_bell": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

Et son état de bloc, `assets/mypack/blockstates/village_bell.json` :

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:bell_floor" },
  "variants": {
    "inventory": [{ "model": "mypack:bell_item" }],
    "body": [{ "model": "mypack:bell_body" }],
    "facing": { "north": { "y": 0 }, "east": { "y": 90 }, "south": { "y": 180 }, "west": { "y": 270 } },
    "attachment": {
      "floor": { "model": "mypack:bell_floor" },
      "ceiling": { "model": "mypack:bell_ceiling" },
      "single_wall": { "model": "mypack:bell_wall" },
      "double_wall": { "model": "mypack:bell_between_walls" }
    }
  }
}
```

| Réglage         | Type       | Défaut                       | Rôle                                                                                                                                                                                                          |
| --------------- | ---------- | ---------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | booléen    | `true`                       | `true` dessine la partie oscillante à partir d'un fichier de modèle distinct et la fait osciller quand la cloche sonne. `false` dessine toute la cloche à partir des modèles du blockstate, sans rien d'animé |
| `sound`         | nom de son | `minecraft:block.note.bell`  | Joué quand la cloche sonne. Vide, elle sonne en silence                                                                                                                                                       |
| `resonateSound` | nom de son | `minecraft:block.note.chime` | Joué quand la cloche résonne parce que des pillards sont proches. Vide, elle résonne en silence                                                                                                               |

**Elle est suspendue comme la cloche du jeu à partir de 1.14.** Posée sur un bloc, elle repose sur le sol, tournée dans le sens où vous regardez ; sous un bloc, elle pend du plafond ; contre un mur, elle pend de ce mur, et entre deux murs quand le côté opposé est lui aussi plein. Elle tombe quand ce qui la tient disparaît, et une cloche entre deux murs devient une cloche à un seul mur quand l'un des deux disparaît. Sa boîte de collision suit celle de vanilla pour chacun des quatre cas, `bounds` n'est donc pas lu.

**Ce qui la fait sonner.** Utiliser le côté du corps, sous la poutre : pour une cloche posée au sol, sur les deux faces que traverse sa poutre ; pour une cloche murale, sur les deux faces à côté du mur ; pour une cloche de plafond, sur n'importe quel côté. Le dessus, le dessous et tout ce qui se trouve au-dessus du corps ne font rien. Un signal de redstone la fait sonner une fois à son activation, et une flèche, une boule de neige ou tout autre projectile la fait sonner quand il frappe un côté qu'une main pourrait atteindre. Le corps s'écarte du côté frappé pendant deux secondes et demie ; la redstone le fait osciller dans le sens où la cloche est orientée.

**Ce que fait une sonnerie.** Les villageois situés à moins de 32 blocs l'entendent et rentrent à l'abri pendant quinze secondes, jusqu'à la porte la plus proche que connaît leur village. Quand un pillard se trouve à moins de 32 blocs, la cloche résonne un quart de seconde après la sonnerie, et deux secondes plus tard chaque pillard à moins de 48 blocs luit pendant trois secondes, avec des particules colorées à côté de la cloche, du côté où chacun se tient. Est pillard tout ce qu'un [raid](08-game-modes.md#raids) a envoyé, ainsi que les illageois et les sorcières du jeu. Une cloche de ce type est une cloche de village pour tous les raids : elle sonne à l'arrivée de chaque vague sans être nommée dans le `bell` du raid.

**Les modèles.** Une cloche n'a pas de propriété `blocks`, son état de bloc est donc indexé par `facing` et `attachment`. Avec `swing` à `true`, ces modèles ne dessinent que le cadre, et la partie oscillante est une entrée supplémentaire nommée `body`, modélisée dans l'espace du bloc là où elle repose ; elle pivote autour du point situé à un demi-bloc vers l'intérieur et aux trois quarts de la hauteur, comme celle de vanilla. L'entrée `inventory` est l'objet, cadre et corps ensemble. Avec `swing` à `false`, il n'y a pas d'entrée `body`, et les quatre modèles de cadre dessinent aussi la cloche.

**L'oscillation est dessinée par le client.** Une sonnerie parvient aux joueurs sous forme d'événement de bloc : un serveur dédié fait donc osciller la cloche pour tous ceux qui ont ce mod, et un joueur qui ne l'a pas ne fait qu'entendre la cloche. Les sons, la résonance et la luminescence se produisent tous sur le serveur.

## Relais

*blocs*

`<namespace>/blocks/*.json`

```json
{
  "type": "portway",
  "material": "rock",
  "soundType": "stone",
  "creativeTab": "decorations",
  "portway": {
    "activateSound": "minecraft:block.beacon.activate",
    "travelSound": "minecraft:block.portal.travel",
    "names": ["Porte du Nord", "Vieux Moulin", "Vallon des Fougères"],
    "allow": [],
    "deny": [-1],
    "crossDimension": true,
    "gate": "",
    "network": "",
    "global": false,
    "tall": false,
    "facing": false,
    "activateParticle": "minecraft:portal",
    "travelParticle": "minecraft:portal",
    "carry": { "mount": false, "leashed": false, "pets": false, "crossDimension": true },
    "cost": {
      "xp": { "amount": 0, "perBlocks": 500, "dimension": 3, "max": 3, "points": false },
      "item": { "id": "minecraft:emerald", "amount": 1, "perBlocks": 0, "dimension": 0, "max": 0 },
      "health": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "hunger": { "amount": 0, "perBlocks": 0, "dimension": 0, "max": 0 },
      "cooldown": 30
    },
    "menu": { "order": "nearest", "previous": "minecraft:arrow", "next": "minecraft:arrow", "page": "minecraft:paper", "sort": "minecraft:compass", "locked": "minecraft:barrier" }
  },
  "variants": { "portway": { "meta": 0, "hardness": 5.0, "resistance": 30 } }
}
```

| Réglage            | Type                              | Défaut                            | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| ------------------ | --------------------------------- | --------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activateSound`    | nom de son                        | `minecraft:block.beacon.activate` | Joué près du relais quand un joueur l'ajoute à sa liste. Vide, aucun son n'est joué                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `travelSound`      | nom de son                        | `minecraft:block.portal.travel`   | Joué aux deux extrémités quand un joueur voyage. Vide, aucun son n'est joué                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `names`            | liste de textes                   | vide                              | Noms des relais posés. Chacun prend un nom de la liste d'après sa position, toujours le même, sauf s'il a été nommé autrement. Avec une liste d'un seul nom, tous le portent                                                                                                                                                                                                                                                                                                                                                              |
| `allow`            | liste d'identifiants de dimension | vide                              | Les seules dimensions où ce relais fonctionne et dont il liste les relais. Vide autorise toutes les dimensions                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `deny`             | liste d'identifiants de dimension | vide                              | Dimensions où ce relais ne fonctionne pas et dont il ne liste pas les relais. L'emporte sur `allow`                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `crossDimension`   | vrai ou faux                      | `true`                            | `true` : le menu liste les relais de toutes les dimensions. `false` : le menu ne liste que les relais de la même dimension                                                                                                                                                                                                                                                                                                                                                                                                                |
| `gate`             | nom de passage                    | vide                              | Un [passage](06-the-world-2.md#passages) que le joueur doit avoir ouvert pour activer ce relais, ouvrir son menu et s'y rendre. Sans lui, l'étape apparaît verrouillée. Donnez le même passage à tous les relais d'un réseau pour verrouiller tout le réseau. Vide n'en demande aucun                                                                                                                                                                                                                                                     |
| `network`          | texte                             | vide                              | Le groupe auquel ce relais appartient. Un relais ne liste que les relais de son propre réseau et ne s'y rend qu'à eux, et le menu omet les autres. Vide est le réseau par défaut, commun à tous                                                                                                                                                                                                                                                                                                                                           |
| `global`           | vrai, faux ou texte               | `false`                           | Avec `true`, chaque joueur voit ce relais dans le menu sans l'avoir activé. Avec `"toggle"`, il garde sa propre `scope`, et celui qui l'a posé ou un opérateur peut le passer en global puis le rétablir depuis le menu, voir Changer la portée. Sinon, un joueur ne voit que ceux qu'il a activés                                                                                                                                                                                                                                        |
| `scope`            | texte                             | `player`                          | Qui partage les étapes : `player` garde une liste par joueur, `team` partage ce qu'active un membre avec toute l'équipe (une équipe est un camp du dossier `<namespace>/teams` du pack ; un joueur le rejoint s'il figure dans son `players`, avec `/rdpl team join <nom>` sauf si le camp met `joinable` à false, avec `/rdpl team join` seul vers le plus petit camp en `balance`, ou par le tirage de `picks`, voir [Équipes](08-game-modes.md#qui-rejoint)), `global` comme ci-dessus. Sans équipe, le joueur a une liste personnelle |
| `tall`             | vrai ou faux                      | `false`                           | `true` : haut de deux blocs, comme une porte. `false` : haut d'un seul bloc. Voir [Hauteur et orientation](#hauteur-et-orientation)                                                                                                                                                                                                                                                                                                                                                                                                       |
| `facing`           | vrai ou faux                      | `false`                           | `true` : se tourne vers le joueur qui le pose, et les voyageurs arrivent de ce côté. `false` : il ne se tourne pas, et les voyageurs arrivent sans égard à son côté. Voir [Hauteur et orientation](#hauteur-et-orientation)                                                                                                                                                                                                                                                                                                               |
| `activateParticle` | nom de particule                  | vide                              | Particules affichées au relais quand un joueur l'ajoute à sa liste, comme `minecraft:portal`. Vide n'en affiche aucune                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `travelParticle`   | nom de particule                  | vide                              | Particules affichées là où le joueur part et là où il arrive. Vide n'en affiche aucune                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `carry`            | objet                             | aucun                             | Ce qui accompagne le joueur. Voir [Emporter](#emporter)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `cost`             | objet                             | gratuit                           | Ce que coûte un voyage, voir les tableaux ci-dessous                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `menu`             | objet                             | voir [Menu](#menu)                | L'ordre de départ du menu de voyage et les icônes de ses boutons, voir le tableau du menu ci-dessous                                                                                                                                                                                                                                                                                                                                                                                                                                      |

### Coûts

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
    "item": { "id": "minecraft:emerald", "amount": 1, "from": "ender" },
    "cooldown": 30
  }
}
```

L'objet `cost` contient une entrée par type de prix, toutes facultatives. Si elles manquent toutes, le voyage est gratuit.

| Élément    | Prend                                                        | Si le joueur n'en a pas assez                |
| ---------- | ------------------------------------------------------------ | -------------------------------------------- |
| `xp`       | Des niveaux d'expérience, ou des points avec `points`        | Le voyage est refusé                         |
| `item`     | Des objets nommés par `id`, pris dans l'inventaire principal | Le voyage est refusé                         |
| `health`   | Des demi-cœurs, sans jamais descendre sous un                | Prend ce qui reste, ne refuse jamais         |
| `hunger`   | Des points de nourriture                                     | Prend ce qui reste, ne refuse jamais         |
| `cooldown` | Un simple nombre de secondes entre deux voyages, par joueur  | Le voyage est refusé jusqu'à la fin du délai |

| Clé         | Type          | Défaut      | Rôle                                                                                                                                                                        |
| ----------- | ------------- | ----------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `amount`    | nombre entier | `0`         | Prix fixe de chaque voyage                                                                                                                                                  |
| `perBlocks` | nombre entier | `0`         | Ajoute un pour chaque tranche entamée de `perBlocks` blocs de distance. `0` n'ajoute rien. Pour un voyage entre dimensions, la distance compte pour `0`                     |
| `dimension` | nombre entier | `0`         | Ajouté quand le voyage change de dimension                                                                                                                                  |
| `max`       | nombre entier | `0`         | Prix maximal de cet élément. `0` signifie aucune limite                                                                                                                     |
| `points`    | vrai ou faux  | `false`     | Pour `xp` seulement. `true` : le prix est en points d'expérience. `false` : le prix est en niveaux                                                                          |
| `id`        | nom d'objet   | vide        | Pour `item` seulement. Nom de registre de l'objet servant au paiement                                                                                                       |
| `from`      | texte         | `inventory` | `item` uniquement. `inventory` prend dans l'inventaire principal. `ender` prend aussi dans le coffre de l'Ender du joueur et dans les blocs de stockage ender qu'il possède |

**Attente.** L'attente commence à l'arrivée du joueur. Elle est enregistrée sur le joueur sous la forme de l'heure de jeu à partir de laquelle le prochain voyage est permis : elle survit donc à un redémarrage, et l'infobulle de chaque étape indique les secondes restantes. `/rdplserver portway cooldown` la fixe ou l'efface.

### Utiliser un relais

**Utilisation.** Un clic droit sur un relais ajoute l'étape (dimension et position) à la liste propre au joueur, enregistrée sur le joueur. Une étape déjà connue est signalée. Le menu de voyage s'ouvre ensuite. Un joueur qui n'a pas ouvert le `gate` du relais, ou qui se trouve dans une dimension que le relais exclut, en est informé et le menu reste fermé.

**Changer la portée.** Sur un relais `"global": "toggle"`, le bouton de portée en bas du menu fait passer ce seul relais de sa propre `scope` (`player` ou `team`) à global, et inversement. Seuls le joueur qui l'a posé et les opérateurs voient le bouton ; un relais qu'aucun joueur n'a posé, par exemple un relais de génération du monde, d'un modèle de structure ou posé avec `/setblock`, ne relève que des opérateurs. Le serveur vérifie chaque clic. Le changement est gratuit et n'a pas de délai. Les listes gardent ce qu'elles ont appris, elles ne sont ni copiées ni vidées, et revenir en arrière retire le relais de la liste globale. Les limites `allow`, `deny` et `crossDimension`, le `network`, le passage et le coût s'appliquent à l'étape comme avant. Le choix est enregistré avec l'entité de bloc du relais et n'est pas emporté par son objet lâché. `"toggle"` est ignoré avec un avertissement sur un objet relais et sur un relais dont la `scope` est déjà `global`.

### Noms des étapes

**Noms.** Un relais affiche le premier de ces éléments qu'il possède : un nom propre, un nom tiré de `names`, ou sa dimension et sa position. Il a un nom propre quand l'objet a été renommé sur une enclume avant d'être posé, ou quand un modèle de structure ou `/setblock` donne à son entité de bloc la chaîne `Name`. Un nom tiré de `names` n'est jamais enregistré : modifier la liste renomme donc les relais déjà posés. Il n'existe pas d'écran de renommage.

**Marqueurs et étapes jumelles.** Un nom tiré de `names` peut contenir `{biome}`, qui devient le nom du biome où se trouve le relais, comme `Dark Forest`. Quand deux étapes du menu d'un joueur portent le même nom, chacune affiche sa position à la suite, comme dans `Porte du Nord (12, 64, -30)`, et sa dimension aussi si elles sont dans des dimensions différentes.

### Menu

**Le menu.** Il liste les étapes du joueur, les siennes, les globales et celles d'équipe comme une seule liste, dans l'ordre choisi par le joueur avec le bouton de tri : par proximité (celles de la dimension actuelle d'abord, de la plus proche à la plus lointaine, puis les autres dimensions par identifiant), par nom de A à Z (étapes sans nom en dernier, par position) ou par les plus récemment trouvées (étapes trouvées avant cette version en dernier). Les étapes qu'excluent `allow`, `deny` ou `crossDimension` sont omises, de même que celles d'un autre `network`. Une étape dont le `gate`, ou dont la dimension, est fermé par un [passage](06-the-world-2.md#passages) que le joueur n'a pas ouvert, apparaît comme une barrière marquée verrouillée, et la choisir affiche le refus. L'infobulle de chaque étape indique ce que le voyage coûterait à ce joueur et les secondes d'attente restantes.

**Pages et oubli.** Chaque page montre 45 étapes. La rangée du bas porte la flèche de la page précédente, le bouton de tri, le numéro de page, la flèche de la page suivante et, sur un relais `"global": "toggle"`, le bouton de portée, dans les colonnes que lui donne `slots`. Un clic sur le bouton de tri passe à l'ordre suivant ; son infobulle indique l'ordre actuel et celui que choisit un clic. Le choix du joueur est enregistré sur le joueur et conservé à la reconnexion, à la mort et lors des changements de dimension ; tant qu'il n'en choisit pas, c'est le `order` du menu qui décide. Un clic avec Maj sur une étape propre au joueur la lui fait oublier. Les étapes globales et le relais où se trouve le joueur l'ignorent. Le nombre d'étapes n'est pas limité ; le menu ajoute des pages selon les besoins.

**Recherche.** La zone en haut à droite du menu filtre la liste pendant que le joueur tape, selon le nom de l'étape ou, pour une étape sans nom, sa dimension et sa position, sans tenir compte de la casse. Une zone vide affiche toutes les étapes. Une nouvelle recherche revient à la première page et garde l'ordre choisi. Un clic droit sur la zone l'efface. La recherche n'est pas enregistrée.

```json
{ "menu": { "order": "name", "previous": "minecraft:spectral_arrow", "next": "minecraft:spectral_arrow", "page": "minecraft:book", "sort": "minecraft:clock", "locked": "mypack:sealed_rune", "scope": "minecraft:ender_pearl", "slots": { "previous": 1, "sort": 3, "page": 4, "next": 7, "scope": 5 } } }
```

| Clé      | Type        | Défaut                | Rôle                                                                                                                                                    |
| -------- | ----------- | --------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| order    | texte       | `nearest`             | Ordre vu par le joueur tant qu'il n'en choisit pas : `nearest`, `name` ou `newest`                                                                      |
| previous | nom d'objet | `minecraft:arrow`     | Icône du bouton de page précédente                                                                                                                      |
| next     | nom d'objet | `minecraft:arrow`     | Icône du bouton de page suivante                                                                                                                        |
| page     | nom d'objet | `minecraft:paper`     | Icône du numéro de page                                                                                                                                 |
| sort     | nom d'objet | `minecraft:compass`   | Icône du bouton de tri                                                                                                                                  |
| locked   | nom d'objet | `minecraft:barrier`   | Icône d'une étape que le joueur n'a pas déverrouillée                                                                                                   |
| scope    | nom d'objet | `minecraft:ender_eye` | Icône du bouton de portée, affichée seulement sur un relais `"global": "toggle"`                                                                        |
| slots    | objet       | voir ci-dessous       | Colonne de la rangée du bas, de 0 à 8, de chaque bouton, selon les clés `previous`, `sort`, `page`, `next` et `scope`. Les défauts sont 0, 2, 4, 8 et 6 |

Tout objet convient, y compris ceux du pack. Un identifiant qui n'est pas un objet est consigné une fois et la valeur par défaut est affichée. Le menu les reprend du relais ou de l'objet de voyage qui l'a ouvert.

**Emplacements.** Chaque bouton garde sa colonne sur toutes les pages, et un bouton inutilisable pour le moment, comme la flèche de page précédente sur la première page, laisse sa colonne vide. Une colonne qui n'est pas un nombre entier de 0 à 8 est consignée et le défaut du bouton est utilisé. Les boutons prennent leurs colonnes dans l'ordre previous, sort, page, next, scope. Quand la colonne d'un bouton est déjà prise, il passe à sa colonne par défaut si elle est libre, sinon à la première colonne libre en partant de la gauche, et le déplacement est consigné. Le bouton de portée ne compte que sur un relais `"global": "toggle"`.

**Le voyage.** Choisir une étape téléporte le joueur dans un espace libre de deux blocs de haut à côté du relais visé : le côté vers lequel il est tourné d'abord s'il a `facing`, puis les autres côtés, puis le dessus (deux blocs au-dessus pour un relais `tall`), puis l'emplacement libre le plus proche. Un cavalier est descendu de sa monture, et le joueur arrive sans distance de chute ni élan. Le son de voyage et `travelParticle` retentissent et s'affichent aux deux extrémités. Le prix est vérifié avant le voyage et n'est prélevé qu'une fois le joueur arrivé. Les joueurs en mode créatif ou spectateur ne paient rien et n'attendent rien. Si le bloc visé a disparu, n'est plus un relais, ou si sa dimension n'existe plus, l'étape est retirée de la liste et le joueur en est informé.

**Dans les structures.** Un relais a une entité de bloc qui garde son nom et, pour un relais `"toggle"`, sa portée changée (`Global`) et celui qui l'a posé (`Placer`) : un relais enregistré dans un modèle de structure `.nbt` (cartes de structures, éléments de village, structures posées) fonctionne donc exactement comme celui qu'un joueur pose. Un relais posé depuis un modèle garde sa portée enregistrée mais pas son auteur, donc seuls les opérateurs peuvent le changer. Un relais global rejoint la liste commune quand il se charge ou s'active, et la quitte quand il est cassé.

### Emporter

```json
{ "carry": { "mount": true, "leashed": true, "pets": true, "crossDimension": false } }
```

| Clé              | Type         | Défaut  | Ce qu'elle fait                                                                                                                                 |
| ---------------- | ------------ | ------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `mount`          | vrai ou faux | `false` | `true` : la monture que le joueur dirige l'accompagne, et le joueur est remis en selle. `false` : la monture reste en arrière                   |
| `leashed`        | vrai ou faux | `false` | `true` : les créatures à moins de 10 blocs tenues en laisse par le joueur l'accompagnent et sont rattachées. `false` : elles restent en arrière |
| `pets`           | vrai ou faux | `false` | `true` : les animaux apprivoisés du joueur, ni assis ni en laisse, l'accompagnent. `false` : ils restent en arrière                             |
| `crossDimension` | vrai ou faux | `true`  | `true` : ce qui est emporté suit aussi d'une dimension à l'autre. `false` : rien n'est emporté d'une dimension à l'autre                        |

Tout voyage fait descendre le joueur de sa monture, et tout ce qui le chevauche d'autre reste sur place.

### Hauteur et orientation

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "meta": 0 } }
}
```

`tall` donne au relais deux blocs de haut, comme une porte. Le poser demande de la place au-dessus, les deux moitiés sont posées ensemble, et casser l'une retire les deux et ne laisse tomber qu'un seul relais. L'étape est la moitié basse, et utiliser la moitié haute revient à utiliser la basse. `facing` le tourne vers le joueur qui le pose, le fait pivoter et se refléter avec un modèle de structure, et fait arriver les voyageurs du côté vers lequel il est tourné, le regard dans cette direction.

Le bloc garde son orientation et sa moitié dans ses métadonnées : avec l'une ou l'autre option, il n'occupe donc qu'une variante, et les autres de `variants` sont ignorées. Son état de bloc est indexé par `blocks` comme d'habitude, plus `facing` (`north`, `east`, `south`, `west`) là où il s'oriente et `half` (`lower`, `upper`) là où il est haut. Un modèle de structure contient les deux moitiés d'un relais haut, comme pour une porte. Un pack qui fournit son propre état de bloc pour un relais haut doit y ajouter une variante `inventory` pour l'objet, car l'objet utilise cette variante et RDPL ne déduit aucun modèle d'objet d'un état de bloc du pack.

### Objets de voyage

*items*

`<namespace>/items/*.json`

```json
{
  "type": "portway",
  "creativeTab": "tools",
  "portway": {
    "network": "",
    "allow": [],
    "deny": [],
    "crossDimension": true,
    "cost": { "cooldown": 60 },
    "carry": { "pets": true },
    "travelSound": "minecraft:block.portal.travel",
    "travelParticle": "minecraft:portal",
    "consume": true,
    "bind": true
  }
}
```

| Clé       | Type         | Défaut  | Ce qu'elle fait                                                                                                       |
| --------- | ------------ | ------- | --------------------------------------------------------------------------------------------------------------------- |
| `consume` | vrai ou faux | `false` | `true` : un objet est consommé une fois le joueur arrivé. Le mode créatif le conserve. `false` : l'objet est conservé |
| `bind`    | vrai ou faux | `false` | `true` : l'objet est lié à un relais au lieu d'ouvrir le menu. `false` : l'objet ouvre le menu                        |

L'objet `portway` accepte aussi les clés d'un bloc de relais qui valent pour un voyage : `network`, `crossDimension`, `allow`, `deny`, `gate`, `cost`, `menu`, `carry`, `travelSound` et `travelParticle`. Sans `bind`, utiliser l'objet ouvre le menu avec toutes les étapes de son réseau. Il n'y a aucun relais où se tenir, donc rien n'est marqué ici, et les distances se comptent depuis le joueur. Le menu se ferme si l'objet quitte cette main. Avec `bind`, utiliser l'objet en étant accroupi sur un relais de son réseau que le joueur connaît, ou sur un relais global, et dont il a ouvert le `gate`, le lie, et l'infobulle montre son nom. L'utiliser ensuite en l'air mène au relais lié avec toutes les vérifications du menu. Un objet non lié le dit. Si le relais lié a disparu, le lien est effacé et l'étape oubliée.

## Modèles, états de bloc et textures

*blocs et objets*

Définir un bloc ou un objet l'enregistre. Son *apparence* reste un ensemble ordinaire de fichiers de ressources, dans les mêmes dossiers et le même format que ceux que Minecraft utilise déjà, sous votre propre namespace.

```
assets/mypack/blockstates/ruby_ore.json
assets/mypack/models/block/ruby_ore.json
assets/mypack/models/item/ruby/ruby.json
assets/mypack/textures/blocks/ruby_ore.png
assets/mypack/lang/en_us.lang
```

### Nommer les variantes

*modèles, états de bloc et textures*

Tout bloc ayant plus d'une variante reçoit une propriété appelée `blocks`, dont les valeurs sont les noms de variantes de la définition. Un fichier de bloc qui enregistre `ruby_ore` et `deep_ruby_ore` a donc besoin d'un état de bloc avec ces deux variantes :

```json
{
  "variants": {
    "blocks=ruby_ore": { "model": "mypack:ruby_ore" },
    "blocks=deep_ruby_ore": { "model": "mypack:deep_ruby_ore" }
  }
}
```

Un bloc à variante unique conserve lui aussi la propriété `blocks`, sa clé reste donc `blocks=<name>`, mais seulement sur les types qui possèdent cette propriété. Douze types consacrent toute leur métadonnée à leur forme, ne contiennent qu'une variante et n'ont pas de propriété `blocks` : ils s'indexent donc sur leurs propres propriétés seules. [États de bloc par type](#états-de-bloc-par-type) indique lesquels.

Quand le bloc a des propriétés propres, elles sont jointes par des virgules dans l'ordre où l'état les énumère : `blocks=ruby_log,axis=y`, `blocks=ruby_slab,half=bottom`, `blocks=ruby_wall,up=true,north=true`. Un bloc d'escalier n'a pas de propriété `blocks` ; il est donc indexé par `facing=east,half=bottom,shape=straight` et rien d'autre. Deux propriétés sont omises volontairement : la propriété de variante propre à un muret, et `check_decay` et `decayable` d'un bloc de feuilles, de sorte que les feuilles n'ont besoin que de `blocks=ruby_leaves`. Une bannière n'a aucune propriété de variante, et s'indexe par `rotation=0` à `15` quand elle est posée au sol, ou `facing=north` contre un mur, ce que traite [Bannières](#bannières).

### États de bloc par type

*modèles, états de bloc et textures*

Deux choses déterminent ce que doit contenir un fichier d'état de bloc : si le type porte la propriété `blocks`, et quelles propriétés il possède en propre.

| Type                      | Enregistre                                            | Propriétés de l'état de bloc                                                                                                            | Variantes |
| ------------------------- | ----------------------------------------------------- | --------------------------------------------------------------------------------------------------------------------------------------- | --------- |
| `basic`, `ore`, `falling` | un bloc                                               | `blocks`                                                                                                                                | 16        |
| `container`               | un bloc                                               | `blocks`                                                                                                                                | 16        |
| `flower`                  | un bloc                                               | `blocks`                                                                                                                                | 16        |
| `portal`                  | un bloc                                               | `blocks`                                                                                                                                | 16        |
| `portway`                 | un bloc                                               | `blocks`, plus `facing` si le bloc définit `facing`, et `half` (`lower`, `upper`) s'il définit `tall`                                   | 1         |
| `fence`, `pane`           | un bloc                                               | `blocks`, `north`, `east`, `south`, `west`                                                                                              | 16        |
| `wall`                    | un bloc                                               | `blocks`, `up`, `north`, `east`, `south`, `west`                                                                                        | 16        |
| `slab`                    | deux, `<name>` et `<name>_double`                     | la demi-dalle `blocks` et `half` ; la dalle double `blocks` seul                                                                        | 8         |
| `log`, `pillar`           | un bloc                                               | `blocks`, `axis`, qui vaut `x`, `y`, `z` ou `none`                                                                                      | 4         |
| `carpet`                  | un bloc                                               | `blocks` ; le modèle est le `block/carpet` de vanilla, avec la texture nommée `wool`                                                    | 16        |
| `leaves`                  | un bloc                                               | `blocks`                                                                                                                                | 4         |
| `stairs`                  | un bloc                                               | `facing`, `half`, `shape`                                                                                                               | 1         |
| `door`                    | un bloc                                               | `facing`, `half`, `hinge`, `open`                                                                                                       | 1         |
| `trapdoor`                | un bloc                                               | `facing`, `half`, `open`                                                                                                                | 1         |
| `fence_gate`              | un bloc                                               | `facing`, `in_wall`, `open`                                                                                                             | 1         |
| `banner`                  | deux, `<name>` et `<name>_wall`                       | `rotation` pour la bannière posée, de `0` à `15` ; `facing` pour la murale                                                              | 1         |
| `ladder`, `torch`         | un bloc                                               | `facing`, et une torche ajoute `up` aux quatre murs                                                                                     | 1         |
| `bell`                    | un bloc                                               | `facing` et `attachment`, qui vaut `floor`, `ceiling`, `single_wall` ou `double_wall`, plus une entrée `body` pour la partie oscillante | 1         |
| `crop`                    | un bloc                                               | `age`, toujours de `0` à `7`, quel que soit `maxAge`                                                                                    | 1         |
| `crop` avec `tall`        | `<name>` et `<name>_part1` jusqu'à `_part<parts - 1>` | `age`, toujours de `0` à `7`, sur chaque bloc                                                                                           | 1         |
| `flower` avec `tall`      | `<name>` et `<name>_part1` jusqu'à `_part<parts - 1>` | `blocks` sur chaque bloc                                                                                                                | 16        |
| `cane`                    | un bloc                                               | `age`, de `0` à `15`                                                                                                                    | 1         |
| `sapling`                 | un bloc                                               | `stage`, de `0` à une unité de moins que `stages`                                                                                       | 1         |
| `vine`                    | un bloc                                               | `up`, `north`, `east`, `south`, `west`, et multipart uniquement                                                                         | 1         |

Quatre propriétés sont retirées pour vous, écrivez donc les clés sans elles : `powered` sur les portes et les portillons, `variant` sur les murets, et `check_decay` et `decayable` sur les feuilles.

Une culture conserve les huit valeurs d'`age` de vanilla quel que soit `maxAge`, puisque `maxAge` ne décide que de jusqu'où elle pousse : son état de bloc écrit donc toujours `age=0` à `age=7`. Les blocs de partie d'une culture haute suivent la même règle : chaque `<name>_part1`, `<name>_part2` et ainsi de suite a son propre état de bloc, avec `age=0` à `age=7`, et des modèles nommés `<name>_part<n>_stage<age>`. Voir [Plantes hautes](#plantes-hautes).

Deux types enregistrent un second bloc. Le `<name>_double` d'une dalle a besoin de son propre état de bloc, indexé sur `blocks` sans `half`, et ne reçoit jamais d'objet propre. Le `<name>_wall` d'une bannière est traité sous [Bannières](#bannières).

**Vine est le seul type qui ne peut pas utiliser le format Forge**, puisque `forge_marker` ne gère pas le multipart : son état de bloc est donc une simple liste `multipart` vanilla, avec la texture intégrée au modèle.

**Le format Forge est plus court, et c'est celui qu'utilise le pack d'exemple.** Un état de bloc vanilla détaille chaque combinaison comme une clé distincte, ce qui fait quarante clés pour un escalier. Avec `"forge_marker": 1`, le fichier énumère chaque propriété une seule fois et le jeu les combine : les mêmes quarante états tiennent alors en onze entrées :

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "stairs",
    "textures": {
      "bottom": "mypack:blocks/ruby_brick",
      "top": "mypack:blocks/ruby_brick",
      "side": "mypack:blocks/ruby_brick"
    },
    "uvlock": true
  },
  "variants": {
    "inventory": [{}],
    "facing": { "east": { "y": 0 }, "south": { "y": 90 }, "west": { "y": 180 }, "north": { "y": 270 } },
    "half": { "bottom": {}, "top": { "x": 180 } },
    "shape": {
      "straight": {},
      "inner_left": { "model": "inner_stairs" },
      "inner_right": { "model": "inner_stairs" },
      "outer_left": { "model": "outer_stairs" },
      "outer_right": { "model": "outer_stairs" }
    }
  }
}
```

`defaults` est fusionné dans chaque entrée, un nom de modèle simple tel que `stairs` signifie `minecraft:block/stairs`, et `inventory` est le modèle qu'utilise l'objet tenu en main. Les trois parents d'escalier, `stairs`, `inner_stairs` et `outer_stairs`, prennent les textures `bottom`, `top` et `side`.

**Les types à connexion ajoutent un sous-modèle par côté.** Une barrière, une vitre ou un muret a un booléen par direction, et un `true` colle un autre modèle sur le poteau au lieu de le remplacer :

```json
{
  "forge_marker": 1,
  "defaults": {
    "model": "fence_post",
    "textures": { "texture": "mypack:blocks/ruby_planks" },
    "uvlock": true
  },
  "variants": {
    "blocks": {
      "oak": { "textures": { "texture": "mypack:blocks/ruby_planks" } },
      "birch": { "textures": { "texture": "mypack:blocks/pale_planks" } }
    },
    "north": { "true": { "submodel": { "north": { "model": "fence_side", "uvlock": true } } }, "false": {} },
    "east": { "true": { "submodel": { "east": { "model": "fence_side", "y": 90, "uvlock": true } } }, "false": {} },
    "south": { "true": { "submodel": { "south": { "model": "fence_side", "y": 180, "uvlock": true } } }, "false": {} },
    "west": { "true": { "submodel": { "west": { "model": "fence_side", "y": 270, "uvlock": true } } }, "false": {} }
  }
}
```

Les parents sont `fence_post` et `fence_side` avec une `texture` ; `wall_post` et `wall_side` avec un `wall`, plus `block` pour le cas sans poteau ; et `pane_post`, `pane_side`, `pane_side_alt`, `pane_noside` et `pane_noside_alt` avec un `pane` et un `edge`. Chacun d'eux exige `"uvlock": true`.

Les autres prennent un seul parent. `cube_all` prend un `all`, et c'est ce que veut un bloc `basic`, `ore`, `falling` ou `leaves`. `cube_column` prend un `end` et un `side` ; c'est celui d'un `log`, orienté par `axis`. `cross` prend un `cross` et c'est ce que veut un `flower`, un `cane` ou un `sapling` ; un `crop` utilise ses propres modèles par stade. Une dalle a besoin de deux modèles propres, une moitié basse et une moitié haute, puisqu'elle est dessinée comme une forme et non comme un cube.

**Le pack d'exemple est la référence concrète.** [RDPLExamplePack.zip](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/raw/refs/heads/1.12.2-1.0-Release/example/RDPLExamplePack.zip) fournit une définition, un état de bloc et des modèles pour chaque type du tableau ci-dessus, au format vanilla comme au format Forge : une forme qui n'a rien d'évident se copie plus vite qu'elle ne se déduit.

### Modèles d'objets

*modèles, états de bloc et textures*

Par défaut, l'objet utilise ce que l'état de bloc donne pour cette variante : rien de plus n'est donc nécessaire. Définir `"itemModel": "item"` sur le bloc lui fait chercher son propre fichier à la place, dans `models/item/<block>/<variant>.json`.

Les objets fonctionnent toujours de cette seconde manière, parce que chaque objet de pack a des sous-types :

```
assets/mypack/models/item/ruby/ruby.json
assets/mypack/models/item/ruby/polished_ruby.json
```

Le chemin est le nom de registre de l'objet, puis le nom de la variante.

Les fluides n'ont besoin d'aucun modèle : il est généré à partir des textures `still` et `flow`.

### Portes, trappes et portillons

*modèles, états de bloc et textures*

Les trois consacrent toute leur métadonnée à la forme qu'ils prennent : chacun est donc une variante unique, et chacun a quelques points à connaître avant d'écrire les fichiers.

**Ils ne portent pas de propriété `blocks`**, leurs états de bloc sont donc indexés par la seule forme : `facing=east,half=lower,hinge=left,open=false` pour une porte, `facing=north,half=bottom,open=false` pour une trappe, `facing=south,in_wall=false,open=false` pour un portillon. Cela fait 32 clés, 16 et 16.

**`powered` est omis des portes et des portillons.** Les deux l'ont bel et bien, et les deux verraient sinon leurs états de bloc doubler pour un axe qui ne change rien de visible. Il est retiré pour vous, exactement comme le jeu le retire de ses propres portes et portillons : écrivez donc les clés sans lui. Les trappes ne l'ont jamais eu.

**Pointez les modèles vers les parents qui acceptent des textures**, et non vers les modèles vanilla finis :

| Type         | Parents                                                                                              |
| ------------ | ---------------------------------------------------------------------------------------------------- |
| `door`       | `block/door_bottom`, `block/door_bottom_rh`, `block/door_top`, `block/door_top_rh`                   |
| `trapdoor`   | `block/trapdoor_bottom`, `block/trapdoor_top`, `block/trapdoor_open`                                 |
| `fence_gate` | `block/fence_gate_closed`, `block/fence_gate_open`, `block/wall_gate_closed`, `block/wall_gate_open` |

Une porte prend deux textures, `bottom` et `top` ; les deux autres en prennent une, `texture`. Les deux modèles de haut de porte utilisent `bottom` pour habiller leur arête supérieure : déclarez donc les deux dans les quatre fichiers, même si ceux du haut semblent n'en demander qu'une. Les variantes de portillon veulent `"uvlock": true`, comme celles du jeu.

**Leurs textures utilisent chaque pixel, et c'est ce qui piège le plus de monde.** Les grandes faces d'une porte sont mappées en `[0, 0, 16, 16]`, l'image entière, et ses arêtes étroites ainsi que son haut et son bas sortent du même carré : colonnes 0 à 3 pour les côtés, 13 à 16 pour le haut et le bas. Une trappe est identique : ses faces planes occupent l'image entière et ses quatre rebords sont pris dans les lignes 13 à 16.

Ne laissez donc aucune marge vide. Dégagez quelques colonnes sur un bord en pensant que la forme est plus étroite que le fichier, et vous découpez une fente en plein milieu de la face et perdez complètement le haut et le bas. Dessinez plutôt le cadre ou les montants dans ces pixels de bord, et ils se liront comme une garniture sur les bords mêmes du bloc.

**Leurs objets diffèrent selon le type.** Celui d'une porte est un sprite plat, `item/generated` sur sa propre `textures/items/<name>.png`, puisqu'une porte en main est dessinée comme une image et non comme une forme. Ceux d'une trappe et d'un portillon ont pour parent un modèle de bloc, la moitié basse et le portillon fermé, comme le fait le jeu avec les siens.

Tous trois prennent le `material` que vous leur donnez. Un portillon est construit sur un bloc qui se fixe de lui-même au bois : ce mod remet donc le matériau au vôtre à l'enregistrement, et un portillon de pierre se mine à la pioche comme la pierre qu'il prétend être.

### Bannières

*modèles, états de bloc et textures*

Une bannière est le seul type où la forme du bloc et la forme du modèle divergent : elle mérite donc d'être exposée en détail.

**Elle enregistre deux blocs.** Une définition vous donne la bannière posée au sol sous votre propre nom et un second bloc nommé `<name>_wall` pour la bannière murale. Les deux ont besoin d'un état de bloc ; seul celui posé au sol reçoit un objet, et cet objet décide lequel des deux il place : la bannière au sol quand vous cliquez sur le dessus d'un bloc, la murale quand vous cliquez sur un côté. Vous ne placez jamais directement le bloc mural et il n'a pas besoin d'objet propre.

**Celle posée au sol a besoin d'un état de bloc Forge.** Sa propriété est `rotation`, qui va de `0` à `15`, car une bannière tourne par seizièmes et non par quarts. Un état de bloc vanilla ne peut pas l'exprimer : son `y` passe par `ModelRotation`, qui n'accepte que 0, 90, 180 et 270 et lève une exception pour tout le reste. Le format Forge accepte n'importe quel angle : les seize entrées s'écrivent donc sous forme de transformation :

```json
{
  "forge_marker": 1,
  "defaults": { "model": "mypack:my_banner" },
  "variants": {
    "rotation": {
      "0": { "transform": { "rotation": { "y": 0 } } },
      "1": { "transform": { "rotation": { "y": -22.5 } } }
    }
  }
}
```

… et ainsi de suite jusqu'à `15`, chacune tournant de `-22.5` degrés de plus. Le signe correspond à celui des bannières du jeu, qui tournent de moins la rotation. Construisez le modèle orienté vers le sud, puisque c'est là que pointe une bannière placée par un joueur qui regarde vers le sud. Le bloc mural est un état de bloc vanilla ordinaire avec les quatre entrées `facing` habituelles à 0, 90, 180 et 270, puisqu'il n'a rien de fractionnaire.

**Un pack porté depuis la ligne moderne se voit générer ces fichiers.** Lorsqu'une bannière de la ligne moderne n'a pas d'état de bloc 1.12.2, le portage génère celui qui se tient debout, avec les seize entrées `rotation` présentées plus haut, un état de bloc `<name>_wall` avec les quatre entrées `facing`, et un modèle d'objet plat tiré de la texture de la bannière, et le signale dans le journal de portage. Un état de bloc que vous fournissez vous-même est laissé tel quel.

**Le modèle fait presque deux blocs de haut.** Une bannière occupe un bloc pour le placement et la collision, mais elle est dessinée bien au-delà : un modèle qui s'arrête en haut de son propre bloc paraît rabougri. Il vaut la peine de copier exactement les proportions de vanilla, en seizièmes de bloc :

| Partie           | De     | À       |
| ---------------- | ------ | ------- |
| Poteau           | `0`    | `28`    |
| Traverse         | `28`   | `29.33` |
| Tissu            | `2.67` | `29.33` |
| Largeur du tissu | `1.33` | `14.67` |
| Tissu mural      | `-13`  | `13.67` |

Une bannière au sol monte donc jusqu'à `29.33`, presque deux blocs, et une bannière murale pend de treize seizièmes *sous* le bloc qui la tient. Les éléments d'un modèle peuvent aller de `-16` à `32` : les deux tiennent. La forme murale n'a ni poteau ni traverse, seulement du tissu.

**Le tissu est deux fois plus haut que large, et votre texture doit l'être aussi.** Cette face mesure `13.33` sur `26.67`. Plaquez-y une texture carrée et le motif est écrasé de moitié en hauteur. Les textures de bloc ne peuvent pas être elles-mêmes deux fois plus hautes que larges, car tout ce qui n'est pas carré est lu comme une animation ; le contournement consiste à utiliser une feuille carrée plus grande où le tissu n'occupe qu'une partie : un fichier de 32×32 contenant le tissu sous forme d'une région de 16×32, adressée par `"uv": [0, 0, 8, 16]`, avec les bandes du poteau et de la traverse dans l'espace à côté. Les coordonnées UV vont toujours de 0 à 16 quelle que soit la résolution du fichier : les mêmes nombres fonctionnent donc à toutes les tailles.

**Son objet veut un modèle propre.** Un objet qui hérite d'un modèle aussi haut déborde de son emplacement à l'échelle de bloc habituelle : donnez donc à `models/item/<name>.json` un bloc `display` propre, avec l'échelle réduite et le tout translaté pour rentrer dans le cadre.

**Il n'y a ni couleurs ni motifs.** Une bannière de pack n'a pas d'entité de bloc : rien ne porte donc la liste de calques que les bannières vanilla conservent dans la leur. Le dessin est la texture, comme l'aspect d'une porte est sa texture, et une définition donne une bannière. La teindre et y empiler des motifs n'est pas à la portée d'un pack.

**Elle prend le `material` que vous lui donnez.** Le bloc sur lequel elle est construite se fixe de lui-même au bois : ce mod remet donc le matériau au vôtre à l'enregistrement, et une bannière de pierre se mine à la pioche comme la pierre qu'elle prétend être.

### Textures écrites sous forme de cartes de pixels

*modèles, états de bloc et textures*

Une texture peut être un fichier JSON au lieu d'un PNG. Placez-la là où serait allé le PNG, avec `.json` ajouté à la fin du nom complet : `textures/blocks/panel.png.json` répond ainsi à toute demande de `textures/blocks/panel.png`. Rien d'autre ne change : les modèles pointent vers `mypack:blocks/panel` comme avant, et l'atlas, les mipmaps et un `.mcmeta` d'animation fonctionnent tous, car ce que reçoit le jeu reste un PNG. Les couches compressées sont des cartes de pixels que RDPL construit en mémoire à partir de la texture de base, et un PNG du pack au chemin de texture de la couche remplace celui qui est généré.

```json
{
  "extends": "mypack:textures/blocks/panel_template",
  "size": "16x16",
  "palette": { "s": "#EDE9E2", "d": "#C6C1B5", "e": "#9E988C", "p": "#F6F4EF" },
  "tint": { "from": "#626669", "to": "#DBDFE2" },
  "notes": {
    "s": "the flat surface",
    "d": "shadow inside the border",
    "e": "the outer edge",
    "p": "the raised panel"
  },
  "rows": [
    "eeeeeeeeeeeeeeee",
    "edddddddddddddde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edssssssssssssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edspppppppppssde",
    "edssssssssssssde",
    "edddddddddddddde",
    "eeeeeeeeeeeeeeee"
  ]
}
```

| Clé       | Requis          | Valeur                    | Défaut | Rôle                                                                          |
| --------- | --------------- | ------------------------- | ------ | ----------------------------------------------------------------------------- |
| `size`    | oui, ou héritée | `widthxheight`            |        | Nombre de pixels en largeur et en hauteur                                     |
| `rows`    | oui, ou héritée | liste de textes           |        | Un texte par rangée de pixels, un caractère par pixel, de haut en bas         |
| `palette` | oui, ou héritée | objet                     |        | Un caractère pour une couleur, `#RRGGBB` ou `#AARRGGBB`                       |
| `extends` | non             | une autre carte de pixels |        | La carte dont celle-ci part                                                   |
| `tint`    | non             | objet avec `from` et `to` |        | Recolore tout ce qui est hérité le long d'un dégradé entre deux couleurs      |
| `notes`   | non             | objet                     |        | Un caractère pour une ligne disant à quoi il sert, héritée et jamais dessinée |

**Il n'y a pas de nom à déclarer.** Le chemin du fichier est son nom, exactement comme pour un PNG : une carte à `assets/mypack/textures/blocks/panel.png.json` est `mypack:blocks/panel` dans un modèle, et une carte à `assets/mypack/textures/items/gem.png.json` est `mypack:items/gem` dans un modèle d'objet. Rien ne pointe spécialement vers une carte de pixels ; un bloc ou un objet nomme sa texture comme il l'a toujours fait et ne saura jamais laquelle des deux il a reçue. Cela signifie aussi que les dossiers de blocs et d'objets restent séparés, comme pour les PNG : `textures/blocks/gem.png.json` et `textures/items/gem.png.json` sont deux textures différentes, mises en cache dans deux fichiers différents.

**La taille que vous voulez**, jusqu'à 4096 de côté, et les deux côtés n'ont pas besoin d'être égaux. `16x16` est une face de bloc ordinaire, `16x32` est le genre de bande haute que veulent une moitié de porte ou une animation. La taille est vérifiée et non devinée : donnez une rangée par ligne de pixels et un caractère par pixel en largeur, faute de quoi la carte est refusée et le journal nomme la rangée et ce qu'il y a trouvé. Un caractère sans couleur dans la palette reste transparent : `.` ou une espace forme donc un trou.

**Les modèles sont tout l'intérêt de la chose.** `extends` nomme une autre carte de pixels, sous la forme `namespace:path` ou d'un simple chemin dans le même pack, et le fichier qui l'étend hérite de son `size`, de ses `rows` et de sa `palette`. Tout ce qu'il nomme lui-même l'emporte, et il n'a pas besoin de tout nommer : une variante entière peut donc se réduire à une poignée de couleurs :

```json
{
  "extends": "mypack:textures/blocks/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

C'est une seconde texture complète : la même forme en purpur, et si la forme est un jour redessinée dans le modèle, chaque variante suit. Une variante peut aussi, à l'inverse, fournir ses propres `rows` et garder la palette du modèle : les mêmes couleurs selon un motif différent. L'héritage va jusqu'à huit niveaux de profondeur, une boucle est détectée et signalée, et une carte nommant un modèle que rien ne fournit est signalée au lieu d'être dessinée vide.

**Laquelle de deux textures sert de modèle** se décide selon celle qui contient le plus de distinctions, et non selon celle qui a été dessinée en premier. Une variante donne une couleur à chaque caractère : tout pixel que le modèle appelle du même caractère sort donc de la même couleur dans la variante. Un minerai dessiné sur de la pierre ne peut donc pas hériter des `rows` de la pierre : la pierre appelle « pierre simple » les emplacements des mouchetures, et rien de ce qu'une variante peut écrire ne scinde un caractère en deux. Inversez les rôles et cela fonctionne. Faites du minerai le modèle, pour que les tons de pierre et les tons de minerai aient chacun leurs propres caractères, et un second minerai se résume à quatre couleurs :

```json
{
  "extends": "mypack:textures/blocks/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

Une variante qui veut vraiment un motif différent donne ses propres `rows`, comme plus haut, et n'hérite alors que de la palette. Cela vaut la peine quand les couleurs sont l'essentiel et que la forme est accessoire ; quand la forme est l'essentiel, mettez la forme dans le modèle et laissez les variantes nommer des couleurs.

**Un modèle n'a pas besoin d'être une texture du tout.** Une carte n'est servie au jeu que lorsque son chemin se termine par `.png` : un modèle à `textures/blocks/ore_template.json` est donc invisible pour le jeu et n'existe que pour être étendu, tandis qu'un modèle à `textures/blocks/ore_template.png.json` répondrait aussi aux demandes de `ore_template.png`. Nommez une forme partagée sans le `.png` et personne ne pourra la demander par accident.

**Un modèle peut être une vraie image plutôt qu'une carte.** Faites pointer `extends` vers un PNG que fournit n'importe quel pack ou le jeu lui-même, et la palette change de sens : les clés deviennent les couleurs déjà présentes dans cette image, les valeurs les couleurs à y substituer. Rien n'est tracé et aucune `rows` n'est écrite : un pack peut donc recolorer une texture vanilla ou de mod là où elle se trouve :

```json
{
  "extends": "minecraft:textures/blocks/coal_ore.png",
  "palette": {
    "#3F3F3F": "#C4353F",
    "#343434": "#8E2029",
    "#373737": "#A32A33",
    "#454545": "#DE5F68"
  }
}
```

C'est un minerai de rubis dans la propre pierre de vanilla : les quatre tons de mouchetures sont remplacés et tous les autres pixels restent tels quels. Une couleur que l'image ne contient pas ne correspond simplement jamais, et la taille vient de l'image à moins que vous n'en nommiez une, qui doit alors concorder.

`extends` préfère une carte de pixels : il cherche d'abord la carte à ce chemin et ne se rabat sur l'image que si aucun pack n'en fournit. Un nom qui n'est ni l'un ni l'autre est signalé au lieu d'être dessiné vide. Construire sur une image est un travail côté client, puisque ce sont les ressources du jeu qui sont lues : un serveur dédié ne le fait donc jamais.

**Un modèle peut être teinté au lieu d'être repeint.** `tint` nomme deux couleurs et recolore tout ce que la carte hérite le long du dégradé entre elles. La luminosité de chaque couleur héritée est sa position sur ce dégradé : le noir tombe sur `from`, le blanc sur `to`, et chaque ton intermédiaire est mélangé en proportion. La transparence est laissée intacte. Un modèle en niveaux de gris et deux couleurs forment ainsi une variante complète :

```json
{
  "extends": "mypack:textures/items/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` peut être omis, auquel cas il vaut noir et la teinte devient une simple multiplication, de même forme qu'un `tintindex` au moment du rendu. La différence est que celle-ci est dessinée une fois dans le PNG puis mise en cache : elle ne coûte rien par image et atteint une texture que rien ne teinte, mais elle ne peut pas non plus suivre un biome comme le font `grass` ou `foliage`.

Le modèle reste une carte ordinaire : ouvrez-le, regardez-le, et il s'affiche dans le gris qu'il est. Les deux couleurs acceptent `#RRGGBB`, `#AARRGGBB` ou un `0x` initial, et une valeur qui n'est aucun des trois laisse la carte non dessinée au lieu de la dessiner dans la mauvaise couleur. Une teinte s'hérite comme tout le reste et la première rencontrée en remontant la chaîne l'emporte : la teinte propre à une variante prime donc sur celle qu'elle étend. Elle fonctionne aussi sur un modèle image, où elle s'exécute après les remplacements de couleurs de la palette.

**Une teinte est un dégradé entre deux couleurs**, elle ne convient donc qu'à une texture dont les tons s'y alignent. Une forme à deux régions sans rapport, la pierre d'un minerai et ses mouchetures, n'en est pas une, et demande plutôt que sa palette soit écrite en entier.

**Savoir ce que signifient les caractères d'un modèle** est la partie délicate quand on en étend un, et c'est à cela que sert le bloc `notes` ci-dessus : un caractère pour une courte ligne, hérité comme l'est la palette et jamais dessiné. Annotez les caractères d'un modèle et celui qui l'étend saura lesquels surcharger.

`/rdpl pixelmap <namespace:path>` indique alors ce qu'une carte a réellement produit, ce qui est le moyen fiable d'écrire une variante sans ouvrir chaque fichier de la chaîne :

```
oretest:textures/blocks/ruby_ore.png is 16x16
  built from oretest:textures/blocks/ruby_ore.png.json
  built from oretest:textures/blocks/gem_ore.png.json
  rows come from oretest:textures/blocks/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  ore body, most of every lump
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  ore shadow, the darkest tone
  a  #747474  86 pixel(s)  set by gem_ore.png.json   stone, the commonest tone
```

Chaque caractère est listé avec sa couleur, le nombre de pixels qu'il couvre, le fichier de la chaîne qui l'a défini et ce que ce fichier dit de son rôle. Le chemin peut être donné sous sa forme courte, `mypack:blocks/panel`, ou en entier. Un caractère affichant 0 pixel est un caractère que la palette nomme et que les rangées n'utilisent jamais, ce qui est généralement une faute de frappe dans une rangée.

**Les images dessinées sont conservées sur le disque** dans `rdploader/pixelmap-cache`, dans un dossier par namespace et nommées d'après la texture, avec en fin de nom un hachage de sa source. Le hachage couvre toute la chaîne, la carte elle-même et chaque modèle au-dessus d'elle : modifier un modèle change donc l'empreinte de chaque variante qui en hérite, et toutes sont redessinées. Quand une carte est redessinée, ses anciens fichiers sont balayés.

Le dossier est aussi parcouru à chaque analyse des packs, et toute image dont plus aucun pack ne fournit la carte est supprimée, ainsi que tout dossier resté vide. Renommez une texture, retirez un pack, supprimez une carte, et son image en cache disparaît avec elle au lieu de s'attarder indéfiniment. Supprimer tout le dossier ne coûte que le temps de tout redessiner, et il est ignoré lors de l'analyse des packs : il n'est donc jamais pris pour un pack.

Un PNG l'emporte toujours. Si `panel.png` et `panel.png.json` existent tous deux, le PNG est servi et la carte n'est jamais dessinée : une texture générée peut donc être remplacée plus tard par une texture peinte sans rien changer à ce qui y pointe.

**Personne n'a à écrire ces fichiers à la main.** Le dépôt fournit des scripts pour tout l'aller-retour dans [`pixelmap/`](https://github.com/tgstyle/MCT-Resource-Data-Pack-Loader/tree/1.12.2-1.0-Release/pixelmap) : `png_to_pixelmap.py` transforme un PNG en carte, `convert_pack.py` le fait pour chaque texture d'un pack, et `verify_pack.py` dessine les cartes d'un pack converti et les compare aux PNG dont elles proviennent, de sorte qu'une conversion peut être validée avant de mettre les originaux de côté.

### Pièges à connaître

*modèles, états de bloc et textures*

**Un état de bloc qui nomme un modèle vanilla brut hérite aussi des textures de vanilla.** `normal_torch`, `ladder`, `wooden_door_*` et `wheat_stage*` portent tous leurs propres textures : un bloc qui pointe vers l'un d'eux obtient l'aspect de vanilla quoi que vous écriviez dans l'état de bloc. Les modèles parents tels que `cube_all`, `cross` et `block/crop` prennent leurs textures dans l'état de bloc et se comportent bien, tout comme les parents de porte, de trappe et de portillon énumérés sous [Portes, trappes et portillons](#portes-trappes-et-portillons).

**`forge_marker: 1` ne gère pas le multipart.** Un état de bloc de vigne doit être un multipart vanilla pur, avec les textures intégrées au modèle plutôt que transmises.

**Les noms viennent du fichier de langue, et un bloc en veut DEUX.** Un bloc ou un objet affiche une clé brute tant que `lang/en_us.lang` ne lui en donne pas une. L'objet que vous tenez et placez est indexé par le nom de registre du bloc suivi de la variante, `tile.mypack:ruby_ore.ruby_ore.name=Ruby Ore`, et c'est celui dont se souviennent la plupart des packs. Le BLOC lui-même est indexé par le seul nom de registre, `tile.mypack:ruby_ore.name=Ruby Ore`, et c'est ce que lit tout ce qui demande son nom au bloc placé — le titre de l'écran d'un conteneur, entre autres. Écrivez les deux, sinon l'objet s'affiche correctement en main alors que l'écran qu'il ouvre a un titre vide.

**Les types à variante unique se nomment deux fois.** Un bloc qui peut contenir plusieurs variantes est indexé par son seul nom de registre, comme ci-dessus. Un bloc dont toute la métadonnée va à sa forme ajoute après lui le nom de la variante : une porte définie dans `blocks/my_door.json` avec une variante unique appelée `my_door` est donc `tile.mypack:my_door.my_door.name=My Door`. Cela couvre `door`, `trapdoor`, `fence_gate`, `banner`, `stairs`, `ladder`, `torch`, `crop`, `cane`, `sapling` et `vine`. Quand un tel type a un objet propre, comme une porte et une bannière, il veut la même clé une seconde fois sous `item.` plutôt que `tile.`.

## Faire en sorte que vanilla traite correctement votre bloc

*blocs et objets*

Vanilla teste ses propres blocs par identité en une douzaine d'endroits : un bloc de pack qui devrait manifestement fonctionner ne fonctionne donc souvent pas. Deux clés y remédient.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "meta": 0, "hardness": 0.6 } }
}
```

**`plantTypes`** énumère les types de plantes Forge que votre bloc accepte, de sorte que pousses, cultures et fleurs puissent y être plantées.

**`behavesAs`** fait traiter votre bloc par vanilla comme l'un des siens :

| Valeur    | Rôle                                                                                                                     |
| --------- | ------------------------------------------------------------------------------------------------------------------------ |
| `till`    | Une houe le transforme en terre labourée                                                                                 |
| `path`    | Une pelle le transforme en chemin de terre                                                                               |
| `bush`    | Fleurs, herbe et pousses peuvent y être plantées et y rester, comme sur la terre. Identique à `plains` dans `plantTypes` |
| `animals` | Les animaux y apparaissent à la lumière, comme sur l'herbe                                                               |

### Boucliers contre les apparitions et la météo

Un bloc peut empêcher les mobs d'apparaître autour de lui, tenir la météo à l'écart du sol qui l'entoure, ou les deux.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "meta": 0, "hardness": 2.0 } }
}
```

**`blocksSpawns`** arrête les apparitions naturelles dans un cube autour du bloc, à `radius` blocs dans toutes les directions, dessus et dessous compris. Les générateurs, les œufs d'apparition, les commandes et la reproduction fonctionnent toujours. Il agit dès que le bloc est posé et s'arrête quand il est cassé.

| Clé        | Valeur                         | Défaut    | Rôle                                                                                                      |
| ---------- | ------------------------------ | --------- | --------------------------------------------------------------------------------------------------------- |
| `radius`   | 1 à 128                        | 32        | Portée du bloc                                                                                            |
| `mobs`     | `hostile`, `passive`, `all`    | `hostile` | Quels mobs sont arrêtés : les monstres, tout le reste, ou les deux                                        |
| `entities` | liste d'identifiants d'entités | aucun     | N'arrête que ceux-ci, toujours dans `mobs`. Un identifiant inconnu est consigné dans le journal et ignoré |

**`blocksWeather`** garde la pluie et la neige hors de chaque colonne à moins de `radius` blocs en largeur, à toute hauteur. Aucune neige ne s'y dépose, y compris la neige saisonnière, l'eau ne gèle pas, les chaudrons ne se remplissent pas et la foudre ne frappe pas. Les joueurs avec RDPL n'y voient ni pluie ni neige tomber et n'entendent pas la pluie. La neige déjà au sol fond toujours. Une dimension dotée de son propre rendu météo y dessine tout de même sa pluie.

| Clé      | Valeur  | Défaut | Rôle                            |
| -------- | ------- | ------ | ------------------------------- |
| `radius` | 1 à 128 | 32     | Portée en blocs dans la largeur |

[Sommaire](../../HOWTO.md#français) · [← Précédent](02-how-packs-work.md) · [Suivant →](03-blocks-and-items-2.md)
