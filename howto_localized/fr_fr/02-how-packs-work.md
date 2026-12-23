[Sommaire](../../HOWTO.md#français) · [← Précédent](01-getting-started.md) · [Suivant →](03-blocks-and-items-1.md)

# Fonctionnement des packs

## Fonctionnement des définitions

*fonctionnement des packs*

À côté des dossiers qui surchargent des fichiers, il existe des dossiers qui décrivent de nouvelles choses. Un fichier de définition regroupe un ou plusieurs éléments d'un même genre sous `variants`, et chaque clé à l'intérieur de `variants` est un nom de registre : `data/mypack/blocks/ore.json` contenant une variante appelée `ruby_ore` enregistre `mypack:ruby_ore`. Le nom du fichier n'est qu'un regroupement et rien de plus ; un fichier peut contenir un seul bloc ou une douzaine qui partagent leurs réglages.

L'enregistrement se fait à la priorité la plus basse que le loader propose, donc si un vrai mod enregistre le même nom, le mod l'emporte et votre fichier est ignoré. Rien ici ne peut remplacer un mod.

Quand deux packs définissent le même id, le dernier pack dans l'ordre de chargement l'emporte, et le journal indique lequel il a remplacé. Les noms d'équipe et d'objectif de score font exception : le premier est conservé et le journal signale le second comme une erreur.

**Où se situe la limite.** Tout ce qui requiert une entité de bloc propre, un écran, un inventaire ou une logique par tick propre exige un vrai mod, à une exception près : le type [conteneur](03-blocks-and-items-1.md#conteneurs), qui possède son propre inventaire et son propre écran. Tout ce qui reste en deçà est permis.

### Votre namespace est votre mod

*fonctionnement des définitions*

Le namespace que vous choisissez est, à toutes fins pratiques, un id de mod. Rien n'est chargé comme un mod et il n'apparaît jamais dans la liste des mods, mais tout ce qui lit un id de mod lit le vôtre :

- Les noms de registre sont `mypack:ruby_ore`, exactement comme ceux d'un mod, et ils sont écrits dans chaque monde sauvegardé qui les contient.
- Les listes blanches de minerais, de biomes et de recettes des `settings` d'un modèle de monde le reconnaissent, donc `"oreWhitelist": ["mypack"]` conserve vos minerais et bloque ceux de tous les autres.
- `/rdpl which`, `/rdplserver oregen` et les rapports regroupent tous par lui.
- JEI, les tags et les recherches des autres mods le voient de la même façon.

Choisissez donc un nom dès le départ et ne le changez jamais. Renommer un namespace rend orphelin tout ce qui est déjà placé dans un monde, comme lorsqu'un mod change d'id ; c'est ce que `registry_remap` sert à réparer.

Cela fonctionne dans les deux sens : `requires` accepte un namespace de pack aussi bien qu'un id de mod installé, donc un pack peut dépendre d'un autre et être ignoré s'il n'est pas installé.

Un mod ou un pack nommé dans `requires` qui n'est pas installé fait ignorer la définition : une ligne est écrite dans `logs/rdpl.log` pour nommer ce qui manquait, et le jeu continue. Si un bloc attendu n'est pas dans l'onglet créatif, cette ligne du journal est le premier endroit où regarder.

`requires` n'accepte que des ids nus. Il n'existe aucune syntaxe d'intervalle de versions, donc il peut dire qu'un mod doit être présent mais pas quelle version.

L'id du mod lui-même, `resourcedatapackloader`, est réservé. Définir du contenu sous cet id est ignoré et consigné, car cela revendiquerait la propriété de choses que ce mod enregistre. Surcharger les assets propres à ce mod reste permis ; seul y enregistrer du contenu ne l'est pas.

Chaque tableau ci-dessous suit les conventions de [Lire les tableaux](01-getting-started.md#lire-les-tableaux).

La plupart des définitions acceptent aussi `requires`, une liste d'ids de mods ou de namespaces de packs qui doivent être présents, faute de quoi le fichier est ignoré.

### Options de pack

*fonctionnement des définitions*

Toutes les clés qu'accepte un fichier d'options :

```json
{
  "hide": false,
  "enableTestingContent": true,
  "enableLoserBlocks": {
    "default": false,
    "hide": true,
    "description": "Registers the loser blocks"
  },
  "stages": {
    "provider": "tags"
  }
}
```

| Clé                          | Requis | Valeur               | Défaut                       | Rôle                                                                                                                                                                                                                          |
| ---------------------------- | ------ | -------------------- | ---------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| un nom d'option              | oui    | booléen, ou un objet |                              | `true` ou `false` est la valeur par défaut de l'option : `true` la démarre activée, `false` la démarre désactivée. Un objet porte les trois clés ci-dessous                                                                   |
| `hide` au niveau supérieur   | non    | booléen              | `false`                      | `true` garde les options de ce pack hors de l'écran des options et du fichier généré, tout en continuant de conditionner le contenu à leurs valeurs par défaut. `false` les affiche comme d'habitude dans l'écran des options |
| `default`                    | oui    | booléen              |                              | La valeur de l'option jusqu'à ce que l'utilisateur la change : `true` la démarre activée, `false` la démarre désactivée. Un objet sans `default` booléen est ignoré, avec un avertissement                                    |
| `hide` dans une option       | non    | booléen              | `false`                      | `true` masque cette seule option, qui ne peut donc pas être basculée et reste à sa valeur par défaut. `false` l'affiche dans l'écran des options, où elle peut être basculée                                                  |
| `description`                | non    | texte                | aucun                        | Affichée sous le nom de l'option dans l'écran des options                                                                                                                                                                     |
| `stages` au niveau supérieur | non    | objet                | `{"provider": "gamestages"}` | Pas une option : elle choisit où vivent les stages. `provider` vaut `gamestages` ou `tags` ; voir le paragraphe ci-dessous                                                                                                    |

Un pack peut contenir un dossier `config` à côté de ses `assets` et `data`, avec des fichiers JSON d'options vrai/faux et leurs valeurs par défaut :

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

Un fichier portant `"hide": true` au niveau supérieur garde les options de ce pack hors de l'écran des options et du fichier généré, tout en continuant de conditionner le contenu à leurs valeurs par défaut. Deux cas le demandent : le contenu qui n'est pas prêt à être publié, et les packs modèles, où les options sont une mécanique qui tient les définitions ensemble plutôt qu'un choix que quelqu'un devrait faire. Retirez la clé pour les publier. Cela marche aussi option par option : `"hide": true` dans l'objet d'une option masque celle-là seule, de sorte qu'un pack terminé peut porter un interrupteur pour du contenu inachevé, ou une barrière de modèle, sans que ni l'un ni l'autre n'apparaisse :

    { "enablePackB": { "default": false, "hide": true } }

Comme une option masquée ne peut pas être basculée, celle qui est masquée avec `true` par défaut est de fait forcée à `true`, pour du contenu qui doit rester relié par la mécanique des options mais n'est pas un choix.

Une option peut aussi être un objet portant une description, affichée sous son nom dans l'écran des options :

    { "enableTestingContent": { "default": true, "description": "Registers the test blocks and items" } }

L'objet `stages` de premier niveau n'est pas lu comme une option. Il décide ce que sont les stages sur lesquels `hasStage`, `addStage`, `removeStage` et les conditions de stage agissent. `gamestages`, la valeur par défaut, en fait des stages GameStages lorsque GameStages est installé, de sorte que les commandes de GameStages et les vérifications de stage des autres mods les voient aussi. `tags`, ou un jeu sans GameStages, en fait des tags sur le joueur. Le premier pack qui définit `provider` décide : un pack ultérieur qui en nomme un autre est journalisé puis ignoré, de même qu'une valeur inconnue. Le pack racine n'est pas lu pour ce réglage.

Au lancement, les fichiers d'options du pack deviennent un vrai fichier de configuration appartenant à l'utilisateur, nommé d'après le pack, `rdploader/config/PackA.json`, créé avec les valeurs par défaut du pack et fusionné lors des mises à jour du pack, de sorte que les nouvelles options arrivent sans toucher à ce que l'utilisateur a déjà réglé. Les changements s'appliquent au prochain démarrage du jeu, sauf pour une option que seules lisent les [entrées de langue conditionnelles](04-crafting-loot-and-trade.md#entrées-de-langue-conditionnelles) : elle s'applique dès que vous cliquez sur Terminé, et le bouton Options du pack sur les écrans de sélection et de création de monde est l'endroit où un joueur les bascule. Les options appartiennent uniquement aux packs nommés, c'est-à-dire aux zips, puisque le fichier généré porte le nom du pack ; les fichiers en vrac sous `rdploader/assets` et `rdploader/data` n'ont pas de nom de pack et ne portent aucune option, donc compressez le contenu en vrac dans un pack nommé s'il a besoin d'un interrupteur.

Si l'un de ces fichiers n'est pas un JSON valide, il est réécrit avec les valeurs par défaut du pack, et votre ancien fichier est conservé à côté sous le nom `<pack>.json.bak`, et le journal le signale.

La liste `requires` de n'importe quelle définition peut alors nommer une option avec une entrée `config:` : `"requires": ["config:enableTestingContent"]` n'enregistre ce contenu que tant que l'option vaut true, exactement comme un mod absent le ferait ignorer. Un nom nu vérifie le fichier de chaque pack, et tous les packs qui la définissent doivent être d'accord ; `"config:PackA:enableTestingContent"` désigne un seul pack. Une option qu'aucun pack ne définit compte comme false et est signalée une seule fois par un avertissement.

Une option qui conditionne quelque chose avec quoi un monde a été créé est mémorisée par ce monde, réécrite à chaque sauvegarde du monde. Changez-la et rouvrez le monde : quand le changement laisse du contenu non enregistré que le monde contient, le monde est d'abord sauvegardé, dans le dossier `backups` du jeu, exactement comme le fait l'écran Modifier le monde ; si cette sauvegarde échoue, le monde ne s'ouvre pas. Le premier joueur dans l'Overworld est informé des options qui ont changé, et qu'une copie a été faite le cas échéant.

Une entrée `file:` conditionne sur l'existence d'un fichier ou d'un dossier sous le dossier du jeu, pour relier du contenu à quelque chose d'extérieur aux packs propres de RDPL, comme le pack de ressources d'un autre mod : `"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` n'enregistre le contenu que tant que ce fichier exact est installé. Le chemin est relatif au dossier du jeu, toujours avec des barres obliques, et ne peut pas contenir `..`.

### Hériter des définitions

*fonctionnement des définitions*

Une définition de bloc ou d'objet peut partir d'une autre du même genre avec `"inherits"`, en nommant le nom de registre de n'importe quelle variante, puis surcharger ce qui diffère :

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "hardness": 4.0 } } }

