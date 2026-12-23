[Sommaire](../../HOWTO.md#français) · [← Précédent](02-how-packs-work.md) · [Suivant →](03-blocks-and-items-2.md)

# Blocs et objets

## Blocs

*blocs et objets*

`<namespace>/blocks/*.json`

Chaque clé à l'intérieur de `variants` est un bloc, enregistré sous le namespace du pack : un fichier contenant `ruby_ore` et `deep_ruby_ore` enregistre `mypack:ruby_ore` et `mypack:deep_ruby_ore`, qui partagent chaque réglage que le fichier écrit en dehors de `variants`. Le nom du fichier n'est qu'un regroupement.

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
  "explosionResistanceDivisor": 1.0,
  "modelBlock": "minecraft:stone",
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
  "growth": { "stages": 8, "growth": 10 },
  "sapling": { "log": "mypack:ruby_log", "leaves": "mypack:ruby_leaves" },
  "portal": { "dimension": "mypack:ruby_world" },
  "container": { "rows": 3, "columns": 9 },
  "bell": { "swing": true, "sound": "minecraft:block.note_block.bell" },
  "randomTick": { "becomes": "mypack:cooled_rock", "chance": 0.05, "sound": "minecraft:block.fire.extinguish" },
  "detector": "gate_sensor",
  "detectorOnPlace": true,
  "variants": {
    "ruby_ore": {
      "hardness": 3.0,
      "resistance": 5.0,
      "light": 0,
      "harvestLevel": 2,
      "rarity": "rare",
      "maxSize": 64,
      "tags": ["forge:ores/ruby", "forge:ores"],
      "drops": [
        { "block": "mypack:ruby", "amount": { "min": 1, "max": 2 }, "bonusChance": [1, 2] }
      ]
    },
    "deep_ruby_ore": {
      "hardness": 4.5,
      "resistance": 8.0,
      "light": 3
    }
  }
}
```

### Types

*blocs*

| Type         | Ce que vous obtenez                                                                                                                                                                                                                                                                                   |
| ------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`      | Un bloc simple. Utilisé quand `type` est absent                                                                                                                                                                                                                                                       |
| `ore`        | Laisse autre chose que lui-même, avec fortune et toucher de soie                                                                                                                                                                                                                                      |
| `falling`    | Tombe comme le sable ou le gravier                                                                                                                                                                                                                                                                    |
| `slab`       | Bas, haut et double, et deux d'entre eux fusionnent en main                                                                                                                                                                                                                                           |
| `stairs`     | Angles et pentes gérés pour vous                                                                                                                                                                                                                                                                      |
| `fence`      | Se raccorde à ses voisins, et aux barrières d'autres mods                                                                                                                                                                                                                                             |
| `pane`       | Se raccorde comme les vitres                                                                                                                                                                                                                                                                          |
| `wall`       | Se raccorde comme les murets de pierre, avec la forme du poteau                                                                                                                                                                                                                                       |
| `door`       | Haute de deux blocs, s'ouvre à la main et répond à la redstone                                                                                                                                                                                                                                        |
| `trapdoor`   | Un battant articulé sur le haut ou le bas d'un bloc, ouvert à la main ou par la redstone                                                                                                                                                                                                              |
| `fence_gate` | Un portillon dans une ligne de barrières, ouvert à la main ou par la redstone, et abaissé là où il rencontre un muret                                                                                                                                                                                 |
| `banner`     | Une bannière sur un poteau ou contre un mur, seize rotations debout, portant votre propre motif                                                                                                                                                                                                       |
| `ladder`     | Escaladable, posée contre un mur                                                                                                                                                                                                                                                                      |
| `torch`      | Pose au mur et au sol, avec une particule. Émet la `light` de la variante telle qu'écrite, donc une torche à `0` n'en donne aucune                                                                                                                                                                    |
| `portway`    | S'ajoute à la liste d'étapes de quiconque l'utilise et ouvre un menu pour se rendre à l'une d'elles, avec des limites, des coûts et des passages facultatifs. Haut d'un ou de deux blocs, et il peut se tourner vers le joueur. A une entité de bloc                                                  |
| `bell`       | Une cloche comme celle des villages du jeu : sonne quand on l'utilise sur son côté, par la redstone ou quand un projectile la frappe, oscille dans son cadre, et fait briller les pillards proches. Son état de bloc porte l'orientation et la façon dont elle est suspendue                          |
| `log`        | Pivote vers la face contre laquelle on la place, et porte le tag `minecraft:logs` pour que l'abattage d'arbres et Blast Plaster la traitent comme un tronc                                                                                                                                            |
| `pillar`     | Pivote vers la face contre laquelle on la place, comme `log`, mais ne porte pas le tag `minecraft:logs`, si bien que l'abattage d'arbres et Blast Plaster le laissent tranquille                                                                                                                      |
| `carpet`     | Une fine couche haute d'un seizième de bloc, comme le tapis du jeu. Il ne peut pas se poser au-dessus du vide, et il se brise et lâche son objet quand le bloc dessous disparaît                                                                                                                      |
| `leaves`     | Se dégrade, se cisaille, se teinte et laisse une pousse, et porte le tag `minecraft:leaves`. Laissées `opaque`, elles s'affichent pleines, comme les feuilles rapides ; réglez `"opaque": false` pour voir à travers                                                                                  |
| `sapling`    | Pousse en arbre ou en l'une de vos structures                                                                                                                                                                                                                                                         |
| `crop`       | Pousse par étapes, laisse une graine et un produit, graines de blé et blé pour celui que le fichier omet ; avec `tall`, haute de plusieurs blocs                                                                                                                                                      |
| `flower`     | Une plante d'un bloc debout sur un sol ; avec `tall`, haute de plusieurs blocs, posée d'un seul coup                                                                                                                                                                                                  |
| `cane`       | Pousse vers le haut en colonne, comme les roseaux ou le cactus                                                                                                                                                                                                                                        |
| `vine`       | Grimpe et pend sur les côtés des blocs. Avec `growth` elle descend jusqu'à `maxHeight` et, avec `spread`, gagne latéralement les murs voisins ; sans lui, elle reste comme posée                                                                                                                      |
| `portal`     | Envoie tout ce qui y entre vers une autre dimension                                                                                                                                                                                                                                                   |
| `container`  | Contient un inventaire qu'un joueur peut ouvrir, de n'importe quelle taille, et peut se remplir seul depuis une table de butin à sa première ouverture. S'affiche comme un bloc ordinaire ou comme un coffre, selon ce que demande le pack. Sans objet `container`, il contient trois rangées de neuf |

### Clés de fichier

*blocs*

| Clé                             | Requis                                 | Valeur                                                           | Défaut                                                                                                               | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------------------------- | -------------------------------------- | ---------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`                      | oui, sauf si `compressable` nomme `of` | objet associant nom de variante et variante                      |                                                                                                                      | Un bloc par entrée. La clé est son nom de registre, et nomme son état de bloc, ses modèles, ses textures et sa clé de langue                                                                                                                                                                                                                                                                                                                                                                                                  |
| `type`                          | non                                    | l'un des types ci-dessus                                         | `basic`                                                                                                              | La forme que prend le bloc                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `material`                      | non                                    | l'un des [matériaux de bloc](11-reference.md#listes-de-valeurs)  | `rock`; `banner`: `wood`                                                                                             | Le bloc fait ce que faisait ce matériau sur 1.12.2 : s'il laisse quelque chose quand on le casse à la main, comment les pistons le traitent, si la lave l'enflamme, si un liquide qui coule l'emporte et si un bloc posé le remplace. Un `log` est toujours `wood`, `leaves` toujours `leaves`, une `vine` `vine`, une `torch` ou `ladder` `circuits`, un `crop` `plants`, et `stairs` et un `wall` se comportent comme leur `modelBlock`                                                                                     |
| `soundType`                     | non                                    | l'un des [types de son](11-reference.md#listes-de-valeurs)       | `stone` ; `wood` pour un `log`, `plant` pour `leaves` et un `crop`, celui du `modelBlock` pour `stairs` et un `wall` | Bruits de pas, de casse et de pose                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `mapColor`                      | non                                    | l'une des [couleurs de carte](11-reference.md#listes-de-valeurs) | selon le matériau                                                                                                    | Son apparence sur une carte                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `harvestTool`                   | non                                    | `pickaxe`, `axe`, `shovel`, `hoe`, `sword`                       | `pickaxe`                                                                                                            | L'outil qui le récolte, écrit pour vous dans les tags `mineable` du jeu ; `sword` va dans `resourcedatapackloader:mineable/sword`, que minent les outils `sword` propres à un pack. Pour les butins, cela ne compte que sur un matériau qui exige un outil. Comme sur 1.12.2, une pioche mine aussi `rock`, `iron` et `anvil` à pleine vitesse, et une hache `wood`, `plants` et `vine`. Tout autre nom, comme `shears`, est consigné et omis                                                                                 |
| `harvestToolLevel`              | non                                    | 0 à 4                                                            | `0`                                                                                                                  | 0 bois, 1 pierre, 2 fer, 3 diamant, 4 netherite, écrit pour vous dans les tags `needs_*_tool`. Un bloc `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab` ou `wall` l'ignore et prend le `harvestLevel` de la variante, comme sur 1.12.2                                                                                                                                                                                                                                                        |
| `silkHarvest`                   | non                                    | booléen                                                          | `true`                                                                                                               | Si le toucher de soie rend le bloc lui-même. `true` : il le rend. `false` : il ne le rend pas, et le bloc se lâche comme sans toucher de soie                                                                                                                                                                                                                                                                                                                                                                                 |
| `opensWith`                     | non                                    | id d'objet                                                       | aucun                                                                                                                | Fait du bloc un coffre verrouillé : le casser laisse le bloc lui-même, et un clic droit avec l'objet nommé en consomme un, joue le son de casse du bloc, verse la liste `drops` de la variante et retire le bloc. Tout autre clic affiche dans la barre d'action la ligne `block.<pack>.<block>.locked` des fichiers de langue                                                                                                                                                                                                |
| `openSound`                     | non                                    | nom de son                                                       | le son de casse                                                                                                      | Ce qu'un coffre verrouillé joue à l'ouverture à la place de son son de casse. Un nom 1.12.2 est toujours lu, voir [noms de sons](11-reference.md#listes-de-valeurs)                                                                                                                                                                                                                                                                                                                                                           |
| `expDrop`                       | non                                    | objet avec `min` et `max`                                        | aucun                                                                                                                | Expérience lâchée quand un joueur casse le bloc, ou qu'un mob de pack qui collecte l'expérience le creuse ; les pistons, l'eau et les explosions n'en lâchent pas. Toucher de soie ne l'enlève que quand `silkHarvest` vaut `true`                                                                                                                                                                                                                                                                                            |
| `creativeTab`                   | non                                    | nom d'onglet                                                     | aucun                                                                                                                | L'onglet où il apparaît, voir [Onglets créatifs](03-blocks-and-items-2.md#onglets-créatifs)                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `renderLayer`                   | non                                    | `solid`, `cutout`, `cutout_mipped`, `translucent`                | selon le type                                                                                                        | Comment il est dessiné. Par défaut, `cutout_mipped` pour `pane` et pour `leaves`, `cutout` pour `sapling`, `flower`, `crop`, `cane`, `vine`, `ladder`, `torch`, `door`, `trapdoor` et `bell`, `translucent` pour `portal`, sinon `solid` (ou `cutout` si `opaque` vaut false). Cela vaut aussi pour un modèle que vous fournissez vous-même ; une valeur que vous indiquez l'emporte                                                                                                                                          |
| `opaque`                        | non                                    | booléen                                                          | `true`                                                                                                               | `true` : il bloque entièrement la vue et la lumière. `false` : il ne la bloque pas entièrement. Par défaut `false` pour un conteneur à modèle de coffre ; de même pour `sapling`, `flower`, `crop`, `cane` et `vine`                                                                                                                                                                                                                                                                                                          |
| `fullCube`                      | non                                    | booléen                                                          | comme `opaque`                                                                                                       | `true` : il remplit tout son espace. `false` : il ne le remplit pas                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `lightOpacity`                  | non                                    | 0 à 255                                                          | `255` si opaque, sinon `0`                                                                                           | Quelle quantité de lumière il absorbe : 15 ou plus l'arrête entièrement, et `0` laisse passer la lumière du soleil directement. Un `slab` garde la valeur propre au jeu, et un conteneur à modèle de coffre laisse passer la lumière                                                                                                                                                                                                                                                                                          |
| `slipperiness`                  | non                                    | flottant                                                         | `0.6`                                                                                                                | La glace vaut `0.98`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `flammability`                  | non                                    | entier                                                           | `0`                                                                                                                  | La facilité avec laquelle le feu le consume                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `fireSpread`                    | non                                    | entier                                                           | `0`                                                                                                                  | La facilité avec laquelle le feu s'en propage                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `enchantPower`                  | non                                    | nombre de 0 à 15                                                 | `0`                                                                                                                  | Puissance que ce bloc ajoute à une table d'enchantement quand il se trouve dans l'anneau autour de la table, comme le font les bibliothèques. Une bibliothèque vaut `1` ; la table ne lit jamais plus de 15 de puissance au total                                                                                                                                                                                                                                                                                             |
| `explosionResistanceDivisor`    | non                                    | flottant                                                         | `1.0`                                                                                                                | Divise la `resistance` de chaque variante face aux explosions                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `modelBlock`                    | non                                    | nom de bloc                                                      | `minecraft:stone`                                                                                                    | Bloc dont le modèle est emprunté quand le vôtre ne livre ni texture ni modèle propre                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `itemModel`                     | non                                    | `state`, `item`                                                  | `state`                                                                                                              | `state` suit l'état de bloc, `item` cherche son propre fichier, `models/item/<name>.json`                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `tint`                          | non                                    | `biome`, `none`, ou une couleur hexadécimale                     | aucun                                                                                                                | Nécessite un `tintindex` dans le modèle pour s'afficher                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `plantTypes`                    | non                                    | liste de [types de plantes](11-reference.md#listes-de-valeurs)   | aucun                                                                                                                | Ce qui peut être planté dessus                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `needsOxygen`                   | non                                    | `true`, `false`                                                  | `true`                                                                                                               | true par défaut ; false garde le bloc intact sur les planètes Ad Astra sans oxygène                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `behavesAs`                     | non                                    | liste de `till`, `path`, `bush`, `animals`                       | aucun                                                                                                                | Comportements vanilla à adopter                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `blocksSpawns`                  | non                                    | objet avec `radius`, `mobs`, `entities`                          | aucun                                                                                                                | Les apparitions naturelles de mobs dans un rayon de `radius` autour de ce bloc sont arrêtées. Voir [Boucliers contre les apparitions et la météo](#boucliers-contre-les-apparitions-et-la-météo)                                                                                                                                                                                                                                                                                                                              |
| `blocksWeather`                 | non                                    | objet avec `radius`                                              | aucun                                                                                                                | La pluie et la neige s'arrêtent dans les colonnes à moins de `radius` de ce bloc. Voir [Boucliers contre les apparitions et la météo](#boucliers-contre-les-apparitions-et-la-météo)                                                                                                                                                                                                                                                                                                                                          |
| `bounds`                        | non                                    | liste de six nombres, 0 à 1                                      | bloc entier                                                                                                          | Le contour que vous visez, sous la forme `[x1, y1, z1, x2, y2, z2]`, et la boîte de collision aussi, sauf si `collision` en fixe une autre                                                                                                                                                                                                                                                                                                                                                                                    |
| `collision`                     | non                                    | `false`, ou une liste de six nombres, 0 à 1                      | celui du bloc                                                                                                        | Ce contre quoi les entités butent et sur quoi elles se tiennent, sous la forme `[x1, y1, z1, x2, y2, z2]`. `false` : elles passent au travers. Une boîte ou une valeur non valide est signalée dans le journal et ignorée                                                                                                                                                                                                                                                                                                     |
| `speedFactor`                   | non                                    | nombre, 0 ou plus                                                | `1`                                                                                                                  | À chaque tick passé sur le bloc, la vitesse de l'entité est multipliée par cette valeur. En dessous de `1` elle ralentit, au-dessus elle accélère                                                                                                                                                                                                                                                                                                                                                                             |
| `jumpFactor`                    | non                                    | nombre, 0 ou plus                                                | `1`                                                                                                                  | Multiplie le saut d'un mob ou d'un joueur qui saute depuis le bloc. `0` empêche de sauter                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `requires`                      | non                                    | liste d'ids de mods ou de namespaces de packs                    | aucun                                                                                                                | Le fichier est ignoré sauf si tous sont présents                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `particle`                      | torch seul                             | `none`, `flame`, `colored`                                       | `flame`                                                                                                              | La particule au-dessus d'une torche                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `particleColor`                 | torch seul                             | couleur hexadécimale                                             | `FFFFFF`                                                                                                             | Utilisée quand `particle` vaut `colored`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `smoke`                         | torch seul                             | booléen                                                          | `true`                                                                                                               | `true` : elle fume. `false` : elle ne fume pas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `leafSapling`                   | leaves seul                            | nom de bloc                                                      | aucun                                                                                                                | La pousse qu'elles laissent                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `leafSaplingChance`             | leaves seul                            | entier                                                           | `5`                                                                                                                  | Probabilité en pourcentage, de 0 à 100, qu'une feuille cassée laisse tomber la pousse. Plus elle est haute, plus souvent elle tombe, et chaque niveau de fortune ajoute 2.                                                                                                                                                                                                                                                                                                                                                    |
| `seed`                          | crop seul                              | nom d'objet                                                      | `minecraft:wheat_seeds`                                                                                              | L'objet qui la plante, et ce que laisse une culture immature                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `produce`                       | crop seul                              | nom d'objet                                                      | `minecraft:wheat`                                                                                                    | Ce que donne la récolte                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `maxAge`                        | crop seul                              | entier                                                           | `7`                                                                                                                  | Le nombre d'étapes de croissance                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `growth`                        | plants seul                            | objet                                                            | aucun                                                                                                                | Voir [Croissance](#croissance)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `tall`                          | crop, flower                           | objet                                                            | aucun                                                                                                                | Haute de plusieurs blocs. Voir [Plantes hautes](#plantes-hautes)                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `sapling`                       | sapling seul                           | objet                                                            | aucun                                                                                                                | Voir [Pousses](#pousses)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `portal`                        | portal seul                            | objet                                                            | aucun                                                                                                                | Voir [Portails et passages](06-the-world-1.md#portails-et-passages)                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `container`                     | container seul                         | objet                                                            | aucun                                                                                                                | Voir [Conteneurs](#conteneurs)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `portway`                       | portway uniquement                     | objet                                                            | aucun                                                                                                                | Voir [Relais](#relais)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `bell`                          | bell seul                              | objet                                                            | aucun                                                                                                                | Voir [Cloches](#cloches)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `tagged`                        | non                                    | `true` ou `false`                                                | `true`                                                                                                               | Seulement pour `log` : `false` laisse le bloc hors du tag `minecraft:logs`, ce que fait `pillar`                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `weight`                        | non                                    | nombre à partir de 0                                             | aucun                                                                                                                | Poids porté de l'objet du bloc, dans l'unité des fichiers de poids. L'emporte sur chaque entrée des fichiers de poids. Voir [Poids des objets](04-crafting-loot-and-trade.md#poids-des-objets)                                                                                                                                                                                                                                                                                                                                |
| `contactDamage`                 | non                                    | objet                                                            | aucun                                                                                                                | Blesse les créatures vivantes qui se tiennent sur le bloc, comme le fait le bloc de magma vanilla : `amount` dégâts (`1.0`, 0 et plus) de `damageType` (`hot_floor`) toutes les `every` ticks (`20`, au moins 1). Les fluides utilisent à la place leurs clés `creatures`                                                                                                                                                                                                                                                     |
| `contactDamage.skipsFireImmune` | non                                    | booléen                                                          | `true`                                                                                                               | `true` épargne les dégâts à une créature immunisée au feu. `false` la blesse aussi                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `contactDamage.sneakSafe`       | non                                    | booléen                                                          | `false`                                                                                                              | `true` épargne les dégâts à un joueur accroupi. `false` le blesse aussi                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `randomTick`                    | non                                    | objet                                                            | aucun                                                                                                                | Le bloc devient un autre bloc lors de son propre tick aléatoire. `becomes` est l'état de bloc qu'il devient (obligatoire), `chance` la probabilité par tick aléatoire (`0` à `1`, défaut `1`) et `sound` un son joué au bloc quand il change (aucun par défaut). Le `randomTickSpeed` du monde doit être supérieur à 0. Vaut pour les blocs simples et les types bâtis dessus, pas pour les plantes, les fluides ni les autres types qui ont leur propre tick. Un bloc avec `spreadsOnto` continue de se répandre comme avant |
| `detector`                      | non                                    | nom, comme `gate_sensor`                                         | aucun                                                                                                                | Fait signaler au bloc les changements de redstone. Il reçoit un état de bloc `powered`, qui s'allume et s'éteint à mesure que la puissance redstone l'atteint puis le quitte, et déclenche un événement `detector_change`. Ne vaut que pour les blocs `basic`, `ore` et `container`. Sinon RDPL journalise une erreur et ignore `detector`                                                                                                                                                                                    |
| `detectorOnPlace`               | non                                    | booléen                                                          | `false`                                                                                                              | Seulement avec `detector`. `true` : poser le bloc déclenche aussi `detector_change`, alimenté ou non. `false` : il ne se déclenche qu'ensuite, lorsque sa puissance change                                                                                                                                                                                                                                                                                                                                                    |

Un bloc avec `detector` signale les changements de redstone aux scripts, sous forme d'[événement `detector_change`](09-control-1.md#événements-de-script). Son état `powered` est sauvegardé avec le monde, donc un redémarrage ne perd rien. Les deux états s'affichent avec la variante que le fichier d'états de bloc nomme déjà, et le modèle est le même pour chacun, si bien que l'état de bloc n'a pas besoin de variantes `powered`. Un détecteur posé à côté d'une puissance redstone l'enregistre comme alimenté sans déclencher d'événement, sauf si `detectorOnPlace` vaut `true`. Ajouter `detector` à des blocs déjà posés les charge non alimentés, et ils signalent leur changement à leur prochaine mise à jour de voisinage. Retirer `detector` d'un pack charge chaque détecteur comme le bloc simple, sans son état `powered`.

### Couches compressées

*blocs*

`compressable` empile des couches sur la première variante d'un fichier de bloc. Cette variante est la couche 0, et chaque fichier ne produit qu'un seul jeu de couches. La couche n est son propre bloc `<name>_compressed_<n>`, avec n de 1 à 20. La dureté et la résistance augmentent à chaque couche, chaque couche laisse le bloc lui-même comme butin, et l'outil et le son viennent de la base.

Chaque couche reçoit aussi le tag d'objet et de bloc `c:compressed/<name>/<n>x`, et une texture plus sombre que la couche inférieure, avec un cadre qui grandit. Une base qui brûle donne à chaque couche dix fois le temps de combustion de la couche en dessous. Le temps de combustion s'arrête à 2147483647.

Un bloc `container` ou un bloc avec `detector` ne peut pas servir de base, car les couches sont des blocs simples, sans l'un ni l'autre. RDPL signale une erreur dans le journal et ne crée aucune couche pour lui.

Un fichier sans bloc propre peut compresser un objet à la place, avec `item`. La couche 0 est alors un bloc que RDPL crée, `<name>_compressed_0` : neuf de l'objet la fabriquent, et elle se défait en neuf. Sa texture est celle de l'objet lui-même sur un fond de la couleur de l'objet, assombrie. Comme dans Additional Compression, la couche 0 a une dureté de 6 et brûle dix fois plus longtemps qu'un objet, et les tags commencent à `1x` pour la couche 0.

Pour dessiner les couches vous-même, fournissez un PNG à l'endroit où RDPL en dessinerait un : `assets/<namespace>/textures/block/<name>_compressed_<n>.png`, où `<namespace>` est l'espace de noms du fichier et `<n>` le numéro de la couche. RDPL ne dessine que les couches que vos packs ne fournissent pas, vous pouvez donc remplacer une couche ou toutes. Pour garder l'assombrissement et le cadre de RDPL tout en partant d'une autre image, donnez plutôt au fichier une `texture` : chaque couche est alors construite à partir de celle-ci.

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
    "slate": { "hardness": 2.0 }
  },
  "compressable": { "layers": 9 }
}
```

| Clé       | Requis                              | Valeur                                | Défaut            | Rôle                                                                                                                                                                                                                                                                                                          |
| --------- | ----------------------------------- | ------------------------------------- | ----------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `layers`  | oui                                 | 1 à 20                                |                   | Nombre de couches à construire au-dessus de la couche 0. Si on le baisse plus tard, les blocs posés sont conservés ; les identifiants des couches retirées sont lus comme la couche la plus haute restante                                                                                                    |
| `of`      | seulement sans `variants` et `item` | `id`, par ex. `minecraft:cobblestone` | aucun             | Le bloc à compresser dans un fichier sans `variants` : un bloc d'un autre mod, un bloc vanilla ou un bloc défini par un pack                                                                                                                                                                                  |
| `item`    | seulement sans `variants` et `of`   | `id`, par ex. `minecraft:flint`       | aucun             | L'objet à compresser dans un fichier sans `variants` : un objet d'un autre mod ou un objet vanilla. La couche 0 est un bloc que RDPL crée à partir de neuf de ces objets                                                                                                                                      |
| `texture` | non                                 | chemin de texture                     | modèle de la base | La texture de base dont les couches sont construites, à la place de celle que RDPL lit dans le modèle de la base ou de l'objet                                                                                                                                                                                |
| `recipes` | non                                 | booléen                               | `true`            | `true` ajoute les recettes `<name>_compress_<n>` et `<name>_decompress_<n>` : neuf de la couche n-1 en grille 3x3 vers une de la couche n, et une vers neuf. Pour un `item`, `_compress_0` et `_decompress_0` transforment neuf objets en couche 0 et inversement. `false` n'en ajoute aucune des deux séries |

