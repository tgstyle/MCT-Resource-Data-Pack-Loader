[Sommaire](../../HOWTO.md#français) · [← Précédent](10-other-mods.md)

# Référence

## Listes de valeurs

*référence*

### Noms acceptés

*listes de valeurs*

Ce sont les noms que l'analyseur accepte partout où les tableaux ci-dessus disent « l'un des matériaux », et ainsi de suite. Tout ce qui n'est pas reconnu est journalisé et remplacé par la valeur par défaut.

**Matériaux de bloc.** `air`, `grass`, `ground`, `wood`, `rock`, `iron`, `anvil`, `water`, `lava`, `leaves`, `plants`, `vine`, `sponge`, `cloth`, `fire`, `sand`, `circuits`, `carpet`, `glass`, `redstone_light`, `tnt`, `coral`, `ice`, `packed_ice`, `snow`, `crafted_snow`, `cactus`, `clay`, `gourd`, `dragon_egg`, `portal`, `cake`, `web`, `piston`, `barrier`, `structure_void`. Le jeu lui-même n'a plus de matériaux ; chaque nom fait ce que faisait ce matériau en 1.12.2 : il définit la couleur de carte, si le bloc exige un outil pour lâcher quoi que ce soit, comment les pistons le traitent, si la lave l'enflamme, si un liquide qui coule l'emporte et si un bloc posé le remplace.

**Types de son.** `wood`, `ground`, `plant`, `stone`, `metal`, `glass`, `cloth`, `sand`, `snow`, `ladder`, `anvil`, `slime`.

**Couleurs de carte.** `air`, `grass`, `sand`, `cloth`, `tnt`, `ice`, `iron`, `foliage`, `snow`, `clay`, `dirt`, `stone`, `water`, `wood`, `quartz`, `adobe`, `magenta`, `light_blue`, `yellow`, `lime`, `pink`, `gray`, `silver`, `cyan`, `purple`, `blue`, `brown`, `green`, `red`, `black`, `gold`, `diamond`, `lapis`, `emerald`, `obsidian`, `netherrack`.

**Couches de rendu.** `solid`, `cutout`, `cutout_mipped`, `translucent`. Laissé vide, le bloc en choisit une adaptée à son type.

**Raretés.** `common`, `uncommon`, `rare`, `epic`.

**Particules de torche.** `none`, `flame`, `colored`. `colored` utilise `particleColor`.

**Classes d'outils.** `pickaxe`, `axe`, `shovel`, `hoe`, `sword`.

**Emplacements d'armure.** `head` ou `helmet`, `chest` ou `chestplate`, `legs` ou `leggings`, `feet` ou `boots`.

**Teintes.** `biome`, `none`, ou une couleur hexadécimale à six chiffres. Les couleurs, partout dans une définition, sont en hexadécimal, avec ou sans `#` initial.

**Sélecteurs d'objets.** Partout où une liste accepte des noms d'objets (un fichier de désactivation ou de verrouillage, les `inputs` d'un fichier de recette, une liste d'infobulle), `"@tab:<id>"` désigne tous les objets de l'onglet créatif portant cet identifiant, par exemple `"@tab:building_blocks"` ou `"@tab:minecraft:tools_and_utilities"`. Sans espace de noms, c'est `minecraft`. Un onglet inconnu journalise une seule erreur qui nomme le sélecteur et les onglets connus, et ne sélectionne rien.

**Comportements** pour `behavesAs`. `till`, `path`, `bush`, `animals`.

**Types de plantes** pour `plantTypes`. `plains`, `desert`, `beach`, `cave`, `water`, `nether`, `crop`. 1.20.1 uniquement ; la 1.21.1 lit la clé et l'ignore.

**Types de biome**, les mots qui représentent un tag de biome partout où un tableau dit « liste de types de biome », dans `biomeTypes`, les `types` d'un biome, les `roles` d'un modèle et une section `biomes` : `ocean`, `deepocean`, `beach`, `river`, `mountain`, `mesa`, `hills`, `coniferous`, `jungle`, `forest`, `savanna`, `overworld`, `nether`, `end`, `hot`, `cold`, `sparse`, `dense`, `wet`, `dry`, `spooky`, `dead`, `lush`, `mushroom`, `magical`, `rare`, `plateau`, `modified`, `water`, `desert`, `plains`, `swamp`, `sandy`, `snowy`, `wasteland`, `void`. Les mots vanilla correspondent aux tags `minecraft:is_*` et les autres aux tags de convention, `forge:is_*` en 1.20.1 et `c:is_*` en 1.21.1. Un tag écrit en toutes lettres, `minecraft:is_forest` ou `#minecraft:is_forest`, est pris tel quel. La casse n'a pas d'importance, donc le `FOREST` de la 1.12.2 se lit toujours.

**Rôles** pour les `roles` d'un modèle de monde. N'importe quel mot de type de biome ci-dessus : chacun nomme un biome qui remplit les biomes portant ce tag une fois que le blocage les a retirés, de sorte que `"ocean": "mypack:ruby_ocean"` place l'océan de rubis partout où un océan a été bloqué.

**Structures** pour les `structures` d'un modèle de monde et pour les propres listes du groupe `structures` : les noms de la 1.12.2 `villages`, `mineshafts`, `strongholds`, `temples`, `monuments`, `mansions`, `netherbridges` et `endcities`, ou n'importe quel ensemble de structures fourni par le jeu ou un mod, comme `pillager_outposts`, `ancient_cities`, `trail_ruins`, `shipwrecks`, `ocean_ruins`, `ruined_portals`, `nether_fossils`, `buried_treasures`, `desert_pyramids`, `jungle_temples`, `igloos`, `swamp_huts`, `woodland_mansions`, `ocean_monuments`, `nether_complexes`, `end_cities`. Un nom de la 1.12.2 est lu comme les ensembles qu'il désignait, donc `temples` regroupe les pyramides, les temples de la jungle, les igloos et les huttes de sorcière. Les noms de peuplement de la 1.12.2 sont lus eux aussi, comme les parties du monde de cette version qu'ils désignent : `caves` les creuseurs de grottes (les grottes de bruit sont `noiseCaves`), `ravines` les canyons, `dungeons` les salles de monstres, `lavalakes` les lacs de lave, `netherlava` les sources de lave à ciel ouvert du Nether, `fire` les nappes de feu du Nether, `glowstone` sa pierre lumineuse, `ice` la couche supérieure gelée et `animals` les animaux placés à la création d'un chunk. `waterlakes` est accepté et ne fait rien, puisque cette version n'a pas de lacs d'eau.

**Types de créatures** pour les apparitions et taux de biome. `creature`, `monster`, `ambient`, `water`. L'apparition d'une variante d'entité accepte aussi, par leur nom, les autres listes de cette version, comme `water_ambient` ou `underground_water_creature`.

**Types de minerai** pour `oreTypes`. `COAL`, `IRON`, `COPPER`, `GOLD`, `REDSTONE`, `DIAMOND`, `LAPIS`, `EMERALD`, `QUARTZ`, `DIRT`, `GRAVEL`, `DIORITE`, `GRANITE`, `ANDESITE`, `TUFF`, `CLAY`, `SILVERFISH`, `CUSTOM` pour tout autre minerai.

**Types de dégâts** pour les `immuneTo` d'une variante d'entité, quelle que soit la casse et avec ou sans tirets bas. Les noms de la 1.12.2, chacun couvrant ce qu'il couvrait alors : `inFire` (un feu de camp aussi), `onFire` (une boule de feu que personne n'a tirée aussi), `lava`, `hotFloor`, `inWall` (la bordure du monde aussi), `cramming`, `drown`, `starve`, `cactus`, `fall`, `flyIntoWall`, `outOfWorld` (`/kill` aussi), `generic`, `magic`, `indirectMagic`, `wither`, `anvil`, `fallingBlock`, `dragonBreath`, `fireworks`, `lightningBolt`, `thorns`, `arrow`, `fireball`, `thrown`, `mob` pour le coup d'une créature, le crachat d'un lama, le projectile d'un shulker ou le crâne d'un wither, `player` pour le coup d'un joueur, `explosion` pour une explosion que personne n'a déclenchée, comme celle d'un lit, et `explosion.player` pour une explosion qu'une créature ou un joueur a déclenchée, un creeper ou du TNT allumé. Les dégâts propres à cette version ont eux aussi des noms : `fire` pour l'un ou l'autre type de brûlure, `lightning`, `void`, `freeze`, `dryOut` et `sweetBerry`. Tout le reste est lu comme un id de type de dégâts, `minecraft:sonic_boom` ou un id propre à un mod.

**Noms de sons** pour les `sounds` d'une variante d'entité, le `openSound` d'un coffre verrouillé et le `sound` d'un portail : tout événement sonore enregistré, celui du jeu, d'un mod ou d'un son qu'un pack ajoute via `sounds`. Un nom de la 1.12.2 est lu comme le nom que porte désormais ce son, donc `entity.endermen.scream` joue `entity.enderman.scream`, `block.cloth.step` joue `block.wool.step`, `entity.small_slime.squish` joue `entity.slime.squish_small` et `record.cat` joue `music_disc.cat`. Les quatre imitations de perroquet que cette version a abandonnées, celles de l'enderman, de l'ours polaire, du loup et du cochon zombie, ne jouent rien.

### Entrées de liste de biomes

*listes de valeurs*

Chaque entrée de `biomeNames`, `biomeWhitelist` et `flatBedrockBiomes` est un nom simple ou l'un de ces objets.

```json
["minecraft:badlands", "#minecraft:is_ocean", {"regex": ".*ocean.*"}, {"and": [{"regex": ".*ocean.*"}, {"or": ["#minecraft:is_deep_ocean", "minecraft:cold_ocean"]}]}]
```

| Forme                  | Correspond à                                                                                    |
| ---------------------- | ----------------------------------------------------------------------------------------------- |
| `"name"`               | Un nom courant ou un nom de registre complet                                                    |
| `"#tag"`               | Les biomes d'un tag de biome, comme `#minecraft:is_ocean`, ou un mot de type de biome, `#ocean` |
| `{"regex": "<motif>"}` | Les biomes dont le nom de registre complet, comme `minecraft:ocean`, correspond à tout le motif |
| `{"and": [<entrées>]}` | Les biomes qui correspondent à toutes les entrées contenues                                     |
| `{"or": [<entrées>]}`  | Les biomes qui correspondent à au moins une entrée contenue                                     |

## Clés de touche, de HUD et d'événement client

*référence*

Les clés des cinq fichiers de pack qui s'exécutent sur le client. Chaque section a ses propres règles, dans [Fichiers de touches](09-control-1.md#fichiers-de-touches), [Fichiers de noms de mods](09-control-1.md#fichiers-de-noms-de-mods), [Fichiers de HUD](09-control-1.md#fichiers-de-hud), [Événements client](09-control-1.md#événements-client) et [Fichiers de visualisation](10-other-mods.md#fichiers-de-visualisation).

### Clés de touche

```json
{ "key": "key.keyboard.g", "name": "Open the guild board", "category": "My Pack", "runs": "mypack:board/open", "cooldown": 20, "command": "board" }
```

