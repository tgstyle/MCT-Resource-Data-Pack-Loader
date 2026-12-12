[Sommaire](../../HOWTO.md#français) · [← Précédent](10-other-mods.md)

# Référence

## Listes de valeurs

*référence*

Ce sont les noms que l'analyseur accepte partout où les tableaux ci-dessus parlent de « l'un des matériaux », et ainsi de suite. Tout ce qui n'est pas reconnu est journalisé et remplacé par la valeur par défaut.

### Noms acceptés

*listes de valeurs*

**Matériaux de bloc.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`.

**Types de son.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**Couleurs de carte.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**Couches de rendu.** `solid`, `cutout`, `cutout_mipped`, `translucent`. Laissée vide, le bloc en choisit une adaptée à son type.

**Raretés.** `common`, `uncommon`, `rare`, `epic`.

**Particules de torche.** `none`, `flame`, `colored`. `colored` utilise `particleColor`.

**Classes d'outils.** `pickaxe`, `axe`, `shovel`, `sword`.

**Emplacements d'armure.** `head` ou `helmet`, `chest` ou `chestplate`, `legs` ou `leggings`, `feet` ou `boots`.

**Teintes.** `biome`, `none`, ou une couleur hexadécimale à six chiffres. Les couleurs, partout dans une définition, sont en hexadécimal, avec ou sans `#` initial.

**Sélecteurs d'objets.** Partout où une liste prend des noms d'objets (un fichier de désactivation ou de verrouillage, `inputs` d'un fichier de recette, une liste d'infobulle), `"@tab:<label>"` désigne chaque objet de l'onglet créatif portant ce libellé, comme `"@tab:buildingBlocks"` ou `"@tab:tools"`. Le libellé est sensible à la casse. Un libellé inconnu écrit une erreur dans le journal qui nomme le sélecteur et les libellés connus, et ne sélectionne rien.

**Comportements** pour `behavesAs`. `till`, `path`, `bush`, `animals`.

**Types de plante** pour `plantTypes`. `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`.

**Structures** pour un modèle de monde, et pour les listes propres au groupe `structures`. `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges`, `endcities`, `caves`, `ravines`, et `reccomplex`, qui désactive tout ce que Recurrent Complex génère de lui-même — ses structures naturelles et ses substituts de décoration — en laissant intact ce qui se dresse déjà dans le monde. Huit autres nomment ce que place l'étape de peuplement plutôt qu'un générateur de structure : `dungeons`, `waterlakes`, `lavalakes`, `netherlava`, `fire`, `glowstone`, `ice` et `animals`.

**Types de créatures** pour les apparitions et les taux des biomes. `creature`, `monster`, `ambient`, `water_creature`.

**Rôles** pour les `roles` d'un modèle de monde. `ocean`, `river`, `beach`, `mushroom`, `swamp`, `hills`, `mountain`, `jungle`, `forest`, `savanna`, `sandy`, `mesa`, `snowy`, `wasteland`, `plains`, `water`. Chacun désigne un biome qui remplit ce rôle une fois que le blocage a retiré ceux qui l'auraient fait.

**Types de minerai** pour `oreTypes`. `COAL`, `IRON`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `SILVERFISH`, `CUSTOM`.

### Entrées de liste de biomes

*listes de valeurs*

Chaque entrée de `biomeNames`, `biomeWhitelist` et `flatBedrockBiomes` est un nom simple ou l'un de ces objets.

```json
["minecraft:mesa", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#COLD", "minecraft:deep_ocean"]}]}]
```

| Forme                    | Correspond à                                                                                    |
| ------------------------ | ----------------------------------------------------------------------------------------------- |
| `"name"`                 | Un nom usuel, un nom de registre complet, un chemin seul ou un type de biome `#`                |
| `{"regex": "<pattern>"}` | Les biomes dont le nom de registre complet, comme `minecraft:ocean`, correspond à tout le motif |
| `{"and": [<entrées>]}`   | Les biomes auxquels correspondent toutes les entrées incluses                                   |
| `{"or": [<entrées>]}`    | Les biomes auxquels correspond au moins une entrée incluse                                      |

### Réglages du monde

*listes de valeurs*

Les clés `terrain` ci-dessous, réunies dans le bloc `settings` d'un modèle de monde :

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldName": "Ruby World",
    "worldSpawn": "0,72,0",
    "worldBorder": 4096,
    "worldTime": 6000,
    "weatherCeiling": ["0=128"],
    "cloudHeight": ["0=384"]
  }
}
```

| Réglage          | Type                   | Défaut | Rôle                                                                                                                                                                                                                                                                |
| ---------------- | ---------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldName`      | texte                  | vide   | Préremplit la zone de nom de l'écran de création de monde, et le dossier de sauvegarde en découle. Il ne remplit la zone que tant qu'elle contient encore le nom par défaut du jeu et, contrairement à la graine et au mode de jeu, il n'est pas réappliqué ensuite |
| `worldSpawn`     | `x,z` ou `x,y,z`       | vide   | L'endroit où apparaît chaque nouveau monde, appliqué à la création seulement. Sans y, la surface au niveau du sol du type de monde est utilisée                                                                                                                     |
| `worldBorder`    | entier, blocs          | `0`    | Le diamètre de bordure donné à chaque nouveau monde, le chiffre que prend `/worldborder set`. `0` laisse la bordure tranquille                                                                                                                                      |
| `worldTime`      | entier, ticks          | `-1`   | L'heure du jour sur laquelle l'Overworld est verrouillé, en ticks, le chiffre que prend /time set, donc 18000 est minuit. L'horloge s'arrête et ne bouge plus, dans les mondes nouveaux comme existants. `-1` laisse le temps s'écouler                             |
| `weatherCeiling` | liste de `dimension=y` | aucun  | Le y le plus élevé qu'atteignent la pluie et la neige. Un nombre seul couvre toutes les dimensions                                                                                                                                                                  |
| `cloudHeight`    | liste de `dimension=y` | aucun  | Le y auquel les nuages sont dessinés. Un nombre seul couvre toutes les dimensions, et vide conserve la hauteur propre au jeu                                                                                                                                        |

**`worldName`** (groupe `terrain`) préremplit la zone de nom de l'écran de création de monde ; le dossier de sauvegarde en découle comme d'habitude. Il ne remplit la zone que tant qu'elle contient encore le nom par défaut du jeu, si bien qu'un nom saisi par un joueur n'est jamais écrasé, et, contrairement à la graine et au mode de jeu, il n'est pas réappliqué ensuite — ce que contient la zone à la création est le nom.

**`worldSpawn`** (groupe `terrain`) : `x,z` ou `x,y,z`. Appliqué à la création seulement. Sans y, la surface au niveau du sol du type de monde est utilisée. Les entrées non entières sont signalées et ignorées. Pertinent surtout en superplat : la recherche de point d'apparition de vanilla cherche de l'herbe au niveau de la mer, n'en trouve jamais sur une pile de couches, et peut errer sur des centaines de blocs — `worldSpawn` la fixe.

**`worldBorder`** (groupe `terrain`) : diamètre de la bordure en blocs, le chiffre que prend `/worldborder set`. Appliqué à la création ; `0` (par défaut) laisse la bordure tranquille ; elle peut encore être déplacée par commande ensuite. `worldBorderLimit` dans la configuration plafonne ce qu'un pack peut demander — un pack qui en demande plus est refusé et journalisé, pas ramené à la limite, si bien qu'un pack ne peut pas imposer à un serveur une bordure que l'opérateur n'a pas acceptée.

**`worldTime`** (groupe `terrain`) : une valeur en ticks comme la prend `/time set` (`18000` minuit, `6000` midi). Verrouille l'horloge de l'Overworld ; tout ce qui lit l'heure du jour (apparition des mobs, sommeil) voit la valeur verrouillée. `-1` (par défaut) laisse le temps s'écouler. L'équivalent pour l'Overworld du `fixedTime` d'une dimension personnalisée, et indépendant de `doDaylightCycle`.

**`cloudHeight`** (groupe `terrain`) : le y auquel les nuages sont dessinés. Un nombre seul couvre toutes les dimensions ; des lignes `dimension=y` (`0=384`) surchargent dimension par dimension. C'est ce que règle un pack aux grands bâtiments pour que l'horizon se dresse sous les nuages plutôt qu'à travers eux, et sur un monde rubic c'est un y absolu, si bien qu'un plafond relevé est l'endroit au-dessus duquel placer les nuages. Vide (par défaut), la hauteur propre au jeu est conservée, 128 dans l'Overworld, décalée vers le haut avec `terrainOffset` sur un monde rubic.

**`weatherCeiling`** (groupe `terrain`) : le y le plus élevé qu'atteignent la pluie et la neige. Un nombre seul couvre toutes les dimensions ; des lignes `dimension=y` (`0=128`) surchargent dimension par dimension. Au-dessus, la pluie ne tombe pas, la neige ne se dépose pas, les chaudrons ne se remplissent pas, la foudre ne frappe pas et aucune précipitation n'est dessinée ; en dessous, la météo est inchangée. Vide (par défaut), il n'y a aucun plafond. La glace dépend de la température plutôt que des précipitations, si bien qu'elle se forme encore au-dessus de la ligne.

### Physique du monde

*listes de valeurs*

**Physique du monde** — quatre clés `terrain`, chacune un multiplicateur de vanilla (`1.0` = inchangé), chacune prenant une valeur seule pour toutes les dimensions ou des surcharges `dimension=valeur` :

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldGravity": ["0.17", "0=1.0"],
    "worldFallDamage": ["0.17"],
    "worldJumpStrength": ["1.0"],
    "worldTerminalVelocity": ["1.0"]
  }
}
```

| Réglage                 | Met à l'échelle                                                                                                      | Remarques                                                                                                                                                                        |
| ----------------------- | -------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldGravity`          | L'accélération de chute des joueurs, mobs, objets jetés, blocs en chute, flèches, entités lancées, TNT et orbes d'XP | `0.17` est proche de la Lune ; les arcs de saut et les portées des projectiles suivent automatiquement                                                                           |
| `worldFallDamage`       | Les dégâts de chute                                                                                                  | Une dimension à faible gravité veut généralement que ce réglage soit assorti                                                                                                     |
| `worldJumpStrength`     | La vitesse de saut                                                                                                   | Met à l'échelle la force du saut de la même façon. Elle multiplie la vitesse du saut, donc la hauteur croît plus vite que la valeur : 1.5 double à peu près la hauteur d'un saut |
| `worldTerminalVelocity` | La vitesse de chute maximale, en proportion du plafond vanilla                                                       | Le vol à l'élytre n'est pas touché                                                                                                                                               |

Les quatre vides (par défaut) conservent la physique vanilla. Sur les dimensions de Galacticraft, la clé de gravité met à l'échelle la gravité propre à Galacticraft.

### Raccords du monde

*listes de valeurs*