### Clés de variantes

*blocs*

| Clé             | Requis      | Valeur                               | Défaut             | Rôle                                                                                                                                                                                                               |
| --------------- | ----------- | ------------------------------------ | ------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `hardness`      | non         | flottant                             | `1.0`              | Le temps qu'il faut pour le casser. L'obsidienne vaut `50`, `-1` est incassable                                                                                                                                    |
| `resistance`    | non         | flottant                             | `5.0`              | Résistance aux explosions telle que la 1.12.2 la lit : le bloc garde les trois cinquièmes du chiffre, donc `10` donne le `6` de la pierre                                                                          |
| `light`         | non         | 0 à 15                               | `0`                | Lumière émise                                                                                                                                                                                                      |
| `harvestLevel`  | non         | 0 à 4                                | `0`                | Le niveau d'outil d'un bloc `basic`, `ore`, `container`, `portal`, `fence`, `pane`, `log`, `falling`, `slab` ou `wall`, à la place du `harvestToolLevel` du fichier. Les autres types suivent la valeur du fichier |
| `rarity`        | non         | `common`, `uncommon`, `rare`, `epic` | `common`           | Couleur du nom dans l'infobulle                                                                                                                                                                                    |
| `maxSize`       | non         | 1 à 64                               | `64`               | Taille de pile                                                                                                                                                                                                     |
| `tags`          | non         | liste d'ids de tags                  | aucun              | Tags de blocs et d'objets dans lesquels cette variante est écrite, comme `forge:ores/ruby` sur 1.20.1 ou `c:ores/ruby` sur 1.21.1. Les fichiers de tags sont générés pour vous                                     |
| `drops`         | non         | liste de butins                      | se laisse lui-même | Ce que donne sa destruction                                                                                                                                                                                        |
| `contactDamage` | non         | objet                                | celui du fichier   | Remplace le `contactDamage` du fichier pour cette variante ; `{ "amount": 0 }` le désactive                                                                                                                        |
| `container`     | non         | objet avec `rows` et `columns`       | celui du fichier   | Sur un bloc conteneur, la taille propre à cette variante. Voir [Conteneurs](#conteneurs)                                                                                                                           |
| `portal`        | portal seul | objet                                | celui du fichier   | Le portail propre à cette variante à la place de celui du fichier, écrit comme dans [Portails et passages](06-the-world-1.md#portails-et-passages). Le fichier a quand même besoin du sien                         |

**Les noms sont définitifs.** La clé d'une variante est écrite dans chaque monde sauvegardé qui la contient. La renommer plus tard transforme les blocs posés en air, à moins qu'un [renommage du registre](02-how-packs-work.md#renommages-du-registre) n'associe l'ancien nom au nouveau. Un fichier peut contenir autant de variantes qu'il le souhaite ; chacune est un bloc à part, et une clé `meta` d'un pack 1.12.2 est ignorée avec une note dans le journal.

### Butins

*blocs*

```json
{
  "drops": [
    { "block": "mypack:ruby", "amount": { "min": 1, "max": 3 }, "chance": 100, "guaranteed": true, "bonusChance": [1, 2, 3] },
    { "block": "minecraft:coal", "amount": 1, "chance": 25 },
    { "block": "minecraft:diamond", "weight": 1 },
    { "block": "minecraft:emerald", "weight": 4 },
    { "entity": "minecraft:silverfish", "amount": { "min": 1, "max": 2 }, "chance": 15 }
  ]
}
```

| Clé           | Requis        | Valeur                 | Défaut                                        | Rôle                                                                                                                                                                                                                                                                                                                                                    |
| ------------- | ------------- | ---------------------- | --------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | l'un des deux | nom de bloc ou d'objet |                                               | Ce qui est lâché                                                                                                                                                                                                                                                                                                                                        |
| `entity`      | l'un des deux | nom d'entité           |                                               | Une entité libérée quand le bloc se casse, au lieu d'un objet                                                                                                                                                                                                                                                                                           |
| `amount`      | non           | entier ou intervalle   | `1`                                           | Combien                                                                                                                                                                                                                                                                                                                                                 |
| `chance`      | non           | 0 à 100                | `100`, ou `0` quand `guaranteed` vaut `false` | La fréquence à laquelle le butin se produit                                                                                                                                                                                                                                                                                                             |
| `weight`      | non           | entier                 | `0`                                           | Au-dessus de zéro, l'entrée rejoint un groupe qui donne exactement un butin. Voir ci-dessous                                                                                                                                                                                                                                                            |
| `bonusChance` | non           | liste d'entiers        | aucun                                         | Liste de probabilités en pourcentage, une par niveau de fortune en commençant sans fortune. Chacune est la probabilité que le butin sorte une fois de plus, la même quantité à nouveau, tirée avec les mêmes dés que `chance`, si bien qu'il n'ajoute jamais plus d'un supplément. La dernière entrée vaut aussi pour les niveaux de fortune supérieurs |
| `guaranteed`  | non           | booléen                | `true`                                        | Raccourci hérité de `chance`. `true` vaut `100`, `false` vaut `0`                                                                                                                                                                                                                                                                                       |

Chaque entrée sans `weight` est décidée indépendamment, donc un bloc qui en a trois peut toutes les lâcher, ou aucune. Donnez un `weight` aux entrées et elles cessent d'être indépendantes : elles forment un groupe dont exactement un est choisi chaque fois que le bloc se casse, les probabilités étant proportionnelles aux poids. Ci-dessus, le diamant et l'émeraude partagent un groupe à un contre quatre, donc l'un des deux sort toujours et c'est l'émeraude quatre fois sur cinq, tandis que le rubis et le charbon sont décidés séparément et que le poisson d'argent est de nouveau une affaire à part. Les objets et les entités forment des groupes séparés, donc un objet pondéré et une entité pondérée ne se font pas concurrence.

Une entrée nommant une `entity` en libère une là où se tenait le bloc, orientée au hasard, et un mob reçoit son traitement d'apparition habituel pour la difficulté locale, donc il arrive avec l'équipement et les effets qu'il aurait eus. `amount` décide combien, `chance` à quelle fréquence, `weight` la place dans le groupe des entités. Cela se produit quand le bloc se casse, quelle que soit la manière dont il s'est cassé, donc une explosion ou un piston les libère tout comme le fait une pioche. `bonusChance` et la fortune ne signifient rien pour une entité et sont ignorés.

Un butin nommant à la fois un `block` et une `entity` utilise l'entité et le dit dans le journal.

Les butins sont écrits dans une table de butin générée, `loot_tables/blocks/<name>.json` sous le namespace du pack, sauf si le pack en livre une propre à ce chemin, auquel cas c'est le fichier du pack que le bloc utilise et `drops` n'est pas lu.

### Croissance

*blocs*

Pour `crop`, `flower`, `cane` et `vine`.

```json
{
  "growth": {
    "stages": 8,
    "spread": 1,
    "maxHeight": 3,
    "soil": ["minecraft:sand", "minecraft:red_sand"],
    "drop": "mypack:reed",
    "dropCount": 1,
    "needsSky": false,
    "needsWater": true,
    "waterRange": 2,
    "damage": false,
    "damageAmount": 1.0,
    "breaksNeighbors": false
  }
}
```

| Clé               | Requis | Valeur                              | Défaut             | Rôle                                                                                                                                                                                                                                                                                                                                                                              |
| ----------------- | ------ | ----------------------------------- | ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `produceCount`    | non    | entier, ou `{ "min": 0, "max": 2 }` | `1`                | Culture uniquement. Nombre d'objets de culture que donne une culture arrivée à maturité, tiré à chaque récolte. Un `min` à 0 peut ne rien donner. Les graines ne changent pas. Avec `tall` et `produceFrom: all`, chaque partie mûre fait aussi ce tirage                                                                                                                         |
| `stages`          | non    | entier                              | `16`               | Nombre de stades de croissance avant la maturité. Une liane tente de pousser lors d'un tick aléatoire sur ce nombre                                                                                                                                                                                                                                                               |
| `spread`          | non    | entier                              | `0`                | Liane uniquement. `0` ou `1` désactive la propagation latérale. Au-delà, une liane s'étend d'un bloc sur le côté seulement tant que moins de ce nombre de lianes identiques, elle comprise, se trouvent à deux blocs de côté et à un bloc au-dessus ou en dessous d'elle ; un nombre plus haut la laisse donc pousser plus dense. Elle ne va jamais plus loin que le bloc suivant |
| `maxHeight`       | non    | entier                              | `3`                | Canne et liane. Hauteur de la colonne, ou longueur sur laquelle une liane pend ; une liane à `1` ne pousse ni ne se propage                                                                                                                                                                                                                                                       |
| `soil`            | non    | liste de noms de blocs              | l'habituel du type | Ce sur quoi elle se tient                                                                                                                                                                                                                                                                                                                                                         |
| `drop`            | non    | nom d'objet                         | aucun              | Canne et liane. Ce qu'elle lâche une fois cassée ; une fleur se lâche elle-même                                                                                                                                                                                                                                                                                                   |
| `dropCount`       | non    | entier                              | `1`                | Canne et liane. Combien                                                                                                                                                                                                                                                                                                                                                           |
| `needsSky`        | non    | booléen                             | `false`            | `true` : ne pousse que là où le ciel est visible. `false` : le ciel n'est pas nécessaire                                                                                                                                                                                                                                                                                          |
| `needsWater`      | non    | booléen                             | `false`            | `true` : ne pousse qu'à proximité de l'eau. `false` : l'eau n'est pas nécessaire                                                                                                                                                                                                                                                                                                  |
| `waterRange`      | non    | entier                              | `1`                | À quelle distance cette eau peut se trouver                                                                                                                                                                                                                                                                                                                                       |
| `damage`          | non    | booléen                             | `false`            | `true` : blesse tout ce qui la touche. `false` : elle ne blesse pas                                                                                                                                                                                                                                                                                                               |
| `damageAmount`    | non    | flottant, en demi-cœurs             | `1.0`              | Gravité de la blessure                                                                                                                                                                                                                                                                                                                                                            |
| `breaksNeighbors` | non    | booléen                             | `false`            | `true` : casse les blocs posés à côté, comme le cactus. `false` : elle ne le fait pas                                                                                                                                                                                                                                                                                             |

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

**Comment elle se casse.** Une partie ne tient que sur la base ou sur la partie en dessous. Casser quoi que ce soit sous une partie la fait tomber, quelle qu'en soit la cause, et chaque partie laisse son butin selon sa propre règle, une fois. Avec `regrow` à `false`, un joueur qui casse une partie casse aussi la base ; une partie perdue autrement est refaite par la base. Casser en Créatif ne laisse rien. La poudre d'os utilisée sur n'importe quelle partie agit sur la base.

**Boîte et aspect.** Aucune partie n'a de collision. La base garde la boîte de culture de vanilla selon l'âge jusqu'à son premier âge de `rise`, puis c'est un bloc plein, et une partie est un bloc plein rétréci de deux pixels de chaque côté. Choisir le bloc sur une partie donne la graine, ou l'objet de la base sur une fleur. Les parties sont des blocs à part entière, et leurs états de bloc et leurs modèles sont générés à partir des textures nommées dans [Modèles, états de bloc et textures](#modèles-états-de-bloc-et-textures) : `<name>_part<n>_stage<age>` pour une culture, dessinée selon `age`, et `<name>_part<n>` pour une fleur, chacune se rabattant sur la texture de la base. Dessinez la tige sur la base et les parties du milieu, et l'épi sur celle du haut.

### Propagation

*blocs*

Pour les blocs `basic` et `ore`. Un bloc qui nomme les blocs sur lesquels il se propage se comporte comme l'herbe qui gagne la terre.

```json
{
  "spreadsOnto": ["minecraft:dirt", "minecraft:coarse_dirt"]
}
```

| Clé           | Requis | Valeur                 | Défaut | Rôle                                                                          |
| ------------- | ------ | ---------------------- | ------ | ----------------------------------------------------------------------------- |
| `spreadsOnto` | non    | liste de noms de blocs | aucun  | Blocs sur lesquels il se propage. Le premier est celui en lequel il redevient |

Le bloc reçoit des ticks aléatoires et suit l'herbe de vanilla. Là où la lumière au-dessus de lui vaut 9 ou plus, il fait quatre essais par tick sur un endroit au hasard, jusqu'à un bloc de chaque côté et de trois blocs en dessous à un au-dessus. L'endroit devient ce bloc s'il s'agit d'un bloc de la liste, si la lumière au-dessus de cet endroit vaut 4 ou plus et si le bloc qui s'y trouve bloque au plus 2 de lumière. Là où la lumière au-dessus de lui est inférieure à 4 et où le bloc au-dessus bloque plus de 2 de lumière, il redevient le premier bloc de la liste. `minecraft:dirt` désigne uniquement la terre simple et `minecraft:coarse_dirt` la terre stérile.

### Pousses

*blocs*

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin.

```json
{
  "sapling": {
    "soil": ["minecraft:grass_block", "minecraft:dirt"],
    "stages": 3,
    "chance": 5,
    "light": 9,
    "log": "mypack:ruby_log",
    "leaves": "mypack:ruby_leaves",
    "height": 5,
    "vines": false,
    "structure": "mypack:ruby_tree"
  }
}
```

Une `structure` remplace l'arbre généré par l'un de vos modèles, ce qui permet de construire ce qu'un générateur ne sait pas faire, et rien d'autre n'est à écrire dans le bloc. Indiquez-en plusieurs sous `structures` et la pousse en choisit une à chaque croissance, de sorte qu'un bois ne soit pas toujours le même arbre :

```json
{
  "sapling": {
    "structures": [
      { "structure": "mypack:ruby_tree", "weight": 3 },
      { "structure": "mypack:ruby_tree_tall", "weight": 1 }
    ]
  }
}
```

| Clé          | Requis | Valeur                 | Défaut                 | Rôle                                                                                                                                                                                                                    |
| ------------ | ------ | ---------------------- | ---------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `soil`       | non    | liste de noms de blocs | aucun                  | Ce sur quoi elle poussera                                                                                                                                                                                               |
| `stages`     | non    | entier                 | `2`                    | Stades de croissance avant de devenir un arbre                                                                                                                                                                          |
| `chance`     | non    | entier                 | `7`                    | Une chance sur N par tick aléatoire                                                                                                                                                                                     |
| `light`      | non    | 0 à 15                 | `9`                    | Niveau de lumière requis                                                                                                                                                                                                |
| `log`        | non    | nom de bloc            | `minecraft:oak_log`    | Bloc du tronc                                                                                                                                                                                                           |
| `leaves`     | non    | nom de bloc            | `minecraft:oak_leaves` | Bloc des feuilles                                                                                                                                                                                                       |
| `height`     | non    | entier                 | `4`                    | Hauteur du tronc                                                                                                                                                                                                        |
| `vines`      | non    | booléen                | `false`                | `true` : fait pendre des lianes depuis les feuilles. `false` : aucune liane ne pend                                                                                                                                     |
| `structure`  | non    | `namespace:name`       | aucun                  | Pousse en ce modèle au lieu d'un arbre généré                                                                                                                                                                           |
| `structures` | non    | liste                  | aucun                  | Plusieurs modèles en lesquels pousser, un seul étant choisi à chaque croissance. Chaque entrée s'écrit `{ "structure": "namespace:name", "weight": 3 }`, ou un simple nom pour des chances égales. Remplace `structure` |

**Croissance des arbres.** Donnez à la pousse une liste `trees` et elle ne dépose plus son arbre d'un seul bloc. Après ses propres étapes, elle commence un arbre qui pousse quelques blocs à la fois, jusqu'à la forme finale que vous listez. Chaque clé ci-dessous est facultative, et sans `trees` aucune n'est lue, donc la pousse fonctionne comme plus haut. Avec `trees` présent, `structure` et `structures` sont ignorées et le journal affiche un avertissement au chargement.

```json
{
  "sapling": {
    "stages": 2,
    "chance": 5,
    "light": 9,
    "trees": [
      { "structure": "mypack:oak_tall", "weight": 3, "turns": ["none", "half"], "mirrors": ["none", "leftright"] },
      { "vanilla": "minecraft:birch_sapling", "weight": 1 },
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
    { "vanilla": "minecraft:dark_oak_sapling" },
    { "own": true, "inSteps": true }
  ]
}
```

| Champ              | Valeur                                                 | Défaut                                                                                                                        | Rôle                                                                                                                                                                                     |
| ------------------ | ------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `structure`        | `namespace:name` d'un modèle                           | aucun                                                                                                                         | La forme finale est le modèle, centré sur la pousse comme une `structure` plus haut, puis reflété et tourné autour de sa colonne centrale. Le tronc doit reposer sur cette colonne       |
| `turns`, `mirrors` | listes, comme les `turns` et `mirrors` d'une empreinte | `none` seulement                                                                                                              | Choisies une fois au départ de l'arbre. Seule une entrée `structure` les lit ; ailleurs elles journalisent un avertissement                                                              |
| `vanilla`          | `minecraft:<name>_sapling`                             | aucun                                                                                                                         | La forme finale est l'arbre que cette pousse vanilla ferait pousser à cet endroit, avec ses propres chances et sa règle 2x2. Un id d'un autre mod est une erreur et l'entrée est retirée |
| `own`              | `true`                                                 | aucun                                                                                                                         | La forme finale est l'arbre que la pousse elle-même fait pousser. Un bloc à vous utilise son arbre généré ; une pousse vanilla utilise la sienne, comme avec `vanilla`                   |
| `inSteps`          | booléen                                                | `true` pour `structure`, `vanilla`, et `own` sur une pousse vanilla ou RDPL ; `false` pour `own` sur la pousse d'un autre mod | `true` fait pousser l'arbre par étapes. `false` place la forme entière au départ de l'arbre, donc un arbre de mod pousse comme son mod l'a dessiné, sauf si vous l'activez               |
| `weight`           | int, 1 ou plus                                         | `1`                                                                                                                           | Sa part dans le tirage                                                                                                                                                                   |

## Conteneurs

*blocs et objets*

`<namespace>/blocks/*.json`, `<namespace>/items/*.json`

```json
{
  "type": "container",
  "material": "wood",
  "creativeTab": "mypack:tab",
  "container": {
    "rows": 6,
    "columns": 9,
    "lootTable": "minecraft:chests/simple_dungeon",
    "chestModel": true,
    "guiTexture": "mypack:textures/gui/crate.png",
    "guiWidth": 176,
    "guiHeight": 222
  },
  "variants": { "crate": { "hardness": 2.5 } }
}
```

`<namespace>/items/*.json`

```json
{
  "type": "container",
  "container": {
    "rows": 2,
    "columns": 9,
    "curioSlot": "belt"
  },
  "variants": { "pouch": { "maxSize": 1 } }
}
```

```json
{
  "container": { "rows": 3, "ender": true, "enderOwner": "team", "tooltip": true, "uses": 100, "wornOut": "break" }
}
```

| Réglage           | Type             | Défaut   | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| ----------------- | ---------------- | -------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `rows`            | entier           | `3`      | Nombre de rangées d'emplacements, de 1 à 9                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `columns`         | entier           | `9`      | Nombre d'emplacements par rangée, de 1 à 12                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `lootTable`       | texte            | vide     | Une table de butin tirée dans le bloc la première fois que quoi que ce soit atteint son contenu, qu'il s'agisse d'un joueur qui l'ouvre, d'un entonnoir, d'un comparateur ou de sa destruction, exactement comme un coffre de donjon se remplit. Un conteneur posé par un joueur ne la tire jamais. Vide, il commence vide                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `chestModel`      | booléen ou texte | `false`  | `true` affiche un coffre à couvercle qui s'ouvre, avec l'apparence du coffre vanilla ; `false` le dessine comme un bloc ordinaire issu de votre propre texture. un nom de texture tel que `mypack:entity/chest/strongbox` utilise votre propre feuille de coffre, pour le bloc posé comme pour l'objet. Un bloc à modèle de coffre a aussi `opaque` à `false` par défaut, comme un coffre vanilla, si bien que la lumière n'est pas coupée au niveau du bloc et que le coffre n'est pas affiché sombre                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `facing`          | booléen          | `false`  | `true` : le bloc posé tourne sa face avant, le côté nord du modèle, vers le joueur. En 1.12.2, votre fichier blockstate doit nommer les variantes, par exemple `"facing": {"north": {}, "east": {"y": 90}, "south": {"y": 180}, "west": {"y": 270}}` ; dans les versions suivantes, le blockstate généré tourne le modèle, et votre propre fichier peut aussi nommer `facing`. Les structures le tournent également. Pour les blocs seulement ; sur un objet, ou avec `chestModel` ou `shulkerModel`, une erreur est inscrite au journal                                                                                                                                                                                                                                                                                                                                                                                         |
| `shulkerModel`    | booléen ou texte | `false`  | `true` affiche une boîte de shulker dont le couvercle se soulève et pivote à l'ouverture, avec les sons d'ouverture et de fermeture de la boîte de shulker vanilla et son dessin violet d'origine ; un nom de texture tel que `minecraft:entity/shulker/shulker_red`, ou votre propre feuille disposée comme celle de vanilla, affiche celle-ci à la place, pour le bloc posé comme pour l'objet. La boîte fait face au côté du bloc contre lequel elle a été posée, comme une boîte de shulker vanilla, si bien qu'elle se dresse sur un sol, pend d'un plafond et se couche contre un mur. Elle a `opaque` à `false` par défaut, comme `chestModel`. Si les deux sont définis, un coffre est affiché et `shulkerModel` est ignoré, avec une ligne d'erreur qui le signale. `false` affiche selon `chestModel`                                                                                                                  |
| `guiTexture`      | texte            | vide     | Votre propre image de fond pour l'écran. Vide, elle est dessinée à partir de l'écran du coffre vanilla, à la taille qu'exigent les rangées et les colonnes                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `guiWidth`        | entier           | aucun    | Largeur de l'écran, dessiné à partir du coin supérieur gauche de cette image lue comme une feuille de 256 sur 256. Requise avec `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `guiHeight`       | entier           | aucun    | Hauteur de l'écran. Requise avec `guiTexture`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `keepContents`    | booléen          | `false`  | `true` : casser le bloc le fait tomber sous la forme d'un seul objet qui garde tout ce qu'il contient, comme une boîte de shulker, et poser cet objet remet tout en place. Il tombe tel quel à la place de toute liste `drops`, quel que soit l'outil et même dans une explosion, garde le nom donné à l'enclume et ne s'empile pas ; un joueur en mode Créatif qui en casse un vide n'obtient rien. L'infobulle de l'objet indique combien de piles il contient. Il ne peut entrer ni dans un autre conteneur du pack ni dans un conteneur porté, et un entonnoir ne peut pas le faire entrer dans un bloc `keepContents`, si bien que rien ne s'imbrique ; un objet conteneur déjà à l'intérieur tombe quand le bloc est cassé. Pour les blocs seulement. `false` : le contenu se répand comme avant                                                                                                                           |
| `ender`           | booléen          | `false`  | `true` : ouvre le coffre propre du joueur à la place des emplacements du conteneur, comme un coffre de l'Ender. Chaque conteneur avec `ender` à `true`, bloc ou objet, tenu en main ou porté dans un emplacement Curios, ouvre ce même coffre, et ce que chaque joueur y met lui appartient seul, sauf si `enderOwner` désigne un autre coffre. Le contenu est sauvegardé avec le monde, un par joueur dans toutes les dimensions, et conservé à la mort ; il contient jusqu'à 108 emplacements, et un conteneur montre les premiers `rows` × `columns`, donc un plus petit laisse le reste hors de vue sans le perdre. `lootTable` et `keepContents` y sont ignorés, avec une ligne d'erreur qui le dit. Une trémie ou un tuyau ne peut y mettre des objets que si `enderAutomation` vaut `true`. `false` : le conteneur garde ses propres emplacements                                                                         |
| `enderAutomation` | booléen          | `false`  | Uniquement sur un bloc avec `ender`. `true` : les trémies, les tuyaux et les comparateurs travaillent alors avec le coffre du joueur qui a placé le bloc, qu'il soit connecté ou non : ils y mettent des objets, les en sortent et lisent son taux de remplissage, sur les premiers `rows` × `columns` emplacements. Qui ouvre le bloc voit toujours son propre coffre. Un bloc placé par autre chose qu'un joueur, ou placé avant que cette option vaille `true` dans une version antérieure, n'a pas de propriétaire et reste fermé à l'automatisation jusqu'à ce qu'on le casse et le replace. Sans `ender`, il est ignoré avec une ligne d'erreur. `false` : les trémies, les tuyaux et les comparateurs n'atteignent pas le coffre                                                                                                                                                                                          |
| `contentsLine`    | booléen          | `false`  | Pour un objet uniquement : `true` ajoute à l'objet une ligne d'infobulle, `Holds 3 stacks`, qui compte les piles qu'il contient, comme le fait déjà un bloc avec `keepContents`. `false` n'affiche aucune ligne de ce genre sur l'objet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `enderChest`      | booléen          | `false`  | `true`, sur un conteneur avec `ender`, 27 emplacements au plus, `enderOwner` à `player` et sans `enderAutomation` : ouvre le coffre de l'Ender vanilla du propriétaire à la place de la réserve propre au joueur, tant que le propriétaire est en ligne. Sur tout autre conteneur, c'est noté dans le journal et ignoré. `false` : ouvre la réserve propre au joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `enderOwner`      | texte            | `player` | Sur un conteneur `ender`, dont le stockage s'ouvre. `player` : celui de la personne qui l'ouvre. `team` : un stockage commun à l'équipe de celui qui l'ouvre. `placer` : le stockage du joueur qui a posé le bloc, pour tout le monde. Sans équipe, ou sans poseur comme un objet porté, le stockage propre à celui qui l'ouvre s'ouvre. Sur un conteneur sans `ender`, c'est noté dans le journal et ignoré                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `tooltip`         | booléen          | `false`  | `true` : l'objet reçoit des lignes d'info grises sur le conteneur : à quel stock ender il ouvre, ce qu'il place ou ce en quoi il se lave, les utilisations restantes et l'emplacement Curios, chacune seulement là où elle s'applique. Avec `vanillaClients` activé, aucune n'est affichée. `false` : aucune ligne de ce type                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `blacklist`       | liste de texte   | aucun    | Objets qu'on ne peut pas y mettre, sous forme d'ids d'objets ou d'étiquettes d'objets `#`. Les clics, les clics avec Maj et les entonnoirs les refusent. Les objets conteneurs et les boîtes de type shulker qui gardent leur contenu sont déjà toujours refusés                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `uses`            | entier           | `0`      | Sur un objet conteneur porté, nombre d'ouvertures possibles. Chaque ouverture en consomme une ; à la limite, l'objet reste dans l'inventaire et refuse de s'ouvrir. Une barre indique ce qui reste. `0` signifie illimité. Un bloc l'ignore, avec une ligne d'erreur qui le signale                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `wornOut`         | texte            | `keep`   | Ce que fait un conteneur porté quand ses `uses` s'épuisent : `keep` reste en place et refuse de s'ouvrir, `break` est épuisé à sa dernière ouverture. Le contenu du stock de l'Ender n'est jamais perdu                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `washesTo`        | texte            | vide     | Faire un clic droit avec cet objet sur un chaudron rempli d'eau le transforme en l'objet nommé ici, `modid:item`, en gardant son contenu, son nom et tout le reste sauvegardé sur lui. L'eau du chaudron baisse d'un niveau, comme pour une armure de cuir, même en créatif. Les deux objets ont besoin des mêmes `rows`, `columns` et `ender`, sinon une ligne d'erreur le signale et rien n'est lavé. Maj l'évite. Vide : un chaudron ne fait rien                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `placesAs`        | texte            | vide     | S'accroupir et faire un clic droit sur un bloc avec cet objet le pose comme le bloc conteneur nommé ici, `modid:block`, avec tout ce qu'il contient et son nom, et l'objet est consommé. Le méta propre à la pile choisit la variante de bloc de même numéro. Le bloc exige `keepContents` (ou `ender`, et alors l'objet exige aussi `ender`) et les mêmes `rows` et `columns`, sinon une ligne d'erreur le signale et l'objet n'est pas posé. Casser ce bloc fait lâcher de nouveau cet objet avec son contenu, à la place de l'objet propre au bloc. L'usure de l'objet (`uses`) reste dans le bloc posé et revient avec l'objet lâché : chaque ouverture du bloc dépense une utilisation, aucune en mode créatif, et à la limite `wornOut` s'applique, où `break` retire le bloc sans lâcher d'objet, seulement le contenu qu'il gardait. Sans s'accroupir, l'objet s'ouvre comme avant. Vide : l'objet ne peut pas être posé |
| `rename`          | booléen          | `false`  | `true` : l'écran de l'objet reçoit un petit bouton `Aa` dans la barre de titre. Il ouvre un écran de texte ; Terminé nomme l'objet (jusqu'à 35 caractères, comme une enclume) et rouvre l'écran avec le nouveau nom dans le titre, et un nom vide l'efface. Fonctionne pour un objet tenu, porté dans un emplacement Curios ou `ender`. Demande ce mod côté client ; un client qui ne l'a pas ne voit jamais de bouton. `false` : pas de bouton                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `wornModel`       | booléen          | `false`  | `true`, avec `curioSlot` défini : tant que l'objet est porté dans un emplacement Curios, il est dessiné dans le dos du porteur avec son propre modèle d'objet, pour tous les joueurs, soi-même à la troisième personne compris. Seul le premier objet de ce genre porté est dessiné, et rien n'est dessiné tant que le porteur est invisible. Demande ce mod côté client ; un client qui ne l'a pas ne voit rien dans le dos et rien d'autre ne change. `false` : rien n'est dessiné                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `curioSlot`       | texte            | vide     | Pour un objet uniquement : l'emplacement Curios où il peut être porté, `back`, `belt`, `body`, `charm`, `head`, `necklace`, `ring` ou tout emplacement ajouté par un autre mod. Un sac à dos prend généralement `back`. Ignoré, tout le reste de l'objet continuant de fonctionner, quand Curios n'est pas installé. La clé 1.12.2 `bauble` est lue comme celle-ci et prend les noms de Baubles : `amulet` devient `necklace`, `ring` donne deux emplacements d'anneau, `belt`, `head`, `body` et `charm` gardent leur nom, et `trinket` convient à tous ces emplacements. Tout autre nom laisse l'objet non portable, avec une ligne d'erreur                                                                                                                                                                                                                                                                                   |

Un bloc conteneur posé peut changer de taille selon sa variante. Ici le bloc fait 3 sur 9, la variante `big` 6 sur 9 et la variante `wide` 3 sur 12 :

```json
{
  "container": { "rows": 3, "columns": 9 },
  "variants": {
    "small": {},
    "big": { "container": { "rows": 6 } },
    "wide": { "container": { "columns": 12 } }
  }
}
```

| Clé       | Type | Défaut        | Ce qu'il fait                                                                                        |
| --------- | ---- | ------------- | ---------------------------------------------------------------------------------------------------- |
| `rows`    | int  | celui du bloc | Rangées de cette variante une fois posée, de 1 à 9 ; le reste y est ramené avec une ligne d'erreur   |
| `columns` | int  | celui du bloc | Colonnes de cette variante une fois posée, de 1 à 12 ; le reste y est ramené avec une ligne d'erreur |

Sur une variante de bloc, seule la taille peut changer ; toute autre clé y est signalée comme inconnue. Une variante sans `container` garde la taille du bloc, et un bloc sans `container` l'ignore avec une ligne d'erreur. La taille est lue quand le conteneur est posé, ouvert, amélioré ou déposé depuis un objet porté ; le `placesAs` d'un conteneur porté doit donc avoir la même taille qu'au moins une variante du bloc, et une variante n'est posée avec cet objet que si sa taille correspond. Une amélioration vers une variante est refusée si celle-ci est plus petite que le conteneur amélioré.

**Neuf rangées sur douze est le plafond**, le maximum qu'un écran puisse contenir. Un pack qui en demande davantage est ramené à cette limite, avec une ligne d'erreur qui le signale. Un avertissement pour le plus haut : un écran de neuf rangées fait 276 pixels, et un écran 1080 avec l'échelle d'interface `auto` en donne 270, si bien que le haut et le bas sont rognés de trois pixels chacun ; l'échelle 3 l'affiche en entier.

**L'écran est dessiné, pas livré.** Un conteneur de neuf colonnes ou moins et de six rangées ou moins utilise tel quel l'écran du coffre vanilla, et ressemble donc exactement à un coffre de cette taille. Tout ce qui est plus grand est assemblé à partir de la même image au moment du rendu : le bord supérieur, une rangée d'emplacements répétée autant que nécessaire, puis le bas avec l'inventaire du joueur, de sorte qu'un pack peut demander des tailles qu'aucun écran vanilla ne couvre sans livrer d'image à lui. `guiTexture` outrepasse tout cela quand un pack veut son propre style ; `guiWidth` et `guiHeight` doivent alors en donner la taille, faute de quoi l'écran dessiné est utilisé et une ligne d'erreur le signale.

**Ce que fait le bloc.** Il conserve son contenu à travers une sauvegarde et un rechargement, le lâche quand on le casse, répond à un comparateur selon son remplissage, et garde les rangées et les colonnes avec lesquelles il a été créé : modifier celles-ci plus tard dans le pack laisse donc les conteneurs déjà présents dans un monde tels qu'ils étaient. Un objet conteneur ou un bloc conteneur ne peut pas être placé dans un conteneur. `chestModel` lui donne aussi le son d'ouverture du coffre et l'animation du couvercle ; désactivé, le bloc est dessiné à partir de sa propre texture comme n'importe quel autre bloc, ce qui permet de faire une caisse, un tonneau ou une armoire.

**Un conteneur de l'Ender a un seul coffre par joueur.** Mettre `ender` à `true` sur un conteneur qui contient déjà des objets laisse ces objets à leur place : un objet les garde hors de vue, ils réapparaissent si `ender` vaut `false`, et un bloc les lâche quand il est cassé. Rien du coffre ne suit l'objet, donc un sac à dos de l'Ender peut être lâché, perdu ou échangé sans que son contenu parte avec lui. Sans `enderAutomation`, une trémie peut encore extraire ce que le bloc contenait avant que `ender` passe à `true`, et un comparateur lit ces restes, pas le coffre. Avec l'option, le bloc retient qui l'a placé, et tout ce qu'une trémie ou un tuyau déplace entre ou sort du coffre de ce joueur, le même que leurs sacs et les autres blocs de l'Ender ouvrent.

**Colorer un coffre.** La feuille du coffre est une texture ordinaire : une carte de pixels peut donc recolorer celle de vanilla sans dessiner un seul pixel. Faites-la `extends` et donnez-lui un `tint`, puis nommez cette carte dans `chestModel`.

```json
{
  "extends": "minecraft:textures/entity/chest/normal",
  "tint": {
    "from": "#241A12",
    "to": "#D8BC80"
  }
}
```

**Un objet conteneur est une bourse** : un objet de type `container` portant le même bloc `container` avec `rows` et `columns` ; on l'ouvre par un clic droit, et il garde son contenu quand il change de mains. Sans l'objet `container`, il contient une seule rangée de neuf. Donnez-lui `curioSlot` et, là où Curios est installé, il se place dans cet emplacement et une touche l'ouvre sans l'enlever, `V` par défaut, modifiable sous Resource Data Pack Loader dans les contrôles. Appuyer de nouveau, alors qu'un conteneur porté est déjà ouvert, passe au suivant parmi ceux que vous portez et reboucle, de sorte que plusieurs conteneurs portés en même temps sont tous accessibles. La touche n'apparaît que lorsque Curios est présent, et tout le reste de l'objet, le clic droit et son inventaire, fonctionne qu'il le soit ou non. La possibilité de porter la bourse est écrite pour vous dans le tag Curios de cet emplacement.

**La table de butin se remplit à la première utilisation**, et non à la pose du bloc, ce qui la rend utile dans une structure : le premier qui l'ouvre obtient le tirage, et un entonnoir ou un comparateur qui l'atteint en premier la tire tout aussi bien. La même table peut servir pour `lootTable` sur une forme d'empreinte ou une parcelle de village, de sorte qu'un pack peut placer ces conteneurs par le worldgen et les garnir de la même manière.

**Tout objet peut être porté.** `curioSlot` est aussi une clé d'objet, pas seulement de conteneur ; une bague, un collier ou un charme n'a donc pas besoin de conteneur. L'objet se place dans cet emplacement Curios et, tant qu'il y est, `wornEffects` et `wornAttributes` s'appliquent à celui qui le porte. La clé `bauble` de 1.12.2 est lue comme `curioSlot`.

```json
{
  "curioSlot": "ring",
  "wornEffects": [
    { "potion": "minecraft:speed", "amplifier": 1, "ambient": true }
  ],
  "wornAttributes": [
    { "attribute": "maxHealth", "amount": 10.0, "operation": 0 }
  ],
  "variants": { "ring": { "maxSize": 1 } }
}
```

Une entrée de `wornEffects` accepte `potion`, `amplifier`, `ambient` et `showParticles`, qui vaut `false` ici. Elle n'a pas de `duration` : l'effet est maintenu tant que l'objet est porté et s'estompe une à deux secondes après son retrait. Une entrée de `wornAttributes` accepte `attribute`, `amount` et `operation`, où `0` ajoute, `1` multiplie la base et `2` multiplie le total, et la modification est retirée avec l'objet. Il n'y a pas de `uuid` : la modification porte le nom de l'objet, donc deux objets identiques portés en même temps partagent une seule modification et ne se cumulent pas. Les deux sont lus une fois par seconde et ne sont jamais enregistrés avec le joueur.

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
      { "fromBlock": "othermod:crate", "toBlock": "mypack:iron_chest[facing=north]", "contents": "slots", "linked": "half", "fewerSlots": "fit", "state": "named" },
      { "fromBlock": "mypack:big_barrel", "toBlock": "mypack:steel_barrel", "contents": "nbt" }
    ],
    "consume": true,
    "unopenedLoot": "refuse"
  },
  "variants": [ { "name": "iron_chest_kit" } ]
}
```

| Réglage        | Type           | Défaut   | Rôle                                                                                                                                                                                                                                |
| -------------- | -------------- | -------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `paths`        | liste d'objets | aucun    | Les changements que cet objet peut effectuer, chacun avec un `fromBlock` et un `toBlock`. La première entrée dont le `fromBlock` correspond est utilisée                                                                            |
| `fromBlock`    | texte          | aucun    | Le bloc de conteneur sur lequel l'objet agit                                                                                                                                                                                        |
| `fromItem`     | texte          | aucun    | L'objet conteneur porté sur lequel agit le chemin, sous forme d'id d'objet, comme `mypack:backpack`. À utiliser avec `toItem`, à la place de `fromBlock` et `toBlock`                                                               |
| `toItem`       | texte          | aucun    | L'objet conteneur qu'il devient, écrit de la même façon. Il doit avoir au moins autant d'emplacements                                                                                                                               |
| `toBlock`      | texte          | aucun    | Le bloc de conteneur qu'il devient. Il doit avoir au moins autant d'emplacements                                                                                                                                                    |
| `consume`      | booléen        | `true`   | `true` : utilise un objet par amélioration. Un joueur en mode créatif n'en consomme jamais. `false` : une amélioration n'utilise aucun objet                                                                                        |
| `unopenedLoot` | texte          | `refuse` | Que faire d'un conteneur dont le butin n'a pas encore été tiré. `refuse` demande au joueur de l'ouvrir d'abord ; `carry` transfère la table de butin en attente, qui est donc tirée à la première ouverture du plus grand conteneur |

Chaque entrée de `paths` peut aussi définir ces réglages, qui décident comment le contenu se déplace.

| Réglage de chemin | Type           | Défaut      | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ----------------- | -------------- | ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `contents`        | texte          | `container` | Ce que le chemin déplace. `container` est le changement entre deux conteneurs de ce chargeur ; `slots` déplace les objets par l'inventaire, donc il fonctionne avec n'importe quel bloc de stockage de n'importe quel mod ; `nbt` garde intactes les données enregistrées de l'entité de bloc, pour deux blocs qui enregistrent de la même façon. La règle d'emplacements de `toBlock` vaut pour `container`, et pour `slots` sauf si `fewerSlots` vaut `fit` |
| `linked`          | texte          | `refuse`    | Sur un chemin `slots`, que faire d'un coffre double ou de tout bloc qui partage son stockage avec un autre. `refuse` le rejette ; `half` n'améliore que le bloc sur lequel on a cliqué. Un chemin `nbt` le rejette toujours                                                                                                                                                                                                                                   |
| `fewerSlots`      | texte          | `refuse`    | Sur un chemin `slots`, si une cible ayant moins d'emplacements que ceux que montre l'ancien bloc est admise. `refuse` la rejette ; `fit` range les objets dans les emplacements disponibles et rejette quand même s'ils ne tiennent pas tous                                                                                                                                                                                                                  |
| `strict`          | booléen        | `true`      | `true` : sur un chemin `slots`, il rejette ce qu'il ne peut pas déplacer exactement : un fluide, y compris le combustible qu'un bloc ne garde que dans ses données enregistrées, et un bloc dont les emplacements montrent d'autres objets que ceux qu'il enregistre. `false` : il déplace ce que montrent les emplacements                                                                                                                                   |
| `state`           | texte          | `carry`     | Sur un chemin `slots` ou `nbt`, l'état du nouveau bloc. `carry` garde l'orientation, l'axe, la rotation et l'immersion de l'ancien là où le nouveau les possède ; `named` lui donne l'état écrit dans `toBlock`, où les crochets après le nom portent ses propriétés, comme dans `mypack:iron_chest[facing=north]`. Un `toBlock` avec crochets est toujours pris tel qu'il est écrit                                                                          |
| `advancement`     | texte          | vide        | Un progrès que le joueur doit avoir obtenu pour utiliser ce chemin. Sans lui, la barre d'action le signale et l'objet est conservé                                                                                                                                                                                                                                                                                                                            |
| `gate`            | nom de passage | vide        | Un [passage](06-the-world-1.md#passages) qui doit être ouvert pour que le joueur utilise ce chemin. Un passage fermé le refuse et l'objet est conservé                                                                                                                                                                                                                                                                                                        |

**Ce qui suit.** Chaque objet reste dans son numéro d'emplacement, avec l'orientation, le nom personnalisé et le verrou. Une cible comptant plus de colonnes présente les mêmes objets dans une autre disposition, car les emplacements se comptent de gauche à droite et de haut en bas. Une table de butin définie sur la cible est ignorée pour un conteneur qui a déjà un contenu. Un chemin ne correspond qu'à l'identifiant du bloc, sans métadonnées. La cible prend son état par défaut, avec l'orientation copiée.

**Le tenir en main.** Tenez l'objet dans la main principale et faites un clic droit sur le conteneur. Un objet dans la main secondaire ne fonctionne qu'en étant accroupi avec la main principale vide. En mode aventure, l'écran du conteneur s'ouvre, le kit est conservé et il n'y a pas d'échange.

**Quand il refuse.** L'objet est conservé et la barre d'action en donne la raison : mauvais conteneur, cible plus petite, quelqu'un d'autre l'a ouvert, butin pas encore tiré, ou terrain que le joueur n'a pas le droit de modifier. Les coffres de vanilla et le stockage d'autres mods s'ouvrent comme d'habitude.

**Autre stockage.** Un chemin `slots` sort les objets par l'inventaire et les range dans le nouveau bloc : l'ancien bloc peut donc être un coffre vanilla, un tonneau ou le stockage d'un autre mod, et le nouveau aussi. Un chemin `nbt` recopie les données enregistrées telles quelles. Cela n'est sûr qu'entre deux blocs qui enregistrent de la même façon ; l'amélioration essaie donc d'abord le nouveau bloc et refuse s'il ne garderait pas ce qu'on lui donne. Les clés sans effet sur un chemin sont nommées dans le journal : `linked`, `fewerSlots`, `strict` et `state` sur un chemin `container`, `linked` et `fewerSlots` sur un chemin `nbt`.

**Ce que voit le joueur.** Un refus s'affiche dans la barre d'action et l'objet est conservé : « Quelqu'un a ouvert ce conteneur », « Deux blocs partagent ce stockage » pour un coffre double sans `linked: half`, et « Quelque chose à l'intérieur ne peut pas être déplacé ». Ce dernier couvre un chemin strict qui rencontre un fluide, un bloc dont le contenu ne peut pas être entièrement sorti ou remis, et une cible qui ne peut pas contenir ce qui s'y trouvait. Un conteneur dont le butin n'a pas été tiré est refusé sur tout chemin sauf si `unopenedLoot` vaut `carry`. Emporter une table en attente exige une cible qui garde elle aussi une table de butin et, sur un chemin `slots`, un bloc qui ne contient pas encore d'objets.

**Ce que dit le journal.** Au chargement des objets, le journal nomme un chemin qui ne peut jamais fonctionner : un `fromBlock` ou un `toBlock` qui n'est pas un conteneur (sur un chemin `container`), un bloc qui devient lui-même, un `toBlock` ayant moins d'emplacements (entre les conteneurs de ce chargeur), un bloc qui ne contient rien, un bloc fait de deux blocs et qui ne fonctionne donc jamais, et un bloc inconnu, ce qui ignore l'entrée. Un chemin sans `fromBlock` ou sans `toBlock` est ignoré.

## Emplacements Curios

*objets*

`<namespace>/curioslots/*.json`

```json
{
  "size": 2,
  "order": 5,
  "icon": "mypack:slot/gem",
  "cosmetic": true,
  "dropRule": "ALWAYS_KEEP",
  "renderToggle": true,
  "entities": ["minecraft:player"]
}
```

Un fichier placé ici ajoute un type d'emplacement Curios, ou remodèle un type que Curios possède déjà, et un objet le nomme dans `curioSlot`. Le nom du fichier est l'id de l'emplacement : `gem.json` est donc l'emplacement `gem`. Les joueurs voient son nom grâce à la clé lang `curios.identifier.gem`, et l'icône de la case vide est la texture située dans `assets/<namespace>/textures/slot/<name>.png`. La version 1.12.2 n'a pas ce dossier, car les emplacements Baubles sont fixes.

| Clé            | Requis | Valeur                                             | Défaut             | Rôle                                                                                                |
| -------------- | ------ | -------------------------------------------------- | ------------------ | --------------------------------------------------------------------------------------------------- |
| `size`         | non    | entier                                             | `1`                | Le nombre de cases de l'emplacement                                                                 |
| `order`        | non    | entier                                             | celui de Curios    | Où l'emplacement se place sur l'écran de Curios, le plus bas d'abord                                |
| `icon`         | non    | `namespace:name`                                   | aucun              | L'icône de la case vide, tirée de `textures/slot/<name>.png` dans ce namespace                      |
| `cosmetic`     | non    | booléen                                            | `false`            | `true` : ajoute une case cosmétique pour chaque case de l'emplacement. `false` : n'en ajoute aucune |
| `dropRule`     | non    | `DEFAULT`, `ALWAYS_DROP`, `ALWAYS_KEEP`, `DESTROY` | celui de Curios    | Ce qu'il advient des objets qu'il contient à la mort du porteur                                     |
| `renderToggle` | non    | booléen                                            | celui de Curios    | `true` : l'emplacement a le bouton qui masque ce qui y est porté. `false` : il n'a pas ce bouton    |
| `entities`     | non    | liste d'ids d'entités                              | `minecraft:player` | Quelles entités reçoivent l'emplacement                                                             |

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
    "sound": "minecraft:block.note_block.bell",
    "resonateSound": "minecraft:block.note_block.chime"
  },
  "variants": { "village_bell": { "hardness": 5.0, "resistance": 30 } }
}
```

Et son blockstate, `assets/mypack/blockstates/village_bell.json`, indexé sur `attachment` et `facing` :

```json
{
  "variants": {
    "attachment=floor,facing=north": { "model": "mypack:block/village_bell_floor" },
    "attachment=floor,facing=east": { "model": "mypack:block/village_bell_floor", "y": 90 },
    "attachment=floor,facing=south": { "model": "mypack:block/village_bell_floor", "y": 180 },
    "attachment=floor,facing=west": { "model": "mypack:block/village_bell_floor", "y": 270 },
    "attachment=ceiling,facing=north": { "model": "mypack:block/village_bell_ceiling" },
    "attachment=ceiling,facing=east": { "model": "mypack:block/village_bell_ceiling", "y": 90 },
    "attachment=ceiling,facing=south": { "model": "mypack:block/village_bell_ceiling", "y": 180 },
    "attachment=ceiling,facing=west": { "model": "mypack:block/village_bell_ceiling", "y": 270 },
    "attachment=single_wall,facing=east": { "model": "mypack:block/village_bell_wall" },
    "attachment=single_wall,facing=south": { "model": "mypack:block/village_bell_wall", "y": 90 },
    "attachment=single_wall,facing=west": { "model": "mypack:block/village_bell_wall", "y": 180 },
    "attachment=single_wall,facing=north": { "model": "mypack:block/village_bell_wall", "y": 270 },
    "attachment=double_wall,facing=east": { "model": "mypack:block/village_bell_between_walls" },
    "attachment=double_wall,facing=south": { "model": "mypack:block/village_bell_between_walls", "y": 90 },
    "attachment=double_wall,facing=west": { "model": "mypack:block/village_bell_between_walls", "y": 180 },
    "attachment=double_wall,facing=north": { "model": "mypack:block/village_bell_between_walls", "y": 270 }
  }
}
```

| Réglage         | Type       | Défaut                             | Rôle                                                                                                                                                                                                              |
| --------------- | ---------- | ---------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `swing`         | booléen    | `true`                             | `true` : dessine la partie oscillante à partir d'un fichier de modèle distinct et la fait osciller quand la cloche sonne. `false` : dessine toute la cloche à partir des modèles du blockstate, sans rien d'animé |
| `sound`         | nom de son | `minecraft:block.note_block.bell`  | Joué quand la cloche sonne. Vide, elle sonne en silence                                                                                                                                                           |
| `resonateSound` | nom de son | `minecraft:block.note_block.chime` | Joué quand la cloche résonne parce que des pillards sont proches. Vide, elle résonne en silence                                                                                                                   |

**Elle est suspendue comme la cloche du jeu.** Posée sur un bloc, elle repose sur le sol, orientée dans la direction où vous regardez ; sous un bloc, elle pend au plafond ; contre un mur, elle pend à ce mur, et entre deux murs quand le côté opposé est lui aussi plein. Elle tombe quand ce qui la retient disparaît, et une cloche entre deux murs devient une cloche à un seul mur quand l'un d'eux disparaît. Sa boîte de collision suit celle de vanilla pour chacun des quatre cas, donc `bounds` n'est pas lu.

**Ce qui la fait sonner.** Une utilisation sur le côté du corps, sous la poutre : pour une cloche posée au sol, sur les deux faces que traverse sa poutre ; pour une cloche murale, sur les deux faces voisines du mur ; pour une cloche de plafond, sur n'importe quel côté. Le dessus, le dessous et tout ce qui est au-dessus du corps ne font rien. Un signal de redstone la fait sonner une fois à son activation, et une flèche, une boule de neige ou tout autre projectile la fait sonner quand il frappe un côté qu'une main aurait pu atteindre. Le corps s'écarte du côté frappé pendant deux secondes et demie ; la redstone le fait osciller dans le sens où la cloche est orientée.

**Ce que fait une sonnerie.** Les villageois situés à moins de 32 blocs l'entendent et courent se cacher chez eux pendant quinze secondes, comme le fait la cloche du jeu. Quand un pillard se trouve à moins de 32 blocs, la cloche résonne un quart de seconde après la sonnerie, et deux secondes plus tard chaque pillard situé à moins de 48 blocs luit pendant trois secondes, avec des particules colorées à côté de la cloche, du côté où se tient chacun. Un pillard est tout ce qu'envoie un [raid](08-game-modes.md#raids), ainsi que les illageois et les sorcières du jeu. Une cloche de ce type est une cloche de village pour tous les raids : elle sonne à l'arrivée de chaque vague sans être nommée dans le `bell` du raid.

**Les modèles.** Une cloche est indexée par `attachment` et `facing`, soit seize états au total, et `powered` n'apparaît pas dans les clés. Avec `swing` à `true`, ces modèles ne dessinent que le cadre, et la partie oscillante est un fichier de modèle distinct, `<namespace>:block/<name>_body` : le mod le charge par ce chemin et le moteur de rendu le dessine, donc son nom n'est pas à votre choix et il n'apparaît jamais dans le blockstate. Il est modélisé dans l'espace du bloc, là où repose le corps, et s'incline autour du point situé à un demi-bloc vers l'intérieur et aux trois quarts d'un bloc en hauteur, comme celui de vanilla. Avec `swing` à `false`, il n'y a pas de modèle de corps, et les seize modèles de cadre dessinent la cloche entière. Le modèle d'objet écrit pour la main dessine le cadre et le corps ensemble, de sorte que la cloche apparaît entière en main ; livrez `models/item/<name>.json` pour la dessiner autrement.

**L'oscillation est dessinée par le client.** Une sonnerie parvient aux joueurs sous forme d'événement de bloc : un serveur dédié fait donc osciller la cloche pour tous ceux qui ont ce mod, et un joueur qui ne l'a pas ne fait qu'entendre la cloche. Les sons, la résonance et la lueur se produisent tous côté serveur.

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
    "deny": ["minecraft:the_nether"],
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
  "variants": { "portway": { "hardness": 5.0, "resistance": 30 } }
}
```

| Réglage            | Type                              | Défaut                            | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| ------------------ | --------------------------------- | --------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `activateSound`    | nom de son                        | `minecraft:block.beacon.activate` | Joué près du relais quand un joueur l'ajoute à sa liste. Vide, aucun son n'est joué                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `travelSound`      | nom de son                        | `minecraft:block.portal.travel`   | Joué aux deux extrémités quand un joueur voyage. Vide, aucun son n'est joué                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `names`            | liste de textes                   | vide                              | Noms des relais posés. Chacun prend un nom de la liste d'après sa position, toujours le même, sauf s'il a été nommé autrement. Avec une liste d'un seul nom, tous le portent                                                                                                                                                                                                                                                                                                                                                                          |
| `allow`            | liste d'identifiants de dimension | vide                              | Les seules dimensions où ce relais fonctionne et dont il liste les relais. Vide autorise toutes les dimensions                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `deny`             | liste d'identifiants de dimension | vide                              | Dimensions où ce relais ne fonctionne pas et dont il ne liste pas les relais. L'emporte sur `allow`                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `crossDimension`   | vrai ou faux                      | `true`                            | `true` : le menu liste les relais de toutes les dimensions. `false` : le menu ne liste que les relais de la même dimension                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `gate`             | nom de passage                    | vide                              | Un [passage](06-the-world-1.md#passages) que le joueur doit avoir ouvert pour activer ce relais, ouvrir son menu et s'y rendre. Sans lui, l'étape apparaît verrouillée. Donnez le même passage à tous les relais d'un réseau pour verrouiller tout le réseau. Vide n'en demande aucun                                                                                                                                                                                                                                                                 |
| `network`          | texte                             | vide                              | Le groupe auquel ce relais appartient. Un relais ne liste que les relais de son propre réseau et ne s'y rend qu'à eux, et le menu omet les autres. Vide est le réseau par défaut, commun à tous                                                                                                                                                                                                                                                                                                                                                       |
| `global`           | vrai, faux ou texte               | `false`                           | Avec `true`, chaque joueur voit ce relais dans le menu sans l'avoir activé. Avec `"toggle"`, il garde sa propre `scope`, et celui qui l'a posé ou un opérateur peut le passer en global puis le rétablir depuis le menu, voir Changer la portée. Sinon, un joueur ne voit que ceux qu'il a activés                                                                                                                                                                                                                                                    |
| `scope`            | texte                             | `player`                          | Qui partage les étapes : `player` garde une liste par joueur, `team` partage ce qu'active un membre avec toute l'équipe (une équipe est un camp du dossier `<namespace>/teams` du pack ; un joueur le rejoint s'il figure dans son `players`, avec `/rdplserver team join <nom>` sauf si le camp met `joinable` à false, avec `/rdplserver team join` seul vers le plus petit camp en `balance`, ou par le tirage de `picks`, voir [Équipes](08-game-modes.md#qui-rejoint)), `global` comme ci-dessus. Sans équipe, le joueur a une liste personnelle |
| `tall`             | vrai ou faux                      | `false`                           | `true` : haut de deux blocs, comme une porte. `false` : haut d'un seul bloc. Voir [Hauteur et orientation](#hauteur-et-orientation)                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `facing`           | vrai ou faux                      | `false`                           | `true` : se tourne vers le joueur qui le pose, et les voyageurs arrivent de ce côté. `false` : il n'est pas tourné vers celui qui le pose, et les voyageurs n'arrivent pas d'un côté donné. Voir [Hauteur et orientation](#hauteur-et-orientation)                                                                                                                                                                                                                                                                                                    |
| `activateParticle` | nom de particule                  | vide                              | Particules affichées au relais quand un joueur l'ajoute à sa liste, comme `minecraft:portal`. Vide n'en affiche aucune                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `travelParticle`   | nom de particule                  | vide                              | Particules affichées là où le joueur part et là où il arrive. Vide n'en affiche aucune                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `carry`            | objet                             | aucun                             | Ce qui accompagne le joueur. Voir [Emporter](#emporter)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `cost`             | objet                             | gratuit                           | Ce que coûte un voyage, voir les tableaux ci-dessous                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `menu`             | objet                             | voir [Menu](#menu)                | L'ordre de départ du menu de voyage et les icônes de ses boutons, voir le tableau du menu ci-dessous                                                                                                                                                                                                                                                                                                                                                                                                                                                  |

### Coûts

```json
{
  "cost": {
    "xp": { "amount": 1, "perBlocks": 250, "dimension": 3, "max": 5 },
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

| Clé         | Type          | Défaut  | Rôle                                                                                                                                                    |
| ----------- | ------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `amount`    | nombre entier | `0`     | Prix fixe de chaque voyage                                                                                                                              |
| `perBlocks` | nombre entier | `0`     | Ajoute un pour chaque tranche entamée de `perBlocks` blocs de distance. `0` n'ajoute rien. Pour un voyage entre dimensions, la distance compte pour `0` |
| `dimension` | nombre entier | `0`     | Ajouté quand le voyage change de dimension                                                                                                              |
| `max`       | nombre entier | `0`     | Prix maximal de cet élément. `0` signifie aucune limite                                                                                                 |
| `points`    | vrai ou faux  | `false` | Pour `xp` seulement. `true` : le prix est en points d'expérience. `false` : le prix est en niveaux                                                      |
| `id`        | nom d'objet   | vide    | Pour `item` seulement. Nom de registre de l'objet servant au paiement                                                                                   |

**Attente.** L'attente commence à l'arrivée du joueur. Elle est enregistrée sur le joueur sous la forme de l'heure de jeu à partir de laquelle le prochain voyage est permis : elle survit donc à un redémarrage, et l'infobulle de chaque étape indique les secondes restantes. `/rdplserver portway cooldown` la fixe ou l'efface.

### Utiliser un relais

**Utilisation.** Un clic droit sur un relais ajoute l'étape (dimension et position) à la liste propre au joueur, enregistrée sur le joueur. Une étape déjà connue est signalée. Le menu de voyage s'ouvre ensuite. Un joueur qui n'a pas ouvert le `gate` du relais, ou qui se trouve dans une dimension que le relais exclut, en est informé et le menu reste fermé.

**Changer la portée.** Sur un relais `"global": "toggle"`, le bouton de portée en bas du menu fait passer ce seul relais de sa propre `scope` (`player` ou `team`) à global, et inversement. Seuls le joueur qui l'a posé et les opérateurs voient le bouton ; un relais qu'aucun joueur n'a posé, par exemple un relais de génération du monde, d'un modèle de structure ou posé avec `/setblock`, ne relève que des opérateurs. Le serveur vérifie chaque clic. Le changement est gratuit et n'a pas de délai. Les listes gardent ce qu'elles ont appris, elles ne sont ni copiées ni vidées, et revenir en arrière retire le relais de la liste globale. Les limites `allow`, `deny` et `crossDimension`, le `network`, le passage et le coût s'appliquent à l'étape comme avant. Le choix est enregistré avec l'entité de bloc du relais et n'est pas emporté par son objet lâché. `"toggle"` est ignoré avec un avertissement sur un objet relais et sur un relais dont la `scope` est déjà `global`.

### Noms des étapes

**Noms.** Un relais affiche le premier de ces éléments qu'il possède : un nom propre, un nom tiré de `names`, ou sa dimension et sa position. Il a un nom propre quand l'objet a été renommé sur une enclume avant d'être posé, ou quand un modèle de structure ou `/setblock` donne à son entité de bloc la chaîne `Name`. Un nom tiré de `names` n'est jamais enregistré : modifier la liste renomme donc les relais déjà posés. Il n'existe pas d'écran de renommage.

**Marqueurs et étapes jumelles.** Un nom tiré de `names` peut contenir `{biome}`, qui devient le nom du biome où se trouve le relais, comme `Dark Forest`. Quand deux étapes du menu d'un joueur portent le même nom, chacune affiche sa position à la suite, comme dans `Porte du Nord (12, 64, -30)`, et sa dimension aussi si elles sont dans des dimensions différentes.

### Menu

**Le menu.** Il liste les étapes du joueur, les siennes, les globales et celles d'équipe comme une seule liste, dans l'ordre choisi par le joueur avec le bouton de tri : par proximité (celles de la dimension actuelle d'abord, de la plus proche à la plus lointaine, puis les autres dimensions par identifiant), par nom de A à Z (étapes sans nom en dernier, par position) ou par les plus récemment trouvées (étapes trouvées avant cette version en dernier). Les étapes qu'excluent `allow`, `deny` ou `crossDimension` sont omises, de même que celles d'un autre `network`. Une étape dont le `gate`, ou dont la dimension, est fermé par un [passage](06-the-world-1.md#passages) que le joueur n'a pas ouvert, apparaît comme une barrière marquée verrouillée, et la choisir affiche le refus. L'infobulle de chaque étape indique ce que le voyage coûterait à ce joueur et les secondes d'attente restantes.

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
| `crossDimension` | vrai ou faux | `true`  | `true` : ce qui est emporté suit le joueur dans une autre dimension. `false` : rien n'est emporté d'une dimension à l'autre                     |

Tout voyage fait descendre le joueur de sa monture, et tout ce qui le chevauche d'autre reste sur place.

### Hauteur et orientation

```json
{
  "type": "portway",
  "portway": { "tall": true, "facing": true },
  "variants": { "portway": { "hardness": 5.0 } }
}
```

`tall` donne au relais deux blocs de haut, comme une porte. Le poser demande de la place au-dessus, les deux moitiés sont posées ensemble, et casser l'une retire les deux et ne laisse tomber qu'un seul relais. L'étape est la moitié basse, et utiliser la moitié haute revient à utiliser la basse. `facing` le tourne vers le joueur qui le pose, le fait pivoter et se refléter avec un modèle de structure, et fait arriver les voyageurs du côté vers lequel il est tourné, le regard dans cette direction.

L'état de bloc est indexé par `facing` (`north`, `east`, `south`, `west`) là où il s'oriente et `half` (`lower`, `upper`) là où il est haut, réunis dans cet ordre, comme dans `facing=north,half=lower`. RDPL écrit cet état de bloc pour vous quand le pack n'en fournit pas. Un modèle de structure contient les deux moitiés d'un relais haut, comme pour une porte. Un pack qui fournit son propre état de bloc pour un relais haut doit aussi fournir `models/item/<name>.json` pour l'objet, car RDPL ne déduit aucun modèle d'objet d'un état de bloc du pack.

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

Définir un bloc ou un objet l'enregistre. Son *apparence* est un ensemble de fichiers de ressources placés dans les mêmes dossiers et au même format que ceux du jeu, sous votre propre namespace, et sur cette version la plupart sont écrits pour vous.

```
assets/mypack/textures/block/ruby_ore.png
assets/mypack/textures/item/ruby.png
assets/mypack/lang/en_us.json
```

**Livrez une texture et le reste est généré.** Pour chaque bloc dont le pack ne livre pas le blockstate, le mod écrit le blockstate et les modèles dont le type a besoin, en pointant vers `textures/block/<name>.png` où `<name>` est la clé de la variante, et pour chaque objet qui n'a pas de `models/item/<name>.json`, un modèle d'objet pointant vers `textures/item/<name>.png`. Un bloc qui n'a ni texture ni modèle propre emprunte l'apparence de `modelBlock`, la pierre par défaut, de sorte que rien ne s'affiche jamais comme le carré violet et noir. Livrez votre propre `blockstates/<name>.json` et le mod ne génère plus rien pour ce bloc et utilise le vôtre ; il en va de même pour `models/item/<name>.json`.

| Type                                                           | Fichiers de texture recherchés                                                                          | Généré à partir de                                                                                                                                                                                                                             |
| -------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`, `ore`, `falling`, `portway`                           | `<name>`, avec `<name>_top` et `<name>_bottom` pour les faces du haut et du bas quand le pack les livre | `cube_all`, ou `cube_bottom_top` quand une texture de dessus ou de dessous est présente                                                                                                                                                        |
| `flower`, `sapling`, `cane`, `leaves`, `container` sans coffre | `<name>`                                                                                                | `cube_all`, `cross` ou `leaves`                                                                                                                                                                                                                |
| `log`, `pillar`                                                | `<name>` pour le côté, `<name>_top` pour les extrémités                                                 | `cube_column`                                                                                                                                                                                                                                  |
| `carpet`                                                       | `<name>`                                                                                                | le `carpet` du jeu, avec la texture en `wool`, jamais un cube plein                                                                                                                                                                            |
| `slab`                                                         | `<name>`                                                                                                | `slab`, `slab_top` et un double `cube_all`                                                                                                                                                                                                     |
| `stairs`                                                       | `<name>`                                                                                                | `stairs`, `inner_stairs`, `outer_stairs`, les quarante états écrits en entier                                                                                                                                                                  |
| `fence`                                                        | `<name>`                                                                                                | `fence_post` et `fence_side` en multipart, et `fence_inventory` pour la main                                                                                                                                                                   |
| `wall`                                                         | `<name>`                                                                                                | les modèles de poteau et de côté du muret en multipart, et `wall_inventory` pour la main                                                                                                                                                       |
| `pane`                                                         | `<name>` pour la vitre, `<name>_top` pour la tranche                                                    | les cinq modèles de vitre en multipart                                                                                                                                                                                                         |
| `door`                                                         | `<name>_top` et `<name>_bottom`, ou `<name>` pour les deux                                              | les huit modèles de porte et leurs trente-deux états                                                                                                                                                                                           |
| `trapdoor`                                                     | `<name>`                                                                                                | les trois modèles de trappe orientable                                                                                                                                                                                                         |
| `fence_gate`                                                   | `<name>`                                                                                                | les quatre modèles de portillon, fermé et ouvert, dans un mur et hors d'un mur                                                                                                                                                                 |
| `ladder`, `vine`, `torch`                                      | `<name>`                                                                                                | le modèle propre du jeu pour chacun                                                                                                                                                                                                            |
| `bell`                                                         | `<name>`                                                                                                | les cadres de cloche du jeu sous les noms `<name>_floor`, `<name>_ceiling`, `<name>_wall` et `<name>_between_walls`, le `pack_bell_body` du mod sous le nom `<name>_body`, et un blockstate de seize états `attachment` et `facing` par-dessus |
| `crop`                                                         | `<name>_stage0` jusqu'à `<name>_stage<maxAge>`, ou `<name>` pour tous                                   | un modèle `crop` par stade, `age=0` à `7` y étant associé                                                                                                                                                                                      |
| `crop` avec `tall`                                             | pour chaque partie `<name>_part<n>_stage0` jusqu'à `<name>_part<n>_stage7`, ou les textures de la base  | un modèle `crop` par âge sur chaque bloc de partie, `age=0` à `7` y étant associé                                                                                                                                                              |
| `flower` avec `tall`                                           | `<name>_part<n>`, ou la texture de la base                                                              | un modèle `cross` sur chaque bloc de partie                                                                                                                                                                                                    |
| `portal`                                                       | `<name>`, ou celle du portail du Nether                                                                 | `cube_all` pour un bloc `fullCube`, comme l'est un bloc de portail sur 1.12.2 ; trois dalles de portail, une par axe, pour celui qui ne l'est pas, comme le portail de cadre d'une dimension                                                   |
| `banner`                                                       | sa propre feuille, voir [Bannières](#bannières)                                                         | le modèle de bannière du jeu                                                                                                                                                                                                                   |
| `container` avec `chestModel`                                  | la feuille de coffre nommée dans `chestModel`                                                           | le modèle `pack_chest` du mod                                                                                                                                                                                                                  |

Chaque texture est recherchée sous `textures/block/`, et le nom est la clé de la variante : un bloc enregistré sous `ruby_ore` attend donc `textures/block/ruby_ore.png` et rien d'autre n'est à écrire. Un bloc dont l'objet est dessiné à plat, une porte, une échelle, une torche, une pousse, une fleur, une canne, une liane ou une vitre, prend `textures/item/<name>.png` pour la main quand il existe, et sa texture de bloc sinon.

**Les objets** prennent `textures/item/<name>.png` et un modèle `item/generated` généré, ou `item/handheld` pour un outil. Livrez `models/item/<name>.json` pour les dessiner autrement.

**Les fluides** n'ont besoin d'aucun modèle ; il est généré à partir des textures `still` et `flow`.

**Un bloc à plusieurs variantes est en réalité plusieurs blocs.** Chaque clé sous `variants` est enregistrée séparément, et possède donc son propre blockstate, ses propres modèles et ses propres textures, nommés d'après la clé. Il n'existe pas de blockstate partagé portant une propriété `blocks`, et rien dans un blockstate n'a besoin de dire de quelle variante il s'agit : `blockstates/ruby_ore.json` est celui du minerai de rubis, et `blockstates/deep_ruby_ore.json` celui de la version profonde.

### Écrire les vôtres

*modèles, états de bloc et textures*

Tout ce qui est généré peut être remplacé. Un blockstate livré par le pack est utilisé tel quel, au format propre du jeu : les `variants` vanilla indexés sur les propriétés du bloc, ou `multipart`. Les propriétés sont celles du jeu pour chaque type : `axis` sur une bûche, `type` sur une dalle, `facing`, `half` et `shape` sur des escaliers, `facing`, `half`, `hinge` et `open` sur une porte, `facing`, `half` et `open` sur une trappe, `facing`, `in_wall` et `open` sur un portillon, `age` sur une culture et une canne, `stage` sur une pousse, `north`, `east`, `south`, `west` sur une barrière ou une vitre, avec `up` en plus sur un muret et une liane, `rotation` sur une bannière sur pied et `facing` sur une bannière murale, `axis` sur un portail, `facing` sur un portway qui définit `facing`, et `half` sur un qui définit `tall`, `attachment` et `facing` sur une cloche, `powered` étant laissé hors des clés. Un bloc `basic`, `ore`, `falling`, `leaves`, `flower` ou `container`, ou un portway qui ne définit aucun des deux, n'a qu'un seul état, de clé `""`.

Faites pointer les modèles vers les parents qui prennent des textures, non vers les modèles vanilla finis : `cube_all` prend un `all` ; `cube_column` un `end` et un `side` ; `cross` un `cross` ; les parents des escaliers `bottom`, `top` et `side` ; `fence_post` et `fence_side` une `texture` ; `template_wall_post` et `template_wall_side` un `wall` ; les modèles de vitre un `pane` et un `edge` ; les parents de porte un `top` et un `bottom` ; `template_orientable_trapdoor_*` et `template_fence_gate*` une `texture` ; `template_torch` un `torch` ; `crop` un `crop` ; `vine` et `ladder` leur propre nom. Un modèle qui nomme un modèle vanilla fini tel que `oak_door_bottom_left` en hérite aussi les textures, quoi que dise le blockstate.

### Bannières

*modèles, états de bloc et textures*

Une bannière est le seul type où la forme du bloc et la forme du modèle divergent, ce qui justifie de l'exposer en détail.

**Elle enregistre deux blocs.** Une seule définition vous donne la bannière sur pied sous votre propre nom et un second bloc nommé `<name>_wall` pour la bannière suspendue. Les deux ont besoin d'un blockstate ; seule la bannière sur pied reçoit un objet, et cet objet décide lequel des deux il place : la bannière sur pied quand vous cliquez sur le dessus d'un bloc, la murale quand vous cliquez sur un côté. Vous ne placez jamais directement le bloc mural, et il n'a besoin d'aucun objet propre.

**La bannière sur pied tourne en seizièmes.** Sa propriété est `rotation`, de `0` à `15`, car une bannière tourne par seizièmes et non par quarts. Le `y` d'un blockstate n'accepte que 0, 90, 180 et 270 : chaque rotation pointe donc vers un petit modèle distinct qui prend votre modèle de bannière pour parent et le fait tourner avec un `transform` :

```json
{
  "variants": {
    "rotation=0": { "model": "mypack:block/my_banner_rotation_0" },
    "rotation=1": { "model": "mypack:block/my_banner_rotation_1" }
  }
}
```

```json
{
  "parent": "mypack:block/my_banner",
  "transform": { "rotation": { "y": -22.5 }, "origin": "center" }
}
```

… et ainsi de suite jusqu'à `15`, chacun tournant de `-22.5` degrés de plus. Le signe correspond à celui des bannières du jeu, qui tournent de moins la rotation. Construisez le modèle orienté vers le sud, puisque c'est là que pointe une bannière posée par un joueur qui regarde vers le sud. Le bloc mural est un blockstate ordinaire avec les quatre entrées `facing` habituelles à 0, 90, 180 et 270, puisqu'il n'a rien de fractionnaire. Le blockstate Forge d'un pack 1.12.2 est converti exactement en ceci lors de la conversion du pack.

**Le modèle fait presque deux blocs de haut.** Une bannière occupe un bloc pour la pose et la collision, mais elle est dessinée bien au-delà, et un modèle qui s'arrête en haut de son propre bloc paraît rabougri. Les proportions de vanilla, en seizièmes de bloc, valent la peine d'être copiées à l'identique :

| Partie             | De     | À       |
| ------------------ | ------ | ------- |
| Poteau             | `0`    | `28`    |
| Barre transversale | `28`   | `29.33` |
| Tissu              | `2.67` | `29.33` |
| Largeur du tissu   | `1.33` | `14.67` |
| Tissu mural        | `-13`  | `13.67` |

Une bannière sur pied monte donc jusqu'à `29.33`, presque deux blocs, et une bannière murale pend de treize seizièmes *sous* le bloc qui la tient. Les éléments d'un modèle peuvent s'étendre de `-16` à `32`, donc les deux tiennent. La version murale n'a ni poteau ni barre transversale, seulement du tissu.

**Le tissu est deux fois plus haut que large, et votre texture doit l'être aussi.** Cette face mesure `13.33` sur `26.67`. Plaquez-y une texture carrée et le motif est écrasé de moitié en hauteur. Une texture de bloc ne peut pas elle-même être deux fois plus haute que large, car tout ce qui n'est pas carré est lu comme une animation ; la solution est donc une feuille carrée plus grande dont le tissu n'occupe qu'une partie : un fichier de 32×32 contenant le tissu sous forme d'une région de 16×32, adressée par `"uv": [0, 0, 8, 16]`, avec les bandes du poteau et de la barre transversale dans l'espace à côté. Les coordonnées UV vont toujours de 0 à 16 quelle que soit la résolution du fichier, si bien que les mêmes nombres valent pour toutes les tailles.

**Son objet veut un modèle à lui.** Un objet qui hérite d'un modèle aussi haut dépassera de son emplacement à l'échelle habituelle d'un bloc ; donnez donc à `models/item/<name>.json` son propre bloc `display`, avec l'échelle réduite et le tout translaté pour rentrer dans le cadre.

**Sans blockstate, elle est dessinée à partir d'une feuille.** Une bannière dont le pack ne livre aucun blockstate en reçoit un généré, et le moteur de rendu de bannières du jeu la dessine selon la forme de la bannière vanilla à partir de la feuille située à `textures/entity/banner/<name>.png`, organisée comme celle de la bannière vanilla. C'est un ajout de cette version ; les blocs sur pied et mural en décident chacun par leur propre blockstate.

**Elle n'a ni couleurs ni motifs.** Une bannière de pack ne porte pas de liste de couches comme les bannières vanilla. Le dessin est la texture, de la même façon que l'apparence d'une porte est sa texture, et une définition donne une bannière. La teindre et y empiler des motifs n'est pas à la portée d'un pack.

**Elle prend le `material` que vous lui donnez.** Une bannière de pierre se mine à la pioche comme la pierre qu'elle prétend être.

### Textures écrites sous forme de cartes de pixels

*modèles, états de bloc et textures*

Une texture peut être un fichier JSON plutôt qu'un PNG. Placez-le là où irait le PNG, avec `.json` ajouté à la fin du nom entier : `textures/block/panel.png.json` répond donc à toute demande de `textures/block/panel.png`. Rien d'autre ne change : les modèles pointent vers `mypack:block/panel` comme toujours, et l'atlas, les mipmaps et un `.mcmeta` d'animation fonctionnent tous, car ce que reçoit le jeu reste un PNG. Le pack d'exemple ne livre pas un seul PNG ; chacune de ses textures est une carte. Les couches compressées sont des cartes de pixels que RDPL construit en mémoire à partir de la texture de base, et un PNG du pack au chemin de texture de la couche remplace celui qui est généré.

```json
{
  "extends": "mypack:textures/block/panel_template",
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

| Clé       | Requis         | Valeur                    | Défaut | Rôle                                                                               |
| --------- | -------------- | ------------------------- | ------ | ---------------------------------------------------------------------------------- |
| `size`    | oui, ou hérité | `widthxheight`            |        | Nombre de pixels en largeur et en hauteur                                          |
| `rows`    | oui, ou hérité | liste de textes           |        | Une chaîne par rangée de pixels, un caractère par pixel, de haut en bas            |
| `palette` | oui, ou hérité | objet                     |        | Un caractère associé à une couleur, `#RRGGBB` ou `#AARRGGBB`                       |
| `extends` | non            | une autre carte de pixels |        | La carte dont celle-ci part                                                        |
| `tint`    | non            | objet avec `from` et `to` |        | Recolore tout ce qui est hérité le long d'un dégradé entre deux couleurs           |
| `notes`   | non            | objet                     |        | Un caractère associé à une ligne disant à quoi il sert, héritée et jamais dessinée |

**Il n'y a pas de nom à déclarer.** Le chemin du fichier est son nom, exactement comme pour un PNG : une carte située à `assets/mypack/textures/block/panel.png.json` est `mypack:block/panel` dans un modèle, et une carte située à `assets/mypack/textures/item/gem.png.json` est `mypack:item/gem` dans un modèle d'objet. Rien ne pointe spécialement vers une carte de pixels ; un bloc ou un objet nomme sa texture comme il l'a toujours fait et ne sait jamais laquelle des deux il a reçue. Cela signifie aussi que les dossiers de blocs et d'objets restent séparés, comme pour les PNG : `textures/block/gem.png.json` et `textures/item/gem.png.json` sont deux textures différentes, mises en cache dans deux fichiers différents.

**Toutes les tailles que vous voulez**, jusqu'à 4096 de côté, les deux côtés n'ayant pas besoin d'être égaux. `16x16` est une face de bloc ordinaire, `16x32` est le genre de bande haute dont une moitié de porte ou une animation a besoin. La taille est vérifiée et non devinée : donnez une ligne par rangée de pixels et un caractère par pixel en largeur, sinon la carte est refusée et le journal indique la rangée et ce qu'il y a trouvé. Un caractère sans couleur dans la palette est laissé transparent, si bien que `.` ou une espace fait un trou.

**Les modèles sont tout l'intérêt du système.** `extends` nomme une autre carte de pixels, sous la forme `namespace:path` ou d'un simple chemin dans le même pack, et le fichier qui l'étend hérite de son `size`, de ses `rows` et de sa `palette`. Tout ce qu'il nomme lui-même l'emporte, et il n'a pas besoin de tout nommer : une variante entière peut donc se réduire à une poignée de couleurs :

```json
{
  "extends": "mypack:textures/block/panel.png",
  "palette": { "s": "#AA7EB1", "d": "#8B6292", "e": "#6B4A72", "p": "#C5A1CB" }
}
```

C'est une seconde texture complète : la même forme en purpur, et si la forme est un jour redessinée dans le modèle, toutes les variantes suivent. Une variante peut à la place donner ses propres `rows` et garder la palette du modèle, ce qui est l'inverse : les mêmes couleurs dans un autre motif. L'héritage va jusqu'à huit niveaux de profondeur, une boucle est détectée et signalée, et une carte qui nomme un modèle que rien ne fournit est signalée au lieu d'être dessinée vide.

**Laquelle des deux textures sert de modèle** se décide selon celle qui contient le plus de distinctions, non selon celle qui a été dessinée en premier. Une variante donne une couleur à chaque caractère : tous les pixels que le modèle désigne par le même caractère ressortent donc de la même couleur dans la variante. Un minerai dessiné sur de la pierre ne peut donc pas hériter des `rows` de la pierre : la pierre désigne les positions des mouchetures comme de la pierre ordinaire, et rien de ce qu'une variante peut écrire ne scinde un caractère en deux. Retournez la chose et cela fonctionne. Prenez le minerai pour modèle, de sorte que les tons de la pierre et ceux du minerai aient chacun leurs propres caractères, et un second minerai se réduit à quatre couleurs :

```json
{
  "extends": "mypack:textures/block/ore_template",
  "palette": { "4": "#768291", "5": "#5E6977", "6": "#66717F", "7": "#848F9D" }
}
```

Une variante qui veut vraiment un motif différent donne ses propres `rows`, comme plus haut, et n'hérite alors que de la palette. Cela vaut la peine quand les couleurs sont l'essentiel et la forme accessoire ; quand c'est la forme qui compte, mettez la forme dans le modèle et laissez les variantes nommer des couleurs.

**Un modèle n'a pas besoin d'être une texture.** Une carte n'est servie au jeu que si son chemin se termine par `.png` : un modèle situé à `textures/block/ore_template.json` est donc invisible pour le jeu et n'existe que pour être étendu, alors qu'un modèle situé à `textures/block/ore_template.png.json` répondrait aussi aux demandes de `ore_template.png`. Nommez une forme partagée sans le `.png` et personne ne pourra la demander par accident.

**Un modèle peut être une vraie image plutôt qu'une carte.** Faites pointer `extends` vers un PNG fourni par n'importe quel pack ou par le jeu lui-même et la palette change de sens : les clés deviennent les couleurs déjà présentes dans cette image, les valeurs les couleurs à mettre à leur place. Rien n'est tracé et aucune `rows` n'est écrite, de sorte qu'un pack peut recolorer une texture de vanilla ou d'un mod sur place :

```json
{
  "extends": "minecraft:textures/block/coal_ore.png",
  "palette": {
    "#3F3F3F": "#C4353F",
    "#343434": "#8E2029",
    "#373737": "#A32A33",
    "#454545": "#DE5F68"
  }
}
```

C'est un minerai de rubis dans la pierre même de vanilla : les quatre tons des mouchetures sont échangés et tous les autres pixels restent tels quels. Une couleur que l'image ne contient pas ne correspond tout simplement jamais, et la taille vient de l'image à moins que vous n'en nommiez une, qui doit alors concorder.

`extends` préfère une carte de pixels : il cherche d'abord la carte à ce chemin et ne se rabat sur l'image que si aucun pack n'en fournit. Un nom qui n'est ni l'un ni l'autre est signalé au lieu d'être dessiné vide. S'appuyer sur une image est un travail côté client, puisque ce sont les ressources du jeu lui-même qui sont lues, et un serveur dédié ne le fait donc jamais.

**Un modèle peut être teinté plutôt que repeint.** `tint` nomme deux couleurs et recolore tout ce que la carte hérite le long du dégradé qui les sépare. La luminosité de chaque couleur héritée est sa place sur ce dégradé : le noir tombe sur `from`, le blanc sur `to`, et chaque ton intermédiaire est mélangé proportionnellement. La transparence est laissée telle quelle. Un modèle en niveaux de gris plus deux couleurs forment donc une variante complète :

```json
{
  "extends": "mypack:textures/item/materials/ingot.png",
  "tint": { "from": "#626669", "to": "#DBDFE2" }
}
```

`from` peut être omis, auquel cas c'est le noir et la teinte devient une multiplication ordinaire, de même forme qu'un `tintindex` au moment du rendu. La différence est que celle-ci est dessinée une fois dans le PNG puis mise en cache : elle ne coûte donc rien par image et atteint une texture que rien ne teinte, mais elle ne peut pas non plus suivre un biome comme le peuvent `grass` ou `foliage`.

Le modèle reste une carte ordinaire : ouvrez-le, regardez-le, et il s'affiche comme le gris qu'il est. Les deux couleurs acceptent `#RRGGBB`, `#AARRGGBB` ou un `0x` initial, et une valeur qui n'est aucun de ces formats laisse la carte non dessinée plutôt que de la dessiner dans la mauvaise couleur. Une teinte s'hérite comme tout le reste et la première rencontrée dans la chaîne l'emporte : la teinte propre à une variante prime donc sur celle de ce qu'elle étend. Elle fonctionne aussi sur un modèle d'image, où elle s'exécute après les échanges de couleurs de la palette.

**Une teinte est un dégradé entre deux couleurs**, elle ne convient donc qu'à une texture dont les tons s'y trouvent. Une forme à deux régions sans rapport, la pierre d'un minerai et ses mouchetures, n'en est pas une, et demande que sa palette soit écrite en entier.

**Savoir ce que signifient les caractères d'un modèle** est la partie ingrate quand on en étend un, et c'est à cela que sert le bloc `notes` ci-dessus : un caractère associé à une courte ligne, héritée comme l'est la palette et jamais dessinée. Étiquetez les caractères d'un modèle et quiconque l'étend sait lesquels surcharger.

`/rdpl pixelmap <namespace:path>` indique alors ce qu'une carte est réellement devenue, ce qui est le moyen fiable d'écrire une variante sans ouvrir tous les fichiers de la chaîne :

```
oretest:textures/block/ruby_ore.png is 16x16
  built from oretest:textures/block/ruby_ore.png.json
  built from oretest:textures/block/gem_ore.png.json
  rows come from oretest:textures/block/gem_ore.png.json
  1  #C4353F  17 pixel(s)  set by ruby_ore.png.json  ore body, most of every lump
  2  #8E2029   8 pixel(s)  set by ruby_ore.png.json  ore shadow, the darkest tone
  a  #747474  86 pixel(s)  set by gem_ore.png.json   stone, the commonest tone
```

Chaque caractère est listé avec sa couleur, le nombre de pixels qu'il couvre, le fichier de la chaîne qui l'a défini et ce que ce fichier dit de son rôle. Le chemin peut être donné sous la forme courte, `mypack:block/panel`, ou en entier. Un caractère affichant 0 pixel est un caractère que la palette nomme et que les rangées n'utilisent jamais, ce qui est généralement une faute de frappe dans une rangée.

**Les images dessinées sont conservées sur le disque** dans `rdploader/pixelmap-cache`, sous un dossier par namespace et nommées d'après la texture, avec en fin de nom un hash de leur source. Le hash couvre toute la chaîne, la carte elle-même et chaque modèle au-dessus d'elle : modifier un modèle change donc l'empreinte de toutes les variantes qui en héritent, et elles sont toutes redessinées. Quand une carte est redessinée, ses anciens fichiers sont balayés.

Le dossier est aussi parcouru à chaque analyse des packs, et toute image dont aucun pack ne fournit plus la carte est supprimée, de même que tout dossier resté vide. Renommez une texture, retirez un pack, supprimez une carte, et son image en cache disparaît avec elle au lieu de rester là pour toujours. Supprimer tout le dossier ne coûte que le temps de tout redessiner, et il est ignoré lors de l'analyse des packs, de sorte qu'il n'est jamais pris pour un pack.

Un PNG l'emporte toujours. Si `panel.png` et `panel.png.json` existent tous deux, le PNG est servi et la carte n'est jamais dessinée : une texture générée peut donc être remplacée plus tard par une texture peinte sans rien changer à ce qui y pointe.

**Personne n'a à écrire ces fichiers à la main.** Le dépôt fournit des scripts pour tout l'aller-retour dans `pixelmap/` : `png_to_pixelmap.py` transforme un PNG en carte, `convert_pack.py` le fait pour chaque texture d'un pack, et `verify_pack.py` dessine les cartes d'un pack converti et les compare aux PNG dont elles proviennent, de sorte qu'une conversion puisse être vérifiée avant de mettre les originaux de côté.

### Pièges à connaître

*modèles, états de bloc et textures*

**Un modèle qui nomme un modèle vanilla fini en hérite aussi les textures.** `torch`, `ladder`, `oak_door_bottom_left` et `wheat_stage0` portent tous leurs propres textures : un modèle qui pointe vers l'un d'eux obtient donc l'apparence de vanilla, quoi que vous mettiez à côté. Les modèles parents tels que `cube_all`, `cross` et `crop` prennent leurs textures du modèle qui les nomme et se comportent bien, ainsi que les modèles de porte, de trappe et de portillon.

**Les noms viennent du fichier de langue.** Un bloc ou un objet affiche sa clé brute tant que `lang/en_us.json` ne lui en donne pas une, et les clés sont celles du jeu : `block.mypack.ruby_ore` pour un bloc et l'objet qui le place, `item.mypack.ruby` pour un objet, `itemGroup.mypack.tab` pour un onglet créatif, `fluid_type.mypack.molten_ruby` et `fluid.mypack.molten_ruby` pour un fluide, `effect.mypack.ruby_sight` pour un effet de potion, `entity.mypack.angry_cow` pour une variante d'entité, `biome.mypack.ruby_forest` pour un biome. Un seul nom chacun ; rien sur cette version n'exige qu'une clé soit écrite deux fois.

## Faire en sorte que vanilla traite correctement votre bloc

*blocs et objets*

Vanilla vérifie l'identité de ses propres blocs à une douzaine d'endroits : un bloc de pack qui devrait manifestement fonctionner ne le fait donc souvent pas. Deux clés y remédient.

```json
{
  "material": "ground",
  "plantTypes": ["plains", "crop"],
  "behavesAs": ["till", "path"],
  "variants": { "ruby_grass": { "hardness": 0.6 } }
}
```

**`plantTypes`** liste les types de plantes que votre bloc accepte, de sorte que pousses, cultures et fleurs puissent y être plantées : `plains`, `desert`, `beach`, `cave`, `water`, `nether` et `crop`. **1.21.1** n'a aucun type de plante ; `bush` dans `behavesAs` fait ce que faisait `plains`, la liste de sols de la plante décide du reste, et la clé est lue puis ignorée.

**`behavesAs`** fait traiter votre bloc par vanilla comme l'un des siens :

| Valeur    | Rôle                                                                                                                    |
| --------- | ----------------------------------------------------------------------------------------------------------------------- |
| `till`    | Une houe le transforme en terre labourée, ou en ce que nomme `hoeTillsInto` dans la configuration                       |
| `path`    | Une pelle le transforme en chemin en terre, ou en ce que nomme `shovelPathBecomes`                                      |
| `bush`    | Fleurs, herbe et pousses peuvent y être plantées et y rester, comme sur la terre. Équivaut à `plains` dans `plantTypes` |
| `animals` | Les animaux y apparaissent à la lumière, comme sur l'herbe                                                              |

### Boucliers contre les apparitions et la météo

Un bloc peut empêcher les mobs d'apparaître autour de lui, tenir la météo à l'écart du sol qui l'entoure, ou les deux.

```json
{
  "blocksSpawns": { "radius": 48, "mobs": "hostile", "entities": ["minecraft:zombie", "minecraft:skeleton"] },
  "blocksWeather": { "radius": 32 },
  "variants": { "ward_stone": { "hardness": 2.0 } }
}
```

**`blocksSpawns`** arrête les apparitions naturelles dans un cube autour du bloc, à `radius` blocs dans toutes les directions, dessus et dessous compris. Les générateurs, les œufs d'apparition, les commandes et la reproduction fonctionnent toujours. Il agit dès que le bloc est posé et s'arrête quand il est cassé.

| Clé        | Valeur                          | Défaut    | Rôle                                                                                                                                                               |
| ---------- | ------------------------------- | --------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `radius`   | 1 à 128                         | 32        | Portée du bloc                                                                                                                                                     |
| `mobs`     | `hostile`, `passive`, `all`     | `hostile` | Quels mobs sont arrêtés : les monstres, tout le reste, ou les deux                                                                                                 |
| `entities` | liste d'ids d'entités ou `#tag` | aucun     | N'arrête que ceux-ci, toujours dans `mobs`. Un identifiant inconnu est consigné dans le journal et ignoré. Un `#tag` arrête toutes les entités de cette étiquette. |

**`blocksWeather`** garde la pluie et la neige hors de chaque colonne à moins de `radius` blocs en largeur, à toute hauteur. Aucune neige ne s'y dépose, y compris la neige saisonnière, l'eau ne gèle pas, les chaudrons ne se remplissent pas et la foudre ne frappe pas. Les joueurs avec RDPL n'y voient ni pluie ni neige tomber et n'entendent pas la pluie. La neige déjà au sol fond toujours. Une dimension dotée de son propre rendu météo y dessine tout de même sa pluie.

| Clé      | Valeur  | Défaut | Rôle                            |
| -------- | ------- | ------ | ------------------------------- |
| `radius` | 1 à 128 | 32     | Portée en blocs dans la largeur |

## Objets

*blocs et objets*

`<namespace>/items/*.json`

Chaque clé à l'intérieur de `variants` est un objet, enregistré sous le namespace du pack : un fichier contenant `ruby_apple` et `dried_ruby_apple` enregistre donc `mypack:ruby_apple` et `mypack:dried_ruby_apple` ; le nom du fichier lui-même ne sert qu'à regrouper. Le modèle de chacun est généré à partir de `textures/item/<name>.png`, à moins que le pack ne livre `models/item/<name>.json`.

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin. Une clé marquée pour un type n'est lue que par ce type.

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
  "rollStore": "dice_total",
  "locates": "Village",
  "passesTurn": false,
  "attackReach": 3.0,
  "sweep": { "shape": "box", "damage": 0.5 },
  "combo": { "window": 30, "steps": [ { "damage": 1.0 }, { "damage": 2.0 } ] },
  "fireSeconds": 5,
  "finisher": { "targets": ["minecraft:skeleton"], "damage": 20.0 },
  "curioSlot": "ring",
  "wornEffects": [ { "potion": "minecraft:speed", "amplifier": 1 } ],
  "wornAttributes": [ { "attribute": "maxHealth", "amount": 10.0, "operation": 0 } ],
  "sleepingBag": true,
  "container": "minecraft:glass_bottle",
  "crop": "mypack:ruby_crop",
  "soil": "minecraft:farmland",
  "potionTypes": ["mypack:ruby_tonic"],
  "requires": ["mypack"],
  "variants": {
    "ruby_apple": {
      "maxSize": 64,
      "rarity": "rare",
      "healAmount": 6,
      "saturation": 0.8,
      "tags": ["forge:foods"],
      "potion": "minecraft:speed,600,1"
    },
    "dried_ruby_apple": { "healAmount": 3, "saturation": 0.4 }
  }
}
```

### Types d'objets

*objets*

| Type            | Ce que vous obtenez                                                                                                                                                       |
| --------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `basic`         | Un objet simple. Utilisé quand `type` est absent                                                                                                                          |
| `food`          | Se mange, avec faim et saturation                                                                                                                                         |
| `drink`         | Se boit plutôt que se mange, et rend un conteneur vide                                                                                                                    |
| `tool`          | Pioche, hache, pelle, houe ou épée à partir d'un matériau                                                                                                                 |
| `armor`         | Casque, plastron, jambières ou bottes à partir d'un matériau                                                                                                              |
| `seed`          | Plante l'une de vos cultures                                                                                                                                              |
| `potion`        | Applique vos effets de potion à l'utilisation                                                                                                                             |
| `potion_bottle` | Contient vos types de potions, et les montre dans un onglet créatif                                                                                                       |
| `portway`       | Se rend à un relais : ouvre le menu de toutes les étapes ou va à celui auquel il est lié. Voir [Relais](#relais)                                                          |
| `container`     | Une bourse : un inventaire porté en main, ou sur soi, voir [Conteneurs](#conteneurs)                                                                                      |
| `bow`           | Un arc avec sa propre durabilité, son objet de réparation, ses dégâts de flèche, sa vitesse de flèche, son temps de tir et sa dispersion. Ses clés sont décrites plus bas |

Un `potion_bottle` liste ce qu'il peut contenir avec `potionTypes`, un tableau de noms de types de potions tel que `["mypack:ruby_tonic"]`. Un objet dont la liste est vide n'enregistre rien, et le journal le signale.

```json
{
  "type": "potion_bottle",
  "potionTypes": ["mypack:ruby_tonic"],
  "splash": "mypack:splash_bottle",
  "lingering": "mypack:lingering_bottle"
}
```

| Clé         | Signification                                                                                                                                                            |
| ----------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `splash`    | Un nom d'objet, tel qu'un autre `potion_bottle` ou `minecraft:splash_potion`. La poudre à canon dans le support d'alchimie transforme ce flacon en lui. Par défaut aucun |
| `lingering` | Un nom d'objet que le souffle de dragon transforme la forme `splash` en, donc il a besoin de `splash`. Par défaut aucun                                                  |

Un objet simple doté de `locates` est une boussole de repérage. Un clic droit cherche le lieu le plus proche portant ce nom et oriente l'objet vers lui, et le porteur est informé de l'endroit où l'aiguille s'est arrêtée. Le nom est une structure vanilla comme `Village`, l'identifiant d'un biome comme `minecraft:river`, ou un nom enregistré avec `locateAs`. L'objet ne se cumule pas, et `cooldown` fixe le temps pendant lequel il refuse une nouvelle recherche.

`<namespace>/items/*.json`

```json
{
  "locates": "Village",
  "locatesEye": true,
  "locatesSound": "minecraft:entity.ender_eye.launch",
  "locatesRange": 2000,
  "variants": {
    "seeker": { "meta": 0, "maxSize": 1 }
  }
}
```

Un nom `locates` qui commence par `#` est une balise de structure : l'objet trouve la structure la plus proche de cette balise.

La cible est conservée dans la pile : l'objet continue de la montrer jusqu'au prochain clic droit, et tourne sur lui-même dans toute autre dimension. L'aiguille est dessinée par le modèle propre à l'objet, qui reprend la même surcharge `angle` que la boussole vanilla, une entrée par image :

`assets/mypack/models/item/seeker.json`

```json
{
  "parent": "item/generated",
  "textures": {
    "layer0": "mypack:item/seeker_16"
  },
  "overrides": [
    { "predicate": { "angle": 0.0 }, "model": "mypack:item/seeker_16" },
    { "predicate": { "angle": 0.03125 }, "model": "mypack:item/seeker_17" },
    { "predicate": { "angle": 0.0625 }, "model": "mypack:item/seeker_18" }
  ]
}
```

Un objet simple avec `sleepingBag` est un sac de couchage. Un clic droit sur le dessus d'un bloc solide, la nuit, allonge celui qui le tient sur le bloc au-dessus. Les conditions sont celles d'un lit : la nuit, une dimension où l'on peut dormir et aucune créature hostile à moins de huit blocs. La nuit est passée quand tous les joueurs dorment, comme avec les lits. Se réveiller ne change pas le point d'apparition, et le sac reste dans l'inventaire. `cooldown` l'empêche d'être réutilisé aussitôt.

### Disques musicaux

*objets*

```json
{
  "type": "record",
  "jukebox": { "sound": "mypack:song", "ticks": 2400, "comparator": 5 }
}
```

| Clé                  | Type              | Défaut | Ce que ça fait                                                                                             |
| -------------------- | ----------------- | ------ | ---------------------------------------------------------------------------------------------------------- |
| `jukebox`            | objet             | aucun  | Requis pour un objet `record`. Sans lui, ou sans `jukebox.sound`, l'objet n'enregistre rien                |
| `jukebox.sound`      | nom de son        | aucun  | La chanson qu'une boîte à musique joue                                                                     |
| `jukebox.ticks`      | entier, 1 et plus | aucun  | La durée de la chanson en ticks. Omise, la chanson ne se termine jamais d'elle-même                        |
| `jukebox.comparator` | entier, -1 à 15   | `-1`   | Le niveau de redstone que délivre une boîte à musique pendant que le disque joue. `-1` délivre le niveau 1 |

### Clés de fichier d'objet

*objets*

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
  ],
  "variants": {
    "commlink": {}
  }
}
```

| Clé                   | Requis        | Valeur                                                      | Défaut                     | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| --------------------- | ------------- | ----------------------------------------------------------- | -------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `variants`            | oui           | objet associant nom de variante et variante                 |                            | Un objet par entrée. La clé est son nom de registre, et nomme son modèle, sa texture et sa clé de langue                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `type`                | non           | l'un des types ci-dessus                                    | `basic`                    | Le type que prend l'objet                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `creativeTab`         | non           | nom d'onglet                                                | aucun                      | L'onglet où il apparaît, voir [Onglets créatifs](03-blocks-and-items-2.md#onglets-créatifs)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `material`            | tool, armor   | nom de matériau                                             | aucun                      | Lequel de vos matériaux le compose                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `toolClass`           | tool          | `pickaxe`, `axe`, `shovel`, `sword`                         | aucun                      | De quel outil il s'agit. Une `sword` est un outil de 1.12.2 et non une épée vanilla : elle frappe à 3 plus les `damage` du matériau, mine les blocs dont le `harvestTool` est `sword`, accepte les enchantements de minage, et ne fait ni attaque balayée ni coupe les toiles d'araignée                                                                                                                                                                                                                                                                                                                          |
| `slot`                | armor         | `head`, `chest`, `legs`, `feet`                             | aucun                      | Où il se porte. `helmet`, `chestplate`, `leggings` et `boots` fonctionnent aussi                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `eat`                 | food          | booléen                                                     | `false`                    | `true` : utilise l'animation de repas. `false` : pas d'animation de repas                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `alwaysEdible`        | food          | booléen                                                     | `false`                    | `true` : peut se manger avec une barre de faim pleine. `false` : seulement quand on a faim, comme en vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `useDuration`         | drink, potion | entier, en ticks                                            | `32`                       | Pour `drink` et `potion` : le temps que prend l'action de boire, en ticks (20 ticks = 1 seconde). Les autres types l'ignorent                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `attackReach`         | non           | flottant, blocs                                             | `3.0`                      | Jusqu'où porte un coup avec l'objet dans la main principale. Vaut aussi pour le clic droit sur des créatures. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `sweep`               | non           | objet                                                       | aucun                      | Blesse aussi d'autres créatures autour d'un coup à pleine force. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `combo`               | non           | objet                                                       | aucun                      | Les coups portés à au plus `window` ticks d'écart parcourent `steps`. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `fireSeconds`         | non           | entier, 0 ou plus                                           | `0`                        | Met en feu la créature touchée pendant ce nombre de secondes. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `fireSkips`           | non           | liste d'identifiants d'entités ou de types                  | aucun                      | Créatures qu'un coup porté n'enflamme jamais, comme celles que `finisher` gère déjà. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `finisher`            | non           | objet                                                       | aucun                      | Un coup de grâce contre les mobs listés, porté après le coup du jeu. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `chargeLeap`          | non           | objet                                                       | aucun                      | Maintenir l'utilisation puis la relâcher pour lancer le joueur. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `landingSlam`         | non           | objet                                                       | aucun                      | Un atterrissage après assez de temps en l'air blesse et touche tout ce qui est proche. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `onHit`               | non           | tableau d'objets                                            | aucun                      | Chaque entrée applique un effet de potion et/ou des dégâts de zone quand un coup touche. Voir [Armes](#armes)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `unbreakable`         | non           | `true` ou `false`                                           | `false`                    | L'objet ne s'use pas et n'affiche aucune barre de durabilité                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `noBlockBreak`        | non           | booléen                                                     | `false`                    | Un coup avec l'objet dans la main principale ne casse aucun bloc, comme une épée créative                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `attackSpeed`         | non           | flottant                                                    | adapté à la classe d'outil | Pour `tool`, l'attribut de vitesse d'attaque, celui d'une épée étant `-2.4`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `cooldown`            | non           | entier, en ticks                                            | `0`                        | Pour `food`, `drink` et `potion`, durée pendant laquelle l'objet refuse une nouvelle utilisation après avoir été consommé ; pour un objet avec `rolls`, le délai entre deux lancers ; pour un objet avec `runs`, le délai avant le clic droit suivant, affiché comme le balayage de délai vanilla                                                                                                                                                                                                                                                                                                                 |
| `container`           | drink         | nom d'objet                                                 | aucun                      | Ce qui reste, comme une fiole. Sur un objet `container`, cette clé désigne à la place les réglages propres de la bourse, voir [Conteneurs](#conteneurs)                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `crop`                | seed          | nom de bloc                                                 | aucun                      | La culture qu'il plante                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `soil`                | seed          | nom de bloc                                                 | `minecraft:farmland`       | Ce sur quoi il peut être planté                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `rolls`               | non           | `coin`, `d6`, `2d6+1`, un dé ou un paquet                   | aucun                      | Pour un objet simple, un clic droit lance comme le ferait `/rdplserver game` et l'annonce au public par défaut du pack. Voir [Dés et paquets](08-game-modes.md#dés-et-paquets)                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `rollStore`           | non           | nom d'un objectif                                           | aucun                      | Pour un objet avec `rolls`, l'objectif du tableau des scores qui reçoit le total du lancer comme score de son porteur à chaque utilisation. Un objectif qui n'existe pas fait refuser le lancer par une ligne de chat                                                                                                                                                                                                                                                                                                                                                                                             |
| `portway`             | portway       | objet                                                       | aucun                      | Les réglages d'un objet de voyage : les [clés de relais](#relais) qui valent pour un voyage, plus `consume` et `bind`. Voir [Objets de voyage](#objets-de-voyage)                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `locatesEye`          | non           | booléen                                                     | `false`                    | `true` : pour un objet qui `locates`, un clic droit qui trouve le lieu lance aussi un œil de l'Ender depuis le porteur vers lui, en volant comme un œil de l'Ender vanilla                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `locatesSound`        | non           | identifiant d'événement sonore                              | aucun                      | Pour un objet qui `locates`, un son joué au porteur à chaque clic droit, comme `minecraft:entity.ender_eye.launch`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `locatesRange`        | non           | entier, blocs                                               | `0`                        | Pour un objet qui `locates`, à quelle distance peut se trouver le lieu, mesurée à plat depuis le porteur. Un lieu plus éloigné compte comme non trouvé. `0` ne fixe aucune limite                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `curioSlot`           | non           | nom d'un emplacement Curios                                 | aucun                      | L'emplacement Curios dans lequel l'objet peut être porté, pour tout type d'objet. Ignoré si Curios n'est pas installé                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `wornEffects`         | non           | liste d'effets                                              | aucun                      | Effets de potion maintenus sur le porteur tant que l'objet est dans son emplacement Curios, sous la forme `potion`, `amplifier`, `ambient` et `showParticles`                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `wornAttributes`      | non           | liste de modifications d'attributs                          | aucun                      | Modifications d'attributs maintenues sur le porteur tant que l'objet est dans son emplacement Curios, sous la forme `attribute`, `amount` et `operation`                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `firework`            | non           | objet                                                       | aucun                      | Un clic droit lance ou fait éclater un feu d'artifice, pour tout type d'objet. Voir [Feux d'artifice](#feux-dartifice)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `locates`             | non           | `Village`, `minecraft:river`                                | aucun                      | Sur un objet simple, un clic droit cherche le lieu le plus proche de ce nom et oriente l'objet vers lui, comme une boussole. Le nom est une structure ou un biome vanilla, ou un nom enregistré avec `locateAs`. L'objet ne se cumule pas (pile de 1). Voir le paragraphe sur la boussole de repérage, plus haut                                                                                                                                                                                                                                                                                                  |
| `passesTurn`          | non           | booléen                                                     | `false`                    | `true` : pour un objet simple, un clic droit passe le tour de celui qui le tient, comme le fait `/rdplserver game pass`. `false` : un clic droit ne passe pas le tour. Voir [Tours](08-game-modes.md#tours)                                                                                                                                                                                                                                                                                                                                                                                                       |
| `needs`               | non           | objet                                                       | aucun                      | Ce qu'un joueur doit remplir pour utiliser l'objet du tout. Un joueur qui ne le remplit pas ne peut ni faire un clic droit ni frapper avec l'objet, et on lui dit qu'il ne peut pas encore l'utiliser. Les clés sont `advancement` et les clés permanentes de `unlock` d'une porte : `team`, `notTeam`, `anyTeam`, `tag`, `objective` avec `scoreAtLeast`, et `scoreOf`                                                                                                                                                                                                                                           |
| `fallImmune`          | non           | booléen                                                     | `false`                    | Armure uniquement. `true` sur une pièce `feet` : celui qui la porte ne subit aucun dégât de chute. Un autre emplacement ou un autre type journalise une erreur, et la clé est ignorée                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `explosionResistance` | non           | flottant, 0 à 1                                             | `0`                        | Armure uniquement. La part des dégâts d'explosion retirée, `0.1` vaut dix pour cent. Additionnée sur les pièces portées et plafonnée à `1`. Elle est retirée avant que les points d'armure ne comptent                                                                                                                                                                                                                                                                                                                                                                                                            |
| `knockbackResistance` | non           | nombre de 0 à 1                                             | `0`                        | Armure seulement. Résistance au recul ajoutée tant que la pièce est portée dans son propre emplacement : `0.6` vaut soixante pour cent, et `1` ne donne aucune résistance. Elle s'ajoute à la résistance générique au recul du porteur et disparaît quand la pièce est retirée                                                                                                                                                                                                                                                                                                                                    |
| `attractItems`        | non           | objet                                                       | aucun                      | Attire vers le porteur les objets lâchés, à chaque tick : sur une armure tant qu'elle est portée, sur tout autre objet tant qu'il est dans la main principale                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `heldSound`           | non           | nom de son                                                  | aucun                      | Un son qui tourne en boucle pour le joueur qui tient l'objet dans l'une des mains, comme le bourdonnement d'un sabre laser, et qui s'arrête dès que l'objet est changé ou rangé. Seul le porteur l'entend, à plein volume et sans direction. Le son n'a besoin d'aucune entrée `sounds.json` autre que celle qui nomme le fichier                                                                                                                                                                                                                                                                                 |
| `sleepingBag`         | non           | booléen                                                     | `false`                    | `true` : pour un objet simple, un clic droit sur le dessus d'un bloc allonge celui qui le tient pour dormir et passe la nuit comme un lit. Ne change jamais le point d'apparition et n'est pas consommé. Ne marche que là où l'on peut dormir. Ignoré si l'objet a aussi `locates`, `rolls` ou `passesTurn`. `false` : un clic droit ne couche pas celui qui le tient                                                                                                                                                                                                                                             |
| `runs`                | non           | identifiant de fonction                                     | aucun                      | Pour un objet simple, un clic droit, dans les airs ou sur un bloc, exécute la fonction en tant que le porteur et à sa position, côté serveur. Elle s'exécute après le geste fixe de `rolls`, `locates`, `passesTurn` ou `sleepingBag` quand l'objet en a un. Une fonction qu'aucun pack ne fournit est journalisée et rien ne s'exécute. Sans elle, un clic droit fait ce qu'il faisait avant                                                                                                                                                                                                                     |
| `script`              | non           | texte                                                       | aucun                      | Un script exécuté au clic droit, voir [Scripts](09-control-1.md#scripts). Il peut être défini avec `runs`. Un script dont le résultat est `"cancel"` ignore le délai de l'objet                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `scriptFile`          | non           | chemin                                                      | aucun                      | Idem, sous forme de chemin dans `scripts/` se terminant par `.js`, voir [Scripts](09-control-1.md#scripts)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `requires`            | non           | liste d'ids de mods ou de namespaces de packs               | aucun                      | Le fichier est ignoré à moins que tous soient présents                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |
| `weight`              | non           | nombre à partir de 0                                        | aucun                      | Poids porté d'un de ces objets (pour un bloc, celui de son objet), dans l'unité des fichiers de poids. L'emporte sur chaque entrée des fichiers de poids. Voir [Poids des objets](04-crafting-loot-and-trade.md#poids-des-objets)                                                                                                                                                                                                                                                                                                                                                                                 |
| `fireResistant`       | non           | booléen                                                     | `false`                    | `true` : l'objet lâché ne brûle pas dans le feu ni dans la lave                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `rarity`              | non           | `common`, `uncommon`, `rare`, `epic` ou une couleur de chat | `common`                   | Définit la rareté de l'objet, qui colore son nom. Une couleur telle que `gold` ou `dark_purple` fonctionne aussi. Elle l'emporte sur la `rarity` propre à chaque variante. Un nom inconnu journalise une erreur et l'objet devient `common`                                                                                                                                                                                                                                                                                                                                                                       |
| `rarityWhen`          | non           | liste d'objets                                              | aucune                     | Une rareté qui dépend de la pile. Chaque entrée a une `rarity`, écrite comme ci-dessus, et un `nbt` (SNBT que le `minecraft:custom_data` de la pile doit contenir), un `damage` (la valeur de dégâts de la pile), ou les deux. La première entrée qui correspond l'emporte sur `rarity`. Une pile qui porte son propre composant `minecraft:rarity` le garde                                                                                                                                                                                                                                                      |
| `glint`               | non           | booléen                                                     | inchangé                   | `true` : l'objet affiche toujours le reflet d'enchantement. `false` : il ne l'affiche jamais, même enchanté                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `enchantability`      | non           | entier, 0 ou plus                                           | inchangé                   | Qualité des enchantements qu'une table donne à l'objet. L'or vaut 22. Elle ne rend pas un objet enchantable : une table ne prend toujours qu'un objet non empilable doté de durabilité, ou que les règles d'enchantement autorisent, et ne propose que les enchantements qui lui conviennent                                                                                                                                                                                                                                                                                                                      |
| `full3d`              | non           | booléen                                                     | selon `type`               | `true` : tenu comme un outil ou une épée. `false` : tenu comme un objet simple. Il choisit le parent du modèle généré, donc il ne fait rien lorsque le pack fournit son propre modèle d'objet                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `attributes`          | non           | objet                                                       | aucun                      | Modificateurs d'attributs ajoutés à ceux de l'objet, comme `{"attackDamage": 4}`. La forme longue, `{"attackDamage": {"amount": 4, "operation": 0, "slot": "mainhand"}}`, fixe aussi l'`operation` (`0` ajoute, `1` multiplie la base, `2` multiplie le total) et le `slot` : `mainhand`, `offhand`, `feet`, `legs`, `chest` ou `head`. Sans `slot`, l'emplacement naturel de l'objet est utilisé : son emplacement d'armure pour une armure, la main principale sinon. Les modificateurs s'ajoutent à ceux de l'objet, et une pile qui porte déjà ses propres modificateurs d'attributs est laissée telle quelle |
| `repair`              | non           | `false`, ou un id d'objet, `#tag` ou `*`                    | aucun                      | `false` refuse la réparation à l'enclume, même si deux objets identiques se combinent encore. Une chaîne est ce qui répare l'objet, au coût vanilla. `true` ou une chaîne vide journalise une erreur et laisse la réparation telle quelle. Le `repair` propre à l'objet l'emporte sur tout fichier de règles d'enclume. Sur un `bow`, une chaîne reste le matériau de réparation propre à l'arc, comme avant                                                                                                                                                                                                      |

### Feux d'artifice

*objets*

Un objet `firework` sur n'importe quel objet, quel que soit son `type`, fait lancer une fusée au clic droit. La fusée est une fusée vanilla : son vol, son éclatement vanilla et ses dégâts fonctionnent comme d'habitude, et les éclatements de particules propres à l'objet viennent s'y ajouter.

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
    "burst": [
      { "particle": "mypack:popcorn", "count": 60, "speed": 0.35, "pattern": "fountain", "sound": "minecraft:entity.firework_rocket.blast" },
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

| Clé          | Requis | Valeur                           | Défaut   | Ce qu'elle fait                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ------------ | ------ | -------------------------------- | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `firework`   | non    | objet                            | aucun    | Un clic droit avec l'objet lance ou fait éclater un feu d'artifice                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `replaceUse` | non    | booléen                          | `false`  | `false` : un objet qui a déjà un clic droit (nourriture, boisson, outil, `rolls`, `locates`, etc.) le garde, et le feu d'artifice ne part qu'en étant accroupi. Un objet sans usage propre tire sur un simple clic. `true` : un simple clic tire toujours et l'usage propre de l'objet est perdu                                                                                                                                                                                                                                                        |
| `mode`       | non    | `launch` ou `burst`              | `launch` | `launch` : une fusée monte pendant `flight` puis éclate. `burst` : la fusée éclate aussitôt sur la cible                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| `on`         | non    | `block`, `air` ou `both`         | `block`  | `block` : clic droit sur un bloc, et la fusée se dresse sur la face visée comme une fusée vanilla. `air` : clic droit en l'air, et elle part à 2 blocs dans la direction du regard. `both` : l'un ou l'autre                                                                                                                                                                                                                                                                                                                                            |
| `flight`     | non    | entier de `0` à `3`              | `1`      | Durée du vol comme dans vanilla, où `1` vaut environ une seconde                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `consume`    | non    | booléen                          | `true`   | `true` : un objet est consommé par lancer. Le mode Créatif n'en consomme jamais. `false` : aucun objet n'est consommé                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `dispense`   | non    | booléen                          | `true`   | `true` : un distributeur tire l'objet comme une fusée : `launch` du côté vers lequel il est tourné, `burst` sur le bloc devant lui. `false` : le distributeur lâche l'objet comme il le fait sans `firework`                                                                                                                                                                                                                                                                                                                                            |
| `explosions` | non    | liste                            | aucun    | Les éclatements vanilla, chacun avec les clés ci-dessous. Une liste vide signifie ni éclatement vanilla ni dégâts vanilla                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `detonate`   | non    | identifiant de fonction ou objet | aucun    | Une fonction exécutée à la position de la fusée à chaque détonation, côté serveur. L'événement de script `firework_burst` se déclenche au même moment. Une fonction qu'aucun pack ne fournit est journalisée et rien ne s'exécute. La forme objet accepte `runs`, `script` ou `scriptFile`, `args` et `include`, tous facultatifs, comme dans [Scripts dans toute définition](09-control-1.md#scripts-dans-toute-définition). La fonction s'exécute d'abord, puis le script, avec `pos` disponible. Un script en échec est journalisé et ne change rien |
| `burst`      | non    | objet ou liste d'objets          | aucun    | Les éclatements propres à l'objet : des particules d'objet projetées depuis la position de la fusée à sa détonation. Un objet seul compte comme une liste d'un élément                                                                                                                                                                                                                                                                                                                                                                                  |

**Clés d'une entrée `explosions`**

| Clé                | Requis | Valeur                                                   | Défaut                       | Ce qu'elle fait                                                                        |
| ------------------ | ------ | -------------------------------------------------------- | ---------------------------- | -------------------------------------------------------------------------------------- |
| `shape`            | non    | `small_ball`, `large_ball`, `star`, `creeper` ou `burst` | `small_ball`                 | La forme vanilla de cet éclatement                                                     |
| `colors`, `fade`   | non    | liste de couleurs hexadécimales                          | `colors` blanc, `fade` aucun | Les couleurs et les couleurs vers lesquelles il s'estompe, comme les teintures vanilla |
| `trail`, `twinkle` | non    | booléen                                                  | `false`                      | `true` : la traînée et le scintillement de vanilla. `false` : ni l'un ni l'autre       |

**Clés d'une entrée `burst`**

| Clé        | Requis                 | Valeur                                   | Défaut                                               | Ce qu'elle fait                                                                                                                                                                                                                                                                                                                      |
| ---------- | ---------------------- | ---------------------------------------- | ---------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `particle` | oui                    | nom d'objet                              | aucun                                                | L'objet dont l'icône sert aux particules. Sans lui, l'entrée est ignorée avec une erreur dans le journal                                                                                                                                                                                                                             |
| `texture`  | non                    | chemin de texture                        | aucun                                                | Une particule dessinée à partir d'une texture au lieu d'un objet : `mypack:particle/popcorn` correspond à `assets/mypack/textures/particle/popcorn.png`. Nécessite RDPL côté client ; un client sans lui ne voit aucune particule issue de cette entrée. Si `particle` et `texture` sont tous deux renseignés, `texture` est utilisé |
| `count`    | non                    | entier de `1` à `200`                    | `40`                                                 | Nombre de particules                                                                                                                                                                                                                                                                                                                 |
| `speed`    | non                    | décimal                                  | `0.3`                                                | Vitesse des particules, en blocs par tick                                                                                                                                                                                                                                                                                            |
| `pattern`  | non                    | `sphere`, `ring`, `fountain` ou `points` | `sphere`                                             | `sphere` : dans toutes les directions. `ring` : un cercle horizontal à plat. `fountain` : un cône vers le haut. `points` : la liste `points`                                                                                                                                                                                         |
| `points`   | avec `pattern: points` | liste de `[x, y, z]`                     | aucun                                                | Une particule par point, projetée dans cette direction mise à l'échelle de `speed`. `count` est ignoré. Sans point utilisable, l'entrée est ignorée                                                                                                                                                                                  |
| `spread`   | non                    | décimal de `0` à `1`                     | `0`                                                  | Variation aléatoire ajoutée à chaque direction                                                                                                                                                                                                                                                                                       |
| `delay`    | non                    | entier de `0` à `40`                     | `0`                                                  | Ticks après la détonation auxquels cette entrée part, depuis l'endroit où la fusée a éclaté                                                                                                                                                                                                                                          |
| `sound`    | non                    | nom de son                               | l'explosion quand `explosions` est vide, sinon aucun | Un son que le serveur joue à la détonation. L'éclatement vanilla joue le sien                                                                                                                                                                                                                                                        |

**N'importe quelle forme est une donnée.** Un motif `points` prend les directions que vous écrivez, donc un cœur, une lettre ou un anneau de grains n'a besoin d'aucun code. Donnez-lui autant d'entrées que la forme en demande, et servez-vous de `delay` pour en dessiner une après l'autre.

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

**Fabriquer un feu d'artifice**

Un pack peut fabriquer une fusée et une étoile comme recettes qui lui sont propres. Les recettes sont dynamiques : aucune des deux ne figure dans le livre de recettes ni dans JEI. Une fusée fabriquée décolle avec le vol et les éclats vanilla issus de sa grille, et non avec `flight` et `explosions` de l'objet `firework` de l'objet ; ses propres entrées `burst` proviennent toujours de cet objet. Une fusée fabriquée sans étoile n'a aucun éclat vanilla, et `explosions` n'est pas ajouté, comme dans vanilla.

```json
{
  "type": "resourcedatapackloader:firework_rocket",
  "result": { "id": "mypack:popcorn_rocket", "count": 3 },
  "paper": { "item": "minecraft:paper" },
  "powder": { "item": "minecraft:gunpowder" },
  "star": { "item": "mypack:popcorn_star" },
  "maxPowder": 3
}
```

```json
{
  "type": "resourcedatapackloader:firework_star",
  "result": { "id": "mypack:popcorn_star" },
  "powder": { "item": "minecraft:gunpowder" },
  "shapes": [
    { "ingredient": { "item": "mypack:kernel" }, "shape": "large_ball" },
    { "ingredient": { "item": "mypack:corn_cob" }, "shape": "star" }
  ],
  "flicker": { "item": "minecraft:glowstone_dust" },
  "trail": { "item": "minecraft:diamond" }
}
```

**Clés d'une recette de fusée**

| Clé         | Obligatoire | Valeur                                   | Défaut                                    | Effet                                                                                                                                             |
| ----------- | ----------- | ---------------------------------------- | ----------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`      | oui         | `resourcedatapackloader:firework_rocket` | aucun                                     | Le type de recette                                                                                                                                |
| `result`    | non         | objet avec `id` et `count`               | `minecraft:firework_rocket`, quantité `3` | La fusée fabriquée                                                                                                                                |
| `paper`     | non         | objet                                    | `minecraft:paper`                         | Le seul papier que la grille prend                                                                                                                |
| `powder`    | non         | objet                                    | `minecraft:gunpowder`                     | Le vol : le nombre de poudre dans la grille, de `1` à `maxPowder`                                                                                 |
| `star`      | non         | objet                                    | `minecraft:firework_star`                 | Chaque étoile de la grille ajoute son éclat vanilla, issu de son `Explosion`. Une étoile sans éclat n'ajoute rien. Un nombre quelconque d'étoiles |
| `maxPowder` | non         | entier `1` à `3`                         | `3`                                       | La plus grande quantité de poudre que la grille prend                                                                                             |

**Clés d'une recette d'étoile de feu d'artifice**

| Clé                   | Obligatoire | Valeur                                                   | Défaut                                                                       | Effet                                                                                                                                                                  |
| --------------------- | ----------- | -------------------------------------------------------- | ---------------------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `type`                | oui         | `resourcedatapackloader:firework_star`                   | aucun                                                                        | Le type de recette                                                                                                                                                     |
| `result`              | non         | objet avec `id` et `count`                               | `minecraft:firework_star`, quantité `1`                                      | L'étoile fabriquée                                                                                                                                                     |
| `powder`              | non         | objet                                                    | `minecraft:gunpowder`                                                        | Exactement une dans la grille crée une nouvelle étoile. Sans poudre, la grille estompe une étoile de l'objet résultat : ses colorants deviennent les couleurs du fondu |
| `shapes`              | non         | liste d'objets avec `ingredient` et `shape`              | boule de feu `large_ball`, pépite d'or `star`, tête `creeper`, plume `burst` | Les formes. Une liste `shapes` renseignée remplace la liste vanilla. Au plus un objet de forme dans la grille                                                          |
| `shapes[].ingredient` | oui         | objet                                                    | aucun                                                                        | L'objet qui donne la forme                                                                                                                                             |
| `shapes[].shape`      | oui         | `small_ball`, `large_ball`, `star`, `creeper` ou `burst` | aucun                                                                        | La forme vanilla qu'il donne                                                                                                                                           |
| `flicker`             | non         | objet                                                    | `minecraft:glowstone_dust`                                                   | Ajoute le scintillement vanilla. Au plus un dans la grille                                                                                                             |
| `trail`               | non         | objet                                                    | `minecraft:diamond`                                                          | Ajoute la traînée vanilla. Au plus une dans la grille                                                                                                                  |

Les colorants de la grille donnent les couleurs, comme dans vanilla. Un objet étoile de pack affiche les mêmes couleurs et la même infobulle de forme qu'une étoile vanilla. Un ingrédient qui correspond à deux clés, comme une poudre qui est aussi une étoile, prend la première clé vérifiée ; les ingrédients de poudre et d'étoile qui se chevauchent ne sont donc pas pris en charge.

**Le déclencheur est un clic droit.** Lancer et frapper ne sont pas des déclencheurs, puisqu'aucune clé d'objet ne les décrit. `cooldown` est la clé d'objet ordinaire et s'applique après un lancer. Une fusée avec `explosions` blesse les créatures proches exactement comme une fusée vanilla, et avec une liste vide elle ne fait aucun dégât. L'élan de l'élytre n'est pas couvert.

### Clés de variantes d'objet

*objets*

| Clé          | Requis              | Valeur                               | Défaut   | Rôle                                                                                                                                                                                                                                                                      |
| ------------ | ------------------- | ------------------------------------ | -------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `maxSize`    | non                 | 1 à 64                               | `64`     | Taille de la pile                                                                                                                                                                                                                                                         |
| `rarity`     | non                 | `common`, `uncommon`, `rare`, `epic` | `common` | Couleur du nom dans l'infobulle                                                                                                                                                                                                                                           |
| `healAmount` | food                | entier, en demi-cuisses              | `0`      | Faim restaurée                                                                                                                                                                                                                                                            |
| `saturation` | food                | flottant                             | `0.0`    | Saturation restaurée                                                                                                                                                                                                                                                      |
| `tags`       | non                 | liste d'ids de tags                  | aucun    | Tags d'objets dans lesquels cette variante est écrite ; les fichiers de tags sont générés pour vous                                                                                                                                                                       |
| `potion`     | food, drink         | `potion,duration,amplifier`          | aucun    | Un effet appliqué quand la variante est mangée ou bue. Une quatrième partie, `true`, le rend ambiant. Un effet bénéfique est nommé en vert dans l'infobulle, suivi du niveau en chiffres romains quand il dépasse 0, et aucun effet qu'elle donne n'affiche de particules |
| `potions`    | nourriture, boisson | liste d'objets                       | aucun    | Plusieurs effets appliqués lorsque la variante est mangée ou bue, chacun avec `potion` (un nom d'effet), `duration` (en ticks, `200`), `amplifier` (`0`) et `chance` (en pourcentage, `100` ; chaque entrée tire au sort pour elle-même)                                  |

### Armes

*objets*

Un objet peut porter plus loin que les `3.0` blocs du jeu, blesser les créatures autour de sa cible ou parcourir un enchaînement de coups. Les clés se placent dans le fichier de l'objet, à côté de `attackSpeed`. L'exemple omet les autres clés.

```json
{
  "attackReach": 8.0,
  "sweep": { "shape": "arc", "reach": 4.0, "angle": 90.0, "damage": 0.5 },
  "combo": {
    "window": 40,
    "steps": [
      { "damage": 1.0 },
      { "damage": 1.5 },
      { "damage": 2.0, "sweep": { "shape": "line", "reach": 5.0, "width": 2.0 } },
      { "damage": 3.0, "sweep": { "shape": "circle", "reach": 3.0 } }
    ]
  }
}
```

`attackReach` est la portée d'un coup porté avec l'objet dans la main principale, en blocs, au-dessus de `0` et d'au plus `64`. Elle vaut aussi pour le clic droit sur des créatures. Le mode créatif garde sa portée supplémentaire en plus, et un bloc n'est atteint que dans la limite permise par le jeu.

`sweep` blesse les autres créatures autour de la cible quand un coup porte à pleine force, c'est-à-dire au-dessus de 90 % du délai de récupération de l'attaque. Il accepte ces clés :

| Clé      | Requis | Valeur                         | Défaut | Rôle                                                 |
| -------- | ------ | ------------------------------ | ------ | ---------------------------------------------------- |
| `shape`  | non    | `box`, `arc`, `line`, `circle` | `box`  | La forme qui choisit les créatures. Voir plus bas    |
| `reach`  | non    | flottant, de 0.1 à 64          | `3.0`  | Jusqu'où la forme porte, en blocs                    |
| `angle`  | non    | flottant, de 1 à 360           | `90.0` | Pour `arc`, l'ouverture de l'éventail en degrés      |
| `width`  | non    | flottant, de 0.1 à 64          | `1.0`  | Pour `line`, la largeur de la bande en blocs         |
| `damage` | non    | flottant, de 0 à 10            | `0.5`  | La part des dégâts du coup que subit chaque créature |

- `box` est le balayage propre au jeu : les créatures à côté de la cible, à au plus `attackReach` blocs du joueur, celui de l'objet (`3.0` sans lui). Les autres clés sont ignorées.
- `arc` est un éventail devant le joueur, large de `angle` degrés et long de `reach` blocs, pour les créatures à peu près à la hauteur du joueur.
- `line` est une bande large de `width` blocs le long de la ligne de visée du joueur, longue de `reach` blocs.
- `circle` regroupe toutes les créatures à au plus `reach` blocs du joueur, à peu près à sa hauteur, devant ou derrière lui.

`combo` fait parcourir `steps` aux coups portés à au plus `window` ticks d'écart, une étape par coup, et recommence après la dernière :

| Clé      | Requis | Valeur                    | Défaut | Rôle                                                                     |
| -------- | ------ | ------------------------- | ------ | ------------------------------------------------------------------------ |
| `window` | non    | entier, ticks, au moins 1 | `30`   | L'écart maximal entre deux coups qui compte encore comme un enchaînement |
| `steps`  | oui    | liste d'étapes            |        | Une étape par coup. Au moins une                                         |

Chaque étape accepte ces clés :

| Clé      | Requis | Valeur               | Défaut                | Rôle                                                                           |
| -------- | ------ | -------------------- | --------------------- | ------------------------------------------------------------------------------ |
| `damage` | non    | flottant, de 0 à 100 | `1.0`                 | Multiplie les dégâts du coup avant l'armure                                    |
| `sweep`  | non    | objet                | le `sweep` de l'objet | Remplace le `sweep` de l'objet pour ce coup, avec les mêmes clés que ci-dessus |

Seul un coup à pleine force fait avancer un combo ou balaie. Un coup plus faible réinitialise le combo et ne reçoit ni les dégâts de l'étape ni de balayage. La progression est gardée par joueur en mémoire et jamais enregistrée. Se déconnecter, changer d'objet ou laisser s'écouler `window` la réinitialise. Un balayage ne blesse jamais le joueur, la cible, les alliés, les spectateurs ni les supports d'armure marqueurs, et chaque créature subit `damage` fois le coup après le multiplicateur de l'étape. Un coup dont les dégâts de base ne dépassent pas les derniers dégâts de la cible est écarté par la résistance aux dégâts avant l'application du multiplicateur de l'étape, donc une étape ne peut pas l'augmenter ; cela ne concerne que les vitesses d'attaque de 2 ou plus.

`fireSeconds` met la cible en feu pendant autant de secondes entières, `0` ou plus, à chaque coup de l'objet qui touche. `fireSkips` liste les créatures qu'il ne met jamais en feu, par id ou par type (`"fireSkips": ["#skeleton"]` avec un `finisher` sur les squelettes), écrit comme `finisher.targets` ; sans `fireSeconds`, il ne fait rien et le journal le signale.

`finisher` porte un second coup à la fin du même tick, une fois que le coup du jeu a entièrement porté, avec son recul, son balayage et son usure. Il n'agit que sur une cible encore vivante à ce moment-là, et sur un mob que nomme sa liste `targets` :

```json
{
  "fireSeconds": 150,
  "finisher": {
    "targets": ["minecraft:skeleton", "minecraft:stray", "minecraft:wither_skeleton", "minecraft:bogged"],
    "health": 1.0,
    "damage": 150.0,
    "damageType": "fireworks",
    "push": { "horizontal": 2.0, "vertical": 4.0 }
  }
}
```

| Clé          | Requis | Valeur                               | Défaut    | Rôle                                                                                                                                                                    |
| ------------ | ------ | ------------------------------------ | --------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `targets`    | oui    | liste d'identifiants d'entités       |           | Les mobs qui reçoivent le coup de grâce. Lister chaque mob par identifiant ; les catégories `#monster`, `#creature`, `#ambient` et `#water_creature` fonctionnent aussi |
| `health`     | non    | flottant supérieur à 0               | aucun     | Fixe d'abord la vie de la cible à cette valeur                                                                                                                          |
| `damage`     | non    | flottant supérieur à 0               | aucun     | Inflige ensuite ces dégâts, sans attaquant                                                                                                                              |
| `damageType` | non    | nom de type de dégâts                | `generic` | Le type de dégâts de ces dégâts. Un nom sans espace de noms signifie `minecraft:`, donc les types de dégâts propres à un pack fonctionnent aussi                        |
| `push`       | non    | `{ "horizontal": 0, "vertical": 0 }` | aucun     | Une poussée latérale aléatoire jusqu'à `horizontal` dans les deux sens, et une poussée vers le haut jusqu'à `vertical`, les deux de 0 à 100                             |

Le coup du joueur reste tel quel : un kill par le coup de grâce compte donc comme celui du joueur, il donne de l'expérience et les butins de mort par joueur, et une entrée `damageTypes` des [butins des mobs](04-crafting-loot-and-trade.md#butins-des-mobs) voit le type de dégâts du coup de grâce. Une cible qui meurt ou quitte le monde avant la fin du tick est ignorée.

```json
{
  "onHit": [
    { "potion": "minecraft:slowness", "duration": 160, "amplifier": 0, "chance": 1.0, "radius": 1.5, "extraDamage": 4.0, "swept": true, "particles": "snowball", "sound": "block.glass.break" }
  ]
}
```

`onHit` liste les effets tirés à chaque coup porté. Chaque entrée tire son propre `chance` une fois par coup. La potion va à la cible ; avec un `radius` supérieur à 0, elle va aussi à chaque créature située à moins de autant de blocs de la cible, jamais au joueur, aux coéquipiers, aux spectateurs ni aux supports d'armure marqueurs. `extraDamage` s'ajoute au coup sur la cible et est infligé à part à chacune de ces créatures, si bien que la cible n'est jamais touchée deux fois. Les dégâts de zone ne redéclenchent pas l'objet. `swept` donne aussi la potion à chaque créature blessée par un `sweep`.

| Clé           | Requis | Valeurs                     | Défaut  | Rôle                                                                                                         |
| ------------- | ------ | --------------------------- | ------- | ------------------------------------------------------------------------------------------------------------ |
| `potion`      | non    | identifiant de potion       | aucun   | L'effet à appliquer. À omettre pour les seuls dégâts ; une entrée sans `potion` ni `extraDamage` est ignorée |
| `duration`    | non    | entier, en ticks, 1 ou plus | `100`   | Durée de l'effet                                                                                             |
| `amplifier`   | non    | entier, 0 ou plus           | `0`     | Le niveau de l'effet moins un                                                                                |
| `chance`      | non    | flottant, 0 à 1             | `1.0`   | Chance à chaque coup porté                                                                                   |
| `radius`      | non    | flottant, 0 à 16            | `0`     | `0` ne vise que la cible                                                                                     |
| `extraDamage` | non    | flottant, 0 à 100           | `0`     | Ajouté au coup, et infligé à chaque créature dans le rayon                                                   |
| `swept`       | non    | `true` ou `false`           | `false` | Applique aussi la potion aux créatures blessées par un `sweep`                                               |
| `particles`   | non    | nom de particule            | aucun   | Particules sur chaque créature touchée, vues par tous les clients                                            |
| `sound`       | non    | identifiant de son          | aucun   | Joué une fois à la cible                                                                                     |

`unbreakable` supprime la durabilité de l'objet, si bien qu'il ne s'use jamais et n'affiche aucune barre. `noBlockBreak` empêche qu'un bloc se casse tant que l'objet est tenu dans la main principale, en survie comme en créatif. Les deux fonctionnent sur les objets RDPL et sur les objets dérivés.

```json
{
  "chargeLeap": { "minTicks": 10, "maxTicks": 40, "upward": 1.25, "forward": 1.0, "cooldown": 40, "onGround": true },
  "landingSlam": { "radius": 6, "damage": 32, "minAirTicks": 5, "fullAirTicks": 35, "potion": "mypack:astral_erosion", "duration": 160, "amplifier": 0, "knockback": 3.0, "lift": 0.5, "particles": "explosion_large", "sound": "entity.generic.explode" }
}
```

`chargeLeap` fonctionne sur les objets `tool`. Tenir l'usage charge, et le relâcher lance le joueur dans la direction où il regarde, à la mesure de la durée de la charge (jusqu'à `maxTicks`) ; relâcher avant `minTicks` ne fait rien. Charger ralentit la marche, comme le fait tirer à l'arc. `landingSlam` fonctionne sur tout objet portant des clés d'arme : tant que l'objet est tenu dans la main principale, le temps passé en l'air est compté, et à l'atterrissage après au moins `minAirTicks`, chaque créature située à moins de `radius` blocs, sauf le joueur, les coéquipiers, les spectateurs et les supports d'armure marqueurs, subit `damage` fois le temps en l'air sur `fullAirTicks` (au plus 1), reçoit la potion, est repoussée et soulevée. Un simple saut dure environ 12 ticks en l'air, donc gardez `minAirTicks` au-dessus de cette valeur sauf si chaque saut doit frapper. Les deux clés sont indépendantes.

| Clé                        | Requis | Valeurs                    | Défaut | Rôle                                                                                           |
| -------------------------- | ------ | -------------------------- | ------ | ---------------------------------------------------------------------------------------------- |
| `chargeLeap.minTicks`      | non    | entier, 0 ou plus          | `10`   | Ticks de maintien avant qu'un relâchement lance                                                |
| `chargeLeap.maxTicks`      | non    | entier, 1 ou plus          | `40`   | Ticks de maintien pour le lancer complet ; en dessous de `minTicks`, il est porté à `minTicks` |
| `chargeLeap.upward`        | non    | flottant, 0 à 8            | `1.25` | Vitesse vers le haut à pleine charge                                                           |
| `chargeLeap.forward`       | non    | flottant, 0 à 8            | `1.0`  | Vitesse vers l'avant à pleine charge                                                           |
| `chargeLeap.cooldown`      | non    | entier en ticks, 0 ou plus | `0`    | Délai de recharge de l'objet après un lancer                                                   |
| `chargeLeap.onGround`      | non    | `true` ou `false`          | `true` | La charge ne démarre et ne lance que si l'on se tient au sol                                   |
| `landingSlam.radius`       | non    | flottant, 0,5 à 32         | `6`    | Blocs autour du joueur                                                                         |
| `landingSlam.damage`       | non    | flottant, 0 à 1000         | `0`    | Dégâts à plein temps en l'air                                                                  |
| `landingSlam.minAirTicks`  | non    | entier, 1 ou plus          | `5`    | Temps en l'air nécessaire pour un écrasement                                                   |
| `landingSlam.fullAirTicks` | non    | entier, 1 ou plus          | `35`   | Temps en l'air pour les dégâts complets ; en dessous de `minAirTicks`, il est porté à celui-ci |
| `landingSlam.potion`       | non    | identifiant de potion      | aucun  | Effet donné à chaque créature touchée                                                          |
| `landingSlam.duration`     | non    | entier en ticks, 1 ou plus | `100`  | Durée de l'effet                                                                               |
| `landingSlam.amplifier`    | non    | entier, 0 ou plus          | `0`    | Le niveau de l'effet moins un                                                                  |
| `landingSlam.knockback`    | non    | flottant, 0 à 16           | `0`    | Poussée loin du joueur ; la résistance au recul la réduit                                      |
| `landingSlam.lift`         | non    | flottant, 0 à 4            | `0`    | Poussée vers le haut sur chaque créature                                                       |
| `landingSlam.particles`    | non    | nom de particule           | aucun  | Particules aux pieds du joueur, vues par tous les clients                                      |
| `landingSlam.sound`        | non    | identifiant de son         | aucun  | Joué une fois aux pieds du joueur                                                              |

Un `bow` est un arc qui vous est propre. Toutes les clés sont facultatives, et un arc sans aucune d'elles est l'arc vanilla.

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

| Clé          | Requis | Valeurs                                               | Défaut                  | Rôle                                                                                                                                                                           |
| ------------ | ------ | ----------------------------------------------------- | ----------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `durability` | non    | entier, 0 ou plus                                     | `384`                   | Tirs avant qu'il ne casse. `0` ne s'use jamais                                                                                                                                 |
| `repair`     | non    | identifiant d'objet, ou `#` suivi d'un nom de minerai | aucun                   | Ce qui le répare à l'enclume. Un nom de minerai tel que `#gemRuby` accepte tout objet portant ce nom de dictionnaire de minerai                                                |
| `damage`     | non    | flottant, 0 ou plus                                   | `1.0`                   | Multiplie les dégâts de base de la flèche. La puissance s'ajoute par-dessus, comme en vanilla                                                                                  |
| `velocity`   | non    | flottant, 0 ou plus                                   | `1.0`                   | Multiplie la vitesse de la flèche. Une flèche plus rapide frappe aussi plus fort, comme en vanilla                                                                             |
| `drawTime`   | non    | flottant, 0,05 ou plus                                | `1.0`                   | Met à l'échelle les 20 ticks que prend un tir complet. `0.5` tire en 10 ticks. L'animation de tension la suit, si bien que les valeurs `pull` du modèle vont toujours de 0 à 1 |
| `inaccuracy` | non    | flottant, 0 ou plus                                   | `1.0`                   | À quel point les flèches dévient. `0` vole droit                                                                                                                               |
| `ammo`       | non    | liste d'identifiants d'objets                         | n'importe quelle flèche | Seuls ces objets chargent l'arc. Un objet qui n'est pas un objet flèche tire une flèche simple, et est ramassé comme une flèche simple                                         |

L'arc ne réagit pas aux clés d'un objet d'un autre type : elles sont journalisées et ignorées. Le modèle est le vôtre : donnez-lui les surcharges habituelles `pull` et `pulling`, comme le fait le modèle de l'arc vanilla.

### Objets dérivés

*objets*

`<namespace>/items/*.json`

Un objet dérivé est un objet à part entière qui repose sur le comportement d'un autre objet. Nommez la base avec `item`, comme une variante d'entité nomme son `entity`, et le fichier reçoit une copie de la classe et des champs de cet objet sous son propre nom de registre. L'objet de base reste inchangé. Vous modifiez ensuite les statistiques de composants de l'objet avec `components`, ses champs avec `set`, faites renvoyer des valeurs fixes aux méthodes avec `returns`, et ajoutez l'objet à une collection du mod avec `addTo`. Cela ne fonctionne que pour les objets : un objet-bloc utilisé comme base est consigné et laissé de côté, et il n'existe pas d'objets dérivés de blocs. L'objet prend son modèle dans `assets/<ns>/models/item/<name>.json`, comme n'importe quel autre objet.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Tempered Pickaxe",
  "components": {
    "minecraft:max_damage": 2000,
    "minecraft:rarity": "epic",
    "minecraft:enchantment_glint_override": true
  },
  "set": {
    "toolMaterial": { "set": { "enchantability": 30 } }
  },
  "returns": {
    "hasEffect": true
  }
}
```

| Clé           | Requis | Valeur                                      | Défaut | Rôle                                                                                                                                                  |
| ------------- | ------ | ------------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------- |
| `item`        | oui    | `<mod>:<item>`                              |        | L'objet à copier. Il doit être enregistré au chargement de l'objet dérivé, donc utilisez `requires` pour un mod qui le fournit                        |
| `components`  | non    | objet liant nom de composant à valeur       | aucun  | Modifie les statistiques de composants de l'objet. Voir `components` plus bas                                                                         |
| `set`         | non    | objet liant chemin de champ pointé à valeur | aucun  | Écrit les vrais champs de la copie. Voir `set` plus bas                                                                                               |
| `returns`     | non    | objet liant nom de méthode à constante      | aucun  | Fait renvoyer une constante aux méthodes de la copie. Voir `returns` plus bas                                                                         |
| `calls`       | non    | objet liant nom de méthode à script         | aucun  | Exécute un script quand une méthode est appelée. Voir `calls` plus bas                                                                                |
| `addTo`       | non    | `<fully.qualified.Class>.<member>`          | aucun  | Ajoute le nouvel objet à une collection statique d'une autre classe. Voir `addTo` plus bas                                                            |
| `name`        | non    | texte                                       | aucun  | Le nom affiché, défini comme composant `minecraft:item_name` de l'objet. Une entrée `returns` pour `getName` l'emporte sur lui, et le journal avertit |
| `creativeTab` | non    | nom d'onglet                                | aucun  | L'onglet dans lequel il apparaît                                                                                                                      |
| `requires`    | non    | tableau d'identifiants de mods              | aucun  | Laisse l'objet de côté lorsqu'un mod listé n'est pas chargé                                                                                           |
| `inherits`    | non    | le fichier de l'objet parent                | aucun  | Reprend les clés du parent. Un `components`, `set` ou `returns` enfant remplace entièrement celui du parent, il n'est pas fusionné                    |

Ces clés gardent leur sens habituel sur un objet dérivé : `curioSlot` (et `bauble`), `wornEffects`, `wornAttributes`, `weight`, `attackReach`, `sweep`, `combo`, `fireSeconds`, `fireSkips`, `onHit`, `unbreakable`, `noBlockBreak`, `finisher`, `landingSlam`, `cooldown`, `firework`, `runs`, `script`, `scriptFile` et `needs`. Un objet dérivé qui a `cooldown`, `firework`, `runs`, `script`, `scriptFile` ou `needs` les exécute sur un clic droit, dans les airs ou sur un bloc, après l'usage propre de l'objet de base, et un script qui renvoie `"cancel"` annule le délai de recharge.

Ces clés n'ont aucun effet sur un objet dérivé, puisqu'elles appartiennent à une classe d'objet RDPL que la copie n'a pas. Chacune qui est présente est consignée une fois puis ignorée : `type`, `variants`, `runs`, `script`, `cooldown`, `rolls`, `rollStore`, `locates`, `locator`, `sleepingBag`, `firework`, `container`, `upgrade`, `portway`, `eat`, `alwaysEdible`, `useDuration`, `material`, `toolClass`, `slot`, `crop`, `soil`, `potionTypes`, `attackSpeed`, `rocket`, `passesTurn`, `record`, `seasonClock` et `holds`. Leur effet, lorsqu'il existe, est déjà dans l'objet de base, ou vous l'écrivez avec `components`, `set` et `returns`.

#### Nommer les champs et les méthodes

Les champs et les méthodes s'écrivent avec leurs noms vanilla : `tier`, `isFoil`, `getEnchantmentValue`. Le nom est cherché d'abord dans la classe de l'objet de base, puis dans chaque superclasse au-dessus, et la première correspondance est utilisée. Pour une méthode, les méthodes par défaut des interfaces sont cherchées en dernier.

Une méthode qui existe avec plusieurs listes de paramètres doit être nommée avec ses types de paramètres entre parenthèses, avec les noms simples des classes et sans espaces : `getName(ItemStack)`, ou `name(type,type)` pour deux paramètres. Un nom simple suffit lorsqu'une seule méthode le porte. Si le nom est ambigu, le journal liste les choix. Un nom qui ne correspond à rien est consigné et cette entrée est ignorée.

Ces anciens noms sont acceptés comme alias, afin qu'un pack écrit pour une autre version se lise encore :

| Où        | Alias                   | Se lit comme                          |
| --------- | ----------------------- | ------------------------------------- |
| `set`     | `toolMaterial`          | `tier`                                |
| `set`     | `enchantability`        | `enchantmentValue`, dans un palier    |
| `set`     | `maxUses`               | `uses`, dans un palier                |
| `set`     | `efficiency`            | `speed`, dans un palier               |
| `returns` | `hasEffect`             | `isFoil(ItemStack)`                   |
| `returns` | `getItemEnchantability` | `getEnchantmentValue()`               |
| `returns` | `getContainerItem`      | `getCraftingRemainingItem(ItemStack)` |

#### `components`

La plupart des statistiques d'un objet 1.21.1 ne sont pas des champs, mais des composants de données : les dégâts qu'il subit, sa rareté, s'il brille, s'il s'enchante, ce qu'un outil peut miner. `components` est un objet liant un nom de composant à une valeur. Chaque valeur est lue par le codec propre à ce composant, si bien qu'elle s'écrit exactement comme le composant s'écrit dans une commande `/give` ou dans un objet de datapack, en JSON. `"minecraft:max_damage": 2000` fixe les dégâts qu'un outil subit, et `"minecraft:tool": { ... }` écrit un composant d'outil complet avec ses règles. Les noms sont ceux des composants enregistrés, y compris ceux d'un mod.

Les composants partent de ceux de l'objet de base, et chaque entrée ici en remplace une. Une valeur `null` retire ce composant de la copie, par exemple `"minecraft:tool": null` pour faire une pioche qui ne mine pas plus vite qu'à main nue. Un nom qui n'est pas un composant avec codec, ou une valeur que son codec refuse, est consigné avec le message propre au codec, et cette entrée est laissée de côté. Les autres entrées s'appliquent toujours.

Les statistiques d'outil et d'armure sont lues dans les composants à la construction de l'objet, si bien que modifier l'objet `tier` ne les change pas. Écrivez plutôt `minecraft:max_damage`, `minecraft:tool`, `minecraft:attribute_modifiers` et les autres dans `components`.

#### `set`

`set` ne concerne que les vrais champs : un objet liant des chemins de champs pointés à des valeurs. `"tier": ...` écrit le champ `tier` de la copie. `"tier.enchantmentValue": 30` traverse l'objet détenu par `tier` et écrit à cet endroit. Les champs statiques ne sont jamais écrits, car tous les objets partageraient la modification. Ce qui est un composant va dans `components`, pas ici.

| Valeur JSON          | Type du champ                                          | Remarques                                                                                                            |
| -------------------- | ------------------------------------------------------ | -------------------------------------------------------------------------------------------------------------------- |
| nombre               | `int`, `long`, `short`, `byte`, `float`, `double`      | Nombres entiers uniquement pour les types entiers, et la valeur doit tenir dans le type                              |
| `true`, `false`      | `boolean`                                              |                                                                                                                      |
| chaîne               | `String`, `char`                                       | Un `char` prend une chaîne d'un seul caractère                                                                       |
| chaîne               | un enum                                                | Un nom de constante, en majuscules ou en minuscules                                                                  |
| chaîne               | un palier                                              | Un nom de palier vanilla sans deux-points : `wood`, `stone`, `iron`, `gold`, `diamond` ou `netherite`                |
| chaîne               | `ResourceLocation`                                     | `mod:name`                                                                                                           |
| chaîne               | `Component`                                            | Du texte brut, affiché tel quel                                                                                      |
| chaîne               | `ItemStack`                                            | Une pile écrite comme les fichiers de pack l'écrivent ailleurs. Elle ne doit pas être vide                           |
| chaîne               | une entrée de registre comme `Item`, `Block`, `Potion` | Le nom de registre. Il doit être enregistré. Les champs `Holder<T>` et `Supplier<T>` de ces types fonctionnent aussi |
| tableau              | un tableau, ou une `List`, `Set` ou `Collection`       | Chaque élément suit ce tableau. Un champ de collection est remplacé entièrement, jamais complété                     |
| objet                | tout autre objet                                       | Un objet imbriqué, voir plus bas                                                                                     |
| chaîne `<ns>:<item>` | tout autre objet                                       | Réutilise l'objet que cet objet dérivé a construit au même chemin, voir plus bas                                     |
| chaîne `#<ns>:<tag>` | un champ `TagKey`                                      | Un tag du registre du champ, comme `#c:ingots/iron` pour un tag d'objet                                              |

Les registres qu'une chaîne peut nommer sont les objets, blocs, fluides, types d'entités, effets de mob, potions, sons, attributs, matériaux d'armure, instruments, types de particules et enchantements. Un enchantement est recherché une fois qu'un monde est en cours.

**Objets imbriqués.** Un objet JSON sous `set` a les trois mêmes clés que le fichier : `set`, `returns` et `addTo`. Il modifie une copie de l'objet que détient le champ, si bien que l'objet de base et tout ce qui partage cet objet conservent l'original. C'est une copie à l'écriture : seuls les objets le long d'un chemin que vous écrivez sont copiés, et chaque autre champ continue de pointer vers le même objet que la base.

Un `tier` est copié comme un nouveau palier, avec son objet de réparation conservé. Ses champs sont `uses`, `speed`, `attackDamageBonus` et `enchantmentValue`. Un champ de palier prend aussi un simple nom de palier, si bien que `"tier": "netherite"` le règle sans en copier un. N'écrivez un palier en objet que lorsque vous voulez de nouveaux nombres. Tout autre enum en objet imbriqué est refusé, de même qu'un objet d'un paquet `java.`. Les tableaux et collections ne sont pas parcourus : un chemin ne peut pas passer par eux, et un champ de collection est remplacé entièrement à partir d'un tableau JSON.

Un `record` n'est pas copié comme objet, mais un chemin pointé peut passer par lui : l'enregistrement est reconstruit avec la nouvelle valeur, puis remis en place. `"set": { "someRecord.size": 3 }` fait cela. Un nom qui n'est pas un champ de l'enregistrement est consigné.

Une chaîne `"<ns>:<item>"` à la place d'un objet réutilise l'objet de cet objet dérivé au même chemin. Deux objets dérivés peuvent ainsi partager un même palier, et celui qui est nommé est construit en premier.

#### `returns`

`returns` est un objet liant un nom de méthode à la constante que la méthode renvoie désormais. La copie remplace la méthode et renvoie cette valeur. Les nombres, booléens et chaînes s'écrivent directement. Un `Component` prend du texte brut, un enum prend le nom de sa constante, une pile d'objets ou une entrée de registre prend son nom sous forme de chaîne, et ils sont recherchés une fois que tous les objets sont enregistrés, de sorte qu'ils peuvent nommer un objet chargé plus tard. Un nom toujours non enregistré à la fin est consigné et le comportement de base reste.

Une méthode est refusée, et l'entrée omise, lorsqu'elle est statique, finale, privée, de visibilité paquet hors du paquet de la base, ou ne renvoie aucune valeur. Une constante du mauvais type est refusée également. Un objet imbriqué sous `returns` ne fonctionne que pour les méthodes sans argument : c'est une copie de ce que la méthode renvoie, corrigée comme un objet `set` imbriqué, et c'est cette copie que la méthode renvoie.

#### `calls`

`calls` exécute un script quand le jeu appelle une méthode, au lieu de renvoyer une constante. Les clés nomment les méthodes comme `returns`, avec les types de paramètres quand le nom est surchargé. Chaque valeur est un script écrit comme les autres scripts RDPL : `script` pour du code en ligne, ou `scriptFile` pour un fichier sous `scripts/`.

```json
{
  "item": "minecraft:iron_pickaxe",
  "name": "Script Pick",
  "calls": {
    "use": { "scriptFile": "scripts/items/pick_use.js" },
    "getDestroySpeed(ItemStack,BlockState)": { "script": "args[0].getCount() > 0 ? 12.5 : 1" }
  }
}
```

| Nom    | Ce que reçoit le script                                                                                                                     |
| ------ | ------------------------------------------------------------------------------------------------------------------------------------------- |
| `self` | L'objet lui-même                                                                                                                            |
| `args` | Un tableau JavaScript des arguments de la méthode, dans l'ordre                                                                             |
| `rdpl` | L'API de script. Son monde est celui des arguments s'il y en a un, sinon l'Overworld, et son joueur est celui des arguments, s'il y en a un |

La valeur par laquelle le script se termine devient le résultat de la méthode, convertie au type de retour : un nombre pour un type numérique, `true` ou `false` pour un booléen, un objet de la bonne classe, ou une chaîne pour une pile d'objets, un enum ou une entrée de registre, comme `returns` les lit. Un script qui se termine sans valeur (`undefined`), qui échoue, ou qui renvoie une valeur du mauvais type laisse la méthode de base s'exécuter, et le journal le signale une fois par méthode. Une méthode sans valeur de retour est permise ici : le script tourne à sa place, et la méthode de base ne tourne que si le script échoue.

Le script ne tourne que sur le serveur logique. Quand une méthode est appelée côté client, la méthode de base tourne. Une méthode est refusée, et l'entrée omise, quand elle est statique, finale, privée, ou de visibilité paquet hors du paquet de la base. Quand une méthode est nommée à la fois dans `returns` et dans `calls`, `calls` l'emporte et le journal le dit.

#### `addTo`

`addTo` est `<fully.qualified.Class>.<member>`. Le membre est un champ statique `Collection`, ou un getter statique sans argument écrit avec les parenthèses vides, comme `com.example.Registry.items()`. Une fois tout enregistré, le nouvel objet est ajouté à cette collection s'il n'y figure pas déjà, et seulement si le type d'élément de la collection accepte l'objet. Utilisez-le pour un mod qui tient sa propre liste d'objets, afin que la copie soit traitée comme l'original. Dans un objet imbriqué sous `set`, la même clé ajoute cet objet, comme un palier, à une collection.

#### Ce que la copie n'obtient pas

Une copie est un objet distinct dont les champs de la base ont été copiés, donc les points suivants ne sont pas repris :

- Les tests d'identité comme `== Items.IRON_PICKAXE`, et les comparaisons `getClass`. Le code qui teste l'objet de base ne reconnaît pas la copie.
- Les enregistrements liés à l'objet de base : son modèle, son gestionnaire de couleur, ses tags, ses entrées JEI et ses recettes. Donnez-en à la copie.
- Les effets de bord du constructeur, comme un enregistrement fait par le constructeur de la base.
- Les champs non nommés dans `set`. Les champs mutables restent partagés avec la base : une liste ou une map de l'un est la même liste ou map de l'autre.

#### Ordre et requires

Un objet dérivé dont la base est un autre objet dérivé, ou qui réutilise l'objet d'un autre, est construit après lui. Si des objets dérivés dépendent les uns des autres en boucle, tous sont consignés et laissés de côté. Un objet dérivé dont `requires` n'est pas satisfait est ignoré, si bien qu'une base venant d'un autre mod a besoin du même `requires`. Un nom d'objet déjà enregistré est ignoré.

Trois cas excluent l'objet entier : la base manque, la base est un objet-bloc, ou la classe de base est finale.

#### Exemple : une tête de foret personnalisée

Immersive Engineering garde les chiffres de chaque tête de foret dans un seul objet, `perms`, porté par l'objet de la tête. Un objet dérivé copie cet objet avant d'y écrire, donc une tête à vous n'a besoin ni de code ni de script. Copiez la tête d'acier d'IE et réglez les chiffres voulus. La foreuse accepte tout objet qui est une tête de foret, donc la nouvelle tête entre dans une foreuse comme les têtes d'IE.

`data/mypack/items/drillhead_tungsten.json`

```json
{
  "item": "immersiveengineering:drillhead_steel",
  "requires": ["immersiveengineering"],
  "name": "Tungsten Drill Head",
  "set": {
    "perms.drillSize": 5,
    "perms.drillDepth": 2,
    "perms.drillSpeed": 14.0,
    "perms.drillAttack": 9.0,
    "perms.maxDamage": 20000,
    "perms.texture": "mypack:item/drill_tungsten",
    "perms.repairMaterial": "#c:ingots/iron",
    "perms.drillLevel": "netherite"
  }
}
```

Le pack a besoin de deux fichiers de texture en plus du fichier de l'objet. Tous deux recolorent une texture d'IE, si bien que le pack n'embarque aucun PNG.

`assets/mypack/textures/item/drillhead_tungsten.png.json` est l'icône de la tête. L'objet prend son modèle de cette texture, comme tout objet de pack.

```json
{
  "extends": "immersiveengineering:textures/item/drillhead_steel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

`assets/mypack/textures/item/drill_tungsten.png.json` est la texture que la foreuse dessine sur sa tête.

```json
{
  "extends": "immersiveengineering:textures/item/drill_diesel.png",
  "tint": { "from": "#2A0A3A", "to": "#E8A0FF" }
}
```

Ce que fait chaque entrée :

| Entrée                 | Ce qu'elle modifie                                                                                                 |
| ---------------------- | ------------------------------------------------------------------------------------------------------------------ |
| `perms.drillSize`      | La largeur et la hauteur de la zone que la foreuse casse, en blocs                                                 |
| `perms.drillDepth`     | Sur combien de blocs de profondeur elle casse                                                                      |
| `perms.drillSpeed`     | La vitesse de minage                                                                                               |
| `perms.drillAttack`    | Les dégâts d'attaque                                                                                               |
| `perms.maxDamage`      | L'usure que la tête supporte avant de casser                                                                       |
| `perms.texture`        | La texture que la foreuse dessine pour cette tête : un `mod:chemin` sous `textures/`, sans le dossier ni le `.png` |
| `perms.repairMaterial` | Les objets qui réparent la tête. Une chaîne commençant par `#` est un tag d'objet                                  |
| `perms.drillLevel`     | Le niveau de minage, un nom de palier vanilla : `wood`, `stone`, `iron`, `gold`, `diamond` ou `netherite`          |

`perms` est un champ de l'objet de la tête, donc `set` y entre et le copie d'abord. La tête d'acier d'IE garde ses propres chiffres.

L'infobulle de la tête affiche 5x5x2, Netherite, vitesse 14, attaque 9 et 20000 de durabilité, et la foreuse dessine la nouvelle texture. Pour changer le niveau lui-même, écrivez le nom nu du palier. Un objet sous `perms.drillLevel` fait une copie du palier avec vos chiffres, et l'infobulle affiche toujours le nom du palier d'origine, comme Diamond.

Donnez-vous la tête et une foreuse qui la contient :

```
/give @s mypack:drillhead_tungsten
/give @s immersiveengineering:drill[immersiveengineering:items=[{slot:0,item:{id:"mypack:drillhead_tungsten",count:1}}]]
```

Une copie n'obtient aucune des recettes d'IE pour la tête d'acier, donc donnez à la nouvelle tête une recette à elle.

#### Blocs dérivés

`<namespace>/blocks/*.json`

Un bloc dérivé est un bloc à part entière qui repose sur le comportement d'un autre bloc. Il fonctionne comme un objet dérivé, avec `block` à la place de `item` : le fichier reçoit une copie de la classe et des champs du bloc de base sous son propre nom de registre, et le bloc de base reste inchangé. Un fichier de `blocks/` avec une clé `block` est lu comme un bloc dérivé. La copie a ses propres états de bloc, avec les mêmes propriétés et le même état par défaut que la base, et son propre nom de table de butin sauf si la base en nomme un, ainsi que le blockstate généré, le modèle d'objet et la table de butin, si bien qu'il s'affiche comme sa base et se détruit en laissant son propre objet.

```json
{
  "block": "minecraft:stone",
  "set": { "properties.destroyTime": 12.0, "explosionResistance": 60.0 }
}
```

| Clé           | Requis | Valeur                                      | Défaut | Rôle                                                                                                                                                                                                           |
| ------------- | ------ | ------------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `block`       | oui    | `<mod>:<block>`                             |        | Le bloc à copier. Il doit être enregistré au chargement du bloc dérivé, utilisez donc `requires` pour un mod qui le fournit                                                                                    |
| `set`         | non    | objet liant chemin de champ pointé à valeur | aucun  | Écrit des champs de la copie, écrits comme `set` sur un objet dérivé. Il est appliqué avant que les états de bloc ne soient construits                                                                         |
| `returns`     | non    | objet liant nom de méthode à constante      | aucun  | Fait renvoyer une constante aux méthodes de la copie, écrit comme `returns` sur un objet dérivé                                                                                                                |
| `calls`       | non    | objet liant nom de méthode à script         | aucun  | Exécute un script quand le jeu appelle une méthode de la copie, écrit comme `calls` sur un objet dérivé, par exemple `useWithoutItem`. Un script qui ne renvoie rien laisse le comportement de base s'exécuter |
| `name`        | non    | texte                                       | aucun  | Le nom affiché du bloc et de son objet. Une entrée `getName` dans `returns` l'emporte pour le bloc                                                                                                             |
| `creativeTab` | non    | nom d'onglet                                | aucun  | L'onglet créatif qui liste l'objet du bloc                                                                                                                                                                     |
| `addTo`       | non    | `<fully.qualified.Class>.<member>`          | aucun  | Ajoute le nouveau bloc à une collection statique d'une autre classe, écrit comme `addTo` sur un objet dérivé                                                                                                   |
| `requires`    | non    | tableau d'identifiants de mod               | aucun  | Retire le bloc quand un mod listé n'est pas chargé                                                                                                                                                             |
| `inherits`    | non    | le fichier du bloc parent                   | aucun  | Reprend les clés du parent. Un `set` de l'enfant remplace celui du parent en entier, il n'est pas fusionné                                                                                                     |

La suite, la forme des noms de champs, les objets imbriqués et ce que la copie n'obtient pas, est celle d'un objet dérivé plus haut. Un nom de bloc déjà enregistré est ignoré. Pour un bloc dérivé, les lignes du journal ci-dessous qui disent `Derived item {}` se lisent `Derived block {}`.

Une copie d'un bloc `container` ou détecteur du pack se comporte comme sa base, mais les liens de conteneur ne sont pas repris : ils restent avec la base. Une copie de détecteur déclenche le nom de détecteur de la base. Le journal avertit pour les deux.

#### Messages du journal

`{}` représente un nom ou une valeur que le journal remplit.

| Message                                                                                                                   | Signification                                                                                         |
| ------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------- |
| `Derived item {} names no item to copy, ignoring it`                                                                      | `item` est absent ou n'est pas un nom d'objet                                                         |
| `The {} of derived item {} is not an object, so it is treated as empty`                                                   | `set`, `returns`, `calls` ou `components` n'est pas un objet                                          |
| `The derived item {} sets {}, which needs an RDPL item class, so the key is ignored`                                      | Une clé de la liste ci-dessus figure sur un objet dérivé                                              |
| `An item named {} is already registered, skipping the pack definition`                                                    | Le nom de registre est déjà pris                                                                      |
| `Derived item {} is based on {}, which nothing registers, leaving it out`                                                 | L'objet de base n'existe pas, ajoutez `requires` pour son mod                                         |
| `Derived item {} is based on {}, a block item, and derived blocks are not supported, leaving it out`                      | La base est un objet-bloc                                                                             |
| `A block named {} is already registered, skipping the pack definition`                                                    | Le nom de registre d'un bloc dérivé est déjà pris                                                     |
| `An item named {} is already registered, the derived block keeps no item of its own`                                      | Le nom de registre de l'objet du bloc est pris, donc le bloc n'a pas d'objet                          |
| `Derived block {} has no item, because its base {} has no block item, leaving it out`                                     | Le bloc de base n'a pas d'objet à copier, donc le bloc dérivé n'en a pas                              |
| `Derived block {} could not make its item, leaving it out`                                                                | Une erreur a arrêté l'objet du bloc, la trace suit                                                    |
| `Derived block {} found no blockstate of {} to copy, so it draws as the missing model`                                    | Le fichier blockstate du bloc de base n'a pas pu être lu                                              |
| `Registered {} derived block(s) from packs`                                                                               | La ligne de synthèse, avec le nombre de blocs dérivés créés                                           |
| `Derived item {} is based on {}, a final class, so it cannot be copied`                                                   | La classe de base est finale                                                                          |
| `Could not make a class for derived item {}`                                                                              | La classe de la copie n'a pas pu être définie, la trace suit                                          |
| `Derived item {} could not be made, leaving it out`                                                                       | Une autre erreur a arrêté l'objet, la trace suit                                                      |
| `Derived items depend on each other in a loop, {}{}, leaving them out`                                                    | Une boucle à travers des bases ou des objets réutilisés, chaque objet de la boucle est laissé de côté |
| `Derived item {} gives both a name and returns for {}, the returns wins`                                                  | `name` et une entrée `getName` dans `returns` sont tous deux définis                                  |
| `Derived item {} could not take its components, the base components stay: {}`                                             | L'application des `components` de l'objet a échoué, la cause suit                                     |
| `Derived item {} sets the component {}, which is no component with a codec, leaving it out`                               | Un nom de `components` n'est pas un composant enregistré, ou le composant n'a pas de codec            |
| `Derived item {} sets the component {} to {}, which is {}, leaving it out`                                                | Le codec du composant a refusé la valeur, son message propre suit                                     |
| `{} has no field named {}`                                                                                                | Un chemin dans `set` ne nomme aucun champ                                                             |
| `{} has no method named {}`                                                                                               | Un nom dans `returns` ou `calls` ne correspond à aucune méthode                                       |
| `{} has several methods named {} ({}), name one with its parameter types`                                                 | Une méthode surchargée a besoin de `name(type,type)`                                                  |
| `Derived item {} returns a constant for {} twice, leaving the second out`                                                 | Deux clés `returns` nomment la même méthode                                                           |
| `Derived item {} returns a constant for {}, which {}, leaving it out`                                                     | La méthode est refusée : elle est statique, finale, privée, de visibilité paquet, ou ne renvoie rien  |
| `Derived item {} returns {} for {}, which is {}, leaving it out`                                                          | La constante n'a pas le bon type pour la méthode                                                      |
| `Derived item {} returns {}, which is not registered, the base behavior stays`                                            | Une pile ou une entrée de registre dans `returns` nomme quelque chose qui n'a jamais été enregistré   |
| `Derived item {} returns an object for {}, which takes arguments, and only methods without arguments can, leaving it out` | Un objet imbriqué sur une méthode qui prend des paramètres                                            |
| `Derived item {} returns an object for {}, which has no object to copy, leaving it out`                                   | Il n'y a aucun objet source à copier                                                                  |
| `Derived item {} returns an object for {}, which returns nothing to copy, leaving it out`                                 | La méthode a renvoyé null sur la base                                                                 |
| `Derived item {} calls a script for {}, which {}, leaving it out`                                                         | La méthode est refusée : elle est statique, finale, privée ou de visibilité paquet                    |
| `Derived item {} calls {} without a valid script or scriptFile, leaving it out`                                           | La valeur de `calls` n'est pas un objet avec un seul `script` ou `scriptFile`                         |
| `Derived item {} gives {} in both returns and calls, the calls wins`                                                      | Une méthode est nommée dans les deux clés, et seul le script tourne                                   |
| `Derived item {} calls a script for {} twice, leaving the second out`                                                     | Deux clés `calls` nomment la même méthode                                                             |
| `Derived item {} calls a script for {}, but its script failed, so the base behavior runs`                                 | Le script n'a pas compilé ou a levé une erreur, journalisé une fois par méthode                       |
| `Derived item {} calls a script for {}, but its script returned {}, which is not a {}, so the base behavior runs`         | La valeur ne peut pas être convertie au type de retour de la méthode, journalisé une fois par méthode |
| `Derived item {} could not read {} to copy it, leaving it out: {}`                                                        | L'appel de la méthode sur la base a échoué                                                            |
| `Derived item {} could not set {}, leaving it out: {}`                                                                    | L'écriture d'un champ a échoué, la cause suit                                                         |
| `Derived item {} sets below {}, which holds nothing, leaving it out`                                                      | Un chemin passe par un champ qui est null                                                             |
| `Derived item {} sets {}, but static fields are shared by every item, not written, leaving it out`                        | Le chemin se termine sur un champ statique                                                            |
| `Derived item {} sets {} to an object, but it holds nothing to copy, leaving it out`                                      | Un objet imbriqué sur un champ qui est null                                                           |
| `{} sets {} to {}, which is {}, leaving it out`                                                                           | La valeur ne convient pas au type du champ, voir le tableau des valeurs                               |
| `Derived item {} sets {} to the object of {}, which is no derived item that built a {} there, leaving it out`             | Un objet réutilisé n'existe pas à ce chemin                                                           |
| `Derived item {} reaches {} through an array or collection, but paths do not go through arrays, leaving it out`           | Un chemin ou un objet imbriqué entre dans un tableau ou une collection                                |
| `Derived item {} changes {}, a {}, which cannot be copied, leaving it out`                                                | Un enum, un record en objet imbriqué, ou un objet `java.` en objet imbriqué                           |
| `Derived item {} sets {}, but there is no field named {} there, leaving it out`                                           | Un chemin dans un record nomme un champ que le record n'a pas                                         |
| `Derived item {} sets {}, but paths do not go through {}, leaving it out`                                                 | Un chemin entre dans un champ de record qui ne contient pas de record                                 |
| `Derived item {} has an unknown key {} under {}, ignoring it`                                                             | Un objet imbriqué a une clé autre que `set`, `returns` et `addTo`                                     |
| `The {} of {} in derived item {} is not an object, so it is treated as empty`                                             | Un `set` ou `returns` imbriqué n'est pas un objet                                                     |
| `Could not make a material named {} for derived item {}`                                                                  | La copie du palier a échoué                                                                           |
| `Derived item {} adds itself to {}, which is not written <Class>.<member>, leaving it out`                                | `addTo` n'a ni classe ni membre                                                                       |
| `Derived item {} adds itself to {}, which is no static field or static getter without arguments, leaving it out`          | Le membre est introuvable                                                                             |
| `Derived item {} adds itself to {}, which holds no collection, leaving it out`                                            | Le membre n'est pas une collection                                                                    |
| `Derived item {} adds itself to {}, which holds {}, not {}, leaving it out`                                               | Le type d'élément de la collection n'accepte pas l'objet                                              |
| `Derived item {} could not be added to {}: {}`                                                                            | `addTo` a échoué, par exemple parce que la classe n'existe pas                                        |
| `{} sets {} to {}, which is not a tag of a known registry, leaving it out`                                                | Une chaîne `#` sur un champ de tag ne nomme aucun tag que le registre peut construire                 |
| `Registered {} derived item(s) from packs`                                                                                | La ligne de synthèse, avec le nombre d'objets créés                                                   |

[Sommaire](../../HOWTO.md#français) · [← Précédent](02-how-packs-work.md) · [Suivant →](03-blocks-and-items-2.md)
