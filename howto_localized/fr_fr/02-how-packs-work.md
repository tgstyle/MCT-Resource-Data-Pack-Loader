[Sommaire](../../HOWTO.md#français) · [← Précédent](01-getting-started.md) · [Suivant →](03-blocks-and-items-1.md)

# Fonctionnement des packs

## Fonctionnement des définitions

*fonctionnement des packs*

Les dossiers d'un pack font deux choses : certains décrivent de nouvelles choses, et les autres remplacent des fichiers que le jeu ou un mod possède déjà, ce que couvre [Ce que vous pouvez surcharger](#ce-que-vous-pouvez-surcharger). Pour le premier type, le chemin est l'identité : un fichier situé à `assets/mypack/blocks/ruby_ore.json` enregistre un bloc appelé `mypack:ruby_ore`.

L'enregistrement se fait à la priorité la plus basse que Forge propose, donc si un vrai mod enregistre le même nom, le mod l'emporte et votre fichier est ignoré. Rien ici ne peut remplacer un mod.

Quand deux packs définissent le même id, le dernier pack dans l'ordre de chargement l'emporte, et le journal indique lequel il a remplacé. Les noms d'équipe et d'objectif de score font exception : le premier est conservé et le journal signale le second comme une erreur.

**Où se situe la limite.** Tout ce qui demande une tile entity, une GUI, un inventaire ou une logique propre à chaque tick nécessite un vrai mod. Tout ce qui reste en deçà est permis.

### Votre namespace est votre mod

*fonctionnement des définitions*

Le namespace que vous choisissez est, à toutes fins pratiques, un identifiant de mod. Rien n'est chargé comme un mod et il n'apparaît jamais dans la liste des mods, mais tout ce qui lit un identifiant de mod lit le vôtre :

- Les noms de registre sont `mypack:ruby_ore`, exactement comme ceux d'un mod, et ils sont écrits dans chaque monde sauvegardé qui les contient.
- Les listes blanches de minerais, de biomes, de générateurs et de recettes dans les `settings` d'un [modèle de monde](06-the-world-1.md#modèles-de-monde) le reconnaissent, de sorte que `"oreWhitelist": ["mypack"]` conserve vos minerais et vos blocs et ceux de personne d'autre.
- `/rdpl which`, `/rdplserver oregen` et les rapports regroupent tous par namespace.
- JEI, le dictionnaire des minerais et les recherches des autres mods le voient de la même façon.

Choisissez donc un nom dès le départ et ne le changez jamais. Renommer un namespace rend orphelin tout ce qui est déjà placé dans un monde, exactement comme lorsqu'un mod change son identifiant ; c'est ce que `registry_remap` existe pour réparer.

Cela fonctionne dans les deux sens : `requires` accepte un namespace de pack aussi volontiers qu'un identifiant de mod installé, de sorte qu'un pack peut dépendre d'un autre et être ignoré lorsque celui-ci n'est pas installé.

**Un mod manquant arrête le jeu, comme le fait la dépendance d'un mod.** Chaque identifiant de mod nommé par un `requires` n'importe où dans vos packs est transmis à Forge comme une dépendance de ce mod, avant que quoi que ce soit ne se charge. Si l'un d'eux n'est pas installé, vous obtenez l'écran standard des mods manquants qui nomme ce qui est nécessaire, sur un client ou sur un serveur dédié, et rien ne se génère ni ne s'enregistre entre-temps.

Un *pack* manquant, c'est différent. Les namespaces de packs ne sont pas des mods, ils n'atteignent donc jamais cette vérification : la définition est ignorée, une ligne est écrite dans `logs/rdpl.log` pour nommer ce qui manquait, et le jeu continue. Si un bloc que vous attendiez ne se trouve pas dans l'onglet créatif, cette ligne du journal est le premier endroit où regarder.

`requires` n'accepte que des identifiants simples. Il n'existe pas de syntaxe d'intervalle de versions, il peut donc dire qu'un mod doit être présent, mais pas quelle version.

Les deux identifiants propres au mod, `resourcedatapackloader` et `resourcedatapackloader_mixin`, sont réservés. Définir du contenu sous ces identifiants est ignoré et journalisé, car cela revendiquerait la propriété de choses que ce mod enregistre. Surcharger les ressources propres à ce mod reste permis, seul l'enregistrement de contenu à cet endroit ne l'est pas.

Chaque tableau ci-dessous suit les conventions de [Lire les tableaux](01-getting-started.md#lire-les-tableaux).

La plupart des définitions acceptent aussi `requires`, une liste d'identifiants de mods ou de namespaces de packs qui doivent être présents, faute de quoi le fichier est ignoré.

### Options de pack

*fonctionnement des définitions*

Un pack peut contenir un dossier `config` à côté de ses `assets`, avec des fichiers JSON d'options vrai/faux et leurs valeurs par défaut :

    PackA.zip/config/options.json
    { "enableTestingContent": true, "enableLoserBlocks": false }

Un fichier contenant `"hide": true` au niveau supérieur garde les options de ce pack hors de l'écran des options et du fichier généré, tandis que les options continuent de conditionner le contenu à leurs valeurs par défaut. Deux cas le réclament : le contenu qui n'est pas prêt à être publié, et les packs modèles, où les options sont une mécanique qui tient les définitions ensemble plutôt qu'un choix que quiconque devrait faire. Retirez la clé pour les publier. Cela fonctionne aussi option par option : `"hide": true` dans l'objet d'une option ne masque que celle-là, de sorte qu'un pack terminé peut porter un interrupteur pour du contenu inachevé, ou une barrière de modèle, sans que ni l'un ni l'autre n'apparaisse :

    { "enablePackB": { "default": false, "hide": true } }

Comme une option masquée ne peut pas être basculée, une option masquée dont la valeur par défaut est true est en pratique forcée à `true`, pour du contenu qui doit rester relié à la mécanique des options sans être un choix.

Une option peut aussi être un objet portant une description, affichée sous son nom dans l'écran des options :

    { "enableTestingContent": { "default": true, "description": "Registers the test blocks and items" } }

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

| Clé                          | Requis | Valeur               | Défaut                       | Rôle                                                                                                                                                                                                                                                                        |
| ---------------------------- | ------ | -------------------- | ---------------------------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| un nom d'option              | oui    | booléen, ou un objet |                              | `true` : l'option démarre à `true` et son contenu est présent dès le départ. `false` : elle démarre à `false` et son contenu reste exclu jusqu'à ce que l'utilisateur la bascule. Un objet porte les trois clés ci-dessous                                                  |
| `hide` au niveau supérieur   | non    | booléen              | `false`                      | `true` : garde les options de ce pack hors de l'écran des options et du fichier généré, tandis qu'elles continuent de conditionner le contenu à leurs valeurs par défaut. `false` : les options apparaissent sur l'écran des options et sont écrites dans le fichier généré |
| `default`                    | oui    | booléen              |                              | La valeur de l'option jusqu'à ce que l'utilisateur la change. Un objet sans `default` booléen est ignoré, avec un avertissement                                                                                                                                             |
| `hide` dans une option       | non    | booléen              | `false`                      | `true` : masque cette seule option, qui ne peut donc pas être basculée et reste à sa valeur par défaut. `false` affiche l'option sur l'écran des options, où elle peut être basculée                                                                                        |
| `description`                | non    | texte                | aucun                        | Affichée sous le nom de l'option dans l'écran des options                                                                                                                                                                                                                   |
| `stages` au niveau supérieur | non    | objet                | `{"provider": "gamestages"}` | Pas une option : elle choisit où vivent les étapes. `provider` vaut `gamestages` ou `tags` ; voir le paragraphe ci-dessous                                                                                                                                                  |

L'objet `stages` de premier niveau n'est pas lu comme une option. Il décide ce que sont les étapes sur lesquelles `hasStage`, `addStage`, `removeStage` et les conditions d'étape agissent. `gamestages`, la valeur par défaut, en fait des étapes GameStages lorsque GameStages est installé, de sorte que les commandes de GameStages et les vérifications d'étape des autres mods les voient aussi. `tags`, ou un jeu sans GameStages, en fait des tags sur le joueur. Le premier pack qui définit `provider` l'emporte : un pack ultérieur qui en nomme un autre est signalé dans le journal puis ignoré, de même qu'une valeur inconnue. Le pack racine n'est pas lu pour ce réglage.

Au lancement, les fichiers d'options du pack deviennent un véritable fichier de configuration appartenant à l'utilisateur, nommé d'après le pack, `rdploader/config/PackA.json`, créé avec les valeurs par défaut du pack et fusionné lors des mises à jour du pack, de sorte que les nouvelles options arrivent sans toucher à ce que l'utilisateur a déjà réglé. Les modifications s'appliquent au prochain démarrage du jeu, sauf pour une option que seul un [passage de langue](04-crafting-loot-and-trade.md#passages-de-langue) lit : elle s'applique dès que vous appuyez sur Terminé. Les options n'appartiennent qu'aux packs nommés, c'est-à-dire aux zips, puisque le fichier généré porte le nom du pack ; les fichiers isolés sous `rdploader/assets` n'ont pas de nom de pack et ne portent aucune option, alors compressez le contenu isolé dans un pack nommé s'il a besoin d'un interrupteur.

Si l'un de ces fichiers n'est pas un JSON valide, il est réécrit avec les valeurs par défaut du pack, et votre ancien fichier est conservé à côté, sous le nom `<pack>.json.bak` ; le journal le signale. Le fichier de configuration du mod est lui aussi sauvegardé avant que les clés qu'il ne connaît plus soient retirées : la première copie se termine par `.bak`, et les suivantes portent une date et une heure dans leur nom pour que la première ne soit pas écrasée.

La liste `requires` de n'importe quelle définition peut alors nommer une option avec une entrée `config:` : `"requires": ["config:enableTestingContent"]` n'enregistre ce contenu que tant que l'option est à true, exactement comme un mod manquant le ferait ignorer. Un nom simple vérifie le fichier de chaque pack et tous les packs qui la définissent doivent s'accorder ; `"config:PackA:enableTestingContent"` désigne un seul pack. Une option qu'aucun pack ne définit compte comme false et fait l'objet d'un avertissement unique.

Une entrée `file:` conditionne sur l'existence d'un fichier ou d'un dossier sous le dossier du jeu, pour lier du contenu à quelque chose d'extérieur aux packs propres à RDPL, comme le pack de ressources d'un autre mod : `"requires": ["file:config/StarMaker/resources/0_jackspace2_celestialpack.zip"]` n'enregistre le contenu que tant que ce fichier exact est installé. Le chemin est relatif au dossier du jeu, toujours avec des barres obliques, et ne peut pas contenir `..`.

Une entrée `class:` conditionne sur la présence d'une classe Java, désignée par son nom complet : `"requires": ["ic2", "class:ic2.core.recipe.MachineRecipeHelper"]` n'enregistre le contenu que tant que cette classe peut être trouvée. Elle permet de distinguer deux mods qui partagent un même identifiant, comme IC2 et IC2 Classic, grâce à une classe que l'un seul possède. La classe est recherchée sans être exécutée, et le résultat est conservé pour la session.

### Hériter des définitions

*fonctionnement des définitions*

Une définition de bloc ou d'objet peut partir d'une autre du même genre avec `"inherits"`, en nommant le nom de registre de n'importe quelle variante, puis surcharger ce qui diffère :

    { "inherits": "mypack:ruby_ore",
      "variants": { "sapphire_ore": { "meta": 0, "hardness": 4.0 } } }

L'enfant copie toutes les caractéristiques du fichier du parent et de la variante nommée, l'ordre des fichiers n'a jamais d'importance, les chaînes se résolvent en commençant par le parent, et un cycle ou un parent manquant est journalisé et laisse l'enfant tel qu'il est écrit. Les champs que l'enfant écrit remplacent la valeur héritée ; les propriétés imbriquées des variantes se surchargent une à une, mais les listes comme `requires` se remplacent entièrement, alors écrivez la liste complète voulue. Les blocs n'héritent que de blocs et les objets que d'objets.

Les fichiers de dimension et de biome héritent de la même façon, mais par fichier et non par variante. `"inherits"` nomme un autre fichier du même genre, sous la forme `namespace:chemin` ou d'un simple chemin dans le même espace de noms, et l'enfant part d'une copie de celui-ci :

    { "inherits": "mypack:ruby_overworld",
      "id": 13,
      "sky": { "fogColor": "112233" } }

Les clés que l'enfant écrit remplacent la valeur héritée, sauf qu'un objet de premier niveau comme `terrain`, `biomes`, `sky` ou `placement` est fusionné un niveau plus bas : les clés de l'enfant l'emportent et les autres clés du parent restent. Tout ce qui se trouve dans ces clés, et chaque liste, est remplacé en entier. `id` et `suffix` ne sont jamais hérités, donc un enfant de dimension a toujours besoin de son propre `id`. `requires` est hérité comme n'importe quelle liste, il faut donc écrire `"requires": []` pour le vider. Les chaînes se résolvent en partant du parent, l'ordre des fichiers ne compte jamais, et un cercle ou un parent manquant est consigné dans `rdpl.log` et laisse l'enfant tel qu'écrit. Quand deux packs ont le même nom de fichier, le pack qui l'emporte fournit le parent. Un biome qui s'appuie sur un biome vanilla utilise `baseBiome` ; `inherits` ne nomme que des fichiers de biome RDPL.

### Modèles de blocs et d'objets

*fonctionnement des définitions*

Un parent peut être un pur modèle qui n'entre jamais dans le jeu, puisque l'héritage lit les fichiers de définition eux-mêmes, et non ce qui a été enregistré. Placez le modèle derrière une option masquée forcée à `false`, et il n'enregistre rien tandis que ses caractéristiques restent héritables :

`config/options.json`

```json
{
  "templates": { "default": false, "hide": true, "description": "Never on, parents only" }
}
```

`assets/jacksmod/blocks/ore_template.json`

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
    "ore_template": { "meta": 0, "hardness": 3.0, "resistance": 5.0 }
  }
}
```

`assets/jacksmod/blocks/jacks_ore.json`

```json
{
  "inherits": "jacksmod:ore_template",
  "requires": [],
  "variants": {
    "jacks_ore": { "meta": 0, "hardness": 4.0 }
  }
}
```

Le modèle ne s'enregistre jamais, tandis que `jacks_ore` s'enregistre avec le matériau, le son, l'outil, l'onglet, les gains d'expérience et la résistance du modèle, en ne surchargeant que la dureté. L'enfant doit écrire son propre `requires`, ici vidé en liste vide, car il hérite sinon de celui du parent et disparaîtrait avec lui. Un parent de dimension ou de biome peut être un modèle de la même façon, verrouillé par la même option forcée à `false` ; une dimension modèle a toujours besoin d'un `id`, donnez-lui-en un qu'aucune dimension n'utilise.

## Ce que vous pouvez surcharger

*fonctionnement des packs*

- **Tout ce qui se trouve dans le dossier de ressources d'un mod**, textures, modèles, états de bloc, fichiers de langue, sons, polices, textes de splash, livres-guides, manuels
- **Progrès et tables de butin**, côté serveur, pour qu'ils fonctionnent aussi sur les serveurs dédiés
- **Recettes**, remplacer la recette d'un mod ou ajouter la vôtre
- **Modèles de structures**, les fichiers `.nbt` que les mods utilisent pour les bâtiments générés, sous `<namespace>/structures/`
- **Fonctions**, les fichiers `.mcfunction` sous `<namespace>/functions/`
- **Renommages du registre**, pour que les anciens mondes continuent de fonctionner lorsqu'un mod renomme un bloc ou un objet
- **Suppressions de recettes**, supprimer une recette d'artisanat par nom, namespace ou résultat
- **Échanges de recettes**, remplacer un objet par un autre dans chaque recette d'artisanat et de cuisson qui l'utilise, voir [Échanges de recettes](04-crafting-loot-and-trade.md#échanges-de-recettes)
- **Blocs et objets désactivés**, retirer n'importe quel bloc ou objet du jeu, voir [Blocs et objets désactivés](04-crafting-loot-and-trade.md#blocs-et-objets-désactivés)
- **Injections de butin**, ajouter une réserve à une table de butin au lieu de remplacer l'ensemble ; un fichier peut porter `requires`, une liste d'identifiants de mods, de namespaces de pack ou d'options `config:` qui doivent être présents, et il est ignoré sinon
- **Retraits de butin**, retirer une entrée ou un objet d'une table de butin, ou la vider, sans remplacer la table
- **Butin des joueurs**, tirer une table de butin à la mort d'un joueur, en plus de ce qu'il portait ou à la place
- **Objets liés à l'âme**, conservent les objets marqués à la mort et à la réapparition
- **Butins des blocs**, ajouter à ce que laisse n'importe quel bloc lorsqu'un joueur le casse, ou le remplacer
- **Aliments de reproduction**, ajouter des aliments sur lesquels un animal se reproduit et, pour certains animaux, qu'il suit, voir [Aliments de reproduction](04-crafting-loot-and-trade.md#aliments-de-reproduction)
- **Propriétés des blocs, objets et potions existants**, dureté, lumière, tailles de pile, nourriture sur n'importe quoi, les effets d'une potion, voir [Surcharges de propriétés](03-blocks-and-items-2.md#surcharges-de-propriétés)
- **Mobs existants**, attributs, tâches, sons, indicateurs et apparitions d'un mob que le jeu ou un mod possède déjà, voir [Modifier un mob existant](05-creatures-and-hazards-1.md#modifier-un-mob-existant)
- **Noms du dictionnaire des minerais, recettes de fourneau, durées de combustion, onglets créatifs et événements sonores**

Chacun de ces dossiers a aussi un interrupteur dans la configuration, afin qu'un modpack puisse en mettre un à `false` sans toucher aux packs :

| Option             | Catégorie  | Défaut  | Rôle                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| ------------------ | ---------- | ------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| `load`             | `content`  | `true`  | `true` : enregistre les blocs et objets de `blocks/*.json` et `items/*.json`. `false` : ils ne sont pas enregistrés, les mondes qui en contiennent ont des blocs manquants ; un redémarrage est nécessaire                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `oreDictionary`    | `content`  | `true`  | `true` : applique `oredict/*.json`. `false` : ces fichiers ne sont pas appliqués                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                       |
| `removals`         | `recipes`  | `true`  | `true` : applique `recipe_removals/*.json`. `false` : ces fichiers ne sont pas appliqués                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `swaps`            | `recipes`  | `true`  | `true` : applique `recipe_swaps/*.json` et `craft_rules/*.json`. `false` : ces fichiers ne sont pas appliqués                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                          |
| `disableOverrides` | `recipes`  | `false` | `true` : ce mod ne remplace ni n'ajoute de recettes, utile seulement si un autre coremod entre en conflit sur le chargement des recettes. `false` : il le fait                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `lootInjections`   | `data`     | `true`  | `true` : applique `loot_injections/*.json`. `false` : ces fichiers ne sont pas appliqués                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
| `lootRemovals`     | `data`     | `true`  | `true` : applique `loot_removals/*.json`. `false` : ces fichiers ne sont pas appliqués                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                 |
| `enchanting`       | `data`     | `true`  | `true` : applique `enchanting/*.json`. `false` : ces fichiers ne sont pas appliqués                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |
| `breeding`         | `data`     | `true`  | `true` : applique les fichiers `breeding/*.json`. `false` : ces fichiers ne sont pas appliqués                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                         |
| `affixes`          | `data`     | `true`  | `true` : applique `affixes/*.json` et `gems/*.json`. `false` : ces fichiers ne sont pas appliqués                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                      |
| `blockDrops`       | `data`     | `true`  | `true` : applique `block_drops/*.json`. `false` : ces fichiers ne sont pas appliqués                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                   |
| `mobDrops`         | `data`     | `true`  | `true` : applique `mob_drops/*.json`. `false` : ces fichiers ne sont pas appliqués                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                     |
| `registryRemaps`   | `data`     | `true`  | `true` : applique les fichiers `registry_remap`, qui renomment une entrée de registre pour que les mondes sauvegardés avant le renommage gardent leurs blocs et objets au lieu de les perdre. `false` : ces fichiers ne sont pas appliqués                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                             |
| `foldersOff`       | `content`  | vide    | Noms de dossiers, un par ligne, dont les fichiers ne sont pas lus : `blastplaster`, `burn_conversions`, `carries`, `caveregions`, `citymaps`, `columns`, `command_guards`, `commands`, `dice`, `diets`, `dispenser_behaviors`, `dungeons`, `dungeonthemes`, `explosion_conversions`, `exposures`, `flower_spreads`, `for_each`, `gamerules`, `games`, `grass_seeds`, `harvests`, `hearts`, `hurt_rules`, `infusion_types`, `item_in_fluid`, `leaf_decay`, `machine_recipes`, `orders`, `packlist`, `paired_doors`, `pathintersects`, `piston_conversions`, `portalframes`, `raids`, `ranks`, `recipe_bridges`, `recipe_locks`, `schedules`, `scoring`, `scripts`, `sleeping`, `spawn_locks`, `spawn_swaps`, `starting_items`, `structuremaps`, `tabs`, `teams`, `tinker_materials`, `tree_growth`, `veins` et `zones`. Ce sont les dossiers sans interrupteur propre. Un nom absent de cette liste est signalé dans le journal et reste sans effet. Vide : lit tous les dossiers ; chaque dossier listé qu'un pack remplit est signalé dans le journal |
| `load`             | `worldgen` | `true`  | `true` : génère les filons de `worldgen/*.json` dans les nouveaux chunks ; les chunks existants ne changent pas. `false` : aucun filon n'est généré                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                    |

RDPL convient pour remplacer une ou deux recettes, et les recettes de votre propre contenu doivent être ajoutées dans le pack lui-même. Pour un contrôle complet des recettes sur un modpack, CraftTweaker et GroovyScript sont de meilleures options, et un fichier placé ici remplace toujours entièrement l'original ; pour changer un ingrédient ou retirer une seule entrée de butin, utilisez donc ceux-là.

## Packs côté serveur

*fonctionnement des packs*

Un pack peut vivre uniquement sur le serveur, avec des joueurs sur des clients vanilla ordinaires, sous une seule contrainte : **le pack ne doit rien enregistrer**. Les deux identifiants de mod acceptent n'importe quelle version distante ; c'est le pack qui décide. Un client vanilla joue avec les registres livrés avec lui, donc un pack qui y ajoute quelque chose doit être présent des deux côtés.

| Le serveur seul suffit                                                                                                                                                                                 | Nécessite aussi le pack sur le client                                                                                                                       |
| ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ | ----------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `worldgen`, `worldtemplates`, `gamerules`, `structures`, `caveregions`                                                                                                                                 | `blocks`, `items`, `fluids`, `materials`                                                                                                                    |
| `for_each` (ses générateurs d'assets ont aussi besoin du client), `villages`, `pathintersects`, `structuremaps`, `citymaps`                                                                            | `potions`, `potion_types`, `enchantments`, `sounds`, `tabs`, `tooltips` (lignes d'info-bulle des objets et enchantements, noms des affixes et emplacements) |
| `recipes`, `recipe_removals`, `recipe_swaps`, `craft_rules`, `furnace`, `fuels`, `breeding`, `brewing`, `oredict`, `disabled`, `spawn_swaps`, `soulbound`                                              | `biomes`, `dimensions` qui ajoutent une nouvelle dimension, `portalframes`                                                                                  |
| `loot_tables`, `loot_injections`, `loot_removals`, `block_drops`, `mob_drops`, `anvils`, `affixes`, `gems`, `enchanting`, `player_loot`, `advancements`, `functions`, `veins`, `weights`, `item_locks` | `villagers`                                                                                                                                                 |
| `gates`, `cards`, `registry_remap`, `exposures`, `hardness`, `trades` (pour les professions que le client connaît : celles de vanilla, ou d'un mod présent des deux côtés)                             | `entities`, `celestial`, `overrides`, `worldintro`, `texts` (l'introduction n'est jamais montrée à un client vanilla)                                       |
| `teams`, `scoring`, `ranks`, `starting_items`, `grass_seeds`, `dispenser_behaviors`, `piston_conversions`, `item_in_fluid`, `burn_conversions`, `explosion_conversions`                                | `models`, `blockstates`, `textures`, `lang` (dossiers client — sans client, ne les incluez pas)                                                             |
| toute la couche de contrôle, les réglages et la prégénération                                                                                                                                          |                                                                                                                                                             |

La colonne de droite est un arrêt dur : un client vanilla envoyé vers une dimension inconnue est déconnecté, et les blocs inconnus ne peuvent pas lui être décrits. La colonne de gauche fonctionne parce que tout ce qui s'y trouve s'exécute entièrement côté serveur ou atteint le client par des paquets que vanilla comprend déjà (emplacement de résultat de fabrication rempli par le serveur, paquets de progrès ordinaires, refus de passage transmis par messages d'état, et une retenue de prégénération composée de paquets vanilla de mode de jeu, de titre et de téléportation).

Ils restent sur le serveur, et seul le client du mod les affiche : le `background` d'une barre de boss, `heartColors` dans un fichier de cœurs, `tooExpensive` dans un fichier d'enclume, `enchantCosts` et `lapisCosts` dans un fichier d'enchantement, ainsi que les noms des affixes et des emplacements de gemmes, et l'infobulle « Lié à l'âme ». Il en va de même pour `hideOnly` dans un fichier disabled, le `tooltip` d'un verrou de recette, le `hideInViewer`, le `hide` et le `tooltip` d'une règle d'artisanat, le `rarity` d'une surcharge et les clés de ciel d'un fichier de dimension. Avec `vanillaClients` à `true`, chacune de ces valeurs qu'un pack définit est nommée dans le journal, et le reste de son fichier s'applique toujours. L'infobulle « Lié à l'âme » n'est pas nommée dans le journal, puisque chaque fichier soulbound en a une.

Les fichiers de dimension sont lus aussi. Un fichier dont l'`id` est une [dimension existante](06-the-world-1.md#dimensions-existantes) applique ses clés côté serveur, comme `keepLoaded`, `physics`, `weather`, `darkDamage`, `skyEvents`, `gameRules`, `environments` et `seasons`. Un fichier qui ajouterait un nouvel id de dimension n'est pas enregistré, et un corps Galacticraft est ignoré, chacun avec un avertissement dans le journal.

`worldtemplates` est côté serveur avec une exception : **`rubicWorld` ne peut pas être utilisé avec `vanillaClients`**. Un monde Rubic est fait de cubes, et un client sans le mod ne peut pas les recevoir ; il serait donc refoulé à la connexion ou ne verrait rien du tout. Quand les deux sont à `true`, les nouveaux mondes sont créés ordinaires plutôt que Rubic et le journal en donne la raison, au lieu de laisser un serveur qui refuse tous les joueurs. Activer `vanillaClients` pour un monde qui avait *déjà* été créé comme monde Rubic est le seul cas qui arrête franchement le jeu : charger une telle sauvegarde comme un monde ordinaire la ruinerait, elle est donc laissée intacte pour que vous décidiez.

Mise en place :

1. Activez `vanillaClients` dans la configuration (catégorie `content`, nécessite un redémarrage). Il impose la colonne de droite : ces dossiers sont ignorés au chargement et chaque fichier ignoré est nommé dans le journal, de sorte qu'un fichier de bloc égaré devient une ligne de journal au lieu d'une connexion refusée.
2. Gardez malgré tout les définitions hors des dossiers de droite ; les fichiers ignorés sont du poids mort. Là où le pack fait référence à des objets (le `hold` d'un passage, `killedDrops`, les résultats de recettes, les échanges), ne nommez que des objets que fournissent vanilla ou les autres mods du serveur présents des deux côtés.
3. Laissez de côté les variantes d'entités. Chacune est enregistrée comme une entité à part entière, qu'un client vanilla n'a aucun moyen de faire apparaître ; `vanillaClients` les ignore donc comme il ignore les blocs et les nomme dans le journal ; le `standIn` d'un camp ou une apparition qui en nomme une n'a alors plus rien à créer.
4. Installez sur le serveur comme d'habitude. Rien ne va sur les machines des joueurs ; `/rdpl` n'existera pas pour eux, ils utilisent donc les formes `/rdplserver` : `/rdplserver team join`, `/rdplserver round start`, `round reset`, `round vote yes`. `opens.leaderSays` et `reset.voteSays` nomment `/rdpl` par défaut, formulez-les donc avec `/rdplserver` dans un pack servi à des clients vanilla.
5. Testez avec une connexion propre d'un client vanilla de la même version. Les échecs sont bruyants : la connexion est refusée à la porte, et non défaillante en silence plus tard.
6. Lacunes acceptées :
   - Les recettes ajoutées par le serveur se fabriquent mais n'apparaissent pas dans le livre de recettes.
   - L'introduction au monde n'est pas affichée. Un client vanilla n'est pas attendu non plus : il est accueilli aussitôt, libéré d'une retenue de prégénération avec tous les autres, et ne retarde jamais `/rdpl round start`.
   - Tout ce que ce mod affiche sous forme de carte, comme les résultats, l'avis du chef ou les lignes `saysCard`, arrive sous forme de lignes de chat, et les notes en milieu d'écran, comme celles du hall d'attente, arrivent sous forme de titres.
   - Le dialogue d'un villageois arrive sous forme de lignes de chat, chaque réponse étant une ligne numérotée à cliquer, qui exécute `/rdplserver talk <number>`.
   - Un groupe de dureté fixe le temps que met le serveur à casser un bloc, mais l'animation de fissures du client suit le rythme habituel du bloc. Une surcharge d'un nombre que le client lit aussi, comme la taille de pile, la durabilité, la dureté ou la lumière, y affiche toujours l'ancienne valeur.
   - Le minage `adventure` d'un groupe de dureté ne fonctionne pas : un client vanilla en mode aventure ne commence jamais à creuser, sauf si l'objet tenu nomme le bloc dans son propre tag `CanDestroy`.
   - Un bloc ou un objet désactivé apparaît toujours dans les onglets créatifs d'un client vanilla, que le client construit lui-même ; tout le reste de la désactivation fonctionne depuis le serveur.

## Renommages du registre

*fonctionnement des packs*

`<namespace>/registry_remap/*.json`

Le nom du fichier est à votre choix, seul le dossier est lu, et plusieurs fichiers s'empilent.

Lorsqu'un mod renomme l'un de ses blocs ou objets, les mondes sauvegardés avant le renommage les perdent. Déposez un fichier ici pour associer l'ancien nom au nouveau :

```json
{
  "registry": "minecraft:items",
  "mapping": { "oldmod:old_name": "newmod:new_name" }
}
```

| Clé        | Requis | Valeur          | Défaut | Rôle                                                                                               |
| ---------- | ------ | --------------- | ------ | -------------------------------------------------------------------------------------------------- |
| `registry` | oui    | nom de registre |        | Le registre auquel appartiennent les entrées, généralement `minecraft:items` ou `minecraft:blocks` |
| `mapping`  | oui    | objet           |        | Anciens noms vers nouveaux, une paire `"oldmod:old_name": "newmod:new_name"` par entrée renommée   |

Les renommages s'enchaînent : associer A à B puis plus tard B à C envoie A directement vers C. Un nom d'objet écrit par un pack qui n'est plus enregistré suit aussi les renommages de `minecraft:items`.

## API du mod

*fonctionnement des packs*

Un mod peut livrer du contenu RDPL dans son propre jar, sans avoir besoin d'un pack séparé. Placez un dossier nommé `rdploader` à la racine du jar et organisez-le exactement comme un pack :

```
thatmod.jar
  mcmod.info
  rdploader/assets/thatmod/blocks/ruby_ore.json
```

Ce qu'un mod livre est une valeur par défaut, pas une surcharge. Il se charge sous tous les packs du dossier des packs, de sorte que tout ce qu'écrit l'auteur d'un pack l'emporte, et un mod ne peut fournir que des fichiers sous un namespace qu'il déclare dans son propre `mcmod.info`, qui est soit une simple liste de mods, soit un objet contenant une liste `modList`, chaque entrée portant un `modid`. Les fichiers sous tout autre namespace sont ignorés avec un avertissement, tout comme un dossier `rdploader` imbriqué dans un namespace, de sorte qu'un mod ne peut pas redéfinir discrètement le contenu d'un autre mod ou celui d'un auteur de pack.

Chaque mod qui en livre un obtient une entrée dans `rdploader/config/mods.json` la première fois qu'il est rencontré :

```json
{
  "thatmod": {
    "enabled": true,
    "priority": -1
  }
}
```

| Champ      | Valeurs           | Défaut | Rôle                                                                                                                                                                               |
| ---------- | ----------------- | ------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `enabled`  | `true` ou `false` | `true` | `true` : le contenu de ce mod est en jeu. `false` : il est mis à `false`, comme `.disabled` met un pack hors service                                                               |
| `priority` | `-1` ou un nombre | `-1`   | `-1` maintient le mod sous tous les packs ; tout autre nombre le place dans l'ordre de [priorité](01-getting-started.md#organiser-les-packs) ordinaire, à côté des packs numérotés |

Un pack de mod ne rejoint jamais le palier de surcharge des packs de ressources, quoi que dise `overrideResourcePacks`, puisque seul l'auteur d'un pack peut le demander avec la lettre `O`. Le journal marque les packs de mods et liste les packs du plus bas au plus haut, de sorte que rien ne se charge à l'insu de personne.

## Packs écrits pour 1.20.1, 1.21.1 et 26.x

*fonctionnement des packs*

Un pack conçu pour la ligne 1.20.1, 1.21.1 ou 26.x de ce mod se charge ici aussi. Le loader en reconnaît un à un format `pack.mcmeta` supérieur à 3, à un dossier `data/` à côté de `assets/`, ou à des fichiers de langue `.json` et à `textures/block/` sans équivalent 1.12.2, et le ramène de la même façon, quelle que soit la ligne pour laquelle il a été écrit. Un zip est converti une seule fois, en lui-même : chaque fichier que la 1.12.2 lit différemment est écrit dans le dossier `versions/1.12.2/` du zip, et les fichiers modernes à la racine restent tels quels, de sorte que le même zip se charge toujours sur 1.20.1, 1.21.1 et 26.x, comme le décrit [un seul zip pour toutes les versions](01-getting-started.md#organiser-les-packs). Le portage marque le dossier qu'il écrit avec un fichier `port.stamp` contenant la version de RDPL. Un zip qui possède déjà un dossier `versions/1.12.2/` est lu à travers lui ; lorsque son `port.stamp` nomme une autre version de RDPL, le portage réécrit le dossier à neuf, en remplaçant chaque fichier qu'il contient et en nommant chacun dans le journal, et un dossier sans `port.stamp`, comme celui qu'aurait écrit l'auteur du pack, n'est plus jamais converti. Parmi les fichiers de la racine, seuls ceux que le portage laisse passer sans changement, comme les sons et les textures en dehors de `textures/block/` et `textures/item/`, sont encore lus. Le zip est d'abord écrit dans un fichier temporaire et ne remplace l'original qu'une fois complet. Les fichiers isolés sous `rdploader/assets` et `rdploader/data` ne sont pas réécrits ; ils sont lus à travers le même portage à chaque analyse du dossier. Les fichiers de langue, de modèle, d'états de bloc et de carte de pixels qu'un générateur construit pour un tel pack sont convertis comme les fichiers propres au pack ; ses autres JSON générés sont écrits en fichiers 1.12.2.

Un fichier de bloc moderne revient avec un `meta` pour chaque variante, dans l'ordre où les variantes sont écrites, et ses tags sous forme de noms du dictionnaire des minerais. Les blocs de partie d'une plante haute sont portés comme la base : chacun reçoit de la même façon son état de bloc et ses modèles.

```json
{
  "type": "ore",
  "creativeTab": "rdpltest",
  "variants": {
    "cluster": { "meta": 0, "hardness": 3.0 },
    "worm": { "meta": 1, "hardness": 3.0, "oreDict": ["oreTestium"] }
  }
}
```

| Fichier moderne                                                              | Fichier 1.12.2                                                                                    |
| ---------------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------- |
| `data/<ns>/<folder>/` pour chaque dossier de définitions                     | `assets/<ns>/<folder>/`                                                                           |
| `recipe/`, `loot_table/`, `advancement/`, `function/`, `structure/` (1.21.1) | `recipes/`, `loot_tables/`, `advancements/`, `functions/`, `structures/`                          |
| `data/*/tags/items/` (1.21.1 : `tags/item/`)                                 | `assets/<ns>/oredict/converted_tags.json`                                                         |
| `data/minecraft/tags/functions/tick.json`                                    | `assets/<ns>/gamerules/converted_tick.json`, le `gameLoopFunction` de l'Overworld                 |
| recettes `minecraft:smelting`                                                | `assets/<ns>/furnace/converted_smelting.json`                                                     |
| `assets/<ns>/lang/<lang>.json`                                               | `assets/<ns>/lang/<lang>.lang`                                                                    |
| `assets/<ns>/langgates/<name>/<lang>.json`                                   | `assets/<ns>/langgates/<name>/<lang>.lang`, `gate.json` reste tel quel                            |
| `textures/block/`, `textures/item/`                                          | `textures/blocks/`, `textures/items/`                                                             |
| `models/item/<variant>.json`                                                 | `models/item/<file>/<variant>.json`                                                               |
| aucun état de bloc (généré sur la ligne moderne)                             | un état de bloc Forge généré pour chaque fichier de bloc, avec les modèles dont son type a besoin |

- Chaque identifiant vanilla moderne est ramené par une table d'aplatissement livrée dans le jar, construite à partir des data fixers du jeu lui-même, de sorte qu'il ressort comme le bloc ou l'objet 1.12.2 avec sa métadonnée : `minecraft:red_wool` devient `minecraft:wool:14`, `minecraft:oak_log` avec `axis=x` devient `minecraft:log:4`. Là où une clé contient un bloc et une métadonnée séparés, comme `block` dans la worldgen et `modelBlock`, la métadonnée va dans `meta` ou `modelMeta` ; un `soil` conserve le bloc entier. Les identifiants propres au pack se résolvent par ses propres fichiers : `mypack:worm` devient `mypack:test_ore:1`. Les noms d'entités, de biomes, de tables de butin, de sons, de particules et d'attributs sont ramenés de la même façon, et une dimension nommée devient un nombre : celles du pack prennent leur `id` ou, à défaut, un nombre stable à partir de 1000 que le journal nomme.
- Un nom n'est ramené que sous une clé dont le convertisseur sait qu'elle contient un bloc, un objet ou une entité : parmi elles `item`, `output`, `repairWith`, `pullItem`, `digItem`, `keep`, `foods`, `worn`, `inputs` et `match` pour les objets, `block`, `fillBlock`, `spreadsOnto` et `ignitedByFluid` pour les blocs, et `entity`, `catchers` et `victim` pour les entités. Un nom vanilla sous toute autre clé reste tel qu'il est écrit, et le journal nomme la clé chaque fois que 1.12.2 désigne ce nom autrement.
- Les tags deviennent des noms du dictionnaire des minerais par l'inverse de la correspondance de convention : `forge:gems/testium` et `c:gems/testium` deviennent `gemTestium`, `minecraft:logs` devient `logWood`. Le `tag` d'un ingrédient de recette devient un ingrédient `forge:ore_dict` et la recette devient `forge:ore_shaped` ou `forge:ore_shapeless` ; le `tag` d'un combustible devient `oreDict`. Chaque objet de recette reçoit un `data`, puisque la 1.12.2 refuse un objet avec sous-types sans lui.
- Le `block.mypack.worm` d'un fichier de langue devient `tile.mypack:test_ore.worm.name`, `item.` de la même façon sous `item.`, `itemGroup.mypack.tab` devient `itemGroup.tab` et `fluid.mypack.x` devient les deux clés de fluide 1.12.2.
- Les tables de butin perdent ce que la 1.12.2 ne sait pas lire : la variante d'un objet devient `set_data`, les fournisseurs de nombres deviennent `min` et `max`, les réserves reçoivent un `name`, les entrées `alternatives` et `group` sont aplaties, et une fonction, une condition ou un type d'entrée que la 1.12.2 n'a pas est écarté avec une ligne dans le journal. Le `items` d'un progrès devient `item` et `data`, et un `tag` devient `forge:ore_dict`.
- Les fonctions sont réécrites ligne par ligne dans la syntaxe 1.12.2 : `execute as ... at @s run` devient `execute <entity> ~ ~ ~`, `execute if block` devient `detect`, `tag` et `team` deviennent `scoreboard players tag` et `scoreboard teams`, `data merge` devient `blockdata` et `entitydata`, et les sélecteurs troquent `distance`, `scores`, `limit` et `gamemode` contre `r`, `score_X_min`, `c` et `m`. Le `SpawnData` d'un générateur perd son enveloppe `entity`. Une ligne que le portage ne sait pas ramener, comme `bossbar` ou une ligne de macro, est transformée en commentaire et le journal nomme le fichier, la ligne et la raison, de sorte que la fonction se charge quand même.
- Un `.nbt` de structure au-delà de la version de données 1343 voit sa palette, ses générateurs, ses piles d'objets et ses identifiants d'entités ramenés ; un bloc sans équivalent 1.12.2 est laissé tel qu'il est écrit et place de l'air.
- Le sol d'un monde plat moderne se trouve au bas du monde, et la 1.12.2 pose un monde plat à partir de y 0, si bien que le portage remonte les altitudes de 64 (du `worldMinHeight` du modèle lorsqu'il en nomme un) : le `worldSpawn` et le `resetSendsTo` d'un modèle plat, les altitudes d'apparition d'une équipe, le `groundLevel` d'une dimension plate, et chaque y absolu dans les fonctions lorsque l'Overworld du pack est plat.
- Écartés, chacun avec une ligne dans le journal : la worldgen pilotée par les données de vanilla, les types de dimensions, les types de dégâts, les enchantements et les autres registres que la 1.12.2 n'a pas ; les tags de blocs, d'entités et de fluides ; les tags de fonctions autres que `tick` ; la taille de pierre, la forge et les autres types de recettes que la 1.12.2 n'a pas ; les composants d'objets ; les clés de structure que seuls les mondes modernes génèrent ; un nom `behavesAs` autre que `till`, `path`, `bush` et `animals` ; `jobSite`, et une profession sans `careers` en reçoit un nommé d'après son fichier.

Le journal contient une ligne de synthèse par pack converti et une ligne pour chaque fichier qu'il a déplacé, converti, écarté ou n'a pas pu ramener, et chaque clé que la 1.12.2 ne lit pas est toujours nommée par l'analyseur qui la rencontre. Le portage est un effort au mieux, pas un pack terminé : lisez ces lignes et terminez à la main ce qu'elles nomment, en commençant par tout état de bloc généré dont il n'a pas trouvé les textures. Faites ces corrections à la racine du pack ou dans un zip séparé, jamais dans le dossier `versions/1.12.2/` que le portage a écrit : une autre version de RDPL réécrit ce dossier à neuf.

---

[Sommaire](../../HOWTO.md#français) · [← Précédent](01-getting-started.md) · [Suivant →](03-blocks-and-items-1.md)