**Raccords du monde** — empilent les dimensions à la verticale : quitter un monde par son plancher ou son plafond dépose l'entité dans la dimension située en dessous ou au-dessus, aux mêmes x et z.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "worldBelow": ["0=-1"],
    "worldAbove": ["-1=0"],
    "worldSeamEntities": true,
    "worldSeamBedrock": false
  }
}
```

| Réglage             | Valeur                                                             | Défaut  | Rôle                                                                                                                               |
| ------------------- | ------------------------------------------------------------------ | ------- | ---------------------------------------------------------------------------------------------------------------------------------- |
| `worldBelow`        | lignes `dimension=cible`, ou un id seul pour toutes les dimensions | aucun   | Dimension où l'on arrive en tombant sous le plancher du monde                                                                      |
| `worldAbove`        | idem                                                               | aucun   | Dimension où l'on arrive en montant au-delà du sommet généré, c'est-à-dire le toit du Nether et non sa limite de construction      |
| `worldSeamEntities` | booléen                                                            | `true`  | `true` : les objets, mobs et autres entités traversent. `false` : seuls les joueurs traversent                                     |
| `worldSeamBedrock`  | booléen                                                            | `false` | `true` : conserve la bedrock à la limite d'un raccord. `false` : la limite n'en génère aucune, et le passage peut donc être creusé |

Si les deux listes sont vides (le défaut), tous les mondes restent fermés. La couche de blocs la plus externe d'un monde sert de porte : entrer dans la couche du bas vous emmène vers le bas, entrer dans la couche du haut vous ramène vers le haut. Les arrivées se posent à l'écart de celle-ci, trois couches à l'intérieur en descendant et une seule en montant, pour que rien ne rebondisse aussitôt. En descendant, les couches au-dessus du point d'arrivée sont aussi dégagées jusqu'à la porte, de sorte que l'entrée reste visible d'en bas et serve de chemin de retour.

Cassez un bloc dans une couche de porte et le monde de l'autre côté apparaît à travers : le ciel de la dimension du dessous se montre sous le plancher, et celui de la dimension du dessus au-dessus du plafond. Cet effet n'est dessiné que côté client, dans la distance d'affichage, et ne change rien au monde lui-même. L'élan se conserve à la traversée.

Les traversées d'un joueur sont mémorisées. Descendre marque le trou, et remonter près de lui vous dépose là où ce trou vous avait placé la dernière fois, si bien qu'un puits que vous empruntez souvent vous ramène toujours au même endroit connu plutôt qu'à un endroit nouveau. Le premier retour détermine l'atterrissage : cet endroit s'il a un sol dessous, sinon la place debout la plus proche en s'éloignant du raccord d'une hauteur à la fois, et sinon une niche creusée dans le bord juste à côté du trou, puisqu'un puits creusé droit vers le bas n'a pas encore de rebord. Traverser vers le haut à un endroit où aucun de vos trous ne se trouve à proximité crée simplement un nouvel atterrissage. Arriver par le bas sans aucun emplacement praticable à proximité ramène à la surface de cette colonne. Les pieds et la tête sont dégagés si l'endroit est dans la roche, en cassant ces blocs normalement pour qu'ils lâchent leur contenu, conteneurs compris.

Les chaînes s'empilent en donnant à chaque dimension ses propres lignes, et les cavaliers et leurs montures traversent séparément.

Les passages s'appliquent aux joueurs. Un joueur qui n'a pas débloqué la cible reçoit le message de refus du passage et est replacé sur le dernier sol où il se tenait, ou sur une corniche près du raccord ; les raccords ne posent aucun bloc, donc un puits verrouillé ne peut pas être exploité en y tombant. Les objets et les mobs n'ont pas de passage propre : avec `worldSeamEntities` à `true`, ils traversent quel que soit celui qui les a perdus, et `false`, ils tombent au-delà d'un plancher ouvert et sont perdus comme dans n'importe quel trou. `worldSeamBedrock` scelle le plancher à la place, et un pack qui garde sa bedrock fournit lui-même le passage, généralement une [surcharge de propriétés](03-blocks-and-items-2.md#surcharges-de-propriétés) donnant à `minecraft:bedrock` une `hardness` positive. Les chunks générés avant le raccord conservent la bedrock qu'ils ont déjà.

**Mondes Rubic** — `rubicWorld`, `worldMinHeight`, `worldMaxHeight`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist` et `terrainOffset` sont aussi des clés de `terrain` : voir [Mondes Rubic](06-the-world-2.md#mondes-rubic).

## Clés de touche, de HUD et d'événement client

*référence*

Les clés des quatre fichiers de pack qui s'exécutent sur le client. Chaque section a ses propres règles, dans [Fichiers de touches](09-control-1.md#fichiers-de-touches), [Fichiers de HUD](09-control-1.md#fichiers-de-hud), [Événements client](09-control-1.md#événements-client) et [Fichiers de visualisation JEI](10-other-mods.md#fichiers-de-visualisation-jei).

### Clés de touche

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| Clé        | Requis | Valeur            | Défaut | Rôle                                                                              |
| ---------- | ------ | ----------------- | ------ | --------------------------------------------------------------------------------- |
| `requires` | non    | liste de chaînes  | aucun  | Mods, espaces de noms ou options `config:` qui doivent être présents              |
| `key`      | oui    | nom de touche     | aucun  | La touche pressée, comme `key.keyboard.g`                                         |
| `name`     | oui    | texte             | aucun  | L'étiquette dans l'écran des commandes ; une clé de langue est traduite           |
| `category` | non    | texte             | `RDPL` | Le groupe de l'écran des commandes                                                |
| `runs`     | non    | texte             | aucun  | Démarré pour le joueur à chaque appui                                             |
| `cooldown` | non    | entier, ticks     | `0`    | Le délai minimal entre deux appuis                                                |
| `command`  | non    | nom en minuscules | aucun  | Une commande de pack pour la même action ; demande un `runs` qui est une fonction |

### Clés du HUD

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| Où        | Clé                                   | Valeur                                                                                             | Défaut               | Rôle                                                                 |
| --------- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | -------------------------------------------------------------------- |
| fichier   | `requires`                            | liste de chaînes                                                                                   | aucun                | Mods, espaces de noms ou options `config:` qui doivent être présents |
| fichier   | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | Où se place la rangée                                                |
| fichier   | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | Déplace la rangée depuis son ancrage, en pixels                      |
| fichier   | `show`                                | objet                                                                                              | toujours             | Quand la rangée s'affiche                                            |
| fichier   | `parts`                               | liste                                                                                              | aucun                | Les parties, dessinées de gauche à droite                            |
| affichage | `synced`                              | nom de valeur synchronisée                                                                         | aucun                | La valeur synchronisée que testent les clés ci-dessous               |
| affichage | `is`, `isNot`                         | texte, nombre ou vrai/faux                                                                         | aucun                | Égal à, ou différent de                                              |
| affichage | `atLeast`, `atMost`, `above`, `below` | nombre                                                                                             | aucun                | Bornes numériques ; `above` et `below` sont strictes                 |
| affichage | `set`                                 | booléen                                                                                            | `true`               | `false` n'affiche que tant que la valeur n'est pas définie           |
| affichage | `data`                                | une vérification, ou une liste                                                                     | aucun                | Vérifications comme dans les données synchronisées                   |
| affichage | `stage`, `notStage`                   | nom d'étape, ou liste                                                                              | aucun                | Affichée avec, ou sans, ces étapes                                   |
| affichage | `holds`                               | id d'objet, tag `#` ou `*`                                                                         | aucun                | Affichée tant qu'une main tient un objet correspondant               |
| affichage | `screen`                              | `none`, `any`, ou un nom de classe d'écran                                                         | `any`                | Quel écran peut être ouvert                                          |
| partie    | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`                                     | aucun                | La partie à dessiner                                                 |
| partie    | `text`                                | texte avec `{name}`                                                                                | vide                 | Texte d'une partie texte                                             |
| partie    | `texture`                             | `namespace:path`                                                                                   | aucun                | Image d'une icône, ou d'un rectangle                                 |
| partie    | `item`                                | id d'objet                                                                                         | aucun                | Objet d'une partie objet                                             |
| partie    | `value`, `max`                        | nombre ou `{name}`                                                                                 | `0`, `100`           | Remplissage de la barre, par rapport à `max`                         |
| partie    | `color`                               | couleur hexadécimale                                                                               | `#FFFFFF`            | Couleur de la barre, du rectangle ou de la ligne                     |
| partie    | `back`                                | couleur hexadécimale                                                                               | `#000000`            | Fond d'une barre                                                     |
| partie    | `from`, `to`                          | couleurs hexadécimales pour un dégradé                                                             | `#FFFFFF`, `#000000` | Début et fin du dégradé                                              |
| partie    | `to`                                  | `[x, y]` pour une ligne                                                                            | aucun                | Point d'arrivée d'une ligne, relatif à la partie                     |
| partie    | `direction`                           | `vertical` ou `horizontal`                                                                         | `vertical`           | Sens du dégradé                                                      |
| partie    | `width`, `height`                     | pixels entiers                                                                                     | selon le type        | Taille de la partie                                                  |
| partie    | `x`, `y`, `alpha`                     | pixels entiers ; 0 à 1                                                                             | `0`, `1`             | Décalage et transparence                                             |

### Clés d'événement client

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note.pling" }
```

| Clé        | Requis                        | Valeur                                                                                          | Défaut    | Rôle                                                                 |
| ---------- | ----------------------------- | ----------------------------------------------------------------------------------------------- | --------- | -------------------------------------------------------------------- |
| `requires` | non                           | liste de chaînes                                                                                | aucun     | Mods, espaces de noms ou options `config:` qui doivent être présents |
| `event`    | oui                           | `client_start`, `client_login`, `client_logout`, `client_tick`, `debug_text`, `block_highlight` | aucun     | Le type                                                              |
| `every`    | non                           | entier de ticks, au moins 1                                                                     | `20`      | Seulement pour `client_tick`                                         |
| `filter`   | non                           | `dimension` ; aussi `block` et `item` pour `block_highlight`                                    | tous      | Quels événements comptent                                            |
| `when`     | non                           | objet                                                                                           | aucun     | Conditions que le client peut tester ; les autres refusent l'entrée  |
| `show`     | non                           | liste d'identifiants de fichiers HUD                                                            | aucun     | Éléments du HUD à afficher                                           |
| `hide`     | non                           | liste d'identifiants de fichiers HUD                                                            | aucun     | Éléments du HUD à masquer                                            |
| `sound`    | non                           | id d'événement sonore                                                                           | aucun     | Son à jouer                                                          |
| `volume`   | non                           | nombre                                                                                          | `1.0`     | Volume du son                                                        |
| `pitch`    | non                           | nombre                                                                                          | `1.0`     | Hauteur du son                                                       |
| `line`     | obligatoire pour `debug_text` | texte avec `{name}`                                                                             | aucun     | Ligne F3 ajoutée                                                     |
| `side`     | non                           | `left` ou `right`                                                                               | `left`    | Colonne F3 de la ligne                                               |
| `color`    | non                           | couleur hexadécimale                                                                            | `#000000` | Couleur de la boîte pour `block_highlight`                           |
| `alpha`    | non                           | 0 à 1                                                                                           | `0.4`     | Transparence de la boîte pour `block_highlight`                      |

Les clés `when` que le client ne peut pas lire refusent l'entrée d'événement client : `environments`, `season`, `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, et les clés d'équipe, de score et de régime.

### Clés de visualisation

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft.fuel"] }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| Clé            | Requis | Valeur                                                     | Défaut | Rôle                                                                                                              |
| -------------- | ------ | ---------------------------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------- |
| `requires`     | non    | liste de chaînes                                           | aucun  | Mods, espaces de noms ou options `config:` qui doivent être présents                                              |
| `info`         | non    | liste d'objets avec `items` et `text`                      | aucun  | Une page de description dans JEI pour les objets listés ; `text` est une clé de langue                            |
| `hide_recipes` | non    | sélecteur de recette, plus `types` en ids de catégorie JEI | aucun  | Masque les recettes d'artisanat que le sélecteur désigne, et chaque catégorie de `types`                          |
| `add_items`    | non    | liste d'ids d'objet, `{nbt}` permis                        | aucun  | Piles d'objets ajoutées à la liste des objets de JEI ; une pile qui ne diffère que par son NBT demande `subtypes` |
| `hide_items`   | non    | liste de noms de blocs et d'objets, `#ore` permis          | aucun  | Objets masqués de la liste des objets de JEI                                                                      |
| `hide_fluids`  | non    | liste de noms de fluides                                   | aucun  | Fluides masqués de la liste des ingrédients de JEI                                                                |
| `subtypes`     | non    | objet, id d'objet vers liste de clés NBT                   | aucun  | Clés NBT qui font compter les piles d'un objet comme entrées différentes                                          |
| `catalysts`    | non    | liste d'objets avec `category` et `items`                  | aucun  | Objets montrés comme catalyseurs d'une catégorie JEI                                                              |
| `groups`       | non    | liste d'objets                                             | aucun  | Non pris en charge sous JEI : journalisé une fois et non affiché                                                  |

## Liste des dossiers

*référence*

Chaque dossier, avec son chemin complet et un lien vers la section qui le décrit, se trouve dans [Où vont les fichiers](01-getting-started.md#où-vont-les-fichiers).

## Commandes

*référence*

### Vos propres commandes

*commandes*

`/rdpl` s'exécute sur votre propre machine et ne demande aucune permission, car tout ce qu'elle touche vous appartient. Un rechargement réanalyse le dossier qui est le vôtre, réapplique vos [surcharges de propriétés](03-blocks-and-items-2.md#surcharges-de-propriétés) à votre propre copie des blocs et des objets, et actualise vos propres ressources ; il n'atteint aucun serveur, donc la copie du serveur se recharge avec `/rdplserver reload`. En solo, les deux ne font qu'une seule machine, si bien que `/rdpl reload` recharge aussi les tables de butin, les progrès et les fonctions du serveur intégré, comme le rechargement propre à vanilla. Elle fonctionne sur n'importe quel serveur, qu'il ait le mod ou non.

| Commande                                                                                      | Niveau           | Rôle                                                                                                                                                                                                                                                         |
| --------------------------------------------------------------------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdpl list`                                                                                  | aucun            | Chaque pack chargé, sa priorité et son contenu. Cliquez sur un pack pour chercher un fichier dedans                                                                                                                                                          |
| `/rdpl which <namespace:path>`                                                                | aucun            | Quel pack fournit un fichier donné, et quels packs il masque                                                                                                                                                                                                 |
| `/rdpl reload`                                                                                | aucun            | Réanalyse le dossier, réapplique vos surcharges de propriétés et recharge vos propres ressources. Il n'atteint aucun serveur : la copie du serveur se recharge avec `/rdplserver reload` ; les recettes demandent un redémarrage                             |
| `/rdpl reload <group>`                                                                        | aucun            | Ne recharge qu'un seul type : `textures`, `models`, `languages`, `sounds` ou `shaders`                                                                                                                                                                       |
| `/rdpl unused`                                                                                | aucun            | Fichiers de vos packs que rien n'a encore demandés, souvent une faute de frappe dans un chemin                                                                                                                                                               |
| `/rdpl config unused`                                                                         | aucun            | Fichiers d'options dans `rdploader/config` qu'aucun pack installé ne définit plus                                                                                                                                                                            |
| `/rdpl config prune`                                                                          | aucun            | Supprime ces fichiers                                                                                                                                                                                                                                        |
| `/rdpl pixelmap <namespace:path>`                                                             | aucun            | Ce qu'une [carte de pixels](03-blocks-and-items-1.md#textures-écrites-sous-forme-de-cartes-de-pixels) a donné, caractère par caractère                                                                                                                       |
| `/rdpl biome list`                                                                            | aucun            | Chaque biome pouvant être généré, et son id                                                                                                                                                                                                                  |
| `/rdpl biome list all`                                                                        | aucun            | Pareil, y compris les biomes que rien ne peut générer                                                                                                                                                                                                        |
| `/rdpl biome here`                                                                            | aucun            | Le biome dans lequel vous vous trouvez                                                                                                                                                                                                                       |
| `/rdpl dumpregistry`                                                                          | celui du serveur | Liée. Écrit chaque identifiant de bloc et d'objet, avec ses métadonnées et son NBT par défaut, dans `rdpl-registry.txt` à la racine du serveur                                                                                                               |
| `/rdpl biome find <name>`                                                                     | celui du serveur | Liée. Transmise à `/rdplserver biome find`, le seul côté à connaître la graine                                                                                                                                                                               |
| `/rdpl team`                                                                                  | aucun            | Les camps qu'un pack a mis en place, chacun dans sa couleur, celui dans lequel vous êtes, et qui dirige chacun                                                                                                                                               |
| `/rdpl team join [name]`                                                                      | aucun            | Rejoindre un camp. Seuls les camps que le pack laisse ouverts sont proposés ; un camp de mobs n'est pas un camp que l'on peut rejoindre. Sans nom, vous êtes placé dans le camp qui a le moins de joueurs parmi ceux qui acceptent des joueurs par `balance` |
| `/rdpl team leave`                                                                            | aucun            | Quitter le camp dans lequel vous êtes                                                                                                                                                                                                                        |
| `/rdpl team vote <player>`                                                                    | aucun            | Voter pour celui qui dirige votre camp, lorsque le pack choisit son chef par un vote. Une égalité ne laisse personne à la tête                                                                                                                               |
| `/rdpl team claim`                                                                            | aucun            | Prendre la direction de votre camp, lorsque le pack permet de la revendiquer et que personne dans le camp ne la détient                                                                                                                                      |
| `/rdpl round start`                                                                           | aucun            | Lance la manche, lorsque le pack la retient dans un hall (`opens.by`). Pour le chef d'un camp, ou un opérateur                                                                                                                                               |
| `/rdpl round reset`                                                                           | aucun            | Réinitialise la manche en cours, ou soumet cette réinitialisation à un vote, selon le `reset` du pack. Pour le chef d'un camp, un joueur d'un camp que le pack autorise à lancer un vote, ou un opérateur                                                    |
| `/rdpl round vote yes`, `no`                                                                  | aucun            | Voter dans un vote en cours pour réinitialiser la manche. Pour un joueur dans un camp                                                                                                                                                                        |
| `/rdpl team members [side]`                                                                   | aucun            | Lien. Les joueurs de chaque camp, ou du camp nommé                                                                                                                                                                                                           |
| `/rdpl team join <side> <player>`                                                             | celui du serveur | Lien. Place un joueur dans un camp aussitôt, en déclenchant `team_join`. Pour un opérateur                                                                                                                                                                   |
| `/rdpl round end`                                                                             | celui du serveur | Lien. Termine la manche en cours par la fin normale, en déclenchant `round_end`. Pour un opérateur                                                                                                                                                           |
| `/rdpl round scores`                                                                          | aucun            | Lien. Le score de chaque camp pour cette manche                                                                                                                                                                                                              |
| `/rdpl intro [player] [now]`                                                                  | aucun            | Lien. Rejoue l'intro à la prochaine connexion, ou avec `now` tout de suite. Un autre joueur nécessite un opérateur                                                                                                                                           |
| `/rdpl oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `game` | celui du serveur | Liées. Transmises mot pour mot à `/rdplserver`, qui décide ; voir le tableau ci-dessous                                                                                                                                                                      |

**Quelles sous-commandes serveur sont liées, et pourquoi les autres ne le sont pas.** Une sous-commande serveur reçoit une transmission exactement lorsque le client n'a aucun sens propre pour ce nom : `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team` et `game` ne peuvent signifier que ce que veut le serveur, donc `/rdpl` les lui confie. Les six que le client possède aussi, `reload`, `list`, `which`, `unused`, `config` et `biome`, gardent leur propre sens, celui de vos packs et de votre client, et les transmettre le leur ôterait. `biome find` est de toute façon la seule partie d'un nom partagé qui revient au serveur, puisque lui seul connaît la graine du monde ; cette seule forme est donc transmise, tandis que `biome list` et `biome here` restent chez vous. Cela règle aussi la question des permissions : c'est la vérification d'opérateur du serveur qui tranche, et un client ne peut ni la contourner ni se voir donner une réponse fabriquée.

**`/rdpl` atteint aussi la commande serveur.** Tout ce que `/rdpl` ne traite pas lui-même, `oregen`, `generators`, `gate`, `dimensions`, `pregen`, `intro`, `goto`, `vein`, `team` et `game`, est transmis tel quel à `/rdplserver` et proposé dans la complétion par tabulation, de sorte qu'une seule commande suffit à taper en solo. Elle est transmise mot pour mot et le serveur décide comme toujours, permissions comprises : taper le nom plus court n'ouvre donc rien. Les sous-commandes que les deux possèdent, `reload`, `list`, `which`, `unused`, `biome` et `config`, restent à `/rdpl` et désignent les packs propres au client. `biome find` est la seule exception au sein d'un nom partagé : seul le serveur connaît la graine du monde, donc cette forme est transmise tandis que `biome list` et `biome here` répondent depuis votre propre client.

**Édition au quotidien :** `/rdpl reload textures` est bien plus rapide que F3+T dans un gros modpack. F3+T fonctionne toujours et recharge tout. Utilisez `/rdpl reload` seul lorsque vous *ajoutez* ou *supprimez* un fichier, car cela change le contenu du dossier.

### Commandes serveur

*commandes serveur*

Sur un serveur dédié, `/rdplserver` fait la même chose pour la copie du dossier propre au serveur. La colonne Niveau est le niveau de permission dont un émetteur a besoin : `3` est un opérateur, `2` admet aussi les blocs de commande, `0` est n'importe quel joueur, et `4` est au-dessus de l'opérateur et n'atteint personne. Seules `intro`, `team`, `card`, `data` et les trois formes de `goto` sont ouvertes en dessous du niveau opérateur, et `goto` est la seule qu'un pack peut déplacer.

#### Packs et fichiers

*commandes serveur*

| Commande                                                                      | Niveau | Rôle                                                                                                                                                                                                                                                                                                                                                   |
| ----------------------------------------------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver reload`                                                          | 3      | Réanalyse le dossier du serveur et recharge les dossiers du tableau ci-dessous                                                                                                                                                                                                                                                                         |
| `/rdplserver list`                                                            | 3      | Chaque pack que le serveur a chargé, sa priorité et son contenu                                                                                                                                                                                                                                                                                        |
| `/rdplserver which <namespace:path>`                                          | 3      | Quel pack fournit un fichier donné, et quels packs il masque                                                                                                                                                                                                                                                                                           |
| `/rdplserver unused`                                                          | 3      | Fichiers des packs du serveur que rien n'a demandés                                                                                                                                                                                                                                                                                                    |
| `/rdplserver config unused`                                                   | 3      | Fichiers d'options dans `rdploader/config` qu'aucun pack installé ne définit plus                                                                                                                                                                                                                                                                      |
| `/rdplserver config prune`                                                    | 3      | Supprime ces fichiers                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver dumpregistry`                                                    | 3      | Écrit chaque identifiant de bloc et d'objet, avec ses métadonnées, ses variantes et son NBT par défaut, dans `rdpl-registry.txt` à la racine du serveur, et répond avec le chemin et les totaux                                                                                                                                                        |
| `/rdplserver weight [player]`                                                 | 3      | Affiche le poids porté, la limite, le palier et la vitesse de déplacement du joueur, ou indique que les poids d'objets sont désactivés                                                                                                                                                                                                                 |
| `/rdplserver weight held`                                                     | 3      | Affiche le poids de l'objet dans votre main principale : par unité, la pile entière, et l'objet seul quand c'est un conteneur qui compte son contenu                                                                                                                                                                                                   |
| `/rdplserver locks [player]`                                                  | 3      | Affiche les groupes de [verrou d'objet](04-crafting-loot-and-trade.md#verrous-dobjets) ouverts pour le joueur et combien de recettes les [verrous de recette](04-crafting-loot-and-trade.md#verrous-de-recettes) lui interdisent (les dix premières par nom). Le dit quand aucun verrou n'est défini                                                   |
| `/rdplserver ender <player> list`                                             | 3      | Liste les emplacements du [magasin ender](03-blocks-and-items-1.md#conteneurs) du joueur, en ligne ou non                                                                                                                                                                                                                                              |
| `/rdplserver ender <player> give`                                             | 3      | Déplace la pile d'objets de votre main principale dans le magasin ender du joueur, en fusionnant d'abord dans les piles identiques, et le dit quand il n'y a pas de place                                                                                                                                                                              |
| `/rdplserver ender <player> take <slot>`                                      | 3      | Déplace la pile de cet emplacement (compté à partir de 1) dans votre inventaire ; ce qui ne rentre pas reste dans l'emplacement                                                                                                                                                                                                                        |
| `/rdplserver ender <player> clear [slot]`                                     | 3      | Vide cet emplacement, ou tout le magasin sans emplacement                                                                                                                                                                                                                                                                                              |
| `/rdplserver scriptdata list world`                                           | 3      | Liste les clés des [données de script](09-control-1.md#scripts) du monde. Le dit quand elles sont vides                                                                                                                                                                                                                                                |
| `/rdplserver scriptdata list player <player>`                                 | 3      | Liste les clés des données de script de ce joueur en ligne                                                                                                                                                                                                                                                                                             |
| `/rdplserver scriptdata list team <team>`                                     | 3      | Liste les clés des données de script de cette équipe. L'équipe doit être une que définit un pack                                                                                                                                                                                                                                                       |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`    | 3      | Affiche la valeur d'une clé : un texte, un nombre, ou true ou false. Refusé quand la clé n'est pas définie                                                                                                                                                                                                                                             |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>` | 3      | Supprime une clé. Refusé quand la clé n'est pas définie                                                                                                                                                                                                                                                                                                |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`        | 3      | Supprime chaque clé de cette portée                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver diet <player> [get]`                                             | 3      | Affiche le nombre d'aliments différents que le joueur a dans la mémoire de régime, et le nombre d'aliments qu'il a jamais mangés. Refusé quand aucun pack ne définit de [régime](04-crafting-loot-and-trade.md#variété-alimentaire)                                                                                                                    |
| `/rdplserver diet <player> reset`                                             | 3      | Remet les aliments mangés du joueur à leur état de départ, puis affiche les nouveaux compteurs                                                                                                                                                                                                                                                         |
| `/rdplserver hearts <player> [get]`                                           | 3      | Affiche les cœurs actuels du joueur et sa santé maximale                                                                                                                                                                                                                                                                                               |
| `/rdplserver hearts <player> reset`                                           | 3      | Remet les compteurs de cœurs du joueur aux cœurs de départ, comme le fait une remise à zéro de manche : les compteurs de pertes restent, les autres sont effacés. Affiche ensuite les nouveaux cœurs                                                                                                                                                   |
| `/rdplserver exposure <player> [get]`                                         | 3      | Affiche chaque [exposition](05-creatures-and-hazards-2.md#expositions) avec le niveau actuel du joueur et son niveau le plus haut. Refusé quand aucun pack ne définit d'exposition                                                                                                                                                                     |
| `/rdplserver exposure <player> reset`                                         | 3      | Efface chaque niveau d'exposition et minuterie de dégâts du joueur. Un joueur encore sur la source récupère le niveau au prochain scan                                                                                                                                                                                                                 |
| `/rdplserver schedule list`                                                   | 3      | Liste chaque [planification](05-creatures-and-hazards-1.md#planifications) avec son id, la fonction qu'elle exécute et son prochain déclenchement : dans combien de ticks, puis chaque jour pour une planification `at`, ou plus jamais pour une planification unique déjà exécutée. L'id est le `id` du fichier, ou le nom du fichier s'il n'en a pas |
| `/rdplserver schedule run <id>`                                               | 3      | Exécute la fonction de cette planification maintenant, en tant que serveur, quelles que soient ses conditions, et laisse son minuteur tel quel                                                                                                                                                                                                         |

`/rdplserver reload` réanalyse d'abord le dossier, puis recharge les dossiers de ce tableau, et il ajoute, retire et remet à niveau les [commandes de pack](#commandes-de-pack). Tout le reste est lu une seule fois au démarrage du serveur, si bien qu'un changement demande un redémarrage. Les dossiers de recettes sont dans ce second groupe : `recipes`, `recipe_swaps`, `craft_rules` et `recipe_removals` sont appliqués pendant que le jeu construit ses recettes au démarrage, et un rechargement ne relance pas cela. `recipe_locks` est le seul dossier de recettes qui se recharge.

| Dossiers                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Se recharge avec `/rdplserver reload`                                                                                                                                                                                               |
| -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `advancements`, `loot_tables`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            | Oui, le jeu recharge ses propres copies                                                                                                                                                                                             |
| `config`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Oui, lu lors de l'analyse                                                                                                                                                                                                           |
| `teams`, `scoring`, `dice`, `games`, `cards`, `dialogs`, `hearts`, `diets`, `scripts`, `syncdata`, `zones`, `hurt_rules`, `schedules`, `spawn_locks`, `spawn_swaps`, `item_locks`, `recipe_locks`, `weights`, `overrides`, `entity_overrides`, `brewing`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 | Oui, chacun est de nouveau chargé par le rechargement                                                                                                                                                                               |
| `loot_injections`, `loot_removals`, `block_drops`, `player_loot`, `soulbound`, `columns`, `veins`, `paired_doors`, `carries`, `harvests`, `flower_spreads`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | Oui, chacun est relu après l'analyse                                                                                                                                                                                                |
| `for_each`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               | Oui, les générateurs tournent de nouveau. Une modification des fichiers `items`, `blocks`, `recipes`, `furnace` ou `oredict` qu'ils écrivent demande un redémarrage ; voir [Générateurs](04-crafting-loot-and-trade.md#générateurs) |
| `blocks`, `items`, `fluids`, `fluid_rules`, `materials`, `tabs`, `sounds`, `potions`, `potion_types`, `enchantments`, `recipes`, `recipe_swaps`, `craft_rules`, `recipe_removals`, `furnace`, `fuels`, `functions`, `worldgen`, `worldtemplates`, `gates`, `exposures`, `caveregions`, `dimensions`, `celestial`, `portalframes`, `worldintro`, `structures`, `villages`, `structuremaps`, `citymaps`, `pathintersects`, `dungeons`, `dungeonthemes`, `blastplaster`, `gamerules`, `raids`, `biomes`, `entities`, `villagers`, `trades`, `tooltips`, `oredict`, `langgates`, `registry_remap`, `disabled`, `hardness`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `sleeping`, `leaf_decay`, `orders`, `ranks`, `commands`, `command_guards` | Non, ils sont lus au démarrage et demandent un redémarrage                                                                                                                                                                          |

#### Monde et génération

*commandes serveur*

| Commande                                  | Niveau | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ----------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3      | Totaux cumulés de la génération de minerais bloquée, par mod et par type                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver generators`                  | 3      | Totaux cumulés des générateurs de monde bloqués, par mod et par type                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver biome`                       | 3      | Chaque biome pouvant être généré sur le serveur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver biome list [all]`            | 3      | La même chose avec l'id de chaque biome ; `all` inclut ceux que rien ne peut générer                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver biome here`                  | 3      | Le biome dans lequel vous vous trouvez, puis la région de grotte (ou `none`) et les structures à cet endroit. La console ne se trouve nulle part, donc depuis elle la commande demande un joueur à la place                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver biome here <player>`         | 3      | Le biome, la région de grotte et les structures à l'emplacement de ce joueur, forme que veulent la console et un script                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver biome find <name>`           | 3      | L'endroit le plus proche où un biome se génère, sans générer de chunks pour le chercher                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver dimensions`                  | 3      | Chaque dimension, y compris celles ajoutées par des packs, chacune avec une seconde ligne de ses traits (gravité, dégâts de chute, gravité des flèches, durée du jour, pluie, neige), ses environnements et celui en usage, sa saison et son jour, et si son fichier recouvre une dimension existante ou si la dimension appartient au pack                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver vein <entry> [radius]`       | 3      | Où une entrée de worldgen de type `vein` a ses filons semés dans ce nombre de chunks (de 1 à 64, 8 par défaut) autour de l'endroit où elle est lancée, du plus proche au plus lointain, que ces chunks existent déjà ou non. `/rdpl vein` y est transmise                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3      | Sans `grow`, affiche l'arbre en croissance à cette base ou cette pousse, ou à n'importe quel bloc que cet arbre a placé : sa règle ou sa pousse, la forme choisie avec sa rotation et son reflet, le pas atteint sur le total, la hauteur et la largeur de la forme finale, la phase, le mode, la progression vers le prochain pas, l'âge, la dernière raison pour laquelle il n'a pas poussé, combien de blocs il possède et a perdus, et combien de bûches sont détachées du tronc (0 quand il est sain). Un arbre abattu dit combien de feuilles il doit encore relâcher. Affiche `no tree at x y z` quand il n'y en a pas. `grow n` (1 par défaut, 64 au plus) fait n pas d'un coup, les étapes de pousse d'abord, sans jet de chance, ni test de lumière ou de condition ; la place est toujours vérifiée. Sur une pousse qui correspond avec `trees` et sans arbre encore, le premier `grow` le démarre |

#### Commandes de passage

*commandes serveur*

| Commande                                  | Niveau | Rôle                                |
| ----------------------------------------- | ------ | ----------------------------------- |
| `/rdplserver gate list`                   | 3      | Chaque passage et s'il est ouvert   |
| `/rdplserver gate check <player>`         | 3      | Quels passages un joueur a franchis |
| `/rdplserver gate grant <player> <gate>`  | 3      | Ouvre un passage pour un joueur     |
| `/rdplserver gate revoke <player> <gate>` | 3      | Le referme                          |

#### Commandes de données synchronisées

*commandes serveur*

`<target>` est `world`, ou un joueur : un nom, ou un sélecteur qui désigne un seul joueur. `<team>` est le nom d'une équipe du tableau des scores. `<name>` est le nom de la valeur. Chaque commande répond dans le chat, et un réglage que les règles refusent le dit là et dans le journal.

| Commande                                                 | Niveau | Rôle                                                                                                                                                                                              |
| -------------------------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`           | 2      | Définit une valeur déclarée, du type avec lequel elle a été déclarée. Le texte peut contenir des espaces                                                                                          |
| `/rdplserver data set <target> <name> <type> <value>`    | 2      | Définit une valeur en nommant son type, `text`, `number` ou `bool`. Un nom sans fichier demande le type, et un nom avec fichier demande son propre type. Un bool vaut `true`, `false`, `1` ou `0` |
| `/rdplserver data add <target> <name> <amount>`          | 2      | Ajoute un nombre à une valeur numérique, à partir de sa valeur par défaut ou de 0. Une valeur qui n'est pas un nombre est refusée                                                                 |
| `/rdplserver data remove <target> <name>`                | 2      | Supprime la valeur, de sorte que sa valeur par défaut, ou rien, réapparaît                                                                                                                        |
| `/rdplserver data get <target> <name>`                   | 2      | Indique ce que donne une lecture : pour un joueur sa propre valeur, puis celle de son équipe, puis celle du monde, puis la valeur par défaut ; pour le monde sa valeur, puis la valeur par défaut |
| `/rdplserver data list [target]`                         | 2      | Liste les valeurs définies pour une cible, le monde si rien n'est indiqué. Les valeurs par défaut ne sont pas listées                                                                             |
| `/rdplserver data team <team> set <name> <value>`        | 2      | Définit une valeur déclarée pour une équipe, du type avec lequel elle a été déclarée. Une équipe qui n'existe pas est refusée                                                                     |
| `/rdplserver data team <team> set <name> <type> <value>` | 2      | Définit une valeur d'équipe en nommant son type, comme pour un joueur                                                                                                                             |
| `/rdplserver data team <team> add <name> <amount>`       | 2      | Ajoute un nombre à la valeur numérique d'une équipe, en partant de sa valeur par défaut ou de 0                                                                                                   |
| `/rdplserver data team <team> remove <name>`             | 2      | Retire la valeur de l'équipe : la valeur du monde, sa valeur par défaut ou rien s'affiche de nouveau pour ses membres. Fonctionne pour une équipe qui n'existe plus                               |
| `/rdplserver data team <team> get <name>`                | 2      | Affiche la valeur propre à l'équipe, puis la valeur par défaut                                                                                                                                    |
| `/rdplserver data team <team> list`                      | 2      | Liste les valeurs définies pour une équipe. Les valeurs par défaut ne sont pas listées                                                                                                            |

#### Commandes de relais

*commandes serveur*

| Commande                                                         | Niveau | Ce qu'elle fait                                                                                                                                                                                                                                   |
| ---------------------------------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <joueur>`                              | 2      | Les étapes de la liste d'un joueur                                                                                                                                                                                                                |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`     | 2      | Ajoute le relais à cette position à la liste que désigne son `scope` : la liste globale pour un relais global, la liste d'équipe du joueur pour un relais `team`, sinon celle du joueur. La dimension est celle de l'expéditeur si elle est omise |
| `/rdplserver portway forget <joueur> <x> <y> <z> [dimension]`    | 2      | Retire une étape de la liste d'un joueur                                                                                                                                                                                                          |
| `/rdplserver portway forget <joueur> all`                        | 2      | Vide la liste d'un joueur                                                                                                                                                                                                                         |
| `/rdplserver portway forget <joueur> network <nom>`              | 2      | Retire les étapes d'un réseau                                                                                                                                                                                                                     |
| `/rdplserver portway global list`                                | 2      | Les arrêts que tous les joueurs connaissent, les portways dont `global` est activé                                                                                                                                                                |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`      | 2      | Retire un arrêt de la liste globale partagée ; `all` et `network <name>` fonctionnent à la place de la position                                                                                                                                   |
| `/rdplserver portway team <name> list`                           | 2      | Les relais qu'une équipe partage                                                                                                                                                                                                                  |
| `/rdplserver portway team <name> forget <x> <y> <z> [dimension]` | 2      | Retire un relais de la liste d'une équipe ; `all` et `network <name>` remplacent la position                                                                                                                                                      |
| `/rdplserver portway send <joueur> <x> <y> <z> [dimension]`      | 2      | Envoie un joueur au relais de cette position, avec ce qu'il emporte, les sons, les particules et la carte d'arrivée, sans passage, prix ni attente                                                                                                |
| `/rdplserver portway cooldown <joueur> <secondes>`               | 2      | Fixe combien de temps un joueur doit attendre avant son prochain voyage. `0` l'efface                                                                                                                                                             |

#### Commandes de prégénération

*commandes serveur*

| Commande                              | Niveau | Rôle                                                                                                                                                |
| ------------------------------------- | ------ | --------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver pregen <radius>`         | 3      | Génère chaque chunk dans ce nombre de chunks autour de l'endroit où elle est lancée. Voir [Prégénération](07-generating-the-world.md#prégénération) |
| `/rdplserver pregen <radius> relight` | 3      | Ne lance que la passe d'éclairage sur les terres qui existent déjà                                                                                  |
| `/rdplserver pregen status`           | 3      | Où en est une exécution                                                                                                                             |
| `/rdplserver pregen stop`             | 3      | Y met fin                                                                                                                                           |

#### Joueurs, équipes et manches

*commandes serveur*

| Commande                                                                                 | Niveau | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| ---------------------------------------------------------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [player] [now]`                                                       | 0      | Rejoue l'intro du monde à la prochaine connexion, ou la joue tout de suite avec `now`, comme le fait l'appel de script `rdpl.playIntro()`. Sans joueur, c'est vous, et n'importe quel joueur peut l'exécuter. Nommer un autre joueur demande le niveau 3. `now` ne fait rien pour un joueur sur un client vanilla, pour un joueur qui lit déjà l'intro, ou pour un joueur sans page le concernant                                                                                                                                                                                                                                            |
| `/rdplserver sneak [on\|off]`                                                            | 0      | Active ou désactive la pousse par accroupissement pour vous-même là où l'environnement a `growth.sneak.toggle` (sans mot, elle bascule) ; ailleurs, elle indique seulement que l'effet est désactivé. Tout joueur peut l'exécuter                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0      | Identiques aux formes `/rdpl team` ci-dessus, qui leur sont transmises                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver round start`                                                                | 0      | Identique à `/rdpl round start`, qui lui est transmise                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver round reset`, `round vote yes`, `round vote no`                             | 0      | Identiques aux formes `/rdpl round` ci-dessus, qui leur sont transmises                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver card <rule> [players]`                                                      | 2      | Affiche une [règle de carte](08-game-modes.md#cartes) aux joueurs nommés, ou à vous-même, par son id ou son nom de fichier. `when`, `repeat` et `cooldown` sont ignorés                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver card <rule> [players] key=value...`                                         | 2      | Comme la commande ci-dessus, et chaque `key=value` remplace `{key}` dans le titre et les lignes de la carte. Les mots placés après une paire sans `=` font partie de sa valeur                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver talk <number>`                                                              | 0      | Choisit une réponse par son numéro dans le dialogue ouvert. Les réponses cliquables d'un client vanilla l'exécutent. [Dialogues](08-game-modes.md#dialogues)                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2      | Ouvre un dialogue pour les joueurs nommés, avec l'entité nommée comme locuteur, par l'id du dialogue ou le nom de son fichier. Le locuteur doit être dans le même monde et à 8 blocs au plus. [Dialogues](08-game-modes.md#dialogues)                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver team members [side]`                                                        | 0      | Les joueurs de chaque camp, ou ceux du camp nommé, dans la couleur du camp. Un camp sans joueur le dit. Identique à `/rdpl team members`, auquel elle est transmise                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver team join <side> <player>`                                                  | 3      | Place ce joueur dans le camp tout de suite, par la même entrée que prend le `team join` d'un joueur, donc `team_join` se déclenche. Il rejoint immédiatement, même pendant une manche. Refusé pour un camp inconnu ou un camp laissé fermé par un pack                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver team set <player> [side]`                                                   | 3      | Place ce joueur dans le camp tout de suite, par la même entrée que `team join <side> <player>`, donc `team_leave` se déclenche pour le camp quitté et `team_join` pour le nouveau. Sans camp, le joueur va dans le camp le plus petit qui équilibre les équipes. Refusé pour un camp inconnu ou un camp laissé fermé par un pack                                                                                                                                                                                                                                                                                                             |
| `/rdplserver team remove <player>`                                                       | 3      | Retire ce joueur de son camp, donc `team_leave` se déclenche. Le dit quand le joueur n'est dans aucun camp                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver round end`                                                                  | 3      | Termine la manche en cours par la fin normale : les scores sont attribués, les résultats s'affichent et `round_end` se déclenche. Refusé quand aucune manche n'est en cours, ou quand le lobby en contient une                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver round scores`                                                               | 0      | Score de chaque camp pour cette manche, une ligne par camp dans sa couleur, listant chaque objectif de score de la manche. Identique à `/rdpl round scores`, auquel elle est transmise                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver raid list`                                                                  | 3      | Chaque raid en cours, dans toute dimension : son raid, le type de cible, la dimension, la position et la vague                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `/rdplserver raid stop [raid\|player]`                                                   | 3      | Arrête les raids en cours : sans argument, tous ; avec un raid nommé, ceux de ce raid ; avec un joueur nommé, les raids contre ce joueur ou sa base. Un raid arrêté se termine sans victoire ni défaite                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver raid <raid> [joueur ou x y z]`                                              | 3      | Lance le [raid](08-game-modes.md#raids) indiqué sur un joueur, à une position ou, sans l'un ni l'autre, sur vous, sans village. Refusé tant qu'un autre raid est en cours dans `reach`                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver raid <raid> base [joueur]`                                                  | 3      | Lance le [raid](08-game-modes.md#raids) indiqué sur la base d'un joueur ou, sans joueur, sur la vôtre, tel que décrit dans [Raids sur les bases et les joueurs](08-game-modes.md#raids-sur-les-bases-et-les-joueurs). Refusé lorsqu'aucune base ne convient ou qu'un raid est déjà en cours sur la base de ce joueur                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver raid <raid> player <joueur>`                                                | 3      | Lance le [raid](08-game-modes.md#raids) indiqué sur ce joueur, où qu'il se trouve. Refusé tant qu'un raid est en cours sur ce joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver environment [<dimension> <nom>]`                                            | 2      | Fait passer une dimension à l'un de ses [environnements](06-the-world-1.md#environnements), ou lui rend son apparence propre avec `default`. Seule, elle liste chaque dimension qui a des environnements et celui qu'elle utilise                                                                                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver season <dimension> [name]`                                                  | 2      | Affiche la [saison](06-the-world-1.md#saisons) actuelle de la dimension, avec son jour et sa place dans l'année. Avec un nom, déplace l'horloge de la dimension au premier jour de cette saison : une dimension sur `ownDay` ne change que son propre compte de jours, une dimension sur `worldTime` déplace le compte de jours du Surmonde et donc de chaque dimension sur cette horloge, et une dimension sur `totalTime` refuse, car cette heure ne peut pas être réglée. `/rdplserver environment` sans argument termine aussi chaque ligne par la saison et le jour de la dimension. Le changement d'environnement suit dans la seconde |
| `/rdplserver portal list <player>`                                                       | 2      | La porte que le joueur retient pour chaque dimension, et les portes de chaque dimension chargée que le joueur a allumées                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2      | Fait oublier au joueur la porte retenue de cette dimension, ou de chaque dimension sans argument ou avec `all`, pour que le prochain passage en trouve ou en construise une depuis zéro. Le joueur doit être en ligne                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver reset`                                                                      | 3      | Remet la carte dans l'état où la laisse la fin d'une manche : tout le monde est retenu, les entités balayées, les scores effacés, les `resetRuns` exécutés, les joueurs placés à `resetSendsTo` puis libérés, et une manche s'ouvre avec le décompte de départ, comme le décrivent les réglages de réinitialisation sous [Prégénération](07-generating-the-world.md#prégénération). Non transmise depuis `/rdpl`                                                                                                                                                                                                                             |
| `/rdplserver ownership sweep [dimension]`                                                | 3      | Charge chaque chunk sauvegardé, un à chaque tick, pour que la libération ou le retrait des blocs des équipes disparues atteigne aussi les chunks que personne ne visite. Sans dimension, parcourt toutes les dimensions, puis recompte les blocs de chaque propriétaire et oublie les propriétaires disparus qui n'en ont aucun ; avec une dimension, ne parcourt que celle-ci et ne recompte rien. Un redémarrage reprend là où il s'est arrêté                                                                                                                                                                                             |
| `/rdplserver ownership status`                                                           | 3      | Où en est le balayage                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver ownership cancel`                                                           | 3      | Arrête le balayage                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver claim`                                                                      | 0      | Revendique le chunk où vous vous tenez, pour votre équipe ou pour vous-même, selon `claimWho`. Exige `command` dans `methods` ; le niveau est `commandLevel`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver claim <radius>`                                                             | 0      | Revendique chaque chunk libre dans un carré de tant de chunks autour de vous, jusqu'à `commandRadius`. Les chunks pris sont ignorés et comptés dans la réponse, et toute la commande est refusée si le carré dépasserait la limite                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver claim for <équipe ou joueur>`                                               | 2      | Revendique le chunk où vous vous tenez pour une autre équipe ou un autre joueur, en passant outre la limite, `mustTouch`, `minDistance` et `spawnRadius`. Exige `opLevel` en plus du niveau de la commande                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver unclaim`                                                                    | 0      | Libère le chunk où vous vous tenez, s'il est à vous. Les ops peuvent libérer ainsi le chunk d'un autre propriétaire                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver unclaim <radius>`                                                           | 0      | Libère vos chunks dans un carré de tant de chunks autour de vous                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver unclaim all`                                                                | 0      | Libère chaque chunk que votre équipe ou vous détenez                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver claims`                                                                     | 0      | Liste vos revendications par dimension et par chunk, regroupées en séries, avec le nombre et la limite                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `/rdplserver claims <équipe ou joueur>`                                                  | 2      | Liste les revendications d'un autre propriétaire. Exige `opLevel`                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                            |

#### Se rendre quelque part

*commandes serveur*

| Commande                            | Niveau               | Rôle                                                                                                                                                                                                                                                                                           |
| ----------------------------------- | -------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | Vous emmène à la plus proche où personne n'est encore allé, en cherchant sans générer le terrain en chemin                                                                                                                                                                                     |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | Vous emmène plus loin vers la plus proche où l'on ne vous a pas encore conduit durant cette session, qu'elle ait déjà été visitée ou non                                                                                                                                                       |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | Vous emmène à celle d'avant, en revenant en arrière parmi les lieux où cette session vous a envoyé                                                                                                                                                                                             |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | Vous emmène à l'endroit le plus proche de ce biome, désigné par son id comme `minecraft:river`, et vous pose à sa surface ; `next` et `back` fonctionnent comme pour une structure. Un bloc de commande ou la console peut toujours lancer n'importe quel `goto`, quels que soient les niveaux |

#### Jeux

*commandes serveur*

| Commande                                                   | Niveau       | Rôle                                                                                                                                                                        |
| ---------------------------------------------------------- | ------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0            | Lancer une pièce. Face compte pour 1, pile pour 0                                                                                                                           |
| `/rdplserver game die <sides>`                             | 0            | Lancer un dé de 2 à 1000 faces                                                                                                                                              |
| `/rdplserver game die <name>`                              | 0            | Lancer un [dé du pack](08-game-modes.md#dés-et-paquets) selon ses poids                                                                                                     |
| `/rdplserver game dice <roll>`                             | 0            | Lancer jusqu'à 100 dés et les additionner, comme `2d6`, `d20` ou `3d8-2`. Chaque dé est affiché                                                                             |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0            | Lancer deux fois et garder le total le plus haut, ou le plus bas. Sans précision, le lancer est `1d20`                                                                      |
| `/rdplserver game pick player`                             | 0            | Tirer au sort un joueur connecté                                                                                                                                            |
| `/rdplserver game pick team [team]`                        | 0            | Tirer au sort une équipe du tableau des scores, ou un membre connecté de l'équipe nommée                                                                                    |
| `/rdplserver game deck draw <name>`                        | 0            | Piocher une carte dans ce qui reste d'un paquet du pack                                                                                                                     |
| `/rdplserver game deck left <name>`                        | 0            | Combien de cartes il reste au paquet                                                                                                                                        |
| `/rdplserver game deck shuffle <name>`                     | 2            | Remettre toutes les cartes                                                                                                                                                  |
| `/rdplserver game teamroll [roll]`                         | 0            | Chacun dans le camp de l'expéditeur lance et le plus haut gagne, une égalité tirée au sort. Sans équipes, l'expéditeur lance seul                                           |
| `/rdplserver game tiebreak [objective]`                    | 2            | Tirer au sort l'un des camps à égalité en tête d'un objectif : celui nommé, sinon le premier objectif de score avec `tiebreak`, sinon le premier                            |
| `/rdplserver game board list`                              | 0            | Chaque plateau du monde, avec son jeu, sa position et son état                                                                                                              |
| `/rdplserver game board start <game> <board> [x y z]`      | 2            | Installer un plateau là où se tient l'expéditeur, ou à la position donnée, et placer ses pièces                                                                             |
| `/rdplserver game board end <board>`                       | 2            | Retirer un plateau et ses pièces                                                                                                                                            |
| `/rdplserver game board show <board>`                      | 0            | La position en lettres, rangée par rangée, avec qui tient chaque camp, son temps et à qui c'est de jouer                                                                    |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0            | Déplacer une pièce par noms de case, comme `e2 e4`, avec la pièce que devient une promotion                                                                                 |
| `/rdplserver game board resign <board>`                    | 0            | Abandonner la partie                                                                                                                                                        |
| `/rdplserver game board draw <board>`                      | 0            | Proposer la nulle, ou accepter l'offre de l'autre camp                                                                                                                      |
| `/rdplserver game board takeback <board>`                  | 0            | Demander d'annuler le dernier coup, ou accepter la demande de l'autre camp                                                                                                  |
| `/rdplserver game board ai <board> <side> <level>`         | 2            | Faire jouer un camp par l'ordinateur à un niveau de 1 à 4, ou le rendre avec 0                                                                                              |
| `/rdplserver game last [count]`                            | 0            | Les derniers lancers, du plus récent au plus ancien : 10, ou le nombre donné jusqu'à 50                                                                                     |
| `/rdplserver game pass`                                    | 0            | Termine plus tôt le tour du camp de l'expéditeur quand un fichier de score fait jouer à tour de rôle. Depuis un bloc de commande ou la console, termine le tour de qui joue |
| `/rdplserver game <roll> store <objective>`                | comme le jet | Écrit le nombre du jet dans le score propre à l'expéditeur pour cet objectif                                                                                                |
| `/rdplserver game <roll> audience <who>`                   | comme le jet | Change qui est informé du jet, comme indiqué plus bas                                                                                                                       |

Tout lancer peut finir par `store <objective>`, qui écrit son nombre dans le score de l'expéditeur pour cet objectif, et par `audience <qui>`, qui remplace la valeur par défaut du pack : `self`, `team` (le camp de l'expéditeur, ou l'expéditeur seul sans équipes), `all`, `radius <blocs>` (les joueurs du même monde à cette distance) ou `silent`, qui ne fait qu'enregistrer. `/rdpl game` lui est transmis.

### Qui peut utiliser goto

*commandes*

**Ouvrir `goto`.** Chaque partie de `/rdplserver` demande un opérateur, niveau 3, sauf `intro` et `team`, qui sont des commandes propres au joueur et toujours de niveau 0, et `card`, de niveau 2 pour qu'un bloc de commande puisse afficher une carte, et `game`, dont les parties ont [leurs propres niveaux](#qui-peut-utiliser-game). Les trois formes de `goto` sont la seule chose qu'un pack décide : chacune porte un niveau de permission qui lui est propre, qu'un pack ou la configuration peut abaisser, indépendamment des deux autres et du reste de la commande.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gotoLevel": 3,
    "gotoNextLevel": 2,
    "gotoBackLevel": 3,
    "gotoPlaceLevels": ["Crypt=2", "Stronghold=0", "Mansion=4"],
    "locateLevel": 3
  }
}
```

`locateLevel` se trouve dans le même groupe et décide qui peut exécuter le `/locate` vanilla. La valeur par défaut `2` est celle de vanilla : rien ne change tant qu'un pack ne la définit pas. `0` l'ouvre à tous les joueurs, `3` la réserve aux opérateurs et `4` la limite aux opérateurs de niveau 4.

| Réglage           | Ce qu'il régit                       |
| ----------------- | ------------------------------------ |
| `locateLevel`     | Le `/locate` vanilla                 |
| `gotoLevel`       | `goto <structure>`                   |
| `gotoNextLevel`   | `goto <structure> next`              |
| `gotoBackLevel`   | `goto <structure> back`              |
| `gotoPlaceLevels` | Un lieu nommé, dans les trois formes |

La valeur est le niveau de permission dont un émetteur a besoin. `3` (opérateur) est le défaut. `2` l'ouvre aussi aux modérateurs, et `0` à n'importe quel joueur. Un bloc de commande ou la console peut toujours lancer `goto`, quels que soient les niveaux, si bien qu'un pack peut placer un saut sur un bouton ou une plaque de pression sans exposer le reste de `/rdplserver`. Les trois réglages sont indépendants : par exemple, `next` ouvert aux modérateurs pour une visite de villages pendant que `back` reste réservé aux opérateurs.

Comme `intro` est ouverte à tous, n'importe quel joueur accède à `/rdplserver` lui-même ; chaque autre sous-commande vérifie donc d'elle-même la qualité d'opérateur et refuse avec un message. La complétion par tabulation suit : un non-opérateur se voit proposer `intro`, `team` là où un pack met en place un camp, et aussi `goto` dès qu'un niveau le lui permet.

`gotoPlaceLevels` remplace les trois réglages pour des lieux précis, sous forme d'entrées `name=level`, comme dans l'exemple ci-dessus. Le nom est ce que vous taperiez après `goto` : un nom vanilla tel que `Village` ou `Mansion`, ou un nom enregistré avec `locateAs` sur une entrée `imprint`. La correspondance ignore la casse. Un niveau `4` est au-dessus de l'opérateur et ferme ce lieu à tout le monde — le moyen de cacher un lieu tandis que le reste de `goto` est ouvert. Les relais ne sont pas des lieux pour `goto` : le trajet entre relais suit les clés propres au relais, et `gotoPlaceLevels` ne s'y applique pas.

Une entrée fixe un seul niveau pour les trois formes de ce lieu. Un lieu non listé retombe sur les trois réglages ci-dessus, et un nom non enregistré ne correspond jamais.

La complétion par tabulation suit les mêmes règles : après `goto`, un émetteur ne se voit donc proposer que les lieux où il peut réellement être conduit.

Ceux-ci se trouvent dans le groupe `commands`, donc `control.commands` dans la configuration décide si un pack peut seulement les définir, et `off` y maintient tout au niveau opérateur quoi que demande un pack.

### Qui peut utiliser game

*commandes*

Chaque partie de `game` a son propre niveau : 0 pour chaque lancer, et 2 pour `deck shuffle`, `tiebreak`, `board start`, `board end` et `board ai`. `gameLevels` change n'importe lequel d'entre eux, sous forme d'entrées `partie=niveau`, où la partie est ce qui suit `game`.

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "gameLevels": ["coin=0", "deck draw=0", "deck shuffle=3", "tiebreak=4"]
  }
}
```

| Réglage      | Ce qu'il régit                                                                                                                                                                                                     |
| ------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `gameLevels` | Une partie de `game` : `coin`, `die`, `dice`, `advantage`, `disadvantage`, `pick`, `deck draw`, `deck shuffle`, `deck left`, `teamroll`, `tiebreak`, `last`, `pass` ou `board` avec son action, comme `board move` |

L'échelle est celle de `goto`, et `4` ferme une partie à tout le monde. La complétion par tabulation ne propose que les parties qu'un expéditeur peut lancer. `gameLevels` se trouve dans le groupe `commands` avec les réglages de `goto`.

### Commandes de pack

*commandes*

`<namespace>/commands/*.json`

Le nom du fichier est libre, et plusieurs fichiers se cumulent. Un fichier ajoute une commande slash que toute personne autorisée par `permission` peut taper, avec des arguments typés, et lance une fonction quand elle est utilisée. La fonction s'exécute au nom du joueur qui a tapé la commande, avec le niveau de permission 2 pour les commandes qu'elle contient et sans sortie dans le chat, ou au nom du serveur quand la commande vient de la console ou d'un bloc de commande. Les commandes sont ajoutées au démarrage du serveur, puis `/rdplserver reload` ajoute, modifie et retire les commandes : un fichier neuf, modifié ou supprimé n'a donc besoin que d'un rechargement. Une commande dont le fichier a disparu répond `The command /<name> is no longer defined by any pack`.

```json
{
  "name": "giveruby",
  "permission": 2,
  "args": [
    { "name": "who", "type": "player", "optional": true },
    { "name": "count", "type": "int", "optional": true, "default": "1" },
    { "name": "note", "type": "text", "optional": true }
  ],
  "runs": "mypack:giveruby"
}
```

et la fonction `mypack/functions/giveruby.mcfunction` :

```
give $(who) mypack:ruby $(count)
say Gave $(count) ruby to $(who): $(note)
```

| Clé          | Requis                                  | Valeur                      | Défaut            | Rôle                                                                                                                                                                                            |
| ------------ | --------------------------------------- | --------------------------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`       | non                                     | texte                       | le nom du fichier | Le mot tapé après la barre oblique : lettres minuscules, chiffres et tirets bas. Tout autre nom est signalé et le fichier ignoré, de même qu'un nom déjà pris par une autre commande            |
| `runs`       | un parmi `runs`, `script`, `scriptFile` | identifiant de fonction     | aucun             | La fonction à exécuter. Un fichier sans aucun des trois est ignoré et le journal le signale. Une fonction qu'aucun pack ne fournit est signalée à chaque utilisation de la commande             |
| `permission` | non                                     | entier `0` à `4`            | `2`               | Le niveau de permission requis. `0` laisse tous les joueurs l'utiliser, `2` admet aussi les blocs de commande, `3` est un opérateur. Un nombre hors de `0` à `4` est signalé et `2` est utilisé |
| `args`       | non                                     | liste d'objets              | aucun             | Les arguments, dans l'ordre où ils sont tapés. Voir plus bas                                                                                                                                    |
| `requires`   | non                                     | liste d'identifiants de mod | aucun             | Le fichier est ignoré sauf si chacun est chargé. Les entrées `config:` et `file:` fonctionnent comme partout ailleurs                                                                           |
| `script`     | un parmi `runs`, `script`, `scriptFile` | texte                       | aucun             | JavaScript inline à exécuter à la place d'une fonction                                                                                                                                          |
| `scriptFile` | un parmi `runs`, `script`, `scriptFile` | chemin                      | aucun             | Un chemin sous `scripts/` dans le même espace de noms, se terminant par `.js`                                                                                                                   |

Un fichier de commande demande exactement un parmi `runs`, `script` et `scriptFile`. Un fichier qui n'en a aucun est ignoré, de même qu'un fichier qui en a plusieurs, et le journal le signale. Une commande de script reçoit chaque argument sous forme de variable du même nom : un entier pour `int`, un nombre décimal pour `number`, du texte pour les autres, et rien quand l'argument a été omis ou n'est pas un nombre. Aucun argument ne peut s'appeler `rdpl` ou `sender`, car le script reçoit aussi ces deux-là. `sender.reply(text)` répond à celui qui a utilisé la commande, `sender.getName()` donne son nom, `sender.isPlayer()` indique s'il s'agit d'un joueur et `sender.player()` renvoie ce joueur, ou rien. Un script qui échoue, ne compile pas ou dépasse la limite fait répondre la commande `The command /<name> failed; the server log names the script`, et le script n'est pas désactivé.

```json
{
  "name": "greet",
  "permission": 0,
  "args": [{ "name": "who", "type": "player", "optional": true }],
  "scriptFile": "scripts/greet.js"
}
```

```js
sender.reply("Hello " + who);
```

Chaque argument :

| Clé        | Requis | Valeur                                      | Défaut   | Rôle                                                                                                                                                                                                                                                                                                                                                |
| ---------- | ------ | ------------------------------------------- | -------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`     | oui    | texte                                       |          | Le nom qu'utilise la fonction, `$(name)`, en lettres minuscules, chiffres et tirets bas. Un argument sans nom utilisable, ou un second portant le même nom, est signalé et laissé de côté                                                                                                                                                           |
| `type`     | non    | `player`, `int`, `number`, `string`, `text` | `string` | `player` est le nom d'un joueur en ligne, complété par tabulation. `int` est un entier et `number` un nombre quelconque. `string` est un mot. `text` est le reste de la ligne, espaces compris, et ne peut être que le dernier argument, sinon le journal le signale et il devient un `string`. Un type inconnu est signalé et `string` est utilisé |
| `optional` | non    | booléen                                     | `false`  | `true` : le joueur peut l'omettre. Un argument obligatoire placé après un argument facultatif est signalé et rendu facultatif lui aussi                                                                                                                                                                                                             |
| `default`  | non    | texte                                       | vide     | Ce que reçoit la fonction quand un argument facultatif est omis. Un argument `player` omis vaut le joueur qui a tapé la commande, ou un message d'usage erroné pour la console, et ignore `default`                                                                                                                                                 |

Taper trop peu d'arguments, ou trop quand le dernier n'est pas `text`, affiche la ligne d'usage, par exemple `/giveruby [who] [count] [note]`, avec les arguments obligatoires entre chevrons et les facultatifs entre crochets. Une valeur `string` ou `text` qui commence par `@` ou contient l'un de `{ } " \` ou un saut de ligne est refusée avec la ligne d'usage, afin qu'un joueur ne puisse pas glisser un sélecteur ou du texte de commande supplémentaire dans la fonction. Un `number` est transmis écrit en chiffres simples. Avant l'exécution de la fonction, chaque `$(name)` qu'elle contient est remplacé par la valeur de l'argument, ligne par ligne, et une ligne qui commence par `$` perd ce `$`. Un `$(name)` pour lequel la commande n'a pas d'argument reste tel quel, et le journal le signale au chargement des commandes. Une fonction qui n'est plus valide une fois les valeurs insérées est signalée et rien n'est exécuté.

### Gardes de commande

*commandes*

`<namespace>/command_guards/*.json`

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Une garde empêche un joueur d'utiliser une commande, qu'elle vienne du jeu ou d'un autre mod, tant qu'une condition est vraie. Elle est lue au démarrage et de nouveau par `/rdplserver reload`.

```json
{
  "guard": "home",
  "unless": { "advancement": "mypack:first_camp" },
  "message": "Build a camp before you use /home"
}
```

| Clé       | Requis | Valeur               | Défaut                         | Rôle                                                                                                                                                                                                                                                   |
| --------- | ------ | -------------------- | ------------------------------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `guard`   | oui    | nom de commande      |                                | La commande à bloquer, écrite sans la barre oblique, comme `home` ou `tp`. Un alias de la commande compte aussi. Un fichier sans nom est ignoré. `rdpl` et `rdplserver` ne peuvent pas être gardés, et le fichier est ignoré avec une ligne de journal |
| `when`    | non    | objet                | toujours                       | La garde ne bloque la commande que tant que ces conditions sont vraies. Mêmes clés que [Quand](08-game-modes.md#quand) dans une carte                                                                                                                  |
| `unless`  | non    | objet                | aucun                          | La garde laisse passer la commande tant que ces conditions sont vraies, et la bloque sinon. Mêmes clés que `when`                                                                                                                                      |
| `message` | non    | clé de lang ou texte | l'erreur de permission vanilla | Affiché en rouge au joueur bloqué. Un texte sans espace contenant un point est lu comme une clé de lang, sinon il est affiché tel quel                                                                                                                 |

Une commande est bloquée quand `when` est vrai, ou absent, et que `unless` n'est pas vrai, ou est absent. Un fichier qui n'a aucune de ces deux clés bloque la commande pour tout le monde, et le journal le signale. Un `when` ou un `unless` vide est signalé et ignoré. Les gardes ne s'appliquent qu'aux joueurs : la console et les blocs de commande ne sont jamais bloqués, et le journal note chaque blocage avec le fichier, la commande et le joueur. La première garde qui bloque une commande est la seule à parler. Pour `unless`, la condition que le joueur doit remplir pour utiliser la commande ; pour `when`, la condition dans laquelle elle est fermée.

## Bon à savoir

*référence*

- CraftTweaker et GroovyScript s'exécutent après RDPL, leurs changements l'emportent donc toujours.
- Les recettes ne se chargent qu'au démarrage ; les modifier demande donc un redémarrage plutôt qu'un rechargement.
- Les fonctions enregistrées dans le dossier de données propre d'un monde l'emportent toujours sur une fonction d'un pack, tout comme les progrès propres à ce monde.
- Une structure déjà générée reste chargée jusqu'à ce que vous quittiez le monde.
- La casse des noms de fichiers compte. Si la capitalisation de votre fichier ne correspond pas à ce que le jeu a demandé, RDPL le charge quand même mais vous avertit, car sous Linux il ne serait pas trouvé du tout. `warnOnCaseMismatch`, dans la catégorie de configuration `packs`, coupe cet avertissement.
- Placez un `pack.png` dans `rdploader` pour donner une icône au pack. Sans lui, c'est l'icône de RDPL qui s'affiche.
- Le dossier peut être déplacé ou renommé avec l'option `rootDirectory` dans `config/mct_resourcedatapackloader_mixin.cfg`. Un chemin absolu fonctionne aussi, et cela demande un redémarrage.
- Les blockstates qui désignent un modèle vanilla nu héritent aussi des textures de vanilla. Les modèles parents tels que `cube_all` et `cross` prennent leurs textures dans le blockstate et ne posent pas de problème.
- `forge_marker: 1` ne gère pas le multipart ; les blockstates de lianes doivent donc être du multipart vanilla ordinaire, avec les textures intégrées au modèle.
- L'écran de chargement de Forge est dessiné dans des couleurs sombres, avec le logo de ce mod à la place de celui de Forge. `darkSplash` dans la catégorie de configuration `client` rétablit les couleurs propres à Forge ; les couleurs réglées à la main dans `config/splash.properties` ne sont touchées dans aucun cas, et cela demande un redémarrage.

## Quand quelque chose ne fonctionne pas

*référence*

**Consultez d'abord `logs/rdpl.log`.** Tout ce que fait RDPL y est écrit plutôt que dans le journal principal. Les progrès, tables de butin, recettes, fonctions, structures et chaque élément de contenu y sont journalisés avec le pack d'où ils viennent, et tout ce qui est mal formé l'est avec la raison.

**Les erreurs sont signalées aux opérateurs.** Lorsqu'un pack provoque une erreur au chargement ou à l'exécution (un fichier qui ne s'analyse pas, un script qui échoue, une recette ou une table de butin mal formée), chaque opérateur connecté (niveau de permission 2 ou plus) reçoit une seule ligne dans le chat : « <pack> a rencontré des erreurs, consultez rdpl.log pour plus d'informations ». Un opérateur hors ligne la reçoit à sa prochaine connexion. Chaque pack n'est signalé qu'une fois par rechargement, et la même ligne est écrite dans `logs/latest.log` peu après le démarrage du serveur. La ligne indique le pack à examiner ; `rdpl.log` indique ce qui ne va pas.

**Les textures et autres ressources sont un cas à part.** Elles sont demandées bien trop souvent pour être journalisées une à une ; `/rdpl unused` liste donc les fichiers de vos packs que rien n'a demandés. Lancez-la une fois le jeu entièrement chargé. Un fichier au bon chemin est toujours demandé, donc tout ce qui est listé est le plus souvent une faute de frappe, mais gardez à l'esprit que certains fichiers ne se chargent qu'au moment du besoin, comme les langues autres que celle dans laquelle vous jouez.

**Un zip sans dossier `assets` à l'intérieur est ignoré,** tout comme n'importe quel dossier dans `rdploader`, et le journal le signale.

**`/rdpl which minecraft:textures/blocks/stone.png`** vous dit exactement quel pack fournit un fichier et ce qu'il masque.

**Pour voir ce que fournit chaque pack,** mettez `logContents` à `true` dans la catégorie de configuration `packs`. Le journal nomme alors chaque pack trouvé et le nombre de fichiers de chaque type qu'il fournit. Sa valeur par défaut est `false`.

**Une demande de fichier dont le nom contient `#`** signale en général une variable de texture d'un modèle que rien n'a renseignée. `traceUnresolvedVariables`, dans la même catégorie, journalise une trace d'appels la première fois qu'un tel fichier est demandé, en nommant ce qui l'a demandé. Sa valeur par défaut est `false`.

**Si vous soupçonnez les accélérations de la génération,** `disableOptimizations`, dans la catégorie de configuration `worldgen`, désactive toutes les optimisations de prégénération et de génération, ce qui permet de voir si l'une d'elles est en cause. Sa valeur par défaut est `false`, et un redémarrage est nécessaire.

## Bonus : ajustements vanilla

*référence*

Petits changements dans le comportement de vanilla, chacun activé dans la catégorie de configuration `tweaks`.

| Option                 | Défaut  | Rôle                                                                                                                                                   |
| ---------------------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `promptLeafDecay`      | `true`  | `true` : les feuilles qui perdent leur arbre disparaissent en moins d'une seconde. `false` : elles attendent les ticks aléatoires                      |
| `lenientPaths`         | `true`  | `true` : des chemins d'herbe peuvent être faits sous un bloc et restent en place quand on en pose un au-dessus. `false` : la règle vanilla s'applique  |
| `unbreakableSpawners`  | `false` | `true` : les générateurs de monstres ne peuvent être ni minés ni détruits par une explosion. `false` : ils se minent et se détruisent comme d'habitude |
| `modernChestPlacement` | `true`  | `true` : les coffres s'associent comme à partir de la 1.13. `false` : ils gardent la pose de la 1.12.2                                                 |

D'autres se trouvent dans la catégorie `content` plutôt que `tweaks` :

| Option                       | Défaut | Rôle                                                                                                                                                                       |
| ---------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`    | Hauteur qu'atteint le cactus vanilla                                                                                                                                       |
| `caneMaxHeight`              | `3`    | Hauteur qu'atteint la canne à sucre vanilla                                                                                                                                |
| `fluidRules`                 | `true` | `true` : lit `fluid_rules/*.json`, qui attachent des réactions à l'eau et à la lave vanilla. `false` : ces fichiers ne sont pas lus                                        |
| `fluidReactionsPerChunk`     | `16`   | Points de réaction qu'un chunk peut dépenser par tick. Un changement de bloc coûte 1, une fonction 4 et une explosion 16                                                   |
| `fluidReactionsPerDimension` | `256`  | Points de réaction qu'une dimension peut dépenser par tick, sur tous ses chunks                                                                                            |
| `fluidWatched`               | `4096` | Nombre maximal de contacts de fluide sous surveillance par dimension, pour les réactions retenues par le budget ou revérifiées à intervalle                                |
| `shovelPaths`                | `true` | `true` : une pelle transforme les blocs marqués `behavesAs` path en chemin, et s'accroupir en rétablit un. `false` : une pelle ne fait pas de chemin à partir de ces blocs |
| `shovelPathBecomes`          | vide   | En quoi une pelle transforme ces blocs, sous forme de nom de bloc. Vide utilise le chemin en herbe                                                                         |
| `shovelPathReverts`          | vide   | En quoi s'accroupir avec une pelle ramène un chemin, sous forme de nom de bloc. Vide utilise la terre                                                                      |
| `hoeTilling`                 | `true` | `true` : une houe laboure les blocs marqués `behavesAs` till. `false` : une houe ne laboure pas ces blocs                                                                  |
| `hoeTillsInto`               | vide   | En quoi une houe transforme ces blocs, sous forme de nom de bloc. Vide utilise la terre labourée                                                                           |

Deux autres se trouvent dans d'autres catégories :

| Option                  | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                           |
| ----------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `hideRecipeBookButton`  | `false` | Dans la catégorie `client`. `true` : retire le bouton du livre de recettes des écrans d'inventaire et d'établi, et garde le panneau du livre de recettes fermé, même s'il était resté ouvert. `false` : le bouton reste                                                                                                                                        |
| `loadingScreenPercent`  | `true`  | Dans la catégorie `client`. `true` : ajoute le pourcentage de la zone d'apparition à l'écran de chargement du monde, pour qu'un premier chargement lent affiche une progression au lieu d'un « Building terrain » figé. `false` : aucun pourcentage n'est affiché                                                                                              |
| `fixTinkersModelErrors` | `false` | Dans la catégorie `compat`. `true` : fait taire les erreurs « Could not load material model » et « Could not load multimodel » que Tinkers' Construct et Construct's Armory consignent pour chaque outil, pièce et élément d'armure. Le modèle utilisé ne change pas, et un redémarrage est nécessaire. `false` : les erreurs sont consignées comme d'habitude |

**Ceux-ci s'effacent devant Universal Tweaks**, qui modifie les mêmes blocs vanilla. Voir [Universal Tweaks](10-other-mods.md#universal-tweaks) pour savoir exactement quand.

**Rien de cela n'atteint un pack.** Ces options ne changent que le cactus, la canne, les feuilles et les chemins propres à Minecraft. Un bloc que votre pack définit avec `"type": "cane"` porte sa propre section `growth` et pousse à la hauteur que vous avez indiquée, quoi qu'il y ait d'autre d'installé. `lenientPaths` lève aussi la même restriction pour les blocs de pack utilisant `behavesAs`, ce qu'Universal Tweaks ne touche pas ; cette moitié reste donc active dans les deux cas.

### Générateurs incassables

*bonus : ajustements vanilla*

`unbreakableSpawners` donne au bloc générateur de monstres les valeurs de la bedrock, une dureté incassable et une résistance aux explosions à laquelle rien ne survit. Un joueur ne peut en miner aucun, quelle que soit la qualité de la pioche, et ni les creepers, ni la TNT, ni une entité de pack qui `explodes` n'en détruiront. Le mode Créatif les retire toujours, exactement comme il retire toujours la bedrock, afin qu'un auteur de pack ne soit jamais bloqué hors de sa propre construction. Cela demande un redémarrage, puisque les valeurs ne sont fixées qu'une fois, à la fin du chargement du jeu.

**C'est le bloc, pas le générateur.** Il n'existe aucun interrupteur par générateur. L'option modifie `minecraft:mob_spawner` lui-même, donc elle atteint d'un coup tous les générateurs du monde : les quatre structures vanilla qui en placent un, ceux que place un mod, et ceux que placent vos propres packs.

Ce dernier cas est la réponse pour une structure personnalisée. Un générateur dans l'un de vos modèles `.nbt`, placé par une entrée `imprint`, est un bloc générateur de monstres ordinaire portant sa propre tile entity, donc il est couvert dès que l'option vaut `true`. Construisez la structure avec un générateur dedans de la manière habituelle, définissez ce qu'il fait apparaître dans les données de tile entity du modèle, mettez `unbreakableSpawners` à `true`, et celui de votre donjon est aussi incassable que ceux de vanilla. Rien ne va dans le pack pour cela, et il n'y a aucun moyen de ne protéger que les vôtres en laissant cassables ceux du reste du monde.

### Placement des coffres

*bonus : ajustements vanilla*

`modernChestPlacement` place les coffres et les coffres piégés comme le font la 1.13 et les versions suivantes.

- Un coffre rejoint un coffre simple directement à sa gauche ou à sa droite, et seulement si les deux sont orientés dans le même sens. Un coffre placé devant ou derrière un autre ne le rejoint jamais.
- S'accroupir garde le nouveau coffre simple, sauf si l'on clique sur le côté d'un coffre simple : il rejoint alors ce coffre et se tourne dans le même sens.
- Un coffre peut se tenir à côté d'un coffre double, où il reste simple, ce qui permet une rangée de coffres le long d'un mur.

Chaque coffre se souvient de son partenaire, si bien que ce qui a été placé reste associé ou simple après un rechargement, qu'un entonnoir ou un tuyau ne remplit que le coffre qu'il touche, et que casser une moitié laisse l'autre simple. Les coffres placés avant que l'option soit à `true`, ou par la worldgen et les structures, s'associent comme la 1.12 l'a toujours fait. Un client sans RDPL dessine toujours deux coffres simples qui se touchent comme un seul coffre double, mais les ouvre séparément.

## Bonus : correctif des conflits de plugins JEI

*référence*

Certains mods interrogent le registre de recettes de JEI avant que les mods qui le fournissent aient fini de s'initialiser, ce qui inonde les journaux de centaines d'erreurs inoffensives mais bruyantes et peut casser silencieusement l'intégration JEI d'un mod. RDPL le détecte automatiquement et corrige l'ordre des notifications. Il fonctionne avec Just Enough Items et avec Had Enough Items. Si aucun des deux n'est installé, il ne se passe rien.

## Bonus : moins d'erreurs au démarrage

*référence*

- Les recettes qui référencent un objet qu'aucun mod n'a réellement enregistré, généralement du contenu désactivé dans la configuration d'un mod, sont ignorées au lieu de provoquer une erreur d'analyse. Le nombre est consigné une seule fois. (`skipMissingItems`)
- Les progrès qui récompensent une recette qu'un script a depuis supprimée se chargent quand même, au lieu d'échouer. Ils ne débloquent simplement jamais cette recette, et l'ensemble est résumé en une ligne. (`tolerateMissingInAdvancements`)

[Sommaire](../../HOWTO.md#français) · [← Précédent](10-other-mods.md)
