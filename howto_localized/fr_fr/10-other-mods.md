[Sommaire](../../HOWTO.md#français) · [← Précédent](09-control-2.md) · [Suivant →](11-reference.md)

# Autres mods

## Intégration de Blast Plaster

*autres mods*

`<namespace>/blastplaster/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers se cumulent.

Blast Plaster gère le comportement après une explosion : réparation des cratères bloc par bloc, abattage tenant compte des arbres, contrôle des drops. Seul, il lit une unique configuration globale. Piloté depuis un pack, il répond **par dimension**, et le pack fournit la décision au lieu de demander aux joueurs de modifier une configuration. Sans fichiers de pack, ou sans Blast Plaster installé, rien ici ne fait quoi que ce soit, et le dossier est ignoré avec une ligne dans le journal.

Les clés écrites en haut du fichier s'appliquent partout ; un bloc `dimensions` les remplace pour une dimension, par id. Tout ce qu'un pack ne nomme jamais garde ce que dit la configuration propre à Blast Plaster, de sorte qu'un pack définit les quelques clés qui l'intéressent et laisse le reste tranquille.

Toutes les clés, montrées d'un coup. Un vrai fichier n'écrit que celles dont il a besoin.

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

`explosionMode` est l'interrupteur principal : `HEAL` restaure le cratère avec le temps, `EJECT_DROPS` laisse le trou et fait tomber environ un tiers des blocs (comportement vanilla), `VISUAL_TOSS` laisse le trou et ne fait rien tomber. Piloté par un pack, la valeur par défaut est `EJECT_DROPS` (et non le `HEAL` de Blast Plaster), de sorte qu'une installation non configurée se comporte comme vanilla.

| Clé                                                                                                         | Valeur                               | Rôle                                                                                                                                                                                                                                                                                                                                                                 |
| ----------------------------------------------------------------------------------------------------------- | ------------------------------------ | -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `explosionMode`                                                                                             | `HEAL`, `EJECT_DROPS`, `VISUAL_TOSS` | Ce qui se passe après la détonation                                                                                                                                                                                                                                                                                                                                  |
| `healCreepers`, `healNonPlayerTNT`, `healWither`, `healAll`                                                 | vrai ou faux                         | `true` : ces explosions sont prises en charge. `false` : elles sont laissées de côté                                                                                                                                                                                                                                                                                 |
| `processPlayerIgnitedTNT`                                                                                   | vrai ou faux                         | `true` : le TNT allumé par un joueur est pris en charge avec le reste. `false` : il est laissé de côté                                                                                                                                                                                                                                                               |
| `customEntitiesToHeal`                                                                                      | liste de noms d'entités              | Les explosions venant d'autres mods, nommées sous la forme `modid:entity`                                                                                                                                                                                                                                                                                            |
| `healFullTrees`                                                                                             | vrai ou faux                         | `true` : un arbre entamé par une explosion est pris ou restauré en entier. `false` : il est cisaillé                                                                                                                                                                                                                                                                 |
| `maxTreeSize`                                                                                               | nombre                               | Le plus grand nombre de blocs qu'un arbre peut revendiquer avant d'être laissé tranquille                                                                                                                                                                                                                                                                            |
| `minimumTicksBeforeHeal`, `randomTickVar`                                                                   | nombres                              | Combien de temps avant que la réparation commence, et à quel point son rythme est irrégulier                                                                                                                                                                                                                                                                         |
| `overrideBlocks`                                                                                            | vrai ou faux                         | `true` : la réparation écrase ce qui a été construit depuis dans le trou. `false` : la réparation laisse en place ce qui a été construit depuis                                                                                                                                                                                                                      |
| `enableFakeTossedBlocks`                                                                                    | vrai ou faux                         | `true` : les débris qui jaillissent de l'explosion. `false` : aucun débris ne jaillit                                                                                                                                                                                                                                                                                |
| `enableExplosionFlash`                                                                                      | vrai ou faux                         | `true` : l'éclair lumineux au moment de l'explosion. `false` : aucun éclair                                                                                                                                                                                                                                                                                          |
| `explosionFlashDuration`, `explosionFlashLightLevel`, `explosionFlashParticleCount`, `explosionFlashPulses` | nombres                              | La durée de l'éclair, son intensité lumineuse, le nombre de particules qu'il projette et le nombre de fois qu'il pulse                                                                                                                                                                                                                                               |
| `enableExplosionSmoke`                                                                                      | vrai ou faux                         | `true` : la colonne de fumée qui suit. `false` : aucune fumée                                                                                                                                                                                                                                                                                                        |
| `explosionSmokeDuration`, `explosionSmokeParticleCount`                                                     | nombres                              | La durée pendant laquelle la fumée persiste et son épaisseur                                                                                                                                                                                                                                                                                                         |
| `playerTNTAlwaysDrops`, `playerTNTDropFullBlocks`                                                           | vrai ou faux                         | `playerTNTAlwaysDrops` `true` : le TNT d'un joueur fait toujours tomber de vrais objets et retire les blocs, quel que soit le mode d'explosion ; `false` : il suit le mode. `playerTNTDropFullBlocks` `true` : ces drops sont les blocs entiers, comme avec le toucher de soie ; `false` : les drops normaux des blocs                                               |
| `enableDropSuppression`, `dtSpecialDrops`                                                                   | vrai ou faux                         | `enableDropSuppression` `true` : dans les modes de réparation et de projection, aucun objet parasite (graines, bâtons, lianes) n'apparaît lors d'une explosion ; `false` : ils peuvent apparaître. `dtSpecialDrops` `true` : les blocs de Dynamic Trees ne font tomber que la bûche simple de l'arbre et des bâtons ; `false` : les objets complets de Dynamic Trees |
| `preventMobDrops`                                                                                           | vrai ou faux                         | `true` : les mobs tués par une explosion ne font pas tomber leur butin. `false` : ils le font quand même                                                                                                                                                                                                                                                             |
| `blockConversions`                                                                                          | liste de règles                      | En quoi un bloc soufflé se transforme au lieu de revenir tel qu'il était, de sorte qu'une construction s'use d'un cran à chaque explosion                                                                                                                                                                                                                            |

`blockConversions` décide en quoi un bloc soufflé se transforme au lieu de revenir tel qu'il était. Une règle se lit `<source>=<résultat>[@chance]` : la source est un id de bloc, ou un tag de blocs précédé de `#` ; le résultat est un id de bloc, ou `nothing` pour laisser l'espace vide ; la chance va de 0.0 à 1.0 et vaut 1.0 par défaut. La première règle qui correspond l'emporte, donc les règles précises passent avant les règles larges, et un bloc qui est déjà le résultat d'une règle n'est jamais converti de nouveau — un mur perd un cran à chaque explosion au lieu de s'éroder jusqu'à disparaître.

**Apparence entièrement vanilla :** `EJECT_DROPS` avec `healFullTrees`, `enableFakeTossedBlocks`, `enableExplosionFlash`, `enableExplosionSmoke`, `preventMobDrops` et `playerTNTAlwaysDrops` tous à `false`. Chaque clé peut être définie par dimension.

**Les clients vanilla** ne voient rien d'inhabituel. L'éclair est la seule fonctionnalité qui place un bloc, donc avec `vanillaClients` à `true` il est forcément désactivé ; tout le reste n'est que particules et objets qu'un client ordinaire comprend.

Ne sont pas des clés de pack : la journalisation de débogage de Blast Plaster et son appariement bûche-feuilles (l'identification des arbres doit avoir une seule réponse pour tout le jeu). Les deux restent dans la configuration propre à Blast Plaster.

## Fichiers de visualisation

*autres mods*

`data/<namespace>/viewer/*.json` (client RDPL)

Le nom du fichier est libre, seul le dossier est lu, et plusieurs fichiers se cumulent. Un fichier de visualisation change ce que le visualiseur de recettes affiche sans changer le jeu : il ajoute des pages de description, cache des objets, des fluides, des recettes et des catégories entières, ajoute des piles d'objets, distingue les variantes d'un objet, désigne des catalyseurs et regroupe des objets en groupes. Il fonctionne avec JEI, REI et EMI, et ne fait rien sans l'un d'eux ; le tableau après les clés dit ce que lit chaque visualiseur.

```json
{
  "info": [ { "items": ["mypack:rune_blade"], "text": "mypack.info.rune_blade" } ],
  "hide_recipes": { "names": ["minecraft:crafting_table"], "types": ["minecraft:fuel"] },
  "add_items": ["minecraft:diamond_sword{tier:2}"],
  "hide_items": ["minecraft:bedrock", "#c:ingots/copper"],
  "hide_fluids": ["lava"],
  "subtypes": { "minecraft:diamond_sword": ["tier"] },
  "catalysts": [ { "category": "minecraft:smelting", "items": ["mypack:forge"] } ],
  "remove_catalysts": [ { "category": "minecraft:smelting", "items": ["minecraft:furnace"] } ],
  "hide_info": ["minecraft:clay"],
  "category_order": ["minecraft:smelting", "minecraft:crafting"],
  "add_fluids": ["minecraft:water"],
  "hide_ingredients": [ { "type": "mezz.jei.api.neoforge.NeoForgeTypes.FLUID_STACK", "entries": ["minecraft:lava"] } ],
  "groups": [ { "id": "mypack:runes", "name": "mypack.group.runes", "items": ["mypack:rune_blade"] } ]
}
```

| Clé                | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                |
| ------------------ | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `requires`         | Mods, espaces de noms ou options `config:` qui doivent être présents, comme dans tout fichier de pack                                                                                                                                                                                                                                                                                                                                                                                               |
| `info`             | Chaque entrée liste `items` et un `text`. Le texte est une clé de langue, traduite depuis `assets/<namespace>/lang` du pack quand la page est dessinée. Un objet écrit `#nom` désigne tous les objets de ce tag d'objets                                                                                                                                                                                                                                                                            |
| `hide_recipes`     | Les clés d'un sélecteur de recette (`names`, `namespaces`, `regex`, `inputs`, `outputs`, `groups`, `paths`, `match`) cachent les recettes de fabrication par id ; les autres recettes sont cachées par leur catégorie. `types` liste des ids comme `minecraft:fuel` et cache chacun avec ses recettes ; le tableau après les clés dit quel type d'id prend chaque visualiseur. Un id qu'aucun plugin chargé n'enregistre est journalisé et la catégorie reste affichée comme avant                  |
| `add_items`        | Piles d'objets ajoutées à la liste d'objets, écrites comme un id d'objet avec un `{nbt}` facultatif, comme `minecraft:diamond_sword{tier:2}` ; le NBT devient donnée d'objet, et les clés qu'aucun composant du jeu ne couvre sont gardées comme donnée personnalisée. JEI montre une entrée par objet, donc une pile qui ne diffère de l'objet nu que par la donnée personnalisée n'apparaît que si `subtypes` nomme ces clés pour son objet. Un objet inconnu est journalisé et ignoré            |
| `hide_items`       | Objets cachés de la liste d'objets. Les noms s'écrivent comme dans `names` d'un fichier désactivé, et `#nom` désigne un tag d'objets. Les objets restent dans le jeu                                                                                                                                                                                                                                                                                                                                |
| `hide_fluids`      | Fluides cachés dans JEI, par id de fluide comme `minecraft:lava` ; un nom sans espace de noms est lu comme `minecraft`. Un nom qui n'est pas un fluide enregistré est journalisé et ignoré                                                                                                                                                                                                                                                                                                          |
| `subtypes`         | Un objet qui associe un id d'objet à une liste de clés de donnée personnalisée de premier niveau. Les piles de cet objet dont les valeurs listées diffèrent ont leurs propres entrées et leurs propres recherches de recettes dans JEI                                                                                                                                                                                                                                                              |
| `catalysts`        | Chaque entrée nomme un id de `category` JEI et les `items` affichés comme catalyseurs, pour que la page de recette de cette catégorie les montre et qu'une recherche sur eux trouve la catégorie                                                                                                                                                                                                                                                                                                    |
| `groups`           | Chaque entrée porte un `id`, un `name` qui est une clé de langue, et des `items` écrits comme dans `hide_items`. REI les affiche en entrées repliables dans la liste d'objets. JEI et EMI n'ont pas d'API pour les groupes d'objets, donc un fichier qui les liste est journalisé et les groupes ne sont pas montrés                                                                                                                                                                                |
| `remove_catalysts` | Chaque entrée nomme une catégorie JEI par son id dans `category`, propre au visualiseur comme `minecraft:smelting`, et les `items` retirés de ses catalyseurs, quel que soit le mod qui les a ajoutés ; la catégorie reste. Les noms s'écrivent comme dans `hide_items`. Un id qu'aucun plugin n'enregistre ne correspond à rien                                                                                                                                                                    |
| `hide_info`        | Objets écrits comme dans `hide_items`. Chaque page de description de la catégorie d'information de JEI qui en liste un est masquée, quel que soit le mod qui l'a ajoutée                                                                                                                                                                                                                                                                                                                            |
| `category_order`   | Ids de catégories propres au visualiseur, comme `minecraft:smelting`. Les catégories listées passent en premier, dans cet ordre, et les autres suivent dans leur ordre habituel. Les fichiers s'empilent dans l'ordre de chargement                                                                                                                                                                                                                                                                 |
| `add_fluids`       | Fluides ajoutés à la liste des ingrédients par id de fluide, comme `minecraft:water`, à raison de 1000 mB chacun. Un nom sans espace de noms est lu comme `minecraft`. Un id qui n'est pas un fluide enregistré est journalisé et ignoré                                                                                                                                                                                                                                                            |
| `add_ingredients`  | Chaque entrée a un `type` et des `entries`. Le type est un champ statique JEI écrit `package.Class.FIELD`, comme `mezz.jei.api.constants.VanillaTypes.ITEM_STACK`, ou un id de type REI ou EMI comme `minecraft:item` ou `minecraft:fluid`. Les entrées sont des ids de registre, avec `*` final pour préfixe. Seuls reviennent les ingrédients masqués par un fichier de visualisation au même chargement, jamais ceux d'un autre mod ; un type ou une entrée introuvable est journalisé et ignoré |
| `hide_ingredients` | Mêmes entrées que `add_ingredients` ; les ingrédients correspondants sont masqués du visualiseur. Ils restent dans le jeu. Un type de fluide JEI est `mezz.jei.api.neoforge.NeoForgeTypes.FLUID_STACK` avec l'id de chaque fluide, comme `minecraft:lava`                                                                                                                                                                                                                                           |

Ce que lit chaque visualiseur :

| Clé                | JEI                                         | REI                                                                                                                                                               | EMI                                                                                                                                                |
| ------------------ | ------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------------------------------------------------------------------------------------------------------- |
| `info`             | oui                                         | oui                                                                                                                                                               | oui                                                                                                                                                |
| `hide_recipes`     | oui, `types` prend des ids de catégorie JEI | oui, `types` prend des ids de type de recette ou des ids de catégorie REI ; un id vanilla JEI comme `minecraft:fuel` correspond à `minecraft:plugins/fuel` de REI | oui, pour les recettes du gestionnaire de recettes du jeu, par les clés du sélecteur ou par `types` ; `types` prend aussi des ids de catégorie EMI |
| `add_items`        | oui                                         | oui                                                                                                                                                               | oui                                                                                                                                                |
| `hide_items`       | oui                                         | oui                                                                                                                                                               | oui                                                                                                                                                |
| `hide_fluids`      | oui                                         | oui                                                                                                                                                               | oui                                                                                                                                                |
| `subtypes`         | oui                                         | oui                                                                                                                                                               | oui                                                                                                                                                |
| `catalysts`        | oui                                         | oui                                                                                                                                                               | oui, `category` prend un id de catégorie EMI                                                                                                       |
| `groups`           | non                                         | oui, sous forme d'entrées repliables                                                                                                                              | non, journalisé comme non pris en charge                                                                                                           |
| `remove_catalysts` | oui                                         | oui                                                                                                                                                               | oui, appliqué après l'enregistrement de tous les plugins, donc un poste de travail qu'un mod ajoute plus tard reste                                |
| `hide_info`        | oui                                         | oui                                                                                                                                                               | oui                                                                                                                                                |
| `category_order`   | oui                                         | oui, placé en premier dans l'ordre des catégories de REI pour la session ; REI ne le sauvegarde dans sa propre config que lorsque REI sauvegarde                  | oui                                                                                                                                                |
| `add_fluids`       | oui                                         | oui                                                                                                                                                               | oui                                                                                                                                                |
| `add_ingredients`  | même chose que `hide_ingredients`           | même chose que `hide_ingredients` ; un ajout l'emporte sur un masquage de la même entrée                                                                          | même chose que `hide_ingredients`                                                                                                                  |
| `hide_ingredients` | oui                                         | oui, type `minecraft:item` ou `minecraft:fluid` ou tout id de type d'entrée REI                                                                                   | oui pour les objets et les fluides ; tout autre type est journalisé et ignoré                                                                      |

Les fichiers sont lus à chaque démarrage du visualiseur, donc un changement n'apparaît qu'après son redémarrage.

---

[Sommaire](../../HOWTO.md#français) · [← Précédent](09-control-2.md) · [Suivant →](11-reference.md)