| Clé        | Requis | Valeur            | Défaut | Rôle                                                                                                                                                                                                                                      |
| ---------- | ------ | ----------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires` | non    | liste de chaînes  | aucun  | Mods, espaces de noms ou options `config:` qui doivent être présents                                                                                                                                                                      |
| `key`      | oui    | nom de touche     | aucun  | La touche pressée, comme `key.keyboard.g` ou `key.mouse.left`                                                                                                                                                                             |
| `name`     | oui    | texte             | aucun  | L'étiquette dans l'écran des commandes ; une clé de langue est traduite                                                                                                                                                                   |
| `category` | non    | texte             | `RDPL` | Le groupe de l'écran des commandes                                                                                                                                                                                                        |
| `runs`     | non    | texte             | aucun  | Démarré pour le joueur à chaque appui                                                                                                                                                                                                     |
| `cooldown` | non    | entier, ticks     | `0`    | Le délai minimal entre deux appuis                                                                                                                                                                                                        |
| `command`  | non    | nom en minuscules | aucun  | Une commande de pack pour la même action ; demande un `runs` qui est une fonction. Elle apparaît après `/reload` ou un redémarrage                                                                                                        |
| `when`     | non    | objet             | aucun  | Conditions que le client peut tester ; tant qu'elles ne sont pas remplies, un appui n'envoie rien. Une clé que seul le serveur peut tester fait ignorer tout le fichier. Les mêmes clés que le [When](08-game-modes.md#quand) d'une carte |

Un rechargement applique une touche ou une catégorie modifiée, et garde une touche que le joueur a réassignée. Une touche nouvelle ou renommée demande un redémarrage. Une touche supprimée ou renommée reste dans l'écran des contrôles jusqu'au redémarrage du jeu et ne fait rien ; le journal le signale une fois.

### Clés de nom de mod

```json
{ "mod": "immersiveengineering", "name": "Immersive Engineering (Pack Edition)", "description": "Tuned for this pack." }
```

| Clé           | Requis        | Valeur             | Défaut | Rôle                                                                               |
| ------------- | ------------- | ------------------ | ------ | ---------------------------------------------------------------------------------- |
| `requires`    | non           | liste de chaînes   | aucun  | Mods, espaces de noms ou options `config:` qui doivent être présents               |
| `mod`         | oui           | identifiant de mod | aucun  | Le mod chargé à renommer ; un mod non chargé est ignoré                            |
| `name`        | l'un des deux | texte              | aucun  | Le nouveau nom dans la liste des mods et dans la ligne d'infobulle de JEI et HWYLA |
| `description` | l'un des deux | texte              | aucun  | La nouvelle description dans la liste des mods                                     |

### Clés du HUD

```json
{ "anchor": "top_right", "offset": [-8, 8], "show": { "synced": "mana", "above": 0 }, "parts": [ { "type": "text", "text": "{mana} / {mana_max}" } ] }
```

| Où        | Clé                                   | Valeur                                                                                             | Défaut               | Rôle                                                                                                                                 |
| --------- | ------------------------------------- | -------------------------------------------------------------------------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------ |
| fichier   | `requires`                            | liste de chaînes                                                                                   | aucun                | Mods, espaces de noms ou options `config:` qui doivent être présents                                                                 |
| fichier   | `anchor`                              | `top_left`, `top`, `top_right`, `left`, `center`, `right`, `bottom_left`, `bottom`, `bottom_right` | `top_left`           | Où se place la rangée                                                                                                                |
| fichier   | `offset`                              | `[x, y]`                                                                                           | `[0, 0]`             | Déplace la rangée depuis son ancrage, en pixels                                                                                      |
| fichier   | `show`                                | objet                                                                                              | toujours             | Quand la rangée s'affiche                                                                                                            |
| fichier   | `parts`                               | liste                                                                                              | aucun                | Les parties, dessinées de gauche à droite                                                                                            |
| affichage | `synced`                              | nom de valeur synchronisée                                                                         | aucun                | La valeur synchronisée que testent les clés ci-dessous                                                                               |
| affichage | `is`, `isNot`                         | texte, nombre ou vrai/faux                                                                         | aucun                | Égal à, ou différent de                                                                                                              |
| affichage | `atLeast`, `atMost`, `above`, `below` | nombre                                                                                             | aucun                | Bornes numériques ; `above` et `below` sont strictes                                                                                 |
| affichage | `set`                                 | booléen                                                                                            | `true`               | `false` n'affiche que tant que la valeur n'est pas définie                                                                           |
| affichage | `data`                                | une vérification, ou une liste                                                                     | aucun                | Vérifications comme dans les données synchronisées                                                                                   |
| affichage | `stage`, `notStage`                   | nom d'étape, ou liste                                                                              | aucun                | Affichée avec, ou sans, ces étapes                                                                                                   |
| affichage | `holds`                               | id d'objet, tag `#` ou `*`                                                                         | aucun                | Affichée tant qu'une main tient un objet correspondant                                                                               |
| affichage | `screen`                              | `none`, `any`, ou un nom de classe d'écran                                                         | tous                 | Quel écran peut être ouvert                                                                                                          |
| show      | `when`                                | objet                                                                                              | aucun                | Les clés [When](08-game-modes.md#quand) d'une carte que le client peut tester ; une clé réservée au serveur est consignée et ignorée |
| partie    | `type`                                | `text`, `icon`, `bar`, `item`, `rectangle`, `gradient`, `line`, `script`                           | aucun                | La partie à dessiner                                                                                                                 |
| partie    | `script`, `scriptFile`                | JavaScript, ou un chemin sous `scripts/`                                                           | aucun                | Ce que lance une partie `script`, voir [Scripts du HUD](09-control-1.md#scripts-hud)                                                 |
| partie    | `text`                                | texte avec `{name}`                                                                                | vide                 | Texte d'une partie texte                                                                                                             |
| partie    | `texture`                             | `namespace:path`                                                                                   | aucun                | Image d'une icône, ou d'un rectangle                                                                                                 |
| partie    | `item`                                | id d'objet                                                                                         | aucun                | Objet d'une partie objet                                                                                                             |
| partie    | `value`, `max`                        | nombre ou `{name}`                                                                                 | `0`, `100`           | Remplissage de la barre, par rapport à `max`                                                                                         |
| partie    | `color`                               | couleur hexadécimale                                                                               | `#FFFFFF`            | Couleur de la barre, du rectangle ou de la ligne                                                                                     |
| partie    | `back`                                | couleur hexadécimale                                                                               | `#000000`            | Fond d'une barre                                                                                                                     |
| partie    | `from`, `to`                          | couleurs hexadécimales pour un dégradé                                                             | `#FFFFFF`, `#000000` | Début et fin du dégradé                                                                                                              |
| partie    | `to`                                  | `[x, y]` pour une ligne                                                                            | aucun                | Point d'arrivée d'une ligne, relatif à la partie                                                                                     |
| partie    | `direction`                           | `vertical` ou `horizontal`                                                                         | `vertical`           | Sens du dégradé                                                                                                                      |
| partie    | `width`, `height`                     | pixels entiers                                                                                     | selon le type        | Taille de la partie                                                                                                                  |
| partie    | `x`, `y`, `alpha`                     | pixels entiers ; 0 à 1                                                                             | `0`, `1`             | Décalage et transparence                                                                                                             |

Une partie lit ces noms intégrés comme des valeurs synchronisées : `screen_width`, `screen_height`, `mouse_x`, `mouse_y`, `weight` (ce que vous portez), `weight_max`, `season` (texte), `day` et `hunger`. Une valeur synchronisée du même nom ne passe jamais, et les vérifications `synced` et `data` de `show` ne voient pas les noms intégrés.

### Clés d'événement client

```json
{ "event": "block_highlight", "filter": { "dimension": "0" }, "color": "#3366FF", "alpha": 0.5, "sound": "minecraft:block.note_block.pling" }
```

| Clé          | Requis                        | Valeur                                                                                                                                                 | Défaut    | Rôle                                                                 |
| ------------ | ----------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------ | --------- | -------------------------------------------------------------------- |
| `requires`   | non                           | liste de chaînes                                                                                                                                       | aucun     | Mods, espaces de noms ou options `config:` qui doivent être présents |
| `event`      | oui                           | `client_start`, `client_login`, `client_logout`, `client_tick`, `debug_text`, `block_highlight`, `tooltip`, `screen_open`, `key_press`, `client_event` | aucun     | Le type                                                              |
| `every`      | non                           | entier de ticks, au moins 1                                                                                                                            | `20`      | Seulement pour `client_tick`                                         |
| `filter`     | non                           | `dimension` ; aussi `item` pour `tooltip`, `block` et `item` pour `block_highlight`                                                                    | tous      | Quels événements comptent                                            |
| `when`       | non                           | objet                                                                                                                                                  | aucun     | Conditions que le client peut tester ; les autres refusent l'entrée  |
| `show`       | non                           | liste d'identifiants de fichiers HUD                                                                                                                   | aucun     | Éléments du HUD à afficher                                           |
| `hide`       | non                           | liste d'identifiants de fichiers HUD                                                                                                                   | aucun     | Éléments du HUD à masquer                                            |
| `sound`      | non                           | id d'événement sonore                                                                                                                                  | aucun     | Son à jouer, dans la catégorie UI, sans position                     |
| `volume`     | non                           | nombre                                                                                                                                                 | `1.0`     | Volume du son                                                        |
| `pitch`      | non                           | nombre                                                                                                                                                 | `1.0`     | Hauteur du son                                                       |
| `line`       | obligatoire pour `debug_text` | texte avec `{name}`                                                                                                                                    | aucun     | Ligne F3 ajoutée                                                     |
| `side`       | non                           | `left` ou `right`                                                                                                                                      | `left`    | Colonne F3 de la ligne                                               |
| `color`      | non                           | couleur hexadécimale                                                                                                                                   | `#000000` | Couleur de la boîte pour `block_highlight`                           |
| `alpha`      | non                           | 0 à 1                                                                                                                                                  | `0.4`     | Transparence de la boîte pour `block_highlight`                      |
| `script`     | non                           | texte                                                                                                                                                  | aucun     | JavaScript en ligne, pas avec `scriptFile`                           |
| `scriptFile` | non                           | chemin sous `scripts/`, se terminant par `.js`                                                                                                         | aucun     | Fichier de script du même espace de noms                             |
| `key`        | `key_press` obligatoire       | id de touche                                                                                                                                           | aucun     | Touche écoutée par l'entrée                                          |
| `class`      | `client_event` obligatoire    | nom complet de la classe d'événement                                                                                                                   | aucun     | Classe d'événement à écouter                                         |
| `bus`        | non                           | `forge`                                                                                                                                                | `forge`   | Bus de la classe, `client_event` seulement. Seul `forge` est accepté |
| `subclasses` | non                           | booléen                                                                                                                                                | `false`   | Exécute aussi pour les classes qui héritent de `class`               |
| `priority`   | non                           | `highest`, `high`, `normal`, `low`, `lowest`                                                                                                           | `low`     | Place de l'écouteur sur le bus, `client_event` seulement             |

Les clés `when` que le client ne peut pas lire refusent l'entrée d'événement client : `structures`, `caveRegions`, `gate`, `portway`, `network`, `via`, et les clés de score et de chance. Un `when` avec un `script` est aussi refusé. `hud_draw` est une partie de type `script` d'un fichier HUD, et non un type ici, et `screen_close` est refusé au chargement. Scripts : [Événements client](09-control-1.md#événements-client).

### Clés de visualisation

```json
{ "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ], "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"], "anyCategory": false }, "add_items": ["minecraft:diamond_sword{tier:2}"], "subtypes": { "minecraft:diamond_sword": ["tier"] } }
```

| Clé              | Requis | Valeur                                                                       | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                               |
| ---------------- | ------ | ---------------------------------------------------------------------------- | ------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`       | non    | liste de chaînes                                                             | aucun   | Mods, espaces de noms ou options `config:` qui doivent être présents                                                                                                                                                                                                                                                               |
| `info`           | non    | liste d'objets avec `items` et `text`                                        | aucun   | Une page de description dans JEI pour les objets listés ; `text` est une clé de langue. `*` n'est pas accepté dans `items`                                                                                                                                                                                                         |
| `hide_recipes`   | non    | sélecteur de recette, plus `types` en ids de catégories JEI et `anyCategory` | aucun   | Cache les recettes de fabrication choisies par le sélecteur, et chaque catégorie de `types`. `anyCategory` : `true` applique `inputs` et `outputs` aux recettes de chaque catégorie JEI, en ne jugeant que les piles d'objets ; `names`, `regex`, `namespaces` et `groups` ne choisissent toujours que des recettes de fabrication |
| `anyCategory`    | non    | `true` ou `false`, dans `hide_recipes`                                       | `false` | Voir `hide_recipes`                                                                                                                                                                                                                                                                                                                |
| `add_items`      | non    | liste d'ids d'objets, `{nbt}` permis                                         | aucun   | Piles d'objets ajoutées à la liste d'objets JEI ; une pile qui ne diffère que par son NBT a besoin de `subtypes`                                                                                                                                                                                                                   |
| `hide_items`     | non    | liste de noms de blocs et d'objets, `#tag` ou `*` permis                     | aucun   | Objets cachés de la liste d'objets JEI ; `*` désigne chaque objet                                                                                                                                                                                                                                                                  |
| `withPlacedForm` | non    | `true` ou `false`                                                            | `false` | `true` masque aussi, pour chaque objet de `hide_items`, l'objet sous lequel il est posé                                                                                                                                                                                                                                            |
| `hide_fluids`    | non    | liste d'ids de fluides                                                       | aucun   | Fluides cachés de la liste d'ingrédients JEI                                                                                                                                                                                                                                                                                       |
| `subtypes`       | non    | objet, id d'objet vers liste de clés NBT                                     | aucun   | Clés NBT qui font compter les piles d'un objet comme entrées différentes                                                                                                                                                                                                                                                           |
| `catalysts`      | non    | liste d'objets avec `category` et `items`                                    | aucun   | Objets montrés comme catalyseurs d'une catégorie JEI                                                                                                                                                                                                                                                                               |
| `groups`         | non    | liste d'objets                                                               | aucun   | Non pris en charge sous JEI : journalisé une fois et non montré                                                                                                                                                                                                                                                                    |
| `drops`          | non    | `true` ou `false`                                                            | `false` | `true` ajoute une page d'information JEI à chaque objet que donnent les fichiers `mob_drops` ou `block_drops`, en listant l'endroit où il tombe. Le joueur d'un serveur dédié voit ces pages à partir des packs de son propre client                                                                                               |
| `categories`     | non    | liste d'objets de catégorie                                                  | aucun   | Ajoute vos propres catégories JEI, voir ci-dessous                                                                                                                                                                                                                                                                                 |

Une catégorie à vous :

```json
{ "categories": [ { "id": "ritual", "title": "mypack.jei.ritual", "icon": "minecraft:torch", "rows": [ { "inputs": ["minecraft:iron_ingot", "minecraft:redstone"], "outputs": ["mypack:rune_blade"], "text": "mypack.jei.ritual.night" } ], "catalysts": ["minecraft:crafting_table"] } ] }
```

| Où        | Clé         | Requis | Valeur                       | Défaut        | Ce que ça fait                                                                                                         |
| --------- | ----------- | ------ | ---------------------------- | ------------- | ---------------------------------------------------------------------------------------------------------------------- |
| catégorie | `id`        | oui    | texte                        | aucun         | Nomme la catégorie, `resourcedatapackloader:viewer_<id>` dans JEI ; lettres minuscules, chiffres, `/`, `.`, `_` et `-` |
| catégorie | `title`     | non    | clé de langue ou texte       | l'identifiant | Le titre de l'onglet                                                                                                   |
| catégorie | `icon`      | non    | identifiant d'objet          | aucun         | L'image de l'onglet                                                                                                    |
| catégorie | `rows`      | oui    | liste d'objets de ligne      | aucun         | Une recette chacune                                                                                                    |
| catégorie | `catalysts` | non    | liste d'identifiants d'objet | aucun         | Objets affichés comme catalyseur de la catégorie                                                                       |
| ligne     | `inputs`    | oui    | 1 à 9 identifiants d'objet   | aucun         | Ce qui entre                                                                                                           |
| ligne     | `outputs`   | oui    | 1 à 9 identifiants d'objet   | aucun         | Ce qui sort                                                                                                            |
| ligne     | `text`      | non    | clé de langue ou texte       | aucun         | Une ligne affichée avec la recette                                                                                     |

Une catégorie sans `id` ou sans ligne utilisable est ignorée, et de même une ligne sans `inputs` ni `outputs`, ou avec plus de 9 de l'un ou l'autre ; le journal dit pourquoi. JEI reçoit aussi une catégorie pour chaque sorte de conversion dans le monde qu'un pack possède, `resourcedatapackloader:item_in_fluid`, `resourcedatapackloader:burn`, `resourcedatapackloader:explosion` et `resourcedatapackloader:piston`, sans fichier de visualisation nécessaire. Une conversion avec un `when` ou un script est marquée Conditional.

## Liste des dossiers

*référence*

Chaque dossier, avec son chemin complet et un lien vers la section qui le décrit, se trouve dans [Où vont les fichiers](01-getting-started.md#où-vont-les-fichiers).

## Commandes

*référence*

### Vos propres commandes

*commandes*

`/rdpl` s'exécute sur votre propre machine et ne demande aucune permission, car tout ce qu'il touche vous appartient. Un rechargement réanalyse le dossier qui est le vôtre et rafraîchit vos propres ressources ; il n'atteint aucun serveur, donc la copie du serveur se recharge avec `/rdplserver reload`. En solo, les deux ne font qu'une seule machine, si bien que `/rdpl reload` est aussi ce qui réapplique vos [surcharges de propriétés](03-blocks-and-items-2.md#surcharges-de-propriétés) et reconstitue vos équipes.

| Commande                                                                                                   | Niveau           | Rôle                                                                                                                                                                                                                                                         |
| ---------------------------------------------------------------------------------------------------------- | ---------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdpl list`                                                                                               | aucun            | Chaque pack chargé, sa priorité et ce qu'il contient. Cliquez sur un pack pour y chercher un fichier                                                                                                                                                         |
| `/rdpl which <namespace:path>`                                                                             | aucun            | Quel pack fournit un fichier donné, et quels packs il masque                                                                                                                                                                                                 |
| `/rdpl reload`                                                                                             | aucun            | Réanalyse le dossier et recharge tout, y compris le rechargement des ressources du jeu                                                                                                                                                                       |
| `/rdpl reload <group>`                                                                                     | aucun            | Ne recharge qu'un seul type : `textures`, `models`, `languages`, `sounds` ou `shaders`                                                                                                                                                                       |
| `/rdpl unused`                                                                                             | aucun            | Les fichiers de vos packs que rien n'a encore demandés, généralement une faute de frappe dans un chemin                                                                                                                                                      |
| `/rdpl config unused`                                                                                      | aucun            | Les fichiers d'options de `rdploader/config` qu'aucun pack installé ne définit plus                                                                                                                                                                          |
| `/rdpl config prune`                                                                                       | aucun            | Supprime ces fichiers                                                                                                                                                                                                                                        |
| `/rdpl pixelmap <namespace:path>`                                                                          | aucun            | Ce qu'une [carte de pixels](03-blocks-and-items-1.md#textures-écrites-sous-forme-de-cartes-de-pixels) a donné, caractère par caractère                                                                                                                       |
| `/rdpl biome`, `biome list`, `biome list all`                                                              | aucun            | Chaque biome qui peut se générer, et son id ; `all` inclut ceux que rien ne peut générer                                                                                                                                                                     |
| `/rdpl biome here`                                                                                         | aucun            | Le biome dans lequel vous vous trouvez : son nom, son id et son numéro                                                                                                                                                                                       |
| `/rdpl dumpregistry`                                                                                       | celui du serveur | Liée. Écrit chaque identifiant de bloc et d'objet, avec ses états de bloc et son NBT par défaut, dans `rdpl-registry.txt` à la racine du serveur                                                                                                             |
| `/rdpl biome find <name>`                                                                                  | celui du serveur | Liée. Transmise mot pour mot à `/rdplserver`, qui décide, voir donc le tableau ci-dessous                                                                                                                                                                    |
| `/rdpl team`                                                                                               | aucun            | Les camps qu'un pack a mis en place, chacun dans sa couleur, celui dans lequel vous êtes, et qui dirige chacun                                                                                                                                               |
| `/rdpl team join [name]`                                                                                   | aucun            | Rejoindre un camp. Seuls les camps que le pack laisse ouverts sont proposés ; un camp de mobs n'est pas un camp que l'on peut rejoindre. Sans nom, vous êtes placé dans le camp qui a le moins de joueurs parmi ceux qui acceptent des joueurs par `balance` |
| `/rdpl team leave`                                                                                         | aucun            | Quitter le camp dans lequel vous êtes                                                                                                                                                                                                                        |
| `/rdpl team vote <player>`                                                                                 | aucun            | Voter pour celui qui dirige votre camp, lorsque le pack choisit son chef par un vote. Une égalité ne laisse personne à la tête                                                                                                                               |
| `/rdpl team claim`                                                                                         | aucun            | Prendre la direction de votre camp, lorsque le pack permet de la revendiquer et que personne dans le camp ne la détient                                                                                                                                      |
| `/rdpl team members [side]`                                                                                | celui du serveur | Lié à la commande du serveur. Les joueurs de chaque camp, ou de celui qui est nommé                                                                                                                                                                          |
| `/rdpl round end`                                                                                          | celui du serveur | Lien. Termine la manche en cours par la fin normale, en déclenchant `round_end`. Pour un opérateur                                                                                                                                                           |
| `/rdpl round scores`                                                                                       | celui du serveur | Lié à la commande du serveur. Le score de chaque camp pour cette manche                                                                                                                                                                                      |
| `/rdpl intro [player] [now]`                                                                               | celui du serveur | Lié à la commande du serveur. Rejoue l'intro à la prochaine connexion, ou tout de suite avec `now`. Un autre joueur doit être opérateur                                                                                                                      |
| `/rdpl locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen`, `game` | celui du serveur | Liée. Transmise mot pour mot à `/rdplserver`, qui décide, voir donc le tableau ci-dessous                                                                                                                                                                    |

**Quelles sous-commandes du serveur sont liées, et pourquoi les autres ne le sont pas.** `locate`, `goto`, `vein`, `gate`, `pregen`, `intro`, `team`, `round`, `dimensions`, `oregen` et `game` ne peuvent jamais désigner que le serveur, puisque seul le serveur connaît le monde, ses joueurs et ses manches, donc `/rdpl` les lui transmet. En solo, la complétion par tabulation après l'une d'elles propose ce que proposerait `/rdplserver` ; sur un serveur, `goto` propose les noms de structures vanilla. Les autres, `reload`, `list`, `which`, `unused`, `config`, `pixelmap` et `biome`, gardent leur propre sens, celui de vos packs et de votre client. La vérification de permission propre au serveur décide d'une commande liée, de sorte qu'un client ne peut ni la contourner ni se voir donner une réponse fabriquée.

**Édition au quotidien :** F3+T recharge les textures, les modèles et les fichiers de langue, et `/reload` les données du serveur. Utilisez `/rdpl reload` quand vous *ajoutez* ou *supprimez* un fichier, puisque cela change ce que contient le dossier.

### Commandes serveur

*commandes*

Sur un serveur dédié, `/rdplserver` fait la même chose pour la copie du dossier propre au serveur. La colonne Niveau est le niveau de permission dont un expéditeur a besoin : `3` correspond à un opérateur, `2` admet aussi les blocs de commande, `0` est n'importe quel joueur, et `4` est au-dessus d'opérateur et n'atteint personne.

#### Packs et fichiers

*commandes serveur*

| Commande                                | Niveau | Rôle                                                                                                                                                                                |
| --------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver reload`                    | 3      | Réanalyse le dossier du serveur et recharge tout, puis reconstitue les équipes et les objectifs                                                                                     |
| `/rdplserver list`                      | 3      | Chaque pack que le serveur a chargé, sa priorité et ce qu'il contient                                                                                                               |
| `/rdplserver which <namespace:path>`    | 3      | Quel pack fournit un fichier donné, et quels packs il masque                                                                                                                        |
| `/rdplserver unused`                    | 3      | Les fichiers des packs du serveur que rien n'a demandés                                                                                                                             |
| `/rdplserver config unused`             | 3      | Les fichiers d'options de `rdploader/config` qu'aucun pack installé ne définit plus                                                                                                 |
| `/rdplserver config prune`              | 3      | Supprime ces fichiers                                                                                                                                                               |
| `/rdplserver dumpregistry`              | 3      | Écrit chaque identifiant de bloc et d'objet, avec ses états de bloc et son NBT par défaut, dans `rdpl-registry.txt` à la racine du serveur, et répond avec le chemin et les totaux  |
| `/rdplserver dump generated`            | 3      | Écrit chaque fichier créé par les [générateurs](04-crafting-loot-and-trade.md#générateurs) dans `rdpl_generated/` dans le dossier du serveur, et répond avec le nombre et le chemin |
| `/rdplserver pixelmap <namespace:path>` | 3      | Ce qu'une carte de pixels a donné                                                                                                                                                   |

`/rdplserver reload` recharge désormais aussi les verrous d'apparition, les verrous de recettes et les [règles d'artisanat](04-crafting-loot-and-trade.md#règles-dartisanat), et relance les [générateurs](04-crafting-loot-and-trade.md#générateurs).

#### Monde et génération

*commandes serveur*

| Commande                                  | Niveau | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| ----------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver oregen`                      | 3      | Totaux cumulés de la génération de minerai qui a été bloquée, par mod et par type                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver generators`                  | 3      | Totaux cumulés des générateurs de monde qui ont été bloqués, par mod et par type                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver biome list [all]`            | 3      | Chaque biome qui peut se générer sur le serveur, avec son numéro, son id et son nom ; `all` inclut ceux que rien ne peut générer                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver biome`                       | 3      | Le biome dans lequel vous vous trouvez et ce que le pack en fait : son id, son numéro et son nom, si `blockBiomes` vaut `true` et quel modèle de monde est actif, ainsi que le sol, le bloc en dessous et la pierre à y 40                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver biome here [player]`         | 3      | Le biome dans lequel vous vous trouvez, ou le joueur nommé : son nom, son id et son numéro. La console nomme un joueur                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver biome find <name>`           | 3      | L'endroit le plus proche, dans un rayon de 6400 blocs, où se génère un biome correspondant à cet id ou à ce nom affiché : ses coordonnées et la distance depuis l'endroit où la commande est exécutée. Il l'indique quand aucun n'est aussi proche, ou quand le nom ne correspond à aucun biome. `/rdpl biome find` lui transmet la commande                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver dimensions`                  | 3      | Chaque dimension, y compris celles que les packs ont ajoutées                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver vein <entry> [radius]`       | 3      | Où une entrée worldgen de forme `vein` a ses filons semés, dans ce nombre de chunks (de 1 à 64, 8 par défaut) autour de l'endroit où la commande est exécutée, les plus proches d'abord, que ces chunks existent déjà ou non. `/rdpl vein` lui transmet la commande                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                           |
| `/rdplserver tree <x> <y> <z> [grow [n]]` | 3      | Sans `grow`, affiche l'arbre en croissance à cette base ou cette pousse, ou à n'importe quel bloc que cet arbre a placé : sa règle ou sa pousse, la forme choisie avec sa rotation et son reflet, le pas atteint sur le total, la hauteur et la largeur de la forme finale, la phase, le mode, la progression vers le prochain pas, l'âge, la dernière raison pour laquelle il n'a pas poussé, combien de blocs il possède et a perdus, et combien de bûches sont détachées du tronc (0 quand il est sain). Un arbre abattu dit combien de feuilles il doit encore relâcher. Affiche `no tree at x y z` quand il n'y en a pas. `grow n` (1 par défaut, 64 au plus) fait n pas d'un coup, les étapes de pousse d'abord, sans jet de chance, ni test de lumière ou de condition ; la place est toujours vérifiée. Sur une pousse qui correspond avec `trees` et sans arbre encore, le premier `grow` le démarre |

#### Commandes de passage

*commandes serveur*

| Commande                                  | Niveau | Rôle                                                       |
| ----------------------------------------- | ------ | ---------------------------------------------------------- |
| `/rdplserver gate`, `gate list`           | 3      | Chaque passage, sa dimension, sa portée et s'il est ouvert |
| `/rdplserver gate check <player>`         | 3      | Quels passages un joueur a franchis                        |
| `/rdplserver gate grant <player> <gate>`  | 3      | Ouvre un passage pour un joueur                            |
| `/rdplserver gate revoke <player> <gate>` | 3      | Le referme                                                 |

#### Commandes de données synchronisées

*commandes serveur*

`<target>` est `world`, ou un joueur : un nom, ou un sélecteur qui désigne un seul joueur. `<name>` est le nom de la valeur. Chaque commande répond dans le chat, et un réglage que les règles refusent le dit là et dans le journal.

| Commande                                              | Niveau | Rôle                                                                                                                                                                                              |
| ----------------------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver data set <target> <name> <value>`        | 2      | Définit une valeur déclarée, du type avec lequel elle a été déclarée. Le texte peut contenir des espaces                                                                                          |
| `/rdplserver data set <target> <name> <type> <value>` | 2      | Définit une valeur en nommant son type, `text`, `number` ou `bool`. Un nom sans fichier demande le type, et un nom avec fichier demande son propre type. Un bool vaut `true`, `false`, `1` ou `0` |
| `/rdplserver data add <target> <name> <amount>`       | 2      | Ajoute un nombre à une valeur numérique, à partir de sa valeur par défaut ou de 0. Une valeur qui n'est pas un nombre est refusée                                                                 |
| `/rdplserver data remove <target> <name>`             | 2      | Supprime la valeur, de sorte que sa valeur par défaut, ou rien, réapparaît                                                                                                                        |
| `/rdplserver data get <target> <name>`                | 2      | Indique ce que donne une lecture : pour un joueur sa propre valeur, puis celle du monde, puis la valeur par défaut ; pour le monde sa valeur, puis la valeur par défaut                           |
| `/rdplserver data list [target]`                      | 2      | Liste les valeurs définies pour une cible, le monde si rien n'est indiqué. Les valeurs par défaut ne sont pas listées                                                                             |
| `/rdplserver data team <team> set <name> <value>`     | 2      | Définit une valeur déclarée pour une équipe, du type avec lequel elle a été déclarée. Une équipe qui n'existe pas est refusée                                                                     |

#### Commandes de relais

*commandes serveur*

| Commande                                                      | Niveau | Rôle                                                                                                                                               |
| ------------------------------------------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver portway list <player>`                           | 2      | Les étapes de la liste d'un joueur                                                                                                                 |
| `/rdplserver portway grant <player> <x> <y> <z> [dimension]`  | 2      | Ajoute à la liste d'un joueur le relais de cette position. Sans dimension, celle de l'expéditeur                                                   |
| `/rdplserver portway forget <player> <x> <y> <z> [dimension]` | 2      | Retire une étape de la liste d'un joueur                                                                                                           |
| `/rdplserver portway forget <player> all`                     | 2      | Vide la liste d'un joueur                                                                                                                          |
| `/rdplserver portway forget <player> network <name>`          | 2      | Retire les étapes d'un réseau                                                                                                                      |
| `/rdplserver portway send <player> <x> <y> <z> [dimension]`   | 2      | Envoie un joueur au relais de cette position, avec ce qu'il emporte, les sons, les particules et la carte d'arrivée, sans passage, prix ni attente |
| `/rdplserver portway cooldown <player> <seconds>`             | 2      | Fixe combien de temps un joueur doit attendre avant son prochain voyage. `0` l'efface                                                              |

#### Commandes de prégénération

*commandes serveur*

| Commande                      | Niveau | Rôle                                                                                                                                                         |
| ----------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver pregen <radius>` | 3      | Génère chaque chunk dans ce nombre de chunks autour de l'endroit où la commande est exécutée. Voir [Prégénération](07-generating-the-world.md#prégénération) |
| `/rdplserver pregen status`   | 3      | Où en est une exécution                                                                                                                                      |
| `/rdplserver pregen stop`     | 3      | Y met fin                                                                                                                                                    |

#### Joueurs, équipes et manches

*commandes serveur*

| Commande                                                                                 | Niveau | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| ---------------------------------------------------------------------------------------- | ------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver intro [player]`, `intro now`, `intro <player> now`                          | 0      | Fait rejouer l'intro du monde à la prochaine connexion, ou la joue tout de suite avec `now`, comme le fait l'appel de script `rdpl.playIntro()`. Sans joueur, c'est vous, et tout joueur peut l'exécuter. En nommer un autre demande le niveau 3. `now` ne fait rien pour un joueur sur un client vanilla, pour un joueur qui lit déjà l'intro, ou pour un joueur sans page pour lui. Elle est refusée quand aucun pack n'a d'intro                                     |
| `/rdplserver sneak [on\|off]`                                                            | 0      | Active ou désactive la pousse par accroupissement pour vous-même là où l'environnement a `growth.sneak.toggle` (sans mot, elle bascule) ; ailleurs, elle indique seulement que l'effet est désactivé. Tout joueur peut l'exécuter                                                                                                                                                                                                                                       |
| `/rdplserver team`, `team join [name]`, `team leave`, `team vote <player>`, `team claim` | 0      | Les camps qu'un pack a constitués et les moyens de les rejoindre et de les quitter, proposés seulement tant qu'un pack constitue des camps, voir [Équipes](08-game-modes.md#équipes)                                                                                                                                                                                                                                                                                    |
| `/rdplserver round start`, `round reset`, `round vote yes`, `round vote no`              | 0      | Démarre une manche que le pack garde dans un hall, réinitialise une manche en cours ou appelle à voter pour le faire, et y vote, selon ce que permet le score du pack, et seul un joueur en démarre une ; proposées aux joueurs seulement tant qu'un pack tient le score, voir [Score](08-game-modes.md#score)                                                                                                                                                          |
| `/rdplserver card <rule> [players]`                                                      | 2      | Montre une [règle de carte](08-game-modes.md#cartes) aux joueurs nommés, ou à vous-même, par son id ou son nom de fichier. `when`, `repeat` et `cooldown` sont ignorés                                                                                                                                                                                                                                                                                                  |
| `/rdplserver card <rule> [players] key=value...`                                         | 2      | Comme la commande ci-dessus, et chaque `key=value` remplace `{key}` dans le titre et les lignes de la carte. Les mots placés après une paire sans `=` font partie de sa valeur                                                                                                                                                                                                                                                                                          |
| `/rdplserver talk <number>`                                                              | 0      | Choisit une réponse par son numéro dans le dialogue ouvert. Les réponses cliquables d'un client vanilla l'exécutent. [Dialogues](08-game-modes.md#dialogues)                                                                                                                                                                                                                                                                                                            |
| `/rdplserver talk open <players> <dialog> <npc>`                                         | 2      | Ouvre un dialogue pour les joueurs nommés, avec l'entité nommée comme locuteur, par l'id du dialogue ou le nom de son fichier. Le locuteur doit être dans le même monde et à 8 blocs au plus. [Dialogues](08-game-modes.md#dialogues)                                                                                                                                                                                                                                   |
| `/rdplserver raid <raid> [player or x y z]`                                              | 3      | Lance le [raid](08-game-modes.md#raids) indiqué sur un joueur, à une position ou, sans l'un ni l'autre, sur vous, sans village. Refusé tant qu'un autre raid est en cours dans `reach`                                                                                                                                                                                                                                                                                  |
| `/rdplserver raid <raid> base [player]`                                                  | 3      | Lance le [raid](08-game-modes.md#raids) indiqué sur la base d'un joueur ou, sans joueur, sur la vôtre, tel que décrit dans [Raids sur les bases et les joueurs](08-game-modes.md#raids-sur-les-bases-et-les-joueurs). Refusé lorsqu'aucune base ne convient ou qu'un raid est déjà en cours sur la base de ce joueur                                                                                                                                                    |
| `/rdplserver raid <raid> player <joueur>`                                                | 3      | Lance le [raid](08-game-modes.md#raids) indiqué sur ce joueur, où qu'il se trouve. Refusé tant qu'un raid est en cours sur ce joueur                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver season <dimension> [name]`                                                  | 2      | Montre la [saison](06-the-world-1.md#saisons) actuelle de la dimension, avec son jour et sa place dans l'année. Avec un nom, elle déplace l'horloge de la dimension au premier jour de cette saison : une dimension sur `ownDay` ne change que son propre compte de jours, une sur `worldTime` déplace le compte de jours de l'Overworld et donc de chaque dimension sur cette horloge, et une sur `totalTime` est refusée, car cette horloge ne peut pas être déplacée |
| `/rdplserver team members [side]`                                                        | 0      | Les joueurs de chaque camp, ou de celui qui est nommé, dans la couleur du camp. Un camp sans personne l'indique                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver round scores`                                                               | 0      | Le score de chaque camp pour cette manche, une ligne par camp dans sa couleur, listant chaque objectif de score de la manche                                                                                                                                                                                                                                                                                                                                            |
| `/rdplserver locks [player]`                                                             | 3      | Affiche les groupes de [verrou d'objet](04-crafting-loot-and-trade.md#verrous-dobjets) ouverts pour le joueur et combien de recettes les [verrous de recette](04-crafting-loot-and-trade.md#verrous-de-recettes) lui interdisent (les dix premières par nom). Le dit quand aucun verrou n'est défini                                                                                                                                                                    |
| `/rdplserver weight [player]`                                                            | 3      | Affiche le poids porté par le joueur, sa limite, son palier et sa vitesse de déplacement, ou indique que les poids d'objets sont désactivés                                                                                                                                                                                                                                                                                                                             |
| `/rdplserver weight held`                                                                | 3      | Affiche le poids de l'objet dans votre main principale : par unité, la pile entière, et l'objet seul quand c'est un conteneur qui compte son contenu                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver scriptdata list world`                                                      | 3      | Liste les clés des [données de script](09-control-1.md#scripts) du monde. Le dit quand elles sont vides                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver scriptdata list player <player>`                                            | 3      | Liste les clés des données de script de ce joueur en ligne                                                                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver scriptdata list team <team>`                                                | 3      | Liste les clés des données de script de cette équipe. L'équipe doit être une que définit un pack                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver scriptdata get <world, player <player> or team <team>> <key>`               | 3      | Affiche la valeur d'une clé : un texte, un nombre, ou true ou false. Refusé quand la clé n'est pas définie                                                                                                                                                                                                                                                                                                                                                              |
| `/rdplserver scriptdata remove <world, player <player> or team <team>> <key>`            | 3      | Supprime une clé. Refusé quand la clé n'est pas définie                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `/rdplserver scriptdata clear <world, player <player> or team <team>>`                   | 3      | Supprime chaque clé de cette portée                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver diet <player> [get]`                                                        | 3      | Affiche le nombre d'aliments différents que le joueur a dans la mémoire de régime, et le nombre d'aliments qu'il a jamais mangés. Refusé quand aucun pack ne définit de [régime](04-crafting-loot-and-trade.md#variété-alimentaire)                                                                                                                                                                                                                                     |
| `/rdplserver diet <player> reset`                                                        | 3      | Remet les aliments mangés du joueur à leur état de départ, puis affiche les nouveaux compteurs                                                                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver hearts <player> [get]`                                                      | 3      | Affiche les cœurs actuels du joueur et sa santé maximale                                                                                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver hearts <player> reset`                                                      | 3      | Remet les compteurs de cœurs du joueur aux cœurs de départ, comme le fait une remise à zéro de manche : les compteurs de pertes restent, les autres sont effacés. Affiche ensuite les nouveaux cœurs                                                                                                                                                                                                                                                                    |
| `/rdplserver exposure <player> [get]`                                                    | 3      | Affiche chaque [exposition](05-creatures-and-hazards.md#expositions) avec le niveau actuel du joueur et son niveau le plus haut. Refusé quand aucun pack ne définit d'exposition                                                                                                                                                                                                                                                                                        |
| `/rdplserver exposure <player> reset`                                                    | 3      | Efface chaque niveau d'exposition et minuterie de dégâts du joueur. Un joueur encore sur la source récupère le niveau au prochain scan                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver schedule list`                                                              | 3      | Liste chaque [planification](05-creatures-and-hazards.md#planifications) avec son id, la fonction qu'elle exécute et son prochain déclenchement : dans combien de ticks, puis chaque jour pour une planification `at`, ou plus jamais pour une planification unique déjà exécutée. L'id est le `id` du fichier, ou le nom du fichier s'il n'en a pas                                                                                                                    |
| `/rdplserver schedule run <id>`                                                          | 3      | Exécute la fonction de cette planification maintenant, en tant que serveur, quelles que soient ses conditions, et laisse son minuteur tel quel                                                                                                                                                                                                                                                                                                                          |
| `/rdplserver portal list <player>`                                                       | 2      | La porte que le joueur retient pour chaque dimension, et les portes de chaque dimension chargée que le joueur a allumées                                                                                                                                                                                                                                                                                                                                                |
| `/rdplserver portal forget <player> [dimension\|all]`                                    | 2      | Fait oublier au joueur la porte retenue de cette dimension, ou de chaque dimension sans argument ou avec `all`, pour que le prochain passage en trouve ou en construise une depuis zéro. Le joueur doit être en ligne                                                                                                                                                                                                                                                   |
| `/rdplserver portway global list`                                                        | 2      | Les arrêts que tous les joueurs connaissent, les portways dont `global` est activé                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver portway global forget <x> <y> <z> [dimension]`                              | 2      | Retire un arrêt de la liste globale partagée ; `all` et `network <name>` fonctionnent à la place de la position                                                                                                                                                                                                                                                                                                                                                         |
| `/rdplserver portway team <name> list`                                                   | 2      | Les relais qu'une équipe partage                                                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver environment [<dimension> <nom>]`                                            | 2      | Fait passer une dimension à l'un de ses [environnements](06-the-world-1.md#environnements), ou lui rend son apparence propre avec `default`. Seule, elle liste chaque dimension qui a des environnements et celui qu'elle utilise                                                                                                                                                                                                                                       |
| `/rdplserver reset`                                                                      | 3      | Remet la carte comme le fait la fin d'une manche : tout le monde est retenu, les entités balayées, les scores effacés, les `resetRuns` exécutés, les joueurs placés à `resetSendsTo` puis libérés, et une manche s'ouvre avec le nombre de départ, comme le décrivent les réglages de réinitialisation sous [Prégénération](07-generating-the-world.md#prégénération). Non transmise depuis `/rdpl`                                                                     |
| `/rdplserver ownership sweep [dimension]`                                                | 3      | Charge chaque chunk sauvegardé, un à chaque tick, pour que la libération ou le retrait des blocs des équipes disparues atteigne aussi les chunks que personne ne visite. Sans dimension, parcourt toutes les dimensions, puis recompte les blocs de chaque propriétaire et oublie les propriétaires disparus qui n'en ont aucun ; avec une dimension, ne parcourt que celle-ci et ne recompte rien. Un redémarrage reprend là où il s'est arrêté                        |
| `/rdplserver ownership status`                                                           | 3      | Où en est le balayage                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `/rdplserver ownership cancel`                                                           | 3      | Arrête le balayage                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `/rdplserver claim`                                                                      | 0      | Revendique le chunk où vous vous tenez, pour votre équipe ou pour vous-même, selon `claimWho`. Exige `command` dans `methods` ; le niveau est `commandLevel`                                                                                                                                                                                                                                                                                                            |
| `/rdplserver claim <radius>`                                                             | 0      | Revendique chaque chunk libre dans un carré de tant de chunks autour de vous, jusqu'à `commandRadius`. Les chunks pris sont ignorés et comptés dans la réponse, et toute la commande est refusée si le carré dépasserait la limite                                                                                                                                                                                                                                      |
| `/rdplserver claim for <équipe ou joueur>`                                               | 2      | Revendique le chunk où vous vous tenez pour une autre équipe ou un autre joueur, en passant outre la limite, `mustTouch`, `minDistance` et `spawnRadius`. Exige `opLevel` en plus du niveau de la commande                                                                                                                                                                                                                                                              |
| `/rdplserver unclaim`                                                                    | 0      | Libère le chunk où vous vous tenez, s'il est à vous. Les ops peuvent libérer ainsi le chunk d'un autre propriétaire                                                                                                                                                                                                                                                                                                                                                     |
| `/rdplserver unclaim <radius>`                                                           | 0      | Libère vos chunks dans un carré de tant de chunks autour de vous                                                                                                                                                                                                                                                                                                                                                                                                        |
| `/rdplserver unclaim all`                                                                | 0      | Libère chaque chunk que votre équipe ou vous détenez                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `/rdplserver claims`                                                                     | 0      | Liste vos revendications par dimension et par chunk, regroupées en séries, avec le nombre et la limite                                                                                                                                                                                                                                                                                                                                                                  |
| `/rdplserver claims <équipe ou joueur>`                                                  | 2      | Liste les revendications d'un autre propriétaire. Exige `opLevel`                                                                                                                                                                                                                                                                                                                                                                                                       |

#### Se rendre quelque part

*commandes serveur*

| Commande                            | Niveau               | Rôle                                                                                                                                                                                                                                                                                                                                                                                 |
| ----------------------------------- | -------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `/rdplserver locate <name>`         | 3                    | La structure la plus proche qu'un pack a placée sous ce nom `locateAs`                                                                                                                                                                                                                                                                                                               |
| `/rdplserver goto <structure>`      | `gotoLevel`, `3`     | Vous emmène vers la plus proche où personne n'est encore allé, en cherchant sans générer le terrain en chemin. Un lieu qu'un pack a enregistré avec `locateAs` est le plus proche placé, visité ou non. `temple` désigne toutes les structures dispersées : temples du désert et de la jungle, huttes de sorcière et igloos. Refusée pendant que du terrain est en cours de création |
| `/rdplserver goto <structure> next` | `gotoNextLevel`, `3` | Vous emmène plus loin vers la plus proche où l'on ne vous a pas emmené pendant cette session, qu'elle ait déjà été visitée ou non. Une structure à moins de huit chunks de vous est passée ; pour le lieu d'un pack, c'est la plus proche à plus de 128 blocs                                                                                                                        |
| `/rdplserver goto <structure> back` | `gotoBackLevel`, `3` | Vous emmène vers celle d'avant, en revenant sur les lieux où cette session vous a envoyé                                                                                                                                                                                                                                                                                             |
| `/rdplserver goto <biome>`          | `gotoLevel`, `3`     | Vous emmène à l'endroit le plus proche de ce biome, désigné par son ID comme `minecraft:river`, et vous pose à sa surface ; `next` et `back` fonctionnent comme pour une structure. Une fonction ou un bloc de commande peut lancer n'importe quel `goto` au niveau 2                                                                                                                |

#### Jeux

*commandes serveur*

| Commande                                                   | Niveau          | Rôle                                                                                                                                                                        |
| ---------------------------------------------------------- | --------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `/rdplserver game coin`                                    | 0               | Lancer une pièce. Face compte pour 1, pile pour 0                                                                                                                           |
| `/rdplserver game die <sides>`                             | 0               | Lancer un dé de 2 à 1000 faces                                                                                                                                              |
| `/rdplserver game die <name>`                              | 0               | Lancer un [dé du pack](08-game-modes.md#dés-et-paquets) selon ses poids                                                                                                     |
| `/rdplserver game dice <roll>`                             | 0               | Lancer jusqu'à 100 dés et les additionner, comme `2d6`, `d20` ou `3d8-2`. Chaque dé est affiché                                                                             |
| `/rdplserver game advantage [roll]`, `disadvantage [roll]` | 0               | Lancer deux fois et garder le total le plus haut, ou le plus bas. Sans précision, le lancer est `1d20`                                                                      |
| `/rdplserver game pick player`                             | 0               | Tirer au sort un joueur connecté                                                                                                                                            |
| `/rdplserver game pick team [team]`                        | 0               | Tirer au sort une équipe du tableau des scores, ou un membre connecté de l'équipe nommée                                                                                    |
| `/rdplserver game deck draw <name>`                        | 0               | Piocher une carte dans ce qui reste d'un paquet du pack                                                                                                                     |
| `/rdplserver game deck left <name>`                        | 0               | Combien de cartes il reste au paquet                                                                                                                                        |
| `/rdplserver game deck shuffle <name>`                     | 2               | Remettre toutes les cartes                                                                                                                                                  |
| `/rdplserver game teamroll [roll]`                         | 0               | Chacun dans le camp de l'expéditeur lance et le plus haut gagne, une égalité tirée au sort. Sans équipes, l'expéditeur lance seul                                           |
| `/rdplserver game tiebreak [objective]`                    | 2               | Tirer au sort l'un des camps à égalité en tête d'un objectif : celui nommé, sinon le premier objectif de score avec `tiebreak`, sinon le premier                            |
| `/rdplserver game board list`                              | 0               | Chaque plateau du monde, avec son jeu, sa position et son état                                                                                                              |
| `/rdplserver game board start <game> <board> [x y z]`      | 2               | Installer un plateau là où se tient l'expéditeur, ou à la position donnée, et placer ses pièces                                                                             |
| `/rdplserver game board end <board>`                       | 2               | Retirer un plateau et ses pièces                                                                                                                                            |
| `/rdplserver game board show <board>`                      | 0               | La position en lettres, rangée par rangée, avec qui tient chaque camp, son temps et à qui c'est de jouer                                                                    |
| `/rdplserver game board move <board> <from> <to> [piece]`  | 0               | Déplacer une pièce par noms de case, comme `e2 e4`, avec la pièce que devient une promotion                                                                                 |
| `/rdplserver game board resign <board>`                    | 0               | Abandonner la partie                                                                                                                                                        |
| `/rdplserver game board draw <board>`                      | 0               | Proposer la nulle, ou accepter l'offre de l'autre camp                                                                                                                      |
| `/rdplserver game board takeback <board>`                  | 0               | Demander d'annuler le dernier coup, ou accepter la demande de l'autre camp                                                                                                  |
| `/rdplserver game board ai <board> <side> <level>`         | 2               | Faire jouer un camp par l'ordinateur à un niveau de 1 à 4, ou le rendre avec 0                                                                                              |
| `/rdplserver game last [count]`                            | 0               | Les derniers lancers, du plus récent au plus ancien : 10, ou le nombre donné jusqu'à 50                                                                                     |
| `/rdplserver game <roll> store <objective>`                | celui du lancer | Écrit le nombre du lancer dans le score propre de l'expéditeur sur cet objectif                                                                                             |
| `/rdplserver game <roll> audience <who>`                   | celui du lancer | Remplace l'audience par défaut du pack pour ce lancer, comme décrit sous le tableau                                                                                         |
| `/rdplserver ender <player> list`                          | 3               | Liste les emplacements du [magasin ender](03-blocks-and-items-1.md#conteneurs) du joueur, en ligne ou non                                                                   |
| `/rdplserver ender <player> give`                          | 3               | Déplace la pile d'objets de votre main principale dans le magasin ender du joueur, en fusionnant d'abord dans les piles identiques, et le dit quand il n'y a pas de place   |
| `/rdplserver ender <player> take <slot>`                   | 3               | Déplace la pile de cet emplacement (compté à partir de 1) dans votre inventaire ; ce qui ne rentre pas reste dans l'emplacement                                             |
| `/rdplserver ender <player> clear [slot]`                  | 3               | Vide cet emplacement, ou tout le magasin sans emplacement                                                                                                                   |
| `/rdplserver game pass`                                    | 0               | Termine plus tôt le tour du camp de l'expéditeur quand un fichier de score fait jouer à tour de rôle. Depuis un bloc de commande ou la console, termine le tour de qui joue |

Tout lancer peut finir par `store <objective>`, qui écrit son nombre dans le score de l'expéditeur pour cet objectif, et par `audience <qui>`, qui remplace la valeur par défaut du pack : `self`, `team` (le camp de l'expéditeur, ou l'expéditeur seul sans équipes), `all`, `radius <blocs>` (les joueurs du même monde à cette distance) ou `silent`, qui ne fait qu'enregistrer. `/rdpl game` lui est transmis.

### Qui peut utiliser goto

*commandes*

**Ouvrir `goto`.** Chaque partie de `/rdplserver` demande un opérateur, niveau 3, sauf `intro`, `team` et `round`, que n'importe quel joueur peut exécuter, comme en 1.12.2, et `game`, dont les parties ont [leurs propres niveaux](#qui-peut-utiliser-game). Les trois formes de `goto` sont la seule chose qu'un pack décide : chacune porte son propre niveau de permission qu'un pack peut abaisser, séparément des deux autres et du reste de la commande. Un pack qui veut que `reset` soit accessible aux joueurs le place sur un bloc de commande ou dans une fonction, qui s'exécute au niveau 3.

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

La valeur est le niveau de permission dont un expéditeur a besoin. `3` (opérateur) est la valeur par défaut. `2` admet aussi les blocs de commande, de sorte qu'un pack peut placer un saut sur un bouton ou une plaque de pression sans exposer le reste de `/rdplserver`. `0` l'ouvre à n'importe quel joueur. Les trois réglages sont indépendants : par exemple, `next` ouvert aux blocs de commande pour une visite de village tandis que `back` reste réservé aux opérateurs. Une valeur inférieure à 0 compte pour 0 et une valeur supérieure à 4 pour 4, et un opérateur se voit toujours proposer `goto` lui-même, quoi que disent les réglages.

`gotoPlaceLevels` remplace les trois réglages pour des lieux précis, sous forme d'entrées `name=level`, comme dans l'exemple ci-dessus. Le nom est ce que vous taperiez après `goto` : un nom vanilla comme `village` ou `mansion`, ou un nom enregistré avec `locateAs` sur une entrée imprint. La correspondance ignore la casse. Un niveau de `4` est au-dessus d'opérateur et ferme ce lieu à tout le monde, la façon de cacher un lieu tandis que le reste de `goto` est ouvert. Les relais ne sont pas des lieux pour `goto` : le trajet entre relais suit les clés propres au relais, et `gotoPlaceLevels` ne s'y applique pas.

Une entrée fixe un seul niveau pour les trois formes de ce lieu. Un lieu non listé retombe sur les trois réglages ci-dessus, et un nom non enregistré ne correspond jamais. La complétion par tabulation suit les mêmes règles, donc après `goto` un expéditeur ne se voit proposer que les lieux où il peut réellement être emmené.

Ceux-ci se trouvent dans le groupe `commands`, donc `control.commands` dans la configuration décide si un pack peut les définir, et `off` y garde tout au niveau opérateur quoi que demande un pack.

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

Le nom du fichier est à votre choix, et plusieurs fichiers s'empilent. Un fichier ajoute une commande slash que toute personne autorisée par `permission` peut taper, avec des arguments typés, et qui lance une fonction quand on l'utilise. La fonction s'exécute en tant que joueur qui a tapé la commande, avec le niveau de permission 2 pour les commandes qu'elle contient et sans sortie dans le chat, ou en tant que serveur quand la commande vient de la console ou d'un bloc de commande. Les commandes sont ajoutées quand le serveur enregistre ses commandes.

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

| Clé               | Requis                                  | Valeur                                 | Défaut            | Rôle                                                                                                                                                                                            |
| ----------------- | --------------------------------------- | -------------------------------------- | ----------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `name`            | non                                     | texte                                  | le nom du fichier | Le mot tapé après la barre oblique : lettres minuscules, chiffres et tirets bas. Tout autre nom est signalé et le fichier ignoré, de même qu'un nom déjà pris par une autre commande            |
| `runs`            | un parmi `runs`, `script`, `scriptFile` | identifiant de fonction                | aucun             | La fonction à exécuter. Un fichier sans aucun des trois est ignoré et le journal le signale. Une fonction qu'aucun pack ne fournit est signalée à chaque utilisation de la commande             |
| `permission`      | non                                     | entier `0` à `4`                       | `2`               | Le niveau de permission requis. `0` laisse tous les joueurs l'utiliser, `2` admet aussi les blocs de commande, `3` est un opérateur. Un nombre hors de `0` à `4` est signalé et `2` est utilisé |
| `args`            | non                                     | liste d'objets                         | aucun             | Les arguments, dans l'ordre où ils sont tapés. Voir plus bas                                                                                                                                    |
| `requires`        | non                                     | liste d'identifiants de mod            | aucun             | Le fichier est ignoré sauf si chacun est chargé. Les entrées `config:` et `file:` fonctionnent comme partout ailleurs                                                                           |
| `script`          | un parmi `runs`, `script`, `scriptFile` | texte                                  | aucun             | JavaScript inline à exécuter à la place d'une fonction                                                                                                                                          |
| `scriptFile`      | un parmi `runs`, `script`, `scriptFile` | chemin                                 | aucun             | Un chemin sous `scripts/` dans le même espace de noms, se terminant par `.js`                                                                                                                   |
| `side`            | non                                     | `server` ou `client`                   | `server`          | `client` fait une commande qui s'exécute sur le jeu du joueur, voir plus bas                                                                                                                    |
| `show`, `hide`    | non                                     | liste d'identifiants de fichier de HUD | aucun             | `side` `client` seulement : éléments du HUD à afficher ou masquer                                                                                                                               |
| `sound`           | non                                     | identifiant d'événement sonore         | aucun             | `side` `client` seulement : son à jouer                                                                                                                                                         |
| `volume`, `pitch` | non                                     | nombre                                 | `1.0`             | `side` `client` seulement : comment le son se joue                                                                                                                                              |

Un fichier de commande demande exactement un parmi `runs`, `script` et `scriptFile`, sauf une commande client avec `show`, `hide` ou `sound`, qui n'en demande aucun. Un fichier qui n'en a aucun est ignoré, de même qu'un fichier qui en a plusieurs, et le journal le signale. Une commande de script reçoit chaque argument sous forme de variable du même nom : un entier pour `int`, un nombre décimal pour `number`, du texte pour les autres, et rien quand l'argument a été omis ou n'est pas un nombre. Aucun argument ne peut s'appeler `rdpl` ou `sender`, car le script reçoit aussi ces deux-là. `sender.reply(text)` répond à celui qui a utilisé la commande, `sender.getName()` donne son nom, `sender.isPlayer()` indique s'il s'agit d'un joueur et `sender.player()` renvoie ce joueur, ou rien. Un script qui échoue, ne compile pas ou dépasse la limite fait répondre la commande `The command /<name> failed; the server log names the script`, et le script n'est pas désactivé.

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

Les arguments sont de vrais arguments de commande : le joueur les voit en tapant, et une valeur qui ne convient pas est refusée avant que la fonction ne s'exécute. Taper trop peu d'arguments, ou trop quand le dernier n'est pas `text`, affiche la ligne d'usage, comme `/giveruby [who] [count] [note]`, avec les arguments obligatoires entre chevrons et les facultatifs entre crochets. Une valeur `string` ou `text` qui commence par `@` ou qui contient l'un de `{ } " \` ou un saut de ligne est refusée avec la ligne d'usage, afin qu'un joueur ne puisse pas glisser un sélecteur ou du texte de commande supplémentaire dans la fonction. Un `number` est transmis écrit en chiffres simples. Avant que la fonction ne s'exécute, chaque `$(name)` qu'elle contient est remplacé par la valeur de l'argument, ligne par ligne, et une ligne qui commence par `$` perd ce `$`. Un `$(name)` pour lequel la commande n'a pas d'argument reste tel qu'écrit, et le journal le signale au chargement des commandes. Une fonction qui ne se lit plus une fois les valeurs insérées est consignée, et rien n'est exécuté.

Une commande client s'exécute dans le jeu du joueur lui-même, donc tout le monde peut l'utiliser et `permission` ne la limite pas. Elle ne peut pas utiliser `runs`. Une commande qui porte le nom d'une commande serveur disparaît de la complétion par tabulation après un rechargement, jusqu'à ce que le serveur renvoie de nouveau ses commandes.

```json
{ "name": "bars", "side": "client", "hide": ["mypack:mana"], "sound": "minecraft:block.note_block.pling" }
```

Avec un script, le script s'exécute en premier, dans l'objet de script `rdpl` du client avec `player` et les arguments, si bien qu'il peut utiliser `rdpl.chat(text)`, `rdpl.stage(tag)`, `rdpl.season()` et `rdpl.weight()`. Un résultat `"cancel"` saute les `show`, `hide` et `sound` du fichier. Une commande serveur qui utilise l'un de `show`, `hide`, `sound`, `volume` ou `pitch` est consignée et ignorée. Avec `vanillaClients`, il n'y a aucune commande client.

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

| Clé       | Requis | Valeur                 | Défaut                                   | Rôle                                                                                                                                                                                                                                                   |
| --------- | ------ | ---------------------- | ---------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `guard`   | oui    | nom de commande        |                                          | La commande à bloquer, écrite sans la barre oblique, comme `home` ou `tp`. Un alias de la commande compte aussi. Un fichier sans nom est ignoré. `rdpl` et `rdplserver` ne peuvent pas être gardés, et le fichier est ignoré avec une ligne de journal |
| `when`    | non    | objet                  | toujours                                 | La garde ne bloque la commande que tant que ces conditions sont vraies. Mêmes clés que [Quand](08-game-modes.md#quand) dans une carte                                                                                                                  |
| `unless`  | non    | objet                  | aucun                                    | La garde laisse passer la commande tant que ces conditions sont vraies, et la bloque sinon. Mêmes clés que `when`                                                                                                                                      |
| `message` | non    | clé de langue ou texte | le texte de commande inconnue de vanilla | Affiché en rouge au joueur qui est arrêté. Un texte sans espace qui contient un point est lu comme une clé de langue, tout le reste s'affiche tel quel                                                                                                 |

Une commande est bloquée quand `when` est vrai, ou absent, et que `unless` n'est pas vrai, ou est absent. Un fichier qui n'a aucune de ces deux clés bloque la commande pour tout le monde, et le journal le signale. Un `when` ou un `unless` vide est signalé et ignoré. Les gardes ne s'appliquent qu'aux joueurs : la console et les blocs de commande ne sont jamais bloqués, et le journal note chaque blocage avec le fichier, la commande et le joueur. La première garde qui bloque une commande est la seule à parler. Pour `unless`, la condition que le joueur doit remplir pour utiliser la commande ; pour `when`, la condition dans laquelle elle est fermée.

## Bon à savoir

*référence*

- KubeJS et CraftTweaker s'exécutent après RDPL, donc leurs changements l'emportent toujours.
- Les recettes, tables de butin, progrès et fonctions sont ici les propres fichiers de données du jeu, donc `/reload` prend en compte une modification et `/rdpl reload` un nouveau fichier.
- Quand deux packs utilisent le même nom pour quelque chose, le dernier pack l'emporte, et le journal indique `<kind> '<name>' from <later> replaces the one from <earlier>, the last pack wins`.
- Une entrée de script `mod_event` ou `hook` qui annule arrête les entrées qui la suivent, comme tout autre événement de script. `stopOnCancel` dans la catégorie de configuration `scripts` : `false` les exécute toutes et annule dès que l'une d'elles a annulé.
- Une structure déjà générée reste chargée jusqu'à ce que vous quittiez le monde.
- La casse des noms de fichier compte. Si la capitalisation de votre fichier ne correspond pas à ce que le jeu a demandé, RDPL le charge quand même mais vous avertit, car sous Linux il ne serait pas trouvé du tout.
- Placez un `pack.png` dans `rdploader` pour donner une icône au pack. Sans lui, c'est l'icône de RDPL qui s'affiche.
- Le dossier peut être déplacé ou renommé avec l'option `rootDirectory` dans `config/resourcedatapackloader-common.toml`. Un chemin absolu fonctionne aussi, et cela nécessite un redémarrage.
- Un modèle qui nomme un modèle vanilla fini hérite aussi des textures de vanilla. Les modèles parents comme `cube_all` et `cross` prennent leurs textures du modèle qui les nomme et ne posent pas de problème.
- La télémétrie du jeu est coupée tant que `privacy` dans la catégorie `tweaks` vaut `true`, ce qui est le cas par défaut : aucun événement de télémétrie n'est envoyé ni journalisé. Avec `privacy` à `false`, le jeu envoie sa télémétrie comme d'habitude.
- La notification d'avertissement du chat sécurisé est masquée par défaut grâce à `hiddenToasts`, donc se connecter à un serveur qui n'impose pas le chat sécurisé n'affiche rien. Son identifiant, `unsecure_server_warning`, s'affiche avant que la liste d'un serveur n'arrive, donc le réglage `hiddenToasts` de chaque joueur décide de celui-là.
- Une option de pack modifiée est mémorisée par le monde qu'elle change ; quand le changement laisse du contenu non enregistré que le monde contient, le monde est sauvegardé dans le dossier `backups` du jeu avant d'être rouvert, et reste fermé si cette sauvegarde échoue.

## Quand quelque chose ne fonctionne pas

*référence*

**Consultez d'abord `logs/rdpl.log`.** Tout ce que fait RDPL va là plutôt que dans le journal principal. Les progrès, tables de butin, recettes, fonctions, structures et chaque élément de contenu y sont journalisés avec le pack dont ils proviennent, et tout ce qui est mal formé y est journalisé avec la raison.

**Les erreurs sont signalées aux opérateurs.** Lorsqu'un pack provoque une erreur au chargement ou à l'exécution (un fichier qui ne s'analyse pas, un script qui échoue, une recette ou une table de butin mal formée), chaque opérateur connecté (niveau de permission 2 ou plus) reçoit une seule ligne dans le chat : « <pack> a rencontré des erreurs, consultez rdpl.log pour plus d'informations ». Un opérateur hors ligne la reçoit à sa prochaine connexion. Chaque pack n'est signalé qu'une fois par rechargement, et la même ligne est écrite dans `logs/latest.log` peu après le démarrage du serveur. La ligne indique le pack à examiner ; `rdpl.log` indique ce qui ne va pas.

**Les textures et les autres assets sont différents.** Ils sont demandés beaucoup trop souvent pour être journalisés un par un, donc c'est `/rdpl unused` qui liste les fichiers de vos packs que rien n'a demandés. Exécutez-la une fois que le jeu a fini de charger. Un fichier au bon chemin est toujours demandé, donc tout ce qui est listé est généralement une faute de frappe, mais gardez à l'esprit que certains fichiers ne se chargent que lorsqu'ils sont nécessaires, comme les langues autres que celle dans laquelle vous jouez.

**Un zip sans répertoire `assets` ou `data` à l'intérieur est ignoré,** de même que tout dossier dans `rdploader`, et le journal le dit. Un zip dont le premier niveau est un dossier unique qui les enveloppe est ignoré de la même façon.

**`/rdpl which minecraft:textures/block/stone.png`** vous dit exactement quel pack sert un fichier et ce qu'il masque.

**Un pack écrit pour la 1.12.2 est lu à travers le portage ascendant.** Voir [Packs écrits pour 1.12.2](02-how-packs-work.md#packs-écrits-pour-1122) ; le journal nomme chaque fichier qu'il a déplacé, laissé de côté ou n'a pas pu reprendre.

## Bonus : ajustements vanilla

*référence*

De petits changements dans le comportement de vanilla, chacun se règle dans la catégorie de configuration `tweaks`.

| Option                 | Défaut  | Rôle                                                                                                                                                                                                                                                     |
| ---------------------- | ------- | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `promptLeafDecay`      | `true`  | `true` : les feuilles qui perdent leur arbre disparaissent en moins d'une seconde. `false` : elles attendent les ticks aléatoires, comme en vanilla                                                                                                      |
| `lenientPaths`         | `true`  | `true` : des chemins peuvent être faits sous un bloc et y restent quand on en place un au-dessus. `false` : un chemin dont on pose un bloc au-dessus redevient de la terre, comme en vanilla                                                             |
| `unbreakableSpawners`  | `false` | `true` : les générateurs de monstres ne peuvent être ni minés ni détruits par une explosion. Le mode créatif les retire toujours. Nécessite un redémarrage. `false` : les générateurs peuvent être minés et détruits par une explosion, comme en vanilla |
| `experimentalWarning`  | `false` | `true` : affiche l'avertissement du jeu sur les réglages expérimentaux quand un monde est créé ou ouvert. `false` : l'avertissement est traité comme si vous aviez cliqué sur continuer                                                                  |
| `privacy`              | `true`  | `true` : désactive la télémétrie du jeu ; voir [Bon à savoir](#bon-à-savoir). `false` : la télémétrie reste au jeu                                                                                                                                       |
| `hideRecipeBookButton` | `false` | `true` : retire le bouton du livre de recettes des écrans d'inventaire et d'établi, et garde le panneau du livre fermé à cet endroit. `false` : le bouton et le panneau fonctionnent comme d'habitude                                                    |
| `darkSplash`           | `true`  | `true` : écran de chargement sombre avec le logo du loader ; l'option Logo monochrome du jeu est mise à `true` pour le prochain démarrage. `false` : l'écran de chargement est dessiné comme le jeu le dessine                                           |

Quatre autres se trouvent dans la catégorie `content` plutôt que dans `tweaks` :

| Option                       | Défaut | Rôle                                                                                                                                                                                   |
| ---------------------------- | ------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cactusMaxHeight`            | `3`    | La hauteur à laquelle pousse le cactus vanilla                                                                                                                                         |
| `caneMaxHeight`              | `3`    | La hauteur à laquelle pousse la canne à sucre vanilla                                                                                                                                  |
| `fluidRules`                 | `true` | `true` : lit `fluid_rules/*.json`, qui attachent des réactions à l'eau et à la lave vanilla. `false` : ces fichiers ne sont pas lus, et l'eau et la lave vanilla n'ont aucune réaction |
| `fluidReactionsPerChunk`     | `16`   | Points de réaction qu'un chunk peut dépenser par tick. Un changement de bloc coûte 1, une fonction 4 et une explosion 16                                                               |
| `fluidReactionsPerDimension` | `256`  | Points de réaction qu'une dimension peut dépenser par tick, sur tous ses chunks                                                                                                        |
| `fluidWatched`               | `4096` | Nombre maximal de contacts de fluide sous surveillance par dimension, pour les réactions retenues par le budget ou revérifiées à intervalle                                            |
| `shovelPaths`                | `true` | `true` : une pelle transforme les blocs marqués `behavesAs` path en chemin, et s'accroupir en rétablit un. `false` : une pelle ne fait pas de chemin à partir de ces blocs             |
| `hoeTilling`                 | `true` | `true` : une houe laboure les blocs marqués `behavesAs` till. `false` : une houe ne laboure pas ces blocs                                                                              |

**Rien de tout cela n'atteint un pack.** Ces options ne changent que le cactus, la canne, les feuilles et les chemins propres à Minecraft. Un bloc que votre pack définit avec `"type": "cane"` porte sa propre section `growth` et pousse à la hauteur que vous lui avez donnée, quoi que l'on installe d'autre.

### Générateurs incassables

*bonus : ajustements vanilla*

`unbreakableSpawners` donne au bloc générateur de monstres les valeurs de la bedrock, une dureté incassable et une résistance aux explosions que rien ne survit. Un joueur ne peut pas en miner un, aussi bonne que soit la pioche, et ni les creepers, ni le TNT, ni une entité de pack qui `explodes` n'en détruira un. Le mode créatif les retire toujours, exactement comme il retire toujours la bedrock, de sorte qu'un auteur de pack n'est jamais enfermé hors de sa propre construction. Cela nécessite un redémarrage, puisque les valeurs du bloc sont fixées lors de son enregistrement.

**C'est le bloc, pas le générateur.** Il n'existe pas d'interrupteur par générateur. L'option modifie `minecraft:spawner` lui-même, donc elle atteint d'un coup tous les générateurs du monde : les structures vanilla qui en placent un, ceux qu'un mod place, et ceux que vos propres packs placent. Un générateur à l'intérieur d'un de vos modèles `.nbt`, placé par une entrée `imprint`, est un bloc générateur ordinaire portant sa propre entité de bloc, donc il est couvert dès que l'option vaut `true`.

## Clés non reprises

*référence*

Ce qu'un pack 1.12.2 peut écrire et que cette version ne lit pas, et pourquoi. Un pack qui en écrit une se charge quand même ; la clé ne fait rien. Une ligne qui dit *pas encore reprise* a été ajoutée à la 1.12.2 après le portage de cette partie et reste à venir. Toutes les autres lignes ne peuvent pas, ou n'ont pas besoin de, passer sur ce moteur. Le tableau est tenu à jour au fil de l'avancée des versions.

`<namespace>/blocks/*.json`

```json
{
  "type": "basic",
  "meta": 0,
  "oreDict": "oreRuby",
  "modelMeta": 0,
  "variants": { "ruby_ore": { "hardness": 3.0 } }
}
```

`<namespace>/biomes/*.json`

```json
{
  "id": 5,
  "baseHeight": 0.2,
  "heightVariation": 0.1
}
```

`<namespace>/dimensions/*.json`

```json
{
  "id": 7,
  "suffix": "_ruby",
  "keepLoaded": true
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "rubicWorld": true,
    "rubicHeightLimit": 512,
    "regionCacheLimit": 64,
    "deepRavines": true,
    "oreVeins": true,
    "readCofhWorldFiles": true,
    "loadingScreenPercent": true,
    "disableOptimizations": true,
    "fixTinkersModelErrors": true,
    "modernChestPlacement": false
  }
}
```

`<namespace>/entities/*.json`

```json
{
  "entity": "minecraft:cow",
  "galacticraft": true
}
```

`<namespace>/overrides/<target>/<name>.json`

```json
{
  "harvestTool": "shears"
}
```

`<namespace>/villagers/*.json`

```json
{
  "careers": ["farmer"]
}
```

`<namespace>/trades/*.json`

```json
{
  "trades": [
    { "profession": "minecraft:farmer", "career": "farmer", "buy": { "item": "minecraft:wheat" }, "sell": { "item": "minecraft:emerald" } }
  ]
}
```

`<namespace>/gamerules/*.json`

```json
{
  "minecraft:overworld": { "gameLoopFunction": "mypack:tick" }
}
```

`<namespace>/biomes/*.json`

```json
{
  "placement": { "villageSpawn": true }
}
```

`<namespace>/worldtemplates/*.json`

```json
{
  "settings": {
    "oreDictionary": true,
    "disableOverrides": false,
    "tolerateMissingInAdvancements": true,
    "terrainWorldTypes": ["default"],
    "terrainWorldTypesAreBlacklist": false,
    "pregenKeepLoaded": true,
    "pregenPauseAbove": 90,
    "pregenMillisPerRound": 50,
    "pregenRelightSays": "Relighting",
    "hurryWritesAbove": 100,
    "rubicWorldDimensions": ["minecraft:overworld"],
    "rubicWorldDimensionsAreBlacklist": false,
    "verticalCubeLoadDistance": 8,
    "cubeGCInterval": 20,
    "cubeGenMillisPerRound": 20,
    "cubesSentPerTick": 25
  }
}
```

| Clé                                                                                                                                                                 | Où                                                                                                  | Pourquoi                                                                                                                                                                                                                                                                                                                                                                                                          |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------- | --------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `meta`                                                                                                                                                              | blocs, objets, worldgen, drops de blocs                                                             | Les ids ne portent plus de métadonnées depuis l'aplatissement. Le portage fait passer chaque `name:meta` par les correcteurs de données du jeu et supprime la clé                                                                                                                                                                                                                                                 |
| `oreDict`                                                                                                                                                           | blocs, objets, four, combustibles, filtres de stockage d'entité                                     | Le dictionnaire de minerais a disparu. Le portage le convertit en `tags` sur les tags de convention, et celui d'un combustible ou d'une entrée de filtre de stockage en `tag`                                                                                                                                                                                                                                     |
| `galacticraft`                                                                                                                                                      | variantes d'entité                                                                                  | Il n'existe pas de Galacticraft pour cette version. L'équivalent pour Ad Astra est l'objet `adastra` d'une variante et le bloc `adastra` d'une dimension, voir [Fusées Ad Astra](05-creatures-and-hazards.md#fusées-ad-astra) et [Planètes Ad Astra](06-the-world-1.md#planètes-ad-astra)                                                                                                                         |
| `oreDictionary`                                                                                                                                                     | réglages                                                                                            | Le dictionnaire de minerais a disparu, donc il ne reste aucun fichier de dictionnaire de minerais à désactiver. Les tags font son travail, et le portage les écrit d'après les `oreDict` d'un pack                                                                                                                                                                                                                |
| `modelMeta`                                                                                                                                                         | blocs                                                                                               | Les modèles sont générés par variante, donc il n'y a pas de métadonnées pour les associer                                                                                                                                                                                                                                                                                                                         |
| `disableOverrides`, `tolerateMissingInAdvancements`                                                                                                                 | réglages                                                                                            | Un pack de données remplace une recette ou un progrès vanilla en en fournissant un sous le même nom                                                                                                                                                                                                                                                                                                               |
| noms d'objets `#CONSTANT`                                                                                                                                           | recettes                                                                                            | Les constantes de recette vivaient dans le `_constants.json` d'un mod 1.12.2, qu'aucun pack ne contient et qu'aucun mod de cette version n'a. Nommez l'objet ou le tag que la constante désignait                                                                                                                                                                                                                 |
| `harvestTool` autre que `pickaxe`, `axe`, `shovel`, `hoe` et `sword`                                                                                                | surcharges de propriétés                                                                            | Ici, les outils minent d'après des tags de blocs, et seuls ces cinq en ont un. Une classe d'outil inventée par un mod 1.12.2 n'a pas de tag à écrire, donc les outils du bloc sont laissés tels quels et le journal l'indique                                                                                                                                                                                     |
| `careers`                                                                                                                                                           | villageois                                                                                          | Il n'y a plus de carrières depuis la 1.14, donc chaque carrière devient un fichier de villageois à part                                                                                                                                                                                                                                                                                                           |
| `career`                                                                                                                                                            | échanges, entités                                                                                   | Pas de carrières ; nommez le métier lui-même. Un échange qui nomme un métier vanilla de la 1.12.2 avec sa carrière va au métier que cette carrière est devenue                                                                                                                                                                                                                                                    |
| `gameLoopFunction`                                                                                                                                                  | règles de jeu                                                                                       | La règle de jeu a disparu ; le tag de fonction `#minecraft:tick` exécute une fonction à chaque tick, et le portage en écrit un                                                                                                                                                                                                                                                                                    |
| `id`                                                                                                                                                                | biomes, dimensions                                                                                  | Les biomes et les dimensions sont connus par leur identifiant de ressource, jamais par un numéro                                                                                                                                                                                                                                                                                                                  |
| `suffix`, `keepLoaded`                                                                                                                                              | dimensions                                                                                          | Le dossier de sauvegarde suit le nom de la dimension. Seul l'Overworld a des chunks de point d'apparition, donc une dimension qui doit rester chargée prend un `forceload`                                                                                                                                                                                                                                        |
| `baseHeight`, `heightVariation`                                                                                                                                     | biomes                                                                                              | La hauteur du terrain relève des réglages de bruit, pas du biome                                                                                                                                                                                                                                                                                                                                                  |
| `placement.villageSpawn`                                                                                                                                            | biomes                                                                                              | Les villageois viennent avec la structure du village elle-même                                                                                                                                                                                                                                                                                                                                                    |
| `rubicWorld`, `rubicWorldDimensions`, `rubicWorldDimensionsAreBlacklist`, `verticalCubeLoadDistance`, `cubeGCInterval`, `cubeGenMillisPerRound`, `cubesSentPerTick` | mondes rubic                                                                                        | Le monde rubic était la façon de la 1.12.2 de dépasser un monde de 256 blocs. Ici, les `minHeight` et `maxHeight` d'une dimension fixent sa taille et le système de chunks la diffuse en continu                                                                                                                                                                                                                  |
| `rubicHeightLimit`                                                                                                                                                  | mondes rubic                                                                                        | Le plafond de hauteur du monde rubic a disparu avec lui ; les `minHeight` et `maxHeight` d'une dimension fixent sa taille à la place, sans plafond séparé à relever                                                                                                                                                                                                                                               |
| `regionCacheLimit`                                                                                                                                                  | mondes rubic                                                                                        | Son cache des fichiers de région ouverts propres à un monde rubic a disparu avec le monde rubic ; le système de chunks d'ici gère ses propres fichiers                                                                                                                                                                                                                                                            |
| `deepRavines`, `oreVeins`                                                                                                                                           | le monde profond                                                                                    | Le terrain du moteur descend déjà sous y 0, avec ses propres ravins et de grands filons de minerai                                                                                                                                                                                                                                                                                                                |
| un `fixedBiome` numéroté au-dessus de 39 dans un `generatorOptions` personnalisé                                                                                    | réglages                                                                                            | Il nomme un biome que cette version ne peut pas associer                                                                                                                                                                                                                                                                                                                                                          |
| `terrainWorldTypes`, `terrainWorldTypesAreBlacklist`                                                                                                                | réglages                                                                                            | Les types de monde sont ici des préréglages de monde, et un modèle de monde nomme le sien                                                                                                                                                                                                                                                                                                                         |
| `lake` et `dungeon` dans un texte superflat                                                                                                                         | réglages, dimensions                                                                                | Le jeu n'a plus de lacs d'eau depuis la 1.18, et seul le waterLakeChance de l'Overworld les ramène. Les donjons d'un monde plat viennent avec `decoration` et non seuls                                                                                                                                                                                                                                           |
| `inherit` comme source `biomes` d'une dimension `flat` ou `void`                                                                                                    | dimensions                                                                                          | Un générateur plat ne contient qu'un seul biome, donc une telle dimension prend celui que nomme son texte superflat, ou plains                                                                                                                                                                                                                                                                                    |
| la dimension d'un autre mod créée en code dans `flatBedrockDimensions` ou `voidWorldDimensions`                                                                     | réglages                                                                                            | La bedrock et le vide sont écrits dans le préréglage de monde généré, dans les fichiers de dimension du pack et, pour une dimension qu'un autre mod définit dans un fichier de dimension sous `data/<espace>/dimension`, dans un remplacement généré de ce fichier. Une dimension qu'un autre mod crée en code est hors d'atteinte : RDPL journalise un avertissement avec son nom et laisse son terrain tel quel |
| le type de monde d'un mod, ou `debug_all_block_states`, comme `worldType`                                                                                           | réglages                                                                                            | Les types de monde sont désormais des préréglages de monde, et le monde façonné est construit sur le bruit par défaut du jeu, les grands biomes, l'amplifié ou le plat. Un monde de débogage n'a pas de terrain à façonner                                                                                                                                                                                        |
| `pregenKeepLoaded`, `pregenPauseAbove`, `pregenMillisPerRound`, `pregenRelightSays`, `hurryWritesAbove`                                                             | prégénération                                                                                       | Elles réglaient l'écriveur de chunks et la passe de recalcul de lumière de la 1.12.2. Le système de chunks d'ici éclaire le terrain à mesure qu'il le crée et écrit selon son propre calendrier                                                                                                                                                                                                                   |
| `readCofhWorldFiles`                                                                                                                                                | réglages                                                                                            | CoFH World et son propre format de fichier n'existent pas sur ce moteur. Traduire ces fichiers en un pack, comme la 1.12.2 le recommandait déjà, reste la façon de passer                                                                                                                                                                                                                                         |
| `name:meta` dans `villagePathLamp*`                                                                                                                                 | villages                                                                                            | Les ids ne portent pas de métadonnées, donc un bloc de lampe s'écrit avec son état entre crochets, et les données de bloc entre accolades se lisent toujours                                                                                                                                                                                                                                                      |
| `harvestTool` nommant `shears` ou une classe d'outil moddée                                                                                                         | blocs                                                                                               | Un outil lit ici des tags de blocs, pas un nom de classe, donc rien ne répond à un tel nom. Nommez le tag de blocs propre à l'outil moddé dans les `tags` de la variante                                                                                                                                                                                                                                          |
| l'étiquette d'onglet d'un autre mod dans `creativeTab`                                                                                                              | blocs, objets, fluides                                                                              | Un onglet est désormais connu par son id, donc une étiquette seule est lue comme un onglet propre au pack. Nommez l'onglet du mod par son id, comme `modid:main`                                                                                                                                                                                                                                                  |
| `modernChestPlacement`                                                                                                                                              | ajustements vanilla                                                                                 | Le jeu apparie les coffres ainsi depuis la 1.13 : un coffre ne rejoint un coffre simple à côté de lui que si les deux regardent dans la même direction, et s'accroupir le garde simple                                                                                                                                                                                                                            |
| `loadingScreenPercent`                                                                                                                                              | réglages                                                                                            | L'écran de chargement du monde du jeu indique déjà quelle part de la zone d'apparition est prête                                                                                                                                                                                                                                                                                                                  |
| `disableOptimizations`                                                                                                                                              | réglages                                                                                            | Elle désactivait les optimisations de prégénération et de génération de la 1.12.2, écrites pour ce moteur et sans équivalent ici                                                                                                                                                                                                                                                                                  |
| `fixTinkersModelErrors`                                                                                                                                             | réglages                                                                                            | Elle faisait taire les erreurs de modèle que les versions 1.12.2 de Tinkers' Construct et de Construct's Armory journalisaient pour chaque outil, pièce et pièce d'armure. Le correctif s'insérait dans ces versions, donc il n'y a rien sur quoi il puisse agir ici                                                                                                                                              |
| critères `achievement.`                                                                                                                                             | score, fonctions                                                                                    | Les succès sont devenus des progrès, qui ne tiennent aucun score à compter. Un critère `stat.` est lu comme la statistique qu'il est devenu                                                                                                                                                                                                                                                                       |
| `toggledownfall`, `stats`                                                                                                                                           | fonctions                                                                                           | Les commandes ont disparu. `weather` nomme la météo à définir, et `execute store` conserve le résultat d'une commande                                                                                                                                                                                                                                                                                             |
| `gamerule gameLoopFunction`, et une règle de jeu inventée par un pack                                                                                               | fonctions                                                                                           | Le jeu décide quelles règles de jeu existent. Le portage convertit le `gameLoopFunction` d'un fichier de règles de jeu en tag `#minecraft:tick`, mais une ligne de commande qui le définit est conservée pour que vous la retiriez                                                                                                                                                                                |
| un nom avec la valeur de donnée `-1` ou `*` devenu plusieurs blocs ou objets                                                                                        | fonctions : `clear`, `testforblock`, `execute ... detect`, `fill ... replace`, `clone ... filtered` | Un test nomme désormais un seul bloc ou objet. Nommez celui qui est visé, ou un tag comme `#minecraft:wool`                                                                                                                                                                                                                                                                                                       |
| un état de bloc écrit en paires `name=value` qui n'est pas l'état 1.12.2 complet du bloc, et une valeur de donnée sur le bloc ou l'objet d'un autre mod             | fonctions                                                                                           | Les correcteurs de données ne connaissent que les états 1.12.2 complets, et les métadonnées d'un autre mod n'ont pas de nom aplati vers lequel aller                                                                                                                                                                                                                                                              |
| les particules `footstep` et `take`, `locate Temple`, `spreadplayers` avec plus d'une cible                                                                         | fonctions                                                                                           | Les particules ont disparu, un temple est désormais quatre structures, et `spreadplayers` prend un seul argument de cible                                                                                                                                                                                                                                                                                         |

[Sommaire](../../HOWTO.md#français) · [← Précédent](10-other-mods.md)