L'enfant copie chaque statistique du fichier du parent et de la variante nommée, l'ordre des fichiers n'a jamais d'importance, les chaînes se résolvent en commençant par le parent, et un cercle ou un parent manquant est consigné et laisse l'enfant tel qu'il est écrit. Les champs que l'enfant écrit remplacent la valeur héritée ; les propriétés imbriquées des variantes se surchargent une à une, mais les listes comme `requires` se remplacent en entier, donc écrivez la liste complète voulue. Les blocs n'héritent que de blocs et les objets que d'objets.

Un fichier de dimension ou de biome peut aussi hériter : il nomme un autre fichier du même genre sous la forme `namespace:chemin`, ou simplement le chemin pour un fichier de son propre namespace. Les dimensions n'héritent que de dimensions et les biomes que de biomes :

    { "inherits": "mypack:ruby_overworld",
      "sky": { "fogColor": "112233" } }

L'enfant garde tout ce qu'écrit le fichier du parent et ne remplace que ce qu'il écrit lui-même. Une valeur seule ou une liste remplace entièrement la valeur héritée, tandis qu'un objet de premier niveau, comme `sky`, `terrain` ou `weather`, est fusionné d'un niveau plus bas : les clés de l'enfant l'emportent, celles qu'il omet restent celles du parent, et tout ce qui est imbriqué plus profondément est remplacé en entier. `requires` s'hérite comme n'importe quelle autre liste ; l'enfant d'un modèle désactivé écrit donc `"requires": []`. Les chaînes, les cercles et un parent absent se traitent comme pour les blocs, et le parent est la copie de ce fichier venant du pack qui l'emporte pour ce nom de fichier. Une dimension ou un biome vanilla sans fichier de ta part ne peut pas être parent ; un biome reprend les réglages vanilla avec `baseBiome`.

### Modèles de blocs et d'objets

*fonctionnement des définitions*

Un parent peut être un pur modèle qui n'entre jamais dans le jeu, puisque l'héritage lit les fichiers de définition eux-mêmes, pas ce qui a été enregistré. Placez le modèle derrière une option masquée forcée à `false`, et il n'enregistre rien tandis que ses statistiques restent héritables :

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`data/jacksmod/blocks/ore_template.json`

```json
{
  "type": "ore",
  "material": "rock",
  "soundType": "stone",
  "harvestTool": "pickaxe",
  "harvestToolLevel": 2,
  "creativeTab": "jacksmod:tab",
  "expDrop": { "min": 2, "max": 5 },
  "requires": ["config:templates"],
  "variants": {
    "ore_template": { "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`data/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "hardness": 4.0 }
  }
}
```

Le modèle ne s'enregistre jamais, tandis que `jacks_ore` s'enregistre avec le matériau, le son, l'outil, l'onglet, les gains d'expérience et la résistance du modèle, ne surchargeant que la dureté. L'enfant doit écrire son propre `requires`, ici vidé en liste vide, car il hérite sinon de celui du parent et disparaîtrait avec lui.

Le parent d'une dimension ou d'un biome peut être un modèle de la même façon, placé derrière la même option forcée à `false`.

## Ce que vous pouvez surcharger

*fonctionnement des packs*

- **Tout ce qui se trouve dans le dossier d'assets d'un mod**, textures, modèles, états de bloc, fichiers de langue, sons, polices, textes de splash, livres-guides, manuels
- **Progrès, tables de butin, tags et fonctions**, côté serveur, donc ils fonctionnent aussi sur les serveurs dédiés
- **Recettes**, remplacez la recette d'un mod ou ajoutez la vôtre
- **Modèles de structures**, les fichiers `.nbt` que les mods utilisent pour les bâtiments générés, sous `<namespace>/structures/`
- **Renommages du registre**, pour que les anciens mondes continuent de fonctionner quand un mod renomme un bloc ou un objet
- **Suppressions de recettes**, supprimez une recette d'artisanat par nom, namespace ou résultat
- **Échanges de recettes**, remplacez un objet par un autre dans chaque recette d'artisanat et de cuisson qui l'utilise, voir [Échanges de recettes](04-crafting-loot-and-trade.md#échanges-de-recettes)
- **Blocs et objets désactivés**, retirez n'importe quel bloc ou objet du jeu, voir [Blocs et objets désactivés](04-crafting-loot-and-trade.md#blocs-et-objets-désactivés)
- **Injections de butin**, ajoutez un groupe à une table de butin au lieu de remplacer la table entière
- **Retraits de butin**, retirez une entrée ou un objet d'une table de butin, ou videz-la, sans remplacer la table
- **Butins des blocs**, ajoutez à ce que laisse n'importe quel bloc quand il est cassé, ou remplacez-le, expérience comprise
- **Butin des joueurs**, tirez une table de butin à la mort d'un joueur, en plus de ce qu'il portait ou à sa place
- **Objets liés à l'âme**, conservent les objets marqués à la mort et à la réapparition
- **Propriétés des blocs, objets et potions existants**, dureté, lumière, tailles de pile, nourriture sur n'importe quoi, les effets d'une potion, voir [Surcharges de propriétés](03-blocks-and-items-2.md#surcharges-de-propriétés)
- **Mobs existants**, attributs, tâches, cerveaux, sons, indicateurs et apparitions d'un mob que le jeu ou un mod possède déjà, voir [Modifier un mob existant](05-creatures-and-hazards.md#modifier-un-mob-existant)
- **Recettes de fourneau, durées de combustion, onglets créatifs et événements sonores**

Ce qu'un bloc laisse, c'est sa table de butin sur cette version : pour changer ce que laisse la pierre, fournissez `data/minecraft/loot_tables/blocks/stone.json`, et pour y ajouter sans la remplacer, une injection de butin ou une règle de [butins des blocs](04-crafting-loot-and-trade.md#butins-des-blocs), qui peut aussi donner de l'expérience.

RDPL convient pour remplacer une ou deux recettes, et les recettes de votre propre contenu doivent être ajoutées dans le pack qui l'accompagne. Pour un contrôle complet des recettes dans un modpack, KubeJS et CraftTweaker sont de meilleures options, et un fichier ici remplace toujours entièrement l'original, donc pour changer un ingrédient ou supprimer une entrée de butin, utilisez ceux-là.

## Packs côté serveur

*fonctionnement des packs*

Un pack peut vivre uniquement sur le serveur, avec des joueurs sur des clients vanilla simples, sous une seule contrainte : **rien dedans ne doit rien enregistrer**. Le mod accepte n'importe quel distant ; c'est le pack qui décide. Un client vanilla joue avec les registres livrés avec lui, donc un pack qui y ajoute doit être des deux côtés.

| Le serveur seul suffit                                                                                                                                                                                                                                                                             | Nécessite le pack aussi sur le client                                                                                                           |
| -------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldgen`, `worldtemplates`, `gamerules`, `structures`, `structuremaps`, `citymaps`, `villages`, `for_each` (ses générateurs d'assets seuls, et tout générateur qui écrit des `items`, `blocks` ou `entities`, a aussi besoin du client), `pathintersects`, `caveregions`, `biomes`, `dimensions` | `blocks`, `items`, `fluids`, `materials`, `containers`                                                                                          |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `brewing`, `anvils`, `affixes`, `gems`, `enchanting`, `tags`, `disabled`                                                                                                                                          | `potions`, `potion_types`, `enchantments`, `sounds`, `tabs`, `exposures`, `tooltips`                                                            |
| `loot_tables`, `loot_injections`, `loot_removals`, `mob_drops`, `player_loot`, `soulbound`, `advancements`, `functions`, `veins`, `weights`, `spawn_swaps`                                                                                                                                         | `entities`, `villagers`, `portalframes`, `curioslots`                                                                                           |
| `gates`, `cards`, `trades`, `registry_remap`, `teams`, `scoring`, `ranks`, `starting_items`, `raids`, `hardness`, `blastplaster`                                                                                                                                                                   | `models`, `blockstates`, `textures`, `lang`, `worldintro`, `overrides`, `entity_overrides` (dossiers client : sans client, laissez-les de côté) |
| toute la couche de contrôle, les réglages et la prégénération                                                                                                                                                                                                                                      |                                                                                                                                                 |

La colonne de droite est une limite stricte : les blocs, objets, types d'entités, sons et effets de potions qu'un client vanilla n'a pas ne peuvent pas lui être décrits, et le portail propre à une dimension fait partie des blocs du pack ; les expositions ne se chargent qu'avec ce contenu. La colonne de gauche fonctionne parce que tout ce qui s'y trouve s'exécute entièrement côté serveur, parvient au client sous forme d'entrées de pack de données que vanilla lit déjà (biomes, régions de grottes, types de dimensions), ou passe par des paquets que vanilla parle déjà (emplacement de résultat d'artisanat rempli par le serveur, paquets de progrès ordinaires, refus de passage en messages d'état, et une retenue de prégénération faite de paquets vanilla de mode de jeu, de titre et de téléportation).

Reste sur le serveur, dessiné seulement par le client propre au mod : le `background` d'une barre de boss, `heartColors` dans un fichier de cœurs, `tooExpensive` dans un fichier d'enclume, `enchantCosts` et `lapisCosts` dans un fichier d'enchantement, les noms des affixes et des emplacements de gemmes, l'infobulle « Lié à l'âme », `tooltip` d'un verrou de recette, `hideInViewer`, `hide` et `tooltip` d'une règle d'artisanat, `rarity` d'une surcharge, les clés `sky` d'une dimension autres que celles fixées une seule fois au chargement du monde, son `ambience` et sa météo `rain` et `wind`, et chaque changement de `sky` et d'`ambience` qu'un environnement produit, teintes de saison comprises. Avec `vanillaClients` réglé sur `true`, chacune de ces valeurs qu'un pack définit est nommée dans le journal, et le reste de son fichier s'applique toujours. L'infobulle liée à l'âme n'est pas journalisée, puisque chaque fichier lié à l'âme en a une.

Mise en place :

1. Mettez `vanillaClients` à `true` dans la configuration (catégorie `content`, redémarrage requis). Il impose la colonne de droite : ces dossiers sont ignorés au chargement et chaque fichier ignoré est nommé dans le journal, de sorte qu'un fichier de bloc égaré devient une ligne de journal au lieu d'une connexion refusée.
2. Gardez quand même les définitions hors des dossiers de droite ; les fichiers ignorés sont du poids mort. Là où le pack référence des objets (le `hold` d'un passage, `killedDrops`, les résultats de recettes, les échanges), ne nommez que des objets que vanilla ou les autres mods présents des deux côtés du serveur fournissent. Un biome qui nomme les blocs de sol propres au pack garde le sol du biome de base, et une dimension ouverte par son propre portail a besoin de ce bloc de portail, donc envoyez-y les joueurs par commande.
3. Les variantes d'entités sont des types d'entités à part entière sur cette version, donc elles appartiennent à la colonne de droite : avec `vanillaClients` réglé sur `true`, elles sont ignorées, leurs apparitions avec elles, et le journal les nomme.
4. Installez sur le serveur comme d'habitude, avec Blast Plaster, que le mod requiert et qui n'enregistre rien non plus. Rien ne va sur les machines des joueurs ; `/rdpl` n'existera pas pour eux.
5. Testez avec une connexion propre d'un client vanilla de la même version. Les échecs sont explicites : la connexion est refusée d'emblée, et non cassée en silence plus tard.
6. Trois écarts cosmétiques acceptés : les recettes ajoutées par le serveur se fabriquent normalement mais n'apparaissent pas dans le livre de recettes ; la retenue pendant la création du terrain est une simple retenue en spectateur avec la progression dans la barre d'action, sans le brouillard ni le logo que dessine le client propre au mod ; et le dialogue d'un villageois arrive sous forme de lignes de chat, chaque réponse étant une ligne numérotée à cliquer, qui exécute `/rdplserver talk <number>`.

## Renommages du registre

*fonctionnement des packs*

`<namespace>/registry_remap/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers s'empilent.

Quand un mod renomme l'un de ses blocs ou objets, les mondes sauvegardés avant le renommage les perdent. Déposez ici un fichier pour associer l'ancien nom au nouveau :

```json
{
  "registry": "minecraft:item",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| Clé        | Requis | Valeur                                    | Défaut | Rôle                                                                                                                                                                                                                                                                                                                      |
| ---------- | ------ | ----------------------------------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `registry` | oui    | nom de registre                           | aucun  | Le registre auquel appartiennent les noms. Les noms de 1.12.2 `minecraft:blocks`, `minecraft:items`, `minecraft:biomes`, `minecraft:enchantments`, `minecraft:potions`, `minecraft:potiontypes`, `minecraft:soundevents`, `minecraft:entities` et `minecraft:villagerprofessions` sont lus comme leurs registres modernes |
| `mapping`  | oui    | objet de l'ancien nom vers le nouveau nom | aucun  | Chaque ancien nom et le nom qu'il porte désormais                                                                                                                                                                                                                                                                         |

Le registre est celui auquel l'entrée appartient, nommé comme le jeu le nomme : `minecraft:item`, `minecraft:block`, `minecraft:entity_type` et ainsi de suite. Les renommages s'enchaînent, donc associer A à B puis plus tard B à C envoie A directement vers C.

## API du mod

*fonctionnement des packs*

Un mod peut livrer du contenu RDPL dans son propre jar, sans avoir besoin d'un pack séparé. Placez un dossier nommé `rdploader` à la racine du jar et organisez-le exactement comme un pack :

```
thatmod.jar
  META-INF/mods.toml                (1.21.1: META-INF/neoforge.mods.toml)
  rdploader/data/thatmod/blocks/ruby_ore.json
  rdploader/assets/thatmod/textures/block/ruby_ore.png
```

Ce qu'un mod livre est une valeur par défaut, pas une surcharge. Cela se charge sous tous les packs du dossier des packs, donc tout ce qu'écrit un auteur de pack l'emporte, et un mod ne peut fournir que des fichiers sous un namespace qu'il déclare dans son propre fichier de mod. Les fichiers sous tout autre namespace sont ignorés avec un avertissement, de même qu'un dossier `rdploader` imbriqué dans un namespace, de sorte qu'un mod ne peut pas redéfinir discrètement le contenu d'un autre mod ou celui d'un auteur de pack.

Chaque mod qui en livre un obtient une entrée dans `rdploader/config/mods.json` la première fois qu'il est vu :

```json
{
  "thatmod": {
    "enabled": true,
    "priority": -1
  }
}
```

| Champ      | Valeurs           | Défaut | Rôle                                                                                                                                                                           |
| ---------- | ----------------- | ------ | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `enabled`  | `true` ou `false` | `true` | `true` : le contenu de ce mod est activé. `false` : il est désactivé, comme `.disabled` désactive un pack                                                                      |
| `priority` | `-1` ou un nombre | `-1`   | `-1` place le mod sous tous les packs ; tout autre nombre le place dans l'ordre de [priorité](01-getting-started.md#organiser-les-packs) ordinaire, à côté des packs numérotés |

Un pack de mod ne rejoint jamais le niveau de surcharge des packs de ressources, quoi que dise `overrideResourcePacks`, puisque seul un auteur de pack peut le demander avec la lettre `O`. Le journal signale les packs de mods et liste les packs du plus bas au plus haut, donc rien ne se charge à l'insu de personne.

## Packs écrits pour 1.12.2

*fonctionnement des packs*

Un pack conçu pour la ligne 1.12.2 se charge tel quel. Le loader en reconnaît un à son format `pack.mcmeta`, à des dossiers de définitions sous `assets/` sans `data/` à côté, ou à un fichier `.lang`, et le porte vers l'avant. Un zip est converti une seule fois, en lui-même : chaque fichier que cette version lit différemment est écrit dans le dossier `versions/1.20.1/` du zip (1.21.1 : `versions/1.21.1/`) avec tout ce qui suit déjà appliqué, et les fichiers 1.12.2 à la racine restent tels quels, de sorte que le même zip se charge toujours sur 1.12.2, comme le décrit [un seul zip pour toutes les versions](01-getting-started.md#organiser-les-packs). Le portage marque le dossier qu'il écrit avec un fichier `port.stamp` contenant la version de RDPL. Un zip qui a déjà le dossier de cette version est lu à travers lui ; quand son `port.stamp` nomme une autre version de RDPL, le portage réécrit le dossier à neuf, en remplaçant chaque fichier qu'il contient et en nommant chacun dans le journal, et un dossier sans `port.stamp`, comme un dossier écrit par l'auteur du pack, n'est plus jamais converti. Les fichiers 1.12.2 de la racine que le portage a remplacés, comme les définitions sous `assets/`, les fichiers `.lang`, les états de bloc et modèles 1.12.2, et les textures sous `textures/blocks/` et `textures/items/`, ne sont pas lus sur cette version ; seuls les fichiers de la racine que le portage laisse passer sans changement, comme les sons, le sont encore. Le zip est d'abord écrit dans un fichier temporaire et ne remplace l'original qu'une fois complet. Les fichiers en vrac sous `rdploader/assets` ne sont pas réécrits ; ils sont lus à travers le même portage à chaque analyse du dossier. Les fichiers qu'un générateur construit pour un tel pack sont convertis comme les fichiers propres au pack, et celui qui n'a pas de forme sur cette version, comme un fichier de dictionnaire de minerai, est abandonné avec un avertissement.

- Les dossiers de définitions passent de `assets/<namespace>/` à `data/<namespace>/`, et les dossiers de données vanilla avec eux : recettes, tables de butin, injections de butin, progrès, fonctions et structures.
- `textures/blocks/` et `textures/items/` sont servis comme `textures/block/` et `textures/item/`, dans les modèles, dans les cartes de pixels et dans les fichiers eux-mêmes. Un modèle d'objet à `models/item/<file>/<variant>.json` est servi comme `models/item/<variant>.json`.
- Chaque id avec métadonnées, `minecraft:wool:14` ou `minecraft:dye:4`, passe par les correcteurs de données du jeu, le même code qui met à niveau un monde 1.12.2, et ressort donc sous la forme du bloc ou de l'objet qu'il est devenu : `minecraft:red_wool`, `minecraft:lapis_lazuli`. Un état de bloc qui a survécu à l'aplatissement en tant que propriété, `minecraft:log:1` vers `minecraft:oak_log` avec `axis=y`, ressort sous forme d'objet `properties`. Les ids propres au pack se résolvent par ses propres définitions : `mypack:materials:5` devient la variante dont le `meta` valait 5, et `mypack:ruby_ore` la première variante du fichier, puisque chaque variante est ici un bloc à part. Les noms d'entités et de biomes sont corrigés de la même façon, et les numéros de dimension deviennent des ids.
- Les `variants` gardent leurs clés ; `meta` est abandonné et `oreDict` devient `tags` grâce à la correspondance du dictionnaire des minerais vers les tags de convention. Un fichier `oredict/*.json` devient un fichier de tag d'objet par nom qu'il ajoute ou retire : un retrait `-name` atterrit dans la liste `remove` du tag, et retirer `*` remplace le tag. Un `creativeTab` nu prend le namespace du pack, et un libellé d'onglet vanilla 1.12.2 comme `misc` devient l'onglet vanilla le plus proche.
- Un fichier `.lang` est servi comme le `.json` que lit le jeu, avec `tile.mypack:file.variant.name` en `block.mypack.variant`, `item.` de la même façon, `itemGroup.x` en `itemGroup.mypack.x`, `fluid.x` en deux clés de fluide, et tout le reste tel quel.
- Un fichier `.lang` dans un dossier `langgates/<name>/` est servi de la même façon, donc un dossier de condition écrit pour 1.12.2 n'a besoin d'aucun changement.
- Un état de bloc 1.12.2 n'est pas servi du tout. Ses textures sont lues à la place et servies sous les noms que cherche le générateur, `textures/block/<variant>.png` avec `_top` et `_bottom` là où l'état de bloc avait `end`, `top` ou `bottom`, de sorte que l'état de bloc et les modèles sont générés pour chaque variante comme ils le seraient pour un pack écrit ici.
- Les recettes perdent leur `data` et gagnent des ids aplatis, `forge:ore_shaped` devient `minecraft:crafting_shaped` avec les ingrédients `ore` en `tag`, les tables de butin perdent `set_data` de la même façon, et le `item` d'un progrès avec `data` devient `items`. Le `background` d'un progrès passe de `textures/blocks/` à `textures/block/`.
- Le vocabulaire Forge 1.12.2 d'une recette est lui aussi repris : un type d'ingrédient `forge:ore_dict` ou `minecraft:item` est abandonné, un ingrédient `minecraft:item_nbt` devient `forge:nbt` (1.21.1 : `neoforge:components`) avec son nbt passé par les correcteurs de données, `minecraft:item_exists` devient `forge:item_exists` (1.21.1 : chaque condition prend son nom `neoforge`, sous `neoforge:conditions`), un objet sans namespace prend celui de la recette, et `data` 32767 devient une liste de toutes les variantes. Une `#CONSTANT` issue du `_constants.json` d'un mod ne peut pas suivre, et le journal la nomme. Partout où une liste nomme des objets, `name:*` devient toutes les variantes qu'avait l'objet, et une valeur unique prend la première ; cela touche les résultats de `recipe_removals` et les retraits de `furnace`, qui sont repris comme des objets aussi. Le `item` ou `with` d'une enclume écrit `name:*` devient une liste de toutes les variantes, et n'importe laquelle convient.
- Les tables de butin renommées depuis 1.12.2 sont renommées partout où un pack en nomme une : une cible de `loot_injections`, une cible de `loot_removals` et ses identifiants d'objets, une table de `player_loot` et une entrée `loot_table` (1.21.1 : son `value`), de sorte que `minecraft:entities/zombie_pigman` devient `minecraft:entities/zombified_piglin`. `killed_by_player` avec `inverse` devient une condition `inverted`, `entity_properties` avec `on_fire` devient un prédicat `flags`, et les noms de `set_attributes` comme `generic.maxHealth` deviennent `generic.max_health` (1.21.1 : l'opération prend son nouveau nom, et le `name` du modificateur devient son `id`).
- Une surcharge d'un bloc 1.12.2 que l'aplatissement a scindé, comme `overrides/minecraft/wool.json`, est lue comme une surcharge de chaque bloc qu'il est devenu, les seize laines, puisque la 1.12.2 changeait toutes les variantes d'un coup.
- Le `gameLoopFunction` d'un fichier de règles de jeu devient le tag de fonction `#minecraft:tick`, écrit dans `data/minecraft/tags/functions/tick.json`, puisque la règle de jeu n'existe plus. Les numéros de dimension propres au pack sont lus par ses fichiers `dimensions`, donc `"id": 7` dans `dimensions/verdant.json` fait de 7 `mypack:verdant` partout où le pack le nomme. Les deux côtés d'une paire `villageBlocks` sont corrigés, la chance conservée, et un fichier `registry_remap` peut garder les `minecraft:blocks` et `minecraft:items` au pluriel de 1.12.2.
- Un modèle de monde qui désactive toutes les structures que 1.12.2 avait dans une dimension désactive aussi là les structures propres à cette version : `ancient_cities`, `buried_treasures`, `ocean_ruins`, `pillager_outposts`, `ruined_portals`, `shipwrecks` et `trail_ruins` dans l'Overworld et `nether_fossils` dans le Nether. Laissez l'un des noms 1.12.2 actif et elles sont laissées tranquilles. Les clés de contrôle des générateurs, `blockWorldGenerators` et ses compagnes, sont omises d'un modèle converti avec une ligne dans le journal, puisque rien ici ne les lit. Les couches `generatorOptions` d'un modèle plat ont leurs noms de blocs corrigés de la même façon, donc `minecraft:grass` devient `minecraft:grass_block`.
- Les fonctions sont réécrites ligne par ligne dans la syntaxe de commandes de cette version. Les ids avec valeurs de données passent par les mêmes correcteurs de données, de sorte que `give @p minecraft:wool 1 14` devient `give @p minecraft:red_wool 1` et `give @p mypack:materials 1 5` donne la variante dont le `meta` valait 5, et le nbt d'objet, d'entité et de bloc est corrigé comme le serait celui d'un monde (1.21.1 : le nbt d'un objet devient ses composants). `testforblock`, `testfor` et `scoreboard players test` deviennent `execute if`, `execute <entity> <x> <y> <z> [detect ...]` devient `execute as ... at @s [positioned ...] [if block ...] run`, `effect` prend `give` et `clear`, `blockdata`, `entitydata` et `replaceitem` deviennent `data merge` et `item replace`, et `scoreboard teams` et `scoreboard players tag` deviennent `team` et `tag`. Les sélecteurs troquent `score_X_min` et `score_X` contre `scores`, `r` et `rm` contre `distance`, `l` et `lm` contre `level`, `m` contre `gamemode`, `c` contre `limit` et `sort`, et `rx` et `ry` contre `x_rotation` et `y_rotation`. Les numéros d'enchantements et d'effets, les noms de particules et de sons, les numéros de mode de jeu et de difficulté, une durée `weather` en secondes et un `tp` relatif d'une autre entité sont repris aussi. Une ligne que le portage ne peut pas reprendre est transformée en commentaire (un `# ` devant la ligne) et le journal nomme le fichier, la ligne et la raison ; la fonction se charge quand même, sans cette ligne, tant que celle-ci n'est pas rétablie à la main. `block_drops` est repris tel quel, son `meta` intégré au nom du bloc ou à ses `properties`.
- Le sol d'un monde plat 1.12.2 se trouvait à y 0, et cette version pose un monde plat depuis son fond à y -64, donc le portage abaisse les hauteurs en conséquence. Quand le `worldType` d'un modèle de monde est `flat` ou `superflat`, son `worldSpawn` et son `resetSendsTo` descendent de 64 (jusqu'à son `worldMinHeight` quand il en nomme un), de même que le `spawn` d'une équipe, le `at` de `standIn` et les hauteurs de `spawnBox`, et le `opens.lobby` d'un fichier de score quand chaque modèle de monde livré par le pack est plat. Une dimension de pack au terrain `flat` abaisse son `groundLevel`, et toute position qui nomme cette dimension, de la même façon (selon son `minHeight` quand elle en a un). Les fonctions ne disent pas où elles s'exécutent, donc quand l'Overworld du pack est plat, chaque y absolu de ses fonctions descend de 64, le `y` d'un sélecteur compris, et le journal le dit une seule fois ; les hauteurs en `~` et `^` sont laissées telles quelles. Un monde au terrain normal garde toutes ses coordonnées, puisque sa surface reste au niveau de la mer.
- Un objet dérivé nomme les champs et méthodes avec les noms Mojang de cette version, donc `toolMaterial` devient `tier`, `efficiency` devient `speed`, `hasEffect` devient `isFoil` et `getItemStackDisplayName` devient `getName`. Voir [Objets dérivés](03-blocks-and-items-1.md#objets-dérivés).
- Fichiers `soulbound` : `items` prend l'identifiant nu sur cette version, puisque les formes `:meta` et `:*` n'existent que sur 1.12.2. La clé `nbt` lit la balise racine propre de la pile, qui est ses données personnalisées sur 1.21 et après.

Le journal contient une ligne de synthèse par pack porté et une ligne pour chaque fichier qu'il a déplacé, omis ou n'a pas pu reprendre, et chaque clé que cette version ne lit plus est toujours nommée par l'analyseur qui la rencontre. Le portage est un travail au mieux, pas un pack terminé : lisez ces lignes et terminez à la main ce qu'elles nomment, en commençant par toute ligne de commande transformée en commentaire et toute texture dont il n'a pas trouvé de nom. Faites ces corrections à la racine du pack ou dans un zip séparé, jamais dans le dossier `versions/` que le portage a écrit : une autre version de RDPL écrit ce dossier à neuf.

---

[Sommaire](../../HOWTO.md#français) · [← Précédent](01-getting-started.md) · [Suivant →](03-blocks-and-items-1.md)
